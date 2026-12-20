// Sakuga Toaster: stacked notifications, like Sonner. Each toast streaks in from the side as a smear with speed lines and lands in dust.
// success lands with キラッ and glints off its icon; error with ガーン, shock lines and a small shake; info and plain ones with ズザッ
// in dotted letters, like <sakuga-toast>. A promise toast spins until it settles, then turns into success or error with that beat.
// Toasts stack three deep (the older ones peek out behind, smaller) and fan out on springs when you hover or focus the stack; their
// timers pause meanwhile. Swipe one sideways to throw it off; let go early and it springs back. Leaving toasts shrink away.
//   <sakuga-toaster position="bottom-right"></sakuga-toaster>   (optional: SakugaToaster makes one in <body> if there is none)
//   SakugaToaster.show({ title, description, type: 'success' | 'error' | 'info' | 'default', action: { label, onClick }, duration })
//   SakugaToaster.success('Saved'); SakugaToaster.promise(fetch(...), { loading: 'Saving…', success: 'Saved', error: 'Failed' })
// The same methods are on the element: el.show(), el.update(id, opts), el.dismiss(id), el.promise(). show() returns the toast id.
(() => { const fx = window.SakugaFX; if (!fx?.ov) return console.warn('load /sakuga/sakuga.js and /sakuga/plus/_pos.js first');
const { Spring, rnd, esc, at, lines, puff, shards, ticks, sfx, wob, kira, dotted } = fx, { lift, word, icon } = fx.ov;
const SYS = '-apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif';
const ICON = { success: ['approve', '✓'], error: ['error', '!'], info: ['info', 'i'], loading: [], default: [] };
const glyph = (ty) => (ICON[ty][0] ? icon(ICON[ty][0], '', { size: 28, accent: ty === 'error' }) || `<b class="fb">${ICON[ty][1]}</b>` : '');

class SakugaToaster extends fx.Base {
  static css = `
    .region { position: fixed; inset: auto; margin: 0; padding: 0; border: 0; background: none; overflow: visible; width: min(var(--sk-toast-width, 356px), calc(100vw - 32px)); height: var(--h, 0px); color: var(--sk-ink); }
    .region, :host([position=bottom-right]) .region { right: 16px; bottom: 16px; } :host([position=bottom-left]) .region { left: 16px; right: auto; }
    :host([position=top-right]) .region { top: 16px; bottom: auto; } :host([position=top-left]) .region { top: 16px; bottom: auto; left: 16px; right: auto; }
    :host([position$=center]) .region { left: 0; right: 0; margin: 0 auto; } :host([position=top-center]) .region { top: 16px; bottom: auto; }
    ol { margin: 0; padding: 0; list-style: none; }
    .t { position: absolute; left: 0; right: 0; bottom: 0; display: flex; align-items: flex-start; gap: 11px; padding: 12px 12px 12px 14px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card);
      box-shadow: var(--sk-sh); transform-origin: 50% 100%; touch-action: pan-y; user-select: none; -webkit-user-select: none; will-change: transform; }
    :host([position^=top]) .t { top: 0; bottom: auto; transform-origin: 50% 0; }
    .ic { flex: none; display: grid; place-items: center; width: 28px; height: 28px; margin-top: 1px; color: var(--sk-ink); }
    .fb { display: grid; place-items: center; width: 26px; height: 26px; border: 2.4px solid var(--sk-ink); border-radius: 50%; background: var(--sk-soft); font: 900 14px/1 ${SYS}; }
    .t[data-type=default] .ic { display: none; }
    .t[data-type=loading] .ic { width: 24px; height: 24px; margin: 3px 2px 0; border: 3.2px solid var(--sk-track); border-top-color: var(--sk-ink); border-radius: 50%; animation: spin .7s linear infinite; }
    @keyframes spin { to { rotate: 360deg; } }
    .tx { flex: 1; min-width: 0; padding-top: 4px; overflow-wrap: anywhere; } .ti { display: block; font: italic 800 16px/1.2 "Avenir Next", "Nunito", ${SYS}; letter-spacing: -.01em; }
    .de { display: block; margin-top: 3px; color: var(--sk-dim); font: 500 14px/1.35 ${SYS}; }
    .act { flex: none; align-self: center; padding: 7px 12px; border: 2.4px solid var(--sk-ink); border-radius: 10px; background: var(--sk-ink); color: var(--sk-card); font: 800 13px/1 ${SYS}; cursor: pointer; }
    .x { flex: none; display: grid; place-items: center; width: 28px; height: 28px; padding: 0; border: 0; border-radius: 50%; background: none; font-weight: 900; font-size: 14px; cursor: pointer; }`;
  render() { return `<section class="region" part="region" popover="manual" aria-label="${esc(this.getAttribute('label') || 'Notifications')}"><ol aria-live="polite"></ol></section>`; }
  get top() { return (this.getAttribute('position') || '').startsWith('top'); }
  get from() { return (this.getAttribute('position') || '').endsWith('left') ? -1 : 1; }
  setup() {
    const r = this.reg = this.$('.region'); this.ol = this.$('ol'); this.list = []; this.n = 0; this.hov = false; this.foc = false; this.hh = -1;
    r.addEventListener('pointerenter', (e) => { if (e.pointerType === 'mouse') this.hov = true; }); r.addEventListener('pointerleave', () => { this.hov = false; });
    r.addEventListener('focusin', () => { this.foc = true; }); r.addEventListener('focusout', (e) => { if (!r.contains(e.relatedTarget)) this.foc = false; });
  }
  show(o = {}) {
    if (typeof o === 'string') o = { title: o }; if (!this.ol) return;
    if (o.id != null && this.get(o.id)) return this.update(o.id, o);
    const li = document.createElement('li'), f = this.from, t = { id: o.id ?? ++this.n, li, o: { ...o }, st: 'in', x: new Spring(f * 440, 260, 19), y: new Spring(0, 300, 24), sc: new Spring(1, 420, 26), sh: new Spring(0, 1400, 11) };
    li.className = 't'; t.x.v = -f * 1100; t.x.to = 0; if (fx.calm) { t.x.x = 0; t.x.v = 0; }
    this.fill(t); this.ol.prepend(li); this.list.unshift(t); this.swipe(t);
    const r = this.reg; if (r.matches(':popover-open') && !r.matches(':focus-within')) r.hidePopover(); if (!r.matches(':popover-open')) r.showPopover(); lift();
    return t.id;
  }
  get(id) { return this.list.find((t) => t.id === id && t.st !== 'out' && t.st !== 'gone'); }
  fill(t) {
    const o = t.o, ty = ICON[o.type] !== undefined ? o.type : 'default', li = t.li; t.type = ty; li.dataset.type = ty;
    li.innerHTML = `<span class="ic" aria-hidden="true">${glyph(ty)}</span><div class="tx"><b class="ti">${esc(o.title ?? '')}</b>${o.description ? `<span class="de">${esc(o.description)}</span>` : ''}</div>`
      + `${o.action ? `<button class="act" type="button">${esc(o.action.label || 'OK')}</button>` : ''}<button class="x" type="button" aria-label="Dismiss">${icon('close', '✕', { size: 15, tone: 'line' })}</button>`;
    li.querySelector('.x').onclick = () => this.dismiss(t.id);
    if (o.action) li.querySelector('.act').onclick = (e) => { o.action.onClick?.(e); this.dismiss(t.id); };
    t.left = ty === 'loading' ? Infinity : +(o.duration ?? this.getAttribute('duration') ?? 4);
  }
  update(id, o) { const t = this.get(id); if (!t) return; Object.assign(t.o, o); this.fill(t); if (t.st === 'on') this.land(t, true); return id; }
  dismiss(id) {
    const t = this.get(id); if (!t) return; t.st = 'out'; t.sc.to = 0; t.sc.k = 520; t.sc.d = 30;
    const c = at(t.li); puff(c.x, c.y, { size: 9, n: 4, life: 0.5 });
  }
  promise(p, { loading = 'Loading…', success = 'Done', error = 'Something went wrong', description } = {}) {
    const id = this.show({ title: loading, description, type: 'loading' }), msg = (m, v) => (typeof m === 'function' ? m(v) : m);
    Promise.resolve(p).then((v) => this.update(id, { type: 'success', title: msg(success, v) }), (e) => this.update(id, { type: 'error', title: msg(error, e) }));
    return p;
  }
  swipe(t) {
    const li = t.li; let d = null;
    li.addEventListener('pointerdown', (e) => { if (e.button > 0 || e.target.closest('button') || t.st !== 'on') return; d = { x0: e.clientX, lx: e.clientX, lt: performance.now(), vx: 0, on: false }; });
    li.addEventListener('pointermove', (e) => { if (!d) return; const dx = e.clientX - d.x0, now = performance.now();
      if (!d.on && Math.abs(dx) > 6) { d.on = true; try { li.setPointerCapture(e.pointerId); } catch {} t.x.k = 1400; t.x.d = 60; }
      d.vx = d.vx * 0.4 + (e.clientX - d.lx) / Math.max(1, now - d.lt) * 600; d.lx = e.clientX; d.lt = now; if (d.on) t.x.to = dx; });
    const end = () => { if (!d) return; const was = d; d = null; if (!was.on) return; if (performance.now() - was.lt > 90) was.vx = 0; t.x.k = 300; t.x.d = 17;
      const dx = t.x.to, c = at(li);
      if (Math.abs(dx) > 90 || Math.abs(was.vx) > 800) { const s = Math.sign(dx || was.vx); t.st = 'swipe'; t.x.to = s * (li.offsetWidth + 140); t.x.v = s * Math.max(Math.abs(was.vx), 900); lines(c.x - s * c.w / 2, c.y, { n: 6, dir: s > 0 ? Math.PI : 0, len: 60, spread: 18 }); }
      else { t.x.to = 0; wob(c.x + Math.sign(dx) * (c.w / 2 + 6), c.y, { dir: Math.sign(dx) || 1, r: 12 }); } };
    li.addEventListener('pointerup', end); li.addEventListener('pointercancel', end);
  }
  land(t, again) {   // the hit: a toast arrives, or a promise toast settles
    const li = t.li, tf = li.style.transform; li.style.transform = 'none';   // measure where it rests, not mid-smear
    const c = at(li), ic = at(li.querySelector('.ic')), f = this.from, wy = this.top ? c.y + c.h / 2 + 46 : c.y - c.h / 2 - 44; li.style.transform = tf;
    if (!again) { lines(c.x + f * (c.w / 2 + 4), c.y, { n: 9, dir: f > 0 ? 0 : Math.PI, len: 70, spread: 18, life: 0.4 }); for (const u of [0.5, 0.36, 0.2]) puff(c.x + f * c.w * u, c.y + c.h / 2 + 4, { size: rnd(8, 12), n: 4, vx: f * rnd(10, 30), vy: -8, life: rnd(0.7, 1) });
      shards(c.x + f * c.w / 2, c.y + 12, { n: 4, size: 4, dir: f > 0 ? -0.5 : Math.PI + 0.5, arc: 1.6 }); wob(c.x - f * (c.w / 2 + 6), c.y, { dir: -f }); }
    if (t.type === 'success') { sfx(word('kira', 'pon'), c.x - c.w * 0.12, wy, { size: 116, rot: -0.1, life: 0.9 }); fx.sparkles ? fx.sparkles(ic.x, ic.y, { n: 5, r: 26, size: 9 }) : kira(ic.x + 14, ic.y - 14, { r: 12 }); }
    else if (t.type === 'error') { sfx(word('gaan', 'don'), c.x - c.w * 0.12, wy, { size: 140, rot: -0.1, life: 1 }); t.sh.x = 14; t.sh.v = 0; fx.emanata?.(ic.x, ic.y, { r: 18, n: 5, len: 11 }); }
    else if (t.type !== 'loading') { sfx('zuza', c.x - c.w * 0.18, wy, { size: 112, rot: -0.1, ...dotted() }); ticks(c.x - f * (c.w / 2 - 30), c.y + (this.top ? -1 : 1) * (c.h / 2 + 12), { dir: this.top ? -0.5 : 0.5, n: 2, r: 4, len: 16 }); }
  }
  frame(dt) {
    if (!this.list.length) return; const ex = this.hov || this.foc, dir = this.top ? 1 : -1, f = this.from; let i = 0, acc = 0, front = 0;
    for (const t of this.list) {
      const li = t.li, h = li.offsetHeight;
      if (t.st === 'in' || t.st === 'on') {
        t.y.to = dir * (ex ? acc : i * 14); if (i === 0) front = h; t.sc.to = i >= 3 ? 0 : ex ? 1 : 1 - i * 0.06;
        if (t.st === 'on' && !ex && i < 3 && !document.hidden && (t.left -= dt) <= 0) this.dismiss(t.id);
        acc += h + 12; li.style.zIndex = 50 - i; li.inert = i >= 3; i++;
      }
      const x = t.x.step(dt), y = t.y.step(dt), s = Math.max(0, t.sc.step(dt)), k = t.sh.step(dt), st = t.st === 'in' || t.st === 'swipe' ? 1 + Math.min(1.2, Math.abs(t.x.v) * 0.0015) : 1;
      li.style.transform = `translate(${(x + k).toFixed(2)}px, ${y.toFixed(2)}px) scale(${(s * st).toFixed(4)}, ${(s / Math.sqrt(st)).toFixed(4)})`;
      if (t.st === 'in') { const c = at(li); if (Math.random() < 0.8) lines(c.x + f * (c.w / 2 + 6), c.y + rnd(-14, 14), { n: 1, dir: f > 0 ? 0 : Math.PI, len: 80, spread: 2, life: 0.22 });
        if (Math.abs(x) < 10) { t.st = 'on'; this.land(t); } }
      if ((t.st === 'out' && s < 0.03) || (t.st === 'swipe' && Math.abs(x) > li.offsetWidth + 100)) t.st = 'gone';
    }
    for (const t of this.list) if (t.st === 'gone') t.li.remove(); this.list = this.list.filter((t) => t.st !== 'gone');
    const H = Math.round(ex ? acc - 12 : front); if (H !== this.hh) { this.hh = H; this.reg.style.setProperty('--h', Math.max(0, H) + 'px'); }
    if (!this.list.length && this.reg.matches(':popover-open')) this.reg.hidePopover();
  }
}
fx.define('sakuga-toaster', SakugaToaster);
const api = window.SakugaToaster = {
  get el() { return document.querySelector('sakuga-toaster') || document.body.appendChild(document.createElement('sakuga-toaster')); },
  show: (o) => api.el.show(o), update: (id, o) => api.el.update(id, o), dismiss: (id) => api.el.dismiss(id), promise: (p, o) => api.el.promise(p, o),
  success: (title, o) => api.show({ ...o, title, type: 'success' }), error: (title, o) => api.show({ ...o, title, type: 'error' }), info: (title, o) => api.show({ ...o, title, type: 'info' }),
};
})();
