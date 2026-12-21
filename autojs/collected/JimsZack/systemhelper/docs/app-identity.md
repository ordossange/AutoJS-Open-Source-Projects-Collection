# SystemHelper application identity

This document records the application-owned identity surfaces that are independent
of the upstream AutoJs6 project. It is the reference for builds, release checks,
store metadata, and compatibility decisions.

## Identity baseline

| Surface | SystemHelper value | Notes |
| --- | --- | --- |
| Product name | `SystemHelper` | User-visible application label (`@string/app_name`) |
| Android application ID | `com.securitycenter.systemhelper` | Release and debug builds |
| Inrt application ID | `com.securitycenter.systemhelper.inrt` | `inrt` product flavor only |
| Android namespace | `com.securitycenter.systemhelper` | Generated `R` and `BuildConfig` |
| Version | `6.9.2` (`VERSION_NAME`) | Source of truth: `version.properties` |
| Version code | `7735` (`VERSION_BUILD`) | Release tags and update checks read this value |
| Compile SDK | 37 | `COMPILE_SDK_VERSION` |
| Min SDK | 24 | `MIN_SDK_VERSION` |
| Target SDK | 37 | `TARGET_SDK_VERSION` / `TARGET_SDK_VERSION_INRT` |
| Launcher icon | `@mipmap/ic_app_launcher_adaptive` | `inrt` flavor uses `@mipmap/ic_launcher` |
| Update/release source | `https://systemhelper.010124.xyz` | `systemhelper_base_url` / `systemhelper_version_properties_url` / `systemhelper_latest_release_url` in `strings_donottranslate.xml`; see [`service-endpoints.md`](service-endpoints.md) |
| Issue tracker | `https://systemhelper.010124.xyz/issues` | `systemhelper_issues_url` |
| Release history | `https://systemhelper.010124.xyz/releases` | `systemhelper_releases_url` |
| Documentation | `https://systemhelper.010124.xyz/docs/` | Online Docsify site; offline WebView origin is `https://offline-docs.systemhelper.local` |

The Gradle root project is `SystemHelper`. The legacy `AUTOJS6` entry in
`com.securitycenter.systemhelper.util.App` intentionally resolves to
`com.securitycenter.systemhelper`; it is a compatibility alias for scripts that
still refer to the old host name, not a separate installed application.

## Build variants

- `app` — the normal application. Uses the adaptive SystemHelper launcher icon
  and the `LAUNCHER` category.
- `inrt` — the runtime/testing flavor. Its application ID has the `.inrt`
  suffix, and its icon/category placeholders differ; it must never be published
  as the production application.

Build metadata such as `BuildConfig.APPLICATION_ID`, the FileProvider authority,
the Shizuku provider authority, and the device-ID provider authority are derived
from the application ID, so they follow the identity above without per-flavor
hard-coding.

## Signing and distribution

Release tags (`v*`) are signed with a SystemHelper-owned key. The workflow:

1. Requires the signing keystore/properties secrets and the authorized
   certificate SHA-256 fingerprint.
2. Fails before building when any required secret or fingerprint is absent or
   malformed.
3. Removes temporary key material after the build.
4. Verifies all release APKs against the expected certificate fingerprint before
   publishing.

Operational details and secret names are in
[`release-signing.md`](release-signing.md). Do not rotate the release key without
confirming how existing installations will receive updates.

## Namespace migration status

The Android namespace is fully migrated. All internal Java/Kotlin packages now
live under `com.securitycenter.systemhelper`; the only remaining `org.autojs.*`
sources in `app/src` are two plugin-protocol test AIDL contracts under
`androidTest`, kept intentionally as compatibility identifiers.

| Scope | `com.securitycenter.systemhelper` | `org.autojs` | Status |
| --- | --- | --- | --- |
| `app/src/main` Kotlin | all files | 0 files | Complete |
| `app/src/main` Java | all files | 0 files | Complete |
| All `app/src` Kotlin | all files | 0 files | Complete |
| All `app/src` Java | all files | 0 files | Complete |

The target layout `com.securitycenter.systemhelper.core`, `.protocol`,
`.service`, and `.manager` is in place; migrations moved each cohesive
capability together with its manifest entries, resources, tests, and
compatibility documentation.

## Compatibility surfaces that keep upstream identifiers

These are intentionally not renamed by a global search-and-replace:

- Plugin protocol package names, AIDL interfaces, Binder transaction names, and
  plugin package IDs under `org.autojs.plugin.*`.
- Versioned protocol documents and their archived snapshots in
  [`upstream-protocol/`](upstream-protocol/).
- The `AUTOJS6` application alias and the legacy `Auto.js` / `AutoJs6` app
  labels used to recognize other installed applications.
- Legal attribution, copyright notices, and the source/protocol archive in
  [`upstream/`](upstream/) and [`upstream-protocol/`](upstream-protocol/).
- Catalog signature trust identity (`SuperMonster003/AutoJs6-Shared-Assets`)
  kept for verification compatibility; runtime catalog and artifact URLs use
  `systemhelper.010124.xyz`.
- Third-party dependency, license, and plugin publisher URLs.
- Wire-format magic values and protocol constants that installed plugins or
  companion processes already use.

Any change to a compatibility surface requires a versioned protocol decision,
consumer inventory, and conformance or migration coverage. See
[`upstream/retention-and-cleanup.md`](upstream/retention-and-cleanup.md).

## Verification

Identity checks are part of the release workflow and can be reproduced locally:

```bash
# Build the production variant
./gradlew :app:assembleAppDebug

# Inspect the packaged identity
aapt2 dump badging app/build/outputs/apk/app/debug/app-app-debug.apk | head

# Verify the signer of a release APK
apksigner verify --verbose --print-certs path/to/systemhelper-release.apk
```

The Android workflow additionally checks the application ID, version, and
signer fingerprint before publishing. Device installation and launch checks
require an emulator or a connected device; they are not replaced by the static
checks above.
