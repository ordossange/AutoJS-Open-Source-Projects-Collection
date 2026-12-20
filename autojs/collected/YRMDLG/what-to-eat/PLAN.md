# PLAN: what-to-eat 离线可用重构

> 生成时间: 2026-07-16 04:24
> 需求来源: 用户确认的 PWA + AutoJs6 离线重构计划
> 项目路径: `F:\MyCode\what-to-eat`
> 整体状态: 进行中
> 最大重试次数: 10
> 技术栈: Node.js 22, Next.js 16, React 19, TypeScript, TailwindCSS 4, Dexie 4, Zustand 5, Zod, Serwist, Vitest, Playwright, AutoJs6 6.7

## Phase 1: 可信基线与工具链 [已验证]

> 状态: 已验证
> 说明: 建立可重复验证的前端测试与 PWA 构建基线。

### Action 1.1: 替换损坏的开发计划

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | 无 |
| 描述 | 用本轮已确认计划替换状态与正文冲突的旧 PLAN.md |
| 涉及文件 | `PLAN.md` |
| 验证命令 | `$content = Get-Content -Raw -Encoding UTF8 PLAN.md; if ($content -notmatch '整体状态: 进行中' -or ([regex]::Matches($content, '(?m)^### Action \d+\.\d+:')).Count -ne 44) { exit 1 }; 'PLAN_OK'` |
| 验证预期 | 输出 PLAN_OK，且共有 44 个原子 Action |
| 重试次数 | 2/10 |
| 完成时间 | 2026-07-16 04:28 |
| 备注 | 旧计划顶部写 25/25 完成但正文仍有待办；首次验证误计命令文本中的标记，已收紧为行首标题匹配 |

### Action 1.2: 建立 Node 与测试工具链

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 1.1 |
| 描述 | 锁定 Node 22，安装领域、PWA、测试和可访问性依赖并增加 npm scripts |
| 涉及文件 | `frontend/package.json` `frontend/package-lock.json` `frontend/vitest.config.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | TypeScript 检查退出码为 0 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 04:34 |
| 备注 | 构建统一使用 next build --webpack；本机 Node 24.16 仅产生 engines 警告；npm audit 的 2 个 moderate 来自 Next 内置 PostCSS，拒绝其降级 Next 9 的破坏性修复建议 |

### Action 1.3: 接入 Serwist 构建门禁

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 1.2 |
| 描述 | 配置 Serwist、建立最小 Service Worker 并接通生产环境注册 |
| 涉及文件 | `frontend/next.config.ts` `frontend/app/sw.ts` `frontend/components/SWRegister.tsx` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | Webpack 生产构建成功并生成新的 sw.js |
| 重试次数 | 2/10 |
| 完成时间 | 2026-07-16 04:50 |
| 备注 | Serwist 9.5.11 在 Windows 上会为嵌套 public 文件生成反斜杠 URL，当前仅扫描顶层，Phase 5 再显式加入离线核心资源 |

### Action 1.4: 取消跟踪 Service Worker 构建产物

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 1.3 |
| 描述 | 删除旧手写 sw.js，并忽略 Serwist 生成的 Service Worker 文件 |
| 涉及文件 | `frontend/public/sw.js` `frontend/.gitignore` |
| 验证命令 | `Set-Location frontend; npm run build; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; if (-not (Test-Path public/sw.js)) { exit 1 }; Set-Location ..; if (git ls-files --error-unmatch frontend/public/sw.js 2>$null) { exit 1 }; if (-not (git check-ignore frontend/public/sw.js)) { exit 1 }; 'SW_ARTIFACT_IGNORED'` |
| 验证预期 | 构建成功，生成 sw.js，但该文件已取消跟踪并被 Git 忽略 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 04:51 |
| 备注 | 生成物由每次生产构建生成，不纳入版本控制 |

## Phase 2: 领域、数据库与本地协议 [已验证]

> 状态: 已验证
> 说明: 重建本地数据模型、推荐器、采集协议和备份闭环。

### Action 2.1: 定义领域类型与边界 Schema

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Phase 1 全部 |
| 描述 | 定义七类本地实体、CaptureEnvelopeV1 与 BackupBundleV1 |
| 涉及文件 | `frontend/lib/domain/types.ts` `frontend/lib/domain/schemas.ts` `frontend/tests/domain/schemas.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/domain/schemas.test.ts` |
| 验证预期 | 合法、非法和版本不兼容样例全部通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:03 |
| 备注 | 数据库、采集协议和备份使用独立版本号 |

### Action 2.2: 实现 Dexie 数据库与 Repository

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 2.1 |
| 描述 | 建立 Dexie v3、一次性测试数据清理、事务与引用完整性操作 |
| 涉及文件 | `frontend/lib/data/db.ts` `frontend/lib/data/repository.ts` `frontend/tests/data/repository.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/data/repository.test.ts` |
| 验证预期 | CRUD、级联删除、设置持久化和清库测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:28 |
| 备注 | v2 先经内部 2.5 删除旧表再以 v3 字符串主键重建；所有持久化写入必须经 Repository；采集 ID 与内容冲突时拒绝写入 |

### Action 2.3: 实现风险评分与纯推荐器

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 2.2 |
| 描述 | 实现确定性可疑度等级和注入 clock/RNG 的纯推荐打分 |
| 涉及文件 | `frontend/lib/domain/review-risk.ts` `frontend/lib/domain/recommender.ts` `frontend/tests/domain/scoring.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/domain/scoring.test.ts` |
| 验证预期 | 阈值、零评论、评分影响、历史影响和风险弱影响测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:27 |
| 备注 | 推荐权重固定为 40/25/15/12/5/3；高/中/弱线索权重固定为 55/30/12；最新评分按实际时间戳比较 |

### Action 2.4: 实现采集编解码与事务导入

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 2.3 |
| 描述 | 实现 wte1 Base64URL、6000 字符限制、双重幂等和待处理收件箱 |
| 涉及文件 | `frontend/lib/import/capture-codec.ts` `frontend/lib/import/capture-import.ts` `frontend/tests/import/capture-import.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/import/capture-import.test.ts` |
| 验证预期 | 三次重复导入不增量、失败回滚、无区域待处理测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:34 |
| 备注 | Fragment 读入内存后立即从地址栏清除；跨区域平台 ID 和多候选歧义进入收件箱 |

### Action 2.5: 实现版本化本地备份

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 2.4 |
| 描述 | 实现 5MB 限制、完整校验、ISO 日期和事务化全量恢复 |
| 涉及文件 | `frontend/lib/import/backup.ts` `frontend/tests/import/backup.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/import/backup.test.ts` |
| 验证预期 | 导出、清库、恢复后的完整数据 round-trip 一致 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 05:42 |
| 备注 | 恢复前完成协议、引用、业务唯一性和 UTF-8 校验；任一步失败均不部分写入 |

## Phase 3: PWA 工作流与移动端 UI [已验证]

> 状态: 已验证
> 说明: 将所有页面切换到新 Repository，形成可日常使用的移动端闭环。

### Action 3.1: 建立客户端 Bootstrap 与查询 Hooks

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Phase 2 全部 |
| 描述 | 初始化数据库与活动区域，领域数据通过 Dexie hooks 订阅 |
| 涉及文件 | `frontend/components/AppBootstrap.tsx` `frontend/hooks/useAppData.ts` `frontend/lib/store.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 客户端边界与类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:50 |
| 备注 | 新数据只通过 Dexie hooks 订阅；旧数字 ID store API 仅作逐页迁移兼容，并在 Action 3.10 删除 |

