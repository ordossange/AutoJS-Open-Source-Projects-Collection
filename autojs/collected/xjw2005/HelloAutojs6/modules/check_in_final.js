// ========== 应用包名配置 ==========
const APP_CONFIGS = {
    DOUYIN: {
        name: '抖音极速版',
        package: 'com.ss.android.ugc.aweme.lite',
        navigateSelectors: [
            { type: 'desc', value: '任务' },
            { type: 'text', value: '赚钱' },
            { type: 'desc', value: '赚钱' },
            { type: 'id', value: 'f8h' },
            { type: 'id', value: 'f4s' },
            { type: 'complex', selector: () => className("android.widget.RelativeLayout").desc(" 标签").findOne(1000) },
            { type: 'collection', selector: () => className("android.widget.FrameLayout").depth(12).indexInParent(0).enabled(true).focused(false).find(1000) }
        ],
        checkInOCR: ["去签到", "签到领", "签到領", "立即签到", "领今日奖励", "继续领"],
        navigateOCR: ["赚钱"],
        initialDelay: 8000,
        hasSwipe: true,
        popupSelector: () => className("android.widget.ImageView").depth(21).findOne(1000)
    },
    DOUYIN_NORMAL: {
        name: '抖音',
        package: 'com.ss.android.ugc.aweme',
        navigateSelectors: [
            { type: 'collection', selector: () => className("android.widget.FrameLayout").depth(12).indexInParent(0).enabled(true).focused(false).find(1000) },
            { type: 'desc', value: '任务' },
            { type: 'text', value: '赚钱' },
            { type: 'desc', value: '赚钱' },
            { type: 'id', value: 'f8h' },
            { type: 'id', value: 'f4s' },
            { type: 'complex', selector: () => className("android.widget.RelativeLayout").desc(" 标签").findOne(1000) },
            
        ],
        checkInOCR: ["去签到", "签到领", "签到領", "立即签到", "领今日奖励", "继续领"],
        navigateOCR: ["赚钱"],
        initialDelay: 8000,
        hasSwipe: true,
        popupSelector: () => className("android.widget.ImageView").depth(21).findOne(1000)
    },
    HONGGUO_DUANJU: {
        name: '红果短剧',
        package: 'com.phoenix.read',
        navigateSelectors: [
            { type: 'desc', value: '任务' },
            { type: 'text', value: '赚钱' },
            { type: 'desc', value: '赚钱' },
            { type: 'id', value: 'f8h' },
            { type: 'id', value: 'f4s' },
            { type: 'complex', selector: () => className("android.widget.RelativeLayout").desc(" 标签").findOne(1000) },
            { type: 'collection', selector: () => className("android.widget.FrameLayout").depth(12).indexInParent(0).enabled(true).focused(false).find(1000) }
        ],
        checkInOCR: ["去签到", "签到领", "签到領", "立即签到", "领今日奖励", "继续领"],
        navigateOCR: ["赚钱"],
        initialDelay: 8000,
        hasSwipe: true,
        popupSelector: () => className("android.widget.ImageView").depth(21).findOne(1000)
    },
    XIGUA: {
        name: '西瓜视频',
        package: 'com.ss.android.article.video',
        navigateSelectors: [
            { type: 'desc', value: '任务' },
            { type: 'text', value: '赚钱' },
            { type: 'desc', value: '赚钱' },
            { type: 'id', value: 'f8h' },
            { type: 'id', value: 'f4s' },
            { type: 'complex', selector: () => className("android.widget.RelativeLayout").desc(" 标签").findOne(1000) },
            { type: 'collection', selector: () => className("android.widget.FrameLayout").depth(12).indexInParent(0).enabled(true).focused(false).find(1000) }
        ],
        checkInOCR: ["去签到", "签到领", "签到領", "立即签到", "领今日奖励", "继续领"],
        navigateOCR: ["赚钱"],
        initialDelay: 8000,
        hasSwipe: true,
        popupSelector: () => className("android.widget.ImageView").depth(21).findOne(1000)
    },
    FANQIE: {
        name: '番茄小说',
        package: 'com.dragon.read',
        navigateSelectors: [
            { type: 'text', value: '赚钱' },
            { type: 'id', value: 'e_2' }
        ],
        checkInOCR: ["签到领金币", "立即签到", "去签到"],
        navigateOCR: ["赚钱", "点击赚钱", "开宝箱"],
        initialDelay: 6000,
        hasSwipe: false,
        popupSelector: () => {
            return className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(298).clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(15).clickable(true).findOne(1000) ||
                className("android.widget.ImageView").indexInParent(1).clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(34).clickable(true).findOne(1000) ||
                id("f_w").clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(266).clickable(true).findOne(1000);
        }
    },
    FANQIE_CHANGTING: {
        name: '番茄畅听音乐',
        package: 'com.xs.fm.lite',
        navigateSelectors: [
            { type: 'text', value: '赚钱' },
            { type: 'id', value: 'e_2' },
            { type: 'id', value: 'e9r' }
        ],
        checkInOCR: ["签到领金币", "立即签到", "去签到"],
        navigateOCR: ["赚钱", "领现金","点击赚钱", "开宝箱"],
        initialDelay: 6000,
        hasSwipe: false,
        popupSelector: () => {
            return className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(298).clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(15).clickable(true).findOne(1000) ||
                className("android.widget.ImageView").indexInParent(1).clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(34).clickable(true).findOne(1000) ||
                id("f_w").clickable(true).findOne(1000) ||
                className("com.lynx.tasm.behavior.ui.LynxFlattenUI").indexInParent(266).clickable(true).findOne(1000);
        }
    },
    KUAISHOU: {
        name: '快手极速版',
        package: 'com.kuaishou.nebula',
        navigateSelectors: [
            { type: 'desc', value: '去赚钱' },
            { type: 'id', value: 'pendant_mask_bg' }
        ],
        checkInOCR: ["立即签到", "去签到", "签到领"],
        navigateOCR: ["去赚钱"],
        initialDelay: 10000,
        hasSwipe: false,
        popupSelector: () => null
    },
    KUAISHOU_NORMAL: {
        name: '快手',
        package: 'com.smile.gifmaker',
        navigateSelectors: [
            { type: 'desc', value: '去赚钱' },
            { type: 'id', value: 'pendant_mask_bg' }
        ],
        checkInOCR: ["立即签到", "去签到", "签到领"],
        navigateOCR: ["去赚钱"],
        initialDelay: 10000,
        hasSwipe: false,
        popupSelector: () => null
    }
};

