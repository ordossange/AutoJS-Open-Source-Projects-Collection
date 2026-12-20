# Command

A ⌘K / Ctrl+K command palette. It opens like the dialog (squash, focus lines, バン). Every key you type kicks up a puff of dust (now and then a chip) from the caret, like `<sakuga-input>`. Results are grouped and filter as you type; when nothing matches the list goes quiet and シーン hangs over it. Enter fires an impact burst on the row with ポチッ and the palette shrinks away.

## Use it

Needs `_pos.js`, `dialog.js`, then `command.js`.

```html
<sakuga-command placeholder="Type a command or search…">
  <sakuga-button slot="trigger" variant="secondary">Search ⌘K</sakuga-button>
  <optgroup label="Suggestions">
    <option value="calendar" keywords="date schedule" shortcut="⌘C">Calendar</option>
  </optgroup>
  <option value="settings">Settings</option>
</sakuga-command>
```

```js
el.addEventListener('select', (e) => run(e.detail.value));   // { value, label }
el.addEventListener('query', (e) => e.detail.value);        // the text as you type
el.show(); el.close();
```

| attribute | what it sets | default |
|---|---|---|
| `placeholder` | the search box hint | Type a command or search… |
| `label` | the search box's accessible name | Search commands |
| `empty` | the empty-state text | No results found. |
| `hotkey` | the letter with ⌘/Ctrl; `none` turns it off | k |
| `heading` | the dialog's (hidden) name | Command palette |
| `loading` | shows a "Searching…" spinner row and holds back the empty state / シーン (also `el.loading = true`) | off |
| `loading-text` | the spinner row's text | Searching… |

## Async search

```js
el.addEventListener('query', async (e) => {            // e.detail.value: the text, on every keystroke; '' each time it opens
  const q = e.detail.value.trim();
  if (q.length < 2) return el.refresh();               // back to the child <option>s, filtered by the query
  el.loading = true;
  const r = await (await fetch(`/api/search?q=${encodeURIComponent(q)}`)).json();
  if (q !== el.query.trim()) return;                    // a newer keystroke won
  el.setItems([{ label: 'Posts', items: r.posts.map((p) => ({ value: 'p:' + p.id, label: p.title, icon: 'image' })) }], { filter: false });
  el.loading = false;                                   // no rows → empty state + シーン now
});
```

- `el.setItems(groups, { filter = true })`: `groups` is `[{ label?, items: [{ value, label, keywords?, shortcut?, icon? }] }]` (or a flat array of items). Empty groups are dropped. `filter: false` shows every row as given (already matched on the server) and keeps them while you type; `true` filters them by the query like child options.
- `el.refresh()`: rebuild from the child `<option>`s / `<optgroup>`s (after you change them, or to restore them).
- `el.query`: the current text. The `query` event fires before the built-in filter runs, so setting `loading` inside it keeps the list from flashing empty.
- Rows set with `setItems` stay until you replace them, including across openings; handle the `''` query on open if you want to reset.
- Child `<option>`s can also take `icon` (a SakugaIcons name).

- A real combobox (`aria-activedescendant`) over a listbox, in a modal `<dialog>`. ArrowUp/Down wrap, Ctrl+Home/End jump, Enter picks, Escape or the backdrop closes. The query resets each time it opens.
- Matching is a case-insensitive substring over the label and `keywords`.
- **CSS:** `--sk-command-width` (540px).
