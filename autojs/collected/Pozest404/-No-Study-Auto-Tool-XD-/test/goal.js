/* 及格优先（pass）· 多选分项把握 · 全卷一致性校验
 * 覆盖 v3.10 的三处改动，并断言「请求次数确实降下来了」
 */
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
    : path.join(__dirname, p === '/' ? 'goal.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

/* mock 模型：按「选项文本」作答，因为脚本会打乱选项顺序，写死字母一定错。
 * 每题同时返回 conf（分项把握），用来验证多选阈值逻辑。 */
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

    const bump = () => {
      const n = Number(sessionStorage.getItem('__callsN') || 0) + 1;
      sessionStorage.setItem('__callsN', String(n));
      return n;
    };
    const reply = (obj) => {
      bump();
      return Promise.resolve(new Response(JSON.stringify({
        choices: [{ message: { content: JSON.stringify(obj) } }]
      }), { status: 200 }));
    };

    // 全卷一致性校验：单独识别，返回「第 5 题改判 B」
    if (/同一份试卷已作答的记录/.test(prompt)) {
      sessionStorage.setItem('__xcheck', '1');
      return reply({ fix: [{ n: 5, answer: ['B'] }], why: '与第 6 题矛盾' });
    }

    // 选项行 → 当前字母
    const map = {};
    prompt.split('\n').forEach((l) => {
      const m = l.match(/^([A-H])\.\s*(.+)$/);
      if (m) map[m[1]] = m[2].trim();
    });
    // 按文本关键词挑字母，并把把握一并给出（没点名的选项给低把握）
    const pick = (want, probs) => {
      const ans = [], conf = {};
      Object.keys(map).forEach((k) => {
        const t = map[k];
        const hit = want.some((w) => t.includes(w));
        let p = 0.05;
        if (hit) {
          const key = want.find((w) => t.includes(w));
          p = (probs && probs[key] !== undefined) ? probs[key] : 0.9;
        }
        conf[k] = p;
        if (hit) ans.push(k);
      });
      return { answer: ans.length ? ans : ['A'], conf, reason: 'mock' };
    };

    if (/404/.test(prompt)) return reply(pick(['资源未找到'], {}));
    if (/传输层协议/.test(prompt)) return reply(pick(['TCP', 'UDP'], { TCP: 0.92, UDP: 0.9 }));
    if (/私有地址/.test(prompt)) {
      // 把「8.8.8.8」也写进 answer，但把握只有 0.2 —— 分项阈值必须把它剔掉
      const r = pick(['192.168.1.1', '8.8.8.8', '10.0.0.1', '172.16.0.1'],
        { '192.168.1.1': 0.93, '8.8.8.8': 0.2, '10.0.0.1': 0.88, '172.16.0.1': 0.85 });
      return reply(r);
    }
    if (/面向连接的可靠传输协议/.test(prompt)) return reply(pick(['对'], {}));
    if (/社会主义.*底色/.test(prompt)) return reply(pick(['社会主义'], {}));
    if (/社会主义核心价值观的.底色/.test(prompt)) {
      // 故意答错成「中华文明」，交给全卷校验改判
      return reply(pick(['中华文明'], {}));
    }
    if (/第二次握手/.test(prompt)) return reply(pick(['SYN+ACK'], {}));
    return reply({ answer: ['A'], conf: {}, reason: 'mock-default' });
  };
}

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

const CFG_BASE = {
  pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
  quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
  autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, autoRetryMax: 1
};

