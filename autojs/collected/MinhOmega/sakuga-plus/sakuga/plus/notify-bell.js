// Sakuga Notify Bell: a bell button with a count badge. A new notification (count goes up, or ring()): the bell swings from its top
// on a loose rotational spring, its clapper lags behind, shock lines jolt out above it, ビリビリ lands and the badge pops.
// Count back to 0: the badge shrinks away. The click is an ordinary click; open your list on it.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, sfx, ticks, wob } = fx;
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const W = (w, f) => (fx.WORDS?.[w] ? w : fx.WORDS?.pika ? 'pika' : f);

class SakugaNotifyBell extends fx.Base {
  static delegates = true;
  static observedAttributes = ['count', 'label'];
  static css = `
    button { position: relative; display: grid; place-items: center; width: 44px; height: 44px; padding: 0; border: 2px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); cursor: pointer; touch-action: manipulation; }
    .ic { display: inline-grid; transform-origin: 50% 8%; will-change: transform; } .fb { width: 26px; height: 26px; overflow: visible; transform-origin: 50% 8%; will-change: transform; }
    .bd { fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 2.2; stroke-linejoin: round; }
    .cl { fill: var(--sk-ink); }
    .sh { fill: var(--sk-soft); }
    .n { position: absolute; top: -9px; right: -9px; min-width: 22px; height: 22px; padding: 0 5px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); font: 800 12px/18px system-ui, sans-serif; text-align: center; font-variant-numeric: tabular-nums; will-change: transform; }
    .n[hidden] { display: none; }`;
  get count() { return this.c ?? (+this.getAttribute('count') || 0); }
  set count(v) { this.setAttribute('count', v); }
  render() {
    return `<button type="button" part="button"><span class="ic">${icon('bell', '<svg class="fb" viewBox="0 0 24 24" aria-hidden="true"><path class="sh" d="M6.5 10.5a5.5 5.5 0 0 1 11 0v4.2l1.8 2.8H4.7l1.8-2.8z" transform="translate(1.6 1.6)"/><path class="bd" d="M12 2.4v1.5M6.5 10.5a5.5 5.5 0 0 1 11 0v4.2l1.8 2.8H4.7l1.8-2.8z"/><circle class="cl" cx="12" cy="19.8" r="2.1"/></svg>', { size: 26 })}</span><span class="n" part="badge" aria-hidden="true" hidden></span></button>`;
  }
  setup() { this.b = this.$('button'); this.ic = this.$('.ic'); this.cl = this.$('.cl'); this.r = new Spring(0, 190, 4.5); this.k = new Spring(0, 260, 8); this.bs = new Spring(1, 520, 12); this.c = Math.max(0, +this.getAttribute('count') || 0); this.sync(); }
  attributeChangedCallback(name, was) { if (!this.ready) return; const old = this.c; this.c = Math.max(0, +this.getAttribute('count') || 0); this.sync(); if (name === 'count' && this.c > old) this.ring(); else if (name === 'count' && !this.c && old) this.bs.x = 1.2; }
  sync() {
    const n = this.c, max = +this.getAttribute('max') || 99, badge = this.$('.n'); badge.textContent = n > max ? `${max}+` : String(n); if (n) badge.hidden = false;
    this.b.setAttribute('aria-label', `${this.getAttribute('label') || 'Thông báo'}${n ? `, ${n} ${this.getAttribute('new-label') || 'mới'}` : ''}`);
  }
  // the swing; called for you when count goes up
  ring() {
    if (!this.b) return; this.r.v += 420; this.k.v -= 600; this.bs.x = 0.3; this.$('.n').hidden = !this.c; const c = at(this.ic);
    fx.emanata ? fx.emanata(this.ic, { n: 5, fan: 1.8, len: 10 }) : (wob(c.x - 18, c.y, { dir: -1, r: 9 }), wob(c.x + 18, c.y, { dir: 1, r: 9 }));
    ticks(c.x + 16, c.y - 16, { dir: -0.8, n: 2, r: 4, len: 11 }); sfx(W('biri', 'kachi'), c.x + 34, c.y - 40, { size: 84, rot: -0.12, life: 0.8 });
  }
  frame(dt) {
    const r = this.r.step(dt), k = this.k.step(dt), b = this.bs.step(dt), badge = this.$('.n');
    this.ic.style.transform = Math.abs(r) < 0.05 && Math.abs(this.r.v) < 0.5 ? '' : `rotate(${r.toFixed(2)}deg)`;
    if (this.cl) this.cl.style.transform = Math.abs(k) < 0.05 ? '' : `translateX(${(k * 0.08).toFixed(2)}px)`;
    if (!this.c && !badge.hidden) { this.bs.to = 0; if (b < 0.05) { badge.hidden = true; this.bs.x = this.bs.to = 1; } } else this.bs.to = 1;
    badge.style.transform = Math.abs(b - 1) < 0.002 ? '' : `scale(${Math.max(0, b).toFixed(3)})`;
  }
}
fx.define('sakuga-notify-bell', SakugaNotifyBell);
})();
