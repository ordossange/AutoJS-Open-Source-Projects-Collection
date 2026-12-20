// Sakuga Price: a money field that puts in thousand separators as you type (1.250.000 ₫ or $1,250.00) and keeps the caret where it was.
// Every key throws a little dust from the caret; each time the number grows past another thousand a glint goes off on the new separator.
// Separators, decimals and the symbol come from Intl for the locale and any ISO currency. The currency button cycles the list: the box squashes and the amount slides in with speed lines and サッ.
//
// <sakuga-price name="price" currency="SGD" currencies="SGD VND USD CNY" locale="en-SG" value="1250" label="Price"></sakuga-price>
// el.value is the plain amount ("1250000", "12.5"), el.valueAsNumber the number, el.currency the code. Fires input, change.
// With a name, the form gets name=<amount> and name_currency=<code>. required works.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, rnd, puff, kira, ticks, lines, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const STR = { label: 'Price', currency: 'Currency {code}, press to change', required: 'Please enter an amount.' };   // override with the strings attribute (JSON) or property
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-price: strings is not JSON'); return {}; } };
const cnt = (s, ch) => (ch ? s.split(ch).length - 1 : 0);
// how a currency is written in a locale, read once from Intl: group and decimal marks, decimal places, the symbol and which side it sits.
// Unknown codes give null (and are left out of the currency list).
const SPEC = new Map();
const KNOWN = Intl.supportedValuesOf ? new Set(Intl.supportedValuesOf('currency')) : null;   // Intl itself takes any three letters
function spec(code, loc = 'vi-VN') {
  const k = code + '|' + loc; if (SPEC.has(k)) return SPEC.get(k); let r = null;
  if (!KNOWN || KNOWN.has(code)) try {
    const nf = new Intl.NumberFormat(loc, { style: 'currency', currency: code }), parts = nf.formatToParts(1234567.891), get = (t) => parts.find((q) => q.type === t)?.value;
    r = { sep: get('group') ?? '', dot: get('decimal') ?? '.', places: nf.resolvedOptions().maximumFractionDigits, sym: get('currency') ?? code, after: parts.findIndex((q) => q.type === 'currency') > parts.findIndex((q) => q.type === 'integer') };
  } catch { /* not an ISO 4217 code */ }
  SPEC.set(k, r); return r;
}
// plain amount ("1250000.5") from whatever is in the box; the locale's decimal mark is the only one kept
function unfmt(s, c, loc) {
  const C = spec(c, loc) || spec('VND'); s = String(s ?? ''); let int = '', dec = '', seen = false;
  for (const ch of s) { if (ch >= '0' && ch <= '9') { if (seen) dec += ch; else int += ch; } else if (ch === C.dot && C.places && !seen) seen = true; }
  int = int.replace(/^0+(?=\d)/, ''); dec = dec.slice(0, C.places);
  return seen ? `${int || '0'}.${dec}` : int;
}
// what the box shows for a plain amount
function fmt(raw, c, loc) {
  const C = spec(c, loc) || spec('VND'), [int, dec] = String(raw ?? '').split('.');
  const g = (int || '').replace(/\B(?=(\d{3})+(?!\d))/g, C.sep); return dec !== undefined && C.places ? `${g || '0'}${C.dot}${dec}` : g;
}

