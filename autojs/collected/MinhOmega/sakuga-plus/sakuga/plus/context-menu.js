// Sakuga Context Menu: right-click (or long-press on touch, or the menu key / Shift+F10 when the area has focus) and a menu pops out
// of the pointer, squashed then stretched, with its items popping in down the list; choosing one gives ポチッ and wedges.
// Whatever you put inside is the area; the items go in a <menu> child, written like the dropdown menu's (see _menu.js).
//   <sakuga-context-menu><div class="box">Right-click here</div>
//     <menu><option shortcut="⌘[">Back</option><option disabled>Forward</option><hr><option type="checkbox" checked>Show bookmarks</option></menu>
//   </sakuga-context-menu>
// Fires select ({ value, label, type, checked }), open, close.
(() => { const fx = window.SakugaFX; if (!fx?.ov?.Menu) return console.warn('load /sakuga/plus/_pos.js and _menu.js first');
const { later } = fx, { Menu } = fx.ov;

class SakugaContextMenu extends fx.Base {
  static fromChildren = true;
  static css = fx.ov.menuCss + `
    :host { display: block; } ::slotted(menu) { display: none !important; }
    .area { display: block; outline: none; border-radius: var(--sk-r); -webkit-touch-callout: none; -webkit-user-select: none; user-select: none; }
    .area:focus-visible { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }`;
  get open() { return this.menu?.state === 1; }
  render() { return `<div class="area" part="area" tabindex="0" aria-haspopup="menu" aria-label="${fx.esc(this.getAttribute('label') || 'Context menu area. Press Shift+F10 for options')}"><slot></slot></div>`; }
  setup() {
    const a = this.area = this.$('.area'), src = this.querySelector(':scope > menu') || document.createElement('menu');
    this.menu = new Menu(this, src, { onClose: (refocus) => { if (refocus) a.focus(); this.emit('close'); } });
    const openAt = (x, y, kb) => { this.menu.close(false); this.menu.state = 0; this.menu.open({ x, y }, { gap: 2, focus: kb ? 'first' : 'menu' }); this.emit('open'); };
    a.addEventListener('contextmenu', (e) => {
      e.preventDefault(); if (performance.now() - (this.lp || 0) < 900) return;   // a long-press already opened it
      const kb = performance.now() - (this.pdt || 0) > 1500, r = a.getBoundingClientRect();   // no press just before: the menu key or Shift+F10
      openAt(kb ? r.left + 16 : e.clientX, kb ? r.top + 16 : e.clientY, kb);
    });
    a.addEventListener('pointerdown', (e) => {   // long-press for touch screens that do not send contextmenu
      this.pdt = performance.now(); if (e.pointerType !== 'touch') return; const n = this.press = { x: e.clientX, y: e.clientY };
      later(520, () => { if (this.press === n) { this.press = null; this.lp = performance.now(); openAt(n.x, n.y, false); } });
    });
    a.addEventListener('pointermove', (e) => { const p = this.press; if (p && Math.hypot(e.clientX - p.x, e.clientY - p.y) > 10) this.press = null; });
    for (const ev of ['pointerup', 'pointercancel']) a.addEventListener(ev, () => { this.press = null; });
  }
  frame(dt) { this.menu.step(dt); }
}
fx.define('sakuga-context-menu', SakugaContextMenu);
})();
