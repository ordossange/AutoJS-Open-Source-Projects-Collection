/* 全量引用 tools */
let tools = require("../tools")

let { utils, storage, ppocr, root, Hid, Yolo } = tools

let width = device.width
let height = device.height

/* ****************************************************************** tzRoot 一些 root 的方法 ****************************************************************** */
let tzRoot = {}

/**
 * 清除后台（排除白名单）
 * @param {string[]} whitelist - 不可杀包名数组
 */
tzRoot.clearBackgroundExcept = (whitelist) => {
    toastLog("开始清理后台（Hybrid 版）...");

    let selfPackage = context.getPackageName();
    log("自身包名: " + selfPackage);

    whitelist = whitelist || []
    whitelist.push(selfPackage)

    log("白名单列表: " + JSON.stringify(whitelist));

    // Step 1: 用 shell 列出第三方包名（最快）
    let psResult = shell("pm list packages -3 | cut -d':' -f2", true).result;
    let allPkgs = psResult.split("\n").map(p => p.trim()).filter(Boolean);

    log("扫描到的用户包名: " + JSON.stringify(allPkgs));

    // Step 2: JS 过滤
    let killList = allPkgs.filter(pkg => {
        if (whitelist.includes(pkg)) {
            log("白名单保留: " + pkg);
            return false;
        }
        if (pkg.startsWith("com.android.") || pkg.startsWith("android.")) {
            log("系统应用保留: " + pkg);
            return false;
        }

        return true;
    });

    log("准备杀掉: " + JSON.stringify(killList));

    if (killList.length === 0) {
        toastLog("没有需要清理的后台应用");
        return;
    }

    // Step 3: 拼一个 shell，一次执行所有 kill
    let killCmd = "";
    killList.forEach(pkg => {
        killCmd += `am force-stop ${pkg} && echo "已终止：${pkg}"\n`;
    });

    // 一次性丢给 su
    shell(killCmd, true);

    toastLog("✅ 已清理完毕");
}

/**
 * 仅清理指定包名
 * @param {string[]} pkgs - 要关闭的包名数组
 */
tzRoot.clearSpecifiedPackages = (pkgs) => {
    toastLog("开始清理指定包名应用……");

    pkgs = pkgs || []
    if (!pkgs.length) throw new Error("请传入要关闭的包名数组")

    let killCmd = "";
    pkgs.forEach(pkg => killCmd += `am force-stop ${pkg}\n`);

    shell(killCmd, true);
    toastLog("✅ 已清理完毕");
}

/**
 * Root 下获取当前 App 的包名
 * @returns {string|null} 包名，找不到返回 null
 */
