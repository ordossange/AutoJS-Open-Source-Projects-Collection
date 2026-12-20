'use strict'

const DEFAULT_WINDOW_MS = 5 * 60 * 1000
const DEFAULT_LIMIT = 3

function createRecoveryWatchdog (options) {
  const opts = options || {}
  const now = opts.now || Date.now
  const windowMs = opts.windowMs || DEFAULT_WINDOW_MS
  const limit = opts.limit || DEFAULT_LIMIT
  let relaunches = []

  function trim (time) {
    relaunches = relaunches.filter(function (stamp) { return time - stamp <= windowMs })
  }

  function record (line) {
    const text = String(line || '')
    const time = now()

    if ((/"action":"end"/.test(text) && /"ok":true/.test(text)) ||
        (/"action":"round"/.test(text) && /"ok":[1-9]\d*/.test(text))) {
      relaunches = []
      return false
    }

    if (!/"action":"recover"/.test(text) || !/"step":"relaunch"/.test(text)) {
      trim(time)
      return false
    }

    relaunches.push(time)
    trim(time)
    return relaunches.length >= limit
  }

  function reset () {
    relaunches = []
  }

  return { record: record, reset: reset }
}

function waitForStopAndRestart (options) {
  const opts = options || {}
  const delayMs = opts.delayMs || 2000
  const pollMs = opts.pollMs || 500
  return opts.startThread(function () {
    opts.sleep(delayMs)
    while (opts.running()) opts.sleep(pollMs)
    opts.restart()
  })
}

module.exports = {
  DEFAULT_WINDOW_MS: DEFAULT_WINDOW_MS,
  DEFAULT_LIMIT: DEFAULT_LIMIT,
  createRecoveryWatchdog: createRecoveryWatchdog,
  waitForStopAndRestart: waitForStopAndRestart
}