### Action 3.2: 重建设计 Tokens 与基础组件

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.1 |
| 描述 | 建立高对比度 tokens、44px 触控区、8px 圆角和 reduced-motion |
| 涉及文件 | `frontend/app/globals.css` `frontend/components/ui/Button.tsx` `frontend/components/ui/Card.tsx` |
| 验证命令 | `Set-Location frontend; npm run lint -- app/globals.css components/ui/Button.tsx components/ui/Card.tsx` |
| 验证预期 | 相关组件 lint 退出码为 0 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:54 |
| 备注 | 三层 OKLCH tokens；按钮触控区至少 44px；可点击卡片支持键盘；生产构建已验证 CSS |

### Action 3.3: 重构应用壳与底部导航

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.2 |
| 描述 | 使用 Radix Dialog、Lucide 和五项固定导航重构应用壳 |
| 涉及文件 | `frontend/app/layout.tsx` `frontend/components/ui/BottomNav.tsx` `frontend/components/ui/Modal.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 应用壳与导航类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 05:58 |
| 备注 | 导航固定为推荐、店铺、采集、记录、设置；Radix 负责弹窗焦点与关闭行为 |

### Action 3.4: 完成区域管理

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.3 |
| 描述 | 支持任意数量区域的增删改、切换与活动区域持久化 |
| 涉及文件 | `frontend/components/area/AreaSwitcher.tsx` `frontend/components/area/AreaManager.tsx` `frontend/app/settings/page.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 单区域和多区域代码路径类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:03 |
| 备注 | 新增首个区域自动激活；删除走 Repository 级联事务并自动选择剩余区域 |

### Action 3.5: 重构店铺列表与表单

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.4 |
| 描述 | 店铺列表、创建编辑表单和卡片接入新 Repository |
| 涉及文件 | `frontend/app/shops/page.tsx` `frontend/components/shop/ShopForm.tsx` `frontend/components/shop/ShopCard.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 店铺 CRUD 页面类型检查通过 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 06:07 |
| 备注 | 手动维护是自动采集失败时的可选补充；列表保留停用店铺以便重新启用 |

### Action 3.6: 改造离线店铺详情路由

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.5 |
| 描述 | 用静态 detail 壳替代动态路由并接通评分、菜品和风险摘要 |
| 涉及文件 | `frontend/app/shops/add/page.tsx` `frontend/app/shops/detail/page.tsx` `frontend/app/shops/[id]/page.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 新静态详情路由类型检查通过，旧动态路由已移除 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 06:12 |
| 备注 | 生产路由表仅含静态 `/shops/detail`；旧历史页链接将在 Action 3.9 一并迁移 |

### Action 3.7: 重写推荐首页闭环

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.6 |
| 描述 | 显示店铺、菜品、原因，并实现就吃这个与换一个行为 |
| 涉及文件 | `frontend/app/page.tsx` `frontend/components/recommend/RecommendCard.tsx` `frontend/components/recommend/CategoryChips.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 推荐、采纳和跳过交互类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:17 |
| 备注 | 展示推荐零写入；仅“就吃这个/换一个”分别写 accepted/skipped RecommendationEvent |

### Action 3.8: 建立采集收件箱页面

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.7 |
| 描述 | 替换手动分析页，展示导入结果、待处理项、风险线索和菜品提及 |
| 涉及文件 | `frontend/app/analyze/page.tsx` `frontend/app/captures/page.tsx` `frontend/components/capture/FragmentImporter.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | Fragment 自动导入和采集列表类型检查通过 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 06:25 |
| 备注 | 无店名或无区域时不丢数据；`/analyze` 已移除；根 Fragment 挂载见 Action 3.15 |

### Action 3.9: 重写历史与备份设置

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.8 |
| 描述 | 接通推荐事件历史、备份恢复和危险清库确认 |
| 涉及文件 | `frontend/app/history/page.tsx` `frontend/components/settings/BackupPanel.tsx` `frontend/app/settings/page.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 历史和设置页类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:29 |
| 备注 | 文件先完整预检再确认替换；导出、恢复和清库均有中文状态与错误反馈 |

### Action 3.10: 删除旧领域 Hooks 与网络徽标

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.9 |
| 描述 | 删除复制持久化状态的旧 hooks 与无意义网络状态组件 |
| 涉及文件 | `frontend/hooks/useShops.ts` `frontend/hooks/useRatings.ts` `frontend/components/NetworkBadge.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 删除后不存在引用且类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:33 |
| 备注 | 删除后类型检查通过，旧 hooks 与网络徽标引用为零 |

