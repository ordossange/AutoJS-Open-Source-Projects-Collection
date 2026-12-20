const { Logger } = require('./Logger');
const CONFIG_PATH = './config/default.json';
const ACCOUNTS_PATH = './config/accounts.json';

const Config = {
  _data: null,
  _accounts: null,

  load() {
    try {
      if (files.exists(CONFIG_PATH)) {
        this._data = JSON.parse(files.read(CONFIG_PATH));
        Logger.info('Config loaded', 'Config');
      } else {
        Logger.warn('Default config not found, using fallback', 'Config');
        this._data = this._fallback();
      }
      if (files.exists(ACCOUNTS_PATH)) {
        this._accounts = JSON.parse(files.read(ACCOUNTS_PATH));
        Logger.info(`${this._accounts.accounts.length} account(s) loaded`, 'Config');
      } else {
        this._accounts = { accounts: [] };
        Logger.warn('No accounts file found', 'Config');
      }
    } catch (e) {
      Logger.error('Failed to load config: ' + e.message, 'Config');
      this._data = this._fallback();
      this._accounts = { accounts: [] };
    }
  },

  get(key) {
    const keys = key.split('.');
    let val = this._data;
    for (const k of keys) {
      if (val == null) return null;
      val = val[k];
    }
    return val;
  },

  getAccounts() {
    return this._accounts?.accounts || [];
  },

  getEnabledAccounts() {
    return (this._accounts?.accounts || []).filter(a => a.enabled).sort((a,b) => (a.priority||999) - (b.priority||999));
  },

  saveAccounts(accounts) {
    try {
      this._accounts = { accounts };
      files.write(ACCOUNTS_PATH, JSON.stringify(this._accounts, null, 2));
      Logger.info('Accounts saved', 'Config');
    } catch (e) {
      Logger.error('Failed to save accounts: ' + e.message, 'Config');
    }
  },

  _fallback() {
    return {
      engine: { loopIntervalMs: 30000, taskTimeoutMs: 300000, maxRetries: 3 },
      dailyTasks: { CollectRewards: true },
      buildingPriority: ['Castle'],
      training: { troops: [{type:'Infantry',count:1000}] }
    };
  }
};

module.exports = { Config };
