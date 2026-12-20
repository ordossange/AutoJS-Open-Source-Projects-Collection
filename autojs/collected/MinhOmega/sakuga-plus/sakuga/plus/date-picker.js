// Sakuga Date Picker: a field that opens a <sakuga-calendar> under it. The calendar springs open from the field; pick a day (or a start
// and an end with mode="range") and it closes, the date lands in the field with a squash and wedges. Needs /sakuga/plus/calendar.js.
// Keys: Enter, Space or ArrowDown opens and puts focus on the calendar; Escape closes and returns to the field.
//
// <sakuga-date-picker name="when" label="Date" placeholder="Pick a date" min="2026-01-01" locale="vi" mode="range"></sakuga-date-picker>
// Read and set el.value (same format as sakuga-calendar). Fires change. With a name, it is sent with its form. required works.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, ticks } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const parse = (s) => { const m = /^(\d{4})-(\d\d)-(\d\d)$/.exec(s || ''); return m ? new Date(+m[1], m[2] - 1, +m[3]) : null; };
const PASS = ['mode', 'min', 'max', 'week-start', 'strings'];   // handed to the calendar, along with the locale
const STR = { label: 'Date', placeholder: 'Pick a date', required: 'Pick a date.' };   // every word it says; override any with the strings attribute (JSON) or property
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-date-picker: strings is not JSON'); return {}; } };

