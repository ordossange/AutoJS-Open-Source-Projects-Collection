(function () {
    'use strict';

    if (window.LampaLoader) return;

    function extractDir(src) {
        if (!src || typeof src !== 'string') return '';
        var clean = src.split('#')[0].split('?')[0];
        var idx = clean.lastIndexOf('/');
        return idx >= 0 ? clean.slice(0, idx + 1) : '';
    }

    function escapeRegExp(value) {
        return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
    }

    function resolveBaseUrl(scriptName) {
        if (typeof document === 'undefined') return '';
        if (document.currentScript && document.currentScript.src) {
            return extractDir(document.currentScript.src);
        }
        if (!scriptName || typeof scriptName !== 'string') return '';

        var pattern = new RegExp('(?:^|/)' + escapeRegExp(scriptName) + '$', 'i');
        var scripts = document.getElementsByTagName('script');
        var i;
        for (i = scripts.length - 1; i >= 0; i--) {
            var src = scripts[i] && scripts[i].src;
            if (src && pattern.test(src.split('#')[0].split('?')[0])) {
                return extractDir(src);
            }
        }
        return '';
    }

    function onReady(callback) {
        if (typeof callback !== 'function') return;

        var fired = false;
        function runOnce() {
            if (fired) return;
            fired = true;
            callback();
        }

        if (window.appready) {
            runOnce();
        } else if (window.Lampa && Lampa.Listener) {
            Lampa.Listener.follow('app', function (event) {
                if (event && event.type === 'ready') {
                    runOnce();
                }
            });
        } else {
            setTimeout(runOnce, 1500);
        }
    }

    function loadScripts(urls, done) {
        var onDone = typeof done === 'function' ? done : function () {};
        if (!window.Lampa || !Lampa.Utils || !Lampa.Utils.putScriptAsync) return;
        if (!urls || !urls.length) {
            onDone();
            return;
        }

        if (!window.__lampa_loaded_urls) {
            window.__lampa_loaded_urls = {};
        }

        var queue = [];
        var i;
        for (i = 0; i < urls.length; i++) {
            var url = urls[i];
            if (typeof url === 'string' && url && !window.__lampa_loaded_urls[url]) {
                window.__lampa_loaded_urls[url] = true;
                queue.push(url);
            }
        }

        if (!queue.length) {
            onDone();
            return;
        }

        Lampa.Utils.putScriptAsync(queue, onDone);
    }

    function applyOnce(storageKey, settings) {
        if (!window.Lampa || !Lampa.Storage || !storageKey || !settings) return false;
        if (Lampa.Storage.get(storageKey, false)) return false;

        var key;
        for (key in settings) {
            if (Object.prototype.hasOwnProperty.call(settings, key)) {
                Lampa.Storage.set(key, settings[key]);
            }
        }
        Lampa.Storage.set(storageKey, true);
        return true;
    }

    function ensureLoaded(guardKey) {
        if (!guardKey) return false;
        if (window[guardKey]) return false;
        window[guardKey] = true;
        return true;
    }

    window.LampaLoader = {
        extractDir: extractDir,
        resolveBaseUrl: resolveBaseUrl,
        onReady: onReady,
        loadScripts: loadScripts,
        applyOnce: applyOnce,
        ensureLoaded: ensureLoaded
    };
})();
