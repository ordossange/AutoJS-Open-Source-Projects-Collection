# 📌 Pinstick

**Pin any section of a page so it stays on screen while you scroll.**

Reading a long design doc or spec and keep scrolling back up to check the
pipeline diagram, the legend, the key table? Pinstick lets you select that part
once — it floats in a draggable mini-window for the rest of the read.

```
┌─ <div> pinned ──────────────── ✕ ┐
│ [Bank alerts] → [Parse] → [Enrich]│
│ → [Rewards engine] → [Audit] …    │
└───────────────────────────────────┘   ← stays fixed while you scroll
```

Two ways to use it:

| | What | For |
|---|---|---|
| **Extension** | Chrome/Edge (MV3) extension — press `Alt+Shift+P`, click any section, done | Reading *other people's* pages |
| **Library** | Framework-agnostic ES module (`pinstick`) | Your own docs/sites — mark sections with `data-pinstick` |

## Extension (manual install)

1. Build the content script once: `cd extension && node build.mjs`
2. Open `chrome://extensions` → enable **Developer mode**
3. **Load unpacked** → select the `extension/` folder
4. On any page: `Alt+Shift+P` (or the toolbar popup) → hover → click to pin

The pinned clone is a live DOM snapshot with computed styles inlined, so it
keeps the original look even on sites with heavy CSS. Drag by its header,
double-click to minimize, `✕` to unpin.

## Library

```html
<script type="module">
  import { auto } from 'pinstick';

  // Zero-config: every [data-pinstick] element gets a hover "📌 Pin" chip
  auto();
</script>

<article data-pinstick="Pipeline overview">
  ...the diagram readers should keep seeing...
</article>
```

Or drive it yourself:

```js
import { pin, unpinAll, startPicker } from 'pinstick';

const handle = pin(document.querySelector('.pipeline'), {
  title: 'How it works',
  width: 720,
  scale: 0.9,          // shrink the clone
  position: { x: 24, y: 16 },
});

handle.setOpacity(0.5); // ghost it while reading
handle.close();

startPicker((el) => pin(el)); // custom pick-mode UI
unpinAll();
```

## How it works

- `clone.js` deep-clones the target and inlines every descendant's
  **computed styles**, so the copy renders correctly outside the page's CSS
  cascade (inside an isolated shadow root).
- The panel is `position: fixed`, which is what makes it survive scrolling.
- IDs are stripped from clones so they can't collide with the live DOM.

## Repo layout

```
packages/core/     # ESM library, zero dependencies
  src/clone.js     #   computed-style snapshot + faithful clone
  src/panel.js     #   floating panel chrome (drag, minimize, close)
  src/pin.js       #   pin()/unpin()/registry
  src/picker.js    #   hover-highlight pick mode
  src/auto.js      #   data-pinstick scan + chip injection
extension/         # MV3 wrapper (background, popup, commands)
examples/demo.html # long demo doc — serve repo root and open it
```

## Known limits

- Clones are snapshots: they don't live-update if the source changes.
- Canvas/WebGL contents and cross-origin iframes can't be cloned.
- Very large subtrees take ~100–300ms to style-snapshot.

MIT licensed. PRs welcome.
