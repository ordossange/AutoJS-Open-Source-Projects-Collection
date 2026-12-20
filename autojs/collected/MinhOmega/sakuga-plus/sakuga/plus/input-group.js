// Sakuga Input Group: one box around a text field with addons before and after it (a unit, a protocol, an icon, a button). The field inside
// loses its own border so the group reads as one control; a sakuga-input inside still throws its dust. Plain at rest; the box gives a
// little when the field takes focus.
//
// <sakuga-input-group><span slot="prefix">https://</span><input name="site" placeholder="shop.vn"><button slot="suffix">Go</button></sakuga-input-group>
// Works with a native <input> or a <sakuga-input>/<sakuga-number>-like control in the default slot. It holds no value itself.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring } = fx;

class SakugaInputGroup extends fx.Base {
  static css = `
    :host { width: var(--sk-group-width, 320px); max-width: 100%; }
    .grp { display: flex; align-items: stretch; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); overflow: hidden; will-change: transform; }
    .grp:focus-within { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .mid { display: flex; flex: 1; min-width: 0; }
    ::slotted(*) { flex: none; }
    ::slotted([slot]) { display: flex; align-items: center; padding: 0 13px; background: var(--sk-soft); color: var(--sk-ink); font: italic 800 15px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; white-space: nowrap; }
    ::slotted([slot=prefix]) { border-right: 2.6px solid var(--sk-ink); } ::slotted([slot=suffix]) { border-left: 2.6px solid var(--sk-ink); }
    ::slotted(button) { border-top: 0; border-bottom: 0; cursor: pointer; } ::slotted(button[slot=prefix]) { border-left: 0; } ::slotted(button[slot=suffix]) { border-right: 0; }
    ::slotted(input) { flex: 1; min-width: 0; width: 100%; padding: 13px 14px; border: 0; background: none; color: inherit; font: 600 16px/1.2 -apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif; outline: none; }
    ::slotted(:not([slot]):not(input)) { flex: 1; min-width: 0; --sk-bw: 0px; --sk-sh: none; --sk-input-width: 100%; --sk-r: 0px; }`;
  render() { return `<div class="grp" part="group"><slot name="prefix"></slot><span class="mid"><slot></slot></span><slot name="suffix"></slot></div>`; }
  setup() { this.grp = this.$('.grp'); this.s = new Spring(1, 600, 14); this.addEventListener('focusin', () => { this.s.x = 1.02; }); }
  frame(dt) { const y = this.s.step(dt); this.grp.style.transform = Math.abs(y - 1) < 0.0006 ? '' : `scale(${y})`; }
}
fx.define('sakuga-input-group', SakugaInputGroup);
})();
