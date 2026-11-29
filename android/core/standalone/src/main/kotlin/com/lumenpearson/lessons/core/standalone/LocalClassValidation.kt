package com.lumenpearson.lessons.core.standalone

import com.lumenpearson.lessons.core.model.SchoolYear
import com.lumenpearson.lessons.core.model.TermKind
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import com.lumenpearson.lessons.core.model.local.LocalLessonAction
import com.lumenpearson.lessons.core.model.local.LocalLessonEdit
import com.lumenpearson.lessons.core.model.local.LocalScheduleResolver
import com.lumenpearson.lessons.core.model.local.LocalWeekParity
import java.time.DateTimeException
import java.time.ZoneId

private const val MAX_NOTE_LENGTH = 500

internal object LocalClassValidation {
    private const val MAX_LESSON_INDEX = 20
    private const val MAX_NAME_LENGTH = 64
    private const val MAX_SUBJECT_LENGTH = 120
    private const val MAX_ROOM_LENGTH = 32
    private const val MAX_OPENING_YEAR = 9998
    private const val MAX_DATE_YEAR = 9999
    private const val MAX_WEEKDAY = 7
    private const val MAX_QUARTERS = 4
    private const val MAX_SEMESTERS = 2
    private val color = Regex("#[0-9a-fA-F]{6}([0-9a-fA-F]{2})?")

    fun validate(draft: LocalClassDraft): LocalClassValidationError? {
        val schedule = draft.schedule
        return when {
            draft.name.isBlank() || draft.name.length > MAX_NAME_LENGTH -> LocalClassValidationError.NAME
            !validZone(draft.timeZoneId) -> LocalClassValidationError.TIME_ZONE
            !validBells(schedule) -> LocalClassValidationError.BELLS
            !validTemplate(schedule) -> LocalClassValidationError.TEMPLATE
            !validSubjects(schedule) -> LocalClassValidationError.SUBJECTS
            !validTerms(schedule) -> LocalClassValidationError.TERMS
            !validDayEdits(schedule) -> LocalClassValidationError.DAY_EDITS
            !validLessonEdits(schedule) -> LocalClassValidationError.LESSON_EDITS
            schedule.holidays.values.any { it.code.isBlank() || it.title.isBlank() } ->
                LocalClassValidationError.CALENDAR
            else -> null
        }
    }

    private fun validZone(value: String): Boolean = try {
        value.length <= MAX_NAME_LENGTH && ZoneId.of(value).id.isNotEmpty()
    } catch (_: DateTimeException) {
        false
    }

    private fun validBells(schedule: LocalClassSnapshot): Boolean {
        val default = schedule.defaultBellScheduleId
        if (default != null && schedule.bells[default].isNullOrEmpty()) return false
        return schedule.bells.all { (id, periods) ->
            id > 0 && periods.map { it.index }.distinct().size == periods.size &&
                periods.all { it.index in 1..MAX_LESSON_INDEX && it.startsAt < it.endsAt } &&
                periods.sortedBy { it.index }.zipWithNext().all { (left, right) -> left.endsAt <= right.startsAt }
        }
    }

    private fun validTemplate(schedule: LocalClassSnapshot): Boolean {
        if (schedule.template.any {
            val invalidSlot = it.weekday !in 1..MAX_WEEKDAY || it.index !in 1..MAX_LESSON_INDEX
            val invalidSubject = it.subject.isBlank() || it.subject.length > MAX_SUBJECT_LENGTH
            val invalidDetails = !fits(it.teacher, MAX_SUBJECT_LENGTH) || !fits(it.room, MAX_ROOM_LENGTH)
            invalidSlot || invalidSubject || invalidDetails
        }) return false
        return schedule.template.groupBy { it.weekday to it.index }.values.all { entries ->
            val parities = entries.map { it.parity }
            parities.distinct().size == parities.size && (parities.size == 1 || LocalWeekParity.ANY !in parities)
        }
    }

    private fun validSubjects(schedule: LocalClassSnapshot): Boolean = schedule.subjects.all { (name, subject) ->
        name.isNotBlank() && name.length <= MAX_SUBJECT_LENGTH && fits(subject.teacher, MAX_SUBJECT_LENGTH) &&
            (subject.colorHex?.let { color.matches(it) } ?: true)
    }

    private fun validTerms(schedule: LocalClassSnapshot): Boolean = schedule.termsByYear.all { (year, terms) ->
        if (year !in 1..MAX_OPENING_YEAR || terms.isEmpty()) return@all false
        val bounds = SchoolYear.boundsOf(year)
        val kind = terms.first().kind
        val limit = if (kind == TermKind.QUARTER) MAX_QUARTERS else MAX_SEMESTERS
        terms.map { it.index }.distinct().size == terms.size && terms.all {
            it.kind == kind && it.index in 1..limit && it.startsOn <= it.endsOn &&
                it.startsOn in bounds && it.endsOn in bounds
        } && terms.sortedBy { it.index }.zipWithNext().all { (left, right) -> left.endsOn < right.startsOn }
    }

    private fun validDayEdits(schedule: LocalClassSnapshot): Boolean = schedule.dayEdits.all { (date, edit) ->
        date.year in 1..MAX_DATE_YEAR && edit.note.fitsNote() &&
            (edit.bellScheduleId?.let { !schedule.bells[it].isNullOrEmpty() } ?: true)
    }

    private fun validLessonEdits(schedule: LocalClassSnapshot): Boolean = schedule.lessonEdits.all { (date, edits) ->
        if (date.year !in 1..MAX_DATE_YEAR || edits.isEmpty() || edits.map { it.index }.distinct().size != edits.size) {
            return@all false
        }
        val template = LocalScheduleResolver.templateIndexesOn(schedule, date)
        edits.all { validLesson(it, template) }
    }

    private fun validLesson(edit: LocalLessonEdit, template: Set<Int>): Boolean {
        val needsTemplate = edit.action == LocalLessonAction.CANCEL ||
            (edit.action == LocalLessonAction.REPLACE && edit.subject == null)
        return edit.index in 1..MAX_LESSON_INDEX && fits(edit.subject, MAX_SUBJECT_LENGTH) &&
            (edit.subject?.isNotBlank() != false) && fits(edit.teacher, MAX_SUBJECT_LENGTH) &&
            fits(edit.room, MAX_ROOM_LENGTH) && edit.note.fitsNote() &&
            (edit.action != LocalLessonAction.ADD || edit.subject != null) &&
            (!needsTemplate || edit.index in template)
    }

    private fun fits(value: String?, limit: Int): Boolean = value == null || value.length <= limit
}

// Match Python's character bound rather than counting supplementary characters twice as UTF-16 units.
private fun String?.fitsNote(): Boolean = this?.let { it.codePointCount(0, it.length) <= MAX_NOTE_LENGTH } ?: true
