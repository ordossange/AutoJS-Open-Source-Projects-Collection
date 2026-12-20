# purechart — Usage (API reference)

Usage docs for people/agents who have already installed purechart. The library is **pure functions
that return HTML/SVG strings** + the `<purechart-chart>` web component; no build, zero dependencies.
Every function has full JSDoc (`@param`/`@returns`/`@example`) — hover in your editor to see the types.

## Import

```js
// with a bundler:
import { barChart, pieChart } from 'purechart';
import 'purechart/chart.css';           // load the CSS once

// no-build / CDN / vendoring: use the entry that loads CSS itself
import { barChart } from 'purechart/auto';

// individual imports (tree-shakeable): purechart/bar, purechart/pie, …
```
`<purechart-chart>` registers itself when you import the package. Render directly:
`el.innerHTML = barChart(buckets, series, opts)`.

## Shared data types (see `types.js`)
- `Series` `{ key, label?, className?, color?, opacity? }` — color comes primarily from `className`
  (CSS, themeable); `color` is only an inline override.
- `Bucket` `{ t: epochSeconds, [key]: number }` — a single time point.
- `HeatCell` `{ x, y, value, tip? }` · `PieSlice` `{ value, label?, key?, color?, tip? }`
- `HBarItem` `{ label, value, color?, className?, tip? }` · `ScatterPoint` `{ x, y, label?, color?, className?, r?, tip? }`

## Chart types

### Bar (columns, stacked/grouped)
```js
barChart(buckets, series, opts);
// opts: { height?, emptyText?, axis?, stepSecs?, grouped?, valueLabel?, guide?, emphasis?, label? }
barChart(b, s, { grouped: true, valueLabel: (x) => `${x.ok}/${x.error}` });
```

### Line (multi-series over time)
```js
lineChart(buckets, series, { height?, emptyText?, axis?, stepSecs?, area?, label? });
```

### Combo (bars + line, dual axis)
```js
comboChart(buckets, { bars, lines, dualAxis, leftMax?, rightMax?, grouped?, height?, axis?, stepSecs?, label? });
// dualAxis:true → the line uses its own scale on the right (e.g. bars=counts on the left axis, line=% on the right axis, rightMax:100)
```

### Heatmap (rows×cols grid)
```js
heatmapChart(cells, opts);   // cells: HeatCell[]  or  matrixToCells([[..],[..]])
// opts: { rows?, cols?, rowLabels?, colLabels?, min?, max?, height?, unit?, label?, tip?, colLabelEvery?, rowLabelEvery? }
heatmapChart(matrixToCells(m), {
  rowLabels: DAYS, colLabels: HOURS, colLabelEvery: 6,
  tip: (c, ctx) => `${DAYS[c.y]} ${c.x}:00 — ${ctx.value} req`, // ctx={rowLabel,colLabel,value,rowIndex,colIndex}
});
```

### Pie / Donut
```js
pieChart(slices, { height?, donut? /*0..0.95*/, legend?, unit?, center?, label? });
// slice color: slice.color or the --purechart-cat-1..6 palette by index
```

### Horizontal / ranked bar
```js
hbarChart(items, { max?, unit?, valueFmt?, label? });   // the caller sorts items
```

### Sparkline (mini, embed inline)
```js
sparkline(values /* number[] */, { width?, height?, color?, area?, dot?, min?, max? });
```

### Gauge / radial
```js
gaugeChart(value, { max?, unit?, color?, center?, thresholds? /*[{upTo,color}]*/, height?, label? });
```

### Scatter
```js
scatterChart(points, { xMin?, xMax?, yMin?, yMax?, xLabel?, yLabel?, r?, height?, label? });
```

### Presets / helpers
```js
deliveryBarChart(series /*[{t,ok,error}]*/, stepSecs);   // stacked ok/error
chartLegend([{ label, className }]);                      // a legend row
```

