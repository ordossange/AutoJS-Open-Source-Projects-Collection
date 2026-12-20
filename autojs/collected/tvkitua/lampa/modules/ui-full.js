(function () {
    'use strict';

    if (window.__lampa_mod_ui_full_loaded) return;
    window.__lampa_mod_ui_full_loaded = true;

    var plugins = [
        // OpenSubtitles v3 with Ukrainian priority (ES6+ only; never include in lite profile)
        'https://mastermagic98.github.io/l_plugins/subtitles.js',
        // IMDb trending trailers row
        'https://lampame.github.io/main/timdb.js',
        // CommunityWatches curated collections
        'https://lampame.github.io/main/cw.js'
        // Optional plugins (add a comma above and uncomment to enable):
        // 'https://lampame.github.io/main/lme.js',
        // 'https://lampame.github.io/main/kb.js',
        // 'https://darknotevil.github.io/lampa-plugins-collection/collections.js'
    ];

    if (window.LampaLoader) {
        window.LampaLoader.loadScripts(plugins);
    } else if (window.Lampa && Lampa.Utils && Lampa.Utils.putScriptAsync) {
        Lampa.Utils.putScriptAsync(plugins, function () {});
    }
})();
