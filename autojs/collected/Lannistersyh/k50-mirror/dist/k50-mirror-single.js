"ui";
// K50 Mirror Single-File AutoJs6 Bundle (auto-generated)
var __k50_global = typeof global !== "undefined" ? global : this;

// === BEGIN lib/protocol.js ===
(function(module, exports){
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

}).call(__k50_global, undefined, undefined);
// === END lib/protocol.js ===

// === BEGIN lib/capabilities.js ===
(function(module, exports){
/**
 * AutoJs6 capability detection and progressive privilege elevation (Accessibility / Shizuku / Root).
 */
(function (root) {
  var Context = android.content.Context;
  var PowerManager = android.os.PowerManager;
  var Build = android.os.Build;
  var Settings = android.provider.Settings;
  var Intent = android.content.Intent;
  var Uri = android.net.Uri;

  function getAccessibilityService() {
    try {
      if (typeof auto !== "undefined" && auto && auto.service) {
        return auto.service;
      }
    } catch (e) {}
    try {
      if (typeof runtime !== "undefined" && runtime && runtime.accessibilityBridge) {
        return runtime.accessibilityBridge.getService();
      }
    } catch (e2) {}
    return null;
  }

  function hasOverlayPermission() {
    try {
      if (typeof floaty !== "undefined" && typeof floaty.checkPermission === "function") {
        return !!floaty.checkPermission();
      }
    } catch (e) {}
    try {
      if (Build.VERSION.SDK_INT >= 23) {
        return !!Settings.canDrawOverlays(context);
      }
      return true;
    } catch (e2) {
      return false;
    }
  }

  function isBatteryOptimizationIgnored() {
    try {
      if (Build.VERSION.SDK_INT < 23) return true;
      var pm = context.getSystemService(Context.POWER_SERVICE);
      if (!pm) return false;
      return !!pm.isIgnoringBatteryOptimizations(context.getPackageName());
    } catch (e) {
      return false;
    }
  }

  function runShizuku(cmd) {
    if (typeof shizuku === "undefined") {
      return { ok: false, code: -1, result: "", error: "shizuku module unavailable" };
    }
    try {
      var res;
      if (typeof shizuku.exec === "function") {
        res = shizuku.exec(cmd);
      } else if (typeof shizuku === "function") {
        res = shizuku(cmd);
      } else {
        return { ok: false, code: -1, result: "", error: "unsupported shizuku api" };
      }
      if (res && typeof res === "object" && "code" in res) {
        return {
          ok: res.code === 0,
          code: res.code,
          result: String(res.result || ""),
          error: String(res.error || "")
        };
      }
      return { ok: true, code: 0, result: String(res || ""), error: "" };
    } catch (e) {
      return { ok: false, code: -1, result: "", error: String(e) };
    }
  }

  function detectShizuku() {
    if (typeof shizuku === "undefined") return false;
    try {
      if (typeof shizuku.isRunning === "function" && !shizuku.isRunning()) {
        return false;
      }
      if (typeof shizuku.hasPermission === "function" && !shizuku.hasPermission()) {
        return false;
      }
    } catch (e) {}
    var probe = runShizuku("id");
    return !!(probe.ok && (probe.result.indexOf("uid=2000") >= 0 || probe.result.indexOf("uid=0") >= 0 || probe.result.length > 0));
  }

  function detectRoot() {
    try {
      if (typeof shell === "function") {
        var res = shell("id", true);
        if (res && res.code === 0 && String(res.result || "").indexOf("uid=0") >= 0) {
          return true;
        }
      }
    } catch (e) {}
    return false;
  }

  function runPrivilegedShell(cmd, state) {
    if (state && state.shizuku) {
      var sr = runShizuku(cmd);
      if (sr.ok) return sr;
    }
    if (state && state.root && typeof shell === "function") {
      try {
        var rr = shell(cmd, true);
        return {
          ok: rr && rr.code === 0,
          code: rr ? rr.code : -1,
          result: rr ? String(rr.result || "") : "",
          error: rr ? String(rr.error || "") : ""
        };
      } catch (e) {
        return { ok: false, code: -1, result: "", error: String(e) };
      }
    }
    return { ok: false, code: -1, result: "", error: "no elevated privilege" };
  }

  function grantPersistentMediaProjection(state) {
    var pkg = String(context.getPackageName());
    return runPrivilegedShell("appops set " + pkg + " PROJECT_MEDIA allow", state);
  }

  function openBatteryOptimizationSettings() {
    try {
      var intent = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
      intent.setData(Uri.parse("package:" + context.getPackageName()));
      intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      context.startActivity(intent);
      return true;
    } catch (e) {
      try {
        var fallback = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        fallback.setData(Uri.parse("package:" + context.getPackageName()));
        fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(fallback);
        return true;
      } catch (e2) {
        return false;
      }
    }
  }

  function openAppDetailsSettings() {
    try {
      var intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
      intent.setData(Uri.parse("package:" + context.getPackageName()));
      intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      context.startActivity(intent);
      return true;
    } catch (e) {
      return false;
    }
  }

  function openAccessibilitySettings() {
    try {
      app.startActivity({ action: "android.settings.ACCESSIBILITY_SETTINGS" });
      return true;
    } catch (e) {
      return false;
    }
  }

  function getSummary(screenCaptureReady) {
    var hasAcc = !!getAccessibilityService();
    var hasFloaty = hasOverlayPermission();
    var hasShizuku = detectShizuku();
    var hasRoot = detectRoot();
    var batIgnored = isBatteryOptimizationIgnored();
    return {
      accessibility: hasAcc,
      floaty: hasFloaty,
      screenCapture: !!screenCaptureReady,
      shizuku: hasShizuku,
      root: hasRoot,
      batteryIgnored: batIgnored,
      sdkInt: Number(Build.VERSION.SDK_INT),
      androidVersion: String(Build.VERSION.RELEASE || ""),
      brand: String(Build.BRAND || ""),
      model: String(Build.MODEL || "")
    };
  }

  var api = {
    getAccessibilityService: getAccessibilityService,
    hasOverlayPermission: hasOverlayPermission,
    isBatteryOptimizationIgnored: isBatteryOptimizationIgnored,
    detectShizuku: detectShizuku,
    detectRoot: detectRoot,
    runShizuku: runShizuku,
    runPrivilegedShell: runPrivilegedShell,
    grantPersistentMediaProjection: grantPersistentMediaProjection,
    openBatteryOptimizationSettings: openBatteryOptimizationSettings,
    openAppDetailsSettings: openAppDetailsSettings,
    openAccessibilitySettings: openAccessibilitySettings,
    getSummary: getSummary
  };

  if (typeof module !== "undefined" && module.exports) {
    module.exports = api;
  } else {
    root.K50Capabilities = api;
  }
})(typeof global !== "undefined" ? global : this);

}).call(__k50_global, undefined, undefined);
// === END lib/capabilities.js ===

