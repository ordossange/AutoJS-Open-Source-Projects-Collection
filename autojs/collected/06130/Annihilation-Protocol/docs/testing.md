# 验证手段（AutoJS 实测为主，无头 / RCON 为辅）

> 分离自 `AGENTS.md`。

## AutoJS 实测（首选）

活着的游戏 + AutoJS MCP 端点 = 秒级往返的自测回路，**优先用它**，别默认把验证推给用户。

- **前置检查**：`run/mods/` 必须有 `AutoJS-neoforge-*.jar`（本项目已带 KubeJS + rhino，走 KubeJS 上下文）；端点 `http://127.0.0.1:25585`，先 `GET /health` 探活，再调 MCP `status` 看两端：
  `server` 端只在**加载了世界**（集成服务器）后才注册，`client` 端随客户端启动即注册。
- **后台起客户端**：`./gradlew.bat -g G:\.gradle runClient`（Java 21）。进世界后先 `AutoJS.background(true)` 放鼠标：
  单人只在挂暂停界面时暂停，失焦不停，但暂停界面会停 tick 并吞掉脚本驱动的输入（`where()` 会显示 `paused`）。
- **建测试世界**（客户端侧；实测约 12s，`eval_js` 必须传 `timeout_ms`，默认 5s 会超时）：

```js
var MC = Java.loadClass('net.minecraft.client.Minecraft').getInstance();
var settings = new LevelSettings('AP AutoJS Test', GameType.CREATIVE, false, Difficulty.NORMAL, true, new GameRules(), WorldDataConfiguration.DEFAULT);
var dims = new JavaAdapter(Java.loadClass('java.util.function.Function'), {
  apply: function (ra) { return WorldPresets.createNormalWorldDimensions(ra); }
});
MC.createWorldOpenFlows().createFreshLevel('AP AutoJS Test', settings, WorldOptions.defaultWithRandomSeed(), dims, null);
```

  签名以 `build/moddev/artifacts/neoforge-*-sources.jar` 为准，别猜版本差异。
- **跑 `/ap` 命令并读回显**：`AutoJS.command()` 返回 `null`、不回传文本，要断言输出就自建 `CommandSource` 接管：

```js
var captured = [];
var src = new JavaAdapter(Java.loadClass('net.minecraft.commands.CommandSource'), {
  sendSystemMessage: function (c) { captured.push(String(c.getString())); },
  acceptsSuccess: function () { return true; },
  acceptsFailure: function () { return true; },
  shouldInformAdmins: function () { return false; }
});
var stack = AutoJS.player().createCommandSourceStack().withSource(src);
AutoJS.server().getCommands().performPrefixedCommand(stack, 'ap selftest');
// captured -> ["自测：140/140 通过"]
```

- **客户端视角可直接断言**：`ClientBattleState.state() / gateHp() / gateMaxHp() / remaining() / alive()` 都是 public static，客户端侧 eval 一读就知道服务端广播有没有落地。
- **方块同步链路**：服务端 `AutoJS.setBlock` 后，客户端 `AutoJS.blockInfo` 立刻应看到同一方块。
- **部署 / 撤退 RPC 往返**：客户端侧调 `annihilation_protocol.client.ClientDeployRequest.send(BlockPos pos, int slot)`（物品路径传 `APChannels.SLOT_CURRENT = -1`，由服务端解析成当前选中槽位），
  撤退调 `ClientDeployRequest.sendRetreat(int slot)`，两者走的是真实的客户端 → 服务端发包路径。
  回执**不再有客户端镜像字段**（`lastRetreatResult()` / `remainingCooldown()` 这类只写不读的 getter 已删除）：
  部署回执表现为动作栏一行 `msg.annihilation_protocol.deploy.<RESULT>`，撤退**只在失败时**弹一行；
  脚本化断言请读服务端真值（槽位状态 / 场上实体数），或开 `debugLogging` 看 `[AP] 部署请求` / `[AP] 撤退请求` 日志。
  **注意**：这只覆盖「发包之后」的那一段——手势本身（拖拽、点卡）不可合成，见 `limitations.md` 与下面的撤退小节。
- **`AutoJS.command()` 有两个坑，合起来最容易被误判成「命令静默失效」**：①**不带玩家身份**——它跑在无玩家的 source 上，所有 per-player 命令（`/ap deck *`、以及任何用 `ctx.getSource().getPlayer()` 的命令）会走 `sendFailure` **静默失败**，不抛异常、不改状态；②**不返回执行结果**，命令写错时「未知命令」也只进聊天栏。
  实测：`AutoJS.command('ap deck set 1 operator_guard')` 等 2.5 秒后槽位仍为空（排除了「延迟执行」这一解释）。
  要跑 per-player 命令或断言成败，用：`var stack = AutoJS.player().createCommandSourceStack(); var pr = AutoJS.server().getCommands().getDispatcher().parse(cmd, stack); AutoJS.server().getCommands().performCommand(pr, cmd);`
  命令路径照 `docs/level-config.md:7-11` 抄，别凭印象写（`region`/`path`/`tile`/`grid` 是 `/ap` 顶层节点，**不在** `config` 下；`/ap deploy` 现在是 `<slot> [pos]`，`debug` 才是 operatorId 后门）。
- **部署界面的拖拽手势目前只能人工验证**：`glfwSetCursorPos` 在无真实输入的环境里移不动光标（窗口有焦点也无效），
  合成不出拖拽。人工步骤：按 `B` → 从绿色（就绪）卡拖到地上的 `deploy_tile` 上松手 → 干员应出现在**指向的那一格**。
  日志里有证据链（`run-client/logs/latest.log`）：`[AP] 部署拖拽 槽位 N：落在部署格 x, y, z` 或 `落点不是部署格`。
  2026-10-19 实测通过：4 次拖拽 = 1 次落空地（正确拒绝）+ 3 次落格子，服务端 3 个槽位 `ON_FIELD`，
  且 3 个实体坐标与落点**逐一吻合**（`209,-48,201` / `211,-48,202` / `211,-48,201`）。
- **界面长什么样只能靠截图看**：`AutoJS.snapshot()` 只给状态不给图。要真的看到界面，用
  `Java.loadClass('net.minecraft.client.Screenshot').grab(new java.io.File('<游戏目录>'), mc.getMainRenderTarget(), c -> {})`，
  文件落在 `<游戏目录>/screenshots/<时间戳>.png`，再用 `read_image` 打开看。
  **踩过的坑**：①传的目录会被再套一层 `screenshots/`，别传子目录；②**不要靠缩略图判断颜色**——本次我把「深绿底白字」看成「浅底深字」，
  报告了一个不存在的观感缺陷，最后是对截图取像素（`#34643D` / `#FCFCFC`）才纠正过来；要判色就采样像素，别用眼睛。
- **常用断言套路**：`AutoJS.state()/where()/ui()/snapshot()` 看玩家与界面；`setBlock` + `blockInfo` 验方块；`nbt(blockEntity)` 验方块实体；`summon` + `view(角度, 距离, 条数)` 验实体；`findEntities/findBlocks/findItems('<modid>', n)` 查注册表；`read/write` 收发脚本文件；`ServerEvents.tick` 注入计数观察随时间的行为。
- **AutoJS 环境的坑**：
  - `global.` 在 client/server 脚本里被 KubeJS 拒绝（`'global' cannot be assigned to in client or server scripts`）；跨 eval 存状态用**顶层 `var`**。
  - `findEntities/findBlocks/findItems` 返回 Java `String[]`，`JSON.stringify` 只会得到 `[Ljava.lang.String;@…`，要自己 `for` 循环取值。
  - `view()` 只看锥内且距离内，`summon` 完要走过去或把距离放大，否则返回空数组。
  - 玩家移动只能由 `side=client` 的 `AutoJS.move` 驱动（服务端塞速度几乎不动），且要先 `background(true)`；值会保持，记得 `move(0,0,false,false)` 停手。
  - 运行时注册不了物品/方块/实体（注册表启动即冻结）：测新注册内容要重启游戏，能热载的只有脚本（`reload_scripts`）。
- **端点起不来 ≠ 无法验证**：按下面两条路线降级，并在报告里写明是哪一条降级原因。

## 纯逻辑自测（与 AutoJS 无关）

- `/ap selftest` 会跑 `battle.Selftest` 的断言并输出 `n/N passed`（当前 **509/509**，含战斗骨架 13 条、卡组/槽位 27 条、射程格集 7 条、卡组编解码 22 条、费用规则 24 条、关卡 JSON 编解码 20 条、关卡布局（`testLevelLayout`：锚点 / 偏移 / `origin` 与 `replaceLayout` 往返）20 条、结构存取 12 条、Sponge 编解码 11 条、DP 显示口径 6 条、槽位追踪规则 9 条、槽位位置与运行代际 8 条、关卡记录不变量 13 条、roster 17 条、LevelRecord 运行/计数操作 10 条、结构任务操作 2 条、DP/蓝门操作 6 条、暂停原因操作 3 条、状态迁移 1 条、槽位位置操作 3 条、多人暂停规则 2 条、未解析摘要 2 条、PAUSED 归一化 2 条、随机操作序列 12 条、清理/结构任务 43 条（其中 3 条是「僵尸 CLEANING」判定）（**下列分组是举例，不是全量清单；总数以 `n/N` 为准**；`BuildBox`（含相接判定与并集几何）/ `SectionCursor` / `StructureJob` / 收敛式校验，4 组；321 → 351 为历史增量，366 → 372 是「禁止跨距离并集」那 6 条，380 → 386 是波次条目 `count` / `delay` / `interval` / 表级总数各 1 条 + `BuildBox` 的 long 跨度与超界拒绝 2 条，**386 → 390 是「清理成功后清空 buildBox」的 4 条**：`testClearSettlesBuildBox` —— CLEAR 成功 → `null`、成功态「无盒子 + 无在途标记」往返、失败两样都不变、FILL 成功仍收窄）；战斗骨架部分是：伤害口径
  （物理减法 / 法术百分比 / 保底 5% / RES 钳制 / NaN 拦截 / 负 ATK）、圆形阻挡半径（内 / 外 / 含垂直分量）、`canAttack` 两态；
  以及 SpawnQueue、"未结算敌人不得判胜"、可部署区上限、
  标记方块依赖的 LevelDefinition 原子操作，以及网格分区 `CellAllocator`/`CellState`：键编码常量与解码、floordiv 与越界拒绝、
  区块对齐边界、三态解析（越界/空闲/已占用）、reserve 三结果、`restore` 还原与冲突拒绝、`long` 容量、全状态机迁移与零副作用、
  `forceRelease` 出口、`snapshot`、`CellState.forLevelState` 映射、`GridSpec.CONVENTION` 单一真值、
  `GridSpec.derived`（格数量→形状派生）、`LevelNames`（规范化/去重）、构造参数校验，以及 `LevelRecord`：NBT 往返、
  名字校验、缺少 id 的记录必须拒绝（`getUUID(null)` 会 NPE 并被吞）、计数器不落盘、`LevelLoadRules.normalize`
  的"先归一化再推导格状态"与幂等，以及 `LevelCellSync` + `CellAllocator.reassign`：占格/三条迁移**必须保住同一格键**、
  分配器条目丢失后能重新占格并回写记录字段、同步到 FREE 会清空字段、`reassign` 拒绝别人的格/越界/NO_CELL/FREE、
  格阵满时如实返回 false 不抢别人的格；**条目丢失但原格仍空闲时必须回到原格、只有原格被占才允许换格**）。
  AutoJS 侧同样可以跑：抓回显即可断言（见上一节的 `CommandSource` 片段）。