### Action 3.11: 删除云端前端链路

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.10 |
| 描述 | 删除 Railway API、网络检测和规则进化代码 |
| 涉及文件 | `frontend/lib/api.ts` `frontend/lib/network.ts` `frontend/lib/ruleEvolution.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 云端模块删除后类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:36 |
| 备注 | 三个旧云端模块删除后类型检查通过，运行时不再引用 Railway API |

### Action 3.12: 清理过渡 Store 状态

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.11 |
| 描述 | 删除旧数字 ID 区域缓存、网络状态和旧推荐排除状态，只保留新版临时 UI 状态 |
| 涉及文件 | `frontend/lib/store.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | Store 不再引用旧 db/constants 且类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:37 |
| 备注 | 已解除旧 Dexie 和网络常量依赖，仅保留启动、筛选、会话排除和弹窗状态 |

### Action 3.13: 删除旧领域实现

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.12 |
| 描述 | 删除旧 Dexie、真假规则引擎和带副作用推荐器 |
| 涉及文件 | `frontend/lib/db.ts` `frontend/lib/ruleEngine.ts` `frontend/lib/recommender.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 所有页面仅依赖新 domain/data/import 模块 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:38 |
| 备注 | 旧顶层模块删除后类型检查通过，新版 data/domain 同名模块不受影响 |

### Action 3.14: 补齐 PWA 安装图标

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.13 |
| 描述 | 生成 192/512 PNG 图标并更新中文 manifest 与 maskable 声明 |
| 涉及文件 | `frontend/public/icons/icon-192.png` `frontend/public/icons/icon-512.png` `frontend/public/manifest.json` |
| 验证命令 | `Set-Location frontend; node -e "const fs=require('fs'); for (const p of ['public/icons/icon-192.png','public/icons/icon-512.png']) if(fs.statSync(p).size<1000) process.exit(1); JSON.parse(fs.readFileSync('public/manifest.json','utf8')); console.log('ICONS_OK')"` |
| 验证预期 | 输出 ICONS_OK，两个 PNG 有效存在且 manifest 可解析 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:41 |
| 备注 | 复用现有面碗品牌图形，PNG 为无透明边缘的 maskable 全出血资源 |

### Action 3.15: 事务化关联待处理采集

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.14 |
| 描述 | 关联收件箱采集时，在同一事务中按最大提及次数合并菜品线索 |
| 涉及文件 | `frontend/lib/data/repository.ts` `frontend/tests/data/repository.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/data/repository.test.ts` |
| 验证预期 | 关联、菜品合并与失败回滚测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:43 |
| 备注 | 页面继续调用同一接口；13 项 Repository 测试覆盖最大值合并和事务回滚 |

### Action 3.16: 挂载根 Fragment 导入器

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.15 |
| 描述 | 将导入器挂到 AppBootstrap，使固定生产入口 `/#import=` 可自动导入并转到采集页 |
| 涉及文件 | `frontend/components/AppBootstrap.tsx` `frontend/components/capture/FragmentImporter.tsx` `frontend/app/captures/page.tsx` |
| 验证命令 | `Set-Location frontend; npm run typecheck` |
| 验证预期 | 根路由与采集路由共用单一导入器且类型检查通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:46 |
| 备注 | 根层在数据库就绪后挂载唯一导入器；Fragment 先同步快照并清除，再异步解码和写库 |

### Action 3.17: 修复全量店铺查询

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 3.16 |
| 描述 | 避免按未声明的 Dexie name 索引查询全量店铺，恢复采集页运行时 |
| 涉及文件 | `frontend/lib/data/repository.ts` `frontend/tests/data/repository.test.ts` |
| 验证命令 | `Set-Location frontend; npm run test:unit -- tests/data/repository.test.ts` |
| 验证预期 | 无区域筛选的店铺查询按名称返回，Repository 测试全部通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:49 |
| 备注 | 由生产页面只读审计发现；改为内存稳定排序，14 项 Repository 测试通过 |

## Phase 4: AutoJs6 离线自动化 [已验证]

> 状态: 已验证
> 说明: 实现安全的一键多屏 OCR、分析和 Fragment 传输。

### Action 4.1: 实现可测试的 OCR 核心

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Phase 3 全部 |
| 描述 | 正确读取 label/bounds/confidence，过滤噪声、去重、评分和提取菜品 |
| 涉及文件 | `autojs6/core.js` `autojs6/rules.js` `autojs6/tests/core.test.cjs` |
| 验证命令 | `node --test autojs6/tests/core.test.cjs` |
| 验证预期 | OCR 映射、评分阈值、去重和菜品提取测试通过 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 06:56 |
| 备注 | 两次重试后 8 项通过；展示文本保持原样，完整评论仅在内存处理 |

### Action 4.2: 实现淘宝闪购页面适配器

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.1 |
| 描述 | 验证评论页、提取店名、判断停止条件并适配混杂 UI |
| 涉及文件 | `autojs6/taobao-adapter.js` `autojs6/tests/fixtures/taobao-ocr.json` `autojs6/tests/taobao-adapter.test.cjs` |
| 验证命令 | `node --test autojs6/tests/taobao-adapter.test.cjs` |
| 验证预期 | 正常页、错误页、缺店名和重复屏幕测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 06:59 |
| 备注 | 7 项通过；当前 fixture 为合成 OCR，真机阶段补脱敏样本复核页面标记 |

### Action 4.3: 重写 AutoJs6 主脚本

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.2 |
| 描述 | 实现悬浮按钮、隐藏截图、最多六屏滚动、停止和打开 PWA |
| 涉及文件 | `autojs6/taobao-flash-review.js` `autojs6/config.js` `autojs6/tests/safety.test.cjs` |
| 验证命令 | `node --test autojs6/tests/safety.test.cjs` |
| 验证预期 | 无 HTTP、设备序列号、支付操作或淘宝内容 click 调用 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 07:04 |
| 备注 | 一次重试后 5 项安全门禁通过；仅纵向 swipe，连续两屏无新增即停止 |

