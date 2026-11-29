package com.lumenpearson.lessons.core.standalone

import android.app.Application
import android.content.Context
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class, manifest = Config.NONE)
class LocalPersonalTaskStoreTest {
    private val context: Context = RuntimeEnvironment.getApplication()

    @After
    fun closeDatabase() {
        context.deleteDatabase(LocalClassDatabase.NAME)
    }

    @Test
    fun `personal tasks retain assignments and order open work across reopen`() = runBlocking {
        val day = LocalDate.of(2026, 11, 30)
        val completedAt = Instant.parse("2026-11-29T10:00:00Z")
        val clock = Clock.fixed(completedAt, ZoneOffset.UTC)
        val revised = LocalTaskDraft(
            "Submit the revised paper", "Bring a printed copy", day, LocalTime.of(16, 0), LocalTaskPriority.LOW,
        )
        createWithAssignment(day)

        LocalClassStore.open(context, clock).use { classes ->
            val tasks = classes.tasks
            val late = LocalTaskDraft("  Buy  a notebook  ", dueOn = day, dueAt = LocalTime.of(20, 0))
            val early = LocalTaskDraft("Return the book", dueOn = day, dueAt = LocalTime.of(17, 0))
            val urgent = early.copy(title = "Submit the paper", priority = LocalTaskPriority.HIGH)
            val undated = LocalTaskDraft("Ask about the trip")
            for (draft in listOf(late, early, urgent, undated)) {
                assertEquals(LocalTaskWrite.COMMITTED, tasks.create(draft))
            }
            val open = tasks.observe(includeCompleted = false).first()
            assertEquals(
                listOf(urgent.title, early.title, "Buy a notebook", undated.title),
                open.map { it.draft.title },
            )
            val first = open.first()
            assertEquals(LocalTaskWrite.COMMITTED, tasks.update(first.id, first.revision, revised))
            val edited = tasks.observe(includeCompleted = false).first().first()
            assertEquals(first.id, edited.id)
            assertEquals(revised, edited.draft)
            assertEquals(LocalTaskWrite.COMMITTED, tasks.setCompleted(edited.id, edited.revision, true))
            assertEquals(LocalTaskWrite.CONFLICT, tasks.update(edited.id, edited.revision, early))
            val all = tasks.observe(includeCompleted = true).first()
            assertEquals(first.id, all.last().id)
            assertEquals(completedAt, all.last().completedAt)
            assertEquals(3, tasks.observe(includeCompleted = false).first().size)
            assertEquals(listOf("Finish the exercise"), classes.read()?.homework?.map { it.text })
            assertEquals(2L, classes.read()?.revision)
        }

        LocalClassStore.open(context, clock).use { classes ->
            val tasks = classes.tasks
            val all = tasks.observe(includeCompleted = true).first()
            val completed = all.last()
            assertEquals(completedAt, completed.completedAt)
            assertEquals(revised, completed.draft)
            assertEquals(LocalTaskWrite.COMMITTED, tasks.setCompleted(completed.id, completed.revision, false))
            val open = tasks.observe(includeCompleted = false).first()
            assertEquals(completed.id, open.first().id)
            assertTrue(open.all { it.completedAt == null })
            assertEquals(LocalTaskWrite.COMMITTED, tasks.remove(open.first().id, open.first().revision))
            assertEquals(3, tasks.observe(includeCompleted = true).first().size)
        }
    }

    @Test
    fun `homework link survives reopen and detaches without removing the task`() = runBlocking {
        val day = LocalDate.of(2026, 11, 30)
        val draft = LocalTaskDraft("Finish the exercise", dueOn = day)
        createWithAssignment(day, version = 3)

        val linked = LocalClassStore.open(context).use { classes ->
            val tasks = classes.tasks
            val authored = checkNotNull(classes.read())
            val assignment = authored.homework.single()
            val source = LocalHomeworkSource(assignment.id, authored.revision)
            val legacy = tasks.observe(includeCompleted = true).first().single()
            assertEquals("Existing task", legacy.draft.title)
            assertNull(legacy.homeworkId)
            assertEquals(LocalTaskWrite.CONFLICT, tasks.create(draft, source.copy(classRevision = 1L)))
            assertEquals(LocalTaskWrite.CONFLICT, tasks.create(draft, source.copy(id = assignment.id + 1)))
            assertEquals(LocalTaskWrite.COMMITTED, tasks.create(draft, source))
            val task = tasks.observe(includeCompleted = true).first().first()
            assertEquals(3L, task.id)
            assertEquals(assignment.id, task.homeworkId)
            assertEquals(authored.revision, classes.read()?.revision)
            task
        }

        LocalClassStore.open(context).use { classes ->
            val tasks = classes.tasks
            val authored = checkNotNull(classes.read())
            val reopened = tasks.observe(includeCompleted = true).first().first()
            assertEquals(linked, reopened)
            val editedDraft = draft.copy(notes = "Page 42")
            assertEquals(LocalTaskWrite.COMMITTED, tasks.update(reopened.id, reopened.revision, editedDraft))
            val edited = tasks.observe(includeCompleted = true).first().first()
            assertEquals(reopened.homeworkId, edited.homeworkId)
            assertEquals(editedDraft, edited.draft)
            val removal = classes.removeHomework(authored.revision, authored.homework.single().id)
            assertTrue(removal is LocalEditResult.Committed)
            assertNull(tasks.observe(includeCompleted = true).first().first().homeworkId)
            val updated = draft.copy(title = "Finish on paper")
            assertEquals(LocalTaskWrite.COMMITTED, tasks.update(edited.id, edited.revision, updated))
            val detached = tasks.observe(includeCompleted = true).first().first()
            assertEquals(linked.id, detached.id)
            assertEquals(updated, detached.draft)
            assertNull(detached.homeworkId)
            assertEquals(2, tasks.observe(includeCompleted = true).first().size)
        }
    }

    private fun createWithAssignment(day: LocalDate, version: Int = 2) {
        context.createLegacyClassDatabase(version) { database ->
            database.execSQL(
                """
                INSERT INTO authored_class (slot, classId, name, timeZoneId, revision, committedAtMillis)
                VALUES (1, ?, 'Class A', 'Europe/Moscow', 2, 0)
                """.trimIndent(),
                arrayOf(UUID.randomUUID().toString()),
            )
            database.execSQL(
                """
                INSERT INTO authored_homework (classSlot, dateEpoch, subjectKey, subject, text)
                VALUES (1, ?, 'math', 'Math', 'Finish the exercise')
                """.trimIndent(),
                arrayOf(day.toEpochDay()),
            )
            if (version == 3) {
                database.execSQL(
                    "INSERT INTO authored_task (classSlot, revision, title, notes, priority) " +
                        "VALUES (1, 1, 'Existing task', '', 1), (1, 1, 'Retired task', '', 1)",
                )
                database.execSQL("DELETE FROM authored_task WHERE id = 2")
            }
        }
    }
}
