/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 60
    }
]

// @configuration_end
const { WangYou } = require("../modules/dev/wbxEx");
const { utils, storage, root } = WangYou.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "花朵物语"; // 脚本名称
const APP_LABEL = "花朵物语"; // 执行的app名称
const APP_PACKAGE_NAME = "com.flower.alqp"; // 执行的app包名
const CURRENT_SCRIPT = storage.get("currentScript") || {};
const START_TIME = Date.now();
const config = storage.get("config", {});
const runtimes = storage.get("runtimes", {});
const duration = ~~(
    (config.duration || 60) -
    (runtimes[CURRENT_SCRIPT.id] || 0) / 1000 / 60
);
const DURATION_TIME = 1000 * 60 * duration;
const adExactActivities = [
    "com.flower.alqp/com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Portrait_Activity"
];
const wangyou = new WangYou({
    APP_PACKAGE_NAME,
    DURATION_TIME,
    CURRENT_SCRIPT,
    START_TIME,
    duration,
    adExactActivities,
});

const regionTop = parseInt(device.height * 0.2);
const MainBulletFrame = [
    {

        word: "同意并继续",
        region: [0, device.height * 0.5, device.width, device.height],
        enabled: true,
        isExact: true,
        count: Infinity,
    },
    {

        word: "微信登录",
        region: [0, 0, device.width, device.height],
        enabled: true,
        isExact: true,
        count: 3,
    },
    {

        word: "复活",
        region: [0, device.height * 0.6, device.width, device.height],
        enabled: true,
        isExact: false,
        count: 300000,
    },
    {

        word: "欢迎来到花朵物语",
        region: [0, 0, device.width, device.height],
        enabled: true,
        isExact: false,
        count: 3,
    },
    {

        word: "开心收下",
        region: [0, 0, device.width, device.height],
        enabled: true,
        isExact: false,
        count: 30000,
    },
    {

        word: "获得",
        region: [0, 0, device.width, device.height],
        enabled: true,
        isExact: false,
        count: 300000,
    },
    {

        word: "点击领取",
        region: [0, 0, device.width, device.height],
        enabled: true,
        isExact: false,
        count: 300000,
    },
    {

        word: "提现",
        region: [0, device.height * 0.5, device.width, device.height * 0.7],
        enabled: true,
        isExact: true,
        count: 30000,
    },
]
// 匹配次数
let matchCounts = {};
//广告循环次数
let advertisementCycles = 0;
// 清空后台时间记录
let resetRuntimeData = 0;
// 当前屏幕
let currentScreen;
// 主界面循环次数
let cycleIndex = 0;
const main = () => {
    wangyou.log(`【${APP_LABEL}】开始执行`);
    root.switchFullScreen(true);
    sleep(2000);
    wangyou.launchPackage(3000);
    sleep(2000);
    wangyou.弹出打开权限();
    resetRuntimeData = 1800 * 1000 + Date.now();
    while (true) {
        for (cycleIndex = 0; cycleIndex <= 10; cycleIndex++) {
            if (resetRuntimeData < Date.now()) {
                wangyou.log("清空后台保证APP流畅度");
                wangyou.exitApp();
                sleep(2000);
                wangyou.launchPackage(6000);
                sleep(2000);
                resetRuntimeData = 1800 * 1000 + Date.now();
            }
            let 脚本运行条件 = wangyou.checkExitConditions();
            if (脚本运行条件 === "时间到") {
                wangyou.log("运行时间到,去提现");
                wangyou.exitApp();
                sleep(2000);
                return;
            } else if (脚本运行条件 === "配置更新") {
                wangyou.exitApp();
                sleep(2000);

                return;
            }
            if (root.isInAdPage(null, adExactActivities)) {
                sleep(1000);
                wangyou.log("当前在广告界面,等广告结束");
                adHandle();
            }
            root.installApkFile(APP_PACKAGE_NAME);
            currentScreen = captureScreen();
            let yolo = wangyou.yolofindOne("2", ["X"], null, null, currentScreen);
            let ocr = wangyou.ppocr(null, currentScreen);
            if (root.isInApp(APP_PACKAGE_NAME)) {
                // 首页
                if (homePage(ocr, yolo)) {
                    cycleIndex = 0;
                }
            } else {
                wangyou.log("当前未在指定APP界面,打开APP");
                sleep(500);
                wangyou.exitApp();
                sleep(2000);
                wangyou.launchPackage(8000);
                sleep(7000);
            }
            sleep(500);
        }
        if (cycleIndex === 10) {
            wangyou.log("指定时间内未找到主界面退出重新进入");
            cycleIndex = 0;
            wangyou.exitApp();
            sleep(1000);
        }
    }
};
const homePage = (ocr, yolo) => {
    if (isHome(ocr, yolo)) {
        if (MainFrame(ocr, yolo)) {
            wangyou.log("处理成功弹框");
            return false;
        } else if (yolo) {
            wangyou.log("点击X");
            wangyou.click(yolo.x, yolo.y);
            return false;
        } else {
            if (!hammer(ocr, yolo)) {
                task();
            } else {
                sleep(2000)
            }
        }
    } else {
        if (MainFrame(ocr, yolo)) {
            wangyou.log("处理成功弹框");
            return false;
        } else if (yolo) {
            wangyou.click(yolo.x, yolo.y);
        } else {
            // wangyou.back(1000);
        }
        sleep(2000);
        return false;
    }
};
const hammer = (ocr, yolo) => {
    let result = wangyou.findWordInRegion("锤子", ocr, 0, device.height * 0.8, device.width, device.height, true)
    if (result) {
        wangyou.log(`有锤子`);
        wangyou.click(result.x, result.y);
        return true;
    } else {
        wangyou.log(`没有锤子开始识别花`)
        return false;
    }
}
const task = () => {
    let points;
    let findClosestPoint;
    let exclude;

    if (!currentScreen) {
        wangyou.log("截图失败");
        return [];
    }

    for (let i = 0; i < searchConfigs.length;) {
        let config = searchConfigs[i];
        points = processConfig(currentScreen, config);

        if (points && points.length >= 3) {
            findClosestPoint = findClosestPoints(points);
            exclude = excludeClosestPair(points);
            console.log(`配置 ${searchConfigs[i].baseColor} 找到匹配点，共 ${points.length} 个:`);
            // 把当前配置移到末尾
            searchConfigs.splice(i, 1);
            searchConfigs.push(config);
            break;
        } else {
            i++;
        }
    }

    if (
        points && points.length >= 3 &&
        exclude && exclude.length > 0 &&
        findClosestPoint && findClosestPoint.pair
    ) {
        const [p1, p2] = findClosestPoint.pair;
        const from = exclude[0]; // 或你可以自定义选择哪个点滑动起始

        if (from && p1) {
            wangyou.click(device.width - 200, device.height - 200)
            sleep(1000)
            wangyou.swipeScreen(from.x, from.y, p1.x, p1.y);
            sleep(4000);
            return true;
        }
    }

    wangyou.log("没有找到匹配点");
    return false;
};

