# Dropdown Menu

A button that opens a menu. The menu pops out of the button squashed and stretches to size, the items pop in one after another, and choosing one lands ポチッ beside the menu with wedges off the item. Checkbox and radio items spring their tick in and stay open.

## Use it

Needs `_pos.js`, `_menu.js`, then `dropdown-menu.js`. Load `/sakuga/plus/icon.js` first for the icons (✓ › ▾ glyphs otherwise). **Close every tag** (an unclosed `<option>` swallows the `<hr>` after it).

```html
<sakuga-dropdown-menu text="My account">
  <optgroup label="Account"><option value="profile" shortcut="⇧⌘P">Profile</option><option>Billing</option></optgroup>
  <hr>
  <option type="checkbox" value="status" checked>Show status bar</option>
  <option type="radio" name="feed" value="hot" checked>Hot</option><option type="radio" name="feed" value="new">New</option>
  <menu label="Invite friends"><option>Email</option><option>Message</option></menu>
  <option disabled>API</option>
</sakuga-dropdown-menu>
```

```js
el.addEventListener('select', (e) => e.detail);   // { value, label, type: 'item' | 'checkbox' | 'radio', checked }
```

| markup | |
|---|---|
| `<option value shortcut icon disabled>` | an item (`value` defaults to its text; `icon` is a [SakugaIcons](icon.md) name, also on `<menu>`) |
| `type="checkbox" checked` / `type="radio" name checked` | toggles; the `checked` attribute is kept up to date on your `<option>` |
| `<hr>` | separator |
| `<optgroup label>` | labelled group |
| `<menu label>` | submenu |

| attribute | what it sets | default |
|---|---|---|
| `text` | the built-in button's label | Open |
| `side`, `align` | where the menu goes | bottom, start |

- **Keys:** Enter/Space/ArrowDown open on the first item, ArrowUp on the last; arrows, Home, End, typeahead (spaces allowed mid-word), ArrowRight/Left in and out of submenus, Escape closes and refocuses the button, Tab closes. Hover highlights and opens submenus.
- Put your own trigger in `slot="trigger"`. Events: `select`, `open`, `close`.
- Too tall for either side, it caps its height and scrolls.
