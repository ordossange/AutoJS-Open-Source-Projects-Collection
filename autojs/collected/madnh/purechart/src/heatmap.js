// heatmap.js — 2-D heatmap (rows×cols grid), pure SVG.
// Each cell carries a normalized intensity [0..1] pushed into the CSS var --i; the color is
// interpolated by CSS via color-mix() (themeable) — JS does NOT compute the color.
// Useful for quickly spotting active time windows (e.g. weekday × hour).

import {
  esc, svgFrame, categoryAxisX, categoryAxisY, emptyState, normalize,
} from './core.js';

/**
 * 2-D heatmap (rows×cols grid). Tooltip precedence: cell.tip > opts.tip > default.
 * @param {import('./types.js').HeatCell[]} cells   or use matrixToCells()
 * @param {import('./types.js').HeatmapOpts} [opts]
 * @returns {string} HTML
 * @example
 * // Activity by weekday × hour
 * const DAYS = ['Mon','Tue','Wed','Thu','Fri','Sat','Sun'];
 * const HOURS = Array.from({ length: 24 }, (_, h) => String(h));
 * el.innerHTML = heatmapChart(matrixToCells(matrix), {
 *   rowLabels: DAYS, colLabels: HOURS, colLabelEvery: 6, unit: 'req',
 *   tip: (c) => `${DAYS[c.y]} ${c.x}:00 — ${c.value} req`,
 * });
 */
export function heatmapChart(cells, opts = {}) {
  const {
    rowLabels, colLabels, min = 0, height = 160,
    emptyText = 'No data.', label = 'Activity heatmap', unit = '', tip,
  } = opts;
  if (!cells || !cells.length) return emptyState(emptyText);

  const cols = opts.cols || (colLabels ? colLabels.length : maxIndex(cells, 'x') + 1);
  const rows = opts.rows || (rowLabels ? rowLabels.length : maxIndex(cells, 'y') + 1);
  const max = opts.max != null ? opts.max : Math.max(min + 1, ...cells.map((c) => c.value || 0));

  const G = 0.08; // gap between cells (viewBox units)
  const rects = cells.map((c) => {
    const value = c.value || 0;
    const i = normalize(value, min, max);
    // Displayed axis labels may be sparse/empty; the tooltip uses the label if present, otherwise
    // falls back to the cell index (real hour/day) — so no empty string slips into the tooltip.
    const colL = labelOr(colLabels, c.x);
    const rowL = labelOr(rowLabels, c.y);
    const cellTip = c.tip != null ? c.tip
      : typeof tip === 'function'
        ? tip(c, { rowLabel: rowL, colLabel: colL, value, rowIndex: c.y, colIndex: c.x })
        : `${rowL} · ${colL}: ${value}${unit ? ' ' + unit : ''}`;
    // data-col/data-row: links the cell to the axis label with the same index on hover (cross-axis).
    return `<g class="purechart-cell-g" data-col="${c.x}" data-row="${c.y}" data-tip="${esc(cellTip)}">`
      + `<rect class="purechart-cell" style="--i:${i.toFixed(3)}" `
      + `x="${(c.x + G).toFixed(3)}" y="${(c.y + G).toFixed(3)}" `
      + `width="${(1 - 2 * G).toFixed(3)}" height="${(1 - 2 * G).toFixed(3)}" `
      + `rx="0.12"/></g>`;
  }).join('');

  // Column labels (hours) are usually many → only some are major (shown by default), the rest minor
  // (hidden, shown on hover). By default it auto-spaces to ~≤8 major labels. Rows (days) are few → show all.
  const colEvery = opts.colLabelEvery || Math.max(1, Math.ceil(cols / 8));
  const rowEvery = opts.rowLabelEvery || 1;

  const svg = svgFrame(rects, { w: cols, h: rows, height, label });
  return `<div class="purechart purechart--heatmap">`
    + `<div class="purechart-plot">`
    + (rowLabels ? categoryAxisY(rowLabels, height, { every: rowEvery }) : '')
    + `<div class="purechart-canvas">${svg}${colLabels ? categoryAxisX(colLabels, { every: colEvery }) : ''}</div>`
    + `</div></div>`;
}

/**
 * Utility: matrix [row][col] → list of cells for heatmapChart.
 * @param {number[][]} matrix
 * @returns {import('./types.js').HeatCell[]}
 * @example
 * const cells = matrixToCells([[1, 2], [3, 4]]);
 * // [{x:0,y:0,value:1},{x:1,y:0,value:2},{x:0,y:1,value:3},{x:1,y:1,value:4}]
 */
export function matrixToCells(matrix) {
  /** @type {import('./types.js').HeatCell[]} */
  const cells = [];
  matrix.forEach((row, y) => row.forEach((value, x) => cells.push({ x, y, value })));
  return cells;
}

/**
 * @param {import('./types.js').HeatCell[]} cells
 * @param {'x'|'y'} key
 * @returns {number}
 */
function maxIndex(cells, key) {
  return cells.reduce((m, c) => Math.max(m, c[key] || 0), 0);
}

// labelOr: the label at index if it has content; otherwise (missing/empty) returns the index.
/**
 * @param {Array<string|number>|undefined} labels
 * @param {number} index
 * @returns {string|number}
 */
function labelOr(labels, index) {
  const v = labels && labels[index];
  return v == null || v === '' ? index : v;
}
