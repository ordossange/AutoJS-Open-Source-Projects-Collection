// Sakuga Alert Dialog: a dialog that has to be answered: Cancel or Confirm. No backdrop dismiss; Escape cancels; focus starts on Cancel.
// Opens like <sakuga-dialog> (squash, focus lines, バン). variant="destructive" opens with a jolt instead: the panel is knocked sideways
// and rattles, electric bolts crackle off both sides, shock lines jump over it and ガーン drops on its corner.
// Confirm: the button squashes, wedges fly off it and ポチッ lands as the panel shrinks away.
//   <sakuga-alert-dialog heading="Delete this post?" description="This can't be undone." confirm="Delete" variant="destructive">
//     <sakuga-button slot="trigger" variant="secondary">Delete</sakuga-button></sakuga-alert-dialog>
// Fires confirm or cancel, then close (detail.value is "confirm" or "cancel"). Needs dialog.js loaded first.
(() => { const fx = window.SakugaFX, D = customElements.get('sakuga-dialog'); if (!D) return console.warn('load /sakuga/plus/dialog.js first');
const { Spring, later, squashy, ticks, sfx, lines } = fx, { box, word } = fx.ov;

class SakugaAlertDialog extends D {
  static role = 'alertdialog';
  get dismissable() { return false; }
  get bad() { return this.getAttribute('variant') === 'destructive'; }
  inner() { return `${this.head()}<div class="body" part="body"><slot></slot></div><div class="foot" part="footer"><button class="btn" type="button" part="cancel" data-close="cancel">${this.a('cancel', 'Cancel')}</button><button class="btn ${this.bad ? 'bad' : 'pri'}" type="button" part="confirm" data-close="confirm">${this.a('confirm', 'Continue')}</button></div>`; }
  setup() { super.setup(); this.btns = this.$$('.btn'); this.sq = this.btns.map((b) => squashy(b, { low: 0.74, wide: 0.32 })); this.shk = new Spring(0, 1100, 9); }
  first() { return this.btns[0]; }
  enter() {
    if (!this.bad) return super.enter();
    const s = this.s, c = box(this.panel), id = this.state; s.k = 600; s.d = 20; s.to = 1; s.v = 0; s.x = fx.calm ? 1 : 0.55; this.shk.x = fx.calm ? 0 : -22; this.shk.v = 0;
    for (const d of [-1, 1]) fx.zigzag ? fx.zigzag(c.x + d * (c.w / 2 + 8), c.y - 10, { ang: d > 0 ? -0.35 : Math.PI + 0.35, len: 70, segs: 5, w: 5 }) : lines(c.x + d * c.w / 2, c.y, { n: 4, dir: d > 0 ? 0 : Math.PI, len: 40, spread: 30 });
    fx.emanata?.(c.x, c.y - c.h / 2 + 10, { r: 26, n: 7, len: 18 });
    later(60, () => { if (this.state !== id) return; sfx(word('gaan', 'don'), c.x - c.w / 2 + 64, c.y - c.h / 2 - 20, { size: 150, rot: -0.12, life: 1 }); });
  }
  close(v = '') {
    if (this.state !== 1) return; if (v !== 'confirm') v = 'cancel'; this.emit(v); super.close(v);
  }
  leave(v) {
    if (v !== 'confirm') return super.leave(v);
    const b = this.btns[1], q = box(b), i = this.sq[1]; i.s.x = 0.7; i.s.v = 6; this.shrink();
    ticks(q.x, q.y - q.h / 2 - 6, { dir: -Math.PI / 2, n: 3, r: 6, len: 16, fan: 0.5 }); sfx(word('pochi', 'kachi'), q.x, q.y - q.h / 2 - 40, { size: 96, rot: -0.1, life: 0.8 });
  }
  pose(dt) {
    super.pose(dt); for (const q of this.sq) q.step(dt);
    const x = this.shk.step(dt); this.panel.style.translate = Math.abs(x) < 0.1 && Math.abs(this.shk.v) < 1 ? '' : `${x.toFixed(2)}px 0`;
  }
}
fx.define('sakuga-alert-dialog', SakugaAlertDialog);
})();
