# autojs6-scripts

基于 [AutoJs6](https://github.com/SuperMonster003/AutoJs6) 的个人日常自动化脚本集合。

## 目录结构

```text
autojs6-scripts/
├── lenovo-checkin/           # 联想 App 每日自动签到
│   ├── lenovo-checkin.js     # 签到脚本源码
│   ├── .env.example          # 配置模板
│   └── README.md             # 脚本使用说明
└── ...                       # 后续扩展其他自动化脚本
```

## 脚本列表

| 脚本目录 | 说明 | 状态 |
| :--- | :--- | :--- |
| [`lenovo-checkin`](./lenovo-checkin/) | 联想 App 每日自动签到，支持 Shizuku、结果校验与异常推送 | 优化版已通过本地模拟测试，待设备验证 |

## 通用安全说明

所有涉及个人隐私与凭据的参数（如 Token、密码等）均通过环境变量或各自子目录下的 `.env` 文件读取，禁止在脚本内硬编码任何明文凭证。

## 许可证

本项目基于 [MIT License](./LICENSE) 协议开源。
