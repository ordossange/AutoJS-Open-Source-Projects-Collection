// Sakuga Avatar: a round picture with an initials fallback and a status dot. Plain at rest; a new status pops the dot with wedges.
// <sakuga-avatar-group max="3"> overlaps avatars and shows +N for the rest; hovering it fans them out on an overshoot, and an avatar
// added to the group later pops in with a puff.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, at, esc, puff, ticks } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const TONES = ['var(--sk-pri)', 'var(--sk-soft)', 'var(--sk-card)'], INKS = ['var(--sk-pri-ink, #1d1a4a)', 'var(--sk-ink)', 'var(--sk-ink)'];   // text on each tone
const initials = (n) => { const w = String(n || '?').trim().split(/\s+/); return ((w[0]?.[0] || '?') + (w.length > 1 ? w[w.length - 1][0] : '')).toUpperCase(); };

class SakugaAvatar extends fx.Base {
  static observedAttributes = ['src', 'name', 'status'];
  static css = `
    :host { --size: 44px; }
    .a { position: relative; display: block; width: var(--size); height: var(--size); will-change: transform; }
    .f { display: grid; place-items: center; width: 100%; height: 100%; overflow: hidden; border: 2.6px solid var(--sk-ink); border-radius: 50%; background: var(--tone); color: var(--tone-ink, inherit); box-shadow: 2px 3px 0 var(--sk-soft); font: italic 800 calc(var(--size) * .38)/1 ${DISP}; letter-spacing: -.02em; user-select: none; }
    img { width: 100%; height: 100%; object-fit: cover; } img[hidden] { display: none; }
    .dot { position: absolute; right: -1px; bottom: -1px; width: calc(var(--size) * .3); height: calc(var(--size) * .3); min-width: 10px; min-height: 10px; border: 2.4px solid var(--sk-ink); border-radius: 50%; background: var(--st); box-shadow: 0 0 0 2px var(--sk-card); will-change: transform; }
    .dot:not([data-s]) { display: none; }
    .dot[data-s=online] { --st: var(--sk-acc); } .dot[data-s=away] { --st: var(--sk-soft); } .dot[data-s=busy] { --st: var(--sk-ink); } .dot[data-s=offline] { --st: var(--sk-card); }`;
  attributeChangedCallback(n, old, v) {
    if (!this.ready) return; this.paint();
    if (n === 'status' && v && old !== v) { this.ds.x = 0.2; const c = at(this.$('.dot')); ticks(c.x, c.y, { dir: -0.6, n: 3, r: 9, len: 8, life: 0.4 }); }
  }
  render() { return '<span class="a" part="avatar"><span class="f" role="img"><img alt="" hidden><span class="i"></span></span><i class="dot" part="status"></i></span>'; }
  paint() {
    const name = this.getAttribute('name') || '', st = this.getAttribute('status'), src = this.getAttribute('src'), img = this.$('img'), i = this.$('.i');
    this.$('.f').setAttribute('aria-label', name + (st ? `, ${st}` : '')); i.textContent = initials(name);
    const n = [...name].reduce((h, c) => h + c.charCodeAt(0), 0) % 3; this.style.setProperty('--tone', TONES[n]); this.style.setProperty('--tone-ink', INKS[n]);
    const dot = this.$('.dot'); if (st) dot.dataset.s = st; else delete dot.dataset.s;
    if (src && img.getAttribute('src') !== src) { img.hidden = true; img.onload = () => { img.hidden = false; i.hidden = true; }; img.onerror = () => { img.hidden = true; i.hidden = false; }; img.src = src; }
    if (!src) { img.hidden = true; i.hidden = false; img.removeAttribute('src'); }
  }
  setup() { const z = +this.getAttribute('size'); if (z) this.style.setProperty('--size', z + 'px'); this.s = new Spring(1, 480, 12); this.ds = new Spring(1, 520, 11); this.a = this.$('.a'); this.dot = this.$('.dot'); this.paint(); }
  // a pop in: what the group plays for an avatar added to it
  pop() { this.s.x = 0.3; const c = at(this.a); puff(c.x, c.y + c.h / 2, { size: 7, n: 3, life: 0.5 }); }
  frame(dt) {
    const y = this.s.step(dt), d = this.ds.step(dt);
    this.a.style.transform = Math.abs(y - 1) < 0.002 && Math.abs(this.s.v) < 0.02 ? '' : `scale(${y})`;
    this.dot.style.transform = Math.abs(d - 1) < 0.002 && Math.abs(this.ds.v) < 0.02 ? '' : `scale(${d})`;
  }
}

class SakugaAvatarGroup extends fx.Base {
  static css = `
    .g { display: flex; align-items: center; padding-left: 12px; }
    ::slotted(sakuga-avatar) { margin-left: -12px; transition: margin .3s cubic-bezier(.3, 1.7, .5, 1); }
    .g:hover ::slotted(sakuga-avatar) { margin-left: -4px; }
    .more { display: grid; place-items: center; min-width: 44px; height: 44px; margin-left: -12px; padding: 0 8px; border: 2.6px solid var(--sk-ink); border-radius: 999px; background: var(--sk-ink); color: var(--sk-card, #fff); font: italic 800 15px/1 ${DISP}; box-shadow: 2px 3px 0 var(--sk-soft); transition: margin .3s cubic-bezier(.3, 1.7, .5, 1); }
    .g:hover .more { margin-left: -4px; } .more[hidden] { display: none; }`;
  render() { return `<div class="g" role="group" part="group" aria-label="${esc(this.getAttribute('label') || 'People')}"><slot></slot><span class="more" part="more"></span></div>`; }
  setup() {
    this.seen = new Set(this.avatars());
    this.sync(); new MutationObserver(() => this.sync(true)).observe(this, { childList: true });
  }
  avatars() { return [...this.children].filter((c) => c.localName === 'sakuga-avatar'); }
  sync(live) {
    const all = this.avatars(), max = +(this.getAttribute('max') || 4), more = this.$('.more'), extra = all.length - max;
    all.forEach((a, i) => { a.hidden = i >= max; if (live && !this.seen.has(a) && !a.hidden) requestAnimationFrame(() => a.pop?.()); this.seen.add(a); });
    more.hidden = extra <= 0; more.textContent = '+' + extra; more.setAttribute('aria-label', `${extra} more`);
  }
}
fx.define('sakuga-avatar', SakugaAvatar);
fx.define('sakuga-avatar-group', SakugaAvatarGroup);
})();
