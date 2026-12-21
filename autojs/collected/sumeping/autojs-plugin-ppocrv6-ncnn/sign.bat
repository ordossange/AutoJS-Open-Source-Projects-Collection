@echo off
setlocal

if "%JAVA_HOME%"=="" set JAVA_HOME=C:\Program Files\Android\Android Studio\jbr

if "%ANDROID_HOME%"=="" (
    echo Please set ANDROID_HOME to your Android SDK path.
    exit /b 1
)

if "%KEYSTORE%"=="" set KEYSTORE=%USERPROFILE%\.android\debug.keystore
if "%KEY_ALIAS%"=="" set KEY_ALIAS=androiddebugkey
if "%KEY_PASS%"=="" set KEY_PASS=android
if "%STORE_PASS%"=="" set STORE_PASS=android

set APK_IN=%~dp0app\build\outputs\apk\release\app-release.apk
set APK_OUT=%~dp0app\build\outputs\apk\release\ppocrv6-ncnn-plugin-signed.apk
set APKSIGNER=%ANDROID_HOME%\build-tools\36.1.0\apksigner.bat

if not exist "%APKSIGNER%" (
    for /f "delims=" %%i in ('dir /b /ad /o-n "%ANDROID_HOME%\build-tools" 2^>nul') do (
        set APKSIGNER=%ANDROID_HOME%\build-tools\%%i\apksigner.bat
        goto :found_apksigner
    )
)

:found_apksigner
if not exist "%APKSIGNER%" (
    echo apksigner.bat not found under %ANDROID_HOME%\build-tools
    exit /b 1
)

echo Signing APK...
call "%APKSIGNER%" sign --ks "%KEYSTORE%" --ks-key-alias "%KEY_ALIAS%" --ks-pass pass:%STORE_PASS% --key-pass pass:%KEY_PASS% --out "%APK_OUT%" "%APK_IN%"

if exist "%APK_OUT%" (
    echo.
    echo Success! Signed APK: %APK_OUT%
) else (
    echo.
    echo Failed to sign APK
)
pause
