package com.lumenpearson.lessons.ui.admin

import com.lumenpearson.lessons.core.data.repository.ManageRepository

/** Navigation remembers successful token positions, never an inferred server offset or total. */
internal class LogActions(
    private val plumbing: ManagementPlumbing,
    private val repository: ManageRepository,
) {
    private var visit = 0L

    fun openLog() {
        visit++
        load(LogPosition(), emptyList(), opening = true)
    }

    fun closeLog() {
        visit++
    }

    fun loadLog() = load(LogPosition(), emptyList())

    fun showNextLogPage() {
        val state = plumbing.state.value
        val page = state.log.value ?: return
        if (state.log.loading || !state.logNavigation.canAdvance(page)) return
        val navigation = state.logNavigation
        val next = LogPosition(page.nextPageToken, navigation.current.firstRow + page.entries.size)
        load(next, navigation.previous + navigation.current)
    }

    fun showPreviousLogPage() {
        val state = plumbing.state.value
        if (state.log.loading) return
        val previous = state.logNavigation.previous
        val target = previous.lastOrNull() ?: return
        load(target, previous.dropLast(1))
    }

    private fun load(position: LogPosition, previous: List<LogPosition>, opening: Boolean = false) {
        if (!opening && plumbing.state.value.log.loading) return
        val requestVisit = visit
        plumbing.read({
            if (opening) it.copy(log = Remote(loading = true), logNavigation = LogNavigation())
            else it.copy(log = it.log.copy(loading = true, failure = null))
        }) {
            if (requestVisit != visit) return@read
            val result = request(repository) { log(pageToken = position.token) }
            // An old visit can receive even a session-ending refusal after the sheet reopens.
            if (requestVisit != visit) return@read
            finish(result) { current, value, failure ->
                current.copy(
                    log = Remote(value ?: current.log.value, false, failure),
                    // A failed turn retains both the visible page and the path back to it.
                    logNavigation = if (value == null) current.logNavigation else LogNavigation(position, previous),
                )
            }
        }
    }
}
