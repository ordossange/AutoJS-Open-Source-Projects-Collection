# AGENTS.md — 湮灭协议（Annihilation Protocol）

NeoForge 1.21.1 类《明日方舟》塔防 Mod。

**本文件只放硬性约束**（必须遵守的规则）。项目状态、背景说明、结构讲解、操作手册见 `docs/`，索引在文末。

## 注意事项

- 1.不同的功能模块必须解耦，尽量避免相互依赖
- 2.创建功能模块前先检查项目中是否已有相应功能
- 3.编写完代码先拉起子代理审查一次，确认无问题后再继续任务
- 4.当前未发布正式版本，不考虑对旧版本存档的兼容问题
- 5.可用Java路径：G:\dev\Annihilation Protocol\tool\zulu-21\bin\javaw.exe
- 6.gradle路径：G:\dev\Annihilation Protocol\tool\.gradle
- 7.**参考代码只读、禁止复制**：`Temp/参考代码/` 下是第三方模组源码（L2Hostility / L2Complements / L2Library，均为 **LGPL-2.1**，且带各自作者版权）。只允许**阅读以理解思路**；**不得**把其中的代码、资源文件、配置结构、类名方法名成段搬进本项目——所有落地的实现必须独立编写。需要说明「参照了哪个模组的哪个机制」时，在注释里写机制名即可，不要贴对方代码。

## 分层与依赖红线

1. `battle` 不依赖任何其他自有包（除 MC 类）：规则/判定放这里，便于 `/ap selftest` 覆盖。
   - **唯一例外，只此一例：Gson**。`battle/LevelJson` import 了 `com.google.gson`：红线 1 禁的是 `battle` 依赖**其他自有包**，
     而 Gson 是 **Minecraft 自带的第三方库**，不引入任何自有包耦合；手写 JSON 解析器（转义 / 数字 / 嵌套）是更糟的选择。
     放 `battle` 的第二个理由是可测性——编解码是纯逻辑，放这里才能被**裸 JVM** 的 `/ap selftest` 覆盖（`Selftest#testLevelJson`，20 条）。
     **自有包依赖仍为零**：`grep -rn 'import org.lingZero' src/main/java/org/lingZero/battle/` 至今无输出，红线没松。
     这张例外券只发给 Gson，别顺手再往 `battle` 里引第二个库；真要引，先改红线，而不是默认它已经松了。
2. `runtime` 禁止 import LDLib2 或 GeckoLib；它对外的出口只有 `SnapshotSink`（由 `network.NetworkBridge` 注入）与 `SessionEvents`。
3. `network` 是唯一同时接触 `runtime` 与 `client` 的包；客户端的一切行为只从 `ClientBattleState` 读取，客户端发请求的唯一出口是 `client/ClientDeployRequest`（`network` 包不放客户端类）。
   - **`client/` 里 import `entity` 是允许的、且必须允许**：`client/render/*Renderer` 要拿到实体类型才能注册渲染器。
     红线禁的是**读战斗状态**（那必须走 `ClientBattleState`），不是禁渲染器认识实体类。
     真正该保持零命中的是 `grep -rn 'import org.lingZero.runtime' src/main/java/org/lingZero/client/` —— 这条至今无输出。
4. `entity` 不反向依赖 `runtime`：路径/终点由会话通过 `EnemyEntity#configure(path, gatePos)` 单向注入，阻挡关系由 `BlockingSystem` 调用实体 setter 建立。
5. 客户端代码只允许出现在 `client` 包，且必须带 `@OnlyIn(Dist.CLIENT)` + `FMLEnvironment.dist.isClient()` 守卫（专用服务器不得加载客户端类）。
6. 关卡配置的唯一权威是 `LevelDefinition`（SavedData）的逻辑坐标，写入入口**只有命令**（`/ap config|setgate` 一族、`/ap level import`、以及 `/ap level build` 填充成功那一刻的整份布局重建）。标记方块（`registry/ModBlocks` 的 `red_gate` / `blue_gate` / `path_point`，普通 `Block`）是**纯视觉标记**：放下与破坏都**不写配置**、不参与任何战斗判定（方块无法知道自己属于哪一关，留着这个副作用在并行多关卡时必然写错关卡）；`deploy_tile` 同样不写配置，只被 `runtime` 单向查询。

