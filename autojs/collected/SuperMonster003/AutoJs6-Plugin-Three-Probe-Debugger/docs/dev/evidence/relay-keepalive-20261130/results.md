# 保活连接上的 WebSocket 升级也是前端附加 (probe-relay-keepalive, 2026-11-30)

Q238 = C (维护者 2026-11-30 10:35, 随 1.1.0 修, 不是推荐项). 派生决策 T319 - T322, 见 ROADMAP. 插件提交 ad8f02f (修复, 测试, changelog, 文档) 与 114ff50 (两处测试修正), 1.1.0 线, 只本地.

## 环境

- Sony G8441 (BH900ASK9E, Android 9), 宿主 AutoJs6 6.8.1 debug (6642, sha256 `c0bdd584...`, 与批次 22 的备份一致, 没有更换). 这个宿主不含提交 5c5e1abd6 (Node.js 启动的等待时限参数, Q236), 也不含 c9a3a53fc (T305 / T306: 核对方式是 APK 里 `DebugSourceEntry.isInternal` 仍为 final).
- Node.js 运行时插件 2.2.0 (415), TypeScript Engine 0.7.1 (127, release, 临时装上, 用完卸载).
- 3-Probe Debugger 1.1.0 debug: 修复前 93 (f465ad0), 修复后 95 (ad8f02f) 与 96 (114ff50, 应用代码同 95).
- DAP 经 `adb forward`, 局域网直连与开发连接隧道. 矩阵与稳定性的逐项报告在本目录.

## 修复前后

| 检查 | 修复前 | 修复后 |
| --- | --- | --- |
| `check_p37_node_relay.py` 的新项 `upgrade-on-kept-connection` (同一连接先 GET `/json/version` 与 `/json/list`, 再升级, 头分两次发) | FAIL: 10 秒内没有附加提示 (停在入口 url) | PASS: 附加提示, 停在首行, 恢复后 destroyed=1, close 1000, exit 0, 之后中继答 503 |
| 同一脚本的原有各项 (另开连接) | PASS | PASS |
| Java `HttpClient` (JDK 21, HTTP/1.1, 连接池, 真实的客户端) | 没有附加提示, 恢复 12 秒后前端仍开着, 13.5 秒后会话才结束 | 有附加提示, 1.2 秒后会话结束, close 1000 |
| `NodeInspectorRelayTest` (仪器, 新增 4 项, 在 HEAD 中继 + 新测试 + 新假 Inspector 的对照构建上跑) | 8 PASS / 3 FAIL: `anUpgradeOnAKeptConnectionIsAFrontEnd`, `requestsReadTogetherAreAnsweredBeforeTheUpgrade`, `anUpgradeOnAKeptConnectionFindsTheScriptItNames` (新的 `plainHttpOnAKeptConnectionIsUnchanged` 新旧都 PASS, 即普通 HTTP 透传不变) | 11 / 11 |
| `DapPairingTest` (新增 `anUpgradeOnAKeptConnectionNeedsASessionStill`) | 新增项 FAIL | 13 / 13 |
| `RelayPassThroughTest` (JVM, 新增 10 项) | (新类) | 10 / 10 |

## 真机门禁 (修复后, G8441)

| 检查 | 结果 |
| --- | --- |
| 全部仪器测试 (`am instrument`, 18 个类) | 135 / 135: DapServerEndpointTest 21, DapRequestMappingTest 20 (含数据断点), DebugAdapterRuntimeTest 20, DapPairingTest 13, NodeInspectorRelayTest 11, StatusScreenDeviceTest 7, HomeNavigationDeviceTest 6, ThreeProbeDebuggerContractTest 6, DapChildSessionTest 5, DapPauseSnapshotTest 4, PairedScreenDeviceTest 4, PairingNotificationDeviceTest 4, ReleaseHistoryPageTest 4, UiBridgeServiceTest 3, DapListenerRestartTest 2, LanCheckDialogDeviceTest 2, PauseNotifierDeviceTest 2, HostAppearanceStoreDeviceTest 1. 首次运行为 134 / 135 (`ReleaseHistoryPageTest.releasesExpandAndCollapse`, 原因见 T322, 已修) |
| `check_p37_node_relay.py --expect-wait-ms 30000` | 9 PASS, 1 SKIP (`lan-rejection`, 属 P3.5). 含新项. 请求 120 秒等待的一项在这个宿主上只能核对 30 秒的回退; 120 秒 (45 秒处附加) 以批次 22 在含 5c5e1abd6 的宿主上的结果为准: `D:/idea-projects/.claude/boards/notes/3-probe/jb-node-wait-e3/p37-new-host.log` |
| `check_p32_transport.py` | 9 PASS |
| `check_p33_requests.py` (假宿主) | 22 PASS |
| `check_p33_requests.py --host real` (真实宿主, 含数据断点) | 29 PASS |
| `check_p35_pairing.py` (不带 `--confirm`) | 8 PASS (含中继 403 / 503 与密钥放行) |
| `check_p38_child_sessions.py --slow` | 7 PASS |
| `check_p43_pause_notice.py` | 7 PASS |
| `check_continued.py` | 8 PASS (js / ts 各 120 次, 0 个 `continued`, 0 次停下早于应答) |
| `check_ts_step.py --host-without T305,T306` | 13 PASS, 3 GAP (`ts-file-entry`, `ts-text-steps`, `ts-text-entry`, 都只因这个宿主不含 T305 / T306). 含 c9a3a53fc 的宿主上的全通过见 `docs/dev/evidence/ts-step-20261127/` |
| `check_p71_matrix.py` (3 引擎 x ADB / 隧道 / 局域网 x 启动 / 附加 / 等待, 12 个额外行, 含 ADB 与隧道的数据断点) | 41 格: 38 PASS, 3 N/A (按设计: Node.js 附加答 not_attachable), 0 FAIL. 首次运行有 11 个隧道格失败 (脚本错误, T322, 已修), 重跑的就是这一份报告 |
| `check_p72_stability.py` (restriction, host-kill, plugin-kill, plugin-kill-background) | 4 PASS |
| `device_plugin_center_check.py` | 7 PASS |

没有跑: `check_p72_stability.py` 的 `idle` (熄屏 60 分钟, 会让手机锁屏, 与本改动无关), `run_p4_ui_tests.py` (只用于模拟器, 其中的界面类已含在上面的仪器测试里), `check_p73_examples.py` (需要人操作), 宿主侧的 `tools/debug/p72_gate.py` (宿主没有改动).

## 构建与静态检查

- 工作机完整构建 (`assembleDebug`, `testDebugUnitTest`, `lintDebug`, `assembleDebugAndroidTest`, `verifyRuntimeDependencyLock`): 通过. JVM 单测 29 个类 198 项 0 失败 (此前 188). lint 0 错误, 15 个警告 (依赖版本与图标类, 修复前就有).
- `generate_markdown.py --check` (10 语言, 36 个文件), `generate_third_party_notices.py --check`, `generate_icon_studio.py --check`, `check_repository.py`, `git diff --check` 通过.

## 设备还原

3-Probe Debugger, 测试包与 TypeScript Engine 已卸载, adb forward 为 0, `/sdcard/Download` 与 `/data/local/tmp` 没有留下文件, 无障碍设置与宿主 (lastUpdateTime 2026-11-30 00:58:29) 与开始时一致, 插件中心的启用选择由各脚本还原.
