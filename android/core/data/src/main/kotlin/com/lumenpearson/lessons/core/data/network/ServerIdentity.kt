package com.lumenpearson.lessons.core.data.network

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

/**
 * The part of a configured address that selects one server instance.
 *
 * Queries, fragments and user-info never reach the rewritten request, while
 * the reverse-proxy path does. Normalising through OkHttp also makes spelling
 * changes such as a default port or trailing slash compare as the same server.
 */
internal fun serverIdentity(address: String): String? {
    val parsed = address.trim().toHttpUrlOrNull() ?: return null
    val prefix = parsed.encodedPath.trimEnd('/').ifEmpty { "/" }
    return parsed.newBuilder()
        .username("")
        .password("")
        .encodedPath(prefix)
        .encodedQuery(null)
        .fragment(null)
        .build()
        .toString()
}
