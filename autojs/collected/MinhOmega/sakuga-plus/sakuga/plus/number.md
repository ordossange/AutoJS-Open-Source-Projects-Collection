# Number

A number field between − and +. Each step rolls the counter like an odometer; holding a button repeats, faster the longer it is held; pushing past min/max jolts the field sideways with ガタッ. Keys: ArrowUp/Down, PageUp/Down (×10), Home/End; typed numbers are clamped and snapped to the step on Enter or blur.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/number.js"></script>
<sakuga-number name="qty" value="1" min="0" max="99" step="1" label="Quantity"></sakuga-number>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `value, min, max, step` | like `<input type=number>` |
| `label` | accessible name |
| `strings` | JSON words, see below |
| `required, disabled` |  |

`value` (string), `valueAsNumber`. Events: `input` (each step), `change`. CSS: `--sk-number-width` (80px, the middle).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Number |
| `dec` | Decrease |
| `inc` | Increase |
| `required` | Please enter a number. |

```html
<sakuga-number strings='{"dec":"Giảm","inc":"Tăng"}'></sakuga-number>
```