// === BEGIN lib/streamer.js ===
(function(module, exports){
/**
 * Adaptive screen capture & JPEG streaming loop for AutoJs6.
 * Reuses a single scaled Bitmap + Canvas + ByteArrayOutputStream to prevent GC spikes / OOM.
 */
(function (root) {
  var Bitmap = android.graphics.Bitmap;
  var CompressFormat = android.graphics.Bitmap.CompressFormat;
  var Canvas = android.graphics.Canvas;
  var Paint = android.graphics.Paint;
  var Rect = android.graphics.Rect;
  var ByteArrayOutputStream = java.io.ByteArrayOutputStream;
  var Context = android.content.Context;
  var WindowManager = android.view.WindowManager;

  function createStreamer(caps) {
    var running = false;
    var captureReady = false;
    var workerThread = null;

    var config = {
      preset: "smooth",
      maxEdge: 720,
      quality: 66,
      targetFps: 26,
      paused: false
    };

    var reusableBitmap = null;
    var reusableCanvas = null;
    var reusableW = 0;
    var reusableH = 0;
    var paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    var baos = new ByteArrayOutputStream(65536);

    var seq = 0;
    var lastSig = null;
    var lastFrameSentAt = 0;
    var fpsCount = 0;
    var fpsWindowStart = Date.now();
    var currentFps = 0;

    function getDisplayRotation() {
      try {
        var wm = context.getSystemService(Context.WINDOW_SERVICE);
        if (wm && wm.getDefaultDisplay) {
          return Number(wm.getDefaultDisplay().getRotation()) || 0;
        }
      } catch (e) {}
      return 0;
    }

    function ensureScreenCapture() {
      if (captureReady) return true;
      try {
        var ok = false;
        try {
          ok = !!images.requestScreenCapture({ orientation: "auto" });
        } catch (errOpt) {
          ok = !!images.requestScreenCapture();
        }
        captureReady = ok;
        return ok;
      } catch (e) {
        captureReady = false;
        return false;
      }
    }

    function releaseReusable() {
      if (reusableBitmap && !reusableBitmap.isRecycled()) {
        try { reusableBitmap.recycle(); } catch (e) {}
      }
      reusableBitmap = null;
      reusableCanvas = null;
      reusableW = 0;
      reusableH = 0;
    }

    function ensureReusable(targetW, targetH) {
      if (reusableBitmap && reusableW === targetW && reusableH === targetH && !reusableBitmap.isRecycled()) {
        return reusableBitmap;
      }
      releaseReusable();
      reusableBitmap = Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888);
      reusableCanvas = new Canvas(reusableBitmap);
      reusableW = targetW;
      reusableH = targetH;
      return reusableBitmap;
    }

    function computeSampleSignature(bmp, w, h) {
      var hash = 2166136261;
      var stepX = Math.max(1, Math.floor(w / 6));
      var stepY = Math.max(1, Math.floor(h / 8));
      for (var y = Math.floor(stepY / 2); y < h; y += stepY) {
        for (var x = Math.floor(stepX / 2); x < w; x += stepX) {
          var p = bmp.getPixel(x, y);
          hash = (hash ^ (p & 0xffffff)) * 16777619;
          hash = hash | 0;
        }
      }
      return hash + ":" + w + "x" + h;
    }

    function updateConfig(nextCfg) {
      if (!nextCfg) return;
      if (nextCfg.preset) config.preset = String(nextCfg.preset);
      if (typeof nextCfg.maxEdge === "number" && nextCfg.maxEdge >= 240 && nextCfg.maxEdge <= 2160) {
        config.maxEdge = Math.round(nextCfg.maxEdge);
      }
      if (typeof nextCfg.quality === "number" && nextCfg.quality >= 20 && nextCfg.quality <= 95) {
        config.quality = Math.round(nextCfg.quality);
      }
      if (typeof nextCfg.targetFps === "number" && nextCfg.targetFps >= 1 && nextCfg.targetFps <= 60) {
        config.targetFps = Math.round(nextCfg.targetFps);
      }
      if (typeof nextCfg.paused === "boolean") {
        config.paused = nextCfg.paused;
      }
      lastSig = null;
    }

    function start(writer, onStatus, onError) {
      stop();
      running = true;
      lastSig = null;
      fpsCount = 0;
      fpsWindowStart = Date.now();
      currentFps = 0;

      workerThread = threads.start(function () {
        if (!captureReady) {
          var summary = caps.getSummary(false);
          if (summary.shizuku || summary.root) {
            caps.grantPersistentMediaProjection(summary);
          }
          if (!ensureScreenCapture()) {
            running = false;
            if (onStatus) {
              onStatus("error", "未获得截屏权限，请在手机 AutoJs6 点击“授权截屏”并允许立即开始");
            }
            return;
          }
        }

        if (onStatus) {
          onStatus("streaming", "屏幕镜像推流已启动");
        }

        var lastScreenOn = true;

        while (running) {
          var loopStart = Date.now();
          var targetInterval = Math.max(16, Math.round(1000 / Math.max(1, config.targetFps)));

          try {
            var screenOn = true;
            try { screenOn = !!device.isScreenOn(); } catch (e) {}

            if (!screenOn) {
              if (lastScreenOn && onStatus) {
                onStatus("screen_off", "手机屏幕已熄灭");
              }
              lastScreenOn = false;
              java.lang.Thread.sleep(450);
              continue;
            }
            if (!lastScreenOn && onStatus) {
              onStatus("screen_on", "手机屏幕已唤醒");
              lastSig = null;
            }
            lastScreenOn = true;

            if (config.paused) {
              java.lang.Thread.sleep(200);
              continue;
            }

            var img = null;
            try {
              img = images.captureScreen();
              if (!img) {
                java.lang.Thread.sleep(80);
                continue;
              }
              var srcBmp = img.getBitmap();
              if (!srcBmp || srcBmp.isRecycled()) {
                java.lang.Thread.sleep(50);
                continue;
              }

              var devW = srcBmp.getWidth();
              var devH = srcBmp.getHeight();
              if (devW <= 0 || devH <= 0) {
                java.lang.Thread.sleep(50);
                continue;
              }

              var longEdge = Math.max(devW, devH);
              var scale = longEdge > config.maxEdge ? config.maxEdge / longEdge : 1;
              var streamW = Math.max(2, Math.round(devW * scale));
              var streamH = Math.max(2, Math.round(devH * scale));

              var targetBmp = ensureReusable(streamW, streamH);
              var srcRect = new Rect(0, 0, devW, devH);
              var dstRect = new Rect(0, 0, streamW, streamH);
              reusableCanvas.drawBitmap(srcBmp, srcRect, dstRect, paint);

              var sig = computeSampleSignature(targetBmp, streamW, streamH);
              var now = Date.now();
              var forceKeyframe = (now - lastFrameSentAt) >= 900;

              if (sig !== lastSig || forceKeyframe) {
                baos.reset();
                targetBmp.compress(CompressFormat.JPEG, config.quality, baos);
                var jpegBytes = baos.toByteArray();
                seq = (seq + 1) >>> 0;
                var rot = getDisplayRotation();
                var flags = 1 | (sig !== lastSig ? 2 : 0);

                writer.sendVideoFrame(devW, devH, streamW, streamH, rot, flags, seq, jpegBytes);
                lastSig = sig;
                lastFrameSentAt = now;

                fpsCount++;
                if (now - fpsWindowStart >= 1000) {
                  currentFps = Math.round((fpsCount * 1000) / Math.max(1, now - fpsWindowStart));
                  fpsCount = 0;
                  fpsWindowStart = now;
                }
              }
            } finally {
              if (img && typeof img.recycle === "function") {
                try { img.recycle(); } catch (eRec) {}
              }
            }
          } catch (loopErr) {
            var msg = String(loopErr || "");
            if (msg.indexOf("Socket") >= 0 || msg.indexOf("Broken pipe") >= 0 || msg.indexOf("closed") >= 0) {
              running = false;
              if (onError) onError(loopErr);
              break;
            }
            java.lang.Thread.sleep(120);
          }

          var elapsed = Date.now() - loopStart;
          var sleepMs = targetInterval - elapsed;
          if (sleepMs > 2) {
            java.lang.Thread.sleep(sleepMs);
          }
        }

        releaseReusable();
      });
    }

    function stop() {
      running = false;
      if (workerThread) {
        try { workerThread.interrupt(); } catch (e) {}
        workerThread = null;
      }
      releaseReusable();
    }

    return {
      ensureScreenCapture: ensureScreenCapture,
      isCaptureReady: function () { return captureReady; },
      setCaptureReady: function (val) { captureReady = !!val; },
      updateConfig: updateConfig,
      getConfig: function () { return config; },
      getFps: function () { return currentFps; },
      start: start,
      stop: stop
    };
  }

  if (typeof module !== "undefined" && module.exports) {
    module.exports = { createStreamer: createStreamer };
  } else {
    root.K50Streamer = { createStreamer: createStreamer };
  }
})(typeof global !== "undefined" ? global : this);

}).call(__k50_global, undefined, undefined);
// === END lib/streamer.js ===

