# docs/ — 湮灭协议文档

从 `AGENTS.md` 分离出来的说明性文档。`AGENTS.md` 只保留硬性约束。

## 项目状态

NeoForge 1.21.1 类《明日方舟》塔防 Mod。当前状态：**MVP + 关卡实例化 + 暂停/继续（Step P）+ 战斗骨架
（伤害类型 / 属性结算 / 几何阻挡）+ 干员卡组 / 槽位部署 / 每槽位再部署冷却（Step D）+ 部署界面（拖拽卡片到格子）
+ 费用（DP，含自然回复与上限）与撤退（点在场卡回收、进冷却、返还一半）+ 波次系统（`/ap wave` 波次表、四种触发器、
刷怪运行时与含「所有波次已触发」的新胜利条件）+ 关卡 JSON 导出/导入（`/ap level list|export|import`，`format: 3`（坐标是相对 `origin` 的偏移），
旧的 `format: 1` / `2` 文件仍可读）+ 关卡结构存取（`/ap level capture|place|info`：盒子存成 `structure.schem`
（Sponge Schematic v2）、原样摆回去、三道闸与文件大小提示）+ 战斗维度（`annihilation_protocol:battle`：纯数据包的超平坦基岩底 +
`the_void` 群系，零 Java 代码接入，参数表见 `level-config.md`）+ 常驻战斗 HUD（`client/HudLayer`：LDLib2
`ModularHudLayer` 叠层，左上角显示状态 / 蓝门血条 / 波次 / 剩余敌人 / 场上敌人 / 部署点数）
+ 关卡世界清理（`/ap level clear`：包围盒 `buildBox` **先落盘再动方块**、按 16³ 区块段分帧清空
（`Config.structureSectionsPerTick`，默认 8 段/tick）、方块实体显式删除、方块刻与流体刻一并清、指纹校验且**收敛式复删实体**）已实现**。
费用面落在 `Config`（`dpInitial` / `dpRegenPerTick` / `dpCap` / `dpRefundRatio`）与 `LevelRecord`（schema 6），
UI 侧有 `DpBarWidget` 一行读数、卡面第 4 行的费用数字，以及常驻 HUD 的 DP 行（`dpSynced()` 为 false 时不画）。
波次表落在 `LevelDefinition.waves`（关卡配置，缺键 → 空表），已触发集合落在 `LevelRecord.firedWaves`（本局进度，schema 5）。
关卡 JSON 落在 `battle/LevelJson`（编解码 + 手拼排版），文件在 `<世界目录>/annihilation_protocol/levels/<name>/level.json`，
结构本体是同目录的 `structure.schem`（Sponge Schematic v2，gzip 的 NBT；尺寸 / 非空气方块数作为 `definition` 的
可选元数据落进 SavedData，schema 6）；世界内的真值仍是 `LevelDefinition`，
这两份文件只是快照/迁移通道（格式与排版约定见 `level-config.md`）。
清理用的世界包围盒落在 `LevelRecord.buildBox`（schema 7）——它是清理、结束态自动清与崩溃恢复的**唯一依据**，
所以任何方块写入之前必须先把盒子落盘；没有盒子的结束态关卡只能强制释放格子（WARN）。
战斗维度是纯数据包维度（`annihilation_protocol:battle`，`data/annihilation_protocol/{dimension_type,dimension}/battle.json`）：
传进去用 `/execute in annihilation_protocol:battle run tp @s 0 1 0`（**落点 y=1，写高了会摔**）；
**改维度数据包后旧世界可能加载失败（静默、日志无异常），测试与使用都必须用新世界**；
改了 `height` / `layers` 必须删 `<世界>/dimensions/annihilation_protocol/battle/` 才生效——两条都在 `limitations.md`。

