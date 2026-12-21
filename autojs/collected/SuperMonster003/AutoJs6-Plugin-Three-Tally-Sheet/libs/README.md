# Staged binary artifacts

This directory holds the exact, hash-locked binary artifacts the plugin consumes. Gradle never resolves
them from sibling repositories or from `mavenLocal()`: `app/build.gradle.kts` reads `../locks/host-api-aars.lock`
and `poi-shaded.sha256` and fails configuration when a staged file is missing, listed with an invalid digest or
different from its locked SHA-256.

## Host contract AARs (lock `../locks/host-api-aars.lock`)

Release artifacts of the AutoJs6 host, consumed with `implementation` because the plugin runs in its own
process and needs the AIDL stubs and constants at run time.

| File | Host module | Content | SHA-256 |
| --- | --- | --- | --- |
| `common-plugin-api.aar` | `plugin-api/common-plugin-api` | `PluginInfo`, `IPluginInfoProvider`, `PluginActions`, `PluginCapabilityKeys`, `AutoJs6HostSettingsContract`, `PluginSettingsTransferProvider` | `9849b15091dcb255cd1c47140790081eebc074aec2e3e9b28c18f12bf9ef4a6a` |
| `explorer-action-api.aar` | `plugin-api/explorer-action-api` | `IExplorerActionPlugin` and the file manager action contract (protocol version 28) | `d387e72888214898dde23105fa0ae86d723a77dffe739ac5925c744268d87b87` |
| `xlsx-api.aar` | `plugin-api/xlsx-api` | `IXlsxPlugin`, `IXlsxWorkbook`, `IXlsxWriter`, `IXlsxRowCallback`, `IXlsxProgressCallback`, `IXlsxViewerSession`, `IXlsxViewerCallback`, `XlsxContract`, `XlsxIds`, `XlsxActions`, `XlsxCapabilityKeys`, `XlsxErrorCodes`, `XlsxWarningCodes`, `XlsxOps` | `8341dc759f893bb4d77172b737566970119084a94872140f6583ad33e167f686` |

Provenance (2026-11-12, roadmap P0.2):

- `common-plugin-api.aar` (63,915 B) is the 1.1.1 release build of host commit `1676e7489d` (unsigned), byte for
  byte the copy 3-Slate Studio and 3-Paper PDF stage.
- `explorer-action-api.aar` (67,325 B) is the protocol version 28 release build of host commit `e0eda70330`, byte for
  byte the copy AutoJs4 Runtime 1.1.0 and 3-Paper PDF stage.
- `xlsx-api.aar` (54,607 B) is the contract version 1 release build of host commit `4e414bd68c` (module from roadmap
  P1.1 `4b80cba7ed`, host binding P1.2 `1c42ddfbf3`, packaged app entry and viewer column specs `2722172354`, roadmap
  Q20 (b), Q21, layout keys of `writeRows` `f2507304c9`, Q22 (b), writer `addSheet` key `header` `8a105b46b0`,
  Q12 (b), viewer selection modes, merge `outputPassword` and viewer take-over `4e414bd68c`, Q35 (a), Q31 (c),
  Q36 (b), D111 - D114), handed over by the host cards tally-p1-script, tally-p1-explorer (2026-11-12),
  tally-host-facade and tally-host-contract (2026-11-13). Against the first staged build of `1c42ddfbf3` it only adds
  `XlsxActions.PACKAGED_SERVICE_ACTION`, `PACKAGED_PERMISSION`, `PACKAGED_VIEWER_ACTIVITY_ACTION`,
  `XlsxContract.KEY_COLUMN_SPECS`, `WRITE_LAYOUT_KEYS` and `WRITTEN_COLUMNS`; the `8a105b46b0` build only changes the
  KDoc of `KEY_HEADER` / `KEY_HEADER_NAMES` and the comment of `IXlsxWriter.addSheet`; the `4e414bd68c` build only adds
  `XlsxContract.SELECTABLE_ROW`, `SELECTABLE_CELL`, `SELECTABLE_NONE`, `SELECTABLES`, `KEY_OUTPUT_PASSWORD`,
  `KEY_REPLACE_TOKEN` and `FEATURE_VIEWER_REPLACE` (also in `FEATURES`). The AIDL signatures are unchanged. The
  AAR does not embed `common-plugin-api` (`PluginInfo` lives there), so both are staged. The Maven coordinate
  `io.github.supermonster003:autojs6-xlsx-api:1.0.0` is reserved but not published yet.
