package com.lumenpearson.lessons.core.standalone

import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import java.time.Instant
import java.time.LocalDate
import java.util.UUID

/** Empty term and lesson-edit groups are represented by absent map keys, not empty lists. */
data class LocalClassDraft(val name: String, val timeZoneId: String, val schedule: LocalClassSnapshot)

data class AuthoredLocalClass(
    val classId: UUID,
    val revision: Long,
    val committedAt: Instant,
    val draft: LocalClassDraft,
    val homework: List<AuthoredHomework> = emptyList(),
)

data class LocalHomeworkDraft(val dueOn: LocalDate, val subject: String, val text: String)

data class AuthoredHomework(val id: Long, val dueOn: LocalDate, val subject: String, val text: String)

enum class LocalClassValidationError {
    NAME, TIME_ZONE, BELLS, TEMPLATE, SUBJECTS, TERMS, DAY_EDITS, LESSON_EDITS, CALENDAR, HOMEWORK,
}

sealed interface LocalEditResult {
    data class Committed(val value: AuthoredLocalClass) : LocalEditResult
    data class Conflict(val currentRevision: Long?) : LocalEditResult
    data class Invalid(val reason: LocalClassValidationError) : LocalEditResult
}