### Action 4.4: 建立跨应用协议契约测试

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.3 |
| 描述 | 使用同一 fixture 验证 AutoJs6 编码与 PWA Zod 解码一致 |
| 涉及文件 | `contracts/capture-v1.fixture.json` `autojs6/tests/payload-contract.test.cjs` `frontend/tests/import/autojs-contract.test.ts` |
| 验证命令 | `node --test autojs6/tests/payload-contract.test.cjs; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; Set-Location frontend; npm run test:unit -- tests/import/autojs-contract.test.ts` |
| 验证预期 | 两端契约测试均通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 07:09 |
| 备注 | Node 3 项、PWA 2 项通过；Fragment 固定为 #import=wte1.&lt;base64url&gt; |

### Action 4.5: 增加 ADB 部署与诊断工具

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.4 |
| 描述 | 提供脚本推送、设备检查、脱敏日志与调试截图拉取命令 |
| 涉及文件 | `tools/deploy-autojs.ps1` `tools/collect-autojs-diagnostics.ps1` `autojs6/README.md` |
| 验证命令 | `$tokens = $null; $errors = $null; [void][System.Management.Automation.Language.Parser]::ParseFile((Resolve-Path tools/deploy-autojs.ps1), [ref]$tokens, [ref]$errors); if ($errors.Count) { exit 1 }; $tokens = $null; $errors = $null; [void][System.Management.Automation.Language.Parser]::ParseFile((Resolve-Path tools/collect-autojs-diagnostics.ps1), [ref]$tokens, [ref]$errors); if ($errors.Count) { exit 1 }; 'ADB_SCRIPTS_OK'` |
| 验证预期 | 输出 ADB_SCRIPTS_OK，PowerShell 脚本语法有效 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 07:14 |
| 备注 | 一次重试后通过 PS 5.1 语法解析；目标目录固定，真机执行留待 ADB 验收 |

### Action 4.6: 删除重复 AutoJs6 脚本

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.5 |
| 描述 | 删除旧调试脚本和前端 public 中无法同步维护的副本 |
| 涉及文件 | `autojs6/test-debug.js` `frontend/public/autojs6-test.js` `frontend/public/autojs6-taobao.js` |
| 验证命令 | `if ((Test-Path autojs6/test-debug.js) -or (Test-Path frontend/public/autojs6-test.js) -or (Test-Path frontend/public/autojs6-taobao.js)) { exit 1 }; 'DUPLICATES_REMOVED'` |
| 验证预期 | 输出 DUPLICATES_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 07:17 |
| 备注 | AutoJs6 运行时代码只保留 autojs6 目录单一来源 |

### Action 4.7: 删除旧网页用户脚本

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 4.6 |
| 描述 | 删除已证伪的美团、Kiwi 与 Bookmarklet 链路 |
| 涉及文件 | `frontend/public/userscript/meituan-waimai-review.user.js` `frontend/public/userscript/meituan-tool.js` `frontend/public/userscript/meituan-bookmarklet.js` |
| 验证命令 | `if ((Test-Path frontend/public/userscript/meituan-waimai-review.user.js) -or (Test-Path frontend/public/userscript/meituan-tool.js) -or (Test-Path frontend/public/userscript/meituan-bookmarklet.js)) { exit 1 }; 'USERSCRIPTS_REMOVED'` |
| 验证预期 | 输出 USERSCRIPTS_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 07:18 |
| 备注 | 旧网页采集链路已删除，历史资料中的失败记录保持不变 |

## Phase 5: 离线与浏览器质量验收 [已完成]

> 状态: 已完成
> 说明: 验证生产 PWA 的离线、更新、响应式和完整业务闭环。

### Action 5.1: 完成 Service Worker 策略与更新提示

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Phase 4 全部 |
| 描述 | 配置 GET 缓存策略、导航回退、旧缓存清理和显式更新提示 |
| 涉及文件 | `frontend/app/sw.ts` `frontend/components/SWRegister.tsx` `frontend/components/UpdatePrompt.tsx` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | 生产构建成功且 sw.js 包含预缓存清单 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 07:24 |
| 备注 | 一次构建通过；仅缓存同源 GET，开发模式不注册，更新由用户确认后接管 |

### Action 5.1a: 锁定 Serwist 客户端配置

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.1 |
| 描述 | 禁止恢复联网自动刷新与导航额外缓存，并纳入嵌套 public 资源和 PNG 触摸图标 |
| 涉及文件 | `frontend/next.config.ts` `frontend/app/layout.tsx` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | 构建成功，嵌套 PNG 资源进入预缓存且客户端配置显式固定 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 07:30 |
| 备注 | 两次重试后通过；显式 SHA-256 条目避免 Windows 嵌套 glob 反斜杠 URL |

### Action 5.2: 增加离线回退页

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.1a |
| 描述 | 增加静态离线页并纳入固定核心路由预缓存 |
| 涉及文件 | `frontend/app/offline/page.tsx` `frontend/app/sw.ts` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | 构建输出包含 /offline 静态路由 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 07:38 |
| 备注 | 首次构建通过；固定路由安装时预热，导航缓存按 pathname 匹配并回退 /offline |

### Action 5.2a: 隔离 Service Worker 构建缓存

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.2 |
| 描述 | 按 Next 构建 ID 隔离导航与 RSC 缓存，避免等待更新时新旧资源混用 |
| 涉及文件 | `frontend/app/sw.ts` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | 构建成功且 sw.js 中导航与 RSC 缓存包含当前构建 ID |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 07:47 |
| 备注 | 一次重试后通过；运行时缓存 ID 与 .next/BUILD_ID 一致，新 SW 激活后删除旧构建缓存 |

### Action 5.3: 建立 Playwright 生产测试入口

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.2a |
| 描述 | 配置生产服务器、独立 IndexedDB context 和浏览器测试 helpers |
| 涉及文件 | `frontend/playwright.config.ts` `frontend/tests/e2e/fixtures.ts` `frontend/package.json` |
| 验证命令 | `Set-Location frontend; npx playwright test --list --pass-with-no-tests` |
| 验证预期 | Playwright 正确发现后续测试目录且配置无错误 |
| 重试次数 | 2/10 |
| 完成时间 | 2026-07-16 07:51 |
| 备注 | 两次重试后测试发现与 typecheck 通过；浏览器安装由 npm 脚本显式管理 |

