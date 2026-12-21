/**
 * ============================================================
 * 聚合签到 —— 常量配置
 * ------------------------------------------------------------
 * 集中维护各 App 的包名、界面标识等常量。
 * ============================================================
 */

const APPS = {
    xiaomi_community: {
        key: 'xiaomi_community',
        name: '小米社区',
        shortName: '小米社区',
        taskId: 'xiaomi_community',
        packageName: 'com.xiaomi.vipaccount',
        mainActivity: '',
        popupKeywords: ['我知道了', '知道了', '下次再说', '暂不更新', '以后再说', '取消', '关闭', '跳过'],
    },
    taobao: {
        key: 'taobao',
        name: '淘宝',
        shortName: '淘宝',
        taskId: 'taobao',
        packageName: 'com.taobao.taobao',
        mainActivity: '',
        popupKeywords: ['我知道了', '知道了', '取消', '关闭', '跳过', '以后再说'],
    },
};

function getApp(key) { return APPS[key] || null; }
function getAllApps() {
    return Object.keys(APPS).map(function (key) { return APPS[key]; });
}

module.exports = { APPS: APPS, getApp: getApp, getAllApps: getAllApps };