/**
 * 小红书自动发布系统核心类
 * 负责整个系统的协调和任务管理
 */
"auto"

var logger = require('../utils/logger');
var utils = require('../utils/utils');
var config = require('../config/config')
var FeishuService = require('../services/feishu_service');
var XhsUploadService = require('../services/xhs_upload_service');

var sleep = utils.sleep;
var PUBLISH_LEAD_MS = 10 * 60 * 1000; // 提前10分钟允许发布


// 如果配置加载失败，使用默认配置
if (!config) {
    logger.info('加载失败');
}

// ES5 constructor function instead of ES6 class
function AutoPublisher() {
    this.isRunning = false;
    this.currentTask = null;
    this.errorCount = 0;
    this.maxErrors = 5;

    // 初始化飞书服务
    if (FeishuService) {
        try {
            this.feishuService = new FeishuService();
            logger.info('飞书服务初始化成功');
        } catch (e) {
            logger.error('飞书服务初始化失败: ' + e.message);
            this.feishuService = null;
        }
    } else {
        this.feishuService = null;
    }

    // 初始化小红书上传服务
    if (XhsUploadService) {
        try {
            this.xhsUploadService = new XhsUploadService();
            logger.info('小红书上传服务初始化成功');
        } catch (e) {
            logger.error('小红书上传服务初始化失败: ' + e.message);
            this.xhsUploadService = null;
        }
    } else {
        this.xhsUploadService = null;
    }

    // 文件服务复用同一个实例，避免每次任务都重复打印目录信息
    try {
        var FileService = require('../services/file_service');
        this.fileService = new FileService();
    } catch (e) {
        logger.error('文件服务初始化失败: ' + e.message);
        this.fileService = null;
    }
}

  /**
 * 启动系统
 */
AutoPublisher.prototype.start = function() {
    try {
        if (typeof logger.setContext === 'function') {
            logger.setContext(config.account.name, config.account.deviceName);
        }
        logger.info('启动小红书自动发布系统 - 账号: ' + config.account.name);

        // 初始化环境
        this.initialize();

        // 启动主循环
        this.isRunning = true;
        this.mainLoop();

    } catch (error) {
        logger.error('系统启动失败: ' + error.message);
        this.stop();
    }
};

/**
 * 停止系统
 */
AutoPublisher.prototype.stop = function() {
    this.isRunning = false;
    this.currentTask = null;
    logger.info('小红书自动发布系统已停止');
};

/**
 * 初始化系统环境
 */
AutoPublisher.prototype.initialize = function() {
    logger.info('开始系统初始化');

    // 检查权限 - 使用兼容的方式
    try {
        auto()
        logger.info('无障碍权限已打开');
    } catch (error) {
        logger.warn('权限检查失败，继续启动: ' + error.message);
    }

    logger.info('系统初始化完成');
};

/**
 * 检查应用是否已安装
 * @param {string} packageName 应用包名
 * @returns {boolean} 是否已安装
 */
AutoPublisher.prototype.checkAppInstalled = function(packageName) {
    try {
        app.getPackageInfo(packageName);
        return true;
    } catch (error) {
        return false;
    }
};

/**
 * 可被 stop() 中断的睡眠。把长睡眠拆成 1 秒一个 tick，
 * 避免轮询周期内拖住退出/中断响应。
 */
AutoPublisher.prototype.interruptibleSleep = function(ms) {
    var remaining = ms;
    var tick = 1000;
    while (remaining > 0 && this.isRunning) {
        var slice = remaining > tick ? tick : remaining;
        sleep(slice);
        remaining -= slice;
    }
};

/**
 * 主循环 - 轮询飞书表格获取任务
 */
