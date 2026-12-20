// Sakuga Sheet: a modal side panel (side="right" | "left" | "top" | "bottom"). It is flung in from its edge on a spring, stretched along
// the way it moves while it is fast; it lands with サッ, wedges, a blast of speed lines and dust shoved out ahead of it and
// wobble marks, then settles. Closing slides it back out with speed lines.
// It is a <sakuga-dialog> (same slots, data-close, Escape, backdrop click, focus trap and restore, open/close events). Needs dialog.js.
//   <sakuga-sheet side="right" heading="Filters"><sakuga-button slot="trigger">Filters</sakuga-button> ... </sakuga-sheet>
(() => { const fx = window.SakugaFX, D = customElements.get('sakuga-dialog'); if (!D) return console.warn('load /sakuga/plus/dialog.js first');
const { Spring, rnd, later, puff, ticks, lines, wob, sfx } = fx, { word } = fx.ov;
const SIGN = { right: 1, left: -1, bottom: 1, top: -1 };

class SakugaSheet extends D {
  static css = D.css + `
    dialog { padding: 0; overflow: hidden; } dialog[open] { place-items: stretch end; }
    :host([side=left]) dialog[open] { place-items: stretch start; } :host([side=top]) dialog[open] { place-items: start stretch; } :host([side=bottom]) dialog[open] { place-items: end stretch; }
    .panel { width: min(var(--sk-sheet-size, 380px), calc(100vw - 36px)); height: 100%; overflow: auto; border-width: 0 0 0 var(--sk-bw); border-radius: var(--sk-r) 0 0 var(--sk-r); box-shadow: -6px 7px 0 var(--sk-soft); transform-origin: 100% 50%; }
    :host([side=left]) .panel { border-width: 0 var(--sk-bw) 0 0; border-radius: 0 var(--sk-r) var(--sk-r) 0; box-shadow: var(--sk-sh); transform-origin: 0 50%; }
    :host([side=top]) .panel, :host([side=bottom]) .panel { width: 100%; height: auto; max-height: 85vh; }
    :host([side=top]) .panel { border-width: 0 0 var(--sk-bw); border-radius: 0 0 var(--sk-r) var(--sk-r); box-shadow: var(--sk-sh); transform-origin: 50% 0; }
    :host([side=bottom]) .panel { border-width: var(--sk-bw) 0 0; border-radius: var(--sk-r) var(--sk-r) 0 0; box-shadow: 6px -7px 0 var(--sk-soft); transform-origin: 50% 100%; }`;
  get side() { const s = this.getAttribute('side'); return SIGN[s] ? s : 'right'; }
  get vert() { return this.side === 'top' || this.side === 'bottom'; }
  setup() { super.setup(); this.o = new Spring(0, 240, 21); }
  // where the panel's inner (leading) edge is, in page coordinates
  edge() { const r = this.panel.getBoundingClientRect(), sd = this.side, x = scrollX, y = scrollY;
    return sd === 'right' ? { x: r.left + x, y: r.top + y + r.height / 2, len: r.height } : sd === 'left' ? { x: r.right + x, y: r.top + y + r.height / 2, len: r.height }
      : sd === 'bottom' ? { x: r.left + x + r.width / 2, y: r.top + y, len: r.width } : { x: r.left + x + r.width / 2, y: r.bottom + y, len: r.width }; }
  enter() { const o = this.o; this.size = (this.vert ? this.panel.offsetHeight : this.panel.offsetWidth) + 40; o.k = 240; o.d = 21; o.to = 0; o.v = 0; o.x = fx.calm ? 0 : this.size; this.landing = !fx.calm; }
  shrink() { const o = this.o; o.to = this.size; o.k = 320; o.d = 28; const e = this.edge(), sg = SIGN[this.side], dir = this.vert ? (sg > 0 ? Math.PI / 2 : -Math.PI / 2) : (sg > 0 ? 0 : Math.PI);
    for (let i = 0; i < 2; i++) later(i * 70, () => lines(e.x, e.y, { n: 4, dir: dir + Math.PI, len: 60, spread: Math.min(160, e.len / 3), life: 0.32 })); }
  leave() { this.shrink(); }
  land() {   // the frame it arrives: dust shoved out ahead, wedges, サッ
    const e = this.edge(), sg = SIGN[this.side], v = this.vert, out = v ? (sg > 0 ? -Math.PI / 2 : Math.PI / 2) : (sg > 0 ? Math.PI : 0), ox = Math.cos(out), oy = Math.sin(out);
    for (const u of [-0.32, 0.3]) puff(e.x + (v ? u * e.len : 0) + ox * 8, e.y + (v ? 0 : u * e.len) + oy * 8, { size: rnd(9, 12), n: 4, vx: ox * 40, vy: oy * 40 - 6, life: rnd(0.6, 0.85) });
    lines(e.x + ox * 10, e.y + oy * 10, { n: 7, dir: out, len: 60, spread: Math.min(150, e.len / 3), life: 0.36 });   // the air it shoves ahead
    ticks(e.x + ox * 14 + (v ? 0 : 0), e.y + oy * 14 - (v ? 0 : e.len * 0.22), { dir: out - 0.6 * (v ? 1 : sg), n: 3, r: 4, len: 15, fan: 0.42 });
    if (!v) { wob(e.x + ox * 6, e.y - e.len * 0.12, { dir: ox, r: 12 }); }
    const wx = v ? e.x + e.len * 0.2 : e.x + ox * 80, wy = v ? e.y + oy * 60 : e.y - e.len * 0.28;
    sfx(word('sa', 'shu'), wx, wy, { size: 104, rot: -0.12, life: 0.8 });
  }
  pose(dt) {
    const o = this.o, x = o.step(dt), sg = SIGN[this.side], v = this.vert, st = 1 + Math.min(0.16, Math.abs(o.v) * 0.0003), p = this.panel;
    const still = Math.abs(x) < 0.4 && Math.abs(o.v) < 3 && this.state === 1;
    p.style.transform = still ? '' : v ? `translateY(${x * sg}px) scale(${1 / Math.sqrt(st)}, ${st})` : `translateX(${x * sg}px) scale(${st}, ${1 / Math.sqrt(st)})`;
    if (this.state === 1 && this.landing) {
      if (x < 14) { this.landing = false; this.land(); }
    }
    if (this.state === 2 && x > this.size - 6) this.dlg.close();
  }
}
fx.define('sakuga-sheet', SakugaSheet);
})();
