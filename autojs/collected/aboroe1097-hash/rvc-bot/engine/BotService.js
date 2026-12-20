const { Logger } = require('../lib/Logger');
const { Config } = require('../lib/Config');
const { Navigator } = require('../lib/Navigator');
const { ScreenReader } = require('./ScreenReader');
const { ActionExecutor } = require('./ActionExecutor');
const { AccountManager } = require('./AccountManager');
const { StateMachine, State } = require('./StateMachine');
const { TaskEngine } = require('./TaskEngine');

class BotService {
  constructor() {
    this._sm = new StateMachine();
    this._taskEngine = null;
    this._interval = null;
    this.onStatus = null;

    this._sm.onChange((state, prev) => {
      this._emitStatus();
    });
  }

  start() {
    if (this._sm.isRunning()) {
      Logger.warn('Bot already running', 'Bot');
      return;
    }

    Logger.info('=== RVC Bot Starting ===', 'Bot');
    this._sm.start();
    this._emitStatus();
    this._runLoop();
  }

  stop() {
    Logger.info('=== RVC Bot Stopping ===', 'Bot');
    this._sm.stop();
    if (this._taskEngine) this._taskEngine.stop();
    if (this._interval) {
      clearInterval(this._interval);
      this._interval = null;
    }
    this._emitStatus();
  }

  _runLoop() {
    const loop = async () => {
      if (!this._sm.shouldRun()) return;

      try {
        await this._mainCycle();
      } catch (e) {
        Logger.error(`Cycle error: ${e.message}`, 'Bot');
        this._sm.setState(State.ERROR);
      }

      if (this._sm.shouldRun()) {
        this._interval = setTimeout(() => this._runLoop(), Config.get('engine.loopIntervalMs') || 30000);
      }
    };
    loop();
  }

  async _mainCycle() {
    const accounts = Config.getEnabledAccounts();
    if (accounts.length === 0) {
      Logger.warn('No enabled accounts found', 'Bot');
      this._sm.setState(State.WAITING);
      return;
    }

    for (const account of accounts) {
      if (!this._sm.shouldRun()) break;

      this._sm.setState(State.ACCOUNT_SWITCH);
      this._emitStatus('Switching', account.name);

      const switched = await AccountManager.switchToAccount(account, accounts);
      if (!switched) {
        Logger.warn(`Skipping account: ${account.name} (switch failed)`, 'Bot');
        continue;
      }

      const navSuccess = Navigator.goTo('city', 15000);
      if (!navSuccess) {
        Logger.warn(`Could not reach city for: ${account.name}`, 'Bot');
        continue;
      }

      this._sm.setState(State.TASK_EXECUTION);
      this._taskEngine = new TaskEngine(account);
      this._emitStatus('Running tasks', account.name);

      await this._taskEngine.execute();
      this._taskEngine = null;

      sleep(Config.get('engine.accountSwitchDelayMs') || 5000);
    }

    this._sm.setState(State.WAITING);
    this._emitStatus('Cycle complete', '-');

    if (this._sm.shouldRun()) {
      Logger.info(`All accounts processed. Next cycle in ${(Config.get('engine.loopIntervalMs')||30000)/1000}s`, 'Bot');
    }
  }

  _emitStatus(status, account, task) {
    if (!this.onStatus) return;
    const s = status || this._sm.state;
    const a = account || '-';
    const t = task || '-';
    this.onStatus(s, a, t);
  }
}

module.exports = { BotService };