## 不可动摇的语义

- **计数语义**：`LevelRecord.remaining` 是「本局尚未结算的敌人总数」——`start()` 预置整局总数，`queueSpawn()` 追加时同步增加，`spawnEnemy()` 只增 `alive` 并减 `pending`。**不得**改成「生成时才累加 remaining」（带间隔的生成队列会中途判胜）。
  `pending` 只是生成队列剩余数（暂停快照），**不得**用它判胜负；**唯一计数等式是** `remaining == pending + enemyRosterCount`（schema 11 起，roster 里的敌人才是"已生成未结算"的身份清单）。`alive` 只是"已加载且仍在追踪"的子集，**不得**用 `remaining - alive` 反推 `pending`，也不得用 `pending + alive` 重算 `remaining`（区块未加载会算丢/算重）。
  **计数只能走记录操作 API**：`startRun` / `resetRun` / `queueEnemies` / `recordSpawnedEnemy` / `recordSpawnFailed` / `settleEnemy` / `markEnemyLoaded` / `resetAlive`；`setAlive` / `setRemaining` / `setPending` 已收成**包内可见**，runtime 不得直接写。
- **波次**：波次表是**关卡配置**，存在 `LevelDefinition.waves`（NBT 增量键 `waves`，缺键 → 空表；空表**不影响** `isConfigured()`）；「这一局触发过哪几波」是**本局进度**，存在 `LevelRecord.firedWaves`（0 基下标列表，随 schema 5 落盘）。触发器口径的唯一权威是 `WaveRules.isDue`：`ON_LEVEL_START` = `elapsedTicks == 0`、`AFTER_DELAY` = `elapsedTicks >= param`、`ON_WAVE_CLEARED` = `alive == 0 && pending == 0 && elapsedTicks > 0`、`ON_GATE_BELOW` = `gateMaxHp > 0 && gateHp * 100 <= param * gateMaxHp`（**乘法**，整数除法会丢精度）。
  **`ON_WAVE_CLEARED` 必须判 `pending`，不得判 `remaining`**：波次改成「触发时追加」之后，`remaining` 在两波之间本来就归零，拿它判清波**恒假** → 清波波次永不触发 → 而胜利又要求所有波次都已触发 → 整关永远判不了胜（只能 `/ap reset`）。旧口径拿 `remaining` 判清波，那是 `start()` 预置整局总数的计数模型留下的遗迹，**已作废**。
  **胜利条件**：`remaining == 0 && alive == 0 && 蓝门存活 && （波次表为空 或 所有波次都已触发）`，纯函数唯一出口是 `WaveRules.isVictorious`。**不得**简化回「只看 `remaining == 0`」——第 1 波打完、第 2 波还挂在定时器上时 `remaining` 同样是 0，去掉「所有波次都已触发」会当场误判胜利。
