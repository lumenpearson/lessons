package com.lumenpearson.lessons.core.model.local

import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.DayOffReason
import com.lumenpearson.lessons.core.model.Holiday
import com.lumenpearson.lessons.core.model.Lesson
import com.lumenpearson.lessons.core.model.SchoolDay
import com.lumenpearson.lessons.core.model.Term
import com.lumenpearson.lessons.core.model.TermKind
import java.time.LocalDate
import java.time.LocalTime
import java.time.MonthDay
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.int
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class LocalScheduleResolverTest(
    private val name: String,
    private val fixture: JsonObject,
) {
    @Test
    fun `authored schedule matches the shared resolved days`() {
        val snapshot = fixture.objectAt("input").snapshot()
        val request = fixture.objectAt("resolve")
        val expected = fixture.objectsAt("expected_days").map { it.schoolDay() }
        assertEquals(
            name,
            expected,
            LocalScheduleResolver.resolve(snapshot, request.dateAt("start"), request.intAt("days")),
        )
        for (query in fixture.objectsAt("next_queries")) {
            assertEquals(
                "$name after ${query["after"]}",
                query.optionalObjectAt("expected")?.schoolDay(),
                LocalScheduleResolver.nextSchoolDay(snapshot, query.dateAt("after")),
            )
        }
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun fixtures(): List<Array<Any>> {
            val stream = LocalScheduleResolverTest::class.java.getResourceAsStream("/local-core/schedule.json")
            val json = checkNotNull(stream).bufferedReader(Charsets.UTF_8).use { it.readText() }
            val corpus = Json.parseToJsonElement(json).jsonObject
            check(corpus.intAt("schema_version") == 1)
            return corpus.objectsAt("cases").map { arrayOf<Any>(it.stringAt("name"), it) }
        }
    }
}

private fun JsonObject.snapshot(): LocalClassSnapshot = LocalClassSnapshot(
    template = objectsAt("template").map {
        LocalTemplateEntry(
            weekday = it.intAt("weekday"), index = it.intAt("index"), subject = it.stringAt("subject"),
            parity = LocalWeekParity.valueOf(it.stringAt("parity").uppercase()),
            room = it.optionalStringAt("room"), teacher = it.optionalStringAt("teacher"),
        )
    },
    bells = objectAt("bells").map { (key, value) ->
        key.toInt() to value.objectList().map {
            LocalBellPeriod(it.intAt("index"), it.timeAt("starts_at"), it.timeAt("ends_at"))
        }
    }.toMap(),
    defaultBellScheduleId = intAt("default_bell_schedule_id"),
    subjects = objectsAt("subjects").associate {
        it.stringAt("name") to LocalSubjectInfo(it.optionalStringAt("teacher"), it.optionalStringAt("color"))
    },
    termsByYear = objectAt("terms").map { (key, value) ->
        key.toInt() to value.objectList().map {
            Term(
                it.intAt("index"), TermKind.valueOf(it.stringAt("kind").uppercase()),
                it.dateAt("starts_on"), it.dateAt("ends_on"),
            )
        }
    }.toMap(),
    dayEdits = objectsAt("day_edits").associate {
        it.dateAt("date") to LocalDayEdit(
            DayKind.valueOf(it.stringAt("kind").uppercase()),
            it["bell_schedule_id"]?.jsonPrimitive?.intOrNull, it.optionalStringAt("note"),
        )
    },
    lessonEdits = objectsAt("lesson_edits").groupBy { it.dateAt("date") }.mapValues { (_, edits) ->
        edits.map {
            LocalLessonEdit(
                index = it.intAt("index"), action = LocalLessonAction.valueOf(it.stringAt("action").uppercase()),
                subject = it.optionalStringAt("subject"), room = it.optionalStringAt("room"),
                teacher = it.optionalStringAt("teacher"), note = it.optionalStringAt("note"),
            )
        }
    },
    holidays = objectsAt("holidays").associate {
        MonthDay.of(it.intAt("month"), it.intAt("day")) to it.holiday()
    },
)

private fun JsonObject.schoolDay(): SchoolDay = SchoolDay(
    date = dateAt("date"), weekday = intAt("weekday"),
    kind = DayKind.valueOf(stringAt("kind").uppercase()),
    lessons = objectsAt("lessons").map {
        Lesson(
            index = it.intAt("index"), subject = it.stringAt("subject"),
            startsAt = it.timeAt("starts_at"), endsAt = it.timeAt("ends_at"),
            room = it.optionalStringAt("room"), teacher = it.optionalStringAt("teacher"),
            colorHex = it.optionalStringAt("color"),
            isReplaced = it.getValue("is_replaced").jsonPrimitive.boolean,
            isCancelled = it.getValue("is_cancelled").jsonPrimitive.boolean,
            note = it.optionalStringAt("note"),
        )
    },
    note = optionalStringAt("note"),
    holiday = optionalObjectAt("holiday")?.holiday(),
    offReason = optionalStringAt("off_reason")?.let { DayOffReason.valueOf(it.uppercase()) },
)

private fun JsonObject.holiday(): Holiday =
    Holiday(stringAt("code"), stringAt("title"), getValue("stops_lessons").jsonPrimitive.boolean)

private fun JsonObject.stringAt(key: String): String = checkNotNull(optionalStringAt(key))

private fun JsonObject.optionalStringAt(key: String): String? = this[key]?.jsonPrimitive?.contentOrNull

private fun JsonObject.intAt(key: String): Int = getValue(key).jsonPrimitive.int

private fun JsonObject.dateAt(key: String): LocalDate = LocalDate.parse(stringAt(key))

private fun JsonObject.timeAt(key: String): LocalTime = LocalTime.parse(stringAt(key))

private fun JsonObject.optionalObjectAt(key: String): JsonObject? =
    this[key]?.takeUnless { it == JsonNull }?.jsonObject

private fun JsonObject.objectAt(key: String): JsonObject = getValue(key).jsonObject

private fun JsonObject.objectsAt(key: String): List<JsonObject> = getValue(key).objectList()

private fun JsonElement.objectList(): List<JsonObject> = jsonArray.map { it.jsonObject }
