# Sahyadri Siri 🌊
## River Health Monitoring System

An Android app for monitoring and reporting river water quality across the Sahyadri (Western Ghats) region.

---

## Setup Instructions for Android Studio

### Step 1 — Open Project
1. Launch Android Studio
2. Select **"Open"** and navigate to this folder (`SahyadriSiri/`)
3. Click **OK** to open the project

### Step 2 — Add Gradle Wrapper JAR (Required)
The `gradle-wrapper.jar` must be added before building. Android Studio will prompt you automatically.

**Option A — Android Studio Auto-Fix (Recommended)**
- When Android Studio opens the project, it will detect the missing wrapper JAR
- Click **"Add Gradle Wrapper"** in the notification bar
- Then click **"Sync Now"**

**Option B — Manual Download**
Run in Terminal (from the project root):
```bash
./gradlew wrapper --gradle-version 7.6
```
Or download the jar from:
https://services.gradle.org/distributions/gradle-7.6-bin.zip

### Step 3 — Sync and Build
1. Click **"Sync Project with Gradle Files"** (elephant icon in toolbar)
2. Wait for indexing to complete
3. Click **Run ▶** to build and deploy to emulator/device

---

## Project Specifications

| Property | Value |
|----------|-------|
| Package Name | `com.example.sahyadrisiri` |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |
| Compile SDK | 34 |
| Kotlin | 1.8.22 |
| AGP | 7.4.2 |
| Gradle Wrapper | 7.6 |

---

## Features

### 🏠 Main Dashboard
Four navigation buttons leading to all screens.

### 📋 Stream Report
- Water Clarity slider (1–5)
- Flow Rate: High / Low
- Smell: Normal / Bad
- Visible Pollution: Yes / No
- **Water Health Score** calculation (0–100) with category:
  - ✨ Excellent (80–100)
  - ✅ Good (60–79)
  - ⚠️ Poor (30–59)
  - 🚨 Critical (0–29)

### 🗺️ Health Map
Sample polluted river locations across Maharashtra with severity indicators.

### 🔔 Alert Feed
Live-style environmental alerts and community updates.

### 📚 Educational Wiki
Comprehensive water pollution educational content including causes, health impacts, key parameters, and what citizens can do.

---

## Tech Stack
- **Language:** Kotlin
- **UI:** XML Layouts + Material Components
- **Architecture:** Multiple Activities
- **Theme:** Blue-themed Material Design (dark)

---

*Protecting the Rivers of the Sahyadri*
