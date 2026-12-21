
var tools = require("../tools");
WangYouPro.tools = tools



/**
 * WangYouPro类 - 用于处理广告弹窗、安装等自动化操作
 * @class
 * @constructor
 */
function WangYouPro(config) {
    this.config = config || {};
    this.isRoot = tools.root.isRooted();
    this.isClose = () => storage.get("reset", false)
    this.duration = 30;
    this.popo;
    this.last_ocr_time;
    this.MAX_CONSECUTIVE_COUNT = 10
    this.OCR_CACHE = {}
    // 关键词配置
    this.KEY_WORDS = [
        { word: "领取奖励", isEquals: true },
        { word: "双倍领取", isEquals: true },
        { word: "看视频翻倍", isEquals: true },
        { word: "看视频再领", isEquals: false },
        { word: "立即退出", isEquals: false },
        { word: "去逛街继续领取", isEquals: false },
        { word: "看视频最高领", isEquals: false },
        { word: "看视频最高", isEquals: false },
        { word: "最高再领", isEquals: false },
        { word: "看视频再得", isEquals: false },
        { word: "以后再说", isEquals: true },
        { word: "開", isEquals: true },
        { word: "暂不加入", isEquals: true },
        { word: "退出阅读", isEquals: true },
        { word: "看广告赚更多", isEquals: true },
        { word: "看小视频再领", isEquals: false },
        { word: "看视频最高得", isEquals: false },
        { word: "看视频赚更多", isEquals: true },
        { word: "看广告再得", isEquals: false },
        { word: "看视频继续翻", isEquals: false },
        { word: "看视频立即领取", isEquals: true },
        { word: "看视频最高再领", isEquals: false },
        { word: "看广告视频再赚", isEquals: false },
        { word: "看小视频最高再领", isEquals: false },
        { word: "看小视频再领", isEquals: false },
        { word: "再看一个获取更多奖励", isEquals: true },
        { word: "直接退出", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "确认关闭", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "放弃奖励", isEquals: false },
        { word: "残忍离开", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "继续播放激励视频", isEquals: false },
        { word: "放弃奖励离开", isEquals: true },
        { word: "评价并收下", isEquals: false },
        { word: "评价并关闭", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "知道了", isEquals: true },
        { word: "重新开始", isEquals: true },
        { word: "我知道了", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "开心收下", isEquals: true },
        { word: "拒绝", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "关闭", isEquals: true },
        { word: "禁止", isEquals: true },
        { word: "跳过", isEquals: false },
    ]

    this.AD_KEYWORDS = [
        { word: "领取奖励", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "再逛", isEquals: false },
        { word: "打开App体验15秒，即可获得奖励", isEquals: true },
        { word: "不用了", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "即可获得奖励", isEquals: false },
        { word: "稍后再说", isEquals: true },
        { word: "我要更快拿奖", isEquals: true },
        { word: "放弃福", isEquals: true },
        { word: "残忍离开", isEquals: true },
        { word: "体验APP", isEquals: false },
        { word: "坚持退出", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "打开第三方应用", isEquals: true },
        { word: "点击打开App拿奖励", isEquals: true },
        { word: "领取成功", isEquals: false },
        { word: "奖励已到账", isEquals: false },
        { word: "奖励已领取", isEquals: false },
        { word: "完成App下载", isEquals: false },
        { word: "抓住奖励机会", isEquals: true },
        { word: "我要直接拿奖励", isEquals: true },
        { word: "我要立即领奖", isEquals: false },
        { word: "恭喜获得奖励", isEquals: true },
        { word: "已成功领取奖励", isEquals: false },
        { word: "已成功领取福利", isEquals: false },
        { word: "点击按钮获取奖励", isEquals: false },
        { word: "继续播放视频内容", isEquals: false },
        { word: "继续播放激励视频", isEquals: false },
        { word: "点击广告可领取奖励", isEquals: false },
        { word: "点击广告，即可获得奖励", isEquals: false },
    ]

    this.INSTALL_ELEMENT = [
        "禁止",
        "允许",
        "取消",
        "已了解",
        "了解风险",
        "继续安装",
        "仍然安装",
        "不再提示",
        "安装新版本",
        "以后都允许",
        "查找类似应用",
    ]

    this.INSTALL_WORD = [
        { word: "不再提示", isEquals: false },
        { word: "允许", isEquals: true },
        { word: "了解风险", isEquals: false },
        { word: "已了解", isEquals: false },
        { word: "继续安装", isEquals: true },
        { word: "仍然安装", isEquals: true },
    ]

    this.state = {
        popupTrueCount: 0,
        popupFalseCount: 0,
    }

    this.init();
}

