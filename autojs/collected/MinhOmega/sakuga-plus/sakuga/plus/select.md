# Select

A button that opens a listbox of its `<option>`s. Arrows, Home/End, PageUp/PageDown and typeahead move; Enter/Space/Tab pick, Escape closes. The pick lands on the button with a squash, wedges and ポチッ.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/select.js"></script>
<sakuga-select name="size" label="Size" placeholder="Pick a size"><option value="s">Small</option><option value="m" selected>Medium</option><option value="x" disabled>XL</option></sakuga-select>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `label` | accessible name |
| `value` | the chosen option's value |
| `placeholder` | shown with nothing chosen |
| `strings` | JSON words, see below |
| `required, disabled` | form validation / off |

`value`, `selectedText`. Events: `change`, `input`. Options are read once, when it is first connected. The list opens upward when there is no room below. CSS: `--sk-select-width` (230px), `::part(trigger)`, `::part(listbox)`.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label` and `placeholder` attributes still win over the strings.

| key | default |
|---|---|
| `label` | Choose |
| `placeholder` | Choose… |
| `required` | Please pick one. |

```html
<sakuga-select strings='{"placeholder":"Chọn một","required":"Hãy chọn một mục."}'>…</sakuga-select>
```
