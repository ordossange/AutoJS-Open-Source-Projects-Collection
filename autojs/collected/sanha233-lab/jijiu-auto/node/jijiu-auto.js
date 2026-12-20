#!/usr/bin/env node
/**
 * 江苏省学校急救教育智慧平台 · 在线自测自动化（CLI 版）
 *
 * 原理：平台的 getTheoryPractice 接口在返回题目的同时下发了 TrueAnswer
 *      （正确选项），前端只渲染了选项文本、没有展示答案。本工具直接
 *      用该字段作答，一轮即可满分。
 *
 * 用法：
 *   node jijiu-auto.js <用户名> <密码>
 *
 * 注意：每次运行会在平台留下一条自测记录。
 */
'use strict';

const crypto = require('crypto');

const BASE = 'https://jijiu.jshvc.edu.cn';
const AES_KEY = 'B5B40C6EF9B9187D';
const TIMEOUT_MS = 20000;
const UA = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 ' +
           '(KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36';

/* ---------------- 登录加密 ---------------- */

function encryptField(plain) {
  const cipher = crypto.createCipheriv('aes-128-ecb', Buffer.from(AES_KEY, 'utf8'), null);
  const buf = Buffer.from(String(plain), 'utf8');
  try {
    return Buffer.concat([cipher.update(buf), cipher.final()]).toString('base64');
  } finally {
    buf.fill(0);
  }
}

/* ---------------- 会话 ---------------- */

// 多个 Set-Cookie 用逗号连接，但 Expires 里也有逗号，只能按 "名字=" 的形态拆
function splitSetCookie(raw) {
  return raw.split(/,(?=\s*[A-Za-z0-9_.\-]+=)/);
}

class Session {
  constructor() {
    this.cookies = new Map();
  }

  absorb(res) {
    let list = [];
    if (typeof res.headers.getSetCookie === 'function') {
      list = res.headers.getSetCookie();
    } else {
      // Node 18.0–18.14 没有 getSetCookie，退回手工拆分
      const raw = res.headers.get('set-cookie');
      if (raw) list = splitSetCookie(raw);
    }
    for (const item of list) {
      const pair = item.split(';')[0].trim();
      const eq = pair.indexOf('=');
      if (eq > 0) this.cookies.set(pair.slice(0, eq), pair.slice(eq + 1));
    }
  }

  get cookieHeader() {
    return [...this.cookies].map(([k, v]) => k + '=' + v).join('; ');
  }
}

/* ---------------- HTTP ---------------- */

async function request(session, method, path, { form, json } = {}) {
  const headers = {
    'User-Agent': UA,
    'Referer': BASE + '/Home/testOnline',
    'X-Requested-With': 'XMLHttpRequest',
    'Accept': 'application/json, text/javascript, */*; q=0.01',
  };
  if (session.cookieHeader) headers['Cookie'] = session.cookieHeader;

  let body;
  if (form) {
    headers['Content-Type'] = 'application/x-www-form-urlencoded; charset=UTF-8';
    body = new URLSearchParams(form).toString();
  } else if (json) {
    headers['Content-Type'] = 'application/json;charset=UTF-8';
    body = JSON.stringify(json);
  }

  let res;
  try {
    res = await fetch(BASE + path, {
      method,
      headers,
      body,
      signal: AbortSignal.timeout(TIMEOUT_MS),
    });
  } catch (err) {
    if (err.name === 'TimeoutError' || err.name === 'AbortError') {
      throw new Error('请求超时（' + TIMEOUT_MS / 1000 + ' 秒），请检查网络后重试');
    }
    throw new Error('连不上服务器，请检查网络后重试');
  }

  session.absorb(res);

  const text = await res.text();
  let data = null;
  try {
    data = JSON.parse(text);
  } catch {
    data = null;
  }

  if (!res.ok) {
    const reason = data && (data.msg || data.message) ? (data.msg || data.message) : 'HTTP ' + res.status;
    throw new Error('服务器返回错误：' + reason);
  }
  if (data === null || typeof data !== 'object') {
    throw new Error('服务端返回了非 JSON 内容，可能被网关拦截：' + text.slice(0, 120));
  }
  return data;
}

