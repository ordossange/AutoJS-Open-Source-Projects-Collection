// bar.js — bar chart (stacked & grouped), pure SVG.
// Preserves the behavior of the old stackedBarChart: each bucket is one column;
// stacked draws segments from the bottom up; height scales to the tallest column.

import {
  esc, escAttr, svgFrame, gridLines, valueAxis, timeAxis, emptyState, niceMax, PLOT_TOP,
} from './core.js';

const W = 100, H = 40, GAP = 0.4;
const HD = H - PLOT_TOP; // plot area height (leaving headroom on top)

/**
 * Stacked bar chart (default) or grouped side-by-side.
 * @param {import('./types.js').Bucket[]} buckets   each item { t: epochSeconds, [key]: number }
 * @param {import('./types.js').Series[]} series     array order = bottom→top (stacked)
 * @param {import('./types.js').BarOpts} [opts]
 * @returns {string} HTML
 * @example
 * // Stacked bar of ok/error by hour
 * el.innerHTML = barChart(
 *   [{ t: 1735689600, ok: 40, error: 3 }, { t: 1735693200, ok: 52, error: 5 }],
 *   [{ key: 'ok', label: 'ok', className: 'purechart-series--ok' },
 *    { key: 'error', label: 'error', className: 'purechart-series--error' }],
 *   { stepSecs: 3600 },
 * );
 * @example
 * // Grouped + custom value label (e.g. "ok/error")
 * barChart(buckets, series, { grouped: true, valueLabel: (b) => `${b.ok}/${b.error}` });
 */
export function barChart(buckets, series, opts = {}) {
  const {
    height = 120, emptyText = 'No data.', axis = true, stepSecs,
    grouped = false, label = 'Bar chart',
  } = opts;
  if (!buckets || !buckets.length) return emptyState(emptyText);

  /** @param {import('./types.js').Bucket} b @returns {number} */
  const colTotal = (b) => series.reduce((s, seg) => s + (b[seg.key] || 0), 0);
  const max = grouped
    ? niceMax(buckets.flatMap((b) => series.map((seg) => b[seg.key] || 0)))
    : niceMax(buckets.map(colTotal));
  const step = stepSecs || (buckets.length > 1 ? buckets[1].t - buckets[0].t : 3600);

  const n = buckets.length;
  const bw = (W - GAP * (n - 1)) / n;

  const cols = buckets.map((b, i) => {
    const x = i * (bw + GAP);
    const rects = grouped
      ? groupedRects(b, series, x, bw, max)
      : stackedRects(b, series, x, bw, max);
    const total = colTotal(b);
    const parts = series.map((seg) => `${b[seg.key] || 0} ${seg.label || seg.key}`).join(', ');
    // Stacked with multiple series → add the TOTAL to the tooltip (common convention for stacked bars).
    const sum = !grouped && series.length > 1 ? ` · total ${total}` : '';
    const when = b.t != null ? `${new Date(b.t * 1000).toLocaleString()} — ` : '';
    // Value level for the guide (compared across columns): stacked → column total; grouped → tallest sub-column.
    const shown = grouped ? Math.max(0, ...series.map((s) => b[s.key] || 0)) : total;
    const guideTop = ((H - (shown / max) * HD) / H) * 100; // % up to the value level (within the padded area)
    // data-tip (not <title>): instant tooltip. data-col: links to the X-axis label.
    // data-guide-*: the controller draws a horizontal guide line + shows the value (vertical cross-axis).
    return `<g class="purechart-col" data-col="${i}" `
      + `data-guide-top="${guideTop.toFixed(2)}" data-guide-value="${esc(String(shown))}" `
      + `data-tip="${esc(when + parts + sum)}">${rects}</g>`;
  }).join('');

  const svg = svgFrame(gridLines(W, H, PLOT_TOP) + cols, { w: W, h: H, height, label });
  const values = opts.valueLabel
    ? valueLabels(buckets, series, opts.valueLabel, { bw, max, height, grouped, colTotal })
    : '';
  const guide = opts.guide === false ? '' : guideOverlay(height);
  const rootCls = opts.emphasis === false ? 'purechart purechart--bar purechart--emphasis-off' : 'purechart purechart--bar';
  return `<div class="${rootCls}">`
    + `<div class="purechart-plot">`
    + valueAxis(max, height, { padFrac: PLOT_TOP / H })
    + `<div class="purechart-canvas">${svg}${guide}${values}${axis ? timeAxis(buckets, step) : ''}</div>`
    + `</div></div>`;
}

