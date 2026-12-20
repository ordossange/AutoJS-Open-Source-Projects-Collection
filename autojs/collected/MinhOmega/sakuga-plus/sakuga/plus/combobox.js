// Sakuga Combobox: a text box that filters a list as you type. Arrows move through the matches, Enter picks; the choice lands with a squash,
// wedges and ポチッ. With creatable, a "Create …" row offers what was typed and a new choice pops out with ニュッ.
// options can be an array or an async function (query) => array, so it can search a server; stale answers are dropped.
//
// <sakuga-combobox name="brand" label="Brand" placeholder="Search" creatable><option value="apple">Apple</option></sakuga-combobox>
// el.options = ['Apple', { value: 'ss', label: 'Samsung' }] or async (q) => fetch(...). Read and set el.value. Fires change, and create { value }.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, ticks, puff, sfx } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const norm = (o) => (o && typeof o === 'object' ? { v: String(o.value ?? o.label), t: String(o.label ?? o.value) } : { v: String(o), t: String(o) });
const fold = (s) => s.normalize('NFD').replace(/[̀-ͯ]/g, '').replace(/đ/g, 'd').toLowerCase();   // "Đà Nẵng" matches "da nang"
const STR = { label: 'Search', placeholder: 'Search…', loading: 'Loading…', empty: 'Nothing found', create: 'Create “{q}”', results: '{n} results', required: 'Please pick one.' };   // every word it says; override any with the strings attribute (JSON) or property
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-combobox: strings is not JSON'); return {}; } };
let uid = 0;

