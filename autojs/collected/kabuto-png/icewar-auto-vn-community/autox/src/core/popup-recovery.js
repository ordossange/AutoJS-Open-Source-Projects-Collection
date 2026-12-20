'use strict'
// Port of tools/popup_closer.py: bring the game back to the city screen.
//
// Recovery alternates two safe moves, checking the city after each: a tap on
// the top snow strip (closes building sheets, holds no button) and one system
// Back (leaves back-arrow screens). If every safe move leaves the same broken
// frame, foregrounding the game once forces its activity to redraw before
// recovery fails closed.
//
// Overlays that can sit on top of the city are handled before the city check
// on every step: 'Kết nối game thất bại' (lost connection) gets 'Thử lại',
// after which the game reloads and logs back in by itself (no credentials),
// then usually greets with 'Chào mừng về nhà!', whose 'Nhận' claims the free
// offline income.
//
// Two more screens get their own way out instead of the alternating moves:
// the 'Nhắc nhở' exit prompt that Back raises on the city is cancelled, and
// the alliance war screen (rally list, left open when the rally watch is
// interrupted) ignores Back, so its bottom-left arrow is tapped. Other menu
// screens with the same bottom-left arrow ('Đồng minh', 'Công nghệ đồng minh',
// 'Danh sách võ tướng') ignore Back too: that arrow is tapped wherever its
// template shows. On the world map (corner reads 'Thành Trấn') the corner
// button returns to the city.
// Unlike the Python tool, every tap/Back here first checks the game is in
// front (contract: never act outside the game).
//
// The Travellet VN login dialog (account logged out: Guest/Facebook/Google)
// is never touched, as 'Guest' would make a new account: recovery throws an
// error marked loggedOut, which ends the run without tapping the dialog.

const c = require('./js-compat.js')

const MAX_RECOVERY_STEPS = 6
const RECOVERY_SETTLE_MS = 2500
const RELAUNCH_SETTLE_MS = 5000
const WORLD_SETTLE_MS = 3000
const TOP_STRIP_TAP = [535, 46]
const EXIT_PROMPT_REGION = [200, 1060, 880, 1220]
const EXIT_PROMPT_OCR_REGION = [100, 780, 980, 1300]
const EXIT_CANCEL_TAP = [288, 1477]
const EXIT_CANCEL_REGION = [40, 1390, 520, 1540]
const EXIT_CONFIRM_REGION = [540, 1390, 1040, 1540]
const CORNER_REGION = [820, 2280, 1080, 2400]
const WORLD_TO_CITY_TAP = [980, 2340]
const WAR_TITLE = 'alliance-war-title.png'
const WAR_TITLE_REGION = [200, 0, 880, 120]
const WAR_BACK_ARROW_TAP = [147, 2300]
// Chat can ignore Android Back and its bottom-left arrow does not match the
// generic menu-arrow template reliably.
const CHAT_TITLE = 'chat-title.png'
const CHAT_TITLE_REGION = [200, 0, 880, 120]
const CHAT_BACK_ARROW_TAP = [100, 2300]
// Season screens ignore Android Back but expose the standard bottom-left arrow.
const MUA_GIAI_TITLE = 'mua-giai-title.png'
const MUA_GIAI_TITLE_REGION = [150, 80, 850, 240]
const MUA_GIAI_BACK_TAP = [100, 2290]
// Diễn võ trường's challenge list is a modal that ignores Android Back.
// OCR its unique title, then use the modal's own top-right close button.
const ARENA_POPUP_OCR_REGION = [100, 400, 980, 650]
const ARENA_CLOSE_TAP = [1000, 500]
const ARENA_TITLE = 'arena-ranking-title.png'
const ARENA_TITLE_REGION = [250, 80, 830, 270]
const ARENA_TITLE_OCR_REGION = [100, 100, 980, 350]
const ARENA_BACK_TAP = [100, 2300]
// Bottom-left back arrow of menu screens; 0.96-0.995 on those screens,
// <= 0.52 on the city and other frames (26/10 recovery shots)
const BACK_ARROW = 'recruit-back-arrow.png'
const BACK_ARROW_REGION = [0, 2200, 400, 2400]
// The profile's arrow is never tapped (falls through to 'Thảo Phạt'); Back closes it
const PROFILE_TITLE = 'profile-chien-luc.png'
const PROFILE_TITLE_REGION = [560, 1260, 1000, 1430]
// Travellet VN logo on the login dialog; 1.0 on it, <= 0.27 on 38 other frames
const LOGIN_LOGO = 'travellet-login-logo.png'
const LOGIN_LOGO_REGION = [200, 740, 880, 960]
const LOGGED_OUT_MESSAGE = 'Travellet VN login screen: account logged out'
// Lost-connection dialog: its message line (the title 'Nhắc nhở' is shared
// with the exit prompt); 1.0 on the dialog, <= 0.44 on 900 other frames
const CONNECT_FAILED = 'connect-failed-text.png'
const CONNECT_FAILED_REGION = [60, 1100, 1020, 1260]
const CONNECT_RETRY_TAP = [539, 1457]
const RECONNECT_SETTLE_MS = 20 * 1000
const WELCOME_TITLE = 'welcome-home-title.png'
const WELCOME_REGION = [100, 450, 980, 850]
const WELCOME_CLAIM_TAP = [539, 1737]
// 'Xác thực tên thật' real-name form - use OCR to find title and calculate X position
// The X button is at the right edge of the title bar, same y-level as the title text
const REALNAME_OCR_REGION = [0, 600, 1080, 900]
const REALNAME_X_OFFSET = 350 // X button is ~350px right of title center
let realnameClosePoint = null // dynamic tap position from OCR

