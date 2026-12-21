var tools = require("../tools")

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
 * console.log(dynamicRegex.test("点击红包提现查看我的红包")); // true（同时包含两个关键词）
 * console.log(dynamicRegex.test("立即全额提现"));             // true（匹配或条件）
 * console.log(dynamicRegex.test("我的红包余额"));            // false（缺少"红包提现"）
 */
tools.utils.buildRegex = (conditionStr) => {
    const orGroups = conditionStr.split('||').map(group => {
        const keywords = group.split('&&').map(k => `(?=.*${k.trim()})`);
        return keywords.join('');
    });
    return new RegExp(`^${orGroups.join('|')}`, 'i');
}


/* 广告类 - 可跳广告之类(测试阶段) */

/* ************************************************************************************************ */
let advertisementUtils = {};
let yoloConfig = [
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    { model: "hand", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["手"] }
];
/**
 * 获取整个页面的OCR识别结果
 * @returns {*}
 */
advertisementUtils.getOcrPageExample = (config) => {
    let screen_example = null;
    let ocr = null;
    try {
        // 获取截图
        screen_example = tools.utils.screenshots();
        // 获取ocr识别结果
        ocr = $ocr.create({});
        return ocr.detect(screen_example,config);
    } catch (e) {
        log('获取ocr识别结果失败', e);
        return null;
    } finally {
        // 释放内存
        if (screen_example) {
            screen_example.recycle();
        }
        ocr.release();
    }
}

function hasPeriodicPattern(clickList) {
    const n = clickList.length;
    if(n < clickList) return false;
    // 遍历所有可能的周期长度（最多到数组长度的一半）
    for (let k = 1; k <= n / 2; k++) {
        // 排除无法整除的情况
        if (n % k !== 0) continue;
        let isPatternValid = true;
        // 验证每个元素是否符合周期规律
        for (let i = k; i < n; i++) {
            if (clickList[i] !== clickList[i % k]) {
                isPatternValid = false;
                break;
            }
        }
        if (isPatternValid) return true;
    }
    return false;
}

/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @param {number} [index] - 位置
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yoloFindOne(yoloName, labels, region, config, index) {
    var img = null;
    try {
        region = region || [0, 0, $device.width, $device.height];
        config = config || yoloConfig.find((e) => e.model === yoloName).config;
        img = tools.utils.screenshots();
        var bbox = yolo.detect(img, config.prob, config.nms, config.size, yoloName);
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
        log('filterBbox', filterBbox)
        index = index && index < filterBbox.length ? index : 0;
        return {
            label: filterBbox[index].label,
            x: filterBbox[index].x1 + (filterBbox[index].x2 - filterBbox[index].x1) / 2,
            y: filterBbox[index].y1 + (filterBbox[index].y2 - filterBbox[index].y1) / 2,
        };
    } catch (e) {
        log('yolo_findOne error', e);
        return null;
    } finally {
        // 释放内存
        if (img) {
            img.recycle();
        }
    }
};

/**
 * yolo点击
 * @param {*} yoloName
 * @param {*} labels
 * @param {*} region
 * @param {*} config
 * @returns
 */
advertisementUtils.yoloClickFirst = (yoloName, labels, region, config) => {
    let index = 0;
    log('----',yoloName, labels, region, config)
    var pos = yoloFindOne(yoloName, labels, region, config, index);
    if (!pos) return false;
    log("xx点击位置：" + pos.x + "," + pos.y);
    tools.root.rootTap(pos.x, pos.y);
    return true;
};

/**
 * ocr内容处理
 * @param {*} result ocr识别原数据
 * @param {*} msg    ocr识别的文字
 * @param {*} is_include 是否包含
 * @param {*} exclude 不包含的内容
 * @param {*} order_by 排序
 * @param {*} msg_excludes 排除内容
 * @param {*} contain 包含内容
 * @param {*} allPoint 所有点
 * @returns 返回处理后的内容
 */
