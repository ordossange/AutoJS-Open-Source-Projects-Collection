// Sakuga Progress Ring: circular progress with the percentage in the middle. The pink arc springs toward each new value, overshooting
// a hair; the number ticks over with it. Reaching the end is the beat: a burst goes off behind the ring, the ring pops, crystals fly,
// ドン! lands above it and it fires sakuga:done once.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, clamp, burst, shards, ticks, sfx } = fx;
const R = 40, C = 2 * Math.PI * R;

class SakugaProgressRing extends fx.Base {
  static observedAttributes = ['value', 'max', 'label'];
  static css = `
    :host { --size: 112px; }
    .w { position: relative; width: var(--size); height: var(--size); will-change: transform; }
    svg { display: block; width: 100%; height: 100%; overflow: visible; transform: rotate(-90deg); }
    .ol { fill: none; stroke: var(--sk-ink); stroke-width: 17; } .tr { fill: none; stroke: var(--sk-card); stroke-width: 10.5; }
    .arc { fill: none; stroke: var(--sk-fill); stroke-width: 10.5; stroke-linecap: butt; }
    .in { fill: var(--sk-chip, #f1f0fb); }
    .n { position: absolute; inset: 0; display: grid; place-items: center; font: italic 900 calc(var(--size) * .22)/1 "Marker Felt", "Chalkboard SE", "Comic Sans MS", -apple-system, "Segoe UI", sans-serif; letter-spacing: -.02em; font-variant-numeric: tabular-nums; }`;
  get max() { return Math.max(1e-9, +(this.getAttribute('max') || 100)); }
  get value() { return clamp(+(this.getAttribute('value') || 0), 0, this.max); }
  set value(n) { this.setAttribute('value', n); }
  attributeChangedCallback(n, _, v) { if (!this.ready) return; if (n === 'label') this.box.setAttribute('aria-label', v || 'Progress'); else this.aim(); }
  render() {
    const z = +this.getAttribute('size'); if (z) this.style.setProperty('--size', z + 'px');
    return `<div class="w" role="progressbar" part="ring" aria-label="${esc(this.getAttribute('label') || 'Progress')}" aria-valuemin="0" aria-valuemax="100"><svg viewBox="-50 -50 100 100" aria-hidden="true"><circle class="in" r="${R - 9}"/><circle class="ol" r="${R}"/><circle class="tr" r="${R}"/><circle class="arc" r="${R}" stroke-dasharray="0 ${C}"/></svg><span class="n" aria-hidden="true">0%</span></div>`;
  }
  setup() { this.box = this.$('.w'); this.arc = this.$('.arc'); this.num = this.$('.n'); this.back = this.backLayer(); this.p = new Spring(0, 120, 15); this.pop = new Spring(1, 420, 10); this.done = false; this.aim(); this.p.x = this.p.to; }
  aim() { const f = this.value / this.max; this.p.to = f; this.box.setAttribute('aria-valuenow', Math.round(f * 100)); if (f < 1) this.done = false; }
  frame(dt) {
    const p = clamp(this.p.step(dt)), s = this.pop.step(dt), key = p.toFixed(4);
    if (key !== this.lastKey) { this.lastKey = key; this.arc.setAttribute('stroke-dasharray', `${(p * C).toFixed(2)} ${C}`); this.num.textContent = Math.round(p * 100) + '%'; }
    this.box.style.transform = Math.abs(s - 1) < 0.002 && Math.abs(this.pop.v) < 0.02 ? '' : `scale(${s})`;
    if (!this.done && this.p.to >= 1 && p > 0.995) {
      this.done = true; this.pop.x = 1.22; const c = at(this.box);
      burst(c.x, c.y, { r: c.w * 0.85, spikes: 15, life: 0.48, layer: this.back }); shards(c.x, c.y, { n: 9, speed: 230, size: 7, life: 0.85, arc: 6.28 });
      ticks(c.x, c.y, { dir: -Math.PI / 2, n: 5, r: c.w / 2 + 8, len: 14, fan: 0.5, life: 0.5 }); sfx('don', c.x + 6, c.y - c.h / 2 - 40, { size: 130, rot: -0.12, life: 1 });
      this.emit('sakuga:done');
    }
  }
}
fx.define('sakuga-progress-ring', SakugaProgressRing);
})();
