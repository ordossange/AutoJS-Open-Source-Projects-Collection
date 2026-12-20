# 关卡配置与部署规则

> 分离自 `AGENTS.md`。命令树、标记方块行为与部署判定的完整语义。

## 关卡配置入口（命令 + 标记方块）

`/ap status`、`/ap start [count] [interval]`、`/ap pause`、`/ap resume`、`/ap reset`、`/ap spawn <count>`、
`/ap deploy <slot> [pos]`（按**卡组槽位**部署）、`/ap deploy debug <operatorId> <pos>`（op 测试后门）、
`/ap deck set|clear|select|list`、`/ap wave list|add|entry|remove|clear`、`/ap config setspawn|setgate`、
`/ap region add|remove|fill|clear|list`、`/ap tile list`、`/ap path add|clear|list`、`/ap level list|export|import|capture|place|info`、`/ap grid`、`/ap selftest`、`/ap skill list|select|clear`、`/ap debug verify`、`/ap debug skill list|cast|clear|status`。
权限等级 2。`/ap deploy <slot>` 与 `/ap deck *` 都要求执行者是玩家——卡组是 per-player 的，没有玩家就没有槽位可查
（`DeployService.deploy` 收到 null 玩家直接返回 `SERVER_ERROR`）；无玩家的脚本/控制台只能走
`/ap deploy debug <operatorId> <pos>`（`DeployService.deployByOperatorId`）。
`/ap deploy <slot>` 省略 `pos` 时在**玩家脚下**那一格部署。`/ap spawn` 是按当前间隔入队（不是全部立即出现）。
`/ap config setspawn|setgate`、`/ap region add|remove|fill|clear`、`/ap path add|clear` 与卡组命令、`/ap wave *`、`/ap level *` 一样**锁 IDLE**；只读的 `region list` / `tile list` / `path list` 不受门控。
`/ap debug verify` 是**只读**不变量诊断（状态 / 计数 / roster / 代际 / 追踪表 / 槽位归属 / 已加载无主实体），发现问题时逐条列出并让命令返回失败；不修任何状态。`/ap debug skill status` 也是只读查询；`list` 只读注册表；`cast` / `clear` 是**调试写入口**，会改 LevelRecord.skillStates 并落盘，命令会先回一行调试写警示。`/ap skill list` 只读；`/ap skill select <slot> <skillId>` 是正式技能选择写入口，只允许 IDLE，且按玩家+槽位保存到 Deck。回归用例见 `testing.md` 的「权威数据 P0/P1/P2 回归」与「技能系统基础实测」。
所有玩家可见文案走 lang 键 `msg.annihilation_protocol.*`（含血条名字牌 `hp_tag`），禁止在 Java 里硬编码中文用户文案；
**例外**：`battle/Selftest` 的失败原因是开发者诊断输出，允许保留中文字面量。

关卡配置**只有命令一个入口**，都只写 `LevelDefinition`：

- **命令**：`/ap config setspawn|setgate`、`/ap region add|remove|fill|clear|list`、`/ap path add|clear|list`。
  参数支持相对坐标，站在目标方块上敲 `/ap config setgate ~ ~ ~` / `/ap region add ~ ~ ~` 即可，不必手敲绝对坐标。
  （另两个整体写入口：`/ap level import` 整份替换、`/ap level build` 在填充成功后按 `level.json` 整份重建布局。）
- **标记方块**（`registry/ModBlocks`：`red_gate` / `blue_gate` / `path_point`，都是普通 `Block`）是**纯视觉标记**：
  **放下不写配置、破坏不删配置**，红门/蓝门也不再"只允许一个"。约定只剩视觉部分：
  - 无碰撞箱、可空手瞬间破坏、**没有方块实体**；物品栏见 `registry/ModCreativeTabs`。
  - 能被 `/ap level capture` 收进结构文件、被清理逻辑当成普通方块清成空气、破坏后掉落自身。
  - 为什么去掉副作用：方块无法知道自己属于哪一关，并行多关卡时"放下即写配置"必然写错关卡；
    而且它让"世界里摆了哪些方块"与"配置是什么"两条路径互相污染——配置只该由命令写。

## 战斗维度（`annihilation_protocol:battle`）

关卡跑在自建维度里，不是主世界。整个维度只有**两份数据文件**，**零 Java 代码**：

| 文件 | 作用 |
|---|---|
| `data/annihilation_protocol/dimension_type/battle.json` | 维度类型：高度范围、光照、天气/时间 |
| `data/annihilation_protocol/dimension/battle.json` | 维度本体：生成器与生物群系 |

（都在 `src/main/resources/` 下。两件的注册 id **都叫 `annihilation_protocol:battle`**，但分属 `dimension_type` 与 `dimension` 两个注册表。）

### 参数与「为什么这么填」

| 字段 | 值 | 理由 |
|---|---|---|
| `min_y` / `height` / `logical_height` | `0` / `256` / `256` | 可建造 `0..255`（`maxBuild` 是排他上界 256）；比主世界 `-64..319` 少了底下 `-64..-1` 那 64 格无用空间，区块 section 从 24 个降到 16 个（**每区块少 8 个**） |
| 生成器 | `minecraft:flat` + 单层 `minecraft:bedrock`（`layers[0].height: 1`） | 只有一层地板，其余全是空气；原版超平坦就是一张层表，不需要自定义 `ChunkGenerator` |
| `biome` | `minecraft:the_void` | **不刷怪 + 无地形特征的关键**：该群系的 `spawners` 与 `features` 本来就是空的 |
| `features` / `lakes` / `structure_overrides` | `false` / `false` / `[]` | 无树草矿、无湖、无结构（空表即不生成） |
| `natural` | `false` | 关掉天气与昼夜循环 |
| `fixed_time` | `6000` | 把时间钉在白天，关卡里不会天黑 |
| `ambient_light` | `0.1` | 留一点环境光，将来关卡有屋顶时不至于全黑 |
| `monster_spawn_light_level` | `{"type": "minecraft:constant", "value": 0}` | 只在光照 0 生成——**双保险**；真正的不刷怪靠 `the_void` 的空 `spawners` |

### 怎么进去

```
/execute in annihilation_protocol:battle run tp @s 0 1 0
```

**落点写 `y=1`，别往高了写**：地板只有 `y=0` 这一层，落在高处会摔下去。实测落点 `y=1` 是 `onGround = true`、`hp` 不掉。

### 不需要 Java 代码（零代码接入，别去找注册入口）

`LevelRegistry` 是 **overworld 的 SavedData**（不是每维度一份），`SessionManager.ensureSession(level)` **按维度懒创建**会话：
`registry.ensureForDimension(level)` → `byDimension(level.dimension())`；命令侧同样按当前维度取记录
（`AnnihilationCommand#activeSession`）。所以新维度只是「又一个 `ServerLevel`」，既不需要注册表项，也不需要迁移代码或读写兼容分支。

