/**
 * 快手开包功能
 * 自动观看广告并领取金币奖励
 */

// ==================== 配置参数 ====================
var CONFIG = {
    runDuration: 40 * 60 * 1000,  // 运行时长：20分钟
    minAdWatchTime: 10 * 1000,    // 最少观看广告10秒
    maxAdWatchTime: 25 * 1000,    // 最多观看广告25秒
    VideoStatus: 0, //是视频：0， 是直播：1
    Ad: 1 //广告类型：0为普通广告，1为直播广告
};

// ==================== UI控件类 ====================
/**
 * 快手UI控件类
 * 负责查找和点击各种UI控件
 */
function KuaishouWidget() {
    // 构造函数
}

// 全局悬浮窗变量，用于关闭旧窗口
var floatyTipWindow = null;

function showFloatyTip(text, duration) {
    // 先关闭旧的悬浮窗
    if (floatyTipWindow) {
        try {
            floatyTipWindow.close();
        } catch (e) {}
        floatyTipWindow = null;
    }

    floatyTipWindow = floaty.rawWindow(
        <frame gravity="center">
            <text id="text" color="green" textSize="14sp">{text}</text>
        </frame>
    );

    floatyTipWindow.setPosition(device.width/2, device.height/1.2);

    setTimeout(function() {
        if (floatyTipWindow) {
            try {
                floatyTipWindow.close();
            } catch (e) {}
            floatyTipWindow = null;
        }
    }, duration || 2000);
}

/**
 * 通过剪贴板粘贴文本（支持任何输入法）
 */
function pasteText(text) {
    // 1. 复制到剪贴板
    setClip(text);
    sleep(300);

    // 用全局函数paste()粘贴
    paste();
}



// OCR查找（只要找到任意一个就返回true）
function detectByOcrIfOneExist(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle';
    var maxAttempts = options.maxAttempts || 2;

    console.log("开始OCR检测(任意匹配): [" + targetText.join(', ') + "]" + " ocr Mode:" + ocr.mode);

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR检测");
        sleep(2000);

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        //识别整个屏幕
        var results = ocr.detect(img);
        img.recycle();

        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }

        // 在OCR结果中查找目标文字，找到任意一个就立即返回
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (resultText.indexOf(target) !== -1) {
                    console.log("✓ 找到目标: \"" + target + "\" 在 \"" + resultText + "\"");
                    return true;
                }
            }
        }

        console.log("⚠ 未找到任何目标文字");
    }

    console.log("未找到任何目标文字");
    return false;
}



// OCR查找
function detectByOcr(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle';
    var maxAttempts = options.maxAttempts || 2;

    console.log("开始OCR检测: [" + targetText.join(', ') + "]" + " ocr Mode:" + ocr.mode);

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR检测");
        sleep(2000);

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        //识别整个屏幕
        var results = ocr.detect(img);
        img.recycle();

        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }

        // 记录每个目标文字是否被找到
        var foundTexts = {};
        for (var t = 0; t < targetText.length; t++) {
            foundTexts[targetText[t]] = false;
        }

        // 在OCR结果中查找目标文字
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (!foundTexts[target] && resultText.indexOf(target) !== -1) {
                    foundTexts[target] = true;
                    console.log("找到目标: \"" + target + "\" 在 \"" + resultText + "\"");
                }
            }
        }

        // 检查是否所有文字都已找到
        var allFound = true;
        var notFoundList = [];
        for (var t = 0; t < targetText.length; t++) {
            if (!foundTexts[targetText[t]]) {
                allFound = false;
                notFoundList.push(targetText[t]);
            }
        }

        if (allFound) {
            console.log("✓ 所有目标文字都已找到");
            return true;
        } else {
            console.log("⚠ 未找到的文字: [" + notFoundList.join(', ') + "]");
        }
    }

    console.log("未找到所有目标文字");
    return false;
}



