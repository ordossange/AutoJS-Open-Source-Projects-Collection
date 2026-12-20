/**
 * 淘宝 芭芭农场 - 施肥 & 集肥料自动脚本
 * 环境：AutoX.js v7（需内置 paddle OCR）
 * 识别：Paddle OCR（全屏截图识别文字并按坐标点击）
 *
 * 流程：
 *  1. 启动淘宝 App
 *  2. 点击左上角"芭芭农场"入口 -> 进入芭芭农场页面；从"施肥"按钮读取当前肥料数量并记录
 *  3. 点击"集肥料" -> 进入"做任务赚肥料"页面
 *  4. 在"搜一搜你喜欢的商品"右侧点击"去完成"
 *  5. 新页面在"搜索发现"下方的类别选项进入
 *  6. 向上滑动开始计时，每隔 3 秒滑一次，18 秒后手势返回淘宝首页
 *  7. 重复 2~6，直到"搜一搜你喜欢的商品"变为"已完成"或找不到该任务
 *  8. 回芭芭农场读取最终肥料数量，总结收获并退出淘宝
 *
 * 说明：小程序页面无固定资源 id，主要用 OCR 文字匹配定位。屏幕坐标基于 1440x3200，
 *       其它分辨率会按比例自适应。若个别入口识别不到，请调整下方 CONFIG。
 */

// ============ 可调配置 ============
var CONFIG = {
    taobaoPackage: "com.taobao.taobao",
    // 每轮浏览时长（毫秒）与滑动间隔（毫秒）
    browseMs: 18000,
    scrollIntervalMs: 3000,
    // 单次动作后的等待、页面加载等待
    pageLoadMs: 2500,
    // 芭芭农场小程序加载等待上限（首次打开较慢）
    farmLoadMs: 15000,
    // 循环安全上限，防止死循环。多次任务较多（看严选8次+搜一搜多次+逛精选3次+若干单次），设大些
    maxRounds: 40,
    // 找不到淘宝首页"芭芭农场"入口时的兜底点击坐标（按屏幕比例，x/y 为 0~1）
    // 实测：金刚位图标，1440x3200 下约 (1151,544)
    farmEntryFallback: { x: 0.799, y: 0.170 },
    // 关键词
    kwFarmTitle: "芭芭农场",
    kwFertBtn: "可施肥",        // 施肥按钮文本含"肥料xxxxx 可施肥xx次"
    kwCollect: "集肥料",
    kwSearchTask: "搜一搜你喜欢的商品",
    kwDone: "已完成",
    kwGoDo: "去完成",
    kwDiscover: "搜索发现",
    // 浏览类任务无法从要求解析秒数时的默认浏览秒数（浏览得奖励页倒计时通常30秒）
    defaultBrowseSec: 30,
    // 红包类任务浏览秒数
    redbagBrowseSec: 15,
    // 去红包签到得肥料(B1) 浏览秒数
    redbagSignBrowseSec: 30,
    // 试玩游戏类任务(A2)等待秒数，等待后点“取消”返回
    gameWaitSec: 30,
    // 等待返回类任务(A1 获取稀有套装)进入后等待秒数，之后手势返回
    waitBackSec: 30,
    // 看精彩视频类任务(A3)进入后等待秒数，之后手势返回
    videoWaitSec: 10,
    // 肥料总量低于此值则不做首页施肥任务（省着用）
    fertMinKeep: 50000,
    // 施肥弹窗“恭喜获得肥料翻倍”里点“逛精选商品”后的浏览秒数
    popupBrowseSec: 20,
    // “去淘金币逛买”类任务点击后进淘金币页，上划浏览的秒数
    coinBrowseSec: 9,
    // “点击商品领优惠红包”需点击的商品个数
    clickGoodsCount: 3,
    // 芭芭农场首页施肥循环的安全上限（防止死循环）
    fertLoopMax: 40,
    // 任务列表内下滑查找的最大次数
    taskScrollMax: 10,
    // 单个任务最多尝试次数（防止卡在不推进的任务；搜一搜需重复多次，故设大些）
    taskAttemptCap: 14,
    // 会跳转到其它 App 的任务关键词（不做，仅记录到 log，下次改代码时删除对应任务）
    jumpKeywords: ["支付宝", "芝麻", "蚂蚁", "快手", "头条", "微博", "大众点评"],
    // 无法自动完成、直接跳过的任务关键词（社交/付费/装组件/无法返回的互动页等）
    skipKeywords: ["VIP", "邀请", "助力", "小组件", "开通", "天天领", "权益", "桌面", "买限时折扣", "玩游戏","玩消消乐","出行订票","头条","支付宝","问答","百科","淘宝特价版", "蚂蚁","挑战任务","青云"],
    // 任务说明（reqText）含这些词则跳过（需下单/付费才能完成）
    skipReqKeywords: ["下单", "购买", "支付", "付款"],
    debug: false,
    logFile: true
};
// ==================================

// 任务识别用正则（放在主流程之前，避免 var 提升导致主流程执行时值为 undefined）
// 任务标题特征：含形如 (0/9) 的进度标记
var TASK_PROGRESS_RE = /[(（]\s*(\d+)\s*\/\s*(\d+)\s*[)）]/;
// 纯按钮文字（不能当作任务名；OCR 有时把按钮和进度标记识别到一起）
var BTN_ONLY_RE = /^(去完成|去领取|去开启|去签到|去答题|去砍价|去邀请|领取|去逛逛|去看看)$/;
// 会跳出淘宝的按钮（点了必然离开淘宝，不做）
var JUMP_BTN_RE = /去开启/;

var title = "淘宝芭芭农场自动";
var startTime = new Date().getTime();
var cmdIsDisplay = false;
var thisLabel = "taobao.babaFarm";
var logFilePath = files.cwd() + "/log/" + thisLabel + "/";
var SW = device.width;   // 屏幕宽
var SH = device.height;  // 屏幕高

// ---------------- 初始化 ----------------
auto.waitFor();
showCon();
console.setTitle(title);
console.setSize(SW / 2, SW / 2);
if (CONFIG.logFile || CONFIG.debug) files.createWithDirs(logFilePath);

l_log("\n\n" + title);
if (auto.service == null) { l_error("请先开启无障碍服务！"); l_exit(); }
l_info("无障碍服务已开启");
device.setMusicVolume(0);
if (!requestScreenCapture()) { l_error("请求截图权限失败"); l_exit(); }
l_log("请求截图权限成功");
try {
    if (paddle) l_log("Paddle OCR 可用");
} catch (e) {
    l_error("无 Paddle OCR，请安装 AutoX.js v7！"); l_exit();
}
l_log("屏幕分辨率 " + SW + "x" + SH);
l_log("————————————");

