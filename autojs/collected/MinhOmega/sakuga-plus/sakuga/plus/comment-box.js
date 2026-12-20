// Sakuga Comment Box: the composer under a post. Pick a kind (💬 Lời khuyên, 🧾 Đã dùng, 🏷️ Chỗ mua rẻ, 🔁 Món thay thế), write; the box grows
// as you type and kicks up a little dust per key. Deal and alternative kinds slide open a link and a price field.
// Send (button or Ctrl/⌘+Enter): the button squashes, a burst goes off behind it and バン lands. It fires submit; the app posts it,
// then calls reset() (success) or sets pending back to false (failure: the text stays).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, rnd, squashy, burst, puff, sfx, ticks, wob } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const KINDS = 'advice,owned,deal,alt';   // a kind without ':label' takes its label from strings
const KICON = { advice: ['chat', '💬'], owned: ['receipt', '🧾'], deal: ['deal', '🏷️'], alt: ['swap', '🔁'] };   // [icon, fallback]
// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { advice: 'Lời khuyên', owned: 'Đã dùng', deal: 'Chỗ mua rẻ', alt: 'Món thay thế',
  hint_advice: 'Khuyên thật lòng: nên mua không?', hint_owned: 'Bạn đã dùng món này? Kể nghe…', hint_deal: 'Chỗ nào bán rẻ hơn? Kèm link nhé', hint_alt: 'Món nào đáng tiền hơn? Vì sao?',
  kinds: 'Loại bình luận', label: 'Bình luận', url: 'Link (https://…)', urlLabel: 'Link', price: 'Giá', currency: '₫', submit: 'Gửi', pending: 'Đang gửi…', sent: 'Đã gửi bình luận', urlError: 'Link phải bắt đầu bằng http(s)://' };

