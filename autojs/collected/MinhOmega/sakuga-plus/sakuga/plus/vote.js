// Sakuga Vote: the Buy-or-Bye hero control, two big buttons (Thông qua / Từ chối) with an optional split meter.
// Thông qua: the button squashes, inverts for one frame, a burst goes off behind it, focus lines rush in and バン lands; it springs tall.
// Từ chối: a slash cuts across the button, a paper cut line thins away, crystals fall, バキッ lands and the button shakes.
// Clicking your current choice again takes the vote back: a puff and シュッ. el.set({yes, no, value}) moves meter and counts quietly.
// `compact`: smaller buttons and a lighter beat for lists (burst + word only, no focus lines, no shake).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, rnd, squashy, burst, shards, puff, sfx, ticks, lines, slash, wob } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { yes: 'Thông qua', no: 'Từ chối', group: 'Bình chọn', closed: 'Đã hết giờ bình chọn', tot: '{n} phiếu', none: 'Chưa có phiếu', bar: '{p}% thông qua, {q}% từ chối', picked: 'Đã chọn {label}', unvoted: 'Đã rút phiếu', failed: 'Không gửi được phiếu, thử lại nhé' };
const ICON = { 1: '<path d="M3.5 10.5l4.5 4.5 8.5-10"/>', '-1': '<path d="M4.5 4.5l11 11M15.5 4.5l-11 11"/>' };

class SakugaVote extends fx.Base {
  static observedAttributes = ['yes', 'no', 'value', 'disabled', 'closed', 'pending', 'yes-label', 'no-label'];
  static css = `
    :host { display: block; min-width: 0; }
    .row { display: flex; gap: 12px; }
    .b { flex: 1 1 0; min-width: 0; position: relative; display: flex; align-items: center; justify-content: center; gap: 8px; min-height: 54px; padding: 10px 12px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); color: var(--sk-ink); box-shadow: var(--sk-sh); font: italic 800 clamp(16px, 4.6vw, 19px)/1.1 ${DISP}; letter-spacing: -.01em; cursor: pointer; touch-action: manipulation; user-select: none; -webkit-user-select: none; will-change: transform; }
    /* Từ chối reads as the other side before anyone votes: a pink screentone (manga halftone) and a pink drop shadow, the meter's right colour */
    .no { background: radial-gradient(circle, color-mix(in srgb, var(--sk-acc) 50%, transparent) 1.25px, transparent 1.65px) 0 0 / 7px 7px, var(--sk-card); box-shadow: 6px 7px 0 color-mix(in srgb, var(--sk-acc) 55%, var(--sk-card)); }
    .yes[aria-pressed=true] { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    .no[aria-pressed=true] { background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); }
    .b.inv { background: var(--sk-ink); color: var(--sk-card); box-shadow: none; }
    .b:disabled { cursor: not-allowed; }
    :host([disabled]) .b, :host([closed]) .b[aria-pressed=false] { opacity: .5; }
    :host([pending]) .b { cursor: progress; }
    .b .fb { flex: none; width: 18px; height: 18px; fill: none; stroke: currentColor; stroke-width: 3.6; stroke-linecap: round; stroke-linejoin: round; }
    .lb { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
    .cap .n { display: inline-block; color: var(--sk-ink); }
    .b::after { content: ""; position: absolute; left: -10%; right: -10%; top: 50%; height: 7px; margin-top: -3.5px; background: var(--sk-card); border-block: 2.4px solid var(--sk-ink); transform: rotate(-13deg) scaleX(var(--cut, 0)); pointer-events: none; }
    .meter { display: none; margin-top: 12px; }
    :host([meter]) .meter { display: block; }
    :host([compact]) .row { gap: 10px; }
    :host([compact]) .b { min-height: 42px; padding: 7px 10px; font-size: 16px; box-shadow: 4px 5px 0 var(--sk-soft); }
    :host([compact]) .no { box-shadow: 4px 5px 0 color-mix(in srgb, var(--sk-acc) 55%, var(--sk-card)); }
    :host([compact]) .meter { margin-top: 10px; }
    :host([compact]) .bar { height: 12px; }
    .bar { position: relative; height: 14px; border: 2.4px solid var(--sk-ink); border-radius: 999px; background: var(--sk-acc); overflow: hidden; }
    .bar.zero { background: var(--sk-track); }
    .bar i { position: absolute; inset: 0 auto 0 0; width: 100%; background: var(--sk-pri); border-right: 2.4px solid var(--sk-ink); transform-origin: left; }
    .bar.zero i { display: none; }
    .cap { display: flex; justify-content: space-between; gap: 8px; margin-top: 5px; font: 700 13px/1.3 system-ui, sans-serif; color: var(--sk-dim); font-variant-numeric: tabular-nums; }
    .cap b { color: var(--sk-ink); }
    .closed { display: none; margin-top: 6px; text-align: center; font-size: 13px; color: var(--sk-dim); }
    :host([closed]) .closed { display: block; }`;

