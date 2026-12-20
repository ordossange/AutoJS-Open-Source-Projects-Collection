// Sakuga Menubar: a row of menus like a desktop app's. The open menu's title turns ink and hops up; its menu pops out squashed and
// stretches, items pop in down the list, and choosing one gives ポチッ and wedges. Once one menu is open, hovering or arrowing to the
// next title swaps menus. Each top-level <menu label> is one menu, written like the dropdown menu's items (see _menu.js).
//   <sakuga-menubar label="Editor"><menu label="File"><option shortcut="⌘N">New</option>...</menu><menu label="Edit">...</menu></sakuga-menubar>
// Keys: Left/Right move along the bar (and swap the open menu), Down/Enter/Space open on the first item, Up on the last; Escape closes.
// Fires select ({ value, label, type, checked, menu }).
(() => { const fx = window.SakugaFX; if (!fx?.ov?.Menu) return console.warn('load /sakuga/plus/_pos.js and _menu.js first');
const { esc, Spring, puff } = fx, { Menu, box } = fx.ov;

class SakugaMenubar extends fx.Base {
  static fromChildren = true;
  static css = fx.ov.menuCss + `
    :host { max-width: 100%; }
    .bar { display: flex; flex-wrap: wrap; gap: 2px; padding: 4px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 13px; background: var(--sk-card); box-shadow: var(--sk-sh); }
    .top { padding: 8px 13px; border: 0; border-radius: 8px; background: none; font: 700 15px/1.2 -apple-system, "Segoe UI", system-ui, sans-serif; cursor: pointer; will-change: transform; }
    .top[aria-expanded=true] { background: var(--sk-ink); color: var(--sk-card); }`;
  render() {
    this.srcs = [...this.querySelectorAll(':scope > menu')];
    return `<div class="bar" role="menubar" part="bar" aria-label="${esc(this.getAttribute('label') || 'Menu')}">${this.srcs.map((m, i) => `<button class="top" type="button" role="menuitem" part="item" aria-haspopup="menu" aria-expanded="false" tabindex="${i ? -1 : 0}">${esc(m.getAttribute('label') || 'Menu')}</button>`).join('')}</div>`;
  }
  setup() {
    this.tops = this.$$('.top'); this.cur = -1;
    this.menus = this.srcs.map((src, i) => { const m = new Menu(this, src, { onSide: (d) => this.move(i + d, true), onClose: (refocus) => { this.tops[i].setAttribute('aria-expanded', 'false'); if (this.cur === i) this.cur = -1; if (refocus) this.tops[i].focus(); } }); m.label = src.getAttribute('label'); return m; });
    this.hop = this.tops.map(() => new Spring(0, 520, 14));
    this.addEventListener('select', (e) => { if (e.detail && !e.detail.menu) e.detail.menu = this.menus[this.cur]?.label; }, true);
    this.tops.forEach((t, i) => {
      t.addEventListener('click', (e) => (this.cur === i ? this.menus[i].close(false) : this.openMenu(i, e.detail === 0 ? 'first' : 'menu')));
      t.addEventListener('pointerenter', () => { if (this.cur >= 0 && this.cur !== i) this.openMenu(i, 'menu'); });
      t.addEventListener('keydown', (e) => { const k = e.key;
        if (k === 'ArrowRight' || k === 'ArrowLeft') this.move(i + (k === 'ArrowRight' ? 1 : -1), this.cur >= 0);
        else if (k === 'Home' || k === 'End') this.move(k === 'Home' ? 0 : this.tops.length - 1, false);
        else if (k === 'ArrowDown' || k === 'ArrowUp') this.openMenu(i, k === 'ArrowDown' ? 'first' : 'last'); else return; e.preventDefault(); });
    });
  }
  move(i, open) { const n = this.tops.length; i = (i + n) % n; this.tops.forEach((t, j) => { t.tabIndex = j === i ? 0 : -1; }); if (open) this.openMenu(i, 'first'); else this.tops[i].focus(); }
  openMenu(i, focus) {
    if (this.cur >= 0 && this.cur !== i) { const m = this.menus[this.cur]; this.cur = -1; m.close(false); }
    const t = this.tops[i]; this.tops.forEach((x, j) => { x.tabIndex = j === i ? 0 : -1; }); this.cur = i; t.setAttribute('aria-expanded', 'true'); if (focus === 'menu') t.focus();
    this.hop[i].v = -160; const c = box(t); if (!fx.calm) puff(c.x + c.w / 2 + 4, c.y + c.h / 2, { size: 5, n: 3, vx: 12, vy: -6, life: 0.45 });
    this.menus[i].open(t, { side: 'bottom', align: 'start', gap: 10, focus });
  }
  frame(dt) { this.menus.forEach((m, i) => { m.step(dt); const y = this.hop[i].step(dt); this.tops[i].style.translate = Math.abs(y) < 0.05 && Math.abs(this.hop[i].v) < 0.5 ? '' : `0 ${y.toFixed(2)}px`; }); }
}
fx.define('sakuga-menubar', SakugaMenubar);
})();