- **持久化边界**：`LevelRecord` 持久化 id / name / 维度 / 格键 / definition（含原点锚点 `origin`：配置点相对它存偏移，绝对坐标 = origin + 偏移；含可选 `structure` 元数据：盒子尺寸 + 非空气方块数）/ state / gateMaxHp / gateHp / remaining / pending / interval / participants / pauseCause / levelTicks / runGate，以及世界面 `buildBox`（可选：这一关占用的世界包围盒 `origin` + `size`，**清理范围与崩溃恢复的唯一依据**，任何方块写入之前必须先落盘）与 `structureDirty`（**结构任务在途标记**：入队时置 `true` 并落盘、任务成功时置 `false` 并落盘、失败保持 `true`；它是「清理/填充已完成」的唯一持久化表示，重启恢复与开局/重置门禁都只认它；**两者只能经 `beginStructureTask` / `finishStructureTask` 同处写**，`setBuildBox` / `setStructureDirty` 已收成包内可见）、卡组面 `decks` / `slots` / `skillIds`（schema 13：与 defIds 等长的技能选择表；换 defId 清空该槽） / `deckSizeOverride` / `deckSharing` / `maxConcurrentOverride`、费用面 `dpShared` / `dpPerPlayer` / `dpPerPlayerMode` / `dpAccruedTicks`、波次面 `firedWaves`（已触发的波次下标，int 列表）、追踪面 `slotPositions`（槽位干员的**最后观察到的**位置，`UUID → BlockPos`；它不是权威位置，唯一用途是让「区块没加载」与「实体真的没了」可区分）与 `runGeneration`（运行代际，long；开新一局时 +1，**reset 也 +1** 让未加载旧实体失去所有权；接管只认同代实体）、roster `entities`（本局应存在的**敌人 + 无槽位干员**身份清单：uuid / kind / defId / generation / lastKnownPos；上限 4096，写入先拒绝，载入坏项或超限整条记录进 `unparsed`，**绝不截断**）、技能面 `skillStates`（schema 12：每干员 active/cooldown 截止 tick；坏项丢弃而非整条 unparsed）与 Deck `skills`（schema 13：玩家+槽位选择；只存 id，合法性由 SkillSelectionRules/start 校验）（+ `schema`，当前 `CURRENT_SCHEMA = 13`）；`alive` **不落盘**（真值是接管到的实体数，载入时从 0 累加）。修改关卡状态结构时必须同步更新 `LevelRecord` 的 NBT 读写与 `LevelDefinition`，并递增 `LevelRecord.CURRENT_SCHEMA`。schema 升级按 v1→v2 先例**不作兼容读取**：`schema != CURRENT_SCHEMA` 的记录整体进 `unparsed`（原样回写、不可用）。
- **状态变更**：关卡状态只能走 `LevelRegistry.applyState`（它内部调 `record.transitionTo`，同时推进 `CellAllocator`），不得直接改 `LevelRecord.state`（`setState` 已包内可见）；但计数与起局快照的归一化**只能**走 `LevelLoadRules.normalize` 单一入口（载入与会话建立共用）。暂停真值只在 `LevelRecord.state`，实体的 `paused` 只是运行期投影，不落盘。暂停原因只能走 `markPause` / `clearPause`，`setPauseCause` 已包内可见。
- **卡组与槽位**：`ON_FIELD` 槽位里的实体 UUID 是「这个干员属于哪个槽位」的权威，`levelId` 只管「属于哪个关卡」，两道都要过。槽位置 `ON_FIELD` 与 `trackOperator` **必须同处写入**——战斗侧的阻挡候选取自 `loadedOperators()`，两者漂移会出现「不属于任何槽位的干员仍在战斗」。**槽位干员不进 roster**（否则两份真值）；无槽位干员（op 后门）进 roster，`kind=operator`，不占槽。唯一归属判定是 `LevelRecord.ownsEntity(uuid)` = roster ∪ ON_FIELD 槽位；对账器只认这个允许清单。槽位冷却只在 `advancesClock()`（即 RUNNING）推进，且时长在**离场那一刻**从该槽位干员的定义读出（改卡组不影响已在转的冷却）。槽位位置探针只走 `observeSlotPosition` / `forgetSlotPosition` / `clearSlotPositions`；`setSlotPosition` / `clearSlotPosition` 已包内可见。
- **费用（DP）**：DP 只在 `advancesClock()`（即 RUNNING）推进——暂停、关服都不回 DP，与 `levelTicks` / 槽位冷却同口径。
  **扣费必须在实体创建成功之后**（先 `canAfford` 再建实体再扣，建失败不动 DP）；`INSUFFICIENT_DP` 的判定位置固定在
  `DEPLOY_LIMIT` 之后、实体创建之前，前面任何一步失败都不该扣钱；op 后门 `deployByOperatorId` **不判不扣**。
  `resetDp` 只有三处调用：`start()` / `reset()` / 载入时作废（RUNNING→IDLE），**PAUSED 一律不得重置**（暂停只是停机，恢复后接着花同一笔钱）。
  **DP 写入口**：`initializeDp` / `resetDp` / `writeDpBalance` / `accrueDp`；`setDpShared` / `setDpBalance` / `setDpPerPlayerMode` / `setDpAccruedTicks` 已收成包内可见。蓝门走 `initializeGate` / `damageGate`，`setGateHp` / `setGateMaxHp` 已包内可见。

## 框架红线