// ==================== 核心初始化和工具方法 ====================

WangYouPro.prototype.init = function () {

    if (this.isRoot) {
        this.root = tools.root;
        this.log(`已获得root权限`)
        this.AD_KEYWORDS.unshift(
            // { word: "点击下载", isEquals: true },
            // { word: "立即下载", isEquals: true },
            // { word: "下载", isEquals: false }
        );
    } else {
        this.Hid = new tools.Hid();
        this.log(`未获得root权限`)
    }

    this.Yolo = new tools.Yolo([
        { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
        { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
    ])

    const clickStrategy = {
        root: (x, y, delay, offset) => {
            offset = offset || 10;
            this.root.rootTap(x + random(-offset, offset), y + random(-offset, offset));
            sleep(delay || 2000);
            return true;
        },
        hid: (x, y, delay, offset) => {
            offset = offset || 10;
            this.Hid.mouseClick(x + random(-offset, offset), y + random(-offset, offset), delay || 2000);
            return true;
        }
    };

    this.click = this.isRoot ? clickStrategy.root : clickStrategy.hid;
    this.back = this.isRoot ? (delay) => { KeyCode(4); sleep(delay || 1000) } : (delay) => this.Hid.keyBack(delay || 1000);
    this.home = this.isRoot ? (delay) => { KeyCode(3); sleep(delay || 1000) } : (delay) => this.Hid.keyHome(delay || 1000);
}


/**
 * 停止脚本执行
 * @param {string} reason - 停止原因
 * @throws {Error} 抛出包含停止原因的错误
 */
WangYouPro.prototype.stop = function (reason) {
    this.clearAll(reason);
    throw new Error("退出脚本:" + reason);
}

/**
 * 打印日志信息
 * @param {string} text - 要打印的日志文本
 */
WangYouPro.prototype.log = function (text) {
    tools.utils.log(text, "#171BAB");
}

// ==================== OCR相关方法 ====================
/**
 * 执行OCR文字识别
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @returns {Array<{text:string,confidence:number,bounds:Object}>} OCR识别结果数组
 */
WangYouPro.prototype.getOcr = function (region) {
    let ocr = $ocr.create()
    let result = ocr.detect(captureScreen(), { region: region || [0, 0, device.width, device.height] });
    this.last_ocr_time = Date.now();
    ocr.release();
    return result;
}

/**
 * 检测关键词
 * @param {Array<{word: string, isEquals: boolean}|string>} words - 要识别的关键词数组
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array} [ocrResult] - OCR识别结果数组
 * @returns {Object} 识别结果对象，key为关键词，value为匹配结果
 */
WangYouPro.prototype.detectKeywords = function (words, isEquals, ocrResult) {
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
            x: ~~match.bounds.centerX(),
            y: ~~match.bounds.centerY(),
            bounds: match.bounds
        } : null;
    }
    return results;
}

/**
 * 双击指定坐标
 * @param {number} x - 横坐标
 * @param {number} y - 纵坐标
 * @param {number} [interval=100] - 两次点击之间的间隔（毫秒）
 */
