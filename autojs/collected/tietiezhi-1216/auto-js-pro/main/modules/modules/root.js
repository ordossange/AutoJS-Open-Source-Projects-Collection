/* ************************************************************************************************ */
/* utils 模块 - root相关的方法 */
/* ************************************************************************************************ */
var drawFloaty = require("./drawFloaty");
var root = {};

// ================ Root 工具函数 ================
root.executeRootCommand = (cmd) => {
    return shell(cmd, true).result.trim();
}

// ================ 功能方法实现 ================


root.isInAdPage = function (adActivities, adExactActivities) {
    try {
        // 默认广告SDK包名（模糊匹配）
        adActivities = adActivities || [
            // 国内常见广告SDK
            "com.unity3d", "com.google.android.gms.ads", "com.facebook.ads", "com.kwad",
            "com.qq.e.ads", "com.sigmob", "com.anythink",
            "com.mintegral", "com.applovin", "com.ironsource", "com.vungle",
            "com.chartboost", "com.tapjoy", "com.adcolony", "com.inmobi",
            "com.mobvista", "com.baidu.mobads", "com.youdao", "com.tencent.ad",
        ];

        // 广告Activity全名（精确匹配）
        var adExactActivities = adExactActivities || [];

        // 获取当前Activity信息
        var activityDump = root.executeRootCommand('dumpsys activity activities | grep mResumedActivity')
        if (!activityDump) {
            activityDump = root.executeRootCommand('dumpsys activity top | grep ACTIVITY');
        }

        console.log("当前Activity信息：\n" + activityDump);
        if (!activityDump) return false;

        // 1. 先精确匹配全名Activity
        for (var i = 0; i < adExactActivities.length; i++) {
            if (activityDump.includes(adExactActivities[i])) {
                // console.log("检测到广告Activity全名匹配：" + adExactActivities[i]);
                return true;
            }
        }

        // 2. 模糊匹配广告SDK包名
        for (var j = 0; j < adActivities.length; j++) {
            if (activityDump.includes(adActivities[j])) {
                // console.log("检测到广告SDK包名匹配：" + adActivities[j]);
                return true;
            }
        }

        return false;

    } catch (e) {
        console.error("isInAdPage检测出错：" + e);
        return false;
    }
};
root.AdPage = function () {
    var activityDump = root.executeRootCommand('dumpsys activity activities | grep mResumedActivity');
    console.log("当前前台 Activity 信息：\n" + activityDump);
}


/**
 * 判断应用是否已安装
 * @param {string} packageName 要检查的包名
 * @returns {boolean}
 */
root.isAppInstalled = (packageName) => {
    const result = root.executeRootCommand(`pm list packages ${packageName}`);
    return result.includes(packageName);
}

/**
 * 判断当前是否在指定应用内
 * @param {string} targetPackage 目标应用的包名
 * @returns {boolean}
 */
root.isInApp = (targetPackage) => {
    if (!targetPackage || typeof targetPackage !== 'string') return false;
    return (root.executeRootCommand("dumpsys activity activities | grep mResumedActivity").indexOf(targetPackage) > -1) ? true : false;
};

/**
 * 获取当前活动的应用包名 （需自己解析）
 */
root.getActivityApp = () => {
    return root.executeRootCommand("dumpsys activity activities | grep mResumedActivity");
};


/**
 * 通过root权限静默启动应用
 * @param {string} packageName - 应用包名
 * @param time
 */
root.launchApp = (packageName, time) => {
    if (root.isInApp(packageName)) return;
    // 获取主Activity
    let activity = root.executeRootCommand(`cmd package resolve-activity --brief ${packageName} | tail -n 1`);
    // 执行启动命令 -- 有可能第一种成功 有可能第二种成功 所以都执行一遍
    root.executeRootCommand(`am start -n ${packageName}/${activity}`);
    root.executeRootCommand(`am start -n ${activity}`);
    let count = 0;
    let i = time || 20;
    while (count < i) {
        let activityName = root.getActivityApp();
        if (activityName.indexOf(packageName) == -1) {
            break;
        }
        if (activityName.toLowerCase().indexOf('home') > -1) {
            //进入首页了
            break;
        } else if (activityName.toLowerCase().indexOf('login') > -1) {
            //进入登录页了
            break;
        } else if (root.isInAdPage()) {
            //在广告页
            break;
        }
        sleep(1000); // 等待1秒
        count++;
    }
}