const isHome = (ocr, yolo) => {
    let result = wangyou.checkTextsInArea([
        { text: "打款", region: [0, 0, device.width, device.height * 0.1] },
        { text: "提现", region: [0, 0, device.width, device.height * 0.1] },
    ], ocr, true);
    if (result.success) {
        wangyou.log("当前在主界面");
        return true;
    } else {
        wangyou.log("当前不在主界面");
        return false;
    }
}
//主弹窗
const MainFrame = (ocr, yolo) => {
    let results = wangyou.detectWordsWithRegion(
        MainBulletFrame,
        ocr,
        matchCounts
    );
    if (results.every((r) => r === null)) {
        return false;
    }
    for (let res of results) {
        if (res) {
            wangyou.log(`点击弹窗: ${res.word}`);
            wangyou.click(res.x, res.y);
            if (res.word === "微信登录") {
                sleep(7000);
                wangyou.click(device.width * 0.5, device.height * 0.75);
                sleep(5000);
                wangyou.click(device.width * 0.7, device.height * 0.6);
            }
            return true;
        }
    }

    return false;
};


// 你要定义searchConfigs数组示例，格式如下：
let searchConfigs = [
    {
        baseColor: "#de4142",
        colorOffsets: [
            { color: "#c52829" },
            { color: "#840808" },
            { color: "#ef454a" },
            { color: "#6b2d31" },
            { color: "#f7494a" },
            { color: "#9c1410" },
            { color: "#8c1410" },
            { color: "#ce2829" },
            { color: "#292d31" },
            { color: "#730400" }
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 10,
        searchRange: 10,
        minDistance: 100,
        step: 8
    },

    {
        baseColor: "#b55908",//
        colorOffsets: [
            { color: "#f78121" },
            { color: "#f76910" },
            { color: "#eed100" },
            { color: "#e6db08" },
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 10,
        searchRange: 20,
        minDistance: 100,
        step: 6,
    },
    {
        baseColor: "#848e08",//
        colorOffsets: [
            { color: "#fff7e6" },
            { color: "#f7f3de" },
            { color: "#f7f3de" },
            { color: "#fffbef" },
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 10,
        searchRange: 10,
        minDistance: 100,
        step: 5,
    },
    {
        baseColor: "#f786b5",
        colorOffsets: [
            { color: "#ffaad6" },
            { color: "#f7c6de" },
            { color: "#e6356b" },
            { color: "#523d42" },
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 10,
        searchRange: 40,     // 可按需要修改
        minDistance: 100,    // 防止重复识别的最小距离
        step: 5,             // 每次扫描的像素步长
    },
    {
        baseColor: "#c6540d",
        colorOffsets: [
            { color: "#b86821" },
            { color: "#d3341e" },
            { color: "#f7722f" },
            { color: "#f86724" },
        ],
        region: [0, regionTop, device.width, device.height - regionTop * 2],
        threshold: 20,
        searchRange: 40,     // 可按需要修改
        minDistance: 100,    // 防止重复识别的最小距离
        step: 6,             // 每次扫描的像素步长
    },
    {
        baseColor: "#59a1ff",
        colorOffsets: [
            { color: "#dbecf3" },
            { color: "#aaddee" },
            { color: "#3ea1fe" },
            { color: "#98dcff" },
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 15,
        searchRange: 20,     // 可按需要修改
        minDistance: 100,    // 防止重复识别的最小距离
        step: 6,             // 每次扫描的像素步长
    },
    {  // 这个颜色跟其他花颜色太近了 放到最后
        baseColor: "#de2019",
        colorOffsets: [
            { color: "#ce2021" },
            { color: "#d62829" },
            { color: "#b50808" },
            { color: "#f7493a" },
            { color: "#9c0000" },
            { color: "#ef393a" },
            { color: "#bd1010" },
            { color: "#ff655a" },
            { color: "#a40000" },
            { color: "#ef5952" },
            { color: "#c50408" }
        ],
        region: [0, regionTop, device.width, device.height - regionTop],
        threshold: 10,
        searchRange: 20,
        minDistance: 100,
        step: 8
    },
    {
        baseColor: "#1a0b08",  // 基准颜色（深红棕）
        colorOffsets: [
            { color: "#51200f" },   // 参考颜色1（深棕红）
            { color: "#43170a" },    // 参考颜色2（暗棕）
            { color: "#3e1708" },    // 参考颜色3（深棕）
            { color: "#310f05" },    // 参考颜色4（黑棕）
            { color: "#eb9814" },    // 参考颜色5（亮橙）
            { color: "#cd6107" },    // 参考颜色6（橙红）
            { color: "#f8eb44" },    // 参考颜色7（亮黄）
            { color: "#f6d234" }     // 参考颜色8（金黄）
        ],
        region: [0, regionTop, device.width, device.height - regionTop],  // 查找区域 [x, y, width, height]
        threshold: 10,                 // 颜色匹配容差（0~255）
        searchRange: 20,               // 搜索范围（可选）
        minDistance: 100,              // 最小匹配距离（可选）
        step: 5                       // 搜索步长（可选）
    },

    { //这个8秒
        baseColor: "#f6ac49",  // 基准颜色（金色）
        colorOffsets: [
            { color: "#8b9efd" },   // 参考颜色1（浅蓝色）
            { color: "#4147e7" },   // 参考颜色2（深蓝色）
            { color: "#2f30e0" },   // 参考颜色3（深蓝紫色）
            // { color: "#8ea1ff" },   // 参考颜色4（淡蓝色）
            // { color: "#bdcaff" },   // 参考颜色5（浅蓝紫色）
            // { color: "#3648f4" }    // 参考颜色6（亮蓝色）
        ],
        region: [0, regionTop, device.width, device.height - regionTop], // 查找区域 [x, y, width, height]
        threshold: 15,                 // 颜色匹配容差
        searchRange: 15,               // 搜索范围（可选）
        minDistance: 100,              // 最小匹配距离（可选）
        step: 3       // 搜索步长（可选）
    },
    {           //有点问题 需要写一个根据中心的一个范围,颜色不能放到一边
        baseColor: "#fca560",  // 基准颜色（橙粉色）
        colorOffsets: [
            { color: "#e07386" },   // 左11px，下20px（粉红色）
            { color: "#f8b2bd" },     // 右9px，上32px（浅粉色）
            { color: "#de5d79" },       // 右34px，下1px（深粉色）
            { color: "#fecbd4" },      // 右34px，下1px（深粉色）
            { color: "#f8b6c0" },      // 右34px，下1px（深粉色）
            { color: "#fec7cc" },     // 右34px，下1px（深粉色）
        ],
        region: [0, regionTop, device.width, device.height - regionTop],  // 原始搜索区域
        threshold: 13,                 // 适度降低容差
        searchRange: 20,               // 中等搜索范围
        minDistance: 100,               // 适度减小最小距离
        step: 6                     // 保持精确步长
    },
    {
        baseColor: "#eaac0b",  // 
        colorOffsets: [
            { color: "#e9b312" },   // 
            { color: "#e5a609" },     // 
            { color: "#8fa80c" },       // 
            { color: "#f6ce39" },      // 
            { color: "#e5a708" },      // 
            { color: "#f2cd36" },     // 
        ],
        region: [0, regionTop, device.width, device.height - regionTop],   // 原始搜索区域
        threshold: 13,                 // 适度降低容差
        searchRange: 20,               // 中等搜索范围
        minDistance: 100,               // 适度减小最小距离
        step: 5                     // 保持精确步长
    },
    {//问题是有一个站住它的位置了
        baseColor: "#fac7a8",  // 
        colorOffsets: [
            { color: "#f7b094" },   // 
            { color: "#ffaca5" },     // 
            { color: "#ef3914" },       // 
            { color: "#fe816b" },      // 
            { color: "#eb3011" },      // 
        ],
        region: [0, regionTop, device.width, device.height - regionTop],   // 原始搜索区域
        threshold: 10,                 // 适度降低容差
        searchRange: 20,               // 中等搜索范围
        minDistance: 100,               // 适度减小最小距离
        step: 5                     // 保持精确步长
    },
    {
        baseColor: "#ef8354",  // 
        colorOffsets: [
            { color: "#e5bfb4" },   // 
            { color: "#e0c8bc" },     // 
            { color: "#e4c2b8" },       // 
            { color: "#e8d9d2" },      // 
            { color: "#ecd8cd" },      // 
            { color: "#ebc0ba" },      // 
        ],
        region: [0, regionTop, device.width, device.height - regionTop],   // 原始搜索区域
        threshold: 13,                 // 适度降低容差
        searchRange: 20,               // 中等搜索范围
        minDistance: 100,               // 适度减小最小距离
        step: 5                    // 保持精确步长
    },

    {  //放到后面
        baseColor: "#d32141",  // 
        colorOffsets: [
            { color: "#f5aaaf" },   // 
            { color: "#ca3143" },     // 
            { color: "#d12a3c" },       // 
            { color: "#e43f50" },      // 
            { color: "#eb7784" },      // 
            { color: "#f4b8b8" },      // 
        ],
        region: [0, regionTop, device.width, device.height - regionTop],   // 原始搜索区域
        threshold: 10,                 // 适度降低容差
        searchRange: 20,               // 中等搜索范围
        minDistance: 100,               // 适度减小最小距离
        step: 5                     // 保持精确步长
    },



];
// 自动截图、查找多点匹配的颜色、绘制矩形、保存结果
const test = () => {
    let img = captureScreen();
    if (!img) {
        console.error("截图失败");
        return [];
    }

    for (let i = 0; i < searchConfigs.length; i++) {
        var startTime = Date.now();
        var points = processConfig(img, searchConfigs[i]);
        var endTime = Date.now();
        var cost = endTime - startTime; // 毫秒
        if (points && points.length >= 3) {
            console.log(`配置 ${searchConfigs[i].baseColor} 找到匹配点，共 ${points.length} 个:`);
            let findClosestPoint = findClosestPoints(points);
            let exclude = excludeClosestPair(points);
            points.forEach(p => {
                console.log(`x=${p.x}, y=${p.y}`);
            });
            console.log('配置 ' + searchConfigs[i].baseColor + ' 耗时: ' + cost + ' ms');
            const [p1, p2] = findClosestPoint.pair;
            const from = exclude[0]; // 或你可以自定义选择哪个点滑动起始

            if (from && p1) {
                // wangyou.swipeScreen(from.x, from.y, p1.x, p1.y);
                // sleep(8000);
            }


        }

    }

    console.log("没有找到匹配点");
    img.recycle();
    return [];
};


// 优化后的多点颜色匹配判断
function isMultiColorsMatch(img, baseColor, colorOffsets, x, y, threshold, searchRange) {
    const width = img.getWidth();
    const height = img.getHeight();

    // ✅ 先判断主点是否越界
    if (x < 0 || x >= width || y < 0 || y >= height) return false;

    // ✅ 主颜色匹配
    if (!isColorMatch(images.pixel(img, x, y), baseColor, threshold)) return false;

    for (let offset of colorOffsets) {
        let found = false;
        let startX = Math.max(0, x - searchRange);
        let endX = Math.min(width - 1, x + searchRange);     // ✅ 减1
        let startY = Math.max(0, y - searchRange);
        let endY = Math.min(height - 1, y + searchRange);    // ✅ 减1

        for (let px = startX; px <= endX && !found; px++) {
            for (let py = startY; py <= endY && !found; py++) {
                let c = images.pixel(img, px, py);
                if (isColorMatch(c, offset.color, threshold)) {
                    found = true;
                }
            }
        }

        if (!found) return false;
    }

    return true;
}

// RGB差值判断
function isColorMatch(c1, c2, threshold) {
    let r1 = (c1 >> 16) & 0xff,
        g1 = (c1 >> 8) & 0xff,
        b1 = c1 & 0xff;
    let r2 = parseInt(c2.substr(1, 2), 16),
        g2 = parseInt(c2.substr(3, 2), 16),
        b2 = parseInt(c2.substr(5, 2), 16);
    return Math.abs(r1 - r2) <= threshold &&
        Math.abs(g1 - g2) <= threshold &&
        Math.abs(b1 - b2) <= threshold;
}

function findAllMultiColorsByScan(img, baseColor, colorOffsets, options) {
    options = options || {};
    var region = options.region || [0, 0, img.getWidth(), img.getHeight()];
    var threshold = typeof options.threshold === 'number' ? options.threshold : 26;
    var searchRange = typeof options.searchRange === 'number' ? options.searchRange : 20;
    var minDistance = typeof options.minDistance === 'number' ? options.minDistance : 40;
    var step = typeof options.step === 'number' ? options.step : 6;
    var maxResults = typeof options.maxCount === 'number' ? options.maxCount : 0;

    var startX = region[0],
        startY = region[1],
        regionWidth = region[2],
        regionHeight = region[3];

    var endX = Math.min(startX + regionWidth, img.getWidth());
    var endY = Math.min(startY + regionHeight, img.getHeight());

    var points = [];

    for (var x = startX; x < endX; x += step) {
        for (var y = startY; y < endY; y += step) {
            if (isMultiColorsMatch(img, baseColor, colorOffsets, x, y, threshold, searchRange)) {
                var isFar = true;
                for (var i = 0; i < points.length; i++) {
                    var p = points[i];
                    // 先用曼哈顿距离粗筛
                    if (Math.abs(p.x - x) < minDistance && Math.abs(p.y - y) < minDistance) {
                        var dist = Math.sqrt(Math.pow(p.x - x, 2) + Math.pow(p.y - y, 2));
                        if (dist < minDistance) {
                            isFar = false;
                            break;
                        }
                    }
                }
                if (isFar) {
                    points.push({ x: x, y: y });
                    if (maxResults > 0 && points.length >= maxResults) {
                        return points;
                    }
                    // 跳过y方向的扫描，加速
                    y += minDistance - step;
                }
            }
        }
    }

    return points;
}



// 计算两点间欧氏距离
function distance(p1, p2) {
    let dx = p1.x - p2.x;
    let dy = p1.y - p2.y;
    return Math.sqrt(dx * dx + dy * dy);
}

// 找出数组中距离最近的两点
function findClosestPoints(points) {
    if (points.length < 2) return null;

    let minDist = Infinity;
    let closestPair = [points[0], points[1]];

    for (let i = 0; i < points.length - 1; i++) {
        for (let j = i + 1; j < points.length; j++) {
            let dist = distance(points[i], points[j]);
            if (dist < minDist) {
                minDist = dist;
                closestPair = [points[i], points[j]];
            }
        }
    }

    return { pair: closestPair, distance: minDist };
}

// 过滤掉距离最近的两个点，返回剩余点
function excludeClosestPair(points) {
    const closest = findClosestPoints(points);
    if (!closest) return points; // 少于2个点，直接返回原数组

    const [p1, p2] = closest.pair;

    // 过滤时用一个Set存坐标字符串，避免误删重复点
    const excludeSet = new Set([`${p1.x},${p1.y}`, `${p2.x},${p2.y}`]);

    return points.filter(p => !excludeSet.has(`${p.x},${p.y}`));
}

function processConfig(img, config) {
    let points = findAllMultiColorsByScan(img, config.baseColor, config.colorOffsets, {
        region: config.region,
        threshold: config.threshold,
        searchRange: config.searchRange,
        minDistance: config.minDistance,
        step: config.step,
    });
    return points;
}

let 广告循环次数;
//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
const adHandle = () => {
    var 广告模块识别结果;
    var 广告模块yoloX识别结果;
    // 屏幕截图对象 - 复用以减少截图次数
    var currentScreen;
    let start = Date.now();
    for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
        let 脚本运行条件 = wangyou.checkExitConditions();
        if (脚本运行条件 == "时间到") {
            return;
        } else if (脚本运行条件 == "配置更新") {
            return;
        }
        if (root.isInApp(APP_PACKAGE_NAME)) {
            wangyou.log("进入广告模块正在处理");

            // 只截图一次，用于多次识别
            currentScreen = captureScreen();
            if (start - Date.now() > 3 * 60 * 1000) {
                wangyou.log("广告过不去");
                utils.submitScreenshots(currentScreen, "广告过不去");
                wangyou.exitApp();
                sleep(2000);
                wangyou.launchPackage(2000);
                sleep(7000);
            }
            root.installApkFile(APP_PACKAGE_NAME);
            广告模块yoloX识别结果 = wangyou.yoloX(currentScreen);
            sleep(100);
            广告模块识别结果 = wangyou.ppocr(null, currentScreen);
            //广告授权流程
            let 广告授权 = wangyou.checkTextsInArea(
                [
                    {
                        text: "权限申请",
                        region: [0, device.height * 0.3, device.width, device.height * 0.5],
                    },
                    {
                        text: "拒绝",
                        region: [0, device.height * 0.3, device.width, device.height * 0.7],
                    },
                    {
                        text: "同意去开启",
                        region: [0, device.height * 0.3, device.width, device.height * 0.7],
                    },
                ],
                广告模块识别结果
            );
            if (广告授权.success) {
                wangyou.log("关闭个性化广告权限");
                let 拒绝按钮位置 = 广告授权.region.find((item) =>
                    item.text.includes("拒绝")
                ).center;
                wangyou.click(拒绝按钮位置[0], 拒绝按钮位置[1]);
                sleep(1000);
            } else {
                //判断是否还处在广告内,根据当前app修改
                // var 判断是否在主界面 = checkTextsInArea([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
                // var 判断是否在任务界面 = findWordInRegion("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
                // var 判断是否在任务界面倒计时 = checkTextsInArea([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
                // var 判断是否在提现界面 = checkTextsInArea([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 广告模块识别结果);
                //判断是否还处在广告内,根据当前app修改
                if (!root.isInAdPage(null, adExactActivities)) {
                    wangyou.log("广告模块调用结束");
                    sleep(500);
                    return;
                } else {
                    if (下载弹窗(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (
                        再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)
                    ) {
                        sleep(500);
                    } else if (领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (确认(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (我要免看本次广告(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去玩小游戏(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (打开APP(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去看短剧(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (
                        再看一个继续领取(广告模块识别结果, 广告模块yoloX识别结果)
                    ) {
                        sleep(500);
                    } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (立即前往(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (允许(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (
                        去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)
                    ) {
                        sleep(500);
                    } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else {
                        广告退出(广告模块识别结果, 广告模块yoloX识别结果);
                    }
                    sleep(500);
                }
            }
        } else {
            wangyou.log("当前广告未在指定APP界面内,切换回APP");
            sleep(500);
            wangyou.launchPackage(5);
            sleep(500);
        }
    }
    wangyou.log("广告模块循环结束");
};
const 去玩小游戏 = (inputton, yoloinputton) => {
    var 去玩小游戏 = wangyou.findWordInRegion(
        "去玩小游戏",
        inputton,
        0,
        device.height * 0.7,
        device.width,
        device.height,
        true
    );
    if (去玩小游戏) {
        wangyou.click(去玩小游戏.x, 去玩小游戏.y);
        wangyou.log("点击去玩小游戏");
        sleep(16 * 1000)
        return true;
    }
};
const 允许 = (inputton, yoloinputton) => {
    var 允许 = wangyou.findWordInRegion(
        "允许",
        inputton,
        0,
        device.height * 0.7,
        device.width,
        device.height,
        true
    );
    if (允许) {
        wangyou.click(允许.x, 允许.y);
        sleep(500);
        wangyou.log("点击允许");
        return true;
    }
};
const 我要免看本次广告 = (inputton, yoloinputton) => {
    let 我要免看本次广告 = wangyou.findWordInRegion(
        "我要免看本次广告",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height,
        true
    );
    if (我要免看本次广告) {
        wangyou.click(我要免看本次广告.x, 我要免看本次广告.y);
        sleep(11 * 1000);
        wangyou.log("点击我要免看本次广告");
        return true;
    }

}
const 去看短剧 = (inputton, yoloinputton) => {
    let 去看短剧 = wangyou.findWordInRegion(
        "去看短剧",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height,
        true
    );
    if (去看短剧) {
        wangyou.click(去看短剧.x, 去看短剧.y);
        sleep(16 * 1000);
        wangyou.log("点击去看短剧");
        return true;
    }

}
const 确认 = (inputton, yoloinputton) => {
    var 确认 = wangyou.findWordInRegion(
        "确认",
        inputton,
        0,
        device.height * 0.3,
        device.width,
        device.height * 0.7,
        true
    );
    if (确认) {
        wangyou.click(确认.x, 确认.y);
        sleep(500);
        wangyou.log("点击确认");
        return true;
    }
};
const 下载弹窗 = (inputton, yoloinputton) => {
    var 下载弹窗页面 = wangyou.checkTextsInArea(
        [
            {
                text: "出于安全考虑",
                region: [0, device.height * 0.4, device.width, device.height * 0.6],
            },
            {
                text: "取消",
                region: [0, device.height * 0.4, device.width, device.height * 0.6],
            },
        ],
        inputton
    );
    if (下载弹窗页面.success) {
        wangyou.log("出现安装弹窗");
        var 下载弹窗按钮 = 下载弹窗页面.region.find((item) =>
            item.text.includes("取消")
        ).center;
        wangyou.click(下载弹窗按钮[0], 下载弹窗按钮[1]);
        sleep(500);
        return true;
    }
};
const 再看一个获取更多奖励 = (inputton, yoloinputton) => {
    var 再看一个获取更多奖励按钮 = wangyou.findWordInRegion(
        "再看一个获取更多奖励",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height * 0.9
    );
    if (再看一个获取更多奖励按钮) {
        wangyou.click(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
        sleep(500);
        wangyou.log("再看一个获取更多奖励");
        return true;
    }
};

const 领取奖励 = (inputton, yoloinputton) => {
    // 查找 "领取奖励" 和 "坚持退出"
    var 领取奖励 = wangyou.findWordInRegion(
        "领取奖励",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height * 0.9
    );
    var 坚持退出 = wangyou.findWordInRegion(
        "坚持退出",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height * 0.9
    );

    // 查找符合 "最高...金币" 的文本
    var 金币 = wangyou.findWordInRegion(
        /\d+/,
        inputton,
        0,
        device.height * 0.4,
        device.width,
        device.height * 0.6
    );

    // 如果找到了金币，并且金币.text 是有效数字
    const 金币数量 = 金币 && !isNaN(金币.text) ? parseInt(金币.text) : 0;

    // 判断是否满足条件（金币大于等于1000）
    if (领取奖励 && 金币数量 >= 1000) {
        wangyou.log(`金币:${金币数量}，即将领取奖励`);
        wangyou.click(领取奖励.x, 领取奖励.y); // 点击领取奖励按钮
        sleep(500);
        wangyou.log("领取奖励成功");
        return true;
    } else if (坚持退出 && 领取奖励) {
        // 如果没找到领取奖励，或者金币数不大于1000，点击坚持退出按钮
        wangyou.log("未满足金币条件，点击坚持退出");
        wangyou.click(坚持退出.x, 坚持退出.y);
        sleep(500);
        return true;
    }

    // 如果都不满足条件，返回 false
    return false;
};

const 我要直接拿奖励 = (inputton, yoloinputton) => {
    var 我要直接拿奖励按钮 = wangyou.findWordInRegion(
        "我要直接",
        inputton,
        0,
        device.height * 0.5,
        device.width,
        device.height * 0.8
    );
    if (我要直接拿奖励按钮) {
        if (yoloinputton) {
            let 判断X位置 = wangyou.过滤yolo(
                "X",
                yoloinputton,
                我要直接拿奖励按钮.x - 241,
                我要直接拿奖励按钮.y + 400,
                我要直接拿奖励按钮.x,
                我要直接拿奖励按钮.y + 500
            );
            if (判断X位置) {
                wangyou.log("关闭直接拿奖励");
                wangyou.click(判断X位置.x, 判断X位置.y);
                广告循环次数 = 0;
                return true;
            }
        }
        var 检测时间 = wangyou.findWordInRegion(
            "自动放弃",
            inputton,
            我要直接拿奖励按钮.x - 241,
            我要直接拿奖励按钮.y,
            我要直接拿奖励按钮.x + 400,
            我要直接拿奖励按钮.y + 300
        );
        if (检测时间) {
            if (检测时间.text.match(/\d+/g)) {
                sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000);
                广告循环次数 = 0;
                return true;
            } else {
                广告循环次数 = 0;
                return true;
            }
        } else {
            let 右上角跳过 = 跳过(inputton, yoloinputton);
            if (右上角跳过) {
                let 离开时间 = 读秒(
                    inputton,
                    0,
                    右上角跳过.y - 40,
                    device.width,
                    右上角跳过.y + 40
                );
                if (离开时间) {
                    wangyou.log("我要直接拿奖励");
                    wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    广告循环次数 = 0;
                    sleep(3000);
                    关闭快应用广告(离开时间 * 1000 + 2000);
                    return true;
                } else {
                    wangyou.log("我要直接拿奖励");
                    wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    广告循环次数 = 0;
                    sleep(3000);
                    关闭快应用广告(5000);
                    return true;
                }
            } else {
                wangyou.log("我要直接拿奖励");
                wangyou.click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                广告循环次数 = 0;
                sleep(3000);
                关闭快应用广告(5000);
                return true;
            }
        }
    }
    return null;
};

const 跳过最左边是否有数字 = (inputton, yoloinputton) => {
    let 判断跳过的坐标 = wangyou.findWordInRegion(
        "跳过",
        inputton,
        0,
        0,
        device.width,
        device.height * 0.2
    );
    if (判断跳过的坐标) {
        let validItems = inputton.filter(
            (item) =>
                item.center[0] > 0 &&
                item.center[0] < 150 &&
                item.center[1] > 判断跳过的坐标.y - 80 &&
                item.center[1] < 判断跳过的坐标.y + 80
        );
        if (validItems.length === 0) {
            return "null";
        }
        return validItems[0].text;
    }
    return "null";
};
const 跳过 = (inputton, yoloinputton) => {
    var 跳过位置 = wangyou.findWordInRegion(
        "跳过",
        inputton,
        0,
        0,
        device.width,
        device.height * 0.5
    );
    if (跳过位置) {
        if (跳过位置.y > device.height * 0.1) {
            wangyou.click(跳过位置.x, 跳过位置.y);
            sleep(800);
            return false;
        } else if (跳过位置.y < device.height * 0.2) {
            return 跳过位置;
        }
        return false;
    } else {
        return false;
    }
};

const 读秒 = function (inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    let 时间位置 = wangyou.findWordInRegion(
        "秒",
        inputton,
        XTOP,
        YTOP,
        XBOTTOM,
        YBOTTOM
    );
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = wangyou.findWordInRegion(
            "S",
            inputton,
            XTOP,
            YTOP,
            XBOTTOM,
            YBOTTOM
        );
        if (S) {
            if (S.text.match(/\d+/g)) {
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = wangyou.findWordInRegion(
                "s",
                inputton,
                XTOP,
                YTOP,
                XBOTTOM,
                YBOTTOM
            );
            if (s) {
                if (s.text.match(/\d+/g)) {
                    return Number(s.text.match(/\d+/g)[0]);
                }
            }
        }
    }
    return 0;
};

//处理快应用广告,(需要改动,打开APP()功能换成自己的)
const 关闭快应用广告 = function (自定义延迟time) {
    let 机器型号 = device.brand.toUpperCase();
    if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
        wangyou.menu();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            // 只截图一次，避免重复截图
            currentScreen = captureScreen();
            let 机器型号垃圾桶 = wangyou.全屏识别指定yoloTrash(currentScreen);
            let 机型型号垃圾桶位置 = wangyou.过滤yolo(
                "trash",
                机器型号垃圾桶,
                0,
                device.height * 0.7,
                device.width,
                device.height
            );
            if (机型型号垃圾桶位置) {
                sleep(1000);
                wangyou.log("找到系统功能界面");
                sleep(自定义延迟time);
                wangyou.log("返回到APP");
                wangyou.launchPackage(1000);
                sleep(1000);
                wangyou.back();
                break;
            } else {
                wangyou.log("尝试关闭快应用广告");
                wangyou.menu();
                sleep(3000);
            }
        }
    } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
        wangyou.menu();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机型型号X = wangyou.yolofind(
                "2",
                ["X"],
                [0, device.height * 0.83, device.width, device.height],
                {
                    prob: 0.3,
                    Nms: 0.45,
                    size: 960,
                }
            );
            let 机器型号X位置 = wangyou.过滤yolo(
                "X",
                机型型号X,
                0,
                device.height * 0.83,
                device.width,
                device.height
            );
            if (机器型号X位置) {
                sleep(1000);
                wangyou.log("找到系统功能界面");
                sleep(自定义延迟time);
                wangyou.log("返回到APP");
                wangyou.launchPackage(1000);
                sleep(1000);
                wangyou.back();
                break;
            } else {
                wangyou.log("尝试关闭快应用广告");
                wangyou.menu();
                sleep(3000);
            }
        }
    } else {
        wangyou.menu();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机器型号OCR = wangyou.ppocr(null, currentScreen);
            let 查找清除按钮 = wangyou.findWordInRegion(
                "清除",
                机器型号OCR,
                0,
                device.height * 0.7,
                device.width,
                device.height,
                true
            );
            if (查找清除按钮) {
                sleep(1000);
                wangyou.log("找到系统功能界面");
                sleep(自定义延迟time);
                wangyou.log("返回到APP");
                wangyou.launchPackage(1000);
                sleep(1000);
                wangyou.back();
                break;
            } else {
                wangyou.log("尝试关闭快应用广告");
                wangyou.menu();
                sleep(3000);
            }
        }
    }
};

const 抓住奖励机会 = (inputton, yoloinputton) => {
    var 抓住奖励机会按钮 = wangyou.checkTextsInArea(
        [
            {
                text: "抓住奖励机会",
                region: [0, device.height / 2, device.width, device.height],
            },
            {
                text: "放弃奖励离开",
                region: [0, device.height / 2, device.width, device.height],
            },
        ],
        inputton
    );
    if (抓住奖励机会按钮.success) {
        广告循环次数 = 0;
        wangyou.log("抓住奖励机会");
        let 按钮位置 = 抓住奖励机会按钮.region.find((item) =>
            item.text.includes("抓住奖励机会")
        ).center;
        wangyou.click(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
    return false;
};
const 放弃福利 = (inputton, yoloinputton) => {
    var 放弃福利按钮位置 = wangyou.findWordInRegion(
        "放弃福",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (放弃福利按钮位置) {
        广告循环次数 = 0;
        wangyou.log("放弃福利");
        wangyou.click(放弃福利按钮位置.x, 放弃福利按钮位置.y);
        sleep(1000);
        return true;
    }
    return false;
};

const 打开APP = (inputton, yoloinputton) => {
    var 点击打开APP = wangyou.findWordInRegion(
        "打开App体验15秒",
        inputton,
        0,
        0,
        device.width,
        device.height * 0.3
    );
    var 关闭广告 = wangyou.findWordInRegion(
        "关闭广告",
        inputton,
        0,
        0,
        device.width,
        device.height
    );
    let 右下上角X = wangyou.过滤yolo(
        "X",
        yoloinputton,
        0,
        0,
        device.width,
        device.height * 0.2
    );
    if (点击打开APP && 关闭广告) {
        广告循环次数 = 0;
        wangyou.log("点击打开APP");
        wangyou.click(关闭广告.x, 关闭广告.y);
        sleep(1000);
        return true;
    } else if (点击打开APP) {
        广告循环次数 = 0;
        sleep(15000);
        wangyou.click(右下上角X.x, 右下上角X.y);
        return true;
    }
    return false;
};

const 去领取奖励 = (inputton, yoloinputton) => {
    var 去领取奖励广告 = wangyou.checkTextsInArea(
        [
            {
                text: "去领取奖励",
                region: [0, device.height / 2, device.width, device.height],
            },
            {
                text: "坚持退出",
                region: [0, device.height / 2, device.width, device.height],
            },
        ],
        inputton
    );
    if (去领取奖励广告.success) {
        wangyou.log("去领取奖励");
        let 按钮位置 = 去领取奖励广告.region.find((item) =>
            item.text.includes("去领取奖励")
        ).center;
        广告循环次数 = 0;
        wangyou.click(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
    return false;
};
const 继续观看 = (inputton, yoloinputton) => {
    var 继续观看按钮位置 = wangyou.findWordInRegion(
        "继续观看",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9,
        true
    );
    if (继续观看按钮位置) {
        let 右下角X = wangyou.过滤yolo(
            "X",
            yoloinputton,
            device.width * 0.7,
            device.height * 0.6,
            device.width,
            device.height * 0.9
        );
        if (右下角X) {
            wangyou.log("关闭底部弹窗");
            wangyou.click(右下角X.x, 右下角X.y);
            sleep(1000);
            return true;
        } else {
            wangyou.log("继续观看");
            广告循环次数 = 0;
            wangyou.click(继续观看按钮位置.x, 继续观看按钮位置.y);
            sleep(1000);
            return true;
        }
    }
    return false;
};
const 再看一个继续领取 = (inputton, yoloinputton) => {
    var 继续观看按钮位置 = wangyou.findWordInRegion(
        "再看一个继续领取",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9,
        true
    );
    if (继续观看按钮位置) {
        let 右下角X = wangyou.过滤yolo(
            "X",
            yoloinputton,
            device.width * 0.7,
            device.height * 0.6,
            device.width,
            device.height * 0.9
        );
        if (右下角X) {
            wangyou.log("关闭底部弹窗");
            wangyou.click(右下角X.x, 右下角X.y);
            sleep(1000);
            return true;
        } else {
            wangyou.log("再看一个继续领取");
            广告循环次数 = 0;
            wangyou.click(继续观看按钮位置.x, 继续观看按钮位置.y);
            sleep(1000);
            return true;
        }
    }
    return false;
};
const 返回继续体验 = (inputton, yoloinputton) => {
    var 返回继续体验广告 = wangyou.findWordInRegion(
        "返回继续体验",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (返回继续体验广告) {
        let 右上角跳过 = 跳过(inputton, yoloinputton);
        if (右上角跳过) {
            let 离开时间 = 读秒(
                inputton,
                0,
                右上角跳过.y - 40,
                device.width,
                右上角跳过.y + 40
            );
            if (离开时间) {
                wangyou.log("返回继续体验");
                wangyou.click(返回继续体验广告.x, 返回继续体验广告.y);
                广告循环次数 = 0;
                sleep(5000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                wangyou.log("强制跳过广告");
                wangyou.click(右上角跳过.x, 右上角跳过.y);
                广告循环次数 = 0;
                sleep(5000);
                return true;
            }
        }
        return false;
    }
    return false;
};
const 进入微信程序 = (inputton, yoloinputton) => {
    var 进入微信程序广告 = wangyou.findWordInRegion(
        "进入微信小",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (进入微信程序广告) {
        wangyou.log("进入微信小程序试玩");
        let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
        if (离开时间) {
            wangyou.click(进入微信程序广告.x, 进入微信程序广告.y);
            广告循环次数 = 0;
            sleep(2000);
            关闭快应用广告(离开时间 * 1000 + 2000);
            return true;
        } else {
            return false;
        }
    }
    return false;
};

const 去下载拿奖励 = (inputton, yoloinputton) => {
    let 去下载按钮 = wangyou.findWordInRegion(
        "去下载拿奖励",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (去下载按钮) {
        let 广告关闭按钮 = wangyou.findWordInRegion(
            "关闭广告",
            inputton,
            0,
            device.height / 2,
            device.width,
            device.height * 0.9
        );
        if (广告关闭按钮) {
            wangyou.log("放弃下载");
            wangyou.click(广告关闭按钮.x, 广告关闭按钮.y);
            sleep(1000);
            return true;
        } else {
            wangyou.log("去下载拿奖励");
            wangyou.click(去下载按钮.x, 去下载按钮.y);
            sleep(1000);
            关闭快应用广告(2000);
            return true;
        }
    }
    return false;
};
//
const 去看下载领取奖励 = (inputton, yoloinputton) => {
    var 去看下载领取奖励按钮;
    去看下载领取奖励按钮 = wangyou.checkTextsInArea(
        [
            {
                text: "去看",
                region: [0, 0, device.width, device.height * 0.2],
            },
            { text: "下载可", region: [0, 0, device.width, device.height * 0.2] },
            {
                text: "秒",
                region: [0, 0, device.width, device.height * 0.2],
            },
        ],
        inputton
    );
    if (去看下载领取奖励按钮.success) {
        广告循环次数 = 0;
        wangyou.log("等待自动放弃");
        return true;
    }
    return false;
};

const 查看广告详情 = (inputton, yoloinputton) => {
    var 进入查询广告 = wangyou.findWordInRegion(
        "查看广告详情",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (进入查询广告) {
        wangyou.log("查看广告详情");
        wangyou.click(进入查询广告.x, 进入查询广告.y);
        广告循环次数 = 0;
        sleep(2000);
        关闭快应用广告(2000); //  关闭快应用广告，等待2秒
        return true;
    }
    return false;
};
//
const 立即前往 = (inputton, yoloinputton) => {
    var 立即前往广告 = wangyou.findWordInRegion(
        "立即前往",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (立即前往广告) {
        wangyou.log("立即前往");
        wangyou.click(立即前往广告.x, 立即前往广告.y);
        广告循环次数 = 0;
        sleep(2000);
        关闭快应用广告(10000);
        return true;
    }
    return false;
};

//
const 留下看看 = (inputton, yoloinputton) => {
    var 留下看看按钮位置 = wangyou.findWordInRegion(
        "留下看看",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (留下看看按钮位置) {
        广告循环次数 = 0;
        wangyou.log("留下看看");
        wangyou.click(留下看看按钮位置.x, 留下看看按钮位置.y);
        sleep(3000);
        return true;
    }
    return false;
};
//
const 残忍离开 = (inputton, yoloinputton) => {
    var 残忍离开按钮位置 = wangyou.findWordInRegion(
        "残忍离开",
        inputton,
        0,
        device.height / 2,
        device.width,
        device.height * 0.9
    );
    if (残忍离开按钮位置) {
        广告循环次数 = 0;
        wangyou.log("残忍离开");
        wangyou.click(残忍离开按钮位置.x, 残忍离开按钮位置.y);
        sleep(1000);
        return true;
    }
    return false;
};

const 正在逛街 = (inputton, yoloinputton) => {
    var 查找逛街位置标签;
    查找逛街位置标签 = wangyou.findWordInRegion(
        "再逛",
        inputton,
        0,
        0,
        device.width,
        device.height * 0.1
    );
    if (查找逛街位置标签) {
        广告循环次数 = 0;
        var 是否有弹窗 = wangyou.过滤yolo(
            "X",
            yoloinputton,
            0,
            device.height * 0.5,
            device.width,
            device.height * 0.9
        );
        if (是否有弹窗) {
            wangyou.log("关闭逛街弹窗");
            wangyou.click(是否有弹窗.x, 是否有弹窗.y);
            sleep(1000);
            return true;
        } else {
            wangyou.log("正在广告逛街");
            wangyou.swipeScreen(random(344, 711), 1700, random(343, 648), 466);
            sleep(5000);
            return true;
        }
    }
    return false;
};

//广告子功能
//寻找跳过和X
const 广告退出 = (inputton, yoloinputton) => {
    var 跳过位置 = 跳过(inputton, yoloinputton);
    if (跳过位置) {
        var 读取计时 = 读秒(
            inputton,
            0,
            跳过位置.y - 40,
            device.width,
            跳过位置.y + 40
        );
        var 读取计时左 = 读秒(
            inputton,
            device.width * 0.06,
            device.height * 0.09,
            device.width * 0.37,
            device.height * 0.26
        );
        if (读取计时 || 读取计时左) {
            if (yoloinputton) {
                let 右下角是否有X = wangyou.过滤yolo(
                    "X",
                    yoloinputton,
                    device.width * 0.7,
                    device.height * 0.6,
                    device.width,
                    device.height * 0.9
                );
                if (右下角是否有X) {
                    wangyou.log("关闭广告中右下角退出按钮");
                    wangyou.click(右下角是否有X.x, 右下角是否有X.y);
                    sleep(1000);
                }
            } else {
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    wangyou.log("去体验可领取奖励");
                    wangyou.click(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    wangyou.back();
                    关闭快应用广告(20000);
                } else if (是否需要点击) {
                    wangyou.log("点击广告可领取奖励");
                    wangyou.click(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    wangyou.back();
                    关闭快应用广告(5000);
                } else {
                    wangyou.log("广告播放中等待关闭");
                    sleep(500);
                }
            }
        } else {
            var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
            wangyou.log("左上计时:" + 判断右边数字);
            if (判断右边数字.match(/\d+/g)) {
                if (yoloinputton) {
                    let 右下角是否有X = wangyou.过滤yolo(
                        "X",
                        yoloinputton,
                        device.width * 0.7,
                        device.height * 0.6,
                        device.width,
                        device.height * 0.9
                    );
                    if (右下角是否有X) {
                        wangyou.log("关闭广告中右下角弹弹窗");
                        wangyou.click(右下角是否有X.x, 右下角是否有X.y);
                        sleep(判断右边数字.match(/\d+/g)[0] * 1000);
                    }
                } else {
                    wangyou.log("广告播放中继续等待");
                    sleep(500);
                }
            } else {
                let 右下角是否有X = wangyou.过滤yolo(
                    "X",
                    yoloinputton,
                    device.width * 0.7,
                    device.height * 0.6,
                    device.width,
                    device.height * 0.9
                );
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    wangyou.log("去体验可领取奖励");
                    wangyou.click(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    wangyou.back();
                    关闭快应用广告(20000);
                } else if (是否需要点击) {
                    wangyou.log("点击广告可领取奖励");
                    wangyou.click(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    wangyou.back();
                    关闭快应用广告(5000);
                } else if (右下角是否有X) {
                    wangyou.log("发现右下角弹窗");
                    wangyou.click(右下角是否有X.x, 右下角是否有X.y);
                    sleep(3000);
                } else {
                    wangyou.log("跳过广告");
                    wangyou.click(跳过位置.region - 20, 跳过位置.y);
                    sleep(2000);
                    if (root.isInAdPage(null, adExactActivities)) {
                        wangyou.back();
                    }
                }
            }
        }
    } else {
        var 右上X位置 = 右上角X(inputton, yoloinputton);
        if (右上X位置) {
            var 读取时间 = 读秒(
                inputton,
                0,
                右上X位置.y - 40,
                device.width,
                右上X位置.y + 40
            );
            if (读取时间) {
                wangyou.log("广告播放中等待关闭");
                sleep(500);
            } else {
                let 界面判断 = wangyou.findWordInRegion(
                    "开宝箱得金币",
                    inputton,
                    0,
                    device.height * 0.8,
                    device.width,
                    device.height
                );
                let 界面倒计时 = wangyou.checkTextsInArea(
                    [
                        {
                            text: "时",
                            region: [0, device.height * 0.8, device.width, device.height],
                        },
                        {
                            text: "分",
                            region: [0, device.height * 0.8, device.width, device.height],
                        },
                        {
                            text: "秒",
                            region: [0, device.height * 0.8, device.width, device.height],
                        },
                    ],
                    inputton
                );
                if (界面判断 || 界面倒计时.success) {
                    wangyou.log("当前不在广告界面");
                } else {
                    wangyou.log("关闭广告");
                    wangyou.click(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                    if (root.isInAdPage(null, adExactActivities)) {
                        wangyou.back();
                    }
                }
            }
        } else {
            sleep(2000);
            wangyou.back();
        }
    }
};

const 点击广告可领取 = (inputton, yoloinputton) => {
    let 点击广告可领取位置 = wangyou.findWordInRegion(
        "点击广告可领取",
        inputton,
        0,
        0,
        device.width,
        device.height * 0.1
    );
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
    return false;
};

const 体验可领取奖励 = (inputton, yoloinputton) => {
    let 体验可领取奖励位置 = wangyou.checkTextsInArea(
        [
            {
                text: "体验",
                region: [0, 0, device.width, device.height * 0.1],
            },
            { text: "可", region: [0, 0, device.width, device.height * 0.1] },
        ],
        inputton
    );
    if (体验可领取奖励位置.success) {
        return 体验可领取奖励位置;
    }
    return false;
};

const 右上角X = (inputton, yoloinputton) => {
    if (yoloinputton) {
        var 右上X位置 = wangyou.过滤yolo(
            "X",
            yoloinputton,
            device.width * 0.6,
            0,
            device.width,
            device.height * 0.1
        );
        var 右上X位置1 = wangyou.过滤yolo(
            "X",
            yoloinputton,
            0,
            device.height * 0.1,
            device.width,
            device.height * 0.4
        );
        if (右上X位置) {
            return 右上X位置;
        } else if (右上X位置1) {
            wangyou.log(`点击桌面X`)
            wangyou.click(右上X位置1.x, 右上X位置1.y);
            return false;
        } else {
            return false;
        }
    }
    return false;
};

module.exports = main;