# 关卡权威数据架构（设计稿）

> 状态：**P0/P1/P2 核心已实施**（2026-11-13）。schema 已到 **13**；P2 的 roster、`ownsEntity` 允许清单、
> 对账（加入/接管/丢失结算）、INV-1 等式、D3（玩法配置仅 IDLE 可改）、D4、以及 start/pause/reset 的即时
> `flush` 已落地。**P3 已起步**：`LevelRecord` 的 startRun / resetRun / queueEnemies / recordSpawnedEnemy /
> recordSpawnFailed / settleEnemy / damageGate / tickLevelClock 已收口，`setAlive/setRemaining/setPending`
> 收成包内可见；结构任务改用 `beginStructureTask` / `finishStructureTask` 同处写盒子与在途标记；
> DP / 蓝门改用 `initializeDp` / `resetDp` / `writeDpBalance` / `accrueDp` 与 `initializeGate` / `damageGate`；
> 暂停原因改用 `markPause` / `clearPause`；槽位位置与状态迁移也已收口。剩余风险集中在多关卡/多参与者。
> 随机序列测试（12 组固定种子）已补；同维度已知记录的实体过滤已接。真实双客户端/专用服基础回归已完成（双人自动暂停/恢复、掉线暂停、中途加入非参与者、断线重连 AUTO 恢复）；技能面 skillStates（schema 12）与 Deck 技能选择（schema 13）已落地；真正多关卡会话路由仍欠。
> 关联：[AGENTS.md](../AGENTS.md)、[architecture.md](architecture.md)、[limitations.md](limitations.md)。
> 本文回答四个问题：**哪个事实由谁拥有、什么时候落盘、崩溃后如何收敛、运行期如何修改。**

## 0. 一句话

**每个事实只有一个写入口；逻辑状态落盘、物理状态留世界；载入时双向对账，而不是假设“世界一定干净”。**

“一个权威存储”不是“一个存所有东西的类”，而是三件东西的组合：

1. **权威矩阵**：每个事实指定唯一的拥有者；
2. **变更 API**：只允许通过意图明确的命令改状态，规则与不变量在命令内部；
3. **对账器**：载入/加入时把“记录说该有什么”与“世界实际有什么”收敛到一致。

---

## 1. 现状

### 1.1 已经落盘的（不需要重造）

| 面 | 字段 |
|---|---|
| 状态机 | `state` / `pauseCause` / `levelTicks` / `interval` / `participants` / `runGate` / `firedWaves` |
| 卡组/槽位 | `Deck.defIds` + `SlotState(kind, entityId, remainingTicks)`（已含“部署了谁、冷却多少”） |
| 费用 | `dpShared` / `dpPerPlayer` / `dpPerPlayerMode` / `dpAccruedTicks` |
| 计数 | `remaining` / `pending`（`alive` 不落盘） |
| 结构 | `buildBox` + `structureDirty`（意图，不含进度） |
| 追踪探针 | `slotPositions`（最后已知位置，**不是权威位置**） |
| 代际 | `runGeneration`（schema 10 加字段，P1 已接线：开局与 reset 递增、实体 NBT 带代际） |

### 1.2 真正缺的

1. **敌人没有身份**：只有计数，`trackedEnemies` 是内存态，重启即丢。**P2 已补 roster。**
2. **代际没接线**：`runGeneration` 字段存在，但 `beginRunGeneration()` 生产代码零调用；实体 NBT 里没有代际。**P1 已补。**
3. **写入口分散**：`LevelRecord` 大量 public setter，runtime 多处直接改字段，不变量无处收口。**P3 核心已收口**：运行/计数、结构任务、gate/DP、暂停原因、状态迁移、槽位位置均已有操作 API；同维度已知记录的实体过滤已接，真实双客户端基础回归（含断线重连 AUTO 恢复）已完成，剩余是多关卡会话路由。
4. **对账规则散落**：`takeOverEntities` / `onEntityJoined` / `SlotTrackingRules` / `DeployService` 各写一段，没有一张完整清单。**P2 已把归属判定收口到 `ownsEntity`；但尚未抽成独立 `LevelReconciler` 类。**
5. **没有不变量断言**：幽灵实体只能靠人发现。**P0/P2 已补；仍是诊断，不是每次变更后的强制门禁。**

### 1.3 目标 / 非目标

**目标**

- 上一局残留实体在“出现的那一刻”被确定性拒绝，不依赖清理是否跑过、盒子是否存在、区块是否已加载；
- `PAUSED` 跨重启能精确恢复同一局的实体；
- 崩溃、重置、无盒子结束态下的归属可判定；
- 所有规则可在裸 JVM `/ap selftest` 覆盖。

**非目标**

- 不把实体/方块搬进 SavedData（世界仍是物理真值）；
- 不落盘结构任务游标、阻挡关系、生成队列游标；
- 不做区块重生（另立设计，见 §11）；
- 不改客户端协议与快照格式。

