package com.ansar.droneviewer.data.model

data class TelemetryLog(
    val time: String,
    val latitude: Double,
    val longitude: Double,
    val battery: Int
)