// 选项点击覆盖：纯 div 选项 / 隐藏 input / 受控组件 / 多选
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8817;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'options.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

function pageInit(c) {
  if (!sessionStorage.getItem('__seeded')) {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
    sessionStorage.setItem('__seeded', '1');
  }
  const rf = window.fetch;
  window.fetch = function (u, o) {
    if (String(u).includes('fake.local')) {
      let prompt = '';
      try { prompt = JSON.parse(o.body).messages[1].content; } catch (e) {}
      // 按「选项内容」作答，不按字母位置——脚本会打乱选项顺序，写死字母会答错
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
      if (/第二次握手/.test(prompt)) ans = pick(['SYN+ACK']);
      if (/404/.test(prompt)) ans = pick(['资源未找到']);
      if (/传输层协议/.test(prompt)) ans = pick(['TCP', 'UDP']);
      const n = Number(sessionStorage.getItem('__callsN') || 0) + 1;
      sessionStorage.setItem('__callsN', String(n));
      window.__calls = n;
      return Promise.resolve(new Response(JSON.stringify({
        choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) } }]
      }), { status: 200 }));
    }
    return rf.apply(this, arguments);
  };
}

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const page = await b.newPage({ viewport: { width: 1100, height: 950 } });
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));

  await page.addInitScript(pageInit, {
    pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
    quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
    autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0
  });

  await page.goto(`http://127.0.0.1:${PORT}/options.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(9000);

  const got = await page.evaluate(() => ({
    sel: window.__sel,
    q2: (document.querySelector('#q2 input:checked') || {}).value || null,
    q3: (document.querySelector('#q3 input:checked') || {}).value || null,
    q1on: document.querySelectorAll('#q1 .answerBg.on').length,
    calls: Number(sessionStorage.getItem('__callsN') || 0),
    log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
  }));

  ok('纯 div 选项（只认 mousedown）被选中 B', got.sel.q1 === 1, { q1: got.sel.q1, on: got.q1on });
  ok('隐藏 input + click 被拦 → 选中 B', got.sel.q2 === 'B' && got.q2 === 'B', { sel: got.sel.q2, dom: got.q2 });
  ok('受控组件（只认 change）→ 选中 C', got.sel.q3 === 'C' && got.q3 === 'C', { sel: got.sel.q3, dom: got.q3 });
  ok('多选 A+B 都勾上', Array.isArray(got.sel.q4) && got.sel.q4.join('') === 'AB', got.sel.q4);
  ok('四道题都问了模型（含多次采样投票）', got.calls >= 4, got.calls);
  ok('日志里没有「选项点不动」', !/选项点不动/.test(got.log), got.log.split('\n').filter(l => /勾选|点不动|没找到/.test(l)).join(' / '));
  ok('无 JS 报错', errs.length === 0, errs.join('|'));

  // 一键体检
  await page.click('#cwb-check');
  await page.waitForTimeout(400);
  const chk = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
  ok('体检报出题目与选项识别数', /体检/.test(chk) && /题目 4 道，选项识别/.test(chk),
    chk.split('\n').filter(l => /体检|题目|通道/.test(l)).join(' / '));

  // 清掉会话缓存后刷新：应该走本地题库，不再请求模型
  const callsBefore = got.calls;
  await page.evaluate(() => {
    const t = document.querySelector('.cwb-tab[data-pane="set"]');
    if (t) t.click();
  });
  await page.waitForTimeout(300);
  await page.click('#cwb-s-cache');
  await page.waitForTimeout(300);
  await page.reload({ waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(9000);

  const again = await page.evaluate(() => ({
    calls: Number(sessionStorage.getItem('__callsN') || 0),
    sel: window.__sel,
    log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
  }));
  ok('刷新后走本地题库，没再请求模型', again.calls === callsBefore, { before: callsBefore, after: again.calls });
  ok('题库命中后照样答对', again.sel.q1 === 1 && again.sel.q2 === 'B' && again.sel.q3 === 'C',
    again.sel);

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) {
    console.log('\n--- 日志 ---\n' + got.log);
  }
  process.exit(pass === R.length ? 0 : 1);
})();
