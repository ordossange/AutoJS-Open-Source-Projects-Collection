# Field

Label, help text and error message around one control. When the control fires `invalid` (on submit or `checkValidity()`), the message drops in, the control shakes and ガーン lands by the label (only the first field of a failed submit gets the word); fixing the value clears it. Clicking the label focuses the control, and the label is handed to it as its accessible name (`label` attribute for sakuga controls, `aria-label` for native ones).

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/field.js"></script>
<sakuga-field label="Email" description="We never share it."><sakuga-input name="email" type="email"></sakuga-input></sakuga-field>
```

| attribute | what it does |
|---|---|
| `label` | the label |
| `description` | help text |
| `error` | a message to show; '' clears |
| `strings` | JSON words, see below |
| `block` | the control fills the field's width (sets width and the `--sk-*-width` vars on it) |

`error` (get/set), `control`. A pink `*` shows when the control has `required`. `::part(label|description|error)`.

Not form-associated itself; the control inside is.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `invalid` | Please check this. (only when the control gives no message of its own) |

```html
<sakuga-field label="Email" strings='{"invalid":"Kiểm tra lại."}'>…</sakuga-field>
```
