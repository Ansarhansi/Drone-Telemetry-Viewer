package com.ansar.droneviewer.presentation.connection

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ansar.droneviewer.presentation.dashboard.DashboardScreen

@Composable
fun ConnectionScreen() {

    var host by remember { mutableStateOf("") }
    var port by remember { mutableStateOf("") }
    var connected by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    if (connected) {
        DashboardScreen()
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "🚁 Drone Telemetry Viewer",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = host,
                    onValueChange = { host = it },
                    label = { Text("Host IP Address") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = port,
                    onValueChange = { port = it },
                    label = { Text("Port") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        if (host.isBlank()) {
                            errorMessage = "IP Address is required"
                            return@Button
                        }

                        if (port.isBlank()) {
                            errorMessage = "Port is required"
                            return@Button
                        }

                        if (port.toIntOrNull() == null) {
                            errorMessage = "Invalid Port Number"
                            return@Button
                        }

                        errorMessage = ""
                        connected = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Connect")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "🔴 Disconnected",
                    color = Color.Red
                )

                if (errorMessage.isNotEmpty()) {

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}