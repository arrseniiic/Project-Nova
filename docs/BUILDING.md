# Building Nova Manager

## Automated cloud build

Every push to `main` and every pull request targeting `main` triggers the Android build workflow.

The workflow:
1. Checks out the repository.
2. Installs JDK 17.
3. Installs Android SDK platform 35 and build-tools 35.0.0.
4. Runs `gradle :manager:assembleDebug`.
5. Uploads the debug APK as the `nova-manager-debug` workflow artifact for 14 days.

## Downloading the APK on Android

1. Open the repository's **Actions** tab.
2. Select the latest **Android build** run.
3. Wait until the run completes successfully.
4. Find **Artifacts** at the bottom of the run summary.
5. Download `nova-manager-debug`, extract the ZIP, and install the APK.

A debug APK is for testing, not a production release. Do not distribute it as a signed release build.

## Local build

Requirements: JDK 17, Android SDK 35, and Gradle 8.9.

```bash
gradle :manager:assembleDebug
```

The generated APK is located at:

`manager/build/outputs/apk/debug/manager-debug.apk`
