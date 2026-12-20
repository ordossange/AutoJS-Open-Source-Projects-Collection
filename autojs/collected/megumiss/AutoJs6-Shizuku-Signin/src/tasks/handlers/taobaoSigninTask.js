var resultUtil = require("../../core/result");
var screen = require("../../adapters/screen");
var taskCommon = require("../common/taskCommon");

/**
 * 执行当前任务的主流程并返回标准任务结果。
 * @param {*} taskConfig
 * @param {*} ctx
 * @param {*} settings
 */
function run(taskConfig, ctx, settings) {
  var startedAt = Date.now();
  var evidence = [];

  try {
    var packageName = "com.taobao.taobao";
    var launchComponent = "com.taobao.taobao/com.taobao.tao.welcome.Welcome";
    taskCommon.openApp({
      packageName: packageName,
      launch: { mode: "component", component: launchComponent },
      evidence: evidence,
      successLabel: launchComponent,
      errorMessage: "打开淘宝失败",
      wait: {
        mode: "keywords",
        keywords: ["我的淘宝", "淘金币抵", "签到领金币"],
        match: "any"
      }
    });

    while (1) {
      var img = screen.capture();
      try {
        var rSign = taskCommon.appearThenClickOnImage(img, "签到领金币");
        if (rSign) {
          evidence.push("点击成功: 签到领金币 @(" + rSign.point.x + "," + rSign.point.y + ")");
          return resultUtil.createTaskResult(taskConfig, {
            ok: true,
            stage: "TAOBAO_SIGNIN_DONE",
            startedAt: startedAt,
            finishedAt: Date.now(),
            costMs: Date.now() - startedAt,
            errorMessage: "",
            evidence: evidence
          });
        }

        var rGold = taskCommon.appearThenClickOnImage(img, "淘金币抵");
        if (rGold) {
          evidence.push("点击成功: 淘金币抵 @(" + rGold.point.x + "," + rGold.point.y + ")");
          continue;
        }

        var rMine = taskCommon.appearThenClickOnImage(img, "我的淘宝");
        if (rMine) {
          evidence.push("点击成功: 我的淘宝 @(" + rMine.point.x + "," + rMine.point.y + ")");
          continue;
        }
      } finally {
        if (img && typeof img.recycle === "function") {
          img.recycle();
        }
      }
    }
  } catch (e) {
    var msg = e && e.message ? e.message : String(e);
    ctx.logger.error("TASK", "Taobao sign-in task failed: " + msg);

    return resultUtil.createTaskResult(taskConfig, {
      ok: false,
      stage: "TAOBAO_SIGNIN_FAILED",
      startedAt: startedAt,
      finishedAt: Date.now(),
      costMs: Date.now() - startedAt,
      errorMessage: msg,
      evidence: evidence
    });
  }
}

module.exports = {
  run: run
};
