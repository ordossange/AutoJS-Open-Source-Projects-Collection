var utils = {}

var storage = storages.create("doudoubadingzi");


/**
 * 记录新日志
 * @param {string} message - 需要记录的日志消息内容
 * @param {string} [color="#030712"] - 日志文本颜色,默认为"#030712"
 * @description 将日志消息记录到控制台并保存到本地存储中。日志记录包含消息内容、颜色、当前运行的脚本信息和时间戳。
 * @example
 * // 记录普通日志
 * utils.log("开始执行任务");
 * 
 * // 记录带颜色的日志
 * utils.log("任务执行失败", "#FF0000");
 */
const _logBase = (type, message, color) => {
    var script = storage.get("currentScript", {});
    var logKey = `logs_${storage.get("log_index", 0)}`;
    var logs = storage.get(logKey, []);

    // 根据日志类型调用对应的console方法
    console[type](`${script.script_name}:${message}`);

    // 添加新日志
    logs.push({
        message,
        script,
        time: Date.now(),
        color: color || {
            log: "#000000",
            info: "#2563eb",
            warn: "#ca8a04",
            error: "#dc2626"
        }[type] || "#000000"
    });

    storage.put(logKey, logs);
};

/* 确保WebSocket连接正常 */
utils.ensureWebSocketAlive = () => {
    try {
        // 直接调用核心脚本暴露的全局函数
        if (typeof global.checkWebSocketLive == 'function') {
            const result = global.checkWebSocketLive();
            if (result) {
                return true;
            } else {
                utils.warn("WebSocket连接检查失败");
                return false;
            }
        } else {
            utils.error("全局 checkWebSocketLive 函数不可用");
            return false;
        }
    } catch (error) {
        utils.error(`WebSocket检查过程中发生错误: ${error}`);
        return false;
    }
};

/**
 * 清空后台应用程序
 * @description 根据不同品牌的手机执行对应的清空后台操作。目前支持 Redmi 和 OPPO 品牌手机。
 * @param {Hid} Hid - HID设备实例,用于模拟按键操作
 * @param {number} [delay=3000] - 操作之间的延迟时间,单位为毫秒,默认为3000毫秒
 * @example
 * // 清空OPPO手机后台
 * utils.clearAppBackground(hid);
 *
 * // 清空Redmi手机后台
 * utils.clearAppBackground(hid);
 *
 * @throws {Error} 当ocr对象未定义时可能抛出错误
 * @throws {Error} 当hid对象方法调用失败时可能抛出错误
 */
utils.clearAppBackground = (Hid, delay) => {
    delay = delay || 3000;
    var brand = $device.brand.toUpperCase();
    log(`清空后台，厂商品牌为: ${brand}`);

    const _HidClickYoloFindFirstOne = (model, label) => {
        var bbox = utils.yoloDetect({
            prob: 0.45,
            Nms: 0.45,
            imageSize: 640,
            yoloName: model
        });

        var filterBbox = bbox.filter((e) => {
            var x = e.x1 + (e.x2 - e.x1) / 2;
            var y = e.y1 + (e.y2 - e.y1) / 2;

            return (
                e.label === label &&
                x > 0 &&
                y > $device.height * 0.8 &&
                x < $device.width &&
                y < $device.height
            );
        });

        if (filterBbox.length === 0) {
            toastLog(`设备 ${brand} 没有找到清空按钮！`)
            return false
        }

        var point = {
            x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
            y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2
        }
        console.log(`设备 ${brand} 找到清空按钮，开始点击，坐标为${JSON.stringify(point)}！`)
        Hid.mouseClick(point.x, point.y)

        return true
    }

    /* 小米系列手机 */
    if (['REDMI', "XIAOMI"].includes(brand)) {
        Hid.keyHome(delay)
        Hid.keyRecent(delay)

        return _HidClickYoloFindFirstOne("2", "X")
    }

    /* 华为荣耀系列手机 */
    if (["HUAWEI", "HONOR"].includes(brand)) {
        Hid.keyHome(delay)
        Hid.keyRecent(delay)

        return _HidClickYoloFindFirstOne("trash", "trash")
    }

    /* 其他 vivo、oppo 手机 */
    app.launchPackage("com.doudoubadingzi.cn")
    sleep(3000)
    Hid.keyRecent()
    var ocr = $ocr.create()
    let ocrResult = utils.ocrDetect()
    ocr.release();

    var clearBtnItem = ocrResult.find(item => item.text === '清除')

    if (!clearBtnItem) {
        toastLog(`设备 ${brand} 没有找到清空按钮！`)
        return false
    }
    var center = {
        x: clearBtnItem.bounds.centerX(),
        y: clearBtnItem.bounds.centerY()
    }
    Hid.mouseClick(center.x, center.y)
    console.log(`设备 ${brand} 找到清空按钮，开始点击，坐标为${JSON.stringify(center)}！`)

    return true
};