---

## 2. 权威矩阵

| 事实 | 权威 | 存储 | 派生 / 缓存 |
|---|---|---|---|
| 状态机、暂停原因、`levelTicks`、participants、`runGate`、`firedWaves` | `LevelRecord` | SavedData | 客户端快照 |
| 关卡配置（spawn / gate / path / region / waves） | `LevelDefinition` | SavedData | 起局快照（§8） |
| 槽位、干员归属、再部署冷却 | `Deck` + `SlotState` | SavedData | HUD 镜像 |
| 敌人数（`remaining` / `pending`） | `LevelRecord` | SavedData | `alive` 由接管重算 |
| **敌人身份（新增）** | **roster** | SavedData | `tracked` / `loaded` 表 |
| DP | `LevelRecord` | SavedData | 客户端读数 |
| 代际 | `LevelRecord` | SavedData | 实体的 NBT 副本 |
| 实体位置、血量、路径进度 | **实体自己** | 区块 NBT | `slotPositions` 只是探针 |
| 方块、方块实体 | **世界** | 区块 | 指纹校验 |
| 结构任务进度 | `buildBox` + `structureDirty`（意图） | SavedData | 任务游标（不落盘） |
| 界面、HUD、动作栏 | — | — | 一律派生，不参与判定 |

### 2.1 三个层次

- **记录**（`LevelRecord`）：逻辑权威。跨重启、可 selftest、无世界依赖。
- **世界**：物理权威。实体是否真的存在、在哪里、血多少、方块是什么，只有世界知道。
- **会话**（`BattleSession`）：**纯派生缓存**。追踪表、加载表、阻挡关系、队列游标都可以丢，重建即可；不得持有第二份真值。

### 2.2 为什么世界不能“合并”进记录

- 实体必须活在世界里才能 tick、被原版管线和第三方模组处理；
- SavedData 与区块 NBT 是**两个存储子系统**，没有跨存储事务；
- 因此只能“允许清单 + 双向收敛”，不能“镜像世界”。

---

## 3. 数据模型（schema 13）

### 3.1 记录分组

建议在 `LevelRecord` 内按组收口（不新增上帝类）：

| 组 | 内容 |
|---|---|
| Identity | id / name / dimension |
| Definition | 配置（`LevelDefinition`） |
| Run | state / pauseCause / levelTicks / interval / participants / runGate / firedWaves |
| Counters | remaining / pending（alive 为派生字段，不落 NBT） |
| Roster | 敌人 + 无槽位干员的身份（新增） |
| Decks | 每玩家 Deck（含 SlotState） |
| Dp | 共享/独立余额与累计 tick |
| Structure | buildBox / structureDirty |
| Probes | slotPositions |
| Generation | runGeneration |

> 分组是**访问边界**，不是新的存储层。全套仍随同一条记录、同一次 save 落盘，保证“一笔写完”。

### 3.2 roster

```text
entities: List<EntityRef>
EntityRef {
  uuid:         int[4]（与现有 slotPositions 的 UUID 编码一致）
  kind:         "enemy" | "operator"
  defId:        string
  generation:   long
  lastKnownPos: int[3]（可缺省；**探针，不是权威位置**）
}
```

规则：

- **只收敌人 + 无槽位干员**；有槽位的干员由 `Deck.slotState` 拥有，**不进 roster**，避免两份真值。
- 计数只用 `kind == enemy` 的那部分（`enemyRosterCount`）；无槽位干员**不进 `remaining`/`pending`**，别拿 `roster.size()` 当敌人数。
- 对账用的只读视图：

```text
ownedEntityIds() = roster.ids ∪ { slot.entityId | slot.kind == ON_FIELD }
```

- **上限 4096 条，写入路径先拒绝**：`registerOwnership` 满了就不登记；敌人生成按“生成失败”结算（`pending-- / remaining--`），部署/后门返回失败且不扣 DP。正常玩法因此**写不出超限记录**。
- **载入时超限、坏 UUID、未知 kind、`generation` 与记录不一致 → 整条记录进 `unparsed`**（沿用现有 schema 策略），**绝不截断**：截断会让被丢掉的敌人失去归属，而 `remaining` 仍在数它，INV-1 立刻破、胜利可能永远到不了。`slotPositions` 是可选探针，可以单独丢坏项；roster 是必填状态，不能。
- `lastKnownPos` 与 `slotPositions` **同一语义**：只用于回答“那块区块加载了吗”，不是权威坐标。没有它，roster 里“实体从未 add”“区块被重生”的成员永远无法结算，`remaining` 会卡住；生成、接管、每次刷新实体表时更新。
- 不落盘：`alive`、`trackedEnemies`、`trackedOperators`、`loadedEnemies`、`loadedOperators`、`spawnQueue`。

### 3.3 干员归属

