package com.lumenpearson.lessons.standalone

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.standalone.AuthoredHomework
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalHomeworkDraft
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

@Composable
internal fun LocalHomeworkPicker(
    assignments: List<AuthoredHomework>,
    @StringRes title: Int,
    stale: Boolean,
    onSelect: (Long) -> Unit,
    onClose: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(correctedString(title)) },
        text = {
            if (stale || assignments.isEmpty()) {
                Text(correctedString(R.string.standalone_homework_conflict))
            } else {
                LazyColumn(Modifier.heightIn(max = HomeworkPickerHeight)) {
                    items(assignments, key = AuthoredHomework::id) { assignment ->
                        TextButton(
                            onClick = { onSelect(assignment.id) },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text(assignment.subject) }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onClose) { Text(correctedString(R.string.action_cancel)) }
        },
    )
}

@Composable
internal fun LocalHomeworkDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    onClose: () -> Unit,
    assignmentId: Long? = null,
) {
    val original = authored.homework.firstOrNull { it.id == assignmentId && it.dueOn == date }
    val scope = rememberCoroutineScope()
    var subject by rememberSaveable { mutableStateOf(original?.subject.orEmpty()) }
    var homework by rememberSaveable { mutableStateOf(original?.text.orEmpty()) }
    var removing by rememberSaveable { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val conflict = authored.revision != revision || error == R.string.standalone_edit_conflict ||
        (assignmentId != null && original == null)
    val cancel = { if (removing && !conflict) removing = false else onClose() }
    HomeworkEditorDialog(
        editing = assignmentId != null,
        removing = removing,
        saving = saving,
        conflict = conflict,
        filled = subject.isNotBlank() && homework.isNotBlank(),
        onSave = save@{
            if (saving || conflict) return@save
            val draft = LocalHomeworkDraft(date, subject, homework)
            val removeAssignment = removing
            saving = true
            scope.launch {
                var closedAfterCommit = false
                try {
                    error = writeHomework(store, revision, assignmentId, draft, removeAssignment)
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
                removing = true
            }
        },
        onCancel = cancel,
    ) {
        HomeworkEditorBody(
            date = date,
            subject = subject,
            onSubjectChange = { subject = it },
            homework = homework,
            onHomeworkChange = { homework = it },
            removalSubject = if (removing) original?.subject.orEmpty() else null,
            saving = saving,
            conflict = conflict,
            error = error,
        )
    }
}

@Composable
private fun HomeworkEditorDialog(
    editing: Boolean,
    removing: Boolean,
    saving: Boolean,
    conflict: Boolean,
    filled: Boolean,
    onSave: () -> Unit,
    onRemove: () -> Unit,
    onCancel: () -> Unit,
    content: @Composable () -> Unit,
) {
    AlertDialog(
        onDismissRequest = { if (!saving) onCancel() },
        title = { Text(correctedString(homeworkEditorTitle(editing, removing))) },
        text = content,
        confirmButton = {
            TextButton(
                onClick = onSave,
                enabled = !saving && !conflict && (removing || filled),
            ) { Text(correctedString(homeworkSubmitLabel(saving, removing))) }
        },
        dismissButton = {
            Row {
                if (editing && !removing && !conflict) {
                    TextButton(onClick = onRemove, enabled = !saving) {
                        Text(correctedString(R.string.standalone_remove_homework))
                    }
                }
                TextButton(onClick = onCancel, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
            }
        },
    )
}

private suspend fun writeHomework(
    store: LocalClassStore,
    revision: Long,
    assignmentId: Long?,
    draft: LocalHomeworkDraft,
    removing: Boolean,
): Int? = commitLocalWrite(R.string.standalone_homework_invalid) {
    when {
        assignmentId == null -> store.addHomework(revision, draft)
        removing -> store.removeHomework(revision, assignmentId)
        else -> store.updateHomework(revision, assignmentId, draft)
    }
}

private fun homeworkEditorTitle(editing: Boolean, removing: Boolean): Int = when {
    removing -> R.string.standalone_remove_homework
    editing -> R.string.standalone_edit_homework
    else -> R.string.standalone_add_homework
}

@Composable
private fun HomeworkEditorBody(
    date: LocalDate,
    subject: String,
    onSubjectChange: (String) -> Unit,
    homework: String,
    onHomeworkChange: (String) -> Unit,
    removalSubject: String?,
    saving: Boolean,
    conflict: Boolean,
    error: Int?,
) {
    when {
        conflict -> Text(correctedString(R.string.standalone_homework_conflict))
        removalSubject != null -> Column {
            Text(correctedString(R.string.standalone_remove_homework_detail, removalSubject))
            error?.let { Text(correctedString(it), color = MaterialTheme.colorScheme.error) }
        }
        else -> HomeworkFields(date, subject, onSubjectChange, homework, onHomeworkChange, !saving, error)
    }
}

private fun homeworkSubmitLabel(saving: Boolean, removing: Boolean): Int = when {
    saving -> R.string.standalone_saving
    removing -> R.string.standalone_remove_homework
    else -> R.string.action_save
}

private val HomeworkPickerHeight = 320.dp

@Composable
private fun HomeworkFields(
    date: LocalDate,
    subject: String,
    onSubjectChange: (String) -> Unit,
    homework: String,
    onHomeworkChange: (String) -> Unit,
    enabled: Boolean,
    problem: Int?,
) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale)
    Column(Modifier.verticalScroll(rememberScrollState())) {
        Text(date.format(formatter))
        OutlinedTextField(
            value = subject,
            onValueChange = onSubjectChange,
            enabled = enabled,
            label = { Text(correctedString(R.string.standalone_subject)) },
            singleLine = true,
        )
        OutlinedTextField(
            value = homework,
            onValueChange = onHomeworkChange,
            enabled = enabled,
            label = { Text(correctedString(R.string.schedule_homework)) },
            maxLines = 5,
        )
        problem?.let { Text(correctedString(it)) }
    }
}
