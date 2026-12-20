// Sakuga Calendar: a month grid. Pick a day and it pops in with a puff and ポン. Change the month and the grid slides in from that side on a
// spring with speed lines and ペラッ. mode="range" picks a start and an end, and shows the stretch between as you hover.
// Keys: arrows move a day / a week, Home/End the week, PageUp/PageDown a month (with Shift a year), Enter or Space picks.
//
// <sakuga-calendar name="day" value="2026-11-26" min="2026-01-01" max="2027-12-31" week-start="1" locale="vi"></sakuga-calendar>
// Read and set el.value: "YYYY-MM-DD", or "YYYY-MM-DD/YYYY-MM-DD" in range mode. Fires change (and input). With a name, it is sent with its form.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, ticks, lines, sfx, hollow } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const pad = (n) => String(n).padStart(2, '0'), iso = (d) => `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
const parse = (s) => { const m = /^(\d{4})-(\d\d)-(\d\d)$/.exec(s || ''); return m ? new Date(+m[1], m[2] - 1, +m[3]) : null; };
const add = (d, n) => new Date(d.getFullYear(), d.getMonth(), d.getDate() + n);
const addM = (d, n) => { const t = new Date(d.getFullYear(), d.getMonth() + n, 1), last = new Date(t.getFullYear(), t.getMonth() + 1, 0).getDate(); t.setDate(Math.min(d.getDate(), last)); return t; };

const STR = { prev: 'Previous month', next: 'Next month', required: 'Pick a day.', requiredRange: 'Pick a start and an end.' };   // every word it says; override any with the strings attribute (JSON) or property
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-calendar: strings is not JSON'); return {}; } };

