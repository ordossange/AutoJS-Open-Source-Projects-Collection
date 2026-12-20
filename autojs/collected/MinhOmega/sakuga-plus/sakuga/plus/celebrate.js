// Sakuga Celebrate: the big moment (post published, decision made). SakugaCelebrate.fire(el, kind) on any element, or
// <sakuga-celebrate> around content and el.fire(kind). Focus lines rush in on it, a burst goes off, confetti flies, and one word lands:
// ジャーン for publish, バン for a decision (buy / bye); pass {word: false} when something else already says one. Nothing changes on the page; it only decorates. Off under reduced motion.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { at, later, rnd, burst, shards, puff, sfx, kira, ticks } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);

function fire(el, kind = 'publish', { word = true } = {}) {
  if (!el?.getBoundingClientRect) return; const c = at(el), top = c.y - Math.min(c.h / 2, 120), big = kind !== 'small';
  fx.focus ? fx.focus(c.x, c.y, { n: 60, r: Math.max(90, Math.min(c.w, 360) * 0.6), life: 0.55 }) : ticks(c.x, c.y, { n: 12, r: 60, len: 30, fan: 0.52, dir: 0 });
  burst(c.x, top, { r: big ? 90 : 60, spikes: 15, life: 0.45 });
  later(90, () => {
    if (fx.confetti) { fx.confetti(c.x, top, { n: big ? 40 : 22, speed: 380 }); } else { shards(c.x, top, { n: 12, speed: 260, size: 7, arc: 6.28, grav: 300 }); }
    for (const d of [-1, 1]) puff(c.x + d * Math.min(c.w / 2, 140), top + 10, { size: rnd(11, 15), n: 5, vx: d * 40, life: 0.8 });
  });
  later(320, () => { kira(c.x - 60, top - 30, { r: 11 }); kira(c.x + 70, top - 10, { r: 8 }); });
  const w = kind === 'publish' || kind === 'small' ? W('jaan', 'pon') : W('ban', 'don');
  if (word) sfx(w, c.x + 10, top - 70, { size: big ? 190 : 120, rot: -0.1, life: 1.1 });
}
window.SakugaCelebrate = { fire };

class SakugaCelebrate extends fx.Base {
  static css = ':host { display: block; }';
  render() { return '<slot></slot>'; }
  fire(kind) { fire(this, kind || this.getAttribute('kind') || 'publish'); this.emit('celebrate', { kind: kind || this.getAttribute('kind') || 'publish' }); }
}
fx.define('sakuga-celebrate', SakugaCelebrate);
})();