class SakugaCombobox extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static fromChildren = true;
  static css = `
    .sk-icon path { stroke: none; }
    :host { width: var(--sk-combobox-width, 260px); max-width: 100%; }
    :host([open]) { z-index: 60; }
    input { width: 100%; padding: 13px 40px 13px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); font-weight: 600; font-size: 16px; outline: none; will-change: transform; }
    input::placeholder { color: var(--sk-dim); } input:disabled { opacity: .5; }
    input:focus-visible { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    svg { position: absolute; right: 14px; top: 50%; width: 17px; height: 17px; margin-top: -8.5px; fill: none; stroke: currentColor; stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; pointer-events: none; }
    .lb { position: absolute; left: 0; right: 0; top: calc(100% + 8px); max-height: 248px; overflow: auto; padding: 6px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); transform-origin: 50% 0; overscroll-behavior: contain; }
    .lb[hidden] { display: none; }
    [role=option], .msg { padding: 9px 10px; border-radius: 9px; font-weight: 600; }
    [role=option] { display: flex; gap: 8px; cursor: pointer; } .msg { color: var(--sk-dim); }
    [role=option].act { background: var(--sk-soft); }
    [role=option].new { display: block; font-style: italic; } [role=option].new b { color: var(--sk-acc); }
    [role=option][aria-selected=true]::after { content: ""; width: 12px; height: 7px; margin-left: auto; border: solid var(--sk-acc); border-width: 0 0 3.4px 3.4px; rotate: -45deg; translate: 0 2px; }`;
  static observedAttributes = ['strings', 'label', 'placeholder'];
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  attributeChangedCallback(n) { if (n === 'strings') this._s = null; this.relabel(); }
  aname() { return this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'); }
  relabel() { if (!this.inp) return; this.inp.setAttribute('aria-label', this.aname()); this.lb.setAttribute('aria-label', this.aname()); this.inp.placeholder = this.getAttribute('placeholder') ?? this.t('placeholder'); this.valid(); if (this.hasAttribute('open')) this.find(); }
  get options() { return this.src; }
  set options(v) { this.src = typeof v === 'function' ? v : (v || []).map(norm); if (this.hasAttribute('open')) this.find(); }
  get value() { return this.cur?.v ?? ''; }
  set value(v) { const o = Array.isArray(this.src) && this.src.find((q) => q.v === String(v)); this.cur = v === '' || v == null ? null : o || { v: String(v), t: String(v) }; if (this.inp) this.sync(); }
  get selectedLabel() { return this.cur?.t ?? ''; }
  formDisabledCallback(d) { if (this.inp) { this.inp.disabled = d; this.close(); } }
  formResetCallback() { this.value = this.def; }
  render() {
    const id = this.lid = 'sk-cbx-' + ++uid, a = (n, d = '') => esc(this.getAttribute(n) ?? d);
    this.src ??= [...this.querySelectorAll('option')].map((o) => ({ v: o.value, t: o.textContent.trim() }));
    if (!this.cur && this.getAttribute('value')) this.value = this.getAttribute('value'); this.def = this.cur?.v ?? '';
    const lbl = this.aname();
    return `<input id="field" name="field" part="input" role="combobox" aria-autocomplete="list" aria-expanded="false" aria-controls="${id}" aria-label="${esc(lbl)}" placeholder="${a('placeholder', this.t('placeholder'))}" autocomplete="off"${this.matches(':disabled') ? ' disabled' : ''}>
      ${icon('chevron-down', '<svg viewBox="0 0 14 14" aria-hidden="true"><path d="M2 5l5 5 5-5"/></svg>')}<div class="lb" id="${id}" role="listbox" part="listbox" aria-label="${esc(lbl)}" hidden></div><span class="sr" aria-live="polite"></span>`;
  }
  sync() {
    this.inp.value = this.cur?.t ?? '';
    this.internals.setFormValue(this.value);
    this.valid();
  }
  valid() { this.internals.setValidity(this.hasAttribute('required') && !this.cur ? { valueMissing: true } : {}, this.t('required'), this.inp); }
  setup() {
    const inp = this.inp = this.$('input'), lb = this.lb = this.$('.lb'); this.s = new Spring(1, 520, 15); this.o = new Spring(1, 420, 17); this.seq = 0; this.rows = [];
    this.sync();
    inp.addEventListener('input', () => { this.open(); this.find(); });
    inp.addEventListener('focus', () => { const c = at(inp, 1, 0); ticks(c.x - 6, c.y - 4, { dir: -1.05, n: 3, r: 5, len: 17, fan: 0.36, life: 0.5 }); });
    inp.addEventListener('click', () => { if (!this.hasAttribute('open')) { this.open(); this.find(); } });
    inp.addEventListener('blur', () => { if (!this.mouse) { this.close(); this.revert(); } });
    inp.addEventListener('keydown', (e) => this.key(e));
    lb.addEventListener('pointerdown', (e) => { this.mouse = true; e.preventDefault(); });
    lb.addEventListener('pointerup', () => { this.mouse = false; });
    lb.addEventListener('pointermove', (e) => { const i = this.rows.findIndex((r) => r.id === e.target.closest('[role=option]')?.id); if (i >= 0) this.move(i); });
    lb.addEventListener('click', (e) => { const r = this.rows.find((q) => q.id === e.target.closest('[role=option]')?.id); if (r) this.pick(r); });
    this.outside = (e) => { if (!e.composedPath().includes(this)) { this.close(); this.revert(); } };
  }
  // fill the list for what is typed: filter the array, or ask the function (after a short pause) and keep only the newest answer
  find() {
    const q = this.inp.value.trim(), n = ++this.seq;
    if (typeof this.src !== 'function') return this.show(this.src.filter((o) => fold(o.t).includes(fold(q))), q);
    this.lb.innerHTML = `<div class="msg">${esc(this.t('loading'))}</div>`;
    later(220, async () => { if (n !== this.seq) return; let list = []; try { list = (await this.src(q)) || []; } catch (err) { console.warn(err); } if (n === this.seq) this.show(list.map(norm), q); });
  }
  show(list, q) {
    this.rows = list.slice(0, 100).map((o, i) => ({ ...o, id: `${this.lid}-${i}` }));
    if (q && this.hasAttribute('creatable') && !list.some((o) => fold(o.t) === fold(q))) this.rows.push({ v: q, t: q, id: `${this.lid}-new`, isNew: true });
    this.lb.innerHTML = this.rows.length ? this.rows.map((r) => `<div role="option" id="${r.id}" class="${r.isNew ? 'new' : ''}" aria-selected="${!r.isNew && r.v === this.cur?.v}">${r.isNew ? esc(this.t('create', { q: '\u0001' })).replace('\u0001', `<b>${esc(r.t)}</b>`) : esc(r.t)}</div>`).join('') : `<div class="msg">${esc(this.t('empty'))}</div>`;
    const found = this.rows.filter((r) => !r.isNew).length; this.$('.sr').textContent = found ? this.t('results', { n: found }) : this.t('empty');
    this.move(this.rows.length ? Math.max(0, this.rows.findIndex((r) => r.v === this.cur?.v)) : -1);
  }
  // leaving the box: an emptied box clears the choice, anything else typed goes back to the chosen label
  revert() { if (!this.inp.value.trim() && this.cur) { this.cur = null; this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); } else this.inp.value = this.cur?.t ?? ''; }
  open() {
    if (this.hasAttribute('open') || this.inp.disabled) return; this.toggleAttribute('open', true); this.lb.hidden = false; this.inp.setAttribute('aria-expanded', 'true');
    this.o.x = 0.55; document.addEventListener('pointerdown', this.outside, true);
  }
  close() {
    if (!this.hasAttribute('open')) return; this.removeAttribute('open'); this.lb.hidden = true; this.inp.setAttribute('aria-expanded', 'false'); this.inp.removeAttribute('aria-activedescendant');
    document.removeEventListener('pointerdown', this.outside, true); this.mouse = false; this.seq++;
  }
  move(i) {
    this.act = i; this.rows.forEach((r, n) => this.$('#' + r.id)?.classList.toggle('act', n === i)); const r = this.rows[i];
    if (r) { this.inp.setAttribute('aria-activedescendant', r.id); this.$('#' + r.id)?.scrollIntoView({ block: 'nearest' }); } else this.inp.removeAttribute('aria-activedescendant');
  }
  pick(r) {
    const c = at(this.inp), fresh = r.isNew;
    if (fresh) { const o = { v: r.v, t: r.t }; if (Array.isArray(this.src)) this.src.push(o); this.emit('create', { value: r.v }); }
    const same = r.v === this.cur?.v; this.cur = { v: r.v, t: r.t }; this.sync(); this.close(); this.s.x = 0.8;
    if (!same) {
      ticks(c.x + c.w / 2 - 6, c.y - c.h / 2 + 2, { dir: -0.95, n: 3, r: 6, len: 15, fan: 0.4 }); puff(c.x - c.w / 2 + 12, c.y + c.h / 2 - 2, { size: fresh ? 9 : 6, n: 3, vy: -8, life: 0.5 });
      sfx(fresh ? word('nyu', 'pon') : word('pochi', 'pon'), c.x + c.w / 2 - 24, c.y - 50, { size: 76, rot: -0.12, life: 0.75 });
      this.dispatchEvent(new Event('input', { bubbles: true })); this.dispatchEvent(new Event('change', { bubbles: true }));
    }
  }
  key(e) {
    const k = e.key, open = this.hasAttribute('open'), n = this.rows.length;
    if (k === 'ArrowDown' || k === 'ArrowUp') { e.preventDefault(); if (!open) { this.open(); this.find(); return; } if (n) this.move(((this.act ?? -1) + (k === 'ArrowDown' ? 1 : -1) + n) % n); }
    else if (k === 'Enter' && open) { e.preventDefault(); const r = this.rows[this.act]; if (r) this.pick(r); }
    else if (k === 'Escape' && open) { e.preventDefault(); e.stopPropagation(); this.close(); this.revert(); }
    else if (k === 'Tab' && open) { this.close(); this.revert(); }
  }
  frame(dt) {
    const y = this.s.step(dt), o = this.o.step(dt);
    this.inp.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.3}, ${y})`;
    if (!this.lb.hidden) this.lb.style.transform = Math.abs(o - 1) < 0.001 ? '' : `scale(${1 + (1 - o) * 0.15}, ${o})`;
  }
}
fx.define('sakuga-combobox', SakugaCombobox);
})();