## 无头 / RCON 路线（AutoJS 不可用时）

- **关卡注册表持久化（Step A 起）**：`/ap config|path|region` 写入后 `/stop` 再 `runServer`，`/ap status` 必须完全一致；
  数据文件是 `run/world/data/annihilation_protocol_levels.dat`（旧的 `annihilation_protocol_battle.dat` 不再读取）。
  `/ap grid` 可看"配置格数量 → 派生格阵（有效容量）/ 已用格"。
- **格占用一致性回归（P0-A 的教训）**：`/ap grid` 的 `used` 在 `/ap start` → 胜负 → `/ap reset`（运行中与结束后各一次）之后
  **必须保持不变**；一旦发现 `used` 变小，说明分配器被清空而记录仍声称占格（会导致后续维度拿到同一格键）。
  实测序列：`used 3` 贯穿 `start → Victory → 从 Victory 重开 → 运行中 reset → start → Victory → reset` 全程不变。
- **布局不一致（只读拒绝模式）回归**：把 `GridSpec.CELL_SIZE` 临时改成别的值（如 512）→ 构建 → `runServer`：
  `/ap status|config|tile|region|path` 必须**全部**返回 `msg.annihilation_protocol.error.registry_rejected`；
  `/ap grid` 打印生效格阵 + 拒绝原因；且 `run/world/data/annihilation_protocol_levels.dat` 的 **SHA256 前后完全一致**
  （实测 `181E9D75D6992E13C006A9A47DCF668760329A5FCFCD69FDDB784F7D02C42673`）。改回 256、重建、重启后原配置仍在
  （证明拒绝模式**没有破坏数据**）。**验证完必须把 `CELL_SIZE` 改回去**，否则所有关卡进入只读。
- **格阵参数可观测**：`/ap grid` 打印当前生效的 `cellSize`（固定约定值）、格阵 X×Z 与每维度上限（由 `Config.levelCapacity` 派生，有效容量可能略大于所填值）。
- **端到端（无头）**：`run/eula.txt` + `run/server.properties` 里开 RCON
  （`enable-rcon=true`、`rcon.port=25575`、`rcon.password=...`）后，可用 PowerShell 的 TCP/RCON
  发命令验证：配置 → `/ap start` → `/ap status` / `/data get entity @e[type=annihilation_protocol:...] ...`
  观察移动、阻挡、血量、胜负、重置。RCON 协议：长度(int LE)+id+type+payload+空终止符，type 3=登录、2=命令。
- **标记方块可无头验证**（无需玩家）：`/setblock <x> <y> <z> annihilation_protocol:red_gate|blue_gate|path_point`
  只摆方块，**不写任何配置**（`/ap status` / `/ap path list` 不会因此变化，`/setblock ... air` 也不会反向清除）——
  标记方块退化成纯视觉标记，配置一律走 `/ap config|region|path`。它们仍然会被 `/ap level capture` 收进结构文件、
  被清理逻辑当普通方块清成空气、破坏后掉落自身。
  `deploy_tile` **不写配置**：先 `/ap region fill` 划范围 → `/setblock` 摆方块 → 用 `/ap tile list` / `/ap status` 看扫描结果。
- **RCON 脚本的坑**：一条连接连发多条命令时，服务端一旦卡顿（日志出现 `Can't keep up!`）连接会被中断，
  之后的命令**静默丢失**（本次实测踩到：`/setblock` 没生效但脚本报的是别的错）。
  正确做法是**每条命令单独建连**（登录 → 发一条 → 读到无数据为止 → 关闭）并对失败重试，不要靠固定 timeout 排空。
- **必测的胜负回归用例**：`/ap deck set 0 operator_guard`（IDLE 下）→ `/ap deploy 0 <路径旁>` → `/ap start 3 200` → 首杀后必须仍是
  `Running + Remaining 2`，全部结算后才 `Victory`（这是 P1-1 的复现/回归用例）。
- **关键坑**：无玩家在线时区块不一定 entity-ticking，**实体完全不 tick**（表现为敌人/僵尸原地不动）。
  测试前必须 `/forceload add <from> [to]`，测完 `/forceload remove <from> [to]`——
  **不要用 `/forceload remove all`**，那会清掉用户自己已有的强制加载。
  （AutoJS 路线不受此坑影响：集成服务器里有真实客户端玩家，区块本来就在 tick。）
- **`job_kill` 杀不掉 `runClient` 的 java 进程**：`job_kill` 只杀 bash 包装层，孙子进程 `java` 会**活下来继续占 AutoJS 的 25585 端口**。
  症状极其误导——后续脚本连接成功、执行"正常"，但连的是**旧构建**的客户端：新加的方法报
  `Cannot find function ...`，或者行为对不上刚改的代码（我第一次踩到时以为是热载失败）。
  正确做法：杀之前先查占用，拿到 PID 再 `taskkill`：

  ```
  netstat -ano | grep 25585        # 最后一段是 PID
  taskkill /F /PID <pid>
  ```

  确认端口真的空出来（`netstat` 无输出）再重新起客户端，否则第二轮还是连到旧进程。
  同理，`/health` 探活成功**不代表**那是你刚起的那个客户端。
- **gradle 沙箱坑**：同一个 `.gradle-home` 上"上一个 gradle 进程还没完全退出就启动下一个"会撞
  `java.net.BindException: Address already in use`（`FileLockCommunicator` 的锁端口），表现为构建/runServer 直接失败。
  跑法固定为 `--no-daemon`；连跑多次时**先等上一个 job 状态变成 completed**，必要时先 `--stop`。

## 暂停 / 继续回归（Step P）

- `/ap selftest` 覆盖：`PauseRules` 全矩阵、`LevelLoadRules.normalize`（PAUSED 保留 / RUNNING 归零 / 幂等 / PAUSED+0 血自愈）、
  schema 5 往返（含 `pending/pauseCause/runGate/levelTicks`、`dpShared`/`dpPerPlayer`/`dpPerPlayerMode`/`dpAccruedTicks`
  与波次面 `firedWaves`）、`CellState.forLevelState(PAUSED)==ACTIVE`、`TakeoverRules.reconcile`。
- 主干：新世界（schema 5）→ `/ap start 3 200` → `/ap pause` → 10 秒内 `/ap status` 与敌人坐标完全不变 → `stop` → 起服 →
  `/ap status` 仍是「已暂停（手动）」且 `gateHp/remaining/pending` 一致 → `/ap resume` 走完。
  恢复前后对比 `pending` 与敌人总数，确认**没有重复刷怪**。
- 维度重载：PAUSED 记录经历 `ensureSession` 再入后计数不变（评审 P1-1 的回归）。
- 起局快照：RUNNING 期间 op 把蓝门 `/setblock` 到别处 → 本局仍按 `runGate` 判定到门并结束。
- 暂停期间部署：已冷却完成的干员可部署；敌人不动、打敌人无效、槽位再部署冷却不递减；恢复后首 tick 重建阻挡。
- 手动暂停不被自动恢复：所有人都在场时 `/ap pause` → 等 30 秒仍是暂停，只有 `/ap resume` 能继续。

## 撤退（点在场卡回收）

**能自动化的部分**（AutoJS，客户端侧）：`/ap deploy 0 <路径旁>` 成功后客户端 eval
`ClientDeployRequest.sendRetreat(0)` → 等 1~2 tick → 断言**服务端真值**（撤退结果只回给发起者，客户端不再镜像它，
见上文「回执」那条）：开 `debugLogging` 时看日志 `[AP] 撤退请求 槽位 0 -> SUCCESS`，
并回头读 `ClientBattleState.deckSlots()` 确认该槽位 `kind` 已从 `ON_FIELD` 变成 `COOLDOWN`、
`remainingTicks` 等于 `OperatorDefinition.redeployCooldownTicks`（`operator_guard` 当前 200）。
DP 侧断言 `ClientBattleState.dp()` 在撤退后**涨**了 `cost × 0.5`（近卫 10 → +5，术师 12 → +6），封顶 `Config.dpCap`。

**必须人工的部分**（手势不可合成，原因见 `limitations.md`）：

1. 按 `B` 打开部署界面 → 拖一张就绪卡到地上的 `deploy_tile` 上松手，干员出现。
2. 该卡变**蓝色**（`ON_FIELD`）后，**左键点一下这张卡**。
3. 预期：干员当场消失、卡面变**灰色**（进入再部署冷却并显示倒计时），**不会弹出任何成功提示**——
   这就是设计内的行为（成功靠卡面变灰反馈），不要当成 bug 去补提示。
4. 面板顶部的「部署点数 X.X」应在这次点击后**上涨**（返还 = `cost × 0.5`）。
5. 日志证据链（`run-client/logs/latest.log`）：
   - 客户端 `[AP] 撤退 槽位 N：发送撤退请求`（INFO，**默认级别就可见**）——看到它才说明手势真的被接住了；
   - 服务端 `[AP] 撤退请求 槽位 N -> SUCCESS`（需 `debugLogging=true`）——看到它才说明请求到了服务端并被受理。
   两条缺一条就是断在不同的地儿：缺前者 = 手势/事件没触发，缺后者 = C→S 端点没接住（见 `frameworks.md`「物理端 ≠ 逻辑端」）。

**踩过的坑（务必照抄第一步）**：C→S 端点曾经用 `FMLEnvironment.dist.isClient()` 做守卫，单人下 `dist` 恒为 `CLIENT`，
于是**所有撤退请求在第一行静默返回**——不报错、不打日志、卡面毫无变化。现在 `onRetreatRequest` 用
`sender.asPlayer()` + `player.level() instanceof ServerLevel` 判逻辑端，改这条端点时别把守卫加回去。

## 波次系统回归（触发器口径 / 不早判胜 / 全触发判胜）

