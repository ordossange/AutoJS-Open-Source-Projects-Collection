// Sakuga Theme Switch: light / dark / system. Press the round button and the new theme opens out of it as a circle that grows over the
// page (View Transitions, from the press point), while the icon spins over on a spring and one beat lands on it: toward dark a pink
// crescent sweeps past with a glint, toward light a ring of wedges and a glint; ピカッ on the hit. The ▾ opens a menu with
// Light / Dark / System. No View Transitions or reduced motion: the theme changes at once, no effects.
//   <sakuga-theme-switch></sakuga-theme-switch>   labels: label, menu-label, light, dark, system (attributes, for i18n)
// Stores the choice in localStorage + a `theme` cookie (so the server can render the class), follows the OS while on `system`,
// and syncs other tabs (storage event). Fires change { theme, resolved } on a user choice. window.sakugaTheme = { theme, resolved, set(t) }.
// Pair with the no-flash head script (theme-switch.md) so the page never paints in the wrong theme.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, esc, Spring, squashy, slash, kira, ticks, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const svg = (n, f) => window.SakugaIcons?.svg(n, { size: 20, tone: 'duo' }) || f;

// ───────── the store (one per page) ─────────
const T = window.sakugaTheme || (() => {
  const d = document.documentElement, mq = matchMedia('(prefers-color-scheme: dark)'), ok = (v) => (v === 'light' || v === 'dark' || v === 'system' ? v : null);
  const ls = (v) => { try { return v === undefined ? localStorage.getItem('theme') : localStorage.setItem('theme', v); } catch { return null; } };
  const readT = () => ok((document.cookie.match(/(?:^|; )theme=(\w+)/) || [])[1]) || ok(ls()) || 'system';
  const res = (t) => (t === 'dark' || (t === 'system' && mq.matches) ? 'dark' : 'light');
  // the effects palette P (canvas) follows the theme; the --sk-* CSS vars follow on their own via the .dark class
  const LIGHT = { ...fx.P, sfx: [...fx.P.sfx] }, DARK = { fill: '#eceaff', shade: '#8f8df7', line: '#15132f', accent: '#ff5fa8', ink: '#0b0a1c', sfx: ['#eceaff', '#15132f'] };   // ink: only the impact-frame flash uses it
  const subs = new Set();
  let theme = readT();
  const paint = (r) => {
    d.classList.toggle('dark', r === 'dark'); d.style.colorScheme = r;
    Object.assign(fx.P, r === 'dark' ? DARK : LIGHT);
    const c = getComputedStyle(d).getPropertyValue('--page').trim() || (r === 'dark' ? '#15132f' : '#ffffff');
    for (const m of document.querySelectorAll('meta[name=theme-color]')) m.content = c;
  };
  // flip the page; with a point, open the new theme as a circle from it
  const show = (r, pt) => {
    if (d.classList.contains('dark') === (r === 'dark')) return paint(r);
    if (!pt || fx.calm || !document.startViewTransition || document.visibilityState !== 'visible') return paint(r);
    Object.assign(fx.P, r === 'dark' ? DARK : LIGHT);   // now, not in the async callback: the beat fires before the page flips
    const st = document.head.appendChild(document.createElement('style'));
    // the effects canvas gets its own live layer so the beat draws over the reveal, unclipped
    st.textContent = '::view-transition-old(root),::view-transition-new(root){animation:none;mix-blend-mode:normal}::view-transition-old(root){z-index:0}::view-transition-new(root){z-index:1}'
      + 'canvas.sakuga-fx{view-transition-name:sakuga-fx}::view-transition-group(sakuga-fx){z-index:2;animation:none}::view-transition-old(sakuga-fx){display:none}::view-transition-new(sakuga-fx){animation:none}';
    const vt = document.startViewTransition(() => paint(r));
    vt.ready.then(() => {
      const R = Math.hypot(Math.max(pt.x, innerWidth - pt.x), Math.max(pt.y, innerHeight - pt.y));
      d.animate({ clipPath: [`circle(0px at ${pt.x}px ${pt.y}px)`, `circle(${R}px at ${pt.x}px ${pt.y}px)`] },
        { duration: 560, easing: 'cubic-bezier(.25,.85,.3,1)', pseudoElement: '::view-transition-new(root)' });
    }).catch(() => {});
    vt.finished.finally(() => st.remove());
  };
  const set = (t, pt) => {
    t = ok(t) || 'system'; theme = t; ls(t);
    document.cookie = `theme=${t}; path=/; max-age=31536000; samesite=lax${location.protocol === 'https:' ? '; secure' : ''}`;
    show(res(t), pt); for (const f of subs) f();
  };
  const sync = () => { show(res(theme)); for (const f of subs) f(); };
  addEventListener('storage', (e) => { if (e.key === 'theme') { theme = ok(e.newValue) || 'system'; sync(); } });   // other tabs
  mq.addEventListener?.('change', () => { if (theme === 'system') sync(); });                                   // the OS flips
  paint(res(theme));   // the head script did the class already; this sets P and theme-color
  return window.sakugaTheme = { get theme() { return theme; }, get resolved() { return res(theme); }, set, subs };
})();

