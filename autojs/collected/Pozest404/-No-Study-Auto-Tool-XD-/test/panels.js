// 全局只允许一个面板：多层 iframe 嵌套时不能每层都弹一个
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8871;

const SCRIPT = '<script src="/study-auto.user.js"></script>';
const wrap = (title, body, withScript) => `<!doctype html><html lang="zh-CN"><head><meta charset="utf-8">
<title>${title}</title><style>body{font:14px/1.6 system-ui;margin:16px}iframe{width:100%;height:220px;border:1px solid #ddd}</style></head>
<body><h3>${title}</h3>${body}${withScript ? SCRIPT : ''}</body></html>`;

const PAGES = {
  // A：三层同源嵌套，每层都装脚本 → 只允许最顶层出面板
  'top.html': wrap('顶层', '<iframe src="/mid.html"></iframe>', true),
  'mid.html': wrap('中层', '<iframe src="/inner.html"></iframe>', true),
  'inner.html': wrap('内层', '<p>最里面的题</p>', true),
  // B：父页没装脚本（模拟跨域壳页面）→ 子帧要自己出面板
  'shell.html': wrap('壳页面', '<iframe src="/lone.html"></iframe>', false),
  'lone.html': wrap('独立帧', '<p>壳页面里的课程页</p>', true)
};

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0].replace(/^\//, '');
  if (p === 'study-auto.user.js') {
    res.writeHead(200, { 'Content-Type': 'application/javascript; charset=utf-8' });
    return res.end(fs.readFileSync(path.join(ROOT, 'study-auto.user.js')));
  }
  const html = PAGES[p];
  if (!html) { res.writeHead(404); return res.end('nf'); }
  res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
  res.end(html);
});

function seed(c) {
  if (!sessionStorage.getItem('__seeded')) {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
    sessionStorage.setItem('__seeded', '1');
  }
}

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

async function panels(page) {
  const out = [];
  for (const f of page.frames()) {
    try {
      const has = await f.evaluate(() => !!document.getElementById('cwb-auto-panel'));
      if (has) out.push(f.url().split('/').pop() || f.url());
    } catch (e) { /* 跨域读不到就算了 */ }
  }
  return out;
}

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const errs = [];

  // ---- A：三层嵌套 ----
  const p1 = await b.newPage({ viewport: { width: 1200, height: 900 } });
  p1.on('pageerror', e => errs.push('A:' + e.message));
  await p1.addInitScript(seed, { pool: [], quizAuto: false, pane: 'quiz', riskPace: false, crossFrame: true });
  await p1.goto(`http://127.0.0.1:${PORT}/top.html`, { waitUntil: 'load' });
  await p1.waitForTimeout(7000);
  const a = await panels(p1);
  ok('三层嵌套只有一个面板', a.length === 1, a);
  ok('面板挂在顶层帧', a[0] === 'top.html', a);

  // ---- B：壳页面不装脚本 ----
  const p2 = await b.newPage({ viewport: { width: 1200, height: 900 } });
  p2.on('pageerror', e => errs.push('B:' + e.message));
  await p2.addInitScript(seed, { pool: [], quizAuto: false, pane: 'quiz', riskPace: false, crossFrame: true });
  await p2.goto(`http://127.0.0.1:${PORT}/shell.html`, { waitUntil: 'load' });
  await p2.waitForTimeout(9000);
  const c = await panels(p2);
  ok('壳页面（无脚本）时子帧自己出面板', c.length === 1 && c[0] === 'lone.html', c);

  ok('无 JS 报错', errs.length === 0, errs.join('|'));

  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
