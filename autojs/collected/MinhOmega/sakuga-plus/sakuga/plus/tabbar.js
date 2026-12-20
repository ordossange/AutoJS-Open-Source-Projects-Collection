// Sakuga Tabbar: a glass bottom bar whose notch follows the active tab.
// Tap a tab: the old icon drops back into the row and squashes; the notch and a white disc slide over on one spring (the notch
// widens and goes shallow with speed, the disc stretches); the new icon rises into the disc; on landing the link is followed.
// The next page plays the landing: the notch gulps, the disc squashes, a puff each side, ticks above and ポチッ.
// The centre FAB (a[data-fab]) is always a raised circle: it squashes while held, and a press fires a burst and ドン.
// The real <a>s stay in the light DOM (slotted), so links, focus, Enter and middle-click are the browser's own.
//   <sakuga-tabbar aria-label="Điều hướng"><a href="/" data-icon="home" aria-current="page">Bảng tin</a> … <a data-fab href="/new" data-icon="plus">Đăng</a> …</sakuga-tabbar>
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, burst, puff, sfx, ticks, clamp } = fx;
const KEY = 'sakuga-tabbar:arrive', f = (v) => Math.round(v * 10) / 10, f3 = (v) => Math.round(v * 1000) / 1000;
const rest = (s) => Math.abs(s.x - s.to) < 0.02 && Math.abs(s.v) < 0.05;

// The bar outline: a rounded rectangle with a smooth cut at x, half width w, depth d (tangent flat at both shoulders and the floor).
// Near an end the cut narrows on that side and the corner tightens, so it never runs past the edge.
function bar(W, H, r, x, w, d) {
  const wl = clamp(w, 0, x - r * 0.5), wr = clamp(w, 0, W - x - r * 0.5), rl = clamp(x - wl, 0, r), rr = clamp(W - x - wr, 0, r);
  return `M0 ${f(rl)}A${f(rl)} ${f(rl)} 0 0 1 ${f(rl)} 0H${f(x - wl)}C${f(x - wl * 0.45)} 0 ${f(x - wl * 0.6)} ${f(d)} ${f(x)} ${f(d)}`
    + `C${f(x + wr * 0.6)} ${f(d)} ${f(x + wr * 0.45)} 0 ${f(x + wr)} 0H${f(W - rr)}A${f(rr)} ${f(rr)} 0 0 1 ${W} ${f(rr)}`
    + `V${H - r}A${r} ${r} 0 0 1 ${W - r} ${H}H${r}A${r} ${r} 0 0 1 0 ${H - r}Z`;
}

class SakugaTabbar extends fx.Base {
  static observedAttributes = ['active'];
  static css = `
    :host { position: fixed; z-index: 60; left: 12px; right: 12px; bottom: calc(10px + env(safe-area-inset-bottom, 0px)); height: 62px; max-width: 520px; margin: 0 auto; display: block; vertical-align: baseline; --tb-bw: 2.5px; }
    :host([inline]) { position: relative; left: auto; right: auto; bottom: auto; }
    @media (min-width: 1025px) { :host(:not([inline])) { display: none; } }
    @media (max-width: 330px) { :host(:not([inline])) { left: 6px; right: 6px; } }
    @media (horizontal-viewport-segments: 2) { :host(:not([inline])) { left: calc(env(viewport-segment-left 1 0, 0px) + 12px); } }
    svg { position: absolute; left: 0; top: 0; width: 100%; height: 100%; overflow: visible; pointer-events: none; }
    .glass { position: absolute; inset: 0; background: var(--sk-glass, rgb(255 255 255 / .6)); -webkit-backdrop-filter: blur(14px) saturate(1.7); backdrop-filter: blur(14px) saturate(1.7); }
    @supports not ((backdrop-filter: blur(1px)) or (-webkit-backdrop-filter: blur(1px))) { .glass { background: var(--sk-glass-solid, rgb(255 255 255 / .94)); } }
    .shadow { fill: var(--sk-soft); } mask .cut { fill: #000; }
    .band { fill: var(--sk-sheen, #fff); opacity: .4; } .streak { fill: var(--sk-sheen, #fff); opacity: .85; }
    .spec { fill: none; stroke: var(--sk-sheen, #fff); stroke-width: 1.6; }
    .line { fill: none; stroke: var(--sk-ink); stroke-width: var(--tb-bw); stroke-linejoin: round; }
    .s { fill: var(--sk-soft); } .c { stroke: var(--sk-ink); stroke-width: var(--tb-bw); }
    .disc .c { fill: var(--sk-card); } .fab .c { fill: var(--sk-pri); }
    .row { position: relative; display: flex; height: 100%; padding: 0 16px; }
    /* the links are the page's own: !important on colour only, so a page rule like a { color: inherit } does not win over ::slotted */
    ::slotted(a) { flex: 1 1 0; min-width: 0; display: grid; justify-items: center; align-content: end; gap: 3px; padding-bottom: 8px; color: var(--sk-dim) !important;
      font: 700 11px/13px -apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif; text-decoration: none; white-space: nowrap; border-radius: 16px; -webkit-tap-highlight-color: transparent; }
    ::slotted(a[aria-current=page]) { color: var(--sk-ink) !important; --sk-soft: var(--sk-acc); }
    ::slotted(a[data-fab]) { margin-top: -34px; color: var(--sk-ink) !important; }
    ::slotted(a:focus-visible) { outline: 2.5px solid var(--sk-acc); outline-offset: -3px; }
    @media (max-width: 330px) { ::slotted(a) { font-size: 10px; } .row { padding: 0 8px; } }`;

