// 抢购时间
var setTimeString = "2020-05-19 17:00:00";
// 提前秒
var aheadTime = 100;
// 本机时间相对淘宝服务器时间需要修正的时间差 = 淘宝服务器时间 - 本机时间（真实下单时间 = 本机时间 + 时间差）
var reTime = 0;
// 购物车第一次商品是否选中
var isSelected = false;

/**
 * 刷新购物车
 * 每200ms刷新一次购物车，直到购物车中第一件商品可以被选中&&状态被选中
 */
function refresh() {
    while (!isSelected) {
        let first_check = className("android.widget.CheckBox").findOnce();
        // 如果在购物车页面
        if (first_check) {
            if (first_check.checked() === false && first_check.enabled() === true) {
                continue;
            }
            swipe(504, 521, 504, 1300, 350);
            sleep(200)
        }
    }
}

/**
 * 选中购物车第一个商品
 * 判断购物车第一个商品是否选中，如果没选中 && 当前状态可选中，则选中之，并且将选中状态即为True（可提交结算）
 */
function selectCheckBox() {
    while (true) {
        let first_check = className("android.widget.CheckBox").findOne();
        if (first_check.checked() === false && first_check.enabled() === true) {
            first_check.click();
            isSelected = true;
        }
    }
}

/**
 * 结算
 * 如果页面中有"结算"按钮，进行结算，点击后休息100ms（可优化更短）
 */
function settle() {
    while (true) {
        // 根据“结算”字符查询，有时间会出现“点击结算查看优惠信息”，造成查找的元素不对
        let settleEle = textContains("结算").findOne();
        // 根据ID查询结算按钮
        // let settleEle = id("button_cart_charge").findOne();
        if (settleEle) {
            log("settle, nowTime: " + (new Date().getTime() + reTime));
            settleEle.click();
            // 休息100ms
            sleep(100);
        }
    }
}

/**
 * 二次确认
 * 如果出现二次确认页面，点击确认
 */
function confirm() {
    while (true) {
        let confirmEle = textContains("知道").findOne();
        if (confirmEle) {
            log("confirm order, nowTime: " + (new Date().getTime() + reTime));
            confirmEle.click();
        }
    }
}

/**
 * 提交订单
 */
function submit() {
    while (true) {
        let orderELe = text("提交订单").findOne();
        if (orderELe) {
            log("order, nowTime: " + (new Date().getTime() + reTime));
            orderELe.click();
        }
    }
}

/**
 * 获得本机时间相对淘宝服务器时间需要修正的时间差
 * 根据淘宝服务器时间、本机时间、网络时间对时间进行校验
 * 返回精确的抢购修正时间差(淘宝时间与本机时间差)
 */
function getTime() {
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
        reTime = localReduceTime - (reduceTime / 2);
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
    getTime();
    // 开始抢购的时间戳
    let buyTime = setTime() - aheadTime;
    log("ready buy: " + setTimeString + ", retTime: " + reTime + ", forward:+" + aheadTime + "ms");
    while (true) {
        // 相对淘宝服务器时间修复后的精确抢购时间
        let nowTime = new Date().getTime() + reTime;
        if (nowTime >= buyTime) {
            log("buy now，nowTime:" + nowTime + "，buyTime:" + buyTime);
            threads.start(function () {
                refresh();
            });
            threads.start(function () {
                selectCheckBox();
            });
            threads.start(function () {
                settle();
            });
            threads.start(function () {
                confirm();
            });
            threads.start(function () {
                submit();
            });
            break;
        }
    }
}

start();