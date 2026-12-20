// Sakuga Data Table: a table built from data. Set el.columns and el.rows; it filters, sorts, pages and selects rows.
// Plain at rest. A sort flips the header arrow over with カチッ and wedges; turning a page lands ペラッ; a filter that leaves
// nothing gets a quiet シーン. Row checkboxes are <sakuga-checkbox>, so ticking one plays its own reaction.
// Needs sakuga.js (for sakuga-checkbox and sakuga-input).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, esc, clamp, ticks, sfx, puff, hollow, dotted } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const ARROW = () => icon('arrow-up', { size: 14, cls: 'arw' }, '<svg class="arw" viewBox="0 0 12 12" aria-hidden="true"><path d="M6 10V2.5M2.5 5.5L6 2l3.5 3.5"/></svg>');
const CHEV = (n, ch) => icon(n, { size: 14 }, ch);
const coll = new Intl.Collator(undefined, { numeric: true, sensitivity: 'base' });
const cmp = (a, b) => (typeof a === 'number' && typeof b === 'number' ? a - b : coll.compare(String(a ?? ''), String(b ?? '')));

class SakugaDataTable extends fx.Base {
  static css = `
    :host { display: block; min-width: 0; max-width: 100%; }
    .top { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 10px 16px; margin-bottom: 14px; }
    .top sakuga-input { flex: 0 1 260px; min-width: 0; margin: 0; }
    .info { color: var(--sk-dim); font-size: 13.5px; }
    .box { overflow-x: auto; scrollbar-width: thin; scrollbar-color: var(--sk-ink) transparent; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); }
    .box.more { box-shadow: var(--sk-sh), inset -7px 0 0 var(--sk-soft); }   /* more columns off to the right: a lavender edge says swipe */
    table { width: 100%; border-collapse: collapse; font-size: 14.5px; }
    th { padding: 11px 14px; text-align: left; white-space: nowrap; font: italic 800 13.5px/1.2 ${DISP}; letter-spacing: .01em; border-bottom: var(--sk-bw) solid var(--sk-ink); }
    td { padding: 9px 14px; border-top: 1.5px solid var(--sk-line, #e6e4f5); font-variant-numeric: tabular-nums; }
    tbody tr:first-child td { border-top: 0; } tbody tr:hover td { background: var(--sk-chip, #f5f4fe); } tr[aria-selected=true] td { background: color-mix(in srgb, var(--sk-soft, #b8b3ff) 22%, var(--sk-card, #fff)); }
    td a { color: inherit; text-decoration: underline; text-underline-offset: 2px; } td a:hover { color: var(--sk-acc); }
    .r { text-align: right; white-space: nowrap; } .ck { width: 44px; padding-right: 0; } .ck sakuga-checkbox { zoom: .7; margin: -8px 0; }
    .sort { display: inline-flex; align-items: center; gap: 6px; margin: -4px -8px; padding: 4px 8px; border: 0; border-radius: 8px; background: none; font: inherit; letter-spacing: inherit; cursor: pointer; }
    .r .sort { flex-direction: row-reverse; } .sort:hover { background: var(--sk-soft); }
    .arw { color: var(--sk-dim); opacity: .5; transition: transform .35s cubic-bezier(.3, 1.8, .5, 1); } .arw:not(.sk-icon) { width: 12px; height: 12px; fill: none; stroke: currentColor; stroke-width: 2.6; stroke-linecap: round; stroke-linejoin: round; opacity: .5; transition: transform .35s cubic-bezier(.3, 1.8, .5, 1); }
    [aria-sort=ascending] .arw, [aria-sort=descending] .arw { color: var(--sk-acc); opacity: 1; } [aria-sort=descending] .arw { transform: rotate(180deg); }
    .none td { padding: 26px 14px; text-align: center; color: var(--sk-dim); }
    .foot { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 10px; margin-top: 14px; color: var(--sk-dim); font-size: 13.5px; }
    .pg { display: flex; align-items: center; gap: 8px; } .pn { min-width: 84px; text-align: center; color: var(--sk-ink); font: italic 800 14px/1 ${DISP}; }
    .pg button { display: inline-flex; align-items: center; gap: 4px; height: 36px; padding: 0 12px; border: 2.4px solid var(--sk-ink); border-radius: 11px; background: var(--sk-card); font: italic 800 14px/1 ${DISP}; box-shadow: 2px 3px 0 var(--sk-soft); cursor: pointer; }
    .pg button:disabled { opacity: .35; cursor: default; box-shadow: none; }`;
  get columns() { return this.cols || []; }
  set columns(c) { this.cols = Array.isArray(c) ? c : []; if (this.ready) this.head(); }
  get rows() { return this.data || []; }
  set rows(r) { this.data = Array.isArray(r) ? r : []; if (this.ready) { for (const x of this.sel) if (!this.data.includes(x)) this.sel.delete(x); this.draw(); } }
  get selected() { return this.data ? this.data.filter((r) => this.sel.has(r)) : []; }
  get size() { return Math.max(1, +(this.getAttribute('page-size') || 10)); }
  get selectable() { return this.hasAttribute('selectable'); }
  render() {
    return `<div class="top"><sakuga-input class="q" type="search" label="Filter rows" placeholder="${esc(this.getAttribute('placeholder') || 'Filter…')}"></sakuga-input><span class="info" aria-live="polite"></span></div>`
      + `<div class="box" part="box"><table><caption class="sr">${esc(this.getAttribute('label') || 'Data')}</caption><thead></thead><tbody></tbody></table></div>`
      + `<div class="foot"><span class="count"></span><div class="pg"><button class="prev" type="button" aria-label="Previous page">${CHEV('chevron-left', '‹')}Prev</button><span class="pn" aria-live="polite"></span><button class="next" type="button" aria-label="Next page">Next${CHEV('chevron-right', '›')}</button></div></div>`;
  }
  setup() {
    this.sel = new Set(); this.q = ''; this.key = null; this.sdir = 1; this.page = 1; this.cols ||= []; this.data ||= [];
    this.$('.q').addEventListener('input', (e) => { this.q = (e.currentTarget.value || '').trim().toLowerCase(); this.page = 1; this.draw(true); });
    const box = this.$('.box'); this.edge = () => box.classList.toggle('more', box.scrollLeft + box.clientWidth < box.scrollWidth - 2);
    box.addEventListener('scroll', this.edge, { passive: true }); new ResizeObserver(this.edge).observe(box);
    this.$('.prev').onclick = () => this.turn(-1); this.$('.next').onclick = () => this.turn(1);
    this.$('thead').addEventListener('click', (e) => { const b = e.target.closest('.sort'); if (b) this.sort(b.dataset.k, this.key === b.dataset.k ? -this.sdir : 1, b); });
    this.$('table').addEventListener('change', (e) => {
      const cb = e.target.closest('sakuga-checkbox'); if (!cb) return; const v = this.view();
      if (cb.dataset.i === 'all') for (const r of v.all) cb.checked ? this.sel.add(r) : this.sel.delete(r);
      else { const r = v.rows[+cb.dataset.i]; cb.checked ? this.sel.add(r) : this.sel.delete(r); }
      this.draw(false, true); this.emit('select', { rows: this.selected });
    });
    for (const p of ['columns', 'rows']) if (Object.hasOwn(this, p)) { const v = this[p]; delete this[p]; if (p === 'rows') this.data = v; else this.cols = v; }   // set before the element was defined
    this.head();
  }
  // a cell's text, as a link when the column has href(value, row) (javascript: URLs are dropped)
  cell(c, r) { const t = esc(this.text(c, r)), u = c.href ? String(c.href(r[c.key], r) ?? '') : ''; return u && !/^\s*javascript:/i.test(u) ? `<a href="${esc(u)}">${t}</a>` : t; }
  text(c, r) { const v = r[c.key]; return c.format ? String(c.format(v, r) ?? '') : String(v ?? ''); }
  view() {
    const all = this.data.filter((r) => !this.q || this.cols.some((c) => this.text(c, r).toLowerCase().includes(this.q)));
    if (this.key) { const k = this.key, d = this.sdir; all.sort((a, b) => cmp(a[k], b[k]) * d); }
    const pages = Math.max(1, Math.ceil(all.length / this.size)); this.page = clamp(this.page, 1, pages);
    return { all, pages, rows: all.slice((this.page - 1) * this.size, this.page * this.size) };
  }
  head() {
    this.$('thead').innerHTML = '<tr>' + (this.selectable ? '<th class="ck"><sakuga-checkbox data-i="all"><span class="sr">Select all rows</span></sakuga-checkbox></th>' : '')
      + this.cols.map((c) => `<th${c.align === 'right' ? ' class="r"' : ''}${c.sortable !== false ? ` aria-sort="${this.key === c.key ? (this.sdir > 0 ? 'ascending' : 'descending') : 'none'}"` : ''}>${c.sortable !== false ? `<button class="sort" type="button" data-k="${esc(c.key)}">${esc(c.label ?? c.key)}${ARROW()}</button>` : esc(c.label ?? c.key)}</th>`).join('') + '</tr>';
    this.draw();
  }
  // redraw the body. filtered: the filter just changed. keep: only the selection changed, so keep the row checkboxes as they are
  draw(filtered, keep) {
    const v = this.view(), body = this.$('tbody'), span = this.cols.length + (this.selectable ? 1 : 0);
    if (!keep) body.innerHTML = v.rows.length ? v.rows.map((r, i) => `<tr aria-selected="${this.sel.has(r)}">${this.selectable ? `<td class="ck"><sakuga-checkbox data-i="${i}"${this.sel.has(r) ? ' checked' : ''}><span class="sr">Select row ${(this.page - 1) * this.size + i + 1}</span></sakuga-checkbox></td>` : ''}${this.cols.map((c) => `<td${c.align === 'right' ? ' class="r"' : ''}>${this.cell(c, r)}</td>`).join('')}</tr>`).join('')
      : `<tr class="none"><td colspan="${span}">No results.</td></tr>`;
    else [...body.rows].forEach((tr, i) => v.rows[i] && tr.setAttribute('aria-selected', this.sel.has(v.rows[i])));
    const all = this.$('thead sakuga-checkbox'); if (all) all.checked = v.all.length > 0 && v.all.every((r) => this.sel.has(r));
    this.$('.info').textContent = this.selectable ? `${this.sel.size} of ${this.data.length} selected` : '';
    this.$('.count').textContent = `${v.all.length} row${v.all.length === 1 ? '' : 's'}`;
    this.$('.pn').textContent = `Page ${this.page} of ${v.pages}`; this.$('.prev').disabled = this.page <= 1; this.$('.next').disabled = this.page >= v.pages;
    if (filtered && !v.all.length && this.data.length && !this.wasEmpty) { const c = at(this.$('.box')); sfx(fx.WORDS.shiin ? 'shiin' : 'pon', c.x, c.y - c.h / 2 - 20, { size: 90, rot: -0.06, life: 1.1, ...(fx.WORDS.shiin ? dotted() : hollow()) }); }
    this.wasEmpty = !v.all.length; this.edge?.();
  }
  sort(key, dir, btn) {
    this.key = key; this.sdir = dir; this.page = 1;
    this.$$('thead th[aria-sort]').forEach((th) => th.setAttribute('aria-sort', th.querySelector('.sort').dataset.k === key ? (dir > 0 ? 'ascending' : 'descending') : 'none'));
    this.draw(); const c = at(btn.querySelector('.arw'));
    ticks(c.x, c.y, { dir: dir > 0 ? -Math.PI / 2 : Math.PI / 2, n: 3, r: 10, len: 10, life: 0.4 }); sfx('kachi', c.x + 26, c.y - 30, { size: 64, rot: 0.1, life: 0.7, ...hollow() });
    this.emit('sort', { key, direction: dir > 0 ? 'ascending' : 'descending' });
  }
  turn(d) {
    const was = this.page; this.page += d; this.draw(); if (this.page === was) return; const c = at(this.$('.pn'));
    puff(c.x - d * (c.w / 2 + 10), c.y, { size: 6, n: 3, vx: -d * 20, life: 0.5 });
    sfx(fx.WORDS.pera ? 'pera' : 'pon', c.x, c.y - 38, { size: 70, rot: 0.08 * d, life: 0.7, ...(fx.WORDS.pera ? {} : hollow()) });
  }
}
fx.define('sakuga-data-table', SakugaDataTable);
})();