### Action 5.3a: 提前清除采集 Fragment

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.3 |
| 描述 | 在 Next 水合建立路由缓存前同步快照并清除 Fragment，避免根路由缓存回放旧采集链接 |
| 涉及文件 | `frontend/app/layout.tsx` `frontend/components/capture/FragmentImporter.tsx` |
| 验证命令 | `Set-Location frontend; npm run build; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; npx playwright test tests/e2e/core-flow.spec.ts` |
| 验证预期 | 生产构建通过，返回推荐页时不恢复旧 Fragment，核心闭环 E2E 通过 |
| 重试次数 | 3/10 |
| 完成时间 | 2026-07-16 08:26 |
| 备注 | 前三次分别处理遗留端口、陈旧构建和同一快照换页回放；最终在水合前将 URL 快照存入内存并清除 Fragment，生产构建及核心 E2E 通过 |

### Action 5.4: 覆盖核心业务 E2E

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.3a |
| 描述 | 覆盖区域、Fragment 导入、重复导入、评分、推荐、采纳、历史和备份 |
| 涉及文件 | `frontend/tests/e2e/core-flow.spec.ts` |
| 验证命令 | `Set-Location frontend; npx playwright test tests/e2e/core-flow.spec.ts` |
| 验证预期 | 核心闭环 E2E 全部通过 |
| 重试次数 | 3/10 |
| 完成时间 | 2026-07-16 08:28 |
| 备注 | 前三次分别修正选择器并定位旧 Fragment 回放；Action 5.3a 修复后，区域、三次幂等导入、评分、推荐、历史与备份恢复闭环通过 |

### Action 5.4b: 修复预缓存静态资源路由优先级

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.4 |
| 描述 | 让 manifest 内的 CSS、JS 与图标交由 Serwist precache 响应，避免空运行时缓存遮蔽预缓存 |
| 涉及文件 | `frontend/app/sw.ts` |
| 验证命令 | `Set-Location frontend; npm run build` |
| 验证预期 | 生产构建成功并生成包含预缓存排除逻辑的新 Service Worker |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 08:50 |
| 备注 | Action 5.5 首次离线冷开显示未水合加载壳；manifest 资源现不再被空运行时缓存抢先匹配，生产构建通过 |

### Action 5.4c: 保留当前 Serwist 预缓存

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.4b |
| 描述 | 避免激活清理误删当前 Serwist 预缓存，并在离线整页跳转后恢复采集结果提示 |
| 涉及文件 | `frontend/app/sw.ts` `frontend/components/capture/FragmentImporter.tsx` |
| 验证命令 | `Set-Location frontend; npm run build; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; npx playwright test tests/e2e/offline.spec.ts` |
| 验证预期 | 生产构建成功，SW 激活后静态资源保留且离线冷启动完整水合 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 09:07 |
| 备注 | 一次重试后通过；保留当前 Serwist 预缓存，并用不含 payload 的会话提示恢复离线整页跳转后的导入结果 |

### Action 5.4d: 修复备份恢复控件的可访问名称

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.4c |
| 描述 | 为隐藏文件选择控件提供屏幕阅读器可识别的名称 |
| 涉及文件 | `frontend/components/settings/BackupPanel.tsx` |
| 验证命令 | `Set-Location frontend; npm run build; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; npx playwright test tests/e2e/mobile.spec.ts --grep "320px"` |
| 验证预期 | 320px 核心页面 axe WCAG A/AA 检查不再报告 label 违规 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 10:04 |
| 备注 | 一次重试后通过；首次门禁补上生产重建，320px 全页面 axe、布局、触控与键盘检查通过 |

### Action 5.5: 覆盖离线与移动端 E2E

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.4d |
| 描述 | 验证 SW 接管后断网重开、固定路由、无外域请求、横向溢出和可访问性 |
| 涉及文件 | `frontend/tests/e2e/offline.spec.ts` `frontend/tests/e2e/mobile.spec.ts` |
| 验证命令 | `Set-Location frontend; npx playwright test tests/e2e/offline.spec.ts tests/e2e/mobile.spec.ts` |
| 验证预期 | 离线与 320/390/768/桌面视口测试通过 |
| 重试次数 | 3/10 |
| 完成时间 | 2026-07-16 10:07 |
| 备注 | 三次重试后通过；5/5 覆盖四种宽度、WCAG A/AA、离线导入、推荐闭环及全部固定路由冷启动与刷新 |

### Action 5.5a: 排除生成产物并修复测试 lint 误报

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.5 |
| 描述 | 排除 Serwist 生成的压缩 SW，并避免 Playwright fixture 参数被误判为 React Hook |
| 涉及文件 | `frontend/eslint.config.mjs` `frontend/tests/e2e/fixtures.ts` |
| 验证命令 | `Set-Location frontend; npx eslint --no-warn-ignored public/sw.js tests/e2e/fixtures.ts` |
| 验证预期 | 生成产物被忽略，fixture lint 退出码为 0 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:11 |
| 备注 | 首次通过；Serwist 生成产物被忽略，Playwright fixture 参数不再触发 Hook 误报 |

### Action 5.5b: 修复离线恢复与导入提示源码 lint

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.5a |
| 描述 | 保留离线恢复所需的整页导航，并异步恢复跨导航采集提示 |
| 涉及文件 | `frontend/app/offline/page.tsx` `frontend/components/capture/FragmentImporter.tsx` |
| 验证命令 | `Set-Location frontend; npx eslint app/offline/page.tsx components/capture/FragmentImporter.tsx` |
| 验证预期 | 两个产品源码文件 lint 退出码为 0 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:13 |
| 备注 | 首次通过；原生导航保留 SW HTML 缓存恢复能力，会话提示改为微任务恢复 |

