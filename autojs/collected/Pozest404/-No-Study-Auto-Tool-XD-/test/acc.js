// 正确率测试：多次采样投票能不能把「单次会答错」的模型救回来
// mock 模型：每题固定有 1 次采样故意答错（其余答对）——单次采样必错的那部分题，
// 靠 3 票多数应该能纠正；同时验证选项乱序确实生效。
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8821;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'acc.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

function pageInit(c) {
  // 正确答案（按选项内容写，不按字母——脚本会打乱顺序）
  const WANT = {
    '私有地址': ['192.168.1.1'],
    '第二次握手': ['SYN+ACK'],
    '404': ['资源未找到'],
    '二分查找': ['O(log n)'],
    '传输层协议': ['TCP', 'UDP'],
    '进程是资源分配': ['正确'],
    '暗反应': ['叶绿体基质'],
    '主键可以为 NULL': ['错误']
  };
  if (!sessionStorage.getItem('__seeded')) {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
    sessionStorage.setItem('__seeded', '1');
  }
  const rf = window.fetch;
  window.fetch = function (u, o) {
    if (!String(u).includes('fake.local')) return rf.apply(this, arguments);
    let prompt = '';
    try { prompt = JSON.parse(o.body).messages[1].content; } catch (e) {}
    const map = {};
    prompt.split('\n').forEach(l => {
      const m = l.match(/^([A-H])\.\s*(.+)$/);
      if (m) map[m[1]] = m[2].trim();
    });
    const letters = Object.keys(map).sort();
    const stem = (prompt.match(/题目：\s*\n(.+)/) || [0, prompt.slice(0, 40)])[1].trim();
    const cn = Number(sessionStorage.getItem('__callsN') || 0) + 1;
    sessionStorage.setItem('__callsN', String(cn));
    const key = 'n:' + stem.slice(0, 24);
    const nth = Number(sessionStorage.getItem(key) || 0) + 1;
    sessionStorage.setItem(key, String(nth));

    // 记录这一题见过的选项顺序（验证乱序投票真的在换顺序）
    const ordKey = 'ord:' + stem.slice(0, 24);
    const ords = JSON.parse(sessionStorage.getItem(ordKey) || '[]');
    const sig = letters.map(k => map[k].slice(0, 8)).join('>');
    if (!ords.includes(sig)) { ords.push(sig); sessionStorage.setItem(ordKey, JSON.stringify(ords)); }

    // 期望的选项文本
    let want = null;
    for (const k of Object.keys(WANT)) if (prompt.indexOf(k) >= 0) { want = WANT[k]; break; }
    if (!want) want = [map[letters[0]] || ''];

    let good = [];
    want.forEach(w => {
      for (const k of letters) if (map[k].includes(w)) { good.push(k); break; }
    });
    if (!good.length) good = [letters[0]];

    // 每题固定第 N 次采样答错，N = 题干长度 % 3 + 1
    let h = 0;
    for (let i = 0; i < stem.length; i++) h = (h * 31 + stem.charCodeAt(i)) % 997;
    const wrongAt = (h % 3) + 1;
    let ans = good;
    if (nth === wrongAt) {
      const bad = letters.filter(k => !good.includes(k));
      ans = bad.length ? [bad[0]] : good;
    }

    // 输出格式故意不统一：验证解析器能吃纯文本 / 代码块 / 判断题口语
    let content;
    if (nth === 2 && /判断/.test(prompt)) {
      content = '答案：' + (String(map[ans[0]] || '').indexOf('正确') >= 0 ? '正确' : '错误');
    } else if (nth === 3) {
      content = '```json\n' + JSON.stringify({ answer: ans, reason: 'mock' }) + '\n```';
    } else {
      content = JSON.stringify({ answer: ans, reason: 'mock' });
    }
    return Promise.resolve(new Response(JSON.stringify({
      choices: [{ message: { content: content } }]
    }), { status: 200 }));
  };
}

const EXPECT = { q1: 'B', q2: 'B', q3: 'C', q4: 'B', q5: 'AB', q6: 'A', q7: 'C', q8: 'B' };
const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

