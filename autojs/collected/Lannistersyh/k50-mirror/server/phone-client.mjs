/**
 * Mac-side TCP binary client + LAN UDP discovery + Reverse TCP listener for AutoJs6.
 */
import EventEmitter from 'node:events';
import net from 'node:net';
import dgram from 'node:dgram';
import os from 'node:os';
import fs from 'node:fs';
import path from 'node:path';
import {
  DEFAULT_REVERSE_TCP_PORT,
  DEFAULT_TCP_PORT,
  DEFAULT_UDP_PORT,
  DISCOVERY_MAGIC,
  PACKET,
  PacketParser,
  decodeVideoFramePayload,
  encodeJsonPacket,
  encodePacket,
} from '../shared/protocol.mjs';

export function getLocalLanIps() {
  const ips = [];
  const ifaces = os.networkInterfaces();
  for (const [name, entries] of Object.entries(ifaces)) {
    if (!entries) continue;
    for (const info of entries) {
      if (info.family === 'IPv4' && !info.internal) {
        ips.push({
          iface: name,
          address: info.address,
          netmask: info.netmask,
          broadcast: computeBroadcast(info.address, info.netmask),
        });
      }
    }
  }
  return ips;
}

function computeBroadcast(ip, mask) {
  const ipParts = ip.split('.').map(Number);
  const maskParts = mask.split('.').map(Number);
  if (ipParts.length !== 4 || maskParts.length !== 4) return '255.255.255.255';
  return ipParts.map((oct, i) => (oct | (~maskParts[i] & 0xff)) >>> 0).join('.');
}

export class PhoneClient extends EventEmitter {
  constructor() {
    super();
    this.socket = null;
    this.reverseServer = null;
    this.pingTimer = null;
    this.reconnectTimer = null;
    this.connection = null; // { host, port, pin, autoReconnect }
    this.state = 'disconnected'; // disconnected | connecting | authenticating | connected
    this.deviceInfo = null;
    this.lastFrame = null;
    this.discovered = new Map();
    this.seqAckId = 1;
    this.pendingAcks = new Map();
    this.stats = {
      fps: 0,
      rttMs: 0,
      framesReceived: 0,
      bytesReceived: 0,
      lastFrameAt: 0,
    };
    this._fpsWindowCount = 0;
    this._fpsWindowAt = Date.now();
  }

  getStatusSnapshot() {
    return {
      state: this.state,
      connection: this.connection
        ? { host: this.connection.host, port: this.connection.port }
        : null,
      deviceInfo: this.deviceInfo,
      stats: { ...this.stats },
      discovered: Array.from(this.discovered.values()),
      lanIps: getLocalLanIps(),
      reverseListening: !!this.reverseServer,
    };
  }

  async discoverDevices(timeoutMs = 1400) {
    return new Promise((resolve) => {
      const sock = dgram.createSocket('udp4');
      const found = new Map();
      let closed = false;

      const finish = () => {
        if (closed) return;
        closed = true;
        try { sock.close(); } catch (_) {}
        const list = Array.from(found.values());
        this.emit('discovered', list);
        resolve(list);
      };

      sock.on('error', () => finish());
      sock.on('message', (msg, rinfo) => {
        try {
          const obj = JSON.parse(msg.toString('utf8'));
          if (obj && obj.magic === DISCOVERY_MAGIC) {
            const dev = {
              name: obj.name || 'Redmi K50',
              brand: obj.brand || 'Redmi',
              ip: obj.ip || rinfo.address,
              port: Number(obj.port) || DEFAULT_TCP_PORT,
              width: obj.width || 1440,
              height: obj.height || 3200,
              busy: !!obj.busy,
              seenAt: Date.now(),
            };
            const key = `${dev.ip}:${dev.port}`;
            found.set(key, dev);
            this.discovered.set(key, dev);
          }
        } catch (_) {}
      });

      sock.bind(0, () => {
        try {
          sock.setBroadcast(true);
        } catch (_) {}

        const payload = Buffer.from(DISCOVERY_MAGIC, 'utf8');
        const targets = new Set(['255.255.255.255']);
        for (const item of getLocalLanIps()) {
          if (item.broadcast) targets.add(item.broadcast);
        }
        for (const target of targets) {
          sock.send(payload, 0, payload.length, DEFAULT_UDP_PORT, target, () => {});
        }
        setTimeout(() => {
          for (const target of targets) {
            if (!closed) {
              sock.send(payload, 0, payload.length, DEFAULT_UDP_PORT, target, () => {});
            }
          }
        }, 350);
        setTimeout(finish, timeoutMs);
      });
    });
  }

