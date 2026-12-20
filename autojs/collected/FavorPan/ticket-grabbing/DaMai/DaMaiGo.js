// 大麦卡点抢票脚本（非选座演出）
// 流程：详情页等待开抢 → 自动点"立即购买" → 票档弹层自动选价位+数量 → 确定 → 订单页选观演人 → 猛点"提交订单" → 停在支付界面
// 注意：不同版本大麦文案可能有差异，出问题看控制台日志微调下方选择器

// 检查无障碍服务是否已经启用，如果没有启用则跳转到无障碍服务启用界面，并等待无障碍服务启动；当无障碍服务启动后脚本会继续运行。
auto.waitFor();
//打开大麦app
app.launchApp("大麦");
openConsole();
console.setTitle("大麦 go!", "#ff11ee00", 30);

// ================== 配置区 ==================
// 订单页"提交订单"按钮坐标（兜底用，建议按自己机型抓取；设为 -1 则只靠文字查找）
const SubmitX = -1;
const SubmitY = -1;

//默认参数收集，设置了默认值运行时直接回车确认即可
//默认目标票档价格（纯数字），例如：655；留空则自动点第一个非缺货票档
var defaultTargetPrice = "";
//默认购票数量，例如：2
var defaultTicketCount = "1";
//默认观演人姓名（多个英文逗号分隔），例如：张三,李四；留空或填"默认人"则不动观演人选择
var defaultViewers = "默认人";

//是否在测试调试：到达订单页后不点击"提交订单"，避免生成订单
var isDebug = false;
//调试模式下模拟票档选择的点击坐标（仅调试用）
const debugTicketClickX = 700;
const debugTicketClickY = 990;

//大麦购票按钮可能出现的文案
const BUY_TEXTS = ["立即购买", "立即抢购", "立即预定", "立即预订", "立即选购"];
// ================== 配置结束 =================

main();

function getTargetPrice() {
    var price = rawInput("目标票档价格(纯数字,留空=第一个有票票档)", defaultTargetPrice ? defaultTargetPrice : "");
    if (price == null) price = "";
    price = price.trim();
    if (price != "" && !/^\d+$/.test(price)) {
        alert("价格必须是纯数字!");
        return getTargetPrice();
    }
    return price;
}

function getTicketCount() {
    var count = rawInput("购票数量", defaultTicketCount ? defaultTicketCount : "1");
    if (count == null || count.trim() == '' || parseInt(count) < 1) {
        alert("请输入正确的购票数量!");
        return getTicketCount();
    }
    return parseInt(count);
}

function getViewers() {
    var viewers = rawInput("观演人姓名(多个英文逗号分隔,填默认人=不动观演人)", defaultViewers ? defaultViewers : "默认人");
    if (viewers == null || viewers.trim() == '') {
        return "默认人";
    }
    return viewers.trim();
}

function main() {
    var targetPrice = getTargetPrice();
    console.log("目标票档：" + (targetPrice == "" ? "第一个有票票档" : ("¥" + targetPrice)));
    var ticketCount = getTicketCount();
    console.log("购票数量：" + ticketCount);
    var viewers = getViewers();
    console.log("观演人：" + viewers);

    //出现刷新按钮时点击刷新
    threads.start(function () {
        log('刷新按钮自动点击线程已启动');
        while (true) {
            textContains("刷新").waitFor();
            if (textContains("刷新").exists()) {
                textContains("刷新").findOne().click();
                log("点击刷新...");
            }
            sleep(100);
        }
    });

    console.log("等待开抢...请停在演出详情页");
    //①等待购票按钮出现并点击
    var clicked = false;
    while (!clicked) {
        for (var i = 0; i < BUY_TEXTS.length; i++) {
            var btn = text(BUY_TEXTS[i]);
            if (btn.exists()) {
                btn.findOne().click();
                console.log("已点击：" + BUY_TEXTS[i]);
                clicked = true;
                break;
            }
        }
        if (!clicked) {
            sleep(20);
        }
    }

    //②票档弹层：选价位+数量
    console.log("①准备选择票档");
    selectTicketTier(targetPrice, ticketCount);

    //③猛点"确定"进入订单页
    console.log("②准备确认票档");
    var cnt = 0;
    while (!textContains("提交订单").exists() && !textContains("观演人").exists()) {
        if (text("确定").exists()) {
            text("确定").findOne().click();
        }
        sleep(50);
        if (cnt % 200 == 0 && cnt > 0) {
            console.log("提示：一直进不了订单页，可能是票档库存不足。可停止脚本回到详情页重试，人工介入");
        }
        if (cnt % 50 == 0) {
            log("等待订单页...已尝试：" + cnt);
        }
        cnt++;
    }
    console.log("③进入订单页");

    //④观演人选择
    if (viewers != "默认人") {
        selectViewers(viewers.split(','));
    }

    //⑤猛点提交订单，直到出现支付方式
    console.log("④准备提交订单");
    if (!isDebug) {
        for (cnt = 0; cnt < 5000; cnt++) {
            if (textContains("微信支付").exists() || descContains("支付宝").exists() || textContains("支付宝").exists()) {
                break;
            }
            //部分订单会先弹协议，点掉
            if (textContains("同意").exists()) {
                textContains("同意").findOne().click();
            }
            if (SubmitX > 0) {
                click(SubmitX, SubmitY);
            }
            if (textContains("提交订单").exists()) {
                textContains("提交订单").findOne().click();
            }
            sleep(50);
            if (cnt % 50 == 0) {
                log("已点击提交次数：" + cnt);
            }
        }
    } else {
        console.log("调试模式，不点击提交订单");
    }

    //⑥结果判断
    sleep(3000);
    if (textContains("微信支付").exists() || descContains("支付宝").exists() || textContains("支付宝").exists()) {
        console.log("抢到啦！！！请尽快支付！！！");
        ringingBell(0);
    } else {
        console.log("未检测到支付界面，可能未成功，可回到详情页重试或改用余票监控");
    }
    console.log("结束");
}