/**
 * hid模拟下滑一下
 * @param {Hid} Hid - HID设备实例
 */
utils.hidSwipeUp = (Hid) => {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startY = centerY + 500;
    var endY = centerY - 500;

    Hid.mouseSwipe1(centerX, startY, centerX, endY, 20, 50, 1000)
};

/**
 * hid模拟上滑一下
 * @param {Hid} Hid - HID设备实例
 */
utils.hidSwipeDown = (Hid) => {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startY = centerY - 500;
    var endY = centerY + 500;

    Hid.mouseSwipe1(centerX, startY, centerX, endY, 20, 50, 1000)
};

/**
 * 
 * @param {*} amount 
 * @returns 
 */
utils.submitEarnings = (amount) => {
    var amounts = storage.get("amounts", [])
    amounts.push({
        amount: (amount || 0) * 100,
        script: storage.get("currentScript"),
        time: Date.now()
    })
    storage.put("amounts", amounts)
}

/**
 * 上传截图到服务器
 * @function
 * @memberof utils
 * @param {Image} img - 需要上传的截图对象
 * @param {string} descr - 截图的描述信息
 * @description 将截图转换为base64格式并上传到服务器，如果上传失败则保存到本地
 * @example
 * utils.submitScreenshots(img, "退出前的截图");
 * 
 * @throws {Error} 当图片保存失败时可能抛出错误
 * @returns {void}
 */
utils.submitScreenshots = (img, descr) => {
    var path = `/sdcard/doudoubadingzi/screenshots/${Date.now()}.jpg`;

    try {
        files.createWithDirs(path);
        $images.save(img, path);

        utils.log(`向服务器上传大退之前的截图的地址：${storage.get("doudoubadingzi_deviceDatas", {}).serverUrl}/api/device/submit-screenshots`)
        $http.postMultipart(`${storage.get("doudoubadingzi_deviceDatas", {}).serverUrl}/api/device/submit-screenshots`, {
            data: JSON.stringify({
                script: storage.get("currentScript"),
                device_id: storage.get("doudoubadingzi_deviceDatas", {}).deviceId,
                descr,
            }),
            file: open(path)
        })
    } catch (e) {
        console.error(e)
        console.error(`向服务器上传大退之前的截图失败，图片已经保存到本地：${path}`)
    }
}

/**
 * 下载指定链接的内容到指定位置
 * @param {string} url - 要下载的文件链接
 * @param {string} path - 要保存的文件路径
 * @returns {boolean} - 成功返回true，失败返回false
 */
