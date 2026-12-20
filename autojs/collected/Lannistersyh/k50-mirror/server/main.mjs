/**
 * Mac local HTTP + WebSocket bridge server coordinating PhoneClient, config, screenshots, and UI.
 */
import http from 'node:http';
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import {
  DEFAULT_HTTP_PORT,
  DEFAULT_REVERSE_TCP_PORT,
  DEFAULT_TCP_PORT,
  STREAM_PRESETS,
} from '../shared/protocol.mjs';
import { PhoneClient, getLocalLanIps } from './phone-client.mjs';
import { acceptWebSocketUpgrade } from './ws-server.mjs';
import { renderPhoneSetupHtml } from './phone-setup-page.mjs';
import { buildBundles } from '../scripts/build-autojs6-bundle.mjs';
import { startDemoPhone } from './demo-phone.mjs';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PROJECT_ROOT = path.resolve(__dirname, '..');
const RENDERER_DIR = path.join(PROJECT_ROOT, 'renderer');
const DIST_DIR = path.join(PROJECT_ROOT, 'dist');

const CONFIG_DIR = path.join(os.homedir(), '.k50-mirror');
const CONFIG_FILE = path.join(CONFIG_DIR, 'config.json');

const MIME_TYPES = {
  '.html': 'text/html; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.js': 'application/javascript; charset=utf-8',
  '.mjs': 'application/javascript; charset=utf-8',
  '.json': 'application/json; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.png': 'image/png',
};

function loadConfig() {
  const defaults = {
    lastHost: '',
    lastPort: DEFAULT_TCP_PORT,
    lastPin: '',
    preset: 'smooth',
    alwaysOnTop: false,
    naturalScroll: true,
    showBezel: true,
    reverseListen: false,
  };
  try {
    if (fs.existsSync(CONFIG_FILE)) {
      return { ...defaults, ...JSON.parse(fs.readFileSync(CONFIG_FILE, 'utf8')) };
    }
  } catch (_) {}
  return defaults;
}

function saveConfig(next) {
  try {
    fs.mkdirSync(CONFIG_DIR, { recursive: true });
    fs.writeFileSync(CONFIG_FILE, JSON.stringify(next, null, 2), 'utf8');
  } catch (_) {}
}

function formatStamp() {
  const d = new Date();
  const pad = (n) => String(n).padStart(2, '0');
  return `${d.getFullYear()}${pad(d.getMonth() + 1)}${pad(d.getDate())}_${pad(d.getHours())}${pad(d.getMinutes())}${pad(d.getSeconds())}`;
}

