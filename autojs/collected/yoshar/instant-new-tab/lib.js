// Shared by the new tab page and the settings popup.
var NTP = (function () {
  var AUTO_INTERVAL_MS = 5 * 60 * 1000;

  function getUrl() { return localStorage.getItem('ntp.url') || ''; }

  // Make every relative link/image/etc. point at the site, since the copy is shown from the extension.
  function absolutize(doc, base) {
    var attrs = ['href', 'src', 'poster', 'action', 'data'];
    doc.querySelectorAll('*').forEach(function (el) {
      attrs.forEach(function (a) {
        var v = el.getAttribute(a);
        if (v && !/^(#|javascript:|data:|mailto:|tel:)/i.test(v)) {
          try { el.setAttribute(a, new URL(v, base).href); } catch (e) {}
        }
      });
      var ss = el.getAttribute('srcset');
      if (ss) el.setAttribute('srcset', ss.split(',').map(function (part) {
        var bits = part.trim().split(/\s+/);
        try { bits[0] = new URL(bits[0], base).href; } catch (e) {}
        return bits.join(' ');
      }).join(', '));
      var st = el.getAttribute('style');
      if (st) el.setAttribute('style', fixCssUrls(st, base));
    });
  }

  function fixCssUrls(css, base) {
    return css.replace(/url\(\s*(['"]?)([^'")]+)\1\s*\)/g, function (m, q, u) {
      if (/^(data:|#)/i.test(u)) return m;
      try { return 'url("' + new URL(u, base).href + '")'; } catch (e) { return m; }
    }).replace(/@import\s+(['"])([^'"]+)\1/g, function (m, q, u) {
      try { return '@import "' + new URL(u, base).href + '"'; } catch (e) { return m; }
    });
  }

  function fetchText(u) {
    return fetch(u, { cache: 'no-cache' }).then(function (r) {
      if (!r.ok) throw new Error(u + ' returned ' + r.status);
      return r.text();
    });
  }

  // Download the page + its stylesheets and save them. Resolves to {changed}.
  function refresh() {
    var site = getUrl();
    if (!site) return Promise.reject(new Error('No link set yet'));
    return fetchText(site).then(function (text) {
      var doc = new DOMParser().parseFromString(text, 'text/html');
      var base = doc.querySelector('base[href]') ? new URL(doc.querySelector('base[href]').getAttribute('href'), site).href : site;
      var parts = [];
      doc.head.querySelectorAll('link[rel~="stylesheet"][href], style').forEach(function (el) {
        if (el.tagName === 'STYLE') { parts.push(Promise.resolve(fixCssUrls(el.textContent, base))); return; }
        var u = new URL(el.getAttribute('href'), base).href;
        parts.push(fetchText(u).then(function (css) { return fixCssUrls(css, u); }).catch(function () {
          return '@import "' + u + '";'; // e.g. Google Fonts without CORS: let the browser load it
        }));
      });
      return Promise.all(parts).then(function (cssParts) {
        doc.querySelectorAll('script, noscript').forEach(function (s) { s.remove(); });
        absolutize(doc.body, base);
        var html = doc.body.innerHTML.trim();
        var css = cssParts.join('\n');
        var bodyAttrs = {};
        Array.prototype.forEach.call(doc.body.attributes, function (a) { bodyAttrs[a.name] = a.value; });
        var changed = html !== localStorage.getItem('ntp.html') || css !== localStorage.getItem('ntp.css');
        localStorage.setItem('ntp.html', html);
        localStorage.setItem('ntp.css', css);
        localStorage.setItem('ntp.title', doc.title || '');
        localStorage.setItem('ntp.bodyAttrs', JSON.stringify(bodyAttrs));
        localStorage.setItem('ntp.checked', String(Date.now()));
        localStorage.setItem('ntp.source', site);
        return { changed: changed };
      });
    });
  }


  // Check a typed link. Returns a URL string or throws a friendly message.
  function parseUrl(text) {
    text = (text || '').trim();
    if (text && !/^[a-z]+:\/\//i.test(text)) text = 'https://' + text;
    var u;
    try { u = new URL(text); } catch (e) { throw new Error('That does not look like a web link.'); }
    if (!/^https?:$/.test(u.protocol)) throw new Error('Use an http:// or https:// link.');
    return u.href;
  }

  // Must be called straight from a click: asks the browser for access to the site
  // (no prompt if already allowed), saves the link, and downloads the page.
  function setUrl(href) {
    var origin = new URL(href).origin + '/*';
    return new Promise(function (resolve) {
      chrome.permissions.request({ origins: [origin] }, function (ok) { void chrome.runtime.lastError; resolve(!!ok); });
    }).then(function (ok) {
      if (!ok) throw new Error('The browser did not allow access to that site, so the link was not saved.');
      var prev = getUrl();
      localStorage.setItem('ntp.url', href);
      if (prev !== href) clearCache();
      return refresh();
    });
  }

  function autoRefreshDue() {
    var last = +localStorage.getItem('ntp.checked') || 0;
    return Date.now() - last >= AUTO_INTERVAL_MS;
  }

  function clearCache() {
    ['ntp.html', 'ntp.css', 'ntp.title', 'ntp.bodyAttrs', 'ntp.checked', 'ntp.source'].forEach(function (k) { localStorage.removeItem(k); });
  }

  return { setUrl: setUrl, parseUrl: parseUrl, getUrl: getUrl, refresh: refresh, autoRefreshDue: autoRefreshDue, clearCache: clearCache };
})();
