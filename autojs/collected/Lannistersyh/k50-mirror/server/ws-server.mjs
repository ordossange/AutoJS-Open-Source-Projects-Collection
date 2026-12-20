/**
 * Minimal zero-dependency RFC 6455 WebSocket upgrade & framing server for Node.js.
 */
import crypto from 'node:crypto';

const WS_GUID = '258EAFA5-E914-47DA-95CA-C5AB0DC85B11';

export class WebSocketClient {
  constructor(socket) {
    this.socket = socket;
    this.closed = false;
    this.buffer = Buffer.alloc(0);
    this.fragments = [];
    this.fragmentOpcode = 0;
    this.handlers = {
      message: [],
      close: [],
      error: [],
    };

    socket.setNoDelay(true);
    socket.on('data', (chunk) => this.#onData(chunk));
    socket.on('close', () => this.#handleClose());
    socket.on('error', (err) => {
      for (const fn of this.handlers.error) fn(err);
      this.#handleClose();
    });
  }

  on(event, fn) {
    if (this.handlers[event]) this.handlers[event].push(fn);
    return this;
  }

  sendText(str) {
    this.#sendFrame(0x01, Buffer.from(String(str), 'utf8'));
  }

  sendJson(obj) {
    this.sendText(JSON.stringify(obj));
  }

  sendBinary(buf) {
    this.#sendFrame(0x02, Buffer.isBuffer(buf) ? buf : Buffer.from(buf));
  }

  close(code = 1000, reason = '') {
    if (this.closed) return;
    this.closed = true;
    try {
      const reasonBuf = Buffer.from(reason, 'utf8');
      const payload = Buffer.allocUnsafe(2 + reasonBuf.length);
      payload.writeUInt16BE(code, 0);
      reasonBuf.copy(payload, 2);
      this.#sendFrame(0x08, payload, true);
    } catch (_) {}
    try {
      this.socket.end();
    } catch (_) {}
  }

  #sendFrame(opcode, payload, allowWhileClosing = false) {
    if ((this.closed && !allowWhileClosing) || this.socket.destroyed) return;
    const len = payload.length;
    let header;
    if (len < 126) {
      header = Buffer.allocUnsafe(2);
      header[0] = 0x80 | (opcode & 0x0f);
      header[1] = len;
    } else if (len < 65536) {
      header = Buffer.allocUnsafe(4);
      header[0] = 0x80 | (opcode & 0x0f);
      header[1] = 126;
      header.writeUInt16BE(len, 2);
    } else {
      header = Buffer.allocUnsafe(10);
      header[0] = 0x80 | (opcode & 0x0f);
      header[1] = 127;
      header.writeBigUInt64BE(BigInt(len), 2);
    }
    try {
      this.socket.write(Buffer.concat([header, payload]));
    } catch (_) {}
  }

  #onData(chunk) {
    this.buffer = this.buffer.length === 0 ? chunk : Buffer.concat([this.buffer, chunk]);

    while (this.buffer.length >= 2) {
      const b0 = this.buffer[0];
      const b1 = this.buffer[1];
      const fin = (b0 & 0x80) !== 0;
      const opcode = b0 & 0x0f;
      const masked = (b1 & 0x80) !== 0;
      let payloadLen = b1 & 0x7f;
      let offset = 2;

      if (payloadLen === 126) {
        if (this.buffer.length < 4) return;
        payloadLen = this.buffer.readUInt16BE(2);
        offset = 4;
      } else if (payloadLen === 127) {
        if (this.buffer.length < 10) return;
        const bigLen = this.buffer.readBigUInt64BE(2);
        if (bigLen > 32n * 1024n * 1024n) {
          this.close(1009, 'Frame too large');
          return;
        }
        payloadLen = Number(bigLen);
        offset = 10;
      }

      const maskLen = masked ? 4 : 0;
      if (this.buffer.length < offset + maskLen + payloadLen) return;

      const maskKey = masked ? this.buffer.subarray(offset, offset + 4) : null;
      offset += maskLen;

      const payload = Buffer.allocUnsafe(payloadLen);
      this.buffer.copy(payload, 0, offset, offset + payloadLen);
      this.buffer = this.buffer.subarray(offset + payloadLen);

      if (masked && maskKey) {
        for (let i = 0; i < payloadLen; i++) {
          payload[i] ^= maskKey[i & 3];
        }
      }

      if (opcode === 0x08) {
        this.close(1000);
        return;
      }
      if (opcode === 0x09) {
        this.#sendFrame(0x0a, payload);
        continue;
      }
      if (opcode === 0x0a) {
        continue;
      }

      if (opcode === 0x00) {
        this.fragments.push(payload);
        if (fin) {
          const full = Buffer.concat(this.fragments);
          const origOpcode = this.fragmentOpcode;
          this.fragments = [];
          this.fragmentOpcode = 0;
          this.#emitMessage(origOpcode, full);
        }
      } else {
        if (fin) {
          this.#emitMessage(opcode, payload);
        } else {
          this.fragmentOpcode = opcode;
          this.fragments = [payload];
        }
      }
    }
  }

  #emitMessage(opcode, data) {
    const isBinary = opcode === 0x02;
    for (const fn of this.handlers.message) {
      fn(isBinary ? data : data.toString('utf8'), isBinary);
    }
  }

  #handleClose() {
    if (this.closed) return;
    this.closed = true;
    for (const fn of this.handlers.close) fn();
  }
}

export function acceptWebSocketUpgrade(req, socket) {
  const key = req.headers['sec-websocket-key'];
  if (!key) {
    socket.write('HTTP/1.1 400 Bad Request\r\n\r\n');
    socket.destroy();
    return null;
  }
  const accept = crypto.createHash('sha1').update(key + WS_GUID).digest('base64');
  socket.write(
    [
      'HTTP/1.1 101 Switching Protocols',
      'Upgrade: websocket',
      'Connection: Upgrade',
      `Sec-WebSocket-Accept: ${accept}`,
      '',
      '',
    ].join('\r\n')
  );
  return new WebSocketClient(socket);
}
