'use strict'
// Port of tools/task_runner.py: decideStep (pure, per frame) and runTask.
//
// All coordinates are 1080x2400 reference pixels; device.js / vision.js map
// them to the screen (docs/screen-compatibility.md). An optional `anchor` ('top' |
// 'centre' | 'bottom') on a condition or step picks the vertical placement
// on a scaled screen and is ignored at 1080x2400.
//
// vision (one captured frame):
//   find(cond) -> [l, t, r, b] | null   template in cond.region (LTRB), threshold
//                                        default 0.88, brightness gate 0.7..1/0.7
//   meanRgb([l, t, r, b], anchor) -> [r, g, b]  channel means of a region
//   release()                           frees per-frame buffers
// device: capture() -> vision, foreground(), tap(x, y, anchor),
//   swipe(x1, y1, x2, y2, ms, anchor), back(), sleep(ms), now() -> ms, log(event)

const c = require('./js-compat.js')

const DEFAULT_MAX_TASK_DURATION_MS = 300 * 1000
const BACK_SETTLE_MS = 1500
const WAIT_POLL_MS = 2000
const SWIPE_MS = 500 // adb `input swipe ... 500` in tools/adb_adapter.py

// `dominant` channel mean beats both others by `margin` (green tick vs blue arrow)
function dominantHolds (means, cond) {
  const idx = 'rgb'.indexOf(cond.dominant)
  let other = -Infinity
  for (let i = 0; i < 3; i++) {
    if (i !== idx && means[i] > other) other = means[i]
  }
  return means[idx] - other >= c.get(cond, 'margin', 40)
}

// `colorful`: channel means spread by `margin` (unlocked item vs greyed-out one)
function colorfulHolds (means, cond) {
  return Math.max(means[0], means[1], means[2]) - Math.min(means[0], means[1], means[2]) >=
    c.get(cond, 'margin', 8)
}

function conditionHolds (vision, cond) {
  if (c.has(cond, 'template')) {
    const found = vision.find(cond) !== null
    return found !== Boolean(cond.absent)
  }
  if (c.has(cond, 'colorful')) return colorfulHolds(vision.meanRgb(cond.region, cond.anchor), cond)
  return dominantHolds(vision.meanRgb(cond.region, cond.anchor), cond)
}

function firstFailed (vision, conds) {
  for (let i = 0; i < conds.length; i++) {
    if (!conditionHolds(vision, conds[i])) return conds[i]
  }
  return null
}

function label (cond) {
  if (c.has(cond, 'colorful')) return 'colorful'
  const name = cond.template || cond.dominant + '-dominant'
  return cond.absent ? 'absent ' + name : name
}

// Vertical anchor of the step's tap on a scaled screen: step.anchor, else the
// located template's; undefined = picked from the tap's y (screen-geometry.js)
function tapAnchor (step) {
  if (step.anchor) return step.anchor
  return step.target_template ? step.target_template.anchor : undefined
}

function decision (kind, point, why) {
  return { kind: kind, point: point, why: why }
}

// What the engine does with `step` on this frame: tap | pass | skip | abort
function decideStep (vision, step) {
  let failed = firstFailed(vision, c.get(step, 'require', []))
  if (failed) return decision('abort', null, 'require failed: ' + label(failed))
  failed = firstFailed(vision, c.get(step, 'guard', []))
  if (failed) return decision('skip', null, 'guard failed: ' + label(failed))
  const locate = step.target_template
  if (locate) {
    const box = vision.find(locate)
    if (box === null) return decision('skip', null, 'not found: ' + locate.template)
    return decision(
      'tap',
      [Math.floor((box[0] + box[2]) / 2), Math.floor((box[1] + box[3]) / 2)],
      locate.template
    )
  }
  if (c.has(step, 'target_coords')) {
    return decision('tap', [step.target_coords[0], step.target_coords[1]], 'coords')
  }
  return decision('pass', null, 'checks passed')
}

function decideOnFrame (device, step) {
  const vision = device.capture()
  try {
    return decideStep(vision, step)
  } finally {
    vision.release()
  }
}

