var config = null;
try {
    config = require("../config.js");
} catch (e) {
    config = require(files.join(files.cwd(), "config.js"));
}

// ==================== OCR 识别 ====================

/**
 * OCR 文字提取（带 CLAHE 对比度增强预处理）
 * 解决浅色背景下灰色文字识别率低的问题
 */
function detectOcrText(screenImg) {
    let results = [];
    let croppedImg = null;
    let processedImg = null;
    try {
        // 只截取右半边区域以提升OCR性能和识别精准度
        let w = screenImg.width;
        let h = screenImg.height;
        let cropX = Math.floor(w / 2);
        let cropY = 0;
        let cropW = w - cropX;
        let cropH = h;
        
        croppedImg = images.clip(screenImg, cropX, cropY, cropW, cropH);

        processedImg = enhanceContrast(croppedImg);
        let targetImg = processedImg || croppedImg;

        let ocrResults = ocr.detect(targetImg);
        if (ocrResults && ocrResults.length > 0) {
            for (let i = 0; i < ocrResults.length; i++) {
                results.push({
                    text: ocrResults[i].text ? ocrResults[i].text.replace(/\s+/g, "") : "",
                    bounds: {
                        left: ocrResults[i].bounds.left + cropX,
                        top: ocrResults[i].bounds.top + cropY,
                        right: ocrResults[i].bounds.right + cropX,
                        bottom: ocrResults[i].bounds.bottom + cropY
                    }
                });
            }
        }
    } catch (e) {
        console.error("[OCR] 识别出错: " + e.message);
    } finally {
        if (processedImg) processedImg.recycle();
        if (croppedImg) croppedImg.recycle();
    }
    return results;
}

/**
 * CLAHE 自适应直方图均衡化：增强局部对比度
 */
function enhanceContrast(screenImg) {
    try {
        let Imgproc = org.opencv.imgproc.Imgproc;
        let Mat = org.opencv.core.Mat;

        let srcMat = screenImg.mat;
        let gray = new Mat();
        Imgproc.cvtColor(srcMat, gray, Imgproc.COLOR_BGR2GRAY);

        let clahe = Imgproc.createCLAHE(3.0, new org.opencv.core.Size(8, 8));
        let enhanced = new Mat();
        clahe.apply(gray, enhanced);

        let bgr = new Mat();
        Imgproc.cvtColor(enhanced, bgr, Imgproc.COLOR_GRAY2BGR);

        let tempPath = files.cwd() + "/_ocr_enhanced.jpg";
        org.opencv.imgcodecs.Imgcodecs.imwrite(tempPath, bgr);
        let resultImg = images.read(tempPath);

        gray.release();
        enhanced.release();
        bgr.release();

        return resultImg;
    } catch (e) {
        console.warn("[CLAHE] 对比度增强失败，使用原图: " + e.message);
        return null;
    }
}

/**
 * 根据 OCR 文字边界框，计算其上方图标的点击坐标
 */
function calculateIconClick(screenImg, textBounds) {
    if (!textBounds) return null;

    let clickX = Math.floor((textBounds.left + textBounds.right) / 2);
    let clickY = Math.floor((textBounds.top + textBounds.bottom) / 2);

    return { x: clickX, y: clickY, score: 1.0 };
}

// ==================== 模板匹配（仅 escape_yes） ====================

/**
 * 加载 escape_yes 模板（灰度预处理）
 */
function loadEscapeYesTemplate() {
    let dir = files.cwd() + "/" + config.TEMPLATE_DIR;
    let candidates = ["escape_yes.png", "escape_yes.jpg"];

    for (let i = 0; i < candidates.length; i++) {
        let path = dir + candidates[i];
        if (files.exists(path)) {
            let img = images.read(path);
            if (img) {
                let Imgproc = org.opencv.imgproc.Imgproc;
                let processed = new org.opencv.core.Mat();
                Imgproc.cvtColor(img.mat, processed, Imgproc.COLOR_BGR2GRAY);
                console.verbose("加载了 escape_yes 模板 (GRAY)");
                return {
                    name: "escape_yes",
                    mat: processed,
                    width: img.width,
                    height: img.height,
                    original: img
                };
            }
        }
    }
    console.warn("[模板] 未找到 escape_yes 模板文件");
    return null;
}

