# 技能系统最小方案（设计稿）

> 状态：**基础版已实现并验证**（2026-11-15）。目标：技能触发 + 攻击修正 + 调试命令；不做 UI、SP、技能动画、客户端同步。
> 关联：[combat-next-steps.md](combat-next-steps.md)、[combat-system-design.md](combat-system-design.md)。

## 1. 范围

本轮做最小闭环：

1. 注册一个调试技能；
2. 通过调试命令施加到场上干员；
3. 技能持续期间修改攻击范围；
4. 到期自动移除，进入冷却；
5. **技能状态随关卡持久化**，重启后恢复；
6. 暂停冻结、reset 清空、死亡/撤退清除。

### 不做

- 不做技能栏/按钮/图标/UI；
- 不做 SP、充能、手动/自动施放、技能等级；
- 不做技能动画、音效、客户端同步；
- 不做技能触发独立攻击、替换普攻、多段/弹道；
- 不做完整子职业内容；
- 不把技能配置写进 LevelDefinition / LevelJson。

## 2. 数据模型

### SkillSpec（battle，纯数据）

    SkillSpec
      id: String
      durationTicks: int
      cooldownTicks: int
      modifiers: List<AttackModifier>

- durationTicks > 0；
- cooldownTicks >= 0；
- modifiers 不可变、至少一个；
- 本轮只装 RangeBonusModifier(1)；
- 不包含目标选择、动画、UI、SP。

### SkillRegistry（battle，静态表）

    debug_range_up:
      durationTicks = 40   (2 秒，便于测试)
      cooldownTicks = 60  (3 秒)
      modifiers = [RangeBonusModifier(1)]

### LevelSkillState（LevelRecord 持久化）

每个干员最多一条：

    LevelSkillState
      entityId: UUID
      skillId: String
      activeUntilTick: long
      cooldownUntilTick: long

语义：

- 时间基准是 LevelRecord.levelTicks，**不是墙钟**；
- activeUntilTick > levelTicks：技能生效中；
- activeUntilTick == 0 && cooldownUntilTick > levelTicks：冷却中；
- 两个截止都 <= levelTicks：条目可删除；
- 同一 UUID 只允许一条；
- 技能配置本身不落盘，只存 skillId，载入时从 SkillRegistry 解析。

### 为什么用截止 tick 而不是 remaining/cooldown 计数

- 暂停时 levelTicks 冻结，截止 tick 自然冻结；
- 重启后从 levelTicks 重算剩余，不需要每秒写盘；
- 干员区块未加载时，冷却仍按 levelTicks 推进，不会卡住；
- 只在施放、到期、冷却结束时写一次状态。

## 3. 持久化边界

LevelRecord 增加 skillStates 列表，schema 需要从 11 升到 12。

- 这是关卡运行态，不是 LevelDefinition 配置；
- 不进入 LevelJson；
- 不做旧 schema 兼容读取（项目未发布，按现有策略整条 unparsed）；
- 建议先用单独的 LevelRecord API 读写：setSkillState / removeSkillState / clearSkillStates，不直接改字段。

### 写入时机

- cast：写 activeUntilTick = levelTicks + duration，cooldownUntilTick = 0；立即 markDirty/flush；
- active 到期：清 active，写 cooldownUntilTick = levelTicks + cooldown；立即 flush；
- cooldown 结束：删除条目；markDirty；
- reset / start：清空技能状态；
- 死亡 / 撤退：删除该 UUID 的技能状态。

不需要每 tick 写盘；重启时用 levelTicks 与截止 tick 计算剩余。

## 3.1 实现时必须钉住的边界

1. **区块卸载 ≠ 离场**
   - 干员只是区块卸载：保留 LevelSkillState，不删除；
   - 干员死亡、主动撤退、roster/槽位对账判定 LEFT：删除 LevelSkillState，并移除已挂 modifier。
   - 撤退路径当前是 DeployService 先 discard、再 releaseSlotOf，不一定触发 LivingDeathEvent；必须显式清理技能状态。
2. **PAUSED 也要重新挂载 modifier**
   - 关卡 PAUSED 时 SkillRuntime 不推进时间，但干员被重新加载时仍要按 activeUntilTick 重新挂上 modifier；
   - 否则恢复 RUNNING 后第一刀会少范围。
3. **SkillRuntime 不能只遍历 loadedOperators**
   - 干员区块未加载时，记录仍要按 levelTicks 推进 active→cooldown→删除；
   - 已加载的干员才做 modifier 投影。