// ---------------- 主流程 ----------------
try {
    launchTaobao();

    var globalLastFert = -1;
    var _swC = 0;
    var _totSw = 0;  // 最后一个账号的最终肥料

    do {  // 外层账号循环：跑完一个账号后尝试切换下一个
        var startFert = -1;
        var lastFert = -1;
        var round = 0;

        // 每个账号独立的任务状态
        var triedTasks = {};
        var jumpAppTasks = {};
        var needSnapTasks = {};
        var homeTasksDone = false;
        var signInDone = false;

        // 步骤2：进入芭芭农场并读取肥料
        if (!gotoFarm()) { l_error("无法进入芭芭农场页面，结束"); break; }
        var fert0 = readFertilizer();
        if (fert0 >= 0) { l_info("当前肥料数量：" + fert0); startFert = fert0; lastFert = fert0; }
        else l_warn("未能读取肥料数量");

        // 步骤2.5：农场首页任务（右侧领取/兔子/亲密度面板/施肥循环），做一次
        doHomeTasks(fert0);

        // 步骤3+4：进入任务清单页，连续做任务。
        // 流程：点“集肥料”进清单页 → 内层循环连续做任务（每个任务后回到清单页，不退出）→
        //       本轮清单无可做任务后点X退农场首页 → 重新进清单页验证：
        //       若仍无可做任务 = 全部完成，结束；否则继续做。
        var pass = 0;
        while (pass < CONFIG.maxRounds) {
            pass++;
            round = pass;
            l_log("—— 任务清单第 " + pass + " 轮 ——");

            // 进入任务清单页
            if (!clickCollect()) { l_error("未找到\"集肥料\"按钮，结束"); break; }
            // 首次进清单页处理签到
            if (!signInDone) { doSignIn(); signInDone = true; }

            // 内层循环：连续做任务，直到本轮无可做任务
            var didAny = false;
            var guard = 0;
            while (guard++ < 60) {
                var task = pickNextTask(triedTasks, jumpAppTasks, needSnapTasks);
                if (!task) { l_info("本轮清单已无可做任务"); break; }

                var cls = classifyTask(task.name, task.btnText);
                l_log("处理任务：" + task.name + " [" + cls + "] 按钮:" + task.btnText);
                triedTasks[task.name] = (triedTasks[task.name] || 0) + 1;

                // 不认识的任务：不点进去，跳过并记录
                if (cls === "unknown") {
                    l_warn("☆不认识的任务，跳过并记录：" + task.name + "（按钮:" + task.btnText + "）");
                    needSnapTasks[task.name] = "未知任务(未点击) 按钮=" + task.btnText;
                    triedTasks[task.name] = CONFIG.taskAttemptCap;
                    continue;
                }

                // 点击任务按钮进入
                l_verbose("点击任务按钮 (" + task.btn.cx + "," + task.btn.cy + ")");
                click(task.btn.cx, task.btn.cy);
                sleep(CONFIG.pageLoadMs);
                didAny = true;

                // A1 获取稀有套装 / A3 看精彩视频：进入后等待若干秒，手势返回
                if (cls === "waitback") {
                    var wSec = /视频/.test(task.name) ? CONFIG.videoWaitSec : CONFIG.waitBackSec;
                    l_info("等待任务，进入后等 " + wSec + " 秒再手势返回：" + task.name);
                    sleep(wSec * 1000);
                    edgeBack(); sleep(1500);
                    ensureOnTaskList();
                    continue;
                }

                // A2 试玩农场火爆新游：进入后（可能弹“版本过低”框），等若干秒再点“取消”返回
                if (cls === "waitcancel") {
                    l_info("试玩游戏任务，进入后等 " + CONFIG.gameWaitSec + " 秒再点“取消”返回：" + task.name);
                    sleep(CONFIG.gameWaitSec * 1000);
                    // “取消”是 desc（非 text），优先无障碍点击，兜底手势返回
                    var cxl = descContains("取消").findOne(1000) || textContains("取消").findOne(500);
                    if (cxl) {
                        var cb = cxl.bounds();
                        l_info("点“取消”返回 (" + cb.centerX() + "," + cb.centerY() + ")");
                        if (!(cxl.clickable() && cxl.click())) click(cb.centerX(), cb.centerY());
                        sleep(1500);
                    } else {
                        // 没有“取消”按钮：快速连按两次手势返回（中间几乎无间隔）退出游戏
                        l_verbose("未找到“取消”，快速连按两次手势返回");
                        edgeBack(); sleep(150); edgeBack(); sleep(1500);
                    }
                    ensureOnTaskList();
                    continue;
                }

                // 跳出淘宝（跳转其它APP）：记录并回清单
                sleep(800);
                if (currentPackage() !== CONFIG.taobaoPackage) {
                    l_warn("★点击后跳转到其它APP(" + currentPackage() + ")，记录并跳过：" + task.name);
                    jumpAppTasks[task.name] = true;
                    ensureOnTaskList();
                    continue;
                }

                if (cls === "claim") {
                    l_info("✓ claim任务点击完成：" + task.name);
                    ensureOnTaskList();
                    continue;
                }

                if (cls === "clickgoods") {
                    handleClickGoods();
                    ensureOnTaskList();
                    continue;
                }

                // 浏览类：判断进入的页面
                var res = ocrScreen();
                if (containsKw(res, CONFIG.kwDiscover)) {
                    l_verbose("进入搜索发现页");
                    if (selectCategory()) browseInTask(task);
                } else if (cls === "browse" || cls === "click" || cls === "search") {
                    l_verbose("进入任务页（非搜索发现），按浏览处理");
                    browseInTask(task);
                } else {
                    l_warn("☆未知任务页面，需人工快照：" + task.name + "（当前activity=" + currentActivity() + "）");
                    needSnapTasks[task.name] = "activity=" + currentActivity();
                }
                ensureOnTaskList();
            }

            // 本轮清单无可做任务：点X退到农场首页
            closeTaskList();

            // 若本轮一个任务都没做，说明重进后已无任务 = 全部完成，结束
            if (!didAny) { l_info("重新进入清单后无可做任务，全部任务完成"); break; }
        }

    // 步骤8：回农场读取最终肥料并总结
    l_log("————————————");
    l_info("正在读取最终肥料数量…");
    if (gotoFarm()) {
        var endFert = readFertilizer();
        if (endFert >= 0) lastFert = endFert;
    }
    reportSummary(startFert, lastFert, round, jumpAppTasks, needSnapTasks);
    globalLastFert = lastFert;

    // 切换下一个账号。切换次数达到上限则结束
    if (_totSw > 0 && _swC >= _totSw) { l_info("所有账号已切换完毕，结束"); break; }
    if (!switchToNextAccount()) break;
    _swC++;
    if (_totSw === 0) _totSw = _swC;  // 第一次成功切换时记录总次数
} while (true);
l_info("所有账号已完成（" + (_totSw + 1) + " 个）");
l_log("所有账号任务执行完毕");
exitTaobao();
l_info("脚本正常结束");
sleep(2500);
console.hide();
} catch (err) {
    l_error("异常：" + err.message);
    l_warn(err.stack);
} finally {
    engines.stopAllAndToast && engines.stopAllAndToast();
    l_exit();
}

// ==================================================
//                    业务函数
// ==================================================

// 启动淘宝
function launchTaobao() {
    var p = currentPackage();
    if (p !== CONFIG.taobaoPackage) {
        l_verbose("当前应用：" + p + "，切换到淘宝");
        home();
        sleep(500);
        launch(CONFIG.taobaoPackage);
        sleep(CONFIG.pageLoadMs);
    }
    // 等待淘宝加载完成 / 关闭可能的开屏广告
    var n = 0;
    while (n++ < 8) {
        if (currentPackage() === CONFIG.taobaoPackage) break;
        sleep(800);
    }
    // 尝试跳过开屏广告：右上角"跳过"
    var ad = findFirst("跳过");
    if (ad) { click(ad.cx, ad.cy); sleep(1200); }
    l_info("淘宝已启动");
}

// 判断是否在芭芭农场主页面
function inFarmPage(res) {
    res = res || ocrScreen();
    // 农场页专属文字，命中任一即可（加载中途也能尽早判定）
    var feats = [CONFIG.kwCollect, CONFIG.kwFertBtn, "施肥", "超惠买", "一起种", "兑换预览", "去砍价", "可领取"];
    for (var i = 0; i < feats.length; i++) if (containsKw(res, feats[i])) return true;
    return false;
}

// 判断是否在“做任务赚肥料”任务清单页。
// 注意：清单页是覆盖在农场页上的弹窗，activity 与农场首页相同(TMSActivity)，
// 且都含“集肥料/施肥”等词，易误判。区分依据：清单页含带进度标记 (x/y) 的任务行；
// 农场首页没有这类任务行。任务数量每次不固定，故只要 >=1 行带进度标记即判为清单页。
function inTaskListPage(res) {
    res = res || ocrScreen();
    var rows = 0;
    for (var i = 0; i < res.length; i++) {
        if (TASK_PROGRESS_RE.test(res[i].text)) rows++;
    }
    // 兼容：也接受出现“去完成/去领取”按钮 + 进度行的情况
    return rows >= 1;
}

// 做完一个任务返回后，确保停留在“任务清单页”而不是退回农场首页/淘宝首页。
// 返回 true=已在清单页；false=无法回到清单页（可能已无任务或异常）。
// 策略：最多尝试若干次，每次判断当前页——已在清单页则成功；在农场首页则点“集肥料”重进；
//       其它页（浏览页/详情页等）则手势返回一步。
function ensureOnTaskList() {
    for (var i = 0; i < 7; i++) {
        var res = ocrScreen();
        if (inTaskListPage(res)) return true;
        // 离开了淘宝（jump任务/游戏）：拉起淘宝
        if (currentPackage() !== CONFIG.taobaoPackage) {
            l_verbose("ensureOnTaskList：已离开淘宝，重新拉起");
            launch(CONFIG.taobaoPackage); sleep(CONFIG.pageLoadMs); continue;
        }
        if (inFarmPage(res)) {
            // 落到农场首页：重新点“集肥料”进清单页
            l_verbose("ensureOnTaskList：当前在农场首页，重新点集肥料进清单页");
            if (clickCollect()) { sleep(CONFIG.pageLoadMs); continue; }
            return false;
        }
        if (inHomePage(res)) {
            // 落到淘宝首页：先进农场，再点集肥料
            l_verbose("ensureOnTaskList：当前在淘宝首页，重新进农场");
            if (gotoFarm()) { clickCollect(); sleep(CONFIG.pageLoadMs); continue; }
            return false;
        }
        // 其它页面（浏览/详情/搜索发现等）：返回一步再判断
        l_verbose("ensureOnTaskList：非清单页，手势返回一步");
        edgeBack();
        sleep(1500);
    }
    l_warn("ensureOnTaskList：多次尝试后仍未回到任务清单页");
    return false;
}

// 点击任务清单页右上角的“关闭”(X)，退回到农场首页。成功返回 true。
function closeTaskList() {
    var node = text("关闭").findOne(800);
    if (node) {
        var b = node.bounds();
        // 关闭按钮在页面右上角区域
        if (b.centerY() < SH * 0.5) {
            l_verbose("点任务清单“关闭”退出到农场首页 (" + b.centerX() + "," + b.centerY() + ")");
            if (!(node.clickable() && node.click())) click(b.centerX(), b.centerY());
            sleep(CONFIG.pageLoadMs);
            return true;
        }
    }
    // 兜底：手势返回
    l_verbose("未找到“关闭”，手势返回退出清单页");
    edgeBack();
    sleep(1500);
    return true;
}

// 判断是否在淘宝首页（存在芭芭农场入口 或 底部导航）
function inHomePage(res) {
    res = res || ocrScreen();
    // 先排除：若在农场页（含施肥/集肥料等农场专属特征），不算首页
    if (inFarmPage(res)) return false;
    // 无障碍：首页金刚位/底部导航特征
    if (desc(CONFIG.kwFarmTitle).exists() || descContains("我的淘宝").exists()) return true;
    if (containsKw(res, CONFIG.kwFarmTitle)) return true;
    // 底部导航特征（OCR 兜底）
    var hits = 0;
    var feats = ["首页", "购物车", "我的淘宝", "消息", "视频"];
    for (var i = 0; i < feats.length; i++) if (containsKw(res, feats[i])) hits++;
    return hits >= 2;
}

