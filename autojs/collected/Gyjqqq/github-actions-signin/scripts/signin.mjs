#!/usr/bin/env node
/**
 * 通用签到执行器
 *
 * - 读取 config/tasks.json 里的任务列表，逐个发 HTTP 请求
 * - 配置中的 {{VAR_NAME}} 会被替换成同名环境变量（来自 GitHub Secrets）
 * - 结果以 Markdown 表格打印，同时推送通知（Bark / Telegram / Server酱，可选）
 * - 有任务失败时进程以非 0 退出，GitHub 会自动发邮件提醒
 *
 * 依赖：Node.js 18+，无第三方库
 */

import { readFile } from 'node:fs/promises';
import { fileURLToPath } from 'node:url';
import path from 'node:path';
import { notify } from './notify.mjs';

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const CONFIG_PATH = process.env.CONFIG_PATH || path.join(ROOT, 'config', 'tasks.json');
const TIMEOUT_MS = Number(process.env.TIMEOUT_MS || 20000);
const RETRY = Number(process.env.RETRY || 2);

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

/** 把配置里的 {{VAR}} 换成环境变量的值 */
function injectEnv(value) {
  if (typeof value === 'string') {
    return value.replace(/\{\{\s*([A-Za-z0-9_]+)\s*\}\}/g, (_m, key) => {
      if (process.env[key] === undefined) {
        throw new Error(`缺少环境变量 ${key}，请在仓库 Settings → Secrets 中配置`);
      }
      return process.env[key];
    });
  }
  if (Array.isArray(value)) return value.map(injectEnv);
  if (value && typeof value === 'object') {
    return Object.fromEntries(Object.entries(value).map(([k, v]) => [k, injectEnv(v)]));
  }
  return value;
}

async function loadTasks() {
  const raw = await readFile(CONFIG_PATH, 'utf8');
  let cfg;
  try {
    cfg = JSON.parse(raw);
  } catch (e) {
    throw new Error(`config/tasks.json 不是合法 JSON：${e.message}`);
  }
  const tasks = (cfg.tasks || []).filter((t) => t.enabled !== false);
  return tasks.map(injectEnv);
}

function checkSuccess(task, status, text) {
  if (task.success?.status && status !== task.success.status) return false;
  if (status < 200 || status >= 300) return false;
  const has = task.success?.contains;
  if (has) return Array.isArray(has) ? has.some((k) => text.includes(k)) : text.includes(has);
  const hasNot = task.success?.notContains;
  if (hasNot) {
    return Array.isArray(hasNot)
      ? !hasNot.some((k) => text.includes(k))
      : !text.includes(hasNot);
  }
  return true;
}

const snippet = (text) => String(text).replace(/\s+/g, ' ').trim().slice(0, 160);

async function runTask(task) {
  const method = (task.method || 'GET').toUpperCase();
  const headers = {
    'User-Agent':
      task.userAgent ||
      'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36',
    ...(task.headers || {}),
  };

  let body;
  if (task.body !== undefined && task.body !== null && method !== 'GET') {
    if (task.bodyType === 'raw') {
      if (!headers['content-type'] && !headers['Content-Type']) {
        headers['Content-Type'] = 'text/plain';
      }
      body = String(task.body);
    } else if (task.bodyType === 'form') {
      headers['Content-Type'] = 'application/x-www-form-urlencoded';
      body = new URLSearchParams(task.body).toString();
    } else {
      headers['Content-Type'] = 'application/json';
      body = JSON.stringify(task.body);
    }
  }

  let lastErr = '';
  for (let attempt = 1; attempt <= RETRY; attempt++) {
    try {
      const res = await fetch(task.url, {
        method,
        headers,
        body,
        redirect: 'follow',
        signal: AbortSignal.timeout(TIMEOUT_MS),
      });
      const text = await res.text();
      return {
        ok: checkSuccess(task, res.status, text),
        status: res.status,
        detail: snippet(text),
        attempts: attempt,
      };
    } catch (e) {
      lastErr = e.name === 'TimeoutError' ? `超时 ${TIMEOUT_MS}ms` : e.message;
      if (attempt < RETRY) await sleep(2000 * attempt);
    }
  }
  return { ok: false, status: 0, detail: lastErr, attempts: RETRY };
}


async function main() {
  let tasks;
  try {
    tasks = await loadTasks();
  } catch (e) {
    console.error(`配置加载失败：${e.message}`);
    process.exit(1);
  }

  if (tasks.length === 0) {
    console.log('没有启用的任务，检查 config/tasks.json 的 enabled 字段');
    return;
  }

  const results = [];
  for (const task of tasks) {
    const r = await runTask(task);
    results.push({ name: task.name || task.url, ...r });
    if (task.interval) await sleep(Number(task.interval) * 1000);
  }

  const okCount = results.filter((r) => r.ok).length;
  const title = `签到 ${okCount}/${results.length} 成功`;
  const lines = results.map(
    (r) => `${r.ok ? '成功' : '失败'} | ${r.name} | ${r.status || '-'} | ${r.detail}`
  );
  const content = lines.join('\n');

  const table = [
    '| 状态 | 任务 | HTTP | 详情 |',
    '| --- | --- | --- | --- |',
    ...results.map((r) => `| ${r.ok ? '成功' : '失败'} | ${r.name} | ${r.status || '-'} | ${r.detail} |`),
  ].join('\n');
  console.log(`### ${title}\n`);
  console.log(table);

  const notifyResult = await notify(title, content);
  if (notifyResult.length) console.log(`\n${notifyResult.join('；')}`);

  if (okCount < results.length) process.exit(1);
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
