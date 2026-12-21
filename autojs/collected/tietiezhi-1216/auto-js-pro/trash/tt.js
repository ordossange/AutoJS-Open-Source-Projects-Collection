requestScreenCapture();
sleep(2000);

var superOcr = {};

/**
 * 使用PaddleOCR进行文字识别
 * @param {Object} param0 - OCR参数对象
 * @param {boolean} [param0.isTiny=false] - 是否使用轻量级模型
 * @param {number} [param0.prob=0] - 文字检测置信度阈值
 * @param {Array} [param0.region=[]] - 识别区域范围[x1, y1, x2, y2]
 * @param {number} [param0.scale=1] - 图片缩放比例
 * @returns {Array} OCR识别结果数组，每项包含文字内容、位置和置信度
 */
superOcr.base = ({ isTiny, prob, region, scale }) => {
  var ocr = $plugins.load("com.daowuya.ppocrv3");
  var capture = images.captureScreen();

  ocr.init(!!isTiny);
  var result = ocr.ocr(capture.bitmap, prob || 0, region || [], scale || 1);

  ocr.exit();
  capture.recycle();
  return result;
};

/**
 * 找到文字是 keyword 的 ocr 所有结果
 * @param {string} keyword - 要查找的文字
 * @param {Object} param1 - OCR参数对象
 * @param {boolean} [param1.isTiny=false] - 是否使用轻量级模型
 * @param {number} [param1.prob=0] - 文字检测置信度阈值
 * @param {Array} [param1.region=[]] - 识别区域范围[x1, y1, x2, y2]
 * @param {number} [param1.scale=1] - 图片缩放比例
 * @returns {Array} OCR识别结果数组，每项包含文字内容、位置和置信度
 */
superOcr.findKeywordEquals = (keyword, { isTiny, prob, region, scale }) => {
  var result = superOcr.base({ isTiny, prob, region, scale });
  return result.filter((item) => item.text === keyword);
};

/**
 * 找到文字包含 keyword 的 ocr 所有结果
 * @param {string} keyword - 要查找的文字
 * @param {Object} param1 - OCR参数对象
 * @param {boolean} [param1.isTiny=false] - 是否使用轻量级模型
 * @param {number} [param1.prob=0] - 文字检测置信度阈值
 * @param {Array} [param1.region=[]] - 识别区域范围[x1, y1, x2, y2]
 * @param {number} [param1.scale=1] - 图片缩放比例
 * @returns {Array} OCR识别结果数组，每项包含文字内容、位置和置信度
 */
superOcr.findKeywordContains = (keyword, { isTiny, prob, region, scale }) => {
  var result = superOcr.base({ isTiny, prob, region, scale });
  return result.filter((item) => item.text.includes(keyword));
};

/**
 * 找到并点击第 index 个文字是 keyword 的 ocr 结果
 * @param {Hid} Hid - Hid对象
 * @param {string} keyword - 要查找的文字
 * @param {number} index - 要点击的结果索引
 * @param {boolean} isEquals - 是否使用精确匹配
 * @param {Object} param2 - OCR参数对象
 * @param {boolean} [param2.isTiny=false] - 是否使用轻量级模型
 * @param {number} [param2.prob=0] - 文字检测置信度阈值
 * @param {Array} [param2.region=[]] - 识别区域范围[x1, y1, x2, y2]
 * @param {number} [param2.scale=1] - 图片缩放比例
 * @returns {boolean} 是否成功点击
 */
superOcr.hidClickKeyword = (
  Hid,
  keyword,
  index,
  isEquals,
  { isTiny, prob, region, scale }
) => {
  var result = isEquals
    ? superOcr.findKeywordEquals(keyword, { isTiny, prob, region, scale })
    : superOcr.findKeywordContains(keyword, { isTiny, prob, region, scale });
  if (result.length <= index) return false;

  var item = result[index];

  Hid.mouseClick(item.center[0], item.center[1]);
};

/**
 * 根据输入的字符串数组，返回ocr识别结果中，字符串数组出现的比例
 * @param {string[]} keywords - 要查找的文字数组
 * @param {Object} param1 - OCR参数对象
 * @param {boolean} [param1.isTiny=false] - 是否使用轻量级模型
 * @param {number} [param1.prob=0] - 文字检测置信度阈值
 * @param {Array} [param1.region=[]] - 识别区域范围[x1, y1, x2, y2]
 * @param {number} [param1.scale=1] - 图片缩放比例
 * @returns {number} 字符串数组出现的比例
 */
superOcr.findKeywordsRatio = (keywords, { isTiny, prob, region, scale }) => {
  var result = superOcr.base({ isTiny, prob, region, scale });
  var count = 0;
  for (var i = 0; i < keywords.length; i++) {
    var keyword = keywords[i];
    var item = result.find((item) => item.text === keyword);
    if (item) count++;
  }
  return count / keywords.length;
};
