// Sakuga Hover Card: a preview card for a link or name. Rest the pointer on the trigger (or focus it) and after a moment the card
// springs out of it like a speech bubble, with puffs, wedges and a hollow ニュッ; move off both and it shrinks back after a short delay.
// It does not take focus; Escape closes it. Built on <sakuga-popover> (same placement and flipping). Needs popover.js.
//   <sakuga-hover-card open-delay="500" close-delay="250"><a slot="trigger" href="/u/mika">@mika</a> ...card content... </sakuga-hover-card>
(() => { const fx = window.SakugaFX, P = customElements.get('sakuga-popover'); if (!P) return console.warn('load /sakuga/plus/popover.js first');
const { later } = fx;

class SakugaHoverCard extends P {
  static role = 'group';
  static word = ['nyu', 'pon'];
  static css = P.css + `.pop { width: min(var(--sk-pop-width, 300px), calc(100vw - 16px)); }`;
  bind() {
    this.tok = 0; const t = this.$('slot[name=trigger]');
    const wait = (on) => { const n = ++this.tok, ms = +(this.getAttribute(on ? 'open-delay' : 'close-delay') ?? (on ? 500 : 250)); later(ms, () => { if (n === this.tok) on ? this.show() : this.hide(); }); };
    for (const el of [t, this.pop]) { el.addEventListener('pointerenter', (e) => { if (e.pointerType === 'mouse') this.state === 1 ? ++this.tok : wait(true); }); el.addEventListener('pointerleave', (e) => { if (e.pointerType === 'mouse') wait(false); }); }
    t.addEventListener('focusin', () => wait(true)); t.addEventListener('focusout', () => wait(false));
  }
  aria() {}
  focusIn() {}
}
fx.define('sakuga-hover-card', SakugaHoverCard);
})();