// === BEGIN lib/touch_input.js ===
(function(module, exports){
/**
 * Real-time touch, swipe, navigation, volume, and text/clipboard injection for AutoJs6.
 * Uses AccessibilityService GestureDescription.StrokeDescription.continueStroke when supported
 * for iPhone-Mirroring-like live dragging, with safe fallback to gesture()/swipe()/Shizuku.
 */
(function (root) {
  var GestureDescription = android.accessibilityservice.GestureDescription;
  var GestureResultCallback = android.accessibilityservice.AccessibilityService.GestureResultCallback;
  var AccessibilityNodeInfo = android.view.accessibility.AccessibilityNodeInfo;
  var Path = android.graphics.Path;
  var Bundle = android.os.Bundle;
  var Build = android.os.Build;
  var Handler = android.os.Handler;
  var Looper = android.os.Looper;
  var Context = android.content.Context;
  var AudioManager = android.media.AudioManager;

  function createTouchInput(caps) {
    var mainHandler = new Handler(Looper.getMainLooper());
    var canContinueStroke = Build.VERSION.SDK_INT >= 26;
    var activeStroke = null;
    var inFlight = false;
    var pointerDown = false;
    var pointerIdSeq = 0;
    var activePointerSeq = 0;
    var downX = 0;
    var downY = 0;
    var downAt = 0;
    var lastDispatchedX = 0;
    var lastDispatchedY = 0;
    var pendingPoints = [];
    var pendingRelease = false;
    var dragTrail = [];

    function getService() {
      return caps.getAccessibilityService();
    }

    function clampCoord(val, maxVal) {
      var n = Math.round(Number(val) || 0);
      if (n < 1) n = 1;
      if (maxVal > 2 && n > maxVal - 1) n = maxVal - 1;
      return n;
    }

    function resolveXY(msg) {
      var devW = Number(msg.devW) || Number(device.width) || 1440;
      var devH = Number(msg.devH) || Number(device.height) || 3200;
      var x = typeof msg.nx === "number" ? msg.nx * devW : Number(msg.x);
      var y = typeof msg.ny === "number" ? msg.ny * devH : Number(msg.y);
      return {
        x: clampCoord(x, devW),
        y: clampCoord(y, devH),
        devW: devW,
        devH: devH
      };
    }

    function resetDragState() {
      activeStroke = null;
      inFlight = false;
      pointerDown = false;
      pendingPoints = [];
      pendingRelease = false;
      dragTrail = [];
    }

    function buildCallback(seq) {
      try {
        return new JavaAdapter(GestureResultCallback, {
          onCompleted: function () {
            if (seq !== activePointerSeq) return;
            inFlight = false;
            flushPendingStroke(seq);
          },
          onCancelled: function () {
            if (seq !== activePointerSeq) return;
            resetDragState();
          }
        });
      } catch (e) {
        canContinueStroke = false;
        return null;
      }
    }

    function flushPendingStroke(seq) {
      if (seq !== activePointerSeq || inFlight || !activeStroke) return;
      var service = getService();
      if (!service) {
        resetDragState();
        return;
      }

      if (pendingPoints.length === 0 && !pendingRelease) {
        return;
      }

      var path = new Path();
      path.moveTo(lastDispatchedX, lastDispatchedY);
      var targetX = lastDispatchedX;
      var targetY = lastDispatchedY;

      for (var i = 0; i < pendingPoints.length; i++) {
        var pt = pendingPoints[i];
        path.lineTo(pt.x, pt.y);
        targetX = pt.x;
        targetY = pt.y;
      }
      if (pendingPoints.length === 0) {
        path.lineTo(lastDispatchedX, lastDispatchedY);
      }

      var segDur = Math.min(80, Math.max(18, pendingPoints.length * 16));
      var willContinue = !pendingRelease;
      pendingPoints = [];

      try {
        var nextStroke = activeStroke.continueStroke(path, 0, segDur, willContinue);
        var gesture = new GestureDescription.Builder().addStroke(nextStroke).build();
        lastDispatchedX = targetX;
        lastDispatchedY = targetY;

        if (!willContinue) {
          activeStroke = null;
          pointerDown = false;
          pendingRelease = false;
          inFlight = false;
          service.dispatchGesture(gesture, null, mainHandler);
          return;
        }

        activeStroke = nextStroke;
        inFlight = true;
        var cb = buildCallback(seq);
        if (!cb || !service.dispatchGesture(gesture, cb, mainHandler)) {
          resetDragState();
        }
      } catch (e) {
        resetDragState();
      }
    }

    function dispatchSimpleTap(x, y, holdMs) {
      var service = getService();
      var dur = Math.max(25, Math.min(2000, Number(holdMs) || 45));
      if (service && Build.VERSION.SDK_INT >= 24) {
        try {
          var path = new Path();
          path.moveTo(x, y);
          var stroke = new GestureDescription.StrokeDescription(path, 0, dur);
          var gesture = new GestureDescription.Builder().addStroke(stroke).build();
          if (service.dispatchGesture(gesture, null, mainHandler)) {
            return true;
          }
        } catch (e) {}
      }
      if (typeof press === "function") {
        try {
          return !!press(x, y, dur);
        } catch (e2) {}
      }
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        return caps.runPrivilegedShell("input tap " + x + " " + y, state).ok;
      }
      return false;
    }

    function dispatchSwipe(x1, y1, x2, y2, duration) {
      var dur = Math.max(40, Math.min(3000, Math.round(Number(duration) || 220)));
      var service = getService();
      if (service && Build.VERSION.SDK_INT >= 24) {
        try {
          var path = new Path();
          path.moveTo(x1, y1);
          path.lineTo(x2, y2);
          var stroke = new GestureDescription.StrokeDescription(path, 0, dur);
          var gesture = new GestureDescription.Builder().addStroke(stroke).build();
          if (service.dispatchGesture(gesture, null, mainHandler)) {
            return true;
          }
        } catch (e) {}
      }
      if (typeof swipe === "function") {
        try {
          return !!swipe(x1, y1, x2, y2, dur);
        } catch (e2) {}
      }
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        return caps.runPrivilegedShell("input swipe " + x1 + " " + y1 + " " + x2 + " " + y2 + " " + dur, state).ok;
      }
      return false;
    }

    function handleTouch(msg) {
      var action = String(msg.action || "");
      var pt = resolveXY(msg);

      if (action === "tap") {
        return dispatchSimpleTap(pt.x, pt.y, 45);
      }
      if (action === "long_press") {
        return dispatchSimpleTap(pt.x, pt.y, msg.duration || 650);
      }
      if (action === "swipe") {
        var devW = pt.devW;
        var devH = pt.devH;
        var x2 = typeof msg.nx2 === "number" ? clampCoord(msg.nx2 * devW, devW) : clampCoord(msg.x2, devW);
        var y2 = typeof msg.ny2 === "number" ? clampCoord(msg.ny2 * devH, devH) : clampCoord(msg.y2, devH);
        return dispatchSwipe(pt.x, pt.y, x2, y2, msg.duration || 220);
      }

      if (action === "down") {
        resetDragState();
        pointerDown = true;
        pointerIdSeq++;
        activePointerSeq = pointerIdSeq;
        downX = pt.x;
        downY = pt.y;
        downAt = Date.now();
        lastDispatchedX = pt.x;
        lastDispatchedY = pt.y;
        dragTrail = [[pt.x, pt.y]];

        var service = getService();
        if (service && canContinueStroke) {
          var cb = buildCallback(activePointerSeq);
          if (cb) {
            try {
              var path = new Path();
              path.moveTo(pt.x, pt.y);
              path.lineTo(pt.x, pt.y);
              var stroke = new GestureDescription.StrokeDescription(path, 0, 25, true);
              var gesture = new GestureDescription.Builder().addStroke(stroke).build();
              activeStroke = stroke;
              inFlight = true;
              if (service.dispatchGesture(gesture, cb, mainHandler)) {
                return true;
              }
            } catch (e) {}
          }
          resetDragState();
          pointerDown = true;
          downX = pt.x;
          downY = pt.y;
          downAt = Date.now();
          dragTrail = [[pt.x, pt.y]];
        }
        return true;
      }

      if (action === "move") {
        if (!pointerDown) return false;
        var lastTrailPt = dragTrail[dragTrail.length - 1];
        if (!lastTrailPt || Math.abs(lastTrailPt[0] - pt.x) >= 2 || Math.abs(lastTrailPt[1] - pt.y) >= 2) {
          dragTrail.push([pt.x, pt.y]);
        }
        if (activeStroke && canContinueStroke) {
          pendingPoints.push({ x: pt.x, y: pt.y });
          if (!inFlight) {
            flushPendingStroke(activePointerSeq);
          }
        }
        return true;
      }

      if (action === "up") {
        if (!pointerDown) return false;
        if (activeStroke && canContinueStroke) {
          pendingPoints.push({ x: pt.x, y: pt.y });
          pendingRelease = true;
          if (!inFlight) {
            flushPendingStroke(activePointerSeq);
          }
          return true;
        }

        // Fallback mode: execute tap or swipe based on movement & elapsed time
        var dx = pt.x - downX;
        var dy = pt.y - downY;
        var dist = Math.sqrt(dx * dx + dy * dy);
        var held = Math.max(40, Date.now() - downAt);
        resetDragState();

        if (dist < 10) {
          return dispatchSimpleTap(pt.x, pt.y, held > 320 ? Math.min(held, 1200) : 45);
        }
        return dispatchSwipe(downX, downY, pt.x, pt.y, Math.min(800, Math.max(80, held)));
      }

      if (action === "cancel") {
        if (activeStroke && canContinueStroke) {
          pendingRelease = true;
          if (!inFlight) flushPendingStroke(activePointerSeq);
          return true;
        }
        resetDragState();
        return true;
      }

      return false;
    }

    function adjustVolume(direction) {
      try {
        var am = context.getSystemService(Context.AUDIO_SERVICE);
        if (am) {
          am.adjustVolume(direction, AudioManager.FLAG_SHOW_UI);
          return true;
        }
      } catch (e) {}
      var state = caps.getSummary(false);
      if (state.shizuku || state.root) {
        var key = direction > 0 ? 24 : (direction < 0 ? 25 : 164);
        return caps.runPrivilegedShell("input keyevent " + key, state).ok;
      }
      return false;
    }

    function handleNav(msg) {
      var action = String(msg.action || "");
      var service = getService();
      var state = caps.getSummary(false);

      if (action === "back") {
        if (service && service.performGlobalAction(1)) return true;
        if (typeof back === "function" && back()) return true;
        return caps.runPrivilegedShell("input keyevent 4", state).ok;
      }
      if (action === "home") {
        if (service && service.performGlobalAction(2)) return true;
        if (typeof home === "function" && home()) return true;
        return caps.runPrivilegedShell("input keyevent 3", state).ok;
      }
      if (action === "recents") {
        if (service && service.performGlobalAction(3)) return true;
        if (typeof recents === "function" && recents()) return true;
        return caps.runPrivilegedShell("input keyevent 187", state).ok;
      }
      if (action === "notifications") {
        if (service && service.performGlobalAction(4)) return true;
        if (typeof notifications === "function" && notifications()) return true;
        return caps.runPrivilegedShell("cmd statusbar expand-notifications", state).ok;
      }
      if (action === "quick_settings") {
        if (service && service.performGlobalAction(5)) return true;
        if (typeof quickSettings === "function" && quickSettings()) return true;
        return caps.runPrivilegedShell("cmd statusbar expand-settings", state).ok;
      }
      if (action === "power_dialog") {
        if (service && service.performGlobalAction(6)) return true;
        return false;
      }
      if (action === "split_screen") {
        if (service && service.performGlobalAction(7)) return true;
        return false;
      }
      if (action === "lock") {
        if (service && Build.VERSION.SDK_INT >= 28 && service.performGlobalAction(8)) return true;
        return caps.runPrivilegedShell("input keyevent 26", state).ok;
      }
      if (action === "screenshot") {
        if (service && Build.VERSION.SDK_INT >= 28 && service.performGlobalAction(9)) return true;
        return caps.runPrivilegedShell("input keyevent 120", state).ok;
      }
      if (action === "wake") {
        try { device.wakeUp(); } catch (e) {}
        if (state.shizuku || state.root) {
          caps.runPrivilegedShell("input keyevent 224", state);
        }
        return true;
      }
      if (action === "vol_up") return adjustVolume(AudioManager.ADJUST_RAISE);
      if (action === "vol_down") return adjustVolume(AudioManager.ADJUST_LOWER);
      if (action === "vol_mute") {
        try {
          var am = context.getSystemService(Context.AUDIO_SERVICE);
          if (am && Build.VERSION.SDK_INT >= 23) {
            am.adjustVolume(AudioManager.ADJUST_TOGGLE_MUTE, AudioManager.FLAG_SHOW_UI);
            return true;
          }
        } catch (e) {}
        return caps.runPrivilegedShell("input keyevent 164", state).ok;
      }
      return false;
    }

    function findEditableFocus(service) {
      if (!service) return null;
      try {
        var focused = service.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        if (focused && focused.isEditable()) return focused;
      } catch (e) {}

      try {
        var rootNode = service.getRootInActiveWindow();
        if (!rootNode) return null;
        var queue = [rootNode];
        var fallbackEditable = null;
        while (queue.length > 0) {
          var node = queue.shift();
          if (!node) continue;
          if (node.isEditable()) {
            if (node.isFocused()) return node;
            if (!fallbackEditable) fallbackEditable = node;
          }
          var cnt = node.getChildCount();
          for (var i = 0; i < cnt; i++) {
            queue.push(node.getChild(i));
          }
        }
        return fallbackEditable;
      } catch (e2) {
        return null;
      }
    }

    function safeSetClipboard(text) {
      try {
        if (typeof setClip === "function") {
          setClip(String(text));
          return true;
        }
      } catch (e) {}
      return false;
    }

    function handleText(msg) {
      var mode = String(msg.mode || "input");
      var text = msg.text != null ? String(msg.text) : "";
      var keyCode = msg.keyCode ? String(msg.keyCode) : "";
      var service = getService();
      var state = caps.getSummary(false);

      if (mode === "key") {
        if (keyCode === "ESCAPE") return handleNav({ action: "back" });
        if (keyCode === "HOME") return handleNav({ action: "home" });
        if (keyCode === "ENTER") {
          if (state.shizuku || state.root) {
            if (caps.runPrivilegedShell("input keyevent 66", state).ok) return true;
          }
          var enterNode = findEditableFocus(service);
          if (enterNode && Build.VERSION.SDK_INT >= 30) {
            try {
              var enterAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER.getId();
              if (enterNode.performAction(enterAction)) return true;
            } catch (e) {}
          }
          return false;
        }
        if (keyCode === "BACKSPACE") {
          if (state.shizuku || state.root) {
            if (caps.runPrivilegedShell("input keyevent 67", state).ok) return true;
          }
          var delNode = findEditableFocus(service);
          if (delNode) {
            var cur = String(delNode.getText() || "");
            if (cur.length > 0) {
              var selStart = delNode.getTextSelectionStart();
              var selEnd = delNode.getTextSelectionEnd();
              var nextText;
              if (selStart >= 0 && selEnd > selStart && selEnd <= cur.length) {
                nextText = cur.slice(0, selStart) + cur.slice(selEnd);
              } else if (selStart > 0 && selStart <= cur.length) {
                nextText = cur.slice(0, selStart - 1) + cur.slice(selStart);
              } else {
                nextText = cur.slice(0, cur.length - 1);
              }
              var args = new Bundle();
              args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, nextText);
              return !!delNode.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args);
            }
          }
          return false;
        }
        if (keyCode === "TAB" && (state.shizuku || state.root)) {
          return caps.runPrivilegedShell("input keyevent 61", state).ok;
        }
        return false;
      }

      if (!text) return false;

      // Always update Android clipboard when pasting, or paste via AccessibilityNodeInfo
      if (mode === "paste") {
        safeSetClipboard(text);
        var pasteTarget = findEditableFocus(service);
        if (pasteTarget && pasteTarget.performAction(AccessibilityNodeInfo.ACTION_PASTE)) {
          return true;
        }
        return true;
      }

      // Standard text input: try accessibility paste first (inserts at cursor cleanly even for Chinese!)
      var target = findEditableFocus(service);
      if (target) {
        safeSetClipboard(text);
        if (target.performAction(AccessibilityNodeInfo.ACTION_PASTE)) {
          return true;
        }
        var existing = String(target.getText() || "");
        var bundle = new Bundle();
        bundle.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, existing + text);
        if (target.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, bundle)) {
          return true;
        }
      }

      // ASCII fallback via Shizuku/Root input text
      if ((state.shizuku || state.root) && /^[\x20-\x7e]+$/.test(text)) {
        var escaped = text.replace(/([\\"'`$&|;<>()\[\]{}*?!~#\s])/g, "\\$1");
        if (caps.runPrivilegedShell("input text " + escaped, state).ok) {
          return true;
        }
      }

      safeSetClipboard(text);
      return false;
    }

    return {
      handleTouch: handleTouch,
      handleNav: handleNav,
      handleText: handleText,
      resetDragState: resetDragState
    };
  }

  if (typeof module !== "undefined" && module.exports) {
    module.exports = { createTouchInput: createTouchInput };
  } else {
    root.K50TouchInput = { createTouchInput: createTouchInput };
  }
})(typeof global !== "undefined" ? global : this);

}).call(__k50_global, undefined, undefined);
// === END lib/touch_input.js ===

