'use strict';

const assert = require('assert');
const fs = require('fs');
const path = require('path');
const vm = require('vm');

const ROOT = path.resolve(__dirname, '..');
const ORIGIN = 'https://example.github.io/lampa/';

const REPO_SCRIPTS = [
    'core/loader.js',
    'modules/online.js',
    'modules/ui-lite.js',
    'modules/ui-full.js',
    'modules/tv.js',
    'modules/torrents.js',
    'auto.js',
    'lite.js',
    'full.js',
    'torrents.js'
];

function readRepoFile(relPath) {
    return fs.readFileSync(path.join(ROOT, relPath), 'utf8');
}

function stripCommentsAndStrings(code) {
    let out = '';
    let i = 0;
    const len = code.length;
    while (i < len) {
        const ch = code[i];
        const next = code[i + 1];

        if (ch === '/' && next === '/') {
            i += 2;
            while (i < len && code[i] !== '\n') i++;
            out += '\n';
            continue;
        }
        if (ch === '/' && next === '*') {
            i += 2;
            while (i < len && !(code[i] === '*' && code[i + 1] === '/')) i++;
            i += 2;
            out += ' ';
            continue;
        }
        if (ch === '\'' || ch === '"') {
            const quote = ch;
            i++;
            while (i < len) {
                if (code[i] === '\\') {
                    i += 2;
                    continue;
                }
                if (code[i] === quote) {
                    i++;
                    break;
                }
                i++;
            }
            out += '""';
            continue;
        }
        out += ch;
        i++;
    }
    return out;
}

function createSandbox(options) {
    const opts = options || {};
    const storage = Object.assign({}, opts.initialStorage || {});
    const externalLoaded = [];
    const localExecuted = [];
    const listeners = {};
    let putScriptCalls = 0;

    const scriptTags = (opts.scriptTags || []).map(function (src) {
        return { src: src };
    });

    const sandbox = {
        console: console,
        setTimeout: function (fn) {
            fn();
        },
        navigator: {
            userAgent: opts.userAgent || ''
        },
        document: {
            currentScript: opts.currentScript === undefined ? null : opts.currentScript,
            getElementsByTagName: function (tag) {
                if (tag === 'script') return scriptTags;
                return [];
            }
        },
        appready: opts.appready !== undefined ? opts.appready : true,
        Lampa: {
            Storage: {
                get: function (key, fallback) {
                    return Object.prototype.hasOwnProperty.call(storage, key) ? storage[key] : fallback;
                },
                set: function (key, value) {
                    storage[key] = value;
                }
            },
            Listener: {
                follow: function (name, cb) {
                    if (!listeners[name]) listeners[name] = [];
                    listeners[name].push(cb);
                }
            },
            Utils: {
                putScriptAsync: function (urls, cb) {
                    putScriptCalls++;
                    for (let i = 0; i < urls.length; i++) {
                        const url = urls[i];
                        if (url.indexOf(ORIGIN) === 0) {
                            const rel = url.slice(ORIGIN.length).split('?')[0].split('#')[0];
                            localExecuted.push(rel);
                            runRepoScript(rel, url);
                        } else {
                            externalLoaded.push(url);
                        }
                    }
                    if (typeof cb === 'function') cb();
                }
            }
        }
    };

    sandbox.window = sandbox;
    const context = vm.createContext(sandbox);

    if (opts.simulateLegacyRuntime) {
        vm.runInContext(
            'delete String.prototype.replaceAll; delete Array.prototype.flat; delete Object.fromEntries;',
            context
        );
    }

    function runRepoScript(relPath, scriptUrl) {
        const prevCurrent = sandbox.document.currentScript;
        if (scriptUrl && !opts.forceNullCurrentScript) {
            sandbox.document.currentScript = { src: scriptUrl };
        } else if (opts.forceNullCurrentScript) {
            sandbox.document.currentScript = null;
        }
        const code = readRepoFile(relPath);
        vm.runInContext(code, context, { filename: relPath });
        sandbox.document.currentScript = prevCurrent;
    }

    function emit(name, payload) {
        const list = listeners[name] || [];
        for (let i = 0; i < list.length; i++) {
            list[i](payload);
        }
    }

    return {
        sandbox: sandbox,
        storage: storage,
        externalLoaded: externalLoaded,
        localExecuted: localExecuted,
        getPutScriptCalls: function () { return putScriptCalls; },
        runRepoScript: runRepoScript,
        emit: emit
    };
}

let passed = 0;

function test(name, fn) {
    fn();
    passed++;
    console.log('PASS: ' + name);
}

