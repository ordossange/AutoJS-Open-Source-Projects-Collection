# 大单帧的存活判定: 宿主与 VSCode 扩展 (probe-frame-liveness, 2026-11-30)

Q240 = A (维护者 2026-11-30 15:19, 推荐项). 派生决策 T326 - T330, 见 ROADMAP. 提交 (都只本地): 宿主 7a84e0932 (代码, 单测, 真机脚本) 与 309bf440e (changelog 6.8.1, 10 种语言), VSCode 扩展 4eaec11 (1.4.0, 代码, 单测, 真机用例, protocol.md 第 5 节, changelog 10 种语言), JetBrains 83327cf (只改真机用例与 ROADMAP, 产品代码与 1.1.0 候选 a9f2879 不变).

## 环境

- Sony G8441 (BH900ASK9E, Android 9). 修复前的宿主: AutoJs6 6.8.1 debug (6642, 2026-11-28 的构建, sha256 `c0bdd584...a7f113`). 它的心跳代码与 v6.8.0 相同: `git diff v6.8.0 7972602cb -- JsonSocket.java` 没有一行涉及 ping, heartbeat 与 lastInbound.
- 修复后的宿主: 隔离克隆 (7972602cb + 本改动) 构建的同版本 universal, 官方证书, 覆盖安装保留数据 (维护者在选择题里同意, 照 Q237). 跑完装回, sha256 与备份一致 (lastUpdateTime 变为 2026-11-30 16:36:51).
- 所有限速都在电脑上的中转里做 (adb forward 加中转), 数据是不可压缩的随机内容, 没有点按.

## 宿主 (`tools/debug/dev_connection_slow_frame_check.py`, 400 KiB/s)

| 检查 | 修复前 | 修复后 |
| --- | --- | --- |
| receive: 电脑向手机发一帧 36 MiB | FAIL: 第 59.0 秒由手机断开 (23616 / 36864 KiB) | PASS: 92.2 秒传完, 手机途中发了 18 个 ping, 最长静默 5.0 秒, md5 一致, 之后心跳正常 |
| send: 手机向电脑发一帧 38229 KiB (`fs.read` 28 MiB 内容, 不分块) | FAIL: 第 93.1 秒流结束 (36687 KiB) | PASS: 97.2 秒, 内容一致, 之后心跳正常 |
| stall-in: 电脑发到一半就停 (连接不断) | FAIL: 最后一个字节之后 46.9 秒断开 (从最后一条完整消息算正好 60 秒) | PASS: 最后一个字节之后 66.9 秒断开 |
| stall-out: 电脑不再读取 | FAIL: 电脑最后一次读取之后 0.1 秒就断开 (电脑一直在读, 从最后一条完整消息算正好 60 秒) | PASS: 电脑停止读取之后 67.5 秒断开 (手机的静默 78.9 秒; 容许 40 - 85 秒) |
| 服务端模式, forward, 文件 | 已还原 | 已还原 |

- 不限速时的吞吐 (同一个 38229 KiB 的帧): 修复前 3.3 秒, 修复后 2.8 秒 (3 次). 16 KiB 分片与 256 KiB 发送缓冲没有拖慢.

## VSCode 扩展 (`src/itest/slowLink.ts`, 36 MiB 的项目)

| 扩展 | 宿主 | 速率 | 结果 |
| --- | --- | --- | --- |
| 修复前 | 修复前 | 1 MiB/s | FAIL: 第 28.5 秒 `heartbeat timed out` (19008 KiB) |
| 修复后 | 修复前 (= 6.8.0 的心跳) | 1 MiB/s | PASS: 45.9 秒传完, 其间 38.5 秒没有收到任何消息, md5 一致, 之后心跳正常 |
| 修复前 (= 1.3.0 的心跳) | 修复后 | 400 KiB/s | PASS: 104.1 秒 |
| 修复后 | 修复后 | 400 KiB/s | PASS: 102.3 秒 |

## JetBrains 插件 (`SlowLinkRealDeviceE3Test`, 36 MiB 的项目)