class SakugaThemeSwitch extends fx.Base {
  static css = `
    :host { --h: 36px; }
    .g { display: inline-flex; align-items: center; height: var(--h); border: 2.4px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); box-shadow: 3px 4px 0 var(--sk-soft); }
    button { display: grid; place-items: center; height: 100%; padding: 0; border: 0; background: none; color: var(--sk-ink); cursor: pointer; touch-action: manipulation; -webkit-tap-highlight-color: transparent; }
    .tog { width: calc(var(--h) - 4px); border-radius: 999px; will-change: transform; }
    .tog .i { display: grid; will-change: transform; } .tog .i > * { grid-area: 1 / 1; }
    .tog .moon, :host([resolved=dark]) .tog .sun { display: none; } :host([resolved=dark]) .tog .moon { display: block; }
    .more { width: 26px; padding-right: 4px; border-left: 2px solid var(--sk-ink); border-radius: 0 999px 999px 0; }
    .more svg { width: 14px; height: 14px; }
    sakuga-dropdown-menu { display: contents; text-align: start; }   /* align="end" is also an HTML presentational hint */
    :focus-visible { outline-offset: 1px; }`;
  get theme() { return T.theme; } set theme(t) { T.set(t); }
  get resolved() { return T.resolved; }
  render() {
    const a = (n, f) => esc(this.getAttribute(n) || f), th = T.theme;
    const opt = (v, ic, l) => `<option type="radio" name="theme" value="${v}" icon="${ic}"${th === v ? ' checked' : ''}>${l}</option>`;
    return `<div class="g" part="group"><button class="tog" type="button" part="button" aria-label="${a('label', 'Dark mode')}" aria-pressed="false">
      <span class="i" aria-hidden="true"><span class="sun">${svg('sun', '☀')}</span><span class="moon">${svg('moon', '☾')}</span></span></button>
      <sakuga-dropdown-menu align="end"><button slot="trigger" class="more" type="button" part="more" aria-label="${a('menu-label', 'Theme')}">${window.SakugaIcons?.svg('chevron-down', { size: 14, tone: 'line' }) || '▾'}</button>
      ${opt('light', 'sun', a('light', 'Light'))}${opt('dark', 'moon', a('dark', 'Dark'))}${opt('system', 'laptop', a('system', 'System'))}</sakuga-dropdown-menu></div>`;
  }
  setup() {
    const b = this.b = this.$('.tog'), dd = this.$('sakuga-dropdown-menu');
    this.sq = squashy(b, { low: 0.78, wide: 0.4 }); this.spin = new Spring(0, 260, 13); this.ic = this.$('.i');
    window.sakugaLoad?.('dropdown-menu');   // the app's autoloader does not see inside shadow roots
    b.addEventListener('click', (e) => this.choose(T.resolved === 'dark' ? 'light' : 'dark', e));
    dd.addEventListener('select', (e) => { e.stopPropagation(); this.choose(e.detail.value, null); });
    this.upd = () => this.sync(); T.subs.add(this.upd); this.sync(true);
  }
  connectedCallback() { super.connectedCallback(); if (this.upd) { T.subs.add(this.upd); this.sync(true); } }
  disconnectedCallback() { super.disconnectedCallback(); T.subs.delete(this.upd); }
  choose(t, e) {
    const was = T.resolved, c = at(this.b);
    // a pointer press opens the circle from the press point; keyboard and menu open it from the button
    const pt = e && e.detail ? { x: e.clientX, y: e.clientY } : { x: c.x - scrollX, y: c.y - scrollY };
    T.set(t, pt);
    if (T.resolved !== was) this.beat(T.resolved, c);
    this.emit('change', { theme: T.theme, resolved: T.resolved });
  }
  beat(r, c) {   // decoration only: the theme has already changed
    this.spin.x = r === 'dark' ? -150 : 150; this.sq.pop.x = 1.25;
    if (r === 'dark') { slash(c.x - c.w / 2 - 4, c.y + 6, { len: 54, ang: -2.4, thick: 9, life: 0.4 }); kira(c.x + 22, c.y - 20, { r: 8, life: 0.55 }); }
    else { ticks(c.x, c.y, { n: 6, r: 22, len: 9, dir: -Math.PI / 2, fan: 1.05, life: 0.38 }); kira(c.x - 18, c.y - 16, { r: 7, life: 0.55 }); }
    sfx(word('pika', 'pon'), c.x - 46, c.y + 46, { size: 62, rot: -0.12, life: 0.75 });
  }
  sync(quiet) {
    const r = T.resolved; this.setAttribute('resolved', r); this.b.setAttribute('aria-pressed', String(r === 'dark'));
    const m = this.$('sakuga-dropdown-menu').menu;   // keep the radio ticks right when the theme changes elsewhere (another tab, the OS)
    if (m) for (const it of m.items) { it.on = it.value === T.theme; it.ck.to = +it.on; if (quiet) it.ck.x = it.ck.to; it.el.setAttribute('aria-checked', String(it.on)); }
    for (const o of this.$$('option')) o.toggleAttribute('checked', o.value === T.theme);
  }
  frame(dt) { this.sq.step(dt); const s = this.spin.step(dt); this.ic.style.transform = Math.abs(s) < 0.05 && Math.abs(this.spin.v) < 0.1 ? '' : `rotate(${s}deg)`; }
}
fx.define('sakuga-theme-switch', SakugaThemeSwitch);
})();
