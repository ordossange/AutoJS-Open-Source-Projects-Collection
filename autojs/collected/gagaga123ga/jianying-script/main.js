"ui";
//电池优化检查（进入界面之前弹出）
try {
    importClass(android.os.Build);
    if (Build.VERSION.SDK_INT >= 23) {
        importClass(android.os.PowerManager);
        importClass(android.content.Intent);
        importClass(android.net.Uri);
        importClass(android.provider.Settings);
        var pm = context.getSystemService("power");
        if (!pm.isIgnoringBatteryOptimizations(context.getPackageName())) {
            var intent = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            app.startActivity(intent);
        }
    }
} catch (e) {
    log("电池优化检查出错: " + e);
}
console.setGlobalLogConfig({
    file: "/sdcard/漫星日志.txt",
    maxFileSize: 10 * 1024 * 1024,
    backupCount: 5
});
var storage = storages.create("peizhi");

function isScriptInterrupted(error) {
    var text = String(error || "");
    return text.indexOf("ScriptInterruptedException") >= 0
        || text.indexOf("InterruptedException") >= 0;
}

// 卡密授权已关闭：跳过启动/后台心跳校验
function startAuthorizationHeartbeat() {
    return true;
}

// 直接加载本地 runtime 脚本，不再依赖 runtimeLoader.js / 云端下载
function loadLocalRuntimeModule(scriptName) {
    var cwd = "";
    try {
        cwd = String(engines.myEngine().cwd() || "");
    } catch (e) {
        cwd = "";
    }
    var candidates = [
        cwd + "/runtime/" + scriptName + ".js",
        "./runtime/" + scriptName + ".js",
        "runtime/" + scriptName + ".js"
    ];
    var lastError = null;
    for (var i = 0; i < candidates.length; i++) {
        var path = candidates[i];
        try {
            if (path.indexOf("/") >= 0 && path.charAt(0) !== "." && !files.exists(path)) {
                continue;
            }
            var mod = require(path);
            if (mod) return mod;
        } catch (e) {
            lastError = e;
        }
    }
    alert("本地运行脚本加载失败: " + scriptName + ".js\n请确认手机上存在 runtime 文件夹\n" + String(lastError || "not found"));
    return null;
}

function todayKey() {
    var d = new Date();
    return "" + d.getFullYear()
        + String(d.getMonth() + 1).padStart(2, "0")
        + String(d.getDate()).padStart(2, "0");
}

function growDisplay(n) {
    n = Number(n);
    if (isNaN(n) || n < 0) return 0;
    return Math.ceil(1.4 * n);
}

