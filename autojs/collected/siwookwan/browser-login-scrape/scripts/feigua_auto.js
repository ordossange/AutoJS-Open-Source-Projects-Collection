// 免手动登录抓取 - 完整闭环（不弹窗）
// 用法: node feigua_auto.js "关键词" [排序字段=点赞]
// 连接用户已开的「调试Chrome」优先；未开则 headless 注入 Cookie 回退；抓取后自动出 xlsx/csv。
// 依赖: node + playwright-core（npm i playwright-core）；python3 + openpyxl（pip install openpyxl）
const { chromium } = require('playwright-core');
const fs = require('fs');
const http = require('http');
const path = require('path');
const { spawn } = require('child_process');

const CDP_PORT = Number(process.env.CDP_PORT || 9222);
const WORK_DIR = process.env.WORK_DIR || process.cwd();
const COOKIE_FILE = process.env.COOKIE_FILE || path.join(WORK_DIR, 'cookies.json');

const KEYWORD = process.argv[2] || '示例关键词';
const SORT_FIELD = process.argv[3] || '点赞';
const OUT_JSON = path.join(WORK_DIR, `videos_${KEYWORD}.json`);

// —— 平台专属配置（换平台改这里）——
const PLATFORM_HOME = 'https://dy.feigua.cn/';
const SCOPE_URL = kw => `https://dy.feigua.cn/app/#/video/library/all?keyword=${encodeURIComponent(kw)}&keywordType=0&mSearchType=2`;
const LOGGED_OUT_RE = /登录|注册/;
const LOGGED_IN_RE = /退出|工作台/;
const TIME_RANGE_BTN = 'button:has-text("近30天")';
const ROW_SELECTOR = '.list-row';
const COL_SELECTOR = '.col-item';
const COLS = ['视频内容', '达人', '传播指数', '点赞', '评论', '分享', '收藏', '发布时间'];
const NEXT_BTN = '.el-pagination .btn-next';
const MAX_PAGES = 100;

async function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

function getWsEndpoint() {
  return new Promise((resolve, reject) => {
    const req = http.get(`http://127.0.0.1:${CDP_PORT}/json/version`, res => {
      let d = ''; res.on('data', c => d += c);
      res.on('end', () => { try { resolve(JSON.parse(d).webSocketDebuggerUrl); } catch (e) { reject(e); } });
    });
    req.on('error', reject);
    req.setTimeout(2000, () => req.destroy(new Error('timeout')));
  });
}

function buildCookies() {
  const raw = JSON.parse(fs.readFileSync(COOKIE_FILE, 'utf8'));
  return raw.cookies.map(c => {
    const o = { name: c.name, value: c.value, domain: c.domain, path: c.path || '/', secure: !!c.secure, httpOnly: !!c.httpOnly };
    if (c.expires && c.expires > 0) o.expires = c.expires;
    return o;
  });
}

async function ensureLogin(page) {
  await page.goto(PLATFORM_HOME, { waitUntil: 'domcontentloaded' });
  await sleep(2500);
  const text = await page.evaluate(() => document.body ? document.body.innerText : '');
  const loggedOut = LOGGED_OUT_RE.test(text) && !LOGGED_IN_RE.test(text);
  if (loggedOut) {
    await page.screenshot({ path: path.join(WORK_DIR, 'auto_login_failed.png') });
    throw new Error('Cookie 失效，需要在「调试Chrome」里重新登录该平台');
  }
  console.log('LOGIN_OK');
}

