// Sakuga Dialog: a modal dialog. Open it and the panel springs up out of a flat squash while focus lines (集中線) shoot in at it,
// バン lands on its corner with wedges, and two puffs roll off its feet. Close it and it shrinks away turning, with a puff and a hollow ヒュー.
// Underneath it is a real <dialog> opened with showModal(): the page behind is inert, Tab stays inside, Escape and a click on the
// backdrop close it, and focus goes back to whatever opened it. (ヒュー only plays on a dismissal; an action button has its own beat.) <sakuga-sheet>, <sakuga-drawer>, <sakuga-alert-dialog> and
// <sakuga-command> are built on it.
//   <sakuga-dialog heading="Edit profile" description="Make changes here.">
//     <sakuga-button slot="trigger">Edit profile</sakuga-button>  ...content...  <sakuga-button slot="footer" data-close="save">Save</sakuga-button>
//   </sakuga-dialog>
// Anything inside with data-close closes it; its value becomes el.returnValue. Fires open, and close with detail.value.
(() => { const fx = window.SakugaFX; if (!fx?.ov) return console.warn('load /sakuga/sakuga.js and /sakuga/plus/_pos.js first');
const { Spring, later, esc, puff, ticks, lines, sfx, hollow } = fx, { lift, box, word, icon, focusables, tabbables } = fx.ov;
const FONT = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaDialog extends fx.Base {
  static observedAttributes = ['open'];
  static role = 'dialog';
  static css = `
    dialog { position: fixed; inset: 0; width: 100%; height: 100%; max-width: none; max-height: none; margin: 0; padding: 16px; border: 0; overflow: auto; color: var(--sk-ink);
      background: color-mix(in srgb, var(--sk-card, #fff) 60%, transparent) radial-gradient(circle, color-mix(in srgb, var(--sk-ink, #1d1a4a) 22%, transparent) 1.2px, transparent 1.6px) 0 0 / 7px 7px; overscroll-behavior: contain; }
    dialog[open] { display: grid; place-items: center; } dialog::backdrop { background: none; }
    .panel { position: relative; width: min(var(--sk-dialog-width, 440px), 100%); padding: 22px 22px 20px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); outline: none; will-change: transform; }
    h2 { margin: 0 40px 4px 0; font: italic 800 22px/1.15 ${FONT}; letter-spacing: -.01em; }
    .desc { margin: 0 0 14px; color: var(--sk-dim); } .desc[hidden], .foot[hidden] { display: none; }
    .foot { display: flex; flex-wrap: wrap; justify-content: flex-end; gap: 14px; margin-top: 20px; }
    .x { position: absolute; top: 12px; right: 12px; display: grid; place-items: center; width: 34px; height: 34px; padding: 0; border: 2.4px solid var(--sk-ink); border-radius: 50%; background: var(--sk-card); font-weight: 900; font-size: 14px; cursor: pointer; }
    .btn { padding: 11px 22px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); font: italic 800 17px/1.1 ${FONT}; cursor: pointer; touch-action: manipulation; will-change: transform; }
    .btn.pri { background: var(--sk-ink); color: var(--sk-card); } .btn.bad { background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); }`;

  get open() { return this.state === 1; }
  set open(v) { v ? this.show() : this.close(); }
  get dismissable() { return !this.hasAttribute('no-dismiss'); }
  attributeChangedCallback(_, __, v) { if (this.dlg) v === null ? this.close() : this.show(); }
  a(n, d = '') { return esc(this.getAttribute(n) ?? d); }
  render() { return `<slot name="trigger"></slot><dialog part="backdrop" role="${this.constructor.role}" aria-labelledby="t" aria-describedby="d"><div class="panel" part="panel" tabindex="-1">${this.inner()}</div></dialog>`; }
  head() { return `<h2 id="t" part="title"><slot name="title">${this.a('heading')}</slot></h2><p id="d" class="desc" part="description"><slot name="description">${this.a('description')}</slot></p>`; }
  inner() { return `${this.head()}<div class="body" part="body"><slot></slot></div><div class="foot" part="footer"><slot name="footer"></slot></div><button class="x" type="button" part="close" aria-label="Close" data-close="">${icon('close', '✕', { size: 16, tone: 'line' })}</button>`; }
  setup() {
    const d = this.dlg = this.$('dialog'); this.panel = this.$('.panel'); this.s = new Spring(0, 380, 15); this.state = 0; this.returnValue = '';
    this.$('.desc').hidden = !this.getAttribute('description') && !this.querySelector(':scope > [slot=description]');
    const f = this.$('.foot'); if (f) f.hidden = !f.querySelector('button') && !this.querySelector(':scope > [slot=footer]');
    this.$('slot[name=trigger]').addEventListener('click', () => this.show());
    this.root.addEventListener('click', (e) => { const c = this.state === 1 && e.composedPath().find((n) => n.hasAttribute?.('data-close')); if (c && !c.closest('[slot=trigger]')) this.close(c.getAttribute('data-close')); });
    d.addEventListener('pointerdown', (e) => { this.downOut = e.target === d; });
    d.addEventListener('click', (e) => { if (e.target === d && this.downOut && this.dismissable) this.close('dismiss'); });
    d.addEventListener('cancel', (e) => { if (e.cancelable) e.preventDefault(); this.close('cancel'); });
    d.addEventListener('close', () => this.finish());
    this.panel.addEventListener('keydown', (e) => {   // Tab wraps round inside the panel instead of leaving for the browser's own UI
      if (e.key !== 'Tab') return; const l = tabbables(this.panel), i = l.findIndex((x) => x.matches(':focus-within'));
      if (l.length && (e.shiftKey ? i <= 0 : i === l.length - 1)) { e.preventDefault(); l[e.shiftKey ? l.length - 1 : 0].focus(); }
    });
    if (this.hasAttribute('open')) later(0, () => this.show());
  }
  show() {
    if (this.state === 1 || !this.dlg) return; if (!this.state) this.back = document.activeElement; this.state = 1; this.returnValue = '';
    if (!this.dlg.open) this.dlg.showModal(); this.toggleAttribute('open', true); lift();
    (this.querySelector('[autofocus]') || this.first() || this.panel).focus({ preventScroll: true });
    this.enter(); this.emit('open');
  }
  first() { return focusables(this).find((el) => !el.closest('[slot=trigger]')); }
  close(value = '') {
    if (this.state !== 1) return; this.state = 2; this.returnValue = value; this.removeAttribute('open');
    if (!this.dlg.open || fx.calm) return this.dlg.open ? this.dlg.close() : this.finish();
    this.leave(value);
  }
  finish() {   // the <dialog> has closed, however it happened
    if (!this.state) return; this.state = 0; this.removeAttribute('open'); this.panel.style.transform = '';
    this.back?.focus?.({ preventScroll: true });
    this.emit('close', { value: this.returnValue });
  }
  // the beats. Subclasses replace enter/leave/pose.
  enter() {
    const s = this.s; s.k = 380; s.d = 15; s.to = 1; s.v = 0; s.x = fx.calm ? 1 : 0.12; const c = box(this.panel), id = this.state;
    if (fx.focus) fx.focus(c.x, c.y, { r: Math.hypot(c.w, c.h) * 0.62, n: 44, life: 0.45 });
    else for (let i = 0; i < 8; i++) { const a = i * Math.PI / 4 + 0.4; lines(c.x + Math.cos(a) * c.w * 0.6, c.y + Math.sin(a) * c.h * 0.66, { n: 2, dir: a, len: 34, spread: 10, life: 0.35 }); }
    later(90, () => { if (this.state !== id) return; sfx(word('ban', 'pon'), c.x - c.w / 2 + 50, c.y - c.h / 2 - 22, { size: 120, rot: -0.16, life: 0.9 }); ticks(c.x + c.w / 2 - 4, c.y - c.h / 2 - 4, { dir: -0.9, n: 3, r: 5, len: 17, fan: 0.36, life: 0.5 }); });
    later(150, () => { if (this.state !== id) return; for (const d of [-1, 1]) puff(c.x + d * (c.w / 2 - 12), c.y + c.h / 2 + 4, { size: 10, n: 4, vx: d * 26, vy: -6, life: 0.75 }); });
  }
  shrink() { const s = this.s; s.to = 0; s.k = 520; s.d = 30; const c = box(this.panel); puff(c.x, c.y + c.h / 4, { size: 12, n: 5, life: 0.55 }); return c; }
  leave(v) { const c = this.shrink(); if (!v || v === 'cancel' || v === 'dismiss') sfx(word('hyuu', 'shu'), c.x + c.w / 4, c.y - c.h / 2, { size: 84, rot: -0.1, life: 0.7, ...hollow() }); }
  pose(dt) {
    const s = this.s, y = Math.max(0, s.step(dt)), p = this.panel;
    if (this.state === 2) { p.style.transform = `scale(${y}) rotate(${(1 - y) * 14}deg)`; if (y < 0.04) this.dlg.close(); return; }
    p.style.transform = Math.abs(y - 1) < 0.001 && Math.abs(s.v) < 0.01 ? '' : `scale(${1 + (1 - y) * 0.6}, ${y})`;
  }
  frame(dt) { if (this.state) this.pose(dt); }
}
fx.define('sakuga-dialog', SakugaDialog);
})();