// 原 firstWindow.js 已内联，避免手机缺文件导致 not found
function buildFirstWindowText(storageObj, taskStore, config) {
    try {
        if (storageObj.get("today") != todayKey()) {
            taskStore.clear();
            if (storageObj.get("zuorizengzhang") == null) {
                storageObj.put("zuorizengzhang", ["x", "x", 0]);
            }
            var yesterday = storageObj.get("zuorizengzhang");
            storageObj.put("zuorizengzhang", ["x", yesterday[1], yesterday[2]]);
            storageObj.put("jinrizengzhang", ["x", 0]);
            storageObj.put("today", todayKey());
        }

        var lineVersion = storageObj.get("laobanben") != null ? ("漫星Pro " + storageObj.get("laobanben") + "\n") : "";
        var lineNick = storageObj.get("nicheng") != null ? (storageObj.get("nicheng") + "\n") : "";
        var lineFans = (typeof storageObj.get("jinqifensi") !== "undefined")
            ? ("近期粉丝 " + storageObj.get("jinqifensi") + "\n") : "";
        var zuo = storageObj.get("zuorizengzhang") || ["x", "x", 0];
        var jin = storageObj.get("jinrizengzhang") || ["x", 0];
        var lineYesterday = "昨日增长 " + growDisplay(zuo[2]) + "\n";
        var lineToday = "今日增长 " + growDisplay(jin[1]) + "\n";

        var appName = storageObj.get("appName");
        var linePlatform = "";
        if (appName == "com.ss.android.ugc.aweme") linePlatform = "运行平台 正版\n";
        else if (appName == "com.ss.android.ugc.aweme.hubble") linePlatform = "运行平台 搜索\n";
        else if (appName == "com.ss.android.ugc.aweme.mobile") linePlatform = "运行平台 港版\n";
        else if (appName == "com.luna.music") linePlatform = "运行平台 汽水\n";
        else if (appName == "my.maya.android") linePlatform = "运行平台 多闪\n";
        else if (appName == "com.ss.android.ugc.live") linePlatform = "运行平台 火山\n";

        function taskTotal(enabled, key) {
            if (!enabled) return 0;
            var v = taskStore.get(key);
            return v == null ? 0 : Number(v) || 0;
        }
        function taskDone(enabled, key) {
            if (!enabled) return 0;
            if (taskStore.get(key) == null) taskStore.put(key, 0);
            return Number(taskStore.get(key) || 0) || 0;
        }

        var total = taskTotal(config.kaiguandianzan, "dianzanzongrenwu")
            + taskTotal(config.kaiguantuwen, "tuwenzongrenwu")
            + taskTotal(config.kaiguantouxiang, "touxiangzongrenwu")
            + taskTotal(config.kaiguanshoucang, "shoucangzongrenwu")
            + taskTotal(config.kaiguanpinglun, "pinglunzongrenwu")
            + taskTotal(config.kaiguanguanzhu, "guanzhuzongrenwu")
            + taskTotal(config.kaiguansixin, "sixinzongrenwu")
            + taskTotal(config.kaiguanfenxiang, "fenxiangzongrenwu")
            + taskTotal(config.kaiguandianping, "dianpingzongrenwu");

        var done = (config.kaiguandianzan ? Number(taskStore.get("dancidianzanzongrenwu") || 0) : 0)
            + (config.kaiguantuwen ? Number(taskStore.get("dancituwenzongrenwu") || 0) : 0)
            + (config.kaiguantouxiang ? Number(taskStore.get("dancitouxiangzongrenwu") || 0) : 0)
            + (config.kaiguanshoucang ? Number(taskStore.get("dancishoucangzongrenwu") || 0) : 0)
            + (config.kaiguanpinglun ? Number(taskStore.get("dancipinglunzongrenwu") || 0) : 0)
            + (config.kaiguanguanzhu ? Number(taskStore.get("danciguanzhuzongrenwu") || 0) : 0)
            + (config.kaiguansixin ? Number(taskStore.get("dancisixinzongrenwu") || 0) : 0)
            + (config.kaiguanfenxiang ? Number(taskStore.get("dancifenxiangzongrenwu") || 0) : 0)
            + (config.kaiguandianping ? Number(taskStore.get("dancidianpingzongrenwu") || 0) : 0);

        var lineRatio = "";
        if (taskStore.get("zongrenwushuzu") != null) {
            total = Number(total) || 0;
            done = Number(done) || 0;
            if (done < 0) done = 0;
            if (total <= 0) {
                done = 0;
                taskStore.put("yicaozuocishu", done);
            } else {
                if (done > total) done = total;
                taskStore.put("yicaozuocishu", done);
                lineRatio = "常规比例 " + done + "/" + total + "\n";
            }
        }

        function lineTask(enabled, doneKey, totalKey, label) {
            if (!enabled || taskStore.get(totalKey) == null) return "";
            return label + " " + taskDone(true, doneKey) + "/" + taskStore.get(totalKey) + "\n";
        }

        var text = lineVersion + lineNick + lineFans + lineYesterday + lineToday + linePlatform + lineRatio
            + lineTask(config.kaiguandianzan, "dancidianzanzongrenwu", "dianzanzongrenwu", "点赞")
            + lineTask(config.kaiguantuwen, "dancituwenzongrenwu", "tuwenzongrenwu", "图文")
            + lineTask(config.kaiguantouxiang, "dancitouxiangzongrenwu", "touxiangzongrenwu", "头像")
            + lineTask(config.kaiguanshoucang, "dancishoucangzongrenwu", "shoucangzongrenwu", "收藏")
            + lineTask(config.kaiguanpinglun, "dancipinglunzongrenwu", "pinglunzongrenwu", "评论")
            + lineTask(config.kaiguanguanzhu, "danciguanzhuzongrenwu", "guanzhuzongrenwu", "关注")
            + lineTask(config.kaiguansixin, "dancisixinzongrenwu", "sixinzongrenwu", "私信")
            + lineTask(config.kaiguanfenxiang, "dancifenxiangzongrenwu", "fenxiangzongrenwu", "分享")
            + lineTask(config.kaiguandianping, "dancidianpingzongrenwu", "dianpingzongrenwu", "点评");

        if (text.charAt(text.length - 1) == "\n") {
            text = text.slice(0, text.length - 1);
        }
        return text || "运行中";
    } catch (e) {
        return "统计刷新失败: " + e;
    }
}

