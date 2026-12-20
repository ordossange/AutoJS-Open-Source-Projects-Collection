/**
 * 简化版文件操作服务模块
 * 只包含最基本的功能，移除async/await
 */

var logger = require('../utils/logger');

// ES5 constructor function instead of ES6 class
function FileService() {
    // 保存到手机相册目录
    this.imageCacheDir = '/storage/emulated/0/DCIM';
    this.videoCacheDir = '/storage/emulated/0/DCIM';
    logger.debug('媒体保存目录: 图片=' + this.imageCacheDir + ' 视频=' + this.videoCacheDir);
}

/**
 * 创建必要的目录
 */
FileService.prototype.createDirectories = function() {
    try {
        // 创建图片相册目录
        if (!files.exists(this.imageCacheDir)) {
            files.createWithDirs(this.imageCacheDir);
            logger.info('创建图片相册目录: ' + this.imageCacheDir);
        }

        // 创建视频相册目录
        if (!files.exists(this.videoCacheDir)) {
            files.createWithDirs(this.videoCacheDir);
            logger.info('创建视频相册目录: ' + this.videoCacheDir);
        }

        // 创建日志目录
        var logDir = '/sdcard/xhs_auto_logs/';
        if (!files.exists(logDir)) {
            files.createWithDirs(logDir);
            logger.info('创建日志目录: ' + logDir);
        }

        logger.info('所有目录创建完成');
        return true;
    } catch (error) {
        logger.error('创建目录失败: ' + error.message);
        return false;
    }
};

/**
 * 保存媒体数据到文件（支持图片和视频）
 * @param {ArrayBuffer|Uint8Array} mediaData 媒体数据
 * @param {string} filename 文件名
 * @returns {string} 文件路径
 */
FileService.prototype.saveMedia = function(mediaData, filename) {
    try {
        // 根据文件类型选择保存目录
        var extension = filename.toLowerCase().split('.').pop();
        var videoExts = ['mp4', 'avi', 'mov', 'mkv', 'wmv', 'flv', 'webm'];
        var isVideo = videoExts.indexOf(extension) !== -1;

        var saveDir = isVideo ? this.videoCacheDir : this.imageCacheDir;
        var filepath = saveDir + '/' + filename;

        logger.debug('准备保存文件: ' + filename + (isVideo ? ' (视频)' : ' (图片)'));
        logger.debug('目标路径: ' + filepath);

        // 确保目录存在
        if (!files.exists(saveDir)) {
            logger.info('创建媒体目录: ' + saveDir);
            var created = files.createWithDirs(saveDir);
            if (!created) {
                throw new Error('无法创建媒体目录: ' + saveDir);
            }
        }

        // 检查文件是否已存在
        if (files.exists(filepath)) {
            logger.debug('文件已存在，将被覆盖: ' + filepath);
        }

        logger.debug('开始写入文件，数据大小: ' + (mediaData ? mediaData.length : 0) + ' 字节');

        // 保存媒体数据
        files.writeBytes(filepath, mediaData);

        // 验证文件是否真的保存成功
        if (!files.exists(filepath)) {
            throw new Error('文件保存后不存在: ' + filepath);
        }

        media.scanFile(filepath)

        // 检查文件大小
        try {
            var stat = files.stat(filepath);
            var savedSize = stat.size;
            logger.debug('文件保存成功，大小: ' + savedSize + ' 字节');

            if (savedSize === 0) {
                throw new Error('保存的文件大小为0');
            }
        } catch (statError) {
            logger.warn('无法获取文件状态信息: ' + statError.message);
        }

        var mediaType = this.getMediaType(filename);
        logger.info(mediaType + '保存成功: ' + filepath);
        

        return filepath;

    } catch (error) {
        logger.error('保存媒体失败: ' + error.message);

        // 尝试使用备用路径（也使用相册目录）
        try {
            var backupDir = '/sdcard/Pictures/xhs_auto/';
            if (!files.exists(backupDir)) {
                files.createWithDirs(backupDir);
            }
            var backupPath = backupDir + filename;

            logger.info('尝试使用备用相册路径保存: ' + backupPath);

            files.writeBytes(backupPath, mediaData);
            if (files.exists(backupPath)) {
                try { media.scanFile(backupPath); } catch (scanErr) {}
                logger.info('使用备用路径保存成功: ' + backupPath);
                return backupPath;
            } else {
                throw new Error('备用路径也保存失败');
            }
        } catch (backupError) {
            logger.error('备用路径也失败: ' + backupError.message);
            throw error;
        }
    }
};

