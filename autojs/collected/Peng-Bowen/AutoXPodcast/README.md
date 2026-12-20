# VideoDigestAgent - 视频总结工具

自动监控 YouTube、Bilibili、X/Twitter，提取视频字幕并生成 AI 总结。

## 快速开始

### 1. 安装依赖
```bash
pip install -r requirements.txt
```

### 2. 配置环境变量
```bash
cp .env.example .env
# 编辑 .env 文件，填入你的 API 密钥
```

### 3. 必需配置

#### LLM 提供商（三选一）
- **Gemini（推荐，免费）**：
  ```env
  LLM_PROVIDER=gemini
  GEMINI_API_KEY=你的密钥
  ```
- **DeepSeek（国内，付费）**：
  ```env
  LLM_PROVIDER=openai
  OPENAI_API_KEY=你的密钥
  OPENAI_BASE_URL=https://api.deepseek.com
  OPENAI_MODEL=deepseek-chat
  ```
- **OpenAI**：
  ```env
  LLM_PROVIDER=openai
  OPENAI_API_KEY=你的密钥
  OPENAI_MODEL=gpt-4o-mini
  ```

#### 监控源（至少配置一个）
- **YouTube**：
  ```env
  YOUTUBE_CHANNELS=频道1,频道2
  YOUTUBE_API_KEY=你的YouTube API密钥
  ```
- **X/Twitter**：
  ```env
  X_ENABLED=true
  X_USERS=用户名1,用户名2
  X_COOKIES_JSON=[{"domain":".x.com",...}]  # 浏览器Cookie
  ```
  详细配置步骤见下方"如何配置 X/Twitter"部分
- **Bilibili**：
  ```env
  BILIBILI_ENABLED=true
  BILIBILI_USERS=UID1,UID2
  BILIBILI_SESSDATA=你的SESSDATA
  ```

#### 邮件（可选）
```env
OUTPUT_MODE=both  # both|email|local
SENDER_EMAIL=你的邮箱@gmail.com
SENDER_PASSWORD=Gmail应用密码
RECIPIENT_EMAILS=接收邮箱@qq.com
```

## 运行命令

### 基础运行
```bash
# 持续监控（每小时检查一次）
python main.py --poll

# 单次运行
python main.py
```

### 常用参数
```bash
# 提取“亮点”栏目最上面一个音频
python main.py --limit 1

# 包含已处理的内容，如果不加重复处理相同的视频文件时会跳过
python main.py --include-seen

# 试运行（不发送邮件，只打印到终端）
python main.py --dry-run

# 组合使用
python main.py --limit 1 --include-seen --dry-run

# 如果要提取“亮点”栏目最上面n个音频,重复处理包含已处理的内容并发送到邮箱（不推荐）
python main.py --limit n --include-seen 

#最推荐提取“亮点”栏目最上面n个音频，并发送到邮箱（推荐）
python main.py --limit n
```

## 重要参数调整

### Transcript 切片配置（影响质量和费用）

```env
TRANSCRIPT_CHUNK_SIZE=8000      # 每块字符数
TRANSCRIPT_CHUNK_OVERLAP=200   # 块间重叠
TRANSCRIPT_MAX_CHUNKS=8        # 最大块数
```

#### 推荐配置

| 配置 | 块大小 | 最大块数 | 适用场景 | 费用 |
|------|--------|----------|----------|------|
| **质量优先** | 8000 | 8 | 专业内容、长视频 | 高 |
| **平衡配置** | 5000 | 12 | 一般内容、中等视频 | 中 |
| **速度优先** | 3000 | 5 | 短视频、快速测试 | 低 |

#### 参数影响
- **块大小越大**：质量越好，但费用越高
- **最大块数越多**：能处理更长的文本，但调用次数更多
- **重叠字符**：保持上下文连续性，通常 200 即可

### 输出语言
```env
SUMMARY_LANGUAGES=Chinese,English  # 支持多语言
```

### 输出方式
```env
OUTPUT_MODE=both    # 邮件+本地文件
OUTPUT_MODE=email   # 仅邮件
OUTPUT_MODE=local   # 仅本地文件
```

