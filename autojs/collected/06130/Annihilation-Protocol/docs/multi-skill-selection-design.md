# 多技能选择（方案 B）修改方案

> 状态：**核心已实现，最小 UI 已接但未实机点测**（2026-11-15）。
> 目标：每个玩家在关卡开始前，为自己的每个槽位选择该干员本局启用的一个技能；关卡 RUNNING/PAUSED 期间锁定；每个玩家独立。
> 关联：ability-system-design.md、level-authority.md、architecture.md。

## 1. 决策摘要

采用方案 B：按玩家 + 槽位选择，不是按 defId 全关统一。

- 同一玩家卡组里同一个 defId 占两个槽位时，两槽独立选择；
- 玩家 A 的 operator_guard 与玩家 B 的 operator_guard 可以选不同技能；
- 每个槽位本局只有一个选中技能；
- 同一时间仍只允许一个 active 技能，不做多技能同时生效；
- 选择发生在 IDLE 阶段；/ap start 时做一次完整校验并冻结运行期快照；
- RUNNING/PAUSED 期间不能改选择；
- 选择随 Deck 持久化，PAUSED 重启、掉线重连、撤退/再部署都不丢；
- 第一版只提供命令选择，不做技能选择 UI/网络面板；UI 作为第二阶段。

## 2. 数据模型

### 2.1 Deck 增加并行选择表

Deck 当前只有 defIds（槽位对应的干员定义）与 slots（槽位运行状态）。

新增：

- skillIds：与 defIds 等长的技能 id 表；空串表示该槽未选择。

选择放在 Deck 而不是 LevelSkillState 的原因：

1. 选择发生在部署前，此时没有实体 UUID；
2. 选择属于玩家/槽位，不属于某一次实体生命周期；
3. 撤退/再部署后选择应保留，而 LevelSkillState 按实体 UUID 且会被清除；
4. LevelSkillState 仍只表达已施放技能的 active/cooldown，不承担本局选哪个。

### 2.2 Deck API

    public String skillIdAt(int slot)          // 越界/空槽返回 ""
    public List<String> skillIds()             // 只读快照，长度 = slotCount
    public void setSkillId(int slot, String id) // "" 表示清除；trim；不在这里校验技能是否合法
    public void setDefId(int slot, String defId) // 若 defId 改变，同时清空该槽 skillIds

构造器：

    Deck(int slotCount)
    Deck(int slotCount, List<String> defIds, List<SlotState> slots)
    Deck(int slotCount, List<String> defIds, List<SlotState> slots, List<String> skillIds)

旧构造器保持兼容，skillIds 默认全部空串。Deck.setDefId 改变干员时清空选择，避免换了一个干员却沿用旧技能。

### 2.3 选择合法性不放进 Deck

Deck 是纯数据容器；它不依赖 SkillRegistry/Definitions，也不判断技能是否属于该干员。

合法性判断放在新的纯规则类 battle/SkillSelectionRules，由 runtime 注入允许清单：

    validate(Map<UUID, Deck> decks, Collection<UUID> participants,
             Function<String, List<String>> allowedSkillsForDef) -> List<String> errors

    effectiveSkill(String defId, String selectedSkillId, List<String> allowed)
    canEdit(LevelState state)  // 仅 IDLE

### 2.4 干员到可选技能清单

第一版不直接改 OperatorDefinition record（会波及构造器、网络与测试面），而是在 entity/Definitions 增加内容表：

    Map<String, List<String>> OPERATOR_SKILLS

    operator_guard: [debug_range_up, debug_range_big]
    operator_caster: [ ... ]

    Definitions.skillsFor(String defId) -> List<String>

技能 id 仍是字符串；Definitions 不依赖 battle.SkillRegistry，由 SkillSelectionRules / 启动校验统一解析。

为验证多选，必须先注册至少第二个测试技能，例如：

    debug_range_big:
      durationTicks = 40
      cooldownTicks = 60
      modifiers = [RangeBonusModifier(2)]

只给 operator_guard 配两个即可。

## 3. 持久化：schema 13

LevelRecord.CURRENT_SCHEMA 从 12 升到 13。

Deck NBT 当前是：

    decks: ListTag of {uuid, list: ListTag<String>}

改为：

    decks: ListTag of {
      uuid,
      list: ListTag<String>,     // defIds
      skills: ListTag<String>    // 与 list 等长；空串 = 未选择
    }

要点：

- 空表也写 skills，与 defIds 对齐；
- 载入时 skills 缺键按全空处理，不升级为整条 unparsed；
- 未知/空 skillId 原样保留，由启动校验/命令报错；不在 battle 载入层静默改选；
- schema 12 旧记录按项目策略整条 unparsed，不做兼容读取；
- decks 表仍是 per-player，天然满足每个玩家独立。

