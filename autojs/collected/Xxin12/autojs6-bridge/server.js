'use strict';
/*
 * autojs-bridge server
 * 把 AutoJs6 VSCode Extension 的服务端协议重写为独立 Node 服务，
 * 让 WorkBuddy 能"扮演" VS Code 扩展，使【原版官方 AutoJs6 App】的
 * "客户端模式"可以连上来，并支持下发脚本运行、回传日志、停止等。
 *
 * 端口：
 *   DEVICE_PORT  (默认 6347)  <- 手机 App "客户端模式" 连接这里
 *   CONTROL_PORT (默认 6348)  <- WorkBuddy / bridge.js 控制接口（本地）
 *
 * 协议（与原版 App 一致，参考 SuperMonster003/AutoJs6-VSCode-Extension）：
 *   帧: int32BE(length) + int32BE(type) + payload
 *     type=1 JSON, type=2 Bytes
 *   握手: App 发 {type:'hello', data:{device_id,device_name,app_version,app_version_code}}
 *         服务端校验 app_version_code >= REQUIRED_VERSION_CODE，回
 *         {type:'hello', data:{extensionVersion}}，否则带 errorMessage 断开
 *   命令: 服务端->App {type:'command', data:{command:'run'|'stop'|'save', id,name,script}}
 *   日志: App->服务端 {type:'log', data:{log}}
 */

const net = require('net');
const fs = require('fs');
const path = require('path');
const http = require('http');
const events = require('events');

const HEADER_SIZE = 8;
const TYPE_JSON = 1;
const TYPE_BYTES = 2;
const MAX_FRAME_SIZE = 64 * 1024 * 1024;

const DEVICE_PORT = parseInt(process.env.DEVICE_PORT || '6347', 10);
const CONTROL_PORT = parseInt(process.env.CONTROL_PORT || '6348', 10);
const REQUIRED_VERSION_CODE = parseInt(process.env.REQUIRED_VERSION_CODE || '3591', 10);
const EXTENSION_VERSION = process.env.EXTENSION_VERSION || '1.0.13';
const MAX_LOG_LINES = 2000;
const HTTP_PORT = parseInt(process.env.HTTP_PORT || '6349', 10);
const SCRIPT_ROOT = process.env.SCRIPT_ROOT || 'E:\\Autojs';
const bus = new events.EventEmitter();

const LOG_FILE = path.join(__dirname, 'runtime.log');

const devices = [];
let logs = [];
let logFd = null;
try { logFd = fs.openSync(LOG_FILE, 'a'); } catch (e) { /* ignore */ }

function logLine(text) {
  const ts = new Date().toISOString();
  const line = `[${ts}] ${text}\n`;
  if (logFd) { try { fs.writeSync(logFd, line); } catch (e) {} }
  console.log(text);
}

function appendLog(device, text) {
  const entry = { ts: Date.now(), device: device ? device.name : '?', log: text };
  logs.push(entry);
  if (logs.length > MAX_LOG_LINES) logs = logs.slice(-MAX_LOG_LINES);
  logLine(`[log][${device ? device.name : '?'}] ${text}`);
  bus.emit('log', entry);
}

function encodeFrame(type, obj) {
  const payload = Buffer.from(JSON.stringify(obj), 'utf8');
  const header = Buffer.allocUnsafe(HEADER_SIZE);
  header.writeInt32BE(payload.length, 0);
  header.writeInt32BE(type, 4);
  return Buffer.concat([header, payload]);
}

function sendJson(socket, obj) {
  if (socket && !socket.destroyed) {
    try { socket.write(encodeFrame(TYPE_JSON, obj)); } catch (e) {}
  }
}

let cmdId = 1;
function sendCommand(device, command, data) {
  data = data || {};
  sendJson(device.socket, { id: cmdId++, type: 'command', data: Object.assign({ command: command }, data) });
}

