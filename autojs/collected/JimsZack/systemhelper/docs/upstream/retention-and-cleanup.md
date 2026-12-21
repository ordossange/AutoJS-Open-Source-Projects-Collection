# Upstream retention and cleanup inventory

This checklist records which inherited identifiers are intentional compatibility
surfaces and which project-facing material should be replaced as SystemHelper
continues to separate its identity and implementation.

## Current state

| Area | Observed state | Decision |
| --- | --- | --- |
| Gradle root project | `SystemHelper` | Keep |
| Installed application ID | `com.securitycenter.systemhelper` (`.inrt` for the `inrt` flavor) | Keep; verify it in packaged artifacts |
| Android app label | `SystemHelper` | Keep |
| Launcher icon | Original SystemHelper shield-and-plus vector assets | Keep; remove inherited AutoJs6 artwork |
| Android namespace | `com.securitycenter.systemhelper` | Migrated; generated `R`/`BuildConfig` imports, manifests, and test fixtures now use the SystemHelper namespace |
| Version and SDK levels | `6.9.2` / build `7735`; min 24, target 37, compile 37 | Keep `version.properties` as the source of truth; release tags and update checks use `VERSION_BUILD` |
| Java/Kotlin package names | All internal Java/Kotlin sources under `com.securitycenter.systemhelper`; only `org.autojs.plugin.*` test AIDL contracts remain by design | Migrated; keep plugin/protocol `org.autojs.*` identifiers per the compatibility plan |
| Plugin AIDL and protocol identifiers | Existing upstream-compatible contracts | Preserve until a versioned compatibility plan and conformance tests permit changes |
| Signing input | Root `sign.properties`, ignored by Git; CI requires a SystemHelper-owned certificate fingerprint | Keep secret material out of source; confirm signing-key ownership and upgrade continuity outside this document |
| Gradle modules | 11 `modules`, 14 `libs`, 52 `plugin-api`, 3 local `plugins`, and 12 test-app projects; the app packages are fully under `com.securitycenter.systemhelper` | Keep existing module boundaries; extract one cohesive capability at a time |
| Device identity | `deviceid` package moved to `manager/deviceid` (provider, Android ID reader, unit test, manifest entry, inrt allowlist) | First `manager` extraction; pattern established for capability-by-capability moves |
| Protocol archive | 42 indexed snapshots under `docs/upstream-protocol/`, byte-identical to their working copies in `docs/dev/` at snapshot time | Keep indexed and validated; archive only versioned protocol changes |
| Release/update source | `https://systemhelper.010124.xyz` service endpoints (`/version.properties`, `/releases/latest.json`, `/changelog/CHANGELOG-<lang>.md`, `/releases`, `/issues`) | Keep separate from upstream attribution; see [`../service-endpoints.md`](../service-endpoints.md) |
| Runtime project URLs | Docs origin, project page, issue/PR links, VS Code/JetBrains/plugin pages, catalog and font asset URLs use `systemhelper.010124.xyz` | Replace upstream project addresses; keep third-party dependency, license, font-source, and plugin-publisher URLs |
| Catalog endpoints | Signed Ace font and codegen model catalogs fetch from `systemhelper.010124.xyz/assets/...`; artifact URLs are rewritten after signature verification | Preserve signature trust identity (`SuperMonster003/AutoJs6-Shared-Assets`) and verification over original bytes |
| Plugin Center endpoints | Official index, community index, and APK Builder compatibility matrix use `systemhelper.010124.xyz/plugins/...`; generic third-party plugin GitHub repositories remain supported | Remote index entries keep their publishers' package URLs |
| Network security policy | Main and debug policies allow cleartext for `systemhelper.010124.xyz`; `githubusercontent.com` remains HTTPS-only; offline docs use `offline-docs.systemhelper.local` | Keep policies in sync; device tests assert the same hosts |
| Shipped docs/changelogs | Localized changelogs and sample scripts use SystemHelper branding and project URLs; historical Auto.js 4/Pro references and `autojs6-companion`/`org.autojs.autojs6` identifiers remain where they are compatibility or third-party context | Do not rewrite archived protocol snapshots or legal attribution |
| Build verification | The previous local `:app:assembleAppDebug` run was killed when the Gradle daemon ran out of memory during KSP; no full APK build has completed yet | Re-run with lower daemon memory, then inspect the APK identity and signer |

## Module and dependency inventory

The module list is declared in [`settings.gradle.kts`](../../settings.gradle.kts):