### Action 5.6: 连续执行三轮完整质量门禁

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.5b |
| 描述 | 连续三次执行 lint、typecheck、unit、build 和 production E2E |
| 涉及文件 | `PLAN.md` |
| 验证命令 | `Set-Location frontend; npm run verify:three` |
| 验证预期 | 三轮所有命令退出码均为 0，输出保存到验收记录 |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 10:21 |
| 备注 | 一次重试后通过；三轮均完成 lint、typecheck、6 文件 58 项 unit、Webpack build 和 6/6 production E2E，E2E 分别耗时 51.7s、53.5s、56.1s |

### Action 5.6a: 删除未引用的旧云端常量

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.6 |
| 描述 | 删除仍携带 Railway 默认地址、旧推荐权重和云端状态语义的未引用常量模块 |
| 涉及文件 | `frontend/lib/constants.ts` |
| 验证命令 | `Set-Location frontend; npm run typecheck; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; if (Test-Path lib/constants.ts) { exit 1 }; 'LEGACY_CONSTANTS_REMOVED'` |
| 验证预期 | typecheck 通过并输出 LEGACY_CONSTANTS_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:24 |
| 备注 | 首次通过；模块无引用，删除后 typecheck 通过并清除旧 Railway、权重与云端状态语义 |

### Action 5.7: 扫描并清除运行时后端依赖

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 5.6a |
| 描述 | 扫描源码与构建产物，确认旧域名、Token 和 API 字符串为零 |
| 涉及文件 | `PLAN.md` |
| 验证命令 | `$hits = rg -n 'what-to-eat-production-35c2|NEXT_PUBLIC_API_URL|user_token|/api/(health|analyze-review|sync|backup|restore)' frontend autojs6 frontend/.next -g '!*.map' -g '!**/tests/**'; if ($LASTEXITCODE -eq 0) { $hits; exit 1 }; 'NO_RUNTIME_BACKEND'` |
| 验证预期 | 输出 NO_RUNTIME_BACKEND |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 10:26 |
| 备注 | 一次重试后通过；生产源码、AutoJs6 运行时与 `.next` 产物输出 NO_RUNTIME_BACKEND，测试中的禁止规则不计为运行时依赖 |

## Phase 6: 文档、真机交付与旧链路退役 [待办]

> 状态: 待办
> 说明: 形成真实使用指南，完成真机前置并退役仓库后端。

### Action 6.1: 重写有效使用文档

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Phase 5 全部 |
| 描述 | 只记录实际实现的开发、安装、权限、采集、离线、备份和更新流程 |
| 涉及文件 | `README.md` `frontend/README.md` `docs/使用指南.md` |
| 验证命令 | `$hits = rg -n '淘宝闪购 H5|云端 ML 已上线|25/25' README.md frontend/README.md docs/使用指南.md; if ($LASTEXITCODE -eq 0) { $hits; exit 1 }; 'DOCS_OK'` |
| 验证预期 | 输出 DOCS_OK，不再包含失效说明 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:42 |
| 备注 | 首次通过；项目入口、前端开发参考和手机使用指南只描述已实现流程，真机能力明确标为待验证；用户未跟踪资料保持原样 |

### Action 6.1a: 对齐跨应用店铺候选上限

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.1 |
| 描述 | 将 AutoJs6 纯核心的店铺候选上限与 PWA CaptureEnvelopeV1 的 3 个约束对齐 |
| 涉及文件 | `autojs6/core.js` `autojs6/tests/core.test.cjs` |
| 验证命令 | `node --test autojs6/tests/core.test.cjs autojs6/tests/payload-contract.test.cjs` |
| 验证预期 | 核心边界与共享协议测试通过，Envelope 最多包含 3 个店铺候选 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:44 |
| 备注 | 首次通过；12/12 核心与共享协议测试证明任何调用入口生成的 Envelope 最多含 3 个店铺候选 |

### Action 6.1b: 生成最小化 AutoJs6 诊断证据

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.1a |
| 描述 | 覆盖保存最后一次脱敏所需 payload、成功/错误摘要，并以默认关闭的开关保存调试截图 |
| 涉及文件 | `autojs6/config.js` `autojs6/taobao-flash-review.js` `autojs6/tests/safety.test.cjs` |
| 验证命令 | `node --test autojs6/tests/safety.test.cjs` |
| 验证预期 | 诊断目录、默认隐私开关、payload/摘要写入和截图门禁安全测试通过 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:48 |
| 备注 | 首次通过；6/6 安全门禁覆盖固定诊断目录、默认关闭截图、协议 payload、成功/错误摘要及不落盘完整评论 |

### Action 6.1c: 记录并隔离真机诊断产物

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.1b |
| 描述 | 忽略电脑端诊断目录，并记录 payload、摘要和临时截图开关的安全操作流程 |
| 涉及文件 | `.gitignore` `autojs6/README.md` |
| 验证命令 | `rg -n 'diagnostics/|last-payload|SAVE_DEBUG_SCREENSHOTS' .gitignore autojs6/README.md` |
| 验证预期 | 本地诊断目录被忽略，文档明确 payload 与默认关闭的截图开关 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 10:51 |
| 备注 | 首次通过；诊断目录被忽略，文档覆盖最小 payload、摘要和截图临时开启/恢复流程 |

### Action 6.2: 记录架构与验收状态

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.1c |
| 描述 | 记录本地优先决策、真实自动测试结果和历史美团方案退役原因 |
| 涉及文件 | `docs/架构决策.md` `docs/验收记录.md` `pivot-to-meituan.md` |
| 验证命令 | `rg -n '本地优先|真机待验证|历史失败方案' docs/架构决策.md docs/验收记录.md pivot-to-meituan.md` |
| 验证预期 | 三类状态均有明确记录 |
| 重试次数 | 0/10 |
| 完成时间 | 2026-07-16 11:01 |
| 备注 | 首次通过；记录 11 项本地优先决策、真实桌面证据与真机待验证清单，美团原文仅作历史失败方案保留；后端退役移到真机和 Railway 保护之后 |

