# Contributing

Thank you for helping improve this early-stage project. Report reproducible defects with the commit ID, Android version (if relevant), expected behavior and actual behavior. Do not include personal data, credentials, or proprietary material.

- Work from the native module for Android changes; avoid modifying the legacy scaffold unless needed.
- Keep the existing app ID and user-data migration behavior unless a change is explicitly planned.
- Verify changes with the static Python checks and native Gradle unit tests, lint and debug build. Device tests are required before claiming live playback or UI correctness.
- Include focused regression tests and describe what was not tested.
- Preserve source attributions and third-party licensing; cite authoritative content corrections. Do not add recordings/content without permission.
- Use a pull request describing the defect and exact validation. No need to manufacture activity or modify unrelated files.

See the [build guide](android/WaqiahQuran/README.md) and [security guidance](SECURITY.md).
