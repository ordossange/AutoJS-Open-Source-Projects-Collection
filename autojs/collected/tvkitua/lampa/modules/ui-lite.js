(function () {
    'use strict';

    if (window.__lampa_mod_ui_lite_loaded) return;
    window.__lampa_mod_ui_lite_loaded = true;

    var plugins = [
        // Nightingale: Ukrainian audio availability badge on cards
        'https://lampame.github.io/main/n.js',
        // IMDb and TMDB ratings
        'https://nb557.github.io/plugins/rating.js',
        // Series airing status and episode count
        'https://mastermagic98.github.io/l_plugins/se.js',
        // Ukrainian content catalog section
        'https://mastermagic98.github.io/l_plugins/cat_ua.js',
        // Graphical movie logos instead of plain text titles
        'https://mastermagic98.github.io/l_plugins/logo_title.js',
        // Sidebar menu visibility toggles (all items visible by default)
        'https://mastermagic98.github.io/l_plugins/hide_menu.js'
        // Optional ES5 plugins (add a comma above and uncomment to enable):
        // 'https://nb557.github.io/plugins/not_mobile.js',
        // 'https://nb557.github.io/plugins/reset_subs.js'
    ];

    if (window.LampaLoader) {
        window.LampaLoader.loadScripts(plugins);
    } else if (window.Lampa && Lampa.Utils && Lampa.Utils.putScriptAsync) {
        Lampa.Utils.putScriptAsync(plugins, function () {});
    }
})();
