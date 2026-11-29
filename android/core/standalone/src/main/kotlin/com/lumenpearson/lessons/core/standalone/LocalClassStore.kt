package com.lumenpearson.lessons.core.standalone

import android.content.Context
import androidx.room.withTransaction
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import java.io.Closeable
import java.time.Clock
import java.util.UUID
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

/** Owns authored state independently of remote memberships, read caches and their cleanup. */
class LocalClassStore internal constructor(
    private val database: LocalClassDatabase,
    private val clock: Clock = Clock.systemUTC(),
    private val newId: () -> UUID = UUID::randomUUID,
) : Closeable {
    fun observe(): Flow<AuthoredLocalClass?> = database.classDao().observe()
        .map { read() }.distinctUntilChanged()

    suspend fun read(): AuthoredLocalClass? = database.withTransaction {
        database.classDao().read()?.authored(database.templateDao().readRows(), database.editsDao().readRows())
    }

    suspend fun create(initial: LocalClassDraft): LocalEditResult {
        val draft = initial.frozen()
        LocalClassValidation.validate(draft)?.let { return LocalEditResult.Invalid(it) }
        return database.withTransaction {
            val dao = database.classDao()
            val existing = dao.read()
            if (existing != null) return@withTransaction LocalEditResult.Conflict(existing.revision)
            val row = LocalClassRow(classId = newId().toString(), name = draft.name, timeZoneId = draft.timeZoneId,
                revision = 1L, committedAtMillis = 0L, defaultBellScheduleId = draft.schedule.defaultBellScheduleId)
            dao.insert(row)
            replaceSchedule(draft.schedule)
            val saved = row.copy(committedAtMillis = clock.millis())
            dao.update(saved)
            LocalEditResult.Committed(saved.authored(database.templateDao().readRows(), database.editsDao().readRows()))
        }
    }

    suspend fun update(expectedRevision: Long, edit: LocalClassDraft): LocalEditResult {
        val draft = edit.frozen()
        LocalClassValidation.validate(draft)?.let { return LocalEditResult.Invalid(it) }
        return database.withTransaction {
            val dao = database.classDao()
            val existing = dao.read()
            if (existing == null || existing.revision != expectedRevision) {
                return@withTransaction LocalEditResult.Conflict(existing?.revision)
            }
            replaceSchedule(draft.schedule)
            val saved = existing.copy(name = draft.name, timeZoneId = draft.timeZoneId,
                revision = Math.addExact(existing.revision, 1L), committedAtMillis = clock.millis(),
                defaultBellScheduleId = draft.schedule.defaultBellScheduleId)
            dao.update(saved)
            LocalEditResult.Committed(saved.authored(database.templateDao().readRows(), database.editsDao().readRows()))
        }
    }

    private suspend fun replaceSchedule(snapshot: LocalClassSnapshot) {
        val templateDao = database.templateDao()
        val editsDao = database.editsDao()
        editsDao.deleteDays()
        editsDao.deleteLessons()
        editsDao.deleteTerms()
        editsDao.deleteHolidays()
        templateDao.deleteEntries()
        templateDao.deleteSubjects()
        templateDao.deleteBells()
        val template = snapshot.templateRows()
        templateDao.insert(template.subjects, template.bells, template.periods, template.entries)
        val edits = snapshot.editRows()
        editsDao.insert(edits.terms, edits.days, edits.lessons, edits.holidays)
    }

    override fun close() = database.close()

    companion object {
        fun open(context: Context, clock: Clock = Clock.systemUTC()): LocalClassStore =
            LocalClassStore(LocalClassDatabase.build(context), clock)
    }
}

// Copy collection boundaries before any suspension so a caller cannot mutate validated state mid-write.
private fun LocalClassDraft.frozen(): LocalClassDraft = copy(schedule = schedule.copy(
    holidays = schedule.holidays.toMap(), template = schedule.template.toList(),
    bells = schedule.bells.mapValues { (_, periods) -> periods.toList() },
    subjects = schedule.subjects.toMap(), termsByYear = schedule.termsByYear.mapValues { (_, terms) -> terms.toList() },
    dayEdits = schedule.dayEdits.toMap(), lessonEdits = schedule.lessonEdits.mapValues { (_, edits) -> edits.toList() },
))
