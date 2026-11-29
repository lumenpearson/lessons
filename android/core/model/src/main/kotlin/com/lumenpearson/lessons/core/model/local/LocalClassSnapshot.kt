package com.lumenpearson.lessons.core.model.local

import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.Holiday
import com.lumenpearson.lessons.core.model.Term
import java.time.LocalDate
import java.time.LocalTime
import java.time.MonthDay

/**
 * One coherent read of authored schedule inputs, independent of persistence.
 *
 * The caller supplies the named calendar for the resolution horizon explicitly;
 * an absent date means no holiday, not a request to consult the device's calendar.
 * Terms are keyed by their opening school year, including terms starting in January.
 */
data class LocalClassSnapshot(
    val holidays: Map<MonthDay, Holiday>,
    val template: List<LocalTemplateEntry> = emptyList(),
    val bells: Map<Int, List<LocalBellPeriod>> = emptyMap(),
    val defaultBellScheduleId: Int? = null,
    val subjects: Map<String, LocalSubjectInfo> = emptyMap(),
    val termsByYear: Map<Int, List<Term>> = emptyMap(),
    val dayEdits: Map<LocalDate, LocalDayEdit> = emptyMap(),
    val lessonEdits: Map<LocalDate, List<LocalLessonEdit>> = emptyMap(),
)

enum class LocalWeekParity { ANY, ODD, EVEN }

data class LocalTemplateEntry(
    val weekday: Int,
    val index: Int,
    val subject: String,
    val parity: LocalWeekParity = LocalWeekParity.ANY,
    val room: String? = null,
    val teacher: String? = null,
)

data class LocalBellPeriod(
    val index: Int,
    val startsAt: LocalTime,
    val endsAt: LocalTime,
)

data class LocalSubjectInfo(val teacher: String? = null, val colorHex: String? = null)

data class LocalDayEdit(
    val kind: DayKind,
    val bellScheduleId: Int? = null,
    val note: String? = null,
)

enum class LocalLessonAction { REPLACE, CANCEL, ADD }

data class LocalLessonEdit(
    val index: Int,
    val action: LocalLessonAction,
    val subject: String? = null,
    val room: String? = null,
    val teacher: String? = null,
    val note: String? = null,
)
