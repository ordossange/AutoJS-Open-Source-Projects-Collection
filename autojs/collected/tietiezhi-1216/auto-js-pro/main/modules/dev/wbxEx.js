var tools = require("../tools");


function WangYou(config) {
    this.config = config || {};
    this.isRoot = tools.root.isRooted();
    this.isClose = () => storage.get("reset", false)
    this.duration = 30;
    this.popo;
    this.last_ocr_time;
    this.OCR_CACHE = {}
    this.广告循环次数;
    this.init();

}

WangYou.tools = tools
WangYou.prototype.init = function () {
    if (this.isRoot) {
        this.root = tools.root;
        this.log(`已获得root权限`)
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
            offset = offset || 20;
            this.root.rootTap(x + random(-offset, offset), y + random(-offset, offset));
            sleep(delay || 1);
            return true;
        },
        hid: (x, y, delay, offset) => {
            offset = offset || 20;
            this.Hid.mouseClick(x + random(-offset, offset), y + random(-offset, offset), delay || 1);
            return true;
        }
    };

    this.click = this.isRoot ? clickStrategy.root : clickStrategy.hid;
    this.back = this.isRoot ? (delay) => {
        KeyCode(4);
        sleep(delay || 10)
    } : (delay) => this.Hid.keyBack(delay || 10);
    this.home = this.isRoot ? (delay) => {
        KeyCode(3);
        sleep(delay || 10)
    } : (delay) => this.Hid.keyHome(delay || 10);
    this.menu = this.isRoot ? (delay) => {
        this.root.rootKeyevent(82);
        sleep(delay || 10)
    } : (delay) => this.Hid.keyRecent(delay || 10);

}


/**
 * 停止脚本执行
 * @param {string} reason - 停止原因
 * @throws {Error} 抛出包含停止原因的错误
 */
WangYou.prototype.stop = function (reason) {
    this.clearAll(reason);
    throw new Error("退出脚本:" + reason);
}
/**
 * 清除后台应用
 * @param {string} reason - 清除原因
 * @returns {boolean} 清除是否成功
 */