- `/ap selftest` 覆盖（`battle/Selftest`）：`WaveRules.isDue` 四条口径的边界（含 `ON_WAVE_CLEARED` 用 `pending` 而非
  `remaining`、`elapsedTicks > 0` 不能省；`ON_GATE_BELOW` 的 3/7 与 42% 这类除不尽的比）、`dueIndexes` 去重与顺序、
  `validate` 的全部问题项、`canAnyWaveStart` 的「整表开不了局」、`toFiredArray` 吃脏数据（越界 / 负数 / 重复 / null）、
  `isVictorious` 在空表上退化成旧口径。
- 建表（关卡必须 IDLE，否则回 `error.config_locked`）：`/ap wave add onstart <defId> 2` → `/ap wave add delay 200 <defId> 2`
  → `/ap wave list` 应看到两行、**序号从 1 开始**（内部 0 基）；再故意写坏一条（如 `/ap wave add onstart <defId> 0`）
  应**整笔拒绝**、回显中文问题、`list` 的条数不变（`add` / `entry` 是全有或全无）。
- 开局：`/ap start`（无参）→ 回显「由波次表驱动（共 N 波）」；此时 `/ap start 3 200` 应被拒绝（`error.start_waves_count_conflict`）。

**两条必须守住的回归用例**（都是被真 bug 逼出来的；改波次判定或胜利条件前先跑这两条）：

1. **不早判胜**：`remaining == 0 && alive == 0` 但**波次尚未全部触发**时，状态必须仍是 `RUNNING`（**不能**是 `VICTORY`）。
2. **全触发 + 全清 → `VICTORY`**：上面那条时间线的最后一帧即此用例；只改胜利条件、不动触发口径时，它会退化成「永远 RUNNING」。

实测序列（逐帧读 `/ap status`，两波：`onstart` + `delay`；括号里是 `remaining` / `alive` / `firedWaves`）：

```text
RUNNING  rem=2 alive=2 fired=[0]      # 第 1 波已触发并刷出
RUNNING  rem=0 alive=0 fired=[0]      # 第 1 波清完、第 2 波还在定时器上 —— 此刻绝不能判胜
RUNNING  rem=2 alive=1 fired=[0,1]    # 第 2 波触发，remaining/pending 在触发时各追加 2
VICTORY  rem=0 alive=0 fired=[0,1]    # 全触发 + 全清 ⇒ 判胜
```

序号口径提醒：`/ap wave list` 的「波次 N」与 `[已触发]` 标签都是 1 基展示，落盘的 `firedWaves` 是 0 基下标——
对不上时先怀疑自己抄错了视角。

## 关卡 JSON 回归（export → 改配置 → import 恢复）

- **纯逻辑部分全在 `/ap selftest`**（`Selftest#testLevelJson`，20 条）：逐字段往返、**往返恒等**
  （`encode → decode → encode` 两次输出逐字符相同，一条顶十条字段级断言）、缺键的两种合法缺省、未知字段（顶层 / 条目内）、
  未知枚举名、坐标长度与类型（`[1,2]` / `[1,2,3.5]`）、`format` 版本、`param` 写在不用 param 的触发器上、
  `WaveRules.validate` 的问题被合并进来、空内容与语法错不抛异常、多处问题一次列全、中文 `name` 不被转义破坏，以及**排版**。
  第 19 / 20 条锁的是排版（不许出现「单独一行的数字」、`spawn` 必须内联一行、`deployRegion` 逐格一行）：
  **谁把编码换回 Gson 的 `setPrettyPrinting`，这两条立刻红**（那种输出每个数字占一行）。
- **游戏内主干**（除 `info` 外都要求关卡 IDLE，非 IDLE 一律回 `error.config_locked`——与 `/ap wave` 同一道闸；`info` 是纯文件读取）：

  1. 配一关（`/ap config setspawn|setgate` + `/ap region fill` + `/ap path add` + `/ap wave add …`）→ `/ap level export test`：
     回显「已导出关卡文件：<绝对路径>」，路径是 `<世界目录>/annihilation_protocol/levels/test/level.json`（**目录化布局**）；
     目录不存在会被建出来（`Files.createDirectories`），文件末尾补一个换行——两者都在 `AnnihilationCommand#levelExport`。
  2. `/ap level list`：回显「关卡目录 %s（N 个）」+ 逐行 `- test（当前关卡）（目录）`、旧布局则标 `（单文件 format 1）`、
     目录里有 `structure.schem` 的再加 `（含结构）`（`AnnihilationCommand#levelList` / `AnnihilationCommand#describeLevelLayout`）。名字比较忽略大小写；
     `levels/` 下的目录只有「里面有 `level.json`」才算关卡（`AnnihilationCommand#levelList`），同名的目录与单文件可以并存且只列一行。
  3. **破坏现场**：`/ap region clear`、`/ap path clear`、`/ap wave clear`、`/ap config setgate ~ ~ ~` 各来一次 → `/ap status` 明显变化。
  4. `/ap level import test`：回显「已导入关卡文件：%s（波次 N 条）」，随后 `/ap status` / `/ap path list` / `/ap region list` /
     `/ap wave list` 全部回到第 1 步的样子。导入同时清空「已触发波次」（`AnnihilationCommand#replaceDefinition`）——
     波次表可能整体换了，旧下标对新表没有意义。`structure` 元数据一起换（`AnnihilationCommand#replaceDefinition`），
     所以「导入别人的关卡」不会留着上一关的尺寸；但 `structure.schem` **不会被搬过来**（缺文件照常导入，见 `limitations.md`）。
  5. **负例（路径穿越）**：`/ap level import ../test`、`/ap level import a/b`、`/ap level import a\b`、`/ap level import ""` 全部回
     `error.level_name_invalid`，**没有任何文件被读或写**（白名单在拼路径之前，`AnnihilationCommand#checkLevelFileName` / `AnnihilationCommand#LEVEL_FILE_NAME`）。
  6. **负例（解码失败）**：手改文件把 `spawn` 键改成 `spon` → 导入回「关卡文件 %s 有 %s 处问题」+ 逐条
     「顶层：未知字段 "spon"（允许：format / name / spawn / gate / deployRegion / path / waves / structure）」，且**一个字都不写**
     （改配置前的现场原样保留）；把 `"format": 3` 改成 `9` → 「文件格式版本 9 不受支持，可能来自更新版本」。
     顺带三条与结构 / 版本相关的负例：把 `structure` 拼成 `structur` → 未知字段；在 `format: 1` 的文件里写 `structure` →
     「structure 只有 format: 3 才支持」（`LevelJson#decode`）；在 `format: 2` 的文件里写 `origin` →
     「origin 只有 format: 3 才支持（…坐标是绝对坐标，origin 会被忽略…）」（`LevelJson#readOrigin`）。
  7. **只警告不拒绝**：把 `gate` 从文件里删掉再导入 → **导入照样成功**，但多一条「已导入，但配置不完整：缺少 …」；
     此时 `/ap start` 才会拒绝。完整性只在一处判（`checkStartable`），导入不重复判。
  8. **`name` 与文件名不一致**：把文件里 `"name"` 改成别的 → 导入成功 + 一条「以文件名为准」的提示，关卡名不变。

**实测结论（交付时实测）**：export 落盘并把目录建了出来（回显的是绝对路径）；改完配置再 import 能完整恢复
（spawn / gate / region / path / waves 逐项与导出前一致）；`import ../x` 被白名单拒绝；目录不存在时 `list` 只报 0 个文件、
**没有**顺手建目录。裸 JVM `Selftest` 509/509 全绿（含上面 20 条与结构存取的两块断言）。

## 关卡结构存取回归（capture / place / info）

**纯逻辑部分在 `/ap selftest`**，两块：`Selftest#testLevelStructure` 锁 `level.json` 的
`structure` 段与三道闸——`format: 3` 往返与排版（压成一行、无结构时不写键）、`format: 1` / `2` 的兼容读取（仍可读、再导出即升级成 3）、
未知字段（拼错的 `structur` 也算）、`format: 3` 的版本闸、段内错误（缺 `size` / 负 `blocks` / 未知子键 /
**`format: 1` 里写了 `structure`**）、`blocks` 可省略（缺省 0）、世界高度闸的上界**排他**（`320..320` 必须拒绝）、
足迹闸的 256 边界（`256×1` / `1×256` 通过、任一水平边 257 拒绝）、体积上限 `256×256×384 = 25,165,824` 恰好不超 / 多一格就超、
大文件阈值严格大于 4 MiB；`Selftest#testSpongeSchematic` 锁 Sponge 编解码——**YZX 下标**（独立按规格算一遍）、
**LEB128 跨字节**（调色板 > 127 项时的第二字节）、`PaletteMax` 与实际项数不符 / 缺 `PaletteMax` / 缺字段 /
varint 截断 / 版本不是 2 全部变成中文问题而不是异常、block entity 往返。
**捕获与摆放本体要真实 `ServerLevel`，裸 JVM 测不了**，只能游戏内实测（下面这一节）。

**游戏内主干**（`capture` / `place` 要 IDLE，`info` 不要求——它是纯文件读取，`AnnihilationCommand#levelInfo`）：

1. **建一个"会露馅"的盒子**：`3×2×5`（三边各不相同，哪两根轴互换都能看出来），里面放金 / 绿宝石 / 铁 / 钻石各一块，
   再塞一个**箱子**（block entity，装 7 颗钻石）；**钻石方块放在 `(232,-47,214)`**——盒子里 x / y / z 三者都最大的那个角，
   专抓 YZX 写反（写反了它会跑到别的角去）。
2. `/ap level capture struct_test <from> <to>`（`from` / `to` 顺序无所谓，代码取最小角）：回显
   「已捕获结构：<绝对路径>（尺寸 3×2×5，非空气方块 N，文件 **283 B**）；元数据已写入 <level.json 路径>」。
3. `/ap level info struct_test`：尺寸 / 体积 / 方块数与上一步一致，并打出 `structure.schem` 的真实大小（`Files.size`，283 B）；
   `/ap level list` 里这一关标「（目录）（含结构）」。
4. **往返用例**：整盒 `/setblock … air` 砸成空气 → `/ap level place struct_test <原点>`：
   **4 个方块与箱子里的 7 颗钻石全部原样复原**（位置逐一吻合，角落那颗钻石还在 `(232,-47,214)`），
   回显「已摆放结构：<schem 路径> → <origin>」+「注意：place 不会清理目标区域，重叠的方块会被覆盖」。
   **block entity 保留、实体不保留**：箱子（连同内容）回来了，盒子里当时若有生物 / 掉落物则不会跟着回来
   ——实体是运行期状态（`setIgnoreEntities(true)`，理由见 `level-config.md`）。