AutoPublisher.prototype.mainLoop = function() {
    var normalInterval = config.polling.interval;
    var errorInterval = config.polling.errorInterval;
    var currentInterval = normalInterval;

    logger.info('主循环启动');

    while (this.isRunning) {
        try {
            logger.info('检查账号 ' + config.account.name + ' 的待发布任务');

            // 从飞书获取待发布任务
            var posts = null;
            if (this.feishuService) {
                posts = this.feishuService.getMyPendingPosts(config.account.name);
            } else {
                logger.warn('飞书服务不可用，跳过任务检查');
                posts = [];
            }

            if (posts && posts.length > 0) {
                logger.info('找到 ' + posts.length + ' 个待发布任务');
                this.errorCount = 0;
                currentInterval = normalInterval;

                // 选择符合发布时间的任务（提前10分钟可发布）
                var readyTask = null;
                var nextTime = null;
                var now = Date.now();
                for (var i = 0; i < posts.length; i++) {
                    var task = posts[i];
                    var ts = this.getPublishTimestamp(task);
                    if (!ts || now >= (ts - PUBLISH_LEAD_MS)) {
                        readyTask = task;
                        break;
                    } else {
                        if (nextTime === null || ts < nextTime) {
                            nextTime = ts;
                        }
                    }
                }

                if (readyTask) {
                    this.processTask(readyTask);
                } else {
                    var waitMsg = nextTime ? ('最近计划时间: ' + new Date(nextTime).toLocaleString()) : '未找到发布时间';
                    logger.info('当前无到期任务，等待下次检查。' + waitMsg);
                    currentInterval = normalInterval;
                }

            } else {
                logger.info('没有找到待发布任务，等待下次检查');
                this.errorCount = 0;
                currentInterval = normalInterval;
            }

            // 等待下次检查
            logger.info('等待 ' + (currentInterval/1000) + ' 秒后进行下次检查');
            this.interruptibleSleep(currentInterval);

        } catch (error) {
            this.errorCount++;
            logger.error('主循环异常 (' + this.errorCount + '): ' + error.message);

            if (this.errorCount >= this.maxErrors) {
                logger.error('连续错误 ' + this.errorCount + ' 次，系统将停止运行');
                break;
            } else if (this.errorCount >= 3) {
                currentInterval = errorInterval * 2;
                logger.warn('连续错误 ' + this.errorCount + ' 次，延长轮询间隔至 ' + (currentInterval/1000) + ' 秒');
            } else {
                currentInterval = errorInterval;
            }

            this.interruptibleSleep(currentInterval);
        }
    }
};

/**
 * 处理系统级错误
 * @param {Error} error 错误对象
 */
AutoPublisher.prototype.handleSystemError = function(error) {
    logger.error('系统级错误: ' + error.message);
    this.stop();
};

/**
 * 处理单个任务
 * @param {Object} task 任务数据
 */
AutoPublisher.prototype.processTask = function(task) {
    var startTime = Date.now();
    this.currentTask = task;
    var downloadedFiles = [];

    try {
        if (typeof logger.clearRecentIssues === 'function') {
            logger.clearRecentIssues();
        }

        logger.logTaskStart('发布笔记', {
            title: task.title,
            recordId: task.record_id,
            account: task.account_name
        });

        // 若设置发布时间，提前10分钟开始；未到 (发布时间-10分钟) 则跳过本轮
        if (task.publish_time) {
            var scheduledTime = this.getPublishTimestamp(task);
            var now = Date.now();
            if (scheduledTime && now < (scheduledTime - PUBLISH_LEAD_MS)) {
                var waitMinutes = Math.ceil((scheduledTime - PUBLISH_LEAD_MS - now) / 60000);
                logger.info('距离发布时间超过10分钟，跳过此次发布。计划时间: ' + new Date(scheduledTime).toLocaleString() + '，还需等待约 ' + waitMinutes + ' 分钟');
                return;
            }
        }

        // 立即标记为"发布中"避免重复获取
        if (this.feishuService) {
            this.feishuService.updatePostStatus(task.record_id, "发布中");
        }

        // 下载媒体文件（图片或视频）
        downloadedFiles = this.downloadMediaFiles(task);
        if (downloadedFiles.length === 0 && this.hasMediaFiles(task)) {
            throw new Error('媒体文件下载失败');
        }

        // 检查小红书是否在前台
        if (typeof currentPackage === 'function') {
            if (currentPackage() !== 'com.xingin.xhs') {
                logger.info('小红书不在前台，需要启动');
                // 这里可以添加启动小红书的逻辑
            }
        }

        // 发布笔记（传递下载的文件信息）
        this.publishNote(task, downloadedFiles);

        var duration = Date.now() - startTime;
        logger.logTaskEnd('发布笔记', { success: true, duration: duration });

        // 更新状态为"已发布"
        if (this.feishuService) {
            this.feishuService.updatePostStatus(task.record_id, "已发布");
            // 发送成功通知
            var successMsg = '[发布成功]\n账号: ' + task.account_name +
                '\n标题: ' + task.title +
                '\n记录: ' + task.record_id +
                '\n耗时: ' + Math.round(duration / 1000) + 's';
            this.feishuService.sendGroupText(this.feishuService.notifyChatId, successMsg);
        }

    } catch (error) {
        var duration = Date.now() - startTime;
        logger.error('处理任务异常: ' + error.message);
        logger.logTaskEnd('发布笔记', {
            success: false,
            message: error.message,
            duration: duration
        });

        this.handleTaskError(task, error);

    } finally {
        // 无论成功失败都清理本地媒体文件（downloadedFiles 在 try 之前已初始化为 []）
        if (downloadedFiles && downloadedFiles.length > 0 && this.fileService) {
            try {
                this.fileService.cleanupMediaFiles(downloadedFiles);
            } catch (e) {
                logger.warn('清理媒体文件失败: ' + e.message);
            }
        }

        this.currentTask = null;

        // 短暂等待，避免操作过于频繁
        sleep(3000);
    }
};

