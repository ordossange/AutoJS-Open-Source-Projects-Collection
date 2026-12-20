/**
 * 可复用方法（AutoX.js）
 * 文档：https://autox-doc.vercel.app/docs/rhino/advanced/modules
 */

/**
 * 单实例限制：若已有同脚本在运行，则 toast 并 exit()，不终止已有实例。
 * @param {string} message 检测到重复时提示文案，默认「脚本已在运行中，请勿重复执行」
 */
exports.ensureSingleInstance = function (message) {
    var msg = message || "脚本已在运行中，请勿重复执行";
    var currentEngine = engines.myEngine();
    var runningEngines = engines.all();
    var currentSource = currentEngine.getSource() + "";
    for (var i = 0; i < runningEngines.length; i++) {
      var compareEngine = runningEngines[i];
      var compareSource = compareEngine.getSource() + "";
      log("[调试] currentEngine.id: " + currentEngine.id);
      log("[调试] compareEngine.id: " + compareEngine.id);
      log("[调试] currentSource: " + currentSource);
      log("[调试] compareSource: " + compareSource);
      if (currentEngine.id !== compareEngine.id && compareSource === currentSource) {
        toastLog(msg);
        exit();
      }
    }
  };
  
  /**
   * 回到桌面
   */
  exports.backToDesktop = function () {
    log("[步骤] 回到桌面");
    home();
    sleep(100);
  };
  
  /**
   * 循环按返回直到进入企微主页
   * @param {number} maxBack 最大返回次数，默认 15
   */
  exports.backToHomePage = function (maxBack) {
    maxBack = maxBack || 15;
  };
  
  
  /**
   * 启动应用并尝试点掉指定文案的弹窗（如「允许」「确定」「启动」「打开」）
   * @param {string} packageName 应用包名
   * @param {string[]} dialogTexts 弹窗上可能出现的按钮文案数组
   * @param {number} waitMs 每个文案 findOne 超时 ms，默认 1500
   */
  exports.launchAppAndDismissDialogs = function (packageName, dialogTexts, waitMs) {
    waitMs = waitMs || 1500;
    log("[步骤] 正在打开 " + packageName + "…");
    app.launch(packageName);
    for (var i = 0; i < dialogTexts.length; i++) {
      log("[弹窗处理] 检查弹窗按钮文案: " + dialogTexts[i]);
      var btn = text(dialogTexts[i]).findOne(waitMs);
      if (btn) {
        log("[弹窗处理] 已找到并点击按钮: " + dialogTexts[i]);
        btn.click();
        return;
      } else {
        log("[弹窗处理] 未找到按钮: " + dialogTexts[i]);
      }
    }
  };
  