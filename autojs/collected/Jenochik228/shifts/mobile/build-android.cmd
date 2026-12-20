@echo off
rem Android build of the Expo app: release\moje-smeny.apk (install on a phone) and release\moje-smeny-google-play.aab (upload to Google Play).
rem cmd files must stay ASCII-only; see README.md, section about the phone app.
set "JAVA_HOME=%LOCALAPPDATA%\shifts-android\jdk-21.0.12.1+1"
set "ANDROID_HOME=%LOCALAPPDATA%\shifts-android\sdk"
cd /d "%~dp0"
call npx.cmd expo prebuild --platform android --no-install || exit /b 1
echo sdk.dir=%ANDROID_HOME:\=/%> android\local.properties
call "%~dp0android\gradlew.bat" -p "%~dp0android" assembleRelease bundleRelease --console=plain -q || exit /b 1
if not exist ..\release mkdir ..\release
copy /y android\app\build\outputs\apk\release\app-release.apk ..\release\moje-smeny.apk >nul
copy /y android\app\build\outputs\bundle\release\app-release.aab ..\release\moje-smeny-google-play.aab >nul
echo OK: release\moje-smeny.apk, release\moje-smeny-google-play.aab
