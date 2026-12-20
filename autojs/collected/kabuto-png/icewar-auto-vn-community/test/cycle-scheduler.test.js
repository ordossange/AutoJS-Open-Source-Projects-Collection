'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { dueTasks, nextDueIn, idleMode, runCycle } = require('../autox/src/core/cycle-scheduler.js')
const { createFakePhone } = require('./fake-phone.js')

const MIN = 60000
const tasks = [{ id: 'mail', minutes: 120 }, { id: 'help', minutes: 30 }, { id: 'gifts', minutes: 60 }]

test('due tasks keep config order; success waits its interval, failure retry_min', () => {
  const now = 1000 * MIN
  const state = {
    mail: { at: now - 100 * MIN, ok: true }, // 120 min interval: not due
    help: { at: now - 25 * MIN, ok: false }, // failed, retry 20: due
    gifts: { at: now - 60 * MIN, ok: true } // exactly its interval: due
  }
  assert.deepEqual(dueTasks(tasks, 20, state, now), ['help', 'gifts'])
  assert.deepEqual(dueTasks(tasks, 20, {}, now), ['mail', 'help', 'gifts'])
  assert.equal(nextDueIn(tasks, 20, state, now), 0)
  const later = { mail: { at: now, ok: true }, help: { at: now, ok: false }, gifts: { at: now - 50 * MIN, ok: true } }
  assert.equal(nextDueIn(tasks, 20, later, now), 10 * MIN)
  assert.equal(nextDueIn(tasks, 20, { mail: { at: now, ok: true } }, now), 0)
  const fastFailure = [{ id: 'banquet', minutes: 2, failureMinutes: 2 }]
  assert.deepEqual(dueTasks(fastFailure, 20, { banquet: { at: now - 2 * MIN, ok: false } }, now), ['banquet'])
})

test('a success before the daily reset hour is due again at the reset', () => {
  const tasks = [{ id: 'gift', minutes: 720 }, { id: 'help', minutes: 720 }]
  const ran = new Date(2026, 9, 24, 21, 40).getTime()
  const reset = new Date(2026, 9, 24, 22, 0).getTime()
  const state = { gift: { at: ran, ok: true }, help: { at: ran, ok: false } }
  assert.deepEqual(dueTasks(tasks, 30, state, reset - 1000, 22), [])
  assert.deepEqual(dueTasks(tasks, 30, state, reset, 22), ['gift'])
  assert.equal(nextDueIn(tasks, 30, state, ran, 22), 20 * MIN)
  assert.equal(nextDueIn(tasks, 60, state, ran), 60 * MIN)
  const afterReset = { gift: { at: reset + MIN, ok: true } }
  assert.equal(nextDueIn([tasks[0]], 30, afterReset, reset + MIN, 22), 720 * MIN)
})

test('idle slot: rally watch takes precedence over the tutorial', () => {
  assert.equal(idleMode({ rally_watch: true, tutorial: true }), 'rally')
  assert.equal(idleMode({ rally_watch: false, tutorial: true }), 'tutorial')
  assert.equal(idleMode({}), null)
})

function cycleRun (config, phone) {
  const calls = []
  let saved = null
  const reason = runCycle(phone, config, {
    loadState: () => ({ gifts: { at: phone.now(), ok: true } }),
    saveState: state => { saved = JSON.parse(JSON.stringify(state)) },
    runDaily: ids => {
      calls.push(['daily', ids])
      return { results: ids.map(id => ({ taskId: id, success: id !== 'help' })) }
    },
    watchRallies: slotEnd => {
      calls.push(['rally', slotEnd - phone.now()])
      phone.stop = true
      return { outcome: 'stop: time slot', count: 1 }
    },
    playTutorial: slotEnd => {
      calls.push(['tutorial', slotEnd - phone.now()])
      phone.stop = true
      return { outcome: 'stop: idle timeout', count: 4 }
    }
  })
  return { reason: reason, calls: calls, saved: saved }
}

test('a round runs due tasks, persists the outcome, then fills the wait with the rally watch', () => {
  const phone = createFakePhone()
  const start = phone.now()
  const run = cycleRun({ tasks: tasks, retry_min: 20, rally_watch: true, tutorial: true, hours: 2 }, phone)
  assert.deepEqual(run.calls[0], ['daily', ['mail', 'help']])
  assert.deepEqual(run.saved.mail, { at: start, ok: true })
  assert.deepEqual(run.saved.help, { at: start, ok: false })
  // help failed: due again after retry_min, so the slot lasts 20 minutes
  assert.deepEqual(run.calls[1], ['rally', 20 * MIN])
  assert.equal(run.reason, 'stop requested')
})

