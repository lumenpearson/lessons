package com.lumenpearson.lessons.standalone

import com.lumenpearson.lessons.core.data.repository.CachedWindow
import com.lumenpearson.lessons.core.data.repository.SyncResult
import com.lumenpearson.lessons.core.data.repository.TimetableRepository
import com.lumenpearson.lessons.core.model.SchoolYear
import com.lumenpearson.lessons.core.model.Timetable
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalTimetableProjection
import java.time.Year
import java.time.temporal.ChronoUnit
import java.util.UUID
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

/**
 * Resolves the authored class locally. Calendar year selection expires with the process;
 * the class and its edits remain in the store.
 */
internal class LocalTimetableRepository(
    private val store: LocalClassStore,
    private val projection: LocalTimetableProjection,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
) : TimetableRepository {
    private data class RequestedYears(val classId: UUID, val years: Set<Int>)
    private data class View(
        val authored: AuthoredLocalClass,
        val currentYear: Int,
        val years: Set<Int>,
    )

    private val requestedYears = MutableStateFlow<RequestedYears?>(null)
    private val view = combine(store.observe(), requestedYears) { authored, requested ->
        authored?.let { viewOf(it, requested) }
    }

    override val timetable: Flow<Timetable?> = view.map { it?.let(::project) }
        .distinctUntilChanged()
        .flowOn(dispatcher)

    override val syncedYears: Flow<Set<Int>> = view.map { it?.years.orEmpty() }
        .distinctUntilChanged()

    override suspend fun snapshot(): Timetable? = withContext(dispatcher) {
        store.read()?.let { project(viewOf(it, requestedYears.value)) }
    }

    override suspend fun snapshotAroundToday(): Timetable? = withContext(dispatcher) {
        store.read()?.let { authored ->
            val range = CachedWindow.around(projection.today(authored))
            val days = ChronoUnit.DAYS.between(range.start, range.endInclusive).toInt() + 1
            projection.window(authored, range.start, days).timetable
        }
    }

    override suspend fun refresh(): SyncResult {
        val authored = store.read() ?: return SyncResult.Failed("No local class has been created")
        holdYear(authored, SchoolYear.openingYearOf(projection.today(authored)))
        return SyncResult.Success
    }

    override suspend fun refreshYear(openingYear: Int): SyncResult {
        if (openingYear !in Year.MIN_VALUE until Year.MAX_VALUE) {
            return SyncResult.Failed("School year is out of range")
        }
        val authored = store.read()
        return if (authored == null) {
            SyncResult.Failed("No local class has been created")
        } else {
            holdYear(authored, openingYear)
            SyncResult.Success
        }
    }

    // Remote membership cleanup cannot delete an authored local class.
    override suspend fun forgetClassesOtherThan(keep: Set<Long>) = Unit

    private fun holdYear(authored: AuthoredLocalClass, year: Int) {
        requestedYears.update { request ->
            val years = request?.takeIf { it.classId == authored.classId }?.years.orEmpty()
            RequestedYears(authored.classId, years + year)
        }
    }

    private fun viewOf(authored: AuthoredLocalClass, requested: RequestedYears?): View {
        val current = SchoolYear.openingYearOf(projection.today(authored))
        val held = requested?.takeIf { it.classId == authored.classId }?.years.orEmpty()
        return View(authored, current, held + current)
    }

    private fun project(view: View): Timetable {
        val years = view.years.sorted().associateWith { projection.year(view.authored, it).timetable }
        return years.getValue(view.currentYear).copy(
            days = years.values.flatMap { it.days },
            nextSchoolDay = years.values.last().nextSchoolDay,
        )
    }
}
