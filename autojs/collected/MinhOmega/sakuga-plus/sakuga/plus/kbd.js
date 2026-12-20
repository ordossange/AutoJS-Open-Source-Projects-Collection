// Sakuga Kbd: a keycap for a shortcut. Plain at rest. Give it key="k" and it goes down while that key is held on the page, and
// springs back up when it is let go.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring } = fx;

class SakugaKbd extends fx.Base {
  static css = `
    kbd { display: inline-flex; align-items: center; justify-content: center; min-width: 26px; height: 26px; padding: 0 7px; border: 2px solid var(--sk-ink); border-bottom-width: 4.5px; border-radius: 7px; background: var(--sk-card); color: var(--sk-ink); font: 700 12.5px/1 ui-monospace, "SF Mono", Menlo, Consolas, monospace; white-space: nowrap; will-change: transform; }
    kbd.down { border-bottom-width: 2px; margin-top: 2.5px; background: var(--sk-soft); }`;
  render() { return '<kbd part="key"><slot></slot></kbd>'; }
  setup() {
    this.k = this.$('kbd'); this.s = new Spring(1, 600, 13);
    const key = () => (this.getAttribute('key') || '').toLowerCase(), hit = (e) => key() && e.key.toLowerCase() === key();
    addEventListener('keydown', (e) => { if (hit(e) && !e.repeat) { this.k.classList.add('down'); this.s.x = 0.8; } });
    addEventListener('keyup', (e) => { if (hit(e)) { this.k.classList.remove('down'); this.s.x = 1.15; } });
  }
  frame(dt) { const y = this.s.step(dt); this.k.style.transform = Math.abs(y - 1) < 0.002 && Math.abs(this.s.v) < 0.02 ? '' : `scale(${1 + (1 - y) * 0.4}, ${y})`; }
}
fx.define('sakuga-kbd', SakugaKbd);
})();
