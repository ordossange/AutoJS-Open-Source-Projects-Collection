# Portable lighting — technical handover

Checkpoint: 17 November 2026. Version `portable-v1.4.1-github`.

## Entry point and hosting

Repository: https://github.com/judasshuffle/darkride-portable-lighting

```js
Script.load("https://raw.githubusercontent.com/judasshuffle/darkride-portable-lighting/main/Portable-Lights.js");
```

The launcher includes the core/controller relative to its own URL. For the raw
GitHub main-branch entry point, menu HTML and sidebar SVG resolve to the Pages
site because raw HTML's MIME type is not suitable for the native Web window.
Launching directly from the Pages script URL or the local folder also works via
relative paths. The raw-main and Pages sources should be deployed together.

## Current feature set

- Two optional rings/ellipses, equal-arc fixture spacing, 1–16 lights per ring.
- Fixed avatar-start origin/yaw, independent dimensions/heights/stagger, master
  parent, static/sweep/continuous 360-degree orbit and full floor-to-ceiling tilt.
- Local temporary numbered preview markers, removed on Build/Cancel/close,
  with a short expiry fallback. No permanent truss/cone/mist geometry.
- One uploaded ATP entity-server controller per rig. Reconcile by ring/index,
  reuse IDs and remove only this rig's surplus tagged lights. Scoped Remove
  refuses locked/unmanaged descendants. Existing unrelated rigs/zones untouched.
- Delayed activation with bounded retries and native heartbeat/script-status
  verification. New lights have complete static properties, not zero-power
  pending placeholders. Persistent controller failure is reported explicitly.
- Independent RIGS desk, navy/mint/pink theme, on-screen controls and selected
  MIDI input. Hardware pickup and per-control Auto; separate ring/both targets.
- Brightness 0–32x with squared curve, default maximum intensity 96, cap 512.
  Manual power is not attenuated by music; Auto retains its original envelope.
- Eight editable palette slots; Disco, Neon, Warm theatre; three distribution
  modes; hold/smooth cycling; knob 3 shifts palette assignments. Older presets
  without palette fields keep legacy ring colours until explicitly opted in.
- Velocity-sensitive colour pad cues, no strobing. Optional existing selected
  local Shufflizer feature feed; no audio capture or player installation.
- Ten local rig presets with palette, JSON export/import, load here/original,
  blackout, motion pause and explicit master move.

## Files

- `Portable-Core.js`: shared schema, compact metadata, geometry, palette defaults.
- `Portable-Lights.js`: local launcher/desk bridge, previews, reconcile/upload,
  input routing, presets, control leases and safe cleanup.
- `Portable-Controller.js`: factory embedded into immutable ATP source with rig
  IDs and config; no runtime sibling dependency on the entity-script server.
- `Portable-Desk.html`, `.css`, `-ui.js`, `.svg`: menu and icon.
- `test-portable.cjs`, `test-palettes.cjs`: actual launcher/controller in native
  mocks. `test-browser.*`: actual frontend with a mock EventBridge in Edge.

## Verified and remaining checks

Owner reported that the portable rig was working after the activation repair;
subsequent feedback drove colour saturation, brightness and palette improvements.
Automated tests cover lifecycle, rollback (including async close), unmanaged-child
protection, sender/packet validation, geometry, all tilt poles, pause/blackout,
manual music override, palette distributions, disabled swatches, cycle/hold,
presets/export and old-format migration. Browser checks cover 540px and 390px.

Do not confuse those tests with a complete live validation of the latest revision.
Remote launcher/assets can be downloaded and checked independently; actual
network-loaded native UI and first Build still need viewer validation. Do not
silently create a test rig in somebody's live domain to validate publication.

## Operational cautions

- Keep runtime files together. Do not load the controller factory by itself.
- After restarting the viewer, select an existing rig and Update to rebind its
  new session, rather than creating a duplicate rig.
- Closing the desk tool does not remove built domain rigs. Live inputs expire to
  the last built definition; blackout/pause intentionally latch until released.
- A saved Library preset is not a world snapshot. Build stores the standalone
  default; Save stores the current draft and controls locally.
- MIDI is viewer-local. A second lighting tool listening to the same input can
  also react; the user chooses whether to disable that other input.
- Never automatically reset MIDI devices. No MIDI output or driver changes.
- Beam size is referenced at 6m, not a model-fitted floor footprint. Preview does
  not ray-validate building geometry. Bright surrounding lighting can wash colours.
- Palette cycling changes colour, not intensity, and is independent of movement
  pause. Orbit is always full pan; sweep spread is for Sweep mode.
- Do not delete ATP mappings automatically; immutable versions may be in use.
- Domain edit/rez/upload permissions and an entity-script server are required.

Private local investigation notes are intentionally excluded from publication.
See [README](./README.md) for complete usage and controls.
