var sh = require("./shizukuShell");

/**
 * 强制停止指定应用进程。
 * @param {*} packageName
 */
function forceStop(packageName) {
  return sh.exec("am force-stop " + packageName);
}

/**
 * 发送 HOME 键回到桌面。
 */
function goHome() {
  return sh.exec("input keyevent 3");
}

/**
 * 在支持 sleep 的环境中按毫秒等待。
 * @param {*} ms
 */
function sleepMs(ms) {
  if (typeof sleep === "function" && ms > 0) {
    sleep(Math.round(ms));
  }
}

/**
 * 从 dumpsys activity 输出的一行里提取包名。
 * @param {*} line
 */
function extractPackageFromLine(line) {
  var text = String(line || "");
  var byComponent = text.match(/(?:^|[\s,{=])([A-Za-z][A-Za-z0-9_]*(?:\.[A-Za-z0-9_]+)+)\/[^\s}\]]+/);
  if (byComponent && byComponent[1]) {
    return byComponent[1];
  }

  var byPackageField = text.match(/(?:packageName|package|pkg)=([A-Za-z][A-Za-z0-9_]*(?:\.[A-Za-z0-9_]+)+)/);
  if (byPackageField && byPackageField[1]) {
    return byPackageField[1];
  }

  return "";
}

/**
 * 从 dumpsys activity activities 文本解析当前前台包名。
 * @param {*} text
 */
function parseForegroundPackage(text) {
  var lines = String(text || "").split(/\r?\n/);
  var markers = [
    "mResumedActivity",
    "topResumedActivity",
    "mFocusedApp",
    "mFocusedWindow",
    "mCurrentFocus",
    "ResumedActivity",
    "FocusedWindow",
    "CurrentFocus"
  ];

  for (var i = 0; i < markers.length; i += 1) {
    for (var j = 0; j < lines.length; j += 1) {
      if (lines[j].indexOf(markers[i]) < 0) continue;
      var pkg = extractPackageFromLine(lines[j]);
      if (pkg) return pkg;
    }
  }

  return "";
}

/**
 * 通过 Shizuku 读取并解析当前前台包名。
 */
function getForegroundPackage() {
  var result = sh.exec("dumpsys activity activities");
  if (!result || !result.ok) {
    return {
      ok: false,
      packageName: "",
      shellResult: result || null
    };
  }

  return {
    ok: true,
    packageName: parseForegroundPackage(result.stdout || ""),
    shellResult: result
  };
}

/**
 * 等待目标包名切换到前台。
 * @param {*} packageName
 * @param {*} options
 */
function waitForForeground(packageName, options) {
  var opts = options || {};
  var target = String(packageName || "");
  var timeoutMs = opts.timeoutMs == null ? 8000 : Number(opts.timeoutMs);
  var pollMs = opts.pollMs == null ? 400 : Number(opts.pollMs);
  var startedAt = Date.now();
  var deadline = startedAt + (isNaN(timeoutMs) ? 8000 : Math.max(0, timeoutMs));
  var lastPackageName = "";
  var lastResult = null;
  var attempts = 0;

  while (1) {
    attempts += 1;
    lastResult = getForegroundPackage();
    if (lastResult && lastResult.packageName) {
      lastPackageName = lastResult.packageName;
    }

    if (lastResult && lastResult.ok && lastResult.packageName === target) {
      return {
        ok: true,
        packageName: lastResult.packageName,
        attempts: attempts,
        costMs: Date.now() - startedAt
      };
    }

    if (Date.now() >= deadline) {
      break;
    }

    sleepMs(isNaN(pollMs) ? 400 : Math.max(0, pollMs));
  }

  return {
    ok: false,
    packageName: lastPackageName,
    attempts: attempts,
    costMs: Date.now() - startedAt,
    shellResult: lastResult && lastResult.shellResult ? lastResult.shellResult : null
  };
}

/**
 * 按启动模式构造命令并拉起目标应用。
 * @param {*} task
 */
function startApp(task) {
  var app = task.app || {};
  var launch = app.launch || {};
  var mode = launch.mode || "package";

  if (mode === "component" && launch.component) {
    return sh.exec("am start -n " + launch.component);
  }
  if (mode === "deeplink" && launch.deeplink) {
    return sh.exec("am start -a android.intent.action.VIEW -d '" + launch.deeplink + "'");
  }
  return sh.exec("am start -p " + app.packageName);
}

module.exports = {
  startApp: startApp,
  parseForegroundPackage: parseForegroundPackage,
  getForegroundPackage: getForegroundPackage,
  waitForForeground: waitForForeground,
  forceStop: forceStop,
  goHome: goHome
};