- **槽位是权威**：`SlotState(Kind.ON_FIELD, entityId, remainingTicks)` 同时回答“哪个槽位、哪个实体、冷却多久”；
- `ON_FIELD` 槽位的 `entityId` 不得同时出现在 roster 里（INV-5）；
- op 后门（`/ap deploy`，不占槽位）：进 roster，`kind=operator`、无槽——**D4 已确认**。

### 3.4 实体 NBT 新增

两个实体类都加一个字段（键名暂定 `runGeneration`，与 `levelId` 同级）：

```text
levelId:       UUID      （已有）
runGeneration: long      （新增，缺键 ⇒ 0）
```

创建时必须写入当前 `record.runGeneration()`；载入/加入时用于快速拒绝旧代实体。

### 3.5 不落盘的清单

| 状态 | 处理 |
|---|---|
| `trackedEnemies` / `trackedOperators` | 从 `ownedEntityIds() ∩ 已加载实体` 重建 |
| `loadedEnemies` / `loadedOperators` | 每次会话刷新时重建 |
| 阻挡关系 | `BlockingSystem` 周期重算 |
| 生成队列游标 | 由 `pending` + `interval` + `levelTicks` 重排 |
| 结构任务游标 | 不落盘；任务幂等，重启重跑 |
| 接管窗口 / 冷却计时器 | 运行期状态，重启重来 |

---

## 4. 不变量

> 编号可 grep（`INV-`）。检查时机：每次记录变更后（debug）、会话建立后、`/ap selftest`、`/ap debug verify`。
> **违反一律 ERROR 日志 + 结构化摘要**；除对账器明确负责的归属修复外，不自动“猜”着修计数。

| 编号 | 不变量 |
|---|---|
| INV-1 | 在 tick 边界上：`remaining == pending + enemyRosterCount`（`enemyRosterCount` = roster 中 `kind == enemy` 的条目数；无槽位干员不计入） |
| INV-2 | `alive <= enemyRosterCount`；`alive` 是“已加载且仍在追踪的敌人”，不是权威计数 |
| INV-3 | roster 里每个条目的 `generation == record.runGeneration()`（非活跃状态 roster 必须为空，见 INV-6） |
| INV-4 | 同一个 UUID 至多出现在一个所有权位置（roster 或某个 ON_FIELD 槽位） |
| INV-5 | `ON_FIELD` 槽位的 `entityId` 非空，且不在 roster 中 |
| INV-6 | 非活跃状态（IDLE / VICTORY / DEFEAT）在归一化之后 `roster` 为空 |
| INV-7 | 只有 RUNNING 推进 `levelTicks` / 被动 DP 回复 / 槽位冷却；PAUSED 冻结这三者且不重置 DP，但允许玩家主动部署/撤退造成的 DP 变化 |
| INV-8 | DP 余额、冷却剩余、`remaining` / `pending` 非负 |
| INV-9 | `schema == CURRENT_SCHEMA`，否则整条记录 `unparsed` |
| INV-10 | （运行期，仅已加载区块）不存在 `levelId` 匹配但无所有权的实体 |
| INV-11 | RUNNING / PAUSED 的 `runGate` 非空（起局快照必须成功） |
| INV-12 | `roster.size() <= 4096`：写入路径保证；载入超限 → 整条记录 `unparsed` |

> P2 已把 INV-1 升级为等式 `remaining == pending + enemyRosterCount`；roster 的 `lastKnownPos` 让“敌人还没加载”
> 与“remaining 卡住”可以分开判断。反向检查不再需要单独一条：等式本身已经覆盖两个方向。

**INV-1 为什么成立**：`remaining` 是“尚未结算的**敌人**总数”，它的组成恰好是“生成队列里还没出场的（`pending`）+ 已经生成、还没结算的敌人（`enemyRosterCount`）”。触发波次时两者同步加；生成时 `pending-1 / enemy+1`；死亡/到门/丢失时 `remaining-1 / enemy-1`；生成失败时 `remaining-1 / pending-1`。**roster 里的无槽位干员不参与这条等式**，它们只影响归属，不影响敌人数。**不要因为能推导就把 `remaining` 改成派生字段**——roster 的完整性依赖对账规则，而 `remaining` 是胜负的唯一显式真值。

---

## 5. 对账规则

对账器分成两半：

- **纯规则**（`battle`）：给定“记录 + 观察到的实体”，返回 `KEEP / DISCARD / SETTLE_LOST / UNKNOWN`；
- **世界适配**（`runtime`）：拿实际实体列表、区块加载状态，执行动作。

### 5.1 会话建立

| 条件 | 动作 |
|---|---|
| 状态为 PAUSED | **保留 roster**；不清理实体；后续按“实体加入”逐个接管 |
| 状态为 IDLE / VICTORY / DEFEAT | **清空 roster**；世界里的本关实体变成“无主”，在加入时丢弃 |
| `structureDirty == true` | 先恢复清理任务（现状） |
| `dirty == false && CLEANING` | 释放僵尸占格（现状） |

