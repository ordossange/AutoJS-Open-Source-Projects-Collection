/**
 * ============================================================
 * 配置管理模块
 * ------------------------------------------------------------
 * 负责配置的读取、合并、持久化，以及账号与签到记录的增删改查。
 *
 * 存储方式: 整个配置对象序列化为 JSON 字符串，存入 AutoJS 的 storages。
 *   const _settings = require('./settings.js');
 *   let level = _settings.get('logLevel');
 *   _settings.set('skipIfDoneToday', false);
 * ============================================================
 */

let _defaultSettings = require('../config/default-settings.js');
let _dateUtil = require('../utils/date-util.js');
let _logger = require('./logger.js');
let _log = _logger.tag('配置');

let _STORAGE_NAME = 'mihoyo_sign_config';
let _CONFIG_KEY = 'settings_json';

let _cache = null;
let _store = null;

function getStore() {
    if (!_store) { _store = storages.create(_STORAGE_NAME); }
    return _store;
}

function deepClone(value) {
    return JSON.parse(JSON.stringify(value));
}

function mergeWithDefaults(saved) {
    let result = deepClone(_defaultSettings);
    if (!saved || typeof saved !== 'object') { return result; }
    Object.keys(_defaultSettings).forEach(function (key) {
        if (saved[key] !== undefined && saved[key] !== null) {
            result[key] = saved[key];
        }
    });
    return result;
}

function load(forceReload) {
    if (_cache && !forceReload) { return _cache; }
    let saved = null;
    try {
        let raw = getStore().get(_CONFIG_KEY, '');
        if (raw) {
            saved = JSON.parse(raw);
            _log.debug('已从存储加载配置');
        } else {
            _log.info('未找到已保存的配置，使用默认配置');
        }
    } catch (e) {
        _log.error('读取配置失败，将使用默认配置: ' + e);
        saved = null;
    }
    _cache = mergeWithDefaults(saved);
    return _cache;
}

function save() {
    try {
        let text = JSON.stringify(_cache || load());
        getStore().put(_CONFIG_KEY, text);
        _log.debug('配置已保存，大小 ' + text.length + ' 字节');
        return true;
    } catch (e) {
        _log.error('保存配置失败: ' + e);
        return false;
    }
}

function get(key, fallback) {
    let config = load();
    let value = config[key];
    if (value === undefined || value === null) {
        return fallback !== undefined ? fallback : _defaultSettings[key];
    }
    return value;
}

function set(key, value) {
    let config = load();
    config[key] = value;
    return save();
}

function update(patch) {
    if (!patch) { return false; }
    let config = load();
    Object.keys(patch).forEach(function (key) {
        config[key] = patch[key];
    });
    return save();
}

function getAll() {
    return deepClone(load());
}

function resetToDefaults() {
    _cache = deepClone(_defaultSettings);
    _log.warn('配置已重置为默认值');
    return save();
}

// ============================================================
// 账号管理
// ============================================================

function getAccounts() {
    let accounts = get('accounts', []);
    return Array.isArray(accounts) ? accounts : [];
}

function getEnabledAccounts() {
    return getAccounts().filter(function (account) {
        return account && account.enabled !== false;
    });
}

function findAccount(accountId) {
    let matched = getAccounts().filter(function (account) {
        return account.id === accountId;
    });
    return matched.length > 0 ? matched[0] : null;
}

function addAccount(account) {
    let accounts = getAccounts();
    let newAccount = {
        id: account.id || 'acc_' + Date.now() + '_' + Math.random().toString(36).substring(2, 6),
        name: account.name || ('账号' + (accounts.length + 1)),
        enabled: account.enabled !== false,
        tasks: Array.isArray(account.tasks) ? account.tasks : [],
    };
    accounts.push(newAccount);
    set('accounts', accounts);
    _log.info('已新增账号: ' + newAccount.name);
    return newAccount;
}

function updateAccount(accountId, patch) {
    let accounts = getAccounts();
    let found = false;
    for (let i = 0; i < accounts.length; i++) {
        if (accounts[i].id === accountId) {
            Object.keys(patch).forEach(function (key) {
                accounts[i][key] = patch[key];
            });
            found = true;
            break;
        }
    }
    if (!found) {
        _log.warn('未找到要更新的账号: ' + accountId);
        return false;
    }
    set('accounts', accounts);
    _log.debug('已更新账号: ' + accountId);
    return true;
}

function removeAccount(accountId) {
    let accounts = getAccounts().filter(function (account) {
        return account.id !== accountId;
    });
    set('accounts', accounts);

    let records = get('lastSuccessDates', {});
    Object.keys(records).forEach(function (key) {
        if (key.indexOf(accountId + '::') === 0) {
            delete records[key];
        }
    });
    set('lastSuccessDates', records);

    _log.info('已删除账号: ' + accountId);
    return true;
}

// ============================================================
// 签到记录
// ============================================================

function recordKey(accountId, taskId) {
    return accountId + '::' + taskId;
}

function isTaskDoneToday(accountId, taskId) {
    let records = get('lastSuccessDates', {});
    return records[recordKey(accountId, taskId)] === _dateUtil.today();
}

function markTaskDone(accountId, taskId) {
    let records = get('lastSuccessDates', {});
    records[recordKey(accountId, taskId)] = _dateUtil.today();
    set('lastSuccessDates', records);
    _log.debug('已记录任务完成: ' + recordKey(accountId, taskId));
}

function clearTaskRecords() {
    set('lastSuccessDates', {});
    _log.info('已清空所有签到记录');
}

module.exports = {
    load: load, save: save,
    get: get, set: set, update: update, getAll: getAll, resetToDefaults: resetToDefaults,
    getAccounts: getAccounts, getEnabledAccounts: getEnabledAccounts,
    findAccount: findAccount, addAccount: addAccount,
    updateAccount: updateAccount, removeAccount: removeAccount,
    isTaskDoneToday: isTaskDoneToday, markTaskDone: markTaskDone, clearTaskRecords: clearTaskRecords,
};