// scatter.js — scatter chart (x/y). Points are drawn with an HTML overlay (circular div)
// so they are NOT distorted (an SVG circle would be stretched by preserveAspectRatio="none");
// the background grid uses SVG. Each point has a data-tip for an instant tooltip.

import { esc, escAttr, svgFrame, gridLines, emptyState, niceMax } from './core.js';

const W = 100, H = 40;
const PAD = 6; // padding (% per side) so edge points don't spill outside the plot area
const INNER = 100 - PAD * 2;

/**
 * Scatter chart for x/y correlation.
 * @param {import('./types.js').ScatterPoint[]} points
 * @param {import('./types.js').ScatterOpts} [opts]
 * @returns {string} HTML
 * @example
 * el.innerHTML = scatterChart(
 *   [{ x: 120, y: 35 }, { x: 800, y: 90, color: 'var(--danger)' }],
 *   { xLabel: 'payload (KB)', yLabel: 'latency (ms)' },
 * );
 */
export function scatterChart(points, opts = {}) {
  const { height = 200, emptyText = 'No data.', label = 'Scatter chart', r = 1.2 } = opts;
  if (!points || !points.length) return emptyState(emptyText);

  const xs = points.map((p) => p.x);
  const ys = points.map((p) => p.y);
  const xMin = opts.xMin != null ? opts.xMin : Math.min(0, ...xs);
  const xMax = opts.xMax != null ? opts.xMax : niceMax(xs);
  const yMin = opts.yMin != null ? opts.yMin : Math.min(0, ...ys);
  const yMax = opts.yMax != null ? opts.yMax : niceMax(ys);
  const xSpan = xMax - xMin || 1;
  const ySpan = yMax - yMin || 1;
  const leftPct = (/** @type {number} */ x) => PAD + ((x - xMin) / xSpan) * INNER;
  const topPct = (/** @type {number} */ y) => PAD + (1 - (y - yMin) / ySpan) * INNER;

  const dots = points.map((p) => {
    const cls = p.className ? `purechart-point ${escAttr(p.className)}` : 'purechart-point';
    const bg = p.color ? `background:${escAttr(p.color)};` : '';
    const size = (p.r != null ? p.r : r) * 6; // px diameter (~7px when r=1.2)
    const tip = p.tip != null ? p.tip : `${p.label ? p.label + ': ' : ''}(${p.x}, ${p.y})`;
    const L = leftPct(p.x).toFixed(2), T = topPct(p.y).toFixed(2);
    // data-cx/data-cy: controller aligns the vertical/horizontal crosshair through the point on hover.
    return `<span class="${cls}" data-tip="${esc(tip)}" data-cx="${L}%" data-cy="${T}%" `
      + `style="left:${L}%;top:${T}%;${bg}--r:${size.toFixed(1)}px"></span>`;
  }).join('');

  const svg = svgFrame(gridLines(W, H), { w: W, h: H, height, label });
  const yAxis = numAxisY(yMin, yMax, height);
  const xAxis = numAxisX(xMin, xMax);
  const crosshair = `<div class="purechart-crosshair" style="height:${Number(height)}px">`
    + `<div class="purechart-crosshair-v"></div><div class="purechart-crosshair-h"></div></div>`;
  const plot = `<div class="purechart-canvas">${svg}${crosshair}`
    + `<div class="purechart-points" style="height:${Number(height)}px">${dots}</div>`
    + `${xAxis}</div>`;
  return `<div class="purechart purechart--scatter" role="img" aria-label="${escAttr(label)}">`
    + `<div class="purechart-plot">${yAxis}${plot}</div>`
    + (opts.xLabel || opts.yLabel ? axisCaptions(opts.xLabel, opts.yLabel) : '')
    + `</div>`;
}

// Axis labels align to the same PAD inset as the points (max at PAD%, min at 100-PAD%).
/** @param {number} min @param {number} max @param {number} height @returns {string} */
function numAxisY(min, max, height) {
  const mid = Math.round((min + max) / 2);
  const tick = (/** @type {number} */ val, /** @type {string} */ pos) =>
    `<span class="purechart-axis-label purechart-axis-y" style="${pos}">${esc(val)}</span>`;
  return `<div class="purechart-axis-y-col" style="height:${Number(height)}px">`
    + tick(max, `top:${PAD}%`)
    + tick(mid, 'top:50%;transform:translateY(-50%)')
    + tick(min, `top:${100 - PAD}%;transform:translateY(-100%)`)
    + `</div>`;
}

/** @param {number} min @param {number} max @returns {string} */
function numAxisX(min, max) {
  const mid = Math.round((min + max) / 2);
  const span = (/** @type {number} */ val, /** @type {string} */ left, /** @type {string} */ align) =>
    `<span class="purechart-axis-label purechart-axis-x ${align}" style="left:${left}">${esc(val)}</span>`;
  return `<div class="purechart-axis-x-row">`
    + span(min, `${PAD}%`, 'purechart-axis-x--start')
    + span(mid, '50%', 'purechart-axis-x--mid')
    + span(max, `${100 - PAD}%`, 'purechart-axis-x--end')
    + `</div>`;
}

/** @param {string=} xLabel @param {string=} yLabel @returns {string} */
function axisCaptions(xLabel, yLabel) {
  return `<div class="purechart-axis-caption">`
    + (yLabel ? `<span>↕ ${esc(yLabel)}</span>` : '')
    + (xLabel ? `<span>↔ ${esc(xLabel)}</span>` : '')
    + `</div>`;
}
