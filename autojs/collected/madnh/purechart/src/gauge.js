// gauge.js — radial gauge (arc dial) for a SINGLE metric relative to max.
// 270° arc (from -135° to +135°): background track + progress arc + center text.
// preserve 'xMidYMid meet' to always stay circular.

import { esc, escAttr, svgFrame, emptyState, clamp01, polar } from './core.js';

const START = -135, END = 135; // 270° total

/**
 * Gauge / radial progress for a single value.
 * @param {number} value
 * @param {import('./types.js').GaugeOpts} [opts]
 * @returns {string} HTML
 * @example
 * el.innerHTML = gaugeChart(58, {
 *   max: 100, unit: '%', center: '58%',
 *   thresholds: [{ upTo: 95, color: 'var(--danger)' }, { upTo: 100, color: 'var(--accent)' }],
 * });
 */
export function gaugeChart(value, opts = {}) {
  const { max = 100, height = 160, label = 'Gauge', unit = '' } = opts;
  if (value == null || Number.isNaN(value)) return emptyState(opts.emptyText || 'No data.');

  const frac = clamp01(max ? value / max : 0);
  const color = pickColor(value, opts);
  const cx = 50, cy = 50, R = 42;
  const sw = 9; // arc thickness
  const valAngle = START + (END - START) * frac;

  const track = `<path class="purechart-gauge-track" d="${arc(cx, cy, R, START, END)}" `
    + `fill="none" stroke-width="${sw}" stroke-linecap="round"/>`;
  const prog = frac > 0
    ? `<path class="purechart-gauge-fill" d="${arc(cx, cy, R, START, valAngle)}" fill="none" `
      + `stroke="${escAttr(color)}" stroke-width="${sw}" stroke-linecap="round"/>`
    : '';

  const a11y = `${label}: ${value}${unit ? ' ' + unit : ''}`;
  const svg = svgFrame(track + prog, { w: 100, h: 100, height, preserve: 'xMidYMid meet', label: a11y });
  const centerText = opts.center != null ? opts.center : `${value}${unit ? ' ' + unit : ''}`;
  const center = `<div class="purechart-gauge-center" style="color:${escAttr(color)}">${esc(centerText)}</div>`;
  return `<div class="purechart purechart--gauge">`
    + `<div class="purechart-pie-wrap" style="width:${Number(height)}px;height:${Number(height)}px">${svg}${center}</div>`
    + `</div>`;
}

// pickColor: choose color by thresholds (ascending upTo) or opts.color, defaulting to --purechart-ok.
/** @param {number} value @param {import('./types.js').GaugeOpts} opts @returns {string} */
function pickColor(value, opts) {
  if (opts.thresholds) {
    for (const t of opts.thresholds) if (value <= t.upTo) return t.color;
    const last = opts.thresholds[opts.thresholds.length - 1];
    if (last) return last.color;
  }
  return opts.color || 'var(--purechart-ok)';
}

// arc: open stroked arc from a0→a1 (degrees).
/** @param {number} cx @param {number} cy @param {number} r @param {number} a0 @param {number} a1 @returns {string} */
function arc(cx, cy, r, a0, a1) {
  const f = (/** @type {number} */ x) => x.toFixed(2);
  const [x0, y0] = polar(cx, cy, r, a0);
  const [x1, y1] = polar(cx, cy, r, a1);
  const large = a1 - a0 > 180 ? 1 : 0;
  return `M${f(x0)} ${f(y0)} A${r} ${r} 0 ${large} 1 ${f(x1)} ${f(y1)}`;
}