async function scrape(page, keyword) {
  await page.goto(SCOPE_URL(keyword), { waitUntil: 'networkidle', timeout: 60000 });
  await sleep(3000);
  await page.click(TIME_RANGE_BTN, { timeout: 8000 }).catch(() => {});
  await sleep(4000);

  const seen = new Set();
  const data = [];

  const scrapeNow = () => page.$$eval(ROW_SELECTOR, (els, COLS, COL_SELECTOR) => els.map(el => {
    const cells = Array.from(el.querySelectorAll(COL_SELECTOR)).map(c => (c.innerText || '').replace(/\s+/g, ' ').trim());
    const linkEl = el.querySelector('a[href]');
    const r = {};
    COLS.forEach((col, i) => r[col] = cells[i] !== undefined ? cells[i] : '');
    r['__link'] = linkEl ? linkEl.href : '';
    return r;
  }), COLS, COL_SELECTOR);

  for (let p = 1; p <= MAX_PAGES; p++) {
    const rows = await scrapeNow();
    let added = 0;
    for (const r of rows) {
      const k = (r['视频内容'] || '') + (r['达人'] || '') + (r['发布时间'] || '');
      if (k.trim() && !seen.has(k)) { seen.add(k); data.push(r); added++; }
    }
    console.log(`page${p} rows=${rows.length} added=${added} total=${data.length}`);

    const nextDisabled = await page.evaluate(sel => {
      const btn = document.querySelector(sel);
      return !btn || btn.disabled || btn.classList.contains('is-disabled');
    }, NEXT_BTN);
    if (nextDisabled) { console.log('NO_MORE_PAGES'); break; }

    await page.click(NEXT_BTN, { timeout: 8000 }).catch(async () => {
      await page.evaluate(sel => { const b = document.querySelector(sel); if (b) b.click(); }, NEXT_BTN);
    });
    await sleep(3200);
  }

  const parsed = data.map(r => {
    const content = r['视频内容'] || '';
    const dur = (content.match(/视频时长：([^\s]+)/) || [, ''])[1];
    const title = content.replace(/视频时长：[^\s]+/, '').trim();
    const daRen = r['达人'] || '';
    const fans = (daRen.match(/粉丝数：([\d.]+w?)/) || [, ''])[1];
    const author = daRen.replace(/粉丝数：[\d.]+w?/, '').trim();
    return {
      视频标题: title, 视频时长: dur, 达人: author, 粉丝数: fans,
      传播指数: r['传播指数'], 点赞: r['点赞'], 评论: r['评论'], 分享: r['分享'], 收藏: r['收藏'],
      发布时间: r['发布时间'], 链接: r['__link']
    };
  });

  fs.writeFileSync(OUT_JSON, JSON.stringify(parsed, null, 2));
  console.log('TOTAL', parsed.length, '->', OUT_JSON);
}

function runPythonTable() {
  return new Promise((resolve, reject) => {
    const py = process.env.CODEBUDDY_PYTHON || process.env.WORKBUDDY_PYTHON || 'python3';
    const tableScript = path.join(__dirname, 'make_table_sorted.py');
    const prefix = path.join(WORK_DIR, `videos_${KEYWORD}`);
    const proc = spawn(py, [tableScript, OUT_JSON, prefix, SORT_FIELD], { cwd: WORK_DIR });
    let out = '', err = '';
    proc.stdout.on('data', d => out += d.toString());
    proc.stderr.on('data', d => err += d.toString());
    proc.on('close', code => {
      console.log('TABLE_EXIT=' + code);
      if (code !== 0) reject(new Error(err || 'python failed'));
      else resolve(out);
    });
  });
}

(async () => {
  console.log('KEYWORD=' + KEYWORD);
  let browser = null, context = null, page = null, connected = false, ownBrowser = false;
  let ws = null;
  try { ws = await getWsEndpoint(); } catch (e) { ws = null; }

  if (ws) {
    try {
      console.log('MODE=connect_cdp');
      browser = await chromium.connectOverCDP(ws);
      context = browser.contexts()[0];
      page = await context.newPage();
      await ensureLogin(page);
      connected = true;
    } catch (e) {
      console.log('CONNECT_FAILED', e.message);
      if (browser) { try { await browser.close(); } catch (_) {} }
      browser = null; context = null; page = null; connected = false;
    }
  }

  if (!connected) {
    console.log('MODE=headless_fallback');
    ownBrowser = true;
    context = await chromium.launchPersistentContext(path.join(WORK_DIR, 'auto_profile'), { channel: 'chrome', headless: true });
    await context.addCookies(buildCookies());
    page = await context.newPage();
    await ensureLogin(page);
  }

  await scrape(page, KEYWORD);
  await page.close();
  if (ownBrowser && context) await context.close();

  await runPythonTable();
  console.log('DONE');
  process.exit(0);
})().catch(e => { console.error('FATAL', e.message); process.exit(1); });
