/**
 * Mobile-friendly AutoJs6 installation & setup page served at http://<mac-ip>:19530/phone
 * Allows grabbing the single-file script or project zip onto Redmi K50 over Wi-Fi without USB.
 */
export function renderPhoneSetupHtml({ macIp, httpPort, reversePort, singleJsText }) {
  const safeIp = String(macIp || '127.0.0.1');
  const escapedCode = String(singleJsText || '')
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');

  return `<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1" />
  <title>Redmi K50 · AutoJs6 镜像脚本安装</title>
  <style>
    :root { color-scheme: dark; }
    body {
      margin: 0; font-family: -apple-system, BlinkMacSystemFont, "PingFang SC", sans-serif;
      background: #0b0f19; color: #e2e8f0; padding: 18px; line-height: 1.55;
    }
    .card {
      background: #131a2a; border: 1px solid #24304a; border-radius: 14px;
      padding: 16px; margin-bottom: 14px;
    }
    h1 { font-size: 20px; margin: 0 0 6px; color: #f8fafc; }
    h2 { font-size: 15px; margin: 0 0 8px; color: #f8fafc; }
    .sub { color: #94a3b8; font-size: 13px; margin-bottom: 12px; }
    .btn {
      display: block; width: 100%; box-sizing: border-box; text-align: center;
      padding: 12px 14px; border-radius: 10px; border: 0; font-size: 15px; font-weight: 600;
      text-decoration: none; cursor: pointer; margin-top: 8px;
    }
    .btn-primary { background: #2563eb; color: #fff; }
    .btn-emerald { background: #059669; color: #fff; }
    .btn-ghost { background: #1e293b; color: #e2e8f0; border: 1px solid #334155; }
    code { background: #1e293b; padding: 2px 6px; border-radius: 6px; color: #38bdf8; }
    ol { margin: 8px 0 0; padding-left: 20px; color: #cbd5e1; font-size: 14px; }
    li { margin-bottom: 6px; }
    #copyTip { color: #34d399; font-size: 13px; margin-top: 8px; min-height: 18px; }
  </style>
</head>
<body>
  <div class="card">
    <h1>Redmi K50 · AutoJs6 镜像脚本</h1>
    <div class="sub">当前 Mac 局域网地址：<code>${safeIp}:${httpPort}</code>（反向端口 <code>${reversePort}</code>）</div>
    <a class="btn btn-primary" href="/download/k50-mirror-single.js" download="k50-mirror-single.js">下载单文件脚本（推荐，直接导入运行）</a>
    <a class="btn btn-ghost" href="/download/k50-mirror-autojs6.zip" download="k50-mirror-autojs6.zip">下载完整工程包 (.zip)</a>
    <button class="btn btn-emerald" id="copyBtn">一键复制全部脚本代码</button>
    <div id="copyTip"></div>
  </div>

  <div class="card">
    <h2>3 步在 Redmi K50 上运行</h2>
    <ol>
      <li>在 <b>AutoJs6</b> 中导入下载好的 <code>k50-mirror-single.js</code>（或新建脚本粘贴上面复制的代码）。</li>
      <li>点击运行后，在手机界面里依次开启：<b>无障碍服务</b>、<b>悬浮窗</b>、<b>截屏权限</b>；如已开启 <b>Shizuku</b>，点击“检测并提权”可免除每次截屏弹窗并解锁物理电源/音量键。</li>
      <li>点击 <b>启动镜像服务</b>，回到 Mac 端“K50 手机镜像”窗口即可自动发现并镜像操控。</li>
    </ol>
  </div>

  <textarea id="rawCode" style="position:fixed;left:-9999px;top:-9999px;" readonly>${escapedCode}</textarea>
  <script>
    document.getElementById('copyBtn').addEventListener('click', async function () {
      var ta = document.getElementById('rawCode');
      var tip = document.getElementById('copyTip');
      try {
        await navigator.clipboard.writeText(ta.value);
        tip.textContent = '已复制脚本代码，请打开 AutoJs6 新建文件粘贴运行';
      } catch (e) {
        ta.select();
        document.execCommand('copy');
        tip.textContent = '已尝试复制，如未成功请点击上方“下载单文件脚本”';
      }
    });
  </script>
</body>
</html>`;
}
