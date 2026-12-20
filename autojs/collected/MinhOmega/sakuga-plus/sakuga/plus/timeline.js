// Sakuga Timeline: a vertical list of events on an ink line, each on a drawn node (light tone over shadow tone, ink outline).
// state="done" nodes are filled with a check, state="current" is the pink one, the rest are hollow and joined by a dashed line.
// The first time it comes on screen the line draws down and the nodes pop on in turn; the current one lands with wedges and a glint.
// Each child is one event: <div time="09:00" heading="Posted">what happened</div>; its content stays yours (slotted).
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, ticks, kira } = fx;
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaTimeline extends fx.Base {
  static fromChildren = true;
  static css = `
    :host { display: block; }
    ol { margin: 0; padding: 0; list-style: none; }
    li { position: relative; display: grid; grid-template-columns: 30px 1fr; column-gap: 14px; padding-bottom: 20px; }
    li:last-child { padding-bottom: 0; }
    li::before { content: ""; position: absolute; left: 13.8px; top: 28px; bottom: 0; width: 2.4px; background: var(--sk-ink); transform-origin: 50% 0; transform: scaleY(var(--ln, 1)); }
    li.todo::before, li.current::before { background: none; border-left: 2.4px dashed var(--sk-track); width: 0; }
    li:last-child::before { display: none; }
    .n { position: relative; z-index: 1; display: grid; place-items: center; width: 30px; height: 30px; border: 2.6px solid var(--sk-ink); border-radius: 50%; background: var(--sk-card); box-shadow: inset -3px -3px 0 var(--sk-soft); will-change: transform; }
    .done .n { background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a); box-shadow: inset -3px -3px 0 #7471e0; } .current .n { background: var(--sk-acc); box-shadow: 0 0 0 4px var(--sk-card), 0 0 0 6.5px var(--sk-acc); }
    .todo .n { border-style: dashed; box-shadow: none; }
    .n { color: var(--sk-ink); } .n svg:not(.sk-icon) { width: 14px; height: 14px; fill: none; stroke: var(--sk-ink); stroke-width: 3.2; stroke-linecap: round; stroke-linejoin: round; }
    .c { padding-top: 3px; min-width: 0; will-change: transform; }
    time { display: block; color: var(--sk-dim); font-size: 12.5px; font-weight: 700; letter-spacing: .02em; }
    h4 { margin: 1px 0 2px; font: italic 800 16.5px/1.25 ${DISP}; letter-spacing: -.01em; } h4:empty { display: none; }
    ::slotted(*) { color: var(--sk-ink); font-size: 14px; }`;
  render() {
    const items = [...this.children]; items.forEach((c, i) => { c.slot = 'i' + i; });
    return `<ol part="list">${items.map((c, i) => { const st = /^(done|current)$/.test(c.getAttribute('state')) ? c.getAttribute('state') : 'todo';
      return `<li class="${st}"${st === 'current' ? ' aria-current="step"' : ''}><span class="n" aria-hidden="true">${st === 'done' ? icon('check', { size: 16 }, '<svg viewBox="0 0 14 14"><path d="M2.5 7.5l3 3 6-7"/></svg>') : ''}</span><div class="c">${c.getAttribute('time') ? `<time>${esc(c.getAttribute('time'))}</time>` : ''}<h4 role="heading" aria-level="${Math.min(6, Math.max(2, +this.getAttribute('level') || 3))}">${esc(c.getAttribute('heading') || '')}</h4><slot name="i${i}"></slot>${st === 'done' ? '<span class="sr">(done)</span>' : st === 'current' ? '<span class="sr">(now)</span>' : ''}</div></li>`; }).join('')}</ol>`;
  }
  setup() {
    this.items = this.$$('li').map((li) => ({ li, n: li.querySelector('.n'), c: li.querySelector('.c'), s: new Spring(1, 420, 11), ln: new Spring(1, 120, 16) })); this.on = false;
    if (fx.calm) return; this.items.forEach((it) => { it.s.x = it.s.to = 0; it.ln.x = it.ln.to = 0; }); this.paint();
    new IntersectionObserver((es, o) => { if (es.some((e) => e.isIntersecting)) { o.disconnect(); this.play(); } }, { threshold: 0.3 }).observe(this);
  }
  // pop the nodes on again, one after another
  play() {
    this.on = true; this.items.forEach((it, i) => { it.s.x = 0; it.ln.x = 0; later(i * 140, () => {
      it.s.to = 1; later(90, () => { it.ln.to = 1; });
      if (it.li.classList.contains('current')) later(160, () => { const c = at(it.n); ticks(c.x, c.y, { dir: -0.5, n: 3, r: 20, len: 10, life: 0.45 }); kira(c.x + 18, c.y - 16, { r: 8 }); });
    }); });
    this.until = fx.now + this.items.length * 0.14 + 1.2;
  }
  paint() {
    for (const it of this.items) { const k = Math.max(0, it.s.x); it.n.style.transform = Math.abs(k - 1) < 0.002 ? '' : `scale(${k.toFixed(3)})`; it.c.style.transform = Math.abs(k - 1) < 0.002 ? '' : `translateX(${((1 - k) * 14).toFixed(2)}px)`; it.li.style.setProperty('--ln', Math.max(0, it.ln.x).toFixed(3)); }
  }
  frame(dt) { if (!this.on) return; for (const it of this.items) { it.s.step(dt); it.ln.step(dt); } this.paint(); if (fx.now > this.until) { this.on = false; this.items.forEach((it) => { it.s.x = 1; it.ln.x = 1; }); this.paint(); } }
}
fx.define('sakuga-timeline', SakugaTimeline);
})();