// 云端更新已关闭，避免覆盖本地去授权改动
// threads.start(function () {
//     var cloudRenew = require("cloudRenew.js");
//     cloudRenew.cloudRenew(storage);
// });
var saveIds = [
    "shouquanma",
    "duankouhao",
    "dianzan",
    "tuwen",
    "shoucang",
    "pinglun",
    "fenxiang",
    "dianping",
    "chongqi",
    "dianzanting",
    "tuwenting",
    "shoucangting",
    "pinglunting",
    "fenxiangting",
    "dianpingting",
    "fanhuiting",
    "autoService",
    "floatingWindow",
    "convention",
    "video",
    "kaiguandianzan",
    "kaiguantuwen",
    "kaiguanshoucang",
    "kaiguanpinglun",
    "kaiguanfenxiang",
    "kaiguandianping",
    "zhengban",
    "sousuo",
    "qishui",
    "huoshan",
    "zixun",
    "yanchi",
    "budian",
    "jiance",
    "suiji",
    "youxu",
    "shunxu",
    "liuhen",
    "liunan",
    "liunv"
];
var sjm = storages.create("sjm");
var renwu = storages.create("renwu");
var runtimeDisplayReady = false;
if (storage.get("shouquanma") == undefined) {
    let result = storages.create("ticketKey").get("ticketKey");
    if (result != undefined) {
        storage.put("shouquanma", result);
    } else {
        storage.put("shouquanma", "local");
    }
}
var shebeima = storages.create("shebeima");
if (!shebeima.get("shebeima")) {
    try {
        shebeima.put("shebeima", device.getAndroidId());
    } catch (e) {
        log("设备码写入失败: " + e);
    }
}
function hideEmptyNormalRatioState(taskStore, config) {
    if (taskStore.get("zongrenwushuzu") == null) return;
    let total = 0;
    total += config.kaiguandianzan ? Number(taskStore.get("dianzanzongrenwu") || 0) : 0;
    total += config.kaiguantuwen ? Number(taskStore.get("tuwenzongrenwu") || 0) : 0;
    total += config.kaiguantouxiang ? Number(taskStore.get("touxiangzongrenwu") || 0) : 0;
    total += config.kaiguanshoucang ? Number(taskStore.get("shoucangzongrenwu") || 0) : 0;
    total += config.kaiguanpinglun ? Number(taskStore.get("pinglunzongrenwu") || 0) : 0;
    total += config.kaiguanguanzhu ? Number(taskStore.get("guanzhuzongrenwu") || 0) : 0;
    total += config.kaiguansixin ? Number(taskStore.get("sixinzongrenwu") || 0) : 0;
    total += config.kaiguanfenxiang ? Number(taskStore.get("fenxiangzongrenwu") || 0) : 0;
    total += config.kaiguandianping ? Number(taskStore.get("dianpingzongrenwu") || 0) : 0;
    if ((Number(total) || 0) <= 0) {
        taskStore.remove("zongrenwushuzu");
        taskStore.put("yicaozuocishu", 0);
    }
}
function collectAllConfig(ids) {
    let config = {};
    ids.forEach(id => {
        let view = ui[id];
        if (!view) return;
        try {
            if (typeof view.getText === "function") {
                config[id] = String(view.getText() || "");
            } else if (typeof view.checked !== "undefined") {
                config[id] = !!view.checked;
            }
        } catch (e) {
            log("收集失败：" + id + " -> " + e);
        }
    });
    return config;
}
ui.statusBarColor("#AA00FF");
//界面
ui.layout(
    <scroll>
        <vertical bg="#E8E8E8">
            <appbar bg={
                "#AA00FF"
            } h="50" gravity="center">
                <horizontal gravity="center">
                    <text text="漫星Pro" textSize="18sp" textColor="black" />
                </horizontal>
            </appbar>
            <card margin="5">
                <vertical>
                    <card>
                        <text text="权限" textSize="15sp" textColor="black" gravity="center" padding="8 8 8 8" />
                    </card>
                    <vertical gravity="center">
                        <Switch id="autoService" text="无障碍" checked="{{ auto.service != null }}" padding="8 8 8 8" textSize="15sp" />
                        <Switch id="floatingWindow" text="悬浮窗" checked="{{floaty.checkPermission() != false}}" padding="8 8 8 8" textSize="15sp" />
                    </vertical>
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="公告" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <text text="卡密授权已关闭，无需激活，可直接勾选任务后点开始。" textColor="black" textSize="14sp" padding="8 8 8 8" />
                    <input id="shouquanma" visibility="gone" />
                    <input id="siyouma" visibility="gone" />
                    <input id="duankouhao" visibility="gone" />
                    <text id="fangweiUrl" visibility="gone" />
                    <button id="activation" visibility="gone" />
                    <button id="unbind" visibility="gone" />
                    <button id="query" visibility="gone" />
                    <button id="jiasuo" visibility="gone" />
                    <button id="jiesuo" visibility="gone" />
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="功能" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center">
                        <vertical layout_weight="1">
                            <text text="常规" textColor="black"
                                textSize="15sp" padding="8 8 8 8" />
                        </vertical>
                        <checkbox id="convention" />
                    </horizontal>
                    <horizontal gravity="center">
                        <vertical layout_weight="1">
                            <text text="视频" textColor="black"
                                textSize="15sp" padding="8 8 8 8" />
                        </vertical>
                        <checkbox id="video" />
                    </horizontal>
                </vertical>
            </card>

            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="配置" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center" >
                        <button w="106" id="changguipeizhi" text="常规" textSize="15sp" />
                        <button w="106" id="huolipeizhi" text="火力" textSize="15sp" />
                        <button w="106" id="youxupeizhi" text="有序" textSize="15sp" />
                    </horizontal>
                    <horizontal gravity="center" >
                        <button w="106" id="qishuipeizhi" text="汽水" textSize="15sp" />
                        <button w="106" id="xihuanpeizhi" text="0粉" textSize="15sp" />
                        <button w="106" id="liuhenpeizhi" text="留痕" textSize="15sp" />
                    </horizontal>
                    <vertical gravity="center">
                        <button w="320" id="qingkongpeizhi" text="清空" textSize="15sp" />
                    </vertical>
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="任务" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center">
                        <text text="点赞" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="dianzan" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <text text="图文" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="tuwen" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <text text="收藏" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="shoucang" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                    <horizontal gravity="center">
                        <text text="评论" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="pinglun" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <text text="分享" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="fenxiang" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <text text="点评" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="dianping" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                    <horizontal gravity="center">
                        <text text="重启" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="chongqi" textSize="15sp" />
                        <text text="次" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                    <horizontal gravity="center">
                        <checkbox id="kaiguandianzan" />
                        <text text="点赞" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <checkbox id="kaiguantuwen" />
                        <text text="图文" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <checkbox id="kaiguanshoucang" />
                        <text text="收藏" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                    <horizontal gravity="center">
                        <checkbox id="kaiguanpinglun" />
                        <text text="评论" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <checkbox id="kaiguanfenxiang" />
                        <text text="分享" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <checkbox id="kaiguandianping" />
                        <text text="点评" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="停留" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center">
                        <horizontal gravity="center">
                            <text text="点赞停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="dianzanting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                        <horizontal gravity="center">
                            <text text="图文停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="tuwenting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                        <horizontal gravity="center">
                            <text text="收藏停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="shoucangting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                    </horizontal>
                    <horizontal gravity="center">
                        <horizontal gravity="center">
                            <text text="评论停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="pinglunting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                        <horizontal gravity="center">
                            <text text="分享停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="fenxiangting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                        <horizontal gravity="center">
                            <text text="点评停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                            <input id="dianpingting" textSize="15sp" />
                            <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        </horizontal>
                    </horizontal>
                    <horizontal gravity="center">
                        <text text="返回停" textColor="black" textSize="15sp" padding="8 8 8 8" />
                        <input id="fanhuiting" textSize="15sp" />
                        <text text="秒" textColor="black" textSize="15sp" padding="8 8 8 8" />
                    </horizontal>
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical >
                    <card>
                        <text text="平台" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center">
                        <checkbox id="zhengban" />
                        <text text="正版" textColor="black" textSize="15sp" />
                        <checkbox id="sousuo" />
                        <text text="搜索" textColor="black" textSize="15sp" />
                        <checkbox id="qishui" />
                        <text text="汽水" textColor="black" textSize="15sp" />
                        <checkbox id="huoshan" />
                        <text text="火山" textColor="black" textSize="15sp" />
                    </horizontal>
                </vertical>
            </card>
            <card margin="5" h="auto">
                <vertical>
                    <card>
                        <text text="其他" textSize="15sp" textColor="black" gravity="center" padding="8 3" />
                    </card>
                    <horizontal gravity="center">
                        <checkbox id="zixun" />
                        <text text="自寻" textColor="black" textSize="15sp" />
                        <checkbox id="yanchi" />
                        <text text="延迟" textColor="black" textSize="15sp" />
                        <checkbox id="budian" />
                        <text text="不点" textColor="black" textSize="15sp" />
                        <checkbox id="jiance" />
                        <text text="检测" textColor="black" textSize="15sp" />
                        <checkbox id="liuhen" />
                        <text text="留痕" textColor="black" textSize="15sp" />
                    </horizontal>

                    <horizontal gravity="center">
                        <checkbox id="suiji" />
                        <text text="随机" textColor="black" textSize="15sp" />
                        <checkbox id="youxu" />
                        <text text="有序" textColor="black" textSize="15sp" />
                        <checkbox id="shunxu" />
                        <text text="顺序" textColor="black" textSize="15sp" />
                        <checkbox id="liunan" />
                        <text text="留男" textColor="black" textSize="15sp" />
                        <checkbox id="liunv" />
                        <text text="留女" textColor="black" textSize="15sp" />
                    </horizontal>
                </vertical>
            </card>
            <button id="start" text="开始" style="Widget.AppCompat.Button.Colored" backgroundTint="#AA00FF" />
        </vertical >
    </scroll >
);

