// Sakuga Upload: a file dropzone with a thumbnail grid. Drag files over it and the zone breathes while focus lines close in on it; drop
// and it lands with ズドン and a row of dust along its floor. Images show a preview. Thumbnails can be dragged to reorder (or Shift+arrows
// on a focused one) and removed (× or Delete). With an uploader, each thumbnail gets a thin bar of its own and the batch rides one
// <sakuga-progress> under the grid (one per file was a storm of clouds and words: one reaction per batch).
//
// <sakuga-upload name="photos" accept="image/*" max="6" max-size="5MB" label="Photos"></sakuga-upload>
// el.uploader = async (file, onProgress) => result   (call onProgress(0..1); the result is kept on the item and sent with the form)
// el.files: File[] in order. el.items: [{ file, url, status: 'ready'|'uploading'|'done'|'error', result }]. el.add(files), el.remove(i), el.clear().
// Fires change (list or order changed), upload { file, result }, reject { file, reason }. With a name, the form gets one entry per file
// (the File, or the uploader's result when there is one). required works.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, rnd, later, puff, lines, ticks, sfx } = fx;
const icon = (n, fb, o) => (window.SakugaIcons && window.SakugaIcons.svg(n, { tone: 'line', ...o })) || fb;   // Sakuga icon set when loaded, else the drawn fallback
const word = (w, f) => (fx.WORDS && fx.WORDS[w] ? w : f);
const bytes = (s) => { const m = /^([\d.]+)\s*(k|m|g)?b?$/i.exec(String(s || '').trim()); return m ? +m[1] * 1024 ** ' kmg'.indexOf((m[2] || ' ').toLowerCase()) : Infinity; };
// every visible or spoken word, by key; override with the strings attribute (JSON) or property. {x} are filled in.
const STR = { label: 'Add files', zone: '{label}. Drop files here or press to browse', drop: 'Drop files here', or: 'or', browse: 'browse', images: 'images', maxFiles: 'up to {n} files', maxSize: '{size} each',
  type: 'not an accepted type', size: 'over {size}', count: 'only {n} allowed', list: 'Files', item: '{name}, {size}. Shift and arrows to move, Delete to remove', remove: 'Remove {name}',
  uploading: 'Uploading', failed: 'failed', failedSay: '{name} failed to upload', added: '{n} file(s) added', removed: '{name} removed', moved: '{name} moved to {i} of {n}',
  required: 'Add at least one file.', busy: 'Wait for the uploads to finish.' };
const json = (s) => { try { return JSON.parse(s || '{}') || {}; } catch { console.warn('sakuga-upload: strings is not JSON'); return {}; } };
const fits = (f, acc) => !acc || acc.split(',').some((a) => { a = a.trim().toLowerCase(); return a.startsWith('.') ? f.name.toLowerCase().endsWith(a) : a.endsWith('/*') ? f.type.startsWith(a.slice(0, -1)) : f.type === a; });

