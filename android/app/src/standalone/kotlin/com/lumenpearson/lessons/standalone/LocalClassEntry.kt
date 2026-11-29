package com.lumenpearson.lessons.standalone

import android.database.sqlite.SQLiteException
import androidx.activity.compose.BackHandler
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.designsystem.theme.ScreenPadding
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassDraft
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalClassValidationError
import com.lumenpearson.lessons.core.standalone.LocalEditResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

private val ClassFormWidth = 480.dp
private val ClassFormSpacing = 16.dp

private sealed interface LocalClassRead {
    data object Loading : LocalClassRead
    data object Unavailable : LocalClassRead
    data class Ready(val authored: AuthoredLocalClass?) : LocalClassRead
}

/** The local graph can enter the calendar only after the authored class is available. */
@Composable
internal fun LocalClassEntry(
    store: LocalClassStore,
    openCalendar: Boolean,
    content: @Composable (AuthoredLocalClass, onEditDetails: () -> Unit) -> Unit,
) {
    var expectedRevision by rememberSaveable { mutableStateOf<Long?>(null) }
    LaunchedEffect(openCalendar) {
        if (openCalendar) expectedRevision = null
    }
    val reads = remember(store) {
        store.observe().map<AuthoredLocalClass?, LocalClassRead> { LocalClassRead.Ready(it) }
            .catch { failure ->
                if (failure is CancellationException) throw failure
                if (failure is SQLiteException || failure is IllegalStateException) {
                    emit(LocalClassRead.Unavailable)
                } else {
                    throw failure
                }
            }
    }
    val read by reads.collectAsStateWithLifecycle(initialValue = LocalClassRead.Loading)
    when (val current = read) {
        LocalClassRead.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        LocalClassRead.Unavailable -> Box(Modifier.fillMaxSize().padding(ScreenPadding), Alignment.Center) {
            Text(correctedString(R.string.standalone_storage_unavailable))
        }
        is LocalClassRead.Ready -> {
            val authored = current.authored
            val editing = expectedRevision
            when {
                authored == null -> LocalClassForm(
                    store, null, null,
                    onSaved = {},
                    onCancel = null,
                )
                editing != null -> LocalClassForm(
                    store, authored, editing,
                    onSaved = { expectedRevision = null },
                    onCancel = { expectedRevision = null },
                )
                else -> content(authored) { expectedRevision = authored.revision }
            }
        }
    }
}

@Composable
private fun LocalClassForm(
    store: LocalClassStore,
    authored: AuthoredLocalClass?,
    expectedRevision: Long?,
    onSaved: () -> Unit,
    onCancel: (() -> Unit)?,
) {
    var name by rememberSaveable { mutableStateOf(authored?.draft?.name.orEmpty()) }
    var zone by rememberSaveable { mutableStateOf(authored?.draft?.timeZoneId.orEmpty()) }
    var saving by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    BackHandler(enabled = onCancel != null) {
        if (!saving) onCancel?.invoke()
    }
    val title = if (authored == null) R.string.standalone_create_title else R.string.standalone_edit_title
    val action = localClassFormAction(saving, authored == null)
    val changed = authored == null || name.trim() != authored.draft.name || zone.trim() != authored.draft.timeZoneId
    val fieldsEntered = name.isNotBlank() && zone.isNotBlank()

    Scaffold { padding ->
        Box(Modifier.fillMaxSize().padding(padding).imePadding(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier.widthIn(max = ClassFormWidth).fillMaxWidth()
                    .verticalScroll(rememberScrollState()).padding(ScreenPadding),
                verticalArrangement = Arrangement.spacedBy(ClassFormSpacing),
            ) {
                Text(correctedString(title), style = MaterialTheme.typography.headlineMedium)
                if (authored == null) {
                    Text(correctedString(R.string.standalone_local_data), style = MaterialTheme.typography.bodyMedium)
                }
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        problem = null
                    },
                    label = { Text(correctedString(R.string.standalone_class_name)) },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !saving,
                    isError = problem == R.string.standalone_invalid_name,
                )
                OutlinedTextField(
                    value = zone,
                    onValueChange = {
                        zone = it
                        problem = null
                    },
                    label = { Text(correctedString(R.string.standalone_school_zone)) },
                    placeholder = { Text(correctedString(R.string.standalone_school_zone_example)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !saving,
                    isError = problem == R.string.standalone_invalid_zone,
                )
                problem?.let { message ->
                    Text(
                        correctedString(message),
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                    )
                }
                Button(
                    onClick = {
                        saving = true
                        problem = null
                        scope.launch {
                            try {
                                val error = saveClass(store, name.trim(), zone.trim(), expectedRevision)
                                problem = error
                                if (error == null) onSaved()
                            } finally {
                                saving = false
                            }
                        }
                    },
                    enabled = !saving && changed && fieldsEntered,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(correctedString(action))
                }
                onCancel?.let { cancel ->
                    TextButton(onClick = cancel, enabled = !saving, modifier = Modifier.fillMaxWidth()) {
                        Text(correctedString(R.string.action_cancel))
                    }
                }
            }
        }
    }
}

@StringRes
private fun localClassFormAction(saving: Boolean, creating: Boolean): Int = when {
    saving -> R.string.standalone_saving
    creating -> R.string.standalone_create
    else -> R.string.action_save
}

@StringRes
private suspend fun saveClass(
    store: LocalClassStore,
    name: String,
    zone: String,
    expectedRevision: Long?,
): Int? {
    return try {
        val result = if (expectedRevision == null) {
            store.create(LocalClassDraft(name, zone, LocalClassSnapshot(holidays = emptyMap())))
        } else {
            val current = store.read()
            if (current == null || current.revision != expectedRevision) return R.string.standalone_edit_conflict
            // A concurrent timetable edit can complete between the read and the write.
            // The store compares this revision again inside its update transaction.
            store.update(expectedRevision, current.draft.copy(name = name, timeZoneId = zone))
        }
        when (result) {
            is LocalEditResult.Committed -> null
            is LocalEditResult.Conflict -> expectedRevision?.let { R.string.standalone_edit_conflict }
            is LocalEditResult.Invalid -> when (result.reason) {
                LocalClassValidationError.NAME -> R.string.standalone_invalid_name
                LocalClassValidationError.TIME_ZONE -> R.string.standalone_invalid_zone
                else -> R.string.standalone_storage_unavailable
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