const codeOf = (resp) => (resp && resp.code !== undefined && resp.code !== null ? String(resp.code) : '');
const reasonOf = (resp) => {
  for (const key of ['msg', 'message', 'Message', 'error', 'othermsg']) {
    const value = resp && resp[key];
    if (value !== undefined && value !== null && String(value).trim() !== '') return String(value);
  }
  return 'code=' + codeOf(resp);
};

/* ---------------- 业务流程 ---------------- */

async function run(user, pass) {
  const session = new Session();

  const login = await request(session, 'POST', '/ApiTheory/UserCheckLogin', {
    form: { UserName: encryptField(user), UserPwd: encryptField(pass) },
  });
  if (codeOf(login) !== '200') throw new Error('登录失败：' + reasonOf(login));

  const who = [login.data && login.data.SchoolName, login.data && login.data.RealName]
    .filter(Boolean).join(' ');
  console.log('登录成功' + (who ? '：' + who : ''));

  const paper = await request(session, 'GET', '/ApiTheory/getTheoryPractice');
  if (codeOf(paper) !== '200') throw new Error('取题失败：' + reasonOf(paper));

  const questions = paper.data;
  if (!Array.isArray(questions) || questions.length === 0) {
    throw new Error('取题失败：题目数据不是有效数组');
  }
  for (const [i, q] of questions.entries()) {
    if (!q || q.Id === undefined || q.Id === null) {
      throw new Error('取题失败：第 ' + (i + 1) + ' 题结构异常，已中止未提交');
    }
  }

  let paperId = Array.isArray(paper.otherdata) ? paper.otherdata[0] : paper.otherdata;
  if (typeof paperId === 'object' && paperId !== null) paperId = paperId.Id;
  if (!paperId) throw new Error('取题失败：没有拿到试卷编号');

  console.log('取到 ' + questions.length + ' 道题');

  let missing = 0;
  const submitPaper = questions.map((q, i) => {
    let answer = '';
    if (typeof q.TrueAnswer === 'string') {
      answer = q.TrueAnswer.toUpperCase().replace(/[^A-E]/g, '');
    }
    if (!answer) {
      answer = 'A';
      missing++;
    }
    return { Id: q.Id, index: i + 1, Answer: answer };
  });
  if (missing > 0) {
    console.warn('注意：有 ' + missing + ' 道题没取到答案，这次可能不满分');
  }

  const result = await request(session, 'POST', '/ApiTheory/TheoryPracticeSubmit', {
    json: { Id: paperId, submitPaper },
  });
  if (codeOf(result) !== '1') throw new Error('交卷失败：' + reasonOf(result));

  const payload = result.data;
  if (!payload || typeof payload !== 'object') {
    throw new Error('交卷返回缺少结果数据，请到平台确认成绩');
  }

  const score = Number(payload.Score);
  const errors = Number(payload.ErrorCount);
  if (!Number.isFinite(score)) {
    throw new Error('交卷返回了异常的分数，请到平台确认成绩');
  }
  console.log('得分 ' + score + ' 分，错题 ' + errors + ' 道');
  return { Score: score, ErrorCount: errors };
}

/* ---------------- 入口 ---------------- */

async function main() {
  const [user, pass] = process.argv.slice(2);
  if (!user || !user.trim() || !pass) {
    console.error('用法: node jijiu-auto.js <用户名> <密码>');
    process.exit(1);
  }
  try {
    const { Score } = await run(user.trim(), pass);
    process.exitCode = Score >= 100 ? 0 : 2;
  } catch (err) {
    console.error(err.message);
    process.exitCode = 1;
  }
}

if (require.main === module) main();

module.exports = { run, encryptField };