class SakugaUpload extends fx.Base {
  static delegates = true;
  static formAssociated = true;
  static css = `
    .sk-icon path { stroke: none; }
    :host { display: block; width: 100%; max-width: var(--sk-upload-width, 420px); }
    .zone { display: grid; place-items: center; gap: 6px; width: 100%; padding: 26px 16px; border: var(--sk-bw) dashed var(--sk-ink); border-radius: var(--sk-r); background: var(--sk-card); box-shadow: var(--sk-sh); text-align: center; cursor: pointer; will-change: transform; }
    .zone.over { border-style: solid; background: var(--sk-soft); }
    .zone svg { width: 34px; height: 34px; fill: none; stroke: currentColor; stroke-width: 2.6; stroke-linecap: round; stroke-linejoin: round; }
    .zone b { font: italic 800 17px/1.2 "Avenir Next", "Nunito", -apple-system, "Segoe UI", sans-serif; } .zone u { text-decoration-color: var(--sk-acc); text-decoration-thickness: 2.5px; }
    .zone small { color: var(--sk-dim); font-size: 12.5px; }
    .zone:disabled { opacity: .5; cursor: not-allowed; }
    .msg { margin: 8px 0 0; color: var(--sk-acc-text, #c0265f); font-size: 13px; font-weight: 600; } .msg:empty { display: none; }
    ul { display: grid; grid-template-columns: repeat(auto-fill, minmax(118px, 1fr)); gap: 12px; margin: 14px 0 0; padding: 0; list-style: none; }
    ul:empty { display: none; }
    li { position: relative; padding: 6px; border: 2.6px solid var(--sk-ink); border-radius: 12px; background: var(--sk-card); touch-action: none; user-select: none; -webkit-user-select: none; cursor: grab; will-change: transform; }
    li.lift { z-index: 2; cursor: grabbing; box-shadow: 5px 6px 0 var(--sk-soft); }
    li .th { display: grid; place-items: center; aspect-ratio: 1; border-radius: 8px; background: var(--sk-soft); overflow: hidden; font: italic 800 15px/1 "Avenir Next", "Nunito", -apple-system, sans-serif; text-transform: uppercase; }
    li img { width: 100%; height: 100%; object-fit: cover; pointer-events: none; }
    li .nm { display: block; margin-top: 5px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; font-size: 12px; font-weight: 600; }
    li .nm small { color: var(--sk-dim); }
    li .rm { position: absolute; top: -9px; right: -9px; display: grid; place-items: center; width: 26px; height: 26px; padding: 0; border: 2.4px solid var(--sk-ink); border-radius: 50%; background: var(--sk-card); cursor: pointer; }
    li .rm svg { width: 13px; height: 13px; stroke: currentColor; stroke-width: 3; stroke-linecap: round; }
    li .st { position: absolute; top: 12px; left: 12px; padding: 1px 7px; border: 2px solid var(--sk-ink); border-radius: 7px; background: var(--sk-acc); color: var(--sk-on-acc, #fff); font: 800 11px/1.4 -apple-system, sans-serif; }
    li .st:empty { display: none; }
    li .pb { display: block; height: 8px; margin-top: 5px; border: 2px solid var(--sk-ink); border-radius: 4px; background: var(--sk-card); overflow: hidden; }
    li .pb::before { content: ""; display: block; height: 100%; width: calc(var(--p, 0) * 100%); background: var(--sk-fill); }
    sakuga-progress { --sk-progress-width: min(100%, 320px); margin: 24px auto 0; } sakuga-progress[hidden] { display: none; }`;
  static observedAttributes = ['strings'];
  get strings() { return this._s ||= { ...STR, ...json(this.getAttribute('strings')) }; }
  set strings(o) { this._s = { ...STR, ...o }; this.relabel(); }
  attributeChangedCallback() { this._s = null; this.relabel(); }
  t(k, v = {}) { return String(this.strings[k] ?? STR[k]).replace(/\{(\w+)\}/g, (_, n) => v[n] ?? ''); }
  relabel() {
    if (!this.zone) return; this.zone.innerHTML = this.face();
    this.ul.setAttribute('aria-label', this.t('list')); this.$('sakuga-progress').setAttribute('label', this.t('uploading'));
  }
  // what the zone shows
  face() {
    const acc = this.getAttribute('accept'), max = this.getAttribute('max'), ms = this.getAttribute('max-size');
    const hint = [acc && acc.replace(/image\/\*/g, this.t('images')).replace(/,\s*/g, ', '), max && this.t('maxFiles', { n: max }), ms && this.t('maxSize', { size: ms })].filter(Boolean).join(' · ');
    // the zone's name is its own visible text, led by the field label for screen readers (label-content-name-mismatch)
    return `<span class="sr">${esc(this.getAttribute('label') || this.t('label'))}: </span>${icon('upload', '<svg viewBox="0 0 34 34" aria-hidden="true"><path d="M17 23V7m-6.5 6.5L17 7l6.5 6.5M6 22v4.5A2.5 2.5 0 0 0 8.5 29h17a2.5 2.5 0 0 0 2.5-2.5V22"/></svg>', { tone: 'duo' })}<b>${esc(this.t('drop'))}</b><span>${esc(this.t('or'))} <u>${esc(this.t('browse'))}</u></span>${hint ? `<small>${esc(hint)}</small>` : ''}`;
  }
  // a file size in the locale (locale attribute, else the nearest lang): 12 kB, 1,5 MB
  fsize(n) {
    const loc = this.getAttribute('locale') || this.closest('[lang]')?.lang || undefined, [v, u] = n < 1024 ? [n, 'byte'] : n < 1048576 ? [n / 1024, 'kilobyte'] : [n / 1048576, 'megabyte'];
    try { return new Intl.NumberFormat(loc, { style: 'unit', unit: u, unitDisplay: 'short', maximumFractionDigits: u === 'megabyte' ? 1 : 0 }).format(v); } catch { return Math.round(v) + ' ' + u[0].toUpperCase() + 'B'; }
  }
  get items() { return this.list.slice(); }
  get files() { return this.list.map((i) => i.file); }
  formDisabledCallback(d) { if (this.zone) this.zone.disabled = d; }
  formResetCallback() { this.clear(); }
  render() {
    const acc = this.getAttribute('accept'), max = this.getAttribute('max');
    return `<input type="file" id="files" name="files" hidden${max === '1' ? '' : ' multiple'}${acc ? ` accept="${esc(acc)}"` : ''}><button class="zone" type="button" part="zone"${this.matches(':disabled') ? ' disabled' : ''}>${this.face()}</button>
      <p class="msg" role="status"></p><ul part="list" aria-label="${esc(this.t('list'))}"></ul><sakuga-progress part="progress" label="${esc(this.t('uploading'))}" hidden></sakuga-progress><span class="sr" aria-live="polite"></span>`;
  }
  setup() {
    const z = this.zone = this.$('.zone'), inp = this.$('input');
    const all = this.$('sakuga-progress'); all.addEventListener('sakuga:done', (e) => { e.stopPropagation(); later(1600, () => { if (!this.batch?.some((q) => q.status === 'uploading')) all.hidden = true; }); }); this.ul = this.$('ul'); this.list = []; this.s = new Spring(1, 360, 12); this.clock = 0; this.depth = 0;
    this.sync();
    z.addEventListener('click', () => inp.click());
    inp.addEventListener('change', () => { this.add(inp.files); inp.value = ''; });
    z.addEventListener('dragenter', (e) => { e.preventDefault(); if (z.disabled || this.depth++) return; z.classList.add('over'); const c = at(z);
      if (fx.focus) fx.focus(c.x, c.y, { r: c.w * 0.75 }); else for (const d of [0, Math.PI]) lines(c.x + Math.cos(d) * (c.w / 2 + 50), c.y, { n: 4, dir: d + Math.PI, len: 40, spread: c.h * 0.4, life: 0.35 }); });
    z.addEventListener('dragover', (e) => { e.preventDefault(); if (e.dataTransfer) e.dataTransfer.dropEffect = z.disabled ? 'none' : 'copy'; });
    z.addEventListener('dragleave', () => { if (--this.depth <= 0) { this.depth = 0; z.classList.remove('over'); } });
    z.addEventListener('drop', (e) => { e.preventDefault(); this.depth = 0; z.classList.remove('over'); if (!z.disabled && e.dataTransfer?.files.length) this.add(e.dataTransfer.files, true); });
    this.ul.addEventListener('click', (e) => { const b = e.target.closest('.rm'); if (b) this.remove(this.list.findIndex((i) => i.el === b.closest('li'))); });
    this.ul.addEventListener('keydown', (e) => {
      const li = e.target.closest('li'), i = this.list.findIndex((q) => q.el === li); if (i < 0 || e.target !== li) return;
      const d = { ArrowLeft: -1, ArrowUp: -1, ArrowRight: 1, ArrowDown: 1 }[e.key];
      if (e.key === 'Delete' || e.key === 'Backspace') { e.preventDefault(); this.remove(i); const nx = this.list[i] || this.list[i - 1]; (nx ? nx.el : z).focus(); }
      else if (d && e.shiftKey) { e.preventDefault(); this.move(i, i + d); li.focus(); }
      else if (d) { e.preventDefault(); this.list[i + d]?.el.focus(); }
    });
    this.ul.addEventListener('pointerdown', (e) => { const li = e.target.closest('li'); if (!li || e.target.closest('.rm') || e.button) return; this.drag = { li, x: e.clientX, y: e.clientY, on: false }; li.setPointerCapture(e.pointerId); });
    this.ul.addEventListener('pointermove', (e) => {
      const d = this.drag; if (!d) return; if (!d.on && Math.hypot(e.clientX - d.x, e.clientY - d.y) < 6) return; d.on = true; d.li.classList.add('lift');
      const over = this.root.elementFromPoint(e.clientX, e.clientY)?.closest?.('li'), a = this.list.findIndex((q) => q.el === d.li), b = this.list.findIndex((q) => q.el === over);
      if (over && b >= 0 && a !== b) this.move(a, b, true);
    });
    const up = () => { const d = this.drag; this.drag = null; if (!d) return; d.li.classList.remove('lift'); if (!d.on) return; const it = this.list.find((q) => q.el === d.li); it.s.x = 0.8; const c = at(d.li); puff(c.x, c.y + c.h / 2, { size: 6, n: 3, vy: -8, life: 0.4 }); this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); };
    this.ul.addEventListener('pointerup', up); this.ul.addEventListener('pointercancel', up);
  }
  // take files: drop the ones that do not fit (with a reason), then add the rest as thumbnails
  add(fileList, dropped) {
    const acc = this.getAttribute('accept'), max = +this.getAttribute('max') || Infinity, ms = bytes(this.getAttribute('max-size')), bad = [], fresh = [];
    for (const file of fileList) {
      const reason = !fits(file, acc) ? 'type' : file.size > ms ? 'size' : this.list.length + fresh.length >= max ? 'count' : '';
      if (reason) { bad.push(`${file.name}: ${this.t(reason, { size: this.getAttribute('max-size'), n: max })}`); this.emit('reject', { file, reason }); continue; }
      fresh.push(file);
    }
    this.$('.msg').textContent = bad.join(' · ');
    const c = at(this.zone);
    if (fresh.length) {
      this.s.x = dropped ? 0.82 : 0.92;
      if (dropped) { sfx(word('zudon', 'don'), c.x + 20, c.y - c.h / 2 - 40, { size: 150, rot: -0.1, life: 1 }); for (let i = 0; i < 6; i++) puff(c.x - c.w / 2 + 20 + (c.w - 40) * (i / 5), c.y + c.h / 2 - 4, { size: rnd(7, 11), n: 4, vx: (i / 5 - 0.5) * 60, vy: -rnd(8, 18), life: rnd(0.6, 0.9) }); }
      else ticks(c.x + c.w / 2 - 8, c.y - c.h / 2 + 4, { dir: -0.95, n: 3, r: 6, len: 15 });
      fresh.forEach((file, k) => later(k * 70, () => this.put(file)));
      later(fresh.length * 70, () => { this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); });
      this.say(this.t('added', { n: fresh.length }));
    } else if (bad.length) { this.s.v = -3; sfx(word('gaan', 'don'), c.x, c.y - c.h / 2 - 36, { size: 100, rot: -0.1, life: 0.9, ...fx.hollow() }); }
  }
  put(file) {
    const url = file.type.startsWith('image/') ? URL.createObjectURL(file) : '', li = document.createElement('li'), ext = (file.name.split('.').pop() || 'file').slice(0, 4);
    li.tabIndex = 0; li.setAttribute('part', 'item'); li.setAttribute('aria-label', this.t('item', { name: file.name, size: this.fsize(file.size) }));
    li.innerHTML = `<div class="th">${url ? `<img src="${url}" alt="">` : esc(ext)}</div><span class="nm">${esc(file.name)} <small>${this.fsize(file.size)}</small></span><span class="st"></span><button class="rm" type="button" tabindex="-1" aria-label="${esc(this.t('remove', { name: file.name }))}">${icon('close', '<svg viewBox="0 0 10 10" aria-hidden="true"><path d="M2 2l6 6M8 2L2 8"/></svg>')}</button>`;
    const it = { file, url, el: li, status: 'ready', result: undefined, s: new Spring(1, 480, 13) }; it.s.x = 0.3; this.list.push(it); this.ul.append(li);
    const c = at(li); puff(c.x, c.y - c.h / 2, { size: 6, n: 3, vy: -14, life: 0.45 });
    if (this.uploader) this.send(it);
  }
  async send(it) {
    const all = this.$('sakuga-progress'), pb = document.createElement('i'); pb.className = 'pb'; it.el.append(pb); it.status = 'uploading'; it.p = 0;
    if (!this.batch?.some((q) => q.status === 'uploading')) { this.batch = []; all.reset?.(); all.hidden = false; }   // a new batch starts the big bar from 0
    this.batch.push(it); this.sync();
    const tally = () => { const b = this.batch.filter((q) => q.status !== 'error'); all.set?.(b.length ? b.reduce((n, q) => n + q.p, 0) / b.length : 1); };
    try {
      it.result = await this.uploader(it.file, (p) => { it.p = Math.min(1, Math.max(0, +p || 0)); pb.style.setProperty('--p', it.p); tally(); });
      it.p = 1; it.status = 'done'; this.emit('upload', { file: it.file, result: it.result }); later(500, () => pb.remove());
    } catch (err) {
      it.status = 'error'; pb.remove(); it.el.querySelector('.st').textContent = this.t('failed'); it.s.x = 0.7; const c = at(it.el);
      sfx(word('gaan', 'don'), c.x, c.y - c.h / 2 - 30, { size: 80, rot: -0.1, life: 0.8, ...fx.hollow() }); const why = err?.message || ''; it.el.title = why; this.say(this.t('failedSay', { name: it.file.name }) + (why ? `: ${why}` : '')); console.warn(err);
    }
    tally(); this.sync();
  }
  move(a, b, quiet) {
    if (b < 0 || b >= this.list.length || a === b) return; const [it] = this.list.splice(a, 1); this.list.splice(b, 0, it);
    this.list.forEach((q) => this.ul.append(q.el)); if (!quiet) { this.sync(); this.dispatchEvent(new Event('change', { bubbles: true })); this.say(this.t('moved', { name: it.file.name, i: b + 1, n: this.list.length })); }
  }
  remove(i) {
    const it = this.list[i]; if (!it) return; this.list.splice(i, 1); const c = at(it.el); puff(c.x, c.y, { size: 9, n: 4, life: 0.5 });
    it.gone = true; it.s.to = 0; if (it.url) later(600, () => URL.revokeObjectURL(it.url)); this.say(this.t('removed', { name: it.file.name }));
    this.sync(); this.dispatchEvent(new Event('change', { bubbles: true }));
    (this.dying ||= []).push(it);
  }
  clear() { for (const it of this.list) { it.el.remove(); if (it.url) URL.revokeObjectURL(it.url); } this.list = []; this.$('.msg').textContent = ''; this.sync(); }
  say(s) { this.$('.sr').textContent = s; }
  sync() {
    const name = this.getAttribute('name'), fd = new FormData();
    if (name) for (const it of this.list) { const r = it.result; fd.append(name, r === undefined ? it.file : typeof r === 'string' ? r : JSON.stringify(r)); }
    this.internals.setFormValue(fd);
    this.internals.setValidity(this.hasAttribute('required') && !this.list.length ? { valueMissing: true } : this.list.some((i) => i.status === 'uploading') ? { customError: true } : {}, this.t(this.list.length ? 'busy' : 'required'), this.zone);
  }
  frame(dt) {
    this.clock += dt; const z = this.zone, over = z.classList.contains('over');
    this.s.to = over ? 1.03 + Math.sin(this.clock * 5) * 0.015 : 1; const y = this.s.step(dt);   // breathing while something hovers over it
    z.style.transform = Math.abs(y - 1) < 0.0008 && !over ? '' : `scale(${1 + (y - 1) * 0.6}, ${y})`;
    for (const it of [...this.list, ...(this.dying || [])]) {
      const v = it.s.step(dt); if (it.gone && v < 0.05) { it.el.remove(); this.dying = this.dying.filter((q) => q !== it); continue; }
      it.el.style.transform = it.el.classList.contains('lift') ? 'scale(1.06) rotate(3deg)' : Math.abs(v - 1) < 0.001 ? '' : `scale(${Math.max(0, v)})`;
    }
  }
}
fx.define('sakuga-upload', SakugaUpload);
})();
