/**
 * 简化的配置文件
 * 只包含系统实际使用的配置项
 */

// 配置对象
var config = {
    account: {
        name: 'SeleneArchive',
        deviceName: '手机A'
    },
    polling: {
        interval: 30000,      // 正常轮询间隔 30 秒
        errorInterval: 60000   // 错误时轮询间隔 60 秒
    },
    files: {
        imageCacheDir: './cache/images',
        videoCacheDir: './cache/videos',
    }
};

module.exports = config;

