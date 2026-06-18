package com.ansar.droneviewer.data.model

data class TelemetryData(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val altitude: Double = 0.0,
    val battery: Int = 100,
    val flightMode: String = "STABILIZE",
    val armed: Boolean = false,
    val connected: Boolean = false,
    val connectionStatus: String = "Disconnected"
)