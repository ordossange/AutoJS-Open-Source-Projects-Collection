/**
 * ============================================================
 * YOLO 验证码识别模块
 * ------------------------------------------------------------
 * 自动检测设备是否支持 YOLO 识别（是否有 YOLO 插件/模型），
 * 如果有则自动识别验证码并点击，如果没有则暂停等待用户手动操作。
 *
 * 支持两种 YOLO 方式：
 *   1. AutoJS6 内置 YOLO（com.stardust.autojs.onnx.YoloV8Predictor）
 *   2. YOLO 插件（com.circlefork.yolo）—— 参考"小社脚本"实现
 *
 * 使用方式：
 *   const yolo = require('./yolo-util.js');
 *   if (yolo.isAvailable()) {
 *       yolo.init();
 *       let result = yolo.detect(screenshot);
 *       yolo.clickResults(result);
 *   } else {
 *       // 等待用户手动操作
 *       yolo.waitForUser('请手动完成验证码验证');
 *   }
 * ============================================================
 */

const _logger = require('../core/logger.js');
const _log = _logger.tag('YOLO');

/** 内存缓存，避免重复初始化 */
let _yoloInstance = null;
let _initialized = false;
let _initAttempted = false;

/** YOLO 插件包名 */
const YOLO_PLUGIN_NAME = 'com.circlefork.yolo';
/** 模型文件名（不含路径） */
const MODEL_NAME = 'yzm';
/** 模型路径相对于项目根目录 */
const MODEL_SUBDIR = '/yolov11/model';

/**
 * 检查当前设备是否支持 YOLO 识别
 *
 * 检查顺序：
 *   1. AutoJS6 内置 YOLO 支持（类 YoloV8Predictor 是否存在）
 *   2. YOLO 插件是否已安装
 *   3. 模型文件是否存在
 *
 * @returns {boolean} 是否可用
 */
function isAvailable() {
    if (_initialized) { return true; }
    if (_initAttempted) { return false; }

    // 检查 AutoJS6 内置 YOLO 支持
    try {
        importClass(com.stardust.autojs.onnx.YoloV8Predictor);
        _log.info('检测到 AutoJS6 内置 YOLO 支持');
        return true;
    } catch (e) {
        _log.debug('未检测到 AutoJS6 内置 YOLO: ' + e.message);
    }

    // 检查 YOLO 插件是否安装
    try {
        let plugin = plugins.load(YOLO_PLUGIN_NAME);
        if (plugin) {
            _log.info('检测到 YOLO 插件');
            return true;
        }
    } catch (e) {
        _log.debug('未检测到 YOLO 插件: ' + e.message);
    }

    // 检查模型文件是否存在
    let modelPath = files.cwd() + MODEL_SUBDIR;
    if (files.exists(modelPath + '/' + MODEL_NAME + '.onnx')) {
        _log.info('检测到 YOLO 模型文件');
        return true;
    }

    _log.info('当前设备不支持 YOLO 识别，将使用手动操作模式');
    return false;
}

/**
 * 初始化 YOLO 识别引擎
 *
 * 优先使用 AutoJS6 内置支持，其次使用插件。
 * 初始化失败时不会抛出异常，可通过 isAvailable() 检查。
 *
 * @returns {boolean} 初始化是否成功
 */
function init() {
    if (_initialized) { return true; }
    if (_initAttempted) { return false; }

    _initAttempted = true;

    // ---------- 方式 1: AutoJS6 内置 YOLO ----------
    try {
        importClass(com.stardust.autojs.onnx.YoloV8Predictor);
        _yoloInstance = tryInitBuiltinYolo();
        if (_yoloInstance) {
            _initialized = true;
            _log.success('AutoJS6 内置 YOLO 初始化成功');
            return true;
        }
    } catch (e) {
        _log.debug('内置 YOLO 初始化失败: ' + e.message);
    }

    // ---------- 方式 2: YOLO 插件 ----------
    try {
        _yoloInstance = tryInitPluginYolo();
        if (_yoloInstance) {
            _initialized = true;
            _log.success('YOLO 插件初始化成功');
            return true;
        }
    } catch (e) {
        _log.debug('YOLO 插件初始化失败: ' + e.message);
    }

    _log.warn('YOLO 初始化失败，将使用手动操作模式');
    return false;
}

/**
 * 尝试初始化 AutoJS6 内置 YOLO
 * @returns {object|null} 识别器实例
 */