- Since 2026-11-18 (roadmap P6.1 / P6.2) `xlsx-api.aar` (61,177 B) is the contract version 2
  release build of host commit `25b62ebdf` (built by the host card tally-p6-contract, staged by tally-p6-spike):
  `CONTRACT_VERSION` and `MAX_CONTRACT_VERSION` 2 (`MIN_CONTRACT_VERSION` stays 1), `FORMAT_ODS`, the feature bits `fill`, `renderImage`,
  `charts`, `writerCharts` and `odsEncryption`, the operations of filling, rendering to images and charts, their keys,
  closed sets and limits, `XlsxWarningCodes`, and AIDL methods appended at the end only (`IXlsxWorkbook.addChart`,
  `getCharts`, `removeChart`, `updateChart`, `planRenderImage`, `renderImage`; `IXlsxWriter.addChart`), so the
  transaction codes of contract 1 are unchanged (roadmap D243). The plugin keeps reporting the baseline contract
  version 1 with maximum 2 and answers the new methods `UNSUPPORTED: NOT_IMPLEMENTED: <op>` until their roadmap items
  (D266).

To update: assemble `:plugin-api:<module>:assembleRelease` in the host, copy the AAR here, record its
lowercase SHA-256 in the lock and in this table, and run `py .python\generate_third_party_notices.py`.

## Apache POI (digest `poi-shaded.sha256`)

`poi-shaded-5.5.1.jar` is Apache POI 5.5.1 with XMLBeans, Apache Commons, log4j-api, SparseBitSet, curvesapi and the
Aalto XML StAX implementation merged into one jar by the `poi-shaded` module (Shadow), with `javax.xml.stream`
relocated to `io.github.supermonster003.shaded.javax.xml.stream` (roadmap D26, D27, P0.1). Two classes are replaced
by the sources in `../poi-shaded/src/main/java` for Android: POI's `CleanerUtil` (no `MethodHandle.invokeExact`) and
commons-compress's `ZipArchiveEntry` (keeps the `FileTime` values itself on API 24 - 25, where `ZipEntry` lacks those
accessors). Its modules are locked in
`../locks/poi-shaded-modules.lock` and listed in `THIRD_PARTY_NOTICES.md`. The build is reproducible: CI runs
`gradlew :poi-shaded:verifyPoiShadedJar :poi-shaded:verifyPoiShadedModulesLock`, which rebuilds the jar and compares it
with this copy and its digest byte for byte, and
`py .python\verify_poi_shaded.py` checks that no reference to `javax.xml.stream` is left.

To update: change the versions in `gradle/libs.versions.toml`, run
`gradlew :poi-shaded:writePoiShadedModulesLock :poi-shaded:updatePoiShadedJar` (it copies the jar here and rewrites
`poi-shaded.sha256`), run `py .python\verify_poi_shaded.py` and `py .python\generate_third_party_notices.py`, and repeat the P0.1 spike.

## SODS (digest `sods-shaded.sha256`)

`sods-shaded-1.10.1.jar` (240,502 B) is SODS 1.10.1 (Unlicense, the ods engine of roadmap D233) built by the
`sods-shaded` module (Shadow): its references to `javax.xml.stream` are rewritten to
`io.github.supermonster003.shaded.javax.xml.stream`, the package `poi-shaded-5.5.1.jar` relocates the StAX API to, and
nothing else is merged, so the StAX API and the Aalto XML implementation come from the POI jar, which was not rebuilt
for it (roadmap D244, P6.2). Eleven SODS classes (`Cell`, `StylesParser`, `SettingsParser`, `OdsReader`, `OdfEncryption`,
`ColumnStyle`, `SheetParser`, `OdsWritter`, `Compressor`, `ConditionalFormat`, `StyleWriter`) are replaced by the
modified copies in `../sods-shaded/src/main/java`, and one class (`SodsBridge`, access to package-private parts for the
plugin) is added there, all compiled for Java 8 (roadmap Q146 (a), D273, D278). Its module is locked in `../locks/sods-shaded-modules.lock` and listed in
`THIRD_PARTY_NOTICES.md`. CI runs `gradlew :sods-shaded:verifySodsShadedJar :sods-shaded:verifySodsShadedModulesLock`,
and `py .python\verify_poi_shaded.py` also checks that this jar keeps no live `javax.xml.stream` reference, ships no
`javax` class and no class of the POI jar, and that every relocated StAX class it uses is in the POI jar.

To update (after changing `sods` in `gradle/libs.versions.toml` or a replacement class): run
`gradlew :sods-shaded:writeSodsShadedModulesLock :sods-shaded:updateSodsShadedJar` (it replaces the jar here and
rewrites `sods-shaded.sha256`), run `py .python\verify_poi_shaded.py` and `py .python\generate_third_party_notices.py`,
and repeat the P6.2 spike (`.python/run_poi_spike.py --only` with the `sods*` items).

Do not commit locally assembled debug AARs or rename debug outputs to bypass this policy.
