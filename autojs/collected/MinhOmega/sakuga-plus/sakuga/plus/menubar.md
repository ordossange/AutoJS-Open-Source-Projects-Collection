# Menubar

A row of menus like a desktop app's. The open menu's title turns ink and hops; its menu pops out squashed and stretches, items pop in, and choosing one lands ポチッ and wedges. Once a menu is open, hovering or arrowing to the next title swaps menus.

## Use it

Needs `_pos.js`, `_menu.js`, then `menubar.js`. Each top-level `<menu label>` is one menu, written like the dropdown menu's items.

```html
<sakuga-menubar label="Editor">
  <menu label="File"><option shortcut="⌘N">New window</option><hr><menu label="Share"><option>Email link</option></menu></menu>
  <menu label="Edit"><option shortcut="⌘Z">Undo</option></menu>
</sakuga-menubar>
```

```js
el.addEventListener('select', (e) => e.detail);   // { value, label, type, checked, menu: 'File' }
```

- `role="menubar"` with roving tabindex: Tab reaches one title. Left/Right move along the bar (wrapping, and swapping the open menu), Home/End, Down/Enter/Space open on the first item, Up on the last; inside a menu, Left/Right at the top level move to the neighbouring menu. Escape closes and refocuses the title.
- It wraps onto two lines on narrow screens.
