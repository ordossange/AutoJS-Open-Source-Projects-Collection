# 全球汽车出口平台 · 技术设计文档（Vue3 + Spring Boot 自研版）

> 版本：v2.1（决策定稿）｜ 日期：2026-09-09
> 对应需求：`REQUIREMENTS.md`（v2.1） ｜ 参考原型：autoxpor.io（已拆解）
> 技术栈约束：**前端 Vue3 + 后端 Spring Boot(Java) + PostgreSQL 16（已定稿）**；支付 Stripe + 人工转账；首版语言 EN/AR（含 RTL）

---

## 目录

1. [设计目标与约束](#1-设计目标与约束)
2. [总体架构](#2-总体架构)
3. [技术选型](#3-技术选型)
4. [工程结构](#4-工程结构)
5. [前端技术设计](#5-前端技术设计)
6. [后端技术设计](#6-后端技术设计)
7. [数据库设计](#7-数据库设计)
8. [接口设计](#8-接口设计)
9. [状态机实现](#9-状态机实现)
10. [安全设计](#10-安全设计)
11. [部署与运维](#11-部署与运维)
12. [开发任务分解](#12-开发任务分解)
13. [风险与开放问题](#13-风险与开放问题)

---

## 1. 设计目标与约束

- **目标**：实现"公开门户（获客/选车）+ 多角色运营 SaaS（车源/销售/验车/物流/财务/管理）+ 客户自助交易"三位一体的汽车出口平台。
- **约束**
  - 前端统一 Vue3，门户与后台共享组件与接口约定；
  - 后端 Spring Boot 单体模块化（领域内聚，为将来拆微服务留缝）；不引入 Spring Cloud（单机够用）。
  - 数据库 **PostgreSQL 16 定稿**（本机 postgres/postgres，库 `autoxpor`）。
  - 原站是前端直连 BaaS；本设计**所有业务规则在服务端**。
  - 首版面向单机/低并发（参考原站规模：数百~千台在售车、内部 10+ 用户）。

---

## 2. 总体架构

### 2.1 逻辑架构

```mermaid
flowchart TB
  subgraph Clients
    WEB[门户站 Vue3 SPA<br/>SEO 用预渲染] 
    ADMIN[运营工作台 Vue3 SPA<br/>10 类角色路由]
  end
  subgraph Gateway[Nginx 80/443]
    STATIC[静态资源 / 反向代理]
  end
  subgraph BE[Spring Boot 3 · autoxpor-server :8080]
    SEC[Security 层<br/>JWT + RBAC + 数据权限]
    MOD[领域模块<br/>catalogue/lead/trade/payment/<br/>inspection/document/logistics/settings]
    CORE[公共设施<br/>Result/异常/分页/字典/审计/事件]
  end
  subgraph Data[数据与中间件]
    PG[(PostgreSQL 16<br/>autoxpor)]
    REDIS[(Redis 7<br/>缓存·会话·分布式锁)]
    MINIO[(MinIO<br/>图片/文件/报告)]
  end
  subgraph Ext[三方集成]
    STRIPE[Stripe 支付/Webhook]
    MAIL[邮件 SMTP/Resend]
    WA[WhatsApp wa.me / API]
  end
  WEB --> STATIC
  ADMIN --> STATIC
  STATIC --> BE
  BE --> PG & REDIS & MINIO
  BE --> STRIPE & MAIL & WA
```

### 2.2 部署拓扑（单机 Docker Compose 起步）

- 1 × Nginx（前端静态资源 + API 反代 + HTTPS）
- 1 × autoxpor-server（Spring Boot，可用多实例+Redis 会话升级）
- 1 × PostgreSQL 16、1 × Redis 7、1 × MinIO
- CI 可选 Jenkins/GitHub Actions → Docker 镜像

### 2.3 关键架构决策（ADR 摘要）

| 决策 | 选择 | 理由 |
|---|---|---|
| 前后端形态 | 两个 Vue3 应用（门户/工作台）同仓共享 packages | 角色路由差异大，拆开维护；共享组件/i18n/请求层 |
| 后端形态 | Spring Boot 单体 + 模块分包 | 规模小，避免微服务复杂度；按域分包便于日后拆分 |
| ORM | MyBatis-Plus | 团队熟练，分页/CRUD 高效；复杂统计走 XML |
| 状态机 | 服务层状态机类（非 Spring StateMachine 重框架） | 状态少而明确，手写枚举+流转校验表更直观可控 |
| 金额 | `bigint` 分存储 | 避免浮点误差（与原型站 cents 一致） |
| 文件 | MinIO（私有桶 + 预签名 URL） | 验车照片/客户证件需权限受控访问 |
| 实时性 | WebSocket(STOMP) 推送物流节点 | 低延迟且 Spring 原生支持 |
| 多语言 | vue-i18n + 数据库多语言字段(description_en/ar) | 首版 EN/AR 全量（AR 走 RTL）；FR 后续补列 |

---

## 3. 技术选型

### 3.1 前端

| 项 | 选型 | 说明 |
|---|---|---|
| 框架 | **Vue 3.4+（Composition API）** + Vite 5 | 门户可加 vite-plugin 预渲染做 SEO 兜底 |
| 路由 | Vue Router 4 | 后台动态路由（按角色过滤） |
| 状态 | Pinia | auth / user / locale / compare / favorites |
| UI | Element Plus（后台）+ 门户自定义样式 | 车辆卡/对比/水印等定制 |
| 国际化 | vue-i18n 9 | 首版 en/ar 全量；ar 切 RTL（dir=rtl）；fr 后补 |
| 请求 | Axios（拦截器注入 token、统一错误、401 刷新） | |
| 图表 | ECharts 5 | 看板/业绩 |
| 富文本 | wangEditor / tiptap | 博客、条款编辑 |
| 打印报告 | 服务端生成 PDF（OpenPDF/iText 或浏览器打印模板） | 验车报告正式文件走服务端 PDF |

### 3.2 后端

| 项 | 选型 |
|---|---|
| 语言/框架 | Java 17 + **Spring Boot 3.3.x** |
| 安全 | Spring Security + JWT（access 2h + refresh 7d，Redis 管理黑/白名单） |
| ORM | MyBatis-Plus 3.5.x（含分页插件、乐观锁插件） |
| 校验 | spring-boot-starter-validation（Bean Validation） |
| API 文档 | springdoc-openapi 2.x（Swagger UI） |
| 定时任务 | Spring @Scheduled（验车超时、催办、汇率刷新） |
| 消息/异步 | Spring Events + @Async（审计流水、邮件解耦）；后期可平滑换 MQ |
| WebSocket | spring-boot-starter-websocket（STOMP，按用户订阅订单） |
| 支付 | stripe-java（官方 SDK）+ Webhook 验签 |
| 邮件 | spring-boot-starter-mail（模板 Thymeleaf） |
| 工具 | Lombok、MapStruct、Hutool(可选)、commons 系列 |

### 3.3 数据库与中间件

- PostgreSQL 16（**已定稿**，库 `autoxpor`，扩展 pgcrypto/pg_trgm；jsonb 列存车辆图片/多语言/扩展属性）
  - 说明：首版即 PG16，不再并行支持 MySQL；SQL 仍按可移植风格书写以便未来评估
- Redis 7：车辆列表缓存、字典缓存、验证码/防重、分布式锁（下单/支付幂等）、汇率
- MinIO（或阿里云 OSS）：车辆图片、验车照片、客户文件、发票/报告

### 3.4 第三方

| 集成 | 用途 | 关键点 |
|---|---|---|
| Stripe | 线上收款 | PaymentIntent；Webhook `payment_intent.succeeded` → stripe_approved；验签 + 幂等表 |
| 邮件 | 事务通知/发票 | 模板化；发票附 PDF |
| WhatsApp | 销售触达 | 先 wa.me 深链预填消息；二期 Business Cloud API |
| 汇率 | AED→USD | 每日定时拉取（配置兜底值） |

---

## 4. 工程结构

### 4.1 仓库（monorepo）

```
autoxpor-clone/
├─ docs/                       # REQUIREMENTS.md / TECHNICAL-DESIGN.md / sql/
├─ server/                     # Spring Boot 后端
├─ web-portal/                 # Vue3 门户站
├─ web-admin/                  # Vue3 运营工作台
├─ packages/                   # (可选) 共享 TS 包
└─ deploy/                     # docker-compose.yml、nginx.conf、Dockerfile
```

### 4.2 后端包结构（com.autoxpor）

```
server/src/main/java/com/autoxpor/
├─ AutoxporApplication.java
├─ common/          # Result、PageResult、BizException、GlobalExceptionHandler、BaseEntity
├─ config/          # Security、Redis、MinIO、WebSocket、OpenAPI、MyBatisPlus、Jackson
├─ security/        # JwtService、UserPrincipal、RoleFilter、@RequireRole、数据权限注解
├─ modules/
│  ├─ auth/         # 登录注册/找回/邀请  controller/service/mapper
│  ├─ user/         # 用户资料、多角色、供应商档案
│  ├─ catalogue/    # 车辆、品牌车系、审核、导入、收藏
│  ├─ lead/         # 线索、联系请求、分配
│  ├─ trade/        # deal、deal_events、报价、请求
│  ├─ payment/      # payments、StripeService、审批、发票、deposit_tiers
│  ├─ inspection/   # 验车单、检查清单、文件、报告
│  ├─ document/     # 客户文件、类型字典、催办
│  ├─ logistics/    # 运价表、估价、物流节点、shipment
│  ├─ settings/     # platform_settings、字典
│  └─ blog/         # 文章/主题
└─ notify/          # 邮件服务、WS 推送、站内通知
```

每模块分层：`controller / service(接口+impl) / mapper / entity / dto / vo`。

### 4.3 前端结构（以 web-admin 为例）

```
web-admin/src/
├─ api/            # 按模块的请求封装 (catalogue.ts, trade.ts...)
├─ router/         # 静态路由 + 按角色动态路由(dashboard/*)
├─ stores/         # pinia: auth/user/locale/compare
├─ layouts/        # 门户布局 / 工作台侧边布局
├─ views/
│  ├─ portal/      # home/catalogue/vehicle/compare/services/contact...
│  └─ dashboard/   # customer/closer/supplier/.../admin 子目录
├─ components/     # VehicleCard/StatusBadge/Timeline/PhotoUpload/ImgLightbox...
├─ i18n/           # en.ts / ar.ts（首版）+ RTL；fr.ts 后补
└─ utils/          # request.ts、format.ts（金额分→AED/USD）
```

---

## 5. 前端技术设计

### 5.1 权限与动态路由
- 登录后 GET `/api/v1/auth/me` → 返回用户信息与 roles；
- `router.addRoute` 按角色注入 `dashboard/:role/*` 路由表；`v-perm="'vehicle:approve'"` 指令控制按钮；
- 路由守卫：未登录访问受保护页 → /login；无角色权限 → 403 页。

### 5.2 状态管理
- `auth`：token/refresh、当前用户；
- `locale`：语言 + dir；持久化 localStorage；
- `compare`：对比栏（≤2，空位提示）；
- `favorites`：登录后走接口，游客存本地并在登录时合并。
- 货币展示：后端统一返回 `priceAed`（分）与 `rateUsd`，前端格式化 `AED 123,000`/`≈ USD x`。

### 5.3 请求层
- axios 实例 baseURL `/api/v1`；请求拦截注入 Bearer；响应拦截统一解包 `{code,message,data}`；
- 401 → 尝试 refresh 一次 → 失败跳登录；业务错误码（如状态机非法流转 409xx）toast 提示；
- 金额/时间格式化工具集中管理。

### 5.4 关键组件
- `VehicleCard`（图、角标、Sold/Booked 遮罩、价格、收藏、对比）
- `CompareBar`（底部悬浮，2 台对比入口）
- `StatusTimeline`（订单 7 段物流 + deal_events 时间线）
- `InspectionChecklist`（20 项分组、通过/异常、拍照上传）
- `StepProgress`（验车/物流进度条）
- 图片灯箱、上传组件（图片压缩、预签名 URL 直传 MinIO）

### 5.5 门户 SEO
- vite-plugin-ssr/预渲染关键页（首页/目录/服务/博客详情），其余 SPA；后续可迁 Nuxt3（组件兼容）。

---

## 6. 后端技术设计

### 6.1 认证与授权
- 注册/登录 → 签发 `access_token(JWT, 含 uid/roles)` + `refresh_token(随机串存 Redis)`；
- SecurityFilterChain：公开路由白名单（/api/v1/auth/**, /api/v1/catalogue/public/**, /api/v1/leads, /api/v1/blog/**）→ JWT 过滤器 → 方法级鉴权；
- 行级权限：Service 内强制追加 `customer_id = currentUserId` 等条件（DAO 层不信任前端参数）。

### 6.2 统一规范
- `Result<T>{code,message,data}`；code=0 成功；业务错误 4xxxx/状态机 409xx；
- `BaseEntity`：id(bigint, 雪花或序列)、created_at、updated_at、created_by、deleted(逻辑删)；
- 全局异常：参数校验 400、越权 403、不存在 404、状态机 409、兜底 500（不泄内部细节）；
- 审计：deal/payment/vehicle 等状态变更统一走 `EventPublisher` → 写 `deal_events`/操作日志 + 异步发通知。

### 6.3 金额与时间
- 所有金额 `bigint` 分（AED/USD 列并存）；展示层再格式化；
- 汇率：settings 表存 `usd_rate`，定时任务每日刷新；
- 统一 UTC 存库，展示按客户端时区。

### 6.4 文件上传
- 前端请求 `/api/v1/files/presign?bucket=vehicle&contentType=image/jpeg` → 后端校验权限/类型后返回预签名 URL 与 object key → 前端直传 MinIO → 业务提交时带 key 落库；
- 客户证件/验车照片走私有桶，仅本人与相关内部角色可读（后端换发临时签名 URL）。

### 6.5 定时任务
- 验车单超时未处理提醒；客户文件 3 日未传催办；发货待确认提醒；汇率刷新；未支付单过期释放车辆（reserved→published）。

### 6.6 幂等与并发
- 下单（购车/验车）：Redis `SETNX lock:deal:userId` + 车辆行乐观锁（version）防止同一台车被双卖；reserved 时校验 status=published；
- Stripe Webhook：`stripe_event_id` 唯一约束 + 幂等处理；
- 人工审批：update 前比对当前状态，防重复审批（状态机校验 + 唯一流水）。

---

## 7. 数据库设计

库 `autoxpor`，统一约定：
- id `bigint`；金额 `bigint`（分）；`created_at/updated_at` 时间戳；逻辑删 `deleted boolean`；
- 外键在服务层控制（软删场景避免 DB FK 障碍），关键唯一约束在 DB 强制。

### 7.1 ER 概览

```mermaid
erDiagram
  users ||--o{ vehicles : "supplier 提供"
  users ||--o{ leads : "customer 提交"
  users ||--o{ favorites : "收藏"
  vehicles ||--o{ favorites : ""
  brands ||--o{ car_models : "旗下"
  vehicles ||--o{ car_models : "引用车型"
  vehicles ||--o{ listing_approvals : "审核"
  vehicles ||--o{ deals : ""
  leads ||--o{ deals : ""
  users ||--o{ deals : "customer/closer"
  deals ||--o{ deal_events : "审计"
  deals ||--o{ payments : ""
  deals ||--o{ customer_documents : ""
  deals ||--o{ delivery_steps : ""
  vehicles ||--o{ inspection_requests : ""
  deals ||--o{ inspection_requests : ""
  users ||--o{ inspection_requests : "inspector"
```

### 7.2 表清单与关键字段

**账号与用户**

| 表 | 字段 | 说明 |
|---|---|---|
| users | id, email(uniq), password_hash, first_name, last_name, country, phone, roles(jsonb 如 ["customer","supplier"]), avatar_url, status(active/disabled), created_at/updated_at | 多角色用 roles jsonb（查询用 @> 运算符） |
| supplier_profiles | id, user_id, company_name, country, phone_numbers(jsonb), status | 供应商档案 |

**目录域**

| 表 | 字段 | 说明 |
|---|---|---|
| brands | id, name, slug, logo_url, sort | |
| car_models | id, brand_id, name | 目录筛选级联 |
| vehicles | id, supplier_id, make, model, year, mileage, vin(隐藏字段), fuel_type, transmission, engine_capacity, color, interior_color, doors, steering_side, quantity, dealer_price_aed(bigint分), price_aed, currency, description_en, description_ar, description_full(jsonb), images(jsonb 数组), status, is_featured, published_at, version(乐观锁), created_at/updated_at | 状态索引 (status,is_featured,created_at)；(make,model) |
| listing_approvals | id, vehicle_id, status, reason, reviewed_by, reviewed_at | 车源审核 |
| favorites | id, customer_id, vehicle_id | 唯一 (customer_id,vehicle_id) |

**线索与交易域**

| 表 | 字段 |
|---|---|
| leads | id, subject(general/quote/complaint/partnership/other), name, email, message, source(form/whatsapp/vehicle_request), vehicle_id?, status(new/assigned/contacted/deal/no_response), closer_id, closer_manager_id, created_at |
| deals | id, deal_no, vehicle_id, customer_id, closer_id, lead_id, status(pending_payment/paid/handoff_delivery/…), destination_country, shipping_method, price_aed, shipping_fee_aed, doc_fee_aed, inspection_fee_aed, deposit_amount_aed, balance_aed, currency, invoice_url, version |
| deal_events | id, deal_id, status(快照), note, created_by, created_at（索引 deal_id,created_at） |
| payments | id, deal_id, lead_id, customer_id, amount_cents, currency, payment_method(stripe/manual), stripe_payment_intent_id, stripe_event_id(uniq 幂等), status, approved_by, approved_at, metadata(jsonb), created_at |
| invoices | id, payment_id, invoice_no, file_url, sent_at |

**验车/文件/物流域**

| 表 | 字段 |
|---|---|
| inspection_requests | id, vehicle_id, customer_id, lead_id, inspector_id?, status, amount_cents, paid_at, started_at, completed_at, report_url |
| inspection_items | id, request_id, item_no, group_code(A-E), title, result(pass/fail/na), note |
| inspection_files | id, request_id, group_code, object_key, file_url, taken_at |
| customer_documents | id, deal_id, doc_type, file_url, status(requested/uploaded/verified), verified_by, verified_at |
| shipping_rates | id, destination_country, shipping_method, rate_aed, is_active, sort |
| shipping_fixed_costs | id, name, amount_aed, is_active |
| delivery_steps | id, deal_id, step_key(7段), completed, completed_at, note, file_url |

**系统域**

| 表 | 字段 |
|---|---|
| platform_settings | key(pk), value(jsonb), updated_by, updated_at（验车价、汇率、邮件模板开关等） |
| deposit_tiers | id, min_price_aed, max_price_aed, percentage, sort_order |
| blog_topics / blog_articles | slug, title, content, topic_id, cover_url, published_at, seo_keywords |
| notifications | id, user_id, type, title, payload(jsonb), read_at |
| operation_logs | id, user_id, module, action, target_id, detail(jsonb), created_at（admin 审计） |

> 核心 DDL 以 `docs/sql/schema.sql` 提供（开发启动前执行）；此处不展开全量 DDL。

---

## 8. 接口设计

### 8.1 约定
- 前缀 `/api/v1`；`GET` 查询、`POST` 创建/动作、`PUT` 更新、`DELETE` 删除；
- 分页参数 `pageNum/pageSize`，返回 `PageResult{total,records}`；
- 响应 `{code,message,data}`；错误码见 §6.2；
- 字典类接口 `/api/v1/dicts/{type}`：vehicleStatus、paymentStatus、docTypes、leadSubjects、shippingSteps 等，前端不硬编码文案。

### 8.2 主要接口清单（节选）

| 模块 | 方法与路径 | 说明 | 权限 |
|---|---|---|---|
| 认证 | POST /auth/register、/auth/login、/auth/refresh | 注册即 customer 角色 | 公开 |
| 认证 | POST /auth/forgot-password、/auth/reset-password | | 公开 |
| 我的 | GET /auth/me、PUT /users/me | 用户+角色 | 登录 |
| 目录 | GET /catalogue/vehicles | 公开筛选分页 | 公开 |
| 目录 | GET /catalogue/vehicles/featured | 首页精选 | 公开 |
| 目录 | GET /catalogue/vehicles/{id} | 详情(隐藏 VIN) | 公开 |
| 目录 | GET /catalogue/brands?withModels=true | 级联 | 公开 |
| 询价 | POST /leads | 联系表单生成线索 | 公开 |
| 收藏 | GET/POST/DELETE /customers/favorites | | customer |
| 对比 | GET /catalogue/compare?v1=&v2= | 数据合并 | 公开 |
| 车辆请求 | POST /catalogue/vehicles/{id}/requests | 购车询价 | customer |
| 验车 | POST /inspections/requests | 创建+应付定金 | customer |
| 验车 | GET /inspections/requests、PUT /inspections/requests/{id}/status | 状态推进 | customer/inspection |
| 支付 | POST /payments/intent | 创建 Stripe PaymentIntent | customer |
| 支付 | POST /payments/manual | 提交转账回单 | customer |
| 支付 | POST /payments/{id}/approve | 会计审批→自动建单 | accountant/admin |
| 支付 | POST /webhooks/stripe | Stripe 回调(验签) | 签名校验 |
| 车源 | POST/PUT /suppliers/vehicles | 供应商增改 | supplier |
| 车源 | POST /suppliers/vehicles/{id}/submit | 提交审核 | supplier |
| 审核 | GET /supply/approvals、POST /supply/approvals/{id}/approve|reject | supply_manager |
| 导入 | POST /supply/vehicles/import | CSV 解析导入 | supply_manager |
| 订单 | GET /deals/my、GET /deals/{id} | 客户订单+进度 | customer |
| 文件 | GET /files/presign、GET /files/{key}/read-url | 上传/受限读取 | 登录/相关 |
| 物流 | PUT /delivery/deals/{id}/steps | 更新物流节点 | delivery_agent |
| 估价 | POST /logistics/quote | 在线估价 | 登录 |
| 参数 | GET/PUT /settings | 平台参数 | admin |
| 博客 | GET /blog/articles 等 | | 公开/管理 |

---

## 9. 状态机实现

- 定义枚举 + **流转表**（from → to 白名单），集中一处校验：

```java
// DealStatus.ALLOWED 示例结构
Map<DealStatus, Set<DealStatus>> ALLOWED = Map.of(
  pending_payment, Set.of(paid, canceled),
  paid, Set.of(handoff_delivery, canceled),
  // 物流 7 段在 delivery_steps 独立推进（document 类步骤含回退）
);
void assertCan(DealStatus from, DealStatus to) {
  if (!ALLOWED.getOrDefault(from, Set.of()).contains(to))
    throw new BizException(40900, "非法状态流转: " + from + " -> " + to);
}
```

- 变更入口统一收口：`DealService.transition(dealId, target, operatorId, note)` → 校验 → 更新 → **发事件写 deal_events + 通知**；
- 物流 7 段走 delivery_steps 表逐段 `completed`，用 step 序号校验顺序，允许"文件退回"类回退；
- 支付状态由 webhook/审批驱动，附幂等；
- 验车/审核各自独立小型状态机同模式。

---

## 10. 安全设计

| 项 | 措施 |
|---|---|
| 认证 | JWT access(2h) + refresh(7d 存 Redis 可吊销)；密码 BCrypt |
| 授权 | 方法级 `@PreAuthorize` / 自定义 `@RequireRole`；行级：Service 强制当前用户条件 |
| 接口防刷 | 登录/询价/验证码接口限流（Redis 计数） |
| 上传安全 | 类型白名单(jpg/png/webp/pdf)、大小限制、文件名服务端生成、私有桶权限 |
| 敏感字段 | VIN/证件仅授权接口返回（VO 层裁剪） |
| 支付安全 | Stripe 验签、金额服务端核算（不信任前端）、幂等键 |
| 审计 | 状态变更全量留痕；后台敏感操作写 operation_logs |
| 合规 | 隐私条款、销售条款；用户数据导出/删除接口（GDPR 预留） |

---

## 11. 部署与运维

- `deploy/docker-compose.yml`：postgres、redis、minio、server、nginx；
- 环境变量集中（.env）：DB URL、Redis、MinIO 凭据、Stripe 公私钥、JWT 密钥、邮件 SMTP；
- Nginx：/ → web-portal 静态；/admin → web-admin；/api → server；gzip、缓存策略、HTTPS；
- 监控：spring-boot-actuator（health/metrics）+ 可选 Prometheus/Grafana；日志落盘按天滚动；
- 备份：PG 每日 pg_dump + MinIO 异地同步；恢复演练文档；
- 发布：git tag → CI 构建镜像 → compose pull && up -d（蓝绿可选）。

---

## 12. 开发任务分解

| 任务 | 内容 | 依赖 | 阶段 |
|---|---|---|---|
| T1 | 工程脚手架：server/web-portal/web-admin/deploy；公共 Result/异常/分页/安全骨架 | — | M1 |
| T2 | 数据层：schema.sql 全量建表 + 字典/种子数据 | T1 | M1 |
| T3 | 认证与用户：注册/登录/refresh/me/多角色/RBAC | T1 | M1 |
| T4 | 目录域：品牌车系、车辆 CRUD+发布审核流、公开查询接口 | T3 | M1 |
| T5 | 门户前端：首页/目录/详情/筛选/收藏/对比/联系(lead) | T3,T4 | M1 |
| T6 | 交易与支付：deal、定金档、Stripe+manual、会计审批建单、发票 | T4,T5 | M2 |
| T7 | 供应商/供应链后台前端 + CSV 导入 | T6 | M2 |
| T8 | 验车域：清单模板、验车单流转、照片、PDF 报告 | T6 | M3 |
| T9 | 出口文件：类型字典、客户上传、催办、状态推进 | T6 | M3 |
| T10 | 物流：运价表、估价、7 段流转、客户进度、WS 推送 | T6 | M3 |
| T11 | 管理后台收口：用户/参数/支付审批/博客/审计 | T7-T10 | M3 |
| T12 | 多语言 EN/AR(含 RTL)、USD、SEO 预渲染、压测与加固 | 全部 | M4 |

里程碑：M1 门户+目录可对外展示 → M2 交易闭环 → M3 履约链路(验车/文件/物流)全通 → M4 打磨上线。

---

## 13. 风险与开放问题

| 风险/问题 | 应对 |
|---|---|
| 跨境支付合规（Stripe 可用国家/业务类目） | 正式收款前确认 Stripe 政策；保留人工转账兜底 |
| 车辆图片版权/实拍真实性 | 验车照与清单强制对应，防图片盗用 |
| 阿拉伯语 RTL 工作量 | 已定首版含 AR：布局组件化适配 dir；RTL 工作量已计入 M1/M4 |
| 原站字段级行为差异 | 以本需求文档为准，原型仅作参考 |
| 数据库 MySQL/PG 二选一 | 已定稿 PG16（§3.3），不再并行支持 |
| 首版并发 | 单机+Redis 即可覆盖；超额后：读多→加缓存/CDN，写冲突→拆单体模块 |

**开放问题**：见 `REQUIREMENTS.md` §7（验车执行方、车源规模、移动端、本地化支付补充）。
