"use strict";

/*
 * 小组测试专用：OCR 识别当前题目，调用 DeepSeek，并在悬浮窗显示建议答案。
 * 本脚本不会点击选项、不会翻题、不会提交页面，也不会保存 API Key。
 */

var BASE_DIR = files.cwd();
var CONFIG = readJson("config.json");
var AI_CONFIG = readJson("ai-config.json");
var PARSER = require(files.join(BASE_DIR, "capture-parser.js"));
var RESULT_PATH = files.join(BASE_DIR, "live-suggest-results.json");
var ERROR_PATH = files.join(BASE_DIR, "live-suggest-error.txt");
var OCR_DEBUG_PATH = files.join(BASE_DIR, "last-screen-ocr.txt");
var ACCESS_DEBUG_PATH = files.join(BASE_DIR, "last-accessibility-text.txt");
var CAPTURE_ERROR_PATH = files.join(BASE_DIR, "last-capture-error.txt");

var stopped = false;
var image = null;
var overlay = null;
var lastUiKey = "";
var lastQuestionId = "";
var lastOcrSaveAt = 0;
var lastAccessSaveAt = 0;
var consecutiveCaptureErrors = 0;
var reauthorizationAttempts = 0;
var MAX_REAUTHORIZATION_ATTEMPTS = 2;

var apiKey = dialogs.rawInput("输入新生成的 DeepSeek API Key（仅本次运行，不保存）", "");
apiKey = String(apiKey == null ? "" : apiKey).replace(/^\s+|\s+$/g, "");
if (!/^sk-[A-Za-z0-9_-]{16,}$/.test(apiKey)) {
  throw new Error("未输入有效的 DeepSeek API Key");
}

events.observeKey();
events.onKeyDown("volume_down", function () {
  stopped = true;
  try { if (overlay) overlay.close(); } catch (ignoredClose) {}
  toast("AI 实时建议已停止");
  engines.myEngine().forceStop();
});

try {
  auto.waitFor();
  if (!images.requestScreenCapture(false)) throw new Error("截图权限被拒绝");
  try { ocr.mode = CONFIG.ocrMode || "mlkit"; } catch (ignoredMode) {}

  overlay = createOverlay();
  showOverlay("AI 修复版 V6", "等待打开测试题目", "按音量减键停止脚本");

  var delay = CONFIG.startupDelayMs || 5000;
  toast("请在 " + Math.ceil(delay / 1000) + " 秒内切到微信测试答题页");
  sleep(delay);

  var results = loadArray(RESULT_PATH);
  var cache = {};
  for (var r = 0; r < results.length; r += 1) {
    if (results[r] && results[r].id) cache[results[r].id] = results[r];
  }

  while (!stopped && results.length < (CONFIG.maxReviewedQuestions || 500)) {
    var items;
    try {
      items = readScreen();
      consecutiveCaptureErrors = 0;
    } catch (frameError) {
      consecutiveCaptureErrors += 1;
      var frameMessage = frameError && frameError.stack ? frameError.stack : String(frameError);
      try { files.write(CAPTURE_ERROR_PATH, frameMessage.replace(apiKey, "[REDACTED]")); } catch (ignoredFrameWrite) {}

      if (consecutiveCaptureErrors >= 3) {
        if (reauthorizationAttempts >= MAX_REAUTHORIZATION_ATTEMPTS) {
          showOverlay(
            "AI 修复版 V6",
            "截图授权恢复失败，脚本已停止",
            "请回到 AutoJs6 重新运行，并在系统弹窗选择“整个屏幕/立即开始”"
          );
          toastLog("截图授权连续恢复失败，V6 已停止");
          sleep(6000);
          stopped = true;
          break;
        }

        reauthorizationAttempts += 1;
        if (reauthorizeScreenCapture(reauthorizationAttempts)) {
          consecutiveCaptureErrors = 0;
          continue;
        }
      }

      showOverlay(
        "AI 修复版 V6",
        "截图暂时失败，正在自动重试",
        "连续失败 " + consecutiveCaptureErrors + " 次；请保持屏幕共享授权开启"
      );
      sleep(Math.max(1200, CONFIG.scanIntervalMs || 1500));
      continue;
    }
    var allText = items.map(function (item) { return item.label; }).join(" ");
    saveOcrSnapshot(allText);
    var markerFound = isTestPageText(allText);

    if (!markerFound) {
      lastQuestionId = "";
      showOverlay("AI 修复版 V6", "未检测到指定测试页面", "请打开福建科学素质测试题目页");
      sleep(CONFIG.scanIntervalMs || 1500);
      continue;
    }

    var parsed = PARSER.parseScreen(items, CONFIG.pageMarker, CONFIG.requireProgress !== false);
    if (!parsed) {
      lastQuestionId = "";
      showOverlay("AI 修复版 V6", "正在识别题目和选项", "请保持页面静止，确保题号和选项完整可见");
      sleep(CONFIG.scanIntervalMs || 1500);
      continue;
    }

    if (parsed.id === lastQuestionId) {
      sleep(CONFIG.scanIntervalMs || 1500);
      continue;
    }
    lastQuestionId = parsed.id;

    if (cache[parsed.id]) {
      renderRecord(cache[parsed.id], parsed.progress);
      sleep(CONFIG.scanIntervalMs || 1500);
      continue;
    }

    showOverlay("AI 正在分析 " + (parsed.progress || "当前题"), "请稍候…", shortText(parsed.question, 42));
    var record = reviewWithDeepSeek(parsed);
    record.id = parsed.id;
    record.question = parsed.question;
    record.options = parsed.options;
    record.progress = parsed.progress;
    record.reviewedAt = new Date().toISOString();
    cache[parsed.id] = record;
    results.push(record);
    files.write(RESULT_PATH, JSON.stringify(results, null, 2));
    renderRecord(record, parsed.progress);
    sleep(CONFIG.scanIntervalMs || 1500);
  }
} catch (error) {
  var message = error && error.stack ? error.stack : String(error);
  var safeMessage = message.replace(apiKey, "[REDACTED]");
  try { files.write(ERROR_PATH, safeMessage); } catch (ignoredWrite) {}
  try { showOverlay("脚本出错", "请查看 live-suggest-error.txt", shortText(safeMessage, 90)); } catch (ignoredUi) {}
  toastLog("实时建议脚本出错，已保存错误信息");
  sleep(3500);
  throw error;
} finally {
  if (image) {
    try { image.recycle(); } catch (ignoredRecycle) {}
  }
  try { images.stopScreenCapture(); } catch (ignoredStop) {}
  try { if (overlay) overlay.close(); } catch (ignoredOverlayClose) {}
}

