'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const rally = require('../autox/src/core/rally-watcher.js')
const { fakeVision, createFakePhone } = require('./fake-phone.js')

const ALLIANCE = [650, 2290]
const WAR_TILE = [287, 850]
const ATTACK_TAB = [180, 2124]
const JOIN = [700, 630]

// Rows 300..400 of the join column (y 580..680) are green
function greenRows () {
  const rows = new Array(1670).fill(0)
  for (let i = 300; i <= 400; i++) rows[i] = 0.5
  return rows
}

const CITY = { templates: { 'xuat-thanh-label.png': [850, 2300, 1000, 2380] } }
const LIST = {
  templates: { 'alliance-war-title.png': [300, 20, 700, 90], 'rally-join-button.png': [650, 600, 750, 660] },
  greenRows: greenRows()
}
const LIST_EMPTY = { templates: { 'alliance-war-title.png': [300, 20, 700, 90] } }

function formation (rgb, manhHoach) {
  const templates = { 'march-button-free.png': [400, 2250, 700, 2380] }
  if (manhHoach) templates['rally-manh-hoach-title.png'] = [240, 175, 840, 265]
  return { templates: templates, rgb: { '690,2300,720,2370': rgb } }
}

function navigate (afterJoin) {
  return (x, y, phone) => {
    const at = [x, y].join(',')
    if (at === ATTACK_TAB.join(',')) phone.screen = LIST
    else if (at === JOIN.join(',')) phone.screen = afterJoin
    else if (at === rally.MARCH_TAP.join(',')) phone.screen = LIST_EMPTY
    else if (at === rally.BACK_ARROW_TAP.join(',') && phone.screen === afterJoin) phone.screen = LIST
  }
}

test('green join column: short green runs are text, long runs need the template', () => {
  const rows = new Array(1670).fill(0)
  for (let i = 10; i < 30; i++) rows[i] = 0.9 // 20 rows: text, ignored
  for (let i = 300; i <= 400; i++) rows[i] = 0.3
  const screen = { templates: { 'rally-join-button.png': [650, 600, 750, 660] }, greenRows: rows }
  assert.deepEqual(rally.greenJoinButton(fakeVision(screen)), JOIN)
  screen.templates = {} // gray button of a full rally: colour alone is not enough
  assert.equal(rally.greenJoinButton(fakeVision(screen)), null)
  screen.templates = { 'rally-join-button.png': [650, 600, 750, 660] }
  screen.greenRows = rows.map(f => (f === 0.3 ? 0.2 : f)) // below 0.25 of the row
  assert.equal(rally.greenJoinButton(fakeVision(screen)), null)
})

test('opens the alliance-war tile rather than the alliance-gifts tile', () => {
  const phone = createFakePhone({ screen: CITY, onTap: navigate(LIST_EMPTY) })
  const result = rally.createRallyWatcher(phone).run(phone.now())
  assert.equal(result.outcome, 'stop: time slot')
  assert.deepEqual(phone.taps.slice(0, 3), [ALLIANCE, WAR_TILE, ATTACK_TAB])
})

test('march button counts as ready only while blue', () => {
  assert.equal(rally.marchReady(fakeVision(formation([40, 90, 200]))), true)
  assert.equal(rally.marchReady(fakeVision(formation([110, 110, 120]))), false)
})

test('joins an open rally, then leaves the list at the slot end', () => {
  const phone = createFakePhone({ screen: CITY, onTap: navigate(formation([40, 90, 200])) })
  const result = rally.createRallyWatcher(phone).run(phone.now() + 30000)
  assert.deepEqual(result, { outcome: 'stop: time slot', count: 1, recalled: 0 })
  assert.deepEqual(phone.taps.slice(-5), [JOIN, rally.EVEN_DISTRIBUTION_TAP, rally.MARCH_TAP, rally.BACK_ARROW_TAP, rally.BACK_ARROW_TAP])
})

test('a gray formation goes back to the list and cools down before the next try', () => {
  const phone = createFakePhone({ screen: CITY, onTap: navigate(formation([110, 110, 120])) })
  const result = rally.createRallyWatcher(phone).run(phone.now() + rally.FAILED_JOIN_COOLDOWN_MS - 5000)
  assert.equal(result.count, 0)
  const joins = phone.taps.filter(p => p.join(',') === JOIN.join(','))
  assert.equal(joins.length, 1)
  assert.equal(phone.taps.some(p => p.join(',') === rally.MARCH_TAP.join(',')), false)
})

