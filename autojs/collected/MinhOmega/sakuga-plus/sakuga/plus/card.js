// Sakuga Card: a panel with header, content and footer slots. Plain at rest. Hover (or focus inside) lifts it up and to the left
// on a spring while its lavender shadow grows under it, overshooting and settling. With pressable it is one big button: press
// squashes it, letting go springs it back with wedges at its corner and a hollow ポチッ.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, ticks, sfx, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaCard extends fx.Base {
  static observedAttributes = ['heading', 'description'];
  static css = `
    :host { display: block; }
    .c { display: flex; flex-direction: column; height: 100%; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: 6px 7px 0 var(--sk-soft); will-change: transform; }
    :host([pressable]) .c { cursor: pointer; user-select: none; -webkit-user-select: none; touch-action: manipulation; }
    :host(:focus-visible) { outline: none; } :host(:focus-visible) .c { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    header { padding: 18px 20px 0; } footer { display: flex; flex-wrap: wrap; align-items: center; gap: 10px; padding: 0 20px 18px; }
    header[hidden], footer[hidden] { display: none; }
    .t { margin: 0; font: italic 800 20px/1.2 ${DISP}; letter-spacing: -.01em; } .d { margin: 4px 0 0; color: var(--sk-dim); font-size: 14px; }
    .t:empty, .d:empty { display: none; }
    main { flex: 1; padding: 14px 20px 18px; }`;
  attributeChangedCallback() { if (this.ready) { this.$('.t').textContent = this.getAttribute('heading') || ''; this.$('.d').textContent = this.getAttribute('description') || ''; this.slots(); } }
  render() {
    return `<div class="c" part="card"><header part="header"><slot name="header"><h3 class="t">${esc(this.getAttribute('heading') || '')}</h3><p class="d">${esc(this.getAttribute('description') || '')}</p></slot></header>`
      + '<main part="content"><slot></slot></main><footer part="footer"><slot name="footer"></slot></footer></div>';
  }
  slots() {
    const has = (n) => this.$(`slot[name=${n}]`).assignedNodes().length > 0;
    this.$('header').hidden = !has('header') && !this.getAttribute('heading') && !this.getAttribute('description'); this.$('footer').hidden = !has('footer');
  }
  setup() {
    this.c = this.$('.c'); this.lift = new Spring(0, 300, 13); this.p = new Spring(1, 520, 15);
    this.$$('slot').forEach((s) => s.addEventListener('slotchange', () => this.slots())); this.slots();
    const up = () => { this.lift.to = 1; }, down = () => { if (!this.matches(':focus-within')) this.lift.to = 0; };
    this.addEventListener('pointerenter', up); this.addEventListener('pointerleave', down); this.addEventListener('focusin', up); this.addEventListener('focusout', () => requestAnimationFrame(down));
    if (!this.hasAttribute('pressable')) return;
    this.setAttribute('role', 'button'); if (!this.hasAttribute('tabindex')) this.tabIndex = 0;
    this.addEventListener('pointerdown', () => { this.p.to = 0.94; });
    for (const e of ['pointerup', 'pointerleave', 'pointercancel']) this.addEventListener(e, () => { this.p.to = 1; });
    this.addEventListener('keydown', (e) => { if ((e.key === 'Enter' || e.key === ' ') && e.target === this) { e.preventDefault(); this.click(); } });
    this.addEventListener('click', () => { this.p.x = Math.min(this.p.x, 0.92); const c = at(this.c, 1, 0);
      ticks(c.x - 10, c.y + 4, { dir: -0.85, n: 3, r: 6, len: 16, life: 0.45 }); sfx(fx.WORDS.pochi ? 'pochi' : 'kachi', c.x - 40, c.y - 22, { size: 72, rot: 0.08, life: 0.7, ...hollow() }); });
  }
  frame(dt) {
    const L = this.lift.step(dt), p = this.p.step(dt), still = Math.abs(L - this.lift.to) < 0.002 && Math.abs(this.lift.v) < 0.02 && Math.abs(p - 1) < 0.002 && Math.abs(this.p.v) < 0.02;
    const t = still && !this.lift.to ? '' : `translate(${(-2 * L).toFixed(2)}px, ${(-4 * L).toFixed(2)}px) scale(${(1 + (1 - p) * 0.35).toFixed(3)}, ${p.toFixed(3)})`;
    if (t === this.lastT) return; this.lastT = t; this.c.style.transform = t; this.c.style.boxShadow = t ? `${(6 + 4 * L).toFixed(1)}px ${(7 + 5 * L).toFixed(1)}px 0 var(--sk-soft)` : '';
  }
}
fx.define('sakuga-card', SakugaCard);
})();
