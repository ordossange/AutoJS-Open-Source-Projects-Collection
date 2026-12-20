// Sakuga Number: a number field with − and + on either side. Each step rolls the counter like an odometer: the old number slides out one
// way while the new one springs in from the other. Hold a button and it repeats, faster the longer it is held. Push past min or max and
// the whole field jolts sideways with ガタッ and wobble marks.
// Keys in the field: ArrowUp/ArrowDown step, PageUp/PageDown ten steps, Home/End min/max; typed numbers are clamped on Enter or blur.
//
// <sakuga-number name="qty" value="1" min="0" max="99" step="1" label="Quantity"></sakuga-number>
// Read and set el.value (a string) or el.valueAsNumber. Fires input on each step and change. With a name, it is sent with its form.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, ticks, wob, sfx } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const btn = (c, l, d) => `<button class="${c}" type="button" tabindex="-1" aria-label="${l}">${icon(c === 'dec' ? 'minus' : 'plus', `<svg viewBox="0 0 14 14" aria-hidden="true"><path d="${d}"/></svg>`)}</button>`;

const STR = { label: 'Number', dec: 'Decrease', inc: 'Increase', required: 'Please enter a number.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-number: strings is not JSON'); return {}; } };
class SakugaNumber extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['value', 'min', 'max', 'strings', 'label'];
  static css = `
    .sk-icon path { stroke: none; }
    input:focus-visible { outline: none; }
    .num { display: inline-flex; align-items: stretch; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); will-change: transform; }
    button { display: grid; place-items: center; width: 46px; padding: 0; border: 0; background: none; cursor: pointer; touch-action: manipulation; user-select: none; -webkit-user-select: none; }
    .dec { border-right: 2.6px solid var(--sk-ink); } .inc { border-left: 2.6px solid var(--sk-ink); }
    button:active:not(:disabled) { background: var(--sk-soft); } button:disabled { opacity: .35; cursor: not-allowed; }
    svg { width: 19px; height: 19px; fill: none; stroke: currentColor; stroke-width: 3.2; stroke-linecap: round; }
    .win { position: relative; overflow: hidden; width: var(--sk-number-width, 80px); }
    input, .gh { width: 100%; height: 50px; padding: 0 6px; border: 0; background: none; text-align: center; font: italic 800 21px/50px "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; outline: none; }
    .gh { position: absolute; inset: 0; pointer-events: none; }
    .num:has(input:focus-visible) { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    :host(:disabled) .num { opacity: .5; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get min() { const v = this.getAttribute('min'); return v === null || v === '' ? -Infinity : +v; }
  get max() { const v = this.getAttribute('max'); return v === null || v === '' ? Infinity : +v; }
  get step() { return +this.getAttribute('step') || 1; }
  get value() { return this.inp ? this.inp.value : this.getAttribute('value') || ''; }
  set value(v) { if (!this.inp) return void this.setAttribute('value', v); this.inp.value = v === '' || v == null ? '' : this.fit(+v); this.sync(); }
  get valueAsNumber() { return this.value === '' ? NaN : +this.value; }
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (!this.inp) return; if (n === 'value') this.value = v; else if (n === 'strings' || n === 'label') this.relabel(); else this.sync(); }
  relabel() { if (!this.inp) return; this.inp.setAttribute('aria-label', this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label')); this.$('.dec').setAttribute('aria-label', this.t('dec')); this.$('.inc').setAttribute('aria-label', this.t('inc')); this.sync(); }
  formDisabledCallback(d) { if (this.inp) { this.inp.disabled = d; this.sync(); } }
  formResetCallback() { this.value = this.getAttribute('value') ?? ''; }
  // clamp and snap to the step, without float dust (0.1 + 0.2)
  fit(v) { const dec = (String(this.step).split('.')[1] || '').length, lo = this.min > -Infinity ? this.min : 0; v = Math.min(this.max, Math.max(this.min, v)); return String(+(lo + Math.round((v - lo) / this.step) * this.step).toFixed(dec)); }
  render() {
    return `<div class="num" part="number">${btn('dec', esc(this.t('dec')), 'M3 7h8')}<div class="win"><span class="gh" aria-hidden="true"></span><input id="field" name="field" part="input" role="spinbutton" inputmode="decimal" autocomplete="off" aria-label="${esc(this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'))}" value="${esc(this.getAttribute('value') ?? '')}"${this.matches(':disabled') ? ' disabled' : ''}></div>${btn('inc', esc(this.t('inc')), 'M3 7h8M7 3v8')}</div>`;
  }
  sync() {
    const inp = this.inp, v = inp.value, n = +v, off = inp.disabled;
    inp.setAttribute('aria-valuenow', v); if (this.min > -Infinity) inp.setAttribute('aria-valuemin', this.min); if (this.max < Infinity) inp.setAttribute('aria-valuemax', this.max);
    this.$('.dec').disabled = off || (v !== '' && n <= this.min); this.$('.inc').disabled = off || (v !== '' && n >= this.max);
    this.internals.setFormValue(v);
    this.internals.setValidity(this.hasAttribute('required') && v === '' ? { valueMissing: true } : {}, this.t('required'), inp);
  }
  setup() {
    const inp = this.inp = this.$('input'); this.gh = this.$('.gh'); this.box = this.$('.num'); this.roll = new Spring(0, 520, 22); this.sh = new Spring(0, 900, 12); this.dir = 1; this.held = 0; this.tok = 0;
    if (inp.value !== '') inp.value = this.fit(+inp.value); this.sync();
    for (const [sel, d] of [['.dec', -1], ['.inc', 1]]) {
      const b = this.$(sel), stop = () => { this.held = 0; };
      b.addEventListener('pointerdown', (e) => { if (inp.disabled || e.button) return; e.preventDefault(); const n = this.held = ++this.tok; this.by(d); this.repeat(n, d, 400); });
      for (const e of ['pointerup', 'pointerleave', 'pointercancel']) b.addEventListener(e, stop);
      b.addEventListener('keydown', (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); this.by(d); } });
    }
    inp.addEventListener('keydown', (e) => {
      const lim = { Home: this.min, End: this.max }[e.key], m = { ArrowUp: 1, ArrowDown: -1, PageUp: 10, PageDown: -10 }[e.key];
      if (m) { e.preventDefault(); this.by(m); } else if (lim !== undefined && Math.abs(lim) !== Infinity) { e.preventDefault(); this.to(lim); }
      else if (e.key === 'Enter') this.commit();
    });
    inp.addEventListener('input', () => { inp.value = inp.value.replace(/[^\d.,-]/g, '').replace(',', '.'); });
    inp.addEventListener('blur', () => this.commit());
  }
  repeat(n, d, ms) { later(ms, () => { if (this.held !== n) return; if (this.by(d)) this.repeat(n, d, Math.max(45, ms * 0.8)); }); }
  commit() {
    const raw = this.inp.value; if (raw === '' || isNaN(+raw)) { if (raw !== '') this.inp.value = this.last ?? ''; this.sync(); return; }
    const v = this.fit(+raw); if (v !== raw) { this.inp.value = v; if (+raw < this.min || +raw > this.max) this.bump(+raw > this.max ? 1 : -1); }
    if (v !== this.last) { this.last = v; this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); }
  }
  by(m) { const cur = this.value === '' || isNaN(+this.value) ? (m > 0 ? Math.max(0, this.min) - this.step : Math.min(0, this.max) + this.step) : +this.value; return this.to(cur + m * this.step); }
  // go to a number: roll the counter, or jolt if it is already at the end. Returns false when it could not move.
  to(n) {
    const old = this.value, v = this.fit(n), d = Math.sign(+v - +old) || Math.sign(n - +old);
    if (v === old) { this.bump(d); return false; }
    this.gh.textContent = old; this.dir = d || 1; this.roll.x = this.dir; this.roll.v = 0;
    this.inp.value = v; this.last = v; this.sync();
    this.dispatchEvent(new Event('input', { bubbles: true })); this.dispatchEvent(new Event('change', { bubbles: true }));
    return true;
  }
  bump(d) {
    if (this.sh.v && Math.abs(this.sh.x) > 0.5) return; const c = at(this.box); this.sh.v = 420 * (d || 1); this.held = 0;
    wob(c.x + (d > 0 ? 1 : -1) * (c.w / 2 + 8), c.y, { dir: d > 0 ? 1 : -1, r: 12 }); ticks(c.x + d * c.w * 0.4, c.y - c.h / 2, { dir: -1.57 + d * 0.5, n: 3, r: 6, len: 12 });
    sfx(word('gata', 'zuza'), c.x + d * 30, c.y - 58, { size: 92, rot: -0.12 * d, life: 0.75 });
  }
  frame(dt) {
    const r = this.roll.step(dt), x = this.sh.step(dt), h = 50;
    this.inp.style.transform = Math.abs(r) < 0.003 ? '' : `translateY(${r * h * 0.8}px)`;   // the new number comes from below when it goes up
    this.gh.style.transform = `translateY(${(r - this.dir) * h * 0.8}px)`; this.gh.style.visibility = Math.abs(r) < 0.003 ? 'hidden' : 'visible';
    this.box.style.transform = Math.abs(x) < 0.05 ? '' : `translateX(${x}px) rotate(${x * 0.25}deg)`;
  }
}
fx.define('sakuga-number', SakugaNumber);
})();