class SakugaPrice extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static fmt = fmt;
  static unfmt = unfmt;
  static spec = spec;
  static observedAttributes = ['value', 'label-currency', 'strings', 'locale', 'lang', 'currency', 'currencies', 'label'];
  static css = `
    input:focus-visible { outline: none; }
    .pr { display: inline-flex; align-items: center; width: var(--sk-price-width, 260px); max-width: 100%; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); will-change: transform; }
    .pr:has(input:focus-visible) { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .sym { padding: 0 0 0 14px; font: italic 800 19px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; color: var(--sk-dim); }
    .sym.after { order: 2; padding: 0 4px 0 0; }
    input { flex: 1; min-width: 0; padding: 13px 8px 13px 12px; border: 0; background: none; font: 700 18px/1.2 -apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif; font-variant-numeric: tabular-nums; outline: none; will-change: transform; }
    input::placeholder { color: var(--sk-dim); font-weight: 600; }
    .cur { order: 3; align-self: stretch; padding: 0 12px; border: 0; border-left: 2.6px solid var(--sk-ink); border-radius: 0 calc(var(--sk-r) - 3px) calc(var(--sk-r) - 3px) 0; background: var(--sk-soft); font: italic 800 15px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; cursor: pointer; touch-action: manipulation; }
    .cur:disabled { cursor: not-allowed; } :host(:disabled) .pr { opacity: .5; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; if (this.inp) this.paint(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get locale() { return this.getAttribute('locale') || this.closest('[lang]')?.lang || 'vi-VN'; }
  get C() { return spec(this.currency, this.locale) || spec('VND', this.locale) || spec('VND'); }
  get currencies() { const L = (this.getAttribute('currencies') || 'VND USD').toUpperCase().split(/[\s,]+/).filter((c) => spec(c, this.locale)); return L.length ? L : ['VND']; }
  get currency() { const c = (this.cur || this.getAttribute('currency') || '').toUpperCase(); return spec(c, this.locale) ? c : this.currencies[0]; }
  set currency(c) { c = String(c || '').toUpperCase(); if (!spec(c, this.locale)) return; const raw = this.value; this.cur = c; if (this.inp) { this.paint(); this.value = this.C.places ? raw : String(Math.round(+raw || 0) || (raw === '' ? '' : 0)); } }
  get value() { return this.raw ?? unfmt(this.getAttribute('value') || '', this.currency, 'en-US'); }
  set value(v) { this.raw = unfmt(String(v ?? ''), this.currency, 'en-US'); if (this.inp) { this.inp.value = fmt(this.raw, this.currency, this.locale); this.sync(); } }   // a plain amount always uses "." for decimals
  get valueAsNumber() { return this.value === '' ? NaN : +this.value; }
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (!this.inp) return; if (n === 'value') this.value = v; else if (n === 'currency') this.currency = v; else { this.paint(); this.value = this.value; } }
  formDisabledCallback(d) { if (this.inp) this.inp.disabled = this.$('.cur').disabled = d; }
  formResetCallback() { this.cur = this.getAttribute('currency') || this.currencies[0]; this.paint(); this.value = this.getAttribute('value') || ''; }
  render() {
    const off = this.matches(':disabled') ? ' disabled' : '';
    return `<div class="pr" part="price"><span class="sym" aria-hidden="true"></span><input id="field" name="field" part="input" inputmode="decimal" autocomplete="off" aria-label="${esc(this.aname())}" placeholder="${esc(this.getAttribute('placeholder') || '0')}"${off}><button class="cur" type="button" part="currency"${off}></button></div>`;
  }
  aname() { return this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'); }
  paint() {
    const C = this.C, sym = this.$('.sym'), b = this.$('.cur'), many = this.currencies.length > 1;
    sym.textContent = C.sym; sym.classList.toggle('after', !!C.after); b.textContent = this.currency; b.hidden = !many;
    b.setAttribute('aria-label', (this.getAttribute('label-currency') || this.t('currency', { code: '{code}' })).replace('{code}', this.currency)); this.inp.setAttribute('aria-label', this.aname()); this.inp.inputMode = C.places ? 'decimal' : 'numeric';
  }
  sync() {
    const name = this.getAttribute('name'), fd = new FormData();
    if (name) { fd.append(name, this.value); fd.append(name + '_currency', this.currency); }
    this.internals.setFormValue(fd, this.value);
    this.internals.setValidity(this.hasAttribute('required') && this.value === '' ? { valueMissing: true } : {}, this.t('required'), this.inp);
  }
  setup() {
    const inp = this.inp = this.$('input'), box = this.box = this.$('.pr'), m = document.createElement('canvas').getContext('2d');
    this.s = new Spring(1, 600, 14); this.x = new Spring(0, 420, 20); this.paint(); this.value = this.getAttribute('value') || '';
    inp.addEventListener('input', () => {
      const C = this.C, L = this.locale, at0 = inp.selectionStart ?? inp.value.length, keep = [...inp.value.slice(0, at0)].filter((ch) => (ch >= '0' && ch <= '9') || ch === C.dot).length;
      const groups = cnt(fmt(this.raw, this.currency, L), C.sep);
      this.raw = unfmt(inp.value, this.currency, L); const shown = inp.value = fmt(this.raw, this.currency, L);
      let pos = 0; for (let k = 0; pos < shown.length && k < keep; pos++) if ((shown[pos] >= '0' && shown[pos] <= '9') || shown[pos] === C.dot) k++;   // the caret goes back after the same digit
      inp.setSelectionRange(pos, pos); this.sync();
      const cs = getComputedStyle(inp); m.font = `${cs.fontWeight} ${cs.fontSize} ${cs.fontFamily}`; const r = at(inp, 0, 0.5), x = r.x + 12 + Math.min(r.w - 20, m.measureText(shown.slice(0, pos)).width);
      this.s.x = 0.985; puff(x, r.y + 10, { size: rnd(4, 6), n: 2, vy: -22, vx: rnd(-10, 10), life: 0.4 });
      if (cnt(shown, C.sep) > groups) { const sx = r.x + 12 + m.measureText(shown.slice(0, shown.indexOf(C.sep) + 1)).width - 3; kira(sx, r.y - 14, { r: 11 }); ticks(sx, r.y - 10, { dir: -1.57, n: 3, r: 14, len: 8 }); }
      this.dispatchEvent(new Event('input', { bubbles: true, composed: true }));
    });
    inp.addEventListener('change', () => this.dispatchEvent(new Event('change', { bubbles: true })));
    inp.addEventListener('blur', () => { const C = this.C; if (C.places && this.raw.includes('.')) { this.value = (+this.raw).toFixed(C.places); } });
    this.$('.cur').addEventListener('click', () => {
      const L = this.currencies; this.currency = L[(L.indexOf(this.currency) + 1) % L.length]; const c = at(box);
      this.s.x = 0.8; this.x.x = -1; lines(c.x + c.w / 2, c.y, { n: 4, dir: 0, len: 40, spread: c.h * 0.3, life: 0.28 });
      sfx(word('sa', 'shu'), c.x + c.w / 2 - 30, c.y - 52, { size: 76, rot: -0.12, life: 0.7 });
      this.dispatchEvent(new Event('change', { bubbles: true }));
    });
  }
  frame(dt) {
    const y = this.s.step(dt), x = this.x.step(dt);
    this.box.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.3}, ${y})`;
    this.inp.style.transform = Math.abs(x) < 0.003 ? '' : `translateX(${x * 30}px)`;
  }
}
fx.define('sakuga-price', SakugaPrice);
})();
