// Sakuga Poll: a multi-option poll built from <option>s. Vote: your row squashes and the bars fill one after another on springs;
// then the leader gets a fan of wedges, confetti and ジャーン. Results show after you vote (or always, with results or closed).
// Clicking your option again takes the vote back. set([...]) updates the counts quietly.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, puff, sfx, ticks, shards, kira } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { group: 'Thăm dò', votes: '{n} phiếu', closed: 'đã đóng', picked: 'Đã chọn {label}', unvoted: 'Đã rút phiếu' };

class SakugaPoll extends fx.Base {
  static fromChildren = true;
  static observedAttributes = ['value', 'closed', 'disabled', 'pending', 'results'];
  static css = `
    :host { display: block; min-width: 0; }
    .q { margin: 0 0 8px; font: italic 800 17px/1.25 ${DISP}; }
    .opts { display: grid; gap: 7px; }
    .o { position: relative; display: flex; align-items: center; gap: 8px; width: 100%; min-height: 42px; padding: 8px 12px; border: 2.4px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); text-align: left; font: 600 15px/1.25 system-ui, sans-serif; cursor: pointer; overflow: hidden; isolation: isolate; touch-action: manipulation; will-change: transform; }
    .o:disabled { cursor: default; }
    :host([pending]) .o { cursor: progress; }
    .fill { position: absolute; inset: 0; z-index: -1; background: var(--sk-soft); transform-origin: left; transform: scaleX(0); }
    .o[aria-pressed=true] { box-shadow: 4px 4px 0 var(--sk-soft); } .o[aria-pressed=true] .fill { background: var(--sk-pri); }
    .o[aria-pressed=true] .t::after { content: " ✓"; font-weight: 900; }
    .t { flex: 1; min-width: 0; overflow-wrap: anywhere; }
    .pc { flex: none; font-weight: 800; font-variant-numeric: tabular-nums; visibility: hidden; }
    .show .pc { visibility: visible; }
    .win .pc { color: var(--sk-ink); } .win .pc::before { content: "★ "; color: var(--sk-acc); -webkit-text-stroke: 1px var(--sk-ink); }
    .tot { margin-top: 6px; color: var(--sk-dim); font-size: 13px; }`;
  get value() { return this.v ?? (this.getAttribute('value') || ''); }
  get counts() { return Object.fromEntries(this.items.map((o, i) => [o.value, this.n[i]])); }
  get pending() { return this.hasAttribute('pending'); }
  set pending(v) { this.toggleAttribute('pending', !!v); }
  attributeChangedCallback(name, _, val) { if (!this.ready || this.quiet) return; if (name === 'value') this.set({ value: val || '' }); else this.sync(); }
  get i() { return this._i ||= I18N(this, STR); }
  render() {
    this.items = [...this.querySelectorAll('option')].map((o, i) => ({ value: o.value || String(i), label: o.textContent.trim(), n: Math.max(0, +o.dataset.votes || 0) }));
    const q = this.getAttribute('question');
    return `${q ? `<p class="q" part="question">${esc(q)}</p>` : ''}<div class="opts" role="group" aria-label="${esc(q || this.getAttribute('label') || this.i.t('group'))}">`
      + this.items.map((o) => `<button class="o" type="button" part="option" aria-pressed="false"><span class="fill" aria-hidden="true"></span><span class="t">${esc(o.label)}</span><span class="pc"></span></button>`).join('')
      + `</div><div class="tot" part="total"></div><span class="sr" aria-live="polite"></span>`;
  }
  setup() {
    this.btn = this.$$('.o'); this.n = this.items.map((o) => o.n); this.v = this.getAttribute('value') || ''; this.fs = this.btn.map(() => new Spring(0, 150, 15)); this.sq = this.btn.map(() => new Spring(1, 560, 13));
    this.btn.forEach((b, i) => b.addEventListener('click', () => this.pick(this.items[i].value)));
    this.sync(true);
  }
  get shown() { return !!this.v || this.hasAttribute('results') || this.hasAttribute('closed'); }
  sync(snap, stagger) {
    const tot = this.n.reduce((a, b) => a + b, 0), top = Math.max(...this.n), show = this.shown, off = this.hasAttribute('closed') || this.hasAttribute('disabled');
    this.$('.opts').classList.toggle('show', show);
    this.btn.forEach((b, i) => {
      const f = show && tot ? this.n[i] / tot : 0, pc = Math.round(f * 100); b.setAttribute('aria-pressed', String(this.items[i].value === this.v)); b.disabled = off; b.setAttribute('aria-busy', String(this.pending));
      b.querySelector('.pc').textContent = `${pc}%`; b.classList.toggle('win', show && tot > 0 && this.n[i] === top);
      b.setAttribute('aria-label', `${this.items[i].label}${show ? `, ${pc}%, ${this.i.t('votes', { n: this.n[i].toLocaleString(this.i.lang) })}` : ''}`);
      if (snap) { this.fs[i].x = this.fs[i].to = f; } else if (stagger) later(i * 70, () => { this.fs[i].to = f; }); else this.fs[i].to = f;
    });
    this.$('.tot').textContent = this.i.t('votes', { n: tot.toLocaleString(this.i.lang) }) + (this.hasAttribute('closed') ? ` · ${this.i.t('closed')}` : '');
  }
  pick(val) {
    if (this.pending || this.hasAttribute('closed') || this.hasAttribute('disabled')) return;
    const prev = this.v, next = prev === val ? '' : val, i = this.items.findIndex((o) => o.value === val); this.snap = { value: prev, counts: [...this.n] };
    if (prev) { const j = this.items.findIndex((o) => o.value === prev); this.n[j] = Math.max(0, this.n[j] - 1); }
    if (next) this.n[i]++;
    this.v = next; const wasShown = !!prev || this.hasAttribute('results'); this.sync(false, !wasShown); this.sq[i].x = 0.75;
    const c = at(this.btn[i]);
    if (!next) puff(c.x - c.w / 2 + 20, c.y, { size: 7, n: 3, life: 0.4 });
    else later(wasShown ? 300 : 70 * this.items.length + 380, () => {   // once the bars have filled, crown the leader
      const top = Math.max(...this.n), w = this.n.indexOf(top); if (this.v !== next || !top) return; const q = at(this.btn[w]);
      ticks(q.x + q.w / 2 - 20, q.y - q.h / 2, { dir: -1, n: 3, r: 6, len: 15 });
      fx.confetti ? fx.confetti(q.x, q.y - q.h / 2, { n: 22, speed: 300 }) : (shards(q.x, q.y, { n: 8, arc: 3 }), kira(q.x + q.w / 2 - 14, q.y - q.h / 2, { r: 10 }));
      sfx(W('jaan', 'pon'), q.x + 20, q.y - q.h / 2 - 40, { size: 120, rot: -0.1, life: 0.95 });
    });
    this.$('.sr').textContent = next ? this.i.t('picked', { label: this.items[i].label }) : this.i.t('unvoted');
    this.emit('vote', { value: next, prev });
  }
  // quiet update: counts (array in option order, or {value: n}) and/or value. Clears pending.
  set({ counts, value } = {}) {
    if (counts) this.n = Array.isArray(counts) ? this.items.map((_, i) => Math.max(0, +counts[i] || 0)) : this.items.map((o) => Math.max(0, +counts[o.value] || 0));
    if (value != null) this.v = value; this.quiet = true; this.pending = false; this.quiet = false; this.sync();
  }
  revert() { if (!this.snap) return; const s = this.snap; this.snap = null; this.set(s); }
  frame(dt) { this.btn.forEach((b, i) => { const f = this.fs[i].step(dt), y = this.sq[i].step(dt); b.firstChild.style.transform = `scaleX(${Math.max(0, f).toFixed(4)})`; b.style.transform = Math.abs(y - 1) < 0.002 ? '' : `scale(${(1 + (1 - y) * 0.15).toFixed(3)}, ${y.toFixed(3)})`; }); }
}
fx.define('sakuga-poll', SakugaPoll);
})();
