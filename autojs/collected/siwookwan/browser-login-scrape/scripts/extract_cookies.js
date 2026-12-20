const { chromium } = require('playwright-core');
const fs = require('fs');
const path = require('path');

// 通用 Cookie 提取脚本（不弹窗）
// 用法: node extract_cookies.js [cookie输出路径]
// 默认输出到当前工作目录的 cookies.json
// 说明: 连接用户已开的「调试Chrome」(默认端口9222)，提取目标平台登录 Cookie，
//       提取完用 disconnect 断开，绝不关闭用户的 Chrome。
// 换平台: 用环境变量 COOKIE_DOMAINS 覆盖（逗号分隔的 URL 列表，默认飞瓜）。

const CDP_PORT = Number(process.env.CDP_PORT || 9222);
const WORK_DIR = process.env.WORK_DIR || process.cwd();
const OUT = process.argv[2] || process.env.COOKIE_FILE || path.join(WORK_DIR, 'cookies.json');

const TARGET_DOMAINS = (process.env.COOKIE_DOMAINS ||
  'https://dy.feigua.cn,https://www.feigua.cn,https://.feigua.cn,https://.dy.feigua.cn')
  .split(',').map(s => s.trim()).filter(Boolean);

(async () => {
  const browser = await chromium.connectOverCDP(`http://127.0.0.1:${CDP_PORT}`);
  const context = browser.contexts()[0];
  const cookies = await context.cookies(TARGET_DOMAINS);

  const out = { extractedAt: new Date().toISOString(), cookies };
  fs.writeFileSync(OUT, JSON.stringify(out, null, 2));

  const loginHints = cookies.filter(c => /session|token|auth|feigua|login|uid|user/i.test(c.name));
  console.log('SAVED_TOTAL=' + cookies.length);
  console.log('LOGIN_CANDIDATES=' + loginHints.map(c => `${c.name}@${c.domain}`).join(' | '));
  const expired = cookies.filter(c => c.expires && c.expires < Date.now() / 1000);
  console.log('EXPIRED_NOW=' + expired.length);

  await browser.disconnect();
  process.exit(0);
})().catch(e => { console.error('ERR', e.message); process.exit(1); });