test('all repository scripts parse as valid JavaScript', function () {
    for (let i = 0; i < REPO_SCRIPTS.length; i++) {
        const rel = REPO_SCRIPTS[i];
        const code = readRepoFile(rel);
        new vm.Script(code, { filename: rel });
    }
});

test('all repository scripts are strict ES5', function () {
    const forbidden = [
        { name: 'let keyword', re: /\blet\b/ },
        { name: 'const keyword', re: /\bconst\b/ },
        { name: 'arrow function', re: /=>/ },
        { name: 'optional chaining', re: /\?\./ },
        { name: 'nullish coalescing', re: /\?\?/ },
        { name: 'template literal', re: /`/ },
        { name: 'class keyword', re: /\bclass\b/ },
        { name: 'async keyword', re: /\basync\b/ },
        { name: 'spread/rest operator', re: /\.\.\./ }
    ];

    for (let i = 0; i < REPO_SCRIPTS.length; i++) {
        const rel = REPO_SCRIPTS[i];
        const stripped = stripCommentsAndStrings(readRepoFile(rel));
        for (let j = 0; j < forbidden.length; j++) {
            const rule = forbidden[j];
            assert.strictEqual(
                rule.re.test(stripped),
                false,
                rel + ' contains forbidden ES6+ syntax: ' + rule.name
            );
        }
    }
});

test('tracked repository files contain zero emojis', function () {
    const emojiRe = /[\u{1F300}-\u{1FAFF}\u{2600}-\u{27BF}]/u;
    const filesToCheck = REPO_SCRIPTS.concat(['package.json', 'tests/verify.js']);
    for (let i = 0; i < filesToCheck.length; i++) {
        const rel = filesToCheck[i];
        const content = readRepoFile(rel);
        assert.strictEqual(emojiRe.test(content), false, rel + ' contains an emoji character');
    }
});

test('auto.js routes Tizen 2.4 legacy TV to lite.js without ES6+ plugins', function () {
    const env = createSandbox({
        userAgent: 'Mozilla/5.0 (SMART-TV; Linux; Tizen 2.4.0) AppleWebkit/538.1 (KHTML, like Gecko) SamsungBrowser/1.1 TV Safari/538.1',
        simulateLegacyRuntime: true
    });

    env.runRepoScript('auto.js', ORIGIN + 'auto.js');

    assert.ok(env.localExecuted.indexOf('core/loader.js') >= 0, 'core/loader.js must load');
    assert.ok(env.localExecuted.indexOf('lite.js') >= 0, 'lite.js must load on Tizen 2.4');
    assert.strictEqual(env.localExecuted.indexOf('full.js'), -1, 'full.js must not load on Tizen 2.4');
    assert.strictEqual(env.storage.lampa_cfg_lite_v1, true);
    assert.strictEqual(env.storage.language, 'uk');
    assert.strictEqual(env.storage.animation, false);
    assert.strictEqual(env.storage.poster_size, 'w200');
    assert.strictEqual(env.externalLoaded.length, 9);
    assert.strictEqual(
        env.externalLoaded.indexOf('https://mastermagic98.github.io/l_plugins/subtitles.js'),
        -1,
        'ES6+ subtitles.js must never load in lite profile'
    );
});

test('auto.js falls back to scanning script tags when document.currentScript is null', function () {
    const env = createSandbox({
        userAgent: 'Mozilla/5.0 (SMART-TV; Linux; Tizen 2.4.0) AppleWebkit/538.1',
        forceNullCurrentScript: true,
        scriptTags: [
            'https://cdn.example.net/other.js',
            ORIGIN + 'auto.js?v=123#hash'
        ]
    });

    env.runRepoScript('auto.js', null);

    assert.ok(env.localExecuted.indexOf('lite.js') >= 0, 'lite.js must resolve via script tag scan');
    assert.strictEqual(env.externalLoaded.length, 9);
});

test('auto.js routes modern Android TV to full.js with all 13 plugins', function () {
    const env = createSandbox({
        userAgent: 'Mozilla/5.0 (Linux; Android 12; Chromecast) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/118.0.0.0 Safari/537.36'
    });

    env.runRepoScript('auto.js', ORIGIN + 'auto.js');

    assert.ok(env.localExecuted.indexOf('full.js') >= 0, 'full.js must load on modern devices');
    assert.strictEqual(env.localExecuted.indexOf('lite.js'), -1, 'lite.js must not load on modern devices');
    assert.strictEqual(env.storage.lampa_cfg_full_v1, true);
    assert.strictEqual(env.storage.language, 'uk');
    assert.strictEqual(env.storage.poster_size, 'w300');
    assert.strictEqual(env.storage.animation, undefined, 'full profile must not disable animations');
    assert.strictEqual(env.externalLoaded.length, 13);
    assert.ok(
        env.externalLoaded.indexOf('https://mastermagic98.github.io/l_plugins/subtitles.js') >= 0,
        'subtitles.js must load in full profile'
    );
    assert.ok(
        env.externalLoaded.indexOf('https://lampame.github.io/main/ttv.js') >= 0,
        'TryzubTV must load in full profile'
    );
});

test('lite.js applies defaults only once and preserves subsequent user changes', function () {
    const env = createSandbox({
        initialStorage: {
            lampa_cfg_lite_v1: true,
            poster_size: 'w300'
        }
    });

    env.runRepoScript('lite.js', ORIGIN + 'lite.js');

    assert.strictEqual(env.storage.poster_size, 'w300', 'existing user settings must not be overwritten');
    assert.strictEqual(env.externalLoaded.length, 9);
});

test('torrents.js stacks cleanly on top of lite.js and full.js', function () {
    const liteEnv = createSandbox();
    liteEnv.runRepoScript('lite.js', ORIGIN + 'lite.js');
    liteEnv.runRepoScript('torrents.js', ORIGIN + 'torrents.js');

    assert.strictEqual(liteEnv.externalLoaded.length, 13, '9 lite + 4 torrent plugins');
    assert.ok(liteEnv.externalLoaded.indexOf('https://nb557.github.io/plugins/etor.js') >= 0);
    assert.ok(liteEnv.externalLoaded.indexOf('https://lampame.github.io/main/tstracks.js') >= 0);

    const fullEnv = createSandbox();
    fullEnv.runRepoScript('full.js', ORIGIN + 'full.js');
    fullEnv.runRepoScript('torrents.js', ORIGIN + 'torrents.js');

    assert.strictEqual(fullEnv.externalLoaded.length, 17, '13 full + 4 torrent plugins');
});

test('re-running entrypoints or modules does not double-invoke putScriptAsync', function () {
    const env = createSandbox({
        userAgent: 'Mozilla/5.0 (Linux; Android 12) Chrome/120.0.0.0 Safari/537.36'
    });

    env.runRepoScript('auto.js', ORIGIN + 'auto.js');
    env.runRepoScript('torrents.js', ORIGIN + 'torrents.js');
    const callsBefore = env.getPutScriptCalls();
    const externalBefore = env.externalLoaded.length;

    env.runRepoScript('auto.js', ORIGIN + 'auto.js');
    env.runRepoScript('lite.js', ORIGIN + 'lite.js');
    env.runRepoScript('full.js', ORIGIN + 'full.js');
    env.runRepoScript('torrents.js', ORIGIN + 'torrents.js');
    env.runRepoScript('modules/online.js', ORIGIN + 'modules/online.js');
    env.runRepoScript('modules/ui-lite.js', ORIGIN + 'modules/ui-lite.js');
    env.runRepoScript('modules/ui-full.js', ORIGIN + 'modules/ui-full.js');
    env.runRepoScript('modules/tv.js', ORIGIN + 'modules/tv.js');
    env.runRepoScript('modules/torrents.js', ORIGIN + 'modules/torrents.js');

    assert.strictEqual(env.getPutScriptCalls(), callsBefore, 'no extra putScriptAsync calls allowed');
    assert.strictEqual(env.externalLoaded.length, externalBefore, 'no duplicate external plugin loads');
});

test('auto.js falls back to minimal ES5 plugins when baseUrl cannot be resolved', function () {
    const env = createSandbox({
        forceNullCurrentScript: true,
        scriptTags: []
    });

    env.runRepoScript('auto.js', null);

    assert.strictEqual(env.storage.lampa_cfg_lite_v1, true);
    assert.strictEqual(env.externalLoaded.length, 6);
});

test('auto.js waits for Lampa.Listener ready event when appready is false', function () {
    const env = createSandbox({
        appready: false,
        userAgent: 'Mozilla/5.0 (Linux; Android 12) Chrome/120.0.0.0 Safari/537.36'
    });

    env.runRepoScript('auto.js', ORIGIN + 'auto.js');
    assert.strictEqual(env.externalLoaded.length, 0, 'nothing should load before app ready');

    env.emit('app', { type: 'init' });
    assert.strictEqual(env.externalLoaded.length, 0, 'non-ready events must be ignored');

    env.emit('app', { type: 'ready' });
    assert.strictEqual(env.externalLoaded.length, 13, 'full profile must load after ready event');
});

console.log('All ' + passed + ' verification tests passed.');
