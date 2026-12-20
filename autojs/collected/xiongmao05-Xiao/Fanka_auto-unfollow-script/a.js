// 自定义带超时的查找函数
function findWithTimeout(selector, timeout) {
    let startTime = Date.now();
    while (Date.now() - startTime < timeout) {
        let result = selector.findOne();
        if (result) {
            return result;
        }
        sleep(100);
    }
    return null;
}

function clickControl(control) {
    if (!control) return false;
    
    // 方法1：普通点击
    try {
        if (control.click()) {
            log("普通点击成功");
            return true;
        }
    } catch(e) {}
    
    // 方法2：坐标点击
    try {
        let bounds = control.bounds();
        if (bounds && click(bounds.centerX(), bounds.centerY())) {
            log("坐标点击成功");
            return true;
        }
    } catch(e) {}
    
    // 方法3：随机偏移点击（绕过反爬）
    try {
        let bounds = control.bounds();
        if (bounds) {
            let x = bounds.centerX() + random(-10, 10);
            let y = bounds.centerY() + random(-10, 10);
            if (click(x, y)) {
                log("随机偏移点击成功");
                return true;
            }
        }
    } catch(e) {}
    
    // 方法4：长按再点击
    try {
        control.longClick();
        sleep(200);
        control.click();
        log("长按+点击成功");
        return true;
    } catch(e) {}
    
    log("所有点击方式均失败");
    return false;
}

// 配置参数
let processedCount = 0;
let maxUsers = 500;
let scrollCount = 0;
let maxScrolls = 20;

while (processedCount < maxUsers && scrollCount < maxScrolls) {
    let layouts = id("unMatchUserLayout").untilFind();
    
    if (layouts.size() === 0) {
        log("未找到更多用户，退出循环");
        break;
    }
    
    log("找到数量: " + layouts.size());
    
    for (let i = 0; i < layouts.size(); i++) {
        if (processedCount >= maxUsers) {
            log("已达到处理上限");
            break;
        }
        
        let item = layouts[i];
        log("===== 处理第 " + processedCount + " 个用户 =====");
        
        try {
            // 点击进入详情页
            // item.click();
            clickControl(item);
            log("点击进入详情页")
            sleep(100);
            
            // 检查是否进入详情页（使用自定义超时函数）
            let followView = findWithTimeout(id("followImageView"), 2000);
            if (!followView) {
                log("未进入详情页，跳过");
                back();
                sleep(100);
                continue;
            }
            
            // 点击关注按钮
            let followBtn = id('followImageView').findOne();
            if (followBtn) {
                followBtn.click();
                sleep(100);
            } else {
                log("未找到关注按钮");
                back();
                sleep(1000);
                continue;
            }
            
            // 查找并点击解除关注
            let action_sheet_item_text = id("action_sheet_item_text").className("android.widget.TextView").text("解除关注").findOne()
            if (action_sheet_item_text) {
                action_sheet_item_text.parent().parent().click();
                sleep(100);
            } else {
                log("未找到取消按钮");
                back();
                sleep(1000);
                continue;
            }
            

            
            // 返回列表页
            back();
            sleep(1500);
            processedCount++;
            
        } catch (e) {
            log("处理出错: " + e.message);
            back();
            sleep(1000);
        }
    }
    
    // 滑动加载更多
    scrollCount++;
    log("第 " + scrollCount + " 次滑动，已处理 " + processedCount + " 人");
    
    swipe(
        device.width / 2,
        device.height * 0.3,
        device.width / 2,
        device.height * 0.8,
        150
    );
    sleep(2000);
}

log("任务完成，共处理 " + processedCount + " 个用户");