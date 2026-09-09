[日本語のREADMEはこちら (Japanese README)](README.JP.md)

# Lunch Memo 🍱

Lunch Memo is a simple and stylish Android application for managing and recording your daily lunch plans.
Built with modern Material 3 design, it brings fun and ease to your lunch time with smooth usability.

## Key Features 🌟

- **Smart Recording**: Swipe through calendar-style cards to quickly jot down your lunch plans.
- **Lunch Notification**: Receive a daily notification at 12:00 PM with today's lunch memo so you never forget what you reserved or planned to eat.
- **Modern Design**:
  - Full Material 3 support.
  - Smooth card animations and gradient backgrounds.
  - Fully compatible with Android 13+ notification permissions.
- **Clean Data Management**: Past memos are automatically cleaned up to keep the app lightweight.

## Tech Stack 🛠️

- **Language**: Kotlin
- **UI**: Jetpack Compose (Material 3)
- **Database**: Room (SQLite)
- **Background Tasks**: WorkManager
- **Asynchronous**: Coroutines & Flow
- **Architecture**: MVVM
- **Dependency Management**: Gradle Version Catalog (libs.versions.toml)
- **Annotation Processing**: KSP (Kotlin Symbol Processing)

## Setup 🚀

1. Open the project in Android Studio (Ladybug or later recommended).
2. Sync the project with Gradle.
3. Run on an Android device or emulator.

## Changelog 📅

### [Lunch Memo 2.0] - 2026.07.01
- **Selection Input Introduced**: Added a feature to select pre-registered items by tapping, in addition to free text entry.
- **3-Component Structure**: Divided memos into 3 customizable elements: "Selection", "Numeric", and "Text".
- **Enhanced Settings Screen**: Implemented input mode switching and option editing for each component.
- **Internal Improvements**: Introduced database migration (v4) and serialization (Gson) for settings persistence.

## License 📝

This project is licensed under the MIT License.
