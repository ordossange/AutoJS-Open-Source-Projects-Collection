// Sakuga Drawer: a bottom sheet with a grab handle. It comes up like <sakuga-sheet side="bottom"> (spring, streaks, サッ on landing).
// Drag the handle or the title down: the panel follows the finger on a stiff spring and stretches with its speed; above the top it
// resists. Let go past a third of its height, or flick it down, and it carries on off the bottom with that speed and speed lines;
// otherwise it springs back up with a puff and wobble marks. Tap the handle (it is a real button) to close it.
// Same API as <sakuga-dialog>. Needs dialog.js and sheet.js.
//   <sakuga-drawer heading="Move goal" description="Set your daily target."><sakuga-button slot="trigger">Open drawer</sakuga-button> ... </sakuga-drawer>
(() => { const fx = window.SakugaFX, S = customElements.get('sakuga-sheet'); if (!S) return console.warn('load /sakuga/plus/sheet.js first');
const { puff, wob, lines } = fx, { box } = fx.ov;

class SakugaDrawer extends S {
  static css = S.css + `
    .panel { padding-top: 10px; max-height: 88vh; }
    .grab { margin: 0 -22px 0; padding: 0 22px 4px; touch-action: none; cursor: grab; user-select: none; -webkit-user-select: none; }
    .handle { display: block; width: 76px; height: 22px; margin: 0 auto 8px; padding: 0; border: 0; background: none; cursor: grab; }
    .handle::before { content: ""; display: block; width: 56px; height: 8px; margin: 0 auto; border: 2.4px solid var(--sk-ink); border-radius: 8px; background: var(--sk-soft); }
    :host([side=bottom]) .panel { margin: 0 auto; width: min(var(--sk-drawer-width, 560px), 100%); border-width: var(--sk-bw) var(--sk-bw) 0; }`;
  render() { this.setAttribute('side', 'bottom'); return super.render(); }
  get side() { return 'bottom'; }
  inner() { return `<div class="grab"><button class="handle" type="button" part="handle" aria-label="Close"></button>${this.head()}</div><div class="body" part="body"><slot></slot></div><div class="foot" part="footer"><slot name="footer"></slot></div>`; }
  setup() {
    super.setup(); const g = this.$('.grab'), h = this.$('.handle'); this.moved = false;
    g.addEventListener('pointerdown', (e) => { if (this.state !== 1 || e.button > 0) return; this.drag = { y0: e.clientY, o0: this.o.x, ly: e.clientY, lt: performance.now(), vy: 0 }; this.moved = false; this.o.k = 1400; this.o.d = 60; });
    g.addEventListener('pointermove', (e) => { const d = this.drag; if (!d) return; let off = d.o0 + e.clientY - d.y0; if (off < 0) off = -Math.sqrt(-off) * 3;   // resists above the top
      if (!this.moved && Math.abs(e.clientY - d.y0) > 5) { this.moved = true; try { g.setPointerCapture(e.pointerId); } catch {} } const t = performance.now(), dt = Math.max(1, t - d.lt); d.vy = d.vy * 0.4 + (e.clientY - d.ly) / dt * 600; d.ly = e.clientY; d.lt = t; this.o.to = off; });
    const end = () => { const d = this.drag; if (!d) return; this.drag = null; if (performance.now() - d.lt > 90) d.vy = 0;
      if (this.moved && (this.o.to > this.size * 0.33 || d.vy > 500)) { this.o.v = Math.max(this.o.v, d.vy); this.close('dismiss'); return; }
      this.o.to = 0; this.o.k = 300; this.o.d = 17; if (this.moved) { const c = box(this.panel), y = c.y - c.h / 2; puff(c.x - c.w / 2 + 30, y - 4, { size: 8, n: 4, vx: -18, vy: -10, life: 0.6 }); puff(c.x + c.w / 2 - 30, y - 4, { size: 8, n: 4, vx: 18, vy: -10, life: 0.6 }); wob(c.x - 54, y + 16, { dir: -1, r: 10 }); wob(c.x + 54, y + 16, { dir: 1, r: 10 }); } };
    g.addEventListener('pointerup', end); g.addEventListener('pointercancel', end);
    h.addEventListener('click', () => { if (!this.moved) this.close('dismiss'); this.moved = false; });
  }
  shrink() { const keep = this.o.v; super.shrink(); if (keep > 0) { this.o.v = keep; this.o.d = 18; } }
  pose(dt) { super.pose(dt); if (this.state === 2 && this.o.v > 900 && Math.random() < 0.6) { const c = box(this.panel); lines(c.x + (Math.random() - 0.5) * c.w * 0.8, c.y - c.h / 2, { n: 1, dir: -Math.PI / 2, len: 70, spread: 2, life: 0.2 }); } }
}
fx.define('sakuga-drawer', SakugaDrawer);
})();
