'use strict';

const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');

const adapter = require('../taobao-adapter');

const fixture = JSON.parse(
  fs.readFileSync(path.join(__dirname, 'fixtures', 'taobao-ocr.json'), 'utf8'),
);

function inspectCase(name, screenIndex = 0) {
  const sample = fixture.cases[name];
  return adapter.inspectTaobaoScreen({
    packageName: sample.packageName,
    width: sample.width,
    height: sample.height,
    screenIndex,
    ocrResults: sample.screens[screenIndex],
  });
}

test('fixture 明确标记为合成 OCR 数据', () => {
  assert.equal(fixture.meta.synthetic, true);
});

test('识别淘宝闪购评论页、评论区域、店名和推荐菜', () => {
  const inspection = inspectCase('normal');

  assert.equal(inspection.isReviewPage, true);
  assert.deepEqual(inspection.reviews, fixture.cases.normal.expectedReviews);
  assert.deepEqual(inspection.shopCandidates, [
    { name: '老乡鸡万达店', platformShopId: null, ocrConfidence: 0.96 },
  ]);
  assert.deepEqual(inspection.recommendedLabels, ['推荐菜：招牌炒饭、鸡汤']);
  assert.equal(inspection.reviews.includes('商家回复'), false);
  assert.equal(inspection.reviews.includes('购物车'), false);
});

test('错误页面缺少评价标题和筛选标记时禁止采集', () => {
  const inspection = inspectCase('wrongPage');

  assert.equal(inspection.isReviewPage, false);
  assert.equal(inspection.reason, 'missing-review-markers');
  assert.deepEqual(inspection.reviews, []);
});

test('非淘宝包名直接拒绝，不因 OCR 文本误判', () => {
  const normal = fixture.cases.normal;
  const inspection = adapter.inspectTaobaoScreen({
    packageName: 'com.example.other',
    width: normal.width,
    height: normal.height,
    ocrResults: normal.screens[0],
  });

  assert.equal(inspection.isReviewPage, false);
  assert.equal(inspection.reason, 'wrong-package');
});

test('识别不到店名时仍保留评论，供 PWA 收件箱处理', () => {
  const inspection = inspectCase('missingShop');

  assert.equal(inspection.isReviewPage, true);
  assert.equal(inspection.reviews.length, 1);
  assert.deepEqual(inspection.shopCandidates, []);
});

test('连续两屏无新增评论后停止，重复文本不累加', () => {
  let state = adapter.createCaptureState();
  const screens = fixture.cases.duplicates.screens;

  for (let index = 0; index < screens.length; index += 1) {
    state = adapter.mergeScreenCapture(state, inspectCase('duplicates', index));
  }

  assert.equal(state.reviews.length, 1);
  assert.equal(state.consecutiveNoNewScreens, 2);
  assert.equal(state.screenCount, 3);
  assert.equal(state.shouldStop, true);
});

test('无效页面状态立即停止且不污染已有评论', () => {
  const valid = adapter.mergeScreenCapture(adapter.createCaptureState(), inspectCase('normal'));
  const invalid = adapter.mergeScreenCapture(valid, inspectCase('wrongPage'));

  assert.equal(invalid.shouldStop, true);
  assert.equal(invalid.invalidReason, 'missing-review-markers');
  assert.deepEqual(invalid.reviews, valid.reviews);
});
