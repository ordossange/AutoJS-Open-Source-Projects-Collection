# AutoJS 脚本仓库

Operit AI 智能提醒系统的 AutoJS 脚本集合。

## 脚本列表

| 脚本 | 功能 |
|------|------|
| `auto_find_me.js` | 主动提醒脚本 - 定时启动 Operit 发送消息，性能优化后约 500ms 完成 |
| `health_check_interval.js` | 健康检查脚本 - 每 60 分钟检查系统状态，每 30 秒监听触发文件，每 10 秒追踪亮屏时间 |

## 使用说明

### auto_find_me.js

通过参数文件控制等待时间：

```bash
# 设置等待 5 秒
echo "5" > /storage/emulated/0/脚本/ai主动对话/auto_param.txt

# 自定义消息（可选）
echo "自定义消息内容" > /storage/emulated/0/脚本/ai主动对话/auto_message.txt
```

### health_check_interval.js

建议通过 cron 每天自动启动，运行 23 小时后自动退出。

## 版本历史

- 2026-03-21: `auto_find_me.js` 性能优化，发送耗时从 5-7秒 优化至 ~500ms
  - 使用固定坐标点击发送按钮 (1118, 2629)
  - 非阻塞轮询替代固定 sleep
  - 适配屏幕: 1220x2712
