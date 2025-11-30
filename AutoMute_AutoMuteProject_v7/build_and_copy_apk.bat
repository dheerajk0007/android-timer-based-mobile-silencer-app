@echo off
echo Building AutoMute (debug) using gradlew...
if exist gradlew (
  call gradlew assembleDebug
) else (
  echo gradlew not found. Open project in Android Studio and use Build -> Assemble Debug.
  exit /b 1
)
set APK_PATH=app\build\outputs\apk\debug\app-debug.apk
if exist "%APK_PATH%" (
  copy /Y "%APK_PATH%" "%CD%\AutoMute_v7_Debug.apk"
  echo APK copied to %CD%\AutoMute_v7_Debug.apk
) else (
  echo APK not found at %APK_PATH%
  exit /b 2
)
