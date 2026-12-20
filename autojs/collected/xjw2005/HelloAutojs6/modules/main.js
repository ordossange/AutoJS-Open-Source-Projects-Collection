/**
 * 滑动工具类
 * 提供四个方向的滑动功能
 */
class SwipeUtils {
    // 方向配置
    static DIRECTIONS = {
        UP: { name: 'up', startPos: 0.8, endPos: 0.8, axis: 'y', direction: -1 },
        DOWN: { name: 'down', startPos: 0.2, endPos: 0.2, axis: 'y', direction: 1 },
        LEFT: { name: 'left', startPos: 0.8, endPos: 0.8, axis: 'x', direction: -1 },
        RIGHT: { name: 'right', startPos: 0.2, endPos: 0.2, axis: 'x', direction: 1 }
    };

    static SPEED = {
        QUICK: 150,
        NORMAL: 300,
        SLOW: 800
    };

    constructor(defaultDuration = SwipeUtils.SPEED.NORMAL, defaultRatio = 0.6) {
        this.defaultDuration = defaultDuration;
        this.defaultRatio = defaultRatio;
        this.screenWidth = device.width;
        this.screenHeight = device.height;
    }

    /**
     * 通用滑动方法
     * @param {Object} direction - 方向配置对象
     * @param {number} duration - 滑动时长（毫秒）
     * @param {number} ratio - 滑动距离比例（0-1）
     * @returns {boolean} 是否成功
     */
    _swipe(direction, duration = null, ratio = null) {
        const dur = duration ?? this.defaultDuration;
        const rat = ratio ?? this.defaultRatio;

        let x_start, y_start, x_end, y_end;

        if (direction.axis === 'y') {
            x_start = x_end = this.screenWidth / 2;
            y_start = this.screenHeight * direction.startPos;
            y_end = this.screenHeight * (direction.endPos + rat * direction.direction);
        } else {
            y_start = y_end = this.screenHeight / 2;
            x_start = this.screenWidth * direction.startPos;
            x_end = this.screenWidth * (direction.endPos + rat * direction.direction);
        }

        return swipe(x_start, y_start, x_end, y_end, dur);
    }

    // 基本滑动方法
    swipeUp(duration, ratio) { return this._swipe(SwipeUtils.DIRECTIONS.UP, duration, ratio); }
    swipeDown(duration, ratio) { return this._swipe(SwipeUtils.DIRECTIONS.DOWN, duration, ratio); }
    swipeLeft(duration, ratio) { return this._swipe(SwipeUtils.DIRECTIONS.LEFT, duration, ratio); }
    swipeRight(duration, ratio) { return this._swipe(SwipeUtils.DIRECTIONS.RIGHT, duration, ratio); }

    // 快速滑动
    quickSwipeUp() { return this.swipeUp(SwipeUtils.SPEED.QUICK); }
    quickSwipeDown() { return this.swipeDown(SwipeUtils.SPEED.QUICK); }
    quickSwipeLeft() { return this.swipeLeft(SwipeUtils.SPEED.QUICK); }
    quickSwipeRight() { return this.swipeRight(SwipeUtils.SPEED.QUICK); }

    // 慢速滑动
    slowSwipeUp() { return this.swipeUp(SwipeUtils.SPEED.SLOW); }
    slowSwipeDown() { return this.swipeDown(SwipeUtils.SPEED.SLOW); }

    /**
     * 连续滑动N次（通用方法）
     * @param {Function} swipeMethod - 滑动方法
     * @param {string} directionName - 方向名称（用于日志）
     * @param {number} times - 滑动次数
     * @param {number} interval - 每次滑动间隔（毫秒）
     * @returns {boolean} 是否全部成功
     */
    _swipeMultiple(swipeMethod, directionName, times, interval = 500) {
        console.log(`连续${directionName}滑动 ${times} 次`);
        let allSuccess = true;

        for (let i = 0; i < times; i++) {
            if (!swipeMethod.call(this)) allSuccess = false;
            if (i < times - 1) sleep(interval);
        }

        return allSuccess;
    }

    swipeUpMultiple(times, interval) { return this._swipeMultiple(this.swipeUp, '向上', times, interval); }
    swipeDownMultiple(times, interval) { return this._swipeMultiple(this.swipeDown, '向下', times, interval); }

