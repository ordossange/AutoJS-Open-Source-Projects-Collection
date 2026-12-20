# 架构与分层

> 由 `AGENTS.md` 分离出来的说明性文档；硬性约束只写在 `AGENTS.md`，本文件解释"为什么这么分层"。

## 包级结构（改动前先看这里）

```
org.lingZero
├─ AnnihilationProtocolMod   @Mod 入口：注册表 + Config + NetworkBridge.init()
├─ Config                    COMMON 配置（gateMaxHp/defaultEnemyCount/spawnIntervalTicks/blockCheckIntervalTicks/
│                             blockRadius/levelCapacity/...；原 maxOperators 与 deployCooldownTicks **已删除**）
├─ battle/    纯领域层：LevelState、LevelDefinition(红门/蓝门/路径点/可部署区 + NBT)、BattleRules、SpawnQueue、
│             DeployResult、SlotState（槽位状态 READY / ON_FIELD / COOLDOWN，不可变 record）、
│             卡组：Deck（定长槽位 = 有序 defId + 每槽 SlotState）、DeckRules（部署校验/冷却推进/循环选择/重置，只依赖 JDK）、
│             关卡数据：LevelJson（JSON 编解码，`format: 3`（坐标是相对 `origin` 的偏移），唯一使用 Gson 的 battle 类）、LevelLayout（偏移形态 + 锚点，`rebasedOn` 只换锚点）、StructureMeta（盒子尺寸 + 非空气方块数 + 足迹/高度/体积/大文件阈值纯函数）、
│             CellState + CellAllocator + GridSpec（网格分区：格子状态机 + 分配表/三态解析/还原入口）、
│             LevelRecord（关卡实例数据 + NBT；格内局部坐标，格子状态由 CellAllocator 独占）、LevelEntityRef（roster 条目：uuid / kind / defId / generation / lastKnownPos）、
             LevelInvariants（只读不变量检查，供 /ap debug verify 与 Selftest）、LevelNames（关卡名规范化/去重）、
│             战斗骨架：DamageKind（PHYSICAL / ARTS / TRUE）、DamageRules（`ATK−DEF` / `ATK×(1−RES)` / 保底 5%）、
│             AttackRange（相对格偏移集合，目前只有 SINGLE / MELEE_PLUS）、TargetingRules（`blockedBySelf || inRange`）、
│             BlockingRules（三维中心距 `dx²+dy²+dz² <= r²`，半径由调用方传入、**不读 Config**）、Selftest。
│             只依赖 net.minecraft.*，禁止依赖 runtime/network/entity/渲染
├─ runtime/   服务端权威运行时：BattleSession(状态机/计数/驱动生成队列，持有 LevelRecord)、SessionManager(按维度持有会话)、
│             **LevelRegistry**(overworld 全局 SavedData：关卡数据的唯一权威，含格阵分配表与 layoutVersion 校验)、
│             LevelGrids(格阵取值：单格固定 + 格数量来自配置)、BlockingSystem、CombatSystem、DeployService、
│             Snapshot/SnapshotSink/SnapshotBroadcaster、SessionEvents(事件入口)、
│             LevelStructures（结构存取：`StructureTemplate` 的捕获/摆放 + 足迹与高度闸；battle 不碰世界，所以它只能在这里）
├─ entity/    EnemyEntity、OperatorEntity（Mob + GeckoLib GeoEntity）、Definitions/EnemyDefinition/OperatorDefinition
├─ network/   APChannels、APPackets(LDLib2 @RPCPacket 端点)、NetworkBridge —— 唯一的网络桥
├─ client/    ClientBattleState(客户端只读缓存+action bar 反馈)、ClientDeployRequest(C2S 部署请求)、
│             ClientSetup(渲染器注册)、render/*
├─ registry/  ModEntities / ModBlocks（标记方块 `red_gate` / `blue_gate` / `path_point` 与可部署位
│             `deploy_tile` 都是**普通 Block**：纯视觉标记、不写配置、无碰撞箱、无方块实体）/
│             ModItems / ModCreativeTabs / ModRegistries
├─ item/      OperatorDeployerItem（右键发 C2S 部署请求，不在客户端生成实体）
└─ command/   AnnihilationCommand（/ap 命令树，别名 /annihilation）
```

