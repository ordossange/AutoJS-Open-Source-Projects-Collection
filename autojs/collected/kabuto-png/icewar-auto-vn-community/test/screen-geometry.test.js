'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const geometry = require('../autox/src/core/screen-geometry.js')
const scaledVision = require('../autox/runtime/autojs/vision-scaled.js')
const { validateTask } = require('../autox/src/core/task-manifest.js')
const { runTask } = require('../autox/src/core/task-engine.js')
const { createFakePhone } = require('./fake-phone.js')

test('1080x2400 is the identity and scaling is off by default', () => {
  const geo = geometry.create(1080, 2400)
  assert.equal(geo.status, 'reference')
  assert.equal(geo.identity, true)
  assert.equal(geo.scale, 1)
  assert.deepEqual(geo.toDevicePoint(980, 2340), [980, 2340])
  assert.deepEqual(geo.toDevicePoint(33, 1150, 'bottom'), [33, 1150])
  assert.deepEqual(geo.toDeviceRegion([820, 2280, 1080, 2400]), [820, 2280, 1080, 2400])
  // out-of-frame stays as given: vision still rejects it like before
  assert.deepEqual(geo.toDeviceRegion([1000, -5, 1200, 50]), [1000, -5, 1200, 50])
  assert.deepEqual(geo.toRefBox([600, 2100, 700, 2160]), [600, 2100, 700, 2160])
  assert.deepEqual(geo.toRefPoint(12, 34), [12, 34])
  assert.equal(geo.toDeviceRow(500), 500)
  assert.equal(geo.templateScale(0.9), 0.9)
  assert.equal(geometry.SCALING_ENABLED, false)
  assert.equal(geometry.forScreen(720, 1600), null)
  assert.equal(geometry.forScreen(1080, 2400, true).identity, true)
})

test('status: 20:9 scales, other aspects are uncalibrated and refused', () => {
  const cases = {
    '720x1600': 'scaled',
    '1440x3200': 'scaled',
    '1080x2404': 'scaled',
    '1080x2340': 'uncalibrated', // 19.5:9
    '1080x1920': 'uncalibrated', // 16:9
    '360x800': 'uncalibrated', // below MIN_SCALE
    '2400x1080': 'invalid',
    '0x0': 'invalid'
  }
  Object.keys(cases).forEach(size => {
    const wh = size.split('x').map(Number)
    assert.equal(geometry.statusOf(wh[0], wh[1]), cases[size], size)
  })
  assert.throws(() => geometry.forScreen(1080, 2340, true), /uncalibrated/)
  assert.throws(() => geometry.forScreen(2400, 1080, true), /invalid/)
  assert.equal(geometry.forScreen(720, 1600, true).status, 'scaled')
})

test('round trip reference -> device -> reference', () => {
  const down = geometry.create(720, 1600)
  const up = geometry.create(1440, 3200)
  for (let x = 0; x <= 1080; x += 27) {
    for (let y = 0; y <= 2400; y += 37) {
      let back = down.toRefPoint.apply(null, down.toDevicePoint(x, y))
      assert.ok(Math.abs(back[0] - x) <= 1 && Math.abs(back[1] - y) <= 1, `720: ${x},${y} -> ${back}`)
      assert.deepEqual(up.toRefPoint.apply(null, up.toDevicePoint(x, y)), [x, y])
    }
  }
  assert.deepEqual(down.toDevicePoint(980, 2340), [653, 1560])
  assert.deepEqual(down.toRefBox(down.toDeviceRegion([600, 2100, 702, 2160])), [600, 2100, 702, 2160])
})

