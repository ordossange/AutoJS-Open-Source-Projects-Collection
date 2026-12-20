# 3-Probe Debugger 1.1.0 发布门禁 (probe-rel-plugin, 2026-12-05)

finale F-Q20 = A (维护者 2026-12-05 01:58): 1.0.0 不单独发布, 首个公开版本是从 master 发出的 1.1.0. 本目录是发布提交 c2ff9ab (`VERSION_BUILD` 106, changelog v1.0.0 / v1.1.0 都是 2026/12/05) 上的门禁, 批次 23 (`../relay-keepalive-20261130/`) 那一套在公开的宿主上重跑, 另加 release 包的冒烟.

## 环境

- Sony G8441 (BH900ASK9E, Android 9, arm64): 宿主 AutoJs6 6.8.1 公开发布包 (versionCode 7732, 2026-12-04 16:44 安装, 没有更换; 含 c9a3a53fc (T305 / T306) 与 5c5e1abd6 (Q236)), Node.js 运行时插件 2.2.0 (415), TypeScript Engine 0.7.1 公开版 (127, `autojs6-plugin-typescript-engine-v0.7.1-arm64-v8a-153BB711.apk`, sha256 与 GitHub Release 资产一致; 临时装上, 用完卸载).
- 插件: debug 包 (工作机构建, versionCode 106, 官方证书, 含 E2E 控制接收器) 跑全部脚本; release 包 `autojs6-plugin-three-probe-debugger-v1.1.0-ee05269e.apk` (2,217,603 字节, sha256 `409137c7645f724934d5d510791c417667247560a555dda14eb7269506549cd5`) 做冒烟.
- DAP 经 `adb forward`, 局域网直连 (调试包的令牌) 与开发连接隧道. 矩阵与稳定性的逐项报告在本目录; 各脚本的逐行输出在本机的 `logs/*.log` (被 .gitignore 忽略, 不入库; 仪器测试的原始输出约 300 KB, 没有保留), 每步的起止与结论行在 `logs/summary.txt`.

## 构建与静态检查

- 工作机 `verifyRuntimeDependencyLock assembleDebug testDebugUnitTest lintDebug assembleDebugAndroidTest`: BUILD SUCCESSFUL. JVM 单测 31 个类 204 项 0 失败 (批次 23 时 198); lint 0 错误, 15 个警告 (依赖版本与图标类, 此前就有).
- `py D:/idea-projects/prepush_check.py` (本机): 6/6 (clean worktree, build number 106 = 提交数 106, generated documentation, icon resources, repository contract, testDebugUnitTest).
- 工作机 `:app:appendDigestToReleasedFiles`: BUILD SUCCESSFUL. 核对: aapt2 versionName 1.1.0 / versionCode 106, 非 debuggable; apksigner 只有 v2, 证书 SHA-256 `31a681fcfffb3e428420cae280ded89292b12a3b0f59e19b7a73e32a8ae4c213`; `zipfile.testzip()` 无错; 原生库只有 `libandroidx.graphics.path.so` x 4 ABI, `zipalign -c -P 16` 通过; 文件名的 CRC32 `ee05269e` 与内容一致.

## 真机门禁 (debug 包)

