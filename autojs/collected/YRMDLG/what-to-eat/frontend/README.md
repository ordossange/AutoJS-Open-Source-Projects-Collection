# what-to-eat 前端

这是“今天吃什么”的 Next.js 16 PWA。应用使用 Dexie/IndexedDB 保存全部业务数据，通过 Serwist 提供安装、更新和离线能力，不需要运行时 API。

## 环境

- Node.js 22.x
- npm 11.x
- Chromium（运行 Playwright E2E）

安装依赖：

```powershell
npm ci
```

## 开发与生产运行

开发模式不会注册 Service Worker，适合日常修改：

```powershell
npm run dev
```

打开 [http://localhost:3000](http://localhost:3000)。需要检查 PWA、安装或离线行为时必须使用 Webpack 生产构建：

```powershell
npm run build
npm run start -- --hostname 127.0.0.1 --port 3100
```

打开 [http://127.0.0.1:3100](http://127.0.0.1:3100)，等待 Service Worker 激活并接管后再断网测试。不要用开发服务器判断离线功能。

## 质量命令

| 命令 | 内容 |
|------|------|
| `npm run lint` | ESLint 源码检查；生成的 `public/sw.js` 被排除 |
| `npm run typecheck` | TypeScript 无输出类型检查 |
| `npm run test:unit` | Vitest 领域、数据库、协议与备份测试 |
| `npm run build` | `next build --webpack` 并生成 Serwist Service Worker |
| `npm run test:e2e:run` | 对现有生产构建运行 Playwright |
| `npm run verify` | lint、typecheck、unit、build、production E2E 完整门禁 |
| `npm run verify:three` | 连续执行三轮完整门禁 |

首次运行 Playwright 前可安装项目锁定的 Chromium：

```powershell
npm run test:e2e:install
```

## 结构与协议

- `app/`：推荐、店铺、采集、记录、设置和离线静态路由；店铺详情使用 `/shops/detail?id=` 静态壳。
- `components/`：业务组件、Radix Dialog 包装和 Service Worker 更新提示。
- `lib/data/`：Dexie v3 数据库与统一 repository，所有批量导入/恢复均使用事务。
- `lib/domain/`：Zod 边界、确定性可疑度规则和可注入时钟/RNG 的纯推荐器。
- `lib/import/`：`CaptureEnvelopeV1` Fragment 导入、双重幂等和 `BackupBundleV1` 备份恢复。
- `tests/e2e/`：完整业务闭环、320/390/768/桌面可访问性和断网冷启动。

数据库版本、采集协议版本与备份版本独立演进。当前测试数据数据库可一次性重建，不提供旧 Dexie v2 迁移。

## PWA 行为

- 生产 Service Worker 预缓存构建资源和固定核心路由。
- 导航先尝试网络，失败后按 pathname 回退本地 HTML；静态 hash 资源由预缓存响应。
- 只缓存同源 GET，不缓存外域请求或运行时 API。
- 新 Service Worker 等待用户在界面点击“立即更新”，接管后页面刷新。
- 首次安装与更新需要网络；接管后的导入、推荐、历史和详情已覆盖断网 E2E。备份恢复通过生产 E2E，实现只访问本地数据库与浏览器文件 API。

## Vercel 部署

Vercel 项目的 Root Directory 必须设置为 `frontend`。`vercel.json` 固定使用 Webpack 构建，并为 `/sw.js` 设置禁止陈旧缓存及根作用域响应头。

生产域名为 [https://what-to-eat-zeta-ten.vercel.app](https://what-to-eat-zeta-ten.vercel.app)。部署后应在线打开一次、确认新 SW 接管，再执行飞行模式验收。