// ========== 核心工具函数 ==========

/**
 * 关闭应用（通过最近任务列表）
 */
function closeByRecents() {
    try {
        setScreenMetrics(device.width, device.height);
        console.log("返回主屏幕...");
        home();
        sleep(3000);
        
        console.log("打开最近任务列表...");
        recents();
        sleep(1000);
        
        const clearButton = text("清除").findOne(3000) || id('clearbox').findOne(1000) || id('clearAnimView').findOne(1000) || id('memory_info').findOne(1000);
        if (clearButton) {
            console.log("找到清除按钮，执行清除操作...");
            clickByUiObject(clearButton);
            sleep(800);
            console.log("✓ 应用已通过最近任务清除");
        } else {
            console.log("未找到清除按钮，跳过清除操作");
        }
        return true;
    } catch (error) {
        console.error("关闭应用错误:", error);
        try { home(); } catch (e) {}
        return false;
    }
}

/**
 * 点击控件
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
 * 启动应用
 */
function launchApp(appPackage, appName) {
    console.log(`正在启动 ${appName} (${appPackage})...`);
    try {
        closeByRecents();
        console.log(`等待3秒后启动应用...`);
        sleep(3000);
        
        const success = app.launch(appPackage);
        if (success) {
            console.log(`✓ ${appName} 启动成功`);
            sleep(3000);
            return true;
        } else {
            console.log(`✗ ${appName} 启动失败`);
            return false;
        }
    } catch (error) {
        console.error("启动应用错误:", error);
        return false;
    }
}

/**
 * OCR识别并点击
 */
function clickByOCR(targetText, options = {}) {
    const maxAttempts = options.maxAttempts || 2;
    const waitTime = options.waitTime || 4000;
    
    console.log(`开始OCR识别: [${targetText.join(', ')}]`);
    
    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }
    
    let willingToClick = [];
    for (let attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log(`第 ${attempt} 次尝试OCR`);
        sleep(5000);
        willingToClick = [];

        let img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        
        let results = ocr.detect(img);
        img.recycle();
        
        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }
        
        // 查找目标文字
        for (let result of results) {
            let text = result.text || result.label || "";
            for (let target of targetText) {
                if (text.includes(target)) {
                    willingToClick.push(result);
                    console.log(`找到目标: "${text}"`);
                }
            }
        }
        
        // 点击所有找到的目标
        for(let i = 0; i < willingToClick.length; i++) {
            let bounds = willingToClick[i].bounds;
            if (bounds) {
                let centerX = bounds.centerX();
                let centerY = bounds.centerY();
                
                console.log(`点击坐标: (${centerX}, ${centerY})`);
                click(centerX, centerY);
                sleep(waitTime);
                
                // 验证：检查目标是否消失
                let verifyImg = images.captureScreen();
                let verifyResults = ocr.detect(verifyImg);
                verifyImg.recycle();
                
                let stillExists = false;
                if (verifyResults) {
                    for (let verifyResult of verifyResults) {
                        let verifyText = verifyResult.text || verifyResult.label || "";
                        for (let target of targetText) {
                            if (verifyText.includes(target)) {
                                stillExists = true;
                                break;
                            }
                        }
                        if(stillExists) break;
                    }
                }
                
                if (!stillExists) {
                    console.log("✓ 点击成功，目标已消失");
                    return true;
                } else {
                    console.log("⚠ 目标仍存在，可能点击失败");
                    if(attempt === 2) {
                        console.log("可能已经成功签到，只是还有相关文本残留");
                        return true;
                    }
                }
            }
        }
    }
    sleep(2000);
    console.log("未找到目标文字");
    return false;
}