WangYou.prototype.clearAll = function (reason) {
    if (this.isRoot) return this.root.killAllPackage();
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
 * 使用YOLO检测并点击目标
 * @param {Array<number>} [region] - 检测区域
 * @param {string|string[]} [label] - 目标标签
 * @param {string} [modelName] - 模型名称
 * @returns {boolean} 点击是否成功
 */
WangYou.prototype.yoloClickOne = function (region, label, modelName) {
    let target = this.yolofindOne(modelName, label, region);
    return target && this.click(target.x, target.y);
}
/**
 * 打印日志信息
 * @param {string} text - 要打印的日志文本
 */
WangYou.prototype.log = function (text) {
    tools.utils.log(text, "#2F7CEE");
}

// ==================== OCR相关方法 ====================
/**
 * 执行OCR文字识别
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @returns {Array<{text:string,confidence:number,bounds:Object}>} OCR识别结果数组
 */
WangYou.prototype.getOcr = function (region, screenCapture) {
    let ocr = $ocr.create()
    // 如果提供了屏幕截图就使用它，否则重新截图
    var screen = screenCapture || captureScreen();
    let result = ocr.detect(screen, { region: region || [0, 0, device.width, device.height] });
    this.last_ocr_time = Date.now();
    ocr.release();
    return result;
}

//识别全屏X
WangYou.prototype.yoloX = function (screenCapture) {
    // 如果提供了屏幕截图就使用它，否则重新截图
    return this.yolofind("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 }, screenCapture);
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
WangYou.prototype.swipeFromStart = function (x1, y1, direction, distance, step) {
    step = step || 15;
    distance = distance || 300;

    let x2 = x1, y2 = y1;
    direction = direction.toLowerCase();

    switch (direction) {
        case 'up':
            y2 -= distance;
            break;
        case 'down':
            y2 += distance;
            break;
        case 'left':
            x2 -= distance;
            break;
        case 'right':
            x2 += distance;
            break;
        default:
            return false;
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
 * 根据关键词配置和 OCR 结果，检测匹配的文本及其位置信息。
 * 支持精准匹配、模糊匹配和正则匹配，并可限制最大匹配次数（count）。
 *
 * @param {Array<Object>} wordConfigs - 关键词配置数组，每个配置对象支持以下属性：
 *   @param {string|RegExp} word - 要匹配的关键词或正则表达式。
 *   @param {Array<number>} [region] - 限制匹配文本的中心点必须在此区域内 [x1, y1, x2, y2]。
 *   @param {boolean} [enabled=true] - 是否启用该关键词配置，false 时跳过。
 *   @param {boolean} [isExact=false] - 是否进行精准匹配，默认 false 表示模糊匹配。
 *   @param {number} [count=Infinity] - 最多匹配次数，超过则忽略。
 *
 * @param {Array<Object>} ocrResult - OCR 识别结果数组，每项应包含：
 *   @param {string} text - 识别出的文本内容。
 *   @param {Array<number>} center - 文本中心点坐标 [x, y]。
 *   @param {Array<number>} [region] - 文本区域（可选）。
 *
 * @param {Object} matchCounts - 外部状态对象，用于记录每个关键词已匹配次数（建议持久化）。
 *
 * @returns {Array<Object|null>} 返回与 wordConfigs 一一对应的结果数组。
 */

WangYou.prototype.detectWordsWithRegion = function (wordConfigs, ocrResult, matchCounts) {
    if (!ocrResult || !ocrResult.length) return [];
    matchCounts = matchCounts || {};
    var screenWidth = (typeof device !== 'undefined' && device.width) ? device.width : 1080;
    var screenHeight = (typeof device !== 'undefined' && device.height) ? device.height : 1920;
    var centerX = screenWidth / 2;
    var centerY = screenHeight / 2;

    var results = [];

    for (var i = 0; i < wordConfigs.length; i++) {
        var config = wordConfigs[i];
        if (!config || config.enabled === false) {
            results.push(null);
            continue;
        }

        var word = config.word;
        var wordKey = String(word); // 用于 matchCounts 记录
        
        var maxCount = config.count != null ? config.count : Infinity;
        var currentCount = matchCounts[wordKey] || 0;

        // 已达最大匹配次数，跳过
        if (currentCount >= maxCount) {
            results.push(null);
            continue;
        }

        var region = config.region || [0, 0, screenWidth, screenHeight];
        var precise = config.isExact === true;
        var isRegex = word instanceof RegExp;
        var regex = isRegex ? word : null;

        // 过滤符合条件的 OCR 项
        var matched = ocrResult.filter(function (item) {
            var text = item.text;
            var cx = item.center[0];
            var cy = item.center[1];
            var match;

            if (isRegex) {
                match = regex.test(text);
            } else if (precise) {
                match = text === word;
            } else {
                match = text.toLowerCase().includes(String(word).toLowerCase());
            }

            return match &&
                cx >= region[0] && cx <= region[2] &&
                cy >= region[1] && cy <= region[3];
        });

        // 按距离中心点排序
        matched.sort(function (a, b) {
            function distSquared(item) {
                var dx = item.center[0] - centerX;
                var dy = item.center[1] - centerY;
                return dx * dx + dy * dy;
            }

            return distSquared(a) - distSquared(b);
        });

        if (matched.length > 0) {
            var m = matched[0];

            // 匹配成功，更新计数
            matchCounts[wordKey] = currentCount + 1;

            results.push({
                word: word,
                text: m.text,
                x: m.center[0],
                y: m.center[1],
                region: m.region || region
            });
        } else {
            results.push(null);
        }
    }

    return results;
}

// 检查退出条件 
WangYou.prototype.checkExitConditions = function () {

    const setRuntimes = () => {
        let runtimes = storage.get("runtimes", {});
        runtimes[this.config.CURRENT_SCRIPT.id] = Date.now() - this.config.START_TIME;
        storage.put("runtimes", runtimes);
    };

    if (storage.get("reset", false)) {
        setRuntimes()
        this.log(`配置更新，退出脚本`);
        return "配置更新";
    }
    if (!this.isRoot && !this.Hid.deviceState()) {
        setRuntimes()
        this.log(`HID失效,退出脚本`);
        return "HID失效"
    }
    if (Date.now() - this.config.START_TIME > this.config.DURATION_TIME) {
        setRuntimes()
        this.log(`脚本运行${this.config.duration}分钟，退出`);
        return "时间到"
    }
    return false
}
/**
 *
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
WangYou.prototype.yolofind = function (yoloName, labels, region, config, screenCapture) {
    config = config || {}
    region = region || [0, 0, $device.width, $device.height];
    // 如果提供了屏幕截图就使用它，否则重新截图
    var screen = screenCapture || captureScreen();
    var bbox = this.Yolo.detect(screen, config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
    var filterBbox = bbox.filter((e) => {
        var x = e.x1 + (e.x2 - e.x1) / 2;
        var y = e.y1 + (e.y2 - e.y1) / 2;
        return (
            labels.includes(e.label) &&
            x > region[0] &&
            x < region[2] &&
            y > region[1] &&
            y < region[3]
        );
    });
    if (filterBbox.length === 0) {
        return null;
    }
    return filterBbox
}


/**
 * 双击指定坐标
 * @param {number} x - 横坐标
 * @param {number} y - 纵坐标
 * @param {number} [interval=100] - 两次点击之间的间隔（毫秒）
 */
WangYou.prototype.doubleClick = function (x, y, delay) {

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
 * 检测关键词（支持指定区域，默认全屏，ES5 兼容）
 * @param {Array} words - 要识别的关键词数组（string 或 { word, isEquals } 对象）
 * @param {boolean} isEquals - 是否精确匹配（默认 false）
 * @param {Array} ocrResult - OCR识别结果（默认 this.ppocr）
 * @param {Array} region - 可选，坐标区域 [x1, y1, x2, y2]，默认全屏
 * @returns {Object} 匹配结果对象，结构：{ 关键词: 匹配对象 | null }
 */
WangYou.prototype.detectKeywords = function (words, isEquals, ocrResult, region) {
    isEquals = isEquals || false;
    ocrResult = ocrResult || this.ppocr;
    region = region || [0, 0, device.width, device.height];

    var results = {};

    for (var i = 0; i < words.length; i++) {
        var item = words[i];
        var word = typeof item === "string" ? item : item.word;
        var exact = typeof item === "string" ? isEquals : item.isEquals;

        var match = null;

        for (var j = 0; j < ocrResult.length; j++) {
            var res = ocrResult[j];
            if (!res.center) continue;

            var x = res.center[0];
            var y = res.center[1];

            var inRegion = x >= region[0] && x <= region[2] &&
                y >= region[1] && y <= region[3];

            if (inRegion) {
                if ((exact && res.text === word) || (!exact && res.text.indexOf(word) !== -1)) {
                    match = res;
                    break;
                }
            }
        }

        results[word] = match ? {
            text: match.text,
            x: match.center[0],
            y: match.center[1],
            bounds: match.region
        } : null;
    }

    return results;
}

/**
 * 模拟贝塞尔曲线滑动操作（改进版）
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} step - 贝塞尔点数，越多越平滑，默认12
 * @param {number} offset - 偏移扰动量（控制轨迹弧度），默认100
 * @param {number} ratio - 滑动距离比例（相对屏幕宽高），默认0.8
 * @returns {boolean}
 */
WangYou.prototype.swipe = function (direction, step, offset, ratio) {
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
 * 根据标题查找按钮位置信息（仅支持完全匹配或正则匹配）
 * @param {string|RegExp} title - 标题关键词（支持字符串或正则）
 * @param {string|Array<string|RegExp>} button - 要查找的按钮文字（支持字符串或正则，或数组）
 * @param {number} [height] - 查找按钮的纵向范围（默认屏幕10%高度）
 * @param {Array<Object>} [result] - 可选 OCR 数据，默认调用 this.ppocr
 * @returns {Object|null} 按钮的 { text, x, y }，找不到则返回 null
 */
WangYou.prototype.taskInformation = function (title, button, height, result) {
    height = height || device.height * 0.1;
    result = result || this.ppocr;

    if (!title || !button) return null;

    // 将 button 转换为数组（支持多种匹配内容）
    const patterns = Array.isArray(button) ? button : [button];

    // 查找标题
    const titleRes = result.find(r =>
        title instanceof RegExp ? title.test(r.text) : r.text.includes(title)
    );
    if (!titleRes) return null;

    // 获取在标题下方一定高度范围内的候选按钮
    const candidates = result.filter(r =>
        r.region[1] >= titleRes.region[1] &&                // top 坐标
        r.region[1] <= titleRes.region[1] + height
    );

    // 在候选中查找完全匹配或正则匹配的按钮
    const exactMatch = candidates.find(r =>
        patterns.some(pat =>
            pat instanceof RegExp ? pat.test(r.text) : r.text === pat
        )
    );

    if (exactMatch) {
        return {
            text: exactMatch.text,
            x: exactMatch.center[0],
            y: exactMatch.center[1],
        };
    }

    // 不做模糊匹配，找不到则返回 null
    return null;
};

/**
 * 使用PPOCR进行文字识别
 * @param {Array<number>} [region] - 识别区域
 * @returns {Array<{text:string,confidence:number,bounds:Object}>} PPOCR识别结果
 */
WangYou.prototype.ppocr = function (region, screenCapture) {
    region = region || [0, 0, device.width, device.height];
    var ppocr = $plugins.load("com.daowuya.ppocrv3");

    // 如果提供了屏幕截图就使用它，否则重新截图
    var screen = screenCapture || captureScreen();

    ppocr.init(false);
    var result = ppocr.ocr(screen.bitmap, 0.3, region, 1);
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
WangYou.prototype.ppocrClick = function (word, isEquals, region, result) {
    isEquals = false
    region = region || [0, 0, device.width, device.height];
    result = result || this.ppocr(region);

    let target = isEquals
        ? result.find(res => res.text === (word))
        : result.find(res => res.text.includes(word));

    return target && !!this.click(target.center[0], target.center[1])
}


/**
 * 在指定区域查找文字（默认模糊匹配）支持正则
 * @param {string|RegExp} word 要查找的文字或正则表达式
 * @param {Array} ocrResult OCR识别结果
 * @param {number} x1 区域左上角X坐标
 * @param {number} y1 区域左上角Y坐标
 * @param {number} x2 区域右下角X坐标
 * @param {number} y2 区域右下角Y坐标
 * @param {boolean} [isExact=false] 是否精确匹配（可选）
 * @returns {Object|null} 找到的文字信息或 null
 */
WangYou.prototype.findWordInRegion = function (word, ocrResult, x1, y1, x2, y2, isExact) {
    isExact = isExact === true;
    let isRegex = word instanceof RegExp;

    let matched = ocrResult.filter(function (item) {
        let text = item.text;
        let match;

        if (isRegex) {
            match = word.test(text);
        } else if (isExact) {
            match = text === word;
        } else {
            match = text.toLowerCase().indexOf(String(word).toLowerCase()) !== -1;
        }

        let cx = item.center[0];
        let cy = item.center[1];

        return match && cx >= x1 && cx <= x2 && cy >= y1 && cy <= y2;
    });

    matched.sort(function (a, b) {
        let ay = a.center[1], by = b.center[1];
        let ax = a.center[0], bx = b.center[0];

        if (ay === by) return ax - bx;
        return ay - by;
    });

    if (matched.length > 0) {
        let center = matched[0].center;
        return {
            x: center[0],
            y: center[1],
            text: matched[0].text,
            region: matched[0].region
        };
    }

    return null;
}

/**
 * 查找多个指定文字是否出现在给定区域中
 * @param {Array<{text: string, region: number[]}>} searchList - 需要匹配的文字及其预期区域
 * @param {Array<{text: string, center: number[]}>} regionList - OCR 识别结果列表
 * @param {boolean} [isExact=false] - 是否使用精确匹配
 * @returns {{ success: boolean, region: Array }} 匹配成功与否及匹配到的项
 */
WangYou.prototype.checkTextsInArea = function (searchList, regionList, isExact) {
    isExact = typeof isExact === "boolean" ? isExact : false;

    function matchText(text1, text2) {
        return isExact ? text1 === text2 : text1.includes(text2);
    }

    // 判断所有目标是否都能在 regionList 中找到匹配项
    const success = searchList.every(target => {
        return regionList.some(item => {
            const [x, y] = item.center || [0, 0];
            const [x1, y1, x2, y2] = target.region;

            return (
                matchText(item.text, target.text) &&
                x >= x1 && x <= x2 &&
                y >= y1 && y <= y2
            );
        });
    });

    // 收集所有匹配到的文字项
    const matched = regionList.filter(item => {
        return searchList.some(target => matchText(item.text, target.text));
    });

    return {
        success: success,
        region: matched
    };
}


//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
WangYou.prototype.yolofindOne = function (yoloName, labels, region, config, screenCapture) {
    config = config || {};
    region = region || [0, 0, $device.width, $device.height];
    labels = labels || ["X", "<"];
    yoloName = yoloName || '2';

    // 如果提供了屏幕截图就使用它，否则重新截图
    var screen = screenCapture || captureScreen();
    var bbox = this.Yolo.detect(screen, config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName);

    var filterBbox = bbox.filter((e) => {
        var x = e.x1 + (e.x2 - e.x1) / 2;
        var y = e.y1 + (e.y2 - e.y1) / 2;
        // 添加中点坐标到返回对象
        e.x = x;
        e.y = y;
        return (
            labels.includes(e.label) &&
            x > region[0] &&
            x < region[2] &&
            y > region[1] &&
            y < region[3]
        );
    });

    return filterBbox.length > 0 ? filterBbox[0] : null;
}


WangYou.prototype.全屏识别指定yoloTrash = function (screenCapture) {
    return this.yolofind("trash", ["trash"], false, { prob: 0.9, Nms: 0.45, size: 680 }, screenCapture);
}
WangYou.prototype.过滤yolo = function (Word, yoloresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    if (yoloresult) {
        var filterBbox = yoloresult.filter((e) => {
            var x = e.x1 + (e.x2 - e.x1) / 2;
            var y = e.y1 + (e.y2 - e.y1) / 2;
            return (
                e.label.includes(Word) &&
                x > XTOP &&
                x < XBOTTOM &&
                y > YTOP &&
                y < YBOTTOM
            );
        });
        if (filterBbox.length === 0) {
            return null;
        }
        return {
            x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
            y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
        };
    }
    return false;
}

WangYou.prototype.launchPackage = function (sleepTime) {
    sleepTime = sleepTime || 5000;
    if (this.isRoot) {
        this.root.launchApp(this.config.APP_PACKAGE_NAME, sleepTime / 1000)
    } else {
        launchPackage(this.config.APP_PACKAGE_NAME);
        sleep(sleepTime);
    }

}

//swipeScreen
WangYou.prototype.swipeScreen = function (x1, y1, x2, y2) {
    if (this.isRoot) {
        this.root.rootSwipe(x1, y1, x2, y2, random(200, 500));
    } else {
        this.Hid.mouseSwipe1(x1, y1, x2, y2, 3, 2);
    }
}



//弹出权限
WangYou.prototype.弹出打开权限 = function () {
    var 允许按钮;
    var 打开按钮;
    var 始终允许按钮;
    var 允许识别结果;
    for (let i = 0; i < 3; i++) {
        允许识别结果 = this.ppocr();
        始终允许按钮 = this.findWordInRegion("始终", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        允许按钮 = this.findWordInRegion("允许", 允许识别结果, 0, device.height * 0.8, device.width, device.height, true);
        打开按钮 = this.findWordInRegion("打开", 允许识别结果, 0, device.height * 0.8, device.width, device.height, true);
        if (始终允许按钮) {
            this.log("始终允许");
            this.click(始终允许按钮.x, 始终允许按钮.y);
            sleep(500);
        }
        if (允许按钮) {
            this.log("允许");
            this.click(允许按钮.x, 允许按钮.y);
            break;
        } else if (打开按钮) {
            this.log("允许打开");
            this.click(打开按钮.x, 打开按钮.y);
            break;
        } else {
            this.log("未找到相关点击对象");
            sleep(500);
        }
    }
}


//退出APP
WangYou.prototype.exitApp = function () {
    if (this.isRoot) {
        this.root.killPackage(this.config.APP_PACKAGE_NAME);
    } else {
        let 机器型号 = device.brand.toUpperCase();
        if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
            this.home();
            sleep(2000);
            this.menu();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号垃圾桶 = this.全屏识别指定yoloTrash();
                if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
                    sleep(1000);
                    this.click(机器型号垃圾桶.x, 机器型号垃圾桶.y);
                    this.log("退出APP");
                    break;
                } else {
                    this.log("查找关闭任务界面");
                    this.menu();
                    sleep(3000);
                }
            }
        } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
            this.home();
            sleep(2000);
            this.menu();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机型型号X = yolofind("2", ["X"], [0, device.height * 0.83, device.width, device.height], {
                    prob: 0.3,
                    Nms: 0.45,
                    size: 960
                });
                if (机型型号X) {
                    sleep(1000);
                    this.click(机型型号X.x, 机型型号X.y);
                    this.log("关闭APP");
                    break;
                } else {
                    this.log("查找关闭任务界面");
                    home();
                    sleep(3000);
                }
            }
        } else {
            this.home();
            sleep(2000);
            this.menu();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号OCR = fetchOCRData();
                let 查找清除按钮 = findWordInRegion("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height, true);
                if (查找清除按钮) {
                    sleep(1000);
                    this.click(查找清除按钮.x, 查找清除按钮.y);
                    this.log("清除当前运行APP");
                    break;
                } else {
                    this.log("查找关闭任务界面");
                    this.menu();
                    sleep(3000);
                }
            }
        }
    }
}


exports.WangYou = WangYou;