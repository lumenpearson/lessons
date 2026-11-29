package com.lumenpearson.lessons.core.data.network.v2

import com.lumenpearson.lessons.contract.v2.WatchClassRequest
import com.lumenpearson.lessons.contract.v2.WatchClassResponse
import com.lumenpearson.lessons.core.data.network.CleartextPolicy
import com.lumenpearson.lessons.core.data.repository.ClassActionOwner
import com.lumenpearson.lessons.core.data.repository.SyncResult
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import mockwebserver3.MockResponse
import mockwebserver3.SocketEffect
import okhttp3.Headers
import okhttp3.ResponseBody
import okio.Buffer
import okio.ForwardingSource
import okio.buffer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class GrpcClassWatchRemoteTest {
    @Test
    fun `the real H2 stream uses its initiating server and bearer and reads all revisions`() = runBlocking {
        V2BindingFixture("grpc").use { fixture ->
            val owner = ClassActionOwner(7, fixture.credentials.baseUrl, "synthetic-initiator")
            fixture.credentials = fixture.credentials.copy(
                baseUrl = "https://successor.invalid/", classToken = "synthetic-successor",
            )
            val revisions = listOf("opaque-a", "opaque-a", "opaque-b")
            val body = Buffer()
            for (revision in revisions) {
                val message = WatchClassResponse.newBuilder().setRevision(revision).build()
                body.writeByte(0).writeInt(message.serializedSize).write(message.toByteArray())
            }
            fixture.server.enqueue(MockResponse.Builder().code(200)
                .addHeader("Content-Type", "application/grpc+proto").body(body)
                .trailers(Headers.Builder().add("grpc-status", "0").build()).build())
            val remote = GrpcClassWatchRemote(fixture.client, CleartextPolicy { true })

            assertEquals(revisions, withTimeout(5_000) { remote.revisions(owner).toList() })

            val sent = checkNotNull(fixture.server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("/school/api/rpc/lessons.v2.WatchService/WatchClass", sent.url.encodedPath)
            assertEquals("Bearer synthetic-initiator", sent.headers["Authorization"])
            assertEquals("73", sent.headers["X-Lessons-Client"])
            assertNull(sent.headers["grpc-timeout"])
            val frame = Buffer().write(checkNotNull(sent.body))
            assertEquals(0, frame.readByte().toInt())
            val length = frame.readInt().toLong()
            assertEquals(
                WatchClassRequest.getDefaultInstance(),
                WatchClassRequest.parseFrom(frame.readByteArray(length)),
            )
            assertEquals(1, fixture.server.requestCount)
        }
    }

    @Test
    fun `stream deadlines are removed without changing the shared unary resources`() {
        V2BindingFixture("grpc").use { fixture ->
            val owner = ClassActionOwner(7, fixture.credentials.baseUrl, "synthetic-device")
            val stream = GrpcClassWatchRemote(fixture.client, CleartextPolicy { true }).clientFor(owner)

            assertSame(fixture.client.connectionPool, stream.connectionPool)
            assertSame(fixture.client.dispatcher, stream.dispatcher)
            assertEquals(0, stream.callTimeoutMillis)
            assertEquals(0, stream.readTimeoutMillis)
            assertEquals(fixture.client.connectTimeoutMillis, stream.connectTimeoutMillis)
            assertEquals(fixture.client.writeTimeoutMillis, stream.writeTimeoutMillis)
            assertEquals(60_000, fixture.client.callTimeoutMillis)
            assertEquals(30_000, fixture.client.readTimeoutMillis)
        }
    }

    @Test
    fun `a real H2 body reset takes transient backoff and reconnects`() = runBlocking {
        V2BindingFixture("grpc").use { fixture ->
            val owner = ClassActionOwner(7, fixture.credentials.baseUrl, "synthetic-device")
            fixture.server.enqueue(MockResponse.Builder().code(200)
                .addHeader("Content-Type", "application/grpc+proto").body(frames(128))
                .onResponseBody(SocketEffect.CloseStream(http2ErrorCode = 2)).build())
            fixture.success("", WatchClassResponse.newBuilder().setRevision("after-reset").build())
            val waits = mutableListOf<Long>()
            var refreshed = 0
            val remote = GrpcClassWatchRemote(fixture.client, CleartextPolicy { true })

            withTimeout(5_000) {
                ClassChangeCollector(remote, { refreshed++; SyncResult.Success }, { waits += it })
                    .collect(flowOf(owner))
            }

            assertEquals(2, fixture.server.requestCount)
            assertEquals(listOf(1_000L), waits)
            assertTrue(refreshed >= 1)
        }
    }

    @Test
    fun `cancellation releases an H2 callback while its revision consumer is suspended`() = runBlocking {
        V2BindingFixture("grpc").use { fixture ->
            val owner = ClassActionOwner(7, fixture.credentials.baseUrl, "synthetic-device")
            fixture.server.enqueue(MockResponse.Builder().code(200)
                .addHeader("Content-Type", "application/grpc+proto").body(frames(128))
                .trailers(Headers.Builder().add("grpc-status", "0").build()).build())
            val entered = CompletableDeferred<Unit>()
            val thirdFrameRead = CompletableDeferred<Unit>()
            val client = fixture.client.newBuilder().addInterceptor { chain ->
                val response = chain.proceed(chain.request())
                response.newBuilder().body(response.body.observeFrameRead(frames(3).size, thirdFrameRead)).build()
            }.build()
            val remote = GrpcClassWatchRemote(client, CleartextPolicy { true })
            val collecting = launch(Dispatchers.Default) {
                remote.revisions(owner).collect { entered.complete(Unit); awaitCancellation() }
            }
            try {
                withTimeout(5_000) { entered.await() }
                // The consumer holds frame one, frame two fills the SDK channel, and frame three reaches its sender.
                withTimeout(5_000) { thirdFrameRead.await() }
                withTimeout(5_000) { collecting.cancelAndJoin() }
                withTimeout(5_000) {
                    while (fixture.client.dispatcher.runningCallsCount() != 0) delay(10)
                }
                assertEquals(1, fixture.server.requestCount)
            } finally {
                collecting.cancel()
            }
        }
    }

    private fun frames(count: Int): Buffer = Buffer().apply {
        repeat(count) { index ->
            val message = WatchClassResponse.newBuilder().setRevision("revision-$index").build()
            writeByte(0).writeInt(message.serializedSize).write(message.toByteArray())
        }
    }

    private fun ResponseBody.observeFrameRead(bytes: Long, reached: CompletableDeferred<Unit>): ResponseBody {
        var read = 0L
        val limited = object : ForwardingSource(source()) {
            override fun read(sink: Buffer, byteCount: Long): Long {
                val count = super.read(sink, minOf(byteCount, 1L))
                if (count > 0) {
                    read += count
                    if (read >= bytes) reached.complete(Unit)
                }
                return count
            }
        }.buffer()
        return object : ResponseBody() {
            override fun contentType() = this@observeFrameRead.contentType()
            override fun contentLength() = this@observeFrameRead.contentLength()
            override fun source() = limited
        }
    }
}
