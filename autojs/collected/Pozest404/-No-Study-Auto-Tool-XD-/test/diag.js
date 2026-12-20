// 通道故障诊断：各种「模型调用失败」的真实成因，日志能不能说清楚、能不能自愈
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8823;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };

// 每个场景一个路径前缀：/s1/v1/chat/completions
const hits = {};

const server = http.createServer((req, res) => {
  const u = req.url.split('?')[0];

  // ---- 假模型端点 ----
  if (/^\/s\d+\/v1\/chat\/completions$/.test(u)) {
    const scene = u.split('/')[1];
    hits[scene] = (hits[scene] || 0) + 1;
    let body = '';
    req.on('data', c => { body += c; });
    req.on('end', () => {
      const send = (code, obj) => {
        res.writeHead(code, { 'Content-Type': 'application/json' });
        res.end(typeof obj === 'string' ? obj : JSON.stringify(obj));
      };
      const okJson = (ans) => send(200, {
        choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock' }) }, finish_reason: 'stop' }]
      });

      if (scene === 's1') {
        // 401：Key 无效
        return send(401, { error: { message: 'Invalid API key provided' } });
      }
      if (scene === 's2') {
        // 429：限流
        return send(429, { error: { message: 'rate limit exceeded' } });
      }
      if (scene === 's3') {
        // 推理模型：content 空，正文在 reasoning_content
        return send(200, {
          choices: [{
            message: { content: '', reasoning_content: '答案：B' },
            finish_reason: 'stop'
          }]
        });
      }
      if (scene === 's4') {
        // 被 max_tokens 截断：第一次空内容 + length，放大额度后正常
        // 第一次：空内容 + finish_reason=length（模拟推理模型把额度花在思考上）
        if (hits[scene] === 1) {
          return send(200, { choices: [{ message: { content: '' }, finish_reason: 'length' }] });
        }
        return okJson(['B']);
      }
      if (scene === 's6') {
        // 匿名限速：第一次 402 并给出 Retry after，第二次正常
        if (hits[scene] === 1) {
          return send(402, { status: 402, error: { code: 'FREE_LIMIT', message: 'Free limit reached: Retry after 1s' } });
        }
        return okJson(['B']);
      }
      if (scene === 's5') {
        // 不守规矩：返回自然语言
        return send(200, {
          choices: [{ message: { content: '我分析了一下，正确答案是 B，因为 192.168.1.1 属于私有网段。' }, finish_reason: 'stop' }]
        });
      }
      return okJson(['B']);
    });
    return;
  }

  // ---- 静态文件 ----
  const p = u;
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'diag.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

function init(c) {
  if (!sessionStorage.getItem('__seeded')) {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
    sessionStorage.setItem('__seeded', '1');
  }
}

async function scene(browser, name, base, mode) {
  const ctx = await browser.newContext({ viewport: { width: 1000, height: 900 } });
  const page = await ctx.newPage();
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));
  await page.addInitScript(init, {
    pool: [{ id: 'f', name: '场景' + name, base, key: 'k', model: 'm', enabled: true }],
    quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
    autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, answerMode: mode || 'fast', voteShuffle: true, crossModel: false
  });
  await page.goto(`http://127.0.0.1:${PORT}/diag.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await page.waitForTimeout(9000);
  const got = await page.evaluate(() => ({
    sel: window.__sel,
    log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
  }));
  await ctx.close();
  return { got, errs };
}

(async () => {
  await new Promise(r => server.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });

  // 1) 401：日志要说清是 Key 的问题
  const s1 = await scene(b, '401', `http://127.0.0.1:${PORT}/s1/v1`);
  ok('401 时日志报出 HTTP 401', /HTTP 401|Invalid API key/.test(s1.got.log),
    s1.got.log.split('\n').filter(l => /失败|401/.test(l)).join(' / ').slice(0, 160));

  // 2) 429：提示降精度
  const s2 = await scene(b, '429', `http://127.0.0.1:${PORT}/s2/v1`, 'balanced');
  ok('429 时提示调低答题精度', /快速 1 次/.test(s2.got.log),
    s2.got.log.split('\n').filter(l => /限|精度/.test(l)).join(' / ').slice(0, 160));

  // 3) 推理模型：content 空、reasoning_content 有内容
  const s3 = await scene(b, 'reasoning', `http://127.0.0.1:${PORT}/s3/v1`);
  ok('reasoning_content 里的答案也能用', s3.got.sel.q1 === 'B' && s3.got.sel.q2 === 'B', s3.got.sel);

  // 4) 截断：自动放大 max_tokens 重试
  const s4 = await scene(b, 'trunc', `http://127.0.0.1:${PORT}/s4/v1`);
  ok('截断后自动放大 max_tokens 重试成功', s4.got.sel.q1 === 'B', s4.got.sel);
  ok('日志写明放大了 max_tokens', /max_tokens 提到/.test(s4.got.log),
    s4.got.log.split('\n').filter(l => /max_tokens/.test(l)).join(' / ').slice(0, 140));
  ok('截断场景至少请求了 2 次（重试生效）', (hits.s4 || 0) >= 2, hits.s4);

  // 5) 自然语言回答
  const s5 = await scene(b, 'plain', `http://127.0.0.1:${PORT}/s5/v1`);
  ok('自然语言「正确答案是 B」也能解析', s5.got.sel.q1 === 'B', s5.got.sel);

  // 6) 匿名限速：等够时间自动重试
  const s6 = await scene(b, 'free', `http://127.0.0.1:${PORT}/s6/v1`);
  ok('402 限速后按 Retry after 等待并重试成功', s6.got.sel.q1 === 'B', s6.got.sel);
  ok('日志说明在等限速', /匿名限速/.test(s6.got.log),
    s6.got.log.split('\n').filter(l => /限速|等待/.test(l)).join(' / ').slice(0, 140));

  // 7) 诊断按钮：401 场景点一下，要给出「Key 无效」的判断
  const ctx = await b.newContext({ viewport: { width: 1000, height: 900 } });
  const pg = await ctx.newPage();
  await pg.addInitScript(init, {
    pool: [{ id: 'f', name: '诊断', base: `http://127.0.0.1:${PORT}/s1/v1`, key: 'k', model: 'm', enabled: true }],
    quizAuto: false, videoAutoPlay: false, videoNext: false, autopilot: false, pane: 'set'
  });
  await pg.goto(`http://127.0.0.1:${PORT}/diag.html`, { waitUntil: 'load' });
  await pg.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await pg.click('#cwb-s-diag');
  await pg.waitForTimeout(2500);
  const dlog = await pg.evaluate(() => (document.getElementById('cwb-auto-log') || {}).innerText || '');
  ok('诊断给出 HTTP 状态与原始返回', /诊断/.test(dlog) && /失败 · \d+ms/.test(dlog),
    dlog.split('\n').filter(l => /诊断|失败|判断/.test(l)).join(' / ').slice(0, 200));
  ok('诊断判断出 Key 无效', /Key 无效|没权限/.test(dlog), '');
  await ctx.close();

  ok('无 JS 报错', s1.errs.length + s3.errs.length + s4.errs.length === 0,
    [].concat(s1.errs, s3.errs, s4.errs).join('|'));

  await b.close();
  server.close();

  console.log('\n=== 故障诊断测试 ===');
  R.forEach(r => console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))));
  const pass = R.filter(r => r.c).length;
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
