# Charts and data figures

HTML Kit recommends one default authoring path for data-driven charts:

> **Flint input → Vega-Lite output → SVG-first HTML rendering**

This convention gives Rust, Python, and JavaScript exporters one shared chart contract without turning HTML Kit into a charting framework.

Flint documentation and gallery: <https://microsoft.github.io/flint-chart/#/>

## What the convention applies to

Use Flint for charts and statistical figures whose visual structure is derived from tabular data, including bars, lines, areas, points, heatmaps, distributions, facets, and other chart types supported by Flint's Vega-Lite backend.

Do not force Flint onto content it does not model well:

- screenshots and photographs
- explanatory diagrams
- hand-authored illustrations
- maps or domain visualizations that require a specialized renderer
- interactive graph/network explorers
- dense application-owned canvas or WebGL views

Those still belong in semantic `figure` markup, and HTML Kit can style their surrounding panel, toolbar, caption, and fallback text.

## The two artifacts

Keep two distinct artifacts when practical:

1. **Flint input** is the compact, editable statement of chart intent.
2. **Vega-Lite output** is the backend-native specification embedded or rendered by the report.

The report should render the Vega-Lite output, not compile Flint in the browser by default. This keeps generated HTML predictable and lets Rust or Python producers treat chart compilation as an export step.

Retaining the Flint input next to the output is useful for provenance, later edits, and regeneration. It can be stored in a JSON file, in report metadata, or in a non-executing script element:

Treat checked-in Vega-Lite examples as representative derived artifacts, not golden compiler snapshots. Regenerate them with the Flint version used by the exporter.

```html
<script id="latency-chart-flint" type="application/json">
{
  "data": { "values": [] },
  "semantic_types": {
    "run": "Number",
    "latency_ms": "Quantity",
    "implementation": "Category"
  },
  "chart_spec": {
    "chartType": "Line Chart",
    "encodings": {
      "x": { "field": "run" },
      "y": { "field": "latency_ms" },
      "color": { "field": "implementation" }
    },
    "baseSize": { "width": 640, "height": 280 }
  },
  "options": { "addTooltips": true }
}
</script>
```

Large datasets should not be duplicated merely to retain provenance. Store the Flint chart structure and semantic types, then reference the same prepared data artifact used by the exporter.

## Compile to Vega-Lite

JavaScript and TypeScript exporters can use Flint directly:

```js
import { assembleVegaLite } from "flint-chart";

const flintInput = {
  data: { values: rows },
  semantic_types: {
    run: "Number",
    latency_ms: "Quantity",
    implementation: "Category"
  },
  chart_spec: {
    chartType: "Line Chart",
    encodings: {
      x: { field: "run" },
      y: { field: "latency_ms" },
      color: { field: "implementation" }
    },
    baseSize: { width: 640, height: 280 }
  },
  options: { addTooltips: true }
};

const vegaLiteSpec = assembleVegaLite(flintInput);
```

Transform data before Flint when the report needs joins, filtering, pivots, derived fields, or nontrivial aggregation. Flint should receive the clean table that the chart actually explains.

For Rust or Python exporters, keep the report generator language-neutral by using one of these boundaries:

- call a small Node script that accepts JSON and writes Vega-Lite JSON
- call the Flint MCP server during report generation
- precompile stable chart templates and bind prepared values at export time
- run chart compilation in a separate reporting job

Do not reimplement Flint's semantic and layout decisions independently in every source language.

## Render the compiled output

Wrap charts in semantic report markup:

```html
<figure class="kit-panel kit-avoid-break">
  <header class="kit-panel__header">
    <div>
      <h3 class="kit-panel__title" id="latency-title">Latency by measured run</h3>
      <p class="kit-panel__description">Lower values are better.</p>
    </div>
    <span class="kit-badge">Vega-Lite</span>
  </header>

  <div class="kit-panel__body">
    <div
      id="latency-chart"
      class="kit-chart-host"
      data-kit-chart-engine="vega-lite"
      aria-labelledby="latency-title latency-summary"
    ></div>
    <p id="latency-summary" class="kit-sr-only">
      Implementation A remains below implementation B in all five measured runs.
    </p>
  </div>

  <figcaption class="kit-panel__footer">
    Five measured runs after one warm-up iteration. Values are milliseconds.
  </figcaption>
</figure>
```

The exporter may render in either of two modes.

### Interactive HTML