advertisementUtils.ocrMsgDispose = (result, msg, is_include, exclude, order_by, msg_excludes, contain,allPoint) => {
    if (!result || !msg || !Array.isArray(result)) {
        return null
    }
    for (let item of result) {
        let text = item.text;
        if (exclude) {
            let excludes = exclude.split(',');
            for (let exclude_item of excludes) {
                if (text.indexOf(exclude_item) > -1) {
                    return null;
                }
            }
        }
    }
    if (contain) {
        let boo = false;
        let contain_arr = contain.split(',');
        for (let contain_item of contain_arr) {
            for (let item of result) {
                let text = item.text;
                if (text.indexOf(contain_item) > -1) {
                    boo = true;
                    break;
                }
            }
            if (boo) {
                break;
            }
        }
        if (!boo) {
            return null;
        }
    }
    let items = [];
    // 遍历所有OCR识别到的文字块
    if (order_by) {
        for (let item of result.slice().reverse()) {
            let text = item.text;       // 获取文字内容
            // 打印信息
            let msgs = msg.split('|');
            // console.log('msgs',msgs);
            let boo = true;
            for (let msg_item of msgs) {
                if (((!is_include || is_include === false) && text === msg_item) || (is_include && tools.utils.buildRegex(msg_item).test(text))) {
                } else {
                    //没找到
                    boo = false;
                    break;
                }
            }
            if (boo) {
                if (msg_excludes && msg_excludes.length > 0) {
                    let msg_excludes_arr = msg_excludes.split(',');
                    let boo = false;
                    for (let msg_exclude of msg_excludes_arr) {
                        if (text.indexOf(msg_exclude) > -1) {
                            boo = true;
                            break;
                        }
                    }
                    if (boo) {
                        continue;
                    }
                }
                if(!allPoint){
                    return item;
                }
                items.push(item);
            }
        }
    } else {
        for (let item of result) {
            let text = item.text;       // 获取文字内容
            // 打印信息
            let msgs = msg.split('|');
            // console.log('msgs',msgs);
            let boo = true;
            for (let msg_item of msgs) {
                if (((!is_include || is_include === false) && text === msg_item) || (is_include && tools.utils.buildRegex(msg_item).test(text))) {
                } else {
                    //没找到
                    boo = false;
                    break;
                }
            }
            if (boo) {
                if (msg_excludes && msg_excludes.length > 0) {
                    let msg_excludes_arr = msg_excludes.split(',');
                    let boo = false;
                    for (let msg_exclude of msg_excludes_arr) {
                        if (text.indexOf(msg_exclude) > -1) {
                            boo = true;
                            break;
                        }
                    }
                    if (boo) {
                        continue;
                    }
                }
                if(!allPoint){
                    return item;
                }
                items.push(item);
            }
        }
    }
    return items && items.length > 0 ? items : null;
}


/**
 * ocr文字识别
 * @param {*} msg 识别的文字
 * @param {*} is_include 是否包含
 * @param {*} exclude 排除文本
 * @returns {old_data: *[], dis_data: null}
 */
advertisementUtils.ocrDiscern = (msg, is_include, exclude) => {
    let result = null;
    try {
        result = advertisementUtils.getOcrPageExample();
        // 5. 结果后处理（缓存机制）
        const ocr_msg_item = advertisementUtils.ocrMsgDispose(result, msg, is_include, exclude);
        return { old_data: result ? result : [], dis_data: ocr_msg_item };
    } catch (e) {
        console.error('\x1b[%s]\x1b[%s]', 'OCR异常', e.stack); // 红色文本
        return { old_data: [], dis_data: null };
    }
}


/**
 * 点击动作
 * @param {} item 点击对象
 * @param {*} centerX  点击x坐标
 * @param {*} centerY 点击y坐标
 * @param {*} offsetX 偏移x坐标
 * @param {*} offsetY 偏移y坐标
 * @param {*} no_text 不包含内容
 * @param {*} click_location 点击位置  left:左边  right:右边，默认null是中间
 * @returns
 */