WangYouPro.prototype.doubleClick = function (x, y, delay) {

    const cmd = `input tap ${x} ${y}`;
    delay = delay || 1;
    if (this.isRoot) {
        this.root.executeRootCommand(cmd);
        sleep(delay);
        this.root.executeRootCommand(cmd);
    } else {
        this.Hid.mouse.INSTANCE.click(x, y);
        sleep(delay);
       this.Hid.mouse.INSTANCE.click(x, y);
    }

};


/**
 * OCR识别指定文字
 * @param {string} word - 要识别的文字
 * @param {boolean} isEquals - 是否精确匹配，默认false
 * @param {Array<number>} region - 识别区域[x1,y1,x2,y2]，默认全屏
 * @param {Array<Object>} result - OCR识别结果，不传则重新识别
 * @returns {Object|null} 返回匹配到的OCR结果对象，包含text和bounds等信息
 */
WangYouPro.prototype.ocrWord = function (word, isEquals, region, result) {
    result = result || this.getOcr(region);
    isEquals = isEquals || false
    region = region || [0, 0, device.width, device.height];
    let [x1, y1, x2, y2] = region;
    let inRegion = (bounds) => bounds.left >= x1 && bounds.top >= y1 && bounds.right <= x1 + x2 && bounds.bottom <= y1 + y2;
    let target = result.find(res => res.text.includes(word) && inRegion(res.bounds));
    return target;
}
/**
 * OCR识别并点击文本
 * @param {string} word - 要点击的文本
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array<number>} [region] - OCR区域
 * @param {Array<Object>} [result] - 可选OCR数据
 * @returns {boolean} 点击是否成功
 */
WangYouPro.prototype.ocrClick = function (word, isEquals, region, result) {
    let target = this.ocrWord(word, isEquals, region, result);
    return target && !!this.click(target.bounds.centerX(), target.bounds.centerY())
}

/**
 * 使用PPOCR进行文字识别
 * @param {Array<number>} [region] - 识别区域
 * @returns {Array<{text:string,confidence:number,bounds:Object}>} PPOCR识别结果
 */
WangYouPro.prototype.ppocr = function (region) {
    region = region || [0, 0, device.width, device.height];
    var ppocr = $plugins.load("com.daowuya.ppocrv3");

    ppocr.init(false);
    var result = ppocr.ocr(captureScreen().bitmap, 0.3, region, 1);
    ppocr.exit();

    return result;
}

/**
 * 使用PPOCR识别并点击文本
 * @param {string} word - 要点击的文本
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array<number>} [region] - 识别区域
 * @param {Array<Object>} [result] - 可选PPOCR数据
 * @returns {boolean} 点击是否成功
 */
WangYouPro.prototype.ppocrClick = function (word, isEquals, region, result) {
    isEquals = false
    region = region || [0, 0, device.width, device.height];
    result = result || this.ppocr(region);

    let target = isEquals
        ? result.find(res => res.text === (word))
        : result.find(res => res.text.includes(word));

    return target && !!this.click(target.center[0], target.center[1])
}

// ==================== YOLO相关方法 ====================
/**
 * 使用YOLO模型识别目标
 * @param {string} [yoloName="2"] - 模型名称
 * @returns {Array<{label: string, prob: number, x: number, y: number}>} 识别结果数组
 */
