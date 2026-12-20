'use strict'
// Port of the live loop of tools/tutorial_runner.py. Every poll: game in
// front (else stop), stop when the soft keyboard is up (name entry is the
// operator's) or a stop screen shows, then tap the hand pointer / an advance
// entry, else wait. Ends after idle_timeout_s without a tap, max_taps, a loop,
// or (with slotEnd) at the first idle poll after the slot / SLOT_GRACE later.
// Differences: the config is read once per run (Python re-reads it each poll)
// and no frames are saved.

const decider = require('./tutorial-decider.js')
const c = require('./js-compat.js')

const SLOT_GRACE_MS = 300 * 1000

// device additionally needs keyboardShown(). options: {action (default true),
// slotEnd (epoch ms)}. Returns {outcome, count: taps}.
function runTutorial (device, cfg, options) {
  const opts = options || {}
  const action = c.get(opts, 'action', true)
  const slotEnd = c.get(opts, 'slotEnd', null)
  const rules = decider.runRules(cfg)
  const picker = decider.createDecider()
  let taps = 0
  let poll = 0
  let lastAction = device.now()

  function done (outcome) {
    device.log({ action: 'tutorial-end', why: outcome, taps: taps })
    return { outcome: outcome, count: taps }
  }
  function inGame () {
    return device.foreground() === c.VN_PACKAGE
  }

  while (true) {
    if (slotEnd !== null && device.now() > slotEnd + SLOT_GRACE_MS) return done('stop: time slot over')
    if (device.stopRequested()) return done('stop: stop requested')
    poll++
    if (!inGame()) return done('stop: game not foreground')
    let vision = device.capture()
    let seen
    try {
      if (device.keyboardShown()) return done('stop: text input (operator must type)')
      seen = decider.frameOptions(vision, cfg, (device.now() - lastAction) / 1000)
    } finally {
      vision.release()
    }
    if (seen.stop) return done(seen.stop)
    let picked = picker.decide(seen.found, rules)
    if (picked.verdict === 'idle') {
      if (slotEnd !== null && device.now() > slotEnd) return done('stop: time slot over')
      if (device.now() - lastAction > cfg.idle_timeout_s * 1000) return done('stop: idle timeout')
      device.sleep(cfg.poll_s * 1000)
      continue
    }
    let choice = picked.choice
    let target = choice.target
    if (picked.verdict === 'stuck') {
      device.log({ action: 'stuck', poll: poll, x: target[0], y: target[1], why: choice.reason })
      continue
    }
    if (picked.verdict === 'loop') return done(`stop: loop on ${choice.reason} at (${target[0]}, ${target[1]})`)
    device.log({ action: action ? 'tap' : 'dry', poll: poll, x: target[0], y: target[1], why: choice.reason })
    if (!action) return done('dry-run: first target reported')
    if (!inGame()) return done('stop: game left foreground before tap')
    device.tap(target[0], target[1])
    for (let i = 0; i < choice.follow.length; i++) {
      device.sleep(cfg.settle_s * 1000)
      if (!inGame()) return done('stop: game left foreground before tap')
      device.tap(choice.follow[i][0], choice.follow[i][1])
    }
    taps += 1 + choice.follow.length
    lastAction = device.now()
    if (taps >= cfg.max_taps) return done('stop: max taps')
    device.sleep(cfg.settle_s * 1000)
  }
}

// Every template the tutorial matches, for preloading
function tutorialTemplates (cfg) {
  const names = [cfg.hand.template]
  function add (entry) {
    if (!entry) return
    if (entry.template && names.indexOf(entry.template) === -1) names.push(entry.template)
    if (entry.glow && names.indexOf(entry.glow.anchor) === -1) names.push(entry.glow.anchor)
    add(entry.when)
    ;(entry.allow || []).forEach(add)
  }
  cfg.advance.forEach(add)
  cfg.stop.forEach(add)
  return names
}

module.exports = {
  runTutorial: runTutorial,
  tutorialTemplates: tutorialTemplates
}
