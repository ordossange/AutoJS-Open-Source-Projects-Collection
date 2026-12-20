(function () {
    'use strict';

    if (window.__lampa_profile_lite_loaded || window.__lampa_base_profile_loaded) return;
    window.__lampa_profile_lite_loaded = true;
    window.__lampa_base_profile_loaded = true;

    function extractDir(src) {
        if (!src || typeof src !== 'string') return '';
        var clean = src.split('#')[0].split('?')[0];
        var idx = clean.lastIndexOf('/');
        return idx >= 0 ? clean.slice(0, idx + 1) : '';
    }

    function resolveBaseUrl() {
        if (window.LampaLoader && window.LampaLoader.resolveBaseUrl) {
            var resolved = window.LampaLoader.resolveBaseUrl('lite.js');
            if (resolved) return resolved;
        }
        if (typeof document !== 'undefined') {
            if (document.currentScript && document.currentScript.src) {
                return extractDir(document.currentScript.src);
            }
            var scripts = document.getElementsByTagName('script');
            var i;
            for (i = scripts.length - 1; i >= 0; i--) {
                var src = scripts[i] && scripts[i].src;
                if (src && /(?:^|\/)lite\.js$/i.test(src.split('#')[0].split('?')[0])) {
                    return extractDir(src);
                }
            }
        }
        return window.__lampa_base_url || '';
    }

    var baseUrl = resolveBaseUrl();
    if (baseUrl) {
        window.__lampa_base_url = baseUrl;
    }

    var liteSettings = {
        language: 'uk',
        animation: false,
        background: false,
        glass_style: false,
        light_version: true,
        poster_size: 'w200',
        card_interfice_reactions: false
    };

    function boot() {
        if (!window.LampaLoader || !baseUrl) return;
        window.LampaLoader.applyOnce('lampa_cfg_lite_v1', liteSettings);
        window.LampaLoader.loadScripts([
            baseUrl + 'modules/online.js',
            baseUrl + 'modules/ui-lite.js'
        ]);
    }

    function run() {
        if (!window.Lampa || !Lampa.Utils || !Lampa.Utils.putScriptAsync) return;
        if (window.LampaLoader) {
            boot();
        } else if (baseUrl) {
            Lampa.Utils.putScriptAsync([baseUrl + 'core/loader.js'], boot);
        }
    }

    if (window.LampaLoader) {
        window.LampaLoader.onReady(run);
    } else if (window.appready) {
        run();
    } else if (window.Lampa && Lampa.Listener) {
        Lampa.Listener.follow('app', function (event) {
            if (event && event.type === 'ready') {
                run();
            }
        });
    } else {
        setTimeout(run, 1500);
    }
})();
