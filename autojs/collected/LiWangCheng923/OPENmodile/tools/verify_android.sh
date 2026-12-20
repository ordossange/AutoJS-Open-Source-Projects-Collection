#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
if [[ -x ./gradlew ]]; then build=(./gradlew); elif command -v gradle >/dev/null; then build=(gradle); else echo 'ERROR: no Gradle wrapper or gradle command'; exit 127; fi
if [[ -z "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}" ]]; then echo 'ERROR: Android SDK environment not configured'; exit 2; fi
"${build[@]}" --no-daemon --stacktrace :app:testDebugUnitTest :app:assembleDebug
if command -v adb >/dev/null; then
    adb devices -l
    echo 'Connected-device test: follow docs/UPDATE_0.8.3.md. A successful APK build does not establish QQ/WeChat operation.'
else
    echo 'ADB unavailable; no device test performed.'
fi
