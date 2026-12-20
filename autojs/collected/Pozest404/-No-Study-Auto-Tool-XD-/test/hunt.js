// v2.9：全自动找视频（视频猎人）+ 免费通道批量导入 + 模型 ID 自动探测 + 妙悟支持
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8801;

function startServer() {
  return new Promise((resolve) => {
    const s = http.createServer((req, res) => {
      const p = req.url.split('?')[0];
      const cors = {
        'Access-Control-Allow-Origin': '*',
        'Access-Control-Allow-Headers': '*',
        'Access-Control-Allow-Methods': 'GET,POST,OPTIONS'
      };
      if (req.method === 'OPTIONS') { res.writeHead(204, cors); res.end(); return; }

      // 假模型服务：/v1/models
      if (p === '/v1/models') {
        res.writeHead(200, Object.assign({ 'Content-Type': 'application/json' }, cors));
        res.end(JSON.stringify({
          data: [
            { id: 'miaowu-embed-large' },
            { id: 'miaowu-chat' },
            { id: 'miaowu-chat-flash:free' },
            { id: 'miaowu-rerank' }
          ]
        }));
        return;
      }
      if (p === '/v1/chat/completions') {
        res.writeHead(200, Object.assign({ 'Content-Type': 'application/json' }, cors));
        res.end(JSON.stringify({
          choices: [{ message: { content: '{"answer":["A"],"reason":"mock"}' } }]
        }));
        return;
      }

      const file = path.join(__dirname, p === '/' ? 'hunt.html' : p.replace(/^\//, ''));
      if (!fs.existsSync(file)) { res.writeHead(404); res.end('nf'); return; }
      const type = file.endsWith('.js') ? 'application/javascript; charset=utf-8'
        : 'text/html; charset=utf-8';
      res.writeHead(200, { 'Content-Type': type });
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
  const b = await chromium.launch({
    executablePath: exe,
    args: ['--no-sandbox', '--autoplay-policy=no-user-gesture-required']
  });
  const page = await b.newPage({ viewport: { width: 1200, height: 900 } });
  const errs = [];
  page.on('pageerror', e => errs.push('PAGEERROR: ' + e.message));

  const code = fs.readFileSync(path.join(ROOT, 'study-auto.user.js'), 'utf8');
  await page.route('**/study-auto.user.js', r => r.fulfill({ status: 200, contentType: 'application/javascript', body: code }));

  await page.addInitScript(() => {
    try {
      // reload 时 addInitScript 会再跑一遍，用 sessionStorage 标记只播种一次
      if (sessionStorage.getItem('__seeded')) return;
      sessionStorage.setItem('__seeded', '1');
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify({
        pool: [], quizAuto: false, videoAutoPlay: true, videoNext: true,
        videoMute: true, crossFrame: false, paused: false, pane: 'course'
      }));
    } catch (e) {}
  });

  const R = [];
  const ok = (n, c, extra) => R.push({ n, c, extra });

  await page.goto(`http://127.0.0.1:${PORT}/hunt.html`, { waitUntil: 'load' });
  await page.waitForTimeout(7000);

  // ---- 1) 视频猎人：页面初始没有 video，只有「开始学习」----
  const hunt = await page.evaluate(() => {
    const v = document.querySelector('#v');
    const log = (document.getElementById('cwb-auto-log') || {}).innerText || '';
    return {
      started: window.__started || 0,
      hasVideo: !!v,
      muted: v ? v.muted : null,
      deleted: window.__deleted,
      reset: window.__reset,
      log: log
    };
  });
  ok('无视频时自动点了「开始学习」', hunt.started >= 1, hunt.started);
  ok('点完视频已出现并被接管', hunt.hasVideo === true, hunt.hasVideo);
  ok('接管后已静音', hunt.muted === true, hunt.muted);
  ok('没有误点「删除课程」', hunt.deleted === false, hunt.deleted);
  ok('没有误点「重置进度」', hunt.reset === false, hunt.reset);
  ok('日志里有「自己找视频」记录', /自己找视频/.test(hunt.log), (hunt.log.match(/自己找视频[^\n]*/) || [''])[0]);

  // ---- 2) 一键导入全部免费通道，妙悟必须在列 ----
  await openPane(page, 'set');
  await page.waitForTimeout(300);
  await page.click('#cwb-pool-free');
  await page.waitForTimeout(600);

  const pool = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}');
    return {
      n: (cfg.pool || []).length,
      names: (cfg.pool || []).map(p => p.name),
      miaowu: (cfg.pool || []).find(p => /妙悟/.test(p.name || '')) || null,
      poll: (cfg.pool || []).find(p => /Pollinations/.test(p.name || '')) || null,
      first: (cfg.pool || [])[0] || null,
      cards: document.querySelectorAll('.cwb-prov').length
    };
  });
  ok('导入后通道数 >= 19', pool.n >= 19, pool.n);
  ok('妙悟 AI 已在通道列表', !!pool.miaowu, pool.miaowu && pool.miaowu.name);
  ok('妙悟不预填瞎猜的域名（留空待填）', !!(pool.miaowu && pool.miaowu.base === '' && pool.miaowu.needBase === true),
    pool.miaowu && pool.miaowu.base);
  ok('Pollinations 免 Key 通道在池里', !!(pool.poll && pool.poll.noKey === true), pool.poll && pool.poll.base);
  ok('免 Key 通道排在第一位', !!(pool.first && /免 Key/.test(pool.first.name || '')), pool.first && pool.first.name);
  ok('面板渲染了全部通道卡片', pool.cards === pool.n, pool.cards + '/' + pool.n);

  // ---- 3) 自动探测模型 ID：把妙悟指向本地假服务，应选到免费模型 ----
  await page.evaluate((port) => {
    const key = 'cwb_auto_v2:cfg';
    const cfg = JSON.parse(localStorage.getItem(key) || '{}');
    const m = cfg.pool.find(p => /妙悟/.test(p.name || ''));
    m.base = 'http://127.0.0.1:' + port + '/v1';
    m.key = 'sk-test';
    m.model = '';
    // 其余通道清掉，避免探测时打外网
    cfg.pool = [m];
    localStorage.setItem(key, JSON.stringify(cfg));
  }, PORT);
  await page.reload({ waitUntil: 'load' });
  await page.waitForTimeout(4500);
  await openPane(page, 'set');
  await page.waitForTimeout(300);
  await page.click('#cwb-pool-probe');
  await page.waitForTimeout(3000);

  const probe = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}');
    const inputs = [...document.querySelectorAll('.cwb-prov .cwb-in')];
    return {
      model: (cfg.pool[0] || {}).model,
      base: (cfg.pool[0] || {}).base,
      uiModel: inputs.filter(i => i.getAttribute('data-f') === 'model').map(i => i.value),
      log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
    };
  });
  ok('探测后自动填入模型 ID', probe.model === 'miaowu-chat-flash:free', probe.model);
  ok('探测结果同步回输入框', probe.uiModel[0] === 'miaowu-chat-flash:free', probe.uiModel);
  ok('探测日志有记录', /探测|→/.test(probe.log), (probe.log.match(/✓[^\n]*/) || [''])[0]);

  // ---- 4) 批量粘贴导入 ----
  await page.fill('#cwb-import-txt', [
    '我的中转|http://127.0.0.1:' + PORT + '/proxy/v1|sk-REDACTED|qwen2.5-7b',
    '# 注释行忽略',
    'http://127.0.0.1:' + PORT + '/proxy/v1'
  ].join('\n'));
  await page.click('#cwb-pool-import');
  await page.waitForTimeout(600);

  const bulk = await page.evaluate(() => {
    const cfg = JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}');
    return {
      n: cfg.pool.length,
      last: cfg.pool[cfg.pool.length - 1],
      log: (document.getElementById('cwb-auto-log') || {}).innerText || ''
    };
  });
  ok('批量导入新增 1 个通道', bulk.n === 2, bulk.n);
  ok('批量导入解析出名称/Key/模型',
    bulk.last && bulk.last.name === '我的中转' && bulk.last.key === 'sk-REDACTED'
    && bulk.last.model === 'qwen2.5-7b',
    JSON.stringify(bulk.last));
  ok('重复 base 被跳过', /跳过 1 个/.test(bulk.log), (bulk.log.match(/批量导入[^\n]*/) || [''])[0]);

  // ---- 5) 免 Key 通道：徽章 + 一键实测 ----
  await page.evaluate((port) => {
    const key = 'cwb_auto_v2:cfg';
    const cfg = JSON.parse(localStorage.getItem(key) || '{}');
    cfg.pool = [{
      id: 'pollinations', name: 'Pollinations（免 Key）',
      base: 'http://127.0.0.1:' + port + '/v1', key: '', model: 'openai',
      noKey: true, enabled: true
    }];
    localStorage.setItem(key, JSON.stringify(cfg));
  }, PORT);
  await page.reload({ waitUntil: 'load' });
  await page.waitForTimeout(4000);
  await openPane(page, 'set');
  await page.waitForTimeout(300);

  const badge = await page.evaluate(() => {
    const b = document.querySelector('.cwb-prov .p-state');
    return { text: b ? b.textContent : null, cls: b ? b.className : null };
  });
  ok('免 Key 通道显示「免 Key」徽章而不是「缺 Key」', /免\s*Key/.test(badge.text || ''), badge);

  await page.click('#cwb-pool-nokey');
  await page.waitForTimeout(2500);
  const nk = await page.evaluate(() => ({
    log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
    badge: (document.querySelector('.cwb-prov .p-state') || {}).textContent
  }));
  ok('一键实测免 Key 通道可用', /免 Key 可用/.test(nk.log), (nk.log.match(/[✓✗][^\n]*免 Key[^\n]*/) || [''])[0]);
  ok('测完徽章带上成功次数', /免\s*Key\s*·\s*1/.test(nk.badge || ''), nk.badge);

  ok('无 JS 运行时错误', errs.length === 0, errs.slice(0, 3));

  // 输出
  let pass = 0;
  for (const r of R) {
    console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : '  →  ' + JSON.stringify(r.extra)));
    if (r.c) pass++;
  }
  console.log('\n' + pass + '/' + R.length + ' 通过');
  console.log('JS 错误: ' + (errs.length ? errs.join(' | ') : '无'));

  await b.close();
  server.close();
  process.exit(pass === R.length ? 0 : 1);
})();
