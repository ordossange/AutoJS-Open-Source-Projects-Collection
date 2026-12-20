// 纯 div 选项（无类名/无前缀/只认 mousedown）+ 字体反爬识别 + 答案格式修复
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8841;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'plain.html' : p.replace(/^\//, ''));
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
      const n = Number(sessionStorage.getItem('__callsN') || 0) + 1;
      sessionStorage.setItem('__callsN', String(n));
      window.__calls = n;

      // 按选项「内容」作答：脚本会打乱选项顺序，写死字母会答错
      const map = {};
      prompt.split('\n').forEach(l => {
        const m = l.match(/^([A-H])\.\s*(.+)$/);
        if (m) map[m[1]] = m[2].trim();
      });
      const pick = (want) => {
        for (const k of Object.keys(map)) if (map[k].includes(want)) return k;
        return 'A';
      };

      let content;
      if (/只允许两种输出格式/.test(prompt)) {
        // 修复请求：给规范 JSON
        if (/404/.test(prompt)) content = JSON.stringify({ answer: 'B' });
        else content = JSON.stringify({ answer: pick('192.168.1.1') });
      } else if (/404/.test(prompt)) {
        // 故意不给字母，模拟「模型把结论写成了中文句子」
        content = '404 表示请求的资源在服务器上不存在，通常意味着访问路径写错了。';
      } else if (/理埏|实堚/.test(prompt)) {
        content = JSON.stringify({ answer: pick('乙'), reason: 'garbled' });
      } else {
        content = JSON.stringify({ answer: pick('192.168.1.1') });
      }

      return Promise.resolve(new Response(JSON.stringify({
        choices: [{ message: { content } }]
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
    autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, answerMode: 'balanced', judgeOnTie: false
  });

  await page.goto(`http://127.0.0.1:${PORT}/plain.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(9000);

  const got = await page.evaluate(() => ({
    sel: window.__sel,
    calls: Number(sessionStorage.getItem('__callsN') || 0),
    log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
    qlist: (document.getElementById('cwb-q-list') || {}).innerText || '',
    fonts: (() => { try { const a = []; document.fonts.forEach(f => a.push(f.family + ':' + f.status)); return a; } catch (e) { return ['err']; } })()
  }));

  ok('纯 div 选项被识别并选中（私有地址）',
    !!got.sel.q1 && got.sel.q1.t === '192.168.1.1', got.sel.q1);
  ok('同组的「提交」按钮没被当成选项',
    !!got.sel.q1 && got.sel.q1.t !== '提交' && !/提交/.test(JSON.stringify(got.sel.q1)), got.sel.q1);
  ok('字体反爬题也能作答（乙）',
    !!got.sel.q2 && got.sel.q2.t === '乙说法成立', got.sel.q2);
  ok('模型只给中文结论时，修复重试把答案捞回来（资源未找到）',
    !!got.sel.q3 && got.sel.q3.t === '资源未找到', got.sel.q3);
  ok('三道题都真的问了模型', got.calls >= 3, got.calls);
  ok('日志出现字体反爬提示', /字体反爬|替换字/.test(got.log),
    got.log.split('\n').filter(l => /字体|替换/.test(l)).join(' / '));
  ok('不再出现「模型没给出可用答案」', !/模型没给出可用答案/.test(got.log),
    got.log.split('\n').filter(l => /失败|没给出/.test(l)).join(' / '));
  ok('不再出现「既没有可点选项」', !/既没有可点选项/.test(got.log),
    got.log.split('\n').filter(l => /可点选项/.test(l)).join(' / '));
  ok('面板无 JS 报错', errs.length === 0, errs.join('|'));

  console.log('fonts=' + JSON.stringify(got.fonts));
  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) console.log('\n--- 日志 ---\n' + got.log + '\n--- 列表 ---\n' + got.qlist);
  process.exit(pass === R.length ? 0 : 1);
})();
