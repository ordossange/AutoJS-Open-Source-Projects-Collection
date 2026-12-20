// 主控广播：题目和视频都在子帧时，父页面板按钮要能下达到子帧
const { chromium } = require('playwright-core');
const http = require('http');
const fs = require('fs');
const path = require('path');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';

const parentHtml = `<!DOCTYPE html><html lang="zh-CN"><head><meta charset="utf-8">
<title>空壳父页 - 无题无视频</title></head>
<body style="margin:0;font:14px sans-serif">
<div style="padding:12px"><b>父页只有外壳</b>（题目和视频都在 localhost:8716 的子帧里）</div>
<iframe id="fr" src="http://localhost:8716/child.html" style="width:100%;height:700px;border:0"></iframe>
<script src="/study-auto.user.js"></script></body></html>`;

const childHtml = `<!DOCTYPE html><html lang="zh-CN"><head><meta charset="utf-8">
<title>子帧 - 视频与作业</title>
<style>body{margin:0;padding:10px;font:14px/1.6 sans-serif}
video{width:100%;max-width:520px;background:#000;border-radius:8px}
.q{background:#fff;border:1px solid #d0d7de;border-radius:10px;padding:12px;margin-top:12px;max-width:520px}
ul{list-style:none;padding:0;margin:0}li{padding:6px 8px;border:1px solid #e1e4e8;border-radius:6px;margin-bottom:5px}</style>
</head><body>
<video id="v" controls preload="metadata"
 src="https://interactive-examples.mdn.mozilla.net/media/cc0-videos/flower.mp4"></video>
<div class="q" id="q1">
  <h3>1.（单选题）HTTP 协议默认端口是？</h3>
  <ul class="answerList">
    <li><label><input type="radio" name="q1" value="A"> A. 80</label></li>
    <li><label><input type="radio" name="q1" value="B"> B. 443</label></li>
    <li><label><input type="radio" name="q1" value="C"> C. 8080</label></li>
  </ul>
</div>
<script src="/study-auto.user.js"></script></body></html>`;

function serve(port, html, inject) {
  return new Promise(res => {
    const s = http.createServer((req, rsp) => {
      if (inject && req.url.startsWith('/study-auto.user.js')) {
        rsp.writeHead(200, { 'Content-Type': 'application/javascript' });
        rsp.end(fs.readFileSync(path.join(__dirname, '..', 'study-auto.user.js')));
        return;
      }
      rsp.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
      rsp.end(html);
    });
    s.listen(port, '0.0.0.0', () => res(s));
  });
}

const openPane = (page, name) => page.evaluate(n => {
  const t = document.querySelector('.cwb-tab[data-pane="' + n + '"]');
  if (t) t.click();
}, name);

(async () => {
  const a = await serve(8715, parentHtml, true);
  const b = await serve(8716, childHtml, true);

  const br = await chromium.launch({ executablePath: exe, args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required'] });
  const ctx = await br.newContext({ viewport: { width: 1280, height: 900 } });
  const errs = [];
  ctx.on('page', p => p.on('pageerror', e => errs.push('PAGEERROR: ' + e.message)));

  await ctx.addInitScript(() => {
    try {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [{ id: 'fake', name: 'fake', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
        quizAuto: false, videoAutoPlay: false, videoNext: false, videoRate: 2,
        chapterSkip: true, crossFrame: true, paused: false
      }));
    } catch (e) {}
    const rf = window.fetch;
    window.fetch = function (u, o) {
      if (String(u).includes('fake.local')) {
        return Promise.resolve(new Response(JSON.stringify({
          choices: [{ message: { content: JSON.stringify({ answer: ['A'], reason: 'HTTP 默认 80' }) } }]
        }), { status: 200 }));
      }
      return rf.apply(this, arguments);
    };
  });

  const page = await ctx.newPage();
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));
  await page.goto('http://127.0.0.1:8715/p.html', { waitUntil: 'load' });
  await page.waitForTimeout(7000);

  const fr = await (await page.$('#fr')).contentFrame();

  // 父页自己确实没题没视频
  const parentLocal = await page.evaluate(() => ({
    video: document.querySelectorAll('video').length,
    radios: document.querySelectorAll('input[type=radio]').length
  }));

  // 1) 父页点「读题并作答」→ 子帧应被答上
  await openPane(page, 'quiz');
  await page.click('#cwb-q-run');
  await page.waitForTimeout(4000);
  const childAfterQuiz = await fr.evaluate(() => ({
    checked: (document.querySelector('input[name="q1"]:checked') || {}).value || null
  }));

  // 2) 父页点「立即接管当前视频」→ 子帧视频应被接管（倍速 2 + 静音）
  await openPane(page, 'video');
  await page.click('#cwb-v-now');
  await page.waitForTimeout(2500);
  const childAfterVideo = await fr.evaluate(() => {
    const v = document.getElementById('v');
    return { rate: v.playbackRate, muted: v.muted };
  });

  // 3) 父页暂停 → 子帧收到 pause 指令
  await page.click('#cwb-pause');
  await page.waitForTimeout(1200);
  const childLog = await fr.evaluate(() => ({
    panel: !!document.getElementById('cwb-auto-panel')
  }));

  const parentLog = await page.evaluate(() => [...document.querySelectorAll('#cwb-auto-log div')].map(d => d.textContent));

  console.log('父页本地:', JSON.stringify(parentLocal));
  console.log('父页点读题后，子帧答案:', JSON.stringify(childAfterQuiz));
  console.log('父页点接管后，子帧视频:', JSON.stringify(childAfterVideo));
  console.log('子帧是否有面板:', childLog.panel);
  console.log('父页日志:', JSON.stringify(parentLog.slice(-8), null, 2));
  console.log('JS 错误:', errs.length ? errs : '无');

  await page.screenshot({ path: 'test/.tmp/shot-broadcast.png' });
  await br.close(); a.close(); b.close();
})();
