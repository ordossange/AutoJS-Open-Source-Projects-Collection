// tooltip.js — INSTANT tooltip for charts, replacing the native <title> (which is slow
// and does not emphasize the object). A single shared controller for every `.chart` on the
// page via event delegation → works for both the pure functions and <purechart-chart>.
//
// Contract: every hoverable object carries a data-tip="<text>" attribute and sits
// inside a .chart element. Highlighting the hovered cell is done with CSS :hover (see
// chart.css) — this file only handles the text bubble.
//
// Browser-only (touches document). node:test imports bar/heatmap directly, so it never
// loads this file.

/** @type {HTMLDivElement | null} */
let tipEl = null;
/** @type {Element | null} */
let active = null;

/** @returns {HTMLDivElement} */
function box() {
  if (tipEl) return tipEl;
  tipEl = document.createElement('div');
  tipEl.className = 'purechart-tooltip';
  tipEl.setAttribute('role', 'tooltip');
  tipEl.hidden = true;
  document.body.appendChild(tipEl);
  return tipEl;
}

// Position next to the cursor, flipping back if it overflows the right/bottom edge.
/** @param {number} x @param {number} y */
function place(x, y) {
  const t = box();
  const off = 12;
  const r = t.getBoundingClientRect();
  let left = x + off;
  let top = y + off;
  if (left + r.width + off > window.innerWidth) left = x - r.width - off;
  if (top + r.height + off > window.innerHeight) top = y - r.height - off;
  t.style.left = Math.max(4, left) + 'px';
  t.style.top = Math.max(4, top) + 'px';
}

// Find the nearest hoverable object that has data-tip and belongs to a .chart.
/** @param {EventTarget | null} node @returns {Element | null} */
function targetOf(node) {
  if (!(node instanceof Element)) return null;
  const el = node.closest('[data-tip]');
  return el && el.closest('.purechart') ? el : null;
}

/** @type {Element | null} */
let activeChart = null;

// highlightAxes: reveal + emphasize the axis label at the same index as the hovered object.
// The object carries data-col / data-row; axis labels carry data-axis-x / data-axis-y.
/** @param {Element} target */
function highlightAxes(target) {
  clearAxes();
  const chart = target.closest('.purechart');
  if (!chart) return;
  activeChart = chart;
  const col = target.getAttribute('data-col');
  const row = target.getAttribute('data-row');
  if (col != null) chart.querySelectorAll(`[data-axis-x="${col}"]`).forEach((e) => e.classList.add('is-active'));
  if (row != null) chart.querySelectorAll(`[data-axis-y="${row}"]`).forEach((e) => e.classList.add('is-active'));

  // Horizontal guide line at the value level (vertical position) — to compare against other columns.
  const guideTop = target.getAttribute('data-guide-top');
  const guide = guideTop != null
    ? /** @type {HTMLElement | null} */ (chart.querySelector('.purechart-guide'))
    : null;
  if (guide) {
    guide.style.top = guideTop + '%';
    const val = guide.querySelector('.purechart-guide-value');
    if (val) val.textContent = target.getAttribute('data-guide-value') || '';
    guide.classList.add('is-active');
  }

  // Vertical + horizontal crosshair through the point (scatter): the object carries data-cx (left%) / data-cy (top%).
  const cx = target.getAttribute('data-cx');
  const cy = target.getAttribute('data-cy');
  const cross = (cx != null || cy != null)
    ? /** @type {HTMLElement | null} */ (chart.querySelector('.purechart-crosshair'))
    : null;
  if (cross) {
    const vl = /** @type {HTMLElement | null} */ (cross.querySelector('.purechart-crosshair-v'));
    const hl = /** @type {HTMLElement | null} */ (cross.querySelector('.purechart-crosshair-h'));
    if (vl && cx != null) vl.style.left = cx;
    if (hl && cy != null) hl.style.top = cy;
    cross.classList.add('is-active');
  }
}

function clearAxes() {
  if (!activeChart) return;
  activeChart.querySelectorAll('.purechart-tick.is-active').forEach((e) => e.classList.remove('is-active'));
  const guide = activeChart.querySelector('.purechart-guide.is-active');
  if (guide) guide.classList.remove('is-active');
  const cross = activeChart.querySelector('.purechart-crosshair.is-active');
  if (cross) cross.classList.remove('is-active');
  activeChart = null;
}

// ---- Series emphasis: hover one segment → emphasize that series across every column, dim the others.
/** @type {Element | null} */
let emphChart = null;
/** @type {string | null} */
let emphKey = null;

/** @param {PointerEvent} e @param {Element} tgt */
function updateEmphasis(e, tgt) {
  const chart = tgt.closest('.purechart');
  const segEl = e.target instanceof Element ? e.target.closest('.purechart-series[data-series]') : null;
  const key = segEl && chart && segEl.closest('.purechart') === chart ? segEl.getAttribute('data-series') : null;
  if (chart === emphChart && key === emphKey) return; // unchanged → don't touch the DOM
  clearEmphasis();
  if (!chart || !key || chart.classList.contains('purechart--emphasis-off')) return;
  emphChart = chart;
  emphKey = key;
  chart.classList.add('purechart--emphasize');
  chart.querySelectorAll('.purechart-series').forEach((r) =>
    r.classList.toggle('is-emphasis', r.getAttribute('data-series') === key));
}

function clearEmphasis() {
  if (!emphChart) return;
  emphChart.classList.remove('purechart--emphasize');
  emphChart.querySelectorAll('.purechart-series.is-emphasis').forEach((r) => r.classList.remove('is-emphasis'));
  emphChart = null;
  emphKey = null;
}

function hide() {
  active = null;
  clearAxes();
  clearEmphasis();
  if (tipEl) tipEl.hidden = true;
}

// pointerover + pointermove share this: show immediately, swap content when moving to another object.
/** @param {PointerEvent} e */
function handle(e) {
  const tgt = targetOf(e.target);
  if (!tgt) { if (active) hide(); return; }
  if (tgt !== active) {
    active = tgt;
    const t = box();
    t.textContent = tgt.getAttribute('data-tip') || '';
    t.hidden = false;
    highlightAxes(tgt);
  }
  updateEmphasis(e, tgt); // on every move: the series under the cursor may change within the same column
  place(e.clientX, e.clientY);
}

/** @param {PointerEvent} e */
function onOut(e) {
  if (!active) return;
  // only hide when leaving the active object entirely (not when moving into a child of it)
  const to = e.relatedTarget;
  if (!(to instanceof Node) || !active.contains(to)) {
    if (targetOf(to) !== active) hide();
  }
}

if (typeof document !== 'undefined') {
  document.addEventListener('pointerover', handle, { passive: true });
  document.addEventListener('pointermove', handle, { passive: true });
  document.addEventListener('pointerout', onOut, { passive: true });
  // scroll / tab switch / page hidden → hide the tooltip so it doesn't get "stuck" on screen.
  document.addEventListener('scroll', hide, { passive: true, capture: true });
  window.addEventListener('blur', hide);
}