/**
 * 检查任务是否包含媒体文件
 * @param {Object} task 任务数据
 * @returns {boolean} 是否包含媒体文件
 */
AutoPublisher.prototype.hasMediaFiles = function(task) {
    return (task.images && task.images.length > 0) ||
           (task.covers && task.covers.length > 0) ||
           (task.videos && task.videos.length > 0);
};

/**
 * 解析发布时间为时间戳（毫秒）
 * @param {Object} task
 * @returns {number|null}
 */
AutoPublisher.prototype.getPublishTimestamp = function(task) {
    if (!task || !task.publish_time) {
        return null;
    }
    if (typeof task.publish_time === 'number') {
        return task.publish_time;
    }
    var parsed = Date.parse(task.publish_time);
    return isNaN(parsed) ? null : parsed;
};

/**
 * 下载媒体文件
 * @param {Object} task 任务数据
 * @returns {Array} 下载的文件列表
 */
AutoPublisher.prototype.downloadMediaFiles = function(task) {
    var downloadedFiles = [];
    var fileService = this.fileService;
    if (!fileService) {
        var FileService = require('../services/file_service');
        fileService = new FileService();
    }

    try {
        // 处理视频文件
        if (task.videos && task.videos.length > 0) {
            logger.info('开始下载 ' + task.videos.length + ' 个视频文件');
            try { toast("正在下载视频，共 " + task.videos.length + " 个"); } catch (e) {}
            for (var i = 0; i < task.videos.length; i++) {
                var video = task.videos[i];
                var downloadedVideo = this.downloadSingleFile(video, 'video', i, fileService);
                if (downloadedVideo) {
                    downloadedFiles.push(downloadedVideo);
                }
                sleep(3000);
            }
        }

        // 处理图片文件（包括封面）
        var images = [];
        var normalImages = [];

        // 添加常规图片
        if (task.images && task.images.length > 0) {
            normalImages = normalImages.concat(task.images);
        }

        // 常规图片按文件名倒序排序（如 1、2、3、4 -> 4、3、2、1）
        if (normalImages.length > 1) {
            normalImages.sort(function(a, b) {
                var aName = (a && a.name) ? String(a.name) : '';
                var bName = (b && b.name) ? String(b.name) : '';

                var aBase = aName.replace(/\.[^/.]+$/, '');
                var bBase = bName.replace(/\.[^/.]+$/, '');

                var aMatch = aBase.match(/(\d+)/);
                var bMatch = bBase.match(/(\d+)/);
                var aNum = aMatch ? parseInt(aMatch[1], 10) : NaN;
                var bNum = bMatch ? parseInt(bMatch[1], 10) : NaN;

                if (!isNaN(aNum) && !isNaN(bNum) && aNum !== bNum) {
                    return bNum - aNum;
                }
                if (!isNaN(aNum) && isNaN(bNum)) {
                    return -1;
                }
                if (isNaN(aNum) && !isNaN(bNum)) {
                    return 1;
                }

                if (typeof bName.localeCompare === 'function') {
                    return bName.localeCompare(aName);
                }
                if (bName === aName) {
                    return 0;
                }
                return bName > aName ? 1 : -1;
            });
        }

        images = images.concat(normalImages);

        // 添加封面图片（封面也作为图片处理）
        if (task.covers && task.covers.length > 0) {
            images = images.concat(task.covers);
        }

        if (images.length > 0) {
            logger.info('开始下载 ' + images.length + ' 个图片文件（包括封面）');
            try { toast("正在下载图片/封面，共 " + images.length + " 个"); } catch (e) {}
            for (var i = 0; i < images.length; i++) {
                var image = images[i];
                var downloadedFile = this.downloadSingleFile(image, 'image', i, fileService);
                if (downloadedFile) {
                    downloadedFiles.push(downloadedFile);
                    sleep(3000);
                }
            }
        }

        logger.info('媒体文件下载完成: ' + downloadedFiles.length + ' 个文件');
        return downloadedFiles;

    } catch (error) {
        logger.error('下载媒体文件异常: ' + error.message);
        return downloadedFiles;
    }
};