// === BEGIN lib/file_receiver.js ===
(function(module, exports){
/**
 * Streaming file receiver saving incoming Mac files to /sdcard/Download/K50Mirror/.
 */
(function (root) {
  var File = java.io.File;
  var FileOutputStream = java.io.FileOutputStream;
  var Environment = android.os.Environment;
  var MediaScannerConnection = android.media.MediaScannerConnection;

  function sanitizeFilename(name) {
    var base = String(name || "file.bin").replace(/[\/\\:*?"<>|\x00-\x1f]/g, "_");
    if (!base || base === "." || base === "..") base = "file.bin";
    return base.slice(0, 140);
  }

  function createFileReceiver() {
    var current = null;

    function getDownloadDir() {
      var dl = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
      var dir = new File(dl, "K50Mirror");
      if (!dir.exists()) dir.mkdirs();
      return dir;
    }

    function uniqueTargetFile(dir, name) {
      var target = new File(dir, name);
      if (!target.exists()) return target;
      var dot = name.lastIndexOf(".");
      var stem = dot > 0 ? name.slice(0, dot) : name;
      var ext = dot > 0 ? name.slice(dot) : "";
      for (var i = 1; i < 1000; i++) {
        var candidate = new File(dir, stem + "_" + i + ext);
        if (!candidate.exists()) return candidate;
      }
      return new File(dir, stem + "_" + Date.now() + ext);
    }

    function abort() {
      if (current && current.fos) {
        try { current.fos.close(); } catch (e) {}
      }
      if (current && current.file && current.file.exists()) {
        try { current.file.delete(); } catch (e2) {}
      }
      current = null;
    }

    function start(meta) {
      abort();
      var safeName = sanitizeFilename(meta && meta.name);
      var dir = getDownloadDir();
      var file = uniqueTargetFile(dir, safeName);
      var fos = new FileOutputStream(file);
      current = {
        id: meta && meta.id ? String(meta.id) : String(Date.now()),
        name: String(file.getName()),
        path: String(file.getAbsolutePath()),
        expectedSize: Number(meta && meta.size) || 0,
        received: 0,
        file: file,
        fos: fos
      };
      return { ok: true, name: current.name, path: current.path };
    }

    function writeChunk(bytes) {
      if (!current || !current.fos) {
        throw new Error("No active file upload");
      }
      if (bytes && bytes.length > 0) {
        current.fos.write(bytes, 0, bytes.length);
        current.received += bytes.length;
      }
    }

    function finish() {
      if (!current) {
        return { ok: false, error: "No active file upload" };
      }
      var info = current;
      current = null;
      try {
        info.fos.flush();
        info.fos.close();
      } catch (e) {}

      try {
        MediaScannerConnection.scanFile(context, [info.path], null, null);
      } catch (e2) {}

      return {
        ok: true,
        id: info.id,
        name: info.name,
        path: info.path,
        received: info.received
      };
    }

    return {
      start: start,
      writeChunk: writeChunk,
      finish: finish,
      abort: abort
    };
  }

  if (typeof module !== "undefined" && module.exports) {
    module.exports = { createFileReceiver: createFileReceiver };
  } else {
    root.K50FileReceiver = { createFileReceiver: createFileReceiver };
  }
})(typeof global !== "undefined" ? global : this);

}).call(__k50_global, undefined, undefined);
// === END lib/file_receiver.js ===
var K50Protocol = __k50_global.K50Protocol;
var K50Capabilities = __k50_global.K50Capabilities;
var K50Streamer = __k50_global.K50Streamer;
var K50TouchInput = __k50_global.K50TouchInput;
var K50FileReceiver = __k50_global.K50FileReceiver;

// === BEGIN main.js ===
/**
 * K50 Mirror - AutoJs6 Phone Agent
 * Runs on Redmi K50 (MIUI / HyperOS) inside AutoJs6.
 */

var ServerSocket = java.net.ServerSocket;
var Socket = java.net.Socket;
var InetSocketAddress = java.net.InetSocketAddress;
var DatagramSocket = java.net.DatagramSocket;
var DatagramPacket = java.net.DatagramPacket;
var InetAddress = java.net.InetAddress;
var NetworkInterface = java.net.NetworkInterface;
var DataInputStream = java.io.DataInputStream;
var DataOutputStream = java.io.DataOutputStream;
var BufferedInputStream = java.io.BufferedInputStream;
var BufferedOutputStream = java.io.BufferedOutputStream;
var Context = android.content.Context;
var PowerManager = android.os.PowerManager;
var WifiManager = android.net.wifi.WifiManager;
var Build = android.os.Build;

var Proto = (typeof K50Protocol !== "undefined") ? K50Protocol : require("./lib/protocol.js");
var Caps = (typeof K50Capabilities !== "undefined") ? K50Capabilities : require("./lib/capabilities.js");
var StreamerMod = (typeof K50Streamer !== "undefined") ? K50Streamer : require("./lib/streamer.js");
var TouchMod = (typeof K50TouchInput !== "undefined") ? K50TouchInput : require("./lib/touch_input.js");
var FileRecvMod = (typeof K50FileReceiver !== "undefined") ? K50FileReceiver : require("./lib/file_receiver.js");

var PACKET = Proto.PACKET;
var storage = storages.create("k50_mirror_cfg_v1");

function generatePin() {
  return String(Math.floor(100000 + Math.random() * 900000));
}

var cfg = {
  port: Number(storage.get("port", Proto.DEFAULT_TCP_PORT)) || Proto.DEFAULT_TCP_PORT,
  pin: String(storage.get("pin", "")) || generatePin(),
  autoStart: !!storage.get("autoStart", false),
  showPill: storage.get("showPill", true) !== false,
  reverseMacIp: String(storage.get("reverseMacIp", ""))
};
storage.put("pin", cfg.pin);

var streamer = StreamerMod.createStreamer(Caps);
var touchInput = TouchMod.createTouchInput(Caps);
var fileReceiver = FileRecvMod.createFileReceiver();

var serviceRunning = false;
var tcpServerSocket = null;
var udpSocket = null;
var activeSocket = null;
var activeWriter = null;
var wakeLock = null;
var wifiLock = null;
var pillWindow = null;
var connectedMacName = "";
var lastStatusText = "未启动服务";

function getWlanIp() {
  try {
    var ifaces = NetworkInterface.getNetworkInterfaces();
    var fallback = "";
    while (ifaces && ifaces.hasMoreElements()) {
      var iface = ifaces.nextElement();
      if (!iface || iface.isLoopback() || !iface.isUp()) continue;
      var name = String(iface.getName() || "").toLowerCase();
      var addrs = iface.getInetAddresses();
      while (addrs && addrs.hasMoreElements()) {
        var addr = addrs.nextElement();
        if (addr instanceof java.net.Inet4Address && !addr.isLoopbackAddress()) {
          var host = String(addr.getHostAddress() || "");
          if (name.indexOf("wlan") === 0 || name.indexOf("ap") === 0) {
            return host;
          }
          if (!fallback) fallback = host;
        }
      }
    }
    if (fallback) return fallback;
  } catch (e) {}

  try {
    var wm = context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
    if (wm) {
      var ipInt = wm.getConnectionInfo().getIpAddress();
      if (ipInt !== 0) {
        return (ipInt & 0xff) + "." + ((ipInt >> 8) & 0xff) + "." + ((ipInt >> 16) & 0xff) + "." + ((ipInt >> 24) & 0xff);
      }
    }
  } catch (e2) {}
  return "0.0.0.0";
}

function getBatteryInfo() {
  var level = -1;
  var charging = false;
  try {
    level = device.getBattery();
  } catch (e) {}
  try {
    charging = !!device.isCharging();
  } catch (e2) {}
  return { battery: level, charging: charging };
}

function acquireLocks() {
  try {
    var pm = context.getSystemService(Context.POWER_SERVICE);
    if (pm && !wakeLock) {
      wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "K50Mirror:WakeLock");
      wakeLock.setReferenceCounted(false);
      wakeLock.acquire();
    }
  } catch (e) {}
  try {
    var wm = context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
    if (wm && !wifiLock) {
      var mode = WifiManager.WIFI_MODE_FULL_HIGH_PERF || WifiManager.WIFI_MODE_FULL;
      wifiLock = wm.createWifiLock(mode, "K50Mirror:WifiLock");
      wifiLock.setReferenceCounted(false);
      wifiLock.acquire();
    }
  } catch (e2) {}
}

function releaseLocks() {
  try { if (wakeLock && wakeLock.isHeld()) wakeLock.release(); } catch (e) {}
  wakeLock = null;
  try { if (wifiLock && wifiLock.isHeld()) wifiLock.release(); } catch (e2) {}
  wifiLock = null;
}

function updatePill(text, colorHex) {
  ui.run(function () {
    if (pillWindow && pillWindow.pillText) {
      pillWindow.pillText.setText(text);
      if (colorHex) pillWindow.pillDot.setTextColor(colors.parseColor(colorHex));
    }
  });
}

function ensurePill() {
  if (!cfg.showPill || !Caps.hasOverlayPermission() || pillWindow) return;
  try {
    pillWindow = floaty.rawWindow(
      <horizontal id="pillBox" bg="#CC111622" padding="10 5" gravity="center_vertical">
        <text id="pillDot" text="● " textColor="#38BDF8" textSize="11sp" />
        <text id="pillText" text="K50 镜像待机" textColor="#E2E8F0" textSize="11sp" />
      </horizontal>
    );
    pillWindow.setPosition(24, 160);
    pillWindow.setTouchable(true);
    pillWindow.pillBox.setOnClickListener(function () {
      toast("K50 镜像状态: " + lastStatusText);
    });
  } catch (e) {
    pillWindow = null;
  }
}

function closePill() {
  if (pillWindow) {
    try { pillWindow.close(); } catch (e) {}
    pillWindow = null;
  }
}

function buildDeviceInfo() {
  var capSummary = Caps.getSummary(streamer.isCaptureReady());
  var bat = getBatteryInfo();
  return {
    model: String(Build.MODEL || "Redmi K50"),
    brand: String(Build.BRAND || "Redmi"),
    androidVersion: capSummary.androidVersion,
    sdkInt: capSummary.sdkInt,
    width: Number(device.width) || 1440,
    height: Number(device.height) || 3200,
    rotation: 0,
    appVersion: "1.0.0",
    battery: bat.battery,
    charging: bat.charging,
    ip: getWlanIp(),
    port: cfg.port,
    capabilities: capSummary
  };
}

function closeActiveClient() {
  streamer.stop();
  touchInput.resetDragState();
  fileReceiver.abort();
  connectedMacName = "";
  activeWriter = null;
  if (activeSocket) {
    try { activeSocket.close(); } catch (e) {}
    activeSocket = null;
  }
}

function handleAuthorizedSession(socket) {
  closeActiveClient();
  activeSocket = socket;
  try {
    socket.setTcpNoDelay(true);
    socket.setSoTimeout(30000);
  } catch (e) {}

  var dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
  var dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
  var writer = Proto.createPacketWriter(dos);
  activeWriter = writer;

  var authed = false;

  try {
    while (serviceRunning && !socket.isClosed()) {
      var pkt = Proto.readNextPacket(dis);
      var type = pkt.type;

      if (!authed) {
        if (type !== PACKET.AUTH_REQ) {
          writer.sendJson(PACKET.AUTH_RES, { ok: false, reason: "Authentication required" });
          break;
        }
        var authBody = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        if (String(authBody.token || "") !== cfg.pin) {
          writer.sendJson(PACKET.AUTH_RES, { ok: false, reason: "配对码 (PIN) 不匹配" });
          break;
        }
        authed = true;
        connectedMacName = String(authBody.clientName || "Mac");
        lastStatusText = "已连接 " + connectedMacName;
        updatePill("镜像中 · " + connectedMacName, "#34D399");
        refreshUiStatus();

        writer.sendJson(PACKET.AUTH_RES, {
          ok: true,
          deviceInfo: buildDeviceInfo()
        });

        streamer.start(
          writer,
          function (level, message) {
            try {
              writer.sendJson(PACKET.STATUS_EVENT, {
                level: level,
                message: message,
                deviceInfo: buildDeviceInfo()
              });
            } catch (eSend) {}
          },
          function () {
            try { socket.close(); } catch (eClose) {}
          }
        );
        continue;
      }

      if (type === PACKET.PING) {
        var pingObj = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var bat = getBatteryInfo();
        writer.sendJson(PACKET.PONG, {
          t: pingObj.t || Date.now(),
          battery: bat.battery,
          charging: bat.charging,
          screenOn: !!device.isScreenOn(),
          fps: streamer.getFps(),
          capabilities: Caps.getSummary(streamer.isCaptureReady())
        });
      } else if (type === PACKET.TOUCH) {
        touchInput.handleTouch(JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}"));
      } else if (type === PACKET.NAV) {
        var navMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var navOk = touchInput.handleNav(navMsg);
        writer.sendJson(PACKET.ACK, { id: navMsg.id, ok: navOk, action: "nav:" + navMsg.action });
      } else if (type === PACKET.TEXT) {
        var textMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var txtOk = touchInput.handleText(textMsg);
        writer.sendJson(PACKET.ACK, { id: textMsg.id, ok: txtOk, action: "text" });
      } else if (type === PACKET.STREAM_CFG) {
        var scfg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        streamer.updateConfig(scfg);
        writer.sendJson(PACKET.ACK, { ok: true, action: "stream_cfg", data: streamer.getConfig() });
      } else if (type === PACKET.CLIPBOARD) {
        var clipMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        if (clipMsg.action === "set" && clipMsg.text != null) {
          try { setClip(String(clipMsg.text)); } catch (eClip) {}
          writer.sendJson(PACKET.ACK, { id: clipMsg.id, ok: true, action: "clipboard_set" });
        } else if (clipMsg.action === "get") {
          var curClip = "";
          try { curClip = String(getClip() || ""); } catch (eGetClip) {}
          writer.sendJson(PACKET.CLIPBOARD_PUSH, { text: curClip });
        }
      } else if (type === PACKET.FILE_START) {
        var fStart = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var fRes = fileReceiver.start(fStart);
        writer.sendJson(PACKET.ACK, { id: fStart.id, ok: fRes.ok, action: "file_start", data: fRes });
      } else if (type === PACKET.FILE_CHUNK) {
        fileReceiver.writeChunk(pkt.payload);
      } else if (type === PACKET.FILE_END) {
        var fEnd = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var endRes = fileReceiver.finish();
        if (endRes.ok) {
          toast("已收到文件: " + endRes.name);
        }
        writer.sendJson(PACKET.ACK, { id: fEnd.id, ok: endRes.ok, action: "file_end", data: endRes });
      } else if (type === PACKET.SCRIPT_CMD) {
        var cmdObj = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        handleScriptCmd(cmdObj, writer);
      }
    }
  } catch (err) {
    // Connection closed or timeout
  } finally {
    if (activeSocket === socket) {
      closeActiveClient();
      lastStatusText = serviceRunning ? "等待 Mac 连接 (" + getWlanIp() + ":" + cfg.port + ")" : "未启动服务";
      updatePill(serviceRunning ? "K50 镜像待机" : "已停止", serviceRunning ? "#38BDF8" : "#94A3B8");
      refreshUiStatus();
    } else {
      try { socket.close(); } catch (eClose2) {}
    }
  }
}

function handleScriptCmd(cmdObj, writer) {
  var action = String(cmdObj.action || "");
  if (action === "status") {
    writer.sendJson(PACKET.ACK, {
      id: cmdObj.id,
      ok: true,
      action: "script_status",
      data: {
        runningCount: engines.all().length,
        deviceInfo: buildDeviceInfo()
      }
    });
  } else if (action === "stop_others") {
    var me = engines.myEngine();
    var all = engines.all();
    var stopped = 0;
    for (var i = 0; i < all.length; i++) {
      if (all[i].getId() !== me.getId()) {
        all[i].forceStop();
        stopped++;
      }
    }
    writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: true, action: "stop_others", data: { stopped: stopped } });
  } else if (action === "exec" && cmdObj.code) {
    try {
      engines.execScript("K50MirrorRemoteTask", String(cmdObj.code));
      writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: true, action: "exec" });
    } catch (e) {
      writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: false, action: "exec", message: String(e) });
    }
  }
}

