const { Logger } = require('../lib/Logger');
const { Config } = require('../lib/Config');
const { taskRegistry } = require('../tasks/registry');

const TaskStatus = {
  SUCCESS: 'SUCCESS',
  FAILED: 'FAILED',
  RETRY: 'RETRY',
  SKIP: 'SKIP'
};

class TaskEngine {
  constructor(account) {
    this.account = account;
    this._tasks = [];
    this._currentTask = null;
    this._shouldStop = false;
  }

  async execute() {
    Logger.info(`Starting task cycle for: ${this.account.name}`, 'TaskEngine');
    this._shouldStop = false;

    const enabled = this.account.dailyTasks || {};
    taskRegistry.loadBuiltInTasks();
    const available = taskRegistry.getEnabled(enabled);

    for (const TaskClass of available) {
      if (this._shouldStop) break;

      this._currentTask = new TaskClass(this.account);
      const taskName = this._currentTask.constructor.name;

      Logger.info(`-> ${taskName}`, 'TaskEngine');

      const result = await this._runWithTimeout(this._currentTask);
      Logger.info(`  ${result.status}: ${taskName} (${result.message || ''})`, 'TaskEngine');

      if (result.status === TaskStatus.RETRY) {
        const retries = this.account.retries || Config.get('engine.maxRetries') || 3;
        for (let i = 0; i < retries; i++) {
          if (this._shouldStop) break;
          Logger.info(`  retry ${i+1}/${retries}: ${taskName}`, 'TaskEngine');
          sleep(Config.get('engine.retryDelayMs') || 10000);
          const retryResult = await this._runWithTimeout(new TaskClass(this.account));
          Logger.info(`  ${retryResult.status} (retry ${i+1}): ${taskName}`, 'TaskEngine');
          if (retryResult.status === TaskStatus.SUCCESS) break;
        }
      }
    }

    Logger.success(`Task cycle complete for: ${this.account.name}`, 'TaskEngine');
  }

  async _runWithTimeout(task) {
    const timeout = Config.get('engine.taskTimeoutMs') || 300000;

    try {
      let timeoutId = null;
      const timeoutPromise = new Promise(resolve => {
        timeoutId = setTimeout(() => resolve({ status: TaskStatus.FAILED, message: 'timeout' }), timeout);
      });
      const result = await Promise.race([task.execute(), timeoutPromise]);
      if (timeoutId) clearTimeout(timeoutId);
      return result || { status: TaskStatus.SUCCESS };
    } catch (e) {
      Logger.error(`Task error: ${e.message}`, task.constructor.name);
      return { status: TaskStatus.FAILED, message: e.message };
    }
  }

  stop() {
    this._shouldStop = true;
    if (this._currentTask && typeof this._currentTask.stop === 'function') {
      this._currentTask.stop();
    }
  }
}

module.exports = { TaskEngine, TaskStatus };
