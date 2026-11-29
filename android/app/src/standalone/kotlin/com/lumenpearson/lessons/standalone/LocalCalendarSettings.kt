package com.lumenpearson.lessons.standalone

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.model.Term
import com.lumenpearson.lessons.core.model.TermKind
import com.lumenpearson.lessons.core.model.local.LocalBellPeriod
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import java.time.LocalDate
import kotlinx.coroutines.launch

private val CalendarFieldSpacing = 8.dp
private val CalendarEditorHeight = 380.dp

private const val QUARTER_COUNT = 4
private const val SEMESTER_COUNT = 2

private enum class CalendarEditor(@get:StringRes val label: Int) {
    BELLS(R.string.admin_bells_title),
    TERMS(R.string.standalone_school_terms),
}

@Composable
internal fun LocalCalendarSettings(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    openingYear: Int,
    openCalendar: Boolean,
) {
    var expanded by remember { mutableStateOf(false) }
    var editing by rememberSaveable { mutableStateOf<CalendarEditor?>(null) }
    var revision by rememberSaveable { mutableStateOf<Long?>(null) }
    var editedYear by rememberSaveable { mutableStateOf(openingYear) }
    LaunchedEffect(openCalendar) {
        if (openCalendar) {
            expanded = false
            editing = null
            revision = null
        }
    }
    Box {
        TextButton(onClick = { expanded = true }) { Text(correctedString(R.string.standalone_calendar_settings)) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (editor in CalendarEditor.entries) {
                DropdownMenuItem(
                    text = { Text(correctedString(editor.label)) },
                    onClick = {
                        editing = editor
                        revision = authored.revision
                        editedYear = openingYear
                        expanded = false
                    },
                )
            }
        }
    }
    val expected = revision
    if (expected != null) {
        val close = {
            editing = null
            revision = null
        }
        when (editing) {
            CalendarEditor.BELLS -> LocalBellEditor(store, authored, expected, close)
            CalendarEditor.TERMS -> LocalTermEditor(store, authored, expected, editedYear, close)
            null -> Unit
        }
    }
}

internal fun firstUnusedBellSchedule(used: Set<Int>): Int = (1..Int.MAX_VALUE).first { it !in used }

@Composable
private fun LocalBellEditor(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    revision: Long,
    onClose: () -> Unit,
) {
    val schedule = authored.draft.schedule
    val id = schedule.defaultBellScheduleId ?: firstUnusedBellSchedule(schedule.bells.keys)
    val periods = schedule.bells[id].orEmpty()
    val first = periods.minByOrNull { it.index }
    var index by rememberSaveable { mutableStateOf(first?.index?.toString() ?: "1") }
    var start by rememberSaveable { mutableStateOf(first?.startsAt?.toString().orEmpty()) }
    var end by rememberSaveable { mutableStateOf(first?.endsAt?.toString().orEmpty()) }
    CalendarEditorDialog(
        title = correctedString(R.string.admin_bells_title),
        canSave = index.isNotBlank() && start.isNotBlank() && end.isNotBlank(),
        onClose = onClose,
        save = {
            val position = index.trim().toIntOrNull()
            val startsAt = parseBell(start)
            val endsAt = parseBell(end)
            if (position == null || startsAt == null || endsAt == null) {
                R.string.standalone_invalid_bells
            } else if (startsAt >= endsAt) {
                R.string.standalone_invalid_bells
            } else {
                val period = LocalBellPeriod(position, startsAt, endsAt)
                commitSchedule(store, authored, revision, R.string.standalone_invalid_bell_period) {
                    val updated = periods.filterNot { it.index == position } + period
                    it.copy(bells = it.bells + (id to updated), defaultBellScheduleId = id)
                }
            }
        },
    ) { saving ->
        LocalEditorField(
            index,
            { value ->
                val selected = periods.firstOrNull { it.index == value.trim().toIntOrNull() }
                index = value
                start = selected?.startsAt?.toString().orEmpty()
                end = selected?.endsAt?.toString().orEmpty()
            },
            R.string.standalone_lesson_number, saving, KeyboardType.Number,
        )
        LocalEditorField(start, { start = it }, R.string.standalone_bell_start, saving, KeyboardType.Ascii)
        LocalEditorField(end, { end = it }, R.string.standalone_bell_end, saving, KeyboardType.Ascii)
    }
}