function startUdpDiscoveryLoop() {
  threads.start(function () {
    try {
      udpSocket = new DatagramSocket(Proto.DEFAULT_UDP_PORT);
      udpSocket.setBroadcast(true);
      udpSocket.setSoTimeout(3000);
      var buf = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 1024);

      while (serviceRunning) {
        try {
          var pkt = new DatagramPacket(buf, buf.length);
          udpSocket.receive(pkt);
          var msg = String(new java.lang.String(pkt.getData(), 0, pkt.getLength(), "UTF-8")).trim();
          if (msg.indexOf(Proto.DISCOVERY_MAGIC) === 0) {
            var replyObj = {
              magic: Proto.DISCOVERY_MAGIC,
              name: String(Build.MODEL || "Redmi K50"),
              brand: String(Build.BRAND || "Redmi"),
              ip: getWlanIp(),
              port: cfg.port,
              width: Number(device.width) || 1440,
              height: Number(device.height) || 3200,
              busy: !!activeSocket
            };
            var replyBytes = Proto.utf8Bytes(JSON.stringify(replyObj));
            var replyPkt = new DatagramPacket(replyBytes, replyBytes.length, pkt.getAddress(), pkt.getPort());
            udpSocket.send(replyPkt);
          }
        } catch (timeoutOrErr) {}
      }
    } catch (e) {
      console.error("UDP discovery error: " + e);
    } finally {
      if (udpSocket) {
        try { udpSocket.close(); } catch (eClose) {}
        udpSocket = null;
      }
    }
  });
}

