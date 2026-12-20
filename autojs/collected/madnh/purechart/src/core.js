// core.js — shared SVG primitives for every chart (pure, zero-dependency).
//
// Every function here returns a STRING (SVG/HTML fragment) and NEVER touches the DOM, so that:
//   - it can be tested with node:test (no browser needed),
//   - it can be reused across every chart type (bar, heatmap, …) and every project (copy the whole folder).
// Colors & fonts are decided by CSS (class + --purechart-* variables); core only handles GEOMETRY.

// ---------------------------------------------------------------------------
// Escaping — self-contained, does NOT depend on lib/html.js so the chart folder can be copied standalone.
// ---------------------------------------------------------------------------

/** @type {Record<string, string>} */
const ESC_MAP = { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' };

/**
 * Escape text content (between two tags).
 * @param {*} s
 * @returns {string}
 */
export function esc(s) {
  return String(s == null ? '' : s).replace(/[&<>"']/g, (c) => ESC_MAP[c]);
}

/**
 * Escape an attribute value (used inside "...").
 * @param {*} s
 * @returns {string}
 */
export function escAttr(s) {
  return esc(s);
}

// ---------------------------------------------------------------------------
// Shared arithmetic
// ---------------------------------------------------------------------------

/** @param {number} n @returns {string} */
const pad = (n) => String(n).padStart(2, '0');

/**
 * Clamp a value to [0,1].
 * @param {number} x
 * @returns {number}
 */
export function clamp01(x) {
  return x < 0 ? 0 : x > 1 ? 1 : x;
}

/**
 * Normalize value to [0,1] over [min,max]. max<=min → 0 (avoids division by zero).
 * @param {number} value
 * @param {number} min
 * @param {number} max
 * @returns {number}
 */
export function normalize(value, min, max) {
  if (max <= min) return 0;
  return clamp01((value - min) / (max - min));
}

/**
 * Max of an array, at least 1 (so an empty chart still has a scale).
 * @param {number[]} values
 * @returns {number}
 */
export function niceMax(values) {
  return Math.max(1, ...values);
}

// ---------------------------------------------------------------------------
// SVG frame: viewBox + a11y (role="img", aria-label, <title>/<desc>)
// ---------------------------------------------------------------------------

/**
 * Wrap content in the library's standard <svg>.
 * Uses role="img" + aria-label as the accessible name (NO <title>, since <title> produces
 * a slow native tooltip — the data tooltip is rendered instantly by tooltip.js). <desc>
 * (if present) lets screen readers read extra detail without producing a tooltip.
 * @param {string} inner  the assembled child SVG string
 * @param {{w?:number, h?:number, height?:number, preserve?:string, label?:string, desc?:string}} [opts]
 *   w,h: viewBox coordinates (default 100×40); height: displayed px; preserve: preserveAspectRatio
 *   (default 'none'); label: aria-label; desc: <desc> for a11y.
 * @returns {string}
 */
export function svgFrame(inner, { w = 100, h = 40, height = 120, preserve = 'none', label = '', desc = '' } = {}) {
  const a11y = label ? ` role="img" aria-label="${escAttr(label)}"` : ' role="img"';
  const descEl = desc ? `<desc>${esc(desc)}</desc>` : '';
  return `<svg class="purechart-svg" viewBox="0 0 ${w} ${h}" height="${Number(height)}" `
    + `preserveAspectRatio="${escAttr(preserve)}"${a11y}>${descEl}${inner}</svg>`;
}

// PLOT_TOP: top padding (viewBox units, H=40) for bar/line/combo — so the tallest
// bar/line doesn't touch the ceiling (easier to hover the top + more breathing room). ~7.5% of height.
export const PLOT_TOP = 3;

/**
 * 3 horizontal lines (bottom / middle / top-of-data-area). The stroke is non-scaling
 * (vector-effect) so it stays a thin 1px even when the viewBox is stretched.
 * @param {number} w
 * @param {number} h
 * @param {number} [top=0]  top edge of the data area; pass PLOT_TOP to reserve top padding
 * @returns {string}
 */
export function gridLines(w, h, top = 0) {
  const ys = [top, (top + h) / 2, h];
  return ys.map((y) =>
    `<line class="purechart-grid" x1="0" y1="${y.toFixed(2)}" x2="${w}" y2="${y.toFixed(2)}" `
    + `vector-effect="non-scaling-stroke"/>`).join('');
}

// ---------------------------------------------------------------------------
// Y axis (numeric values) — HTML overlay, placed next to the SVG.
// ---------------------------------------------------------------------------

/**
 * Column of value labels at top/middle/bottom, aligned to the grid lines.
 * @param {number} max     top value
 * @param {number} height  px matching the SVG height
 * @param {{side?:('left'|'right'), padFrac?:number}} [opts]
 *   side: 'right' = secondary axis for combo dual-axis; padFrac: top padding fraction (PLOT_TOP/H).
 * @returns {string}
 */
export function valueAxis(max, height, { side = 'left', padFrac = 0 } = {}) {
  const mid = Math.round(max / 2);
  const sideCls = side === 'right' ? ' purechart-axis-y--right' : '';
  const maxTop = (padFrac * 100).toFixed(2);
  const midTop = (((padFrac + 1) / 2) * 100).toFixed(2);
  /** @param {number} val @param {string} pos @returns {string} */
  const tick = (val, pos) =>
    `<span class="purechart-axis-label purechart-axis-y${sideCls}" style="${pos}">${esc(val)}</span>`;
  return `<div class="purechart-axis-y-col" style="height:${Number(height)}px">`
    + tick(max, `top:${maxTop}%`)
    + (max >= 2 ? tick(mid, `top:${midTop}%;transform:translateY(-50%)`) : '')
    + tick(0, 'bottom:0')
    + `</div>`;
}

// ---------------------------------------------------------------------------
// Time X axis — HTML overlay below the SVG.
// ---------------------------------------------------------------------------

/**
 * Time label based on bucket width (local time): < 1 day → "M/D HH:mm"; >= 1 day → "M/D".
 * @param {number} epoch     epoch seconds
 * @param {number} stepSecs  bucket width (seconds)
 * @returns {string}
 */
export function tickLabel(epoch, stepSecs) {
  const d = new Date(epoch * 1000);
  const day = `${d.getMonth() + 1}/${d.getDate()}`;
  return stepSecs < 86400 ? `${day} ${pad(d.getHours())}:${pad(d.getMinutes())}` : day;
}

/**
 * Time axis: render ONE tick per bucket but only ~`want` ticks are "major"
 * (always visible); the rest are "minor" (hidden, shown on hover of the matching column —
 * see tooltip.js + CSS .purechart-tick). Each tick carries data-axis-x=<index> to link it
 * to its column (data-col).
 * @param {import('./types.js').Bucket[]} buckets
 * @param {number} stepSecs
 * @param {number} [want=5]  desired number of major labels
 * @returns {string}
 */
export function timeAxis(buckets, stepSecs, want = 5) {
  const n = buckets.length;
  if (!n) return '';
  const count = Math.min(want, n);
  const majors = new Set();
  for (let k = 0; k < count; k++) majors.add(Math.round((k * (n - 1)) / (count - 1 || 1)));
  const spans = buckets.map((b, i) => {
    const leftPct = n === 1 ? 50 : (i / (n - 1)) * 100;
    // first tick aligns left, last aligns right, the rest center — avoids overflow.
    const align = i === 0 ? 'purechart-axis-x--start' : i === n - 1 ? 'purechart-axis-x--end' : 'purechart-axis-x--mid';
    const tier = majors.has(i) ? 'is-major' : 'is-minor';
    return `<span class="purechart-axis-label purechart-axis-x purechart-tick ${tier} ${align}" `
      + `data-axis-x="${i}" style="left:${leftPct.toFixed(1)}%">${esc(tickLabel(b.t, stepSecs))}</span>`;
  }).join('');
  return `<div class="purechart-axis-x-row purechart-axis-x-row--time">${spans}</div>`;
}

// ---------------------------------------------------------------------------
// Categorical axis — for heatmap. HTML overlay.
// ---------------------------------------------------------------------------

/**
 * Categorical column labels. Non-major columns are minor (hidden, shown on hover). data-axis-x=<index>.
 * @param {Array<string|number>} labels
 * @param {{every?:number}} [opts]  every = step at which a label is major (1 = every column)
 * @returns {string}
 */
export function categoryAxisX(labels, { every = 1 } = {}) {
  const n = labels.length;
  if (!n) return '';
  const spans = labels.map((lbl, i) => {
    const leftPct = ((i + 0.5) / n) * 100;
    const tier = i % every === 0 ? 'is-major' : 'is-minor';
    return `<span class="purechart-axis-label purechart-axis-x purechart-tick ${tier} purechart-axis-x--mid" `
      + `data-axis-x="${i}" style="left:${leftPct.toFixed(2)}%">${esc(lbl)}</span>`;
  }).join('');
  return `<div class="purechart-axis-x-row purechart-axis-x-row--cat">${spans}</div>`;
}

/**
 * Row labels (top to bottom), centered on each row. data-axis-y=<index>.
 * @param {Array<string|number>} labels
 * @param {number} height
 * @param {{every?:number}} [opts]
 * @returns {string}
 */
export function categoryAxisY(labels, height, { every = 1 } = {}) {
  const n = labels.length;
  if (!n) return '';
  const spans = labels.map((lbl, i) => {
    const topPct = ((i + 0.5) / n) * 100;
    const tier = i % every === 0 ? 'is-major' : 'is-minor';
    return `<span class="purechart-axis-label purechart-axis-y purechart-axis-y--row purechart-tick ${tier}" `
      + `data-axis-y="${i}" style="top:${topPct.toFixed(2)}%">${esc(lbl)}</span>`;
  }).join('');
  return `<div class="purechart-axis-y-col purechart-axis-y-col--cat" style="height:${Number(height)}px">${spans}</div>`;
}

// ---------------------------------------------------------------------------
// Empty-state
// ---------------------------------------------------------------------------

/**
 * @param {string} text
 * @returns {string}
 */
export function emptyState(text) {
  return `<p class="purechart-empty">${esc(text)}</p>`;
}

/**
 * Point on a circle; the angle is measured from the TOP (0°) clockwise. Used for pie/gauge.
 * @param {number} cx @param {number} cy @param {number} r @param {number} deg
 * @returns {[number, number]}
 */
export function polar(cx, cy, r, deg) {
  const a = (deg - 90) * Math.PI / 180;
  return [cx + r * Math.cos(a), cy + r * Math.sin(a)];
}
