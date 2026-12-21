/**
 * ============================================================
 * 日期时间工具模块
 * ------------------------------------------------------------
 * 提供统一的日期格式化与计算能力, 供日志、签到记录等模块使用。
 * 本模块不依赖任何其它自定义模块, 属于最底层工具。
 * ============================================================
 */

/**
 * 数字左侧补零
 * @param {number|string} num 待补零的数字
 * @param {number} [len=2]    目标总长度
 * @returns {string} 补零后的字符串, 如 pad(7) => "07"
 */
function pad(num, len) {
    len = len || 2;
    return String(num).padStart(len, '0');
}

/**
 * 格式化日期为 "YYYY-MM-DD HH:mm:ss"
 * @param {Date} [date=new Date()] 日期对象
 * @returns {string}
 */
function formatDateTime(date) {
    date = date || new Date();
    return formatDate(date) + ' ' + formatTime(date);
}

/**
 * 格式化日期部分为 "YYYY-MM-DD"
 * @param {Date} [date=new Date()] 日期对象
 * @returns {string}
 */
function formatDate(date) {
    date = date || new Date();
    return date.getFullYear() + '-' + pad(date.getMonth() + 1) + '-' + pad(date.getDate());
}

/**
 * 格式化时间部分为 "HH:mm:ss"
 * @param {Date} [date=new Date()] 日期对象
 * @returns {string}
 */
function formatTime(date) {
    date = date || new Date();
    return pad(date.getHours()) + ':' + pad(date.getMinutes()) + ':' + pad(date.getSeconds());
}

/**
 * 格式化为带毫秒的时间 "HH:mm:ss.SSS", 用于日志精确计时
 * @param {Date} [date=new Date()] 日期对象
 * @returns {string}
 */
function formatTimeMs(date) {
    date = date || new Date();
    return formatTime(date) + '.' + pad(date.getMilliseconds(), 3);
}

/**
 * 生成适合做文件名的日期串 "YYYYMMDD"
 * @param {Date} [date=new Date()] 日期对象
 * @returns {string}
 */
function formatDateForFileName(date) {
    date = date || new Date();
    return '' + date.getFullYear() + pad(date.getMonth() + 1) + pad(date.getDate());
}

/**
 * 获取今天的日期字符串 "YYYY-MM-DD"
 * 常用于判断"今天是否已经签到过", 避免重复执行。
 * @returns {string}
 */
function today() {
    return formatDate(new Date());
}

/**
 * 把毫秒数转换为人类可读的耗时描述
 * @param {number} ms 毫秒数
 * @returns {string} 如 "1.23 秒" / "2 分 5 秒"
 */
function humanizeDuration(ms) {
    if (ms < 1000) {
        return ms + ' 毫秒';
    }
    if (ms < 60 * 1000) {
        return (ms / 1000).toFixed(2) + ' 秒';
    }
    const minutes = Math.floor(ms / 60000);
    const seconds = Math.floor((ms % 60000) / 1000);
    return minutes + ' 分 ' + seconds + ' 秒';
}

/**
 * 计算两个日期相差的天数(按自然日计算, 忽略时分秒)
 * @param {Date|string} from 起始日期
 * @param {Date|string} to   结束日期
 * @returns {number} 相差天数
 */
function diffDays(from, to) {
    const start = toDateOnly(from);
    const end = toDateOnly(to);
    return Math.round((end.getTime() - start.getTime()) / 86400000);
}

/**
 * 把输入(Date 或 "YYYY-MM-DD" 字符串)转换为当天零点的 Date 对象
 * @param {Date|string} input
 * @returns {Date}
 */
function toDateOnly(input) {
    const date = input instanceof Date ? new Date(input.getTime()) : new Date(String(input).replace(/-/g, '/'));
    date.setHours(0, 0, 0, 0);
    return date;
}

module.exports = {
    pad: pad,
    formatDateTime: formatDateTime,
    formatDate: formatDate,
    formatTime: formatTime,
    formatTimeMs: formatTimeMs,
    formatDateForFileName: formatDateForFileName,
    today: today,
    humanizeDuration: humanizeDuration,
    diffDays: diffDays,
    toDateOnly: toDateOnly,
};