  render() {
    return `<svg aria-hidden="true"><defs><mask id="m"><rect x="-999" y="-999" width="9999" height="9999" fill="#fff"/><path class="cut"/></mask><clipPath id="c"><path class="cut"/></clipPath></defs>
      <g mask="url(#m)"><path class="shadow cut" transform="translate(4 5)"/></g></svg>
      <div class="glass" part="glass"></div>
      <svg aria-hidden="true"><g clip-path="url(#c)"><rect class="band" width="100%" height="40%"/><path class="streak"/><path class="spec cut" transform="translate(0 2.6)"/></g><path class="line cut"/>
      <g class="disc"><circle class="s" cx="3" cy="4"/><circle class="c"/></g><g class="fab"><circle class="s" cx="3" cy="4"/><circle class="c"/></g></svg>
      <div class="row" part="row"><slot></slot></div>`;
  }

  setup() {
    if (!this.hasAttribute('role')) this.setAttribute('role', 'navigation');
    if (!this.hasAttribute('aria-label')) this.setAttribute('aria-label', this.getAttribute('label') || 'Điều hướng');
    this.links = [...this.querySelectorAll(':scope > a')];
    for (const a of this.links) if (!a.querySelector('svg') && a.dataset.icon && window.SakugaIcons)
      a.insertAdjacentHTML('afterbegin', `<span style="display:inline-flex">${SakugaIcons.svg(a.dataset.icon, { size: 22, tone: a.hasAttribute('data-fab') ? 'line' : 'duo' })}</span>`);
    this.icons = this.links.map((a) => { const i = a.querySelector('svg')?.closest('a > *'); if (i) i.style.transformOrigin = '50% 75%'; return i || null; });
    this.fab = this.links.findIndex((a) => a.hasAttribute('data-fab'));
    this.sx = new Spring(0, 600, 40); this.open = new Spring(1, 420, 24); this.bob = new Spring(0, 380, 16); this.dq = new Spring(1, 520, 15);
    this.fq = new Spring(1, 520, 15); this.fy = new Spring(0, 420, 22); this.hy = new Spring(0, 260, 26);
    this.lift = this.links.map(() => new Spring(0, 420, 24)); this.sq = this.links.map(() => new Spring(1, 520, 13));
    this.all = [this.sx, this.open, this.bob, this.dq, this.fq, this.fy, this.hy, ...this.lift, ...this.sq];
    this.cuts = this.$$('.cut'); this.glass = this.$('.glass'); this.disc = this.$('.disc'); this.fabG = this.$('.fab');
    if (this.fab < 0) this.fabG.style.display = 'none';
    const a = this.getAttribute('active');
    this.initial = a != null ? this.find(a) : this.links.findIndex((l) => l.getAttribute('aria-current') === 'page');
    this.go(this.initial, true);

    this.addEventListener('click', (e) => this.tap(e));
    this.addEventListener('pointerdown', (e) => { if (this.fab >= 0 && e.target.closest?.('a') === this.links[this.fab]) { this.fq.to = 0.8; this.wake(); } });
    for (const t of ['pointerup', 'pointercancel', 'pointerleave']) this.addEventListener(t, () => { if (this.fq.to !== 1) { this.fq.to = 1; this.wake(); } });
    this.addEventListener('focusin', () => this.show(true));
    addEventListener('scroll', () => this.scrolled(), { passive: true });
    addEventListener('pageshow', (e) => { if (e.persisted) { this.href = null; this.go(this.initial, true); } });   // back from bfcache: the server's state
    new ResizeObserver(() => this.layout()).observe(this);
  }

