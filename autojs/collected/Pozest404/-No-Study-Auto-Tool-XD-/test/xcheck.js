/* 守着 HANDOVER §10 #3：全卷校验按题干定位，不能按 collectQuestions 顺序当题号
 * 场景：DOM 顺序与平台题号错位，模型回传的 n=2 指向判断题，q 却指向第 1 题。
 * 旧实现按 n 改 → 判断题被误改；新实现按 q 改 → 只改第 1 题。
 */
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8837;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'xcheck.html' : p.replace(/^\//, ''));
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
    if (!String(u).includes('fake.local')) return rf.apply(this, arguments);
    let prompt = '';
    try { prompt = JSON.parse(o.body).messages.map(m => m.content).join('\n'); } catch (e) {}
    if (/同一份试卷已作答的记录/.test(prompt)) {
      sessionStorage.setItem('__xprompt', prompt);
      return Promise.resolve(new Response(JSON.stringify({
        choices: [{ message: { content: JSON.stringify({
          // q 指第 1 题（底色），n=2 故意指错题（判断题）
          fix: [{ q: '社会主义核心价值观的底色', n: 2, answer: ['B'] }], why: '错位测试'
        }) } }]
      }), { status: 200 }));
    }
    // 不自动答题：把开关关掉，本例只验证交叉校验的定位
    return Promise.resolve(new Response(JSON.stringify({
      choices: [{ message: { content: JSON.stringify({ answer: ['A'], conf: {}, reason: 'mock' }) } }]
    }), { status: 200 }));
  };
}

const CFG = {
  pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
  quizAuto: false, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
  autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, autoRetryMax: 1,
  crossCheck: true
};

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise((r) => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const page = await b.newPage({ viewport: { width: 1200, height: 950 } });
  const errs = [];
  page.on('pageerror', (e) => errs.push(e.message));
  await page.addInitScript(pageInit, CFG);
  await page.goto(`http://127.0.0.1:${PORT}/xcheck.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(1200);

  // ---------- 一、纯函数：解析 q / 短 q 拒绝 / 题干定位 ----------
  const unit = await page.evaluate(() => {
    const D = window.__cwbDebug;
    const f1 = D.parseXCheck('{"fix":[{"q":"社会主义核心价值观的底色","n":99,"answer":["B"]}]}');
    const f2 = D.parseXCheck('{"fix":[{"n":5,"answer":["B"]}]}');   // 旧格式
    const f3 = D.parseXCheck('{"fix":[{"q":5,"answer":["B"]}]}');   // 更老的格式：q 当题号
    const rows = [
      { n: 1, q: '7. 社会主义核心价值观的“底色”是： A.集体主义 B.社会主义' },
      { n: 2, q: '2. HTTP 状态码 404 表示： A.服务器内部错误 B.资源未找到' },
      { n: 3, q: '4. “社会主义”是社会主义核心价值观的底色。 A.对 B.错' }
    ];
    return {
      q: f1[0] && f1[0].q, n: f1[0] && f1[0].n,
      legacyN: f2[0] && f2[0].n, legacyQ: f2[0] && f2[0].q,
      olderN: f3[0] && f3[0].n,
      hit: (D.matchXCheckRow({ q: '社会主义核心价值观的底色', n: 2 }, rows) || {}).n,
      hitWrongNum: (D.matchXCheckRow({ q: 'HTTP 状态码 404', n: 99 }, rows) || {}).n,
      // 与第 1 题共享长串，但开头不同：不能被第 1 题抢走
      hitShared: (D.matchXCheckRow({ q: '社会主义是社会主义核心价值观的底色', n: 3 }, rows) || {}).n,
      short: D.matchXCheckRow({ q: '底色', n: 2 }, rows),
      prompt: D.buildXCheckPrompt(rows.slice(0, 2))
    };
  });
  ok('parseXCheck 解析出题干 q', unit.q === '社会主义核心价值观的底色', unit.q);
  ok('parseXCheck 保留模型给的 n', unit.n === 99, unit.n);
  ok('旧格式（只有 n）仍兼容', unit.legacyN === 5 && unit.legacyQ === '', JSON.stringify(unit.legacyN));
  ok('更老格式（q 是数字题号）仍兼容', unit.olderN === 5, unit.olderN);
  ok('按题干命中第 1 题，无视错误的 n=2', unit.hit === 1, unit.hit);
  ok('题干命中时忽略离谱 n=99', unit.hitWrongNum === 2, unit.hitWrongNum);
  ok('共享长串的判断题不会被单选题抢走', unit.hitShared === 3, unit.hitShared);
  ok('短题干拒绝匹配（避免瞎猜）', unit.short === null, JSON.stringify(unit.short));
  ok('prompt 要求回传 q 并声明以 q 为准', /q 必须照抄/.test(unit.prompt) && /以 q 为准/.test(unit.prompt), '');

  // ---------- 二、端到端：伪造答案 → 触发 full check ----------
  await page.evaluate(async () => {
    const D = window.__cwbDebug;
    const qs = D.collectQuestions();
    qs.forEach((b) => {
      D.quiz.answers[D.questionKey(b)] = { a: 'A', conf: 1, why: 'mock', cached: false };
      // DOM 也同步勾上 A，harvest 才能读出「未被改判」的题
      const first = b.querySelector('input[type=radio],input[type=checkbox]');
      if (first) first.checked = true;
    });
    await D.crossCheckPage();
  });
  await page.waitForTimeout(1800);
  const run = await page.evaluate(() => {
    if (window.__harvest) window.__harvest();
    return {
      sel: window.__sel,
      log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
      done: !!window.__cwbDebug.xcheck.done,
      prompt: sessionStorage.getItem('__xprompt') || ''
    };
  });
  ok('第 1 题（底色）被按题干改判为 B', run.sel.qa === 'B', JSON.stringify(run.sel));
  ok('第 3 题（判断题）没被错误的 n=2 误改', run.sel.qc === 'A', JSON.stringify(run.sel));
  ok('其它题不受影响', run.sel.qb === 'A' && run.sel.qd === 'A', JSON.stringify(run.sel));
  ok('日志标明按题干定位', /全卷校验改判：题干/.test(run.log), (run.log.match(/全卷校验改判[^\n]*/) || [''])[0]);
  ok('prompt 清单里含错位题号与选项', /社会主义核心价值观/.test(run.prompt) && /HTTP 状态码 404/.test(run.prompt), '');
  ok('整页无 JS 报错', errs.length === 0, errs.slice(0, 3).join(' | '));

  await b.close();
  server.close();
  let pass = 0;
  R.forEach((r) => {
    if (r.c) pass++;
    console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : '  →  ' + JSON.stringify(r.extra)));
  });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
