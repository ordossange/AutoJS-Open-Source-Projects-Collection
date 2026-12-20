'use strict'

const c = require('./js-compat.js')
const cards = require('./dien-ky-cards.js')

const TASK_ID = 'dien-ky'
const MAX_DURATION_MS = 7 * 60 * 1000
const MAX_TAPS = 80
const POLL_MS = 200
const MIN_MATCH_GAP_MS = 12 * 60 * 60 * 1000

const T = {
  eventIcon: 'dien-ky-event-icon.png',
  partyTab: 'dien-ky-party-tab.png',
  enter: 'dien-ky-enter-button.png',
  lobby: 'dien-ky-lobby-title.png',
  solo: 'dien-ky-solo-mode.png',
  beginner: 'dien-ky-beginner-arena.png',
  matching: 'dien-ky-matching-title.png',
  horse: 'dien-ky-horse-select-title.png',
  race: 'dien-ky-race-style.png',
  play: 'dien-ky-play-button.png',
  result: 'dien-ky-result-title.png',
  claim: 'dien-ky-claim-button.png',
  reward: 'dien-ky-reward-title.png',
  city: 'xuat-thanh-label.png'
}

const templates = Object.keys(T).map(function (key) { return T[key] })
let lastCompletedAt = 0

function found (vision, template, region, threshold) {
  return vision.find({ template: template, region: region, threshold: threshold || 0.8 })
}

function classify (vision) {
  if (found(vision, T.reward, [100, 350, 980, 1000])) return 'reward'
  if (found(vision, T.claim, [150, 1700, 1050, 2250])) return 'claim'
  if (found(vision, T.result, [80, 250, 1000, 950])) return 'result'
  if (found(vision, T.horse, [50, 500, 1030, 1100])) return 'horse'
  if (found(vision, T.matching, [150, 450, 950, 1050])) return 'matching'
  if (found(vision, T.race, [0, 1950, 320, 2400])) return 'race'
  if (found(vision, T.lobby, [100, 50, 980, 600])) return 'lobby'
  if (found(vision, T.enter, [600, 550, 1080, 1150])) return 'event-open'
  if (found(vision, T.partyTab, [450, 2000, 1020, 2400])) return 'event-menu'
  if (found(vision, T.eventIcon, [820, 200, 1080, 700])) return 'city'
  if (found(vision, T.city, [820, 2280, 1080, 2400])) return 'city-closed'
  return 'unknown'
}


function verifyLobby (vision) {
  if (!found(vision, T.solo, [180, 250, 900, 650])) return 'solo mode is not selected'
  // The beginner template includes the enabled green quick-match action and
  // its live 100-ticket cost. A disabled insufficient-balance action fails
  // the template brightness guard without invoking crash-prone PaddleOCR.
  if (!found(vision, T.beginner, [0, 1850, 1080, 2300])) return 'enabled beginner arena with 100-ticket cost not confirmed'
  return null
}

function result (device, start, success, message, taps) {
  const out = {
    taskId: TASK_ID,
    success: success,
    message: message,
    durationMs: device.now() - start,
    taps: taps,
    noRetry: true
  }
  if (!success && device.shot) out.shot = device.shot(TASK_ID)
  device.log({ task: TASK_ID, action: 'end', ok: success, why: message, taps: taps, ms: out.durationMs, shot: out.shot })
  return out
}

