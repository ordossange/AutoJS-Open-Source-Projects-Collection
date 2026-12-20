/* 风控守则测试：自评分数、高倍速压回、平台信号、环境体检、强制休息
 * 跑：node test/risk.js
 */
const { chromium } = require('playwright-core');
const path = require('path'), fs = require('fs'), http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8831;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

let pass = 0, fail = 0;
function ok(name, cond, detail) {
  if (cond) { pass++; console.log('PASS ' + name); }
  else { fail++; console.log('FAIL ' + name + (detail !== undefined ? '  → ' + JSON.stringify(detail) : '')); }
}

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  // 模拟被风控拒收的进度上报
  if (p === '/api/progress/report') { res.writeHead(403, { 'Content-Type': 'application/json' }); res.end('{"code":403,"msg":"denied"}'); return; }
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'risk.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

server.listen(PORT, '127.0.0.1', async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const page = await b.newPage({ viewport: { width: 1180, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push(String(e.message || e)));

  await page.addInitScript((c) => {
    if (!sessionStorage.getItem('__seeded')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__seeded', '1');
    }
  }, {
    pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
    quizAuto: false, videoAutoPlay: true, videoRate: 8, videoMute: true, videoNext: false,
    autopilot: false, pane: 'risk',
    riskOn: true, riskBudget: 240, riskSession: 45, riskRest: 8,
    riskQuiet: false, riskRateCap: 1.5, riskHuman: true, riskAutoSlow: true
  });

  await page.goto(`http://127.0.0.1:${PORT}/risk.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForFunction(() => !!window.__cwbRisk, { timeout: 15000 });
  await page.waitForTimeout(1200);

  // ---- 1. 面板与自评 ----
  const hasTab = await page.evaluate(() => !!document.querySelector('.cwb-tab[data-pane="risk"]'));
  ok('侧栏有「风控」页签', hasTab);

  await page.evaluate(() => {
    const t = document.querySelector('.cwb-tab[data-pane="risk"]');
    if (t) t.click();
  });
  await page.waitForTimeout(600);

  const pane = await page.evaluate(() => ({
    num: (document.getElementById('cwb-risk-num') || {}).textContent,
    lv: (document.getElementById('cwb-risk-lv') || {}).textContent,
    rows: document.querySelectorAll('#cwb-risk-list .cwb-rk-row').length,
    items: Array.from(document.querySelectorAll('#cwb-risk-list .cwb-rk-item')).map(e => e.textContent),
    hasBudget: !!document.getElementById('cwb-rk-budget'),
    hasAudit: !!document.getElementById('cwb-rk-audit')
  }));
  ok('风险分是个数字', /^\d+$/.test(String(pane.num).trim()), pane.num);
  ok('指标行至少 8 行', pane.rows >= 8, pane.rows);
  ok('风险来源列出「倍速超线」', pane.items.some(t => /倍速 .* 超过安全线/.test(t)), pane.items);
  ok('有预算输入与环境体检按钮', pane.hasBudget && pane.hasAudit);

  // ---- 2. 高倍速：tick 后应被压回安全线 ----
  const before = await page.evaluate(() => ({
    score: window.__cwbRisk.score().score,
    rate: JSON.parse(localStorage.getItem('cwb_auto_v2:cfg')).videoRate
  }));
  ok('8× 倍速时风险分已过半（≥35）', before.score >= 35, before);
  ok('配置里倍速确实是 8', Number(before.rate) === 8, before.rate);

  const after = await page.evaluate(() => {
    window.__cwbRisk.tick();
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg'));
    return { rate: cfg.videoRate, score: window.__cwbRisk.score().score, paused: cfg.paused };
  });
  ok('tick 后倍速被压回安全线 1.5', Number(after.rate) === 1.5, after.rate);
  ok('压回后风险分下降', after.score < before.score, { before: before.score, after: after.score });

  // ---- 3. 平台信号识别 ----
  await page.evaluate(() => { window.__sig(true); });
  await page.waitForTimeout(300);
  const sig = await page.evaluate(() => {
    // 清掉 8 秒整页文本缓存，否则扫描读到的还是旧内容
    window.__cwbRisk.rescan();
    window.__cwbRisk.tick();
    return {
      n: window.__cwbRisk.state.signals.length,
      list: window.__cwbRisk.state.signals.map(x => x.m),
      score: window.__cwbRisk.score().score
    };
  });
  ok('识别出页面上的风控提示', sig.n >= 1, sig.list);
  ok('信号文案带原文片段', sig.list.some(m => /插件/.test(m)), sig.list);
  ok('有平台信号后风险分更高', sig.score > after.score, { after: after.score, now: sig.score });

  // ---- 3b. 网络层：进度上报连续被拒 ----
  const net = await page.evaluate(async () => {
    window.__report(3);
    await new Promise(r => setTimeout(r, 900));
    window.__cwbRisk.tick();
    return {
      hooked: !!window.__cwbRisk.state.hookOk,
      list: window.__cwbRisk.state.signals.map(x => x.m),
      n: window.__cwbRisk.state.signals.length
    };
  });
  ok('网络监听已挂载', net.hooked, net.hooked);
  ok('识别出进度上报被拒（HTTP 403）', net.list.some(m => /进度上报连续被拒/.test(m)), net.list);
  ok('信号里带状态码', net.list.some(m => /HTTP 403/.test(m)), net.list);

  // ---- 4. 环境体检 ----
  await page.click('#cwb-rk-audit');
  await page.waitForTimeout(800);
  const audit = await page.evaluate(() => {
    const log = (document.getElementById('cwb-auto-log') || {}).innerText || '';
    return { log, rows: (window.__cwbRisk.state.audit || []).length };
  });
  ok('体检列出 ≥9 项', audit.rows >= 9, audit.rows);
  ok('体检报告 webdriver 与 UA', /webdriver/.test(audit.log) && /User-Agent/.test(audit.log),
    audit.log.split('\n').filter(l => /webdriver|User-Agent/.test(l)).join(' / ').slice(0, 160));
  ok('体检有结论行', /体检(全部通过|有 \d+ 项异常)/.test(audit.log),
    audit.log.split('\n').filter(l => /体检/.test(l)).join(' / ').slice(0, 160));

  // ---- 5. 强制休息 ----
  await page.click('#cwb-rk-restnow');
  await page.waitForTimeout(600);
  const rest = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg'));
    return {
      paused: cfg.paused,
      restLeft: window.__cwbRisk.state.restUntil - Date.now(),
      log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
      text: (document.getElementById('cwb-risk-list') || {}).innerText || ''
    };
  });
  ok('立即休息后进入暂停', rest.paused === true, rest.paused);
  ok('休息时长约 15 分钟', rest.restLeft > 13 * 60000 && rest.restLeft <= 15 * 60000, rest.restLeft);
  ok('面板显示休息倒计时', /休息中/.test(rest.text), rest.text.slice(0, 120));

  // ---- 6. 交互计数钩子 ----
  const mm = await page.evaluate(async () => {
    const before = window.__cwbRisk.state.mm;
    for (let i = 0; i < 5; i++) {
      document.dispatchEvent(new MouseEvent('mousemove', { bubbles: true, clientX: 100 + i, clientY: 200 }));
    }
    await new Promise(r => setTimeout(r, 200));
    return { before, after: window.__cwbRisk.state.mm };
  });
  ok('鼠标移动被计数（拟人化判据的基础）', mm.after >= mm.before + 5, mm);

  // ---- 7. 重置今日时长 ----
  await page.evaluate(() => { window.__cwbRisk.state.restUntil = 0; });
  await page.click('#cwb-rk-reset');
  await page.waitForTimeout(400);
  const reset = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg'));
    return { used: cfg.riskUsed, log: (document.getElementById('cwb-auto-log') || {}).innerText || '' };
  });
  ok('重置今日时长归零', Number(reset.used) === 0, reset.used);

  ok('无 JS 报错', errs.length === 0, errs.join(' | '));

  console.log('\n' + pass + ' / ' + (pass + fail) + ' 通过');
  await b.close();
  server.close();
  process.exit(fail ? 1 : 0);
});
