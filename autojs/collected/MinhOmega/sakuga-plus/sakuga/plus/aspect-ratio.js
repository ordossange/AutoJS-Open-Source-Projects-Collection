// Sakuga Aspect Ratio: holds its content to a ratio (ratio="16/9"); an image, video or iframe inside fills it. It does not move.
// With framed it is drawn as a manga panel: ink border, rounded corners, the lavender shadow.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');

class SakugaAspectRatio extends fx.Base {
  static observedAttributes = ['ratio'];
  static css = `
    :host { display: block; aspect-ratio: var(--ratio, 1); overflow: hidden; }
    :host([framed]) { border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); box-shadow: var(--sk-sh); overflow: clip; overflow-clip-margin: 12px; }
    :host([framed]) .r { border-radius: calc(var(--sk-r) - 3px); overflow: hidden; }
    .r { width: 100%; height: 100%; }
    ::slotted(img), ::slotted(video), ::slotted(iframe), ::slotted(canvas) { display: block; width: 100%; height: 100%; object-fit: cover; border: 0; }`;
  attributeChangedCallback(_, __, v) { const [a, b] = String(v || '1').split(/[/:]/).map(Number); this.style.setProperty('--ratio', a > 0 ? (b > 0 ? a / b : a) : 1); }
  render() { return '<div class="r" part="frame"><slot></slot></div>'; }
}
fx.define('sakuga-aspect-ratio', SakugaAspectRatio);
})();
