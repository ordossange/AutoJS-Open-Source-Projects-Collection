"ui";
// ============================================================
//  企业微信体育考试帮手  v1.1  (UI 版)
//  原理：无障碍读取 WebView DOM → 归一化题干 → 查内置题库
//        → 按"答案文本"匹配选项 → 点击 → 横滑翻页
// ============================================================

// 日志路径：打包应用没有共享存储权限，写 /sdcard/ 会静默失败（旧版一直停在旧日志就是这个原因）
// 应用专属外部目录无需权限，adb 也能直接读
var LOG_PATH = "/sdcard/exam_log.txt";
try {
    var _ext = context.getExternalFilesDir(null);
    if (_ext) LOG_PATH = _ext.getAbsolutePath() + "/exam_log.txt";
} catch (e) {}
var MAX_Q = 0;          // 0 = 不限
var WAIT_AFTER_TAP = 1500;
var PAGE_TIMEOUT = 5000;

var SW = 1260, SH = 2800;
try { SW = device.width; SH = device.height; } catch (e) {}

var running = false;
var logLines = [];
function now() {
    var d = new Date();
    function p(n) { return n < 10 ? "0" + n : "" + n; }
    return p(d.getHours()) + ":" + p(d.getMinutes()) + ":" + p(d.getSeconds());
}
function log(s) {
    logLines.push(now() + " " + s);
    try { console.log(s); } catch (e) {}
}
function saveLog() { try { files.write(LOG_PATH, logLines.join("\n") + "\n"); } catch (e) {} }

// ---------------- 界面 ----------------
ui.layout(
    <scroll bg="#f5f6fa">
        <vertical padding="20">
            <text text="企业微信体育考试帮手" textSize="21sp" textStyle="bold"
                  textColor="#1a2233" gravity="center" marginTop="16"/>
            <text id="ver" textSize="12sp" textColor="#8a93a6" gravity="center"
                  marginTop="6" text="v1.1.0"/>

            <card w="*" marginTop="18" cardCornerRadius="12dp" cardElevation="2dp">
                <vertical padding="18">
                    <text id="tBank" textSize="14sp" textColor="#2b3445" text="题库：加载中…"/>
                    <text id="tA11y" textSize="14sp" textColor="#2b3445" marginTop="10" text="无障碍：检测中…"/>
                    <text id="tStat" textSize="14sp" textColor="#2b3445" marginTop="10" text="状态：就绪"/>
                    <text id="tPage" textSize="14sp" textColor="#2b3445" marginTop="10" text="进度：—"/>
                    <button id="btnA11y" text="去开启无障碍服务" textSize="15sp" marginTop="14"
                            bg="#ffe9c7" textColor="#8a5a00" visibility="gone"/>
                </vertical>
            </card>

            <button id="btnStart" text="开始答题" textSize="18sp" marginTop="22"
                    bg="#2f6bdb" textColor="#ffffff"/>
            <button id="btnStop" text="停止" textSize="18sp" marginTop="12" enabled="false"
                    bg="#e4e7ee" textColor="#2b3445"/>

            <card w="*" marginTop="22" cardCornerRadius="12dp" cardElevation="1dp">
                <vertical padding="16">
                    <text text="使用步骤" textSize="14sp" textStyle="bold" textColor="#1a2233"/>
                    <text textSize="13sp" textColor="#5a6478" marginTop="8"
                          text="1. 首次使用要先开启无障碍服务"/>
                    <text textSize="13sp" textColor="#5a6478" marginTop="4"
                          text="2. 在企业微信里打开考试或模拟练习页面"/>
                    <text textSize="13sp" textColor="#5a6478" marginTop="4"
                          text="3. 回到本页点「开始答题」"/>
                    <text textSize="13sp" textColor="#5a6478" marginTop="4"
                          text="4. 切回考试页面，它会自动作答并翻页"/>
                    <text textSize="12sp" textColor="#9aa3b5" marginTop="10"
                          text="停止方式：点「停止」，或长按音量减键"/>
                </vertical>
            </card>
        </vertical>
    </scroll>
);

function setText(id, s) {
    try { ui.run(function () { ui[id].setText(s); }); } catch (e) {}
}