## 分层不变量（新增功能必须遵守）

1. `battle` 不依赖任何其他自有包（除 MC 类）；规则/判定放这里，便于 `/ap selftest` 覆盖。
2. `runtime` **禁止 import LDLib2 或 GeckoLib**（攻击/动画演出由实体自己的 `afterAttack()` 触发）。它对外的出口只有两个接口：
   - `SnapshotSink`（由 `network.NetworkBridge` 注入 `APPackets` 实现）负责把快照广播出去，
     四个方法：`broadcast(level, snapshot)`（按维度广播）/ `sendTo(player, snapshot)` / `sendDeckState(player, encoded)`
     （per-player 的整卡组镜像）/ `sendDp(player, balance)`（per-player 的 DP 余额）；
   - `SessionEvents` 监听游戏事件驱动 tick。
3. `network` 是唯一同时接触 `runtime` 与 `client` 的包；客户端的任何行为都从 `ClientBattleState` 读取。
4. `entity` 不反向依赖 `runtime`：路径/终点由会话通过 `EnemyEntity#configure(path, gatePos)` 单向注入；
   阻挡关系由 `BlockingSystem` 调用实体的 setter 建立，实体自身不知道会话存在。
   允许的单向边是 **`entity → battle`**（`Definitions` / `EnemyDefinition` / `OperatorDefinition` 引用
   `battle.DamageKind` 与 `battle.AttackRange`）；反向的 `battle → entity` 仍然禁止，`entity` 也不许 import
   `runtime`/`network`/`client`。
5. 客户端代码只允许出现在 `client` 包，并加 `@OnlyIn(Dist.CLIENT)` + `FMLEnvironment.dist.isClient()` 守卫，
   保证专用服务器不加载客户端类（已验证 `runServer` 可正常启动）。
6. 关卡配置**只有命令一个写入入口**（`/ap config|region|path`，外加 `/ap level import` 的整体替换与
   `/ap level build` 成功那一刻的整份布局重建），唯一权威始终是 `LevelDefinition`（SavedData）。
   标记方块（`registry.ModBlocks` 里的 `red_gate` / `blue_gate` / `path_point`，普通 `Block`）是**纯视觉标记**：
   **放下与破坏都不碰配置**，也不参与任何战斗判定——方块无法知道自己属于哪一关，留着"放下即写配置"的副作用
   在并行多关卡时必然写错关卡，还会让"世界里有没有摆方块"与"配置是什么"两条路径互相污染。
   它们仍然能被 `/ap level capture` 收进结构文件、被清理逻辑当成普通方块清成空气、破坏后掉落自身。
   `deploy_tile` 同样**不写配置**，是"可部署位"的世界侧权威，只被 `runtime` 单向查询。

## 数据流

命令/物品 RPC → `DeployService`/`BattleSession` → `ServerTickEvent.Post` 驱动
`BattleSession.tick()`（`refreshLoadedEntities` → `tickSlotCooldowns` → `tickDp` → `tickDeckStatePush` → `advanceWaves` →
`levelTicks + 1` → `SpawnQueue.tickPop()` → `BlockingSystem.pass`(每 `blockCheckIntervalTicks`，默认 5) →
门到达判定 `checkGateArrivals` → `CombatSystem` → 胜负判定 `checkVictory`）
→ 实体用原版 `SynchedEntityData` + GeckoLib `triggerAnim` 表现 → `SnapshotBroadcaster` → LDLib2 RPC → `ClientBattleState`。
卡组镜像走同一个 sink 的 `sendDeckState`（per-player 的 `DECK_STATE_SYNC`：整卡组编码成一个字符串）。
选中槽位**不下发**：它是纯服务端内存态，部署请求用 `SLOT_CURRENT` 哨兵让服务端自己解析（客户端零消费方，见 `docs/limitations.md`）。
`tickDp`（DP 自然回复）与 `tickSlotCooldowns` 同在 `advancesClock()` 分支内、紧跟前一者，所以暂停与关服都不回 DP；
它**刻意不标脏**（与 `levelTicks` 同口径），DP 靠 `start` / `reset` / 扣费 / 撤退 / `pauseAllRunning` 这些真结构变化落盘。

