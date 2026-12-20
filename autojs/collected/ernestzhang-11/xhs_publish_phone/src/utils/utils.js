/**
 * 通用工具函数模块 (Auto.js版本)
 *
 * 历史上这里导出过 22 个 helper（formatDate / debounce / safeClick 等），
 * 实际只有 sleep 在用。其余在精简时一并移除；
 * 如需恢复，请查 git 历史 (commit 之前的版本)。
 */

/**
 * 延迟执行 (Auto.js Pro / Rhino)。直接用 java.lang.Thread.sleep
 * 而不是 Node 的 setTimeout，因为脚本环境是同步阻塞模型。
 * @param {number} ms 延迟毫秒数
 */
function sleep(ms) {
    java.lang.Thread.sleep(ms);
}

if (typeof module !== 'undefined' && module.exports) {
    module.exports = { sleep: sleep };
} else if (typeof exports !== 'undefined') {
    exports.sleep = sleep;
}
