@echo off
REM Batch file to capture screenshots from Android device/emulator
REM Requires ADB (Android Debug Bridge) to be installed and in PATH

echo ============================================
echo Android Screenshot Capture Tool
echo ============================================
echo.

REM Check if ADB is available
where adb >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: ADB not found in PATH
    echo Please install Android SDK Platform Tools
    echo Download from: https://developer.android.com/studio/releases/platform-tools
    pause
    exit /b 1
)

REM Create screenshots directory if it doesn't exist
if not exist "screenshots" mkdir screenshots
if not exist "screenshots\raw" mkdir screenshots\raw

echo Checking for connected devices...
adb devices
echo.

REM Get device serial number
for /f "skip=1 tokens=1" %%i in ('adb devices ^| findstr /v "List"') do (
    set DEVICE=%%i
    goto :device_found
)

echo ERROR: No devices found
echo Please connect an Android device or start an emulator
pause
exit /b 1

:device_found
echo Using device: %DEVICE%
echo.

REM Get timestamp for this screenshot session
set TIMESTAMP=%date:~-4%%date:~-7,2%%date:~-10,2%_%time:~0,2%%time:~3,2%%time:~6,2%
set TIMESTAMP=%TIMESTAMP: =0%

echo Starting screenshot capture...
echo.
echo Instructions:
echo 1. Navigate to each screen you want to capture in the app
echo 2. Press ENTER to take a screenshot
echo 3. Type 'done' when finished
echo.

set /a COUNTER=1

:screenshot_loop
set /p INPUT="Press ENTER to capture screenshot %COUNTER% (or type 'done' to finish): "

if /i "%INPUT%"=="done" goto :finished

echo Capturing screenshot %COUNTER%...

REM Capture screenshot on device
adb -s %DEVICE% shell screencap -p /sdcard/screenshot_temp.png

REM Pull screenshot to PC
adb -s %DEVICE% pull /sdcard/screenshot_temp.png "screenshots\raw\screenshot_%TIMESTAMP%_%COUNTER%.png"

REM Delete screenshot from device
adb -s %DEVICE% shell rm /sdcard/screenshot_temp.png

if exist "screenshots\raw\screenshot_%TIMESTAMP%_%COUNTER%.png" (
    echo Successfully saved: screenshot_%TIMESTAMP%_%COUNTER%.png
) else (
    echo ERROR: Failed to capture screenshot
)

echo.
set /a COUNTER+=1
goto :screenshot_loop

:finished
set /a TOTAL=%COUNTER%-1
echo.
echo ============================================
echo Screenshot capture complete!
echo Total screenshots captured: %TOTAL%
echo Screenshots saved to: screenshots\raw\
echo.
echo Next steps:
echo 1. Review the screenshots in screenshots\raw\
echo 2. Run process-screenshots.bat to prepare them for Google Play
echo ============================================
echo.
pause
