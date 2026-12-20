# 急救教育自测工具

> 江苏省学校急救教育智慧平台在线自测的自动化工具，Windows 一键版 + Node CLI。

门户域名是 `jijiu.js.cn`，会跳转到实际的接口主机 `jijiu.jshvc.edu.cn`，代码直接访问后者。

平台每次自测 45 题、满分 100 分，要求正确率 85% 以上。本工具利用平台接口自身的特性，一轮完成满分作答。

## 原理

取题接口 `getTheoryPractice` 在返回题目的同时，把正确答案也下发给了前端：

```json
{
  "Question": "误服强酸后，以下处理方法中，不正确的是（ ）。",
  "Answer": "口服牛奶，并速送医院抢救&口服花生油，并速送医院抢救&...",
  "TrueAnswer": "D"
}
```

页面渲染时只取了 `Answer` 按 `&` 拆成选项文本，`TrueAnswer` 从未被使用——
答案在浏览器里，只是没人接。

所以本工具不需要题库、不需要答案库、不需要多轮试错，直接读该字段作答即可。

这是一个典型的**前后端信任边界**问题：服务端把判分依据一起发给客户端，却指望客户端不读。
完整的接口分析见 [docs/protocol.md](docs/protocol.md)。

## 用法

### Windows（推荐给不熟悉命令行的人）

到 [Releases](https://github.com/sanha233-lab/jijiu-auto/releases/latest) 下载 `jijiu-helper-windows.zip` → **整个解压** → 双击 `启动.bat` → 输入账号密码 → 几秒后显示得分。

支持连续输入多个账号。详细说明见 [`windows/使用说明.txt`](windows/使用说明.txt)。

### 命令行

```bash
node node/jijiu-auto.js <用户名> <密码>
```

需要 Node.js **18.15 以上**（建议 20+），无第三方依赖。低于 18.15 的版本没有 `Headers.getSetCookie`，Cookie 会丢失导致登录态失效。

退出码：`0` 满分 / `2` 未满分 / `1` 出错（Node 版与 PowerShell 批量模式；交互模式按用户逐次操作计）。

## 目录结构

```
.
├── node/
│   └── jijiu-auto.js      Node CLI，单文件，零依赖
├── windows/
│   ├── helper.ps1          PowerShell 5.1 实现
│   ├── 启动.bat            启动器
│   └── 使用说明.txt         给最终用户看的说明
├── docs/
│   └── protocol.md        接口分析：登录加密、取题、交卷
└── LICENSE
```

## 实现要点

两版核心流程一致，错误处理细节各有取舍，都按平台实际返回做了结构校验。几个踩过的坑记在这里：

**登录加密**：`UserName` 和 `UserPwd` 都要 AES-128-ECB / PKCS7 后 Base64 再提交，密钥硬编码在 `base.js` 里。Node 用内置 `crypto`，PowerShell 用 `System.Security.Cryptography.Aes`。

**code 字段类型不一致**：登录返回数字 `200`，交卷返回数字 `1`，其它接口返回字符串 `"200"`。统一转成字符串再比较，否则判断永远失败。

**PowerShell 必须存为 UTF-8 with BOM**：5.1 读无 BOM 的 UTF-8 会按 GBK 解析，中文全变乱码。

**非交互环境读不到键盘**：`Read-Host -AsSecureString` 在 stdin 被重定向时会直接挂起且不抛异常，必须先判 `[Console]::IsInputRedirected`。

**老系统 TLS**：Win7/8.1 的 .NET 默认不启用 TLS 1.2，需显式设置 `SecurityProtocol`。

## 计分说明

单选 40 道 × 2 分 + 多选 5 道 × 4 分 = 100 分。

要过 85 分，容错条件是 `单选错数 + 2 × 多选错数 ≤ 7`。多选错 4 道时，单选全对也只有 84 分。

## 风险提示

用之前请清楚这几件事：

- **账号风险**：自动化调用可能触发平台风控，导致账号被限制或本次成绩被判无效。
- **纪律风险**：在线自测属于学校教学环节，代人刷分可能违反学校管理规定。
- **留痕风险**：每次运行都会在平台留下一条自测记录，包含答题时间和分数，可被追溯。
- **时效风险**：平台改版或更换密钥后工具会立即失效，本项目不承诺跟进。
- **责任边界**：以上后果由使用者自行承担，本项目与平台运营方无任何关联。

技术上看，这里真正值得讨论的是那个前后端信任边界：服务端把判分依据一起发给客户端，等于把答案交到用户手里。修复方式很直接——`TrueAnswer` 不该出现在取题响应里，判分放服务端。

## License

[MIT](LICENSE)
