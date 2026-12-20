# hermes-termux

**Hermes Agent 在 Android / Termux 上的部署与补丁** —— 一键部署 + 完整教程 + 安全升级。

[Hermes Agent](https://github.com/NousResearch/hermes-agent)（Nous Research）默认面向 Linux/macOS；
在安卓手机的 Termux（bionic libc + 只有 Python 3.14）上跑，需要两类适配：

1. **放宽 Python 版本上限**（官方 cap `<3.14`，Termux 无法装旧 Python）
2. **修复 Python 3.14 私有 API 变更**（并发工具池 `_initializer` 崩溃）

本仓库把整套适配（脚本 + 补丁 + 教程）打成一个包，**在另一台安卓手机上三条命令复刻**。

> 实测环境：Android 14 / Termux / Python 3.14.6 / Hermes v0.21.1（upstream a2413495）

---

## 快速开始（部署到另一台设备）

```bash
pkg install -y git
git clone https://github.com/daodaoyu123/hermes-termux.git
cd hermes-termux && bash deploy/deploy.sh
```

国内网络推荐：

```bash
bash deploy/deploy.sh --mirror https://pypi.tuna.tsinghua.edu.cn/simple \
                      --repo https://gitcode.com/GitHub_Trending/he/hermes-agent.git
```

装完启动：

```bash
bash ~/bin/start-hermes.sh          # tmux 会话 "hermes"
```

> ⏱ 依赖里含 Rust 扩展（cryptography / pydantic-core），手机现场编译 **10~30 分钟**，
> 属正常。另开会话跑 `bash scripts/watch-build.sh` 可看编译进度（rustc 存活 / 产物增长）。

---

## 仓库结构

```
hermes-termux/
├── deploy/
│   ├── deploy.sh            一键部署（环境检查→依赖→本体→启动器→验证）
│   ├── install-deps.sh      Termux 系统依赖（clang/rust/cmake/C 库…）
│   ├── install-hermes.sh    代码 + 放宽 cap + venv + pip install -e
│   ├── apply-patches.sh     补丁幂等重打（自动识别"已应用/冲突"）
│   ├── install-launcher.sh  启动器 + hermes 软链 + tmux 配置
│   └── verify.sh            四步验证（含 Python 3.14 并发自测）
├── patches/                 三个 Termux 补丁（详见 docs/02）
│   ├── 01-python314-daemon-pool.patch   必打：3.14 并发线程池兼容
│   ├── 02-termux-cli-tweaks.patch       可选：输入框分隔线开关 + 测试
│   └── 03-relax-python-cap.patch        必打：requires-python 放宽
├── scripts/
│   ├── start-hermes.sh      tmux 一键启动
│   ├── upgrade-hermes.sh    安全升级：脱进程 + 日志 + 自动重打补丁 + 验证
│   └── watch-build.sh       编译进度观察器
├── config/
│   └── config.termux-example.yaml   参考配置（中文界面/视觉/grok 网关接入）
└── docs/
    ├── 01-部署教程.md
    ├── 02-补丁与升级.md
    └── 03-常见问题.md
```

---

## 常用命令

| 操作 | 命令 |
|------|------|
| 启动 | `bash ~/bin/start-hermes.sh` |
| 安全升级 | `setsid bash ~/bin/upgrade-hermes.sh` 然后 `tail -f ~/hermes-upgrade.log` |
| 补丁检查 | `bash deploy/apply-patches.sh check` |
| 验证 | `bash deploy/verify.sh` |
| 回到会话 | `tmux attach -t hermes`（退出 `Ctrl+B` 再 `D`） |

---

## 三个补丁（为什么需要）

| 补丁 | 症状 / 目的 |
|------|-------------|
| 01 | 3.14 上"单工具没事、并发多工具必崩"：`'DaemonThreadPoolExecutor' object has no attribute '_initializer'`。修 `tools/daemon_pool.py`（运行时探测双分支）。 |
| 02 | （可选）`display.input_rule_bottom: false` 隐藏输入框下分隔线，手机省一行；含仓库原生测试。 |
| 03 | 官方 `requires-python` cap 在 `<3.14`，Termux 无法装旧版 Python → 放宽为 `>=3.11`。 |

补丁已做**双向验证**：`git apply --check --reverse` 通过 = 升级后可以安全重打。
`hermes update` 会覆盖本地改动，升级后跑一次 `deploy/apply-patches.sh`（升级脚本已自动做）。

---

## 验证基线（本机实测）

- `hermes --version` → v0.21.1（upstream a2413495），git 安装方式
- 并发自测：`DaemonThreadPoolExecutor` 并发 8 任务全通过、worker 线程 daemon=True
- 仓库测试聚焦跑：`test_daemon_pool` 4 passed；`test_config` + `test_default_interface_resolution`
  + `test_cli_status_bar` 178 passed / 4 skipped；含新增 `test_tui_input_rule_bottom`
- `hermes update` 全流程（v0.19.1 → v0.21.1）实测完成，补丁重打验证通过

## 安全说明

- 仓库**不含任何密钥**；`config.termux-example.yaml` 只有占位符
- 升级日志里可能出现环境信息；本仓库 `.gitignore` 已屏蔽常见运行时产物
- Hermes 本体与补丁源自 [NousResearch/hermes-agent](https://github.com/NousResearch/hermes-agent)（MIT），
  本仓库（脚本/文档/补丁整理）同样 MIT，见 [LICENSE](LICENSE)

## 姊妹项目

- [autojs6-grok](https://github.com/daodaoyu123/autojs6-grok)：Grok 号池一条龙（AutoJs6 注册 + grok2api 网关），
  配好后可在 `config.yaml` 里按 `config/config.termux-example.yaml` 的示例接入本机网关。
