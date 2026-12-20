/**
 * 元梦之星自动化脚本 - 主入口
 *
 * 功能:
 * - 自动启动游戏
 * - 每日签到
 * - 邮件领取
 * - 任务中心奖励领取
 * - 活动奖励领取
 * - 资源收集
 *
 * 使用方法:
 * 1. 安装 Auto.js 4.x
 * 2. 将整个 yuanmeng_autojs 目录导入 Auto.js
 * 3. 运行 main.js
 *
 * 注意事项:
 * - 首次运行需要授予截图权限
 * - 需要准备与手机分辨率一致的截图模板
 */

'use strict';

// ==================== 初始化 ====================

// 获取脚本根目录
const ROOT_PATH = engines.myEngine().cwd();

// 加载配置
const Config = require(ROOT_PATH + '/config/config.js');
const GameConfig = require(ROOT_PATH + '/config/game_config.js');

// 设置游戏配置的图片路径
GameConfig.imagesPath = Config.getImagesPath();

// 加载核心库
const Logger = require(ROOT_PATH + '/lib/logger.js');
const Utils = require(ROOT_PATH + '/lib/utils.js');
const Gesture = require(ROOT_PATH + '/lib/gesture.js');
const ImageRecognition = require(ROOT_PATH + '/lib/image_recognition.js');

// 加载功能模块
const PopupHandler = require(ROOT_PATH + '/modules/popup_handler.js');
const GameLauncher = require(ROOT_PATH + '/modules/game_launcher.js');
const DailySign = require(ROOT_PATH + '/modules/daily_sign.js');
const MailCollector = require(ROOT_PATH + '/modules/mail_collector.js');
const TaskCenter = require(ROOT_PATH + '/modules/task_center.js');
const Activity = require(ROOT_PATH + '/modules/activity.js');
const ResourceCollector = require(ROOT_PATH + '/modules/resource_collector.js');

// ==================== 主控制器 ====================

