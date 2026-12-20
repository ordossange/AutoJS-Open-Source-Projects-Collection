# 框架使用约定（GeckoLib / LDLib2 / UI）

> 分离自 `AGENTS.md`；其中的红线（runtime 禁止 import LDLib2/GeckoLib、RPC 参数限制、必须加载 skill 等）同时列在 `AGENTS.md`。

## GeckoLib（实体模型/动画）

- 实体实现 `GeoEntity`：`registerControllers(AnimatableManager.ControllerRegistrar)` + `getAnimatableInstanceCache()`
  （缓存用 `GeckoLibUtil.createInstanceCache(this)`）。
- 动画控制器：`new AnimationController<>(this, "main", 5, handler)`，handler 内
  `state.getController().setAnimation(RawAnimation.begin().thenLoop("move"))` 并返回 `PlayState.CONTINUE`；
  一次性动作（攻击）用 `.triggerableAnim("attack", RawAnimation.begin().thenPlay("attack"))` + 服务端 `triggerAnim("main","attack")`。
- 渲染器直接 `new GeoEntityRenderer<>(ctx, ENTITY_TYPE.get())`，**不要**再写自定义 GeoModel：资产路径由实体注册名自动推导为
  `assets/annihilation_protocol/geo/entity/<name>.geo.json`、`animations/entity/<name>.animation.json`、`textures/entity/<name>.png`。
- 渲染器注册用 NeoForge `EntityRenderersEvent.RegisterRenderers`（见 `client/ClientSetup`）。
- 现有资产是手写占位模型（3~5 个 cube + 纯色 64×64 贴图 + idle/move/attack），替换为 Blockbench 导出时**保持同名同路径**即可。
- 动画名固定 `idle`/`move`/`attack`，控制器名固定 `main`。

## LDLib2（本版只用网络层，UI 见下节）

- 自定义包一律用 `@com.lowdragmc.lowdraglib2.networking.rpc.RPCPacket("id")` 标注**静态方法**；
  `RPCPacketDistributor.rpcToServer/rpcToPlayer/rpcToAllPlayers/rpcToTracking` 发送。
  LDLib2 在它自己的 `CommonProxy` 里用 ASM 扫描全部 mod 的 `ModFileScanData`，我们的端点会自动注册，不需要手写 payload。
- **参数类型限制**：只支持能解析成 `IDirectAccessor` 的类型（基本类型、String、Enum、UUID、BlockPos、
  ResourceLocation、Component、ItemStack 等）。**Collection / Map / 数组不能作为参数**（会抛
  `Accessor for type ... is not a ManagedAccessor`）。需要传列表时用字符串编码或分多次发送。
- 处理器在主线程执行（NeoForge `PayloadRegistrar` 默认 `HandlerThread.MAIN`），可直接操作世界与实体。
- 用 `RPCSender#isServer()` 判断来源，`asPlayer()` 拿发信玩家（客户端→服务端时非空）。
- 客户端发请求的唯一出口是 `client/ClientDeployRequest`（不要在 `network` 包放客户端类）。
- 现有 **7 个**端点（通道名见 `network/APChannels`，处理函数见 `network/APPackets`）：
  - `battle_snapshot(state,gateHp,gateMaxHp,remaining,alive,wavesFired,wavesTotal)`（S2C，**按维度**只发给 `level.players()`；
    共 **7 个标量**。后两个是波次进度，跟着同一个包走而**不另开端点**：拆成两条通道会让 HUD 的「波次」与「蓝门/剩余」
    短暂来自两份不同的快照。**7 个参数实测可用**（客户端 `received()` 为 true、七个字段全部正确落地），但 LDLib2 对
    参数个数**没有文档化的上限**，这是经验证据——再扩字段前先确认端点仍能注册、参数仍能落地）；
  - `deck_state_sync(encoded)`（S2C，**per-player** 的**整卡组**镜像：一个字符串，格式见本列表末条的「整卡组字符串格式」）。
  - `dp_sync(balance)`（`APChannels.DP_SYNC`，S2C，**per-player** 的部署点数：一个 `double`，不传集合）。
    共享模式下所有人同值，独立模式下每人一份——池子归属由服务端 `DpRules#balanceFor` 解析，客户端不判断；
    结构变化即时推，RUNNING 期间按 20 tick 节流补推。**只发余额、不发上限**（上限要改协议，已决定推迟）。
  - `deploy_request(pos,slot)`（C2S）。`slot` 传 `APChannels.SLOT_CURRENT = -1` 表示「用服务端记录的当前选中槽位」：
    选中槽位是服务端 per-player 的内存态，客户端读不到，所以物品右键只能发这个哨兵（真实槽号恒 >= 0，不会撞车）；
  - `deploy_result(result)`（S2C，**一个** `DeployResult` 枚举）：客户端只拿它拼一条动作栏提示。
    曾经还带 `int remainingCooldown`（负哨兵表示「与冷却无关」），但客户端零消费方，已删除；
    每个槽位的剩余冷却本来就已经随 `deck_state_sync` 的整卡组镜像下发；
  - `retreat_request(slot)`（`APChannels.RETREAT_REQUEST`，C2S，一个 `int`）：点在场（蓝色）卡触发，只带槽位号——
    撤退作用在**发送者自己的**槽位上，主体由 `RPCSender` 决定，服务端一律重新校验；
  - `retreat_result(result)`（`APChannels.RETREAT_RESULT`，S2C，一个 `RetreatResult` 枚举，按序号传输）：只回给发起者、不按维度广播。
