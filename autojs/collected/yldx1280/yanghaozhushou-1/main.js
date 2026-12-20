"ui";

/**
 * 养号助手 · 功能复刻版（Auto.js Pro / Rhino 引擎）
 * ------------------------------------------------------------
 * 依据源码还原结果重写：
 *   - UI 控件 id 与文案沿用原版（autoService / khd / yhsc / xhgl / jg / jg1 / key / start）
 *   - 业务函数名沿用原版语义：_养号 / _视频检测 / _弹窗 / _判断是否登录 / UpdateSoft / saveconfig / readconfig
 *   - 行为链：无障碍 -> 启动抖音 -> 刷 feed -> 关键词过滤 -> 按概率点赞 -> 评论 -> 跳过广告/直播 -> 到点停止
 * 说明：原版主体是 Rhino 快照字节码，本文件按“UI 全文 + 字符串表 + 行为链”重写，非逐行还原。
 */

// ============================ 常量 ============================
var PKG_DOUYIN = "com.ss.android.ugc.aweme";          // 抖音
var PKG_LITE = "com.ss.android.ugc.aweme.lite";       // 抖音极速版
var APP_NAME = ["抖音", "抖音极速版"];
var CFG_TAG = "dsjl_cfg";

var DEFAULT_CFG = {
    khd: 0,          // 0=抖音 1=极速版
    totalMin: 30,    // 运行总时间（分钟）
    likeRate: 30,    // 喜欢概率（%）
    minSec: 10,      // 浏览作品时间 最小值（秒）
    maxSec: 25,      // 浏览作品时间 最大值（秒）
    keywords: ""     // 作品关键词，英文逗号分隔
};

var state = {
    running: false,
    startTime: 0,
    browse: 0,
    like: 0,
    comment: 0,
    skip: 0,
    lastCost: 0
};

// ============================ UI ============================
ui.layout(
    <ScrollView>
        <vertical>
            <appbar>
                <toolbar id="bt" title="养号助手" />
            </appbar>
            <Switch id="autoService" text="无障碍服务" checked="{{auto.service != null}}" padding="8 8 8 8" textSize="15sp" />
            <horizontal>
                <text text="  抖音客户端：" gravity="left" />
                <spinner id="khd" entries="抖音|抖音极速版" />
            </horizontal>
            <horizontal>
                <text text="  运行总时间：" gravity="left" />
                <input id="yhsc" hint="时间(分钟)" textSize="15sp" inputType="number" gravity="center" />
                <text text="    喜欢概率：" gravity="left" />
                <input id="xhgl" hint="喜欢概率" textSize="15sp" inputType="number" gravity="center" />
            </horizontal>
            <horizontal>
                <text text="  浏览作品时间：" gravity="left" />
                <input id="jg" hint="最小值" textSize="15sp" inputType="number" gravity="center" />
                <text text="----" gravity="center" />
                <input id="jg1" hint="最大值" textSize="15sp" inputType="number" gravity="center" />
                <text text="   秒" gravity="left" />
            </horizontal>
            <horizontal>
                <text text="  作品关键词：" gravity="left" />
                <input id="key" hint="务必填写，不填写无法运行！" textSize="15sp" />
            </horizontal>
            <text text="   温馨提示：" gravity="left" />
            <text text="   1.软件根据关键词识别作品是否浏览；" gravity="left" />
            <text text="   2.关键词尽量精准，才能使账号更加垂直；" gravity="left" />
            <text text="   3.可设置多个关键词，分隔符“,”；" gravity="left" />
            <text text="   4.例如：剪辑,影视,观影,60帧等；" gravity="left" />
            <text text="   5.关键词尽可能多而精准；" gravity="left" />
            <horizontal>
                <text text="   系统提示：" gravity="left" />
                <checkbox id="support" text="本软件无需root权限。" checked="true" />
            </horizontal>
            <horizontal>
                <text id="ver" text="   当前软件版本：  " gravity="left" />
                <text id="androidVer" textSize="15sp" />
            </horizontal>
            <horizontal>
                <button id="start" text="开始运行" layout_weight="1" textSize="16sp"
                    textColor="#FFFFFF" bg="#1976D2" margin="12 8" h="46" />
            </horizontal>
        </vertical>
    </ScrollView>
);

// ============================ 配置读写 ============================
function readconfig() {
    try {
        var s = files.read(files.join(files.cwd(), "config.json"));
        var o = JSON.parse(s);
        for (var k in DEFAULT_CFG) if (o[k] !== undefined) DEFAULT_CFG[k] = o[k];
    } catch (e) {
        log("readconfig: 无历史配置，使用默认值");
    }
    return DEFAULT_CFG;
}

function saveconfig(cfg) {
    try {
        files.write(files.join(files.cwd(), "config.json"), JSON.stringify(cfg));
        return true;
    } catch (e) {
        toast("配置保存失败：" + e);
        return false;
    }
}

