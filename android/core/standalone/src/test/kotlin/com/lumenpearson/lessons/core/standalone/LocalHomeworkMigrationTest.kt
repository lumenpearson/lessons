package com.lumenpearson.lessons.core.standalone

import android.app.Application
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.HomeworkItem
import com.lumenpearson.lessons.core.model.local.LocalDayEdit
import java.io.File
import java.time.LocalDate
import java.util.UUID
import kotlinx.coroutines.runBlocking
import org.json.JSONArray
import org.json.JSONObject
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class, manifest = Config.NONE)
class LocalHomeworkMigrationTest {
    private val context: Context = RuntimeEnvironment.getApplication()

    @After
    fun closeDatabase() {
        context.deleteDatabase(LocalClassDatabase.NAME)
    }

    @Test
    fun `v1 class gains homework storage`() = runBlocking {
        val date = LocalDate.of(2026, 11, 27)
        val classId = UUID.fromString("3ab613d1-fc32-45d2-9bea-d5c203c42c84")
        createV1(classId, date)

        val database = LocalClassDatabase.build(context)
        val saved = try {
            val store = LocalClassStore(database)
            val authored = checkNotNull(store.read())
            assertEquals(classId, authored.classId)
            assertEquals(7L, authored.revision)
            assertEquals(LocalDayEdit(DayKind.DAY_OFF, note = "Original note"), authored.draft.schedule.dayEdits[date])
            database.openHelper.readableDatabase.query(
                "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'authored_homework'",
            ).use { cursor ->
                assertTrue("Opening the v1 class should add authored_homework", cursor.moveToFirst())
            }
            addAndRetainHomework(store, authored, date)
        } finally {
            database.close()
        }
        val reopened = LocalClassDatabase.build(context)
        try {
            assertEquals(saved, LocalClassStore(reopened).read())
            val window = LocalTimetableProjection().window(saved, date, 1).timetable
            val day = window.days.single()
            assertTrue(day.lessons.isEmpty())
            assertEquals(listOf(HomeworkItem("Мировая история", "№ 4\n§ 2")), day.homework)
            val nextSchoolDay = checkNotNull(window.nextSchoolDay)
            assertEquals(date.plusDays(3), nextSchoolDay.date)
            assertEquals(listOf(HomeworkItem("Мировая история", "Read chapter 3")), nextSchoolDay.homework)
        } finally {
            reopened.close()
        }
    }

    @Test
    fun `homework edits preserve identity and removals reject stale revisions`() = runBlocking {
        val date = LocalDate.of(2026, 11, 27)
        createV1(UUID.randomUUID(), date)
        val original = LocalHomeworkDraft(date, "History", "Read chapter 1")
        val other = LocalHomeworkDraft(date, "Math", "Exercise 5")
        val expected = LocalClassStore.open(context).use { store ->
            val initial = committed(store.addHomework(7, original))
            val target = initial.homework.single()
            val both = committed(store.addHomework(initial.revision, other))
            assertEquals(
                LocalEditResult.Invalid(LocalClassValidationError.HOMEWORK),
                store.updateHomework(both.revision, target.id, original.copy(subject = " MATH ")),
            )
            assertEquals(both, store.read())

            val edited = committed(
                store.updateHomework(both.revision, target.id, original.copy(text = "Read chapter 2")),
            )
            assertEquals(both.revision + 1, edited.revision)
            assertEquals(target.copy(text = "Read chapter 2"), edited.homework.first { it.id == target.id })
            assertEquals(
                LocalEditResult.Conflict(edited.revision),
                store.updateHomework(both.revision, target.id, original),
            )
            assertEquals(LocalEditResult.Conflict(edited.revision), store.removeHomework(both.revision, target.id))
            assertEquals(edited, store.read())

            val removed = committed(store.removeHomework(edited.revision, target.id))
            assertEquals(edited.revision + 1, removed.revision)
            assertEquals(both.homework.filterNot { it.id == target.id }, removed.homework)
            assertEquals(
                LocalEditResult.Conflict(removed.revision),
                store.removeHomework(removed.revision, target.id),
            )
            removed
        }
        LocalClassStore.open(context).use { store ->
            assertEquals(expected, store.read())
            val day = LocalTimetableProjection().window(expected, date, 1).timetable.days.single()
            assertEquals(listOf(HomeworkItem(other.subject, other.text)), day.homework)
        }
    }