test('anchors place the leftover height; explicit anchor wins', () => {
  // 19.5:9 is uncalibrated (never used live) but shows the placement rules
  const geo = geometry.create(1080, 2340)
  assert.deepEqual(geo.toDevicePoint(540, 100), [540, 100]) // top zone
  assert.deepEqual(geo.toDevicePoint(540, 1200), [540, 1170]) // centre zone
  assert.deepEqual(geo.toDevicePoint(540, 2340), [540, 2280]) // bottom zone
  assert.deepEqual(geo.toDevicePoint(540, 1200, 'top'), [540, 1200])
  assert.deepEqual(geo.toDevicePoint(540, 100, 'bottom'), [540, 40])
  assert.equal(geo.anchorForRegion([820, 2280, 1080, 2400]), 'bottom')
  assert.equal(geo.anchorForRegion([200, 1060, 880, 1220]), 'centre')
  assert.equal(geo.anchorForRegion([200, 120, 880, 270], 'centre'), 'centre')
  assert.deepEqual(geo.toRefPoint(540, 2280), [540, 2340])
  assert.deepEqual(geo.toRefPoint(540, 1170), [540, 1200])
  assert.deepEqual(geo.toRefPoint(540, 100), [540, 100])
  assert.throws(() => geo.toDevicePoint(1, 1, 'middle'), /unknown screen anchor/)
  // on 20:9 every anchor lands on the same pixel
  const same = geometry.create(720, 1600)
  geometry.ANCHORS.forEach(a => assert.deepEqual(same.toDevicePoint(300, 1500, a), [200, 1000]))
})

test('regions round outward and clamp only in-frame edges', () => {
  const geo = geometry.create(720, 1600)
  assert.deepEqual(geo.toDeviceRegion([0, 0, 1080, 2400]), [0, 0, 720, 1600])
  assert.deepEqual(geo.toDeviceRegion([1, 1, 1079, 2399]), [0, 0, 720, 1600])
  assert.deepEqual(geo.toDeviceRegion([200, 1060, 880, 1220]), [133, 706, 587, 814])
  // an edge outside the reference frame stays outside (vision rejects / clips it)
  assert.deepEqual(geo.toDeviceRegion([1000, 10, 1200, 50]), [666, 6, 800, 34])
  // bottom-anchored region on a shorter screen: top overhang clamps to 0
  const short = geometry.create(1080, 2340)
  assert.deepEqual(short.toDeviceRegion([0, 0, 1080, 2400], 'bottom'), [0, 0, 1080, 2340])
})

test('template scale and interpolation follow the screen factor', () => {
  const down = geometry.create(720, 1600)
  assert.equal(down.templateScale(1), 0.6667)
  assert.equal(down.templateScale(1.2), 0.8)
  assert.equal(down.interpolation, 'area')
  const up = geometry.create(1440, 3200)
  assert.equal(up.templateScale(1), 1.3333)
  assert.equal(up.interpolation, 'linear')
})

// Device-pixel frame double that records what the wrapper asks for
function deviceFrame (calls) {
  return {
    width: 720,
    height: 1600,
    find: (cond, scale, interpolation) => {
      calls.push(['find', cond, scale, interpolation])
      return [cond.region[0] + 4, cond.region[1] + 2, cond.region[0] + 104, cond.region[1] + 42]
    },
    match: (entry, threshold) => {
      calls.push(['match', entry, threshold])
      return null
    },
    meanRgb: ltrb => { calls.push(['meanRgb', ltrb]); return [1, 2, 3] },
    // row i reports i so the resampling is visible
    greenRowFractions: ltrb => Array.from({ length: ltrb[3] - ltrb[1] }, (_, i) => i),
    hsvFraction: (ltrb, lo, hi) => { calls.push(['hsv', ltrb]); return 0.5 },
    findHand: (cfg, scale) => { calls.push(['hand', scale]); return { score: 0.9, tip: [200, 1000] } },
    ocr: ltrb => { calls.push(['ocr', ltrb]); return [{ text: 'Đổng Trác', bounds: [460, 1533, 480, 1580], confidence: 0.9 }] },
    release: () => calls.push(['release'])
  }
}