4. **RUNNING→IDLE 归一化时清空**
   - 现有 LevelLoadRules 会把 RUNNING 归一化为 IDLE；在归一化里清空 skillStates；
   - PAUSED 是唯一保留技能状态的载入状态。
5. **LevelTicks 是 int**
   - 截止 tick 可继续用 long，但计算时把 int 的 levelTicks 提升为 long；
   - deadline 不允许为负；载入时钳到 0。
6. **调试 status 的可见性**
   - operatorDefId 只能定位已加载干员；
   - 若实体未加载，status 仍应能列出 LevelRecord 里的记录（至少输出 entityId / skillId / 剩余 tick），否则重启后无法核对；
   - 实现时让 status 同时支持“按 defId 查已加载 + 列出全部持久状态”。

7. **技能状态必须仍属于本局**
   - 载入/对账时，skillStates 的 entityId 必须仍由 record 拥有：槽位 ON_FIELD 或 roster 成员；
   - “只是区块没加载”不在 loadedOperators 里，但只要仍被槽位/roster 拥有，就保留；
   - 已不属于本局的 UUID，直接丢弃技能状态；槽位/roster 的 defId 可用于 status 解析。
   - 这与“区块卸载保留、离场删除”是同一条所有权规则。

## 4. 运行规则

### 技能状态与实体投影

- LevelRecord.skillStates 是**持久化权威**；
- SkillRuntime 是运行期投影/控制器，不是第二份持久真值；
- 实体上的 attackModifiers 仍然只是运行期投影，不落盘；
- 实体重新加载时，SkillRuntime 根据 LevelSkillState 重新 apply modifier；
- 如果 entityId 不在 loadedOperators 中，状态继续按 levelTicks 推进；
- 实体加载后如果仍在 active 窗口，补挂 modifier；如果已在 cooldown，不挂。

### 施放

SkillRuntime.cast(operator, spec)：

- 只允许 RUNNING；
- 同一干员同时只能有一个 active skill；
- activeUntilTick > levelTicks 或 cooldownUntilTick > levelTicks 时拒绝；
- 成功时把 spec.modifiers 逐个 operator.addAttackModifier(...)；
- 写入 LevelSkillState（activeUntilTick = levelTicks + duration）；
- 立即落盘。

### tick

SkillRuntime.tick(session)：

- 只在 RUNNING 调用；
- 遍历 LevelRecord.skillStates：
  - active 且 activeUntilTick <= levelTicks：移除实体上已挂 modifiers；写 cooldownUntilTick；
  - cooldown 且 cooldownUntilTick <= levelTicks：删除条目；
- 对新加载的实体，按状态补挂/移除 modifiers；
- 顺序放在 CombatSystem.tick 之前：到期技能先移除范围，再结算攻击。

### 暂停 / 重置 / 死亡 / 撤退 / 重连

- 暂停：levelTicks 不推进，SkillRuntime 不 tick；截止 tick 自动冻结；
- reset：clearSkillStates，并移除所有已挂 modifiers；
- 死亡/撤退：删除该 UUID 的技能状态，移除 modifiers；
- 重连（同一关卡会话/实体 UUID）：按 LevelRecord 恢复；
- **服务器重启时若关卡是 PAUSED**：PAUSED 会保留，技能状态按 levelTicks 恢复；
- **服务器重启时若关卡是 RUNNING**：现有架构会归一化为 IDLE；此时本轮建议清空 skillStates（本局已结束），不承诺 RUNNING 跨重启恢复。

> 已确认：第一版只保证 PAUSED 恢复；RUNNING 重启仍按现有 RUNNING→IDLE 策略清空。若将来要求 RUNNING 恢复，必须单独改关卡权威恢复策略。

## 5. 调试命令

只做调试入口，放在 /ap debug skill 下。

    /ap debug skill list
    /ap debug skill cast <operatorDefId> <skillId>
    /ap debug skill clear <operatorDefId>
    /ap debug skill status <operatorDefId>

行为：

- list：列出注册的 skill id、duration、cooldown；
- cast：对当前会话中所有该 defId 的 loaded operator 施放；返回成功/拒绝数量；
- clear：删除这些干员的 LevelSkillState，并移除 modifiers；
- status：无参时列出全部持久状态；带 operatorDefId 时查已加载干员；显示 active/cooldown、剩余 tick。

命令输出需要 lang 键；调试命令也遵守用户可见文本走 lang 的约定。

