'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')
const { decideStep, runTask } = require('../autox/src/core/task-engine.js')
const { fakeVision, createFakePhone } = require('./fake-phone.js')

const FULL = [0, 0, 1080, 2400]
const city = { template: 'city.png', region: FULL }
const popup = { template: 'popup.png', region: FULL }
const button = { template: 'button.png', region: FULL }

test('decideStep: require beats guard, guard beats target, target beats coords', () => {
  const step = { id: 's', require: [city], guard: [popup], target_template: button }
  assert.equal(decideStep(fakeVision({ templates: {} }), step).kind, 'abort')
  assert.equal(decideStep(fakeVision({ templates: {} }), step).why, 'require failed: city.png')
  const onCity = { templates: { 'city.png': [0, 0, 10, 10] } }
  assert.deepEqual(decideStep(fakeVision(onCity), step), { kind: 'skip', point: null, why: 'guard failed: popup.png' })
  onCity.templates['popup.png'] = [0, 0, 10, 10]
  assert.deepEqual(decideStep(fakeVision(onCity), step), { kind: 'skip', point: null, why: 'not found: button.png' })
  onCity.templates['button.png'] = [100, 200, 151, 241]
  assert.deepEqual(decideStep(fakeVision(onCity), step), { kind: 'tap', point: [125, 220], why: 'button.png' })
  assert.deepEqual(decideStep(fakeVision(onCity), { id: 'c', target_coords: [5, 6] }), { kind: 'tap', point: [5, 6], why: 'coords' })
  assert.deepEqual(decideStep(fakeVision(onCity), { id: 'p', guard: [city] }), { kind: 'pass', point: null, why: 'checks passed' })
})

test('decideStep: absent templates and dominant colour conditions', () => {
  const region = [0, 0, 10, 10]
  const screen = { templates: { 'red-dot.png': [0, 0, 5, 5] }, rgb: { '0,0,10,10': [40, 120, 70] } }
  const absent = { id: 'a', guard: [{ template: 'red-dot.png', region: FULL, absent: true }] }
  assert.equal(decideStep(fakeVision(screen), absent).why, 'guard failed: absent red-dot.png')
  assert.equal(decideStep(fakeVision(screen), { id: 'g', guard: [{ dominant: 'g', region: region }] }).kind, 'pass')
  assert.equal(decideStep(fakeVision(screen), { id: 'g2', guard: [{ dominant: 'g', region: region, margin: 60 }] }).why, 'guard failed: g-dominant')
})

test('decideStep: colorful passes coloured regions and fails grey ones', () => {
  const screen = { templates: {}, rgb: { '0,0,10,10': [110, 125, 160], '10,0,20,10': [91, 91, 91] } }
  const step = (region) => ({ id: 't', target_coords: [5, 5], guard: [{ colorful: true, region: region }] })
  assert.equal(decideStep(fakeVision(screen), step([0, 0, 10, 10])).kind, 'tap')
  assert.equal(decideStep(fakeVision(screen), step([10, 0, 20, 10])).why, 'guard failed: colorful')
})

test('a skipped step skips the rest of its group', () => {
  const phone = createFakePhone({ screen: { templates: {} } })
  const result = runTask(phone, {
    id: 't',
    steps: [
      { id: 'open', group: 'g', guard: [popup], target_coords: [1, 1] },
      { id: 'claim', group: 'g', target_coords: [2, 2] },
      { id: 'other', target_coords: [3, 3] }
    ]
  }, { action: true })
  assert.deepEqual(phone.taps, [[3, 3]])
  assert.equal(result.success, true)
  assert.equal(result.message, '3 steps, 2 skipped, 1 taps')
})

test('a skipped required goal fails unless its gate closed the task safely', () => {
  const goal = gate => ({
    id: 't',
    steps: [{
      id: 'march',
      goal: true,
      gate: gate,
      guard: [popup],
      target_coords: [539, 2335]
    }]
  })
  const missed = runTask(createFakePhone({ screen: { templates: {} } }), goal(undefined), { action: true })
  assert.equal(missed.success, false)
  assert.equal(missed.message, 'stop: goal not reached: march')

  const gated = runTask(createFakePhone({ screen: { templates: {} } }), goal('free-march'), { action: true })
  assert.equal(gated.success, true)
  assert.deepEqual(gated.closedGates, ['free-march'])

  const reached = runTask(createFakePhone({ screen: { templates: { 'popup.png': [0, 0, 10, 10] } } }),
    goal(undefined), { action: true })
  assert.equal(reached.success, true)
})

test('failed expect presses Back once and stops the task', () => {
  const phone = createFakePhone({ screen: { templates: {} } })
  const result = runTask(phone, {
    id: 't',
    steps: [
      { id: 'open', target_coords: [10, 10], expect: [popup] },
      { id: 'next', target_coords: [20, 20] }
    ]
  }, { action: true })
  assert.deepEqual(phone.taps, [[10, 10]])
  assert.equal(phone.backs, 1)
  assert.equal(result.success, false)
  assert.equal(result.message, 'stop: expect failed: popup.png after open (pressed Back once)')
})

