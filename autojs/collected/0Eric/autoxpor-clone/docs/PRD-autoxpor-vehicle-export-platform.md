# 汽车出口平台（参照 autoxpor.io）需求文档

> **⚠️ 本文档为 v1.0 原型拆解稿（2026-09-08），已被 v2.1 取代。**
> 现行定稿以 `REQUIREMENTS.md`（需求）与 `TECHNICAL-DESIGN.md`（技术设计）为准。
> v2.1 已确认：PostgreSQL 16 ｜ 支付 Stripe + 人工转账 ｜ 首版语言 EN + AR（FR 挪 P2）。
> 本文件保留作 autoxpor.io 调研拆解的过程参照。

> 版本：v1.0（已存档）｜ 日期：2026-09-08
> 调研对象：https://autoxpor.io（AutoXpor — Automotive Export Dubai）
> 用途：以 autoxpor.io 为原型参照，规划一个"迪拜二手车出口全托管平台"（公开门户 + 多角色运营 SaaS + 买家自助服务）的完整需求与实现方案。

---

## 目录

1. [产品概述](#1-产品概述)
2. [原型站调研结论](#2-原型站调研结论autoxporio)
3. [目标用户与角色权限](#3-目标用户与角色权限)
4. [功能需求明细](#4-功能需求明细)
5. [核心业务流程与状态机](#5-核心业务流程与状态机)
6. [技术框架选型](#6-技术框架选型)
7. [数据库设计（核心表）](#7-数据库设计核心表)
8. [实现方式与分期计划](#8-实现方式与分期计划)
9. [非功能需求](#9-非功能需求)
10. [待确认问题](#10-待确认问题)

---

## 1. 产品概述

### 1.1 产品定位

**一句话**：连接"迪拜二手车货源"与"全球买家"的 B2B2C 汽车出口全托管平台——买家在线选车、预约验车、支付定金/尾款，平台负责出口文件、物流订舱并实时同步状态，直至车辆门到门交付。

### 1.2 产品目标

- **对外（买家侧）**：降低跨境买车的信任与操作门槛——验车报告 + 可追踪物流 + 分阶段付款，把"看不见的车"变成"可确认、可追责的服务"。
- **对内（运营侧）**：一套支持 **9 类角色** 协同的内部 SaaS：供应商上传车源 → 供应链主管审核 → 销售跟进线索 → 财务审批收款 → 验车师验车 → 物流员交付。
- **平台侧**：沉淀 3 种可复用能力——车辆目录/交易引擎、多角色工作流引擎、验车/物流状态跟踪体系。

### 1.3 业务指标参考（原型站宣传值）

- 出口车辆 2,500+、覆盖国家 35+、满意客户 1,800+
- 服务链路：Sourcing（找车）→ Inspection（验车）→ Export Documents（出口文件）→ Shipping（运输）→ Customization（出口前整备）

---

## 2. 原型站调研结论（autoxpor.io）

### 2.1 业务形态

| 维度 | 结论 |
|---|---|
| 主体 | AutoXpor — Automotive Export Dubai（迪拜汽车出口商，联系邮箱 contact@autoxpor.ae） |
| 地域 | 货源在迪拜（UAE），买家面向全球 35+ 国家 |
| 商业模式 | 车源差价/佣金 + 验车费 + 出口文件服务费 + 物流运费，均为 AED 计价（辅以 USD 展示） |
| 语言 | 三语站：English / Français / العربية |
| 获客 | 站内询价表单（lead）+ WhatsApp 一键联系 + 博客 SEO |

### 2.2 前端路由 / 页面清单（实测拆解）

**公开站**：`/`（首页）、`/catalogue`（车辆目录）、`/vehicle/:id`（车辆详情）、`/compare`（车辆对比）、`/services` + `/services/:slug`（5 项服务）、`/how-it-works`（6 步流程）、`/about`、`/blog` + `/blog/:slug` + `/blog/topic/:slug`、`/legal/:page`、`/contact#contact-form`。

**账号体系**：`/login`、`/register`、`/reset-password`、`/set-password`、`/auth/callback`（第三方/OAuth 回调）。

**角色工作台**（前缀 `/dashboard/`）：

| 角色 | 页面 |
|---|---|
| 客户 customer | 概览、`customer/favorites` 收藏、`customer/payments` 支付、`customer/inspections` 验车、`customer/deals/:id` 订单跟踪 |
| 销售 closer | 联系请求、询价请求、成交 deal、跟进列表 |
| 销售主管 closer-manager | 线索 leads、联系请求、车源、请求分配、团队管理 |
| 供应商 supplier | 我的成交、`supplier/vehicles/new` 新建车源 |
| 供应链主管 supply-manager | 车源审核 approvals、车源、请求、供应商列表、新建车源 |
| 物流员 delivery-agent | 运输单 shipments（按状态过滤）+ 交接清单 |
| 验车团队 inspection | 验车任务、`inspection/requests/:id` 检查单填写 |
| 博客管理员 blog-manager | 文章、主题 |
| 系统管理员 admin | 用户、品牌、车源列表、车源导入、支付审批、平台参数设置、博客 |

### 2.3 技术栈实测（静态拆解，非官方确认）

从前端 JS bundle 与页面行为推断：

| 层 | 采用 | 佐证 |
|---|---|---|
| 前端 | **React 18 + Vite** SPA（无 SSR），React Router，无构建痕迹表明使用 Tailwind 风格原子类 | `/vite.svg`、`<div id="root">`、单 bundle |
| BaaS 后端 | **Supabase**（PostgreSQL 托管 + Auth + Storage + Realtime） | bundle 中大量 `supabase.from("xxx").select/insert/update` 直连调用 |
| 支付 | **Stripe**（线上卡支付 + webhook 回调置 stripe_approved） | 大量 stripe 常量、支付意图处理 |
| 邮件 | **Resend**（事务邮件，含发票 HTML 模板） | 引用出现 |
| 图片/外链 | Pexels 图源 + Supabase Storage | 占位图 `images.pexels.com` |
| 构建平台 | 疑似 bolt.new 生成并部署 | `bolt.new/badge.js`、og 默认图来自 bolt.new |

> 架构特征：**无自建后端服务**——前端直连 Supabase 表/RLS 策略鉴权（BaaS 模式）；Stripe/Resend 走平台函数/密钥。该模式开发快，但业务状态机、对账、审批都在前端编排，合规与审计较弱。**自建版本建议采用独立后端**（见 §6）。

### 2.4 可提炼的产品亮点（复刻要点）

1. 车辆卡片状态角标与"可售/已订/已售"闭环（Sold / Booked 全屏水印遮罩，杜绝已售车继续付款）。
2. 6 步买家旅程（Select → Approve → Pay → Export → Track → Delivered）贯穿全站引导。
3. "收藏 + 对比（最多 2 台）"降低比价成本。
4. 验车 20 项标准化检查单 + 强制照片组，生成可打印报告（带 VIN/检查员）。
5. 交易全生命周期事件流水 `deal_events`（谁、何时、改到什么状态）——可审计。
6. 出口文件清单化收集（护照/进口许可/授权书 POA/报关单等），客户自助上传。
7. 物流节点 7 段状态机 + 客户可见进度百分比。
8. 定金分档自动计算（按车价区间配置比例）——运营可动态调参。

---

## 3. 目标用户与角色权限

### 3.1 角色总览（RBAC）

| # | 角色 | 说明 | 主要权限 |
|---|---|---|---|
| 1 | 游客 | 未登录访问者 | 浏览目录/详情/服务/博客；收藏与对比仅本地或需登录；提交询价 |
| 2 | customer 客户 | 买家 | 收藏、对比、提交购车/验车请求、付款、上传文件、跟踪订单 |
| 3 | closer 销售跟进 | 一线销售 | 领取/处理线索与联系请求，创建成交，维护客户关系 |
| 4 | closer_manager 销售主管 | 销售团队负责人 | 线索分配、请求流转、团队管理、数据看板 |
| 5 | supplier 供应商 | 迪拜车源方 | 新建/编辑车源（草稿→提交审核）、管理报价与库存数量 |
| 6 | supply_manager 供应链主管 | 车源审核人 | 审核上架/驳回、供应商档案、批量导入 |
| 7 | inspection 验车师 | 第三方/内部验车 | 领取验车任务、按检查单验收并上传证据、出具报告 |
| 8 | delivery_agent 物流员 | 承运执行 | 更新 7 段物流状态、上传交接/签收凭证、处理异常 |
| 9 | accountant 会计 | 财务 | 审批线上（Stripe）与人工（转账）收款、生成发票/成交单 |
| 10 | admin 超级管理员 | 平台运维 | 全部后台：用户、参数、支付、导入、博客、审计 |

> 原站未单列 accountant 路由但存在 `accountant_approved` 状态与"会计审批生成成交"逻辑，自建版将其独立为显式角色。

### 3.2 权限矩阵要点

- 车辆**发布前**须 supply_manager 审核（listing_approvals: pending→approved/rejected）。
- 客户只能对自己创建的 deals / inspection_requests / favorites / payments 操作。
- 支付审批仅 accountant/admin；物流状态更新仅 delivery_agent/admin。
- closer_manager 可给 closer 分配线索；closer 只能看到分配给自己的线索与成交。

---

## 4. 功能需求明细

> 优先级定义：**P0** 首版必须；**P1** 二期；**P2** 迭代优化。

### 4.1 公开门户站（P0）

#### 4.1.1 首页
- Hero 大图 + 主标语"Global Car Export, Simplified & Trusted"，副标"From sourcing to delivery, we manage everything."
- 数据横幅：2,500+ 车辆 / 35+ 国家 / 1,800+ 客户。
- 顶部快捷找车条：Make（全部品牌/具体品牌）、Model、最大里程档位（20k/50k/100k/150k/200k/不限）、最少年份档位（2024+…2015+），+ Advanced（展开价格区间 min/max）。
- 流程区：6 步买家旅程卡片。
- 精选车辆 Featured（≤8 台，运营位）。
- 服务入口（5 项服务卡）+ "View all"。
- 底部 CTA："Ready to export?" → 目录 / WhatsApp。
- 页脚：导航/服务/联系方式/legal（cgu/cgv/mentions-legales）/社媒；多语言切换 EN/FR/AR；币种 AED/USD 切换。

#### 4.1.2 车辆目录 Catalogue
- 筛选：品牌（多选/级联车型）、最大里程、最少年份、价格区间(AED)、状态(全部/在售/已订/已售，管理端可筛)、仅看精选。
- 排序：价格升/降、里程升序、最新上架。
- 列表：响应式卡片网格；卡片要素——主图、Featured/角标、Sold/Booked 遮罩水印、名称(Make Model Year)、价格（AED 主价，可折算 USD）、关键参数（里程/变速箱/燃油）、收藏♥、对比勾选、View details。
- 分页/无限加载；空态与加载骨架。

#### 4.1.3 车辆详情 /vehicle/:id
- 图片灯箱（多图 + 首图主图 + 左右切换 + 缩略图）。
- 状态逻辑：Sold → 全屏"SOLD"水印 + 禁用购买按钮；reserved 或 quantity=0 → "BOOKED" 角标提示。
- 价格与报价术语：车价（AED）、可显示的估价说明；运价为到目的国估算（最终以报价单为准）。
- 规格表：年份/里程/燃油/变速箱/颜色/内饰色/车门/排量/方向盘位置/数量；描述（多语言：en + fr + full）。
- 操作区：Contact sales（WhatsApp 预填车型消息）、**Request Inspection（预约验车，付费）**、提交购车/询价请求、收藏（登录后）。
- VIN/底盘号仅在成交/验车环节展示（避免客户私下成交绕过平台）。
- 相关推荐（同品牌/同价段）。

#### 4.1.4 车辆对比 /compare?v1=&v2=
- 支持从目录/详情收藏最多 2 台加入对比。
- 参数逐行对比：规格类同值高亮"相同点"，差异显示为普通行；描述区显示两车 description 对照；底部两个"View vehicle" CTA。
- 无车辆时引导"去目录挑选"。

#### 4.1.5 服务页 ×5（/services/:slug）
每页统一结构：icon + title + tagline + hero 文案 + 服务步骤 + benefits 列表 + 差异化 CTA：

| slug | 内容要点 | CTA |
|---|---|---|
| sourcing | 找车（找不到/要特定配置），结构化流程 "把不相关选项过滤掉" | 联系销售/提交需求 |
| inspection | 验车、"Verified condition. Zero surprises"、验证 VIN/机械/事故/电子件 | **Request an Inspection（在线预约）** |
| export-documents | 出口清关文件全托管、注册证/清关/合规 | 咨询 |
| shipping | 迪拜→全球门到门、多运输方式报价 | **Get a Shipping Quote（在线估价）** |
| customization | 出口前整备：预检/视觉升级/保护（方向盘左右舵等） | 咨询 |

#### 4.1.6 其他公开页
- **How it works**：6 步长页 + 每步说明 + CTA。
- **About**：公司介绍 + 数据横幅 + 差异化卖点。
- **Blog**：文章列表、按主题过滤、详情页；运营发布（SEO）。
- **Contact**：表单（主题：General / Request a Quote / Complaint / Partnership / Other）+ 成功后提示；提交即生成 lead 进入销售池；页面同时提供 WhatsApp/邮箱联系方式。
- **Legal**：cgu（使用条款）/ cgv（销售条款，含车辆以清单描述为准销售、保修条款）/ privacy / mentions。

#### 4.1.7 多语言 i18n
- 全站 key 化文案，至少 EN/FR/AR（RTL 布局支持阿拉伯语）；车辆描述支持多语言字段。
- 币种：AED 主计价，USD 展示换算（汇率后台可配）。

### 4.2 账号体系（P0）

- 邮箱+密码注册/登录（密码≥6位）、忘记密码、邀请设置密码（管理员给内部角色开号 → /set-password）、OAuth 回调兜底。
- 登录后进入各自角色工作台首页；一个账号可同时持有多个角色（如 admin+inspection）。
- 个人资料：姓名、联系方式、国家/城市、收款偏好；供应商补充公司/电话。

### 4.3 客户自助工作台（P0/P1）

| 模块 | 功能 |
|---|---|
| 收藏 Favorites | 增删收藏；展示车辆卡片；可跳转详情/发起请求 |
| 我的订单 Deals | 订单卡片/列表，含 7 段物流进度条 + deal_events 时间线（每段状态文案解释）；文档待办提醒 |
| 支付 Payments | 历史支付列表（金额/方式/状态徽章）；未支付单继续付款 |
| 验车 Inspections | 我的验车申请（pending_payment/paid/in_progress/completed/canceled）状态时间线；上传验车所需文件；下载验车报告 |
| 文件中心 | 按出口文件清单上传护照/进口许可/POA/报关单等（customer_documents） |

### 4.4 销售协同（closer / closer_manager）（P1）

- 线索池：询价表单/车辆请求生成的 leads 统一沉淀；支持按来源/车型/国家筛选；closer_manager 分配/重新分配（leads→closer）；"抢单"或指派。
- closer 工作台：今日跟进、未处理请求数、我的 leads、我创建的 deals；一键切换为成交（deal）并关联 vehicle/customer。
- 联系请求（contact-requests）列表：读状态、转 deal、备注留痕。
- 团队管理：成员列表、角色、业绩简单看板（成交数/金额）。
- 交易创建：选择 vehicle + customer + 运费/验车/文件服务费用 → 生成订单报价（deal 前置状态）。

### 4.5 车源与供应链（supplier / supply_manager）（P0/P1）

- **供应商端**：新建车源表单（make/model/year/mileage/price_aed/经销商底价/currency/fuel/transmission/color/interior/doors/engine_capacity/steering_side/VIN/quantity/多图上传/多语言描述/是否精选）→ 保存为 draft → 提交审核；查看审核状态与驳回原因；编辑在售车源。
- 车源列表筛选：status（draft/pending_approval/published/reserved/sold/rejected）。
- **供应链主管**：
  - 审核台 listing_approvals：pending→**approved（车辆变 published + published_at）**/ rejected（填原因，通知供应商）。
  - 批量导入：CSV 模板列 `make, model, year, mileage, price_aed, fuel_type, transmission, color, doors, images, status, is_featured, quantity, created_at`（镜像原站字段），导入预览与错误行报告。
  - 供应商档案管理：启用/停用、联系信息（supplier_phone_numbers）、历史合作。
  - 品牌 / 车型字典管理（brands + car_models：品牌下挂车型下拉）。
- 价格与利润：dealer_price_aed（成本）与 price_aed（售价）分开存，平台可计算毛利 margin_aed（供主管查看，不对外）。

### 4.6 验车服务（inspection）（P1）

- 客户付款 → inspection_request 状态 paid（New）→ 验车师接单 → in_progress → completed / canceled。
- 验车价格：平台参数 inspection_price_cents 全局可配（默认如 5,000 分 = 50 AED 档，可按档位扩展）。
- **检查清单（20 项，5 组）**（镜像原站模板）：
  - A 认证类：① VIN/底盘号与发票/供应商文件一致（拍照：VIN 铭牌）；② 型号/配置/年份版本确认；…
  - B 外观/车身
  - C 内饰/功能/电子
  - D 机械/混动 EV/基础操作
  - E 配件/出口就绪/最终放行（含随车附件清单拍照）
- 每项：通过/异常 + help 提示 + **必拍照片组**（Front exterior / Rear / Left / Right / VIN / Odometer / Dashboard / Front interior / Rear interior / Engine bay / Wheels & tires / Keys…）。
- **可打印验车报告**：抬头 AutoXpor、VIN、车辆名称、检查员姓名、日期、分组结果、照片、签字位。
- 验车结论影响交易：严重问题 → 可取消（canceled + 退款流程提示）；通过 → 进入出口文件阶段。

### 4.7 支付与财务（P0/P1）

- 付款方式：**Stripe 线上卡支付** 与 **人工转账（manual，客户上传回单）**。
- 支付状态机（payments）：`pending → stripe_approved / accountant_approved → canceled / failed`。
  - Stripe 支付成功由 webhook 置 stripe_approved；
  - 人工转账由会计在后台核对后置 accountant_approved（approve 时记录 approved_by/approved_at）。
- **会计审批 = 建单动作**：审批通过时自动按 lead/vehicle/customer 生成 deal（status=paid）并写 deal_events（note：由会计审批创建）。
- **定金分档**（deposit_tiers）：按车价区间 min_price_aed~max_price_aed 配置定金比例（percentage）+ sort_order；下单时按档位自动计算应付定金；尾款在出口文件就绪/发运前收取。
- 金额以"分"存储避免浮点误差；币种 aed/usd 双记录。
- 发票/收据：确认收款后邮件发送发票模板（HTML 邮件：AutoXpor 抬头 + 明细表）；支持下载。
- 收款记录页：状态筛选（All/Pending/Stripe Approved/Accountant Approved/Canceled/Failed）+ 方式（stripe/manual）+ 审批按钮。
- 每笔交易对应 payments.metadata（lead_id/vehicle_id/request_id），支持从 deal 回查。

### 4.8 出口文件管理（P1）

- **文件类型字典**：Passport / Import License / Power of Attorney / Customs Declaration / Other（文档清单按国家/交易动态提示）。
- 状态机（deals 子状态）：`documents_requested → documents_received → export_docs_ready`。
- 客户收到邮件+站内提醒"文件待上传"→ customer_documents 上传（图片/PDF）→ 内部核对 → 全部齐备置 export_docs_ready。
- 出口文件服务费：后台按单据配置（label + cost，如 export document cost），计入报价单。

### 4.9 物流交付（P1）

- **运价表**（shipping_rates）：destination_country × shipping_method（如 "20 feet container"）→ rate_aed + is_active + sort；另有 shipping_fixed_costs 固定费用。
- **在线估价**：选目的国 → 联动可选运输方式 → 单价 + 固定费 + 附加项（amount_aed 合计）→ 报价合计（客户可先估后确认）。
- 客户确认 → 运输单（shipment）进入 7 段流程：
  `documents_requested → documents_received → export_docs_ready → shipping_date_confirmed → shipped(Shipped / In Transit) → arrived_at_port → delivered(Delivered to Customer)`
- 交付代理工作台：按状态过滤（paid/shipped/shipping_in_progress/handoff_delivery/delivered…）；进入每单执行 7 段步骤勾选，页面进度 = 已完成段/总段；每段附说明与可选凭证上传（提单/照片/签收单）。
- 客户订单页实时展示进度条 + 每段时间与说明；状态变更通知（站内/邮件）。
- 异常处理：报关材料退回（回退到 documents_received）、港口滞留备注。

### 4.10 运营后台 admin（P0 起，随角色逐步开放）

| 模块 | 功能 |
|---|---|
| 用户管理 | 列表/搜索/角色赋权（支持多角色）/启停/重置密码/邀请开号 |
| 车辆管理 | 全量列表、编辑、上下架、设置精选位、Sold 标记；已售保护 |
| 车辆导入 | CSV 批量导入/更新（含 images 多图列） |
| 品牌车系 | brands/car_models CRUD（决定目录筛选级联） |
| 支付审批 | 见 4.7；同时查看 Stripe 失败/取消记录 |
| 参数设置 | platform_settings key-value：inspection_price_cents、deposit_tiers 表格编辑、shipping_rates 表格编辑、shipping_fixed_costs、export document cost、USD 汇率 |
| 博客 | 文章/主题管理（markdown/富文本）、slug 与 SEO 字段 |
| 审计 | deal_events 全量流水查询（交易级） |

### 4.11 通知与沟通（P1）

- 事务邮件（Resend/自建 SMTP）：注册验证、重置密码、验车预约确认、支付成功/待审批、文件催办、物流节点更新、发票。
- WhatsApp：站内各 CTA 用 wa.me 深链 + 预填消息（车型/链接），轻量免开发接入；进阶接 WhatsApp Business API。
- 站内消息/通知中心（可选 P2）。

---

## 5. 核心业务流程与状态机

### 5.1 买家旅程（对外 6 步）

```mermaid
flowchart LR
  A[1 Select Your Car<br/>浏览目录/收藏/对比] --> B[2 Approve It<br/>预约验车+验车报告确认]
  B --> C[3 Pay It<br/>定金→审批→尾款]
  C --> D[4 Export Document<br/>文件收集/出口就绪]
  D --> E[5 Track Your Shipping<br/>7段物流实时跟踪]
  E --> F[6 Got Delivered<br/>签收/售后]
```

### 5.2 对内主流程（线索→交付）

```mermaid
flowchart LR
  L[线索 lead<br/>询价/WhatsApp/车辆请求] -->|分配| CL[closer 跟进]
  CL -->|创建成交| D1[deal<br/>报价确认]
  D1 -->|客户支付| P[payments 审批<br/>Stripe/人工]
  P -->|会计审批通过| D2[deal status=paid<br/>+ deal_events]
  D2 --> I[验车 inspections<br/>paid→in_progress→completed]
  I -->|通过| DOC[出口文件<br/>requested→received→ready]
  DOC --> SHIP[物流 7 段<br/>确认船期→在途→到港→交付]
  SHIP -->|delivered| DONE[订单完结]
```

### 5.3 车辆状态机（listing）

```mermaid
stateDiagram-v2
  [*] --> draft : 供应商新建
  draft --> pending_approval : 提交审核
  pending_approval --> published : 供应链主管通过
  pending_approval --> draft : 驳回（带原因）
  published --> reserved : 下订/quantity=0
  published --> sold : 完成交易
  reserved --> sold : 完成交易
  reserved --> published : 订单取消释放
  draft --> rejected : 审核直接驳回（不可发布）
```

### 5.4 支付状态机

```mermaid
stateDiagram-v2
  [*] --> pending
  pending --> stripe_approved : Stripe webhook
  pending --> accountant_approved : 会计核对人工转账
  pending --> canceled
  pending --> failed
  stripe_approved --> accountant_approved : 会计终审(可选)
  accountant_approved --> [*] : 自动生成 deal(paid)
```

### 5.5 关键状态枚举汇总（建表参考）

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

## 6. 技术框架选型

### 6.1 现状（autoxpor.io 实测） vs 推荐（自建）

| 层 | 原型站实测 | 自建推荐（本方案） | 理由 |
|---|---|---|---|
| 前端框架 | React 18 + Vite SPA | **Vue3 + Vite**（或 Nuxt3 做 SSR 版公开站） | 贴合团队技术栈（Vue3 熟练），SPA 与 SSR 可共用组件 |
| UI 组件库 | 手写原子类样式 | **Element Plus**（后台）/ 自定义门户皮肤 | 后台表格表单效率高；门户站独立设计 |
| 状态管理 | — | **Pinia** | 收藏/对比/多角色菜单/语言 |
| i18n / RTL | 自研 key 化 | **vue-i18n**（EN/FR/AR，AR 启用 RTL） | 结构化管理文案 |
| 后端 | 无（Supabase BaaS 直连） | **Spring Boot 3.x**（Java 17+） | 业务状态机/审批/对账/权限必须服务端把关，避免前端可绕过 |
| 鉴权 | Supabase Auth | **Spring Security + JWT**（access+refresh），Redis 会话 | 多角色 RBAC + 接口级鉴权 |
| 数据库 | Supabase PostgreSQL | **MySQL 8.x**（主库，团队最熟）*或 PostgreSQL* | 事务强约束状态机；如车辆扩展属性多可 PG 用 jsonb |
| 缓存 | — | **Redis**：车辆列表缓存/汇率/验证码/分布式锁 | 目录高并发读 |
| ORM | — | **MyBatis-Plus** | 团队已熟练 |
| 文件存储 | Supabase Storage | **MinIO / 阿里云 OSS**（车辆图、验车照片、客户文件、验车 PDF） | 对象存储 + 签名 URL 私有读 |
| 支付 | Stripe | **Stripe（海外收款）**，另预留对公转账人工审批流程 | 国际买家主流；人工通道兜底（符合原站双通道） |
| 邮件 | Resend | **Spring Mail + 模板（或 SendGrid/Resend API）** | 事务邮件、发票 |
| 即时通知 | Supabase Realtime | **WebSocket（Spring + STOMP）/ SSE** | 物流节点实时推给客户 |
| 消息/任务 | — | 定时任务（验车超时提醒、物流节点提醒）；高并发可上 RabbitMQ | 团队已有 MQ 实践经验 |
| 搜索 | 前端筛选 | 目录量大后接 **Elasticsearch / OpenSearch**（P2） | 首版 MySQL 索引即可 |
| 报表 | — | ECharts（看板/业绩/对账） | 后台运营 |
| 部署 | 托管 | **Docker Compose**（mysql/redis/minio/nginx/前后端）；CI 可选 Jenkins/GitHub Actions | 单机可跑，后续平滑上 K8s |

### 6.2 推荐架构图

```mermaid
flowchart TB
  subgraph FE[前端 - 同一套 Vue3 代码库两个入口]
    P[门户站 Nuxt3/SSR<br/>目录/详情/服务/SEO]
    D[运营工作台 SPA<br/>10 类角色路由]
  end
  subgraph BE[后端 Spring Boot 3]
    GW[API Gateway<br/>认证/鉴权/RBAC]
    AUTH[账号与角色]
    CAT[车辆目录/品牌车系/导入]
    MKT[线索/销售协同]
    TRADE[订单/成交/事件流水]
    PAY[支付/对账/发票]
    INSP[验车]
    DOC[出口文件]
    LOG[物流/运价]
    ADM[平台参数/审计]
  end
  subgraph DATA[数据层]
    MYSQL[(MySQL 8<br/>业务主库)]
    REDIS[(Redis<br/>缓存/会话)]
    MINIO[(MinIO/OSS<br/>图片·文件)]
  end
  FE -->|HTTPS/JSON| GW
  GW --> BE
  BE --> MYSQL & REDIS & MINIO
  PAY -.->|Webhook| BE
  BE -.->|邮件| SMTP[邮件服务]
```

### 6.3 前端工程结构建议（monorepo 内两个 app）

```
frontend-web/      # 门户站（公开路由 + SSR 可选）
frontend-admin/    # 工作台（/dashboard/xx，按角色动态菜单）
packages/ui        # 共享组件（车辆卡片、状态徽章、时间线）
packages/i18n      # en/fr/ar 文案包
```

### 6.4 后端分层与包结构

```
autoxpor-server/
  ├─ gateway        # 认证过滤、角色拦截
  ├─ auth           # 账号/角色/邀请
  ├─ catalogue      # 车辆/品牌/车系/导入
  ├─ lead           # 线索与销售协同
  ├─ trade          # deal/报价/事件
  ├─ payment        # 支付单/审批/对账
  ├─ inspection     # 验车单/检查项
  ├─ doc            # 客户文件与类型字典
  ├─ logistics      # 运价表/运输单/物流节点
  ├─ settings       # 平台参数/定金档位
  └─ notify         # 邮件/WS 推送
```

### 6.5 接口风格与约定

- REST：`/api/v1/{module}`，统一响应 `{ code, message, data }`，全局异常。
- 列表统一分页 `pageNum/pageSize` + 筛选参数；金额统一以分为单位传输。
- 关键写操作走服务端状态机校验（非法流转返回业务错误码）。
- 前端可用的字典接口：`/api/v1/dict/{type}`（车型、状态文案、文件类型等）避免硬编码。

---

## 7. 数据库设计（核心表）

> 约定：主键 bigint（雪花/自增均可，参照团队习惯）；金额 decimal(12,2) 或分存 int；统一 created_at/updated_at；逻辑删除位。

| 域 | 表 | 关键字段 |
|---|---|---|
| 账号 | `users` | email、password_hash、first/last_name、country、phone、role（主角色）、roles(json 多角色)、status |
| 账号 | `roles` / `user_roles` | RBAC 关联（简化版可单表多角色 json） |
| 目录 | `brands` | name、slug、logo、sort |
| 目录 | `car_models` | brand_id、name、year_from/year_to |
| 目录 | `vehicles` | make、model、year、mileage、price_aed、price_usd、dealer_price_aed、currency、fuel_type、transmission、engine_capacity、color、interior_color、doors、steering_side、vin、quantity、images(json/子表)、description_en/fr/full、status、is_featured、published_at、supplier_id |
| 目录 | `listing_approvals` | vehicle_id、status、reviewed_by、reviewed_at、reason |
| 目录 | `favorites` | customer_id、vehicle_id（唯一） |
| 线索 | `leads` | subject(主题)、name、email、message、source（form/whatsapp/vehicle_request）、status、closer_id、closer_manager_id、vehicle_id(可选)、deal_id |
| 线索 | `contact_requests` | lead_id、channel、payload、状态 |
| 交易 | `deals` | vehicle_id、customer_id、closer_id、lead_id、status（含物流 7 段合并或独立表）、shipping_method、destination_country、vehicle_price、shipping_fee、doc_fee、inspection_fee、deposit_amount、balance、quote_no、currency |
| 交易 | `deal_events` | deal_id、status(快照)、note、created_by、created_at（全生命周期审计） |
| 交易 | `vehicle_requests` | customer_id、vehicle_id(可选)、需求描述 |
| 支付 | `payments` | deal_id/lead_id/request_id、customer_id、amount_cents、currency、payment_method(stripe/manual)、stripe_intent_id、status、approved_by、approved_at、metadata |
| 支付 | `deposit_tiers` | min_price_aed、max_price_aed、percentage、sort_order |
| 支付 | `invoices` | payment_id、no、file_url、sent_at |
| 验车 | `inspection_requests` | vehicle_id、customer_id、lead_id、status、amount、currency、inspector_id、price_cents |
| 验车 | `inspection_items` | request_id、item_no、title、group(A-E)、help、result、note、photo_note |
| 验车 | `inspection_files` | request_id、group_type、file_url、taken_at |
| 文件 | `customer_documents` | deal_id、type(passport/import_license/poa/customs/other)、file_url、status、verified_by |
| 物流 | `shipping_rates` | destination_country、shipping_method、rate_aed、is_active、sort_order |
| 物流 | `shipping_fixed_costs` | name、amount_aed |
| 物流 | `delivery_steps` | deal_id、step_key(7 段)、completed、completed_at、note、file_url |
| 系统 | `platform_settings` | key、value、updated_by、updated_at（验车价/汇率/文档费） |
| 系统 | `doc_cost_settings` | label、cost（export document cost） |
| 博客 | `blog_topics` / `blog_articles` | slug、title、content、topic_id、published_at、seo |
| 消息 | `notifications` | user_id、type、title、payload、read_at |

**索引要点**：vehicles(make,model,status)、(status,is_featured,created_at)；(customer_id) 系列；deals(customer_id)/(status)；payments(status,payment_method)；deal_events(deal_id,created_at)。

---

## 8. 实现方式与分期计划

> 采用"先对外闭环、再对内深水区"的策略，每期可独立上线验证。

### M1 门户 + 目录（可对外展示，约 2 周）
- 公开路由全量（首页/目录/详情/对比/服务/how-it-works/about/contact/legal）；i18n 骨架 + EN 全量、FR/AR 后补。
- 车辆数据：后台简单表单 + CSV 导入；品牌车系管理；draft/published/sold 状态壳。
- SEO（SSR 或预渲染）、图片灯箱、收藏/对比（本地存储版）。
- 验收：访客可完成"找车→收藏→对比→发询价"，运营可导入并上下架车辆。

### M2 账号 + 客户下单支付（交易闭环，约 2 周）
- 注册/登录/找回密码/邀请；RBAC 权限框架。
- 客户：收藏落库、验车预约（生成 pending_payment）、Stripe 支付 + 人工转账回单、支付状态机与会计审批、定金分档自动计算、发票邮件。
- 服务端状态机严格校验；deal_events 全量记录。
- 验收：客户可对一辆车完成"预约验车→付款→看到 deal 生成"。

### M3 内部运营角色（销售/车源/供应链，约 2 周）
- supplier 车源工作台（草稿→提交→审核驳回循环）；supply_manager 审核 + CSV 导入 + 供应商档案。
- leads 线索池 + closer/closer_manager 分配与成交创建；团队简单看板。
- 验收：供应商从上传到上架全程无人工介入开发；销售完成一次"线索→成交"。

### M4 验车 + 出口文件 + 物流（服务履约，约 2~3 周）
- 验车师移动友好工作台：20 项清单 + 12+ 必拍照片组 + 可打印报告。
- 出口文件清单催办与客户上传中心。
- 运价表管理 + 在线估价；交付代理 7 段节点更新 + 进度条 + 客户实时查看（WS 推送）。
- 验收：一条 deal 完整走通 paid→验车→文件→物流 7 段→delivered，全程可审计可追责。

### M5 打磨上线（约 1 周）
- FR/AR 语言与 RTL；多币种换算；博客与 SEO 完善；监控告警；数据备份；灰度发布。

### 并行关注项
- 金额以分为单位 + 对账报表（收-退-费-毛利）在 M2 起沉淀，M4 出对账页。
- 测试：状态机流转单测（禁止非法跳转）、权限矩阵集成测试、支付 webhook 幂等测试；QA 每期回归。

---

## 9. 非功能需求

| 维度 | 要求 |
|---|---|
| 安全 | 密码 bcrypt；JWT 短时 + refresh；接口级 RBAC；文件上传类型/大小校验（图片≤10MB、PDF≤20MB）；验车报告与 VIN 仅授权角色可见；支付回调验签与幂等 |
| 合规 | 销售条款（cgv）写明"车辆按清单描述交付"；个人信息 GDPR 类隐私条款；出口单证合规提示 |
| 性能 | 目录页首屏 < 1.5s（缓存+分页）；列表接口 < 500ms；图片 CDN 化 |
| 可用性 | 关键接口失败自动重试；物流/支付异常有兜底（人工通道） |
| 可观测 | 操作审计（谁改了什么状态）、日志、慢查询监控 |
| 多语言 | 文案 100% key 化；阿拉伯语 RTL；日期/货币本地化 |

---

## 10. 待确认问题

1. **目标市场**：复刻原站面向全球（EN/FR/AR + AED/USD）？还是先做中文/单一市场？（影响 i18n、币种、支付通道）
2. **后端取舍**：是否接受"Spring Boot 自建"而非 Supabase BaaS？（本方案默认自建以承接状态机与审计）
3. **支付通道**：是否需要 Stripe（国际）之外的本地通道（如针对特定国家买家的线下转账已在方案内）？
4. **验车执行方**：自营团队/第三方验车公司？决定 inspection 角色是否外包可配置。
5. **车源规模预期**：首版 ≤ 数百台可用 MySQL 索引方案；千台以上提前规划搜索组件。
6. **是否需要小程序/移动端**：验车师与物流员在移动端使用频率高，P2 可做 H5 适配或小程序。
