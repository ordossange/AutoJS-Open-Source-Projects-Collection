// 循环检测：三处死循环都要能被钉死
//  1. 答不出来的题被哨兵无限重试（原来 20 秒一轮，整夜空转烧 token）
//  2. 跳转被拦 → 目标已标 done 却还在原页 → 来回撞同一个地址
//  3. 绕圈：同一目标在最近导航里反复出现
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
  if (p === '/study-auto.user.js') {
    res.writeHead(200, { 'Content-Type': MIME['.js'] });
    res.end(fs.readFileSync(path.join(ROOT, 'study-auto.user.js')));
    return;
  }
  const f = path.join(__dirname, p === '/' ? 'loop.html' : p.replace(/^\//, ''));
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
        riskPace: false, riskReqGap: 0,
        autoRetryMax: 1,
        autoRetryBackoff: [600, 800, 1000],   // 压缩退避，不然一次测试要等 20 秒
        navTimeout: 600,
        autoHome: location.origin + '/loop.html'
      }));
      sessionStorage.setItem('__seeded', '1');
    }
    // 模型永远 500：制造「答不出来」的失败题
    window.__modelCalls = 0;
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        window.__modelCalls++;
        return Promise.resolve(new Response('upstream error', { status: 500 }));
      }
      return rf.apply(this, arguments);
    };
  });

  await page.goto(`http://127.0.0.1:${PORT}/loop.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });

  // 等足够久：一轮失败 → 600ms 退避 → 第二轮 → 超过 autoRetryMax=1 → 停
  await page.waitForTimeout(9000);

  const st = await page.evaluate(() => {
    const d = window.__cwbDebug;
    return {
      calls: window.__modelCalls,
      log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
      loopQuiz: d ? Object.keys(d.LOOP.quiz).map(k => ({ k: k.slice(0, 8), n: d.LOOP.quiz[k].n, stop: !!d.LOOP.quiz[k].stop })) : null,
      stopped: d ? Object.keys(d.LOOP.quiz).filter(k => d.LOOP.quiz[k].stop).length : -1
    };
  });

  ok('模型确实被反复调用过（说明真的在失败）', st.calls >= 2, st.calls);
  ok('重试有上限：日志出现「停止自动重试」', /停止自动重试/.test(st.log),
    st.log.split('\n').filter(l => /重试|停止/.test(l)).join(' / '));
  ok('该批题被标记 stop', st.stopped >= 1, st.loopQuiz);
  ok('重试次数没有超过上限（autoRetryMax=1 → 最多 2 轮）', st.calls <= 8, st.calls);

  // ---- 跳转失败：pending 超时 → navFail 累加 → 第二次标记坏任务 ----
  const nav = await page.evaluate(async () => {
    const d = window.__cwbDebug;
    if (!d) return { err: 'no debug hook' };
    // 造一个「跳了但没到」的场景：pending 指向别的地址，然后把 at 往前拨
    d.CFG.autoPending = { u: 'http://127.0.0.1:8837/never-arrives.html', k: 'deadbeef', at: Date.now() - 5000 };
    d.confirmArrival();
    const first = { fail: d.LOOP.navFail.deadbeef || 0, done: !!d.CFG.autoDone.deadbeef };
    d.CFG.autoPending = { u: 'http://127.0.0.1:8837/never-arrives.html', k: 'deadbeef', at: Date.now() - 5000 };
    d.confirmArrival();
    const second = { fail: d.LOOP.navFail.deadbeef || 0, done: !!d.CFG.autoDone.deadbeef };
    return { first, second };
  });
  ok('跳转没到 → 记一次失败，不标完成', nav.first && nav.first.fail === 1 && nav.first.done === false, nav);
  ok('连续两次没到 → 标记坏任务跳过', nav.second && nav.second.done === true, nav);

  // ---- 绕圈：同一目标第二次导航被拒 ----
  const loop = await page.evaluate(async () => {
    const d = window.__cwbDebug;
    d.CFG.autoPages = 0;
    d.CFG.autoHome = 'http://127.0.0.1:8837/loop.html';
    d.LOOP.nav = [];
    const target = 'http://127.0.0.1:8837/task-a.html';
    const r1 = d.navTo(target, '任务A');     // 第一次：正常发起
    const r2 = d.navTo(target, '任务A');     // 立刻再发：防连跳拦下
    // 手动把历史补齐，模拟「已经到过一次，现在又绕回来」
    d.LOOP.nav.push({ u: target, at: Date.now() });
    d.AUTO.navTo = '';
    const r3 = d.navTo(target, '任务A');     // 第三次：绕圈判据命中
    // 日志是 rAF 合并渲染的，等两帧再读，否则拿到的是空串
    await new Promise(r => requestAnimationFrame(() => requestAnimationFrame(r)));
    return {
      r1, r2, r3,
      done: !!d.CFG.autoDone[d.LOOP.nav.length ? Object.keys(d.CFG.autoDone)[0] : ''],
      log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
    };
  });
  ok('第一次导航被接受', loop.r1 === true, loop.r1);
  ok('紧接着重复导航被防连跳拦下', loop.r2 === false, loop.r2);
  ok('绕圈目标被拒绝', loop.r3 === false, loop.r3);
  ok('日志报出「检测到绕圈」', /检测到绕圈/.test(loop.log),
    loop.log.split('\n').filter(l => /绕圈/.test(l)).join(' / '));

  ok('无 JS 报错', errs.length === 0, errs.join('|'));

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) console.log('\n--- 日志 ---\n' + st.log);
  process.exit(pass === R.length ? 0 : 1);
})();