// 定位并点击首页芭芭农场入口，成功返回 true
// 入口是 desc="芭芭农场" 的控件，同位置有可点/不可点两个重叠节点；用无障碍 node.click() 绕过触摸拦截
function clickFarmEntry() {
    l_verbose(">> 进入 clickFarmEntry");

    // 先等首页金刚位加载出"芭芭农场"节点（从其它APP返回时首页可能还没渲染完）
    desc(CONFIG.kwFarmTitle).findOne(3000);

    // 1) 遍历所有 desc="芭芭农场" 节点，优先点其中 clickable 的那个
    var nodes = desc(CONFIG.kwFarmTitle).find();
    l_verbose("desc(芭芭农场) 命中 " + (nodes ? nodes.length : 0) + " 个节点");
    var descNode = null;
    for (var i = 0; nodes && i < nodes.length; i++) {
        var nb = nodes[i].bounds();
        l_verbose("  节点[" + i + "] clk=" + nodes[i].clickable() + " box=(" + nb.left + "," + nb.top + "," + nb.right + "," + nb.bottom + ")");
        if (!descNode) descNode = nodes[i];
        if (nodes[i].clickable()) {
            var r = nodes[i].click();
            l_verbose("方式1 clickable desc节点.click()=" + r);
            if (r) return true;
        }
    }

    // 2) 拿到坐标，遍历所有可点击节点找覆盖该点、面积最小的并 click
    if (descNode) {
        var b0 = descNode.bounds();
        var tx = b0.centerX(), ty = b0.centerY();

        // 沿祖先链找可点击节点
        var target = descNode, guard = 0;
        while (target && guard++ < 8) {
            if (target.clickable()) {
                var r2 = target.click();
                l_verbose("方式2 祖先/自身click(第" + guard + "层)=" + r2);
                if (r2) return true;
            }
            target = target.parent();
        }

        // 遍历全部 clickable 节点，找覆盖 (tx,ty) 且面积最小者
        var all = clickable(true).find();
        var best = null, bestArea = Infinity;
        for (var k = 0; all && k < all.length; k++) {
            var bb = all[k].bounds();
            if (tx >= bb.left && tx <= bb.right && ty >= bb.top && ty <= bb.bottom) {
                var area = bb.width() * bb.height();
                if (area < bestArea) { best = all[k]; bestArea = area; }
            }
        }
        if (best) {
            var r3 = best.click();
            var bbb = best.bounds();
            l_verbose("方式3 覆盖点clickable.click()=" + r3 + " (" + bbb.width() + "x" + bbb.height() + ")");
            if (r3) return true;
        } else {
            l_verbose("方式3 未找到覆盖该点的可点击节点");
        }

        // 4) 坐标兜底
        l_verbose("方式4 坐标press (" + tx + "," + ty + ")");
        press(tx, ty, 80);
        return true;
    }

    // 未找到节点：OCR / 兜底坐标
    l_verbose("未找到 desc/text 节点，尝试 OCR");
    var entry = findFirst(CONFIG.kwFarmTitle);
    if (entry) { l_verbose("OCR press (" + entry.cx + "," + entry.cy + ")"); press(entry.cx, entry.cy, 80); return true; }
    var fx = Math.round(SW * CONFIG.farmEntryFallback.x);
    var fy = Math.round(SH * CONFIG.farmEntryFallback.y);
    l_warn("兜底坐标 press (" + fx + "," + fy + ")");
    press(fx, fy, 80);
    return true;
}

// 从当前位置进入芭芭农场页面
function gotoFarm() {
    var res = ocrScreen();
    if (inFarmPage(res)) { l_verbose("已在芭芭农场页面"); return true; }

    // 先确保回到淘宝首页
    var tries = 0;
    while (tries++ < 6 && !inHomePage(res)) {
        l_verbose("非首页，尝试返回首页(第" + tries + "次)");
        if (currentPackage() !== CONFIG.taobaoPackage) launch(CONFIG.taobaoPackage);
        edgeBack();
        sleep(1200);
        res = ocrScreen();
        if (inFarmPage(res)) return true;
    }
    l_verbose("确认在首页(inHomePage=" + inHomePage(res) + ")，准备点击入口");

    // 在首页点击"芭芭农场"入口（小程序首次加载较慢，最多点两次、每次等 15 秒）
    for (var attempt = 1; attempt <= 2; attempt++) {
        clickFarmEntry();
        sleep(CONFIG.pageLoadMs);
        if (waitFor(function (r) { return inFarmPage(r); }, CONFIG.farmLoadMs)) return true;
        l_warn("第 " + attempt + " 次进入农场超时" + (attempt < 2 ? "，重启淘宝后重试…" : ""));
        // 超时多因从其它APP返回后首页状态异常：重启淘宝，回到干净首页再试
        if (attempt < 2) {
            restartTaobao();
            res = ocrScreen();
        }
    }
    return false;
}

// 彻底重启淘宝：结束进程后重新打开，等待回到首页
function restartTaobao() {
    l_verbose("重启淘宝…");
    try {
        home();
        sleep(500);
        // 结束淘宝进程（app.openAppSetting 太重，这里用 shell 强停；无 root 时 forceStop 可能无效，退化为重新 launch）
        shell("am force-stop " + CONFIG.taobaoPackage, false);
        sleep(1500);
    } catch (e) {
        l_verbose("force-stop 失败：" + e.message);
    }
    launch(CONFIG.taobaoPackage);
    sleep(CONFIG.pageLoadMs);
    var ad = findFirst("跳过");
    if (ad) { click(ad.cx, ad.cy); sleep(1200); }
    // 重启后做一次手势返回（关闭可能残留的活动页/弹层，回到干净首页）
    edgeBack();
    sleep(1300);
    // 等首页金刚位出现
    waitFor(function (r) { return inHomePage(r); }, 8000);
}

// 从"施肥"按钮读取肥料数量
function readFertilizer() {
    var res = ocrScreen();
    // 优先：含"可施肥"的那条（形如 "施肥 肥料41099 可施肥82次"）
    var best = null;
    for (var i = 0; i < res.length; i++) {
        if (res[i].text.indexOf(CONFIG.kwFertBtn) > -1 && res[i].text.indexOf("肥料") > -1) {
            best = res[i]; break;
        }
    }
    // 次选：任意含"肥料"且后接数字的文本
    if (!best) {
        for (var j = 0; j < res.length; j++) {
            if (/肥料[^\d]*\d{2,}/.test(res[j].text)) { best = res[j]; break; }
        }
    }
    if (!best) return -1;
    var m = best.text.match(/肥料[^\d]*(\d+)/);
    if (m) {
        l_verbose("施肥按钮文本：" + best.text);
        return parseInt(m[1], 10);
    }
    return -1;
}

// ==================================================
//            芭芭农场首页任务（进农场后先做）
// ==================================================

// 执行农场首页任务：先做“右侧肥料领取”（任务3），再做“施肥领取循环”（任务2）
// 先做任务3：此时右侧“xxxx肥料点击领取”已就绪，且能避开施肥过程中弹出的“立即领取”提示干扰
function doHomeTasks(fert) {
    l_log("检查芭芭农场首页任务…");
    // 农场首页随时可能弹出弹窗，每个首页任务前都先清一遍弹窗，避免遮挡入口/提示导致误判
    handleFertPopup();
    homeCollectRedbag();
    handleFertPopup();
    homeCollectRabbit();
    handleFertPopup();
    doIntimacyPanel();
    handleFertPopup();
    // C2：肥料总量 < 阈值时不施肥（省着用），否则执行施肥循环
    if (typeof fert === "number" && fert >= 0 && fert < CONFIG.fertMinKeep) {
        l_info("当前肥料 " + fert + " < " + CONFIG.fertMinKeep + "，取消首页施肥任务");
    } else {
        homeFertilizeLoop();
    }
}

