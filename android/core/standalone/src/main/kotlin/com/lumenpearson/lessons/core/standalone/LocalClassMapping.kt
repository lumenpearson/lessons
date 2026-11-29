package com.lumenpearson.lessons.core.standalone

import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.Holiday
import com.lumenpearson.lessons.core.model.Term
import com.lumenpearson.lessons.core.model.TermKind
import com.lumenpearson.lessons.core.model.local.LocalBellPeriod
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import com.lumenpearson.lessons.core.model.local.LocalDayEdit
import com.lumenpearson.lessons.core.model.local.LocalLessonAction
import com.lumenpearson.lessons.core.model.local.LocalLessonEdit
import com.lumenpearson.lessons.core.model.local.LocalSubjectInfo
import com.lumenpearson.lessons.core.model.local.LocalTemplateEntry
import com.lumenpearson.lessons.core.model.local.LocalWeekParity
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.MonthDay
import java.util.UUID

internal data class TemplateRows(
    val subjects: List<SubjectRow>, val bells: List<BellScheduleRow>,
    val periods: List<BellPeriodRow>, val entries: List<TemplateRow>,
)

internal data class EditRows(
    val terms: List<TermRow>, val days: List<DayEditRow>,
    val lessons: List<LessonEditRow>, val holidays: List<HolidayRow>,
)

internal fun LocalClassSnapshot.templateRows(): TemplateRows = TemplateRows(
    subjects = subjects.map { (name, value) -> SubjectRow(name, value.teacher, value.colorHex) },
    bells = bells.keys.map { BellScheduleRow(it) },
    periods = bells.flatMap { (id, periods) ->
        periods.mapIndexed { position, value ->
            BellPeriodRow(id, value.index, value.startsAt.toString(), value.endsAt.toString(), position)
        }
    },
    entries = template.mapIndexed { position, value ->
        TemplateRow(value.weekday, value.index, value.parity.name, value.subject,
            value.room, value.teacher, position)
    },
)

internal fun LocalClassSnapshot.editRows(): EditRows = EditRows(
    terms = termsByYear.flatMap { (year, terms) ->
        terms.mapIndexed { position, value ->
            TermRow(year, value.index, value.kind.name,
                value.startsOn.toEpochDay(), value.endsOn.toEpochDay(), position)
        }
    },
    days = dayEdits.map { (date, value) ->
        DayEditRow(date.toEpochDay(), value.kind.name, value.bellScheduleId, value.note)
    },
    lessons = lessonEdits.flatMap { (date, edits) ->
        edits.mapIndexed { position, value ->
            LessonEditRow(date.toEpochDay(), value.index, value.action.name, value.subject,
                value.room, value.teacher, value.note, position)
        }
    },
    holidays = holidays.map { (date, value) ->
        HolidayRow(date.toString(), value.code, value.title, value.stopsLessons)
    },
)

internal suspend fun LocalClassDatabase.authored(row: LocalClassRow): AuthoredLocalClass = row.authored(
    templateDao().readRows(), editsDao().readRows(), homeworkDao().read(),
)

internal fun LocalClassRow.authored(
    template: TemplateRows,
    edits: EditRows,
    homework: List<HomeworkRow>,
): AuthoredLocalClass {
    val periods = template.periods.groupBy { it.scheduleId }
    val snapshot = LocalClassSnapshot(
        holidays = edits.holidays.associate {
            MonthDay.parse(it.monthDay) to Holiday(it.code, it.title, it.stopsLessons)
        },
        template = template.entries.map {
            LocalTemplateEntry(it.weekday, it.lessonIndex, it.subject, LocalWeekParity.valueOf(it.parity),
                it.room, it.teacher)
        },
        bells = template.bells.associate { schedule ->
            schedule.scheduleId to periods[schedule.scheduleId].orEmpty().map {
                LocalBellPeriod(it.lessonIndex, LocalTime.parse(it.startsAt), LocalTime.parse(it.endsAt))
            }
        },
        defaultBellScheduleId = defaultBellScheduleId,
        subjects = template.subjects.associate { it.name to LocalSubjectInfo(it.teacher, it.color) },
        termsByYear = edits.terms.groupBy { it.openingYear }.mapValues { (_, terms) ->
            terms.map { Term(it.termIndex, TermKind.valueOf(it.kind),
                LocalDate.ofEpochDay(it.startsOn), LocalDate.ofEpochDay(it.endsOn)) }
        },
        dayEdits = edits.days.associate {
            LocalDate.ofEpochDay(it.dateEpoch) to LocalDayEdit(DayKind.valueOf(it.kind), it.bellScheduleId, it.note)
        },
        lessonEdits = edits.lessons.groupBy { LocalDate.ofEpochDay(it.dateEpoch) }.mapValues { (_, lessons) ->
            lessons.map { LocalLessonEdit(it.lessonIndex, LocalLessonAction.valueOf(it.action),
                it.subject, it.room, it.teacher, it.note) }
        },
    )
    return AuthoredLocalClass(
        UUID.fromString(classId), revision, Instant.ofEpochMilli(committedAtMillis),
        LocalClassDraft(name, timeZoneId, snapshot), homework.map(HomeworkRow::authored),
    )
}