function loadToUi(cfg) {
    ui.khd.setSelection(cfg.khd);
    ui.yhsc.setText(String(cfg.totalMin));
    ui.xhgl.setText(String(cfg.likeRate));
    ui.jg.setText(String(cfg.minSec));
    ui.jg1.setText(String(cfg.maxSec));
    ui.key.setText(cfg.keywords);
    ui.ver.setText("   当前软件版本：  " + APP_VERSION);
    ui.androidVer.setText("   安卓版本 " + device.release);
}

function uiToCfg() {
    return {
        khd: ui.khd.getSelectedItemPosition(),
        totalMin: parseInt(ui.yhsc.getText()) || 0,
        likeRate: parseInt(ui.xhgl.getText()) || 0,
        minSec: parseInt(ui.jg.getText()) || 10,
        maxSec: parseInt(ui.jg1.getText()) || 25,
        keywords: String(ui.key.getText())
    };
}

// ============================ 弹窗 / 登录判断 ============================
function _弹窗(title, msg) {
    ui.run(function () {
        dialogs.alert(title, msg);
    });
}

/** 自动点掉系统权限弹窗 / 抖音内置提示 */
function dismissPopups() {
    var texts = ["允许", "取消", "以后再说", "继续播放", "好的", "我知道了", "我知道了"];
    for (var i = 0; i < texts.length; i++) {
        var w = text(texts[i]).findOnce();
        if (w) {
            try { w.click(); } catch (e) {}
            sleep(300);
        }
    }
}

function _判断是否登录() {
    // 抖音“我”页的特征文案
    var marks = ["编辑资料", "分享主页", "编辑企业资料", "您的收藏在这里"];
    for (var i = 0; i < marks.length; i++) {
        if (textContains(marks[i]).exists() || descContains(marks[i]).exists()) {
            log("操作提示：账号已登录");
            return true;
        }
    }
    if (textContains("密码登录").exists() || textContains("验证码登录").exists()) {
        log("操作提示：账号未登录");
        return false;
    }
    log("操作提示：无法判断登录态");
    return false;
}

// ============================ 视频检测 ============================
function visibleTexts() {
    var out = [];
    var nodes = className("android.widget.TextView").find();
    for (var i = 0; i < nodes.size(); i++) {
        var t = nodes.get(i).text();
        if (t) out.push(t);
    }
    return out;
}

function parseKeywords(s) {
    if (!s) return [];
    var raw = s.replace(/，/g, ",").split(",");
    var out = [];
    for (var i = 0; i < raw.length; i++) {
        var k = raw[i].replace(/^\s+|\s+$/g, "");
        if (k) out.push(k);
    }
    return out;
}

/** 返回 {ok:Boolean, reason:String, keyword:String, cost:Number} */
function _视频检测(keywords) {
    var t0 = new Date().getTime();
    var texts = visibleTexts();
    var joined = texts.join(" ");

    var res = { ok: false, reason: "", keyword: "", cost: 0 };

    // 1) 广告作品
    if (joined.indexOf("广告") >= 0) {
        res.reason = "广告作品，自动跳过";
        res.cost = new Date().getTime() - t0;
        return res;
    }
    // 2) 直播间
    if (joined.indexOf("直播中") >= 0 || joined.indexOf("点击进入直播间") >= 0 ||
        joined.indexOf("直播间") >= 0) {
        res.reason = "直播中，自动跳过";
        res.cost = new Date().getTime() - t0;
        return res;
    }
    // 3) 关键词
    for (var i = 0; i < keywords.length; i++) {
        if (joined.indexOf(keywords[i]) >= 0) {
            res.ok = true;
            res.keyword = keywords[i];
            res.reason = "检测成功，视频符合";
            res.cost = new Date().getTime() - t0;
            return res;
        }
    }
    res.reason = "跳过！当前视频不包含关键词";
    res.cost = new Date().getTime() - t0;
    return res;
}

// ============================ 交互动作 ============================
function swipeNext() {
    var w = device.width, h = device.height;
    swipe(w / 2, h * 0.78, w / 2, h * 0.22, 500 + random(0, 300));
    sleep(800 + random(0, 700));
}

function doLike() {
    var cands = [desc("点赞"), descContains("点赞"), text("点赞")];
    for (var i = 0; i < cands.length; i++) {
        var n = cands[i].findOnce();
        if (n) {
            try {
                n.click();
                state.like++;
                log("点赞作品：" + state.like);
                return true;
            } catch (e) {}
        }
    }
    return false;
}

function doComment(content) {
    var open = desc("评论").findOnce() || descContains("评论").findOnce() || text("评论").findOnce();
    if (!open) return false;
    try {
        open.click();
        sleep(1200);
        var box = className("android.widget.EditText").findOnce();
        if (!box) { back(); return false; }
        box.setText(content);
        sleep(500);
        var send = text("发送").findOnce() || desc("发送").findOnce();
        if (send) { send.click(); state.comment++; log("评论：" + content); sleep(800); }
        back();
        return true;
    } catch (e) {
        log("评论失败：" + e);
        try { back(); } catch (e2) {}
        return false;
    }
}

// ============================ 悬浮窗 ============================
var win = null;

