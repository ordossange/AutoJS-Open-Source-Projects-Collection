// Sakuga Table: dresses an ordinary <table> put inside it, and makes its headers sort. Plain at rest.
// A sort is the beat: the arrow flips over on a spring, the rows slide to their new places on springs (each from where it was),
// and カチッ lands by the header with wedges.
// The table stays in your page (light DOM), so its semantics, links and styles are yours; the look comes from a small stylesheet
// this file adds to the page once, scoped to sakuga-table.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, ticks, sfx, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const ARROW = () => icon('arrow-up', { size: 14, cls: 'sk-arrow' }, '<svg class="sk-arrow" viewBox="0 0 12 12" aria-hidden="true"><path d="M6 10V2.5M2.5 5.5L6 2l3.5 3.5"/></svg>');
const num = (s) => (/^[\s$€£¥₫+\-−]*[\d.,]+\s*[%kKmM₫đ]?$/.test(s) ? parseFloat(s.replace('−', '-').replace(/[^\d.\-]/g, '')) : NaN);
const coll = new Intl.Collator(undefined, { numeric: true, sensitivity: 'base' });
const cmp = (a, b) => { const x = num(a), y = num(b); return !isNaN(x) && !isNaN(y) ? x - y : coll.compare(a, b); };

document.head.append(Object.assign(document.createElement('style'), { textContent: `
sakuga-table table { width: 100%; border-collapse: collapse; font-size: 14.5px; }
sakuga-table caption { caption-side: bottom; padding: 10px 14px; color: var(--sk-dim); font-size: 13px; text-align: left; }
sakuga-table th { padding: 11px 14px; text-align: left; white-space: nowrap; font: italic 800 13.5px/1.2 ${DISP}; letter-spacing: .01em; border-bottom: var(--sk-bw) solid var(--sk-ink); }
sakuga-table td { padding: 10px 14px; border-top: 1.5px solid var(--sk-line, #e6e4f5); }
sakuga-table tbody tr:first-child td { border-top: 0; }
sakuga-table tbody tr { background: var(--sk-card); } sakuga-table tbody tr:hover { background: var(--sk-chip, #f5f4fe); }
sakuga-table tfoot td { border-top: 2.4px solid var(--sk-ink); font-weight: 700; }
sakuga-table .sk-sort { display: inline-flex; align-items: center; gap: 6px; margin: -4px -8px; padding: 4px 8px; border: 0; border-radius: 8px; background: none; color: inherit; font: inherit; letter-spacing: inherit; cursor: pointer; }
sakuga-table .sk-sort:hover { background: var(--sk-soft); } sakuga-table .sk-sort:focus-visible { outline: 2.5px solid var(--sk-acc); outline-offset: 2px; }
sakuga-table .sk-arrow { color: var(--sk-dim); opacity: .55; } sakuga-table .sk-arrow:not(.sk-icon) { width: 12px; height: 12px; fill: none; stroke: currentColor; stroke-width: 2.6; stroke-linecap: round; stroke-linejoin: round; opacity: .55; }
sakuga-table th[aria-sort=ascending] .sk-arrow, sakuga-table th[aria-sort=descending] .sk-arrow { color: var(--sk-acc); opacity: 1; }` }));

class SakugaTable extends fx.Base {
  static fromChildren = true;
  static css = `
    :host { display: block; min-width: 0; max-width: 100%; }
    .box { overflow-x: auto; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); }`;
  render() { return '<div class="box" part="box"><slot></slot></div>'; }
  setup() {
    this.rs = new Map(); this.flip = null; this.sortCol = -1; this.sdir = 0;
    const t = this.querySelector('table'); if (!t?.tHead) return; this.table = t;
    [...t.tHead.rows[0].cells].forEach((th, i) => {
      if (!(this.hasAttribute('sortable') ? !th.hasAttribute('data-nosort') : th.hasAttribute('data-sort'))) return;
      th.setAttribute('aria-sort', 'none'); const b = document.createElement('button'); b.type = 'button'; b.className = 'sk-sort';
      b.append(...th.childNodes); b.insertAdjacentHTML('beforeend', ARROW()); th.append(b); th._sp = new Spring(0, 300, 11);
      b.addEventListener('click', () => this.sort(i, this.sortCol === i && this.sdir === 1 ? -1 : 1));
    });
  }
  // sort by column i, dir 1 up or -1 down
  sort(i, dir = 1) {
    const t = this.table, body = t?.tBodies[0]; if (!body) return; const ths = [...t.tHead.rows[0].cells], th = ths[i];
    ths.forEach((h) => h.hasAttribute('aria-sort') && h.setAttribute('aria-sort', 'none')); th.setAttribute('aria-sort', dir > 0 ? 'ascending' : 'descending');
    const rows = [...body.rows], before = new Map(rows.map((r) => [r, r.getBoundingClientRect().top])), val = (r) => r.cells[i]?.dataset.value ?? r.cells[i]?.textContent.trim() ?? '';
    rows.sort((a, b) => cmp(val(a), val(b)) * dir).forEach((r) => body.append(r));
    for (const r of rows) { const d = before.get(r) - r.getBoundingClientRect().top; if (Math.abs(d) > 0.5) { const s = this.rs.get(r) || new Spring(0, 260, 20); s.x = d; this.rs.set(r, s); } }
    for (const h of ths) if (h._sp) h._sp.to = h === th && dir < 0 ? 180 : 0; if (this.sortCol !== i) th._sp.v += 300 * dir;
    this.sortCol = i; this.sdir = dir; const c = at(th.querySelector('.sk-arrow'));
    ticks(c.x, c.y, { dir: dir > 0 ? -Math.PI / 2 : Math.PI / 2, n: 3, r: 10, len: 10, life: 0.4 });
    sfx('kachi', c.x + 26, c.y - 30, { size: 64, rot: 0.1, life: 0.7, ...hollow() });
    this.dispatchEvent(new CustomEvent('sort', { bubbles: true, detail: { column: i, direction: dir > 0 ? 'ascending' : 'descending' } }));
  }
  frame(dt) {
    for (const [r, s] of this.rs) { const y = s.step(dt); if (Math.abs(y) < 0.3 && Math.abs(s.v) < 1) { r.style.transform = ''; this.rs.delete(r); } else r.style.transform = `translateY(${y.toFixed(1)}px)`; }
    if (this.table) for (const h of this.table.tHead.rows[0].cells) if (h._sp) { const s = h._sp, a = s.step(dt); if (Math.abs(a - s.to) > 0.1 || Math.abs(s.v) > 0.1) h.querySelector('.sk-arrow').style.transform = `rotate(${a.toFixed(1)}deg)`; }
  }
}
fx.define('sakuga-table', SakugaTable);
})();
