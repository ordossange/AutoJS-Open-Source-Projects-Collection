const DOUYIN_PACKAGE_NAME = 'com.ss.android.ugc.aweme.lite';
const DOUYIN_NORMAL_PACKAGE_NAME = 'com.ss.android.ugc.aweme';
const XIGUASHARE_PACKAGE_NAME = 'com.ss.android.article.video';

/**
 * 关闭应用（无需root权限）
 * @param {string} appPackage - 应用包名
 * @returns {boolean} 是否成功关闭
 */
function closeByRecents() {
    try {
        // 设置屏幕分辨率
        setScreenMetrics(device.width, device.height);
        
        // 返回主屏幕
        console.log("返回主屏幕...");
        home();
        sleep(3000);
        
        // 打开最近任务列表
        console.log("打开最近任务列表...");
        recents();
        sleep(1000);
        
        // 查找并点击清除按钮
        const clearButton = text("清除").findOne(3000) || id('clearbox').findOne(3000) || id('clearAnimView').findOne(3000);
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
        // 即使出错也尝试返回主屏幕
        try {
            home();
        } catch (e) {
            console.error("返回主屏幕失败:", e);
        }
        return false;
    }
}




// 点击重写：
function clickByUiObject(UiObject, timeout = 3000) {
        try {

            const bounds = UiObject.bounds();
            return click(bounds.centerX(), bounds.centerY());

        } catch (error) {
            console.error("点击失败:", error);
            return false;
        }
    }

function clickByText(text, timeout = 3000) {
    return clickByUiObject(text(text).findOne(timeout), timeout);
}

function clickById(id, timeout = 3000) {
    return clickByUiObject(id(id).findOne(timeout), timeout);
}

function clickByClassName(className, timeout = 3000) {
    return clickByUiObject(className(className).findOne(timeout), timeout);
}





/**
 * 启动应用
 * @param {string} appPackage - 应用包名
     * @returns {boolean} 是否成功启动
     */
function launchApp(appPackage) {
    console.log(`launchApp: ${appPackage}`);
    
    try {
        // 先尝试关闭应用
        closeByRecents();
        console.log(`等待3秒后启动应用...`);
        sleep(3000);
        
        // 启动应用
        console.log(`正在启动 ${appPackage}...`);
        const success = app.launch(appPackage);
            if (success) {
            console.log(`${appPackage} 应用启动成功`);
                sleep(3000); // 等待应用加载
                return true;
            } else {
            console.log(`${appPackage} 应用启动失败`);
                return false;
            }
        } catch (error) {
        console.error("启动应用错误:", error);
            return false;
        }
    }

    /**
 * 通过颜色识别检查并关闭弹窗
 * @param {Object} options - 配置选项
 * @returns {boolean} 是否检测到并处理了弹窗
 */
function checkPopup(options = {}) {
    console.log("checkPopup - 通过颜色识别检查弹窗");
    
    try {
        // 设置屏幕分辨率
        const screenWidth = options.screenWidth || device.width || 1264;
        const screenHeight = options.screenHeight || device.height || 2780;
        setScreenMetrics(screenWidth, screenHeight);
        
        // 申请截图权限
        if (!images.requestScreenCapture(false)) {
            console.error("截图权限申请失败");
            return false;
        }
        
        // 颜色配置：RGB(38,10,15) = #260A0F (可根据抖音弹窗调整)
        const targetColor = options.targetColor || '#260A0F';
        const threshold = options.threshold || 0; // 颜色容差
        
        // 搜索区域（右上角）- 可根据抖音弹窗位置调整
        const region = options.region || [
            Math.floor(screenHeight * 0.417), 
            Math.floor(screenWidth * 0.434), 
            Math.floor(screenHeight * 0.432), 
            Math.floor(screenWidth * 0.465)
        ];
        
        console.log(`搜索区域: [${region.join(', ')}]`);
        console.log(`目标颜色: ${targetColor}, 容差: ${threshold}`);
        
        // 截取屏幕
        let img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            return false;
        }
        
        // 在指定区域内搜索颜色
        let [x1, y1, x2, y2] = region;
        let regionImg = images.clip(img, x1, y1, x2 - x1, y2 - y1);
        let result = images.findColor(regionImg, targetColor, {
            threshold: threshold
        });
        
        // 释放图片资源
        regionImg.recycle();
        img.recycle();
        
        if (result) {
            // 计算实际坐标（相对于整个屏幕）
            let actualX = x1 + result.x;
            let actualY = y1 + result.y;
            
            console.log(`✓ 检测到弹窗颜色 at (${actualX}, ${actualY})`);
            console.log("执行随机点击关闭弹窗...");
            
            // 在区域内随机点击多次
            performRandomClicksInRegion(region, 10, targetColor, threshold);
            
            return true;
        } else {
            console.log("未检测到弹窗颜色");
            return false;
        }
        
    } catch (error) {
        console.error("checkPopup错误:", error);
        return false;
    }
}