## 常见问题

### Q: 如何获取 YouTube API 密钥？
A: 访问 [Google Cloud Console](https://console.cloud.google.com/) → 启用 YouTube Data API v3 → 创建凭据

### Q: 如何配置 X/Twitter？
A: 详细配置步骤：

**1. 获取用户名**
- 确定要监控的 X 用户名（不含 @ 符号）
- 例如：BiotechCH、elonmusk 等

**2. 获取 Cookie**
- 使用前述的 Cookie 获取方法
- 推荐 "Cookie Editor" 插件一键导出

**3. 配置 .env 文件**
```env
# 启用 X 监控
X_ENABLED=true

# 要监控的用户名（多个用逗号分隔）
X_USERS=BiotechCH,elonmusk

# Cookie JSON 字符串（必须是一行）
X_COOKIES_JSON=[{"domain":".x.com","name":"auth_token","value":"xxxx"...}]
```

**4. 验证配置**
```bash
# 测试配置（不发送邮件）
python main.py --limit 1 --dry-run
```

**常见问题**
- Cookie 过期：重新获取 Cookie
- 用户名错误：确保不含 @ 符号
- JSON 格式：必须是一行，不能换行

### Q: 如何获取 X/Twitter Cookie？
A: 两种方法：

**方法1：浏览器开发者工具**
1. 浏览器访问 x.com → F12 → Application → Cookies → 复制所有 x.com 相关 Cookie
2. 使用 Cookie 插件（如 "Cookie Editor"）一键导出
3. **重要**：粘贴到 .env 文件时必须是一行 JSON 格式，不能换行

**方法2：使用插件（推荐）**
1. 安装浏览器插件 "Cookie Editor"
2. 访问 x.com → 点击插件图标 → Export → JSON 格式
3. 复制整个 JSON 字符串，粘贴到 `X_COOKIES_JSON=` 后面（保持一行）

### Q: 如何配置邮件？
A: 两种常用邮箱配置：

**Gmail 配置**
1. 开启 2FA（两步验证）：访问 [Google Account Security](https://myaccount.google.com/security)
2. 生成应用密码：访问 [App Passwords](https://myaccount.google.com/apppasswords)
3. 选择 "Mail" 和你的设备，点击 "Generate"
4. 复制 16 位密码（格式如：jqvp chca owdc kuqk）
5. 配置 .env：
```env
SMTP_SERVER=smtp.gmail.com
SMTP_PORT=587
SENDER_EMAIL=你的邮箱@gmail.com
SENDER_PASSWORD=刚才生成的16位密码
RECIPIENT_EMAILS=接收邮箱@qq.com
```

**Outlook 配置**
1. 确保你的 Outlook 账号可以正常登录
2. 配置 .env：
```env
SMTP_SERVER=smtp.office365.com
SMTP_PORT=587
SENDER_EMAIL=你的邮箱@outlook.com
SENDER_PASSWORD=你的Outlook密码
RECIPIENT_EMAILS=接收邮箱@qq.com
```

**重要提醒**
- Gmail 必须使用应用密码，不能用登录密码
- Outlook 可以直接使用登录密码
- 如果启用 2FA，可能需要生成应用专用密码
- 测试邮件：`python main.py --dry-run` 不会发送邮件

### Q: 费用如何计算？
A: 取决于 LLM 提供商和切片配置：
- Gemini：免费
- DeepSeek：约 ¥0.01-0.05/视频（取决于长度）
- OpenAI：约 $0.02-0.10/视频

### Q: 如何只处理特定视频？
A: 使用视频 ID：
```bash
python main.py --video VIDEO_ID
```

## 文件结构

```
VideoDigestAgent/
├── .env              # 环境配置（需创建）
├── .env.example      # 配置模板
├── main.py           # 主程序
├── summaries/        # 本地总结存储
├── audio_tmp/        # 临时音频文件
└── processed_videos.json  # 处理历史
```

## 许可证

MIT License
