# Motion Studio

[![Android CI Build](https://github.com/bluu6964/Motion-studio/actions/workflows/android-build.yml/badge.svg?branch=main)](https://github.com/bluu6964/Motion-studio/actions/workflows/android-build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![minSdk](https://img.shields.io/badge/minSdk-24-brightgreen)](app/build.gradle.kts)
[![targetSdk](https://img.shields.io/badge/targetSdk-35-brightgreen)](app/build.gradle.kts)

A Jetpack Compose video editor for Android — timeline-based layer editing,
keyframe animation (position, opacity, bezier easing), 27 blend modes and
visual effects, vector shape drawing, and MediaCodec / MediaMuxer-based
video export.

## Features

- **Timeline layer editing** — back-to-front layer stack with per-layer
  start/end times, reorder and delete.
- **Keyframe animation** — position & opacity keyframes with bezier easing
  and playhead interpolation.
- **27 blend modes** — Normal, Multiply, Screen, Overlay, Color Dodge/Burn,
  Difference, Hue and more, grouped into 7 categories.
- **Effects library** — blurs, color grading, distortions (swirl, pinch,
  kaleidoscope, pixelate) and stylize effects.
- **Vector shape drawing** — freehand bezier paths plus tinted shapes.
- **Media layers** — add image and video clips; video frames sampled per
  timestamp for export.
- **MP4 export** — H.264 MediaCodec encode + MediaMuxer, saved to the
  Movies gallery via MediaStore.

## Build

**Prerequisites:** Android Studio (or Gradle + Android SDK from the
command line), JDK 17, Android NDK 27.

1. Open the project directory in Android Studio and let it sync.
2. Run on an emulator or physical device (`minSdk 24`).

See [CONTRIBUTING.md](CONTRIBUTING.md) for the full contributor guide.

### Release builds

Release builds are signed using a keystore referenced via environment
variables (see `app/build.gradle.kts`):

* `KEYSTORE_PATH` — path to the upload keystore (defaults to
  `my-upload-key.jks` in the project root)
* `STORE_PASSWORD`
* `KEY_PASSWORD`

These are expected to be provided by the CI environment (e.g. GitHub
Actions secrets) rather than committed to the repo. If the keystore file
is missing, `./gradlew assembleRelease` still succeeds and produces an
**unsigned** APK — handy for local sanity checks.

## Project structure

```
app/src/main/
  java/com/example/        Kotlin UI + logic (editor, menus, export)
    model/                 domain models (AppliedEffect)
    render/                JNI bridge to the native engine
  cpp/                     C++ native renderer (compositor + YUV convert)
res/                       icons, themes, strings
```

A native (C++) rendering engine is being introduced incrementally — see
`NATIVE_RENDERER_MIGRATION.md` for the current status and next steps.

## License

This project is licensed under the MIT License — see [LICENSE](LICENSE).
