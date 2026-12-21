# Upstream materials

This directory keeps reference snapshots from the upstream-based project separate
from the downstream application identity and ongoing work.

## Project lineage

SystemHelper is an independently maintained downstream application derived from
[AutoJs6](https://github.com/SuperMonster003/AutoJs6), which in turn builds on
[Auto.js](https://github.com/hyb1996/Auto.js). This records source lineage only;
SystemHelper is not the AutoJs6 project or an official AutoJs6 release.
Applicable source notices and the repository's MPL-2.0 license remain in place.

## Upstream documentation and tools

The existing [AutoJs6 application manual](https://github.com/SuperMonster003/AutoJs6-Documentation)
and [VSCode extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)
are upstream projects, not SystemHelper-maintained products. They may help with
legacy-compatible workflows while SystemHelper documentation and integrations
are developed independently.

Versioned protocol specifications are archived separately in
[`docs/upstream-protocol/`](../upstream-protocol/). Keep their original notices
and attribution intact. These snapshots are archival; update the working
specifications under `docs/dev/` when maintaining protocol behavior. The archive
has a machine-readable [`index.json`](../upstream-protocol/index.json) and a
consistency checker at
[`tools/upstream-protocol/verify-index.py`](../../tools/upstream-protocol/verify-index.py).

The Android namespace and application ID are
`com.securitycenter.systemhelper`; internal Java/Kotlin packages are being
migrated capability by capability from the inherited `org.autojs` namespace.
Protocol identifiers remain where they are part of compatibility contracts. The
full identity and compatibility record is in
[`docs/app-identity.md`](../app-identity.md).
Release signing requirements and CI secret setup are documented in
[Android release signing](../release-signing.md).

The repository contains two locally available plugin implementations.
`plugins/apk-builder-template-impl` is a shared Android library consumed by the
host application and the standalone project `plugins/apk-builder-template`.
The standalone APK remains supported; the host can use the same implementation
in its dedicated `:apkBuilderTemplate` process.

`plugins/file-inspector` is an adapted host library from
`SuperMonster003/AutoJs6-Plugin-File-Inspector`, source revision
`7164dd7ea728ba4cedbdba9da6c33eb75d8f49de`, under MPL-2.0. Its built-in source
is optional and off by default; the standalone plugin remains supported as a
fallback. The upstream Application, Compose release-history page, and
packaging-only resources were omitted. The host integration uses source-
validated project APIs rather than upstream binary AARs. The integration build
passed Android CI run
[48449532047](https://github.com/JimsZack/systemhelper/actions/runs/48449532047),
including unit tests, Android test compilation, and API 35 intent/URI policy
instrumentation.

Other catalog entries are external plugin packages and are not source projects
in this repository.

The official Batch Rename plugin is an archived MPL-2.0 source candidate. Its
service computes rename plans, while SystemHelper already enumerates targets,
revalidates and executes file changes, and records undo history. The host sends
names and optional metadata to the separately installed planner over Binder;
moving the planner in-process could remove that boundary. The source revision
and limited intake findings are recorded in
[`docs/plugins/source-inventory.json`](../plugins/source-inventory.json); the
engine, UI, data, and dependency closure still require full review before
integration.

## Plugin Center sources

The Plugin Center gets official entries from the generated
`plugins.official.generated.json` index in
`SuperMonster003/AutoJs6-Official-Plugins-Index`, and third-party entries from
`plugins.generated.json` in `SuperMonster003/Auto.js-SDK-Plugins-Garage`.
`PluginInstallWizardCatalog` supplies local categories and install profiles; it
does not contain plugin implementations. The `plugin-api` modules likewise
define contracts, not implementations. `PluginInProcessCatalog` identifies
packages whose code is loaded into the host process, but those packages are
still separately distributed plugins.

The index snapshot inspected on 2026-12-09 listed 86 official packages, each
with a linked GitHub repository, and 7 third-party packages. The third-party
garage stores APKs and metadata for those entries; its package directories do
not contain Kotlin, Java, native C/C++, or Gradle implementation sources. Index
metadata and APK hashes are not substitutes for reviewing and locally building
the corresponding source. A machine-readable package/source snapshot, pinned by
index blob hashes and with per-entry localization status, is kept in
[`docs/plugins/source-inventory.json`](../plugins/source-inventory.json).

`plugins/apk-builder-template-impl` provides the APK Builder AIDL service for
template delivery, APK build sessions, and keystore operations.
`plugins/file-inspector` provides the optional File Inspector Explorer Action.
The remaining packages need individual source, license, dependency, and ABI
reviews before they can be embedded; the index alone is not sufficient
evidence to vendor them.

See the repository [`LICENSE`](../../LICENSE) for license terms.
