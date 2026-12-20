# Sheet

A modal side panel flung in from its edge on a spring. It stretches along the way it moves while fast, and lands with サッ, wedges, a blast of speed lines and dust shoved out ahead of it, then settles. Closing slides it back out with speed lines.

## Use it

Needs `_pos.js`, `dialog.js`, then `sheet.js`.

```html
<sakuga-sheet side="right" heading="Filters" description="Narrow down the feed.">
  <sakuga-button slot="trigger" variant="secondary">Filters</sakuga-button>
  …
  <sakuga-button slot="footer" variant="secondary" data-close="apply">Apply</sakuga-button>
</sakuga-sheet>
```

| attribute | what it sets | default |
|---|---|---|
| `side` | `right`, `left`, `top`, `bottom` (can change between openings) | right |

- It *is* a `<sakuga-dialog>`: same slots, `data-close`, Escape, backdrop click, focus wrap and restore, `open`/`close` events, parts.
- **CSS:** `--sk-sheet-size` (380px, width of a left/right sheet). Top/bottom sheets are full width and up to 85vh tall; the panel scrolls.
