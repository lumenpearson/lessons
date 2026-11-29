package com.lumenpearson.lessons.core.standalone

import android.app.Application
import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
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
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.MonthDay
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

// Robolectric includes the test method in the sandbox path. Keep the database and WAL path short on Windows.
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class, manifest = Config.NONE)
class LocalClassStoreTest {
    private val context: Context = RuntimeEnvironment.getApplication()
    private val clock = Clock.fixed(Instant.parse("2026-11-26T12:00:00Z"), ZoneOffset.UTC)
    private var database: LocalClassDatabase? = null

    @After
    fun closeDatabase() {
        database?.close()
        context.deleteDatabase(LocalClassDatabase.NAME)
    }

    @Test
    fun `authored class survives reopening`() = runBlocking {
        val store = store()
        assertNull(store.read())
        val saved = committed(store.create(draft()))
        assertEquals(UUID.fromString("3ab613d1-fc32-45d2-9bea-d5c203c42c84"), saved.classId)
        assertEquals(1L, saved.revision)
        assertEquals(clock.instant(), saved.committedAt)
        assertEquals(draft(), saved.draft)
        database?.close()
        database = null
        assertEquals(saved, store().read())
    }

    @Test
    fun `failed writes preserve revision`() = runBlocking {
        val store = store()
        val original = committed(store.create(draft()))
        assertEquals(LocalEditResult.Conflict(1L), store.create(draft("Duplicate")))
        assertEquals(LocalEditResult.Conflict(1L), store.update(0L, draft("Stale")))
        val schedule = draft().schedule
        val overlap = schedule.template + schedule.template.first().copy(parity = LocalWeekParity.ODD)
        val invalid = draft().copy(schedule = schedule.copy(template = overlap))
        assertInvalidUnchanged(store, original, invalid, LocalClassValidationError.TEMPLATE)
        val invalidZone = draft().copy(timeZoneId = "No/SuchZone")
        assertInvalidUnchanged(store, original, invalidZone, LocalClassValidationError.TIME_ZONE)
        val danglingBells = draft().copy(schedule = schedule.copy(defaultBellScheduleId = 99))
        assertInvalidUnchanged(store, original, danglingBells, LocalClassValidationError.BELLS)
        val retained = assertSubstitutionWrites(store, original)
        val cancelAtCommit = object : Clock() {
            override fun getZone(): ZoneId = ZoneOffset.UTC
            override fun withZone(zone: ZoneId): Clock = this
            override fun instant(): Instant = throw CancellationException("cancel before commit")
        }
        try {
            val cancelled = draft("Cancelled").copy(
                schedule = retained.draft.schedule.copy(template = emptyList(), subjects = emptyMap()),
            )
            LocalClassStore(checkNotNull(database), cancelAtCommit).update(retained.revision, cancelled)
            throw AssertionError("The cancelled write returned")
        } catch (_: CancellationException) {
            assertEquals(retained, store.read())
        }
    }

    @Test
    fun `observers see one revision`() = runBlocking {
        val store = store()
        val first = committed(store.create(draft()))
        val observed = mutableListOf<AuthoredLocalClass>()
        val ready = CompletableDeferred<Unit>()
        val observer = launch(Dispatchers.Default) {
            store.observe().filterNotNull().onEach { ready.complete(Unit) }.take(2).toList(observed)
        }
        withTimeout(5_000L) { ready.await() }
        val changed = draft("Class B").let {
            it.copy(schedule = it.schedule.copy(template = listOf(LocalTemplateEntry(2, 2, "History"))))
        }
        val second = committed(store.update(first.revision, changed))
        withTimeout(5_000L) { observer.join() }
        assertEquals(first.classId, second.classId)
        assertEquals(2L, second.revision)
        assertEquals(listOf(first, second), observed)
        assertEquals(changed, second.draft)
        assertEquals(second, store.read())
    }

    @Test
    fun `missing migration preserves data`() = runBlocking {
        val saved = committed(store().create(draft()))
        database?.close()
        database = null
        val future = LocalClassDatabase.build(context, FutureLocalClassDatabase::class.java)
        try {
            val refusal = assertThrows(IllegalStateException::class.java) { future.openHelper.writableDatabase }
            assertTrue(refusal.message.orEmpty().contains("migration", ignoreCase = true))
        } finally {
            future.close()
        }
        assertEquals(saved, store().read())
    }

    private fun store(): LocalClassStore {
        val db = database ?: LocalClassDatabase.build(context).also { database = it }
        return LocalClassStore(db, clock) { UUID.fromString("3ab613d1-fc32-45d2-9bea-d5c203c42c84") }
    }

