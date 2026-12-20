// Sakuga Presence: a "N người đang xem" pill with a breathing live dot. When the count changes the number pops (up: two wedges fly off it;
// down: it dips). The dot is the one thing that moves at rest, because it means "live"; under reduced motion it holds still.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, ticks } = fx;

// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { label: '{n} người đang xem' };

class SakugaPresence extends fx.Base {
  static observedAttributes = ['count', 'label'];
  static css = `
    .p { display: inline-flex; align-items: center; gap: 7px; height: 30px; padding: 0 12px 0 10px; border: 1.5px solid var(--sk-line, #dcdaf0); border-radius: 999px; background: var(--sk-card); font: 600 13px/1 system-ui, sans-serif; white-space: nowrap; }
    .dot { flex: none; width: 10px; height: 10px; border: 2px solid var(--sk-ink); border-radius: 50%; background: var(--sk-acc); animation: breathe 1.6s ease-in-out infinite; }
    @keyframes breathe { 50% { transform: scale(1.35); } }
    @media (prefers-reduced-motion: reduce) { .dot { animation: none; } }
    b { display: inline-block; font-weight: 800; font-variant-numeric: tabular-nums; will-change: transform; }
    :host([count="0"]) .dot { background: var(--sk-track); animation: none; }`;
  get count() { return this.c ?? (+this.getAttribute('count') || 0); }
  set count(v) { this.setAttribute('count', v); }
  get i() { return this._i ||= I18N(this, STR); }
  render() { return `<span class="p" part="pill"><i class="dot" aria-hidden="true"></i><span class="t"></span></span>`; }
  setup() { this.s = new Spring(1, 520, 12); this.c = Math.max(0, +this.getAttribute('count') || 0); this.sync(); }
  attributeChangedCallback() {
    if (!this.ready) return; const old = this.c; this.c = Math.max(0, +this.getAttribute('count') || 0); this.sync(); if (this.c === old) return;
    this.s.x = this.c > old ? 0.45 : 1.25; if (this.c > old) { const c = at(this.num); ticks(c.x, c.y, { dir: -Math.PI / 2, n: 2, r: 9, len: 9, fan: 0.8, life: 0.35 }); }
  }
  sync() {
    const [a, b = ''] = (this.getAttribute('label') || this.i.t('label', { n: '{n}' })).split('{n}');
    this.$('.t').innerHTML = `${esc(a)}<b>${this.c.toLocaleString(this.i.lang)}</b>${esc(b)}`; this.num = this.$('b');
  }
  frame(dt) { const y = this.s.step(dt); this.num.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${y.toFixed(3)}) translateY(${((1 - y) * 5).toFixed(1)}px)`; }
}
fx.define('sakuga-presence', SakugaPresence);
})();
