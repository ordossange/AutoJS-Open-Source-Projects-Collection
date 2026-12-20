# Reused work and engine constraints

The portable geometry, desk, palette, cookie and MIDI foundation is this
repository's `af2b051` / `0ead06e` work. The schema tag stays version 1 so existing
rigs and presets remain discoverable; the runtime release is `portable-v2-auto`.

[Auto-ScreenBridge.js](./Auto-ScreenBridge.js) and the foundation of
[Auto-Hall.js](./Auto-Hall.js) were copied from the working Dance Hall Auto Lights
checkpoint `675adbc54ab1466847386e2f9334825f8baca28e` in
`C:/Projects/darkride-shufflizer-lights`. That project extracted the measured
choreography from `C:/Projects/darkride-dance-hall-lights` and reused the screen
bridge from `C:/Projects/shuffle-player`. This convergence does not modify either
original project. Their existing uncommitted work was left alone.

The live Shufflizer assets were inspected before installation and still matched
the previous tested versions:

| Asset | SHA256 |
| --- | --- |
| dr-screen.js | 03a33e5c257a3fb9a89c782ad448af72727389ba6b28bf9925b100f497fe149c |
| dr-screen-entity.js | d21c7d5ed9512b5872f498df4c9598307345a641b90fa2d3207db71213694077 |
| music-features.js | c1310406fede30dec897539f36d4a830d5ed9040fe00c49a86721d401c84c782 |
| music-telemetry.js | 271ec0e04a56e90a4d3eb0880110be3fb612ca99959044280e515246d2d5ccc1 |

The existing analyser branches from the same media-element playback before the
personal gain node. The bridge validates telemetry and forwards it locally.
This project creates no audio element, stream request, library endpoint or player.

Native source inspection and actual DarkRide 1.1.4.4 testing established:

- A domain Light has no supported per-viewer property override. `editEntity`
  writes the domain; actual LOCAL-host entities are required. Local edits never
  enter the domain packet sender.
- `findEntities` excludes LOCAL entities, but `getChildrenIDs` includes them.
  Recovery uses Settings ID registries; reconciliation ignores only this rig's
  tagged local replacements and still protects foreign children.
- The WebAssembly JS loader rewrites literal `Script.resolvePath(...)` calls
  even inside source strings. Bundled code uses bracket lookup to avoid corrupt
  JSON-encoded sources.
- World scripts cannot launch regular scripts or access MIDI hardware. The
  regular one-time installer registers the trusted personal desk. It does not
  work around those world-script restrictions.
- A data URL must be assigned using the Web window's `setURL`; passing it into
  the constructor can treat it as a local file. The embedded desk uses an
  about:blank constructor followed by setURL.
- During domain departure, native APIs can already be revoked when unload runs.
  They may return undefined. Cleanup guards those returns and prevents the reused
  hall core from making final light edits after stop. Native teardown also
  clears that world's entities, callbacks and timers.

ATP journals and manifests use raw `atp:<hash>` download URLs; executable scripts
use immutable mapped .js URLs. Download callbacks report an object whose empty
`errorMessage` means success. Optional Window lifecycle hooks are guarded;
entity unload is always the normal cleanup path.