function tryInitBuiltinYolo() {
    let modelPath = files.cwd() + MODEL_SUBDIR;
    let modelFile = modelPath + '/' + MODEL_NAME + '.onnx';

    if (!files.exists(modelFile)) {
        _log.warn('内置 YOLO 模型文件不存在: ' + modelFile);
        return null;
    }

    try {
        let predictor = new YoloV8Predictor(modelFile);
        predictor.setShapeSize(320, 320);
        predictor.setConfThreshold(0.5);
        return predictor;
    } catch (e) {
        _log.warn('内置 YOLO 加载模型失败: ' + e.message);
        return null;
    }
}

/**
 * 尝试初始化 YOLO 插件
 * @returns {object|null} 插件实例
 */
function tryInitPluginYolo() {
    try {
        let Yolo = plugins.load(YOLO_PLUGIN_NAME);
        if (!Yolo) {
            _log.warn('YOLO 插件加载失败');
            return null;
        }

        let yolo = new Yolo();
        let modelPath = files.cwd() + MODEL_SUBDIR;

        // 标签列表（小米社区验证码的图标标签）
        let labels = ['面条', '牙齿', '喷漆', '戒指', '汉堡', '双串', '气球', '三星',
            '四方角', '拉力器', '垃圾桶', '纽扣', '保龄球', '吊灯', '蚂蚱', '电脑', '网球', '地雷',
            '干杯', '猫头鹰', '胭脂', '橄榄球', '熊脚印', '锤子', '磁带', '五色球', '打拳击', '拉提琴',
            '项链模特', '吉他', '柜子', '开关', '小杯', '乒乓球拍', 'BUG', '鸭子', '鼓', '钱袋', '照相',
            '方蛇', '乌龟', '车钥匙', '蜻蜓', '蜗牛', '两片叶子', '墨水', '小号', '路灯', '蛇', '双色帆',
            '工具箱', '木鱼', '铃铛', '音乐盒', '天平', '怀表', '辣椒', '鹤', '麻脑', '电机', '未知02',
            '小熊', '沙漏', '墓碑', '排球', '讲台', '汽车', '生化', '浴缸', '闹钟', '西瓜', '大树',
            '一枝花', '摩天轮', '吊钩', '别墅', '热水浴缸', '三圆', '飞机', '弓箭', '瞳孔', '创可贴',
            '蝴蝶', '圆柱', '指南针', '飞碟', '苹果', '冰淇淋', '机器人', '磁铁', '蒸汽火车', '鹰头',
            '一个铃铛', '双手提东西', '五环', '打火机', '风力发电', '派大星', '鸟嘴', '手掌', '树叶',
            '火龙', '大炮', '风车', '胡萝卜', '甜筒', '自行车', '战斗', '香烟'];

        let initialized = yolo.init(modelPath, MODEL_NAME, false, labels);
        if (!initialized) {
            _log.warn('YOLO 插件初始化失败');
            yolo.release();
            return null;
        }

        // 返回插件实例，但外部通过统一的 detect 接口调用
        return { type: 'plugin', instance: yolo };
    } catch (e) {
        _log.warn('YOLO 插件初始化异常: ' + e.message);
        return null;
    }
}

/**
 * 对截图进行 YOLO 检测
 *
 * @param {object} image 截图（AutoJS Image 对象）
 * @returns {Array<object>|null} 检测结果数组，每个元素包含:
 *   { label: string, confidence: number, centerX: number, centerY: number, x: number, y: number, width: number, height: number }
 *   检测失败返回 null
 */
function detect(image) {
    if (!_initialized || !_yoloInstance) {
        _log.warn('YOLO 未初始化，无法检测');
        return null;
    }

    try {
        if (_yoloInstance.type === 'plugin') {
            // 插件方式
            let results = _yoloInstance.instance.detect(image);
            return formatPluginResults(results);
        } else {
            // 内置 YOLO 方式
            let results = _yoloInstance.predictYolo(image.mat);
            return formatBuiltinResults(results);
        }
    } catch (e) {
        _log.error('YOLO 检测失败: ' + e.message);
        return null;
    }
}

/**
 * 将内置 YOLO 的检测结果格式化为统一格式
 */
function formatBuiltinResults(rawResults) {
    let results = [];
    let jsArray = util.java.toJsArray(rawResults);
    for (let i = 0; i < jsArray.length; i++) {
        let box = jsArray[i];
        results.push({
            label: box.label,
            confidence: box.confidence,
            x: box.left,
            y: box.top,
            width: box.right - box.left,
            height: box.bottom - box.top,
            centerX: box.left + (box.right - box.left) / 2,
            centerY: box.top + (box.bottom - box.top) / 2,
        });
    }
    return results;
}

/**
 * 将插件 YOLO 的检测结果格式化为统一格式
 */
