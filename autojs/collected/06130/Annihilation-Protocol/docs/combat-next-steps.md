# 攻击系统后续路线确认

> 状态：**阶段 1（链术）、阶段 2（AttackModifier）与阶段 3（ALL_BLOCKED）均已实现并验证**（2026-11-14）；当前停止点，后续内容需重新评估。
> 当前代码基线：40e7e39（普攻 B）+ 128cad6（远敌反例文档）+ 本轮链术/修正/ALL_BLOCKED 改动（未提交）。
> 本文确认接下来做什么、不做什么、每步的停止条件；阶段 4 及以后仍然后置。
> 关联：[combat-system-design.md](combat-system-design.md)、[combat-basic-attack-report.md](combat-basic-attack-report.md)。

## 1. 当前基线

已完成并验证：

- 伤害型普攻 SINGLE + SPLASH；
- 主目标：阻挡优先 → 蓝门水平距离 → 输入序；
- 溅射以主目标格为中心 3×3、默认 100%；
- 目标只来自当前 BattleSession 的 loadedEnemies；
- AttackOutcome 已区分 executed / applied / hitCount / damageDealt；
- operator_caster（单体）与 operator_splash_caster（扩散）并存；
- /ap selftest 523/523，实机单体、溅射、远敌反例均通过。

当前不做：链术、ALL_BLOCKED、元素、治疗/状态、推动、召唤、技能、关卡设计器接入。

## 2. 总体原则

1. **只做攻击模式原语，不做完整子职业内容**。链术是原语，不是“开始铺术师分支”。
2. **基础配置与运行时修正分离**：
   - OperatorDefinition 只保存基础 CombatProfile；
   - 每刀从“基础 profile + 当前 modifiers”解析出 effective AttackSpec；
   - 不把 effective spec 缓存进实体、关卡记录或存档。
3. **攻击配置不进入 LevelRecord / SavedData**。关卡 JSON 只引用 defId。
4. **不按职业/分支写 switch**；攻击模式是数据，不是类。
5. **每个阶段有停止点**：完成后汇报并等确认，不自动进入下一阶段。

## 3. 任务 1：链术管线验证（ChainSpike）

### 目标

用链术作为第二个多目标原语，验证现有目标选择、伤害结算、冷却与 AttackOutcome 是否足够通用。

### 范围

- 新增 ChainSpec：
  - maxJumps：额外跳跃次数（2 = 主目标 + 2 跳，共 3 个目标）；
  - jumpRadius：下一跳搜索半径，按格距离；
  - jumpFalloff：每跳伤害倍率；MVP 默认 1.0。
- AttackPattern 增加 CHAIN；
- AttackSpec 增加可选 ChainSpec；SINGLE/SPLASH 使用 NONE；
- 新增 operator_chain_caster：ARTS、RING_3X3、cost 14、maxJumps=2、jumpRadius=2、jumpFalloff=1.0；
- 链选择逻辑：
  1. 主目标沿用现有规则；
  2. 主目标吃第一跳；
  3. 从上一跳目标位置出发，在半径内找最近、未命中的敌人；
  4. 重复到 maxJumps 或找不到目标；
  5. UUID 去重；平局保持确定性；
  6. 候选只取当前 loadedEnemies，跳跃可打出主目标选择范围，但不跨关卡。

### 不做什么

- 不做链术的多种分支、元素连锁、弹道；
- 不做链术技能；
- 不做 ALL_BLOCKED；
- 不改 LevelRecord / schema；
- 不做客户端预测或新同步字段。

### 测试

纯逻辑：

- ChainSpec 参数校验；
- ChainRules 最近目标、半径边界、已命中排除、无目标停止、tie 稳定；
- AttackOutcome 命中 1/2/3 个目标；
- Selftest 从 523 增加到 532（新增 9 条链术测试）。

实机：

- 四只敌人放在 (0,1,0)、(2,1,0)、(4,1,0)、(10,1,0)；
- 链术师放在 (0,1,1)；
- 暂停定位后恢复；
- 断言前三只掉血，第四只满血；
- 状态保持 RUNNING。

### 验收与停止

- compileJava 通过；
- Selftest 全绿；
- 实机链术三连 + 范围外满血；
- 更新 testing 文档；
- **完成后停止**，不继续 ALL_BLOCKED / 元素 / 子职业内容。

### 实现结果（2026-11-14）

- 新增 ChainSpec、ChainRules、AttackPattern.CHAIN、AttackSpec.chain、CombatProfile.chain；
- 新增 operator_chain_caster（ARTS、RING_3X3、maxJumps=2、jumpRadius=2、jumpFalloff=1.0、cost=14）；
- compileJava 通过，/ap selftest 532/532；
- 专用服实测：四敌 (0/2/4/10,1,0)，链术师 (0,1,1)，前三只均 520/800，第四只 800/800，状态 RUNNING。

## 4. 任务 2：Ability / Modifier 契约小验证

### 目标

