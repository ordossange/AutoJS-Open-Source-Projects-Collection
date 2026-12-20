// Sakuga Breadcrumb: the path to the current page, built from the links inside it; the last one is the current page.
// Plain at rest. With max="3" the middle folds into a … button; opening it springs the hidden crumbs in one after another with a puff.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, later } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const SEP = () => icon('chevron-right', { size: 13, cls: 'sep' }, '<svg class="sep" viewBox="0 0 10 16" aria-hidden="true"><path d="M3 2.5l4.5 5.5L3 13.5"/></svg>');

class SakugaBreadcrumb extends fx.Base {
  static fromChildren = true;
  static css = `
    ol { display: flex; flex-wrap: wrap; align-items: center; gap: 4px 6px; margin: 0; padding: 0; list-style: none; font-size: 14.5px; }
    li { display: inline-flex; align-items: center; gap: 6px; will-change: transform; } li[hidden] { display: none; }
    a { color: var(--sk-dim); font-weight: 600; text-decoration: none; border-radius: 4px; } a:hover { color: var(--sk-ink); text-decoration: underline 2.5px var(--sk-soft); text-underline-offset: 4px; }
    [aria-current] { font: italic 800 15px/1.2 ${DISP}; color: var(--sk-ink); text-decoration: underline 3px var(--sk-acc); text-underline-offset: 5px; }
    .sep { color: var(--sk-dim); } .sep:not(.sk-icon) { width: 9px; height: 14px; fill: none; stroke: var(--sk-dim); stroke-width: 2.4; stroke-linecap: round; stroke-linejoin: round; }
    .more { min-width: 30px; height: 26px; padding: 0 6px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); font: 800 14px/1 ${DISP}; cursor: pointer; } .more:hover { background: var(--sk-soft); }`;
  render() {
    const items = [...this.children].map((c) => ({ href: c.getAttribute('href'), text: c.textContent.trim() })), last = items.length - 1;
    const max = +this.getAttribute('max') || 0, fold = max >= 2 && items.length > max;
    const li = (it, i) => `<li${fold && i > 0 && i < last - (max - 2) ? ' hidden class="f"' : ''}>${i === last ? `<span aria-current="page">${esc(it.text)}</span>` : it.href ? `<a href="${esc(it.href)}">${esc(it.text)}</a>` : `<span>${esc(it.text)}</span>`}${i < last ? SEP() : ''}</li>`;
    return `<nav aria-label="${esc(this.getAttribute('label') || 'Breadcrumb')}" part="nav"><ol>${items.map((it, i) => (fold && i === 1 ? `<li class="m"><button class="more" type="button" aria-label="Show ${last - max + 1} more">…</button>${SEP()}</li>` : '') + li(it, i)).join('')}</ol></nav>`;
  }
  setup() {
    this.sp = []; const m = this.$('.more'); if (!m) return;
    m.onclick = () => {
      const hid = this.$$('li.f'), c = at(m); m.parentElement.remove(); puff(c.x, c.y, { size: 7, n: 3, life: 0.5 });
      hid.forEach((li, i) => { li.hidden = false; const s = new Spring(0, 420, 12); li.style.transform = 'scale(0)'; later(i * 60, () => this.sp.push([li, s])); s.to = 1; });
      hid[0]?.querySelector('a,span')?.focus?.();
    };
  }
  frame(dt) {
    this.sp = this.sp.filter(([li, s]) => { const y = s.step(dt), done = Math.abs(y - 1) < 0.002 && Math.abs(s.v) < 0.02; li.style.transform = done ? '' : `scale(${y})`; return !done; });
  }
}
fx.define('sakuga-breadcrumb', SakugaBreadcrumb);
})();