| Group | Count | Contents |
| --- | --- | --- |
| Application | 1 | `:app`, with `app` and `inrt` product flavors |
| Included build | 1 | `build-logic` convention plugins and version helpers |
| `modules` | 11 | `apk-signer`, `apk-verifier`, `apk-parser`, `android-axml`, `android-arsc-editor`, `color-picker`, `material-dialogs`, `material-date-time-picker`, `expandable-layout`, `expandable-recyclerview`, `recyclerview-flexibledivider` |
| `libs` | 14 | Vendored runtime libraries (Android Job, APK parser, OpenCV, AndroidTerm, Spackle/assertion/Locale SDK, Markwon, root shell, R8 compiler API) |
| `plugin-api` | 52 | Protocol and capability contracts consumed by the host and external plugins |
| `plugins` | 3 | `apk-builder-template`, `apk-builder-template-impl`, `file-inspector` |
| Test apps | 12 | 11 protocol conformance apps plus the codegen fixture |

Dependencies are resolved from the versions catalog and the vendored `libs`
projects; there is no dependency on an upstream AutoJs6 binary or AAR. The
`plugin-api` modules define contracts only. Plugin Center catalog entries remain
external packages unless they have passed source, license, dependency, and ABI
review.

## License obligations

- The repository is licensed under MPL-2.0 ([`LICENSE`](../../LICENSE)).
  Modified MPL-covered files stay under MPL-2.0, and source-file copyright and
  license notices must not be removed.
- SystemHelper is a downstream application derived from AutoJs6, which derives
  from Auto.js. Lineage and attribution are recorded in
  [`README.md`](README.md); do not present inherited code as newly authored.
- Archived protocol snapshots retain their original notices and attribution.
  They are archival copies, not replacements for the working specifications.
- Vendored libraries and embedded plugins keep their own license files and
  notices. `plugins/file-inspector` is adapted MPL-2.0 source; see its
  [`LICENSE`](../../plugins/file-inspector/LICENSE) and the provenance note in
  [`README.md`](README.md).
- Third-party Plugin Center entries are not vendored by this repository. Their
  licenses and dependencies must be reviewed before any source is embedded.

## Preserve

- The repository license, source-file copyright notices, and each vendored
  component's license and provenance notice.
- Versioned protocol snapshots in [`../upstream-protocol/`](../upstream-protocol/),
  without silently rewriting the archived copies.
- Protocol and plugin identifiers used by installed plugins, AIDL services,
  manifests, settings transfers, or other compatibility consumers.
- The source and license inventory for Plugin Center entries in
  [`../plugins/source-inventory.json`](../plugins/source-inventory.json).
- Upstream history where it explains source lineage; identify it as history or
  attribution rather than presenting it as SystemHelper's current identity.

## Clean or migrate

- Replace inherited logos, release badges, issue links, and introductory copy in
  the generated README with SystemHelper-owned project information.
- Keep upstream lineage explicit and link to the archived source/protocol notes;
  do not imply that inherited code was newly authored.
- Avoid broad package-name substitutions. Migrate classes only alongside their
  manifest entries, resource references, AIDL consumers, tests, and compatibility
  documentation.
- Review signing ownership separately. Do not rotate a release key without
  confirming how existing installations will receive updates.
- Keep third-party Plugin Center entries external unless their implementation,
  license, dependencies, and runtime behavior have been reviewed and vendored.

## Verification

Run these checks after changing identity, protocol, or module boundaries:

```bash
# Protocol archive/index consistency (add --check-snapshots to require
# byte-identical copies of docs/dev; snapshots may intentionally drift later)
python3 tools/upstream-protocol/verify-index.py --check-snapshots

# Targeted JVM tests for the migrated capability
./gradlew :app:testAppDebugUnitTest

# Production APK and packaged identity
./gradlew :app:assembleAppDebug
aapt2 dump badging app/build/outputs/apk/app/debug/app-app-debug.apk | head
```

Release APKs are additionally checked with `apksigner verify --print-certs`
against the authorized SystemHelper certificate fingerprint. The Android CI
workflow performs the packaged application-ID and signer checks before
publishing. Device installation, launch, and instrumentation checks require an
emulator or connected device and are recorded separately when available.

## Checkpoint order

1. Keep this inventory and the protocol archive current with each migration.
2. Make SystemHelper the primary identity in generated, localized project
   documentation while retaining required upstream attribution.
3. Extract cohesive runtime capabilities behind stable local module contracts.
4. Migrate internal namespaces only after the relevant extraction and
   compatibility tests are in place.
5. Verify the packaged application ID, install/launch path, protocol
   compatibility, targeted tests, and release artifacts in CI.
