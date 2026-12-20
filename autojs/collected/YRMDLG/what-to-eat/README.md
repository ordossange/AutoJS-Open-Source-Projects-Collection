# 今天吃什么

“今天吃什么”是一个本地优先的外卖选择工具，由可安装的 Next.js PWA 和 AutoJs6 6.7 淘宝闪购评论采集脚本组成。区域、店铺、菜品、评分、推荐记录和评论可疑线索保存在当前浏览器中；备份由浏览器导出为 JSON 文件。日常使用不依赖运行时后端。

生产入口：[https://what-to-eat-zeta-ten.vercel.app](https://what-to-eat-zeta-ten.vercel.app)

> 当前状态：前端的核心流程、四种视口、可访问性和断网冷启动已通过自动化测试；AutoJs6 的 OCR 解析、淘宝页面适配、协议与安全边界已通过桌面测试。Redmi K70 Ultra 真机采集仍待 USB 验收，文档不会把它写成已通过。

## 功能与边界

- 管理任意数量的配送区域、店铺和菜品，记录喜欢、避开及备注。
- 根据个人评分、采纳/跳过历史、菜品线索、近期轮换、评论风险和轻微随机生成推荐。
- 在淘宝 App 的淘宝闪购评论页点一次悬浮按钮，自动截图、纵向滚动、OCR、分析并打开 PWA 导入。
- 展示的是“评论可疑度与命中线索”，不是评论真伪结论，也不是概率或准确率声明。
- 首次安装和更新需要联网；完成 PWA 安装和 Service Worker 接管后，采集、导入、推荐、历史和备份不调用后端。
- 当前不支持美团、订单页、自动下单、账号、好友共享、云同步或原生 APK。

## 开始使用

手机安装、权限、采集、离线使用、备份和故障处理见 [中文使用指南](docs/使用指南.md)。AutoJs6 脚本的部署与诊断细节见 [autojs6/README.md](autojs6/README.md)。

## 项目结构

| 目录 | 用途 |
|------|------|
| `frontend/` | Next.js 16 PWA、Dexie 本地数据库、推荐器与浏览器测试 |
| `autojs6/` | AutoJs6 6.7 运行时脚本及 Node 测试 |
| `contracts/` | PWA 与 AutoJs6 共用的 CaptureEnvelopeV1 协议夹具 |
| `tools/` | ADB 部署与脱敏诊断脚本 |
| `backend/` | 历史 FastAPI 实现；新运行时完全不调用，真机验收前仅作回滚资料保留 |

## 本地开发

前置要求：Node.js 22.x、npm 11.x。PWA 的开发模式不注册 Service Worker；离线验收必须使用生产构建。

```powershell
Set-Location .\frontend
npm ci
npm run dev
```

生产模式与完整质量门禁：

```powershell
Set-Location .\frontend
npm run build
npm run start

# lint -> typecheck -> unit -> build -> production E2E
npm run verify
```

AutoJs6 纯 JavaScript 测试：

```powershell
node --test .\autojs6\tests\*.test.cjs
```

## 数据安全

- 导入链接使用 URL Fragment，Fragment 不会随 HTTP 请求发送到服务器，PWA 读取后会立即清除地址栏。
- 完整评论批次只在 AutoJs6 内存中处理；导入只保留统计、少量截断样例、命中线索与菜品提及。
- 清理浏览器站点数据或卸载应用可能删除本地数据。重要数据请先在“设置”中导出 JSON 备份。
- Railway 线上服务暂不删除，但生产前端和 AutoJs6 运行时均不引用它。
