"ui";
'use strict'
// On-phone entry: dark control screen in Vietnamese. Header with a run-state
// pill and three live tiles (time left, rallies joined, tasks done/failed);
// settings (hours, rally watch, tutorial, retry minutes); the tasks grouped
// with a status dot, last/next run, interval minutes (from config/cycle.json)
// and an on/off switch; a colour-coded log, newest first. Settings are saved
// in storages.create("icewar"). Start runs the cycle on a worker thread; stop
// via the bottom button, the floating bubble (bubble-overlay.js: top-right
// corner, where no task matches or taps; it also starts a run and reopens
// this screen) or the volume-up key. With "Mở ở chế độ bong bóng" on (the
// default) this screen goes behind the game at launch. The raw log goes to
// <project>/logs/. It has no remote command, licensing, or over-the-air
// update dependency; deployment is controlled locally through ADB.

const projectFiles = require('./project-files.js')
const bot = require('./bot.js')
const uiText = require('./ui-text.js')
const screenGuard = require('./screen-guard.js')
const bubbleOverlay = require('./bubble-overlay.js')
const VN_PACKAGE = require('../../src/core/js-compat.js').VN_PACKAGE
const screenSize = require('./screen-size.js')
const recovery = require('../../src/core/recovery-watchdog.js')
const recoveryWatchdog = recovery.createRecoveryWatchdog()



// Global error handler for v7 compatibility
events.on('error', function(err) {
  console.error('Global error: ' + err)
  console.error(err.stack || err)
})

// Catch uncaught exceptions in threads
try {
  threads.setDefaultUncaughtExceptionHandler(function(thread, err) {
    console.error('Thread ' + thread.getName() + ' error: ' + err)
    console.error(err.stack || err)
  })
} catch (e) {
  // Thread handler may not be available
}
const storage = storages.create('icewar')
const project = projectFiles.openProject(projectFiles.findRoot())
const cycleCfg = project.cycle()
const taskIds = Object.keys(cycleCfg.interval_min)
// Off unless config/cycle.json sets it (docs/screen-compatibility.md)
const SCREEN_SCALING = cycleCfg.screen_scaling === true
const STATE_KEY = 'cycle-state'
const MAX_UI_LINES = 40
// Bubble start: hide this screen once its activity is up
const BUBBLE_START_DELAY_MS = 500
// Run end reasons that are not a failure (anything else turns the bubble red)
const CLEAN_END = /^(stop requested|stopped|[\d.]+ h elapsed)$/
const REFRESH_MS = 20000
// File-based start trigger for authorized ADB automation.
const START_TRIGGER = files.join(files.getSdcardPath(), '脚本', 'icewar', 'start-trigger')
const TRIGGER_MAX_AGE_S = 30
// System screen-capture prompt, accepted by the bot itself when nobody is at
// the phone. Android 14+ asks "A single app" vs "Entire screen" first; the bot
// needs the whole screen. Anchored: the title also starts with "Start".
const CAPTURE_BUTTON = /^(Bắt đầu ngay|BẮT ĐẦU NGAY|Start now|START NOW|Bắt đầu|BẮT ĐẦU|Start|START|Cho phép|CHO PHÉP|Allow|ALLOW)$/
const CAPTURE_SINGLE_APP = /^(A single app|Một ứng dụng)$/
const CAPTURE_WHOLE_SCREEN = /^(Entire screen|Toàn bộ màn hình|Toàn màn hình)$/
const CAPTURE_DIALOG_MS = 15000
const CAPTURE_MENU_MS = 3000

// Design tokens (dark OLED palette, status green accent)
const C = {
  bg: '#0F172A',
  surface: '#1B2336',
  field: '#272F42',
  divider: '#2C3650',
  text: '#F8FAFC',
  muted: '#94A3B8',
  primary: '#3B82F6',
  ok: '#22C55E',
  fail: '#EF4444',
  rally: '#F59E0B',
  net: '#F97316',
  idle: '#64748B',
  onAccent: '#0F172A'
}
const KIND_COLOR = { ok: C.ok, fail: C.fail, rally: C.rally, net: C.net, idle: C.idle, info: C.muted }
const KIND_TAG = { ok: 'XONG', fail: 'LỖI', rally: 'RALLY', net: 'MẠNG', info: '' }

