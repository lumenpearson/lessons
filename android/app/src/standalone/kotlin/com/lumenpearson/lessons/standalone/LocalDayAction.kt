package com.lumenpearson.lessons.standalone

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalHomeworkDraft
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

internal enum class LocalDayAction { EDIT_DAY, ADD_HOMEWORK }

@Composable
internal fun LocalDayMenu(enabled: Boolean, onAction: (LocalDayAction) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val choose = { action: LocalDayAction ->
        expanded = false
        if (enabled) onAction(action)
    }
    Box {
        TextButton(onClick = { expanded = true }, enabled = enabled) {
            Text(correctedString(R.string.standalone_day_actions))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(correctedString(R.string.standalone_edit_date)) },
                onClick = { choose(LocalDayAction.EDIT_DAY) },
                enabled = enabled,
            )
            DropdownMenuItem(
                text = { Text(correctedString(R.string.standalone_add_homework)) },
                onClick = { choose(LocalDayAction.ADD_HOMEWORK) },
                enabled = enabled,
            )
        }
    }
}

@Composable
internal fun LocalDayActionDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    action: LocalDayAction,
    onClose: () -> Unit,
) {
    when (action) {
        LocalDayAction.EDIT_DAY -> LocalDateOverrideDialog(store, authored, date, revision, onClose)
        LocalDayAction.ADD_HOMEWORK -> LocalHomeworkDialog(store, authored, date, revision, onClose)
    }
}

@Composable
private fun LocalHomeworkDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    onClose: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var subject by rememberSaveable { mutableStateOf("") }
    var homework by rememberSaveable { mutableStateOf("") }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val problem = if (authored.revision == revision) error else R.string.standalone_edit_conflict
    val enabled = !saving && problem != R.string.standalone_edit_conflict
    val filled = subject.isNotBlank() && homework.isNotBlank()

    AlertDialog(
        onDismissRequest = { if (!saving) onClose() },
        title = { Text(correctedString(R.string.standalone_add_homework)) },
        text = {
            HomeworkFields(date, subject, { subject = it }, homework, { homework = it }, enabled, problem)
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (saving) return@TextButton
                    val draft = LocalHomeworkDraft(date, subject, homework)
                    saving = true
                    scope.launch {
                        var closedAfterCommit = false
                        try {
                            error = commitLocalWrite(R.string.standalone_homework_invalid) {
                                store.addHomework(revision, draft)
                            }
                            if (error == null) {
                                onClose()
                                closedAfterCommit = true
                            }
                        } finally {
                            if (!closedAfterCommit) saving = false
                        }
                    }
                },
                enabled = enabled && filled,
            ) {
                Text(correctedString(if (saving) R.string.standalone_saving else R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onClose, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
        },
    )
}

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
