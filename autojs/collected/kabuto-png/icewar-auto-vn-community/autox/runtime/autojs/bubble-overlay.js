'use strict'
// Floating bubble: the bot's control while the game is in front. A small
// circle (grey idle, green running with the done count, red after a run that
// failed or was refused) that drags anywhere and remembers where it was left;
// a tap opens a compact panel next to it with the state, BẮT ĐẦU / DỪNG,
// MỞ APP (the full control screen) and ✕. The default spot is the proven
// safe corner: 38x38 dp (100x100 px at 420 dpi) flush right under the status
// bar, screen box x 980-1080, y 137-237. No task taps there and no matching
// region reaches it (they end at x 980 or start at y 300): the overlay shows
// up in screenshots and blocks taps under it, so the bubble belongs there
// while the bot runs. The panel closes after RUN_PANEL_MS in a run, and
// before every bot gesture. Everything but clearForGesture runs on the UI
// thread.

const BUBBLE_DP = 38
const PANEL_W_DP = 220
const SETTINGS_W_DP = 280
// Panel height is only known after layout; this estimate keeps it on screen
const PANEL_H_DP = 130
const SETTINGS_H_DP = 320
const GAP_DP = 4
// Less movement than this between down and up is a tap, not a drag
const TOUCH_SLOP_PX = 10
// A tap on the bubble first reaches the open panel as an outside touch
// (which closes it): the tap that follows within this time must not reopen it
const OUTSIDE_GRACE_MS = 400
const RUN_PANEL_MS = 8000
const GESTURE_SETTLE_MS = 100
const POS_KEY = 'bubble_pos'