let worker = null
let stopFlag = false
// The worker reached its finally (it may still be alive a moment longer);
// lastFailed: the last run failed or start() refused
let runFinished = true
let lastFailed = false
let logPath = null
let runEndsAt = 0
let restartPending = false
let resumeRunEndsAt = 0
const counts = { rally: 0, ok: 0, fail: 0 }
let shown = []
// Next start() runs unattended after an ADB trigger or watchdog restart.
let resumeCapture = false
// Settings cache for bubble overlay access
let currentSettings = null
function getBubbleConfig () {
  if (!currentSettings) currentSettings = loadSettings()
  return {
    hours: currentSettings.hours,
    rally_watch: currentSettings.rally_watch,
    retry_min: currentSettings.retry_min,
    lock: currentSettings.lock
  }
}
function setBubbleConfig (cfg) {
  if (!currentSettings) currentSettings = loadSettings()
  if (cfg.hours !== undefined) currentSettings.hours = cfg.hours
  if (cfg.rally_watch !== undefined) currentSettings.rally_watch = cfg.rally_watch
  if (cfg.retry_min !== undefined) currentSettings.retry_min = cfg.retry_min
  if (cfg.lock !== undefined) currentSettings.lock = cfg.lock
  storage.put('settings', currentSettings)
}
const guard = screenGuard.createGuard({
  write: write,
  onUnlock: () => {
    write('Đã mở khoá màn hình')
  }
})
const bubble = bubbleOverlay.createBubble({
  colors: C,
  storage: storage,
  write: write,
  start: start,
  stop: stop,
  status: () => ({
    running: running() && !runFinished,
    failed: lastFailed,
    ok: counts.ok,
    fail: counts.fail,
    rally: counts.rally,
    endsAt: runEndsAt
  }),
  getConfig: getBubbleConfig,
  setConfig: setBubbleConfig
})

// Check the short banquet enrollment window first, then refresh native
// auto-join before timed events and other work. Preserve the user's saved
// order for every other task, then append newly added tasks.
function priorityOrder (saved) {
  const urgent = ['banquet-auto-join', 'rally-auto-join', 'dong-trac', 'phd-son-tac', 'quan-tinh'].filter(id => taskIds.indexOf(id) >= 0)
  const order = (Array.isArray(saved) ? saved : []).filter((id, i, a) =>
    urgent.indexOf(id) < 0 && taskIds.indexOf(id) >= 0 && a.indexOf(id) === i)
  return urgent.concat(order, taskIds.filter(id => urgent.indexOf(id) < 0 && order.indexOf(id) < 0))
}

// Move task `id` to 1-based `position` of the priority order
function movePriority (order, id, position) {
  const rest = order.filter(x => x !== id)
  const at = Math.min(rest.length, Math.max(0, Math.round(position) - 1))
  return rest.slice(0, at).concat([id], rest.slice(at))
}

function loadSettings () {
  const saved = storage.get('settings', null) || {}
  const enabled = saved.enabled || {}
  const minutes = saved.minutes || {}
  const s = { enabled: {}, minutes: {}, order: priorityOrder(saved.order) }
  taskIds.forEach(id => {
    s.enabled[id] = enabled[id] === undefined ? true : enabled[id]
    const oldPhongHoaDefault = (id === 'phd-son-tac' || id === 'quan-tinh') && minutes[id] === 60
    s.minutes[id] = minutes[id] === undefined || oldPhongHoaDefault ? cycleCfg.interval_min[id] : minutes[id]
  })
  s.retry_min = saved.retry_min === undefined ? cycleCfg.retry_min : saved.retry_min
  s.rally_watch = saved.rally_watch === undefined ? Boolean(cycleCfg.rally_watch) : saved.rally_watch
  s.tutorial = saved.tutorial === undefined ? Boolean(cycleCfg.tutorial) : saved.tutorial
  s.hours = saved.hours === undefined ? 2 : saved.hours
  s.lock = Boolean(saved.lock)
  s.bubble_start = saved.bubble_start === undefined ? true : Boolean(saved.bubble_start)
  return s
}

