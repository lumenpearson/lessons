package com.lumenpearson.lessons.core.standalone

import com.lumenpearson.lessons.core.model.HomeworkItem
import com.lumenpearson.lessons.core.model.SchoolClassInfo
import com.lumenpearson.lessons.core.model.SchoolDay
import com.lumenpearson.lessons.core.model.SchoolYear
import com.lumenpearson.lessons.core.model.TermKind
import com.lumenpearson.lessons.core.model.Timetable
import com.lumenpearson.lessons.core.model.local.LocalScheduleResolver
import java.time.Clock
import java.time.LocalDate
import java.time.ZoneId
import java.util.UUID

/** Coverage and authored provenance stay explicit even though rendering uses the existing model. */
data class LocalTimetableSnapshot(
    val classId: UUID,
    val revision: Long,
    val range: ClosedRange<LocalDate>,
    val timetable: Timetable,
)

/** Pure projections of one committed authored revision; no cache, polling or notification ownership. */
class LocalTimetableProjection(private val clock: Clock = Clock.systemUTC()) {
    /** Readers asking about a date outside [LocalTimetableSnapshot.range] need another window. */
    fun window(authored: AuthoredLocalClass, start: LocalDate, days: Int): LocalTimetableSnapshot {
        require(days > 0) { "A projected window must contain at least one day" }
        val end = start.plusDays(days.toLong() - 1L)
        val schedule = authored.draft.schedule
        val homework = authored.homework.groupBy(AuthoredHomework::dueOn)
        val timetable = Timetable(
            schoolClass = schoolClass(authored, SchoolYear.openingYearOf(start)),
            days = LocalScheduleResolver.resolve(schedule, start, days).map { withHomework(it, homework) },
            nextSchoolDay = LocalScheduleResolver.nextSchoolDay(schedule, end)?.let { withHomework(it, homework) },
            syncedAtEpochMillis = authored.committedAt.toEpochMilli(),
        )
        return LocalTimetableSnapshot(authored.classId, authored.revision, start..end, timetable)
    }

    fun year(authored: AuthoredLocalClass, openingYear: Int): LocalTimetableSnapshot =
        window(authored, SchoolYear.start(openingYear), SchoolYear.daysOf(openingYear))

    fun today(authored: AuthoredLocalClass): LocalDate =
        Timetable(schoolClass(authored)).nowAtSchool(clock).toLocalDate()

    fun currentYear(authored: AuthoredLocalClass): LocalTimetableSnapshot =
        year(authored, SchoolYear.openingYearOf(today(authored)))

    private fun withHomework(day: SchoolDay, assignments: Map<LocalDate, List<AuthoredHomework>>): SchoolDay {
        val homework = assignments[day.date] ?: return day
        return day.copy(homework = homework.map { HomeworkItem(it.subject, it.text) })
    }

    private fun schoolClass(authored: AuthoredLocalClass, openingYear: Int? = null): SchoolClassInfo {
        // Refuse before the compatibility model's zone getter could silently choose the device's zone.
        ZoneId.of(authored.draft.timeZoneId)
        val termsByYear = authored.draft.schedule.termsByYear
        val kind = openingYear?.let { termsByYear[it]?.firstOrNull()?.kind } ?: TermKind.QUARTER
        return SchoolClassInfo(
            id = PRESENTATION_CLASS_ID,
            name = authored.draft.name,
            timeZoneId = authored.draft.timeZoneId,
            termKind = kind,
            terms = termsByYear.values.flatten().sortedBy { it.startsOn },
        )
    }

    private companion object {
        // Authored identity is the UUID above; this id never crosses a server boundary.
        const val PRESENTATION_CLASS_ID = 1L
    }
}
