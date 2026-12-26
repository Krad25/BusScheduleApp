# Bus Schedule App

An Android learning project for displaying bus schedule information from a local database using reactive UI state.

## Implemented features

- Retrieve and display schedule rows from a database.
- Expose a stop-specific schedule query through the ViewModel.
- Observe schedule data using LiveData.
- Present an empty-state message when no records are loaded.

## Technical approach

- **Kotlin and Jetpack Compose:** declarative Android UI.
- **Room (SQLite):** schedule data and DAO queries.
- **AndroidViewModel and LiveData:** separation of UI and data access.
- **KSP:** Room code generation.

The schedule-click callback is present, but destination navigation is not connected in the current activity. This is a local-data exercise, not a live transit tracking system.

## Run locally

1. Clone the repository and open it in Android Studio.
2. Install Android SDK 36 and sync Gradle.
3. Select a device or emulator (API 24+).
4. Run the app module.

A fresh build and runtime test were not performed for this documentation update.

## Portfolio focus

Database-backed application design, reactive data flows, Kotlin, Android lifecycle and separation of concerns.
