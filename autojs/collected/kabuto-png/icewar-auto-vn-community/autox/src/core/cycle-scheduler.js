'use strict'
// Port of tools/cycle_run.py: runs each task of the cycle whenever its timer
// is due. A task that succeeds waits its interval, one that fails is retried
// after retry_min; last runs persist through deps.saveState, so a restart does
// not repeat work just done. The wait until the next due task watches the
// rally list when `rally_watch`, else plays the tutorial when `tutorial`.
//
// Times are epoch milliseconds (the Python state file uses seconds; the phone
// keeps its own state).

const c = require('./js-compat.js')

const LAUNCH_SETTLE_MS = 45 * 1000
const POLL_MS = 10 * 1000
const MIN_WAIT_MS = 60 * 1000
const BACKLOG_RALLY_SLICE_MS = 15 * 1000
const RESUME_POLL_MS = 3 * 1000
const RESUME_SETTLE_MS = 15 * 1000
const NOT_FOREGROUND = 'stop: game not foreground'
// Closed by a stamina spender that marched
const STAMINA_GATE = 'stamina'
// Closed by a spender that found all 5 marches out: busy, the burn goes on
const BUSY_GATE = 'free-march'
// Closed by a spender whose attack / rally tap opened no popup: no stamina left
const DONE_GATE = 'no-stamina'
// Spender runs in a row that reached no outcome (lost on the way, e.g. off
// the city) before the last march is let go anyway
const MAX_UNDECIDED_RUNS = 3
// The gather that takes the 5th march: held while stamina is being spent so
// the spender keeps a march (the other gathers go out meanwhile)
const LAST_MARCH_GATHER = 'gather-extra'

const DAY_MS = 24 * 3600 * 1000

// The first local `hour`:00 after `at` (the game's daily reset)
function nextResetAfter (at, hour) {
  const d = new Date(at)
  d.setHours(hour, 0, 0, 0)
  return d.getTime() > at ? d.getTime() : d.getTime() + DAY_MS
}

// When a task falls due: its interval after a success; its task-specific
// failure interval or the global retry_min after a failure. A success is also
// due at the next daily reset, so a long-interval claim run just before the
// reset picks up the new day's rewards.
function dueAt (task, retryMin, last, resetHour) {
  const minutes = last.ok ? (last.retryIn || task.minutes) : (task.failureMinutes || retryMin)
  const at = last.at + minutes * 60000
  if (!last.ok || resetHour === undefined || resetHour === null) return at
  return Math.min(at, nextResetAfter(last.at, resetHour))
}

// When a task falls due. A task held back by a gate (state.after = the task
// that closed it) is due together with that task, so the gathers run in the
// same round as the spender's next try and never slip in between its runs
function dueTime (tasks, retryMin, state, task, resetHour) {
  const last = state[task.id]
  if (!last) return -Infinity
  if (!last.after) return dueAt(task, retryMin, last, resetHour)
  const closer = tasks.filter(t => t.id === last.after)[0]
  const closerLast = closer && state[closer.id]
  return closerLast ? dueAt(closer, retryMin, closerLast, resetHour) : last.at
}

// tasks: [{id, minutes}] in run order. state[id] = {at, ok, after?}; never run = due.
function dueTasks (tasks, retryMin, state, now, resetHour) {
  return tasks.filter(task => dueTime(tasks, retryMin, state, task, resetHour) <= now).map(task => task.id)
}

// Milliseconds until the earliest task falls due (0 when one already is)
function nextDueIn (tasks, retryMin, state, now, resetHour) {
  let soonest = Infinity
  for (let i = 0; i < tasks.length; i++) {
    soonest = Math.min(soonest, dueTime(tasks, retryMin, state, tasks[i], resetHour) - now)
  }
  return tasks.length ? Math.max(0, soonest) : Infinity
}

function idleMode (config) {
  if (config.rally_watch) return 'rally'
  if (config.tutorial) return 'tutorial'
  return null
}