async function run(browser, mode) {
  const ctx = await browser.newContext({ viewport: { width: 1100, height: 950 } });
  const page = await ctx.newPage();
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));
  await page.addInitScript(pageInit, {
    pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
    quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
    autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0,
    // 这个用例测的是「多票采样能不能纠错」，属于 full 模式的算法能力；
    // v3.10 起 pass 模式按题型只给 1 票，要验证投票能力必须显式切 full
    goalMode: 'full', crossCheck: false,
    answerMode: mode, voteShuffle: true, crossModel: false, judgeOnTie: true
  });
  await page.goto(`http://127.0.0.1:${PORT}/acc.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });

  // 等 8 题都有选择
  for (let i = 0; i < 60; i++) {
    const n = await page.evaluate(() => Object.keys(window.__sel || {}).length);
    if (n >= 8) break;
    await page.waitForTimeout(500);
  }
  const callsBeforeSelfTest = await page.evaluate(() => Number(sessionStorage.getItem('__callsN') || 0));

  // 准确率自检按钮：走一遍内置题库，日志里必须给出百分比
  let selfLog = '';
  if (mode === 'balanced') {
    await page.evaluate(() => {
      const t = document.querySelector('.cwb-tab[data-pane="quiz"]');
      if (t) t.click();
    });
    await page.click('#cwb-q-acc');
    for (let i = 0; i < 60; i++) {
      selfLog = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
      if (/准确率 \d+\/10/.test(selfLog)) break;
      await page.waitForTimeout(500);
    }
  }

  const got = await page.evaluate(() => ({
    sel: window.__sel,
    calls: Number(sessionStorage.getItem('__callsN') || 0),
    log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
    orders: Object.keys(sessionStorage).filter(k => k.indexOf('ord:') === 0)
      .map(k => JSON.parse(sessionStorage.getItem(k)).length)
  }));
  await ctx.close();
  return { got, errs, selfLog, callsBeforeSelfTest };
}

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });

  const fast = await run(b, 'fast');
  const bal = await run(b, 'balanced');

  const score = (sel) => Object.keys(EXPECT).filter(k => (sel[k] || '') === EXPECT[k]).length;

  const sFast = score(fast.got.sel);
  const sBal = score(bal.got.sel);
  console.log('fast   :', sFast, '/8', JSON.stringify(fast.got.sel));
  console.log('balanced:', sBal, '/8', JSON.stringify(bal.got.sel));

  ok('单次采样（快速模式）会被 mock 带错几题', sFast < 8, sFast);
  ok('3 票投票把答错的题救回来', sBal === 8, { fast: sFast, balanced: sBal, sel: bal.got.sel });
  ok('及格线：正确率 ≥ 60%', sBal / 8 >= 0.6, sBal / 8);
  ok('选项顺序确实被打乱过（乱序投票生效）',
    bal.got.orders.length > 0 && bal.got.orders.filter(n => n >= 2).length >= 6,
    bal.got.orders);
  ok('均衡模式每题请求数 ≈ 3 次', bal.callsBeforeSelfTest >= 24 && bal.callsBeforeSelfTest <= 40,
    bal.callsBeforeSelfTest);
  ok('答案解析兼容纯文本 / 代码块 / 判断口语',
    /✓/.test(bal.got.log) || !/✗/.test(bal.got.log), bal.got.log.split('\n').slice(-3).join(' | '));
  ok('准确率自检按钮给出百分比结论', /准确率 \d+\/10 = \d+%/.test(bal.selfLog),
    (bal.selfLog.split('\n').filter(l => /准确率/.test(l)).join(' / ') || '（没输出）').slice(0, 160));
  ok('balanced 无 JS 报错', bal.errs.length === 0, bal.errs.join('|'));
  ok('fast 无 JS 报错', fast.errs.length === 0, fast.errs.join('|'));

  await b.close();
  server.close();

  console.log('\n=== 正确率测试结果 ===');
  R.forEach(r => console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))));
  const pass = R.filter(r => r.c).length;
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