function inGame (device) {
  return device.foreground() === c.VN_PACKAGE
}

// cityTargets: config/observe-targets.json targets as {template (file name),
// region, threshold, required}; all required found = city (Python fallback)
function cityShown (vision, cityTargets) {
  if (vision.find({ template: 'xuat-thanh-label.png', region: CORNER_REGION }) !== null) return true
  const required = (cityTargets || []).filter(t => t.required !== false)
  if (!required.length) return false
  return required.every(t => vision.find({ template: t.template, region: t.region, threshold: t.threshold }) !== null)
}

// True on the city; from the world map tap the corner button first
function onCity (device, actionMode, cityTargets) {
  let vision = device.capture()
  try {
    if (actionMode && vision.find({ template: 'thanh-tran-label.png', region: CORNER_REGION }) !== null) {
      if (!inGame(device)) return false
      device.tap(WORLD_TO_CITY_TAP[0], WORLD_TO_CITY_TAP[1])
      device.sleep(WORLD_SETTLE_MS)
      vision.release()
      vision = device.capture()
    }
    return cityShown(vision, cityTargets)
  } finally {
    vision.release()
  }
}

// 'disconnect' | 'welcome' | 'realname' | null: overlays that may cover the city
function overlayShown (device) {
  const vision = device.capture()
  try {
    if (vision.find({ template: CONNECT_FAILED, region: CONNECT_FAILED_REGION }) !== null) return 'disconnect'
    if (vision.find({ template: WELCOME_TITLE, region: WELCOME_REGION }) !== null) return 'welcome'
    // OCR-based detection for real-name form
    if (typeof vision.ocr === 'function') {
      const ocrResults = vision.ocr(REALNAME_OCR_REGION)
      if (ocrResults && ocrResults.some(r => r.text && r.text.includes('thực tên'))) {
        const match = ocrResults.find(r => r.text && r.text.includes('thực tên'))
        if (match && match.bounds) {
          // X button is at the right edge of the title bar
          const titleCenterX = (match.bounds[0] + match.bounds[2]) / 2
          const titleCenterY = (match.bounds[1] + match.bounds[3]) / 2
          realnameClosePoint = [Math.round(titleCenterX + REALNAME_X_OFFSET), Math.round(titleCenterY)]
          return 'realname'
        }
      }
    }
    return null
  } finally {
    vision.release()
  }
}

// Lost-connection dialog shown (rally watch checks it on every poll)
function disconnectShown (vision) {
  return vision.find({ template: CONNECT_FAILED, region: CONNECT_FAILED_REGION }) !== null
}