5. **旧格式必须被拒**：把 `structure.schem` 删掉、往同目录放一个旧的 `structure.nbt` → `place` 报
   「旧格式已不再支持（…），请重新 capture 这个关卡的结构」；**`info` 报同一句**（`structure_legacy`），
   而不是「结构文件不存在」——`info` 才是玩家最先查的那条命令。
6. **三道闸的负例**（`AnnihilationCommand#levelCapture`，顺序固定：足迹 → 世界高度 → 体积）——
   被拒时**不落文件、不动元数据**（实测：目录里不会多出 `structure.schem`，`level.json` 也不变）：

| 盒子 | 撞哪道闸 | 为什么被拒 |
|---|---|---|
| `300×2×300` | 1 足迹 | 体积 180,000 远小于上限（25,165,824），却要加载 361 个区块 |
| `300×1×1` | 1 足迹 | 体积只有 300，**体积闸永远拦不住它**，却横跨 19 个区块列 |
| `Y 300..400` | 2 世界高度 | `maxBuildHeight` 是**排他**上界（1.21.1 主世界 320）⇒ `400` 越界 |
| `256×1×1` | 通过 | 三道闸全过（旧格式实测落盘 794 B） |

7. **文件大小的实证（换格式的核心动机）**：

| 盒子 | 位置数 | 旧 `.nbt`（原版格式） | 新 `.schem`（Sponge v2） |
|---|---|---|---|
| `256×1×1` | 256 | **794 B** | — |
| `256×2×256`（6 个方块） | 131,072 | — | **478 B** |
| `300×2×300`（9 个方块） | 180,000 | **523,154 B** | 被足迹闸拒，抓不了 |

  旧格式给**每一个**位置写一条记录（连空气都写），所以 `300×2×300` 里只有 9 个方块也能写出 523 KB；
   Sponge 每格只写一个 varint 索引，`256×2×256` 的位置数是 `256×1×1` 的 **512 倍**，文件却只有 **478 B**——
   **新格式在 512 倍大的盒子上产出的文件反而小 40%**（同一份数据内可比：794 B / 256 位置 vs 478 B / 131,072 位置）。
   超过 4 MiB 仍会多一句提示（措辞已换成 Sponge 口径：「结构文件较大（…）：Sponge 格式已按调色板索引压缩，通常只有盒子确实
   装了东西才会这么大…」），**提示不是拦截**。
8. **两种布局**：把 `levels/struct_test/` 整个删掉、只留旧单文件 `struct_test.json`（`format: 1`）→ `list` 仍列出并标「（单文件 format 1）」，
   `info` 提一句「这是 format 1 的旧版单文件关卡（无结构）」；`place` 会报「结构文件不存在」（单文件布局按定义没有 `structure.schem`）。

**实测结论（换成 Sponge `.schem` 后实测）**：`3×2×5` 那个非对称盒子（含箱子里 7 颗钻石）`capture` → 整盒砸成空气 →
`place` 后**方块与箱子内容全部原样复原**，`structure.schem` 只有 **283 B**，角落方块 `(232,-47,214)` 摆回原位（YZX 没写反）。
`300×2×300` / `300×1×1` / `Y 300..400` 三种盒子全部被拒且**没有留下任何文件**；`256×1×1` 与 `256×2×256` 分别写出
794 B（旧格式）/ 478 B（新格式）；`capture` 与 `info` 都打出了真实文件大小。**block entity 保留、实体不保留**。
裸 JVM `Selftest` 509/509 全绿（含本节三块纯逻辑断言）。

## 关卡清理回归（`/ap level clear`）

**前置（踩过）**：`/fill` 在**未加载区块**上会**静默失败**——回显像是成功了，方块其实一点没变（本轮搭测试盒子时踩到，
一度以为清理逻辑有问题）。搭场景前先把玩家传过去（`/execute in <维度> run tp @s <盒内一点>`）或 `/forceload add <from> <to>`
（测完 `/forceload remove <from> <to>`，**别用 `remove all`**）。

**纯逻辑在 `/ap selftest`**：`testBuildBox`（含端点的几何、对角顺序无关、零 / 负边长拒绝、缺键 / 分量不足 / 零尺寸读成 `null`、
**相接判定**：相交 / 相邻 → `true`、隔 1 格 → `false`、任一 `null` → `false`，以及「相接时并集体积 == 两者之和」与
「相隔 600 格的并集 = 603×16×205 的巨盒」）、
`testSectionCursor`（对齐后的段数、批次连续不重叠、耗尽后返回空批、每 tick 预算 `<= 0` 按 1 处理、世界高度之外的 Y 段被裁掉）、
`testStructureJob`（同一时刻只允许一个任务，`CLEAR` / `FILL` 同一把闸）、`testStructureVerifyRetry`（收敛式校验的状态机，见下面「踩过的点」）、
`testStructureJobFill`（`canEnterFill`：**清理没跑完 / 失败过绝不允许进填充**、origin 解析规则、三段进度互相独立、
填充计数、FILL 的「做完」要三段全过）、`testFillSource`（跳过空气的写入格数、某格的期望状态、盒子尺寸只来自结构文件、坏索引数组当场拒绝）。

**真机部分**（`clear` **刻意不走 IDLE 闸**：它恰恰要在 VICTORY / DEFEAT 下跑；拦它的是 RUNNING / PAUSED 与「已有任务在跑」）：

1. **建两个样本盒子**（尺寸取实测这两组，用来验段数）：`24×16×24` = `(100,64,100)..(123,79,123)` 与
   `32×32×32` = `(100,64,100)..(131,95,131)`；各塞几个方块、一个**箱子**、若干掉落物与一名玩家。
2. **命令与日志顺序**：`/ap level clear <name> <from> <to>`（给了坐标就先把这段范围写进 `LevelRecord.buildBox` **并落盘**，
   再清它——**铁律：先落盘，之后才动方块**）。`run-client/logs/latest.log` 里 `[AP]` 前缀的五条按顺序出现：

   ```
   [AP] 关卡 X 记下清理包围盒 BuildBox[...]（已落盘，之后才会动方块）
   [AP] 关卡 X 开始清理 BuildBox[...]：N 段，每 tick M 段
   [AP] 清理盒子 BuildBox[...]：把 K 名玩家挪出盒外
   [AP] 清理盒子 BuildBox[...]：移除盒内非玩家实体 N 个
   [AP] 关卡 X 清理完成（…已清计划刻（方块刻 + 流体刻）…）：格子已释放
   ```

   中间**按区块段清成空气**那一段没有逐段日志（逐段打就是刷屏），进度看 `/ap level clearstatus <name>`（阶段 + `已处理/总数` 段）。
3. **段数（实测两个样本）**：段 = 16×16×16，段数是**按 16 对齐后与盒子相交的段数**，不是 `ceil(边长/16)` 的乘积
   （`32×32×32` 按后者只有 8 段，实测是 18）：

   | 盒子 | 体积 | 段数 | 分解 |
   |---|---|---|---|
   | `24×16×24`，`(100,64,100)..(123,79,123)` | 9216 | **4** | `2×1×2` |
   | `32×32×32`，`(100,64,100)..(131,95,131)` | 32768 | **18** | `3×2×3`——Y `64..95` 跨两个段（`64..79` / `80..95`），X / Z 也各跨 3 段（`100` 没对齐到 `96`） |

   每 tick 段数由 `Config.structureSectionsPerTick` 控制（默认 **8**）；本轮把它调成 **1** 观察分帧，18 段约 **1.5 秒**。
   整段只有空气的段会被直接跳过，但**进度仍按段计**（跳过的段也算「已处理」）。
4. **方块实体真的被删**：清理后盒内 `getBlockEntity` 为 **`null`**（箱子连同内容一起没了）。**这条必须显式删**——
   服务端 `LevelChunk.setBlockState` 在新状态没有方块实体时**不会**替你删旧的（删方块实体那一步只发生在客户端路径），
   留下的会是「没有方块、却还在 tick 的箱子 / 刷怪笼」。
5. **计划刻真清了**：`LevelTicks.clearArea(BoundingBox)`（javap 证实存在）对方块刻与流体刻**各调一次**，
   完成日志里带「已清计划刻（方块刻 + 流体刻）」。不清的话，上一关留下的 20 tick 红石 / 流体会在清空的空气里继续记账。
6. **玩家与盒子**：玩家被挪到盒顶 **+2** 格并清零速度 / 坠落距离，**实测血量不掉**；但盒子清空后上面没有落点，
   人会**掉回已清空的盒子里**——这是设计取舍，见 `limitations.md`。
7. **负例：清理失败 → 卡在 `CLEANING`**（刻意，不是 bug）：回显「指纹校验未通过」，格子**不释放**，
   此后 `/ap reset` 回 `reset_cleanup_pending`、`/ap start` 回 `cleanup_pending`，唯一出口是修好世界内容后重跑
   `/ap level clear`。**宁可卡住也不静默继承残骸**。
8. **清理写入用 `Block.UPDATE_CLIENTS`**（与原版 `/place structure` 同口径）：不触发邻居 / 形状更新，
   所以盒子里的红石、流体、门在「清完之后邻居没更新」是预期行为，别当成没清干净。

### 踩过的点：跨距离并集 = 铲平两者之间（实测 603×16×205）

- **现象**：`/ap level build overworld 700 64 300`（`overworld` 的旧 `buildBox` 在 `(100,64,100)..(123,79,123)`）把 600 格外的
  一整片世界清空了——日志里记下的清理盒子是 **`603×16×205`**，并且「移除盒内非玩家实体 371 个」：

  ```
  [AP] 记下清理包围盒 BuildBox[100,64,100 .. 702,79,304 (603×16×205)]（旧盒子 ∪ 新盒子 …）
  [AP] 清理盒子 … 移除盒内非玩家实体 371 个
  ```

- **根因**：清理范围取「旧盒子 ∪ 新盒子」这件事，**只在两个盒子相接/相交时**才等于「两个区域」。
  隔 600 格时那个外接并集把两者之间的空白一起框了进来：`100..702` × `64..79` × `100..304` = **1,977,840 格**，
  而两个盒子本身只有 `24×16×24 + 3×16×5 = 9,456` 格（差 209 倍）。清理按盒子走，于是中间的一切被铲平。
- **修法**：新增纯函数 `BuildBox.touchesOrOverlaps`（三轴区间距离都 `<= 0`，**相邻算相接**），
  `BattleSession#beginFill` 在取并集**之前**判一次：不相接就返回 `BuildStart.DISJOINT` ——
  **记录一格不改、世界一格不动、也不构造任何并集任务**；命令层回显 `msg.annihilation_protocol.level.build.disjoint`
  （旧 / 新盒子范围 + 为什么不并 + 先 `/ap level clear <name>`）。
  **刻意不自动「先清旧区再建」**：一条命令串两次不可逆改动，人就看不到中间状态。
