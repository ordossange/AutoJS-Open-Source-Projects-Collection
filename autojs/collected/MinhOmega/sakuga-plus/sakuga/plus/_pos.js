// Sakuga overlay helpers, shared by the overlay components (dialog, sheet, drawer, popover, hover card, menus, command, toaster).
// Load after /sakuga/sakuga.js. Everything lands on SakugaFX.ov.
//   place(panel, anchor, { side, align, gap, pad, fit }): put a position:fixed panel beside an element (or a point {x, y}); flips to the other
//     side when there is no room and shifts to stay on screen; fit caps its height to the room it has. Returns the side it used and the anchor's centre in panel coordinates.
//   lift(): overlays open in the browser's top layer (showModal, popover), which sits above any z-index, so they would cover the
//     effects canvas. lift() moves the canvas into the top layer above them. Call it after showing anything there.
//   box(el): centre in page coordinates plus the untransformed size (a panel mid-squash still reports its real size).
//   word(id, fallback): a lettering id, or the fallback when fx-extra.js is not loaded.
//   icon(name, fallback, opts): an SVG string from /sakuga/plus/icon.js (SakugaIcons.svg), or the fallback when it is not loaded.
//   focusables(root): what Tab can reach under root, including other sakuga-* controls (they delegate focus). tabbables(el): the same in Tab order.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first'); if (fx.ov) return;
const FLIP = { top: 'bottom', bottom: 'top', left: 'right', right: 'left' };

function place(el, anchor, { side = 'bottom', align = 'center', gap = 10, pad = 8, fit = false } = {}) {
  const a = anchor.getBoundingClientRect ? anchor.getBoundingClientRect() : { left: anchor.x, right: anchor.x, top: anchor.y, bottom: anchor.y, width: 0, height: 0 };
  // fit measures the natural height from scrollHeight: clearing max-height to measure (this runs every frame while a menu is open)
  // made the panel unscrollable for an instant, so the browser reset scrollTop to 0 and a long list snapped back to the top.
  let w = el.offsetWidth, h = fit ? el.scrollHeight + el.offsetHeight - el.clientHeight : el.offsetHeight; const W = document.documentElement.clientWidth, H = innerHeight;
  const room = { bottom: H - a.bottom, top: a.top, right: W - a.right, left: a.left }, need = (s) => (s === 'top' || s === 'bottom' ? h : w) + gap + pad;
  if (room[side] < need(side) && room[FLIP[side]] > room[side]) side = FLIP[side];
  const v = side === 'top' || side === 'bottom';
  if (fit && v && h > room[side] - gap - pad) { el.style.maxHeight = Math.max(80, room[side] - gap - pad) + 'px'; h = el.offsetHeight; }   // too tall for either side: shorten it (it scrolls)
  else if (fit) { el.style.maxHeight = ''; h = el.offsetHeight; }
  const len = v ? a.width : a.height, size = v ? w : h, start = v ? a.left : a.top;
  const m = align === 'start' ? start : align === 'end' ? start + len - size : start + (len - size) / 2;
  const n = side === 'bottom' ? a.bottom + gap : side === 'top' ? a.top - gap - h : side === 'right' ? a.right + gap : a.left - gap - w;
  const x = Math.round(Math.max(pad, Math.min(v ? m : n, W - w - pad))), y = Math.round(Math.max(pad, Math.min(v ? n : m, H - h - pad)));
  el.style.left = x + 'px'; el.style.top = y + 'px';
  return { side, x, y, w, h, ax: a.left + a.width / 2 - x, ay: a.top + a.height / 2 - y };
}

function lift() {
  if (fx.calm) return; fx.ticks(-1e4, -1e4, { n: 0, life: 0.01 });   // makes sure the canvas exists
  const c = document.querySelector('canvas.sakuga-fx'); if (!c || !c.showPopover) return;
  if (!c.popover) { c.popover = 'manual'; Object.assign(c.style, { margin: '0', border: '0', padding: '0', background: 'transparent', overflow: 'visible' }); }
  if (c.matches(':popover-open')) c.hidePopover(); c.showPopover();
}

const box = (el) => { const r = el.getBoundingClientRect(); return { x: r.left + scrollX + r.width / 2, y: r.top + scrollY + r.height / 2, w: el.offsetWidth, h: el.offsetHeight }; };
const word = (id, alt) => (fx.WORDS && fx.WORDS[id] ? id : alt);
const icon = (name, alt = '', o) => window.SakugaIcons?.svg(name, o) || alt;
const SEL = 'button,[href],input,select,textarea,[tabindex],[contenteditable="true"],summary';
const ok = (el) => (el.matches(SEL) ? el.tabIndex >= 0 : !!el.shadowRoot?.delegatesFocus) && !el.disabled && !el.closest('[inert],[hidden]') && el.getClientRects().length > 0;
const focusables = (root) => [...root.querySelectorAll('*')].filter(ok);
// the same, in the order Tab visits them through shadow roots and slots (for wrapping Tab inside a modal)
function tabbables(n, out = []) {
  const kids = n.localName === 'slot' ? n.assignedElements({ flatten: true }) : n.shadowRoot && !n.shadowRoot.delegatesFocus ? n.shadowRoot.children : n.children;
  for (const c of kids) { if (ok(c)) out.push(c); if (!c.shadowRoot?.delegatesFocus) tabbables(c, out); } return out;
}

fx.ov = { place, lift, box, word, icon, focusables, tabbables };
})();
