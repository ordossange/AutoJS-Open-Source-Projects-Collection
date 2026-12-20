// 抢购时间
var setTimeString = "2020-09-04 08:00:00";
// 提前秒
var aheadTime = 150;
// 本机时间相对淘宝服务器时间需要修正的时间差 = 淘宝服务器时间 - 本机时间（真实下单时间 = 本机时间 + 时间差）
var reTime = 0;

/**
 * 结算
 * 如果页面中有"结算"按钮，进行结算，点击后休息100ms（可优化更短）
 */
function settle() {
    while (true) {
        log("begin settleEle: " + (new Date().getTime() + reTime));
        // 根据“结算”字符查询，有时间会出现“点击结算查看优惠信息”，造成查找的元素不对
        // let settleEle = textContains("结算").findOne();
        // 根据ID查询结算按钮
        let settleEle = id("button_cart_charge").findOne();
        log("end settleEle: " + (new Date().getTime() + reTime));
        if (settleEle) {
            log("settle, nowTime: " + (new Date().getTime() + reTime));
            settleEle.click();
            // 休息100ms
            sleep(100);
        }
    }
}

/**
 * 直接点击结算按钮位置
 * 屏幕尺寸 (1080*2340)，对应的坐标x,y（903*2115）
 */
function settleByPoint() {
    // 结算按钮离右边33，按钮长288，相减得出按钮中间x坐标
    // let x = device.width - 33 - 144;
    // 结算按钮距离屏幕底部165，按钮高120，相减得出按钮中间y坐标
    // let y = device.height - 165 - 60;
    log("settle: " + (new Date().getTime() + reTime));
    // 直接在屏幕底部“确认”或“立即购买”的中间点击
    click(903, 2115);
    logNetTime();
}

/**
 * 直接点击结算按钮位置
 * 屏幕尺寸 (1080*2340)，对应的坐标x,y（903*2115）
 */
function settleAndSubmitByPoint() {
    // 结算按钮离右边33，按钮长288，相减得出按钮中间x坐标
    // let x = device.width - 33 - 144;
    // 结算按钮距离屏幕底部165，按钮高120，相减得出按钮中间y坐标
    // let y = device.height - 165 - 60;
    // 直接在屏幕底部“确认”或“立即购买”的中间点击
    click(903, 2115);
    log("settle: " + (new Date().getTime() + reTime));
    logNetTime();

    // 休息400ms提交订单
    sleep(400);
    // 直接在屏幕底部“确认”或“立即购买”的中间点击
    click(810, 2259);
    log("order: " + (new Date().getTime() + reTime));
    logNetTime();
}

/**
 * 提交订单
 */
function submit() {
    while (true) {
        log("begin orderEle: " + (new Date().getTime() + reTime));
        let orderELe = text("提交订单").findOne();
        log("end orderEle: " + (new Date().getTime() + reTime));
        if (orderELe) {
            log("order, nowTime: " + (new Date().getTime() + reTime));
            orderELe.click();
        }
    }
}

/**
 * 提交订单,直接根据点提交，会出现卡住，误点”我的“tab页的情况
 * 所以，需要休息200ms,等待结算动画结束到提交页面
 * 屏幕尺寸 (1080*2340)，对应的坐标x,y（810*2259）
 */
function submitByPoint() {
    // 休息200ms
    sleep(200);
    while (true) {
        // 结算按钮离右边36，按钮长300，相减得出按钮中间x坐标
        // let x = device.width - 36 - 150;
        // 固定x值为810，提交完订单到付款页面后，避免误点”支付“按钮
        // 结算按钮距离屏幕底部21，按钮高120，相减得出按钮中间y坐标
        // let y = device.height - 21 - 60;
        log("order: " + (new Date().getTime() + reTime));
        // 直接在屏幕底部“确认”或“立即购买”的中间点击
        click(810, 2259);
        logNetTime();
    }
}

/**
 * 异步打印淘宝服务器时间
 */
function logNetTime() {
    threads.start(function () {
        http.get("http://api.m.taobao.com/rest/api3.do?api=mtop.common.getTimestamp", {}, function (res, err) {
            // 淘宝服务器时间
            let networkTime = parseInt(res.body.json().data.t);
            log("netTime: " + networkTime);
        });
    });
}

/**
 * 获得本机时间相对淘宝服务器时间需要修正的时间差
 * 根据淘宝服务器时间、本机时间、网络时间对时间进行校验
 * 返回精确的抢购修正时间差(淘宝时间与本机时间差)
 */
function getReduceTime() {
    // 请求前的时间
    let timestamp1 = new Date().getTime();
    http.get("http://api.m.taobao.com/rest/api3.do?api=mtop.common.getTimestamp", {}, function (res, err) {
        // 淘宝服务器时间
        let networkTime = parseInt(res.body.json().data.t);
        let timestamp2 = new Date().getTime();
        // 假设 请求和响应各占一半，则网络请求时间差为（请求后的时间-请求前的时间）/ 2
        let reduceTime = (timestamp2 - timestamp1) / 2;
        // 淘宝和本机的时间差
        let localReduceTime = networkTime - (timestamp2 - reduceTime);
        // 抢购时修正时间
        reTime = localReduceTime + (reduceTime / 2);
        log("网络请求耗时:" + reduceTime + "ms");
        log("本机时间延迟:" + localReduceTime + "ms");
        log("抢购时间修正:" + reTime);
    });
    // http异步的，强制休息200ms，等待结果返回(一般请求耗时50ms左右)
    sleep(200);
}

/**
 * 抢购时间
 * @returns {number} 返回指定抢购时间的时间戳
 */
function setTime() {
    setTimeString = setTimeString.substring(0, 19);
    setTimeString = setTimeString.replace(/-/g, '/');
    return new Date(setTimeString).getTime();
}

/**
 * 抢购
 * 1. 使用死循环判断时间，如果到时间，则开始抢购
 */
function start() {
    // 需要修正时间差(淘宝时间与本机的时间差)
    getReduceTime();
    // 开始抢购的时间戳
    let buyTime = setTime() - aheadTime;
    log("ready buy: " + setTimeString + ", retTime: " + reTime + ", forward:+" + aheadTime + "ms");
    while (true) {
        // 相对淘宝服务器时间修复后的精确抢购时间
        let nowTime = new Date().getTime() + reTime;
        if (nowTime >= buyTime) {
            log("buy now，nowTime:" + nowTime + "，buyTime:" + buyTime);
            threads.start(function () {
                // settleAndSubmitByPoint();
                settleByPoint();
            });
            threads.start(function () {
                submitByPoint();
            });
            break;
        }
    }
}

start();