/**
 * 保存图片数据到文件（向后兼容）
 * @param {ArrayBuffer|Uint8Array} imageData 图片数据
 * @param {string} filename 文件名
 * @returns {string} 文件路径
 */
FileService.prototype.saveImage = function(imageData, filename) {
    return this.saveMedia(imageData, filename);
};

/**
 * 保存视频数据到文件
 * @param {ArrayBuffer|Uint8Array} videoData 视频数据
 * @param {string} filename 文件名
 * @returns {string} 文件路径
 */
FileService.prototype.saveVideo = function(videoData, filename) {
    return this.saveMedia(videoData, filename);
};

/**
 * 检查文件是否存在
 * @param {string} filepath 文件路径
 * @returns {boolean} 文件是否存在
 */
FileService.prototype.fileExists = function(filepath) {
    try {
        return files.exists(filepath);
    } catch (error) {
        logger.error('检查文件存在性失败: ' + error.message);
        return false;
    }
};

/**
 * 删除文件
 * @param {string} filepath 文件路径
 * @returns {boolean} 是否删除成功
 */
FileService.prototype.deleteFile = function(filepath) {
    try {
        if (files.exists(filepath)) {
            var deleted = files.remove(filepath);
            if (deleted) {
                logger.debug('文件删除成功: ' + filepath);
                return true;
            } else {
                logger.warn('文件删除失败: ' + filepath);
                return false;
            }
        } else {
            logger.debug('文件不存在: ' + filepath);
            return true;
        }
    } catch (error) {
        logger.error('删除文件异常: ' + error.message);
        return false;
    }
};

/**
 * 批量删除媒体文件（按下载结果列表）
 * @param {Array} downloadedFiles
 */
FileService.prototype.cleanupMediaFiles = function(downloadedFiles) {
    if (!downloadedFiles || !Array.isArray(downloadedFiles)) {
        return;
    }
    for (var i = 0; i < downloadedFiles.length; i++) {
        var f = downloadedFiles[i];
        if (f && f.filepath) {
            this.deleteFile(f.filepath);
        }
    }
};

/**
 * 获取媒体类型
 * @param {string} filename 文件名
 * @returns {string} 媒体类型
 */
FileService.prototype.getMediaType = function(filename) {
    var ext = filename.toLowerCase().split('.').pop();
    var imageExts = ['jpg', 'jpeg', 'png', 'gif', 'webp', 'bmp'];
    var videoExts = ['mp4', 'avi', 'mov', 'mkv', 'wmv', 'flv', 'webm'];

    if (imageExts.indexOf(ext) !== -1) {
        return '图片';
    } else if (videoExts.indexOf(ext) !== -1) {
        return '视频';
    } else {
        return '媒体文件';
    }
};

/**
 * 生成唯一文件名
 * @param {string} extension 文件扩展名
 * @param {string} prefix 前缀
 * @returns {string} 唯一文件名
 */
FileService.prototype.generateUniqueFilename = function(extension, prefix) {
    extension = extension || '.jpg';
    prefix = prefix || 'img';
    var timestamp = Date.now();
    var random = Math.random().toString(36).substr(2, 8);
    return prefix + '_' + timestamp + '_' + random + extension;
};

/**
 * 生成图片文件名
 * @param {string} extension 文件扩展名
 * @returns {string} 唯一图片文件名
 */
FileService.prototype.generateImageFilename = function(extension) {
    extension = extension || '.jpg';
    return this.generateUniqueFilename(extension, 'img');
};

/**
 * 生成视频文件名
 * @param {string} extension 文件扩展名
 * @returns {string} 唯一视频文件名
 */
FileService.prototype.generateVideoFilename = function(extension) {
    extension = extension || '.mp4';
    return this.generateUniqueFilename(extension, 'video');
};

module.exports = FileService
