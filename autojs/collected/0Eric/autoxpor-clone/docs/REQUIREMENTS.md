# 全球汽车出口平台 · 需求文档（Vue3 + Spring Boot 自研版）

> 版本：v2.1（决策定稿）｜ 日期：2026-09-09
> 已确认决策：**PostgreSQL 16** ｜ 支付走 **Stripe + 人工转账** ｜ 首版语言 **EN + AR**（FR 挪 P2）
> 参考原型：https://autoxpor.io（AutoXpor — Automotive Export Dubai，已做静态拆解调研）
> 技术栈约束：**前端 Vue3 + 后端 Spring Boot（Java）** 自研实现，替代原站的 React + Supabase BaaS 方案
> 配套文档：`TECHNICAL-DESIGN.md`（技术设计文档）

---

## 目录

1. [项目概述](#1-项目概述)
2. [角色与权限](#2-角色与权限)
3. [功能需求总览](#3-功能需求总览)
4. [功能需求明细](#4-功能需求明细)
5. [核心业务流程与状态机](#5-核心业务流程与状态机)
6. [非功能需求](#6-非功能需求)
7. [待确认问题](#7-待确认问题)

---

## 1. 项目概述

### 1.1 一句话定位

做一个 **"迪拜二手车出口全托管" 平台**：买家在线选车、预约验车、分期付款，平台负责出口文件与物流直至门到门交付；同时内置供应商、销售、验车、物流、财务等多角色的运营协同后台。

### 1.2 为什么自研（替代 BaaS）

原型站 autoxpor.io 采用 React SPA + Supabase（前端直连数据库）+ Stripe + Resend，开发快但存在明显短板：

| 原站方案的问题 | 自研（Vue3+Spring）的解法 |
|---|---|
| 业务规则（状态机/审批/对账）散落前端，可被绕过 | 全部收敛到 Spring 后端，接口级鉴权 |
| 前端直连表，越权与审计弱 | RBAC + 行级数据权限 + deal_events 审计流水 |
| 无自建后端难以做复杂报表/定时任务 | Spring 定时任务、ECharts 后台看板 |
| React 团队不熟 | Vue3 是团队主技术栈 |

### 1.3 核心价值点（复刻并强化的原型亮点）

1. 车辆 **Sold / Booked 状态闭环**：已售/已订车辆前端水印遮罩 + 后端锁定，杜绝误下单。
2. **6 步买家旅程**：Select → Approve → Pay → Export → Track → Delivered 全站引导。
3. 车辆 **收藏 + 对比（≤2 台）**，降低跨国比价成本。
4. 验车 **20 项标准化清单 + 强制照片组**，产出可打印报告（含 VIN/验车员）。
5. 交易全生命周期 **deal_events 审计流水**（谁在何时把订单改到何种状态）。
6. **7 段物流状态机** + 客户实时进度，交付代理移动端友好操作。
7. 定金分档按车价区间自动计算（运营可配置）。
8. **双支付通道**：Stripe 线上 + 人工转账（会计核对审批），适配国际买家。
9. **首版双语言 EN + AR（含阿拉伯语 RTL）+ 双币种（AED/USD）**；法语 FR 放 P2 迭代。

### 1.4 原型站调研摘要（功能来源）

| 维度 | 结论 |
|---|---|
| 公开页面 | 首页 / 车辆目录 / 车辆详情 / 对比 / 服务×5 / How it works / About / Blog / 联系表单 / 法务页 |
| 后台路由 | 客户收藏/支付/验车/订单；销售与销售主管；供应商与供应链主管(车源审核)；验车师；物流员；博客管理；admin |
| 隐含业务表 | vehicles、deals、deal_events、payments、leads、favorites、inspection_requests、listing_approvals、deposit_tiers、shipping_rates、customer_documents、delivery_steps、platform_settings 等（详见技术文档） |
| 营销数据 | 出口 2500+ 台、覆盖 35+ 国、客户 1800+ |

### 1.5 已确认决策（2026-09-09）

| 决策项 | 结论 |
|---|---|
| 技术栈 | 前端 Vue3 + 后端 Spring Boot(Java) 自研 |
| 数据库 | **PostgreSQL 16**（库 `autoxpor`） |
| 支付通道 | **Stripe 线上 + 人工转账（会计审批）** + 定金分档自动计算（按技术文档 §9/§6.6 方案落地） |
| 首版语言 | **English + العربية（含 RTL）** 全量；法语 FR 放入 P2 |

剩余未决事项见 §7。

---

## 2. 角色与权限

| # | 角色 | 说明 | 关键权限 |
|---|---|---|---|
| 1 | 游客 | 未登录 | 浏览目录/详情/服务/博客；提交询价；收藏与对比（登录后） |
| 2 | customer 客户 | 买家 | 收藏、对比、提交购车/验车请求、付款、上传文件、跟踪订单 |
| 3 | closer 销售 | 一线销售 | 领取分配给他的线索、跟进、创建成交 |
| 4 | closer_manager 销售主管 | 销售负责人 | 线索分配/重分配、请求流转、团队与业绩 |
| 5 | supplier 供应商 | 迪拜车源方 | 车源 CRUD（draft→提交审核）、报价管理 |
| 6 | supply_manager 供应链主管 | 车源审核人 | 审核上架/驳回、供应商档案、CSV 导入、品牌车系维护 |
| 7 | inspection 验车师 | 验车执行 | 领取验车单、20 项检查、上传证据、出报告 |
| 8 | delivery_agent 物流员 | 交付执行 | 更新 7 段物流状态、上传凭证、异常处理 |
| 9 | accountant 会计 | 财务 | 审批线上/人工收款、开发票、对账 |
| 10 | admin 超级管理员 | 平台运维 | 用户/角色、平台参数、支付、导入、博客、审计 |

> 一个账号可持有多个角色；登录后进入角色对应的默认工作台。

**数据权限要点**：客户仅见自己的收藏/订单/支付；closer 仅见分配给他的线索；供应商仅见自己车源；验车师仅见指派/可认领的验车单；物流员仅见交付给其承运的单子；admin 全量。

---

## 3. 功能需求总览

| 功能域 | P0（首版） | P1（二期） | P2（迭代） |
|---|---|---|---|
| 门户站 | 首页/目录/详情/服务页/联系/流程页、多语言 EN+AR(含 RTL)、USD 换算 | 对比、博客 | FR 与其他优化 |
| 账号 | 注册/登录/找回/角色后台 | 邀请开号、多角色切换 | 社交/OAuth |
| 客户中心 | 收藏、订单跟踪、付款 | 验车申请、文件上传 | 消息中心 |
| 销售协同 | 线索录入 | 分配、成交创建、团队看板 | 自动分配规则 |
| 车源供应链 | 供应商车源 CRUD+提交 | 主管审核、CSV 导入、品牌车系 | 批量编辑、价格建议 |
| 验车 | — | 20 项清单+照片+报告 | 移动端适配 |
| 支付财务 | Stripe+人工双通道、审批建单 | 定金分档、发票邮件 | 对账报表、退款 |
| 出口文件 | — | 文件类型字典、客户上传、催办 | 模板校验 |
| 物流 | — | 运价表、在线估价、7 段状态 | 实时地图 |
| 后台管理 | 用户/车辆/审核/参数 | 支付审批、导入、博客 | 审计查询、数据看板 |

---

## 4. 功能需求明细

### 4.1 公开门户（P0）

**4.1.1 首页**
- Hero 主标语 + 数据横幅（车辆/国家/客户数）
- 快捷找车条：品牌 / 车型 / 最大里程档 / 最少年份 / 价格区间（Advanced）
- 6 步流程展示区；精选车辆（Featured ≤ 8，后台可控）；5 项服务入口；底部 CTA（目录 / WhatsApp）
- 页脚：导航/服务/联系/法务链接/语言切换

**4.1.2 车辆目录 /catalogue**
- 筛选：品牌（级联车型）、里程、年份、价格区间(AED)、状态、仅精选
- 排序：价格↑↓、里程、最新
- 卡片要素：主图、Featured 角标、**Sold/Booked 水印遮罩**、车型年份、价格（AED 主显 + USD 可选）、关键参数、收藏♥、对比勾选、查看详情
- 分页 + 加载态/空态

**4.1.3 车辆详情 /vehicle/:id**
- 多图灯箱；Sold/Booked 状态逻辑与按钮禁用
- 规格表：年份/里程/燃油/变速箱/颜色/车门/排量/方向盘/数量；多语言描述
- 操作：WhatsApp 联系销售、**预约验车（付费）**、购车询价、收藏（登录后）
- VIN/底盘号对游客隐藏（成交/验车环节才可见，防绕平台）
- 同品牌/价位相关推荐

**4.1.4 车辆对比 /compare?v1=&v2=**
- 最多 2 台入对比栏；规格逐行对比，相同项高亮；底部各自"查看详情"CTA

**4.1.5 服务页 ×5（sourcing / inspection / export-documents / shipping / customization）**
- 统一结构：icon + tagline + hero + 流程 + benefits + CTA（验车页可"预约验车"、物流页可"在线估价"）

**4.1.6 其他公开页**
- How it works（6 步详解）、About、Blog（列表/主题/详情，SEO）、Contact（主题：general/quote/complaint/partnership/other → 生成 lead）、Legal（条款/隐私）

**4.1.7 多语言与多币种（首版 EN + AR）**
- 全站 key 化文案；首版 **English + العربية（RTL 布局）** 两套全量；法语 FR 留待 P2
- AED/USD 换算（汇率后台配置）

### 4.2 账号与角色体系（P0）

- 邮箱+密码注册/登录（≥6 位）、找回密码、邀请设置密码
- JWT 登录态 + 多角色工作台默认页；个人资料（姓名/国家/电话）
- 供应商补充：公司名、联系电话（可多个）

### 4.3 客户自助中心（P0/P1）

| 模块 | 功能点 |
|---|---|
| 收藏 | 增删收藏、收藏列表、跳转详情/发起请求 |
| 我的订单 | 订单卡/列表、7 段物流进度条、事件时间线（每段含义文案）、文件待办提醒 |
| 支付 | 支付历史（金额/方式/状态）、未支付单续付 |
| 验车申请(P1) | 申请状态时间线（pending_payment→paid→in_progress→completed/canceled）、下载报告 |
| 文件中心(P1) | 按出口清单上传护照/进口许可/POA/报关单等 |

### 4.4 销售协同 closer / closer_manager（P1）

- 线索池：来源（表单/WhatsApp/车辆请求）聚合、筛选、分配/重分配、状态流转（new→assigned→contacted→deal）
- closer 工作台：我的线索、待跟进、今日提醒；一键转成交（选 vehicle + customer + 费用项）
- 团队：成员/角色/简单业绩看板（成交数、金额）

### 4.5 车源与供应链 supplier / supply_manager（P0/P1）

- **供应商**：新建车源（品牌/车型/年份/里程/排量/变速箱/燃油/颜色/门数/方向盘/数量/成本价/售价/VIN/多图/多语言描述/是否精选）→ 草稿 → 提交审核；查看驳回原因并修改重提
- **供应链主管**：
  - 审核台：pending→approved（发布，记 published_at）/ rejected（填原因）
  - CSV 批量导入/更新（模板：make, model, year, mileage, price_aed, fuel_type, transmission, color, doors, images, status, is_featured, quantity…）
  - 供应商档案管理；品牌/车系字典维护
- 成本( dealer_price_aed )与售价分离，毛利仅供内部查看

### 4.6 验车 inspection（P1）

- 客户付款后自动生成验车单（paid=新单）→ 验车师认领/指派 → in_progress → completed / canceled
- 验车费：后台参数可配（inspection_price）
- **20 项清单 × 5 组**：A 认证与 VIN / B 外观 / C 内饰功能电子 / D 机械与电动 / E 配件与出口就绪；每项含检查要点与**必拍照片组**（车头/车尾/左右/车门/内饰前后/引擎舱/轮胎/钥匙等）
- 生成可打印验车报告（PDF/HTML 打印：VIN、车辆、检查员、分组结果、照片、签名）
- 严重问题可取消订单并引导退款

### 4.7 支付与财务（P0/P1）

- 通道：Stripe 线上支付 + **manual 人工转账**（客户传回单）
- 状态机：`pending → stripe_approved(webhook) / accountant_approved(人工核对) → canceled/failed`
- **会计审批通过 = 自动建单**（生成 deal status=paid）并写 deal_events
- 定金分档（按车价区间配置比例自动计算），尾款于文件就绪/发运前收取
- 金额以"分"存整数防浮点；币种 AED/USD
- 收款后邮件发票；支付列表含筛选与审批操作

### 4.8 出口文件管理（P1）

- 文件类型字典：passport / import_license / power_of_attorney / customs_declaration / other
- 流程：requested → received → export_docs_ready；客户收邮件+站内提醒上传；内部核对后置 ready
- 文件服务费：后台按单据配置，计入报价

### 4.9 物流交付（P1）

- 运价表：目的国 × 运输方式 → AED 运费（启用开关、排序）
- 在线估价：选目的国→选方式→运费+固定费+附加项=合计
- **7 段状态机**：documents_requested → documents_received → export_docs_ready → shipping_date_confirmed → shipped(在途) → arrived_at_port → delivered
- 物流员工作台：按状态过滤、逐段勾选、上传凭证（提单/照片/签收单）、页面进度百分比
- 客户订单页实时进度条 + 状态变更站内/邮件通知
- 异常：文件退回（回退到 received）、港口滞留备注

### 4.10 运营后台 admin

| 模块 | 功能 |
|---|---|
| 用户 | 列表、角色赋权（多角色）、启停、重置密码、邀请开号 |
| 车辆 | 全量管理、上下架、精选位、Sold 标记保护 |
| 导入 | CSV 批量导入/更新车辆 |
| 品牌车系 | 字典维护 |
| 支付 | 线上/人工收款审批、失败记录 |
| 参数 | 验车价、定金档位、运价表、固定费、文档费、汇率 |
| 博客 | 文章/主题/SEO |
| 审计 | deal_events 全量查询 |

### 4.11 通知与沟通

- 邮件：注册验证/重置密码/验车预约/支付结果/文件催办/物流节点/发票（模板化）
- WhatsApp：wa.me 深链 + 预填消息（免开发）；后续可接 Business API
- 站内通知中心（P2）

---

## 5. 核心业务流程与状态机

### 5.1 买家旅程（对外 6 步）

```mermaid
flowchart LR
  A[1 选车<br/>浏览/收藏/对比] --> B[2 确认<br/>预约验车+报告]
  B --> C[3 付款<br/>定金→审批→尾款]
  C --> D[4 出口文件<br/>收集/就绪]
  D --> E[5 物流跟踪<br/>7段实时]
  E --> F[6 交付<br/>签收/售后]
```

### 5.2 对内主流程（线索 → 交付）

```mermaid
flowchart LR
  L[线索 lead] -->|分配| CL[closer 跟进]
  CL -->|建成交| D1[deal 报价]
  D1 -->|客户付款| P[payments 审批]
  P -->|会计通过| D2[deal=paid + 事件]
  D2 --> I[验车 paid→completed]
  I -->|通过| DOC[出口文件 3段]
  DOC --> SHIP[物流 7段]
  SHIP -->|delivered| DONE[完结]
```

### 5.3 车辆状态机

```mermaid
stateDiagram-v2
  [*] --> draft : 供应商新建
  draft --> pending_approval : 提交审核
  pending_approval --> published : 主管通过
  pending_approval --> draft : 驳回(带原因)
  published --> reserved : 下订
  reserved --> sold : 完成交易
  reserved --> published : 取消释放
  published --> sold : 直接成交
```

### 5.4 支付状态机

```mermaid
stateDiagram-v2
  [*] --> pending
  pending --> stripe_approved : Stripe webhook
  pending --> accountant_approved : 会计核对人工转账
  stripe_approved --> accountant_approved : 会计终审(可选)
  accountant_approved --> [*] : 自动生成deal(paid)
  pending --> canceled
  pending --> failed
```

### 5.5 状态枚举汇总（建表依据）

| 枚举 | 取值 |
|---|---|
| vehicle.status | draft / pending_approval / published / reserved / sold / rejected |
| listing_approvals.status | pending / approved / rejected |
| inspection_request.status | pending_payment / paid / in_progress / completed / canceled |
| payments.status | pending / stripe_approved / accountant_approved / canceled / failed |
| payments.payment_method | stripe / manual |
| deal 物流子状态 | documents_requested / documents_received / export_docs_ready / shipping_date_confirmed / shipped / arrived_at_port / delivered |
| 客户文件类型 | passport / import_license / power_of_attorney / customs_declaration / other |
| lead 主题 | general / quote / complaint / partnership / other |

---

## 6. 非功能需求

| 维度 | 要求 |
|---|---|
| 安全 | bcrypt 密码；JWT；接口级 RBAC + 行级数据权限；文件类型/大小校验；金额整数分；支付回调验签与幂等 |
| 性能 | 目录首屏 < 1.5s；列表 < 500ms；Redis 缓存热门目录/字典/汇率 |
| 审计 | 交易状态变更全量写 deal_events（人/时/原因） |
| 可用性 | 关键流程人工兜底（线下支付、验车异常、物流异常） |
| 国际化 | 文案 key 化、AR RTL、日期/货币本地化 |
| 兼容 | Chrome/Edge/Safari 最近两版；后台桌面为主，验车/物流工作台做移动端友好（H5 自适应） |

---

## 7. 待确认问题（已确认项见 §1.5）

**已确认**：数据库 PostgreSQL 16 ｜ 支付走 Stripe + 人工转账 + 定金分档 ｜ 首版语言 EN + AR（FR 挪 P2）。

剩余待确认：
1. **验车执行方**：自营验车员，还是接入第三方验车公司？
2. **首版车源规模**：决定是否需要 Elasticsearch（≤ 千台用 PG 索引即可）。
3. **移动端**：验车/物流高频场景是否需要独立小程序/App（P2 可先做 H5 自适应）。
4. **本地化支付补充（可选）**：除 Stripe + 人工转账外，是否需要针对特定市场增加本地通道（P2 评估）。