/**
 * 对 escape_yes 执行多缩放比灰度模板匹配
 */
function matchEscapeYes(screenImg, tpl) {
    if (!tpl || !tpl.mat) return null;

    let Imgproc = org.opencv.imgproc.Imgproc;
    let Core = org.opencv.core.Core;
    let Mat = org.opencv.core.Mat;

    let scaleW = screenImg.width / config.REF_WIDTH;
    let scaleH = screenImg.height / config.REF_HEIGHT;
    let scales = [scaleW, scaleH, 1.0];

    let uniqueScales = [];
    for (let s of scales) {
        if (!uniqueScales.some(e => Math.abs(e - s) < 0.05)) {
            uniqueScales.push(s);
        }
    }

    let screenGray = new Mat();
    Imgproc.cvtColor(screenImg.mat, screenGray, Imgproc.COLOR_BGR2GRAY);

    try {
        for (let scale of uniqueScales) {
            let scaledMat;
            let isScaled = Math.abs(scale - 1.0) > 0.05;

            if (isScaled) {
                scaledMat = new Mat();
                let sz = new org.opencv.core.Size(
                    Math.max(1, Math.floor(tpl.width * scale)),
                    Math.max(1, Math.floor(tpl.height * scale))
                );
                Imgproc.resize(tpl.mat, scaledMat, sz, 0, 0, Imgproc.INTER_AREA || 3);
            } else {
                scaledMat = tpl.mat;
            }

            let result = new Mat();
            Imgproc.matchTemplate(screenGray, scaledMat, result, Imgproc.TM_CCOEFF_NORMED);
            let mmr = Core.minMaxLoc(result);
            result.release();

            if (mmr.maxVal >= config.ESCAPE_YES_THRESHOLD) {
                let pt = mmr.maxLoc;
                let w = isScaled ? scaledMat.cols() : tpl.width;
                let h = isScaled ? scaledMat.rows() : tpl.height;

                console.verbose("[模板匹配] escape_yes 缩放(x" + scale.toFixed(2) + ") 得分:" + mmr.maxVal.toFixed(3));
                if (isScaled) scaledMat.release();
                screenGray.release();
                return {
                    x: pt.x + Math.floor(w / 2),
                    y: pt.y + Math.floor(h / 2),
                    score: mmr.maxVal
                };
            }
            if (isScaled) scaledMat.release();
        }
    } catch (e) {
        console.error("[模板匹配] escape_yes 出错: " + e.message);
    }
    screenGray.release();
    return null;
}

// ==================== HSV 紫底检测 ====================

/**
 * 检测屏幕紫色区域占比
 */
function detectPurpleRatio(screenImg) {
    let mat = screenImg.mat;
    if (!mat) return 0;

    let Imgproc = org.opencv.imgproc.Imgproc;
    let Core = org.opencv.core.Core;

    let hsv = new org.opencv.core.Mat();
    Imgproc.cvtColor(mat, hsv, Imgproc.COLOR_BGR2HSV);

    let lower = new org.opencv.core.Scalar(config.PURPLE_LOWER_HSV[0], config.PURPLE_LOWER_HSV[1], config.PURPLE_LOWER_HSV[2]);
    let upper = new org.opencv.core.Scalar(config.PURPLE_UPPER_HSV[0], config.PURPLE_UPPER_HSV[1], config.PURPLE_UPPER_HSV[2]);
    let mask = new org.opencv.core.Mat();

    Core.inRange(hsv, lower, upper, mask);

    let nonZero = Core.countNonZero(mask);
    let total = mask.rows() * mask.cols();

    mask.release();
    hsv.release();

    return total === 0 ? 0 : nonZero / total;
}

