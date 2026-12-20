#!/usr/bin/env bash
set -euo pipefail

echo "=== SA-MP AutoX APK Builder ==="

if [[ "${PREFIX:-}" == *"com.termux"* ]]; then
  echo "Detected Termux on Android: Android SDK aapt2 requires x86_64 Linux/PC or GitHub Actions."
  echo "Run 'bash push_to_github.sh' to push this project and build your APK automatically on GitHub!"
  exit 0
fi

if [ ! -f "debug.keystore" ]; then
  echo "[1/2] Generating debug.keystore..."
  keytool -genkeypair -v -keystore debug.keystore \
    -storepass android -alias androiddebugkey -keypass android \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=Android Debug,O=Android,C=US"
else
  echo "[1/2] Found existing debug.keystore"
fi

echo "[2/2] Building Debug APK..."
gradle assembleDebug --no-daemon

APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
if [ -f "$APK_PATH" ]; then
  echo "SUCCESS! APK ready at: $APK_PATH"
else
  echo "Build finished, check app/build/outputs/apk/debug/ for output."
fi