@Composable
private fun LocalTermEditor(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    revision: Long,
    openingYear: Int,
    onClose: () -> Unit,
) {
    val existing = authored.draft.schedule.termsByYear[openingYear].orEmpty()
    var kind by rememberSaveable { mutableStateOf(existing.firstOrNull()?.kind ?: TermKind.QUARTER) }
    var quarters by rememberSaveable { mutableStateOf(termDates(TermKind.QUARTER, existing)) }
    var semesters by rememberSaveable { mutableStateOf(termDates(TermKind.SEMESTER, existing)) }
    var reset by rememberSaveable { mutableStateOf(false) }
    val dates = if (kind == TermKind.QUARTER) quarters else semesters
    val entered = dates.any { it.isNotBlank() }
    val completePairs = dates.chunked(2).all { (start, end) -> start.isBlank() == end.isBlank() }

    CalendarEditorDialog(
        title = correctedString(R.string.standalone_school_terms_year, openingYear, openingYear + 1),
        canSave = reset || (entered && completePairs),
        onClose = onClose,
        save = {
            val terms = if (reset) emptyList() else parseTerms(kind, dates)
            if (terms == null) {
                R.string.standalone_invalid_term
            } else {
                commitSchedule(store, authored, revision, R.string.standalone_invalid_term) { schedule ->
                    val years = if (reset) schedule.termsByYear - openingYear
                    else schedule.termsByYear + (openingYear to terms)
                    schedule.copy(termsByYear = years)
                }
            }
        },
    ) { saving ->
        if (reset) {
            Text(correctedString(R.string.standalone_reset_terms_detail))
            TextButton(onClick = { reset = false }, enabled = !saving) {
                Text(correctedString(R.string.action_back))
            }
        } else {
            Text(correctedString(R.string.standalone_terms_calendar_effect))
            TermDateFields(
                kind = kind,
                dates = dates,
                onKindChange = { kind = it },
                onDateChange = { slot, value ->
                    val edited = ArrayList(dates).apply { set(slot, value) }
                    if (kind == TermKind.QUARTER) quarters = edited else semesters = edited
                },
                saving = saving,
            )
            if (existing.isNotEmpty()) {
                TextButton(onClick = { reset = true }, enabled = !saving) {
                    Text(correctedString(R.string.standalone_reset_terms))
                }
            }
        }
    }
}

@Composable
private fun TermDateFields(
    kind: TermKind,
    dates: List<String>,
    onKindChange: (TermKind) -> Unit,
    onDateChange: (Int, String) -> Unit,
    saving: Boolean,
) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(CalendarFieldSpacing)) {
        for (choice in TermKind.entries) {
            FilterChip(
                selected = choice == kind,
                onClick = { onKindChange(choice) },
                enabled = !saving,
                label = { Text(correctedString(choice.editorLabel())) },
            )
        }
    }
    for (position in 1..kind.termCount) {
        val startsAt = (position - 1) * 2
        val endsAt = startsAt + 1
        val title = if (kind == TermKind.QUARTER) R.string.term_quarter else R.string.term_semester
        Text(correctedString(title, position), style = MaterialTheme.typography.titleSmall)
        LocalEditorField(
            dates[startsAt], { onDateChange(startsAt, it) }, R.string.standalone_term_start, saving, KeyboardType.Ascii,
        )
        LocalEditorField(
            dates[endsAt], { onDateChange(endsAt, it) }, R.string.standalone_term_end, saving, KeyboardType.Ascii,
        )
    }
}

private val TermKind.termCount: Int get() = if (this == TermKind.QUARTER) QUARTER_COUNT else SEMESTER_COUNT

@StringRes
private fun TermKind.editorLabel(): Int =
    if (this == TermKind.QUARTER) R.string.standalone_quarters else R.string.standalone_semesters

private fun termDates(kind: TermKind, terms: List<Term>): ArrayList<String> =
    ArrayList((1..kind.termCount).flatMap { position ->
        val term = terms.firstOrNull { it.kind == kind && it.index == position }
        listOf(term?.startsOn?.toString().orEmpty(), term?.endsOn?.toString().orEmpty())
    })

private fun parseTerms(kind: TermKind, values: List<String>): List<Term>? {
    val entered = values.chunked(2).withIndex().filter { (_, dates) -> dates.any { it.isNotBlank() } }
    return entered.map { (index, dates) ->
        val endpoints = dates.mapNotNull(::parseTermDate)
        if (endpoints.size != 2) return null
        Term(index + 1, kind, endpoints[0], endpoints[1])
    }
}

private val IsoDate = Regex("[0-9]{4}-[0-9]{2}-[0-9]{2}")

private fun parseTermDate(value: String): LocalDate? =
    value.trim().takeIf(IsoDate::matches)?.let { runCatching { LocalDate.parse(it) }.getOrNull() }

@Composable
private fun CalendarEditorDialog(
    title: String,
    canSave: Boolean,
    onClose: () -> Unit,
    save: suspend () -> Int?,
    fields: @Composable (saving: Boolean) -> Unit,
) {
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    AlertDialog(
        onDismissRequest = { if (!saving) onClose() },
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier.heightIn(max = CalendarEditorHeight).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(CalendarFieldSpacing),
            ) {
                fields(saving)
                error?.let { Text(correctedString(it), color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    saving = true
                    error = null
                    scope.launch {
                        try {
                            val problem = save()
                            error = problem
                            if (problem == null) onClose()
                        } finally {
                            saving = false
                        }
                    }
                },
                enabled = !saving && canSave && error != R.string.standalone_edit_conflict,
            ) { Text(correctedString(if (saving) R.string.standalone_saving else R.string.action_save)) }
        },
        dismissButton = {
            TextButton(onClick = onClose, enabled = !saving) { Text(correctedString(R.string.action_cancel)) }
        },
    )
}