test('bounded startup refresh watches rallies between overdue tasks', () => {
  const phone = createFakePhone()
  const start = phone.now()
  const rounds = []
  const slots = []
  runCycle(phone, {
    tasks: [{ id: 'rally-auto-join', minutes: 360 }, { id: 'mail', minutes: 120 }],
    retry_min: 20,
    rally_watch: true,
    startup_tasks: ['rally-auto-join'],
    max_tasks_per_round: 1,
    hours: 2
  }, {
    loadState: () => ({ 'rally-auto-join': { at: start, ok: true } }),
    saveState: () => {},
    runDaily: ids => {
      rounds.push(ids)
      return { results: ids.map(id => ({ taskId: id, success: true })) }
    },
    watchRallies: slotEnd => {
      slots.push(slotEnd - phone.now())
      phone.stop = true
      return { outcome: 'stop: time slot', count: 0 }
    }
  })
  assert.deepEqual(rounds, [['rally-auto-join']])
  assert.deepEqual(slots, [15 * 1000])
})

test('a rally slot that recalled a gather march makes the gathers due on the next round', () => {
  for (const [recalled, round2] of [[1, ['help', 'gather-food', 'gather-iron']], [0, ['help']]]) {
    const phone = createFakePhone()
    const gatherTasks = [{ id: 'help', minutes: 10 }, { id: 'gather-food', minutes: 30 }, { id: 'gather-iron', minutes: 30 }]
    const rounds = []
    runCycle(phone, { tasks: gatherTasks, retry_min: 20, rally_watch: true, hours: 2 }, {
      loadState: () => ({}),
      saveState: () => {},
      runDaily: ids => {
        rounds.push(ids)
        if (rounds.length === 2) phone.stop = true
        return { results: ids.map(id => ({ taskId: id, success: true })) }
      },
      watchRallies: slotEnd => {
        phone.clock = slotEnd
        return { outcome: 'stop: time slot', count: 1, recalled: recalled }
      }
    })
    // the slot ends when help is due again (10 min), well before the gathers' 30
    assert.deepEqual(rounds[1], round2)
  }
})

test('stamina first: gathers wait for the spender and no rally is joined until it has nothing left to spend', () => {
  const phone = createFakePhone()
  const cycleTasks = [{ id: 'help', minutes: 5 }, { id: 'spend', minutes: 10 }, { id: 'gather', minutes: 30 }]
  const rounds = []
  const watched = []
  runCycle(phone, { tasks: cycleTasks, retry_min: 20, rally_watch: true, stamina_spenders: ['spend'], hours: 2 }, {
    loadState: () => ({}),
    saveState: () => {},
    runDaily: ids => {
      rounds.push(ids)
      if (rounds.length === 4) phone.stop = true
      // first round: the spender marched and closed the gate; later it has no stamina left
      const marched = rounds.length === 1
      return {
        results: ids.map(id => {
          if (id === 'spend') return { taskId: id, success: true, closedGates: [marched ? 'stamina' : 'no-stamina'] }
          if (id === 'gather' && marched) return { taskId: id, success: true, gate: 'stamina', after: 'spend' }
          return { taskId: id, success: true }
        })
      }
    },
    watchRallies: slotEnd => {
      watched.push(rounds.length)
      phone.clock = slotEnd
      return { outcome: 'stop: time slot', count: 0 }
    }
  })
  assert.deepEqual(rounds, [['help', 'spend', 'gather'], ['help'], ['help', 'spend', 'gather'], ['help']])
  // rally-watch now runs alongside stamina burn (joining rallies is free)
  assert.deepEqual(watched, [1, 2, 3])
})

test('the spender runs first after a start; while it marches only the 5th-march gather waits for its next run', () => {
  const phone = createFakePhone()
  const MIN = 60000
  const cycleTasks = [{ id: 'help', minutes: 5 }, { id: 'spend', minutes: 10 }, { id: 'gather-food', minutes: 30 }, { id: 'gather-extra', minutes: 30 }]
  // restart: the spender ran 2 min ago (not due), both gathers fall due in 2 min
  const start = phone.clock
  const state = {
    spend: { at: start - 2 * MIN, ok: true },
    'gather-food': { at: start - 28 * MIN, ok: true },
    'gather-extra': { at: start - 28 * MIN, ok: true }
  }
  const rounds = []
  const watched = []
  runCycle(phone, { tasks: cycleTasks, retry_min: 20, rally_watch: true, stamina_spenders: ['spend'], hours: 2 }, {
    loadState: () => state,
    saveState: () => {},
    runDaily: ids => {
      rounds.push({ ids: ids, min: Math.round((phone.clock - start) / MIN) })
      if (rounds.length === 4) phone.stop = true
      return { results: ids.map(id => id === 'spend' ? { taskId: id, success: true, closedGates: ['stamina'] } : { taskId: id, success: true }) }
    },
    // rally-watch now runs alongside stamina burn (joining rallies is free)
    watchRallies: slotEnd => {
      watched.push(rounds.length)
      phone.clock = slotEnd
      return { outcome: 'stop: time slot', count: 0 }
    }
  })
  assert.deepEqual(rounds, [
    { ids: ['help', 'spend'], min: 0 },
    { ids: ['gather-food'], min: 2 },
    { ids: ['help'], min: 5 },
    { ids: ['help', 'spend', 'gather-extra'], min: 10 }
  ])
})