test('scaled vision maps regions in and boxes, rows and tips back', () => {
  const calls = []
  const vision = scaledVision.wrap(deviceFrame(calls), geometry.create(720, 1600))
  assert.equal(vision.width, 1080)
  assert.equal(vision.height, 2400)
  const box = vision.find({ template: 'x.png', region: [820, 2280, 1080, 2400], threshold: 0.9 })
  assert.deepEqual(calls[0], ['find', { template: 'x.png', region: [546, 1520, 720, 1600], threshold: 0.9 }, 0.6667, 'area'])
  assert.deepEqual(box, [825, 2283, 975, 2343])
  vision.match({ template: 'y.png', region: [0, 300, 1080, 900], scales: [0.9, 1.2], pick: 'topmost' }, 0.8)
  assert.deepEqual(calls[1][1].scales, [0.6, 0.8])
  assert.deepEqual(calls[1][1].region, [0, 200, 720, 600])
  assert.equal(calls[1][1].interpolation, 'area')
  assert.deepEqual(vision.meanRgb([690, 2300, 720, 2370]), [1, 2, 3])
  assert.deepEqual(calls[2], ['meanRgb', [460, 1533, 480, 1580]])
  const rows = vision.greenRowFractions([640, 280, 760, 1950], 40)
  assert.equal(rows.length, 1670)
  // reference row y reads device row floor(y' of the row centre) - region top
  assert.equal(rows[0], 1)
  assert.equal(rows[1669], 1113)
  assert.equal(rows[300], 201)
  assert.deepEqual(vision.findHand({}), { score: 0.9, tip: [300, 1500] })
  assert.deepEqual(calls[calls.length - 1], ['hand', 0.6667])
  assert.deepEqual(vision.ocr([690, 2300, 720, 2370]), [{
    text: 'Đổng Trác',
    bounds: [690, 2300, 720, 2370],
    confidence: 0.9
  }])
  assert.deepEqual(calls[calls.length - 1], ['ocr', [460, 1533, 480, 1580]])
  vision.release()
  assert.deepEqual(calls[calls.length - 1], ['release'])
})

test('manifests accept an optional anchor on steps and conditions', () => {
  const task = steps => ({ id: 'x', name: 'x', risk: 'free', steps: steps })
  const ok = task([{
    id: 'a',
    anchor: 'bottom',
    target_coords: [500, 2300],
    guard: [{ dominant: 'g', region: [0, 0, 10, 10], anchor: 'top' }]
  }])
  assert.deepEqual(validateTask(ok, () => true), [])
  const bad = validateTask(task([{ id: 'a', anchor: 'middle', target_coords: [5, 5] }]), () => true)
  assert.deepEqual(bad, ["steps[0] a: anchor must be 'top', 'centre' or 'bottom'"])
})

test('runTask hands the step anchor to device taps and colour samples', () => {
  const seen = []
  const phone = createFakePhone()
  phone.tap = (x, y, anchor) => seen.push(['tap', x, y, anchor])
  phone.swipe = (x1, y1, x2, y2, ms, anchor) => seen.push(['swipe', anchor])
  const capture = phone.capture
  phone.capture = () => {
    const vision = capture()
    vision.meanRgb = (region, anchor) => { seen.push(['rgb', anchor]); return [0, 200, 0] }
    return vision
  }
  const task = {
    id: 't',
    steps: [
      { id: 'a', target_coords: [5, 6], anchor: 'centre', guard: [{ dominant: 'g', region: [0, 0, 10, 10], anchor: 'top' }] },
      { id: 'b', target_coords: [7, 8], swipe_to: [7, 1800], anchor: 'bottom' },
      { id: 'c', target_coords: [9, 9] }
    ]
  }
  assert.equal(runTask(phone, task, { action: true }).success, true)
  assert.deepEqual(seen, [['rgb', 'top'], ['tap', 5, 6, 'centre'], ['swipe', 'bottom'], ['tap', 9, 9, undefined]])
})