// -------------------- Device (手机 App 客户端模式) --------------------
class Device {
  constructor(socket) {
    this.socket = socket;
    this.id = null;
    this.name = 'unknown';
    this.versionName = '';
    this.versionCode = 0;
    this.attached = false;
    this.lastRunId = null;
    this.buffer = Buffer.alloc(0);

    socket.on('data', (chunk) => this.onData(chunk));
    socket.on('close', () => this.onClose());
    socket.on('error', (e) => logLine(`[device error] ${e.message}`));

    this.handshakeTimer = setTimeout(() => {
      if (!this.attached) {
        logLine('[handshake timeout] closing');
        try { this.socket.destroy(); } catch (e) {}
      }
    }, 5000);
  }

  onData(chunk) {
    this.buffer = Buffer.concat([this.buffer, chunk]);
    while (this.buffer.length >= HEADER_SIZE) {
      const len = this.buffer.readInt32BE(0);
      const type = this.buffer.readInt32BE(4);
      if ((type !== TYPE_JSON && type !== TYPE_BYTES) || len < 0 || len > MAX_FRAME_SIZE) {
        logLine(`[invalid frame] len=${len} type=${type}, destroy`);
        try { this.socket.destroy(); } catch (e) {}
        this.buffer = Buffer.alloc(0);
        return;
      }
      const total = HEADER_SIZE + len;
      if (this.buffer.length < total) break;
      const payload = this.buffer.slice(HEADER_SIZE, total);
      this.buffer = this.buffer.slice(total);
      if (type === TYPE_JSON) this.handleJson(payload);
      // TYPE_BYTES: 整目录项目同步帧，当前版本暂忽略
    }
  }

  handleJson(payload) {
    let msg;
    try { msg = JSON.parse(payload.toString('utf8')); } catch (e) { return; }
    if (!msg || !msg.type) return;
    switch (msg.type) {
      case 'hello':
        return this.onHello(msg.data || {});
      case 'log':
        return appendLog(this, (msg.data && msg.data.log) || '');
      case 'command':
        return logLine(`[device->bridge cmd] ${JSON.stringify(msg.data)}`);
      case 'bytes_command':
        return; // 项目同步回执，忽略
      default:
        return logLine(`[device msg] type=${msg.type}`);
    }
  }

  onHello(data) {
    const vc = parseInt(data.app_version_code, 10) || 0;
    if (vc < REQUIRED_VERSION_CODE) {
      const err = `AutoJs6 版本 ${data.app_version}(${vc}) 应不低于 ${REQUIRED_VERSION_CODE}`;
      logLine(`[hello rejected] ${err}`);
      sendJson(this.socket, { id: cmdId++, type: 'hello', data: { extensionVersion: EXTENSION_VERSION, errorMessage: err } });
      try { this.socket.destroy(); } catch (e) {}
      return;
    }
    this.id = data.device_id;
    this.name = data.device_name || 'unknown';
    this.versionName = data.app_version;
    this.versionCode = vc;
    this.attached = true;
    clearTimeout(this.handshakeTimer);
    sendJson(this.socket, { id: cmdId++, type: 'hello', data: { extensionVersion: EXTENSION_VERSION } });
    if (devices.indexOf(this) < 0) devices.push(this);
    logLine(`[device attached] ${this.name} (${this.versionName}/${vc}) id=${this.id}`);
    bus.emit('device', { event: 'attached', device: this.toInfo() });
  }

  onClose() {
    const i = devices.indexOf(this);
    if (i >= 0) devices.splice(i, 1);
    logLine(`[device detached] ${this.name}`);
    bus.emit('device', { event: 'detached', device: this.toInfo() });
  }

  toInfo() {
    return { id: this.id, name: this.name, version: this.versionName, versionCode: this.versionCode };
  }
}

const deviceServer = net.createServer((socket) => new Device(socket));
deviceServer.listen(DEVICE_PORT, () => {
  logLine(`[device server] listening on :${DEVICE_PORT}  (原版 App 客户端模式连接此端口)`);
});

