# Screenshots Directory

This directory contains screenshots for Google Play Store listing.

## Directory Structure

- `raw/` - Raw screenshots captured from devices/emulators
- `phone/` - Processed screenshots for phone devices
- `tablet-7/` - Processed screenshots for 7-inch tablets
- `tablet-10/` - Processed screenshots for 10-inch tablets

## Google Play Screenshot Requirements

### Format Requirements
- **Format:** JPEG or 24-bit PNG (no alpha channel)
- **Min dimension:** 320px
- **Max dimension:** 3840px
- **Aspect ratio:** Between 16:9 and 9:16

### Quantity Requirements
- **Minimum:** 2 screenshots per device type
- **Maximum:** 8 screenshots per device type

### Device Types
Google Play supports screenshots for:
1. **Phone** (Required)
2. **7-inch Tablet** (Optional)
3. **10-inch Tablet** (Optional)
4. **Wear OS** (Optional)
5. **Android TV** (Optional)
6. **Chromebook** (Optional)

## Taking Screenshots

### Automated Method (Recommended)
Run the batch file from the project root:
```bash
take-screenshots.bat
```

This will:
1. Connect to your Android device/emulator via ADB
2. Let you interactively capture screenshots
3. Save them to `screenshots/raw/`

### Manual Method
1. Open the app on your device/emulator
2. Press **Power + Volume Down** (most devices)
3. Or use Android Studio's screenshot tool
4. Transfer screenshots to this directory

## Processing Screenshots

Run the processing batch file:
```bash
process-screenshots.bat
```

This will:
1. Organize screenshots by device type
2. Validate format requirements
3. Prepare files for Google Play upload

## Best Practices

### Content Guidelines
1. **Show key features** - Highlight what makes your app unique
2. **Use real data** - Avoid lorem ipsum or placeholder content
3. **Localize if needed** - Create separate screenshots for different languages
4. **Keep it clean** - Remove personal information or test data
5. **Show app in use** - Demonstrate actual functionality

### Screenshot Order
Order your screenshots by importance:
1. Main/home screen
2. Key feature #1
3. Key feature #2
4. Additional features
5. Settings/profile (if relevant)

### Image Quality
- Use high-resolution source images
- Ensure text is readable
- Maintain consistent styling
- Avoid UI elements that are too small

## Naming Convention

Use descriptive names for easy management:
```
01_main_screen.png
02_workout_list.png
03_exercise_detail.png
04_progress_tracking.png
05_settings.png
```

## Uploading to Google Play

1. Log in to [Google Play Console](https://play.google.com/console)
2. Select your app
3. Go to **Store presence > Main store listing**
4. Scroll to **Phone screenshots** section
5. Upload 2-8 screenshots
6. Drag to reorder if needed
7. Repeat for tablet screenshots if applicable
8. Save changes

## Tools

### Recommended Tools
- **ADB (Android Debug Bridge)** - Required for automated screenshot capture
- **ImageMagick** - Optional, for advanced image processing
- **Android Studio** - Built-in screenshot tool

### Installing ADB
Download Android SDK Platform Tools:
https://developer.android.com/studio/releases/platform-tools

Add to your PATH environment variable.

### Installing ImageMagick
Download from: https://imagemagick.org/script/download.php

Useful commands:
```bash
# Convert to 24-bit PNG (remove alpha)
magick input.png -define png:color-type=2 output.png

# Resize maintaining aspect ratio
magick input.png -resize 1080x1920 output.png

# Batch convert all PNGs
for %f in (*.png) do magick "%f" -alpha off "processed_%f"
```

## Troubleshooting

### ADB Not Found
- Ensure Android SDK Platform Tools are installed
- Add to PATH environment variable
- Restart terminal/command prompt

### Device Not Detected
- Enable USB Debugging on device
- Accept USB debugging prompt on device
- Try different USB cable/port
- Run `adb devices` to verify connection

### Screenshot Quality Issues
- Use higher resolution device/emulator
- Ensure device has latest app version
- Check that app renders correctly at different densities
- Use actual content instead of placeholders

## Localization

If supporting multiple languages:

1. Create subdirectories for each locale:
   ```
   phone/en-US/
   phone/es-ES/
   phone/fr-FR/
   ```

2. Take screenshots with app in each language

3. Upload locale-specific screenshots in Play Console

## Automation Ideas

Future improvements:
- Automated UI testing with screenshot capture
- Espresso tests that generate screenshots
- Fastlane integration for continuous screenshot updates
- Device frame overlays for marketing materials
