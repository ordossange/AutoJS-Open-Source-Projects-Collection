"auto";

var CONFIG = {
  deviceId: "android-device-1",
  macBaseUrl: "http://192.168.1.100:3000",
  interruptPollIntervalMs: 3000,
  clipboardRetryMs: 1500,
  schedules: [
    { hour: 8, minute: 0 },
    { hour: 14, minute: 30 },
    { hour: 20, minute: 0 },
  ],
};

function tapStep(x, y, waitMs) {
  click(x, y);
  sleep(waitMs || 1000);
}

// function1: 定时执行的主流程，也就是 demo.js 的打卡逻辑
function function1() {
  log("开始执行 function1");

  sleep(3000);
  tapStep(450, 2195, 10000);
  tapStep(700, 500, 10000);
  tapStep(168, 853, 10000);
  tapStep(500, 1450, 10000);
  tapStep(450, 2200, 10000);
  tapStep(81, 206, 10000);
  tapStep(81, 206, 10000);

  log("function1 执行完成");
}

// function2: Mac 触发的一次性中断流程
function function2(payload) {
  log("开始执行 function2");

  var x = payload && typeof payload.x === "number" ? payload.x : 540;
  var y = payload && typeof payload.y === "number" ? payload.y : 1200;
  tapStep(x, y, 1000);

  log("function2 执行完成");
}

function getNextRunTime(now) {
  var candidates = [];

  for (var i = 0; i < CONFIG.schedules.length; i++) {
    var item = CONFIG.schedules[i];
    var candidate = new Date(now.getTime());
    candidate.setHours(item.hour, item.minute, 0, 0);
    candidates.push(candidate);
  }

  candidates.sort(function (a, b) {
    return a.getTime() - b.getTime();
  });

  for (var j = 0; j < candidates.length; j++) {
    if (candidates[j].getTime() > now.getTime()) {
      return candidates[j];
    }
  }

  var tomorrow = new Date(now.getTime() + 24 * 60 * 60 * 1000);
  tomorrow.setHours(CONFIG.schedules[0].hour, CONFIG.schedules[0].minute, 0, 0);
  return tomorrow;
}

function formatTime(date) {
  function pad(n) {
    return n < 10 ? "0" + n : "" + n;
  }

  return (
    date.getFullYear() +
    "-" +
    pad(date.getMonth() + 1) +
    "-" +
    pad(date.getDate()) +
    " " +
    pad(date.getHours()) +
    ":" +
    pad(date.getMinutes()) +
    ":" +
    pad(date.getSeconds())
  );
}

function safeJson(response) {
  try {
    return response.body.json();
  } catch (e) {
    log("JSON 解析失败: " + e);
    return null;
  }
}

function fetchInterrupt() {
  try {
    var response = http.get(
      CONFIG.macBaseUrl + "/interrupt/next?deviceId=" + encodeURIComponent(CONFIG.deviceId)
    );

    if (response.statusCode !== 200) {
      log("拉取中断失败，状态码: " + response.statusCode);
      return null;
    }

    return safeJson(response);
  } catch (e) {
    log("拉取中断异常: " + e);
    return null;
  }
}

function sendClipboardToMac(commandId) {
  var clipboardText = getClip();

  if (!clipboardText) {
    sleep(CONFIG.clipboardRetryMs);
    clipboardText = getClip() || "";
  }

  var payload = {
    deviceId: CONFIG.deviceId,
    commandId: commandId,
    clipboard: clipboardText,
    sentAt: formatTime(new Date()),
  };

  try {
    var response = http.postJson(CONFIG.macBaseUrl + "/clipboard", payload);
    log("剪切板回传状态码: " + response.statusCode);
  } catch (e) {
    log("剪切板回传失败: " + e);
  }
}

function processInterruptOnce() {
  var result = fetchInterrupt();

  if (!(result && result.pending && result.command)) {
    return false;
  }

  try {
    log("收到中断命令: " + JSON.stringify(result.command));
    function2(result.command.payload || {});
    sendClipboardToMac(result.command.id);
    return true;
  } catch (e) {
    log("处理中断命令失败: " + e);
    return false;
  }
}

function waitUntilNextScheduledRun(nextRun) {
  while (true) {
    var now = new Date();
    var remainingMs = nextRun.getTime() - now.getTime();

    if (remainingMs <= 0) {
      return;
    }

    processInterruptOnce();
    sleep(Math.min(CONFIG.interruptPollIntervalMs, remainingMs));
  }
}

auto.waitFor();

while (true) {
  var now = new Date();
  var nextRun = getNextRunTime(now);

  log("当前时间: " + formatTime(now));
  log("下次 function1 执行时间: " + formatTime(nextRun));

  waitUntilNextScheduledRun(nextRun);

  try {
    function1();
  } catch (e) {
    log("function1 执行失败: " + e);
  }
}