| 检查 | 结果 |
| --- | --- |
| 全部仪器测试 (`am instrument`, 19 个类) | 141 项: 135 PASS, 6 项按设计跳过 (ApplicationNightModeDeviceTest 要 Android 12 及以上, 本机是 9), 0 失败. DapServerEndpointTest 21, DapRequestMappingTest 20, DebugAdapterRuntimeTest 20, DapPairingTest 13, NodeInspectorRelayTest 11, StatusScreenDeviceTest 7, HomeNavigationDeviceTest 6, ThreeProbeDebuggerContractTest 6, DapChildSessionTest 5, DapPauseSnapshotTest 4, PairedScreenDeviceTest 4, PairingNotificationDeviceTest 4, ReleaseHistoryPageTest 4, UiBridgeServiceTest 3, DapListenerRestartTest 2, LanCheckDialogDeviceTest 2, PauseNotifierDeviceTest 2, HostAppearanceStoreDeviceTest 1 (都全过). 第一次运行时手机是图案锁屏, 界面类 23 项失败 (Compose 找不到界面); 维护者解锁后整套重跑, 即上面的结果 |
| `check_p37_node_relay.py` | 10 PASS, 1 SKIP (`lan-rejection`, 属 P3.5). 含 `wait-asked-for` (请求 120000 ms, 事件报 120000 ms, 45 s 后附加并停在首行) 与 `upgrade-on-kept-connection`. 公开的宿主已含 5c5e1abd6, 120 秒等待在本机直接核对 (批次 23 的宿主只能核对 30 秒的回退) |
| `check_p32_transport.py` | 10 PASS (各脚本的计数都含主机, 安装, 开关等准备行) |
| `check_p33_requests.py` (假宿主) | 23 PASS |
| `check_p33_requests.py --host real` (真实宿主, 含数据断点) | 30 PASS |
| `check_p35_pairing.py` (不带 `--confirm`) | 9 PASS (含中继 403 / 503 与密钥放行) |
| `check_p38_child_sessions.py --slow` | 8 PASS |
| `check_p43_pause_notice.py` | 8 PASS |
| `check_continued.py` | 9 PASS (js / ts 各 120 次命令, 每次都停在应停的行, 0 个 `continued`) |
| `check_ts_step.py` (不带 `--host-without`) | 12 项全 PASS: ts / js 各六项 (文件与文本两种来源的单步, 继续, 入口), 另有 5 行准备与收尾. 批次 23 的 3 个 GAP 只因当时的宿主不含 T305 / T306, 公开的宿主上全部通过 |
| `check_p71_matrix.py` (3 引擎 x ADB / 隧道 / 局域网 x 启动 / 附加 / 等待, 12 个额外行) | 41 格: 38 PASS, 3 N/A (按设计: Node.js 附加答 not_attachable, T17), 0 FAIL (`p71-matrix-G8441-7732-20261205-release-gate.md`) |
| `check_p72_stability.py` (restriction, host-kill, plugin-kill, plugin-kill-background) | 4 PASS (`p72-stability-G8441-7732-20261205-release-gate-unlocked.md`). 锁屏时的第一次运行是 1 PASS, 3 SKIP (脚本识别出锁屏: 锁屏后面重启的 AutoJs6 停在启动画面, `p72-stability-G8441-7732-20261205-release-gate.md`) |
| `device_plugin_center_check.py` | 7 PASS |

## release 包冒烟

| 检查 | 结果 |
| --- | --- |
| `check_p71_matrix.py --release --no-lan --only ...` (release 包装在 debug 包之上, 同签名同 versionCode) | 7 格全 PASS: rhino-adb-launch / attach / wait, typescript-adb-launch, node-adb-launch, rhino-tunnel-launch, extra-rhino-data-breakpoint (`p71-matrix-G8441-7732-20261205-release-smoke.md`) |
| `device_plugin_center_check.py --plugin-apk <release 包> --uninstall` | PASS: INFO 与 DEBUG_ADAPTER 服务, 唤醒活动, 启动器入口都被发现, 结束时卸载 |

没有在 release 包上做的: 局域网配对 (release 包读不到令牌, 要维护者切监听范围并在手机上点 "允许并记住"; 配对代码与 debug 包相同, 已由上面的 `check_p35_pairing.py`, DapPairingTest 13 项与矩阵的局域网格覆盖). 没有跑: `check_p72_stability.py` 的 `idle` (熄屏 60 分钟会锁屏), `run_p4_ui_tests.py` (只用于模拟器, 界面类已含在仪器测试里), `check_p73_examples.py` (要人操作).

## 设备还原

3-Probe Debugger, 测试包与 TypeScript Engine 已卸载; adb forward / reverse 为 0; `/data/local/tmp`, `/sdcard/Download`, `/sdcard/脚本` 的文件列表, 已装应用列表与无障碍设置与开始时的快照一致; 宿主 (lastUpdateTime 2026-12-04 16:44:38) 未换; 插件中心的启用选择由各脚本还原. 手机留在解锁亮屏的状态 (维护者应本卡请求解锁; 开始时是熄屏锁屏), 方便后面的前端卡片用它.
