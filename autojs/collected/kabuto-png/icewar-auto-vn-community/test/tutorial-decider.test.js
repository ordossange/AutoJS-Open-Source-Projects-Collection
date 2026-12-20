'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { createDecider, frameOptions, runRules, MAX_STREAK } = require('../autox/src/core/tutorial-decider.js')

function cand (reason, x, y, extra) {
  const c = { target: [x, y], follow: [], reason: reason, limit: 8, repeats: false }
  Object.keys(extra || {}).forEach(k => { c[k] = extra[k] })
  return c
}

test('stuck guard blocks a target tapped past its limit, then picks the next one', () => {
  const decider = createDecider()
  const button = cand('upgrade.png', 500, 2000, { limit: 3, repeats: true })
  const other = cand('close.png', 1000, 400)
  for (let i = 0; i < 3; i++) assert.equal(decider.decide([button, other]).verdict, 'tap')
  assert.equal(decider.decide([button, other]).verdict, 'stuck')
  const next = decider.decide([button, other])
  assert.equal(next.verdict, 'tap')
  assert.equal(next.choice.reason, 'close.png')
  assert.ok(MAX_STREAK >= 3)
})

test('ping-pong between two targets that may not repeat stops the run', () => {
  const decider = createDecider()
  const a = cand('open-card.png', 100, 100)
  const b = cand('back.png', 100, 2300)
  const verdicts = []
  for (let i = 0; i < 12; i++) verdicts.push(decider.decide([i % 2 ? b : a]).verdict)
  assert.deepEqual(verdicts.slice(0, 11), new Array(11).fill('tap'))
  assert.equal(verdicts[11], 'loop')
})

test('`after` entries only follow their kind and then come first; `max_total` caps a kind', () => {
  const cfg = {
    advance: [
      { template: 'go.png', region: [0, 0, 1, 1] },
      { template: 'quest.png', region: [0, 0, 1, 1], after: 'go.png' },
      { template: 'hero-row.png', region: [0, 0, 1, 1], max_total: 1 }
    ]
  }
  const rules = runRules(cfg)
  const decider = createDecider()
  const quest = cand('quest.png', 540, 600)
  const go = cand('go.png', 900, 1800)
  assert.equal(decider.decide([go, quest], rules).choice.reason, 'go.png')
  assert.equal(decider.decide([go, quest], rules).choice.reason, 'quest.png')
  const row = cand('hero-row.png', 936, 1360)
  assert.equal(decider.decide([row], rules).verdict, 'tap')
  assert.equal(decider.decide([row], rules).verdict, 'loop')
})

test('a stop screen allows only its listed tap, else stops', () => {
  const boxes = { 'recruit-tab.png': [600, 900, 800, 1000], 'recruit-free.png': [400, 1500, 700, 1600] }
  const vision = {
    match: entry => boxes[entry.template] || null,
    hsvFraction: () => 0.6,
    findHand: () => ({ score: 0.95, tip: [10, 10] })
  }
  const cfg = {
    max_same_target: 8,
    hand: { threshold: 0.75 },
    advance: [],
    stop: [{
      template: 'recruit-tab.png',
      region: [500, 800, 1080, 1150],
      allow: [{ template: 'recruit-free.png', region: [0, 1450, 1080, 1700], hsv: { lo: [40, 120, 100], hi: [85, 255, 255], min_frac: 0.3 } }]
    }]
  }
  const seen = frameOptions(vision, cfg, 0)
  assert.equal(seen.stop, null)
  assert.deepEqual(seen.found.map(c => [c.reason, c.target]), [['recruit-free.png', [550, 1550]]])
  vision.hsvFraction = () => 0.0 // paid (gold) button: colour gate fails
  assert.deepEqual(frameOptions(vision, cfg, 0), { stop: 'stop: recruit-tab.png', found: [] })
})
