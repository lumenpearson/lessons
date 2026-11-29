package com.lumenpearson.lessons.core.data.di

import android.content.Context
import androidx.annotation.VisibleForTesting
import com.lumenpearson.lessons.core.data.github.GithubProject
import com.lumenpearson.lessons.core.data.repository.AppSettings
import com.lumenpearson.lessons.core.data.repository.ShellMode
import com.lumenpearson.lessons.core.model.Timetable
import kotlinx.coroutines.flow.first

interface BackgroundTimetableOwner {
    val backgroundTimetable: BackgroundTimetable
}

/** Reads safe to reach from a widget or alarm before an Activity opens. */
class BackgroundTimetable(
    val snapshotAroundToday: suspend () -> Timetable?,
    val widgetMode: suspend () -> ShellMode,
    val settings: suspend () -> AppSettings,
)


/**
 * The process-wide service locator, initialised from `Application.onCreate`.
 *
 * Why this and not Hilt, deliberately:
 *
 *  * The two components that need the repositories most - the Glance app widget
 *    and the WorkManager workers - are not Hilt-friendly entry points. A Glance
 *    `GlanceAppWidget` is constructed by the framework with no injection site,
 *    and getting a worker injected means `@HiltWorker`, a custom
 *    `Configuration.Provider` and an app-level `WorkerFactory`. All three would
 *    end up calling an `EntryPointAccessors.fromApplication(...)` anyway - which
 *    is a service locator with more ceremony.
 *  * Hilt adds a second annotation processor over every module. Room's KSP round
 *    is already the slowest step in this build; one processor is cheaper than
 *    two, and this app has exactly three injectable objects.
 *  * The whole graph is three lazy singletons with no scoping and no runtime
 *    variants. There is nothing here for a DI framework to decide.
 *
 * The cost is that missing initialisation fails at runtime instead of at compile
 * time, so [container] throws with an instruction rather than an NPE.
 */
object Graph {

    @Volatile
    private var instance: LessonsContainer? = null

    /**
     * Idempotent, and safe to call from any entry point: workers and the widget
     * receiver may run in a process where `Application.onCreate` has already
     * done this, or - after a process restart triggered by WorkManager - be the
     * first thing to touch it.
     *
     * Only the application's [GraphOwner] supplies these constants. Background
     * entry points use [ensureInitialized] so their order cannot pick defaults.
     */
    fun init(
        context: Context,
        transport: String,
        clientVersion: Int,
        appStreaming: Boolean,
        githubClientId: String = "",
        githubProject: GithubProject = GithubProject.UPSTREAM,
    ) {
        if (instance != null) return
        synchronized(this) {
            if (instance == null) {
                require(transport in setOf("rest", "connect", "grpc")) { "Unknown app transport" }
                require(clientVersion > 0) { "The client version must be positive" }
                require(!appStreaming || transport == "grpc") { "App streaming requires grpc" }
                instance = DefaultLessonsContainer(
                    context.applicationContext, transport, clientVersion, appStreaming, githubClientId, githubProject,
                )
            }
        }
    }

    fun ensureInitialized(context: Context) {
        if (instance != null) return
        val owner = context.applicationContext as? GraphOwner
            ?: error("The application must implement GraphOwner")
        owner.initializeLessonsGraph()
        check(instance != null) { "GraphOwner did not initialize the graph" }
    }

    fun backgroundTimetable(context: Context): BackgroundTimetable {
        val app = context.applicationContext
        if (app is BackgroundTimetableOwner) return app.backgroundTimetable
        ensureInitialized(app)
        val standard = container
        // The widget asks the mode first. Defer the repository so a phone without a class never opens its cache.
        return BackgroundTimetable(
            snapshotAroundToday = { standard.timetableRepository.snapshotAroundToday() },
            widgetMode = { standard.shellMode.current().mode },
            settings = { standard.settingsRepository.settings.first() },
        )
    }

    /** @throws IllegalStateException if [init] has not run in this process yet. */
    val container: LessonsContainer
        get() = instance ?: error(
            "LessonsContainer is not initialised. Call Graph.init(context) from " +
                "Application.onCreate() before touching any repository.",
        )

    /**
     * Replaces the graph with fakes. Tests only: there is no way to restore the
     * previous instance, and no production code path should ever swap the graph
     * out from under a running screen.
     */
    @VisibleForTesting
    fun override(container: LessonsContainer) {
        synchronized(this) {
            instance = container
        }
    }
}
