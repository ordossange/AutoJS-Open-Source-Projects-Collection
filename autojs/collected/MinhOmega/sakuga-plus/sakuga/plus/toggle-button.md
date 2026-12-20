# Toggle button

A button that stays pressed (`aria-pressed`). Press: it squashes and lands filled with wedges and ポチッ; press again: it pops back out with a puff. (Named `-button` so it never clashes with the painted switch `<sakuga-toggle>` in `/sakuga/toggle.js`.)

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/toggle-button.js"></script>
<sakuga-toggle-button name="bold" value="b" label="Bold"><b>B</b></sakuga-toggle-button>
```

| attribute | what it does |
|---|---|
| `name, value` | sent when pressed |
| `pressed` | pressed |
| `label` | accessible name |
| `size` | `sm` |
| `quiet` | no word (for rows of them) |
| `disabled` |  |

`pressed`. Events: `change`.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.
