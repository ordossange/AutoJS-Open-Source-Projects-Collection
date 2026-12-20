'use strict'
const test = require('node:test')
const assert = require('node:assert/strict')
const policy = require('../autox/src/core/screen-size-policy.js')

test('1080x2400 portrait passes, with or without screenshot size', () => {
  assert.deepEqual(policy.check({ width: 1080, height: 2400, rotation: 0 }), { ok: true })
  assert.deepEqual(policy.check({ width: 1080, height: 2400, shotWidth: 1080, shotHeight: 2400 }), { ok: true })
  assert.equal(policy.message({ ok: true }), '')
})

test('other size refuses with wm size hint', () => {
  const r = policy.check({ width: 1080, height: 2340, rotation: 0 })
  assert.equal(r.ok, false)
  assert.equal(r.reason, 'wrong-size')
  assert.equal(r.got, '1080x2340')
  assert.equal(r.expected, '1080x2400')
  assert.match(policy.message(r), /adb shell wm size 1080x2400/)
})

test('landscape refuses', () => {
  assert.equal(policy.check({ width: 2400, height: 1080 }).reason, 'landscape')
  assert.equal(policy.check({ width: 1080, height: 2400, rotation: 1 }).reason, 'landscape')
})

test('screenshot size must match', () => {
  const r = policy.check({ width: 1080, height: 2400, shotWidth: 1440, shotHeight: 3200 })
  assert.equal(r.reason, 'wrong-shot')
  assert.equal(r.got, '1440x3200')
  assert.equal(policy.check({ width: 1080, height: 2400, shotWidth: 0, shotHeight: 0 }).reason, 'wrong-shot')
})

test('unknown size refuses', () => {
  assert.equal(policy.check({}).reason, 'unknown-size')
  assert.equal(policy.check(null).reason, 'unknown-size')
})

test('screen_scaling off: a 20:9 non-1080 size still refuses as before', () => {
  const r = policy.check({ width: 720, height: 1600, scaling: false })
  assert.equal(r.reason, 'wrong-size')
  assert.equal(r.hint, policy.check({ width: 720, height: 1600 }).hint)
  assert.doesNotMatch(r.hint, /20:9/)
})

test('screen_scaling on: scaled 20:9 sizes pass, screenshot must match the screen', () => {
  assert.deepEqual(policy.check({ width: 1080, height: 2400, scaling: true }), { ok: true })
  assert.deepEqual(policy.check({ width: 720, height: 1600, scaling: true }), { ok: true, scaled: true })
  assert.deepEqual(policy.check({ width: 1440, height: 3200, shotWidth: 1440, shotHeight: 3200, scaling: true }),
    { ok: true, scaled: true })
  const shot = policy.check({ width: 720, height: 1600, shotWidth: 1080, shotHeight: 2400, scaling: true })
  assert.equal(shot.reason, 'wrong-shot')
  assert.match(shot.hint, /cần 720x1600/)
})

test('screen_scaling on: uncalibrated aspect and landscape still refuse', () => {
  const r = policy.check({ width: 1080, height: 2340, scaling: true })
  assert.equal(r.reason, 'wrong-size')
  assert.match(r.hint, /hoặc màn 20:9/)
  assert.equal(policy.check({ width: 1600, height: 720, scaling: true }).reason, 'landscape')
  assert.equal(policy.check({ width: 360, height: 800, scaling: true }).reason, 'wrong-size')
})
