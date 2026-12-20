// Sakuga Empty: the "nothing here" state, with a drawn tumbleweed on a strip of ground, a title, a line of text and a slot for an action.
// The first time it comes on screen the tumbleweed rolls in from the left, bouncing lower each time and kicking dust where it lands,
// rocks to a stop with wobble marks, and a dotted シーン hangs over the silence. After that it holds still.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, wob, sfx, dotted, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const WEED = '<g class="tw"><circle class="o" r="21"/><circle class="l" cx="-3.6" cy="-4.8" r="16"/>'
  + '<path class="s" d="M-15-7c8-9 22-8 27 3M-13 9c7 6 19 5 25-5M-5-19c-7 11-6 27 5 35M7-18c5 9 2 21-9 31M-19 2c10-3 25 2 34 11M-9-14c9 2 15 9 15 18M17-11l7-5M-20-9l-6-4M14 15l5 6M-17 13l-6 4"/></g>';

class SakugaEmpty extends fx.Base {
  static observedAttributes = ['heading', 'description'];
  static css = `
    :host { display: block; }
    .e { display: flex; flex-direction: column; align-items: center; padding: 22px 18px; text-align: center; }
    svg { width: 200px; height: 78px; overflow: visible; }
    .o { fill: var(--sk-soft); stroke: var(--sk-ink); stroke-width: 2.6; } .l { fill: var(--sk-card); }
    .s, .gr { fill: none; stroke: var(--sk-ink); stroke-width: 1.8; stroke-linecap: round; } .gr { stroke-width: 2.2; }
    h3 { margin: 14px 0 4px; font: italic 800 20px/1.2 ${DISP}; letter-spacing: -.01em; }
    p { max-width: 340px; margin: 0 0 14px; color: var(--sk-dim); font-size: 14.5px; }
    h3:empty, p:empty { display: none; }`;
  attributeChangedCallback() { if (this.ready) { this.$('h3').textContent = this.getAttribute('heading') || ''; this.$('p').textContent = this.getAttribute('description') || ''; } }
  render() {
    return `<div class="e" part="empty"><svg viewBox="-100 -50 200 78" aria-hidden="true"><path class="gr" d="M-92 22H92M-70 22l3-6M-64 22l1-4M44 22l3-6M50 22l1-4M-20 22l2-3"/>${WEED}</svg>`
      + `<h3 part="title">${esc(this.getAttribute('heading') || 'Nothing here yet')}</h3><p part="description">${esc(this.getAttribute('description') || '')}</p><slot></slot></div>`;
  }
  setup() {
    this.tw = this.$('.tw'); this.x = new Spring(0, 40, 9); this.hop = 0; this.hv = 0; this.rolling = false;
    new IntersectionObserver((es, o) => { if (es.some((e) => e.isIntersecting)) { o.disconnect(); this.roll(); } }, { threshold: 0.6 }).observe(this);
  }
  // roll the tumbleweed in again
  roll() { if (fx.calm) return; this.x.x = -150; this.x.v = 0; this.x.to = 0; this.hop = 0; this.hv = -150; this.bounces = 0; this.rolling = true; this.said = false; }
  pt(dx = 0, dy = 0) { const b = this.$('svg').getBoundingClientRect(), s = b.width / 200; return { x: b.left + scrollX + (100 + this.x.x + dx) * s, y: b.top + scrollY + (50 + dy) * s }; }
  frame(dt) {
    if (!this.rolling) return; const x = this.x.step(dt);
    this.hv += 900 * dt; this.hop += this.hv * dt;   // a hop: up, gravity, down
    if (this.hop > 0) { this.hop = 0; if (Math.abs(this.hv) > 60 && x < -6) { const c = this.pt(0, 22); puff(c.x - 10, c.y - 4, { size: 6, n: 3, vx: -24, vy: -10, life: 0.5 }); this.hv *= -0.55; } else this.hv = 0; }
    this.tw.setAttribute('transform', `translate(${x.toFixed(1)} ${this.hop.toFixed(1)}) rotate(${(x * 2.8).toFixed(1)})`);
    if (!this.said && x > -2 && Math.abs(this.x.v) < 30) {
      this.said = true; const c = this.pt(0, 0); wob(c.x + 28, c.y, { dir: 1, r: 12 }); wob(c.x - 28, c.y, { dir: -1, r: 12 });
      sfx(fx.WORDS.shiin ? 'shiin' : 'pon', c.x + 86, c.y - 34, { size: 104, rot: -0.08, life: 1.6, ...(fx.WORDS.shiin ? dotted() : hollow()) });
    }
    if (Math.abs(x) < 0.05 && Math.abs(this.x.v) < 0.05 && !this.hop) { this.rolling = false; this.tw.setAttribute('transform', ''); }
  }
}
fx.define('sakuga-empty', SakugaEmpty);
})();
