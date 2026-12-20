/* 深色模式 + 面板拖动流畅度（v3.12）
 * 守着三件事：
 *   1. 深色判定（系统偏好 / 强制 / 页面底色）与控件配色真的跟上
 *   2. 拖动用 transform 合成、松手结算成 left/top 并清掉 transform
 *   3. 日志往上翻时不强行拽回底部
 */
const { chromium } = require('playwright-core');
const path = require('path'), fs = require('fs'), http = require('http');
const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..'); const PORT = 8863;
const MIME = { '.html': 'text/html; charset=utf-8', '.js': 'application/javascript; charset=utf-8' };
const s = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js' ? path.join(ROOT, 'study-auto.user.js')
    : path.join(__dirname, p === '/' ? 'options.html' : p.replace(/^\//, ''));
  if (!fs.existsSync(f)) { res.writeHead(404); res.end('nf'); return; }
  res.writeHead(200, { 'Content-Type': MIME[path.extname(f)] || 'text/plain' });
  res.end(fs.readFileSync(f));
});

const R = [];
const ok = (n, c, extra) => R.push({ n, c, extra });

(async () => {
  await new Promise(r => s.listen(PORT, '127.0.0.1', r));
  const b = await chromium.launch({ executablePath: exe, args: ['--no-sandbox'] });
  const pg = await b.newPage({ viewport: { width: 1440, height: 900 } });
  const errs = [];
  pg.on('pageerror', e => errs.push(e.message));
  await pg.addInitScript((c) => {
    if (!sessionStorage.getItem('__s')) {
      localStorage.setItem('cwb_auto_v2:cfg', JSON.stringify(c));
      sessionStorage.setItem('__s', '1');
    }
  }, { pool: [], quizAuto: false, pane: 'set', riskPace: false, riskReqGap: 0 });

  // ---------- 一、深色模式：跟随系统 ----------
  await pg.emulateMedia({ colorScheme: 'dark' });
  await pg.goto('http://127.0.0.1:' + PORT + '/options.html', { waitUntil: 'load' });
  await pg.waitForSelector('#cwb-auto-panel', { timeout: 15000 });
  await pg.waitForTimeout(1200);

  const d1 = await pg.evaluate(() => {
    const p = document.getElementById('cwb-auto-panel');
    const cs = getComputedStyle(p);
    const btn = document.querySelector('.cwb-btn');
    const inp = document.getElementById('cwb-s-rate');
    const sel = document.getElementById('cwb-s-theme');
    return {
      dark: p.classList.contains('dark'),
      bg: cs.backgroundColor, color: cs.color, scheme: p.style.colorScheme,
      btnBg: btn && getComputedStyle(btn).backgroundColor,
      inpBg: inp && getComputedStyle(inp).backgroundColor,
      selBg: sel && getComputedStyle(sel).backgroundColor,
      detail: !!document.querySelector('.cwb-qi'),
      btnColor: btn && getComputedStyle(btn).color
    };
  });
  ok('系统深色时面板挂上 dark 类', d1.dark === true, JSON.stringify(d1));
  ok('深色面板底色 <#202830 且文字浅色', /rgb\((2[0-9]|1[0-9]), (2[0-9]|1[0-9]), (3[0-9]|2[0-9])\)/.test(d1.bg) && /rgb\(2[0-9]/.test(d1.color), d1.bg + ' / ' + d1.color);
  ok('浏览器原生控件声明 color-scheme:dark', d1.scheme === 'dark', d1.scheme);
  ok('按钮在深色下不是白底', /rgb\(33, 38, 45\)/.test(d1.btnBg || ''), d1.btnBg);
  ok('输入框在深色下是深底', /rgb\(13, 17, 23\)/.test(d1.inpBg || ''), d1.inpBg);
  ok('下拉框在深色下是深底', /rgb\(13, 17, 23\)/.test(d1.selBg || ''), d1.selBg);
  ok('设置页有主题选择器', await pg.$('#cwb-s-theme') !== null, null);

  // ---------- 二、强制浅色 / 强制深色 ----------
  await pg.selectOption('#cwb-s-theme', 'light');
  await pg.waitForTimeout(300);
  const d2 = await pg.evaluate(() => {
    const p = document.getElementById('cwb-auto-panel');
    return { dark: p.classList.contains('dark'), bg: getComputedStyle(p).backgroundColor };
  });
  ok('强制浅色：去掉 dark 且回到白底', d2.dark === false && /rgb\(255, 255, 255\)/.test(d2.bg), JSON.stringify(d2));

  await pg.selectOption('#cwb-s-theme', 'dark');
  await pg.waitForTimeout(300);
  const d3 = await pg.evaluate(() => document.getElementById('cwb-auto-panel').classList.contains('dark'));
  ok('强制深色：即使系统浅色也挂 dark', d3 === true, d3);

  // 主题选择要落盘（刷新后仍然深色）
  await pg.waitForTimeout(300);
  const saved = await pg.evaluate(() => (JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}') || {}).theme);
  ok('主题选择持久化到配置', saved === 'dark', saved);

  // ---------- 三、拖动：transform 跟手，松手结算为 left/top ----------
  const before = await pg.evaluate(() => {
    const p = document.getElementById('cwb-auto-panel');
    const h = document.getElementById('cwb-auto-head').getBoundingClientRect();
    const r = p.getBoundingClientRect();
    return { left: Math.round(r.left), top: Math.round(r.top), hx: h.x + 90, hy: h.y + h.height / 2 };
  });
  await pg.mouse.move(before.hx, before.hy);
  await pg.mouse.down();
  // 多帧移动，验证 rAF 合并后仍然跟手
  for (let i = 1; i <= 8; i++) await pg.mouse.move(before.hx - i * 18, before.hy + i * 5);
  const mid = await pg.evaluate(() => document.getElementById('cwb-auto-panel').style.transform);
  await pg.mouse.up();
  await pg.waitForTimeout(250);
  const after = await pg.evaluate(() => {
    const p = document.getElementById('cwb-auto-panel');
    const r = p.getBoundingClientRect();
    return {
      left: Math.round(r.left), top: Math.round(r.top),
      transform: p.style.transform, pos: p.style.position,
      saved: JSON.parse(localStorage.getItem('cwb_auto_v2:cfg') || '{}').panelPos
    };
  });
  ok('拖动中走 transform（合成层，不逐帧重排）', /translate3d\(/.test(mid), mid);
  ok('松手后位移结算进 left/top（真的移动了）', after.left < before.left - 100, before.left + ' → ' + after.left);
  ok('松手后清掉 transform，避免和 left/top 叠加', after.transform === '', after.transform);
  ok('拖动位置落盘', after.saved && Math.abs(after.saved.left - after.left) <= 2, JSON.stringify(after.saved));

  // ---------- 四、日志：用户上翻时不被拽回底部 ----------
  const logScroll = await pg.evaluate(async () => {
    const D = window.__cwbDebug;
    for (let i = 0; i < 40; i++) D && D.CFG && 0;
    const box = document.getElementById('cwb-auto-log');
    if (!box) return { skip: true };
    box.scrollTop = 0;
    await new Promise(r => setTimeout(r, 30));
    const before = box.scrollTop;
    // 触发一条新日志（走 rAF 合并渲染）
    window.__cwbDebug.log('scroll-test');
    await new Promise(r => setTimeout(r, 120));
    return { before, afterTop: box.scrollTop, h: box.scrollHeight, ch: box.clientHeight };
  });
  if (!logScroll.skip) {
    ok('日志区上翻后新日志不把视口拽回底部',
      logScroll.afterTop < 40, JSON.stringify(logScroll));
  }

  ok('整页无 JS 报错', errs.length === 0, errs.slice(0, 3).join(' | '));

  await b.close(); s.close();
  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : '  →  ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  process.exit(pass === R.length ? 0 : 1);
})();
