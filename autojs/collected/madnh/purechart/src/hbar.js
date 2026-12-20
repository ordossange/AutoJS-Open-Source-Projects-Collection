// hbar.js — HORIZONTAL bar chart (top-N ranking). Pure HTML (no SVG) so long labels
// display cleanly; each row has a data-tip for an instant tooltip.

import { esc, escAttr, emptyState, niceMax } from './core.js';

const PALETTE = [
  'var(--purechart-cat-1)', 'var(--purechart-cat-2)', 'var(--purechart-cat-3)',
  'var(--purechart-cat-4)', 'var(--purechart-cat-5)', 'var(--purechart-cat-6)',
];

/**
 * Horizontal bar / ranking chart. Keeps the input order (the caller does its own sorting).
 * @param {import('./types.js').HBarItem[]} items
 * @param {import('./types.js').HBarOpts} [opts]
 * @returns {string} HTML
 * @example
 * el.innerHTML = hbarChart([
 *   { label: 'github-prod', value: 128 },
 *   { label: 'stripe', value: 74 },
 * ], { unit: 'err' });
 */
export function hbarChart(items, opts = {}) {
  const { emptyText = 'No data.', label = 'Ranked bar chart', unit = '', valueFmt } = opts;
  if (!items || !items.length) return emptyState(emptyText);
  const max = opts.max != null ? opts.max : niceMax(items.map((it) => it.value || 0));

  /** @param {import('./types.js').HBarItem} it @param {number} i @returns {string} */
  const color = (it, i) => it.color || (it.className ? '' : PALETTE[i % PALETTE.length]);
  const rows = items.map((it, i) => {
    const val = it.value || 0;
    const pct = (val / max) * 100;
    const text = valueFmt ? valueFmt(it) : `${val}${unit ? ' ' + unit : ''}`;
    const c = color(it, i);
    const fillCls = it.className ? `purechart-hbar-fill ${escAttr(it.className)}` : 'purechart-hbar-fill';
    const style = c ? ` style="width:${pct.toFixed(2)}%;background:${escAttr(c)}"` : ` style="width:${pct.toFixed(2)}%"`;
    const tip = it.tip != null ? it.tip : `${it.label}: ${text}`;
    return `<div class="purechart-hbar-row" data-tip="${esc(tip)}">`
      + `<span class="purechart-hbar-label" title="${escAttr(it.label)}">${esc(it.label)}</span>`
      + `<div class="purechart-hbar-track"><div class="${fillCls}"${style}></div></div>`
      + `<span class="purechart-hbar-value">${esc(text)}</span>`
      + `</div>`;
  }).join('');

  return `<div class="purechart purechart--hbar" role="img" aria-label="${escAttr(label)}">${rows}</div>`;
}
