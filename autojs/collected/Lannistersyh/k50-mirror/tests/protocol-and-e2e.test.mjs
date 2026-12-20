import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import http from 'node:http';
import crypto from 'node:crypto';
import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

import {
  PACKET,
  PacketParser,
  decodeVideoFramePayload,
  encodeJsonPacket,
  encodePacket,
  encodeVideoFramePayload,
} from '../shared/protocol.mjs';
import { buildBundles } from '../scripts/build-autojs6-bundle.mjs';
import { startMirrorServer } from '../server/main.mjs';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, '..');

function openRawWsClient(port) {
  return new Promise((resolve, reject) => {
    const key = crypto.randomBytes(16).toString('base64');
    const req = http.request({
      host: '127.0.0.1',
      port,
      path: '/ws',
      headers: {
        Connection: 'Upgrade',
        Upgrade: 'websocket',
        'Sec-WebSocket-Key': key,
        'Sec-WebSocket-Version': '13',
      },
    });
    req.on('upgrade', (_res, socket) => {
      let buf = Buffer.alloc(0);
      const listeners = [];
      socket.on('data', (chunk) => {
        buf = Buffer.concat([buf, chunk]);
        while (buf.length >= 2) {
          const b0 = buf[0];
          const b1 = buf[1];
          const opcode = b0 & 0x0f;
          let len = b1 & 0x7f;
          let off = 2;
          if (len === 126) {
            if (buf.length < 4) return;
            len = buf.readUInt16BE(2);
            off = 4;
          } else if (len === 127) {
            if (buf.length < 10) return;
            len = Number(buf.readBigUInt64BE(2));
            off = 10;
          }
          if (buf.length < off + len) return;
          const payload = buf.subarray(off, off + len);
          buf = buf.subarray(off + len);
          for (const fn of listeners) fn(opcode, payload);
        }
      });

      const sendText = (obj) => {
        const data = Buffer.from(JSON.stringify(obj), 'utf8');
        const mask = crypto.randomBytes(4);
        let hdr;
        if (data.length < 126) {
          hdr = Buffer.from([0x81, 0x80 | data.length]);
        } else {
          hdr = Buffer.alloc(4);
          hdr[0] = 0x81;
          hdr[1] = 0x80 | 126;
          hdr.writeUInt16BE(data.length, 2);
        }
        const masked = Buffer.allocUnsafe(data.length);
        for (let i = 0; i < data.length; i++) masked[i] = data[i] ^ mask[i & 3];
        socket.write(Buffer.concat([hdr, mask, masked]));
      };

      resolve({
        socket,
        sendText,
        onMessage: (fn) => listeners.push(fn),
        close: () => socket.destroy(),
      });
    });
    req.on('error', reject);
    req.end();
  });
}

test('PacketParser handles fragmented and coalesced frames + video frame roundtrip', () => {
  const received = [];
  const parser = new PacketParser((type, payload) => received.push({ type, payload }));

  const p1 = encodeJsonPacket(PACKET.AUTH_REQ, { token: '654321' });
  const fakeJpeg = Buffer.from([0xff, 0xd8, 0x01, 0x02, 0xff, 0xd9]);
  const p2 = encodePacket(
    PACKET.FRAME,
    encodeVideoFramePayload({
      devW: 1440,
      devH: 3200,
      streamW: 720,
      streamH: 1600,
      rotation: 0,
      flags: 3,
      seq: 42,
      jpegBuffer: fakeJpeg,
    })
  );

  const combined = Buffer.concat([p1, p2]);
  // Feed 1 byte at a time to stress fragment reassembly
  for (let i = 0; i < combined.length; i++) {
    parser.push(combined.subarray(i, i + 1));
  }

  assert.equal(received.length, 2);
  assert.equal(received[0].type, PACKET.AUTH_REQ);
  assert.deepEqual(JSON.parse(received[0].payload.toString('utf8')), { token: '654321' });

  assert.equal(received[1].type, PACKET.FRAME);
  const decoded = decodeVideoFramePayload(received[1].payload);
  assert.equal(decoded.devW, 1440);
  assert.equal(decoded.devH, 3200);
  assert.equal(decoded.streamW, 720);
  assert.equal(decoded.streamH, 1600);
  assert.equal(decoded.seq, 42);
  assert.deepEqual(decoded.jpeg, fakeJpeg);
});

