// Sakuga Stamp: the verdict stamp, MUA! (violet) or BYE! (pink), double outline and a hard shadow.
// slam(): it drops from above, oversized, lands with a squash and ズドン, ink spatters out from its edges and shrinks, smoke rolls off
// the bottom corners and it settles at a slight tilt. The regret badge (😍 Đáng tiền / 😐 Tạm / 😭 Hối hận) pops in under it after.
// At rest (first render) it is just there; changing verdict, text or regret later plays the reaction.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, later, rnd, clamp, persist, puff, sfx, ticks, lines, wob } = fx;
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
// i18n: strings='{"key":"…"}' (JSON) is merged over the Vietnamese defaults; numbers/dates follow the nearest [lang] (else <html lang>, else vi)
const I18N = (el, D) => { let s = {}, lang = el.closest('[lang]')?.lang || document.documentElement.lang || 'vi'; try { s = JSON.parse(el.getAttribute('strings') || '{}'); } catch {} try { new Intl.NumberFormat(lang); } catch { lang = 'vi'; }
  return { lang, t: (k, v = {}) => String(s[k] ?? D[k] ?? '').replace(/\{(\w+)\}/g, (_, x) => v[x] ?? '') }; };
const STR = { buy: 'MUA!', bye: 'BYE!', happy: 'Đáng tiền', meh: 'Tạm', regret: 'Hối hận' };
const REGRET = { happy: ['happy', '😍'], meh: ['neutral', '😐'], regret: ['sad', '😭'] };   // [icon, fallback]

// ink spatter: drops shoot out from the stamp's edge, hold, then shrink away
function ink(c, col) {
  const drops = Array.from({ length: 18 }, () => { const side = rnd(4) | 0, u = rnd(), a = [-Math.PI / 2, 0, Math.PI / 2, Math.PI][side] + rnd(-0.5, 0.5);
    const x = c.x + (side === 1 ? c.w / 2 : side === 3 ? -c.w / 2 : (u - 0.5) * c.w), y = c.y + (side === 2 ? c.h / 2 : side === 0 ? -c.h / 2 : (u - 0.5) * c.h);
    return { x, y, a, d: rnd(6, 34), r: rnd(1.6, 5.5), life: rnd(0.6, 1) }; });
  const h = persist((_, t) => { const g = fx.g; if (t > 1) { h.dead = true; return; } g.fillStyle = col; g.strokeStyle = fx.P.line; g.lineWidth = 1.2;
    for (const p of drops) { const k = t / p.life; if (k >= 1) continue; const go = 1 - (1 - clamp(t / 0.09)) ** 3, r = p.r * (1 - clamp((k - 0.6) / 0.4) ** 2); if (r < 0.3) continue;
      g.beginPath(); g.ellipse(p.x + Math.cos(p.a) * p.d * go, p.y + Math.sin(p.a) * p.d * go, r * (1 + (1 - go) * 0.8), r, p.a, 0, Math.PI * 2); g.fill(); g.stroke(); } });
}

