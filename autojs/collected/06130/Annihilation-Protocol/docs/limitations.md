# 尚未实现 / 已知限制（不要当成 bug）

> 分离自 `AGENTS.md`。

- **【静默失败，先读这条】改维度数据包后，旧世界可能加载失败**：实测 `新的世界`（在本轮之前创建、当时还没有维度数据包）
  → **加载失败，静默退回标题画面**；它的副本同样失败；而**新建**的世界正常加载进入。日志特征：走到 `Loaded 1399 advancements`
  后**完全静默**，`latest.log` / `debug.log` **无异常**，`crash-reports/` 为空，客户端进程也不退出。
  **排查时不要指望日志里有错误**——这里既没有堆栈也没有 crash report 可查。结论：**测试与使用都必须用新世界**；
  想验证这条，拿本轮之前创建的老世界启动一次，再拿新建世界启动一次，差别就是现象本身。
- **改战斗维度参数后不删 region，等于没改**：**已经生成过的区块永远不会重算**。改了 `height` / 换了 `layers` 之后，
  旧存档里那个维度仍是老地形，表现为「参数明明改了却没生效」。重置办法：**停服 → 删
  `<世界>/dimensions/annihilation_protocol/battle/` → 重进**（该目录就是战斗维度的 region 所在）。


- **常驻战斗 HUD 已实现**（`client/HudLayer`，LDLib2 `ModularHudLayer` + `RegisterGuiLayersEvent`）；部署界面同样已实现（按 `B` 打开，见 `frameworks.md`）。
  HUD 与部署界面现在共用同一套 LDLib2 组件（前者是 `ModularHudLayer` 载体，后者是 `ModularUIScreen`）。
- **HUD 在 F1 / F3 下整块让出**（是设计取舍，不是漏画）：`options.hideGui`（F1）是玩家明确要求藏起 HUD；
  F3 调试叠层**就画在左上角同一个矩形**里，不让出就是两层字压在一起。要让它俩共存，得先换一个不和原版抢的位置（目前没做）。
- **打开任何界面时 HUD 整块让出，而部署界面不提供关卡读数**（同样是取舍，别当漏画）：
  `client/HudLayer` 的「门 2」是 `mc.screen != null` 就整帧不画——原版 HUD 在界面背后仍会被调用，两层叠在一起
  就是互相压字。但**让出的那块没有替代品**：部署界面 `DeployRootWidget` 只有 `DpBarWidget`（DP 读数条）与
  `DeckRosterWidget`（卡组列表），**不含状态 / 蓝门血量 / 剩余敌人 / 场上敌人 / 波次**。所以开着界面时想看这一局的
  关卡读数，只能先把界面关掉。旧注释曾谎称「部署界面自己就有读数」，改 HUD 门 2 之前先读这条。
- **HUD 位置写死在左上角，没有可配置项**：边距 `MARGIN = 6` 是 `client/HudLayer` 里的常量，既没有配置项也没有拖拽。
  它与状态效果（右上）/ 记分板（右侧）/ 快捷栏（底部中央）本来不重叠，真正会挤的是**玩家自己装的其他 HUD 模组**——
  撞了只能改代码里的常量。同理行高、面板底色、血条 80×3 也都是常量。
- **没配蓝门也会拿到默认血量，所以 HUD 通常会画出 `3/3`**：`LevelRecord.setGateMaxHp` 把值钳到 `>= 1`，
  `LevelRegistry` 建记录时就直接写入 `Config.gateMaxHp`（下限 1），因此 `gateMaxHp == 0` 只存在于
  「刚构造」与「normalize 之前」之间，**运行期不可达**。血条的画法判据（`gateMaxHp > 0`）对已建记录恒真；
  **「HUD 上没有血条」只在这一局还没建记录时出现**，不是「没配蓝门」的表现。`IDLE` 状态下连血条行都不出现。
  所以 HUD 上没有血条 ≠ 这一局已经输了，别把「不画」读成「0 血」。
  同理波次表为空（`wavesTotal == 0`）时不画「波次」行、DP 未同步时不画 DP 行——**不画都表示「这个数不可知」**。
- 每个维度只有一个关卡会话；重启会把 RUNNING 降级为 IDLE 并清理实体，不恢复进行中的战斗。
  同维度实体隔离已按“同维度已知记录”过滤（其他已注册关卡的实体不接管、不删除），但 registry 仍是维度 1:1、
  没有多关卡会话路由。`discardOwnEntities` 只遍历**已加载**实体；`reset` 现在会推进 `runGeneration`
  并做 20 tick 非活跃扫尾，实测 gen+1、实体清 0、新一局实体不被误删；仍未加载区块里的旧实体不会立刻消失，
  但它们已失去代数所有权，加载时会被 `onEntityJoined` 按旧代/非活跃状态拒绝，不会再被本局接管。
- 敌人与干员无费用/技能/远程/医疗（波次表已落地，其缺口单列在下）；战斗仍是近战 1:1（`CombatSystem` 只让干员打**被自己阻挡**的敌人）。
  射程的数据结构 `battle/AttackRange` 已落地（相对格偏移集合，`SINGLE` / `MELEE_PLUS`），`CombatSystem.inAttackRange`
  也会把"目标格是否在射程内"算出来交给 `TargetingRules.canAttack`；但判据是 `blockedBySelf || inRange`，
  而近战这条路径上 `blockedBySelf` 恒为 true（遍历的就是被自己挡住的敌人），射程对当前行为零影响——
  **远程行为（隔着格子开火）与"格子范围"都没有实现**，`AttackRange` 目前只是留给将来的接缝。
- 到达蓝门的敌人不参与清除战斗；失败时不清场残留敌人（`/ap reset` 清理）。
- **路径被方块堵住时敌人不会绕路也不会结束本局**（固定路径优先），只有 `debugLogging=true` 下的
  "已卡住 N tick" 日志；需要人工清路或 `/ap reset`。