// ==================== 白色小圆点检测 ====================

/**
 * 检测屏幕上的白色小圆点（用于花种模式捕捉）
 * 返回找到的白色圆点坐标
 */
function detectWhiteDot(screenImg) {
    let mat = screenImg.mat;
    if (!mat) return null;

    try {
        let Imgproc = org.opencv.imgproc.Imgproc;
        let Core = org.opencv.core.Core;
        let Mat = org.opencv.core.Mat;

        // 转换为HSV
        let hsv = new Mat();
        Imgproc.cvtColor(mat, hsv, Imgproc.COLOR_BGR2HSV);

        // 白色的HSV范围：H值不限，S很低（接近0），V很高（接近255）
        let lowerWhite = new org.opencv.core.Scalar(0, 0, 200);    // H, S, V
        let upperWhite = new org.opencv.core.Scalar(180, 30, 255);
        let mask = new Mat();

        Core.inRange(hsv, lowerWhite, upperWhite, mask);

        // 形态学操作去噪
        let kernel = Imgproc.getStructuringElement(Imgproc.MORPH_ELLIPSE, new org.opencv.core.Size(3, 3));
        Imgproc.morphologyEx(mask, mask, Imgproc.MORPH_OPEN, kernel);
        Imgproc.morphologyEx(mask, mask, Imgproc.MORPH_CLOSE, kernel);

        // 查找轮廓
        let contours = new java.util.ArrayList();
        let hierarchy = new Mat();
        Imgproc.findContours(mask, contours, hierarchy, Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE);

        // 寻找最接近圆形的小区域
        let bestCircle = null;
        let bestScore = 0;

        for (let i = 0; i < contours.size(); i++) {
            let contour = contours.get(i);
            let area = Imgproc.contourArea(contour);
            
            // 面积过滤：白色小圆点面积应该在合理范围内
            if (area < 50 || area > 2000) continue;

            // 计算圆形度
            let perimeter = Imgproc.arcLength(contour, true);
            if (perimeter === 0) continue;
            
            let circularity = 4 * Math.PI * area / (perimeter * perimeter);
            
            // 圆形度应该接近1
            if (circularity < 0.6) continue;

            // 获取质心
            let moments = Imgproc.moments(contour);
            if (moments.m00 === 0) continue;
            
            let cx = Math.floor(moments.m10 / moments.m00);
            let cy = Math.floor(moments.m01 / moments.m00);

            // 综合评分：圆形度 + 面积适中
            let score = circularity * (1 - Math.abs(area - 300) / 1000);
            
            if (score > bestScore) {
                bestScore = score;
                bestCircle = { x: cx, y: cy, area: area, circularity: circularity };
            }
        }

        // 释放资源
        hsv.release();
        mask.release();
        hierarchy.release();
        kernel.release();

        if (bestCircle && bestScore > 0.3) {
            console.log("[白色圆点检测] 找到圆点位置: (" + bestCircle.x + ", " + bestCircle.y + 
                       "), 面积:" + bestCircle.area.toFixed(0) + ", 圆形度:" + bestCircle.circularity.toFixed(2));
            return bestCircle;
        } else {
            console.log("[白色圆点检测] 未找到符合条件的白色圆点");
            return null;
        }
    } catch (e) {
        console.error("[白色圆点检测] 出错: " + e.message);
        return null;
    }
}

// ==================== 导出 ====================

module.exports = {
    detectOcrText: detectOcrText,
    calculateIconClick: calculateIconClick,
    loadEscapeYesTemplate: loadEscapeYesTemplate,
    matchEscapeYes: matchEscapeYes,
    detectPurpleRatio: detectPurpleRatio,
    detectWhiteDot: detectWhiteDot
};