- **GeckoLib**：动画名固定 `idle`/`move`/`attack`，控制器名固定 `main`；渲染器直接 `new GeoEntityRenderer<>(ctx, ENTITY_TYPE.get())`，**不要**写自定义 `GeoModel`；资产路径由实体注册名推导，替换占位资产必须同名同路径。
- **LDLib2 端点**：只能用 `@RPCPacket("id")` 标注**静态方法**；RPC 参数不支持 Collection / Map / 数组（会抛 `Accessor for type ... is not a ManagedAccessor`），要传列表就用字符串编码或分多次发送；**不要**用 `@DescSynced`/`@Persisted`/`@RPCMethod`（关卡状态走 SavedData + RPC 广播，改这个架构前先讨论）。
- **前置动作**：写任何 LDLib2 代码（UI / 节点图 / Sync 注解 / Configurable / 编辑器）前，必须先加载 `/lowdragmc-reference` skill，不允许在未加载的情况下生成 LDLib2 代码。

## 编码约定

- 标识符英文、注释中文；用户可见文本全部用 `Component.translatable` + `assets/annihilation_protocol/lang/{en_us,zh_cn}.json`。
  - **豁免（只此一处）**：`battle` 层的 `issues` / 校验文本（`WaveRules.validate` 约 30 处、`LevelJson` 约 30 处）
    **硬编码中文**、经 `Component.literal` 直出，不走 lang。理由：这些文本的读者是**摆关卡的作者**
    （`/ap wave add`、`/ap level import` 的回显），是配置诊断而不是界面文案，不是玩家可见的反馈；
    把 60 条机械搬进 lang 只会让"改一句校验文案"变成改三处。
  - **豁免不许扩大**：玩家可见的反馈与 UI 文案（HUD、部署界面、动作栏提示、命令的常规成功回显）仍然**必须**走
    `Component.translatable` + 两份 lang；`battle` 之外的任何文本也不在豁免内。英文客户端会看到中文校验文本，
    这是已知限制（见 `docs/limitations.md`）。
- 数值调整位置：玩法参数 → `Config`（如 `blockRadius`、`blockCheckIntervalTicks`、`dpInitial` / `dpRegenPerTick` / `dpCap` / `dpRefundRatio`——注意 `dpRegenPerTick` 是**每 tick**，`0.05` 才是「1 点 / 秒」）；单位数值 → `entity/Definitions`（血量 / 攻击 / 防御 / 法抗 / 攻击间隔 / 阻挡占用 / 再部署冷却 / 部署费用 `cost`）。**单位血量受 `Attributes.MAX_HEALTH` 上限 1024 约束，且无法绕过**：`RangedAttribute.maxValue` 是 private final 无 setter、`AttributeInstance.getValue()` 每次出口都过 `sanitizeValue` 钳制、`LivingEntity.getMaxHealth()` 是 **`public final`**（连重写 getter 也堵死）、`setHealth()` 自身也会 clamp。超过会被**静默**钳制、不报错。另注：`generic.armor` 上限只有 **30**——这也是「防御用自算 DEF 而不是原版护甲」的又一个理由。
- `Config` 只监听 `ModConfigEvent.Loading`/`Reloading`（不要退回基类 `ModConfigEvent`，它含 Unloading，`get()` 会抛异常）。
- `build.gradle` 里已加 `options.encoding = 'UTF-8'`：**不要删掉**，否则 Windows 默认 GBK 会乱码。
- `BattleSession.onLoaded()` 必须保持「重启后 RUNNING→IDLE；**PAUSED 保留**」，并按实体 `levelId` + `runGeneration` + `ownsEntity` 接管属于本关卡、本局的敌人与干员：**旧代 / 无主 / 非活跃状态加入的实体直接丢弃**；200 tick 窗口只负责同代有主晚加载实体的追踪，窗口结束后仍做收敛扫描。槽位干员由 ON_FIELD 槽位拥有，无槽位干员由 roster 拥有；roster 成员所在区块已加载但实体查不到时按丢失结算（`remaining--`）。resume / onLoaded 后有 **200 tick lostGraceTicks**：期间 `refreshLoadedEntities` 与 `reconcileRoster` 都不得把“区块已加载但实体暂时不见”结算成丢失，否则重连会把还在重新加载的敌人误判为丢失并直接 VICTORY。
- `SessionManager.ensureSession()` 视为有副作用（首次调用载入持久化数据并执行 `onLoaded()`），只读命令也会触发它。
- 实体接管的归属过滤：`takeOverEntities` / `discardOwnEntities` 只能处理**本关**或 **levelId 未知/无主**的实体；同维度其他**已注册**关卡的实体必须跳过（不接管、不删除）。多关卡真正支持前，会话路由与 buildBox 作用域仍缺。
- reset / 非活跃载入后有 **20 tick 清场扫尾**（`postResetSweepTicks`）：只在非活跃状态逐 tick `discardOwnEntities`，`start` 立即清零，避免误删新一局实体；用于兜住 reset 同一 tick 才加载出来的残留。
- `LevelRegistry.flush()` 前会对**全部记录**跑 `LevelInvariants`；发现问题只打 ERROR、不阻断落盘，也不自动修计数。
- `/ap debug verify` 必须同时报告当前会话、注册表其他记录的不变量与 `unparsedCount`；`unparsed > 0` 时返回失败，不能装作通过。
  `/ap debug registry` 是只读诊断：列出注册表规模、未解析条数、已占格、拒绝模式、每条记录与未解析摘要；不得触发会话建立或改数据。

