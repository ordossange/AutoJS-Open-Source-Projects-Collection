/**
 * 微信 · 发图片（AutoJs6，无障碍）
 * ============================================================
 * 真机验过的实现：一次发 1~3 张，勾不满就不发。
 * 前提：微信停在这个人的**聊天页**（不是列表页），手机已开无障碍 + 所有文件访问。
 *
 * 用法（放到 AutoJs6 里跑）：
 *   把下面 CONFIG 改成你的图和聊天名，直接运行。
 *   或者 `require` 进来，调 sendImage(["a.jpg"], "张三")。
 *
 * 设计依据见 docs/01-android-ui-automation-pitfalls.md 的第 4/6/7/9 条。
 * ============================================================
 */

var CONFIG = {
    imgDir: "/sdcard/PhoneBridge/images/",   // 图放这里，文件名别带空格
    logDir: "/sdcard/PhoneBridge/log/",
    tmpPrefix: "_stage_",                    // 临时副本前缀（选图界面要过滤掉）
    maxCount: 3,
    // 演示用：要发的文件和聊天名
    demoImages: ["a.jpg"],
    demoChat: ""                              // 留空 = 不核对聊天对象
};

// ════════════════════════════════════════════════════════════
//  基础
// ════════════════════════════════════════════════════════════
function log(tag, msg) {
    var line = "[" + time() + "][" + tag + "] " + msg;
    console.log(line);
    try {
        files.ensureDir(CONFIG.logDir);
        files.append(CONFIG.logDir + "pb-" + dateStr() + ".txt", line + "\n");
    } catch (e) { }
}
function p2(n) { return n < 10 ? "0" + n : "" + n; }
function dateStr() { var d = new Date(); return d.getFullYear() + "-" + p2(d.getMonth() + 1) + "-" + p2(d.getDate()); }
function time() { var d = new Date(); return p2(d.getHours()) + ":" + p2(d.getMinutes()) + ":" + p2(d.getSeconds()); }

/** 点节点：自己不可点就往上找一层；都不行就按中心坐标点（pitfalls #4） */
function clickNode(node) {
    var t = node;
    for (var i = 0; i < 3 && t; i++) {
        try { if (t.clickable() && t.click()) return true; } catch (e) { }
        try {
            var b = t.bounds();
            if (b && b.width() > 0) { click(b.centerX(), b.centerY()); return true; }
        } catch (e2) { }
        try { t = t.parent(); } catch (e3) { t = null; }
    }
    return false;
}

function dump(why) {
    log("现场", "—— " + why + " ——");
    try {
        var all = classNameMatches(/.*/).find();
        for (var i = 0; i < all.length && i < 120; i++) {
            var t = "", d = "";
            try { t = all[i].text() || ""; } catch (e) { }
            try { d = all[i].desc() || ""; } catch (e2) { }
            if (!t && !d) continue;
            var b = "";
            try { b = all[i].bounds().toShortString(); } catch (e3) { }
            log("现场", all[i].className() + " | t=" + t + " | d=" + d + " | " + b);
        }
    } catch (e4) { log("现场", "dump 失败: " + e4); }
}

// ════════════════════════════════════════════════════════════
//  1. 备图：复制成"刚生成"的副本（pitfalls #8）
// ════════════════════════════════════════════════════════════
function stageImages(names) {
    var i;
    for (i = 0; i < names.length; i++) {
        if (!files.exists(CONFIG.imgDir + names[i])) {
            log("发图", "缺图：" + names[i]);
            return null;
        }
    }
    // 清上一轮
    try {
        var olds = files.listDir(CONFIG.imgDir, function (n) { return n.indexOf(CONFIG.tmpPrefix) === 0; });
        for (i = 0; i < olds.length; i++) { try { files.remove(CONFIG.imgDir + olds[i]); } catch (e0) { } }
    } catch (e1) { }

    var out = [];
    for (i = 0; i < names.length; i++) {
        var ext = (names[i].match(/(\.[A-Za-z0-9]+)$/) || [null, ".jpg"])[1].toLowerCase();
        var dst = CONFIG.imgDir + CONFIG.tmpPrefix + (Date.now() + i) + ext;
        if (!files.copy(CONFIG.imgDir + names[i], dst)) { log("发图", "复制失败：" + names[i]); return null; }
        try { media.scanFile(dst); } catch (e2) { log("发图", "scanFile 失败：" + e2); }
        out.push(dst);
    }
    return out;
}

// ════════════════════════════════════════════════════════════
//  2. 相册选择器
// ════════════════════════════════════════════════════════════
function inPicker() {
    try { return !!textMatches(/^(原图|预览)(\(\d+\))?$/).findOne(300); } catch (e) { return false; }
}

/** 相册里第 n 张**图片**（跳过视频）—— 靠 desc 的编号，不靠坐标（pitfalls #6） */
function nthImageCell(n) {
    var list = [];
    try {
        var all = descMatches(/^图片\d+,.*/).find();
        for (var i = 0; all && i < all.length; i++) {
            var d = "";
            try { d = "" + all[i].desc(); } catch (e) { }
            var m = d.match(/^图片(\d+),/);
            if (m) list.push({ n: parseInt(m[1], 10), node: all[i] });
        }
    } catch (e2) { }
    for (var j = 0; j < list.length; j++) if (list[j].n === n) return list[j].node;
    return null;
}

/** 底部按钮现在写着几张（「发送(2)」→ 2；没勾 = 0） */
function selectedCount() {
    var node = null;
    try { node = textMatches(/^发送\(\d+\)$/).findOne(600); } catch (e) { }
    if (!node) return 0;
    var m = ("" + node.text()).match(/\((\d+)\)/);
    return m ? parseInt(m[1], 10) : 0;
}