### 常驻战斗 HUD（`client/HudLayer`）

一条链，中间没有第二个真相源：

```
BattleSession.snapshot()            ← 7 个标量：state + gateHp + gateMaxHp + remaining + alive + wavesFired + wavesTotal
  → Snapshot（record，纯标量：RPC 不支持集合，波次进度用两个 int 而不是下标列表）
  → BattleSession.flushSnapshot（整包按 equals 去重，同一份快照不重复发）→ SnapshotBroadcaster（按维度只发 level.players()）
  → APPackets#onBattleSnapshot / #rpcTo   ← battle_snapshot 通道，**端点总数仍是 8**
  → ClientBattleState.apply(7 参)         ← 一次整包覆盖全部字段，不做增量
  → client/HudLayer                       ← ModularHudLayer，每帧由原版 LayeredDraw 调用
```

- **快照是整包按 `equals` 去重后广播的，所以波次进度跟着同一个包走，不另开端点**：拆成两条通道会让 HUD 的「波次」与
  「蓝门 / 剩余」短暂来自两份不同的快照（刚触发一波时读到的还是上一波）。同理 `ClientBattleState.apply` 是**扩签名**
  而不是加重载——七个字段一次写全，漏写任何一个都编译不过。
  **顺带一条**：`Snapshot` 是 `record`，`equals` 自动覆盖全部 7 个分量，所以「只触发了新的一波、其余数字都没动」
  本身也会让整包发出去——去重逻辑因此不需要为波次再加一行。
- **`wavesFired` 与 `wavesTotal` 来自两份不同的真值**：前者是本局进度（`LevelRecord#firedWaves` 的大小），
  后者是关卡配置（`LevelDefinition#waves` 的大小）。两者都可能是 0（老式按数量驱动的关卡没有波次表），
  客户端据此决定画不画「波次」行。
- **HUD 走 LDLib2 的 `ModularHudLayer`**（`RegisterGuiLayersEvent` + `registerAboveAll`，客户端 MOD 总线）：
  HUD 会往多分组 / 多进度条 / 可交互长，那时手绘要自己算几何、也复用不了部署界面的 widget；现在只有几行文字
  加一条横条，是迁移成本最低的时候。`ModularUI` 在第一次渲染时**懒构建一次**（注册时样式表 / Sprite / 世界状态都不可用）。
  `ModularHudLayer` 默认实现打开 `setTickWhileRending(true)`，于是 UI 每帧 tick 一次，各行在 `UIEvents.TICK` 上
  重读 `ClientBattleState`——**没有推送管道，HUD 仍是那 7 个标量的纯函数**。
  **`LayeredDraw.Layer` 在开着界面时仍会被调用**，所以「开着 `mc.screen` 不画」由 HUD 自己判，框架不管。
- **红线 3 照旧**：`HudLayer` 只从 `ClientBattleState` 读，不 import `runtime` / `entity`
  （`grep -rn 'import org.lingZero.runtime' src/main/java/org/lingZero/client/` 仍无输出）。
- **位置是屏幕左上角**（边距 6px、半透明黑底、行高 10px、蓝门血条 80×3px）：左上角在没有 F3 时是空的——聊天在左下、
  快捷栏在底部中央、状态效果在右上、Boss 血条与 `/title` 在顶部中央、记分板在右侧；**唯一会撞的原版元素就是
  F3 调试叠层**（同一个矩形），所以 F3 打开时整块让出。