function fixSwitchThumbs() {
    try {
        var mode = android.graphics.PorterDuff.Mode.SRC_IN;
        var purple = android.graphics.Color.parseColor("#AA00FF");
        ['autoService', 'floatingWindow'].forEach(function(sid) {
            var sw = ui[sid];
            if (!sw) return;
            var v = (typeof sw.getView === "function") ? sw.getView() : sw;
            if (!v) return;
            var thumb = v.getThumbDrawable();
            if (thumb) thumb.setColorFilter(purple, mode);
        });
    } catch(e) { log("Switch染色: " + e); }
}

// 复选框染色 (通过Drawable颜色滤镜)
ui.post(function () {
    try {
        var mode = android.graphics.PorterDuff.Mode.SRC_IN;
        // 功能复选框 - 原紫色
        var tintDefault = android.graphics.Color.parseColor("#AA00FF");
        var idsDefault = [
            "convention",
            "video",
            "kaiguandianzan",
            "kaiguantuwen",
            "kaiguanshoucang",
            "kaiguanpinglun",
            "kaiguanfenxiang",
            "kaiguandianping",
            "zhengban",
            "sousuo",
            "qishui",
            "huoshan",
            "zixun",
            "yanchi",
            "budian",
            "jiance",
            "suiji",
            "youxu",
            "shunxu",
            "liuhen",
            "liunan",
            "liunv"
        ];
        idsDefault.forEach(function (id) {
            var cb = ui[id];
            if (!cb) return;
            var view = (typeof cb.getView === "function") ? cb.getView() : cb;
            if (!view) return;
            var d = view.getButtonDrawable();
            if (d) d.setColorFilter(tintDefault, mode);
        });
        fixSwitchThumbs();
    } catch (e) {
        log("复选框颜色: " + e);
    }
});

ui.convention.setChecked(true);
ui.video.setChecked(false);
if (ui.liandian) ui.liandian.setChecked(false);
//任务
//点赞
ui.dianzan.setText("5000");
ui.dianzanting.setText("0");
ui.kaiguandianzan.setChecked(true);
//图文
ui.tuwen.setText("200");
ui.tuwenting.setText("0");
ui.kaiguantuwen.setChecked(true);
//头像
if (ui.touxiang) ui.touxiang.setText("0");
if (ui.touxiangting) ui.touxiangting.setText("0");
if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
//收藏
ui.shoucang.setText("400");
ui.shoucangting.setText("0");
ui.kaiguanshoucang.setChecked(true);
//评论
ui.pinglun.setText("400");
ui.pinglunting.setText("0");
ui.kaiguanpinglun.setChecked(true);
//关注
if (ui.guanzhu) ui.guanzhu.setText("0");
if (ui.guanzhuting) ui.guanzhuting.setText("0");
if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
//私信
if (ui.sixin) ui.sixin.setText("0");
if (ui.sixinting) ui.sixinting.setText("0");
if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
//分享
ui.fenxiang.setText("200");
ui.fenxiangting.setText("0");
ui.kaiguanfenxiang.setChecked(true);
//点评
ui.dianping.setText("0");
ui.dianpingting.setText("0");
ui.kaiguandianping.setChecked(false);
//返回停留
ui.fanhuiting.setText("3");
//重启
ui.chongqi.setText("300");
//版本
ui.zhengban.setChecked(true);
ui.sousuo.setChecked(false);
if (ui.gangban) ui.gangban.setChecked(false);
ui.qishui.setChecked(false);
if (ui.duoshan) ui.duoshan.setChecked(false);
if (ui.huoshan) ui.huoshan.setChecked(false);
if (ui.jisu) ui.jisu.setChecked(false);
//其他

ui.yanchi.setChecked(false);
ui.budian.setChecked(false);
ui.jiance.setChecked(false);
ui.suiji.setChecked(true);
ui.youxu.setChecked(false);
ui.shunxu.setChecked(false);
ui.liuhen.setChecked(false);
ui.liunan.setChecked(false);
ui.liunv.setChecked(false);

