# Chart

A tiny dependency-free SVG chart: `bar`, `line` or `donut`, drawn in two tones and an ink line. The first time it is on screen it grows in on springs (bars one after another, the line draws itself and its points pop, the donut sweeps round); wedges and a glint mark the top value.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/chart.js"></script>
<sakuga-chart type="bar" label="Votes per day"></sakuga-chart>
```

```js
el.data = [{ label: 'Mon', value: 12 }, { label: 'Tue', value: 19 }];
// or <sakuga-chart data='[{"label":"Mon","value":12}]'>
el.grow();   // replay
```

| attribute | what it sets | default |
|---|---|---|
| `type` | `bar`, `line`, `donut` | bar |
| `data` | JSON array of `{label, value}` | [] |
| `label` | caption of the hidden data table | Chart |

- The SVG is `aria-hidden`; a visually hidden `<table>` carries the numbers.
- One series. The tallest bar is pink. Setting new data after it has been seen grows it in again.
- `--sk-chart-width` sets the width (default 100%).

## Dashboard mode (multi-series)

```html
<sakuga-chart type="bar" stacked time live unit="ms" label="Requests"></sakuga-chart>
```

```js
el.labels = [1795630500, 1795631400];            // unix seconds with `time`, else any text
el.series = [{ name: '2xx', values: [120, 130], tone: 'var(--sk-soft)' }, { name: '5xx', values: [1, null] }];
el.thresholds = [{ value: 1000, label: '1s' }];  // dashed pink rules
```

| attribute | what it sets |
|---|---|
| `stacked` | bars stack (default: grouped side by side) |
| `time` | labels are unix seconds: `HH:MM` within 2 days, else `DD/MM` |
| `unit` | y-axis/readout suffix (`ms` turns ≥1000 into seconds) |
| `live` | later updates redraw in place instead of growing in again (auto-refresh) |

- Setting `series` (non-empty) switches to this mode, and `data` is ignored. `type="line"` draws one stroke per series (`null` = gap; dots up to 36 points).
- It has a y axis with 4 nice steps, a legend (last value per series when not stacked), and a hover crosshair with a readout of every series.
- The viewBox width follows the element's width, so axis text stays the same size on narrow cards. It redraws on resize.
- It grows in once on springs (plot scales up from the baseline). It is still under reduced motion.

## Limits

- Single-series mode has no axis values or tooltips, and its labels are cut to 8 characters.
