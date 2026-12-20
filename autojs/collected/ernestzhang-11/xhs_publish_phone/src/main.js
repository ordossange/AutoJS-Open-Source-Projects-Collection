      
"ui";
/**
 * Xiaohongshu auto publisher - entry point.
 * Each device runs independently to process its assigned account.
 */

var AutoPublisher = require('./core/AutoPublisher');
var logger = require('./utils/logger');
var config = require('./config/config');

var publisher = new AutoPublisher();
var workerThread = null;
var hasStarted = false;
var keepAwakeEnabled = false;
// Persist account name into project config file
var projectDir = (typeof files !== 'undefined' && typeof files.cwd === 'function') ? files.cwd() : ".";
var configFilePath = projectDir + "/src/config/config.js";

function keepScreenAwake() {
    if (keepAwakeEnabled) {
        return;
    }
    try {
        if (typeof device !== 'undefined' && device && typeof device.keepScreenOn === 'function') {
            // 使用较长时长，达到“运行期间常亮”的效果
            device.keepScreenOn(24 * 60 * 60 * 1000);
            keepAwakeEnabled = true;
            logger.info('已开启屏幕常亮');
            return;
        }
    } catch (e) {
        logger.warn('开启屏幕常亮失败: ' + e.message);
    }
}

function loadSavedAccountName() {
    try {
        if (typeof files !== 'undefined') {
            var pathToUse = files.exists(configFilePath) ? configFilePath : null;
            var altPath = projectDir + "/config/config.js";
            if (!pathToUse && files.exists(altPath)) {
                pathToUse = altPath;
            }
            if (pathToUse && files.exists(pathToUse)) {
                var text = files.read(pathToUse);
                // 同时兼容单引号和双引号
                var match = text.match(/account\s*:\s*\{\s*name\s*:\s*['"]([^'"]*)['"]/);
                if (match && match[1]) {
                    config.account.name = match[1];
                    configFilePath = pathToUse;
                    logger.info('Loaded saved account name: ' + config.account.name + ' from ' + pathToUse);
                }
            } else {
                logger.warn('Config file not found for load: ' + configFilePath);
            }
        }
    } catch (e) {
        logger.warn('Load saved account failed: ' + e.message);
    }

    if (typeof logger.setContext === 'function') {
        logger.setContext(config.account.name, config.account.deviceName);
    }
}

function saveAccountName(name) {
    if (!name || name.trim().length === 0) {
        toast("账号名称不能为空");
        return false;
    }
    try {
        if (typeof files !== 'undefined') {
            var pathToUse = files.exists(configFilePath) ? configFilePath : null;
            var altPath = projectDir + "/config/config.js";
            if (!pathToUse && files.exists(altPath)) {
                pathToUse = altPath;
            }
            if (!pathToUse) {
                throw new Error("config file not found: " + configFilePath);
            }
            var text = files.read(pathToUse);
            var trimmedName = name.trim();
            // 转义 JS 字符串字面量中的特殊字符
            var safeName = trimmedName.replace(/\\/g, '\\\\').replace(/'/g, "\\'");
            // 用回调形式避免替换串中的 $1 / $& 等被解释
            var replaced = text.replace(/account\s*:\s*\{\s*name\s*:\s*['"][^'"]*['"]/, function() {
                return "account: {\n        name: '" + safeName + "'";
            });
            if (replaced === text) {
                logger.warn('Account name pattern not found in config; no changes written');
            } else {
                files.write(pathToUse, replaced);
                logger.info('Account name saved to config file: ' + pathToUse);
                configFilePath = pathToUse;
            }
            config.account.name = trimmedName;
            if (typeof logger.setContext === 'function') {
                logger.setContext(trimmedName, config.account.deviceName);
            }
            toast("账号已保存: " + trimmedName);
            return true;
        }
    } catch (e) {
        logger.error('Save account failed: ' + e.message);
    }
    return false;
}

/**
 * Start the publisher once, after optionally updating the account name.
 * @param {string} accountName account name entered in the UI
 */
function triggerStart(accountName) {
    if (hasStarted) {
        return;
    }
    hasStarted = true;

    keepScreenAwake();

    if (accountName && accountName.trim().length > 0) {
        config.account.name = accountName.trim();
    }

    if (typeof logger.setContext === 'function') {
        logger.setContext(config.account.name, config.account.deviceName);
    }

    var runner = function() {
        try {
            logger.info('=== Auto publisher starting ===');
            publisher.start();
        } catch (error) {
            logger.error('Startup error: ' + error.message);
            publisher.stop();
        }
    };

    if (typeof threads !== 'undefined') {
        workerThread = threads.start(runner);
    } else {
        runner();
    }
}

// Listen for script exit events (Auto.js environment)
if (typeof events !== 'undefined') {
    events.on('exit', function() {
        publisher.stop();
        logger.info('Script exited');
        if (workerThread && workerThread.isAlive()) {
            workerThread.interrupt();
        }
    });

    // Error handling
    events.on('error', function(error) {
        logger.error('Script error: ' + error.message);
    });
}

// Process handling for Node.js environments
if (typeof events === 'undefined' && typeof process !== 'undefined') {
    process.on('SIGINT', function() {
        publisher.stop();
        logger.info('Process ending');
        process.exit(0);
    });

    process.on('uncaughtException', function(error) {
        logger.error('Unhandled exception ' + error.message);
        if (typeof publisher.stop === 'function') {
            publisher.stop();
        }
        process.exit(1);
    });
}

// UI entry: allow filling the account name and manually starting the flow
if (typeof ui !== 'undefined') {
    loadSavedAccountName();
    ui.layout(
        <frame>
            <vertical padding="16">
                <text text="账号名称" textSize="16sp" />
                <input id="accountInput" hint="请输入账号名称" text={config.account.name || ''} />
                <horizontal>
                    <button id="saveButton" text="保存" w="0" layout_weight="1" />
                    <button id="runButton" text="运行" w="0" layout_weight="1" />
                </horizontal>
            </vertical>
        </frame>
    );

    ui.saveButton.on("click", function() {
        var accountName = ui.accountInput.text().toString();
        saveAccountName(accountName);
    });

    ui.runButton.on("click", function() {
        if (hasStarted) {
            toast("任务已在运行");
            return;
        }
        var accountName = ui.accountInput.text().toString();
        saveAccountName(accountName);
        ui.runButton.setText("运行中...");
        ui.runButton.setEnabled(false);
        toast("开始运行: " + (accountName || config.account.name));
        triggerStart(accountName);
    });
} else {
    // Non-UI environments start immediately
    triggerStart();
}

    
