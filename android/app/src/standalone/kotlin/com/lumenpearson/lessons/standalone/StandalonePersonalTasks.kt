package com.lumenpearson.lessons.standalone

import android.database.sqlite.SQLiteException
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.designsystem.theme.ScreenPadding
import com.lumenpearson.lessons.core.standalone.AuthoredLocalTask
import com.lumenpearson.lessons.core.standalone.LocalPersonalTaskStore
import com.lumenpearson.lessons.core.standalone.LocalTaskWrite
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
internal fun StandalonePersonalTasks(store: LocalPersonalTaskStore, onClose: () -> Unit) {
    val source = remember(store) { store.observe(includeCompleted = true) }
    val allTasks: List<AuthoredLocalTask>? by source.collectAsStateWithLifecycle(initialValue = null)
    var includeCompleted by rememberSaveable { mutableStateOf(false) }
    var editedId by rememberSaveable { mutableStateOf<Long?>(null) }
    var editedRevision by rememberSaveable { mutableStateOf<Long?>(null) }
    var problem by remember { mutableStateOf<Int?>(null) }
    val pending = remember { mutableStateListOf<Long>() }
    val scope = rememberCoroutineScope()
    BackHandler(onBack = onClose)

    val tasks = allTasks
    val selected = editedId
    val clearEditor = {
        editedId = null
        editedRevision = null
    }
    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            TextButton(onClick = onClose) { Text(correctedString(R.string.action_back)) }
            Text(
                correctedString(R.string.standalone_tasks),
                modifier = Modifier.padding(ScreenPadding),
                style = MaterialTheme.typography.headlineMedium,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { editedId = NEW_TASK }, enabled = tasks != null) {
                    Text(correctedString(R.string.standalone_task_add))
                }
                TextButton(onClick = { includeCompleted = !includeCompleted }) {
                    Text(correctedString(
                        if (includeCompleted) R.string.standalone_tasks_open else R.string.standalone_tasks_all,
                    ))
                }
            }
            problem?.let {
                Text(
                    correctedString(it), color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(ScreenPadding),
                )
            }
            if (tasks == null) {
                CircularProgressIndicator(Modifier.padding(ScreenPadding))
            } else {
                val visible = if (includeCompleted) tasks else tasks.filter { it.completedAt == null }
                LocalTaskList(
                    tasks = visible,
                    pending = pending,
                    onEdit = { task ->
                        problem = null
                        editedId = task.id
                        editedRevision = task.revision
                    },
                    onToggle = toggle@{ task, done ->
                        if (task.id in pending) return@toggle
                        pending.add(task.id)
                        problem = null
                        scope.launch {
                            try {
                                problem = commitLocalTask { store.setCompleted(task.id, task.revision, done) }
                            } finally {
                                pending.remove(task.id)
                            }
                        }
                    },
                )
            }
        }
    }
    if (tasks != null && selected != null) {
        LocalTaskEditor(
            store = store,
            original = tasks.firstOrNull { it.id == selected },
            revision = editedRevision,
            creating = selected == NEW_TASK,
            onClose = clearEditor,
        )
    }
}

@Composable
private fun LocalTaskList(
    tasks: List<AuthoredLocalTask>,
    pending: List<Long>,
    onEdit: (AuthoredLocalTask) -> Unit,
    onToggle: (AuthoredLocalTask, Boolean) -> Unit,
) {
    if (tasks.isEmpty()) {
        Text(correctedString(R.string.standalone_tasks_empty), Modifier.padding(ScreenPadding))
        return
    }
    LazyColumn(Modifier.fillMaxWidth()) {
        items(tasks, key = AuthoredLocalTask::id) { task ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                val title = task.draft.title
                val completionLabel = if (task.completedAt == null) {
                    R.string.standalone_task_complete
                } else {
                    R.string.standalone_task_reopen
                }
                val completionAction = correctedString(completionLabel, title)
                Checkbox(
                    checked = task.completedAt != null,
                    onCheckedChange = { onToggle(task, it) },
                    enabled = task.id !in pending,
                    modifier = Modifier.semantics { contentDescription = completionAction },
                )
                Column(
                    Modifier.weight(1f).clickable { onEdit(task) }.padding(ScreenPadding),
                ) {
                    Text(title, style = MaterialTheme.typography.titleSmall)
                    LocalTaskSummary(task)
                }
            }
        }
    }
}

@Composable
private fun LocalTaskSummary(task: AuthoredLocalTask) {
    val draft = task.draft
    val locale = LocalContext.current.resources.configuration.locales[0]
    val dateFormat = remember(locale) { DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(locale) }
    val timeFormat = remember(locale) { DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT).withLocale(locale) }
    val date = draft.dueOn?.format(dateFormat)
    val time = draft.dueAt?.format(timeFormat)
    val subtitle = listOfNotNull(date, time, correctedString(draft.priority.label())).joinToString(" · ")
    Text(subtitle, style = MaterialTheme.typography.bodySmall)
    if (task.homeworkId != null) {
        Text(correctedString(R.string.standalone_task_linked_homework), style = MaterialTheme.typography.bodySmall)
    }
}

internal suspend fun commitLocalTask(write: suspend () -> LocalTaskWrite): Int? = try {
    when (write()) {
        LocalTaskWrite.COMMITTED -> null
        LocalTaskWrite.CONFLICT -> R.string.standalone_task_conflict
        LocalTaskWrite.INVALID -> R.string.standalone_task_invalid
    }
} catch (failure: CancellationException) {
    throw failure
} catch (_: SQLiteException) {
    R.string.standalone_storage_unavailable
} catch (_: IllegalStateException) {
    R.string.standalone_storage_unavailable
}

private const val NEW_TASK: Long = 0L
