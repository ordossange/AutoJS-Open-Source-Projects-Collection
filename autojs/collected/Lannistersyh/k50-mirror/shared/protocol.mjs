/**
 * Binary wire protocol shared between the Mac bridge and AutoJs6 phone agent.
 *
 * Frame layout:
 *   [uint8 type][uint32be length][payload bytes...]
 */

export const DEFAULT_TCP_PORT = 19527;
export const DEFAULT_REVERSE_TCP_PORT = 19528;
export const DEFAULT_UDP_PORT = 19529;
export const DEFAULT_HTTP_PORT = 19530;

export const MAX_PACKET_SIZE = 16 * 1024 * 1024; // 16 MB guard

export const PACKET = {
  AUTH_REQ: 0x01,
  AUTH_RES: 0x02,
  PING: 0x03,
  PONG: 0x04,
  FRAME: 0x10,
  TOUCH: 0x20,
  NAV: 0x21,
  TEXT: 0x22,
  STREAM_CFG: 0x23,
  CLIPBOARD: 0x24,
  FILE_START: 0x25,
  FILE_CHUNK: 0x26,
  FILE_END: 0x27,
  SCRIPT_CMD: 0x28,
  ACK: 0x30,
  CLIPBOARD_PUSH: 0x31,
  STATUS_EVENT: 0x32,
};

export const DISCOVERY_MAGIC = 'K50_MIRROR_DISCOVER_V1';

export const STREAM_PRESETS = {
  eco: { preset: 'eco', maxEdge: 540, quality: 52, targetFps: 18 },
  smooth: { preset: 'smooth', maxEdge: 720, quality: 66, targetFps: 26 },
  hd: { preset: 'hd', maxEdge: 1080, quality: 78, targetFps: 20 },
};

/**
 * Encode a typed packet with 5-byte header.
 */
export function encodePacket(type, payload = Buffer.alloc(0)) {
  const buf = Buffer.isBuffer(payload)
    ? payload
    : typeof payload === 'string'
      ? Buffer.from(payload, 'utf8')
      : Buffer.from(JSON.stringify(payload), 'utf8');

  if (buf.length > MAX_PACKET_SIZE) {
    throw new Error(`Packet size ${buf.length} exceeds limit ${MAX_PACKET_SIZE}`);
  }

  const out = Buffer.allocUnsafe(5 + buf.length);
  out.writeUInt8(type & 0xff, 0);
  out.writeUInt32BE(buf.length, 1);
  buf.copy(out, 5);
  return out;
}

export function encodeJsonPacket(type, obj) {
  return encodePacket(type, Buffer.from(JSON.stringify(obj ?? {}), 'utf8'));
}

/**
 * Encode a video frame payload:
 * [u16 devW][u16 devH][u16 streamW][u16 streamH][u8 rotation][u8 flags][u32 seq][jpegBytes...]
 */
export function encodeVideoFramePayload({
  devW,
  devH,
  streamW,
  streamH,
  rotation = 0,
  flags = 1,
  seq = 0,
  jpegBuffer,
}) {
  const header = Buffer.allocUnsafe(14);
  header.writeUInt16BE(devW & 0xffff, 0);
  header.writeUInt16BE(devH & 0xffff, 2);
  header.writeUInt16BE(streamW & 0xffff, 4);
  header.writeUInt16BE(streamH & 0xffff, 6);
  header.writeUInt8(rotation & 0xff, 8);
  header.writeUInt8(flags & 0xff, 9);
  header.writeUInt32BE(seq >>> 0, 10);
  return Buffer.concat([header, jpegBuffer]);
}

export function decodeVideoFramePayload(payload) {
  if (!Buffer.isBuffer(payload) || payload.length < 14) {
    throw new Error('Invalid video frame payload');
  }
  return {
    devW: payload.readUInt16BE(0),
    devH: payload.readUInt16BE(2),
    streamW: payload.readUInt16BE(4),
    streamH: payload.readUInt16BE(6),
    rotation: payload.readUInt8(8),
    flags: payload.readUInt8(9),
    seq: payload.readUInt32BE(10),
    jpeg: payload.subarray(14),
  };
}

/**
 * Incremental TCP stream decoder that handles fragmented/coalesced packets.
 */
export class PacketParser {
  constructor(onPacket, onError) {
    this.chunks = [];
    this.totalBytes = 0;
    this.onPacket = onPacket;
    this.onError = onError;
  }

  push(chunk) {
    if (!chunk || chunk.length === 0) return;
    this.chunks.push(chunk);
    this.totalBytes += chunk.length;

    while (this.totalBytes >= 5) {
      const head = this.#peek(5);
      const type = head.readUInt8(0);
      const length = head.readUInt32BE(1);

      if (length > MAX_PACKET_SIZE) {
        const err = new Error(`Malformed packet length: ${length}`);
        this.reset();
        if (this.onError) this.onError(err);
        return;
      }

      if (this.totalBytes < 5 + length) {
        return;
      }

      this.#consume(5);
      const payload = length > 0 ? this.#consume(length) : Buffer.alloc(0);
      this.onPacket(type, payload);
    }
  }

  reset() {
    this.chunks = [];
    this.totalBytes = 0;
  }

  #peek(n) {
    if (this.chunks[0].length >= n) {
      return this.chunks[0].subarray(0, n);
    }
    const merged = Buffer.concat(this.chunks, this.totalBytes);
    this.chunks = [merged];
    return merged.subarray(0, n);
  }

  #consume(n) {
    if (n === 0) return Buffer.alloc(0);
    if (this.chunks[0].length >= n) {
      const slice = this.chunks[0].subarray(0, n);
      if (this.chunks[0].length === n) {
        this.chunks.shift();
      } else {
        this.chunks[0] = this.chunks[0].subarray(n);
      }
      this.totalBytes -= n;
      return slice;
    }

    const out = Buffer.allocUnsafe(n);
    let offset = 0;
    while (offset < n) {
      const first = this.chunks[0];
      const take = Math.min(first.length, n - offset);
      first.copy(out, offset, 0, take);
      offset += take;
      if (take === first.length) {
        this.chunks.shift();
      } else {
        this.chunks[0] = first.subarray(take);
      }
    }
    this.totalBytes -= n;
    return out;
  }
}

export function clampNorm(val) {
  const num = Number(val);
  if (!Number.isFinite(num)) return 0;
  return Math.max(0, Math.min(1, num));
}
