# 关卡生命周期与控制器方块（设计稿）

> 状态：**设计稿，未实现**（2026-11-16）。
> 范围：单关卡垂直切片；先跑通“控制器 → 组队/准备 → 传送 → 前置剧情占位 → 战斗 → 后置剧情占位 → 结算 → 返回”。
> 关联：ability-system-design.md、multi-skill-selection-design.md、level-authority.md、architecture.md。

## 1. 结论与范围

现在应该做生命周期骨架，但只做**单关卡、单局、可占位**的垂直切片；不要同时做完整多关卡目录、正式组队系统和奖励经济。

第一版目标：

- 一个关卡控制器方块；
- 玩家右键打开最小 GUI；
- 组队（第一版为临时大厅，不做邀请/匹配）；
- 选关（第一版只有一张关卡，接口按多关卡预留）；
- 全员 Ready 后初始化并传送；
- 关卡维度内进入 IDLE/前置剧情占位；
- 剧情结束事件启动战斗；
- 战斗结束进入后置剧情占位；
- 结算显示伤害贡献与奖励占位；
- 结算后传送回记录点；
- 完成后回到大厅，可再开下一局。

第一版明确不做：

- 多关卡并行/多会话路由；
- 正式组队邀请、踢人、转让房主；
- 奖励经济、背包发放、进度系统；
- 正式剧情系统、镜头/动画；
- 精美 UI；
- 跨服务器/跨存档持久化。

## 2. 当前架构约束

必须先承认以下现状，避免把流程做成假功能：

1. 当前是一个战斗维度、一个 LevelRecord、一个 BattleSession 的模型；
2. LevelState 只有 IDLE / RUNNING / PAUSED / VICTORY / DEFEAT；
3. IDLE 是“没有本局”，onLoaded 在非活跃状态会清空槽位/roster，非活跃状态加入的实体可能被丢弃；
4. 当前胜利/失败会立即安排关卡清理；这与“后置剧情 → 结算”冲突；
5. 当前没有真正的队伍/Ready 模型，开局参与者取在线玩家；
6. 当前没有按玩家的伤害贡献统计；
7. 当前没有关卡目录/模板选择服务，关卡配置主要通过命令和文件维护。

这些约束直接决定第一版只能在“单关卡、同一战斗维度、同一时间一局”下工作。

## 3. 推荐阶段模型

不要直接把 LOBBY / STORY / SETTLEMENT 加进 LevelState。LevelState 已被格子、清理、实体接管、暂停、计数等大量逻辑依赖。

新增运行期流程层 RunFlow，LevelState 仍然是战斗状态权威：

    RunPhase:
      LOBBY          // 控制器方块处，选关/组队/Ready
      PREPARING      // 已传送进关卡，播放前置剧情，战斗未开始
      RUNNING        // 战斗
      PAUSED         // 暂停
      POST_STORY     // 战斗结束，播放后置剧情，暂不清理
      SETTLEMENT     // 结算界面，等待返回
      RETURNING      // 传送回大厅并执行清理/释放
      CLOSED         // 无活动局

映射：

- LOBBY / CLOSED ↔ LevelState.IDLE
- PREPARING ↔ LevelState.IDLE（尚未 start）
- RUNNING / PAUSED ↔ LevelState.RUNNING / PAUSED
- POST_STORY / SETTLEMENT ↔ LevelState.VICTORY / DEFEAT
- RETURNING → 清理后 LevelState.IDLE

RunFlow 是运行期编排，不直接替代 LevelState；它负责“玩家现在处于流程的哪一步”。

## 4. 控制器方块

### 4.1 定位

控制器方块只是入口与返回锚点，不是状态权威。

- BlockEntity 负责：方块位置、打开 GUI、绑定的 lobbyId/返回锚点；
- LobbyService/RunCoordinator 负责：队伍、Ready、选关、阶段推进、传送；
- 不要把队伍/阶段/结算数据只保存在 BlockEntity，否则区块卸载或方块被破坏会丢；
- 第一版建议一个全局大厅服务，所有控制器方块指向它；未来再做多大厅。

### 4.2 交互

- 玩家右键控制器：加入当前大厅（若未开始），打开 GUI；
- GUI 显示：关卡选择、队伍成员、Ready 状态、开始条件、错误信息；
- 房主（第一版为第一个进入者）选关；
- 所有成员 Ready 后，由房主确认开始；
- 开始后 GUI 只读或关闭，不能改选关/队伍/Ready；
- 方块被破坏时：
  - 若没有活动局：大厅保留，返回锚点失效时用世界出生点兜底；
  - 若有活动局：不破坏运行状态，返回时用记录点或 controller 位置兜底。

