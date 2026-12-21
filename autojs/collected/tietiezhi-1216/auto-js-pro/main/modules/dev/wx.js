// const drawFloaty = require("./drawFloaty");

var wx = {}
wx.tools = require("../tools")
wx.YOLO = new wx.tools.Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
    { model: "finger", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["手指"], },
])

wx.init = function () {
    this.isRoot = wx.tools.root.isRooted();
    if (this.isRoot) {
        this.ra = new RootAutomator2({ root: true });
    }
    else wx.tools.HID = new wx.tools.Hid();
    const clickStrategy = {
        root: (x, y, delay, offset) => {
            offset = offset || 10;
            // wx.drawRedBox(x, y);
            this.ra.tap(x + random(-offset, offset), y + random(-offset, offset));
            sleep(delay || 2000);
            return true;
        },
        hid: (x, y, delay, offset) => {
            offset = offset || 10;
            // wx.drawRedBox(x, y);
            wx.tools.HID.mouseClick(x + random(-offset, offset), y + random(-offset, offset), delay || 2000);
            return true;
        }
    };

    const doubleClickStrategy = {
        root: (x, y, delay) => {
            this.ra.tap(x, y);
            sleep(50);
            this.ra.tap(x, y);
            sleep(delay || 2000);
            return true;
        },
        hid: (x, y, delay) => {
            wx.tools.HID.mouseClick(x, y, 50);
            wx.tools.HID.mouse.INSTANCE.click(x, y);
            sleep(delay || 2000)
            return true;
        }
    };

    this.click = this.isRoot ? clickStrategy.root : clickStrategy.hid;
    this.doubleClick = this.isRoot ? doubleClickStrategy.root : doubleClickStrategy.hid;
    this.back = this.isRoot ? (delay) => { KeyCode(4); sleep(delay || 1000) } : (delay) => wx.tools.HID.keyBack(delay || 1000);
    this.home = this.isRoot ? (delay) => { KeyCode(3); sleep(delay || 1000) } : (delay) => wx.tools.HID.keyHome(delay || 1000);
    // this.swipe = this.isRoot ? (delay) => { wx.upglide(); sleep(delay || 1000) } : (delay) => { wx.upglide(); sleep(delay || 1000) };
    // this.swipe = this.isRoot ? swipeStrategy.root : swipeStrategy.hid;
}
// /**
//  * 在指定坐标绘制红色矩形框（点击提示用）
//  * @param {number} x - 中心x坐标
//  * @param {number} y - 中心y坐标
//  * @param {number} [size=200] - 矩形边长
//  */
// wx.drawRedBox = function (x, y) {
//     drawFloaty.init();
//     let half = 50
//     let region = [x - half, y - half, x + half, y + half];
//     drawFloaty.draw([{ region: region, text: "" }]);
//     sleep(500);
//     drawFloaty.destroy();
// }
// ========================================广告============================================
wx.detectKeywords = function (words, isEquals, region, result) {
    region = [0, 0, device.width, device.height];
    isEquals = isEquals || false;

    result = result || wx.getAllOcrWords(region);
    for (let word of words) {
        let ocrItem = isEquals
            ? result.find((res) => res.text === word)
            : result.find((res) => res.text.includes(word));

        if (ocrItem) {
            wx.tools.utils.log(word);
            click(ocrItem.bounds.centerX(), ocrItem.bounds.centerY());
            return true;
        }
    }
    return false;
}

/**
 * 模拟贝塞尔曲线滑动操作
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向，up表示向上滑动，down表示向下滑动，left表示向左滑动，right表示向右滑动
 * @param {number} step - 滑动步数,默认15
 * @param {number} offset - 滑动偏移量，影响滑动轨迹的弧度,默认300
 * @returns {void}
 */