test('a spender that never reaches its attack lets the rallies go after three runs', () => {
  const phone = createFakePhone()
  const rounds = []
  const watched = []
  runCycle(phone, { tasks: [{ id: 'spend', minutes: 10 }], retry_min: 20, rally_watch: true, stamina_spenders: ['spend'], hours: 2 }, {
    loadState: () => ({}),
    saveState: () => {},
    runDaily: ids => {
      rounds.push(ids)
      if (rounds.length === 4) phone.stop = true
      // lost on the way every time: neither marched nor saw a full / empty state
      return { results: ids.map(id => ({ taskId: id, success: true })) }
    },
    watchRallies: slotEnd => {
      watched.push(rounds.length)
      phone.clock = slotEnd
      return { outcome: 'stop: time slot', count: 0 }
    }
  })
  // rally-watch now runs alongside stamina burn (joining rallies is free)
  assert.deepEqual(watched, [1, 2, 3])
})

test('a spender that marched tries again after burn_retry_min until it finds no stamina, then the rallies come', () => {
  const phone = createFakePhone()
  const MIN = 60000
  const start = phone.clock
  const rounds = []
  const watched = []
  runCycle(phone, { tasks: [{ id: 'spend', minutes: 10 }], retry_min: 20, rally_watch: true, stamina_spenders: ['spend'], burn_retry_min: 2, hours: 2 }, {
    loadState: () => ({}),
    saveState: () => {},
    runDaily: ids => {
      rounds.push(Math.round((phone.clock - start) / MIN))
      if (rounds.length === 5) phone.stop = true
      // three launches, then the rally popup no longer opens
      return { results: ids.map(id => ({ taskId: id, success: true, closedGates: [rounds.length < 4 ? 'stamina' : 'no-stamina'] })) }
    },
    watchRallies: slotEnd => {
      watched.push(rounds.length)
      phone.clock = slotEnd
      return { outcome: 'stop: time slot', count: 0 }
    }
  })
  assert.deepEqual(rounds, [0, 2, 4, 6, 16])
  // rally-watch now runs alongside stamina burn (joining rallies is free)
  assert.deepEqual(watched, [1, 2, 3, 4])
})

test('without rally watch the idle slot plays the tutorial; game launched when not in front', () => {
  let launched = false
  const phone = createFakePhone({ foreground: () => (launched ? 'com.starlight.sg.oversea.vn' : '') })
  phone.launch = () => { launched = true }
  const run = cycleRun({ tasks: [{ id: 'gifts', minutes: 60 }], retry_min: 20, rally_watch: false, tutorial: true, hours: 2 }, phone)
  assert.equal(run.calls.length, 1)
  assert.equal(run.calls[0][0], 'tutorial')
  assert.equal(launched, true)
  assert.equal(run.calls[0][1], 60 * MIN)
})

test('rally watch resumes when the game comes back mid-slot, without relaunching it', () => {
  let inFront = true
  let backAt = Infinity
  let launches = 0
  const phone = createFakePhone({
    foreground: () => (inFront ? 'com.starlight.sg.oversea.vn' : 'com.android.launcher'),
    onSleep: (ms, p) => { if (p.now() >= backAt) inFront = true }
  })
  phone.launch = () => { launches++ }
  const slots = []
  runCycle(phone, { tasks: [{ id: 'gifts', minutes: 60 }], retry_min: 20, rally_watch: true, hours: 2 }, {
    loadState: () => ({ gifts: { at: phone.now(), ok: true } }),
    saveState: () => {},
    runDaily: () => ({ results: [] }),
    watchRallies: slotEnd => {
      slots.push(slotEnd)
      if (slots.length === 1) {
        // The user opens another app; it is back two minutes later
        inFront = false
        backAt = phone.now() + 2 * MIN
        return { outcome: 'stop: game not foreground', count: 0 }
      }
      phone.stop = true
      return { outcome: 'stop: time slot', count: 1 }
    }
  })
  assert.equal(slots.length, 2)
  assert.equal(slots[1], slots[0], 'the resumed watch keeps the original slot end')
  assert.equal(launches, 0)
})

test('the slot ends without relaunching when the game stays away', () => {
  let inFront = true
  let launches = 0
  const phone = createFakePhone({ foreground: () => (inFront ? 'com.starlight.sg.oversea.vn' : 'com.android.launcher') })
  // Only the next task round brings the game back
  phone.launch = () => { launches++; inFront = true }
  let watches = 0
  let slotEnd = 0
  let roundAt = 0
  runCycle(phone, { tasks: [{ id: 'gifts', minutes: 60 }], retry_min: 20, rally_watch: true, hours: 2 }, {
    loadState: () => ({ gifts: { at: phone.now(), ok: true } }),
    saveState: () => {},
    runDaily: () => {
      roundAt = phone.now()
      phone.stop = true
      return { results: [] }
    },
    watchRallies: end => {
      watches++
      slotEnd = end
      inFront = false
      return { outcome: 'stop: game not foreground', count: 0 }
    }
  })
  assert.equal(watches, 1)
  assert.equal(launches, 1, 'the game is relaunched once, for the next round')
  assert.ok(roundAt >= slotEnd, 'no relaunch before the slot ends')
})
