'use strict';

/**
 * 后台作业的启动结果,供 /api/health 读取。
 *
 * 为什么要有它:作业启动失败以前只是一行 console.error —— 进程照常 online、health 照常 200、
 * pm2 照常绿。如果 payoutDispatchQueue 起不来,派单就停了,而外面看不出任何异常。
 * 切流前的 --enable 前置检查要能回答的是"这台机器的作业**全都真的起来了**",
 * 而不只是"这台机器按角色应该跑作业"。
 */

let _state = { started: [], skipped: [], failed: [], recorded_at: null };

function set(next) {
  _state = {
    started: next.started || [],
    skipped: next.skipped || [],
    failed: next.failed || [],
    recorded_at: new Date().toISOString(),
  };
}

// 异步失败(start() 返回的 Promise 后来 reject)也要能补记进来
function addFailure(name) {
  if (!_state.failed.includes(name)) _state.failed = [..._state.failed, name];
  _state.started = _state.started.filter((n) => n !== name);
}

function get() { return { ..._state }; }
function ok() { return _state.failed.length === 0; }

module.exports = { set, addFailure, get, ok };
