#!/usr/bin/env node
/**
 * 把浏览器「Copy as cURL」的内容转成 config/tasks.json 里的任务对象。
 *
 * 用法：
 *   node scripts/curl-to-task.mjs curl.txt
 *   node scripts/curl-to-task.mjs curl.txt --name "Buddy加油站"
 *   pbpaste | node scripts/curl-to-task.mjs -
 *
 * 会自动做三件事：
 *   1. 丢掉浏览器临时指纹头（sec-ch-ua / sec-fetch-* / priority 等）
 *   2. 把 Cookie 抽成 {{COOKIE_1}} 占位符，避免明文进仓库
 *   3. 自动识别 JSON / 表单 / 原始 body
 */

import { readFileSync } from 'node:fs';

const DROP_HEADERS = [
  'sec-ch-ua',
  'sec-ch-ua-mobile',
  'sec-ch-ua-platform',
  'sec-fetch-dest',
  'sec-fetch-mode',
  'sec-fetch-site',
  'sec-fetch-user',
  'priority',
  'upgrade-insecure-requests',
  'accept-encoding',
  'content-length',
];

/** 按 shell 规则切分：支持单引号、双引号、反斜杠续行 */
function tokenize(input) {
  const tokens = [];
  let cur = '';
  let started = false;
  let quote = null;
  let i = 0;
  while (i < input.length) {
    const ch = input[i];
    if (quote) {
      if (ch === quote) quote = null;
      else cur += ch;
      i++;
      continue;
    }
    if (ch === "'" || ch === '"') {
      quote = ch;
      started = true;
      i++;
      continue;
    }
    if (ch === '\\') {
      const next = input[i + 1];
      if (next === '\n') {
        i += 2;
        continue;
      }
      if (next === undefined) {
        i++;
        continue;
      }
      cur += next;
      started = true;
      i += 2;
      continue;
    }
    if (/\s/.test(ch)) {
      if (started) {
        tokens.push(cur);
        cur = '';
        started = false;
      }
      i++;
      continue;
    }
    cur += ch;
    started = true;
    i++;
  }
  if (started) tokens.push(cur);
  return tokens;
}

function splitHeader(raw) {
  const idx = raw.indexOf(':');
  if (idx === -1) return null;
  return [raw.slice(0, idx).trim(), raw.slice(idx + 1).trim()];
}

function parseBody(raw) {
  if (raw === undefined) return { body: undefined, bodyType: undefined };
  try {
    const v = JSON.parse(raw);
    if (v && typeof v === 'object') return { body: v, bodyType: 'json' };
  } catch {
    /* 不是 JSON，继续判断 */
  }
  if (/^[^\s=&]+=[^\s=&]*(&[^\s=&]+=[^\s=&]*)*$/.test(raw) && raw.includes('=')) {
    const obj = {};
    for (const [k, v] of new URLSearchParams(raw)) obj[k] = v;
    return { body: obj, bodyType: 'form' };
  }
  return { body: raw, bodyType: 'raw' };
}

const mask = (s) => (s.length <= 20 ? s.slice(0, 4) + '…' : `${s.slice(0, 8)}…${s.slice(-6)}`);

function convert(text, name) {
  const tokens = tokenize(text).filter((t) => t !== 'curl');
  let url = '';
  let method = '';
  let cookie = '';
  let bodyRaw;
  const headers = {};

  for (let i = 0; i < tokens.length; i++) {
    const t = tokens[i];
    const next = tokens[i + 1];
    switch (t) {
      case '--url':
      case '-L':
        if (t === '--url') url = next, i++;
        break;
      case '-X':
      case '--request':
        method = (next || '').toUpperCase();
        i++;
        break;
      case '-H':
      case '--header': {
        const pair = splitHeader(next || '');
        if (pair) headers[pair[0].toLowerCase()] = pair[1];
        i++;
        break;
      }
      case '-b':
      case '--cookie':
        cookie = next || '';
        i++;
        break;
      case '-d':
      case '--data':
      case '--data-raw':
      case '--data-binary':
      case '--data-urlencode':
        bodyRaw = next;
        i++;
        break;
      case '--compressed':
      case '-s':
      case '-S':
      case '-k':
      case '-i':
      case '-v':
        break;
      default:
        if (!url && /^https?:\/\//.test(t)) url = t;
    }
  }

  const cookieFromHeader = headers.cookie || headers.Cookie;
  if (!cookie && cookieFromHeader) cookie = cookieFromHeader;
  delete headers.cookie;
  delete headers.Cookie;

  const { body, bodyType } = parseBody(bodyRaw);
  const cleanHeaders = {};
  for (const [k, v] of Object.entries(headers)) {
    if (DROP_HEADERS.includes(k)) continue;
    const placeholder = /\{\{[^}]+\}\}/.test(v) ? v : v;
    cleanHeaders[k] = placeholder;
  }

  const task = {
    name: name || (() => {
      try {
        return new URL(url).pathname.split('/').filter(Boolean).slice(-2).join('/') || '未命名任务';
      } catch {
        return '未命名任务';
      }
    })(),
    enabled: true,
    method: method || (bodyRaw !== undefined ? 'POST' : 'GET'),
    url,
    headers: { Cookie: cookie ? '{{COOKIE_1}}' : undefined, ...cleanHeaders },
    ...(body !== undefined ? { body, bodyType } : {}),
    interval: 3,
  };
  if (!cookie) delete task.headers.Cookie;

  return { task, cookie };
}

const args = process.argv.slice(2);
const nameIdx = args.indexOf('--name');
const customName = nameIdx !== -1 ? args[nameIdx + 1] : undefined;
const file = args.find((a, i) => !a.startsWith('--') && !(nameIdx !== -1 && (i === nameIdx || i === nameIdx + 1)));

if (!file) {
  console.error('用法: node scripts/curl-to-task.mjs <curl文件|-> [--name "任务名"]');
  process.exit(1);
}

let text;
if (file === '-') {
  text = readFileSync(0, 'utf8');
} else {
  text = readFileSync(file, 'utf8');
}

const { task, cookie } = convert(text, customName);

console.log('// 复制下面这段到 config/tasks.json 的 tasks 数组里\n');
console.log(JSON.stringify(task, null, 2));
if (cookie) {
  console.log(`\n// 到 GitHub 仓库 Secrets 里添加：COOKIE_1 = ${mask(cookie)}（已打码，用完整值）`);
}
console.log('\n提示：success.contains 建议填返回里表示成功的关键词，比如 "success" / "已签到"，方便判断是否真签上了。');
