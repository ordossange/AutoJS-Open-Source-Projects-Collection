# TypeScript 单步跑到结束: 定位与修复 (probe-ts-step, 2026-11-27)

目检 P9.2 第 4 项 (`jb-manual-e4-20261127/results.md`) 的后续. 派生决策 T305 / T306, 待决 Q232 / Q233, 见 ROADMAP.

## 环境

- Sony G8441 (BH900ASK9E, Android 9, WebView 提供者 Chrome 126). 原宿主 AutoJs6 6.8.1 debug (6642, 2026-11-22 安装, c9a3a53fc 之前的开发构建).
- 3-Probe Debugger 1.1.0 debug (85, 应用代码同 e292147, 与目检同一构建).
- TypeScript Engine 0.7.1 (127, release) 与 0.6.3 (82, 从 tag v0.6.3 导出后自建的 debug 与 release 包).
- DAP 经 `adb forward` 直连, 不经 JetBrains 与 VSCode.

## 复现 (原宿主)

样例 `long.ts`: `a = 20`, `b = 42`, 第 3 行 `total = a + b`, 第 4 行 `twice = b * 2`, 第 5 行输出, 断点在第 3 行.

| 启动方式 | TypeScript Engine | 第 3 行停下后 `next` 之后的事件 |
| --- | --- | --- |
| 文件 (`program` + `localRoot` / `remoteRoot`) | 0.7.1, 0.6.3 | response, continued, stopped (step) 停在第 4 行, 之后第 5 行, 正常 |
| 文本 (`program` + `content`, LF 与 CRLF) | 0.7.1, 0.6.3 | response, continued, output `62 42 84`, exited 0, terminated; 没有 stopped |
| 文本, 加 `justMyCode: false` | 0.6.3 | 第 4 行, 第 5 行, 正常 |
| 文本, 加 `stopOnEntry: true` | 0.6.3 | 不停在入口, 直接停在第 3 行的断点 |
| 文本 `.js` (Rhino) | - | 第 4 行, 正常 |

- 文本启动时 `loadedSources` 里 `long.ts.generated.js` 带 `presentationHint: deemphasize` (内部源), `long.ts` 不带.
- 文件启动加 `stopOnEntry: true` 时入口停在 `long.ts.generated.js:1` (生成代码里无映射的行), 下一步才到 `long.ts:1`.
- JetBrains 插件 (`AutoJs6DebugSession.source`) 与 VSCode 扩展 (`debug.ts` 的 `localFile`) 对本地文件都发 `program` + `content`, 即文本启动.

结论: 宿主 core.debug 的问题. 文本 `.ts` 编出的生成源名 `<名字>.ts.generated.js` 不是路径, `DebugSourceNames.isInternal` (T43) 判为内部源, justMyCode 下 `DebugTarget.stop` 越过内部源中的单步, 暂停与入口停下; 断点不受影响. 修复见宿主 c9a3a53fc (T305 / T306).

## 首次编译失败 (Q233)

插件进程被 `am force-stop` 后, 用新内容 (编译缓存未命中) 文本启动 `.ts`:

| TypeScript Engine | 结果 |
| --- | --- |
| 0.6.3 release | 4 / 4 次 stderr `TypeScriptExecutionException: Compiler process supervisor registration is not ready.`, exited 1, 约 1.1 s |
| 0.7.1 release | 4 / 4 次停在断点, 约 3.3 s |

0.6.3 的发布包在 supervisor 注册完成前立即拒绝编译, 0.7.0 (TypeScript Engine 6e28d0f) 起最多等 3 秒. debug 包不做这项检查.

## `continued` 的顺序 (Q232)

Rhino 文件启动, 40 行脚本逐行 `next` 两轮共 80 次, 每次记录 continued (c), stopped (s), next 应答 (r) 到达的先后: rcs 62, crs 13, csr 5. 本轮没有 s 先于 c; 当天早些时候的一次复现见过 stopped 之后才到 continued.

## 修复后的验证

`tools/e2e/check_ts_step.py` (12 行: TypeScript / Rhino x 文件 / 文本 x 单步 / 继续 / 入口):

| 宿主 | TypeScript Engine | 结果 |
| --- | --- | --- |
| 原宿主 6642 | 0.7.1 | 9 PASS, 3 GAP (`--host-without T305,T306`: ts-file-entry, ts-text-steps, ts-text-entry) |
| 含 c9a3a53fc 的宿主 (隔离克隆 d515574f3 + 修复, debug universal) | 0.7.1 | 12 / 12 PASS |
| 同上 | 0.6.3 release | TypeScript 6 行 6 / 6 PASS |

同一宿主上 `check_p33_requests.py --host real` 29 项全部 PASS (Rhino 断点, 单步, 暂停, justMyCode, 异常, TypeScript 往返等). 宿主 JVM 单测 `org.autojs.autojs.core.debug.*` 16 个类 135 项通过 (含新增的 2 项).

验证后 G8441 已装回原宿主 (sha256 与事先拉取的备份一致), 卸载了 3-Probe 与 TypeScript Engine, 没有留下 adb forward 与推送的文件.
