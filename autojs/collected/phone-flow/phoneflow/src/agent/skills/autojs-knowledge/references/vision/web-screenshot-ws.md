# Web 设备截图链路：WS 提交 AutoJS 截图脚本

> `/api/screenshot`（Web 刷新画面）通过 WS 提交 AutoJS 截图脚本，截图经网关文件服务传输。

## 截图链路

```
Web /api/screenshot (src/py-work/web/app.py)
  → WS 提交 AutoJS 截图脚本到设备 (cmd_action.py run, 需 lock owner 或 probe_check)
      AutoJS: requestScreenCapture → captureScreen → compressImage(jpg 85, maxSide 1080)
              → dumpUiHierarchy(可选) → 打包 7z / 直接 PNG → uploadFile 上传网关文件服务 → $p.__result__ 返回文件路径
  → Python 从 Result: 解析 packagePath
  → get-file 下载 7z → py7zr 解压 → 读 cache_dir/capture.jpg → send_file 返回 image/jpeg
```

## AutoJS 截图脚本模板（最终版：直接上传 PNG）

```javascript
"use auto";
function uploadFile(path){
  var url = "http://<网关IP>:8889/modeltest/upload-file";
  var res = http.postMultipart(url, {fileType: "png", fileName: "capture.png", file: open(path)});
  var result = JSON.parse(res.body.string());
  return result.data.filePath;
}
try {
  var tmpImg = "/sdcard/test/capture.png";
  files.remove(tmpImg);
  images.requestScreenCapture();
  images.captureScreen(tmpImg);
  var packagePath = uploadFile(tmpImg);   // 直接上传PNG, 返回网关文件服务唯一路径(/pub/xxx.png)
  files.remove(tmpImg);
  $p.__result__ = {status: "success", data: {packagePath: packagePath}};
} catch(e) {
  $p.__result__ = {status: "error", error: (e.message || String(e))};
}
```

- 每次 upload-file 返回的 filePath 天然唯一（如 `/pub/91868a0c...png`），不会覆盖
- 前端 `<img src="http://<网关IP>:8889/modeltest/get-file?filePath={path}">` 直接展示
- `/api/screenshot` 返回 `{"url": url}`；前端 `refreshScreen()` 改为 fetch 拿 URL 再加载（不能再直接把 `/api/screenshot` 当 img src）

## cmd_action.py run 的 stdout 是 JSON 转义过的

**现象：** `/api/screenshot` 调 `cmd_action.py run` 后，正则 `Result:\s*(\{[\s\S]*\})` 匹配到的 JSON 带反斜杠转义，`json.loads` 报错（`Expecting property name enclosed in double quotes`）。

**正确解析：** 先 `json.loads(r.stdout)` 取 `result.raw`（真实设备日志），再在 raw 上正则提取 `Result:` 后的 JSON：
```python
try:
    _out = json.loads(r.stdout or "{}")
    raw = _out.get("result", {}).get("raw", "") or ""
except Exception:
    raw = r.stdout or ""
m = re.search(r'Result:\s*(\{[\s\S]*\})', raw)
if m:
    rd = json.loads(m.group(1))  # 此时是未转义的真实JSON
    package_path = rd.get("data", {}).get("packagePath", "")
```

## Python 端解析要点（src/py-work/web/app.py api_screenshot）

- 提交脚本前动态取锁 owner：`SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')`，无锁用 `probe_check`（probe-plane 同款逻辑）
- `cmd_action.py run` 无锁时会报 `无权操作，请先 lock`
- 解析返回：`re.search(r'Result:\s*(\{[\s\S]*\})', raw)` → `json.loads` → `data.packagePath`（兼容 zipPath）
- 下载：get-file 下载 7z，HTTP 200 且有大小才解压
- 截图脚本同步 submit 可能 ack=false timeout（截图+压缩+上传超同步窗口），timeout ≠ 未执行——脚本会继续在设备跑并上传，查设备日志看 Result

## requestScreenCapture 首次调用弹录屏授权框

- 首次需手动点"允许"（一次性授权，之后记住不再弹）
- 授权后需 forceStop 卡住的脚本再重跑截图
- 每台设备首次 Web 截图前都要授权一次
