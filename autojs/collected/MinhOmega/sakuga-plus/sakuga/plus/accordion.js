// Sakuga Accordion: a stack of <sakuga-collapsible> rows in one card. Each row opens the way a collapsible does (spring, spinning
// chevron, フワッ). type="single" keeps one open at a time: opening a row springs the other one shut. Up/Down/Home/End move between rows.
// Needs /sakuga/plus/collapsible.js.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');

class SakugaAccordion extends fx.Base {
  static css = `
    :host { display: block; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); }
    ::slotted(sakuga-collapsible:not(:first-child)) { border-top: 2.4px solid var(--sk-ink); }`;
  get items() { return [...this.children].filter((c) => c.localName === 'sakuga-collapsible'); }
  get value() { return this.items.flatMap((c, i) => (c.hasAttribute('open') ? [c.getAttribute('value') || String(i)] : [])); }
  render() { return '<slot></slot>'; }
  setup() {
    const mark = () => this.items.forEach((c) => c.setAttribute('grouped', ''));
    mark(); this.$('slot').addEventListener('slotchange', mark);
    this.addEventListener('toggle', (e) => {
      if (e.target.parentElement !== this || !e.detail?.open || this.getAttribute('type') === 'multiple') return;
      for (const c of this.items) if (c !== e.target && c.open) c.toggle(false);
    });
    this.addEventListener('keydown', (e) => {
      const items = this.items, i = items.indexOf(e.target), d = { ArrowDown: 1, ArrowUp: -1, Home: -99, End: 99 }[e.key];
      if (i < 0 || !d || e.composedPath()[0].getAttribute?.('part') !== 'trigger') return;
      e.preventDefault(); items[Math.abs(d) > 1 ? (d < 0 ? 0 : items.length - 1) : (i + d + items.length) % items.length].focus();
    });
  }
}
fx.define('sakuga-accordion', SakugaAccordion);
})();
