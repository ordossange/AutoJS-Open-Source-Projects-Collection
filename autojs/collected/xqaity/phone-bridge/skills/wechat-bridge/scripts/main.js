/**
 * 微信受控操作 · AutoJs6 主脚本
 * ============================================================
 * 以文件协议接收指令，通过 Android 无障碍服务执行，回写执行结果。
 * 设计文档见 ../../docs/02-file-bridge-protocol.md
 * 真机验证范围见 SKILL.md 的"能力与验证状态"一节。
 *
 * 运行环境：AutoJs6 6.x，Android 11+，已授予无障碍与所有文件访问权限。
 * 打包目标：入口 main.js，勾选 无障碍 / 悬浮窗 / 所有文件访问 / 前台服务。
 * ============================================================
 */

var CFG = {
    root: "/sdcard/PhoneBridge/",
    cmd: "/sdcard/PhoneBridge/cmd.txt",
    result: "/sdcard/PhoneBridge/result.txt",
    logDir: "/sdcard/PhoneBridge/log/",
    imgDir: "/sdcard/PhoneBridge/images/",
    tmpPrefix: "_stage_",
    pollMs: 1500,
    pkg: "com.tencent.mm",
    maxImages: 3
};

// ════════════════════════════════════════════════════════════
//  日志
// ════════════════════════════════════════════════════════════
var LOG_FILE = CFG.logDir + "pb-" + dateStr() + ".txt";

function p2(n) { return n < 10 ? "0" + n : "" + n; }
function dateStr() { var d = new Date(); return d.getFullYear() + "-" + p2(d.getMonth() + 1) + "-" + p2(d.getDate()); }
function clockStr() { var d = new Date(); return p2(d.getHours()) + ":" + p2(d.getMinutes()) + ":" + p2(d.getSeconds()); }

function log(tag, msg) {
    var line = "[" + clockStr() + "][" + tag + "] " + msg;
    console.log(line);
    try {
        files.ensureDir(CFG.logDir);
        files.append(LOG_FILE, line + "\n");       // 逐行落盘，避免异常退出丢上下文
    } catch (e) { }
}

/** 执行失败时记录当前界面，供离线分析 */
function dumpScene(reason) {
    log("scene", "-- " + reason + " --");
    try {
        var nodes = classNameMatches(/.*/).find();
        var n = 0;
        for (var i = 0; i < nodes.length && n < 120; i++) {
            var t = "", d = "";
            try { t = nodes[i].text() || ""; } catch (e1) { }
            try { d = nodes[i].desc() || ""; } catch (e2) { }
            if (!t && !d) continue;
            var b = "";
            try { b = nodes[i].bounds().toShortString(); } catch (e3) { }
            log("scene", nodes[i].className() + " | t=" + t + " | d=" + d + " | " + b);
            n++;
        }
    } catch (e4) {
        log("scene", "dump failed: " + e4);
    }
}

// ════════════════════════════════════════════════════════════
//  通用操作原语
// ════════════════════════════════════════════════════════════
function sleepMs(ms) { sleep(ms); }

/** 点击节点：不可点击时上溯至可点击祖先，仍失败则按边界中心注入触摸 */
function clickNode(node) {
    var cur = node;
    for (var i = 0; i < 3 && cur; i++) {
        try { if (cur.clickable() && cur.click()) return true; } catch (e) { }
        try {
            var b = cur.bounds();
            if (b && b.width() > 0) { click(b.centerX(), b.centerY()); return true; }
        } catch (e2) { }
        try { cur = cur.parent(); } catch (e3) { cur = null; }
    }
    return false;
}

function waitFor(fn, ms) {
    var deadline = Date.now() + ms;
    while (Date.now() < deadline) {
        if (fn()) return true;
        sleepMs(200);
    }
    return fn();
}

function ensureWeChat() {
    var pkg = "";
    try { pkg = "" + currentPackage(); } catch (e) { }
    if (pkg === CFG.pkg) return true;
    log("scene", "前台为 " + (pkg || "unknown") + "，尝试恢复微信");
    try { device.wakeUp(); } catch (e1) { }
    try { app.launchPackage(CFG.pkg); } catch (e2) { }
    return waitFor(function () {
        var p = "";
        try { p = "" + currentPackage(); } catch (e3) { }
        return p === CFG.pkg;
    }, 6000);
}

function inChatPage() {
    try { return !!classNameMatches(/.*EditText/).findOne(400); } catch (e) { return false; }
}

function inPicker() {
    try { return !!textMatches(/^(原图|预览)(\(\d+\))?$/).findOne(300); } catch (e) { return false; }
}

