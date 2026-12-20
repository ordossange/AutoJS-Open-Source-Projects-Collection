// combo.js — combined BAR + LINE chart (combo chart), pure SVG.
// Shares the coordinate system with bar/line so they compose naturally. Supports DUAL AXIS: bars on
// the left axis, lines on the right axis (e.g. counts vs percentage rate).
// Interaction: hover a band → tooltip for every series (bars + lines) + vertical crosshair +
// a horizontal guide line for each line + reveal the time-axis label.

import {
  esc, escAttr, svgFrame, gridLines, valueAxis, timeAxis, emptyState, niceMax, PLOT_TOP,
} from './core.js';

const W = 100, H = 40, GAP = 0.4;
const HD = H - PLOT_TOP; // plot area height (leaving headroom on top)

/**
 * Combined bar + line chart (combo), with dual-axis support.
 * @param {import('./types.js').Bucket[]} buckets
 * @param {import('./types.js').ComboOpts} [opts]
 * @returns {string} HTML
 * @example
 * // Count bars (left axis) + percentage rate line (right axis)
 * el.innerHTML = comboChart(buckets, {
 *   bars: [{ key: 'ok', className: 'purechart-series--ok' },
 *          { key: 'error', className: 'purechart-series--error' }],
 *   lines: [{ key: 'rate', label: 'success %', color: 'var(--amber)' }],
 *   dualAxis: true, rightMax: 100,
 * });
 */
export function comboChart(buckets, opts = {}) {
  const {
    bars = [], lines = [], grouped = false, dualAxis = false,
    height = 120, emptyText = 'No data.', axis = true, stepSecs, label = 'Combo chart',
  } = opts;
  if (!buckets || !buckets.length || (!bars.length && !lines.length)) return emptyState(emptyText);

  /** @param {import('./types.js').Bucket} b @returns {number} */
  const colTotal = (b) => bars.reduce((s, seg) => s + (b[seg.key] || 0), 0);
  const barMax = opts.leftMax || (grouped
    ? niceMax(buckets.flatMap((b) => bars.map((s) => b[s.key] || 0)))
    : niceMax(buckets.map(colTotal)));
  const lineMax = opts.rightMax || (dualAxis
    ? niceMax(buckets.flatMap((b) => lines.map((s) => b[s.key] || 0)))
    : barMax);
  const step = stepSecs || (buckets.length > 1 ? buckets[1].t - buckets[0].t : 3600);

  const n = buckets.length;
  const bw = (W - GAP * (n - 1)) / n;
  /** @param {number} i @returns {number} */
  const xCenter = (i) => i * (bw + GAP) + bw / 2;
  /** @param {number} v @returns {number} */
  const yLine = (v) => H - (v / lineMax) * HD;

  // Bars (left axis)
  const cols = buckets.map((b, i) => {
    const x = i * (bw + GAP);
    let rects;
    if (grouped) {
      const sw = bw / bars.length;
      rects = bars.map((seg, k) => {
        const h = ((b[seg.key] || 0) / barMax) * HD;
        return h <= 0 ? '' : rectEl(x + k * sw, H - h, sw, h, seg);
      }).join('');
    } else {
      let yTop = H;
      rects = bars.map((seg) => {
        const h = ((b[seg.key] || 0) / barMax) * HD;
        yTop -= h;
        return h <= 0 ? '' : rectEl(x, yTop, bw, h, seg);
      }).join('');
    }
    return `<g class="purechart-col">${rects}</g>`;
  }).join('');

  // Lines (right axis if dualAxis), points aligned to column centers.
  const paths = lines.map((s) => {
    const pts = buckets.map((b, i) => `${xCenter(i).toFixed(2)},${yLine(b[s.key] || 0).toFixed(2)}`).join(' ');
    const cls = s.className ? `purechart-line ${escAttr(s.className)}` : 'purechart-line';
    const stroke = s.color ? ` style="stroke:${escAttr(s.color)}"` : '';
    return `<polyline class="${cls}" points="${pts}" fill="none"${stroke} vector-effect="non-scaling-stroke"/>`;
  }).join('');

  // Hover band: tooltip for every series + vertical crosshair + horizontal guide for each line.
  const allSeries = [...bars, ...lines];
  const bands = buckets.map((b, i) => {
    const cx = xCenter(i);
    const hitLeft = Math.max(0, i * (bw + GAP) - GAP / 2);
    const parts = allSeries.map((s) => `${b[s.key] || 0} ${s.label || s.key}`).join(', ');
    const when = b.t != null ? `${new Date(b.t * 1000).toLocaleString()} — ` : '';
    const hg = lines.map((s) => {
      const y = yLine(b[s.key] || 0).toFixed(2);
      const cls = s.className ? `purechart-hguide ${escAttr(s.className)}` : 'purechart-hguide';
      const st = s.color ? ` style="stroke:${escAttr(s.color)}"` : '';
      return `<line class="${cls}" x1="0" y1="${y}" x2="${W}" y2="${y}"${st} vector-effect="non-scaling-stroke"/>`;
    }).join('');
    return `<g class="purechart-xband" data-col="${i}" data-tip="${esc(when + parts)}">`
      + `<rect class="purechart-xband-hit" x="${hitLeft.toFixed(2)}" y="0" width="${(bw + GAP).toFixed(2)}" height="${H}"/>`
      + hg
      + `<line class="purechart-vguide" x1="${cx.toFixed(2)}" y1="0" x2="${cx.toFixed(2)}" y2="${H}" vector-effect="non-scaling-stroke"/>`
      + `</g>`;
  }).join('');

  const svg = svgFrame(gridLines(W, H, PLOT_TOP) + cols + paths + bands, { w: W, h: H, height, label });
  const padFrac = PLOT_TOP / H;
  const rightAx = dualAxis ? valueAxis(lineMax, height, { side: 'right', padFrac }) : '';
  return `<div class="purechart purechart--combo">`
    + `<div class="purechart-plot">`
    + valueAxis(barMax, height, { padFrac })
    + `<div class="purechart-canvas">${svg}${axis ? timeAxis(buckets, step) : ''}</div>`
    + rightAx
    + `</div></div>`;
}

/**
 * @param {number} x @param {number} y @param {number} w @param {number} h
 * @param {import('./types.js').Series} seg
 * @returns {string}
 */
function rectEl(x, y, w, h, seg) {
  const cls = seg.className ? `purechart-series ${escAttr(seg.className)}` : 'purechart-series';
  const style = seg.color ? ` style="fill:${escAttr(seg.color)}"` : '';
  const op = seg.opacity != null ? ` opacity="${Number(seg.opacity)}"` : '';
  return `<rect class="${cls}" data-series="${escAttr(seg.key)}" x="${x.toFixed(2)}" y="${y.toFixed(2)}" `
    + `width="${w.toFixed(2)}" height="${h.toFixed(2)}"${style}${op}/>`;
}