function startTcpServerLoop() {
  threads.start(function () {
    try {
      tcpServerSocket = new ServerSocket();
      tcpServerSocket.setReuseAddress(true);
      tcpServerSocket.bind(new InetSocketAddress(cfg.port));
      lastStatusText = "等待 Mac 连接 (" + getWlanIp() + ":" + cfg.port + ")";
      updatePill("K50 镜像待机", "#38BDF8");
      refreshUiStatus();

      while (serviceRunning) {
        try {
          var client = tcpServerSocket.accept();
          threads.start(function () {
            handleAuthorizedSession(client);
          });
        } catch (acceptErr) {
          if (serviceRunning) sleep(200);
        }
      }
    } catch (err) {
      lastStatusText = "端口监听失败: " + err;
      serviceRunning = false;
      refreshUiStatus();
    } finally {
      if (tcpServerSocket) {
        try { tcpServerSocket.close(); } catch (eClose) {}
        tcpServerSocket = null;
      }
    }
  });
}

function connectReverseToMac(macIp) {
  if (!macIp) {
    toast("请先填写 Mac 的局域网 IP");
    return;
  }
  storage.put("reverseMacIp", macIp);
  threads.start(function () {
    try {
      if (!serviceRunning) {
        startService();
        sleep(300);
      }
      var sock = new Socket();
      sock.connect(new InetSocketAddress(macIp, Proto.DEFAULT_REVERSE_TCP_PORT), 5000);
      handleAuthorizedSession(sock);
    } catch (e) {
      toast("连接 Mac 失败: " + e);
    }
  });
}