// -------------------- Control interface (WorkBuddy / CLI) --------------------
function stopAllDevices() {
  // 协议：stop 需带 data.script（运行时的唯一 id，即文件路径）才能精确停止；
  // stopAll 无需 id，停止设备上全部脚本，作为兜底保证一定生效。
  devices.forEach((d) => {
    if (d.lastRunId) sendCommand(d, 'stop', { script: d.lastRunId });
    sendCommand(d, 'stopAll');
  });
  logLine('[stop] stop/stopAll sent to ' + devices.length + ' device(s)');
  return { ok: true };
}

function runScript(file, deviceId) {
  if (devices.length === 0) return { ok: false, error: 'no connected device' };
  let script;
  try { script = fs.readFileSync(file, 'utf8'); } catch (e) {
    return { ok: false, error: 'cannot read file: ' + file };
  }
  const name = path.basename(file);
  const targets = devices.filter((d) => !deviceId || d.id === deviceId);
  if (targets.length === 0) return { ok: false, error: 'device not found: ' + deviceId };
  targets.forEach((d) => { d.lastRunId = file; sendCommand(d, 'run', { id: file, name: name, script: script }); });
  logLine(`[run] ${name} -> ${targets.length} device(s)`);
  return { ok: true, sent: targets.length, file: file };
}

function handleControl(req) {
  switch (req.action) {
    case 'devices':
      return { ok: true, devices: devices.map((d) => d.toInfo()) };
    case 'run':
      return runScript(req.file, req.deviceId || null);
    case 'save': {
      if (devices.length === 0) return { ok: false, error: 'no connected device' };
      let script;
      try { script = fs.readFileSync(req.file, 'utf8'); } catch (e) {
        return { ok: false, error: 'cannot read file: ' + req.file };
      }
      devices.forEach((d) => sendCommand(d, 'save', { id: req.file, name: path.basename(req.file), script: script }));
      logLine(`[save] ${path.basename(req.file)} -> ${devices.length} device(s)`);
      return { ok: true, sent: devices.length };
    }
    case 'stop':
      return stopAllDevices();
    case 'logs':
      return { ok: true, logs: logs.slice(-(req.n || 50)) };
    default:
      return { ok: false, error: 'unknown action: ' + req.action };
  }
}

const controlServer = net.createServer((socket) => {
  let buf = Buffer.alloc(0);
  socket.on('data', (chunk) => {
    buf = Buffer.concat([buf, chunk]);
    let idx;
    while ((idx = buf.indexOf(0x0a)) >= 0) { // newline
      const line = buf.slice(0, idx).toString('utf8').trim();
      buf = buf.slice(idx + 1);
      if (!line) continue;
      let req;
      try { req = JSON.parse(line); } catch (e) {
        socket.write(JSON.stringify({ ok: false, error: 'bad json' }) + '\n');
        continue;
      }
      const res = handleControl(req);
      socket.write(JSON.stringify(res) + '\n');
    }
  });
  socket.on('error', () => {});
});
controlServer.listen(CONTROL_PORT, () => {
  logLine(`[control server] listening on :${CONTROL_PORT}  (WorkBuddy / bridge.js 控制接口)`);
});

// -------------------- HTTP / Web 管理控制台 (端口 6349) --------------------
const MIME = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'application/javascript; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.json': 'application/json; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon'
};
const PUBLIC_DIR = path.join(__dirname, 'public');

function safeResolve(rel) {
  const root = path.resolve(SCRIPT_ROOT);
  const abs = path.resolve(SCRIPT_ROOT, rel || '');
  if (abs !== root && !abs.startsWith(root + path.sep)) return null;
  return abs;
}

function listScripts(rel) {
  const abs = safeResolve(rel);
  if (!abs) return { ok: false, error: 'invalid path' };
  let entries;
  try { entries = fs.readdirSync(abs, { withFileTypes: true }); }
  catch (e) { return { ok: false, error: e.message }; }
  const dirs = [], files = [];
  for (const e of entries) {
    if (e.isDirectory()) dirs.push(e.name);
    else if (e.isFile() && e.name.toLowerCase().endsWith('.js')) files.push(e.name);
  }
  dirs.sort(); files.sort();
  const relBase = path.relative(SCRIPT_ROOT, abs).replace(/\\/g, '/');
  const items = [];
  for (const d of dirs) items.push({ type: 'dir', name: d + '/', rel: path.join(relBase, d).replace(/\\/g, '/') });
  for (const f of files) items.push({ type: 'file', name: f, rel: path.join(relBase, f).replace(/\\/g, '/') });
  return { ok: true, root: SCRIPT_ROOT, current: relBase, items: items };
}