advertisementUtils.clickCoordEnd = (item, centerX, centerY, offsetX, offsetY, no_text, click_location) => {
    let text = null;
    if (centerX && centerY) {
        console.log('点击---坐标', centerX, centerY, '---点击文本---', text);
        tools.root.rootTap(centerX, centerY);
        return true;
    }
    if(!item){
        return false;
    }
    text = item.text;
    //需要解析出x,y
    let left = item.bounds.left; // 左边界
    let top = item.bounds.top;   // 上边界
    let width = item.bounds.width();
    let height = item.bounds.height();
    if(!centerX){
        if (click_location) {
            if (click_location == 'left') {
                centerX = left + 20;
            } else if (click_location == 'right') {
                centerX = left + width - 20;
            }
        } else {
            centerX = left + width / 2;
        }
    }
    if(!centerY){
        centerY = top + height / 2;
    }

    if (offsetX) {
        centerX = centerX + offsetX
    }
    if (offsetY) {
        centerY = centerY + offsetY
    }

    console.log('点击---坐标', centerX, centerY, '---点击文本---', text);
    tools.root.rootTap(centerX, centerY);
    return true;
}

tools.advertisementUtils = advertisementUtils;


/**
 * Lilboo类 - 用于处理广告弹窗、安装等自动化操作
 * @class
 * @constructor
 */
function Lilboo(config) {
    this.config = config
    this.KEY_WORDS = [
        { word: "放弃福利", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "继续观看", isEquals: true },
        { word: "残忍离开", isEquals: true },
        // { word: "开心收下", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "放弃奖励离开", isEquals: true },
        { word: "看视频再领", isEquals: false },
        { word: "看小视频最高再领", isEquals: false },
        { word: "双倍领取", isEquals: false },
        { word: "我知道了", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "确认关闭", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "立即退出", isEquals: true },
        { word: "跳过", isEquals: false },
    ]

    this.AD_KEYWORDS = [
        { word: "继续观看", isEquals: true },
        { word: "放弃福利", isEquals: true },
        { word: "残忍离开", isEquals: true },
        { word: "坚持退出", isEquals: true },
        { word: "抓住奖励机会", isEquals: true },
        { word: "不用了", isEquals: true },
        { word: "稍后再说", isEquals: true },
        { word: "取消", isEquals: true },
        { word: "关闭广告", isEquals: true },
        { word: "再逛", isEquals: false },
        { word: "继续播放视频内容", isEquals: false },
        { word: "奖励已领取", isEquals: false },
        { word: "我要直接拿奖励", isEquals: true },
        { word: "点击广告可领取奖励", isEquals: false },
        { word: "去体验", isEquals: true }
    ]

    this.state = {
        popupTrueCount: 0,
        popupFalseCount: 0,
    }
    this.MAX_CONSECUTIVE_COUNT = 10
}

/**
 * 处理弹窗
 * @param {Array} [result] - OCR识别结果数组,可选
 * @returns {boolean} 是否成功处理弹窗
 */
Lilboo.prototype.handlePopups = function (result) {
    result = result || advertisementUtils.getOcrPageExample()

    // 检测弹窗关键词
    const ocrResults = this.detectKeywords(this.KEY_WORDS, false, result);
    for (let item of this.KEY_WORDS) {
        let word = item.word;
        if (ocrResults[word]) {
            log(`检测到弹窗关键词，点击：${word}，坐标：(${ocrResults[word].x}, ${ocrResults[word].y})`);
            switch (word) {
                case "跳过":
                    this.random_click(ocrResults[word].bounds.right - 10, ocrResults[word].bounds.bottom - 10);
                    this.popupHandleCount(true);
                    break;
                case "看视频再领":
                    this.random_click(ocrResults[word].x, ocrResults[word].y);
                    this.adHandle();
                    return true;
                default:
                    this.random_click(ocrResults[word].x, ocrResults[word].y);
                    this.popupHandleCount(true);
                    return true;
            }
        }
    }

    // 检查广告按钮
    let ad_btn = yoloFindOne("2", ["X", "<"]);
    if (ad_btn) {
        log(`检测到广告按钮，点击：${ad_btn.label}，坐标：(${ad_btn.x}, ${ad_btn.y})`);
        this.random_click(ad_btn.x, ad_btn.y);
        this.popupHandleCount(true);
        return true;
    }

    this.popupHandleCount(false);
    return false;
}

