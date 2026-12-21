var tools = require("../tools");
Lilboo.tools = tools

/**
 * Lilboo类 - 用于处理广告弹窗、安装等自动化操作
 * @class
 * @constructor
 */
function Lilboo(config) {
    this.config = config || {};
    this.isClose = () => storage.get("reset", false)
    this.duration = 60

    this.signal = "";
    this.lastCaptureTime = 0;
    this.captureScreen = () => {
        let now = Date.now();
        if (now - this.lastCaptureTime < 500) sleep(now - this.lastCaptureTime);
        this.lastCaptureTime = Date.now();
        return captureScreen();
    }
    this.MAX_CONSECUTIVE_COUNT = 10

    // 关键词配置
    this.KEY_WORDS = [
        { word: "再看一个视频额外获得", isEquals: true },
        { word: "再看一个视频继续领奖励", isEquals: true },
        { word: "恭喜获得惊喜奖励", isEquals: true },
        { word: "领取奖励", isEquals: true },
        { word: "双倍领取", isEquals: true },
        { word: "看视频领", isEquals: false },
        { word: "看视频翻倍领取", isEquals: true },
        { word: "看视频翻倍", isEquals: true },
        { word: "看视频再领", isEquals: false },
        { word: "看视频再得", isEquals: false },
        { word: "看广告再得", isEquals: false },
        { word: "看视频再翻", isEquals: false },
        { word: "看视频领取", isEquals: false },
        { word: "看视频继续翻", isEquals: false },
        { word: "观看视频再得", isEquals: false },
        { word: "看广告膨胀领", isEquals: false },
        { word: "看视频最高领", isEquals: false },
        { word: "看视频立即领取", isEquals: true },
        { word: "看视频额外再领", isEquals: false },
        { word: "看视频最高", isEquals: false },
        { word: "再看一条领", isEquals: false },
        { word: "看广告视频再", isEquals: false },
        { word: "再看一个领取", isEquals: false },
        { word: "继续看视频得", isEquals: false },
        { word: "看小视频最高再领", isEquals: false },
        { word: "再看一个获取更多奖励", isEquals: true },
        { word: "立即退出", isEquals: true },
        { word: "直接退出", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "确认关闭", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "放弃奖励", isEquals: false },
        { word: "残忍离开", isEquals: true },
        { word: "坚决退出", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "继续播放激励视频", isEquals: false },
        { word: "放弃奖励离开", isEquals: true },
        { word: "评价并收下", isEquals: false },
        { word: "评价并关闭", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "知道了", isEquals: true },
        { word: "重新开始", isEquals: true },
        { word: "我知道了", isEquals: true },
        { word: "以后再说", isEquals: true },
        { word: "不再提示", isEquals: true },
        // { word: "继续观看", isEquals: true },
        { word: "开心收下", isEquals: true },
        { word: "直接领取", isEquals: true },
        { word: "拒绝", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "关闭", isEquals: false },
        { word: "禁止", isEquals: true },
        { word: "继续", isEquals: true },
        { word: "跳过", isEquals: false },
    ]

    this.AD_KEYWORDS = [
        { word: "取消", isEquals: true },
        { word: "继续", isEquals: true },
        { word: "再逛", isEquals: false },
        { word: "不用了", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "残忍离开", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "领取成功", isEquals: false },
        { word: "奖励已到账", isEquals: false },
        { word: "已获得奖励", isEquals: false },
        { word: "已获取奖励", isEquals: false },
        { word: "奖励已领取", isEquals: false },
        { word: "完成App", isEquals: false },
        { word: "体验APP", isEquals: false },
        // { word: "点击广告", isEquals: false },
        { word: "立即点击领取", isEquals: true },
        { word: "抓住奖励机会", isEquals: true },
        { word: "我要更快拿奖", isEquals: true },
        { word: "我要直接拿奖励", isEquals: true },
        { word: "我要立即领奖", isEquals: false },
        { word: "恭喜获得奖励", isEquals: false },
        { word: "即可获得奖励", isEquals: false },
        { word: "即可领取奖励", isEquals: false },
        { word: "已成功领取", isEquals: false },
        // { word: "已成功领取奖励", isEquals: false },
        // { word: "已成功领取福利", isEquals: false },
        { word: "浏览30s后可领取", isEquals: false },
        { word: "点击按钮获取奖励", isEquals: false },
        { word: "继续播放视频内容", isEquals: false },
        { word: "继续播放激励视频", isEquals: false },
        { word: "点击广告可领取奖励", isEquals: false },
        { word: "进入微信小游戏立即玩", isEquals: true },
    ]

    this.COMMENT_KEYWORDS = [
        "善语结善缘",
        "恶语伤人心",
        "有爱评论",
        "说点好听的"
    ]

    this.state = {
        popupTrueCount: 0,
        popupFalseCount: 0,
        resetPopupCount: () => this.state.popupTrueCount = this.state.popupFalseCount = 0
    }

    this.init();
}

