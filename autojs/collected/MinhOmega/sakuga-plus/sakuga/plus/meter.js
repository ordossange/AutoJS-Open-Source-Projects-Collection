// Sakuga Meter: a two-sided split bar, left votes against right votes (Buy or Bye: Thông qua vs Từ chối).
// Plain at rest. A change is the beat: the divider springs to the new split, leaning into the move and wobbling as it settles,
// the winning side's end gets wedges, and if the lead changed hands a hollow ポン lands over the new leader.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, clamp, ticks, wob, sfx, hollow } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';

class SakugaMeter extends fx.Base {
  static observedAttributes = ['yes', 'no', 'yes-label', 'no-label'];
  static css = `
    :host { display: block; width: var(--sk-meter-width, 340px); max-width: 100%; min-width: 0; --yes: var(--sk-pri); --no: var(--sk-card); }
    .top { display: flex; justify-content: space-between; align-items: baseline; gap: 10px; margin-bottom: 8px; }
    .side { display: flex; align-items: baseline; gap: 6px; min-width: 0; } .side.r { flex-direction: row-reverse; text-align: right; }
    .lb { font: italic 800 15px/1.2 ${DISP}; letter-spacing: -.01em; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
    .ct { font: italic 900 20px/1 ${DISP}; font-variant-numeric: tabular-nums; } .pc { color: var(--sk-dim); font-size: 13px; font-weight: 700; font-variant-numeric: tabular-nums; }
    .lead .ct { color: var(--sk-ink); text-decoration: underline 3px var(--sk-acc); text-underline-offset: 4px; }
    .bar { position: relative; height: 26px; border: var(--sk-bw) solid var(--sk-ink); border-radius: 13px; background: var(--no); box-shadow: 4px 5px 0 var(--sk-soft); }
    .no { position: absolute; inset: 0; border-radius: 10px; background: radial-gradient(circle, var(--sk-soft) 1.7px, transparent 2px) 0 0 / 7px 7px; }
    .yes { position: absolute; left: 0; top: 0; bottom: 0; width: calc(var(--s) * 100%); border-radius: 10px 0 0 10px; background: var(--yes); }
    .yes::before { content: ""; position: absolute; top: 4px; left: 12px; width: 8px; height: 7px; border-radius: 2px; background: #fff; transform: skewX(-28deg); opacity: .9; }
    .div { position: absolute; top: -9px; bottom: -9px; left: calc(var(--s) * 100%); width: 10px; margin-left: -5px; border: 2.6px solid var(--sk-ink); border-radius: 6px; background: var(--sk-card); transform-origin: 50% 100%; will-change: transform; }`;
  get yes() { return Math.max(0, +this.getAttribute('yes') || 0); }
  set yes(n) { this.setAttribute('yes', n); }
  get no() { return Math.max(0, +this.getAttribute('no') || 0); }
  set no(n) { this.setAttribute('no', n); }
  share() { const t = this.yes + this.no; return t ? this.yes / t : 0.5; }
  attributeChangedCallback() { if (this.ready) this.update(false); }
  render() {
    const side = (k, cls) => `<span class="side ${cls}"><span class="lb"></span><span class="ct"></span><span class="pc"></span></span>`;
    return `<div class="m" role="group" part="meter" aria-label="${esc(this.getAttribute('label') || 'Votes')}"><div class="top">${side('yes', 'l')}${side('no', 'r')}</div><div class="bar" part="bar" aria-hidden="true"><i class="no"></i><i class="yes"></i><span class="div" part="divider"></span></div></div>`;
  }
  setup() { this.bar = this.$('.bar'); this.dv = this.$('.div'); this.s = new Spring(0.5, 140, 11); this.tilt = new Spring(0, 220, 6); this.update(true); }
  update(quiet) {
    const y = this.yes, n = this.no, t = y + n, f = this.share(), [L, Rt] = this.$$('.side'), lead = y > n ? 1 : n > y ? -1 : 0;
    const fill = (el, label, c, p) => { el.querySelector('.lb').textContent = label; el.querySelector('.ct').textContent = c; el.querySelector('.pc').textContent = t ? Math.round(p * 100) + '%' : ''; };
    fill(L, this.getAttribute('yes-label') || 'Yes', y, f); fill(Rt, this.getAttribute('no-label') || 'No', n, 1 - f);
    L.classList.toggle('lead', lead > 0); Rt.classList.toggle('lead', lead < 0);
    if (quiet) { this.s.x = this.s.to = f; this.lead = lead; return; }
    const d = f - this.s.to; this.s.to = f; this.tilt.v += clamp(d * 1400, -260, 260);
    if (lead) { const c = at(this.bar, lead > 0 ? 0 : 1, 0.5); ticks(c.x + lead * 8, c.y, { dir: lead > 0 ? Math.PI : 0, n: 3, r: 18, len: 10, fan: 0.5, life: 0.45 }); }
    if (lead && lead !== this.lead) { const c = at(lead > 0 ? L : Rt); sfx('pon', c.x, c.y - 34, { size: 70, life: 0.75, ...hollow() }); }
    this.lead = lead;
  }
  frame(dt) {
    const s = this.s, x = clamp(s.step(dt), 0, 1), a = this.tilt.step(dt) - s.v * 30, still = Math.abs(x - s.to) < 0.0005 && Math.abs(s.v) < 0.001 && Math.abs(a) < 0.05;
    if (still && this.wasStill) return; this.wasStill = still;
    this.$('.m').style.setProperty('--s', x.toFixed(4)); this.dv.style.transform = still ? '' : `rotate(${clamp(a, -24, 24).toFixed(2)}deg)`;
    if (still) { const c = at(this.dv); if (this.moved) { wob(c.x - 8, c.y, { dir: -1, r: 9, life: 0.35 }); wob(c.x + 8, c.y, { dir: 1, r: 9, life: 0.35 }); } this.moved = false; } else this.moved = true;
  }
}
fx.define('sakuga-meter', SakugaMeter);
})();