  startReverseServer(pin, port = DEFAULT_REVERSE_TCP_PORT) {
    this.stopReverseServer();
    this.reversePin = String(pin || '');
    const srv = net.createServer((sock) => {
      if (this.socket && !this.socket.destroyed) {
        this.#teardownSocket(false);
      }
      this.connection = {
        host: sock.remoteAddress || 'phone',
        port,
        pin: this.reversePin,
        autoReconnect: false,
        reverse: true,
      };
      this.#attachSocket(sock, this.reversePin);
    });
    srv.on('error', (err) => {
      this.emit('error_notice', `反向监听端口 ${port} 失败: ${err.message}`);
    });
    srv.listen(port, '0.0.0.0', () => {
      this.emit('state', this.getStatusSnapshot());
    });
    this.reverseServer = srv;
  }

  stopReverseServer() {
    if (this.reverseServer) {
      try { this.reverseServer.close(); } catch (_) {}
      this.reverseServer = null;
    }
  }

  connect({ host, port = DEFAULT_TCP_PORT, pin, autoReconnect = true }) {
    this.disconnect({ keepTarget: false });
    this.connection = { host: String(host).trim(), port: Number(port) || DEFAULT_TCP_PORT, pin: String(pin || ''), autoReconnect };
    this.#dial();
  }

  disconnect({ keepTarget = false } = {}) {
    if (this.reconnectTimer) {
      clearTimeout(this.reconnectTimer);
      this.reconnectTimer = null;
    }
    if (!keepTarget) {
      this.connection = null;
    }
    this.#teardownSocket(false);
    this.state = 'disconnected';
    this.deviceInfo = null;
    this.emit('state', this.getStatusSnapshot());
  }

  #dial() {
    if (!this.connection) return;
    this.#teardownSocket(false);
    this.state = 'connecting';
    this.emit('state', this.getStatusSnapshot());

    const sock = new net.Socket();
    sock.setTimeout(10000);
    sock.once('timeout', () => {
      sock.destroy(new Error('连接超时，请确认 Redmi K50 与 Mac 在同一 Wi-Fi 且服务已启动'));
    });

    sock.connect(this.connection.port, this.connection.host, () => {
      sock.setTimeout(0);
      this.#attachSocket(sock, this.connection.pin);
    });

