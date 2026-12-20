/**
 * 拟人化随机点击 / 滑动工具
 * 模块导出：随机坐标点击、随机滑动、方向滑动随机化
 */

/**
 * 拟真人坐标点击函数
 * @param {object|Array} bounds 目标区域，可传入 Auto.js 的 bounds() 对象，或数组 [left, top, right, bottom]
 * @returns {boolean} 点击成功返回 true
 */
function 随机坐标点击(bounds) {
    if (!bounds) return false;

    // 1. 解析目标区域坐标
    let left = typeof bounds.left === 'number' ? bounds.left : bounds[0];
    let top = typeof bounds.top === 'number' ? bounds.top : bounds[1];
    let right = typeof bounds.right === 'number' ? bounds.right : bounds[2];
    let bottom = typeof bounds.bottom === 'number' ? bounds.bottom : bounds[3];

    let width = right - left;
    let height = bottom - top;

    // 2. 动态边界缩进 10%，防止点击到按钮边缘
    let insetX = width * 0.1;
    let insetY = height * 0.1;

    let validLeft = left + insetX;
    let validRight = right - insetX;
    let validTop = top + insetY;
    let validBottom = bottom - insetY;

    // 3. 高斯正态分布随机算法 (Box-Muller 变换)，使点击集中在中心偏好区
    function randomGaussian(min, max) {
        let u = 0, v = 0;
        while (u === 0) u = Math.random();
        while (v === 0) v = Math.random();
        // 生成均值为 0，标准差为 1 的正态分布
        let num = Math.sqrt(-2.0 * Math.log(u)) * Math.cos(2.0 * Math.PI * v);
        // 映射并限制在 [0, 1] 范围内
        num = num / 10.0 + 0.5;
        if (num < 0 || num > 1) num = randomGaussian(min, max);
        return min + num * (max - min);
    }

    let targetX = Math.round(randomGaussian(validLeft, validRight));
    let targetY = Math.round(randomGaussian(validTop, validBottom));

    // 4. 按压时间随机化 (50ms - 150ms)
    let pressDuration = Math.round(randomGaussian(100, 250));

    // 5. 模拟人类手指按压抖动（1-2 像素偏移滑动）
    let jitterX = targetX + Math.round(randomGaussian(-5, 5));
    let jitterY = targetY + Math.round(randomGaussian(-5, 5));

    // 执行底层手势模拟：按下 -> 抖动微移 -> 抬起
    gesture(pressDuration, [targetX, targetY], [jitterX, jitterY]);

    // 6. 操作链延迟 + 心跳式随机停顿 (泊松/指数停顿模拟)
    let baseDelay = 1000; // 基础等待
    let jitterDelay = Math.round(randomGaussian(-150, 1450)); // 随机抖动

    // 10% 的概率出现人类偶然的停顿或分心 (突发停顿 1.5 ~ 4.5 秒)
    let isDistracted = Math.random() < 0.1;
    let distractionTime = isDistracted ? Math.round(randomGaussian(1500, 4500)) : 0;

    let totalSleep = Math.max(300, baseDelay + jitterDelay + distractionTime);
    sleep(totalSleep);

    return true;
}

/**
 * 拟真人滑动函数（基于贝塞尔曲线与三阶段拟合加速度）
 * @param {Array} startPos 起始坐标 [x, y]
 * @param {Array} endPos 终点坐标 [x, y]
 * @param {number} [duration] 基础滑动耗时（毫秒），默认 600ms~1000ms 随机
 */
