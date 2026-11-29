package com.lumenpearson.lessons.standalone

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.model.local.LocalDatedSlot
import com.lumenpearson.lessons.core.model.local.LocalLessonAction
import com.lumenpearson.lessons.core.model.local.LocalLessonEdit
import com.lumenpearson.lessons.core.model.local.datedSlots
import com.lumenpearson.lessons.core.model.local.withDatedLessonEdit
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

@Composable
internal fun LocalDatedLessonDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    onClose: () -> Unit,
) {
    val locale = LocalContext.current.resources.configuration.locales[0]
    val dateLabel = remember(date, locale) {
        date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale))
    }
    val schedule = authored.draft.schedule
    val slots = remember(schedule, date) { schedule.datedSlots(date) }
    var selectedIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    // The committed reset can remove a dormant slot before the submit coroutine closes the dialog.
    val selected = remember(selectedIndex, revision) { slots.firstOrNull { it.index == selectedIndex } }
    val stale = authored.revision != revision
    if (selected != null) {
        LocalDatedLessonEditor(
            selected, dateLabel, stale, onClose,
            onSubmit = { edit ->
                commitSchedule(
                    store, authored, revision, R.string.standalone_dated_lesson_invalid,
                ) { source -> source.withDatedLessonEdit(date, selected.index, edit) }
            },
        )
    } else {
        LocalDatedLessonPicker(slots, dateLabel, stale, onPick = { selectedIndex = it }, onClose = onClose)
    }
}

