package com.ansar.droneviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ansar.droneviewer.presentation.dashboard.DashboardScreen
import com.ansar.droneviewer.ui.theme.DroneTelemetryViewerTheme
import com.ansar.droneviewer.presentation.connection.ConnectionScreen
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DroneTelemetryViewerTheme {
                ConnectionScreen()
            }
        }
    }
}