// 首页任务：亲密度面板。农场首页顶部有“亲密度”入口，点它进入面板，
// 面板里可能有若干“立即领取”，全部点掉，最后点“关闭”退出。
// 注意：旁边的数值(如150)会变动，不能作特征；直接点“亲密度”文字即可进面板。
function doIntimacyPanel() {
    // 入口：直接点“亲密度”这三个字（快照实测在顶部 y≈361 x≈991）
    var tx = -1, ty = -1;
    var an = textContains("亲密度").findOne(600);
    if (an) {
        var ab = an.bounds();
        tx = ab.centerX();
        ty = ab.centerY();
    } else {
        // OCR 兜底找“亲密度”文字（排除“亲密度面板点这里哦”那种长提示）
        var r0 = ocrScreen();
        for (var i = 0; i < r0.length; i++) {
            if (r0[i].text.indexOf("亲密度") > -1 && r0[i].text.length <= 5) { tx = r0[i].cx; ty = r0[i].cy; break; }
        }
    }
    if (tx < 0) { l_verbose("亲密度面板：未找到“亲密度”入口，跳过（不做任何返回操作）"); return; }
    l_info("亲密度面板：点“亲密度” (" + tx + "," + ty + ")");
    click(tx, ty);
    sleep(CONFIG.pageLoadMs);
    // 确认确实进入了面板（出现“立即领取/已领/合种亲密度”等），否则不做后续、也不 edgeBack
    if (!textContains("立即领取").exists() && !textContains("已领").exists() && !textContains("合种亲密度").exists()) {
        l_verbose("亲密度面板：点击后未检测到面板内容，可能未打开，跳过");
        return;
    }

    // 面板内点掉奖品区的所有“立即领取”。
    // 注意：面板顶部“合种亲密度”行也有一个“立即领取”(约 y=1123)，点它会跳转、导致退出面板，
    // 必须排除；真正要领的奖品在中部一排（快照实测 y≈1636，屏高约 0.51）。
    // 领取个数 0~3 不固定；点后该项变“已领xx”。用已点坐标去重，逐个领。
    var claimed = 0;
    var clickedX = {};   // 已点过的奖品列 x（四舍五入到 50px），避免重复
    for (var loop = 0; loop < 8; loop++) {
        var nodes = textContains("立即领取").find();
        if (!nodes || nodes.size() === 0) break;
        var target = null;
        for (var i = 0; i < nodes.size(); i++) {
            var b = nodes.get(i).bounds();
            var cy = b.centerY(), cx = b.centerX();
            if (cy < SH * 0.45 || cy > SH * 0.62) continue;   // 只领中部奖品区，排除顶部“合种亲密度”那个
            var key = Math.round(cx / 50);
            if (clickedX[key]) continue;
            target = { node: nodes.get(i), cx: cx, cy: cy, key: key };
            break;
        }
        if (!target) break;   // 奖品区没有未点的“立即领取”了
        clickedX[target.key] = true;
        l_info("亲密度面板：点“立即领取” (" + target.cx + "," + target.cy + ")");
        if (!(target.node.clickable() && target.node.click())) click(target.cx, target.cy);
        claimed++;
        sleep(1500);
    }
    l_info("亲密度面板：共领取 " + claimed + " 个奖励，关闭面板");
    // 关闭面板：点“关闭”(X)。面板的关闭按钮在上半屏，避免误点其它“关闭”。
    var closed = false;
    var cnodes = textContains("关闭").find();
    if (cnodes) {
        for (var c = 0; c < cnodes.size(); c++) {
            var cb = cnodes.get(c).bounds();
            if (cb.centerY() > SH * 0.6) continue;   // 只点上半屏的关闭（面板X）
            l_verbose("亲密度面板：点“关闭”退出 (" + cb.centerX() + "," + cb.centerY() + ")");
            if (!(cnodes.get(c).clickable() && cnodes.get(c).click())) click(cb.centerX(), cb.centerY());
            closed = true;
            break;
        }
    }
    if (!closed) { l_verbose("亲密度面板：未找到“关闭”，手势返回"); edgeBack(); }
    sleep(1500);
}

// 做任务页顶部“签到日历”的签到：按钮为“去签到”则点击（点后当天变“已完成”，无需其它操作）；
// 已是“已完成”则跳过。该按钮无 (x/y) 进度标记，pickNextTask 扫不到，故单独用无障碍处理。
function doSignIn() {
    var go = text("去签到").findOne(800);
    if (go) {
        var b = go.bounds();
        l_info("签到：点击“去签到” (" + b.centerX() + "," + b.centerY() + ")");
        if (!(go.clickable() && go.click())) click(b.centerX(), b.centerY());
        sleep(1500);
        return;
    }
    // 无障碍没读到，用 OCR 兜底（右侧区域出现“去签到”）
    var res = ocrScreen();
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r.text.indexOf("去签到") > -1 && r.cx > SW * 0.6) {
            l_info("签到：点击“去签到”(OCR) (" + r.cx + "," + r.cy + ")");
            click(r.cx, r.cy);
            sleep(1500);
            return;
        }
    }
    l_verbose("签到：未发现“去签到”按钮（可能已完成或不在本页）");
}

// 任务2：选中“每次施肥5次”，反复点“施肥”，出现中央“xxx肥料领取”就领取，
// 领取后变“再施肥xx次可领”，继续循环，直到中央领取提示彻底消失。
function homeFertilizeLoop() {
    var res = ocrScreen();
    // 1) 开头不选“每次施肥5次”：先用默认(1次)试探是否有肥料可领，避免白白多施肥。
    //    只在出现“再施肥xx次可领”（正式冲里程碑）时才选中5次。
    //    这里仅检查页面是否有“每次施肥”选项，没有则说明不在农场首页，跳过。
    var hasFertOption = false;
    if (findFiveNode()) hasFertOption = true;
    else { for (var q = 0; q < res.length; q++) if (res[q].text.indexOf("每次施肥") > -1) { hasFertOption = true; break; } }
    if (!hasFertOption) {
        l_verbose("未找到“每次施肥”选项，跳过首页施肥任务");
        return;
    }

    // 2) 施肥 + 领取 循环（只在“再施肥xx次可领”时施肥，无则结束）
    var loop = 0;
    var stuckPopup = 0;  // 连续多少次遇到关不掉的未知弹窗（防止空转）
    while (loop++ < CONFIG.fertLoopMax) {
        // 施肥过程中可能弹出各种弹窗（上新季/肥料翻倍/果树升级/奖励领取等），先处理掉再继续
        if (handleFertPopup()) { stuckPopup = 0; continue; }

        // 先看中央是否出现可“领取”（施肥满了）：无障碍
        if (tryClaimCenter()) { stuckPopup = 0; continue; }

        res = ocrScreen();

        // 施肥按钮被未知弹窗遮挡（无“施肥”可见）：有X点X，没X手势返回，记录 log
        if (unknownPopupBlocking()) {
            if (++stuckPopup > 3) { l_warn("未知弹窗连续多次无法关闭，结束施肥循环"); break; }
            l_warn("检测到未知弹窗遮挡施肥页，尝试关闭（第" + stuckPopup + "次）");
            if (!handleFertPopup()) {
                l_warn("未知弹窗无可点关闭项，手势返回（已记录）");
                edgeBack();
                sleep(1500);
            }
            continue;
        }
        stuckPopup = 0;

        // 中央若显示“再施肥xx次可领”，说明任务还在，继续施肥
        var canStillEarn = false;
        for (var k = 0; k < res.length; k++) {
            if (/再施肥.*可领|再施肥.*次/.test(res[k].text)) { canStillEarn = true; break; }
        }

        // 找“施肥”按钮
        var fertBtn = null;
        for (var j = 0; j < res.length; j++) {
            if (res[j].text.indexOf(CONFIG.kwFertBtn) > -1 || /^施肥/.test(res[j].text)) { fertBtn = res[j]; break; }
        }
        if (!fertBtn) {
            l_verbose("未找到施肥按钮，结束施肥循环");
            break;
        }
        // C1：取消试探施肥。只有出现“再施肥xx次可领”（能领里程碑）时才施肥；否则不施肥、结束循环。
        if (!canStillEarn) {
            // 弹窗随时可能弹出并遮挡“再施肥可领”提示，导致误判为无可领。
            // 结束前再查一次弹窗：若有则处理掉、重新循环（这次能读到被遮挡的提示）。
            if (handleFertPopup()) { stuckPopup = 0; continue; }
            l_info("无“再施肥可领”提示，不施肥，结束施肥循环");
            break;
        }
        // 冲里程碑：选中“每次施肥5次”加速
        ensureFiveSelected();
        l_verbose("点击施肥 (" + fertBtn.cx + "," + fertBtn.cy + ") 再施肥可领(5次)");
        click(fertBtn.cx, fertBtn.cy);
        sleep(1500);

        // 施肥后“领取”按钮可能出现较慢，用无障碍快速轮询等待（不走慢速 OCR）
        for (var w = 0; w < 3; w++) {
            if (tryClaimCenter()) break;
            sleep(600);
        }
    }
}

// 处理芭芭农场首页施肥过程中弹出的各种弹窗。识别到并处理了返回 true，无弹窗返回 false。
// 已知 6 种（按优先级判断，因为部分弹窗同一位置既有诱导按钮又有关闭）：
//   1 夏季农场上新季        → 点“关闭”
//   2 恭喜获得肥料翻倍      → 点“逛精选商品”，上划浏览 popupBrowseSec 秒，返回农场
//   3 恭喜果树升级啦        → 点“关闭”（不点“继续施肥”）
//   4 有奖励可领取哦        → 点“立即领取”
//   5 昨日施肥奖励可领取    → 点“立即领取”
//   6 明日7点后记得来领     → 点“关闭”
//   其他未知弹窗：有“关闭/我知道了/X”就点，没有则手势返回；均记录 log。
function handleFertPopup() {
    // 弹窗2：恭喜获得肥料翻倍 —— 必须在“立即领取”之前判断（该弹窗同位置可能也含“立即领取”字样）
    if (textContains("肥料翻倍").exists() || textContains("逛精选商品").exists()) {
        l_info("弹窗[恭喜获得肥料翻倍]：点“逛精选商品”并浏览 " + CONFIG.popupBrowseSec + " 秒");
        var hit = clickAccByText("逛精选商品", 1200);
        if (!hit) { l_warn("弹窗[肥料翻倍]未点到“逛精选商品”"); return false; }
        sleep(CONFIG.pageLoadMs);
        var begin = new Date().getTime();
        while (new Date().getTime() - begin < CONFIG.popupBrowseSec * 1000) {
            if (currentPackage() !== CONFIG.taobaoPackage) break;
            swipe(SW / 2, SH * 0.75, SW / 2, SH * 0.35, 500);
            sleep(3000);
        }
        // 返回农场首页（浏览页可能需一~两次返回）
        for (var r = 0; r < 3 && !inFarmPage(); r++) { edgeBack(); sleep(1500); }
        l_verbose("弹窗[肥料翻倍]处理完成，已返回农场");
        return true;
    }
    // 弹窗4/5：有奖励可领取哦 / 昨日施肥奖励可领取 —— 点“立即领取”
    if (textContains("立即领取").exists()) {
        var t = clickAccByText("立即领取", 1200);
        l_info("弹窗[奖励可领取]：点“立即领取”" + (t ? "" : "(未命中)"));
        sleep(1500);
        return true;
    }
    // 弹窗“昨日施肥奖励待领取，记得来！”—— 点“提醒我来领肥料”（无障碍树里无“关闭”）
    if (textContains("提醒我来领肥料").exists()) {
        var t = clickAccByText("提醒我来领肥料", 1200);
        l_info("弹窗[昨日施肥奖励]：点“提醒我来领肥料”" + (t ? "" : "(未命中)"));
        sleep(1500);
        return true;
    }
    // 弹窗1/3/6 及兜底：有“关闭”按钮就点
    if (textContains("关闭").exists()) {
        clickAccByText("关闭", 1200);
        l_info("弹窗：点“关闭”关掉");
        sleep(1200);
        return true;
    }
    // 兜底：其他带常见关闭字样的未知弹窗
    var closeKw = ["我知道了", "知道了", "我知道啦", "残忍拒绝", "跳过"];
    for (var i = 0; i < closeKw.length; i++) {
        if (textContains(closeKw[i]).exists()) {
            clickAccByText(closeKw[i], 1000);
            l_warn("未知弹窗：点“" + closeKw[i] + "”关掉（已记录）");
            sleep(1200);
            return true;
        }
    }
    return false;
}

