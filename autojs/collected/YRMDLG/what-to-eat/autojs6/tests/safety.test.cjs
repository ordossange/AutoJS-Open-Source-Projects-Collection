'use strict';

const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');

const config = require('../config');

const runtimeFiles = [
  'taobao-flash-review.js',
  'config.js',
  'core.js',
  'rules.js',
  'taobao-adapter.js',
];
const runtimeSources = Object.fromEntries(
  runtimeFiles.map((file) => [
    file,
    fs.readFileSync(path.join(__dirname, '..', file), 'utf8'),
  ]),
);
const allRuntimeSource = Object.values(runtimeSources).join('\n');
const mainSource = runtimeSources['taobao-flash-review.js'];

test('运行时代码不包含网络后端、设备序列号或账号标识', () => {
  assert.doesNotMatch(allRuntimeSource, /\bhttp\s*\./i);
  assert.doesNotMatch(allRuntimeSource, /railway\.app|NEXT_PUBLIC_API_URL|user_token/i);
  assert.doesNotMatch(allRuntimeSource, /device\s*\.\s*serial|getAndroidId|imei|subscriberId/i);
});

test('诊断只保留协议 payload 和摘要，调试截图默认关闭', () => {
  assert.equal(config.DIAGNOSTIC_DIRECTORY, '/sdcard/脚本/what-to-eat/diagnostics');
  assert.equal(config.SAVE_DEBUG_SCREENSHOTS, false);
  assert.match(mainSource, /writeDiagnosticJson\('last-payload\.json', envelope\)/);
  assert.match(mainSource, /writeDiagnosticJson\('last-result\.json'/);
  assert.match(mainSource, /writeDiagnosticJson\('last-error\.json'/);
  assert.match(mainSource, /if \(!config\.SAVE_DEBUG_SCREENSHOTS\) return;[\s\S]+images\.save\(/);
  assert.doesNotMatch(
    mainSource,
    /writeDiagnostic(?:Json|Text)\([^\n]+state\.reviews/,
  );
});

test('主脚本只绑定一次悬浮按钮 click，不点击淘宝页面内容', () => {
  const memberClicks = mainSource.match(/\.click\s*\(/g) || [];
  assert.equal(memberClicks.length, 1);
  assert.match(mainSource, /floatWindow\.captureButton\.click\s*\(function/);
  assert.doesNotMatch(mainSource, /(?:text|textMatches|desc|id|className)\s*\([^\n]+\)\s*\.click\s*\(/);
  assert.doesNotMatch(mainSource, /(^|[^\w.])click\s*\(/m);
});

test('滚动严格为同 X 坐标的纵向 swipe，最多六屏', () => {
  assert.equal(config.MAX_SCREENS, 6);
  const swipeCalls = mainSource.match(/\bswipe\s*\([^;]+\);/g) || [];
  assert.deepEqual(swipeCalls, [
    'swipe(swipeX, swipeStartY, swipeX, swipeEndY, config.SWIPE_DURATION_MS);',
  ]);
  assert.match(runtimeSources['taobao-adapter.js'], /consecutiveNoNewScreens/);
});

test('截图授权先于按钮回调，截图前隐藏悬浮窗并使用工作线程', () => {
  assert.equal((mainSource.match(/requestScreenCapture\s*\(/g) || []).length, 1);
  assert.ok(mainSource.indexOf('requestScreenCapture(false)') < mainSource.indexOf('.captureButton.click'));
  assert.match(mainSource, /hideFloatButton\(\);[\s\S]+threads\.start\(function/);
  assert.match(mainSource, /ocr\.mlkit\.detect\(image\)/);
  assert.doesNotMatch(mainSource, /console\.show\s*\(/);
});

test('只通过 Fragment 打开固定 PWA，危险控件文字不会参与自动操作', () => {
  assert.equal(config.PWA_BASE_URL, 'https://what-to-eat-zeta-ten.vercel.app/');
  assert.match(mainSource, /app\.openUrl\(importUrl\)/);
  assert.match(runtimeSources['core.js'], /'#import='/);
  assert.doesNotMatch(mainSource, /(?:购物车|下单|结算|支付).{0,80}(?:click|press|tap)\s*\(/i);
});
