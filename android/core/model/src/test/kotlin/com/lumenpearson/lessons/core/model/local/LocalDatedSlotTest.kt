package com.lumenpearson.lessons.core.model.local

import com.lumenpearson.lessons.core.model.DayKind
import java.time.LocalDate
import java.time.LocalTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalDatedSlotTest {
    @Test
    fun `dated changes follow the chosen bells and can be reset on days off`() {
        val date = LocalDate.of(2026, 11, 30)
        val defaultBells = listOf(LocalBellPeriod(1, LocalTime.of(9, 0), LocalTime.of(9, 45)))
        val alteredBells = listOf(
            LocalBellPeriod(1, LocalTime.of(9, 0), LocalTime.of(9, 45)),
            LocalBellPeriod(2, LocalTime.of(10, 0), LocalTime.of(10, 45)),
        )
        val original = LocalClassSnapshot(
            holidays = emptyMap(),
            template = listOf(LocalTemplateEntry(date.dayOfWeek.value, 1, "History")),
            bells = mapOf(1 to defaultBells, 2 to alteredBells),
            defaultBellScheduleId = 1,
            dayEdits = mapOf(date to LocalDayEdit(DayKind.SHORTENED, bellScheduleId = 2)),
        )
        val slots = original.datedSlots(date)
        assertEquals(listOf(1, 2), slots.map(LocalDatedSlot::index))
        assertTrue(slots[0].occupiedInTemplate)
        assertFalse(slots[1].occupiedInTemplate)
        val replacement = LocalLessonEdit(1, LocalLessonAction.REPLACE, subject = "Art", room = "20")
        val replaced = original.withDatedLessonEdit(date, 1, replacement)
        assertEquals("Art", replaced.datedSlots(date).first().lesson?.subject)
        assertEquals("20", replaced.datedSlots(date).first().lesson?.room)
        val entry = original.template.single()
        assertEquals(null, replaced.firstDatedDependencyOn(entry))
        val cancellation = LocalLessonEdit(1, LocalLessonAction.CANCEL)
        val cancelled = replaced.withDatedLessonEdit(date, 1, cancellation)
        assertTrue(cancelled.datedSlots(date).first().lesson?.isCancelled == true)
        assertEquals(date, cancelled.firstDatedDependencyOn(entry))
        assertEquals("History", cancelled.withDatedLessonEdit(date, 1, null).datedSlots(date).first().lesson?.subject)

        val edit = LocalLessonEdit(2, LocalLessonAction.ADD, subject = "Geography")
        val changed = original.withDatedLessonEdit(date, 2, edit)
        assertEquals("Geography", changed.datedSlots(date).last().lesson?.subject)
        assertEquals(original.template, changed.template)

        val off = changed.copy(dayEdits = mapOf(date to LocalDayEdit(DayKind.DAY_OFF)))
        val retained = off.datedSlots(date).single()
        assertEquals(edit, retained.authoredEdit)
        assertFalse(retained.canChange)
        assertTrue(off.withDatedLessonEdit(date, 2, null).lessonEdits.isEmpty())
    }
}