//OCR点击
function clickByOCR(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle'
    var maxAttempts = options.maxAttempts || 1;
    var waitTime = options.waitTime || 2000;
    
    console.log("开始OCR识别: [" + targetText.join(', ') + "]" + "ocr Mode:" + ocr.mode);
    
    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }
    
    var willingToClick = [];
    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR");
        sleep(2000);
        willingToClick = [];

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        
        var results = ocr.detect(img);
        img.recycle();
        
        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }
        
        // 查找目标文字
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (resultText.indexOf(target) !== -1) {
                    willingToClick.push(result);
                    console.log("找到目标: \"" + resultText + "\"");
                }
            }
        }
        if( willingToClick.length <= 0) {
            console.log("未找到目标文字");
            return false;
        }
        // 先点击所有找到的目标
        for (var i = 0; i < willingToClick.length; i++) {
            var bounds = willingToClick[i].bounds;
            if (bounds) {
                // 点击位置靠中右边一点（偏移20%宽度）
                var centerX = bounds.centerX() + bounds.width() * 0.2;
                var centerY = bounds.centerY();

                console.log("点击坐标: (" + centerX + ", " + centerY + ")");
                click(centerX, centerY);
            }
        }

        // 等待点击生效
        sleep(waitTime);

        // 统一验证：检查目标是否消失
        var verifyImg = images.captureScreen();
        var verifyResults = ocr.detect(verifyImg);
        verifyImg.recycle();

        var stillExists = false;
        if (verifyResults) {
            for (var v = 0; v < verifyResults.length; v++) {
                var verifyResult = verifyResults[v];
                var verifyText = verifyResult.text || verifyResult.label || "";
                for (var tt = 0; tt < targetText.length; tt++) {
                    var targetItem = targetText[tt];
                    if (verifyText.indexOf(targetItem) !== -1) {
                        stillExists = true;
                        break;
                    }
                }
                if (stillExists) break;
            }
        }

        if (!stillExists) {
            console.log("✓ 点击成功，目标已消失");
            return true;
        } else {
            console.log("⚠ 目标仍存在，可能点击失败");
            if (attempt === maxAttempts) {
                console.log("可能已经成功签到，只是还有相关文本残留");
                return true;
            }
        }
    }
    sleep(2000);
    console.log("未找到目标文字");
    return false;
}


/**
 * 向上划动屏幕
 */
function swipeUp(duration = 200, ratio = 0.2) {
    const x = device.width / 2;
    const y_start = device.height * 0.7;
    const y_end = device.height * (0.7 - ratio);
    return swipe(x, y_start, x, y_end, duration);
}


/**
 * 点击UI对象
 */
function clickByUiObject(UiObject) {
    try {
        const bounds = UiObject.bounds();
        return click(bounds.centerX(), bounds.centerY());
    } catch (error) {
        console.error("点击失败:", error);
        return false;
    }
}

/**
 * 随机延迟
 */
