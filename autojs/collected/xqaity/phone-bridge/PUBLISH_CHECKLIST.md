# 发布检查清单

本清单用于在仓库公开前移除个人数据、客户数据与密钥，并界定公开范围。

---

## 1 自动扫描

```bash
python tools/check_sensitive.py .
```

通过标准：输出 `✅ 没扫到手机号 / 邮箱 / 密钥 / 客户词`，退出码 0。

客户词表不进入仓库。首次使用先建立本地副本：

```bash
cp tools/blocked.example.txt tools/blocked.txt
# 逐行填入客户名、店铺名、会话昵称
```

`tools/blocked.txt` 已被 `.gitignore` 排除。

---

## 2 禁止提交的类别

| 类别 | 示例 | 依据 |
|---|---|---|
| 安装包 | `*.apk` | 体积大；产物包含内嵌的全部资源 |
| 加密数据 | `*.dat` | 客户话术全集；`persona.demo.dat` 除外（仓库自带的演示人设） |
| 交付物 | `*.docx`、交付包 `*.zip` | 含客户名、联系方式、装机信息 |
| 运行日志 | `log/`、`*.log` | 会话内容与时间线 |
| 图像材料 | 截图、录屏、授权器图标以外的一切图片 | 头像、昵称、群名均在画面内 |
| 客户词表 | `tools/blocked.txt` | 文件本身即为名单 |
| 签名材料 | `*.keystore`、`*.jks` | 泄露后既往构建可被伪造 |

`.gitignore` 已覆盖大部分，但不作为唯一保障。提交前应核对 `git status`。

---

## 3 公开版本已做的替换

以下值在入库前已改为中性值；**正式部署前应再次替换**为本机私有值：

| 项 | 公开版取值 | 位置 |
|---|---|---|
| 人设对称密钥 | `PhoneBridge2026K` / `BridgeVector2026` | `apps/store-assistant/store-guard.js`（`keyB64`/`ivB64`）、`tools/vault-tool.js` |
| 授权器 VID/PID | `0x303A` / `0x8A01` | `apps/store-assistant/store-guard.js`、`firmware/store-key.ino` |
| 包名 | `com.phonebridge.storeassistant`、`com.phonebridge.groupadder` | 两个 `project.json` |
| 示例人设 | 通用店铺（5 条规则） | `apps/store-assistant/persona.demo.json`（`*.dat` 重签） |
| 示例图片名 | `产品图A.jpg` 等 | `AGENTS.md`、`store-guard.js` 注释 |
| 示例客户昵称 | `示例客户`、`示例甲/乙/丙…` | 同上与 `apps/group-adder/main.js` 注释 |

改完密钥后须同步三处：`store-guard.js` 的 `keyB64/ivB64`、`tools/vault-tool.js` 的 KEY/IV、
`persona.demo.dat` 重新加密并 `node apps/store-assistant/embed.js` 重嵌。

---

## 4 公开范围

| 内容 | 是否公开 | 说明 |
|---|---|---|
| 控件层观测结论 | 是 | 通用价值最高，且不含业务数据 |
| 文件桥协议 | 是 | 与具体应用无关，动作集可扩展 |
| 执行层实现（发图 / 读屏 / 点击） | 是 | 已验证；文本发送标注为未验证 |
| 门店助手（门禁 / 人设 / 图片任务 / 菜单 / 日志） | 是 | `apps/store-assistant/`；密钥与 VID/PID 为演示值 |
| 加群成员（批量加群友 + 备注账本） | 是 | `apps/group-adder/`；昵称样例已改为占位名 |
| 硬件授权器固件 | 是 | `apps/store-assistant/firmware/store-key.ino` |

---

## 5 不随仓库提供的内容

协议本身与动作集不限消息规模与对象范围。以下内容属部署方私有数据，不入库：

1. 真实客户名单、聊天昵称、话术与规则库（仓库只带通用示例）；
2. 生产环境的人设密钥与授权器 VID/PID（仓库只带演示值）；
3. 运行期产物：日志、账本、发图副本、`_debug.flag`。

新增动作的协议扩展方式见 `docs/02`；应用层的结构见 `docs/05`。

---

## 6 表述规范

| 不宜使用 | 建议表述 |
|---|---|
| "微信自动回复机器人" | "Android 无障碍自动化的技术验证，以微信为例" |
| "代替人工、无人值守群发" | "以受限文法驱动界面操作，逐条核验" |
| "不会封号" | 不得出现。任何自动化都无法承诺账号状态；只写"账号风险由使用者承担" |

**README 顶部的「用途声明（无障碍辅助）」须保留**：它界定项目的用途与执行通道，
是读者进入仓库后看到的第一段说明；修订时不得删除，也不得改写成与事实不符的表述
（例如宣称已获某机构认证）。

对能力边界的描述应与验证状态一致：真机验证过的写"已验证"，只有骨架的写"未验证"。
对外行文的定位是**方法**——语义层与执行层分离、成功判据取状态变化、歧义即拒发；
执行器（AutoJs6 / 自研无障碍应用 / Appium / ADB）只是该方法的可替换实例。

---

## 7 提交前核对

```bash
git status                        # 无 apk / dat / 日志 / 截图
python tools/check_sensitive.py .  # 退出码 0
git diff --stat
```

```bash
git init
git add .
git commit -m "docs: 控件层观测结论与文件桥协议"
git remote add origin git@github.com:<account>/phone-bridge.git
git push -u origin main
```