test('game leaving the foreground after the decision stops before the tap', () => {
  let checks = 0
  const phone = createFakePhone({ foreground: () => (++checks === 1 ? 'com.starlight.sg.oversea.vn' : 'com.android.chrome') })
  const result = runTask(phone, { id: 't', steps: [{ id: 'open', target_coords: [10, 10] }] }, { action: true })
  assert.deepEqual(phone.taps, [])
  assert.equal(result.message, 'stop: game left foreground before tap at open')
})

test('game not in front stops before any capture', () => {
  const phone = createFakePhone({ foreground: () => '' })
  const result = runTask(phone, { id: 't', steps: [{ id: 'open', target_coords: [10, 10] }] }, { action: true })
  assert.equal(phone.captures, 0)
  assert.equal(result.message, 'stop: game not foreground at open')
})

test('max_taps caps the taps of one task', () => {
  const phone = createFakePhone()
  const result = runTask(phone, {
    id: 't',
    max_taps: 1,
    steps: [{ id: 'a', target_coords: [1, 1] }, { id: 'b', target_coords: [2, 2] }]
  }, { action: true })
  assert.deepEqual(phone.taps, [[1, 1]])
  assert.equal(result.message, 'stop: max_taps 1')
})

test('wait_ms re-polls a skipped step until its target shows', () => {
  const phone = createFakePhone({
    screen: { templates: {} },
    onSleep: (ms, p) => { if (p.clock >= 1004000) p.screen = { templates: { 'button.png': [0, 0, 10, 10] } } }
  })
  const result = runTask(phone, { id: 't', steps: [{ id: 'w', target_template: button, wait_ms: 10000, settle_ms: 0 }] }, { action: true })
  assert.deepEqual(phone.taps, [[5, 5]])
  assert.equal(result.success, true)
})

test('repeat taps while the target stays and a later miss is no skip', () => {
  let left = 3
  const phone = createFakePhone({
    screen: { templates: { 'button.png': [0, 0, 10, 10] } },
    onTap: (x, y, p) => { if (--left === 0) p.screen = { templates: {} } }
  })
  const result = runTask(phone, { id: 't', steps: [{ id: 'r', target_template: button, repeat: 5 }] }, { action: true })
  assert.equal(phone.taps.length, 3)
  assert.equal(result.message, '1 steps, 0 skipped, 3 taps')
})

test('dry-run reports the first tap and sends none', () => {
  const phone = createFakePhone()
  const result = runTask(phone, { id: 't', steps: [{ id: 'a', target_coords: [7, 8] }] }, { action: false })
  assert.deepEqual(phone.taps, [])
  assert.equal(result.message, 'dry-run: would tap (7, 8) at a')
})

test('swipe_to drags from the decided point instead of tapping and counts as a tap', () => {
  const phone = createFakePhone({ screen: { templates: { 'button.png': [100, 200, 151, 241] } } })
  const result = runTask(phone, {
    id: 't',
    max_taps: 1,
    steps: [
      { id: 'drag', target_template: button, swipe_to: [125, 900] },
      { id: 'next', target_coords: [1, 1] }
    ]
  }, { action: true })
  assert.deepEqual(phone.swipes, [[125, 220, 125, 900, 500]])
  assert.deepEqual(phone.taps, [])
  assert.equal(result.message, 'stop: max_taps 1')
  assert.equal(phone.events.some(e => e.action === 'swipe' && e.x2 === 125 && e.y2 === 900), true)
})

test('native auto-join proves the active state and enables its reminder', () => {
  const manifest = JSON.parse(fs.readFileSync(path.join(__dirname, '../autox/config/tasks/rally-auto-join.json'), 'utf8'))
  const cityScreen = () => ({ templates: { 'xuat-thanh-label.png': [900, 2310, 1000, 2360] } })
  let backs = 0
  const phone = createFakePhone({
    screen: cityScreen(),
    onTap: (x, y, p) => {
      if (x === 287 && y === 850) {
        p.screen = { templates: { 'alliance-war-title.png': [300, 20, 700, 90] } }
      } else if (x === 898 && y === 2000) {
        p.screen = { templates: {
          'rally-auto-join-title.png': [200, 450, 800, 540],
          'rally-auto-join-open-button.png': [500, 1750, 900, 1900]
        } }
      } else if (x === 700 && y === 1825) {
        p.screen = { templates: {
          'rally-auto-join-title.png': [200, 450, 800, 540],
          'rally-auto-join-stop-button.png': [145, 1750, 447, 1882]
        } }
      } else if (x === 1000 && y === 495) {
        p.screen = {
          templates: {
            'alliance-war-title.png': [300, 20, 700, 90],
            'rally-auto-join-reminder-unchecked.png': [36, 1970, 116, 2050]
          },
          rgb: { '50,1990,95,2030': [45, 30, 25] }
        }
      } else if (x === 76 && y === 2010) {
        p.screen = {
          templates: { 'alliance-war-title.png': [300, 20, 700, 90] },
          rgb: { '50,1990,95,2030': [30, 95, 35] }
        }
      } else if (x === 147 && y === 2300 && ++backs === 1) {
        p.screen = { templates: {} }
      } else if (x === 147 && y === 2300) {
        p.screen = cityScreen()
      }
    }
  })

  const result = runTask(phone, manifest, { action: true })
  assert.equal(result.success, true)
  assert.equal(result.taps, 8)
  assert.equal(phone.taps.some(([x, y]) => x === 76 && y === 2010), true)
})