关卡数据权威（P0/P1/P2 核心 + D3）已落地：运行代际 + schema 13 roster（敌人 + 无槽位干员身份清单）、skillStates（技能 active/cooldown 截止 tick）与 Deck skillIds（玩家+槽位技能选择）、
`LevelRecord#ownsEntity` 作为唯一允许清单、生成/部署登记、丢失对账、INV-1 等式、start/pause/reset
的即时 `flush`，以及玩法配置写命令的 IDLE 门控。P3 运行期写入口已收口：运行/计数、结构任务、DP/蓝门、暂停原因、状态迁移、槽位位置都收进 `LevelRecord`，对应 setter 包内可见；随机序列 12 组、PAUSED 归一化、flush 全量不变量检查、同维度已知记录实体过滤已补；真实双客户端/专用服基础回归已完成（双人自动暂停/恢复、掉线暂停、中途加入非参与者、断线重连 AUTO 恢复）。剩余是多关卡会话路由。细节见 `level-authority.md`。

原始规划文档：`Temp/初版规划.md`；已批准的 MVP 计划见仓库历史
（分阶段：领域核心 → 实体/渲染 → 路径移动 → 阻挡/战斗 → LDLib2 网络 → 边界/持久化）。

## 文档索引

| 文档 | 内容 |
|---|---|
| `architecture.md` | 包级结构、分层不变量、数据流（含 `advanceWaves` 的位置约束、常驻战斗 HUD 的快照链路）、计数语义（P1-1 教训 + 「剩余/场上」为何分两行）、关卡数据与持久化、会话生命周期 |
| `level-authority.md` | **关卡权威数据架构（P0/P1/P2 核心 + P3 起步）**：权威矩阵、schema 13 的 roster/代际/技能状态/Deck 技能选择、不变量（INV-1..12）、对账规则、变更 API、崩溃恢复、迁移计划 |
| `combat-system-design.md` | 攻击系统扩展研究稿：现有单目标骨架的边界、术师溅射/连锁、元素 EP/爆条、特种推动/拖拽、治疗/状态/召唤的覆盖矩阵与迁移顺序 |
| `combat-basic-attack-report.md` | 普攻 B 方案实施报告：单体 + 溅射、扩散术师首例、目标/伤害/冷却规则、元素接口保留与测试计划 |
| `combat-next-steps.md` | 攻击系统后续路线确认：链术原语、Ability/Modifier 契约验证、停止点与明确后置项 |
| `ability-system-design.md` | 技能系统基础版：SkillSpec/SkillRuntime、LevelRecord.skillStates 持久化、调试命令、暂停/重置/重启语义与实测 |
| `multi-skill-selection-design.md` | **多技能选择方案 B（核心已实现）**：按玩家+槽位选技能、IDLE 选择/RUNNING 锁定、Deck skillIds、schema 13、开局校验、命令与最小 UI |
| `run-lifecycle-design.md` | **关卡生命周期（设计稿）**：控制器方块 → 临时大厅/Ready → 传送 → 前置剧情占位 → 战斗 → 后置剧情占位 → 结算 → 返回的垂直切片；单关卡优先、延迟清理、伤害贡献 |
| `frameworks.md` | GeckoLib 资产/动画约定、LDLib2 网络层（8 个 RPC 端点）与物理端/逻辑端之别、UI 落地指引、lowdragmc-reference skill |
| `level-config.md` | `/ap` 命令树、标记方块、波次表与 `/ap wave`（触发器口径 / 1 基序号 / IDLE 门控）、关卡 JSON 与结构存取（`/ap level` + `format: 3` 格式与排版、三道闸、文件大小）、卡组与槽位部署、部署规则（可部署区 ∩ `deploy_tile`）、**战斗维度**（id / 参数表与理由 / 传送 / 零代码接入） |
| `build-and-run.md` | Java 21 环境、gradle 命令、沙箱降级方案、自行实测与回退条件、UTF-8 源码编码 |
| `testing.md` | AutoJS 实测套路（含建世界/读回显/客户端断言）、`/ap selftest`、RCON 无头验证、forceload 坑、胜负与波次回归用例、关卡 JSON 与结构存取回归、**权威数据 P0/P1/P2（roster / schema 13 / 技能状态与 Deck 选择）**、**战斗维度回归（7 条）**、**战斗 HUD 回归（4 条 + 显示规则表）**、**关卡清理回归（段数样本 / 收敛式校验 / 失败卡 CLEANING）** |
| `limitations.md` | 尚未实现/已知限制/旧存档迁移 |

相关：`Temp/初版规划.md`（原始规划）、`Temp/交接文档.md`、`Temp/代码审查报告_b0b16a0.md`。