> 清空 roster 不等于改计数：非活跃状态的 `normalize` 本来就会把计数归零；结束态的清理由 `buildBox`/`structureDirty` 负责，**对账器不碰 `remaining`/`pending`**。

### 5.2 实体加入（`EntityJoinLevelEvent`）

对每个 `levelId == record.id()` 的实体：

```text
if (!state.isActive())                                -> DISCARD
else if (entity.generation != record.runGeneration()) -> DISCARD
else if (kind == ENEMY)                               -> roster.contains(uuid) ? TRACK : DISCARD
else if (kind == OPERATOR)                            -> (slotOf(uuid).isOnField() || roster.contains(uuid)) ? TRACK : DISCARD
else                                                  -> DISCARD

// TRACK = 进追踪表，并按当前状态重推 paused
```

要点：

- **不等 200 tick 窗口**。旧代/无主实体在加入瞬间就丢；窗口只用于“同代但晚加载”的追踪，不再负责“要不要留”。
- 非活跃状态不用“先留后清”：直接丢。它们不可能再属于任何一局。
- 丢弃要打一条 INFO/WARN（含 `levelId`、UUID、代际、原因），否则“实体莫名消失”无法排查。

### 5.3 区块加载后实体缺失

只对“`lastKnownPos` / `slotPositions` 所在区块已加载、实体却查不到”的成员处理：

| 成员 | 动作 |
|---|---|
| roster 敌人 | `SETTLE_LOST`：roster 移除、`remaining--`、若在追踪表则 `alive--`，再判胜 |
| roster 无槽位干员 | roster 移除（没有槽位可回收） |
| 槽位干员 | 沿用 `SlotTrackingRules.evaluate`（KEEP / LEFT / UNKNOWN）；`LEFT` 才进冷却 |

**区块没加载 ⇒ UNKNOWN ⇒ 什么都不做**。这条继续由现有 `SlotTrackingRules` 负责，不并入 roster 规则。
roster 条目的 `lastKnownPos` 缺失（旧档 / 从未观察）时同样按 UNKNOWN 处理；等它第一次加载、刷新实体表时补上位置，不要凭空结算。

### 5.4 开新局

`startRun` 是唯一允许“换代”的地方：

1. 记录侧：`runGeneration++`、清空 roster、**槽位复位为 READY**（D1 成立、没有预部署时）、重置计数/DP/波次进度/参与者；
2. 世界侧：**尽力**丢弃已加载的本关实体（它们已经无主，丢不掉也会在加入时被丢）；
3. 之后才允许生成第一批敌人。

“先换代、再清场、最后生成”的顺序保证：即使世界侧清场失败，旧实体也已经失去所有权。

### 5.5 暂停 / 关服

- 暂停：保留 roster，立即 flush（保证重启可恢复同局）；
- **PAUSED 仍允许玩家主动部署/撤退**（D1 已确认）：部署扣 DP、占槽位，实体创建即 `paused=true`；撤退退款、进冷却，冷却冻结到 RUNNING。**被动 DP 回复、实体 tick、冷却推进仍然暂停**；
- 关服：`ServerStoppingEvent` 先暂停并 markDirty，随后世界保存；roster 随记录一起落盘；
- 强杀：roster 可能是旧快照 → 载入时 `RUNNING→IDLE`，清空 roster，世界实体全部无主 → 加入时丢弃。

### 5.6 结束 / 重置 / 清理

- 结束（VICTORY/DEFEAT）：**不改 roster、不改计数**；清理任务负责物理清除；
- 清理成功：释放格子、清 `structureDirty`、收尾盒子；**仍然不碰 roster/计数**；
- 重置：清空 roster、计数归零、槽位回 READY（卡组保留）；
- 直接 `/ap start`（结束态 → 下一局）：走 §5.4。

> “清理不碰 roster/计数”是刻意的：结束态的计数已经冻结，清理只负责世界；让清理改计数会把“物理清除”和“逻辑结算”耦合成两套时序。

### 5.7 冲突偏向

1. **所有权优先于计数**：无主实体一律丢，哪怕它“看起来”能让计数对上；
2. **可见性只用于结算，不用于认领**：区块没加载 → UNKNOWN，不动；区块加载且实体不在 → 结算丢失；
3. **宁可丢，不可认**：所有不确定情况默认丢弃并留日志。

### 5.8 参与者与操作权限（D2 已确认：严格）

三个概念必须分开，目前代码把它们混用了：

