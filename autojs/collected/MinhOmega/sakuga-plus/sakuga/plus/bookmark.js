// Sakuga Bookmark: a ribbon that flips over like a page when you save, lands filled with ペラッ and two wedges at its tail.
// Unsave: it flips back plain in a small puff. aria-pressed carries the state.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, sfx, ticks, lines } = fx;
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const W = (w, f) => (fx.WORDS?.[w] ? w : f);

class SakugaBookmark extends fx.Base {
  static delegates = true;
  static observedAttributes = ['saved', 'disabled', 'pending'];
  static css = `
    button { display: inline-grid; place-items: center; width: 40px; height: 40px; padding: 0; border: 2px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); cursor: pointer; touch-action: manipulation; }
    button:disabled { opacity: .5; cursor: not-allowed; }
    :host([pending]) button { cursor: progress; }
    .ic { display: inline-grid; place-items: center; will-change: transform; } .fb { width: 22px; height: 24px; fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 2.3; stroke-linejoin: round; overflow: visible; will-change: transform; }
    [aria-pressed=true] .fb { fill: var(--sk-pri); }
    [aria-pressed=true] .fold { fill: var(--sk-ink); }
    .fold { fill: none; stroke: none; }`;
  get saved() { return this.on ?? this.hasAttribute('saved'); }
  set saved(v) { this.set({ saved: v }); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, v) { if (!this.ready || this.quiet) return; if (name === 'saved') this.set({ saved: v !== null }); else this.sync(); }
  render() {
    const t = esc(this.getAttribute('label') || 'Lưu');
    return `<button type="button" part="button" aria-pressed="false" aria-label="${t}" title="${t}"><span class="ic"></span></button>`;
  }
  setup() { this.b = this.$('button'); this.ic = this.$('.ic'); this.on = this.hasAttribute('saved'); this.fl = new Spring(1, 340, 15); this.b.addEventListener('click', () => this.toggle()); this.sync(); }
  sync() { this.b.setAttribute('aria-pressed', String(this.on)); this.b.disabled = this.hasAttribute('disabled'); this.b.setAttribute('aria-busy', String(this.pending));
    this.ic.innerHTML = icon('bookmark', `<svg class="fb" viewBox="0 0 22 24" aria-hidden="true"><path d="M4 2.5h14v19l-7-5.2-7 5.2z"/><path class="fold" d="M4 2.5h14v3H4z"/></svg>`, { size: 24, tone: this.on ? 'solid' : 'line' }); }
  toggle() {
    if (this.pending || this.hasAttribute('disabled')) return;
    this.snap = { saved: this.on }; this.on = !this.on; this.sync(); this.fl.x = -1; this.fl.v = 0;   // flip from its back side
    const c = at(this.ic);
    if (this.on) { ticks(c.x, c.y + 14, { dir: Math.PI / 2, n: 2, r: 6, len: 12, fan: 0.9 }); lines(c.x + 16, c.y, { n: 3, dir: 0, len: 22, spread: 8, life: 0.25 });
      sfx(W('pera', 'kachi'), c.x + 20, c.y - 44, { size: 80, rot: -0.1, life: 0.75 }); }
    else puff(c.x, c.y, { size: 6, n: 3, life: 0.4 });
    this.emit('bookmark', { saved: this.on });
  }
  set({ saved } = {}) {
    if (!this.ready) { if (saved != null) this.toggleAttribute('saved', !!saved); return; }
    if (saved != null) this.on = !!saved; this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); this.fl.x = 0.6; }
  frame(dt) { const f = this.fl.step(dt); this.ic.style.transform = Math.abs(f - 1) < 0.002 ? '' : `perspective(80px) rotateY(${((1 - f) * 90).toFixed(1)}deg) translateY(${(-Math.abs(1 - f) * 5).toFixed(1)}px)`; }
}
fx.define('sakuga-bookmark', SakugaBookmark);
})();