// The game in front, launching it through its launcher intent when it is not
function ensureGame (device) {
  if (device.foreground() === c.VN_PACKAGE) return true
  device.launch()
  device.sleep(LAUNCH_SETTLE_MS)
  return device.foreground() === c.VN_PACKAGE
}

// Sleep in short steps; false as soon as a stop is requested or the deadline hits
function sleepUntil (device, ms, deadline) {
  const end = device.now() + ms
  while (device.now() < end) {
    if (device.stopRequested() || device.now() >= deadline) return false
    device.sleep(Math.min(POLL_MS, Math.max(0, end - device.now())))
  }
  return !device.stopRequested() && device.now() < deadline
}

// Poll until the game is in front again, then let it settle (it ignores
// input for ~10 s after coming back from the background); false on stop,
// when `until` passes, or when the game leaves again while settling
function waitForGame (device, until) {
  while (device.now() < until) {
    if (device.stopRequested()) return false
    if (device.foreground() === c.VN_PACKAGE) {
      return sleepUntil(device, RESUME_SETTLE_MS, until) && device.foreground() === c.VN_PACKAGE
    }
    device.sleep(Math.min(RESUME_POLL_MS, until - device.now()))
  }
  return false
}

function idleSlot (idle, slotEnd, deps) {
  if (idle === 'rally') return deps.watchRallies(slotEnd)
  try {
    return deps.playTutorial(slotEnd)
  } catch (err) {
    // Logged out: ends the run. Broken tutorial config: tasks keep running
    if (err && err.loggedOut) throw err
    return { outcome: 'config invalid: ' + (err && err.message ? err.message : err), count: 0 }
  }
}

