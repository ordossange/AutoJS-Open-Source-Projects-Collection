// 字体反爬自动解码：DOM 是「埏堚埉」，字体画出来是「理想实」，脚本要能还原成真字再作答
const { chromium } = require('playwright-core');
const path = require('path');
const fs = require('fs');
const http = require('http');

const exe = '/home/zpoz/.cache/ms-playwright/chromium-1255/chrome-linux64/chrome';
const ROOT = path.join(__dirname, '..');
const PORT = 8853;

// obf.ttf 是 16MB 的可再生产物（tools/mkfont.py 用系统 NotoSansCJK 造），不进仓库。
// 缺失时自动重建，避免「跑测试前先手工生成」这种隐性步骤。
const FONT = path.join(__dirname, '.tmp', 'obf.ttf');
if (!fs.existsSync(FONT)) {
  fs.mkdirSync(path.dirname(FONT), { recursive: true });
  console.log('obf.ttf 缺失，正在用 tools/mkfont.py 重建…');
  require('child_process').execSync('python3 tools/mkfont.py "' + FONT + '"', { cwd: ROOT, stdio: 'inherit' });
}

const MIME = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'application/javascript; charset=utf-8',
  '.ttf': 'font/ttf'
};

const server = http.createServer((req, res) => {
  const p = req.url.split('?')[0];
  const f = p === '/study-auto.user.js'
    ? path.join(ROOT, 'study-auto.user.js')
    : p === '/obf.ttf'
      ? path.join(__dirname, '.tmp', 'obf.ttf')
      : path.join(__dirname, p === '/' ? 'font.html' : p.replace(/^\//, ''));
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
  window.__prompts = [];
  window.fetch = function (u, o) {
    if (String(u).includes('fake.local')) {
      let prompt = '';
      try { prompt = JSON.parse(o.body).messages[1].content; } catch (e) {}
      window.__prompts.push(prompt);

      const map = {};
      prompt.split('\n').forEach(l => {
        const m = l.match(/^([A-H])\.\s*(.+)$/);
        if (m) map[m[1]] = m[2].trim();
      });
      const pick = (want) => {
        for (const k of Object.keys(map)) if (map[k].includes(want)) return k;
        return 'A';
      };

      // 只有题干被正确还原成「理想的实现…」才答得出「脚踏实地」，
      // 拿到怪字就答错 —— 这条断言直接证明解码生效
      const content = /理想的实现/.test(prompt)
        ? JSON.stringify({ answer: pick('脚踏实地'), reason: 'decoded' })
        : JSON.stringify({ answer: /404/.test(prompt) ? pick('资源未找到') : pick('__never__'), reason: 'garbled' });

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
  const page = await b.newPage({ viewport: { width: 1200, height: 980 } });
  const errs = [];
  page.on('pageerror', e => errs.push(e.message));

  await page.addInitScript(pageInit, {
    pool: [{ id: 'f', name: 'mock', base: 'http://fake.local/v1', key: 'k', model: 'm', enabled: true }],
    quizAuto: true, quizAutoSubmit: false, videoAutoPlay: false, videoNext: false,
    autopilot: false, pane: 'quiz', riskPace: false, riskReqGap: 0, answerMode: 'fast', judgeOnTie: false,
    garbleGuard: true, garbleDecode: true
  });

  await page.goto(`http://127.0.0.1:${PORT}/font.html`, { waitUntil: 'load' });
  await page.waitForSelector('#cwb-auto-panel', { timeout: 20000 });
  await page.waitForTimeout(12000);

  const got = await page.evaluate(() => ({
    sel: window.__sel,
    prompts: window.__prompts || [],
    log: (document.getElementById('cwb-auto-log') || {}).innerText || '',
    qlist: (document.getElementById('cwb-q-list') || {}).innerText || '',
    fonts: (() => { try { const a = []; document.fonts.forEach(f => a.push(f.family + ':' + f.status)); return a; } catch (e) { return ['err']; } })()
  }));

  const p1 = got.prompts.find(p => /404|埏|理想/.test(p)) || '';
  const pStem = got.prompts.find(p => /埏|理想/.test(p)) || '';

  ok('字体被页面加载', got.fonts.some(f => /ObfTest:loaded/.test(f)), got.fonts);
  ok('发给模型的题干已还原成真字（理想的实现…）', /理想的实现是一个过程/.test(pStem),
    pStem.slice(0, 160));
  ok('题干里不再有替换字（埏/堚/埉）', !/埏|堚|埉|墋/.test(pStem), pStem.slice(0, 120));
  ok('解码后答对了第 1 题（脚踏实地去实践）',
    !!got.sel.q1 && /脚踏实地/.test(got.sel.q1.t), got.sel.q1);
  ok('普通题不受影响（404 → 资源未找到）',
    !!got.sel.q2 && /资源未找到/.test(got.sel.q2.t), got.sel.q2);
  ok('日志报告「字体反爬已解码」', /字体反爬已解码/.test(got.log),
    got.log.split('\n').filter(l => /字体|解码/.test(l)).join(' / '));
  ok('没有走「自动解码没成功」的降级分支', !/自动解码没成功/.test(got.log),
    got.log.split('\n').filter(l => /解码/.test(l)).join(' / '));
  // v3.11.1：选项是正常字体，不能把它们的字算进替换率，否则真反爬会被误判成「换皮字体」
  ok('没被误判成「换皮字体」（选项不计入改动率）', !/换皮字体/.test(got.log),
    got.log.split('\n').filter(l => /换皮|改动率|替换字/.test(l)).join(' / '));
  ok('题目列表显示解码后的题干', /理想的实现/.test(got.qlist), got.qlist.replace(/\n/g, ' | ').slice(0, 200));
  ok('面板无 JS 报错', errs.length === 0, errs.join('|'));

  await page.screenshot({ path: path.join(__dirname, '.tmp', 'shot-font.png') });
  console.log('fonts=' + JSON.stringify(got.fonts));
  console.log('prompt0=' + (p1 || '').replace(/\s+/g, ' ').slice(0, 200));
  await b.close();
  server.close();

  let pass = 0;
  R.forEach(r => { if (r.c) pass++; console.log((r.c ? 'PASS ' : 'FAIL ') + r.n + (r.c ? '' : ' → ' + JSON.stringify(r.extra))); });
  console.log('\n' + pass + '/' + R.length + ' 通过');
  if (pass !== R.length) console.log('\n--- 日志 ---\n' + got.log + '\n--- 列表 ---\n' + got.qlist);
  process.exit(pass === R.length ? 0 : 1);
})();