### 两条实测换来的后果（细节见 `limitations.md`）

- **改完维度数据包，旧世界可能加载失败**：静默退回标题画面，日志里没有任何异常。**测试与使用都必须用新世界。**
- **改了 `height` / `layers` 之后必须删 region**，否则已生成的区块永远保持老地形，看起来像「改了没生效」。
  重置办法：停服 → 删 `<世界>/dimensions/annihilation_protocol/battle/` → 重进。

地形与「不刷怪」的可复跑用例见 `testing.md`「战斗维度回归」。

## 波次表与波次驱动（波次系统）

波次表是**关卡配置**，写在 `LevelDefinition.waves`（NBT 增量键 `waves`，缺键 → 空表；空表不影响 `isConfigured()`）；
「这一局已经触发过哪几波」是**本局进度**，写在 `LevelRecord.firedWaves`（0 基下标列表，schema 5）。
触发口径的唯一权威是 `battle/WaveRules.isDue`（纯函数，`/ap selftest` 全覆盖），四种触发器：

| 触发器 | 命令写法 | 成立条件 |
|---|---|---|
| `ON_LEVEL_START` | `add onstart` | `elapsedTicks == 0`（开局那一 tick，天然只成立一次） |
| `AFTER_DELAY` | `add delay <ticks>` | `elapsedTicks >= ticks`（到期后恒真，去重靠 `firedWaves`） |
| `ON_WAVE_CLEARED` | `add cleared` | `alive == 0 && pending == 0 && elapsedTicks > 0` |
| `ON_GATE_BELOW` | `add gate <pct>` | `gateMaxHp > 0 && gateHp * 100 <= pct * gateMaxHp`（pct 为百分比 0..100，**用乘法**——整数除法会把 3/7 算成 42%，边界永远测不出来） |

**`ON_WAVE_CLEARED` 判的是 `pending`（生成队列里还没出场的数），不是 `remaining`**：波次改成「触发时追加」之后，
`remaining` 在两波之间本来就归零，拿它判清波会恒假 → 清波波次永不触发 → 而胜利又要求所有波次都已触发 →
整关永远判不了胜。`elapsedTicks > 0` 也不能省：开局那一 tick 场上与队列本来就都是空的，少了它第一波会在同 tick 连发。
（`pending` 在这里只用于判「清波」，**判胜负仍然只认 `remaining`**——见 `AGENTS.md`「不可动摇的语义 · 波次」。）

命令树：**所有波次序号都是 1 基**（内部 0 基），且 `list` 在内的**全部子命令都要求关卡 IDLE**
（`error.config_locked`；作战中改波次等于凭空续怪，暂停中改会破坏暂停快照）：

- `/ap wave list`：每波一行（序号 / 触发器 / 条目摘要），触发过的标 `[已触发]`，最后逐条列出配置问题（与 `add` / `entry` 的拒绝理由同源）。
- `/ap wave add onstart <defId> <count> [interval] [delay]`
- `/ap wave add delay <ticks> <defId> <count> [interval] [delay]`
- `/ap wave add cleared <defId> <count> [interval] [delay]`
- `/ap wave add gate <pct> <defId> <count> [interval] [delay]`
- `/ap wave entry <waveIndex> <defId> <count> [interval] [delay]`：往已有波追加条目（越界回 `error.wave_out_of_range`，不静默忽略）。
- `/ap wave remove <waveIndex>` / `/ap wave clear`。

`[interval]` 是条目内相邻两个敌人的间隔 tick，`[delay]` 是相对**本波触发时刻**的延迟；两者都省略即全部立即排队。

**写入是全有或全无**：`add` / `entry` 先构造临时 `WavePlan` → `WaveRules.validate` 校验**整张表** → 有问题就**一条都不写**
并把中文问题原样回显（带「波次 N 条目 M」定位）。反之 `remove` / `clear` **刻意不校验**——要能删掉坏配置、也要能删空整张表。
后果是存在一条绕过写入校验的路（删掉开局波、只留 `cleared` 波），所以**两条 `/ap start` 路径在开打前都会跑
`WaveRules.canAnyWaveStart`**，开不了局就拒绝（`error.wave_cannot_start`，与 `validate` 共用同一份判定）。

`/ap start` 分两条路径，口径不同：

- 波次表**为空** → 走老路径 `/ap start <count> [interval]`，行为与波次系统之前**一字未变**。
- 波次表**非空** → 只能用无参 `/ap start`（数量与节奏全部由波次表决定，回显「由波次表驱动（共 N 波）」）；
  有参形式会被拒绝（`error.start_waves_count_conflict`）——预置数量与波次追加会叠加，"这局到底该有多少敌人"就没有答案了。

**胜利条件随之变化**：`remaining == 0 && alive == 0 && 蓝门存活 && （波次表为空 或 所有波次都已触发）`，
纯函数唯一出口是 `WaveRules.isVictorious`。别只留前半段：第 1 波打完、第 2 波还挂在定时器上时 `remaining` 同样是 0。

## 关卡 JSON 与结构存取（`/ap level list|export|import|capture|place|info`）

关卡定义的导出/导入：把 `LevelDefinition` 的逻辑坐标整份写成 JSON，也能整份读回来；结构存取再把地形方块存成一份
`structure.schem`（Sponge Schematic v2）并原样摆回去。**除 `info` 外，五条命令都要求关卡 IDLE**（与 `/ap wave` 同一道闸
`AnnihilationCommand.checkConfigEditable`，调用点在 `AnnihilationCommand#checkConfigEditable` 的各分支里）——
导入会整体换掉配置、导出会把当前配置冻结成文件、捕获与摆放会改世界或改元数据，作战中做这些都会让
「这一局到底按哪份配置跑」没有答案。`info` 是**纯文件读取**：既不碰世界、也不走 `activeSession`
（`AnnihilationCommand#levelInfo`）——`ensureSession` 本身是有副作用的（首次调用会载入持久化数据并对实体做接管），
只读命令不许触发它。

