'use strict'
// Port of tools/rally_watch.py: sit on the alliance rally list and join open
// ally rallies as soon as they show. The green 'Gia nhập' is found by colour
// first (the grayscale matcher also accepts the gray button of a full or
// joined rally), then confirmed by template. Joining is free: the formation is
// pre-filled (or loaded from a saved 'Trận doanh' slot) and its 'Xuất chinh'
// costs no stamina; it is pressed only while blue (gray = no free troops).
//
// vision helpers used here: find(cond), meanRgb(ltrb),
// greenRowFractions(ltrb, margin) -> per row of the region, the share of
// pixels whose G beats R and B by `margin`; height.

const c = require('./js-compat.js')
const recovery = require('./popup-recovery.js')

const ALLIANCE_TAP = [650, 2290]
const WAR_TILE_TAP = [287, 850]
const ATTACK_TAB_TAP = [180, 2124]
const BACK_ARROW_TAP = [147, 2300]
const MARCH_TAP = [539, 2335]
// First saved formation is the one-soldier Mạnh Hoạch preset.
const FORMATION_SLOT_TAPS = [[248, 2058], [326, 2058], [410, 2058]]
const EVEN_DISTRIBUTION_TAP = [180, 1900]

const WAR_TITLE_REGION = [200, 0, 880, 120]
const MARCH_REGION = [300, 2200, 780, 2400]
const MARCH_EDGE = [690, 2300, 720, 2370] // right edge of Xuất chinh, beside the text
const MANH_HOACH_TITLE_REGION = [200, 150, 880, 300]
const BLUE_MARGIN = 25
const JOIN_COLUMN = [640, 280, 760, 1950]
const GREEN_MARGIN = 40
const GREEN_ROW_FRACTION = 0.25
const MIN_BUTTON_ROWS = 40

const POLL_MS = 1000
const NAV_SETTLE_MS = 2500
const JOIN_SETTLE_MS = 4000
const FAILED_JOIN_COOLDOWN_MS = 60 * 1000
const MAX_REOPEN = 3

const WAR_TITLE = 'alliance-war-title.png'
const JOIN_BUTTON = 'rally-join-button.png'
const MARCH_BUTTON = 'march-button-free.png'
const MANH_HOACH_TITLE = 'rally-manh-hoach-title.png'

// World-map march list (open by default under 'Hành quân x/5'): when a rally
// finds no free march or no free troops (gray Xuất chinh), one gathering march
// is recalled (free; 'Bạn có chắc chắn triệu hồi không?' -> Xác nhận). Rows
// sort by time left; the first gathering row is recalled, since it has
// gathered most. The cycle then sends the gathers again on its next round.
const XUAT_THANH_TAP = [980, 2330] // also 'Thành Trấn' back from the map
const MARCH_ROW_LABEL_YS = [679, 775, 871, 967, 1063, 1159] // 6 marches
const MARCH_RECALL_X = 349
const MARCH_RECALL_DY = 18
const RECALL_CONFIRM_REGION = [150, 1060, 930, 1210]
const RECALL_CONFIRM_TAP = [791, 1476]
const RECALL_COOLDOWN_MS = 20 * 60 * 1000
const GATHER_ROW = 'march-row-gathering.png'
const RECALL_CONFIRM = 'recall-confirm-text.png'
const RECALLED = 'recalled a gathering march'

// Centre of the first green 'Gia nhập' on the list, top to bottom
function greenJoinButton (vision) {
  const top = JOIN_COLUMN[1]
  const fractions = vision.greenRowFractions(JOIN_COLUMN, GREEN_MARGIN)
  const rows = fractions.map(f => f >= GREEN_ROW_FRACTION)
  var y = 0
  while (y < rows.length) {
    if (!rows[y]) { y++; continue }
    var start = y
    while (y < rows.length && rows[y]) y++
    if (y - start < MIN_BUTTON_ROWS) continue
    var centre = top + Math.floor((start + y) / 2)
    var region = [600, Math.max(0, centre - 70), 800, Math.min(vision.height, centre + 70)]
    var box = vision.find({ template: JOIN_BUTTON, region: region })
    if (box !== null) {
      return [Math.floor((box[0] + box[2]) / 2), Math.floor((box[1] + box[3]) / 2)]
    }
  }
  return null
}