在继续铺内容前，验证“技能/临时修正”能否接入攻击系统而不改核心接口。只做契约验证，不做完整技能系统。

### 最小范围

- 定义 AttackModifier（或等价接口）：输入基础 AttackSpec，输出 effective AttackSpec；
- CombatSystem 在每刀解析时应用当前 modifiers；
- 做一个纯测试 spike：临时 +1 攻击范围，验证 TargetSelector 看到的是 effective range；
- 可选：一个只持续若干 tick 的临时范围修正，不接 SP/技能栏/UI。

### 不做什么

- 不做 SP/充能/技能按钮；
- 不做技能动画/客户端表现；
- 不做状态系统、Buff 叠层、元素；
- 不把 modifier 持久化到 LevelRecord；
- 不修改玩家卡组/槽位逻辑。

### 验收与决策

- 现有 523+ 测试不回归；
- modifier 能在不改 TargetSelector / HitShape / DamageRules 的前提下生效；
- 如果必须大改 AttackSpec/CombatSystem，先停下来更新设计，不继续加内容；
- 通过后做 ALL_BLOCKED；“技能触发一次攻击”留到技能系统设计阶段。

### 实现结果（2026-11-14）

- 新增 AttackModifier 接口与 RangeBonusModifier（+1 范围）；
- AttackRange 增加 expanded(radius)，AttackSpec 增加 withRange；
- OperatorEntity 增加纯运行期 attackModifiers 列表（不落盘，add/remove/clear）；
- CombatSystem 每刀从基础 profile 叠加 modifiers 得到 effective AttackSpec，并用它选目标和结算；
- Selftest **546/546**；
- 本轮只做纯逻辑契约 spike，没有实机施加临时 modifier；范围 +1 的 3×3/5×5 与 CHAIN/伤害保持由 Selftest 覆盖。
- **完成即停止**，不继续 ALL_BLOCKED。

## 5. 任务 3：ALL_BLOCKED（已决定）

任务 2 通过后做 ALL_BLOCKED：

- 在 TargetSelector 上增加 blockedBySelf 全选；
- 新增 AttackPattern.ALL_BLOCKED，并复用现有伤害/冷却管线；
- 为推击手/多目标攻击做前置；
- 不做推动本身，推动仍等 Displacement。

“技能触发一次攻击”**不在本轮做**：它会牵出 Action/Ability 的激活语义，应该和完整技能系统一起设计，避免现在固化。

### 实现结果（2026-11-14）

- AttackPattern 增加 ALL_BLOCKED；
- AttackSpec.allBlocked / CombatProfile.allBlocked；
- TargetSelector.selectAllBlocked：只选 blockedBySelf，按蓝门距离升序，同距保输入序；
- CombatSystem 一次攻击所有 getBlocker()==operator 的存活敌人；无阻挡目标不算一次攻击；
- 新增 operator_all_blocked（blockCapacity=3、PHYSICAL、cost=14）；
- Selftest **551/551**；
- 专用服实测：三只敌人全部 blocked、均 360/800，operator 的 blockedEnemies=3，状态 RUNNING。

## 6. 明确后置

- 术师/特种/医疗/辅助等完整子职业内容；
- 元素 EP/爆条与 MC 效果映射；
- 治疗、护盾、Buff/Debuff；
- 推动/拖拽及重量/碰撞/路径；
- 召唤物、陷阱、弹道；
- 技能/SP/天赋；
- 关卡设计器与攻击系统的耦合；
- 同维度多关卡。

## 7. 顺序与停止点

| 阶段 | 产出 | 停止条件 |
|---|---|---|
| 1 | ChainSpec + CHAIN + operator_chain_caster + 测试 | 已完成（2026-11-14），实机三连通过，停止 |
| 2 | AttackModifier 契约 + 一个范围修正 spike | 已完成（2026-11-14），546/546，停止 |
| 3 | ALL_BLOCKED | 已完成（2026-11-14），551/551，停止 |
| 4 | 子职业/元素/推动等内容 | 等技能与设计器模型稳定后再评估 |

## 8. 风险

- 链术跳数/半径/衰减的具体数值是内容决策，MVP 先给 2/2/1.0，后续可调；
- 技能可能要求攻击前摇/弹道/多段，任务 2 的 modifier 契约只验证“修正”，不验证“延迟命中”；
- 如果任务 2 发现 AttackSpec 需要拆成 Action + Delivery，先改设计文档，再继续内容；
- 关卡设计器如果将来要覆盖单位攻击配置，必须另建“关卡修正层”，不能写进 OperatorDefinition。

## 9. 已确认（2026-11-14）

1. 链术 MVP 采用 maxJumps=2、jumpRadius=2、jumpFalloff=1.0。
2. 任务 2 的 modifier 先做“临时攻击范围 +1”。
3. 任务 2 通过后做 ALL_BLOCKED；“技能触发攻击”留到技能系统设计阶段。

> 任务 1 可以立即开始；任务 2 按“范围 +1”执行。