- **回归（裸 JVM）**：`testBuildBox` 里 6 条纯逻辑断言——相交 / 相邻 → `true`，隔 1 格 → `false`，任一 `null` → `false`，
  相接时 `union` 的体积恒等于两者之和；最后一条断言「相隔 600 格的并集确实是 603×16×205 的巨盒」——那是写给未来的人看的，
  说明为什么不能无条件并集。

### 踩过的点：`VERIFY` 只查不删 ≈「一次偶然的掉落物 = 这一关永久报废」

- **现象**：清理失败，回显「指纹不通过：盒内仍有 16 个实体，例如 `entity.minecraft.item`」。
- **根因**：`VERIFY` 当初**只检查**实体、不**重新移除**。而清方块要几秒到几十秒，这期间盒内完全可能冒出新的东西
  （怪物窒息 / 日晒死亡掉的物品、方块掉落、玩家丢弃）。失败按设计把格子钉在 `CLEANING`（`/ap reset`、`/ap start` 之后全被拒），
  于是**一次路过的掉落物 = 这一关永久报废**。
- **修法（收敛）**：`VERIFY` 每次进入都先 `movePlayersOut()` + `removeNonPlayerEntities()`、**再**查
  （`StructureTask#advance`）；连续 `StructureJob.VERIFY_ENTITY_ATTEMPTS = 3` 次「删了还在」才判失败
  （`StructureJob.EntityCheck{CLEAN, RETRY, GIVE_UP}`），`verifyPassed()` 同时收紧为还要求 `entityStrikes == 0`。
  方块实体只查一次（它不会凭空出现），实体那一项每 tick 都重查。
- **复测证据（同场景）**：盒内 5 个掉落物 + 1 个箱子 + 1 名玩家——修复前失败、修复后成功；日志里出现**两条**
  「移除盒内非玩家实体 4 个」与「移除盒内非玩家实体 1 个」（**后一条就是 `VERIFY` 里的再删**），随后「关卡 X 清理完成」。

### 踩过的点：清完后流体回灌 ⇒ 指纹「必须全空气」永远不通过（实测 air 2013 / water 163 / lava 2）

- **现象**：`/ap level clear` 清一个跨自然地形的盒子（`400,60,400 .. 655,123,655`）**失败**：

  （下面这段是**当时的日志原话**，引文保持不动；代码里那句现在已改成
  「重启后只会重新入队清理（填充要重新 build）」）

  ```
  [AP] 关卡 overworld 清理失败，格子不释放、世界保持半完成状态，重启后会重新入队：
       指纹不通过：位置 (400, 60, 400) 仍是 Block{minecraft:water}[level=8]
  ```

  失败后 `structureDirty` 恒为 `true`，`/ap start` 与 `/ap reset` 此后**永久被拒**——这一关报废。
- **实测抽样**（盒内每 16 格取一点）：**air 2013 / water 163 / lava 2**。不是零星残留，是**整片流体回灌**：
  盒子清成空气之后，相邻的水 / 岩浆会立刻流回来（盒子里本来就有水，或者盒子与水域相邻）。
  → **任何建在海平面以下的关卡，清理永远不可能成功**。
- **根因**：`CLEAR` 的指纹要求「盒内每个位置都是空气」，而流体是引擎灌回来的、不由清理控制；
  同一处判据在 `VERIFY_FILL` 的「结构为空气 → 必须空气」分支上还会把一次**成功的填充**判成失败。
- **修法**：新增唯一判据 `StructureTask.isClearedEnough(BlockState)`
  （`state.isAir() || !state.getFluidState().isEmpty()`），CLEAR 指纹与 `VERIFY_FILL` 的空气分支都改用它；
  **结构为非空气的格位仍严格相等**（那是内容，不是残留）。刻意不写成「等于 `Blocks.WATER`」：
  岩浆与含水方块（`waterlogged=true`）同样是流体，靠 `getFluidState()` 一次覆盖。
- **没补断言的原因**：这条判据读 `BlockState` / `FluidState`，裸 JVM 里构造它得先把方块注册表 bootstrap 起来，
  与其余 386 条「纯函数 / 纯数据」断言的运行前提不同；判据又落在 `runtime`，`battle/Selftest` 按分层红线不能反向依赖它。
  能判死这条的只有游戏内实测（就是上面那份抽样），所以这里写踩点而不是断言。
- **复测方式**：在 `structureDirty` 仍为 `true` 的世界里重跑 `/ap level clear`，应当**成功**并让 `/ap start` 恢复可用；
  盒内仍可能看到水 / 岩浆——那是回灌，不是残留。

## 关卡填充回归（`/ap level build`，先清后填）

**纯逻辑已覆盖**（见上）：`testStructureJobFill` 钉死「清理失败绝不进填充」与 `origin` 解析，`testFillSource` 钉死跳过空气 / 期望状态 / 盒子尺寸只来自结构文件。
**下面六条只能真机验**（都要真的改世界，先在副本世界跑）：

| # | 用例 | 期望 |
|---|---|---|
| 1 | `capture` 一个 3×2×5 的小结构（**含一个装了东西的箱子**）→ `build <name>` | 盒子清空后逐格与 `structure.schem` 一致；`buildstatus` 走完 `清理 → 填充 → 填充校验` 并显示「已写 N 格 / 跳过空气 M 格」；**箱子里的东西还在** |
| 2 | 同一条 `build` 再来一次 | 结果相同、**无叠加残块**；日志里清理段与填充段各出现一次 |
| 3 | 换一个**更小**的结构 `build` | 新盒子内的旧方块消失；**旧结构留在新盒子之外的部分仍在**（盒子按结构文件尺寸定，见 `limitations.md`；要连旧范围清就先 `clear`） |
| 4 | 玩家站在盒子里执行 `build` | 被挪到盒顶 +2 格、不受伤；填充期间走回盒子也会被再次挪出 |
| 5 | 制造一次清理失败（例如盒内留一个删不掉的实体）后再 `build` | 任务在 `CLEAR_BLOCKS` 之后直接 `FAILED`，**绝不进入 `FILL_BLOCKS`**（日志与 `buildstatus` 都能看出来）；格子保持 `CLEANING` |
| 6 | **搬迁回归**：同一关卡先在原点 A `build` 一次，再 `build` 到**另一个原点** B（两盒不相接时先 `/ap level clear <name>`） | `/ap path list` 的点数**等于结构文件里的 `path_point` 方块数**，**不是两次之和**（旧 bug 实测：旧 5 个与新 4 个并存成 9 个）；`/ap region list` 只剩 B 处那一份，且 B 处**放得下干员**（旧可部署区残留会让 `DeployService` 的 `regionContains` 判定把新格子拒掉，表现为一格都放不下） |

## 结束态格子 × 重启回归（「打完一局重启后还能继续」）

**这条防的是**：赢/输一局 → 清理完成 → 重启 → 该关被恢复成「CLEANING 但既无任务也无盒子」，
`/ap start` 与 `/ap reset` 双双报 `cleanup_pending`，主循环直接断开。

1. 战斗维度摆一个能打的关卡（红门 / 蓝门 / 可部署区 + `capture` + `build`）。
2. `/ap start`；**把玩家 `tp` 进战斗维度**——没人时游戏会自动暂停（`/ap status` 会显示 `已暂停`、`暂停原因 自动`），
   不进去这一局永远打不完。打到出胜负。
3. 等清理跑完，确认记录：`state=VICTORY|DEFEAT`、`structureDirty=false`、`buildBox=null`、**`cell=NO_CELL(-1)`**、
   `allocatedCellState=null`。
4. **完全退出客户端再重进**（不是重进世界），重新加载该维度。
5. 期望日志两条（顺序固定）：
   - `[AP] 关卡 X 的清理早已完成（structureDirty=false），格子 N 却仍停在 CLEANING：会话建立时释放`
   - `[AP] 关卡 X 清理完成（清理早已完成（structureDirty=false），释放僵尸 CLEANING 占格），格子 N 已释放`
6. 期望记录回到 `cell=NO_CELL`，且 `/ap reset` 回 **`关卡已重置`**（不是 `cleanup_pending`）。

**为什么第 3 步和第 5 步都要看**：只清格键挡不住重启——`normalizeForNewSession` 在 `!cells.isAssigned` 时会按
`cellState()`（结束态恒为 `CLEANING`）把格子重新占回去。所以僵尸 CLEANING **重新出现是预期现象**，
关键在它必须被 `releaseStaleCleaningCell()` 收掉。日志里不该出现「指纹校验通过」字样——那一刻没跑过校验。
## 权威数据 P0/P1/P2 回归（runGeneration / roster / 不变量）

> 2026-11-13 实测（P2：schema 13 roster + 技能面 + Deck 选择）。战斗维度用最小配置（`spawn 0 1 0` / `gate 8 1 0` /
> `region fill 0 1 0 12 1 4`），测试走 AutoJS 服务端 `eval_js`。**`AutoJS.level()` 是主世界**，
> 取当前维度会话必须用 `AutoJS.player().serverLevel()`，否则会读到 overworld 的 IDLE 记录。
> 当前记录用 `LevelRegistry.byDimension(battle.dimension)` 读，会话用 `SessionManager.ensureSession(battle)`。