// 检测是否存在“未知弹窗”：农场首页此时看不到“施肥”按钮，多半被弹窗遮挡。
// 用于“没有X的未知弹窗手势返回”兜底。
function unknownPopupBlocking() {
    // 施肥按钮可见则没有遮挡
    if (textContains("每次施肥").exists()) return false;
    var res = ocrScreen();
    for (var i = 0; i < res.length; i++) {
        if (res[i].text.indexOf("每次施肥") > -1 || /^施肥/.test(res[i].text)) return false;
    }
    return true;
}

// 无障碍读取“每次施肥”节点，返回 {node, text, cx, cy} 或 null
function findFiveNode() {
    var n = textContains("每次施肥").findOne(600);
    if (!n) return null;
    var b = n.bounds();
    return { node: n, text: n.text() || "", cx: b.centerX(), cy: b.centerY() };
}

// 确保“每次施肥5次”已选中（领取后会重置为未选择）。无障碍优先点击，并回读确认真的选中，未成功则重试。
// 返回 "ok"（已选中）/ "notfound"（页面没有该选项）/ "fail"（点了但没选中）
function ensureFiveSelected() {
    for (var attempt = 0; attempt < 3; attempt++) {
        var f = findFiveNode();
        if (!f) {
            // 无障碍没读到，用 OCR 兜底找一次
            var res = ocrScreen();
            for (var i = 0; i < res.length; i++) {
                if (res[i].text.indexOf("每次施肥") > -1) { f = { node: null, text: res[i].text, cx: res[i].cx, cy: res[i].cy }; break; }
            }
            if (!f) return "notfound";
        }
        // 已选中：文本含“已选择”，或含“选择”但不含“未选择”
        if (f.text.indexOf("未选择") < 0) {
            if (attempt > 0) l_verbose("“每次施肥5次”已选中：" + f.text);
            return "ok";
        }
        // 未选中：点击选中（无障碍优先，坐标兜底）
        l_verbose("选中“每次施肥5次”（第" + (attempt + 1) + "次） (" + f.cx + "," + f.cy + ")：" + f.text);
        var clicked = false;
        if (f.node) {
            var cur = f.node, g = 0;
            while (cur && g++ < 5) {
                if (cur.clickable() && cur.click()) { clicked = true; break; }
                cur = cur.parent();
            }
        }
        if (!clicked) click(f.cx, f.cy);
        sleep(1000);
    }
    l_verbose("“每次施肥5次”多次点击后仍未选中");
    return "fail";
}

// 确保“每次施肥5次”未选中（试探施肥时用，避免一次消耗5倍肥料）。
// 若当前已选中（文本不含“未选择”），点一下取消；回读确认。返回 "ok"/"notfound"。
function ensureFiveDeselected() {
    for (var attempt = 0; attempt < 3; attempt++) {
        var f = findFiveNode();
        if (!f) {
            var res = ocrScreen();
            for (var i = 0; i < res.length; i++) {
                if (res[i].text.indexOf("每次施肥") > -1) { f = { node: null, text: res[i].text, cx: res[i].cx, cy: res[i].cy }; break; }
            }
            if (!f) return "notfound";
        }
        // 已是未选中状态
        if (f.text.indexOf("未选择") > -1) {
            if (attempt > 0) l_verbose("“每次施肥5次”已取消选中：" + f.text);
            return "ok";
        }
        // 当前是已选中：点一下取消
        l_verbose("取消“每次施肥5次”（第" + (attempt + 1) + "次） (" + f.cx + "," + f.cy + ")：" + f.text);
        var clicked = false;
        if (f.node) {
            var cur = f.node, g = 0;
            while (cur && g++ < 5) {
                if (cur.clickable() && cur.click()) { clicked = true; break; }
                cur = cur.parent();
            }
        }
        if (!clicked) click(f.cx, f.cy);
        sleep(1000);
    }
    l_verbose("“每次施肥5次”多次点击后仍未取消选中");
    return "fail";
}

// 尝试点击中央“领取”按钮：纯无障碍（快，出现即可读到）。点到返回 true。
function tryClaimCenter() {
    var a = findHomeFertClaimAcc();
    if (a) {
        l_info("首页施肥领取（无障碍） (" + a.cx + "," + a.cy + ")：" + a.text);
        if (!(a.node.clickable() && a.node.click())) click(a.cx, a.cy);
        sleep(1800);
        return true;
    }
    return false;
}

// 在中央区域（非最右侧）用 OCR 查找可点击的“xxx肥料领取”提示
// 中央领取：cx 在屏宽 0.30~0.75 之间，文本含“领取”但不含“明日/点击领取(右侧样式)”
function findHomeFertClaim(res) {
    res = res || ocrScreen();
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r.cx < SW * 0.30 || r.cx > SW * 0.75) continue;   // 只看中央
        if (r.cy > SH * 0.75) continue;                        // 排除底部导航区
        if (r.text.indexOf("明日") > -1) continue;             // 已领过
        // 中央领取文案：形如 “icon 100 肥料 领取”“xxx肥料领取”
        if (r.text.indexOf("领取") > -1 && r.text.indexOf("肥料") > -1) return r;
    }
    return null;
}

// 无障碍版：查找中央“icon xxx 肥料 领取”节点（比 OCR 更快更准，出现即可读到）
// 排除右侧“点击领取”徽章、“明日可领”、兔兔“可领取”
function findHomeFertClaimAcc() {
    var nodes = textContains("领取").find();
    if (!nodes) return null;
    for (var i = 0; i < nodes.size(); i++) {
        var node = nodes.get(i);
        var t = node.text() || "";
        if (t.indexOf("明日") > -1) continue;       // 已领
        if (t.indexOf("点击领取") > -1) continue;    // 右侧徽章(任务3)
        if (t.indexOf("立即领取") > -1) continue;    // 弹窗(待人工确认，不在此处理)
        if (t.indexOf("兔兔") > -1) continue;        // 兔兔挖肥料
        if (t.indexOf("可领取") > -1) continue;      // 兔兔“可领取”
        var b = node.bounds();
        var cx = b.centerX(), cy = b.centerY();
        if (cx < SW * 0.30 || cx > SW * 0.75) continue; // 只看中央
        if (cy > SH * 0.75) continue;                    // 排除底部导航
        return { node: node, text: t, cx: cx, cy: cy };
    }
    return null;
}

// 无障碍：找到文本含 kw 的节点并点击（优先 node.click()，失败退到可点击祖先，再退到坐标）
// 返回命中的节点文本，未命中返回 null
function clickAccByText(kw, timeout) {
    var node = textContains(kw).findOne(timeout || 1000);
    if (!node) return null;
    var b = node.bounds();
    var t = node.text();
    l_verbose("无障碍命中「" + kw + "」：" + t + " (" + b.centerX() + "," + b.centerY() + ")");
    if (node.clickable() && node.click()) return t;
    var cur = node, g = 0;
    while (cur && g++ < 5) {
        if (cur.clickable() && cur.click()) return t;
        cur = cur.parent();
    }
    click(b.centerX(), b.centerY());
    return t;
}