- 阻挡的两条定序规则（改名/改规则要同步这里）：**多个敌人抢同一个干员**时按 `BlockingSystem.prioritized` 的
  处理顺序先到先得（离蓝门更近者优先，同距按 UUID 字符串）——这只决定**敌人之间**的先后，**不参与选干员**；
  **多个干员都能挡住同一个敌人**时由 `BlockingSystem.findBlocker` 按"距离升序 → UUID 字符串"挑一个。
  两处都用 UUID 兜底，结果不依赖哈希迭代顺序（跨存档/重启可复现）。
- **`/summon` 出来的干员不参与阻挡**：候选只来自 `session.loadedOperators()`（会话按实体 `levelId` 接管的集合），
  不再做世界 AABB 查询。`/summon annihilation_protocol:operator_guard` 造的实体没有 `levelId`、不会被接管，
  因此既不被选为阻挡者也不参与战斗，还会被周期性的接管扫描当成"不属于本关卡的实体"清理掉（`discard()`）。
  `levelId` 只在 `DeployService.deploy` / `deployByOperatorId` → `BattleSession.trackOperator` 这条路上写入，
  所以测试脚本要走 `/ap deploy <slot>`（要求玩家身份，且该玩家得先有卡组）或 `/ap deploy debug <operatorId> <pos>`
  （无玩家也能用）。`DeployService.deploy(null, ...)` 现在**直接返回 `SERVER_ERROR`**，不再是可用的后门。
- **`/ap deploy debug <operatorId> <pos>` 是 op 测试后门**（`DeployService.deployByOperatorId`）：不读卡组、
  不算同时在场上限、不占任何槽位，只为脚本/测试保留。世界侧校验仍然保留（状态 / 配置 / 区域 / 标记方块 / 该格无干员 /
  干员 id 合法），正因为它不属于任何槽位，**它离场时不会触发再部署冷却**，也验证不了任何槽位语义。
- **同格再部署返回 `OCCUPIED` 而不是 `SLOT_ON_FIELD`**：格子约束（`DeployService.checkTargetTile`）排在
  槽位校验（`DeckRules.checkDeploy`）之前。要验证槽位失败原因（`SLOT_EMPTY` / `SLOT_ON_FIELD` / `SLOT_COOLDOWN`）
  必须换一个没有干员的格子，否则永远先撞 `OCCUPIED`。
- **per-player 镜像有三条通道，别混淆**：`DECK_STATE_SYNC`（整卡组，一个字符串，编码见 `battle/DeckCodec`，
  结构变化与冷却期 20 tick 补推时用）、`DP_SYNC`（当前部署点数，只发余额**不发上限**）、`RETREAT_RESULT`（撤退回执）。
  后两条与 `DECK_STATE_SYNC` 共用同一个 20 tick 节流窗口（不是各开一个计时器）。
  曾经还有第四条 `DECK_SYNC`（选中槽位号 + 该槽位 `defId`）：客户端零消费方，端点已删除（8 → 7）。
  LDLib2 RPC 不支持 Collection 参数，所以整卡组必须编码成字符串——这是 `AGENTS.md` 给的既定出路。
- **部署没有距离限制**：`DeployService` 不做任何距离校验，客户端射线上限是 64 格。所以隔着几十格拖到 `deploy_tile` 上也能部署成功。
  这是当前最大的玩法缺口（方舟的部署位是显式格子所以无所谓距离，但我们允许任意 `deploy_tile`）。要加距离就两端一起加：客户端用 `player.blockInteractionRange()` 截断、服务端在 `checkTargetTile` 里补一条。
- **拖拽时没有落点高亮**：客户端只认 `deploy_tile` 方块，不知道可部署区（`LevelDefinition` 是服务端 SavedData）。
  所以高亮只能是「所有视线内的 `deploy_tile`」，真正是否合法要靠服务端回的 `DeployResult`。
- **拖拽阈值 12 是屏幕像素，不随 GUI 缩放**：`guiScale=4` 时只等于 3 个 GUI 像素，防误触能力变弱。
  若高缩放下出现「轻点即误部署」，先把它加到 20~24，再考虑改成按 GUI 像素算。
- **ESC 取消拖拽时 `pressed` 会残留 `true`**：`cancelDrag` 清掉 `dragSource` 后不派发 `DRAG_END`，卡上的按下标记停住。
  下次按下必被覆盖、关屏后整个 `ModularUI` 丢弃，**无实际影响**，只是不干净。
- **「已发送部署请求」是 `LOGGER.debug`**：默认 log4j 级别是 info，实跑日志里看不到。判断是否发送请认紧邻的 INFO 行
  「落在部署格 X」——它与 `send` 之间没有分支。
- **客户端镜像（`ClientBattleState`）只用于显示与发请求**：`deckSlots()` / `dp()` 都是服务端推来的副本；
  服务端一律用自己那份 `Deck` 重新走 `DeckRules.checkDeploy`，不信任回传的任何槽位
  （哨兵 `APChannels.SLOT_CURRENT = -1` 就是为「客户端不知道自己是几号槽」准备的）。
  `selectedSlot` / `selectedDefId` / `deckSynced` / `remainingCooldown` / `lastRetreatResult` 五个镜像字段
  **曾经写而不读**（全仓零消费方），已连同 `DECK_SYNC` 端点与 `deploy_result` 的 `remainingCooldown` 参数一起删除：
  镜像只留真的有读者的字段，否则每次切槽位 / 每次部署都在为一个没人看的值付协议成本。
- **所有玩法配置编辑都锁 IDLE**（P2/D3）：`/ap config setspawn|setgate`、`/ap region add|remove|fill|clear`、
  `/ap path add|clear`、`/ap deck set|clear`、`/ap wave *`、`/ap level *` 共用 `error.config_locked`。
  只读的 `region list` / `tile list` / `path list` / `status` / `grid` 仍可在任何状态读。
  `runGate` 仍是起局快照（蓝门兜底）；暂停中改配置也不再可能。
- **`operator_guard` 的 `redeployCooldownTicks = 200` 是便于实测迭代的临时值**：方舟基础再部署是 70 秒 = 1400 tick，
  当前 10 秒**不是最终平衡值**（位置在 `entity/Definitions` 里干员定义的最后一个参数）。改这个值只影响**之后**开始的
  冷却——已经在转的冷却不会被改写（时长在离场那一刻读定）。
