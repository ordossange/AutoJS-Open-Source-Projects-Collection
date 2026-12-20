const { Logger } = require('../lib/Logger');

const State = {
  IDLE: 'IDLE',
  RUNNING: 'RUNNING',
  ACCOUNT_SWITCH: 'ACCOUNT_SWITCH',
  TASK_EXECUTION: 'TASK_EXECUTION',
  GATHERING: 'GATHERING',
  WAITING: 'WAITING',
  ERROR: 'ERROR',
  STOPPED: 'STOPPED'
};

class StateMachine {
  constructor() {
    this._state = State.IDLE;
    this._prevState = null;
    this._listeners = [];
    this._errorCount = 0;
    this._maxErrors = 5;
    this._shouldRun = false;
  }

  get state() { return this._state; }

  onChange(fn) {
    this._listeners.push(fn);
  }

  setState(newState) {
    if (newState === this._state) return;
    this._prevState = this._state;
    this._state = newState;
    Logger.info(`State: ${this._prevState} -> ${newState}`, 'StateMachine');
    for (const fn of this._listeners) fn(newState, this._prevState);

    if (newState === State.ERROR) {
      this._errorCount++;
      if (this._errorCount >= this._maxErrors) {
        Logger.error(`Max errors (${this._maxErrors}) reached, stopping`, 'StateMachine');
        this.setState(State.STOPPED);
      }
    } else if (newState !== State.ERROR) {
      this._errorCount = 0;
    }
  }

  isRunning() {
    return this._state !== State.STOPPED && this._state !== State.IDLE;
  }

  shouldRun() { return this._shouldRun; }

  start() {
    this._shouldRun = true;
    this._errorCount = 0;
    this.setState(State.RUNNING);
  }

  stop() {
    this._shouldRun = false;
    this.setState(State.STOPPED);
  }

  pause() {
    this.setState(State.WAITING);
  }

  resume() {
    if (this._state === State.WAITING) {
      this.setState(State.RUNNING);
    }
  }

  getState() { return this._state; }
  getErrorCount() { return this._errorCount; }
}

module.exports = { StateMachine, State };