| 概念 | 现状 | 应该负责什么 |
|---|---|---|
| `participants` | `LevelRecord` 里持久化的 UUID 列表；`/ap start` 时写为“全服在线玩家”（`BattleSession#onlinePlayerIds`） | **暂停/恢复 + 操作权限**：任一参与者不在关卡维度 → AUTO 暂停；全部回来 → AUTO 恢复；`/ap resume` 用它检查；非空时只有参与者能部署/撤退 |
| `presentPlayerIds` | 每次判定时现算的“当前在关卡维度的玩家” | 只作为暂停判定的输入，不落盘 |
| 操作权限 | 已统一：部署/撤退都走 `canOperate`（状态 + 维度 + 参与者）；DP 发放走 `isPermitted`（开局切换 RUNNING 之前） | 谁可以部署/撤退、谁可以花 DP |

现状的后果（P1-7）：中途加入者能部署、不能撤退；而参与者名单永远停在开局那一刻。

**D2 已确认：`participants` 同时决定操作权限**（将来接入队伍系统；当前不追求完整）。落地规则：

- `participants` 保持“开局冻结”；中途加入者是**旁观者**（能看不能动），不塞进名单——否则他退出会触发 AUTO 暂停；
- 单一判定 `canOperate(player)` = `状态 ∈ {RUNNING, PAUSED}` + `玩家在关卡维度` + （`participants` 为空 或 `participants` 含该玩家）；**部署与撤退都走它**；DP 发放走 `isPermitted`（开局给初始 DP 时状态还没切到 RUNNING）；
- **空名单是测试/控制台豁免**：与 `PauseRules` 的“空名单不设门”同构——控制台起局、无队伍系统时，任意在场玩家可操作；这是给 AutoJS 测试留的口子，不引入第二套规则；
- 非参与者不发独立模式 DP、不推 DP；共享模式可看共享池但不能花；
- op 测试后门 `/ap deploy debug` 豁免参与者检查，但同样只能在 RUNNING/PAUSED 使用（P1 起非活跃加入即丢）且必须写 roster。

---

## 6. 变更 API

> 原则：一个逻辑动作 = **一次记录变更**（单线程内天然原子）+ 明确的世界副作用顺序。
> 记录侧操作放在 `battle`（可 selftest），世界副作用由 `runtime` 编排。

| 操作 | 前置 | 记录变更（一次） | 世界副作用 | 顺序 / 失败 |
|---|---|---|---|---|
| `startRun` | `canStart`、未阻塞、配置完整、波次可开局 | 代际++、状态 RUNNING、计数/DP/波次/参与者/快照、清 roster、槽位 READY | 尽力丢本关已加载实体 | 先记录，后清场，最后生成 |
| `queueEnemies(n)` | RUNNING | `remaining += n`、`pending += n` | — | 纯记录 |
| `spawnEnemy` | RUNNING、生成点/门有效 | roster 加、`alive++`、`pending--` | 创建实体（levelId/gen/def/path）→ `addFreshEntity` | 先建实体，后一次记录提交；创建失败走 `pending-- / remaining--` |
| `settleEnemy(cause)` | 实体已死亡/到门/丢失 | roster 减、`remaining--`；若在追踪表则 `alive--` | 死亡/到门由原版与现有逻辑处理 | 世界先发生，记录后结算；崩在中间 → 加载后按丢失结算 |
| `deploy(player, slot, defId)` | RUNNING / PAUSED、`canOperate(player)`、槽位 READY、`canAfford`、格子合法 | 槽位 ON_FIELD + 扣 DP（同一次） | 创建干员实体（`paused = isPaused()`）→ add | 实体成功后才提交；失败不扣钱；PAUSED 下不回复 DP |
| `retreat(player, slot)` | RUNNING / PAUSED、`canOperate(player)`、ON_FIELD | 槽位冷却 + 退款 + 清位置（同一次） | 丢弃实体；区块未加载则拒绝 | 先确认实体可定位，再提交；PAUSED 下冷却冻结到 RUNNING |
| `pause(cause)` / `resume()` | 状态匹配 | 状态、pauseCause | 实体 `paused` 投影 | 立即 flush |
| `finish(outcome)` | RUNNING | 状态、清理意图（box+dirty，先落盘） | 清理任务从下一 tick 开始 | 先意图后世界 |
| `cleanupSucceeded` | 任务成功 | 释放格子、`dirty=false`、盒子收尾 | — | 三样同一次 flush |
| `reset` | 未被清理阻塞 | 清 roster/计数/槽位/DP/波次，状态 IDLE | 尽力丢本关已加载实体 | 先记录，后清场 |
| `registerOwnership` / `unregisterOwnership` | 内部 | roster 增删 | — | 只允许上面这些操作调用 |

> **op 后门**（`/ap deploy debug`）是测试豁免：它不占槽位、不扣 DP，但**必须写 roster**（`kind=operator`）。P1 起它也必须在 RUNNING/PAUSED 使用——IDLE 生成会被拒绝，非活跃加入的实体会被立即丢弃。
> **槽位复位**：D1 已确认（IDLE 禁止部署）时，`startRun` 把槽位全部置 READY；若将来允许预部署，需改成“保留槽位，并给这些实体盖新代际”，不能只留槽位不换归属。

