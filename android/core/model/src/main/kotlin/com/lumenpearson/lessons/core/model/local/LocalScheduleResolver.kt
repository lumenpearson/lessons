package com.lumenpearson.lessons.core.model.local

import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.DayOffReason
import com.lumenpearson.lessons.core.model.Holiday
import com.lumenpearson.lessons.core.model.Lesson
import com.lumenpearson.lessons.core.model.SchoolDay
import com.lumenpearson.lessons.core.model.SchoolYear
import java.time.LocalDate
import java.time.MonthDay
import java.time.temporal.ChronoUnit
import java.time.temporal.IsoFields

/** Expands authored inputs into the same resolved model the UI already consumes. */
object LocalScheduleResolver {
    private const val MAX_LOOKAHEAD_DAYS = 21

    fun resolve(snapshot: LocalClassSnapshot, start: LocalDate, days: Int): List<SchoolDay> =
        (0 until days).map { resolveDay(snapshot, start.plusDays(it.toLong())) }

    fun nextSchoolDay(snapshot: LocalClassSnapshot, after: LocalDate): SchoolDay? =
        (1..MAX_LOOKAHEAD_DAYS).asSequence()
            .map { resolveDay(snapshot, after.plusDays(it.toLong())) }
            .firstOrNull { it.hasLessons }

    /** Underlying weekly slots only: a substitution cannot supply its own missing template. */
    fun templateIndexesOn(snapshot: LocalClassSnapshot, date: LocalDate): Set<Int> =
        matchingTemplate(snapshot, date).map { it.index }.toSet()

    internal fun bellPeriodsOn(snapshot: LocalClassSnapshot, date: LocalDate): List<LocalBellPeriod> {
        val bellScheduleId = snapshot.dayEdits[date]?.bellScheduleId?.takeUnless { it == 0 }
        return bellScheduleId?.let { snapshot.bells[it] }
            ?: snapshot.defaultBellScheduleId?.let { snapshot.bells[it] }.orEmpty()
    }

    private fun matchingTemplate(snapshot: LocalClassSnapshot, date: LocalDate): List<LocalTemplateEntry> {
        val parity = weekParity(date)
        return snapshot.template.filter {
            it.weekday == date.dayOfWeek.value && (it.parity == LocalWeekParity.ANY || it.parity == parity)
        }
    }

    private fun resolveDay(snapshot: LocalClassSnapshot, date: LocalDate): SchoolDay {
        val edit = snapshot.dayEdits[date]
        val holiday = snapshot.holidays[MonthDay.from(date)]
        val offReason = offReason(snapshot, date, holiday)
        val kind = edit?.kind ?: if (offReason != null) DayKind.HOLIDAY else DayKind.NORMAL
        val teaches = kind.permitsLessons(offReason)
        return SchoolDay(
            date = date,
            weekday = date.dayOfWeek.value,
            kind = kind,
            lessons = if (teaches) resolveLessons(snapshot, date) else emptyList(),
            note = edit?.note,
            holiday = holiday,
            offReason = offReason,
        )
    }

    private fun offReason(snapshot: LocalClassSnapshot, date: LocalDate, holiday: Holiday?): DayOffReason? {
        val year = SchoolYear.openingYearOf(date)
        val terms = snapshot.termsByYear[year].orEmpty()
        return when {
            terms.isEmpty() && date !in SchoolYear.boundsAt(date) -> DayOffReason.OUT_OF_YEAR
            terms.isNotEmpty() && terms.none { date in it } -> {
                val first = terms.minOf { it.startsOn }
                val last = terms.maxOf { it.endsOn }
                if (date in first..last) DayOffReason.BETWEEN_TERMS else DayOffReason.OUT_OF_YEAR
            }
            holiday?.stopsLessons == true -> DayOffReason.PUBLIC_HOLIDAY
            else -> null
        }
    }

    private fun resolveLessons(
        snapshot: LocalClassSnapshot,
        date: LocalDate,
    ): List<Lesson> {
        val bells = bellPeriodsOn(snapshot, date).associateBy { it.index }
        val slots = mutableMapOf<Int, Lesson>()
        for (entry in matchingTemplate(snapshot, date)) {
            val period = bells[entry.index] ?: continue
            val subject = snapshot.subjects[entry.subject]
            slots[entry.index] = Lesson(
                index = entry.index,
                subject = entry.subject,
                startsAt = period.startsAt,
                endsAt = period.endsAt,
                room = entry.room,
                teacher = entry.teacher.nonEmpty() ?: subject?.teacher.nonEmpty(),
                colorHex = subject?.colorHex.nonEmpty(),
            )
        }
        for (edit in snapshot.lessonEdits[date].orEmpty()) {
            applyEdit(slots, edit, bells, snapshot.subjects)
        }
        return slots.values.sortedBy { it.index }
    }

    private fun applyEdit(
        slots: MutableMap<Int, Lesson>,
        edit: LocalLessonEdit,
        bells: Map<Int, LocalBellPeriod>,
        subjects: Map<String, LocalSubjectInfo>,
    ) {
        val existing = slots[edit.index]
        if (edit.action == LocalLessonAction.CANCEL) {
            if (existing != null) slots[edit.index] = existing.copy(isCancelled = true, note = edit.note)
            return
        }
        val period = bells[edit.index]
        val subject = edit.subject.nonEmpty() ?: existing?.subject
        if (period == null || subject == null) return
        val sameSubject = existing?.takeIf { it.subject == subject }
        val inheritedTeacher = if (sameSubject != null) sameSubject.teacher else subjects[subject]?.teacher.nonEmpty()
        slots[edit.index] = Lesson(
            index = edit.index,
            subject = subject,
            startsAt = period.startsAt,
            endsAt = period.endsAt,
            room = edit.room.nonEmpty() ?: sameSubject?.room,
            teacher = edit.teacher.nonEmpty() ?: inheritedTeacher,
            colorHex = subjects[subject]?.colorHex.nonEmpty(),
            isReplaced = true,
            note = edit.note,
        )
    }

    private fun weekParity(date: LocalDate): LocalWeekParity {
        val start = SchoolYear.boundsAt(date).start
        val openingMonday = start.minusDays((start.dayOfWeek.value - 1).toLong())
        val monday = date.minusDays((date.dayOfWeek.value - 1).toLong())
        val weeks = ChronoUnit.WEEKS.between(openingMonday, monday)
        // The opening week's ISO parity preserves the existing timetable's interpretation.
        val openingIsOdd = openingMonday.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR) % 2 == 1
        val isOdd = if (weeks % 2L == 0L) openingIsOdd else !openingIsOdd
        return if (isOdd) LocalWeekParity.ODD else LocalWeekParity.EVEN
    }
}

internal fun DayKind.permitsLessons(offReason: DayOffReason?): Boolean =
    offReason == null && this != DayKind.HOLIDAY && this != DayKind.DAY_OFF

private fun String?.nonEmpty(): String? = this?.takeIf { it.isNotEmpty() }
