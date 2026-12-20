// Sakuga Reactions: an emoji reaction bar with counts. The ☺+ button (click, hover or long-press) opens a picker that pops up on a spring.
// Picking one: its chip pops in or swells, hearts (😍 😭) or sparkles float off it and チュッ lands. Picking yours again takes it back
// in a small puff. One reaction per person, like the big feeds.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, puff, sfx, ticks, kira, hollow } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const list = (s, d) => (s ?? d).split(',').map((x) => x.trim()).filter(Boolean);

// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { group: 'Cảm xúc', add: 'Thả cảm xúc', labels: 'Mê,Phân vân,Đắt quá,Khóc,Cháy', iconLabels: 'Thích,Cháy,Đắt quá,Buồn,Đỉnh' };

class SakugaReactions extends fx.Base {
  static observedAttributes = ['counts', 'value', 'disabled', 'pending'];
  static css = `
    .bar { display: flex; flex-wrap: wrap; align-items: center; gap: 6px; position: relative; }
    button { display: inline-flex; align-items: center; gap: 5px; height: 34px; padding: 0 11px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); font: 700 14px/1 system-ui, sans-serif; font-variant-numeric: tabular-nums; cursor: pointer; touch-action: manipulation; user-select: none; -webkit-user-select: none; will-change: transform; }
    button:disabled { opacity: .5; cursor: not-allowed; }
    :host([pending]) button { cursor: progress; }
    .chip[aria-pressed=true] { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); box-shadow: 3px 3px 0 var(--sk-soft); }
    .chip[hidden] { display: none; }
    .e { font-size: 17px; line-height: 1; }
    .add { width: 40px; padding: 0; justify-content: center; border-style: dashed; }
    .e { display: inline-grid; } .pick button { display: inline-grid; place-items: center; }
    .add .fb { width: 22px; height: 22px; fill: none; stroke: var(--sk-ink); stroke-width: 2; stroke-linecap: round; }
    .pick { position: absolute; left: 0; bottom: calc(100% + 10px); z-index: 2; display: flex; gap: 2px; padding: 5px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); box-shadow: var(--sk-sh); transform-origin: 20px 100%; }
    .pick[hidden] { display: none; }
    .pick button { width: 42px; height: 42px; padding: 0; justify-content: center; border: 0; background: none; font-size: 26px; }
    .pick button[aria-checked=true] { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    .pick button:hover { background: var(--sk-soft); }`;

