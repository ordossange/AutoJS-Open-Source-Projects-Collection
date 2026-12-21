/**
 * TreaJs Node.js Bootstrap
 * 由 libnode 启动，通过 stdin/stdout 管道与 Android 端双向通信
 * 运行在 Node.js 22.x + ES2022+ 环境
 *
 * 脚本执行采用 async 模式，避免 stdin 管道死锁：
 * - 所有 API 调用返回 Promise，通过 requestId 匹配回执
 * - sleep 使用 setTimeout Promise（不阻塞事件循环）
 * - 用户脚本中需使用 await（兼容现代 JS 风格）
 */
'use strict';

// 加载桥接模块
let bridge;
try {
    bridge = require('rn-bridge');
} catch (e) {
    bridge = require('./bridge-stdio');
}

// 脚本执行上下文
const scripts = new Map();
let currentScriptId = null;

// ==================== API 请求-响应跟踪 ====================
let requestIdCounter = 0;
const pendingRequests = new Map();

// ==================== 消息处理 ====================

bridge.channel.on('message', (msg) => {
    try {
        const parsed = JSON.parse(msg);
        handleMessage(parsed);
    } catch (e) {
        bridge.channel.send(JSON.stringify({
            type: 'error',
            message: `Parse error: ${e.message}`
        }));
    }
});

function handleMessage(msg) {
    // Kotlin→Node 用 "action"，Node→Kotlin 用 "type"，统一归一化
    const cmd = msg.action || msg.type;
    switch (cmd) {
        case 'init':
            break;

        case 'execute':
            executeScript(msg.data.scriptId, msg.data.code);
            break;

        case 'executeFile':
            executeFile(msg.data.scriptId, msg.data.path);
            break;

        case 'stop':
            stopScript(msg.data.scriptId);
            break;

        case 'stopAll':
            stopAllScripts();
            break;

        case 'call':
            break;

        case 'apiResult':
            handleApiResult(msg);
            break;

        case 'shutdown':
            bridge.channel.send(JSON.stringify({ type: 'shutdown' }));
            process.exit(0);
            break;

        default:
            break;
    }
}

function handleApiResult(msg) {
    const { requestId, result, error } = msg;
    if (requestId && pendingRequests.has(requestId)) {
        const { resolve, reject } = pendingRequests.get(requestId);
        pendingRequests.delete(requestId);
        if (error) {
            reject(new Error(error));
        } else {
            resolve(result === undefined || result === null ? null : result);
        }
    }
}

// ==================== 脚本执行（async） ====================

async function executeScript(scriptId, code) {
    currentScriptId = scriptId;
    const scriptContext = {
        id: scriptId,
        code: code,
        startTime: Date.now()
    };
    scripts.set(scriptId, scriptContext);

    try {
        const sandbox = createSandbox(scriptId);

        // 使用 async IIFE 包装用户代码，支持 await
        // 注意：不用模板字面量注入用户代码，避免用户代码中的 `, ${, \ 破坏语法
        const fnBody = 'return (async () => {\n' +
            '    with (__sandbox__) {\n' +
            code + '\n' +
            '    }\n' +
            '})();\n';
        bridge.channel.send(JSON.stringify({
            type: 'console',
            level: 'debug',
            scriptId: scriptId,
            message: 'Compiling script, first 120 chars: ' + fnBody.substring(0, 120).replace(/\n/g, '\\n')
        }));
        const fn = new Function('__sandbox__', fnBody);
        await fn(sandbox);

        bridge.channel.send(JSON.stringify({
            type: 'scriptResult',
            scriptId: scriptId,
            status: 'completed',
            duration: Date.now() - scriptContext.startTime
        }));
    } catch (e) {
        bridge.channel.send(JSON.stringify({
            type: 'scriptResult',
            scriptId: scriptId,
            status: 'error',
            error: {
                message: e.message,
                stack: e.stack,
                name: e.name
            }
        }));
    } finally {
        scripts.delete(scriptId);
        currentScriptId = null;
    }
}

function executeFile(scriptId, filePath) {
    currentScriptId = scriptId;
    const fs = require('fs');
    try {
        const code = fs.readFileSync(filePath, 'utf-8');
        executeScript(scriptId, code);
    } catch (e) {
        bridge.channel.send(JSON.stringify({
            type: 'scriptResult',
            scriptId: scriptId,
            status: 'error',
            error: {
                message: `Cannot read file: ${e.message}`,
                stack: e.stack
            }
        }));
    }
}

function stopScript(scriptId) {
    scripts.delete(scriptId);
    bridge.channel.send(JSON.stringify({ type: 'scriptStopped', scriptId }));
}