WangYouPro.prototype.yoloFind = function (yoloName) {
    yoloName = yoloName || "2";
    let { prob, nms, size } = this.Yolo.config.find(m => m.model === yoloName).config || {};

    let boxes = this.Yolo.detect(captureScreen(), prob, nms, size, yoloName);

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
WangYouPro.prototype.yoloFindOne = function (region, labels, modelName, boxes) {
    region = region || [0, 0, device.width, device.height];
    labels = labels || ["X", "<"];
    modelName = modelName || "2";
    boxes = boxes || this.yoloFind(modelName);
    let target = boxes.find(box => {
        if (!labels.includes(box.label)) return false;
        let [x1, y1, x2, y2] = region;
        return box.x >= x1
            && box.x <= x2
            && box.y >= y1
            && box.y <= y2;
    });
    return target;
}

/**
 * 使用YOLO检测并点击目标
 * @param {Array<number>} [region] - 检测区域
 * @param {string|string[]} [label] - 目标标签
 * @param {string} [modelName] - 模型名称
 * @returns {boolean} 点击是否成功
 */
WangYouPro.prototype.yoloClickOne = function (region, label, modelName) {
    let target = this.yoloFindOne(region, label, modelName);
    return target && this.click(target.x, target.y);
}



// ==================== 广告处理相关方法 ====================
/**
 * 处理广告
 * @returns {void}
 */
WangYouPro.prototype.adHandle = function () {
    this.launchPackage(this.config.PACKAGE_NAME);

    /**
   * 获取广告等待时间
   * @returns {number} 等待时间(秒)
   */
    const getAdWaitTime = () => {
        let results = this.getOcr([0, 0, device.width, device.height * 0.15]);

        let match = results
            .map(res => res.text.match(/\d+/))
            .find(m => m && parseInt(m[0]) >= 3 && parseInt(m[0]) <= 88);

        return match ? parseInt(match[0]) : 30;
    }


    this.log(`开始处理广告...`);
    sleep(3000);
    let waitTime = 30;

    // 最多尝试5次获取实际广告等待时间
    for (let i = 0; i < 5 && waitTime === 30; i++) {
        waitTime = getAdWaitTime();
        this.log(waitTime !== 30 ?
            `获取到广告等待时间：${waitTime}秒`
            : `第${i + 1}次尝试获取广告等待时间`);
    }
    // 设置结束时间，额外增加10秒缓冲
    let endTime = Date.now() + (waitTime + 5) * 1000;
    let hasClickedDownload = false;
    this.launchPackage(this.config.PACKAGE_NAME);
    ad:
    while (Date.now() < endTime) {
        this.log(`广告剩余时间：${~~((endTime - Date.now()) / 1000)}秒`);
        this.launchPackage(this.config.PACKAGE_NAME);
        if (this.isRoot && !this.root.isInAdPage) {
            this.log("不在广告页面");
            return true;
        }

        // 优先处理 YOLO 检测对象
        let boxes = this.yoloFind();
        let hasBoth = ["X", "<"].every(label =>
            boxes.filter(box => box.y < device.height * 0.1 && box.label === label).length > 0
        );

        let btn = this.yoloFindOne(null, null, null, boxes);
        if (btn) {
            let { x, y, label } = btn;
            let w = device.width;
            let h = device.height;

            let isValid = !(y < h * 0.1) &&
                !(x > w * 0.226 && x < w * 0.77 && y > h * 0.302 && y < h * 0.744);

            if (isValid) {
                this.log(`点击广告关闭按钮：${label}，坐标：(${~~x}, ${~~y})`);
                this.click(x, y);
                sleep(1000);
            }
            if (hasBoth && !isValid) {
                this.log(`同时存在"X"和"<"按钮，点击处理`);
                this.click(x, y, 500);
                continue;
            }
        }

        // 处理 OCR 识别对象
        let result = this.getOcr();
        let ocrResults = this.detectKeywords(this.AD_KEYWORDS, false, result);

        if (this.isRoot) {
            this.root.installApkFile();
        }

        ocr:
        for (let { word } of this.AD_KEYWORDS) {
            let pos = ocrResults[word];
            if (!pos) continue;

            this.log(`检测到广告关键词：${pos.text}，坐标：(${pos.x}, ${pos.y})`);
            switch (word) {
                case "下载":
                    if (hasClickedDownload) break;
                    hasClickedDownload = true;
                    this.click(pos.x, pos.y);
                    this.ocrClick("安装", true, [0, device.height * 0.9, device.width, device.height * 0.1]);
                    break ocr;

                case "我要立即领奖":
                case "我要更快拿奖":
                case "我要直接拿奖励":
                    this.click(pos.x, pos.y);
                    this.home();
                    sleep(15 * 1000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "点击广告，即可获得奖励":
                case "点击广告可领取奖励":
                    this.click(device.width * 0.9, device.height * 0.9, 5000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ocr;

                case "点击按钮获取奖励":
                    this.click(device.width / 2, device.height * 0.6);
                    sleep(15 * 1000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "完成App下载":
                    this.click(device.width / 2, device.height * 0.9);
                    this.click(device.width / 2, device.height - 100, 10000);
                    break ocr;

                case "打开第三方应用":
                case "点击打开App拿奖励":
                    this.click(pos.x, pos.y, 500);
                    sleep(1000);
                    this.ocrClick("允许", true)
                    sleep(20000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "体验APP":
                case "点击广告":
                case "即可获得奖励":
                    this.click(device.width / 2, device.height * 0.9, 500);
                    sleep(2000);
                    this.ocrClick("立即下载", true);
                    this.home(15 * 1000);
                    this.launchPackage(this.config.PACKAGE_NAME);
                    break ad;

                case "再逛":
                    let match = pos.text.match(/(\d+)/);
                    if (match) endTime = Date.now() + (parseInt(match[1]) + 5) * 1000;
                    while (Date.now() < endTime) {
                        this.swipe("up");
                        sleep(1000);
                    }
                    break ad;

                case "领取成功":
                case "奖励已领取":
                case "奖励已到账":
                case "恭喜获得奖励":
                case "已成功领取奖励":
                case "已成功领取福利":
                    this.yoloClickOne();
                    break ad;

                default:
                    this.click(pos.x, pos.y, 500);
            }
        }
    }

    // 结尾再次确认是否还在广告中，确保彻底完成
    let finalWait = getAdWaitTime();
    if (finalWait > 5 && finalWait < 20) {
        this.log(`再次检测到广告倒计时 ${finalWait} 秒，额外等待...`);
        sleep((finalWait + 5) * 1000);
    }
    sleep(2000);
    this.handlePopups()
    this.log(`广告处理完成第 ${++count} 次`);
};

// ==================== 弹窗处理相关方法 ====================
/**
 * 处理弹窗
 * @param {Array} [result] - OCR识别结果数组
 * @returns {boolean} 是否成功处理弹窗
 */
WangYouPro.prototype.handlePopups = function (result) {
    result = result || this.getOcr();

    // 检查安装页面
    let installMatches = this.INSTALL_ELEMENT.filter(word =>
        result.find(res => res.text.includes(word))
    );
    if (installMatches.length > 2) {
        this.log(`检测到${installMatches.length}个安装相关按钮，执行安装操作`);
        this.install();
    }

    // 检测弹窗关键词
    let ocrResults = this.detectKeywords(this.KEY_WORDS, false, result);
    for (let { word } of this.KEY_WORDS) {
        let pos = ocrResults[word];
        if (!pos) continue;

        this.log(`检测到弹窗关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
        this.popupHandleCount(true);
        switch (word) {
            case "关闭":
            case "跳过":
                if (pos.y > device.height * 0.9) continue;
                this.click(pos.bounds.right - 10, pos.bounds.bottom - 10);
                break;

            case "立即领取":
                if (pos.y < device.height * 0.55) continue;
                if (pos.y > device.height * 0.7) continue;
                this.click(pos.x, pos.y);
                this.adHandle();
                this.state.popupTrueCount = 0;
                return true;
            case "去逛街继续领取":
                this.click(pos.x, pos.y);
                let endTime = Date.now() + 65 * 1000;
                while (Date.now() < endTime) {
                    sleep(random(3000, 5000));
                    Math.random() > 0.8 ? this.swipe("down") : this.swipe("up");
                }
                this.back(1000)
                return true
            case "双倍领取":
            case "開":
            case "领取奖励":
            case "看视频翻倍":
            case "看视频再领":
            case "看视频最高领":
            case "看视频再得":
            case "看视频最高":
            case "最高再领":
            case "看视频赚更多":
            case "看广告赚更多":
            case "看广告再得":
            case "看视频最高得":
            case "看小视频再领":
            case "看视频继续翻":
            case "看广告视频再赚":
            case "看视频立即领取":
            case "看视频最高再领":
            case "看小视频最高再领":
            case "看小视频再领":
            case "再看一个获取更多奖励":
                this.click(pos.x, pos.y);
                this.adHandle();
                this.state.popupTrueCount = 0;
                return true;

            default:
                this.click(pos.x, pos.y);
                return true;
        }
    }

    // 检查广告按钮
    let ad_btn = this.yoloFindOne();
    if (!ad_btn) return this.popupHandleCount(false)

    this.log(`检测到广告按钮，点击：${ad_btn.label}，坐标：(${~~(ad_btn.x)}, ${~~(ad_btn.y)})`);
    this.click(ad_btn.x, ad_btn.y);
    return this.popupHandleCount(true);
}

/**
 * 弹窗处理计数
 * @param {boolean} success - 是否处理成功
 * @returns {boolean} 处理结果
 */
WangYouPro.prototype.popupHandleCount = function (success) {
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
        sleep(3000);
        this.launchPackage(this.config.PACKAGE_NAME);
        return false;
    }

    this.state[countKey]++;
    return success;
}


WangYouPro.prototype.launchPackage = function () {
    if (this.isRoot) {
        this.root.launchApp(this.config.PACKAGE_NAME, 8)
    } else {
        launchPackage(this.config.PACKAGE_NAME);
    }

}

// ==================== 其他工具方法 ====================
/**
 * 随机偏移点击
 * @param {number} x - 点击X坐标
 * @param {number} y - 点击Y坐标
 * @param {number} [delay=2000] - 点击延迟
 * @returns {boolean} 点击是否成功
 */
WangYouPro.prototype.clickRandom = function (x, y, delay) {
    delay = delay || 2000;
    return !!this.click(x + random(-10, 10), y + random(-10, 10), delay)
}

WangYouPro.prototype.randomLike = function (rate) {
    if (Math.random() < rate) {
        this.log(`随机点赞`);
        let [x, y] = [device.width * 0.5 + random(-100, 100), device.height * 0.5 + random(-100, 100)];
        this.click(x, y, 10);
        this.click(x, y, 50);
    }
}

WangYouPro.prototype.randomComment = function (rate) {
    if (Math.random() > rate) return;
    this.log(`随机评论`);
    this.click(device.width * 0.9, device.height * 0.62);

    // 获取OCR识别的文本
    let ocrResults = this.ppocr([0, device.height * 0.4, device.width, device.height * 0.9]);
    let message = "";

    // 检查OCR结果是否有效
    if (ocrResults && ocrResults.length > 0) {
        message = ocrResults
            .map(item => item.text)
            .filter(text => text && text.length > 8 && !/\d/.test(text) && !/[a-zA-Z]/.test(text))
            .join('\n');
    } else {
        this.log("OCR识别失败，未获取到有效文本");
        return;
    }

    // 如果没有提取到有效文本，提前返回
    if (!message) {
        this.log("未找到合适的评论文本");
        return;
    }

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
            setClip(outPutMessage);
            this.click(device.width * 0.5, device.height - 100)
            // .keyPaste();
            this.ocrClick("发送", true);
            this.back();
        } else {
            this.log("API响应无效或格式不正确");
        }
    } catch (e) {
        this.log("评论过程出错: " + e.message);
    }
}
/**
 * 模拟贝塞尔曲线滑动操作（改进版）
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} step - 贝塞尔点数，越多越平滑，默认12
 * @param {number} offset - 偏移扰动量（控制轨迹弧度），默认100
 * @param {number} ratio - 滑动距离比例（相对屏幕宽高），默认0.8
 * @returns {boolean}
 */
WangYouPro.prototype.swipe = function (direction, step, offset, ratio) {
    step = typeof step === "number" ? step : 12;
    offset = typeof offset === "number" ? offset : 100;
    ratio = typeof ratio === "number" ? ratio : 0.8;

    let x1, y1, x2, y2;
    switch (direction) {
        case "down":
            y1 = device.height * 0.2;
            y2 = y1 + device.height * ratio;
            x1 = x2 = device.width / 2 + random(-offset, offset);
            break;

        case "up":
            y1 = device.height * 0.8;
            y2 = y1 - device.height * ratio;
            x1 = x2 = device.width / 2 + random(-offset, offset);
            break;

        case "left":
            x1 = device.width * 0.75;
            x2 = x1 - device.width * ratio;
            y1 = y2 = device.height * 0.5 + random(-offset, offset);
            break;

        case "right":
            x1 = device.width * 0.25;
            x2 = x1 + device.width * ratio;
            y1 = y2 = device.height * 0.5 + random(-offset, offset);
            break;

        default:
            return false;
    }

    // 控制点（控制曲线形状）
    const controlX = (x1 + x2) / 2;
    const controlY = (y1 + y2) / 2 - offset;

    // 构造贝塞尔路径点
    const points = [];
    for (let i = 0; i < step; i++) {
        let t = i / step;
        let x = (1 - t) * (1 - t) * x1 + 2 * (1 - t) * t * controlX + t * t * x2;
        let y = (1 - t) * (1 - t) * y1 + 2 * (1 - t) * t * controlY + t * t * y2;
        points.push([x, y]);
    }

    // 执行滑动
    if (this.isRoot) {
        this.root.rootSwipe(x1, y1, x2, y2, 300);
    } else {
        this.Hid.mouseDown(x1, y1, 1);
        for (let i = 1; i < points.length; i++) {
            this.Hid.mouseMove(points[i][0], points[i][1], 1);
        }
        this.Hid.mouseUp(1);
    }

    return true;
};


/**
 * 从指定起点开始模拟滑动操作
 * @param {number} x1 - 起点X坐标
 * @param {number} y1 - 起点Y坐标
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} [distance=300] - 滑动距离
 * @param {number} [step=15] - 滑动步数
 * @returns {boolean} 滑动是否成功
 */
WangYouPro.prototype.swipeFromStart = function (x1, y1, direction, distance, step) {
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

    if (this.isRoot && this.root) {
        this.root.rootSwipe(x1, y1, x2, y2, 500)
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
WangYouPro.prototype.clearAll = function (reason) {
    if (this.isRoot) return tools.root.killAllPackage();
    if (!this.Hid) return false;
    const region = [device.width * 0.4, device.height * 0.8, device.width * 0.6, device.height];
    this.log(`清除后台，原因：${reason}`);

    this.Hid.keyHome(50).keyHome(50).keyRecent(1000)


    if (this.yoloClickOne(region, ["X"], "2") || this.yoloClickOne(region, ["trash"], "trash")) return true;

    this.Hid.keyHome(500)
        .mouseDown(device.width * 0.5, device.height, 1)
        .mouseMove(device.width * 0.5, 0, 300)
        .mouseUp(1000);

    return this.ppocrClick("清除", true, region);
}

/**
 * 获取任务信息（匹配最接近标题的按钮）
 * @param {string|RegExp} title - 任务标题
 * @param {string|Array<string|RegExp>} button - 按钮文本
 * @param {number} [height=100] - 搜索高度范围
 * @param {Array} [result] - OCR识别结果
 * @returns {Object|null} 任务按钮信息
 */
WangYouPro.prototype.task_information = function (title, button, height, result) {
    height = height || device.height * 0.1;
    result = result || this.getOcr();
    if (!title || !button) return null;

    let patterns = Array.isArray(button) ? button : [button];

    // 先找标题
    let titleRes = result.find(r =>
        title instanceof RegExp ? title.test(r.text) : r.text.includes(title)
    );
    if (!titleRes) return null;

    // 过滤出高度范围内的按钮候选
    let candidates = result.filter(r =>
        r.bounds.top >= titleRes.bounds.top &&
        r.bounds.top <= titleRes.bounds.top + height
    );

    // 优先找完全匹配的按钮文本
    let exactMatch = candidates.find(r =>
        patterns.some(pat => {
            if (pat instanceof RegExp) return pat.test(r.text);
            else return r.text === pat; // 完全匹配
        })
    );

    if (exactMatch) {
        return {
            text: exactMatch.text,
            x: exactMatch.bounds.centerX(),
            y: exactMatch.bounds.centerY(),
        };
    }

    // 找不到完全匹配，找模糊匹配按钮（包含或正则）
    let fuzzyCandidates = candidates.filter(r =>
        patterns.some(pat =>
            pat instanceof RegExp ? pat.test(r.text) : r.text.includes(pat)
        )
    );

    if (fuzzyCandidates.length === 0) return null;

    // 找离标题高度最近的按钮
    let nearestBtn = fuzzyCandidates.reduce((nearest, current) => {
        let currentDist = Math.abs(current.bounds.top - titleRes.bounds.top);
        let nearestDist = Math.abs(nearest.bounds.top - titleRes.bounds.top);
        return currentDist < nearestDist ? current : nearest;
    });

    return {
        text: nearestBtn.text,
        x: nearestBtn.bounds.centerX(),
        y: nearestBtn.bounds.centerY(),
    };
};



/**
 * 计算偏移后的坐标
 * @param {number} centerX - 中心点X坐标
 * @param {number} centerY - 中心点Y坐标
 * @param {number} [offsetX=0] - 偏移X坐标
 * @param {number} [offsetY=0] - 偏移Y坐标
 * @param {boolean} [debug=false] - 是否开启调试模式
 * @returns {{ x: number, y: number }} - 偏移后的坐标对象
 */
WangYouPro.prototype.getOffsetPosition = function (centerX, centerY, offsetX, offsetY, debug) {
    offsetX = offsetX || 0;
    offsetY = offsetY || 0;
    debug = debug || false;

    const x = centerX + offsetX;
    const y = centerY + offsetY;

    if (debug) {
        this.log(`中心点: (${centerX}, ${centerY})`);
        this.log(`偏移量: (${offsetX}, ${offsetY})`);
        this.log(`偏移后坐标: (${x}, ${y})`);
    }

    return { x, y };
};


//偏移点击
/**
 * 偏移点击
 * @param {number} centerX - 中心点X坐标
 * @param {number} centerY - 中心点Y坐标
 * @param {number} [offsetX=0] - 偏移X坐标
 * @param {number} [offsetY=0] - 偏移Y坐标
 * @param {boolean} [debug=false] - 是否开启调试模式
 * @returns {void}
 */
WangYouPro.prototype.tapByOffset = function (centerX, centerY, offsetX, offsetY, debug) {
    offsetX = offsetX || 0;
    offsetY = offsetY || 0;
    debug = debug || false;
    let tapX = centerX + offsetX;
    let tapY = centerY + offsetY;

    if (debug) {
        this.log(`中心点: (${centerX}, ${centerY})`);
        this.log(`偏移后点击坐标: (${tapX}, ${tapY})`);
    }

    if (
        tapX >= 0 && tapY >= 0
    ) {
        this.click(tapX, tapY);
        return true; // 在屏幕范围内，点击有效
    } else {
        if (debug) console.warn("点击坐标超出屏幕范围，未执行点击");
        return false; // 坐标非法，未执行点击
    }
}

exports.WangYouPro = WangYouPro;