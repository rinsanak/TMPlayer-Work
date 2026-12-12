# TG Stream Android upstream port

Owner authorized December 12: Home CPU, TV first play, rewind, resume identity, low-memory policy, multiple accounts, integrated VLC, and newer Search/Downloads/TV navigation.

Owner narrowed this request later on December 12: release only the already implemented performance/resume/seek/player-buffer batch. Multiple accounts, VLC, Search/Downloads/navigation and further retained-list/cache changes are excluded from this update. Do not continue those feature ports without a new request.

Source: upstream `d938786d55d3de4d4acf070b6c2e4fe6521b7c2d`. TG baseline: `649301c0c7f0dd9035bbcf61b4faf510306e7376`.

## Platform behavior and constraints

- Android phone and TV: import the requested upstream implementations, adapted to TG data, settings, subtitles, diagnostic upload and UI. TV remote focus and low-memory budgets are required.
- Shared core/UI: keep pure business rules portable. Existing desktop consumers must remain compilable; no new desktop product flows or release changes.
- Web and Apple: no product changes in this port.
- Keep application ID, signing fingerprint, update repository, login database, settings, history and current diagnostic controls. Do not import upstream identity migration or sponsor services.
- Existing account becomes the first profile without moving/deleting it prematurely. Account switching must isolate settings, downloads, history and cloud sync. Failure/cancellation must leave the original account usable.
- VLC must preserve resume and track selection, report unsupported devices and return safely to ExoPlayer. Failed/incomplete downloads and network interruption retain recovery actions.

## Implementation sequence

1. Resume identity and Home serialized low-priority builds with parsed-read retention.
2. First-play language warm-up, cover draw caching and Media3 baseline profile; seek arrival accounting.
3. Tight-memory buffers, retained list/cache limits and decoder policy.
4. Account/profile storage and migration, then integrated VLC and fallback.
5. Search/Downloads/TV focus/navigation updates and translations required by these features.
6. Focused tests, Android compilation, review TG preservation, then release preparation only when verified.

## Validation

Resume IDs reused across sessions; equal filename/size but different duration; rapid alternating seeks and buffering recovery; first Home from disk then hydration; cancelled row builds; low-memory CPU/heap; single-account upgrade and multi-account isolation; VLC unavailable/fails/no sound; D-pad navigation and phone layouts.

## Progress / handoff

- Local integration worktree: `/workspace/tg-upstream-port`, based on TG `649301c0c`.
- Implemented first batch in seven local commits: `d947df5fc` serialized Home builds/carryReads; `045ed59cd` and `ba9bbb672` resume identity; `a78e36cc3` first-play warm-up/profile/cached glow; `c88e8519c` seek ArrivalClock adapted to TG recovery; `df52451b4` and `de0ce2cba` low-end decoder threads and tight buffer/ceiling.
- TG diagnostic events, current Home debounce/art prefetch behavior, existing player controls and resume records retained. The upstream-only later remedy/sponsor branches were not copied as conflict resolutions.
- Local `git diff --check` passes. Gradle tests did not start: wrapper distribution download connection refused. No Kotlin/Android compilation or device validation can be claimed.
- Multi-account/VLC are not implemented yet. Dependency review found account migration/store scoping (`14843d6b1`, `417a1641a`, `f0bfdff9c`, `1f57fd705`, `28ccb6852`, `8b440f5f6`) and engine settings/rules (`8b4984af5`, `11b04409b`) before downstream engine/focus fixes. Direct cherry-picks introduced missing engine/account symbols; those incomplete attempts were aborted, leaving a clean integration checkpoint.
- Retained-grid/cache limits beyond the player buffer, and Search/Downloads/TV navigation still pending. No build marker, application identity or release workflow changed. No APK is ready from this port.
- First CI at `947b756d1` stopped before compilation because Kotlin Compose plugin 2.4.21 could not resolve. Maven Central and Gradle Plugin Portal returned HTTP 200 for its marker during release preparation. Beta 9 retries the existing toolchain with focused coverage for the ported rules; no dependency versions changed. Existing GitHub signing environment and pinned APK certificate gate remain authorized. Publication depends on the workflow gates, not this preparation record.
