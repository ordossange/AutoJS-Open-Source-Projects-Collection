// Sakuga Rating Breakdown: the average (big number + the rating stars, part filled) and five bars, 5★ down to 1★, with counts.
// Plain at rest. set([...]) with new counts: the bars spring to their new lengths one after another and the average rolls.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, ticks } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const STAR = '<path d="M12 2.6l2.9 6 6.5.9-4.7 4.6 1.1 6.5L12 17.5l-5.8 3.1 1.1-6.5L2.6 9.5l6.5-.9z"/>';
const row = (cls) => `<span class="${cls}">${Array(5).fill(`<svg viewBox="0 0 24 24">${STAR}</svg>`).join('')}</span>`;
const parse = (s) => (s || '').split(',').map((x) => Math.max(0, +x || 0)).concat([0, 0, 0, 0, 0]).slice(0, 5);

// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { label: 'Phân bố đánh giá', unit: 'đánh giá', row: '{s} sao: {n}' };

class SakugaRatingBreakdown extends fx.Base {
  static observedAttributes = ['counts'];
  static css = `
    :host { display: block; min-width: 0; }
    .rb { display: grid; grid-template-columns: auto 1fr; gap: 6px 18px; align-items: center; }
    .avg { display: grid; justify-items: center; gap: 4px; }
    .big { font: italic 800 44px/1 ${DISP}; font-variant-numeric: tabular-nums; }
    .stars { position: relative; display: inline-flex; }
    .stars span { display: inline-flex; }
    .stars .on { position: absolute; inset: 0 auto 0 0; overflow: hidden; width: calc(var(--f, 0) * 100%); }
    svg { flex: none; width: 18px; height: 18px; fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 2.3; stroke-linejoin: round; }
    .on svg { fill: var(--sk-pri); }
    .tot { color: var(--sk-dim); font-size: 13px; }
    ol { display: grid; gap: 5px; margin: 0; padding: 0; list-style: none; min-width: 0; }
    li { display: grid; grid-template-columns: 2.2em 1fr 3.2em; align-items: center; gap: 8px; font: 700 13px/1 system-ui, sans-serif; font-variant-numeric: tabular-nums; }
    .bar { height: 12px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); overflow: hidden; }
    .bar i { display: block; height: 100%; background: var(--sk-pri); transform-origin: left; }
    li:first-child .bar i { background: var(--sk-acc); }
    .n { color: var(--sk-dim); text-align: right; }
    @media (max-width: 360px) { .rb { grid-template-columns: 1fr; } }`;
  get counts() { return [...this.c]; }
  get average() { const t = this.c.reduce((a, b) => a + b, 0); return t ? this.c.reduce((a, n, i) => a + n * (5 - i), 0) / t : 0; }
  get i() { return this._i ||= I18N(this, STR); }
  render() {
    return `<div class="rb" part="breakdown"><div class="avg"><b class="big"></b><span class="stars" role="img">${row('off')}${row('on')}</span><span class="tot"></span></div>`
      + `<ol aria-label="${esc(this.getAttribute('label') || this.i.t('label'))}">${[5, 4, 3, 2, 1].map((s) => `<li><span aria-hidden="true">${s}★</span><span class="bar"><i></i></span><span class="n"></span><span class="sr"></span></li>`).join('')}</ol></div>`;
  }
  setup() { this.c = parse(this.getAttribute('counts')); this.fs = this.c.map(() => new Spring(0, 170, 15)); this.avg = new Spring(0, 120, 16); this.bars = this.$$('.bar i'); this.big = this.$('.big'); this.st = this.$('.stars'); this.sync(true); }
  attributeChangedCallback(_, was, v) { if (this.ready && was !== v) this.set(parse(v)); }
  sync(snap) {
    const t = this.c.reduce((a, b) => a + b, 0), max = Math.max(1, ...this.c), a = this.average;
    this.$$('li').forEach((li, i) => { const f = this.c[i] / max; li.querySelector('.n').textContent = this.c[i].toLocaleString(this.i.lang); li.querySelector('.sr').textContent = this.i.t('row', { s: 5 - i, n: this.c[i].toLocaleString(this.i.lang) });
      if (snap) this.fs[i].x = this.fs[i].to = f; else later(i * 60, () => { this.fs[i].to = f; }); });
    this.avg.to = a; if (snap) this.avg.x = a;
    this.$('.tot').textContent = `${t.toLocaleString(this.i.lang)} ${this.getAttribute('unit') || this.i.t('unit')}`; this.$('.stars').setAttribute('aria-label', `${a.toFixed(1)} / 5`);
  }
  // new counts, 5★ first: animates
  set(counts) { this.c = parse(Array.isArray(counts) ? counts.join(',') : counts); this.sync(); const c = at(this.$('.big')); ticks(c.x, c.y, { dir: -Math.PI / 2, n: 3, r: c.w / 2 + 2, len: 11, fan: 0.5 }); }
  frame(dt) {
    this.bars.forEach((b, i) => { b.style.transform = `scaleX(${Math.max(0, this.fs[i].step(dt)).toFixed(4)})`; });
    const a = this.avg.step(dt), txt = Math.max(0, a).toLocaleString(this.i.lang, { minimumFractionDigits: 1, maximumFractionDigits: 1 }); if (this.big.textContent !== txt) this.big.textContent = txt; this.st.style.setProperty('--f', Math.max(0, Math.min(1, a / 5)).toFixed(4));
  }
}
fx.define('sakuga-rating-breakdown', SakugaRatingBreakdown);
})();
