# Drawer

A bottom sheet with a grab handle. It comes up like `<sakuga-sheet side="bottom">`. Drag the handle or the title down: the panel follows on a stiff spring and stretches with its speed, and resists above the top. Let go past a third of its height, or flick it, and it carries on off the bottom with that speed and speed lines; otherwise it springs back with puffs and wobble marks.

## Use it

Needs `_pos.js`, `dialog.js`, `sheet.js`, then `drawer.js`.

```html
<sakuga-drawer heading="Daily budget" description="How much can you spend today?">
  <sakuga-button slot="trigger" variant="secondary">Open drawer</sakuga-button>
  …
</sakuga-drawer>
```

- Close: the handle is a real button ("Close"), plus Escape, the backdrop, or `data-close`. `close` gives `"dismiss"` for a drag or handle tap.
- **Dragging only starts on the handle and title strip** (`touch-action: none` there), so the body still scrolls on touch.
- **CSS:** `--sk-drawer-width` (560px, centred on wide screens). Same API as the dialog.
