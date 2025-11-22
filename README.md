# TrueCoach Companion

An Android companion application for TrueCoach.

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
- MVVM architecture pattern
- ViewBinding for view interactions
- Material Design 3 components

## Version History

### 1.0 (Build 1) - Initial Release
- Initial project setup
- Basic application structure

## License

[Add your license information here]

## Contact

[Add your contact information here]