    sock.on('error', (err) => {
      if (this.socket !== sock) {
        this.emit('error_notice', `连接失败: ${err.message}`);
        this.state = 'disconnected';
        this.emit('state', this.getStatusSnapshot());
        this.#scheduleReconnect();
      }
    });
  }

  #attachSocket(sock, pin) {
    this.socket = sock;
    sock.setNoDelay(true);
    this.state = 'authenticating';
    this.emit('state', this.getStatusSnapshot());

    const parser = new PacketParser(
      (type, payload) => this.#onPacket(type, payload),
      (err) => {
        this.emit('error_notice', `协议错误: ${err.message}`);
        this.#teardownSocket(true);
      }
    );

    sock.on('data', (chunk) => {
      this.stats.bytesReceived += chunk.length;
      parser.push(chunk);
    });

    sock.on('close', () => {
      if (this.socket === sock) {
        this.#teardownSocket(true);
      }
    });

    sock.on('error', (err) => {
      if (this.socket === sock) {
        this.emit('error_notice', `连接中断: ${err.message}`);
        this.#teardownSocket(true);
      }
    });

    sock.write(
      encodeJsonPacket(PACKET.AUTH_REQ, {
        token: String(pin || ''),
        clientName: os.hostname().replace(/\.local$/, '') || 'Mac',
        version: '1.0.0',
      })
    );
  }

  #teardownSocket(allowReconnect) {
    if (this.pingTimer) {
      clearInterval(this.pingTimer);
      this.pingTimer = null;
    }
    for (const [id, entry] of this.pendingAcks.entries()) {
      clearTimeout(entry.timer);
      entry.reject(new Error('Connection closed'));
      this.pendingAcks.delete(id);
    }
    if (this.socket) {
      const s = this.socket;
      this.socket = null;
      try { s.destroy(); } catch (_) {}
    }
    if (this.state !== 'disconnected') {
      this.state = 'disconnected';
      this.emit('state', this.getStatusSnapshot());
    }
    if (allowReconnect) {
      this.#scheduleReconnect();
    }
  }

  #scheduleReconnect() {
    if (!this.connection || !this.connection.autoReconnect || this.connection.reverse) return;
    if (this.reconnectTimer) return;
    this.reconnectTimer = setTimeout(() => {
      this.reconnectTimer = null;
      if (this.connection && this.state === 'disconnected') {
        this.#dial();
      }
    }, 2500);
  }

  #onPacket(type, payload) {
    if (type === PACKET.AUTH_RES) {
      const res = JSON.parse(payload.toString('utf8') || '{}');
      if (!res.ok) {
        this.emit('error_notice', res.reason || '配对认证失败');
        this.disconnect({ keepTarget: false });
        return;
      }
      this.state = 'connected';
      this.deviceInfo = res.deviceInfo || null;
      this.stats.framesReceived = 0;
      this.stats.fps = 0;
      this._fpsWindowCount = 0;
      this._fpsWindowAt = Date.now();
      this.emit('state', this.getStatusSnapshot());

      this.pingTimer = setInterval(() => {
        this.#sendRaw(encodeJsonPacket(PACKET.PING, { t: Date.now() }));
      }, 2500);
      return;
    }

    if (type === PACKET.PONG) {
      const pong = JSON.parse(payload.toString('utf8') || '{}');
      if (typeof pong.t === 'number') {
        this.stats.rttMs = Math.max(0, Date.now() - pong.t);
      }
      if (this.deviceInfo) {
        if (typeof pong.battery === 'number') this.deviceInfo.battery = pong.battery;
        if (typeof pong.charging === 'boolean') this.deviceInfo.charging = pong.charging;
        if (typeof pong.screenOn === 'boolean') this.deviceInfo.screenOn = pong.screenOn;
        if (pong.capabilities) this.deviceInfo.capabilities = pong.capabilities;
      }
      this.emit('telemetry', this.getStatusSnapshot());
      return;
    }

    if (type === PACKET.FRAME) {
      const frame = decodeVideoFramePayload(payload);
      this.stats.framesReceived++;
      this.stats.lastFrameAt = Date.now();
      this._fpsWindowCount++;
      const now = Date.now();
      if (now - this._fpsWindowAt >= 1000) {
        this.stats.fps = Math.round((this._fpsWindowCount * 1000) / Math.max(1, now - this._fpsWindowAt));
        this._fpsWindowCount = 0;
        this._fpsWindowAt = now;
      }
      this.lastFrame = frame;
      this.emit('frame', frame);
      return;
    }

    if (type === PACKET.ACK) {
      const ack = JSON.parse(payload.toString('utf8') || '{}');
      if (ack.id && this.pendingAcks.has(ack.id)) {
        const entry = this.pendingAcks.get(ack.id);
        clearTimeout(entry.timer);
        this.pendingAcks.delete(ack.id);
        entry.resolve(ack);
      }
      this.emit('ack', ack);
      return;
    }

    if (type === PACKET.CLIPBOARD_PUSH) {
      const msg = JSON.parse(payload.toString('utf8') || '{}');
      this.emit('clipboard', msg.text || '');
      return;
    }

    if (type === PACKET.STATUS_EVENT) {
      const msg = JSON.parse(payload.toString('utf8') || '{}');
      if (msg.deviceInfo) this.deviceInfo = msg.deviceInfo;
      this.emit('status_event', msg);
      this.emit('state', this.getStatusSnapshot());
    }
  }

  #sendRaw(buf) {
    if (!this.socket || this.socket.destroyed || this.state !== 'connected') {
      return false;
    }
    try {
      this.socket.write(buf);
      return true;
    } catch (_) {
      return false;
    }
  }

  sendTouch(payload) {
    return this.#sendRaw(encodeJsonPacket(PACKET.TOUCH, payload));
  }

  sendNav(action) {
    const id = `ack_${this.seqAckId++}`;
    return this.#sendRaw(encodeJsonPacket(PACKET.NAV, { id, action }));
  }

  sendText(payload) {
    const id = `ack_${this.seqAckId++}`;
    return this.#sendRaw(encodeJsonPacket(PACKET.TEXT, { id, ...payload }));
  }

  sendStreamConfig(cfg) {
    return this.#sendRaw(encodeJsonPacket(PACKET.STREAM_CFG, cfg));
  }

  sendClipboard(action, text = '') {
    const id = `ack_${this.seqAckId++}`;
    return this.#sendRaw(encodeJsonPacket(PACKET.CLIPBOARD, { id, action, text }));
  }

  sendScriptCommand(action, extra = {}) {
    const id = `ack_${this.seqAckId++}`;
    return this.#sendRaw(encodeJsonPacket(PACKET.SCRIPT_CMD, { id, action, ...extra }));
  }

  async sendRequest(type, obj, timeoutMs = 8000) {
    if (!this.socket || this.socket.destroyed || this.state !== 'connected') {
      throw new Error('手机未连接');
    }
    const id = obj.id || `ack_${this.seqAckId++}`;
    const payload = { ...obj, id };
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        this.pendingAcks.delete(id);
        reject(new Error('等待手机响应超时'));
      }, timeoutMs);
      this.pendingAcks.set(id, { resolve, reject, timer });
      this.#sendRaw(encodeJsonPacket(type, payload));
    });
  }

  async uploadFileBuffer({ name, buffer, onProgress }) {
    if (!this.socket || this.socket.destroyed || this.state !== 'connected') {
      throw new Error('手机未连接');
    }
    const total = buffer.length;
    await this.sendRequest(PACKET.FILE_START, { name, size: total });

    const chunkSize = 32 * 1024;
    let sent = 0;
    while (sent < total) {
      const end = Math.min(total, sent + chunkSize);
      const chunk = buffer.subarray(sent, end);
      const ok = this.#sendRaw(encodePacket(PACKET.FILE_CHUNK, chunk));
      if (!ok) throw new Error('文件传输中断');
      sent = end;
      if (onProgress) onProgress(sent / Math.max(1, total), sent, total);
      await new Promise((r) => setTimeout(r, 2));
    }

    const res = await this.sendRequest(PACKET.FILE_END, { name, size: total }, 12000);
    if (!res.ok) {
      throw new Error(res.message || '手机端保存文件失败');
    }
    return res.data;
  }

  async uploadLocalFile(filePath, onProgress) {
    const abs = path.resolve(filePath);
    const data = await fs.promises.readFile(abs);
    return this.uploadFileBuffer({
      name: path.basename(abs),
      buffer: data,
      onProgress,
    });
  }
}