/**
 * 在指定区域内随机点击多个点
 * @param {Array} region - 区域范围 [x1, y1, x2, y2]
 * @param {number} clickCount - 点击次数
 * @param {string} targetColor - 目标颜色（用于验证）
 * @param {number} threshold - 颜色容差
 */
function performRandomClicksInRegion(region, clickCount, targetColor, threshold) {
    try {
        let [x1, y1, x2, y2] = region;
        console.log(`在区域 [${x1}, ${y1}, ${x2}, ${y2}] 内随机点击 ${clickCount} 次`);
        
        for (let i = 0; i < clickCount; i++) {
            // 生成随机坐标
            let randomX = Math.floor(x1 + Math.random() * (x2 - x1));
            let randomY = Math.floor(y1 + Math.random() * (y2 - y1));
            
            console.log(`  [${i + 1}/${clickCount}] 点击: (${randomX}, ${randomY})`);
            
            // 执行点击
            let success = click(randomX, randomY);
            if (!success) {
                console.log("    click失败，尝试press...");
                press(randomX, randomY, 100);
            }
            
            sleep(300);
            // 验证颜色是否还存在
            let verifyImg = images.captureScreen();
            if (verifyImg) {
                let regionImg = images.clip(verifyImg, x1, y1, x2 - x1, y2 - y1);
                let result = images.findColor(regionImg, targetColor, {
                    threshold: threshold
                });
                let stillExists = (result !== null);
                
                regionImg.recycle();
                verifyImg.recycle();
                
                if (!stillExists) {
                    console.log("✓ 弹窗颜色已消失，提前停止点击");
                    break;
                } else {
                    console.log("    弹窗颜色仍存在，继续点击...");
                }
            }
        }
        
        console.log("✓ 随机点击完成");
        sleep(1000);
        
    } catch (error) {
        console.error("随机点击错误:", error);
    }
}



/**
 * 使用 OCR 识别并点击包含指定文字的控件
 * @param {string} targetText - 要查找的目标文字（支持部分匹配）
 * @param {Object} options - 配置选项
 * @returns {boolean} 是否成功识别并点击
 */
