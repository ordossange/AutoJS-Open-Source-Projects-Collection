const vscode = require('vscode')
const fs = require('node:fs')
const net = require('node:net')
const path = require('node:path')
const windowId = path.basename(__dirname)
function matchesWindow(expected) {
  if (!expected) return true
  const file = vscode.workspace.workspaceFile
  return expected === windowId && file?.scheme === 'file' && path.dirname(file.fsPath) === __dirname
}
const { socketPath } = require('./paths')

const commands = {
  send: 'icube.chat.sendToAgentNonBlocking',
  status: 'icube.chat.getSessionRunningStatus',
  window: 'icube.chat.getWindowTaskState'
}

function root() {
  const folders = vscode.workspace.workspaceFolders
  if (folders?.length === 1 && folders[0].uri.scheme === 'file') {
    return fs.realpathSync(folders[0].uri.fsPath)
  }
}

const wait = ms => new Promise(resolve => setTimeout(resolve, ms))
const execute = (name, ...args) => vscode.commands.executeCommand(commands[name], ...args)

async function handle(project, request, socket, emit) {
  const available = await vscode.commands.getCommands()
  const missing = Object.values(commands).filter(name => !available.includes(name))
  if (missing.length) throw Error('缺少 TRAE 命令 ' + missing.join(', '))
  if (!matchesWindow(request.windowId) || project !== root() || request.project !== project) throw Error('工作区不匹配')
  if (request.op === 'doctor') {
    emit({ event: 'ready', trusted: vscode.workspace.isTrusted, ...await execute('window') })
    return
  }
  let sessionId = request.sessionId
  if (request.op === 'run') {
    if (!vscode.workspace.isTrusted) throw Error('请先在 TRAE 中检查并信任该工作区')
    if (!(await execute('window'))?.idle) throw Error('窗口已有任务，请等待或检查 TRAE')
    if (socket.destroyed || !matchesWindow(request.windowId) || project !== root() || !vscode.workspace.isTrusted) return
    const submitted = await execute('send', [request.prompt], { newSession: true })
    sessionId = submitted?.sessionId
    if (!sessionId) throw Error('未收到会话 ID，发送结果未知，请勿自动重试')
    emit({ event: 'submitted', sessionId })
  } else if (request.op !== 'watch' || !sessionId) {
    throw Error('无效操作')
  }
  while (!socket.destroyed) {
    if (project !== root()) throw Error('工作区已切换')
    const status = await execute('status', { sessionId })
    const { idle } = await execute('window')
    emit({ event: 'sample', sessionId, status, idle })
    await wait(400)
  }
}

exports.activate = function (context) {
  // Only the CLI listens. A development window can reconnect for a later run.
  let active
  function connect() {
    if (active) return
    let project, address
    try {
      project = root()
      if (!project) return
      address = socketPath(project)
      if (!fs.existsSync(address)) return
    } catch { return }
    const socket = active = net.createConnection(address)
    const emit = data => socket.write(JSON.stringify(data) + '\n')
    socket.on('error', () => socket.destroy())
    socket.on('close', () => { active = undefined })
    socket.once('connect', () => emit({ event: 'hello', project, hostPid: process.pid, windowId: matchesWindow(windowId) ? windowId : undefined, trusted: vscode.workspace.isTrusted }))
    let line = ''
    function read(chunk) {
      line += chunk
      if (!line.includes('\n')) return
      socket.off('data', read)
      Promise.resolve().then(() => handle(project, JSON.parse(line), socket, emit))
        .catch(error => emit({ event: 'error', message: error.message }))
        .finally(() => socket.end())
    }
    socket.setEncoding('utf8').on('data', read)
  }
  const timer = setInterval(connect, 700)
  context.subscriptions.push({ dispose() { clearInterval(timer); active?.destroy() } })
  connect()
}