function createOverlay() {
  var window = floaty.rawWindow(
    <vertical id="panel" w="*" h="auto" padding="14 10" bg="#E6222937">
      <text id="title" text="AI 修复版 V6" textColor="#FF93C5FD" textSize="13sp" maxLines="1" />
      <text id="answer" text="等待识别" textColor="#FFFFFFFF" textSize="20sp" textStyle="bold" maxLines="2" />
      <text id="reason" text="按音量减键停止" textColor="#FFD1D5DB" textSize="12sp" maxLines="3" />
    </vertical>
  );
  window.setSize(Math.round(device.width * 0.94), -2);
  window.setPosition(Math.round(device.width * 0.03), Math.max(120, device.height - 390));
  window.setTouchable(false);
  return window;
}

function showOverlay(title, answer, reason) {
  var uiKey = String(title) + "|" + String(answer) + "|" + String(reason);
  if (!overlay || uiKey === lastUiKey) return;
  lastUiKey = uiKey;
  ui.run(function () {
    overlay.title.setText(String(title || ""));
    overlay.answer.setText(String(answer || ""));
    overlay.reason.setText(String(reason || ""));
  });
}

function reauthorizeScreenCapture(attemptNumber) {
  showOverlay(
    "AI 修复版 V6",
    "截图授权已失效，正在重新申请",
    "第 " + attemptNumber + "/" + MAX_REAUTHORIZATION_ATTEMPTS + " 次；请在系统弹窗点击“立即开始”"
  );
  toast("请重新允许 AutoJs6 共享整个屏幕");
  try { images.stopScreenCapture(); } catch (ignoredStop) {}
  sleep(500);
  try {
    var granted = images.requestScreenCapture(false);
    if (!granted) {
      showOverlay("AI 修复版 V6", "截图授权被拒绝", "稍后将再尝试一次");
      sleep(1800);
      return false;
    }
    sleep(1000);
    showOverlay("AI 修复版 V6", "截图授权已恢复", "正在继续识别题目");
    return true;
  } catch (error) {
    var message = error && error.stack ? error.stack : String(error);
    try { files.write(CAPTURE_ERROR_PATH, message.replace(apiKey, "[REDACTED]")); } catch (ignoredWrite) {}
    showOverlay("AI 修复版 V6", "重新申请截图失败", "稍后将再尝试一次");
    sleep(1800);
    return false;
  }
}

