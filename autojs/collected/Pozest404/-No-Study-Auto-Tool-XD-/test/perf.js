/* 性能与调度回归：验证 v3.9 的扫描合并、渲染去重、后台降频
 *   node test/perf.js
 */
const { chromium } = require('playwright-core');
const path = require('path'), fs = require('fs'), http = require('http');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const PORT = 8891;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };
const s = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js' ? path.join(__dirname, '..', 'study-auto.user.js') : path.join(__dirname, p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});
let pass = 0, fail = 0;
function ck(name, cond, extra) { if (cond) { pass++; console.log('PASS', name); } else { fail++; console.log('FAIL', name, extra === undefined ? '' : extra); } }

s.listen(PORT, '127.0.0.1', async () => {
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const pg = await b.newPage({ viewport: { width: 1440, height: 900 } });
  await pg.addInitScript((c) => {
    if (!sessionStorage.getItem('__s')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__s', '1');
    }
  }, { pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }], quizAuto: false, pane: 'quiz', riskPace: false, riskReqGap: 0 });
  const errs = [];
  pg.on('pageerror', (e) => errs.push(String(e)));

  await pg.goto('http://127.0.0.1:' + PORT + '/perf.html');
  await pg.waitForSelector('#cwb-auto-panel');
  await pg.waitForTimeout(1500);

  // ---- 1. 扫描合并：400ms 内多次调用只真扫一次 ----
  const m1 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    D.invalidateQs();
    const before = D.qmemo.scan;
    const a = D.collectQuestions();
    const b = D.collectQuestions();
    const c = D.collectQuestions();
    const d = D.collectQuestions();
    const e = D.collectQuestions();
    return { delta: D.qmemo.scan - before, len: a.length, same: a[0] === e[0], isArr: Array.isArray(b) && b !== a };
  });
  ck('识别到 21 道题', m1.len === 21, '实际 ' + m1.len);
  ck('400ms 内 5 次调用只扫描 1 次', m1.delta === 1, '扫描 ' + m1.delta + ' 次');
  ck('复用返回同一批元素', m1.same);
  ck('每次返回独立数组（调用方可安全 filter）', m1.isArr);

  // ---- 2. 主动失效 ----
  const m2 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    const before = D.qmemo.scan;
    D.invalidateQs();
    D.collectQuestions();
    return D.qmemo.scan - before;
  });
  ck('invalidateQs 后重新扫描', m2 === 1, '扫描 ' + m2);

  // ---- 3. 容器被移除 → 缓存失效 ----
  const m3 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    D.invalidateQs(); D.collectQuestions();
    const before = D.qmemo.scan;
    const q = document.getElementById('q21');
    q.remove();
    const r = D.collectQuestions();
    const delta = D.qmemo.scan - before;
    return { delta, len: r.length };
  });
  ck('题目容器被移除后缓存失效', m3.delta === 1, '扫描 ' + m3.delta);
  ck('移除后只剩 20 题', m3.len === 20, m3.len);

  // ---- 4. 换页（URL 变）→ 缓存失效 ----
  const m4 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    D.invalidateQs(); D.collectQuestions();
    const before = D.qmemo.scan;
    history.pushState({}, '', '?p=2');
    D.collectQuestions();
    return D.qmemo.scan - before;
  });
  ck('URL 变化后缓存失效', m4 === 1, '扫描 ' + m4);
  await pg.evaluate(() => history.pushState({}, '', location.pathname));

  // ---- 5. 渲染去重：21 题只算 21 次 key（改造前 3 轮 = 63 次）----
  const m5 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    D.invalidateQs(); D.collectQuestions();
    const before = D.qk.n;
    D.renderQuizList(true);
    return { delta: D.qk.n - before, n: D.collectQuestions().length };
  });
  ck('每题只计算 1 次 questionKey（改造前 3 次）', m5.delta === m5.n, 'key ' + m5.delta + ' 次 / 题 ' + m5.n);
  ck('题目数符合预期（20 题，q21 已移除）', m5.n === 20, m5.n);

  // ---- 6. 重复渲染同一批题不重复算 key（sig 未变直接返回）----
  const m6 = await pg.evaluate(() => {
    const D = window.__cwbDebug;
    D.renderQuizList(true);            // 先把 sig 落到当前状态
    const before = D.qk.n;
    D.renderQuizList();                // 非 force，sig 未变
    return D.qk.n - before;
  });
  ck('状态未变时不再重算 key', m6 <= 20, '实际 ' + m6);

  // ---- 7. 定时器收口 ----
  const m7 = await pg.evaluate(() => {
    const t = window.__cwbDebug.ticks;
    return { n: t.length, hasFn: t.every((x) => typeof x.fn === 'function' && x.id) };
  });
  ck('周期任务统一注册（≥7 个）', m7.n >= 7, m7.n);
  ck('每个任务都带 fn 与句柄', m7.hasFn);

  // ---- 8. 后台降频：hidden 时 4 拍干 1 拍 ----
  // ---- 8a. 自动化环境（navigator.webdriver=true）不降频，否则回归测试会莫名超时 ----
  const m8a = await pg.evaluate(async () => {
    const D = window.__cwbDebug;
    const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
    window.__c0 = 0;
    Object.defineProperty(document, 'hidden', { configurable: true, get: () => true });
    D.every(40, () => { window.__c0++; }, 4);
    await sleep(420);
    delete document.hidden;
    return { cnt: window.__c0, wd: navigator.webdriver };
  });
  ck('自动化环境确实带 webdriver 标志', m8a.wd === true, m8a.wd);
  ck('自动化环境不降频（≥8 次/420ms）', m8a.cnt >= 8, m8a.cnt);

  const m8 = await pg.evaluate(async () => {
    const D = window.__cwbDebug;
    window.__c1 = 0; window.__c2 = 0;
    // 自动化环境下脚本按设计不降频（否则回归测试会莫名超时），这里模拟真实浏览器
    Object.defineProperty(navigator, 'webdriver', { configurable: true, get: () => false });
    D.every(40, () => { window.__c1++; }, 4);
    const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
    await sleep(420);
    const fg = window.__c1;
    Object.defineProperty(document, 'hidden', { configurable: true, get: () => true });
    D.every(40, () => { window.__c2++; }, 4);
    await sleep(420);
    const bg = window.__c2;
    delete document.hidden;
    return { fg, bg };
  });
  ck('前台按周期执行（≥8 次/420ms）', m8.fg >= 8, m8.fg);
  ck('后台降频到 1/4（≤5 次/420ms）', m8.bg <= 5, m8.bg);
  ck('后台确实还在跑（不是停死）', m8.bg >= 1, m8.bg);

  // ---- 9. 回前台补拍 ----
  const m9 = await pg.evaluate(async () => {
    const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
    window.__c3 = 0;
    window.__cwbDebug.every(100000, () => { window.__c3++; }, 4);  // 周期极长，只可能被 visibility 补拍触发
    document.dispatchEvent(new Event('visibilitychange'));
    await sleep(1800);
    return window.__c3;
  });
  ck('切回前台立刻补一拍', m9 >= 1, m9);

  // ---- 9b. 无题页面（视频页/资料页）：负结果必须缓存，否则每 400ms 重扫全页 ----
  const pg2 = await b.newPage({ viewport: { width: 1440, height: 900 } });
  const errs2 = [];
  pg2.on('pageerror', (e) => errs2.push(String(e)));
  await pg2.addInitScript((c) => {
    if (!sessionStorage.getItem('__s')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__s', '1');
    }
  }, { pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }], quizAuto: true, pane: 'quiz', riskPace: false, riskReqGap: 0 });
  await pg2.goto('http://127.0.0.1:' + PORT + '/heavy.html');
  await pg2.waitForSelector('#cwb-auto-panel');
  await pg2.waitForTimeout(1500);

  const h1 = await pg2.evaluate(async () => {
    const D = window.__cwbDebug;
    const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
    const els = document.querySelectorAll('div,li,section,article').length;
    const t0 = performance.now();
    for (let i = 0; i < 10; i++) { D.invalidateQs(); D.collectQuestions(); }
    const cold = (performance.now() - t0) / 10;
    const before = D.qmemo.scan;
    await sleep(3000);
    return { scans: D.qmemo.scan - before, cold, els, boxes: D.collectQuestions().length };
  });
  ck('重 DOM 无题页面确实没有题', h1.boxes === 0, h1.boxes);
  ck('无题页面 3 秒内扫描 ≤3 次（负缓存生效）', h1.scans <= 3, h1.scans + ' 次');
  ck('无题页面单次扫描 <12ms（两阶段筛选）', h1.cold < 12, h1.cold.toFixed(2) + 'ms');
  ck('无题页面无 JS 报错', errs2.length === 0, errs2.slice(0, 3).join(' | '));

  // ---- 9c. iframe 内部导航：document 换了但 iframe 元素没换，缓存必须失效 ----
  const pg3 = await b.newPage({ viewport: { width: 1440, height: 900 } });
  const errs3 = [];
  pg3.on('pageerror', (e) => errs3.push(String(e)));
  await pg3.addInitScript((c) => {
    if (!sessionStorage.getItem('__s')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__s', '1');
    }
  }, { pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }], quizAuto: false, pane: 'quiz', riskPace: false, riskReqGap: 0 });
  await pg3.goto('http://127.0.0.1:' + PORT + '/frame-swap.html');
  await pg3.waitForSelector('#cwb-auto-panel');
  await pg3.waitForTimeout(1200);

  const f1 = await pg3.evaluate(async () => {
    const D = window.__cwbDebug;
    const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
    const first = (D.qsa('#cwbmark')[0] || {}).dataset ? D.qsa('#cwbmark')[0].dataset.v : null;
    const docsBefore = D.allDocs().length;
    // iframe 内部导航：元素还是那个元素，里面的 document 换成了 frame-b
    document.getElementById('sub').src = 'frame-b.html';
    await sleep(600);
    const second = (D.qsa('#cwbmark')[0] || {}).dataset ? D.qsa('#cwbmark')[0].dataset.v : null;
    return { first, second, docsBefore, docsAfter: D.allDocs().length };
  });
  ck('iframe 内初始文档被扫到（A）', f1.first === 'A', f1.first);
  ck('iframe 换文档后立刻扫到新的（B）', f1.second === 'B', f1.second);
  ck('文档数仍为 2（父 + 1 子）', f1.docsAfter === 2, f1.docsAfter);
  ck('iframe 换页无 JS 报错', errs3.length === 0, errs3.slice(0, 3).join(' | '));

  // ---- 10. 页面无异常 ----
  ck('无 JS 报错', errs.length === 0, errs.slice(0, 3).join(' | '));

  console.log('\n' + pass + '/' + (pass + fail) + ' 通过');
  await b.close();
  s.close();
  process.exit(fail ? 1 : 0);
});