// Throws the loggedOut error when the Travellet VN login dialog shows
function checkLoggedIn (device) {
  const vision = device.capture()
  let shown
  try {
    shown = vision.find({ template: LOGIN_LOGO, region: LOGIN_LOGO_REGION }) !== null
  } finally {
    vision.release()
  }
  if (!shown) return
  if (device.shot) device.shot('logged-out')
  const err = new Error(LOGGED_OUT_MESSAGE)
  err.loggedOut = true
  throw err
}

function exitPromptShown (vision) {
  if (vision.find({ template: 'exit-game-prompt.png', region: EXIT_PROMPT_REGION }) !== null) return true
  const cancel = vision.meanRgb(EXIT_CANCEL_REGION)
  const confirm = vision.meanRgb(EXIT_CONFIRM_REGION)
  if (cancel[0] - Math.max(cancel[1], cancel[2]) >= 50 &&
      confirm[2] - Math.max(confirm[0], confirm[1]) >= 30) return true
  if (typeof vision.ocr !== 'function') return false
  const rows = vision.ocr(EXIT_PROMPT_OCR_REGION) || []
  return rows.some(function (row) {
    const text = String(row && row.text ? row.text : '').toLowerCase()
    return /vuốt lần nữa|thoát trò chơi|vuot lan nua|thoat tro choi/.test(text)
  })
}

function arenaPopupShown (vision) {
  if (typeof vision.ocr !== 'function') return false
  const rows = vision.ocr(ARENA_POPUP_OCR_REGION) || []
  return rows.some(function (row) {
    const text = String(row && row.text ? row.text : '').toLowerCase()
    return /bảng\s*tỉ\s*thí|bang\s*ti\s*thi/.test(text)
  })
}

function arenaScreenShown (vision) {
  if (typeof vision.ocr !== 'function') return false
  const rows = vision.ocr(ARENA_TITLE_OCR_REGION) || []
  return rows.some(function (row) {
    const text = String(row && row.text ? row.text : '').toLowerCase()
    return /diễn\s*võ\s*trường|dien\s*vo\s*truong/.test(text)
  })
}

// {kind: 'exit-prompt' | 'war' | 'chat' | 'mua-giai' | 'arena-popup' |
// 'arena-screen' | 'arrow', point?} | null: screens Back cannot leave.
function stuckScreen (device) {
  const vision = device.capture()
  try {
    if (exitPromptShown(vision)) return { kind: 'exit-prompt' }
    if (vision.find({ template: WAR_TITLE, region: WAR_TITLE_REGION }) !== null) return { kind: 'war' }
    if (vision.find({ template: CHAT_TITLE, region: CHAT_TITLE_REGION }) !== null) return { kind: 'chat' }
    if (vision.find({ template: MUA_GIAI_TITLE, region: MUA_GIAI_TITLE_REGION }) !== null) return { kind: 'mua-giai' }
    if (arenaPopupShown(vision)) return { kind: 'arena-popup' }
    if (vision.find({ template: ARENA_TITLE, region: ARENA_TITLE_REGION }) !== null || arenaScreenShown(vision)) {
      return { kind: 'arena-screen' }
    }
    const arrow = vision.find({ template: BACK_ARROW, region: BACK_ARROW_REGION })
    // profile (its arrow is never tapped) or no arrow: the alternating moves
    if (arrow === null || vision.find({ template: PROFILE_TITLE, region: PROFILE_TITLE_REGION }) !== null) return null
    return { kind: 'arrow', point: [Math.round((arrow[0] + arrow[2]) / 2), Math.round((arrow[1] + arrow[3]) / 2)] }
  } finally {
    vision.release()
  }
}

