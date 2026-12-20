// pie.js — pie / donut chart, pure SVG.
// preserve='xMidYMid meet' keeps the shape CIRCULAR (not distorted like stretched charts).
// Slice color comes from slice.color, or the --purechart-cat-* palette (themeable) by index.

import { esc, escAttr, svgFrame, emptyState, polar } from './core.js';

const PALETTE = [
  'var(--purechart-cat-1)', 'var(--purechart-cat-2)', 'var(--purechart-cat-3)',
  'var(--purechart-cat-4)', 'var(--purechart-cat-5)', 'var(--purechart-cat-6)',
];

/**
 * Pie / donut chart. Stays circular thanks to preserveAspectRatio='xMidYMid meet'.
 * @param {import('./types.js').PieSlice[]} slices
 * @param {import('./types.js').PieOpts} [opts]
 * @returns {string} HTML
 * @example
 * // Basic pie (colors taken automatically from the --purechart-cat-* palette)
 * el.innerHTML = pieChart([
 *   { label: '2xx', value: 812 },
 *   { label: '4xx', value: 96 },
 *   { label: '5xx', value: 41 },
 * ], { unit: 'req' });
 * @example
 * // Donut with a total in the center
 * pieChart(slices, { donut: 0.62, center: '949\nreq', unit: 'req' });
 */
export function pieChart(slices, opts = {}) {
  const {
    height = 200, emptyText = 'No data.', label = 'Pie chart',
    donut = 0, legend = true, unit = '',
  } = opts;
  if (!slices || !slices.length) return emptyState(emptyText);
  const total = slices.reduce((s, x) => s + (x.value || 0), 0);
  if (total <= 0) return emptyState(emptyText);

  const cx = 50, cy = 50, R = 49;
  const r2 = Math.max(0, Math.min(0.95, donut)) * R;
  /** @param {import('./types.js').PieSlice} s @param {number} i @returns {string} */
  const colorOf = (s, i) => s.color || PALETTE[i % PALETTE.length];

  let a0 = 0;
  const segs = slices.map((s, i) => {
    const val = s.value || 0;
    const frac = val / total;
    const pct = Math.round(frac * 100);
    const color = colorOf(s, i);
    const tip = s.tip != null ? s.tip : `${s.label != null ? s.label : i}: ${val}${unit ? ' ' + unit : ''} (${pct}%)`;
    const attrs = `class="purechart-slice" style="fill:${escAttr(color)}" `
      + `data-slice="${escAttr(s.key || s.label || i)}" data-tip="${esc(tip)}"`;
    let el;
    if (frac >= 1) {
      // 1 slice takes the whole → full circle (a ring if donut: the hole is filled with the surface color).
      el = `<circle ${attrs} cx="${cx}" cy="${cy}" r="${R}"/>`;
      if (r2 > 0) el += `<circle cx="${cx}" cy="${cy}" r="${r2}" fill="var(--purechart-surface)"/>`;
    } else {
      el = `<path ${attrs} d="${arcPath(cx, cy, R, r2, a0, a0 + frac * 360)}"/>`;
    }
    a0 += frac * 360;
    return el;
  }).join('');

  const svg = svgFrame(segs, { w: 100, h: 100, height, preserve: 'xMidYMid meet', label });
  const center = r2 > 0 && opts.center != null ? `<div class="purechart-pie-center">${esc(opts.center)}</div>` : '';
  const wrap = `<div class="purechart-pie-wrap" style="width:${Number(height)}px;height:${Number(height)}px">${svg}${center}</div>`;
  const leg = legend ? pieLegend(slices, colorOf, total, unit) : '';
  return `<div class="purechart purechart--pie">${wrap}${leg}</div>`;
}

/**
 * @param {import('./types.js').PieSlice[]} slices
 * @param {(s: import('./types.js').PieSlice, i: number) => string} colorOf
 * @param {number} total
 * @param {string} unit
 * @returns {string}
 */
function pieLegend(slices, colorOf, total, unit) {
  const items = slices.map((s, i) => {
    const val = s.value || 0;
    const pct = total ? Math.round((val / total) * 100) : 0;
    return `<span class="purechart-legend-item">`
      + `<span class="purechart-legend-swatch" style="background:${escAttr(colorOf(s, i))}"></span>`
      + `${esc(s.label != null ? s.label : i)} `
      + `<span class="purechart-legend-muted">${esc(val)}${unit ? ' ' + esc(unit) : ''} · ${pct}%</span></span>`;
  }).join('');
  return `<div class="purechart-legend purechart-legend--col">${items}</div>`;
}

// arcPath: pie wedge (r2=0) or donut ring segment (r2>0) from angle a0→a1 (degrees).
/**
 * @param {number} cx @param {number} cy @param {number} R @param {number} r2
 * @param {number} a0 @param {number} a1
 * @returns {string}
 */
function arcPath(cx, cy, R, r2, a0, a1) {
  /** @param {number} x @returns {string} */
  const f = (x) => x.toFixed(2);
  const large = a1 - a0 > 180 ? 1 : 0;
  const [x0, y0] = polar(cx, cy, R, a0);
  const [x1, y1] = polar(cx, cy, R, a1);
  if (r2 > 0) {
    const [u1, v1] = polar(cx, cy, r2, a1);
    const [u0, v0] = polar(cx, cy, r2, a0);
    return `M${f(x0)} ${f(y0)} A${R} ${R} 0 ${large} 1 ${f(x1)} ${f(y1)} `
      + `L${f(u1)} ${f(v1)} A${r2} ${r2} 0 ${large} 0 ${f(u0)} ${f(v0)} Z`;
  }
  return `M${cx} ${cy} L${f(x0)} ${f(y0)} A${R} ${R} 0 ${large} 1 ${f(x1)} ${f(y1)} Z`;
}