### Action 6.3: 安装并验证 ADB 工具链

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.2 |
| 描述 | 在无需连接手机的阶段安装 Google Platform Tools，并验证 ADB 与两个 PowerShell 工具入口 |
| 涉及文件 | `docs/验收记录.md` `autojs6/README.md` `PLAN.md` |
| 验证命令 | `$env:Path = [Environment]::GetEnvironmentVariable('Path', 'Machine') + ';' + [Environment]::GetEnvironmentVariable('Path', 'User'); $adb = Get-Command adb -ErrorAction Stop; & $adb.Source version; if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; $errors = @(); [void][System.Management.Automation.Language.Parser]::ParseFile((Resolve-Path tools/deploy-autojs.ps1), [ref]$null, [ref]$errors); [void][System.Management.Automation.Language.Parser]::ParseFile((Resolve-Path tools/collect-autojs-diagnostics.ps1), [ref]$null, [ref]$errors); if ($errors.Count) { $errors; exit 1 }; 'ADB_TOOLING_READY'` |
| 验证预期 | 输出 Android Debug Bridge 版本并输出 ADB_TOOLING_READY |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 11:07 |
| 备注 | 一次重试后通过；winget 安装官方 Platform Tools 37.0.1，刷新用户 PATH 后输出 ADB_TOOLING_READY；尚未连接或授权设备 |

### Action 6.4: 执行发布前完整复验

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.3 |
| 描述 | 对诊断补强后的前端、AutoJs6、协议、安全边界与后端零依赖重新执行完整门禁 |
| 涉及文件 | `docs/验收记录.md` `PLAN.md` |
| 验证命令 | `$ErrorActionPreference = 'Stop'; $nodeOutput = @(& npx.cmd --yes --package=node@22.23.1 --call "node -p process.execPath"); $node22 = ([string]$nodeOutput[$nodeOutput.Count - 1]).Trim(); if (-not (Test-Path $node22)) { throw '无法解析 Node 22.23.1 可执行文件' }; $actualNode = (& $node22 --version).Trim(); if ($actualNode -ne 'v22.23.1') { throw "发布前复验必须使用 Node 22.23.1，实际为 $actualNode" }; "NODE_RUNTIME=$actualNode"; & $node22 --test autojs6/tests/*.test.cjs; if ($LASTEXITCODE -ne 0) { throw 'AutoJs6 测试失败' }; $server = $null; $previousBaseUrl = $env:PLAYWRIGHT_BASE_URL; Push-Location frontend; try { & $node22 node_modules/eslint/bin/eslint.js .; if ($LASTEXITCODE -ne 0) { throw 'lint 失败' }; & $node22 node_modules/typescript/bin/tsc --noEmit; if ($LASTEXITCODE -ne 0) { throw 'typecheck 失败' }; & $node22 node_modules/vitest/vitest.mjs run; if ($LASTEXITCODE -ne 0) { throw 'unit 失败' }; & $node22 node_modules/next/dist/bin/next build --webpack; if ($LASTEXITCODE -ne 0) { throw 'build 失败' }; $port = 3122; $server = Start-Process -FilePath $node22 -ArgumentList @('node_modules/next/dist/bin/next', 'start', '--hostname', '127.0.0.1', '--port', [string]$port) -WorkingDirectory (Get-Location).Path -WindowStyle Hidden -PassThru; $ready = $false; for ($attempt = 0; $attempt -lt 60; $attempt++) { if ($server.HasExited) { throw "Next 生产服务提前退出：$($server.ExitCode)" }; try { $response = Invoke-WebRequest -UseBasicParsing -Uri "http://127.0.0.1:$port/offline" -TimeoutSec 1; if ($response.StatusCode -eq 200) { $ready = $true; break } } catch { }; Start-Sleep -Milliseconds 500 }; if (-not $ready) { throw 'Next 生产服务启动超时' }; $env:PLAYWRIGHT_BASE_URL = "http://127.0.0.1:$port"; & $node22 node_modules/@playwright/test/cli.js test; if ($LASTEXITCODE -ne 0) { throw 'production E2E 失败' } } finally { if ($null -ne $server -and -not $server.HasExited) { Stop-Process -Id $server.Id -Force }; if ($null -eq $previousBaseUrl) { Remove-Item Env:PLAYWRIGHT_BASE_URL -ErrorAction SilentlyContinue } else { $env:PLAYWRIGHT_BASE_URL = $previousBaseUrl }; Pop-Location }; $hits = rg -n 'what-to-eat-production-35c2|NEXT_PUBLIC_API_URL|user_token|/api/(health|analyze-review|sync|backup|restore)' frontend autojs6 frontend/.next -g '!*.map' -g '!**/tests/**'; $rgExit = $LASTEXITCODE; if ($rgExit -eq 0) { $hits; throw '发现运行时后端依赖' }; if ($rgExit -ne 1) { throw "运行时后端扫描失败：$rgExit" }; 'PRE_RELEASE_READY'` |
| 验证预期 | 25 项 AutoJs6、完整 frontend verify 和运行时后端零命中均通过，输出 PRE_RELEASE_READY |
| 重试次数 | 1/10 |
| 完成时间 | 2026-07-16 11:28 |
| 备注 | 第一次验证的嵌套 npm 与 Playwright webServer 回落到系统 Node 24，绿色输出未计为 Node 22 全链证据；修正后在 Node 22.23.1 下直接启动各 CLI 与 Next 生产服务，第 2 次通过 AutoJs6 25/25、lint、typecheck、6 文件 58 项 unit、Webpack build、6/6 production E2E 及运行时后端零命中，输出 PRE_RELEASE_READY |

### Action 6.5: 推送并验证 Vercel 生产 PWA

