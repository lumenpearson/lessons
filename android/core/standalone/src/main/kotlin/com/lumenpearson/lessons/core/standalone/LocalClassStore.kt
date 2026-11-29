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
        database.classDao().read()?.let { authored(it) }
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
            LocalEditResult.Committed(authored(saved))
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
            LocalEditResult.Committed(authored(saved))
        }
    }

    /** Adds an assignment to the same visible revision as the schedule it belongs to. */
    suspend fun addHomework(expectedRevision: Long, draft: LocalHomeworkDraft): LocalEditResult {
        val invalid = LocalEditResult.Invalid(LocalClassValidationError.HOMEWORK)
        val row = draft.row() ?: return invalid
        return database.withTransaction {
            val classes = database.classDao()
            val existing = classes.read()
            if (existing == null || existing.revision != expectedRevision) {
                return@withTransaction LocalEditResult.Conflict(existing?.revision)
            }
            val assignments = database.homeworkDao()
            if (assignments.exists(row.dateEpoch, row.subjectKey)) return@withTransaction invalid
            assignments.insert(row.copy(subject = preferredHomeworkSubject(row)))
            val saved = existing.copy(
                revision = Math.addExact(existing.revision, 1L),
                committedAtMillis = clock.millis(),
            )
            classes.update(saved)
            LocalEditResult.Committed(authored(saved))
        }
    }

    private suspend fun preferredHomeworkSubject(row: HomeworkRow): String {
        val template = database.templateDao()
        val known = template.subjects().firstOrNull { homeworkSubjectKey(it.name) == row.subjectKey }?.name
        return known ?: template.entries().firstOrNull { homeworkSubjectKey(it.subject) == row.subjectKey }?.subject
            ?: row.subject
    }

    private suspend fun authored(row: LocalClassRow): AuthoredLocalClass = row.authored(
        database.templateDao().readRows(), database.editsDao().readRows(), database.homeworkDao().read(),
    )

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
