// Sakuga Tags: a tag input. Type and press Enter (or comma) and the tag pops out as a chip with a puff and ポン; Backspace in the empty box
// takes the last chip, which shrinks away. Each chip has its own × button. Duplicates give the existing chip a shake instead.
//
// <sakuga-tags name="tags" label="Tags" placeholder="Add a tag" max="8" value="vintage,denim"></sakuga-tags>
// el.value is an array of strings (set it with an array or a comma list). Fires change. With a name, the form gets one entry per tag.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, ticks, sfx, hollow } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback

const STR = { label: 'Add a tag', placeholder: 'Add a tag…', remove: 'Remove {tag}', added: 'Added {tag}', removed: 'Removed {tag}', required: 'Add at least one tag.' };   // every word it says; override any with the strings attribute (JSON) or property, {x} are filled in
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-tags: strings is not JSON'); return {}; } };
class SakugaTags extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static css = `
    .sk-icon path { stroke: none; }
    input:focus-visible { outline: none; }
    .box { display: flex; flex-wrap: wrap; align-items: center; gap: 7px; width: var(--sk-tags-width, 320px); max-width: 100%; min-height: 54px; padding: 8px 10px; border: var(--sk-bw) solid var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); cursor: text; }
    .box:focus-within { outline: 2.5px solid var(--sk-acc); outline-offset: 3px; }
    .chip { display: inline-flex; align-items: center; gap: 4px; max-width: 100%; padding: 4px 4px 4px 11px; border: 2.4px solid var(--sk-ink); border-radius: 999px; background: var(--sk-soft); font: italic 800 14px/1.2 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; will-change: transform; }
    .chip span { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
    .chip button { display: grid; place-items: center; flex: none; width: 22px; height: 22px; padding: 0; border: 0; border-radius: 50%; background: none; cursor: pointer; }
    .chip button:hover { background: var(--sk-card); }
    .chip svg { width: 13px; height: 13px; stroke: currentColor; stroke-width: 3; stroke-linecap: round; }
    input { order: 1; flex: 1 1 80px; min-width: 80px; height: 32px; padding: 0 4px; border: 0; background: none; font-weight: 600; font-size: 16px; outline: none; }
    input::placeholder { color: var(--sk-dim); } :host(:disabled) .box { opacity: .5; cursor: not-allowed; }`;
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  static observedAttributes = ['strings', 'label', 'placeholder'];
  attributeChangedCallback(n) { if (n === 'strings') this._s = null; this.relabel(); }
  relabel() { if (!this.inp) return; this.inp.setAttribute('aria-label', this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label')); this.inp.placeholder = this.getAttribute('placeholder') || this.t('placeholder'); for (const t of this.list) t.el.querySelector('button').setAttribute('aria-label', this.t('remove', { tag: t.text })); this.sync(); }
  get value() { return this.list ? this.list.map((t) => t.text) : this.split(this.getAttribute('value')); }
  set value(v) { if (!this.list) return void this.setAttribute('value', [].concat(v).join(',')); for (const t of this.list) t.el.remove(); this.list = []; for (const s of Array.isArray(v) ? v : this.split(v)) this.add(s, true); this.sync(); }
  split(s) { return String(s || '').split(',').map((x) => x.trim()).filter(Boolean); }
  formDisabledCallback(d) { if (this.inp) { this.inp.disabled = d; this.$$('.chip button').forEach((b) => { b.disabled = d; }); } }
  formResetCallback() { this.value = this.getAttribute('value') || ''; }
  render() {
    return `<div class="box" part="box"><input id="field" name="field" part="input" aria-label="${esc(this.getAttribute('label') || [...(this.internals.labels || [])].map((l) => l.textContent.trim()).join(' ') || this.t('label'))}" placeholder="${esc(this.getAttribute('placeholder') || this.t('placeholder'))}" enterkeyhint="done" autocomplete="off"${this.matches(':disabled') ? ' disabled' : ''}></div><span class="sr" aria-live="polite"></span>`;
  }
  sync() {
    const name = this.getAttribute('name'), fd = new FormData(); if (name) for (const t of this.list) fd.append(name, t.text);
    this.internals.setFormValue(fd);
    this.internals.setValidity(this.hasAttribute('required') && !this.list.length ? { valueMissing: true } : {}, this.t('required'), this.inp);
  }
  add(text, quiet) {
    text = text.trim().replace(/,+$/, '').trim(); if (!text) return false; const max = +this.getAttribute('max') || Infinity;
    const dup = this.list.find((t) => t.text.toLowerCase() === text.toLowerCase());
    if (dup) { dup.sh.v = 300; return false; }
    if (this.list.length >= max) { this.list.at(-1).sh.v = 300; return false; }
    const el = document.createElement('span'); el.className = 'chip'; el.setAttribute('part', 'chip');
    el.innerHTML = `<span>${esc(text)}</span><button type="button" aria-label="${esc(this.t('remove', { tag: text }))}">${icon('close', '<svg viewBox="0 0 10 10" aria-hidden="true"><path d="M2 2l6 6M8 2L2 8"/></svg>')}</button>`;
    const t = { text, el, s: new Spring(1, 520, 13), sh: new Spring(0, 900, 12) }; if (!quiet) t.s.x = 0.2; el._t = t; this.list.push(t); this.$('.box').append(el);   // after the input in the DOM so focus lands on the input; CSS order puts it last
    el.querySelector('button').addEventListener('click', () => { this.drop(t); this.inp.focus(); });
    if (!quiet) { requestAnimationFrame(() => { const c = at(el); puff(c.x + c.w / 2, c.y - 6, { size: 7, n: 3, vy: -14, vx: 10, life: 0.5 }); ticks(c.x + c.w / 2 + 2, c.y - c.h / 2, { dir: -0.9, n: 3, r: 4, len: 10 }); sfx('pon', c.x + 30, c.y - 46, { size: 62, rot: 0.06, life: 0.65, ...hollow() }); }); this.say(this.t('added', { tag: text })); }
    return true;
  }
  drop(t) {
    this.list = this.list.filter((q) => q !== t); t.gone = true; t.s.to = 0; const c = at(t.el); puff(c.x, c.y, { size: 6, n: 3, life: 0.4 });
    this.say(this.t('removed', { tag: t.text })); this.sync(); this.dispatchEvent(new Event('change', { bubbles: true }));
  }
  say(s) { this.$('.sr').textContent = s; }
  setup() {
    const inp = this.inp = this.$('input'); this.list = [];
    for (const s of this.split(this.getAttribute('value'))) this.add(s, true); this.sync();
    this.$('.box').addEventListener('click', (e) => { if (e.target === e.currentTarget) inp.focus(); });
    const commit = () => { if (this.add(inp.value)) { inp.value = ''; this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); } };
    inp.addEventListener('keydown', (e) => {
      if ((e.key === 'Enter' || e.key === ',') && !e.isComposing) { if (inp.value.trim()) { e.preventDefault(); commit(); } else if (e.key === ',') e.preventDefault(); }
      else if (e.key === 'Backspace' && !inp.value && this.list.length) { e.preventDefault(); this.drop(this.list.at(-1)); }
    });
    inp.addEventListener('input', () => { if (inp.value.includes(',')) { const parts = inp.value.split(','); inp.value = parts.pop(); let any = false; for (const p of parts) any = this.add(p) || any; if (any) { this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); } } });   // pasting "a, b, c"
    inp.addEventListener('blur', () => { if (inp.value.trim() && this.hasAttribute('add-on-blur')) commit(); });
  }
  frame(dt) {
    for (const el of this.$$('.chip')) {
      const t = el._t;
      const y = t.s.step(dt), x = t.sh.step(dt);
      if (t.gone && y < 0.05) { el.remove(); continue; }
      el.style.transform = Math.abs(y - 1) < 0.001 && Math.abs(x) < 0.05 ? '' : `translateX(${x}px) scale(${Math.max(0, y)})`;
    }
  }
}
fx.define('sakuga-tags', SakugaTags);
})();