- **关卡的卡组覆盖项目前没有命令入口**：`deckSizeOverride` / `deckSharing` / `maxConcurrentOverride` 都落盘了，
  但只有 `LevelRecord` 的 setter（Selftest 在用）能写；其中 `deckSharing` **还没有任何消费方**（多人共享卡组未实现），
  改动它不会产生任何效果。
- **蓝门格驻守挡不住（几何必然，不是 bug）**：到门判定是水平距离 `< GATE_ARRIVAL_RADIUS = 0.75`，阻挡半径
  `Config.blockRadius` 默认 0.7，阻挡圈整个落在到达圈内部——干员站在蓝门格**中心**时，敌人先被判漏怪再进阻挡圈。
  离门心超过 0.05 格就能先挡，所以实战要站**门旁格**。调大 `blockRadius` 会破坏"碰撞箱宽 0.6 + 0.1 容差"的推导，故不调。
- **干员取目标序**：遍历 `session.loadedEnemies()`，按「阻挡者是否是自己」优先 → 到蓝门距离升序（稳定排序，同优先级保持原列表序）。
  这条已不依赖 `blockedEnemies` 的 `IdentityHashMap` 迭代顺序，所以**调大 `blockCapacity` 已不会再引发「同一局面每局打不同敌人」**；
  但排序键 `distanceToGateSq` 用的是起局快照 `gatePos()`，中途改配置不影响本局。
- **射程与近战的关系（改射程前必读）**：`AttackRange.SINGLE` 只含自身格，而被自己阻挡的敌人停在**相邻格**
  （阻挡半径 0.7 < 格宽 1.0）。近战能打到贴身敌人，靠的是 `TargetingRules.canAttack` 里 `blockedBySelf || inRange`
  这条方舟特例条款，**不是**靠射程。把那个「或」改成「且」、或把 `SINGLE` 理解成「够得着相邻格」，近战会立刻打不出伤害。
- **近战现在也能打「站在自己格上但未被自己阻挡」的敌人**：旧实现只遍历 `blockedEnemies`。实战中敌人同格必被自己挡（半径 0.7），
  只有阻挡位占满时才会走到这条新路径；行为合理，但确实不再是「只打自己阻挡的」。
- **实体类型只有一个 `operator_guard`**：具体是哪种干员由 `OperatorDefinition.id`（`defId`）区分，实体注册表里**没有** `operator_caster` 这个类型。
  后果：**「按干员种类定位实体」这件事用选择器做不到**——`@e[type=...]` 只按实体类型筛，筛不了 `defId`。
  可用做法：`/kill @e[type=annihilation_protocol:operator_guard]`（清全部干员），或脚本里读 `loadedOperators()` 按 `definition().id()` 过滤后逐个处理。
  ⚠ 语义澄清：`/kill @e[type=<不存在的类型>]` **不是错误**——选择器是合法语法，按类型筛选得到空集，命令作用于空集并正常成功。
  这是 MC 选择器的标准行为（筛不到 ≠ 出错），别把它当 bug 去修；要修的是**用选择器表达了一个它表达不了的意图**。
  将来真要按干员分实体类型，需要同时改 `ModEntities` 注册、渲染器与资产路径。
- **客户端卡组镜像里的冷却最多滞后 20 tick（1 秒）**：`DECK_STATE_SYNC` 在冷却期按 20 tick 节流补推（逐 tick 推就是 20 包/秒/玩家）。
  结构性变化（部署 / 离场 / 归零 / 编辑）是即时推的，只有「倒计时数字本身」会慢一拍。UI 显示成秒级即可，不要为了逐帧精确改成逐 tick 推。
- **术师（`operator_caster`）永远不会被攻击**：它 `blockCapacity = 0` 不阻挡，而敌人只攻击「挡自己的干员」，
  所以现版本没有能伤到术师的敌人。等有了远程/范围敌人再处理。
- **敌人 `res = 0.3` 是刻意的**：不改的话 `DamageRules` 的 ARTS 分支（`ATK × (1 - res)`）会退化成恒等，
  术师与法术伤害「看起来接通了、实际一行没跑」。0.3 之下术师每刀 400 × 0.7 = 280。
- **单位血量上限是原版的 1024**：`Attributes.MAX_HEALTH` 是 `RangedAttribute(…, 1.0, 1024.0)`，
  `AttributeInstance.calculateValue()` 一律走 `sanitizeValue` 钳制——定义值写 1200 会**静默变成 1024**（不报错、不打日志）。
  方舟量级（数千血）没法直接表达，将来要那是**整体缩放**（所有数值同比缩），不是把某个定义值往上硬顶。
  附带一个坑：干员/敌人的名字牌血量取的是 `definition().maxHp()`（定义值），不是属性值，所以一旦超限，
  牌子会显示"844/1200"而真实上限是 1024——看到自相矛盾的读数先查这里。
  **绕过手段已逐一排除**：`RangedAttribute.maxValue` 是 private final 无 setter；`AttributeInstance.getValue()` 每次出口都过 `sanitizeValue`；`LivingEntity.getMaxHealth()` 是 `public final`（重写 getter 这条路也堵死）；`setHealth()` 自身还会 clamp。仅剩反射改 final 字段 / Mixin / 抛弃属性自建血量三条路，都是以引擎稳定性换数值自由度。
  **同类模组也不绕**：L2Hostility（专做怪物强化的成熟模组）用 `ADD_MULTIPLIED_TOTAL` 修饰符缩放血量，修饰符参与计算但结果照样过 `sanitizeValue`，所以它的等级缩放同样封顶 1024；其三个工程里**没有**任何反射 / Mixin `getMaxHealth` / 替换属性注册表的写法。它表达「肉」靠三条腿——血量乘算 + 护甲 + 韧性——外加「不死」这类特性（直接 `setHealth(getMaxHealth())` 复活），**用机制换血量**而不是硬顶数值。我们的 `def` / `res` 是自算的、不受 `armor` 上限 30 约束，表达空间比它更大。
  ⚠ 上述模组仅作**思路参照**；其源码为 LGPL-2.1，禁止复制，见 `AGENTS.md` 注意事项第 7 条。
