/* 向 tools/cx-login.js 常驻浏览器发一条命令，等回执
 * 用法：
 *   node tools/cx-rpc.js '{"cmd":"text"}'
 *   node tools/cx-rpc.js --cfg tools/cx-cfg.json     ← 便捷模式：把配置写进当前页的 localStorage
 * 为什么要 --cfg：手写 'localStorage.setItem(...)' 要套三层引号，抄错一个反斜杠就是静默失败。
 */
const fs = require('fs');
const path = require('path');
const CMD = path.join(__dirname, '.cx-cmd.json');
const RES = path.join(__dirname, '.cx-cmd-result.json');

const arg = process.argv[2] || '{}';
let cmd;
if (arg === '--cfg') {
  // 直接把 JSON 文件内容当字符串塞进页面，不做任何手工转义
  const file = path.resolve(__dirname, '..', process.argv[3] || 'tools/cx-cfg.json');
  const raw = fs.readFileSync(file, 'utf8');
  JSON.parse(raw);   // 先自己解析一次，坏 JSON 在这里就炸，不会带着坏配置进页面
  const code = 'localStorage.setItem("cwb_auto_v2:cfg",' + JSON.stringify(raw) + ');'
    // 延迟 reload：立刻 reload 会销毁执行上下文，回执还没落盘就断了，看起来像命令失败
    + 'setTimeout(function(){location.reload();},400);1';
  cmd = { cmd: 'eval', code: code, waitMs: 60000 };
  console.error('即将写入配置并重载：' + file);
} else {
  cmd = JSON.parse(arg);
}
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

(async () => {
  try { fs.unlinkSync(RES); } catch (e) {}
  fs.writeFileSync(CMD, JSON.stringify(cmd));
  const t0 = Date.now();
  while (Date.now() - t0 < (cmd.waitMs || 60000)) {
    await sleep(300);
    if (!fs.existsSync(RES)) continue;
    try {
      const j = JSON.parse(fs.readFileSync(RES, 'utf8'));
      console.log(JSON.stringify(j, null, 1));
      process.exit(0);
    } catch (e) { /* 半截写入，再等等 */ }
  }
  console.log(JSON.stringify({ ok: false, err: 'timeout waiting rpc' }));
  process.exit(1);
})();
