// Test-only stand-in for the chrome.* APIs so popup.html can run in a normal tab
// (see popup-harness.html). Not part of the extension.
(() => {
  const pageWin = () => parent.document.getElementById('page').contentWindow;
  const mem = JSON.parse(parent.sessionStorage.getItem('stubStore') || '{}');
  const persist = () => parent.sessionStorage.setItem('stubStore', JSON.stringify(mem));
  const local = {
    async get(k) {
      const keys = typeof k === 'string' ? [k] : Array.isArray(k) ? k : Object.keys(mem);
      const o = {};
      for (const x of keys) if (x in mem) o[x] = structuredClone(mem[x]);
      return o;
    },
    async set(o) { Object.assign(mem, structuredClone(o)); persist(); },
  };
  const forbidden = async () => { throw new Error('chrome.storage.sync must never be used'); };
  const log = (m) => parent.postMessage({ log: m }, '*');

  window.chrome = {
    storage: { local, sync: { get: forbidden, set: forbidden } },
    tabs: { async query() { return [{ id: 1, url: parent.restricted ? 'chrome://newtab/' : pageWin().location.href }]; } },
    permissions: {
      async request({ origins }) {
        const ok = parent.grantPermission !== false;
        if (ok) origins.forEach((o) => parent.granted.add(o));
        log(`permission prompt for ${origins} -> ${ok ? 'allowed' : 'denied'}`);
        return ok;
      },
      async contains({ origins }) { return origins.every((o) => parent.granted.has(o)); },
      async remove({ origins }) { origins.forEach((o) => parent.granted.delete(o)); return true; },
    },
    action: {
      async setBadgeText(o) { parent.document.getElementById('badge').textContent = o.text || '(none)'; },
      async setBadgeBackgroundColor() {},
    },
    scripting: {
      async getRegisteredContentScripts() { return parent.registered ? [parent.registered] : []; },
      async registerContentScripts([d]) { parent.registered = d; },
      async updateContentScripts([d]) { parent.registered = d; },
      async unregisterContentScripts() { parent.registered = null; },
      async executeScript({ files, func, args = [] }) {
        if (parent.restricted) throw new Error('Cannot access contents of url "chrome://newtab/".');
        const w = pageWin();
        if (files) {
          for (const f of files) {
            await new Promise((res, rej) => {
              const s = w.document.createElement('script');
              s.src = '/' + f;
              s.onload = res; s.onerror = rej;
              w.document.head.appendChild(s);
            });
          }
          return [{}];
        }
        // Like Chrome: the function is serialized and run inside the page.
        const fn = new w.Function('return (' + func.toString() + ')')();
        const result = await fn(...structuredClone(args));
        log(func.toString().slice(0, 60));
        return [{ result: result === undefined ? undefined : structuredClone(result) }];
      },
    },
  };
})();
