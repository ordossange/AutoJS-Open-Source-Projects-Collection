/**
 * 安装APK应用程序
 * @param {string} path APK文件路径
 * @returns {boolean} 安装是否成功
 * @example
 * // 安装指定路径的APK
 * installApk('/sdcard/localsend.apk');
 */
const installApk = (path) => {
    shell(`cp ${path} /data/local/tmp/localsend.apk`, true);
    let result = shell("pm install -r /data/local/tmp/localsend.apk", true);
    shell("rm /data/local/tmp/localsend.apk", true);
    return result.code === 0
}

/**
 * 卸载APK应用程序
 * @param {string} packageName 应用程序包名
 * @returns {boolean} 卸载是否成功
 * @example
 * // 卸载指定包名的应用
 * uninstallApk("org.localsend.localsend_app");
 */
const uninstallApk = (packageName) => {
    let result = shell(`pm uninstall ${packageName}`, true);
    return result.code === 0
}

/**
 * 获取节点树到指定文件夹
 * @param {string} path 保存路径
 * @returns {boolean} 保存是否成功
 * @example
 * // 获取节点树到指定文件夹
 * getNodeTree('/sdcard/node_tree.xml');
 */
const getNodeTree = (path) => {
    shell(`uiautomator dump ${path}`, true);
    return files.exists(path)
}

/**
 * 获取xml节点树文件的json数据
 * @param {string} path xml文件路径
 * @returns {object} json数据
 * @example
 * // 获取xml节点树文件的json数据
 * getNodeTreeJson('/sdcard/node_tree.xml');
 */
const getNodeTreeJson = (path) => {
    let xml = files.read(path);
    let dom = org.jsoup.Jsoup.parse(xml);
    let nodes = dom.getElementsByTag("node");
    let json = {};
    for (let i = 0; i < nodes.size(); i++) {
        let node = nodes.get(i);
        json[node.attr("resource-id")] = node.attr("text");
    }
    return json;
}

/**
 * 根据包名杀死后台
 */
const killBackground = (packageName) => {
    shell(`am force-stop ${packageName}`, true);
}

/**
 * 清空除了指定包名的其他后台进程
 * @param {string} packageName 包名
 * @example
 * // 清空除了指定包名的其他后台进程
 */
const killAllBackground = (packageName) => {
    let result = shell("ps", true);
    log(result)
    let lines = result.result.split("\n");
    for (let i = 0; i < lines.length; i++) {
        let line = lines[i];
        if (line.includes(packageName)) {
            continue;
        }
        let pid = line.split(" ")[1];
        shell(`kill ${pid}`, true);
    }
}

/**
 * 获取运行中的后台应用包名列表
 */
const getBackgroundAppList = () => {
    let psResult = shell("ps -ef", true);
    if (!psResult || !psResult.result) {
        console.error("无法获取进程信息");
        exit();
    }
    let lines = psResult.result.trim().split('\n');

    // 过滤出含 u0_a 的行（普通用户App进程多在这里）
    let appProcesses = lines.filter(line => line.indexOf("u0_a") >= 0);

    let appPkgs = new Set();
    for (let line of appProcesses) {
        let parts = line.trim().split(/\s+/);
        let cmd = parts[parts.length - 1]; // 命令行/包名通常是最后一列
        if (cmd && cmd.includes('.')) {
            appPkgs.add(cmd);
        }
    }
    return Array.from(appPkgs)
}

/**
 * 获取当前包名以及Activity
 */
const getCurrentActivity = () => {
    let result = shell("dumpsys activity activities | grep mResumedActivity", true);
    let match = result.result.match(/([a-zA-Z0-9_.]+)\/([a-zA-Z0-9_.]+)/);
    return {
        packageName: match[1],
        activity: match[2]
    }
}