| 命令 | 行为 |
|---|---|
| `/ap level list` | 列出**两种布局**（目录 `<name>/` 里有 `level.json` 的、以及旧单文件 `<name>.json`），命中当前关卡名的行尾加「（当前关卡）」（比较忽略大小写），每行再标出形态（目录 / 旧单文件）与「（含结构）」。目录不存在只报「0 个文件」，**不建目录**——只读命令不许有副作用。 |
| `/ap level export <name>` | 把当前 `LevelDefinition` 写成 `<name>/level.json`：目录不存在就建（幂等）、UTF-8 写出、回显**绝对路径**。导出不看配置完不完整，**但要求 `origin` 已设定**：未设定直接拒绝（不猜锚点——`buildBox` 的 origin 或点位最小角都没有理由等于真实锚点），先 `/ap level capture` 一次。**只写 level.json，不搬 `structure.schem`**——结构本体是 gzip 的二进制块，改名复制一份既不必要也容易过期（`AnnihilationCommand#levelExport`）。 |
| `/ap level import <name>` | 读文件并**整体替换**当前关卡配置（`AnnihilationCommand#replaceDefinition` → `LevelDefinition#copyLayoutFrom`）：spawn / gate / path / deployRegion **连 `origin` 一起原子换掉**（`replaceLayout` 整份写，失败时一个字段都不写），而且**「origin 未设定」这个状态也照样跟过来**（只走 `replaceLayout` 会把"没定锚"悄悄变成"锚点 = ZERO"）。`structure` 元数据与 `waves` 单独换，`firedWaves` 清空（波次表可能整体换了，旧下标对新表无意义）。**缺 `structure.schem` 不拒绝**（见 `limitations.md`）。 |
| `/ap level capture <name> <from> <to>` | 把 `[from, to]` 盒子（含两端）存成 `<name>/structure.schem`（Sponge Schematic v2），并把尺寸与非空气方块数写进同一目录 `level.json` 的 `structure` 段。**不捕获实体，但捕获 block entity**。 |
| `/ap level place <name> [origin]` | 把 `<name>/structure.schem` 摆到 `origin`（**最小角对齐**）。省略 `origin` = 玩家脚下对齐的整数格（`BlockPos.containing`，`AnnihilationCommand#levelPlace`）；控制台没有「脚下」，必须显式给坐标。**读到同名的旧 `.nbt` 会直接拒绝**：「旧格式已不再支持（…），请重新 capture 这个关卡的结构」（`LevelStructures#readDecoded`）。**不清理目标区域**（回显里有一句明写）。 |
| `/ap level info <name>` | 纯读：尺寸 / 体积 / 非空气方块数 / 结构文件的真实大小（`Files.size`）/ 有没有结构文件 / 是不是旧版单文件。**`structure.schem` 不在时会先看同目录有没有旧格式 `.nbt`**：有就报「旧格式已不再支持，请重新 capture」，而不是「文件不存在」（与 `place` 同一句话）。 |
| `/ap level clear <name> [from to]` | 清理该关卡的**世界包围盒**（`LevelRecord.buildBox`）：分帧进行（`Config.structureSectionsPerTick`，默认 8 段/tick），进度用 `clearstatus` 看。省略坐标 = 用记录里的 `buildBox`；给了 `from to` = 先把这段范围**写进 `buildBox` 并落盘**（`LevelRegistry.flush()`），再清它——铁律是**先落盘，再动方块**。顺序固定：玩家挪出盒外 → 移除盒内非玩家实体 → 按区块段清成空气 → 清方块/流体计划刻 → 指纹校验（**无方块** / 无方块实体 / 无实体；**流体不算残留**——盒内清成空气后相邻水 / 岩浆会回灌，判据是 `StructureTask.isClearedEnough`，见 `limitations.md`；**每次进入校验都先再删一遍实体**再查，连续 3 次删不掉才判失败，收敛之后仍失败才卡住），**只有校验通过才释放格子**。**成功后记录里的 `buildBox` 清空**（`structureDirty` 同时归零，两者同一笔 `flush()` 落盘）：区域已无占用，因此可以把关卡 `build` 到**任意新原点**（不需要相接）。**刻意不走 IDLE 闸**：清理必须能在 VICTORY / DEFEAT 下跑；真正的闸是「已有任务在跑」与 RUNNING / PAUSED。 |
| `/ap level clearstatus <name>` | 纯读：当前阶段 / 进度（段数 + 百分比）/ 记录里的 `buildBox`。没有任务时不建任务、不改世界。 |
| `/ap level build <name> [origin]` | **先清后填**：把该盒清成空气，再把 `<name>/structure.schem` 分帧写进去，最后**逐格比对**。阶段固定：玩家挪出 → 移实体 → 清方块 → 清计划刻 → **填充**（跳过空气格）→ **填充校验**。`origin` 省略 = 用记录里 `buildBox` 的 origin；**两者都没有直接拒绝**（`StructureJob.resolveOrigin`，绝不猜）。**填充/校验的盒子三边取自结构文件**（不是 `level.json` 的 `structure` 元数据），**清理范围取「记录里的旧盒子 ∪ 新盒子」**（`BuildBox.union`，旧残骸伸到新盒子之外也清得到；**仅当两者相接/相交**——不相接直接拒绝并要求先 `/ap level clear`，见本节末的「清理与填充的边界」）；**写进记录的是这个并集**，`flush()` 落盘之后才动方块，**成功后记录收窄到新盒子**（旧区域已清空，不再跟踪；失败则保持并集，重跑 `clear` 还能清到全部）。结构文件不在 / 内容坏 / 超门禁 → 一个方块不写。**布局（红门 / 蓝门 / 路径 / 可部署区）从同目录的 `level.json` 读**：
缺这个文件、或它解不开（`LevelJson.decode` 逐条回显问题）→ **整个拒绝**，绝不回退成"只建方块不写配置"
（那正是"build 完配置点停在旧坐标"的沉默失败来源）。文件里的坐标是**相对它自己 `origin` 的偏移**，命令层不换锚点：
`beginFill(loaded, origin, layout)` 收下后按本次 `origin` 重建（`LevelLayout#rebasedOn`），
**整份替换只发生在填充与逐格校验成功那一刻**（`tickStructureTask`）；失败 / 崩服时记录保持上一次成功状态。
**build 只接受 `format: 3` 的 `level.json`**：旧格式（1 / 2）的坐标是绝对坐标、没有锚点，照现在的口径 build 会把整份布局
多平移一次（而且回显是成功），所以宁可拒绝——先 `/ap level capture <name> <from> <to>` 捕获一次升到 `format: 3` 再 build。
**清理失败绝不进入填充**（`StructureJob.canEnterFill`）：在没清干净的盒子上填，回显会是成功，而世界混着上一关残骸——逐格校验看不到结构里没记录过的格子。闸与 `clear` 同口径（已有任务在跑 / RUNNING / PAUSED 都拒）。 |
| `/ap level buildstatus <name>` | 纯读：当前任务的**模式**（清理 / 填充）+ **阶段** + **进度**。填充模式给两段进度：清理 `已处理/总段` 与填充 `已写 N 格 / 跳过空气 M 格`。 |

