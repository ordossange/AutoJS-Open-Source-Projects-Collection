# 攻击系统扩展设计（研究稿）

> 状态：**研究/设计稿，未实现**（2026-11-14）。本文用于确认现有攻击骨架能否覆盖术师、特种等未来需求，并给出修改方案。
> 现有实现：[CombatSystem.java](../src/main/java/org/lingZero/runtime/CombatSystem.java)、[OperatorDefinition.java](../src/main/java/org/lingZero/entity/OperatorDefinition.java)、[DamageKind.java](../src/main/java/org/lingZero/battle/DamageKind.java)、[AttackRange.java](../src/main/java/org/lingZero/battle/AttackRange.java)。

## 1. 结论

**需要调整，但不是推翻重写。**

现有 `CombatSystem` 是一个很好的“单目标基础攻击”垂直切片，但它把四件事绑死了：

1. 一次攻击只选一个目标；
2. `strike` 返回“是否造成伤害”，并据此决定冷却/动画；
3. 攻击定义是 `OperatorDefinition` 的扁平位置参数；
4. 伤害只有物理/法术/真实三种，没有元素、治疗、状态、位移。

术师溅射/连锁、元素爆条、特种推动/拖拽、医疗/辅助/召唤都无法在不改核心语义的情况下接入。建议升级为**数据驱动的 CombatAction 管线 + 独立的元素/状态/位移/Ability 层**，保留现有 `AttackRange`、`DamageRules`、服务端权威与纯逻辑测试。

### 1.1 当前决策（2026-11-14）

- 范围：当前只做普攻；技能/SP/召唤/光环不实现，但 CombatProfile、EffectBundle 必须为它们留接口。
- 元素：允许与 Minecraft 效果结合；建议保留 EP/爆条，爆条时应用 MC MobEffect 或自定义状态，不直接把整个元素系统替换成药水效果。
- 推动：只保留 Displacement 数据结构与执行接口，不在本轮实现重量/碰撞/路径规则。
- 索敌：按关卡独立；只看当前 BattleSession 的本关候选单位，不查询同维度其他关卡或全局实体。

## 2. 联网核对到的事实

### 2.1 一次攻击本身就是“属性数据包”

PRTS 作战机制页说明：攻击在数据层包含**伤害类型（物理/法术/真实/治疗）**、**攻击类型（普通/溅射/Buff）**、是否可致死、是否环境伤害等属性；职业/分支与具体行为没有必然的代码对应关系。

