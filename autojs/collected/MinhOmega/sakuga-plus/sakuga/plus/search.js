// Sakuga Search: a search box with a clear button and a ⌘K / Ctrl K hint. The shortcut jumps to it from anywhere on the page with focus
// lines closing in on the box and wedges off its corner. Typing kicks up dust; the clear button wipes it with a puff and シュッ.
//
// <sakuga-search name="q" label="Search" placeholder="Search listings" shortcut="k"></sakuga-search>  (shortcut="" turns the shortcut off)
// Read and set el.value. Fires input, change, and search { value } on Enter. With a name, it is sent with its form.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, rnd, ticks, puff, lines, sfx } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const mac = /Mac|iPhone|iPad/.test(navigator.platform || navigator.userAgent);

const STR = { label: 'Search', placeholder: 'Search…', clear: 'Clear search', ctrl: 'Ctrl', required: 'Type something to search.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-search: strings is not JSON'); return {}; } };
class SakugaSearch extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['value', 'strings', 'label', 'placeholder'];
  static css = `
    .sk-icon path { stroke: none; }
    input:focus-visible { outline: none; }
    .sb { position: relative; display: flex; align-items: center; width: var(--sk-search-width, 300px); max-width: 100%; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); will-change: transform; }
    .sb:has(input:focus-visible) { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .ic { flex: none; width: 21px; height: 21px; margin-left: 13px; fill: none; stroke: currentColor; stroke-width: 2.8; stroke-linecap: round; }
    input { flex: 1; min-width: 0; padding: 13px 8px 13px 10px; border: 0; background: none; font-weight: 600; font-size: 16px; outline: none; }
    input::-webkit-search-cancel-button { display: none; }
    input::placeholder { color: var(--sk-dim); }
    .x { display: grid; place-items: center; flex: none; width: 30px; height: 30px; margin-right: 6px; padding: 0; border: 0; border-radius: 50%; background: var(--sk-soft); cursor: pointer; }
    .x svg { width: 14px; height: 14px; stroke: currentColor; stroke-width: 3; stroke-linecap: round; }
    .x[hidden], kbd[hidden] { display: none; }
    kbd { flex: none; margin-right: 10px; padding: 2px 7px; border: 2px solid var(--sk-ink); border-bottom-width: 3.5px; border-radius: 7px; background: var(--sk-card); font: 800 12px/1.3 -apple-system, "Segoe UI", system-ui, sans-serif; color: var(--sk-dim); white-space: nowrap; }
    :host(:disabled) .sb { opacity: .5; }
    @media (hover: none) { kbd { display: none; } }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get value() { return this.inp ? this.inp.value : this.getAttribute('value') || ''; }
  set value(v) { if (!this.inp) return void this.setAttribute('value', v); this.inp.value = v ?? ''; this.sync(); }
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (!this.inp) return; if (n === 'value') this.value = v; else this.relabel(); }
  relabel() { if (!this.inp) return; this.inp.setAttribute('aria-label', this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label')); this.inp.placeholder = this.getAttribute('placeholder') || this.t('placeholder'); this.$('.x').setAttribute('aria-label', this.t('clear')); this.$('kbd').textContent = (mac ? '⌘' : this.t('ctrl') + ' ') + this.key.toUpperCase(); this.sync(); }
  formDisabledCallback(d) { if (this.inp) this.inp.disabled = this.$('.x').disabled = d; }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  get key() { const k = this.getAttribute('shortcut'); return k === null ? 'k' : k.toLowerCase(); }
  render() {
    const a = (n, d = '') => esc(this.getAttribute(n) ?? d), off = this.matches(':disabled') ? ' disabled' : '';
    return `<div class="sb" part="search" role="search">${icon('search', '<svg class="ic" viewBox="0 0 20 20" aria-hidden="true"><circle cx="8.5" cy="8.5" r="6"/><path d="M13 13l5 5"/></svg>', { cls: 'ic' })}<input id="field" name="field" part="input" type="search" enterkeyhint="search" autocomplete="off" aria-label="${esc(this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'))}" placeholder="${esc(this.getAttribute('placeholder') || this.t('placeholder'))}" value="${a('value')}"${off}>
      <button class="x" type="button" aria-label="${esc(this.t('clear'))}" hidden${off}>${icon('close', '<svg viewBox="0 0 10 10" aria-hidden="true"><path d="M2 2l6 6M8 2L2 8"/></svg>')}</button><kbd aria-hidden="true">${mac ? '⌘' : esc(this.t('ctrl')) + ' '}${esc(this.key.toUpperCase())}</kbd></div>`;
  }
  sync() {
    const v = this.inp.value; this.$('.x').hidden = !v; this.$('kbd').hidden = !!v || !this.key;
    this.internals.setFormValue(v);
    this.internals.setValidity(this.hasAttribute('required') && !v.trim() ? { valueMissing: true } : {}, this.t('required'), this.inp);
  }
  setup() {
    const inp = this.inp = this.$('input'), box = this.box = this.$('.sb'), x = this.$('.x'); this.s = new Spring(1, 600, 14); this.sync();
    if (this.key) inp.setAttribute('aria-keyshortcuts', `${mac ? 'Meta' : 'Control'}+${this.key.toUpperCase()}`);
    inp.addEventListener('input', () => { this.sync(); const c = at(inp, 0, 0.5); this.s.x = 0.99; puff(c.x + Math.min(c.w - 10, 10 + inp.value.length * 8.6), c.y + 10, { size: rnd(4, 6), n: 2, vy: -22, vx: rnd(-10, 10), life: 0.4 }); this.dispatchEvent(new Event('input', { bubbles: true, composed: true })); });
    inp.addEventListener('change', () => this.dispatchEvent(new Event('change', { bubbles: true })));
    inp.addEventListener('keydown', (e) => {
      if (e.key === 'Enter') { e.preventDefault(); this.emit('search', { value: inp.value }); }
      else if (e.key === 'Escape' && inp.value) { e.preventDefault(); e.stopPropagation(); this.clear(); }
    });
    x.addEventListener('click', () => this.clear());
    this.hot = (e) => {
      if (e.defaultPrevented || !this.key || e.key.toLowerCase() !== this.key || !(mac ? e.metaKey : e.ctrlKey) || e.altKey || inp.disabled) return;
      e.preventDefault(); inp.focus(); inp.select(); const c = at(box); this.s.x = 0.86;
      if (fx.focus) fx.focus(c.x, c.y, { r: Math.max(c.w, 160) * 0.7 }); else lines(c.x - c.w / 2 - 10, c.y, { n: 5, dir: Math.PI, len: 40, spread: c.h * 0.4 });
      ticks(c.x + c.w / 2 - 6, c.y - c.h / 2 - 2, { dir: -0.95, n: 3, r: 6, len: 15, fan: 0.4 });
    };
  }
  connectedCallback() { super.connectedCallback(); if (this.hot) document.addEventListener('keydown', this.hot); }
  disconnectedCallback() { super.disconnectedCallback(); document.removeEventListener('keydown', this.hot); }
  clear() {
    if (!this.inp.value) return; const c = at(this.inp, 0.5, 0.5); this.inp.value = ''; this.sync(); this.inp.focus(); this.s.x = 0.9;
    puff(c.x, c.y, { size: 9, n: 4, vx: 20, vy: -10, life: 0.55 }); lines(c.x - 20, c.y, { n: 4, dir: Math.PI, len: 36, spread: 10 }); sfx('shu', c.x + 40, c.y - 48, { size: 74, rot: -0.14, life: 0.65, col: '#5a4fd8', edge: '#ffffff' });
    this.dispatchEvent(new Event('input', { bubbles: true, composed: true })); this.dispatchEvent(new Event('change', { bubbles: true }));
  }
  frame(dt) { const y = this.s.step(dt); this.box.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.3}, ${y})`; }
}
fx.define('sakuga-search', SakugaSearch);
})();