  find(v) { return /^-?\d+$/.test(v) ? +v : this.links.findIndex((l) => l.getAttribute('href') === v || l.href === v); }
  attributeChangedCallback(_, old, v) { if (this.links && v !== old) this.go(this.find(v), true); }
  get active() { return this.index; }
  set active(v) { this.go(this.find(String(v)), true); }

  layout() {
    const W = this.clientWidth, H = this.clientHeight; if (!W || !this.links.length) return;
    for (const i of this.icons) if (i) i.style.transform = '';
    const hb = this.getBoundingClientRect(), slot = W / this.links.length;
    Object.assign(this, { W, H, slot, R: clamp(slot * 0.33, 17, 24), cy: -3 });
    this.RF = this.R + 3; this.nw = this.R + clamp(slot * 0.25, 12, 18); this.nd = this.R + 3;
    this.cx = this.links.map((a) => { const b = a.getBoundingClientRect(); return b.left - hb.left + b.width / 2; });
    this.iy = this.icons.map((i) => { if (!i) return 0; const b = i.getBoundingClientRect(); return b.top - hb.top + b.height / 2; });
    this.disc.querySelectorAll('circle').forEach((c) => c.setAttribute('r', this.R)); this.fabG.querySelectorAll('circle').forEach((c) => c.setAttribute('r', this.RF));
    const s = W * 0.06; this.$('.streak').setAttribute('d', `M${s + 14} 0h9L${s + 9} ${H}h-9ZM${s + 30} 0h4L${s + 20} ${H}h-4Z`);   // glass, the manga way: two slanted glints
    this.hideBy = H + 46 + (parseFloat(getComputedStyle(this).bottom) || 0);
    const first = !this.laid; this.laid = true;
    this.go(this.index, true);
    // a prerendered page lays out before the tap: look for the landing key when it is shown instead
    if (first) document.prerendering ? document.addEventListener('prerenderingchange', () => this.land(), { once: true }) : this.land();
  }
  land() {
    let k = null; try { k = sessionStorage.getItem(KEY); sessionStorage.removeItem(KEY); } catch {}
    if (k && Date.now() - k < 5000 && this.index >= 0 && !fx.calm) { if (this.index !== this.fab) this.lift[this.index].x = 0.5; this.beat(); }
  }

  go(i, quiet) {
    const n = this.links.length; i = i >= 0 && i < n ? i : -1; const was = this.index; this.index = i;
    this.links.forEach((a, k) => (k === i ? a.setAttribute('aria-current', 'page') : a.removeAttribute('aria-current')));
    if (!this.cx) return;
    this.open.to = i < 0 ? 0 : 1; if (i >= 0) this.sx.to = this.cx[i];
    if (i >= 0 && (was < 0 || was == null)) { this.sx.x = this.sx.to; this.sx.v = 0; }   // from nothing: the notch opens in place
    if (this.fab >= 0) this.fy.to = i === this.fab ? this.cy : this.cy - 6;
    this.pending = !quiet && !fx.calm && i >= 0;
    if (!this.pending) for (const s of [this.sx, this.open, this.fy, ...this.lift.map((l, k) => ((l.to = k === i ? 1 : 0), l))]) { s.x = s.to; s.v = 0; }
    this.wake();
  }

  tap(e) {
    const a = e.target.closest?.('a'), i = this.links.indexOf(a);
    if (i < 0 || i === this.index || e.defaultPrevented || e.button || e.metaKey || e.ctrlKey || e.shiftKey || e.altKey || (a.target && a.target !== '_self')) return;
    e.preventDefault();
    if (i === this.fab) this.press();
    this.go(i);
    if (!this.dispatchEvent(new CustomEvent('change', { bubbles: true, cancelable: true, detail: { index: i, href: a.href } }))) { this.href = null; return; }
    this.href = a.href;
    if (fx.calm) this.follow(); else setTimeout(() => this.follow(), 180);   // the landing (~170ms for a neighbour) usually follows it first; 180ms is the cap
  }
  follow() { const h = this.href; if (!h) return; this.href = null; try { sessionStorage.setItem(KEY, Date.now()); } catch {} location.assign(h); }

