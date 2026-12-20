var resultUtil = require("../../core/result");

/**
 * 执行占位任务逻辑，用于未实现任务的骨架流程。
 * @param {*} taskConfig
 * @param {*} ctx
 * @param {*} stage
 * @param {*} message
 */
function runStub(taskConfig, ctx, stage, message) {
  var startedAt = Date.now();

  ctx.logger.info("TASK", "Stub run", {
    taskId: taskConfig.id,
    taskName: taskConfig.name
  });

  if (typeof sleep === "function") {
    sleep(300);
  }

  return resultUtil.createTaskResult(taskConfig, {
    ok: true,
    stage: stage,
    startedAt: startedAt,
    finishedAt: Date.now(),
    costMs: Date.now() - startedAt,
    errorCode: "",
    errorMessage: message,
    evidence: []
  });
}

module.exports = {
  runStub: runStub
};
