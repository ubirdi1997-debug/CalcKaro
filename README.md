# CalcKaro

A simple minimal calculator app for Android with Material Design UI.

## App Details
- **App Name**: CalcKaro
- **Package Name**: com.calckaro.usafe
- **Minimum Android Version**: Android 5.0 (API 21)
- **Target Android Version**: Android 13 (API 33)

## Features
- Clean, minimal Material Design interface
- Basic calculator operations: addition, subtraction, multiplication, division
- Material Design buttons with Material Components
- Dark theme with orange accent colors
- Responsive layout using ConstraintLayout

## Project Structure
```
CalcKaro/
├── app/
│   ├── build.gradle                    # App-level build configuration
│   ├── proguard-rules.pro             # ProGuard rules
│   └── src/main/
│       ├── AndroidManifest.xml         # App manifest
│       ├── java/com/calckaro/usafe/
│       │   └── MainActivity.java       # Main calculator activity
│       └── res/
│           ├── drawable/               # Drawable resources
│           ├── layout/
│           │   └── activity_main.xml   # Main calculator layout
│           ├── mipmap-*/               # App icons
│           └── values/
│               ├── colors.xml          # Color definitions
│               ├── strings.xml         # String resources
│               └── themes.xml          # Material themes
├── build.gradle                        # Project-level build file
├── settings.gradle                     # Gradle settings
└── gradle.properties                   # Gradle properties

```

## Building the App
To build this app, you need:
1. Android Studio Arctic Fox or later
2. Android SDK API 33
3. Java 8 or later

Build commands:
```bash
./gradlew assembleDebug    # Build debug APK
./gradlew assembleRelease  # Build release APK
```

## UI Design
The calculator features a minimal Material Design interface with:
- Large display area at the top showing current input/result
- Grid layout of calculator buttons
- Material Design elevated buttons with rounded corners
- Color-coded operator buttons (orange) vs number buttons (dark gray)
- Dark theme for reduced eye strain