- 相机以外：快照按维度广播，玩家不会看到别的维度的关卡状态（`SnapshotSink.broadcast(ServerLevel, ...)`）。
- 已在 MVP 提前落地（规划列为可延后）：带间隔的生成队列、GeckoLib 手写占位资产（代价见 P1-1 与占位模型说明）。
- 关卡配置的唯一权威仍是逻辑坐标（`LevelDefinition`/SavedData）：标记方块只是写入它的入口，**没有方块实体**。
  因此 `/ap config setspawn|setgate` 不会移动/删除对应标记方块，复制结构或手改 SavedData 造成的不一致也不会被自动修复。
- 可部署区是**显式格子集合**（一格一项，可多次 `fill` 拼出非矩形），没有"矩形区域"概念。
- **可部署位判定要读世界**：`/ap status` 与 `/ap tile list` 会按需加载可部署区所在区块（扫描量以
  `MAX_REGION_TILES` 为上限）；区域划得越大，这两条命令越慢（部署判定本身是 O(1) 点查询，不受影响）。
- **暂停与继续（Step P）的边界**：参与者名单是「`/ap start` 时全服在线玩家」的临时系统（将来由队伍系统替换）；
  **非空时它同时决定操作权限**——只有名单里的玩家能部署/撤退，中途加入者是旁观者；空名单（控制台 / 无队伍）放行任意在场玩家。
  多人场景下他人换维度会触发暂停。手动暂停只能手动 `/ap resume`，自动暂停要等参与者全部回到关卡维度；
  控制台起局（无在线玩家）时名单为空、不会自动暂停，`/ap resume` 也不检查名单。
  手动恢复后会在本局内**抑制自动暂停**（直到下一次 `start`/`reset`），否则“手动恢复”压不住自动判定。
  进行中的一局用 `start()` 时的 `runGate` 快照判定到门，中途改配置只影响下一局。
  P2 起 `start` / `pause` / `reset` 都会**立即 `flush`**：手动/自动暂停在崩溃窗口内也能保住 PAUSED。
  正常关服（`ServerStoppingEvent`）会先暂停并随世界保存；**RUNNING 强杀**仍会在下次载入按 `RUNNING → IDLE` 作废（这是刻意的），
  **PAUSED 强杀**则保留（前提是暂停的 flush 已完成）。
- **roster 能记住未加载的敌人，但无法凭空判定它们是否还在**：schema 11 的 `entities` 会保存生成时的
  `lastKnownPos`；位置所在区块加载后、实体查不到就按丢失结算（`remaining--`）。但如果那块区块**一直不加载**，
  仍无法区分“还没加载”与“已经没了”，`remaining` 会一直 > 0、这一局判不了胜（只能等区块加载或 `/ap reset`）。
  这与槽位探针的安全默认同源：宁可等，也不把“没看见”当成“已经没了”。
- **波次系统（第 1~3 步）的已知缺口**（是设计取舍，不是 bug）：
  - `/ap spawn <count>` **还没有 `defId` 参数**：队列层已支持（`SpawnQueue.appendWaveEntry` 带 defId），
    但这条命令仍走默认敌人，临时补怪刷不出指定种类。
  - **重载 / 续档会丢波次时序、但保住计数**：`pending` 只存「还剩几个」不存「每个什么时候出」，
    重排一律按全局 `interval`，所以恢复后敌人的出场节奏与原来那波不完全一致（总数仍然对得上）。
  - **生成队列是单车道**：`SpawnQueue.tickPop()` 一次最多出场 1 个，同一 tick 到期的多个条目（多波 / 多条同时到期）
    会一 tick 一个错开，表现为「本该同时冲出来的敌人排队入场」。
  - **队列时钟是 `int`**：`SpawnQueue` 的 `clock` 与 `LevelRecord.levelTicks` 同一取舍，约 2^31 tick（≈3.4 年真实时间）后回绕；
    短期不必处理，真要做超长局再一起改成 long。
  - **实体类型仍只有 `enemy_crawler` 一个**：敌人的**数值**随 `defId` 走（`entity/Definitions`），实体类型暂时固定；
    要按敌人种类分实体类型需同时改 `ModEntities` 注册、渲染器与资产路径（与 `operator_guard` 同一笔账）。
- **schema 演进史 `1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9 → 10 → 11 → 12 → 13`**（Step P 的暂停面 → Step D 的卡组面 → 费用面的 `dpShared`/`dpPerPlayer`/`dpPerPlayerMode`/`dpAccruedTicks` → 波次面的 `firedWaves` → 结构元数据 `structure` → 世界包围盒 `buildBox` → 结构任务在途标记 `structureDirty` → definition 的原点锚点 `origin` → 槽位最后已知位置 `slotPositions` 与运行代际 `runGeneration` → roster `entities`（敌人 + 无槽位干员身份清单） → 技能面 `skillStates`（active/cooldown 截止 tick） → Deck `skills`（玩家+槽位技能选择），当前 `CURRENT_SCHEMA = 13`）。升级一律**不作兼容读取**：
  `schema != CURRENT_SCHEMA` 的记录整体进 `unparsed`（原样保留、不可用），开发世界需重建配置。
- **「幽灵实体」P0/P1/P2 核心已接线**（schema 11/12）：`EnemyEntity` / `OperatorEntity` 的 NBT 存 `RunGeneration`；
  开局 `beginRunGeneration()` +1；`EntityJoinLevel` 与收敛扫描只认同代；**非活跃状态加入、旧代、或
  不在 roster / ON_FIELD 槽位里的实体直接丢弃**（无主即丢）。roster 只收敌人与无槽位干员；槽位干员由
  `SlotState.ON_FIELD` 拥有，不进 roster。
  `/ap debug verify` 的 INV-1 已升级为等式 `remaining == pending + enemyRosterCount`；INV-2 用 roster 敌人数做上限；
  INV-3/4/5/6（IDLE 档）/12 也在检查。**仍需注意**：
  “同代但不在清单里”的实体在加入/100 tick 收敛扫描时丢弃，但 `/ap debug verify` 的 INV-10 只扫**已加载**
  实体，未加载区块里的孤儿看不到（正常路径不需要它兜底）；区块一直不加载的 roster 成员仍无法判定（见上一条）。
  op 测试后门 `/ap deploy debug` 仍必须在 RUNNING/PAUSED 使用（IDLE 生成会被直接拒绝），且它现在会写 roster。
  设计见 `docs/level-authority.md`；P3（public setter 收口）尚未开始。
