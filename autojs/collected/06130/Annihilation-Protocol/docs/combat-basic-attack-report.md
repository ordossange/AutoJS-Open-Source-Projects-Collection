# 普攻 B 方案实施报告

> 状态：基础版已实现（2026-11-14）。范围：伤害型普攻，单体 + 溅射，先让扩散术师跑通。
> 关联设计稿：[combat-system-design.md](combat-system-design.md)。现有实现：[CombatSystem.java](../src/main/java/org/lingZero/runtime/CombatSystem.java)、[OperatorDefinition.java](../src/main/java/org/lingZero/entity/OperatorDefinition.java)、[Definitions.java](../src/main/java/org/lingZero/entity/Definitions.java)。

## 1. 范围确认

本轮按 B 执行：

- 只做伤害型普攻；
- 支持 SINGLE（单体）与 SPLASH（溅射）两种攻击模式；
- 第一个真实用例是扩散术师：选中主目标后，对主目标周围单位造成溅射伤害；
- 医疗/辅助的普攻（治疗、上 Buff）不进本轮；
- 元素、EP/爆条、状态、推动/拖拽、召唤、弹道、技能/SP 只保留接口，不实现。

### 明确不做

- 链术、ALL_BLOCKED、直线/锥形攻击本轮不做；
- 元素伤害不参与结算，但保留 elementId / 元素抗性模型；
- 不做 Displacement 的重量/碰撞/路径；
- 不做 Ability/Summon/Projectile；
- 不改关卡存档 schema。

## 2. 结果模型

本轮最终结构：

    CombatProfile
      └─ basicAttack: AttackSpec
           ├─ AttackPattern: SINGLE | SPLASH
           ├─ AttackRange（选主目标的范围）
           ├─ HitShape（溅射命中形状）
           ├─ Delivery（本轮固定 INSTANT）
           └─ DamagePacket

未来接口位：

- CombatProfile.abilities：空列表，留给技能/召唤；
- EffectBundle：本轮只有伤害，状态/位移/治疗留空接口；
- ElementState、元素抗性：只保留模型与字段，不接战斗结算；
- Displacement：类型保留，不实现。

## 3. 行为规则

### 3.1 目标选择

- 候选集合只来自当前 BattleSession.loadedEnemies；
- 不查询同维度其他关卡、不查询全局实体；
- 主目标优先级保持现有规则：
  1. 阻挡者是自己的敌人优先；
  2. 其余按到蓝门的水平距离升序；
- SINGLE 取排序后的第一个；
- SPLASH 先选主目标，再取以主目标格为中心的 HitShape 内所有存活敌人；
- 溅射集合包含主目标，按 UUID 去重，按固定顺序结算，保证可复现。

### 3.2 溅射形状

MVP 默认：

- 以主目标格为中心的 3×3 水平范围（含主目标）；
- 所有命中目标 100% 伤害，不做距离衰减；
- 形状、衰减系数做成配置项，后续可换；
- 溅射可以打到主目标选择范围（AttackRange）之外的敌人——这是设计意图，不是 bug。

### 3.3 伤害

- 沿用 DamageRules 的物理/法术/真实结算；
- DamagePacket 预留 elementId、attackType、canKill、isEnvironment；
- 本轮元素不参与公式，元素抗性字段只保留，不接 DamageRules；
- 每次命中仍走现有 hurt() 与无敌帧配置。

### 3.4 攻击结果与冷却

AttackOutcome 必须区分：

    executed      是否算一次攻击
    applied       是否有目标被实际命中/生效
    hitCount      命中目标数
    damageDealt   总伤害

规则：

- afterAttack() 由 executed 决定，不由 damageDealt > 0 决定；
- 当前 strike 返回“是否造成伤害”的语义必须改掉，否则 DEF 高于 ATK 时会出现“不进入冷却、每 tick 重复打”；
- 本轮没有无伤害攻击，但仍先把语义修正确，方便后续特种。

## 4. 代码改动清单

### 新增（battle 层，纯逻辑优先）

1. AttackPattern：SINGLE / SPLASH。
2. HitShape：以命中中心为原点的相对偏移集合（MVP 3×3）。
3. TargetSelector：接收 runtime 构造的 TargetCandidate 视图（uuid / blockedBySelf / distanceToGateSq），输出主目标；本轮阻挡优先 + 蓝门距离。battle 层不直接依赖 EnemyEntity，避免破坏分层。
4. DamagePacket：伤害类型、攻击类型、元素占位、canKill/isEnvironment。
5. AttackOutcome：executed/applied/hitCount/damageDealt。
6. CombatProfile + AttackSpec：基础普攻配置与未来 abilities 空位。

### 修改

