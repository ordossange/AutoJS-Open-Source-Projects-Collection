auto.waitFor();

/**
 * 支付宝账单详情页采集
 * 等待时间戳 ID 的消费节点出现，只点击昨日记录，流程对齐微信账单详情页
 */

function 支付宝账单详情_解析根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

var 支付宝账单详情根目录 = 支付宝账单详情_解析根目录();
var 账单详情随机化 = require(files.join(支付宝账单详情根目录, "随机化.js"));
var 全屏动态悬浮窗模块 = require(files.join(支付宝账单详情根目录, "全屏动态悬浮窗.js"));

var 支付宝包名 = "com.eg.android.AlipayGphone";
var 时间戳ID正则 = /^\d{14,}$/;

function ui节点点击(uiObject) {
    if (!uiObject) return false;
    log("执行随机坐标点击...");
    return 账单详情随机化.随机坐标点击(uiObject.bounds());
}

function 收集子节点文本(parentNode, resultList) {
    if (!parentNode) return;
    var count = parentNode.childCount();
    for (var i = 0; i < count; i++) {
        var child = parentNode.child(i);
        if (!child) continue;
        var txt = child.text() || child.desc();
        if (txt) resultList.push(String(txt).trim());
        收集子节点文本(child, resultList);
    }
}

function 解析时间戳ID(id) {
    id = String(id || "");
    if (!时间戳ID正则.test(id)) return null;

    var yyyy = parseInt(id.substring(0, 4), 10);
    if (yyyy >= 2000 && yyyy <= 2100 && id.length >= 14) {
        var month = parseInt(id.substring(4, 6), 10);
        var day = parseInt(id.substring(6, 8), 10);
        if (month >= 1 && month <= 12 && day >= 1 && day <= 31) {
            return new Date(yyyy, month - 1, day, 0, 0, 0, 0);
        }
    }

    var ms = Number(id.substring(0, 13));
    if (!isNaN(ms) && ms > 1000000000000) {
        var dt = new Date(ms);
        return new Date(dt.getFullYear(), dt.getMonth(), dt.getDate(), 0, 0, 0, 0);
    }
    return null;
}

function 日期判断(item) {
    if (!item || !item.id) return "旧消费";
    var itemDate = 解析时间戳ID(item.id);
    if (!itemDate) return "旧消费";

    var now = new Date();
    var yesterday = new Date();
    yesterday.setDate(now.getDate() - 1);
    var todayStart = new Date(now.getFullYear(), now.getMonth(), now.getDate(), 0, 0, 0, 0);
    var yesterdayStart = new Date(yesterday.getFullYear(), yesterday.getMonth(), yesterday.getDate(), 0, 0, 0, 0);

    var ts = itemDate.getTime();
    if (ts >= todayStart.getTime()) return "新消费";
    if (ts === yesterdayStart.getTime()) return "目标消费";
    return "旧消费";
}

function 获取账单UI列表() {
    var collection = className("android.view.View")
        .packageName(支付宝包名)
        .find();

    var list = [];
    if (!collection || collection.empty()) return list;

    collection.forEach(function (node) {
        var nodeId = "";
        try { nodeId = String(node.id() || ""); } catch (ignored) { }
        if (!时间戳ID正则.test(nodeId)) return;

        var texts = [];
        收集子节点文本(node, texts);
        list.push({
            node: node,
            id: nodeId,
            texts: texts,
            desc: nodeId + " " + texts.join(" | "),
        });
    });
    return list;
}

function 等待账单列表出现(timeout) {
    var maxWait = timeout || 15000;
    log("正在等待支付宝时间戳账单节点出现，最长 " + (maxWait / 1000) + " 秒...");
    var deadline = new Date().getTime() + maxWait;
    while (new Date().getTime() < deadline) {
        var list = 获取账单UI列表();
        if (list.length > 0) {
            log("✅ 已出现时间戳账单节点，数量=" + list.length);
            return true;
        }
        sleep(300);
    }
    log("❌ 等待超时，未出现时间戳账单节点");
    return false;
}

function 滑动() {
    log("向上方向滑动随机化，加载下一页数据...");
    账单详情随机化.方向滑动随机化("up", 0.5, 1000);
}

function 点击_返回_() {
    log("正在等待返回按钮出现...");
    var backBtn = desc("返回").packageName(支付宝包名).visibleToUser(true).findOne(3000)
        || text("返回").packageName(支付宝包名).visibleToUser(true).findOne(1500);
    if (backBtn) {
        ui节点点击(backBtn);
    } else {
        log("未找到返回按钮，执行系统级 Back()");
        back();
    }
}

function 等待并点击知道了(timeoutMs) {
    var maxWait = timeoutMs || 5000;
    var 目标包名 = "com.kapinote.ai";
    var 目标文本 = "知道了";
    log("⏳ 等待「" + 目标文本 + "」出现，最长 " + (maxWait / 1000) + " 秒...");

    try {
        auto.setWindowFilter(function () { return true; });
    } catch (e) {
        log("setWindowFilter 失败: " + e);
    }

    function 查找知道了() {
        return text(目标文本).id("com.kapinote.ai:id/btn_left").packageName(目标包名).findOnce()
            || text(目标文本).packageName(目标包名).findOnce()
            || text(目标文本).findOnce();
    }

    var deadline = new Date().getTime() + maxWait;
    var target = null;
    while (new Date().getTime() < deadline) {
        target = 查找知道了();
        if (target) break;
        sleep(200);
    }

    var clicked = false;
    if (target) {
        var b = target.bounds();
        log("✅ 已出现「" + 目标文本 + "」，坐标点击 (" + b.centerX() + ", " + b.centerY() + ")");
        clicked = !!click(b.centerX(), b.centerY());
        sleep(400);
    } else {
        log("⚠️ " + (maxWait / 1000) + " 秒内未出现「" + 目标文本 + "」，继续返回");
    }

    try { auto.setWindowFilter(null); } catch (ignored) { }
    return clicked;
}