- **槽位「最后已知位置」缺失的代价**：核对与撤退都按「无位置记录 → `UNKNOWN` → 什么都不做」处理。
  所以一个**既没有位置记录、实体区块又一直不加载**的槽位，撤退会被永久拒绝、核对永远不判定，只能靠 `/ap reset` 清槽。
  这是「无位置 → 不动」这条安全默认的必然结果：宁可卡住一个槽位，也不能把「区块没加载」当成「干员离场」。
- **P0-2 / P1-2 目前只有部分真机覆盖**：判定逻辑收敛在 `battle/SlotTrackingRules#evaluate`（真值表 9 条断言）。
  P2 实测已经补了「真实槽位部署（`DeployService.deploy`，槽位 ON_FIELD）→ `/ap pause` → `unload/ensureSession`」
  这条主链，但「PAUSED 关卡 + 无人进维度 → 槽位不被降级」与「区块未加载 → 撤退被拒且不退款」这两条
  **仍未单独造场景跑过**；需要真实玩家部署后把玩家移出维度 / 卸载区块再断言。
- **清理的「孤儿方块实体」修复是健壮性加固，触发条件未复现**：报告称服务端 `setBlockState` 不会删旧方块实体，
  实测 `/setblock` 用空气覆盖箱子会**正确删掉** BE（`getBlockEntities` 长度 1 → 0）。修法
  （`clearSection` 不再跳过全空气段、`checkBlockEntities` 先删再复查）保留，因为它让清理不再因「整段全空气就跳过」
  而永远校验不过，代价极低；但**不要记成「修好了一个可复现 bug」**。
- **旧存档不兼容**：矩形区域 `areaMin/areaMax`、旧的 `deployTiles` 键名、以及**每维度的 `annihilation_protocol_battle.dat`**
  都已不再读取（项目未发布，按约定不做兼容）。关卡数据现在存在 overworld 的 `annihilation_protocol_levels.dat`；
  旧世界需要用 `/ap config setspawn|setgate`、`/ap path add`、`/ap region fill` 重新配一次。
- **关卡数据落点是 overworld 全局注册表**（`LevelRegistry`），不是方块、也不是每维度数据——因为会话 tick、快照、命令、
  上线恢复都必须能在不加载区块的前提下读到它（BlockEntity 的数据只有区块加载时可读）。
- **布局不一致时的行为**：注册表进入**只读拒绝模式**——不加载、不创建、不修改，`save` 原样回写文件（实测文件 SHA256 不变），
  `/ap` 的变更命令一律返回明确报错（`error.registry_rejected`），`/ap grid` 会打印生效格阵与拒绝原因。
  触发条件：文件里的 `cellSize` 与代码常量不同，或 `layoutVersion` 不同（即有人改了单格大小却未实现迁移）。
  处理办法：回滚配置；确要改单格大小就必须写迁移。
- **解析失败的关卡记录不会丢**：读不懂的记录会被原样保存在注册表的 `unparsed` 键里并随文件回写，同时 ERROR 日志点名；
  相邻的重复 UUID / 重复维度记录同样原样保留、不加载。
- 格阵形状由"每世界格数量"**自动派生**，有效容量可能略大于所填值（如 500 → 23×22 = 506）；`/ap grid` 会显示实际值。
- **关卡 JSON 只含逻辑坐标 + 结构元数据，不含方块本体**：`format: 3` 写出的就是 `LevelDefinition`（spawn / gate / 可部署区 /
  路径 / 波次表）加上 `structure`（尺寸 + 非空气方块数）；地形方块在**同目录的 `structure.schem`** 里
  （Sponge Schematic v2，gzip 的二进制），两份文件都不进 SavedData。
  所以「只拷一份 level.json 到另一个世界」得到的只是逻辑坐标——要带上地形得连 `structure.schem` 一起拷，再用 `/ap level place` 摆；
  `export` 只写 JSON、`import` 也只读 JSON（见 `level-config.md`）。`structure.schem` 只有 `capture` 会写。
