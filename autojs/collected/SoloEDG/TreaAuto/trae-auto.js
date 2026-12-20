#!/usr/bin/env node
const fs = require('node:fs')
const net = require('node:net')
const path = require('node:path')
const { randomUUID } = require('node:crypto')
const { spawn } = require('node:child_process')
const { parseArgs } = require('node:util')
const { home, socketPath } = require('./bridge/paths')
const { monitor } = require('./monitor')

// TRAE reuses a development window by extension path even for a different
// folder. Give each project a stable development path of its own.
function prepareBridge(address, project, windowId) {
  const dest = windowId ? path.join(home, 'windows', windowId) : address.slice(0, -'.sock'.length)
  fs.mkdirSync(dest, { recursive: true, mode: 0o700 })
  for (const name of ['paths.js', 'extension.js', 'package.json']) {
    const source = path.join(__dirname, 'bridge', name)
    fs.copyFileSync(source, path.join(dest, name))
  }
  if (!windowId) return { dest, target: project }
  // A unique workspace URI avoids TRAE focusing an existing folder window.
  const target = path.join(dest, path.basename(project) + '.code-workspace')
  fs.writeFileSync(target, JSON.stringify({ folders: [{ path: project }] }), { flag: 'wx' })
  return { dest, target }
}

function hookConfig() {
  const quote = value => "'" + value.replaceAll("'", "'\\''") + "'"
  const command = [process.execPath, path.join(__dirname, 'hook.js')].map(quote).join(' ')
  const names = ['UserPromptSubmit', 'PreToolUse', 'PostToolUse', 'Stop', 'Notification']
  return { version: 1, hooks: Object.fromEntries(names.map(name =>
    [name, [{ hooks: [{ type: 'command', command, timeout: 3 }] }]])) }
}