function startService() {
  if (serviceRunning) return;
  serviceRunning = true;
  acquireLocks();
  ensurePill();
  startUdpDiscoveryLoop();
  startTcpServerLoop();
  refreshUiStatus();
}

function stopService() {
  serviceRunning = false;
  closeActiveClient();
  if (tcpServerSocket) {
    try { tcpServerSocket.close(); } catch (e) {}
    tcpServerSocket = null;
  }
  if (udpSocket) {
    try { udpSocket.close(); } catch (e2) {}
    udpSocket = null;
  }
  releaseLocks();
  closePill();
  lastStatusText = "未启动服务";
  refreshUiStatus();
}

// =========================================================================
// AutoJs6 Material Dark Dashboard UI
// =========================================================================
ui.statusBarColor("#0B0F19");
ui.layout(
  <scroll bg="#0B0F19">
    <vertical padding="16">
      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <horizontal gravity="center_vertical">
          <vertical layout_weight="1">
            <text text="K50 手机镜像服务" textColor="#F8FAFC" textSize="20sp" textStyle="bold" />
            <text id="subtitleText" text="基于 AutoJs6 · Wi-Fi 远程控制" textColor="#94A3B8" textSize="12sp" marginTop="2" />
          </vertical>
          <text id="statusBadge" text="待机" textColor="#38BDF8" bg="#1E293B" padding="10 4" textSize="12sp" />
        </horizontal>

        <text id="connInfoText" text="Wi-Fi IP: 读取中..." textColor="#E2E8F0" textSize="14sp" marginTop="12" />
        <text id="pinDisplayText" text="配对码 PIN: ------" textColor="#34D399" textSize="16sp" textStyle="bold" marginTop="4" />

        <horizontal marginTop="12">
          <button id="btnToggleService" text="启动镜像服务" layout_weight="1" bg="#2563EB" textColor="#FFFFFF" marginRight="6" />
          <button id="btnRegenPin" text="刷新配对码" bg="#1E293B" textColor="#E2E8F0" />
        </horizontal>
      </vertical>

      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <text text="权限与提权状态（建议全部开启）" textColor="#F8FAFC" textSize="15sp" textStyle="bold" marginBottom="10" />

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permAcc" text="○ 无障碍服务：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnAcc" text="去开启" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permFloaty" text="○ 悬浮窗权限：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnFloaty" text="去开启" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permCap" text="○ 截屏投影权限：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnCap" text="授权截屏" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permShizuku" text="○ Shizuku / Root 提权：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnShizuku" text="检测并提权" bg="#1E293B" textColor="#34D399" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical">
          <text id="permBattery" text="○ MIUI 电池优化：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnBattery" text="后台保活" bg="#1E293B" textColor="#FBBF24" textSize="12sp" h="36" />
        </horizontal>
      </vertical>

      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <text text="高级与反向连接（可选）" textColor="#F8FAFC" textSize="15sp" textStyle="bold" marginBottom="8" />
        <horizontal gravity="center_vertical" marginBottom="8">
          <text text="悬浮状态胶囊" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <switch id="swPill" checked="true" />
        </horizontal>
        <horizontal gravity="center_vertical" marginBottom="8">
          <text text="打开脚本即自动启动服务" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <switch id="swAutoStart" checked="false" />
        </horizontal>
        <horizontal gravity="center_vertical">
          <input id="inputMacIp" hint="Mac 局域网 IP（仅反向连接需要）" textColor="#F8FAFC" textColorHint="#64748B" textSize="13sp" layout_weight="1" />
          <button id="btnReverseConnect" text="主动连 Mac" bg="#1E293B" textColor="#E2E8F0" textSize="12sp" h="38" />
        </horizontal>
      </vertical>

      <vertical bg="#0F172A" padding="14">
        <text text="Redmi K50 提示：在系统最近任务长按锁定 AutoJs6，省电策略设为“无限制”，即可长连 Wi-Fi 随时从 Mac 镜像唤醒操控；若已安装 Shizuku，点击“检测并提权”还可免除每次截屏弹窗。" textColor="#94A3B8" textSize="12sp" />
      </vertical>
    </vertical>
  </scroll>
);