- **关卡结构存取（第 3 阶段第 1 步）的已知缺口**（是设计取舍，不是 bug）：
  - **不做「收缩到非空气包围盒」**：`structure.schem` 存的是**整个盒子**，盒子四周的空白也要占位置（每格一个 varint，
    只是 gzip 之后很小）。要收缩就得引入 offset 概念并改 `place` 的语义（`origin` 将不再等于最小角）。目前唯一的缓解是
    `capture` / `info` 回显真实 `Files.size`，以及 > 4 MiB 时的一句提示（`StructureMeta.isLargeFile`，
    `StructureMeta.LARGE_FILE_BYTES` / `StructureMeta#isLargeFile`，**提示不是拦截**）。
  - **`place` 不触发邻居/形状更新**：更新标志是 `Block.UPDATE_CLIENTS`（`LevelStructures#place`，与原版 `/place structure` 同口径），
    所以贴上一格后红石/门/流体这类依赖邻居或形状的方块不一定按预期连通；本步只面向地形方块。另：`place` **不清理目标区域**，
    重叠方块被覆盖（回显有明写）。**`place` 本身从不清理目标区域** —— 要清用 `/ap level clear`（分帧、带指纹校验）；
    `place` 是作者快速试摆用的即时写入，两者语义不同，别拿 `place` 当"重摆"。
  - **不校验 `structure` 元数据与 `structure.schem` 的尺寸是否一致**：残状态 `info` 都只**告警**——元数据在、文件不在报
    `structure_file_missing`（同目录还留着旧格式 `.nbt` 时改报 `structure_legacy`），文件在、元数据不在报 `metadata_missing`
    （`AnnihilationCommand#levelInfo`）——告警后照常可用，也不拦后续操作。`place` 用的是**文件里读出来的尺寸**
    （`LevelStructures#place`），元数据只用于展示与预算，所以元数据写错了不会让 `place` 摆偏，只会让 `info` 的数字说谎。
  - **缺 `structure.schem` 时 `import` 照常导入**：只导配置（`AnnihilationCommand#levelImport` 整个函数不读结构文件），
    既不拒绝、也不因为 `level.json` 说有结构而报错。要判断这一关的结构在不在，用 `/ap level info`。
  - **不与第三方工具互通（这是决定，不是遗漏）**：`SpongeSchematic` **只读写自己的 v2 扁平根**，v1 / v3 一律报
    「只支持 Sponge Schematic v2」。借用这个存储方式只是为了压体积，不是为了接入 Sponge 生态。
    名字里带 Sponge 只是沿用了格式名——**别把它当成通用的 `.schem` 读取器**。

    这条是**验证过才下的结论**，不是没试：实测过一份真实第三方工具产出的 `.schem`（31×34×19 = 20,026 位置、
    178 项调色板、20,180 字节 `Blocks.Data`、6 个 block entity、文件 3,991 字节），它的根是
    `{ Schematic: { Version: 3, Blocks: { Palette, Data } } }` —— **v3，我们按设计不读**。
    将来真要做互通，应该**单独加一层**把 v3 归一化成本格式，而不是往 `SpongeSchematic.decode` 里塞版本分支：
    永远不会被执行的分支，正是格式解析器里最藏 bug 的地方（本项目已经踩过一次：一个「兼容 v1」的分支把
    本该报错的输入读成了成功）。

    顺带留一个**体量基线**：那份真实建筑的 v3 文件是 **3,991 字节 / 20,026 位置 ≈ 0.2 B/位置**（密集建筑）。
    我们自己格式对同类密集内容应落在同一量级；若哪天看到某个关卡文件几百 KB，就该查了。
  - **解码对 `PaletteMax` / 调色板索引连续性 / `BlockData` 长度校验偏严**：缺 `PaletteMax`、`PaletteMax` 与实际项数不一致、
    索引不从 `0` 连续编号（中间有空洞）、`BlockData` 按体积读完后还剩字节，全部**拒绝**（`SpongeSchematic.decode`）。
    别的工具若省略 `PaletteMax` 会被拒——这是刻意从严（坏数据宁可报错，不要静默读歪），代价是宽容度低于 Sponge 生态里的
    一些实现；真遇到就按 `level-config.md` 的规格修一遍、或让那个工具重存一份。
  - **内存峰值与换格式前同量级**：两种格式都是**整份读进内存**再摆（解码出一个 `int[]` 索引数组，再 `StructureTemplate.load`
    建模板），换格式改善的是**磁盘**占用，不是内存峰值。`SpongeSchematic.MAX_VOLUME`（32M 格）只是防「文件自称 32767³」的
    OOM 闸，不代表 32M 格真摆得动。
