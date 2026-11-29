package com.lumenpearson.lessons.standalone

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.model.local.LocalTemplateEntry
import com.lumenpearson.lessons.core.model.local.firstDatedDependencyOn
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

internal fun LocalTemplateEntry.recurringKey(): String = "$weekday:$index:${parity.name}"

@Composable
internal fun RecurringLessonMenu(entries: List<LocalTemplateEntry>, onSelect: (LocalTemplateEntry) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        TextButton(onClick = { expanded = true }) { Text(correctedString(R.string.standalone_edit_lesson)) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (entry in entries.sortedWith(compareBy(LocalTemplateEntry::index, LocalTemplateEntry::parity))) {
                DropdownMenuItem(
                    text = {
                        Text(correctedString(
                            R.string.standalone_recurring_lesson_option,
                            entry.index, entry.subject, correctedString(entry.parity.labelResource()),
                        ))
                    },
                    onClick = {
                        expanded = false
                        onSelect(entry)
                    },
                )
            }
        }
    }
}

@Composable
internal fun LocalRecurringLessonDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    entry: LocalTemplateEntry?,
    revision: Long,
    onClose: () -> Unit,
) {
    var subject by rememberSaveable { mutableStateOf(entry?.subject.orEmpty()) }
    var removing by rememberSaveable { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    val conflict = entry == null || authored.revision != revision || error == R.string.standalone_edit_conflict
    val cancel = { if (removing) removing = false else onClose() }
    val dependent = remember(entry, authored.draft.schedule) {
        entry?.let { authored.draft.schedule.firstDatedDependencyOn(it) }
    }
    val title = if (removing) R.string.standalone_remove_lesson else R.string.standalone_edit_lesson
    AlertDialog(
        onDismissRequest = { if (!saving) cancel() },
        title = { Text(correctedString(title)) },
        text = {
            RecurringLessonFields(
                subject, { subject = it }, entry?.subject.orEmpty(), removing, saving, conflict, dependent, error,
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val original = entry ?: return@TextButton
                    val replacement = if (removing) null else subject.trim()
                    saving = true
                    error = null
                    scope.launch {
                        try {
                            val problem = changeRecurringLesson(store, authored, original, revision, replacement)
                            error = problem
                            if (problem == null) onClose()
                        } finally {
                            saving = false
                        }
                    }
                },
                enabled = !saving && !conflict && if (removing) dependent == null else subject.isNotBlank(),
            ) { Text(correctedString(recurringLessonAction(saving, removing))) }
        },
        dismissButton = {
            RecurringLessonDismissButtons(removing, conflict, saving, { removing = true }, cancel)
        },
    )
}

@Composable
private fun RecurringLessonFields(
    subject: String,
    onSubjectChange: (String) -> Unit,
    originalSubject: String,
    removing: Boolean,
    saving: Boolean,
    conflict: Boolean,
    dependent: LocalDate?,
    @StringRes error: Int?,
) {
    Column {
        when {
            conflict -> Text(correctedString(R.string.standalone_edit_conflict))
            removing && dependent != null -> {
                val locale = LocalContext.current.resources.configuration.locales[0]
                val date = dependent.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale))
                Text(correctedString(R.string.standalone_recurring_lesson_dependency, date))
            }
            removing -> Text(correctedString(R.string.standalone_remove_lesson_detail, originalSubject))
            else -> OutlinedTextField(
                value = subject, onValueChange = onSubjectChange,
                label = { Text(correctedString(R.string.standalone_subject)) },
                modifier = Modifier.fillMaxWidth(), enabled = !saving, singleLine = true,
            )
        }
        if (!conflict) error?.let { Text(correctedString(it), color = MaterialTheme.colorScheme.error) }
    }
}

@Composable
private fun RecurringLessonDismissButtons(
    removing: Boolean,
    conflict: Boolean,
    saving: Boolean,
    onRemove: () -> Unit,
    onCancel: () -> Unit,
) {
    Row {
        if (!removing && !conflict) {
            TextButton(onClick = onRemove, enabled = !saving) {
                Text(correctedString(R.string.standalone_remove_lesson))
            }
        }
        TextButton(onClick = onCancel, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
    }
}

@StringRes
private fun recurringLessonAction(saving: Boolean, removing: Boolean): Int = when {
    saving -> R.string.standalone_saving
    removing -> R.string.standalone_remove_lesson
    else -> R.string.action_save
}

private suspend fun changeRecurringLesson(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    original: LocalTemplateEntry,
    revision: Long,
    subject: String?,
): Int? = commitSchedule(store, authored, revision, R.string.standalone_invalid_lesson) { schedule ->
    val template = schedule.template.mapNotNull { entry ->
        if (entry == original) subject?.let { entry.copy(subject = it) } else entry
    }
    schedule.copy(template = template)
}
