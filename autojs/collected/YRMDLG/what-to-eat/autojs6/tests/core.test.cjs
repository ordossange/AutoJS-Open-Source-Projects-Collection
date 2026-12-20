'use strict';

const assert = require('node:assert/strict');
const test = require('node:test');

const core = require('../core');
const rules = require('../rules');

const CAPTURE_ID = '30000000-0000-4000-8000-000000000001';
const INSTALLATION_ID = '30000000-0000-4000-8000-000000000002';

test('OCR 只读取公开 label 字段并按 bounds 排序', () => {
  const mapped = core.mapOcrResults(
    [
      { label: '第二条评论内容完整', confidence: 1.4, bounds: { left: 10, top: 200, right: 300, bottom: 240 } },
      { text: '旧 text 字段不应读取', bounds: { left: 10, top: 10, right: 300, bottom: 40 } },
      { label: '第一条评论内容完整', confidence: 0.88, bounds: { left: 20, top: 100, right: 320, bottom: 140 } },
    ],
    2,
  );

  assert.deepEqual(mapped.map((item) => item.text), ['第一条评论内容完整', '第二条评论内容完整']);
  assert.equal(mapped[0].confidence, 0.88);
  assert.equal(mapped[1].confidence, 1);
  assert.equal(mapped[0].screenIndex, 2);
});

test('过滤短评、超长文本和 UI 噪声并保留有内容的评论', () => {
  const items = core.mapOcrResults([
    { label: '全部 128', bounds: { left: 0, top: 10, right: 100, bottom: 40 } },
    { label: '好吃', bounds: { left: 0, top: 50, right: 100, bottom: 80 } },
    { label: '招牌炒饭粒粒分明，送到的时候还是热的', bounds: { left: 0, top: 90, right: 300, bottom: 140 } },
    { label: '招牌炒饭粒粒分明，送到的时候还是热的', bounds: { left: 0, top: 150, right: 300, bottom: 200 } },
    { label: '很'.repeat(501), bounds: { left: 0, top: 210, right: 300, bottom: 260 } },
  ]);

  assert.deepEqual(core.extractReviewTexts(items), ['招牌炒饭粒粒分明，送到的时候还是热的']);
});

test('跨屏合并按规范化全文去重并报告新增数量', () => {
  const merged = core.mergeReviewTexts(
    ['招牌炒饭很好吃，配送也很快'],
    [' 招牌炒饭很好吃，配送也很快 ', '牛肉面汤底浓，面条有嚼劲'],
  );

  assert.deepEqual(merged.reviews, ['招牌炒饭很好吃，配送也很快', '牛肉面汤底浓，面条有嚼劲']);
  assert.deepEqual(merged.newReviews, ['牛肉面汤底浓，面条有嚼劲']);
  assert.equal(merged.newCount, 1);
});

test('可疑度规则与 PWA 使用相同权重和等级边界', () => {
  assert.deepEqual(rules.assessReviewBatch(['米饭温度合适，送达也及时']), {
    score: 0,
    level: 'insufficient',
    signals: [],
    samples: [],
    analyzedReviewCount: 1,
  });
  assert.equal(rules.assessSingleReview('五星好评返现').score, 55);
  assert.equal(rules.assessReviewBatch(['这家是全网第一']).level, 'medium');
  assert.equal(rules.assessReviewBatch(['闭眼入，这家是全网第一']).level, 'high');
  assert.equal(rules.assessReviewBatch(['加微信，五星好评返现', '米饭温度合适']).score, 80);
});

test('从推荐菜和评论后缀提取菜品，按评论去重计数', () => {
  const mentions = core.extractDishMentions(
    ['招牌炒饭很好吃，牛肉面也不错', '招牌炒饭第二次点，送到还是热的'],
    ['推荐菜：招牌炒饭、酸菜鱼'],
  );

  assert.deepEqual(mentions, [
    { name: '招牌炒饭', mentionCount: 2, sources: ['recommended', 'review'] },
    { name: '牛肉面', mentionCount: 1, sources: ['review'] },
    { name: '酸菜鱼', mentionCount: 1, sources: ['recommended'] },
  ]);
});

