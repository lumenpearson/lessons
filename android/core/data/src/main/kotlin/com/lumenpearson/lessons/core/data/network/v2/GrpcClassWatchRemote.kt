package com.lumenpearson.lessons.core.data.network.v2

import com.connectrpc.ConnectException
import com.connectrpc.MethodSpec
import com.connectrpc.ProtocolClientConfig
import com.connectrpc.StreamType
import com.connectrpc.impl.ProtocolClient
import com.connectrpc.okhttp.ConnectOkHttpClient
import com.connectrpc.protocols.NetworkProtocol
import com.lumenpearson.lessons.contract.v2.WatchClassRequest
import com.lumenpearson.lessons.contract.v2.WatchClassResponse
import com.lumenpearson.lessons.core.data.network.BaseUrlInterceptor
import com.lumenpearson.lessons.core.data.network.CleartextPolicy
import com.lumenpearson.lessons.core.data.network.RequestCredentials
import com.lumenpearson.lessons.core.data.repository.ClassActionOwner
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import okhttp3.Protocol

/** One long-lived call, retaining the unary client's pool, signing and policy. */
internal class GrpcClassWatchRemote(
    private val shared: OkHttpClient,
    private val cleartext: CleartextPolicy,
) : ClassWatchRemote {
    override fun revisions(owner: ClassActionOwner): Flow<String> = flow {
        val observation = CallObservation()
        val client = ProtocolClient(
            ConnectOkHttpClient(clientFor(owner).observing(observation)),
            ProtocolClientConfig(
                host = "http://base-url.invalid/api/rpc",
                serializationStrategy = LiteProtobufStrategy(),
                networkProtocol = NetworkProtocol.GRPC,
                timeoutOracle = { null },
            ),
        )
        val stream = client.serverStream(emptyMap(), WatchClass)
        val responses = stream.responseChannel()
        try {
            stream.sendAndClose(WatchClassRequest.getDefaultInstance()).getOrThrow()
            for (response in responses) emit(response.revision)
        } catch (failure: ConnectException) {
            // Only the HTTP body's recorded failure proves transport IO; a decoder can also throw IOException.
            val transport = observation.failure
            if (transport is IOException) throw transport
            val original = observation.failure ?: failure.exception
            if (observation.status == null && original != null) throw original
            throw RpcRefusals.decode(failure, observation.status)
        } finally {
            withContext(NonCancellable) {
                responses.cancel()
                stream.receiveClose()
            }
        }
    }

    internal fun clientFor(owner: ClassActionOwner): OkHttpClient = shared.newBuilder().apply {
        // A heartbeat can arrive at the unary read boundary; neither a read nor a call deadline fits a watch.
        readTimeout(0, TimeUnit.MILLISECONDS)
        callTimeout(0, TimeUnit.MILLISECONDS)
        val index = interceptors().indexOfFirst { it is BaseUrlInterceptor }
        check(index >= 0) { "The shared client must own server URL rewriting" }
        val credentials = RequestCredentials(owner.baseUrl, owner.token, null)
        interceptors()[index] = BaseUrlInterceptor({ credentials }, cleartext)
        if (owner.baseUrl.toHttpUrlOrNull()?.isHttps == false) {
            protocols(listOf(Protocol.H2_PRIOR_KNOWLEDGE))
        }
    }.build()

    private companion object {
        val WatchClass = MethodSpec(
            "lessons.v2.WatchService/WatchClass",
            WatchClassRequest::class,
            WatchClassResponse::class,
            StreamType.SERVER,
        )
    }
}
