// Sakuga Copy: a copy-to-clipboard button. Click it: it squashes, the clipboard icon turns into a check that pops in, カチッ lands small
// and the label says "Đã chép" for a moment. If the copy fails it wobbles and says so.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const icon = (n, fb, o) => window.SakugaIcons?.svg(n, o) || fb;   // Sakuga Plus icons when loaded, else the built-in glyph
const { Spring, at, esc, later, squashy, sfx, ticks, wob, kira } = fx;

// navigator.clipboard where allowed, else the old select-and-copy
async function copyText(text) {
  try { await navigator.clipboard.writeText(text); return true; } catch {}
  const t = Object.assign(document.createElement('textarea'), { value: text }); t.setAttribute('readonly', ''); t.style.cssText = 'position:fixed;left:-9999px;top:0';
  document.body.append(t); t.select(); let ok = false; try { ok = document.execCommand('copy'); } catch {} t.remove(); return ok;
}

class SakugaCopy extends fx.Base {
  static delegates = true;
  static observedAttributes = ['disabled'];
  static css = `
    button { display: inline-flex; align-items: center; gap: 6px; height: 36px; padding: 0 13px 0 10px; border: 2px solid var(--sk-ink); border-radius: 10px; background: var(--sk-card); font: 700 14px/1 system-ui, sans-serif; white-space: nowrap; cursor: pointer; touch-action: manipulation; will-change: transform; }
    button:disabled { opacity: .5; cursor: not-allowed; }
    .ic { position: relative; width: 18px; height: 18px; }
    .ic > * { position: absolute; inset: 0; } .fb { width: 18px; height: 18px; fill: none; stroke: var(--sk-ink); stroke-width: 2.2; stroke-linecap: round; stroke-linejoin: round; }
    .ok.fb { stroke: var(--sk-acc); stroke-width: 3.6; } .ok { transform: scale(var(--ok, 0)); }
    .cl { transform: scale(calc(1 - var(--ok, 0))); }
    :host([icon-only]) .t { position: absolute; width: 1px; height: 1px; overflow: hidden; clip-path: inset(50%); }
    :host([icon-only]) button { padding: 0; width: 36px; justify-content: center; }`;
  get value() { if (this.hasAttribute('value')) return this.getAttribute('value'); const f = this.getAttribute('for'), el = f && this.getRootNode().getElementById?.(f); return el ? el.value ?? el.textContent.trim() : ''; }
  set value(v) { this.setAttribute('value', v); }
  attributeChangedCallback() { if (this.b) this.b.disabled = this.hasAttribute('disabled'); }
  render() { return `<button type="button" part="button"${this.hasAttribute('disabled') ? ' disabled' : ''}><span class="ic" aria-hidden="true">${icon('copy', '<svg class="cl fb" viewBox="0 0 20 20"><rect x="6" y="6" width="11" height="11.5" rx="2.5"/><path d="M13.5 3H5.5A2.5 2.5 0 0 0 3 5.5v8"/></svg>', { size: 18, cls: 'cl' })}${icon('check', '<svg class="ok fb" viewBox="0 0 20 20"><path d="M3.5 10.5l4.5 4.5 8.5-10"/></svg>', { size: 18, tone: 'line', accent: true, cls: 'ok' })}</span><span class="t"><slot>Sao chép</slot></span></button><span class="sr" aria-live="polite"></span>`; }
  setup() { this.b = this.$('button'); this.sq = squashy(this.b, { low: 0.82, wide: 0.3 }); this.ok = new Spring(0, 480, 13); this.seq = 0; this.b.addEventListener('click', () => this.copy()); }
  async copy() {
    const v = this.value, ok = await copyText(v), c = at(this.b, 0, 0.5), n = ++this.seq, t = this.$('.t'), live = this.$('.sr');
    if (ok) { this.ok.to = 1; this.sq.pop.x = 1.1; const q = at(this.$('.ic')); ticks(q.x, q.y, { dir: -Math.PI / 2, n: 3, r: 11, len: 9, fan: 0.6 }); later(200, () => kira(q.x + 10, q.y - 10, { r: 7 }));
      sfx('kachi', q.x + 26, q.y - 34, { size: 64, rot: -0.1, life: 0.7 }); }
    else { this.sq.tilt.x = 6; wob(c.x - 6, c.y, { dir: -1, r: 10 }); }
    const msg = ok ? this.getAttribute('copied-label') || 'Đã chép' : this.getAttribute('failed-label') || 'Không chép được';
    live.textContent = msg; if (!this.hasAttribute('icon-only')) { this.old ??= [...t.childNodes]; t.textContent = msg; }
    later(1600, () => { if (n !== this.seq) return; this.ok.to = 0; live.textContent = ''; if (this.old) { t.replaceChildren(...this.old); this.old = null; } });
    this.emit('copy', { value: v, ok });
  }
  frame(dt) { this.sq.step(dt); this.b.style.setProperty('--ok', Math.max(0, this.ok.step(dt)).toFixed(3)); }
}
fx.define('sakuga-copy', SakugaCopy);
})();
