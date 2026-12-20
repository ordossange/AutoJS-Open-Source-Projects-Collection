/**
 * PLXT - 引导脚本（Bootstrap）
 * 用于热更新：检查版本、下载脚本、执行主脚本
 */

// ==================== 配置 ====================
const CONFIG = {
    SERVER_URL: "https://example.com",
    BASE_PATH: "/storage/emulated/0/plxt",
    MAIN_SCRIPT_NAME: "main.js",
    VERSION_FILE_NAME: "version.json",
    BOOTSTRAP_VERSION: "1.0.0",
    SERVER_TIMEOUT: 15000,
    MAX_RETRIES_PER_SERVER: 2
};

// ==================== 工具函数 ====================
function log(msg) {
    console.log("[Bootstrap] " + msg);
}

var Utils = {
    createDir: function(path) {
        try {
            var dir = new java.io.File(path);
            if (!dir.exists()) dir.mkdirs();
            return true;
        } catch (e) {
            log("创建目录失败: " + e);
            return false;
        }
    },

    readJsonFile: function(filePath) {
        try {
            var file = new java.io.File(filePath);
            if (!file.exists()) return null;
            var reader = new java.io.BufferedReader(new java.io.FileReader(file));
            var sb = new java.lang.StringBuilder();
            var line;
            while ((line = reader.readLine()) !== null) sb.append(line);
            reader.close();
            return JSON.parse(sb.toString());
        } catch (e) {
            return null;
        }
    },

    writeJsonFile: function(filePath, data) {
        try {
            var file = new java.io.File(filePath);
            var parentDir = file.getParentFile();
            if (parentDir && !parentDir.exists()) parentDir.mkdirs();
            var writer = new java.io.BufferedWriter(new java.io.FileWriter(file));
            writer.write(JSON.stringify(data, null, 2));
            writer.close();
            return true;
        } catch (e) {
            log("写入文件失败: " + e);
            return false;
        }
    }
};

// URL 编码函数
function encodeUrl(url) {
    try {
        var uri = new java.net.URI(url);
        if (uri.getRawPath() !== null && uri.getRawPath().indexOf(" ") === -1) {
            return url;
        }
        var scheme = uri.getScheme();
        var host = uri.getHost();
        var port = uri.getPort();
        var path = uri.getPath();
        var query = uri.getQuery();

        if (path !== null) {
            var encodedPath = "";
            var segments = path.split("/");
            for (var i = 0; i < segments.length; i++) {
                if (segments[i].length > 0) {
                    encodedPath += "/" + java.net.URLEncoder.encode(segments[i], "UTF-8")
                        .replace(/\+/g, "%20")
                        .replace(/%2F/g, "/")
                        .replace(/%3A/g, ":")
                        .replace(/%2D/g, "-")
                        .replace(/%5F/g, "_")
                        .replace(/%2E/g, ".");
                } else if (i === 0) {
                    encodedPath = "";
                }
            }
            path = encodedPath;
        }

        var result = scheme + "://" + host;
        if (port > 0 && port !== 80 && port !== 443) {
            result += ":" + port;
        }
        result += path;
        if (query !== null) {
            result += "?" + query;
        }

        return result;
    } catch (e) {
        return url.replace(/ /g, "%20");
    }
}

// 下载文件
function downloadFile(url, savePath, callback) {
    threads.start(function() {
        try {
            var res = http.get(url, {
                timeout: 120000
            });

            if (!res || res.statusCode !== 200) {
                throw new Error("HTTP " + (res ? res.statusCode : "无响应"));
            }

            var file = new java.io.File(savePath);
            var parentDir = file.getParentFile();
            if (parentDir && !parentDir.exists()) parentDir.mkdirs();

            var bodyBytes = res.body.bytes();
            if (bodyBytes.length === 0) {
                throw new Error("下载文件为空");
            }

            var output = new java.io.FileOutputStream(file);
            output.write(bodyBytes);
            output.flush();
            output.close();

            log("下载完成: " + bodyBytes.length + " 字节");
            ui.post(function() { callback(true, bodyBytes.length); });
        } catch (e) {
            log("下载失败: " + e);
            try {
                var tempFile = new java.io.File(savePath);
                if (tempFile.exists()) tempFile.delete();
            } catch (delError) {}
            ui.post(function() { callback(false, 0); });
        }
    });
}