- **清理与填充的边界**：`/ap level clear` 与 `/ap level build` 是本模组仅有的两条**不可逆修改世界**的路径
  （前者把盒子清成空气，后者先清再写）；`place` 仍然「只覆盖、不清理」，三者在玩家侧必须说清。
  `build` 的**填充/校验范围按结构文件尺寸**定，而**清理范围是「记录里的旧盒子 ∪ 新盒子」**——
  所以「换一个更小的结构再 build」会把上一版伸到新盒子之外的残骸一并清掉（旧区域清成空气后，
  记录里的 `buildBox` 收窄回新盒子，不会随每次换位置无界增长）。
  **但并集只在两个盒子相接/相交时才等于「两个区域」**：`BuildBox.touchesOrOverlaps` 判定不相接时，
  `/ap level build` **整个拒绝**（`BuildStart.DISJOINT`，回显 `msg.annihilation_protocol.level.build.disjoint`，
  写明旧盒子 / 新盒子的范围、为什么不并、以及「先 `/ap level clear <name>` 再 build」），
  **记录不改、世界不动，也不会自动先清旧区再建**——一条命令串两次不可逆改动，人就看不到中间状态。
  **"先 clear 再 build" 这条提示是能兑现的**：`clear` 成功后记录里的 `buildBox` 被清空
  （已清空的盒子不构成占用，见上表 `clear` 行），下一次 `build` 就没有旧盒子去触发「不相接」这道闸，
  于是 `build <name> <远处的新原点>` 直接可用——搬迁不需要再手改存档。
  相隔很远时用并集等于「铲平两者之间」（实测 603×16×205，见 `limitations.md` 与 `testing.md`）。
- **清盒会把盒内的标记方块一起清成空气，清理成功后关卡布局也被清空**（两条命令的回显都提）：
  清盒阶段逐格 `setBlock(AIR)`，盒内的标记方块因此消失；而正常关卡的红门 / 蓝门 / 路径点**本来就在关卡区域内**。
  **配置的清除是清理成功那一刻显式做的**（`BattleSession#tickStructureTask` → `LevelDefinition#clearLayoutInside()`，
  与释放格子 / 清空 `buildBox` 同一笔 `flush()` 落盘），而且**只清落在被清盒子内的点**：盒内的 spawn / gate / path /
  deployRegion 清掉，**盒外的点原样保留**（清理只保证这个盒子是空气，配置点本来就可以有意摆在盒外）
  ——留着一份指向空气的配置只会让 `DeployService` 的区域判定（`regionContains`）继续认那些格子。
  **不再靠标记方块的 `onRemove` 副作用**：方块的放置与破坏现在完全不碰配置。
  「清理成功」不等于「关卡还在」：清完要重新 `build`（从 `level.json` 恢复）或重跑 `/ap config|region|path`。
  **刻意不跳过标记方块**：指纹校验要求「盒内不得有方块（流体不算残留）」，跳过它们会让校验与清理自相矛盾，
  那是另一个设计决定（详见 `limitations.md`）。
- **目录化布局**：`<世界目录>/annihilation_protocol/levels/<name>/level.json` + **同一目录**的 `structure.schem`
  （常量 `AnnihilationCommand#LEVEL_DIRECTORY` 一族；路径拼装在 `AnnihilationCommand#levelsDirectory` / `AnnihilationCommand#levelDirectory`）。世界目录取自
  `MinecraftServer#getWorldPath(LevelResource.ROOT)`（`AnnihilationCommand#levelsDirectory`），**不是**进程当前工作目录——
  改启动目录 / 用 IDE 直接跑都不影响文件落在哪。结构本体单独成文件、不进 SavedData 的理由见 `architecture.md`。
- **旧单文件 `<name>.json` 仍可读**（`format: 1`，视为「无结构」）。同名目录与单文件可以**并存**，
  查找顺序固定为**目录优先**（`AnnihilationCommand#findLevelFile`，解析出旧文件时 `import` / `info` 会额外提一句
  「这是 format 1 的旧版单文件关卡」）；`list` / `info` 的形态文案复用同一个顺序（`AnnihilationCommand#describeLevelLayout`）。
- **`name` 白名单** `[A-Za-z0-9_-]{1,64}`（`AnnihilationCommand#LEVEL_FILE_NAME`，校验在 `AnnihilationCommand#checkLevelFileName`）：含 `/`、`\`、`..`、空名一律拒绝
  （`error.level_name_invalid`）。这条就是**防路径穿越**：`name` 直接拼进路径，放行 `../` 等于把写文件的位置交给命令文本。
  `import ../x` 连白名单都过不了（不是「读到别处再报错」）。
- **`name` 是显示名，文件名才是身份**：JSON 里的 `name` 只作可读标识；与文件名不一致时导入**只提示、不覆盖、不拒绝**，
  关卡名仍取文件名（`AnnihilationCommand#levelImport`）。

### 文件格式 `format: 3`（`format: 1` / `2` 仍可读）

顶层字段**顺序固定**：`format` / `origin` / `name`(可选) / `spawn`(可选) / `gate`(可选) / `deployRegion` / `path` / `waves` /
`structure`(可选)；`spawn` / `gate` / `structure` 没配就**不写这个键**（「省略即缺省」，读回仍是 null）。

**`origin` 是 `format: 3` 的必填字段，其余坐标全是相对它的偏移**（绝对坐标 = origin + 偏移）。
这是"同一关在 A 地 capture、在 B 地 build"能成立的唯一原因：`/ap level build` 把文件里的偏移整体换到新原点
（`LevelLayout#rebasedOn`），配置点因此跟着关卡走，不会再出现"旧的 5 个路径点与新的 4 个并存成 9 个"
或"可部署区停在旧坐标，build 完一格都放不下"。`/ap level capture` 把原点记成**捕获盒的最小角**。
`format: 1` / `2` 的文件没有这个概念，坐标按**绝对坐标**解释（等价于 origin = `[0, 0, 0]`）；
这两版里**写了 `origin` 会报一条问题**（会被忽略，说清楚比静默收下好）。
波次里 `trigger` 在 `entries` 之前、`kind` 在 `param` 之前；`structure` 压成一行
`{"size": [x, y, z], "blocks": n}`（`LevelJson#encode`），只在有结构时才出现。

**坐标与世界无关**：下面示例用的是主世界的一处负 Y 场地（关卡可以先建在任何维度里），
而**战斗维度 `min_y = 0`、没有负 Y**（见上文「战斗维度」）。同一份 JSON 换到战斗维度时，Y 要整体抬高，
不要照抄负数——`capture` / `place` / `marker` 的越界闸会按**所在维度**的 `getMinBuildHeight()` 判定。

```json
{
  "format": 3,
  "origin": [204, -48, 201],
  "name": "test",
  "spawn": [0, 0, 0],
  "gate": [8, 0, 0],
  "deployRegion": [
    [5, 0, 0],
    [6, 0, 0]
  ],
  "path": [
    [0, 0, 0],
    [4, 0, 0]
  ],
  "waves": [
    {
      "trigger": {"kind": "ON_LEVEL_START"},
      "entries": [
        {"enemy": "enemy_crawler", "count": 2, "interval": 20, "delay": 0}
      ]
    },
    {
      "trigger": {"kind": "AFTER_DELAY", "param": 200},
      "entries": [
        {"enemy": "enemy_runner", "count": 1, "interval": 0, "delay": 5}
      ]
    }
  ],
  "structure": {"size": [9, 4, 7], "blocks": 42}
}
```

