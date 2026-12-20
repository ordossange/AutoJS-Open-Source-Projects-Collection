// Sakuga Collapsible: a header button that opens a panel under it. Plain at rest.
// Open: the panel drops open on a spring and overshoots a little, the content rides down a beat behind it, the chevron spins past
// half a turn and settles back, and a small hollow フワッ floats off it with a puff. Close: it springs shut and the chevron spins back.
// Used alone it is a card; inside <sakuga-accordion> it is one row.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, sfx, ticks, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const CHEV = () => icon('chevron-down', { size: 16 }, '<svg viewBox="0 0 16 16" aria-hidden="true"><path d="M3.5 6l4.5 4.5L12.5 6"/></svg>');

class SakugaCollapsible extends fx.Base {
  static delegates = true;
  static observedAttributes = ['open', 'label'];
  static css = `
    :host { display: block; }
    .box { border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); }
    :host([grouped]) .box { border: 0; border-radius: 0; background: none; box-shadow: none; }
    .head { display: flex; width: 100%; align-items: center; gap: 12px; padding: 14px 16px; border: 0; border-radius: inherit; background: none; text-align: left; font: italic 800 17px/1.25 ${DISP}; letter-spacing: -.01em; cursor: pointer; }
    .head:hover .t { text-decoration: underline 2.5px var(--sk-soft); text-underline-offset: 5px; }
    .head:focus-visible { outline-offset: -4px; }
    .t { flex: 1; min-width: 0; }
    .chev { flex: none; display: grid; place-items: center; width: 28px; height: 28px; border: 2.4px solid var(--sk-ink); border-radius: 50%; background: var(--sk-card); will-change: transform; }
    :host([open]) .chev { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); }
    .chev { color: var(--sk-ink); } .chev svg:not(.sk-icon) { width: 14px; height: 14px; fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; }
    .panel { overflow: hidden; }
    .in { padding: 0 16px 16px; color: var(--sk-ink); }`;
  get open() { return !!this.isOpen; }
  set open(v) { this.toggle(!!v, true); }
  attributeChangedCallback(n, _, v) { if (!this.ready) return; if (n === 'label') this.$('.t slot').textContent = v || ''; else if ((v !== null) !== this.isOpen) this.toggle(v !== null, true); }
  render() {
    const open = this.hasAttribute('open');
    return `<div class="box" part="box"><button class="head" id="b" type="button" part="trigger" aria-expanded="${open}" aria-controls="p"><span class="t"><slot name="label">${esc(this.getAttribute('label') || 'Details')}</slot></span><span class="chev" part="chevron">${CHEV()}</span></button>`
      + `<div class="panel" id="p" role="region" aria-labelledby="b" part="panel"${open ? '' : ' hidden style="height:0px"'}><div class="in"><slot></slot></div></div></div>`;
  }
  setup() {
    this.btn = this.$('.head'); this.panel = this.$('.panel'); this.in = this.$('.in'); this.chev = this.$('.chev');
    this.isOpen = this.hasAttribute('open'); this.h = new Spring(0, 240, 19); this.rot = new Spring(this.isOpen ? 180 : 0, 260, 11); this.dy = new Spring(0, 170, 13); this.moving = false;
    this.btn.addEventListener('click', () => this.toggle());
  }
  // open or close. quiet: no effects (from code or the open attribute)
  toggle(open = !this.isOpen, quiet = false) {
    if (open === this.isOpen || !this.btn) return;
    this.isOpen = open; this.toggleAttribute('open', open); this.btn.setAttribute('aria-expanded', open);
    const p = this.panel; this.h.x = p.hidden ? 0 : p.offsetHeight; p.hidden = false; this.h.to = open ? this.in.offsetHeight : 0; this.rot.to = open ? 180 : 0; this.moving = true;
    if (quiet) { this.h.x = this.h.to; this.rot.x = this.rot.to; }
    else if (open) {
      this.dy.x = -18; this.rot.v += 500; const c = at(this.chev);
      puff(c.x + 4, c.y - 10, { size: 7, n: 3, vy: -26, life: 0.6 }); ticks(c.x, c.y, { dir: -Math.PI / 2, n: 3, r: 18, len: 9, life: 0.4 });
      sfx(fx.WORDS.fuwa ? 'fuwa' : 'pon', c.x - 34, c.y - 46, { size: 74, rot: -0.1, life: 0.8, ...hollow() });
    }
    this.emit('toggle', { open });
  }
  frame(dt) {
    if (this.moving) {
      const H = this.h.step(dt); this.panel.style.height = Math.max(0, H) + 'px';
      if (Math.abs(H - this.h.to) < 0.5 && Math.abs(this.h.v) < 8) { this.moving = false; this.panel.style.height = this.isOpen ? '' : '0px'; this.panel.hidden = !this.isOpen; }
    }
    const r = this.rot, a = r.step(dt), y = this.dy.step(dt);
    const t = Math.abs(a - r.to) > 0.05 || Math.abs(r.v) > 0.05 ? `rotate(${a.toFixed(1)}deg) scale(${(1 + Math.min(0.25, Math.abs(r.v) / 4000)).toFixed(3)})` : r.to ? 'rotate(180deg)' : '';
    if (t !== this.lastT) this.chev.style.transform = this.lastT = t;
    this.in.style.transform = Math.abs(y) < 0.05 && Math.abs(this.dy.v) < 0.05 ? '' : `translateY(${y}px)`;
  }
}
fx.define('sakuga-collapsible', SakugaCollapsible);
})();
