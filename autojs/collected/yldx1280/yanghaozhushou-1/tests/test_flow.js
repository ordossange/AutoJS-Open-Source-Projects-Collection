/**
 * tests/test_flow.js —— 用 vm + 假 Auto.js 运行时跑真实逻辑
 * 覆盖：关键词解析 / 关键词命中 / 不相关跳过 / 广告跳过 / 直播跳过 / 空关键词保护
 *
 * 运行：node tests/test_flow.js
 */
const vm = require('vm');
const fs = require('fs');
const path = require('path');

const SRC = path.join(__dirname, '..', 'main.js');
const src = fs.readFileSync(SRC, 'utf8')
    .replace(/<ScrollView\b[\s\S]*?<\/ScrollView>/, '"<XML>"')
    .replace(/<vertical\b[\s\S]*?<\/vertical>/, '"<XML>"');

let screenTexts = [];
const logLines = [];
const clicked = [];

function nodeList(arr) {
    return { size: () => arr.length, get: (i) => arr[i], findOnce: () => arr[0] || null };
}
function node(t) {
    return { text: () => t, click: () => { clicked.push(t); return true; }, setText: () => {} };
}

const uiStub = new Proxy({}, {
    get(t, k) {
        if (k === 'layout') return () => {};
        if (k === 'run') return (fn) => fn();
        if (k === 'emitter') return { on: () => {} };
        const o = {
            on: () => {}, setText: () => {}, getText: () => '0', setSelection: () => {},
            getSelectedItemPosition: () => 0, click: () => {}, setPosition: () => {},
            setTouchable: () => {}, close: () => {}, setTextColor: () => {}
        };
        return t[k] || (t[k] = o);
    }
});

const sandbox = {
    ui: uiStub,
    auto: { service: {}, waitFor: () => {} },
    dialogs: { alert: () => {} },
    files: {
        read: () => { throw new Error('no file'); },
        write: () => {},
        join: (...a) => a.join('/'),
        cwd: () => '/sdcard'
    },
    storages: { create: () => ({ get: () => undefined, put: () => {} }) },
    device: { width: 1080, height: 1920, release: '12' },
    app: { launchPackage: () => {}, startActivity: () => {}, viewFile: () => {} },
    log: (s) => logLines.push(s),
    toast: () => {},
    sleep: () => {},
    random: (a, b) => (b === undefined ? Math.random() * a : a + Math.floor(Math.random() * (b - a))),
    threads: { start: (fn) => fn() },
    floaty: { rawWindow: () => new Proxy({}, { get: () => () => {} }) },
    http: { get: () => ({ statusCode: 404, body: { string: () => '{}', bytes: () => [] } }) },
    setInterval: () => 0, setTimeout: () => 0,
    clearInterval: () => {}, clearTimeout: () => {},
    back: () => {}, swipe: () => {},
    className: () => ({ find: () => nodeList(screenTexts.map(node)) }),
    text: (t) => ({
        findOnce: () => (screenTexts.indexOf(t) >= 0 ? node(t) : null),
        exists: () => screenTexts.indexOf(t) >= 0
    }),
    textContains: (t) => ({ exists: () => screenTexts.some((s) => s.indexOf(t) >= 0) }),
    desc: () => ({ findOnce: () => null, exists: () => false }),
    descContains: () => ({ findOnce: () => null, exists: () => false }),
    console
};

vm.createContext(sandbox);
vm.runInContext(src, sandbox, { filename: 'main.js' });

let pass = 0, total = 0;
function check(name, ok, extra) {
    total++;
    if (ok) pass++;
    console.log(`${ok ? 'PASS' : 'FAIL'}  ${name}${extra ? '  | ' + extra : ''}`);
}

// 1) 关键词解析
const kws = sandbox.parseKeywords('剪辑,影视，观影 , ,60帧');
check('parseKeywords 支持中英文逗号并去空',
    kws.length === 4 && kws[3] === '60帧', JSON.stringify(kws));

// 2) 关键词命中
screenTexts = ['推荐', '这是一段剪辑教学视频', '3.2万', '点赞'];
let r = sandbox._视频检测(kws);
check('关键词命中', r.ok === true && r.keyword === '剪辑', `keyword=${r.keyword} cost=${r.cost}ms`);

// 3) 不相关
screenTexts = ['推荐', '今天天气不错', '点赞'];
r = sandbox._视频检测(kws);
check('不相关跳过', r.ok === false && r.reason.indexOf('不包含关键词') >= 0, r.reason);

// 4) 广告
screenTexts = ['广告', '剪辑教程', '点赞'];
r = sandbox._视频检测(kws);
check('广告跳过', r.reason === '广告作品，自动跳过', r.reason);

// 5) 直播
screenTexts = ['直播中', '进入直播间', '剪辑'];
r = sandbox._视频检测(kws);
check('直播跳过', r.reason === '直播中，自动跳过', r.reason);

// 6) 空关键词保护（不应抛异常，且应打日志/弹窗）
let threw = false;
try {
    sandbox._养号({ khd: 0, totalMin: 1, likeRate: 10, minSec: 1, maxSec: 2, keywords: '' });
} catch (e) { threw = true; }
check('空关键词保护', !threw);

console.log(`\n通过用例数: ${pass}/${total}`);
process.exit(pass === total ? 0 : 1);