function 随机滑动(startPos, endPos, duration) {
    let startX = startPos[0], startY = startPos[1];
    let endX = endPos[0], endY = endPos[1];

    // 1. 高斯正态分布随机数生成器
    function randomGaussian(min, max) {
        let u = 0, v = 0;
        while (u === 0) u = Math.random();
        while (v === 0) v = Math.random();
        let num = Math.sqrt(-2.0 * Math.log(u)) * Math.cos(2.0 * Math.PI * v);
        num = num / 10.0 + 0.5;
        if (num < 0 || num > 1) return randomGaussian(min, max);
        return min + num * (max - min);
    }

    // 2. 坐标与耗时抖动处理
    // 终点引入 ±15px 的高斯随机偏移，避免固定的向量滑动
    endX += Math.round(randomGaussian(-15, 15));
    endY += Math.round(randomGaussian(-15, 15));

    let totalDuration = duration || Math.round(randomGaussian(600, 1000));

    // 3. 生成贝塞尔曲线控制点（模拟手指滑动的弧度）
    // 随机偏移中点，产生自然弧线而非直线
    let midX = (startX + endX) / 2 + randomGaussian(-40, 40);
    let midY = (startY + endY) / 2 + randomGaussian(-40, 40);

    // 4. 三阶段时间拟合（加速 -> 匀速/减速 -> 尾部微拖拽/惯性缓冲）
    let points = [];
    let steps = Math.max(25, Math.floor(totalDuration / 16)); // 每帧约16ms（60fps）

    for (let i = 0; i <= steps; i++) {
        let progress = i / steps;

        // 运用三次方缓动函数 (Ease-Out-Cubic) 模拟人类滑动的先快后慢/惯性缓冲
        let t = 1 - Math.pow(1 - progress, 3);

        // 二阶贝塞尔曲线方程计算轨迹坐标
        let currX = (1 - t) * (1 - t) * startX + 2 * (1 - t) * t * midX + t * t * endX;
        let currY = (1 - t) * (1 - t) * startY + 2 * (1 - t) * t * midY + t * t * endY;

        // 手指按压微抖动（1~2 像素肌肉震颤）
        if (i > 0 && i < steps) {
            currX += randomGaussian(-1.5, 1.5);
            currY += randomGaussian(-1.5, 1.5);
        }

        points.push([Math.round(currX), Math.round(currY)]);
    }

    // 5. 执行底层手势模拟
    gesture.apply(null, [totalDuration].concat(points));

    // 6. 滑动后的心跳式随机等待（模拟视线跟滑动长尾）
    let baseDelay = 1200;
    let jitterDelay = Math.round(randomGaussian(-200, 300));

    // 15% 概率触发突发思考停顿（1.8s ~ 3.0s）
    let isDistracted = Math.random() < 0.15;
    let distractionTime = isDistracted ? Math.round(randomGaussian(1800, 4500)) : 0;

    sleep(Math.max(500, baseDelay + jitterDelay + distractionTime));
}
/**
 * 强反检测随机方向滑动函数
 * @param {string} direction 滑动方向："left" (左滑/向左拉), "right" (右滑), "up" (上滑/下翻), "down" (下滑/上翻)
 * @param {number} [distancePercent=0.5] 滑动距离占屏幕对应轴长的百分比 (0.1 ~ 0.9，默认 0.5)
 * @param {number} [duration] 滑动过程耗时（毫秒），不传则根据距离自动生成随机耗时 (600ms ~ 1200ms)
 */
