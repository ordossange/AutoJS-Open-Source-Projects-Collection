// 两个不同 origin 的静态服务：127.0.0.1:8711 父页 / localhost:8712 目录+视频子页
const http = require('http');
const fs = require('fs');
const path = require('path');

const ROOT = __dirname;

const parentHtml = `<!DOCTYPE html>
<html lang="zh-CN"><head><meta charset="utf-8">
<title>数据结构与算法 - 学习中心</title>
<style>
body{margin:0;font:14px/1.6 -apple-system,"PingFang SC",sans-serif;background:#f6f8fa;color:#1f2328}
.top{padding:14px 18px;background:#fff;border-bottom:1px solid #d0d7de}
.course-name{font-size:16px;font-weight:600}
.wrap{padding:14px 18px}
iframe{width:100%;height:620px;border:1px solid #d0d7de;border-radius:10px;background:#fff}
</style></head>
<body>
<div class="top"><div class="course-name">数据结构与算法</div>
<div style="font-size:12px;color:#8b949e">跨域 iframe 演示：目录与视频都在 localhost:8712</div></div>
<div class="wrap">
  <iframe id="fr" src="http://localhost:8712/catalog.html"></iframe>
</div>
<script src="/study-auto.user.js"></script>
</body></html>`;

const childHtml = `<!DOCTYPE html>
<html lang="zh-CN"><head><meta charset="utf-8">
<title>第3讲 栈与队列</title>
<style>
body{margin:0;font:14px/1.6 -apple-system,"PingFang SC",sans-serif;background:#fff;color:#1f2328;padding:10px}
.layout{display:flex;gap:14px}
.side{width:250px;flex:none;border:1px solid #d0d7de;border-radius:10px;padding:8px}
.main{flex:1}
video{width:100%;background:#000;border-radius:8px}
h3{margin:0 0 8px;font-size:13px;color:#57606a}
ul{list-style:none;margin:0;padding:0}
li{display:flex;gap:6px;align-items:center;padding:7px 8px;border-radius:7px;cursor:pointer;font-size:13px}
li:hover{background:#f0f3f6}
li.active{background:#ddf4ff;color:#0969da;font-weight:600}
li .st{width:14px;text-align:center;font-size:11px;color:#8b949e}
li.done .st{color:#2ea043}
</style></head>
<body>
<div class="layout">
  <div class="side">
    <h3>课程目录</h3>
    <ul class="catalog">
      <li class="done"><span class="st">✓</span><span>第1讲 绪论与复杂度分析</span></li>
      <li class="done"><span class="st">✓</span><span>第2讲 线性表</span></li>
      <li class="done active"><span class="st">✓</span><span>第3讲 栈与队列</span></li>
      <li><span class="st">○</span><span>第4讲 树与二叉树</span></li>
      <li><span class="st">○</span><span>第5讲 图</span></li>
      <li><span class="st">○</span><span>第6讲 排序算法</span></li>
    </ul>
  </div>
  <div class="main">
    <video id="v" controls preload="metadata"
      src="https://interactive-examples.mdn.mozilla.net/media/cc0-videos/flower.mp4"></video>
    <div style="margin-top:8px;font-size:12px;color:#8b949e" id="now">当前：第3讲 栈与队列</div>
  </div>
</div>
<script>
window.__jumps = [];
document.querySelectorAll('.catalog li').forEach(function(li,i){
  li.addEventListener('click', function(){
    document.querySelectorAll('.catalog li').forEach(function(x){x.classList.remove('active');});
    li.classList.add('active');
    window.__jumps.push(i);
    document.getElementById('now').textContent = '当前：' + li.innerText.replace(/^[✓○]\\s*/,'');
  });
});
</script>
<script src="/study-auto.user.js"></script>
</body></html>`;

function serve(port, html) {
  return new Promise(res => {
    const s = http.createServer((req, rsp) => {
      if (req.url.startsWith('/study-auto.user.js')) {
        const code = fs.readFileSync(path.join(ROOT, '..', 'study-auto.user.js'));
        rsp.writeHead(200, { 'Content-Type': 'application/javascript' });
        rsp.end(code);
        return;
      }
      rsp.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
      rsp.end(html);
    });
    s.listen(port, port === 8711 ? '127.0.0.1' : '0.0.0.0', () => res(s));
  });
}

module.exports = async function start() {
  const a = await serve(8711, parentHtml);
  const b = await serve(8712, childHtml);
  return { close() { a.close(); b.close(); } };
};

if (require.main === module) {
  module.exports().then(() => console.log('serving 8711 / 8712'));
}
