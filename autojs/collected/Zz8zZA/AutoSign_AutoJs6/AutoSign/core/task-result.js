/**
 * 任务执行结果模块
 * 定义统一的任务结果结构与状态枚举，所有 UI 引擎返回的结果
 * 必须用本模块构造。
 */

let _STATUS = {
    SUCCESS: 'SUCCESS',
    ALREADY_DONE: 'ALREADY_DONE',
    SKIPPED: 'SKIPPED',
    CAPTCHA: 'CAPTCHA',
    FAILED: 'FAILED',
    NOT_SUPPORTED: 'NOT_SUPPORTED',
};

let _TERMINAL_OK = [_STATUS.SUCCESS, _STATUS.ALREADY_DONE, _STATUS.SKIPPED];
let _RETRYABLE = [_STATUS.CAPTCHA, _STATUS.FAILED];

function create(status, message, extra) {
    extra = extra || {};
    return {
        status: status,
        message: message || '',
        success: _TERMINAL_OK.indexOf(status) >= 0,
        retryable: _RETRYABLE.indexOf(status) >= 0,
        detail: extra.detail || null,
        timestamp: Date.now(),
    };
}

function success(message, extra) { return create(_STATUS.SUCCESS, message || '签到成功', extra); }
function alreadyDone(message, extra) { return create(_STATUS.ALREADY_DONE, message || '今日已签到，无需重复操作', extra); }
function skipped(message, extra) { return create(_STATUS.SKIPPED, message || '已跳过', extra); }
function captcha(message, extra) { return create(_STATUS.CAPTCHA, message || '触发验证码，需手动验证', extra); }
function failed(message, extra) { return create(_STATUS.FAILED, message || '执行失败', extra); }
function notSupported(message, extra) { return create(_STATUS.NOT_SUPPORTED, message || '当前引擎不支持该任务', extra); }

module.exports = {
    STATUS: _STATUS,
    create: create,
    success: success,
    alreadyDone: alreadyDone,
    skipped: skipped,
    captcha: captcha,
    failed: failed,
    notSupported: notSupported,
};