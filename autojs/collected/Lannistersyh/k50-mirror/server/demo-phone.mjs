/**
 * Built-in virtual Redmi K50 phone simulator speaking the exact AutoJs6 TCP binary protocol.
 * Used for offline "--demo" preview and end-to-end integration testing.
 */
import net from 'node:net';
import zlib from 'node:zlib';
import {
  PACKET,
  PacketParser,
  encodeJsonPacket,
  encodePacket,
  encodeVideoFramePayload,
} from '../shared/protocol.mjs';

function crc32(buf) {
  let c = 0xffffffff;
  for (let i = 0; i < buf.length; i++) {
    c ^= buf[i];
    for (let k = 0; k < 8; k++) {
      c = (c >>> 1) ^ (c & 1 ? 0xedb88320 : 0);
    }
  }
  return (c ^ 0xffffffff) >>> 0;
}

function pngChunk(type, data) {
  const typeBuf = Buffer.from(type, 'ascii');
  const lenBuf = Buffer.allocUnsafe(4);
  lenBuf.writeUInt32BE(data.length, 0);
  const crcInput = Buffer.concat([typeBuf, data]);
  const crcBuf = Buffer.allocUnsafe(4);
  crcBuf.writeUInt32BE(crc32(crcInput), 0);
  return Buffer.concat([lenBuf, crcInput, crcBuf]);
}

function encodeRgbaPng(width, height, rgba) {
  const stride = width * 4 + 1;
  const raw = Buffer.allocUnsafe(stride * height);
  for (let y = 0; y < height; y++) {
    const rowStart = y * stride;
    raw[rowStart] = 0;
    rgba.copy(raw, rowStart + 1, y * width * 4, (y + 1) * width * 4);
  }
  const ihdr = Buffer.allocUnsafe(13);
  ihdr.writeUInt32BE(width, 0);
  ihdr.writeUInt32BE(height, 4);
  ihdr[8] = 8; // bit depth
  ihdr[9] = 6; // RGBA
  ihdr[10] = 0;
  ihdr[11] = 0;
  ihdr[12] = 0;

  const idat = zlib.deflateSync(raw, { level: 1 });
  return Buffer.concat([
    Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]),
    pngChunk('IHDR', ihdr),
    pngChunk('IDAT', idat),
    pngChunk('IEND', Buffer.alloc(0)),
  ]);
}

function fillRect(buf, W, H, x, y, w, h, r, g, b, a = 255) {
  const x0 = Math.max(0, Math.round(x));
  const y0 = Math.max(0, Math.round(y));
  const x1 = Math.min(W, Math.round(x + w));
  const y1 = Math.min(H, Math.round(y + h));
  for (let py = y0; py < y1; py++) {
    for (let px = x0; px < x1; px++) {
      const idx = (py * W + px) * 4;
      buf[idx] = r;
      buf[idx + 1] = g;
      buf[idx + 2] = b;
      buf[idx + 3] = a;
    }
  }
}

function drawCircle(buf, W, H, cx, cy, radius, r, g, b) {
  const r2 = radius * radius;
  const x0 = Math.max(0, Math.floor(cx - radius));
  const y0 = Math.max(0, Math.floor(cy - radius));
  const x1 = Math.min(W - 1, Math.ceil(cx + radius));
  const y1 = Math.min(H - 1, Math.ceil(cy + radius));
  for (let py = y0; py <= y1; py++) {
    for (let px = x0; px <= x1; px++) {
      const dx = px - cx;
      const dy = py - cy;
      if (dx * dx + dy * dy <= r2) {
        const idx = (py * W + px) * 4;
        buf[idx] = r;
        buf[idx + 1] = g;
        buf[idx + 2] = b;
        buf[idx + 3] = 255;
      }
    }
  }
}

