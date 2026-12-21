var tools = require("../../main/modules/tools");
var utils = tools.utils;

//使用示例
var 当前图片识别结果;
var 当前图片识别结果yoloX识别结果;
var 当前img = utils.screenshots();
当前图片识别结果 = 识别全屏OCR();
当前图片识别结果yoloX识别结果 = 识别全屏yoloX();
//////////////////////////////////////////////
let 区域内多多字识别结果 = FF([{ text: "猜歌", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height], },], 当前图片识别结果);
if (区域内多多字识别结果.success) {
    //调用该结果中其中一个字的位置坐标
    let 我的按钮位置 = 底部字体.rigion.find((item) => item.text.includes("我的")).center;
    hid.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
}
//////////////////////////////////////////////
let 区域内一组文字识别结果 = FW("我的", 当前图片识别结果, 0, 0, device.width, device.height);
if (区域内一组文字识别结果) {
    hid.mouseClick(区域内一组文字识别结果.x, 区域内一组文字识别结果.y);
}
//////////////////////////////////////////////////////////////
/**
 * 
 * @param {*} searchs 对象数组,需要查找的文字,该文字所在的区域,模糊匹配
 * @param {*} rigion 全屏OCR的识别结果
 * @returns 
 */
function FF(searchs, rigion) {
    var success = searchs.every((target) => {
        return rigion.some((item) => {
            return (item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]);
        });
    });
    return {
        success, rigion: rigion.filter((item) => searchs.find((i) => item.text.includes(i.text))),
    };
}
//查找指定的文字是否在预定的区域内
/**
 * 
 * @param {*} 需要查找的文字 
 * @param {*} 全屏OCR的识别寄过 
 * @param {*} XTOP x1
 * @param {*} YTOP y1
 * @param {*} XBOTTOM x2
 * @param {*} YBOTTOM y2
 * @returns 
 */
function FW(Word, KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = KKresult;
    var resultfn = result.filter((item) => item.text.includes(Word));
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        if (x >= XTOP && x <= XBOTTOM && y >= YTOP && y <= YBOTTOM) {
            return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
        }
        return null;
    }
}
//查找指定的文字是否在预定的区域内绝对相等
function FWW(Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = YYresult;
    var resultfn = result.filter((item) => item.text === Word);
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        if (x >= XTOP && x <= XBOTTOM && y >= YTOP && y <= YBOTTOM) {
            return { x, y, text: resultfn[0].text };
        }
    }
    return null;
}
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofindOne(当前img, yoloName, labels, region, config) {
    region = region || [0, 0, $device.width, $device.height];
    config = config || yoloConfig.find((e) => e.model === yoloName).config;
    var bbox = yolo.detect(当前img, config.prob, config.nms, config.size, yoloName);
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
    // console.log(filterBbox);
    if (filterBbox.length === 0) {
        return null;
    }
    return {
        x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
        y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
    };
};
//
function 识别全屏OCR() {
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var confidence = 0.3;
    var result = ppOCR.ocr(当前img.bitmap, confidence, [0, 0, device.width, device.height], scale);
    ppOCR.exit()
    return result;
}
function 识别全屏yoloX() {
    return yolofindOne(当前img, "2", ["X"]);
}
function 全屏识别指定yoloTrash() {
    return yolofindOne(当前img, "trash", ["trash"]);
}
