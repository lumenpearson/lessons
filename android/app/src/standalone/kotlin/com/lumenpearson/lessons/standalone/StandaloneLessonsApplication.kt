package com.lumenpearson.lessons.standalone

import android.app.Application
import android.database.sqlite.SQLiteException
import android.util.Log
import androidx.compose.runtime.Composable
import com.lumenpearson.lessons.MainContentOwner
import com.lumenpearson.lessons.core.data.di.BackgroundTimetable
import com.lumenpearson.lessons.core.data.di.BackgroundTimetableOwner
import com.lumenpearson.lessons.core.data.notifications.SchoolAlerts
import com.lumenpearson.lessons.core.data.repository.SettingsRepository
import com.lumenpearson.lessons.core.data.repository.ShellMode
import com.lumenpearson.lessons.core.data.sync.DataSyncBroadcast
import com.lumenpearson.lessons.core.model.AlertPreferences
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalTimetableProjection
import java.time.LocalDate
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** The local flavor supplies its own reads even when a widget starts the process. */
class StandaloneLessonsApplication : Application(), BackgroundTimetableOwner, MainContentOwner {
    // Alert planning blocks around reads that project the timetable on Dispatchers.Default.
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    internal val store by lazy { LocalClassStore.open(this) }
    internal val settings by lazy { SettingsRepository.local(this) }
    internal val timetable by lazy { LocalTimetableRepository(store, LocalTimetableProjection()) }

    override val backgroundTimetable: BackgroundTimetable by lazy {
        BackgroundTimetable(
            snapshotAroundToday = { timetable.snapshotAroundToday() },
            widgetMode = { if (store.read() == null) ShellMode.NONE else ShellMode.CLASS },
            settings = { settings.settings.first() },
        )
    }

    @Composable
    override fun MainContent(openDate: LocalDate?, onDateOpened: () -> Unit) {
        StandaloneTimetableHome(this, openDate, onDateOpened)
    }

    internal fun updateAlerts(transform: (AlertPreferences) -> AlertPreferences) {
        applicationScope.launch(Dispatchers.Main.immediate) {
            settings.update { it.copy(alerts = transform(it.alerts)) }
        }
    }

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch {
            val app = this@StandaloneLessonsApplication
            SchoolAlerts.onAppStart(app)
            // The form can leave composition after Room commits and before its suspend call resumes.
            store.observe().filterNotNull()
                .catch { failure ->
                    if (failure is CancellationException) throw failure
                    if (failure !is SQLiteException && failure !is IllegalStateException) throw failure
                    Log.w("LessonsLocalClass", "Could not observe the local timetable")
                }
                .collect {
                    DataSyncBroadcast.send(app)
                    SchoolAlerts.onDataChanged(app)
                }
        }
    }
}