function 方向滑动随机化(direction, distancePercent, duration) {
    let sw = device.width;
    let sh = device.height;

    // 1. 高斯正态分布随机数生成器
    function randomGaussian(min, max) {
        let u = 0, v = 0;
        while (u === 0) u = Math.random();
        while (v === 0) v = Math.random();
        let num = Math.sqrt(-2.0 * Math.log(u)) * Math.cos(2.0 * Math.PI * v);
        num = num / 10.0 + 0.5;
        if (num < 0 || num > 1) return randomGaussian(min, max);
        return min + num * (max - min);
    }

    // 校验与纠正百分比范围 (0.1 ~ 0.85)
    let percent = Math.min(0.85, Math.max(0.1, distancePercent || 0.5));

    let startX, startY, endX, endY;

    // 2. 根据方向计算随机起点与终点（在安全区域内随机生成）
    // 横向/纵向安全边界 (内缩 15% 避免触发边缘手势)
    let safeMarginX = sw * 0.15;
    let safeMarginY = sh * 0.15;

    switch (direction.toLowerCase()) {
        case "left": // 从右向左滑
            // 起点 X 落在屏幕右侧随机区域 [0.75 * sw, 0.9 * sw]
            startX = randomGaussian(sw * 0.75, sw - safeMarginX);
            endX = startX - (sw * percent);
            // Y 轴落在屏幕中央区域，并带微小漂移
            startY = randomGaussian(sh * 0.35, sh * 0.65);
            endY = startY + randomGaussian(-sh * 0.05, sh * 0.05);
            break;

        case "right": // 从左向右滑
            startX = randomGaussian(safeMarginX, sw * 0.25);
            endX = startX + (sw * percent);
            startY = randomGaussian(sh * 0.35, sh * 0.65);
            endY = startY + randomGaussian(-sh * 0.05, sh * 0.05);
            break;

        case "up": // 从下向上滑（内容下翻）
            startY = randomGaussian(sh * 0.75, sh - safeMarginY);
            endY = startY - (sh * percent);
            startX = randomGaussian(sw * 0.35, sw * 0.65);
            endX = startX + randomGaussian(-sw * 0.05, sw * 0.05);
            break;

        case "down": // 从上向下滑（内容上翻/下拉刷新）
            startY = randomGaussian(safeMarginY, sh * 0.25);
            endY = startY + (sh * percent);
            startX = randomGaussian(sw * 0.35, sw * 0.65);
            endX = startX + randomGaussian(-sw * 0.05, sw * 0.05);
            break;

        default:
            log("❌ 未知滑动方向: " + direction);
            return false;
    }

    // 3. 计算耗时与轨迹帧
    let totalDuration = duration || Math.round(randomGaussian(600, 1100));
    let steps = Math.max(25, Math.floor(totalDuration / 16));

    // 生成贝塞尔曲线控制点（产生自然弧度）
    let midX = (startX + endX) / 2 + randomGaussian(-30, 30);
    let midY = (startY + endY) / 2 + randomGaussian(-30, 30);

    let points = [];
    for (let i = 0; i <= steps; i++) {
        let progress = i / steps;

        // 运用三次方缓动曲线 (Ease-Out-Cubic) 拟合先快后慢的惯性滑动
        let t = 1 - Math.pow(1 - progress, 3);

        // 二阶贝塞尔曲线计算
        let currX = (1 - t) * (1 - t) * startX + 2 * (1 - t) * t * midX + t * t * endX;
        let currY = (1 - t) * (1 - t) * startY + 2 * (1 - t) * t * midY + t * t * endY;

        // 手指按压肌肉微震颤 (±1.5px)
        if (i > 0 && i < steps) {
            currX += randomGaussian(-1.5, 1.5);
            currY += randomGaussian(-1.5, 1.5);
        }

        points.push([Math.round(currX), Math.round(currY)]);
    }

    // 4. 执行底层多点手势拟合
    gesture.apply(null, [totalDuration].concat(points));

    // 5. 滑动后加入人类视线停顿 (1000ms ~ 1800ms)
    let baseDelay = 1200;
    let jitterDelay = Math.round(randomGaussian(-200, 300));
    let isDistracted = Math.random() < 0.12; // 12% 概率发呆停顿
    let distractionTime = isDistracted ? Math.round(randomGaussian(1500, 4500)) : 0;

    sleep(Math.max(600, baseDelay + jitterDelay + distractionTime));
    return true;
}
var 随机化导出 = {
    随机坐标点击: 随机坐标点击,
    随机滑动: 随机滑动,
    方向滑动随机化: 方向滑动随机化,
};

if (typeof module !== "undefined") {
    module.exports = 随机化导出;
}
if (typeof exports !== "undefined") {
    exports.随机坐标点击 = 随机坐标点击;
    exports.随机滑动 = 随机滑动;
    exports.方向滑动随机化 = 方向滑动随机化;
}

var 随机化当前源 = "";
try {
    随机化当前源 = String(engines.myEngine().source);
} catch (ignored) { }
if (随机化当前源.indexOf("随机化") !== -1) {
    // 单文件调试：取消下一行注释可本地试跑
    // log(随机滑动([642, 468], [642, 1200], 1000));
}