- **整卡组字符串格式**（`battle/DeckCodec`，`DECK_STATE_SYNC` 用）：schema 13 起每槽**固定 6 段**
  `slot:defId:state:cooldown:cost:skill`，槽位之间用 `|` 分隔，例如
  `0:operator_guard:READY:0:10:debug_range_up|1:operator_caster:COOLDOWN:120:12:|2::READY:0:0:`。
  冷却段**恒存在**（非冷却态写 0）；`cost` 是服务端算好下发的**事实**，客户端只显示；
  `skill` 是服务端计算后的有效技能（单技能自动也在这里体现）。旧的 3/4/5 段格式仍可解码（缺失字段按 0/空）。
- **技能选择 RPC**：`skill_select_request(int slot, String skillId)`（C2S）与 `skill_select_result(SkillSelectResult)`（S2C）；
  服务端校验 IDLE/槽位/允许清单，成功后重推 `DECK_STATE_SYNC`；客户端只发请求，不本地改 Deck。
- **不要**用 LDLib2 的 `@DescSynced/@Persisted/@RPCMethod`：那套声明式同步仅对 BlockEntity 提供 holder
  （`syncdata/holder/blockentity/*`，只发给 tracking chunk 的玩家）。关卡状态是全球性的，因此走
  `SavedData`(持久化) + RPC 广播(同步)，这也是当前架构的既有决定，改动前先讨论。

### 物理端 ≠ 逻辑端（写 C→S 端点前必读）

**实测踩过的坑，一条端点因此静默失效了整整一轮。**

`FMLEnvironment.dist` 是**物理端**——它回答「这个 JVM 跑的是客户端 jar 还是专用服务器 jar」，不是「当前这行代码跑在哪一侧」。
单人游戏是集成服务器，客户端与服务端在**同一个 JVM** 里，所以 `dist` 在那里恒为 `CLIENT`。

- **C→S 端点绝对不能用 `dist.isClient()` 做守卫**：那等于让单人下的每条请求都在第一行返回，
  而且**没有任何报错**（不抛异常、不打日志），表现为「按钮点了没反应」。这个 bug 已踩过一次
  （`RETREAT_REQUEST`）。
- 要判断「现在是不是服务端」，只能用**事实**而不是文件名：
  - `sender.asPlayer()` 是否拿得到玩家（拿不到就不是客户端发来的）；
  - `player.level() instanceof ServerLevel` 是否成立；
  - `level().isClientSide()` 是否为 `false`。
- **S→C 端点用 `sender.isServer()` 挡客户端代码**（不再用 `dist.isClient()`）。它不是「物理端的另一种写法」，
  而是**方向事实**：反编译 LDLib2 2.2.28 的 `networking/both/PacketRPCPacket` 可见，客户端收包路径 `executeClient`
  （日志原文 `Received rpc payload packet from server`）构造的是 `RPCSender.ofServer()`（`isServer()` 恒 `true`），
  服务端收包路径 `executeServer` 构造的是 `RPCSender.ofClient(player)`（`isServer()` 恒 `false`）。
  于是 `isServer()` 同时满足两件事：准确表达「这个包从服务端来」，以及在专用服务器上恒不成立
  ——**「专用服务器不该加载客户端类」这条（`AGENTS.md` 分层红线 5）因此照旧成立**，
  因为专用服务器不可能收到「发送者是服务端」的入站包。

范式见 `network/APPackets#onRetreatRequest` 的 javadoc——它把「为什么不能判端」和「能判什么」都写在方法上方，
新写 C→S 端点时照抄那段判断逻辑即可。

## 部署界面（已实现）

按 `B` 打开（`client/ClientSetup` 注册键位，可在选项里改键）。分层不变：`runtime` 零改动，`network` 只加通道，
UI 全部在 `client/ui/` 且带 `@OnlyIn(Dist.CLIENT)`。

