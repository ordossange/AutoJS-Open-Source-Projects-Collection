// Sakuga Dropdown Menu: a button that opens a menu. The menu pops out of the button squashed and stretches to size, the items pop
// in one after another, and choosing one gives ポチッ with wedges (checkbox and radio items spring their tick in and stay open).
// Items, separators, groups, checkbox/radio items and submenus come from plain markup (see _menu.js). Click, Enter, Space or ArrowDown
// opens it (ArrowUp opens on the last item); arrows, Home, End and typing move; Escape closes and returns focus to the button.
//   <sakuga-dropdown-menu text="My account">
//     <option value="profile" shortcut="⇧⌘P">Profile</option><option>Billing</option><hr>
//     <option type="checkbox" checked>Status bar</option><menu label="Invite"><option>Email</option><option>Message</option></menu>
//   </sakuga-dropdown-menu>
// Put your own trigger in slot="trigger" to replace the built-in button. Fires select ({ value, label, type, checked }), open, close.
(() => { const fx = window.SakugaFX; if (!fx?.ov?.Menu) return console.warn('load /sakuga/plus/_pos.js and _menu.js first');
const { esc, squashy } = fx, { Menu, icon } = fx.ov;

class SakugaDropdownMenu extends fx.Base {
  static fromChildren = true;
  static css = fx.ov.menuCss + `
    .trig { display: inline-flex; align-items: center; gap: 10px; padding: 11px 18px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh);
      font: italic 800 17px/1.1 "Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif; cursor: pointer; touch-action: manipulation; will-change: transform; }
`;
  get open() { return this.menu?.state === 1; }
  render() { return `<slot name="trigger"><button class="trig" type="button" part="trigger">${esc(this.getAttribute('text') || 'Open')}${icon('chevron-down', '▾', { size: 16, tone: 'line' })}</button></slot>`; }
  get trigger() { return this.$('slot[name=trigger]').assignedElements()[0] || this.$('.trig'); }
  setup() {
    const slot = this.$('slot[name=trigger]'); this.sq = squashy(this.$('.trig'), { low: 0.8, wide: 0.3 });
    this.menu = new Menu(this, this, { onClose: (refocus) => { this.aria(false); if (refocus) this.trigger.focus(); this.emit('close'); } });
    const openAt = (focus) => { this.menu.open(this.trigger, { side: this.getAttribute('side') || 'bottom', align: this.getAttribute('align') || 'start', gap: 8, focus }); this.aria(true); this.emit('open'); };
    slot.addEventListener('click', (e) => { if (this.open) this.menu.close(false); else openAt(e.detail === 0 ? 'first' : 'menu'); });
    slot.addEventListener('keydown', (e) => { const f = { ArrowDown: 'first', ArrowUp: 'last' }[e.key]; if (!f) return; e.preventDefault(); openAt(f); });
    this.aria(false);
  }
  aria(on) { const t = this.trigger; t.setAttribute('aria-haspopup', 'menu'); t.setAttribute('aria-expanded', String(on)); }
  frame(dt) { this.sq.step(dt); this.menu.step(dt); }
}
fx.define('sakuga-dropdown-menu', SakugaDropdownMenu);
})();