export async function startMirrorServer({
  httpPort = DEFAULT_HTTP_PORT,
  demo = false,
  host = '0.0.0.0',
  onUiCommand,
} = {}) {
  // Ensure AutoJs6 bundles exist and stay fresh
  buildBundles();

  let config = loadConfig();
  const phoneClient = new PhoneClient();
  const wsClients = new Set();
  let demoInstance = null;

  const broadcastJson = (obj) => {
    const str = JSON.stringify(obj);
    for (const ws of wsClients) ws.sendText(str);
  };

  phoneClient.on('state', (snap) => broadcastJson({ type: 'state', data: snap }));
  phoneClient.on('telemetry', (snap) => broadcastJson({ type: 'telemetry', data: snap }));
  phoneClient.on('discovered', (list) => broadcastJson({ type: 'discovered', data: list }));
  phoneClient.on('error_notice', (msg) => broadcastJson({ type: 'toast', level: 'error', message: msg }));
  phoneClient.on('status_event', (ev) => broadcastJson({ type: 'status_event', data: ev }));
  phoneClient.on('clipboard', (text) => broadcastJson({ type: 'clipboard', text }));
  phoneClient.on('ack', (ack) => broadcastJson({ type: 'ack', data: ack }));

  phoneClient.on('frame', (frame) => {
    if (wsClients.size === 0) return;
    // Binary WS frame: [0x01][u16 devW][u16 devH][u16 streamW][u16 streamH][u8 rot][u8 flags][u32 seq][imgBytes...]
    const hdr = Buffer.allocUnsafe(15);
    hdr.writeUInt8(0x01, 0);
    hdr.writeUInt16BE(frame.devW, 1);
    hdr.writeUInt16BE(frame.devH, 3);
    hdr.writeUInt16BE(frame.streamW, 5);
    hdr.writeUInt16BE(frame.streamH, 7);
    hdr.writeUInt8(frame.rotation, 9);
    hdr.writeUInt8(frame.flags, 10);
    hdr.writeUInt32BE(frame.seq, 11);
    const packet = Buffer.concat([hdr, frame.jpeg]);
    for (const ws of wsClients) ws.sendBinary(packet);
  });

  if (config.reverseListen && config.lastPin) {
    phoneClient.startReverseServer(config.lastPin, DEFAULT_REVERSE_TCP_PORT);
  }

  const saveDesktopScreenshot = async () => {
    if (!phoneClient.lastFrame || !phoneClient.lastFrame.jpeg?.length) {
      throw new Error('当前还没有收到手机画面');
    }
    const img = phoneClient.lastFrame.jpeg;
    const isPng = img.length >= 4 && img[0] === 0x89 && img[1] === 0x50;
    const ext = isPng ? 'png' : 'jpg';
    const desktopDir = path.join(os.homedir(), 'Desktop');
    fs.mkdirSync(desktopDir, { recursive: true });
    const filename = `K50截图_${formatStamp()}.${ext}`;
    const outPath = path.join(desktopDir, filename);
    await fs.promises.writeFile(outPath, img);
    return { filename, path: outPath };
  };

  const handleWsCommand = async (ws, msg) => {
    if (!msg || typeof msg !== 'object') return;
    const cmd = msg.type;

    if (cmd === 'discover') {
      const list = await phoneClient.discoverDevices();
      ws.sendJson({ type: 'discovered', data: list });
    } else if (cmd === 'connect') {
      const targetHost = String(msg.host || '').trim();
      const targetPort = Number(msg.port) || DEFAULT_TCP_PORT;
      const targetPin = String(msg.pin || '').trim();
      config = { ...config, lastHost: targetHost, lastPort: targetPort, lastPin: targetPin };
      saveConfig(config);
      phoneClient.connect({ host: targetHost, port: targetPort, pin: targetPin, autoReconnect: true });
    } else if (cmd === 'disconnect') {
      phoneClient.disconnect({ keepTarget: false });
    } else if (cmd === 'start_demo') {
      if (!demoInstance) {
        demoInstance = await startDemoPhone({ port: 0, pin: '123456' });
      }
      phoneClient.connect({ host: '127.0.0.1', port: demoInstance.port, pin: demoInstance.pin, autoReconnect: false });
    } else if (cmd === 'stop_demo') {
      phoneClient.disconnect({ keepTarget: false });
      if (demoInstance) {
        await demoInstance.close();
        demoInstance = null;
      }
    } else if (cmd === 'touch') {
      phoneClient.sendTouch(msg.data);
    } else if (cmd === 'nav') {
      phoneClient.sendNav(msg.action);
    } else if (cmd === 'text') {
      phoneClient.sendText(msg.data);
    } else if (cmd === 'stream_cfg') {
      const preset = STREAM_PRESETS[msg.preset] || msg.data || STREAM_PRESETS.smooth;
      if (msg.preset && STREAM_PRESETS[msg.preset]) {
        config = { ...config, preset: msg.preset };
        saveConfig(config);
      }
      phoneClient.sendStreamConfig(preset);
    } else if (cmd === 'clipboard_set') {
      phoneClient.sendClipboard('set', msg.text || '');
    } else if (cmd === 'clipboard_get') {
      phoneClient.sendClipboard('get');
    } else if (cmd === 'script_cmd') {
      phoneClient.sendScriptCommand(msg.action, msg.extra || {});
    } else if (cmd === 'save_screenshot') {
      try {
        const res = await saveDesktopScreenshot();
        ws.sendJson({ type: 'toast', level: 'success', message: `已保存截图到桌面：${res.filename}`, path: res.path });
      } catch (e) {
        ws.sendJson({ type: 'toast', level: 'error', message: e.message });
      }
    } else if (cmd === 'update_ui_prefs') {
      config = { ...config, ...msg.prefs };
      saveConfig(config);
      if (msg.prefs && typeof msg.prefs.reverseListen === 'boolean') {
        if (msg.prefs.reverseListen) {
          phoneClient.startReverseServer(config.lastPin || '123456', DEFAULT_REVERSE_TCP_PORT);
        } else {
          phoneClient.stopReverseServer();
        }
      }
      if (onUiCommand) onUiCommand(msg.prefs);
      broadcastJson({ type: 'config', data: config });
    }
  };

  const server = http.createServer(async (req, res) => {
    const reqUrl = new URL(req.url || '/', 'http://127.0.0.1');
    const pathname = reqUrl.pathname;

    if (req.method === 'GET' && pathname === '/api/info') {
      const lanIps = getLocalLanIps();
      res.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8' });
      res.end(
        JSON.stringify({
          config,
          status: phoneClient.getStatusSnapshot(),
          lanIps,
          httpPort: server.address().port,
          reversePort: DEFAULT_REVERSE_TCP_PORT,
        })
      );
      return;
    }

    if (req.method === 'GET' && pathname === '/phone') {
      const lanIps = getLocalLanIps();
      const singleJs = fs.readFileSync(path.join(DIST_DIR, 'k50-mirror-single.js'), 'utf8');
      const html = renderPhoneSetupHtml({
        macIp: lanIps[0]?.address || '127.0.0.1',
        httpPort: server.address().port,
        reversePort: DEFAULT_REVERSE_TCP_PORT,
        singleJsText: singleJs,
      });
      res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
      res.end(html);
      return;
    }

    if (req.method === 'GET' && pathname === '/download/k50-mirror-single.js') {
      const fp = path.join(DIST_DIR, 'k50-mirror-single.js');
      res.writeHead(200, {
        'Content-Type': 'application/javascript; charset=utf-8',
        'Content-Disposition': 'attachment; filename="k50-mirror-single.js"',
      });
      fs.createReadStream(fp).pipe(res);
      return;
    }

    if (req.method === 'GET' && pathname === '/download/k50-mirror-autojs6.zip') {
      const fp = path.join(DIST_DIR, 'k50-mirror-autojs6.zip');
      res.writeHead(200, {
        'Content-Type': 'application/zip',
        'Content-Disposition': 'attachment; filename="k50-mirror-autojs6.zip"',
      });
      fs.createReadStream(fp).pipe(res);
      return;
    }

    if (req.method === 'POST' && pathname === '/api/screenshot') {
      try {
        const saved = await saveDesktopScreenshot();
        res.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8' });
        res.end(JSON.stringify({ ok: true, ...saved }));
      } catch (e) {
        res.writeHead(400, { 'Content-Type': 'application/json; charset=utf-8' });
        res.end(JSON.stringify({ ok: false, error: e.message }));
      }
      return;
    }

    if (req.method === 'POST' && pathname === '/api/upload') {
      const rawName = decodeURIComponent(String(req.headers['x-filename'] || 'upload.bin'));
      const chunks = [];
      let totalBytes = 0;
      const limit = 256 * 1024 * 1024;
      req.on('data', (c) => {
        totalBytes += c.length;
        if (totalBytes <= limit) chunks.push(c);
      });
      req.on('end', async () => {
        if (totalBytes > limit) {
          res.writeHead(413, { 'Content-Type': 'application/json; charset=utf-8' });
          res.end(JSON.stringify({ ok: false, error: '单次上传文件超过 256MB 限制' }));
          return;
        }
        try {
          const buf = Buffer.concat(chunks);
          const result = await phoneClient.uploadFileBuffer({
            name: rawName,
            buffer: buf,
            onProgress: (ratio) => {
              broadcastJson({ type: 'upload_progress', name: rawName, progress: ratio });
            },
          });
          res.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8' });
          res.end(JSON.stringify({ ok: true, data: result }));
        } catch (err) {
          res.writeHead(500, { 'Content-Type': 'application/json; charset=utf-8' });
          res.end(JSON.stringify({ ok: false, error: err.message }));
        }
      });
      return;
    }

    // Serve static renderer assets
    const rel = pathname === '/' ? 'index.html' : pathname.replace(/^\/+/, '');
    const safePath = path.normalize(path.join(RENDERER_DIR, rel));
    if (!safePath.startsWith(RENDERER_DIR) || !fs.existsSync(safePath) || fs.statSync(safePath).isDirectory()) {
      res.writeHead(404);
      res.end('Not Found');
      return;
    }
    const ext = path.extname(safePath);
    res.writeHead(200, { 'Content-Type': MIME_TYPES[ext] || 'application/octet-stream' });
    fs.createReadStream(safePath).pipe(res);
  });

  server.on('upgrade', (req, socket) => {
    const reqUrl = new URL(req.url || '/', 'http://127.0.0.1');
    if (reqUrl.pathname !== '/ws') {
      socket.destroy();
      return;
    }
    const ws = acceptWebSocketUpgrade(req, socket);
    if (!ws) return;
    wsClients.add(ws);

    ws.sendJson({
      type: 'init',
      config,
      status: phoneClient.getStatusSnapshot(),
      httpPort: server.address().port,
      reversePort: DEFAULT_REVERSE_TCP_PORT,
    });

    if (phoneClient.lastFrame) {
      const f = phoneClient.lastFrame;
      const hdr = Buffer.allocUnsafe(15);
      hdr.writeUInt8(0x01, 0);
      hdr.writeUInt16BE(f.devW, 1);
      hdr.writeUInt16BE(f.devH, 3);
      hdr.writeUInt16BE(f.streamW, 5);
      hdr.writeUInt16BE(f.streamH, 7);
      hdr.writeUInt8(f.rotation, 9);
      hdr.writeUInt8(f.flags, 10);
      hdr.writeUInt32BE(f.seq, 11);
      ws.sendBinary(Buffer.concat([hdr, f.jpeg]));
    }

    ws.on('message', (data, isBinary) => {
      if (isBinary) return;
      try {
        handleWsCommand(ws, JSON.parse(data));
      } catch (_) {}
    });
    ws.on('close', () => wsClients.delete(ws));
    ws.on('error', () => wsClients.delete(ws));
  });

  await new Promise((resolve, reject) => {
    server.once('error', reject);
    server.listen(httpPort, host, () => resolve());
  });

  if (demo) {
    demoInstance = await startDemoPhone({ port: 0, pin: '123456' });
    phoneClient.connect({ host: '127.0.0.1', port: demoInstance.port, pin: demoInstance.pin, autoReconnect: false });
  }

  return {
    port: server.address().port,
    phoneClient,
    config,
    saveDesktopScreenshot,
    close: async () => {
      phoneClient.stopReverseServer();
      phoneClient.disconnect({ keepTarget: false });
      for (const ws of wsClients) ws.close();
      wsClients.clear();
      if (demoInstance) {
        await demoInstance.close();
        demoInstance = null;
      }
      await new Promise((r) => server.close(() => r()));
    },
  };
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  const isDemo = process.argv.includes('--demo');
  startMirrorServer({ httpPort: DEFAULT_HTTP_PORT, demo: isDemo }).then((app) => {
    console.log(`K50 Mirror Web server running at http://127.0.0.1:${app.port}`);
  });
}