### 6.1 事务边界

- 记录变更**不得跨 tick 拆分**。多 tick 的操作（清理/填充）一律“先落意图，再分帧执行”。
- 一次逻辑动作里改多个字段，必须在同一个方法里改完，再统一 `markDirty()`；禁止“先改槽位、下一 tick 再扣 DP”。

### 6.2 顺序规则

1. **不可逆的方块写入：先落盘意图**（沿用现有铁律：`buildBox` + `structureDirty` 先写）；
2. **实体创建：先建实体，后提交记录**。崩在中间 → 实体无主 → 载入丢弃（安全方向）；
3. **实体删除：先删实体，后提交记录**。崩在中间 → roster 有记录、世界没实体 → 加载后按丢失结算；
4. **扣费与槽位同一次提交**，避免“扣了钱没占槽 / 占了槽没扣钱”；
5. **flush 点**：会话建立（有改动）、start、pause、stop、finish、cleanup 成功、reset。**不要**每次 spawn/死亡都同步 flush（P2-3）。

### 6.3 失败语义

所有操作返回结果枚举，不改“部分成功”：

- 世界侧失败（实体建不出来/加不进世界）→ 记录不提交，按生成失败/部署失败结算；
- 记录侧不可失败（单线程内存写）；若因坏档无法构造，整条记录 `unparsed`，不进入运行期；
- 需要“先做世界、后写记录”的操作，崩溃一律按 §7.3 的允许清单收敛；
- roster 满（4096）：敌人生成按生成失败结算（`pending-- / remaining--`）；部署/后门返回失败、不建实体、不扣 DP；**绝不把记录写成超限状态**。

---

## 7. 落盘与崩溃恢复

### 7.1 落盘“意图”，不落盘“进度”

- 清理/填充：`buildBox` + `structureDirty` + 任务参数（如果有）落盘；游标不落盘，重启重跑；
- 开新局：代际、计数、参与者、快照、DP 一次落盘；队列由 `pending` 重排；
- 实体：身份落 roster，位置/血量留实体 NBT。

### 7.2 flush 点

| 时机 | 原因 |
|---|---|
| 会话建立后（有改动） | 归一化、僵尸格释放、恢复清理意图 |
| `startRun` | 新代际与新计数必须先于生成 |
| `pause` | 跨重启恢复同局 |
| `ServerStoppingEvent` | 早于世界保存 |
| `finish` | 清理意图必须先落盘 |
| `cleanupSucceeded` | 格子/标记/盒子三样同一笔 |
| `reset` | 作废本局 |

> **P2 实施状态**：`startRun` / `pause` / `reset` 已接 `registry.flush()`；会话建立、`finish`、清理成功
> 沿用原有 flush；`ServerStoppingEvent` 由世界保存兜底。其余时间只 `markDirty()`。
> `flush()` 前会跑 `LevelRegistry.invariantIssues()`（全部记录），发现问题只 ERROR 日志、不阻断落盘。

其余时间只 `markDirty()`，交给 SavedData 的常规保存。

### 7.3 允许清单的自愈

| 崩溃点 | 世界 | roster | 载入后 |
|---|---|---|---|
| 实体已 add，记录未提交 | 有 | 无 | 无主 → 丢弃 |
| roster 已提交，实体未 add | 无 | 有 | 区块加载后按丢失结算 |
| 实体已死，记录未结算 | 无 | 有 | 区块加载后按丢失结算 |
| 记录已结算，实体仍存 | 有 | 无 | 无主 → 丢弃 |

**不需要两份完全相等，只需要双向收敛。**

---

## 8. 配置与本局快照（待确认）

`LevelDefinition` 是配置权威。当前只有 `runGate` 做了起局快照，`spawn`/`path`/`region`/`waves` 仍读实时配置（P2-1/P2-2）。

三种策略：

| 方案 | 做法 | 优点 | 缺点 |
|---|---|---|---|
| A（已确认） | 玩法配置**仅 IDLE 可改**；`runGate` 快照保留为兜底 | 最简单、与卡组/波次口径一致 | 推翻此前“不拦截配置写入”的决定 |
| B | 起局时快照 `spawn/gate/path/waves`；`region` 保持部署时读取 | 运行中也能改配置 | 路径/区域大时 NBT 变重；快照完整性要维护 |
| C（现状） | 实时读取 | 无改动 | 运行中改配置会影响进行中的一局 |

**D3 已确认选 A，并已实施**：玩法配置编辑（`/ap config setspawn|setgate`、`/ap region add|remove|fill|clear`、
`/ap path add|clear`）与卡组/波次/关卡文件一样仅 IDLE 可改；只读的 list/status/grid 不受门控。
权威架构先保证“已落盘字段有单一写入口”，`runGate` 快照保留为兜底；若将来改选 B，需要在 schema 13 里预留 `runSnapshot` 段。

---