## 交付约束

- 可以自行实测游戏内容：需要验证时由自己后台 `runClient` 拉起客户端，再用 AutoJS（MCP 端点）在 client / server 两端跑脚本自测（建世界、摆方块、召唤实体、执行 `/ap` 命令并读回显、`/ap selftest`），不要把验证默认推给用户。
- 回退条件：只有「AutoJS 不可用」（`run/mods` 缺 AutoJS、端点探不通、两端都未注册）或「需要人工判断画面/手感」时，才给出具体测试清单请用户手测；报告里要写明触发的是哪一条。
- 测试启动脚本：`tool/run-client.bat`（在工作区内拉起客户端；配套的 `tool/run-client.init.gradle` 不要删）。

## 文档索引

| 文档 | 内容 |
|---|---|
| `docs/README.md` | 项目状态、规划文档位置、本文档索引 |
| `docs/architecture.md` | 包级结构、分层不变量、数据流、计数语义、关卡数据与持久化、会话生命周期 |
| `docs/level-authority.md` | 关卡权威数据架构（P0/P1/P2 核心 + P3 起步）：权威矩阵、roster/代际、不变量、对账规则、变更 API、迁移计划 |
| `docs/combat-system-design.md` | 攻击系统扩展研究稿：现有边界、术师/元素/特种覆盖矩阵与迁移顺序 |
| `docs/combat-basic-attack-report.md` | 普攻 B 方案实施报告：单体 + 溅射、扩散术师首例、测试计划 |
| `docs/combat-next-steps.md` | 攻击系统后续路线确认：链术、Ability/Modifier 契约、停止点 |
| `docs/ability-system-design.md` | 技能系统最小方案：SkillSpec/SkillRuntime、调试命令、暂停/重置/重连语义 |
| `docs/multi-skill-selection-design.md` | 多技能选择方案 B（核心已实现）：按玩家+槽位选择、Deck 选择持久化、schema 13、IDLE 选择/RUNNING 锁定、命令与最小 UI |
| `docs/run-lifecycle-design.md` | 关卡生命周期设计稿：控制器方块、临时大厅/Ready、传送、前置/后置剧情占位、延迟清理、结算/伤害贡献；单关卡垂直切片 |
| `docs/frameworks.md` | GeckoLib 资产/动画、LDLib2 网络层、UI 落地指引、skill 说明 |
| `docs/level-config.md` | `/ap` 命令树、标记方块、**战斗维度**（`annihilation_protocol:battle`）、关卡 JSON 与结构存取（`/ap level`，`format: 3`（坐标相对 `origin`）；三道闸与文件大小）、部署规则（区域 ∩ 标记方块） |
| `docs/build-and-run.md` | Java 21 环境、gradle 命令、沙箱降级方案、UTF-8 源码编码 |
| `docs/testing.md` | AutoJS 实测套路、无头 / RCON 验证、forceload 与胜负回归用例、**战斗维度回归**（必须新世界）、**战斗 HUD 回归**（5 条 + 显示规则表） |
| `docs/limitations.md` | 尚未实现 / 已知限制 / 旧存档迁移 |