// guideOverlay: layer holding the guide line. Inside is a flex bar [value][line]
// so the number ALWAYS comes before the dash (no leading dash → can't be mistaken for a minus sign).
// The controller sets top & content on hover; CSS handles show/hide. Disable with opts.guide=false.
/** @param {number} height @returns {string} */
function guideOverlay(height) {
  return `<div class="purechart-guide-layer" style="height:${Number(height)}px">`
    + `<div class="purechart-guide"><span class="purechart-guide-value"></span>`
    + `<span class="purechart-guide-line"></span></div></div>`;
}

// valueLabels: value labels above each column (HTML overlay — NOT SVG <text>,
// because preserveAspectRatio="none" would distort the text).
//   valueLabel: true → column total; or a function (bucket, ctx) => string  (ctx has
//   { index, total, series }). Return '' / null for columns to skip.
/**
 * @param {import('./types.js').Bucket[]} buckets
 * @param {import('./types.js').Series[]} series
 * @param {true | ((b: import('./types.js').Bucket, ctx: {index:number, total:number, series:import('./types.js').Series[]}) => string)} valueLabel
 * @param {{bw:number, max:number, height:number, grouped:boolean, colTotal:(b: import('./types.js').Bucket)=>number}} cfg
 * @returns {string}
 */
function valueLabels(buckets, series, valueLabel, { bw, max, height, grouped, colTotal }) {
  /** @type {(b: import('./types.js').Bucket, ctx: {index:number, total:number, series:import('./types.js').Series[]}) => string} */
  const fmt = typeof valueLabel === 'function' ? valueLabel : (b) => String(colTotal(b));
  const n = buckets.length;
  const spans = buckets.map((b, i) => {
    const total = colTotal(b);
    const text = fmt(b, { index: i, total, series });
    if (text == null || text === '') return '';
    const shown = grouped ? Math.max(0, ...series.map((s) => b[s.key] || 0)) : total;
    const topPct = ((H - (shown / max) * HD) / H) * 100; // % up to the column top (within the padded area)
    const leftPct = ((i * (bw + GAP) + bw / 2) / W) * 100;
    // Column too tall (top near the edge) → place the label INSIDE the top so it isn't clipped.
    const inside = topPct < 12;
    const cls = inside ? 'purechart-value-label purechart-value-label--inside' : 'purechart-value-label';
    return `<span class="${cls}" style="left:${leftPct.toFixed(2)}%;top:${topPct.toFixed(2)}%">${esc(text)}</span>`;
  }).join('');
  return `<div class="purechart-value-labels" style="height:${Number(height)}px">${spans}</div>`;
}

// stackedRects: segments stacked from the bottom up (height scaled to plot area HD, leaving headroom).
/**
 * @param {import('./types.js').Bucket} b
 * @param {import('./types.js').Series[]} series
 * @param {number} x @param {number} bw @param {number} max
 * @returns {string}
 */
function stackedRects(b, series, x, bw, max) {
  let yTop = H;
  return series.map((seg) => {
    const h = ((b[seg.key] || 0) / max) * HD;
    yTop -= h;
    return h <= 0 ? '' : rect(x, yTop, bw, h, seg);
  }).join('');
}

// groupedRects: segments side by side, splitting the column width evenly.
/**
 * @param {import('./types.js').Bucket} b
 * @param {import('./types.js').Series[]} series
 * @param {number} x @param {number} bw @param {number} max
 * @returns {string}
 */
function groupedRects(b, series, x, bw, max) {
  const sw = bw / series.length;
  return series.map((seg, k) => {
    const h = ((b[seg.key] || 0) / max) * HD;
    return h <= 0 ? '' : rect(x + k * sw, H - h, sw, h, seg);
  }).join('');
}

// rect: one colored cell. Color prefers className (CSS, themeable); color only overrides inline.
/**
 * @param {number} x @param {number} y @param {number} w @param {number} h
 * @param {import('./types.js').Series} seg
 * @returns {string}
 */
function rect(x, y, w, h, seg) {
  const cls = seg.className ? `purechart-series ${escAttr(seg.className)}` : 'purechart-series';
  const style = seg.color ? ` style="fill:${escAttr(seg.color)}"` : '';
  const op = seg.opacity != null ? ` opacity="${Number(seg.opacity)}"` : '';
  // data-series: lets the controller highlight/dim by series on hover (emphasis).
  return `<rect class="${cls}" data-series="${escAttr(seg.key)}" x="${x.toFixed(2)}" y="${y.toFixed(2)}" `
    + `width="${w.toFixed(2)}" height="${h.toFixed(2)}"${style}${op}/>`;
}
