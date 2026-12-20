// 引入测试需要的Mock
if (typeof require !== 'undefined') {
    require('./mock_autojs.js');
}

/**
 * 设置管理器模块
 * 负责读写本地永久性的配置文件 settings.json
 */
var settingsFilePath = files.path("./settings.json");

function getSettings() {
    if (!files.exists(settingsFilePath)) {
        return {};
    }
    try {
        var text = files.read(settingsFilePath);
        return JSON.parse(text);
    } catch (e) {
        return {};
    }
}

/**
 * 添加监控联系人
 * @param {string} name 联系人名称
 * @param {string} matchType "exact"(相同) 或 "contains"(包含)
 * @param {number} vibrateTimeSec 振动时长
 */
function addContact(name, matchType, vibrateTimeSec) {
    var settings = getSettings();
    // 限制最大振动时间为5秒
    var timeLimit = Math.min(vibrateTimeSec, 5);
    settings[name] = {
        matchType: matchType,
        vibrateTime: timeLimit
    };
    // 写入永久性本地 json 配置中
    files.write(settingsFilePath, JSON.stringify(settings, null, 4));
}

function clearSettings() {
    files.write(settingsFilePath, "{}");
}

// 导出给外部或测试使用
if (typeof module !== 'undefined') {
    module.exports = {
        getSettings: getSettings,
        addContact: addContact,
        clearSettings: clearSettings
    };
}