/**
 * 杀死应用
 * @param {*} packageName 包名
 */
root.killPackage = (packageName) => {
    //su -c pkill -f ${packageName}有几率导致软件打不开，所以使用am force-stop ${packageName}
    // root.executeRootCommand(`su -c pkill -f ${packageName}`)
    return root.executeRootCommand(`am force-stop ${packageName}`) === '';
}

/**
 * 杀死全部应用 （忽略桌面，autojs及豆豆扒钉子）
 * @param {*} filterPackageName 过滤的包名，多个包名用|分隔，例如：com.miui.screenrecorder|com.miui.fm|com.xiaomi.vipaccount
 * @returns  返回格式：ShellResult{code=0, error='', result='已终止：com.miui.screenrecorder
 *                已终止：com.miui.fm
 *                已终止：com.xiaomi.vipaccount
 *                保留：org.autojs.autojspro.ocr.v2
 *             '}
 */
root.killAllPackage = (filterPackageName) => {
    packageName = packageName || 'com.miui.screenrecorder|com.miui.fm|com.xiaomi.vipaccount';
    filterPackageName = filterPackageName ? '|' + filterPackageName : '';
    let whitelist = 'com.android.launcher3|com.android.systemui|org.autojs.autojspro|com.ddbdz.cn|com.doudoubadingzi.cn' + filterPackageName;
    let cmd = `                                                                
    su -c pm list packages -3 | cut -d':' -f2 | while read package; do
    if ! echo "$package" | grep -qE "` + whitelist + `"; then
        am force-stop "$package"
        echo "已终止：$package"
    else
        echo "保留：$package"
    fi
    done`;

    return root.executeRootCommand(cmd);
}

/**
 * 获取应用文件夹下的所有apk文件数组
 * @param {*} dirPath
 * @returns
 */
root.getApkFile = (dirPath) => {
    let res = root.executeRootCommand(`find ${dirPath} -type f -name "*.apk"`)
    res = res ? res.split(/[\r\n\t]+/) : [];
    return res;
}
/**
 * 判断是否root
 * @returns
 */
root.isRooted = () => {
    try {
        let result = shell("su -c id", true);
        return result.code === 0 && result.result.includes("uid=0");
    } catch (e) {
        return false;
    }
}
/**
 * 安装应用文件夹下的所有apk文件
 * @param {*} packageName 包名
 */
root.installApkFile = (packageName) => {
    let resMsg = '';
    let dirPath = `/sdcard/Android/data/${packageName}`;
    let apkList = root.getApkFile(dirPath);
    for (let apkPath of apkList) {
        //安装app
        root.installApp(apkPath);
        //不管安装成功与否都删除安装包
        root.executeRootCommand(`su -c rm -rf ${apkPath}`);
        resMsg += `\n安装：${apkPath}`;
        console.log(`安装：${apkPath}`);
    }
    return resMsg;
}


/**
 * 卸载应用
 * @param {string} packageName 要卸载的包名
 * @returns {boolean} 是否卸载成功
 */
root.uninstallApp = (packageName) => {
    //SELinux 临时设置为宽松模式(注：部分厂商设备（如华为、小米）会启用 SELinux 严格模式，阻止 Root 权限操作)
    root.executeRootCommand(`su -c "setenforce 0"`)
    const result = root.executeRootCommand(`su -c pm uninstall ${packageName}`);
    return result.includes("Success");
}

/**
 * 安装应用
 * @param packagePath   包路径
 * @returns {*}
 */
root.installApp = (packagePath) => {
    // let is_root = root.executeRootCommand('su -c "id"')
    // log('is_root',is_root)
    //SELinux 临时设置为宽松模式(注：部分厂商设备（如华为、小米）会启用 SELinux 严格模式，阻止 Root 权限操作)
    root.executeRootCommand(`su -c "setenforce 0"`)
    const result = root.executeRootCommand(`su -c "pm install ${packagePath}"`);
    return result.includes("Success");
}

/**
 * 模拟点击屏幕坐标
 * @param {number} x - 横坐标
 * @param {number} y - 纵坐标
 */
root.rootTap = (x, y) => {
    const cmd = `input tap ${x} ${y}`;
    drawFloaty.drawOnce(x, y);
    const result = root.executeRootCommand(cmd);
    if (result) {
        log("点击失败：", result);
    }
    return result === "";
}