## 4. 运行期锁定

### 4.1 IDLE 才能选择

/ap skill select 只允许：

- 执行者是玩家；
- 关卡状态 IDLE；
- 槽位存在且非空；
- skillId 在该干员允许清单中。

RUNNING/PAUSED/VICTORY/DEFEAT 一律拒绝，复用现有 config_locked 风格 lang 文案。

### 4.2 开局校验与快照

/ap start（有参 start 与无参 startByWaves 两条路径）在真正 beginRun 之前做预检：

1. 取本次参与者 onlinePlayerIds()；
2. 对每个参与者的 Deck：
   - 空槽跳过；
   - 无技能干员跳过；
   - 只有一个可选技能：自动视为选中该技能，不强制玩家手动选；
   - 多个可选技能且未选择：错误；
   - 选择不在允许清单：错误；
3. 参与者之外玩家的 Deck 不参与校验；
4. 有任何错误：/ap start 失败，不改关卡状态、不换代、不落盘。

预检通过后，BattleSession 建一份运行期快照：

    Map<UUID, List<String>> runSkillSelections   // per player, per slot

启动后部署/触发都读快照，而不是直接读 Deck。即使 Deck 被其他路径误改，运行期选择也不会漂移。

- 快照在 start 时建立；
- PAUSED 会话重建时从 Deck 重建；
- reset / 非活跃状态载入时清空；
- 快照不落盘，避免同一事实两份真值；Deck 是持久化真值，快照是本局锁。

### 4.3 撤退/再部署

- 撤退只清实体上的技能 active/cooldown 状态；
- Deck.skillIds 与运行期快照保留；
- 再部署时同一槽位继续使用原选择。

### 4.4 暂停/重连

- PAUSED 下快照保留；
- 服务端重启 PAUSED：从 Deck 重建快照；
- 玩家掉线重连：Deck 与快照都在，不需要重新选；
- RUNNING 崩溃：现有 RUNNING 到 IDLE 归一化后，选择仍在 Deck 中，下一次 start 可重新校验。

## 5. 部署与实体绑定

### 5.1 槽位部署

DeployService.deploy(player, level, pos, slot) 已有 player + slot，不需要新增部署参数：

1. 读运行期快照的 selected skill；
2. 生成 OperatorEntity 时写入运行期字段 selectedSkillId；
3. 该字段不写 NBT，真值在 Deck；
4. 实体卸载后重新加载/接管时，按槽位归属从快照重新设置；
5. 死亡/撤退清理该实体运行期字段即可。

### 5.2 op 后门

deployByOperatorId 没有玩家/槽位，selectedSkillId 为空：

- 调试命令仍可显式指定技能；
- 正式技能入口应拒绝无选择的实体；
- 不为了后门伪造一个玩家槽位选择。

### 5.3 施放校验

保留两条路径：

- SkillRuntime.cast：底层施放，仍接受显式 SkillSpec（供测试/调试）；
- 正式入口 BattleSession.castSelectedSkill(operator)：
  - 取 operator.selectedSkillId；
  - 必须非空且属于该干员允许清单；
  - 必须等于当前选择；
  - 再调用底层 cast。

/ap debug skill cast 保持调试语义，可以绕过已选择校验；输出已有调试写警示。

## 6. 命令面

第一版只做命令，不做 UI。

    /ap skill list [slot]
    /ap skill select <slot> <skillId>
    /ap skill clear <slot>

行为：

- list：显示该玩家每个非空槽位的 defId、可选技能、当前选择；只读，任何状态可用；
- select：仅玩家、仅 IDLE、校验槽位/允许清单；
- 补全：slot 用整数范围；skillId 用当前槽位 defId 的允许清单；
- 输出走 lang；
- 选择成功 markDirty；建议立刻 flush（一次性低频操作），避免掉线丢选择。

/ap start 的失败信息要列出：

    player <name> slot <n> (<defId>): 请选择技能（可选：...）
    player <name> slot <n>: 未知/不可用技能 <id>

## 7. 网络/UI：接口先行，简单 UI 可选

建议做，但顺序是：先逻辑层 + 稳定接口，再做“能选”的简单 UI；不要先做 UI 再让逻辑迁就 UI。

### 7.1 分层

    UI（LDLib2）
      只读 view / 发 select 请求 / 画结果
      ↓ 不直接读 LevelRecord、不改 Deck
    BattleSession.selectSkill / selectionView
      唯一的写入与查询入口
      ↓
    SkillSelectionRules + Deck + LevelRecord
      真值、校验、持久化

