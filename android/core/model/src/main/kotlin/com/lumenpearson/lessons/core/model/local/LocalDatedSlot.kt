package com.lumenpearson.lessons.core.model.local

import com.lumenpearson.lessons.core.model.Lesson
import java.time.LocalDate

/** A retained edit remains removable when the chosen bells or a day-off override hides it. */
data class LocalDatedSlot(
    val index: Int,
    val occupiedInTemplate: Boolean,
    val lesson: Lesson?,
    val authoredEdit: LocalLessonEdit?,
    val canChange: Boolean,
)

fun LocalClassSnapshot.datedSlots(date: LocalDate): List<LocalDatedSlot> {
    val day = LocalScheduleResolver.resolve(this, date, 1).single()
    val teaches = day.kind.permitsLessons(day.offReason)
    val recurringIndexes = LocalScheduleResolver.templateIndexesOn(this, date)
    val slots = if (teaches) {
        LocalScheduleResolver.bellPeriodsOn(this, date).map(LocalBellPeriod::index).toSet()
    } else {
        emptySet()
    }
    val lessonByIndex = day.lessons.associateBy(Lesson::index)
    val editsByIndex = lessonEdits[date].orEmpty().associateBy(LocalLessonEdit::index)
    return (slots + editsByIndex.keys).sorted().map { index ->
        LocalDatedSlot(
            index = index,
            occupiedInTemplate = index in recurringIndexes,
            lesson = lessonByIndex[index],
            authoredEdit = editsByIndex[index],
            canChange = index in slots,
        )
    }
}

fun LocalClassSnapshot.withDatedLessonEdit(
    date: LocalDate,
    index: Int,
    edit: LocalLessonEdit?,
): LocalClassSnapshot {
    require(edit == null || edit.index == index)
    val existing = lessonEdits[date].orEmpty()
    val next = (existing.filterNot { it.index == index } + listOfNotNull(edit)).sortedBy(LocalLessonEdit::index)
    return copy(lessonEdits = if (next.isEmpty()) lessonEdits - date else lessonEdits + (date to next))
}

val LocalLessonEdit.requiresRecurringSlot: Boolean
    get() = action == LocalLessonAction.CANCEL || (action == LocalLessonAction.REPLACE && subject == null)

fun LocalClassSnapshot.firstDatedDependencyOn(entry: LocalTemplateEntry): LocalDate? {
    val without = copy(template = template - entry)
    return lessonEdits.entries.asSequence()
        .filter { (date, edits) ->
            date.dayOfWeek.value == entry.weekday && edits.any { it.index == entry.index && it.requiresRecurringSlot }
        }
        .map { it.key }
        .filter { date ->
            entry.index in LocalScheduleResolver.templateIndexesOn(this, date) &&
                entry.index !in LocalScheduleResolver.templateIndexesOn(without, date)
        }
        .minOrNull()
}