// Xuất chinh is blue; it turns gray when no troop is free
function marchReady (vision) {
  const m = vision.meanRgb(MARCH_EDGE)
  return m[2] - Math.max(m[0], m[1]) >= BLUE_MARGIN
}

// options: {cityTargets, formationSlots (first slot is the one-soldier Mạnh
//   Hoạch preset), recallForRally (default true: recall one gathering march
//   when all five are out)}
function createRallyWatcher (device, options) {
  const opts = options || {}
  const slots = (opts.formationSlots || []).map(n => {
    if (!FORMATION_SLOT_TAPS[n - 1]) throw new Error('formation slots must be 1-3')
    return FORMATION_SLOT_TAPS[n - 1]
  })

  function log (message, extra) {
    device.log(c.merge({ action: 'rally', why: message }, extra || {}))
  }
  function foreground () {
    return device.foreground() === c.VN_PACKAGE
  }
  // Tap only while the game is in front
  function tap (point) {
    if (!foreground()) return false
    device.tap(point[0], point[1])
    return true
  }
  function withFrame (fn) {
    const vision = device.capture()
    try {
      return fn(vision)
    } finally {
      vision.release()
    }
  }
  // On the list and not under the lost-connection dialog (the list title
  // still matches through its dim backdrop); off-list sends the watch through
  // recovery, which taps 'Thử lại'
  function onList (vision) {
    return vision.find({ template: WAR_TITLE, region: WAR_TITLE_REGION }) !== null && !recovery.disconnectShown(vision)
  }

  function openList () {
    if (withFrame(onList)) return true
    const reached = recovery.ensureCityScreen(device, { cityTargets: opts.cityTargets })
    if (!reached.ok) {
      log('no city: ' + reached.message)
      return false
    }
    const path = [ALLIANCE_TAP, WAR_TILE_TAP, ATTACK_TAB_TAP]
    for (let i = 0; i < path.length; i++) {
      if (!tap(path[i])) return false
      device.sleep(NAV_SETTLE_MS)
    }
    return withFrame(onList)
  }

  // War screen -> alliance menu -> city; the next task round re-checks the city
  function leaveList () {
    for (let i = 0; i < 2; i++) {
      if (!tap(BACK_ARROW_TAP)) return
      device.sleep(NAV_SETTLE_MS)
    }
  }

  function manhHoachSeen (vision) {
    if (vision.find({ template: MANH_HOACH_TITLE, region: MANH_HOACH_TITLE_REGION }) !== null) return true
    if (typeof vision.ocr !== 'function') return false
    const text = (vision.ocr(MANH_HOACH_TITLE_REGION) || [])
      .map(row => String(row && row.text ? row.text : ''))
      .join(' ')
    return /mạnh\s*hoạch|manh\s*hoach/i.test(text)
  }

  function formationSeen () {
    return withFrame(vision => ({
      formation: vision.find({ template: MARCH_BUTTON, region: MARCH_REGION }) !== null,
      ready: marchReady(vision),
      manhHoach: manhHoachSeen(vision)
    }))
  }

  function tryJoin (point) {
    if (!tap(point)) return false
    device.sleep(JOIN_SETTLE_MS)
    let seen = formationSeen()
    if (seen.formation) {
      // Mạnh Hoạch uses the verified one-soldier preset. Every other ally
      // rally uses the game's "Bình quân phân phối" troop ratio.
      const troopChoice = seen.manhHoach
        ? (slots[0] || FORMATION_SLOT_TAPS[0])
        : EVEN_DISTRIBUTION_TAP
      log('formation selected', { target: seen.manhHoach ? 'manh-hoach-one-soldier' : 'other-even-split' })
      if (!tap(troopChoice)) return false
      device.sleep(JOIN_SETTLE_MS)
      seen = formationSeen()
    }
    if (!seen.formation || !seen.ready) {
      // Rally detail page, or a formation with a gray Xuất chinh (every troop
      // is out): back to the list
      log(seen.formation ? 'formation-gray' : 'no-formation')
      tap(BACK_ARROW_TAP)
      device.sleep(JOIN_SETTLE_MS)
      return false
    }
    if (!tap(MARCH_TAP)) return false
    device.sleep(JOIN_SETTLE_MS)
    return true
  }

  // Leaves the rally list. Recalls the first gathering march; returns the
  // reason (logged) and always ends back on the city.
  function recallGatherMarch () {
    leaveList()
    const city = recovery.ensureCityScreen(device, { cityTargets: opts.cityTargets })
    if (!city.ok) return 'recall: no city'
    if (!tap(XUAT_THANH_TAP)) return 'recall: game not foreground'
    device.sleep(NAV_SETTLE_MS)
    const row = withFrame(vision => {
      for (var j = 0; j < MARCH_ROW_LABEL_YS.length; j++) {
        var labelY = MARCH_ROW_LABEL_YS[j]
        if (vision.find({ template: GATHER_ROW, region: [90, labelY - 35, 320, labelY + 35] }) !== null) return labelY
      }
    })
    let why
    if (row === null || row === undefined) {
      why = 'recall: no gathering march'
    } else {
      tap([MARCH_RECALL_X, row + MARCH_RECALL_DY])
      device.sleep(JOIN_SETTLE_MS)
      const asked = withFrame(vision => vision.find({ template: RECALL_CONFIRM, region: RECALL_CONFIRM_REGION }) !== null)
      if (asked) {
        tap(RECALL_CONFIRM_TAP)
        device.sleep(JOIN_SETTLE_MS)
        why = RECALLED
      } else {
        why = 'recall: no confirm dialog'
      }
    }
    tap(XUAT_THANH_TAP)
    device.sleep(NAV_SETTLE_MS)
    recovery.ensureCityScreen(device, { cityTargets: opts.cityTargets })
    return why
  }

  let recallAllowedAt = 0

  // Watch until slotEnd (epoch ms); {outcome, count: rallies joined}
  function run (slotEnd) {
    let joins = 0
    let recalled = 0
    let reopens = 0
    let cooldownUntil = 0
    if (!foreground()) return { outcome: 'stop: game not foreground', count: 0 }
    if (!openList()) return { outcome: 'stop: rally list not reached', count: 0 }
    log('watching')
    let outcome = 'stop: time slot'
    while (device.now() < slotEnd) {
      if (device.stopRequested()) {
        outcome = 'stop: stop requested'
        break
      }
      if (!foreground()) return { outcome: 'stop: game not foreground', count: joins, recalled: recalled }
      let seen = withFrame(vision => onList(vision) ? { point: greenJoinButton(vision) } : null)
      if (seen === null) {
        reopens++
        if (reopens > MAX_REOPEN) {
          outcome = 'stop: lost the rally list'
          break
        }
        // Keep the screen that pulled the watch off the list (diagnostics)
        let shot = device.shot ? device.shot('rally-off-list') : null
        log('off-list', shot ? { shot: shot } : null)
        if (!openList()) {
          outcome = 'stop: rally list not reached'
          break
        }
        continue
      }
      if (seen.point && device.now() >= cooldownUntil) {
        if (tryJoin(seen.point)) {
          joins++
          log(`joined rally #${joins}`, { x: seen.point[0], y: seen.point[1] })
        } else {
          cooldownUntil = device.now() + FAILED_JOIN_COOLDOWN_MS
          log('join found no formation, cooling down', { x: seen.point[0], y: seen.point[1] })
          if (opts.recallForRally !== false && device.now() >= recallAllowedAt) {
            recallAllowedAt = device.now() + RECALL_COOLDOWN_MS
            let why = recallGatherMarch()
            if (why === RECALLED) recalled++
            log(why)
            if (!openList()) {
              outcome = 'stop: rally list not reached'
              break
            }
          }
        }
        continue
      }
      device.sleep(POLL_MS)
    }
    leaveList()
    log(`${outcome}, ${joins} joined`)
    return { outcome: outcome, count: joins, recalled: recalled }
  }

  return { run: run }
}

module.exports = {
  JOIN_COLUMN: JOIN_COLUMN,
  MARCH_EDGE: MARCH_EDGE,
  MARCH_TAP: MARCH_TAP,
  BACK_ARROW_TAP: BACK_ARROW_TAP,
  EVEN_DISTRIBUTION_TAP: EVEN_DISTRIBUTION_TAP,
  FORMATION_SLOT_TAPS: FORMATION_SLOT_TAPS,
  FAILED_JOIN_COOLDOWN_MS: FAILED_JOIN_COOLDOWN_MS,
  greenJoinButton: greenJoinButton,
  marchReady: marchReady,
  createRallyWatcher: createRallyWatcher,
  templates: [WAR_TITLE, JOIN_BUTTON, MARCH_BUTTON, MANH_HOACH_TITLE, GATHER_ROW, RECALL_CONFIRM]
}
