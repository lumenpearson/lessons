package com.lumenpearson.lessons.core.standalone

import com.lumenpearson.lessons.core.model.Lesson
import com.lumenpearson.lessons.core.model.SchoolDay
import com.lumenpearson.lessons.core.model.Term
import com.lumenpearson.lessons.core.model.TermKind
import com.lumenpearson.lessons.core.model.local.LocalBellPeriod
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import com.lumenpearson.lessons.core.model.local.LocalSubjectInfo
import com.lumenpearson.lessons.core.model.local.LocalTemplateEntry
import java.time.Clock
import java.time.DateTimeException
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.util.UUID
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class LocalTimetableProjectionTest {
    @Test
    fun `bounded projection preserves authored provenance and resolves the day beyond its window`() {
        val authored = authored()
        val clock = Clock.fixed(Instant.parse("2040-01-01T00:00:00Z"), ZoneId.of("UTC"))
        val projected = LocalTimetableProjection(clock).window(authored, LocalDate.parse("2026-10-16"), 2)
        assertEquals(authored.classId, projected.classId)
        assertEquals(7L, projected.revision)
        assertEquals(LocalDate.parse("2026-10-16")..LocalDate.parse("2026-10-17"), projected.range)
        val timetable = projected.timetable
        assertEquals(1L, timetable.schoolClass.id)
        assertEquals("Local class", timetable.schoolClass.name)
        assertEquals("Asia/Novosibirsk", timetable.schoolClass.timeZoneId)
        assertEquals(TermKind.SEMESTER, timetable.schoolClass.termKind)
        assertEquals(authored.committedAt.toEpochMilli(), timetable.syncedAtEpochMillis)
        assertEquals(listOf(SchoolDay(LocalDate.parse("2026-10-16"), 5),
            SchoolDay(LocalDate.parse("2026-10-17"), 6)), timetable.days)
        val monday = SchoolDay(LocalDate.parse("2026-10-19"), 1, lessons = listOf(
            Lesson(1, "Mathematics", LocalTime.of(9, 0), LocalTime.of(9, 45), teacher = "Ada")))
        assertEquals(monday, timetable.nextSchoolDay)
        assertEquals(monday, timetable.schoolDayAfter(LocalDate.parse("2026-10-16")))
    }

    @Test
    fun `a class with no weekly entries still has a complete empty requested school year`() {
        val authored = authored().let { it.copy(draft = it.draft.copy(
            schedule = it.draft.schedule.copy(template = emptyList()))) }
        val projection = LocalTimetableProjection()
        val projected = projection.year(authored, 2026)
        assertEquals(LocalDate.parse("2026-09-01")..LocalDate.parse("2027-05-31"), projected.range)
        assertEquals(273, projected.timetable.days.size)
        assertEquals(LocalDate.parse("2026-09-01"), projected.timetable.days.first().date)
        assertEquals(LocalDate.parse("2027-05-31"), projected.timetable.days.last().date)
        assertFalse(projected.timetable.days.any { it.hasLessons })
        assertNull(projected.timetable.nextSchoolDay)
        assertEquals("Local class", projected.timetable.schoolClass.name)
        assertEquals(authored.draft.schedule.termsByYear.getValue(2026), projected.timetable.schoolClass.terms)
        assertThrows(IllegalArgumentException::class.java) {
            projection.window(authored, LocalDate.parse("2026-09-01"), 0)
        }
    }

    @Test
    fun `school zone chooses the next school year from June and invalid zones never fall back`() {
        val clock = Clock.fixed(Instant.parse("2027-05-31T18:00:00Z"), ZoneId.of("America/Los_Angeles"))
        val projection = LocalTimetableProjection(clock)
        val authored = authored()
        assertEquals(LocalDate.parse("2027-06-01"), projection.today(authored))
        val projected = projection.currentYear(authored)
        assertEquals(LocalDate.parse("2027-09-01")..LocalDate.parse("2028-05-31"), projected.range)
        assertEquals(274, projected.timetable.days.size)
        assertEquals(authored.committedAt.toEpochMilli(), projected.timetable.syncedAtEpochMillis)
        val invalid = authored.copy(draft = authored.draft.copy(timeZoneId = "No/SuchZone"))
        assertThrows(DateTimeException::class.java) { projection.currentYear(invalid) }
    }

    private fun authored(): AuthoredLocalClass = AuthoredLocalClass(
        classId = UUID.fromString("3ab613d1-fc32-45d2-9bea-d5c203c42c84"),
        revision = 7L,
        committedAt = Instant.parse("2026-10-15T12:00:00Z"),
        draft = LocalClassDraft("Local class", "Asia/Novosibirsk", LocalClassSnapshot(
            holidays = emptyMap(),
            template = listOf(LocalTemplateEntry(1, 1, "Mathematics")),
            bells = mapOf(1 to listOf(LocalBellPeriod(1, LocalTime.of(9, 0), LocalTime.of(9, 45)))),
            defaultBellScheduleId = 1,
            subjects = mapOf("Mathematics" to LocalSubjectInfo("Ada")),
            termsByYear = mapOf(2026 to listOf(Term(1, TermKind.SEMESTER,
                LocalDate.parse("2026-09-01"), LocalDate.parse("2027-05-31")))),
        )),
    )
}
