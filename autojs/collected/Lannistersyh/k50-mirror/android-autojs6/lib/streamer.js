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
