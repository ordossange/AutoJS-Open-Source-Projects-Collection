'use strict'
// Vietnamese wording for the on-phone control screen: task names and groups,
// per-task "last run / next run" lines, and log lines turned into short
// human-readable entries. Pure functions, so it also loads under Node.

const TASK_LABELS = {
  'mail-collect': 'Nhận thư',
  'alliance-help': 'Trợ giúp bang + Hành Trình',
  'alliance-gifts': 'Quà bang',
  'alliance-donate': 'Quyên góp công nghệ bang',
  'quest-claim': 'Nhận thưởng nhiệm vụ',
  'task-queue-collect': 'Nhận hàng chờ đã xong',
  'thao-phat': 'Rương Thảo Phạt',
  'tuoc-vi-daily': 'Quà Tước vị hằng ngày',
  'login-gifts': 'Quà đăng nhập (Mao Lư)',
  'dan-tam': 'Mốc thưởng Dân Tâm',
  'ngao-thi': 'Ngạo Thị Quần Hùng',
  'event-pass': 'Chiến lệnh sự kiện',
  'banquet-auto-join': 'Tự vào Yến tiệc đồng minh',
  'train-troops': 'Luyện lính',
  research: 'Nghiên cứu',
  'building-upgrade': 'Nâng cấp nhà',
  'hero-upgrade': 'Nâng sao/cấp tướng',
  'vo-tuong': 'Chiêu mộ tướng miễn phí',
  'luu-khau': 'Đánh Lưu Khấu',
  'phd-son-tac': 'Thảo bình sơn tặc',
  'quan-tinh': 'Quân tình',
  'gather-food': 'Thu thập lương',
  'gather-wood': 'Thu thập gỗ',
  'gather-coal': 'Thu thập than',
  'gather-iron': 'Thu thập sắt',
  'gather-extra': 'Thu thập thêm (lương)',
  caravan: 'Thương đội',
  'caravan-rob': 'Cướp thương đội',
  'rally-launch': 'Tự mở rally',
  'dong-trac': 'Quần Hùng Thảo Đổng',
  'rally-auto-join': 'Auto rally của game'
}

const TASK_GROUPS = [
  { title: 'Nhận thưởng', ids: ['banquet-auto-join', 'mail-collect', 'alliance-help', 'alliance-gifts', 'quest-claim', 'task-queue-collect', 'thao-phat', 'tuoc-vi-daily', 'login-gifts', 'dan-tam', 'ngao-thi', 'event-pass'] },
  { title: 'Phát triển thành', ids: ['train-troops', 'research', 'building-upgrade', 'hero-upgrade', 'vo-tuong', 'alliance-donate'] },
  { title: 'Dùng thể lực', ids: ['dong-trac', 'luu-khau', 'phd-son-tac', 'quan-tinh', 'rally-launch'] },
  { title: 'Hành quân', ids: ['gather-food', 'gather-wood', 'gather-coal', 'gather-iron', 'gather-extra', 'caravan', 'caravan-rob', 'rally-auto-join'] }
]

function label (id) {
  return TASK_LABELS[id] || id
}

// Groups holding the given ids (in group order); unknown ids go to "Khác"
function groupTasks (taskIds) {
  const known = {}
  const groups = []
  TASK_GROUPS.forEach(g => {
    const ids = g.ids.filter(id => taskIds.indexOf(id) >= 0)
    ids.forEach(id => { known[id] = true })
    if (ids.length) groups.push({ title: g.title, ids: ids })
  })
  const rest = taskIds.filter(id => !known[id])
  if (rest.length) groups.push({ title: 'Khác', ids: rest })
  return groups
}

function clock (ms) {
  const d = new Date(ms)
  const pad = n => (n < 10 ? '0' : '') + n
  return pad(d.getHours()) + ':' + pad(d.getMinutes())
}

// entry: cycle state {at, ok} or undefined; minutes: interval; retryMin: after a failure.
// kind drives the status dot: ok | fail | idle
function taskInfo (entry, minutes, retryMin, now) {
  if (!entry || !entry.at) return { kind: 'idle', text: 'Chưa chạy lần nào' }
  const next = entry.at + (entry.ok ? minutes : retryMin) * 60000
  const last = (entry.ok ? 'Xong lúc ' : 'Lỗi lúc ') + clock(entry.at)
  return {
    kind: entry.ok ? 'ok' : 'fail',
    text: last + (next <= now ? ' · đến lượt' : ' · lần tới ' + clock(next))
  }
}

function parseLine (line) {
  const m = /^(\d\d:\d\d):\d\d (\{.*\})$/.exec(String(line))
  if (!m) return null
  try {
    return { time: m[1], event: JSON.parse(m[2]) }
  } catch (err) {
    return null
  }
}

const RALLY_TEXT = {
  watching: 'Đang canh danh sách rally',
  'no-formation': 'Rally: hết lượt hành quân trống',
  'formation-gray': 'Rally: không còn lính trống',
  'off-list': 'Rally: mở lại danh sách'
}

// Cycle stop reasons from cycle-scheduler.js / main.js in plain words
function stopReason (reason) {
  const hours = /^([\d.]+) h elapsed$/.exec(reason)
  if (hours) return 'đã chạy đủ ' + hours[1] + ' giờ'
  if (reason === 'stop requested' || reason === 'stopped') return 'bạn bấm dừng'
  if (reason === 'screen capture refused') return 'chưa cho phép chụp màn hình'
  return reason
}

// One log line -> {time, kind, text}, or null to hide it.
// kind: ok | fail | rally (joined) | net (lost connection, logged back in) | info
function describe (line) {
  const s = String(line)
  if (s.indexOf('start: ') === 0) return null
  if (s.indexOf('cycle end: ') === 0) {
    return { time: '', kind: 'info', text: 'Đã dừng: ' + stopReason(s.slice(11).split('\n')[0]) }
  }
  if (s === 'stop requested') return { time: '', kind: 'info', text: 'Đang dừng…' }
  const parsed = parseLine(s)
  if (!parsed) return { time: '', kind: 'info', text: s }
  const e = parsed.event
  const at = parsed.time
  if (e.action === 'cycle-start') {
    return { time: at, kind: 'info', text: 'Bắt đầu: ' + e.tasks.length + ' việc, chạy ' + e.hours + ' giờ' }
  }
  if (e.action === 'end' && e.task) {
    return { time: at, kind: e.ok ? 'ok' : 'fail', text: label(e.task) + (e.ok ? '' : ': ' + e.why) }
  }
  if (e.action === 'config-invalid') return { time: at, kind: 'fail', text: label(e.task) + ': cấu hình lỗi' }
  if (e.action === 'recover' && e.overlay === 'disconnect') return { time: at, kind: 'net', text: 'Mất kết nối game: bấm Thử lại' }
  if (e.action === 'recover' && e.overlay === 'welcome') return { time: at, kind: 'net', text: 'Đã vào lại game, nhận thu nhập offline' }
  if (e.action === 'rally' && e.why) {
    if (/^joined rally/.test(e.why)) return { time: at, kind: 'rally', text: 'Đã vào rally của bang' }
    if (RALLY_TEXT[e.why]) return { time: at, kind: 'info', text: RALLY_TEXT[e.why] }
    return null
  }
  if (e.action === 'round' && e.error) return { time: at, kind: 'fail', text: e.error }
  return null
}

module.exports = {
  label: label,
  groupTasks: groupTasks,
  clock: clock,
  taskInfo: taskInfo,
  stopReason: stopReason,
  describe: describe
}
