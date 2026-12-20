// presets.js — domain-specific wrappers + general utilities around charts.
// Kept separate from core/bar/heatmap so the generic part stays free of specific business logic.

import { esc } from './core.js';
import { barChart } from './bar.js';

// Standard delivery series: ok (green) / error (red). Colors are decided by the CSS class.
export const DELIVERY_SERIES = [
  { key: 'ok', label: 'ok', className: 'purechart-series--ok' },
  { key: 'error', label: 'error', className: 'purechart-series--error' },
];

/**
 * Dashboard helper: data [{t, ok, error}] → stacked ok/error bars.
 * @param {Array<{t:number, ok?:number, error?:number}>} series
 * @param {number} [stepSecs]  bucket width (seconds)
 * @returns {string} HTML
 * @example
 * el.innerHTML = deliveryBarChart(resp.data.series, 3600);
 */
export function deliveryBarChart(series, stepSecs) {
  return barChart(series, DELIVERY_SERIES, {
    emptyText: 'No deliveries in this window.',
    stepSecs,
    label: 'Deliveries over time',
  });
}

/**
 * A legend row for a list of series/slices.
 * @param {Array<{key?:string, label?:string, className?:string, color?:string}>} series
 * @returns {string} HTML
 * @example
 * el.innerHTML = chartLegend([
 *   { label: 'ok', className: 'purechart-series--ok' },
 *   { label: 'error', className: 'purechart-series--error' },
 * ]);
 */
export function chartLegend(series) {
  const items = series.map((seg) => {
    const cls = seg.className ? ` ${esc(seg.className)}` : '';
    const style = seg.color ? ` style="background:${esc(seg.color)}"` : '';
    return `<span class="purechart-legend-item">`
      + `<span class="purechart-legend-swatch${cls}"${style}></span>`
      + `${esc(seg.label || seg.key)}</span>`;
  }).join('');
  return `<span class="purechart-legend">${items}</span>`;
}
