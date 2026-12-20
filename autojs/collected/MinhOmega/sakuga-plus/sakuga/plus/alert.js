// Sakuga Alert: a callout for info, success, warning and danger. Plain once it is on the page; the arrival is the beat.
// It drops in stretched tall, squashes onto its spot and settles. On the hit: info gets wedges and a hollow ポン, success a burst
// behind the icon and バン, warning a zigzag and ビリビリ, danger a shake and ガーン. Dismiss: it shrinks to nothing, the space
// closes up, and it is removed.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, puff, burst, ticks, sfx, wob, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const word = (w, alt) => (fx.WORDS[w] ? w : alt);
// a Sakuga icon (/sakuga/plus/icon.js) when it is loaded, else the drawn fallback in a bubble
const icon = (n, o, fb) => window.SakugaIcons?.svg(n, { tone: 'line', ...o }) || fb;
const GLYPH = { info: 'info', success: 'approve', warning: 'warning', danger: 'error' };
const ICON = { info: '<circle cx="12" cy="12" r="0.1"/><path d="M12 11v6.5M12 7.2v.1"/>', success: '<path d="M6.5 12.5l3.6 3.6L17.5 8.3"/>',
  warning: '<path d="M12 7.5v6M12 17.2v.1"/>', danger: '<path d="M8.2 8.2l7.6 7.6M15.8 8.2l-7.6 7.6"/>' };

