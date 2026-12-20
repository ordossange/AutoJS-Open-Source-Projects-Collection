# Calendar

A month grid. Pick a day: it pops with a puff and ポン. Change the month: the grid slides in on a spring with speed lines and ペラッ. `mode="range"` picks a start then an end and previews the stretch on hover. Keys: arrows (day/week), Home/End (week), PageUp/PageDown (month, Shift = year), Enter/Space pick.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/calendar.js"></script>
<sakuga-calendar name="day" value="2026-11-26" min="2026-01-01" locale="vi" week-start="1"></sakuga-calendar>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `value` | `YYYY-MM-DD`, or `start/end` in range mode |
| `mode` | `range` |
| `min, max` | `YYYY-MM-DD`; days outside are disabled |
| `month` | `YYYY-MM` to show when there is no value |
| `locale` | BCP 47 locale for month and weekday names and day labels, via Intl; else the nearest `lang` attribute (the element's own, or the page's) |
| `strings` | JSON words, see below |
| `week-start` | 0 Sunday … 1 Monday (1) |
| `required, disabled` |  |

`value`, `start`, `end`. Events: `change` (range: when the end is picked), `input` (every pick).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label` and `placeholder` attributes still win over the strings.

| key | default |
|---|---|
| `prev` | Previous month |
| `next` | Next month |
| `required` | Pick a day. |
| `requiredRange` | Pick a start and an end. |

```html
<sakuga-calendar locale="vi" strings='{"prev":"Tháng trước","next":"Tháng sau"}'></sakuga-calendar>
```