    private suspend fun addAndRetainHomework(
        store: LocalClassStore,
        original: AuthoredLocalClass,
        date: LocalDate,
    ): AuthoredLocalClass {
        val draft = LocalHomeworkDraft(date, "  МИРОВАЯ  ИСТОРИЯ ", " № 4\n§ 2 ")
        val withHomework = committed(store.addHomework(original.revision, draft))
        val assignment = withHomework.homework.single()
        assertTrue(assignment.id > 0)
        assertEquals("Мировая история", assignment.subject)
        assertEquals(8L, withHomework.revision)
        assertEquals(
            LocalEditResult.Invalid(LocalClassValidationError.HOMEWORK),
            store.addHomework(withHomework.revision, draft.copy(subject = "мировая\u00A0история")),
        )
        assertEquals(LocalEditResult.Conflict(8L), store.update(original.revision, original.draft))
        val next = draft.copy(dueOn = date.plusDays(3), text = "Read chapter 3")
        val withNext = committed(store.addHomework(withHomework.revision, next))
        val retained = committed(store.update(withNext.revision, withNext.draft.copy(name = "Class B")))
        assertEquals(withNext.homework, retained.homework)
        return retained
    }

    private fun committed(result: LocalEditResult): AuthoredLocalClass {
        check(result is LocalEditResult.Committed) { "Expected the authored write to commit: $result" }
        return result.value
    }

    private fun createV1(classId: UUID, date: LocalDate) {
        context.createLegacyClassDatabase(1) { database ->
            database.execSQL(
                """
                INSERT INTO authored_class (slot, classId, name, timeZoneId, revision, committedAtMillis)
                VALUES (1, ?, 'Class A', 'Europe/Moscow', 7, 0)
                """.trimIndent(),
                arrayOf(classId.toString()),
            )
            database.execSQL(
                "INSERT INTO authored_day_edit (dateEpoch, kind, note, classSlot) " +
                    "VALUES (?, 'DAY_OFF', 'Original note', 1)",
                arrayOf(date.toEpochDay()),
            )
            createTeachingMonday(database)
        }
    }

    private fun createTeachingMonday(database: SQLiteDatabase) {
        database.execSQL("INSERT INTO authored_bells (scheduleId, classSlot) VALUES (1, 1)")
        database.execSQL("UPDATE authored_class SET defaultBellScheduleId = 1 WHERE slot = 1")
        database.execSQL(
            "INSERT INTO authored_bell_period (scheduleId, lessonIndex, startsAt, endsAt, position) " +
                "VALUES (1, 1, '09:00', '09:45', 0)",
        )
        database.execSQL(
            "INSERT INTO authored_template (weekday, lessonIndex, parity, subject, position, classSlot) " +
                "VALUES (1, 1, 'ANY', 'Мировая история', 0, 1)",
        )
    }
}

internal fun Context.createLegacyClassDatabase(version: Int, seed: (SQLiteDatabase) -> Unit) {
    val schemaFile = File("schemas/${LocalClassDatabase::class.java.name}/$version.json")
    val schema = JSONObject(schemaFile.readText()).getJSONObject("database")
    openOrCreateDatabase(LocalClassDatabase.NAME, Context.MODE_PRIVATE, null).use { database ->
        val entities = schema.getJSONArray("entities")
        for (index in 0 until entities.length()) {
            createLegacyEntity(database, entities.getJSONObject(index))
        }
        val setup = schema.getJSONArray("setupQueries")
        for (index in 0 until setup.length()) database.execSQL(setup.getString(index))
        seed(database)
        database.version = schema.getInt("version")
    }
}

private fun createLegacyEntity(database: SQLiteDatabase, entity: JSONObject) {
    val name = entity.getString("tableName")
    database.execSQL(entity.getString("createSql").replace("\${TABLE_NAME}", name))
    val indices = entity.optJSONArray("indices") ?: JSONArray()
    for (index in 0 until indices.length()) {
        val createIndex = indices.getJSONObject(index).getString("createSql")
        database.execSQL(createIndex.replace("\${TABLE_NAME}", name))
    }
}