/**
 * 处理广告
 */
Lilboo.prototype.adHandle = function () {
    try{
        if(!tools.root.isInApp(this.config.APP_PACKAGE_NAME) || !tools.root.isInAdPage()){
            return false;
        }
        log(`开始处理广告...`);
        let waitTime = 30;
        for (let i = 0; i < 5; i++) {
            waitTime = this.getAdWaitTime();
            if (waitTime !== 30) {
                log(`获取到广告等待时间：${waitTime}秒`);
                break;
            }
            log(`第${i + 1}次尝试获取广告等待时间`);
            sleep(1000);
        }

        const endTime = Date.now() + (waitTime + 10) * 1000;
        log(`广告等待时间：${(waitTime + 10)}秒`);

        outerLoop:
            while (Date.now() < endTime) {
                log(`广告剩余时间：${~~((endTime - Date.now()) / 1000)}秒`);
                tools.root.launchApp(this.config.APP_PACKAGE_NAME)
                // 优先处理yolo检测对象
                let btn = yoloFindOne("2", ["X", "<"]);
                if (btn) {
                    let { x, y, label } = btn;

                    let isInMiddleArea = x > device.width * 0.226 && x < device.width * 0.77 &&
                        y > device.height * 0.302 && y < device.height * 0.744;
                    let isTopXButton = y < device.height * 0.1;

                    if (!isInMiddleArea && !isTopXButton) {
                        log(`点击广告关闭按钮：${label}，坐标：(${x}, ${y})`);
                        this.random_click(x, y);
                        sleep(1000);
                    }
                }

                // 处理OCR识别对象
                let result = advertisementUtils.getOcrPageExample();
                let ocrResults = this.detectKeywords(this.AD_KEYWORDS, false, result);

                ocrDispose:
                    for (let item of this.AD_KEYWORDS) {
                        let word = item.word;
                        if (ocrResults[word]) {
                            log(`检测到广告关键词：${ocrResults[word].text}，坐标：(${ocrResults[word].x}, ${ocrResults[word].y})`);
                            switch (word) {
                                case "去体验":
                                    this.random_click(ocrResults[word].x, ocrResults[word].y);
                                    sleep(20 * 1000);
                                    tools.root.launchApp(this.config.APP_PACKAGE_NAME);
                                    sleep(1000);
                                    tools.root.rootKeyevent(4);
                                    break outerLoop;
                                case "点击广告可领取奖励":
                                    this.random_click(device.width * 0.9, device.height * 0.9, 500);
                                    sleep(5000);
                                    tools.root.launchApp(this.config.APP_PACKAGE_NAME);
                                    tools.root.rootKeyevent(4);
                                    break outerLoop;

                                case "我要直接拿奖励":
                                    tools.root.rootTap(ocrResults[word].x, ocrResults[word].y);
                                    sleep(20 * 1000);
                                    tools.root.launchApp(this.config.APP_PACKAGE_NAME);
                                    break outerLoop;

                                case "再逛":
                                    tools.root.swipeUp();
                                    break ocrDispose;

                                case "奖励已领取":
                                    tools.root.rootTap(ocrResults[word].bounds.right - 20, ocrResults[word].bounds.bottom - 20);
                                    sleep(1000);
                                    return true;

                                default:
                                    tools.root.rootTap(ocrResults[word].x, ocrResults[word].y);
                                    sleep(1000);
                                    break ocrDispose;
                            }
                        }
                    }
            }

        sleep(3000);
        let  ji = 0;
        while (tools.root.isInApp(this.config.APP_PACKAGE_NAME) && tools.root.isInAdPage() && ji < 5) {
            this.handlePopups();
            sleep(random(2000, 4000));
            ji = ji + 1;
        }
        return true;
    }catch(e){
        log('处理广告异常：',e);
    }finally{
        log('处理广告结束');
        for(let i = 0; i < 5; i++){
            log('还在广告页');
            if(!tools.root.isInApp(this.config.APP_PACKAGE_NAME)){
                break;
            }
            if(tools.root.isInAdPage()){
                tools.root.rootKeyevent(4);
            }else{
                break;
            }
            sleep(500);
        }
        if(tools.root.isInAdPage()){
            //还在广告页
            log('=====还在广告页！！！=====');
            tools.root.killPackage(this.config.APP_PACKAGE_NAME);
        }
    }
}

