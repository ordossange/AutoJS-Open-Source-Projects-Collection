// Sakuga Skeleton: a placeholder block while content loads. No shimmer: a calm two-tone block (the light tone over the shadow tone,
// like every drawn shape in the set) whose shadow edge slowly breathes in and out. Reduced motion: it holds still.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');

class SakugaSkeleton extends fx.Base {
  static css = `
    :host { display: block; width: var(--w, 100%); }
    .s { display: grid; gap: 9px; }
    i { display: block; height: var(--h, 16px); border: 2px solid var(--sk-track); border-radius: 9px; background: var(--sk-chip, #f1f0fb); box-shadow: inset -3px -3px 0 var(--sk-soft); animation: breathe 2.4s ease-in-out infinite alternate; animation-delay: calc(var(--n) * -.35s); }
    :host([shape=circle]) i { width: var(--h, 44px); height: var(--h, 44px); border-radius: 50%; }
    :host([shape=text]) i { height: 12px; border-radius: 6px; } :host([shape=text]) i:last-child:not(:first-child) { width: 62%; }
    @keyframes breathe { from { box-shadow: inset -2px -2px 0 var(--sk-soft); } to { box-shadow: inset -8px -6px 0 var(--sk-soft); } }
    :host(:not([data-on])) i { animation-play-state: paused; }   /* off screen: no breathing, so no repaint every frame */
    @media (prefers-reduced-motion: reduce) { i { animation: none; } }`;
  setup() {
    // perf: a running box-shadow animation repaints every frame even below the fold (the feed's load-more sentinel sits there all the time)
    this.io = new IntersectionObserver(([e]) => this.toggleAttribute('data-on', e.isIntersecting));
    this.io.observe(this);
  }
  render() {
    const n = Math.max(1, Math.min(20, +this.getAttribute('lines') || 1)), h = this.getAttribute('height');
    if (h) this.style.setProperty('--h', /^\d+$/.test(h) ? h + 'px' : h); const w = this.getAttribute('width'); if (w) this.style.setProperty('--w', /^\d+$/.test(w) ? w + 'px' : w);
    if (!this.hasAttribute('aria-hidden')) this.setAttribute('aria-hidden', 'true');
    return `<div class="s" part="skeleton">${Array.from({ length: n }, (_, i) => `<i style="--n:${i}"></i>`).join('')}</div>`;
  }
}
fx.define('sakuga-skeleton', SakugaSkeleton);
})();