tzRoot.currentPackage = () => {
    let res = shell("dumpsys activity activities | grep mResumedActivity", true);
    if (!res || !res.result) return null;
    let match = res.result.match(/u0\s([\w\.]+)\//);
    return match ? match[1] : null;
}

/**
 * 当前页面的 activity，带包名前缀的完整类名
 * @returns {string|null} Activity 类名，找不到返回 null
 */
tzRoot.currentActivity = () => {
    let res = shell("dumpsys activity activities | grep mResumedActivity", true);
    if (!res || !res.result) return null;
    // 匹配 包名 和 Activity 名
    let match = res.result.match(/u0\s([\w\.]+)\/([\w\.]+)/);
    if (!match) return null;

    let pkg = match[1];
    let activity = match[2];

    // Activity 有可能以 . 开头，拼接完整包名
    if (activity.startsWith(".")) {
        activity = pkg + activity;
    }
    return activity;
}

/**
 * 判断当前 activity 是否是指定 activity
 * @param {string} activity - 要判断的 activity
 * @returns {string} activity
 */
tzRoot.isCurrentActivity = (activity) => {
    let current = tzRoot.currentActivity()
    return current === activity
}

/**
 * 检测 root
 * @returns {boolean}
 */
tzRoot.isRoot = () => {
    try {
        let r = shell("su", true);
        return r.code === 0 && r.result.includes("uid=0");
    } catch (e) {
        return false;
    }
}

/**
 * 检测 root
 * @returns {boolean}
 */
tzRoot.enableAccessibilityService = () => {
    log("【无障碍】开启无障碍服务")
    let packageName = context.getPackageName()
    $shell(`su -c 'settings put secure enabled_accessibility_services ${packageName}/${packageName === 'org.autojs.autojspro' ? 'com.stardust.autojs.core.accessibility.AccessibilityService' : '.AccessibilityService'}'`, true)
    $shell("su -c 'settings put secure accessibility_enabled 1'")
}
/**
 * 检测 root
 * @returns {boolean}
 */
tzRoot.disableAccessibilityService = () => {
    log("【无障碍】关闭无障碍服务")
    auto.service && auto.service.disableSelf();
    $shell("su -c 'settings put secure accessibility_enabled 0'")
}

tzRoot.auto = {
    tap(x, y) {
        x = x < 1 ? x * width : x
        y = y < 1 ? y * height : y

        shell(`input tap ${x} ${y}`, true);
    },
    doubleClick(x, y) {
        x = x || width / 2 + random(-100, 100)
        y = y || height / 2 + random(-100, 100)
        shell(`input tap ${x} ${y}`, true);
        tzUtil.rSleep(0.03, 0.07)
        shell(`input tap ${x + random(-10, 10)} ${y + random(-10, 10)}`, true);
    },
    swipe(x1, y1, x2, y2, duration) {
        x1 = x1 <= 1 ? x1 * width : x1
        y1 = y1 <= 1 ? y1 * height : y1
        x2 = x2 <= 1 ? x2 * width : x2
        y2 = y2 <= 1 ? y2 * height : y2
        shell(`input swipe ${x1} ${y1} ${x2} ${y2} ${duration}`, true);
    },
    swipeDown() {
        this.swipe(width / 2, height * 0.3, width / 2, height * 0.7, 500)
    },
    swipeLeft() {
        this.swipe(width * 0.9, height / 2, width * 0.1, height / 2, 500)
    },
    swipeRight() {
        this.swipe(width * 0.3, height / 2, width * 0.7, height / 2, 500)
    },
    swipeUp() {
        this.swipe(width / 2, height * 0.75, width / 2, height * 0.25, 500)
    },
    input(text) {
        shell(`input text '${text}'`, true);
    },
    key(keyCode) {
        shell(`input keyevent ${keyCode}`, true);
    },
    back() {
        this.key(4);
    },
    home() {
        this.key(3);
    },
    recents() {
        this.key(187);
    },
    menu() {
        this.key(82);
    },
    press(x, y) {
        x = x < 1 ? x * width : x
        y = y < 1 ? y * height : y
        shell(`sendevent /dev/input/event1 3 57 1; sendevent /dev/input/event1 3 53 ${x}; sendevent /dev/input/event1 3 54 ${y}; sendevent /dev/input/event1 0 2 0; sendevent /dev/input/event1 0 0 0`, true);
    },
    move(x, y) {
        shell(`sendevent /dev/input/event1 3 53 ${x}; sendevent /dev/input/event1 3 54 ${y}; sendevent /dev/input/event1 0 2 0; sendevent /dev/input/event1 0 0 0`, true);
    },
    release() {
        shell(`sendevent /dev/input/event1 3 57 -1; sendevent /dev/input/event1 0 2 0; sendevent /dev/input/event1 0 0 0`, true);
    },
    longPress(x, y, duration) {
        x = x < 1 ? x * width : x
        y = y < 1 ? y * height : y
        this.swipe(x, y, x, y, duration)
    },

    paste(text) {
        $shell(`ime enable com.netease.nie.yosemite/.ime.ImeService && ime set com.netease.nie.yosemite/.ime.ImeService && am broadcast -a ADB_INPUT_TEXT --es msg ${text}`, true)
    }
};

/* ****************************************************************** tzUtil 一些普通的工具类 ****************************************************************** */
let tzUtil = {}

/**
 * 随机睡眠
 * @param {number} min - 最小睡眠时间（单位：秒）
 * @param {number} max - 最大睡眠时间（单位：秒）
 */
tzUtil.rSleep = (min, max) => {
    sleep(random(min * 1000, max * 1000));
}

/**
 * 概率计算，输入一个 0 ~ 1 的数表示概率，返回 true 或  false
 * @param {number} probability - 概率值（0 到 1 之间）
 * @returns {boolean} - 计算结果
 */
tzUtil.probability = (probability) => {
    if (probability < 0 || probability > 1) {
        throw new Error("概率值必须在 0 到 1 之间");
    }
    return random() < probability;
}


let tzYolo = {}

tzYolo.yolo = new Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    // { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
    { model: "douyin", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 800 }, className: ["搜索", "点赞", "评论", "收藏", "分享", "红包"] },
])
/**
 * 使用YOLO模型识别目标
 * @param {string} [yoloName="2"] - 模型名称
 * @returns {Array<{label: string, prob: number, x: number, y: number}>} 识别结果数组
 */
