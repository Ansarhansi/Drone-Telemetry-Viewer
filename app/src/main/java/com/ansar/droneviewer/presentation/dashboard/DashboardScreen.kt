package com.ansar.droneviewer.presentation.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel()
) {

    val telemetry by viewModel.telemetry.collectAsState()
    val logs by viewModel.logs.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "🚁 Drone Telemetry Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = telemetry.connectionStatus,
                    color =
                        when (telemetry.connectionStatus) {
                            "Connected" -> Color.Green
                            "Reconnecting..." -> Color(0xFFFF9800)
                            else -> Color.Red
                        }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Flight Mode: ${telemetry.flightMode}")
                Text("Armed: ${telemetry.armed}")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            TelemetryCard(
                title = "📍 Latitude",
                value = telemetry.latitude.toString(),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            TelemetryCard(
                title = "📍 Longitude",
                value = telemetry.longitude.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            TelemetryCard(
                title = "🛫 Altitude",
                value = telemetry.altitude.toString(),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            TelemetryCard(
                title = "🔋 Battery",
                value = "${telemetry.battery}%",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            Button(
                onClick = { viewModel.armDrone() },
                modifier = Modifier.weight(1f)
            ) {
                Text("ARM")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { viewModel.disarmDrone() },
                modifier = Modifier.weight(1f)
            ) {
                Text("DISARM")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.takeoff() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("TAKEOFF")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.rtl() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("RETURN TO LAUNCH")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Telemetry Log",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        logs.takeLast(5).forEach {

            Text(
                text =
                    "${it.time} | " +
                            "Lat:${it.latitude} | " +
                            "Lng:${it.longitude} | " +
                            "Bat:${it.battery}%"
            )
        }
    }
}

@Composable
fun TelemetryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}