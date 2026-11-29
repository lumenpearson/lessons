package com.lumenpearson.lessons.standalone

import android.database.sqlite.SQLiteException
import androidx.annotation.StringRes
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.model.local.LocalClassSnapshot
import com.lumenpearson.lessons.core.standalone.AuthoredLocalClass
import com.lumenpearson.lessons.core.standalone.LocalClassStore
import com.lumenpearson.lessons.core.standalone.LocalEditResult
import kotlinx.coroutines.CancellationException

@StringRes
internal suspend fun commitSchedule(
    store: LocalClassStore,
    authored: AuthoredLocalClass,
    revision: Long,
    @StringRes invalid: Int,
    update: (LocalClassSnapshot) -> LocalClassSnapshot,
): Int? = commitLocalWrite(invalid) {
    val draft = authored.draft.copy(schedule = update(authored.draft.schedule))
    store.update(revision, draft)
}

@StringRes
internal suspend fun commitLocalWrite(
    @StringRes invalid: Int,
    write: suspend () -> LocalEditResult,
): Int? {
    return try {
        when (write()) {
            is LocalEditResult.Committed -> null
            is LocalEditResult.Conflict -> R.string.standalone_edit_conflict
            is LocalEditResult.Invalid -> invalid
        }
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (_: SQLiteException) {
        R.string.standalone_storage_unavailable
    } catch (_: IllegalStateException) {
        R.string.standalone_storage_unavailable
    }
}