// 任务3：右侧下方“肥xxx，点击领取”（施肥按钮右上方的圆形徽章）-> 点击领取；显示“明日7点可领”则不点
// 关键：该徽章文字美化过，paddle/tesseract 都识别为乱码，OCR 不可靠；但无障碍树里文本完整
// （形如“500，肥料，点击领取”/“12000，肥料，明日7点可领”），故用无障碍 textContains 定位，OCR 仅兜底。
function homeCollectRedbag() {
    // 已领取：无障碍里出现“明日x点可领”
    if (textContains("明日").exists() && !textContains("点击领取").exists()) {
        l_verbose("右侧肥料已领取（明日可领），不点击");
        return;
    }
    // 优先无障碍：点击含“点击领取”的徽章
    var hit = clickAccByText("点击领取", 1200);
    if (hit) {
        l_info("首页右侧肥料领取（无障碍）：" + hit);
        sleep(1800);
        if (textContains("明日").exists()) l_verbose("右侧肥料领取成功，已变为“明日可领”");
        return;
    }
    // 兜底：OCR（右侧区域含“点击领取/领取”）
    var res = ocrScreen();
    for (var g = 0; g < res.length; g++) {
        var rg = res[g];
        if (rg.cx < SW * 0.70 || rg.cy > SH * 0.72) continue;
        if (rg.text.indexOf("明日") > -1 || /\d+点可领/.test(rg.text)) {
            l_verbose("右侧肥料已领取（" + rg.text + "），不点击");
            return;
        }
    }
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r.cx < SW * 0.70 || r.cy > SH * 0.72) continue;
        if (r.text.indexOf("点击领取") > -1 || (r.text.indexOf("领取") > -1 && r.text.indexOf("兔兔") < 0)) {
            l_info("首页右侧肥料领取（OCR兜底） (" + r.cx + "," + r.cy + ")：" + r.text);
            click(r.cx, r.cy);
            sleep(1800);
            return;
        }
    }
    l_verbose("未发现右侧可领取肥料");
}

// 任务4：首页左侧“兔兔挖肥料”小兔子，下方数字（如 5.00）即可领肥料数。可领时无障碍文本形如
// “兔兔挖肥料，5肥料，可领取”，点一下收获；未就绪时文本不含“可领取”（如“倒计时/xx后可领”），不点。
function homeCollectRabbit() {
    var node = textContains("兔兔挖肥料").findOne(1000);
    if (node) {
        var t = node.text() || "";
        if (t.indexOf("可领取") < 0) { l_verbose("兔兔挖肥料未到可领取（" + t + "），不点击"); return; }
        var b = node.bounds();
        l_info("兔兔挖肥料收获（无障碍）：" + t + " (" + b.centerX() + "," + b.centerY() + ")");
        if (!(node.clickable() && node.click())) {
            var cur = node, g = 0, done = false;
            while (cur && g++ < 5) { if (cur.clickable() && cur.click()) { done = true; break; } cur = cur.parent(); }
            if (!done) click(b.centerX(), b.centerY());
        }
        sleep(1800);
        return;
    }
    // 兜底：OCR 在左侧区域找“兔兔...可领取”
    var res = ocrScreen();
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r.cx > SW * 0.4 || r.cy > SH * 0.72) continue;   // 只看左侧、非底部
        if (r.text.indexOf("兔兔") > -1 && r.text.indexOf("可领取") > -1) {
            l_info("兔兔挖肥料收获（OCR兜底） (" + r.cx + "," + r.cy + ")：" + r.text);
            click(r.cx, r.cy);
            sleep(1800);
            return;
        }
    }
    l_verbose("兔兔挖肥料未到可领取或不在本页，不点击");
}

// 点击"集肥料"
function clickCollect() {
    var el = findFirst(CONFIG.kwCollect);
    if (!el) {
        // 重新识别一次
        sleep(1000);
        el = findFirst(CONFIG.kwCollect);
    }
    if (!el) return false;
    l_verbose("点击集肥料 (" + el.cx + "," + el.cy + ")");
    click(el.cx, el.cy);
    sleep(CONFIG.pageLoadMs);
    // 等待做任务页出现"搜一搜你喜欢的商品"或任务列表
    waitFor(function (r) {
        return containsKw(r, CONFIG.kwSearchTask) || containsKw(r, CONFIG.kwGoDo) || containsKw(r, CONFIG.kwDone);
    }, 6000);
    return true;
}

// 去掉进度标记，得到干净任务名
function cleanTaskName(text) {
    return text.replace(TASK_PROGRESS_RE, "").replace(/\s+/g, "").trim();
}

// 扫描做任务页，挑选下一个"可做且未跳过"的任务
// 返回 {name, title, progress:[n,m], btnText, btn:{cx,cy}, reqText} 或 null
function pickNextTask(triedTasks, jumpAppTasks, needSnapTasks) {
    var skipLogged = {};   // 本次调用内已打印过跳过日志的任务名，避免重复刷屏
    var prevSig = null;    // 上一屏任务名集合签名，用于检测是否已滑到底
    var sameCount = 0;
    for (var scroll = 0; scroll <= CONFIG.taskScrollMax; scroll++) {
        var res = ocrScreen();
        // 本屏所有任务名，用于到底检测
        var sigNames = [];
        // 收集当前屏内的任务标题行
        for (var i = 0; i < res.length; i++) {
            var r = res[i];
            var m = r.text.match(TASK_PROGRESS_RE);
            if (!m) continue;
            var name = cleanTaskName(r.text);
            if (!name || name.length < 3) continue;
            if (BTN_ONLY_RE.test(name)) continue;           // 纯按钮文字误当任务名，忽略
            sigNames.push(name);

            // 优先处理"领取奖励"：某些任务完成后进度变(1/1)，但右侧按钮变成"领取奖励"，
            // 需再点一下才真正到账（如"品牌x农场狂补周"）。放在"已完成"跳过之前，边滚动边点。
            var rewardBtn = findRowRight(res, r.cy, ["领取奖励"]);
            if (rewardBtn && /领取奖励/.test(rewardBtn.text)) {
                l_info("领取任务奖励：点击\"领取奖励\" (" + rewardBtn.cx + "," + rewardBtn.cy + ")：" + name);
                click(rewardBtn.cx, rewardBtn.cy);
                sleep(1500);
                continue;   // 领完继续扫描（本屏 res 已旧，不会重复点）
            }

            var n = parseInt(m[1], 10), total = parseInt(m[2], 10);
            if (n >= total) continue;                       // 该任务已完成
            if (jumpAppTasks[name]) continue;               // 已知跳转APP，跳过
            if (needSnapTasks[name]) continue;              // 已记录待快照，跳过
            if ((triedTasks[name] || 0) >= CONFIG.taskAttemptCap) continue; // 尝试过多
            if (matchAny(name, CONFIG.skipKeywords) || matchAny(name, CONFIG.jumpKeywords)) { // 社交/付费/跳转其它APP类，直接跳过
                if (!skipLogged[name]) { l_verbose("跳过任务(黑名单)：" + name); skipLogged[name] = true; }
                continue;
            }

            // 找同一行右侧按钮
            var btn = findRowRight(res, r.cy, ["去完成", "去领取", "去答题", "去砍价", "去签到", "去开启", "去逛逛", "去看看", "领取奖励", "领取"]);
            if (!btn) continue;
            if (btn.text.indexOf(CONFIG.kwDone) > -1) continue; // 已完成
            if (JUMP_BTN_RE.test(btn.text)) {               // "去开启"=装桌面组件，必跳出淘宝，跳过
                l_verbose("跳过任务(按钮会跳出淘宝)：" + name + " / " + btn.text);
                continue;
            }

            // 需求说明：任务标题下方约一行内、偏左的文字（如"浏览15秒得""下单得2万肥料"）
            // 收集标题下方 0.055 屏高内、左半区的所有文字，拼起来判断（OCR 可能拆成多段）
            var reqText = "";
            var reqParts = [];
            for (var k = 0; k < res.length; k++) {
                var rr = res[k];
                if (rr.cy > r.cy + 20 && rr.cy < r.cy + SH * 0.055 && rr.cx < SW * 0.62) {
                    reqParts.push({ cy: rr.cy, cx: rr.cx, text: rr.text });
                }
            }
            reqParts.sort(function (a, b) { return a.cy - b.cy || a.cx - b.cx; });
            for (var p = 0; p < reqParts.length; p++) reqText += reqParts[p].text;

            // 任务说明或任务名含"下单/购买/支付"等：需付费下单，跳过
            if (matchAny(reqText, CONFIG.skipReqKeywords) || matchAny(name, CONFIG.skipReqKeywords)) {
                if (!skipLogged[name]) { l_verbose("跳过任务(需下单付费)：" + name + " / " + reqText); skipLogged[name] = true; }
                triedTasks[name] = CONFIG.taskAttemptCap; // 标记为已尝试上限，避免下轮重复扫到
                continue;
            }

            return {
                name: name, title: r.text, progress: [n, total],
                btnText: btn.text, btn: { cx: btn.cx, cy: btn.cy }, reqText: reqText
            };
        }

        // 到底检测：本屏任务名集合与上一屏相同，说明已滑到底、再滑也不会有新任务
        var sig = sigNames.sort().join("|");
        if (sig === prevSig) {
            if (++sameCount >= 1) { l_verbose("任务列表已到底且无可做任务，停止扫描"); break; }
        } else {
            sameCount = 0;
        }
        prevSig = sig;

        // 当前屏没有可做任务，下滑继续找
        swipe(SW / 2, SH * 0.72, SW / 2, SH * 0.3, 450);
        sleep(900);
    }
    return null;
}

