// Sakuga Field: the label, help text and error message around one control. When the control turns out invalid (on submit, or when you set
// error), the message drops in, the control shakes, and ガーン lands by the label; fix the value and the message goes. Clicking the label
// focuses the control, and the label is handed to the control as its accessible name.
//
// <sakuga-field label="Email" description="We never share it."><sakuga-input name="email" type="email"></sakuga-input></sakuga-field>
// el.error = 'Taken' shows a message ('' clears it). block makes the control fill the field's width. Works with any sakuga control or a native input/select/textarea inside.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, ticks, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
let said = -1;   // when several fields fail on one submit, only the first one gets the word

const STR = { invalid: 'Please check this.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-field: strings is not JSON'); return {}; } };
class SakugaField extends fx.Base {
  static observedAttributes = ['label', 'description', 'error', 'strings'];
  relabel() {}
  static css = `
    :host { display: block; max-width: 100%; }
    .lbl { display: block; margin: 0 0 8px; font: italic 800 15px/1.2 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; cursor: default; }
    .lbl i { color: var(--sk-acc); font-style: normal; margin-left: 3px; }
    .ctl { display: block; width: fit-content; max-width: 100%; will-change: transform; }
    :host([block]) .ctl { width: 100%; }   /* block: the control fills the field's width */
    :host([block]) ::slotted(*) { width: 100%; max-width: 100%; --sk-input-width: 100%; --sk-textarea-width: 100%; --sk-select-width: 100%; --sk-combobox-width: 100%; --sk-date-width: 100%; --sk-price-width: 100%; --sk-tags-width: 100%; --sk-search-width: 100%; --sk-group-width: 100%; --sk-upload-width: 100%; }
    .desc, .err { margin: 8px 0 0; font-size: 13px; } .desc { color: var(--sk-dim); } .desc:empty, .err:empty { display: none; }
    .err { display: table; padding: 2px 9px; border: 2.4px solid var(--sk-ink); border-radius: 8px; background: var(--sk-acc); color: var(--sk-on-acc, #fff); font-weight: 700; transform-origin: 10% 0; will-change: transform; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get error() { return this.getAttribute('error') || ''; }
  set error(v) { if (v) this.setAttribute('error', v); else this.removeAttribute('error'); }
  get control() { return [...this.children].find((e) => !e.slot) || null; }
  attributeChangedCallback(n, old, v) {
    if (n === 'strings') { this._s = null; return; }
    if (!this.lbl) return;
    if (n === 'error') this.show(v || '', !old && !!v); else if (n === 'description') this.$('.desc').textContent = v || ''; else { this.lbl.firstChild.textContent = v || ''; this.name(); }
  }
  render() {
    return `<label class="lbl" part="label"><span>${esc(this.getAttribute('label') || '')}</span><i aria-hidden="true" hidden>*</i></label><span class="ctl"><slot></slot></span><p class="desc" part="description">${esc(this.getAttribute('description') || '')}</p><p class="err" part="error" role="alert"></p>`;
  }
  // give the control the label as its name, and the help text as its description, whichever kind of control it is
  name() {
    const c = this.control, l = this.getAttribute('label'); if (!c) return;
    if (l && !c.hasAttribute('label') && c.localName.startsWith('sakuga-')) c.setAttribute('label', l);
    else if (l && !c.hasAttribute('aria-label') && !c.localName.startsWith('sakuga-')) c.setAttribute('aria-label', l);
    if (this.getAttribute('description') && !c.localName.startsWith('sakuga-')) c.setAttribute('aria-description', this.getAttribute('description'));
    this.$('.lbl i').hidden = !c.hasAttribute('required');
  }
  show(msg, loud) {
    this.$('.err').textContent = msg; const c = this.control; if (c && !c.localName.startsWith('sakuga-')) c.setAttribute('aria-invalid', !!msg);
    if (!msg || !loud) return; this.es.x = 0.3; this.sh.v = 340; const p = at(this.lbl, 0, 0.5), q = at(this.lbl.firstChild, 1, 0.5);
    if (fx.now - said > 0.15) { said = fx.now; sfx(word('gaan', 'don'), q.x + 96, p.y - 24, { size: 96, rot: -0.1, life: 0.9, ...(fx.WORDS.gaan ? {} : fx.hollow()) }); }
    if (fx.emanata) fx.emanata(q.x + 14, q.y, { r: 8, len: 12, n: 5, dir: -0.6, fan: 1.8 }); else ticks(q.x + 6, q.y, { dir: -0.6, n: 3, r: 6, len: 10 });
  }
  setup() {
    this.lbl = this.$('.lbl'); this.errEl = this.$('.err'); this.ctlEl = this.$('.ctl'); this.es = new Spring(1, 520, 12); this.sh = new Spring(0, 900, 12); this.auto = false;
    this.name(); this.$('slot').addEventListener('slotchange', () => this.name());
    if (this.error) this.show(this.error, false);
    this.lbl.addEventListener('click', () => this.control?.focus());
    // invalid does not bubble: catch it on the way down
    this.addEventListener('invalid', (e) => { if (e.target !== this.control) return; const c = e.target; this.auto = true; this.error = c.validationMessage || c.internals?.validationMessage || this.t('invalid'); }, true);
    const recheck = () => { if (!this.auto || !this.error) return; const c = this.control, v = c?.validity || c?.internals?.validity; if (v?.valid) { this.auto = false; this.error = ''; } else if (v) this.$('.err').textContent = c.validationMessage || c.internals?.validationMessage || this.error; };
    this.addEventListener('input', recheck); this.addEventListener('change', recheck);
  }
  frame(dt) {
    const e = this.es.step(dt), x = this.sh.step(dt);
    this.errEl.style.transform = Math.abs(e - 1) < 0.001 ? '' : `scale(${1 / Math.sqrt(Math.max(0.2, e))}, ${e})`;
    this.ctlEl.style.transform = Math.abs(x) < 0.05 ? '' : `translateX(${x}px)`;
  }
}
fx.define('sakuga-field', SakugaField);
})();
