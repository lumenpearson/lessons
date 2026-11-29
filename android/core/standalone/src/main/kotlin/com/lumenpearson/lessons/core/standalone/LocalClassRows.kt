package com.lumenpearson.lessons.core.standalone

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// Structural keys identify authored slots across revisions; position preserves input list order.
@Entity(
    tableName = "authored_class",
    indices = [Index(value = ["classId"], unique = true), Index(value = ["defaultBellScheduleId"])],
    foreignKeys = [ForeignKey(entity = BellScheduleRow::class, parentColumns = ["scheduleId"],
        childColumns = ["defaultBellScheduleId"], deferred = true)],
)
internal data class LocalClassRow(
    @PrimaryKey val slot: Int = 1,
    val classId: String,
    val name: String,
    val timeZoneId: String,
    val revision: Long,
    val committedAtMillis: Long,
    val defaultBellScheduleId: Int?,
)

@Entity(
    tableName = "authored_subject", indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class SubjectRow(
    @PrimaryKey val name: String,
    val teacher: String?,
    val color: String?,
    val classSlot: Int = 1,
)

@Entity(
    tableName = "authored_bells", indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class BellScheduleRow(@PrimaryKey val scheduleId: Int, val classSlot: Int = 1)

@Entity(
    tableName = "authored_bell_period", primaryKeys = ["scheduleId", "lessonIndex"],
    foreignKeys = [ForeignKey(entity = BellScheduleRow::class, parentColumns = ["scheduleId"],
        childColumns = ["scheduleId"], onDelete = ForeignKey.CASCADE)],
)
internal data class BellPeriodRow(
    val scheduleId: Int, val lessonIndex: Int, val startsAt: String, val endsAt: String, val position: Int,
)

@Entity(
    tableName = "authored_template", primaryKeys = ["weekday", "lessonIndex", "parity"],
    indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class TemplateRow(
    val weekday: Int, val lessonIndex: Int, val parity: String, val subject: String,
    val room: String?, val teacher: String?, val position: Int, val classSlot: Int = 1,
)

@Entity(
    tableName = "authored_term", primaryKeys = ["openingYear", "termIndex"],
    indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class TermRow(
    val openingYear: Int, val termIndex: Int, val kind: String, val startsOn: Long, val endsOn: Long,
    val position: Int, val classSlot: Int = 1,
)

@Entity(
    tableName = "authored_day_edit", indices = [Index(value = ["classSlot"]), Index(value = ["bellScheduleId"])],
    foreignKeys = [
        ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
            childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = BellScheduleRow::class, parentColumns = ["scheduleId"],
            childColumns = ["bellScheduleId"], deferred = true),
    ],
)
internal data class DayEditRow(
    @PrimaryKey val dateEpoch: Long, val kind: String, val bellScheduleId: Int?, val note: String?,
    val classSlot: Int = 1,
)

@Entity(
    tableName = "authored_lesson_edit", primaryKeys = ["dateEpoch", "lessonIndex"],
    indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class LessonEditRow(
    val dateEpoch: Long, val lessonIndex: Int, val action: String, val subject: String?, val room: String?,
    val teacher: String?, val note: String?, val position: Int, val classSlot: Int = 1,
)

@Entity(
    tableName = "authored_holiday", indices = [Index(value = ["classSlot"])],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class HolidayRow(
    @PrimaryKey val monthDay: String, val code: String, val title: String, val stopsLessons: Boolean,
    val classSlot: Int = 1,
)
