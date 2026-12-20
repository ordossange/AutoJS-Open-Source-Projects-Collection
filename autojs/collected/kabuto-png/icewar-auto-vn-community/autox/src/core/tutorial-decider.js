'use strict'
// Port of the per-frame half of tools/tutorial_runner.py: candidate actions,
// stop screens and the Decider state machine (stuck guard, toggle and
// ping-pong fuses, per-run caps, `after` follow-ups).
//
// vision helpers used here:
//   match(entry, threshold) -> [l, t, r, b] | null  best (or `pick: topmost`)
//       grayscale match of entry.template inside entry.region over
//       entry.scales (default [1]), no brightness gate, like region_match
//   hsvFraction(ltrb, lo, hi) -> share of pixels inside the OpenCV HSV band
//   findHand(handCfg) -> {score, tip: [x, y]}  masked multi-scale hand pointer
// A candidate is {target: [x, y], follow: [[x, y]...], reason, limit, repeats}.

const c = require('./js-compat.js')

const RECENT_WINDOW = 12
const MAX_STREAK = 40

function entryKind (entry) {
  return entry.name || entry.template
}

function kindOf (reason) {
  return reason.split(' ')[0]
}

// Centre of the template match inside entry.region, or null; `hsv` gates on
// colour inside the matched box (gray and blue buttons match alike)
function regionMatch (vision, entry, threshold) {
  const box = vision.match(entry, threshold === undefined ? 0.88 : threshold)
  if (box === null) return null
  const colour = entry.hsv
  if (colour && vision.hsvFraction(box, colour.lo, colour.hi) < colour.min_frac) return null
  return [box[0] + Math.floor((box[2] - box[0]) / 2), box[1] + Math.floor((box[3] - box[1]) / 2)]
}

// {frac, anchor}: HSV glow-band share around the anchor icon, or null
function glowFraction (vision, entry) {
  const glow = entry.glow
  const anchor = regionMatch(vision, { template: glow.anchor, region: entry.region })
  if (anchor === null) return null
  const px = glow.pad[0]
  const py = glow.pad[1]
  const box = [Math.max(anchor[0] - px, 0), Math.max(anchor[1] - py, 0), anchor[0] + px, anchor[1] + py]
  return { frac: vision.hsvFraction(box, glow.hsv_lo, glow.hsv_hi), anchor: anchor }
}

function glowMatch (vision, entry) {
  const measured = glowFraction(vision, entry)
  if (measured === null || measured.frac < entry.glow.min_frac) return null
  return [measured.anchor[0] + entry.glow.tap_offset[0], measured.anchor[1] + entry.glow.tap_offset[1]]
}

function candidate (target, follow, reason, limit, repeats) {
  return { target: target, follow: follow, reason: reason, limit: limit, repeats: repeats }
}

// Possible actions in priority order. `idleFor` (s since the last tap) unlocks
// entries with `idle_s` (nudges).
function candidates (vision, cfg, idleFor) {
  const found = []
  const maxSame = c.get(cfg, 'max_same_target', 8)
  const hand = vision.findHand(cfg.hand)
  if (hand.score >= cfg.hand.threshold) {
    found.push(candidate(hand.tip, [], 'hand ' + hand.score.toFixed(2), maxSame, false))
  }
  cfg.advance.forEach(entry => {
    if (c.get(entry, 'idle_s', 0) > (idleFor || 0)) return
    let centre = entry.glow ? glowMatch(vision, entry) : regionMatch(vision, entry)
    // `when` gates an entry on a second template
    if (centre && entry.when && !regionMatch(vision, entry.when)) centre = null
    if (!centre) return
    // `taps` runs a fixed sequence instead of one tap
    const sequence = (entry.taps || [entry.tap || centre]).map(p => [p[0], p[1]])
    found.push(candidate(
      sequence[0],
      sequence.slice(1),
      entryKind(entry),
      c.get(entry, 'max_same', maxSame),
      c.has(entry, 'max_same') || c.has(entry, 'idle_s')
    ))
  })
  return found
}

// Stop screens: {stop: reason} or {only: candidate} (the single permitted tap
// of an `allow` entry) or {} when no stop entry matches
function guard (vision, cfg) {
  for (let i = 0; i < cfg.stop.length; i++) {
    let entry = cfg.stop[i]
    if (!regionMatch(vision, entry)) continue
    let allowed = entry.allow || []
    for (let j = 0; j < allowed.length; j++) {
      let centre = regionMatch(vision, allowed[j])
      if (centre) {
        let point = allowed[j].tap || centre
        return { only: candidate([point[0], point[1]], [], allowed[j].template, c.get(cfg, 'max_same_target', 8), false) }
      }
    }
    return { stop: 'stop: ' + entry.template }
  }
  return {}
}