// No free troop for a rally: the watch leaves the list, recalls the first
// gathering march row (not a rally march above it) after the confirm dialog,
// comes back and recalls at most once per cooldown
function recallScenario (marchScreen) {
  const XUAT = [980, 2330]
  const RECALL_ROW2 = [349, 775 + 18]
  const CONFIRM = [791, 1476]
  const gray = formation([110, 110, 120])
  const dialog = { templates: { 'recall-confirm-text.png': [222, 1112, 860, 1160] } }
  const goTo = navigate(gray)
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => {
      const at = [x, y].join(',')
      if (at === rally.BACK_ARROW_TAP.join(',') && p.screen === LIST) p.screen = CITY
      else if (at === XUAT.join(',')) p.screen = p.screen === CITY ? marchScreen : CITY
      else if (at === RECALL_ROW2.join(',') && p.screen === marchScreen) p.screen = dialog
      else if (at === CONFIRM.join(',') && p.screen === dialog) p.screen = marchScreen
      else goTo(x, y, p)
    }
  })
  const result = rally.createRallyWatcher(phone).run(phone.now() + 2 * rally.FAILED_JOIN_COOLDOWN_MS + 30000)
  const taps = phone.taps.map(t => t.join(','))
  return {
    recalls: taps.filter(t => t === RECALL_ROW2.join(',')).length,
    confirms: taps.filter(t => t === CONFIRM.join(',')).length,
    recalled: result.recalled
  }
}

test('a gray rally formation recalls one gathering march per cooldown, even with a march slot free', () => {
  const fourOut = { templates: { 'march-row-gathering.png': [108, 760, 300, 790] } }
  assert.deepEqual(recallScenario(fourOut), { recalls: 1, confirms: 1, recalled: 1 })
})

test('no recall without a gathering march', () => {
  const noGather = { templates: { 'hanh-quan-5-of-5.png': [320, 600, 350, 640] } }
  assert.deepEqual(recallScenario(noGather), { recalls: 0, confirms: 0, recalled: 0 })
})

test('Mạnh Hoạch uses only the first configured one-soldier formation', () => {
  const blue = formation([40, 90, 200], true)
  const phone = createFakePhone({ screen: CITY, onTap: navigate(blue) })
  rally.createRallyWatcher(phone, { formationSlots: [1, 2] }).run(phone.now() + 30000)
  const taps = phone.taps.map(t => t.join(','))
  assert.equal(taps.includes(rally.FORMATION_SLOT_TAPS[0].join(',')), true)
  assert.equal(taps.includes(rally.FORMATION_SLOT_TAPS[1].join(',')), false)
  assert.equal(taps.includes(rally.EVEN_DISTRIBUTION_TAP.join(',')), false)
  assert.equal(taps.includes(rally.MARCH_TAP.join(',')), true)
})

test('Mạnh Hoạch OCR fallback uses the one-soldier formation when the exact title template misses', () => {
  const blue = formation([40, 90, 200])
  blue.ocr = [{ text: 'Mục tiêu: Mạnh Hoạch' }]
  const phone = createFakePhone({ screen: CITY, onTap: navigate(blue) })
  rally.createRallyWatcher(phone, { formationSlots: [1] }).run(phone.now() + 30000)
  const taps = phone.taps.map(t => t.join(','))
  assert.equal(taps.includes(rally.FORMATION_SLOT_TAPS[0].join(',')), true)
  assert.equal(taps.includes(rally.EVEN_DISTRIBUTION_TAP.join(',')), false)
  assert.equal(taps.includes(rally.MARCH_TAP.join(',')), true)
})

test('other ally rallies use even troop distribution instead of a saved formation', () => {
  const blue = formation([40, 90, 200])
  const phone = createFakePhone({ screen: CITY, onTap: navigate(blue) })
  rally.createRallyWatcher(phone, { formationSlots: [1, 2] }).run(phone.now() + 30000)
  const taps = phone.taps.map(t => t.join(','))
  assert.equal(taps.includes(rally.EVEN_DISTRIBUTION_TAP.join(',')), true)
  assert.equal(taps.includes(rally.FORMATION_SLOT_TAPS[0].join(',')), false)
  assert.equal(taps.includes(rally.MARCH_TAP.join(',')), true)
})

test('the game leaving the foreground between decision and tap stops the watch', () => {
  let polls = 0
  const phone = createFakePhone({
    screen: CITY,
    onTap: navigate(formation([40, 90, 200])),
    foreground: p => (p.screen === LIST && ++polls > 1 ? 'com.android.launcher' : 'com.starlight.sg.oversea.vn')
  })
  const result = rally.createRallyWatcher(phone).run(phone.now() + 30000)
  assert.equal(result.outcome, 'stop: game not foreground')
  assert.equal(phone.taps.some(p => p.join(',') === JOIN.join(',')), false)
})
