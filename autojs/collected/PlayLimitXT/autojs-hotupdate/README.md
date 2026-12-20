# 轻量级版本控制系统

一个基于 AutoJS6 客户端和 Python FastAPI 服务端的轻量级版本控制系统，支持客户端自动更新和服务端版本管理

## 功能特性

- **版本控制**: 服务端管理客户端版本号
- **热更新系统**: Bootstrap 引导脚本自动检查和下载更新
- **脚本上传**: 管理员可通过 Web UI 上传脚本文件
- **管理后台**: 简化的版本管理界面
- **强制更新**: 支持服务端强制客户端更新

## 系统架构

```
┌─────────────────────┐                    ┌─────────────────────────────┐
│  Android 客户端      │                    │  后端服务器 (Python)         │
│  (AutoJS6 环境)     │                    │  (FastAPI)                  │
├─────────────────────┤                    ├─────────────────────────────┤
│ bootstrap.js        │ ──── 版本检查 ───>  │ main.py (API 服务)          │
│ (引导脚本)          │                    │   ├── GET /api/version       │
│        │            │                    │   ├── PUT /api/admin/version │
│        ↓            │                    │   └── 脚本下载 API           │
│ main.js             │ <──── 脚本下载 ───  │ database.py (SQLite)        │
│ (主应用程序)        │                    │                             │
└─────────────────────┘                    └─────────────────────────────┘
                                           ┌─────────────────────────────┐
                                           │ static/admin.html (管理面板)│
                                           └─────────────────────────────┘
```

## 快速开始

### 后端安装与运行

```bash
# 进入后端目录
cd backend

# 创建虚拟环境
python3 -m venv .venv
source .venv/bin/activate

# 安装依赖
pip install -r requirements.txt

# 配置服务器 (编辑 config.json)
# 修改 admin_password 等配置

# 启动服务器
python main.py
```

服务器将在 `http://0.0.0.0:8080` 启动。

### 管理后台

1. 访问 `http://your-server:8080/admin`
2. 使用 `config.json` 中的 `admin_password` 登录
3. 上传脚本文件或更新版本信息

### 客户端使用

1. 在 Android 设备上安装 AutoJS6
2. 将 `frontend/bootstrap.js` 复制到设备
3. 修改 `bootstrap.js` 中的配置:
   ```javascript
   const CONFIG = {
       SERVER_URL: "http://your-server-ip:8080",
       BASE_PATH: "/storage/emulated/0/plxt",
       MAIN_SCRIPT_NAME: "main.js",
       VERSION_FILE_NAME: "version.json",
       BOOTSTRAP_VERSION: "1.0.0"
   };
   ```
   以及应用名称等字段(默认PLXT)
4. 运行 `bootstrap.js` 测试
5. 导出为安卓应用

## 配置说明

### 后端配置 (config.json)

```json
{
  "admin_password": "PLXT_ADMIN",
  "server_host": "0.0.0.0",
  "server_port": 8080,
  "database_path": "./data/plxt.db"
}
```

| 配置项 | 说明 |
|--------|------|
| `admin_password` | 管理面板登录密码 |
| `server_host` | 服务器监听地址 |
| `server_port` | 服务器监听端口 |
| `database_path` | SQLite 数据库路径 |

### 客户端配置 (bootstrap.js)

```javascript
const CONFIG = {
    SERVER_URL: "http://your-server:8080",  // 服务器地址
    BASE_PATH: "/storage/emulated/0/plxt",  // 本地存储路径
    MAIN_SCRIPT_NAME: "main.js",            // 主脚本文件名
    VERSION_FILE_NAME: "version.json",      // 版本信息文件名
    BOOTSTRAP_VERSION: "1.0.0",             // Bootstrap版本号
    SERVER_TIMEOUT: 15000,                  // 请求超时时间(毫秒)
    MAX_RETRIES_PER_SERVER: 2               // 最大重试次数
};
```

## API 文档

### 公共接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/api/version` | GET | 获取版本信息 |
| `/api/health` | GET | 健康检查 |

### 管理接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/admin` | GET | 管理面板 |
| `/api/admin/version` | PUT | 更新版本信息 |
| `/api/admin/script/upload` | POST | 上传脚本文件 |
| `/api/admin/scripts` | GET | 列出脚本文件 |
| `/api/admin/scripts/{filename}` | DELETE | 删除脚本文件 |

### 脚本下载

| 接口 | 方法 | 说明 |
|------|------|------|
| `/api/script/download/{filename}` | GET | 下载脚本文件 |

## 数据库结构

### versions (版本表)

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INTEGER | 主键 |
| version | TEXT | 版本号 |
| download_path | TEXT | 下载路径 |
| force_update | INTEGER | 是否强制更新 |
| created_at | TIMESTAMP | 创建时间 |

### script_versions (脚本版本表)

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INTEGER | 主键 |
| version | TEXT | 版本号 |
| script_url | TEXT | 下载地址 |
| script_size | INTEGER | 文件大小 |
| script_md5 | TEXT | MD5 校验 |
| force_update | INTEGER | 强制更新 |
| created_at | TIMESTAMP | 创建时间 |

## 自动更新机制

### 工作流程

```
1. bootstrap.js 启动
       ↓
2. 检查网络连接
       ↓
3. 请求 /api/version 获取最新版本
       ↓
4. 比较版本号或检查强制更新标志
       ↓
5a. 需要更新 → 下载新脚本 → 保存 → 执行
5b. 无需更新 → 执行本地脚本
```

### 更新条件

- 服务器版本号与本地版本不同
- 服务器设置 `force_update: true`

## 依赖项

### 后端 (requirements.txt)

```
fastapi>=0.109.0
uvicorn>=0.27.0
python-multipart>=0.0.6
pydantic>=2.5.3
```

### 客户端

- AutoJS6 4.1.1+
- Android 7.0+

## 安全注意事项

1. **管理员密码**: 请修改 `config.json` 中的默认密码
2. **HTTPS**: 生产环境建议启用 HTTPS
3. **文件上传**: 只允许上传 `.js` 文件
4. **路径遍历**: 文件名包含安全检查

## 项目结构

```
plxt/
├── README.md
├── .gitignore
├── frontend/
│   ├── bootstrap.js              # 引导脚本 - 自动更新入口
│   └── README.md                 # 前端文档
└── backend/
    ├── main.py                   # FastAPI 服务端入口
    ├── database.py               # 数据库初始化和连接
    ├── models.py                 # Pydantic 数据模型
    ├── config.json               # 服务器配置文件
    ├── requirements.txt          # Python 依赖
    ├── data/
    │   └── plxt.db               # SQLite 数据库文件
    ├── scripts/                  # 热更新脚本存储
    └── static/
        └── admin.html            # 管理面板前端
```

## 许可证

MIT License - 详见 [LICENSE](LICENSE) 文件

## 贡献

欢迎提交 Issue 和 Pull Request!
