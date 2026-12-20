'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { ensureCityScreen, TOP_STRIP_TAP, EXIT_CANCEL_TAP, WAR_BACK_ARROW_TAP, CHAT_BACK_ARROW_TAP, MUA_GIAI_BACK_TAP, ARENA_CLOSE_TAP, ARENA_BACK_TAP, CONNECT_RETRY_TAP, WELCOME_CLAIM_TAP } = require('../autox/src/core/popup-recovery.js')
const { runDaily } = require('../autox/src/core/daily-run.js')
const { createFakePhone } = require('./fake-phone.js')

const CITY = { templates: { 'xuat-thanh-label.png': [850, 2300, 1000, 2380] } }
const SHEET = { templates: {} }
const EXIT_PROMPT = { templates: { 'exit-game-prompt.png': [300, 1100, 800, 1200] } }

test('recovery alternates top-strip tap and Back, and cancels the exit prompt', () => {
  const phone = createFakePhone({
    screen: SHEET,
    onBack: p => { p.screen = EXIT_PROMPT },
    onTap: (x, y, p) => { if (x === EXIT_CANCEL_TAP[0] && y === EXIT_CANCEL_TAP[1]) p.screen = CITY }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.equal(result.message, 'On city screen after 3 recovery steps')
  assert.deepEqual(phone.taps, [TOP_STRIP_TAP, EXIT_CANCEL_TAP])
  assert.equal(phone.backs, 1)
})

test('recovery cancels the exit prompt when only OCR recognizes the updated artwork', () => {
  const ocrExitPrompt = {
    templates: {},
    ocr: [{ text: 'Vuốt lần nữa sẽ thoát trò chơi' }]
  }
  const phone = createFakePhone({
    screen: SHEET,
    onBack: p => { p.screen = ocrExitPrompt },
    onTap: (x, y, p) => { if (x === EXIT_CANCEL_TAP[0] && y === EXIT_CANCEL_TAP[1]) p.screen = CITY }
  })

  const result = ensureCityScreen(phone)

  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [TOP_STRIP_TAP, EXIT_CANCEL_TAP])
})

test('recovery cancels the exit prompt when live button colors are the only reliable signal', () => {
  const colorExitPrompt = {
    templates: {},
    rgb: {
      '40,1390,520,1540': [179, 66, 54],
      '540,1390,1040,1540': [68, 136, 171]
    }
  }
  const phone = createFakePhone({
    screen: SHEET,
    onBack: p => { p.screen = colorExitPrompt },
    onTap: (x, y, p) => { if (x === EXIT_CANCEL_TAP[0] && y === EXIT_CANCEL_TAP[1]) p.screen = CITY }
  })

  const result = ensureCityScreen(phone)

  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [TOP_STRIP_TAP, EXIT_CANCEL_TAP])
})

test('recovery leaves the alliance war screen, which ignores Back, through its arrow', () => {
  const WAR = { templates: { 'alliance-war-title.png': [400, 24, 700, 89] } }
  const ALLIANCE_MENU = { templates: {} }
  const phone = createFakePhone({
    screen: WAR,
    onBack: p => { if (p.screen === ALLIANCE_MENU) p.screen = CITY },
    onTap: (x, y, p) => {
      if (p.screen === WAR && x === WAR_BACK_ARROW_TAP[0] && y === WAR_BACK_ARROW_TAP[1]) p.screen = ALLIANCE_MENU
    }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps[0], WAR_BACK_ARROW_TAP)
})

test('recovery leaves the chat screen through its bottom-left arrow', () => {
  const CHAT = { templates: { 'chat-title.png': [405, 10, 675, 65] } }
  const phone = createFakePhone({
    screen: CHAT,
    onTap: (x, y, p) => {
      if (x === CHAT_BACK_ARROW_TAP[0] && y === CHAT_BACK_ARROW_TAP[1]) p.screen = CITY
    }
  })

  const result = ensureCityScreen(phone)

  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [CHAT_BACK_ARROW_TAP])
  assert.equal(phone.backs, 0)
})