## 9. 迁移计划

| 阶段 | 内容 | 是否升 schema | 验收 |
|---|---|---|---|
| P0 | 不变量检查器 + `/ap debug verify`（只读诊断） | 否 | 现有 435 条 selftest 不回归；能打印 INV 报告 |
| P1 | 代际接线：实体 NBT、创建时写代际、`startRun` 递增、加入时拒绝旧代 | 否（字段已在 10） | 崩溃/重置/无盒子场景不再被收编 |
| P2 | roster + 对账器 + schema 11 | 是（已实施） | 幽灵场景全绿；PAUSED 精确恢复；INV-1/2/3 成立 |
| P3 | 写入口收口：public setter → 命令式 API | 否 | `grep` 不到 runtime 直接改状态字段 |
| P4 | 配置/快照策略（可选） | 视方案 | 运行中改配置不再影响进行中的一局 |

> P1 可以先独立上线，它已经能关掉当前的幽灵路径；P2 才是“权威存储”的主体。两阶段都不需要区块重生。
>
> **实施进度（2026-11-13）**：P0 / P1 / P2 核心已落地——`LevelInvariants`、`/ap debug verify`、实体 `RunGeneration`、
> 开局代际递增、加入/接管按代际过滤、非活跃状态加入即丢；P2 新增 schema 11 `entities` roster、
> `LevelRecord#ownsEntity`（roster ∪ ON_FIELD 槽位）、生成/部署登记、`reconcileRoster` 丢失结算、
> INV-1 等式 `remaining == pending + enemyRosterCount`、D4（op 后门进 roster）、start/pause/reset 即时 `flush`。
> `compileJava` 通过，裸 JVM selftest **509/509**；实机覆盖同代无主实体丢弃、PAUSED 会话重建、硬杀后 PAUSED 恢复
> 与 roster 丢失结算。**P3 已起步**：运行/计数操作（startRun/resetRun/queueEnemies/spawn/settle/damageGate/tick）
> 已收进 LevelRecord，计数 setter 收成包内可见；结构任务盒子/在途标记也收成 begin/finish 同处写；
> DP / 蓝门收成 initialize/reset/write/accrue 与 initialize/damage；暂停原因收成 markPause/clearPause。
> 槽位位置/状态迁移也已收口；双客户端基础回归已完成（含断线重连 AUTO 恢复的 lostGraceTicks 修复），剩余风险集中在多关卡会话路由。
> 随机序列测试已补（12 组 × 60 步）。

---

## 10. 测试与验收

### 10.1 裸 JVM（`battle.Selftest`）

- roster 编解码：往返、负代际、上限、坏项 → `unparsed`；
- `ownedEntityIds()`：roster 与槽位不重叠；
- INV-1..12 的真值表（含“幽灵导致 `remaining < pending + enemyRosterCount`”的用例）；
- 参与者门：非参与者不可部署/撤退、不发 DP；空名单放行在场玩家；op 后门豁免；
- 对账纯规则的逐条真值表：非活跃/旧代/无主/槽位/无槽位；
- 操作序列：start → spawn → settle → pause → resume → finish → reset，每步断言不变量 + NBT 往返。

### 10.2 随机序列（已实施）

用假世界观察跑 `N` 组随机操作序列，每一步：

1. 应用一次记录变更；
2. 检查全部不变量；
3. NBT 往返一次，检查等值。

这是 P0/P1 里最缺的一层：多条运行期缺陷都是“状态机组合”问题，纯规则完全测不到。
**已实施**：`Selftest#testLevelRandomSequences`，12 组固定种子 × 60 步，覆盖 start/reset/queue/spawn/
settle/spawn-fail/gate；每步查 INV-1..12 与 NBT 往返。当前 509/509 全绿。

### 10.3 AutoJS 端到端

1. **PAUSED 无人 → reset → start**：旧实体不被接管，`alive == 0`；
2. **RUNNING 强杀 → 重启 → start**：同上；
3. **无盒子 DEFEAT → start**：同上；
4. **PAUSED 重启**：接管到同局实体，计数不变，无重复刷怪；
5. **胜利清理后**：roster/计数一致，下一局正常；
6. **非参与者**：中途加入的玩家不能部署/撤退；空名单（控制台起局）时在场玩家可以操作。

### 10.4 `/ap debug verify`

op 命令，打印：状态、计数、roster 摘要、槽位归属、INV 结果、未归属实体数。用于现场排查，不参与玩法。

---

## 11. 风险与未决问题

### 11.1 与 `AGENTS.md` 的冲突（已解决）

设计稿原先与 `AGENTS.md` 的“窗口内不丢弃晚加载实体”冲突。**P2 已同步修订**：`AGENTS.md` 现在写的是
“按 `levelId` + `runGeneration` + `ownsEntity` 接管；旧代 / 无主 / 非活跃状态加入的直接丢弃；窗口只负责
同代有主晚加载实体的追踪”。其余硬约束不变：`remaining` 唯一真值、`alive` 不落盘、状态只走 `applyState`、
`battle` 不依赖自有包。