// ==================== 主逻辑 ====================
function main() {
    log("========== Bootstrap 启动 ==========");
    log("Bootstrap 版本: " + CONFIG.BOOTSTRAP_VERSION);
    log("服务器地址: " + CONFIG.SERVER_URL);

    // 确保目录存在
    Utils.createDir(CONFIG.BASE_PATH);

    var mainScriptPath = CONFIG.BASE_PATH + "/" + CONFIG.MAIN_SCRIPT_NAME;
    var mainFile = new java.io.File(mainScriptPath);

    // 检查网络是否可用
    if (!checkNetworkAvailable()) {
        log("网络不可用，尝试执行本地脚本");
        if (mainFile.exists() && mainFile.length() >= 100) {
            execMainScript();
        } else {
            log("本地脚本不存在，无法运行");
        }
        return;
    }

    // 先检查服务器版本
    log("检查服务器版本...");
    var versionUrl = CONFIG.SERVER_URL + "/api/version";
    var res = httpGetWithRetry(versionUrl, 2, 15000);

    var needDownload = false;
    var updateData = null;

    if (res && res.body) {
        try {
            var result = JSON.parse(String(res.body.string()));
            if (result && result.success && result.data) {
                var serverVersion = result.data.version;
                var versionPath = CONFIG.BASE_PATH + "/" + CONFIG.VERSION_FILE_NAME;
                var localVersionData = Utils.readJsonFile(versionPath);
                var localVersion = localVersionData ? localVersionData.version : "0.0.0";
                var forceUpdate = result.data.force_update || false;

                log("服务器版本: " + serverVersion + ", 本地版本: " + localVersion);
                log("强制更新: " + forceUpdate);

                // 判断是否需要更新
                if (serverVersion && (serverVersion !== localVersion || forceUpdate)) {
                    log("需要更新: " + (forceUpdate ? "强制更新" : "新版本: " + serverVersion));
                    needDownload = true;
                    updateData = result.data;
                } else {
                    log("已是最新版本");
                }
            }
        } catch (e) {
            log("解析版本信息失败: " + e);
        }
    } else {
        log("无法连接服务器，使用本地脚本");
    }

    // 如果需要更新，下载并执行
    if (needDownload && updateData) {
        log("开始下载更新...");
        downloadUpdate(updateData, true);
        return;
    }

    // 不需要更新，检查本地脚本
    if (!mainFile.exists()) {
        log("主脚本不存在，首次启动");
        downloadAndRun(null);
        return;
    }

    if (mainFile.length() < 100) {
        log("主脚本文件过小或损坏，重新下载");
        mainFile.delete();
        downloadAndRun(null);
        return;
    }

    // 执行本地脚本
    log("执行主脚本: " + mainScriptPath + " (" + mainFile.length() + " bytes)");
    if (execMainScript()) {
        log("脚本执行成功");
    } else {
        log("主脚本执行失败，尝试重新下载");
        mainFile.delete();
        downloadAndRun(null);
    }
}

// 网络状态检测
function checkNetworkAvailable() {
    try {
        var cm = context.getSystemService(android.content.Context.CONNECTIVITY_SERVICE);
        if (cm === null) return true;

        if (device.sdkInt >= 23) {
            var network = cm.getActiveNetwork();
            if (network === null) return false;

            var capabilities = cm.getNetworkCapabilities(network);
            if (capabilities === null) return false;

            return capabilities.hasTransport(android.net.ConnectivityManager.TRANSPORT_WIFI) ||
                   capabilities.hasTransport(android.net.ConnectivityManager.TRANSPORT_CELLULAR) ||
                   capabilities.hasTransport(android.net.ConnectivityManager.TRANSPORT_ETHERNET);
        }

        var info = cm.getActiveNetworkInfo();
        return info !== null && info.isConnected();
    } catch (e) {
        return true;
    }
}

// 带重试的 HTTP GET 请求
function httpGetWithRetry(url, maxRetries, timeout) {
    maxRetries = maxRetries || 3;
    timeout = timeout || 45000;

    if (typeof http === 'undefined' || typeof http.get !== 'function') {
        return null;
    }

    for (var i = 0; i < maxRetries; i++) {
        try {
            if (i > 0) {
                var delay = Math.min(1000 * Math.pow(2, i - 1), 8000);
                java.lang.Thread.sleep(delay);
            }

            var res = http.get(url, {
                timeout: timeout
            });

            if (res && res.statusCode === 200) {
                return res;
            }
        } catch (e) {
            log("HTTP GET 异常 (" + (i + 1) + "/" + maxRetries + "): " + e);
        }
    }

    return null;
}