function randomDelay(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

/**
 * 判断是否执行某个动作
 */
function shouldPerformAction(probability) {
    return Math.random() < probability;
}

/**
 * 检查权限
 */
function checkPermissions() {
    if (auto.service == null) {
        console.log("❌ 无障碍权限未开启");
        return false;
    }
    console.log("✅ 权限检查通过");
    return true;
}

/**
 * 返回上一页
 */
KuaishouWidget.prototype.pressBack = function() {
    try {
        sleep(1000);
        back();
        return true;
    } catch (error) {
        console.error("返回失败:", error.message);
        return false;
    }
};


/**
 * 观看广告
 */
KuaishouWidget.prototype.watchAd = function(Ad, watchTime) {
    try{
        CONFIG.Ad = Ad;
        if (CONFIG.Ad == null)
        {
            //先判断广告类型，分为直播广告、普通广告、短剧广告、咨询广告：
            if(detectByOcrIfOneExist(['说点什么', '立即支付', '关注', '退货', '选择款式', '更多直播'], {maxAttempts: 2, waitTime: 2000})){
                // 是直播广告，检查是否有支付弹窗需要关闭
                if(detectByOcrIfOneExist(['立即支付', '退货', '选择款式'], {maxAttempts: 1})){
                    console.log('检测到支付弹窗，尝试关闭');
                    this.pressBack();
                }
                console.log('判断为直播广告');
                CONFIG.Ad = 1;
            }
            else if (detectByOcrIfOneExist(['输入消息', '咨询会话'], {maxAttempts: 1})){
                console.log('是咨询广告')
                CONFIG.Ad = 4;
            }
            else {
                console.log('是普通广告')
                CONFIG.Ad = 0;
            }
        }
        if (CONFIG.Ad == 1){
            console.log("是直播广告")
            // 第一步：等待15到20秒
            var waitTime = randomDelay(45, 60);
            console.log("步骤1: 等待 " + waitTime + " 秒");
            sleep(waitTime * 1000);

            // 第二步：点击评论输入框
            console.log("步骤2: 点击评论输入框");
            if (click("说点什么...")) {
                console.log("✓ 找到并点击评论输入框");
                sleep(1000);
            } else {
                console.log("✗ 未找到评论输入框，尝试OCR识别");
                if (clickByOCR(['说点什么', '发条评论'], { maxAttempts: 2, waitTime: 2000 })) {
                    console.log("✓ 通过OCR找到并点击评论输入框");
                    sleep(1000);
                } else {
                    console.log("✗ 未找到评论输入框，跳过评论");
                }
            }

            // 第三步：输入评论内容
            console.log("步骤3: 输入评论内容");
            var comments = ['主播好', '666', '主播好，谢谢分享！'];
            var randomComment = comments[Math.floor(Math.random() * comments.length)];
            if (this.inputText(randomComment)) {
                console.log("✓ 评论输入成功");
                sleep(1000);
            }

            // 第四步：发送评论（点击发送按钮或按回车）
            console.log("步骤4: 发送评论");
            // 尝试查找发送按钮
            var sendBtn = text('发送').findOne(500);
            if (sendBtn) {
                console.log("✓ 找到发送按钮，点击");
                clickByUiObject(sendBtn);
                sleep(500);
            } else {
                // 如果没有发送按钮，按回车键发送
                console.log("未找到发送按钮，尝试直接点击发送");
                click("发送");
                sleep(1000);
            }

            // 第五步：连续快速点击屏幕中间随机10到15次
            console.log("步骤5: 连续点击屏幕中间");
            var clickCount = randomDelay(10, 15);
            console.log("将点击 " + clickCount + " 次");
            var centerX = device.width / 2;
            var centerY = device.height / 2;

            for (var i = 0; i < clickCount; i++) {
                // 随机偏移一点位置
                var offsetX = this._randomInt(-50, 50);
                var offsetY = this._randomInt(-50, 50);
                click(centerX + offsetX, centerY + offsetY);
                sleep(100);  // 快速点击，间隔100ms
            }
            console.log("✓ 连续点击完成");
            ret = this.waitAndBackUntilClaimAppears();
            if (!ret){
                console.log("准备直接跳过,进行下一轮开包。")
                return false;
            }
            return true;
        }
        else if (CONFIG.Ad == 0){
            console.log("是普通广告。")
            //先判断是否有弹窗，有则关闭！
            if (id("navi_half_page_right").findOne(1000)){
                console.log("检测到广告弹窗，尝试关闭");
                id("navi_half_page_right").findOne().click();
                sleep(1000);
            }
            // 随机等待10-25秒,再观看过程中，每3秒向上划动屏幕一次，防止广告静止
            var watchTime = randomDelay(CONFIG.minAdWatchTime, CONFIG.maxAdWatchTime);
            console.log("步骤4: 观看广告 " + Math.floor(watchTime / 1000) + " 秒");
            var elapsed = 0;
            var interval = 3000; // 每3秒划动一次
            while (elapsed < watchTime) {
                sleep(Math.min(interval, watchTime - elapsed));
                swipeUp();
                elapsed += interval;
            }
            ret = this.waitAndBackUntilClaimAppearsForNormalVideo();
            if (!ret){
                console.log("准备直接跳过,进行下一轮开包。")
                return false;
            }
            return true;
        }
        else if (CONFIG.Ad == 2){
            console.log("是短剧广告")
            //在屏幕中间点一下，暂停短剧播放！软后等待10-20秒，就结束。
            sleep(2000)
            click(device.width / 2, device.height / 2);
            var waitTime = randomDelay(10, 20);
            console.log("步骤1: 等待 " + waitTime + " 秒");
            sleep(waitTime * 1000);
            ret = this.waitAndBackUntilClaimAppearsForNormalVideo();
            if (!ret){
                console.log("准备直接跳过,进行下一轮开包。")
                return false;
            }
            return true;
        }
        else if (CONFIG.Ad == 3){
            console.log("是游戏广告")
            //直接下一个
            var waitTime = randomDelay(5, 8);
            sleep(waitTime * 1000);
            return true;
        }
        else if (CONFIG.Ad == 4){
            console.log("是咨询广告")
            //直接下一个
            click('输入消息');
            // 输入随机文本：您好，我对您的产品很感兴趣，想了解更多信息。
            var inquiries = ['您好，我对您的产品很感兴趣，想了解更多信息。', '请问报价？', '能否进一步介绍一下？'];
            var randomInquiry = inquiries[Math.floor(Math.random() * inquiries.length)];
            if (this.inputText(randomInquiry)) {
                console.log("✓ 咨询信息输入成功");
                sleep(1000);
            }
            var waitTime = randomDelay(2, 5);
            sleep(waitTime * 1000);
            // 点击发送
            console.log("步骤2: 发送咨询信息");
            if(sendBtn = id("send_btn").findOne(1000)){
                clickByUiObject(sendBtn);
                console.log("✓ 点击发送按钮");
            }
            sleep(waitTime * 1000);
            console.log("关闭咨询界面");
            if (closeChatButton = id("navi_half_page_right").findOne(1000)){
                console.log("✓ 找到关闭按钮，点击");
                clickByUiObject(closeChatButton);
                sleep(1000);
            }
            return true;
        }
    } catch (error) {
        console.error("观看广告失败:", error.message);
        return false;
    }
}

/**
 * 输入文本（使用剪贴板粘贴，支持任何输入法）
 */
KuaishouWidget.prototype.inputText = function(inputTextValue) {
    try {
        console.log("输入文本: " + inputTextValue);
        pasteText(inputTextValue);
        console.log("✓ 文本输入完成");
        sleep(500);
        return true;
    } catch (error) {
        console.error("输入文本失败:", error.message);
        return false;
    }
};

/**
 * 私有方法：生成随机整数
 */
KuaishouWidget.prototype._randomInt = function(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
};

// ==================== 开包业务逻辑 ====================

/**
 * 判断是否在开包界面
 */
KuaishouWidget.prototype.isInPackageOpenView = function() {
    if(id("video_countdown").exists()){
        console.log("✓ 在开包界面");
        return true;
    }
    console.log("不在开包界面");
    return false;
};

/**
 * 等待'领取'控件出现
 */
KuaishouWidget.prototype.waitForClaimButton = function() {
    console.log("等待'领取'控件出现...");
    var maxWaitTime = 40 * 1000;  // 最多等待40秒
    var startTime = Date.now();
    
    while (Date.now() - startTime < maxWaitTime) {
        img = images.captureScreen();
        var results = ocr.detect(img);
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            // console.log("OCR识别结果: \"" + resultText + "\"");
            if (resultText.indexOf("已戌功领取") !== -1) {
                console.log("✓ '领取'控件已出现: \"" + resultText + "\"");
                img.recycle();
                return true;
            }
            if (resultText.indexOf("已成功领取") !== -1) {
                console.log("✓ '领取'控件已出现: \"" + resultText + "\"");
                img.recycle();
                return true;
            }
        }
        img.recycle();
        sleep(500);
    }

    console.log("✗ 等待超时，'领取'控件未出现");
    return false;
};