// {stop, found}: what the live loop sees on one frame
function frameOptions (vision, cfg, idleFor) {
  const g = guard(vision, cfg)
  if (g.stop) return { stop: g.stop, found: [] }
  return { stop: null, found: g.only ? [g.only] : candidates(vision, cfg, idleFor) }
}

// Identity of a target for repeat counting: reason kind + 50 px cell
function keyOf (reason, point) {
  return kindOf(reason) + '|' + Math.floor(point[0] / 50) + '|' + Math.floor(point[1] / 50)
}

function runRules (cfg) {
  const maxTotal = {}
  const after = {}
  cfg.advance.forEach(entry => {
    if (c.has(entry, 'max_total')) maxTotal[entryKind(entry)] = entry.max_total
    if (c.has(entry, 'after')) after[entryKind(entry)] = entry.after
  })
  return { maxTotal: maxTotal, after: after }
}

// Picks the action for one poll and guards against taps that do nothing.
// decide(found, rules) -> {verdict: idle|stuck|loop|tap, choice}
function createDecider () {
  const recent = []
  const blocked = {}
  const totals = {}
  const repeating = {}
  let streakKey = null
  let streak = 0
  let lastKind = null

  function decide (found, rules) {
    const r = rules || { maxTotal: {}, after: {} }
    // `after` entries are follow-ups: valid only right after a tap of the
    // named kind, and then ahead of everything else (even the hand)
    const valid = found.filter(cand => {
      const kind = kindOf(cand.reason)
      return !c.has(r.after, kind) || r.after[kind] === lastKind
    })
    const ordered = valid.filter(cand => c.has(r.after, kindOf(cand.reason)))
      .concat(valid.filter(cand => !c.has(r.after, kindOf(cand.reason))))
    // A stuck target stays blocked only while it is still on screen
    const onScreen = {}
    ordered.forEach(cand => { onScreen[keyOf(cand.reason, cand.target)] = true })
    Object.keys(blocked).forEach(key => { if (!onScreen[key]) delete blocked[key] })
    let choice = null
    for (let i = 0; i < ordered.length && choice === null; i++) {
      if (!blocked[keyOf(ordered[i].reason, ordered[i].target)]) choice = ordered[i]
    }
    if (choice === null) return { verdict: 'idle', choice: null }
    const key = keyOf(choice.reason, choice.target)
    streak = key === streakKey ? streak + 1 : 1
    streakKey = key
    // Stuck guard: the same target tapped more than `limit` times in a row
    if (streak > Math.min(choice.limit, MAX_STREAK)) {
      blocked[key] = true
      streakKey = null
      streak = 0
      return { verdict: 'stuck', choice: choice }
    }
    // Toggle fuse: a target that keeps coming back within the recent window
    recent.push(key)
    if (recent.length > RECENT_WINDOW) recent.shift()
    if (choice.repeats) repeating[key] = true
    const count = recent.filter(k => k === key).length
    if (!choice.repeats && count > choice.limit) return { verdict: 'loop', choice: choice }
    // Ping-pong fuse: a full window holding only two targets, none repeatable
    const window = recent.filter((k, i) => recent.indexOf(k) === i)
    if (recent.length === RECENT_WINDOW && window.length <= 2 && !window.some(k => repeating[k])) {
      return { verdict: 'loop', choice: choice }
    }
    // Run cap per kind (`max_total`)
    const kind = kindOf(key.split('|')[0])
    totals[kind] = (totals[kind] || 0) + 1
    if (c.has(r.maxTotal, kind) && totals[kind] > r.maxTotal[kind]) {
      return { verdict: 'loop', choice: choice }
    }
    lastKind = kind
    return { verdict: 'tap', choice: choice }
  }

  return { decide: decide }
}

module.exports = {
  RECENT_WINDOW: RECENT_WINDOW,
  MAX_STREAK: MAX_STREAK,
  entryKind: entryKind,
  regionMatch: regionMatch,
  glowMatch: glowMatch,
  candidates: candidates,
  guard: guard,
  frameOptions: frameOptions,
  keyOf: keyOf,
  runRules: runRules,
  createDecider: createDecider
}