function refreshUiStatus() {
  ui.run(function () {
    var ip = getWlanIp();
    var sum = Caps.getSummary(streamer.isCaptureReady());

    ui.connInfoText.setText("Wi-Fi 地址: " + ip + ":" + cfg.port + "   (" + lastStatusText + ")");
    ui.pinDisplayText.setText("配对码 PIN: " + cfg.pin);

    if (connectedMacName) {
      ui.statusBadge.setText("镜像中");
      ui.statusBadge.setTextColor(colors.parseColor("#34D399"));
    } else if (serviceRunning) {
      ui.statusBadge.setText("监听中");
      ui.statusBadge.setTextColor(colors.parseColor("#38BDF8"));
    } else {
      ui.statusBadge.setText("未启动");
      ui.statusBadge.setTextColor(colors.parseColor("#94A3B8"));
    }

    ui.btnToggleService.setText(serviceRunning ? "停止镜像服务" : "启动镜像服务");
    ui.btnToggleService.setBackgroundColor(colors.parseColor(serviceRunning ? "#DC2626" : "#2563EB"));

    ui.permAcc.setText((sum.accessibility ? "● 已开启 " : "○ 未开启 ") + "无障碍服务（必需）");
    ui.permAcc.setTextColor(colors.parseColor(sum.accessibility ? "#34D399" : "#F87171"));

    ui.permFloaty.setText((sum.floaty ? "● 已开启 " : "○ 未开启 ") + "悬浮窗权限（建议）");
    ui.permFloaty.setTextColor(colors.parseColor(sum.floaty ? "#34D399" : "#FBBF24"));

    ui.permCap.setText((sum.screenCapture ? "● 已就绪 " : "○ 待授权 ") + "截屏投影权限（必需）");
    ui.permCap.setTextColor(colors.parseColor(sum.screenCapture ? "#34D399" : "#FBBF24"));

    var privLabel = sum.root ? "Root 已就绪" : (sum.shizuku ? "Shizuku 已就绪" : "标准权限（未检测到 Shizuku）");
    ui.permShizuku.setText(((sum.shizuku || sum.root) ? "● " : "○ ") + privLabel);
    ui.permShizuku.setTextColor(colors.parseColor((sum.shizuku || sum.root) ? "#34D399" : "#94A3B8"));

    ui.permBattery.setText((sum.batteryIgnored ? "● 已忽略 " : "○ 未豁免 ") + "MIUI 电池优化（防断连）");
    ui.permBattery.setTextColor(colors.parseColor(sum.batteryIgnored ? "#34D399" : "#FBBF24"));
  });
}

ui.swPill.setChecked(cfg.showPill);
ui.swAutoStart.setChecked(cfg.autoStart);
ui.inputMacIp.setText(cfg.reverseMacIp);

ui.swPill.on("check", function (checked) {
  cfg.showPill = !!checked;
  storage.put("showPill", cfg.showPill);
  if (cfg.showPill && serviceRunning) ensurePill();
  else closePill();
});

ui.swAutoStart.on("check", function (checked) {
  cfg.autoStart = !!checked;
  storage.put("autoStart", cfg.autoStart);
});

ui.btnRegenPin.on("click", function () {
  cfg.pin = generatePin();
  storage.put("pin", cfg.pin);
  refreshUiStatus();
  toast("已刷新配对码: " + cfg.pin);
});

ui.btnAcc.on("click", function () {
  Caps.openAccessibilitySettings();
});

ui.btnFloaty.on("click", function () {
  try {
    floaty.requestPermission();
  } catch (e) {
    Caps.openAppDetailsSettings();
  }
});

ui.btnCap.on("click", function () {
  threads.start(function () {
    var sum = Caps.getSummary(false);
    if (sum.shizuku || sum.root) {
      Caps.grantPersistentMediaProjection(sum);
    }
    var ok = streamer.ensureScreenCapture();
    toast(ok ? "截屏权限已就绪" : "截屏权限申请失败或被取消");
    refreshUiStatus();
  });
});

ui.btnShizuku.on("click", function () {
  threads.start(function () {
    var sum = Caps.getSummary(streamer.isCaptureReady());
    if (sum.shizuku || sum.root) {
      var res = Caps.grantPersistentMediaProjection(sum);
      toast(res.ok ? "提权成功：已授予持久化截屏权限" : ("已检测到最高权限，appops: " + res.error));
    } else {
      toast("未检测到 Shizuku 运行或授权。如需免弹窗/物理按键，请先启动 Shizuku 并授权 AutoJs6。");
    }
    refreshUiStatus();
  });
});

ui.btnBattery.on("click", function () {
  Caps.openBatteryOptimizationSettings();
});

ui.btnToggleService.on("click", function () {
  if (serviceRunning) {
    stopService();
  } else {
    threads.start(function () {
      var sum = Caps.getSummary(streamer.isCaptureReady());
      if ((sum.shizuku || sum.root) && !streamer.isCaptureReady()) {
        Caps.grantPersistentMediaProjection(sum);
      }
      if (!streamer.isCaptureReady()) {
        streamer.ensureScreenCapture();
      }
      startService();
    });
  }
});

ui.btnReverseConnect.on("click", function () {
  connectReverseToMac(String(ui.inputMacIp.getText() || "").trim());
});

ui.emitter.on("resume", function () {
  refreshUiStatus();
});

events.on("exit", function () {
  stopService();
});

refreshUiStatus();
if (cfg.autoStart) {
  threads.start(function () {
    var sum = Caps.getSummary(false);
    if (sum.shizuku || sum.root) {
      Caps.grantPersistentMediaProjection(sum);
    }
    streamer.ensureScreenCapture();
    startService();
  });
}