`structure` 段是**元数据**，不是结构本体（本体是同目录的 `structure.schem`）：`size` 是盒子三边格数、`blocks` 是非空气方块数，
两者都由 `capture` 写入。段内同样严格——未知字段（`block` 之于 `blocks`）、缺 `size`、负尺寸、负 `blocks` 全都报出来；
只写 `{"blocks": N}` 而不写 `size` 尤其要报（摆与清都要尺寸，静默当成「无结构」会让作者以为自己配好了，
`LevelJson#readStructure`）。`blocks` 可省略（缺省 0）。**`format: 1` 的文件里写 `structure` 直接报错**——
那个版本按定义没有结构文件，写了就是自相矛盾（`LevelJson#decode`）。

**排版是刻意的，不是美化**：坐标一律**内联一行** `[x, y, z]`，`deployRegion` / `path` **一格一行**，波次条目一条一行，
`structure` 段压成一行（`LevelJson#encode`；坐标列表 `LevelJson#appendPositions`，波次 `LevelJson#appendWaves`）。
这份文件的主要用途是放进版本库被 diff、被手改，拆行会把这两个用途一起毁掉。
**不要**换成 Gson 的 `setPrettyPrinting`：它一定把每个数字拆成单独一行，3 格区域变 18 行、200 格区域变 2000 行。
Gson 在这里只负责**字符串转义**（中文 / 引号 / 反斜杠），排版是手拼的。`Selftest` 第 19 / 20 条锁死这条排版
（`Selftest#testLevelJson`：不许出现「单独一行的数字」、不许出现 `[` 后紧跟数字行、`deployRegion` 逐格一行、`spawn` 内联），
`Selftest#testLevelStructure` 的第 2 条再锁 `structure` 段（压成一行、往返恒等、无结构时不写这个键）——
换回 pretty printer，这几条立刻红。

解码（`LevelJson#decode`）的硬口径：

- **未知字段一律报错**，五层白名单：顶层 / `structure` / wave / trigger / entry（顶层键集中在
  `LevelJson#ROOT_KEYS` 一族常量里），五层共用 `LevelJson#reportUnknownKeys` 判定，错误里带「允许：…」。
  拼错键名（`spon` 之于 `spawn`、`structur` 之于 `structure`）**不能静默无效**——那不是「用默认值」，是作者的意图丢了一半。
- **`format` 既不是 3、2 也不是 1 就报「版本不受支持，可能来自更新版本」**（`LevelJson#readFormatVersion`，缺 `format` 也报）。
  三个版本都收：`format: 1` 是旧版单文件（`legacyFormat()` 为真、必然无结构），`format: 2` 是引入 `structure` 段、
  坐标仍按绝对坐标解释的那一版；读进来再导出即升级成 `format: 3`（带 `origin`），其余版本未知版本绝不猜——猜错就是静默改写别人的文件。
- **`origin` 两个口径都钉死**：`format: 3` 缺 `origin`（或写成 null）直接报错——没有锚点就只能猜偏移相对谁，
  猜错就是把整关搬到错误的位置；`format: 1` / `2` 写了 `origin` 也报一条问题——那两版按绝对坐标解释，
  锚点会被忽略，静默收下会让作者以为自己已经按原点搬动了关卡（`LevelJson#readOrigin`）。
- **不读 `param` 的触发器写了 `param` 就报错**（`ON_LEVEL_START` / `ON_WAVE_CLEARED`；`LevelJson#readTrigger`）——否则会被读成 0 静默抹掉。
  写出去时同理：`usesParam()` 为假就不写这个键（`LevelJson#appendWave`）。
- **任一问题 → 一个字都不写，并把全部问题一次列出**（`decode` 收集完再返回；命令层先 `error.level_import_rejected` 带条数，再逐条 `sendFailure`，
  `AnnihilationCommand#levelImport`）。一次改完，而不是改一条重跑一次。
- **配置不完整（`missingSetup()` 非空）不拒绝，只警告**：先换上配置，再报告「换上了但缺什么」（`AnnihilationCommand#levelImport`）。
  理由是最需要恢复的时刻恰恰是没配完的时候——在这里挡一次就会出现「导得出来、导不回去」的自相矛盾。
  「能不能开打」由 `/ap start` 的 `checkStartable` 单独把关，同一件事不在两处各判一次。

### 结构存取（`/ap level capture|place|info`）

三层概念别混：**`structure.schem` 是结构本体**（Sponge Schematic v2，gzip 压缩的 NBT；编解码在
`battle/SpongeSchematic`——纯逻辑，能被裸 JVM 的 Selftest 覆盖；读写世界与摆放仍在 `runtime/LevelStructures`）；
**`level.json` 的 `structure` 段只是元数据**（尺寸 + 非空气方块数，`battle/StructureMeta`）；
**世界内真值仍是 `LevelDefinition`**（同一份元数据跟着 `definition` 落进 SavedData，见 `architecture.md`）。

旧的 `structure.nbt`（原版结构方块那套 `palette` + `blocks` + 数据版本）**已不再支持**：`place` 读到同名旧文件会直接报
「旧格式已不再支持（…），请重新 capture 这个关卡的结构」（`LevelStructures#readDecoded`）。旧格式的读取代码
**整段删掉**了——留着半吊子兼容，只会在方块状态 id 变化时悄悄读错；项目未发布，按 `AGENTS.md` 的约定不做兼容。
要留旧结构就在新版本里重新 `capture` 一次。

捕获时**不存实体**、摆放时 `setIgnoreEntities(true)`（`LevelStructures#place`）：实体是运行期状态
（敌人、干员），存进去等于给「重新摆放」开一个刷怪入口。但 **block entity 存**——箱子里的物品、告示牌文字、
刷怪笼配置是关卡的一部分，丢了就不是同一关（`SpongeSchematic.BlockEntity`）。

**Sponge Schematic v2 的字段**（`battle/SpongeSchematic`：`encode` 写、`decode` 读，各只一处）：

| 字段 | 类型 | 含义 |
|---|---|---|
| `Version` | int | 恒为 `2`（`SpongeSchematic.SCHEMA_VERSION`）；不是 2 直接拒绝，不猜 |
| `DataVersion` | int | 写的是 `SharedConstants` 的当前数据版本，读时忽略 |
| `Width` / `Height` / `Length` | short | X / Y / Z 三边格数。读时 int 也接——被别的工具窄化/加宽过的文件不该整份作废 |
| `PaletteMax` | int | 调色板项数，**必须**与 `Palette` 实际项数一致 |
| `Palette` | compound | 方块状态字符串 → 索引（`minecraft:oak_stairs[facing=north,half=bottom]` → `0`） |
| `BlockData` | byte[] | **每格一个 varint** 的调色板索引流（字节数随索引大小变化，不是定长数组） |
| `BlockEntities` | list | 可选；每项 `Id` + `Pos` + 负载（`Pos` 是相对结构最小角的坐标） |

