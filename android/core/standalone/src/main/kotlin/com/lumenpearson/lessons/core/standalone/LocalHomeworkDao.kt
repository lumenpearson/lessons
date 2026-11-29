package com.lumenpearson.lessons.core.standalone

import android.icu.lang.UCharacter
import androidx.room.Dao
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import java.time.LocalDate

@Entity(
    tableName = "authored_homework",
    indices = [Index(value = ["classSlot", "dateEpoch", "subjectKey"], unique = true)],
    foreignKeys = [ForeignKey(entity = LocalClassRow::class, parentColumns = ["slot"],
        childColumns = ["classSlot"], onDelete = ForeignKey.CASCADE)],
)
internal data class HomeworkRow(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val classSlot: Int = 1,
    val dateEpoch: Long,
    val subjectKey: String,
    val subject: String,
    val text: String,
) {
    fun authored(): AuthoredHomework = AuthoredHomework(id, LocalDate.ofEpochDay(dateEpoch), subject, text)
}

@Dao
internal interface LocalHomeworkDao {
    @Query("SELECT * FROM authored_homework WHERE classSlot = 1 ORDER BY dateEpoch, subjectKey")
    suspend fun read(): List<HomeworkRow>

    @Query(
        "SELECT EXISTS(SELECT 1 FROM authored_homework " +
            "WHERE classSlot = 1 AND dateEpoch = :date AND subjectKey = :key)",
    )
    suspend fun exists(date: Long, key: String): Boolean

    @Insert
    suspend fun insert(row: HomeworkRow)
}

internal fun homeworkSubjectKey(subject: String): String = UCharacter.foldCase(subject.normalizedSubject(), true)

internal fun LocalHomeworkDraft.row(): HomeworkRow? {
    val cleanedSubject = subject.normalizedSubject()
    val cleanedText = text.cleanedText()
    val validDate = dueOn.year in 1..MAX_HOMEWORK_YEAR
    val validSubject = cleanedSubject.codePointCount(0, cleanedSubject.length) in 1..MAX_HOMEWORK_SUBJECT
    val validText = cleanedText.codePointCount(0, cleanedText.length) in 1..MAX_HOMEWORK_TEXT
    if (!validDate || !validSubject || !validText) return null
    return HomeworkRow(
        dateEpoch = dueOn.toEpochDay(),
        subjectKey = homeworkSubjectKey(cleanedSubject),
        subject = cleanedSubject,
        text = cleanedText,
    )
}

private fun String.normalizedSubject(): String = buildString {
    var pendingSpace = false
    this@normalizedSubject.codePoints().forEach { character ->
        if (UCharacter.isUWhiteSpace(character) || Character.isWhitespace(character)) {
            pendingSpace = isNotEmpty()
        } else if (UCharacter.isPrintable(character)) {
            if (pendingSpace) append(' ')
            appendCodePoint(character)
            pendingSpace = false
        }
    }
}

private fun String.cleanedText(): String = buildString {
    this@cleanedText.codePoints().forEach { character ->
        val allowedSeparator = character == ' '.code || character == '\n'.code
        val printable = UCharacter.isPrintable(character) && !UCharacter.isUWhiteSpace(character)
        if (allowedSeparator || printable) appendCodePoint(character)
    }
}.trim()

private const val MAX_HOMEWORK_YEAR = 9999
private const val MAX_HOMEWORK_SUBJECT = 120
private const val MAX_HOMEWORK_TEXT = 4000