//恢复之前配置
{
    ui.post(() => {
        saveIds.forEach(id => {
            if (!ui[id]) return;
            const savedValue = storage.get(id);
            if (typeof savedValue === "undefined" || savedValue === null) return;
            try {
                if (typeof ui[id].checked === "boolean") {
                    ui[id].checked = !!savedValue;
                } else if (typeof ui[id].setText === "function") {
                    // Auto.js 的 setText 不能传 null/对象，需转成字符串
                    if (typeof savedValue === "object") return;
                    ui[id].setText(String(savedValue));
                }
            } catch (e) {
                log("恢复配置失败 " + id + ": " + e);
            }
        });
        // 授权已关闭：确保授权码有默认值，避免后续取空
        try {
            if (ui.shouquanma && !String(ui.shouquanma.getText() || "").trim()) {
                ui.shouquanma.setText("local");
            }
        } catch (e) {}
	});
}
//权限及配置相关
{
    ui.autoService.on("check", function (checked) {
        // 用户勾选无障碍服务的选项时，跳转到页面让用户去开启
        if (checked && auto.service == null) {
            app.startActivity({
                action: "android.settings.ACCESSIBILITY_SETTINGS"
            });
        }
        if (!checked && auto.service != null) {
            auto.service.disableSelf();
        }
        fixSwitchThumbs();
    });
    ui.floatingWindow.on("check", function (checked) {
        //申请悬浮窗
        importClass(android.content.Intent);
        importClass(android.net.Uri);
        importClass(android.provider.Settings);
        var intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        app.startActivity(intent);
        fixSwitchThumbs();
    });
    ui.emitter.on("resume", function () {
        ui.autoService.checked = auto.service != null;
        ui.floatingWindow.checked = floaty.checkPermission() != false;
        fixSwitchThumbs();
    });
    // 卡密相关按钮已隐藏（授权关闭）
    //连点取消 常规 视频（已屏蔽）
    /*
    ui.liandian.on("click", function () {
    {
      //功能
            ui.convention.setChecked(false);
            ui.video.setChecked(false);
    }
  });
    */
    //常规取消连点 时间间隔
    ui.convention.on("click", function () {
        {
            //功能
            if (ui.liandian) ui.liandian.setChecked(false);
            ui.dianzanting.setText("0");
            ui.tuwenting.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
        }
    });
    //视频取消连点
    ui.video.on("click", function () {
        {
            //功能
            if (ui.liandian) ui.liandian.setChecked(false);
        }
    });
    //常规配置
    ui.changguipeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("2000");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(true);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("400");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(true);
            //评论
            ui.pinglun.setText("100");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(false);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("200");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(true);
            //点评
            ui.dianping.setText("200");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(true);
            //返回停留
            ui.fanhuiting.setText("1");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(true);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(false);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(false);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(true);
            ui.youxu.setChecked(false);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
    });
    //火力配置
    ui.huolipeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("4000");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(true);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(true);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("200");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(true);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("200");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(true);
            //点评
            ui.dianping.setText("300");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(true);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(false);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(true);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(false);
            ui.youxu.setChecked(true);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
        // {
        //     //常规清空
        //     {
        //         renwu.clear();
        //     }
        //     //功能
        //     ui.convention.setChecked(true);
        //     ui.video.setChecked(false);
        //     //任务
        //     //点赞
        //     ui.dianzan.setText("2000");
        //     ui.dianzanting.setText("0");
        //     ui.kaiguandianzan.setChecked(true);
        //     //图文
        //     ui.tuwen.setText("1000");
        //     ui.tuwenting.setText("0");
        //     ui.kaiguantuwen.setChecked(true);
        //     //头像
        //     if(ui.touxiang) ui.touxiang.setText("0");
        //     if(ui.touxiangting) ui.touxiangting.setText("0");
        //     if(ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
        //     //收藏
        //     ui.shoucang.setText("400");
        //     ui.shoucangting.setText("0");
        //     ui.kaiguanshoucang.setChecked(true);
        //     //评论
        //     ui.pinglun.setText("400");
        //     ui.pinglunting.setText("0");
        //     ui.kaiguanpinglun.setChecked(true);
        //     //关注
        //     if(ui.guanzhu) ui.guanzhu.setText("0");
        //     if(ui.guanzhuting) ui.guanzhuting.setText("60");
        //     if(ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
        //     //私信
        //     if(ui.sixin) ui.sixin.setText("0");
        //     if(ui.sixinting) ui.sixinting.setText("1688");
        //     if(ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
        //     //分享
        //     ui.fenxiang.setText("200");
        //     ui.fenxiangting.setText("0");
        //     ui.kaiguanfenxiang.setChecked(true);
        //     //点评
        //     ui.dianping.setText("0");
        //     ui.dianpingting.setText("0");
        //     ui.kaiguandianping.setChecked(false);
        //     //返回停留
        //     ui.fanhuiting.setText("3");
        //     //重启
        //     ui.chongqi.setText("300");
        //     //版本
        //     ui.zhengban.setChecked(true);
        //     ui.sousuo.setChecked(false);
        //     if(ui.gangban)ui.gangban.setChecked(false);
        //     ui.qishui.setChecked(false);
        //     if(ui.duoshan)ui.duoshan.setChecked(false);
        //     //其他
        //     ui.zixun.setChecked(true);
        //     ui.yanchi.setChecked(false);
        //     ui.budian.setChecked(false);
        //     ui.jiance.setChecked(false);
        //     ui.suiji.setChecked(false);
        //     ui.youxu.setChecked(false);
        //     ui.shunxu.setChecked(true);
        //     ui.liuhen.setChecked(false);
        // }
    });
    //有序配置
    ui.youxupeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("0");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(false);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("400");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(true);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("200");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(true);
            //点评
            ui.dianping.setText("1000");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(true);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(true);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(false);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(true);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(false);
            ui.youxu.setChecked(true);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
    });
    //港版配置（已屏蔽）
    /*
    ui.gangbanpeizhi.on("click", function () {
    {
      //常规清空
      {
                renwu.clear();
      }
      //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if(ui.liandian)ui.liandian.setChecked(false);
            //任务
      //点赞
            ui.dianzan.setText("2000");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(true);
            //图文
            ui.tuwen.setText("1000");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(true);
            //头像
            if(ui.touxiang) ui.touxiang.setText("0");
            if(ui.touxiangting) ui.touxiangting.setText("0");
            if(ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("400");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(true);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if(ui.guanzhu) ui.guanzhu.setText("0");
            if(ui.guanzhuting) ui.guanzhuting.setText("0");
            if(ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if(ui.sixin) ui.sixin.setText("0");
            if(ui.sixinting) ui.sixinting.setText("0");
            if(ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("0");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(false);
            //点评
            ui.dianping.setText("0");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(false);
            ui.sousuo.setChecked(false);
            if(ui.gangban)ui.gangban.setChecked(true);
            ui.qishui.setChecked(false);
            if(ui.duoshan)ui.duoshan.setChecked(false);
            if(ui.huoshan)ui.huoshan.setChecked(false);
            if(ui.jisu)ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(true);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(false);
            ui.youxu.setChecked(true);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
    }
  });
    */
    //汽水配置
    ui.qishuipeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("3000");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(true);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("0");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(false);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("0");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(false);
            //点评
            ui.dianping.setText("0");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(false);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(true);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(false);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(false);
            ui.youxu.setChecked(false);
            ui.shunxu.setChecked(true);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
    });
    //0粉配置
    ui.xihuanpeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("3000");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(true);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("0");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(false);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("0");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(false);
            //点评
            ui.dianping.setText("0");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("1000");
            //版本
            ui.zhengban.setChecked(false);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(true);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(false);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(true);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(false);
            ui.youxu.setChecked(false);
            ui.shunxu.setChecked(true);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
    });
    //封赞配置（已屏蔽）
    /*
    ui.fengzanpeizhi.on("click", function () {
    {
      //常规清空
      {
                renwu.clear();
      }
      //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if(ui.liandian)ui.liandian.setChecked(false);
            //任务
      //点赞
            ui.dianzan.setText("0");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(false);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if(ui.touxiang) ui.touxiang.setText("0");
            if(ui.touxiangting) ui.touxiangting.setText("0");
            if(ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("900");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(true);
            //评论
            ui.pinglun.setText("400");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(true);
            //关注
            if(ui.guanzhu) ui.guanzhu.setText("0");
            if(ui.guanzhuting) ui.guanzhuting.setText("0");
            if(ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if(ui.sixin) ui.sixin.setText("0");
            if(ui.sixinting) ui.sixinting.setText("0");
            if(ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("900");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(true);
            //点评
            ui.dianping.setText("0");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(true);
            ui.sousuo.setChecked(false);
            if(ui.gangban)ui.gangban.setChecked(false);
            ui.qishui.setChecked(false);
            if(ui.duoshan)ui.duoshan.setChecked(false);
            if(ui.huoshan)ui.huoshan.setChecked(false);
            if(ui.jisu)ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(false);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(true);
            ui.youxu.setChecked(false);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
    }
  });
    */
    //留痕配置
    ui.liuhenpeizhi.on("click", function () {
        {
            //常规清空
            {
                renwu.clear();
            }
            //功能
            ui.convention.setChecked(true);
            ui.video.setChecked(false);
            if (ui.liandian) ui.liandian.setChecked(false);
            //任务
            //点赞
            ui.dianzan.setText("0");
            ui.dianzanting.setText("0");
            ui.kaiguandianzan.setChecked(false);
            //图文
            ui.tuwen.setText("0");
            ui.tuwenting.setText("0");
            ui.kaiguantuwen.setChecked(false);
            //头像
            if (ui.touxiang) ui.touxiang.setText("0");
            if (ui.touxiangting) ui.touxiangting.setText("0");
            if (ui.kaiguantouxiang) ui.kaiguantouxiang.setChecked(false);
            //收藏
            ui.shoucang.setText("0");
            ui.shoucangting.setText("0");
            ui.kaiguanshoucang.setChecked(false);
            //评论
            ui.pinglun.setText("0");
            ui.pinglunting.setText("0");
            ui.kaiguanpinglun.setChecked(false);
            //关注
            if (ui.guanzhu) ui.guanzhu.setText("0");
            if (ui.guanzhuting) ui.guanzhuting.setText("0");
            if (ui.kaiguanguanzhu) ui.kaiguanguanzhu.setChecked(false);
            //私信
            if (ui.sixin) ui.sixin.setText("0");
            if (ui.sixinting) ui.sixinting.setText("0");
            if (ui.kaiguansixin) ui.kaiguansixin.setChecked(false);
            //分享
            ui.fenxiang.setText("0");
            ui.fenxiangting.setText("0");
            ui.kaiguanfenxiang.setChecked(false);
            //点评
            ui.dianping.setText("0");
            ui.dianpingting.setText("0");
            ui.kaiguandianping.setChecked(false);
            //返回停留
            ui.fanhuiting.setText("3");
            //重启
            ui.chongqi.setText("300");
            //版本
            ui.zhengban.setChecked(true);
            ui.sousuo.setChecked(false);
            if (ui.gangban) ui.gangban.setChecked(false);
            ui.qishui.setChecked(false);
            if (ui.duoshan) ui.duoshan.setChecked(false);
            if (ui.huoshan) ui.huoshan.setChecked(false);
            if (ui.jisu) ui.jisu.setChecked(false);
            //其他
            ui.zixun.setChecked(false);
            ui.yanchi.setChecked(false);
            ui.budian.setChecked(false);
            ui.jiance.setChecked(false);
            ui.suiji.setChecked(true);
            ui.youxu.setChecked(false);
            ui.shunxu.setChecked(false);
            ui.liuhen.setChecked(false);
            ui.liunan.setChecked(false);
            ui.liunv.setChecked(false);
        }
    });
    //低控配置（已屏蔽）
    /*ui.dikongpeizhi.on("click", function () {
        let config = require('config.js');
        config.config(String(ui.shouquanma.getText()),
    "dikong", storage.get("shebeima"));
  });*/
    //自由配置（已屏蔽）
    /*ui.ziyoupeizhi.on("click", function () {
        let config = require('config.js');
        config.config(String(ui.shouquanma.getText()),
    "ziyou", storage.get("shebeima"));
  });*/
    //清空配置
    ui.qingkongpeizhi.on("click", function () {
        let carmine = storage.get("shouquanma");
        let duankouhao = storage.get("duankouhao");
        renwu.clear();
        storage.clear();
        storage.put("shouquanma", carmine);
        if (duankouhao != undefined) {
            storage.put("duankouhao", duankouhao);
        }
        exit();
    });
    //检测 关闭 有序 顺序
    ui.jiance.on("click", function () {
        ui.youxu.setChecked(false);
        ui.shunxu.setChecked(false);
    });
    //随机 关闭 有序 顺序
    ui.suiji.on("click", function () {
        ui.youxu.setChecked(false);
        ui.shunxu.setChecked(false);
    });
    //有序 关闭 随机 顺序 检测
    ui.youxu.on("click", function () {
        ui.suiji.setChecked(false);
        ui.shunxu.setChecked(false);
        ui.jiance.setChecked(false);
    });
    //顺序 关闭 随机 有序 检测
    ui.shunxu.on("click", function () {
        ui.suiji.setChecked(false);
        ui.youxu.setChecked(false);
        ui.jiance.setChecked(false);
    });
    //正版 关闭 搜索 汽水 多闪
    ui.zhengban.on("click", function () {
        ui.sousuo.setChecked(false);
        ui.qishui.setChecked(false);
        if (ui.duoshan) ui.duoshan.setChecked(false);
        if (ui.huoshan) ui.huoshan.setChecked(false);
        if (ui.jisu) ui.jisu.setChecked(false);
    });
    //搜索 关闭 正版 汽水
    ui.sousuo.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.qishui.setChecked(false);
        if (ui.duoshan) ui.duoshan.setChecked(false);
        if (ui.huoshan) ui.huoshan.setChecked(false);
        if (ui.jisu) ui.jisu.setChecked(false);
    });
    //港版 关闭 正版 搜索 汽水（已屏蔽）
    /*
    ui.gangban.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.sousuo.setChecked(false);
        ui.qishui.setChecked(false);
        if(ui.duoshan)ui.duoshan.setChecked(false);
        if(ui.huoshan)ui.huoshan.setChecked(false);
        if(ui.jisu)ui.jisu.setChecked(false);
  });
    */
    //汽水 关闭 正版 搜索
    ui.qishui.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.sousuo.setChecked(false);
        if (ui.duoshan) ui.duoshan.setChecked(false);
        if (ui.huoshan) ui.huoshan.setChecked(false);
        if (ui.jisu) ui.jisu.setChecked(false);
    });
    //多闪（已屏蔽）
    /*
    ui.duoshan.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.sousuo.setChecked(false);
        ui.qishui.setChecked(false);
        if(ui.huoshan)ui.huoshan.setChecked(false);
        if(ui.jisu)ui.jisu.setChecked(false);
    });
    */
    //火山
    ui.huoshan.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.sousuo.setChecked(false);
        ui.qishui.setChecked(false);
        if (ui.duoshan) ui.duoshan.setChecked(false);
        if (ui.jisu) ui.jisu.setChecked(false);
    });
    //极速（已屏蔽）
    /*
    ui.jisu.on("click", function () {
        ui.zhengban.setChecked(false);
        ui.sousuo.setChecked(false);
        ui.qishui.setChecked(false);
        if(ui.duoshan)ui.duoshan.setChecked(false);
        if(ui.huoshan)ui.huoshan.setChecked(false);
    });
    */
}
//主程序
function main() {
    threads.start(function () {
        while (true) {
            if (text("禁止").findOnce() && text("允许").findOnce()) {
                if (!text("位置信息").findOnce()) {
                    var bound = text("允许").findOne().bounds();
                    var x = bound.centerX();
                    var y = bound.centerY();
                    sleep(500);
                    click(x, y);
                    sleep(1500);
                    break;
                }
            }
            if (text("取消").findOnce() && text("立即开始").findOnce()) {
                var bound = text("立即开始").findOne().bounds();
                var x = bound.centerX();
                var y = bound.centerY();
                sleep(500);
                click(x, y);
                sleep(1500);
                break;
            }
            if (text("取消").findOnce() && text("允许").findOnce()) {
                if (!text("位置信息").findOnce()) {
                    var bound = text("允许").findOne().bounds();
                    var x = bound.centerX();
                    var y = bound.centerY();
                    sleep(500);
                    click(x, y);
                    sleep(1500);
                    break;
                }
            }
        }
    });
    // 截屏线程已移除（removeObstacles.js 不存在且虚拟显示器已达上限）
    threads.start(function () {
        try {
        var w = floaty.window(
            <vertical gravity="center">
                <img id="end" src="@drawable/ic_highlight_off_black_48dp" tint="#FF7F00" w="40" h="40" alpha="0.5" />
            </vertical>
        );
        w.setPosition(0, device.height / 2);
        w.end.on("click", function () {
            log("结束运行");
            exit();
        });

        log("开始运行");
        sleep(500);
        log("请勿连点'开始'按钮");
        {
            if (ui.sousuo.checked) {
                storage.put("appName",
                    "com.ss.android.ugc.aweme.hubble");
            } else if (ui.qishui.checked) {
                storage.put("appName",
                    "com.luna.music");
            } else if (ui.duoshan && ui.duoshan.checked) {
                storage.put("appName",
                    "my.maya.android");
            } else if (ui.huoshan && ui.huoshan.checked) {
                storage.put("appName",
                    "com.ss.android.ugc.live");
            } else if (ui.jisu && ui.jisu.checked) {
                storage.put("appName",
                    "com.ss.android.ugc.aweme.lite");
            } else {
                storage.put("appName",
                    "com.ss.android.ugc.aweme");
            }
        }
        let convention = null;
        let video = null;
        let peizhi = collectAllConfig(saveIds);
        let appName = storage.get("appName");
        if (!startAuthorizationHeartbeat()) return;
        if (ui.convention.checked) {
            log("加载本地常规运行脚本");
            convention = loadLocalRuntimeModule("convention");
            if (!convention) {
                exit();
            }
        }
        if (ui.video.checked) {
            log("加载本地视频运行脚本");
            video = loadLocalRuntimeModule("video");
            if (!video) {
                exit();
            }
        }
        while (true) {
            //功能
            {
                {
                    //常规
                    {
                        if (ui.convention.checked) {
                            //执行任务
                            if (convention == null) {
                                log("加载本地常规运行脚本");
                                convention = loadLocalRuntimeModule("convention");
                                if (!convention) {
                                    exit();
                                }
                            }
                            runtimeDisplayReady = true;
                            log("开始常规");
                            convention.convention(peizhi, renwu, storage, appName, shebeima);
                        }
                    }
                    //视频
                    {
                        if (ui.video.checked) {
                            if (video == null) {
                                log("加载本地视频运行脚本");
                                video = loadLocalRuntimeModule("video");
                                if (!video) {
                                    exit();
                                }
                            }
                            runtimeDisplayReady = true;
                            log("开始视频");
                            video.video(storage);
                        }
                    }
                    //连点（已屏蔽）
                    /*
                    {
                                  if (ui.liandian.checked) {
                                      log("开始连点");
                                      liandian.liandian(appName, storage);
                      }
                    }
                    */
                }
            }
            sleep(500);
        }
        } catch (workerError) {
            try {
                if (typeof isScriptInterrupted === "function" && isScriptInterrupted(workerError)) return;
            } catch (ignore) {}
            log("主运行线程异常:" + workerError);
            try {
                workerError && workerError.stack && log(workerError.stack);
            } catch (ignore2) {}
            try {
                if (typeof win !== "undefined" && win.console2) {
                    ui.run(function () {
                        win.console2.setText("运行异常:\n" + String(workerError));
                    });
                }
            } catch (ignore3) {}
        }
    });
}
//启动
ui.start.on("click", function () {
    if (true) {
        threads.shutDownAll();
        //日志窗口
        {
            var win = floaty.rawWindow(
                <vertical>
                    <text text="" id="console2" h="auto" w="150" bg="#88000000" textColor="#3ac63b" />
                    <com.stardust.autojs.core.console.ConsoleView id="console1" h="150" w="150" bg="#88000000" />
                </vertical>
            );
            //设置位置
            win.setPosition(0, device.height / 35);
            //设置可触摸
            win.setTouchable(false);
            // 去除控制台输入框（部分 Auto.js/AutoX 版本无此 API，需兼容）
            try {
                if (typeof win.console1.setInputEnabled === "function") {
                    win.console1.setInputEnabled(false);
                }
            } catch (e) {
                log("setInputEnabled 不可用，已跳过: " + e);
            }
            //加载日志信息到ui控制台
            try {
                win.console1.setConsole(runtime.console);
            } catch (e) {
                log("setConsole 失败，已跳过: " + e);
            }
        }
        //手机权限
        {
            if (floaty.checkPermission() == false) {
                log("请先开启悬浮窗权限！")
                return;
            }
            //程序开始运行之前判断无障碍服务
            if (auto.service == null) {
                log("请先开启无障碍服务！");
                return;
            }
        }
        //保存配置
        {
            saveIds.forEach(id => {
                if (!ui[id]) return;
                try {
                    if (typeof ui[id].checked === "boolean") {
                        storage.put(id, !!ui[id].checked);
                    } else if (typeof ui[id].getText === "function") {
                        storage.put(id, String(ui[id].getText() || ""));
                    }
                } catch (e) {
                    log("保存配置失败 " + id + ": " + e);
                }
            });
            log("配置已保存");
            runtimeDisplayReady = false;
            win.console2.setText("正在加载，请稍候...");
        }
        //保持
        {
            let peizhi = collectAllConfig(saveIds);
            let t = setInterval(() => {
                ui.run(() => {
                    //第一窗口集
                    {
                        if (!runtimeDisplayReady) {
                            win.console2.setText("正在加载，请稍候...");
                            return;
                        }
                        hideEmptyNormalRatioState(renwu, peizhi);
                        let finalString = buildFirstWindowText(storage, renwu, peizhi);
                        win.console2.setText(finalString);
                    }
                });
            },
                1000);

            events.on("exit", () => {
                clearInterval(t);
            });
        }
        //主程序
        {
            main();
        }
    } else {
        alert("请输入端口号:90\n输入完再次尝试");
    }
});