- **显示规则是行为契约**（十种不画 / 只画一部分的情况，逐条表在 `docs/testing.md`「战斗 HUD 回归」）：
  没收到过快照、**快照不属于当前维度（门 1 `isForCurrentDimension()`）**、开着界面、主菜单、F1、F3 一律整块不画；
  `IDLE` 只画状态一行；`gateMaxHp <= 0` 不画血条；
  `wavesTotal == 0` 不画波次行；`dpSynced()` false 不画 DP（`dp()` 是 -1 哨兵）；已触发数按表大小收口。

**`advanceWaves` 的三个位置约束（`BattleSession.tick()` 的 `advancesClock()` 分支内，顺序即正确性）**：

- 必须排在 `levelTicks + 1` **之前**：`ON_LEVEL_START` 判的是 `elapsedTicks == 0`，自增之后第一 tick 就已经是 1，
  开局波永远不成立 ⇒ 该关永远打不赢。
- 必须排在 `spawnQueue.tickPop()` **之前**：本 tick 触发的波次要在本 tick 就争到出场机会，否则「开局即刷」会硬晚一 tick。
- `checkVictory()` 必须排在两者**之后**（实际在 `checkGateArrivals` / `CombatSystem` 之后）：否则「最后一个敌人刚死、
  同 tick 还有一波该触发」会被当场判胜。

触发内部的两条口径同样定死：**先记 `firedWaves` 再塞队列**（`AFTER_DELAY` 到期后恒真，先塞后记时一次中途异常会让同一波刷两份）；
`remaining` / `pending` 在**触发时追加**而不是开局预置（波次是动态触发的，开局算不出整局总数——也正因如此胜利判定必须追加
「所有波次都已触发」，见 `docs/level-config.md`）。空波次表直接返回，未配波次的关卡走 `start(count, interval)` 老路径，行为一字不变。

**阻挡必须排在到门判定之前**：到门半径 0.75 大于阻挡半径 0.7，顺序反了会让门旁格驻守的敌人在同一 tick 里先被判漏怪。


## 攻击结算模型（加弹道 / 前摇 / AOE 之前必读）

**当前模型：单目标、零前摇、即时结算、无弹道、无视线判定。**

`CombatSystem.tick()` 里每个干员每 tick 最多做一次决策：

```
取目标：遍历 session.loadedEnemies()（副本），对每个敌人算
        TargetingRules.canAttack(enemy.getBlocker() == this, inAttackRange(this, enemy))
        通过者按「阻挡者是自己」优先 → 到蓝门距离升序 排序，取第一个
结算：  strike() → DamageRules.resolve(...) → target.hurt(source, dmg)   ← 同一 tick 当场落地
表现：  strike 成功后 afterAttack() → triggerAnim("main", "attack")       ← 纯表现，不参与判定
```

三个推论，都是**设计内**而非缺陷：

- **没有飞行时间**：判定在抬手那一 tick 完成，敌人这一 tick 在范围内、下一 tick 走出去，这一刀仍算打中（与方舟「前摇结束锁定目标」同向，我们是零前摇的极限形态）。
- **动画不参与命中**：顺序是「先结算、后播动画」，所以暂停/掉帧/动画缺失都不影响伤害。
- **没有遮挡**：3×3 内隔着方块照样能打，没有 raycast。

### 三个扩展点的落点

| 要做 | 动哪里 | 真正的工作量在哪 |
|---|---|---|
| **AOE 溅射** | 最便宜：`strike(target)` 换成 `strike(List)`，取目标时按 AOE 形状收全体 | 只需确认「每 tick 只打一个」这条语义要不要改 |
| **投射物** | `strike()` 从「即时结算」改成「生成 projectile」，伤害结算挪进 projectile 的命中回调 | **跨时间状态**：飞行中的弹要如何处理暂停冻结、关服落盘、区块卸载、重启接管 |
| **前摇 / 抬手延迟** | `CombatSystem` 需要 per-operator 的「已锁定、待结算」状态 | 同上；且要定义「前摇中目标跑出范围怎么办」「前摇中干员死亡怎么办」 |

### 加弹道 / 前摇之前必须先解决

这三条不是设计建议，是**已知会打架的地方**：

