// v2.7 增强功能测试：解除粘贴限制 / 解析回填 / 课件打包 ZIP / 验证码守卫
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
try { fs.mkdirSync(path.join(__dirname, '.tmp'), { recursive: true }); } catch (e) {}
const http = require('http');
const { execSync } = require('child_process');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8799;

const MIME = { '.html': 'text/html; charset=utf-8', '.pdf': 'application/pdf', '.pptx': 'application/octet-stream' };

function startServer() {
  return new Promise((resolve) => {
    const s = http.createServer((req, res) => {
      const p = req.url.split('?')[0];
      if (p.startsWith('/files/')) {
        const name = path.basename(p);
        res.writeHead(200, { 'Content-Type': MIME[path.extname(name)] || 'application/octet-stream' });
        res.end(Buffer.from('FAKE-FILE-' + name + '-' + 'x'.repeat(500)));
        return;
      }
      const file = path.join(__dirname, p === '/' ? 'v27.html' : p.replace(/^\//, ''));
      if (!fs.existsSync(file)) { res.writeHead(404); res.end('nf'); return; }
      res.writeHead(200, { 'Content-Type': MIME[path.extname(file)] || 'text/html; charset=utf-8' });
      res.end(fs.readFileSync(file));
    });
    s.listen(PORT, '127.0.0.1', () => resolve(s));
  });
}

const openPane = (page, name) => page.evaluate(n => {
  const t = document.querySelector('.cwb-tab[data-pane="' + n + '"]');
  if (t) t.click();
}, name);

(async () => {
  const server = await startServer();
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const page = await b.newPage({ viewport: { width: 1200, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));

  const code = fs.readFileSync(path.join(ROOT, 'study-auto.user.js'), 'utf8');
  await page.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));

  await page.addInitScript(() => {
    // 拦下载：只记录 blob 内容，不真写磁盘（沙箱里 playwright 的下载目录不可写）
    window.__blobs = [];
    const origCreate = URL.createObjectURL.bind(URL);
    URL.createObjectURL = function (b) { window.__blobs.push(b); return origCreate(b); };
    const origClick = HTMLAnchorElement.prototype.click;
    HTMLAnchorElement.prototype.click = function () {
      if (this.download) { window.__dlName = this.download; return; }
      return origClick.apply(this, arguments);
    };
    try {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'f', name: 'f', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
        unlockPaste: true, guardOn: true, examMode: true, answerTip: true, autoNextQuestion: true, paused: false,
        riskPace: false, riskReqGap: 0
      }));
    } catch (e) {}
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        window.__modelCalls = (window.__modelCalls || 0) + 1;
        const body = JSON.parse(o && o.body || '{}');
        const p = body.messages && body.messages[1] ? body.messages[1].content : '';
        const ans = /404/.test(p) ? ['B'] : ['SYN+ACK'];
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ans, reason: 'mock 解析' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  const R = [];
  const ok = (n, c, extra) => R.push({ n, c, extra });

  await page.goto(`http://127.0.0.1:${PORT}/v27.html`, { waitUntil: 'load' });
  await page.waitForTimeout(6500);

  // 1) 粘贴 / 复制限制是否被解除
  const paste = await page.evaluate(() => {
    const ta = document.getElementById('blank');
    ta.focus();
    const ev = new Event('paste', { bubbles: true, cancelable: true });
    ta.dispatchEvent(ev);
    const copyEv = new Event('copy', { bubbles: true, cancelable: true });
    document.body.dispatchEvent(copyEv);
    const ctx = new MouseEvent('contextmenu', { bubbles: true, cancelable: true });
    document.body.dispatchEvent(ctx);
    const cs = getComputedStyle(ta);
    return {
      pasteDefaultPrevented: ev.defaultPrevented,
      pageHandlerRan: !!window.__pasteBlocked,
      copyDefaultPrevented: copyEv.defaultPrevented,
      ctxDefaultPrevented: ctx.defaultPrevented,
      userSelect: cs.userSelect || cs.webkitUserSelect
    };
  });
  ok('粘贴不被页面拦截', paste.pasteDefaultPrevented === false && paste.pageHandlerRan === false, paste);
  ok('复制不被页面拦截', paste.copyDefaultPrevented === false, paste.copyDefaultPrevented);
  ok('右键不被页面拦截', paste.ctxDefaultPrevented === false, paste.ctxDefaultPrevented);
  ok('文本可选中', /text/.test(paste.userSelect), paste.userSelect);

  // 2) 解析回填
  const tips = await page.evaluate(() => {
    const t = [...document.querySelectorAll('[data-cwb-tip]')].map(e => e.textContent);
    const filled = document.getElementById('blank').value;
    const picked = [...document.querySelectorAll('#q1 li')].findIndex(li => li.className.includes('on'));
    return { tips: t, filled, picked };
  });
  ok('解析标签贴到题目旁', tips.tips.length >= 1, tips.tips);
  ok('填空题已填入答案', /SYN/i.test(tips.filled), tips.filled);

  // 2.5) 再点一次「读题并作答」：解析标签已贴，不应重复烧 token
  const callsBefore = await page.evaluate(() => window.__modelCalls || 0);
  await openPane(page, 'quiz');
  await page.click('#cwb-q-run');
  await page.waitForTimeout(2500);
  const again = await page.evaluate(() => ({
    calls: window.__modelCalls || 0,
    tips: document.querySelectorAll('[data-cwb-tip]').length
  }));
  ok('重复点作答不重复请求模型', again.calls === callsBefore, { before: callsBefore, after: again.calls });
  ok('解析标签不重复叠加', again.tips === 2, again.tips);

  // 2.6) 总进度：答题计数与进度条宽度
  const prog = await page.evaluate(() => ({
    q: document.getElementById('cwb-prog-q').textContent,
    pct: document.getElementById('cwb-prog-pct').textContent,
    w: document.getElementById('cwb-prog-fill').style.width,
    pane: document.querySelector('.cwb-tab.on').dataset.pane
  }));
  ok('答题进度显示 2/2', /答题\s*2\/2/.test(prog.q), prog.q);
  ok('总进度条已推进', parseFloat(prog.w) > 0, prog.w);
  ok('侧栏 tab 高亮跟随切换', prog.pane === 'quiz', prog.pane);

  // 3) 课件扫描 + 打包 ZIP
  await openPane(page, 'mat');
  await page.click('#cwb-mat-scan');
  await page.waitForTimeout(400);
  const rows = await page.evaluate(() => document.querySelectorAll('#cwb-mat-box .cwb-qrow').length);
  ok('扫到 2 个附件', rows === 2, rows);

  await page.click('#cwb-mat-zip');
  await page.waitForTimeout(3000);
  const got = await page.evaluate(async () => {
    const b = window.__blobs[window.__blobs.length - 1];
    if (!b) return null;
    const ab = await b.arrayBuffer();
    const u8 = new Uint8Array(ab);
    let s = '';
    for (let i = 0; i < u8.length; i++) s += String.fromCharCode(u8[i]);
    return { name: window.__dlName || 'out.zip', b64: btoa(s), size: u8.length };
  });
  ok('触发打包下载', !!got && got.size > 0, got && { name: got.name, size: got.size });
  const out = path.join(__dirname, '.tmp', 'v27-pack.zip');
  if (got) fs.writeFileSync(out, Buffer.from(got.b64, 'base64'));
  const listing = execSync(`python3 -c "import zipfile;print('\\n'.join(zipfile.ZipFile('${out}').namelist()))"`).toString();
  ok('ZIP 含 2 个课件', /(lecture1.pdf|第一章讲义.pdf)/.test(listing) && /(slides.pptx|课件.pptx)/.test(listing), listing.replace(/\n/g,' | '));
  ok('ZIP 含题库导出', /题库_/.test(listing), listing.replace(/\n/g,' | '));
  const unzOk = execSync(`python3 -c "import zipfile;z=zipfile.ZipFile('${out}');print(z.testzip() or 'OK')"`).toString().trim();
  ok('ZIP 结构完整', unzOk === 'OK', unzOk);

  // 4) 题库导出条数
  const bankN = await page.evaluate(() => (document.getElementById('cwb-bank-n') || {}).textContent);
  ok('题库计数 > 0', parseInt(bankN || '0', 10) >= 1, bankN);

  // 5) 考试模式未答统计
  await openPane(page, 'quiz');
  await page.click('#cwb-exam-check');
  await page.waitForTimeout(300);
  const logTxt = await page.evaluate(() => document.getElementById('cwb-auto-log').textContent);
  ok('考试模式给出未答统计', /未答\s*\d+\s*题/.test(logTxt), (logTxt.match(/本页.*?题/) || [''])[0]);

  // 6) 验证码守卫
  await page.goto(`http://127.0.0.1:${PORT}/guard.html`, { waitUntil: 'load' });
  await page.waitForTimeout(4500);
  const guard = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}');
    const log = (document.getElementById('cwb-auto-log') || {}).textContent || '';
    return { paused: !!cfg.paused, log: /验证码|已暂停/.test(log) };
  });
  ok('验证码页自动暂停', guard.paused === true, guard);
  ok('守卫写入日志', guard.log === true, guard.log);

  ok('无页面异常', errs.length === 0, errs);

  console.log('\n=== v2.7 测试结果 ===');
  let pass = 0;
  R.forEach(r => {
    console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : '  → ' + JSON.stringify(r.extra)));
    if (r.c) pass++;
  });
  console.log(`\n${pass}/${R.length} 通过`);

  await b.close();
  server.close();
  process.exit(pass === R.length ? 0 : 1);
})();
