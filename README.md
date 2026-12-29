<p align="center">
  <img src="fastlane/metadata/android/en-US/images/icon.png" width="112" height="112" alt="1r15 Gallery" style="border-radius: 24px;" />
</p>

<h1 align="center">1r15 Gallery</h1>

<p align="center">
  A fast, private, 100% offline gallery app for Android built with Jetpack Compose and Material 3.
</p>

<p align="center">
  <a href="https://github.com/soph13-d0t/1r15/releases/latest"><img src="https://img.shields.io/github/v/release/soph13-d0t/1r15?label=GitHub%20Release&color=blue" alt="Latest Release" /></a>
  <a href="https://github.com/soph13-d0t/1r15/stargazers"><img src="https://img.shields.io/github/stars/soph13-d0t/1r15?style=flat&color=gold" alt="Stars" /></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%2B)-green.svg" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/Network-None%20(100%25%20Offline)-brightgreen.svg" alt="100% Offline" />
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache%202.0-orange.svg" alt="License" /></a>
</p>

---

1r15 Gallery is designed to be a private, responsive, and customizable local media viewer. It has zero network permissions, opens instantly, and stays out of your way.

## Download & Installation

### 1. GitHub Releases
Download the APK directly from the [Releases](https://github.com/soph13-d0t/1r15/releases/latest) page.

No release has been published yet. Until the first one is, build from source (see [Building](#building)).

Release builds are signed with a key that is **not** stored in this repository (see [Release signing](#release-signing)). Each published release lists the signing certificate fingerprint and the APK's SHA-256, so you can verify what you installed.

### Verifying APK Authenticity

Copy the package name and the fingerprint published with the release into [AppVerifier](https://github.com/soupslurpr/AppVerifier):

```text
com.r15.gallery
<signing certificate SHA-256 from the release page>
```

## Highlights

- **100% Offline & Private**: Zero `INTERNET` permission in the manifest. Photos, videos, and metadata never leave your device.
- **Live Media Sync**: Automatic real-time timeline detection for new camera photos and downloads without needing app restarts.
- **Fluid Grid & Pinch Resize**: Smoothly resize the photos grid (2–6 columns) and albums grid (1–4 columns) with responsive pinch gestures.
- **Built-in Photo Editor**: Crop with aspect presets, rotate, flip, adjustments (Brightness, Contrast, Saturation, Warmth), freehand blur/pixelate brushes, resize, and external editor integration (Snapseed, Lightroom, ImageToolbox).
- **High-Res Viewer & EXIF/GPS Inspector**: Hardware canvas rendering with multi-level zoom (up to 7×), detailed camera metadata (ISO, aperture, shutter speed, focal length), and one-tap map location launcher.
- **Media3 Video Player**: Powered by ExoPlayer with sensor-aware hardware rotation, gesture seeking, auto-play, and mute controls.
- **App Lock & Private Vault**: Protect the entire app or media picker with a custom PIN and biometric fingerprint unlock, plus a dedicated encrypted vault for sensitive media.
- **Safe 30-Day Trash**: Move deleted items to the trash with easy restoration or one-tap permanent purge.
- **Album Management**: Create custom albums, move/copy media between folders, customize album covers, pin favorites, and sort by name, date, or count.
- **Duplicate & Similar Photo Finder**: Scan and clean up redundant media to reclaim device storage.
- **Smart Media Categorization**: Dedicated filters for RAW photos, animated GIFs, Motion Photos, Panoramas, and Screenshots.
- **Home Screen Photo Widget**: Customizable home screen widget with automatic memory rotation.
- **Multilingual Support**: Fully localized in 13+ languages with in-app language switcher.
- **Deep Customization**: Material You dynamic theming, pure AMOLED dark mode, adjustable corner rounding, startup tab selection, and thumbnail grid density sliders.

## Building

### Requirements
- Android SDK 35+ / Build-Tools 36.0.0+
- JDK 17+

### Build from source

```bash
git clone https://github.com/soph13-d0t/1r15.git
cd 1r15

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease
```

The APK will be generated under `app/build/outputs/apk/`.

### Release signing

The release keystore is never committed. Provide it through the environment when assembling a release:

```bash
export KEYSTORE_PATH=/path/outside/the/repo/release.keystore
export KEYSTORE_PASSWORD=...
export KEY_ALIAS=...
export KEY_PASSWORD=...
./gradlew assembleRelease
```

If any of those variables is missing, `assembleRelease` falls back to an unsigned/minified build, and the `optimized` variant signs with the debug key. See `.gitignore` — `*.keystore`, `*.jks` and `.signing/` are ignored so key material cannot be committed again.

### Continuous integration

`.github/workflows/release.yml` runs on every push to `main`, every pull request, and every `v*` tag:

- Builds `./gradlew assembleRelease` (R8 + resource shrinking) and uploads the APK as a workflow artifact.
- Fails when `com.iris.gallery` appears anywhere under `app/`, so upstream identifiers cannot slip into the fork.
- On tag builds, fails unless the tag matches `versionName` in `app/build.gradle.kts`, signs the APK with the keystore from the repository secrets, and publishes a GitHub release listing the signing certificate fingerprint and the APK SHA-256.
- Pull requests and `main` pushes never publish anything: without the secrets they only upload an unsigned artifact.

Required repository secrets:

| Secret | Value |
|---|---|
| `KEYSTORE_BASE64` | `base64 -w0 release.keystore` |
| `KEYSTORE_PASSWORD` | keystore password |
| `KEY_ALIAS` | key alias |
| `KEY_PASSWORD` | key password |

The optional repository variable `SIGNING_CERT_SHA256` pins the signing key. When it is set, a tag build fails if the APK ends up signed by a different certificate; set it to the fingerprint the first release prints, in AppVerifier format.

Forks of public repositories start with Actions disabled. Enable it once under the Actions tab, then push a tag such as `v0.0.3` to publish a release.

## Privacy

1r15 Gallery does not include any analytics, crash reporters, telemetry, or network-enabled libraries. The app cannot make network requests at runtime because network permissions are completely omitted from `AndroidManifest.xml`.

## Relationship to upstream

1r15 Gallery is a fork of [Iris Gallery](https://github.com/MohamadOday/iris-gallery) by Mohamad Oday, used and modified under the Apache License 2.0. The application ID, branding, on-device storage paths, and backup formats were renamed for this fork, so it installs alongside the original app and does not read the original app's backups.

This fork currently tracks upstream release v0.10.0 (`0397256`).

Screenshots are not bundled with this fork. For a visual preview of the shared UI, see the [upstream README](https://github.com/MohamadOday/iris-gallery#readme).

## License

```
Copyright 2026 Mohamad Oday

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```

Modifications for this fork are likewise released under the Apache License 2.0. See [NOTICE](NOTICE) for attribution details.
