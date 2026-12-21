// FIX: fixed center content-panel positioning and template gender form normalization.
// 通用工具：方向檢查、名稱正規化、座標限制與拖動處理。
function isLandscape() {
    try {
        var cfg = context.getResources().getConfiguration();
        return cfg.orientation === android.content.res.Configuration.ORIENTATION_LANDSCAPE;
    } catch (e) {
        return Math.max(device.width, device.height) / Math.max(1, Math.min(device.width, device.height)) > 1.2;
    }
}

function ensureLandscapeForStart() {
    if (isLandscape()) return true;
    dialogs.alert("啟動提示", "請先切換到橫屏，再點擊懸浮球啟動 PanPick 選英雄運行。");
    toast("請切換橫屏後，再點擊懸浮球啟動 PanPick 選英雄運行");
    return false;
}

function normalizeHeroFormName(name) {
  return String(name || "").replace(/（[男女](坦克|法師|法师|刺客|射手|輔助|辅助)）/g, "（$1）");
}

function normalizeHeroName(name) {
  var s = String(name || "").trim();
  if (!s) return "";

  s = s.replace(/[()]/g, function(m) {
    return m === "(" ? "（" : "）";
  });

  s = s.replace(/\s+/g, "");
  s = s.replace(/[‐‑–—－_-]/g, "");
  s = s.replace(/^[Rr]\d+/, "");
  s = s.replace(/^region\d+/i, "");
  s = s.replace(/^ally/i, "");
  s = s.replace(/^enemy/i, "");
  s = s.replace(/^ban/i, "");
  s = normalizeHeroFormName(s);

  if (NAMEALIASES[s]) return NAMEALIASES[s];

  var converted = "";
  for (var i = 0; i < s.length; i++) {
    converted += TRADTOSIMPLECHARS[s.charAt(i)] || s.charAt(i);
  }
  converted = normalizeHeroFormName(converted);

  if (NAMEALIASES[converted]) return NAMEALIASES[converted];

  return converted;
}

function lookupKey(name) {
    return normalizeHeroName(name).toLowerCase();
}

function readTextFile(path) {
    var text = files.read(path);
    if (text && text.length && text.charCodeAt(0) === 0xFEFF) {
        text = text.substring(1);
    }
    return text;
}

function parseJsonText(text) {
    if (text && text.length && text.charCodeAt(0) === 0xFEFF) {
        text = text.substring(1);
    }
    return JSON.parse(text);
}
function matrixKey(a, b) {
    return String(a) + ":" + String(b);
}

function orderKey(heroId, side, stage) {
    return String(heroId) + ":" + String(side) + ":" + String(stage);
}

function toNumber(value, fallback) {
    var n = Number(value);
    return isFinite(n) ? n : (fallback || 0);
}

function clamp(value, min, max) {
    return Math.max(min, Math.min(max, value));
}

function safeWindowX(x, estimateWidth) {
    var screenWidth = Math.max(device.width, device.height);
    var maxX = Math.max(PANEL_SAFE_MARGIN, screenWidth - estimateWidth - PANEL_SAFE_MARGIN);
    return clamp(parseInt(x), PANEL_SAFE_MARGIN, maxX);
}

function safeWindowY(y, estimateHeight) {
    var screenHeight = Math.min(device.width, device.height);
    var maxY = Math.max(PANEL_SAFE_MARGIN, screenHeight - estimateHeight - PANEL_SAFE_MARGIN);
    return clamp(parseInt(y), PANEL_SAFE_MARGIN, maxY);
}

function realWinWidth(win, fallbackWidth) {
    try {
        var w = win.getWidth();
        return w && w > 0 ? w : fallbackWidth;
    } catch (e) {
        return fallbackWidth;
    }
}

function realWinHeight(win, fallbackHeight) {
    try {
        var h = win.getHeight();
        return h && h > 0 ? h : fallbackHeight;
    } catch (e) {
        return fallbackHeight;
    }
}

function centerWindowXByRealWidth(win, fallbackWidth) {
    var screenWidth = Math.max(device.width, device.height);
    var realWidth = realWinWidth(win, fallbackWidth);
    return safeWindowX(Math.floor((screenWidth - realWidth) / 2), realWidth);
}

function applyTopBarPosition() {
    if (typeof topBarWin === "undefined" || !topBarWin) return;
    var h = realWinHeight(topBarWin, TOP_BAR_EST_HEIGHT);
    topBarWin.setPosition(centerWindowXByRealWidth(topBarWin, TOP_BAR_EST_WIDTH), safeWindowY(dp2px(6), h));
}

function setFixedViewWidth(view, widthPx) {
    if (!view) return;
    try {
        var params = view.getLayoutParams();
        if (params) {
            params.width = widthPx;
            view.setLayoutParams(params);
        }
        view.setMinimumWidth(widthPx);
    } catch (e) {}
}

function setFixedWindowWidth(win, widthPx) {
    if (!win) return;
    setFixedViewWidth(win.root, widthPx); // FIX: force px width instead of content-driven Auto.js XML width.
    setFixedViewWidth(win.card, widthPx); // FIX: keep the card from expanding when text changes.
}

function contentPanelY() {
    try {
        if (topBarWin) return topBarWin.getY() + realWinHeight(topBarWin, TOP_BAR_EST_HEIGHT) + CONTENT_PANEL_TOP_GAP;
    } catch (e) {}
    return dp2px(56);
}

