// v3.0 回归：1) 题目晚渲染 / 后填通道，能不能自动作答；2) 自动巡航能不能自己翻页把活干完
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8811;

const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

function startServer() {
  return new Promise((resolve) => {
    const s = http.createServer((req, res) => {
      const p = req.url.split('?')[0];
      const f = p === '/study-auto.user.js'
        ? path.join(ROOT, 'study-auto.user.js')
        : path.join(__dirname, p === '/' ? 'cruise.html' : p.replace(/^\//, ''));
      if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
      res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
      res.end(fs.readFileSync(f));
    });
    s.listen(PORT, '127.0.0.1', () => resolve(s));
  });
}

// 统一的 mock：拦 fake.local，按题目里的关键词给答案
// 注意：addInitScript 只序列化函数本体，闭包会丢，所以配置必须当参数传进去
function pageInit(c) {
  try {
    if (!sessionStorage.getItem('__seeded')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__seeded', '1');
    }
    var vis = JSON.parse(sessionStorage.getItem('__vis') || '[]');
    vis.push(location.pathname + location.search);
    sessionStorage.setItem('__vis', JSON.stringify(vis));
    // 每一页答没答上，当场记下来（页面一换就查不到了）
    setInterval(function () {
      var r = document.querySelector('input[type="radio"]:checked');
      if (!r) return;
      var m = JSON.parse(sessionStorage.getItem('__ans') || '{}');
      m[location.search || '/'] = r.value;
      sessionStorage.setItem('__ans', JSON.stringify(m));
    }, 500);
  } catch (e) {}
  var rf = window.fetch;
  window.fetch = function (u, o) {
    if (String(u).includes('fake.local')) {
      var calls = JSON.parse(sessionStorage.getItem('__calls') || '[]');
      var body = {};
      try { body = JSON.parse((o && o.body) || '{}'); } catch (e) {}
      var prompt = (body.messages && body.messages[1] && body.messages[1].content) || '';
      calls.push(prompt.slice(0, 60));
      sessionStorage.setItem('__calls', JSON.stringify(calls));
      var ans = 'A';
      if (/握手/.test(prompt)) ans = 'C';        // TCP 三次握手
      if (/时间片/.test(prompt)) ans = 'A';      // 抢占式调度
      return Promise.resolve(new Response(JSON.stringify({
        choices: [{ message: { content: JSON.stringify({ answer: [ans], reason: 'mock' }) } }]
      }), { status: 200 }));
    }
    return rf.apply(this, arguments);
  };
}

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  const server = await startServer();
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });

  /* ---------- 场景 1：题目 8 秒后才出现，全程不点任何按钮 ---------- */
  {
    const page = await b.newPage({ viewport: { width: 1100, height: 900 } });
    const errs = [];
    page.on('pageerror', e => errs.push(e.message));
    await page.addInitScript(pageInit, {
      pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
      quizAuto: true, videoAutoPlay: false, videoNext: false, autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, riskPace: false, riskReqGap: 0
    });
    await page.goto(`http://127.0.0.1:${PORT}/late.html`, { waitUntil: 'load' });
    await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
    await page.waitForTimeout(3000);
    const early = await page.evaluate(() => !!document.querySelector('#q1 input:checked'));
    ok('3 秒时确实还没题（前置条件成立）', early === false, early);

    let picked = null;
    for (let i = 0; i < 12; i++) {
      await page.waitForTimeout(1500);
      picked = await page.evaluate(() => {
        const r = document.querySelector('#q1 input:checked');
        return r ? r.value : null;
      });
      if (picked) break;
    }
    ok('晚渲染的题目被自动作答（C）', picked === 'C', picked);

    const log = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
    ok('日志写明自动开始作答', /自动开始作答|检测到 1 道题/.test(log), log.split('\n').slice(-6).join(' / '));
    ok('场景 1 无 JS 报错', errs.length === 0, errs.join('|'));
    await page.close();
  }

  /* ---------- 场景 2：没配通道时，说清楚差在哪（不静默） ---------- */
  {
    const page = await b.newPage({ viewport: { width: 1100, height: 900 } });
    await page.addInitScript(pageInit, {
      pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: '', model: '', enabled: true }],
      quizAuto: true, videoAutoPlay: false, videoNext: false, autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, riskPace: false, riskReqGap: 0
    });
    await page.goto(`http://127.0.0.1:${PORT}/work.html?t=9`, { waitUntil: 'load' });
    await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
    await page.waitForTimeout(6000);
    const log = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
    ok('通道不可用时报出缺什么', /缺模型 ID|缺 Key|缺 Base/.test(log), log.split('\n').filter(l => /通道|缺/.test(l)).join(' / '));
    await page.close();
  }

  /* ---------- 场景 3：自动巡航，从目录页自己翻三个作业页 ---------- */
  {
    const ctx = await b.newContext({ viewport: { width: 1200, height: 900 } });
    const page = await ctx.newPage();
    const errs = [];
    page.on('pageerror', e => errs.push(e.message));
    await page.addInitScript(pageInit, {
      pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
      quizAuto: true, videoAutoPlay: false, videoNext: false,
      autopilot: true, autoIdle: 5000, autoMaxPages: 10, autoHome: '',
      chapterSkip: false, pane: 'auto', riskPace: false, riskReqGap: 0
    });
    await page.goto(`http://127.0.0.1:${PORT}/cruise.html`, { waitUntil: 'load' });
    await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });

    // 等它自己跑完（3 个作业页 × 答题 + 换页）
    let st = null;
    for (let i = 0; i < 60; i++) {
      await page.waitForTimeout(2000);
      st = await page.evaluate(() => {
        const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}');
        return {
          pages: cfg.autoPages || 0,
          on: !!cfg.autopilot,
          plan: (cfg.autoPlan || []).length,
          done: Object.keys(cfg.autoDone || {}).length,
          vis: JSON.parse(sessionStorage.getItem('__vis') || '[]'),
          calls: JSON.parse(sessionStorage.getItem('__calls') || '[]').length,
          ans: JSON.parse(sessionStorage.getItem('__ans') || '{}'),
          href: location.pathname + location.search
        };
      });
      if (!st.on && st.pages >= 3) break;
    }

    const uniq = Array.from(new Set(st.vis));
    const workPages = uniq.filter(u => u.startsWith('/work.html'));
    ok('巡航自己翻了页', st.pages >= 3, st);
    ok('三个作业页都被访问过', workPages.length >= 3, workPages);
    ok('每个作业页都真的问了模型', st.calls >= 3, st.calls);
    ok('三个作业页都答上了', Object.keys(st.ans).length >= 3, st.ans);
    const cruiseLog = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
    ok('任务完成后巡航自动收手', st.on === false,
      { on: st.on, pages: st.pages, tail: cruiseLog.split('\n').slice(-14) });
    ok('场景 3 无 JS 报错', errs.length === 0, errs.join('|'));
    await ctx.close();
  }

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : '  → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
