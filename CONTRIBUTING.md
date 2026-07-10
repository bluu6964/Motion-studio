# Contributing to Motion Studio

Thanks for taking the time to contribute! 🎬

## Prerequisites

- **Android Studio** (Hedgehog or newer) OR the command line Gradle + Android SDK
- **JDK 17** (Temurin recommended)
- **Android NDK 27** (`27.0.12077973`) — pinned so `app/src/main/cpp/` compiles
- **minSdk 24 / targetSdk 35** device or emulator

## Getting started

```bash
git clone https://github.com/bluu6964/Motion-studio.git
cd Motion-studio
./gradlew assembleDebug
```

The first build downloads the NDK and can take several minutes.

## Running checks locally

Match what CI runs before opening a PR:

```bash
./gradlew lintDebug            # advisory lint
./gradlew testDebugUnitTest    # unit tests
./gradlew assembleDebug        # debug APK
```

## Coding style

- Kotlin: follow the `kotlin.code.style=official` setting (already enforced
  by `.editorconfig`). Use 2-space indent, trailing commas where they help
  diff readability.
- C++: `-std=c++17`, `-Wall` clean. See `app/src/main/cpp/` and
  `NATIVE_RENDERER_MIGRATION.md` for the ongoing native-renderer migration.
- Commit messages: short imperative subject (`fix: crash on empty timeline`).

## Pull requests

1. Fork & branch from `main`.
2. Keep PRs focused — one feature or fix per PR when possible.
3. Update or add tests when changing behaviour.
4. Make sure CI ("Android CI Build") passes on your branch.

## Reporting bugs

Please include:
- Device / emulator + Android version
- Reproduction steps
- Expected vs. actual behaviour
- Logcat excerpt if there's a crash