**两个坑，写反了都不报错**：

- **下标是 YZX，不是 XYZ**：`index = (y * length + z) * width + x`（`SpongeSchematic.indexOf`）。
  写反了文件照样读得回来、尺寸也对，只会把建筑**摆成转置的**——`300×1×300` 的地板摆完还是地板，
  一栋不对称的建筑才露馅。**往返测试也发现不了**（两端自洽），只有按规格独立算一遍下标的断言能抓住它
  （`Selftest#testSpongeSchematic`；游戏内的做法是让某个方块独占一个角，见 `testing.md`）。
- **varint 是 LEB128，不是定长 int**：0..127 一个字节、128..16383 两个字节、16384..2097151 三个字节。
  **调色板超过 127 项时后面的索引就跨字节了**。按定长 4 字节写虽然自洽，但那不是 Sponge 格式、别的工具读不懂，
  文件还白白大 4 倍。

**三道闸，`capture` 与 `place` 用同一批纯函数、顺序一致**（`battle/StructureMeta`；纯函数所以能被裸 JVM
`Selftest#testLevelStructure` 覆盖，存取本体要真实 `ServerLevel` 只能游戏内实测。
命令侧顺序见 `AnnihilationCommand#levelCapture`，摆放侧见 `LevelStructures#place`）：

| # | 闸 | 判据 | 为什么 |
|---|---|---|---|
| 1 | **足迹** | `sizeX <= 256 && sizeZ <= 256`，且 `sizeY <= 世界可建造高度`（`StructureMeta#fitsFootprint` / `StructureMeta#fitsHeight`） | **最重要的一条**：足迹决定「要加载多少区块、将来要清多少区块段」。`300×1×1` 的体积只有 300，**体积闸永远拦不住它**，可它横跨 19 个区块列；`300×2×300` 体积 180,000 也远小于上限，却要加载 361 个区块。 |
| 2 | **世界高度坐标** | 盒子整段落在 `[minBuildHeight, maxBuildHeight)`（`StructureMeta#fitsBuildHeight`） | 越界部分读出来永远是空气，但元数据记的是**请求**尺寸 → `level.json` 描述的盒子与 `structure.schem` 的实际内容不一致，将来按元数据清理会去清一个大部分是空气的巨型盒子。**上界排他**：写成 `<=` 会让「顶部多出一格」的盒子通过，而那格永远是空气。 |
| 3 | **体积** | `sizeX*sizeY*sizeZ <= 256*256*(maxBuildHeight-minBuildHeight)`（`StructureMeta#maxVolume`；1.21.1 主世界 = 25,165,824） | 另一条独立约束，防「细高」盒子——足迹放得下、单边高度也不超，整根柱子仍可能超体积。超限时回显**实际体积与上限**，不静默拒绝。 |

- **三道闸全部在任何写盘之前**：`capture` 的写盘在 `AnnihilationCommand#levelCapture`（`LevelStructures#capture`），
  被拒的请求**不落文件、不动元数据**（实测确认）。
  成功路径的固定顺序是「判足迹 → 判世界高度 → 量体积 → 写 schem → 数方块 → 改内存里的配置 → 写 `level.json` → 标脏」；
  中途任何一步失败都会把内存里的 `structure` 段回滚（`AnnihilationCommand#levelCapture`）——否则「文件没写成、SavedData 却认了新尺寸」，
  下次 `info` 会报一个根本不存在的结构。
- **`place` 也有 1、2 两道闸**（`LevelStructures#place`），理由是「**结构文件可以被人手工塞进关卡目录**，
  而 `place` 是唯一真正改世界的操作」：只在 `capture` 设闸等于装饰——一个 300×300 的 `structure.schem` 落地要加载 361 个区块。
  注意 `place` 的闸 2 判的是**目标盒子**（`origin.y .. origin.y+sizeY-1`），不是 capture 时的源坐标。

**文件大小**：Sponge 每格只写**一个** varint 调色板索引，所以文件大小 ∝ **盒体积**、与方块种类几乎无关，
均匀区域（大片同一种方块 / 空气）再被 gzip 压到接近 0。换格式前后实测（同一台机器）：

| 盒子 | 位置数 | 旧 `.nbt`（原版格式） | 新 `.schem`（Sponge v2） |
|---|---|---|---|
| `256×1×1` | 256 | **794 B** | — |
| `256×2×256`（6 个方块） | 131,072 | — | **478 B** |
| `300×2×300`（9 个方块） | 180,000 | **523,154 B**（约 523 KB） | 被足迹闸拒，抓不了 |

结论一句话：**新格式在 512 倍大的盒子上产出的文件反而小 40%**——同一份数据内可比的是
794 B / 256 位置（旧）与 478 B / 131,072 位置（新）。原版格式给**每一个**位置写一条记录（连空气都写），
Sponge 只写「这格是第几号调色板项」。`300×2×300` 那行新旧不可比（新格式根本抓不了，见闸 1），
留着是用来说明旧格式的膨胀**与内容无关**：9 个方块也能写出 523 KB。因此：

- `capture` 的成功回显**必须带真实 `Files.size`**（`AnnihilationCommand#levelCapture`；一位小数，`AnnihilationCommand#describeBytes`），
  `info` 也打文件大小（`AnnihilationCommand#levelInfo`）——文件大小是「这个盒子到底装了多少东西」的唯一可见读数。
- 超过 `StructureMeta.LARGE_FILE_BYTES`（4 MiB，**严格大于**才提示，`StructureMeta.LARGE_FILE_BYTES` / `StructureMeta#isLargeFile`）时追加一句
  「结构文件较大（…）：…若你只用了中间一小块，可以把捕获范围收紧到实际建筑周围」（`AnnihilationCommand#levelCapture`，
  `info` 走同一句）。这是**提示不是拦截**。换格式后这个提示只剩兜底意义——稀疏盒子已经不膨胀了，
  真正塞满的结构到 4 MiB 反而可能是合理的（理由写在 `StructureMeta.LARGE_FILE_BYTES` 的注释里）。
- **本步不做「收缩到非空气包围盒」**：那要引入 offset 概念并改 `place` 的语义，见 `limitations.md`。