/** 打开「+ → 相册」 */
function openPicker() {
    var panelOpen = false;
    try { panelOpen = !!text("相册").findOne(400) && !!text("拍摄").findOne(300); } catch (eP) { }

    if (!panelOpen) {
        var plus = null;
        try { plus = descMatches(/.*更多功能.*/).findOne(700); } catch (e1) { }   // ⚠ 必须 .*，整串匹配
        if (plus) {
            clickNode(plus);
            log("发图", "点了「+」");
        } else {
            // 兜底：加号和输入框同一条水平线，在最右
            var input = null;
            try { input = classNameMatches(/.*EditText/).findOne(600); } catch (e2) { }
            if (!input) return false;
            click(Math.round(device.width * 0.933), input.bounds().centerY());
            log("发图", "「+」按坐标点");
        }
        sleep(1300);
    }

    var alb = null;
    try { alb = text("相册").findOne(1200); } catch (e3) { }
    if (alb) {
        clickNode(alb);
        log("发图", "点了「相册」（按节点）");
    } else {
        // 弹窗抓不到时的坐标兜底（1080×2400 实测，按屏比换算）
        click(Math.round(device.width * 0.155), Math.round(device.height * 0.706));
        log("发图", "点了「相册」（按坐标）");
    }
    return true;
}

// ════════════════════════════════════════════════════════════
//  3. 主体
// ════════════════════════════════════════════════════════════
function sendImage(names, chat) {
    // 0. 必须在微信
    var pkg = "";
    try { pkg = "" + currentPackage(); } catch (e0) { }
    if (pkg !== "com.tencent.mm") {
        return { ok: false, msg: "不在微信里（前台是 " + (pkg || "读不到") + "）" };
    }

    // 0.5 核对聊天对象：看消息头像的 desc，不看标题（pitfalls #5）
    if (chat) {
        var left = {}, all = {};
        try {
            var arr = descMatches(/^.+头像$/).find();
            for (var i = 0; arr && i < arr.length; i++) {
                var d = "";
                try { d = "" + arr[i].desc(); } catch (e) { }
                if (!d) continue;
                all[d] = 1;
                var b = null;
                try { b = arr[i].bounds(); } catch (e2) { }
                if (b && b.centerX() < device.width * 0.3) left[d] = 1;
            }
        } catch (e3) { }
        if (!all[chat + "头像"]) return { ok: false, msg: "这一段里没看到「" + chat + "」的消息" };
        var n = 0;
        for (var k in left) if (left.hasOwnProperty(k)) n++;
        if (n > 1) return { ok: false, msg: "像群聊（左边有 " + n + " 个人），不发" };
    }

    // 1. 备图
    var staged = stageImages(names);
    if (!staged) return { ok: false, msg: "缺图：" + names.join("、") };
    log("发图", "副本 " + staged.length + " 张：" + staged.join(" | "));
    sleep(700);

    // 2. 打开相册
    if (!openPicker()) return { ok: false, msg: "找不到「+」" };
    if (!waitUntil(inPicker, 6000)) {
        dump("相册没打开");
        return { ok: false, msg: "相册点了没反应" };
    }
    sleep(700);

    // 3. 逐张勾（pitfalls #7：节点点击 = 勾选；同格连点两下 = 取消）
    var want = names.length, got = 0;
    for (var c = 1; c <= want; c++) {
        var cell = nthImageCell(c);
        if (!cell) break;
        clickNode(cell);
        sleep(800);
        got = selectedCount();
        log("发图", "点了第 " + c + " 张 → 底部「发送(" + got + ")」");
        if (got < c) break;
    }
    if (got < want) {
        dump("没勾满");
        return { ok: false, msg: "只勾中 " + got + "/" + want + " 张，没敢发" };
    }

    // 4. 发送，并且盯住按钮消失（pitfalls #9）
    var btn = null;
    try { btn = textMatches(/^发送\(\d+\)$/).findOne(900); } catch (e4) { }
    if (!btn) { try { btn = textMatches(/^发送$/).findOne(600); } catch (e5) { } }   // 大图页
    if (!btn) { dump("没找到发送"); return { ok: false, msg: "没找到「发送」" }; }
    var btnTxt = "";
    try { btnTxt = "" + btn.text(); } catch (eB) { }
    clickNode(btn);
    log("发图", "点了「" + btnTxt + "」");

    var gone = false;
    for (var w = 0; w < 6; w++) {
        sleep(500);
        var still = null;
        try { still = textMatches(/^发送$/).findOne(200); } catch (e6) { }
        if (!still) { gone = true; break; }
    }
    if (!gone) { dump("点了发送没走"); return { ok: false, msg: "点了发送但没发出去" }; }

    // 5. 清临时图（等 5 秒，微信可能还在读）
    try {
        threads.start(function () {
            sleep(5000);
            for (var vi = 0; vi < staged.length; vi++) {
                try { files.remove(staged[vi]); } catch (e7) { }
                try { media.scanFile(staged[vi]); } catch (e8) { }
            }
            log("发图", "清掉临时图 " + staged.length + " 张");
        });
    } catch (e9) { }

    return { ok: true, msg: "已发送" };
}

function waitUntil(fn, ms) {
    var end = Date.now() + ms;
    while (Date.now() < end) {
        if (fn()) return true;
        sleep(200);
    }
    return fn();
}

// ════════════════════════════════════════════════════════════
//  入口
// ════════════════════════════════════════════════════════════
var r = sendImage(CONFIG.demoImages, CONFIG.demoChat);
log("发图", (r.ok ? "OK " : "FAIL ") + CONFIG.demoImages.join(",") + " | " + r.msg);
toast(r.ok ? "已发" : ("没发成：" + r.msg));
