# Surah Al-Waqiah | سوره واقعه

A Persian, right-to-left Android project for reading and studying Surah 56. The native Kotlin/Jetpack Compose implementation is the primary application. It contains the 96 verses, four translations, five reciter configurations, bookmark and reading-history storage, settings, an audio-player foundation, and memorization tools. The repository also contains an older Expo/FastAPI starter; it is **not** required for the native app.

## Project status

Early-stage open source; **not a production release**. Reader, bookmarks, settings, player, download and memorization code is present. Tafsir, search and virtues currently show planned-feature screens. Functionality, accessibility and offline audio require actual Android-device testing; no compatibility or release claim is made. The project does not represent the separate, later 15-reciter build.

## Build and tests

Open [`android/WaqiahQuran`](android/WaqiahQuran/) in Android Studio. Install JDK 17+ and Android SDK/API 35 and Build-Tools 34.0.0 (the AGP 8.7.3 default; 35.0.0 may coexist). From the repository root:

```sh
cd android/WaqiahQuran
./gradlew testDebugUnitTest lintDebug assembleDebug
```

Windows: use `gradlew.bat` instead. For device tests, connect a supported emulator/device and run `./gradlew connectedDebugAndroidTest`. The native guide describes known schema and device-test prerequisites.

Run portable Python resource/asset checks from the repository root (without Android SDK):

```sh
python -m pip install pytest pytest-xdist
python -m pytest backend/tests/test_android_static_assets.py
```

These static checks validate packaged asset structure and XML, not textual authenticity, audio playback or application runtime behavior.

- [Native Android build guide](android/WaqiahQuran/README.md)
- [Architecture](android/WaqiahQuran/docs/ARCHITECTURE.md)
- [Development phases](android/WaqiahQuran/docs/PHASES.md)
- [Content provenance](android/WaqiahQuran/docs/CONTENT_SOURCES.md)
- [Contributing](CONTRIBUTING.md) · [Security](SECURITY.md)
- [Legacy starter instructions](TEMPLATE.md)

## License and content rights

The project-authored code is distributed under the [MIT license](LICENSE). Third-party fonts, Arabic text, translations and recitation metadata have separate terms and are **not relicensed under MIT**. The existing [content provenance](android/WaqiahQuran/docs/CONTENT_SOURCES.md) describes the known attributions and unresolved redistribution/commercial-use checks. Confirm applicable permissions before distributing an APK or reusing its bundled content; this audit does not grant those rights. No third-party recordings are bundled.

Changes to Quranic text, translation and verse timing must be supported by authoritative sources and verified independently; never invent or silently substitute text or timing data.
