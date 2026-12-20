// Sakuga OTP: a one-time-code input drawn as N boxes. Each character pops into its box; a paste (or SMS autofill) fills the boxes one after
// another in a staggered run of pops. When the last box fills, a burst goes off behind the row with ジャーン and chips fly.
// It is one real <input autocomplete="one-time-code"> under the boxes, so typing, Backspace, paste and autofill all work as usual.
//
// <sakuga-otp name="code" length="6" group="3" label="Verification code"></sakuga-otp>  (type="alphanumeric" for letters too)
// Read and set el.value. Fires input, change and complete { value } when every box is full. With a name, it is sent with its form.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, rnd, ticks, puff, burst, shards, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);

const STR = { label: '{n}-digit code', required: 'Enter all {n} characters.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-otp: strings is not JSON'); return {}; } };
class SakugaOtp extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static css = `
    .otp { position: relative; display: flex; align-items: center; gap: 8px; }
    .b { display: grid; place-items: center; width: 46px; height: 56px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); box-shadow: var(--sk-sh); font: italic 800 26px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; will-change: transform; }
    .b.on { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .b.on:empty::after { content: ""; width: 3px; height: 26px; background: var(--sk-ink); animation: blink 1s steps(1) infinite; }
    @keyframes blink { 50% { opacity: 0; } }
    .sep { width: 12px; height: 4px; border-radius: 2px; background: var(--sk-ink); }
    input { position: absolute; inset: 0; width: 100%; height: 100%; margin: 0; padding: 0; border: 0; opacity: 0; font-size: 16px; cursor: text; }
    input:disabled { cursor: not-allowed; } :host(:disabled) .otp { opacity: .5; }
    @media (max-width: 420px) { .b { width: 40px; height: 50px; font-size: 22px; } .otp { gap: 6px; } }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  static observedAttributes = ['strings', 'label'];
  attributeChangedCallback(n) { if (n === 'strings') this._s = null; this.relabel(); }
  relabel() { if (!this.inp) return; this.inp.setAttribute('aria-label', this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label', { n: this.length })); this.sync(); }
  get length() { return Math.max(1, Math.min(12, +this.getAttribute('length') || 6)); }
  get value() { return this.inp ? this.inp.value : this.getAttribute('value') || ''; }
  set value(v) { if (!this.inp) return void this.setAttribute('value', v); this.inp.value = this.clean(v); this.prev = this.inp.value; this.sync(); }
  formDisabledCallback(d) { if (this.inp) this.inp.disabled = d; }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  clean(v) { const a = this.getAttribute('type') === 'alphanumeric'; return String(v ?? '').toUpperCase().replace(a ? /[^A-Z0-9]/g : /\D/g, '').slice(0, this.length); }
  render() {
    const n = this.length, g = +this.getAttribute('group') || 0, a = this.getAttribute('type') === 'alphanumeric';
    const boxes = Array.from({ length: n }, (_, i) => `${g && i && i % g === 0 ? '<span class="sep"></span>' : ''}<span class="b" part="box"></span>`).join('');
    return `<div class="otp" part="otp"><div style="display:contents" aria-hidden="true">${boxes}</div><input id="field" name="field" part="input" autocomplete="one-time-code" inputmode="${a ? 'text' : 'numeric'}" aria-label="${esc(this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label', { n }))}" spellcheck="false"${this.matches(':disabled') ? ' disabled' : ''}></div>`;
  }
  sync() {
    const v = this.inp.value, n = this.length, focused = this.root.activeElement === this.inp;
    this.bx.forEach((b, i) => { b.textContent = v[i] || ''; b.classList.toggle('on', focused && i === Math.min(v.length, n - 1)); });
    this.internals.setFormValue(v);
    this.internals.setValidity(!this.hasAttribute('required') ? {} : !v ? { valueMissing: true } : v.length < n ? { tooShort: true } : {}, this.t('required', { n }), this.inp);
  }
  setup() {
    const inp = this.inp = this.$('input'); this.bx = this.$$('.b'); this.sp = this.bx.map(() => new Spring(1, 560, 12)); this.back = this.backLayer();
    inp.value = this.clean(this.getAttribute('value')); this.prev = inp.value; this.sync();
    const end = () => { const l = inp.value.length; inp.setSelectionRange(l, l); };   // typing always goes on the end, like the boxes show
    for (const e of ['focus', 'click', 'keyup']) inp.addEventListener(e, () => { end(); this.sync(); });
    inp.addEventListener('blur', () => this.sync());
    inp.addEventListener('input', () => {
      const was = this.prev, v = inp.value = this.clean(inp.value); this.prev = v; this.sync(); end();
      const from = v.startsWith(was) ? was.length : 0, added = v.length - from;
      for (let i = from; i < v.length; i++) later((i - from) * (added > 1 ? 60 : 0), () => this.pop(i, added > 1));
      this.dispatchEvent(new Event('input', { bubbles: true, composed: true }));
      if (v.length === this.length && v !== was) later(added > 1 ? added * 60 + 60 : 40, () => this.done());
    });
  }
  pop(i, quiet) {
    const b = this.bx[i]; if (!b) return; const c = at(b); this.sp[i].x = 1.35;
    if (!quiet) ticks(c.x + 14, c.y - 22, { dir: -1.1, n: 2, r: 5, len: 9, life: 0.35 }); else puff(c.x, c.y - c.h / 2, { size: 5, n: 2, vy: -12, life: 0.4 });
  }
  done() {
    if (this.inp.value.length !== this.length) return; const c = at(this.$('.otp'));
    burst(c.x, c.y, { r: Math.min(90, c.w * 0.4), spikes: 15, life: 0.45, layer: this.back });   // behind the boxes, so the code stays readable shards(c.x, c.y, { n: 9, speed: 240, size: 7, arc: 6.28, grav: 300 });
    for (const d of [-1, 1]) puff(c.x + d * (c.w / 2 + 8), c.y - 6, { size: rnd(9, 12), n: 4, vx: d * 30, vy: -14, life: 0.8 });
    sfx(word('jaan', 'kachi'), c.x + 10, c.y - 74, { size: 140, rot: -0.1, life: 1 }); this.bx.forEach((_, i) => { this.sp[i].x = 0.86; });
    this.emit('complete', { value: this.inp.value }); this.dispatchEvent(new Event('change', { bubbles: true }));
  }
  frame(dt) { this.sp.forEach((s, i) => { const y = s.step(dt); this.bx[i].style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${y})`; }); }
}
fx.define('sakuga-otp', SakugaOtp);
})();