// ---- layout pieces ----

function card (inner) {
  return `<card w="*" margin="0 8" cardCornerRadius="16dp" cardElevation="0dp" cardBackgroundColor="${C.surface}">` +
    `<vertical padding="16 12">${inner}</vertical></card>`
}

function sectionTitle (text, hint) {
  return '<horizontal gravity="center_vertical" marginBottom="4">' +
    `<text text="${text}" textSize="13sp" textStyle="bold" textColor="${C.primary}" letterSpacing="0.08" layout_weight="1"/>` +
    (hint ? `<text text="${hint}" textSize="12sp" textColor="${C.muted}"/>` : '') +
    '</horizontal>'
}

function divider () {
  return `<frame w="*" h="1dp" bg="${C.divider}"/>`
}

// Number field on a rounded "field" surface
function numberField (id, inputType, width) {
  return `<card w="${width}" h="44dp" cardCornerRadius="10dp" cardElevation="0dp" cardBackgroundColor="${C.field}">` +
    `<input id="${id}" inputType="${inputType}" w="*" h="*" gravity="center" padding="0" bg="#00000000" ` +
    `textSize="16sp" textStyle="bold" textColor="${C.text}"/></card>`
}

function settingNumberRow (label, hint, id, inputType) {
  return '<horizontal gravity="center_vertical" minHeight="56dp">' +
    '<vertical layout_weight="1">' +
    `<text text="${label}" textSize="16sp" textColor="${C.text}"/>` +
    `<text text="${hint}" textSize="12sp" textColor="${C.muted}"/></vertical>` +
    numberField(id, inputType, '72dp') + '</horizontal>'
}

function settingSwitchRow (label, hint, id) {
  return '<horizontal gravity="center_vertical" minHeight="56dp">' +
    '<vertical layout_weight="1">' +
    `<text text="${label}" textSize="16sp" textColor="${C.text}"/>` +
    `<text text="${hint}" textSize="12sp" textColor="${C.muted}"/></vertical>` +
    `<Switch id="${id}" minHeight="48dp"/></horizontal>`
}

function taskRow (id, first) {
  const i = taskIds.indexOf(id)
  return (first ? '' : divider()) +
    '<horizontal gravity="center_vertical" minHeight="64dp">' +
    `<text id="dot${i}" text="●" textSize="16sp" textColor="${C.idle}" w="22dp"/>` +
    '<vertical layout_weight="1" marginRight="8">' +
    `<text text="${uiText.label(id)}" textSize="16sp" textColor="${C.text}"/>` +
    `<text id="info${i}" textSize="12sp" textColor="${C.muted}"/></vertical>` +
    numberField('min' + i, 'number', '60dp') +
    `<Switch id="en${i}" minHeight="48dp" marginLeft="8"/></horizontal>`
}

function tile (id, label) {
  return `<card layout_weight="1" margin="4 0" cardCornerRadius="12dp" cardElevation="0dp" cardBackgroundColor="${C.surface}">` +
    '<vertical padding="12 10">' +
    `<text id="${id}" text="—" textSize="22sp" textStyle="bold" textColor="${C.text}"/>` +
    `<text text="${label}" textSize="12sp" textColor="${C.muted}"/></vertical></card>`
}

function actionButton (id, text, color) {
  return `<card id="${id}" layout_weight="1" h="56dp" margin="6 0" cardCornerRadius="14dp" cardElevation="0dp" ` +
    `cardBackgroundColor="${color}" foreground="?selectableItemBackground">` +
    `<text text="${text}" gravity="center" textSize="16sp" textStyle="bold" textColor="${C.onAccent}" letterSpacing="0.06"/></card>`
}

