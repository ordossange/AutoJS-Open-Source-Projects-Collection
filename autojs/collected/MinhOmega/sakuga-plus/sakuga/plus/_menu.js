// Sakuga menu: the menu behind <sakuga-dropdown-menu>, <sakuga-context-menu> and <sakuga-menubar>. Load after _pos.js.
// Built from plain markup (close every tag):
//   <option value="x" shortcut="⌘P" icon="user">Profile</option>  an item (icon: a SakugaIcons name); disabled greys it out
//   <option type="checkbox" checked>Show status bar</option>  a checkbox item; type="radio" name="pos" for a radio group
//   <hr>                                                      a separator
//   <optgroup label="Position">...</optgroup>                 a labelled group
//   <menu label="More tools">...</menu>                       a submenu
// It pops up in the top layer squashed and stretches to size, and the items pop in one after another down the list. Choosing an item
// gives ポチッ and wedges off its corner; on a checkbox or radio item the tick springs in too (and the menu stays open).
// Keys: arrows, Home, End, typeahead, Enter or Space, ArrowRight/ArrowLeft into and out of submenus, Escape, Tab closes.
// The host gets select with detail { value, label, type, checked }.
(() => { const fx = window.SakugaFX; if (!fx?.ov) return console.warn('load /sakuga/plus/_pos.js first'); if (fx.ov.Menu) return;
const { Spring, later, esc, ticks, sfx, puff } = fx, { place, lift, word, box, icon } = fx.ov;
const SYS = '-apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif';
const css = `
  .menu { position: fixed; inset: auto; margin: 0; min-width: 196px; max-width: calc(100vw - 16px); max-height: calc(100vh - 16px); overflow: hidden auto; padding: 6px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 14px;
    background: var(--sk-card); box-shadow: var(--sk-sh); color: var(--sk-ink); font: 600 15px/1.25 ${SYS}; outline: none; transform: scale(0); will-change: transform; }
  .it { display: flex; align-items: center; gap: 8px; padding: 8px 10px 8px 6px; border-radius: 9px; cursor: pointer; outline: none; user-select: none; -webkit-user-select: none; white-space: nowrap; transform-origin: 0 50%; }
  .it[aria-expanded=true] { background: var(--sk-soft); } .it:focus { background: var(--sk-ink); color: var(--sk-card); }
  .it[aria-disabled=true] { opacity: .42; cursor: default; } .it[aria-disabled=true]:focus { background: none; color: inherit; }
  .ck { flex: none; display: grid; place-items: center; width: 16px; height: 16px; color: var(--sk-acc); font-weight: 900; transform: scale(var(--ck, 0)); }
  .dot { width: 8px; height: 8px; border-radius: 50%; background: currentColor; } .ic { flex: none; display: grid; color: inherit; }
  .lb { flex: 1; } .more { display: grid; margin-left: 10px; }
  kbd { margin-left: 18px; font: 600 12px/1 ${SYS}; letter-spacing: .06em; color: var(--sk-dim); } .it:focus kbd { color: var(--sk-soft); }
  .sep { height: 2.4px; margin: 6px 4px; border-radius: 2px; background: var(--sk-ink); }
  .lab { padding: 7px 10px 3px 30px; font: italic 800 12px/1.2 "Avenir Next", "Nunito", ${SYS}; letter-spacing: .04em; text-transform: uppercase; color: var(--sk-dim); }`;
let uid = 0;

class Menu {
  constructor(host, src, { parent = null, onClose, onSide } = {}) {
    Object.assign(this, { host, parent, onClose, onSide, items: [], state: 0, buf: '', bufT: 0, tok: 0, s: new Spring(0, 520, 17) });
    const el = this.el = document.createElement('div'); el.className = 'menu'; el.popover = 'manual'; el.setAttribute('role', 'menu'); el.tabIndex = -1; el.id = 'sk-menu-' + ++uid;
    if (src.getAttribute?.('label')) el.setAttribute('aria-label', src.getAttribute('label'));
    this.build(src, el); host.root.append(el);
    el.addEventListener('keydown', (e) => this.key(e));
    el.addEventListener('click', (e) => { const it = this.find(e.target); if (it) this.pick(it, e.detail === 0); });
    el.addEventListener('pointermove', (e) => { const it = this.find(e.target); if (!it || it === this.cur) return; this.focusItem(it); const n = ++this.tok;
      later(110, () => { if (n !== this.tok || this.state !== 1) return; for (const o of this.items) if (o.sub && o !== it) o.sub.close(false); if (it.sub) this.openSub(it, 'menu'); }); });
    this.out = (e) => { if (!this.hit(e.composedPath())) this.close(false); };
  }
  find(t) { return this.items.find((i) => i.el.contains(t)); }
  build(src, el) {
    for (const n of src.children) {
      if (n.slot) continue; const t = n.localName;
      if (t === 'hr') el.insertAdjacentHTML('beforeend', '<div class="sep" role="separator"></div>');
      else if (t === 'optgroup') { const g = document.createElement('div'), l = n.getAttribute('label') || ''; g.setAttribute('role', 'group'); g.setAttribute('aria-label', l); g.innerHTML = l ? `<div class="lab" aria-hidden="true">${esc(l)}</div>` : ''; el.append(g); this.build(n, g); }
      else if (t === 'option' || t === 'menu') this.item(n, el);
    }
  }
  item(n, el) {
    const sub = n.localName === 'menu', ty = n.getAttribute('type'), type = sub ? 'sub' : ty === 'checkbox' || ty === 'radio' ? ty : 'item';
    const label = sub ? n.getAttribute('label') || '' : n.textContent.trim(), d = document.createElement('div'), k = n.getAttribute('shortcut');
    d.className = 'it'; d.tabIndex = -1; d.setAttribute('role', type === 'checkbox' ? 'menuitemcheckbox' : type === 'radio' ? 'menuitemradio' : 'menuitem');
    const ic = n.getAttribute('icon'), ck = type === 'radio' ? '<i class="dot"></i>' : type === 'checkbox' ? icon('check', '✓', { size: 16, tone: 'line' }) : '';
    d.innerHTML = `<span class="ck" aria-hidden="true">${ck}</span>${ic ? `<span class="ic" aria-hidden="true">${icon(ic, '', { size: 18 })}</span>` : ''}<span class="lb">${esc(label)}</span>${k ? `<kbd>${esc(k)}</kbd>` : ''}${sub ? `<span class="more" aria-hidden="true">${icon('chevron-right', '›', { size: 14, tone: 'line' })}</span>` : ''}`;
    const it = { el: d, src: n, type, label, value: n.getAttribute('value') ?? label, name: n.getAttribute('name') || '', on: n.hasAttribute('checked'), dis: n.hasAttribute('disabled'), s: new Spring(1, 520, 16), ck: new Spring(0, 560, 12) };
    it.ck.x = it.ck.to = +it.on; if (it.dis) d.setAttribute('aria-disabled', 'true'); if (type === 'checkbox' || type === 'radio') d.setAttribute('aria-checked', String(it.on));
    if (sub) { it.sub = new Menu(this.host, n, { parent: this, onSide: this.onSide }); it.sub.pitem = it; d.setAttribute('aria-haspopup', 'menu'); d.setAttribute('aria-expanded', 'false'); }
    el.append(d); this.items.push(it);
  }
  get top() { let m = this; while (m.parent) m = m.parent; return m; }
  hit(path) { return path.includes(this.el) || (this.anchor instanceof Element && path.includes(this.anchor)) || this.items.some((i) => i.sub?.state === 1 && i.sub.hit(path)); }
  // open next to an element, or at a point {x, y}. o: { side, align, gap, focus: 'first' | 'last' | 'menu' }
  open(anchor, o = {}) {
    if (this.state === 1) return this.focusAt(o.focus);
    this.state = 1; this.anchor = anchor; this.o = o; if (!this.el.matches(':popover-open')) this.el.showPopover(); lift(); this.placeIt();
    const s = this.s, calm = fx.calm; s.x = calm ? 1 : 0.25; s.v = 0; s.to = 1; s.d = 17;
    this.items.forEach((it, i) => { it.s.x = it.s.to = +calm; it.s.v = 0; if (!calm) later(25 + i * 24, () => { it.s.to = 1; }); });
    if (!calm) { const r = this.placed; ticks(r.x + r.w - 6 + scrollX, r.y - 2 + scrollY, { dir: -0.9, n: 2, r: 4, len: 12, life: 0.35 }); }
    if (this.pitem) this.pitem.el.setAttribute('aria-expanded', 'true'); else document.addEventListener('pointerdown', this.out, true);
    this.cur = null; this.focusAt(o.focus);
  }
  close(refocus) {
    if (this.state !== 1) return; this.state = 2; this.s.to = 0; this.s.d = 40; this.tok++;
    for (const i of this.items) i.sub?.close(false);
    if (this.pitem) this.pitem.el.setAttribute('aria-expanded', 'false'); else document.removeEventListener('pointerdown', this.out, true);
    this.onClose?.(refocus);
  }
  placeIt() { const o = this.o, r = this.placed = place(this.el, this.anchor, { side: o.side || 'bottom', align: o.align || 'start', gap: o.gap ?? 6, fit: true }); this.el.style.transformOrigin = `${Math.max(0, Math.min(r.w, r.ax))}px ${Math.max(0, Math.min(r.h, r.ay))}px`; }
  openSub(it, f) { for (const o of this.items) if (o.sub && o !== it) o.sub.close(false); it.sub.open(it.el, { side: 'right', align: 'start', gap: -2, focus: f }); }
  get live() { return this.items.filter((i) => !i.dis); }
  focusAt(f) { const l = this.live; if (f === 'first') this.focusItem(l[0]); else if (f === 'last') this.focusItem(l[l.length - 1]); else this.el.focus({ preventScroll: true }); }
  focusItem(it) {
    if (!it) return; this.cur = it; const d = it.el, m = this.el; d.focus({ preventScroll: true });
    if (d.offsetTop < m.scrollTop) m.scrollTop = d.offsetTop - 6; else if (d.offsetTop + d.offsetHeight > m.scrollTop + m.clientHeight) m.scrollTop = d.offsetTop + d.offsetHeight - m.clientHeight + 6;
  }
  key(e) {
    const k = e.key === ' ' && this.buf && performance.now() - this.bufT < 600 ? 'Space' : e.key, l = this.live;   // a space mid-typeahead is a letter
    const i = l.indexOf(this.cur), go = (n) => this.focusItem(l[(n + l.length) % l.length]);
    const back = () => { this.close(false); this.parent.focusItem(this.pitem); };
    if (k === 'ArrowDown') go(i + 1); else if (k === 'ArrowUp') go(i < 0 ? -1 : i - 1); else if (k === 'Home') go(0); else if (k === 'End') go(-1);
    else if (k === 'Enter' || k === ' ') { if (this.cur) this.pick(this.cur, true); }
    else if (k === 'ArrowRight') { if (this.cur?.sub) this.openSub(this.cur, 'first'); else if (this.onSide) this.onSide(1); else return; }
    else if (k === 'ArrowLeft') { if (this.parent) back(); else if (this.onSide) this.onSide(-1); else return; }
    else if (k === 'Escape') { if (this.parent) back(); else this.close(true); }
    else if (k === 'Tab') { this.top.close(false); return; }
    else if ((k.length === 1 || k === 'Space') && !e.ctrlKey && !e.metaKey && !e.altKey) {   // typeahead
      const t = performance.now(); if (t - this.bufT > 600) this.buf = ''; this.bufT = t; this.buf += k === 'Space' ? ' ' : k.toLowerCase();
      const from = i < 0 ? 0 : i + (this.buf.length === 1 ? 1 : 0), m = [...l.slice(from), ...l.slice(0, from)].find((x) => x.label.toLowerCase().startsWith(this.buf)); if (m) this.focusItem(m);
    } else return;
    e.preventDefault(); e.stopPropagation();
  }
  pick(it, kb) {
    if (it.dis) return; if (it.sub) return this.openSub(it, kb ? 'first' : 'menu');
    if (it.type === 'radio') { for (const o of this.items) if (o.type === 'radio' && o.name === it.name && o !== it) this.mark(o, false); this.mark(it, true); }
    else if (it.type === 'checkbox') this.mark(it, !it.on);
    const c = box(it.el); it.s.x = 0.86; it.s.v = 3;
    if (it.type === 'checkbox' && !it.on) puff(c.x - c.w / 2 + 14, c.y, { size: 6, n: 3, life: 0.45 });
    else { ticks(c.x + c.w / 2 - 8, c.y - c.h / 2 + 2, { dir: -0.9, n: 3, r: 4, len: 14, fan: 0.4, life: 0.45 }); const m = this.el.getBoundingClientRect(), right = innerWidth - m.right > 110;   // the word lands beside the menu, not on the next item
      sfx(word('pochi', 'kachi'), right ? m.right + scrollX + 52 : m.left + scrollX - 52, c.y - 14, { size: 82, rot: -0.1, life: 0.75 }); }
    this.host.emit('select', { value: it.value, label: it.label, type: it.type, checked: it.type === 'item' ? undefined : it.on });
    if (it.type === 'item') this.top.close(true);
  }
  mark(it, on) { if (it.on === on) return; it.on = on; it.el.setAttribute('aria-checked', String(on)); it.src.toggleAttribute('checked', on); it.ck.to = +on; if (on) it.ck.x = 0.1; }
  step(dt) {
    if (!this.state) return; if (this.state === 1) this.placeIt();
    const y = Math.max(0, this.s.step(dt)), still = this.state === 1 && Math.abs(y - 1) < 0.001 && Math.abs(this.s.v) < 0.01;
    this.el.style.transform = still ? 'none' : this.state === 2 ? `scale(${y})` : `scale(${1 + (1 - y) * 0.3}, ${y})`;
    for (const it of this.items) { const v = it.s.step(dt); it.el.style.transform = Math.abs(v - 1) < 0.002 && Math.abs(it.s.v) < 0.01 ? '' : `translateX(${(1 - v) * -14}px) scale(${Math.max(0, v)})`; it.el.style.setProperty('--ck', Math.max(0, it.ck.step(dt)).toFixed(3)); it.sub?.step(dt); }
    if (this.state === 2 && (y < 0.03 || fx.calm)) this.gone();
  }
  gone() { this.state = 0; if (this.el.matches(':popover-open')) this.el.hidePopover(); for (const i of this.items) if (i.sub?.state) i.sub.gone(); }
}
fx.ov.Menu = Menu; fx.ov.menuCss = css;
})();
