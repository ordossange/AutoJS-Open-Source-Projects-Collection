const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')
const { spawn, spawnSync } = require('node:child_process')
const { once } = require('node:events')
const { monitor } = require('./monitor')
const { normalize } = require('./hook')

const sample = (status = 'WaitingInput', idle = true) => ({ event: 'sample', status, idle, sessionId: 'A' })
const hook = (name, props = {}) => ({ event: 'hook', sessionId: 'A', name, ...props })

test('空闲的未知会话不能触发成功，过滤其他会话', () => {
  const read = monitor('A')
  assert.equal(read(sample(), 0).event, 'state')
  assert.equal(read(hook('Stop', { sessionId: 'B' }), 1), undefined)
  assert.equal(read(sample(), 5000), undefined)
})

test('看到运行再持续空闲但未收到 Hook，报告未核实', () => {
  const read = monitor('A')
  read(sample('Running', false), 0)
  read(sample(), 1000)
  assert.equal(read(sample(), 2000), undefined)
  assert.equal(read(sample(), 3000).event, 'idle_unverified')
})

test('等待确认不判完成，工具继续执行后旧 Stop 失效', () => {
  const read = monitor('A')
  read(hook('UserPromptSubmit'), 0)
  assert.equal(read(hook('Notification', { type: 'permission_prompt' }), 1).event, 'needs_input')
  read(sample(), 2)
  assert.equal(read(sample(), 4000), undefined)
  read(hook('Stop', { text: 'old' }), 4050)
  read(hook('PreToolUse'), 4100)
  read(sample(), 4200)
  assert.equal(read(sample(), 6400).event, 'idle_unverified')
})

test('异常状态和工具失败信号独立报告，排除工具原文及提示词', () => {
  assert.equal(monitor('A')(sample('Disabled')).event, 'error')
  const event = normalize({ hook_event_name: 'PostToolUse', session_id: 'A', prompt: 'secret',
    tool_input: 'secret', tool_response: { success: false, output: 'secret' } })
  assert.equal(event.toolError, true)
  assert.ok(!JSON.stringify(event).includes('secret'))
})

// Start the real CLI and bridge with an in-memory substitute for vscode.
// An isolated HOME and empty PATH prevent the tests from opening TRAE.
async function fixture(t, mode) {
  const dir = fs.mkdtempSync(path.join('/tmp', 'trae-test-'))
  t.after(() => fs.rmSync(dir, { recursive: true, force: true }))
  const env = { ...process.env, HOME: dir, PATH: '', MODE: mode }
  const args = ['trae-auto.js', 'run', dir, '-', '--timeout', '6']
  const child = spawn(process.execPath, args, { env, cwd: __dirname })
  const done = once(child, 'close')
  child.stdin.end('test\n中文')
  let stdout = ''
  child.stdout.setEncoding('utf8').on('data', chunk => { stdout += chunk })
  await Promise.race([once(child.stdout, 'data'), done.then(() => { throw Error('CLI exited before ready') })])
  const stub = `
    const Module = require('node:module')
    const old = Module._load
    const names = ['icube.chat.sendToAgentNonBlocking', 'icube.chat.getWindowTaskState', 'icube.chat.getSessionRunningStatus']
    let sent = false, polls = 0
    const vscode = {
      workspace: { isTrusted: true, workspaceFolders: [{uri:{scheme:'file', fsPath: process.env.HOME}}] },
      commands: {
        getCommands: async () => names,
        executeCommand: async (name, arg, options) => {
          if (name === names[1]) return { idle: process.env.MODE !== 'busy' && (!sent || polls > 1) }
          if (name === names[0]) {
            if (sent || !options.newSession || arg[0] !== 'test\\n中文') throw Error('bad send')
            sent = true
            if (process.env.MODE === 'disconnect') process.exit(0)
            return {sessionId:'A'}
          }
          if (name !== names[2] || arg.sessionId !== 'A') throw Error('bad monitor')
          return ++polls === 1 ? 'Running' : 'WaitingInput'
        }
      }
    }
    Module._load = (name, ...rest) => name === 'vscode' ? vscode : old(name, ...rest)
    require('./bridge/extension').activate({subscriptions:[]})
  `
  const host = spawn(process.execPath, ['-e', stub], { env, cwd: __dirname })
  t.after(() => { host.kill(); child.kill() })
  if (mode === 'ok') {
    for (let i = 0; i < 80 && !stdout.includes('submitted'); i++) {
      await new Promise(resolve => setTimeout(resolve, 10))
    }
    const config = JSON.parse(spawnSync(process.execPath, ['trae-auto.js', 'hooks'], { env, cwd: __dirname }).stdout)
    for (const event of ['Stop', 'Notification']) {
      const command = config.hooks[event][0].hooks[0].command
      const result = spawnSync('/bin/sh', ['-c', command], { env, cwd: dir,
        input: JSON.stringify({ cwd: dir, session_id: 'A', hook_event_name: event,
          last_assistant_message: 'OK', notification_type: 'idle_prompt' }) })
      assert.equal(result.status, 0)
    }
  }
  const [code] = await done
  return { code, events: stdout.trim().split('\n').map(line => JSON.parse(line)) }
}

