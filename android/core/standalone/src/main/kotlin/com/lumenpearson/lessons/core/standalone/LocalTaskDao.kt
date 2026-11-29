package com.lumenpearson.lessons.core.standalone

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "authored_task",
    indices = [Index(value = ["classSlot"]), Index(value = ["homeworkId"])],
    foreignKeys = [
        ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
            childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = HomeworkRow::class, parentColumns = ["id"],
            childColumns = ["homeworkId"], onDelete = ForeignKey.SET_NULL),
    ],
)
internal data class LocalTaskRow(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val classSlot: Int = 1,
    val revision: Long = 1,
    val title: String,
    val notes: String,
    val dueDay: Long?,
    val dueNano: Long?,
    val priority: Int,
    val completedAt: Long? = null,
    val homeworkId: Long? = null,
) {
    fun authored(): AuthoredLocalTask = AuthoredLocalTask(
        id = id,
        revision = revision,
        completedAt = completedAt?.let(Instant::ofEpochMilli),
        homeworkId = homeworkId,
        draft = LocalTaskDraft(
            title = title,
            notes = notes,
            dueOn = dueDay?.let(LocalDate::ofEpochDay),
            dueAt = dueNano?.let(LocalTime::ofNanoOfDay),
            priority = LocalTaskPriority.entries.first { it.rank == priority },
        ),
    )
}

@Dao
internal interface LocalTaskDao {
    @Query(
        """
        SELECT * FROM authored_task WHERE classSlot = 1 AND (:includeCompleted OR completedAt IS NULL)
        ORDER BY completedAt IS NOT NULL, dueDay IS NULL, dueDay, dueNano IS NULL, dueNano, priority DESC, id
        """,
    )
    fun observe(includeCompleted: Boolean): Flow<List<LocalTaskRow>>

    @Query("SELECT * FROM authored_task WHERE classSlot = 1 AND id = :id")
    suspend fun find(id: Long): LocalTaskRow?

    @Insert
    suspend fun insert(row: LocalTaskRow)

    @Update
    suspend fun update(row: LocalTaskRow)

    @Query("DELETE FROM authored_task WHERE classSlot = 1 AND id = :id AND revision = :revision")
    suspend fun delete(id: Long, revision: Long): Int
}
