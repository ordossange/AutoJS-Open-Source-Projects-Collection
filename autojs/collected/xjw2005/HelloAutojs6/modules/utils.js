/**
 * 向上滑动（小距离）
 * @param {number} duration - 滑动时长（毫秒），默认300
 * @param {number} ratio - 滑动距离比例（0-1），默认0.3（小距离）
 * @returns {boolean} 是否成功
 */
function swipeUp(duration = 200, ratio = 0.2) {
    const x = device.width / 2;
    const y_start = device.height * 0.7;
    const y_end = device.height * (0.7 - ratio);
    
    return swipe(x, y_start, x, y_end, duration);
}

swipeUp();