function runDienKy (device, task, options) {
  const action = Boolean(options && options.action)
  const start = device.now()
  let taps = 0
  let enteredMatch = false
  let rewardClaimed = false
  let eventMenuAttempts = 0
  let unknownFrames = 0

  function tap (x, y) {
    if (!action) return false
    if (taps >= MAX_TAPS) throw new Error('max taps reached')
    device.tap(x, y)
    taps++
    return true
  }

  if (!action) return result(device, start, true, 'dry-run: would inspect Điền Kỵ entry and live ticket cost', 0)
  if (lastCompletedAt && start - lastCompletedAt < MIN_MATCH_GAP_MS) {
    return result(device, start, true, 'skipped: one Điền Kỵ match already completed within 12 hours', 0)
  }

  while (device.now() - start <= MAX_DURATION_MS) {
    if (device.stopRequested()) return result(device, start, false, 'stop requested', taps)
    if (device.foreground() !== c.VN_PACKAGE) return result(device, start, false, 'game left foreground', taps)

    let vision = device.capture()
    let state
    let box
    try {
      state = classify(vision)
      if (state === 'city') {
        box = found(vision, T.eventIcon, [820, 200, 1080, 700])
        tap(Math.floor((box[0] + box[2]) / 2), Math.floor((box[1] + box[3]) / 2))
      } else if (state === 'city-closed') {
        return result(device, start, true, 'skipped: Điền Kỵ event entry is not available', taps)
      } else if (state === 'event-menu') {
        if (eventMenuAttempts >= 2) return result(device, start, true, 'skipped: Điền Kỵ event is not open', taps)
        box = found(vision, T.partyTab, [450, 2000, 1020, 2400])
        tap(Math.floor((box[0] + box[2]) / 2), Math.floor((box[1] + box[3]) / 2))
        eventMenuAttempts++
      } else if (state === 'event-open') {
        box = found(vision, T.enter, [600, 550, 1080, 1150])
        tap(Math.floor((box[0] + box[2]) / 2), Math.floor((box[1] + box[3]) / 2))
      } else if (state === 'lobby') {
        if (rewardClaimed) {
          lastCompletedAt = device.now()
          return result(device, start, true, 'completed one beginner match and claimed its reward', taps)
        }
        if (enteredMatch) return result(device, start, false, 'returned to lobby before reward claim', taps)
        let unsafe = verifyLobby(vision)
        if (unsafe) return result(device, start, false, 'stop: ' + unsafe, taps)
        tap(850, 1980)
        enteredMatch = true
      } else if (state === 'matching' || state === 'horse') {
        // Wait. The game's countdown chooses the next unused horse tier,
        // avoiding a race with the short timer or a tap on a consumed tier.
      } else if (state === 'race') {
        let detected = vision.cardRanks ? vision.cardRanks(cards.CARD_RANK_REGION) : []
        let hand = cards.parseCards(detected)
        let plan = cards.chooseBestCombination(hand)
        if (plan) {
          // A selected card rises and the remaining hand reflows. Re-read the
          // hand before every tap so duplicate ranks are not addressed by
          // stale coordinates.
          let ranks = plan.cards.slice().sort(function (a, b) { return b.x - a.x }).map(function (card) { return card.rank })
          let complete = true
          ranks.forEach(function (rank) {
            if (!complete) return
            let current = device.capture()
            let currentCards = []
            try {
              currentCards = current.cardRanks ? current.cardRanks(cards.CARD_RANK_REGION) : []
            } finally {
              current.release()
            }
            let point = cards.nextUnselectedTapPoint(currentCards, rank)
            if (!point) {
              complete = false
            } else {
              tap(point[0], point[1])
              device.sleep(40)
            }
          })
          if (!complete) {
            device.log({ task: TASK_ID, action: 'selection-incomplete', kind: plan.kind })
          } else {
            let selected = device.capture()
            let selectedCards = []
            let playBox
            try {
              selectedCards = selected.cardRanks ? selected.cardRanks(cards.CARD_RANK_REGION) : []
              playBox = found(selected, T.play, [200, 2000, 880, 2400], 0.78)
            } finally { selected.release() }
            if (playBox) {
              tap(Math.floor((playBox[0] + playBox[2]) / 2), Math.floor((playBox[1] + playBox[3]) / 2))
              device.log({ task: TASK_ID, action: 'play', kind: plan.kind, bonus: plan.bonus, cards: ranks })
              device.sleep(1800)
            } else {
              cards.selectedTapPoints(selectedCards).forEach(function (point) { tap(point[0], point[1]) })
              device.log({ task: TASK_ID, action: 'selection-rejected', kind: plan.kind })
            }
          }
        }
      } else if (state === 'result') {
        tap(540, 1500)
        device.sleep(700)
        tap(540, 2010)
      } else if (state === 'claim') {
        tap(720, 1990)
      } else if (state === 'reward') {
        tap(540, 2250)
        rewardClaimed = true
      }
    } finally {
      vision.release()
    }

    if (state === 'unknown') {
      unknownFrames++
      if (unknownFrames >= 5) return result(device, start, false, 'stop: unrecognized Điền Kỵ screen', taps)
    } else {
      unknownFrames = 0
    }
    device.sleep(state === 'matching' ? 2500 : POLL_MS)
  }
  return result(device, start, false, 'stop: match exceeded 7 minutes', taps)
}

module.exports = {
  templates: templates,
  classify: classify,
  verifyLobby: verifyLobby,
  runDienKy: runDienKy
}