function main() {
  const { values, positionals: [op, dir, arg, ...rest] } = parseArgs({
    allowPositionals: true, options: { fresh: { type: 'boolean' }, window: { type: 'string' }, timeout: { type: 'string', default: '600' }, help: { type: 'boolean' } }
  })
  if (values.help || !op) {
    console.log('node trae-auto.js doctor <项目目录> | run <项目目录> <提示词或 -> | watch <项目目录> <会话ID> | init <项目目录> | hooks [--timeout 秒] [--fresh] [--window 窗口ID]')
    return
  }
  if (op === 'hooks') return console.log(JSON.stringify(hookConfig(), null, 2))
  if (!['doctor','run','watch','init'].includes(op) || !dir || rest.length || (['doctor','init'].includes(op) ? arg : !arg)) {
    throw Error('参数有误，请使用 --help')
  }
  const timeout = Number(values.timeout)
  if (!Number.isInteger(timeout) || timeout < 1 || timeout > 86400) throw Error('超时范围为 1 到 86400 秒')
  const project = fs.realpathSync(dir)
  if (!fs.statSync(project).isDirectory()) throw Error('项目路径应为目录')
  if (op === 'init') {
    const folder = path.join(project, '.trae')
    fs.mkdirSync(folder, { recursive: true })
    if (!fs.lstatSync(folder).isDirectory()) throw Error('不写入符号链接目录')
    const target = path.join(folder, 'hooks.json')
    fs.writeFileSync(target, JSON.stringify(hookConfig(), null, 2) + '\n', { flag: 'wx', mode: 0o600 })
    console.log(JSON.stringify({ event: 'created', target, message: '请在 TRAE 中检查并启用项目 Hook' }))
    return
  }
  const prompt = op === 'run' ? (arg === '-' ? fs.readFileSync(0, 'utf8') : arg) : undefined
  if (op === 'run' && !prompt.trim()) throw Error('提示词为空')
  if (values.window && (op !== 'watch' || !/^[0-9a-f-]{36}$/.test(values.window))) throw Error('窗口 ID 仅用于继续监听')
  if (values.fresh && op === 'watch') throw Error('继续监听需要连接原窗口')
  const windowId = values.fresh ? randomUUID() : values.window
  const request = { op, project, prompt, windowId, sessionId: op === 'watch' ? arg : undefined }
  fs.mkdirSync(home, { recursive: true, mode: 0o700 })
  const stat = fs.lstatSync(home)
  if (!stat.isDirectory() || stat.uid !== process.getuid() || (stat.mode & 0o077)) {
    throw Error('请检查 ~/.trae-auto，应为当前用户独享的目录')
  }
  const address = socketPath(project)
  if (Buffer.byteLength(address) >= 104) throw Error('Unix socket 路径过长')
  let bridge, closed = false, sessionId = request.sessionId, ingest, launchTimer, deadline, waitingTrust = false
  const pending = []
  const clients = new Set()
  const log = obj => console.log(JSON.stringify({ time: new Date().toISOString(), project, sessionId, windowId, ...obj }))
  function end(code, obj) {
    if (closed) return
    closed = true
    log(obj)
    process.exitCode = code
    clearTimeout(launchTimer)
    clearTimeout(deadline)
    for (const socket of clients) socket.destroy()
    if (server.listening) server.close()
  }
  const fail = message => end(1, { event: 'error', message })
  function receive(data) {
    const out = ingest?.(data)
    if (!out) return
    if (out.event === 'finished') end(0, out)
    else if (out.event === 'idle_unverified') end(3, out)
    else if (out.event === 'error') fail(out.message)
    else log(out)
  }
  function onMessage(socket, data) {
    if (closed) return
    if (data.event === 'hook') {
      if (ingest) receive(data)
      else if (bridge && pending.length < 32) pending.push(data)
      return
    }
    if (data.event === 'hello') {
      if (bridge || data.project !== project || (windowId && data.windowId !== windowId)) return socket.destroy()
      clearTimeout(launchTimer)
      if (op === 'run' && !data.trusted) {
        if (!waitingTrust) log({ event: 'waiting_trust', message: '请在 TRAE 中核对项目和信任提示，信任后会自动发送' })
        waitingTrust = true
        return socket.end()
      }
      bridge = socket
      log({ event: 'connected', trusted: data.trusted, hostPid: data.hostPid })
      if (op === 'watch') ingest = monitor(sessionId)
      socket.write(JSON.stringify(request) + '\n')
      return
    }
    if (socket !== bridge) return
    if (data.event === 'error') return fail(data.message)
    if (data.event === 'ready') return end(0, data)
    if (data.event === 'submitted') {
      sessionId = data.sessionId
      ingest = monitor(sessionId)
      log(data)
      for (const item of pending.splice(0)) receive(item)
    }
    if (data.event === 'sample') receive(data)
  }
  const server = net.createServer(socket => {
    clients.add(socket)
    socket.on('error', () => socket.destroy())
    socket.on('close', () => {
      clients.delete(socket)
      if (socket === bridge && !closed) fail('扩展断开，任务状态未知，请检查 TRAE')
    })
    let raw = ''
    socket.setEncoding('utf8').on('data', chunk => {
      raw += chunk
      while (raw.includes('\n')) {
        const index = raw.indexOf('\n')
        const line = raw.slice(0, index)
        raw = raw.slice(index + 1)
        try { onMessage(socket, JSON.parse(line)) } catch { socket.destroy(); return }
      }
    })
  })
  server.on('error', err => fail(err.code === 'EADDRINUSE' ? '同一项目已有监听器或残留 socket ' + address : err.message))
  server.listen(address, () => {
    log({ event: 'listening', op })
    deadline = setTimeout(() => end(124, { event: 'timeout', message: bridge
      ? '监听超时，TRAE 任务可能仍在运行' : waitingTrust ? '未获得工作区信任，未发送' : '未连接扩展，请检查工作区、信任提示和已打开的同项目窗口' }), timeout * 1000)
    if (values.window) {
      launchTimer = setTimeout(() => fail('找不到原会话的窗口，请确认原 TRAE 窗口仍然打开'), 15000)
      return
    }
    launchTimer = setTimeout(() => {
      log({ event: 'opening' })
      let extension
      try { extension = prepareBridge(address, project, windowId) } catch (error) { return fail(error.message) }
      const child = spawn('trae-cn', ['--mode','ide','--new-window','--extensionDevelopmentPath=' + extension.dest, extension.target],
        { stdio: 'ignore' })
      child.on('error', err => fail(err.message))
      child.on('exit', code => { if (code && !bridge) fail('trae-cn 退出码 ' + code) })
      child.unref()
    }, values.fresh ? 0 : 1100)
  })
  process.once('SIGINT', () => end(130, { event: 'detached' }))
  process.once('SIGTERM', () => end(143, { event: 'detached' }))
}

module.exports = { hookConfig }
if (require.main === module) try { main() } catch (error) { console.error(error.message); process.exitCode = 1 }