### 11.2 已知风险

- **簿记漏一个入口**：合法实体被误丢（有日志）或 roster 多一条（下次加载自愈）。所有创建/移除必须走统一 API，并加断言。
- **NBT 体积与写放大**：roster 上限 4096；只 markDirty，不逐实体 flush。
- **PAUSED 的陈旧 roster**：区块永不加载时无法验证。它的 `remaining` 仍被计入，所以**可能卡住胜利**（与现有“敌人必须至少加载过一次”同源）；等它加载后结算，或 `/ap reset`。
- **多关卡同维度**：`discardOwnEntities` / `takeOverEntities` 已按"同维度已知记录"过滤：同维度其他有效关卡的实体**不接管、不删除**；本关、未知 levelId、无 levelId 的实体仍按旧逻辑清理。当前一维度一关卡布局下过滤恒 false，行为与旧版一致；
  真正多关卡还缺会话路由（每 ServerLevel 一个会话）、同维度 registry 1:1 模型与 buildBox 作用域，不能只靠这一层过滤。
- **区块重生**：如果删掉某区块，roster 里该区块的成员必须一并结算（否则 `remaining` 永远不为 0）。建议重生作为“作废本局”的操作：清 roster + 归零计数，而不是逐个结算。
- **实体独立存储**：到那一步 roster 就是存储本体；区块加载/删除不再影响归属，但需要自己负责实体的生成与 tick。

### 11.3 待确认决策

| 编号 | 决策 | 建议 |
|---|---|---|
| D1 | 玩家部署/撤退允许的状态 | **RUNNING + PAUSED（已确认）**；IDLE 禁止（关闭 P1-6）。PAUSED 下不回复 DP、不推进冷却/实体，但允许主动部署/撤退；op 后门同样仅限这两态 |
| D2 | participants 是否同时决定操作权限 | **B（已确认）：严格**。非空时只有参与者能部署/撤退、才发 DP；空名单（控制台/无队伍）按在场玩家放行；中途加入者是旁观者；op 后门豁免（见 §5.8） |
| D3 | 配置编辑策略（§8） | **A（已确认）：玩法配置仅 IDLE 可改** |
| D4 | op 后门干员归属 | **进 roster，`kind=operator` 无槽（已确认）** |
| D5 | roster 超限/坏项 | **已确认**：写入路径硬上限 4096（满了按生成失败/部署失败结算）；载入超限/坏项 → 整条记录 `unparsed`；**绝不截断**（截断会破 INV-1） |
| D6 | 是否保留 `slotPositions` | **已确认（保留）**：它是“区块加载 vs 实体消失”的唯一探针，roster 替代不了 |

---

## 附录 A：schema 13 字段清单

| 键 | 类型 | 说明 |
|---|---|---|
| `schema` | int | 13 |
| `entities` | List<Compound> | roster；每条 `uuid` / `kind` / `defId` / `generation` / `lastKnownPos` |
| `skills` | List<Compound> | 技能运行状态；每条 `uuid` / `skillId` / `activeUntilTick` / `cooldownUntilTick` |
| `decks[].skills` | List<String> | schema 13：Deck 每槽技能选择，与 defIds 等长 |
| `runGeneration` | long | 已有（schema 10） |
| （其余） | — | 不变 |

实体 NBT（不是记录）：

| 键 | 类型 | 说明 |
|---|---|---|
| `levelId` | UUID | 已有 |
| `runGeneration` | long | 新增；缺键 ⇒ 0 |

## 附录 B：现有代码到目标的映射

| 现有 | 目标 |
|---|---|
| `BattleSession#takeOverEntities` | `runtime.LevelReconciler`（按 roster/代际/槽位）；**P2 暂并入 BattleSession，独立类待 P3** |
| `BattleSession#onEntityJoined` | `runtime.LevelReconciler#onEntityJoined`；**P2 暂并入 BattleSession** |
| `BattleSession#reconcileSlotsWithTracking` | 保留；并入对账器调用链 |
| `battle.SlotTrackingRules` | 保留；作为槽位子规则 |
| `battle.LevelCellSync` | 保留；作为格子子规则 |
| `LevelRecord` 的 public setter | 收口为 §6 的操作 |
| `LevelRecord#beginRunGeneration` | 由 `startRun` 调用（当前零调用） |
| `DeployService` 的部署/撤退 | 调 `deploy/retreat` 操作，保持现有扣费/顺序规则 |

---

## 附录 C：一句话验收标准

> 在任何状态下重启，`levelId` 匹配但没有 roster/槽位/当前代际支撑的实体，**永远不会**被 `alive` 计数、阻挡、战斗或部署逻辑接纳；所有不变量在载入、开局、暂停、结束、重置后都成立。