1. **暂停冻结**：`BattleSession.tick()` 只在 `advancesClock()`（RUNNING）推进。飞行中的弹/待结算的前摇如果没有对应的冻结语义，暂停时它们会继续走完。
2. **关服落盘**：`LevelRecord` 只持久化「可从世界重算」的字段。飞行中的弹既不是实体属性也不是记录字段 —— 要么落盘，要么接受关服即丢失（并写进 limits）。
3. **接管核对**：`onLoaded()` 按 `levelId` + `runGeneration` 接管实体，`ON_FIELD` 槽位按实体 UUID 核对。弹道引入的新实体若不参与这套核对，重启后会变成孤儿。

**在此之前不要加抽象接口**：`OperatorDefinition` 末尾追加字段是既定做法（`redeployCooldownTicks` 就是零成本后加的），而单实现的 `switch (attackMode)` 只会让后人误以为这里已经支持多种攻击方式。

## 计数语义（P1-1 的教训，改动前必读）

`LevelRecord.remaining` 是"本局尚未结算的敌人总数"，
`start()` 时就预置为整局总数、`queueSpawn()` 追加时同步增加，`spawnEnemy()` **登记 roster、增 `alive`、减 `pending`**（不额外动 `remaining`）。
若改成"生成时才累加 remaining"，带间隔的生成队列会在中途被判胜（`/ap start 3 200` 即可复现）。

反过来，**`remaining == 0` 也不再等于判胜**（波次系统之后）：胜利还要求「波次表为空 或 所有波次都已触发」，
唯一出口是 `WaveRules.isVictorious`。波次是动态触发的，两波之间 `remaining` 本来就会归零——判胜只看 `remaining` 会在这里误判。

**界面上 `remaining` 与 `alive` 必须分两行显示**（`HudLayer` 的「剩余敌人」/「场上敌人」就是这两个数）：前者是
「本局尚未结算的敌人总数」（含还在生成队列里、还没出场的），后者是「此刻在场的实体数」。合并成一个数会把
**还在生成队列里**的敌人说成**已经没了**；而用 `remaining - alive` 去反推 `pending` 更是被明令禁止的做法。

## 关卡数据与持久化（LevelRegistry / LevelRecord）

- 唯一权威是 overworld 的 `LevelRegistry`（SavedData）：它持有 `LevelRecord`（关卡实例数据，逻辑坐标 + 格键）与格阵分配表（`CellAllocator`）。
- `LevelRecord` 持久化 id / name / 维度 / 格键 / definition（**含原点锚点 `origin`**（可选，schema 9 落盘；
  配置点相对它存偏移，绝对坐标 = origin + 偏移，换算出口只有 `LevelDefinition#layout` / `#replaceLayout`），
  **含可选 `structure` 元数据**：盒子尺寸 + 非空气方块数）/ state / gateMaxHp / gateHp / remaining / pending /
  interval / participants / pauseCause / levelTicks / runGate，卡组面 `decks` / `slots` / `deckSizeOverride` /
  `deckSharing` / `maxConcurrentOverride`，以及费用面 `dpShared`（double）/ `dpPerPlayer`（`Map<UUID,Double>`）/
  `dpPerPlayerMode`（boolean：`true` = 每人独立，默认 `false` = 整关共享）/ `dpAccruedTicks`（long），
  以及波次面 `firedWaves`（int 列表：已触发的波次下标，0 基；用列表而不是 boolean 数组，因为波次表可被编辑、长度会变），
  以及世界面 `buildBox`（可选：这一关占用的世界包围盒 `origin` + `size`，schema 7 落盘；**清理范围与崩溃恢复的唯一依据**，
  任何方块写入之前必须先落盘）与 `structureDirty`（boolean，schema 8 落盘；**结构任务在途标记**：入队置 true 并落盘、
  成功置 false 并落盘、失败保持 true。它是「清理/填充已完成」的唯一持久化表示——`cellState()` 与 `buildBox`
  都表达不了「做完了」，所以重启恢复与 `isBlockedByCleanup` 门禁只认它。**两者只能经
  `beginStructureTask` / `finishStructureTask` 同处写**；`setBuildBox` / `setStructureDirty` 已收成包内可见）
  以及追踪面 `slotPositions`（`Map<UUID, BlockPos>`，schema 10 落盘：槽位干员的**最后观察到的**位置。
  **它不是权威位置**，唯一用途是让「区块没加载」与「实体真的没了」可区分——判据收敛在
  `battle/SlotTrackingRules#evaluate`：区块没加载 → `UNKNOWN`（什么都不做），加载了且查不到 → `LEFT`。
  写入只走 `observeSlotPosition` / `forgetSlotPosition` / `clearSlotPositions`；两个单条 setter 已包内可见）
  与 `runGeneration`（long，schema 10 落盘：开局 +1；实体 NBT 也存一份 `RunGeneration`，接管只认同代，
  避免上一局残留被这一局收编）、roster `entities`（schema 11：本局应存在的**敌人 + 无槽位干员**身份清单，
  每条 `uuid / kind / defId / generation / lastKnownPos`；上限 4096，写入先拒绝，载入坏项/超限整条记录进
  `unparsed`，绝不截断。槽位干员由 `ON_FIELD` 槽位拥有，**不进 roster**）、
  技能面 `skillStates`（schema 12：LevelSkillState(entityId / skillId / activeUntilTick / cooldownUntilTick)，
  active/cooldown 截止 tick；坏项丢弃不升级整条记录）与 Deck `skillIds`（schema 13：与 defIds 等长的
  玩家+槽位技能选择；换 defId 清空该槽；合法性由 SkillSelectionRules/start 校验）
  （+ `schema`，当前 `CURRENT_SCHEMA = 13`）。
