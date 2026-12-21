/**
 * 默认配置
 * 定义所有可配置项的默认值与含义。
 */

module.exports = {

    logLevel: 'INFO',
    logToFile: true,
    logKeepDays: 7,

    skipIfDoneToday: true,
    taskRetries: 0,
    randomDelay: true,
    randomDelayMin: 2000,
    randomDelayMax: 6000,
    exitAfterRun: false,

    notifyByToast: true,

    accounts: [],

    /**
     * 界面上"父容器任务"的勾选状态（如 xiaomi_community、taobao）
     * 父容器本身没有执行引擎，不能存进 accounts[].tasks，
     * 但需要持久化，否则下次打开界面主选项会丢失勾选状态。
     */
    checkedParents: [],

    lastSuccessDates: {},
};