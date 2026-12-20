# CLAUDE.md — purechart

Guidance for Claude Code when working in this repo (`github.com/madnh/purechart`).

## What this is

`purechart` — a **pure, zero-dependency, no-build**, **portable** SVG chart library.
At its core are **pure functions that return HTML/SVG strings** (tested with `node:test`, no DOM needed),
plus a thin `<purechart-chart>` web component and a tooltip controller for interaction.

9 chart types: **bar** (stacked/grouped) · **line** · **combo** (bars + line, dual axis) ·
**heatmap** · **pie/donut** · **hbar** (horizontal/ranking bars) · **sparkline** · **gauge**
(radial) · **scatter**.

## Repo layout

- `src/` — all source code (one file per chart type + `core/presets/purechart-chart/tooltip/types/chart.css`).
- `src/index.js` — main entry (exports + registers `<purechart-chart>`, **NO** CSS side effect → bundler-safe).
- `src/auto.js` — convenience entry: same as index + **auto-injects `chart.css`** (for no-build/CDN/copy-source).
- `demo.html`, `jsconfig.json`, `package.json` at the root; tests in `src/*.test.js`.

## Commands

- Test: `npm test` (= `node --test src/*.test.js`). NO external test runner.
- Type-check: `npm run typecheck` (= `tsc -p jsconfig.json`) — must have **0 errors** (strict + checkJs).
- Single-file syntax check: `node --input-type=module --check < src/<file>.js`
- Visual preview: `python3 -m http.server 8099` (from the repo root) → http://127.0.0.1:8099/demo.html.
  Do NOT open via file:// (ES modules are blocked).

## Architecture

| File | Role |
|------|---------|
| `core.js` | Shared pure primitives: esc/escAttr, scale (`normalize`/`niceMax`/`clamp01`), `svgFrame` (a11y: role+aria-label, NO `<title>`), `gridLines`, `valueAxis`, `timeAxis`+`tickLabel`, `categoryAxisX/Y`, `emptyState`, the `PLOT_TOP` constant (top padding). |
| `bar.js`/`line.js`/`combo.js`/`heatmap.js`/`pie.js`/`hbar.js`/`sparkline.js`/`gauge.js`/`scatter.js` | Pure renderer for each type; returns an HTML string. (hbar & scatter use an HTML overlay for long labels / undistorted round points.) |
| `presets.js` | Domain wrappers (`deliveryBarChart`) + `chartLegend` + `DELIVERY_SERIES`. |
| `purechart-chart.js` | `<purechart-chart type="...">` web component wrapping the renderers (`switch`, no `any`). Data via 3 sources, priority **property > `payload` attribute > `<script type="application/json">` content** (merged shape `{series,config,data}`); hydrates from content on upgrade (waits for `DOMContentLoaded` if defined early), `JSON.parse` (no eval). |
| `tooltip.js` | INSTANT tooltip controller + cross-axis reveal + series emphasis (event delegation on `document`, browser-only). |
| `index.js` | Main entry: re-exports + registers `<purechart-chart>`. Does NOT load CSS (bundler-safe). |
| `auto.js` | No-build entry: imports index + auto-injects `chart.css` (via `import.meta.url`) + re-exports. |
| `types.js` | JSDoc `@typedef` only (Series, Bucket, HeatCell, PieSlice, *Opts, ChartData, ChartOpts). No runtime. |
| `chart.css` | All styles (the `--purechart-*` tokens + `[data-palette]` palettes). Bundler: `import 'purechart/chart.css'`; no-build: use `auto.js`. |
| `*.test.js` | `node:test` (no DOM) — tests pure renderers & core only. |
| `demo.html` | Visual demo/test page (dark/light theme + palette toggle). |

Flow: bundler → `import {…} from 'purechart'` + `import 'purechart/chart.css'`. No-build →
`import {…} from 'purechart/auto'` (CSS comes along automatically). Pure usage: `el.innerHTML = barChart(...)`.

## Conventions (keep consistent when adding types / changing behavior)

- **Pure, returns a string**: renderers do NOT touch the DOM → tested with `node:test`. All DOM/interaction
  lives only in `tooltip.js` + `purechart-chart.js` (browser-only). Tests do NOT import these two files, nor
  `index.js` (which touches `document`); they import the renderer directly plus `core`/`presets`.
- **Escape every value** going into SVG/HTML using `core.js`'s `esc`/`escAttr` (self-contained, do
  NOT use `lib/html.js`, so the folder copies independently).
- **Separate color from data**: series/slices use `className` (CSS, themeable) as the primary mechanism;
  `color` is only an inline override. Every color/size goes through `--purechart-*` variables (top of `chart.css`);
  override at your project's `:root`, do NOT edit the lib files.
- **Interaction via data-attributes + CSS, coordinated by `tooltip.js`**:
  `data-tip` (tooltip), `data-col`/`data-row` ↔ `data-axis-x`/`data-axis-y` (cross-axis
  reveal), `data-guide-top`/`data-guide-value` (guide line), `data-series` (emphasis).
  Prefer CSS `:hover` for instant effects; do NOT use `<title>` (native tooltips are delayed).
- **Headroom**: bar/line/combo draw within the `H - PLOT_TOP` region so peaks don't hit the ceiling;
  the Y axis still reflects the real values (pass `padFrac` to `valueAxis`, `PLOT_TOP` to `gridLines`).
- **viewBox**: bar/line/combo use 100×40 with `preserveAspectRatio="none"` (do NOT draw circles/text
  in the SVG, as they'd be distorted — labels use an HTML overlay); pie uses `xMidYMid meet` to stay round.
- **Full typing, NO `any`**: every function/variable has JSDoc; shared types live in `types.js`,
  cross-referenced via `import('./types.js').Name`. `tsc -p jsconfig.json` must be clean.
  The public API needs `@param`/`@returns`/`@example` (so users & AI agents understand it correctly).

## Adding a new chart type

1. Create `<type>.js`: a pure function `=> string`, full JSDoc + `@example`, using the `core.js` helpers,
   following the data-attribute/CSS-class conventions above.
2. Add `@typedef <Type>Opts` to `types.js` (and `ChartData`/`ChartOpts` if needed).
3. Export it in `index.js`; add a branch to the `RENDERERS`/`switch` in `purechart-chart.js`.
4. Add styles to `chart.css` (using the `--purechart-*` tokens).
5. Write `<type>.test.js` (`node:test`), and add a card to `demo.html`.
6. Run `npm test` + `npm run typecheck` (0 errors) + check the demo. (`auto.js` re-exports `*` from index, so no changes needed there.)

## Hard constraints

- **No new dependencies** (runtime/build/test). Only the JS stdlib + SVG + `node:test`.
- **No build step**: plain ES modules that run directly in the browser.
- Must stay portable: copying the whole `src/` folder is enough to use it (no dependency on files outside `src/`).
