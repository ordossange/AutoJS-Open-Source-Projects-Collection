// Sakuga Popover: a panel that springs out of its trigger like a speech bubble (its tail points at the trigger), turning as it grows,
// with puffs either side, wedges at the corner and a hollow フワッ. It leaves by shrinking back into the trigger.
// Click the trigger to open or close. Focus moves into the panel; Escape closes it and puts focus back on the trigger; a click outside
// or tabbing out closes it. It lives in the top layer, flips to the other side when there is no room and shifts to stay on screen.
//   <sakuga-popover side="bottom" align="center" label="Dimensions">
//     <sakuga-button slot="trigger" variant="secondary">Open</sakuga-button>  ...content...  </sakuga-popover>
// el.show(), el.hide(), el.open. Fires open and close. <sakuga-hover-card> is built on it.
(() => { const fx = window.SakugaFX; if (!fx?.ov) return console.warn('load /sakuga/sakuga.js and /sakuga/plus/_pos.js first');
const { Spring, later, esc, puff, ticks, sfx, hollow } = fx, { place, lift, word, focusables } = fx.ov;

class SakugaPopover extends fx.Base {
  static observedAttributes = ['open'];
  static css = `
    :host { display: inline-block; }
    .pop { position: fixed; inset: auto; margin: 0; width: max-content; max-width: min(var(--sk-pop-width, 300px), calc(100vw - 16px)); padding: 14px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 14px;
      background: var(--sk-card); box-shadow: var(--sk-sh); color: var(--sk-ink); font: 500 15px/1.4 -apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif; overflow: visible; outline: none; transform: scale(0); will-change: transform; }
    .tail { position: absolute; width: 16px; height: 16px; background: var(--sk-card); border: solid var(--sk-ink); border-width: var(--sk-bw) 0 0 var(--sk-bw); border-radius: 3px 0 0 0; pointer-events: none; }
    .pop[data-side=bottom] .tail { top: calc(var(--sk-bw) / -2 - 8px); left: calc(var(--tx) - 8px); rotate: 45deg; }
    .pop[data-side=top] .tail { bottom: calc(var(--sk-bw) / -2 - 8px); left: calc(var(--tx) - 8px); rotate: 225deg; }
    .pop[data-side=right] .tail { left: calc(var(--sk-bw) / -2 - 8px); top: calc(var(--ty) - 8px); rotate: -45deg; }
    .pop[data-side=left] .tail { right: calc(var(--sk-bw) / -2 - 8px); top: calc(var(--ty) - 8px); rotate: 135deg; }`;
  static role = 'dialog';
  static word = ['fuwa', 'pon'];
  get open() { return this.state === 1; }
  set open(v) { v ? this.show() : this.hide(); }
  attributeChangedCallback(_, __, v) { if (this.pop) v === null ? this.hide() : this.show(); }
  render() { return `<slot name="trigger"></slot><div class="pop" part="panel" popover="manual" role="${this.constructor.role}" tabindex="-1" aria-label="${esc(this.getAttribute('label') || 'Popover')}"><span class="tail" aria-hidden="true"></span><slot></slot></div>`; }
  get anchor() { return this.$('slot[name=trigger]').assignedElements()[0] || this; }
  setup() {
    this.pop = this.$('.pop'); this.s = new Spring(0, 460, 15); this.state = 0;
    this.outside = (e) => { if (!e.composedPath().includes(this)) this.hide(); };
    this.addEventListener('keydown', (e) => { if (e.key === 'Escape' && this.state === 1) { e.stopPropagation(); this.hide(); this.anchor.focus(); } });
    this.bind(); this.$('slot[name=trigger]').addEventListener('slotchange', () => this.aria(false));
    if (this.hasAttribute('open')) later(0, () => this.show());
  }
  bind() {   // how the trigger works: a click toggles, focus goes in, tabbing out closes
    this.$('slot[name=trigger]').addEventListener('click', () => (this.state === 1 ? this.hide() : this.show()));
    this.addEventListener('focusout', (e) => { const t = e.relatedTarget; if (this.state === 1 && t && !this.contains(t) && !this.root.contains(t)) this.hide(); });
  }
  aria(on) { const a = this.anchor; if (a === this) return; a.setAttribute('aria-expanded', String(on)); a.setAttribute('aria-haspopup', 'dialog'); }
  show() {
    if (this.state === 1 || !this.pop) return; this.state = 1; if (!this.pop.matches(':popover-open')) this.pop.showPopover(); lift(); this.toggleAttribute('open', true); this.aria(true);
    this.placeIt(); const s = this.s; s.x = fx.calm ? 1 : 0; s.v = 0; s.to = 1; s.d = 15; this.focusIn();
    document.addEventListener('pointerdown', this.outside, true); this.beat(); this.emit('open');
  }
  focusIn() { (this.querySelector('[autofocus]') || focusables(this).find((el) => !el.closest('[slot=trigger]')) || this.pop).focus({ preventScroll: true }); }
  hide() {
    if (this.state !== 1) return; this.state = 2; this.s.to = 0; this.s.d = 34; this.removeAttribute('open'); this.aria(false);
    document.removeEventListener('pointerdown', this.outside, true); this.emit('close');
  }
  placeIt() {
    const r = place(this.pop, this.anchor, { side: this.getAttribute('side') || 'bottom', align: this.getAttribute('align') || 'center', gap: 15 }), p = this.pop;
    p.dataset.side = r.side; p.style.setProperty('--tx', Math.max(18, Math.min(r.w - 18, r.ax)) + 'px'); p.style.setProperty('--ty', Math.max(18, Math.min(r.h - 18, r.ay)) + 'px');
    p.style.transformOrigin = `${r.ax}px ${r.ay}px`; return r;
  }
  beat() {
    later(110, () => { if (this.state !== 1) return; const r = this.pop.getBoundingClientRect(), x = r.left + scrollX, y = r.top + scrollY, w = r.width, h = r.height, [wd, alt] = this.constructor.word;
      puff(x - 8, y + h * 0.3, { size: 8, n: 4, vx: -14, vy: -10, life: 0.75 }); puff(x + w + 8, y + h * 0.65, { size: 8, n: 4, vx: 14, vy: -6, life: 0.75 }); puff(x - 2, y + h * 0.8, { size: 5, n: 3, vx: -10, life: 0.6 });
      ticks(x + w - 4, y - 4, { dir: -1.0, n: 3, r: 5, len: 16, fan: 0.36, life: 0.5 }); sfx(word(wd, alt), x + w * 0.62, this.pop.dataset.side === 'bottom' ? y + h + 30 : y - 30, { size: 92, rot: -0.1, life: 0.8, ...hollow() }); });
  }
  frame(dt) {
    if (!this.state) return; this.placeIt(); const y = Math.max(0, this.s.step(dt));
    this.pop.style.transform = `scale(${y}) rotate(${(1 - y) * -10}deg)`;
    if (this.state === 2 && (y < 0.02 || fx.calm)) { this.state = 0; this.pop.hidePopover(); }
  }
}
fx.define('sakuga-popover', SakugaPopover);
})();