- **关卡清理（第 3 阶段第 2 步）的已知限制**（是设计取舍，不是 bug）：
  - **清理失败会把格子钉在 `CLEANING`，这是刻意的**：指纹校验没通过（盒内仍有实体 / 方块实体 / 方块；**流体不算，见下一条**）→ 任务判失败、
    格子**保持 `CLEANING` 不释放**，于是 `/ap reset` 回 `reset_cleanup_pending`、`/ap start` 回 `cleanup_pending`，**两个都被拒**。
    唯一出口是修好世界内容后重跑 `/ap level clear <name>`（进度用 `/ap level clearstatus <name>` 看）。
    宁可卡住也不静默继承上一关的残骸——看到「关卡卡在 CLEANING、重置和开局都被拒」先读这条，别当 bug 去修。
  - **清理后盒内可能仍有流体（相邻水域 / 岩浆回灌），且不视为残留**：CLEAR 的指纹与 `VERIFY_FILL` 里
    「结构为空气」那一条走**同一个判据** `StructureTask.isClearedEnough`（空气或流体都算「清干净」）。
    理由：盒子清成空气之后，相邻的水 / 岩浆会立刻流回来（盒子本来就有水，或者盒子挨着水域），
    拿「必须空气」判失败等于**任何建在海平面以下的关卡永远清不干净**——实测清 `400,60,400..655,123,655`
    时指纹报 `Block{minecraft:water}[level=8]`，盒内抽样是 **air 2013 / water 163 / lava 2**（见 `testing.md` 的踩点）。
    所以「清理完成」的语义是**本关卡的方块已移除**，**不是**「盒内绝对没有任何方块」；想要连流体一起干净的地形，
    只能自己在水体外面修一圈围堰，清理任务不会替你做。**放宽只放宽流体这一档**：结构为**非空气**的格位仍然
    **严格相等**（那是内容、不是残留，写错或被邻居改形照样判失败）。
  - **玩家被挪出后会掉回已清空的盒子**：挪人落点是盒顶 **+2** 格（`StructureTask.HEADROOM_ABOVE_BOX`），盒子清空后上面没有落点，
    人就掉回盒内——**实测血量不掉**（挪出时清零速度与坠落距离）。不顺手造落脚平台是刻意的：清理任务不该往世界里加方块。
  - **"结构任务已完成"由 `LevelRecord.structureDirty` 表达，格子状态表达不了它**：结束态的格子恒为 `CLEANING`、
    `buildBox` 只表达"这一关涉及哪片地"（FILL 成功后**收窄**、CLEAR 成功后**清空**），两者都不等于"做完了"，所以世界面没有任何字段能说"这件事做完了"。少了这条持久化标记，
    重启会把每个结束态关卡当成"还没清"重清整盒（期间 `/ap reset` 与 `/ap start` 全被拒），更糟的是把
    `/ap level build` 在结束态上的**修复成果清成空气**（而 build 的定位正是"清不干净的关卡用 build 修一次"）。
    写入时机只有三处语义：**入队置 `true` 并落盘**（`beginClear` / `beginFill`，在任何方块写入之前）、
    **任务成功置 `false` 并落盘**、**失败保持 `true`**（世界仍是半完成状态，重启要能继续处理）。
    `recoverPendingCleanup` 与 `isBlockedByCleanup` 都认它；**不要**改回只看 `cellState() == CLEANING`——
    IDLE 下被打断的 clear/build 其格子是 `RESERVED`，那个判据对它们完全失明（跑到一半停服 → 世界半清/半填、
    重启后没任务、`/ap start` 照常放行）。
  - **`registry.flush()` 会阻塞主线程等到 IO 队列排空，这是铁律的一部分，不许为了性能删掉**：原版
    `SavedData#save(File, Provider)` 的实际顺序是 `IOUtilities.withIOWorker(写盘)` → `setDirty(false)`
    （javap 实测）——**脏标记在排队那一刻就清了，不是写完之后**。所以在 `storage.save()` 之后必须调
    `IOUtilities.waitUntilIOWorkerComplete()` 等队列排空；不同步等这一次，`flush()` 返回时磁盘上可能
    还是旧内容，而脏标记已清、后续自动存档也不会补写这一份，紧接着的方块写入就失去了"先落盘"的保护。
    代价是主线程等 IO 队列，所以它只允许出现在入队 / 任务成功这两个**一次性**路径上，逐 tick 路径不许调。
  - **填充（`FILL`）只走显式 `/ap level build`，不接 `/ap start`**：入队结构任务只有三条路径——显式 `/ap level clear`、
    显式 `/ap level build`（先清后填），与**结束态自动清**（`BattleSession#ensureCleanupScheduled`：VICTORY / DEFEAT 一结束就入队；
    会话建立时还会用 `recoverPendingCleanup` 把停在 CLEANING 的关卡重排一次）。开一局**不会**自动把结构摆上。
  - **`build` 的两个范围不一样：填充/校验按结构文件尺寸，清理按「记录里的旧盒子 ∪ 新盒子」**
    （`BuildBox.union`）。所以「换一个更小的结构再 build」会**连上一版留在新盒子之外的残骸一起清掉**，
    而写进世界的地理只由新盒子决定。落盘的是**并集**（崩溃恢复要能清到全部），**成功后收窄回新盒子**
    （`StructureJob#boxAfterFinish`；旧区域已清成空气，留着并集只会让 `buildBox` 随每次换位置无界增长），
    **失败则保持并集**——旧区域还没清干净，重跑 `clear` 才清得到。
    **但这个并集只在两个盒子相接/相交时才成立**：`beginFill` 先用 `BuildBox.touchesOrOverlaps` 判旧盒子与新盒子，
    **不相接就整个拒绝**（`BuildStart.DISJOINT`，回显 `msg.annihilation_protocol.level.build.disjoint`，
    要求先 `/ap level clear <name>` 清掉旧区域），**记录一格不改、世界一格不动、也不构造任何并集任务**。
    **而这句提示是能兑现的**：`clear` 成功后记录里的 `buildBox` 被清空（`StructureJob#boxAfterFinish`：
    已清空的盒子不构成占用），下一次 `build` 就没有旧盒子可判「不相接」，**搬迁到任意新原点直接可用**
    —— 反过来若 clear 之后还留着旧盒子，提示就成了"清完再 build 仍被同一句话拒绝"的死循环。
    `structureDirty` 与 `buildBox` 在同一笔 `flush()` 里落盘，所以磁盘上不存在「标记已清、盒子已无」
    与「标记仍在、盒子已无」的中间态（后者会落到 `ensureCleanupScheduled` 的 forceRelease 兜底分支）。
    理由是几何事实：两个盒子隔得远时，外接并集框住的是**两者之间的空白**，拿它去清就是铲平中间——
    实测一个 `24×16×24` 的旧盒子和 600 格外的 `3×16×5` 新盒子，并集是 **603×16×205** 的巨盒，
    一次 `/ap level build` 连带移除盒内 371 个实体（日志见 `testing.md`「为什么不能无条件并集」）。
    **同样刻意不做"自动先清旧区再建"**：一条命令里串两次不可逆改动，人就看不到中间状态了。
    反过来换成更大的结构时，新盒子内的空气格必须真的是空气，否则 `VERIFY_FILL` 判失败并**保持 `CLEANING` 不释放**。
  - **填充校验比「摆完」更严，这是刻意的**：判据是「结构里非空气的格子 == 记录的状态」且「结构里空气的格子 ==
    清干净（空气或流体，`StructureTask.isClearedEnough`——水 / 岩浆从盒外回灌，不由填充控制）」。
    写方块用 `Block.UPDATE_CLIENTS`（与 `place` 同口径、不做邻居更新），但原版仍会按邻居刷新连体方块（栏杆 / 楼梯 / 围墙 / 铁轨）
    的形状；这类结构若出现「期望 X，实际 Y」，说明的是**逐格一致**这条判据的真实边界，不是写漏了——
    要放宽就得改判据本身，别在状态比较上打补丁。
- **未配完的关卡也能导出、也能导回，但导入只会警告不完整**：`/ap level export` 不看 `missingSetup()`，
  导入时 `missingSetup()` 非空也只警告（先换上配置，再报告缺什么，`AnnihilationCommand#levelImport`）。
  后果是一份「缺蓝门」的 JSON 能一路导入成功，开打才被 `/ap start` 拦住——这是刻意的（导出=存快照），
  **别把导入成功的回显当成「这关能打」**；能不能开打只由 `/ap start` 的 `checkStartable` 判定。
- **`name` 只是显示名，文件名才是身份**：JSON 里的 `name` 与文件名不一致时只提示、不覆盖、不拒绝（`AnnihilationCommand#levelImport`），
  关卡名取文件名。所以改 JSON 里的 `name` **不会**改名（要改就重命名文件），而它拼错也不影响导入——它不参与任何判定。
- GeckoLib 资产是占位模型；占位贴图为纯色。
- **`operator_deployer` 物品没有模型与贴图**（`models/item/operator_deployer.json`、`textures/item/` 均不存在）：
  客户端启动会打 `Unable to load model: 'annihilation_protocol:item/operator_deployer'`，物品栏里显示为缺失模型。
  只影响观感——部署逻辑已实测正常（右键 `deploy_tile` 能成功部署）；等专用贴图到位后一并补。