## 6. 与攻击系统的接线

已经具备：

- CombatSystem.effectiveAttack(operator) 每刀从基础 CombatProfile 叠加 attackModifiers；
- OperatorEntity.addAttackModifier/removeAttackModifier/activeAttackModifiers；
- RangeBonusModifier 只替换 AttackSpec.range，保留模式/伤害/ChainSpec。

因此技能不直接改 CombatSystem 的目标选择或伤害逻辑，只添加/移除 modifier。

### 已知边界

- ALL_BLOCKED 不使用 AttackRange，所以范围 +1 对它是 no-op；预期行为；
- 技能只影响选目标范围，不改变攻击间隔、伤害、目标数；
- 如果将来要做“技能触发一次攻击”，需要另做 Action/Ability 层，不在本轮；
- 一个干员同时只能有一个 active skill；不做叠层。

## 7. 载入/校验

- LevelRecord 载入时解析 skillStates；
- skillId 找不到：丢弃该条并 WARN，不让整关 unparsed（技能不是关卡结构）；
- UUID/数值非法：丢弃该条并 WARN；
- 同一 UUID 重复：保留第一条并 WARN；
- activeUntilTick/cooldownUntilTick 为负：按 0 处理；
- 载入后由 SkillRuntime 统一归一化 active/cooldown/过期。

## 8. 测试计划

### 纯逻辑

- SkillSpec 参数校验：duration>0、cooldown>=0、modifiers 非空；
- SkillRegistry 能取到 debug_range_up；
- LevelSkillState 编解码往返；
- 截止 tick 计算：active/cooldown/过期；
- 重复/未知 skillId/非法数值的丢弃策略。

### 实机（专用服 + AutoJS/命令）

1. 部署 operator_guard（SINGLE）在 (0,1,1)，敌人在 2 格外；
2. cast debug_range_up：状态 active，敌人开始掉血；
3. 暂停：remaining 不减少；恢复后继续；
4. **重启服务端（PAUSED）**：重新载入后 active/cooldown 与重启前一致；
5. 到期后进入 cooldown，再到期清除；
6. reset 后 skillStates 清空；
7. 撤退/死亡后对应条目删除；
8. ALL_BLOCKED 对范围 +1 no-op。

### 验收

- compileJava 通过；
- /ap selftest 现有 551 不回归，新增技能/持久化测试；
- 实机重启恢复通过；
- 不引入 UI/网络字段；
- schema 升级与文档同步。

## 10. 实现结果（2026-11-15）

- 新增 battle：LevelSkillState、SkillSpec、SkillRegistry（debug_range_up = 40/60/RangeBonusModifier(1)）、SkillRules（active→cooldown→删除纯状态机）；
- LevelRecord schema 11→12，新增 skillStates 持久化段；
- 新增 runtime SkillRuntime：LevelRecord 为持久权威、实体 attackModifiers 为投影；
- BattleSession：castSkill/clearSkill/clearSkillState、RUNNING tick、PAUSED 重挂、start/reset/归一化/死亡/撤退/对账 LEFT/追踪丢失清理；
- 新增 /ap debug skill list|cast|clear|status 与中英文 lang；status 读取不触发 ensureSession；
- Selftest 579/579（含 SkillRules/归一化/范围档/多技能选择）；
- 专用服实测：
  - cast 成功后记录 debug_range_up，status 显示 active；
  - 暂停后停止服务端再启动：PAUSED 恢复，active 剩余 40 tick；
  - 恢复后到期转 cooldown，cooldown 结束后记录删除；
  - 未加载干员时状态仍按 levelTicks 推进。
- 范围 +1 已补自动回归（scripts/skill-range-regression.mjs）：基础范围外敌人 HP 保持 800，cast 后降到 580，operator 挂 1 个 modifier；脚本实机 PASS。
## 9. 需要你确认的问题

1. 技能状态持久化采用 LevelRecord.skillStates（当前 schema 13，随 Deck 选择一起升级）是否可以？
2. 服务器重启时若关卡是 RUNNING，按现有架构归一化为 IDLE 并清空技能状态，是否可以？如果要求 RUNNING 恢复，需要改关卡恢复策略。
3. 技能状态按实体 UUID 绑定，撤退/死亡/重置即删除，是否符合预期？
4. 范围技能对 ALL_BLOCKED 是 no-op，是否可以？
5. debug_range_up 仍用 2 秒/3 秒短参数测试，是否可以？

> 以上均已确认并落地；本节保留为决策记录。