  get value() { return this.v ?? +(this.getAttribute('value') || 0); }
  set value(n) { this.set({ value: n }); }
  get i() { return this._i ||= I18N(this, STR); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  get counts() { return { ...this.c }; }
  attributeChangedCallback(name, _, val) {
    if (!this.ready || this.quiet) return;
    if (name === 'yes' || name === 'no' || name === 'value') this.set({ [name]: +val || 0 });
    else if (name.endsWith('-label')) this.$(`.${name.slice(0, -6)} .lb`).textContent = val || this.i.t(name.slice(0, -6));
    else this.sync();
  }
  render() {
    const btn = (cls, v, label) => `<button class="b ${cls}" type="button" part="button ${cls}" aria-pressed="false">${icon(v > 0 ? 'check' : 'close', `<svg class="fb" viewBox="0 0 20 20" aria-hidden="true">${ICON[v]}</svg>`, { size: 18, tone: 'line' })}<span class="lb">${esc(label)}</span></button>`;
    return `<div class="row" role="group" part="row" aria-label="${esc(this.getAttribute('label') || this.i.t('group'))}">${btn('yes', 1, this.getAttribute('yes-label') || this.i.t('yes'))}${btn('no', -1, this.getAttribute('no-label') || this.i.t('no'))}</div>`
      + `<div class="meter" part="meter"><div class="bar"><i></i></div><div class="cap"><span><b class="py">–</b> · <span class="n">0</span></span><span class="tot"></span><span><span class="n">0</span> · <b class="pn">–</b></span></div></div>`
      + `<div class="closed" part="closed">${esc(this.getAttribute('closed-label') || this.i.t('closed'))}</div><span class="sr" aria-live="polite"></span>`;
  }
  setup() {
    this.yb = this.$('.yes'); this.nb = this.$('.no'); this.bar = this.$('.bar'); this.fill = this.$('.bar i'); this.live = this.$('.sr'); this.back = this.backLayer();
    this.c = { yes: Math.max(0, +this.getAttribute('yes') || 0), no: Math.max(0, +this.getAttribute('no') || 0) }; this.v = Math.sign(+this.getAttribute('value') || 0);
    this.shown = { ...this.c }; this.frac = new Spring(this.pct(), 170, 18); this.seq = 0;
    this.k = [this.yb, this.nb].map((b) => ({ b, sq: squashy(b, { low: 0.8, wide: 0.35 }), x: new Spring(0, 900, 14), cut: new Spring(0, 70, 13), n: new Spring(1, 520, 12) }));
    this.$$('.cap .n').forEach((el, i) => { this.k[i].el = el; });
    this.k.forEach((k, i) => { k.el.textContent = this.c[i ? 'no' : 'yes'].toLocaleString(this.i.lang); });
    this.yb.addEventListener('click', () => this.pick(1)); this.nb.addEventListener('click', () => this.pick(-1));
    this.sync();
  }
  pct() { const t = this.c.yes + this.c.no; return t ? this.c.yes / t : 0.5; }
  sync() {
    const off = this.hasAttribute('disabled') || this.hasAttribute('closed');
    for (const [b, v] of [[this.yb, 1], [this.nb, -1]]) { b.setAttribute('aria-pressed', String(this.v === v)); b.disabled = off; b.setAttribute('aria-busy', String(this.pending)); }
    const t = this.c.yes + this.c.no, p = Math.round(this.pct() * 100);
    this.bar.classList.toggle('zero', !t); this.frac.to = this.pct();
    this.$('.py').textContent = t ? p + '%' : '–'; this.$('.pn').textContent = t ? 100 - p + '%' : '–';
    this.$('.tot').textContent = t ? this.i.t('tot', { n: t.toLocaleString(this.i.lang) }) : this.i.t('none');
    this.bar.setAttribute('aria-label', t ? this.i.t('bar', { p, q: 100 - p }) : this.i.t('none')); this.bar.setAttribute('role', 'img');
  }
  // the user's click: optimistic counts, the big reaction, then the vote event. The app does the request; on failure call revert().
  pick(v) {
    if (this.pending || this.hasAttribute('disabled') || this.hasAttribute('closed')) return;
    const prev = this.v, nv = prev === v ? 0 : v; this.snap = { value: prev, ...this.c };
    if (prev) this.c[prev > 0 ? 'yes' : 'no'] = Math.max(0, this.c[prev > 0 ? 'yes' : 'no'] - 1);
    if (nv) this.c[nv > 0 ? 'yes' : 'no']++;
    this.v = nv; this.sync(); this.bump(); this.react(nv, v);
    this.live.textContent = nv ? this.i.t('picked', { label: this.$(nv > 0 ? '.yes .lb' : '.no .lb').textContent }) : this.i.t('unvoted');
    this.emit('vote', { value: nv, prev });
  }
  word(i, d) { return (this.getAttribute('sfx') || '').split(/\s+/)[i] || d; }   // sfx="<yes word> <no word>" (fx.WORDS names)
  react(nv, v) {
    const k = this.k[v > 0 ? 0 : 1], b = k.b, c = at(b), n = ++this.seq, lite = this.hasAttribute('compact');
    if (!nv) { k.sq.s.x = 0.86; k.sq.s.v = 3; puff(c.x, c.y, { size: 9, n: 4, life: 0.5 }); sfx('shu', c.x + 10, c.y - 52, { size: 92, rot: -0.1, life: 0.7 }); return; }
    if (nv > 0) {
      k.sq.s.x = 0.58; k.sq.pop.x = 1.16; k.sq.tilt.x = -4; b.classList.add('inv'); later(110, () => b.classList.remove('inv'));
      burst(c.x, c.y, { r: Math.min(lite ? 62 : 96, c.w * 0.55), spikes: lite ? 12 : 15, life: lite ? 0.36 : 0.46, layer: this.back });
      if (lite) sfx(W(this.word(0, 'ban'), 'don'), c.x + 6, c.y - 52, { size: 96, rot: -0.12, life: 0.8 });
      else if (fx.focus) fx.focus(c.x, c.y, { n: 40, r: Math.max(80, c.w * 0.7), life: 0.45 }); else for (const d of [0, Math.PI]) lines(c.x + Math.cos(d) * (c.w / 2 + 70), c.y, { n: 6, dir: d + Math.PI, len: 50, spread: 26 });
      if (!lite) sfx(W(this.word(0, 'ban'), 'don'), c.x + 6, c.y - 74, { size: 150, rot: -0.12, life: 1 });
      later(190, () => { if (n !== this.seq || lite) return; k.sq.s.x = 1.16; wob(c.x - c.w / 2 - 8, c.y, { dir: -1 }); wob(c.x + c.w / 2 + 8, c.y, { dir: 1 });
        shards(c.x, c.y - c.h / 2, { n: 6, speed: 200, size: 6, grav: 380 }); ticks(c.x + c.w / 2 - 6, c.y - c.h / 2 - 4, { dir: -0.8, n: 3, r: 5, len: 16 }); });
    } else {
      k.sq.s.x = 0.82; slash(c.x - 4, c.y + 4, { len: c.w * 0.75 + (lite ? 16 : 40), ang: -0.23, thick: lite ? 12 : 16, life: 0.42 });
      later(70, () => { if (n !== this.seq) return; k.cut.x = 1; k.cut.v = 0; k.x.v = lite ? -300 : -520; if (!lite) fx.shake?.(null, 3, 0.25);
        shards(c.x, c.y, { n: lite ? 4 : 9, speed: 170, size: 6, dir: Math.PI / 2, arc: 2.6, grav: 520 }); sfx(W(this.word(1, 'baki'), 'zuza'), c.x + 8, c.y - (lite ? 50 : 70), { size: lite ? 92 : 140, rot: 0.1, life: lite ? 0.8 : 0.95 });
        lines(c.x + c.w / 2 + 10, c.y - 6, { n: 4, dir: -0.23, len: 40, spread: 10, life: 0.3 }); });
    }
  }
  bump() { for (const [i, key] of [[0, 'yes'], [1, 'no']]) if (Math.round(this.shown[key]) !== this.c[key]) this.k[i].n.x = 0.6; }
  // quiet update from the server or the socket: counts roll, the meter springs, no big effects. Clears pending.
  set({ yes, no, value } = {}) {
    if (!this.ready) { for (const [a, v] of [['yes', yes], ['no', no], ['value', value]]) if (v != null) this.setAttribute(a, v); return; }
    if (yes != null) this.c.yes = Math.max(0, +yes || 0); if (no != null) this.c.no = Math.max(0, +no || 0); if (value != null) this.v = Math.sign(+value || 0);
    this.quiet = true; this.pending = false; this.quiet = false; this.sync(); this.bump();
  }
  // the request failed: put back what was there before the last click.
  revert() {
    if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s);
    for (const k of this.k) k.x.v = 260; const c = at(this.$('.row')); wob(c.x - c.w / 2 - 8, c.y, { dir: -1 }); wob(c.x + c.w / 2 + 8, c.y, { dir: 1 });
    this.live.textContent = this.i.t('failed');
  }
  frame(dt) {
    for (const [i, key] of [[0, 'yes'], [1, 'no']]) {
      const k = this.k[i], y = k.sq.s.step(dt), p = k.sq.pop.step(dt), r = k.sq.tilt.step(dt), x = k.x.step(dt), cut = Math.max(0, k.cut.step(dt)), ns = k.n.step(dt);
      const still = Math.abs(y - 1) < 0.001 && Math.abs(k.sq.s.v) < 0.01 && Math.abs(p - 1) < 0.001 && Math.abs(r) < 0.02 && Math.abs(x) < 0.05;
      k.b.style.transform = still ? '' : `translateX(${x.toFixed(2)}px) rotate(${r}deg) scale(${(1 + (1 - y) * 0.35) * p}, ${y * p})`;
      k.b.style.setProperty('--cut', cut > 0.01 ? cut.toFixed(3) : 0);
      const want = this.c[key], s = this.shown[key]; if (s !== want) { this.shown[key] = Math.abs(want - s) < 0.5 ? want : s + (want - s) * Math.min(1, dt * 14); k.el.textContent = Math.round(this.shown[key]).toLocaleString(this.i.lang); }
      k.el.style.transform = Math.abs(ns - 1) < 0.002 ? '' : `scale(${ns})`;
    }
    const f = this.frac.step(dt); this.fill.style.transform = `scaleX(${Math.max(0, Math.min(1, f)).toFixed(4)})`;
  }
}
fx.define('sakuga-vote', SakugaVote);
})();
