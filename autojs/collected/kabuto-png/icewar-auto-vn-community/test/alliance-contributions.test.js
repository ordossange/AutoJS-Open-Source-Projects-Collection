'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { runTask } = require('../autox/src/core/task-engine.js')
const { createFakePhone } = require('./fake-phone.js')
const helpTask = require('../autox/config/tasks/alliance-help.json')
const giftsTask = require('../autox/config/tasks/alliance-gifts.json')
const donateTask = require('../autox/config/tasks/alliance-donate.json')
const dongTracTask = require('../autox/config/tasks/dong-trac.json')

const CITY = {
  templates: {
    'xuat-thanh-label.png': [850, 2300, 1000, 2380],
    'dong-minh-icon.png': [600, 2200, 700, 2380]
  }
}
const MENU = {
  templates: { 'alliance-menu-title.png': [350, 30, 730, 90] },
  rgb: { '995,900,1035,970': [220, 20, 20] }
}
const HELP = { templates: { 'alliance-help-title.png': [220, 30, 850, 90] } }
const GIFTS = { templates: { 'alliance-gifts-title.png': [250, 100, 830, 180] } }
const TECH = { templates: { 'alliance-tech-title.png': [250, 30, 830, 90] } }

function cityToAlliance (phone, x, y) {
  if (phone.screen === CITY && x === 650 && y === 2290) {
    phone.screen = MENU
    return true
  }
  return false
}

test('alliance help opens the current row-1 tile, closes it, and returns to the city', () => {
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => {
      if (cityToAlliance(p, x, y)) return
      if (p.screen === MENU && x === 787 && y === 980) p.screen = HELP
      else if (p.screen === HELP && x === 147 && y === 2300) p.screen = MENU
      else if (p.screen === MENU && x === 147 && y === 2300) p.screen = CITY
    }
  })

  const result = runTask(phone, helpTask, { action: true })
  assert.equal(result.success, true)
  assert.equal(phone.screen, CITY)
  assert.deepEqual(phone.taps.slice(0, 3), [[650, 2290], [787, 980], [147, 2300]])
})

test('alliance gifts opens row 2, pages safely, and verifies its return to the city', () => {
  let giftBacks = 0
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => {
      if (cityToAlliance(p, x, y)) return
      if (p.screen === MENU && x === 285 && y === 1135) p.screen = GIFTS
      else if (p.screen === GIFTS && x === 100 && y === 2310) {
        p.screen = MENU
        giftBacks++
      } else if (p.screen === MENU && x === 100 && y === 2310) p.screen = CITY
    }
  })

  const result = runTask(phone, giftsTask, { action: true })
  assert.equal(result.success, true)
  assert.equal(phone.screen, CITY)
  assert.equal(giftBacks, 1)
  assert.equal(phone.swipes.length, 2)
  assert.equal(phone.taps.some(([x, y]) => x === 903 && y >= 800), false)
})

test('alliance donation opens row 3 and never touches premium or empty resource buttons', () => {
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => {
      if (cityToAlliance(p, x, y)) return
      if (p.screen === MENU && x === 785 && y === 1295) p.screen = TECH
      else if (p.screen === TECH && x === 147 && y === 2300) p.screen = MENU
      else if (p.screen === MENU && x === 147 && y === 2300) p.screen = CITY
    }
  })

  const result = runTask(phone, donateTask, { action: true })
  assert.equal(result.success, true)
  assert.equal(phone.screen, CITY)
  assert.equal(phone.taps.some(([x, y]) => x === 790 && y === 1795), false)
  assert.equal(phone.taps.some(([x, y]) => x === 285 && y === 1795), false)
})

test('Đổng Trác opens the current Hằng ngày rail button and stops cleanly when its card is absent', () => {
  const daily = { templates: { 'hang-ngay-title.png': [300, 30, 780, 90] } }
  const task = dongTracTask
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => {
      if (p.screen === CITY && x === 75 && y === 1500) p.screen = daily
      else if (p.screen === daily && x === 95 && y === 2300) p.screen = CITY
    }
  })

  const result = runTask(phone, task, { action: true })
  assert.equal(result.success, true)
  assert.deepEqual(phone.taps, [[75, 1500], [95, 2300]])
  assert.equal(result.message.includes('skipped'), true)
})

test('Đổng Trác continues when every march is already home and no recall button exists', () => {
  const relevant = new Set([
    'recall-1', 'confirm-recall-1',
    'recall-2', 'confirm-recall-2',
    'recall-3', 'confirm-recall-3',
    'recall-4', 'confirm-recall-4',
    'recall-5', 'confirm-recall-5',
    'recall-6', 'confirm-recall-6',
    'wait-all-home', 'require-all-home'
  ])
  const task = {
    id: 'dong-trac-all-home',
    risk: 'free',
    max_taps: 1,
    steps: dongTracTask.steps.filter(step => relevant.has(step.id)).concat([
      { id: 'continue-active-event', group: 'active', target_coords: [500, 500] }
    ])
  }
  const phone = createFakePhone({
    screen: {
      templates: { 'hanh-quan-0-of-5.png': [300, 550, 370, 650] }
    }
  })

  const result = runTask(phone, task, { action: true })
  assert.equal(result.success, true)
  assert.deepEqual(phone.taps, [[500, 500]])
})

test('Đổng Trác waits through the transitional world frame for formation', () => {
  const world = { templates: {} }
  const formation = {
    templates: {
      'dong-trac-formation-title.png': [250, 80, 830, 250]
    }
  }
  let waits = 0
  const phone = createFakePhone({
    screen: world,
    onSleep: (ms, p) => {
      if (ms === 2000 && ++waits === 2) p.screen = formation
    }
  })
  const ids = new Set(['strongest-1', 'march-1'])
  const task = {
    id: 'dong-trac-delayed-formation',
    risk: 'approved',
    max_taps: 2,
    steps: dongTracTask.steps.filter(step => ids.has(step.id))
  }

  const result = runTask(phone, task, { action: true })
  assert.equal(result.success, true)
  assert.equal(waits, 2)
  assert.deepEqual(phone.taps, [[950, 2050], [540, 2300]])
})
