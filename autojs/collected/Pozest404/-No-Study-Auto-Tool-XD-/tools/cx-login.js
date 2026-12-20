/* 学习通：二维码登录 + 浏览器 RPC 控制
 * 状态文件 tools/.cx-state.json，命令文件 tools/.cx-cmd.json，回执 tools/.cx-cmd-result.json
 */
const { chromium } = require('playwright-core');
const path = require('path'), fs = require('fs');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const PROFILE = path.join(__dirname, '..', '.cxprofile');
const QR = path.join(__dirname, '.cx-qrcode.png');
const STATE = path.join(__dirname, '.cx-state.json');
const CMD = path.join(__dirname, '.cx-cmd.json');
const RES = path.join(__dirname, '.cx-cmd-result.json');
const LOG = path.join(__dirname, '.cx.log');
const COURSE = 'https://mooc2-ans.chaoxing.com/mooc2-ans/mycourse/stu?courseid=266786713&clazzid=153870149&cpi=563612200&enc=98c0ad35f49c882eeec4050d2d13a771&t=1796887786237&pageHeader=8&v=0&hideHead=0';
const LOGIN = 'https://passport2.chaoxing.com/login?fid=2080&refer=' + encodeURIComponent(COURSE);

const say = (m) => { const s = new Date().toLocaleTimeString('zh-CN', { hour12: false }) + ' ' + m; fs.appendFileSync(LOG, s + '\n'); };
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
const setState = (o) => fs.writeFileSync(STATE, JSON.stringify(o, null, 1));

