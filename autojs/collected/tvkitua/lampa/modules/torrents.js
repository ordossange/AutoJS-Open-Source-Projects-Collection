(function () {
    'use strict';

    if (window.__lampa_mod_torrents_loaded) return;
    window.__lampa_mod_torrents_loaded = true;

    var plugins = [
        // Enables the built-in torrents section over HTTPS
        'https://nb557.github.io/plugins/etor.js',
        // Public Jacred torrent parser switcher
        'https://lampame.github.io/main/pubtorr.js',
        // TorrServer ffprobe track and codec inspector before playback
        'https://lampame.github.io/main/tstracks.js',
        // Torrent list sorting by quality and seeders with filters
        'https://darknotevil.github.io/lampa-plugins-collection/torrents.js'
        // Optional ES5 plugins (add a comma above and uncomment to enable):
        // 'https://mastermagic98.github.io/l_plugins/tqua.js',
        // 'http://cub.red/plugin/dlna'
    ];

    if (window.LampaLoader) {
        window.LampaLoader.loadScripts(plugins);
    } else if (window.Lampa && Lampa.Utils && Lampa.Utils.putScriptAsync) {
        Lampa.Utils.putScriptAsync(plugins, function () {});
    }
})();
