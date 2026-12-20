# Meter

A two-sided split bar: left votes against right votes (Buy or Bye: Thông qua vs Từ chối). On a change the divider springs to the new split, leaning into the move and wobbling as it settles; the winning end gets wedges, and if the lead changed hands a hollow ポン lands over the new leader.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/meter.js"></script>
<sakuga-meter yes="12" no="5" yes-label="Thông qua" no-label="Từ chối" label="Kết quả"></sakuga-meter>
```

```js
el.yes += 1;
el.no = 9;
```

| attribute | what it sets | default |
|---|---|---|
| `yes / no` | the two counts | 0 |
| `yes-label / no-label` | side labels | Yes / No |
| `label` | group's accessible name | Votes |

- Counts, labels and percentages are visible text; the bar itself is `aria-hidden`.
- **CSS vars:** `--yes` (left fill), `--no` (right ground), `--sk-meter-width` (340px).
- **Parts:** `meter`, `bar`, `divider`.