function clickByOCR(targetText, options = {}) {
    const maxAttempts = options.maxAttempts || 2;
    const waitTime = options.waitTime || 4000;
    
    console.log(`开始OCR识别: [${targetText.join(', ')}]`);
    
    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }
    // let attemptResult = [];
    let willingToClick = [];
    for (let attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log(`第 ${attempt} 次尝试`);
        sleep(5000);
        // attemptResult.push(false);
        willingToClick = [];  // 每次尝试前清空待点击列表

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
        
        // 查找目标文字并点击
        for (let result of results) {
            let text = result.text || result.label || "";
            
            for (let target of targetText) {
                if (text.includes(target)) {
                    willingToClick.push(result);
                    console.log(`找到目标: "${text}"`);
                }
            }
        }
        
        for(let i = 0; i < willingToClick.length; i++) {
            let bounds = willingToClick[i].bounds;
            if (bounds) {
                let centerX = bounds.centerX();
                let centerY = bounds.centerY();
                
                console.log(`点击坐标: (${centerX}, ${centerY})`);
                click(centerX, centerY);
                // attemptResult[attempt - 1] = true;
                // if(attempt > 3 && attemptResult[attemptResult.length - 2] && attemptResult[attemptResult.length - 1] && attemptResult[attemptResult.length - 3] && attemptResult[attemptResult.length - 4]){
                //     return true;
                // }
                sleep(waitTime);
                
                // 简单验证：再次截图检查目标是否消失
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
                        if(stillExists){
                            break;
                        }
                    }
                }
                
                if (!stillExists) {
                    console.log("✓ 点击成功，目标已消失");
                    return true;
                } else {
                    console.log("⚠ 目标仍存在，可能点击失败");
                    if(attempt === 2){  // 修复：使用严格相等 === 而非赋值 =
                        console.log("可能已经成功签到，只是还有相关文本残留")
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
 * 抖音的特殊弹窗关闭按钮
 * @param {number} timeout - 超时时间（毫秒）
 * @returns {UiObject} 抖音的特殊弹窗关闭按钮
 *  特别：clickable(true) 是为了确保找到的按钮是真实显示在屏幕上了。否则会找到没显示的按钮。
*/

function douyinPopupCloseButton(timeout = 5000) {
    return className("android.widget.ImageView")
        .depth(21)
        .findOne(timeout);
}




/**
 * 向上滑动（小距离）
 * @param {number} duration - 滑动时长（毫秒），默认300
 * @param {number} ratio - 滑动距离比例（0-1），默认0.3（小距离）
 * @returns {boolean} 是否成功
 */
function swipeUp(duration = 200, ratio = 0.2) {
    const x = device.width / 2;
    const y_start = device.height * 0.7;
    const y_end = device.height * (0.7 - ratio);
    
    return swipe(x, y_start, x, y_end, duration);
}




/**
 * 执行签到操作（框架方法）
 * @returns {boolean} 是否签到成功
 */
function performCheckIn() {
    console.log("performCheckIn - 开始执行签到");
    
    try {
        // 配置弹窗检测选项
        const checkPopupOptions = {
            screenWidth: device.width,
            screenHeight: device.height,
            threshold: 0
        };

        // 最多尝试3次查找签到按钮
        for (let i = 0; i < 2; i++) {
            console.log(`第 ${i + 1}/2 次尝试点击签到按钮`);
            
            
            // 1. 尝试通过 OCR 识别"签到领"或者"奖励"并点击
            console.log("→ 尝试使用OCR识别'签到领'或者'领奖励'...");
            if (clickByOCR(["去签到", "签到领", "签到領", "立即签到", "领今日奖励", "继续领"])) {
                console.log("✓ 通过OCR成功点击签到按钮");
                sleep(2000);
                return true;
            }
            
            // 2. 如果失败，关闭抖音的特殊弹窗：
            const popupCloseButton = douyinPopupCloseButton();
            for(let i = 0; i < 2; i++) {
                if (popupCloseButton) {
                    console.log("✓ 找到抖音的特殊弹窗，准备关闭");
                    clickByUiObject(popupCloseButton);
                }
            }

            // 屏幕稍微向上划
            swipeUp();
            
        }
        
        console.log("✗ 签到失败：经过2次尝试后仍未找到或成功点击签到按钮");
        return false;
        
    } catch (error) {
        console.error("✗ 抖音签到错误:", error);
        return false;
    }
}

/**
 * 导航到签到页面
 * @param {Object} options - 配置选项
 * @param {number} options.maxAttempts - 最大尝试次数，默认2次
 * @param {number} options.attemptTimeout - 每次尝试的超时时间（毫秒），默认18秒
 * @param {number} options.initialDelay - 初始等待时间（毫秒），默认10秒
 * @param {number} options.findInterval - 查找间隔时间（毫秒），默认1秒
 * @returns {boolean} 是否成功导航
 */
function navigateToCheckInPage(options = {}) {
    const {
        maxAttempts = 2,
        attemptTimeout = 15000,
        initialDelay = 8000,
        findInterval = 1000
    } = options;
    
    console.log("navigateToCheckInPage - 开始导航到签到页面");
    console.log(`配置: 最大尝试${maxAttempts}次, 每次超时${attemptTimeout}ms, 初始延迟${initialDelay}ms`);
    
    // 初始等待,让应用完全加载
    sleep(initialDelay);
    
    // 多次尝试查找并点击导航按钮
    for (let attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log(`第 ${attempt}/${maxAttempts} 次尝试查找导航按钮`);
        
        const startTime = Date.now();
        
        // 在超时时间内持续查找
        while (Date.now() - startTime < attemptTimeout) {
            try {
                
                // 根据抖音实际UI调整选择器
                // 可能的入口：desc("任务")、text("赚钱")、text("创作者服务中心")等
                const widget = desc("任务").findOne(1000);
                const widget2 = text("赚钱").findOne(1000);
                const widget3 = desc("赚钱").findOne(1000);
                const widget4 = id("f8h").findOne(1000);
                const widget5 = id("f4s").findOne(1000);
                const widget6 = className("android.widget.RelativeLayout").desc(" 标签").findOne(1000);
                const widget7Collection = className("android.widget.FrameLayout").depth(12).indexInParent(0).enabled(true).focused(false).find(1000);
                

                // 构建目标控件数组，先添加单个控件
                const targetWidget = [widget, widget2, widget3, widget4, widget5, widget6];
                
                // 将 widget7Collection (UiObjectCollection) 中的每个 UiObject 取出来添加到数组
                if (widget7Collection && !widget7Collection.empty()) {
                    for (let i = 0; i < widget7Collection.size(); i++) {
                        targetWidget.push(widget7Collection.get(i));
                    }
                }

                //测试用：
                // console.log("targetWidget:", targetWidget);
                
                if (targetWidget.length > 0) {
                    // const widgetType = targetWidget.id();
                    // console.log(`✓ 找到目标按钮 [${widgetType}], 准备点击`);
                    
                    // 点击控件
                    for(let i = 0; i < targetWidget.length; i++) {
                        if(targetWidget[i]) {
                            const clickResult = clickByUiObject(targetWidget[i]);
                        }
                    }
                    if (clickResult) {
                        console.log("✓ 成功点击按钮, 等待页面跳转...");
                        sleep(2000);
                        console.log("✓ 导航成功");
                        return true;
                    } else {
                        console.log("✗ 点击失败, 继续尝试...");
                    }
                } else {
                    console.log("未找到目标按钮, 继续查找...");
                }
                
                // 短暂等待后继续查找
                sleep(findInterval);
                
            } catch (error) {
                console.error(`查找按钮时出错: ${error.message}`);
                sleep(findInterval);
            }
        }

        // 先尝试OCR识别"签到领"或者"奖励"，如果成功则返回。
        if (attempt < maxAttempts) {
            console.log("尝试OCR识别'任务'或者'赚钱'...");
            if (clickByOCR(["赚钱"])) {
                console.log("✓ 通过OCR成功点击导航按钮");
                sleep(2000);
                return true;
            }
            
        }
        
        // 单次尝试超时
        console.log(`✗ 第 ${attempt} 次尝试超时 (${attemptTimeout}ms)`);
        
    }
    
    console.log(`✗ 导航失败: 经过${maxAttempts}次尝试后仍未找到导航按钮`);
        return false;
    }

    /**
     * 验证签到结果（框架方法）
     * @returns {boolean} 是否签到成功
     */
function verifyCheckInResult() {
    console.log("verifyCheckInResult - 框架方法，待实现");
        
        // TODO: 实现验证签到结果的逻辑
        // 1. 检查是否出现签到成功的提示
        // 2. 检查签到状态是否已更新
        // 3. 返回签到结果
        
        return false;
    }

    /**
     * 执行完整的签到流程
 * @param {Object} options - 配置选项
 * @param {number} options.timeout - 超时时间（毫秒）
 * @param {boolean} options.autoClosePopup - 是否自动关闭弹窗
     * @returns {Object} 签到结果
     */
function executeCheckIn(appPackage = DOUYIN_PACKAGE_NAME, options = {}) {
    console.log("executeCheckIn 开始执行");
        
        const result = {
            success: false,
            message: "",
            timestamp: new Date().toISOString()
        };

        try {
        // 等待应用启动
        auto.waitFor();

            // 1. 启动应用
        if (!launchApp(appPackage)) {
            result.message = `启动 ${appPackage} 应用失败`;
                return result;
            }
        // 2. 导航到签到页面
        navigateToCheckInPage();

            // 3. 执行签到
        const checkInSuccess = performCheckIn();
            
            if (checkInSuccess) {
                result.success = true;
            result.message = "签到成功";
            closeByRecents();
            } else {
            result.message = "签到失败";
            closeByRecents();
            }

        } catch (error) {
        console.error("签到流程错误:", error);
        closeByRecents();
            result.message = `签到流程错误: ${error.message}`;
        }

    console.log("executeCheckIn 完成:", result);
        return result;
    }

    /**
     * 获取签到状态（框架方法）
     * @returns {Object} 签到状态信息
     */
function getCheckInStatus() {
    console.log("getCheckInStatus - 框架方法，待实现");
        
        // TODO: 实现获取签到状态的逻辑
        // 1. 检查今日是否已签到
        // 2. 获取签到奖励信息
        // 3. 返回签到状态
        
        return {
            hasCheckedIn: false,
            checkInDate: null,
            rewards: [],
            message: "签到状态检查功能待实现"
        };
}

/**
 * 测试抖音签到流程（带颜色弹窗检测）
 */
function testDouyinCheckIn(appPackage) {
    console.log("=== 测试：抖音签到流程（带颜色弹窗检测）===");
    
    // 确保有权限
    auto.waitFor();
    
    const result = {
        success: false,
        message: "",
        timestamp: new Date().toISOString()
    };

    try {
        // 最多尝试3次完整流程
        for (let i = 0; i < 3; i++) {
            console.log(`\n====== 第 ${i + 1}/3 次尝试完整流程 ======`);
            
            // 1. 启动应用
            if (!launchApp(appPackage)) {
                result.message = `启动 ${appPackage} 应用失败`;
                console.error(result.message);
                if (i === 2) {
                    // 最后一次尝试失败
                    return result;
                }
                continue;
            }
            
            // 2. 导航到签到页面
            const navSuccess = navigateToCheckInPage();
            if (!navSuccess) {
                console.error("导航到签到页面失败");
                closeByRecents();
                if (i === 2) {
                    result.message = "导航到签到页面失败";
                    return result;
                }
                continue;
            }

            // 3. 执行签到
            const checkInSuccess = performCheckIn();
            
            if (checkInSuccess) {
                result.success = true;
                result.message = "签到成功";
                console.log("✓ 抖音签到完成:", result);
                closeByRecents();
                return result;
            } else {
                console.error(`✗ 第 ${i + 1} 次签到尝试失败`);
                closeByRecents();
                
                if (i === 2) {
                    result.message = "签到失败：经过3次尝试后仍未成功";
                }
            }
        }
        
        // 所有尝试都失败
        console.log("✗ 抖音签到失败:", result);
        return result;

    } catch (error) {
        console.error("✗ 测试流程错误:", error);
        try {
            closeByRecents();
        } catch (e) {
            console.error("关闭应用失败:", e);
        }
        result.message = `测试流程错误: ${error.message}`;
        return result;
    }
}

/**
 * 测试关闭弹窗功能
 */
function testClosePopup() {
    console.log("=== 测试：关闭弹窗功能 ===");
    
    // 确保有权限
    auto.waitFor();
    
    try {
        // 生成checkPopup的配置
        const checkPopupOptions = {
            screenWidth: device.width,
            screenHeight: device.height,
            threshold: 0
        };
        console.log("3. 开始检测并关闭弹窗...");
        const popupDetected = checkPopup(checkPopupOptions);
        
        if (popupDetected) {
            console.log("✓ 成功检测并关闭弹窗");
        } else {
            console.log("✓ 未检测到弹窗或弹窗已关闭");
        }
        
        console.log("4. 等待5秒观察结果...");
        sleep(5000);
        
        console.log("5. 关闭应用...");
        closeByRecents();
        
        console.log("=== 测试完成 ===");
        return true;
        
    } catch (error) {
        console.error("测试过程出错:", error);
        try {
            closeByRecents();
        } catch (e) {
            console.error("关闭应用失败:", e);
        }
        return false;
    }
}

/**
 * 测试 OCR 识别功能
 * @param {string} targetText - 要识别的目标文字，默认为"签到领"
 */
function testOCR(targetText = "签到领") {
    console.log(`=== 测试：OCR识别"${targetText}" ===`);
    
    // 确保有权限
    auto.waitFor();
    
    try {
        console.log("1. 等待3秒准备...");
        sleep(3000);
        
        console.log("2. 开始OCR识别...");
        const result = clickByOCR(targetText);
        
        if (result) {
            console.log(`✓ 成功识别并点击"${targetText}"`);
        } else {
            console.log(`✗ 未能识别或点击"${targetText}"`);
        }
        
        console.log("3. 等待3秒观察结果...");
        sleep(3000);
        
        console.log("=== 测试完成 ===");
        return result;
        
    } catch (error) {
        console.error("测试过程出错:", error);
        return false;
    }
}

// 执行测试
// testDouyinCheckIn(XIGUASHARE_PACKAGE_NAME)
navigateToCheckInPage()
// performCheckIn()
// testOCR("签到领")  // 取消注释以单独测试OCR功能
// 取消注释以单独测试OCR功能
// testOCR("打开桌面提醒")