class SakugaStamp extends fx.Base {
  static observedAttributes = ['verdict', 'text', 'regret', 'regret-label'];
  static css = `
    :host { display: inline-block; padding: 8px 12px 18px; }
    .st { position: relative; display: inline-block; padding: 4px 18px 6px; border: 4px solid currentColor; outline: 2.5px solid currentColor; outline-offset: 3px; border-radius: 10px; background: var(--sk-card); box-shadow: 9px 10px 0 var(--sk-soft); color: var(--sk-violet, #5a4fd8); font: italic 900 var(--sk-stamp-size, 44px)/1 ${DISP}; letter-spacing: .02em; white-space: nowrap; transform: rotate(var(--rot, -7deg)); will-change: transform; }
    .bye .st { color: var(--sk-acc); --rot: 6deg; }
    .bye .tx { color: var(--sk-acc-text, #d6337f); }   /* the frame stays pink; the word needs ≥3:1 (#ff5fa8 on white is 2.81) */
    .rg { display: inline-flex; align-items: center; gap: 3px; position: absolute; right: -14px; bottom: -20px; padding: 3px 9px; border: 2.4px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); box-shadow: 3px 3px 0 var(--sk-soft); color: var(--sk-ink); font: 700 13px/1.2 system-ui, sans-serif; letter-spacing: 0; white-space: nowrap; transform: rotate(-4deg); }
    .rg[hidden] { display: none; }
    .regret .rg { background: var(--sk-acc); color: var(--sk-on-acc, #1d1a4a); }`;
  get i() { return this._i ||= I18N(this, STR); }
  render() { return `<div class="w" part="wrap"><div class="st" part="stamp"><span class="tx"></span><span class="rg" part="regret" hidden></span></div></div>`; }
  setup() {
    this.w = this.$('.w'); this.st = this.$('.st'); this.z = new Spring(1, 820, 30); this.y = new Spring(0, 820, 30); this.q = new Spring(1, 620, 13); this.rs = new Spring(1, 520, 11); this.landed = true;
    this.sync(); if (this.hasAttribute('play')) later(0, () => this.slam());
  }
  attributeChangedCallback(name) { if (!this.ready) return; this.sync(); if (name === 'regret') this.popRegret(); else if (name !== 'regret-label') this.slam(); }
  sync() {
    const v = this.getAttribute('verdict') === 'bye' ? 'bye' : 'buy', r = this.getAttribute('regret'), rg = this.$('.rg');
    this.w.className = `w ${v}${r === 'regret' ? ' regret' : ''}`; this.$('.tx').textContent = this.getAttribute('text') || this.i.t(v);
    const R = REGRET[r]; rg.hidden = !R && !this.getAttribute('regret-label');
    rg.innerHTML = (R ? icon(R[0], R[1], { size: 16 }) + ' ' : '') + fx.esc(this.getAttribute('regret-label') || (R ? this.i.t(r) : ''));
  }
  // the reaction; call it yourself when the decision is made
  slam() { if (!this.st) return; if (fx.calm) { this.rs.x = this.rs.to = 1; return; } this.z.x = 2.3; this.z.v = 0; this.y.x = -90; this.y.v = 0; this.landed = false; this.rs.x = this.rs.to = 0; }
  land() {
    this.landed = true; this.q.x = 0.72; const c = at(this.st), col = getComputedStyle(this.st).color;
    ink(c, col); sfx(W(this.getAttribute('sfx') || 'zudon', 'don'), c.x + 6, c.y - c.h / 2 - 46, { size: 150, rot: -0.1, life: 1 });
    puff(c.x - c.w / 2, c.y + c.h / 2, { size: 11, n: 4, vx: -40, vy: -6, life: 0.7 }); puff(c.x + c.w / 2, c.y + c.h / 2, { size: 11, n: 4, vx: 40, vy: -6, life: 0.7 });
    lines(c.x - c.w / 2 - 8, c.y + c.h / 2 - 4, { n: 3, dir: Math.PI, len: 30, spread: 6, life: 0.3 }); lines(c.x + c.w / 2 + 8, c.y + c.h / 2 - 4, { n: 3, dir: 0, len: 30, spread: 6, life: 0.3 });
    fx.shake ? fx.shake(this.w, 5, 0.3) : wob(c.x + c.w / 2 + 10, c.y, { dir: 1 });
    later(260, () => this.popRegret(true));
  }
  popRegret(quiet) {
    const rg = this.$('.rg'); if (rg.hidden || !this.landed) return; this.rs.x = 0.2; this.rs.to = 1;
    if (quiet) return; const c = at(rg); ticks(c.x, c.y, { dir: -Math.PI / 2, n: 5, r: c.w / 2, len: 11, fan: 0.55 }); sfx(W('nyu', 'pon'), c.x + 24, c.y - 40, { size: 76, rot: 0.1, life: 0.75 });
  }
  frame(dt) {
    const z = this.z.step(dt), y = this.y.step(dt), q = this.q.step(dt), r = this.rs.step(dt);
    if (!this.landed && z <= 1.0) this.land();
    const still = Math.abs(z - 1) < 0.001 && Math.abs(y) < 0.05 && Math.abs(q - 1) < 0.001 && Math.abs(this.q.v) < 0.01;
    this.w.style.transform = still ? '' : `translateY(${y.toFixed(1)}px) scale(${(z * (1 + (1 - q) * 0.5)).toFixed(3)}, ${(z * q).toFixed(3)})`;
    this.w.style.transformOrigin = '50% 100%';
    const rg = this.$('.rg'); rg.style.scale = Math.abs(r - 1) < 0.002 ? '' : Math.max(0, r).toFixed(3);
  }
}
fx.define('sakuga-stamp', SakugaStamp);
})();