test('recovery leaves the season screen through its visible arrow when Android Back is ignored', () => {
  const SEASON = { templates: { 'mua-giai-title.png': [250, 90, 650, 160] } }
  const phone = createFakePhone({
    screen: SEASON,
    onTap: (x, y, p) => {
      if (x === MUA_GIAI_BACK_TAP[0] && y === MUA_GIAI_BACK_TAP[1]) p.screen = CITY
    }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [MUA_GIAI_BACK_TAP])
  assert.equal(phone.backs, 0)
})

test('recovery closes the Diễn võ trường challenge modal that ignores Android Back', () => {
  const ARENA = { templates: {}, ocr: [{ text: 'Bảng Tỉ thí' }] }
  const phone = createFakePhone({
    screen: ARENA,
    onTap: (x, y, p) => {
      if (x === ARENA_CLOSE_TAP[0] && y === ARENA_CLOSE_TAP[1]) p.screen = CITY
    }
  })

  const result = ensureCityScreen(phone)

  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [ARENA_CLOSE_TAP])
  assert.equal(phone.backs, 0)
})

test('recovery leaves the Diễn võ trường ranking screen through its back arrow', () => {
  const ARENA_RANKING = { templates: { 'arena-ranking-title.png': [330, 90, 750, 250] } }
  const phone = createFakePhone({
    screen: ARENA_RANKING,
    onTap: (x, y, p) => {
      if (x === ARENA_BACK_TAP[0] && y === ARENA_BACK_TAP[1]) p.screen = CITY
    }
  })

  const result = ensureCityScreen(phone)

  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [ARENA_BACK_TAP])
  assert.equal(phone.backs, 0)
})

