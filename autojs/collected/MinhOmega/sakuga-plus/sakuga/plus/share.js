// Sakuga Share: opens the phone's own share sheet (navigator.share); where there is none it copies the link instead.
// Copied: the button pops, glints open around it, キラッ lands and the label says "Đã chép link!" for a moment. A cancelled share does nothing.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, later, squashy, sfx, kira, ticks, wob } = fx;
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const W = (w, f) => (fx.WORDS?.[w] ? w : f);
async function copyText(text) {
  try { await navigator.clipboard.writeText(text); return true; } catch {}
  const t = Object.assign(document.createElement('textarea'), { value: text }); t.setAttribute('readonly', ''); t.style.cssText = 'position:fixed;left:-9999px;top:0';
  document.body.append(t); t.select(); let ok = false; try { ok = document.execCommand('copy'); } catch {} t.remove(); return ok;
}

class SakugaShare extends fx.Base {
  static delegates = true;
  static observedAttributes = ['disabled'];
  static css = `
    button { display: inline-flex; align-items: center; gap: 6px; height: 38px; padding: 0 14px 0 10px; border: 2px solid var(--sk-ink); border-radius: 999px; background: var(--sk-card); font: 700 14px/1 system-ui, sans-serif; white-space: nowrap; cursor: pointer; touch-action: manipulation; will-change: transform; }
    button:disabled { opacity: .5; cursor: not-allowed; }
    .fb { width: 20px; height: 20px; fill: none; stroke: var(--sk-ink); stroke-width: 2.2; stroke-linecap: round; stroke-linejoin: round; }`;
  attributeChangedCallback() { if (this.b) this.b.disabled = this.hasAttribute('disabled'); }
  render() { return `<button type="button" part="button"${this.hasAttribute('disabled') ? ' disabled' : ''}>${icon('share', '<svg class="fb" viewBox="0 0 20 20" aria-hidden="true"><path d="M10 12.5V3M6.2 6.6 10 2.8l3.8 3.8M4 10v5.5A1.5 1.5 0 0 0 5.5 17h9a1.5 1.5 0 0 0 1.5-1.5V10"/></svg>', { size: 20 })}<span class="t"><slot>Chia sẻ</slot></span></button><span class="sr" aria-live="polite"></span>`; }
  setup() { this.b = this.$('button'); this.sq = squashy(this.b, { low: 0.82, wide: 0.3 }); this.seq = 0; this.b.addEventListener('click', () => this.share()); }
  get data() { const d = { url: this.getAttribute('url') || location.href }; for (const k of ['title', 'text']) if (this.hasAttribute(k)) d[k] = this.getAttribute(k); return d; }
  async share() {
    const d = this.data;
    if (navigator.share && !this.hasAttribute('copy-only') && (!navigator.canShare || navigator.canShare(d))) {
      try { await navigator.share(d); this.emit('share', { method: 'native', url: d.url }); this.sq.pop.x = 1.1; } catch (e) { if (e.name !== 'AbortError') this.fallback(d); }
      return;
    }
    this.fallback(d);
  }
  async fallback(d) {
    const ok = await copyText(d.url), c = at(this.b), n = ++this.seq, t = this.$('.t'), live = this.$('.sr');
    if (ok) { this.sq.s.x = 0.7; this.sq.pop.x = 1.12; fx.sparkles ? fx.sparkles(c.x, c.y - 6, { n: 4, r: c.w * 0.55, size: 9 }) : kira(c.x + c.w / 2, c.y - c.h / 2, { r: 10 });
      ticks(c.x + c.w / 2 - 4, c.y - c.h / 2, { dir: -0.8, n: 3, r: 5, len: 13 }); sfx(W('kira', 'pon'), c.x + 10, c.y - 48, { size: 92, rot: -0.1, life: 0.8 }); }
    else { this.sq.tilt.x = 6; wob(c.x - c.w / 2 - 6, c.y, { dir: -1, r: 10 }); }
    const msg = ok ? this.getAttribute('copied-label') || 'Đã chép link!' : this.getAttribute('failed-label') || 'Không chép được';
    live.textContent = msg; this.old ??= [...t.childNodes]; t.textContent = msg;
    later(1800, () => { if (n !== this.seq) return; live.textContent = ''; t.replaceChildren(...this.old); this.old = null; });
    this.emit('share', { method: ok ? 'copy' : 'failed', url: d.url });
  }
  frame(dt) { this.sq.step(dt); }
}
fx.define('sakuga-share', SakugaShare);
})();