/**
 * 判定当前会话是否为目标对象。
 * 依据：微信聊天页标题为自绘控件，不暴露为文本节点；每条消息的头像
 * 以"<昵称>头像"形式出现在 content-desc 中（docs/01 第 5 节）。
 * 左侧（屏宽 30% 以内）出现两个以上不同昵称时判定为群聊，拒绝执行。
 */
function verifyConversation(chat) {
    if (!chat) return { ok: true, reason: "" };
    var left = {}, seen = {};
    try {
        var nodes = descMatches(/^.+头像$/).find();
        for (var i = 0; nodes && i < nodes.length; i++) {
            var d = "";
            try { d = "" + nodes[i].desc(); } catch (e) { }
            if (!d) continue;
            seen[d] = 1;
            var b = null;
            try { b = nodes[i].bounds(); } catch (e2) { }
            if (b && b.centerX() < device.width * 0.3) left[d] = 1;
        }
    } catch (e3) { }
    if (!seen[chat + "头像"]) {
        return { ok: false, reason: "当前会话未出现「" + chat + "」的消息" };
    }
    var count = 0;
    for (var k in left) if (left.hasOwnProperty(k)) count++;
    if (count > 1) {
        return { ok: false, reason: "左侧存在 " + count + " 个不同昵称，判定为群聊，拒绝执行" };
    }
    return { ok: true, reason: "" };
}

// ════════════════════════════════════════════════════════════
//  文本消息（未在真机验证，流程来自既有文档）
// ════════════════════════════════════════════════════════════
function backToChatList() {
    for (var i = 0; i < 4; i++) {
        if (inChatPage()) { back(); sleepMs(600); }
        else break;
    }
}

function openConversation(chat) {
    if (!chat) return inChatPage();
    if (verifyConversation(chat).ok) return true;

    backToChatList();
    var search = null;
    try { search = descMatches(/.*搜索.*/).findOne(1200); } catch (e) { }
    if (!search) return false;
    clickNode(search);
    sleepMs(900);

    var box = null;
    try { box = classNameMatches(/.*EditText/).findOne(1200); } catch (e2) { }
    if (!box) return false;
    try {
        var args = new android.os.Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", chat);
        box.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_SET_TEXT, args);
    } catch (e3) {
        try { box.setText(chat); } catch (e4) { return false; }
    }
    sleepMs(1500);

    var hit = null;
    try { hit = text(chat).findOne(1500); } catch (e5) { }
    if (!hit) return false;
    clickNode(hit);
    sleepMs(1200);
    return inChatPage();
}

function actionSendText(text, chat) {
    if (!ensureWeChat()) return { ok: false, msg: "微信不在前台且无法恢复" };
    if (!openConversation(chat)) return { ok: false, msg: "未能进入目标会话" };
    var v = verifyConversation(chat);
    if (!v.ok) return { ok: false, msg: v.reason };

    var box = null;
    try { box = classNameMatches(/.*EditText/).findOne(600); } catch (e) { }
    if (!box) return { ok: false, msg: "未定位到输入框" };
    clickNode(box);
    sleepMs(400);
    try {
        var args = new android.os.Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
        box.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_SET_TEXT, args);
    } catch (e2) {
        try { box.setText(text); } catch (e3) { return { ok: false, msg: "输入失败" }; }
    }
    sleepMs(700);

    var send = null;
    try { send = textMatches(/^发送$/).findOne(1200); } catch (e4) { }
    if (!send) {
        dumpScene("未找到发送按钮");
        return { ok: false, msg: "未找到发送按钮" };
    }
    clickNode(send);
    sleepMs(900);

    // 发送成功后按钮消失；据此判定是否成功
    var gone = waitFor(function () {
        var still = null;
        try { still = textMatches(/^发送$/).findOne(200); } catch (e5) { }
        return !still;
    }, 3000);
    if (!gone) {
        dumpScene("点击发送后按钮未消失");
        return { ok: false, msg: "点击发送后未见状态变化" };
    }
    return { ok: true, msg: "已发送" };
}