    /**
     * 获取屏幕信息
     */
    getScreenInfo() {
        return {
            width: this.screenWidth,
            height: this.screenHeight,
            centerX: this.screenWidth / 2,
            centerY: this.screenHeight / 2
        };
    }

    /**
     * 设置默认参数
     */
    setDefaults(duration, ratio) {
        if (duration !== undefined) this.defaultDuration = duration;
        if (ratio !== undefined) this.defaultRatio = ratio;
        console.log(`默认参数已更新: duration=${this.defaultDuration}ms, ratio=${this.defaultRatio}`);
    }

    /**
     * 测试所有滑动方向
     */
    testAllDirections() {
        console.log("测试所有滑动方向");
        const results = {
            up: this.swipeUp(),
            down: this.swipeDown(),
            left: this.swipeLeft(),
            right: this.swipeRight()
        };
        console.log("测试结果:", results);
        return Object.values(results).every(r => r === true);
    }
}

/**
 * 点击工具类
 */
class ClickUtils {
    /**
     * 根据选择器获取元素bounds并点击中间位置
     */
    static clickBySelector(selector, timeout = 3000) {
        try {
            if (!selector.waitFor(timeout)) {
                console.log("元素未找到或超时");
                return false;
            }

            const element = selector.findOne();
            if (!element) {
                console.log("元素不存在");
                return false;
            }

            const bounds = element.bounds();
            return click(bounds.centerX(), bounds.centerY());

        } catch (error) {
            console.error("点击失败:", error);
            return false;
        }
    }

    static clickByText(text, timeout = 3000) {
        return this.clickBySelector(text(text), timeout);
    }

    static clickById(id, timeout = 3000) {
        return this.clickBySelector(id(id), timeout);
    }

    static clickByClassName(className, timeout = 3000) {
        return this.clickBySelector(className(className), timeout);
    }
}

/**
 * 弹窗处理工具类
 */
class PopupUtils {
    /**
     * 检查并关闭弹窗（待实现）
     */
    static checkAndClosePopup(timeout = 2000) {
        console.log("PopupUtils.checkAndClosePopup - 待实现");
        // TODO: 实现具体的弹窗检测和关闭逻辑
        return false;
    }

    static checkAndCloseAdPopup(timeout = 2000) {
        console.log("PopupUtils.checkAndCloseAdPopup - 待实现");
        // TODO: 实现广告弹窗检测和关闭逻辑
        return false;
    }

    static checkAndClosePermissionPopup(timeout = 2000) {
        console.log("PopupUtils.checkAndClosePermissionPopup - 待实现");
        // TODO: 实现权限请求弹窗检测和关闭逻辑
        return false;
    }
}


/**
 * 快手签到模块
 * 基于 autojs_knowledge 文档的模块导出模式
 */

const { ClickUtils, PopupUtils } = require('./utils.js');

/**
 * 快手签到类
 * 提供快手应用的签到功能框架
 */
class KuaishouCheckIn {
    /**
     * 构造函数
     * @param {Object} options - 配置选项
     * @param {number} options.timeout - 默认超时时间（毫秒）
     * @param {boolean} options.autoClosePopup - 是否自动关闭弹窗
     */
    constructor(options = {}) {
        this.timeout = options.timeout || 5000;
        this.autoClosePopup = options.autoClosePopup !== false;
        this.appName = '快手极速版'; // 
    }

    /**
     * 启动快手应用
     * @returns {boolean} 是否成功启动
     */
    launchApp(appName) {
        console.log("KuaishouCheckIn.launchApp");
        
        try {
            // 启动快手应用
            const success = app.launch(this.appName);
            if (success) {
                console.log("快手应用启动成功");
                sleep(3000); // 等待应用加载
                return true;
            } else {
                console.log("快手应用启动失败");
                return false;
            }
        } catch (error) {
            console.error("启动快手应用错误:", error);
            return false;
        }
    }

    /**
     * 检查并关闭弹窗
     * @returns {boolean} 是否处理了弹窗
     */
    checkPopup() {
        console.log("KuaishouCheckIn.checkPopup");
        
        if (!this.autoClosePopup) {
            return false;
        }
        
        // 使用工具类检查弹窗
        return PopupUtils.checkAndClosePopup(this.timeout);
    }

