/**
 *
 * @param {String} pic 图片路径
 * @param {Number} XTOP 区域上坐标X
 * @param {Number} YTOP 区域上坐标Y
 * @param {Number} XBOTTOM 区域下坐标X
 * @param {Number} YBOTTOM 区域下坐标Y
 * @param {Number} SIM 相似度0.1-1.0
 * @param {boolean} Thinning true/false
 * @returns
 */
function findpic(pic, XTOP, YTOP, XBOTTOM, YBOTTOM, SIM, Thinning) {
  var hellokitty = $images.read(pic);
  if (hellokitty) {
    var objectFeatures = $images.detectAndComputeFeatures(hellokitty, {
      scale: 1,
      grayscale: Thinning,
    });
    var capture = captureScreen();
    var sceneFeatures = $images.detectAndComputeFeatures(capture, {
      scale: 1,
      region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
      grayscale: Thinning,
    });
    var drawMatches = { threshold: SIM };
    var result = $images.matchFeatures(
      sceneFeatures,
      objectFeatures,
      drawMatches
    );
    if (result) {
      sceneFeatures.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return { x: ~~result.centerX, y: ~~result.centerY };
    } else {
      hellokitty.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return null;
    }
  } else {
    console.log("图片不存在");
    return null;
  }
}
/**
 *
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 当前屏幕包含的所有文字
 */
function findWords(XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let content = "";
  result.forEach((item) => {
    content += item.text + "\n";
  });
  if (content) {
    ocr.release();
    return content;
  } else {
    ocr.release();
    return null;
  }
}
/**
 *
 * @param {string} Word 要查找的文字
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 要查找的文字所在的中心点坐标
 */
function findWordsappoint(Word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let autojs = result.find((item) => item.text.includes(Word));
  if (autojs) {
    ocr.release();
    return { x: ~~autojs.bounds.centerX(), y: ~~autojs.bounds.centerY() };
  } else {
    ocr.release();
    return null;
  }
}
/**
 *
 * @param {number} min
 * @param {number} max
 * @returns 新的数字
 */
function getrandomNum(min, max) {
  return ~~(Math.random() * (max - min + 1) + min);
}
/**
 *
 * @param {string} colors1 主颜色
 * @param {Array} colorsgroup 相对主颜色的颜色组
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP  区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM  区域下坐标Y
 * @param {number} SIM 相似度0.1-1.0
 * @returns 主颜色的坐标点|null
 */
function findcoloscustom(
  colors1,
  colorsgroup,
  XTOP,
  YTOP,
  XBOTTOM,
  YBOTTOM,
  SIM
) {
  var imgcolor = images.captureScreen();
  var maincolors = colors1;
  var assistantcolors = colorsgroup;
  var settings = {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
    threshold: 255 - SIM * 255,
  };
  var p = images.findMultiColors(
    imgcolor,
    maincolors,
    assistantcolors,
    settings
  );
  return p;
}

module.exports = {
  findpic,
  findWords,
  findWordsappoint,
  getrandomNum,
  findcoloscustom,
};