// config: {tasks: [{id, minutes}], retry_min, daily_reset_hour, rally_watch, tutorial, hours,
//   stamina_spenders?, burn_retry_min?, startup_tasks?, max_tasks_per_round?}
// deps: {loadState() -> state, saveState(state), runDaily(ids) -> daily result,
//   watchRallies(slotEnd) -> {outcome, count, recalled?}, playTutorial(slotEnd) -> {outcome, count}}
// Returns the stop reason.
function runCycle (device, config, deps) {
  const tasks = config.tasks
  const retryMin = config.retry_min
  const resetHour = config.daily_reset_hour
  const state = deps.loadState() || {}
  const deadline = device.now() + config.hours * 3600000
  const idle = idleMode(config)
  // Stamina spenders keep gather-extra waiting while the burn is active, but
  // rally watch still runs in each idle slice because a march is reserved.
  const spenders = (config.stamina_spenders || []).filter(id => tasks.some(t => t.id === id))
  let burning = spenders.length > 0
  let burner = spenders[0]
  let undecided = 0
  // A spender that marched (or reached the reservation threshold) retries
  // before its normal interval so stamina drains faster than it regenerates.
  const burnRetry = config.burn_retry_min
  // Re-check spenders after every bot start instead of trusting stale state.
  spenders.forEach(id => { delete state[id] })
  // Tasks that maintain an expiring game-native service are refreshed on every
  // bot start, even when their persisted interval has not elapsed.
  ;(config.startup_tasks || []).forEach(id => {
    if (tasks.some(t => t.id === id)) delete state[id]
  })
  device.log({ action: 'cycle-start', tasks: tasks.map(t => t.id), idle: idle, hours: config.hours })
  while (true) {
    if (device.stopRequested()) return 'stop requested'
    if (device.now() >= deadline) return config.hours + ' h elapsed'
    let due = dueTasks(tasks, retryMin, state, device.now(), resetHour)
    if (burning && !due.some(id => spenders.indexOf(id) >= 0) && due.indexOf(LAST_MARCH_GATHER) >= 0) {
      state[LAST_MARCH_GATHER] = { at: device.now(), ok: true, after: burner }
      deps.saveState(state)
      device.log({ action: 'hold', tasks: [LAST_MARCH_GATHER], after: burner })
      due = due.filter(id => id !== LAST_MARCH_GATHER)
    }
    let maxDue = config.max_tasks_per_round || due.length || 1
    let backlog = due.length > maxDue
    if (backlog) due = due.slice(0, maxDue)
    let gated = {}
    if (due.length) {
      let started = device.now()
      if (!ensureGame(device)) {
        due.forEach(id => { state[id] = { at: started, ok: false } })
        device.log({ action: 'round', due: due, error: 'game not foreground after launch', ms: device.now() - started })
      } else {
        let result = deps.runDaily(due)
        let ran = {}
        let hot = {}
        result.results.forEach(r => {
          ran[r.taskId] = r.success
          if (r.gate) gated[r.taskId] = r
          // A spender that marched or found every march busy keeps the burn;
          // one that found no stamina hands the 5th march to the gathers and
          // ally rallies; a run lost before any outcome keeps the state
          // (MAX_UNDECIDED_RUNS at most)
          if (spenders.indexOf(r.taskId) >= 0 && !r.gate) {
            let closed = r.closedGates || []
            if (closed.indexOf(STAMINA_GATE) >= 0 || closed.indexOf(BUSY_GATE) >= 0) {
              burning = true
              burner = r.taskId
              undecided = 0
              hot[r.taskId] = true
            } else if (closed.indexOf(DONE_GATE) >= 0 || ++undecided >= MAX_UNDECIDED_RUNS) {
              burning = false
              undecided = 0
            }
          }
        })
        // A task the session never reached stays failed -> retried soon.
        // One held back by a gate (stamina still being spent, every march out)
        // follows the task that closed it instead of waiting its own interval
        due.forEach(id => {
          let g = gated[id]
          state[id] = g && g.after ? { at: started, ok: true, after: g.after } : { at: started, ok: ran[id] === true }
          if (hot[id] && burnRetry) state[id].retryIn = burnRetry
        })
      }
      deps.saveState(state)
      let failed = due.filter(id => !state[id].ok)
      device.log({ action: 'round', ok: due.length - failed.length, of: due.length, failed: failed, ms: device.now() - started })
    }
    let wait = backlog
      ? (idle ? BACKLOG_RALLY_SLICE_MS : 0)
      : Math.max(MIN_WAIT_MS, nextDueIn(tasks, retryMin, state, device.now(), resetHour))
    // Rally watch also runs during stamina burn. Capacity-aware task guards
    // keep one march reserved, so the watcher does not need to recall a gather.
    if (idle && !device.stopRequested() && ensureGame(device)) {
      // The wait between rounds watches the rally list (or plays the tutorial)
      // instead of idling; the next round's preflight returns to the city
      let slotEnd = Math.min(device.now() + wait, deadline)
      while (true) {
        let slotStart = device.now()
        let outcome = idleSlot(idle, slotEnd, deps)
        device.log({ action: idle, outcome: outcome.outcome, count: outcome.count, ms: device.now() - slotStart })
        // A gather march recalled for a rally: send the gathers again on the
        // next round instead of waiting out their interval
        if (outcome.recalled) {
          tasks.forEach(t => { if (/^gather-/.test(t.id)) delete state[t.id] })
          deps.saveState(state)
        }
        // Another app came to the front (the user, or the bot's own control
        // screen): resume once the game is back instead of idling the slot
        // away; the game is never relaunched mid-slot
        if (outcome.outcome !== NOT_FOREGROUND || !waitForGame(device, slotEnd)) break
      }
      wait = Math.max(0, nextDueIn(tasks, retryMin, state, device.now(), resetHour))
    }
    if (wait === Infinity) wait = MIN_WAIT_MS
    sleepUntil(device, wait, deadline)
  }
}

module.exports = {
  LAUNCH_SETTLE_MS: LAUNCH_SETTLE_MS,
  dueTasks: dueTasks,
  nextDueIn: nextDueIn,
  BACKLOG_RALLY_SLICE_MS: BACKLOG_RALLY_SLICE_MS,
  idleMode: idleMode,
  ensureGame: ensureGame,
  runCycle: runCycle
}
