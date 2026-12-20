// 真实网络端到端：用 Pollinations 免 Key 通道真打一题，确认整条链路在真实 API 上通
// 页面内 fetch 会被 CORS 拦，这里用 route 转发（等价于油猴的 GM_xmlhttpRequest）
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8825;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'diag.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const page = await b.newPage({ viewport: { width: 1000, height: 900 } });

  let upstream = 0, lastStatus = 0, lastBody = '';
  await page.route('https://text.pollinations.ai/**', async route => {
    const rq = route.request();
    upstream++;
    try {
      const r = await fetch(rq.url(), {
        method: rq.method(),
        headers: { 'Content-Type': 'application/json' },
        body: rq.postData() || undefined
      });
      lastStatus = r.status;
      lastBody = await r.text();
      route.fulfill({ status: r.status, contentType: 'application/json', body: lastBody });
    } catch (e) {
      route.fulfill({ status: 599, contentType: 'application/json', body: JSON.stringify({ error: String(e) }) });
    }
  });

  await page.addInitScript((c) => {
    if (!sessionStorage.getItem('__seeded')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__seeded', '1');
    }
  }, {
    pool: [{ id: 'pollinations', name: 'Pollinations（免 Key）', base: 'https://text.pollinations.ai/openai',
      model: 'openai', key: '', noKey: true, enabled: true }],
    quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
    autopilot: false, pane: 'quiz', answerMode: 'fast', voteShuffle: false, crossModel: false
  });

  await page.goto(`http://127.0.0.1:${PORT}/diag.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });

  let sel = {}, log = '';
  for (let i = 0; i < 90; i++) {
    const st = await page.evaluate(() => ({
      sel: window.__sel,
      log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
    }));
    sel = st.sel; log = st.log;
    if (sel.q1 || /失败/.test(log)) break;
    await page.waitForTimeout(2000);
  }

  console.log('upstream 请求数:', upstream, '· 最后一次 HTTP', lastStatus);
  console.log('原始返回:', lastBody.replace(/\s+/g, ' ').slice(0, 200));
  console.log('选择结果:', JSON.stringify(sel));
  console.log('日志:\n' + log.split('\n').slice(-8).join('\n'));

  const pass = sel.q1 === 'B' && upstream >= 1;
  console.log('\n' + (pass ? 'PASS 真实网络端到端：Pollinations 免 Key 答对第 1 题' : 'FAIL 真实网络端到端'));
  await b.close();
  server.close();
  process.exit(pass ? 0 : 1);
})();