class SakugaCalendar extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['value', 'min', 'max', 'strings', 'locale', 'lang', 'week-start'];
  static css = `
    .sk-icon path { stroke: none; }
    .cal { display: inline-block; padding: 12px 12px 10px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); overflow: hidden; }
    .hd { display: flex; align-items: center; justify-content: space-between; gap: 8px; margin-bottom: 6px; }
    .ttl { font: italic 800 17px/1.2 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; text-transform: capitalize; }
    .nav { display: grid; place-items: center; width: 34px; height: 34px; padding: 0; border: 2.6px solid var(--sk-ink); border-radius: 10px; background: var(--sk-card); cursor: pointer; }
    .nav svg { width: 17px; height: 17px; fill: none; stroke: currentColor; stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; }
    .nav:disabled { opacity: .35; cursor: not-allowed; }
    table { border-collapse: separate; border-spacing: 0 3px; will-change: transform; }
    th { width: 40px; height: 28px; padding: 0; color: var(--sk-dim); font-size: 12px; font-weight: 700; }
    td { padding: 0; text-align: center; }
    td button { width: 38px; height: 38px; margin: 0 1px; padding: 0; border: 2.4px solid transparent; border-radius: 11px; background: none; font-weight: 650; font-size: 14.5px; cursor: pointer; touch-action: manipulation; }
    td button:hover { border-color: var(--sk-soft); }
    td button.out { color: var(--sk-dim); font-weight: 500; }
    td button[aria-current=date] { text-decoration: underline 2.5px var(--sk-acc); text-underline-offset: 4px; }
    td.in button { background: var(--sk-soft); border-radius: 4px; }
    td button[aria-pressed=true] { background: var(--sk-pri); color: var(--sk-on-pri); border-color: var(--sk-ink); border-radius: 11px; }
    td button:disabled { color: var(--sk-track); text-decoration: line-through; cursor: not-allowed; background: none; border-color: transparent; }
    :host(:disabled) .cal { opacity: .5; pointer-events: none; }
    @media (max-width: 400px) { th { width: 36px; } td button { width: 34px; height: 34px; } .cal { padding: 10px 8px 8px; } }`;
  get range() { return this.getAttribute('mode') === 'range'; }
  get value() { return this.a ? (this.range ? (this.a && this.b ? `${iso(this.a)}/${iso(this.b)}` : '') : iso(this.a)) : ''; }
  set value(v) { const [s, e] = String(v ?? '').split('/'); this.a = parse(s); this.b = this.range ? parse(e) : null; if (this.a) this.view = new Date(this.a.getFullYear(), this.a.getMonth(), 1), this.foc = this.a; if (this.tb && this.view) this.draw(); }
  get start() { return this.a ? iso(this.a) : ''; }
  get end() { return this.b ? iso(this.b) : ''; }
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  loc() { return this.getAttribute('locale') || this.closest('[lang]')?.lang || undefined; }   // locale attribute, else the nearest lang
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (n === 'value') this.value = v; else this.relabel(); }
  relabel() { if (!this.tb) return; this.$('[data-d="-1"]').setAttribute('aria-label', this.t('prev')); this.$('[data-d="1"]').setAttribute('aria-label', this.t('next')); this.$('thead').innerHTML = this.heads(); this.draw(); }
  // the weekday row, in the locale, starting on week-start
  heads() { const lang = this.loc(), ws = +(this.getAttribute('week-start') ?? 1); return `<tr>${Array.from({ length: 7 }, (_, i) => new Date(2024, 0, 1 + ((i + ws + 6) % 7))).map((d) => `<th scope="col" abbr="${esc(d.toLocaleDateString(lang, { weekday: 'long' }))}">${esc(d.toLocaleDateString(lang, { weekday: 'narrow' }))}</th>`).join('')}</tr>`; }   // 1 Jan 2024 was a Monday
  formDisabledCallback(d) { this.off = d; if (this.tb) this.draw(); }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  render() {
    const arrow = (d, n) => icon(n, `<svg viewBox="0 0 14 14" aria-hidden="true"><path d="${d}"/></svg>`);
    return `<div class="cal" part="calendar"><div class="hd"><button class="nav" type="button" data-d="-1" aria-label="${esc(this.t('prev'))}">${arrow('M9 2L4 7l5 5', 'chevron-left')}</button><span class="ttl" aria-live="polite"></span><button class="nav" type="button" data-d="1" aria-label="${esc(this.t('next'))}">${arrow('M5 2l5 5-5 5', 'chevron-right')}</button></div>
      <table role="grid"><thead>${this.heads()}</thead><tbody></tbody></table></div>`;
  }
  setup() {
    this.tb = this.$('tbody'); this.tbl = this.$('table'); this.slide = new Spring(0, 380, 22); this.pop = new Spring(1, 520, 12);
    const today = new Date(); today.setHours(0, 0, 0, 0); this.today = today;
    if (!this.a) this.value = this.getAttribute('value') || '';
    if (!this.view) { const m = parse((this.getAttribute('month') || '') + '-01') || today; this.view = new Date(m.getFullYear(), m.getMonth(), 1); this.foc = m; }
    this.draw();
    this.$$('.nav').forEach((b) => b.addEventListener('click', () => this.go(addM(this.foc, +b.dataset.d), +b.dataset.d, true)));
    this.tb.addEventListener('click', (e) => { const b = e.target.closest('button'); if (b && !b.disabled) this.pick(parse(b.dataset.d), b); });
    this.tb.addEventListener('pointerover', (e) => { const b = e.target.closest('button'); if (this.range && this.a && !this.b && b) this.hover(parse(b.dataset.d)); });
    this.tb.addEventListener('keydown', (e) => {
      const f = this.foc, ws = +(this.getAttribute('week-start') ?? 1), dow = (f.getDay() - ws + 7) % 7;
      const to = { ArrowLeft: add(f, -1), ArrowRight: add(f, 1), ArrowUp: add(f, -7), ArrowDown: add(f, 7), Home: add(f, -dow), End: add(f, 6 - dow), PageUp: addM(f, e.shiftKey ? -12 : -1), PageDown: addM(f, e.shiftKey ? 12 : 1) }[e.key];
      if (!to) return; e.preventDefault(); this.go(to, Math.sign(to - f), false, true);
    });
  }
  lim(n) { return parse(this.getAttribute(n)); }
  // move the focused day; if it is in another month the grid slides over
  go(d, dir, loud, keys) {
    const lo = this.lim('min'), hi = this.lim('max'); if (lo && d < lo) d = lo; if (hi && d > hi) d = hi;
    this.foc = d; const m = new Date(d.getFullYear(), d.getMonth(), 1);
    if (+m !== +this.view) {
      this.view = m; this.slide.x = dir > 0 ? 1 : -1;
      if (loud) { const c = at(this.tbl); lines(c.x + (dir > 0 ? 1 : -1) * c.w * 0.3, c.y, { n: 5, dir: dir > 0 ? 0 : Math.PI, len: 50, spread: c.h * 0.35, life: 0.3 }); const k = at(this.$('.cal')); sfx(word('pera', 'shu'), k.x + k.w * 0.28 * dir, k.y - k.h / 2 - 26, { size: 84, rot: -0.12 * dir, life: 0.7 }); }
    }
    this.draw(keys);
  }
  pick(d, el) {
    if (this.range) { if (!this.a || this.b || d < this.a) { this.a = d; this.b = null; } else this.b = d; } else this.a = d;
    this.foc = d; const c = at(el); this.draw(true);
    this.pop.x = 1.3; puff(c.x + 10, c.y - 14, { size: 7, n: 3, vy: -16, vx: 8, life: 0.5 });
    if (!this.range || this.b) { sfx('pon', c.x + 34, c.y - 50, { size: 70, rot: 0.06, life: 0.7, ...hollow() }); ticks(c.x, c.y, { dir: -2.2, n: 3, r: 18, len: 10, fan: 0.4 }); }
    this.dispatchEvent(new Event('input', { bubbles: true }));
    if (!this.range || this.b) this.dispatchEvent(new Event('change', { bubbles: true }));
  }
  hover(d) { const lo = this.a, hi = d; for (const td of this.tb.querySelectorAll('td')) { const x = parse(td.firstChild?.dataset.d); td.classList.toggle('in', !!x && x > lo && x < hi); } }
  draw(focus) {
    const v = this.view, ws = +(this.getAttribute('week-start') ?? 1), lang = this.loc(), lo = this.lim('min'), hi = this.lim('max');
    if (this.a && this.b && this.b < this.a) [this.a, this.b] = [this.b, this.a];
    this.$('.ttl').textContent = v.toLocaleDateString(lang, { month: 'long', year: 'numeric' });
    this.$('[data-d="-1"]').disabled = !!this.off || !!lo && new Date(v.getFullYear(), v.getMonth(), 0) < lo; this.$('[data-d="1"]').disabled = !!this.off || !!hi && new Date(v.getFullYear(), v.getMonth() + 1, 1) > hi;
    let d = add(v, -((v.getDay() - ws + 7) % 7)), html = ''; const fk = iso(this.foc), sel = (x) => (this.a && +x === +this.a) || (this.b && +x === +this.b);
    for (let r = 0; r < 6; r++) {
      html += '<tr>';
      for (let c = 0; c < 7; c++, d = add(d, 1)) {
        const k = iso(d), off = this.off || (lo && d < lo) || (hi && d > hi), inside = this.a && this.b && d > this.a && d < this.b;
        html += `<td${inside ? ' class="in"' : ''}><button type="button" data-d="${k}" tabindex="${k === fk ? 0 : -1}" aria-label="${esc(d.toLocaleDateString(lang, { weekday: 'long', day: 'numeric', month: 'long', year: 'numeric' }))}" aria-pressed="${!!sel(d)}"${+d === +this.today ? ' aria-current="date"' : ''}${d.getMonth() !== v.getMonth() ? ' class="out"' : ''}${off ? ' disabled' : ''}>${d.getDate()}</button></td>`;
      }
      html += '</tr>';
    }
    this.tb.innerHTML = html; this.popEl = this.tb.querySelector(`[data-d="${fk}"]`);
    if (focus) this.popEl?.focus();
    this.internals.setFormValue(this.value);
    this.internals.setValidity(this.hasAttribute('required') && !this.value ? { valueMissing: true } : {}, this.t(this.range ? 'requiredRange' : 'required'), this.popEl || undefined);
  }
  frame(dt) {
    const x = this.slide.step(dt), p = this.pop.step(dt);
    this.tbl.style.transform = Math.abs(x) < 0.002 ? '' : `translateX(${x * 46}px) scale(${1 + Math.min(0.12, Math.abs(this.slide.v) * 0.01)}, 1)`;
    if (this.popEl) this.popEl.style.transform = Math.abs(p - 1) < 0.001 ? '' : `scale(${p})`;
  }
}
fx.define('sakuga-calendar', SakugaCalendar);
})();