function renderRecord(record, progress) {
  if (record.error) {
    showOverlay("AI 请求失败 " + (progress || ""), "未获得答案", shortText(record.error, 90));
    return;
  }
  var answer = (record.suggestedOption || "?") + ". " + (record.suggestedAnswer || "");
  var reviewFlag = record.needsHumanReview ? "；需人工确认" : "";
  var reason = "置信度：" + (record.confidence || "低") + reviewFlag;
  if (record.reason) reason += "｜" + record.reason;
  showOverlay("AI 建议 " + (progress || "当前题"), answer, shortText(reason, 110));
}

function reviewWithDeepSeek(parsed) {
  var optionLines = parsed.options.map(function (option) {
    return option.letter + ". " + option.text;
  }).join("\n");
  var body = {
    model: AI_CONFIG.model || "deepseek-v4-flash",
    messages: [
      {
        role: "system",
        content: "快速判断选择题。只输出 JSON：suggestedOption（单个大写字母）、reason（20字内）、confidence（高/中/低）、needsHumanReview（布尔值）。OCR 可疑或不确定时标低置信度。"
      },
      {
        role: "user",
        content: "请判断以下选择题：\n题目：" + parsed.question + "\n选项：\n" + optionLines
      }
    ],
    thinking: { type: AI_CONFIG.thinking === false ? "disabled" : "enabled" },
    response_format: { type: "json_object" },
    max_tokens: AI_CONFIG.maxTokens || 180,
    temperature: AI_CONFIG.temperature == null ? 0.1 : AI_CONFIG.temperature,
    stream: false
  };

  try {
    var response = http.postJson(AI_CONFIG.baseUrl, body, {
      headers: {
        "Authorization": "Bearer " + apiKey,
        "Accept": "application/json"
      }
    });
    var statusCode = Number(response.statusCode);
    var responseText = response.body.string();
    if (statusCode < 200 || statusCode >= 300) {
      return { error: "DeepSeek HTTP " + statusCode + "：" + responseText.slice(0, 500) };
    }
    var envelope = JSON.parse(responseText);
    if (!envelope.choices || !envelope.choices.length || !envelope.choices[0].message) {
      return { error: "DeepSeek 返回数据缺少 choices[0].message" };
    }
    var answer = JSON.parse(String(envelope.choices[0].message.content || ""));
    return normalizeReview(answer, parsed.options);
  } catch (error) {
    return { error: error && error.message ? error.message : String(error) };
  }
}

function normalizeReview(answer, options) {
  var valid = {};
  for (var i = 0; i < options.length; i += 1) valid[options[i].letter] = options[i].text;
  var letter = String(answer.suggestedOption || "").toUpperCase().replace(/[^A-H]/g, "").slice(0, 1);
  var confidence = String(answer.confidence || "低");
  if (["高", "中", "低"].indexOf(confidence) < 0) confidence = "低";
  if (!valid[letter]) {
    return {
      suggestedOption: "",
      suggestedAnswer: String(answer.suggestedAnswer || ""),
      reason: String(answer.reason || "AI 返回了无效选项"),
      confidence: "低",
      needsHumanReview: true
    };
  }
  return {
    suggestedOption: letter,
    suggestedAnswer: String(answer.suggestedAnswer || valid[letter]),
    reason: String(answer.reason || ""),
    confidence: confidence,
    needsHumanReview: Boolean(answer.needsHumanReview) || confidence === "低"
  };
}

function readScreen() {
  var accessibilityItems = readAccessibilityScreen();
  var accessibilityText = accessibilityItems.map(function (item) { return item.label; }).join(" ");
  saveAccessibilitySnapshot(accessibilityText);
  if (
    isTestPageText(accessibilityText) &&
    PARSER.parseScreen(accessibilityItems, CONFIG.pageMarker, CONFIG.requireProgress !== false)
  ) {
    return accessibilityItems;
  }

  var ocrItems = readOcrScreen();
  return ocrItems.length ? ocrItems : accessibilityItems;
}

function readAccessibilityScreen() {
  var overlayHidden = false;
  var items = [];
  var seen = {};
  try {
    if (overlay) {
      ui.run(function () { overlay.panel.setVisibility(4); });
      overlayHidden = true;
      sleep(20);
    }
    try { collectAccessibleNodes(textMatches(/.+/).find(), items, seen, false); } catch (ignoredTextQuery) {}
    try { collectAccessibleNodes(descMatches(/.+/).find(), items, seen, true); } catch (ignoredDescQuery) {}
    sortItems(items);
    return items;
  } finally {
    if (overlayHidden && overlay) {
      ui.run(function () { overlay.panel.setVisibility(0); });
    }
  }
}

