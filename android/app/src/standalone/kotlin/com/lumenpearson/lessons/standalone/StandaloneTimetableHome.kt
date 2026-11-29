package com.lumenpearson.lessons.standalone

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.data.repository.AppSettings
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.designsystem.theme.LessonsTheme
import com.lumenpearson.lessons.core.designsystem.theme.ScreenPadding
import com.lumenpearson.lessons.core.model.SchoolYear
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.ui.week.ScheduleView
import com.lumenpearson.lessons.ui.week.WeekScreen
import com.lumenpearson.lessons.ui.week.WeekViewModel
import java.time.LocalDate

@Composable
internal fun StandaloneTimetableHome(
    app: StandaloneLessonsApplication,
    openDate: LocalDate?,
    onDateOpened: () -> Unit,
) {
    val settings by app.settings.settings.collectAsStateWithLifecycle(initialValue = AppSettings())
    LessonsTheme(
        themeMode = settings.themeMode,
        dynamicColor = settings.dynamicColor,
        pitchBlack = settings.pitchBlack,
        font = settings.appFont,
        textScale = settings.textScale,
    ) {
        var lessonRevision by rememberSaveable { mutableStateOf<Long?>(null) }
        var notificationsOpen by rememberSaveable { mutableStateOf(false) }
        LaunchedEffect(openDate) {
            if (openDate != null) {
                lessonRevision = null
                notificationsOpen = false
            }
        }
        if (notificationsOpen) {
            StandaloneNotifications(settings.alerts, app::updateAlerts) { notificationsOpen = false }
            return@LessonsTheme
        }
        val editing = lessonRevision
        if (editing != null) {
            LocalWeeklyLessonEditor(app.store, editing) { lessonRevision = null }
            return@LessonsTheme
        }
        LocalClassEntry(app.store, openDate != null) { authored, editDetails ->
            StandaloneCalendar(
                app = app,
                authored = authored,
                openDate = openDate,
                onDateOpened = onDateOpened,
                editDetails = editDetails,
                onAddLesson = { lessonRevision = authored.revision },
                onOpenNotifications = { notificationsOpen = true },
            )
        }
    }
}

@Composable
private fun StandaloneCalendar(
    app: StandaloneLessonsApplication,
    authored: AuthoredLocalClass,
    openDate: LocalDate?,
    onDateOpened: () -> Unit,
    editDetails: () -> Unit,
    onAddLesson: () -> Unit,
    onOpenNotifications: () -> Unit,
) {
    var lessonToEdit by rememberSaveable { mutableStateOf<String?>(null) }
    var recurringEditRevision by rememberSaveable { mutableStateOf<Long?>(null) }
    var dayToEdit by rememberSaveable { mutableStateOf<Long?>(null) }
    var dayEditRevision by rememberSaveable { mutableStateOf<Long?>(null) }
    val factory = remember(app) {
        viewModelFactory { initializer { WeekViewModel(app.timetable, app.settings) } }
    }
    val calendar: WeekViewModel = viewModel(factory = factory)
    val calendarState by calendar.uiState.collectAsStateWithLifecycle()
    val weeklyEntries = authored.draft.schedule.template
    val selectedEntries = weeklyEntries.filter { it.weekday == calendarState.selected.dayOfWeek.value }
    LaunchedEffect(openDate) {
        val date = openDate ?: return@LaunchedEffect
        lessonToEdit = null
        recurringEditRevision = null
        dayToEdit = null
        dayEditRevision = null
        calendar.select(date)
        calendar.setView(ScheduleView.DAY)
        onDateOpened()
    }
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = ScreenPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                authored.draft.name,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            TextButton(onClick = editDetails) { Text(correctedString(R.string.standalone_edit_title)) }
        }
        FlowRow(Modifier.padding(horizontal = ScreenPadding)) {
            TextButton(onClick = onAddLesson) {
                Text(correctedString(R.string.standalone_add_lesson))
            }
            if (selectedEntries.isNotEmpty() && !calendarState.isLoading) {
                RecurringLessonMenu(selectedEntries) { entry ->
                    lessonToEdit = entry.recurringKey()
                    recurringEditRevision = authored.revision
                }
            }
            TextButton(onClick = onOpenNotifications) {
                Text(correctedString(R.string.settings_alerts))
            }
            if (!calendarState.isLoading) {
                LocalCalendarSettings(app.store, authored, calendarState.anchorYear, openDate != null)
                TextButton(
                    onClick = {
                        dayToEdit = calendarState.selected.toEpochDay()
                        dayEditRevision = authored.revision
                    },
                    enabled = calendarState.selected in SchoolYear.boundsAt(calendarState.selected),
                ) { Text(correctedString(R.string.standalone_edit_date)) }
            }
        }
        WeekScreen(Modifier.weight(1f), calendar)
    }
    val recurringKey = lessonToEdit
    val editRevision = recurringEditRevision
    if (recurringKey != null && editRevision != null) {
        LocalRecurringLessonDialog(
            store = app.store,
            authored = authored,
            entry = weeklyEntries.firstOrNull { it.recurringKey() == recurringKey },
            revision = editRevision,
            onClose = {
                lessonToEdit = null
                recurringEditRevision = null
            },
        )
    }
    val editorDay = dayToEdit
    val editorRevision = dayEditRevision
    if (editorDay != null && editorRevision != null) {
        LocalDateOverrideDialog(
            store = app.store,
            authored = authored,
            date = LocalDate.ofEpochDay(editorDay),
            revision = editorRevision,
            onClose = {
                dayToEdit = null
                dayEditRevision = null
            },
        )
    }
}
