package com.lumenpearson.lessons.core.data.network.v2

import com.lumenpearson.lessons.core.data.network.RequestCredentials
import java.io.IOException
import okhttp3.Interceptor
import okhttp3.OkHttpClient

/** Owned by one call; callback and coroutine threads never share it with another request. */
internal class CallObservation(private val expected: RequestCredentials? = null) {
    @Volatile
    var credentials: RequestCredentials? = null
        private set

    @Volatile
    var status: Int? = null

    @Volatile
    var failure: Throwable? = null

    fun recordRequest(actual: RequestCredentials) {
        if (expected != null &&
            (actual.baseUrl != expected.baseUrl || actual.classToken != expected.classToken)
        ) {
            throw IOException("The membership changed before the request was sent")
        }
        credentials = actual
    }
}

/** A credential-minting answer paired with the server that actually returned it. */
internal data class ServerAnswer<out T>(val value: T, val serverAddress: String)

internal fun <T> CallObservation.bind(value: T): ServerAnswer<T> = ServerAnswer(
    value,
    credentials?.baseUrl ?: throw IOException("The response has no request identity"),
)

/** The official RPC adapter accepts a client, so the tagging view shares all expensive resources. */
internal fun OkHttpClient.observing(observation: CallObservation): OkHttpClient = newBuilder().apply {
    interceptors().add(0, Interceptor { chain ->
        chain.proceed(chain.request().newBuilder().tag(CallObservation::class.java, observation).build())
    })
}.build()

/** A compound call observes each outcome separately and retains the first actual send's owner. */
internal fun CallObservation.followUp(): CallObservation = CallObservation(
    credentials ?: throw IOException("The previous response has no request identity"),
)