function collectAccessibleNodes(nodes, items, seen, useDescription) {
  if (!nodes) return;
  var count = typeof nodes.size === "function" ? nodes.size() : Number(nodes.length || 0);
  for (var i = 0; i < count; i += 1) {
    var node = typeof nodes.get === "function" ? nodes.get(i) : nodes[i];
    if (!node) continue;
    try {
      var value = useDescription ? node.desc() : node.text();
      var label = String(value == null ? "" : value).replace(/^\s+|\s+$/g, "");
      if (!label) continue;
      var bounds = node.bounds();
      if (!bounds || bounds.right <= bounds.left || bounds.bottom <= bounds.top) continue;
      var lines = label.split(/[\r\n]+/);
      for (var j = 0; j < lines.length; j += 1) {
        var line = String(lines[j] || "").replace(/^\s+|\s+$/g, "");
        if (!line) continue;
        var key = line + "|" + bounds.left + "|" + bounds.top + "|" + bounds.right + "|" + bounds.bottom;
        if (seen[key]) continue;
        seen[key] = true;
        items.push({
          label: line,
          left: bounds.left,
          top: bounds.top + j,
          right: bounds.right,
          bottom: bounds.bottom
        });
      }
    } catch (ignoredNode) {}
  }
}

function readOcrScreen() {
  var overlayHidden = false;
  try {
    if (overlay) {
      ui.run(function () { overlay.panel.setVisibility(4); });
      overlayHidden = true;
      sleep(35);
    }
    image = images.captureScreen();
    if (!image) throw new Error("截图结果为空");
    var detected = ocr.detect(image);
    var items = [];
    for (var i = 0; i < detected.length; i += 1) {
      var item = detected[i];
      if (!item || !item.label || !item.bounds) continue;
      items.push({
        label: String(item.label),
        left: item.bounds.left,
        top: item.bounds.top,
        right: item.bounds.right,
        bottom: item.bounds.bottom
      });
    }
    image.recycle();
    image = null;
    sortItems(items);
    return items;
  } finally {
    if (overlayHidden && overlay) {
      ui.run(function () { overlay.panel.setVisibility(0); });
    }
  }
}

function sortItems(items) {
  items.sort(function (a, b) {
    var row = a.top - b.top;
    if (Math.abs(row) < 16) return a.left - b.left;
    return row;
  });
}

function shortText(value, maxLength) {
  var text = String(value == null ? "" : value).replace(/\s+/g, " ");
  return text.length > maxLength ? text.slice(0, maxLength - 1) + "…" : text;
}

function isTestPageText(allText) {
  var normalized = PARSER.normalize(allText);
  var exactMarker = PARSER.normalize(CONFIG.pageMarker || "");
  if (exactMarker && normalized.indexOf(exactMarker) >= 0) return true;

  /* OCR 常把“科学”识别成“料学”，因此使用域名和稳定关键词容错。 */
  var keywords = ["福建", "素质", "竞赛"];
  var hits = 0;
  for (var i = 0; i < keywords.length; i += 1) {
    if (normalized.indexOf(PARSER.normalize(keywords[i])) >= 0) hits += 1;
  }
  var domainFound = normalized.indexOf(PARSER.normalize("kepuchina.cn")) >= 0;
  return (domainFound && hits >= 1) || hits >= 2;
}

function saveOcrSnapshot(allText) {
  var now = Date.now();
  if (now - lastOcrSaveAt < 5000) return;
  lastOcrSaveAt = now;
  try {
    files.write(OCR_DEBUG_PATH, new Date().toISOString() + "\n" + String(allText || ""));
  } catch (ignoredWrite) {}
}

function saveAccessibilitySnapshot(allText) {
  var now = Date.now();
  if (now - lastAccessSaveAt < 5000) return;
  lastAccessSaveAt = now;
  try {
    files.write(ACCESS_DEBUG_PATH, new Date().toISOString() + "\n" + String(allText || ""));
  } catch (ignoredWrite) {}
}

function loadArray(path) {
  if (!files.exists(path)) return [];
  try {
    var value = JSON.parse(files.read(path));
    return Array.isArray(value) ? value : [];
  } catch (ignored) {
    return [];
  }
}

function readJson(name) {
  var path = files.join(BASE_DIR, name);
  if (!files.exists(path)) throw new Error("缺少文件：" + name);
  return JSON.parse(files.read(path));
}