| # | 场景 | 操作 | 预期 / 实测 |
|---|---|---|---|
| 1 | 开局换代 | `/ap start 2 1` | gen+1，RUNNING；roster=2 / enemyRoster=2 / remaining=2 / pending=0 / alive=2；issues 空 |
| 2 | RUNNING 旧代 | 手工 `EnemyEntity`：`levelId`=本关、gen=当前-1，再 `addFreshEntity` | `isRemoved()=true`；alive / tracked / roster 不变 |
| 3 | RUNNING 同代但无主 | 同上，gen=当前，但**不登记 roster** | 加入即 `discard`（P2 的关键变化；不再由 100 tick 窗口收编）；alive / roster 不变 |
| 4 | IDLE | `/ap reset` 后加入 gen=当前 | 加入即 `discard`；alive / tracked / roster=0 |
| 5 | IDLE 操作门 | `/ap deploy debug ...` | `无法部署：本局已结束`（INVALID_STATE） |
| 6 | PAUSED 旧代/同代有主 | `/ap pause` 后分别加入 gen-1 / gen+roster 条目 | 旧代丢弃；有主同代接受且 `isPaused()=true` |
| 7 | PAUSED 会话重建 | `SessionManager.unload` → `ensureSession` | 状态 / gen / roster / remaining / pending / alive 原样；issues 空 |
| 8 | RUNNING 会话重建（模拟崩溃） | 同上（不先 pause） | RUNNING→IDLE，roster / alive / tracked 0，issues 空 |
| 9 | VICTORY → 新局 | 真实槽位部署 → 强制胜利 → `/ap start` | gen+1；旧干员 operatorCount=0；槽位 0 回「就绪」；roster 清空；issues 空 |
| 10 | 槽位部署不进 roster | `DeployService.deploy(p, battle, deployTilePos, 0)` | `SUCCESS`；槽位 ON_FIELD；roster 不增加；opCount=1 |
| 11 | op 后门进 roster | `DeployService.deployByOperatorId(battle, pos, "operator_caster")` | `SUCCESS`；roster +1（kind=OPERATOR）；enemyRoster 不变；issues 空 |
| 12 | 丢失结算 | PAUSED 下 `discard()` 一个 roster 敌人 → `unload/ensureSession` | 该 roster 条目被摘除，`remaining--`，alive 同步；issues 空 |
| 13 | PAUSED 硬杀恢复 | `/ap pause` → `Runtime.halt(0)` → 重启 → 载入同世界 | 记录仍是 PAUSED；roster / remaining / pending 来自磁盘；实体块若丢，`reconcileRoster` 按丢失结算后仍自洽；issues 空 |
| 14 | 诊断 | `/ap debug verify` | 摘要行 + 「不变量检查通过」 |
| 15 | 故意坏计数 | 手工把 `remaining` 调到小于 `pending + enemyRosterCount` | `/ap debug verify` 报 INV-1；不自动修 |

- 第 2/3/6 条注入必须**在 `addFreshEntity` 之前**写 `levelId` / `runGeneration`；P2 起加入事件会先查
  `LevelRecord#ownsEntity`，所以第 3 条同代无主实体在加入瞬间就丢，**不会**被 100 tick 扫描收编。
- 第 9 条用 `BattleSession#onEnemyKilled` 强制结算最后一只敌人（测试脚本），随后直接 `/ap start`
  走 VICTORY→RUNNING；它验证的是 `beginRun` 的 `discardOwnEntities + clearAllSlotStates + clearRoster`。
- 第 13 条实测的是“暂停 flush 已落盘、实体块未落盘”的崩溃方向：载入后 P2 会用 roster 的 `lastKnownPos`
  把已经丢失的敌人结算掉；这不是“恢复出原样”，而是**恢复到自洽状态**。
- **未覆盖**：多参与者 / 中途加入（需要第二个客户端）；同维度多关卡隔离；区块被删除/重生后的 roster 策略。
- **旧档说明**：schema 13 起 `schema != 13` 的记录整体进 `unparsed`（原样回写、不可用），
  旧 schema 12 世界需重建配置。P1 之前 `beginRunGeneration` 零调用，旧档 `runGeneration == 0`、
  实体缺键也读 0——**不需要**“把无键实体补写成当前代际”的迁移；一旦开过新局（gen >= 1），
  无键/旧代实体一律按旧代丢弃。

## P3 计数/运行 API 回归

> 2026-11-13 实测。P3 起步：`LevelRecord` 的运行/计数操作收口，runtime 不再直接写 setAlive/setRemaining/setPending。

| # | 场景 | 操作 | 预期 / 实测 |
|---|---|---|---|
| 1 | 开局 | `/ap reset` → `/ap start 2 1` | RUNNING；remaining=2 / pending=0 / alive=2 / roster=2；issues 空 |
| 2 | 击杀结算 | 服务端 `session.onEnemyKilled(loadedEnemies.get(0))` | remaining=1 / alive=1 / roster=1；issues 空 |
| 3 | 重置 | `/ap reset` | IDLE；remaining/pending/alive 全 0；roster=0 |
| 4 | 游戏内自测 | `/ap selftest` | 游戏内实测 **507/507**（2026-11-13，含 12 组随机序列、结构/DP/暂停/状态/槽位/多人规则）；之后新增 2 条未解析摘要断言，裸 JVM **509/509**；`/ap debug verify` 回「不变量检查通过」 |

- 纯逻辑侧：`Selftest#testLevelRunOps` 覆盖 startRun / resetRun / queueEnemies / recordSpawnedEnemy /
  recordSpawnFailed / settleEnemy / damageGate / tickLevelClock，以及 resetAlive + markEnemyLoaded 的载入重算（10 条）。
- 这套 API 的 setter 收口：`setAlive` / `setRemaining` / `setPending` 已是包内可见；runtime 直接写计数会编译失败。
- 随机序列：`Selftest#testLevelRandomSequences` 12 组固定种子 × 60 步，每步查 INV-1..12 与 NBT 往返；当前全绿。
- 结构任务：`beginStructureTask` 同时写 buildBox + structureDirty=true；`finishStructureTask` 同时写盒子收尾 + false；纯逻辑 2 条断言覆盖，runtime 不再直接调 setter。
- **结构任务实机**（2026-11-13）：`/ap level clear annihilation_protocol_battle 100 1 100 102 3 102` → 命令返回后
  `buildBox=100,1,100..102,3,102`、`structureDirty=true`、`structureTask=running`；约 2.5s 后
  `buildBox=null`、`structureDirty=false`、`structureTask=null`，状态仍 IDLE。
- **DP 实机**（2026-11-13）：`/ap start 2 100` 后 shared=10、accrued=0；约 1.2s 后 shared≈11.25、accrued=25；
  `/ap pause` 后再等 1.2s，shared/accrued 不变；`/ap reset` 后 shared=10、accrued=0、mode 仍 false。
- 暂停原因：`markPause` / `clearPause` / `startRun` 清原因，纯逻辑 3 条断言；runtime 不再直接调 `setPauseCause`。
- 状态迁移：生产路径只经 `LevelRegistry.applyState` → `record.transitionTo`；`setState` 已包内可见，纯逻辑 1 条断言。
- **状态迁移实机**（2026-11-13）：`/ap reset` → IDLE；`/ap start 2 100` → RUNNING；`/ap pause` → PAUSED；
  `/ap resume` → RUNNING；`/ap reset` → IDLE；`registry.invariantIssues()` 为空。
- 多人暂停规则：3 人名单缺 1 人时 AUTO 暂停，3 人全到齐才 AUTO 恢复；`allPresent` 三人全到齐 true、缺一人 false；纯逻辑 2 条断言。真实双客户端基础回归见本文「真实双客户端 / 专用服回归」。
- **debug registry 实机**（2026-11-13）：`/ap debug registry` 回显 4 个关卡（overworld / the_nether / the_end /
  battle）、0 条未解析、4 格已占、模式“正常”；每条记录带维度/状态/id；有未解析记录时会额外逐条打印
  `#序号 名字 (schema N)` 摘要；`/ap debug verify` 仍通过。
- **debug verify 全量诊断**（2026-11-13）：`/ap debug verify` 现在同时检查当前会话与注册表里其他记录，
  并报告 `unparsedCount`；实测 `unparsed=0`、其他记录 issues 空，命令回显“不变量检查通过”。
- **reset 换代 + 扫尾实机**（2026-11-13）：`start 2 100`（gen 7）→ `reset`（gen 8、实体 0、IDLE）→
  等 1.5s 仍 0 → 立刻 `start 2 100`（gen 9、RUNNING）→ 1.8s 后新实体 1 个（未被扫尾误删）→ `reset`（gen 10、实体 0），
  `registry.invariantIssues()` 全程为空。
- **多关卡实体过滤**（2026-11-13）：`/ap start 2 100` 生成敌人后 `/ap reset` → 战斗维度本模组实体回到 0；
  `latest.log` 无“保留 … 同维度其他关卡”、无落盘不变量错误。当前一维度一关卡布局下过滤恒 false，行为与旧版一致；
  “同维度已知记录保留”的正向路径要等多关卡会话路由后才有可构造场景。
- **落盘全量检查实机**（2026-11-13）：`/ap reset` → `/ap start 2 100` → `/ap pause` → `/ap resume` → `/ap reset`；
  每次 `LevelRegistry.flush()` 后 `registry.invariantIssues()` 为空，`run-client/logs/latest.log` 无
  `落盘时不变量检查失败`。

## 配置编辑门控（D3）

> 2026-11-13 实测（IDLE / RUNNING；PAUSED 由同一 `state == IDLE` 判定覆盖，未单独跑写命令）。目标：所有**写配置**的命令仅 IDLE 可执行；只读的 list/status/grid 不受门控。

| # | 场景 | 操作 | 预期 / 实测 |
|---|---|---|---|
| 1 | IDLE 可写 | `/ap config setspawn 1 1 0` → 再设回 0 | 成功，记录里的 spawn 随之变化 |
| 2 | RUNNING 拒绝 | `/ap start 2 1` 后执行 `/ap config setspawn 3 1 0` | `无法修改关卡配置：关卡必须处于空闲状态（当前：作战中）`；spawn 不变 |
| 3 | 其余写命令 | RUNNING 下 `/ap config setgate`、`/ap region add|fill`、`/ap path add|clear` | 全部回 `error.config_locked`；gate / region / path 均不变 |
| 4 | 只读放行 | RUNNING 下 `/ap region list`、`/ap path list`、`/ap tile list` | 正常输出 |
| 5 | PAUSED 同样拒绝 | `/ap pause` 后执行任一写命令 | 同 `config_locked`（同一 `state == IDLE` 判定；本轮未单独实机） |

- 门控统一走 `AnnihilationCommand#checkConfigEditable`（`state == IDLE`），与 `/ap wave *` / `/ap level *` / `/ap deck set|clear` 共用 `error.config_locked`。
- `/ap config`、`/ap region`、`/ap path` 的只读子命令**没有**状态门控；`/ap status` / `/ap grid` 也照常可读。
- 这条落实 D3：作战中不再可能改出生点、路径或可部署区；`runGate` 仍是蓝门快照兜底。

## 战斗维度回归（`annihilation_protocol:battle`）

**前置两条，不做的话下面全部无效**：

1. **用新建世界测**。改过维度数据包后，本轮之前创建的世界会**加载失败并静默退回标题画面**——`latest.log` / `debug.log` 无异常、
   `crash-reports/` 为空、客户端也不退出，走到 `Loaded 1399 advancements` 之后就没了。见 `limitations.md`。
2. **改过 `height` / `layers` 就先删 region**：停服 → 删 `<世界>/dimensions/annihilation_protocol/battle/` → 重进。
   已生成的区块**永远不会重算**，不删就是把老地形当成「改了没生效」。

命令行一律显式带上 `in`（`/execute in` 只换维度、不改坐标数值，所以「在哪个维度查」必须自己写清楚）：

```
/execute in annihilation_protocol:battle run tp @s 0 1 0
```