/**
 * 点击屏幕中间进入广告详情界面
 */
KuaishouWidget.prototype.clickScreenCenter = function() {
    try {
        var centerX = device.width / 2;
        var centerY1 = device.height / 1.7;
        var centerY2 = device.height / 1.5;
        var centerY3 = device.height / 1.3;
        var centerY4 = device.height / 1.1;
        console.log("点击屏幕中心: (" + centerX + ", " + centerY1 + ")");
        console.log("点击屏幕中心: (" + centerX + ", " + centerY2 + ")");
        console.log("点击屏幕中心: (" + centerX + ", " + centerY3 + ")");
        console.log("点击屏幕中心: (" + centerX + ", " + centerY4 + ")");
        click(centerX, centerY1);
        click(centerX, centerY2);
        click(centerX, centerY3);
        click(centerX, centerY4);
        sleep(1000);
        return true;
    } catch (error) {
        console.error("点击屏幕中心失败:", error.message);
        return false;
    }
};

/**
 * 判断是否成功进入广告详情界面
 */
KuaishouWidget.prototype.isInAdDetailView = function() {
    // 判断条件：id("iv_back")存在 或 "广告"文本不存在
    var hasBackButton = id("iv_back").exists();
    var noAdText = !id("video_countdown").exists();

    if (hasBackButton || noAdText) {
        console.log("✓ 成功进入广告详情界面");
        return true;
    }
    console.log("✗ 未进入广告详情界面");
    return false;
};


/**
 * 等待并返回，直到'领取'控件出现
 */
