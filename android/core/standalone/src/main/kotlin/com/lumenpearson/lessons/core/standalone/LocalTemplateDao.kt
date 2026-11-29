package com.lumenpearson.lessons.core.standalone

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction

@Dao
internal abstract class LocalTemplateDao {
    @Query("SELECT * FROM authored_subject WHERE classSlot = 1 ORDER BY name")
    abstract suspend fun subjects(): List<SubjectRow>

    @Query("SELECT * FROM authored_bells WHERE classSlot = 1 ORDER BY scheduleId")
    abstract suspend fun bells(): List<BellScheduleRow>

    @Query("SELECT * FROM authored_bell_period WHERE scheduleId IN " +
        "(SELECT scheduleId FROM authored_bells WHERE classSlot = 1) ORDER BY scheduleId, position")
    abstract suspend fun periods(): List<BellPeriodRow>

    @Query("SELECT * FROM authored_template WHERE classSlot = 1 ORDER BY position")
    abstract suspend fun entries(): List<TemplateRow>

    @Insert
    abstract suspend fun insert(
        subjects: List<SubjectRow>, bells: List<BellScheduleRow>,
        periods: List<BellPeriodRow>, entries: List<TemplateRow>,
    )

    @Query("DELETE FROM authored_template WHERE classSlot = 1")
    abstract suspend fun deleteEntries()

    @Query("DELETE FROM authored_subject WHERE classSlot = 1")
    abstract suspend fun deleteSubjects()

    @Query("DELETE FROM authored_bells WHERE classSlot = 1")
    abstract suspend fun deleteBells()

    @Transaction
    open suspend fun readRows(): TemplateRows = TemplateRows(subjects(), bells(), periods(), entries())
}