@Composable
private fun LocalDatedLessonPicker(
    slots: List<LocalDatedSlot>,
    dateLabel: String,
    stale: Boolean,
    onPick: (Int) -> Unit,
    onClose: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onClose,
        title = {
            Column {
                Text(correctedString(R.string.standalone_dated_lessons))
                Text(dateLabel)
            }
        },
        text = {
            when {
                stale -> Text(correctedString(R.string.standalone_edit_conflict))
                slots.isEmpty() -> Text(correctedString(R.string.standalone_dated_lesson_empty))
                else -> LazyColumn(Modifier.heightIn(max = DatedLessonPickerHeight)) {
                    items(slots, key = LocalDatedSlot::index) { slot ->
                        TextButton(onClick = { onPick(slot.index) }, modifier = Modifier.fillMaxWidth()) {
                            Text(datedSlotLabel(slot))
                        }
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
private fun datedSlotLabel(slot: LocalDatedSlot): String {
    val subject = slot.lesson?.subject ?: slot.authoredEdit?.subject
    return if (subject == null) correctedString(R.string.standalone_dated_lesson_slot, slot.index)
    else correctedString(R.string.standalone_dated_lesson_named, slot.index, subject)
}

@Composable
private fun LocalDatedLessonEditor(
    slot: LocalDatedSlot,
    dateLabel: String,
    stale: Boolean,
    onClose: () -> Unit,
    onSubmit: suspend (LocalLessonEdit?) -> Int?,
) {
    val existing = slot.authoredEdit
    var subject by rememberSaveable { mutableStateOf(existing?.subject.orEmpty()) }
    var teacher by rememberSaveable { mutableStateOf(existing?.teacher.orEmpty()) }
    var room by rememberSaveable { mutableStateOf(existing?.room.orEmpty()) }
    var note by rememberSaveable { mutableStateOf(existing?.note.orEmpty()) }
    var cancelled by rememberSaveable { mutableStateOf(existing?.action == LocalLessonAction.CANCEL) }
    var resetting by rememberSaveable { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    val conflict = stale || error == R.string.standalone_edit_conflict
    val cancel = { if (resetting && !conflict) resetting = false else onClose() }
    val draft = datedLessonEdit(slot.index, slot.occupiedInTemplate, cancelled, subject, teacher, room, note)
    val editable = !conflict && !saving
    val allowSave = slot.canSaveDatedEdit(draft, conflict)
    val allowReset = !conflict && existing != null
    val submit: (LocalLessonEdit?) -> Unit = submit@{ change ->
        if (saving) return@submit
        saving = true
        scope.launch {
            var closed = false
            try {
                error = onSubmit(change)
                if (error == null) {
                    onClose()
                    closed = true
                }
            } finally {
                if (!closed) saving = false
            }
        }
    }
    LocalDatedLessonEditorDialog(
        title = datedSlotLabel(slot),
        dateLabel = dateLabel,
        resetting = resetting,
        saving = saving,
        canSave = allowSave,
        canReset = allowReset,
        onCancel = cancel,
        onReset = {
            if (!saving) {
                error = null
                resetting = true
            }
        },
        onSave = { submit(draft) },
        onConfirmReset = { submit(null) },
    ) {
        DatedLessonEditorBody(
            conflict, resetting, editable, slot.canChange, slot.occupiedInTemplate,
            cancelled, { cancelled = it },
            subject, { subject = it }, teacher, { teacher = it }, room, { room = it },
            note, { note = it }, error,
        )
    }
}

@Composable
private fun LocalDatedLessonEditorDialog(
    title: String,
    dateLabel: String,
    resetting: Boolean,
    saving: Boolean,
    canSave: Boolean,
    canReset: Boolean,
    onCancel: () -> Unit,
    onReset: () -> Unit,
    onSave: () -> Unit,
    onConfirmReset: () -> Unit,
    content: @Composable () -> Unit,
) {
    AlertDialog(
        onDismissRequest = { if (!saving) onCancel() },
        title = {
            Column {
                Text(title)
                Text(dateLabel)
            }
        },
        text = content,
        confirmButton = {
            val label = when {
                saving -> R.string.standalone_saving
                resetting -> R.string.standalone_dated_lesson_reset
                else -> R.string.action_save
            }
            val canConfirm = if (resetting) canReset else canSave
            TextButton(
                onClick = { if (canConfirm) (if (resetting) onConfirmReset else onSave)() },
                enabled = !saving && canConfirm,
            ) {
                Text(correctedString(label))
            }
        },
        dismissButton = {
            Row {
                if (!resetting && canReset) {
                    TextButton(onClick = onReset, enabled = !saving) {
                        Text(correctedString(R.string.standalone_dated_lesson_reset))
                    }
                }
                TextButton(onClick = onCancel, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
            }
        },
    )
}

@Composable
private fun DatedLessonEditorBody(
    conflict: Boolean,
    resetting: Boolean,
    editable: Boolean,
    canChange: Boolean,
    recurring: Boolean,
    cancelled: Boolean,
    onCancelChange: (Boolean) -> Unit,
    subject: String,
    onSubject: (String) -> Unit,
    teacher: String,
    onTeacher: (String) -> Unit,
    room: String,
    onRoom: (String) -> Unit,
    note: String,
    onNote: (String) -> Unit,
    error: Int?,
) {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        when {
            conflict -> Text(correctedString(R.string.standalone_edit_conflict))
            resetting -> Text(correctedString(R.string.standalone_dated_lesson_reset_detail))
            !canChange -> Text(correctedString(R.string.standalone_dated_lesson_dormant))
            else -> {
                if (recurring) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = cancelled, onCheckedChange = onCancelChange, enabled = editable)
                        Text(correctedString(R.string.standalone_dated_lesson_cancel))
                    }
                }
                if (!cancelled) {
                    DatedLessonField(subject, onSubject, R.string.standalone_subject, editable)
                    DatedLessonField(teacher, onTeacher, R.string.standalone_dated_lesson_teacher, editable)
                    DatedLessonField(room, onRoom, R.string.standalone_dated_lesson_room, editable)
                }
                DatedLessonField(note, onNote, R.string.standalone_date_note, editable)
            }
        }
        if (!conflict) error?.let { Text(correctedString(it)) }
    }
}

@Composable
private fun DatedLessonField(value: String, onChange: (String) -> Unit, label: Int, enabled: Boolean) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(correctedString(label)) },
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
    )
}

private fun LocalDatedSlot.canSaveDatedEdit(draft: LocalLessonEdit?, conflict: Boolean): Boolean =
    !conflict && canChange && draft != null && draft != authoredEdit

private fun datedLessonEdit(
    index: Int,
    recurring: Boolean,
    cancelled: Boolean,
    subject: String,
    teacher: String,
    room: String,
    note: String,
): LocalLessonEdit? {
    val chosen = subject.trim().takeIf(String::isNotEmpty)
    val hasDetails = chosen != null || teacher.isNotBlank() || room.isNotBlank() || note.isNotBlank()
    val valid = if (recurring) cancelled || hasDetails else chosen != null
    if (!valid) return null
    val action = when {
        cancelled -> LocalLessonAction.CANCEL
        recurring -> LocalLessonAction.REPLACE
        else -> LocalLessonAction.ADD
    }
    return LocalLessonEdit(
        index = index,
        action = action,
        subject = chosen?.takeUnless { cancelled },
        teacher = teacher.trim().takeIf { it.isNotEmpty() && !cancelled },
        room = room.trim().takeIf { it.isNotEmpty() && !cancelled },
        note = note.trim().takeIf(String::isNotEmpty),
    )
}

private val DatedLessonPickerHeight = 320.dp
