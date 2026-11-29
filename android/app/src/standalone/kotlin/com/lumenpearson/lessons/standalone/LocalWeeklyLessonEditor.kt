package com.lumenpearson.lessons.standalone

import android.database.sqlite.SQLiteException
import androidx.activity.compose.BackHandler
import androidx.annotation.StringRes
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.designsystem.theme.ScreenPadding
import com.lumenpearson.lessons.core.model.local.LocalBellPeriod
import com.lumenpearson.lessons.core.model.local.LocalTemplateEntry
import com.lumenpearson.lessons.core.model.local.LocalWeekParity
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import java.time.DayOfWeek
import java.time.LocalTime
import java.time.format.TextStyle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

private val LessonFormSpacing = 16.dp
private val LessonChipSpacing = 8.dp

@Composable
internal fun LocalWeeklyLessonEditor(
    store: LocalClassStore,
    revision: Long,
    onClose: () -> Unit,
) {
    var day by rememberSaveable { mutableIntStateOf(DayOfWeek.MONDAY.value) }
    var period by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    var parity by rememberSaveable { mutableStateOf(LocalWeekParity.ANY) }
    var start by rememberSaveable { mutableStateOf("") }
    var end by rememberSaveable { mutableStateOf("") }
    var saving by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    BackHandler { if (!saving) onClose() }
    val locale = LocalContext.current.resources.configuration.locales[0]
    val fieldsEntered = listOf(subject, period, start, end).all(String::isNotBlank)

    Scaffold { padding ->
        Column(
            Modifier.padding(padding).imePadding().verticalScroll(rememberScrollState()).padding(ScreenPadding),
            verticalArrangement = Arrangement.spacedBy(LessonFormSpacing),
        ) {
            Text(correctedString(R.string.standalone_add_lesson), style = MaterialTheme.typography.headlineMedium)
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(LessonChipSpacing),
            ) {
                for (weekday in DayOfWeek.values()) {
                    FilterChip(
                        selected = weekday.value == day,
                        onClick = { day = weekday.value },
                        label = { Text(weekday.getDisplayName(TextStyle.SHORT, locale)) },
                        enabled = !saving,
                    )
                }
            }
            WeekParityPicker(parity, { parity = it }, saving)
            LocalEditorField(subject, { subject = it }, R.string.standalone_subject, saving)
            LocalEditorField(period, { period = it }, R.string.standalone_lesson_number, saving, KeyboardType.Number)
            LocalEditorField(start, { start = it }, R.string.standalone_bell_start, saving, KeyboardType.Ascii)
            LocalEditorField(end, { end = it }, R.string.standalone_bell_end, saving, KeyboardType.Ascii)
            problem?.let { Text(correctedString(it), color = MaterialTheme.colorScheme.error) }
            Button(
                onClick = {
                    saving = true
                    problem = null
                    scope.launch {
                        try {
                            val lesson = WeeklyLessonInput(day, period, subject, parity, start, end)
                            val error = addWeeklyLesson(store, revision, lesson)
                            problem = error
                            if (error == null) onClose()
                        } finally {
                            saving = false
                        }
                    }
                },
                enabled = !saving && fieldsEntered,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(correctedString(if (saving) R.string.standalone_saving else R.string.action_save))
            }
            TextButton(onClick = onClose, enabled = !saving, modifier = Modifier.fillMaxWidth()) {
                Text(correctedString(R.string.action_cancel))
            }
        }
    }
}

@Composable
private fun WeekParityPicker(
    selected: LocalWeekParity,
    onSelection: (LocalWeekParity) -> Unit,
    saving: Boolean,
) {
    Row(
        Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(LessonChipSpacing),
    ) {
        for (option in LocalWeekParity.entries) {
            FilterChip(
                selected = option == selected,
                onClick = { onSelection(option) },
                label = { Text(correctedString(option.labelResource())) },
                enabled = !saving,
            )
        }
    }
}

@StringRes
internal fun LocalWeekParity.labelResource(): Int = when (this) {
    LocalWeekParity.ANY -> R.string.standalone_every_week
    LocalWeekParity.ODD -> R.string.standalone_odd_weeks
    LocalWeekParity.EVEN -> R.string.standalone_even_weeks
}

@Composable
internal fun LocalEditorField(
    value: String,
    onValueChange: (String) -> Unit,
    @StringRes label: Int,
    saving: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(correctedString(label)) },
        modifier = Modifier.fillMaxWidth(),
        enabled = !saving,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
    )
}

private data class WeeklyLessonInput(
    val weekday: Int,
    val period: String,
    val subject: String,
    val parity: LocalWeekParity,
    val start: String,
    val end: String,
)

internal fun parseBell(value: String): LocalTime? =
    runCatching { LocalTime.parse(value.trim()) }.getOrNull()

@StringRes
private suspend fun addWeeklyLesson(store: LocalClassStore, revision: Long, input: WeeklyLessonInput): Int? {
    val index = input.period.trim().toIntOrNull()
    val start = parseBell(input.start)
    val end = parseBell(input.end)
    return when {
        index == null -> R.string.standalone_invalid_lesson
        start == null || end == null || start >= end -> R.string.standalone_invalid_bells
        else -> writeWeeklyLesson(
            store, revision,
            LocalTemplateEntry(input.weekday, index, input.subject.trim(), parity = input.parity),
            LocalBellPeriod(index, start, end),
        )
    }
}

@StringRes
private suspend fun writeWeeklyLesson(
    store: LocalClassStore,
    revision: Long,
    entry: LocalTemplateEntry,
    bell: LocalBellPeriod,
): Int? {
    return try {
        val current = store.read()
        if (current == null || current.revision != revision) return R.string.standalone_edit_conflict
        val schedule = current.draft.schedule
        val bellId = schedule.defaultBellScheduleId ?: firstUnusedBellSchedule(schedule.bells.keys)
        val periods = schedule.bells[bellId].orEmpty()
        val previous = periods.firstOrNull { it.index == bell.index }
        when {
            overlapsWeeklySlot(schedule.template, entry) -> R.string.standalone_lesson_exists
            previous != null && previous != bell -> R.string.standalone_use_existing_bell
            else -> commitSchedule(store, current, revision, R.string.standalone_invalid_lesson) {
                val updatedBells = if (previous == null) periods + bell else periods
                it.copy(
                    template = it.template + entry,
                    bells = it.bells + (bellId to updatedBells),
                    defaultBellScheduleId = bellId,
                )
            }
        }
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (_: SQLiteException) {
        R.string.standalone_storage_unavailable
    } catch (_: IllegalStateException) {
        R.string.standalone_storage_unavailable
    }
}

private fun overlapsWeeklySlot(template: List<LocalTemplateEntry>, entry: LocalTemplateEntry): Boolean {
    val overlappingParities = if (entry.parity == LocalWeekParity.ANY) {
        LocalWeekParity.entries
    } else {
        listOf(LocalWeekParity.ANY, entry.parity)
    }
    return template.any {
        it.weekday == entry.weekday && it.index == entry.index && it.parity in overlappingParities
    }
}
