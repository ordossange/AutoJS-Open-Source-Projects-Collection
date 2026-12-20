'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { createRecoveryWatchdog, waitForStopAndRestart } = require('../autox/src/core/recovery-watchdog.js')

const RELAUNCH = '{"action":"recover","step":"relaunch","why":"safe moves exhausted"}'

test('three recovery relaunches inside five minutes request one restart', () => {
  let now = 0
  const watchdog = createRecoveryWatchdog({ now: () => now })

  assert.equal(watchdog.record(RELAUNCH), false)
  now += 60 * 1000
  assert.equal(watchdog.record(RELAUNCH), false)
  now += 60 * 1000
  assert.equal(watchdog.record(RELAUNCH), true)
})

test('a successful task clears prior recovery relaunches', () => {
  let now = 0
  const watchdog = createRecoveryWatchdog({ now: () => now })

  watchdog.record(RELAUNCH)
  watchdog.record(RELAUNCH)
  watchdog.record('{"task":"research","action":"end","ok":true}')

  assert.equal(watchdog.record(RELAUNCH), false)
})

test('old relaunches fall outside the watchdog window', () => {
  let now = 0
  const watchdog = createRecoveryWatchdog({ now: () => now })

  watchdog.record(RELAUNCH)
  watchdog.record(RELAUNCH)
  now += 5 * 60 * 1000 + 1

  assert.equal(watchdog.record(RELAUNCH), false)
})

test('watchdog restart waits on a dedicated thread until the stopped worker exits', () => {
  const sleeps = []
  let checks = 0
  let threadBody = null
  let restarted = false

  const thread = waitForStopAndRestart({
    startThread: fn => {
      threadBody = fn
      return 'restart-thread'
    },
    sleep: ms => { sleeps.push(ms) },
    running: () => checks++ < 2,
    restart: () => { restarted = true }
  })

  assert.equal(thread, 'restart-thread')
  assert.equal(restarted, false)
  threadBody()
  assert.deepEqual(sleeps, [2000, 500, 500])
  assert.equal(restarted, true)
})
