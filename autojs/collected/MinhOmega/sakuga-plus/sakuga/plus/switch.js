// Sakuga Switch: a light switch on springs, no painted frames. Flip it on and the knob smears across (stretched by its own speed),
// the track floods behind it a beat later, and the landing throws a splash crown and a puff with カチッ. Flip it off and the knob skids
// back with speed lines and leaves a small puff where it was.
//
// <sakuga-switch name="wifi" checked>Wi-Fi</sakuga-switch>. Read el.checked. Fires change. With a name it is sent with its form like a checkbox.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, puff, splash, lines, ticks, sfx } = fx;

const STR = { required: 'Turn this on to continue.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-switch: strings is not JSON'); return {}; } };
class SakugaSwitch extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['checked', 'label', 'strings'];
  static css = `
    label { display: inline-flex; align-items: center; gap: 12px; cursor: pointer; user-select: none; -webkit-user-select: none; }
    button { position: relative; flex: none; width: 66px; height: 38px; padding: 0; border: var(--sk-bw) solid var(--sk-ink); border-radius: 19px; background: var(--sk-card); box-shadow: var(--sk-sh); cursor: pointer; overflow: hidden; touch-action: manipulation; will-change: transform; }
    .fl { position: absolute; inset: 0 auto 0 0; width: calc(var(--f, 0) * 100%); background: var(--sk-pri); }
    .kn { position: absolute; top: 3px; left: 3px; width: 26px; height: 26px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 50%; background: #fff; will-change: transform; }
    button:disabled { cursor: not-allowed; } :host(:disabled) label { opacity: .5; cursor: not-allowed; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get checked() { return this.b ? this.b.getAttribute('aria-checked') === 'true' : this.hasAttribute('checked'); }
  set checked(v) { if (!this.b) return void this.toggleAttribute('checked', !!v); this.b.setAttribute('aria-checked', !!v); this.sync(); }
  get value() { return this.getAttribute('value') || 'on'; }
  relabel() { if (this.b) this.sync(); }
  attributeChangedCallback(n, _, v) { if (n === 'strings') { this._s = null; return this.relabel(); } if (!this.b) return; if (n === 'checked') this.checked = v !== null; else this.b.setAttribute('aria-label', v || ''); }
  formDisabledCallback(d) { if (this.b) this.b.disabled = d; }
  formResetCallback() { this.checked = this.hasAttribute('checked'); this.s.x = this.f.x = +this.checked; }
  render() {
    const l = this.getAttribute('label');
    return `<label part="label"><button type="button" role="switch" part="switch" aria-checked="${this.hasAttribute('checked')}"${l ? ` aria-label="${esc(l)}"` : ''}${this.matches(':disabled') ? ' disabled' : ''}><span class="fl"></span><span class="kn" part="knob"></span></button><slot></slot></label>`;
  }
  sync() {
    const on = this.checked; this.s.to = this.f.to = +on;
    this.internals.setFormValue(on ? this.value : null);
    this.internals.setValidity(this.hasAttribute('required') && !on ? { valueMissing: true } : {}, this.t('required'), this.b);
  }
  setup() {
    const b = this.b = this.$('button'); this.kn = this.$('.kn');
    this.s = new Spring(0, 420, 19); this.f = new Spring(0, 90, 14); this.sq = new Spring(1, 600, 14); this.sync(); this.s.x = this.f.x = this.s.to;
    b.addEventListener('pointerdown', () => { if (!b.disabled) this.sq.to = 0.86; });
    for (const e of ['pointerup', 'pointerleave', 'pointercancel']) b.addEventListener(e, () => { this.sq.to = 1; });
    b.addEventListener('click', () => {
      this.checked = !this.checked; const r = at(b), on = this.checked, end = r.x + (on ? 1 : -1) * (r.w / 2 - 19);
      if (on) later(110, () => { splash(end, r.y - r.h / 2 + 2, { w: 30, h: 22, life: 0.6 }); puff(end + 22, r.y - 14, { size: 8, n: 3, vx: 14, vy: -12, life: 0.6 }); ticks(end + 6, r.y - 10, { dir: -0.7, n: 3, r: 22, len: 10 });
        sfx('kachi', r.x + 44, r.y - 58, { size: 84, rot: -0.1, life: 0.8 }); });
      else { lines(r.x + 18, r.y, { n: 4, dir: 0, len: 30, spread: 9, life: 0.28 }); later(90, () => puff(r.x + r.w / 2 - 19, r.y - 6, { size: 6, n: 3, life: 0.45 })); }
      this.dispatchEvent(new Event('input', { bubbles: true })); this.dispatchEvent(new Event('change', { bubbles: true }));
    });
  }
  frame(dt) {
    const x = this.s.step(dt), v = this.s.v, f = this.f.step(dt), y = this.sq.step(dt), W = this.b.clientWidth - 32, st = 1 + Math.min(1.3, Math.abs(v) * 0.16);
    this.kn.style.transformOrigin = v > 0 ? '0 50%' : '100% 50%';
    this.kn.style.transform = `translateX(${x * W}px) scale(${st}, ${1 / Math.sqrt(st)})`;
    this.b.style.setProperty('--f', Math.max(0, Math.min(1.02, f)).toFixed(3));
    this.b.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.4}, ${y})`;
  }
}
fx.define('sakuga-switch', SakugaSwitch);
})();
