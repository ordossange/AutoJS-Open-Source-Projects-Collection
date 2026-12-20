/**
 * AutoJs6 Rhino binary wire protocol helpers.
 * Mirrors shared/protocol.mjs on the Mac side.
 */
(function (root) {
  var ByteBuffer = java.nio.ByteBuffer;
  var ReentrantLock = java.util.concurrent.locks.ReentrantLock;

  var MAX_PACKET_SIZE = 16 * 1024 * 1024;

  var PACKET = {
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
    STATUS_EVENT: 0x32
  };

  function utf8Bytes(str) {
    return new java.lang.String(String(str || "")).getBytes("UTF-8");
  }

  function bytesToUtf8(bytes) {
    if (!bytes || bytes.length === 0) return "";
    return String(new java.lang.String(bytes, "UTF-8"));
  }

  function createPacketWriter(dos) {
    var lock = new ReentrantLock();
    return {
      sendBytes: function (type, payloadBytes) {
        var len = payloadBytes ? payloadBytes.length : 0;
        if (len > MAX_PACKET_SIZE) {
          throw new Error("Packet too large: " + len);
        }
        lock.lock();
        try {
          dos.writeByte(type & 0xff);
          dos.writeInt(len);
          if (len > 0) {
            dos.write(payloadBytes, 0, len);
          }
          dos.flush();
        } finally {
          lock.unlock();
        }
      },
      sendJson: function (type, obj) {
        var bytes = utf8Bytes(JSON.stringify(obj || {}));
        this.sendBytes(type, bytes);
      },
      sendVideoFrame: function (devW, devH, streamW, streamH, rotation, flags, seq, jpegBytes) {
        var jpegLen = jpegBytes ? jpegBytes.length : 0;
        var header = ByteBuffer.allocate(14);
        header.putShort(devW & 0xffff);
        header.putShort(devH & 0xffff);
        header.putShort(streamW & 0xffff);
        header.putShort(streamH & 0xffff);
        header.put(rotation & 0xff);
        header.put(flags & 0xff);
        header.putInt(seq | 0);
        var hdrBytes = header.array();

        lock.lock();
        try {
          dos.writeByte(PACKET.FRAME);
          dos.writeInt(14 + jpegLen);
          dos.write(hdrBytes, 0, 14);
          if (jpegLen > 0) {
            dos.write(jpegBytes, 0, jpegLen);
          }
          dos.flush();
        } finally {
          lock.unlock();
        }
      }
    };
  }

  function readNextPacket(dis) {
    var type = dis.readUnsignedByte();
    var len = dis.readInt();
    if (len < 0 || len > MAX_PACKET_SIZE) {
      throw new Error("Invalid packet length: " + len);
    }
    var buf = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, len);
    if (len > 0) {
      dis.readFully(buf);
    }
    return {
      type: type,
      payload: buf
    };
  }

  var api = {
    DEFAULT_TCP_PORT: 19527,
    DEFAULT_REVERSE_TCP_PORT: 19528,
    DEFAULT_UDP_PORT: 19529,
    DISCOVERY_MAGIC: "K50_MIRROR_DISCOVER_V1",
    PACKET: PACKET,
    utf8Bytes: utf8Bytes,
    bytesToUtf8: bytesToUtf8,
    createPacketWriter: createPacketWriter,
    readNextPacket: readNextPacket
  };

  if (typeof module !== "undefined" && module.exports) {
    module.exports = api;
  } else {
    root.K50Protocol = api;
  }
})(typeof global !== "undefined" ? global : this);
