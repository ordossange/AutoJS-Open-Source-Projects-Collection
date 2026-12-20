// Sakuga Select: a button that opens a list of choices. The list springs open from the button; arrows, Home/End and typing a few letters
// move through it. Pick one and the choice lands on the button with a squash, wedges off its corner and ポチッ.
//
// <sakuga-select name="size" label="Size" placeholder="Pick a size"><option value="s">Small</option><option value="m">Medium</option></sakuga-select>
// Read and set el.value. Fires change (and input). With a name, it is sent with its form. required works.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, ticks, puff, sfx } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const STR = { label: 'Choose', placeholder: 'Choose…', required: 'Please pick one.' };   // every word it says; override any with the strings attribute (JSON) or property
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-select: strings is not JSON'); return {}; } };
let uid = 0;

class SakugaSelect extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static fromChildren = true;
  static observedAttributes = ['value', 'strings', 'label', 'placeholder'];
  static css = `
    .sk-icon path { stroke: none; }
    :host { width: var(--sk-select-width, 230px); max-width: 100%; }
    :host([open]) { z-index: 60; }
    .trig { display: flex; align-items: center; gap: 10px; width: 100%; padding: 12px 14px 12px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); font-weight: 600; font-size: 16px; text-align: left; cursor: pointer; touch-action: manipulation; will-change: transform; }
    .trig:disabled { opacity: .5; cursor: not-allowed; }
    .v { flex: 1; min-width: 0; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; display: inline-block; transform-origin: 0 50%; }
    .v.ph { color: var(--sk-dim); }
    svg { flex: none; width: 17px; height: 17px; fill: none; stroke: currentColor; stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; transition: rotate .15s; }
    :host([open]) svg { rotate: 180deg; }
    .lb { position: absolute; left: 0; right: 0; top: calc(100% + 8px); max-height: 248px; overflow: auto; margin: 0; padding: 6px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); transform-origin: 50% 0; overscroll-behavior: contain; }
    .lb.up { top: auto; bottom: calc(100% + 8px); transform-origin: 50% 100%; }
    .lb[hidden] { display: none; }
    [role=option] { display: flex; align-items: center; gap: 8px; padding: 9px 10px; border-radius: 9px; cursor: pointer; font-weight: 600; }
    [role=option].act { background: var(--sk-soft); }
    [role=option][aria-selected=true]::after { content: ""; width: 12px; height: 7px; margin-left: auto; border: solid var(--sk-acc); border-width: 0 0 3.4px 3.4px; rotate: -45deg; translate: 0 -2px; }
    [role=option][aria-disabled=true] { opacity: .45; cursor: not-allowed; }`;
  get value() { return this.opts ? this.cur?.v ?? '' : this.getAttribute('value') || ''; }
  set value(v) { if (!this.opts) return void this.setAttribute('value', v); this.cur = this.opts.find((o) => o.v === String(v)) || null; this.sync(); }
  get selectedText() { return this.cur?.t ?? ''; }
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (!this.trig) return; if (n === 'value') this.value = v; else this.relabel(); }
  aname() { return this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'); }
  relabel() { if (!this.trig) return; this.trig.setAttribute('aria-label', this.aname()); this.lb.setAttribute('aria-label', this.aname()); this.sync(); }
  formDisabledCallback(d) { if (this.trig) { this.trig.disabled = d; if (d) this.close(); } }
  formResetCallback() { this.value = this.def; }
  render() {
    const id = 'sk-sel-' + ++uid, want = this.getAttribute('value');
    this.opts = [...this.querySelectorAll('option')].map((o, i) => ({ v: o.value, t: o.textContent.trim(), off: o.disabled, sel: want !== null ? o.value === want : o.hasAttribute('selected'), id: `${id}-${i}` }));
    this.cur = this.opts.find((o) => o.sel) || null; this.def = this.cur?.v ?? '';
    const lbl = this.aname();
    return `<button class="trig" type="button" part="trigger" role="combobox" aria-haspopup="listbox" aria-expanded="false" aria-controls="${id}" aria-label="${esc(lbl)}"${this.matches(':disabled') ? ' disabled' : ''}><span class="v"></span>${icon('chevron-down', '<svg viewBox="0 0 14 14" aria-hidden="true"><path d="M2 5l5 5 5-5"/></svg>')}</button>
      <div class="lb" id="${id}" role="listbox" part="listbox" aria-label="${esc(lbl)}" hidden>${this.opts.map((o) => `<div role="option" id="${o.id}" aria-selected="false"${o.off ? ' aria-disabled="true"' : ''}>${esc(o.t)}</div>`).join('')}</div>`;
  }
  sync() {
    const v = this.vEl; v.textContent = this.cur ? this.cur.t : this.getAttribute('placeholder') || this.t('placeholder'); v.classList.toggle('ph', !this.cur);
    this.opts.forEach((o) => this.$('#' + o.id).setAttribute('aria-selected', o === this.cur));
    this.internals.setFormValue(this.value);
    this.internals.setValidity(this.hasAttribute('required') && !this.cur ? { valueMissing: true } : {}, this.t('required'), this.trig);
  }
  setup() {
    const t = this.trig = this.$('.trig'), lb = this.lb = this.$('.lb'); this.vEl = this.$('.v'); this.s = new Spring(1, 520, 15); this.o = new Spring(1, 420, 17); this.v = new Spring(1, 500, 12); this.q = ''; this.qt = 0;
    this.sync();
    t.addEventListener('click', () => (this.hasAttribute('open') ? this.close() : this.open()));
    t.addEventListener('keydown', (e) => this.key(e));
    t.addEventListener('blur', () => { if (!this.mouse) this.close(); });
    lb.addEventListener('pointerdown', (e) => { this.mouse = true; e.preventDefault(); });
    lb.addEventListener('pointerup', () => { this.mouse = false; });
    lb.addEventListener('pointermove', (e) => { const i = this.opts.findIndex((o) => o.id === e.target.id); if (i >= 0 && !this.opts[i].off) this.move(i); });
    lb.addEventListener('click', (e) => { const o = this.opts.find((q) => q.id === e.target.id); if (o && !o.off) { this.pick(o); this.close(); } });
    this.outside = (e) => { if (!e.composedPath().includes(this)) this.close(); };
  }
  open() {
    if (this.hasAttribute('open') || this.trig.disabled) return; this.toggleAttribute('open', true); this.lb.hidden = false; this.trig.setAttribute('aria-expanded', 'true');
    const r = this.trig.getBoundingClientRect(); this.lb.classList.toggle('up', r.bottom + this.lb.offsetHeight + 16 > innerHeight && r.top > this.lb.offsetHeight + 16);
    this.o.x = 0.55; this.move(Math.max(0, this.opts.indexOf(this.cur)), true); document.addEventListener('pointerdown', this.outside, true);
  }
  close() {
    if (!this.hasAttribute('open')) return; this.removeAttribute('open'); this.lb.hidden = true; this.trig.setAttribute('aria-expanded', 'false'); this.trig.removeAttribute('aria-activedescendant');
    document.removeEventListener('pointerdown', this.outside, true); this.mouse = false;
  }
  move(i, first) {
    this.act = i; this.opts.forEach((o, n) => this.$('#' + o.id).classList.toggle('act', n === i)); const o = this.opts[i]; if (!o) return;
    this.trig.setAttribute('aria-activedescendant', o.id); this.$('#' + o.id).scrollIntoView({ block: first ? 'center' : 'nearest' });
  }
  step(i, d) { const n = this.opts.length; for (let k = 0; k < n; k++) { i += d; if (i < 0 || i >= n) return this.act; if (!this.opts[i].off) return i; } return this.act; }
  pick(o) {
    if (o === this.cur) return; this.cur = o; this.sync(); const c = at(this.trig);
    this.s.x = 0.8; this.v.x = 1.25; ticks(c.x + c.w / 2 - 6, c.y - c.h / 2 + 2, { dir: -0.95, n: 3, r: 6, len: 15, fan: 0.4 }); puff(c.x - c.w / 2 + 10, c.y + c.h / 2 - 2, { size: 6, n: 3, vy: -8, life: 0.45 });
    sfx(word('pochi', 'pon'), c.x + c.w / 2 - 20, c.y - 50, { size: 76, rot: -0.12, life: 0.75 });
    this.dispatchEvent(new Event('input', { bubbles: true })); this.dispatchEvent(new Event('change', { bubbles: true }));
  }
  key(e) {
    const open = this.hasAttribute('open'), k = e.key, last = this.opts.length - 1;
    if (k.length === 1 && !e.ctrlKey && !e.metaKey && !e.altKey && (k !== ' ' || this.q)) {   // typeahead: letters typed close together build up a prefix
      e.preventDefault(); const now = fx.now; this.q = now - this.qt > 0.7 ? k : this.q + k; this.qt = now; const q = this.q.toLowerCase();
      const from = this.q.length > 1 ? this.act ?? 0 : (this.act ?? -1) + 1, list = [...this.opts.slice(from), ...this.opts.slice(0, from)], hit = list.find((o) => !o.off && o.t.toLowerCase().startsWith(q));
      if (hit) { if (open) this.move(this.opts.indexOf(hit)); else { this.act = this.opts.indexOf(hit); this.pick(hit); } }
      return;
    }
    if (!open) { if (['ArrowDown', 'ArrowUp', 'Enter', ' '].includes(k)) { e.preventDefault(); this.open(); } return; }
    const go = { ArrowDown: () => this.step(this.act, 1), ArrowUp: () => this.step(this.act, -1), Home: () => this.step(-1, 1), End: () => this.step(last + 1, -1), PageDown: () => Math.min(last, this.act + 8), PageUp: () => Math.max(0, this.act - 8) }[k];
    if (go) { e.preventDefault(); this.move(go()); }
    else if (k === 'Enter' || k === ' ') { e.preventDefault(); const o = this.opts[this.act]; if (o && !o.off) this.pick(o); this.close(); }
    else if (k === 'Escape') { e.preventDefault(); e.stopPropagation(); this.close(); }
    else if (k === 'Tab') { const o = this.opts[this.act]; if (o && !o.off) this.pick(o); this.close(); }
  }
  frame(dt) {
    const y = this.s.step(dt), o = this.o.step(dt), v = this.v.step(dt);
    this.trig.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.3}, ${y})`;
    if (!this.lb.hidden) this.lb.style.transform = Math.abs(o - 1) < 0.001 ? '' : `scale(${1 + (1 - o) * 0.15}, ${o})`;
    this.vEl.style.transform = Math.abs(v - 1) < 0.001 ? '' : `scale(${v})`;
  }
}
fx.define('sakuga-select', SakugaSelect);
})();
