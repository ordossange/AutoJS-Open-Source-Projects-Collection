// Sakuga Price Tag: a manga price tag hanging from a pin by a string through its hole. When the price changes it gets knocked and swings
// on a loose spring, the number pops, and for a deal (old above price) the old price is struck through, a pink −X% badge lands and a glint opens.
// At rest it just hangs at a slight tilt.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, ticks, kira, puff } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { old: 'Giá cũ' };
const money = (n, cur, lang) => (cur === 'VND' ? `${Math.round(n).toLocaleString(lang)}₫` : new Intl.NumberFormat(lang, { style: 'currency', currency: cur }).format(n));
const num = (v) => (v == null || v === '' || isNaN(+v) ? null : +v);

class SakugaPriceTag extends fx.Base {
  static observedAttributes = ['price', 'old', 'currency'];
  static css = `
    :host { display: inline-block; padding: 30px 14px 10px 4px; max-width: 100%; }
    .w { position: relative; }
    .str { position: absolute; left: 6px; top: -28px; width: 40px; height: 56px; overflow: visible; pointer-events: none; z-index: 1; }
    .str path { fill: none; stroke: var(--sk-ink); stroke-width: 2; stroke-linecap: round; }
    .str circle { fill: var(--sk-acc); stroke: var(--sk-ink); stroke-width: 2; }
    .tag { position: relative; display: flex; align-items: stretch; transform-origin: 12px 26px; will-change: transform; }
    .pt { flex: none; width: 26px; height: 52px; margin-right: -1px; overflow: visible; }
    .pt .sh { fill: var(--sk-soft); } .pt .bd { fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 3; stroke-linejoin: round; } .pt circle { fill: var(--sk-card); stroke: var(--sk-ink); stroke-width: 2.4; }
    .body { display: flex; align-items: baseline; gap: 8px; min-width: 0; height: 52px; padding: 0 14px 0 4px; border: 3px solid var(--sk-ink); border-left: 0; border-radius: 0 10px 10px 0; background: var(--sk-card); box-shadow: 6px 7px 0 var(--sk-soft); line-height: 46px; white-space: nowrap; }
    .now { display: inline-block; font: italic 800 23px/1 ${DISP}; font-variant-numeric: tabular-nums; }
    .old { position: relative; color: var(--sk-dim); font-weight: 700; font-size: 14px; font-variant-numeric: tabular-nums; }
    .old::after { content: ""; position: absolute; left: -3px; right: -3px; top: 52%; height: 2.5px; background: var(--sk-acc); transform: scaleX(var(--strike, 1)); transform-origin: left; }
    .old[hidden], .off[hidden] { display: none; }
    .off { align-self: center; padding: 2px 7px; border: 2px solid var(--sk-ink); border-radius: 7px; background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); font: 800 12px/1.3 system-ui, sans-serif; transform: rotate(-6deg); }`;
  get i() { return this._i ||= I18N(this, STR); }
  render() {
    return `<div class="w" part="tag"><svg class="str" viewBox="0 0 40 56" aria-hidden="true"><path d="M30 4C22 14 12 30 6 54"/><circle cx="30" cy="4" r="4"/></svg>`
      + `<div class="tag"><svg class="pt" viewBox="0 0 26 52" aria-hidden="true"><path class="sh" d="M32 7H17L6 33l11 26h15z"/><path class="bd" d="M27 1.5H15.5L1.5 26l14 24.5H27z"/><circle cx="12" cy="26" r="4"/></svg>`
      + `<div class="body"><span class="sr old-l"></span><s class="old" hidden></s><b class="now"></b><span class="off" hidden></span></div></div></div>`;
  }
  setup() {
    this.tag = this.$('.tag'); this.nowEl = this.$('.now'); this.a = new Spring(-6, 70, 3.2); this.a.to = -6; this.pop = new Spring(1, 520, 12); this.strike = new Spring(1, 300, 20); this.offS = new Spring(1, 520, 12); this.sync();
  }
  attributeChangedCallback(name, was, v) { if (!this.ready || was === v) return; this.sync(true); }
  get price() { return num(this.getAttribute('price')); }
  set price(v) { this.setAttribute('price', v); }
  sync(loud) {
    const cur = this.getAttribute('currency') || 'VND', p = this.price, o = num(this.getAttribute('old')), deal = p != null && o != null && o > p, old = this.$('.old'), off = this.$('.off');
    this.nowEl.textContent = p == null ? '—' : money(p, cur, this.i.lang); old.hidden = !deal; off.hidden = !deal;
    if (deal) { old.textContent = money(o, cur, this.i.lang); off.textContent = `−${Math.round((1 - p / o) * 100)}%`; }
    this.$('.old-l').textContent = deal ? this.getAttribute('old-label') || this.i.t('old') : '';
    if (!loud) return;
    if (!fx.calm) this.a.v += (this.a.x > -6 ? -1 : 1) * 150; this.pop.x = 0.55; const c = at(this.nowEl);
    ticks(c.x, c.y - c.h / 2, { dir: -Math.PI / 2, n: 3, r: 6, len: 12, fan: 0.6 });
    if (deal) { this.strike.x = 0; this.offS.x = 0.2; later(220, () => { const q = at(off); kira(q.x + q.w / 2, q.y - q.h / 2, { r: 10 }); }); } else puff(c.x + c.w / 2 + 6, c.y, { size: 5, n: 3, life: 0.4 });
  }
  frame(dt) {
    const a = this.a.step(dt), p = this.pop.step(dt), s = this.strike.step(dt), o = this.offS.step(dt);
    this.tag.style.transform = `rotate(${a.toFixed(2)}deg)`;
    this.nowEl.style.transform = Math.abs(p - 1) < 0.002 ? '' : `scale(${(1 + (1 - p) * 0.4).toFixed(3)}, ${p.toFixed(3)})`;
    this.$('.old').style.setProperty('--strike', Math.max(0, Math.min(1, s)).toFixed(3)); this.$('.off').style.scale = Math.abs(o - 1) < 0.002 ? '' : o.toFixed(3);
  }
}
fx.define('sakuga-price-tag', SakugaPriceTag);
})();
