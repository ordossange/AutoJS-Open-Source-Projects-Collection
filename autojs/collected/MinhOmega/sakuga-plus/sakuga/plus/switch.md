# Switch

A switch drawn in CSS and springs (not the 500KB painted toggle). On: the knob smears across stretched by its speed, the track floods behind it a beat later, a splash crown and カチッ on the landing. Off: it skids back with speed lines and a puff.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/switch.js"></script>
<sakuga-switch name="wifi" checked>Wi-Fi</sakuga-switch>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form when on |
| `value` | what is sent (on) |
| `checked` | on |
| `label` | accessible name if there is no slotted text |
| `strings` | JSON words, see below |
| `required` | must be on |
| `disabled` |  |

`checked`. Events: `input`, `change`. Real `<button role="switch">`; Space/Enter flip it.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `required` | Turn this on to continue. |

```html
<sakuga-switch required strings='{"required":"Hãy bật mục này."}'>Đồng ý</sakuga-switch>
```
