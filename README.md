# Mensajes Positivos Diarios (Daily Positive Messages)

An Android application built with Kotlin and Jetpack Compose that delivers inspiring positive messages to brighten your day.

## App Features

- **Daily Messages**: Get a new positive message every time you open the app
- **Random Messages**: Generate random positive messages from different categories
- **Favorites**: Save your favorite messages for later viewing
- **Categories**: Messages organized into 6 categories:
  - Motivación (Motivation)
  - Gratitud (Gratitude)
  - Éxito (Success)
  - Felicidad (Happiness)
  - Paz Interior (Inner Peace)
  - Amor (Love)
- **Share**: Share positive messages with friends and family
- **Beautiful UI**: Modern Material Design 3 interface with Jetpack Compose

## Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Minimum SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 14 (API 34)
- **Dependencies**:
  - Jetpack Compose
  - Room Database
  - Navigation Component
  - Coroutines
  - Material Design 3

## Project Structure

```
app/
├── src/main/
│   ├── java/com/mensajespositivos/app/
│   │   ├── data/
│   │   │   ├── Message.kt              # Message entity
│   │   │   ├── MessageDao.kt           # Database access object
│   │   │   ├── MessageRepository.kt    # Repository layer
│   │   │   └── AppDatabase.kt          # Room database
│   │   ├── ui/
│   │   │   ├── theme/                  # App theme files
│   │   │   ├── screens/                # Composable screens
│   │   │   ├── navigation/             # Navigation setup
│   │   │   └── MessageViewModel.kt     # ViewModel
│   │   └── MainActivity.kt             # Main activity
│   ├── res/
│   │   ├── values/                     # Resources (strings, colors)
│   │   └── xml/                        # XML configurations
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## Setup Instructions

### Prerequisites

1. **Install Android Studio**:
   - Download from [Android Studio Official Website](https://developer.android.com/studio)
   - Install Android Studio (version 2022.3.1 or later recommended)

2. **Install JDK**:
   - Android Studio typically includes OpenJDK
   - If needed, download JDK 17 or later

3. **Android SDK**:
   - Open Android Studio
   - Go to Tools > SDK Manager
   - Install Android SDK Platform 34 (Android 14)
   - Install Android SDK Platform 24 (Android 7.0) or later

### Opening the Project

1. **Clone or Download the Repository**:
   ```bash
   git clone <repository-url>
   cd git_practice
   ```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Click "Open" on the welcome screen
   - Navigate to the project directory
   - Select the root folder (containing `build.gradle.kts`)
   - Click "OK"

3. **Gradle Sync**:
   - Android Studio will automatically sync Gradle
   - Wait for the sync to complete (may take a few minutes on first run)
   - If prompted, accept any SDK licenses

4. **Resolve Any Issues**:
   - If you see errors, check the "Build" panel at the bottom
   - Common fixes:
     - Update Gradle: File > Project Structure > Project
     - Install missing SDK components: Tools > SDK Manager

## Building the App

### Option 1: Using Android Studio (Recommended)

1. **Build the Project**:
   - Go to Build > Make Project (Ctrl+F9 / Cmd+F9)
   - Wait for the build to complete

2. **Run on Emulator**:
   - Click the device dropdown in the toolbar
   - Select "Device Manager"
   - Create a new Virtual Device if needed:
     - Click "Create Device"
     - Select a phone (e.g., Pixel 5)
     - Select a system image (API 24 or higher)
     - Click "Finish"
   - Click the green "Run" button (Shift+F10 / Ctrl+R)
   - The app will launch on the emulator

3. **Run on Physical Device**:
   - Enable Developer Options on your Android device:
     - Go to Settings > About Phone
     - Tap "Build Number" 7 times
   - Enable USB Debugging:
     - Go to Settings > Developer Options
     - Enable "USB Debugging"
   - Connect your device via USB
   - Select your device in Android Studio
   - Click the green "Run" button

### Option 2: Using Command Line

1. **Build APK**:
   ```bash
   # On Linux/Mac
   ./gradlew assembleDebug

   # On Windows
   gradlew.bat assembleDebug
   ```

2. **Find the APK**:
   - Location: `app/build/outputs/apk/debug/app-debug.apk`

3. **Install on Device**:
   ```bash
   # Using ADB
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## Launching the App

### First Time Launch

1. **Grant Permissions** (if requested):
   - The app doesn't require special permissions for basic functionality

2. **Initial Setup**:
   - The app will automatically populate the database with 20 positive messages
   - You'll see your first positive message on the home screen

### Using the App

1. **Home Screen**:
   - View your daily positive message
   - Tap "Nuevo Mensaje" to get a new random message
   - Tap the heart icon to add to favorites
   - Tap the share icon to share the message

2. **Favorites Screen**:
   - View all your saved favorite messages
   - Remove messages from favorites
   - Share individual messages

3. **Categories Screen**:
   - Browse messages by category
   - Currently shows available categories

## Development Guide

### Adding More Messages

Edit `AppDatabase.kt` and add messages to the `getInitialMessages()` function:

```kotlin
Message(
    text = "Your positive message here",
    category = "Motivación", // or any other category
    author = "Author Name" // optional
)
```

### Customizing Colors

Edit `app/src/main/res/values/colors.xml` to change the app's color scheme.

### Modifying UI

All UI screens are in `app/src/main/java/com/mensajespositivos/app/ui/screens/`

## Troubleshooting

### Build Errors

- **Gradle sync failed**: Check your internet connection and try again
- **SDK not found**: Install the required SDK version through SDK Manager
- **Out of memory**: Increase Gradle memory in `gradle.properties`

### Runtime Errors

- **App crashes on launch**: Check Logcat in Android Studio for error details
- **Database errors**: Clear app data or reinstall

## Future Enhancements

Potential features to add:
- Daily notifications with positive messages
- More message categories
- Custom user-created messages
- Dark mode theme
- Widget support
- Cloud sync for favorites
- Multiple languages support

## License

This project is open source and available for educational purposes.

## Contact

For questions or suggestions, please open an issue in the repository.

---

**Built with ❤️ using Kotlin and Jetpack Compose**