// hooks: {colors (main.js palette), storage, write(line), start(), stop(),
//   status() -> {running, failed, ok, fail, rally, endsAt}}
function createBubble (hooks) {
  const C = hooks.colors
  const res = context.getResources()
  const metrics = res.getDisplayMetrics()
  const statusBarId = res.getIdentifier('status_bar_height', 'dimen', 'android')
  // Window y 0 is right under the status bar
  const area = {
    w: device.width || metrics.widthPixels,
    h: (device.height || metrics.heightPixels) - (statusBarId > 0 ? res.getDimensionPixelSize(statusBarId) : 0)
  }
  const size = dp(BUBBLE_DP)
  let win = null
  let panel = null
  let settingsPanel = null
  let pos = null
  let drag = null
  let panelTimer = null
  let outsideAt = 0
  let shownLabel = ''
  let shownColor = ''

  function dp (n) {
    return Math.round(n * metrics.density)
  }

  function color (hex) {
    return android.graphics.Color.parseColor(hex)
  }

  function clamp (x, y, w, h) {
    return {
      x: Math.max(0, Math.min(area.w - w, Math.round(x))),
      y: Math.max(0, Math.min(area.h - h, Math.round(y)))
    }
  }

  function hhmm (time) {
    const d = new Date(time)
    return d.getHours() + ':' + (d.getMinutes() < 10 ? '0' : '') + d.getMinutes()
  }

  function bubbleXml () {
    return `<card id="bBody" w="${BUBBLE_DP}dp" h="${BUBBLE_DP}dp" cardCornerRadius="${BUBBLE_DP / 2}dp" ` +
      `cardElevation="0dp" cardBackgroundColor="${C.idle}"><text id="bLabel" text="▶" gravity="center" ` +
      `textSize="14sp" textStyle="bold" textColor="${C.text}" w="*" h="*"/></card>`
  }

  function panelButton (id, text, bg) {
    return `<card id="${id}" layout_weight="1" h="40dp" margin="3 0" cardCornerRadius="10dp" cardElevation="0dp" ` +
      `cardBackgroundColor="${bg}" foreground="?selectableItemBackground"><text text="${text}" gravity="center" ` +
      `textSize="13sp" textStyle="bold" textColor="${C.onAccent}"/></card>`
  }

  // Ids must not shadow JsRawWindow members (close, setSize, ...): the floaty
  // proxy looks those up before the views
  function panelXml () {
    return `<card id="pRoot" w="${PANEL_W_DP}dp" cardCornerRadius="16dp" cardElevation="0dp" cardBackgroundColor="${C.surface}">` +
      '<vertical padding="14 6 8 12">' +
      '<horizontal gravity="center_vertical">' +
      `<text id="pState" layout_weight="1" textSize="15sp" textStyle="bold" textColor="${C.text}"/>` +
      `<text id="pSettings" text="⚙" w="40dp" h="40dp" gravity="center" textSize="18sp" textColor="${C.muted}"/>` +
      `<text id="pClose" text="✕" w="40dp" h="40dp" gravity="center" textSize="16sp" textColor="${C.muted}"/>` +
      '</horizontal>' +
      `<text id="pCounts" textSize="12sp" textColor="${C.muted}"/>` +
      '<horizontal marginTop="10" marginRight="6">' +
      panelButton('pStart', 'BẮT ĐẦU', C.ok) + panelButton('pStop', 'DỪNG', C.fail) + panelButton('pOpen', 'MỞ APP', C.primary) +
      '</horizontal></vertical></card>'
  }

  function settingsRow (label, desc, id, type) {
    const input = type === 'switch'
      ? `<Switch id="${id}" w="50dp" h="30dp" checked="false"/>`
      : `<edittext id="${id}" w="60dp" h="36dp" inputType="number" textSize="14sp" textColor="${C.text}" gravity="center" padding="4"/>`
    return `<horizontal gravity="center_vertical" padding="0 8"><vertical layout_weight="1">` +
      `<text text="${label}" textSize="14sp" textColor="${C.text}"/>` +
      `<text text="${desc}" textSize="11sp" textColor="${C.muted}"/></vertical>${input}</horizontal>`
  }

  function settingsXml () {
    return `<card id="sRoot" w="${SETTINGS_W_DP}dp" cardCornerRadius="16dp" cardElevation="0dp" cardBackgroundColor="${C.surface}">` +
      '<vertical padding="16 12">' +
      '<horizontal gravity="center_vertical" marginBottom="12">' +
      `<text text="CÀI ĐẶT" layout_weight="1" textSize="16sp" textStyle="bold" textColor="${C.accent}"/>` +
      `<text id="sClose" text="✕" w="36dp" h="36dp" gravity="center" textSize="16sp" textColor="${C.muted}"/>` +
      '</horizontal>' +
      settingsRow('Số giờ chạy', 'Hết giờ bot tự dừng', 'sHours', 'number') +
      settingsRow('Canh rally', 'Tự vào rally của bang', 'sRally', 'switch') +
      settingsRow('Thử lại (phút)', 'Chờ trước khi chạy lại việc lỗi', 'sRetry', 'number') +
      settingsRow('Giảm sáng + khoá', 'Khi chạy', 'sLock', 'switch') +
      '<horizontal marginTop="16">' +
      panelButton('sSave', 'LƯU', C.ok) +
      '</horizontal></vertical></card>'
  }

  function look (st) {
    if (st.running) return { label: String(st.ok), color: C.ok }
    return { label: '▶', color: st.failed ? C.fail : C.idle }
  }

  function fillPanel (st) {
    const GONE = android.view.View.GONE
    const VISIBLE = android.view.View.VISIBLE
    panel.pState.setText(st.running ? 'Đang chạy' + (st.endsAt ? ' · đến ' + hhmm(st.endsAt) : '')
      : 'Đang nghỉ' + (st.failed ? ' · lần trước lỗi' : ''))
    panel.pCounts.setText('Xong ' + st.ok + ' · lỗi ' + st.fail + ' · rally ' + st.rally)
    panel.pStart.setVisibility(st.running ? GONE : VISIBLE)
    panel.pStop.setVisibility(st.running ? VISIBLE : GONE)
  }

  // Label and colour only when they change: refresh() runs on every log line
  function update () {
    if (!win) return
    const st = hooks.status()
    const l = look(st)
    if (l.label !== shownLabel) {
      win.bLabel.setText(l.label)
      shownLabel = l.label
    }
    if (l.color !== shownColor) {
      win.bBody.setCardBackgroundColor(color(l.color))
      shownColor = l.color
    }
    if (!panel) return
    fillPanel(st)
    // The panel covers the game the bot is reading: never left open in a run
    if (st.running && panelTimer == null) panelTimer = setTimeout(collapse, RUN_PANEL_MS)
    if (!st.running) stopPanelTimer()
  }

  // AutoX's clearTimeout throws without a timer id (test/screen-guard.test.js)
  function stopPanelTimer () {
    if (panelTimer == null) return
    clearTimeout(panelTimer)
    panelTimer = null
  }

  function collapse () {
    stopPanelTimer()
    if (panel) panel.close()
    panel = null
  }

  // Bot thread, before each tap or swipe: an open panel would take the
  // bot's tap (its buttons included). close() is posted, hence the settle.
  function clearForGesture () {
    if (!panel) return
    ui.run(collapse)
    sleep(GESTURE_SETTLE_MS)
  }

  function closeSettings () {
    if (settingsPanel) settingsPanel.close()
    settingsPanel = null
  }

  function openSettings () {
    if (settingsPanel) return
    closeSettings()
    collapse()
    const w = dp(SETTINGS_W_DP)
    const h = dp(SETTINGS_H_DP)
    const p = clamp((area.w - w) / 2, (area.h - h) / 2, w, h)
    settingsPanel = floaty.rawWindow(settingsXml())
    settingsPanel.setPosition(p.x, p.y)
    // Load current settings
    const cfg = hooks.getConfig ? hooks.getConfig() : {}
    if (cfg.hours !== undefined) settingsPanel.sHours.setText(String(cfg.hours))
    if (cfg.rally_watch !== undefined) settingsPanel.sRally.setChecked(Boolean(cfg.rally_watch))
    if (cfg.retry_min !== undefined) settingsPanel.sRetry.setText(String(cfg.retry_min))
    if (cfg.lock !== undefined) settingsPanel.sLock.setChecked(Boolean(cfg.lock))
    settingsPanel.sClose.on('click', closeSettings)
    settingsPanel.sSave.on('click', () => {
      const newCfg = {
        hours: parseFloat(settingsPanel.sHours.getText()) || 2,
        rally_watch: settingsPanel.sRally.isChecked(),
        retry_min: parseInt(settingsPanel.sRetry.getText()) || 20,
        lock: settingsPanel.sLock.isChecked()
      }
      if (hooks.setConfig) hooks.setConfig(newCfg)
      closeSettings()
    })
  }

  // Close the panel on a touch anywhere else. AutoX has no setter for this
  // flag, but the floaty's root view carries its WindowManager.LayoutParams
  // (the same object AutoX keeps, so later moves keep the flag); posted so it
  // runs once the window is attached. Without it ✕ / a bubble tap still close.
  function watchOutside (content) {
    const LP = android.view.WindowManager.LayoutParams
    content.post(new java.lang.Runnable({
      run: function () {
        try {
          const root = content.getRootView()
          const lp = root.getLayoutParams()
          if (!(lp instanceof LP)) return
          lp.flags |= LP.FLAG_WATCH_OUTSIDE_TOUCH
          context.getSystemService(android.content.Context.WINDOW_SERVICE).updateViewLayout(root, lp)
          root.setOnTouchListener(new android.view.View.OnTouchListener({
            onTouch: function (v, event) {
              if (event.getActionMasked() !== android.view.MotionEvent.ACTION_OUTSIDE) return false
              outsideAt = Date.now()
              collapse()
              return true
            }
          }))
        } catch (err) {
          hooks.write('bubble: outside touch unavailable: ' + err)
        }
      }
    }))
  }

  function expand () {
    if (panel || !win) return
    const w = dp(PANEL_W_DP)
    // Open towards the middle of the screen
    const x = pos.x + size / 2 > area.w / 2 ? pos.x - w - dp(GAP_DP) : pos.x + size + dp(GAP_DP)
    const p = clamp(x, pos.y, w, dp(PANEL_H_DP))
    panel = floaty.rawWindow(panelXml())
    panel.setPosition(p.x, p.y)
    panel.pStart.on('click', () => {
      collapse()
      hooks.start()
    })
    panel.pStop.on('click', () => hooks.stop())
    panel.pOpen.on('click', () => {
      collapse()
      showApp()
    })
    panel.pSettings.on('click', openSettings)
    panel.pClose.on('click', collapse)
    watchOutside(panel.pRoot)
    update()
  }

  function tap () {
    if (Date.now() - outsideAt < OUTSIDE_GRACE_MS) return
    if (panel) collapse()
    else expand()
  }

  function moveTo (x, y) {
    pos = clamp(x, y, size, size)
    win.setPosition(pos.x, pos.y)
  }

  // Drag moves the bubble (and closes the panel); a short touch is a tap
  function onTouch (view, event) {
    const ME = android.view.MotionEvent
    const action = event.getActionMasked()
    if (action === ME.ACTION_DOWN) {
      drag = { rawX: event.getRawX(), rawY: event.getRawY(), x: pos.x, y: pos.y, moved: false }
    } else if (action === ME.ACTION_MOVE && drag) {
      const dx = event.getRawX() - drag.rawX
      const dy = event.getRawY() - drag.rawY
      if (!drag.moved && Math.max(Math.abs(dx), Math.abs(dy)) < TOUCH_SLOP_PX) return true
      if (!drag.moved) collapse()
      drag.moved = true
      moveTo(drag.x + dx, drag.y + dy)
    } else if (action === ME.ACTION_UP && drag) {
      if (drag.moved) hooks.storage.put(POS_KEY, pos)
      else tap()
      drag = null
    } else if (action === ME.ACTION_CANCEL) {
      drag = null
    }
    return true
  }

  // False without the overlay permission (rawWindow would block until granted)
  function show () {
    if (win) return true
    if (typeof floaty.checkPermission === 'function' && !floaty.checkPermission()) return false
    const saved = hooks.storage.get(POS_KEY, null)
    pos = saved && isFinite(saved.x) && isFinite(saved.y)
      ? clamp(saved.x, saved.y, size, size)
      : clamp(area.w - size, 0, size, size)
    win = floaty.rawWindow(bubbleXml())
    win.setSize(size, size)
    win.setPosition(pos.x, pos.y)
    win.bBody.setOnTouchListener(onTouch)
    shownLabel = ''
    shownColor = ''
    update()
    return true
  }

  // MỞ APP: bring this script's own control screen (its ScriptExecuteActivity,
  // the `activity` global of a "ui" script) to the front. moveTaskToFront needs
  // REORDER_TASKS, which AutoX declares; the overlay permission exempts it from
  // Android 10+ background-start limits. A plain ScriptExecuteActivity intent
  // is no use (without the execution id a new one only toasts and closes), so
  // the fallback just reorders the existing instance (REORDER_TO_FRONT).
  function showApp () {
    const Intent = android.content.Intent
    try {
      context.getSystemService(android.content.Context.ACTIVITY_SERVICE).moveTaskToFront(activity.getTaskId(), 0)
      return
    } catch (err) {
      hooks.write('bubble: moveTaskToFront failed: ' + err)
    }
    try {
      const intent = new Intent(context, activity.getClass())
      intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
      context.startActivity(intent)
    } catch (err) {
      toast('Không mở được màn hình bot: ' + err)
    }
  }

  // Bubble start: hand the screen to the game when it is installed, else
  // just send the control screen behind (MỞ APP brings it back)
  function hideApp (gamePackage) {
    try {
      if (context.getPackageManager().getLaunchIntentForPackage(gamePackage) && app.launch(gamePackage)) return
    } catch (err) {
      hooks.write('bubble: game launch failed: ' + err)
    }
    activity.moveTaskToBack(true)
  }

  return { show: show, update: update, shown: () => Boolean(win), hideApp: hideApp, clearForGesture: clearForGesture }
}

module.exports = { createBubble: createBubble }
