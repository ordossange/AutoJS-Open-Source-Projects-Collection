// Sakuga Countdown: the time left, in panels (days, hours, minutes, seconds). Plain while there is time.
// The last ten seconds beat like a heart: ドキドキ once, then every second the panels thump and the seconds panel goes pink.
// Zero is the hit: a burst behind it, バン, crystals, and sakuga:done.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, burst, shards, ticks, sfx } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const word = (w, alt) => (fx.WORDS[w] ? w : alt);

class SakugaCountdown extends fx.Base {
  static observedAttributes = ['to', 'seconds', 'units', 'done-label', 'label'];
  static css = `
    .c { display: flex; align-items: flex-start; gap: 6px; will-change: transform; }
    .u { display: flex; flex-direction: column; align-items: center; gap: 4px; } .u[hidden] { display: none; }
    b { min-width: 54px; padding: 8px 6px 7px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); box-shadow: 4px 5px 0 var(--sk-soft); text-align: center; font: italic 900 28px/1 ${DISP}; font-variant-numeric: tabular-nums; letter-spacing: -.02em; }
    small { color: var(--sk-dim); font: 700 11px/1 -apple-system, "Segoe UI", system-ui, sans-serif; text-transform: uppercase; letter-spacing: .06em; }
    .col { padding-top: 6px; font: italic 900 26px/1 ${DISP}; color: var(--sk-ink); } .col[hidden] { display: none; }
    .hot .s b { background: var(--sk-acc); color: var(--sk-on-acc, #fff); box-shadow: 4px 5px 0 var(--sk-ink); }
    .fin { margin: 10px 0 0; text-align: center; font: italic 800 16px/1.2 ${DISP}; letter-spacing: -.01em; } .fin[hidden] { display: none; }
    .zero b { background: var(--sk-ink); color: var(--sk-card, #fff); box-shadow: none; }`;
  get remaining() { return Math.max(0, Math.ceil(((this.end || 0) - Date.now()) / 1000)); }
  attributeChangedCallback(n) { if (!this.ready) return; if (n === 'units') this.$$('small').forEach((e, i) => { e.textContent = this.units()[i]; }); else if (n === 'label') this.box.setAttribute('aria-label', this.getAttribute('label') || 'Time left'); else if (n === 'done-label') this.finish(); else this.start(); }
  // the four unit labels: the units attribute (comma list: days,hours,minutes,seconds) over the English defaults
  units() { const u = (this.getAttribute('units') || '').split(',').map((x) => x.trim()); return ['days', 'hrs', 'min', 'sec'].map((d, i) => u[i] || d); }
  // at zero: the ink panels and, if there is one, the done-label under them
  finish() { const z = this.armed && this.remaining === 0, f = this.$('.fin'), t = this.getAttribute('done-label') || ''; this.box.classList.toggle('zero', z); f.textContent = t; f.hidden = !(z && t); }
  render() {
    const u = (k, i) => `<span class="u ${k}"><b>00</b><small>${esc(this.units()[i])}</small></span>`;
    return `<div class="c" role="timer" part="countdown" aria-label="${esc(this.getAttribute('label') || 'Time left')}">${u('d', 0)}<span class="col d" aria-hidden="true">:</span>${u('h', 1)}<span class="col h" aria-hidden="true">:</span>${u('m', 2)}<span class="col" aria-hidden="true">:</span>${u('s', 3)}</div><p class="fin" part="done-label" role="status" hidden></p>`;
  }
  setup() { this.box = this.$('.c'); this.back = this.backLayer(); this.beat = new Spring(1, 520, 11); this.start(); }
  // start counting again: to a date (the to attribute), or n seconds from now (the seconds attribute, or the argument)
  start(seconds) {
    const to = this.getAttribute('to'), sec = seconds ?? this.getAttribute('seconds');
    this.end = sec != null ? Date.now() + +sec * 1000 : to ? new Date(isNaN(+to) ? to : +to).getTime() : Date.now();
    this.armed = sec != null || !!to; this.last = null; this.fired = this.remaining === 0; this.doki = false; this.box.classList.remove('hot'); this.finish(); this.tick();
  }
  tick() {
    const r = this.remaining; if (r === this.last) return; const was = this.last; this.last = r;
    const d = Math.floor(r / 86400), h = Math.floor(r / 3600) % 24, m = Math.floor(r / 60) % 60, s = r % 60, set = (k, v) => { this.$(`.${k} b`).textContent = String(v).padStart(2, '0'); };
    set('d', d); set('h', h); set('m', m); set('s', s);
    this.$$('.d').forEach((e) => { e.hidden = !d; }); this.$$('.h').forEach((e) => { e.hidden = !d && !h; });
    if (was === null) return;
    if (r <= 10 && r > 0) {
      this.box.classList.add('hot'); this.beat.x = 1.1; this.beat.v = 3;
      if (!this.doki) { this.doki = true; const c = at(this.box, 1, 0); sfx(word('doki', 'don'), c.x + 4, c.y - 44, { size: 96, rot: 0.1, life: 1.4, ...(fx.WORDS.doki ? {} : fx.hollow()) }); }
    }
    if (r === 0 && !this.fired) {
      this.fired = true; this.box.classList.remove('hot'); this.finish(); this.beat.x = 1.25; const c = at(this.box);
      burst(c.x, c.y, { r: Math.min(140, c.w * 0.6), spikes: 15, life: 0.5, layer: this.back }); shards(c.x, c.y, { n: 10, speed: 240, size: 7, arc: 6.28 });
      ticks(c.x, c.y - c.h / 2, { dir: -Math.PI / 2, n: 5, r: 14, len: 14, fan: 0.45 }); sfx(word('ban', 'don'), c.x, c.y - c.h / 2 - 44, { size: 130, rot: -0.1, life: 1 });
      this.emit('sakuga:done');
    }
  }
  frame(dt) { this.tick(); const y = this.beat.step(dt); this.box.style.transform = Math.abs(y - 1) < 0.002 && Math.abs(this.beat.v) < 0.02 ? '' : `scale(${y})`; }
}
fx.define('sakuga-countdown', SakugaCountdown);
})();
