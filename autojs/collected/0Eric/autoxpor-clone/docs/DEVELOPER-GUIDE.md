# AutoXpor 开发者本地运行指南

> 版本：M1 ｜ 对应技术设计：`TECHNICAL-DESIGN.md`

## 1. 数据库初始化

本仓库**无自动建表/迁移机制**，首次运行需手动执行 `docs/sql/schema.sql`。

```bash
# 1) 建库（库不在 schema.sql 内）
psql -h 127.0.0.1 -U postgres -c "CREATE DATABASE autoxpor;"

# 2) 建表 + 种子数据
psql -h 127.0.0.1 -U postgres -d autoxpor -f docs/sql/schema.sql
```

> 连接参数见 `server/src/main/resources/application.yml`（postgres/postgres，127.0.0.1:5432/autoxpor）。

## 2. 启动后端

```bash
cd server
mvn spring-boot:run          # 或 java -jar target/autoxpor-server-0.1.0-M1.jar
```

启动后接口基址：`http://127.0.0.1:8080/api/v1`，Swagger UI：`http://127.0.0.1:8080/swagger-ui.html`。

## 3. 启动前端门户

```bash
cd web-portal
npm install
npm run dev                  # 默认 http://localhost:5173
```

## 4. 登录测试账号

> 由 `docs/sql/schema.sql` 种子数据写入，**所有账号密码均为 `password123`**（bcrypt 加密存储）。

| 角色 | 邮箱 | 密码 |
|---|---|---|
| 管理员 | `admin@autoxpor.com` | `password123` |
| 供应商 | `supplier@autoxpor.com` | `password123` |
| 供应经理（车源审核） | `manager@autoxpor.com` | `password123` |
| 客户 | `customer@autoxpor.com` | `password123` |
| 销售成交员 | `closer@autoxpor.com` | `password123` |
| 验车员 | `inspector@autoxpor.com` | `password123` |
| 物流专员 | `delivery@autoxpor.com` | `password123` |
| 会计 | `accountant@autoxpor.com` | `password123` |

## 5. 接口冒烟测试

```bash
# 需后端已启动；纯 Python 标准库，无第三方依赖
python qa/qa_api_smoke.py [--host http://127.0.0.1:8080]
```