function layoutXml () {
  const header = '<vertical padding="20 16 20 12">' +
    '<horizontal gravity="center_vertical">' +
    '<vertical layout_weight="1">' +
    `<text text="Băng Hà 3Q" textSize="24sp" textStyle="bold" textColor="${C.text}"/>` +
    `<text text="Bot tự động" textSize="14sp" textColor="${C.muted}"/></vertical>` +
    `<card id="pill" marginRight="28" cardCornerRadius="14dp" cardElevation="0dp" cardBackgroundColor="${C.field}">` +
    `<text id="pillText" text="ĐÃ DỪNG" padding="12 6" textSize="12sp" textStyle="bold" textColor="${C.muted}"/></card>` +
    '</horizontal>' +
    '<horizontal margin="-4 16 -4 0">' +
    tile('tileLeft', 'Còn lại') + tile('tileRally', 'Rally đã vào') + tile('tileTasks', 'Xong / lỗi') +
    '</horizontal></vertical>'
  const settings = card(sectionTitle('CÀI ĐẶT') +
    settingNumberRow('Số giờ chạy', 'Hết giờ bot tự dừng', 'hours', 'numberDecimal') + divider() +
    settingSwitchRow('Canh rally lúc rảnh', 'Tự vào rally của bang giữa các việc', 'rally') + divider() +
    settingSwitchRow('Chơi hướng dẫn lúc rảnh', 'Chỉ khi tắt canh rally', 'tutorial') + divider() +
    settingSwitchRow('Giảm sáng + khoá chạm', 'Khi chạy; giữ 2 giây để mở khoá', 'lock') + divider() +
    settingSwitchRow('Mở ở chế độ bong bóng', 'Khi mở bot: chỉ hiện bong bóng trên game', 'bubbleStart') + divider() +
    settingNumberRow('Thử lại việc lỗi', 'Số phút chờ trước khi chạy lại', 'retry', 'number'))
  const groups = uiText.groupTasks(taskIds).map(g =>
    card(sectionTitle(g.title.toUpperCase(), 'phút · bật') + g.ids.map((id, k) => taskRow(id, k === 0)).join(''))).join('')
  const log = card(sectionTitle('NHẬT KÝ', 'mới nhất ở trên') +
    `<text id="log" text="Chưa có hoạt động" textSize="14sp" textColor="${C.text}" lineSpacingExtra="6dp"/>`)
  return `<vertical bg="${C.bg}">` + header +
    '<scroll layout_weight="1"><vertical padding="16 4 16 16">' +
    settings + groups + log +
    `<text text="Muốn đổi cài đặt: bấm DỪNG, sửa, rồi BẮT ĐẦU lại." textSize="12sp" textColor="${C.muted}" gravity="center" margin="0 8"/>` +
    '</vertical></scroll>' +
    `<frame w="*" h="1dp" bg="${C.divider}"/>` +
    `<horizontal bg="${C.bg}" padding="10 10 10 14">` +
    actionButton('start', 'BẮT ĐẦU', C.ok) + actionButton('stop', 'DỪNG', C.fail) +
    '</horizontal></vertical>'
}

// ---- form ----

function view (id) {
  return typeof ui.findView === 'function' ? ui.findView(id) : ui[id]
}

function fillForm (s) {
  taskIds.forEach((id, i) => {
    view('en' + i).setChecked(Boolean(s.enabled[id]))
    view('min' + i).setText(String(s.minutes[id]))
  })
  view('retry').setText(String(s.retry_min))
  view('rally').setChecked(Boolean(s.rally_watch))
  view('tutorial').setChecked(Boolean(s.tutorial))
  view('hours').setText(String(s.hours))
  view('lock').setChecked(Boolean(s.lock))
  view('bubbleStart').setChecked(Boolean(s.bubble_start))
}

function numberOf (id, fallback) {
  const value = parseFloat(String(view(id).getText()))
  return isFinite(value) && value > 0 ? value : fallback
}

function readForm () {
  const s = { enabled: {}, minutes: {}, order: loadSettings().order }
  taskIds.forEach((id, i) => {
    s.enabled[id] = Boolean(view('en' + i).isChecked())
    s.minutes[id] = Math.round(numberOf('min' + i, cycleCfg.interval_min[id]))
  })
  s.retry_min = Math.round(numberOf('retry', cycleCfg.retry_min))
  s.rally_watch = Boolean(view('rally').isChecked())
  s.tutorial = Boolean(view('tutorial').isChecked())
  s.hours = numberOf('hours', 2)
  s.lock = Boolean(view('lock').isChecked())
  s.bubble_start = Boolean(view('bubbleStart').isChecked())
  return s
}