命令 /ap skill 与 UI 调用同一个 BattleSession 入口；将来换 UI 不碰 Deck、schema、规则。

### 7.2 服务端接口

建议把“给 UI 看的视图”和“选择命令”做成显式契约：

    record SkillSlotView(int slot, String defId,
                         List<String> allowedSkills, String selectedSkill)
    record SkillSelectionView(List<SkillSlotView> slots, boolean editable)
    enum SkillSelectResult { SUCCESS, NOT_IDLE, NO_DECK, EMPTY_SLOT,
                             UNKNOWN_SKILL, SKILL_NOT_ALLOWED }

    BattleSession.selectionView(UUID player) -> SkillSelectionView
    BattleSession.selectSkill(player, slot, skillId) -> SkillSelectResult

allowedSkills 仅用于显示候选；客户端不得据此跳过服务端校验。

### 7.3 网络

第一阶段只加两个标量端点：

- C→S SKILL_SELECT_REQUEST：int slot + String skillId；
- S→C SKILL_SELECT_RESULT：SkillSelectResult 枚举。

卡片显示当前技能可以复用现有整卡组镜像：DeckCodec 从 5 段扩为 6 段：

    0:operator_guard:READY:0:10:debug_range_up

末段空串 = 未选择；旧 5 段仍可解，默认空。服务端选择成功后重推 DECK_STATE_SYNC，UI 刷新。

不传 Collection/Map；不新增第二条“技能列表同步”通道（allowedSkills 来自同 jar 的静态内容表；如果将来热更技能表，再单独设计）。

### 7.4 简单 UI 的最小范围

- 部署界面的槽位卡显示当前技能短名；
- 每个槽位一个“选技能”按钮/小下拉，不做复杂美化；
- IDLE 时可点；RUNNING/PAUSED 时禁用（服务端仍会拒绝）；
- 选择成功后等 DECK_STATE_SYNC 刷新，不在客户端本地改模型；
- 失败用 SKILL_SELECT_RESULT 的动作栏提示。

### 7.5 为什么值得现在留接口

- 选择、锁定、持久化是逻辑层语义；UI 只是显示与触发；
- 有 view/command 契约后，简单 UI 的返工不会改 Deck/schema/规则；
- 反过来，如果先做 UI，容易把技能候选、校验、选择状态塞进 client 或 packet，形成第二套真值。

结论：接口先留好是明显收益；简单 UI 可以在第一阶段末尾做，但必须只调用 selectSkill/selectionView 和现有 deck 镜像。

## 8. 代码改动清单

### battle

- Deck.java：skillIds 字段、构造器、skillIdAt/skillIds/setSkillId；setDefId 改变时清空该槽选择。
- LevelRecord.java：CURRENT_SCHEMA 12 到 13；writeDeck/readDecks 增加 skills 段；选择不随 startRun/resetRun 清空。
- 新增 SkillSelectionRules.java：参与者/槽位/允许清单校验、单技能自动、错误列表、canEdit。
- Selftest.java：Deck 选择、schema13、校验规则测试。

### entity

- Definitions.java：OPERATOR_SKILLS 内容表 + skillsFor；给 operator_guard 配两个测试技能。
- OperatorEntity.java：运行期 selectedSkillId 字段/getter/setter（不写 NBT）。

### runtime

- BattleSession.java：selectSkill；start 预检 + runSkillSelections 快照；PAUSED 重建；reset 清空；正式施放校验。
- DeployService.java：槽位部署把快照选择传给 spawnOperator；撤退不清 Deck 选择。
- SkillRuntime.java：底层 cast 保持；新增按选择施放的薄入口或由 BattleSession 包一层。

### command / lang

- AnnihilationCommand.java：/ap skill list|select；/ap start 预检错误回显。
- lang en_us/zh_cn：技能列表、选择成功、未选择/非法技能/状态锁定/无权限。

### 文档

- 本方案；
- ability-system-design.md 增加多技能选择链接；
- level-authority.md schema 13 字段；
- testing.md 新增多技能选择回归。

## 9. 测试计划

### 纯逻辑

- Deck：skillIds 默认空、长度对齐；setSkillId 写/清；setDefId 改干员清选择；构造器补齐/截断；schema13 往返；缺 skills 键按空表。
- SkillSelectionRules：参与者之外忽略；空槽/无技能跳过；单技能自动；多技能未选报错；非法技能报错；同玩家两个槽同 defId 独立；两玩家同 defId 不同选择独立；canEdit 仅 IDLE。
- 锁定：RUNNING/PAUSED selectSkill 拒绝；start 预检失败不改状态/代际；start 后快照不随 Deck 后续修改漂移。