**摆放路线**：`.schem` → 解码（`SpongeSchematic.decode`）→ 方块状态字符串经 `BlockStateParser` 标回 `BlockState` →
拼成**内存里的原版结构 tag** → `StructureTemplate.load(...)` → `placeInWorld`（`LevelStructures#place`）。
走 `load` 而不是直接塞调色板：`StructureTemplate` 的调色板字段是 `private final`、内部 `Palette` 构造器是包私有的，
外部没有合法注入点；而 `load` 是公开入口，block entity、朝向、更新标志全按 MC 既定路径走。分层与理由见 `architecture.md`。

`place` 的其余口径：最小角对齐 `origin`、`Rotation.NONE` / `Mirror.NONE`、随机源钉成常量（同一份结构摆两次结果一致才查得动，
`LevelStructures#place`）、更新标志 `Block.UPDATE_CLIENTS`（与原版 `/place structure` 同口径，**不触发邻居/形状更新**）。
**不清理目标区域**：重叠的方块会被覆盖，命令回显里有一句明写（`AnnihilationCommand#levelPlace`）——
`place` **不清理目标区域**（要清用 `/ap level clear`，见下条）。区块由 `LevelStructures` 自己同步加载（`LevelStructures#ensureChunksLoaded`），调用方不必先 forceload：
原版 `/place structure` 是拒绝未加载区块，而这里报「区块未加载」对玩家没有可操作性。

`info` 的残状态都要说话：**元数据在、`structure.schem` 不在** → 报 `structure_file_missing`；但若同目录还留着
**旧格式 `.nbt`**，改报 `structure_legacy`（「旧格式已不再支持，请重新 capture」，`reportLegacyStructure`，
`AnnihilationCommand#reportLegacyStructure`）——`place` 对同一件事就是这么说的，而 `info` 才是玩家最先查的命令；
**文件在、元数据不在** → 报 `metadata_missing`（最可能是手改了 `level.json`，重新 capture 一次即可补上）。
以上都只是告警——`info` 不阻止任何后续操作，也不校验元数据与文件的实际尺寸是否一致（见 `limitations.md`）。

## 卡组与槽位部署（Step D）

- 卡组是 **per-player** 的：`battle/Deck` 定长（`Deck.DEFAULT_SLOT_COUNT = 12`，关卡数据可用
  `LevelRecord.deckSizeOverride` 覆盖，**当前没有命令能改**，只有 SavedData/Selftest 里的 setter），
  槽位号 0 起、索引即槽号，空槽记 `""`（不是 null）。**不校验卡组内重复**：同一干员可占多个槽位。
- 每个槽位有一个不可变的 `battle/SlotState`：`READY`（可部署）/ `ON_FIELD`（干员在场上，带实体 UUID）/
  `COOLDOWN`（再部署冷却，带剩余 tick）。`ON_FIELD` 里的实体 UUID 是「这个干员属于哪个槽位」的权威。
- 命令（四个子命令都要求玩家执行，控制台执行会回 `error.player_only`）：
  - `/ap deck set <slot> <operatorId>` / `clear <slot>`：**只在关卡 IDLE 可写**（`LevelState.canEditDeck()`：
    RUNNING / PAUSED / VICTORY / DEFEAT 全部拒绝，回 `error.deck_locked`），未知干员回 `error.unknown_operator`，
    槽位号越界回 `error.slot_out_of_range`（不静默当空槽）；写完立刻推一次 `DECK_STATE_SYNC`（整卡组镜像）。
  - `/ap deck select <slot>`：只改**选中槽位**，服务端 per-player 内存态，**不落盘、不标脏、不下发**，没有状态门控
    （客户端不镜像选中槽位：部署请求走 `SLOT_CURRENT` 哨兵由服务端解析，镜像它只会是一条没人读的死契约）。
  - `/ap deck list`：逐槽打印「槽号 + 干员 id + 槽位状态」；没建过卡组时按空卡组展示，不会顺手建一份再落盘。
- 部署入口：`/ap deploy <slot> [pos]`；`operator_deployer` 右键发 `deploy_request(pos, SLOT_CURRENT = -1)`，
  由服务端解析成该玩家的选中槽位，潜行右键把选中槽位循环推进一格（`DeckRules.nextSlot`）。
- 同时在场上限是**关卡级**的：`maxConcurrentOverride` 覆盖，否则
  `BattleSession.DEFAULT_MAX_CONCURRENT_OPERATORS = 8`（原 `Config.maxOperators` 已删除）。
- **槽位再部署冷却**：干员离场（死亡 / 被移除 / 追踪丢失 / 接管窗口结束时的核对失败）时该槽位进 `COOLDOWN`，
  时长在**离场那一刻**从该槽位干员的定义读出（`OperatorDefinition.redeployCooldownTicks`，`operator_guard`
  当前 200 tick），之后改卡组不影响已在转的冷却。冷却**只在 RUNNING 推进**（`LevelState.advancesClock()`，
  与 `levelTicks` 同口径），PAUSED/关服不吃冷却。定义查不到时回落到
  `BattleSession.FALLBACK_REDEPLOY_COOLDOWN_TICKS = 200` 并打 WARN。
- `/ap reset` 清槽位状态（全部回 `READY`、冷却清零），但**保留卡组内容**（`DeckRules.resetSlots`）。

## 部署规则（明日方舟语义：区域 + 标记方块）

**可部署位 = 可部署区 ∩ `deploy_tile` 标记方块**，两个概念职责不同，别混：

| 概念 | 存放位置 | 作用 |
|---|---|---|
| **可部署区**（`LevelDefinition.deployRegion`） | SavedData | **查找范围**：只有落在区域内的标记方块才算本关卡的可部署位，同时把扫描收敛成有限集合，不必扫全世界 |
| **可部署位**（`deploy_tile` 方块） | 世界 | 真正的"这格能放干员"：看得见、摆得准；摆在区域外时会给玩家一条 action bar 提示 |

- **状态与参与者门**：只有 **RUNNING / PAUSED** 能部署或撤退（IDLE / VICTORY / DEFEAT 回 `INVALID_STATE`）；
  `participants` 非空时只有名单里的玩家能操作（否则 `NOT_PARTICIPANT`），空名单（控制台起局 / 无队伍）放行任意在场玩家。
  PAUSED 只冻结被动推进（DP 自然回复、实体 tick、冷却），不阻止主动部署/撤退。
- 判定在 `runtime/DeployService.deploy`，实际顺序（改这里要同步 `DeployResult` 的枚举注释）：
  维度（`WRONG_DIMENSION`）→ 会话（`NO_SESSION`）→ `canOperate`（`INVALID_STATE` / `NOT_PARTICIPANT`）→ 配置完整（`NOT_CONFIGURED`）
  → `regionContains`（否则 `NOT_IN_REGION`）→ 该格有 `ModBlocks.DEPLOY_TILE`（否则 `MISSING_MARKER`）
  → 该格无干员（否则 `OCCUPIED`）→ 槽位判定 `DeckRules.checkDeploy`（`SLOT_EMPTY` / `SLOT_ON_FIELD` / `SLOT_COOLDOWN`）
  → 同时在场上限（`DEPLOY_LIMIT`）→ 干员类型（`INVALID_TYPE`）→ 费用（`INSUFFICIENT_DP`）。
  **两个失败原因是刻意分开的**，作者一眼就知道该补区域还是该摆方块。