KuaishouWidget.prototype.waitAndBackUntilClaimAppearsForNormalVideo = function() {
    console.log("执行waitAndBackUntilClaimAppearsForNormalVideo方法");
    // 先确定当前是否在快手应用内：
    sleep(1000);
    if (currentPackage() != "com.kuaishou.nebula") {
        console.log("✗ 当前不在快手应用内，请先打开快手应用");
        if(launchApp("快手极速版")){
            console.log("✓ 已回到快手应用");
        }
    }
    var maxAttempts = 6;  // 最多尝试10次返回

    for(var i = 0; i < maxAttempts; i++) {
        this.pressBack();
        if(detectByOcrIfOneExist(['退出', '回到', '放弃', '离开'])){
            clickByOCR(['退出', '回到', '放弃', '离开']);
            sleep(1000);
            this.pressBack();
        }


        if(detectByOcrIfOneExist(['已成功'])){
            console.log("✓ '领取'控件已再次出现");
            return true;
        }

        if(detectByOcrIfOneExist(['后可领取'], {maxAttempts: 1})){
            console.log("✗ 还未到领取时间，直接开启新一轮开包。");
            return false;
        }

        if(detectByOcr(['去赚钱', '首页'], {maxAttempts: 1})){
            console.log("✗ 已返回到首页，点击赚钱界面并且结束。");
            clickByOCR(['去赚钱'], {maxAttempts: 1});
            return false;
        }
    }


    console.log("✗ 返回多次后仍未找到'领取'控件");
    return false;
};



/**
 * 等待并返回，直到'领取'控件出现
 */
KuaishouWidget.prototype.waitAndBackUntilClaimAppears = function() {
    console.log("执行waitAndBackUntilClaimAppears方法");
    // 先确定当前是否在快手应用内：
    sleep(1000);
    if (currentPackage() != "com.kuaishou.nebula") {
        console.log("✗ 当前不在快手应用内，请先打开快手应用");
        if(launchApp("快手极速版")){
            console.log("✓ 已回到快手应用");
        }
    }
    var maxAttempts = 6;  // 最多尝试6次返回

    for(var i = 0; i < maxAttempts; i++) {
        this.pressBack();

        if(detectByOcrIfOneExist(['退出', '回到', '放弃', '离开'])){
            clickByOCR(['退出', '回到', '放弃', '离开']);
        }

        if(detectByOcrIfOneExist(['领取奖励', '领福利', '看广告赚钱', '已成功'])){
            console.log("✓ '领取'控件已再次出现");
            return true;
        }

        if(detectByOcrIfOneExist(['后可领取'], {maxAttempts: 1})){
            console.log("✗ 还未到领取时间，直接开启新一轮开包。");
            return false;
        }

        if(detectByOcrIfOneExist(['继续观看'])){
            console.log("继续观看广告，等待广告结束再次尝试领取。");
            clickByOCR(['继续观看'], {maxAttempts: 1});
            return false;
        }

        if(detectByOcr(['去赚钱', '首页'], {maxAttempts: 1})){
            console.log("✗ 已返回到首页，点击赚钱界面并且结束。");
            clickByOCR(['去赚钱'], {maxAttempts: 1});
            return false;
        }
    }
    console.log("✗ 返回多次后仍未找到'领取'控件");
    return false;
};

/**
 * 点击'领取'控件
 */
KuaishouWidget.prototype.clickClaimButton = function() {
    try {
        if(clickByOCR(['已戌功领取', '已成功领取'], { maxAttempts: 2, waitTime: 2000 })) {
            console.log("✓ 找到'领取'控件，点击成功");
            sleep(1000);
            return true;
        }
        console.log("✗ 未找到'领取'控件");
        return false;
    } catch (error) {
        console.error("点击'领取'控件失败:", error.message);
        return false;
    }
};

/**
 * 点击'领取奖励'控件
 */
KuaishouWidget.prototype.clickClaimRewardButton = function() {
    try {
        if(clickByOCR(['领取奖励'], { maxAttempts: 2, waitTime: 2000 })) {
            console.log("✓ 找到'领取奖励'控件，点击成功");
            sleep(1000);
            return true;
        }
        console.log("✗ 未找到'领取奖励'控件");
        return false;
    } catch (error) {
        console.error("点击'领取奖励'控件失败:", error.message);
        return false;
    }
};

/**
 * 完整的开包流程
 */