## Web component `<purechart-chart>`
`type="bar|line|combo|heatmap|pie|hbar|sparkline|gauge|scatter"`. Feed data one of
3 ways, **priority: property > `payload` attribute > content**. Combined shape:
`{ series?, config?, data }` (gauge: `data` is a number; pie/hbar/scatter: the matching array).

**1) Declarative via CONTENT** — renders itself once the component is defined, NO JS needed:
```html
<purechart-chart type="bar">
  <script type="application/json">
    { "series": [{ "key": "ok", "className": "purechart-series--ok" },
                 { "key": "error", "className": "purechart-series--error" }],
      "config": { "stepSecs": 3600 },
      "data":   [{ "t": 1735689600, "ok": 40, "error": 3 }] }
  </script>
</purechart-chart>
```
The `<script type="application/json">` is NOT executed (inert); it's parsed with `JSON.parse`
(no eval) and the renderer escapes every value → safe. **Load the purechart module at the end
of `<body>`** so the child `<script>` has finished parsing by the time the component upgrades
(the component also waits for `DOMContentLoaded` on its own if loaded early in `<head>`).

**2) `payload` attribute** (one combined JSON blob, for small data):
```html
<purechart-chart type="gauge" payload='{"data":58,"config":{"max":100,"unit":"%"}}'></purechart-chart>
```

**3) Property** (dynamic/realtime — overrides the declarative source):
```js
const el = document.querySelector('purechart-chart');
el.series = [{ key: 'ok', className: 'purechart-series--ok' }];
el.config = { height: 140 };
el.data = buckets;   // set .data LAST to render
```

## Interaction (tooltip / crosshair / reveal) — instant, done with CSS + one controller
- **Instant tooltip**: a hovered object carries `data-tip`; the controller renders a bubble that
  follows the cursor (it does not use the native `<title>`, which is delayed). Hovered cells are highlighted with CSS `:hover`.
- **Cross-axis reveal**: the axis shows major labels; on hover → it shows + bolds the label at the
  matching index along both directions (`data-col`/`data-row` ↔ `data-axis-x`/`data-axis-y`). Label density:
  `colLabelEvery`/`rowLabelEvery` (heatmap), `want` (the bar/line time axis).
- **Bar**: a horizontal guide line at the value level (to compare columns; stacked uses the total) + a tooltip
  with `· total N`. Set `opts.guide=false` to turn it off. **Series emphasis**: hovering one segment →
  that series stands out across all columns and the others fade; set `opts.emphasis=false` to turn it off.
- **Line/combo**: a vertical crosshair + a horizontal guide for each series at the hovered bucket.
- **Scatter**: a vertical + horizontal crosshair through the point (projected onto both axes).
- **Headroom**: bar/line/combo leave top padding (`PLOT_TOP`) so peaks don't hit the ceiling.

## Theme & palette (only change CSS tokens — do NOT edit chart code)
- Every color/size is a `--purechart-*` variable (top of `chart.css`), mapped to the app tokens
  (`--accent`/`--danger`/`--surface`/`--border`/`--muted`/`--text-strong`/`--amber`)
  with safe fallbacks. Override at your project's `:root`.
- **Dark/light**: it follows the app tokens. Define a light token set via
  `@media (prefers-color-scheme: light)` or `[data-theme="light"]` and the charts go light automatically.
- **Categorical palette** (pie/hbar/heatmap/multi-series): set `data-palette` on an ancestor
  — `ocean` · `sunset` · `forest` · `grape` (default is mint). E.g. `<html data-palette="ocean">`.
  It only changes `--purechart-cat-1..6` + the heat peak; ok/error stay green/red. Or override
  `--purechart-cat-1..6` directly.
- Interaction tokens: `--purechart-tooltip-bg/text/border`, `--purechart-axis-active`,
  `--purechart-value-text`, `--purechart-guide-color`.

## Container queries
Charts shrink to fit the **container width** (labels use `cqi`/`clamp`), so they look right whether placed
in a wide card or a narrow panel.