test('AutoJs6 bundle builds cleanly and all lib modules pass Node syntax check', () => {
  const { singlePath, zipPath } = buildBundles();
  assert.equal(fs.existsSync(singlePath), true);
  assert.equal(fs.existsSync(zipPath), true);

  const single = fs.readFileSync(singlePath, 'utf8');
  assert.match(single, /^"ui";/);
  assert.match(single, /var K50Protocol = __k50_global\.K50Protocol;/);
  assert.match(single, /function handleAuthorizedSession/);

  const libs = fs.readdirSync(path.join(ROOT, 'android-autojs6', 'lib'));
  for (const name of libs) {
    execFileSync(process.execPath, ['--check', path.join(ROOT, 'android-autojs6', 'lib', name)]);
  }
});

test('End-to-end mirror bridge connects to demo phone, streams frames, routes input, files, and screenshots', async () => {
  const bridge = await startMirrorServer({ httpPort: 0, demo: true });
  let wsClient = null;
  let savedShotPath = '';

  try {
    // Wait until connected to demo phone
    await new Promise((resolve, reject) => {
      const deadline = setTimeout(() => reject(new Error('Timed out waiting for demo phone connection')), 5000);
      const check = () => {
        if (bridge.phoneClient.state === 'connected') {
          clearTimeout(deadline);
          resolve();
          return;
        }
        setTimeout(check, 40);
      };
      check();
    });

    // Verify HTTP setup page & downloadable bundles
    const phonePageRes = await fetch(`http://127.0.0.1:${bridge.port}/phone`);
    assert.equal(phonePageRes.status, 200);
    const phoneHtml = await phonePageRes.text();
    assert.match(phoneHtml, /k50-mirror-single\.js/);

    const singleRes = await fetch(`http://127.0.0.1:${bridge.port}/download/k50-mirror-single.js`);
    assert.equal(singleRes.status, 200);
    assert.match(await singleRes.text(), /K50Mirror/);

    // Connect WebSocket client and wait for binary video frame
    wsClient = await openRawWsClient(bridge.port);
    const firstFrame = await new Promise((resolve, reject) => {
      const timer = setTimeout(() => reject(new Error('No binary video frame received over WS')), 4000);
      wsClient.onMessage((opcode, payload) => {
        if (opcode === 0x02 && payload.length > 15 && payload[0] === 0x01) {
          clearTimeout(timer);
          resolve(payload);
        }
      });
    });

    assert.equal(firstFrame.readUInt16BE(1), 1440);
    assert.equal(firstFrame.readUInt16BE(3), 3200);
    // PNG magic inside demo frame
    assert.equal(firstFrame[15], 137);
    assert.equal(firstFrame[16], 80);

    // Send touch, nav, text, and clipboard commands via WS and await ACK
    const ackPromise = new Promise((resolve, reject) => {
      const timer = setTimeout(() => reject(new Error('No text ACK received')), 3000);
      wsClient.onMessage((opcode, payload) => {
        if (opcode === 0x01) {
          const msg = JSON.parse(payload.toString('utf8'));
          if (msg.type === 'ack' && msg.data?.action === 'text') {
            clearTimeout(timer);
            resolve(msg.data);
          }
        }
      });
    });
    wsClient.sendText({ type: 'touch', data: { action: 'down', nx: 0.5, ny: 0.5, devW: 1440, devH: 3200 } });
    wsClient.sendText({ type: 'touch', data: { action: 'up', nx: 0.5, ny: 0.5, devW: 1440, devH: 3200 } });
    wsClient.sendText({ type: 'text', data: { mode: 'input', text: '测试RedmiK50' } });
    const textAck = await ackPromise;
    assert.equal(textAck.ok, true);

    // Test chunked file upload endpoint
    const sampleBuf = Buffer.from('hello redmi k50 mirror file transfer');
    const uploadRes = await fetch(`http://127.0.0.1:${bridge.port}/api/upload`, {
      method: 'POST',
      headers: { 'X-Filename': encodeURIComponent('测试文件.txt') },
      body: sampleBuf,
    });
    const uploadJson = await uploadRes.json();
    assert.equal(uploadJson.ok, true);
    assert.equal(uploadJson.data.received, sampleBuf.length);
    assert.match(uploadJson.data.path, /K50Mirror\/测试文件\.txt$/);

    // Test screenshot save endpoint (and clean up test file after asserting)
    const shotRes = await fetch(`http://127.0.0.1:${bridge.port}/api/screenshot`, { method: 'POST' });
    const shotJson = await shotRes.json();
    assert.equal(shotJson.ok, true);
    savedShotPath = shotJson.path;
    assert.equal(fs.existsSync(savedShotPath), true);
  } finally {
    if (savedShotPath && fs.existsSync(savedShotPath)) {
      fs.unlinkSync(savedShotPath);
    }
    if (wsClient) wsClient.close();
    await bridge.close();
  }
});
