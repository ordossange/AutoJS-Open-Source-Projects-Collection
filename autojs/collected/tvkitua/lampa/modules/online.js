(function () {
    'use strict';

    if (window.__lampa_mod_online_loaded) return;
    window.__lampa_mod_online_loaded = true;

    var plugins = [
        // UAKino: Ukrainian online balancer (ES5 Babel build)
        'https://uakino.ofreshofresh.workers.dev/uakino.js',
        // UAFilms: Ukrainian online balancer (ES5 build)
        'https://films.aartzz.pp.ua/l',
        // Online_Mod: multi-balancer fallback (HDRezka, Collaps, Alloha, Kodik, Filmix, Lumex, Vibix)
        'https://nb557.github.io/plugins/online_mod.js'
    ];

    if (window.LampaLoader) {
        window.LampaLoader.loadScripts(plugins);
    } else if (window.Lampa && Lampa.Utils && Lampa.Utils.putScriptAsync) {
        Lampa.Utils.putScriptAsync(plugins, function () {});
    }
})();
