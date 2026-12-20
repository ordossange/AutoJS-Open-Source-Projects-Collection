// Sakuga Separator: a drawn rule between things, horizontal or vertical, with an optional word in the middle. It does not move.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { esc } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaSeparator extends fx.Base {
  static css = `
    :host { display: block; margin: 14px 0; }
    .s { display: flex; align-items: center; gap: 12px; color: var(--sk-dim); font: italic 800 13px/1 ${DISP}; letter-spacing: .03em; text-transform: uppercase; }
    .s::before, .s::after { content: ""; flex: 1; height: 2.4px; border-radius: 2px; background: var(--sk-ink); }
    .s:not(.w)::after { display: none; } .s:not(.w) { gap: 0; }
    :host([orientation=vertical]) { display: inline-block; align-self: stretch; margin: 0 10px; vertical-align: middle; }
    :host([orientation=vertical]) .s { flex-direction: column; height: 100%; min-height: 1.4em; } :host([orientation=vertical]) .s::before, :host([orientation=vertical]) .s::after { width: 2.4px; height: auto; }`;
  render() {
    const v = this.getAttribute('orientation') === 'vertical', label = this.getAttribute('label') || '';
    if (!this.hasAttribute('decorative')) { this.setAttribute('role', 'separator'); if (v) this.setAttribute('aria-orientation', 'vertical'); }
    return `<div class="s${label ? ' w' : ''}" part="separator">${label ? `<span>${esc(label)}</span>` : ''}</div>`;
  }
}
fx.define('sakuga-separator', SakugaSeparator);
})();
