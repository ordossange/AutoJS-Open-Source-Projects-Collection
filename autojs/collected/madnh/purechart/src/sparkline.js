// sparkline.js — mini line (no axes, no background, no interaction) for embedding
// in a KPI card or in individual table rows.

import { escAttr, niceMax } from './core.js';

/**
 * Sparkline (small trend line).
 * @param {number[]} values
 * @param {import('./types.js').SparkOpts} [opts]
 * @returns {string} HTML (a single inline <svg>)
 * @example
 * el.innerHTML = sparkline([3, 5, 2, 8, 6, 9], { area: true });
 */
export function sparkline(values, opts = {}) {
  const { width = 120, height = 28, area = false, dot = true } = opts;
  if (!values || !values.length) return `<svg class="purechart-spark" width="${Number(width)}" height="${Number(height)}"></svg>`;

  const W = 100, H = 30, PAD = 2;
  const HD = H - PAD * 2;
  const n = values.length;
  const min = opts.min != null ? opts.min : Math.min(...values);
  const max = opts.max != null ? opts.max : niceMax(values);
  const span = max - min || 1;
  /** @param {number} i @returns {number} */
  const xAt = (i) => (n === 1 ? W / 2 : (i / (n - 1)) * W);
  /** @param {number} v @returns {number} */
  const yAt = (v) => PAD + (1 - (v - min) / span) * HD;

  const pts = values.map((v, i) => `${xAt(i).toFixed(2)},${yAt(v).toFixed(2)}`).join(' ');
  const stroke = opts.color ? ` style="stroke:${escAttr(opts.color)}"` : '';
  const areaEl = area
    ? `<polygon class="purechart-spark-area" points="${xAt(0).toFixed(2)},${H} ${pts} ${xAt(n - 1).toFixed(2)},${H}"`
      + `${opts.color ? ` style="fill:${escAttr(opts.color)}"` : ''}/>`
    : '';
  const last = dot
    ? `<circle class="purechart-spark-dot" cx="${xAt(n - 1).toFixed(2)}" cy="${yAt(values[n - 1]).toFixed(2)}" r="1.6"`
      + `${opts.color ? ` style="fill:${escAttr(opts.color)}"` : ''}/>`
    : '';

  return `<svg class="purechart-spark" viewBox="0 0 ${W} ${H}" width="${Number(width)}" height="${Number(height)}" `
    + `preserveAspectRatio="none" aria-hidden="true">`
    + areaEl
    + `<polyline class="purechart-spark-line" points="${pts}" fill="none"${stroke} vector-effect="non-scaling-stroke"/>`
    + last
    + `</svg>`;
}
