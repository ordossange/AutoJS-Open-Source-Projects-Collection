// Sakuga Toggle Group: a row of <sakuga-toggle-button>s that act as one control. type="single" keeps one pressed (pressing another lets the
// last one pop out quietly); type="multiple" lets any set be pressed. One tab stop (roving tabindex, WAI-ARIA toolbar): arrows and Home/End
// move between the toggles, Space/Enter presses. Each toggle does its own reaction.
//
// <sakuga-toggle-group name="align" type="single" label="Align"><sakuga-toggle-button value="l">L</sakuga-toggle-button>...</sakuga-toggle-group>
// Read el.value: a string (single) or an array (multiple). Fires change. With a name, it is sent with its form (one entry per pressed toggle).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');

const STR = { label: 'Options', required: 'Pick one.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-toggle-group: strings is not JSON'); return {}; } };
class SakugaToggleGroup extends fx.Base {
  static formAssociated = true;
  static css = `.grp { display: flex; flex-wrap: wrap; gap: 8px; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  static observedAttributes = ['strings', 'label'];
  attributeChangedCallback(n) { if (n === 'strings') this._s = null; this.relabel(); }
  relabel() { const g = this.$('.grp'); if (!g) return; g.setAttribute('aria-label', this.getAttribute('label') || this.t('label')); this.sync(); }
  get multiple() { return this.getAttribute('type') === 'multiple'; }
  get items() { return [...this.querySelectorAll('sakuga-toggle-button')]; }
  get value() { const on = this.items.filter((t) => t.pressed).map((t) => t.value); return this.multiple ? on : on[0] ?? ''; }
  set value(v) { const want = [].concat(v ?? []).map(String); for (const t of this.items) t.pressed = want.includes(t.value); this.sync(); }
  formDisabledCallback(d) { for (const t of this.items) t.toggleAttribute('disabled', d); this.rove(); }
  formResetCallback() { for (const t of this.items) t.pressed = t.hasAttribute('pressed'); this.sync(); }
  render() { return `<div class="grp" role="toolbar" part="group" aria-label="${fx.esc(this.getAttribute('label') || this.t('label'))}"><slot></slot></div>`; }
  sync() {
    const on = this.items.filter((t) => t.pressed), name = this.getAttribute('name'), fd = new FormData();
    if (name) for (const t of on) fd.append(name, t.value);
    this.internals.setFormValue(fd);
    this.internals.setValidity(this.hasAttribute('required') && !on.length ? { valueMissing: true } : {}, this.t('required'), this.items[0]);
  }
  // one tab stop: the given toggle, else the one last focused, else the first pressed, else the first
  rove(cur) {
    const its = this.items.filter((t) => !t.matches(':disabled')); if (cur) this.cur = cur;
    const pick = its.includes(this.cur) ? this.cur : its.find((t) => t.pressed) || its[0];
    for (const t of this.items) if (t.b) t.b.tabIndex = t === pick ? 0 : -1;
  }
  setup() {
    customElements.whenDefined('sakuga-toggle-button').then(() => { this.sync(); this.rove(); });
    this.$('slot').addEventListener('slotchange', () => this.rove());
    this.addEventListener('focusin', (e) => { if (this.items.includes(e.target)) this.rove(e.target); });
    this.addEventListener('change', (e) => {
      if (e.target === this) return; e.stopPropagation();
      if (!this.multiple && e.target.pressed) for (const t of this.items) if (t !== e.target) t.pressed = false;
      this.sync(); this.dispatchEvent(new Event('change', { bubbles: true }));
    });
    this.addEventListener('keydown', (e) => {
      const its = this.items.filter((t) => !t.matches(':disabled')), i = its.indexOf(e.target), n = its.length;
      const to = { ArrowRight: i + 1, ArrowDown: i + 1, ArrowLeft: i - 1, ArrowUp: i - 1, Home: 0, End: n - 1 }[e.key];
      if (to === undefined || i < 0) return; e.preventDefault(); const t = its[(to + n) % n]; this.rove(t); t.focus();
    });
  }
}
fx.define('sakuga-toggle-group', SakugaToggleGroup);
})();