| # | 用例 | 做法 | 期望（本轮实测） |
|---|---|---|---|
| 1 | 维度已注册 | AutoJS 读 `server.getAllLevels()` 的维度 id 列表 | `minecraft:overworld` / `the_nether` / `the_end` + **`annihilation_protocol:battle`** 四个都在；启动日志里没有 `Unknown dimension`、没有数据包加载错误 |
| 2 | 原点地形 | `/execute in annihilation_protocol:battle if block 0 0 0 minecraft:bedrock if block 0 100 0 minecraft:air run say ok`；再单独查 `y=1`（若回读是 `cave_air` 就按实际值改这一处，判据是「非固体方块」） | `(0,0,0)` **基岩**、`(0,1,0)` **空气**、`(0,100,0)` **空气** |
| 3 | 远坐标也铺满地板 | 同上，位置换成 `(37,0,53)` 与 `(-41,0,-77)`，各自的 `y=1` 也查一遍 | 三点 `y=0` 都是**基岩**、`y=1` 都是**空气**——地板铺满整个维度，不是只有原点附近 |
| 4 | 世界高度边界 | 查 `(0,255,0)` 与 `(0,256,0)`；再用 AutoJS 读该 `ServerLevel` 的 `getMinBuildHeight()` / `getMaxBuildHeight()` | `(0,255,0)` 空气、`(0,256,0)` 是 **`void_air`**（越界，正确）；`min_y = 0`、`maxBuild = 256`（排他）⇒ **可建造 `0..255`** |
| 5 | 不刷怪 | 传过去挂机一段游戏时间（跨过昼夜周期），然后 `/execute in annihilation_protocol:battle run kill @e[type=!player]`；再用 AutoJS 直接数该维度内的实体 | **0 个实体**。`/kill` 命中空集（回「找不到实体」）**不是错误**——那是选择器作用在空集上的标准行为，别当 bug 修 |
| 6 | 传送往返无摔伤 | 记下 `hp` → `/execute in annihilation_protocol:battle run tp @s 0 1 0` → 读 `onGround` / `hp` → 传回主世界 | 落点 `onGround = true`、`hp` 不变（`20`，**无摔伤**）；传回主世界后位置正确。**落点必须写 `y=1`**，往高写会掉到基岩上摔血 |
| 7 | 旧世界 vs 新世界（负例） | 拿本轮之前创建的世界启动一次；再拿新建世界启动一次 | 旧世界**加载失败**、静默退回标题画面、日志无异常、无 crash report；**新世界正常进入**。这一条就是「必须用新世界」的证据 |

**实测结论（2026-10-19）**：上表 7 条全部通过——四个维度都在已加载列表里；`(0,0,0)` / `(37,0,53)` / `(-41,0,-77)` 三点基岩、
各自 `y=1` 是空气、`(0,100,0)` 是空气；`y=255` 空气 / `y=256` 是 `void_air`；维度内实体 **0 个**；传送往返 `hp=20`、`onGround=true`；
旧世界静默失败、新建世界正常。**没有建立基线的是「区块生成开销」**（原验证清单第 6 条）：本轮**没有记录耗时数字**，
要拿它做性能判断就自己跑一次并把数字补进本节，不要引用印象。

**仍必须人来判断**：进维度后的观感（`the_void` 的天空与雾效）、「白天天黑不黑」这类画面结论。

## 战斗 HUD 回归（`client/HudLayer`）

HUD 是**画在帧上的**，没有公开读接口（画进 `GuiGraphics` 就丢，`AutoJS.snapshot()` 只给状态不给图），
所以「画没画、长得对不对」只能**人看**；但它读的那几个字段全都可以在客户端侧断言，
两条一起用才不会把「数据没到」误判成「画错了」（HUD 现在是 LDLib2 的 `ModularHudLayer`，
UI 树每帧 tick，读的仍是这同一组 getter）：

```js
// 客户端侧：HUD 读的就是这些 getter
[ClientBattleState.received(), ClientBattleState.state(), ClientBattleState.gateHp(), ClientBattleState.gateMaxHp(),
 ClientBattleState.remaining(), ClientBattleState.alive(), ClientBattleState.wavesFired(), ClientBattleState.wavesTotal(),
 ClientBattleState.dpSynced(), ClientBattleState.dp()]
```

想留下证据就截图：`Screenshot.grab(<游戏目录>, mc.getMainRenderTarget(), c -> {})` + `read_image`
（套路与两个坑见上文「界面长什么样只能靠截图看」）。**血条颜色、面板边界这类结论要采样像素**，别靠缩略图下判断。

**前置**：进战斗维度（`/execute in annihilation_protocol:battle run tp @s 0 1 0`，落点 `y=1`），
再按 `level-config.md` 配好红门 / 蓝门 / 可部署区 / 波次表——HUD 只反映关卡，配置不全时画出来的就是半张表。

### 五条实测用例（人工看画面 + 客户端读数，前四条本轮全部通过，第 5 条由门 1 的维度匹配改动带入）

| # | 用例 | 做法 | 期望（本轮实测） |
|---|---|---|---|
| 1 | 进世界（IDLE） | 进战斗维度，什么都不起 | 左上角出现**面板 + 一行**「状态：空闲」；**血条 / 波次 / 剩余 / 场上 / DP 行都不出现**（`state == IDLE` 只画状态一行） |
| 2 | 开战后展开 | 摆红门 + 蓝门 → `/ap region fill` → `/ap wave add onstart enemy_crawler 3` → `/ap start` | 面板展开为「状态：作战中 / 蓝门 3/3 + **蓝色血条** / 波次 1/1 / 剩余敌人 3 / 场上敌人 3 / 部署点数 21.6」；敌人出场后 **「剩余」与「场上」分别变化**，DP 随时间增长（一位小数、向下取整） |
| 3 | `/ap pause` 冻结 | 作战中执行 `/ap pause` | 状态行变「已暂停」，**其余数字冻结**（实测 `remaining = 3` / `alive = 3` 保持不变）；`/ap resume` 后继续走 |
| 4 | 开着界面整块让出 | 作战中按 `ESC` 打开 `PauseScreen` | HUD **整块消失**（`mc.screen != null` 分支生效）；关掉界面立刻回来 |
| 5 | **换维度 / 换存档立刻不画上一局** | ①在战斗维度开一局（HUD 有数）→ 原版 `/execute in minecraft:overworld run tp @s 0 100 0` 换到主世界；②回到战斗维度（同一会话仍在）→ 再退出到标题画面重进其它存档 | ①主世界**立刻一行都不画**：门 1 是 `ClientBattleState.isForCurrentDimension()`（快照自带维度 id，与 `mc.level.dimension()` 比对），换维度后那份快照不属于当前维度——客户端读数应为 `received() == true` 但 `isForCurrentDimension() == false`（**这正是门 1 与 `received()` 的分工，别只看 received**）；②回到有会话的战斗维度后 HUD **自己回来**（服务端下一次广播补上，不需要重连）；③换存档后仍然不画（`ClientSessionEvents` 在 `LoggingOut`/`LoggingIn` 调 `reset()`，`received()` 回到 false） |

### 显示规则（行为契约，改 `HudLayer` 之前先对一遍）

| 情况 | 行为 |
|---|---|
| 没收到过快照（`received()` false） | **完全不画**（否则画出来是假的 0/0） |
| **快照不属于当前维度**（门 1：`isForCurrentDimension()` false） | **完全不画**——换维度 / 换存档后上一局的快照仍在镜像里，服务端没会话时一个包都不推，纠正不回来 |
| 开着任何界面（`mc.screen != null`） | **不画**（部署界面自己有读数，两层叠着会互相压字） |
| `mc.level == null`（主菜单） | 不画（`ClientBattleState` 是 static，断线后残留上一局的值） |
| F1（`options.hideGui`）或 F3 调试叠层 | 不画（F3 就画在左上角同一矩形） |
| `state == IDLE` | **只画状态一行**，不画 0/0 血条 |
| `gateMaxHp <= 0` | 不画血条 |
| 波次表为空（`wavesTotal == 0`） | 不画「波次」行 |
| DP 未同步（`dpSynced()` false） | 不画 DP（`dp()` 是 -1 哨兵，不是余额） |
| 已触发数 > 表大小（表被编辑过） | 按表大小收口，不显示 4/3 |

### 位置与避让

屏幕**左上角**、边距 6px、半透明黑底面板；行高 10px；蓝门血条宽 80px、高 3px。
（迁到 LDLib2 后这些是「视觉等价」而非像素级一致：字体度量由 `ModularUI` 决定，位置 / 行序 / 信息密度不变。）
左上角唯一的原版占用者是 **F3 调试叠层**，因此 F3 打开时整块让出——其余原版 HUD 都不在左上角：
聊天（左下）、快捷栏（底部中央）、状态效果（右上）、Boss 血条与 `/title`（顶部中央）、记分板（右侧）。

### 「剩余敌人」与「场上敌人」为什么分两行（别合并）

- **「剩余敌人」= `remaining`**：本局**尚未结算**的敌人总数（含还在生成队列里、还没出场的）。
- **「场上敌人」= `alive`**：此刻**在场**的实体数。

HUD **故意分两行**：合并成一个数会把「**还在生成队列里**」的敌人说成「**已经没了**」——带间隔的生成队列里
`remaining` 不动而 `alive` 还在涨，玩家该看到「剩余 5 / 场上 2」，而不是一个含混的 3 或 5。
这条与 `AGENTS.md` 的计数语义同源（`pending` 是队列剩余、不许用 `remaining - alive` 反推），
理由见 `architecture.md`「计数语义」。

### 一条工程事实：7 个参数的 `@RPCPacket` 实测可用

`battle_snapshot` 从 5 个标量扩到 **7 个**（多了 `wavesFired` / `wavesTotal`），**只扩既有端点、未新增端点**
（端点总数仍是 8）。真机验证：`ClientBattleState.received()` 为 `true`，七个字段全部正确到达客户端。
LDLib2 对参数个数**没有文档化的上限**，这次是**经验证据**——将来再扩字段，先确认端点仍能注册、参数仍能落地，别默认它一定行。

## 普攻 B（单体 + 溅射）实测（2026-11-14）

环境：专用服 + AutoJS，无客户端。战斗维度没有玩家时区块默认未加载；必须先
`/execute in annihilation_protocol:battle run forceload add 0 0 31 31`，否则
`/ap start` 的敌人不会生成，关卡会直接判 VICTORY（测试环境坑，不是代码 bug）。

步骤：

1. 战斗维度 `ap reset`，配置 spawn/gate/region/path；
2. `setblock 0 1 1 annihilation_protocol:deploy_tile`；
3. `ap start 2 1`；
4. `ap deploy debug operator_splash_caster 0 1 1`（或 `operator_caster` 做单体对照）；
5. 等攻击间隔（术师 50 tick）后读 `loadedEnemies()` 的血量。

