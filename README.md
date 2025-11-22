# TrueCoach Companion

An Android companion application to help you log workouts faster in TrueCoach.

## Features

### Workout Logging
- **Quick Entry**: Log your workouts with exercise name, sets, reps, and weight
- **Copy from Last Week**: Instantly copy last week's workout data as a starting point
- **Clipboard Support**: Copy formatted workout data to paste into TrueCoach app or website
- **Workout History**: View all your logged workouts in chronological order

### How It Works
1. Add a new workout and select the date
2. Click "Copy from Last Week" to automatically fill in last week's data
3. Adjust weights, reps, or sets as needed
4. Save the workout
5. From the main screen, tap "Copy" to copy the formatted workout to clipboard
6. Paste into TrueCoach app or website

## Project Information

- **Package Name:** com.truecoachcompanion
- **Version:** 1.0 (Build 1)
- **Target SDK:** 35 (Android 15)
- **Min SDK:** 24 (Android 7.0)

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK with API 35
- Gradle 8.7.3 or later

## Building the Project

### Debug Build
```bash
gradlew assembleDebug
```

### Release Build
```bash
gradlew assembleRelease
```

## Running Tests

### Unit Tests
```bash
gradlew test
```

### Instrumented Tests
```bash
gradlew connectedAndroidTest
```

## Creating Screenshots for Google Play

Run the provided batch files to automate screenshot creation:

```bash
# Take screenshots from connected device/emulator
take-screenshots.bat

# Process screenshots for Google Play requirements
process-screenshots.bat
```

Screenshots will be saved to `screenshots/` directory.

## Google Play Store

### Short Description
See `PLAY_STORE.md` for the latest short and long descriptions.

### Privacy Policy
See `PRIVACY_POLICY.md` for the current privacy policy.

## Development

### Code Style
This project uses Kotlin and follows Android's official Kotlin style guide.

### Architecture
The application follows modern Android development practices:
- MVVM architecture pattern with Repository
- Room database for local data persistence
- Kotlin Coroutines for asynchronous operations
- ViewBinding for view interactions
- Material Design 3 components
- RecyclerView with ListAdapter for efficient list display

### Database Schema
- **Workout**: Stores workout metadata (date, name)
- **WorkoutExercise**: Stores individual exercise data (name, sets, reps, weight)

## Version History

### 1.0 (Build 1) - Initial Release
- Initial project setup
- Basic application structure
- Workout logging with sets, reps, and weight
- Copy from last week feature
- Clipboard export functionality
- Local database storage with Room

## License

[Add your license information here]

## Contact

[Add your contact information here]