/**
 * 票档弹层：点击目标价位，调整数量
 */
function selectTicketTier(targetPrice, ticketCount) {
    //等待票档弹层加载出来（最多约8秒），避免弹层还没渲染就找不到价位
    var waitCnt = 0;
    while (!textContains("¥").exists() && waitCnt < 50) {
        sleep(100);
        waitCnt++;
    }
    if (isDebug) {
        //调试模式直接模拟点击票档位置
        click(debugTicketClickX, debugTicketClickY);
        return;
    }
    var tierClicked = false;
    if (targetPrice != "") {
        //点击指定价位
        var tier = textContains("¥" + targetPrice).exists() ? textContains("¥" + targetPrice) : textContains(targetPrice);
        if (tier.exists()) {
            tier.findOne().click();
            tierClicked = true;
            log("已选票档：¥" + targetPrice);
        } else {
            console.log("警告：未找到目标票档 ¥" + targetPrice + "，尝试点第一个有票票档");
        }
    }
    if (!tierClicked) {
        //点第一个不带"缺货"的价格
        var prices = textContains("¥").find();
        for (var i = 0; i < prices.length; i++) {
            var t = prices[i].text();
            if (t.indexOf("缺货") < 0) {
                prices[i].click();
                log("已选票档：" + t);
                tierClicked = true;
                break;
            }
        }
    }
    if (!tierClicked) {
        console.log("警告：没点到任何票档，请人工确认");
        return;
    }
    sleep(300);
    //调整数量：点"+"直到目标数量（弹层里数量初始通常为1）
    for (var c = 1; c < ticketCount; c++) {
        var plus = text("+").exists() ? text("+") : descContains("加");
        if (plus.exists()) {
            plus.findOne().click();
            sleep(150);
        } else {
            console.log("警告：没找到数量+按钮");
            break;
        }
    }
}

/**
 * 订单页勾选观演人：按姓名点击（大麦点击观演人行即切换选中状态）
 * 注意：如果观演人已被默认勾选，点击反而会取消，跑之前先人工确认一次页面状态
 */
function selectViewers(viewersArr) {
    for (var i = 0; i < viewersArr.length; i++) {
        var name = viewersArr[i].trim();
        if (name == "" || name == "默认人") continue;
        if (text(name).exists()) {
            text(name).findOne().click();
            console.log("点击观演人：" + name);
        } else {
            console.log("警告：订单页没找到观演人[" + name + "]，请人工勾选");
        }
    }
}

function ringingBell(铃声类型, 是否循环播放, 播放时长) {
    var 播放时长 = 播放时长 || 10000;
    var 是否循环播放 = 是否循环播放 || false;
    if (是否循环播放) {
        播放时长 = 666 * 1000;
    }
    var 铃声选择结果 = android.media.RingtoneManager.TYPE_NOTIFICATION;
    switch (铃声类型) {
        case 0:
            铃声选择结果 = android.media.RingtoneManager.TYPE_RINGTONE;
            break;
        case 1:
            铃声选择结果 = android.media.RingtoneManager.TYPE_ALARM;
            break;
        case 2:
            铃声选择结果 = android.media.RingtoneManager.TYPE_ALL;
            break;
        default:
            break;
    }
    var mp = new android.media.MediaPlayer();
    mp.setDataSource(context, android.media.RingtoneManager.getDefaultUri(铃声选择结果));
    if (是否循环播放) mp.setLooping(true);
    mp.prepare();
    log("播放铃声...")
    mp.start();
    threads.start(function () {
        sleep(播放时长);
        if (mp.isPlaying()) {
            mp.stop();
        }
    });
    events.on("exit", function () {
        if (mp.isPlaying()) {
            mp.stop();
        }
    });
    return mp;
}
