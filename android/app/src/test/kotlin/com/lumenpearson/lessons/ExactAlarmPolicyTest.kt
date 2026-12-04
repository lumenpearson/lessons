package com.lumenpearson.lessons

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Holds the release invariant that no source set can acquire or exercise exact-alarm authority. */
class ExactAlarmPolicyTest {

    private val android = File("..").canonicalFile

    @Test
    fun `shipping manifests request no exact alarm permission`() {
        val manifests = shippingFiles().filter { it.name == "AndroidManifest.xml" }.toList()
        assertTrue("no shipping manifests found under ${android.path}", manifests.isNotEmpty())

        for (manifest in manifests) {
            val source = manifest.readText()
            for (permission in ExactAlarmPermissions) {
                assertFalse(
                    "${manifest.relativeTo(android)} requests $permission",
                    source.contains("android.permission.$permission"),
                )
            }
        }
    }

    @Test
    fun `shipping code neither schedules nor requests exact alarms`() {
        val sources = shippingFiles().filter { it.extension in setOf("java", "kt") }.toList()
        assertTrue("no shipping sources found under ${android.path}", sources.isNotEmpty())

        for (sourceFile in sources) {
            val source = sourceFile.readText()
            for (api in ExactAlarmApis) {
                assertFalse(
                    "${sourceFile.relativeTo(android)} uses $api",
                    source.contains(api),
                )
            }
        }
    }

    @Test
    fun `both alarm chains retain one inexact wakeup`() {
        for (path in AlarmSchedulers) {
            val scheduler = File(android, path)
            assertTrue("missing scheduler ${scheduler.path}", scheduler.isFile)
            assertEquals(
                "$path must keep one inexact alarm call",
                1,
                scheduler.readText().split("alarmManager.setAndAllowWhileIdle(").size - 1,
            )
        }
    }

    private fun shippingFiles(): Sequence<File> = android.walkTopDown()
        .onEnter { directory -> directory == android || directory.name !in IgnoredDirectories }
        .filter { it.isFile && "${File.separator}src${File.separator}" in it.path }

    private companion object {
        val IgnoredDirectories = setOf(".gradle", ".idea", "build", "test", "androidTest")
        val ExactAlarmPermissions = listOf("SCHEDULE_EXACT_ALARM", "USE_EXACT_ALARM")
        val ExactAlarmApis = listOf(
            "setExact(",
            "setExactAndAllowWhileIdle(",
            "setAlarmClock(",
            "canScheduleExactAlarms(",
            "ACTION_REQUEST_SCHEDULE_EXACT_ALARM",
            "android.settings.REQUEST_SCHEDULE_EXACT_ALARM",
        )
        val AlarmSchedulers = listOf(
            "core/data/src/main/kotlin/com/lumenpearson/lessons/core/data/notifications/SchoolAlerts.kt",
            "widget/src/main/kotlin/com/lumenpearson/lessons/widget/tick/WidgetTickScheduler.kt",
        )
    }
}