- **费用（DP）判定在 `DEPLOY_LIMIT` 之后、实体创建之前**：前面任何一步失败都不该扣钱，而「钱不够」是最后一个
  与「能不能放」无关的判断。这一层**只判不扣**（`DpRules.canAfford`）——扣费发生在实体创建**成功之后**，
  建失败则不动 DP（钱还在，换个位置再放）。万一扣费时余额被同一 tick 的别的入口花掉，刚生成的实体当场 `discard()`
  并回 `INSUFFICIENT_DP`，绝不白送一个干员。
  费用由 `entity/Definitions` 的 `OperatorDefinition.cost` 给出（`operator_guard` = 10、`operator_caster` = 12、`operator_splash_caster` = 14、`operator_chain_caster` = 14、`operator_all_blocked` = 14）。
  **op 后门 `/ap deploy debug` 不判不扣**：它本来就不占槽位、不算上限，只对这条通道收费既不保护经济、又会挡住「摆靶子测阻挡」。
  它同样只接受 RUNNING / PAUSED（IDLE 直接 `INVALID_STATE`），且不检查参与者名单；它生成的干员**进 roster**
  （`kind=operator`，不占槽位），否则重启后会被当成无主实体丢弃。
- **`OCCUPIED` 排在槽位校验之前**：往已有干员的格子再部署，先撞的是格子约束（回 `OCCUPIED`），
  而不是槽位状态（`SLOT_ON_FIELD`）。要测槽位语义必须换一个空格子。
- 距离校验**已删除**（没有 `TOO_FAR`），玩家级部署冷却也已删除——冷却改由**槽位**承担（见上一节）。
- **路径格可以部署**：只要摆了标记方块就能站人，这是阻挡玩法成立的前提
  （敌人靠近时由 `runtime/BlockingSystem` 拦下：判据是 `battle/BlockingRules.withinRadius` 的**三维中心距**
  `dx²+dy²+dz² <= r²`（含垂直分量，上下隔一格就挡不住），半径取 `Config.blockRadius`（默认 **0.7**，
  `/ap status` 会打印出来），每 `Config.blockCheckIntervalTicks`（默认 5）tick 判定一次；
  超出半径立即释放，不设滞回）。
- 可部署区是**总量上限** `LevelDefinition.MAX_REGION_TILES = 8192`：单次 `fillRegion` 的体积、以及
  `fill`/`add` 累计后的集合大小都受限（`fillRegion` 超限返回 -1、`addRegionTile` 返回 false，命令层翻译成错误提示）。
  读档不设上限（超限数据只可能来自手改文件，静默截断更糟）。这一步是为了让 `/ap status` / `/ap tile list` 的扫描成本有界。
  `DeployService.deployTiles(level, definition)` 扫描区域得出真正的可部署位（`/ap tile list` / `/ap status` 用它）。
- 红门/蓝门格没有任何特殊豁免：想禁止站人，就别在那两格摆标记方块。
  但**站在蓝门格中心挡不住人**：到门判定用水平距离 `< GATE_ARRIVAL_RADIUS = 0.75`，阻挡半径只有 0.7，
  阻挡圈整个落在到达圈内部，敌人先被判漏怪；离门心超过 0.05 格就能先挡，所以实战要站**门旁格**（详见 `limitations.md`）。
- **物品交互落点**：干员站位**就是标记方块所在的那一格**，所以 `OperatorDeployerItem` 直接上报被点击的坐标，
  **禁止套用"方块放置"的相邻面偏移**（`getClickedPos().relative(getClickedFace())`）——那会让"点标记格顶面"报到上面那格，
  表现为明明摆了标记却提示 `MISSING_MARKER`。命令 `/ap deploy <slot>` 与 `/ap deploy debug` 走的是同一个
  `DeployService.checkTargetTile`，物品也是——不做任何坐标兜底。
- **`deploy_tile` 不覆写 `getShape`**：准星拾取与描边用默认的**整格**形状（好点、好挖），
  而 `noCollission()` 只清空碰撞箱（玩家可自由穿过）。这是 vanilla `TORCH` / `DANDELION` 的同款组合。
- 破坏标记方块**会掉落自身**（`data/annihilation_protocol/loot_table/blocks/*.json`），误挖可以摆回去。
- **偏离初版规划 §6.7**：原文要求"不能在路径点上部署"+可部署区域是矩形范围，两条都已删除
  （前者与阻挡玩法直接冲突，后者不符合"一格一格"的地图语义）。`/ap config setarea` 已移除。

## 撤退（回收在场干员）

- **入口只有一个**：部署界面里点**蓝色（`ON_FIELD`）**的那张卡 → `RETREAT_REQUEST(slot)` → 服务端 `DeployService.retreat`。
  **不加二次确认**（返还一半、代价可接受，加确认反而拖慢节奏）；也没有命令入口。
- 校验顺序固定：玩家 → 会话（`NO_SESSION`）→ `canOperate`（状态 `INVALID_STATE` / 参与者 `NOT_PARTICIPANT`）
  → 槽位是否 `ON_FIELD`（`SLOT_NOT_ON_FIELD`），意外一律兜底成 `SERVER_ERROR`。
  与 `deploy` 共用同一份 `canOperate`，同一局面下「能不能撤」与「能不能放」不会给出互相矛盾的理由。
  越界槽位号按「不在场」处理（不是「有干员」）。
- 执行：`entity.discard()` → `releaseSlotOf(uuid)`（**槽位进再部署冷却**）→ 返还 `cost × Config.dpRefundRatio`（默认 0.5）。
- **实体找不到也算撤退成功**（槽位 `ON_FIELD` 但实体因区块卸载/外部移除/存档残留而不在）：此时**仍然进冷却、仍然返还**。
  否则那个槽位会永久卡死、玩家再也部署不了它——「卡死了但不能撤」比「少一个实体」糟得多。
- 返还金额取**该槽位当前 `defId` 的定义 `cost`**，不记录「当初花了多少」：调价后语义会漂，槽位里的 `defId` 才是权威。
  定义查不到（干员被删）时槽位照常回收，只是没有 `cost` 可返并打 WARN。
- **已知一 tick 偏差（不修）**：`discard()` 掉的干员要等下一 tick `refreshLoadedEntities()` 才从追踪表摘除，
  所以撤退当 tick 的 `DEPLOY_LIMIT` 会多算他 1 个；下一 tick 自愈。