// 任务分类：jump（跳转APP）/ claim（点一下即完成，不跳页）/ browse（浏览）/ click（点击商品）/ search（搜一搜）/ unknown
// btnText 比 OCR 常识别错的任务名更可靠，优先用按钮文案判断
function classifyTask(name, btnText) {
    btnText = btnText || "";
    if (matchAny(name, CONFIG.jumpKeywords)) return "jump";
    // 按钮语义优先：签到/答题/砍价/领取 这类点一下就完成、不进浏览页
    if (/去签到|去答题|去砍价|去领取|领取/.test(btnText)) return "claim";
    if (/搜一搜|搜索/.test(name)) return "search";
    // A2「试玩农场火爆新游」：进入后（可能弹版本过低框），等待若干秒再点“取消”返回
    if (/试玩|新游/.test(name)) return "waitcancel";
    // A1「获取稀有套装」：进入抽卡页，等待若干秒后手势返回
    if (/获取稀有|稀有套装/.test(name)) return "waitback";
    // A3「看精彩视频去提现」：进入后等待若干秒手势退出
    if (/看精彩视频|精彩视频|视频去提现/.test(name)) return "waitback";
    // A4「领肥料小提示」：点“知道了”即可
    if (/领肥料小提示|小提示/.test(name)) return "claim";
    // "点击商品领优惠红包"：进入后点 3 次"点我得兑换券"，每次跳转详情后返回再点下一个
    if (/点击商品|领优惠红包/.test(name)) return "clickgoods";
    // "品牌x农场狂补周""去淘金币逛买"等：点去完成后进浏览页/会场，上划浏览即可
    if (/浏览|逛逛|看看|刷|精选|推荐|好物|严选|发现|红包|狂补|会场|狂欢|淘金币|逛买/.test(name)) return "browse";
    if (/点击/.test(name)) return "click";
    if (/礼包|签到|答题|砍价|领取奖励|知道/.test(name)) return "claim";
    return "unknown";
}

function matchAny(text, arr) {
    for (var i = 0; i < arr.length; i++) if (text.indexOf(arr[i]) > -1) return true;
    return false;
}

// 在搜索发现下方随机选择一个类别进入
function selectCategory() {
    var res = ocrScreen();
    var disc = findFirst(CONFIG.kwDiscover, res);
    if (!disc) {
        l_warn("未找到\"搜索发现\"");
        return false;
    }
    // 收集候选类别文字。前三行常被浮窗遮挡，需从第四行起点选。
    // 类别行间距约 245px，第一行在"搜索发现"下方约 155px，故第四行约在下方 155+3*245≈890px
    var cands = [];
    var minY = disc.cy + Math.round(SH * 0.28);  // 跳过前三行（约 0.28 屏高）
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r === disc) continue;
        if (r.cy < minY) continue;               // 必须在第四行及以下
        if (r.cy > SH * 0.92) continue;          // 底部导航/半屏遮挡区排除
        if (!r.text || r.text.length < 2) continue;
        if (/搜索|发现|去完成|已完成|返回|首页/.test(r.text)) continue; // 排除功能性文字
        cands.push(r);
    }

    var tx, ty, picked;
    if (cands.length > 0) {
        picked = cands[Math.floor(Math.random() * cands.length)];
        tx = picked.cx; ty = picked.cy;
        l_verbose("随机进入类别：" + picked.text + " (" + tx + "," + ty + ")，候选 " + cands.length + " 个");
    } else {
        // 兜底：搜索发现下方随机偏移一个网格位
        var col = Math.random() < 0.5 ? 0.26 : 0.74;
        var rowOff = 0.06 + Math.random() * 0.12;
        tx = Math.round(SW * col);
        ty = disc.cy + Math.round(SH * rowOff);
        l_warn("未识别到类别文字，使用兜底随机坐标 (" + tx + "," + ty + ")");
    }
    click(tx, ty);
    sleep(CONFIG.pageLoadMs);
    return true;
}

// 从任务要求文本解析需要浏览的秒数（如"浏览15秒得""浏览10s得"），无则用默认值
function parseBrowseSec(reqText) {
    if (reqText) {
        var m = reqText.match(/浏览\s*(\d+)\s*[秒s]/i);
        if (m) return parseInt(m[1], 10);
    }
    return CONFIG.defaultBrowseSec;
}

// 进入任务后上滑浏览，按固定时长计时（倒计时OCR在商品瀑布流页误读严重，不采用）
function browseInTask(task) {
    var sec = parseBrowseSec(task.reqText);
    // 以下任务清单要求浏览 15 秒即可（reqText 有时是"浏览得奖励"无秒数，会误用默认30秒）：
    // 红包 / 品牌x农场狂补周 / 看严选推荐商品 / 逛精选好物 等
    if (/红包|狂补|会场|狂欢|严选|推荐|精选|好物/.test(task.name)) sec = CONFIG.redbagBrowseSec;
    // 「发现精选好物」需要 30 秒
    if (/发现精选好物/.test(task.name)) sec = CONFIG.defaultBrowseSec;
    // B1「去红包签到得肥料」进入后有时有弹窗，处理后浏览 30 秒（比一般红包久）
    if (/红包签到/.test(task.name)) sec = CONFIG.redbagSignBrowseSec;
    // "去淘金币逛买"浏览 9 秒即可
    if (/淘金币|逛买/.test(task.name)) sec = CONFIG.coinBrowseSec;
    // 兜底：sec 异常（undefined/非正数）时用默认浏览秒数，避免 0 次上滑
    if (typeof sec !== "number" || !(sec > 0)) sec = CONFIG.defaultBrowseSec;
    // B1「去红包签到得肥料」进入后有时弹窗，先尝试点 X/关闭 关掉再浏览
    if (/红包签到/.test(task.name)) {
        var pc = clickAccByText("关闭", 800) || clickAccByText("我知道了", 600) || clickAccByText("知道了", 600);
        if (pc) { l_info("红包签到进入弹窗：点“" + pc + "”关闭"); sleep(1200); }
    }
    var ms = sec * 1000;
    l_verbose("浏览任务「" + task.name + "」浏览 " + sec + " 秒（要求文本:" + (task.reqText || "无") + "）");
    var begin = new Date().getTime();
    var count = 0;
    while (new Date().getTime() - begin < ms) {
        // 期间若被弹窗/跳转带出淘宝，停止
        if (currentPackage() !== CONFIG.taobaoPackage) { l_warn("浏览中离开淘宝，停止浏览"); break; }
        swipe(SW / 2, SH * 0.75, SW / 2, SH * 0.35, 500);
        count++;
        l_verbose("第 " + count + " 次上滑");
        sleep(CONFIG.scrollIntervalMs);
    }
    l_verbose("浏览结束，共上滑 " + count + " 次，用时约 " + Math.round((new Date().getTime() - begin) / 1000) + " 秒");
}

// 任务「点击商品领优惠红包」：进入后为商品瀑布流(BrowserActivity)，每个商品卡片可点击、
// 其无障碍描述含"点我得兑换券"。依次点击 3 个不同商品，每次点击会跳转详情页，手势返回后点下一个。
function handleClickGoods() {
    var need = CONFIG.clickGoodsCount || 3;
    var clicked = {};   // 已点过的商品描述，避免重复
    var done = 0;
    var scrolls = 0;
    l_info("点击商品领券任务：需点击 " + need + " 个商品");
    while (done < need && scrolls < 8) {
        // 找当前屏内可点击、描述含"点我得兑换券"、且尚未点过的商品卡片
        var target = null;
        var nodes = descContains("点我得兑换券").find();
        if (nodes) {
            for (var i = 0; i < nodes.size(); i++) {
                var node = nodes.get(i);
                var d = node.desc() || "";
                if (clicked[d]) continue;
                var b = node.bounds();
                var cy = b.centerY();
                if (cy < SH * 0.12 || cy > SH * 0.92) continue; // 只点屏内可见、避开顶部栏
                // 找可点击的自身或祖先
                var cur = node, g = 0, clk = null;
                while (cur && g++ < 4) { if (cur.clickable()) { clk = cur; break; } cur = cur.parent(); }
                target = { node: clk || node, desc: d, cx: b.centerX(), cy: cy };
                break;
            }
        }
        if (!target) {
            // 当前屏没有新商品，下滑加载更多
            l_verbose("本屏无新商品，下滑加载（第 " + (scrolls + 1) + " 次）");
            swipe(SW / 2, SH * 0.75, SW / 2, SH * 0.35, 500);
            scrolls++;
            sleep(1200);
            continue;
        }
        clicked[target.desc] = true;
        l_info("点击第 " + (done + 1) + " 个商品 (" + target.cx + "," + target.cy + ")");
        if (!(target.node.clickable() && target.node.click())) click(target.cx, target.cy);
        sleep(CONFIG.pageLoadMs);
        done++;

        if (done < need) {
            // 点击后跳转到详情页，返回商品列表继续点下一个
            edgeBack();
            sleep(1800);
            // 若返回过头离开了淘宝，尝试重新回到列表所在的浏览页不现实，直接结束
            if (currentPackage() !== CONFIG.taobaoPackage) {
                l_warn("点击商品后返回时离开了淘宝，结束该任务");
                break;
            }
        }
    }
    l_info("点击商品领券任务完成，共点击 " + done + " 个商品");
    // 点完 3 个商品后会弹出"恭喜！完成任务"弹窗：点"开心收下"领奖；没抓到就点X/关闭；都不行手势返回
    // 注意：弹窗是 BrowserActivity 内 web 元素，无障碍常读不到，手势返回是可靠兜底（已验证）
    sleep(2000);
    var ok = clickAccByText("开心收下", 1500) || clickAccByText("收下", 800);
    if (ok) {
        l_info("点击商品完成弹窗：点“" + ok + "”");
        sleep(1500);
    } else {
        var closed = clickAccByText("关闭", 800) || clickAccByText("我知道了", 800) || clickAccByText("知道了", 800);
        if (closed) l_info("点击商品完成弹窗：未见“开心收下”，点“" + closed + "”关闭");
        else { l_info("点击商品完成弹窗：未见可点按钮，手势返回关闭"); edgeBack(); sleep(1200); }
    }
}