| 插件 | 宿主 | 速率 | 结果 |
| --- | --- | --- | --- |
| 1.1.0 候选的代码 (a9f2879) | 修复后 | 400 KiB/s | 13 / 13: 93 秒, 最长静默 6.0 秒 |
| `DeviceConnection.kt` 换成 a9f2879~1 (1.0.0 的心跳) | 修复后 | 400 KiB/s | 13 / 13: 93 秒, 最长静默 6.3 秒 |
| 1.1.0 候选的代码 (改过的用例, 默认速率) | 修复前 | 1 MiB/s | 13 / 13: 37 秒, 1 个 ping, 最长静默 20.0 秒 |

## 兼容

- 没有新增消息, hello 与 features 不变: 只改了何时发 `ping`, 何时判失联. 每个版本都会立即答 `pong`.
- 宿主修复后: 旧扩展与旧 JetBrains 插件的心跳时限 (25 - 30 秒) 由宿主途中的 ping 满足 (上面两行 "修复前" 的扩展 / 插件对修复后的宿主). ping 的节拍仍看完整消息 (20 秒), 所以它们平时看到的与以前相同; v1 对端与 hello 之前不发 ping.
- 扩展修复后对 6.8.0: 发送方向见上表; 接收方向, 扩展途中的 ping 使只认完整消息的 6.8.0 宿主不断开 (单测; 这一种没有在真机上单独跑). 6.8.0 自己仍有 60 秒上限: 一帧向它发 60 - 80 秒以上时由它断开, 这只能由新宿主解决, `protocol.md` 第 5 节写明.

## 单测与变异对照

- 宿主 `PeerLivenessTest` 18 项 (JVM). 16 种变异全部测出: M1 只认完整消息 (修复前的入站), M2 永不超时, M3 出站算存活, M4 排队的 ping 没有额外时间 (修复前的出站), M5 出站延长已写出的 ping, M6 接收途中不发 ping, M7 ping 节拍改看字节, M8 不分片, M9 入站不回报, M10 排队的 ping 永远等, M11 start 之前发 ping, M12 排队的 ping 之后再排一个, M13 收到字节后忘记排队的 ping, M14 停顿之后的小消息触发 ping, M15 写出之前就回报, M16 时限加倍.
- 宿主 `:app:testAppDebugUnitTest` 全量 8771 项: 2 项失败, 是此前登记的积压 (`ScriptModuleArityTest` 的 camera 四项与连带的 `PickResultTypeInitOrderTest`, 归 3-Prism), 与本改动无关. `:app:testInrtDebugUnitTest --tests "org.autojs.autojs.pluginclient.*"` 通过. inrt 源门禁 3 / 3, changelog 翻译与生成检查通过.
- 扩展 `src/test/heartbeat.test.ts` 13 项 (内存链路与真实套接字), 全部单测 95 / 95. 15 种变异全部测出: E0 修复前的代码 (7 项失败), E1 从入队算起, E2 排队时永不超时, E3 出站算存活, E4 永不超时, E5 整帧交出, E6 只认完整消息, E7 事件循环繁忙之后不再看一眼, E8 ping 堆积, E9 队列没写完就结束, E10 bye 之后还写, E11 接收途中不发 ping, E12 每次入站都发 ping, E13 一次交出全部片段, E14 不守途中 ping 的间隔.

## 已知的边界

- Node.js 不能限制套接字的系统发送缓冲 (宿主与 JetBrains 插件限到 256 KiB), adb 的中间缓冲也管不到. 因此扩展的 ping 可能已进系统缓冲, 而它前面的几 MiB 还在路上. 对修复后的宿主没有影响 (途中的 ping 是端到端的证据); 对 6.8.0, 在 macOS / Linux 上以很低的速率传几 MiB 的帧时, 写出后 10 秒仍可能误判. Windows 上的实测没有出现 (上表 "修复后 / 修复前" 一行).
- JetBrains 插件作为接收方在途中不发 ping (1.1.0 候选已定), 登记为 Q241.