function readBody(req) {
  return new Promise((resolve) => {
    let data = '';
    req.on('data', (c) => { data += c; if (data.length > 1e6) req.destroy(); });
    req.on('end', () => { try { resolve(JSON.parse(data || '{}')); } catch (e) { resolve({}); } });
    req.on('error', () => resolve({}));
  });
}

function httpJson(res, obj, code) {
  res.writeHead(code || 200, { 'Content-Type': 'application/json; charset=utf-8', 'Access-Control-Allow-Origin': '*' });
  res.end(JSON.stringify(obj));
}

function serveStatic(urlPath, res) {
  let rel = decodeURIComponent(urlPath);
  if (rel === '/' || rel === '') rel = '/index.html';
  const abs = path.normalize(path.join(PUBLIC_DIR, rel));
  if (!abs.startsWith(PUBLIC_DIR)) { res.writeHead(403); res.end('forbidden'); return; }
  fs.readFile(abs, (err, data) => {
    if (err) { res.writeHead(404); res.end('not found'); return; }
    const ext = path.extname(abs).toLowerCase();
    res.writeHead(200, { 'Content-Type': MIME[ext] || 'application/octet-stream' });
    res.end(data);
  });
}

const httpServer = http.createServer(async (req, res) => {
  const reqUrl = new URL(req.url, 'http://localhost');
  const p = reqUrl.pathname;

  if (p === '/api/devices') {
    return httpJson(res, { ok: true, devices: devices.map((d) => d.toInfo()) });
  }
  if (p === '/api/scripts') {
    return httpJson(res, listScripts(reqUrl.searchParams.get('path') || ''));
  }
  if (p === '/api/logs') {
    const n = parseInt(reqUrl.searchParams.get('n') || '50', 10);
    return httpJson(res, { ok: true, logs: logs.slice(-n) });
  }
  if (p === '/api/logs/stream') {
    res.writeHead(200, {
      'Content-Type': 'text/event-stream; charset=utf-8',
      'Cache-Control': 'no-cache',
      Connection: 'keep-alive',
      'Access-Control-Allow-Origin': '*'
    });
    res.write('retry: 3000\n\n');
    const onLog = (e) => { try { res.write(`data: ${JSON.stringify(e)}\n\n`); } catch (err) {} };
    logs.slice(-50).forEach(onLog);
    bus.on('log', onLog);
    req.on('close', () => bus.removeListener('log', onLog));
    return;
  }
  if (p === '/api/run' && req.method === 'POST') {
    const body = await readBody(req);
    const file = body.file;
    if (!file) return httpJson(res, { ok: false, error: 'missing file' }, 400);
    let abs = path.isAbsolute(file) ? path.resolve(file) : path.join(SCRIPT_ROOT, file);
    const root = path.resolve(SCRIPT_ROOT);
    if (abs !== root && !abs.startsWith(root + path.sep)) return httpJson(res, { ok: false, error: 'path not under root' }, 400);
    return httpJson(res, runScript(abs, body.deviceId || null));
  }
  if (p === '/api/stop' && req.method === 'POST') {
    return httpJson(res, stopAllDevices());
  }
  if (p.startsWith('/api/')) {
    return httpJson(res, { ok: false, error: 'unknown api: ' + p }, 404);
  }
  return serveStatic(p, res);
});

httpServer.listen(HTTP_PORT, () => {
  logLine(`[http server] listening on :${HTTP_PORT}  (Web 管理控制台 http://localhost:${HTTP_PORT})`);
});

process.on('SIGINT', () => { logLine('[shutdown]'); process.exit(0); });