| 类 | 职责 |
|---|---|
| `DeployScreen` | `ModularUIScreen` 子类；`shouldCloseOnKeyInventory(false)` 防拖拽途中按 E 关屏 |
| `DeployRootWidget` | 满屏透明竖向 flex，`justifyContent: flex-end`（上半区留给世界交互） |
| `DeckRosterWidget` | 12 槽卡列表，每 tick 只读 `ClientBattleState.deckSlots()` |
| `SlotCardWidget` | 单槽卡：显示费用 / 拖拽发起 / 落点判定 / 发部署请求 / 点在场卡撤退 |
| `DpBarWidget` | 部署点数读数（未同步时显示灰字，不显示 0） |
| `CursorBlockPicker` | 光标屏幕坐标 → 世界射线 → `BlockPos` |

**数据流**：`DECK_STATE_SYNC`（一个字符串，编码见 `battle/DeckCodec`）→ `ClientBattleState.applyDeckState` → roster 每 tick 读。
**请求流**：拖拽松手 → `CursorBlockPicker` 拾取 → 是 `deploy_tile` 才 `ClientDeployRequest.send(pos, slot)` → 服务端校验 → `deploy_result`。

**两个踩过的点（改动前必读）**：
1. **射线不能取 `RenderSystem.getProjectionMatrix()`**：`GameRenderer#render` 在 `renderLevel()` 之后会把它覆盖成 GUI 正交矩阵且不恢复，
   而鼠标松手发生在帧之间——那样算出来的射线是垃圾，**且不会报错**。正确来源是 `RenderLevelStageEvent.Stage.AFTER_LEVEL` 给的
   `getProjectionMatrix()`/`getModelViewMatrix()` 与 `getCamera()` 位置。
2. **拾取必须用 `ClipContext.Block.OUTLINE`**：`deploy_tile` 是 `noCollission()`，用 `COLLIDER` 永远打不中。

- **常驻叠层（HUD）用 LDLib2 的 `ModularHudLayer`**（`client/HudLayer`），注册点是客户端 **MOD 总线**上的
  `RegisterGuiLayersEvent#registerAboveAll(id, layer)`。它本身就是 NeoForge 的 `LayeredDraw.Layer`，所以与所有原版
  HUD 元素共用同一条绘制管线；HUD 会长成多分组 / 多进度条 / 可交互，那时手绘几何与「复用不了部署界面 widget」
  都会变成硬成本，所以趁它只有几行文字时就搬。
  **三个必须记住的点**：
  1. **注册时不要构建 UI**——`RegisterGuiLayersEvent` 触发时样式表 / Sprite / 世界状态都不可用，
     `ModularUI` 必须延迟到第一次渲染再建并 memoize（`HudLayer#getModularUI` 用一个字段表达，等价于官方文档的 `Suppliers.memoize`）。
  2. **UI 会填满整个屏幕**，并在窗口分辨率变化时自动 `init` 重新布局；定位靠百分比 + 内边距（或 `positionAbsolute` + left/top），
     **不能**沿用「绝对屏幕坐标」的原版思路。
  3. **`LayeredDraw.Layer` 在开着界面时仍会被调用**（原版 HUD 在界面背后也画），所以「开着 `mc.screen` 整块让出」
     必须由 HUD 自己判；框架只负责每帧调你。
  `ModularHudLayer` 默认实现打开 `setTickWhileRending(true)`：UI 每帧 tick 一次，数据在 `UIEvents.TICK` 上重读
  `ClientBattleState`（没有推送管道、没有节流）。
- 写任何 LDLib2 UI/同步代码前必须加载 `/lowdragmc-reference` skill（见文末「LDLib2 开发参考」）。

## LDLib2 开发参考

编写任何 LDLib2 相关代码（UI、节点图、Sync 注解同步、Configurable、编辑器框架）时，**必须先加载 `/lowdragmc-reference` skill**，它基于 LDLib2 官方文档与源码校对，包含：

- **UI 系统** — ModularUI/UIElement 生命周期、Taffy 布局、LSS 样式、数据绑定（SyncStrategy）、事件传播（捕获/目标/冒泡）、30 个组件、13 种 IGuiTexture
- **Sync 同步** — `@Persisted`/`@DescSynced`/`@ReadOnlyManaged` 等注解、三种脏检测 Ref 策略、RPC 双向通信
- **Configurable** — `@Configurable` 注解族、ConfiguratorAccessors 查找机制、Inspector + History
- **节点图工具包** — Graph/GraphModel/Node/TypeHandle 三层架构、变量黑板、子图、Context/Block 节点
- **编辑器框架** — Editor/View/Resource/Project、SplitView 布局树、IResourcePath Codec 版本

不要在未加载该 skill 的情况下直接生成 LDLib2 代码，尤其是 UI XML 布局、节点图注册和同步注解类。