// Form settings -> core cycle config, tasks in priority order
function cycleSettings (s) {
  return {
    tasks: s.order.filter(id => s.enabled[id]).map(id => ({
      id: id,
      minutes: s.minutes[id],
      failureMinutes: cycleCfg.failure_retry_min && cycleCfg.failure_retry_min[id]
    })),
    retry_min: s.retry_min,
    daily_reset_hour: cycleCfg.daily_reset_hour,
    rally_watch: s.rally_watch,
    rally_formations: cycleCfg.rally_formations || [],
    stamina_spenders: cycleCfg.stamina_spenders || [],
    burn_retry_min: cycleCfg.burn_retry_min,
    startup_tasks: cycleCfg.startup_tasks || [],
    max_tasks_per_round: cycleCfg.max_tasks_per_round,
    tutorial: s.tutorial,
    hours: s.hours
  }
}

// ---- live state ----

function running () {
  return Boolean(worker && worker.isAlive())
}

function color (hex) {
  return android.graphics.Color.parseColor(hex)
}

function timeLeft (now) {
  const min = Math.max(0, Math.round((runEndsAt - now) / 60000))
  return Math.floor(min / 60) + 'g' + (min % 60 < 10 ? '0' : '') + (min % 60)
}

// Header pill and tiles, start/stop emphasis, each task's dot and last/next run; UI thread
// Check for ADB start trigger file; UI thread
function checkStartTrigger () {
  if (!files.exists(START_TRIGGER)) return
  try {
    const content = files.read(START_TRIGGER).trim()
    files.remove(START_TRIGGER)
    const ts = parseInt(content, 10)
    if (isNaN(ts)) {
      write('[trigger] invalid content: ' + content)
      return
    }
    const age = Math.floor(Date.now() / 1000) - ts
    if (age < 0 || age > TRIGGER_MAX_AGE_S) {
      write('[trigger] stale timestamp (' + age + 's old), ignored')
      return
    }
    write('[trigger] ADB start signal received')
    resumeCapture = true
    start()
  } catch (err) {
    write('[trigger] error: ' + err)
  }
}

function refresh () {
  const now = Date.now()
  const on = running()
  view('pillText').setText(on ? 'ĐANG CHẠY' : 'ĐÃ DỪNG')
  view('pillText').setTextColor(color(on ? C.onAccent : C.muted))
  view('pill').setCardBackgroundColor(color(on ? C.ok : C.field))
  view('tileLeft').setText(on ? timeLeft(now) : '—')
  view('tileRally').setText(String(counts.rally))
  view('tileTasks').setText(counts.ok + ' / ' + counts.fail)
  view('start').setAlpha(on ? 0.35 : 1)
  view('stop').setAlpha(on ? 1 : 0.35)
  const state = storage.get(STATE_KEY, {}) || {}
  const s = readForm()
  taskIds.forEach((id, i) => {
    const info = s.enabled[id]
      ? uiText.taskInfo(state[id], s.minutes[id], s.retry_min, now)
      : { kind: 'idle', text: 'Đang tắt' }
    view('info' + i).setText(info.text)
    view('dot' + i).setTextColor(color(KIND_COLOR[info.kind]))
  })
  bubble.update()
  // File-based start trigger: ADB can write a timestamp to START_TRIGGER
  if (!on) checkStartTrigger()
}

