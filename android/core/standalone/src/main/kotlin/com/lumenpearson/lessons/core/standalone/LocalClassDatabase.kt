package com.lumenpearson.lessons.core.standalone

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

@Database(
    entities = [LocalClassRow::class, SubjectRow::class, BellScheduleRow::class, BellPeriodRow::class,
        TemplateRow::class, TermRow::class, DayEditRow::class, LessonEditRow::class, HolidayRow::class,
        HomeworkRow::class, LocalTaskRow::class],
    version = 4,
    exportSchema = true,
    autoMigrations = [AutoMigration(from = 1, to = 2), AutoMigration(from = 2, to = 3)],
)
internal abstract class LocalClassDatabase : RoomDatabase() {
    abstract fun classDao(): LocalClassDao
    abstract fun templateDao(): LocalTemplateDao
    abstract fun editsDao(): LocalEditsDao
    abstract fun homeworkDao(): LocalHomeworkDao
    abstract fun taskDao(): LocalTaskDao

    companion object {
        const val NAME: String = "standalone-class.db"

        // These rows are the only authored copy; every future version needs an explicit migration.
        fun build(context: Context): LocalClassDatabase =
            build(context, LocalClassDatabase::class.java)

        internal fun <T : RoomDatabase> build(context: Context, schema: Class<T>): T =
            Room.databaseBuilder(context.applicationContext, schema, NAME)
                .addMigrations(AddTaskHomeworkReference)
                .build()
    }
}

private val AddTaskHomeworkReference = object : Migration(3, 4) {
    override fun migrate(connection: SQLiteConnection) {
        // Rebuilding the table would let SQLite reuse IDs of deleted tasks after the upgrade.
        connection.execSQL(
            "ALTER TABLE authored_task ADD COLUMN homeworkId INTEGER " +
                "REFERENCES authored_homework(id) ON DELETE SET NULL",
        )
        connection.execSQL(
            "CREATE INDEX IF NOT EXISTS index_authored_task_homeworkId ON authored_task(homeworkId)",
        )
    }
}