- **格键与结束态的闭环**（schema 10）：`completeCleaning` / `forceReleaseCell` 释放成功时**同时**把
  `record.cell` 写回 `NO_CELL`。格占用本身不落盘，重启是按 `record.cell() + cellState()` 重建的，
  而结束态的 `cellState()` 恒为 `CLEANING`——留着旧格键会让这一关重启后又变回「清理还没做完」，
  `/ap start` 与 `/ap reset` 双双被拒，永久卡死。
  **但只清格键不够**：`normalizeForNewSession` 在 `!cells.isAssigned` 时会按 `cellState()` 重新占格，
  所以会话建立时还要走 `releaseStaleCleaningCell()`。它只释放「僵尸 CLEANING」，判据唯一出处是
  `battle/LevelCellSync#isStaleCleaning`（`!structureDirty && CLEANING`）；`structureDirty == true` 时
  **永远**不是僵尸（活没干完、世界可能还有残骸）。它与 `recoverPendingCleanup()` 是**对称的一对**：
  一个有活没干完 → 重入队，一个没活但格子还说有 → 释放。
- 波次面分居两处，别混：**表是关卡配置** → `LevelDefinition.waves()`（`battle/WavePlan`，NBT 增量键 `waves`，
  缺键 → 空表；空表合法且**不影响** `isConfigured()`，配置完整性仍只看红门 / 蓝门 / 可部署区）；
  **已触发集合是本局进度** → `LevelRecord.firedWaves`（0 基下标列表，schema 5 落盘）。表只在 IDLE 可编辑
  （`/ap wave *`），写入时清空 `firedWaves`；新的一局（`beginRun`）也清空——不清会让上一局的「已触发」顶掉这一波。
- 卡组刻意拆成两张表：`decks`（谁编了什么：有序 defId）与 `slots`（槽位状态 `{state, entity?, cooldown}`，
  `entity` 只在 `ON_FIELD` 时写）；还原时任一表缺条目按空槽 / `READY` 补齐（手改文件或旧数据不该让整条记录解析失败）。
