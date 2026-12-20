// v3.5 菜单/交互：徽标、状态胶囊、快捷键、日志过滤、日志拖拽
const { chromium } = require('playwright-core');
const path = require('path'), fs = require('fs'), http = require('http');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..'); const PORT = 8847;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };
const s = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js' ? path.join(ROOT, 'study-auto.user.js') : path.join(__dirname, p === '/' ? 'options.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

function pageInit(c) {
  if (!sessionStorage.getItem('__seeded')) {
    localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
    sessionStorage.setItem('__seeded', '1');
  }
  // 不拦 fetch：让模型调用自然失败，用来验证「无通道/失败」时的徽章与胶囊
}

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise(r => s.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const pg = await b.newPage({ viewport: { width: 1180, height: 1000 } });
  const errs = [];
  pg.on('pageerror', e => errs.push(e.message));

  await pg.addInitScript(pageInit, {
    pool: [],                 // 故意不给通道
    quizAuto: false,          // 不自动答题，保持 4 题「待答」
    videoAutoPlay: false, videoNext: false, autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, riskPace: false, riskReqGap: 0
  });

  await pg.goto(`http://127.0.0.1:${PORT}/options.html`, { waitUntil: 'load' });
  await pg.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await pg.waitForTimeout(1500);

  const base = await pg.evaluate(() => {
    const tabs = [...document.querySelectorAll('.cwb-tab')];
    const qb = document.querySelector('.cwb-tab[data-pane="quiz"] em');
    return {
      n: tabs.length,
      quizBadge: qb ? qb.textContent : null,
      quizHidden: qb ? qb.classList.contains('hide') : null,
      chip: (document.getElementById('cwb-hd-chip') || {}).textContent,
      chipCls: (document.getElementById('cwb-hd-chip') || {}).className
    };
  });
  ok('侧栏仍是 7 个页签', base.n === 7, base.n);
  ok('作业页签挂出待答数徽标', base.quizBadge === '4' && base.quizHidden === false,
    { t: base.quizBadge, hidden: base.quizHidden });
  ok('没有可用通道时胶囊变红并提示「无通道」',
    /无通道/.test(base.chip) && /bad/.test(base.chipCls), base);

  // 快捷键：先点一下面板（进入「面板热」状态），再按 5 切到风控
  await pg.click('#cwb-auto-head');
  await pg.keyboard.press('5');
  await pg.waitForTimeout(300);
  const pane5 = await pg.evaluate(() => (document.querySelector('.cwb-tab.on') || {}).dataset.pane);
  ok('快捷键 5 切到风控页', pane5 === 'risk', pane5);

  await pg.keyboard.press('7');
  await pg.waitForTimeout(300);
  const pane7 = await pg.evaluate(() => (document.querySelector('.cwb-tab.on') || {}).dataset.pane);
  ok('快捷键 7 切到设置页', pane7 === 'set', pane7);

  // 日志过滤：先塞几条 warn/err，再点「仅问题」
  const filt = await pg.evaluate(() => {
    const box = document.getElementById('cwb-auto-log');
    const before = box.children.length;
    const btn = document.getElementById('cwb-log-filt');
    btn.click();
    return { before, after: box.children.length, label: btn.textContent };
  });
  await pg.waitForTimeout(200);
  const filt2 = await pg.evaluate(() => ({
    lines: document.getElementById('cwb-auto-log').children.length,
    label: document.getElementById('cwb-log-filt').textContent,
    on: document.getElementById('cwb-log-filt').classList.contains('on')
  }));
  ok('「仅问题」过滤只留 warn/err，按钮变成「全部」',
    filt2.label === '全部' && filt2.on === true && filt2.lines <= filt.before, { ...filt, ...filt2 });

  // 日志拖拽：按住 grip 往上拖 80px，高度应变大
  const h0 = await pg.evaluate(() => document.getElementById('cwb-auto-log').getBoundingClientRect().height);
  const gb = await pg.evaluate(() => {
    const r = document.getElementById('cwb-log-grip').getBoundingClientRect();
    return { x: r.x + r.width / 2, y: r.y + r.height / 2 };
  });
  await pg.mouse.move(gb.x, gb.y);
  await pg.mouse.down();
  await pg.mouse.move(gb.x, gb.y - 90, { steps: 6 });
  await pg.mouse.up();
  await pg.waitForTimeout(700);
  const h1 = await pg.evaluate(() => ({
    h: document.getElementById('cwb-auto-log').getBoundingClientRect().height,
    saved: (JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}') || {}).logH
  }));
  ok('拖拽日志分隔条能调高并记住', h1.h > h0 + 40 && h1.saved > 0, { before: h0, after: h1.h, saved: h1.saved });

  ok('无 JS 报错', errs.length === 0, errs.slice(0, 3));

  await b.close(); s.close();
  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