/**
 * 模拟长按屏幕坐标
 * @param {number} x - 横坐标
 * @param {number} y - 纵坐标
 * @param {number} duration - 长按时间（毫秒，建议>=600ms）
 */
root.rootLongPress = (x, y, duration) => {
    duration = duration ? duration : 2000;
    // 坐标微调避免误判为滑动操作[2,8](@ref)
    const cmd = `input swipe ${x} ${y} ${x + 1} ${y + 1} ${duration}`;
    drawFloaty.drawOnce(x, y);
    const result = root.executeRootCommand(cmd);
    if (result) {
        log("长按失败：", result);
    }
    return result === "";
}


/**
 * 模拟滑动操作
 * @param {number} x1 - 起点横坐标
 * @param {number} y1 - 起点纵坐标
 * @param {number} x2 - 终点横坐标
 * @param {number} y2 - 终点纵坐标
 * @param {number} duration - 滑动持续时间（毫秒）
 * @returns {boolean} 是否成功
 */
root.rootSwipe = (x1, y1, x2, y2, duration) => {
    const result = root.executeRootCommand(`input swipe  ${x1} ${y1} ${x2} ${y2} ${duration}`);
    if (result) {
        log("滑动失败：", result);
    }
    return result === "";
}


/**
 * 模拟上滑一下
 */
root.swipeUp = () => {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startY = centerY + 500;
    var endY = centerY - 500;
    root.rootSwipe(centerX, startY, centerX, endY, 500);
};

/**
 * 模拟下滑一下
 */
root.swipeDown = () => {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startY = centerY - 500;
    var endY = centerY + 500;
    root.rootSwipe(centerX, startY, centerX, endY, 500);
};
/**
 * 向左滑动
 */
root.swipeLeft = function () {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startX = centerX + 500;
    var endX = centerX - 500;
    root.rootSwipe(startX, centerY, endX, centerY, 500);
};

/**
 * 向右滑动
 */
root.swipeRight = function () {
    var centerX = $device.width / 2;
    var centerY = $device.height / 2;
    var startX = centerX - 500;
    var endX = centerX + 500;
    root.rootSwipe(startX, centerY, endX, centerY, 500);
};
/**
 * 模拟点击按键
 * @param keyevent  4为返回键 默认是4
 * @returns {boolean}
 */
root.rootKeyevent = (keyevent) => {
    keyevent = keyevent ? keyevent : 4;
    log('模拟点击按键', keyevent)
    const result = root.executeRootCommand(`input keyevent ${keyevent}`);
    if (result) {
        log("点击失败：", result);
    }
    return result === "";
}

/**
 * 获取UUID
 * @returns 返回UUID
 */
function generateUUID() {
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
        const r = Math.random() * 16 | 0;
        const v = c === 'x' ? r : (r & 0x3 | 0x8); // 固定版本号为4
        return v.toString(16);
    });
}


/**
 * 执行 Root 截图
 */
root.screenshots = () => {
    // 执行 screencap 命令保存截图
    const uuid = generateUUID();
    let savePath = `/sdcard/doudoubadingzi/root_${uuid}.png`;
    files.createWithDirs(savePath);
    let result = root.executeRootCommand(`su -c screencap -p ${savePath}`);
    if (result) return false;
    //读取截图文件
    var img = images.read(savePath);
    files.remove(savePath);
    return img;
}

/**
 * 全面屏手势，导航键切换
 * @param fullScreen    是否全屏 true为全屏 false为导航键
 * @returns {AutoJs.Image|boolean}
 */
root.switchFullScreen = (fullScreen) => {
    var key = 0;
    if (fullScreen) {
        key = 1;
    }
    let result = root.executeRootCommand(`su -c "settings put global force_fsg_nav_bar ${key}"`);
    return result === "";
}

/* ************************************************************************************************ */
/* 新版元素识别 (需要另外安装pocoservice) */

/* ************************************************************************************************ */
function startPoco() {
    // root.executeRootCommand('adb forward --remove tcp:10080');
    // root.executeRootCommand('adb forward --remove tcp:10081');
    // root.killPackage("com.netease.open.pocoservice");
    root.executeRootCommand('adb forward --no-rebind tcp:10080 tcp:10080');
    root.executeRootCommand('adb forward --no-rebind tcp:10081 tcp:10081');
    root.executeRootCommand('am instrument -w -e debug false -e class com.netease.open.pocoservice.InstrumentedTestAsLauncher com.netease.open.pocoservice/androidx.test.runner.AndroidJUnitRunner');
    console.log('poco结束');
}


