/**
 * ============================================================
 * 米游社签到 —— 常量配置
 * ------------------------------------------------------------
 * 集中维护各游戏的界面标识、包名与 UI 引擎所需常量。
 *
 * 维护提示:
 *   1. 如果米游社 App 更新后某个分区 Tab 名称变了，
 *      只需更新对应游戏的 uiTabName 或 uiAliases。
 *   2. 游戏 App 对应的包名、主 Activity 如有变化，只需更新 packageName。
 *   3. 新增一款游戏时，在这里加一个条目，再在 tasks/registry.js
 *      登记一下即可，无需改动其它代码。
 * ============================================================
 */

/**
 * 各游戏定义
 *
 * 字段说明:
 *   key        内部标识，与任务注册表一致
 *   name       游戏正式名称（日志用）
 *   shortName  简称
 *   taskId     签到任务 ID（会被持久化，一经发布不要修改）
 *   taskIdGLog 游戏内每日登录任务 ID（会被持久化，一经发布不要修改）
 *   uiTabName  米游社 App 首页顶部 Tab 文本
 *   uiAliases  该分区可能出现的其它名称，用于容错匹配
 *   packageName 游戏 App 包名（用于"打开游戏 App"）
 *   launchActivity 游戏 App 主 Activity（可选，缺省用系统默认启动）
 */
const GAMES = {
    genshin: {
        key: 'genshin',
        name: '原神',
        shortName: '原神',
        taskId: 'genshin',
        taskIdGLog: 'genshin_gl',
        uiTabName: '原神',
        uiAliases: ['原神'],
        packageName: 'com.mihoyo.hyperion', // 米游社
        gamePackageName: 'com.miHoYo.Yuanshen',
        // 不指定 Activity，使用系统默认启动
        gameLaunchActivity: '',
    },
    starrail: {
        key: 'starrail',
        name: '崩坏：星穹铁道',
        shortName: '星穹铁道',
        taskId: 'starrail',
        taskIdGLog: 'starrail_gl',
        uiTabName: '崩坏：星穹铁道',
        uiAliases: ['崩坏：星穹铁道', '星穹铁道', '崩铁'],
        packageName: 'com.mihoyo.hyperion',
        gamePackageName: 'com.miHoYo.hkrpg',
        gameLaunchActivity: '',
    },
    zzz: {
        key: 'zzz',
        name: '绝区零',
        shortName: '绝区零',
        taskId: 'zzz',
        taskIdGLog: 'zzz_gl',
        uiTabName: '绝区零',
        uiAliases: ['绝区零'],
        packageName: 'com.mihoyo.hyperion',
        gamePackageName: 'com.miHoYo.Nap',
        gameLaunchActivity: '',
    },
    honkai3: {
        key: 'honkai3',
        name: '崩坏3',
        shortName: '崩坏3',
        taskId: 'honkai3',
        taskIdGLog: 'honkai3_gl',
        uiTabName: '崩坏3',
        uiAliases: ['崩坏3', '崩坏三'],
        packageName: 'com.mihoyo.hyperion',
        gamePackageName: 'com.miHoYo.bh3',
        gameLaunchActivity: '',
    },
};

/**
 * 米游社 App 相关信息
 */
const APP = {
    /** 包名 */
    packageName: 'com.mihoyo.hyperion',
    /** 主界面 Activity */
    mainActivity: 'com.mihoyo.hyperion.main.HyperionMainActivity',
};

/**
 * 按 key 获取游戏定义
 * @param {string} key 游戏标识，如 'genshin'
 * @returns {object|null}
 */
function getGame(key) {
    return GAMES[key] || null;
}

/**
 * 获取全部游戏定义的数组形式
 * @returns {Array<object>}
 */
function getAllGames() {
    return Object.keys(GAMES).map(function (key) {
        return GAMES[key];
    });
}

module.exports = {
    GAMES: GAMES,
    APP: APP,
    getGame: getGame,
    getAllGames: getAllGames,
};