### 4.3 UI 数据边界

- 服务端发 per-player 的 LobbyView/SettlementView；
- 客户端只读和发请求；
- RPC 参数不能用 Collection/Map/数组（LDLib2 红线），用标量或编码字符串；
- UI 实现前加载 lowdragmc-reference skill；
- 第一版 UI 只做列表、按钮、文本，不做复杂布局。

## 5. 队伍与 Ready（最小模型）

当前没有队伍系统。第一版不做邀请/匹配，只做“控制器临时大厅”。

建议：

    LobbyMember:
      playerId
      ready
      joinedAt
      returnPoint (dimension, pos, yaw, pitch)

    Lobby:
      lobbyId
      ownerId
      selectedLevelId
      members
      phase

规则：

- 第一个进入者为房主；房主离开/断线时转让给最早成员，或取消开局；
- 每位成员自己 Ready/Unready；
- Ready 后仍可改 Deck/技能，但改完要重新确认 Ready（或 Ready 时做完整校验）；
- 房主只能在全員 Ready 后点开始；
- 开始条件：
  - 关卡已选择且配置完整；
  - 无结构清理在途；
  - 每个成员 Deck/技能选择合法；
  - 每个成员在控制器附近（防远程伪造）；
  - 当前没有其他活动局；
- 开始后锁定成员列表与选择，不再接受加入/退出/改 Ready。

第一版不处理：

- 邀请码/好友/匹配；
- 多队并行；
- 中途加入；
- 观战。

## 6. 关卡选择

当前一个战斗维度只能有一个 LevelRecord/BattleSession；选关必须先定语义。

第一版建议：

- 控制器选择的是“关卡模板/关卡定义”；
- 同一时间只允许一局；
- 选中后由 RunSetupService 把模板加载到战斗维度，创建/刷新 LevelRecord，分配格子；
- 开始前必须等清理完成；
- 不支持两个关卡同时活跃；
- UI 里的关卡列表可以先只有一项。

如果未来要“多个关卡同时可选、不同队伍同时在不同关卡”，前提是先完成：

- 多关卡会话路由；
- 每关卡 buildBox/格子作用域；
- 实体归属隔离；
- 清理任务隔离；
- 玩家会话与关卡实例的绑定。

不要把“关卡列表”做成只能选一张的假 UI，却对外宣称多关卡支持；第一版应明确写“单关卡模板选择”。

## 7. 传送与返回

### 7.1 进入

全员 Ready 且通过校验后：

1. 记录每位成员的 returnPoint；
2. 传送进战斗维度的关卡入口/出生点；
3. LevelState 仍为 IDLE，RunFlow = PREPARING；
4. 播放前置剧情占位；
5. 剧情完成事件 finishPreStory 后启动 RUNNING。

### 7.2 返回

结算完成后：

1. RunFlow = RETURNING；
2. 传送每位参与者回 returnPoint；
3. 清理关卡/释放格子；
4. RunFlow = LOBBY/CLOSED；
5. 控制器 GUI 恢复可再次选关。

传送与清理顺序：**先传送，后清理**，避免玩家还站在关卡里时结构被清掉。

断线/重连：

- 第一版记录 returnPoint，重连后可用；
- 若服务器重启导致大厅/返回点丢失，回退到控制器位置或世界出生点；
- PAUSED 战斗的现有恢复逻辑继续保留；
- 第一版不承诺“结算阶段服务器重启后完整恢复结算”，需要明确记录为限制。

## 8. 剧情占位

剧情阶段只做接口，不做正式内容。

服务端事件：

    finishPreStory(lobbyId)
    finishPostStory(lobbyId)

规则：

- 只能在 PREPARING / POST_STORY 阶段触发；
- 幂等：重复触发不重复 start/settlement；
- 必须由服务端事件/命令触发，不能由客户端说结束就结束；
- 第一版可以用调试命令或空实现自动完成；
- 前置剧情可放 NPC/场景实体时，必须确认 IDLE 非活跃状态不会丢弃它们；如果会，则需要额外的 PREPARING 实体归属规则，不能硬塞进 IDLE；
- 后置剧情期间不能安排清理，直到 finishPostStory 和结算完成。