function UiPoco() {
    this.conditions = {};      // 存储筛选条件
    this.copySelector = null;
    this.pollingInterval = 500; // 轮询间隔（ms）
}

/**
 * 将相对坐标（0~1之间）转换为绝对坐标（像素点）
 * @param {[number, number]} pos 相对坐标 [x, y]
 * @param {[number, number]} resolution 屏幕分辨率 [width, height]
 * @returns {[number, number]} 绝对坐标 [x, y]
 */
function relativeToAbsolute(pos, resolution) {
    resolution = resolution ? resolution : [$device.width, $device.height];
    const [relX, relY] = pos;
    const [width, height] = resolution;
    const absX = Math.round(relX * width);
    const absY = Math.round(relY * height);
    return [absX, absY];
}


/**
 * 递归查找匹配指定文本内容的节点（支持精确与模糊匹配）
 * @param {Object} node - 当前节点对象（树结构）
 * @param {string} targetText - 要匹配的目标文本内容
 * @param {string} label - 要匹配的字段名（如 'text'、'name' 等，支持驼峰）
 * @param {Array} result - 存放匹配节点的数组（用于递归中累积结果）
 * @param {boolean} precise - 是否启用精准匹配（true 表示 ===，false 表示包含匹配）
 * @returns {Array} 匹配到的 PocoUiElement 节点数组
 */
function findNodes(node, targetText, label, result, precise) {
    result = result || []; // 初始化结果数组
    precise = typeof precise === 'boolean' ? precise : true; // 默认启用精准匹配

    if (!node) return result; // 空节点直接返回

    const key = camelToHyphen(label); // 将驼峰形式转换为中划线属性名
    const value = node[key] || (node.payload && node.payload[key]); // 获取字段值

    // 判断是否匹配（根据 precise 决定是精确匹配还是包含匹配）
    const isMatch = precise
        ? value === targetText
        : (typeof value === 'string' && value.includes(targetText));

    if (isMatch) {
        // 如果有位置信息，转换为绝对坐标
        if (node.payload && node.payload.pos) {
            node.payload.pos = relativeToAbsolute(node.payload.pos);
        }
        // 封装为 PocoUiElement 并加入结果数组
        result.push(new PocoUiElement(node));
    }

    // 递归处理子节点
    if (Array.isArray(node.children)) {
        for (let child of node.children) {
            findNodes(child, targetText, label, result, precise);
        }
    }

    return result; // 返回所有匹配结果
}


function camelToHyphen(str) {
    return str
        .replace(/([A-Z])/g, "-$1")  // 匹配大写字母并添加连字符前缀[1,4](@ref)
        .toLowerCase()               // 统一转为小写
        .replace(/^-/, "");          // 处理首字母大写的情况（如"ResourceId"→"resource-id"）
}

//创建副本
UiPoco.prototype.copy = function () {
    this.copySelector = this._getXMl();
    return this;
};

// 在原型上添加链式条件设置方法
UiPoco.prototype.text = function (t) {
    this.conditions.text = t;
    return this;
};

// 在原型上添加链式条件设置方法
UiPoco.prototype.name = function (t) {
    this.conditions.name = t;
    return this;
};

UiPoco.prototype.id = function (resId) {
    this.conditions.resourceId = resId;
    return this;
};

UiPoco.prototype.className = function (cls) {
    this.conditions.className = cls; // 映射后的属性名
    return this;
};


/**
 * 获取元素json数据
 * @param isRefresh 是否刷新
 * @returns {*}
 * @private
 */
UiPoco.prototype._getXMl = function (isRefresh) {
    try {
        let res = $http.get('http://127.0.0.1:10080/hierarchy', {
            timeout: 5000  // 5秒超时
        });
        let resStr = res.body.string();
        if (!resStr || resStr == '{"name":"<Root>","payload":{"visible":true,"zOrders":{"global":0,"local":0},"size":[0,0],"anchorPoint":[0.5,0.5],"pos":[0,0],"name":"<Root>","scale":[0,0],"type":"Root"}}') {
            if (isRefresh) {
                return null;
            }
            threads.start(function () {
                try {
                    startPoco();
                } catch (e) {
                    console.error("启动 Poco 出错：" + e);
                }
            });
            return this._getXMl(true);
        }
        return JSON.parse(resStr);
    } catch (e) {
        console.error("获取poco元素出错：" + e);
        threads.start(function () {
            try {
                startPoco();
            } catch (e) {
                console.error("启动 Poco 出错：" + e);
            }
        });
        return null;
    }

}


