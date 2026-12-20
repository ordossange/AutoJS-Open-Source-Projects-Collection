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