export function startDemoPhone({ port = 0, pin = '123456' } = {}) {
  const state = {
    pin,
    screenOn: true,
    scrollOffset: 0,
    lastTouch: null,
    lastNav: '',
    clipboard: 'Redmi K50 Demo Clipboard',
    typedText: '',
    receivedFiles: [],
    landscape: false,
  };

  let seq = 0;

  const server = net.createServer((socket) => {
    socket.setNoDelay(true);
    let authed = false;
    let streamTimer = null;
    let currentFile = null;
    let config = { maxEdge: 720, targetFps: 15, paused: false };

    const renderAndSend = () => {
      if (!authed || socket.destroyed || config.paused) return;
      const devW = state.landscape ? 3200 : 1440;
      const devH = state.landscape ? 1440 : 3200;
      const streamW = state.landscape ? 360 : 180;
      const streamH = state.landscape ? 162 : 400;
      const rgba = Buffer.alloc(streamW * streamH * 4);

      if (!state.screenOn) {
        fillRect(rgba, streamW, streamH, 0, 0, streamW, streamH, 6, 8, 13);
      } else {
        // Wallpaper gradient
        for (let y = 0; y < streamH; y++) {
          const t = y / streamH;
          const r = Math.round(14 + t * 18);
          const g = Math.round(22 + t * 28);
          const b = Math.round(44 + t * 48);
          for (let x = 0; x < streamW; x++) {
            const idx = (y * streamW + x) * 4;
            rgba[idx] = r;
            rgba[idx + 1] = g;
            rgba[idx + 2] = b;
            rgba[idx + 3] = 255;
          }
        }

        // Top status bar & punch hole
        fillRect(rgba, streamW, streamH, 0, 0, streamW, 18, 10, 14, 24);
        drawCircle(rgba, streamW, streamH, streamW / 2, 9, 4, 3, 5, 9);

        // Scrollable MIUI/HyperOS widget cards
        const baseOffset = ((state.scrollOffset % 140) + 140) % 140;
        const cardColors = [
          [37, 99, 235],
          [16, 185, 129],
          [124, 58, 237],
          [245, 158, 11],
        ];
        for (let i = 0; i < 4; i++) {
          const cy = 36 + i * 78 - Math.round(baseOffset * 0.45);
          if (cy + 58 < 24 || cy > streamH - 42) continue;
          const [cr, cg, cb] = cardColors[i % cardColors.length];
          fillRect(rgba, streamW, streamH, 16, cy, streamW - 32, 62, 24, 34, 56);
          fillRect(rgba, streamW, streamH, 24, cy + 12, 34, 34, cr, cg, cb);
          fillRect(rgba, streamW, streamH, 68, cy + 14, streamW - 102, 10, 226, 232, 240);
          fillRect(rgba, streamW, streamH, 68, cy + 32, streamW - 128, 7, 148, 163, 184);
        }

        // Typed text banner if present
        if (state.typedText) {
          fillRect(rgba, streamW, streamH, 16, streamH - 96, streamW - 32, 34, 15, 118, 110);
          fillRect(rgba, streamW, streamH, 24, streamH - 84, Math.min(streamW - 48, state.typedText.length * 9 + 18), 10, 240, 253, 250);
        }

        // Dock bar
        fillRect(rgba, streamW, streamH, 12, streamH - 46, streamW - 24, 36, 17, 24, 39);
        for (let d = 0; d < 4; d++) {
          const dx = 22 + d * Math.floor((streamW - 44) / 4);
          const [cr, cg, cb] = cardColors[d];
          fillRect(rgba, streamW, streamH, dx, streamH - 38, 22, 22, cr, cg, cb);
        }

        // Active touch ripple
        if (state.lastTouch && Date.now() - state.lastTouch.at < 700) {
          const tx = Math.round(state.lastTouch.nx * streamW);
          const ty = Math.round(state.lastTouch.ny * streamH);
          drawCircle(rgba, streamW, streamH, tx, ty, 10, 56, 189, 248);
          drawCircle(rgba, streamW, streamH, tx, ty, 5, 255, 255, 255);
        }
      }

      seq = (seq + 1) >>> 0;
      const png = encodeRgbaPng(streamW, streamH, rgba);
      const framePayload = encodeVideoFramePayload({
        devW,
        devH,
        streamW,
        streamH,
        rotation: state.landscape ? 1 : 0,
        flags: state.screenOn ? 3 : 0,
        seq,
        jpegBuffer: png,
      });
      socket.write(encodePacket(PACKET.FRAME, framePayload));
    };

    const startStream = () => {
      if (streamTimer) clearInterval(streamTimer);
      renderAndSend();
      const ms = Math.max(40, Math.round(1000 / Math.max(1, config.targetFps)));
      streamTimer = setInterval(renderAndSend, ms);
    };

    const parser = new PacketParser((type, payload) => {
      if (!authed) {
        if (type !== PACKET.AUTH_REQ) {
          socket.write(encodeJsonPacket(PACKET.AUTH_RES, { ok: false, reason: 'Auth required' }));
          socket.end();
          return;
        }
        const req = JSON.parse(payload.toString('utf8') || '{}');
        if (String(req.token || '') !== state.pin) {
          socket.write(encodeJsonPacket(PACKET.AUTH_RES, { ok: false, reason: '配对码 (PIN) 不匹配' }));
          socket.end();
          return;
        }
        authed = true;
        socket.write(
          encodeJsonPacket(PACKET.AUTH_RES, {
            ok: true,
            deviceInfo: {
              model: 'Redmi K50 (Demo)',
              brand: 'Redmi',
              androidVersion: '14',
              sdkInt: 34,
              width: 1440,
              height: 3200,
              battery: 88,
              charging: true,
              ip: '127.0.0.1',
              port: server.address().port,
              capabilities: {
                accessibility: true,
                floaty: true,
                screenCapture: true,
                shizuku: true,
                root: false,
                batteryIgnored: true,
              },
            },
          })
        );
        startStream();
        return;
      }

      if (type === PACKET.PING) {
        const ping = JSON.parse(payload.toString('utf8') || '{}');
        socket.write(
          encodeJsonPacket(PACKET.PONG, {
            t: ping.t,
            battery: 88,
            charging: true,
            screenOn: state.screenOn,
            fps: config.targetFps,
            capabilities: {
              accessibility: true,
              floaty: true,
              screenCapture: true,
              shizuku: true,
              root: false,
              batteryIgnored: true,
            },
          })
        );
      } else if (type === PACKET.TOUCH) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        if (typeof msg.nx === 'number' && typeof msg.ny === 'number') {
          state.lastTouch = { nx: msg.nx, ny: msg.ny, action: msg.action, at: Date.now() };
          if (msg.action === 'swipe' && typeof msg.ny2 === 'number') {
            state.scrollOffset += (msg.ny - msg.ny2) * 320;
          }
          renderAndSend();
        }
      } else if (type === PACKET.NAV) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        state.lastNav = msg.action;
        if (msg.action === 'lock') state.screenOn = false;
        if (msg.action === 'wake') state.screenOn = true;
        if (msg.action === 'home') state.scrollOffset = 0;
        renderAndSend();
        socket.write(encodeJsonPacket(PACKET.ACK, { id: msg.id, ok: true, action: `nav:${msg.action}` }));
      } else if (type === PACKET.TEXT) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        if (msg.mode === 'key' && msg.keyCode === 'BACKSPACE') {
          state.typedText = state.typedText.slice(0, -1);
        } else if (msg.text) {
          state.typedText = (state.typedText + msg.text).slice(-32);
        }
        renderAndSend();
        socket.write(encodeJsonPacket(PACKET.ACK, { id: msg.id, ok: true, action: 'text' }));
      } else if (type === PACKET.STREAM_CFG) {
        const next = JSON.parse(payload.toString('utf8') || '{}');
        config = { ...config, ...next };
        startStream();
        socket.write(encodeJsonPacket(PACKET.ACK, { ok: true, action: 'stream_cfg', data: config }));
      } else if (type === PACKET.CLIPBOARD) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        if (msg.action === 'set') {
          state.clipboard = String(msg.text || '');
          socket.write(encodeJsonPacket(PACKET.ACK, { id: msg.id, ok: true, action: 'clipboard_set' }));
        } else if (msg.action === 'get') {
          socket.write(encodeJsonPacket(PACKET.CLIPBOARD_PUSH, { text: state.clipboard }));
        }
      } else if (type === PACKET.FILE_START) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        currentFile = { id: msg.id, name: msg.name, size: 0 };
        socket.write(encodeJsonPacket(PACKET.ACK, { id: msg.id, ok: true, action: 'file_start' }));
      } else if (type === PACKET.FILE_CHUNK) {
        if (currentFile) currentFile.size += payload.length;
      } else if (type === PACKET.FILE_END) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        const finished = currentFile;
        currentFile = null;
        if (finished) state.receivedFiles.push(finished);
        socket.write(
          encodeJsonPacket(PACKET.ACK, {
            id: msg.id,
            ok: !!finished,
            action: 'file_end',
            data: finished
              ? { name: finished.name, path: `/sdcard/Download/K50Mirror/${finished.name}`, received: finished.size }
              : null,
          })
        );
      } else if (type === PACKET.SCRIPT_CMD) {
        const msg = JSON.parse(payload.toString('utf8') || '{}');
        if (msg.action === 'toggle_orientation') {
          state.landscape = !state.landscape;
          renderAndSend();
        }
        socket.write(encodeJsonPacket(PACKET.ACK, { id: msg.id, ok: true, action: msg.action }));
      }
    });

    socket.on('data', (chunk) => parser.push(chunk));
    socket.on('close', () => {
      if (streamTimer) clearInterval(streamTimer);
    });
    socket.on('error', () => {
      if (streamTimer) clearInterval(streamTimer);
    });
  });

  return new Promise((resolve) => {
    server.listen(port, '127.0.0.1', () => {
      const addr = server.address();
      resolve({
        port: addr.port,
        pin: state.pin,
        state,
        close: () =>
          new Promise((resClose) => {
            server.close(() => resClose());
          }),
      });
    });
  });
}