// ---------------- 悬浮窗（可拖动）----------------
var fw = null;
function showFloaty() {
    if (fw) { try { fw.setVisibility(0); } catch (e) {} return; }
    try {
        fw = floaty.window(
            <frame id="froot" w="262" h="auto" bg="#dd1a1f2e" padding="12">
                <vertical id="fbox" w="auto" h="auto">
                    <horizontal w="auto" h="auto">
                        <text id="ftitle" text="● 考试帮手" textColor="#ffffff" textSize="13sp" textStyle="bold"/>
                        <text id="fk" text="  —" textColor="#8ab4f8" textSize="13sp" textStyle="bold"/>
                    </horizontal>
                    <text id="fs" text="已就绪" textColor="#a5d6a7" textSize="12sp" marginTop="6"/>
                    <text id="fp" text="等待识别题目…" textColor="#eceff1" textSize="11sp" marginTop="4"/>
                    <text id="fh" text="点答 0 · 未命中 0" textColor="#90a4ae" textSize="10sp" marginTop="4"/>
                </vertical>
            </frame>
        );
        try { fw.setPosition(40, 420); } catch (e) {}

        // 拖动绑定必须延迟：floaty.window() 返回时 FloatyService 还没把窗口 addWindow/inflate 完，
        // 那时 fw["froot"] 是 null，立刻绑 setOnTouchListener 会静默失败（实测：1.5s 后才有视图）
        var vx = 0, vy = 0, dx = 0, dy = 0;
        var drag = function (view, event) {
            switch (event.getAction()) {
                case event.ACTION_DOWN:
                    vx = fw.getX(); vy = fw.getY();
                    dx = event.getRawX(); dy = event.getRawY();
                    return true;
                case event.ACTION_MOVE:
                    fw.setPosition(Math.round(vx + (event.getRawX() - dx)),
                                   Math.round(vy + (event.getRawY() - dy)));
                    return true;
            }
            return false;
        };
        var ids = ["froot", "fbox", "ftitle", "fk", "fs", "fp", "fh"];
        var boundIds = {};
        var tryBind = function () {
            for (var di = 0; di < ids.length; di++) {
                if (boundIds[ids[di]]) continue;
                var v = null;
                try { v = fw[ids[di]]; } catch (e) {}
                if (!v) { try { v = fw.findView(ids[di]); } catch (e) {} }
                if (v) {
                    try { v.setOnTouchListener(drag); boundIds[ids[di]] = true; } catch (e) {}
                }
            }
        };
        // 多次重试：1.2s / 2s / 3s / 4.5s
        var delays = [1200, 800, 1000, 1500];
        var acc = 0;
        for (var d = 0; d < delays.length; d++) {
            acc += delays[d];
            setTimeout(tryBind, acc);
        }
    } catch (e) {
        fw = null;
        toast("悬浮窗需要「显示在其他应用上层」权限");
    }
}
function hideFloaty() {
    if (fw) { try { fw.close(); } catch (e) {} fw = null; }
}
function fSet(id, s) {
    if (!fw) return;
    try {
        var v = fw[id];
        if (!v) { try { v = fw.findView(id); } catch (e2) {} }
        if (v) v.setText(s);
    } catch (e) {}
}

