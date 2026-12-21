/**
 * 悬浮窗模块（日志条样式）
 * 运行期间在屏幕底部显示一条扁长的进度提示，类似日志栏，同时提供"结束运行"按钮
 *
 * 注意：
 *   - AutoJS6 的 floaty.rawWindow 必须在子线程中创建
 *   - floaty 的 XML 布局不支持 "*" 通配尺寸，只能用具体数值或 auto
 *   - require 本模块时，变量名不可命名为 floaty（会覆盖内置 API）
 */

let _window = null;
let _isShowing = false;
let _stopCallback = null;

/**
 * 显示悬浮窗：横贯底部的日志条
 * @param {string} initialText 初始文本
 */
function show(initialText) {
    if (_isShowing) { return; }
    _isShowing = true;

    threads.start(function () {
        sleep(300); // 延迟初始化，避免死机
        try {
            _window = floaty.rawWindow(
                <frame bg="#d9000000">
                    <horizontal gravity="center_vertical" padding="8 4">
                        <text id="floatyText" textSize="12" textColor="#eeeeee"
                            layout_weight="1" text={initialText || '准备中...'} />
                        <button id="floatyStop" textSize="12" textColor="#ffffff"
                            bg="#e53935" w="auto" h="32" padding="12 0"
                            text="结束运行" />
                    </horizontal>
                </frame>
            );

            ui.run(function () {
                _window.setTouchable(true);
                // 位置：距底部约 300px，留出更多空间
                _window.setPosition(0, device.height - 300);
                _window.setSize(device.width, -2);
            });

            _window.floatyStop.click(function () {
                if (typeof _stopCallback === 'function') {
                    _stopCallback();
                }
            });
        } catch (e) {
            console.warn('[floaty] 创建悬浮窗失败: ' + e);
            _isShowing = false;
        }
    });
}

/**
 * 更新悬浮窗文本（直接替换当前行）
 * @param {string} text
 */
function setText(text) {
    if (_window && _window.floatyText) {
        ui.run(function () {
            try { _window.floatyText.setText(text || ''); } catch (e) {}
        });
    }
}

/**
 * 绑定"结束运行"按钮回调
 * @param {function} callback
 */
function onStop(callback) {
    _stopCallback = callback;
}

/**
 * 关闭悬浮窗
 */
function close() {
    if (_window) {
        try { _window.close(); } catch (e) {}
    }
    _window = null;
    _isShowing = false;
}

module.exports = {
    show: show,
    setText: setText,
    onStop: onStop,
    close: close,
};