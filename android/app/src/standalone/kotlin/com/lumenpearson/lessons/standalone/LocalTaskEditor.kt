package com.lumenpearson.lessons.standalone

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.standalone.AuthoredHomework
import com.lumenpearson.lessons.core.standalone.AuthoredLocalTask
import com.lumenpearson.lessons.core.standalone.LocalHomeworkSource
import com.lumenpearson.lessons.core.standalone.LocalPersonalTaskStore
import com.lumenpearson.lessons.core.standalone.LocalTaskDraft
import com.lumenpearson.lessons.core.standalone.LocalTaskPriority
import com.lumenpearson.lessons.core.standalone.LocalTaskWrite
import java.time.LocalDate
import java.time.LocalTime
import kotlinx.coroutines.launch

@Composable
internal fun LocalTaskEditor(
    store: LocalPersonalTaskStore,
    original: AuthoredLocalTask?,
    revision: Long?,
    creating: Boolean,
    onClose: () -> Unit,
    homework: NewLocalTaskFromHomework? = null,
) {
    val scope = rememberCoroutineScope()
    val initial = initialTaskDraft(original, homework?.assignment)
    var title by rememberSaveable { mutableStateOf(initial.title) }
    var notes by rememberSaveable { mutableStateOf(initial.notes) }
    var date by rememberSaveable { mutableStateOf(initial.dueOn?.toString().orEmpty()) }
    var time by rememberSaveable { mutableStateOf(initial.dueAt?.toString().orEmpty()) }
    var priority by rememberSaveable { mutableStateOf(initial.priority) }
    var remove by rememberSaveable { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val input = taskDraft(title, notes, date, time, priority)
    val conflictMessage = taskEditorConflict(creating, original, revision, homework, error)
    val conflict = conflictMessage != null
    val cancel = { if (remove && !conflict) remove = false else onClose() }

    LocalTaskDialog(
        modeTitle = taskEditorTitle(creating, remove),
        enableSave = remove || input != null,
        enableRemove = !creating && !remove,
        saving = saving,
        conflict = conflict,
        onSave = save@{
            if (saving || conflict) return@save
            val deleting = remove
            saving = true
            scope.launch {
                var closedAfterCommit = false
                try {
                    error = commitLocalTaskChange(store, input, original, revision, deleting, homework?.source)
                    if (error == null) {
                        onClose()
                        closedAfterCommit = true
                    }
                } finally {
                    if (!closedAfterCommit) saving = false
                }
            }
        },
        onRemove = {
            if (!saving) {
                error = null
                remove = true
            }
        },
        onCancel = cancel,
    ) {
        TaskEditorContent(
            title, { title = it }, notes, { notes = it }, date, { date = it }, time, { time = it },
            priority, { priority = it }, remove, original?.draft?.title, saving,
            conflictMessage = conflictMessage,
            error = error,
        )
    }
}

@Composable
private fun initialTaskDraft(original: AuthoredLocalTask?, assignment: AuthoredHomework?): LocalTaskDraft =
    original?.draft ?: if (assignment == null) {
        LocalTaskDraft("")
    } else {
        LocalTaskDraft(
            title = correctedString(R.string.standalone_homework_task_title, assignment.subject),
            notes = assignment.text,
            dueOn = assignment.dueOn,
        )
    }

@StringRes
private fun taskEditorConflict(
    creating: Boolean,
    original: AuthoredLocalTask?,
    revision: Long?,
    homework: NewLocalTaskFromHomework?,
    error: Int?,
): Int? {
    val writeConflict = error == R.string.standalone_task_conflict
    return when {
        homework != null && (homework.stale || writeConflict) -> R.string.standalone_homework_conflict
        writeConflict || (!creating && (original == null || original.revision != revision)) ->
            R.string.standalone_task_conflict
        else -> null
    }
}

@Composable
private fun LocalTaskDialog(
    @StringRes modeTitle: Int,
    enableSave: Boolean,
    enableRemove: Boolean,
    saving: Boolean,
    conflict: Boolean,
    onSave: () -> Unit,
    onRemove: () -> Unit,
    onCancel: () -> Unit,
    content: @Composable () -> Unit,
) {
    AlertDialog(
        onDismissRequest = { if (!saving) onCancel() },
        title = { Text(correctedString(modeTitle)) },
        text = content,
        confirmButton = {
            TextButton(onClick = onSave, enabled = enableSave && !conflict && !saving) {
                val label = when {
                    saving -> R.string.standalone_saving
                    modeTitle == R.string.standalone_task_remove -> R.string.standalone_task_remove
                    else -> R.string.action_save
                }
                Text(correctedString(label))
            }
        },
        dismissButton = {
            Row {
                if (enableRemove && !conflict) {
                    TextButton(onClick = onRemove, enabled = !saving) {
                        Text(correctedString(R.string.standalone_task_remove))
                    }
                }
                TextButton(onClick = onCancel, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
            }
        },
    )
}

@Composable
private fun TaskEditorContent(
    title: String,
    onTitle: (String) -> Unit,
    notes: String,
    onNotes: (String) -> Unit,
    date: String,
    onDate: (String) -> Unit,
    time: String,
    onTime: (String) -> Unit,
    priority: LocalTaskPriority,
    onPriority: (LocalTaskPriority) -> Unit,
    remove: Boolean,
    originalTitle: String?,
    saving: Boolean,
    @StringRes conflictMessage: Int?,
    error: Int?,
) {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        when {
            conflictMessage != null -> Text(correctedString(conflictMessage))
            remove -> Text(correctedString(R.string.standalone_task_remove_detail, originalTitle.orEmpty()))
            else -> {
                OutlinedTextField(
                    value = title, onValueChange = onTitle,
                    label = { Text(correctedString(R.string.standalone_task_title)) },
                    modifier = Modifier.fillMaxWidth(), enabled = !saving, singleLine = true,
                )
                OutlinedTextField(
                    value = notes, onValueChange = onNotes,
                    label = { Text(correctedString(R.string.standalone_task_notes)) },
                    modifier = Modifier.fillMaxWidth(), enabled = !saving, maxLines = 3,
                )
                TaskDeadlineFields(date, onDate, time, onTime, !saving)
                FlowRow {
                    LocalTaskPriority.entries.forEach { choice ->
                        FilterChip(
                            selected = choice == priority,
                            onClick = { onPriority(choice) },
                            label = { Text(correctedString(choice.label())) },
                            enabled = !saving,
                        )
                    }
                }
            }
        }
        if (conflictMessage == null) error?.let { Text(correctedString(it), color = MaterialTheme.colorScheme.error) }
    }
}

@Composable
private fun TaskDeadlineFields(
    date: String,
    onDate: (String) -> Unit,
    time: String,
    onTime: (String) -> Unit,
    enabled: Boolean,
) {
    OutlinedTextField(
        value = date, onValueChange = onDate,
        label = { Text(correctedString(R.string.standalone_task_due_date)) },
        supportingText = { Text(correctedString(R.string.standalone_task_date_format)) },
        isError = date.isNotBlank() && taskDate(date) == null,
        modifier = Modifier.fillMaxWidth(), enabled = enabled, singleLine = true,
    )
    OutlinedTextField(
        value = time, onValueChange = onTime,
        label = { Text(correctedString(R.string.standalone_task_due_time)) },
        supportingText = { Text(correctedString(R.string.standalone_task_time_format)) },
        isError = time.isNotBlank() && (taskDate(date) == null || taskTime(time) == null),
        modifier = Modifier.fillMaxWidth(), enabled = enabled, singleLine = true,
    )
}

@StringRes
internal fun LocalTaskPriority.label(): Int = when (this) {
    LocalTaskPriority.LOW -> R.string.standalone_task_priority_low
    LocalTaskPriority.NORMAL -> R.string.standalone_task_priority_normal
    LocalTaskPriority.HIGH -> R.string.standalone_task_priority_high
}

@StringRes
private fun taskEditorTitle(creating: Boolean, removing: Boolean): Int = when {
    removing -> R.string.standalone_task_remove
    creating -> R.string.standalone_task_add
    else -> R.string.standalone_task_edit
}

private suspend fun commitLocalTaskChange(
    store: LocalPersonalTaskStore,
    input: LocalTaskDraft?,
    original: AuthoredLocalTask?,
    revision: Long?,
    deleting: Boolean,
    source: LocalHomeworkSource?,
): Int? = commitLocalTask {
    when {
        deleting && original != null && revision != null -> store.remove(original.id, revision)
        input == null -> LocalTaskWrite.INVALID
        original == null && revision == null -> store.create(input, source)
        original != null && revision != null -> store.update(original.id, revision, input)
        else -> LocalTaskWrite.CONFLICT
    }
}

private fun taskDraft(
    title: String, notes: String, date: String, time: String, priority: LocalTaskPriority,
): LocalTaskDraft? {
    val dueOn = taskDate(date)
    val dueAt = taskTime(time)
    val validDate = date.isBlank() || dueOn != null
    val validTime = time.isBlank() || (dueAt != null && dueOn != null)
    if (title.isBlank() || !validDate || !validTime) return null
    return LocalTaskDraft(title, notes, dueOn, dueAt, priority)
}

private fun taskDate(value: String): LocalDate? =
    value.trim().takeIf(TaskDatePattern::matches)?.let { runCatching { LocalDate.parse(it) }.getOrNull() }

private fun taskTime(value: String): LocalTime? =
    value.trim().takeIf(TaskTimePattern::matches)?.let { runCatching { LocalTime.parse(it) }.getOrNull() }

private val TaskDatePattern = Regex("[0-9]{4}-[0-9]{2}-[0-9]{2}")
private val TaskTimePattern = Regex("[0-9]{2}:[0-9]{2}")
