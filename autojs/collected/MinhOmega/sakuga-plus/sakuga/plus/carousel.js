// Sakuga Carousel: one slide at a time, moved by swipe, drag, the arrow buttons, the dots or the arrow keys.
// The strip follows the hand; past either end it gives like rubber and springs back with wobble marks. Let go and it springs to the
// nearest slide, leaning into the move by its speed; a slide change lands サッ with speed lines trailing the way it came from.
// Slides that are not showing are inert, so Tab never lands on a hidden one.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, clamp, lines, sfx, wob, hollow } = fx;
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const ARROW = (d) => icon(d[1] === '1' ? 'chevron-left' : 'chevron-right', { size: 18 }, `<svg viewBox="0 0 16 16" aria-hidden="true"><path d="${d}"/></svg>`);

class SakugaCarousel extends fx.Base {
  static css = `
    :host { display: block; min-width: 0; max-width: 100%; }
    .vp { overflow: hidden; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); touch-action: pan-y; cursor: grab; }
    .vp.drag { cursor: grabbing; } .vp:focus-visible { outline-offset: 4px; }
    .track { display: flex; will-change: transform; }
    ::slotted(*) { flex: 0 0 100%; min-width: 0; box-sizing: border-box; user-select: none; -webkit-user-select: none; }
    .nav { display: flex; align-items: center; justify-content: center; gap: 12px; margin-top: 14px; }
    .nav button.ar { display: grid; place-items: center; width: 40px; height: 40px; padding: 0; border: 2.6px solid var(--sk-ink); border-radius: 50%; background: var(--sk-card); box-shadow: 2px 3px 0 var(--sk-soft); cursor: pointer; }
    .nav button.ar:disabled { opacity: .35; cursor: default; box-shadow: none; }
    .ar { color: var(--sk-ink); } .ar svg:not(.sk-icon) { width: 16px; height: 16px; fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; }
    .dots { display: flex; gap: 2px; }
    .dots button { width: 24px; height: 24px; padding: 0; border: 0; background: none; cursor: pointer; display: grid; place-items: center; }
    .dots i { display: block; width: 10px; height: 10px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); transition: width .3s cubic-bezier(.3, 1.7, .5, 1); }
    .dots [aria-current=true] i { width: 22px; background: var(--sk-acc); }`;
  get index() { return this.i || 0; }
  set index(n) { this.go(+n, true); }
  get slides() { return [...this.children]; }
  render() {
    return `<div role="region" aria-roledescription="carousel" aria-label="${esc(this.getAttribute('label') || 'Carousel')}"><div class="vp" tabindex="0" part="viewport"><div class="track"><slot></slot></div></div>`
      + `<div class="nav" part="nav"><button class="ar prev" type="button" aria-label="Previous slide">${ARROW('M10 3L5 8l5 5')}</button><div class="dots"></div><button class="ar next" type="button" aria-label="Next slide">${ARROW('M6 3l5 5-5 5')}</button></div></div>`;
  }
  setup() {
    this.vp = this.$('.vp'); this.track = this.$('.track'); this.x = new Spring(0, 230, 23); this.i = 0; this.w = 1;
    this.$('.prev').onclick = () => this.go(this.i - 1); this.$('.next').onclick = () => this.go(this.i + 1);
    this.vp.addEventListener('keydown', (e) => { const d = { ArrowLeft: -1, ArrowRight: 1 }[e.key]; if (d && e.target === this.vp) { e.preventDefault(); this.go(this.i + d); } });
    this.addEventListener('focusin', () => { this.vp.scrollLeft = 0; });
    this.$('slot').addEventListener('slotchange', () => this.build());
    new ResizeObserver(() => { this.w = this.vp.clientWidth || 1; this.x.x = this.x.to = -this.i * this.w; }).observe(this.vp);
    // drag: the strip follows the pointer; a mostly vertical move is left to the page
    let s = null;
    this.vp.addEventListener('pointerdown', (e) => { if (e.button) return; s = { x: e.clientX, y: e.clientY, dx: 0, t: performance.now(), v: 0, on: false }; });
    this.vp.addEventListener('pointermove', (e) => {
      if (!s) return; const dx = e.clientX - s.x, now = performance.now();
      if (!s.on) { if (Math.abs(dx) < 8) return; if (Math.abs(e.clientY - s.y) > Math.abs(dx)) { s = null; return; } s.on = true; try { this.vp.setPointerCapture(e.pointerId); } catch {} this.vp.classList.add('drag'); }
      s.v = (dx - s.dx) / Math.max(1, now - s.t) * 1000; s.dx = dx; s.t = now;
      let x = -this.i * this.w + dx; const lo = -(this.slides.length - 1) * this.w; if (x > 0) x *= 0.35; else if (x < lo) x = lo + (x - lo) * 0.35;
      this.x.x = this.x.to = x; this.x.v = 0;
    });
    const end = () => {
      if (!s) return; const was = s; s = null; if (!was.on) return; this.vp.classList.remove('drag');
      const block = (e) => { e.preventDefault(); e.stopPropagation(); }; this.vp.addEventListener('click', block, true); setTimeout(() => this.vp.removeEventListener('click', block, true), 0);
      const d = was.dx < -this.w * 0.18 || was.v < -450 ? 1 : was.dx > this.w * 0.18 || was.v > 450 ? -1 : 0; this.x.v = was.v;
      if (d) this.go(this.i + d); else this.x.to = -this.i * this.w;
    };
    this.vp.addEventListener('pointerup', end); this.vp.addEventListener('pointercancel', end);
    this.build();
  }
  build() {
    const n = this.slides.length; this.i = clamp(this.i, 0, Math.max(0, n - 1));
    this.$('.dots').innerHTML = this.slides.map((_, k) => `<button type="button" aria-label="Go to slide ${k + 1}"><i></i></button>`).join('');
    this.$$('.dots button').forEach((b, k) => { b.onclick = () => this.go(k); });
    this.slides.forEach((el, k) => { el.setAttribute('role', 'group'); el.setAttribute('aria-roledescription', 'slide'); el.setAttribute('aria-label', `${k + 1} of ${n}`); });
    this.go(this.i, true);
  }
  // past an end: wobble marks at that edge
  bump(d) { const c = at(this.vp, d > 0 ? 1 : 0, 0.5); wob(c.x + d * 6, c.y, { dir: d, r: 22 }); }
  // go to slide n. quiet: no effects and no change event. Returns false when n is past an end.
  go(n, quiet) {
    const len = this.slides.length; if (!len) return false;
    if (n < 0 || n >= len) { if (!quiet) { this.x.to = -this.i * this.w; this.x.v += (n < 0 ? 1 : -1) * 400; this.bump(n < 0 ? -1 : 1); } return false; }
    const was = this.i; this.i = n; this.x.to = -n * this.w; if (quiet) { this.x.x = this.x.to; this.x.v = 0; }
    this.slides.forEach((el, k) => { el.inert = k !== n; });
    this.$$('.dots button').forEach((b, k) => b.setAttribute('aria-current', String(k === n)));
    this.$('.prev').disabled = n === 0; this.$('.next').disabled = n === len - 1;
    if (!quiet && n !== was) {
      const dir = Math.sign(n - was), c = at(this.vp, dir > 0 ? 0.92 : 0.08, 0.5);
      lines(c.x, c.y, { n: 6, dir: dir > 0 ? 0 : Math.PI, len: 70, spread: c.h * 0.32, life: 0.32 });
      sfx(fx.WORDS.sa ? 'sa' : 'shu', at(this.vp).x + dir * 40, c.y - c.h / 2 - 8, { size: 90, rot: -0.12 * dir, life: 0.7, ...(fx.WORDS.sa ? {} : hollow()) });
      this.dispatchEvent(new CustomEvent('change', { bubbles: true, detail: { index: n } }));
    }
    return true;
  }
  frame(dt) {
    const x = this.x; x.step(dt); if (Math.abs(x.x - x.to) < 0.2 && Math.abs(x.v) < 1) { x.x = x.to; x.v = 0; }
    const t = `translateX(${x.x.toFixed(1)}px) skewX(${clamp(-x.v * 0.004, -7, 7).toFixed(2)}deg)`; if (t !== this.lastT) this.track.style.transform = this.lastT = t;
  }
}
fx.define('sakuga-carousel', SakugaCarousel);
})();
