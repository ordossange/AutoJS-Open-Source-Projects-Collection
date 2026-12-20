// Sakuga Like: a heart button with a count. Like it: the heart squashes, springs up pink, hearts float off and チュッ lands in hollow
// letters, wedges fan out. Unlike: the heart goes out in a small puff. aria-pressed carries the state.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, sfx, ticks, kira, hollow } = fx;
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const W = (w, f) => (fx.WORDS?.[w] ? w : f);

// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { label: 'Thích' };

class SakugaLike extends fx.Base {
  static delegates = true;
  static observedAttributes = ['liked', 'count', 'disabled', 'pending'];
  static css = `
    button { display: inline-flex; align-items: center; gap: 6px; height: 38px; padding: 0 13px 0 9px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); font: 700 14px/1 system-ui, sans-serif; font-variant-numeric: tabular-nums; cursor: pointer; touch-action: manipulation; user-select: none; -webkit-user-select: none; }
    button:disabled { opacity: .5; cursor: not-allowed; }
    :host([pending]) button { cursor: progress; }
    .ic { display: inline-grid; place-items: center; will-change: transform; } .fb { width: 24px; height: 24px; fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 2.2; stroke-linejoin: round; overflow: visible; will-change: transform; }
    [aria-pressed=true] .fb { fill: var(--sk-acc); }
    :host([no-count]) .c { display: none; } :host([no-count]) button { padding: 0 8px; }`;
  get liked() { return this.on ?? this.hasAttribute('liked'); }
  set liked(v) { this.set({ liked: v }); }
  get count() { return this.n ?? (+this.getAttribute('count') || 0); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, v) { if (!this.ready || this.quiet) return; if (name === 'liked') this.set({ liked: v !== null }); else if (name === 'count') this.set({ count: v }); else this.sync(); }
  get i() { return this._i ||= I18N(this, STR); }
  render() { return `<button type="button" part="button" aria-pressed="false" ><span class="ic"></span><span class="sr">${esc(this.getAttribute('label') || this.i.t('label'))} </span><span class="c"></span></button>`; }
  setup() { this.b = this.$('button'); this.ic = this.$('.ic'); this.on = this.hasAttribute('liked'); this.n = Math.max(0, +this.getAttribute('count') || 0); this.s = new Spring(1, 560, 12); this.b.addEventListener('click', () => this.toggle()); this.sync(); }
  sync() { this.b.setAttribute('aria-pressed', String(this.on)); this.b.disabled = this.hasAttribute('disabled'); this.b.setAttribute('aria-busy', String(this.pending)); this.$('.c').textContent = this.n.toLocaleString(this.i.lang);
    this.ic.innerHTML = icon('heart', `<svg class="fb" viewBox="0 0 24 24" aria-hidden="true"><path d="M12 20.5C6 16.4 2.6 13 2.6 8.9 2.6 6.1 4.8 4 7.4 4c1.9 0 3.6 1.1 4.6 2.7C13 5.1 14.7 4 16.6 4c2.6 0 4.8 2.1 4.8 4.9 0 4.1-3.4 7.5-9.4 11.6z"/></svg>`, { size: 24, tone: this.on ? 'duo' : 'line', accent: this.on }); }
  toggle() {
    if (this.pending || this.hasAttribute('disabled')) return;
    this.snap = { liked: this.on, count: this.n }; this.on = !this.on; this.n = Math.max(0, this.n + (this.on ? 1 : -1)); this.sync();
    const c = at(this.ic);
    if (this.on) { this.s.x = 0.35; ticks(c.x, c.y, { dir: -Math.PI / 2, n: 7, r: 17, len: 13, fan: 0.75, life: 0.5 });
      fx.hearts ? fx.hearts(c.x, c.y - 6, { n: 5, size: 8, spread: 24 }) : kira(c.x + 14, c.y - 16, { r: 9 });
      sfx(W('chu', 'pon'), c.x + 22, c.y - 48, { size: 84, rot: -0.12, life: 0.8, ...hollow() }); }
    else { this.s.x = 0.7; puff(c.x, c.y, { size: 7, n: 3, life: 0.4 }); }
    this.emit('like', { liked: this.on, count: this.n });
  }
  set({ liked, count } = {}) {
    if (!this.ready) { if (liked != null) this.toggleAttribute('liked', !!liked); if (count != null) this.setAttribute('count', count); return; }
    if (liked != null) this.on = !!liked; if (count != null) this.n = Math.max(0, +count || 0); this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); this.s.x = 0.8; }
  frame(dt) { const y = this.s.step(dt); this.ic.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${(1 + (1 - y) * 0.4).toFixed(3)}, ${y.toFixed(3)})`; }
}
fx.define('sakuga-like', SakugaLike);
})();
