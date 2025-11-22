@echo off
REM Batch file to process screenshots for Google Play Store
REM This script organizes and validates screenshots

echo ============================================
echo Google Play Screenshot Processor
echo ============================================
echo.

REM Check if screenshots directory exists
if not exist "screenshots\raw" (
    echo ERROR: screenshots\raw directory not found
    echo Please run take-screenshots.bat first
    pause
    exit /b 1
)

REM Create output directories
if not exist "screenshots\phone" mkdir screenshots\phone
if not exist "screenshots\tablet-7" mkdir screenshots\tablet-7
if not exist "screenshots\tablet-10" mkdir screenshots\tablet-10

echo Processing screenshots...
echo.

REM Count raw screenshots
set /a COUNT=0
for %%f in (screenshots\raw\*.png) do set /a COUNT+=1

if %COUNT%==0 (
    echo ERROR: No PNG screenshots found in screenshots\raw\
    pause
    exit /b 1
)

echo Found %COUNT% screenshots to process
echo.

REM Google Play Screenshot Requirements:
REM - JPEG or 24-bit PNG (no alpha)
REM - Min dimension: 320px
REM - Max dimension: 3840px
REM - Min 2 screenshots, max 8 per type

echo Select device type for these screenshots:
echo 1. Phone
echo 2. 7-inch Tablet
echo 3. 10-inch Tablet
echo.
set /p DEVICE_TYPE="Enter choice (1-3): "

if "%DEVICE_TYPE%"=="1" set OUTPUT_DIR=screenshots\phone
if "%DEVICE_TYPE%"=="2" set OUTPUT_DIR=screenshots\tablet-7
if "%DEVICE_TYPE%"=="3" set OUTPUT_DIR=screenshots\tablet-10

if not defined OUTPUT_DIR (
    echo Invalid choice
    pause
    exit /b 1
)

echo.
echo Copying screenshots to %OUTPUT_DIR%...

set /a COPIED=0
for %%f in (screenshots\raw\*.png) do (
    copy "%%f" "%OUTPUT_DIR%\" >nul
    set /a COPIED+=1
    echo Copied: %%~nxf
)

echo.
echo ============================================
echo Processing complete!
echo.
echo Screenshots copied: %COPIED%
echo Output directory: %OUTPUT_DIR%\
echo.
echo Google Play Requirements:
echo - Minimum 2 screenshots required
echo - Maximum 8 screenshots per device type
echo - Format: JPEG or 24-bit PNG
echo - Min dimension: 320px
echo - Max dimension: 3840px
echo.
echo Next steps:
echo 1. Review screenshots in %OUTPUT_DIR%\
echo 2. Rename files if needed (e.g., 01_main_screen.png, 02_feature_x.png)
echo 3. Ensure you have 2-8 screenshots
echo 4. Upload to Google Play Console
echo.

REM Check screenshot count
if %COPIED% LSS 2 (
    echo WARNING: Less than 2 screenshots - Google Play requires minimum 2
)

if %COPIED% GTR 8 (
    echo WARNING: More than 8 screenshots - Google Play allows maximum 8
)

echo ============================================
echo.

REM Optional: Check if ImageMagick is installed for advanced processing
where magick >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ImageMagick detected!
    echo You can use it for advanced screenshot processing:
    echo - Convert to 24-bit PNG: magick input.png -define png:color-type=2 output.png
    echo - Resize images: magick input.png -resize 1080x1920 output.png
    echo - Remove alpha channel: magick input.png -alpha off output.png
    echo.
) else (
    echo.
    echo Optional: Install ImageMagick for advanced screenshot processing
    echo Download from: https://imagemagick.org/script/download.php
    echo.
)

pause
