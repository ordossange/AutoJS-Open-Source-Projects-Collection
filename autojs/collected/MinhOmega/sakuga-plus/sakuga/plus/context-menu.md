# Context Menu

Right-click the area (long-press on touch, or the menu key / Shift+F10 when it has focus) and a menu pops out of the pointer, squashed then stretched, items popping in; choosing one lands ポチッ and wedges.

## Use it

Needs `_pos.js`, `_menu.js`, then `context-menu.js`. The area is whatever you put inside; the items go in a `<menu>` child, written like the dropdown menu's.

```html
<sakuga-context-menu>
  <div class="box">Right-click here</div>
  <menu><option shortcut="⌘[">Back</option><option disabled>Forward</option><hr><option type="checkbox" checked>Show bookmarks</option></menu>
</sakuga-context-menu>
```

| attribute | what it sets | default |
|---|---|---|
| `label` | the area's accessible name | Context menu area. Press Shift+F10 for options |

- The area is focusable. Opened from the keyboard, focus goes to the first item; Escape returns it to the area.
- Events: `select` ({ value, label, type, checked }), `open`, `close`.
- Long-press: 520 ms without moving more than 10px. It turns off text selection and the iOS callout in the area.