来源：[PRTS：作战机制](https://prts.wiki/w/%E4%BD%9C%E6%88%98%E6%9C%BA%E5%88%B6)

因此 `DamagePacket` 方向正确，但字段至少要覆盖 `damageType / attackType / canKill / isEnvironment / source`，不能只用一个 `DamageKind`。

### 2.2 元素是 5 套独立 EP 条，不是一种伤害枚举

PRTS 元素页列出当前 5 种元素：

- 神经损伤（SANITY）
- 侵蚀损伤（WATER）
- 灼燃损伤（FIRE）
- 凋亡损伤（DARK）
- 狂躁损伤（ANGER）

每个单位每种元素独立记录 EP，默认最大值 1000（领袖敌人 2000），有元素抗性/回复/损伤倍率；EP 归零触发**元素损伤爆发（爆条）**，进入爆发冷却，并产生眩晕、减防、减抗、沉默、持续伤害等效果；同一单位可同时存在多套元素条。

来源：[PRTS：元素](https://prts.wiki/w/%E5%85%83%E7%B4%A0)

结论：**不能加一个 `DamageKind.ELEMENT` 就结束**，必须有 `ElementState` / `ElementDamage` / `ElementBreak`，并区分敌我爆条效果。

### 2.3 推击手/钩索师需要位移层

推击手的典型特性是“同时攻击阻挡的所有敌人，可以放置于远程位”，并通过攻击推动敌人；钩索师则拖拽敌人。

来源：

- [小米游戏中心：推击手见行者](https://game.xiaomi.com/viewpoint/1188277631_1650444036234_13)
- [百度百科：杏仁（钩索师）](https://baike.baidu.com/item/%E6%9D%8F%E4%BB%81/63394101)

结论：

- `AttackPattern` 需要 `ALL_BLOCKED`；
- 干员需要 `DeployPosition`（近战/远程）；
- 推动/拖拽是 `Displacement`，必须处理重量/力度/碰撞/路径/阻挡重算，不能写成 `hurt()` 附带效果。

### 2.4 术师分支覆盖多种攻击模式

术师分支包含中坚、扩散、链、轰击、秘术、阵法、驭械、本源、塑灵等，分别覆盖单体、溅射、连锁、召唤、元素等方向（不同版本会增减）。

来源：[百度百科：术师](https://baike.baidu.com/item/%E6%9C%AF%E5%B8%88/59475241)

结论：不要按 `Class`/分支写 `switch`；把攻击模式做成 `AttackPattern` 数据，同一分支也能有不同模式。

## 3. 现有方案的覆盖矩阵

| 需求 | 代表分支/单位 | 原方案需要的原语 | 覆盖情况 |
|---|---|---|---|
| 单体攻击 | 中坚术师、速射手、强攻手 | TargetSelector + SINGLE | ✅ |
| 溅射 | 扩散术师 | 主目标 + 目标周围 HitShape + 衰减 | ✅ 结构够，缺攻击类型 |
| 连锁 | 链术师 | CHAIN + 跳数/衰减/去重 | ✅ 结构够 |
| 攻击所有阻挡敌人 | 推击手 | ALL_BLOCKED + maxTargets | ⚠️ 需要显式模式 |
| 元素伤害/爆条 | 本源术师等 | ElementState + EP + ElementBreak | ❌ |
| 无伤害推动/拖拽 | 推击手/钩索师 | Displacement + 重量/碰撞/路径 | ❌ 需要独立移动层 |
| 治疗 | 医师/群愈师/行医 | 友方目标 + HealPacket | ❌ |
| 护盾/减伤 | 守护者/护佑者 | StatusEffect / 护盾 | ❌ |
| Buff/Debuff | 吟游者/削弱者/凝滞师 | StatusEffect + 持续时间/层数 | ❌ |
| 召唤物/浮游单元 | 召唤师/驭械术师 | Ability/Summon 独立实体 | ❌ |
| 陷阱 | 陷阱师/伏击客 | 可部署物 + 触发逻辑 | ❌ |
| 弹道/延迟命中 | 狙击/术师 | Delivery + HitEvent | ⚠️ 有概念，无实现 |
| 空中/隐匿/不可选中 | 狙击/术师 | Targetability 过滤 | ❌ |
| 多段/攻击速度 | 技能/天赋 | MultiHit + Status | ⚠️ 仅冷却 |
| 技能/SP | 绝大多数干员 | Ability 层 | ❌ 不属于攻击本身 |

### 3.1 原方案最关键的两个语义问题

1. **`strike` 把“造成伤害”当成“攻击成功”**  
   无伤害推动即使效果生效，当前也会返回 false，导致不进冷却、不播动画、每 tick 重复触发。必须把 `executed / applied / damageDealt` 分开。

2. **`OperatorDefinition` 不适合继续追加字段**  
   再追加 `splashRadius / element / pushDistance / chainCount / healTargets` 会变成几十个位置参数。应改成基础属性 + `CombatProfile` 组合。

## 4. 修订后的总体结构

~~~text
CombatAction（普攻，后续可复用于技能动作）
  ├─ TargetSelector
  │    ├─ side: ENEMY / FRIENDLY / SELF
  │    ├─ targetability: 地面/空中/隐匿/不可选中
  │    ├─ filters: 阻挡优先、路径进度、最低血量、未被阻挡……
  │    └─ maxTargets
  ├─ AttackPattern
  │    ├─ SINGLE
  │    ├─ SPLASH（主目标/自身为中心）
  │    ├─ CHAIN（跳数/衰减/去重）
  │    ├─ ALL_BLOCKED
  │    └─ LINE / CONE / AURA
  ├─ Delivery
  │    ├─ INSTANT
  │    ├─ PROJECTILE
  │    └─ WINDUP / MULTI_HIT
  └─ EffectBundle
       ├─ DamagePacket
       ├─ HealPacket
       ├─ StatusEffect[]
       └─ Displacement
~~~

- `CombatProfile` 属于干员定义：基础普攻 + 后续技能列表。
- `AttackSpec` 只是 CombatAction 的一种配置；不要把所有内容塞进一个 record。
- 纯逻辑部分放 `battle`（可被 `/ap selftest` 覆盖），世界副作用放 `runtime`。

### 4.1 DamagePacket

~~~text
DamagePacket
  damageType: PHYSICAL / ARTS / TRUE / ELEMENTAL / HEAL
  attackType: NORMAL / SPLASH / BUFF / ENVIRONMENT
  elementId: NONE / SANITY / WATER / FIRE / DARK / ANGER
  amount / multiplier
  canKill
  isEnvironment
  source
~~~

治疗不要走 `DamageRules` 的 DEF/RES 公式；可以用 `HealPacket`，或在 packet 中单独分支，但目标选择必须是友方。

### 4.2 ElementState / ElementBreak

~~~text
ElementState（每单位一份）
  per element:
    currentEp / maxEp
    resistance
    recoveryRate
    breakCooldown
    currentElement（按最低 EP 选择）

攻击命中
  → 结算普通伤害
  → 施加 ElementDamage
  → EP 扣减
  → 归零：ElementBreak
       → 按阵营取爆条效果
       → 眩晕/减防/减抗/沉默/持续伤害等
       → 进入爆发冷却
~~~

不要由 `CombatSystem` 直接写 EP；需要 `ElementRules`（纯逻辑）+ `ElementRuntime`（实体状态）。

### 4.3 StatusEffect / Heal / Displacement

- `StatusEffect`：Buff/Debuff、护盾、减伤、持续伤害、元素状态；有 duration/stack/source，独立 tick。
- `HealPacket`：友方目标、治疗量、受治疗加成，不走 DEF/RES。
- `Displacement`：direction/distance/force/weight/collision/path policy；执行后重新计算阻挡关系。
- 召唤物、陷阱、光环属于 `Ability/Summon`，不要塞进 `AttackSpec`。

### 4.4 元素与 Minecraft 效果结合

可以结合，但建议把 MC 效果放在爆条/状态表现层，不要把 EP 机制整个替换掉：

| 元素 | 方舟爆条语义 | MC 近似 | 注意 |
|---|---|---|---|
| 神经 | 眩晕 + 真实伤害 | 无原生眩晕；可 NAUSEA/高等级 SLOWNESS | 眩晕要自定义或组合效果，不能只靠减速 |
| 侵蚀 | 永久减防御 | 无“自定义 DEF”药水；WEAKNESS 只减攻击 | 需要自定义属性/状态，MINING_FATIGUE 不等价 |
| 灼燃 | 减法抗 + 法术伤害 | 着火 + WEAKNESS | 火 tick 与法抗无关，仍要自定义伤害包 |
| 凋亡 | 沉默/阻回 + 法术持续伤害 | WITHER + WEAKNESS | Wither 是 DoT，不提供沉默；可作爆条表现 |
| 狂躁 | 攻速提升 + 自伤 | HASTE/SPEED + 自伤 | HASTE 的攻速语义要确认与单位攻击间隔兼容 |

推荐：

- ElementState 保留 EP/抗性/爆条冷却；
- ElementBreak 通过 EffectBundle 应用 MC MobEffectInstance 或自定义状态；
- Wither 等原版效果只负责“可接受的近似表现”，不承担元素抗性/EP 归属；
- 若需要精确的“眩晕/减防/减法抗/沉默”，仍走自定义 StatusEffect；MC 药水效果只是可复用实现之一。

### 4.5 AttackOutcome

~~~text
executed      是否算一次攻击（动画/冷却）
applied       效果是否生效（推动/减速/标记）
damageDealt   伤害量（0 合法）
hitCount      命中数
healed        治疗量
effectsApplied
~~~

冷却由 `executed` 决定；无伤害推动可以 `executed=true, applied=true, damageDealt=0`。

## 5. 是否还有更优解

有，但不需要 ECS：

- **数据驱动 + 策略注册**优于“每个分支一个子类”或“每个干员一堆 if”；
- `CombatCore` 负责目标/命中/伤害，`AbilityRuntime` 负责技能/召唤/光环；
- 保留 `AttackRange`、`DamageRules`、`TargetingRules` 与服务端权威；
- `HitEvent` 作为弹道/延迟命中的统一入口；
- 纯逻辑测试覆盖 `TargetSelector` / `AttackPattern` / `DamageRules` / `ElementRules`。

不建议全量 ECS/事件总线：当前规模用组合 + 策略足够，过度抽象会增加调试成本。

## 6. 迁移顺序

1. **抽 `CombatAction` / `AttackOutcome` / `DamagePacket`**：迁移近卫/术师单目标，行为不变；补 `executed/applied` 语义。
2. **加 `TargetSelector` + `AttackPattern`**：单体、溅射、连锁、ALL_BLOCKED；用术师溅射做首个真实用例。
3. **加治疗/状态**：友方目标、`HealPacket`、`StatusEffect`；再做医疗/辅助。
4. **加元素**：先做一种元素（如灼燃）EP/爆条，再扩五种；不要一次做五种特效。
5. **加位移**：重量/力度/碰撞/路径/阻挡重算，再做推击手/钩索师。
6. **加 Ability/Summon/Projectile**：召唤物、陷阱、弹道、技能。

**建议现在做第 1、2 步**；元素/推动/召唤不要混在同一轮里做。

## 7. 已确认与待确认

### 已确认（2026-11-14）

1. 本轮按 B：伤害型普攻，先做单体 + 溅射，用扩散术师跑通；链术/ALL_BLOCKED 不进本轮。
2. 医疗/辅助的普攻（治疗、上 Buff）不进本轮；只做伤害型普攻。
3. 元素本轮不实现，但保留 ElementState、元素抗性、DamagePacket.elementId 等模型与接口；后续可走 EP/爆条 + MC 效果混合。
4. 推动/拖拽只保留 Displacement 接口，具体碰撞/路径/重量规则将来再做。
5. 索敌按关卡独立，只认当前 BattleSession 的本关单位。

### 本轮默认值（可调）

- 溅射形状以主目标格为中心的 3×3 水平范围（含主目标），具体形状做成可配置；
- MVP 默认所有命中目标 100% 伤害，不做距离衰减；后续可加 falloff；
- 主目标沿用现有优先级：阻挡者优先，其次按到蓝门的水平距离升序；
- 溅射目标只从当前会话的 loadedEnemies 中取，按 UUID 去重，保证确定性。

## 8. 参考

- [PRTS：作战机制](https://prts.wiki/w/%E4%BD%9C%E6%88%98%E6%9C%BA%E5%88%B6)
- [PRTS：元素](https://prts.wiki/w/%E5%85%83%E7%B4%A0)
- [百度百科：术师](https://baike.baidu.com/item/%E6%9C%AF%E5%B8%88/59475241)
- [小米游戏中心：推击手见行者](https://game.xiaomi.com/viewpoint/1188277631_1650444036234_13)
- [百度百科：杏仁（钩索师）](https://baike.baidu.com/item/%E6%9D%8F%E4%BB%81/63394101)

> 注：PRTS、百度百科、小米游戏中心均为第三方资料；本文只把它们作为机制参考，落地实现必须独立编写，不复制第三方代码/文案。