- **结构元数据跟着 `definition` 走，结构本体不进 SavedData**：`structure` 是 `LevelDefinition` 的 NBT 增量键
  （`LevelDefinition#save` 写、`LevelDefinition#load` 读；缺键 → 无结构），所以 schema 6 只是「`definition` 里多了一个可选段」，
  `LevelRecord` 的记录级字段一个没加。结构**文件本体**是
  `<世界目录>/annihilation_protocol/levels/<name>/structure.schem`（Sponge Schematic v2，gzip 压缩的 NBT；
  旧的 `structure.nbt` 已不再支持），**不进 SavedData**——逐格数据终究与盒体积同阶（满盒子就是每格一个 varint），
  塞进 `.dat` 会让整个关卡注册表每次存档都重写一遍，而 SavedData 的价值恰恰是「小、可整体读写」。
  代价是「元数据在、文件不在」这类残状态必须由命令层自己报出来（见 `level-config.md`）。
- **摆放路线（Sponge → MC）**：`structure.schem` → `SpongeSchematic.decode` → 调色板里的状态字符串经
  `BlockStateParser` 解析回 `BlockState` → 拼成**内存里的原版结构 tag**（`size` / `palette` / `blocks`，block entity
  挂在对应位置的方块条目上）→ `StructureTemplate.load(...)` → `placeInWorld`（`LevelStructures#place`）。
  **为什么绕这一圈**：`StructureTemplate` 的调色板字段是 `private final`、内部 `Palette` 的构造器是包私有的
  （javap 实证），外部没有合法注入点；而 `load` 是公开入口，让 block entity、朝向、更新标志全走 MC 既定路径。
  `battle/SpongeSchematic` 只做纯格式编解码（不碰世界、不碰注册表），所以能被裸 JVM 的 Selftest 覆盖；
  `runtime/LevelStructures` 只负责"世界 ↔ 方块状态字符串"这一段。
- schema 升级按 v1→v2 的先例**不作兼容读取**：`schema != CURRENT_SCHEMA` 的记录整体进 `unparsed`（原样回写、不可用）。
- `alive` **不落盘**：真值是「已接管到追踪表的敌人实体数」，载入时从 0 起按接管累加。
- 计数不变量：`remaining = pending + enemyRosterCount`（schema 11 起 roster 是"已生成、尚未结算"的敌人身份清单，
  包含尚未加载的那些）。`remaining` 是唯一真值；`pending` 只用于重排生成队列，不能判胜负；`alive` 只是
  "已加载且仍在追踪"的子集，不能用 `pending + alive` 重算 `remaining`（区块未加载的敌人会被算丢）。
  PAUSED 归一化在 `remaining < pending + enemyRosterCount` 时用两者之和补齐；偏高不猜着砍（roster 可能丢条目，交给 INV-1）。
- **计数写入统一走 LevelRecord 操作 API**（P3 起步）：`startRun` / `resetRun` / `queueEnemies` /
  `recordSpawnedEnemy` / `recordSpawnFailed` / `settleEnemy` / `markEnemyLoaded` / `resetAlive`。
  `setAlive` / `setRemaining` / `setPending` 已收成包内可见，runtime 不再直接写。
  DP / 蓝门同理：运行时只走 `initializeDp` / `resetDp` / `writeDpBalance` / `accrueDp` 与
  `initializeGate` / `damageGate`；`setDp*` / `setGate*` 已包内可见。暂停原因走 `markPause` / `clearPause`；
  `setPauseCause` 已包内可见。槽位/状态等 setter 仍待收口。
- 归一化只有**一个入口** `LevelLoadRules.normalize`（载入与会话建立共用）：`RUNNING → IDLE`（本局作废）、`PAUSED` 保留全部计数、
  `PAUSED` 且 `gateHp <= 0` 自愈为 `DEFEAT`，其余状态归零。
- 运行期的状态迁移只能走 `LevelRegistry.applyState(record, next)`：它调用 `record.transitionTo(next)` 并同时推进
  `CellAllocator`；直接改 `record.state` 会让格子分配表与记录脱节（`setState` 已包内可见）。