class SakugaAlert extends fx.Base {
  static observedAttributes = ['variant', 'heading'];
  static css = `
    :host { display: block; transform-origin: 50% 0; }
    .box { display: grid; grid-template-columns: auto 1fr auto; gap: 12px; align-items: start; padding: 14px 14px 14px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: 6px 7px 0 var(--a); will-change: transform; }
    :host, :host([variant=info]) { --a: var(--sk-soft); --ai: var(--sk-ink); }
    :host([variant=success]) { --a: var(--sk-pri); --ai: var(--sk-ink); }
    :host([variant=warning]) { --a: var(--sk-acc); --ai: var(--sk-on-acc, #fff); }
    :host([variant=danger]) { --a: var(--sk-ink); --ai: var(--sk-card, #fff); }
    .ic { display: grid; place-items: center; width: 34px; height: 34px; color: var(--sk-ink); }
    .ic.fb { border: 2.6px solid var(--sk-ink); border-radius: 50%; background: var(--a); }
    :host([variant=warning]) .ic.fb { border-radius: 9px; transform: rotate(45deg); } :host([variant=warning]) .ic.fb svg { transform: rotate(-45deg); }
    .ic.fb svg { width: 20px; height: 20px; fill: none; stroke: var(--ai); stroke-width: 3.2; stroke-linecap: round; stroke-linejoin: round; }
    .t { margin: 5px 0 2px; font: italic 800 17px/1.2 ${DISP}; letter-spacing: -.01em; }
    .d { color: var(--sk-ink); font-size: 14.5px; }
    .x { display: none; width: 32px; height: 32px; margin: -2px -4px 0 0; padding: 0; border: 0; border-radius: 50%; background: none; cursor: pointer; }
    :host([dismissible]) .x { display: grid; place-items: center; }
    .x:hover { background: var(--sk-soft); }
    .x svg:not(.sk-icon) { width: 14px; height: 14px; fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linecap: round; }`;
  get variant() { return ICON[this.getAttribute('variant')] ? this.getAttribute('variant') : 'info'; }
  attributeChangedCallback() { if (!this.ready) return; this.$('.ic').innerHTML = this.glyph(); this.$('.t slot').textContent = this.getAttribute('heading') || ''; this.$('.t').hidden = !this.getAttribute('heading') && !this.$('.t slot').assignedNodes().length; this.$('.box').setAttribute('role', this.kind()); }
  glyph() { const v = this.variant; return icon(GLYPH[v], { size: 32, tone: 'duo', accent: v === 'warning' }, `<svg viewBox="0 0 24 24" aria-hidden="true">${ICON[v]}</svg>`); }
  kind() { return /warning|danger/.test(this.variant) ? 'alert' : 'status'; }
  render() {
    return `<div class="box" part="box" role="${this.kind()}"><span class="ic${window.SakugaIcons ? '' : ' fb'}" part="icon">${this.glyph()}</span>`
      + `<div><div class="t" part="title"${this.getAttribute('heading') ? '' : ' hidden'}><slot name="title">${esc(this.getAttribute('heading') || '')}</slot></div><div class="d"><slot></slot></div></div>`
      + `<button class="x" type="button" part="dismiss" aria-label="Dismiss">${icon('close', { size: 16 }, '<svg viewBox="0 0 14 14" aria-hidden="true"><path d="M2.5 2.5l9 9M11.5 2.5l-9 9"/></svg>')}</button></div>`;
  }
  setup() {
    this.box = this.$('.box'); this.back = this.backLayer();
    this.s = new Spring(1, 380, 11); this.y = new Spring(0, 300, 18); this.sx = new Spring(0, 900, 9); this.gone = new Spring(1, 260, 24); this.closing = false;
    this.$('.x').addEventListener('click', () => this.close());
    this.$('.t slot').addEventListener('slotchange', (e) => { this.$('.t').hidden = !e.target.assignedNodes().length && !this.getAttribute('heading'); });
    if (!this.hasAttribute('quiet')) new IntersectionObserver((es, o) => { if (es.some((e) => e.isIntersecting)) { o.disconnect(); this.show(); } }, { threshold: 0.6 }).observe(this);
  }
  // play the arrival again (it plays by itself the first time the alert is on screen, unless it has the quiet attribute)
  show() {
    this.s.x = 1.32; this.s.v = 0; this.y.x = -26;
    later(70, () => {
      const v = this.variant, c = at(this.$('.ic')), b = at(this.box), wx = Math.min(b.x + b.w / 2 - 60, c.x + 150), wy = b.y - b.h / 2 - 26;
      if (v === 'success') { burst(c.x, c.y, { r: 42, life: 0.4, layer: this.back }); sfx(word('ban', 'don'), wx, wy, { size: 110, life: 0.9 }); }
      else if (v === 'warning') { (fx.zigzag || ((x, y) => wob(x, y, { r: 12 })))(c.x + 22, c.y - 20, { len: 40 }); sfx(word('biri', 'kachi'), wx, wy, { size: 104, life: 0.9 }); ticks(c.x, c.y, { dir: -2.2, n: 3, r: 22, len: 10 }); }
      else if (v === 'danger') { this.sx.v = 520; fx.emanata?.(c.x, c.y, { r: 26 }); sfx(word('gaan', 'don'), wx, wy, { size: 116, rot: 0.06, life: 1 }); }
      else { ticks(c.x, c.y, { dir: -Math.PI / 2, n: 3, r: 20, len: 9 }); sfx('pon', wx, wy, { size: 80, life: 0.8, ...hollow() }); }
    });
  }
  // shrink away, fire close, and leave the page
  close() {
    if (this.closing) return; this.closing = true; this.h0 = this.offsetHeight; this.style.overflow = 'clip'; this.gone.to = 0; const c = at(this.box);
    puff(c.x, c.y, { size: 12, n: 5, life: 0.6 }); later(80, () => fx.WORDS.hyuu && sfx('hyuu', c.x, c.y - c.h / 2 - 18, { size: 70, life: 0.6, ...hollow() }));
  }
  frame(dt) {
    const s = this.s.step(dt), y = this.y.step(dt), x = this.sx.step(dt);
    if (this.closing) { const k = Math.max(0, this.gone.step(dt)); this.style.height = this.h0 * k + 'px'; this.box.style.transform = `scale(${k})`; if (k < 0.02) { this.closing = false; this.emit('close'); this.remove(); } return; }
    const still = Math.abs(s - 1) < 0.002 && Math.abs(this.s.v) < 0.02 && Math.abs(y) < 0.1 && Math.abs(x) < 0.1 && Math.abs(this.sx.v) < 1;
    this.box.style.transform = still ? '' : `translate(${x}px, ${y}px) scale(${1 + (1 - s) * 0.55}, ${s})`;
  }
}
fx.define('sakuga-alert', SakugaAlert);
})();
