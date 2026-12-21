/**
 * 權限處理工具 (PermissionHandler.js)
 * 負責自動處理系統彈窗（如截圖授權、錄製授權等）
 */

var PermissionHandler = {};

/**
 * 根據日誌分流原則輸出日誌
 * @param {string} msg 訊息內容
 * @param {boolean} [isError] 是否為警報/錯誤型日誌
 */
function appendLog(msg, isError) {
    try {
        var CommonUtils = require("./CommonUtils.js");
        if (CommonUtils && typeof CommonUtils.appendLog === "function") {
            CommonUtils.appendLog(msg, isError);
            return;
        }
    } catch (e) {}
    if (typeof events !== "undefined" && events.broadcast) {
        events.broadcast.emit("append_log", msg, !!isError);
        if (isError) console.log("[PermissionHandler] " + msg);
    } else {
        if (isError) console.error(msg);
        else console.log(msg);
    }
}

/**
 * 自動點擊「立即開始」或「允許」等按鈕的監控線程
 */
PermissionHandler.autoClickConfirm = function () {
    return threads.start(function () {
        // 常見的授權按鈕文字 (支援多國語言與常見 Android 版本)
        var selectors = [
            textMatches(/立即開始|立即开始|允許|允许|確認|确认|确定|START NOW|ALLOW|CONFIRM|OK/),
            idMatches(/.*(btn_ok|confirm|allow|start_now).*/)
        ];

        var limit = 20; // 嘗試 20 次 (約 10 秒)
        while (limit-- > 0) {
            for (var i = 0; i < selectors.length; i++) {
                var target = selectors[i].findOne(500);
                if (target) {
                    target.click();
                    var msg = "[PermissionHandler] 偵測到系統彈窗，已自動點擊授權";
                    appendLog(msg);
                    // 這裡不發 toast 避免干擾，日誌有紀錄即可
                    return;
                }
            }
            sleep(500);
        }
        appendLog("[PermissionHandler] 監控超時，未發現授權彈窗");
    });
};

/**
 * 帶自動授權的截圖權限請求
 * @param {boolean} landscape 是否為橫向截圖
 * @returns {boolean} 是否成功獲取權限
 */
PermissionHandler.requestScreenCaptureAuto = function (landscape) {
    appendLog("[PermissionHandler] 正在啟動截圖權限請求程序...");

    // 1. 先啟動監控線程
    var watcher = this.autoClickConfirm();

    // 2. 執行系統權限請求 (這會阻塞直到用戶點擊、watcher 點擊，或已擁有權限直接返回)
    var result = requestScreenCapture(landscape || false);

    // 3. 確保 watcher 線程結束
    if (watcher && watcher.isAlive()) {
        watcher.interrupt();
    }

    // 4. 根據結果提供即時回饋
    if (result) {
        appendLog("[PermissionHandler] 截圖權限獲取成功");
    } else {
        appendLog("[PermissionHandler] 截圖權限獲取失敗", true);
    }

    return result;
};

module.exports = PermissionHandler;
