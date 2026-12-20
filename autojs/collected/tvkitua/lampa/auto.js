(function () {
    'use strict';

    if (window.__lampa_profile_auto_loaded) return;
    window.__lampa_profile_auto_loaded = true;

    function extractDir(src) {
        if (!src || typeof src !== 'string') return '';
        var clean = src.split('#')[0].split('?')[0];
        var idx = clean.lastIndexOf('/');
        return idx >= 0 ? clean.slice(0, idx + 1) : '';
    }

    function resolveBaseUrl() {
        if (window.LampaLoader && window.LampaLoader.resolveBaseUrl) {
            return window.LampaLoader.resolveBaseUrl('auto.js');
        }
        if (typeof document === 'undefined') return '';
        if (document.currentScript && document.currentScript.src) {
            return extractDir(document.currentScript.src);
        }
        var scripts = document.getElementsByTagName('script');
        var i;
        for (i = scripts.length - 1; i >= 0; i--) {
            var src = scripts[i] && scripts[i].src;
            if (src && /(?:^|\/)auto\.js$/i.test(src.split('#')[0].split('?')[0])) {
                return extractDir(src);
            }
        }
        return '';
    }

    function isOldDevice() {
        var ua = (typeof navigator !== 'undefined' && navigator.userAgent) ? navigator.userAgent : '';
        if (/Tizen\s*[1-4]\./i.test(ua)) return true;
        if (/Maple|Orsay|NetCast/i.test(ua)) return true;
        if (/Web0S.*(?:Safari\/53[0-7]|Chrome\/[3-7]\d\.)/i.test(ua)) return true;

        // Feature checks avoid eval/new Function to stay CSP-safe; replaceAll requires Chrome 85+ / Safari 13.1+.
        if (typeof Promise === 'undefined') return true;
        if (typeof Array.prototype.flat !== 'function') return true;
        if (typeof Object.fromEntries !== 'function') return true;
        if (typeof String.prototype.replaceAll !== 'function') return true;

        return false;
    }

    function applyLiteFallbackDefaults() {
        if (!window.Lampa || !Lampa.Storage) return;
        if (Lampa.Storage.get('lampa_cfg_lite_v1', false)) return;

        Lampa.Storage.set('language', 'uk');
        Lampa.Storage.set('animation', false);
        Lampa.Storage.set('background', false);
        Lampa.Storage.set('glass_style', false);
        Lampa.Storage.set('light_version', true);
        Lampa.Storage.set('poster_size', 'w200');
        Lampa.Storage.set('card_interfice_reactions', false);
        Lampa.Storage.set('lampa_cfg_lite_v1', true);
    }

    // Capture synchronously before async ready callbacks clear document.currentScript.
    var baseUrl = resolveBaseUrl();
    if (baseUrl) {
        window.__lampa_base_url = baseUrl;
    }

    function run() {
        if (!window.Lampa || !Lampa.Utils || !Lampa.Utils.putScriptAsync) return;

        if (baseUrl) {
            var targetProfile = isOldDevice() ? 'lite.js' : 'full.js';
            var loadProfile = function () {
                if (window.LampaLoader) {
                    window.LampaLoader.loadScripts([baseUrl + targetProfile]);
                } else {
                    Lampa.Utils.putScriptAsync([baseUrl + targetProfile], function () {});
                }
            };

            if (window.LampaLoader) {
                loadProfile();
            } else {
                Lampa.Utils.putScriptAsync([baseUrl + 'core/loader.js'], loadProfile);
            }
            return;
        }

        applyLiteFallbackDefaults();
        Lampa.Utils.putScriptAsync([
            'https://uakino.ofreshofresh.workers.dev/uakino.js',
            'https://films.aartzz.pp.ua/l',
            'https://nb557.github.io/plugins/online_mod.js',
            'https://lampame.github.io/main/n.js',
            'https://nb557.github.io/plugins/rating.js',
            'https://mastermagic98.github.io/l_plugins/se.js'
        ], function () {});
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
