# Building

## Requirements

The initial project targets Android and uses:

- Android Studio with support for Android Gradle Plugin 9.5.0.
- Gradle 9.6.0 (required by AGP 9.5.0).
- JDK 17 or newer as required by the selected Android Studio/Gradle toolchain.
- Kotlin 2.4.10 and the matching Compose compiler Gradle plugin are pinned in the root build file.
- Compose BOM 2026.11.01 keeps Compose artifacts aligned.
- Android SDK Platform 37.
- An Android device or emulator for running Showcase.

The repository pins plugin and dependency versions. Do not replace them with dynamic versions such as `9.5.+`.

## Open in Android Studio

1. Clone the repository.
2. Open the repository root (the directory containing `settings.gradle.kts`).
3. Install the requested Android SDK platform if Android Studio prompts you.
4. Sync Gradle.
5. Select the `showcase` run configuration and launch it on a device or emulator.

## Command line

From the repository root:

```bash
gradle :showcase:assembleDebug
```

If a Gradle wrapper is added to the repository later, prefer `./gradlew` (or `gradlew.bat` on Windows) so the exact Gradle version is pinned.

## Modules

- `:makakai-ui` — Android library.
- `:showcase` — demo application depending on the library.

## Build verification

A successful Gradle sync is not the same as a successful build. Before calling a release build verified, run `:showcase:assembleDebug`, install the APK, and exercise the Showcase screens on an actual emulator/device.
