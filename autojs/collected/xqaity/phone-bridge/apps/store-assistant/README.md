# 门店助手（Store Assistant）

> **用途声明（无障碍辅助）**　本应用经 Android 无障碍服务执行界面操作，供无障碍辅助场景与相关技术研究使用；
> 使用者应自行确保用途合法、合规。

本目录是 PhoneBridge 协议之上的**完整产品实例**：一个经 AutoJs6 打包的 Android 应用，
承担「门禁 — 解锁 — 守护 — 执行」四项职责，并内置人设保险库、人设编辑器与发图任务执行器。

方法依据见 `../../docs/04-decision-layer.md`；协议定义见 `../../docs/02-file-bridge-protocol.md`。

---

## 1 职责与实现

| 职责 | 实现 | 关键参数 |
|---|---|---|
| 门禁 | 读取 USB 设备列表，按 VID/PID 匹配授权器；匹配不到且无 `_debug.flag` 时停在授权页 | `CFG.usbVid = 0x303A`、`CFG.usbPid = 0x8A01` |
| 解锁 | 用 `CFG.keyB64` / `CFG.ivB64`（AES-128-CBC/PKCS5）解密 `人设.dat`，渲染明文 `人设.md` | 仅在授权有效期间存在明文 |
| 守护 | 每 20 秒续写授权文件；拔线/失效后 3 秒内停下外部智能体（无障碍点停止按钮） | `CFG.renewMs = 20000`、`CFG.validMs = 60000` |
| 执行 | 轮询 `发图.txt`，完成「备图 → 相册勾选 → 发送 → 核验 → 回执」；悬浮球菜单提供人设编辑、一键装好、权限体检、日志导出 | `CFG.pollMs = 1500` |

辅助能力：

| 能力 | 说明 |
|---|---|
| 人设编辑器 | 子脚本 `edit-persona.js` 经 `_edit_in.json` / `_edit_out.json` 与主脚本交接；回复规则可配 1–3 张图 |
| 资源自部署 | 首次启动把内嵌的 `人设.dat`、`AGENTS.md`、`edit-persona.js` 写到 `/sdcard/门店助手/`，不必手工拷贝 |
| 悬浮球 | 可拖动、位置存 `_ball.json`；发图期间自动挪到左上角并关闭触摸，避免遮挡目标按钮 |
| 权限体检 | 无障碍 / 悬浮窗 / 所有文件访问 / 电池白名单四项，缺项给出跳转入口 |
| 日志 | 每 5 行落盘；单文件超过 800 KB 自动归档；菜单可查看最近 60 行、导出最近 500 行到 `Download/` |

---

## 2 文件

```
store-guard.js        主脚本（打包入口）
edit-persona.js       人设编辑器子脚本（ui 模式）
AGENTS.md             给智能体的行为规则（内嵌，启动时写出一份）
persona.demo.json     示例人设（明文，可编辑）
persona.demo.dat      示例人设（加密，内嵌）
embed.js              把上面三份资源重新内嵌进 store-guard.js
project.json          AutoJs6 打包配置（名称 / 包名 / 版本）
firmware/store-key.ino 硬件授权器固件（ESP32-S3，USB HID）
```

---

## 3 构建

```bash
# 改了 persona.demo.json 之后重新加密（会生成 persona.demo.dat）
node ../../tools/vault-tool.js enc persona.demo.json

# 把 AGENTS.md / persona.demo.dat / edit-persona.js 重新内嵌
node embed.js

# 用 AutoJs6 打包：入口选 store-guard.js，权限勾选 无障碍 / 悬浮窗 / 所有文件访问 / 前台服务
```

授权器固件用 Arduino-ESP32 烧到 ESP32-S3（须为 S3，C3 无 USB OTG）。
烧录前确认 `KEY_VID` / `KEY_PID` 与 `CFG.usbVid` / `CFG.usbPid` 一致。

**不打包也能先看效果**：把 `store-guard.js` 拷到手机任意目录，用 AutoJs6 打开并运行
（给 AutoJs6 本身开无障碍、悬浮窗、所有文件访问权限即可）。首次运行会把
`AGENTS.md`、`edit-persona.js`、`人设.dat` 自动写到 `/sdcard/门店助手/`；
授权页点「演示模式」即可进入主界面。

---

## 4 运行前置

1. 四项权限：悬浮窗 → 无障碍 → 所有文件访问 → 电池白名单（顺序见 `../../docs/03`）。
2. 微信需开启系统「随选朗读」，否则不暴露控件树（见 `../../docs/01` 第 1 节）。
3. 外部智能体（DSH）包名由 `CFG.dshPkg` 指定；换用其它智能体时改这一项。
4. **没有授权器也能跑（演示模式）**：启动时若检测不到授权器，授权页下方有「演示模式（不用授权器）」按钮，
   点一下即写入 `/sdcard/门店助手/_debug.flag` 并当场放行；也可以手动放一个同名文件再启动。
   演示模式下：人设正常解密、悬浮球与菜单可用、发图任务照常执行；仅跳过门禁与看门狗。
   正式使用前插回授权器并删除 `_debug.flag`。

---

## 5 配置项（CFG）

| 键 | 默认值 | 说明 |
|---|---|---|
| `root` / `logDir` | `/sdcard/门店助手/`、`…/日志/` | 工作目录与日志 |
| `personaDat` / `personaMd` | `…/人设.dat`、`…/人设.md` | 人设密文与授权期间明文 |
| `imgDir` / `imgCmd` / `imgResult` | `…/图片/`、`…/发图.txt`、`…/发图结果.txt` | 发图目录与握手文件 |
| `keyB64` / `ivB64` | `PhoneBridge2026K` / `BridgeVector2026` | **公开演示值，部署前必须替换**（与 `tools/vault-tool.js` 同步） |
| `renewMs` / `validMs` | 20000 / 60000 | 授权续期周期与有效期 |
| `pollMs` | 1500 | 授权器（USB）轮询间隔 |

---

## 6 限制

1. **微信版本耦合**：定位依赖节点文本、描述与坐标，微信升级可能失效；处置见 `../../docs/01`。
2. **机型耦合**：发图与聊天校验中的几何比例为 1080×2400 实测值；换机型需重新标定。
3. **演示密钥**：仓库中的密钥、VID/PID 为公开值，仅用于跑通流程；对外分发前应改为私有值。
4. **门禁强度**：门禁基于 USB 设备枚举与时间窗，可被调试开关绕过；它是「防误用/防转卖」的软约束，
   不构成密码学意义上的授权保护。
