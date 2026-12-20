'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const cardLogic = require('../autox/src/core/dien-ky-cards.js')
const dienKy = require('../autox/src/core/dien-ky.js')

function ocrCard (rank, x) {
  return { text: String(rank), bounds: [x, 1760, x + 28, 1810], confidence: 0.99 }
}

function parsed (ranks) {
  return cardLogic.parseCards(ranks.map(function (rank, index) {
    return ocrCard(rank, 30 + index * 55)
  }))
}

function lobbyVision (options) {
  const opts = options || {}
  const templates = {}
  if (opts.solo !== false) templates['dien-ky-solo-mode.png'] = [325, 340, 755, 470]
  if (opts.beginner !== false) templates['dien-ky-beginner-arena.png'] = [30, 2080, 790, 2200]
  return {
    find: function (condition) { return templates[condition.template] || null }
  }
}

test('parses only card ranks inside the hand and removes OCR duplicates', () => {
  const results = [
    ocrCard(3, 40),
    ocrCard(3, 45),
    ocrCard(10, 100),
    { text: '18+', bounds: [10, 90, 80, 150] },
    { text: '5', bounds: [1100, 1760, 1130, 1810] }
  ]
  assert.deepEqual(cardLogic.parseCards(results).map(function (card) { return card.rank }), [3, 10])
})

test('repairs a clipped ten detected as one after higher sorted ranks', () => {
  assert.deepEqual(parsed([7, 9, 1, 10]).map(function (card) { return card.rank }), [7, 9, 10, 10])
})

test('prefers the strongest valid combination rather than the most cards', () => {
  const plan = cardLogic.chooseBestCombination(parsed([5, 5, 5, 5, 6, 7, 8, 9]))
  assert.equal(plan.kind, 'four-kind')
  assert.equal(plan.bonus, 500)
  assert.deepEqual(plan.cards.map(function (card) { return card.rank }), [5, 5, 5, 5])
})

test('maximizes estimated acceleration instead of raw multiplier alone', () => {
  const plan = cardLogic.chooseBestCombination(parsed([5, 5, 5, 5, 6, 6, 7, 7]))
  assert.equal(plan.kind, 'consecutive-pairs-3')
  assert.equal(plan.effectiveAcceleration, 2520)
})

test('plays the higher ranks first when combinations have equal acceleration', () => {
  const plan = cardLogic.chooseBestCombination(parsed([1, 1, 4, 4, 9, 9]))
  assert.equal(plan.kind, 'pair')
  assert.deepEqual(plan.cards.map(function (card) { return card.rank }), [9, 9])
})

test('taps overlapping selected cards from right to left', () => {
  const plan = cardLogic.chooseBestCombination(parsed([3, 4, 5, 6, 7]))
  const xs = cardLogic.tapPointsForCombination(plan).map(function (point) { return point[0] })
  assert.deepEqual(xs, xs.slice().sort(function (a, b) { return b - a }))
})

test('re-OCR selects the rightmost unraised duplicate after the hand reflows', () => {
  const results = [
    { text: '5', bounds: [180, 1685, 208, 1735], confidence: 0.99 },
    ocrCard(5, 350),
    ocrCard(5, 420)
  ]
  assert.deepEqual(cardLogic.nextUnselectedTapPoint(results, 5), [434, 1785])
})

test('rejected selection cleanup taps only raised cards from right to left', () => {
  const results = [
    { text: '3', bounds: [180, 1685, 208, 1735], confidence: 0.99 },
    { text: '5', bounds: [260, 1690, 288, 1740], confidence: 0.99 },
    ocrCard(5, 350)
  ]
  assert.deepEqual(cardLogic.selectedTapPoints(results), [[274, 1715], [194, 1710]])
})

test('recognizes consecutive pairs and consecutive triples', () => {
  const pairs = cardLogic.chooseBestCombination(parsed([3, 3, 4, 4, 5, 5, 9]))
  assert.equal(pairs.kind, 'consecutive-pairs-3')
  assert.equal(pairs.bonus, 320)

  const triples = cardLogic.chooseBestCombination(parsed([6, 6, 6, 7, 7, 7, 9]))
  assert.equal(triples.kind, 'consecutive-triples')
  assert.equal(triples.bonus, 400)
})

test('recognizes the longest available straight up to eight cards', () => {
  const plan = cardLogic.chooseBestCombination(parsed([1, 2, 3, 4, 5, 6, 7, 8, 10]))
  assert.equal(plan.kind, 'straight-8')
  assert.equal(plan.bonus, 320)
  assert.equal(plan.cards.length, 8)
})

test('lobby safety requires solo mode and an enabled 100-ticket beginner action', () => {
  assert.equal(dienKy.verifyLobby(lobbyVision()), null)
  assert.equal(dienKy.verifyLobby(lobbyVision({ solo: false })), 'solo mode is not selected')
  assert.equal(dienKy.verifyLobby(lobbyVision({ beginner: false })), 'enabled beginner arena with 100-ticket cost not confirmed')
})

test('screen classification prioritizes reward and result states over lobby art', () => {
  const vision = {
    find: function (condition) {
      if (condition.template === 'dien-ky-reward-title.png') return [240, 500, 840, 800]
      if (condition.template === 'dien-ky-lobby-title.png') return [240, 120, 840, 390]
      return null
    }
  }
  assert.equal(dienKy.classify(vision), 'reward')
})

test('closed event window is a clean skip from the city', () => {
  let now = 0
  const logs = []
  const vision = {
    find: function (condition) {
      if (condition.template === 'xuat-thanh-label.png') return [850, 2300, 1000, 2380]
      return null
    },
    release: function () {}
  }
  const device = {
    now: function () { return now },
    stopRequested: function () { return false },
    foreground: function () { return 'com.starlight.sg.oversea.vn' },
    capture: function () { return vision },
    tap: function () { throw new Error('closed event must not tap') },
    sleep: function (ms) { now += ms },
    log: function (entry) { logs.push(entry) }
  }

  const result = dienKy.runDienKy(device, {}, { action: true })

  assert.equal(result.success, true)
  assert.equal(result.taps, 0)
  assert.match(result.message, /not available/)
  assert.equal(logs.at(-1).ok, true)
})
