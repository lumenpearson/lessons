package com.lumenpearson.lessons.standalone

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.standalone.AuthoredHomework
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalHomeworkSource
import java.time.LocalDate

internal data class NewLocalTaskFromHomework(
    val assignment: AuthoredHomework,
    val source: LocalHomeworkSource,
    val stale: Boolean,
)

internal enum class LocalDayAction { EDIT_DAY, EDIT_LESSONS, ADD_HOMEWORK, EDIT_HOMEWORK, HOMEWORK_TASK }

@Composable
internal fun LocalDayMenu(
    inSchoolYear: Boolean,
    hasDatedEdits: Boolean,
    hasHomework: Boolean,
    onAction: (LocalDayAction) -> Unit,
) {
    val canEditLessons = inSchoolYear || hasDatedEdits
    var expanded by remember { mutableStateOf(false) }
    val choose = { action: LocalDayAction ->
        expanded = false
        onAction(action)
    }
    Box {
        TextButton(onClick = { expanded = true }, enabled = canEditLessons) {
            Text(correctedString(R.string.standalone_day_actions))
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(correctedString(R.string.standalone_edit_date)) },
                onClick = { choose(LocalDayAction.EDIT_DAY) },
                enabled = inSchoolYear,
            )
            DropdownMenuItem(
                text = { Text(correctedString(R.string.standalone_dated_lessons)) },
                onClick = { choose(LocalDayAction.EDIT_LESSONS) },
                enabled = canEditLessons,
            )
            DropdownMenuItem(
                text = { Text(correctedString(R.string.standalone_add_homework)) },
                onClick = { choose(LocalDayAction.ADD_HOMEWORK) },
                enabled = inSchoolYear,
            )
            if (hasHomework) {
                DropdownMenuItem(
                    text = { Text(correctedString(R.string.standalone_edit_homework)) },
                    onClick = { choose(LocalDayAction.EDIT_HOMEWORK) },
                    enabled = inSchoolYear,
                )
                DropdownMenuItem(
                    text = { Text(correctedString(R.string.standalone_homework_task_add)) },
                    onClick = { choose(LocalDayAction.HOMEWORK_TASK) },
                    enabled = inSchoolYear,
                )
            }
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
        LocalDayAction.EDIT_LESSONS -> LocalDatedLessonDialog(store, authored, date, revision, onClose)
        LocalDayAction.ADD_HOMEWORK -> LocalHomeworkDialog(store, authored, date, revision, onClose)
        LocalDayAction.EDIT_HOMEWORK, LocalDayAction.HOMEWORK_TASK -> LocalAssignmentActionDialog(
            store, authored, date, revision, action == LocalDayAction.HOMEWORK_TASK, onClose,
        )
    }
}

@Composable
private fun LocalAssignmentActionDialog(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    date: LocalDate,
    revision: Long,
    createTask: Boolean,
    onClose: () -> Unit,
) {
    var assignmentId by rememberSaveable { mutableStateOf<Long?>(null) }
    val id = assignmentId
    val assignments = authored.homework.filter { it.dueOn == date }
    if (id != null && !createTask) {
        LocalHomeworkDialog(store, authored, date, revision, onClose, id)
        return
    }
    // Keep the selected source while a concurrent assignment write advances the calendar revision.
    val selected = remember(id) { assignments.firstOrNull { it.id == id } }
    if (selected != null) {
        LocalTaskEditor(
            store = store.tasks,
            original = null,
            revision = null,
            creating = true,
            onClose = onClose,
            homework = NewLocalTaskFromHomework(
                selected, LocalHomeworkSource(selected.id, revision), stale = authored.revision != revision,
            ),
        )
    } else {
        LocalHomeworkPicker(
            assignments = assignments,
            title = if (createTask) R.string.standalone_homework_task_add else R.string.standalone_edit_homework,
            stale = id != null || authored.revision != revision,
            onSelect = { assignmentId = it },
            onClose = onClose,
        )
    }
}