KuaishouWidget.prototype.openPackage = function() {
    console.log("\n========== 开始新一轮开包 ==========");
    Ad = null; // 初始化Ad
    // 如果有宝箱领取金币则点击宝箱.
    // 先用OCR识别点击。
    if(clickByOCR(['已成功领取'], { maxAttempts: 1, waitTime: 2000 })) {
        ret = clickByOCR(['领取奖励'], { maxAttempts: 1});
        if(ret){
            console.log("成功完成开头的点击成功领取并且收下奖励。");
            return true;
        }else{
            console.log("没有找到领取奖励按钮，可能已经领取过了。");
            return false;
        }
    }
    if (clickByOCR(['领取奖励', '领福利','看广告赚钱'], { maxAttempts: 1, waitTime: 2000 })) {
        console.log("开始领取奖励！！！");
    }
    sleep(2000);
    if (detectByOcrIfOneExist(['说点什么', '关注', '更多直播'], { maxAttempts: 1, waitTime: 2000 })) {
        // 是直播界面的广告,用直播的方式处理后续
        CONFIG.VideoStatus = 1;
    }
    else{
        // 是普通的广告,用视频的方式处理后续
        CONFIG.VideoStatus = 0;
    }
    if (CONFIG.VideoStatus == 0){
        console.log("当前为视频开包模式");
        if(detectByOcr(['领取','金币']) || textContains('已成功领取').exists()){
            maxWaitTime = 45 * 1000;
            startTime = Date.now();
            while(Date.now() - startTime < maxWaitTime){
                if(detectByOcr(['成功'])){
                    sleep(3000);
                    console.log("等待完成，可以点击领取金币了！！")
                    if (detectByOcrIfOneExist(['剧', '动漫'], {maxAttempts: 1})){
                        Ad = 2;
                    }
                    else if (detectByOcrIfOneExist(['游戏', '玩'], {maxAttempts: 1})){
                        Ad = 3;
                    }
                    //第一步，先点击进入广告详情，等待一段时间：
                    if(Ad != 3){
                        this.clickScreenCenter();
                    }
                    ret = this.watchAd(Ad);
                    if (!ret){
                        console.log("✗ 开包失败，跳过本轮");
                        return false;
                    }

                    // 第二步，等待'领取'控件出现并点击：
                    sleep(1000);
                    if(clickByOCR(['成功'])){ 
                        console.log("✓ 开包完成！");
                        return true;
                    }
                }
            }
            this.waitAndBackUntilClaimAppears();
            return false;
        }
        else{
            console.log("没有进入开包页面！！！");
            return false;
        }
        // 第一步：判断是否在开包界面

    }
    else{
        console.log("当前为直播开包模式");
        // 直播开包
        Ad = 1;
        if(this.watchAd(Ad)){
            console.log("✓ 直播开包完成！");
            return true;
        }
        console.log("✗ 直播开包失败");
        return false;
    }
}

/**
 * 开始开包（主循环）
 */
function startOpenPackage() {
    var widget = new KuaishouWidget();
    var startTime = Date.now();
    var successCount = 0;
    var totalCount = 0;

    console.log("开始开包，持续运行 " + (CONFIG.runDuration / 60000) + " 分钟");

    while (Date.now() - startTime < CONFIG.runDuration) {
        totalCount++;
        
        // 执行开包流程
        if (widget.openPackage()) {
            successCount++;
        }

        // 等待一段时间再进行下一轮
        console.log("等待3秒后进行下一轮...");
        sleep(3000);

        // 检查剩余时间
        var remainingTime = CONFIG.runDuration - (Date.now() - startTime);
        console.log("剩余时间: " + Math.floor(remainingTime / 1000) + " 秒");

        if (remainingTime < 60000) {
            console.log("剩余时间不足1分钟，准备结束");
            break;
        }
    }

    console.log("开包完成！成功: " + successCount + "/" + totalCount);
}

/**
 * 主函数
 */
function main() {
    console.log("=== 快手开包开始 ===");
    console.show();

    // 检查权限
    if (!checkPermissions()) {
        showFloatyTip("请先开启无障碍权限！", 3000);
        return;
    }

    showFloatyTip("正在执行", 3000);
    sleep(3000);

    // 开始开包
    startOpenPackage();

    console.log("=== 快手开包完成 ===");
    showFloatyTip("开包完成！", 3000);
}

// 执行主函数
main();

//测试
// var widget = new KuaishouWidget();
// widget.clickScreenCenter();
// widget.watchAd();
