// Sakuga Pagination: page numbers with previous and next, folding long runs into …. The current page is raised like a picked tab.
// Turning a page is the beat: the new page pops up a size too big and settles, ペラッ lands over it with a puff on the side it came
// from and wedges above it.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, clamp, puff, ticks, sfx, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const ARROW = (d) => icon(d[1] === '1' ? 'chevron-left' : 'chevron-right', { size: 16 }, `<svg viewBox="0 0 16 16" aria-hidden="true"><path d="${d}"/></svg>`);
// the list of pages to show, with 0 for a gap
const pages = (p, n, sib) => { const out = []; for (let i = 1; i <= n; i++) if (i === 1 || i === n || Math.abs(i - p) <= sib || (p <= sib + 2 && i <= sib * 2 + 3) || (p >= n - sib - 1 && i >= n - sib * 2 - 2)) out.push(i); else if (out[out.length - 1] !== 0) out.push(0); return out; };

class SakugaPagination extends fx.Base {
  static observedAttributes = ['page', 'total'];
  static css = `
    :host { display: block; width: 100%; container-type: inline-size; }
    ul { display: flex; flex-wrap: wrap; align-items: center; justify-content: center; gap: 4px; margin: 0; padding: 6px 0 0; list-style: none; }
    button { display: grid; place-items: center; min-width: 38px; height: 40px; padding: 0 6px; border: 2.4px solid transparent; border-radius: 12px; background: none; font: 700 15px/1 -apple-system, "Segoe UI", system-ui, sans-serif; font-variant-numeric: tabular-nums; cursor: pointer; will-change: transform; }
    button:hover:not(:disabled) { border-color: var(--sk-ink); }
    button[aria-current] { border-color: var(--sk-ink); background: var(--sk-pri); color: var(--sk-pri-ink, #1d1a4a);  font: italic 800 16px/1 ${DISP}; box-shadow: 3px 4px 0 var(--sk-soft); translate: 0 -4px; }
    button.ar { gap: 4px; display: flex; align-items: center; padding: 0 12px; border-color: var(--sk-ink); background: var(--sk-card); font: italic 800 14px/1 ${DISP}; }
    button:disabled { opacity: .35; cursor: default; }
    svg:not(.sk-icon) { width: 14px; height: 14px; fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; }
    .gap { min-width: 18px; text-align: center; color: var(--sk-dim); font-weight: 800; }
    @container (max-width: 460px) { .ar span { position: absolute; width: 1px; height: 1px; overflow: hidden; clip-path: inset(50%); } button.ar { padding: 0 9px; } ul { gap: 2px; } button { min-width: 32px; padding: 0 4px; } .gap { min-width: 12px; } }`;
  get page() { return clamp(Math.round(+this.getAttribute('page') || 1), 1, this.total); }
  set page(n) { this.setAttribute('page', n); }
  get total() { return Math.max(1, Math.round(+this.getAttribute('total') || 1)); }
  attributeChangedCallback() { if (this.ready && !this.busy) this.draw(); }
  render() { return `<nav aria-label="${esc(this.getAttribute('label') || 'Pagination')}" part="nav"><ul></ul></nav>`; }
  setup() {
    this.s = new Spring(1, 520, 12);
    this.$('ul').addEventListener('click', (e) => { const b = e.target.closest('button'); if (b && !b.disabled) this.go(+b.dataset.p, b.dataset.k); });
    this.draw();
  }
  draw(focusKey) {
    const p = this.page, n = this.total, sib = +(this.getAttribute('siblings') || 1);
    this.$('ul').innerHTML = `<li><button class="ar" type="button" data-p="${p - 1}" data-k="prev" aria-label="Previous page"${p <= 1 ? ' disabled' : ''}>${ARROW('M10 3L5 8l5 5')}<span>Prev</span></button></li>`
      + pages(p, n, sib).map((i) => (i ? `<li><button type="button" data-p="${i}" data-k="${i}" aria-label="Page ${i}"${i === p ? ' aria-current="page"' : ''}>${i}</button></li>` : '<li class="gap" aria-hidden="true">…</li>')).join('')
      + `<li><button class="ar" type="button" data-p="${p + 1}" data-k="next" aria-label="Next page"${p >= n ? ' disabled' : ''}><span>Next</span>${ARROW('M6 3l5 5-5 5')}</button></li>`;
    this.cur = this.$('[aria-current]');
    if (focusKey) (this.$(`[data-k="${focusKey}"]:not(:disabled)`) || this.cur)?.focus();
  }
  // turn to page n. key: which button to keep focus on
  go(n, key) {
    const was = this.page; n = clamp(n, 1, this.total); if (n === was) return;
    this.busy = true; this.setAttribute('page', n); this.busy = false; this.draw(key);
    this.s.x = 0.4; const c = at(this.cur), d = Math.sign(n - was);
    puff(c.x - d * (c.w / 2 + 8), c.y + 6, { size: 7, n: 3, vx: -d * 22, life: 0.55 }); ticks(c.x, c.y - c.h / 2 - 6, { dir: -Math.PI / 2, n: 3, r: 4, len: 12, fan: 0.5 });
    sfx(fx.WORDS.pera ? 'pera' : 'pon', c.x + 14, c.y - 46, { size: 78, rot: 0.1 * d, life: 0.75, ...(fx.WORDS.pera ? {} : hollow()) });
    this.dispatchEvent(new CustomEvent('change', { bubbles: true, detail: { page: n } }));
  }
  frame(dt) { const y = this.s.step(dt); if (this.cur) this.cur.style.transform = Math.abs(y - 1) < 0.002 && Math.abs(this.s.v) < 0.02 ? '' : `scale(${1 + (1 - y) * 0.5}, ${y})`; }
}
fx.define('sakuga-pagination', SakugaPagination);
})();