class SakugaCommentBox extends fx.Base {
  static observedAttributes = ['pending', 'disabled'];
  static css = `
    :host { display: block; min-width: 0; }
    form { display: grid; gap: 8px; padding: 10px; border: 2.4px solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); }
    .kinds { display: flex; flex-wrap: wrap; gap: 5px; }
    .kinds button { flex: none; height: 30px; padding: 0 10px; border: 1.5px solid var(--sk-line, #dcdaf0); border-radius: 999px; background: var(--sk-chip, #f4f3fc); font: 600 13px/1 system-ui, sans-serif; white-space: nowrap; cursor: pointer; will-change: transform; }
    .kinds button { display: inline-flex; align-items: center; gap: 5px; }
    .kinds [aria-checked=true] { border-color: var(--sk-ink); background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    textarea, input { width: 100%; min-width: 0; border: 1.5px solid var(--sk-line, #dcdaf0); border-radius: 10px; background: var(--sk-card); font: 15px/1.45 system-ui, sans-serif; padding: 8px 10px; }
    textarea { resize: none; overflow: hidden; min-height: 44px; field-sizing: content; }
    textarea:focus, input:focus { outline: none; border-color: var(--sk-ink); }
    .extra { display: grid; grid-template-columns: 1fr 9.5em; gap: 6px; }
    .extra[hidden] { display: none; }
    .price { position: relative; } .price input { padding-right: 22px; font-variant-numeric: tabular-nums; } .price span { position: absolute; right: 9px; top: 50%; translate: 0 -50%; color: var(--sk-dim); font-weight: 700; }
    .foot { display: flex; align-items: center; justify-content: space-between; gap: 8px; }
    .cnt { color: var(--sk-dim); font-size: 12px; font-variant-numeric: tabular-nums; }
    .send { height: 38px; padding: 0 20px; border: 2.4px solid var(--sk-ink); border-radius: 12px; background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); box-shadow: 4px 4px 0 var(--sk-soft); font: italic 800 16px/1 ${DISP}; cursor: pointer; touch-action: manipulation; will-change: transform; }
    .send:disabled { opacity: .5; cursor: not-allowed; }
    :host([pending]) .send { opacity: .7; cursor: progress; }
    @media (max-width: 420px) { .extra { grid-template-columns: 1fr 7.5em; } }`;
  get i() { return this._i ||= I18N(this, STR); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  get kind() { return this.k; }
  set kind(k) { this.pickKind(this.kinds.findIndex((x) => x.id === k), true); }
  get value() { return { kind: this.k, body: this.ta.value.trim(), url: this.url.value.trim() || null, price: this.priceNum() }; }
  attributeChangedCallback() { if (this.ready) this.sync(); }
  render() {
    this.kinds = (this.getAttribute('kinds') || KINDS).split(',').map((s) => { const [id, ...l] = s.split(':'); return { id: id.trim(), label: l.join(':').trim() || this.i.t(id.trim()) || id.trim() }; });
    this.extras = (this.getAttribute('extra-kinds') || 'deal,alt').split(',').map((s) => s.trim());
    const max = +this.getAttribute('maxlength') || 2000;
    return `<form part="form" novalidate><div class="kinds" role="radiogroup" aria-label="${esc(this.getAttribute('kind-label') || this.i.t('kinds'))}">${this.kinds.map((k) => `<button type="button" role="radio" aria-checked="false" tabindex="-1">${KICON[k.id] ? icon(KICON[k.id][0], KICON[k.id][1], { size: 16 }) : ''}${esc(k.label)}</button>`).join('')}</div>`
      + `<textarea part="textarea" name="body" rows="2" maxlength="${max}" aria-label="${esc(this.getAttribute('label') || this.i.t('label'))}"></textarea>`
      + `<div class="extra" hidden><input class="url" name="url" type="url" inputmode="url" autocomplete="off" placeholder="${esc(this.getAttribute('url-placeholder') || this.i.t('url'))}" aria-label="${esc(this.i.t('urlLabel'))}"><label class="price"><input class="pr" name="price" inputmode="numeric" autocomplete="off" placeholder="${esc(this.getAttribute('price-placeholder') || this.i.t('price'))}" aria-label="${esc(this.i.t('price'))}"><span aria-hidden="true">${esc(this.getAttribute('currency-symbol') || this.i.t('currency'))}</span></label></div>`
      + `<div class="foot"><span class="cnt" aria-hidden="true">0/${max}</span><button class="send" type="submit" part="send"></button></div><span class="sr" aria-live="polite"></span></form>`;
  }
  setup() {
    this.ta = this.$('textarea'); this.url = this.$('.url'); this.pr = this.$('.pr'); this.send = this.$('.send'); this.ex = this.$('.extra'); this.kb = this.$$('.kinds button'); this.max = +this.ta.maxLength;
    this.sq = squashy(this.send, { low: 0.78, wide: 0.3 }); this.ks = this.kb.map(() => new Spring(1, 560, 13)); this.exS = new Spring(1, 420, 16); this.dust = 0;
    this.kb.forEach((b, i) => { b.addEventListener('click', () => this.pickKind(i));
      b.addEventListener('keydown', (e) => { const d = { ArrowRight: 1, ArrowDown: 1, ArrowLeft: -1, ArrowUp: -1 }[e.key]; if (!d) return; e.preventDefault(); const j = (i + d + this.kb.length) % this.kb.length; this.pickKind(j); this.kb[j].focus(); }); });
    this.ta.addEventListener('input', (e) => { this.grow(); this.sync(); if (e.inputType?.startsWith('insert')) this.puffAt(); });
    this.ta.addEventListener('keydown', (e) => { if (e.key === 'Enter' && (e.ctrlKey || e.metaKey)) { e.preventDefault(); this.$('form').requestSubmit(); } });
    this.pr.addEventListener('input', () => { const n = this.priceNum(); this.pr.value = n == null ? '' : n.toLocaleString(this.i.lang); });
    this.$('form').addEventListener('submit', (e) => { e.preventDefault(); this.submit(); });
    const want = this.kinds.findIndex((k) => k.id === this.getAttribute('kind')); this.pickKind(want < 0 ? 0 : want, true); this.sync();
  }
  priceNum() { const d = this.pr.value.replace(/\D/g, ''); return d ? Math.min(+d, 1e12) : null; }
  pickKind(i, quiet) {
    if (i < 0) return; this.k = this.kinds[i].id; const extra = this.extras.includes(this.k), was = !this.ex.hidden;
    this.kb.forEach((b, j) => { b.setAttribute('aria-checked', String(i === j)); b.tabIndex = i === j ? 0 : -1; });
    this.ta.placeholder = this.getAttribute('placeholder') || this.i.t('hint_' + this.k); this.ex.hidden = !extra;
    if (!quiet) { this.ks[i].x = 0.7; if (extra && !was) { this.exS.x = 0.6; const c = at(this.kb[i]); puff(c.x, c.y + 18, { size: 6, n: 3, life: 0.45 }); } }
  }
  grow() { if (CSS.supports?.('field-sizing', 'content')) return; this.ta.style.height = 'auto'; this.ta.style.height = this.ta.scrollHeight + 3 + 'px'; }
  // a pinch of dust off the bottom edge of the box, not more than one every 60 ms
  puffAt() { const t = performance.now(); if (t - this.dust < 60) return; this.dust = t; const c = at(this.ta, rnd(0.15, 0.85), 1); puff(c.x, c.y - 2, { size: rnd(3, 5), n: 2, vy: -10, life: 0.35 }); }
  sync() {
    const len = this.ta.value.length; this.$('.cnt').textContent = `${len}/${this.max}`;
    this.send.disabled = this.hasAttribute('disabled') || !this.ta.value.trim(); this.send.setAttribute('aria-busy', String(this.pending));
    this.send.textContent = this.pending ? this.getAttribute('pending-label') || this.i.t('pending') : this.getAttribute('submit-label') || this.i.t('submit');
    for (const el of [this.ta, this.url, this.pr]) el.readOnly = this.pending;
  }
  submit() {
    if (this.pending || this.send.disabled) return; const v = this.value;
    if (v.url && !/^https?:\/\//i.test(v.url)) { this.say(this.getAttribute('url-error') || this.i.t('urlError')); const c = at(this.url); wob(c.x - c.w / 2 - 4, c.y, { dir: -1, r: 10 }); this.url.focus(); return; }
    const c = at(this.send); this.sq.s.x = 0.6; this.sq.pop.x = 1.14;
    burst(c.x, c.y, { r: 50, spikes: 13, life: 0.38 }); ticks(c.x + c.w / 2, c.y - c.h / 2, { dir: -0.8, n: 3, r: 6, len: 15 });
    sfx(W('ban', 'pon'), c.x - 20, c.y - 54, { size: 96, rot: -0.1, life: 0.85 });
    this.pending = true; this.emit('submit', v);
  }
  say(t) { this.$('.sr').textContent = t; }
  // after a successful post: empty the box (the kind stays), drop pending
  reset() { this.ta.value = ''; this.url.value = ''; this.pr.value = ''; this.ta.style.height = ''; this.pending = false; this.sync(); this.say(this.getAttribute('sent-label') || this.i.t('sent')); }
  focus() { this.ta.focus(); }
  frame(dt) {
    this.sq.step(dt); this.kb.forEach((b, i) => { const y = this.ks[i].step(dt); b.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${(1 + (1 - y) * 0.4).toFixed(3)}, ${y.toFixed(3)})`; });
    if (!this.ex.hidden) { const y = this.exS.step(dt); this.ex.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scaleY(${y.toFixed(3)})`; this.ex.style.transformOrigin = 'top'; }
  }
}
fx.define('sakuga-comment-box', SakugaCommentBox);
})();
