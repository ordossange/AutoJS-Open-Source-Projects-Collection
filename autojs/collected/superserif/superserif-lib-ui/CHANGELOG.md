# Changelog

## 0.1.1 — 2026-08-28

- Select, Menu and Curve preset dropdowns no longer get clipped by the panel: they are pinned to the trigger, flip above it when there is no room below, and shrink to fit the window.
- Curve presets `snap` `cubic-bezier(0.75, 0, 0, 1)` and `snapSoft` `cubic-bezier(0.625, 0.05, 0, 1)`.
- README: install from GitHub is the primary path (the package is not on npm), links point at v0.1.1.

- **Range**: two-thumb slider for `[lo, hi]` pairs — `panel.addRange(obj, 'band', { min, max, step, unit, inline })`. Drag grabs the nearest thumb (they never cross), both readout numbers scrub and type, arrows / Home / End on each thumb. `panel.add()` infers it from a two-number array plus `{ min, max }`.
- Slider: inline layout refined to the Figma spec — thin rail, square thumb, tighter label-to-track spacing. `showRange` (the editable "/ max") is now opt-in for inline sliders instead of always on.
- Panel: collapsed state clips the body cleanly (no card edge showing); `setTransport({ action })` adds a caption-size text action on the footer right (60% → 100% opacity on hover).
- Starter: Pad 2D leaves the default modules (still in "Add module"); Randomize in the footer; a `window` range slider clips the traces' span.
- Select with `preview`: the menu no longer gets cut under the trigger or hidden behind the folders that follow. The row label keeps its text in `.ssui-row__label-text` (the ellipsis lives there), so a stacked label no longer clips what it hosts; a row or preset bar with an open dropdown sits at `--ssui-z-popover` above its neighbours. `label(text)` no longer wipes the select trigger or curve header out of the label.
- Preset bar: the pick and ⋯ menus are pinned to their trigger like the other dropdowns, so they flip above and stay whole when the bar is the last row of a scrolling panel.
- `playground/dev-select.html`: every dropdown in the spots that used to clip (preview select on top, select / curve last in a folder, folded folder, preset bar pinned and in the body); `?float=light|dark` for a floating panel.

## 0.1.0 — 2026-08-28

First release. Rework of `superserif-custom-ui` into an importable library.

- Panel, Folder (grid layout, rename, context menu, solo, reorder), Number, Slider (inline, editable max), Knob (stack), Pad 2D, Pads, Toggle, Select (+ preview), Color, Text, Button, Menu, Curve, Monitor, Mixer, Presets, Transport, fps readout.
- Tokens on `.ssui-panel`, `@layer ssui.*`, light / dark / auto with `@property` crossfade, unlayered `revert-layer` shield.
- Builds: ESM (`index`, `auto`), IIFE (`SSUI`), `ssui.css`, types.
