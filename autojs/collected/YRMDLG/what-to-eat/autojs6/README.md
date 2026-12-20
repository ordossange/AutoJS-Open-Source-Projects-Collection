# AutoJs6 淘宝闪购采集脚本

本目录包含“今天吃什么”的 AutoJs6 6.7 离线采集端。脚本只支持淘宝 App 内的淘宝闪购评论页，不读取订单、不连接运行时后端，也不会点击购物车、结算或支付控件。

## 使用条件

- Android 手机已安装 AutoJs6 6.7。
- AutoJs6 已获得悬浮窗、无障碍和截图权限。
- 使用 AutoJs6 6.7 内置的 MLKit OCR，不需要安装 PaddleOCR 插件。
- PWA 已至少在线打开一次并完成 Service Worker 接管；安装与更新仍需要网络。

截图授权在脚本启动时申请一次。拒绝授权、OCR 不可用、当前不是评论页或没有识别到评论时，脚本只显示中文错误，不生成导入链接。

## ADB 部署

先安装 Google Platform Tools、开启手机 USB 调试并确认授权，然后在项目根目录运行：

```powershell
.\tools\deploy-autojs.ps1
```

多设备连接时指定序列号：

```powershell
.\tools\deploy-autojs.ps1 -Serial '设备序列号'
```

脚本固定推送到 `/sdcard/脚本/what-to-eat`。在 AutoJs6 中打开该目录的 `taobao-flash-review.js` 并运行。

## 采集

1. 在淘宝闪购中进入店铺的全部评价页。
2. 点击悬浮的“识”按钮一次。
3. 脚本移走悬浮窗，最多识别并纵向滚动 6 屏；连续两屏没有新增评论时提前停止。
4. 脚本本地计算评论可疑度和菜品线索，然后打开 PWA 的 Fragment 导入链接。

完整评论批次只在脚本内存中参与去重和评分。导入内容仅含随机安装 ID、内容指纹、店铺候选、统计、最多 4 条截断风险样例和菜品提及。

## 诊断

每次采集会在手机的 `diagnostics` 子目录中覆盖保存：

- `last-payload.json`：实际交给 PWA 的最小化 Envelope，不含完整评论批次；
- `last-result.json`：成功时间、屏数、评论数和导入链接长度；
- `last-error.json`：最后一次失败时间和中文错误；成功后会删除旧错误摘要。

收集 logcat 以及脚本诊断目录中的 JSON/文本：

```powershell
.\tools\collect-autojs-diagnostics.ps1
```

调试截图可能包含账号或评论内容，运行时默认不生成。只有明确需要时，先把 `config.js` 的 `SAVE_DEBUG_SCREENSHOTS` 临时改为 `true` 并重新部署；每次新采集会清理旧截图，最多覆盖保存 6 张。随后运行：

```powershell
.\tools\collect-autojs-diagnostics.ps1 -IncludeScreenshots
```

诊断工具会脱敏 UUID、内容指纹、店铺标识、名称和评论样例。不要把未经检查的原始截图或 AutoJs6 完整控制台日志公开提交。

完成调试后立即把 `SAVE_DEBUG_SCREENSHOTS` 改回 `false` 并重新部署。电脑端 `diagnostics/` 已加入 `.gitignore`，仍应在对外发送前人工复核脱敏结果。

## 当前验证状态

纯 OCR 核心、淘宝页面适配、安全扫描和跨应用协议已通过桌面自动化测试。Google Platform Tools 37.0.1 已安装，ADB 及两个 PowerShell 工具入口已验证；尚未连接 Redmi K70 Ultra，也未完成真机采集，因此真机兼容性仍待发布验收。