// ════════════════════════════════════════════════════════════
//  图片消息（真机验证：单张与多张均已通过）
// ════════════════════════════════════════════════════════════
function stageImages(names) {
    var i;
    for (i = 0; i < names.length; i++) {
        if (!files.exists(CFG.imgDir + names[i])) {
            log("image", "missing: " + names[i]);
            return null;
        }
    }
    try {
        var olds = files.listDir(CFG.imgDir, function (n) { return n.indexOf(CFG.tmpPrefix) === 0; });
        for (i = 0; i < olds.length; i++) { try { files.remove(CFG.imgDir + olds[i]); } catch (e0) { } }
    } catch (e1) { }

    var staged = [];
    for (i = 0; i < names.length; i++) {
        var ext = (names[i].match(/(\.[A-Za-z0-9]+)$/) || [null, ".jpg"])[1].toLowerCase();
        var dst = CFG.imgDir + CFG.tmpPrefix + (Date.now() + i) + ext;
        if (!files.copy(CFG.imgDir + names[i], dst)) return null;
        try { media.scanFile(dst); } catch (e2) { log("image", "scanFile failed: " + e2); }
        staged.push(dst);
    }
    return staged;
}

function openAlbumPicker() {
    var panelOpen = false;
    try { panelOpen = !!text("相册").findOne(400) && !!text("拍摄").findOne(300); } catch (e) { }

    if (!panelOpen) {
        var plus = null;
        try { plus = descMatches(/.*更多功能.*/).findOne(700); } catch (e1) { }
        if (plus) {
            clickNode(plus);
            log("image", "tap +");
        } else {
            var input = null;
            try { input = classNameMatches(/.*EditText/).findOne(600); } catch (e2) { }
            if (!input) return false;
            click(Math.round(device.width * 0.933), input.bounds().centerY());
            log("image", "tap + by coordinate");
        }
        sleepMs(1300);
    }

    var album = null;
    try { album = text("相册").findOne(1200); } catch (e3) { }
    if (album) {
        clickNode(album);
        log("image", "tap 相册 (node)");
    } else {
        click(Math.round(device.width * 0.155), Math.round(device.height * 0.706));
        log("image", "tap 相册 (coordinate fallback)");
    }
    return true;
}

/** 相册网格第 n 张图片；编号取自 content-desc（视频以"视频N"编号，自动跳过） */
function nthImageCell(n) {
    var cells = [];
    try {
        var nodes = descMatches(/^图片\d+,.*/).find();
        for (var i = 0; nodes && i < nodes.length; i++) {
            var d = "";
            try { d = "" + nodes[i].desc(); } catch (e) { }
            var m = d.match(/^图片(\d+),/);
            if (m) cells.push({ n: parseInt(m[1], 10), node: nodes[i] });
        }
    } catch (e2) { }
    for (var j = 0; j < cells.length; j++) if (cells[j].n === n) return cells[j].node;
    return null;
}

function selectedCount() {
    var node = null;
    try { node = textMatches(/^发送\(\d+\)$/).findOne(600); } catch (e) { }
    if (!node) return 0;
    var m = ("" + node.text()).match(/\((\d+)\)/);
    return m ? parseInt(m[1], 10) : 0;
}

function actionSendImage(names, chat) {
    if (!ensureWeChat()) return { ok: false, msg: "微信不在前台且无法恢复" };
    var v = verifyConversation(chat);
    if (!v.ok) return { ok: false, msg: v.reason };
    if (!names || !names.length) return { ok: false, msg: "未指定图片" };
    if (names.length > CFG.maxImages) names = names.slice(0, CFG.maxImages);

    var staged = stageImages(names);
    if (!staged) return { ok: false, msg: "图片不存在：" + names.join("、") };
    log("image", "staged " + staged.length + ": " + staged.join(" | "));
    sleepMs(700);

    if (!openAlbumPicker()) return { ok: false, msg: "未能打开相册" };
    if (!waitFor(inPicker, 6000)) {
        dumpScene("相册未打开");
        return { ok: false, msg: "相册无响应" };
    }
    sleepMs(700);

    var want = names.length, got = 0;
    for (var c = 1; c <= want; c++) {
        var cell = nthImageCell(c);
        if (!cell) break;
        clickNode(cell);
        sleepMs(800);
        got = selectedCount();
        log("image", "select #" + c + " -> 发送(" + got + ")");
        if (got < c) break;
    }
    if (got < want) {
        dumpScene("selection incomplete");
        return { ok: false, msg: "仅选中 " + got + "/" + want + " 张" };
    }

    var btn = null;
    try { btn = textMatches(/^发送\(\d+\)$/).findOne(900); } catch (e4) { }
    if (!btn) { try { btn = textMatches(/^发送$/).findOne(600); } catch (e5) { } }
    if (!btn) {
        dumpScene("发送按钮缺失");
        return { ok: false, msg: "未找到发送按钮" };
    }
    var btnText = "";
    try { btnText = "" + btn.text(); } catch (e6) { }
    clickNode(btn);
    log("image", "tap " + btnText);

    var closed = waitFor(function () {
        var still = null;
        try { still = textMatches(/^发送$/).findOne(200); } catch (e7) { }
        return !still;
    }, 3000);
    if (!closed) {
        dumpScene("发送后未退出选择器");
        return { ok: false, msg: "发送后未见页面切换" };
    }

    try {
        threads.start(function () {
            sleepMs(5000);
            for (var k = 0; k < staged.length; k++) {
                try { files.remove(staged[k]); } catch (e8) { }
                try { media.scanFile(staged[k]); } catch (e9) { }
            }
            log("image", "staged files removed");
        });
    } catch (e10) { }

    return { ok: true, msg: "已发送" };
}