tzYolo.yoloFind = (yoloName) => {
    let { prob, nms, size } = tzYolo.yolo.config.find(m => m.model === yoloName || "2").config || {};

    let boxes = tzYolo.yolo.detect(captureScreen(), prob, nms, size, yoloName);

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
tzYolo.yoloFindOne = (region, labels, modelName, boxes) => {
    region = region || [0, 0, device.width, device.height];
    labels = labels || ["X"];
    modelName = modelName || "2";
    boxes = boxes || tzYolo.yoloFind(modelName);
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
tzYolo.yoloClickOne = (region, label, modelName) => {
    let target = tzYolo.yoloFindOne(region, label, modelName);
    return target && tzRoot.auto.tap(target.x, target.y);
}

/* ****************************************************************** tzPOcr ppocr 的完美封装 ****************************************************************** */
/**
 * OCR 单个识别结果
 * @typedef {Object} OcrResult
 * @property {string} text 文本内容
 * @property {number} confidence 置信度，范围 0 ~ 1
 * @property {number[]} region 文本区域 [x1, y1, x2, y2]
 * @property {number[]} center 文本中心点 [x, y]
 * @property {() => void} click 点击该文本中心点
 * @property {(topOffset: number, bottomOffset: number) => OcrResult[]} x 按 Y 轴（上下）范围筛选同列文本
 * @property {(leftOffset: number, rightOffset: number) => OcrResult[]} y 按 X 轴（左右）范围筛选同行文本
 * @property {(leftOffset: number, rightOffset: number) => OcrResult[]} top 查找当前文本上方的文本
 * @property {(leftOffset: number, rightOffset: number) => OcrResult[]} bottom 查找当前文本下方的文本
 * @property {(topOffset: number, bottomOffset: number) => OcrResult[]} left 查找当前文本左侧的文本
 * @property {(topOffset: number, bottomOffset: number) => OcrResult[]} right 查找当前文本右侧的文本
 */

/**
 * OCR 选择器工具
 * @typedef {Object} TzPOcr
 * @property {() => TzPOcr} ocr 执行一次 OCR 并刷新原始数据
 * @property {(min: number, max: number) => TzPOcr} confidence 置信度过滤器
 * @property {(x1: number, y1: number, x2: number, y2: number) => TzPOcr} regionInside 限定文本区域完全落在给定区域内
 * @property {(x1: number, y1: number, x2: number, y2: number) => TzPOcr} regionContains 限定文本区域需完全包含给定区域
 * @property {(x1: number, y1: number, x2: number, y2: number) => TzPOcr} centerInside 限定文本中心点落在给定区域内
 * @property {(text: string) => TzPOcr} textEqual 按文本完全相等筛选
 * @property {(text: string) => TzPOcr} textLike 按文本包含子串筛选
 * @property {(regex: RegExp|string) => TzPOcr} textMatches 按正则表达式匹配文本
 * @property {(fn: function) => TzPOcr} where 自定义筛选函数
 * @property {() => TzPOcr} reset 重置所有筛选条件
 * @property {() => OcrResult[]} find 获取所有匹配结果
 * @property {(maxWait?: number) => OcrResult|null} findOne 持续查找直到有结果（可选最大等待时间 ms）
 * @property {() => OcrResult|null} findOnce 执行一次筛选，若无结果直接返回 null
 * @property {(tests: string[]) => TzPOcr} has 是否存在所有指定文本
 * @property {(tests: string[]) => TzPOcr} hasOne 是否至少存在一个指定文本
 * @property {(tests: string[]) => TzPOcr} hasLike 是否包含所有指定子串
 * @property {(tests: string[]) => TzPOcr} hasLikeOne 是否至少包含一个指定子串
 * @property {(tests: string[]) => TzPOcr} not 不存在所有指定文本
 * @property {(tests: string[]) => TzPOcr} notOne 不存在任意指定文本
 * @property {(tests: string[]) => TzPOcr} notLike 不包含所有指定子串
 * @property {(tests: string[]) => TzPOcr} notLikeOne 不包含任意指定子串
 * @property {() => boolean} bool 执行 has/hasLike/not/notLike 的布尔组合结果
 * @property {() => boolean} exists 是否存在匹配结果
 * @property {() => number} count 匹配结果数量
 * @property {(text: string)=>}
 */


/** @type {TzPOcr} */
let tzPOcr = {
    _origin: [],
    _filters: [],
    _boolFilters: [],

    _(results) {
        return results.map(it => {
            it.click = () => {
                tzRoot.auto.tap(it.center[0], it.center[1]);
            }
            it.x = (tOffset, bOffset) => {
                let top = it.center[1] - tOffset
                let bottom = it.center[1] + bOffset
                return this._(this._origin.filter(i => {
                    let [_, y] = i.center;
                    return y >= top && y <= bottom;
                }))
            }
            it.y = (lOffset, rOffset) => {
                let left = it.center[0] - lOffset
                let right = it.center[0] + rOffset
                return this._(this._origin.filter(i => {
                    let [x, _] = i.center;
                    return x >= left && x <= right;
                }))
            }
            it.top = (lOffset, rOffset) => {
                let left = it.center[0] - lOffset
                let right = it.center[0] + rOffset
                return this._(this._origin.filter(i => {
                    let [x, y] = i.center;
                    return x >= left && x <= right && y < it.center[1]
                }))
            }
            it.left = (tOffset, bOffset) => {
                let top = it.center[1] - tOffset
                let bottom = it.center[1] + bOffset
                return this._(this._origin.filter(i => {
                    let [x, y] = i.center;
                    return y >= top && y <= bottom && x < it.center[0]
                }))
            }
            it.right = (tOffset, bOffset) => {
                let top = it.center[1] - tOffset
                let bottom = it.center[1] + bOffset
                return this._(this._origin.filter(i => {
                    let [x, y] = i.center;
                    return y >= top && y <= bottom && x > it.center[0]
                }))
            }
            it.bottom = (lOffset, rOffset) => {
                let left = it.center[0] - lOffset
                let right = it.center[0] + rOffset
                return this._(this._origin.filter(i => {
                    let [x, y] = i.center;
                    return x >= left && x <= right && y > it.center[1]
                }))
            }

            return it;
        }).sort((a, b) => {
            let ay = a.region[1], by = b.region[1];
            return ay === by ? a.region[0] - b.region[0] : ay - by;
        })
    },

    ocr(region, isTiny) {
        this._origin = ppocr.ocr($images.captureScreen(), isTiny || false, region || [])
        return this;
    },

    confidence(min, max) {
        min = min || 0;
        max = max || 1;
        this._filters.push(it => it.confidence >= min && it.confidence <= max);
        return this;
    },

    regionInside(x1, y1, x2, y2) {
        x1 = x1 <= 1 ? x1 * width : x1
        y1 = y1 <= 1 ? y1 * height : y1
        x2 = x2 <= 1 ? x2 * width : x2
        y2 = y2 <= 1 ? y2 * height : y2

        this._filters.push(it => {
            let [rx1, ry1, rx2, ry2] = it.region;
            return rx1 >= x1 && ry1 >= y1 && rx2 <= x2 && ry2 <= y2;
        });
        return this;
    },

    regionContains(x1, y1, x2, y2) {
        x1 = x1 < 1 ? x1 * width : x1
        y1 = y1 < 1 ? y1 * height : y1
        x2 = x2 < 1 ? x2 * width : x2
        y2 = y2 < 1 ? y2 * height : y2

        this._filters.push(it => {
            let [rx1, ry1, rx2, ry2] = it.region;
            return rx1 <= x1 && ry1 <= y1 && rx2 >= x2 && ry2 >= y2;
        });
        return this;
    },

    centerInside(x1, y1, x2, y2) {
        x1 = x1 < 1 ? x1 * width : x1
        y1 = y1 < 1 ? y1 * height : y1
        x2 = x2 < 1 ? x2 * width : x2
        y2 = y2 < 1 ? y2 * height : y2

        this._filters.push(it => {
            let [cx, cy] = it.center;
            return cx >= x1 * width && cy >= y1 * height && cx <= x2 * width && cy <= y2 * height;
        });
        return this;
    },

    textEqual(text) {
        this._filters.push(it => it.text === text);
        return this;
    },

    textLike(text) {
        this._filters.push(it => it.text.includes(text));
        return this;
    },

    textMatches(regex) {
        this._filters.push(it => regex.test(it.text));
        return this;
    },

    find() {
        let res = this._origin;
        this._filters.forEach(fn => res = res.filter(fn))
        this._filters = [];
        return this._(res);
    },

    findOne(maxWait) {
        maxWait = maxWait || 0;
        let start = Date.now();
        while (true) {
            let res = this._origin;
            this._filters.forEach(fn => res = res.filter(fn))
            if (res.length > 0) {
                this._filters = [];
                return this._(res)[0];
            }
            if (maxWait && Date.now() - start > maxWait) return null;
            this.ocr()
            sleep(200);
        }
    },

    findOnce() {
        let res = this.find();
        return res.length > 0 ? this._([res])[0] : null;
    },

    has(tests) {
        this._boolFilters.push(origin => tests.every(text => origin.some(it => it.text === text)));
        return this;
    },

    hasOne(tests) {
        this._boolFilters.push(origin => tests.some(text => origin.some(it => it.text === text)))
        return this
    },

    hasLike(tests) {
        this._boolFilters.push(origin => tests.every(text => origin.some(it => it.text.includes(text))));
        return this;
    },

    hasLikeOne(tests) {
        this._boolFilters.push(origin => tests.some(text => origin.some(it => it.text.includes(text))))
        return this
    },

    not(tests) {
        this._boolFilters.push(origin => !tests.every(text => origin.some(it => it.text === text)));
        return this;
    },

    notOne(tests) {
        this._boolFilters.push(origin => !tests.some(text => origin.some(it => it.text === text)))
        return this;
    },

    notLike(tests) {
        this._boolFilters.push(origin => !tests.every(text => origin.some(it => it.text.includes(text))));
        return this;
    },

    notLikeOne(tests) {
        this._boolFilters.push(origin => !tests.some(text => origin.some(it => it.text.includes(text))))
        return this;
    },

    bool() {
        let result = this._boolFilters.every(fn => {
            return fn(this._origin)
        });
        this._boolFilters = [];
        return result
    },

    where(fn) {
        this._filters.push(fn);
        return this;
    },

    exists() {
        return this.find().length > 0;
    },

    count() {
        return this.find().length;
    },

}

/* ****************************************************************** tzUiSelector uiautomation dump xml 的完美封装 ****************************************************************** */
/**
 * @typedef {Object} UiNode
 * @property {string} [text]
 * @property {string} [class] 
 * @property {string} [id]
 * @property {string} [desc]
 * @property {string} [clickable]
 * @property {number[]} [bounds]
 * @property {UiNode} [parent]
 * @property {UiNode[]} [children]
 * @property {function(): boolean} click
 */

/**
 * @typedef {Object} TzUiSelector
 * @property {UiNode[]} xml
 * @property {UiNode[]} result
 * @property {function(string): TzUiSelector} id
 * @property {function(string): TzUiSelector} class
 * @property {function(string): TzUiSelector} text
 * @property {function(string): TzUiSelector} desc
 * @property {function(boolean): TzUiSelector} clickable
 * @property {function(): TzUiSelector} parent
 * @property {function(number): TzUiSelector} child
 * @property {function(): TzUiSelector} children
 * @property {function(): UiNode[]} find
 * @property {function(number=): UiNode} findOne
 * @property {function(): UiNode} findOnce
 * @property {function(): boolean} exists
 * @property {function(): TzUiSelector} reset
 */

/** @type {TzUiSelector} */
let tzUiSelector = {
    xml: [],
    result: [],
    _steps: [],

    _init() {
        let path = `${files.cwd()}/xml/ui_dump.xml`;
        files.createWithDirs(path);
        shell(`su -c "uiautomator dump ${path}"`, true);
        let raw = files.read(path);
        this.xml = this._parseNodeTree(raw);
        return this;
    },

    _parseNodeTree(xml) {
        const parseAttrs = (attrStr) => {
            let attrs = {};
            let attrRegex = /(\w+)="([^"]*)"/g;
            let attrMatch;
            while ((attrMatch = attrRegex.exec(attrStr)) !== null) {
                if (attrMatch[1] === "bounds") {
                    let match = attrMatch[2].match(/\[(\d+),(\d+)\]\[(\d+),(\d+)\]/);
                    attrs.bounds = [
                        parseInt(match[1]),
                        parseInt(match[2]),
                        parseInt(match[3]),
                        parseInt(match[4]),
                    ];
                } else {
                    attrs[attrMatch[1]] = attrMatch[2];
                }

            }
            attrs.click = function () {
                let [x1, y1, x2, y2] = this.bounds;
                let cx = Math.floor((x1 + x2) / 2);
                let cy = Math.floor((y1 + y2) / 2);
                shell(`su -c "input tap ${cx} ${cy}"`, true);
                return true;
            };
            return attrs;
        };

        const parse = (xmlStr, parent) => {
            parent = parent || null;
            let results = [];
            let nodeRegex = /<node ([^>]+)>([\s\S]*?)<\/node>/g;
            let selfClosingRegex = /<node ([^>]+)\/>/g;

            let match;

            while ((match = nodeRegex.exec(xmlStr)) !== null) {
                let attrs = parseAttrs(match[1]);
                attrs.parent = parent;
                attrs.children = parse(match[2], attrs);
                results.push(attrs);
            }

            while ((match = selfClosingRegex.exec(xmlStr)) !== null) {
                let attrs = parseAttrs(match[1]);
                attrs.parent = parent;
                attrs.children = [];
                results.push(attrs);
            }

            return results;
        };

        return parse(xml);
    },

    _applySteps() {
        const recursiveFilter = (nodes, predicate) => {
            let results = [];
            for (let node of nodes) {
                if (predicate(node)) {
                    results.push(node);
                }
                if (node.children && node.children.length > 0) {
                    results = results.concat(recursiveFilter(node.children, predicate));
                }
            }
            return results;
        };

        let res = this.xml;

        for (let step of this._steps) {
            if (step.type === "filter") {
                res = recursiveFilter(res, step.fn);
            } else if (step.type === "map") {
                res = step.fn(res);
            }
        }

        this.result = res;
    },

    id(val) {
        this._steps.push({
            type: "filter", fn: (n) => {
                return n.id === val || `${n.package}:id/${val}` === n.id
            }
        });
        return this;
    },

    class(val) {
        this._steps.push({
            type: "filter", fn: (n) => {
                return n.class === val
            }
        });
        return this;
    },

    text(val) {
        this._steps.push({
            type: "filter", fn: (n) => {
                return n.text === val
            }
        });
        return this;
    },

    desc(val) {
        this._steps.push({
            type: "filter", fn: (n) => {
                return n.desc === val
            }
        });
        return this;
    },

    clickable(val) {
        this._steps.push({
            type: "filter", fn: (n) => {
                return n.clickable === String(!!val)
            }
        });
        return this;
    },

    parent() {
        this._steps.push({
            type: "map",
            fn: (nodes) => nodes.map((n) => n.parent).filter(Boolean),
        });
        return this;
    },

    child(index) {
        this._steps.push({
            type: "map",
            fn: (nodes) =>
                nodes.map((n) => (n.children ? n.children[index] : null)).filter(Boolean),
        });
        return this;
    },

    children() {
        this._steps.push({
            type: "map",
            fn: (nodes) => nodes.reduce((acc, n) => acc.concat(n.children || []), []),
        });
        return this;
    },

    find() {
        this._init();
        this._applySteps();
        return this.result;
    },

    findOne(maxWait) {
        maxWait = maxWait || 0;
        let start = Date.now();
        while (true) {
            this._init();
            this._applySteps();
            if (this.result && this.result.length > 0) {
                return this.result[0];
            }
            if (maxWait !== 0 && Date.now() - start > maxWait) {
                console.log(`Timeout after ${maxWait}ms`);
                return null;
            }
            sleep(200);
        }
    },

    findOnce() {
        this._init();
        this._applySteps();
        return this.result && this.result.length > 0 ? this.result[0] : null;
    },

    exists() {
        this._init();
        this._applySteps();
        return this.result && this.result.length > 0;
    },

    reset() {
        this._steps = [];
        this.result = [];
        return this;
    },
};

module.exports = { utils, storage, ppocr, root, tzRoot, tzUtil, tzUiSelector, tzPOcr, tzYolo, Hid, Yolo }