// 手势返回淘宝首页。
// 实测规律：从任务页(浏览得奖励)返回，需连按三次 back 才能回到首页。
// 若中途退出了淘宝，则重启淘宝（重启内部已含一次手势返回）。
function gestureBackHome() {
    l_verbose("手势返回淘宝首页");
    for (var k = 0; k < 3; k++) {
        if (currentPackage() !== CONFIG.taobaoPackage) {
            l_verbose("返回过程中退出了淘宝，重启淘宝");
            restartTaobao();
            return inHomePage() ? logHome() : false;
        }
        if (inHomePage()) return logHome();
        edgeBack();
        sleep(1300);
    }
    // 三次后仍未到首页：兜底再判断一次
    if (inHomePage()) return logHome();
    if (currentPackage() !== CONFIG.taobaoPackage) {
        restartTaobao();
        return inHomePage() ? logHome() : false;
    }
    l_warn("多次返回后仍未确认到达首页");
    return false;
}

function logHome() {
    l_verbose("已回到淘宝首页");
    return true;
}

// 总结
function reportSummary(startFert, endFert, rounds, jumpAppTasks, needSnapTasks) {
    l_log("========== 收获总结 ==========");
    l_log("执行轮数：" + rounds);
    if (startFert >= 0 && endFert >= 0) {
        l_log("起始肥料：" + startFert);
        l_log("最终肥料：" + endFert);
        l_log("本次收获肥料：" + (endFert - startFert));
    } else {
        l_log("肥料数量读取不完整（起始 " + startFert + "，最终 " + endFert + "）");
    }

    // 需人工提供快照的任务
    var snapList = Object.keys(needSnapTasks || {});
    if (snapList.length > 0) {
        l_log("—— 需人工提供快照的任务(进入后页面未知) ——");
        for (var j = 0; j < snapList.length; j++) l_log("  · " + snapList[j] + " —— " + needSnapTasks[snapList[j]]);
        l_log("  请对上述任务「去完成」后的页面抓取快照发我，以便补充处理逻辑");
    }

    var sec = Math.round((new Date().getTime() - startTime) / 1000);
    l_log("总耗时：" + sec + " 秒");
    l_log("==============================");
}

// 退出淘宝（回到桌面）
function exitTaobao() {
    l_verbose("退出淘宝");
    home();
    sleep(500);
}

// 从芭芭农场首页切换淘宝账号（导航：农场首页→淘宝首页→我的淘宝→设置→切换账号→点下一个“切换”）
// 成功切换返回 true，没有更多账号（只有1个）返回 false
function switchToNextAccount() {
    l_log("—— 开始切换淘宝账号 ——");
    // 1) 从农场返回淘宝首页
    gestureBackHome();
    sleep(CONFIG.pageLoadMs);

    // 2) 点底部“我的淘宝”
    var mt = desc("我的淘宝").findOne(2000) || text("我的淘宝").findOne(1000);
    if (!mt) { l_warn("切账号：未找到“我的淘宝”按钮"); return false; }
    l_verbose("点“我的淘宝”");
    if (!(mt.clickable() && mt.click())) {
        var cur = mt, g = 0;
        while (cur && g++ < 5) { if (cur.clickable() && cur.click()) break; cur = cur.parent(); }
    }
    sleep(CONFIG.pageLoadMs);

    // 3) 点右上角“设置”
    var st = desc("设置").findOne(2000) || text("设置").findOne(1000);
    if (!st) { l_warn("切账号：未找到“设置”按钮"); return false; }
    l_verbose("点“设置”");
    if (!(st.clickable() && st.click())) {
        var cur2 = st, g2 = 0;
        while (cur2 && g2++ < 5) { if (cur2.clickable() && cur2.click()) break; cur2 = cur2.parent(); }
    }
    sleep(CONFIG.pageLoadMs);

    // 4) 滑到设置页底部，点“切换账号”
    swipe(SW / 2, SH * 0.35, SW / 2, SH * 0.72, 600);
    sleep(800);
    var sa = descContains("切换账号").findOne(2000) || textContains("切换账号").findOne(1000);
    if (!sa) { l_warn("切账号：未找到“切换账号”"); return false; }
    l_verbose("点“切换账号”");
    if (!(sa.clickable() && sa.click())) { var sab = sa.bounds(); click(sab.centerX(), sab.centerY()); }
    sleep(CONFIG.pageLoadMs);

    // 5) 在切换账号页找“切换”按钮。
    //    取最后一个：从最下面的账号开始逐个往上切换，N个账号正好切换N-1次、每个轮到一次。
    var switches = text("切换").find();
    if (!switches || switches.size() === 0) {
        l_info("切账号：无可切换的账号（所有账号已完成），结束");
        return false;
    }
    // 第一次进入切换页记录需切换总次数
    if (_totSw === 0) _totSw = switches.size();
    if (_totSw > 0 && _swC >= _totSw) {
        l_info("切账号：已完成 " + _totSw + " 次切换，结束");
        return false;
    }
    var target = switches.get(switches.size() - 1);  // 取最后一个
    var tb = target.bounds();
    l_info("切账号：点“切换” (" + tb.centerX() + "," + tb.centerY() + ")，剩余 " + switches.size() + " 个");
    if (!(target.clickable() && target.click())) click(tb.centerX(), tb.centerY());

    // 6) 等待切换完成自动返回淘宝首页
    sleep(CONFIG.pageLoadMs);
    if (!inHomePage()) { waitFor(function(r) { return inHomePage(r); }, 6000); }
    l_info("切账号成功，已回到淘宝首页");
    return true;
}

// ==================================================
//                    OCR / 工具函数
// ==================================================

// 全屏 OCR，返回 [{text,left,top,right,bottom,cx,cy}]
function ocrScreen() {
    sleep(700);
    var cid = cmdIsDisplay;
    if (cid) { console.hide(); cmdIsDisplay = false; sleep(120); }
    var img = captureScreen();
    sleep(80);
    if (cid) showCon();
    var raw = paddle.ocr(img);
    var arr = [];
    for (var i = 0; i < raw.length; i++) {
        var b = raw[i].bounds;
        if (!b) continue;
        arr.push({
            text: raw[i].text || "",
            left: b.left, top: b.top, right: b.right, bottom: b.bottom,
            cx: (b.left + b.right) >> 1,
            cy: (b.top + b.bottom) >> 1
        });
    }
    return arr;
}

// 结果集中是否包含关键词
function containsKw(res, kw) {
    for (var i = 0; i < res.length; i++) if (res[i].text.indexOf(kw) > -1) return true;
    return false;
}

// 找第一个包含关键词的项（可传入已有 res 复用）
function findFirst(kw, res) {
    res = res || ocrScreen();
    for (var i = 0; i < res.length; i++) if (res[i].text.indexOf(kw) > -1) return res[i];
    return null;
}

// 在指定行 y 附近、屏幕右侧，查找命中某个关键词的按钮
function findRowRight(res, rowY, kws) {
    var best = null;
    for (var i = 0; i < res.length; i++) {
        var r = res[i];
        if (r.cx < SW * 0.6) continue;            // 只看右侧
        if (Math.abs(r.cy - rowY) > SH * 0.03) continue; // 同一行（±约3%屏高）
        for (var k = 0; k < kws.length; k++) {
            if (r.text.indexOf(kws[k]) > -1) {
                if (!best || Math.abs(r.cy - rowY) < Math.abs(best.cy - rowY)) best = r;
            }
        }
    }
    return best;
}

// 条件等待：反复 OCR 直到 fn(res) 为真或超时
function waitFor(fn, timeoutMs) {
    var begin = new Date().getTime();
    while (new Date().getTime() - begin < timeoutMs) {
        var res = ocrScreen();
        if (fn(res)) return true;
        sleep(600);
    }
    return false;
}

// 模拟系统"返回"手势：从屏幕左边缘向右滑
function edgeBack() {
    var y = Math.round(SH * 0.5);
    swipe(5, y, Math.round(SW * 0.45), y, 260);
}

// ==================================================
//                    控制台 / 日志
// ==================================================
function showCon() {
    console.show();
    cmdIsDisplay = true;
    console.setPosition(0, 100);
}
function myFormatTime(dt) {
    function p(n, l) { n = "" + n; while (n.length < l) n = "0" + n; return n; }
    return p(dt.getHours(), 2) + ":" + p(dt.getMinutes(), 2) + ":" + p(dt.getSeconds(), 2) + "." + p(dt.getMilliseconds(), 3);
}
function writeLog() {
    var a = Array.prototype.slice.call(arguments);
    var dt = new Date();
    files.append(logFilePath + "/" + (dt.getFullYear() + "" + (dt.getMonth() + 1) + dt.getDate()) + ".log",
        myFormatTime(dt) + " " + a.join(" ") + "\n");
}
function l_log() { var a = arguments; console.log.apply(console, a); if (CONFIG.logFile || CONFIG.debug) writeLog.apply(null, a); }
function l_verbose() { var a = arguments; console.verbose.apply(console, a); if (CONFIG.logFile || CONFIG.debug) writeLog.apply(null, a); }
function l_info() { var a = arguments; console.info.apply(console, a); if (CONFIG.logFile || CONFIG.debug) writeLog.apply(null, a); }
function l_warn() { var a = arguments; console.warn.apply(console, a); if (CONFIG.logFile || CONFIG.debug) writeLog.apply(null, a); }
function l_error() { var a = arguments; console.error.apply(console, a); if (CONFIG.logFile || CONFIG.debug) writeLog.apply(null, a); }
function l_exit() { try { threads.shutDownAll(); } catch (e) {} l_warn("退出"); exit(); }
