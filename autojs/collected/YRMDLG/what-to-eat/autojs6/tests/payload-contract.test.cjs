'use strict';

const assert = require('node:assert/strict');
const crypto = require('node:crypto');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');

const core = require('../core');

const fixture = JSON.parse(
  fs.readFileSync(path.join(__dirname, '..', '..', 'contracts', 'capture-v1.fixture.json'), 'utf8'),
);

test('AutoJs 核心从共享 source 生成固定内容指纹和 Envelope', () => {
  const fingerprintSource = core.createFingerprintSource(fixture.source);
  const contentFingerprint = crypto
    .createHash('sha256')
    .update(fingerprintSource, 'utf8')
    .digest('hex');
  const envelope = core.buildCaptureEnvelope({ ...fixture.source, contentFingerprint });

  assert.equal(fingerprintSource, fixture.fingerprintSource);
  assert.equal(contentFingerprint, fixture.envelope.contentFingerprint);
  assert.deepEqual(envelope, fixture.envelope);
  assert.equal(Object.hasOwn(envelope, 'reviews'), false);
});

test('AutoJs 核心生成固定 wte1 Base64URL 与生产导入链接', () => {
  assert.equal(core.encodeCaptureCode(fixture.envelope), fixture.captureCode);
  assert.equal(core.buildCaptureImportUrl(fixture.envelope), fixture.importUrl);
  assert.match(fixture.captureCode, /^wte1\.[A-Za-z0-9_-]+$/);
  assert.ok(fixture.importUrl.length <= 6000);
});

test('共享采集码解出的 UTF-8 JSON 与 Envelope 完全一致', () => {
  const encoded = fixture.captureCode.slice('wte1.'.length);
  const decoded = JSON.parse(Buffer.from(encoded, 'base64url').toString('utf8'));

  assert.deepEqual(decoded, fixture.envelope);
});