实测：

- **单体 `operator_caster`**：两只敌人中只有一只掉血，观测值 `240/800`；另一只 `800/800`。
  240 = 800 − 2 × 280（ARTS 400 × (1 − RES 0.3)），说明单体路径、ARTS/RES、冷却都正常。
- **溅射 `operator_splash_caster`**：两只都在主目标 3×3 内时均掉血，观测值 `240/800` 与 `520/800`；
  差值来自命中时机/移动，不是单体透传。
- **远敌反例（已补测）**：三只敌人，暂停后把两只放在 `(0,1,0)`、一只放在 `(20,1,0)`，
  术师放在 `(4,1,1)`，恢复后近处两只均为 `240/800`，远处一只保持 `800/800`。
  证明 3×3 溅射不会误伤远处目标。
- 纯逻辑 `/ap selftest` **523/523**（509 + 14 条普攻管线测试）。

## 链术实测（2026-11-14）

环境：专用服 + AutoJS，无客户端。无玩家时先用 AutoJS 强制加载区块：

    battle.setChunkForced(0, 0, true);
    battle.setChunkForced(1, 0, true);

步骤：

1. 战斗维度配置 spawn (0,1,0)、gate (100,1,0)、path 0..100、region；
2. `ap start 4 1`；
3. 暂停后把四只敌人放到 (0,1,0)、(2,1,0)、(4,1,0)、(10,1,0)；
4. `ap deploy debug operator_chain_caster 0 1 1`；
5. 恢复，等一次攻击后读血量。

实测：

- 前三只均为 `520/800`（各吃 1 跳 280 伤害）；
- 第四只 `800/800`（半径 2 之外，未被链到）；
- 关卡保持 `RUNNING`，四只敌人均在追踪中；
- 纯逻辑 `/ap selftest` **551/551**（509 + 14 普攻 + 9 链术 + 14 攻击修正 + 5 ALL_BLOCKED）。
- AttackModifier 契约本轮只做纯逻辑：SINGLE/RING_3X3 扩展为 3×3/5×5、CHAIN 参数保持、
  RangeBonusModifier(0) 不改变范围；**没有实机施加临时 modifier**。

## ALL_BLOCKED 实测（2026-11-14）

环境：专用服 + AutoJS；脚本先强制加载区块。

步骤：

1. 配置 spawn (0,1,0)、gate (100,1,0)、path 0..100、region；
2. `setblock 2 1 0 annihilation_protocol:deploy_tile`；
3. `ap start 3 1`；
4. `ap deploy debug operator_all_blocked 2 1 0`（阻挡容量 3）；
5. 约 0.5s 后读 `loadedEnemies()` 与 `blockedEnemies()`。

实测：

- 三只敌人全部 `blocked=true`，位置都在 x=1；
- 三只血量均为 `360/800`（各吃 2 刀 220 物理伤害：250 − 30）；
- 术师/近卫的 `ALL_BLOCKED` 一次攻击覆盖全部阻挡目标；
- 纯逻辑 `/ap selftest` **551/551**。

> 注意：这是“贴脸阻挡”场景；敌人是否被阻挡由 BlockingSystem 决定，
> ALL_BLOCKED 只负责一次攻击所有 `getBlocker()==operator` 的存活敌人。

## 技能系统基础实测（2026-11-15）

环境：专用服 + AutoJS；脚本先 setChunkForced。

步骤：

1. 配置 spawn/gate/path/region，setblock 部署块；
2. `ap start 1 1`，`ap deploy debug operator_guard 0 1 1`；
3. 等一 tick，确保 operator 已进入 loadedOperators；
4. `ap debug skill cast operator_guard debug_range_up`；
5. `ap pause`；
6. 停止服务端（`stop`）再启动；
7. `ap debug skill status` 读持久状态；
8. `ap resume`，等 40 tick 到 cooldown，再等 60 tick 清除。

实测：

- cast 返回 `accepted 1, rejected 0`；
- 暂停后记录为 `debug_range_up activeUntil=695`，levelTicks=655（剩 40）；
- 重启后仍是 PAUSED，status 输出 active 剩余 40 tick；干员未加载也能看到持久状态；
- resume 后到期转为 cooldown，levelTicks 708 时 `active=0 cd=755`；
- cooldown 结束后 skillStates 清空；
- 纯逻辑 `/ap selftest` **579/579**。

### 范围 +1 自动回归

脚本：[scripts/skill-range-regression.mjs](../scripts/skill-range-regression.mjs)（Node + 已启动的专用服 AutoJS）。

    node scripts/skill-range-regression.mjs

脚本场景：

- operator_guard 在 (0,1,1)，敌人在基础 SINGLE 范围外、+1 后 3×3 内的 (1.5,1,0.5)；
- 无技能等待 300ms，断言敌人 HP 仍 800；
- `debug_range_up` cast 后轮询，断言 HP 下降、operator 有 1 个 modifier、skill active。

实测：

    beforeHp=800, afterHp=580, operatorMods=1, skillActiveUntil=50, levelTicks=11

注意：

- **部署后同一 tick 立即 cast 会找不到 loadedOperators**；必须先等一 tick；
- 脚本会改 run-server 的 annihilation_protocol:battle 关卡状态，只用于测试世界。

## 多技能选择（方案 B）实测（2026-11-15）

目标：验证玩家+槽位选择、IDLE 锁定、start 预检、PAUSED 会话重建。

### 服务端 API（假玩家）

- 给假玩家建 Deck，槽 0 = operator_guard；
- selectionView 初始 selected 为空；
- selectSkill(debug_range_up) -> SUCCESS；
- selectionView 的 selected 变为 debug_range_up；
- selectSkill(not_a_skill) -> UNKNOWN_SKILL，选择不变；
- start 前 selectedSkillAt 为空（没有本局快照）；selectionView 读取到 debug_range_up。

### 真实玩家命令

- /ap deck set 0 operator_guard；
- /ap skill select 0 debug_range_up -> SUCCESS；
- /ap skill list 显示当前选择和候选；
- /ap start 1 1 -> RUNNING，selectedSkillAt = debug_range_up；
- RUNNING 下再 /ap skill select 0 debug_range_big，Deck 仍是 debug_range_up（锁定）；
- /ap reset 后 /ap skill clear 0 -> SUCCESS，Deck 选择为空；
- 再 /ap start 1 1 -> 被预检拒绝，state 仍 IDLE，skillSelectionIssues=1；
- 预检只校验当前在战斗维度内的玩家（presentPlayerIds），非战斗维度参与者不阻塞 start。

### PAUSED 会话重建

- 选择 debug_range_up，start，pause；
- SessionManager.unload + ensureSession；
- 状态仍 PAUSED，selectedSkillAt 仍 debug_range_up，Deck 选择仍在。

### 客户端网络 / UI

- 客户端发 SKILL_SELECT_REQUEST（slot 0 → debug_range_big）；
- 服务端 Deck.skillIdAt(0) 变为 debug_range_big；
- 客户端 ClientBattleState.deckSlots 第 0 槽 skillId 同步为 debug_range_big（镜像已是服务端有效选择）；
- 部署界面能打开（DeckScreen 构造/设置成功，未做鼠标点测）。

### 冷启动与正式施放

- 关闭并重新打开集成客户端/世界后，Deck 槽 0 仍是 debug_range_big，selectionView 仍显示；
- /ap start 1 1 -> RUNNING，selectedSkillAt = debug_range_big；
- 槽位部署 operator_guard -> selectedSkillId = debug_range_big；
- castSelectedSkill -> true，skillStates 写入 debug_range_big；
- /ap skill clear 0 -> Deck 清空；随后 /ap skill select 0 debug_range_up 可恢复。

### 未覆盖

- 真实双客户端各选不同技能；
- 最小 UI 右键循环技能的鼠标点测。

## 真实双客户端 / 专用服回归（2026-11-14）

环境：专用服 runServer（run-server/ 可写目录，AutoJS 只在服务端启用）+ 两个独立客户端
（run-client/ = Dev，run-client2/ = Dev2；客户端不带 AutoJS，避免与 25585 端口冲突），
两边都走 --quickPlayMultiplayer localhost:25565 自动进服。客户端直接 Java 启动，因为 Gradle
runClient 在专用服运行时会去删被锁的 out/moddev/artifacts；客户端 mod 以
run-client*/mods/annihilation_protocol.jar + GeckoLib/LDLib 依赖 jar 加入 classpath。

| 用例 | 做法 | 实测结果 |
|---|---|---|
| 双人开局 | 两人都在战斗维度，/ap start 4 100 | RUNNING、participants=2、remaining=4 |
| 一人换维度 | Dev2 传到主世界，等 1.5s | PAUSED、pauseCause=AUTO、participants 仍 2 |
| 一人回维度 | Dev2 传回战斗维度，等 1.5s | RUNNING、pauseCause=NONE |
| 真实掉线 | 单人开局 /ap start 1 12000 后杀掉 Dev 客户端 | 服务端 players=0，PAUSED / AUTO，participants=1，remaining=1 |
| 中途加入 | 单人 RUNNING/PAUSED 后 Dev2 进服 | participants 仍为 1；isPermitted(Dev2)=false；/ap resume 可正常恢复 |
| 重连恢复 | 单人 /ap start 1 12000，杀 Dev 客户端 → PAUSED/AUTO；立即重连 | RUNNING、pauseCause=NONE、participants=1、remaining=1、alive=1 |

**本轮发现并修**：重连恢复时 `refreshLoadedEntities` 会在实体随区块重新加载之前，
把“区块已加载但实体暂时不可见”判成丢失，`remaining--` 后直接 VICTORY。现在
`resume` / `onLoaded` 后给 `lostGraceTicks = 200` 的宽限窗口，期间 `refreshLoadedEntities`
与 `reconcileRoster` 都不结算丢失；实测长路径（301 格）下断线 → PAUSED/AUTO → 重连 → RUNNING，
remaining/alive 都保持 1。

本轮还修了语言文件在新增 registry 文案时漏的一个逗号：客户端/专用服会报
MalformedJsonException: Unterminated object ... mode.normal，已用 JSON.parse 校验两份 lang。

## 仍必须人来判断

- GeckoLib 模型/动画/贴图**看起来对不对**、UI 排版观感、action bar 文本的视觉呈现（客户端没有公开读接口）。
- 多人画面可见性（基础多人逻辑已回归；仍需两个人看实际画面）。
- 「物品右键 → RPC 部署」这条链路已可用客户端侧 `ClientDeployRequest.send` 覆盖发包，但**手感与交互提示对不对**仍要人点一次。