test('CLI、扩展和 Hook 实际通信，模拟 TRAE 接收多行提示词并完成', async t => {
  const { code, events } = await fixture(t, 'ok')
  assert.equal(code, 0, JSON.stringify(events))
  assert.equal(events.filter(e => e.event === 'submitted').length, 1)
  assert.equal(events.at(-1).event, 'finished')
  assert.equal(events.at(-1).text, 'OK')
  assert.equal(events.at(-1).notified, true)
})

for (const mode of ['busy', 'disconnect']) {
  test('异常退出 ' + mode, async t => {
    const { code, events } = await fixture(t, mode)
    assert.equal(code, 1)
    assert.match(events.at(-1).message, mode === 'busy' ? /已有任务/ : /断开/)
  })
}

test('新窗口模式拒绝同项目旧宿主，只有匹配窗口能接收提示词', async t => {
  const dir = fs.mkdtempSync('/tmp/trae-fresh-')
  t.after(() => fs.rmSync(dir,{recursive:true,force:true}))
  const project = fs.realpathSync(dir)
  const env = {...process.env, HOME:dir, PATH:dir}
  const bin = path.join(dir,'trae-cn')
  // Stand in for the TRAE launcher; first try to claim this job from a stale host.
  fs.symlinkSync(process.execPath,path.join(dir,'node'))
  const launcher = `#!/usr/bin/env node
    const fs=require('node:fs'), net=require('node:net'), path=require('node:path')
    const args=process.argv.slice(2)
    const target=args.at(-1)
    const windowId=path.basename(path.dirname(target))
    const project=JSON.parse(fs.readFileSync(target)).folders[0].path
    if(!args.includes('--new-window') || !args.includes('--extensionDevelopmentPath='+path.dirname(target))) process.exit(5)
    const address=require(${JSON.stringify(path.join(__dirname,'bridge/paths'))}).socketPath(project)
    function hello(id) {
      const socket=net.createConnection(address)
      socket.on('connect',()=>socket.write(JSON.stringify({event:'hello',windowId:id,project,trusted:true})+'\\n'))
      return socket
    }
    const stale=hello('old')
    stale.on('data',()=>fs.writeFileSync(path.join(project,'stale'),'leaked'))
    stale.on('close',()=>{
      const fresh=hello(windowId)
      fresh.once('data',line=>{
        const req=JSON.parse(line)
        if(req.windowId!==windowId || req.prompt!=='hello') process.exit(6)
        fresh.write(JSON.stringify({event:'submitted',sessionId:'s'})+'\\n')
        fresh.end(JSON.stringify({event:'error',message:'fixture complete'})+'\\n')
      })
    })
  `
  fs.writeFileSync(bin,launcher,{mode:0o700})
  const ids=new Set()
  for(let n=0;n<2;n++){
    const result=spawnSync(process.execPath,['trae-auto.js','run',dir,'hello','--fresh','--timeout','5'],{env,cwd:__dirname,encoding:'utf8'})
    const events=result.stdout.trim().split('\n').map(line=>JSON.parse(line))
    assert.equal(events.at(-1).message,'fixture complete',result.stdout+result.stderr)
    const sent=events.filter(e=>e.event==='submitted')
    assert.equal(sent.length,1)
    ids.add(sent[0].windowId)
    assert.ok(!fs.existsSync(path.join(project,'stale')))
  }
  assert.equal(ids.size,2)
})
