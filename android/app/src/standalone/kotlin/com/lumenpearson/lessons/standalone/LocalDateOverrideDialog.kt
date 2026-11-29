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
import com.lumenpearson.lessons.core.model.DayKind
import com.lumenpearson.lessons.core.model.local.LocalDayEdit
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.ui.week.asLabel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

@Composable
internal fun LocalDateOverrideDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    onClose: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val existing = authored.draft.schedule.dayEdits[date]
    var kind by rememberSaveable { mutableStateOf(existing?.kind ?: DayKind.NORMAL) }
    var note by rememberSaveable { mutableStateOf(existing?.note.orEmpty()) }
    var resetting by rememberSaveable { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val currentProblem = if (authored.revision == revision) error else R.string.standalone_edit_conflict
    val enabled = !saving && currentProblem != R.string.standalone_edit_conflict
    val bellSchedule = existing?.bellScheduleId
    val replacement = LocalDayEdit(kind, bellSchedule, note.takeUnless(String::isBlank))
    val canSave = canSaveDateOverride(existing, replacement)
    val cancel = {
        if (resetting) {
            resetting = false
            if (enabled) error = null
        } else {
            onClose()
        }
    }
    val submit: (LocalDayEdit?) -> Unit = { edit ->
        saving = true
        scope.launch {
            try {
                error = saveDateOverride(store, authored, date, revision, edit)
                if (error == null) onClose()
            } finally {
                saving = false
            }
        }
    }

    AlertDialog(
        onDismissRequest = { if (!saving) cancel() },
        title = { Text(correctedString(R.string.standalone_edit_date)) },
        text = {
            if (resetting) {
                Text(correctedString(currentProblem ?: R.string.standalone_date_reset_detail))
            } else {
                DateOverrideFields(
                    date, kind, note, { kind = it }, { note = it }, bellSchedule != null, enabled, currentProblem,
                )
            }
        },
        confirmButton = {
            DateOverrideConfirm(saving, resetting, enabled && (resetting || canSave)) {
                submit(if (resetting) null else replacement)
            }
        },
        dismissButton = {
            DateOverrideDismiss(
                resetting = resetting,
                hasOverride = existing != null,
                enabled = enabled,
                saving = saving,
                onReset = {
                    error = null
                    resetting = true
                },
                onCancel = cancel,
            )
        },
    )
}

@Composable
private fun DateOverrideConfirm(saving: Boolean, resetting: Boolean, enabled: Boolean, onConfirm: () -> Unit) {
    val label = when {
        saving -> R.string.standalone_saving
        resetting -> R.string.standalone_date_reset
        else -> R.string.action_save
    }
    TextButton(onClick = onConfirm, enabled = enabled) { Text(correctedString(label)) }
}

@Composable
private fun DateOverrideDismiss(
    resetting: Boolean,
    hasOverride: Boolean,
    enabled: Boolean,
    saving: Boolean,
    onReset: () -> Unit,
    onCancel: () -> Unit,
) {
    if (!resetting && hasOverride) {
        TextButton(onClick = onReset, enabled = enabled) { Text(correctedString(R.string.standalone_date_reset)) }
    }
    TextButton(onClick = onCancel, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
}

@Composable
private fun DateOverrideFields(
    date: LocalDate,
    kind: DayKind,
    note: String,
    onKindChange: (DayKind) -> Unit,
    onNoteChange: (String) -> Unit,
    shortenedAvailable: Boolean,
    enabled: Boolean,
    problem: Int?,
) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale)
    Column(Modifier.verticalScroll(rememberScrollState())) {
        Text(date.format(formatter))
        DateKindMenu(kind, onKindChange, shortenedAvailable, enabled)
        OutlinedTextField(
            value = note,
            onValueChange = onNoteChange,
            enabled = enabled,
            label = { Text(correctedString(R.string.standalone_date_note)) },
            maxLines = 4,
        )
        problem?.let { Text(correctedString(it)) }
    }
}

@Composable
private fun DateKindMenu(kind: DayKind, onChange: (DayKind) -> Unit, shortenedAvailable: Boolean, enabled: Boolean) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        TextButton(onClick = { expanded = true }, enabled = enabled) { Text(kind.asLabel()) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (choice in DayKind.entries) {
                DropdownMenuItem(
                    text = { Text(choice.asLabel()) },
                    enabled = choice != DayKind.SHORTENED || shortenedAvailable,
                    onClick = {
                        expanded = false
                        onChange(choice)
                    },
                )
            }
        }
    }
}

private fun canSaveDateOverride(existing: LocalDayEdit?, replacement: LocalDayEdit): Boolean {
    val shortenedWithoutBells = replacement.kind == DayKind.SHORTENED && replacement.bellScheduleId == null
    return !shortenedWithoutBells && replacement != (existing ?: LocalDayEdit(DayKind.NORMAL))
}

private suspend fun saveDateOverride(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    edit: LocalDayEdit?,
): Int? = commitSchedule(store, authored, revision, R.string.standalone_date_invalid) { schedule ->
    val edits = if (edit == null) schedule.dayEdits - date else schedule.dayEdits + (date to edit)
    schedule.copy(dayEdits = edits)
}
