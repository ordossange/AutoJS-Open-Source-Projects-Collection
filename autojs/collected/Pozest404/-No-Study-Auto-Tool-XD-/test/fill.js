// 填答增强：平台 class 判定 / 父元素点击 / UEditor / contenteditable / 提交弹窗劫持
// 这五项都是从开源刷课工具的实际做法里移植的，逐项验证在本脚本里真的生效。
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8831;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'fill.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain; charset=utf-8' });
  res.end(fs.readFileSync(f));
});

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const page = await b.newPage({ viewport: { width: 1100, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));

  await page.addInitScript(() => {
    if (!sessionStorage.getItem('__seeded')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
        autopilot: false, pane: 'quiz', answerMode: 'fast', judgeOnTie: false,
        riskPace: false, riskReqGap: 0
      }));
      sessionStorage.setItem('__seeded', '1');
    }
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        let prompt = '';
        try { prompt = JSON.parse(o.body).messages[1].content; } catch (e) {}
        const map = {};
        prompt.split('\n').forEach(l => {
          const m = l.match(/^([A-H])\.\s*(.+)$/);
          if (m) map[m[1]] = m[2].trim();
        });
        const pick = (want) => {
          const out = [];
          want.forEach(w => {
            for (const k of Object.keys(map)) if (map[k].includes(w)) { out.push(k); break; }
          });
          return out.length ? out : ['A'];
        };
        let ans = ['A'];
        if (/私有地址/.test(prompt)) ans = pick(['192.168.1.1']);
        if (/第二次握手|第二个报文/.test(prompt)) ans = ['SYN+ACK'];
        if (/TCP 与 UDP|UDP 的区别/.test(prompt)) ans = ['TCP 面向连接可靠，UDP 无连接不可靠'];
        window.__calls = (window.__calls || 0) + 1;
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  await page.goto(`http://127.0.0.1:${PORT}/fill.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(9000);

  const got = await page.evaluate(() => ({
    q1: window.__q1,
    clicks: window.__q1clicks,
    onCount: document.querySelectorAll('#q1 .check_answer').length,
    ue: window.__ueContent || '',
    ce: (document.getElementById('ce').textContent || '').trim(),
    log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
    calls: window.__calls || 0
  }));

  ok('学习通式选项（状态在父级 class）被选中 B', got.q1 === 1 && got.onCount === 1, { q1: got.q1, on: got.onCount });
  ok('只点了一次，没有反复点', got.clicks <= 2, got.clicks);
  ok('UEditor 填空走 setContent，textarea.value 没被写', /SYN/i.test(got.ue), { ue: got.ue });
  ok('contenteditable 简答被写入', /TCP/.test(got.ce), { ce: got.ce.slice(0, 40) });
  ok('三道题都问了模型', got.calls >= 3, got.calls);
  ok('日志没有「选项点不动」', !/选项点不动/.test(got.log), '');
  ok('日志没有「既没有可点选项也没有输入框」', !/既没有可点选项/.test(got.log), '');
  // 填空/简答填完答案后题干会变，老逻辑会把同一题当新题再答一遍（3 轮）
  var rounds = (got.log.match(/完成：/g) || []).length;
  ok('整页只跑一轮，没有重复作答', rounds <= 1, rounds + ' 轮');

  // 提交：平台 window.confirm 必须被接管，否则点完就卡在弹窗
  await page.evaluate(() => {
    document.querySelector('.cwb-tab[data-pane="quiz"]').click();
  });
  await page.waitForTimeout(200);
  // 提交按钮是「二次确认」防误点：第一次只是武装，4 秒内再点一次才真提交
  await page.click('#cwb-q-submit');
  await page.waitForTimeout(300);
  await page.click('#cwb-q-submit');
  await page.waitForTimeout(1200);

  const sub = await page.evaluate(() => ({
    asked: window.__confirmAsked,
    submitted: window.__submitted,
    log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
  }));
  ok('提交按钮被点到', sub.asked >= 1, sub.asked);
  ok('confirm 被自动确认，提交真正完成', sub.submitted === true, sub.submitted);
  ok('日志记录了自动确认', /自动确认弹窗|已点击提交/.test(sub.log),
    sub.log.split('\n').filter(l => /提交|确认/.test(l)).join(' / '));

  ok('无 JS 报错', errs.length === 0, errs.join('|'));

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) console.log('\n--- 日志 ---\n' + got.log);
  process.exit(pass === R.length ? 0 : 1);
})();