const YuanMengAuto = {
    // 运行状态
    isRunning: false,
    startTime: null,

    // 统计结果
    stats: {
        signSuccess: false,
        mailCount: 0,
        taskCount: 0,
        activityCount: 0,
        resourceCount: 0
    },

    /**
     * 初始化脚本
     */
    init: function() {
        console.info('========================================');
        console.info('元梦之星自动化脚本 v' + Config.script.version);
        console.info('========================================');

        // 检查运行环境
        this._checkEnvironment();

        // 初始化日志系统
        Logger.init({
            level: Config.logging.level,
            logPath: Config.logging.enableFile ? Config.getLogPath() + '/script.log' : null
        });

        Logger.info('Main', '脚本初始化开始');

        // 初始化工具模块
        Utils.setLogger(Logger);

        // 初始化手势模块
        Gesture.init(Config.antiDetection);

        // 初始化图像识别模块
        try {
            ImageRecognition.init({
                threshold: Config.imageRecognition.threshold,
                imagesPath: Config.getImagesPath()
            });
            ImageRecognition.setLogger(Logger);
        } catch (e) {
            Logger.error('Main', '图像识别初始化失败: ' + e.message);
            toast('请授予截图权限后重试');
            exit();
        }

        // 初始化功能模块
        this._initModules();

        Logger.info('Main', '脚本初始化完成');
    },

    /**
     * 检查运行环境
     */
    _checkEnvironment: function() {
        // 检查Auto.js版本
        if (typeof auto === 'undefined') {
            toast('请在Auto.js中运行此脚本');
            exit();
        }

        // 检查屏幕分辨率
        Logger.info('Main', '设备分辨率: ' + device.width + 'x' + device.height);
        Logger.info('Main', '设备信息: ' + device.brand + ' ' + device.model);

        // 保持屏幕唤醒
        if (Config.device.keepScreenOn) {
            device.keepScreenOn(Config.device.screenOnMinutes * 60 * 1000);
        }

        // 静音
        if (Config.device.muteDuringExecution) {
            device.setMusicVolume(0);
        }
    },

    /**
     * 初始化功能模块
     */
    _initModules: function() {
        const moduleConfig = {
            imageRecognition: ImageRecognition,
            gesture: Gesture,
            logger: Logger,
            gameConfig: GameConfig
        };

        // 弹窗处理
        PopupHandler.init(Object.assign({}, moduleConfig));

        // 游戏启动
        GameLauncher.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            maxRetries: Config.retry.maxRetries
        }));

        // 每日签到
        DailySign.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            enabled: Config.modules.dailySign
        }));

        // 邮件领取
        MailCollector.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            enabled: Config.modules.mailCollector
        }));

        // 任务中心
        TaskCenter.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            enabled: Config.modules.taskCenter
        }));

        // 活动奖励
        Activity.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            enabled: Config.modules.activity
        }));

        // 资源收集
        ResourceCollector.init(Object.assign({}, moduleConfig, {
            popupHandler: PopupHandler,
            enabled: Config.modules.resourceCollector
        }));
    },

    /**
     * 运行脚本
     */
    run: function() {
        this.isRunning = true;
        this.startTime = Date.now();

        Logger.info('Main', '脚本开始运行');

        // 检查执行时间
        if (!this._checkExecutionTime()) {
            Logger.info('Main', '当前时间不在执行范围内');
            return;
        }

        try {
            // 启动游戏
            if (Config.modules.gameLauncher) {
                Logger.info('Main', '启动游戏...');
                if (!GameLauncher.launch()) {
                    Logger.error('Main', '游戏启动失败');
                    return;
                }
                Gesture.randomDelay(500, 1000);  // 优化延迟
            }

            // 处理弹窗
            PopupHandler.handleAll();

            // 执行每日签到
            if (Config.modules.dailySign) {
                Logger.info('Main', '执行每日签到...');
                this.stats.signSuccess = DailySign.run();
                Gesture.quickDelay();  // 使用快速延迟
            }

            // 领取邮件
            if (Config.modules.mailCollector) {
                Logger.info('Main', '领取邮件...');
                const mailResult = MailCollector.run();
                this.stats.mailCount = mailResult.count;
                Gesture.quickDelay();
            }

            // 处理任务中心
            if (Config.modules.taskCenter) {
                Logger.info('Main', '处理任务中心...');
                const taskResult = TaskCenter.run();
                this.stats.taskCount = taskResult.dailyCount + taskResult.weeklyCount + taskResult.achievementCount;
                Gesture.quickDelay();
            }

            // 领取活动奖励
            if (Config.modules.activity) {
                Logger.info('Main', '领取活动奖励...');
                const activityResult = Activity.run();
                this.stats.activityCount = activityResult.count;
                Gesture.quickDelay();
            }

            // 收集资源
            if (Config.modules.resourceCollector) {
                Logger.info('Main', '收集资源...');
                const resourceResult = ResourceCollector.run();
                this.stats.resourceCount = resourceResult.gold + resourceResult.diamond + resourceResult.star;
            }

            // 完成
            this._showSummary();

        } catch (e) {
            Logger.error('Main', '脚本执行出错: ' + e.message);
            console.error(e);
        } finally {
            this.isRunning = false;
            this._cleanup();
        }
    },

    /**
     * 检查执行时间
     * @returns {boolean}
     */
    _checkExecutionTime: function() {
        return Utils.isInTimeRange(Config.schedule.startHour, Config.schedule.endHour);
    },

    /**
     * 显示执行摘要
     */
    _showSummary: function() {
        const elapsed = Date.now() - this.startTime;
        const elapsedSec = Math.floor(elapsed / 1000);

        Logger.info('Main', '========================================');
        Logger.info('Main', '执行完成!');
        Logger.info('Main', '总耗时: ' + elapsedSec + ' 秒');
        Logger.info('Main', '签到: ' + (this.stats.signSuccess ? '成功' : '已签/跳过'));
        Logger.info('Main', '邮件: ' + this.stats.mailCount + ' 封');
        Logger.info('Main', '任务奖励: ' + this.stats.taskCount + ' 个');
        Logger.info('Main', '活动奖励: ' + this.stats.activityCount + ' 个');
        Logger.info('Main', '资源收集: ' + this.stats.resourceCount + ' 个');
        Logger.info('Main', '========================================');

        toast('脚本执行完成!');
    },

    /**
     * 清理资源
     */
    _cleanup: function() {
        Logger.info('Main', '脚本结束，清理资源...');

        // 取消屏幕唤醒
        if (Config.device.keepScreenOn) {
            device.cancelKeepingAwake();
        }

        // 退出脚本
        exit();
    }
};

// ==================== 入口 ====================

// 注册退出事件
events.on('exit', function() {
    if (YuanMengAuto.isRunning) {
        Logger.warn('Main', '脚本被意外终止');
    }
});

// 运行脚本
YuanMengAuto.init();
YuanMengAuto.run();