function formatPluginResults(rawResults) {
    if (!rawResults || !Array.isArray(rawResults)) {
        return null;
    }
    // 插件返回的结果格式可能不同，需要转换
    return rawResults.map(function (item) {
        return {
            label: item.label || '',
            confidence: item.prob || item.confidence || 0,
            x: item.x || 0,
            y: item.y || 0,
            width: item.width || 0,
            height: item.height || 0,
            centerX: (item.x || 0) + (item.width || 0) / 2,
            centerY: (item.y || 0) + (item.height || 0) / 2,
        };
    });
}

/**
 * 按检测结果依次点击验证码图标
 *
 * 验证码要求："请在下图依次点击"——需要按顺序点击。
 * 小图标在上方一排，大图标在下方区域，必须按小图标的顺序
 * 依次点击对应的大图标。
 *
 * @param {Array<object>} results 检测结果
 * @param {object} [options] 选项
 * @param {number} [options.clickDelay=500] 每次点击后的延迟
 * @returns {boolean} 是否全部点击成功
 */
function clickResults(results, options) {
    options = options || {};
    let clickDelay = options.clickDelay || 500;

    if (!results || results.length === 0) {
        _log.warn('没有检测到可点击的验证码元素');
        return false;
    }

    // 验证码识别结果分为小图标（上方）和大图标（下方）
    // 按 y 坐标分界
    let smallIcons = [];
    let bigIcons = [];

    for (let i = 0; i < results.length; i++) {
        if (results[i].y < 130) {
            smallIcons.push(results[i]);
        } else {
            bigIcons.push(results[i]);
        }
    }

    // 小图标按 x 坐标排序（从左到右）
    smallIcons.sort(function (a, b) { return a.x - b.x; });

    _log.info('验证码检测到 ' + smallIcons.length + ' 个小图标, ' + bigIcons.length + ' 个大图标');

    // 按小图标顺序找到对应的大图标（相同 label），依次点击
    let clicked = 0;
    for (let s = 0; s < smallIcons.length; s++) {
        let target = smallIcons[s];
        // 找到相同 label 的大图标
        for (let b = 0; b < bigIcons.length; b++) {
            if (bigIcons[b].label === target.label) {
                let x = Math.round(bigIcons[b].centerX);
                let y = Math.round(bigIcons[b].centerY);
                _log.debug('点击验证码: ' + target.label + ' 在 (' + x + ', ' + y + ')');
                click(x, y);
                sleep(clickDelay);
                clicked++;
                break;
            }
        }
    }

    _log.info('验证码已点击 ' + clicked + ' 个元素');
    return clicked > 0;
}

/**
 * 等待用户手动完成操作（如验证码）
 *
 * 轮询检测验证码弹窗是否消失（验证码关键词不再存在于页面上），
 * 一旦消失则自动继续执行。同时设置最长超时时间，超时后强制继续。
 *
 * @param {string} [message] 提示信息
 * @param {number} [timeout=120000] 最长等待时间（毫秒），超时自动继续
 * @returns {boolean} 是否等待完成（false 表示超时）
 */
function waitForUser(message, timeout) {
    let msg = message || '请手动完成验证码验证';
    let waitTime = timeout || 120000;

    toastLog(msg);
    _log.info('等待用户手动验证，最长 ' + Math.round(waitTime / 1000) + ' 秒');

    // 验证码关键词列表（检测到任意一个消失即认为验证完成）
    let captchaKeywords = ['请在下图依次点击', '验证', '拖动', '安全验证'];

    let deadline = Date.now() + waitTime;
    while (Date.now() < deadline) {
        // 检测验证码弹窗是否已消失（所有关键词都找不到）
        let anyCaptchaVisible = false;
        for (let i = 0; i < captchaKeywords.length; i++) {
            try {
                if (textContains(captchaKeywords[i]).exists()) {
                    anyCaptchaVisible = true;
                    break;
                }
            } catch (e) {}
        }
        if (!anyCaptchaVisible) {
            _log.info('检测到验证码弹窗已消失，继续执行');
            toastLog('验证完成，继续执行');
            return true;
        }
        sleep(1000);
    }

    _log.warn('等待用户操作超时，强制继续');
    return false;
}

/**
 * 释放 YOLO 资源
 */
function release() {
    if (_yoloInstance) {
        try {
            if (_yoloInstance.type === 'plugin' && _yoloInstance.instance) {
                _yoloInstance.instance.release();
            }
        } catch (e) {
            _log.debug('释放 YOLO 资源失败: ' + e.message);
        }
    }
    _yoloInstance = null;
    _initialized = false;
    _initAttempted = false;
}

module.exports = {
    isAvailable: isAvailable,
    init: init,
    detect: detect,
    clickResults: clickResults,
    waitForUser: waitForUser,
    release: release,
};