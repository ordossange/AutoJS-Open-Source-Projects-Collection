/**
 * 默认配置
 * 定义所有可配置项的默认值与含义。
 * 新增配置项时只需在这里加一个字段，settings 模块会自动处理。
 */

module.exports = {

    // ========== 日志相关 ==========
    logLevel: 'INFO',
    logToFile: true,
    logKeepDays: 7,

    // ========== 执行策略 ==========
    skipIfDoneToday: true,
    taskRetries: 0,
    randomDelay: true,
    randomDelayMin: 2000,
    randomDelayMax: 6000,
    exitAfterRun: false,

    // ========== 通知 ==========
    notifyByToast: true,

    // ========== 游戏内登录参数 ==========
    /** 启动游戏后等待加载的初始延时（毫秒） */
    gameLoginStartDelay: 15000,
    /** 进入游戏后的屏幕点击次数 */
    gameLoginClickCount: 5,
    /** 每次点击之间的间隔（毫秒） */
    gameLoginClickInterval: 3000,
    /** 最后点击完成后、退出前的停留时间（毫秒） */
    gameLoginExitDelay: 15000,

    // ========== 账号列表 ==========
    accounts: [],

    // ========== 签到记录 ==========
    lastSuccessDates: {},
};