  pt(x, y) { const b = this.getBoundingClientRect(); return { x: b.left + scrollX + x, y: b.top + scrollY + y }; }
  press() { const c = this.pt(this.cx[this.fab], this.fy.x); this.fq.x = 0.7; burst(c.x, c.y, { r: 40, life: 0.32 }); sfx('don', c.x + 6, c.y - this.RF - 30, { size: 78, rot: -0.1 }); }
  // the landing beat (on the page you arrive at, or in place when change was cancelled)
  beat() {
    const i = this.index, R = this.R, c = this.pt(this.cx[i], this.cy), top = c.y - this.cy;
    if (i === this.fab) { this.fq.x = 0.8; ticks(c.x, c.y - this.RF - 8, { dir: -Math.PI / 2, n: 3, r: 3, len: 10, fan: 0.6, life: 0.4 }); return this.wake(); }
    this.dq.x = 0.78; this.bob.x = 1;
    for (const s of [-1, 1]) puff(c.x + s * (R + 9), top + 3, { size: 6, n: 3, vx: s * 18, vy: -8, life: 0.5 });
    ticks(c.x, c.y - R - 4, { dir: -Math.PI / 2, n: 3, r: 3, len: 10, fan: 0.55, life: 0.4 });
    if (fx.WORDS.pochi) sfx('pochi', c.x + R + 30, c.y - R - 2, { size: 44, rot: -0.12, life: 0.7 });
    this.wake();
  }

  scrolled() {
    if (this.hasAttribute('inline')) return;
    const y = scrollY, dy = y - (this.ly ?? y); this.ly = y;
    this.acc = Math.sign(dy) === Math.sign(this.acc || 0) ? this.acc + dy : dy;
    if (y < 80 || this.acc < -24) this.show(true); else if (this.acc > 24 && !this.matches(':focus-within')) this.show(false);
  }
  show(on) { const to = on ? 0 : 1; if (this.hy.to === to) return; this.hy.to = to; if (fx.calm) this.hy.x = to; this.wake(); }

  wake() { if (this.asleep && this.isConnected) { this.asleep = false; this.connectedCallback(); } }
  sleep() { this.asleep = true; super.disconnectedCallback(); }   // off the shared clock until something moves

  frame(dt) {
    if (!this.cx) return this.sleep();
    const { sx, R } = this, x = sx.step(dt), o = this.open.step(dt), b = this.bob.step(dt), q = this.dq.step(dt);
    const st = Math.min(0.4, Math.abs(sx.v) * 0.0005);   // speed: the notch widens and goes shallow, the disc stretches (volume kept)
    const p = bar(this.W, this.H, 22, x, this.nw * (1 + st) * (0.4 + 0.6 * o), (this.nd * o * (1 + b * 0.22)) / (1 + st));
    for (const c of this.cuts) c.setAttribute('d', p);
    this.glass.style.clipPath = `path('${p}')`;
    const a = (1 + st * 0.5) / q;
    this.disc.setAttribute('transform', `translate(${f(x)} ${f(this.cy + (1 - q) * R * 0.4)}) scale(${f3(a * o)} ${f3(o / a)})`);
    const near = this.index >= 0 && Math.abs(x - this.cx[this.index]) < this.slot * 0.5;
    this.lift.forEach((s, k) => {
      const ic = this.icons[k]; if (k === this.fab || !ic) return;
      s.to = k === this.index && near ? 1 : 0;
      const was = s.x, l = s.step(dt), z = this.sq[k].step(dt);
      if (s.to === 0 && was > 0.1 && l <= 0.1) this.sq[k].x = 0.72;   // the old icon lands back in the row: squash
      const sc = 1 + l * 0.1;
      ic.style.transform = Math.abs(l) < 0.002 && Math.abs(z - 1) < 0.002 ? '' : `translate(${f(k === this.index ? l * (x - this.cx[k]) : 0)}px, ${f(l * (this.cy - this.iy[k]))}px) scale(${f3(sc / z)}, ${f3(sc * z)})`;
    });
    if (this.fab >= 0) {
      const y = this.fy.step(dt), z = this.fq.step(dt), dy = (1 - z) * this.RF * 0.5, ic = this.icons[this.fab];
      this.fabG.setAttribute('transform', `translate(${f(this.cx[this.fab])} ${f(y + dy)}) scale(${f3(1 / z)} ${f3(z)})`);
      if (ic) ic.style.transform = `translate(0px, ${f(y + dy - this.iy[this.fab])}px) scale(${f3(1 / z)}, ${f3(z)})`;
    }
    const h = this.hy.step(dt); this.style.translate = h > 0.002 ? `0 ${f(h * this.hideBy)}px` : '';
    if (this.pending && o > 0.9 && Math.abs(x - sx.to) < 3 && Math.abs(sx.v) < 80) { this.pending = false; this.href ? this.follow() : this.beat(); }
    if (!this.pending && this.all.every(rest)) this.sleep();
  }
}
fx.define('sakuga-tabbar', SakugaTabbar);
})();
