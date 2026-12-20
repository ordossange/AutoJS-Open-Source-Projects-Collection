// Sakuga Command: a ⌘K / Ctrl+K command palette. It opens like <sakuga-dialog> (squash, focus lines, バン). Every key you type kicks
// up a puff of dust (now and then a chip) from the caret, like <sakuga-input>. Results are grouped and filter as you type; when
// nothing matches, the list goes quiet and シーン hangs over it. Arrows (Home/End with Ctrl) move the highlight, Enter fires an impact
// burst on the row with ポチッ and the palette shrinks away. A real combobox + listbox (aria-activedescendant) inside a modal <dialog>.
//   <sakuga-command placeholder="Type a command or search…">
//     <sakuga-button slot="trigger" variant="secondary">Search ⌘K</sakuga-button>
//     <optgroup label="Suggestions"><option value="cal" keywords="date schedule" shortcut="⌘C">Calendar</option>...</optgroup>
//   </sakuga-command>
// hotkey="k" (default) sets the ⌘/Ctrl key; hotkey="none" turns it off. Fires query ({ value }) as you type, select ({ value, label }),
// open, close. el.setItems(groups, { filter }) swaps the list (async search); el.refresh() re-reads the child <option>s; the loading
// attribute shows a spinner row and holds back the empty state. Needs dialog.js.
(() => { const fx = window.SakugaFX, D = customElements.get('sakuga-dialog'); if (!D) return console.warn('load /sakuga/plus/dialog.js first');
const { esc, rnd, Spring, puff, shards, burst, sfx, dotted } = fx, { box, word, icon } = fx.ov;
const SYS = '-apple-system, BlinkMacSystemFont, "Inter", "Segoe UI", system-ui, sans-serif';

class SakugaCommand extends D {
  static fromChildren = true;
  static css = D.css + `
    .panel { width: min(var(--sk-command-width, 540px), 100%); padding: 0; overflow: hidden; align-self: start; margin-top: min(14vh, 120px); }
    .search { display: flex; align-items: center; gap: 10px; padding: 0 16px; border-bottom: 2.4px solid var(--sk-ink); }
    .search > svg:not(.sk-icon) { flex: none; width: 20px; height: 20px; fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linecap: round; }
    input { flex: 1; min-width: 0; padding: 17px 0; border: 0; outline: none; background: none; font: 600 17px/1.2 ${SYS}; caret-color: var(--sk-ink); }
    input::placeholder { color: var(--sk-dim); } .search input:focus-visible { outline: none; }
    .list { max-height: min(330px, 52vh); overflow: auto; padding: 6px; overscroll-behavior: contain; }
    .lab { padding: 10px 10px 4px; font: italic 800 12px/1.2 "Avenir Next", "Nunito", ${SYS}; letter-spacing: .04em; text-transform: uppercase; color: var(--sk-dim); }
    .opt { display: flex; align-items: center; gap: 10px; padding: 10px 12px; border-radius: 9px; font: 600 15px/1.25 ${SYS}; cursor: pointer; user-select: none; }
    .opt[aria-selected=true] { background: var(--sk-ink); color: var(--sk-card); }
    .opt span { flex: 1; } kbd { font: 600 12px/1 ${SYS}; letter-spacing: .06em; color: var(--sk-dim); } .opt[aria-selected=true] kbd { color: var(--sk-soft); }
    [hidden] { display: none !important; }
    .empty { margin: 0; padding: 60px 16px 30px; text-align: center; color: var(--sk-dim); font-weight: 600; }
    .busy { display: flex; align-items: center; gap: 10px; margin: 0; padding: 12px 18px 4px; color: var(--sk-dim); font-weight: 600; }
    .spin { width: 18px; height: 18px; border: 3px solid var(--sk-track); border-top-color: var(--sk-ink); border-radius: 50%; animation: spin .7s linear infinite; } @keyframes spin { to { rotate: 360deg; } }
    .opt > svg { color: inherit; }`;
  static observedAttributes = ['open', 'loading'];
  get hotkey() { return (this.getAttribute('hotkey') || 'k').toLowerCase(); }
  get query() { return this.inp ? this.inp.value : ''; }
  get loading() { return this.hasAttribute('loading'); }
  set loading(v) { this.toggleAttribute('loading', !!v); }
  attributeChangedCallback(n, o, v) { if (n !== 'loading') return super.attributeChangedCallback(n, o, v); if (!this.inp) return;
    this.$('.busy').hidden = v === null; this.$('.list').setAttribute('aria-busy', String(v !== null)); if (v === null) this.filter(!this.query.trim()); }
  // the child <option>s / <optgroup>s as data: [{ label?, items: [{ value, label, keywords, shortcut, icon }] }]
  fromDom() {
    const item = (o) => ({ value: o.value, label: o.textContent.trim(), keywords: o.getAttribute('keywords') || '', shortcut: o.getAttribute('shortcut') || '', icon: o.getAttribute('icon') || '' });
    return [...this.children].filter((c) => !c.slot && (c.localName === 'optgroup' || c.localName === 'option')).map((c) => c.localName === 'option' ? { items: [item(c)] } : { label: c.label, items: [...c.querySelectorAll('option')].map(item) });
  }
  rows(groups) {
    let n = 0; const opt = (o) => `<div class="opt" role="option" id="o${n++}" aria-selected="false" data-value="${esc(o.value ?? o.label)}" data-k="${esc(`${o.label} ${o.keywords || ''}`.toLowerCase())}">${o.icon ? icon(o.icon, '', { size: 18 }) : ''}<span>${esc(o.label)}</span>${o.shortcut ? `<kbd>${esc(o.shortcut)}</kbd>` : ''}</div>`;
    return groups.map((g) => g.label ? `<div role="group" class="grp" aria-label="${esc(g.label)}"><div class="lab" aria-hidden="true">${esc(g.label)}</div>${g.items.map(opt).join('')}</div>` : `<div role="presentation" class="grp">${g.items.map(opt).join('')}</div>`).join('');
  }
  // replace the list. groups: [{ label?, items: [{ value, label, keywords?, shortcut?, icon? }] }], or a flat array of items.
  // filter: false shows every row as given (results already matched on the server); true filters them by the query like child options.
  setItems(groups = [], { filter = true } = {}) {
    if (groups.length && !groups[0].items) groups = [{ items: groups }];
    this.nofilter = !filter; if (!this.inp) return void (this.pending = groups);
    this.$('.list').innerHTML = this.rows(groups.filter((g) => g.items?.length)); this.opts = this.$$('.opt'); this.filter(!this.query.trim());
  }
  refresh() { this.setItems(this.fromDom()); }
  inner() {
    const groups = this.rows(this.fromDom());
    return `<h2 id="t" class="sr">${this.a('heading', 'Command palette')}</h2><p id="d" class="desc" hidden></p><div class="search">${icon('search', '<svg viewBox="0 0 20 20" aria-hidden="true"><circle cx="8.5" cy="8.5" r="6"/><path d="M13 13l5 5"/></svg>', { size: 20 })}`
      + `<input role="combobox" aria-expanded="true" aria-controls="lst" aria-autocomplete="list" aria-label="${this.a('label', 'Search commands')}" placeholder="${this.a('placeholder', 'Type a command or search…')}" autocomplete="off" spellcheck="false"></div>`
      + `<p class="busy" role="status"${this.loading ? '' : ' hidden'}><i class="spin" aria-hidden="true"></i>${this.a('loading-text', 'Searching…')}</p><div class="list" id="lst" role="listbox" aria-label="Results">${groups}</div><p class="empty" role="status" hidden>${this.a('empty', 'No results found.')}</p>`;
  }
  setup() {
    super.setup(); const inp = this.inp = this.$('input'), list = this.$('.list'), m = document.createElement('canvas').getContext('2d'); this.opts = this.$$('.opt'); this.ss = new Spring(1, 700, 16);
    if (this.pending) { this.setItems(this.pending, { filter: !this.nofilter }); this.pending = null; }
    inp.addEventListener('input', () => {
      this.emit('query', { value: inp.value }); this.filter(); const cs = getComputedStyle(inp); m.font = `${cs.fontWeight} ${cs.fontSize} ${cs.fontFamily}`;   // dust from the caret
      const c = box(inp), r = inp.getBoundingClientRect(), x = r.left + scrollX + Math.min(r.width - 6, m.measureText(inp.value.slice(0, inp.selectionStart ?? inp.value.length)).width);
      this.ss.x = 0.985; puff(x, c.y + 17, { size: rnd(4, 6), n: 2, vy: -22, vx: rnd(-10, 10), life: 0.4 }); if (Math.random() < 0.35) shards(x, c.y + 12, { n: 2, speed: 110, size: 3, life: 0.5 });
    });
    inp.addEventListener('keydown', (e) => {
      const v = this.vis, i = v.indexOf(this.act), k = e.key, ctl = e.ctrlKey || e.metaKey;
      if (k === 'ArrowDown') this.mark(v[(i + 1) % v.length]); else if (k === 'ArrowUp') this.mark(v[(i - 1 + v.length) % v.length]);
      else if ((k === 'Home' || k === 'End') && ctl) this.mark(v[k === 'Home' ? 0 : v.length - 1]); else if (k === 'Enter') { if (this.act) this.pick(this.act); } else return; e.preventDefault();
    });
    list.addEventListener('pointermove', (e) => { const o = e.target.closest('.opt'); if (o && o !== this.act) this.mark(o, true); });
    list.addEventListener('click', (e) => { const o = e.target.closest('.opt'); if (o) this.pick(o); });
    document.addEventListener('keydown', (e) => { if (this.hotkey !== 'none' && (e.metaKey || e.ctrlKey) && e.key.toLowerCase() === this.hotkey && !e.altKey && this.isConnected) { e.preventDefault(); this.open ? this.close('cancel') : this.show(); } });
  }
  first() { return this.inp; }
  show() { if (this.state !== 1 && this.inp) { this.inp.value = ''; this.emit('query', { value: '' }); this.filter(true); } super.show(); }
  filter(quiet) {
    const q = this.inp.value.trim().toLowerCase(); for (const o of this.opts) o.hidden = !this.nofilter && !!q && !o.dataset.k.includes(q);   // ponytail: substring match, swap in fuzzy scoring if lists get long
    for (const g of this.$$('.grp')) g.hidden = !g.querySelector('.opt:not([hidden])');
    const v = this.vis, e = this.$('.empty'), was = !e.hidden; e.hidden = v.length > 0 || this.loading; this.mark(v[0]);
    if (!v.length && !was && !quiet && !this.loading) { const c = box(e); sfx(word('shiin', 'gogo'), c.x, c.y - 26, { size: 150, rot: -0.04, life: 1.3, ...dotted() }); }
  }
  get vis() { return this.opts.filter((o) => !o.hidden); }
  mark(o, hover) {
    if (this.act) this.act.setAttribute('aria-selected', 'false'); this.act = o;
    if (!o) return this.inp.removeAttribute('aria-activedescendant'); o.setAttribute('aria-selected', 'true'); this.inp.setAttribute('aria-activedescendant', o.id);
    if (!hover) o.scrollIntoView({ block: 'nearest' });
  }
  pick(o) {
    if (this.state !== 1) return; const c = box(o); burst(c.x - c.w / 2 + 34, c.y, { r: 36, spikes: 11, life: 0.36 }); sfx(word('pochi', 'kachi'), c.x + c.w * 0.18, c.y - 34, { size: 92, rot: -0.1, life: 0.8 });
    this.emit('select', { value: o.dataset.value, label: o.textContent.trim() }); this.close(o.dataset.value);
  }
  leave() { this.shrink(); }
  pose(dt) { super.pose(dt); const y = this.ss.step(dt); this.inp.style.transform = Math.abs(y - 1) < 0.0006 ? '' : `scale(${y})`; }
}
fx.define('sakuga-command', SakugaCommand);
})();
