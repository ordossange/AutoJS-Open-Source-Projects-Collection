// Sakuga Follow: "Theo dõi" turns into "Đang theo dõi". Follow: the button squashes, fills, a check pops in, ジャーン lands and a glint
// opens at its corner. Unfollow: a small puff, no word. aria-pressed carries the state.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, esc, later, squashy, puff, sfx, ticks, kira, wob } = fx;
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const W = (w, f) => (fx.WORDS?.[w] ? w : f);

class SakugaFollow extends fx.Base {
  static delegates = true;
  static observedAttributes = ['following', 'disabled', 'pending'];
  static css = `
    button { display: inline-flex; align-items: center; gap: 6px; height: 38px; padding: 0 16px; border: 2.4px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); box-shadow: 4px 4px 0 var(--sk-soft); font: italic 800 15px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; white-space: nowrap; cursor: pointer; touch-action: manipulation; user-select: none; -webkit-user-select: none; will-change: transform; }
    [aria-pressed=true] { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    button:disabled { opacity: .5; cursor: not-allowed; }
    :host([pending]) button { cursor: progress; }
    .ic { display: inline-grid; } .fb { width: 15px; height: 15px; fill: none; stroke: currentColor; stroke-width: 3.6; stroke-linecap: round; stroke-linejoin: round; }`;
  get following() { return this.on ?? this.hasAttribute('following'); }
  set following(v) { this.set({ following: v }); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, v) { if (!this.ready || this.quiet) return; if (name === 'following') this.set({ following: v !== null }); else this.sync(); }
  render() { return `<button type="button" part="button" aria-pressed="false"><span class="ic"></span><span class="t"></span></button>`; }
  setup() { this.b = this.$('button'); this.on = this.hasAttribute('following'); this.sq = squashy(this.b, { low: 0.8, wide: 0.3 }); this.b.addEventListener('click', () => this.toggle()); this.sync(); }
  sync() {
    this.b.setAttribute('aria-pressed', String(this.on)); this.b.disabled = this.hasAttribute('disabled'); this.b.setAttribute('aria-busy', String(this.pending));
    this.$('.t').textContent = this.on ? this.getAttribute('label-on') || 'Đang theo dõi' : this.getAttribute('label') || 'Theo dõi';
    this.$('.ic').innerHTML = icon(this.on ? 'check' : 'plus', `<svg class="fb" viewBox="0 0 20 20" aria-hidden="true"><path d="${this.on ? 'M3.5 10.5l4.5 4.5 8.5-10' : 'M10 3.5v13M3.5 10h13'}"/></svg>`, { size: 16, tone: 'line' });
  }
  toggle() {
    if (this.pending || this.hasAttribute('disabled')) return;
    this.snap = { following: this.on }; this.on = !this.on; this.sync();
    const c = at(this.b), q = at(this.b, 1, 0);
    if (this.on) { this.sq.s.x = 0.66; this.sq.pop.x = 1.12; ticks(q.x - 4, q.y - 2, { dir: -0.9, n: 3, r: 5, len: 15 }); later(240, () => kira(q.x - 8, q.y + 4, { r: 10 }));
      wob(c.x - c.w / 2 - 6, c.y, { dir: -1, r: 10 }); sfx(W('jaan', 'pon'), c.x + 6, c.y - 52, { size: 112, rot: -0.08, life: 0.9 }); }
    else { this.sq.s.x = 0.86; puff(c.x, c.y, { size: 8, n: 4, life: 0.45 }); }
    this.emit('follow', { following: this.on });
  }
  set({ following } = {}) {
    if (!this.ready) { if (following != null) this.toggleAttribute('following', !!following); return; }
    if (following != null) this.on = !!following; this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); this.sq.tilt.x = 4; }
  frame(dt) { this.sq.step(dt); }
}
fx.define('sakuga-follow', SakugaFollow);
})();
