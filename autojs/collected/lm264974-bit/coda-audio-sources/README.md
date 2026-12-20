# coda-audio-sources

用于 **手机端 Coda** 与 **电脑端 YesPlayMusic** 的云端热更新自定义音源仓库。

## 在线导入地址（一次导入，云端热更）

### 1. 网易云云端热更音源（`wy-auto.js`）
- **GitHub Raw（直连主地址）**：  
  `https://raw.githubusercontent.com/lm264974-bit/coda-audio-sources/main/wy-auto.js`
- **jsDelivr CDN（国内加速备用）**：  
  `https://cdn.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/wy-auto.js`

### 2. QQ 音乐云端热更音源（`qq-auto.js`）
- **GitHub Raw（直连主地址）**：  
  `https://raw.githubusercontent.com/lm264974-bit/coda-audio-sources/main/qq-auto.js`
- **jsDelivr CDN（国内加速备用）**：  
  `https://cdn.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/qq-auto.js`

## 工作机制

- 脚本启动与播放时从 `routes.json` 动态读取当前可用的解析节点（带 15 分钟缓存与内置兜底；解析失败时自动强刷最新 `routes.json` 并重试）。
- `.github/workflows/daily-check.yml` 每天首尔时间 `08:37` 自动执行真实音频流探活与 TLS 证书校验，失效时自动换路并刷新 CDN 缓存，也可在 **Actions** 页面手动触发 `Run workflow`。