1. OperatorDefinition：追加 CombatProfile 组合字段；旧构造器给默认单体 profile，避免所有调用点一起改。
2. Definitions：
   - 近卫保持 SINGLE + PHYSICAL；
   - 术师保持 ARTS，但可切到 SPLASH 作为首个用例；
   - 是否保留原有的单体术师与新增“扩散术师”两个定义，按实际内容决定。
3. CombatSystem：
   - 收集候选 → TargetSelector 选主目标；
   - AttackPattern.SINGLE 走现有单体路径；
   - AttackPattern.SPLASH 用 HitShape 收集命中集合；
   - 对每个目标应用 DamagePacket；
   - 用 AttackOutcome.executed 触发 afterAttack()；
   - 保持服务端权威与 DamageRules。

### 不新增

- 不改 LevelRecord / schema；
- 不新增元素状态存档；
- 不新增客户端同步字段；
- 不新增技能/召唤/位移运行时代码。

## 5. 元素抗性保留方式

本轮不实现元素，但不要把设计堵死：

- DamagePacket 保留 elementId（NONE 默认）；
- CombatProfile 或目标属性接口预留 elementResistance 查询位；
- ElementState 只定义接口/占位，不挂到实体 tick；
- 未来实现顺序：元素伤害包 → EP 条 → 爆条 → 爆条效果（可映射 MC MobEffect 或自定义 StatusEffect）；
- 元素抗性不参与本轮物理/法术公式，避免出现“字段存在但语义半激活”。

## 6. 测试计划

### 纯逻辑（battle，/ap selftest）

- TargetSelector：阻挡优先、蓝门距离排序、空候选、单候选；
- HitShape：中心格、3×3 边界、去重、空集合；
- AttackOutcome：命中 0/1/N 个目标时 executed/applied/hitCount 正确；
- DamagePacket：物理/法术/真实仍走原公式；
- 元素字段默认 NONE 时不影响结算。

### 实机（AutoJS，服务端）

- 生成两个相邻敌人 + 一个远处敌人；
- 扩散术师攻击主目标；
- 断言主目标与相邻敌人掉血，远处敌人不掉血；
- 断言只从当前关卡候选集合取目标（切到另一关/另一维度不命中）；
- 断言攻击后进入冷却，不会同 tick 重复出手；
- /ap selftest 保持全绿（当前 509，新增用例后更高）。

## 7. 验收标准

1. 现有近卫单体攻击行为不变；
2. 扩散术师能对主目标 + 3×3 内敌人造成伤害，远处目标不受影响；
3. afterAttack 由 executed 驱动，不再依赖 damage > 0；
4. 目标只来自当前关卡会话；
5. compileJava 通过，/ap selftest 全绿；
6. 没有引入元素/状态/位移/技能运行时代码。

## 8. 风险与默认值

- 溅射范围/衰减：MVP 先定 3×3、100% 伤害；如果后续要按方舟真实范围或衰减，只改 HitShape 配置，不改管线。
- 术师定义：已保留 operator_caster（单体）并新增 operator_splash_caster（扩散，cost=14）；两者共用实体类型，靠 defId 区分。
- 旧构造器兼容：OperatorDefinition 加字段后保留兼容构造器，避免 Definitions 之外的调用点被迫改。
- 伤害被吞：现有 hurt() 受无敌帧/暂停影响；AttackOutcome.applied 以实际命中为准，executed 仍应触发冷却，避免卡攻。

## 9. 后续顺序

1. B：单体 + 溅射（本轮）。
2. 链术 / ALL_BLOCKED（下一轮）。
3. 元素 EP/爆条 + MC 效果映射。
4. 治疗/状态/护盾。
5. 推动/拖拽/召唤/技能。

## 10. 实现结果（2026-11-14）

- 新增 battle 层：AttackPattern、AttackType、ElementType、DamagePacket、HitShape、TargetSelector、AttackOutcome、AttackSpec、CombatProfile。
- OperatorDefinition 改为基础属性 + CombatProfile；旧构造器/旧访问器保留。
- Definitions 新增 operator_splash_caster（ARTS、3×3 溅射、cost 14），operator_caster 保持单体。
- CombatSystem 改为单目标/溅射两条路径；干员 afterAttack 由 executed 驱动；目标只从当前会话 loadedEnemies 取。
- Selftest 新增 testAttackPipeline，共 **523/523** 通过；compileJava 通过。
- 专用服实测：单体只打一只（240/800），溅射两只均掉血（240/800、520/800）。
- 远敌反例已补测：两只近敌在 `(0,1,0)`、一只远敌在 `(20,1,0)`，术师在 `(4,1,1)`；
  近处两只 `240/800`、远处 `800/800`，3×3 不误伤。
- 未提交。
