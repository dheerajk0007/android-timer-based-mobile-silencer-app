AutoMute - Android Timer & Geofence Phone Silencer (v4)
=======================================================

What's new in v4:
- Room + LiveData + ViewModel for background-threaded DB access and reactive UI.
- DatePicker & TimePicker UI for creating timers (human-friendly).
- Map-based geofence creation (Google Maps) through MapSelectActivity (you must add an API key).
- All previous features retained: timers, geofences, geofencing client, DND flow, priority contacts, boot reschedule.
- GitHub Actions workflow to build debug APK.

Map API key:
- Add your Google Maps API key to app/src/main/res/values/google_maps_api.xml as described below before running.

Build:
- Open in Android Studio, let it sync, then Build -> Build APK(s).

Notes:
- This is intended as a near-complete app skeleton. Test on real devices for geofence reliability.


## v5 updates
- RecyclerView uses ListAdapter + DiffUtil for smooth updates.
- ViewModel-backed edit/delete flows use background Executors to avoid main-thread DB writes.
- Simple Material vector icons and layout animations (fade-in) added.
- Unit test and instrumentation test skeletons added.
- git_init.sh helper included to initialize a repo locally.
- CI workflow now runs unit tests before building the APK.

Next recommended steps:
- Replace placeholder icons and polish colors.
- Add RecyclerView DiffUtil animations customization if desired.
- Write meaningful unit/instrumentation tests for DAO and ViewModel behavior.
- Open project in Android Studio and run tests / build APK.


## v6 updates
- Gradle wrapper bumped to 8.6 and AGP to 8.4.1 to resolve sync errors.
- Added Material 3-ish premium UI basics: splash screen, themed toolbar, rounded cards, icons.
- SplashActivity added (uses AndroidX splash screen API).
- Important: open project in Android Studio, let it download Gradle and SDK components, then Build -> Clean & Rebuild.

If you see any 'module()' dependency errors, open app/build.gradle and ensure dependencies use 'implementation' or 'annotationProcessor'.


## v7 - Windows helper scripts and build guide

### Build locally on Windows (Android Studio)
1. Extract the ZIP to a folder, e.g. `C:\Projects\AutoMute_Project`.
2. Open **Android Studio** → File → Open → select the folder `AutoMute_Project`.
3. If prompted to update Gradle or install SDKs, follow the prompts.
4. To build the debug APK from a terminal (Git Bash or WSL), run:
   ```bash
   ./build_and_copy_apk.sh
   ```
   Or on Windows CMD/PowerShell:
   ```bat
   build_and_copy_apk.bat
   ```
   The built APK will be copied to the project root as `AutoMute_v7_Debug.apk`.

### Install APK on device (Windows):
1. Enable Developer Options and USB Debugging on your Android device.
2. Connect the device via USB.
3. Run in Command Prompt:
   ```bat
   adb install -r AutoMute_v7_Debug.apk
   ```

### Use GitHub Actions to build automatically:
1. Run `git_push_to_github.bat <your-remote-url>` to push the project.
2. After push, open GitHub Actions in the repository and download the `app-debug.apk` artifact from the latest successful run.

If you run into any build errors during Gradle sync, paste the error here and I will help fix them.