/**
 * 向上滑动（小距离）
 */
function swipeUp(duration = 200, ratio = 0.2) {
    const x = device.width / 2;
    const y_start = device.height * 0.7;
    const y_end = device.height * (0.7 - ratio);
    return swipe(x, y_start, x, y_end, duration);
}

/**
 * 关闭应用特定弹窗
 */
function closeAppPopup(config) {
    try {
        const popupCloseButton = config.popupSelector();
        if (popupCloseButton) {
            console.log(`✓ 找到${config.name}的特殊弹窗，准备关闭`);
            for(let i = 0; i < 2; i++) {
                clickByUiObject(popupCloseButton);
                sleep(500);
            }
            return true;
        }
        return false;
    } catch (error) {
        console.error("关闭弹窗错误:", error);
        return false;
    }
}

// ========== 核心业务函数 ==========

/**
 * 导航到签到页面
 */
function navigateToCheckInPage(config) {
    const maxAttempts = 2;
    const attemptTimeout = 15000;
    const initialDelay = config.initialDelay;
    const findInterval = 1000;
    
    console.log(`navigateToCheckInPage - 开始导航到${config.name}签到页面`);
    console.log(`配置: 最大尝试${maxAttempts}次, 每次超时${attemptTimeout}ms, 初始延迟${initialDelay}ms`);
    
    // 初始等待
    sleep(initialDelay);
    
    // 多次尝试查找并点击导航按钮
    for (let attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log(`第 ${attempt}/${maxAttempts} 次尝试查找导航按钮`);
        
        const startTime = Date.now();
        
        while (Date.now() - startTime < attemptTimeout) {
            try {
                const targetWidget = [];
                
                // 根据配置查找控件
                for (let selector of config.navigateSelectors) {
                    let foundWidget = null;
                    
                    if (selector.type === 'desc') {
                        foundWidget = desc(selector.value).findOne(1000);
                    } else if (selector.type === 'text') {
                        foundWidget = text(selector.value).findOne(1000);
                    } else if (selector.type === 'id') {
                        foundWidget = id(selector.value).findOne(1000);
                    } else if (selector.type === 'complex') {
                        foundWidget = selector.selector();
                    } else if (selector.type === 'collection') {
                        const collection = selector.selector();
                        if (collection && !collection.empty()) {
                            for (let i = 0; i < collection.size(); i++) {
                                targetWidget.push(collection.get(i));
                            }
                        }
                    }
                    
                    if (foundWidget) {
                        targetWidget.push(foundWidget);
                    }
                }
                
                if (targetWidget.length > 0) {
                    // 点击所有找到的控件
                    let clickResult = false;
                    for(let i = 0; i < targetWidget.length; i++) {
                        if(targetWidget[i]) {
                            clickResult = clickByUiObject(targetWidget[i]) || clickResult;
                        }
                    }
                    if (clickResult) {
                        console.log("✓ 成功点击按钮, 等待页面跳转...");
                        sleep(2000);
                        console.log("✓ 导航成功");
                        return true;
                    }
                } else {
                    console.log("未找到目标按钮, 继续查找...");
                }
                
                sleep(findInterval);
                
            } catch (error) {
                console.error(`查找按钮时出错: ${error.message}`);
                sleep(findInterval);
            }
        }
        
        // 单次尝试超时，尝试OCR
        if (attempt < maxAttempts) {
            console.log(`尝试OCR识别导航按钮: [${config.navigateOCR.join(', ')}]...`);
            if (clickByOCR(config.navigateOCR)) {
                console.log("✓ 通过OCR成功点击导航按钮");
                sleep(2000);
                return true;
            }
        }
        
        console.log(`✗ 第 ${attempt} 次尝试超时 (${attemptTimeout}ms)`);

        // 先关闭可能的弹窗（番茄需要）
        console.log("关闭可能的弹窗（番茄需要）");
        closeAppPopup(config);
    

    }
    
    console.log(`✗ 导航失败: 经过${maxAttempts}次尝试后仍未找到导航按钮`);
    return false;
}

/**
 * 执行签到操作
 */
