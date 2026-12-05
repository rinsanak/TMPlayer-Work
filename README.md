# TG Stream

TG Stream is an unofficial Telegram video player for Android TV, Fire TV and Android phones. It is
based on [TMPlayer](https://github.com/dracu-lah/TMPlayer), whose streaming player, chat browsing,
series grouping and playback UI are the foundation of this new app.

TG Stream is a separate app identity and repository. It reads videos from the Telegram chats the
viewer chooses. It does not provide media. Telegram sign-in requires this project’s own API
credentials, supplied locally through `local.properties`; do not commit them.

## Build the Android app

Use JDK 21 and Android SDK platform 37. Add the Telegram credentials to `local.properties`:

```properties
sdk.dir=/path/to/Android/Sdk
TG_API_ID=1234567
TG_API_HASH=your_api_hash
```

Then build a debug APK:

```bash
./gradlew assembleDebug
```

The APK is written under `app/build/outputs/apk/`. A build without Telegram credentials can open,
but Telegram sign-in is unavailable. This repository's fork setup and remaining owner steps are
tracked in [docs/TG-STREAM-PLAN.md](docs/TG-STREAM-PLAN.md).

## TG Stream Android releases

Develop TG Stream on `tg-stream-rebrand`. The application ID is `com.rinsanak.tgstream`.
Android CI is `.github/workflows/ci.yml`; signed Android releases use
`.github/workflows/release.yml` and the version in `.github/tg-stream-build-request`.
The release workflow automatically publishes after its signing, APK identity and CI gates pass.

Signing material is restored from the existing GitHub `release` environment secrets:
`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`, `TG_API_ID` and `TG_API_HASH`.
Never replace the signing key or put secret values in project documentation.
The expected certificate SHA-256 is
`3580acc62809ab114ccb00d567d24fe3b2aee2cc4f1aa02e2d5242ae27119686`.
The [beta 6 signed release run](https://github.com/rinsanak/TMPlayer-Work/actions/runs/44881773158)
passed both signing-key restoration and real APK certificate/identity verification.
This establishes that the existing workflow signed that APK successfully. The offline keystore
backup location remains unverified; it is a separate recovery concern.

Test releases appear in the updater when Get test versions is enabled. Stable updates use
`latest.json`; prereleases are discovered through this repository's GitHub releases API.
CI passed for the next update's app source at `1753b67f` in
[run 47522121271](https://github.com/rinsanak/TMPlayer-Work/actions/runs/47522121271).
Beta 7 release is requested using the existing GitHub signing environment and its certificate
gate, as authorized by the owner on December 5. The offline backup remains unverified; this
authorization permits this release without locating it. Publication is pending workflow success.
See [TV lag progress](docs/TG-STREAM-TV-LAG.md).

## Upstream and license

This project derives from TMPlayer by dracu-lah. Its source history and copyright notices are
preserved. It is distributed under GPL-3.0-or-later, with the upstream OpenSSL exception and
third-party notices retained. See [LICENSE](LICENSE),
[LICENSE-OPENSSL-EXCEPTION.md](LICENSE-OPENSSL-EXCEPTION.md), and
[THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