function 处理弹窗后返回() {
    等待并点击知道了(5000);
    点击_返回_();
}

function 等待账单详情页出现(timeout) {
    var maxWait = timeout || 15000;
    log("正在等待支付宝账单详情页加载，最长 " + (maxWait / 1000) + " 秒...");
    var target = textContains("交易成功").packageName(支付宝包名).findOne(maxWait)
        || textContains("账单详情").packageName(支付宝包名).findOne(2000)
        || textContains("创建时间").packageName(支付宝包名).findOne(2000)
        || descContains("交易成功").packageName(支付宝包名).findOne(2000);
    if (target) {
        log("✅ 成功进入账单详情页");
        return true;
    }
    log("❌ 等待超时，未检测到账单详情页");
    return false;
}

function 展示采集完成悬浮窗(count) {
    var 文案 = count > 0
        ? ("昨日消费已采集完成,共采集" + count + "个")
        : "昨日零消费,未采集信息";
    log(文案);
    try {
        全屏动态悬浮窗模块.开启();
        全屏动态悬浮窗模块.设置文案(文案, "3 秒后自动结束");
    } catch (e) {
        toastLog(文案);
        log("展示采集结果悬浮窗失败: " + e);
        return;
    }
    sleep(3000);
}

var lastCollectedId = "";
var roundCount = 1;
var isFinished = false;
var 采集数量 = 0;

function main() {
    lastCollectedId = "";
    roundCount = 1;
    isFinished = false;
    采集数量 = 0;

    if (!等待账单列表出现(15000)) {
        log("❌ 等待账单列表出现失败");
        return false;

    }

    while (!isFinished) {
        log("\n================ 开始第 " + roundCount + " 轮支付宝采集 ================");

        var currentList = 获取账单UI列表();
        if (currentList.length === 0) {
            log("⚠️ 当前屏幕未抓取到时间戳账单节点，停止采集");
            break;
        }

        var startIndex = 0;
        if (lastCollectedId) {
            var anchorIndex = -1;
            for (var k = 0; k < currentList.length; k++) {
                if (currentList[k].id === lastCollectedId) {
                    anchorIndex = k;
                    break;
                }
            }
            if (anchorIndex !== -1) {
                log("✅ 成功定位到上一轮锚点，索引=[" + anchorIndex + "]");
                startIndex = anchorIndex + 1;
            } else {
                log("⚠️ 未能对齐上一轮锚点，默认从第 0 项开始");
                startIndex = 0;
            }
        }

        log("本轮起始索引=[" + startIndex + "]，可见数量=[" + currentList.length + "]");

        if (startIndex >= currentList.length) {
            log("⚠️ 当前页无更多新数据，向上滑动...");
            滑动();
            var retryList = 获取账单UI列表();
            if (retryList.length > 0 && retryList[retryList.length - 1].id === lastCollectedId) {
                log("🔚 再次滑动后无新数据，已到达列表底部");
                break;
            }
            roundCount++;
            continue;
        }

        for (var i = startIndex; i < currentList.length; i++) {
            log("\n---> [第 " + roundCount + " 轮] 正在处理第 " + (i + 1) + " / " + currentList.length + " 项");

            var newList = 获取账单UI列表();
            if (i >= newList.length) break;

            var item = newList[i];
            log("准备判断节点 | id=" + item.id + " | 文本=" + (item.texts.join(" | ") || "(无)"));

            var dateStatus = 日期判断(item);

            if (dateStatus === "新消费") {
                log("⏩ 当前为【今天】消费，跳过");
                lastCollectedId = item.id;
                continue;
            }

            if (dateStatus === "旧消费") {
                log("🛑 检测到【更早】消费，终止采集");
                isFinished = true;
                break;
            }

            log("🎯 判定为【昨天】目标消费，开始采集...");
            采集数量++;
            ui节点点击(item.node);

            if (等待账单详情页出现(15000)) {
                sleep(1500);
                处理弹窗后返回();
            } else {
                log("⚠️ 详情页未正常加载，尝试返回");
                处理弹窗后返回();
            }

            sleep(2000);
            lastCollectedId = item.id;
        }

        if (isFinished) break;

        log("\n🎉 第 " + roundCount + " 轮完成，最后锚点: " + lastCollectedId);
        滑动();
        roundCount++;
    }

    log("\n================ 支付宝目标数据采集完成 ================");
    展示采集完成悬浮窗(采集数量);
    return true;
}

if (typeof module === "undefined") {
    main();
} else {
    module.exports = {
        等待账单列表出现: 等待账单列表出现,
        获取账单UI列表: 获取账单UI列表,
        日期判断: 日期判断,
        解析时间戳ID: 解析时间戳ID,
        滑动: 滑动,
        main: main,
    };
}
