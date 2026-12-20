// 作答节奏与请求节流：把「一页 21 题 7.7 秒答完」这个最硬的机器特征压回人类区间
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8839;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'options.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain; charset=utf-8' });
  res.end(fs.readFileSync(f));
});

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const page = await b.newPage({ viewport: { width: 1100, height: 950 } });
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));

  await page.addInitScript(() => {
    if (!sessionStorage.getItem('__seeded')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
        autopilot: false, pane: 'quiz', answerMode: 'fast', judgeOnTie: false,
        // 节奏开：每题 1-2 秒（localhost 会再压到 1/20，逻辑照跑）
        riskPace: true, riskPaceMin: 1, riskPaceMax: 2, riskQuizBurst: 3,
        riskReqGap: 400,          // 请求间隔 400ms 起，下面要验证真的隔开了
        riskOn: true
      }));
      sessionStorage.setItem('__seeded', '1');
    }
    window.__reqAt = [];
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        window.__reqAt.push(Date.now());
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
        if (/第二次握手/.test(prompt)) ans = pick(['SYN+ACK']);
        if (/404/.test(prompt)) ans = pick(['资源未找到']);
        if (/传输层协议/.test(prompt)) ans = pick(['TCP', 'UDP']);
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  await page.goto(`http://127.0.0.1:${PORT}/options.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  // 等到「四题都答完 + 长停顿日志渲染出来」，最多 30 秒（负载高时固定等待会抖）
  for (let i = 0; i < 60; i++) {
    const done = await page.evaluate(() => {
      const d = window.__cwbDebug;
      const log = (document.getElementById('cwb-auto-log') || {}).innerText || '';
      return !!(d && d.quiz.count >= 4 && !d.quiz.running && /按节奏停顿/.test(log));
    });
    if (done) break;
    await page.waitForTimeout(500);
  }
  await page.waitForTimeout(400);

  const got = await page.evaluate(() => {
    const d = window.__cwbDebug;
    const at = window.__reqAt || [];
    const gaps = [];
    for (let i = 1; i < at.length; i++) gaps.push(at[i] - at[i - 1]);
    return {
      reqN: at.length,
      gaps,
      minGap: gaps.length ? Math.min.apply(null, gaps) : -1,
      paceQ: d ? d.pace.q : -1,
      lastWait: d ? Math.round(d.pace.lastWait) : -1,
      hist: d ? (d.pace.hist || []).slice() : [],
      log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
    };
  });

  ok('四道题都发了请求', got.reqN >= 4, got.reqN);
  ok('日志声明了「串行处理」', /作答节奏已开.*串行处理/.test(got.log.replace(/\n/g, '')),
    got.log.split('\n').filter(l => /节奏|串行/.test(l)).join(' / '));
  ok('没有出现「并发 3 处理」（改成按实际并发打印）', !/并发 3 处理/.test(got.log), got.log.split('\n').filter(l=>/并发/.test(l)).join(' / '));
  ok('节奏计数随题数增长', got.paceQ >= 4, got.paceQ);
  // 普通题等待在 1-2 秒区间（含风险系数放大），长停顿另算（≥25 秒）
  var normal = got.hist.filter(w => w < 25000);
  var longs = got.hist.filter(w => w >= 25000);
  ok('普通题等待落在 1-2 秒区间', normal.length >= 2 && normal.every(w => w >= 1000 && w <= 3600), normal);
  ok('至少触发一次长停顿', longs.length >= 1, { longs: longs, all: got.hist });
  ok('请求之间被真正隔开（≥350ms）', got.minGap >= 350, { min: got.minGap, gaps: got.gaps });
  ok('连续 3 题后出现长停顿日志', /按节奏停顿|连续答了/.test(got.log),
    got.log.split('\n').filter(l => /停顿/.test(l)).join(' / '));
  ok('无 JS 报错', errs.length === 0, errs.join('|'));

  // 关掉节奏 → 并发回到 3，速度回来（说明开关真的起作用，不是写死的）
  await page.evaluate(() => {
    const d = window.__cwbDebug;
    d.CFG.riskPace = false;
    d.CFG.riskReqGap = 0;
    Object.keys(d.quiz.done).forEach(k => delete d.quiz.done[k]);
  });
  const t0 = Date.now();
  await page.evaluate(() => {
    const d = window.__cwbDebug;
    // 直接再跑一轮（answeredBox 会挡住已答的题，这里只看 runQuiz 的并发声明）
    document.getElementById('cwb-q-run').click();
  });
  await page.waitForTimeout(2500);
  const after = await page.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
  ok('关掉节奏后不再串行（说明是开关控制）', /并发 3 处理/.test(after),
    after.split('\n').filter(l => /并发|节奏/.test(l)).slice(-3).join(' / '));

  // 关掉节奏后，秒答必须被风险分抓出来（这是「为什么会封号」的直接解释）
  const score = await page.evaluate(() => {
    const d = window.__cwbDebug;
    d.RISK.quizN = 10;
    d.RISK.quizMs = 9000;      // 平均 0.9 秒一题
    const r = d.riskScore();
    return { score: r.score, items: r.items.map(i => i.k), paceItem: r.items.filter(i => i.k === 'pace') };
  });
  ok('关掉节奏后风险分报「秒答」', score.items.indexOf('pace') >= 0, score);
  ok('秒答至少加 15 分', score.paceItem.length && score.paceItem[0].v >= 15, score.paceItem);

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) console.log('\n--- 日志 ---\n' + got.log);
  process.exit(pass === R.length ? 0 : 1);
})();
