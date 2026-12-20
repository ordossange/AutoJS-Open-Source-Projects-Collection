/* Tiny i18n helper. Reads _locales/{en,ru}/messages.json itself (chrome.i18n cannot switch
 * language at runtime). Language: settings.lang override ('en' | 'ru') -> browser UI language -> 'en'.
 * Works on extension pages, in the service worker (importScripts) and in Node (tests). */
(function (root, factory) {
  const api = factory(root);
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.I18n = api;
})(typeof self !== 'undefined' ? self : this, function (root) {
  'use strict';

  const LANGS = ['en', 'ru'];
  const LOCALES = { en: 'en-US', ru: 'ru-RU' };
  const msgs = { en: {}, ru: {} };
  const listeners = [];
  let override = 'auto';
  let current = 'en';
  let readyPromise = null;

  const isNode = typeof module === 'object' && !!module.exports && typeof chrome === 'undefined';

  function browserLang() {
    try {
      const l = (chrome.i18n.getUILanguage() || '').toLowerCase();
      return l.startsWith('ru') ? 'ru' : 'en';
    } catch (_) { return 'en'; }
  }

  function resolve() {
    return LANGS.includes(override) ? override : browserLang();
  }

  function setOverride(v) {
    override = LANGS.includes(v) ? v : 'auto';
    const next = resolve();
    const changed = next !== current;
    current = next;
    return changed;
  }

  function flat(json) {
    const out = {};
    for (const k of Object.keys(json || {})) out[k] = json[k] && json[k].message;
    return out;
  }

  /** Translate key; $1, $2... are replaced by substitutions. */
  function t(key, ...subs) {
    let m = msgs[current][key];
    if (m == null) m = msgs.en[key];
    if (m == null) return key;
    return m.replace(/\$(\d)/g, (_, n) => (subs[n - 1] != null ? String(subs[n - 1]) : ''));
  }

  function init() {
    if (readyPromise) return readyPromise;
    if (isNode) {
      const fs = require('fs'), path = require('path');
      for (const l of LANGS) {
        msgs[l] = flat(JSON.parse(fs.readFileSync(path.join(__dirname, '..', '_locales', l, 'messages.json'), 'utf8')));
      }
      readyPromise = Promise.resolve();
      return readyPromise;
    }
    readyPromise = (async () => {
      await Promise.all(LANGS.map(async (l) => {
        const r = await fetch(chrome.runtime.getURL(`_locales/${l}/messages.json`));
        msgs[l] = flat(await r.json());
      }));
      try {
        const { settings } = await chrome.storage.local.get('settings');
        setOverride(settings && settings.lang);
        chrome.storage.onChanged.addListener((ch) => {
          if (!ch.settings) return;
          const nv = ch.settings.newValue || {};
          if (nv.lang === (ch.settings.oldValue || {}).lang) return;
          if (setOverride(nv.lang)) { applyDom(); listeners.forEach((fn) => { try { fn(current); } catch (_) { /* ignore */ } }); }
        });
      } catch (_) { /* storage unavailable */ }
    })();
    return readyPromise;
  }

  /** Applies data-i18n, data-i18n-placeholder, data-i18n-title (and data-i18n-html-lang) to the DOM. */
  function applyDom(scope) {
    if (typeof document === 'undefined') return;
    const r = scope || document;
    r.querySelectorAll('[data-i18n]').forEach((e) => { e.textContent = t(e.getAttribute('data-i18n')); });
    r.querySelectorAll('[data-i18n-placeholder]').forEach((e) => { e.placeholder = t(e.getAttribute('data-i18n-placeholder')); });
    r.querySelectorAll('[data-i18n-title]').forEach((e) => { e.title = t(e.getAttribute('data-i18n-title')); });
    if (document.documentElement) document.documentElement.lang = current;
    const title = document.querySelector('title[data-i18n]');
    if (title) document.title = t(title.getAttribute('data-i18n'));
  }

  if (isNode) init(); // Node: messages are loaded synchronously

  return {
    LANGS,
    init,
    t,
    apply: applyDom,
    lang: () => current,
    locale: () => LOCALES[current],
    onChange: (fn) => { listeners.push(fn); },
    setOverride, // for tests
  };
});