function contentPanelMaxHeight() {
    var screenHeight = Math.min(device.width, device.height);
    return Math.max(dp2px(120), screenHeight - contentPanelY() - CONTENT_PANEL_BOTTOM_MARGIN);
}

function realViewHeight(view, fallbackHeight) {
    try {
        var h = view.getHeight();
        if (h && h > 0) return h;
        h = view.getMeasuredHeight();
        if (h && h > 0) return h;
    } catch (e) {}
    return fallbackHeight;
}

function measuredContentHeight(view, widthPx, fallbackHeight) {
    if (!view) return fallbackHeight;
    try {
        var widthSpec = android.view.View.MeasureSpec.makeMeasureSpec(widthPx, android.view.View.MeasureSpec.EXACTLY);
        var heightSpec = android.view.View.MeasureSpec.makeMeasureSpec(0, android.view.View.MeasureSpec.UNSPECIFIED);
        view.measure(widthSpec, heightSpec);
        var h = view.getMeasuredHeight();
        if (h && h > 0) return h;
    } catch (e) {}
    try {
        var current = view.getHeight();
        if (current && current > 0) return current;
    } catch (e2) {}
    return fallbackHeight;
}

function setResultScrollHeight() {
    if (typeof resultWin === "undefined" || !resultWin || !resultWin.resultScroll) return;
    try {
        var headerHeight = realViewHeight(resultWin.header, dp2px(26));
        var maxScroll = Math.max(dp2px(90), contentPanelMaxHeight() - headerHeight - dp2px(12));
        var contentHeight = measuredContentHeight(resultWin.resultList, CONTENT_PANEL_WIDTH - dp2px(12), maxScroll);
        var targetHeight = Math.max(dp2px(90), Math.min(contentHeight, maxScroll));
        var params = resultWin.resultScroll.getLayoutParams();
        params.height = targetHeight; // FIX: dynamic content height with internal ScrollView overflow.
        resultWin.resultScroll.setLayoutParams(params);
    } catch (e) {}
}

function setTextWinPosition() {
    if (typeof textWin === "undefined" || !textWin) return;
    setFixedWindowWidth(textWin, CONTENT_PANEL_WIDTH); // FIX: lineup panel uses the same fixed safe-zone width.
    var columnWidth = Math.floor((CONTENT_PANEL_WIDTH - dp2px(34)) / 2);
    setFixedViewWidth(textWin.allyBlock, columnWidth); // FIX: both lineup columns fill the fixed 2100px panel.
    setFixedViewWidth(textWin.enemyBlock, columnWidth);
    setFixedViewWidth(textWin.txtAlly, columnWidth);
    setFixedViewWidth(textWin.txtEnemy, columnWidth);
    textWin.setPosition(CONTENT_PANEL_X, contentPanelY());
}

function setResultWinPosition() {
    if (typeof resultWin === "undefined" || !resultWin) return;
    setFixedWindowWidth(resultWin, CONTENT_PANEL_WIDTH); // FIX: recommendation panel never resizes with content.
    setResultScrollHeight();
    resultWin.setPosition(CONTENT_PANEL_X, contentPanelY());
}

function applyAllWindowPositions() {
    applyTopBarPosition();
    setTextWinPosition();
    setResultWinPosition();
}

function recenterWindowsLater() {
    threads.start(function() {
        sleep(80);
        ui.run(function() {
            applyAllWindowPositions(); // FIX: delayed layout pass only reapplies the fixed safe-zone positions.
        });
    });
}

function attachDrag(view, win, estimateWidth, estimateHeight, clickHandler) {
    var startRawX = 0;
    var startRawY = 0;
    var startWinX = 0;
    var startWinY = 0;
    var startTime = 0;

    view.setOnTouchListener(function(target, event) {
        switch (event.getAction()) {
            case event.ACTION_DOWN:
                startRawX = event.getRawX();
                startRawY = event.getRawY();
                startWinX = win.getX();
                startWinY = win.getY();
                startTime = new Date().getTime();
                return true;
            case event.ACTION_MOVE:
                var nextX = safeWindowX(startWinX + event.getRawX() - startRawX, estimateWidth);
                var nextY = safeWindowY(startWinY + event.getRawY() - startRawY, estimateHeight);
                win.setPosition(nextX, nextY);
                if (win === topBarWin) {
                    setTextWinPosition();
                    setResultWinPosition(); // FIX: content panels follow the top bar, but remain non-draggable.
                }
                return true;
            case event.ACTION_UP:
                var elapsed = new Date().getTime() - startTime;
                var moved = Math.abs(event.getRawX() - startRawX) > 8 || Math.abs(event.getRawY() - startRawY) > 8;
                if (!moved && elapsed < 250 && clickHandler) clickHandler();
                return true;
        }
        return false;
    });
}
function cycleValue(current, values) {
    var index = values.indexOf(current);
    return values[(index + 1 + values.length) % values.length];
}
function truncateText(text, maxLength) {
    text = String(text || "");
    if (text.length <= maxLength) return text;
    return text.slice(0, Math.max(1, maxLength - 1)) + "…";
}
function hasFileExtension(name, extensions) {
    name = String(name || '').toLowerCase();
    for (var i = 0; i < extensions.length; i++) {
        var ext = extensions[i];
        if (name.length >= ext.length && name.substring(name.length - ext.length) === ext) return true;
    }
    return false;
}
