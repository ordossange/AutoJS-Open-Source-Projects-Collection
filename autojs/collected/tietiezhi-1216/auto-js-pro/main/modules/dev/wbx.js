var tools = require("../tools");
var { root } = tools

var UiPoco = root.UiPoco;
let poco = new UiPoco();
/**
 * WangYou - 用于处理广告弹窗、安装等自动化操作
 * @class
 * @constructor
 */
function WangYou(config) {
    this.config = config || {};
    this.duration = 10;
    this.Hid = new tools.Hid();
    this.Yolo = new tools.Yolo([
        { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
        { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
        // { model: "hand", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 }, className: ["hand"] },
        // { model: "finger", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["手指"], },
    ])
    this.KEY_WORDS = [
        { word: "双倍领取", isEquals: true },
        { word: "看视频再领", isEquals: false },
        { word: "看视频立即领取", isEquals: true },
        { word: "看视频最高再领", isEquals: false },
        { word: "看小视频最高再领", isEquals: false },
        { word: "再看一个获取更多奖励", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "关闭", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "跳过", isEquals: false },
        { word: "坚持退出", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "残忍离开", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "我知道了", isEquals: true },
        { word: "确认关闭", isEquals: true },
        { word: "关闭广告", isEquals: true },
        // { word: "开心收下", isEquals: true },
        { word: "放弃奖励离开", isEquals: true },

    ]
    // 如果不是 com.xfyl.lkjx.plus，才加上“领取奖励”
    if (this.config.APP_PACKAGE_NAME !== "com.xfyl.lkjx.plus") {
        this.KEY_WORDS.unshift({ word: "领取奖励", isEquals: true });
    }
    this.AD_KEYWORDS = [
        { word: "残忍离开", isEquals: true },
        // { word: "立即下载", isEquals: true },
        { word: "再逛", isEquals: false },
        { word: "不用了", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "长按加速视频", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "奖励已到账", isEquals: false },
        { word: "奖励已领取", isEquals: false },
        { word: "抓住奖励机会", isEquals: true },
        { word: "继续播放视频内容", isEquals: false },
        { word: "我要直接拿奖励", isEquals: true },
        { word: "点击广告可领取奖励", isEquals: false },
        { word: "立刻前往", isEquals: true },
        { word: "留下来看看", isEquals: false },
    ]

    this.INSTALL_ELEMENT = [
        "安装新版本",
        "不再提示",
        "允许",
        "以后都允许",
        "查找类似应用",
        "已了解",
        "了解风险",
        "取消",
        "继续安装",
        "仍然安装",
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

    this.MAX_CONSECUTIVE_COUNT = 10
    this.OCR_CACHE = {}
}

WangYou.tools = tools
WangYou.prototype.init = function (hid, yolo) {
    this.Hid = hid
    this.Yolo = yolo
}
/**
 * 随机偏移点击
 * @param {number} x - 点击X坐标
 * @param {number} y - 点击Y坐标
 */
WangYou.prototype.hid_random_click = function (x, y) {
    return !!this.Hid.mouseClick(x + random(-10, 10), y + random(-10, 10))
};



/**
 * 查找并点击指定文本元素
 * @param {string} text - 要查找的文本内容
 * @param {number} [timeout=500] - 查找超时时间,默认500ms
 * @returns {boolean} 是否成功点击
 */
WangYou.prototype.clickIfFound = function (text, timeout) {
    timeout = typeof timeout === "number" ? timeout : 1000;

    var element = poco.text(text).findOne(timeout);
    if (element) {
        this.log("点击文本: " + text);
        var xy = element.getXY();
        console.log("点击的控件文本: " + text + "，坐标: (" + xy.x + ", " + xy.y + ")");
        return this.hid_random_click(xy.x, xy.y);
    } else {
        this.log("未找到文本: " + text);
        return false;
    }
}

/**
 * 查找指定文本的 UI 元素
 * @param {string} text - 要查找的文本内容
 * @param {number} [timeout=500] - 查找超时时间，默认500ms
 * @returns {object|null} 匹配到的 UI 元素对象，找不到则返回 null
 */
WangYou.prototype.findElement = function (text, timeout) {
    timeout = typeof timeout === "number" ? timeout : 500;

    var element = poco.text(text).findOne(timeout);
    if (element) {
        var xy = element.getXY();
        console.log("控件文本: " + text + "，坐标: (" + xy.x + ", " + xy.y + ")");
        return element;
    } else {
        this.log("未找到文本: " + text);
        return null;
    }
};

/**
 * 根据控件 ID 查找并点击 UI 元素（带随机偏移点击）
 * @param {string} id - 控件的完整资源 ID（如 com.xxx.xxx:id/xxx）
 * @param {number} [timeout=500] - 查找超时时间，默认500ms
 * @returns {boolean} 是否点击成功
 */
WangYou.prototype.findAndClickById = function (id, timeout) {
    timeout = typeof timeout === "number" ? timeout : 500;

    var element = poco.id(id).findOne(timeout);

    if (element) {
        this.log("Id点击: " + id);
        const xy = element.getXY();
        console.log("点击的控件 ID: " + id + "，坐标: (" + xy.x + ", " + xy.y + ")");
        return this.hid_random_click(xy.x, xy.y);
    } else {
        this.log("未找到 ID 元素: " + id);
        return false;
    }
};


/**
 * 动态生成正则表达式匹配文本
 * @param conditionStr  内容 如：红包提现&&我的红包||全额提现
 * @returns {RegExp} 正则表达式
 *
 * 用法：
 * // 生成复合正则
 * const dynamicRegex = utils.buildRegex("红包提现&&我的红包||全额提现");
 *
 * // 使用示例
 *this.log(dynamicRegex.test("点击红包提现查看我的红包")); // true（同时包含两个关键词）
 *this.log(dynamicRegex.test("立即全额提现"));             // true（匹配或条件）
 *this.log(dynamicRegex.test("我的红包余额"));            // false（缺少"红包提现"）
 */
WangYou.prototype.buildRegex = function (conditionStr) {
    const orGroups = conditionStr.split('||').map(group => {
        const keywords = group.split('&&').map(k => `(?=.*${k.trim()})`);
        return keywords.join('');
    });
    return new RegExp(`^${orGroups.join('|')}`, 'i');
}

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
WangYou.prototype.tapByOffset = function (centerX, centerY, offsetX, offsetY, debug) {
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
        this.Hid.mouseClick(tapX, tapY);
        return true; // 在屏幕范围内，点击有效
    } else {
        if (debug) console.warn("点击坐标超出屏幕范围，未执行点击");
        return false; // 坐标非法，未执行点击
    }
}
/**
 * 计算偏移后的坐标
 * @param {number} centerX - 中心点X坐标
 * @param {number} centerY - 中心点Y坐标
 * @param {number} [offsetX=0] - 偏移X坐标
 * @param {number} [offsetY=0] - 偏移Y坐标
 * @param {boolean} [debug=false] - 是否开启调试模式
 * @returns {{ x: number, y: number }} - 偏移后的坐标对象
 */
WangYou.prototype.getOffsetPosition = function (centerX, centerY, offsetX, offsetY, debug) {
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

/**
 * 将区域从 [x, y, width, height] 转为 [x1, y1, x2, y2]
 * @param {[number, number, number, number]} region
 * @returns {[number, number, number, number]}
 */
WangYou.prototype.toXY2 = function (region) {
    const [x, y, w, h] = region;
    return [x, y, x + w, y + h];
}

/**
 *  偏移值
 * @param {*} x 
 * @param {*} y 
 * @returns 
 */
WangYou.prototype.rootTapRandom = function (x, y) {
    return !!this.hid_random_click(x + random(-10, 10), y + random(-10, 10))
};
/**
 * 执行OCR识别
 * @param {Array<number>} [region] - [x1,y1,x2,y2]
 * @returns {Array<{text:string,confidence:number,bounds:Object}>}
 */
WangYou.prototype.getOcr = function (region) {
    region = region || [0, 0, device.width, device.height];
    let ocr = $ocr.create()
    let result = ocr.detect(captureScreen(), { region: region });
    this.last_ocr_time = Date.now();
    if (Date.now() - this.last_ocr_time <= 500) sleep(500 - (Date.now() - this.last_ocr_time))
    ocr.release();
    return result;
}


/**
 * 使用 OCR 获取指定关键词的位置并进行缓存
 * @param {string} keyword - 要查找的关键词
 * @param {boolean} [isEquals=false] - 是否精确匹配关键词（默认为包含匹配）
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @returns {{x: number, y: number} | null} - 返回该关键词的中心坐标对象，如果未找到则返回 null
 */
WangYou.prototype.cache_word = function (keyword, isEquals, region) {
    isEquals = isEquals || false;

    if (this.OCR_CACHE[keyword]) return this.OCR_CACHE[keyword];

    let result = this.getOcr(region);
    let pos = isEquals ? result.find(res => res.text === keyword) :
        result.find(res => res.text.includes(keyword));

    if (!pos) return null;

    return this.OCR_CACHE[keyword] = {
        x: ~~pos.bounds.centerX(),
        y: ~~pos.bounds.centerY()
    };
};

/**
 * 使用 OCR 缓存点击指定关键词位置
 * @param {string} keyword - 要点击的关键词
 * @param {boolean} [isEquals=false] - 是否精确匹配关键词（默认为包含匹配）
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @returns {boolean} - 如果成功点击则返回 true，否则返回 false
 */
WangYou.prototype.cache_click = function (keyword, isEquals, region) {
    let t = this.cache_word(keyword, isEquals, region);
    if (!t) return false;

    return !!this.Hid.mouseClick(t.x, t.y);
};

/**
 * 使用PPOCR进行文字识别
 * @param {Array<number>} [region] - 识别区域
 * @returns {Array<{text:string,confidence:number,bounds:Object}>}
 */
WangYou.prototype.ppocr = function (region) {
    region = region || [0, 0, device.width, device.height];
    var ppocr = $plugins.load("com.daowuya.ppocrv3");

    ppocr.init(false);
    var result = ppocr.ocr(captureScreen().bitmap, 0.3, region, 1);
    ppocr.exit();

    return result;
};
/**
 * 使用PPOCR识别并点击文本    性能比OCR高,识别率高,重要操作PPOCE
 * @param {string} word - 要点击的文本内容
 * @param {boolean} [isEquals=false] - 是否精确匹配文本
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @param {Array<{text:string,confidence:number,center:Array<number>}>} [result] - PPOCR识别结果
 * @returns {boolean} 点击是否成功
 */

WangYou.prototype.ppocrClick = function (word, isEquals, region, result) {
    isEquals = false
    region = region || [0, 0, device.width, device.height];
    result = result || this.ppocr(region);

    let target = isEquals
        ? result.find(res => res.text === (word))
        : result.find(res => res.text.includes(word));

    return target && !!this.Hid.mouseClick(target.center[0], target.center[1])
}

/**
 * OCR并点击
 * @param {string} word - 要点击的文本
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array<number>} [region] - OCR区域
 * @param {Array<Object>} [result] - 可选OCR数据
 * @returns {boolean} 点击是否成功
 */
WangYou.prototype.ocrClick = function (word, isEquals, region, result) {
    isEquals = isEquals || false
    region = region || [0, 0, device.width, device.height];
    result = result || this.getOcr(region);

    let target = isEquals
        ? result.find(res => res.text === (word))
        : result.find(res => res.text.includes(word));

    return target && !!this.Hid.mouseClick(target.bounds.centerX(), target.bounds.centerY())
}

/**
 * OCR文字识别（关键词识别）
 * @param {Array<{word: string, isEquals: boolean}|string>} words - 要识别的关键词数组
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array} [ocrResult] - OCR识别结果数组
 * @returns {Object} 识别结果对象
 */
WangYou.prototype.detectKeywords = function (words, isEquals, ocrResult) {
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
 * 使用 YOLO 模型识别图像中的目标，并返回中心坐标
 * @param {string} [yoloName="2"] - 模型名称，可选值："2"、"trash"、"hand"、"finger"
 * @returns {Array<{label: string, x: number, y: number}>} - 返回检测到的目标数组，包含标签与中心点坐标
 */
WangYou.prototype.yoloFind = function (yoloName) {
    yoloName = yoloName || "2";
    let models = [
        { model: "2", prob: 0.3, nms: 0.45, size: 960 },
        { model: "trash", prob: 0.3, nms: 0.45, size: 680 },
        { model: "hand", prob: 0.3, nms: 0.45, size: 960 },
        { model: "finger", prob: 0.3, nms: 0.45, size: 680 },
    ];
    let { prob, nms, size } = models.find(m => m.model === yoloName) || {};
    let boxes = this.Yolo.detect(captureScreen(), prob, nms, size, yoloName);
    return boxes
        .map(b => ({
            label: b.label,
            x: ~~((b.x1 + b.x2) / 2),
            y: ~~((b.y1 + b.y2) / 2)
        }));
};
/**
 * 在指定区域内查找指定标签的 YOLO 目标
 * @param {Array<number>} [region=[0, 0, device.width, device.height]] - 区域范围 [x1, y1, x2, y2]
 * @param {string|string[]} [labels=["X", "<"]] - 目标标签，可为字符串或标签数组
 * @param {string} [modelName="2"] - 使用的 YOLO 模型名称
 * @returns {{label: string, x: number, y: number} | null} - 返回匹配的目标中心点及标签，未找到返回 null
 */
WangYou.prototype.yoloFindOne = function (region, labels, modelName, boxes) {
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
};
/**
 * 使用 YOLO 检测并点击第一个符合标签的目标
 * @param {Array<number>} [region] - 检测范围区域 [x1, y1, x2, y2]
 * @param {string|string[]} [labels] - 待匹配的标签或标签数组
 * @param {string} [modelName] - YOLO 模型名称
 * @returns {boolean} - 如果点击成功返回 true，否则 false
 */
WangYou.prototype.yoloClickOne = function (region, label, modelName) {
    let target = this.yoloFindOne(region, label, modelName);
    return target && !!this.Hid.mouseClick(target.x, target.y);
};
/**
 * 获取任务信息
 * @param {string} title - 任务标题
 * @param {string|Array<string>} button - 按钮文本
 * @param {number} [height] - 搜索高度
 * @param {Array} [result] - OCR识别结果数组
 * @returns {Object|null} 任务信息对象
 */
WangYou.prototype.task_information = function (title, button, height, result) {
    height = height || 100;
    result = result || this.getOcr();
    let titleRes = result.find(r =>
        title instanceof RegExp ? title.test(r.text) : r.text.includes(title)
    );

    if (!titleRes) return null;

    let patterns = Array.isArray(button) ? button : [button];
    let btnRes = result.find(r => patterns
        .some(pat => pat instanceof RegExp ? pat.test(r.text) : r.text.includes(pat))
        && r.bounds.top >= titleRes.bounds.top
        && r.bounds.top <= titleRes.bounds.top + height
    );

    return btnRes && {
        text: btnRes.text,
        x: btnRes.bounds.centerX(),
        y: btnRes.bounds.centerY(),
    };
};


/**
 * 弹窗处理计数
 * @param {boolean} success - 是否处理成功
 * @returns {boolean} 处理结果
 */
WangYou.prototype.popupHandleCount = function (success) {
    let [countKey, resetKey] = success
        ? ['popupTrueCount', 'popupFalseCount']
        : ['popupFalseCount', 'popupTrueCount'];

    this.state[countKey] = this.state[countKey] || 0;
    this.state[resetKey] = 0;

    let threshold = this.MAX_CONSECUTIVE_COUNT;

    if (this.state[countKey] >= threshold) {
        this.state[countKey] = 0;
        tools.utils.submitScreenshots(captureScreen(), `连续点击`);
        console.log(`连续点击次数达到阈值 ${threshold}`);
        root.killPackage(this.config.APP_PACKAGE_NAME);
        sleep(5000);
        root.launchApp(this.config.APP_PACKAGE_NAME);
        return false;
    }

    this.state[countKey]++;
    return success;
}

// 关闭按钮
WangYou.prototype.closeButton = function (region) {
    region = region || [0, 0, device.width, device.height];
    try {
        let ppocr = this.clickIfFound('跳过', 200);
        let yolo = this.yoloClickOne(region);
        return ppocr || yolo;
    } catch (e) {
        console.error(`关闭按钮处理出错：${e.message}`);
        return false;
    }
}

/**
 * 获取广告等待时间
 * @returns {number} 等待时间(秒)
 */
WangYou.prototype.getAdWaitTime = function () {
    let results = this.ppocr([0, 0, device.width, device.height * 0.2]);

    let match = results
        .map(res => res.text.match(/\d+/))
        .find(m => m && m[0] >= 8 && m[0] <= 88);

    return match ? parseInt(match[0]) : 30;
}
/**
 * 处理广告
 */
WangYou.prototype.adHandle = function () {
    this.log(`开始处理广告...`);
    let waitTime = 30;

    // 初步尝试获取广告按钮或等待时间
    for (let i = 0; i < 5; i++) {
        waitTime = this.getAdWaitTime();
        if (waitTime !== 30) {
            this.log(`获取到广告等待时间：${waitTime}秒`);
            break;
        }
        this.log(`第${i + 1}次尝试获取广告等待时间`);
        sleep(1000);
    }

    const endTime = Date.now() + (waitTime + 10) * 1000;
    this.log(`广告等待时间：${waitTime + 15}秒`);

    outerLoop:
    while (Date.now() < endTime) {
        this.log(`广告剩余时间：${~~((endTime - Date.now()) / 1000)}秒`);
        root.launchApp(this.config.APP_PACKAGE_NAME, 5);

        this.ocrClick("跳过", true, [
            0,                         // x: 从最左侧开始
            device.height * 0.1,       // y: 从高度 10% 处开始
            device.width,              // width: 全屏宽度
            device.height * 0.9        // height: 高度为屏幕的 90%
        ]);

        // 优先处理yolo检测对象
        let boxes = this.yoloFind();
        let labels = boxes.map(box => box.label);
        let hasBoth = ["X", "<"].every(label => labels.includes(label));
        let btn = this.yoloFindOne(null, null, null, boxes);
        if (btn && typeof btn.x === 'number' && typeof btn.y === 'number') {
            let { x, y, label } = btn;
            let w = device.width;
            let h = device.height;
            let isValid = !(y < h * 0.1); // 顶部“X”按钮

            if (isValid) {
                this.log(`点击广告关闭按钮：${label}，坐标：(${~~x}, ${~~y})`);
                this.Hid.mouseClick(x, y);
                sleep(1000);
            }

            if (hasBoth) this.Hid.mouseClick(x, y, 500);
        }
        if (!root.isInAdPage()) {
            this.log(`未检测到广告页面，跳过处理`);
            return;
        }
        // OCR 检测处理
        let ocrResult = this.getOcr();
        let ocrMatches = this.detectKeywords(this.AD_KEYWORDS, false, ocrResult);
        this.installApp();
        ocrDispose:
        for (let { word } of this.AD_KEYWORDS) {
            let pos = ocrMatches[word];
            if (!pos) continue;

            this.log(`检测到广告关键词：${pos.text}，坐标：(${pos.x}, ${pos.y})`);
            switch (word) {
                case "继续观看":
                    this.Hid.mouseClick(pos.x, pos.y);
                    break ocrDispose;
                case "点击广告可领取奖励":
                    this.Hid.mouseClick(device.width * 0.9, device.height * 0.9);
                    this.log("等待5秒");
                    sleep(5000);
                    launchApp(this.config.APP_PACKAGE_NAME);
                    break ocrDispose;

                case "我要直接拿奖励":
                    this.Hid.mouseClick(pos.x, pos.y);
                    sleep(1000);

                    this.log("等待15秒");
                    this.installApp();
                    sleep(15000);
                    break outerLoop;

                case "再逛":
                    root.swipeUp();
                    break ocrDispose;

                case "奖励已到账":
                    this.Hid.mouseClick(pos.bounds.right + 20, pos.y);
                    return;
                case "长按加速视频":
                    let { x, y } = this.getOffsetPosition(pos.x, pos.y, 37, -245)
                    this.Hid.mouseDown(x,y,13000);
                    break outerLoop;
                case "奖励已领取":
                    this.Hid.mouseClick(pos.bounds.right - 20, pos.bounds.bottom - 20);
                    return;
                case "立刻前往":
                    this.Hid.mouseClick(pos.bounds.right - 20, pos.bounds.bottom - 20);
                    this.log("等待8秒");

                    sleep(7500)
                    Back;
                    return;
                default:
                    this.Hid.mouseClick(pos.x, pos.y);
                    sleep(1000);
                    break ocrDispose;
            }
        }

    }
    // 清理弹窗
    sleep(1500);
    while (this.handlePopups()) {
        sleep(1500);
    }
    this.log(`广告处理完成`);
};


WangYou.prototype.installApp = function () {
    //安装应用文件夹下的所有apk文件
    if ((msg = root.installApkFile(this.config.APP_PACKAGE_NAME)) && msg) {
        log('=====安装信息=====\n', msg, '\n=================================================================================\n')
    }
}
/**
 * 打印日志信息
 * @param {string} text - 要打印的日志文本
 * @description 使用蓝色(#171BAB)打印日志信息
 */
WangYou.prototype.log = function (text) {
    tools.utils.log(text, "#171BAB");
}

/**
 * 处理安装流程
 */
WangYou.prototype.install = function () {
    let maxRetry = 5;
    let retryCount = 0;
    install:
    while (retryCount < maxRetry) {
        let result = this.detectKeywords(this.INSTALL_WORD);
        for (let { word } of this.INSTALL_WORD) {
            let pos = result[word];
            if (!pos) continue;
            this.log(`检测到安装关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);

            sleep(1000);
            this.Hid.mouseClick(pos.x, pos.y);
            if (word == "继续安装" || word == "仍然安装") break install;
        }
        sleep(2000);
        retryCount++;
    }
    sleep(2000);
    this.Hid.keyWrite(this.config.PASSWORD, 2000);
    this.Hid.mouseClick(device.width - 100, device.height - 100);
    root.launchPackage(this.config.PACKAGE_NAME, 8);
}

/**
 * 处理弹窗
 * @param {Array} [result] - OCR识别结果数组,可选
 * @returns {boolean} 是否成功处理弹窗
 */
WangYou.prototype.handlePopups = function (result) {
    result = result || this.getOcr()
    this.installApp();
    // 检测弹窗关键词
    let ocrResults = this.detectKeywords(this.KEY_WORDS, false, result);
    for (let { word } of this.KEY_WORDS) {
        let pos = ocrResults[word];
        if (!pos) continue;

        this.log(`检测到弹窗关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
        this.popupHandleCount(true);
        switch (word) {
            case "关闭":
                if (pos.y > device.height * 0.8) continue;
                this.Hid.mouseClick(pos.x, pos.y);

            case "跳过":
                this.Hid.mouseClick(pos.bounds.right - 10, pos.bounds.bottom - 10);
                break;
            case "双倍领取":
            case "领取奖励":
            case "看视频再领":
            case "看视频立即领取":
            case "看视频最高再领":
            case "看小视频最高再领":
            case "再看一个获取更多奖励":
                this.Hid.mouseClick(pos.x, pos.y);
                this.adHandle();
                return true;

            default:
                this.Hid.mouseClick(pos.x, pos.y);
                return true;
        }
    }

    // 检查广告按钮
    let ad_btn = this.yoloFindOne();
    if (ad_btn) {
        this.log(`检测到广告按钮，点击：${ad_btn.label}，坐标：(${~~(ad_btn.x)}, ${~~(ad_btn.y)})`);
        this.Hid.mouseClick(ad_btn.x, ad_btn.y);
        this.popupHandleCount(true);
        return true;
    }

    this.popupHandleCount(false);
    return false;
}

exports.WangYou = WangYou;