# Search

A search box with a clear button and a ⌘K / Ctrl K hint. The shortcut focuses it from anywhere with focus lines closing in; typing throws dust; clearing (button or Escape) wipes it with a puff and シュッ. Enter fires `search`. The shortcut is skipped if another handler already took the key (e.g. a command palette) — set `shortcut=""` on one of them.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/search.js"></script>
<sakuga-search name="q" label="Search" placeholder="Search listings" shortcut="k"></sakuga-search>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `label, placeholder, value` |  |
| `shortcut` | letter used with ⌘/Ctrl (k); empty turns it off |
| `strings` | JSON words, see below |
| `required, disabled` |  |

`value`. Events: `input`, `change`, `search { value }`. The hint hides on touch-only screens. CSS: `--sk-search-width` (300px).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Search |
| `placeholder` | Search… |
| `clear` | Clear search |
| `ctrl` | Ctrl (the hint key name off Mac) |
| `required` | Type something to search. |

```html
<sakuga-search strings='{"placeholder":"Tìm món đồ…","clear":"Xoá"}'></sakuga-search>
```