/**
 * OCR文字识别（关键词识别）
 * @param {Array<{word: string, isEquals: boolean}|string>} words - 要识别的关键词数组
 * @param {boolean} [isEquals=false] - 是否精确匹配
 * @param {Array} [ocrResult] - OCR识别结果数组
 * @returns {Object} 识别结果对象
 */
Lilboo.prototype.detectKeywords = function (words, isEquals, ocrResult) {
    const region = [0, 0, device.width, device.height];
    isEquals = isEquals || false;
    ocrResult = ocrResult || advertisementUtils.getOcrPageExample(region);

    const results = {};

    words.forEach((item) => {
        let word, exact;

        if (typeof item === "string") {
            word = item;
            exact = isEquals;
        } else {
            word = item.word;
            exact = item.isEquals;
        }
        let ocrItem = exact
            ? ocrResult.find((res) => res.text === (word))
            : ocrResult.find((res) => res.text.includes(word));

        results[word] = ocrItem
            ? {
                text: ocrItem.text,
                x: ~~ocrItem.bounds.centerX(),
                y: ~~ocrItem.bounds.centerY(),
                bounds: ocrItem.bounds,
            }
            : null;
    });
    return results;
}

/**
 * 随机偏移点击
 * @param {number} x - 点击X坐标
 * @param {number} y - 点击Y坐标
 */
Lilboo.prototype.random_click = function (x, y) {
    tools.root.rootTap(x + random(-10, 10), y + random(-10, 10));
}

/**
 * 弹窗处理计数
 * @param {boolean} success - 是否处理成功
 * @returns {boolean} 处理结果
 */
Lilboo.prototype.popupHandleCount = function (success) {
    const [countKey, resetKey, action] = success
        ? ['popupTrueCount', 'popupFalseCount', '弹窗处理成功']
        : ['popupFalseCount', 'popupTrueCount', '未检测到弹窗'];

    this.state[countKey] = this.state[countKey] || 0;
    this.state[resetKey] = 0;

    const threshold = this.MAX_CONSECUTIVE_COUNT;

    if (this.state[countKey] >= threshold) {
        console.error(`连续${action}次数(${this.state[countKey]})超过阈值(${threshold})`);
        this.state[countKey] = 0;
        tools.root.killAllPackage();
        // throw new Error(`连续${action}超过阈值`);
    }

    this.state[countKey]++;
    log(`${action}，连续${success ? '成功' : '失败'}次数：${this.state[countKey]}`);
    return success;
};

/**
 * 获取广告等待时间
 * @returns {number} 等待时间(秒)
 */
Lilboo.prototype.getAdWaitTime = function () {
    let results = advertisementUtils.getOcrPageExample({region : [0, 0, device.width, device.height * 0.1]});
    let match = results
        .map(res => res.text.match(/\d+/))
        .find(m => m && m[0] >= 8 && m[0] <= 99);
    return match ? parseInt(match[0]) : 30;
}
tools.Lilboo = Lilboo;

var yolo = new tools.Yolo(yoloConfig);

module.exports = tools