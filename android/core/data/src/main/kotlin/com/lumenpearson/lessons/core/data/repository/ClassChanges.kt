package com.lumenpearson.lessons.core.data.repository

/** Collect only while the class home is started; cancellation closes its subscription. */
fun interface ClassChanges {
    suspend fun collect()

    companion object {
        val None = ClassChanges { }
    }
}
