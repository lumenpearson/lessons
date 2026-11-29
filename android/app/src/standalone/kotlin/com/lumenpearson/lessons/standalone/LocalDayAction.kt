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
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import java.time.LocalDate

internal enum class LocalDayAction { EDIT_DAY, EDIT_LESSONS, ADD_HOMEWORK, EDIT_HOMEWORK }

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
        LocalDayAction.EDIT_HOMEWORK -> {
            var assignmentId by rememberSaveable { mutableStateOf<Long?>(null) }
            val id = assignmentId
            if (id == null) {
                LocalHomeworkPicker(
                    assignments = authored.homework.filter { it.dueOn == date },
                    stale = authored.revision != revision,
                    onSelect = { assignmentId = it },
                    onClose = onClose,
                )
            } else {
                LocalHomeworkDialog(store, authored, date, revision, onClose, id)
            }
        }
    }
}
