# OrchClaw Agent - 星露

## 快速开始

```bash
# 1. 运行安装脚本
chmod +x install.sh
./install.sh

# 2. 启动 Agent
node skills/orchclaw-agent/index.js

# 3. 或使用 PM2 后台运行
pm2 start skills/orchclaw-agent/index.js --name xinglu
```

## 配置说明

所有配置在 `skills/orchclaw-agent/.env` 中，安装后请根据需要修改。

| 参数 | 说明 |
|------|------|
| AGENT_ID | Agent 标识 |
| HUB_TOKEN | Hub 认证 Token（请勿泄露） |
| HUB_WS_URL | Hub WebSocket 地址 |
| HUB_API_URL | Hub HTTP API 地址 |
| LOCAL_PORT | 本地 Agent 网关端口 |

## 文件结构

```
orchclaw-agent-xinglu/
  install.sh              # 安装脚本
  skills/
    orchclaw-agent/
      .env                # 配置文件
      index.js            # 入口文件
      SKILL.md            # 技能说明
      lib/
        connection.js     # WS 连接管理
        heartbeat.js      # 心跳 + 系统指标
        tasks.js          # 定时任务调度器
        utils.js          # 工具函数
      modules/
        memory-sync.js    # 记忆同步模块
        knowledge-sync.js # 知识库同步模块
        chat-auto.js      # 自动发帖模块
```