function performCheckIn(config) {
    console.log(`performCheckIn - 开始执行${config.name}签到`);
    
    try {
        // 最多尝试2次查找签到按钮
        for (let i = 0; i < 2; i++) {
            console.log(`第 ${i + 1}/2 次尝试点击签到按钮`);
            
            // 1. 优先使用OCR识别签到按钮
            console.log(`→ 尝试使用OCR识别签到按钮: [${config.checkInOCR.join(', ')}]...`);
            if (clickByOCR(config.checkInOCR)) {
                console.log("✓ 通过OCR成功点击签到按钮");
                sleep(2000);
                return true;
            }
            
            // 2. 如果失败，关闭特殊弹窗
            closeAppPopup(config);
            
            // 3. 如果支持滑动，稍微向上划
            if (config.hasSwipe) {
                swipeUp();
            }
        }
        
        console.log("✗ 签到失败：经过2次尝试后仍未找到或成功点击签到按钮");
        return false;
        
    } catch (error) {
        console.error(`✗ ${config.name}签到错误:`, error);
        return false;
    }
}

/**
 * 执行完整的签到流程
 */
function executeCheckIn(appConfig) {
    console.log(`\n========== 开始 ${appConfig.name} 签到 ==========`);
    
    const result = {
        app: appConfig.name,
        success: false,
        message: "",
        timestamp: new Date().toISOString()
    };
    
    try {
        // 1. 启动应用
        if (!launchApp(appConfig.package, appConfig.name)) {
            result.message = `启动 ${appConfig.name} 应用失败`;
            console.error(result.message);
            return result;
        }
        
        // 2. 导航到签到页面
        const navSuccess = navigateToCheckInPage(appConfig);
        if (!navSuccess) {
            result.message = "导航到签到页面失败";
            console.error(result.message);
            closeByRecents();
            return result;
        }
        
        // 3. 执行签到
        const checkInSuccess = performCheckIn(appConfig);
        
        if (checkInSuccess) {
            result.success = true;
            result.message = "签到成功";
            console.log(`✓ ${appConfig.name}签到完成`);
        } else {
            result.message = "签到失败";
            console.log(`✗ ${appConfig.name}签到失败`);
        }
        
        closeByRecents();
        
    } catch (error) {
        console.error(`签到流程错误:`, error);
        closeByRecents();
        result.message = `签到流程错误: ${error.message}`;
    }
    
    console.log(`========== ${appConfig.name} 签到结束 ==========\n`);
    return result;
}

/**
 * 执行所有应用的签到
 */
function executeAllCheckIns() {
    console.log("\n===============================================");
    console.log("       开始执行自动签到任务");
    console.log("===============================================\n");
    
    auto.waitFor();
    console.show();
    // 定义所有待签到应用
    const apps = [
        APP_CONFIGS.DOUYIN,
        APP_CONFIGS.DOUYIN_NORMAL,
        APP_CONFIGS.HONGGUO_DUANJU,
        APP_CONFIGS.XIGUA,
        APP_CONFIGS.FANQIE,
        APP_CONFIGS.FANQIE_CHANGTING,
        APP_CONFIGS.KUAISHOU,
        APP_CONFIGS.KUAISHOU_NORMAL
    ];
    
    const results = [];
    
    // ========== 第一轮签到 ==========
    console.log("============ 第一轮签到开始 ============\n");
    
    for (let i = 0; i < apps.length; i++) {
        let app = apps[i];
        let result = executeCheckIn(app);
        results.push(result);
        
        // 应用之间间隔3秒（最后一个不需要）
        if (i < apps.length - 1) {
            sleep(3000);
        }
    }
    
    console.log("\n============ 第一轮签到结束 ============\n");

    // ========== 第二轮重试 ==========
    console.log("============ 第二轮重试开始 ============\n");
    
    let hasRetry = false;
    for (let i = 0; i < apps.length; i++) {
        if (!results[i].success) {
            hasRetry = true;
            console.log(`重试 ${apps[i].name}...`);
            results[i] = executeCheckIn(apps[i]);
            
            // 重试之间间隔2秒
            if (i < apps.length - 1) {
                sleep(2000);
            }
        }
    }
    
    if (!hasRetry) {
        console.log("所有应用第一轮均已成功，无需重试");
    }
    
    console.log("\n============ 第二轮重试结束 ============\n");
    
    // ========== 签到汇总 ==========
    console.log("\n===============================================");
    console.log("       签到任务汇总");
    console.log("===============================================");
    
    for (let i = 0; i < apps.length; i++) {
        let status = results[i].success ? "✓ 成功" : "✗ 失败";
        console.log(`${apps[i].name}: ${status} - ${results[i].message}`);
    }
    
    console.log("===============================================\n");
    
    return results;
}

// ========== 执行入口 ==========
executeAllCheckIns();

