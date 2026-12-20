/**
 * 免打包热更新宿主壳程序 (main.js)
 * 作用：初始化运行环境，检查权限，拉取远程脚本并动态执行。若失败则回滚到本地备份脚本。
 * 兼容性说明：采用 ES5 编写，适配 AutoX.js (Rhino 引擎)。
 */

// 1. 定义配置项（用户可根据实际托管链接修改此处）
var REMOTE_SCRIPT_URL = "https://gcore.jsdelivr.net/gh/hjhashd/my-auto-script@main/remote_video_bot.js"; 
var HTTP_TIMEOUT = 5000; // 网络请求超时时间（毫秒）

main();

function main() {
    toastLog("壳程序已启动，正在检查权限...");

    // 2. 检查悬浮窗权限（以便显示日志悬浮窗或控制面板）
    checkFloatyPermission();

    // 3. 检查并确保无障碍服务已开启
    checkAccessibilityPermission();

    // 4. 尝试拉取并执行远程脚本
    toastLog("正在连接远程服务器...");
    fetchAndRunRemoteScript();
}

/**
 * 检查无障碍服务权限，未开启则引导开启
 */
function checkAccessibilityPermission() {
    if (auto.service == null) {
        toastLog("检测到未开启无障碍服务，准备跳转设置页...");
        sleep(1000);
        // 跳转到系统的无障碍设置页面
        app.startActivity({
            action: "android.settings.ACCESSIBILITY_SETTINGS"
        });
        // 阻塞等待，直到用户手动开启无障碍服务
        auto.waitFor();
        toastLog("无障碍服务已成功开启！");
    } else {
        log("无障碍服务正常已开启。");
    }
}

/**
 * 检查并申请悬浮窗权限
 */
function checkFloatyPermission() {
    if (!floaty.checkPermission()) {
        toastLog("检测到未开启悬浮窗权限，准备跳转申请...");
        sleep(1000);
        floaty.requestPermission();
        // 挂起等待 2 秒让用户操作，不强制阻塞
        sleep(2000);
    } else {
        log("悬浮窗权限正常已开启。");
    }
}

/**
 * 尝试从远程拉取最新的脚本并动态执行
 */
function fetchAndRunRemoteScript() {
    try {
        var response = http.get(REMOTE_SCRIPT_URL, {
            timeout: HTTP_TIMEOUT,
            headers: {
                "User-Agent": "Mozilla/5.0 (Linux; Android 11) AutoX.js Shell Agent"
            }
        });
        
        if (response.statusCode === 200) {
            var code = response.body.string();
            if (code && code.trim().length > 0) {
                toastLog("成功获取最新远程脚本！启动执行...");
                // 动态注入脚本执行。参数一为引擎名称，参数二为代码字符串
                engines.execScript("remote_video_bot", code);
                // 执行完毕后退出壳程序，防止重复运行
                exit();
            } else {
                throw new Error("下载的脚本内容为空");
            }
        } else {
            throw new Error("HTTP 错误，状态码: " + response.statusCode);
        }
    } catch (err) {
        log("加载远程脚本失败: " + err.message);
        toastLog("网络异常，5秒超时已达，即将加载本地备份脚本...");
        sleep(1500);
        runLocalBackup();
    }
}

/**
 * 运行本地备份脚本（容错回滚）
 */
function runLocalBackup() {
    var backupPath = "./backup_bot.js";
    if (files.exists(backupPath)) {
        var backupCode = files.read(backupPath);
        if (backupCode && backupCode.trim().length > 0) {
            toastLog("成功加载本地备份脚本！");
            engines.execScript("backup_bot", backupCode);
            exit();
        } else {
            toastLog("错误：本地备份脚本内容为空！");
        }
    } else {
        toastLog("错误：未找到本地备份脚本 (" + backupPath + ")，无法运行！");
    }
}