Load Vega, Vega-Lite, and Vega-Embed from local vendored files or from infrastructure owned by the host application. Then load the optional HTML Kit bridge:

```html
<script src="vendor/vega.min.js"></script>
<script src="vendor/vega-lite.min.js"></script>
<script src="vendor/vega-embed.min.js"></script>
<script type="module" src="references/vega-auto.js"></script>
```

Embed the already-compiled Vega-Lite object:

```html
<script id="latency-chart-spec" type="application/json">
{ "...": "compiled Vega-Lite specification" }
</script>

<script>
  const spec = JSON.parse(
    document.getElementById("latency-chart-spec").textContent
  );

  HTMLKitVega.embed("#latency-chart", spec, {
    actions: false,
    renderer: "svg"
  }).catch((error) => {
    const host = document.getElementById("latency-chart");
    host.textContent = `Chart unavailable: ${error.message}`;
  });
</script>
```

`HTMLKitVega.embed()` is optional. It maps the active HTML Kit tokens into Vega-Lite configuration, defaults to SVG, marks the host busy while rendering, and records `data-kit-chart-state="ready"` or `"error"`. Consumers can call `vegaEmbed` directly instead.

### Static or self-contained HTML

Pre-render the Vega-Lite output to SVG and place the SVG in the `kit-chart-host`. This is the preferred archival and print path because it requires no browser chart runtime and remains visible when scripts are blocked.

For reports that need both modes, ship a static SVG fallback and replace it only after Vega-Embed is available. The offline example in this repository demonstrates that progressive enhancement pattern.

## Theme and typography

HTML Kit's preferred chart font is `--kit-font-chart`, which defaults to the normal Source Sans Pro stack. The optional bridge also maps:

- chart title and label colors
- axis, grid, and border colors
- legend typography
- eight categorical chart colors
- explicit light or dark HTML Kit themes

The helper reads computed tokens at render time. Re-render a chart after changing `data-kit-theme` if the chart should adopt the new palette.

Do not hardcode a different font into each Vega-Lite specification unless the figure intentionally needs a distinct typographic treatment.

## Visual treatment inside reports

The chart should look like evidence in the document, not a separate dashboard card.

- keep the plot and view backgrounds transparent or on the main paper surface
- use Source Sans Pro through `--kit-font-chart`
- favor a strong axis baseline and restrained gridlines
- remove decorative chart borders, shadows, gradients, and rounded plot containers
- use the HTML Kit categorical palette, but keep labels and direct annotations primary
- place the title, interpretation, units, and provenance in ordinary HTML whenever practical
- use a rule or caption to separate the figure from surrounding prose before adding another filled panel

Flint and Vega-Lite still own the chart grammar. These rules change presentation only; they do not alter aggregation, scales, encodings, or statistical meaning.

## Post-Flint customization

Prefer to express chart type, fields, semantic types, size, and supported chart properties in Flint.

After compiling, make only the smallest backend-specific changes needed for presentation or annotation. Treat that edited Vega-Lite JSON as a derived artifact; do not pass it back into Flint as though it were a Flint input.

A HTML Kit theme config should refine presentation, not alter statistical meaning. In particular, do not change aggregation, scale type, zero baselines, sorting, or field mappings merely to make a chart fit the page.

## Accessibility contract

Every data chart needs more than pixels:

- a visible title or an accessible name
- a concise textual summary of the main finding
- units in the axis title, caption, or surrounding prose
- legends or direct labels when multiple series are present
- color-independent distinctions when color carries important meaning
- a table or downloadable data path when exact values matter
- a useful error or fallback state

Keep the summary in ordinary HTML. It remains available to assistive technology, search, print, and readers when the visualization cannot render.

## Print and responsive behavior

SVG is the default renderer because it scales cleanly and prints reliably. Use canvas only when the data density or interaction cost makes SVG impractical, and provide a static print alternative when necessary.

`kit-chart-host` permits horizontal scrolling on screen and becomes overflow-visible in print. Flint's `baseSize` is the comfortable target; use its `canvasSize` when the chart must stay within a fixed report slot.

## Core boundary

Flint, Vega-Lite, and Vega-Embed are not included in `kit.css` or the standard behavior references.

That boundary is intentional:

- reports with no charts keep a tiny runtime
- static reports can contain only SVG
- interactive reports can vendor the exact renderer versions they support
- HTML Kit remains usable without a package manager or build process
- chart compilation can happen in whatever export pipeline owns the data
