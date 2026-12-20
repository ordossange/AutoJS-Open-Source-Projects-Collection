// line.js — line chart (multi-series over time), pure SVG.
// Same data shape as bar (buckets [{t, ...key}]) so you can swap easily between the two.
// Interaction: hover a bucket's vertical band → vertical crosshair + tooltip for every series +
// reveal the time-axis label (cross-axis), all instant.

import {
  esc, escAttr, svgFrame, gridLines, valueAxis, timeAxis, emptyState, niceMax, PLOT_TOP,
} from './core.js';

const W = 100, H = 40;
const HD = H - PLOT_TOP; // plot area height (leaving headroom on top)

/**
 * Line chart (multi-series over time). Same data shape as bar.
 * @param {import('./types.js').Bucket[]} buckets
 * @param {import('./types.js').Series[]} series
 * @param {import('./types.js').LineOpts} [opts]
 * @returns {string} HTML
 * @example
 * el.innerHTML = lineChart(
 *   [{ t: 1735689600, ok: 40 }, { t: 1735693200, ok: 52 }],
 *   [{ key: 'ok', label: 'ok', className: 'purechart-series--ok' }],
 *   { area: true, stepSecs: 3600 },
 * );
 */
export function lineChart(buckets, series, opts = {}) {
  const {
    height = 120, emptyText = 'No data.', axis = true, stepSecs, area = false, label = 'Line chart',
  } = opts;
  if (!buckets || !buckets.length) return emptyState(emptyText);

  const max = niceMax(buckets.flatMap((b) => series.map((s) => b[s.key] || 0)));
  const step = stepSecs || (buckets.length > 1 ? buckets[1].t - buckets[0].t : 3600);
  const n = buckets.length;
  /** @param {number} i @returns {number} */
  const xAt = (i) => (n === 1 ? W / 2 : (i / (n - 1)) * W);
  /** @param {number} v @returns {number} */
  const yAt = (v) => H - (v / max) * HD;

  const paths = series.map((s) => {
    const pts = buckets.map((b, i) => `${xAt(i).toFixed(2)},${yAt(b[s.key] || 0).toFixed(2)}`).join(' ');
    const cls = s.className ? `purechart-line ${escAttr(s.className)}` : 'purechart-line';
    const stroke = s.color ? ` style="stroke:${escAttr(s.color)}"` : '';
    const areaEl = area
      ? `<polygon class="purechart-area${s.className ? ' ' + escAttr(s.className) : ''}" `
        + `points="${xAt(0).toFixed(2)},${H} ${pts} ${xAt(n - 1).toFixed(2)},${H}"`
        + `${s.color ? ` style="fill:${escAttr(s.color)}"` : ''}/>`
      : '';
    return areaEl + `<polyline class="${cls}" points="${pts}" fill="none"${stroke} vector-effect="non-scaling-stroke"/>`;
  }).join('');

  // Hover band for each bucket: transparent mouse-catch area + vertical guide line (crosshair).
  const bands = buckets.map((b, i) => {
    const xc = xAt(i);
    const left = i === 0 ? 0 : (xAt(i - 1) + xc) / 2;
    const right = i === n - 1 ? W : (xc + xAt(i + 1)) / 2;
    const parts = series.map((s) => `${b[s.key] || 0} ${s.label || s.key}`).join(', ');
    const when = b.t != null ? `${new Date(b.t * 1000).toLocaleString()} — ` : '';
    // HORIZONTAL guide line for each series at this bucket (value level), colored per series.
    // Its intersection with the VERTICAL guide = the exact point position. Revealed on band hover (pure CSS).
    const hguides = series.map((s) => {
      const y = yAt(b[s.key] || 0).toFixed(2);
      const cls = s.className ? `purechart-hguide ${escAttr(s.className)}` : 'purechart-hguide';
      const stroke = s.color ? ` style="stroke:${escAttr(s.color)}"` : '';
      return `<line class="${cls}" x1="0" y1="${y}" x2="${W}" y2="${y}"${stroke} vector-effect="non-scaling-stroke"/>`;
    }).join('');
    return `<g class="purechart-xband" data-col="${i}" data-tip="${esc(when + parts)}">`
      + `<rect class="purechart-xband-hit" x="${left.toFixed(2)}" y="0" width="${(right - left).toFixed(2)}" height="${H}"/>`
      + hguides
      + `<line class="purechart-vguide" x1="${xc.toFixed(2)}" y1="0" x2="${xc.toFixed(2)}" y2="${H}" vector-effect="non-scaling-stroke"/>`
      + `</g>`;
  }).join('');

  const svg = svgFrame(gridLines(W, H, PLOT_TOP) + paths + bands, { w: W, h: H, height, label });
  return `<div class="purechart purechart--line">`
    + `<div class="purechart-plot">`
    + valueAxis(max, height, { padFrac: PLOT_TOP / H })
    + `<div class="purechart-canvas">${svg}${axis ? timeAxis(buckets, step) : ''}</div>`
    + `</div></div>`;
}
