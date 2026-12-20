/**
 * 脚本 - 使用线程通信控制
 */
function Script() {
  this.isRunning = false;
  this.isPaused = false;
  this._eventEmitter = events.emitter(); // 创建事件发射器
  this._thread = null;
}

/**
 * 启动脚本
 */
Script.prototype.start = function (config, logCallback, statusCallback) {
  const self = this;
  self.isRunning = true;
  self.isPaused = false;

  logCallback("脚本已启动");
  statusCallback("运行中");

  // 在新线程中执行脚本
  self._thread = threads.start(function () {
    let count = 0;
    const emitter = self._eventEmitter;

    // 监听暂停事件
    emitter.on("pause", function () {
      logCallback("⏸️ 收到暂停信号");
    });

    // 监听继续事件
    emitter.on("resume", function () {
      logCallback("▶️ 收到继续信号");
    });

    // 监听停止事件
    emitter.on("stop", function () {
      logCallback("⏹️ 收到停止信号");
    });

    // 主循环
    while (self.isRunning) {
      // 检查是否需要停止
      if (!self.isRunning) {
        break;
      }

      // 如果暂停，等待继续或停止信号
      if (self.isPaused) {
        sleep(100); // 暂停时短暂休眠，减少CPU占用
        continue;
      }

      // 执行实际任务
      count++;
      logCallback("🔄 任务执行中，计数: " + count);

      // 模拟任务执行
      sleep(1000);
    }

    logCallback("✅ 脚本执行完成");
    statusCallback("已完成");
  });
};

/**
 * 暂停脚本
 */
Script.prototype.pause = function () {
  if (this.isRunning && !this.isPaused) {
    this.isPaused = true;
    this._eventEmitter.emit("pause"); // 发送暂停信号
  }
};

/**
 * 继续脚本
 */
Script.prototype.resume = function () {
  if (this.isRunning && this.isPaused) {
    this.isPaused = false;
    this._eventEmitter.emit("resume"); // 发送继续信号
  }
};

/**
 * 停止脚本
 */
Script.prototype.stop = function () {
  if (this.isRunning) {
    this.isRunning = false;
    this.isPaused = false;
    this._eventEmitter.emit("stop"); // 发送停止信号

    // 等待线程结束
    if (this._thread) {
      try {
        this._thread.interrupt(); // 中断线程
      } catch (e) {
        console.error("中断线程失败:", e);
      }
      this._thread = null;
    }
  }
};

module.exports = Script;