    /**
     * 执行签到操作（框架方法）
     * @returns {boolean} 是否签到成功
     */
    performCheckIn() {
        console.log("KuaishouCheckIn.performCheckIn - 框架方法，待实现");
        
        try {
            // TODO: 实现具体的签到逻辑
            // 1. 导航到签到页面
            // 2. 查找签到按钮
            // 3. 点击签到按钮
            // 4. 验证签到结果
            
            console.log("快手签到功能框架已就绪，等待具体实现");
            return false;
            
        } catch (error) {
            console.error("快手签到错误:", error);
            return false;
        }
    }

    /**
     * 导航到签到页面（框架方法）
     * @returns {boolean} 是否成功导航
     */
    navigateToCheckInPage() {
        console.log("KuaishouCheckIn.navigateToCheckInPage - 框架方法，待实现");
        
        // TODO: 实现导航到签到页面的逻辑
        // 1. 查找并点击"我"或"个人中心"按钮
        // 2. 查找并点击"签到"或"任务"相关入口
        // 3. 等待页面加载完成
        text("去赚钱").findOne(3000).click();
        return true;
    }

    /**
     * 查找并点击签到按钮（框架方法）
     * @returns {boolean} 是否成功点击签到按钮
     */
    clickCheckInButton() {
        console.log("KuaishouCheckIn.clickCheckInButton - 框架方法，待实现");
        
        // TODO: 实现查找并点击签到按钮的逻辑
        // 1. 使用ClickUtils.clickByText查找签到按钮
        // 2. 或者使用其他选择器查找签到按钮
        // 3. 点击签到按钮
        
        return false;
    }

    /**
     * 验证签到结果（框架方法）
     * @returns {boolean} 是否签到成功
     */
    verifyCheckInResult() {
        console.log("KuaishouCheckIn.verifyCheckInResult - 框架方法，待实现");
        
        // TODO: 实现验证签到结果的逻辑
        // 1. 检查是否出现签到成功的提示
        // 2. 检查签到状态是否已更新
        // 3. 返回签到结果
        
        return false;
    }

    /**
     * 执行完整的签到流程
     * @returns {Object} 签到结果
     */
    async executeCheckIn() {
        console.log("KuaishouCheckIn.executeCheckIn 开始执行");
        
        const result = {
            success: false,
            message: "",
            timestamp: new Date().toISOString()
        };

        try {
            // 1. 启动应用
            if (!this.launchApp()) {
                result.message = "启动快手应用失败";
                return result;
            }

            // 2. 检查并关闭弹窗
            this.checkPopup();

            // 3. 执行签到
            const checkInSuccess = this.performCheckIn();
            
            if (checkInSuccess) {
                result.success = true;
                result.message = "快手签到成功";
            } else {
                result.message = "快手签到失败";
            }

        } catch (error) {
            console.error("快手签到流程错误:", error);
            result.message = `签到流程错误: ${error.message}`;
        }

        console.log("KuaishouCheckIn.executeCheckIn 完成:", result);
        return result;
    }

