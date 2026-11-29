package com.lumenpearson.lessons.core.standalone

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LocalClassRow::class, SubjectRow::class, BellScheduleRow::class, BellPeriodRow::class,
        TemplateRow::class, TermRow::class, DayEditRow::class, LessonEditRow::class, HolidayRow::class],
    version = 1,
    exportSchema = true,
)
internal abstract class LocalClassDatabase : RoomDatabase() {
    abstract fun classDao(): LocalClassDao
    abstract fun templateDao(): LocalTemplateDao
    abstract fun editsDao(): LocalEditsDao

    companion object {
        const val NAME: String = "standalone-class.db"

        // These rows are the only authored copy; every future version needs an explicit migration.
        fun build(context: Context): LocalClassDatabase =
            build(context, LocalClassDatabase::class.java)

        internal fun <T : RoomDatabase> build(context: Context, schema: Class<T>): T =
            Room.databaseBuilder(context.applicationContext, schema, NAME).build()
    }
}