function escapeHtml (text) {
  return String(text).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

function logHtml () {
  return shown.map(e => {
    const tag = KIND_TAG[e.kind] ? `<b><font color="${KIND_COLOR[e.kind]}">${KIND_TAG[e.kind]}</font></b>&nbsp;&nbsp;` : ''
    const time = e.time ? `<font color="${C.muted}">${e.time}</font>&nbsp;&nbsp;` : ''
    return time + tag + escapeHtml(e.text)
  }).join('<br>')
}

function fileStamp () {
  const d = new Date()
  const pad = n => (n < 10 ? '0' : '') + n
  return '' + d.getFullYear() + pad(d.getMonth() + 1) + pad(d.getDate()) + '-' +
    pad(d.getHours()) + pad(d.getMinutes()) + pad(d.getSeconds())
}

// Raw line to the console and the log file; its readable form, newest first, to the screen
function write (line) {
  log(line)
  if (logPath) files.append(logPath, line + '\n')
  if (!restartPending && recoveryWatchdog.record(line) && running()) {
    restartPending = true
    stopFlag = true
    const notice = 'watchdog restart: recovery relaunch loop'
    log(notice)
    if (logPath) files.append(logPath, notice + '\n')
    var interruptWorker = function () {
      if (worker && worker.isAlive()) worker.interrupt()
    }
    setTimeout(interruptWorker, 100)
  }
  const entry = uiText.describe(line)
  if (!entry) return
  if (entry.kind in counts) counts[entry.kind]++
  // Skip a repeat of the newest entry apart from its time (rally retries)
  const top = shown[0]
  if (top && top.kind === entry.kind && top.text === entry.text) return
  shown.unshift(entry)
  if (shown.length > MAX_UI_LINES) shown = shown.slice(0, MAX_UI_LINES)
  const html = logHtml()
  ui.run(() => {
    view('log').setText(android.text.Html.fromHtml(html))
    refresh()
  })
}

// ---- run control ----

function stop () {
  if (!running()) return
  stopFlag = true
  write('stop requested')
  worker.interrupt()
}

// UI thread. Without the overlay permission: ask for it, keep the full screen
function showBubble () {
  try {
    if (bubble.show()) return true
    floaty.requestPermission()
    write('Cần quyền cửa sổ nổi; tạm dừng bằng nút DỪNG hoặc phím tăng âm lượng')
  } catch (err) {
    write('Không hiện được bong bóng nổi: ' + err)
  }
  return false
}

// start() refused: the bubble turns red
function refused () {
  lastFailed = true
  refresh()
}

function clickNode (node) {
  if (!node.click()) click(node.bounds().centerX(), node.bounds().centerY())
}

// An ADB-triggered or watchdog-restarted run may start while nobody is at
// the phone: pick the whole screen and click the capture prompt's start button.
function acceptCaptureDialog () {
  threads.start(function () {
    const button = textMatches(CAPTURE_BUTTON).findOne(CAPTURE_DIALOG_MS)
    if (!button) return
    const single = textMatches(CAPTURE_SINGLE_APP).findOnce()
    if (single) {
      clickNode(single)
      const whole = textMatches(CAPTURE_WHOLE_SCREEN).findOne(CAPTURE_MENU_MS)
      // Never start a single-app capture: the bot would see only itself
      if (!whole) return
      clickNode(whole)
      sleep(500)
    }
    const go = textMatches(CAPTURE_BUTTON).findOne(CAPTURE_MENU_MS)
    if (go) clickNode(go)
  })
}

function start () {
  if (running()) {
    toast('Bot đang chạy')
    return
  }
  // Task coordinates are 1080x2400 pixels: any other size stops before a tap
  // (scaled 20:9 sizes pass only with screen_scaling on)
  if (!screenSize.gate(null, SCREEN_SCALING).ok) {
    refused()
    return
  }
  const s = readForm()
  storage.put('settings', s)
  const settings = cycleSettings(s)
  if (resumeRunEndsAt > Date.now()) {
    settings.hours = (resumeRunEndsAt - Date.now()) / 3600000
  }
  resumeRunEndsAt = 0
  if (!settings.tasks.length && !settings.rally_watch && !settings.tutorial) {
    toast('Chưa bật việc nào')
    return
  }
  // Taps are accessibility gestures: without the service the bot would run
  // blind and tap nothing, so send the user to the settings page instead.
  if (!auto.service) {
    toast('Bật Trợ năng cho AutoX.js rồi bấm BẮT ĐẦU lại')
    app.startActivity({ action: 'android.settings.ACCESSIBILITY_SETTINGS' })
    refused()
    return
  }
  stopFlag = false
  runFinished = false
  lastFailed = false
  restartPending = false
  recoveryWatchdog.reset()
  counts.rally = 0
  counts.ok = 0
  counts.fail = 0
  runEndsAt = Date.now() + settings.hours * 3600000
  logPath = files.join(project.logsDir, 'run-' + fileStamp() + '.log')
  files.ensureDir(logPath)
  write('start: ' + JSON.stringify(settings))
  showBubble()
  if (s.lock) guard.lock()
  worker = threads.start(function () {
    let reason = 'not started'
    try {
      if (resumeCapture) {
        resumeCapture = false
        acceptCaptureDialog()
      }
      if (!requestScreenCapture(false)) {
        reason = 'screen capture refused'
        return
      }
      if (!screenSize.gateShot(write, SCREEN_SCALING).ok) {
        reason = 'screen size'
        return
      }
      device.keepScreenOn(settings.hours * 3600 * 1000 + 600 * 1000)
      reason = bot.runBot(settings, {
        storage: storage,
        write: write,
        stopRequested: () => stopFlag,
        // The bubble's panel closes first, else it would take the tap
        pass: fn => {
          bubble.clearForGesture()
          return guard.pass(fn)
        },
        scaling: SCREEN_SCALING
      })
    } catch (err) {
      reason = stopFlag ? 'stopped' : 'error: ' + err + (err && err.stack ? '\n' + err.stack : '')
    } finally {
      const restart = restartPending && Date.now() < runEndsAt
      const deadline = runEndsAt
      device.cancelKeepingAwake()
      runFinished = true
      lastFailed = !restart && !CLEAN_END.test(reason)
      write('cycle end: ' + reason)
      restartPending = false
      ui.run(() => {
        guard.unlock()
        refresh()
      })
      if (restart) {
        write('watchdog: bật lại bot sau khi kẹt recovery')
        recovery.waitForStopAndRestart({
          startThread: fn => threads.start(fn),
          sleep: sleep,
          running: running,
          restart: () => {
            resumeRunEndsAt = deadline
            resumeCapture = true
            ui.run(start)
          }
        })
      }
    }
  })
  refresh()
}


ui.layout(layoutXml())
try {
  ui.statusBarColor(C.bg)
} catch (err) {
  log('status bar colour unavailable: ' + err)
}
fillForm(loadSettings())
view('start').on('click', start)
view('stop').on('click', stop)
// Saved at once: it matters at the next launch, not at the next start
view('bubbleStart').on('check', (checked) => {
  var s = loadSettings()
  s.bubble_start = Boolean(checked)
  storage.put('settings', s)
})
// Back on this screen finishes the activity and ends the whole script (the bot
// thread included) without a stop line in the log. Bubble mode: Back only
// hides this screen (turn the mode off to exit with Back); otherwise keep a
// running bot alive.
ui.emitter.on('back_pressed', (e) => {
  if (bubble.shown() && view('bubbleStart').isChecked()) {
    e.consumed = true
    activity.moveTaskToBack(true)
    return
  }
  if (!running()) return
  e.consumed = true
  toast('Bot đang chạy: bấm DỪNG trước khi thoát')
})
// Back from granting the overlay permission: the bubble shows up
ui.emitter.on('resume', () => {
  try {
    bubble.show()
  } catch (err) {
    write('Không hiện được bong bóng nổi: ' + err)
  }
})
refresh()
const bubbleShown = showBubble()
setInterval(refresh, REFRESH_MS)
try {
  events.observeKey()
  events.onKeyDown('volume_up', stop)
} catch (err) {
  write('Phím tăng âm lượng không dùng để dừng được: ' + err)
}
events.on('exit', () => {
  if (running()) write('script exit: AutoX đóng giao diện bot khi đang chạy')
  stopFlag = true
  if (worker && worker.isAlive()) worker.interrupt()
})
if (bubbleShown && loadSettings().bubble_start) {
  // Bubble mode: the game (else the previous app) in front, the bubble on top,
  // MỞ APP brings this screen back. Without the overlay permission this
  // screen stays. A resumed run skips this: the bot launches the game itself.
  setTimeout(() => bubble.hideApp(VN_PACKAGE), BUBBLE_START_DELAY_MS)
}
// Auto-start from an external trigger (file flag created by ADB).
const autoStartFile = files.join(project.root, '.autostart')
if (files.exists(autoStartFile)) {
  files.remove(autoStartFile)
  write('Auto-start from .autostart file')
  setTimeout(() => {
    resumeCapture = true
    start()
  }, 500)
}
