# Textarea

A text box that grows with its text and kicks up dust from the caret on every key, like sakuga-input. With `maxlength` a counter sits under it: it squashes harder as it nears the limit, and at the limit turns pink, jolts and ビリビリ crackles once.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/textarea.js"></script>
<sakuga-textarea name="bio" label="Bio" maxlength="160" rows="3" placeholder="Say something"></sakuga-textarea>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `label` | accessible name (else a `<label for>` is used) |
| `value, placeholder` | like a textarea's |
| `rows` | minimum height in lines (3) |
| `maxlength` | shows the counter |
| `strings` | JSON words, see below |
| `required, disabled` | form validation / off |

`value` (get/set). Events: `input`, `change`. CSS: `--sk-textarea-width` (320px), `::part(textarea)`, `::part(counter)`.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Text |
| `required` | Please fill this in. |

```html
<sakuga-textarea strings='{"label":"Mô tả","required":"Hãy nhập mô tả."}'></sakuga-textarea>
```
