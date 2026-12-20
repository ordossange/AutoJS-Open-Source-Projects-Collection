# Date picker

A field that opens a `<sakuga-calendar>` under it. Enter, Space or ArrowDown opens it with focus on the chosen day; picking closes it (range: after the end) and the date lands with a squash; Escape closes and returns focus. Needs `/sakuga/plus/calendar.js` loaded too.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/date-picker.js"></script>
<sakuga-date-picker name="when" label="Meet-up day" placeholder="Pick a date" min="2026-11-01" locale="vi"></sakuga-date-picker>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `label, placeholder` |  |
| `value` | as sakuga-calendar |
| `mode, min, max, week-start` | passed to the calendar |
| `locale` | as sakuga-calendar (else the nearest `lang`); also formats the date in the field, and is passed to the calendar |
| `strings` | JSON words, see below; passed to the calendar too, so its keys (`prev`, `next`) work here |
| `required, disabled` |  |

`value`. Events: `change`. Opens upward / right-aligned when there is no room. CSS: `--sk-date-width` (250px), `::part(trigger)`.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label` and `placeholder` attributes still win over the strings.

| key | default |
|---|---|
| `label` | Date |
| `placeholder` | Pick a date |
| `required` | Pick a date. |
| `prev, next` | the calendar's, see sakuga-calendar |

```html
<sakuga-date-picker locale="vi" strings='{"placeholder":"Chọn ngày","prev":"Tháng trước","next":"Tháng sau"}'></sakuga-date-picker>
```