| 字段 | 值 |
|------|-----|
| 状态 | 已验证 |
| 依赖 | Action 6.4 |
| 描述 | 推送 main，等待既有 GitHub 集成部署，并在生产域名运行完整 PWA E2E |
| 涉及文件 | `tools/verify-production.ps1` `docs/验收记录.md` `PLAN.md` |
| 验证命令 | `powershell -NoProfile -ExecutionPolicy Bypass -File tools/verify-production.ps1` |
| 验证预期 | GitHub main SHA 与本地一致，Vercel Source SHA 对应且生产 6/6 E2E 通过 |
| 重试次数 | 3/10 |
| 完成时间 | 2026-07-16 12:50 |
| 备注 | 第 1 次修复 Git 系统代理；第 2、3 次修复 PowerShell 5.1 的 GitHub JSON 数组兼容与轮询超时；第 4 次通过：GitHub main 与 Vercel Source SHA 均为 `76b6819`，Deployment `5467831601` 成功，公开 PWA 核心路由 200，Node 22.23.1 生产 E2E 6/6 通过。backend 保持不变；证据提交后再次复验最终 HEAD |

### Action 6.6: USB 真机验收

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.5 |
| 描述 | 用户连接 Redmi K70 Ultra 并授权后，推送脚本并完成真实采集、飞行模式和错误页面安全验收 |
| 涉及文件 | `docs/验收记录.md` `PLAN.md` |
| 验证命令 | 手动: 手机连接 USB、解锁并允许 RSA 调试授权；确认 `adb devices` 状态为 device；运行 tools/deploy-autojs.ps1；完成三家真实淘宝闪购评论页采集、三轮飞行模式导入与推荐、一次错误页面安全测试；运行 tools/collect-autojs-diagnostics.ps1 并核对脱敏结果 |
| 验证预期 | 三次真实采集、三次离线导入及错误页边界全部成功，生产 PWA 可安装、更新和离线重开 |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | 这是首次必须用户插手机并操作授权的边界；此前不得声称真机通过 |

### Action 6.7: 保护 Railway 回滚服务

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.6 |
| 描述 | 真机通过后先禁用 Railway 对 main 的自动部署或断开仓库，再开始删除仓库后端 |
| 涉及文件 | `docs/验收记录.md` `PLAN.md` |
| 验证命令 | 手动: 在 Railway 确认 Auto Deploy 已禁用或仓库已断开，并记录当前服务/Volume 回滚状态；不停止服务、不删除 Volume |
| 验证预期 | 后续删除 backend 的提交不会触发 Railway 失败部署，线上回滚服务仍保留 |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | Railway 停服、Volume 导出/删除和永久删除服务仍需另行确认 |

### Action 6.8: 删除后端路由

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.7 |
| 描述 | 删除分析、同步和云备份路由 |
| 涉及文件 | `backend/app/routers/analyze.py` `backend/app/routers/sync.py` `backend/app/routers/backup.py` |
| 验证命令 | `if ((Test-Path backend/app/routers/analyze.py) -or (Test-Path backend/app/routers/sync.py) -or (Test-Path backend/app/routers/backup.py)) { exit 1 }; 'ROUTERS_REMOVED'` |
| 验证预期 | 输出 ROUTERS_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | Railway 线上服务暂不删除，作为短期回滚保险 |

### Action 6.9: 删除后端检测领域代码

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.8 |
| 描述 | 删除不可信的二分类模型、API Schema 和数据库模型 |
| 涉及文件 | `backend/app/services/review_detector.py` `backend/app/schemas.py` `backend/app/models.py` |
| 验证命令 | `if ((Test-Path backend/app/services/review_detector.py) -or (Test-Path backend/app/schemas.py) -or (Test-Path backend/app/models.py)) { exit 1 }; 'BACKEND_DOMAIN_REMOVED'` |
| 验证预期 | 输出 BACKEND_DOMAIN_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | - |

### Action 6.10: 删除后端应用基础设施

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.9 |
| 描述 | 删除 FastAPI 入口、配置与数据库会话层 |
| 涉及文件 | `backend/app/main.py` `backend/app/config.py` `backend/app/database.py` |
| 验证命令 | `if ((Test-Path backend/app/main.py) -or (Test-Path backend/app/config.py) -or (Test-Path backend/app/database.py)) { exit 1 }; 'BACKEND_INFRA_REMOVED'` |
| 验证预期 | 输出 BACKEND_INFRA_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | - |

### Action 6.11: 删除后端打包与受跟踪数据

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.10 |
| 描述 | 删除 Docker、Python 依赖和本地测试 SQLite |
| 涉及文件 | `backend/Dockerfile` `backend/requirements.txt` `backend/data/what_to_eat.db` |
| 验证命令 | `if ((Test-Path backend/Dockerfile) -or (Test-Path backend/requirements.txt) -or (Test-Path backend/data/what_to_eat.db)) { exit 1 }; 'BACKEND_PACKAGE_REMOVED'` |
| 验证预期 | 输出 BACKEND_PACKAGE_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | 不根据本地空库推断 Railway Volume 为空 |

### Action 6.12: 删除后端空包文件

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.11 |
| 描述 | 删除剩余 Python 包初始化文件，使 backend 目录完全退役 |
| 涉及文件 | `backend/app/__init__.py` `backend/app/routers/__init__.py` `backend/app/services/__init__.py` |
| 验证命令 | `if ((Test-Path backend/app/__init__.py) -or (Test-Path backend/app/routers/__init__.py) -or (Test-Path backend/app/services/__init__.py)) { exit 1 }; 'BACKEND_REMOVED'` |
| 验证预期 | 输出 BACKEND_REMOVED |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | - |

### Action 6.13: 最终退役扫描与发布门禁

| 字段 | 值 |
|------|-----|
| 状态 | 待办 |
| 依赖 | Action 6.12 |
| 描述 | 扫描后端与旧运行时字符串，重新执行完整门禁并推送最终退役提交 |
| 涉及文件 | `docs/验收记录.md` `PLAN.md` |
| 验证命令 | `if ((Test-Path backend/app) -or (Test-Path backend/Dockerfile) -or (Test-Path backend/requirements.txt)) { exit 1 }; Set-Location frontend; npm run verify:three` |
| 验证预期 | 仓库后端退役且三轮门禁通过，最终提交推送后生产 PWA 仍可安装、更新和离线运行 |
| 重试次数 | 0/10 |
| 完成时间 | - |
| 备注 | 不删除本地未跟踪历史资料；Railway 线上不可逆操作不包含在此 Action |