## 9. 战斗结束与结算

### 9.1 结束

当前 checkVictory/失败会进入 VICTORY/DEFEAT 并安排清理。生命周期版本需要改成：

- 战斗结束 → RunFlow = POST_STORY；
- 暂停/禁止战斗、冻结输入；
- 不立即清理；
- 后置剧情完成 → RunFlow = SETTLEMENT；
- 结算完成 → RETURNING → 传送 → 清理。

这是一个真实的逻辑改动，不是占位。

### 9.2 伤害贡献

结算需要按玩家统计输出伤害。当前战斗层没有这个汇总，需要新增埋点。

建议：

    RunStats:
      playerId
      damageDealt
      kills (可选)
      operatorsDeployed (可选)

规则：

- 在伤害真正生效的位置累计实际伤害；
- 归属到干员所属槽位的玩家；
- 调试后门/无主干员不计入正式贡献；
- 超出敌人剩余血量的溢出伤害是否计入要定口径；第一版建议只计实际扣血；
- 客户端只显示，服务端计算；不信任客户端上报。

奖励先占位，不接经济系统。

### 9.3 结算视图

第一版显示：

- 胜利/失败；
- 关卡名；
- 用时/levelTicks；
- 蓝门 HP；
- 参与者；
- 每人伤害贡献；
- 奖励：占位；
- 返回按钮。

结算数据第一版可以只存在内存；如果需要“结算阶段服务器重启仍可恢复”，后续再决定是否写 LevelRecord/SavedData，并升 schema。

## 10. 服务边界

建议新增：

    runtime/RunFlow
      phase、lobbyId、activeRun

    runtime/LobbyService
      队伍、Ready、选关、owner

    runtime/RunCoordinator
      start/pre-story/run-end/post-story/settlement/return

    runtime/RunSetupService
      关卡模板加载、清理等待、传送准备

    battle/RunPhase? 
      纯枚举/纯视图，可放 battle 或 runtime，按依赖方向选

    network/LobbyPackets
      LobbyView、Ready、SelectLevel、Start 等标量/字符串 RPC

UI:

    LevelControllerBlock / BlockEntity
    LobbyScreen
    SettlementScreen

原则：

- 控制器方块只调用服务，不直接改 LevelRecord；
- RunFlow 不改战斗规则；
- LevelState 仍由 LevelRegistry/LevelLoadRules 管理；
- 结算统计从战斗层收集，不让客户端计算；
- 清理继续走现有结构任务/格子机制，只在正确时机触发。

## 11. 实施顺序

1. 写本设计/接口评审；
2. 先做服务端 LobbyService + RunFlow，用命令跑通单玩家流程，不碰方块 UI；
3. 加控制器方块和最小 GUI；
4. 接传送、前置/后置剧情占位、延迟清理；
5. 加 RunStats 与结算视图；
6. 单玩家完整流程回归；
7. 多人临时大厅回归；
8. 再评估多关卡路由/正式组队。

## 12. 测试计划

### 单玩家

- 右键方块 → 选关 → Ready → 开始；
- 传送到关卡 IDLE，前置剧情阶段战斗不可用；
- finishPreStory → RUNNING；
- 胜利 → POST_STORY → 结算 → 传送回记录点 → 清理 → 可再开；
- 失败同样走通；
- 控制器方块被破坏/区块卸载后流程不丢；
- 返回点记录正确；
- 结算伤害贡献正确归属。

### 多人

- 两名玩家进入同一大厅，一人房主；
- 一人未 Ready 不能开始；
- 全员 Ready 后传送，成员列表锁定；
- 中途断线/重连的现有 PAUSED 行为不被破坏；
- 非成员不能加入活动局。

### 失败路径

- 选关后清理未完成；
- 技能选择缺失；
- 传送失败；
- 剧情事件重复触发；
- 结算阶段服务器重启（第一版明确限制）；
- 控制器方块被破坏。

## 13. 待确认默认

1. 第一版只支持单关卡、同一时间一局。
2. 控制器大厅不做邀请/匹配，仅临时成员 + 房主。
3. 前置/后置剧情只做服务端事件占位，不做正式内容。
4. 结算奖励占位，伤害贡献真实统计。
5. 结算完成后先传送、后清理。
6. 结算数据第一版不落盘；重启恢复作为后续。
7. 关卡选择 UI 第一版只有一张模板；多关卡并行明确后置。