    /**
     * 获取签到状态（框架方法）
     * @returns {Object} 签到状态信息
     */
    getCheckInStatus() {
        console.log("KuaishouCheckIn.getCheckInStatus - 框架方法，待实现");
        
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
}

//监听方法：
/**
 * 颜色识别弹窗监听器 - 测试版
 * RGB(38,10,15) = #260A0F
 */

/**
 * 创建颜色识别弹窗监听器（后台线程）
 * @param {Array} popupConfig - 弹窗配置列表
 * @param {Object} options - 配置选项 {width, height, clickDelay}
 * @returns {Thread} 监听器线程对象
 */
function startColorPopupListener(popupConfig, options) {
    
    console.log("启动颜色识别弹窗监听器...");
    
    let listenerThread = threads.start(function() {
        const popups = popupConfig;
        const opts = options || {};
        
        // 设置分辨率（如果提供）
        if (opts.width && opts.height) {
            console.log(`设置屏幕分辨率: ${opts.width} x ${opts.height}`);
            setScreenMetrics(opts.width, opts.height);
        }
        
        // 显示当前设备信息
        console.log(`设备分辨率: ${device.width} x ${device.height}`);
        
        // 申请截图权限
        let hasScreenCapture = false;
        try {
            if (typeof images !== 'undefined' && images.requestScreenCapture) {
                hasScreenCapture = images.requestScreenCapture(false);
                console.log("截图权限申请:", hasScreenCapture ? "成功" : "失败");
            }
        } catch (e) {
            console.error("无法申请截图权限:", e.message);
            return;
        }
        
        if (!hasScreenCapture) {
            console.error("截图权限申请失败，监听器无法运行");
            return;
        }
        
        // 上次点击时间记录，避免重复点击
        let lastClickTime = 0;
        let clickInterval = opts.clickDelay || 3000; // 默认3秒内不重复点击
        
        // 持续监听
        while (true) {
            try {
                let currentTime = Date.now();
                
                // 检查是否距离上次点击已经足够长时间
                if (currentTime - lastClickTime < clickInterval) {
                    sleep(500);
                    continue;
                }
                
                for (let popup of popups) {
                    if (popup.type === 'colorPoint') {
                        // 检测指定坐标的颜色是否匹配
                        let img = images.captureScreen();
                        if (img) {
                            let pixelColor = images.pixel(img, popup.x, popup.y);
                            img.recycle();
                            
                            if (colorsEqual(pixelColor, popup.color, popup.threshold || 10)) {
                                console.log(`✓ 检测到弹窗: ${popup.desc} at (${popup.x}, ${popup.y})`);
                                performClick(popup.x, popup.y);
                                lastClickTime = Date.now();
                                break;
                            }
                        }
                        
                    } else if (popup.type === 'color') {
                        // 在区域内搜索颜色
                        let img = images.captureScreen();
                        if (img) {
                            let result = null;
                            
                            if (popup.region && popup.region.length === 4) {
                                let [x1, y1, x2, y2] = popup.region;
                                let regionImg = images.clip(img, x1, y1, x2 - x1, y2 - y1);
                                result = images.findColor(regionImg, popup.color, {
                                    threshold: popup.threshold || 10
                                });
                                if (result) {
                                    result.x += x1;
                                    result.y += y1;
                                }
                                regionImg.recycle();
                            } else {
                                result = images.findColor(img, popup.color, {
                                    threshold: popup.threshold || 10
                                });
                            }
                            
                            img.recycle();
                            
                            if (result) {
                                console.log(`✓ 检测到弹窗: ${popup.desc} at (${result.x}, ${result.y})`);
                                performClick(result.x, result.y);
                                lastClickTime = Date.now();
                                break;
                            }
                        }
                    }
                }
                
                // 每隔1秒检查一次
                sleep(1000);
                
            } catch (error) {
                console.error("监听器错误:", error);
            }
        }
        
        /**
         * 执行点击操作（增强版）
         */
        function performClick(x, y) {
            try {
                console.log(`执行点击: (${x}, ${y})`);
                
                // 尝试多种点击方式
                let success = click(x, y);
                
                if (!success) {
                    console.log("click失败，尝试press...");
                    press(x, y, 100);
                }
                
                sleep(1000); // 等待动画
                
                // 验证点击是否成功（检查颜色是否还存在）
                sleep(500);
                let verifyImg = images.captureScreen();
                if (verifyImg) {
                    let stillExists = images.findColor(verifyImg, popups[0].color, {
                        threshold: popups[0].threshold || 10
                    });
                    verifyImg.recycle();
                    
                    if (stillExists) {
                        console.log("⚠️ 弹窗可能未关闭，颜色仍然存在");
                    } else {
                        console.log("✓ 弹窗已关闭");
                    }
                }
                
            } catch (e) {
                console.error("点击错误:", e.message);
            }
        }
        
        // 比较两个颜色是否相等（带容差）
        function colorsEqual(color1, color2, threshold) {
            if (typeof color2 === 'string') {
                color2 = colors.parseColor(color2);
            }
            let r1 = (color1 >> 16) & 0xff;
            let g1 = (color1 >> 8) & 0xff;
            let b1 = color1 & 0xff;
            let r2 = (color2 >> 16) & 0xff;
            let g2 = (color2 >> 8) & 0xff;
            let b2 = color2 & 0xff;
            
            return Math.abs(r1 - r2) <= threshold &&
                   Math.abs(g1 - g2) <= threshold &&
                   Math.abs(b1 - b2) <= threshold;
        }
    });
    
    return listenerThread;
}