(async () => {
  await new Promise((r) => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });

  // ---------- 一、预算函数（纯函数，直接问） ----------
  const page = await b.newPage({ viewport: { width: 1200, height: 950 } });
  const errs = [];
  page.on('pageerror', (e) => errs.push(e.message));
  await page.addInitScript(pageInit, Object.assign({}, CFG_BASE, { goalMode: 'pass', goalScore: 70, multiVote: 2, multiConfMin: 0.55, crossCheck: true }));
  await page.goto(`http://127.0.0.1:${PORT}/goal.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(1500);

  const budget = await page.evaluate(() => {
    const D = window.__cwbDebug;
    const out = {};
    D.CFG.goalMode = 'pass';
    out.single = D.voteBudget(false, true);
    out.multi = D.voteBudget(true, true);
    out.fill = D.voteBudget(false, false);
    D.CFG.goalMode = 'full'; D.CFG.answerMode = 'balanced';
    out.fullSingle = D.voteBudget(false, true);
    out.fullMulti = D.voteBudget(true, true);
    D.CFG.goalMode = 'pass';
    out.promptLen = String(D.CFG.promptTpl).length;
    return out;
  });
  ok('pass 模式：单选 1 票', budget.single === 1, budget.single);
  ok('pass 模式：多选 2 票', budget.multi === 2, budget.multi);
  ok('pass 模式：填空 1 票', budget.fill === 1, budget.fill);
  ok('full 模式：单选回到 3 票', budget.fullSingle === 3, budget.fullSingle);
  ok('full 模式：多选也 3 票', budget.fullMulti === 3, budget.fullMulti);
  ok('prompt 模板压到 130 字以内（原来 200+）', budget.promptLen <= 130, budget.promptLen + ' 字');

  // ---------- 二、conf 解析与映射（单元级） ----------
  const confUnit = await page.evaluate(() => {
    const D = window.__cwbDebug;
    const r1 = D.parseAnswer('{"answer":["A","C"],"conf":{"A":0.9,"C":"85"},"reason":"x"}');
    const r2 = D.parseAnswer('{"answer":["B"],"conf":{"B":72}}');   // 百分数写法
    const r3 = D.parseAnswer('{"answer":["A"]}');                    // 完全没有 conf
    const texts = ['甲选项文字', '乙选项文字'];
    const m1 = D.mapConfToIdx({ 'A': 0.88, '乙选项文字': 0.42 }, texts, null);
    const m2 = D.mapConfToIdx({ 'B': 0.7 }, texts, [1, 0]);          // 乱序：显示 B 是原下标 0
    return { r1: r1.conf, r2: r2.conf, r3: r3.conf, m1, m2 };
  });
  ok('解析字母 key 的 conf（0.9 / "85"→0.85）',
    confUnit.r1.A === 0.9 && Math.abs(confUnit.r1.C - 0.85) < 1e-6, JSON.stringify(confUnit.r1));
  ok('百分数写法归一（72 → 0.72）', Math.abs(confUnit.r2.B - 0.72) < 1e-6, JSON.stringify(confUnit.r2));
  ok('没有 conf 时返回空对象', JSON.stringify(confUnit.r3) === '{}', JSON.stringify(confUnit.r3));
  ok('conf 的文本 key 也能映射到下标', confUnit.m1[0] === 0.88 && confUnit.m1[1] === 0.42, JSON.stringify(confUnit.m1));
  ok('conf 字母按乱序映射回原下标', confUnit.m2[0] === 0.7, JSON.stringify(confUnit.m2));

  // ---------- 三、多选分项阈值（单元级） ----------
  const tally = await page.evaluate(() => {
    const D = window.__cwbDebug;
    D.CFG.multiConfMin = 0.55;
    // 一票：A/B/C 高把握，D 低把握
    const one = D.tallyMultiWithConf([[0, 1, 2, 3]], [{ 0: 0.9, 1: 0.88, 2: 0.7, 3: 0.2 }], 4);
    // 完全没 conf：回落「过半投票」
    const two = D.tallyMultiWithConf([[0, 2], [0, 2]], [{}, {}], 4);
    return { one: { idxs: one.idxs, low: one.low, byConf: !!one.byConf }, two: { idxs: two.idxs } };
  });
  ok('低把握选项被剔掉（4 项只剩 3 项）', tally.one.idxs.join(',') === '0,1,2', tally.one.idxs.join(','));
  ok('低把握项在 low 里报告出来', Array.isArray(tally.one.low) && tally.one.low.length === 1, JSON.stringify(tally.one.low));
  ok('没给 conf 时回落过半投票', tally.two.idxs.join(',') === '0,2', tally.two.idxs.join(','));

  // ---------- 四、真跑一整页：答题 + 交叉校验 ----------
  await page.waitForTimeout(12000);
  const run = await page.evaluate(() => {
    if (window.__harvest) window.__harvest();
    const D = window.__cwbDebug;
    const log = (document.getElementById('cwb-auto-log') || {}).innerText || '';
    return {
      sel: window.__sel,
      calls: Number(sessionStorage.getItem('__callsN') || 0),
      xcheck: sessionStorage.getItem('__xcheck') === '1',
      xdone: !!D.xcheck.done,
      log: log
    };
  });

  ok('第 1 题（404）选中 B', run.sel.q1 === 'B', run.sel.q1);
  ok('第 2 题（传输层）多选 A+B', run.sel.q2 === 'AB', run.sel.q2);
  ok('第 3 题（判断）选中 A 对', run.sel.q3 === 'A', run.sel.q3);
  ok('第 4 题（私有地址）低把握项被剔：只勾 A、C、D', run.sel.q4 === 'ACD', run.sel.q4);
  ok('第 6 题（判断）选中 A 对', run.sel.q6 === 'A', run.sel.q6);
  ok('第 7 题（第二次握手）选中 B', run.sel.q7 === 'B', run.sel.q7);
  ok('全卷校验确实发起了 1 次', run.xcheck, run.xcheck);
  ok('第 5 题被全卷校验从「中华文明」改判成「社会主义」',
    run.sel.q5 === 'B', '实际 ' + run.sel.q5 + ' / ' + (run.log.match(/全卷校验改判[^\n]*/) || [''])[0]);
  ok('7 题总请求 ≤ 12 次（三票制要 21 次以上）', run.calls <= 12, run.calls + ' 次');
  ok('答题日志里出现「全卷校验」', /全卷校验/.test(run.log), (run.log.match(/全卷校验[^\n]*/g) || []).join(' / '));
  ok('整页无 JS 报错', errs.length === 0, errs.slice(0, 3).join(' | '));

  // ---------- 五、full 模式对照：请求数应该明显更多 ----------
  const page2 = await b.newPage({ viewport: { width: 1200, height: 950 } });
  const errs2 = [];
  page2.on('pageerror', (e) => errs2.push(e.message));
  await page2.addInitScript(pageInit, Object.assign({}, CFG_BASE, { goalMode: 'full', answerMode: 'balanced', crossCheck: false }));
  await page2.goto(`http://127.0.0.1:${PORT}/goal.html`, { waitUntil: 'load' });
  await page2.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page2.waitForTimeout(14000);
  const full = await page2.evaluate(() => ({
    calls: Number(sessionStorage.getItem('__callsN') || 0),
    sel: window.__sel
  }));
  ok('full 模式请求数 ≥ 18 次（每题 3 票）', full.calls >= 18, full.calls + ' 次');
  ok('pass 模式比 full 模式至少省 40% 请求',
    run.calls <= Math.ceil(full.calls * 0.6), 'pass ' + run.calls + ' vs full ' + full.calls);
  ok('full 模式也答对多选', (full.sel.q2 || '') === 'AB', full.sel && full.sel.q2);
  ok('full 模式无 JS 报错', errs2.length === 0, errs2.slice(0, 3).join(' | '));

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
