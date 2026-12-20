// Sakuga Textarea: a text box that grows with what is typed and kicks up dust like sakuga-input. Every key throws a puff from the caret
// and the box gives a little. With maxlength, a counter sits under it: near the limit it squashes on each key, at the limit it turns pink,
// shakes, and ビリビリ crackles once.
//
// <sakuga-textarea name="bio" label="Bio" maxlength="160" rows="3" placeholder="Say something"></sakuga-textarea>
// Read and set el.value. Fires input and change. With a name, it is sent with its form. required works.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, rnd, at, esc, ticks, puff, shards, sfx } = fx;
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);

const STR = { label: 'Text', required: 'Please fill this in.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-textarea: strings is not JSON'); return {}; } };
class SakugaTextarea extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static observedAttributes = ['value', 'placeholder', 'label', 'strings'];
  static css = `
    :host { display: inline-block; width: var(--sk-textarea-width, 320px); max-width: 100%; }
    .wrap { position: relative; }
    textarea, .mir { display: block; width: 100%; padding: 13px 16px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); font: 600 16px/1.45 -apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif; white-space: pre-wrap; overflow-wrap: break-word; }
    textarea { background: var(--sk-card); box-shadow: var(--sk-sh); color: inherit; outline: none; resize: none; overflow: hidden; caret-color: var(--sk-ink); will-change: transform; }
    textarea::placeholder { color: var(--sk-dim); } textarea:disabled { opacity: .5; }
    textarea:focus-visible { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .mir { position: absolute; inset: 0; visibility: hidden; pointer-events: none; overflow: hidden; }
    .cnt { display: table; margin: 10px 0 0 auto; padding: 1px 9px; border: 2.4px solid var(--sk-ink); border-radius: 8px; background: var(--sk-card); font: italic 800 13px/1.3 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; transform-origin: 50% 100%; will-change: transform; }
    .cnt.full { background: var(--sk-acc); color: var(--sk-on-acc, #fff); }
    .cnt[hidden] { display: none; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  get value() { return this.ta ? this.ta.value : this.getAttribute('value') || ''; }
  set value(v) { if (!this.ta) return void this.setAttribute('value', v); this.ta.value = v ?? ''; this.sync(); }
  attributeChangedCallback(n, _, v) { if (n === 'strings') this._s = null; if (!this.ta) return; if (n === 'value') this.value = v; else if (n === 'placeholder') this.ta.placeholder = v ?? ''; else this.relabel(); }
  relabel() { if (!this.ta) return; this.ta.setAttribute('aria-label', this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label')); this.sync(); }
  formDisabledCallback(d) { if (this.ta) this.ta.disabled = d; }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  render() {
    const a = (n, d = '') => esc(this.getAttribute(n) ?? d), max = this.getAttribute('maxlength');
    return `<div class="wrap"><textarea id="field" name="field" part="textarea" rows="${a('rows', 3)}" placeholder="${a('placeholder')}" aria-label="${esc(this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'))}"${max ? ` maxlength="${esc(max)}"` : ''}${this.matches(':disabled') ? ' disabled' : ''}>${a('value')}</textarea><div class="mir" aria-hidden="true"></div></div><span class="cnt" part="counter" aria-live="polite"${max ? '' : ' hidden'}></span>`;
  }
  sync() {
    const ta = this.ta, max = +this.getAttribute('maxlength') || 0, n = ta.value.length;
    if (ta.offsetWidth) { ta.style.height = 'auto'; ta.style.height = ta.scrollHeight + 6.4 + 'px'; }   // grow: scrollHeight leaves out the border
    this.internals.setFormValue(ta.value);
    this.internals.setValidity(this.hasAttribute('required') && !ta.value.trim() ? { valueMissing: true } : {}, this.t('required'), ta);
    if (max) { this.cnt.textContent = `${n}/${max}`; this.cnt.classList.toggle('full', n >= max); }
    return { n, max };
  }
  setup() {
    const ta = this.ta = this.$('textarea'); this.cnt = this.$('.cnt'); this.mir = this.$('.mir');
    this.s = new Spring(1, 700, 16); this.c = new Spring(1, 520, 11); this.sh = new Spring(0, 900, 14); this.sync();
    ta.addEventListener('focus', () => { const c = at(ta, 1, 0); this.s.x = 1.02; ticks(c.x - 6, c.y - 4, { dir: -1.05, n: 3, r: 5, len: 17, fan: 0.36, life: 0.5 }); });
    ta.addEventListener('input', () => {
      const was = this.cnt.classList.contains('full'), { n, max } = this.sync(), p = this.caret();
      this.s.x = 0.99; puff(p.x, p.y, { size: rnd(4, 6), n: 2, vy: -22, vx: rnd(-10, 10), life: 0.4 }); if (Math.random() < 0.3) shards(p.x, p.y - 4, { n: 2, speed: 110, size: 3, life: 0.5 });
      if (max && n >= max * 0.85) this.c.x = n >= max ? 0.55 : 0.8;   // the counter squashes harder the closer it gets
      if (max && n >= max && !was) { const c = at(this.cnt); this.sh.v = 260; ticks(c.x, c.y, { n: 4, r: 18, len: 10, dir: -1.57, fan: 0.6 }); sfx(word('biri', 'gogo'), c.x - 20, c.y - 44, { size: 90, rot: 0.08, life: 0.8 }); }
      this.dispatchEvent(new Event('input', { bubbles: true, composed: true }));
    });
    ta.addEventListener('change', () => this.dispatchEvent(new Event('change', { bubbles: true })));
    new ResizeObserver(([e]) => { if (e.contentRect.width !== this.w) { this.w = e.contentRect.width; this.sync(); } }).observe(this);
  }
  // where the caret is, in page coordinates: a hidden copy of the text with a marker at the caret
  caret() {
    const ta = this.ta, i = ta.selectionStart ?? ta.value.length, m = this.mir; m.textContent = ta.value.slice(0, i); const mk = document.createElement('span'); mk.textContent = '​'; m.append(mk);
    const r = mk.getBoundingClientRect(); return { x: r.left + scrollX + 2, y: r.top + scrollY + r.height * 0.95 - ta.scrollTop };
  }
  frame(dt) {
    const y = this.s.step(dt), c = this.c.step(dt), x = this.sh.step(dt);
    this.ta.style.transform = Math.abs(y - 1) < 0.0006 ? '' : `scale(${y})`;
    this.cnt.style.transform = Math.abs(c - 1) < 0.001 && Math.abs(x) < 0.05 ? '' : `translateX(${x}px) scale(${1 / Math.sqrt(c)}, ${c})`;
  }
}
fx.define('sakuga-textarea', SakugaTextarea);
})();