/**
 * 下载单个文件
 * @param {Object} fileData 文件数据
 * @param {string} fileType 文件类型
 * @param {number} index 文件索引
 * @param {FeishuService} fileService 文件服务实例
 * @returns {Object|null} 下载的文件信息
 */
AutoPublisher.prototype.downloadSingleFile = function(fileData, fileType, index, fileService) {
    var label = fileType === 'image' ? '图片' : '视频';
    try {
        var filename = fileData.name;
        logger.debug('下载' + label + ': ' + filename);

        if (!this.feishuService) {
            logger.warn('飞书服务不可用，无法下载文件');
            return null;
        }

        // 从飞书下载文件数据（支持图片和视频）
        var fileDataBytes = this.feishuService.downloadFile(fileData.file_token);

        // 生成文件名并保存
        var extension = this.getFileExtension(filename);
        var generatedFilename = fileType === 'image'
            ? fileService.generateImageFilename(extension)
            : fileService.generateVideoFilename(extension);

        // file_service.saveMedia 内部已经会 logger.info 保存路径，这里不再重复
        var filepath = fileService.saveMedia(fileDataBytes, generatedFilename);

        return {
            type: fileType,
            filename: generatedFilename,
            filepath: filepath,
            originalName: filename
        };

    } catch (error) {
        logger.error(label + '下载失败: ' + error.message);
        return null;
    }
};

/**
 * 获取文件扩展名
 * @param {string} filename 文件名
 * @returns {string} 扩展名
 */
AutoPublisher.prototype.getFileExtension = function(filename) {
    if (!filename) return '.jpg';
    var ext = filename.split('.').pop().toLowerCase();
    return ext ? '.' + ext : '.jpg';
};

/**
 * 发布笔记（真实版本）
 * @param {Object} task 任务数据
 * @param {Array} downloadedFiles 下载的文件列表
 */
AutoPublisher.prototype.publishNote = function(task, downloadedFiles) {
    logger.info('发布笔记: ' + task.title);
    logger.info('内容长度: ' + (task.content ? task.content.length : 0) + ' 字符');

    if (task.topics && task.topics.length > 0) {
        logger.info('话题标签: ' + task.topics.join(', '));
    }

    if (task.product_name) {
        logger.info('商品名称: ' + task.product_name);
    }

    // 显示下载的文件信息
    if (downloadedFiles && downloadedFiles.length > 0) {
        logger.info('下载的媒体文件数量: ' + downloadedFiles.length);
        if (logger.shouldLog && logger.shouldLog('DEBUG')) {
            for (var i = 0; i < downloadedFiles.length; i++) {
                var file = downloadedFiles[i];
                logger.debug('文件' + (i + 1) + ': ' + file.filename + ' (' + file.type + ')');
            }
        }
    } else {
        logger.info('没有下载的媒体文件');
    }

    // 使用真实的小红书发布逻辑
    if (this.xhsUploadService) {
        try {
            logger.info('开始执行小红书上传流程...');

            // 准备发布数据
            var postData = {
                title: task.title || '',
                content: task.content || '',
                topics: task.topics || [],
                product_name: task.product_name || '',
                comment_text: task.comment_text || ''
            };

            // 执行上传流程（传递下载的文件信息）
            var success = this.xhsUploadService.executeUploadFlow(postData, downloadedFiles);

            if (success) {
                logger.info('笔记发布成功');
            } else {
                throw new Error('小红书上传流程执行失败');
            }

        } catch (error) {
            logger.error('小红书上传失败: ' + error.message);
            throw error;
        }
    } else {
        throw new Error('小红书上传服务未初始化');
    }
};

