// Sakuga Badge: a small label, optionally with a count. Plain at rest. When the count changes it pops: it squashes flat, springs
// up a size too big and settles, with two wedges at its corner and a hollow ポン (a puff too when the count went up).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, puff, ticks, sfx, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaBadge extends fx.Base {
  static observedAttributes = ['count', 'max'];
  static css = `
    :host { --bg: var(--sk-pri); --fg: var(--sk-pri-ink, #1d1a4a); }
    :host([variant=secondary]) { --bg: var(--sk-soft); --fg: var(--sk-ink); }
    :host([variant=outline]) { --bg: var(--sk-card); --fg: var(--sk-ink); }
    :host([variant=accent]) { --bg: var(--sk-acc); --fg: var(--sk-on-acc, #fff); }
    :host([variant=ink]) { --bg: var(--sk-ink); --fg: var(--sk-card, #fff); }
    .b { display: inline-flex; align-items: center; gap: 5px; height: 25px; padding: 0 10px; border: 2.4px solid var(--sk-ink); border-radius: 999px; background: var(--bg); color: var(--fg); font: italic 800 13px/1 ${DISP}; letter-spacing: .01em; white-space: nowrap; box-shadow: 2px 3px 0 var(--sk-soft); will-change: transform; }
    :host([variant=secondary]) .b, :host([variant=outline]) .b { box-shadow: 2px 3px 0 var(--sk-pri); }
    .n { font-variant-numeric: tabular-nums; } .n:empty { display: none; }
    .has .n { margin-left: 1px; padding: 1px 6px; border-radius: 999px; background: var(--sk-card); color: var(--sk-ink); }`;
  get count() { return this.hasAttribute('count') ? +this.getAttribute('count') || 0 : null; }
  set count(n) { this.setAttribute('count', n); }
  text() { const n = this.count, m = +(this.getAttribute('max') || 99); return n === null ? '' : n > m ? m + '+' : String(n); }
  attributeChangedCallback(name, old, v) {
    if (!this.ready) return; this.$('.n').textContent = this.text();
    if (name === 'count' && old !== null && v !== null && +old !== +v) this.pop(+v > +old);
  }
  render() { return `<span class="b" part="badge"><slot></slot><span class="n">${this.text()}</span></span>`; }
  setup() { this.b = this.$('.b'); this.s = new Spring(1, 520, 12); this.$('slot').addEventListener('slotchange', (e) => this.b.classList.toggle('has', e.target.assignedNodes().some((n) => n.textContent.trim()))); }
  // the pop the count change plays. up: a puff as well
  pop(up = true) {
    this.s.x = 0.55; this.s.v = 9; const c = at(this.b, 1, 0);
    ticks(c.x - 2, c.y + 2, { dir: -0.9, n: 2, r: 5, len: 10, life: 0.4 }); if (up) puff(c.x - 6, c.y + 4, { size: 5, n: 2, life: 0.45 });
    sfx('pon', c.x + 22, c.y - 16, { size: 56, rot: 0.1, life: 0.7, ...hollow() });
  }
  frame(dt) { const y = this.s.step(dt); this.b.style.transform = Math.abs(y - 1) < 0.002 && Math.abs(this.s.v) < 0.02 ? '' : `scale(${1 + (1 - y) * 0.5}, ${y})`; }
}
fx.define('sakuga-badge', SakugaBadge);
})();
