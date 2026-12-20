/**
 * 结算
 * 如果页面中有"结算"按钮，进行结算，点击后休息100ms（可优化更短）
 */
function settle() {
    // 根据“结算”字符查询，有时间会出现“点击结算查看优惠信息”，造成查找的元素不对
    //let settleEle = textContains("结算").findOne();
    // 根据ID查询结算按钮
    log("befor settle, nowTime: " + (new Date().getTime()));
    let settleEle = id("button_cart_charge").findOne();
    log("x: " + settleEle.bounds().centerX() + "y: " + settleEle.bounds().centerY());
    if (settleEle) {
        log("settle, nowTime: " + (new Date().getTime()));
        settleEle.click();
        // 休息100ms
        sleep(100);
    }
}

settle();