// 元素查找逻辑（原型方法）
UiPoco.prototype._parseElements = function () {
    let xml = null;
    if (this.copySelector) {
        xml = this.copySelector;
    } else {
        xml = this._getXMl();
    }

    let res = [];
    if (xml == null) {
        return res
    }
    for (let key in this.conditions) {
        let expected = this.conditions[key];
        if (!expected) {
            this.conditions;
        }
        res = findNodes(xml, expected, key, res);
    }
    return res;
}


//取查找到的第一个
UiPoco.prototype.findOne = function (timeout) {
    return this.findOneSync(true, timeout);
}

//取查找到的所有数组
UiPoco.prototype.findList = function (timeout) {
    return this.findOneSync(false, timeout);
}

// 同步查找方法
UiPoco.prototype.findOneSync = function (isFidOne, timeout) {
    timeout = timeout || 5000; // 默认超时时间
    let start = Date.now();
    while (Date.now() - start < timeout) {
        let elements = this._parseElements();
        if (elements.length > 0) {
            return isFidOne ? elements[0] : elements;
        }
        sleep(this.pollingInterval);
    }
    return null; // 超时返回 null
};

UiPoco.prototype.click = function () {
    if (this.queyData && this.queyData.length > 0) {
        root.rootTap(this.queyData.payload.pos[0], this.queyData.payload.pos[1]);
    }
};


UiPoco.prototype.getXY = function () {
    if (this.queryData && this.queryData.payload && Array.isArray(this.queryData.payload.pos)) {
        return {
            x: this.queryData.payload.pos[0],
            y: this.queryData.payload.pos[1]
        };
    } else {
        console.warn("获取坐标失败：queryData 无效");
        return null;
    }
};

/**
 * 查找多个指定文本（支持精确/模糊匹配）并返回它们的坐标，未找到的返回 null
 * @param {Array} configs - 要查找的配置数组，每项形如 { word: "文本", isEquals: true/false }
 * @param {number} timeout - 超时时间（毫秒）
 * @returns {Array} 返回包含坐标的数组，格式为 [{text: "文本1", x: 100, y: 200}, null, ...]
 */
UiPoco.prototype.findMultipleTexts = function (configs, timeout) {
    timeout = timeout || 5000;
    let start = Date.now();
    let results = new Array(configs.length).fill(null);

    while (Date.now() - start < timeout) {
        let xml = this._getXMl();
        if (!xml) {
            sleep(this.pollingInterval);
            continue;
        }

        for (let i = 0; i < configs.length; i++) {
            if (results[i] !== null) continue; // 已找到的跳过
            let {word, isEquals} = configs[i];
            let nodes = findNodes(xml, word, 'text', [], isEquals); // 根据 isEquals 精确/模糊查找
            if (nodes.length > 0) {
                let node = nodes[0];
                results[i] = {
                    text: word,
                    x: node.pos.x,
                    y: node.pos.y
                };
            }
        }

        if (!results.includes(null)) {
            return results;
        }

        sleep(100);
    }

    return results;
};


// 元素操作类（构造函数模式）
function PocoUiElement(attrs) {
    // 解析坐标
    this.pos = {
        x: attrs.payload.pos[0],
        y: attrs.payload.pos[1]
    };
    this.attrs = attrs; // 存储映射后的属性[2,6](@ref)
}

// 元素操作方法（定义在原型上）
PocoUiElement.prototype.click = function () {
    root.rootTap(this.pos.x, this.pos.y);
};

PocoUiElement.prototype.getXY = function () {
    if (this.pos && typeof this.pos.x === "number" && typeof this.pos.y === "number") {
        return {
            x: this.pos.x,
            y: this.pos.y,
        };
    } else {
        console.warn("getXY: pos 坐标无效 ->", this.pos);
        return {x: -1, y: -1};
    }
};


root.UiPoco = UiPoco
/* ************************************************************************************************ */
/* 元素点击类 */

/* ************************************************************************************************ */
function RootUiSelector() {
    this.conditions = {};      // 存储筛选条件
    this.copySelector = null;
    this.pollingInterval = 500; // 轮询间隔（ms）
}

