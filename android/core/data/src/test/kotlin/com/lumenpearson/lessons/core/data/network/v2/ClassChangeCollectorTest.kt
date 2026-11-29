package com.lumenpearson.lessons.core.data.network.v2

import com.connectrpc.Code
import com.lumenpearson.lessons.core.data.repository.ClassActionOwner
import com.lumenpearson.lessons.core.data.repository.SyncResult
import java.io.IOException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClassChangeCollectorTest {
    private val owner = ClassActionOwner(7, "https://school.invalid/", "synthetic-device")

    @Test
    fun `heartbeats are opaque and a clean completion does not reopen`() = runTest {
        var opened = 0
        val refreshed = mutableListOf<ClassActionOwner>()
        val remote = remote { opened++; flowOf("not-a-number", "not-a-number", "next") }

        ClassChangeCollector(remote, { refreshed += it; SyncResult.Success }).collect(flowOf(owner))

        assertEquals(1, opened)
        assertEquals(listOf(owner, owner), refreshed)
    }

    @Test
    fun `a reconnect retains the last revision and backs off`() = runTest {
        var opened = 0
        val waits = mutableListOf<Long>()
        val refreshed = mutableListOf<ClassActionOwner>()
        val remote = remote {
            opened++
            flow {
                emit("revision-a")
                if (opened == 1) throw IOException("synthetic dropped connection")
                emit("revision-b")
            }
        }

        ClassChangeCollector(remote, { refreshed += it; SyncResult.Success }, { waits += it }).collect(flowOf(owner))

        assertEquals(2, opened)
        assertEquals(listOf(1000L), waits)
        assertEquals(listOf(owner, owner), refreshed)
    }

    @Test
    fun `a terminal reason stops even when its RPC code would otherwise retry`() = runTest {
        for (reason in listOf("FEATURE_UNSUPPORTED", "DEVICE_TOKEN_INVALID", "CLIENT_TOO_OLD")) {
            var opened = 0
            val waits = mutableListOf<Long>()
            val remote = remote {
                opened++
                flow<String> { throw RemoteError(Code.UNAVAILABLE, reason = reason) }
            }

            ClassChangeCollector(remote, { error("No revision was received") }, { waits += it })
                .collect(flowOf(owner))

            assertEquals(1, opened)
            assertEquals(emptyList<Long>(), waits)
        }
    }

    @Test
    fun `owner replacement and foreground cancellation close the old subscription`() = runTest {
        val replacement = owner.copy(token = "synthetic-replacement")
        val owners = MutableStateFlow<ClassActionOwner?>(owner)
        val closed = mutableListOf<ClassActionOwner>()
        val refreshed = mutableListOf<ClassActionOwner>()
        val remote = remote { current ->
            flow {
                try { emit("revision"); awaitCancellation() }
                finally { closed += current }
            }
        }
        val job = backgroundScope.launch {
            ClassChangeCollector(remote, { refreshed += it; SyncResult.Success }).collect(owners)
        }
        runCurrent()
        owners.value = replacement
        runCurrent()
        assertEquals(listOf(owner), closed)
        assertEquals(listOf(owner, replacement), refreshed)

        job.cancelAndJoin()

        assertEquals(listOf(owner, replacement), closed)
    }

    @Test
    fun `leaving the foreground cancels backoff without another request`() = runTest {
        var opened = 0
        val remote = remote { opened++; flow<String> { throw IOException("synthetic offline") } }
        val job = backgroundScope.launch {
            ClassChangeCollector(remote, { SyncResult.Success }).collect(flowOf(owner))
        }
        runCurrent()
        job.cancelAndJoin()
        advanceUntilIdle()

        assertEquals(1, opened)
    }

    @Test
    fun `no selected owner starts no subscription`() = runTest {
        ClassChangeCollector(remote { error("No owner") }, { error("No revision") })
            .collect(flowOf(null))
    }

    @Test
    fun `a failed refresh retries the same revision without reopening a clean stream`() = runTest {
        var opened = 0
        var attempts = 0
        val waits = mutableListOf<Long>()
        val remote = remote { opened++; flowOf("pending", "pending") }
        ClassChangeCollector(remote, {
            assertEquals(owner, it)
            attempts++
            if (attempts == 1) SyncResult.Failed("synthetic offline") else SyncResult.Success
        }, { waits += it }).collect(flowOf(owner))

        assertEquals(1, opened)
        assertEquals(2, attempts)
        assertEquals(listOf(1_000L), waits)
    }

    @Test
    fun `a terminal refresh outcome stops without retrying or accepting more revisions`() = runTest {
        var attempts = 0
        val waits = mutableListOf<Long>()
        ClassChangeCollector(remote { flowOf("first", "second") }, {
            attempts++
            SyncResult.Unauthorised
        }, { waits += it }).collect(flowOf(owner))

        assertEquals(1, attempts)
        assertEquals(emptyList<Long>(), waits)
    }

    private fun remote(open: (ClassActionOwner) -> Flow<String>) = object : ClassWatchRemote {
        override fun revisions(owner: ClassActionOwner): Flow<String> = open(owner)
    }
}