function showFloaty() {
    win = floaty.rawWindow(
        <vertical bg="#CC111111" padding="8 6" w="150">
            <text id="line1" textColor="#FFD479" textSize="12sp" text="运行时间：00:00" />
            <text id="line2" textColor="#FFFFFF" textSize="12sp" text="浏览 0 / 点赞 0" />
            <text id="line3" textColor="#9AD0FF" textSize="12sp" text="检测耗时：0ms" />
            <button id="stopBtn" text="停止" textSize="12sp" h="30" />
        </vertical>
    );
    win.setPosition(20, 160);
    win.setTouchable(true);
    win.stopBtn.click(function () {
        state.running = false;
        toast("已停止");
    });
    threads.start(function () {
        while (state.running) {
            var sec = Math.floor((new Date().getTime() - state.startTime) / 1000);
            var mm = ("0" + Math.floor(sec / 60)).slice(-2);
            var ss = ("0" + (sec % 60)).slice(-2);
            try {
                win.line1.setText("运行时间：" + mm + ":" + ss);
                win.line2.setText("浏览 " + state.browse + " / 点赞 " + state.like);
                win.line3.setText("检测耗时：" + state.lastCost + "ms");
            } catch (e) {}
            sleep(1000);
        }
    });
}

// ============================ 主流程（_养号） ============================
function _养号(cfg) {
    var keywords = parseKeywords(cfg.keywords);
    if (keywords.length === 0) {
        _弹窗("系统提示", "系统提示：没有添加关键词。\n系统提示：请添加后重试！");
        return;
    }
    if (!auto.service) {
        _弹窗("系统提示", "请先开启无障碍服务！");
        return;
    }

    state.running = true;
    state.startTime = new Date().getTime();
    state.browse = 0; state.like = 0; state.comment = 0; state.skip = 0;

    var pkg = cfg.khd === 1 ? PKG_LITE : PKG_DOUYIN;
    log("执行操作：脚本开始运行");
    app.launchPackage(pkg);
    sleep(4000);
    dismissPopups();
    _判断是否登录();

    showFloaty();
    log("关键词数量：" + keywords.length);

    var deadline = state.startTime + cfg.totalMin * 60 * 1000;

    while (state.running) {
        if (new Date().getTime() >= deadline) {
            log("时间提示：运行 " + cfg.totalMin + " 分钟，自动停止");
            break;
        }
        dismissPopups();

        var det = _视频检测(keywords);
        state.lastCost = det.cost;
        log("检测耗时：" + det.cost + " 毫秒 → " + det.reason);

        if (det.ok) {
            state.browse++;
            log("浏览作品：" + state.browse + "  关键词：" + det.keyword);

            var dur = cfg.minSec + random(0, Math.max(1, cfg.maxSec - cfg.minSec));
            log("浏览时间：" + dur + " 秒");
            sleep(dur * 1000);

            if (random(0, 100) < cfg.likeRate) doLike();

            if (cfg.likeRate >= 90) {
                // 高概率模式顺带评论
                doComment("留下你的精彩评论");
            }
        } else {
            state.skip++;
            log(det.reason);
        }

        swipeNext();
    }

    state.running = false;
    try { if (win) { win.close(); win = null; } } catch (e) {}
    log("系统提示：养号结束。");
    _弹窗("系统提示", "系统提示：养号结束。\n浏览作品：" + state.browse +
        "\n点赞作品：" + state.like + "\n关键词数量：" + keywords.length);
}

// ============================ 版本（彻底离线） ============================
var APP_VERSION = "1.0.0";

/**
 * 彻底离线版：不做任何网络请求。
 * 原版通过 baseUrl / fileurl / download 从作者服务器拉新脚本（热更新），
 * 这里整段移除——只保留本地版本号，方便在“关于”或日志里显示。
 */
function UpdateSoft() {
    log("离线模式：已跳过联网检查（本地版本 " + APP_VERSION + "）");
    return APP_VERSION;
}

// ============================ 启动 ============================
var cfg = readconfig();
loadToUi(cfg);

ui.autoService.on("check", function (checked) {
    if (checked) {
        toast("请开启无障碍服务");
        app.startActivity({
            action: "android.settings.ACCESSIBILITY_SETTINGS"
        });
    }
});

ui.start.on("click", function () {
    var c = uiToCfg();
    if (!c.keywords) {
        _弹窗("系统提示", "系统提示：请添加关键词后重试！");
        return;
    }
    if (!c.totalMin || c.totalMin <= 0) {
        _弹窗("系统提示", "请填写运行总时间（分钟）");
        return;
    }
    if (c.minSec > c.maxSec) {
        _弹窗("系统提示", "浏览时间：最小值不能大于最大值");
        return;
    }
    saveconfig(c);
    threads.start(function () {
        _养号(c);
    });
});

ui.emitter.on("back_pressed", function (e) {
    e.consumed = state.running;
    if (state.running) toast("脚本运行中，请先点悬浮窗「停止」");
});

// 启动时只打印本地版本，不发任何网络请求
setTimeout(function () { UpdateSoft(); }, 800);
