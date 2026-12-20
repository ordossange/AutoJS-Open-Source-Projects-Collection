// Sakuga Toggle Button: a button that stays pressed. Press it and it squashes flat, lands pressed (filled) with wedges off its corner and a small
// ポチッ; press again and it pops back out with a small puff.
//
// <sakuga-toggle-button name="bold" value="b" label="Bold">B</sakuga-toggle-button>. Read el.pressed. Fires change. With a name, it is sent when pressed.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, esc, squashy, ticks, puff, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);

class SakugaToggleButton extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['pressed', 'label'];
  static css = `
    button { min-width: 46px; height: 46px; padding: 0 14px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); box-shadow: var(--sk-sh); font: italic 800 17px/1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; cursor: pointer; user-select: none; -webkit-user-select: none; touch-action: manipulation; will-change: transform; }
    button[aria-pressed="true"] { background: var(--sk-pri); color: var(--sk-on-pri); box-shadow: 2px 3px 0 var(--sk-soft); }
    button:disabled { opacity: .45; cursor: not-allowed; }
    :host([size="sm"]) button { min-width: 38px; height: 38px; padding: 0 10px; font-size: 15px; }`;
  get pressed() { return this.b ? this.b.getAttribute('aria-pressed') === 'true' : this.hasAttribute('pressed'); }
  set pressed(v) { if (!this.b) return void this.toggleAttribute('pressed', !!v); this.b.setAttribute('aria-pressed', !!v); this.internals.setFormValue(v ? this.value : null); }
  get value() { return this.getAttribute('value') || 'on'; }
  attributeChangedCallback(n, _, v) { if (!this.b) return; if (n === 'pressed') this.pressed = v !== null; else this.b.setAttribute('aria-label', v || ''); }
  formDisabledCallback(d) { if (this.b) this.b.disabled = d; }
  formResetCallback() { this.pressed = this.hasAttribute('pressed'); }
  render() {
    const l = this.getAttribute('label');
    return `<button type="button" part="button" aria-pressed="${this.hasAttribute('pressed')}"${l ? ` aria-label="${esc(l)}"` : ''}${this.matches(':disabled') ? ' disabled' : ''}><slot></slot></button>`;
  }
  setup() {
    const b = this.b = this.$('button'); this.sq = squashy(b, { low: 0.7, wide: 0.35 }); this.pressed = this.pressed;
    b.addEventListener('click', () => {
      this.pressed = !this.pressed; const c = at(b);
      if (this.pressed) { this.sq.s.x = Math.min(this.sq.s.x, 0.72); ticks(c.x + c.w / 2 - 4, c.y - c.h / 2 + 2, { dir: -0.9, n: 3, r: 6, len: 14, fan: 0.4 });
        if (!this.hasAttribute('quiet')) sfx(word('pochi', 'kachi'), c.x + 18, c.y - 50, { size: 70, rot: -0.12, life: 0.7 }); }
      else { this.sq.pop.x = 1.1; puff(c.x, c.y - c.h / 2, { size: 6, n: 3, vy: -14, life: 0.45 }); }
      this.dispatchEvent(new Event('change', { bubbles: true }));
    });
  }
  frame(dt) { this.sq.step(dt); }
}
fx.define('sakuga-toggle-button', SakugaToggleButton);
})();
