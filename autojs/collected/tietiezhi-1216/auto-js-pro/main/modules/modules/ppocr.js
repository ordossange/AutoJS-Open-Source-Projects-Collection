var ppocr = {};

/**
 * 使用PaddleOCR进行文字识别
 * @param {Image} img - 需要识别的图片对象
 * @param {boolean} [isTiny=false] - 是否使用轻量级模型
 * @param {number} [prob=0] - 文字检测置信度阈值,范围0-1
 * @param {Array<number>} [region=[]] - 识别区域范围[x1,y1,x2,y2]
 * @param {number} [scale=1] - 图片缩放比例,建议0.5-2
 * @returns {Array<Object>} OCR识别结果数组
 * @returns {string} returns[].text - 识别的文字内容
 * @returns {number[]} returns[].box - 文字位置框坐标[x1,y1,x2,y2,x3,y3,x4,y4]
 * @returns {number[]} returns[].center - 文字中心点坐标[x,y]
 * @returns {number} returns[].prob - 文字检测置信度,范围0-1
 */

let width = device.width
let height = device.height

ppocr.ocr = (img, isTiny, prob, region, scale) => {
    prob = prob || 0
    region = region || [0, 0, width, height]
    scale = scale || 1

    region[0] = region[0] <= 1 ? region[0] * width : region[0]
    region[1] = region[1] <= 1 ? region[1] * height : region[1]
    region[2] = region[2] <= 1 ? region[2] * width : region[2]
    region[3] = region[3] <= 1 ? region[3] * height : region[3]

    var ocr = $plugins.load("com.daowuya.ppocrv3");

    ocr.init(!!isTiny);
    var result = ocr.ocr(img.bitmap, prob, region, scale);
    ocr.exit();

    return result;
};

module.exports = ppocr;