  get value() { return this.v ?? (this.getAttribute('value') || ''); }
  get counts() { return Object.fromEntries(this.em.map((e, i) => [e, this.n[i]])); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, val) {
    if (!this.ready || this.quiet) return;
    if (name === 'counts') this.set({ counts: list(val, '') }); else if (name === 'value') this.set({ value: val || '' }); else this.sync();
  }
  get i() { return this._i ||= I18N(this, STR); }
  render() {
    this.ic = this.getAttribute('mode') === 'icon' && !!window.SakugaIcons;   // icon mode: the keys are icon names (heart, fire, money, sad, sparkle)
    this.em = list(this.getAttribute('emojis'), this.ic ? 'heart,fire,money,sad,sparkle' : '😍,🤔,💸,😭,🔥'); this.names = list(this.getAttribute('labels'), this.i.t(this.ic ? 'iconLabels' : 'labels'));
    const gl = (e, s) => (this.ic ? icon(e, esc(e), { size: s }) : esc(e));
    const nm = (i) => esc(this.names[i] || this.em[i]);
    return `<div class="bar" role="group" part="bar" aria-label="${esc(this.getAttribute('label') || this.i.t('group'))}">`
      + `<button class="add" type="button" part="add" aria-haspopup="true" aria-expanded="false" aria-label="${esc(this.getAttribute('add-label') || this.i.t('add'))}">${icon('happy', '<svg class="fb" viewBox="0 0 24 24" aria-hidden="true"><circle cx="10" cy="13" r="7"/><path d="M7.5 15.2q2.5 2.2 5 0M7.6 11h.1M12.3 11h.1M19 3v6M16 6h6"/></svg>', { size: 22 })}</button>`
      + this.em.map((e, i) => `<button class="chip" type="button" part="chip" aria-pressed="false" hidden><span class="e" aria-hidden="true">${gl(e, 18)}</span><span class="c">0</span><span class="sr"> ${nm(i)}</span></button>`).join('')
      + `<div class="pick" role="menu" part="picker" hidden>${this.em.map((e, i) => `<button type="button" role="menuitemradio" aria-checked="false" aria-label="${nm(i)}" title="${nm(i)}">${gl(e, 26)}</button>`).join('')}</div></div>`;
  }
  setup() {
    this.add = this.$('.add'); this.pk = this.$('.pick'); this.chips = this.$$('.chip'); this.opts = this.$$('.pick button');
    const c = list(this.getAttribute('counts'), ''); this.n = this.em.map((_, i) => Math.max(0, +c[i] || 0)); this.v = this.getAttribute('value') || '';
    this.sp = this.chips.map(() => new Spring(1, 520, 11)); this.ps = new Spring(0, 520, 17);
    this.chips.forEach((b, i) => b.addEventListener('click', () => this.pick(this.em[i])));
    this.opts.forEach((b, i) => { b.addEventListener('click', () => { this.pick(this.em[i]); this.close(true); });
      b.addEventListener('keydown', (e) => { const d = { ArrowRight: 1, ArrowLeft: -1, Home: -99, End: 99 }[e.key]; if (!d) return; e.preventDefault(); this.opts[Math.max(0, Math.min(this.em.length - 1, i + d))].focus(); }); });
    this.add.addEventListener('click', () => (this.pk.hidden ? this.open(true) : performance.now() - this.at0 > 600 && this.close(true)));
    // hover opens it (mouse only); a long press opens it on touch
    let hov, lp; const bar = this.$('.bar');
    this.add.addEventListener('pointerenter', (e) => { if (e.pointerType === 'mouse') { clearTimeout(hov); hov = setTimeout(() => this.open(), 280); } });
    bar.addEventListener('pointerleave', (e) => { clearTimeout(hov); if (e.pointerType === 'mouse' && !this.pk.hidden) hov = setTimeout(() => this.close(), 420); });
    bar.addEventListener('pointerenter', () => clearTimeout(hov));
    this.chips.forEach((b) => { b.addEventListener('pointerdown', (e) => { if (e.pointerType !== 'mouse') lp = setTimeout(() => { this.open(); this.skip = true; }, 450); }); b.addEventListener('pointerup', () => clearTimeout(lp)); b.addEventListener('pointercancel', () => clearTimeout(lp));
      b.addEventListener('click', (e) => { if (this.skip) { this.skip = false; e.stopImmediatePropagation(); } }, true); });
    this.root.addEventListener('keydown', (e) => { if (e.key === 'Escape' && !this.pk.hidden) { e.stopPropagation(); this.close(true); } });
    this.out = (e) => { if (!e.composedPath().includes(this)) this.close(); };
    this.sync();
  }
  open(focus) {
    if (!this.pk.hidden || this.hasAttribute('disabled')) return; this.pk.hidden = false; this.add.setAttribute('aria-expanded', 'true'); this.ps.x = 0.2; this.ps.to = 1; this.at0 = performance.now();
    document.addEventListener('pointerdown', this.out); if (focus) (this.opts[this.em.indexOf(this.v)] || this.opts[0]).focus();
  }
  close(refocus) { if (this.pk.hidden) return; this.pk.hidden = true; this.add.setAttribute('aria-expanded', 'false'); document.removeEventListener('pointerdown', this.out); if (refocus) this.add.focus(); }
  sync() {
    const off = this.hasAttribute('disabled');
    this.chips.forEach((b, i) => { const mine = this.em[i] === this.v; b.hidden = !this.n[i] && !mine; b.setAttribute('aria-pressed', String(mine)); b.disabled = off; b.querySelector('.c').textContent = this.n[i].toLocaleString(this.i.lang); b.setAttribute('aria-busy', String(this.pending)); });
    this.opts.forEach((b, i) => b.setAttribute('aria-checked', String(this.em[i] === this.v))); this.add.disabled = off;
  }
  pick(e) {
    if (this.pending || this.hasAttribute('disabled')) return;
    const prev = this.v, i = this.em.indexOf(e), next = prev === e ? '' : e; this.snap = { value: prev, counts: [...this.n] };
    if (prev) this.n[this.em.indexOf(prev)] = Math.max(0, this.n[this.em.indexOf(prev)] - 1);
    if (next) this.n[i]++;
    this.v = next; this.sync(); this.emit('react', { value: next, prev });
    const b = this.chips[i]; later(0, () => {   // after layout, so a chip that just appeared has a place
      const c = at(b);
      if (!next) { this.sp[i].x = 0.75; puff(c.x, c.y, { size: 7, n: 3, life: 0.4 }); return; }
      this.sp[i].x = 0.3; ticks(c.x, c.y, { dir: -Math.PI / 2, n: 5, r: 18, len: 12, fan: 0.6, life: 0.45 });
      if (/😍|😭|❤|💕|🥰|^heart$|^sad$/u.test(e)) fx.hearts ? fx.hearts(c.x, c.y - 10, { n: 5, size: 8, spread: 26 }) : kira(c.x + 14, c.y - 18, { r: 9 });
      else fx.sparkles ? fx.sparkles(c.x, c.y - 12, { n: 4, r: 26, size: 8 }) : kira(c.x + 14, c.y - 18, { r: 9 });
      sfx(W('chu', 'pon'), c.x + 18, c.y - 50, { size: 84, rot: -0.1, life: 0.8, ...hollow() });
    });
  }
  // quiet update: {counts: [..] in emoji order, or {emoji: n}, value}. Clears pending.
  set({ counts, value } = {}) {
    if (counts) this.n = Array.isArray(counts) ? this.em.map((_, i) => Math.max(0, +counts[i] || 0)) : this.em.map((e) => Math.max(0, +counts[e] || 0));
    if (value != null) this.v = value; this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); const c = at(this.$('.bar')); fx.sweat ? fx.sweat(c.x + c.w / 2, c.y - 10) : puff(c.x, c.y, { size: 6, n: 3 }); }
  frame(dt) {
    this.chips.forEach((b, i) => { const y = this.sp[i].step(dt); b.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${y}) rotate(${(1 - y) * -18}deg)`; });
    if (!this.pk.hidden) { const y = this.ps.step(dt); this.pk.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${y})`; }
  }
}
fx.define('sakuga-reactions', SakugaReactions);
})();