test('recovery leaves menu screens that ignore Back through their bottom-left arrow, two levels deep', () => {
  const arrow = { 'recruit-back-arrow.png': [70, 2260, 225, 2355] }
  const TECH = { templates: Object.assign({}, arrow) }
  const ALLIANCE_MENU = { templates: Object.assign({}, arrow) }
  const phone = createFakePhone({
    screen: TECH,
    onTap: (x, y, p) => {
      if (x !== 148 || y !== 2308) return
      p.screen = p.screen === TECH ? ALLIANCE_MENU : CITY
    }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [[148, 2308], [148, 2308]])
  assert.equal(phone.backs, 0)
})

test('the Travellet login dialog is never touched: recovery ends the run as logged out', () => {
  const phone = createFakePhone({ screen: { templates: { 'travellet-login-logo.png': [290, 815, 790, 880] } } })
  assert.throws(() => ensureCityScreen(phone), err => err.loggedOut === true)
  assert.deepEqual(phone.taps, [])
  assert.equal(phone.backs, 0)
})

test('lost connection: Thử lại, then the welcome-back Nhận, even though the city shows behind both', () => {
  const cityUnder = extra => ({ templates: Object.assign({}, CITY.templates, extra) })
  const DISCONNECT = cityUnder({ 'connect-failed-text.png': [100, 1140, 970, 1210] })
  const WELCOME = cityUnder({ 'welcome-home-title.png': [230, 580, 850, 680] })
  const phone = createFakePhone({
    screen: DISCONNECT,
    onTap: (x, y, p) => {
      if (p.screen === DISCONNECT && x === CONNECT_RETRY_TAP[0] && y === CONNECT_RETRY_TAP[1]) p.screen = WELCOME
      else if (p.screen === WELCOME && x === WELCOME_CLAIM_TAP[0] && y === WELCOME_CLAIM_TAP[1]) p.screen = CITY
    }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.deepEqual(phone.taps, [CONNECT_RETRY_TAP, WELCOME_CLAIM_TAP])
  assert.equal(phone.backs, 0)
})

test('recovery sends nothing while the game is not in front', () => {
  const phone = createFakePhone({ screen: SHEET, foreground: () => 'com.android.launcher' })
  assert.equal(ensureCityScreen(phone).ok, false)
  assert.deepEqual(phone.taps, [])
  assert.equal(phone.backs, 0)
})

test('recovery foregrounds the game once when safe moves leave a hidden-HUD frame', () => {
  const phone = createFakePhone({
    screen: SHEET,
    onLaunch: p => { p.screen = CITY }
  })
  const result = ensureCityScreen(phone)
  assert.equal(result.ok, true)
  assert.equal(result.message, 'On city screen after 6 recovery steps and safe relaunch')
  assert.equal(phone.launches, 1)
  assert.equal(phone.taps.length, 3)
  assert.equal(phone.backs, 3)
  assert.equal(phone.events.some(e => e.action === 'recover' && e.step === 'relaunch'), true)
})

test('daily run: native auto-join is whitelisted; failed tasks retry once after the city check', () => {
  const phone = createFakePhone({ screen: CITY })
  const loaded = []
  const task = id => {
    loaded.push(id)
    return { id: id, risk: 'free', steps: [{ id: 'check', require: [{ template: 'mail-title.png', region: [0, 0, 1080, 2400] }] }] }
  }
  const result = runDaily(phone, task, { taskIds: ['rally-auto-join', 'mail-collect'] })
  assert.deepEqual(loaded, ['rally-auto-join', 'mail-collect'])
  assert.deepEqual(result.results.map(r => [r.taskId, r.success, r.message]), [
    ['rally-auto-join', false, 'stop: require failed: mail-title.png at check'],
    ['mail-collect', false, 'stop: require failed: mail-title.png at check']
  ])
  const attempts = phone.events.filter(e => e.action === 'abort')
  assert.equal(attempts.length, 4)
  assert.equal(result.success, false)
})

test('daily run accepts the scheduled event and treasure tasks', () => {
  const phone = createFakePhone({ screen: CITY })
  const loaded = []
  const result = runDaily(phone, id => {
    loaded.push(id)
    return { id: id, risk: 'free', steps: [{ id: 'check-city', require: [{ template: 'xuat-thanh-label.png', region: [820, 2280, 1080, 2400] }] }] }
  }, { taskIds: ['dong-trac', 'luu-khau-20', 'tim-bau'] })

  assert.deepEqual(loaded, ['dong-trac', 'luu-khau-20', 'tim-bau'])
  assert.equal(result.success, true)
})

test('daily run dispatches Điền Kỵ to its custom runner exactly once', () => {
  const phone = createFakePhone({ screen: CITY })
  let runs = 0
  const result = runDaily(phone, id => ({
    id: id,
    risk: 'approved',
    steps: [{ id: 'custom-runner', target_coords: [1, 1] }]
  }), {
    taskIds: ['dien-ky'],
    customRunners: {
      'dien-ky': (device, task, options) => {
        runs++
        assert.equal(task.id, 'dien-ky')
        assert.equal(options.action, true)
        return { taskId: task.id, success: false, message: 'safe stop', durationMs: 1, taps: 0, noRetry: true }
      }
    }
  })

  assert.equal(runs, 1)
  assert.deepEqual(result.results.map(r => [r.taskId, r.message]), [['dien-ky', 'safe stop']])
  assert.equal(result.failed, 1)
})

test('daily run: a closed gate skips later tasks on it, not other tasks', () => {
  // City screen shows '5/5' marches: the free-march guard skips its step
  const phone = createFakePhone({ screen: { templates: Object.assign({ 'hanh-quan-5-of-5.png': [318, 460, 352, 504] }, CITY.templates) } })
  const gather = id => ({
    id: id,
    risk: 'free',
    steps: [
      { id: 'open-world', target_coords: [980, 2340] },
      { id: 'free-march', group: 'open', gate: 'free-march', guard: [{ template: 'hanh-quan-5-of-5.png', region: [300, 430, 356, 530], absent: true }] },
      { id: 'open-search', group: 'open', target_coords: [100, 1500] },
      { id: 'back', target_coords: [980, 2340] }
    ]
  })
  const task = id => id === 'mail-collect' ? { id: id, risk: 'free', steps: [{ id: 'open', target_coords: [5, 5] }] } : gather(id)
  const result = runDaily(phone, task, { taskIds: ['gather-food', 'gather-wood', 'mail-collect'] })
  assert.deepEqual(result.results.map(r => [r.taskId, r.success, r.message]), [
    ['gather-food', true, '4 steps, 2 skipped, 2 taps'],
    ['gather-wood', true, 'skipped: gate free-march closed'],
    ['mail-collect', true, '1 steps, 0 skipped, 1 taps']
  ])
  assert.deepEqual(phone.taps, [[980, 2340], [980, 2340], [5, 5]])
})

test('gather tasks dispatch the next march while earlier marches are out', () => {
  const cases = [
    ['gather-food', 'hanh-quan-2-of-5.png'],
    ['gather-wood', 'hanh-quan-3-of-5.png'],
    ['gather-coal', 'hanh-quan-1-of-5.png'],
    ['gather-iron', 'hanh-quan-4-of-5.png'],
    ['gather-extra', 'hanh-quan-2-of-5.png']
  ]

  cases.forEach(([taskId, counter]) => {
    const phone = createFakePhone({
      screen: {
        templates: Object.assign({
          [counter]: [318, 460, 352, 504],
          'world-search-icon.png': [50, 1320, 100, 1420]
        }, CITY.templates)
      }
    })
    const task = require('../autox/config/tasks/' + taskId + '.json')
    runDaily(phone, () => task, { taskIds: [taskId] })
    assert.ok(phone.taps.some(([x, y]) => x === 75 && y === 1370), taskId + ' must open world search')
  })

  const fullPhone = createFakePhone({
    screen: {
      templates: Object.assign({
        'hanh-quan-5-of-5.png': [318, 460, 352, 504],
        'world-search-icon.png': [50, 1320, 100, 1420]
      }, CITY.templates)
    }
  })
  const food = require('../autox/config/tasks/gather-food.json')
  runDaily(fullPhone, () => food, { taskIds: ['gather-food'] })
  assert.ok(!fullPhone.taps.some(([x, y]) => x === 75 && y === 1370), 'a full 5/5 march queue must not open search')
})

test('daily run: a stamina spender that marched holds this round\'s gathers back', () => {
  // Same shape as rally-launch / luu-khau: the launch group needs stamina; its
  // last step closes the 'stamina' gate back on the city, and a skipped launch
  // group skips that step without closing it
  const spender = { id: 'rally-launch', risk: 'free', steps: [
    { id: 'launch', group: 'launch', target_coords: [540, 1510], guard: [{ template: 'stamina-ok.png', region: [0, 0, 200, 300] }] },
    { id: 'stamina-left', group: 'launch', gate: 'stamina', guard: [{ template: 'xuat-thanh-label.png', region: [820, 2280, 1080, 2400], absent: true }] }
  ] }
  const gather = { id: 'gather-food', risk: 'free', steps: [
    { id: 'open-world', gate: 'stamina', target_coords: [980, 2340], guard: [{ template: 'xuat-thanh-label.png', region: [820, 2280, 1080, 2400] }] }
  ] }
  const run = templates => {
    const phone = createFakePhone({ screen: { templates: Object.assign({}, CITY.templates, templates) } })
    const result = runDaily(phone, id => id === 'rally-launch' ? spender : gather, { taskIds: ['rally-launch', 'gather-food'] })
    return [result.results.map(r => r.message), phone.taps]
  }
  assert.deepEqual(run({ 'stamina-ok.png': [10, 10, 100, 100] }), [
    ['2 steps, 1 skipped, 1 taps', 'skipped: gate stamina closed'], [[540, 1510]]])
  assert.deepEqual(run({}), [
    ['2 steps, 2 skipped, 0 taps', '1 steps, 0 skipped, 1 taps'], [[980, 2340]]])
})

test('daily run: a task that ends off the city is logged and recovered before the next', () => {
  const phone = createFakePhone({
    screen: CITY,
    onTap: (x, y, p) => { if (x === 72) p.screen = SHEET },
    onBack: p => { p.screen = CITY }
  })
  const task = id => ({ id: id, risk: 'free', steps: [{ id: 'open', target_coords: [id === 'luu-khau' ? 72 : 5, 1365] }] })
  const result = runDaily(phone, task, { taskIds: ['luu-khau', 'mail-collect'] })
  assert.equal(result.success, true)
  assert.deepEqual(phone.events.filter(e => e.action === 'left-off-city').map(e => e.task), ['luu-khau'])
  assert.deepEqual(phone.taps[phone.taps.length - 1], [5, 1365])
})