test('Envelope 只保留截断线索，不携带完整评论批次', () => {
  const benignReview = '米饭温度合适，送达也及时，包装没有破损';
  const envelope = core.buildCaptureEnvelope({
    captureId: CAPTURE_ID,
    contentFingerprint: 'a'.repeat(64),
    installationId: INSTALLATION_ID,
    capturedAt: '2026-07-16T06:00:00.000Z',
    shopCandidates: [{ name: '测试小馆', platformShopId: null, ocrConfidence: 0.9 }],
    screenCount: 2,
    reviews: [benignReview, '五星好评返现，扫码还能领红包'],
    recommendedLabels: ['推荐菜：招牌炒饭'],
  });
  const serialized = JSON.stringify(envelope);

  assert.equal(envelope.schemaVersion, 1);
  assert.equal(envelope.reviewCount, 2);
  assert.equal(envelope.risk.level, 'high');
  assert.equal(envelope.samples.length, 1);
  assert.equal(serialized.includes(benignReview), false);
  assert.equal(Object.hasOwn(envelope, 'reviews'), false);
});

test('Envelope 最多保留协议允许的三个店铺候选', () => {
  const envelope = core.buildCaptureEnvelope({
    captureId: CAPTURE_ID,
    contentFingerprint: 'c'.repeat(64),
    installationId: INSTALLATION_ID,
    capturedAt: '2026-07-16T06:00:00.000Z',
    shopCandidates: [
      { name: '低置信店', platformShopId: null, ocrConfidence: 0.1 },
      { name: '第一候选', platformShopId: null, ocrConfidence: 0.9 },
      { name: '第二候选', platformShopId: null, ocrConfidence: 0.8 },
      { name: '第三候选', platformShopId: null, ocrConfidence: 0.7 },
      { name: '第四候选', platformShopId: null, ocrConfidence: 0.6 },
    ],
    screenCount: 1,
    reviews: ['招牌炒饭粒粒分明，送到的时候还是热的'],
    recommendedLabels: [],
  });

  assert.deepEqual(
    envelope.shopCandidates.map((candidate) => candidate.name),
    ['第一候选', '第二候选', '第三候选'],
  );
});

test('内容指纹输入排除时间、随机 ID 和屏数等易变字段', () => {
  const common = {
    reviews: [' 牛肉面汤底浓，面条有嚼劲 '],
    shopCandidates: [{ name: '测试小馆', platformShopId: 'tb-1', ocrConfidence: 0.7 }],
  };

  assert.equal(
    core.createFingerprintSource({ ...common, captureId: 'first', capturedAt: 'first', screenCount: 1 }),
    core.createFingerprintSource({ ...common, captureId: 'second', capturedAt: 'second', screenCount: 6 }),
  );
});

test('生成规范 Base64URL Fragment 并拒绝超过 6000 字符', () => {
  const envelope = core.buildCaptureEnvelope({
    captureId: CAPTURE_ID,
    contentFingerprint: 'b'.repeat(64),
    installationId: INSTALLATION_ID,
    capturedAt: '2026-07-16T06:00:00.000Z',
    shopCandidates: [],
    screenCount: 1,
    reviews: ['味道不错，下次还会再点'],
    recommendedLabels: [],
  });
  const url = core.buildCaptureImportUrl(envelope);
  const code = url.split('#import=')[1];
  const encoded = code.slice('wte1.'.length);
  const decoded = JSON.parse(Buffer.from(encoded.replace(/-/g, '+').replace(/_/g, '/'), 'base64url'));

  assert.match(url, /^https:\/\/what-to-eat-zeta-ten\.vercel\.app\/#import=wte1\.[A-Za-z0-9_-]+$/);
  assert.deepEqual(decoded, envelope);
  assert.throws(
    () => core.buildCaptureImportUrl(envelope, { baseUrl: `https://example.com/${'x'.repeat(6000)}` }),
    /采集数据过大/,
  );
});