### 实机

1. 两个玩家各自卡组同一个 operator_guard；
2. 玩家 A 选 debug_range_up，玩家 B 选 debug_range_big；
3. /ap start 成功；
4. 各自部署，施放/触发后分别得到 +1/+2 范围；
5. RUNNING 下 /ap skill select 被拒；
6. PAUSED 重启后选择仍在；
7. 撤退再部署仍用原选择；
8. IDLE 改 deck defId 后该槽选择被清空，start 要求重选；
9. 缺选择时 start 返回明确错误，不消耗/不改关卡。

### 验收

- compileJava 通过；
- 现有 568 条 selftest 不回归；新增选择测试；
- 实机双玩家不同技能通过；
- 无客户端协议改动（第一阶段）。

## 10. 迁移与风险

- schema 13 不兼容 12；旧测试世界记录整体 unparsed，需重建；
- Deck 是 mutable 数据，选择修改必须只经命令/服务端校验，不能从 UI/客户端直写；
- 运行期快照是锁定保证；不要用 Deck 作为运行时唯一读取源；
- 参与者缺失/掉线：start 只校验当前在战斗维度内的玩家（presentPlayerIds）；参战记录仍取 onlinePlayerIds，非战斗维度参与者不阻塞 start，但也不能通过命令补选。若他们之后进入，仍以 start 快照为准。
- 参与者范围仍是一个产品边界：**当前实现只校验在场玩家**；如果未来要求“所有在线参与者都必须在开局前选择”，需要另加显式目标关卡选择入口或要求 start 前全部在场。
- **deckSharing 当前字段未使用**：如果以后启用共享卡组，要明确技能选择随共享卡组还是随玩家；建议第一阶段明确不支持共享选择。
- **选择视图的 allowedSkills 来自静态 Definitions**：UI 不做第二套校验；以后技能表热更/数据包化时再单独设计同步。
- 单人脚本 / deployByOperatorId 没有选择，调试可绕过，正式入口必须拒绝；
- 单技能自动选择是产品约定；多技能必须显式选，避免默认选错；
- 本方案仍保持一个 active 技能，不支持多技能同时生效。

## 12. 实现结果（2026-11-15）

- Deck.skillIds + LevelRecord schema 13 + NBT 往返；
- SkillSelectionRules：玩家+槽位、单技能自动、多技能缺失/非法、canEdit；
- Definitions 内容表：operator_guard 配 debug_range_up + debug_range_big；
- BattleSession.selectionView/selectSkill、start 预检、runSkillSelections 快照、部署写入 selectedSkillId、正式 castSelectedSkill 校验；
- /ap skill list|select|clear；DeckCodec 第 6 段（镜像下发有效技能）；SKILL_SELECT_REQUEST/RESULT；
- 最小 UI：槽位卡显示技能，右键循环候选；客户端只发请求，服务端校验后重推 DECK_STATE_SYNC；
- Selftest 579/579（Deck 选择、schema13、规则、codec）；
- 实机：真实玩家命令选择成功后 start，RUNNING 下改选择被锁；reset 后清空选择，start 预检拒绝且状态保持 IDLE；PAUSED 会话重建后选择仍在；冷启动世界后 Deck 选择仍在，start 快照、槽位部署 selectedSkillId、castSelectedSkill 均按 debug_range_big 工作。
- 运行期读取快照不再回退 Deck；卡组镜像下发服务端计算的有效选择，客户端不再二次推导。
- 客户端网络实测：SKILL_SELECT_REQUEST 后服务端 Deck 与客户端 deckSlots 第 0 槽 skillId 同步为 debug_range_big；部署界面能打开（未做右键鼠标点测）。
- 未实测：真实双客户端不同选择、右键 UI 鼠标交互、冷启动后 UI 选择恢复。

## 11. 需要确认的默认

1. 选择粒度按玩家 + 槽位，同一 defId 多槽独立。
2. 单技能干员自动选中，不强制玩家执行 select。
3. 选择在 reset 后保留，只在下一次 start 时重新校验；RUNNING/PAUSED 锁定。
4. 第一阶段先做逻辑 + 接口；在第一阶段末尾加一个最小可选择 UI（仅显示/触发，不承载校验和状态），如果排期紧则先只做接口和命令。
5. 多技能同时生效不做。

以上默认已接受并落地；当前实现只校验战斗维度内玩家，非战斗维度参与者不阻塞 start，但要补选时必须进入战斗维度。
