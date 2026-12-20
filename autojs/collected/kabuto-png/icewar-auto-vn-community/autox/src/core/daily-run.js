'use strict'
// Port of tools/daily_run.py: runs a list of task manifests through the task
// engine with a foreground preflight, a city check, and one retry after the
// popup closer confirms the city. The phone runs only task ids verified live.

const c = require('./js-compat.js')
const engine = require('./task-engine.js')
const recovery = require('./popup-recovery.js')

const MAX_TASK_RETRIES = 1
const SESSION_TIMEOUT_MS = 1800 * 1000
const TASK_SETTLE_MS = 2000
const DEFAULT_WHITELIST = [
  'banquet-auto-join', 'rally-auto-join', 'mail-collect', 'alliance-help', 'task-queue-collect', 'train-troops', 'research', 'building-upgrade', 'hero-upgrade', 'thao-phat', 'dong-trac',
  'caravan', 'caravan-rob', 'alliance-gifts', 'alliance-donate',
  'luu-khau', 'luu-khau-20', 'rally-launch', 'phd-son-tac', 'quan-tinh', 'tuoc-vi-daily', 'login-gifts',
  'dan-tam', 'ngao-thi', 'event-pass', 'vo-tuong', 'quest-claim', 'tim-bau', 'dien-ky',
  'gather-food', 'gather-wood', 'gather-coal', 'gather-iron', 'gather-extra'
]

function failure (taskId, message) {
  return { taskId: taskId, success: false, message: message, durationMs: 0, taps: 0 }
}

function onCityNow (device, city) {
  const vision = device.capture()
  try {
    return recovery.cityShown(vision, city.cityTargets)
  } finally {
    vision.release()
  }
}

// loadTask(id) -> validated manifest, throws Error when invalid.
// options: {taskIds (default whitelist), actionMode (default true),
//   allowApproved (default true), cityOptionalTaskIds, cityTargets}
// Result: {success, attempted, succeeded, failed, results}
function runDaily (device, loadTask, options) {
  const opts = options || {}
  const actionMode = c.get(opts, 'actionMode', true)
  const allowApproved = c.get(opts, 'allowApproved', true)
  const taskIds = opts.taskIds || DEFAULT_WHITELIST
  const customRunners = opts.customRunners || {}
  const cityOptionalTaskIds = opts.cityOptionalTaskIds || []
  const needsCity = taskIds.some(id => !c.contains(cityOptionalTaskIds, id))
  const start = device.now()
  const results = []
  const city = { cityTargets: opts.cityTargets }

  function finish (attempted, succeeded, failed) {
    return {
      success: failed === 0 && attempted > 0,
      attempted: attempted,
      succeeded: succeeded,
      failed: failed,
      results: results
    }
  }

  const pkg = device.foreground()
  if (pkg !== c.VN_PACKAGE) {
    results.push(failure('preflight', `Game not foreground (current: ${pkg})`))
    return finish(0, 0, 0)
  }
  if (actionMode && needsCity) {
    const preflight = recovery.ensureCityScreen(device, city)
    if (!preflight.ok) {
      results.push(failure('preflight', 'Cannot reach city: ' + preflight.message))
      return finish(0, 0, 0)
    }
  }

  let succeeded = 0
  let failed = 0
  const closedGates = {}
  for (let index = 0; index < taskIds.length; index++) {
    let taskId = taskIds[index]
    if (device.now() - start > SESSION_TIMEOUT_MS) {
      results.push(failure(taskId, 'Session timeout'))
      failed++
      continue
    }
    if (!c.contains(DEFAULT_WHITELIST, taskId)) {
      results.push(failure(taskId, 'not whitelisted'))
      failed++
      continue
    }
    let task
    try {
      task = loadTask(taskId)
    } catch (err) {
      results.push(failure(taskId, 'Config error: ' + (err && err.message ? err.message : err)))
      failed++
      continue
    }
    if (task.risk === 'approved' && !allowApproved) {
      results.push({ taskId: taskId, success: true, message: 'skipped: approved risk, free-only run', durationMs: 0, taps: 0 })
      continue
    }
    // An earlier task this round found the gate closed (e.g. every march out):
    // skip without opening anything. `gate` tells the cycle the task did not
    // really run, so it stays due for the next round
    let gate = task.steps.map(s => s.gate).filter(g => g && closedGates[g])[0]
    if (gate) {
      let message = 'skipped: gate ' + gate + ' closed'
      device.log({ task: taskId, action: 'end', ok: true, why: message, taps: 0, ms: 0 })
      results.push({ taskId: taskId, success: true, message: message, durationMs: 0, taps: 0, gate: gate, after: closedGates[gate] })
      succeeded++
      continue
    }
    let result
    let customRunner = customRunners[taskId]
    let maxAttempts = customRunner ? 0 : MAX_TASK_RETRIES
    for (let attempt = 0; attempt <= maxAttempts; attempt++) {
      result = customRunner
        ? customRunner(device, task, { action: actionMode })
        : engine.runTask(device, task, { action: actionMode })
      if (result.success || result.noRetry || attempt === maxAttempts || !actionMode) break
      let reached = recovery.ensureCityScreen(device, city)
      if (!reached.ok) {
        results.push(result)
        results.push(failure(taskId, 'stop session: ' + reached.message))
        return finish(index + 1, succeeded, failed + 1)
      }
    }
    results.push(result)
    if (result.success) succeeded++
    else failed++
    ;(result.closedGates || []).forEach(g => { if (!closedGates[g]) closedGates[g] = taskId })
    // A task that ended off the city (e.g. a search panel left open) would
    // fail the next task's city check: log the culprit and recover now
    if (actionMode && !onCityNow(device, city)) {
      device.log({ task: taskId, action: 'left-off-city' })
      let back = recovery.ensureCityScreen(device, city)
      if (!back.ok) {
        results.push(failure(taskId, 'stop session: ' + back.message))
        return finish(index + 1, succeeded, failed + 1)
      }
    }
    if (actionMode) device.sleep(TASK_SETTLE_MS)
  }
  return finish(taskIds.length, succeeded, failed)
}

module.exports = {
  DEFAULT_WHITELIST: DEFAULT_WHITELIST,
  runDaily: runDaily
}