// ---------------- 归一化（与 build_bank.py 一致）----------------
function norm(s) {
    if (!s) return "";
    s = s.replace(/^\s*\d+\s*[、.．]\s*/, "");
    s = s.replace(/&nbsp;/g, "");
    s = s.replace(/[\s\u00a0\u3000\[\]【】（）()：:·,，。.、?？!！"“”'‘’\-—_\/\\|]/g, "");
    return s;
}

// ---------------- 读屏幕 ----------------
function isNoise(t, cls) {
    if (cls && /Image/i.test(cls)) return true;
    if (t.length >= 28 && /^[A-Za-z0-9+/=]+$/.test(t)) return true;
    return false;
}
function visible(b) {
    if (!b) return false;
    var w = b.right - b.left, h = b.bottom - b.top;
    return w > 0 && h > 0 && b.left >= -8 && b.left < SW && b.right > 8 && b.bottom > 0 && b.top < SH;
}

function collect() {
    var arr = [], seen = {};
    function walk(node, depth) {
        if (!node || depth > 90) return;
        var cnt = 0;
        try { cnt = node.childCount(); } catch (e) { return; }
        var t = "", cls = "";
        try { t = node.text() || ""; } catch (e) {}
        try { cls = node.className() || ""; } catch (e) {}
        if (t && t.trim() && !isNoise(t.trim(), cls)) {
            var b = null;
            try { b = node.bounds(); } catch (e) {}
            if (visible(b)) {
                var key = t.trim() + "@" + b.left + "," + b.top + "," + b.right + "," + b.bottom;
                if (!seen[key]) { seen[key] = 1; arr.push({ t: t.trim(), b: b, cls: cls }); }
            }
        }
        for (var i = 0; i < cnt; i++) {
            try { walk(node.child(i), depth + 1); } catch (e) {}
        }
    }
    // auto.root 有时取不到（或取到我们自己的悬浮窗）→ 再用 auto.windows 兜底
    try { var r0 = auto.root; if (r0) walk(r0, 0); } catch (e) {}
    try {
        var ws = auto.windows;
        if (ws && ws.length) {
            for (var w = 0; w < ws.length; w++) {
                try {
                    var wpk = "";
                    try { wpk = ws[w].getPackageName() || ""; } catch (e) {}
                    if (wpk && wpk.indexOf("com.examhelper") >= 0) continue; // 跳过自己的悬浮窗
                    var wr = null;
                    try { wr = ws[w].getRoot ? ws[w].getRoot() : null; } catch (e) {}
                    if (wr) walk(wr, 0);
                } catch (e) {}
            }
        }
    } catch (e) {}
    return arr;
}

// ---------------- 解析页面 ----------------
var TYPE_WORDS = /^(单选题|多选题|判断题|单项选择题|多项选择题|不定项选择题)$/;
var SKIP_WORDS = /^(反馈|重做|确定|确认|提交|下一题|上一题|答案|解析|【答案】|【解析】)$/;

function parsePage(arr) {
    var q = { type: "", stem: "", opts: [], page: "", pageNo: 0, pageTotal: 0, stemB: null };
    arr.sort(function (a, b) { return (a.b.top - b.b.top) || (a.b.left - b.b.left); });

    var BOTTOM_Y = SH * 0.90;
    for (var j = 0; j < arr.length; j++) {
        if (arr[j].b.top < BOTTOM_Y) continue;
        var m = arr[j].t.match(/^(\d+)\s*\/\s*(\d+)$/);
        if (m) { q.pageNo = +m[1]; q.pageTotal = +m[2]; q.page = arr[j].t; break; }
    }
    if (!q.pageNo) {
        for (var k = 0; k < arr.length; k++) {
            if (arr[k].b.top < BOTTOM_Y) continue;
            var m2 = arr[k].t.match(/^(\d+)\s*\/$/);
            if (!m2) continue;
            q.pageNo = +m2[1];
            var b0 = arr[k].b, bestIdx = -1, bestD = 1e9;
            for (var n = 0; n < arr.length; n++) {
                if (n === k || !/^\d+$/.test(arr[n].t)) continue;
                var nb = arr[n].b;
                if (Math.abs(nb.top - b0.top) > 50) continue;
                var d = Math.abs(nb.left - b0.right);
                if (d < bestD) { bestD = d; bestIdx = n; }
            }
            if (bestIdx >= 0) q.pageTotal = +arr[bestIdx].t;
            q.page = q.pageNo + "/" + q.pageTotal;
            break;
        }
    }

    // ---- 题目块切分 ----
    // 企微 WebView 会把"下一题"和"上一题的答案反馈"一起暴露进无障碍树
    // （日志实测：一页里同时出现两个题型标签、两组 A-D），不切开会把两题混在一起。
    // 规则：按题型标签切块，取块中心最靠近屏幕中线的块（当前题）+ 底部条。
    // 注意：题干节点排在题型标签前一位（top 378 < 385），块起点要往前让一位。
    var labelIdx = [];
    for (var lx = 0; lx < arr.length; lx++) {
        if (TYPE_WORDS.test(arr[lx].t)) labelIdx.push(lx);
    }
    if (labelIdx.length >= 2) {
        var bstart = [];
        for (var bx = 0; bx < labelIdx.length; bx++) bstart.push(Math.max(0, labelIdx[bx] - 1));
        bstart.push(arr.length);
        var bs = 0, be = arr.length, bestDD = 1e9;
        for (var bi = 0; bi < labelIdx.length; bi++) {
            var bS = bstart[bi], bE = bstart[bi + 1];
            var cy = (arr[bS].b.top + arr[bE - 1].b.top) / 2;
            var dd = Math.abs(cy - SH * 0.45);
            if (dd < bestDD) { bestDD = dd; bs = bS; be = bE; }
        }
        var keep = [];
        for (var ki = 0; ki < arr.length; ki++) {
            if ((ki >= bs && ki < be) || arr[ki].b.top >= BOTTOM_Y) keep.push(arr[ki]);
        }
        arr = keep;
    }

    var labelB = null;
    for (var i = 0; i < arr.length; i++) {
        if (TYPE_WORDS.test(arr[i].t)) { q.type = arr[i].t; labelB = arr[i].b; break; }
    }

    var letters = [];
    for (var p = 0; p < arr.length; p++) {
        if (/^[A-H]$/.test(arr[p].t)) letters.push(p);
    }
    for (var x = 0; x < letters.length; x++) {
        var li = letters[x], item = arr[li];
        var content = "", cb = null, bestTD = 1e9;
        // 选项文本全表双向找：长选项换行时，文本节点的 top 可能比字母 A 的 top 还小
        // （日志实测：A@196,658，文本@297,626 —— 只在"后面 3 条"里找会取空）
        for (var y2 = 0; y2 < arr.length; y2++) {
            if (y2 === li) continue;
            var nx = arr[y2];
            if (!nx.b || nx.b.left <= item.b.left) continue;
            if (/^[A-H]$/.test(nx.t)) continue;      // 别的选项字母不算内容
            var td = Math.abs(nx.b.top - item.b.top);
            if (td > 60) continue;
            if (td < bestTD) { bestTD = td; content = nx.t; cb = nx.b; }
        }
        q.opts.push({ letter: item.t, text: content, lb: item.b, cb: cb });
    }

    var best = null;
    for (var z = 0; z < arr.length; z++) {
        var tt = arr[z].t;
        if (tt.length < 6) continue;
        if (/^[A-H]$/.test(tt)) continue;
        if (TYPE_WORDS.test(tt) || SKIP_WORDS.test(tt)) continue;
        if (/^\d+\s*\/\s*\d+$/.test(tt) || /^\d+$/.test(tt)) continue;
        if (/^正确答案为/.test(tt)) continue;
        // 题干必须和「单选/多选题/判断题」标签同列：否则会选中上一题残留在树里的题干
        // （日志实测：上一题题干 @left=0，当前题干与标签 @left=143）
        if (labelB && Math.abs(arr[z].b.left - labelB.left) > 90) continue;
        var isOpt = false;
        for (var o = 0; o < q.opts.length; o++) { if (q.opts[o].text === tt) { isOpt = true; break; } }
        if (isOpt) continue;
        if (!best || tt.length > best.t.length) best = { t: tt, b: arr[z].b };
    }
    if (best) { q.stem = best.t; q.stemB = best.b; }
    return q;
}

function geomOk(q) {
    if (!q.stemB || !q.opts.length) return true;
    for (var i = 0; i < q.opts.length; i++) {
        var b = q.opts[i].lb;
        if (!b) continue;
        if (Math.abs(b.left - q.stemB.left) > 140) return false;
    }
    return true;
}

// 题干是本 App 自己的界面文字吗（防止把使用说明当成题目）
var SELF_MARKS = ["开始答题", "使用步骤", "题库：", "无障碍：", "状态：", "进度：", "停止方式", "等待识别题目", "点答 "];
function isSelfStem(s) {
    if (!s) return false;
    for (var i = 0; i < SELF_MARKS.length; i++) {
        if (s.indexOf(SELF_MARKS[i]) >= 0) return true;
    }
    return false;
}

function readPageNo() {
    try { return parsePage(collect()).pageNo; } catch (e) { return 0; }
}

// 页面是否真的是"可作答的题目页"：
// 必须有题干 + 至少 2 个选项 —— 桌面/其他页面的长文本不能算题
// （不加这条会在桌面把图标名当题干，然后 swipe/tap 乱动作）
function readyQ(q) {
    if (!q) return false;
    if (!q.stem || q.stem.length < 5) return false;
    if (!q.opts || q.opts.length < 2) return false;
    for (var i = 0; i < q.opts.length; i++) {
        if (!q.opts[i].text || q.opts[i].text.length < 1) return false;
    }
    if (!geomOk(q)) return false;
    return true;
}

// ---------------- 题库 ----------------
var BANK = null, BANK_KEYS = null;
function loadBank() {
    try {
        if (typeof BANK_INLINE !== "undefined" && BANK_INLINE) {
            BANK = BANK_INLINE;
        } else {
            BANK = JSON.parse(files.read("/sdcard/bank.json"));
        }
        BANK_KEYS = Object.keys(BANK);
        setText("tBank", "题库：" + BANK_KEYS.length + " 题（内置）");
        return true;
    } catch (e) {
        setText("tBank", "题库加载失败：" + e);
        return false;
    }
}
function findRec(stem) {
    var k = norm(stem);
    if (!k || !BANK) return null;
    if (BANK[k]) return BANK[k];
    if (k.length >= 10) {
        for (var i = 0; i < BANK_KEYS.length; i++) {
            var kk = BANK_KEYS[i];
            if (kk.length >= 10 && (kk.indexOf(k) === 0 || k.indexOf(kk) === 0)) return BANK[kk];
        }
    }
    return null;
}

// ---------------- 匹配 + 操作 ----------------
function matchOptions(opts, ansTexts) {
    var hits = [];
    if (!ansTexts) return hits;
    for (var i = 0; i < opts.length; i++) {
        var ot = norm(opts[i].text);
        if (!ot) continue;
        for (var j = 0; j < ansTexts.length; j++) {
            var at = norm(String(ansTexts[j] == null ? "" : ansTexts[j]));
            if (!at) continue;
            if (ot === at || ot.indexOf(at) >= 0 || at.indexOf(ot) >= 0) { hits.push(opts[i]); break; }
        }
    }
    return hits;
}
// 题库未命中时的盲选策略（比留空好：单选 25%、判断 50%）
function pickBlind(q) {
    if (!q.opts || !q.opts.length) return null;
    // 判断题优先"正确"
    if (q.type && q.type.indexOf("判断") >= 0) {
        for (var i = 0; i < q.opts.length; i++) {
            var t = q.opts[i].text || "";
            if (t.indexOf("正确") >= 0 || t === "对" || t === "是") return q.opts[i];
        }
    }
    // 优先"都是/以上都对"类选项
    for (var j = 0; j < q.opts.length; j++) {
        var tx = q.opts[j].text || "";
        if (tx.indexOf("都是") >= 0 || tx.indexOf("以上都对") >= 0 || tx.indexOf("都正确") >= 0) return q.opts[j];
    }
    // 兜底：随机
    return q.opts[Math.floor(Math.random() * q.opts.length)];
}

function tapOpt(o) {
    var b = o.cb || o.lb;
    if (!b) return false;
    var cx = Math.round((b.left + b.right) / 2);
    var cy = Math.round((b.top + b.bottom) / 2);
    try { return click(cx, cy); } catch (e) { return false; }
}

// 点「确认答案」类按钮（多选题/判断题提交后才生效）
function tapConfirmBtn() {
    var names = ["确认答案", "确定答案", "提交答案", "确认", "确定", "提交", "下一题"];
    for (var i = 0; i < names.length; i++) {
        var ns = null;
        try { ns = text(names[i]).find(); } catch (e) { ns = []; }
        for (var j = 0; j < ns.length; j++) {
            try {
                var b = ns[j].bounds();
                if (!b) continue;
                var w = b.right - b.left, h = b.bottom - b.top;
                if (w <= 0 || h <= 0 || b.left < 0) continue;     // 过滤 [0,0][0,0] 的不可见节点
                var cx = Math.round((b.left + b.right) / 2);
                var cy = Math.round((b.top + b.bottom) / 2);
                log("    → 点「" + names[i] + "」(" + cx + "," + cy + ")");
                click(cx, cy);
                return true;
            } catch (e) {}
        }
    }
    return false;
}

// 等无障碍服务就绪
function waitA11y(maxMs) {
    var t0 = Date.now();
    while (Date.now() - t0 < maxMs) {
        var ok = false;
        try { ok = !!auto.service; } catch (e) {}
        if (ok) return true;
        sleep(600);
    }
    return false;
}
function swipeNext() {
    var y = Math.round(SH * 0.64);
    var x1 = Math.round(SW * 0.92), x2 = Math.round(SW * 0.05);
    try { return swipe(x1, y, x2, y, 240); } catch (e) { return false; }
}
function waitStable(maxMs) {
    var t0 = Date.now(), last = -1, same = 0;
    while (Date.now() - t0 < maxMs) {
        sleep(280);
        var p = readPageNo();
        if (p > 0 && p === last) { same++; if (same >= 2) return p; } else { same = 0; }
        last = p;
    }
    return last;
}
function gotoNext(curNo) {
    for (var attempt = 0; attempt < 3; attempt++) {
        if (!running) return 0;
        swipeNext();
        var p = waitStable(3500);
        if (p > 0 && p !== curNo) return p;
    }
    return 0;
}

// ---------------- 工作循环 ----------------
var stat = { total: 0, hit: 0, miss: 0, noOpt: 0, bad: 0 };

function workLoop() {
    stat = { total: 0, hit: 0, miss: 0, noOpt: 0, bad: 0 };
    log("==== 开始 ====");

    if (!loadBank()) { setText("tStat", "状态：题库不可用"); return; }

    if (!waitA11y(12000)) {
        log("!! 无障碍服务未就绪");
        setText("tStat", "状态：无障碍未就绪，请去设置里开启");
        fSet("fs", "无障碍未就绪");
        return;
    }
    log("无障碍就绪");
    setText("tStat", "状态：无障碍就绪，等待题目");

    var lastPage = -1, stuck = 0;

    while (running) {
        if (MAX_Q > 0 && stat.total >= MAX_Q) { log("达到上限"); break; }

        // 注意：不能用 text("开始答题").exists() —— 它会搜到后台的本 App 窗口，导致永远误判
        // 改为解析出题干后判断题干是否属于本 App 的界面文字
        var q = parsePage(collect());
        if (!readyQ(q)) {
            waitStable(2500);
            q = parsePage(collect());
        }
        if (!readyQ(q)) {
            stat.bad++;
            setText("tStat", "状态：等待题目页面…（" + stat.bad + "）");
            fSet("fs", "等待题目页…");
            // 注意：这里不能 break —— break 会走到 finally 里的 hideFloaty()，
            // 悬浮窗就会自己消失（用户反馈"不动它一会就没了"就是这条）
            if (stat.bad <= 3 || stat.bad % 20 === 0) {
                var dbgArr = collect();
                var svcOk = false;
                try { svcOk = !!auto.service; } catch (e) {}
                var rootOk = false;
                try { rootOk = !!auto.root; } catch (e) {}
                log("[等待#" + stat.bad + "] 节点=" + dbgArr.length + " svc=" + svcOk + " root=" + rootOk
                    + " stemLen=" + (q.stem ? q.stem.length : 0) + " opts=" + q.opts.length);
                if (dbgArr.length) {
                    var nm = [];
                    for (var di = 0; di < dbgArr.length && di < 30; di++) {
                        nm.push(dbgArr[di].t + "@" + dbgArr[di].b.left + "," + dbgArr[di].b.top);
                    }
                    log("   T: " + nm.join(" | "));
                }
                var os = [];
                for (var oi = 0; oi < q.opts.length; oi++) os.push(q.opts[oi].letter + ":" + q.opts[oi].text);
                log("   opts=[" + os.join(", ") + "] geom=" + geomOk(q));
                saveLog();
            }
            sleep(1200);
            continue;
        }
        stat.bad = 0;
        setText("tStat", "状态：已识别题目");

        // 用题干判断是不是同一题（页码读不到时 pageNo 恒为 0，用 pageNo 会误判成"停滞"）
        var pageKey = q.stem + "|" + q.pageNo;
        if (pageKey === lastPage) {
            stuck++;
            if (stuck > 5) {
                log("停滞过久，尝试翻页");
                gotoNext(q.pageNo);
                stuck = 0;
            }
            sleep(500); continue;
        }
        lastPage = pageKey; stuck = 0; stat.total++;

        setText("tPage", "进度：第 " + (q.page || "?") + " 题　已答 " + stat.hit);
        fSet("fk", q.page || "?");
        fSet("fp", (q.stem || "").substring(0, 18) + (q.stem.length > 18 ? "…" : ""));
        log("");
        log("── #" + stat.total + "  " + q.page + "  " + q.type);
        log("   题干: " + q.stem);

        var rec = findRec(q.stem);
        if (!rec) {
            stat.miss++;
            log("   ✗ 题库未命中，改为盲选");
            var pick = pickBlind(q);
            if (pick) {
                log("   盲选 → " + pick.letter + " " + pick.text);
                tapOpt(pick);
                sleep(400);
                tapConfirmBtn();
                sleep(400);
            }
            stat.hit++;
            fSet("fs", "未命中→盲选" + (pick ? pick.letter : "?"));
            fSet("fh", "点答 " + stat.hit + " · 未命中 " + stat.miss);
            sleep(WAIT_AFTER_TAP);
            var pn0 = readPageNo();
            if (q.pageNo > 0 && pn0 === q.pageNo) gotoNext(q.pageNo);
            else waitStable(2500);
            continue;
        }

        var targets = matchOptions(q.opts, rec.at);
        if (!targets.length) {
            for (var i2 = 0; i2 < q.opts.length; i2++) {
                if (q.opts[i2].letter === String(rec.a)) targets.push(q.opts[i2]);
            }
        }
        if (!targets.length) {
            stat.noOpt++;
            log("   ✗ 选项对不上");
            fSet("fs", "选项对不上，跳过");
            gotoNext(q.pageNo);
            continue;
        }

        var picked = [];
        for (var t = 0; t < targets.length; t++) {
            log("   → " + targets[t].letter + " " + targets[t].text);
            picked.push(targets[t].letter);
            tapOpt(targets[t]);
            sleep(420);
        }

        // 多选题/需要提交的题型：选完必须点「确认答案」才生效
        sleep(300);
        tapConfirmBtn();
        sleep(400);

        stat.hit++;
        fSet("fs", "✓ 已选 " + picked.join(""));
        fSet("fh", "点答 " + stat.hit + " · 未命中 " + stat.miss);
        if (stat.total % 2 === 0) saveLog();
        sleep(WAIT_AFTER_TAP);

        var p1 = readPageNo();
        if (q.pageNo > 0 && p1 === q.pageNo) {
            var p2 = gotoNext(q.pageNo);
            if (!p2) { log("   翻页失败，继续等待"); sleep(1200); }
        } else {
            waitStable(2500);
        }

        if (q.pageTotal && q.pageNo >= q.pageTotal) {
            log("已到最后一题，结束");
            setText("tStat", "状态：已答完最后一题");
            break;
        }
    }

    log("");
    log("==== 统计 ====");
    log("处理 " + stat.total + " 题 | 点答 " + stat.hit + " | 未命中 " + stat.miss + " | 选项对不上 " + stat.noOpt);
    saveLog();
    setText("tStat", "状态：已停止（点答 " + stat.hit + " 题）");
}

// ---------------- 事件 ----------------
ui.btnStart.on("click", function () {
    if (running) return;
    // 注意：不再自动跳转无障碍设置页（vivo 上会跳到手机管家，干扰用户）
    running = true;
    ui.btnStart.setEnabled(false);
    ui.btnStart.setText("运行中…");
    ui.btnStop.setEnabled(true);
    setText("tStat", "状态：启动中…");
    showFloaty();

    threads.start(function () {
        try {
            workLoop();
        } catch (e) {
            log("!! 异常: " + e);
            setText("tStat", "状态：出错 " + e);
        } finally {
            running = false;
            saveLog();
            ui.run(function () {
                ui.btnStart.setEnabled(true);
                ui.btnStart.setText("开始答题");
                ui.btnStop.setEnabled(false);
            });
            fSet("fs", "已停止");
            hideFloaty();
        }
    });
});

ui.btnStop.on("click", function () {
    running = false;
    setText("tStat", "状态：正在停止…");
    fSet("fs", "正在停止…");
});

// ---------------- 启动检查 ----------------
setText("tBank", "题库：加载中…");
try {
    device.keepScreenOn();
} catch (e) {}

var a11yClickBound = false;
function refreshA11y() {
    var ok = false;
    try { ok = !!auto.service; } catch (e) {}
    setText("tA11y", ok ? "无障碍：已开启 ✓" : "无障碍：未开启 ✗");
    try {
        ui.run(function () {
            ui.btnA11y.setVisibility(ok ? 8 : 0);   // 8=gone, 0=visible
        });
    } catch (e) {}
    if (!ok && !a11yClickBound) {
        a11yClickBound = true;
        try {
            ui.btnA11y.on("click", function () {
                toast("请到：设置 → 无障碍 → 已下载的服务 → 企业微信体育考试帮手");
                try {
                    app.startActivity({ action: "android.settings.ACCESSIBILITY_SETTINGS" });
                } catch (e) {}
            });
        } catch (e) {}
    }
}
refreshA11y();
setInterval(refreshA11y, 3000);

threads.start(function () { loadBank(); });