- 结构变更（新增字段）要同时改 `LevelRecord` 的 NBT 读写、`LevelDefinition`，并递增 `LevelRecord.CURRENT_SCHEMA`。
- 关卡可导出为 JSON（`battle/LevelJson`，文件格式 `format: 3`：顶层必给 `origin`，其余坐标都是相对它的偏移；
  `format: 1` / `2` 仍可读，坐标按绝对坐标解释；排版与字段见 `level-config.md`），**但世界内真值仍是 `LevelDefinition`**：
  导出只是快照/迁移通道、导入是整体替换，JSON 文件不参与任何运行期判定（判定一律读 SavedData 里的那份）。
  编解码放 `battle` 是有意的分层例外（Gson，为的是被裸 JVM `/ap selftest` 覆盖），理由与边界见 `AGENTS.md` 分层红线 1。

## 会话生命周期（SessionManager / BattleSession）

- `SessionManager.ensureSession(level)` 首次调用有副作用：载入持久化数据 + 执行 `BattleSession#onLoaded()`，
  所以连只读命令（`/ap status`）也会触发它。
- **战斗维度是纯数据包维度，没有 Java 注册**：`annihilation_protocol:battle` 只由
  `data/annihilation_protocol/{dimension_type,dimension}/battle.json` 两份额外的数据文件定义；`SessionManager` 按维度
  **懒创建**会话（`ensureSession(level)` → `LevelRegistry.ensureForDimension(level)` → `byDimension(level.dimension())`），`LevelRegistry` 仍是 overworld 那一份 SavedData，命令侧按当前维度取记录
  （`AnnihilationCommand#activeSession`）。所以新维度**零代码接入**——别去找注册入口，也没有可注册的东西。
  代价是两条没有代码兜底的后果：「改维度参数不删 region 就不生效」与「旧世界可能加载失败」，见 `limitations.md`。
- `BattleSession#onLoaded()` 负责「重启后 RUNNING→IDLE；PAUSED 保留」，并按实体 `levelId` + `runGeneration` +
  `LevelRecord#ownsEntity` **接管**属于本关卡、本局的敌人与干员：旧代 / 无主 / 非活跃状态加入的实体直接丢弃；
  接管窗口 `STALE_CLEANUP_TICKS = 200` tick 只负责同代**有主**晚加载实体的追踪，窗口结束后仍有收敛扫描；
  窗口结束时 `reconcileRoster` 会把"位置区块已加载、实体却查不到"的 roster 成员按丢失结算（`remaining--`）；
  干员接管**不要**调 `applyDefinition()`（会把血量拉满），阻挡关系在恢复 RUNNING 的第一 tick 由 `BlockingSystem.pass` 重建。
- 暂停/恢复判定在 `SessionManager`：每 20 tick 求值一次，玩家登录/登出/换维度时立即补一次；
  `PauseRules` 只对 `AUTO` 自动恢复（`MANUAL` 只能 `/ap resume`），空名单不暂停。
- 残留 RUNNING 的降级同样走 `applyState`（见 `LevelRegistry` 的归一化入口），不要直接改 `record.state`。
- **结构任务（清理/填充）的推进位置是架构约束，不是实现细节**：`BattleSession#tickStructureTask` 必须在
  `advancesClock()` 与「非 RUNNING 早退」**之前**（`BattleSession#tick`，早于「非 RUNNING 早退」与 `advancesClock()` 的调用）。
  放进任何一个 `advancesClock()` 分支都等于「关掉的关卡永远清不干净」——而格子会因此钉在 `CLEANING`。
- **结束态自动清 + 崩溃恢复**：`VICTORY`/`DEFEAT` 转移点会 `ensureCleanupScheduled`（一结束就清，不惰性）；
  `onLoaded()` 末尾的 `recoverPendingCleanup` 会对「重启后仍是 `CLEANING`」的关卡**重新入队清理**——
  唯一依据是持久化的 `buildBox`。没有 `buildBox` 就不猜：`forceReleaseCell` + WARN（否则功能上线前就结束的关卡会永久卡住）。
  清理必须**分帧**（按 16³ 区块段），因为它要写几万到几十万格方块。
