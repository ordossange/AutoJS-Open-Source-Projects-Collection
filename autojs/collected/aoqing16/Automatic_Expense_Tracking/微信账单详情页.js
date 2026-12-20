auto.waitFor();

/**
 * 微信账单详情页采集
 * UI 点击 / 列表滑动统一走随机化模块
 */

function 账单详情_解析根目录() {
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

var 账单详情根目录 = 账单详情_解析根目录();
var 账单详情随机化 = require(files.join(账单详情根目录, "随机化.js"));
var 全屏动态悬浮窗模块 = require(files.join(账单详情根目录, "全屏动态悬浮窗.js"));

/**
 * 节点随机坐标点击
 */
function ui节点点击(uiObject) {
    if (!uiObject) return false;
    log("执行随机坐标点击...");
    return 账单详情随机化.随机坐标点击(uiObject.bounds());
}

/**
 * 点击左上角/右上角的返回按钮
 */
function 点击_返回_() {
    log("正在等待返回按钮出现...");
    let backBtn = id("com.tencent.mm:id/actionbar_up_indicator")
        .packageName("com.tencent.mm")
        .visibleToUser(true)
        .findOne(5000);

    if (backBtn) {
        ui节点点击(backBtn);
    } else {
        log("未找到返回按钮，执行系统级 Back() 返回");
        back();
    }
}

/**
 * 等待卡皮记账「知道了」弹窗，出现后立即中心坐标点击；最多等 timeoutMs，超时也继续后续流程
 * @param {number} [timeoutMs=5000]
 * @returns {boolean} 是否成功点击
 */
function 等待并点击知道了(timeoutMs) {
    var maxWait = timeoutMs || 5000;
    var 目标包名 = "com.kapinote.ai";
    var 目标文本 = "知道了";
    log("⏳ 等待「" + 目标文本 + "」出现，最长 " + (maxWait / 1000) + " 秒...");

    var prevFilter = null;
    try {
        auto.setWindowFilter(function () {
            return true;
        });
    } catch (e) {
        log("setWindowFilter 失败: " + e);
    }

    function 查找知道了() {
        return text(目标文本)
            .id("com.kapinote.ai:id/btn_left")
            .packageName(目标包名)
            .findOnce()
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
        var x = b.centerX();
        var y = b.centerY();
        log("✅ 已出现「" + 目标文本 + "」，坐标点击 (" + x + ", " + y + ")");
        clicked = !!click(x, y);
        sleep(400);
    } else {
        log("⚠️ " + (maxWait / 1000) + " 秒内未出现「" + 目标文本 + "」，继续返回");
    }

    try {
        auto.setWindowFilter(null);
    } catch (ignored) { }

    return clicked;
}

/**
 * 先处理「知道了」弹窗（最多 5 秒），再执行返回
 */
function 处理弹窗后返回() {
    等待并点击知道了(5000);
    点击_返回_();
}

/**
 * 获取当前屏幕上所有满足条件的待处理 UI 控件
 */
function 获取账单UI列表() {
    return packageName("com.tencent.mm")
        .className("android.widget.Button")
        .clickable(true)
        .visibleToUser(true)
        .descContains("点按两次并按住可长按")
        .find();
}

/**
 * 向上滑动列表以加载下一页数据（方向滑动随机化）
 */
function 滑动() {
    log("向上方向滑动随机化，加载下一页数据...");
    账单详情随机化.方向滑动随机化("up", 0.5, 1000);
}

/**
 * 解析 UI 对象描述中的日期，并与“昨天”进行比对
 * @param {UiObject} uiObject
 * @returns {string} 状态判断结果
 */
function 日期判断(uiObject) {
    if (!uiObject) return "旧消费";

    let desc = uiObject.desc() || "";
    if (!desc) return "旧消费";

    let match = desc.match(/(\d{1,2})月(\d{1,2})日/);
    if (!match) return "旧消费";

    let itemMonth = parseInt(match[1], 10);
    let itemDay = parseInt(match[2], 10);

    let now = new Date();
    let yesterday = new Date();
    yesterday.setDate(now.getDate() - 1);

    let currentYear = now.getFullYear();

    let itemDate = new Date(currentYear, itemMonth - 1, itemDay, 0, 0, 0, 0);
    let targetYesterdayDate = new Date(currentYear, yesterday.getMonth(), yesterday.getDate(), 0, 0, 0, 0);

    if (now.getMonth() === 0 && itemMonth === 12) {
        itemDate.setFullYear(currentYear - 1);
    }

    let itemTimestamp = itemDate.getTime();
    let targetTimestamp = targetYesterdayDate.getTime();

    if (itemTimestamp > targetTimestamp) {
        return "新消费";
    } else if (itemTimestamp === targetTimestamp) {
        return "目标消费";
    } else {
        return "旧消费";
    }
}

/**
 * 等待账单详情页加载完成
 * @param {number} [timeout=15000] 最大等待时间，默认 15000 毫秒（15秒）
 * @returns {boolean} 页面在指定时间内出现返回 true，超时未出现返回 false
 */
function 等待账单详情页出现(timeout) {
    let maxWait = timeout || 15000;
    log(`正在等待账单详情页加载，最大等待时间: ${maxWait / 1000} 秒...`);

    let target = text("本服务由财付通提供")
        .packageName("com.tencent.mm")
        .findOne(maxWait);

    if (target) {
        log("✅ 成功进入账单详情页！");
        return true;
    } else {
        log("❌ 等待超时，未检测到账单详情页出现");
        return false;
    }
}

let lastCollectedDesc = "";
let roundCount = 1;
let isFinished = false;
let 采集数量 = 0;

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

function main() {
    while (!isFinished) {
        log(`\n================ 开始第 ${roundCount} 轮页面采集 ================`);

        let currentList = 获取账单UI列表();
        if (currentList.length === 0) {
            log("⚠️ 当前屏幕未抓取到任何符合条件的 UI，停止采集");
            break;
        }

        let startIndex = 0;

        if (lastCollectedDesc) {
            let anchorIndex = -1;
            for (let k = 0; k < currentList.length; k++) {
                if (currentList[k].desc() === lastCollectedDesc) {
                    anchorIndex = k;
                    break;
                }
            }

            if (anchorIndex !== -1) {
                log(`✅ 成功定位到上一轮锚点节点，索引位置为: [${anchorIndex}]`);
                startIndex = anchorIndex + 1;
            } else {
                log("⚠️ 未能对齐上一轮锚点，默认从第 0 项开始");
                startIndex = 0;
            }
        }

        log(`本轮待采集起始索引: [${startIndex}]，可见控件总量: [${currentList.length}]`);

        if (startIndex >= currentList.length) {
            log("⚠️ 当前页无更多新数据，向上滑动加载更多...");
            滑动();
            let retryList = 获取账单UI列表();
            if (retryList.length > 0 && retryList[retryList.length - 1].desc() === lastCollectedDesc) {
                log("🔚 再次滑动后无新数据，已到达列表底部");
                break;
            } else {
                roundCount++;
                continue;
            }
        }

        for (let i = startIndex; i < currentList.length; i++) {
            log(`\n---> [第 ${roundCount} 轮] 正在处理第 ${i + 1} / ${currentList.length} 项`);

            let newList = 获取账单UI列表();
            if (i >= newList.length) break;

            let item = newList[i];
            let itemDesc = item.desc();
            log(`准备判断节点 | desc: ${itemDesc}`);

            let dateStatus = 日期判断(item);

            if (dateStatus === "新消费") {
                log("⏩ 当前消费为【今天】的新消费，忽略本次，继续下一条...");
                lastCollectedDesc = itemDesc;
                continue;
            }

            if (dateStatus === "旧消费") {
                log("🛑 检测到【更早】的旧消费，已超出目标范围，彻底终止采集流程！");
                isFinished = true;
                break;
            }

            log("🎯 判定为【昨天】的目标消费，开始采集...");
            ui节点点击(item);

            if (等待账单详情页出现(15000)) {
                sleep(1500);
                处理弹窗后返回();
            } else {
                log("⚠️ 详情页未正常加载，尝试返回上一页");
                处理弹窗后返回();
            }

            sleep(2000);
            lastCollectedDesc = itemDesc;
        }

        if (isFinished) {
            break;
        }

        log(`\n🎉 第 ${roundCount} 轮数据采集完成！最后项描述: "${lastCollectedDesc}"`);

        滑动();
        roundCount++;
    }

    log("\n================ 所有的目标数据采集完成 ================");
}

if (typeof module === "undefined") {
    main();
    // 点击_返回_();
} else {
    module.exports = {
        ui节点点击: ui节点点击,
        点击_返回_: 点击_返回_,
        获取账单UI列表: 获取账单UI列表,
        滑动: 滑动,
        日期判断: 日期判断,
        等待账单详情页出现: 等待账单详情页出现,
        main: main
    };
}
