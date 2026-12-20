const fs = require('node:fs')
const path = require('node:path')
const { randomUUID } = require('node:crypto')
const { spawn } = require('node:child_process')
const { createInterface } = require('node:readline')
const { hookConfig } = require('./trae-auto')

function check(condition, message) {
  if (!condition) throw Error(message)
}

function parsePrompts(markdown) {
  const entries = []
  let group = '默认分组', current, fence
  for (const line of markdown.replace(/^\uFEFF/, '').split(/\r?\n/)) {
    const marker = line.match(/^\s*(`{3,}|~{3,})/)?.[1]
    if (marker || fence) {
      if (!fence) fence = marker
      else if (marker?.startsWith(fence)) fence = null
    } else {
      const header = line.match(/^(?:#{1,6}\s+(.+?)|\*\*(.+?)\*\*)\s*$/)
      const item = line.match(/^(\d{1,4})[.．、)）]\s*(?!\d)(.+)$/)
      if (header) {
        group = (header[1] || header[2]).trim()
        current = undefined
        continue
      }
      if (item) {
        current = { group, number: Number(item[1]), text: item[2] }
        entries.push(current)
        continue
      }
    }
    if (current) current.text += '\n' + line
  }
  check(entries.length > 0, '没有找到编号题目，请使用「1. 提示词」格式，题号顶格书写')
  check(entries.length <= 200, '单批最多支持 200 题，请拆分文件')
  return entries.map(({ group, number, text }, i) => {
    const difficulty = text.match(/^【(困难|简单|中等|容易|难|中|易|一般)】/)?.[1] || ''
    const prompt = text.replace(/^【(困难|简单|中等|容易|难|中|易|一般)】/, '').trim()
    check(prompt, '第 ' + (i + 1) + ' 题没有内容')
    const title = prompt.split(/[。！？\n]/)[0].slice(0, 30)
    return { id: i + 1, group, number, difficulty, title, prompt }
  })
}

function preview({ source, file }) {
  check(typeof source === 'string' && typeof file === 'string' && path.isAbsolute(source) && path.isAbsolute(file), '请输入两个完整的本地绝对路径')
  source = fs.realpathSync(source)
  file = fs.realpathSync(file)
  check(fs.statSync(source).isDirectory() && path.basename(source), '请选择项目文件夹')
  const info = fs.statSync(file)
  check(info.isFile() && /\.md$/i.test(file) && info.size <= 2e6, '请选择不超过 2 MB 的 Markdown 文件')
  const cards = parsePrompts(fs.readFileSync(file, 'utf8'))
  return { source, file, name: path.basename(source), cards }
}

async function copyProjects(batch, output) {
  const staging = output + '.tmp'
  const source = batch.source
  check(!output.startsWith(source + path.sep), '副本目录必须在项目外，请选择具体的原项目文件夹')
  check(!fs.existsSync(output), '目标目录已存在')
  await fs.promises.mkdir(staging, { mode: 0o700 })
  try {
    const filter = async input => {
      if (input === source) return true
      if (input === batch.file || ['.git', 'node_modules', '.DS_Store'].includes(path.basename(input)) ||
          input === path.join(source, '.trae', 'hooks.json')) return false
      const stat = await fs.promises.lstat(input)
      check(stat.isFile() || stat.isDirectory(), '存在软链接或特殊文件，无法保证副本隔离 ' + input)
      return true
    }
    const folders = []
    for (const card of batch.cards) {
      const folder = batch.name + '-' + String(card.id).padStart(2, '0')
      const dest = path.join(staging, folder)
      // Clone from the first copy so all tasks use the same snapshot.
      await fs.promises.cp(folders[0] || source, dest, {
        recursive: true, mode: fs.constants.COPYFILE_FICLONE, filter: folders.length ? undefined : filter
      })
      folders.push(dest)
    }
    for (const dir of folders) {
      const config = path.join(dir, '.trae')
      await fs.promises.mkdir(config, { recursive: true })
      await fs.promises.writeFile(path.join(config, 'hooks.json'), JSON.stringify(hookConfig(), null, 2) + '\n', { flag: 'wx' })
    }
    await fs.promises.rename(staging, output)
    return folders.map(dir => path.join(output, path.basename(dir)))
  } catch (error) {
    await fs.promises.rm(staging, { force: true, recursive: true })
    throw error
  }
}

function launch(op, card, event, close) {
  const args = [path.join(__dirname, 'trae-auto.js'), op, card.dir]
  if (op === 'run') args.push('-', '--fresh')
  if (op === 'watch') {
    args.push(card.sessionId)
    if (card.windowId) args.push('--window', card.windowId)
  }
  args.push('--timeout', op === 'doctor' ? '60' : '3600')
  const child = spawn(process.execPath, args)
  let errors = ''
  child.on('error', error => { errors = error.message })
  child.stderr.on('data', data => { errors = (errors + data).slice(-2000) })
  child.stdin.on('error', () => {})
  child.stdin.end(op === 'run' ? card.prompt : '')
  createInterface({ input: child.stdout }).on('line', line => {
    let data
    try { data = JSON.parse(line) } catch { return }
    event(data)
  })
  child.once('close', code => close(code, errors.trim()))
  return child
}

const active = new Set(['opening', 'trust', 'running', 'input', 'checking'])
function record(card, data) {
  card.events.push({ time: new Date().toISOString(), ...data })
  if (card.events.length > 150) card.events.shift()
}

class Board {
  constructor(root, runner = launch) {
    fs.mkdirSync(root, { recursive: true, mode: 0o700 })
    this.root = fs.realpathSync(root)
    this.runner = runner
    this.store = path.join(this.root, 'board.json')
    this.batches = fs.existsSync(this.store) ? JSON.parse(fs.readFileSync(this.store, 'utf8')) : []
    this.queue = []
    this.active = new Map()
    this.settings = path.join(this.root, 'settings.json')
    this.concurrency = fs.existsSync(this.settings) ? JSON.parse(fs.readFileSync(this.settings, 'utf8')).concurrency : 1
    validateConcurrency(this.concurrency)
    this.paused = false
    for (const batch of this.batches) {
      for (const card of batch.cards) {
        if (active.has(card.state)) {
          card.state = 'review'
          card.endedAt = card.events.at(-1)?.time
          card.activity = '监听已中断，请核对原窗口'
          record(card, { event: 'interrupted', message: '服务已重启，请检查原会话，避免重复提交' })
        }
        if (card.state === 'queued') card.state = 'ready'
      }
    }
    this.save()
  }

  save() {
    fs.writeFileSync(this.store + '.tmp', JSON.stringify(this.batches), { mode: 0o600 })
    fs.renameSync(this.store + '.tmp', this.store)
    this.version = randomUUID()
  }

  snapshot() {
    return { batches: this.batches, active: [...this.active.keys()], concurrency: this.concurrency, queue: this.queue.map(t => t.key),
      paused: this.paused, version: this.version }
  }

  async dispatch(input) {
    check(!this.copying, '正在派发，请稍候')
    const batch = preview(input)
    check(input.confirm === JSON.stringify(batch.cards), '文件内容已更新，请重新解析')
    check(!batch.source.startsWith(this.root + path.sep), '请选择原始项目，不能使用已派发的副本')
    this.copying = true
    try {
      batch.id = randomUUID()
      batch.created = new Date().toISOString()
      batch.output = path.join(this.root, batch.name + '-' + batch.id.slice(0, 8))
      const paths = await copyProjects(batch, batch.output)
      batch.cards.forEach((card, i) => Object.assign(card, { dir: paths[i], state: 'ready', events: [] }))
      this.batches.unshift(batch)
      this.save()
      return batch.id
    } finally { this.copying = false }
  }

  action({ op, batchId, ids, concurrency }) {
    if (op === 'configure') {
      validateConcurrency(concurrency)
      fs.writeFileSync(this.settings + '.tmp', JSON.stringify({ concurrency }), { mode: 0o600 })
      fs.renameSync(this.settings + '.tmp', this.settings)
      this.concurrency = concurrency
    } else if (op === 'pause' || op === 'resume') {
      this.paused = op === 'pause'
    } else if (op === 'clear') {
      for (const { card } of this.queue) card.state = 'ready'
      this.queue = []
      this.paused = false
    } else if (op === 'detach') {
      const job = this.active.get(batchId + '/' + ids?.[0])
      check(job, '当前任务已发生变化')
      this.paused = true
      job.child.kill('SIGTERM')
    } else {
      const batch = this.batches.find(b => b.id === batchId)
      check(batch && Array.isArray(ids) && ids.length && new Set(ids).size === ids.length, '请先选择题卡')
      check(['run', 'watch', 'retry', 'doctor'].includes(op), '未知操作')
      const jobs = ids.map(id => {
        const card = batch.cards.find(c => c.id === id)
        check(card, '题卡不存在')
        check(fs.realpathSync(card.dir) === card.dir, '副本路径已变更')
        if (op === 'run' || op === 'doctor') check(card.state === 'ready', '题卡已启动，请刷新')
        else check(['review','error'].includes(card.state) && (op !== 'watch' || card.sessionId), '不支持此操作')
        return { key: batchId + '/' + id, card, op: op === 'retry' ? 'run' : op }
      })
      if (op !== 'run') {
        check(jobs.length === 1 && this.active.size < this.concurrency, '并发已满，请稍后再试')
        this.start(jobs[0])
      } else {
        for (const task of jobs) task.card.state = 'queued'
        this.queue.push(...jobs)
      }
    }
    this.next()
  }

  next() {
    while (!this.paused && this.active.size < this.concurrency && this.queue.length) {
      this.start(this.queue.shift())
    }
    this.save()
  }

  start(job) {
    const { card, op, key } = job
    this.active.set(key, job)
    if (op !== 'watch') {
      delete card.sessionId
      delete card.windowId
      delete card.reply
      card.tools = 0
    }
    card.startedAt = new Date().toISOString()
    delete card.endedAt
    card.state = op === 'doctor' ? 'checking' : 'opening'
    card.stage = op === 'watch' ? 3 : 1
    card.activity = { doctor: '检查工作区', run: '准备新窗口', watch: '连接原会话' }[op]
    record(card, { event: op })
    let terminal
    const onEvent = data => {
      if (this.active.get(key) !== job) return
      if (op !== 'doctor') progress(card, data)
      record(card, data)
      terminal = data.event
      this.save()
    }
    const onClose = (code, message) => {
      if (this.active.get(key) !== job) return
      card.endedAt = new Date().toISOString()
      if (terminal === 'finished' && code === 0) {
        card.state = 'done'
        card.stage = 5
        card.activity = card.reply ? '已收到最终回复' : '已收到结束通知'
      } else if (op === 'doctor') {
        card.state = 'ready'
        card.stage = 0
        card.activity = code ? '检查失败，请查看日志' : '环境检查结束'
        if (code) this.paused = true
      } else {
        card.state = code === 1 ? 'error' : 'review'
        card.activity = message || card.events.at(-1)?.message || ({
          idle_unverified: '已空闲，未收到结束信号',
          detached: '已停止监听，请核对原窗口',
          timeout: '监听超时，请核对原窗口'
        }[terminal] || '任务中断，请检查日志')
        this.paused = true
      }
      if (!terminal || message) record(card, { event: 'error', message: message || '控制器意外退出' })
      this.active.delete(key)
      this.next()
    }
    try {
      check(fs.realpathSync(card.dir) === card.dir, '副本路径已变更')
      job.child = this.runner(op, card, onEvent, onClose)
    } catch (error) { onClose(1, error.message) }
  }
}

function validateConcurrency(value) {
  check(Number.isInteger(value) && value >= 1 && value <= 200, '并发数应为 1 到 200 之间的整数')
}

// Stage is a lifecycle milestone, never an estimate of how much code is done.
function progress(card, data) {
  const { event, sessionId, windowId, name, type, tool, status } = data
  if (windowId) card.windowId = windowId
  if (sessionId) card.sessionId = sessionId
  if (event === 'opening') card.activity = '正在打开新窗口'
  if (event === 'waiting_trust') {
    card.state = 'trust'
    card.activity = '请在 TRAE 中确认工作区信任'
  }
  if (event === 'connected') {
    card.state = 'opening'
    card.stage = sessionId ? 3 : 2
    card.activity = sessionId ? '已连接原窗口' : '窗口已就绪，正在发送提示词'
  }
  if (event === 'submitted') {
    card.state = 'running'
    card.stage = 3
    card.activity = '提示词已提交，等待 TRAE 响应'
  }
  if (event === 'needs_input') {
    card.state = 'input'
    card.activity = { permission_prompt: '等待工具授权', document_review: '等待文档审阅',
      ask_user_question: '等待回答问题', browser_interaction: '等待浏览器操作' }[type] || '请在 TRAE 中处理'
  }
  if (event === 'state' && card.state !== 'input') {
    card.state = 'running'
    if (status === 'WaitingInput') {
      card.stage = 4
      card.activity = '正在核实结束信号'
    } else {
      card.stage = 3
      card.activity = { Running: 'TRAE 正在执行', Pending: '等待模型响应', Sending: '正在发送',
        intentRecognizing: '正在分析需求', WorktreeStatusChecking: '检查工作区' }[status] || status
    }
  }
  if (event === 'hook') {
    if (name === 'Stop' || type === 'idle_prompt') {
      card.state = 'running'
      card.stage = 4
      card.activity = '已收到结束信号，等待窗口空闲'
    } else if (['UserPromptSubmit','PreToolUse','PostToolUse'].includes(name)) {
      card.state = 'running'
      card.stage = 3
      card.activity = '已收到提示词'
      if (name === 'PreToolUse') card.activity = '正在调用 ' + (tool || '工具')
      if (name === 'PostToolUse') {
        card.tools = (card.tools || 0) + 1
        card.activity = (tool || '工具') + (data.toolError ? ' 返回错误' : ' 执行结束')
      }
    }
  }
  if (event === 'finished') card.reply = data.text
}

module.exports = { Board, preview, parsePrompts }