// ════════════════════════════════════════════════════════════
//  读屏 / 点击（供上层推理）
// ════════════════════════════════════════════════════════════
function actionReadScreen() {
    var out = [];
    try {
        var nodes = classNameMatches(/.*/).find();
        for (var i = 0; i < nodes.length && out.length < 80; i++) {
            var t = "", d = "";
            try { t = nodes[i].text() || ""; } catch (e1) { }
            try { d = nodes[i].desc() || ""; } catch (e2) { }
            if (!t && !d) continue;
            out.push(t ? ("t=" + t) : ("d=" + d));
        }
    } catch (e3) { }
    return { ok: true, msg: out.join(" / ") };
}

function actionTapText(text) {
    var node = null;
    try { node = text(text).findOne(1500); } catch (e) { }
    if (!node) { try { node = desc(text).findOne(800); } catch (e2) { } }
    if (!node) { try { node = textContains(text).findOne(800); } catch (e3) { } }
    if (!node) return { ok: false, msg: "未找到「" + text + "」" };
    clickNode(node);
    sleepMs(600);
    return { ok: true, msg: "已点击" };
}

// ════════════════════════════════════════════════════════════
//  协议循环
// ════════════════════════════════════════════════════════════
/**
 * 指令格式（一行）：
 *     <动作>:<参数1,参数2>|<目标>
 *     send_image:a.jpg,b.jpg|张三
 *     send_text:您好|张三
 *     read_screen
 *     tap_text:发送
 */
function parseCommand(raw) {
    var line = ("" + raw).replace(/[\r\n]/g, "").trim();
    if (!line) return null;
    var parts = line.split("|");
    var head = parts[0] || "";
    var target = (parts[1] || "").trim();
    var ci = head.indexOf(":");
    var action = (ci < 0 ? head : head.substring(0, ci)).trim();
    var args = (ci < 0 ? "" : head.substring(ci + 1)).trim();
    return { action: action, args: args, target: target };
}

function dispatch(cmd) {
    var list;
    switch (cmd.action) {
        case "send_image":
            list = cmd.args.split(",");
            var names = [];
            for (var i = 0; i < list.length; i++) {
                var n = ("" + list[i]).replace(/\s/g, "");
                if (n) names.push(n);
            }
            return actionSendImage(names, cmd.target);
        case "send_text":
            return actionSendText(cmd.args, cmd.target);
        case "read_screen":
            return actionReadScreen();
        case "tap_text":
            return actionTapText(cmd.args);
        default:
            return { ok: false, msg: "未知动作：" + cmd.action };
    }
}

function writeResult(cmd, r) {
    var line = (r.ok ? "OK " : "FAIL ") + (cmd.action + (cmd.args ? (":" + cmd.args) : "")) +
        (cmd.target ? ("|" + cmd.target) : "") + " | " + r.msg + " | " + clockStr();
    try {
        files.ensureDir(CFG.root);
        files.write(CFG.result, line + "\n");
    } catch (e) { }
    log("result", line);
}

function main() {
    files.ensureDir(CFG.root);
    files.ensureDir(CFG.imgDir);
    log("boot", "wechat-bridge started, screen " + device.width + "x" + device.height);

    while (true) {
        if (!files.exists(CFG.cmd)) { sleepMs(CFG.pollMs); continue; }

        var raw = "";
        try { raw = "" + files.read(CFG.cmd); } catch (e) { }
        try { files.remove(CFG.cmd); } catch (e2) { }     // 先删，避免失败后重复执行

        var cmd = parseCommand(raw);
        if (!cmd) { sleepMs(CFG.pollMs); continue; }

        log("cmd", "received: " + cmd.action + " args=" + cmd.args + " target=" + cmd.target);
        var r = null;
        try {
            r = dispatch(cmd);
        } catch (ex) {
            dumpScene("动作抛出异常");
            r = { ok: false, msg: "执行异常：" + ex };
        }
        writeResult(cmd, r);
        sleepMs(CFG.pollMs);
    }
}

threads.start(function () {
    try { main(); } catch (e) { log("fatal", "" + e); }
});