class SakugaDatePicker extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static css = `
    .sk-icon path { stroke: none; }
    :host { width: var(--sk-date-width, 250px); max-width: 100%; }
    :host([open]) { z-index: 60; }
    .trig { display: flex; align-items: center; gap: 10px; width: 100%; padding: 12px 14px 12px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); font-weight: 600; font-size: 16px; text-align: left; cursor: pointer; will-change: transform; }
    .trig:disabled { opacity: .5; cursor: not-allowed; }
    .v { flex: 1; min-width: 0; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; } .v.ph { color: var(--sk-dim); }
    svg { flex: none; width: 21px; height: 21px; fill: none; stroke: currentColor; stroke-width: 2.4; stroke-linecap: round; stroke-linejoin: round; }
    .pop { position: absolute; left: 0; top: calc(100% + 8px); transform-origin: 30px 0; }
    .pop.up { top: auto; bottom: calc(100% + 8px); transform-origin: 30px 100%; }
    .pop.right { left: auto; right: 0; }
    .pop[hidden] { display: none; }`;
  get value() { return this.cal ? this.cal.value : this.getAttribute('value') || ''; }
  set value(v) { if (!this.cal) return void this.setAttribute('value', v); this.cal.value = v; this.sync(); }
  static observedAttributes = ['strings', 'label', 'placeholder', 'locale', 'lang', ...PASS];
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  loc() { return this.getAttribute('locale') || this.closest('[lang]')?.lang || undefined; }   // locale attribute, else the nearest lang
  attributeChangedCallback(n) { if (n === 'strings') this._s = null; this.relabel(); }
  aname() { return this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'); }
  relabel() { if (!this.cal) return; for (const n of PASS) if (this.hasAttribute(n)) this.cal.setAttribute(n, this.getAttribute(n)); else this.cal.removeAttribute(n); const l = this.loc(); if (l) this.cal.setAttribute('locale', l); this.$('.pop').setAttribute('aria-label', this.aname()); this.sync(); }
  formDisabledCallback(d) { if (this.trig) { this.trig.disabled = d; if (d) this.close(); } }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  render() {
    const attrs = PASS.filter((n) => this.hasAttribute(n)).map((n) => ` ${n}="${esc(this.getAttribute(n))}"`).join('');
    const lbl = this.aname(), loc = this.loc();
    return `<button class="trig" type="button" part="trigger" aria-haspopup="dialog" aria-expanded="false"${this.matches(':disabled') ? ' disabled' : ''}><span class="sr">${esc(lbl)} </span><span class="v"></span>${icon('calendar', '<svg viewBox="0 0 20 20" aria-hidden="true"><rect x="2.5" y="4" width="15" height="13.5" rx="3"/><path d="M2.5 8.5h15M6.5 2v4M13.5 2v4"/></svg>', { tone: 'duo' })}</button>
      <div class="pop" role="dialog" aria-label="${esc(lbl)}" hidden><sakuga-calendar part="calendar" value="${esc(this.getAttribute('value') || '')}"${attrs}${loc ? ` locale="${esc(loc)}"` : ''}></sakuga-calendar></div>`;
  }
  text() {
    const o = { day: 'numeric', month: 'short', year: 'numeric' }, f = (s) => parse(s)?.toLocaleDateString(this.loc(), o) || '', [a, b] = this.value.split('/');
    if (b && parse(a) && parse(b)) try { return new Intl.DateTimeFormat(this.loc(), o).formatRange(parse(a), parse(b)); } catch { /* old engine */ }   // the locale's own range: 3–7 thg 12, 2026
    return b ? `${f(a)} – ${f(b)}` : f(a);
  }
  sync() {
    const t = this.text(), v = this.$('.v'); v.textContent = t || this.getAttribute('placeholder') || this.t('placeholder'); v.classList.toggle('ph', !t);
    this.$('.trig .sr').textContent = `${this.aname()}: `;   // name = label + the visible value/placeholder (label-content-name-mismatch)
    this.internals.setFormValue(this.value);
    this.internals.setValidity(this.hasAttribute('required') && !this.value ? { valueMissing: true } : {}, this.t('required'), this.trig);
  }
  setup() {
    const t = this.trig = this.$('.trig'), pop = this.pop = this.$('.pop'), cal = this.cal = this.$('sakuga-calendar');
    this.s = new Spring(1, 520, 15); this.o = new Spring(1, 420, 17);
    if (!customElements.get('sakuga-calendar')) console.warn('sakuga-date-picker needs /sakuga/plus/calendar.js');
    customElements.whenDefined('sakuga-calendar').then(() => this.sync());
    t.addEventListener('click', () => (this.hasAttribute('open') ? this.close() : this.open()));
    t.addEventListener('keydown', (e) => { if (e.key === 'ArrowDown') { e.preventDefault(); this.open(); } });
    cal.addEventListener('input', (e) => e.stopPropagation());
    cal.addEventListener('change', (e) => {
      e.stopPropagation(); this.sync(); this.close(true); const c = at(t);
      this.s.x = 0.8; ticks(c.x + c.w / 2 - 6, c.y - c.h / 2 + 2, { dir: -0.95, n: 3, r: 6, len: 15, fan: 0.4 });
      this.dispatchEvent(new Event('change', { bubbles: true }));
    });
    pop.addEventListener('keydown', (e) => { if (e.key === 'Escape') { e.preventDefault(); e.stopPropagation(); this.close(true); } });
    this.addEventListener('focusout', (e) => { if (e.relatedTarget) this.close(); });   // only reaches the host when focus leaves it
    this.outside = (e) => { if (!e.composedPath().includes(this)) this.close(); };
  }
  open() {
    if (this.hasAttribute('open') || this.trig.disabled) return; this.toggleAttribute('open', true); this.pop.hidden = false; this.trig.setAttribute('aria-expanded', 'true');
    const r = this.trig.getBoundingClientRect(), w = this.pop.offsetWidth, h = this.pop.offsetHeight;
    this.pop.classList.toggle('up', r.bottom + h + 16 > innerHeight && r.top > h + 16); this.pop.classList.toggle('right', r.left + w > document.documentElement.clientWidth - 8 && r.right - w > 0);
    this.o.x = 0.5; document.addEventListener('pointerdown', this.outside, true);
    this.cal.draw?.(true);   // focus the picked day (or today)
  }
  close(back) {
    if (!this.hasAttribute('open')) return; this.removeAttribute('open'); this.pop.hidden = true; this.trig.setAttribute('aria-expanded', 'false');
    document.removeEventListener('pointerdown', this.outside, true); if (back) this.trig.focus();
  }
  frame(dt) {
    const y = this.s.step(dt), o = this.o.step(dt);
    this.trig.style.transform = Math.abs(y - 1) < 0.001 ? '' : `scale(${1 + (1 - y) * 0.3}, ${y})`;
    if (!this.pop.hidden) this.pop.style.transform = Math.abs(o - 1) < 0.001 ? '' : `scale(${1 + (1 - o) * 0.12}, ${o})`;
  }
}
fx.define('sakuga-date-picker', SakugaDatePicker);
})();
