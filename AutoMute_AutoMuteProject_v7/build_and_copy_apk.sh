#!/usr/bin/env bash
set -e
echo "Building AutoMute (debug)..."
if [ -f "./gradlew" ]; then
  ./gradlew assembleDebug --no-daemon
else
  echo "gradlew not found. Open in Android Studio and Build -> Assemble Debug."
  exit 1
fi
APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
OUT="$PWD/AutoMute_v7_Debug.apk"
if [ -f "$APK_PATH" ]; then
  cp "$APK_PATH" "$OUT"
  echo "APK built and copied to: $OUT"
else
  echo "APK not found at $APK_PATH"
  exit 2
fi
