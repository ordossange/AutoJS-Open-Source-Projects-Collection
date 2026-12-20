// Sakuga Scroll Area: a box that scrolls its content, with a thin ink scrollbar. Plain while you scroll.
// Hitting the top or bottom with speed is the beat: the content bumps past the edge and springs back, wobble marks at that edge,
// and ゴロゴロ rolls off it.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, clamp, sfx, wob, hollow } = fx;

class SakugaScrollArea extends fx.Base {
  static css = `
    :host { display: block; height: 220px; }
    .box { height: 100%; overflow: hidden; border: 2.4px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); }
    :host([bare]) .box { border: 0; border-radius: 0; background: none; }
    .vp { height: 100%; overflow: auto; overscroll-behavior: contain; scrollbar-width: thin; scrollbar-color: var(--sk-ink) transparent; }
    .vp::-webkit-scrollbar { width: 8px; height: 8px; } .vp::-webkit-scrollbar-track { background: transparent; }
    .vp::-webkit-scrollbar-thumb { border: 2px solid var(--sk-card); border-radius: 8px; background: var(--sk-ink); }
    .vp:focus-visible { outline-offset: -4px; }
    .in { padding: 12px 14px; will-change: transform; }
    :host([bare]) .in { padding: 0; }`;
  render() { return `<div class="box" part="box"><div class="vp" tabindex="0" role="region" aria-label="${esc(this.getAttribute('label') || 'Scrollable content')}" part="viewport"><div class="in"><slot></slot></div></div></div>`; }
  setup() {
    const vp = this.vp = this.$('.vp'); this.in = this.$('.in'); this.y = new Spring(0, 420, 14); this.v = 0; this.lastT = 0; this.lastTop = 0; this.quiet = 0;
    vp.addEventListener('scroll', () => {
      const now = performance.now(), top = vp.scrollTop, dt = Math.max(1, now - this.lastT);
      this.v = (top - this.lastTop) / dt * 1000; this.lastT = now; this.lastTop = top;
      const max = vp.scrollHeight - vp.clientHeight, end = top <= 0 ? -1 : top >= max - 1 ? 1 : 0;
      if (end && end !== this.edge && Math.sign(this.v) === end && Math.abs(this.v) > 250) this.bump(end, Math.abs(this.v));
      this.edge = end;
    }, { passive: true });
    vp.addEventListener('wheel', (e) => {   // pushing on past the end: a smaller bump
      const max = vp.scrollHeight - vp.clientHeight, d = Math.sign(e.deltaY);
      if (max > 0 && ((d > 0 && vp.scrollTop >= max - 1) || (d < 0 && vp.scrollTop <= 0)) && fx.now - this.quiet > 0.7) this.bump(d, 300, true);
    }, { passive: true });
  }
  // the content bumps past an edge (d: 1 bottom, -1 top) and springs back. small: no lettering
  bump(d, speed, small) {
    this.quiet = fx.now; this.y.v = -d * clamp(speed, 200, 2400) * 0.35; const c = at(this.vp, 0.5, d > 0 ? 1 : 0);
    wob(c.x - c.w / 2 + 14, c.y - d * 10, { dir: -1, r: 10 }); wob(c.x + c.w / 2 - 14, c.y - d * 10, { dir: 1, r: 10 });
    if (!small) sfx(fx.WORDS.goro ? 'goro' : 'zuza', c.x + c.w / 2 - 30, c.y + d * 26, { size: 92, rot: -0.1, life: 0.85, ...(fx.WORDS.goro ? {} : hollow()) });
  }
  frame(dt) { const y = this.y.step(dt); this.in.style.transform = Math.abs(y) < 0.05 && Math.abs(this.y.v) < 0.05 ? '' : `translateY(${y.toFixed(2)}px)`; }
}
fx.define('sakuga-scroll-area', SakugaScrollArea);
})();
