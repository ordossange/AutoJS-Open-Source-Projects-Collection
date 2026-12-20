#!/usr/bin/env node
/**
 * Buddy 成长中心 — 连续登录奖励自动兑换
 *
 * 机制说明（根据前端代码分析）：
 *   - 打卡/连登由服务端按登录行为自动记录，前端没有"签到"接口，所以本脚本只需带 Cookie 请求即可顺带打卡
 *   - 真正发放积分的是兑换接口：POST /activity/growth/redeem  body { tier, client_token }
 *   - 档位：7d / 14d / 28d，每档每月限兑 1 次，连登天数每月清零
 *
 * 环境变量：
 *   COOKIE_WORKBUDDY   必填，浏览器里复制的完整 Cookie 字符串
 *   BASE_URL           默认 https://www.workbuddy.cn
 *   TIERS              要兑换的档位，逗号分隔，默认 7d,14d,28d
 *   DRY_RUN            设为 1 时只查询不兑换
 *
 * 退出码：仅当 Cookie 失效（401/403）或网络异常时非 0，未达标/已领取不算失败
 */

import { randomUUID } from 'node:crypto';
import { notify } from './notify.mjs';

const BASE_URL = (process.env.BASE_URL || 'https://www.workbuddy.cn').replace(/\/$/, '');
const COOKIE = process.env.COOKIE_WORKBUDDY;
const TIERS = (process.env.TIERS || '7d,14d,28d').split(',').map((s) => s.trim()).filter(Boolean);
const DRY_RUN = process.env.DRY_RUN === '1';
const TIMEOUT_MS = Number(process.env.TIMEOUT_MS || 20000);

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

const HEADERS = {
  Cookie: COOKIE || '',
  'Content-Type': 'application/json',
  accept: 'application/json, text/plain, */*',
  'accept-language': 'zh-CN,zh;q=0.9',
  'x-client-platform': 'web',
  referer: `${BASE_URL}/profile/growth-center`,
  'user-agent':
    'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36',
};

const snippet = (t) => String(t ?? '').replace(/\s+/g, ' ').trim().slice(0, 200);

async function call(path, options = {}) {
  const url = `${BASE_URL}${path}`;
  try {
    const res = await fetch(url, {
      ...options,
      headers: { ...HEADERS, ...(options.headers || {}) },
      signal: AbortSignal.timeout(TIMEOUT_MS),
    });
    const text = await res.text();
    let json;
    try {
      json = JSON.parse(text);
    } catch {
      /* 非 JSON，保留原始文本 */
    }
    return { ok: res.ok, status: res.status, json, text, error: null };
  } catch (e) {
    return { ok: false, status: 0, json: null, text: '', error: e.name === 'TimeoutError' ? '超时' : e.message };
  }
}

const authExpired = (r) => r.status === 401 || r.status === 403;
const bizOk = (r) => r.ok && (r.json?.code === undefined || r.json?.code === 0);
const failReason = (r) =>
  r.error || r.json?.msg || r.json?.message || r.json?.error || (r.text ? snippet(r.text) : `HTTP ${r.status}`);

async function main() {
  if (!COOKIE) {
    console.error('缺少环境变量 COOKIE_WORKBUDDY，请在仓库 Secrets 里配置');
    process.exit(1);
  }

  const lines = [];
  const rows = [];
  let fatal = false;

  // 1. 连登天数
  const streak = await call('/activity/growth/streak');
  if (authExpired(streak)) {
    console.error(`Cookie 已失效（HTTP ${streak.status}），请重新抓取并更新 Secret`);
    await notify('成长中心：Cookie 失效', `HTTP ${streak.status}，需要更新 COOKIE_WORKBUDDY`);
    process.exit(1);
  }
  const streakText = streak.ok ? snippet(JSON.stringify(streak.json ?? streak.text)) : failReason(streak);
  console.log(`连登天数查询：${streakText}`);

  // 2. 兑换概览
  const summary = await call('/activity/growth/redeem/summary');
  if (summary.ok) console.log(`兑换概览：${snippet(JSON.stringify(summary.json ?? summary.text))}`);
  else if (!authExpired(summary)) console.log(`兑换概览读取失败：${failReason(summary)}`);

  if (DRY_RUN) {
    console.log('\nDRY_RUN=1，只查询不兑换');
    return;
  }

  // 3. 逐档兑换
  for (const tier of TIERS) {
    const r = await call('/activity/growth/redeem', {
      method: 'POST',
      body: JSON.stringify({ tier, client_token: randomUUID() }),
    });

    if (authExpired(r)) {
      fatal = true;
      rows.push({ tier, result: '失败', detail: `Cookie 失效 HTTP ${r.status}` });
      break;
    }
    if (r.error) {
      fatal = true;
      rows.push({ tier, result: '失败', detail: r.error });
      continue;
    }
    if (bizOk(r)) {
      const d = r.json?.data || {};
      const got = [
        d.creditGranted ? `积分+${d.creditGranted}` : '',
        d.energyGranted ? `能量+${d.energyGranted}` : '',
        d.cardsGranted ? `补登卡+${d.cardsGranted}` : '',
        d.chancesGranted ? `抽奖+${d.chancesGranted}` : '',
      ]
        .filter(Boolean)
        .join(' ');
      rows.push({ tier, result: '成功', detail: got || snippet(JSON.stringify(r.json)) });
    } else {
      rows.push({ tier, result: '跳过', detail: failReason(r) });
    }
    await sleep(3000);
  }

  const okCount = rows.filter((r) => r.result === '成功').length;
  const title = `连登兑换 ${okCount}/${rows.length} 档成功`;
  console.log(`\n### ${title}\n`);
  console.log('| 档位 | 结果 | 详情 |');
  console.log('| --- | --- | --- |');
  for (const r of rows) console.log(`| ${r.tier} | ${r.result} | ${r.detail} |`);
  lines.push(...rows.map((r) => `${r.tier} ${r.result}：${r.detail}`));

  const pushResult = await notify(title, lines.join('\n'));
  if (pushResult.length) console.log(`\n${pushResult.join('；')}`);

  if (fatal) process.exit(1);
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
