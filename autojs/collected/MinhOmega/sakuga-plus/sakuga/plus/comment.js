// Sakuga Comment: one comment in a thread: avatar, name, kind badge, body (the element's text), time, and for deals a price set
// against the post's price with a "rẻ hơn X" badge. "Hữu ích" is a toggle: press it and it squashes, wedges fly off, ポチッ lands small
// and the count pops. Replies go in slot="replies".
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, sfx, ticks } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const KIND = { advice: ['chat', '💬'], owned: ['receipt', '🧾'], deal: ['deal', '🏷️'], alt: ['swap', '🔁'] };   // [icon, fallback]; labels are strings
// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { advice: 'Lời khuyên', owned: 'Đã dùng', deal: 'Chỗ mua rẻ', alt: 'Món thay thế', anon: 'Người giấu tên', cheaper: 'rẻ hơn', helpful: 'Hữu ích', own: 'Bình luận của bạn', now: 'vừa xong', bot: 'BOT', botTitle: 'Tài khoản bot (tự động)' };
const money = (n, cur, lang) => (cur === 'VND' ? `${Math.round(n).toLocaleString(lang)}₫` : new Intl.NumberFormat(lang, { style: 'currency', currency: cur }).format(n));
// relative time in the page language (Intl.RelativeTimeFormat): '3 phút trước' / '3 minutes ago'; older than 30 days → a date
function ago(v, i) {
  const t = /^\d+$/.test(v) ? +v * (+v < 1e12 ? 1000 : 1) : Date.parse(v); if (!t) return v; const s = (Date.now() - t) / 1000, rt = new Intl.RelativeTimeFormat(i.lang, { numeric: 'auto' });
  return s < 60 ? i.t('now') : s < 3600 ? rt.format(-Math.floor(s / 60), 'minute') : s < 86400 ? rt.format(-Math.floor(s / 3600), 'hour') : s < 2592e3 ? rt.format(-Math.floor(s / 86400), 'day') : new Date(t).toLocaleDateString(i.lang);
}