(async () => {
  fs.writeFileSync(LOG, '');
  const ctx = await chromium.launchPersistentContext(PROFILE, {
    executablePath: exe, headless: true,
    viewport: { width: 1366, height: 900 }, locale: 'zh-CN',
    userAgent: 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36',
    args: ['--no-sandbox', '--disable-blink-features=AutomationControlled']
  });
  await ctx.addInitScript(() => { try { Object.defineProperty(navigator, 'webdriver', { get: () => false }); } catch (e) {} });
  const pg = ctx.pages()[0] || await ctx.newPage();
  await pg.goto(LOGIN, { waitUntil: 'domcontentloaded', timeout: 45000 });
  await pg.waitForTimeout(2500);

  async function grabQr() {
    const el = await pg.$('#quickCode');
    if (el) {
      const box = await el.boundingBox();
      if (box && box.width > 60) { await el.screenshot({ path: QR }); return true; }
    }
    // 兜底：直接从 img 的 src 拉图
    const src = await pg.evaluate(() => { const i = document.querySelector('#quickCode'); return i && i.src ? i.src : ''; });
    if (src) {
      const r = await ctx.request.get(src, { timeout: 15000 });
      if (r.ok()) { fs.writeFileSync(QR, await r.body()); return true; }
    }
    return false;
  }

  const ok = await grabQr();
  const uuid = await pg.evaluate(() => { const i = document.querySelector('#quickCode'); return i && i.src ? (i.src.match(/uuid=([^&]+)/) || [])[1] : ''; });
  say('二维码: ' + (ok ? 'ok' : 'fail') + ' uuid=' + uuid);
  setState({ step: ok ? 'waiting_scan' : 'qr_fail', uuid, at: Date.now(), url: pg.url() });

  // 等登录：页面自己轮询，URL 离开 passport2 即成功
  const t0 = Date.now();
  let logged = false, lastQr = Date.now(), scanHint = false;
  while (Date.now() - t0 < 15 * 60 * 1000) {
    await sleep(2000);
    const u = pg.url();
    if (!/passport\d*\.chaoxing\.com/.test(u)) { logged = true; break; }
    // 页面提示「已扫码」时记一笔
    try {
      const tip = await pg.evaluate(() => {
        const t = document.querySelector('#QRCodeTip, .qr-tip, #quickCodeTip');
        return t ? (t.textContent || '').trim() : '';
      });
      if (tip && !scanHint) { scanHint = true; say('页面提示: ' + tip); }
    } catch (e) {}
    if (Date.now() - lastQr > 115000) {
      lastQr = Date.now();
      try {
        await pg.reload({ waitUntil: 'domcontentloaded' });
        await pg.waitForTimeout(2500);
        const ok2 = await grabQr();
        say('二维码过期重截: ' + (ok2 ? 'ok' : 'fail'));
        setState({ step: 'waiting_scan', refreshed: true, at: Date.now(), url: pg.url() });
      } catch (e) { say('重截失败 ' + e.message); }
    }
  }

  if (!logged) {
    say('LOGIN_TIMEOUT');
    setState({ step: 'timeout', url: pg.url(), at: Date.now() });
    await ctx.close();
    return;
  }

  say('LOGIN_OK ' + pg.url());
  setState({ step: 'logged_in', url: pg.url(), at: Date.now() });

  // 进课程页
  await pg.goto(COURSE, { waitUntil: 'domcontentloaded', timeout: 45000 }).catch((e) => say('goto course: ' + e.message));
  await pg.waitForTimeout(5000);
  const info = await pg.evaluate(() => ({
    title: document.title, url: location.href,
    text: (document.body ? document.body.innerText : '').replace(/\s+/g, ' ').slice(0, 300),
    frames: [...document.querySelectorAll('iframe')].map((f) => ({ id: f.id, name: f.name, src: (f.src || '').slice(0, 100), w: f.clientWidth, h: f.clientHeight }))
  })).catch((e) => ({ err: e.message }));
  say('课程页 ' + JSON.stringify(info));
  setState({ step: 'on_course', info, at: Date.now() });
  await pg.screenshot({ path: path.join(__dirname, '.cx-course.png') });

  // ---- RPC：轮询命令文件 ----
  let last = 0;
  while (true) {
    await sleep(800);
    let st;
    try { st = fs.statSync(CMD).mtimeMs; } catch (e) { continue; }
    if (st === last) continue;
    last = st;
    let c = {};
    try { c = JSON.parse(fs.readFileSync(CMD, 'utf8')); } catch (e) { continue; }
    let out = { ok: true };
    try {
      if (c.cmd === 'goto') { await pg.goto(c.url, { waitUntil: 'domcontentloaded', timeout: 60000 }); out.url = pg.url(); }
      else if (c.cmd === 'frames') { out.frames = pg.frames().map((f) => f.url()); }
      else if (c.cmd === 'eval') { out.val = await pg.evaluate(c.code); }
      else if (c.cmd === 'evalIn') { const f = pg.frames().find((x) => x.url().includes(c.frame)); if (!f) throw new Error('frame not found'); out.val = await f.evaluate(c.code); }
      else if (c.cmd === 'inject') {
        const p = c.path || path.join(__dirname, '..', 'study-auto.user.js');
        const targets = c.all ? pg.frames() : [pg.mainFrame()];
        out.done = [];
        for (const f of targets) { try { await f.addScriptTag({ path: p }); out.done.push(f.url().slice(0, 60)); } catch (e) { out.done.push('skip:' + e.message.slice(0, 40)); } }
      }
      else if (c.cmd === 'shot') { await pg.screenshot({ path: c.path, fullPage: !!c.full }); out.path = c.path; }
      else if (c.cmd === 'wait') { await pg.waitForTimeout(c.ms || 2000); }
      else if (c.cmd === 'key') { await pg.keyboard.press(c.key); }
      else if (c.cmd === 'click') { await pg.click(c.sel, { timeout: c.timeout || 8000 }); }
      else if (c.cmd === 'text') { out.val = await pg.evaluate(() => (document.body ? document.body.innerText : '')); }
      else if (c.cmd === 'quit') { out.ok = true; fs.writeFileSync(RES, JSON.stringify(out)); await ctx.close(); process.exit(0); }
      else out = { ok: false, err: 'unknown cmd ' + c.cmd };
    } catch (e) { out = { ok: false, err: (e && e.message) || String(e) }; }
    fs.writeFileSync(RES, JSON.stringify(out));
    say('CMD ' + c.cmd + ' → ' + JSON.stringify(out).slice(0, 200));
  }
})();
