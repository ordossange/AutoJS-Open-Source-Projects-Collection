// Sakuga Plus autoloader: the first time a <sakuga-*> tag from the Plus kit appears (initial HTML or added later,
// e.g. infinite scroll), load its file plus dependencies, after icon.js and fx-extra.js. Core tags come from sakuga.js.
// Programmatic: window.sakugaLoad('toaster', 'dialog') → Promise when defined.
(() => {
  const P = '/sakuga/plus/';
  const CORE = new Set(['button', 'checkbox', 'radio', 'input', 'tabs', 'progress', 'rating', 'toast', 'tooltip', 'slider', 'toggle']);
  const FILE = { 'avatar-group': 'avatar' };
  const DEPS = {
    dialog: ['_pos'], 'alert-dialog': ['_pos', 'dialog'], command: ['_pos', 'dialog'], sheet: ['_pos', 'dialog'], drawer: ['_pos', 'dialog', 'sheet'],
    popover: ['_pos'], 'hover-card': ['_pos', 'popover'], toaster: ['_pos'],
    'dropdown-menu': ['_pos', '_menu'], 'context-menu': ['_pos', '_menu'], menubar: ['_pos', '_menu'],
    'date-picker': ['calendar'], 'toggle-group': ['toggle-button'], accordion: ['collapsible'],
  };
  const loaded = new Map();
  // A file the page's head already inserted (warm navigation, see Base.astro) is reused; async=false keeps ours queued after it.
  const script = (f) => loaded.get(f) || (remember(f), loaded.set(f, document.querySelector(`script[src="${P}${f}.js"]`) ? Promise.resolve() : new Promise((ok) => {
    const s = Object.assign(document.createElement('script'), { src: P + f + '.js', async: false }); // async=false keeps insertion order
    s.onload = s.onerror = ok; document.head.append(s);
  })).get(f));
  // Files this tab has needed so far (deps before dependents), for the next page's head to load render-blocking. fx-extra stays off the critical path.
  const remember = (f) => { if (f === 'fx-extra') return; try { const k = new Set(JSON.parse(sessionStorage.getItem('sk') || '[]')); if (!k.has(f)) sessionStorage.setItem('sk', JSON.stringify([...k, f])); } catch {} };
  // icon.js is needed at render time; fx-extra (lettering + effects) only fires on interaction, so it loads off the critical path.
  const base = () => script('icon');
  let fxq = false;
  const fxExtra = () => { if (fxq) return; fxq = true; script('fx-extra'); };
  for (const ev of ['pointerdown', 'keydown', 'touchstart']) addEventListener(ev, fxExtra, { once: true, passive: true, capture: true });
  (window.requestIdleCallback || ((f) => setTimeout(f, 1500)))(fxExtra, { timeout: 3000 });
  function load(...names) {
    return Promise.all(names.map((n) => {
      const f = FILE[n] || n;
      base();
      return Promise.all([...(DEPS[f] || []).map(script), script(f)]).then(() => customElements.whenDefined('sakuga-' + n));
    }));
  }
  const scan = (root) => {
    const want = new Set();
    for (const el of root.querySelectorAll(':not(:defined)')) {
      const t = el.localName;
      if (t.startsWith('sakuga-') && !CORE.has(t.slice(7))) want.add(t.slice(7));
    }
    if (want.size) load(...want);
  };
  window.sakugaLoad = load;
  const start = () => {
    scan(document);
    new MutationObserver((ms) => { for (const m of ms) for (const n of m.addedNodes) if (n.nodeType === 1) scan(n.parentNode || n); })
      .observe(document.body, { childList: true, subtree: true });
  };
  document.readyState === 'loading' ? document.addEventListener('DOMContentLoaded', start) : start();
})();
