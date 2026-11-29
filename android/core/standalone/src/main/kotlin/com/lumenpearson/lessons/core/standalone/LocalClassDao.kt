package com.lumenpearson.lessons.core.standalone

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
internal interface LocalClassDao {
    @Query("SELECT * FROM authored_class WHERE slot = 1")
    fun observe(): Flow<LocalClassRow?>

    @Query("SELECT * FROM authored_class WHERE slot = 1")
    suspend fun read(): LocalClassRow?

    @Insert
    suspend fun insert(row: LocalClassRow)

    @Update
    suspend fun update(row: LocalClassRow)
}
