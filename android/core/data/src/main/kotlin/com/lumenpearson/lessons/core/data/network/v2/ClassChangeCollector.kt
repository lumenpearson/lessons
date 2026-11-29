package com.lumenpearson.lessons.core.data.network.v2

import com.connectrpc.Code
import com.lumenpearson.lessons.core.data.network.ServerAddressMissingException
import com.lumenpearson.lessons.core.data.repository.ClassActionOwner
import com.lumenpearson.lessons.core.data.repository.SyncResult
import java.io.IOException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.takeWhile

internal fun interface ClassWatchRemote {
    fun revisions(owner: ClassActionOwner): Flow<String>
}

/** The caller owns the foreground lifetime; a clean server end stays ended. */
internal class ClassChangeCollector(
    private val remote: ClassWatchRemote,
    private val refresh: suspend (ClassActionOwner) -> SyncResult,
    private val retryDelay: suspend (Long) -> Unit = { delay(it) },
) {
    suspend fun collect(owners: Flow<ClassActionOwner?>) {
        owners.distinctUntilChanged().collectLatest { owner ->
            if (owner != null) watch(owner)
        }
    }

    private suspend fun watch(owner: ClassActionOwner) {
        var revision: String? = null
        var backoff = InitialBackoffMillis
        while (true) {
            val retry = try {
                remote.revisions(owner).takeWhile { received ->
                    backoff = InitialBackoffMillis
                    if (revision == received) {
                        true
                    } else {
                        val applied = refreshUntilApplied(owner)
                        if (applied) revision = received
                        applied
                    }
                }.collect()
                false
            } catch (failure: IOException) {
                failure !is ServerAddressMissingException
            } catch (failure: RemoteError) {
                failure.canRetryWatch()
            }
            if (!retry) break
            retryDelay(backoff)
            backoff = (backoff * 2).coerceAtMost(MaxBackoffMillis)
        }
    }

    private suspend fun refreshUntilApplied(owner: ClassActionOwner): Boolean {
        var backoff = InitialBackoffMillis
        while (true) {
            when (refresh(owner)) {
                SyncResult.Success -> return true
                is SyncResult.Failed -> {
                    retryDelay(backoff)
                    backoff = (backoff * 2).coerceAtMost(MaxBackoffMillis)
                }
                else -> return false
            }
        }
    }

    private fun RemoteError.canRetryWatch(): Boolean = reason !in TerminalReasons && code in TransientCodes

    companion object {
        private const val InitialBackoffMillis = 1_000L
        private const val MaxBackoffMillis = 30_000L
        private val TerminalReasons = setOf("FEATURE_UNSUPPORTED", "DEVICE_TOKEN_INVALID", "CLIENT_TOO_OLD")
        private val TransientCodes = setOf(
            Code.UNAVAILABLE, Code.DEADLINE_EXCEEDED, Code.RESOURCE_EXHAUSTED,
            Code.ABORTED, Code.INTERNAL_ERROR,
        )
    }
}