    private fun committed(result: LocalEditResult): AuthoredLocalClass {
        assertTrue("Expected a committed write, got $result", result is LocalEditResult.Committed)
        return (result as LocalEditResult.Committed).value
    }

    private suspend fun assertInvalidUnchanged(
        store: LocalClassStore, original: AuthoredLocalClass,
        rejected: LocalClassDraft, reason: LocalClassValidationError,
    ) {
        assertEquals(LocalEditResult.Invalid(reason), store.update(original.revision, rejected))
        assertEquals(original, store.read())
    }

    private suspend fun assertSubstitutionWrites(
        store: LocalClassStore, original: AuthoredLocalClass,
    ): AuthoredLocalClass {
        val day = LocalDate.parse("2027-01-11")
        val schedule = original.draft.schedule.copy(termsByYear = emptyMap())
        val cancel = LocalLessonEdit(1, LocalLessonAction.CANCEL)
        val inherit = LocalLessonEdit(1, LocalLessonAction.REPLACE, room = "201")
        val empty = schedule.copy(template = emptyList(), lessonEdits = mapOf(day to listOf(cancel)))
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = empty),
            LocalClassValidationError.LESSON_EDITS)
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = empty.copy(
            lessonEdits = mapOf(day to listOf(inherit)))), LocalClassValidationError.LESSON_EDITS)
        // January 11 is odd under the school-year rule after ISO year 2026's week 53.
        val wrongParity = empty.copy(template = listOf(LocalTemplateEntry(1, 1, "Mathematics", LocalWeekParity.EVEN)))
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = wrongParity),
            LocalClassValidationError.LESSON_EDITS)
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = wrongParity.copy(
            lessonEdits = mapOf(day to listOf(inherit)))), LocalClassValidationError.LESSON_EDITS)
        val longDay = schedule.copy(dayEdits = mapOf(day to LocalDayEdit(DayKind.NORMAL, note = "n".repeat(501))))
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = longDay),
            LocalClassValidationError.DAY_EDITS)
        val longLesson = schedule.copy(lessonEdits = mapOf(day to listOf(
            LocalLessonEdit(1, LocalLessonAction.ADD, "History", note = "n".repeat(501)))))
        assertInvalidUnchanged(store, original, original.draft.copy(schedule = longLesson),
            LocalClassValidationError.LESSON_EDITS)
        val matching = empty.copy(
            template = listOf(LocalTemplateEntry(1, 1, "Mathematics", LocalWeekParity.ODD)),
            dayEdits = mapOf(day to LocalDayEdit(DayKind.NORMAL, note = "n".repeat(500))),
            lessonEdits = mapOf(day to listOf(cancel.copy(note = "n".repeat(500)))),
        )
        val accepted = committed(store.update(original.revision, original.draft.copy(schedule = matching)))
        val explicit = empty.copy(lessonEdits = mapOf(day to listOf(
            LocalLessonEdit(1, LocalLessonAction.REPLACE, subject = "History"))))
        return committed(store.update(accepted.revision, original.draft.copy(schedule = explicit)))
    }

    private fun draft(name: String = "Class A"): LocalClassDraft {
        val day = LocalDate.parse("2026-11-27")
        return LocalClassDraft(
            name = name,
            timeZoneId = "Asia/Novosibirsk",
            schedule = LocalClassSnapshot(
                holidays = mapOf(MonthDay.of(11, 4) to Holiday("unity", "Unity", true)),
                template = listOf(LocalTemplateEntry(1, 1, "Mathematics"), LocalTemplateEntry(2, 2, "No bell")),
                bells = mapOf(1 to listOf(LocalBellPeriod(1, LocalTime.of(9, 0), LocalTime.of(9, 45)))),
                defaultBellScheduleId = 1,
                subjects = mapOf("Mathematics" to LocalSubjectInfo("Ada", "#123456")),
                termsByYear = mapOf(2026 to listOf(Term(1, TermKind.QUARTER, LocalDate.of(2026, 9, 1), day))),
                dayEdits = mapOf(day to LocalDayEdit(DayKind.SHORTENED, 1, "Short day")),
                lessonEdits = mapOf(day to listOf(LocalLessonEdit(1, LocalLessonAction.ADD, "Mathematics"))),
            ),
        )
    }
}

/** Only the version changes so an unregistered upgrade must preserve the authored file. */
@Database(
    entities = [LocalClassRow::class, SubjectRow::class, BellScheduleRow::class, BellPeriodRow::class,
        TemplateRow::class, TermRow::class, DayEditRow::class, LessonEditRow::class, HolidayRow::class,
        HomeworkRow::class, LocalTaskRow::class],
    version = 5,
    exportSchema = false,
)
internal abstract class FutureLocalClassDatabase : RoomDatabase()