// Runs a validated manifest. options.action false = dry-run: stops at the
// first tap it would send. Result: {taskId, success, message, durationMs, taps}
function runTask (device, task, options) {
  const action = Boolean(options && options.action)
  const taskId = task.id
  const start = device.now()
  const maxTaps = c.get(task, 'max_taps', 100)
  const maxDurationMs = c.get(task, 'max_duration_ms', DEFAULT_MAX_TASK_DURATION_MS)
  const skippedGroups = {}
  // gates whose guard skipped their step; daily-run skips later tasks on them
  const closedGates = []
  const completedGoals = {}
  let taps = 0
  let skipped = 0

  function log (fields) {
    device.log(c.merge({ task: taskId }, fields))
  }
  function result (success, message) {
    const ms = device.now() - start
    // Keep the screen a live task stopped on (diagnostics; dry runs skip it)
    const shot = !success && action && device.shot ? device.shot(taskId) : null
    const end = { action: 'end', ok: success, why: message, taps: taps, ms: ms }
    if (shot) end.shot = shot
    log(end)
    const out = { taskId: taskId, success: success, message: message, durationMs: ms, taps: taps }
    if (closedGates.length) out.closedGates = closedGates
    return out
  }
  function blocked (stepId) {
    if (device.now() - start > maxDurationMs) {
      return 'stop: over ' + maxDurationMs / 1000 + 's'
    }
    if (device.foreground() !== c.VN_PACKAGE) return 'stop: game not foreground at ' + stepId
    return null
  }

  for (let s = 0; s < task.steps.length; s++) {
    let step = task.steps[s]
    let stepId = step.id
    let group = step.group
    if (group && skippedGroups[group]) {
      skipped++
      log({ step: stepId, action: 'skip', why: 'group ' + group + ' skipped' })
      continue
    }
    let repeat = c.get(step, 'repeat', 1)
    for (let attempt = 0; attempt < repeat; attempt++) {
      let stop = blocked(stepId)
      if (stop) return result(false, stop)
      let d = decideOnFrame(device, step)
      let polls = attempt === 0 ? Math.floor(c.get(step, 'wait_ms', 0) / WAIT_POLL_MS) : 0
      while (d.kind === 'skip' && polls > 0) {
        polls--
        device.sleep(WAIT_POLL_MS)
        stop = blocked(stepId)
        if (stop) return result(false, stop)
        d = decideOnFrame(device, step)
      }
      if (d.kind === 'abort') {
        log({ step: stepId, action: 'abort', why: d.why })
        return result(false, 'stop: ' + d.why + ' at ' + stepId)
      }
      if (d.kind === 'skip') {
        log({ step: stepId, action: 'skip', why: d.why })
        if (attempt === 0) {
          skipped++
          if (group) skippedGroups[group] = true
          if (step.gate && /^guard failed/.test(d.why)) closedGates.push(step.gate)
        }
        break
      }
      if (d.kind === 'pass') {
        log({ step: stepId, action: 'pass', why: d.why })
        break
      }
      let x = d.point[0]
      let y = d.point[1]
      if (!action) {
        log({ step: stepId, action: 'dry-run', why: d.why, x: x, y: y })
        return result(true, `dry-run: would tap (${x}, ${y}) at ${stepId}`)
      }
      if (taps >= maxTaps) return result(false, 'stop: max_taps ' + maxTaps)
      if (device.foreground() !== c.VN_PACKAGE) {
        return result(false, 'stop: game left foreground before tap at ' + stepId)
      }
      if (c.has(step, 'swipe_to')) {
        // Drag from the decided point to swipe_to (counts as a tap)
        let x2 = step.swipe_to[0]
        let y2 = step.swipe_to[1]
        device.swipe(x, y, x2, y2, SWIPE_MS, tapAnchor(step))
        log({ step: stepId, action: 'swipe', why: d.why, x: x, y: y, x2: x2, y2: y2 })
      } else {
        device.tap(x, y, tapAnchor(step))
        log({ step: stepId, action: 'tap', why: d.why, x: x, y: y })
      }
      taps++
      device.sleep(c.get(step, 'settle_ms', 1000))
      if (c.has(step, 'expect')) {
        let after = device.capture()
        let failed
        try {
          failed = firstFailed(after, step.expect)
        } finally {
          after.release()
        }
        if (failed) {
          // One Back closes whatever the tap opened; more risks leaving the
          // city or the game, so the task stops here
          device.back()
          device.sleep(BACK_SETTLE_MS)
          let why = 'expect failed: ' + label(failed)
          log({ step: stepId, action: 'recover', why: why })
          return result(false, `stop: ${why} after ${stepId} (pressed Back once)`)
        }
      }
      if (step.goal === true) completedGoals[stepId] = true
    }
  }
  const missingGoals = task.steps.filter(step => step.goal === true && !completedGoals[step.id]).map(step => step.id)
  if (missingGoals.length && !closedGates.length) {
    return result(false, 'stop: goal not reached: ' + missingGoals.join(', '))
  }
  return result(true, `${task.steps.length} steps, ${skipped} skipped, ${taps} taps`)
}

module.exports = {
  MAX_TASK_DURATION_MS: DEFAULT_MAX_TASK_DURATION_MS,
  WAIT_POLL_MS: WAIT_POLL_MS,
  dominantHolds: dominantHolds,
  conditionHolds: conditionHolds,
  firstFailed: firstFailed,
  label: label,
  decideStep: decideStep,
  runTask: runTask
}