wx.swipe = function (direction, step, offset) {
    step = step || 10;
    offset = offset || 200;

    let y1, y2, x1, x2;

    switch (direction) {
        case "down":
            y1 = device.height * 0.3;
            y2 = device.height;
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
    for (let i = 0; i < step - 1; i++) {
        let t = i / step;
        points.push([
            Math.pow(1 - t, 2) * x1 + 2 * (1 - t) * t * controlX + Math.pow(t, 2) * x2,
            Math.pow(1 - t, 2) * y1 + 2 * (1 - t) * t * controlY + Math.pow(t, 2) * y2
        ]);
    }


    // log(this.isRoot)
    this.isRoot = wx.tools.root.isRooted();
    if (this.isRoot) {
        this.ra = new RootAutomator2({ root: true });
        // log(`root滑动`)
        this.ra.touchDown(x1, y1);
        points.slice(1).forEach(([x, y]) => this.ra.touchMove(x, y));
        this.ra.touchUp();
        this.ra.flush();
    } else {
        wx.tools.HID.mouseDown(x1, y1, 1);
        points.slice(1).forEach(([x, y]) => wx.tools.HID.mouseMove(x, y, 1));
        wx.tools.HID.mouseUp(1);
    }
    return true;
}
wx.watchAd = function (config) {
    const { APP_PACKAGE_NAME } = config || {};
    let waitTime = random(29, 30);

    function getAdWaitTime() {
        const results = wx.getAllOcrWords({
            region: [0, 0, device.width, device.height * 0.2],
        });
        const match = results
            .map((res) => res.text.match(/\d+/))
            .find((m) => m && m[0] >= 10 && m[0] <= 30);
        return match ? parseInt(match[0]) : 30;
    }
    waitTime = getAdWaitTime();
    console.log("⏳ 倒计时:", waitTime, "秒");
    // 2. 如果找到倒计时，等待广告结束
    if (waitTime) {
        let startTime = Date.now();
        while (Date.now() - startTime < waitTime * 1000 + 15 * 1000) {
            // 尝试点击可能的干扰按钮
            wx.hidClickFirst("2", ["X"], [0, device.height * 0.15, device.width, device.height]);
            let result = wx.getAllOcrWords();

            if (wx.ocrWord("再逛", false, [0, 0, device.width, device.height * 0.2], result)) {
                wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
                wx.swipe("up");
                // if (wx.tools.root.isRooted()) {
                //     wx.ocrClick("立即下载", false, null, result);
                // }
                waitTime += 2;
            }
            else if (wx.ocrClick("立即点击领取", true, null, result)) {
                sleep(random(15000, 16000));
                wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
                break;
            }
            else if (wx.ocrClick("我要直接拿奖励", false, null, result)) {
                // wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
                wx.tools.HID.keyRecent();
                sleep(random(15000, 16000));
                launchPackage(APP_PACKAGE_NAME);
                break;
            }
            else if (wx.ocrClick("我要立即领奖", false, null, result)) {
                sleep(random(15000, 16000));
                launchPackage(APP_PACKAGE_NAME);
                break;
            }
            else if (wx.ocrClick("立即前往", true, null, result)) {
                sleep(random(15000, 16000));
                launchPackage(APP_PACKAGE_NAME);
                break;
            }
            else if (wx.ocrWord("免", true, [0, 0, device.width / 2, device.height * 0.15], result)) {
                click(device.width / 2, device.height * 0.8);
                sleep(random(1000, 2000));
                wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
                sleep(random(1000, 2000));
                break;
            }
            else if (wx.ocrClick("查看详情", true, [device.width * 0.7, device.height * 0.8, device.width * 0.3, device.height * 0.2], result)) {
                sleep(random(1000, 2000));
                wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
                sleep(random(1000, 2000));
                break;
            }
            let arr = [
                "拒绝",
                "取消",
                "放弃福利",
                "残忍离开",
                "继续观看",
                "抓住奖励机会",
                "取消",
                "允许",
                "不用了",
            ];
            wx.detectKeywords(arr, true, null, result);
            wx.hidClickFirst("2", ["X"], [0, 0, device.width * 0.3, device.height * 0.2]);
            launchPackage(APP_PACKAGE_NAME);

            let nowTime = waitTime + 15 - Math.round((Date.now() - startTime) / 1000);
            console.log("⏳ 剩余:", nowTime, "秒");
        }
    }
    // if (wx.tools.root.isRooted()) {
    //     wx.detectKeywords(["点击下载", "立即下载", "立即安装", "下载"], false);
    //     wx.tools.root.installApkFile(APP_PACKAGE_NAME);
    // }
    launchPackage(APP_PACKAGE_NAME);

    wx.hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
    let found = false; // 标记是否找到按钮
    for (let i = 0; i < 2; i++) {
        wx.detectKeywords(["跳过", "关闭", "取消", "拒绝"], false);
        sleep(1000);
        let a = wx.hidClickFirst("2", ["关闭", "跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
        sleep(1000);
        let arr = ["关闭广告", "残忍离开", "立即退出", "坚持退出", "放弃奖励离开", "关闭"];
        wx.detectKeywords(arr, true);
        console.log(`第 ${i + 1} 次检测结果:`, a);
        if (a) {
            found = true; // 找到按钮
            break; // 跳出循环
        }
    }
    // 如果2次都没找到，清空后台
    if (!found) {
        this.back();
    }
    wx.tools.utils.log("广告结束");
}
// ========================================OCR============================================
wx.findWZ = (word, XTOP, YTOP, XBOTTOM, YBOTTOM) => {
    var ocrResult = findKeywordContains(word, {
        region: [XTOP, YTOP, XBOTTOM, YBOTTOM],
    });
    if (ocrResult.length > 0) {
        var [x, y] = ocrResult[0].center;
        return { x, y, text: ocrResult[0].text };
    } else {
        return null;
    }
}
wx.findWordsappoint = (Word, XTOP, YTOP, XBOTTOM, YBOTTOM) => {
    let ocr = $ocr.create()
    let result = ocr.detect(captureScreen(), {
        region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
    })
    ocr.release();
    let autojs = result.find((item) => item.text.includes(Word));
    return autojs
        ? { x: ~~autojs.bounds.centerX(), y: ~~autojs.bounds.centerY() }
        : null
};
wx.getAllOcrWords = (region) => {
    region = region || [0, 0, device.width, device.height];
    let ocr = $ocr.create()
    var ocrResults = ocr.detect(captureScreen(), { region: region });
    ocr.release();
    return ocrResults;
};
findKeywordContains = (keyword, config) => {
    var result = base(config);
    return result.filter((item) => item.text.includes(keyword));
};
base = (config) => {
    var { isTiny, prob, region, scale } = config || {};

    var ocr = $plugins.load("com.daowuya.ppocrv3");
    let capture = $images.captureScreen();

    ocr.init(!!isTiny);
    var result = ocr.ocr(capture.bitmap, prob || 0, region || [], scale || 1);

    ocr.exit();
    capture.recycle();
    return result;
};
wx.clearAll = function () {
    if (wx.tools.root.isRooted()) {
        wx.tools.root.killAllPackage();
    } else {
        wx.tools.HID.keyHome();
        // sleep(delay || 1000);
        wx.tools.HID.keyRecent();

        const region = [device.width * 0.4, device.height * 0.8, device.width * 0.6, device.height]
        let X = findOne("2", ["X"], region);
        if (X) {
            click(X.x, X.y);
            return true;
        }
        let trash = findOne("trash", ["trash"], region)
        if (trash) {
            click(trash.x, trash.y);
            return true;
        }
        let clear = wx.findWordsappoint("清除", device.width * 0.4, device.height * 0.8, device.width * 0.6, device.height);
        if (clear) {
            click(clear.x, clear.y);
            return true;
        }
        return false;
    }

}
wx.hidClickFirst = function (yoloName, labels, region) {
    var pos = findOne(yoloName, labels, region);
    if (!pos) return false;
    click(pos.x, pos.y);
    // console.log("点击了" + pos.x + " " + pos.y);
    return true;
};
findOne = function (yoloName, labels, region) {
    region = region || [0, 0, $device.width, $device.height];
    yoloName = yoloName || "2";
    // let models = [
    //     { model: "2", prob: 0.3, nms: 0.45, size: 960 },
    //     { model: "trash", prob: 0.3, nms: 0.45, size: 680 },
    //     { model: "hand", prob: 0.3, nms: 0.45, size: 960 },
    //     { model: "finger", prob: 0.3, nms: 0.45, size: 680 },
    // ];
    // let { prob, nms, size } = models.find(m => m.model === yoloName) || {};
    let { prob, nms, size } = wx.YOLO.config.find(m => m.model === yoloName).config || {};
    var bbox = wx.YOLO.detect(captureScreen(), prob, nms, size, yoloName)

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
    // utils.log(filterBbox);
    if (filterBbox.length === 0) {
        return null;
    }
    return {
        x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
        y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
    };
};
wx.ocrWord = function (word, isEquals, region, result) {
    result = result || wx.getAllOcrWords(region);
    isEquals = isEquals || false
    region = region || [0, 0, device.width, device.height];
    let [x1, y1, x2, y2] = region;
    let inRegion = (bounds) => bounds.left >= x1 && bounds.top >= y1 && bounds.right <= x1 + x2 && bounds.bottom <= y1 + y2;

    let target = result.find(res => res.text.includes(word) && inRegion(res.bounds));
    target && wx.tools.utils.log("已找到文本: " + word);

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
wx.ocrClick = function (word, isEquals, region, result) {
    let target = wx.ocrWord(word, isEquals, region, result);
    if (target) {
        wx.tools.utils.log("已点击文本: " + word);
    }
    return target && !!click(target.bounds.centerX(), target.bounds.centerY(), 500);

}
// ====================================================================================
module.exports = wx