//创建副本
RootUiSelector.prototype.copy = function () {
    this.copySelector = this._getXMl();
    return this;
};

// 在原型上添加链式条件设置方法
RootUiSelector.prototype.text = function (t) {
    this.conditions.text = t;
    return this; // 支持链式调用
};

RootUiSelector.prototype.id = function (resId) {
    this.conditions.resourceId = resId;
    return this;
};

RootUiSelector.prototype.className = function (cls) {
    this.conditions.className = cls; // 映射后的属性名
    return this;
};

// XML 属性解析方法（处理保留字）
RootUiSelector.prototype._parseAttributes = function (attrStr) {
    // log('attrStr',attrStr)
    let attrs = {};
    let regex = /([^\s=">]+)="((?:\\"|[^"])*)"/g;
    let match;
    while (match = regex.exec(attrStr)) {
        // log('key---',match[1],'val',match[2])
        let key = match[1];
        key = key === 'class' ? 'className' : key;
        attrs[key] = match[2];
    }
    return attrs;
};

RootUiSelector.prototype._getXMl = function () {
    let savePath = `/sdcard/doudoubadingzi/`;
    let xmlPath = `${savePath}ui_dump.xml`;

    files.createWithDirs(savePath);

    if (files.exists(xmlPath)) {
        files.remove(xmlPath);
        console.log(" 旧 XML 删除成功");
    }

    console.log("执行 dump 命令");
    let result = shell(`su -c "uiautomator dump ${xmlPath}"`, true);
    // console.log("dump 返回结果：", result);

    // 等待文件写入完成，最多等 5 秒
    let retry = 0;
    while (!files.exists(xmlPath) && retry < 10) {
        console.log(`等待 XML 生成中 (${retry + 1})...`);
        sleep(500);
        retry++;
    }

    if (files.exists(xmlPath)) {
        console.log("XML 文件已生成，开始读取");
        return files.read(xmlPath);
    } else {
        console.error("dump 失败，XML 文件仍不存在！");
        return '';
    }
};


// 元素查找逻辑（原型方法）
RootUiSelector.prototype._parseElements = function () {
    let xml = null;
    if (this.copySelector) {
        xml = this.copySelector;
    } else {
        xml = this._getXMl();
    }
    let elements = [];
    let nodeRegex = /<node([^>]*)>/g;

    let match;
    while (match = nodeRegex.exec(xml)) {
        let attrs = this._parseAttributes(match[1]);
        // log('attrs',attrs)
        if (this._checkConditions(attrs)) {
            elements.push(new RootUiElement(attrs));
        }
    }
    return elements;
};

function camelToHyphen(str) {
    return str
        .replace(/([A-Z])/g, "-$1")  // 匹配大写字母并添加连字符前缀[1,4](@ref)
        .toLowerCase()               // 统一转为小写
        .replace(/^-/, "");          // 处理首字母大写的情况（如"ResourceId"→"resource-id"）
}


// 条件检查方法
RootUiSelector.prototype._checkConditions = function (attrs) {
    for (let key in this.conditions) {
        let expected = this.conditions[key];
        let actual = attrs[camelToHyphen(key)];
        if (expected instanceof RegExp && !expected.test(actual)) return false;
        if (expected !== actual) return false;
    }
    return true;
};

//取查找到的第一个
RootUiSelector.prototype.findOne = function (timeout) {
    return this.findOneSync(true, timeout);
}

//取查找到的所有数组
RootUiSelector.prototype.findList = function (timeout) {
    return this.findOneSync(false, timeout);
}

// 同步查找方法
RootUiSelector.prototype.findOneSync = function (isFidOne, timeout) {
    timeout = timeout || 5000; // 默认超时时间
    let start = Date.now();
    while (Date.now() - start < timeout) {
        let elements = this._parseElements();
        if (elements.length > 0) {
            return isFidOne ? elements[0] : elements;
        }
        sleep(this.pollingInterval);
    }
    return null; // 超时返回 null
};


// 元素操作类（构造函数模式）
function RootUiElement(attrs) {
    // 解析坐标
    let boundsMatch = attrs.bounds.match(/\d+/g).map(Number);
    this.bounds = {
        x1: boundsMatch[0],
        y1: boundsMatch[1],
        x2: boundsMatch[2],
        y2: boundsMatch[3]
    };
    this.attrs = attrs; // 存储映射后的属性[2,6](@ref)
}

// 元素操作方法（定义在原型上）
RootUiElement.prototype.click = function () {
    root.rootTap((this.bounds.x1 + this.bounds.x2) / 2, (this.bounds.y1 + this.bounds.y2) / 2);
};

RootUiElement.prototype.getText = function () {
    return this.attrs.text || '';
};

RootUiElement.prototype.getAttr = function (name) {
    return this.attrs[name];
};

root.RootUiSelector = RootUiSelector;


/* ************************************************************************************************ */
/* 元素的一些实用方法封装 */
/* ************************************************************************************************ */
uiSelectorUtils = {};
/**
 * 应用商店执行APP安装 (必须先跳到应用商店再执行该方法,如果已安装的话会直接打开该APP)
 * @returns
 */
uiSelectorUtils.appStoreInstall = () => {
    var brand = $device.brand;
    log(`设备型号为: ${brand}`);
    let item = null;
    switch (brand) {
        case "Redmi":
            item = new RootUiSelector().copy().id('com.xiaomi.market:id/detail_action_container').findOne(1000);
            if (item) {
                item.click();
                return true;
            }
            break;
        case "Xiaomi":
            item = new RootUiSelector().copy().id('com.xiaomi.market:id/detail_action_container').findOne(1000);
            if (item) {
                item.click();
                return true;
            }
            break;
        default:
            log('未找到对应的设备型号')
    }
    return false;
}


root.uiSelectorUtils = uiSelectorUtils;


/* ************************************************************************************************ */
/* 修改设备信息 */
/* ************************************************************************************************ */
var devicesInfo = {}

//参数自行构造，要修改什么就填入什么
// model	设备型号（例如 Pixel 7、MI 11）	Pixel 7	Build.MODEL
// brand	品牌（厂商自定义标识）	google / xiaomi	Build.BRAND
// serial	设备序列号（Android 10+ 需特权权限）	ABC123XYZ	Build.getSerial()（需权限）
// fingerprint	系统构建标识，唯一标识一个 ROM 编译版本	google/redfin/redfin:12/SP1A...	Build.FINGERPRINT
// manufacturer	制造商名（有时与 brand 不同）	Xiaomi	Build.MANUFACTURER
// release	Android 系统版本（大版本号）	12 / 13 / 14 / 20（伪造值）	Build.VERSION.RELEASE
// sdk_int	Android API 级别（整数，代表系统版本）	30 (Android 11) / 34 (Android 14)	Build.VERSION.SDK_INT
// android_id	Android ID，设备首次启动后生成的随机字符串	a8f4b2d3c0e4912f	Settings.Secure.getString(..., ANDROID_ID)
// oaid	Open Anonymous ID（国产手机支持的匿名广告标识符，类似 IDFA）	a9d8321f-19aa-4f0d-a1cf-cd9a6fe9b091	第三方 SDK 获取（如 MSA 接口）
// mac_address	设备的 WiFi MAC 地址（Android 6 后默认返回随机地址，需特权权限访问真实）	88:11:22:33:44:55	通过 NetworkInterface、getifaddrs 等方式
//如：let parm = {
//     model: "Pixel 7",
//     brand: "Google",
//     serial: "ABC123XYZ",
//     fingerprint: "google/redfin/redfin:12/SP1A.210812.016/7679548:user/release-keys",
//     manufacturer: "Google",
//     release: "12",
//     sdk_int: 31,
//     android_id: "a8f4b2d3c0e4912f",
//     oaid: "a9d8321f-19aa-4f0d-a1cf-cd9a6fe9b091",
//     mac_address: "88:11:22:33:44:55"
// };


devicesInfo.updDevicesInfo = (parm) => {
    console.log('updDevicesInfo')
    console.log('parm---2', parm)
    try {
        let res = $http.post('http://127.0.0.1:18178/upd_devices', parm, {
            headers: {
                'Content-Type': 'application/json'
            },
            timeout: 5000
        });

        if (res.statusCode >= 200 && res.statusCode < 300) {
            console.log('修改设备信息状态:', res.body.string())
            return true;
        } else {
            console.log('修改设备信息状态:', res.body.string())
            console.error("请求失败，状态码: " + res.statusCode);
            return false;
        }
    } catch (e) {
        console.error("请求发送失败: " + e);
        return false;
    }
}

root.devicesInfo = devicesInfo;


module.exports = root

