/**
 * 全局配置文件
 */

const Config = {
    // 脚本信息
    script: {
        name: '元梦之星自动化脚本',
        version: '1.0.0',
        author: 'Auto Script'
    },

    // 执行时间配置
    schedule: {
        startHour: 8,       // 开始执行时间 (24小时制)
        endHour: 22,        // 结束执行时间
        checkInterval: 60   // 检查间隔 (分钟)
    },

    // 防检测配置（已优化）
    antiDetection: {
        randomDelayMin: 200,    // 最小随机延迟 (ms) - 已优化
        randomDelayMax: 500,    // 最大随机延迟 (ms) - 已优化
        randomOffset: 3,        // 点击随机偏移 (px)
        humanLike: true,        // 模拟人类行为
        fastMode: false         // 快速模式（设为true可进一步加速）
    },

    // 超时配置（已优化）
    timeout: {
        imageSearch: 5000,      // 图像查找超时 (ms) - 已优化
        pageLoad: 20000,        // 页面加载超时 (ms) - 已优化
        networkRecovery: 30000, // 网络恢复等待超时 (ms) - 已优化
        gameLaunch: 45000       // 游戏启动超时 (ms) - 已优化
    },

    // 重试配置
    retry: {
        maxRetries: 3,          // 最大重试次数
        retryDelay: 2000        // 重试延迟 (ms)
    },

    // 图像识别配置
    imageRecognition: {
        threshold: 0.8,         // 默认匹配阈值
        scaleAdaptive: true     // 是否自适应缩放
    },

    // 日志配置
    logging: {
        level: 1,               // 0=DEBUG, 1=INFO, 2=WARN, 3=ERROR
        enableFile: true,       // 是否写入文件
        maxFileSize: 1048576    // 最大日志文件大小 (1MB)
    },

    // 设备配置
    device: {
        keepScreenOn: true,     // 保持屏幕唤醒
        screenOnMinutes: 30,    // 屏幕唤醒时长 (分钟)
        muteDuringExecution: true // 执行时静音
    },

    // 功能模块开关
    modules: {
        gameLauncher: true,     // 启动游戏
        dailySign: true,        // 每日签到
        mailCollector: true,    // 邮件领取
        taskCenter: true,       // 任务中心
        activity: true,         // 活动奖励
        resourceCollector: true // 资源收集
    },

    // 调试配置
    debug: {
        enabled: false,         // 调试模式
        showLogWindow: false,   // 显示日志窗口
        saveScreenshots: false  // 保存截图
    },

    /**
     * 加载用户自定义配置
     * @param {string} configPath - 配置文件路径
     */
    load: function(configPath) {
        try {
            if (files.exists(configPath)) {
                const userConfig = JSON.parse(files.read(configPath));
                this.merge(userConfig);
                return true;
            }
        } catch (e) {
            console.warn('加载配置文件失败: ' + e.message);
        }
        return false;
    },

    /**
     * 合并配置
     * @param {Object} userConfig - 用户配置
     */
    merge: function(userConfig) {
        const self = this;
        Object.keys(userConfig).forEach(function(key) {
            if (typeof userConfig[key] === 'object' && !Array.isArray(userConfig[key])) {
                if (self[key] && typeof self[key] === 'object') {
                    Object.assign(self[key], userConfig[key]);
                } else {
                    self[key] = userConfig[key];
                }
            } else {
                self[key] = userConfig[key];
            }
        });
    },

    /**
     * 保存当前配置
     * @param {string} configPath - 配置文件路径
     */
    save: function(configPath) {
        try {
            const configStr = JSON.stringify(this, null, 2);
            files.write(configPath, configStr);
            return true;
        } catch (e) {
            console.error('保存配置文件失败: ' + e.message);
            return false;
        }
    },

    /**
     * 获取项目根目录
     * @returns {string}
     */
    getRootPath: function() {
        return engines.myEngine().cwd();
    },

    /**
     * 获取资源目录
     * @returns {string}
     */
    getAssetsPath: function() {
        return this.getRootPath() + '/assets';
    },

    /**
     * 获取图片目录
     * @returns {string}
     */
    getImagesPath: function() {
        return this.getAssetsPath() + '/images';
    },

    /**
     * 获取日志目录
     * @returns {string}
     */
    getLogPath: function() {
        return this.getRootPath() + '/logs';
    }
};

module.exports = Config;
