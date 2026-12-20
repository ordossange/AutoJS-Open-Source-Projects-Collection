// Sakuga Spinner: a drawn loading spinner. Three smoke puffs roll round a ring, swelling and shrinking in turn, chased by a pink
// crescent. With long (or long="6", seconds) a wait that goes on that long gets ゴゴゴゴ once and the puffs churn harder.
// Reduced motion: it turns at a third of the speed and never draws the lettering.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, esc, sfx, puff, TAU } = fx;

class SakugaSpinner extends fx.Base {
  static css = `
    :host { --size: 44px; }
    svg { display: block; width: var(--size); height: var(--size); overflow: visible; }
    .o { fill: var(--sk-soft); stroke: var(--sk-ink); stroke-width: 2.6; } .l { fill: var(--sk-card); }
    .cr { fill: none; stroke: var(--sk-acc); stroke-width: 5.5; stroke-linecap: round; }
    .ring { fill: none; stroke: var(--sk-track); stroke-width: 2; stroke-dasharray: 2 5; }`;
  render() {
    const z = +this.getAttribute('size'); if (z) this.style.setProperty('--size', z + 'px');
    return `<span role="status" part="spinner"><svg viewBox="-30 -30 60 60" aria-hidden="true"><circle class="ring" r="18"/><path class="cr" d=""/>${[0, 1, 2].map(() => '<g><circle class="o" r="6"/><circle class="l" r="4.6"/></g>').join('')}</svg><span class="sr">${esc(this.getAttribute('label') || 'Loading')}</span></span>`;
  }
  setup() { this.a = 0; this.t = 0; this.said = false; this.gs = this.$$('g'); this.cr = this.$('.cr'); }
  connectedCallback() { super.connectedCallback(); this.t = 0; this.said = false; }
  frame(dt) {
    this.t += dt; const long = this.hasAttribute('long') ? +this.getAttribute('long') || 4 : 0, hard = long && this.t > long ? 1.6 : 1;
    this.a += dt * (fx.calm ? 1.4 : 4.2) * hard; const a = this.a, t = this.t;
    this.gs.forEach((g, i) => {
      const an = a + i * TAU / 3, r = 6.2 + 3 * (0.5 + 0.5 * Math.sin(t * 5 * hard + i * 2.1)), x = Math.cos(an) * 18, y = Math.sin(an) * 18;
      g.firstChild.setAttribute('r', r.toFixed(2)); g.lastChild.setAttribute('r', (r * 0.74).toFixed(2)); g.lastChild.setAttribute('cx', (-r * 0.2).toFixed(2)); g.lastChild.setAttribute('cy', (-r * 0.28).toFixed(2));
      g.setAttribute('transform', `translate(${x.toFixed(2)} ${y.toFixed(2)})`);
    });
    const h = a * 1.35 + 1.0, len = 0.9 + 0.5 * Math.sin(t * 3), R = 28, p = (u) => `${(Math.cos(u) * R).toFixed(2)} ${(Math.sin(u) * R).toFixed(2)}`;
    this.cr.setAttribute('d', `M${p(h - len)}A${R} ${R} 0 0 1 ${p(h)}`);
    if (long && !this.said && t > long && this.offsetParent) {
      this.said = true; const c = at(this); sfx('gogo', c.x + 10, c.y - c.h / 2 - 34, { size: 104, rot: -0.1, life: 2.2 }); puff(c.x - c.w / 2 - 6, c.y + 8, { size: 8, n: 3, vx: -20, life: 0.7 });
    }
  }
}
fx.define('sakuga-spinner', SakugaSpinner);
})();
