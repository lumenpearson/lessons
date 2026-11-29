package com.lumenpearson.lessons.standalone

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.lumenpearson.lessons.R
import com.lumenpearson.lessons.core.designsystem.text.Text
import com.lumenpearson.lessons.core.designsystem.text.correctedString
import com.lumenpearson.lessons.core.designsystem.theme.ScreenPadding
import com.lumenpearson.lessons.core.model.AlertPreferences
import com.lumenpearson.lessons.ui.settings.notificationRows
import com.lumenpearson.lessons.ui.settings.permissionRows

@Composable
internal fun StandaloneNotifications(
    alerts: AlertPreferences,
    onAlertsChange: ((AlertPreferences) -> AlertPreferences) -> Unit,
    onClose: () -> Unit,
) {
    var permissions by rememberSaveable { mutableStateOf(false) }
    val back = { if (permissions) permissions = false else onClose() }
    BackHandler(onBack = back)
    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            TextButton(onClick = back) { Text(correctedString(R.string.action_back)) }
            Text(
                correctedString(if (permissions) R.string.permissions_title else R.string.settings_alerts),
                modifier = Modifier.padding(ScreenPadding),
                style = MaterialTheme.typography.headlineMedium,
            )
            LazyColumn(Modifier.weight(1f)) {
                if (permissions) {
                    permissionRows()
                } else {
                    notificationRows(
                        alerts = alerts,
                        onAlertsChange = onAlertsChange,
                        homeworkDescription = R.string.standalone_homework_alert_description,
                        onOpenPermissions = { permissions = true },
                    )
                }
            }
        }
    }
}