/**
 * 处理任务错误
 * @param {Object} task 任务数据
 * @param {Error} error 错误对象
 */
AutoPublisher.prototype.handleTaskError = function(task, error) {
    // 更新状态为"发布失败"
    if (this.feishuService) {
        try {
            this.feishuService.updatePostStatus(
                task.record_id,
                "发布失败",
                error.message
            );
        } catch (updateError) {
            logger.error('更新发布失败状态失败: ' + updateError.message);
        }
        // 发送失败通知
        var failMsg = '[发布失败]\n账号: ' + task.account_name +
            '\n标题: ' + task.title +
            '\n记录: ' + task.record_id +
            '\n错误: ' + error.message;

        var recentIssues = typeof logger.getRecentIssues === 'function' ? logger.getRecentIssues(5) : [];
        var diagnosticIssues = [];
        for (var i = 0; i < recentIssues.length; i++) {
            var issue = recentIssues[i];
            if (!issue || !issue.message) {
                continue;
            }
            if (issue.message === '处理任务异常: ' + error.message) {
                continue;
            }
            if (issue.message === '任务处理失败: ' + error.message) {
                continue;
            }
            if (issue.message.indexOf('=== 任务失败: ') === 0) {
                continue;
            }
            diagnosticIssues.push(issue);
        }

        if (diagnosticIssues.length > 0) {
            failMsg += '\n最近告警:';
            for (var j = 0; j < diagnosticIssues.length; j++) {
                failMsg += '\n' + (j + 1) + '. [' + diagnosticIssues[j].level + '] ' + diagnosticIssues[j].message;
            }
        }

        var sent = false;
        if (typeof this.feishuService.sendUrgentGroupText === 'function') {
            try {
                sent = !!this.feishuService.sendUrgentGroupText(this.feishuService.notifyChatId, failMsg);
            } catch (urgentError) {
                logger.error('发送群加急失败通知异常: ' + urgentError.message);
                sent = false;
            }
        }

        if (!sent && typeof this.feishuService.sendGroupText === 'function') {
            try {
                sent = !!this.feishuService.sendGroupText(this.feishuService.notifyChatId, failMsg);
            } catch (normalError) {
                logger.error('发送普通失败通知异常: ' + normalError.message);
                sent = false;
            }
        }

        if (!sent) {
            logger.error('发送失败通知未成功');
        }
    }

    logger.error('任务处理失败: ' + error.message);
};

/**
 * 获取系统状态
 * @returns {Object} 系统状态
 */
AutoPublisher.prototype.getStatus = function() {
    return {
        running: this.isRunning,
        currentTask: this.currentTask ? {
            recordId: this.currentTask.record_id,
            title: this.currentTask.title,
            account: this.currentTask.account_name
        } : null,
        errorCount: this.errorCount,
        config: {
            account: config.account.name,
            device: config.account.deviceName,
            pollingInterval: config.polling.interval
        }
    };
};

// Auto.js环境兼容的导出
if (typeof module !== 'undefined' && module.exports) {
    module.exports = AutoPublisher;
} else if (typeof exports !== 'undefined') {
    exports.AutoPublisher = AutoPublisher;
} else {
    // Auto.js环境，直接将构造函数设置为全局
    this.AutoPublisher = AutoPublisher;
}

