package com.lumenpearson.lessons.core.standalone

import androidx.room.withTransaction
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

enum class LocalTaskPriority(internal val rank: Int) { LOW(0), NORMAL(1), HIGH(2) }

data class LocalTaskDraft(
    val title: String,
    val notes: String = "",
    val dueOn: LocalDate? = null,
    val dueAt: LocalTime? = null,
    val priority: LocalTaskPriority = LocalTaskPriority.NORMAL,
)

data class LocalHomeworkSource(val id: Long, val classRevision: Long)

data class AuthoredLocalTask(
    val id: Long,
    val revision: Long,
    val draft: LocalTaskDraft,
    val completedAt: Instant?,
    val homeworkId: Long? = null,
)

enum class LocalTaskWrite { COMMITTED, CONFLICT, INVALID }

class LocalPersonalTaskStore internal constructor(
    private val database: LocalClassDatabase,
    private val clock: Clock,
) {
    private val tasks = database.taskDao()

    fun observe(includeCompleted: Boolean): Flow<List<AuthoredLocalTask>> =
        tasks.observe(includeCompleted).map { rows -> rows.map(LocalTaskRow::authored) }.distinctUntilChanged()

    suspend fun create(draft: LocalTaskDraft, source: LocalHomeworkSource? = null): LocalTaskWrite {
        val prepared = draft.prepared() ?: return LocalTaskWrite.INVALID
        return database.withTransaction {
            val authored = database.classDao().read() ?: return@withTransaction LocalTaskWrite.CONFLICT
            if (source != null &&
                (authored.revision != source.classRevision || !database.homeworkDao().contains(source.id))
            ) {
                return@withTransaction LocalTaskWrite.CONFLICT
            }
            tasks.insert(prepared.copy(homeworkId = source?.id))
            LocalTaskWrite.COMMITTED
        }
    }

    suspend fun update(id: Long, expectedRevision: Long, draft: LocalTaskDraft): LocalTaskWrite {
        val prepared = draft.prepared() ?: return LocalTaskWrite.INVALID
        return change(id, expectedRevision) { existing ->
            prepared.copy(
                id = existing.id,
                revision = existing.revision,
                completedAt = existing.completedAt,
                homeworkId = existing.homeworkId,
            )
        }
    }

    suspend fun setCompleted(id: Long, expectedRevision: Long, completed: Boolean): LocalTaskWrite =
        change(id, expectedRevision) { existing ->
            val stamp = if (completed) existing.completedAt ?: clock.millis() else null
            existing.copy(completedAt = stamp)
        }

    suspend fun remove(id: Long, expectedRevision: Long): LocalTaskWrite =
        if (tasks.delete(id, expectedRevision) == 1) LocalTaskWrite.COMMITTED else LocalTaskWrite.CONFLICT

    private suspend fun change(
        id: Long,
        expectedRevision: Long,
        transform: (LocalTaskRow) -> LocalTaskRow,
    ): LocalTaskWrite = database.withTransaction {
        val current = tasks.find(id)
        if (current == null || current.revision != expectedRevision) return@withTransaction LocalTaskWrite.CONFLICT
        val updated = transform(current)
        if (updated != current) tasks.update(updated.copy(revision = Math.addExact(current.revision, 1L)))
        LocalTaskWrite.COMMITTED
    }
}

private fun LocalTaskDraft.prepared(): LocalTaskRow? {
    val cleanedTitle = TASK_WHITESPACE.replace(title, " ").trim()
    val cleanedNotes = notes.trim()
    val titleLength = cleanedTitle.codePointCount(0, cleanedTitle.length)
    val notesLength = cleanedNotes.codePointCount(0, cleanedNotes.length)
    val validDueOn = dueOn == null || dueOn.year in 1..MAX_TASK_YEAR
    val validText = titleLength in 1..MAX_TASK_TITLE && notesLength <= MAX_TASK_NOTES
    val validDueAt = dueOn != null || dueAt == null
    if (!validText || !validDueOn || !validDueAt) return null
    return LocalTaskRow(
        title = cleanedTitle,
        notes = cleanedNotes,
        dueDay = dueOn?.toEpochDay(),
        dueNano = dueAt?.toNanoOfDay(),
        priority = priority.rank,
    )
}

private val TASK_WHITESPACE = Regex("[\\p{javaWhitespace}\\p{Z}\\u0085]+")
private const val MAX_TASK_TITLE = 200
private const val MAX_TASK_NOTES = 4000
private const val MAX_TASK_YEAR = 9999