// ==================== 核心初始化和工具方法 ====================

Lilboo.prototype.init = function () {
    this.isRoot = tools.root.isRooted();
    if (this.isRoot) {
        this.ra = new RootAutomator2({ root: true });
        // this.AD_KEYWORDS.unshift(
        //     { word: "点击下载", isEquals: true },
        //     { word: "立即下载", isEquals: true },
        //     { word: "下载", isEquals: false }
        // );
    }
    else this.Hid = new tools.Hid();

    this.Yolo = new tools.Yolo([
        { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
        { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
        { model: "douyin", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 800 }, className: ["搜索", "点赞", "评论", "收藏", "分享", "红包"] },
    ])

    const clickStrategy = {
        root: (x, y, delay, offset) => {
            offset = offset || 10;
            this.ra.tap(x + random(-offset, offset), y + random(-offset, offset));
            sleep(delay || 2000);
            return true;
        },
        hid: (x, y, delay, offset) => {
            offset = offset || 10;
            this.Hid.mouseClick(x + random(-offset, offset), y + random(-offset, offset), delay || 2000);
            return true;
        }
    };

    const doubleClickStrategy = {
        root: (x, y, d) => {
            this.ra.tap(x, y);
            sleep(20);
            this.ra.tap(x, y);
            sleep(d || 2000);
            return true;
        },
        hid: (x, y, d) => {
            this.Hid.mouseClick(x, y, 20);
            this.Hid.mouse.INSTANCE.click(x, y);
            sleep(d || 2000)
            return true;
        }
    }

    this.click = this.isRoot ? clickStrategy.root : clickStrategy.hid;
    this.doubleClick = this.isRoot ? doubleClickStrategy.root : doubleClickStrategy.hid;
    this.back = this.isRoot ? (delay) => { KeyCode(4); sleep(delay || 1000) } : (delay) => this.Hid.keyBack(delay || 1000);
    this.home = this.isRoot ? (delay) => { KeyCode(3); sleep(delay || 1000) } : (delay) => this.Hid.keyHome(delay || 1000);
    this.paste = this.isRoot ? (text) => $shell(`ime enable com.netease.nie.yosemite/.ime.ImeService && ime set com.netease.nie.yosemite/.ime.ImeService && am broadcast -a ADB_INPUT_TEXT --es msg ${text}`, true) : (text) => { setClip(text); this.Hid.keyPaste() };
    this.launchPackage = this.isRoot ? (packageName) => tools.root.launchApp(packageName) : (packageName) => launchPackage(packageName);
}

/**
 * 停止脚本执行
 * @param {string} reason - 停止原因
 * @throws {Error} 抛出包含停止原因的错误
 */
Lilboo.prototype.stop = function (reason) {
    this.clearAll(reason);
    throw new Error("退出脚本:" + reason);
}

/**
 * 打印日志信息
 * @param {string} text - 要打印的日志文本
 */
Lilboo.prototype.log = function (text) {
    tools.utils.log(text, "#ED74BD");
}

// ==================== OCR相关方法 ====================
/**
 * 执行OCR文字识别
 * @param {Array<number>} [region] - 识别区域 [x1, y1, x2, y2]，可选，默认为全屏
 * @param {string} [type] - 识别类型，可选，"ocr"（系统OCR）或"ppocr"（插件OCR），默认"ocr"
 * @returns {Array<{text: string, x: number, y: number, bounds: Object}>} 返回OCR识别结果数组，每项包含识别文本、中心坐标和边界框
 */
Lilboo.prototype.getOcr = function (region, type) {
    type = type || "ocr";

    if (type === "ocr") {
        let ocr = $ocr.create();
        let ocrResult = ocr.detect(this.captureScreen(), { region: region || [0, 0, device.width, device.height] });
        ocr.release();
        return ocrResult.map(res => ({
            text: res.text,
            x: ~~res.bounds.centerX(),
            y: ~~res.bounds.centerY(),
            bounds: res.bounds
        }));
    }

    if (type === "ppocr") {
        if (region) region = [region[0], region[1], region[2] + region[0], region[3] + region[1]];
        let ppocr = $plugins.load("com.daowuya.ppocrv3");
        ppocr.init(false);
        let ppResult = ppocr.ocr(this.captureScreen().bitmap, 0.3, region || [0, 0, device.width, device.height], 1);
        ppocr.exit();
        return ppResult.map(res => ({
            text: res.text,
            x: ~~res.center[0],
            y: ~~res.center[1],
            bounds: {
                left: res.region[0],
                top: res.region[1],
                right: res.region[2],
                bottom: res.region[3],
            }
        }));
    }
}

/**
 * OCR识别指定文字
 * @param {string} word - 要识别的文字
 * @param {boolean} isEquals - 是否精确匹配，默认false
 * @param {Array<number>} region - 识别区域[x1,y1,x2,y2]，默认全屏
 * @param {Array<Object>} result - OCR识别结果，不传则重新识别
 * @returns {Object|null} 返回匹配到的OCR结果对象，包含text和bounds等信息
 */
Lilboo.prototype.ocrWord = function (words, isEquals, region, result, type) {
    result = result || this.getOcr(region, type);
    let [x1, y1, x2, y2] = region || [0, 0, device.width, device.height];
    let arr = [].concat(words);
    return result.find(res =>
        res.x >= x1 && res.y >= y1 &&
        res.x <= x1 + x2 && res.y <= y1 + y2 &&
        arr.some(word =>
            typeof word === "string"
                ? (isEquals ? res.text === word : res.text.includes(word))
                : word.test(res.text)
        )
    );
}
/**
 * OCR识别并点击文本
 * @param {string} word - 要点击的文本
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array<number>} [region] - OCR区域
 * @param {Array<Object>} [result] - 可选OCR数据
 * @returns {boolean} 点击是否成功
 */
Lilboo.prototype.ocrClick = function (words, isEquals, region, result, type) {
    let target = this.ocrWord(words, isEquals, region, result, type);
    return target && !!this.click(target.x, target.y)
}

// ==================== YOLO相关方法 ====================
/**
 * 使用YOLO模型识别目标
 * @param {string} [yoloName="2"] - 模型名称
 * @returns {Array<{label: string, prob: number, x: number, y: number}>} 识别结果数组
 */
Lilboo.prototype.yoloFind = function (yoloName) {
    let { prob, nms, size } = this.Yolo.config.find(m => m.model === yoloName || "2").config || {};

    let boxes = this.Yolo.detect(this.captureScreen(), prob, nms, size, yoloName || "2");

    return boxes
        .map(b => ({
            label: b.label,
            prob: b.prob,
            x: ~~((b.x1 + b.x2) / 2),
            y: ~~((b.y1 + b.y2) / 2)
        }));
}

/**
 * 在指定区域查找指定标签的YOLO目标
 * @param {Array<number>} [region] - 区域范围 [x1,y1,x2,y2]
 * @param {string|string[]} [labels=["X", "<"]] - 目标标签
 * @param {string} [modelName="2"] - 模型名称
 * @param {Array} [boxes] - 可选的YOLO检测结果
 * @returns {{label: string, x: number, y: number} | null} 匹配的目标或null
 */
Lilboo.prototype.yoloFindOne = function (region, labels, modelName, boxes) {
    const [x1, y1, x2, y2] = region || [0, 0, device.width, device.height];
    labels = [].concat(labels || ["X"]);
    boxes = boxes || this.yoloFind(modelName)
    const matches = boxes.filter(box =>
        labels.includes(box.label) &&
        box.x >= x1 && box.x <= x2 &&
        box.y >= y1 && box.y <= y2
    );
    return matches.length ? matches[random(0,matches.length - 1)] : null;
}

/**
 * 使用YOLO检测并点击目标
 * @param {Array<number>} [region] - 检测区域
 * @param {string|string[]} [label] - 目标标签
 * @param {string} [modelName] - 模型名称
 * @returns {boolean} 点击是否成功
 */
Lilboo.prototype.yoloClickOne = function (region, label, modelName, boxes) {
    let target = this.yoloFindOne(region, label, modelName, boxes);
    return target && this.click(target.x, target.y);
}

// ==================== 广告处理相关方法 ====================
/**
 * 处理广告
 * @returns {void}
 */
Lilboo.prototype.adHandle = function () {
    /**
     * 获取广告等待时间
     * @returns {number} 等待时间(秒)
     */
    const getAdWaitTime = () => {
        let results = this.getOcr([0, 0, device.width, device.height * 0.1]);
        let match = results
            .map(res => res.text.match(/\d+/))
            .find(m => m && m[0] >= 8 && m[0] <= 88);
        return match ? parseInt(match[0]) : 30;
    }

    this.log(`开始处理广告...`);
    sleep(3000);
    let waitTime = 30;
    // 最多尝试5次获取实际广告等待时间
    for (let i = 0; i < 5 && waitTime === 30; i++) {
        waitTime = getAdWaitTime();
        this.log(waitTime !== 30 ? `获取到广告等待时间：${waitTime}秒` : `第${i + 1}次尝试获取广告等待时间`);
    }
    // 设置结束时间，额外增加15秒缓冲
    let endTime = Date.now() + (waitTime + 15) * 1000;
    // let hasClickedDownload = false;
    ad:
    while (Date.now() < endTime) {
        if (this.isRoot && !tools.root.isInAdPage()) return;
        this.log(`广告剩余时间：${~~((endTime - Date.now()) / 1000)}秒`);
        this.launchPackage(this.config.PACKAGE_NAME);

        // 优先处理yolo检测对象
        let boxes = this.yoloFind();
        let hasBoth = ["X", "<"].every(label => boxes.filter(box => box.y < device.height * 0.1 && box.label === label).length > 0);

        let btn = this.yoloFindOne(null, null, null, boxes);
        if (btn) {
            let { x, y, label } = btn;
            let w = device.width;
            let h = device.height;

            let isValid = !(y < h * 0.1) && // 顶部"X"按钮
                !(x > w * 0.226 && x < w * 0.77 && y > h * 0.302 && y < h * 0.744); // 非中间区域

            if (isValid) {
                this.log(`点击广告关闭按钮：${label}，坐标：(${~~x}, ${~~y})`);
                this.click(x, y);
                sleep(1000);
            }
            if (hasBoth && !isValid) {
                this.log(`同时存在"X"和"<"按钮，点击处理`)
                this.click(x, y, 500);
                continue;
            }
        }
        // 处理OCR识别对象
        let result = this.getOcr();
        let ocrResults = this.detectKeywords(this.AD_KEYWORDS, false, result);

        ocr:
        for (let { word } of this.AD_KEYWORDS) {
            let pos = ocrResults[word];
            if (!pos) continue;

            this.log(`检测到广告关键词：${pos.text}，坐标：(${pos.x}, ${pos.y})`);
            switch (word) {

                // case "下载":
                // case "立即下载":
                // case "点击下载":
                //     if (hasClickedDownload) break;
                //     hasClickedDownload = true;
                //     this.click(pos.x, pos.y);
                //     this.ocrClick("安装", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
                //     break ocr;

                case "我要立即领奖":
                case "我要更快拿奖":
                case "立即点击领取":
                case "我要直接拿奖励":
                case "进入微信小游戏立即玩":
                    this.click(pos.x, pos.y, 500);
                    this.home(17 * 1000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "体验APP":
                case "点击广告":
                case "即可获得奖励":
                case "即可领取奖励":
                    this.click(device.width / 2, device.height * 0.9, 500);
                    this.home(17 * 1000)
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "点击按钮获取奖励":
                    this.ocrClick("查看详情", true) && this.back();
                    break ad;

                case "完成App":
                    this.click(device.width / 2, device.height * 0.9);
                    this.ocrClick("下载", false, [0, device.height * 0.8, device.width, device.height * 0.2])
                    break ocr;

                case "再逛":
                case "浏览30s后可领取":
                    if (pos.y > device.height * 1) break;
                    if (word == "再逛") this.yoloClickOne([0, device.height * 0.3, device.width, device.height])
                    let match = pos.text.match(/(\d+)/);
                    if (match) endTime = Date.now() + (parseInt(match[1]) + 5) * 1000;
                    while (Date.now() < endTime) {
                        this.swipe("up");
                        sleep(1000);
                    }
                    break ad;

                case "领取成功":
                case "奖励已领取":
                case "已获得奖励":
                case "已获取奖励":
                case "奖励已到账":
                case "已成功领取":
                case "恭喜获得奖励":
                    // case "已成功领取奖励":
                    // case "已成功领取福利":
                    sleep(random(3333, 5555));
                    this.yoloClickOne();
                    return;

                default:
                    this.click(pos.x, pos.y, 500);
            }
        }
    }
    sleep(2000);
    this.handlePopups();
    this.log(`广告处理完成`);
}

// ==================== 弹窗处理相关方法 ====================
/**
 * 处理弹窗
 * @param {Array} [result] - OCR识别结果数组
 * @returns {boolean} 是否成功处理弹窗
 */
Lilboo.prototype.handlePopups = function (result) {
    // if (this.isRoot && tools.root.isInAdPage()) return this.adHandle()
    result = result || this.getOcr();

    this._popupOcrHistory = this._popupOcrHistory || [];
    let txt = result.map(r => r.text).join('|');
    this._popupOcrHistory.push(txt);
    if (this._popupOcrHistory.length > 3) this._popupOcrHistory.shift();
    if (this._popupOcrHistory.length === 3) {
        let [a, b, c] = this._popupOcrHistory;
        const sim = (x, y, z) => {
            let l = Math.max(x.length, y.length, z.length);
            if (!l) return 0;
            let same = 0;
            for (let i = 0; i < Math.min(x.length, y.length, z.length); i++) if (x[i] === y[i] && y[i] === z[i]) same++;
            return same / l;
        }
        if (sim(a, b, c) > 0.9) return this.clearAll("弹窗OCR结果相似度过高");
    }

    // 检测弹窗关键词

    let ocrResults = this.detectKeywords(this.KEY_WORDS, false, result);
    ocr:
    for (let { word } of this.KEY_WORDS) {
        let pos = ocrResults[word];
        if (!pos) continue;

        this.log(`检测到弹窗关键词，点击：${pos.text}，坐标：(${pos.x}, ${pos.y})`);
        this.popupHandleCount(true);
        switch (word) {
            // case "关闭":
            case "跳过":
                if (pos.y > device.height * 0.9) continue;
                this.click(pos.bounds.right - 10, pos.bounds.bottom - 10, 100);
                break;

            case "关闭":
                if (pos.y > device.height * 0.1) continue;
                this.click(pos.bounds.right - 10, pos.bounds.bottom - 10, 100);
                break;

            case "看视频领":
            case "看视频再领":
            case "看视频最高":
            case "看广告视频再":
            case "看视频额外再领":
            case "看视频再得":
            case "看广告再得":
                let match = pos.text.match(/(\d+)/);
                if (!match || parseInt(match[1]) < 1000) {
                    this.log(`金币数量${match ? match[1] : '未知'}，低于1000，跳过`);
                    toast(`金币数量${match ? match[1] : '未知'}，低于1000，跳过`);
                    this.signal = "养号";
                    break ocr;
                }
                this.click(pos.x, pos.y);
                this.state.resetPopupCount();
                this.adHandle();
                return true;

            case "恭喜获得惊喜奖励":
            case "再看一个视频额外获得":
            case "再看一个视频继续领奖励":
                let button = this.taskInfomation(word, /\d+/, 100, result);
                if (!button) break;
                let match1 = button.text.match(/(\d+)/);
                if (match1 && parseInt(match1[1]) < 1000) {
                    this.log(`金币数量${match1[1]}，低于1000，跳过`);
                    toast(`金币数量${match1[1]}，低于1000，跳过`);
                    this.signal = "养号";
                    this.ocrClick("坚持退出", true, null, result);
                    break ocr;
                }
                this.ocrClick("领取奖励", true, null, result) && this.adHandle();
                this.ocrClick("继续领奖励", true, null, result) && this.adHandle();
                this.state.resetPopupCount();
                return true;

            case "立即领取":
            case "翻倍领取":
            case "加速提现50元":
            case "点击翻倍红包":
            case "额外再领":
            case "双倍领取":
            case "领取奖励":
            case "看视频翻倍":
            case "看视频再翻":
            case "看视频领取":
            case "再看一条领":
            case "看视频继续翻":
            case "观看视频再得":
            case "再看一个领取":
            case "继续看视频得":
            case "看广告膨胀领":
            case "看视频最高再":
            case "看视频最高领":
            case "看视频立即领取":
            case "看视频翻倍领取":
            case "看小视频最高再领":
            case "再看一个获取更多奖励":
                this.state.resetPopupCount();
                this.click(pos.x, pos.y);
                this.adHandle();
                return true;

            default:
                this.click(pos.x, pos.y);
                return true;
        }
    }

    // 检查广告按钮
    let adBtn = this.yoloFindOne();
    if (!adBtn || adBtn.y > device.height * 0.9) return this.popupHandleCount(false)

    this.log(`检测到X按钮，点击：${adBtn.label}，坐标：(${~~(adBtn.x)}, ${~~(adBtn.y)})`);
    this.click(adBtn.x, adBtn.y);
    return this.popupHandleCount(true);
}

/**
 * 弹窗处理计数
 * @param {boolean} success - 是否处理成功
 * @returns {boolean} 处理结果
 */
Lilboo.prototype.popupHandleCount = function (success) {
    let [countKey, resetKey] = success
        ? ['popupTrueCount', 'popupFalseCount']
        : ['popupFalseCount', 'popupTrueCount'];

    this.state[countKey] = this.state[countKey] || 0;
    this.state[resetKey] = 0;

    let threshold = this.MAX_CONSECUTIVE_COUNT;

    if (this.state[countKey] >= threshold) {
        this.state[countKey] = 0;

        tools.utils.submitScreenshots(captureScreen(), `连续点击`);
        this.clearAll(`判断出连续点击行为`);
        return false;
    }

    this.state[countKey]++;
    return success;
}

/**
 * 检测关键词
 * @param {Array<{word: string, isEquals: boolean}|string>} words - 要识别的关键词数组
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array} [ocrResult] - OCR识别结果数组
 * @returns {Object} 识别结果对象，key为关键词，value为匹配结果
 */
Lilboo.prototype.detectKeywords = function (words, isEquals, ocrResult) {
    isEquals = isEquals || false;
    ocrResult = ocrResult || this.getOcr();

    let results = {};
    for (let item of words) {
        let word = typeof item === "string" ? item : item.word;
        let exact = typeof item === "string" ? isEquals : item.isEquals;

        let match = ocrResult.find(res =>
            exact ? res.text === word : res.text.includes(word)
        );

        results[word] = match ? {
            text: match.text,
            x: ~~match.x,
            y: ~~match.y,
            bounds: match.bounds
        } : null;
    }
    return results;
}
// ==================== 其他工具方法 ====================

Lilboo.prototype.randomLike = function (rate) {
    if (Math.random() > rate) return;
    this.log(`随机点赞`);
    let [x, y] = [device.width * 0.5 + random(-100, 100), device.height * 0.3 + random(-100, 100)];
    this.doubleClick(x, y);
    return true;
}

Lilboo.prototype.randomComment = function (rate) {
    if (Math.random() > rate) return;
    this.log(`随机评论`);

    if (!this.yoloClickOne(null, ["评论"], "douyin")) return this.log("未找到评论按钮"), false;
    sleep(random(1000, 2000));

    // 获取OCR识别的文本
    let message = this.getOcr([0, device.height * 0.4, device.width, device.height * 0.5], "ppocr")
        .filter(item => item.text && item.text.length > 8 && !/[a-zA-Z]|[0-9]/.test(item.text))
        .map(item => item.text)
        .join('\n');

    // 如果没有提取到有效文本，提前返回
    if (!message) return this.log("未找到合适的评论文本"), false;

    try {
        let res = $http.postJson("https://spark-api-open.xf-yun.com/v1/chat/completions", {
            "model": "lite",
            "messages": [
                {
                    "role": "user",
                    "content": `你是一个用户，只做一件事：看到别人的评论后，说出一句与你经历类似的评论内容。不发表观点、不做评价、不表达情绪。只说一件类似的事或场景，用一句自然口语讲出来，50字以内。以下是多个人的多个原评论：${message}`
                }
            ],
            "stream": false
        }, {
            headers: {
                "Authorization": "Bearer iFadLozhJbffjCdzczhF:niSKeYmltXFXPMwxDjIQ"
            }
        });

        // 检查响应是否有效
        if (res && res.body && res.body.json() && res.body.json().choices &&
            res.body.json().choices.length > 0 &&
            res.body.json().choices[0].message) {

            let outPutMessage = res.body.json().choices[0].message.content;
            this.log(`评论内容:${outPutMessage}`);

            if (!this.ocrClick(this.COMMENT_KEYWORDS, false, [0, device.height * 0.9, device.width, device.height * 0.1])) return this.log("未找到评论框"), false;

            this.paste(outPutMessage);

            if (!this.ocrClick("发送", true) && !this.ocrClick("发送", false)) return false;
            this.back();
            return true;
        } else return this.log("API响应无效或格式不正确"), false;
    } catch (e) {
        this.log("评论过程出错: " + e.message);
        return false;
    }
}

/**
 * 模拟贝塞尔曲线滑动操作
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向，up表示向上滑动，down表示向下滑动，left表示向左滑动，right表示向右滑动
 * @param {number} step - 滑动步数,默认15
 * @param {number} offset - 滑动偏移量，影响滑动轨迹的弧度,默认300
 * @returns {void}
 */
Lilboo.prototype.swipe = function (direction, step, offset) {
    step = step || 10;
    offset = offset || 200;

    let y1, y2, x1, x2;

    switch (direction) {
        case "down":
            y1 = device.height * 0.2;
            y2 = device.height * 0.9;
            x1 = device.width / 2 + random(-offset, offset);
            x2 = device.width / 2 + random(-offset, offset);
            break;
        case "up":
            y1 = device.height * 0.8;
            y2 = 0;
            x1 = device.width / 2 + random(-offset, offset);
            x2 = device.width / 2 + random(-offset, offset);
            break;
        case "left":
            x1 = device.width * 0.8;
            x2 = 0;
            y1 = device.height / 2 + random(-offset, offset);
            y2 = device.height / 2 + random(-offset, offset);
            break;
        case "right":
            x1 = device.width * 0.2;
            x2 = device.width;
            y1 = device.height / 2 + random(-offset, offset);
            y2 = device.height / 2 + random(-offset, offset);
            break;
        default:
            return false;
    }

    const controlX = (x1 + x2) / 2;
    const controlY = Math.min(y1, y2) - offset;

    const points = [];
    for (let i = 0; i < step - ~~(step / 10) - 1; i++) {
        let t = i / step;
        points.push([
            Math.pow(1 - t, 2) * x1 + 2 * (1 - t) * t * controlX + Math.pow(t, 2) * x2,
            Math.pow(1 - t, 2) * y1 + 2 * (1 - t) * t * controlY + Math.pow(t, 2) * y2
        ]);
    }

    if (this.isRoot) {
        this.ra.touchDown(x1, y1);
        points.slice(1).forEach(([x, y]) => this.ra.touchMove(x, y));
        this.ra.touchUp();
        this.ra.flush();
    } else {
        this.Hid.mouseDown(x1, y1, 1);
        points.slice(1).forEach(([x, y]) => this.Hid.mouseMove(x, y, 1));
        this.Hid.mouseUp(1000);
    }
    return true;
}

/**
 * 从指定起点开始模拟滑动操作
 * @param {number} x1 - 起点X坐标
 * @param {number} y1 - 起点Y坐标
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} [distance=300] - 滑动距离
 * @param {number} [step=15] - 滑动步数
 * @returns {boolean} 滑动是否成功
 */
Lilboo.prototype.swipeFromStart = function (x1, y1, direction, distance, step) {
    step = step || 15;
    distance = distance || 300;

    let x2 = x1, y2 = y1;
    direction = direction.toLowerCase();

    switch (direction) {
        case 'up': y2 -= distance; break;
        case 'down': y2 += distance; break;
        case 'left': x2 -= distance; break;
        case 'right': x2 += distance; break;
        default: return false;
    }

    const points = [];
    for (let i = 0; i < step; i++) {
        let t = i / step;
        points.push([
            x1 + (x2 - x1) * t,
            y1 + (y2 - y1) * t
        ]);
    }

    if (this.isRoot && this.ra) {
        this.ra.touchDown(x1, y1);
        points.slice(1).forEach(([x, y]) => this.ra.touchMove(x, y));
        this.ra.touchUp();
        this.ra.flush();
    } else if (this.Hid) {
        this.Hid.mouseDown(x1, y1, 1);
        points.slice(1).forEach(([x, y]) => this.Hid.mouseMove(x, y, 1));
        this.Hid.mouseUp(1);
    }
    return true;
}

/**
 * 清除后台应用
 * @param {string} reason - 清除原因
 * @returns {boolean} 清除是否成功
 */
Lilboo.prototype.clearAll = function (reason) {
    this.log(`清除后台，原因：${reason}`);

    if (this.isRoot) return tools.root.killAllPackage();
    if (!this.Hid.deviceState()) return false;

    const region = [device.width * 0.4, device.height * 0.8, device.width * 0.6, device.height];

    this.Hid.keyHome(1000).keyHome(1000).keyRecent(2000)

    if (this.yoloClickOne(region, ["X"], "2") || this.yoloClickOne(region, ["trash"], "trash")) return true;

    this.Hid.keyHome(500)
        .mouseDown(device.width * 0.5, device.height, 1)
        .mouseMove(device.width * 0.5, 0, 300)
        .mouseUp(1000);

    return this.ocrClick("清除", true, [device.width * 0.4, device.height * 0.8, device.width * 0.2, device.height * 0.2]);
}

/**
 * 获取任务信息
 * @param {string} title - 任务标题
 * @param {string|Array<string>} button - 按钮文本
 * @param {number} [height=100] - 搜索高度
 * @param {Array} [result] - OCR识别结果数组
 * @returns {Object|null} 任务信息对象
 */
Lilboo.prototype.taskInfomation = function (title, button, height, result) {
    height = height || 100;
    result = result || this.getOcr();
    if (!title || !button) return null;

    // 找到所有匹配title的结果
    let titleMatches = result.filter(r => title instanceof RegExp ? title.test(r.text) : r.text.includes(title));
    if (!titleMatches.length) return null;

    let patterns = Array.isArray(button) ? button : [button];

    // 遍历每个title匹配项，在其附近找button
    for (let titleRes of titleMatches) {
        let btnRes = result.find(r => patterns
            .some(pat => pat instanceof RegExp ? pat.test(r.text) : r.text.includes(pat))
            && r.bounds.top >= titleRes.bounds.top
            && r.bounds.top <= titleRes.bounds.top + height
        );
        if (btnRes) {
            return {
                text: btnRes.text,
                x: btnRes.x,
                y: btnRes.y,
            };
        }
    }
    return null;
}

exports.Lilboo = Lilboo;