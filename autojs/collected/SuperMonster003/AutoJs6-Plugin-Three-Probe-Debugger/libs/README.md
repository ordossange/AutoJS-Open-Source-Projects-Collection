# Staged binary artifacts

This directory holds the exact, hash-locked binary artifacts the plugin consumes. Gradle never resolves
them from sibling repositories or from `mavenLocal()`: `app/build.gradle.kts` reads `../locks/host-api-aars.lock`
and fails configuration when a staged file is missing, listed with an invalid digest or different from its locked
SHA-256.

## Host contract AARs (lock `../locks/host-api-aars.lock`)

Release artifacts of the AutoJs6 host, consumed with `implementation` because the plugin runs in its own
process and needs the AIDL stubs and constants at run time.

| File | Host module | Content | SHA-256 |
| --- | --- | --- | --- |
| `common-plugin-api.aar` | `plugin-api/common-plugin-api` | `PluginInfo`, `IPluginInfoProvider`, `PluginActions`, `PluginCapabilityKeys`, `AutoJs6HostSettingsContract`, `PluginSettingsTransferProvider` | `9849b15091dcb255cd1c47140790081eebc074aec2e3e9b28c18f12bf9ef4a6a` |
| `debug-adapter-api.aar` | `plugin-api/debug-adapter-api` | `IDebugAdapterPlugin`, `IDebugAdapterSession`, `IDebugAdapterCallback`, `IDebugHostBroker`, `IDebugHostCallback`, `IDebugHostEventSink`, `DebugAdapterContract`, `DebugAdapterActions`, `DebugAdapterIds`, `DebugAdapterCapabilityKeys`, `DebugAdapterFields` | `d15c7be4a41272251fedeff0d1517d8f9b95b8bf2778676004fc001bffc73053` |

Provenance:

- `common-plugin-api.aar` (63,915 B, 2026-11-13, roadmap P0.4) is the 1.1.1 release build of host commit `1676e7489d`
  (unsigned), byte for byte the copy 3-Slate Studio, 3-Paper PDF and 3-Tally Sheet stage.
- `debug-adapter-api.aar` (45,170 B, 2026-11-16) is the contract version 1 release build of host commit `492836cb8`
  (unsigned), the module as of `ae14462aa`: the batch 8 additions `tunnelPeerAddress` / feature `tunnel_peer_address`
  (Q137 A, T179, host `7d6953a58`) and the continue reason `ui_thread_kept_running` (Q143 B, T178, host `ae14462aa`) on
  top of the batch 6 additions `sourceName` / feature `source_names` (Q104 B) and `nodeChildTargets` / feature
  `node_child_targets` (Q99 B), optional fields and values that keep `contractVersion` 1 (T127). The previous copy
  (45,041 B, 2026-11-15, host `8d0c9a19e6`) had only the batch 6 additions. The first copy (44,911 B, host `88bdf671f4`, roadmap P2.1, decision T40) replaced the provisional appendix B AIDL copy the
  app module carried since P0.4. The host documents the contract in `docs/dev/debug-adapter-protocol-v1.md`. The plugin
  requires host build 6641 (`DebugAdapterIds.REQUIRED_HOST_VERSION_CODE`), the first one that carries this contract;
  with a 6641 build from before the additions it keeps the version 1 behaviour (display-name match, no Node.js
  children, no relay admission for the computer of a tunnel session, every UI thread continue reported as a
  timeout).

To update: assemble `:plugin-api:<module>:assembleRelease` in the host, copy the AAR here, record its
lowercase SHA-256 in the lock and in this table, and run `py .python\generate_third_party_notices.py`.

Do not commit locally assembled debug AARs or rename debug outputs to bypass this policy.
