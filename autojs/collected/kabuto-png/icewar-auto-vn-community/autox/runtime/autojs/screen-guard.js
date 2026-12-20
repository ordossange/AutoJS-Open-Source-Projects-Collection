'use strict'
// Dim + touch lock while the bot runs, so a phone left in a pocket or on a
// table cannot misclick. Dimming lowers the backlight (system brightness),
// never draws a dark layer: screenshots would darken too and break template
// matching. The lock is a fully transparent full-screen overlay that eats the
// user's touches; the bot's own gestures go through `pass`, which makes the
// overlay untouchable for the gesture only. Holding a finger HOLD_MS anywhere
// unlocks; a touch shows a hint for HINT_MS, then it hides again so it never
// lands in a screenshot for long.

const HOLD_MS = 2000
const HINT_MS = 3000
const TOGGLE_SETTLE_MS = 80
const MIN_BRIGHTNESS = 1

// hooks: {write(line), onUnlock()}
function createGuard (hooks) {
  let win = null
  let saved = null
  let holdTimer = null
  let hintTimer = null

  function dim () {
    try {
      saved = { mode: device.getBrightnessMode(), level: device.getBrightness() }
      device.setBrightnessMode(0)
      device.setBrightness(MIN_BRIGHTNESS)
    } catch (err) {
      saved = null
      hooks.write('Không giảm sáng được (cần quyền sửa cài đặt hệ thống): ' + err)
    }
  }

  function restore () {
    if (!saved) return
    try {
      device.setBrightness(saved.level)
      device.setBrightnessMode(saved.mode)
    } catch (err) {
      hooks.write('Không trả lại độ sáng được: ' + err)
    }
    saved = null
  }

  function clearTimers () {
    if (holdTimer != null) clearTimeout(holdTimer)
    if (hintTimer != null) clearTimeout(hintTimer)
    holdTimer = null
    hintTimer = null
  }

  // UI thread
  function onTouch (view, event) {
    const action = event.getActionMasked()
    if (action === android.view.MotionEvent.ACTION_DOWN) {
      clearTimers()
      win.hint.setAlpha(1)
      holdTimer = setTimeout(() => {
        unlock()
        hooks.onUnlock()
      }, HOLD_MS)
    } else if (action === android.view.MotionEvent.ACTION_UP || action === android.view.MotionEvent.ACTION_CANCEL) {
      if (holdTimer != null) clearTimeout(holdTimer)
      holdTimer = null
      hintTimer = setTimeout(() => {
        if (win) win.hint.setAlpha(0)
      }, HINT_MS)
    }
    return true
  }

  // UI thread
  function lock () {
    if (win) return
    dim()
    win = floaty.rawWindow('<frame id="root" bg="#00000000">' +
      '<text id="hint" text="🔒 Bot đang chạy · giữ 2 giây để mở khoá" layout_gravity="center" ' +
      'padding="16 10" bg="#CC0F172A" textColor="#F8FAFC" textSize="15sp"/></frame>')
    win.setSize(-1, -1)
    win.setTouchable(true)
    win.hint.setAlpha(0)
    win.root.setOnTouchListener(onTouch)
  }

  // UI thread
  function unlock () {
    clearTimers()
    if (win) win.close()
    win = null
    restore()
  }

  // Bot thread: run one gesture with the overlay letting touches through
  function pass (fn) {
    const w = win
    if (!w) return fn()
    w.setTouchable(false)
    sleep(TOGGLE_SETTLE_MS)
    try {
      return fn()
    } finally {
      if (win === w) w.setTouchable(true)
    }
  }

  return { lock: lock, unlock: unlock, pass: pass, locked: () => Boolean(win) }
}

module.exports = { createGuard: createGuard }