function checkUpdateInBackground() {
    threads.start(function() {
        try {
            if (!checkNetworkAvailable()) {
                return;
            }

            var versionUrl = CONFIG.SERVER_URL + "/api/version";
            var res = httpGetWithRetry(versionUrl, 3, 30000);

            if (!res || !res.body) return;

            var result = null;
            try {
                result = JSON.parse(String(res.body.string()));
            } catch (parseErr) {
                return;
            }

            if (!result) return;

            if (result.success && result.data) {
                var serverVersion = result.data.version;
                var versionPath = CONFIG.BASE_PATH + "/" + CONFIG.VERSION_FILE_NAME;
                var localVersionData = Utils.readJsonFile(versionPath);
                var localVersion = localVersionData ? localVersionData.version : "0.0.0";
                var forceUpdate = result.data.force_update || false;

                log("服务器版本: " + serverVersion + ", 本地版本: " + localVersion);
                log("强制更新: " + forceUpdate);
                log("下载路径: " + (result.data.download_path || result.data.script_url));

                // 版本号不同 或 强制更新时，执行更新
                if (serverVersion && (serverVersion !== localVersion || forceUpdate)) {
                    log("需要更新: " + (forceUpdate ? "强制更新" : "新版本: " + serverVersion + " (本地: " + localVersion + ")"));
                    downloadUpdate(result.data, false);
                }
            }
        } catch (e) {
            log("检查更新失败: " + e);
        }
    });
}

function downloadAndRun(serverData) {
    if (!serverData) {
        threads.start(function() {
            if (!checkNetworkAvailable()) {
                log("网络不可用");
                return;
            }

            var versionUrl = CONFIG.SERVER_URL + "/api/version";
            var res = httpGetWithRetry(versionUrl, 3, 30000);

            if (res && res.body) {
                try {
                    var result = JSON.parse(String(res.body.string()));
                    if (result && result.success && result.data) {
                        downloadUpdate(result.data, true);
                    } else {
                        log("服务器返回失败或无数据");
                    }
                } catch (e) {
                    log("解析响应失败: " + e);
                }
            } else {
                log("服务器连接失败");
            }
        });
        return;
    }

    downloadUpdate(serverData, true);
}

function downloadUpdate(data, runAfterDownload) {
    var mainScriptPath = CONFIG.BASE_PATH + "/" + CONFIG.MAIN_SCRIPT_NAME;
    var versionPath = CONFIG.BASE_PATH + "/" + CONFIG.VERSION_FILE_NAME;
    var tempPath = CONFIG.BASE_PATH + "/temp_" + CONFIG.MAIN_SCRIPT_NAME;

    // 获取脚本URL，如果没有则使用配置中的路径
    var scriptUrl = data.script_url || data.download_path;
    if (!scriptUrl) {
        // 如果服务器没提供下载路径，使用默认脚本下载端点
        scriptUrl = "/api/script/download/" + CONFIG.MAIN_SCRIPT_NAME;
    }
    if (!scriptUrl.startsWith("http")) {
        scriptUrl = CONFIG.SERVER_URL + (scriptUrl.startsWith("/") ? "" : "/") + scriptUrl;
    }

    log("下载脚本: v" + data.version);
    log("下载地址: " + scriptUrl);

    downloadFile(encodeUrl(scriptUrl), tempPath, function(success, size) {
        if (!success) {
            log("下载失败");
            return;
        }

        log("下载完成，大小: " + size + " 字节");

        // 验证文件
        var tempFile = new java.io.File(tempPath);
        if (!tempFile.exists() || tempFile.length() < 100) {
            log("文件验证失败");
            tempFile.delete();
            return;
        }

        // 备份旧脚本
        var mainFile = new java.io.File(mainScriptPath);
        if (mainFile.exists()) {
            var backupPath = CONFIG.BASE_PATH + "/backup_" + CONFIG.MAIN_SCRIPT_NAME;
            var oldBackupFile = new java.io.File(backupPath);
            if (oldBackupFile.exists()) oldBackupFile.delete();
            mainFile.renameTo(oldBackupFile);
        }

        // 重命名新脚本
        tempFile.renameTo(mainFile);

        // 保存版本信息
        Utils.writeJsonFile(versionPath, {
            version: data.version,
            download_time: new Date().toISOString()
        });

        log("脚本更新完成: " + data.version);

        if (runAfterDownload || data.force_update) {
            setTimeout(function() {
                execMainScript();
            }, 1000);
        }
    });
}

// 执行主脚本
function execMainScript() {
    var mainScriptPath = CONFIG.BASE_PATH + "/" + CONFIG.MAIN_SCRIPT_NAME;
    var file = new java.io.File(mainScriptPath);

    if (!file.exists() || file.length() < 100) {
        return false;
    }

    try {
        engines.execScriptFile(mainScriptPath);
        return true;
    } catch (e) {
        log("执行主脚本失败: " + e);
        return false;
    }
}

// ==================== 退出处理 ====================
events.on("exit", function() {
    log("Bootstrap 退出");
});

// ==================== 启动 ====================
main();
