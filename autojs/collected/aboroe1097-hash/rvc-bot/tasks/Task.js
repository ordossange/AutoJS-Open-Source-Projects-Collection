const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Logger } = require('../lib/Logger');
const { TaskStatus } = require('../engine/TaskEngine');

class BaseTask {
  constructor(account) {
    this.account = account;
    this._stopped = false;
    this.name = this.constructor.name;
  }

  async execute() {
    throw new Error('Task must implement execute()');
  }

  stop() {
    this._stopped = true;
  }

  async findAndTap(text, timeoutMs = 3000) {
    const el = await ScreenReader.waitForText(text, timeoutMs);
    if (el) {
      ActionExecutor.tap(el);
      sleep(500);
      return true;
    }
    return false;
  }

  async findAndTapContains(text, timeoutMs = 3000) {
    const el = await ScreenReader.waitForTextContains(text, timeoutMs);
    if (el) {
      ActionExecutor.tap(el);
      sleep(500);
      return true;
    }
    return false;
  }

  success(msg) {
    return { status: TaskStatus.SUCCESS, message: msg || '' };
  }

  failed(msg) {
    return { status: TaskStatus.FAILED, message: msg || '' };
  }

  retry(msg) {
    return { status: TaskStatus.RETRY, message: msg || '' };
  }

  skip(msg) {
    return { status: TaskStatus.SKIP, message: msg || '' };
  }

  log(msg) {
    Logger.info(`[${this.name}] ${msg}`);
  }

  warn(msg) {
    Logger.warn(`[${this.name}] ${msg}`);
  }
}

module.exports = { BaseTask };
