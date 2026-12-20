# Toggle group

A row of `<sakuga-toggle-button>`s acting as one control. `type="single"` keeps one pressed; `type="multiple"` any set. It is one tab stop (roving tabindex, WAI-ARIA toolbar pattern): Tab lands on the last-focused, else the first pressed, else the first toggle; arrows and Home/End move; Space/Enter press.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/toggle-group.js"></script>
<sakuga-toggle-group name="ship" type="single" label="Delivery"><sakuga-toggle-button value="meet" pressed>Meet up</sakuga-toggle-button><sakuga-toggle-button value="post">Ship</sakuga-toggle-button></sakuga-toggle-group>
```

| attribute | what it does |
|---|---|
| `name` | one form entry per pressed toggle |
| `type` | `single` (default) or `multiple` |
| `label` | group name |
| `strings` | JSON words, see below |
| `required` | at least one |
| `disabled` | disables every toggle |

`value`: a string (single) or array (multiple); set it with either. Events: `change` (the toggles' own change events are stopped at the group).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Options |
| `required` | Pick one. |

```html
<sakuga-toggle-group strings='{"label":"Tuỳ chọn","required":"Chọn một."}'>…</sakuga-toggle-group>
```