- 敌人的"逻辑状态"目前由表现枚举 `EnemyAnimState` 兼任（`serverTick` 用早退表达"被阻挡"），
  规划 §6.3 的"到达蓝门/死亡"只存在于会话侧；**加技能/远程前建议先收拢成显式状态机**。
- `BattleSession` 仍同时管追踪表/胜负/快照节流/残留清理（生成队列已抽成 `battle/SpawnQueue`）；
  写 UI 之前建议继续拆分追踪表。
- **DP 上限不在 UI 显示**：`DP_SYNC` 只发 `double balance`，不带 `Config.dpCap`，所以 `DpBarWidget` 只能画出
  「部署点数 X.X」，玩家看不到自己离上限还差多少。要显示上限必须改协议（多一个参数或改成上限/余额两段），**已决定推迟**。
  这不是漏做——把上限硬编码到客户端会和服务端配置分叉，那比不显示糟。
- **撤退回执只在失败时弹 action bar**：成功时**完全没有提示**，靠卡面从蓝色变灰色（进再部署冷却）反馈。
  这是刻意的（成功再弹一条只是噪音），但也意味着「点了一下、画面没变化」时**没有成功回执可查**——
  只有日志 `[AP] 撤退请求 槽位 N -> SUCCESS`（需 `debugLogging=true`）能证明它真的执行了。
- **`tickDp` 刻意不标脏**（与 `levelTicks` 同口径）：逐 tick 标脏等于每 tick 落盘一次。代价是
  **两次结构变化之间硬崩/被强杀**时，这段自然回复的 DP 会丢；正常停服不会丢（`SessionManager.pauseAllRunning` 会标脏并随后存档）。
  结构变化 = `start` / `reset` / 扣费 / 撤退 / 载入作废，它们都会把当时的最新余额一并带进存档。
- **撤退当 tick 的 `DEPLOY_LIMIT` 会多算那个已撤走的干员**（多算 1）：`discard()` 掉的干员要等下一 tick
  `refreshLoadedEntities()` 才从追踪表摘除，所以同一 tick 内 `session.operatorCount()` 仍把他算进去。
  **下一 tick 自愈**，单 tick 内玩家不可能连做两件事；代码注释里已写明**不修**（修它就要在撤退里手动摘追踪表，
  那会破坏「摘表只有 `refreshLoadedEntities` 一处」这条单一出口）。
- **拖拽部署与点卡撤退这两个手势只能人工验证**：LDLib2 的事件派发**不认合成调用**——
  反射调 `Screen.mouseClicked/mouseReleased` 返回 `false` 且什么都不会触发；`glfwSetCursorPos` 在无真实输入的环境里
  也移不动光标（窗口有焦点也无效）。所以 AutoJS 只能覆盖到「`ClientDeployRequest.send` 之后的发包—服务端—回执」这一段，
  手势本身必须人动手点一次。人工步骤与预期见 `testing.md`「撤退」小节。
- **`/ap level clear` / `build` 会把盒内的标记方块清成空气，清理成功后只清掉`落在被清盒子内`的配置点**：
  清盒阶段逐格 `setBlock(AIR)`，盒内的标记方块随之消失；而正常关卡的红门 / 蓝门 / 路径点**本来就在关卡区域内**。
  **配置的清除是清理成功那一刻显式做的**（`BattleSession#tickStructureTask` → `LevelDefinition#clearLayoutInside`，
  与「释放格子 / 清空 `buildBox` / 清 `structureDirty`」同一笔 `flush()` 落盘）——**不再靠标记方块的 `onRemove` 副作用**，
  那个副作用已删除。**盒外的配置点原样保留**：清理只保证这个盒子是空气，盒外的方块与盒外的点都还在世界里，
  而配置点本来就可以有意摆在盒外（`capture` 的告警正是这么说的）。所以「清理成功」不等于「关卡还在」：
  盒内的点没了，要么 `build`（按 `level.json` 的偏移把布局重建回来），要么重跑 `/ap config|region|path`。
  两条命令的回显末尾都已说明这一点（`level.clear.started` / `level.build.started`）。
  **刻意不跳过标记方块**：指纹校验要求「盒内不得有方块（流体不算残留）」，跳过标记方块会让校验与清理自相矛盾——
  那属于另一个设计决定，不是这里顺手能改的。
- **盒内的点被清完、又没有别的点时，整份布局为空，此时再 `export` 会写出空布局**（已知行为，不是 bug）：
  spawn / gate 键缺失、`deployRegion` / `path` 是空数组、`origin` 退化成 `[0, 0, 0]`
  （`LevelDefinition#origin() == null` 时按 ZERO 换算；只要还剩任何一个点，`origin` 就不动）。
  布局确实被清空了（见上一条），导出只是如实反映。**要保住配置，请在 `clear` / `build` 之前先备份 `level.json`**
  （或 `export` 一份别的名字）——反过来，把这样一份空布局 `import` 回去会把这一关的可部署区真正清空。
- **`battle` 层的校验文本是硬编码中文，英文客户端也会看到中文**：`WaveRules.validate`（约 30 处）与
  `LevelJson`（约 30 处）的 issues 经 `Component.literal` 直出，不走 lang。这是 `AGENTS.md`「编码约定」
  里明确开的豁免：读者是**摆关卡的作者**（`/ap wave add`、`/ap level import` 的回显），不是玩家；
  把 60 条机械搬进 lang 只会让"改一条校验文案要改三处"。
  **豁免不许扩大**：玩家可见的反馈 / UI 文案仍然必须走 `Component.translatable` + 两份 lang。
- **整包 `gradle build` 在本机跑不通**：`build/`（含 `build/generated/sources/modMetadata/...`）的 ACL 缺当前身份，
  写进去就是"拒绝访问"。这是环境问题不是源码问题，所以验收只能到 `compileJava`（`--rerun-tasks` 实跑）
  + 裸 JVM `Selftest` + 游戏内 `/ap selftest`；命令与绕法见 `build-and-run.md`。
