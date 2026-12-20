// Sakuga Ticker: a number that rolls its digits to each new value, each digit on its own spring, so they spin past the ones between
// and settle with a little overshoot, stretching with their speed. A big jump also throws speed lines the way it went and pops the number.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, clamp, lines, ticks } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaTicker extends fx.Base {
  static observedAttributes = ['value'];
  static css = `
    :host { font: italic 900 32px/1 ${DISP}; letter-spacing: -.02em; }
    .t { display: inline-flex; font-variant-numeric: tabular-nums; will-change: transform; }
    .col { display: inline-block; height: 1.12em; overflow: hidden; }
    .col i { display: flex; flex-direction: column; font-style: inherit; will-change: transform; } .col i span { height: 1.12em; line-height: 1.12em; }
    .ch { line-height: 1.12em; white-space: pre; }`;
  get value() { return +(this.getAttribute('value') || 0); }
  set value(n) { this.setAttribute('value', n); }
  attributeChangedCallback(_, old, v) { if (this.ready) this.roll(+old || 0, +v || 0); }
  render() { return '<span class="t" part="number" aria-hidden="true"></span><span class="sr"></span>'; }
  setup() {
    this.t = this.$('.t'); this.cols = []; this.pop = new Spring(1, 480, 12);
    const loc = this.getAttribute('locale') || document.documentElement.lang || undefined, dec = +(this.getAttribute('decimals') || 0);
    try { this.nf = new Intl.NumberFormat(loc, { minimumFractionDigits: dec, maximumFractionDigits: dec }); } catch { this.nf = new Intl.NumberFormat(undefined, { maximumFractionDigits: dec }); }
    if (this.hasAttribute('live')) this.$('.sr').setAttribute('aria-live', 'polite');
    this.roll(this.value, this.value, true);
  }
  // rebuild the digit columns for the new text, keeping the springs of the columns that stay (lined up from the right)
  roll(from, to, quiet) {
    const s = this.nf.format(to), old = this.cols; this.$('.sr').textContent = (this.getAttribute('prefix') || '') + s + (this.getAttribute('suffix') || '');
    const cols = [...s].map((ch, i) => {
      const prev = old[old.length - (s.length - i)], dig = /\d/.test(ch);
      if (dig && prev?.sp) { prev.sp.to = +ch; return prev; }
      const sp = dig ? new Spring(quiet ? +ch : 0, 170 + i * 6, 15) : null; if (sp) sp.to = +ch; return { ch, sp };
    });
    this.t.innerHTML = (this.getAttribute('prefix') ? `<span class="ch">${fx.esc(this.getAttribute('prefix'))}</span>` : '')
      + cols.map((c) => (c.sp ? '<span class="col"><i>' + '0123456789'.split('').map((d) => `<span>${d}</span>`).join('') + '</i></span>' : `<span class="ch">${fx.esc(c.ch)}</span>`)).join('')
      + (this.getAttribute('suffix') ? `<span class="ch">${fx.esc(this.getAttribute('suffix'))}</span>` : '');
    const strips = [...this.t.querySelectorAll('.col i')]; let k = 0; for (const c of cols) if (c.sp) c.el = strips[k++];
    this.cols = cols; this.paint();
    if (quiet) return; const d = to - from, big = Math.abs(d) >= Math.max(100, Math.abs(from) * 0.25);
    if (big) { this.pop.x = 1.18; const c = at(this.t); lines(c.x, c.y + (d > 0 ? c.h / 2 : -c.h / 2), { n: 5, dir: d > 0 ? Math.PI / 2 : -Math.PI / 2, len: 30, spread: c.w * 0.4, life: 0.35 }); ticks(c.x + c.w / 2 + 4, c.y - c.h / 2, { dir: -0.8, n: 3, r: 4, len: 10, life: 0.4 }); }
  }
  paint(dt = 0) {
    for (const c of this.cols) if (c.sp && c.el) { const y = c.sp.step(dt), st = clamp(1 + Math.abs(c.sp.v) * 0.02, 1, 1.35); c.el.style.transform = `translateY(${(-y * 1.12).toFixed(3)}em)${st > 1.01 ? ` scaleY(${st.toFixed(3)})` : ''}`; }
  }
  frame(dt) {
    if (this.cols.some((c) => c.sp && (Math.abs(c.sp.x - c.sp.to) > 0.001 || Math.abs(c.sp.v) > 0.01))) this.paint(dt);
    const p = this.pop.step(dt); this.t.style.transform = Math.abs(p - 1) < 0.002 && Math.abs(this.pop.v) < 0.02 ? '' : `scale(${p})`;
  }
}
fx.define('sakuga-ticker', SakugaTicker);
})();
