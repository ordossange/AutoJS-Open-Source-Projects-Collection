function Maid(packageName) {

    this.packageName = packageName;
    if (packageName && !getAppName(packageName)) {
        toast("找不到此应用, 无法提供服务");
        this.sleep(1000);
        exit();
    }

    this.click = function (x, y) {
        return click(x, y);
    };
    this.clickCenter = function (widget) {
        if (!widget)
            return false;
        let rect = widget.bounds();
        return click(rect.centerX(), rect.centerY());
    };
    this.clickSelectorCenter = function (selector) {
        if (!selector)
            return false;
        let widget = selector.findOne(2000);
        return this.clickCenter(widget);
    };
    this.clickMulti = function (points, interval) {
        points.forEach(function (point) {
            this.click(point[0], point[1]);
            this.sleep(interval);
        }.bind(this));
    };

    this.clickMultiCenter = function (widgets) {
        if (!widgets || widgets.length == 0)
            return;

        var points = [];
        widgets.forEach(function(widget) {
            var rect = widget.bounds();
            points.push([rect.centerX(), rect.centerY()]);
        });
        this.clickMulti(points);
    };
    this.clickIdCenter = function (idStr) {
        if (!idStr)
            return false;
        return this.clickSelectorCenter(id(idStr));
    };
    this.clickTextCenter = function (str) {
        if (!str)
            return false;
        return this.clickSelectorCenter(text(str));
    };
    this.clickRegTextCenter = function (str) {
        if (!str)
            return false;
        return this.clickSelectorCenter(textMatches(str));
    };
    this.clickDescCenter = function (str) {
        if (!str)
            return false;
        return this.clickSelectorCenter(desc(str));
    };
    this.clickRegDescCenter = function (str) {
        if (!str)
            return false;
        return this.clickSelectorCenter(descMatches(str));
    };

    this.clickClassCenter = function (classNameStr) {
        if (!className)
            return false;
        return this.clickSelectorCenter(className(classNameStr));
    };


    // index表示第几个文字, 从1开始
    this.clickNTextCenter = function (str, index) {
        if (!str)
            return false;
        let widgets = text(str).find();
        if (!widgets)
            return false;

        index --
        for (let i = 0; i < widgets.length; i++) {
            let widget = widgets[i];
            if (i == index)
                return this.clickCenter(widget);
            else
                continue;
        }
        return false;
    };


    this.pageUp = (counter, time) => {
        if (counter && time) {
            for (let i = 0; i < counter; i++) {
                scrollUp();
                this.sleep(time);
            }
        } else {
            scrollUp();
        }
    };
    this.pageDown = (counter, time) => {
        if (counter && time) {
            for (let i = 0; i < counter; i++) {
                scrollDown();
                this.sleep(time);
            }
        } else {
            scrollDown();
        }
    };
    this.swipe = function (x1, y1, x2, y2, duration) {
        swipe(x1, y1, x2, y2, duration);
    };
    this.sleep = (second) => {
        sleep(second * 1000);
    };
    this.back = function () {
        back();
    };
    this.home = function () {
        home();
    };
    this.shell = function (command) {
        shell(command, true);
    };
    this.launch = function () {
        launch(this.packageName);
    };
    this.waitForActivity = function (activityName) {
        waitForActivity(activityName);
    };
    this.launchActivity = function (activityName) {
        shell("am start -n " + this.packageName + "/" + activityName, true);
        waitForActivity(activityName);
    };
    this.kill = function () {
        shell("am force-stop " + this.packageName, true);
    };
    this.before = function (ignoreSleep) {
        let source = engines.myEngine().source.toString();
        source = source.replace("/storage/emulated/0/脚本/", "");
        toast("开始执行[" + source + "]...");
        
        const WIDTH = Math.min(device.width, device.height);
        const HEIGHT = Math.max(device.width, device.height);
        setScreenMetrics(WIDTH, HEIGHT);
        if (!ignoreSleep)
            this.sleep(random() * 10); //随机睡眠[0-10]秒, 使签到\打卡时间不固定
    };
    this.after = function () {
        let source = engines.myEngine().source.toString();
        source = source.replace("/storage/emulated/0/脚本/", "");
        toast("结束执行[" + source + "]...");
        exit();
    };


    this.getCaptureImg = () => {
        var img = captureScreen();
        if (!img || typeof(img) == "undifined") {
            console.log("截图失败,退出脚本");
            exit();
        } else {
            return img;
        }
    };

    // ==================== Action 相关方法 ====================
    
    /**
     * 查找控件并确保其在屏幕上可见（使用 SHOW_ON_SCREEN action）
     * @param {UiSelector} selector - 控件选择器
     * @param {number} timeout - 超时时间（毫秒），默认2000
     * @returns {UiObject|null} 找到的控件或 null
     */
    this.findWidgetWithAction = function(selector, timeout) {
        timeout = timeout || 2000;
        var widget = selector.findOne(timeout);
        
        if (widget) {
            try {
                // 使用 action 确保控件在屏幕上可见
                widget.action("SHOW_ON_SCREEN");
                return widget;
            } catch (e) {
                console.log("action 执行失败: " + e);
                return widget;
            }
        }
        return null;
    };

    /**
     * 通过 ID 查找控件并确保可见，然后点击中心
     * @param {string} idStr - 控件ID
     * @param {number} timeout - 超时时间（毫秒）
     * @returns {boolean} 是否成功点击
     */
    this.clickIdCenterWithAction = function(idStr, timeout) {
        if (!idStr) return false;
        var widget = this.findWidgetWithAction(id(idStr), timeout);
        return this.clickCenter(widget);
    };

    /**
     * 通过文本查找控件并确保可见，然后点击中心
     * @param {string} str - 文本内容
     * @param {number} timeout - 超时时间（毫秒）
     * @returns {boolean} 是否成功点击
     */
    this.clickTextCenterWithAction = function(str, timeout) {
        if (!str) return false;
        var widget = this.findWidgetWithAction(text(str), timeout);
        return this.clickCenter(widget);
    };

    /**
     * 通过正则文本查找控件并确保可见，然后点击中心
     * @param {string} pattern - 正则表达式字符串
     * @param {number} timeout - 超时时间（毫秒）
     * @returns {boolean} 是否成功点击
     */
    this.clickRegTextCenterWithAction = function(pattern, timeout) {
        if (!pattern) return false;
        var widget = this.findWidgetWithAction(textMatches(pattern), timeout);
        return this.clickCenter(widget);
    };

    /**
     * 通过描述查找控件并确保可见，然后点击中心
     * @param {string} str - 描述内容
     * @param {number} timeout - 超时时间（毫秒）
     * @returns {boolean} 是否成功点击
     */
    this.clickDescCenterWithAction = function(str, timeout) {
        if (!str) return false;
        var widget = this.findWidgetWithAction(desc(str), timeout);
        return this.clickCenter(widget);
    };

    /**
     * 对控件执行长按操作（CONTEXT_CLICK action）
     * @param {UiObject} widget - 控件对象
     * @returns {boolean} 是否成功
     */
    this.longClickWithAction = function(widget) {
        if (!widget) return false;
        try {
            widget.action("SHOW_ON_SCREEN");
            widget.action("CONTEXT_CLICK");
            return true;
        } catch (e) {
            console.log("长按操作失败: " + e);
            return false;
        }
    };

    /**
     * 通过文本查找控件并执行长按
     * @param {string} str - 文本内容
     * @param {number} timeout - 超时时间（毫秒）
     * @returns {boolean} 是否成功
     */
    this.longClickTextWithAction = function(str, timeout) {
        if (!str) return false;
        var widget = this.findWidgetWithAction(text(str), timeout);
        return this.longClickWithAction(widget);
    };

    /**
     * 设置控件的无障碍焦点（ACCESSIBILITY_FOCUS action）
     * @param {UiObject} widget - 控件对象
     * @returns {boolean} 是否成功
     */
    this.setFocusWithAction = function(widget) {
        if (!widget) return false;
        try {
            widget.action("ACCESSIBILITY_FOCUS");
            return true;
        } catch (e) {
            console.log("设置焦点失败: " + e);
            return false;
        }
    };

    /**
     * 带重试机制的点击操作
     * @param {Function} clickFunc - 点击函数
     * @param {number} maxRetry - 最大重试次数，默认3
     * @param {number} retryDelay - 重试间隔（秒），默认2
     * @returns {boolean} 是否成功点击
     */
    this.clickWithRetry = function(clickFunc, maxRetry, retryDelay) {
        maxRetry = maxRetry || 3;
        retryDelay = retryDelay || 2;
        
        for (var i = 0; i < maxRetry; i++) {
            if (clickFunc()) {
                console.log("点击成功（第" + (i + 1) + "次尝试）");
                return true;
            }
            console.log("第" + (i + 1) + "次点击失败，等待后重试...");
            this.sleep(retryDelay);
            
            // 如果还没到最后一次重试，尝试滑动页面
            if (i < maxRetry - 1) {
                this.pageDown(1, 1);
                this.sleep(1);
            }
        }
        
        console.log("点击失败，已重试" + maxRetry + "次");
        return false;
    };

    /**
     * 截图并保存（用于调试和验证）
     * @param {string} tag - 截图标签
     * @param {string} savePath - 保存路径，默认为 /sdcard/
     * @returns {string} 截图文件路径
     */
    this.captureAndSave = function(tag, savePath) {
        savePath = savePath || "/sdcard/";
        try {
            var img = captureScreen();
            if (img) {
                var filename = tag + "_" + new Date().getTime() + ".png";
                var path = savePath + filename;
                images.save(img, path);
                console.log("截图已保存: " + path);
                img.recycle();
                return path;
            }
        } catch (e) {
            console.log("截图失败: " + e);
        }
        return null;
    };

    /**
     * 检查打卡/签到是否成功
     * @param {Array} successKeywords - 成功关键词数组，如 ["打卡成功", "签到成功"]
     * @param {number} timeout - 检查超时时间（毫秒），默认3000
     * @returns {boolean} 是否检测到成功
     */
    this.checkSuccess = function(successKeywords, timeout) {
        timeout = timeout || 3000;
        successKeywords = successKeywords || ["成功", "已完成", "已打卡"];
        
        var endTime = new Date().getTime() + timeout;
        
        while (new Date().getTime() < endTime) {
            for (var i = 0; i < successKeywords.length; i++) {
                var keyword = successKeywords[i];
                if (textContains(keyword).exists() || descContains(keyword).exists()) {
                    console.log("检测到成功提示: " + keyword);
                    return true;
                }
            }
            sleep(500);
        }
        
        console.log("未检测到成功提示");
        return false;
    };
}

module.exports = Maid;