class SakugaComment extends fx.Base {
  static observedAttributes = ['helpful', 'mine-helpful', 'own', 'pending', 'disabled', 'time', 'price', 'url'];
  static css = `
    :host { display: block; min-width: 0; }
    .c { display: grid; grid-template-columns: var(--cm-av, 34px) 1fr; gap: 0 var(--cm-gap, 10px); }
    .av { width: var(--cm-av, 34px); height: var(--cm-av, 34px); border: 2px solid var(--sk-ink); border-radius: 50%; background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); object-fit: cover; display: grid; place-items: center; font: italic 800 15px/1 "Avenir Next", "Nunito", system-ui, sans-serif; overflow: hidden; }
    .main { min-width: 0; }
    header { display: flex; flex-wrap: wrap; align-items: baseline; gap: 2px 8px; font-size: 13px; }
    .name { font-weight: 800; font-size: 14px; color: inherit; text-decoration: none; } a.name:hover { text-decoration: underline; } a.avl { border-radius: 50%; align-self: start; }
    .bot { display: inline-flex; align-items: center; align-self: center; padding: 1px 5px; border: var(--sk-bw, 1px) solid var(--sk-ink); border-radius: 6px; background: var(--sk-acc); color: #15132f; font: 800 10px/1.4 ui-monospace, monospace; letter-spacing: .06em; }
    .badge { display: inline-flex; align-items: center; gap: 4px; padding: 1px 7px; border: 1.5px solid var(--sk-line, #dcdaf0); border-radius: 999px; background: var(--sk-chip, #f4f3fc); font-weight: 600; font-size: 12px; white-space: nowrap; }
    .k-deal .badge, .k-alt .badge { border-color: var(--sk-ink); }
    time { color: var(--sk-dim); }
    .body { margin: 3px 0 0; white-space: pre-wrap; overflow-wrap: anywhere; }
    .deal { display: flex; flex-wrap: wrap; align-items: center; gap: 4px 8px; margin-top: 6px; font-size: 14px; }
    .deal[hidden] { display: none; }
    .deal a, .deal .p { font-weight: 800; color: var(--sk-ink); font-variant-numeric: tabular-nums; }
    .save { padding: 2px 8px; border: 2px solid var(--sk-ink); border-radius: 8px; background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); font-weight: 800; font-size: 12px; transform: rotate(-3deg); box-shadow: 2px 2px 0 var(--sk-ink); }
    .save[hidden] { display: none; }
    footer { display: flex; flex-wrap: wrap; align-items: center; gap: 4px 8px; margin-top: 6px; }
    .help { display: inline-flex; align-items: center; gap: 5px; height: 30px; padding: 0 10px; border: 1.5px solid var(--sk-line, #dcdaf0); border-radius: 999px; background: var(--sk-card); font: 600 13px/1 system-ui, sans-serif; white-space: nowrap; cursor: pointer; touch-action: manipulation; will-change: transform; }
    .help[aria-pressed=true] { border-color: var(--sk-ink); background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    .help:disabled { cursor: default; opacity: .6; }
    :host([pending]) .help { cursor: progress; }
    .help b { display: inline-block; font-variant-numeric: tabular-nums; }
    .replies { margin-top: 8px; padding-left: var(--cm-indent, 12px); border-left: 2px solid var(--sk-line, #dcdaf0); display: grid; gap: 10px; }
    .noreplies .replies { display: none; }`;
  get helpful() { return this.n ?? (+this.getAttribute('helpful') || 0); }
  get mineHelpful() { return this.on ?? this.hasAttribute('mine-helpful'); }
  get i() { return this._i ||= I18N(this, STR); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, v) {
    if (!this.ready || this.quiet) return;
    if (name === 'helpful') this.set({ helpful: v }); else if (name === 'mine-helpful') this.set({ mine: v !== null }); else if (name === 'time') this.$('time').textContent = ago(v || '', this.i); else if (name === 'price' || name === 'url') { const d = this.$('.deal'), h = this.deal(); d.innerHTML = h; d.hidden = !h; } else this.sync();
  }
  render() {
    const a = (k) => this.getAttribute(k), kind = a('kind') || 'advice', name = a('name') || this.i.t('anon');
    const href = /^(https?:\/\/|\/(?!\/))/i.test(a('href') || '') ? a('href') : '';   // http(s) or a same-origin path, nothing else
    let av = a('avatar') ? `<img class="av" src="${esc(a('avatar'))}" alt="" width="34" height="34" loading="lazy" decoding="async">` : `<span class="av" aria-hidden="true">${esc([...name][0]?.toUpperCase() || '?')}</span>`;
    if (href) av = `<a class="avl" href="${esc(href)}" tabindex="-1" aria-hidden="true">${av}</a>`;   // one tab stop: the name
    const deal = this.deal();
    const t = a('time') || '';
    return `<article class="c k-${esc(kind)}" part="comment">${av}<div class="main"><header>${href ? `<a class="name" part="name" href="${esc(href)}">${esc(name)}</a>` : `<span class="name" part="name">${esc(name)}</span>`}${this.hasAttribute('bot') ? `<span class="bot" part="bot" title="${esc(this.i.t('botTitle'))}">${esc(this.i.t('bot'))}</span>` : ''}<span class="badge" part="badge">${KIND[kind] ? icon(KIND[kind][0], KIND[kind][1], { size: 14 }) : ''}${esc(a('kind-label') || (KIND[kind] && this.i.t(kind)) || kind)}</span>${t ? `<time datetime="${esc(/^\d+$/.test(t) ? new Date(+t * (+t < 1e12 ? 1000 : 1)).toISOString() : t)}">${esc(ago(t, this.i))}</time>` : ''}<slot name="meta"></slot></header>`
      + `<div class="body" part="body"><slot></slot></div><div class="deal"${deal ? '' : ' hidden'}>${deal}</div>`
      + `<footer><button class="help" type="button" part="helpful" aria-pressed="false">${icon('yes', '👍', { size: 16 })}<span>${esc(a('helpful-label') || this.i.t('helpful'))}</span> <b>0</b></button><slot name="actions"></slot></footer>`
      + `<div class="replies"><slot name="replies"></slot></div></div></article>`;
  }
  // price + link row (re-rendered when `price` / `url` change, e.g. the author edited the comment)
  deal() {
    const a = (k) => this.getAttribute(k), cur = a('currency') || 'VND';
    const price = a('price') != null && a('price') !== '' ? +a('price') : null, ref = +a('ref') || 0, url = /^https?:\/\//i.test(a('url') || '') ? a('url') : '';
    const p = price == null ? '' : money(price, cur, this.i.lang), cheaper = price != null && ref > price;
    return price == null && !url ? '' : (url ? `<a href="${esc(url)}" target="_blank" rel="noopener nofollow ugc">${p || esc(this.hostOf(url))}</a>` : `<span class="p">${p}</span>`)
      + (cheaper ? `<span class="save" part="save">${esc(a('cheaper-label') || this.i.t('cheaper'))} ${money(ref - price, cur, this.i.lang)} (−${Math.round((1 - price / ref) * 100)}%)</span>` : '');
  }
  hostOf(u) { try { return new URL(u).hostname.replace(/^www\./, ''); } catch { return u; } }
  setup() {
    this.b = this.$('.help'); this.cnt = this.$('.help b'); this.on = this.hasAttribute('mine-helpful'); this.n = Math.max(0, +this.getAttribute('helpful') || 0);
    this.s = new Spring(1, 560, 13); this.cs = new Spring(1, 520, 11); this.b.addEventListener('click', () => this.toggle());
    const rs = this.$('slot[name=replies]'), hide = () => this.$('.c').classList.toggle('noreplies', !rs.assignedElements().length); rs.addEventListener('slotchange', hide); hide();
    this.sync();
  }
  sync() {
    const own = this.hasAttribute('own'); this.b.setAttribute('aria-pressed', String(this.on)); this.b.disabled = own || this.hasAttribute('disabled');
    this.b.title = own ? this.getAttribute('own-label') || this.i.t('own') : ''; this.b.setAttribute('aria-busy', String(this.pending)); this.cnt.textContent = this.n.toLocaleString(this.i.lang);
  }
  toggle() {
    if (this.pending || this.b.disabled) return;
    this.snap = { mine: this.on, helpful: this.n }; this.on = !this.on; this.n = Math.max(0, this.n + (this.on ? 1 : -1)); this.sync(); this.cs.x = 0.4;
    const c = at(this.b);
    if (this.on) { this.s.x = 0.72; ticks(c.x - c.w / 2 + 14, c.y - 4, { dir: -Math.PI / 2, n: 3, r: 10, len: 11, fan: 0.55 }); sfx(W('pochi', 'kachi'), c.x + c.w / 2 + 10, c.y - 30, { size: 66, rot: -0.12, life: 0.7 }); }
    else { this.s.x = 0.85; puff(c.x - c.w / 2 + 14, c.y, { size: 5, n: 3, life: 0.35 }); }
    this.emit('helpful', { helpful: this.on, count: this.n });
  }
  set({ helpful, mine } = {}) {
    if (helpful != null) { const n = Math.max(0, +helpful || 0); if (n !== this.n) this.cs.x = 0.6; this.n = n; } if (mine != null) this.on = !!mine;
    this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); this.s.x = 0.85; }
  frame(dt) {
    const y = this.s.step(dt), z = this.cs.step(dt);
    this.b.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${(1 + (1 - y) * 0.4).toFixed(3)}, ${y.toFixed(3)})`;
    this.cnt.style.transform = Math.abs(z - 1) < 0.002 ? '' : `scale(${z.toFixed(3)}) translateY(${((1 - z) * 6).toFixed(1)}px)`;
  }
}
fx.define('sakuga-comment', SakugaComment);
})();
