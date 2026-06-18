package com.ansar.droneviewer.data.repository

import com.ansar.droneviewer.data.model.TelemetryData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TelemetryRepository {

    private var battery = 100

    fun telemetryStream(): Flow<TelemetryData> = flow {

        while (true) {

            emit(
                TelemetryData(
                    latitude = 12.9716 + Math.random(),
                    longitude = 77.5946 + Math.random(),
                    altitude = 120.0,
                    battery = battery,
                    flightMode = "GUIDED",
                    armed = false,
                    connected = true,
                    connectionStatus = "Connected"
                )
            )

            if (battery > 0) {
                battery--
            }

            delay(1000)
        }
    }
}