utils.download = (url, path) => {
    if (files.exists(path)) files.remove(path);
    $files.createWithDirs(path);

    let res = http.get(url);
    if (res.statusCode !== 200) throw new Error("下载链接出现了问题，无法下载！")

    let inputStream = res.body.raw.byteStream();
    let file = new java.io.File(path);
    let fos = new java.io.FileOutputStream(file);

    let totalLength = parseInt(res.headers["Content-Length"] || res.headers["content-length"] || -1);
    let buffer = util.java.array("byte", 8192);
    let len;
    let downloaded = 0;

    let prevDownloaded = 0;
    let timerId;

    utils.info(`开始下载文件，总大小: ${(totalLength / (1024 * 1024)).toFixed(2)} MB`);

    // 启动线程每秒打印进度和速度
    let progressThread = threads.start(() => {
        timerId = setInterval(() => {
            let diff = downloaded - prevDownloaded;
            prevDownloaded = downloaded;
            let speedKBps = (diff / (1024 * 1024)).toFixed(2);
            let percent = ((downloaded / totalLength) * 100).toFixed(2);
            utils.info(`下载进度: ${percent}%，速度: ${speedKBps} MB/s`);
        }, 1000);
    });

    progressThread.waitFor()

    while ((len = inputStream.read(buffer)) !== -1) {
        fos.write(buffer, 0, len);
        downloaded += len;
    }

    clearInterval(timerId);
    progressThread.interrupt();

    inputStream.close();
    fos.close();

    utils.info(`下载完成，总数: ${downloaded} 字节`);
};

/**
 * 根据包名打开指定应用，如果应用不存在并且拥有root权限，那么会自动下载并安装应用。如果没有root权限，则仅尝试下载并安装应用。
 * @param {string} packageName - 应用的包名
 * @returns {boolean} - 成功返回true，失败返回false
 */
utils.launchPackage = (packageName) => {
    // 检查应用是否已安装
    let installedApps = app.getInstalledApps();
    let appInfo = installedApps.find(app => app.packageName === packageName);

    if (appInfo) {
        utils.log("发现应用，直接启动")
        app.launchPackage(packageName);
        return true;
    }

    // 如果应用未安装，尝试下载并安装
    try {
        utils.log("没有发现应用，开始使用 root 权限下载")
        $shell("su -c", true);

        // 获取当前脚本信息
        let currentScript = storage.get("currentScript");
        let apkPath = `${$files.cwd()}/apks/${currentScript.app_name}.apk`;

        // 下载应用
        let res = $http.postJson(`http://test.doudoubadingzi.cn:8888/api/v1/get-download-url`, {
            downloadUrl: currentScript.apk_url
        })

        utils.log("下载链接", res.body.json().data)

        while (true) {
            try {
                utils.download(res.body.json().data, apkPath);
            } catch (e) {
                utils.error("下载应用失败，五秒后重试：" + e);
                sleep(5000)
                continue
            }
            break;
        }


        let tmpPath = "/data/local/tmp/temp.apk"
        shell(`cp "${apkPath}" "${tmpPath}"`, true);
        let installResult = shell(`pm install "${tmpPath}"`, true);
        if (!installResult.result === "Success") {
            utils.error(`安装应用失败！`);
            return false;
        }

        utils.log("安装应用成功，准备启动！")
        app.launchPackage(packageName);
        return true;
    } catch (e) {
        utils.error("下载错误：" + e);
        utils.error("错误堆栈：" + e.stack)
        return false;
    }
}

// 导出不同级别的日志函数
utils.log = (message, color) => _logBase("log", message, color);
utils.info = (message, color) => _logBase("info", message, color);
utils.warn = (message, color) => _logBase("warn", message, color);
utils.error = (message, color) => _logBase("error", message, color);

/* 格式化时间 */
utils.formatDate = function (isoString) {
    let pad = (n) => n < 10 ? "0" + n : n
    let date = new Date(isoString); // 解析 ISO 时间

    let year = date.getFullYear();
    let month = pad(date.getMonth() + 1); // 月份从 0 开始
    let day = pad(date.getDate());
    let hours = pad(date.getHours());
    let minutes = pad(date.getMinutes());
    let seconds = pad(date.getSeconds());

    return `${year}/${month}/${day} ${hours}:${minutes}:${seconds}`;
}

module.exports = utils