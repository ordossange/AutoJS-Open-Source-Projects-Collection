(function () {
    'use strict';

    if (window.__lampa_mod_tv_loaded) return;
    window.__lampa_mod_tv_loaded = true;

    var plugins = [
        // TryzubTV: Ukrainian TV channels provider
        'https://lampame.github.io/main/ttv.js'
    ];

    if (window.LampaLoader) {
        window.LampaLoader.loadScripts(plugins);
    } else if (window.Lampa && Lampa.Utils && Lampa.Utils.putScriptAsync) {
        Lampa.Utils.putScriptAsync(plugins, function () {});
    }
})();
