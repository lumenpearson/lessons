package com.lumenpearson.lessons.core.standalone

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction

@Dao
internal abstract class LocalEditsDao {
    @Query("SELECT * FROM authored_term WHERE classSlot = 1 ORDER BY openingYear, position")
    abstract suspend fun terms(): List<TermRow>

    @Query("SELECT * FROM authored_day_edit WHERE classSlot = 1 ORDER BY dateEpoch")
    abstract suspend fun days(): List<DayEditRow>

    @Query("SELECT * FROM authored_lesson_edit WHERE classSlot = 1 ORDER BY dateEpoch, position")
    abstract suspend fun lessons(): List<LessonEditRow>

    @Query("SELECT * FROM authored_holiday WHERE classSlot = 1 ORDER BY monthDay")
    abstract suspend fun holidays(): List<HolidayRow>

    @Insert
    abstract suspend fun insert(
        terms: List<TermRow>, days: List<DayEditRow>, lessons: List<LessonEditRow>, holidays: List<HolidayRow>,
    )

    @Query("DELETE FROM authored_term WHERE classSlot = 1")
    abstract suspend fun deleteTerms()

    @Query("DELETE FROM authored_day_edit WHERE classSlot = 1")
    abstract suspend fun deleteDays()

    @Query("DELETE FROM authored_lesson_edit WHERE classSlot = 1")
    abstract suspend fun deleteLessons()

    @Query("DELETE FROM authored_holiday WHERE classSlot = 1")
    abstract suspend fun deleteHolidays()

    @Transaction
    open suspend fun readRows(): EditRows = EditRows(terms(), days(), lessons(), holidays())
}