function stopAllScripts() {
    for (const [id] of scripts) scripts.delete(id);
    bridge.channel.send(JSON.stringify({ type: 'allScriptsStopped' }));
}

// ==================== Android API 调用（Promise） ====================

/**
 * 异步调用 Android 端 API，返回 Promise。
 * 事件循环保持活跃，stdin 管道可持续接收回执。
 */
function callApi(apiName, method, args = []) {
    return new Promise((resolve, reject) => {
        const requestId = ++requestIdCounter;

        const timeout = setTimeout(() => {
            if (pendingRequests.has(requestId)) {
                pendingRequests.delete(requestId);
                reject(new Error(`API timeout: ${apiName}.${method}`));
            }
        }, 30000);

        pendingRequests.set(requestId, {
            resolve: (value) => { clearTimeout(timeout); resolve(value); },
            reject: (err) => { clearTimeout(timeout); reject(err); }
        });

        try {
            bridge.channel.send(JSON.stringify({
                type: 'apiCall',
                apiName: apiName,
                method: method,
                args: args,
                requestId: requestId
            }));
        } catch (e) {
            pendingRequests.delete(requestId);
            clearTimeout(timeout);
            reject(e);
        }
    });
}

// ==================== 沙箱创建 ====================

function createSandbox(scriptId) {
    const sandbox = {
        // ====== 标准对象 ======
        console: {
            log: (...args) => sendConsole('log', scriptId, args),
            error: (...args) => sendConsole('error', scriptId, args),
            warn: (...args) => sendConsole('warn', scriptId, args),
            info: (...args) => sendConsole('info', scriptId, args),
            debug: (...args) => sendConsole('debug', scriptId, args),
            verbose: (...args) => sendConsole('verbose', scriptId, args),
            assert: (test, ...args) => { if (!test) sendConsole('error', scriptId, args); },
            print: (...args) => sendConsole('log', scriptId, args),
            // 控制台窗口控制（通过 Android API）
            show: () => callApi('console', 'show', []),
            hide: () => callApi('console', 'hide', []),
            clear: () => callApi('console', 'clear', []),
            rawInput: () => callApi('console', 'rawInput', []),
            setTitle: (title) => callApi('console', 'setTitle', [title]),
            setSize: (w, h) => callApi('console', 'setSize', [w, h]),
            setPosition: (x, y) => callApi('console', 'setPosition', [x, y]),
            getSize: () => callApi('console', 'getSize', []),
            getPosition: () => callApi('console', 'getPosition', []),
            // Node.js 原生 time/timeEnd
            time: (label) => console.time(label),
            timeEnd: (label) => console.timeEnd(label),
        },

        setTimeout: (...args) => setTimeout(...args),
        setInterval: (...args) => setInterval(...args),
        clearTimeout: (id) => clearTimeout(id),
        clearInterval: (id) => clearInterval(id),

        // ====== Promise 版 sleep ======
        sleep: (ms) => {
            return new Promise(resolve => {
                if (ms <= 0) { resolve(); return; }
                setTimeout(resolve, ms);
            });
        },

        // ====== Auto.js 兼容 API 模块（异步 Promise） ======

        auto: {
            click: (text) => callApi('auto', 'click', [text]),
            longClick: (x, y, duration) => callApi('auto', 'longClick', [x, y, duration || 800]),
            swipe: (x1, y1, x2, y2, duration) => callApi('auto', 'swipe', [x1, y1, x2, y2, duration || 300]),
            gesture: (...points) => callApi('auto', 'gesture', points),
            waitFor: (condition, timeout) => callApi('auto', 'waitFor', [condition, timeout || 3000]),
            input: (text) => callApi('auto', 'input', [text]),
            scrollForward: () => callApi('auto', 'scrollForward', []),
            scrollBackward: () => callApi('auto', 'scrollBackward', []),
            back: () => callApi('auto', 'back', []),
            home: () => callApi('auto', 'home', []),
            recents: () => callApi('auto', 'recents', []),
            notifications: () => callApi('auto', 'notifications', []),
            quickSettings: () => callApi('auto', 'quickSettings', []),
        },

        app: {
            launch: (pkg) => callApi('app', 'launch', [pkg]),
            launchPackage: (pkg) => callApi('app', 'launch', [pkg]),
            uninstall: (pkg) => callApi('app', 'uninstall', [pkg]),
            openAppSetting: (pkg) => callApi('app', 'openAppSetting', [pkg]),
            getPackageName: (appName) => callApi('app', 'getPackageName', [appName]),
            isInstalled: (pkg) => callApi('app', 'isInstalled', [pkg]),
            getInstalledApps: (includeSystem) => callApi('app', 'getInstalledApps', [includeSystem || false]),
            currentPackage: () => callApi('app', 'currentPackage', []),
            toast: (message) => callApi('app', 'toast', [message]),
        },

        device: {
            width: () => callApi('device', 'width', []),
            height: () => callApi('device', 'height', []),
            sdkInt: () => callApi('device', 'sdkInt', []),
            release: () => callApi('device', 'release', []),
            brand: () => callApi('device', 'brand', []),
            model: () => callApi('device', 'model', []),
            isScreenOn: () => callApi('device', 'isScreenOn', []),
            wakeUp: () => callApi('device', 'wakeUp', []),
            vibrate: (ms) => callApi('device', 'vibrate', [ms || 500]),
            captureScreen: () => callApi('device', 'captureScreen', []),
            info: () => callApi('device', 'info', []),
            battery: () => callApi('device', 'battery', []),
            isCharging: () => callApi('device', 'isCharging', []),
            isNetworkAvailable: () => callApi('device', 'isNetworkAvailable', []),
            networkType: () => callApi('device', 'networkType', []),
            totalMemory: () => callApi('device', 'totalMemory', []),
            availableMemory: () => callApi('device', 'availableMemory', []),
        },

        files: {
            read: (path) => callApi('files', 'read', [path]),
            write: (path, content) => callApi('files', 'write', [path, content]),
            append: (path, content) => callApi('files', 'append', [path, content]),
            exists: (path) => callApi('files', 'exists', [path]),
            list: (path) => callApi('files', 'list', [path]),
            remove: (path) => callApi('files', 'remove', [path]),
            rename: (path, newName) => callApi('files', 'rename', [path, newName]),
            copy: (src, dest) => callApi('files', 'copy', [src, dest]),
            move: (src, dest) => callApi('files', 'move', [src, dest]),
            size: (path) => callApi('files', 'size', [path]),
            isDir: (path) => callApi('files', 'isDir', [path]),
            isFile: (path) => callApi('files', 'isFile', [path]),
            mkdirs: (path) => callApi('files', 'mkdirs', [path]),
            mkdir: (path) => callApi('files', 'mkdirs', [path]),
            sdcard: () => callApi('files', 'sdcard', []),
            getPath: () => callApi('files', 'baseDir', []),
            cwd: () => callApi('files', 'baseDir', []),
            extState: () => callApi('files', 'extState', []),
            canWrite: () => callApi('files', 'canWriteSdcard', []),
        },

        events: {
            emit: (event, data) => { callApi('events', 'emit', [event, data]); /* fire-and-forget */ },
        },

        ui: {
            close: () => callApi('ui', 'close', []),
            toast: (message) => callApi('ui', 'toast', [message]),
            // 启动 UI 模板 (Element Plus / FrozenUI / Vue3)
            // template: 'elementplus' | 'frozenui' | 'vue3' | 'elementplus-desktop' | 'frozenui-mobile'
            // params:   JSON 字符串, 注入 window._treaJsInitParams
            showTemplate: (template, params) => {
                const p = typeof params === 'string' ? params : JSON.stringify(params || {});
                return callApi('ui', 'showTemplate', [template || 'vue3', p]);
            },
            listTemplates: () => callApi('ui', 'listTemplates', []),
        },

        // ====== 图色处理（图找色、找图、像素、裁剪、颜色转换） ======
        // 返回的 image 对象是 {path, width, height, base64}，base64 适合直接传回 Android 端
        // 后端不再直接传输 Android Bitmap 对象，避免 Node 侧无法序列化造成崩溃
        images: {
            read: (path) => callApi('images', 'read', [path]),
            release: (path) => callApi('images', 'release', [path]),
            releaseAll: () => callApi('images', 'releaseAll', []),
            captureScreen: (savePath) => callApi('images', 'captureScreen', [savePath || '']),
            captureScreenBase64: (format, quality) =>
                callApi('images', 'captureScreenBase64', ['', format || 'png', quality || 80]),
            pixel: (path, x, y) => callApi('images', 'pixel', [path, x, y]),
            clip: (path, x, y, w, h) => callApi('images', 'clip', [path, x, y, w, h]),
            save: (path, out, format, quality) =>
                callApi('images', 'save', [path, out, format || 'png', quality || 100]),
            toBase64: (path, format, quality) =>
                callApi('images', 'toBase64', [path, format || 'png', quality || 100]),

            findColor: (path, color, threshold) =>
                callApi('images', 'findColor', [path, color, threshold || 4]),
            findColorInRegion: (path, color, x, y, w, h, threshold) =>
                callApi('images', 'findColorInRegion', [path, color, x, y, w, h, threshold || 4]),
            findColorEquals: (path, color, x, y, w, h) =>
                callApi('images', 'findColorEquals', [path, color, x, y, w, h]),
            findAllPointsForColor: (path, color, threshold, region) => {
                const r = region || [];
                return callApi('images', 'findAllPointsForColor', [
                    path, color, threshold || 4, r[0] || 0, r[1] || 0, r[2] || -1, r[3] || -1
                ]);
            },
            findMultiColors: (path, first, points, threshold, region) => {
                const r = region || [];
                return callApi('images', 'findMultiColors', [
                    path, first, points || [], threshold || 4,
                    r[0] || 0, r[1] || 0, r[2] || -1, r[3] || -1
                ]);
            },
            findImage: (imgPath, tplPath, threshold, region) => {
                const r = region || [];
                return callApi('images', 'findImage', [
                    imgPath, tplPath, threshold || 0.9, r
                ]);
            },
            findImageInRegion: (imgPath, tplPath, x, y, w, h, threshold) =>
                callApi('images', 'findImageInRegion', [
                    imgPath, tplPath, x, y, w, h, threshold || 0.9
                ]),
        },

        // ====== 颜色独立模块（AutoX colors 兼容） ======
        colors: {
            parse: (color) => callApi('images', 'parseColor', [color]),
            toHex: (c) => callApi('images', 'colorToHex', [c]),
            red: (c) => callApi('images', 'colorRed', [c]),
            green: (c) => callApi('images', 'colorGreen', [c]),
            blue: (c) => callApi('images', 'colorBlue', [c]),
            alpha: (c) => ((c >>> 24) & 0xFF),
            isSimilar: (c1, c2, threshold, algorithm) =>
                callApi('images', 'isSimilar', [c1, c2, threshold || 4, algorithm || 'diff']),
        },

        // ====== AI 模型（YOLO26 / PPOCR / 自定义） ======
        // 默认使用 Stub 后端：loadModel 可成功并返回元信息，但实际推理返回空。
        // 接入真实后端（NCNN/TFLite/ONNX）后即可开箱推理。
        models: {
            load: (id, path, config) =>
                callApi('models', 'loadModel', [id, path, config || {}]),
            unload: (id) => callApi('models', 'unloadModel', [id]),
            list: () => callApi('models', 'listModels', []),
            get: (id) => callApi('models', 'getModel', [id]),
            listBackends: () => callApi('models', 'listBackends', []),
            detect: (id, imgPath, threshold, region) => {
                const r = region || [];
                return callApi('models', 'detect', [id, imgPath, threshold || 0.5, r]);
            },
            ocr: (id, imgPath) => callApi('models', 'ocr', [id, imgPath]),
            classify: (id, imgPath) => callApi('models', 'classify', [id, imgPath]),
        },

        floaty: {
            show: () => callApi('floaty', 'show', []),
            hide: () => callApi('floaty', 'hide', []),
            close: () => callApi('floaty', 'close', []),
        },

        shell: {
            exec: (cmd) => callApi('shell', 'exec', [cmd]),
            execFull: (cmd) => callApi('shell', 'execFull', [cmd]),
            isRootAvailable: () => callApi('shell', 'isRootAvailable', []),
            amStart: (pkg, cls) => callApi('shell', 'amStart', [pkg, cls || '']),
            amForceStop: (pkg) => callApi('shell', 'amForceStop', [pkg]),
            pmInstall: (apkPath) => callApi('shell', 'pmInstall', [apkPath]),
            pmListPackages: () => callApi('shell', 'pmListPackages', []),
            inputText: (text) => callApi('shell', 'inputText', [text]),
            inputKeyEvent: (code) => callApi('shell', 'inputKeyEvent', [code]),
        },

        // ====== Auto.js 风格全局快捷函数（异步） ======

        click: (arg1, arg2) => {
            if (typeof arg1 === 'string') return callApi('auto', 'click', [arg1]);
            if (typeof arg1 === 'number' && typeof arg2 === 'number') {
                return callApi('auto', 'click', [arg1, arg2]);
            }
            return callApi('auto', 'click', [String(arg1)]);
        },
        longClick: (x, y, duration) => callApi('auto', 'longClick', [x, y, duration || 800]),
        swipe: (x1, y1, x2, y2, duration) => callApi('auto', 'swipe', [x1, y1, x2, y2, duration || 300]),
        gesture: (...points) => callApi('auto', 'gesture', points),
        input: (text) => callApi('auto', 'input', [text]),
        inputText: (text) => callApi('auto', 'input', [text]),
        waitFor: (condition, timeout) => callApi('auto', 'waitFor', [condition, timeout || 3000]),

        // 系统导航
        home: () => callApi('auto', 'home', []),
        back: () => callApi('auto', 'back', []),
        recents: () => callApi('auto', 'recents', []),
        notifications: () => callApi('auto', 'notifications', []),
        quickSettings: () => callApi('auto', 'quickSettings', []),
        lockScreen: () => callApi('auto', 'lockScreen', []),

        // 滚动
        scrollUp: () => callApi('auto', 'scrollForward', []),
        scrollDown: () => callApi('auto', 'scrollBackward', []),
        scrollForward: () => callApi('auto', 'scrollForward', []),
        scrollBackward: () => callApi('auto', 'scrollBackward', []),

        // 查找
        findOne: (text) => callApi('auto', 'findOne', [text]),
        exists: (text) => callApi('auto', 'exists', [text]),

        // 高级手势
        press: (x, y, duration) => callApi('auto', 'press', [x, y, duration || 200]),

        // 应用/UI
        toast: (message) => callApi('app', 'toast', [message]),
        launchApp: (pkg) => callApi('app', 'launch', [pkg]),
        openAppSetting: (pkg) => callApi('app', 'openAppSetting', [pkg]),
        currentPackage: () => callApi('app', 'currentPackage', []),
        uninstall: (pkg) => callApi('app', 'uninstall', [pkg]),
        getInstalledApps: (includeSystem) => callApi('app', 'getInstalledApps', [includeSystem || false]),

        // 日志（异步，fire-and-forget 也可用 await）
        log: (...args) => { sendConsole('log', scriptId, args); },
        print: (...args) => { sendConsole('log', scriptId, args); },

        // 设备
        getScreenWidth: () => callApi('device', 'width', []),
        getScreenHeight: () => callApi('device', 'height', []),
        captureScreen: () => callApi('device', 'captureScreen', []),
        isScreenOn: () => callApi('device', 'isScreenOn', []),
        wakeUp: () => callApi('device', 'wakeUp', []),
        vibrate: (ms) => callApi('device', 'vibrate', [ms || 500]),

        // Shell
        exec: (cmd) => callApi('shell', 'exec', [cmd]),
        shell: (cmd) => callApi('shell', 'exec', [cmd]),
        isRootAvailable: () => callApi('shell', 'isRootAvailable', []),

        // 文件
        readFile: (path) => callApi('files', 'read', [path]),
        writeFile: (path, content) => callApi('files', 'write', [path, content]),
        fileExists: (path) => callApi('files', 'exists', [path]),
        listDir: (path) => callApi('files', 'list', [path]),
        removeFile: (path) => callApi('files', 'remove', [path]),
        sdcardPath: () => callApi('files', 'sdcard', []),
        mkdirs: (path) => callApi('files', 'mkdirs', [path]),

        // 脚本控制
        exit: (code) => {
            scripts.delete(scriptId);
            bridge.channel.send(JSON.stringify({
                type: 'scriptResult',
                scriptId: scriptId,
                status: 'completed',
                exitCode: code || 0
            }));
            currentScriptId = null;
        },
        stop: () => {
            scripts.delete(scriptId);
            currentScriptId = null;
        },

        // ====== 实用工具（同步，不涉及 IO） ======
        currentTime: () => Date.now(),
        random: (min, max) => {
            if (typeof max === 'undefined') { max = min; min = 0; }
            return Math.floor(Math.random() * (max - min + 1)) + min;
        },
    };

    return sandbox;
}

// ==================== 辅助函数 ====================

function sendConsole(level, scriptId, args) {
    try {
        bridge.channel.send(JSON.stringify({
            type: 'console',
            level: level,
            scriptId: scriptId,
            message: args.map(formatArg).join(' ')
        }));
    } catch (_) {}
}

function formatArg(arg) {
    if (arg === null) return 'null';
    if (arg === undefined) return 'undefined';
    if (typeof arg === 'object') {
        try {
            return JSON.stringify(arg);
        } catch (e) {
            return String(arg);
        }
    }
    return String(arg);
}

// ==================== 启动就绪通知 ====================

bridge.channel.send(JSON.stringify({
    type: 'ready',
    versions: process.versions,
    arch: process.arch,
    platform: process.platform
}));