// options: {actionMode (default true), cityTargets}. Returns {ok, message}.
function ensureCityScreen (device, options) {
  const opts = options || {}
  const actionMode = c.get(opts, 'actionMode', true)
  let lastStuck = null
  for (let step = 0; step <= MAX_RECOVERY_STEPS; step++) {
    let overlay = actionMode && step < MAX_RECOVERY_STEPS ? overlayShown(device) : null
    if (overlay !== null) {
      if (!inGame(device)) return { ok: false, message: 'game not foreground during recovery' }
      let point = overlay === 'disconnect' ? CONNECT_RETRY_TAP : overlay === 'realname' ? (realnameClosePoint || [1030, 730]) : WELCOME_CLAIM_TAP
      device.tap(point[0], point[1])
      device.log({ action: 'recover', step: step, overlay: overlay, tap: point })
      device.sleep(overlay === 'disconnect' ? RECONNECT_SETTLE_MS : RECOVERY_SETTLE_MS)
      continue
    }
    if (onCity(device, actionMode, opts.cityTargets)) {
      return { ok: true, message: `On city screen after ${step} recovery steps` }
    }
    if (!actionMode || step === MAX_RECOVERY_STEPS) break
    if (!inGame(device)) return { ok: false, message: 'game not foreground during recovery' }
    checkLoggedIn(device)
    // Still off the city after three moves: keep that screen (diagnostics)
    let shot = step === 3 && device.shot ? device.shot('recover-deep') : null
    let stuck = stuckScreen(device)
    lastStuck = stuck && stuck.kind
    if (lastStuck === 'exit-prompt') {
      device.tap(EXIT_CANCEL_TAP[0], EXIT_CANCEL_TAP[1])
    } else if (lastStuck === 'war') {
      device.tap(WAR_BACK_ARROW_TAP[0], WAR_BACK_ARROW_TAP[1])
    } else if (lastStuck === 'chat') {
      device.tap(CHAT_BACK_ARROW_TAP[0], CHAT_BACK_ARROW_TAP[1])
    } else if (lastStuck === 'mua-giai') {
      device.tap(MUA_GIAI_BACK_TAP[0], MUA_GIAI_BACK_TAP[1])
    } else if (lastStuck === 'arena-popup') {
      device.tap(ARENA_CLOSE_TAP[0], ARENA_CLOSE_TAP[1])
    } else if (lastStuck === 'arena-screen') {
      device.tap(ARENA_BACK_TAP[0], ARENA_BACK_TAP[1])
    } else if (lastStuck === 'arrow') {
      device.tap(stuck.point[0], stuck.point[1])
    } else if (step % 2 === 0) {
      device.tap(TOP_STRIP_TAP[0], TOP_STRIP_TAP[1])
    } else {
      device.back()
    }
    device.log(shot ? { action: 'recover', step: step, shot: shot } : { action: 'recover', step: step })
    device.sleep(RECOVERY_SETTLE_MS)
  }
  if (actionMode && typeof device.launch === 'function') {
    checkLoggedIn(device)
    device.log({ action: 'recover', step: 'relaunch', why: 'safe moves exhausted' })
    device.launch()
    device.sleep(RELAUNCH_SETTLE_MS)
    if (!inGame(device)) return { ok: false, message: 'game not foreground after recovery relaunch' }
    checkLoggedIn(device)
    if (onCity(device, true, opts.cityTargets)) {
      return { ok: true, message: `On city screen after ${MAX_RECOVERY_STEPS} recovery steps and safe relaunch` }
    }
  }
  return {
    ok: false,
    message: `Not on city screen after ${actionMode ? MAX_RECOVERY_STEPS : 0} recovery steps`
  }
}

module.exports = {
  MAX_RECOVERY_STEPS: MAX_RECOVERY_STEPS,
  TOP_STRIP_TAP: TOP_STRIP_TAP,
  EXIT_CANCEL_TAP: EXIT_CANCEL_TAP,
  WAR_BACK_ARROW_TAP: WAR_BACK_ARROW_TAP,
  CHAT_BACK_ARROW_TAP: CHAT_BACK_ARROW_TAP,
  MUA_GIAI_BACK_TAP: MUA_GIAI_BACK_TAP,
  ARENA_CLOSE_TAP: ARENA_CLOSE_TAP,
  ARENA_BACK_TAP: ARENA_BACK_TAP,
  CONNECT_RETRY_TAP: CONNECT_RETRY_TAP,
  WELCOME_CLAIM_TAP: WELCOME_CLAIM_TAP,
  CORNER_REGION: CORNER_REGION,
  ensureCityScreen: ensureCityScreen,
  cityShown: cityShown,
  disconnectShown: disconnectShown,
  templates: ['xuat-thanh-label.png', 'thanh-tran-label.png', 'exit-game-prompt.png', WAR_TITLE, CHAT_TITLE, MUA_GIAI_TITLE, ARENA_TITLE, CONNECT_FAILED, WELCOME_TITLE, BACK_ARROW, PROFILE_TITLE, LOGIN_LOGO]
}
