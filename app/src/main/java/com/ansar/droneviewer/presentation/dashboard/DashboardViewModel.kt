package com.ansar.droneviewer.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ansar.droneviewer.data.model.TelemetryData
import com.ansar.droneviewer.data.model.TelemetryLog
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DashboardViewModel : ViewModel() {

    private val _telemetry =
        MutableStateFlow(
            TelemetryData(
                latitude = 12.9716,
                longitude = 77.5946,
                altitude = 120.0,
                battery = 95,
                flightMode = "GUIDED",
                armed = false,
                connected = true,
                connectionStatus = "Connected"
            )
        )

    val telemetry: StateFlow<TelemetryData> = _telemetry

    private val _logs =
        MutableStateFlow<List<TelemetryLog>>(emptyList())

    val logs: StateFlow<List<TelemetryLog>> = _logs

    init {

        viewModelScope.launch {

            while (true) {

                delay(15000)

                _telemetry.value =
                    _telemetry.value.copy(
                        connected = false,
                        connectionStatus = "Reconnecting..."
                    )

                delay(3000)

                _telemetry.value =
                    _telemetry.value.copy(
                        connected = true,
                        connectionStatus = "Connected"
                    )
            }
        }
    }

    private fun addLog() {

        val formatter =
            SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
            )

        val log =
            TelemetryLog(
                time = formatter.format(Date()),
                latitude = _telemetry.value.latitude,
                longitude = _telemetry.value.longitude,
                battery = _telemetry.value.battery
            )

        _logs.value = _logs.value + log
    }

    fun armDrone() {

        _telemetry.value =
            _telemetry.value.copy(
                armed = true
            )

        addLog()
    }

    fun disarmDrone() {

        _telemetry.value =
            _telemetry.value.copy(
                armed = false
            )

        addLog()
    }

    fun takeoff() {

        _telemetry.value =
            _telemetry.value.copy(
                altitude =
                    _telemetry.value.altitude + 20
            )

        addLog()
    }

    fun rtl() {

        _telemetry.value =
            _telemetry.value.copy(
                flightMode = "RTL"
            )

        addLog()
    }
}