# P0.3 - P0.5 plugin evidence

Date: 2026-11-13. Scope: roadmap P0.3 (DAP codec comparison, Q30), P0.4 (repository skeleton, INFO and provisional
DEBUG_ADAPTER services, CI workflows) and P0.5 (icons and launcher modes). P0.1 / P0.2 (host spike and performance
baseline) are reported separately on the dispatch board and are not covered here.

## Sources

- Plugin `master@2b507ae`, 1.0.0 / build 3, debug APK `autojs6-plugin-three-probe-debugger-v1.0.0.apk`.
- Hosts already installed on the emulator images, not rebuilt: AutoJs6 5282 on `AVD_API_33` (x86_64, Android 13) and
  5835 on `AVD_API_24` (x86, Android 7.0). Both images ran as read-only instances (`-read-only -no-snapshot`), so
  nothing done on them was kept.
- No real device was used; nothing was tapped (`input tap` / `uiautomator`). The launcher drawer and the Plugin Center
  list were reached with the HOME key, one swipe and `adb root`, as the scripts below document.

## P0.3 DAP codec comparison (E1, E2)

Command: `py .python/codec_spike_report.py --serial <serial> --out <dir>` (builds baseline, `-Pprobe.codecSpike=lsp4j`
and `-Pprobe.codecSpike=kotlinx`, measures every APK, then runs the release round trip on the device).

| Check | lsp4j.debug 1.0.0 | kotlinx.serialization 1.11.0 |
| --- | --- | --- |
| JVM `CodecRoundTripTest` (5 tests, both codecs) | pass | pass |
| Release APK increase (R8) | +131072 B, 3376 methods, 398 classes | +82315 B, 1333 methods, 212 classes |
| Debug dex increase (no R8) | +650192 B, 4379 methods | +454204 B, 1966 methods |
| Release round trip, AVD API 33 | PASS | PASS |
| Release round trip, AVD API 24 | FAIL, `NoSuchMethodError: Method.getParameters()` (API 26) | PASS |

The analysis, the rework costs and the recommendation (b) are in `ROADMAP.md`, appendix F, row Q30 and the block
"Q30 依据". The device run logs only counts and timings under the tag `ProbeCodecSpike`, never message bodies.

## P0.4 skeleton and services

| Check | Command | Result |
| --- | --- | --- |
| Generated documents | `py .python/generate_markdown.py --check` | `MARKDOWN_OK languages=10 artifacts=36` |
| Third-party notices | `py .python/generate_third_party_notices.py --check` | `NOTICES_OK host=1 maven=63` |
| Repository rules | `py .python/check_repository.py --pending-commit` | no errors |
| Build and JVM tests (E1) | `gradlew :app:verifyRuntimeDependencyLock :app:assembleDebug :app:testDebugUnitTest` | pass, 44 tests (39 in `src/test`, including `StringResourceParityTest`, `ApplicationTextPunctuationTest`, `IconResourcesTest`, plus the 5 codec tests) |
| Lint | `gradlew :app:lintDebug :app:assembleDebugAndroidTest` | pass |
| Contract tests, AVD API 33 (E2) | `ANDROID_SERIAL=emulator-5960 gradlew :app:connectedDebugAndroidTest` | 6 / 6 pass |
| Contract tests, AVD API 24 (E2) | `ANDROID_SERIAL=emulator-5962 gradlew :app:connectedDebugAndroidTest` | 6 / 6 pass |
| Host-style discovery and wake, both AVDs (E2) | `py .python/device_plugin_center_check.py --serial <serial> --wake` | `RESULT PASS`: INFO service, DEBUG_ADAPTER service, wake activity and launcher alias each resolve to exactly one component; the wake intent brings the process up and the wake activity does not stay on top |
| Plugin Center discovery, both AVDs (E2) | `... --center --screenshot <png>` and `.python/device_icon_check.py --center` | the plugin is listed first with 1.0.0 (3), its synopsis and an enabled Settings button |
| Pre-push check | `py D:/idea-projects/prepush_check.py . --lint` | 6 / 6 checks passed (before the commit it also warned that the worktree was not clean) |

The six contract tests cover the wake activity (activation contract, starts and finishes itself), the single launcher
alias, the INFO identity, the provisional DEBUG_ADAPTER capabilities (only `REQUIRES_HOST_VERSION`, decision T40) and
`openServer` reporting `failed` / `unsupported_contract`.

Two script defects surfaced on Android 7 and were fixed in the same commit: `am start -W` never returns for an activity
that finishes before it draws (the wake intent is now sent without waiting, like the host does), and
`pm list packages --show-versioncode` (Android 9+) and `topResumedActivity` (Android 10+) do not exist there (the
scripts fall back to `dumpsys package` and `mResumedActivity`).

CI: `build.yml`, `android-test.yml`, `release.yml` and `markdown.yml` are in `.github/workflows/`. The repository has no
remote yet, so no workflow has run; the first run follows the creation of the GitHub repository (maintainer to-do).

## P0.5 icons and launcher modes (E2, E4)

Command: `py .python/device_icon_check.py --serial emulator-5960 --out <dir> --center --drawer --aliases`
(`RESULT PASS`: default alias `AdaptiveAutoIconAlias`, the four aliases enable in turn and return to their Manifest
defaults). `IconResourcesTest` checks sizes, transparency and the safe circle; `generate_icon_studio.py --check`
verifies 28 generated resources against `.icons/recipe.json`.

| Picture | What it shows |
| --- | --- |
| ![Plugin Center, light](../images/evidence/p0-plugin-center-api33-light.png) | Plugin Center, AVD API 33, light theme |
| ![Plugin Center, dark](../images/evidence/p0-plugin-center-api33-dark.png) | Plugin Center, AVD API 33, dark theme |
| ![Plugin Center, API 24](../images/evidence/p0-plugin-center-api24.png) | Plugin Center, AVD API 24 (the host's own dark theme) |
| ![Launcher, light](../images/evidence/p0-launcher-api33-light.png) | Launcher app list, AVD API 33, light theme |
| ![Launcher, dark](../images/evidence/p0-launcher-api33-dark.png) | Launcher app list, AVD API 33, dark theme |
| ![Launcher aliases](../images/evidence/p0-launcher-aliases-api33.png) | Left to right: automatic (light theme), automatic (dark theme, before the launcher reloads), fixed light, fixed dark, automatic (dark theme, after an alias change reloads the launcher), transparent (dark theme) |

Observations for the maintainer's visual check (E4):

- The automatic mode follows the theme once the launcher reloads its icons (fifth tile). Right after
  `cmd uimode night yes` the Pixel launcher of the emulator still shows the cached light icon (second tile).
- The transparent mode uses `mipmap/ic_launcher` like the other Three plugins; the Pixel launcher puts a white plate
  behind a non-adaptive icon, so the light pattern of the dark theme has little contrast there (sixth tile).
- The plugin is installed but not enabled in the Plugin Center (switch off); enabling it needs a tap and was not done.

## Not executed

- Real devices (not required by P0.3 - P0.5); CI runs (no remote); enabling the plugin in the Plugin Center (tap).
