'use strict';
/*
 * autojs-bridge CLI 控制端
 * 用法:
 *   node bridge.js start          启动常驻服务 (后台)
 *   node bridge.js run <file.js>  把脚本下发到已连设备运行
 *   node bridge.js stop           停止设备上的运行
 *   node bridge.js devices        列出已连接设备
 *   node bridge.js logs [n]        读取最近 n 条日志 (默认 50)
 *   node bridge.js logfile        打印日志文件路径
 */

const net = require('net');
const path = require('path');

const CONTROL_PORT = parseInt(process.env.CONTROL_PORT || '6348', 10);
const ACTION = process.argv[2];

function send(req) {
  return new Promise((resolve, reject) => {
    const socket = net.connect(CONTROL_PORT, '127.0.0.1', () => {
      socket.write(JSON.stringify(req) + '\n');
    });
    let buf = '';
    socket.on('data', (c) => {
      buf += c.toString('utf8');
      let i;
      while ((i = buf.indexOf('\n')) >= 0) {
        const line = buf.slice(0, i);
        buf = buf.slice(i + 1);
        if (line.trim()) {
          try { resolve(JSON.parse(line)); } catch (e) { reject(e); }
        }
      }
    });
    socket.on('error', (e) => reject(e));
    socket.on('close', () => { if (!buf.trim()) reject(new Error('no response')); });
  });
}

async function main() {
  if (ACTION === 'start') {
    const { spawn } = require('child_process');
    const serverPath = path.join(__dirname, 'server.js');
    const child = spawn(process.execPath, [serverPath], { detached: true, stdio: 'ignore' });
    child.unref();
    console.log('autojs-bridge server started (pid ' + child.pid + ')');
    return;
  }
  if (ACTION === 'run') {
    const file = process.argv[3];
    if (!file) { console.error('usage: bridge run <file.js>'); process.exit(1); }
    const res = await send({ action: 'run', file: path.resolve(file) });
    console.log(JSON.stringify(res));
    return;
  }
  if (ACTION === 'save') {
    const file = process.argv[3];
    if (!file) { console.error('usage: bridge save <file.js>'); process.exit(1); }
    const res = await send({ action: 'save', file: path.resolve(file) });
    console.log(JSON.stringify(res));
    return;
  }
  if (ACTION === 'stop') {
    console.log(JSON.stringify(await send({ action: 'stop' })));
    return;
  }
  if (ACTION === 'devices') {
    console.log(JSON.stringify(await send({ action: 'devices' }), null, 2));
    return;
  }
  if (ACTION === 'logs') {
    const n = parseInt(process.argv[3] || '50', 10);
    console.log(JSON.stringify(await send({ action: 'logs', n: n }), null, 2));
    return;
  }
  if (ACTION === 'logfile') {
    console.log(path.join(__dirname, 'runtime.log'));
    return;
  }
  console.error('usage: bridge <start|run|stop|devices|logs|logfile>');
  process.exit(1);
}

main().catch((e) => { console.error('error:', e.message || e); process.exit(1); });
