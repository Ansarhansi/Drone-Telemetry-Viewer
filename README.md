# 🚁 Drone Telemetry Viewer

## Overview

Drone Telemetry Viewer is an Android application built using Kotlin and Jetpack Compose following the MVVM architecture pattern.

The application provides a telemetry dashboard that displays drone information such as location, altitude, battery level, flight mode, armed status, and connection status. It also includes drone action controls and telemetry logging.

---

## Features

### Connection Screen

* Enter Host IP Address
* Enter Port Number
* Input Validation
* Connection Status Display

### Live Telemetry Dashboard

* Latitude
* Longitude
* Altitude
* Battery Percentage
* Flight Mode
* Armed / Disarmed Status
* Connection Status

### Drone Actions

* ARM
* DISARM
* TAKEOFF
* Return To Launch (RTL)

### Connection Handling

* Connected Status
* Reconnecting Status Simulation
* Disconnected Status Handling

### Telemetry Logging

* Action History
* Timestamped Logs

### UI Features

* Jetpack Compose UI
* Material 3 Design
* Telemetry Cards
* Responsive Layout

---

## Architecture

The application follows MVVM (Model-View-ViewModel) architecture.

### Layers

#### Model

* TelemetryData
* TelemetryLog

#### View

* ConnectionScreen
* DashboardScreen

#### ViewModel

* ConnectionViewModel
* DashboardViewModel

#### Repository

* TelemetryRepository

---

## Technologies Used

* Kotlin
* Android Studio
* Jetpack Compose
* MVVM Architecture
* Kotlin Coroutines
* StateFlow
* Material 3

---

## Project Structure

```text
com.ansar.droneviewer

├── data
│   ├── model
│   │   ├── TelemetryData.kt
│   │   └── TelemetryLog.kt
│   └── repository
│       └── TelemetryRepository.kt
│
├── presentation
│   ├── connection
│   │   ├── ConnectionScreen.kt
│   │   └── ConnectionViewModel.kt
│   │
│   └── dashboard
│       ├── DashboardScreen.kt
│       └── DashboardViewModel.kt
│
└── MainActivity.kt
```

---

## Setup Instructions

1. Clone the repository

```bash
git clone https://github.com/Ansarhansi/Drone-Telemetry-Viewer.git
```

2. Open the project in Android Studio

3. Sync Gradle

4. Run on Emulator or Physical Device

---

## APK

Generate APK using:

```text
Build → Build APK(s)
```

Output Location:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## Assumptions

* Current implementation uses simulated telemetry data.
* The architecture is designed to support future MAVLink integration.
* Action buttons currently simulate drone operations.

---

## Future Improvements

* MAVLink UDP Integration
* MAVLink TCP Integration
* Google Maps Integration
* Live Drone Tracking
* Dependency Injection (Hilt)
* Local Database Logging
* Unit Testing
* Dark Mode Enhancements

---

## Author

Mohammed Ansar Hansi

GitHub:
https://github.com/Ansarhansi

LinkedIn:
https://www.linkedin.com/in/ansarhansi
