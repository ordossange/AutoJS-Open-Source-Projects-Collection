package org.lingZero.battle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.IntTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * 一个关卡实例的完整数据（纯数据 + 自己的 NBT 读写，可被 `/ap selftest` 覆盖）。
 *
 * <p>存放位置：overworld 的 `LevelRegistry`（SavedData）。本类**不含世界引用**，
 * 只带 `ResourceKey<Level>`（存 `ServerLevel` 会在维度卸载后变成悬垂引用）。
 *
 * <p>持久化边界（schema 13）：只落盘"不可从世界重算"的字段 ——
 * `state / gateMaxHp / gateHp / remaining / pending / interval / participants / pauseCause / levelTicks / runGate`
 * 以及卡组面 `decks / slots / skillIds / deckSizeOverride / deckSharing / maxConcurrentOverride`、
 * 费用面 `dpShared / dpPerPlayer / dpPerPlayerMode / dpAccruedTicks`、
 * 波次面 `firedWaves`（已触发的波次下标）、
 * 追踪面 `slotPositions`（槽位干员的**最后已知位置**）与 `runGeneration`（运行代际）、
 * roster `entities`（本局应存在的敌人 + 无槽位干员；schema 11）、
 * 技能面 `skillStates`（schema 12：每干员一条 active/cooldown 截止 tick）、
 * `definition` 里的可选原点锚点 `origin`（坐标 = 原点 + 偏移，见 {@link LevelLayout}；缺键 ⇒ 未设定）、
 * 世界面 `buildBox`（这一关占用的包围盒，可选；见 {@link BuildBox}）与
 * `structureDirty`（**结构任务在途标记**，见 {@link #structureDirty()}）。
 * `alive` **不落盘**：它的真值是"已接管到追踪表的敌人实体数"，载入时从 0 起按接管累加。
 *
 * <p>卡组面为什么在 `LevelRecord` 而不是 `LevelDefinition`：`LevelDefinition` 是**关卡配置**
 * （红门/蓝门/可部署区/路径，作者编辑、跨局保留），而卡组与槽位状态是**这一局/这个玩家的数据**
 * （随玩家来去、随 reset 清空）。覆盖项（槽位数 / 共享 / 同时在场上限）虽然像配置，
 * 但决策 E3 规定它们与关卡状态一起受"仅 IDLE 可编辑"约束、且 schema 版本与记录同源，
 * 放同一份记录里才不会出现"覆盖项改了但记录没标脏"的两处真值。
 *
 * <p>计数不变量：`remaining = pending + enemyRosterCount`（roster 里的敌人包含尚未加载的那些）。
 * `remaining` 是唯一真值；**不得**用 `remaining - alive` 反推 `pending`（区块未加载会重复刷怪），
 * **也不得**用 `pending + alive` 重算 `remaining`（会把未加载的敌人算丢，导致提前判胜）。
 */
public final class LevelRecord {
    /**
     * 当前数据结构版本；结构变更时递增（决策 4 的"未发布不做兼容"只对旧存档，不对未来）。
     *
     * <p>schema 3（Step D）新增卡组面字段；schema 4（费用/撤退 第 1 步）新增费用面字段
     * （DP 余额、归属开关、已累计 tick）；schema 5（波次 第 2 步）新增波次面字段
     * （已触发的波次下标 `firedWaves`）；schema 6（结构 第 1 步）在 `definition` 里新增
     * 可选的结构元数据 `structure`（盒子尺寸 / 非空气方块数）；schema 7（填充/清理 第 1 刀）
     * 新增可选的世界包围盒 `buildBox`（{@link BuildBox}，清理与崩溃恢复的唯一依据）；
     * schema 8 新增 `structureDirty`（结构任务在途标记，清理/填充的持久化起点与"已完成"的持久化终点）；
     * schema 9 在 `definition` 里新增可选的原点锚点 `origin`（三个 int；缺键 ⇒ 未设定，
     * 此时偏移 == 绝对坐标，与升级前逐字段相同）；schema 10（槽位追踪 / 实体代际）新增追踪面
     * `slotPositions`（槽位干员的最后已知位置，缺键 ⇒ 空表）与 `runGeneration`（运行代际，缺键 ⇒ 0）；
     * schema 11 新增 roster `entities`（敌人 + 无槽位干员的身份清单；坏项/超限整条记录作废，绝不截断）；
     * schema 12 新增技能面 `skillStates`（每干员 active/cooldown 截止 tick；坏项丢弃而非整条作废）；
     * schema 13 在 Deck 的 `decks` 条目里新增 `skills`（与 defIds 等长的技能选择表）。
     *
     * <p>schema 6 这条键本身是"缺键 ⇒ 无结构"的纯增量可选键，读旧记录不会出错——<b>但它仍然要递增</b>：
     * 这条规则的唯一价值是<b>无条件可执行</b>。一旦允许"可选增量就不算结构变更"，下一个人给记录加
     * 一个可选字段（默认 0 却被解释成非法值）时就会引这个先例。例外会被当成先例，所以不发第二张券。
     *
     * <p>按决策 R3 **不作兼容读取**：`schema != CURRENT_SCHEMA` 的记录由 {@link #load} 返回 null，
     * `LevelRegistry` 把它们整体收进 `unparsed` 原样回写（与 v1→v2 的处理方式一致）。
     *
     * <p>schema 7 的 `buildBox` 与 schema 6 的 `structure` 一样是"缺键 ⇒ 无值"的纯增量可选键，
     * 读旧记录不会出错 —— 但它**照样要递增**，理由与 schema 6 同一条：例外会被当成先例。
     * schema 8 的 `structureDirty` 同样"缺键 ⇒ false"，同样递增。
     */
    public static final int CURRENT_SCHEMA = 13;

    /**
     * roster 硬上限（schema 11）。写入路径先拒绝；载入超限整条记录进 unparsed，**绝不截断**。
     * 正常玩法一局不可能接近这个数；它防的是坏档 / 外部写入把一条记录撑爆。
     */
    public static final int MAX_ROSTER_ENTRIES = 4096;
    /** 技能状态硬上限；防止坏档把列表撑爆。 */
    public static final int MAX_SKILL_STATES = 4096;

    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_DIMENSION = "dimension";
    private static final String KEY_CELL = "cell";
    private static final String KEY_DEFINITION = "definition";
    private static final String KEY_STATE = "state";
    private static final String KEY_GATE_MAX_HP = "gateMaxHp";
    private static final String KEY_GATE_HP = "gateHp";
    private static final String KEY_REMAINING = "remaining";
    private static final String KEY_PENDING = "pending";
    private static final String KEY_INTERVAL = "interval";
    private static final String KEY_PARTICIPANTS = "participants";
    private static final String KEY_PAUSE_CAUSE = "pauseCause";
    private static final String KEY_LEVEL_TICKS = "levelTicks";
    private static final String KEY_RUN_GATE = "runGate";
    /** 这一关占用的世界包围盒（可选）：{@code {origin:[x,y,z], size:[dx,dy,dz]}}；缺键 ⇒ 没有盒子。 */
    private static final String KEY_BUILD_BOX = BuildBox.KEY_BUILD_BOX;
    /** 结构任务在途标记（布尔）：缺键 ⇒ false（没有在途任务）。 */
    private static final String KEY_STRUCTURE_DIRTY = "structureDirty";
    /** 已触发的波次下标（0 基）：ListTag of int。缺键 → 空（旧存档 / 还没刷过任何波次）。 */
    private static final String KEY_FIRED_WAVES = "firedWaves";
    /**
     * 槽位干员的**最后已知位置**：ListTag of `{entity: IntArrayTag(4 int), x, y, z}`。
     * 缺键 ⇒ 空表。键是干员实体 UUID（{@code SlotState.entityId()}），值是最后观察到的方块坐标。
     */
    private static final String KEY_SLOT_POSITIONS = "slotPositions";
    /** 运行代际（long）：开新一局时 +1。缺键 ⇒ 0。 */
    private static final String KEY_RUN_GENERATION = "runGeneration";
    /** 技能持久化状态（schema 12）。 */
    private static final String KEY_SKILL_STATES = "skills";
    private static final String KEY_SKILL_ID = "skillId";
    private static final String KEY_SKILL_ACTIVE_UNTIL = "activeUntilTick";
    private static final String KEY_SKILL_COOLDOWN_UNTIL = "cooldownUntilTick";
    /** roster：本局应存在的实体身份清单（schema 11）。 */
    private static final String KEY_ROSTER = "entities";
    /** roster 条目内层：实体 UUID（int[4]）。 */
    private static final String KEY_ROSTER_UUID = "uuid";
    /** roster 条目内层：enemy / operator。 */
    private static final String KEY_ROSTER_KIND = "kind";
    /** roster 条目内层：单位定义 id。 */
    private static final String KEY_ROSTER_DEF_ID = "defId";
    /** roster 条目内层：实体代际。 */
    private static final String KEY_ROSTER_GENERATION = "generation";
    /** roster 条目内层：最后已知位置（可选，int[3]）。 */
    private static final String KEY_ROSTER_POS = "lastKnownPos";
    /**
     * 内层：最后已知位置的三个坐标。**按 int 落盘**，不用 {@code BlockPos#asLong()}
     * ——后者是 26 位/轴打包，极值坐标会被截断（负坐标与 ±2^31 必须原样往返）。
     */
    private static final String KEY_POS_X = "x";
    private static final String KEY_POS_Y = "y";
    private static final String KEY_POS_Z = "z";
    /** 卡组表：ListTag of {uuid, list: ListTag<String>}（方案 B-2 的编码约定）。 */
    private static final String KEY_DECKS = "decks";
    /** 槽位状态表：ListTag of {uuid, slots: ListTag of {state, entity?, cooldown}}。 */
    private static final String KEY_SLOTS = "slots";
    /** Deck 内层：与 defIds 等长的技能选择表（schema 13）。 */
    private static final String KEY_DECK_SKILLS = "skills";
    private static final String KEY_DECK_SIZE = "deckSizeOverride";
    private static final String KEY_DECK_SHARING = "deckSharing";
    private static final String KEY_MAX_CONCURRENT = "maxConcurrentOverride";
    /** 共享 DP 池余额（{@code dpPerPlayerMode == false} 时全体共用）。 */
    private static final String KEY_DP_SHARED = "dpShared";
    /** 每玩家余额表：ListTag of {uuid, dp}。 */
    private static final String KEY_DP_PER_PLAYER = "dpPerPlayer";
    /** DP 归属开关：true = 每人独立 PER_PLAYER，false（默认）= 整关共享 SHARED。 */
    private static final String KEY_DP_PER_PLAYER_MODE = "dpPerPlayerMode";
    /** 本局已推进的 DP 累计 tick（独立模式算中途加入补额用）。 */
    private static final String KEY_DP_ACCRUED_TICKS = "dpAccruedTicks";
    /** 内层：某玩家的 DP 余额（顶层是表，这里是表项）。 */
    private static final String KEY_DP_BALANCE = "dp";
    /** 内层：卡组/槽位表的主人（玩家 UUID）。 */
    private static final String KEY_OWNER = "uuid";
    /** 内层：有序 defId 表。 */
    private static final String KEY_DEF_IDS = "list";
    /** 内层：某玩家的槽位状态表（与顶级键同名的不同层级）。 */
    private static final String KEY_SLOT_STATES = "slots";
    /** 内层：槽位状态名（READY / ON_FIELD / COOLDOWN）。 */
    private static final String KEY_SLOT_STATE = "state";
    /** 内层：ON_FIELD 的实体 UUID。 */
    private static final String KEY_ENTITY = "entity";
    /** 内层：COOLDOWN 的剩余 tick。 */
    private static final String KEY_COOLDOWN = "cooldown";
    /** 结构版本键；`LevelRegistry` 需要在"缺键（更早的版本）"与"版本不匹配"之间区分，故对外可见。 */
    public static final String KEY_SCHEMA = "schema";

    /**
     * 未解析记录的只读摘要（纯函数，供 LevelRegistry / 诊断与 Selftest 共用）：
     * 只从原始 NBT 取名字与 schema，取不到就给占位，绝不修改 tag。
     */
    public static String summarizeUnparsed(int index, CompoundTag tag) {
        String name = tag.contains("name", Tag.TAG_STRING) ? tag.getString("name") : "?";
        int schema = tag.contains(KEY_SCHEMA, Tag.TAG_INT) ? tag.getInt(KEY_SCHEMA) : -1;
        return "#" + index + " " + name + " (schema " + schema + ")";
    }

    private final UUID id;
    private String name;
    private ResourceKey<Level> dimension;
    private long cell;
    private LevelDefinition definition;
    private LevelState state;
    private int gateHp;
    private int gateMaxHp;
    private int remaining;
    private int alive;
    private int pending;
    private int interval = -1;
    private final List<UUID> participants = new ArrayList<>();
    private PauseCause pauseCause = PauseCause.NONE;
    private int levelTicks;
    @Nullable
    private BlockPos runGate;
    /**
     * 这一关占用的世界包围盒（可选）。**它是清理与崩溃恢复的唯一依据**：
     * 没有它就只能 {@code forceRelease} 并把"残留可能还在"写进日志（见 {@code StructureTask}）。
     *
     * <p>铁律：任何方块写入之前必须先把它写进记录并落盘 —— 崩在中途时，磁盘上这条盒子
     * 是"要清哪里"的最后一手信息。
     *
     * <p>{@code null} 的两种含义都是**"没有要清的东西"**：从未记录过，或**清理任务成功后已清空**
     * ——**已清空的盒子不构成占用**（规则见 {@code StructureJob#boxAfterFinish}）。后者是
     * {@code /ap level build} 能把关卡搬到不相邻新原点的前提：只要记录里还挂着旧盒子，
     * 「不相接就拒绝」那道闸就会一直要求先 clear，而 clear 完盒子还在，命令给出的提示于是永远无法满足。
     */
    @Nullable
    private BuildBox buildBox;
    /**
     * **结构任务在途标记**：有清理/填充任务已经入队、但还没成功收尾。
     *
     * <p>为什么需要它（而不是从状态反推）：{@code CellState.forLevelState(VICTORY|DEFEAT)} 恒为
     * {@code CLEANING}（重启时按记录状态重建，清理成功也不会变），而 {@code buildBox} 只表达"这一关
     * 涉及哪片地"——FILL 成功后收窄、CLEAR 成功后清空，两者都不等于"做完了"，所以**世界面没有任何字段
     * 能表达"这件事已经做完"**。少了这条持久化表示，重启时只能把每个结束态关卡当成"还没清"——
     * 于是清完的关卡每次重启都重清一遍，而 {@code /ap level build} 在结束态上的修复成果会被下一次重启
     * 清成空气。
     *
     * <p>两处唯一的写点（都在 {@code BattleSession}）：**入队时置 true 并落盘**（在任何方块写入之前），
     * **任务成功时置 false 并落盘**；**失败保持 true**（世界仍是半完成状态，重启要能继续处理）。
     */
    private boolean structureDirty;
    /**
     * 每玩家的卡组（含槽位状态）。方案 B-2 把它拆成 `decks` / `slots` 两张表落盘，
     * 内存里合成一份 {@link Deck}：同一份状态只有一处真值，不会出现"卡组改了槽位没跟上"的漂移（方案 §9 风险 1）。
     */
    private final Map<UUID, Deck> decks = new LinkedHashMap<>();
    /** 关卡级槽位数覆盖；`<= 0` 表示未设置（用 {@link Deck#DEFAULT_SLOT_COUNT}）。 */
    private int deckSizeOverride = -1;
    private boolean deckSharing;
    /** 关卡级同时在场上限覆盖；`<= 0` 表示未设置（由 runtime 回落到代码常量，Config 项已删除）。 */
    private int maxConcurrentOverride = -1;
    /**
     * 共享 DP 池余额（方案《费用与撤退》§3）。**当前值**落盘，
     * 初始值来自 `Config.dpInitial`（{@code battle} 不依赖 Config，故由 `LevelRegistry` 在新建记录时写入）。
     */
    private double dpShared;
    /** 每玩家 DP 余额（独立模式的真值；共享模式下不写这张表）。 */
    private final Map<UUID, Double> dpPerPlayer = new LinkedHashMap<>();
    /**
     * DP 归属开关：{@code true} = **每人独立 PER_PLAYER**，{@code false}（默认，决策 E1）= **整关共享 SHARED**。
     * 与 {@link DpRules#balanceFor} 的 {@code perPlayer} 参数**同极性**，可直接传，不需要取反。
     */
    private boolean dpPerPlayerMode;
    /** 本局已推进的 DP 累计 tick（只用于独立模式算中途加入补额，封顶按 `Config.dpCap`）。 */
    private long dpAccruedTicks;
    /**
     * 已触发的波次下标（0 基）。**用 int 列表而不是 boolean 数组**：波次表可以在运行期被编辑
     * （`/ap wave add|entry|remove|clear`），长度会变，按下标对齐的数组会整体错位；
     * 列表只记录"确实触发过哪些行号"，与波次表当前长度无关。
     */
    private final List<Integer> firedWaves = new ArrayList<>();
    /**
     * 槽位干员的**最后已知位置**（键 = 干员实体 UUID = {@code SlotState.entityId()}，值 = 坐标）。
     *
     * <p><b>它不是权威位置，只是最后一次观察到它的位置</b>。唯一用途是回答一个否则无法回答的问题：
     * "这个槽位的实体还可能在世界里吗？" —— 服务器重启 / 玩家走远之后，追踪表只装**已加载区块**
     * 里的实体，把"不在追踪表"直接当成"已离场"会把 PAUSED 关卡的整个槽位表批量降级成冷却。
     * 有了这条记录，runtime 才能先问"那块区块加载了吗"（见 {@link SlotTrackingRules#evaluate}），
     * 而**区块没加载时不能据此判定离场**。
     *
     * <p>位置放这里而不是 {@link SlotState}：后者是不可变 record、会进快照与网络协议，
     * 加字段会波及协议；而"最后观察到的位置"是本局进度，本来就该跟记录一起落盘。
     */
    private final Map<UUID, BlockPos> slotPositions = new LinkedHashMap<>();
    /**
     * 运行代际：**每开一局 +1**，实体的代际与本值不相等时不得被接管
     * （{@link SlotTrackingRules#adoptable}）。0 = 还没开过局（含旧存档缺键）。
     *
     * <p>它挡的是"上一局的残留实体被下一局按 levelId 收编"——那会变成幽灵敌人 / 幽灵干员。
     */
    private long runGeneration;
    /**
     * 本局应存在的实体身份（敌人 + 无槽位干员）。有槽位干员由 {@code Deck.slotState} 拥有，不进这里。
     *
     * <p>它是"允许清单"，不是位置/血量真值：对账器只认清单里的 UUID，清单外的同代实体一律丢弃。
     */
    private final List<LevelEntityRef> roster = new ArrayList<>();
    /** 技能状态（schema 12）：每干员最多一条，时间基准 levelTicks。 */
    private final List<LevelSkillState> skillStates = new ArrayList<>();

    public LevelRecord(UUID id, String name, ResourceKey<Level> dimension, long cell) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = requireName(name);
        this.dimension = Objects.requireNonNull(dimension, "dimension");
        this.cell = cell;
        this.definition = new LevelDefinition();
        this.state = LevelState.IDLE;
    }

    private static String requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("关卡名不能为空");
        }
        return name;
    }

    public UUID id() {
        return id;
    }

    public String name() {
        return name;
    }

    public void setName(String name) {
        this.name = requireName(name);
    }

    public ResourceKey<Level> dimension() {
        return dimension;
    }

    public void setDimension(ResourceKey<Level> dimension) {
        this.dimension = Objects.requireNonNull(dimension, "dimension");
    }

    public long cell() {
        return cell;
    }

    public void setCell(long cell) {
        this.cell = cell;
    }

    public LevelDefinition definition() {
        return definition;
    }

    public void setDefinition(LevelDefinition definition) {
        this.definition = Objects.requireNonNull(definition, "definition");
    }

    public LevelState state() {
        return state;
    }

    /**
     * 运行期状态写入口：生产代码只能经 {@link org.lingZero.runtime.LevelRegistry#applyState} 调用，
     * 以便同时推进 {@code CellAllocator}。直接写 {@code state} 会让记录与格阵脱节。
     */
    public void transitionTo(LevelState next) {
        this.state = Objects.requireNonNull(next, "state");
    }

    /** 仅包内可写；生产路径走 transitionTo（经 LevelRegistry.applyState）。 */
    void setState(LevelState state) {
        this.state = Objects.requireNonNull(state, "state");
    }

    public CellState cellState() {
        return CellState.forLevelState(state);
    }

    public int gateHp() {
        return gateHp;
    }

    /** 新关卡初始化蓝门：上限 + 当前血量回满。 */
    public void initializeGate(int maxHp) {
        setGateMaxHp(maxHp);
        setGateHp(this.gateMaxHp);
    }

    /** 仅包内可写；运行时走 initializeGate / damageGate。 */
    void setGateHp(int gateHp) {
        this.gateHp = Math.max(0, gateHp);
    }

    public int gateMaxHp() {
        return gateMaxHp;
    }

    /** 仅包内可写；运行时走 initializeGate。 */
    void setGateMaxHp(int gateMaxHp) {
        this.gateMaxHp = Math.max(1, gateMaxHp);
    }

    public int remaining() {
        return remaining;
    }

    /** 仅包内（载入归一化 / 记录自身操作）可写；运行时走 queueEnemies / recordSpawnedEnemy / settleEnemy。 */
    void setRemaining(int remaining) {
        this.remaining = Math.max(0, remaining);
    }

    public int alive() {
        return alive;
    }

    /** 仅包内可写；运行时走 markEnemyLoaded / resetAlive / settleEnemy。 */
    void setAlive(int alive) {
        this.alive = Math.max(0, alive);
    }

    /** 生成队列里尚未出场的数量（暂停快照；只用于重排队列，不参与胜负判定）。 */
    public int pending() {
        return pending;
    }

    /** 仅包内可写；运行时走 queueEnemies / recordSpawnedEnemy / recordSpawnFailed。 */
    void setPending(int pending) {
        this.pending = Math.max(0, pending);
    }

    /** 生成间隔；`<= 0` 表示未设置，调用方回落到 `Config.spawnIntervalTicks`。 */
    public int interval() {
        return interval;
    }

    /** 仅包内可写；运行时走 startRun / resetRun / LevelLoadRules。 */
    void setInterval(int interval) {
        this.interval = interval;
    }

    public List<UUID> participants() {
        return Collections.unmodifiableList(participants);
    }

    /** 仅包内可写；运行时走 startRun / resetRun / LevelLoadRules。 */
    void setParticipants(Collection<UUID> ids) {
        participants.clear();
        if (ids != null) {
            for (UUID id : ids) {
                if (id != null && !participants.contains(id)) {
                    participants.add(id);
                }
            }
        }
    }

    public PauseCause pauseCause() {
        return pauseCause;
    }

    /** 暂停原因（运行期元数据，不改变 state；state 只走 LevelRegistry.applyState）。 */
    public void markPause(PauseCause cause) {
        this.pauseCause = Objects.requireNonNull(cause, "cause");
    }

    /** 恢复：暂停原因归 NONE。 */
    public void clearPause() {
        this.pauseCause = PauseCause.NONE;
    }

    /** 仅包内可写；运行时走 markPause / clearPause。 */
    void setPauseCause(PauseCause cause) {
        this.pauseCause = cause == null ? PauseCause.NONE : cause;
    }

    /** 本局进度 tick 数（仅 RUNNING 推进；触发器用）。 */
    public int levelTicks() {
        return levelTicks;
    }

    /** 仅包内可写；运行时走 tickLevelClock / startRun / resetRun。 */
    void setLevelTicks(int levelTicks) {
        this.levelTicks = Math.max(0, levelTicks);
    }

    /** 起局快照的蓝门位置：进行中的一局不受配置改动影响；缺省回落到 definition.gatePos()。 */
    @Nullable
    public BlockPos runGate() {
        return runGate;
    }

    /** 仅包内可写；运行时走 startRun / resetRun / LevelLoadRules。 */
    void setRunGate(@Nullable BlockPos pos) {
        this.runGate = pos == null ? null : pos.immutable();
    }

    /** 这一关占用的世界包围盒；{@code null} = 从未记录过（没有可清理的范围）。 */
    @Nullable
    public BuildBox buildBox() {
        return buildBox;
    }

    /**
     * 记下这一关占用的世界包围盒。{@code null} 表示清除（"这一关不再占任何世界范围"）。
     *
     * <p>**改完必须标脏**，而且必须在同一个 tick 内、在第一个方块写入之前完成 ——
     * 见字段注释里的铁律。
     */
    /**
     * 入队一次结构任务的记录侧变更：**盒子 + 在途标记同处写入**。
     *
     * <p>这是"先落盘、后动方块"铁律的 API 入口；调用方随后必须立即 {@code flush()}。
     * 盒子不允许为空（没有范围就没有任务）；要清掉盒子请用 {@link #finishStructureTask}。
     */
    public void beginStructureTask(BuildBox box) {
        this.buildBox = Objects.requireNonNull(box, "box");
        this.structureDirty = true;
    }

    /**
     * 结构任务成功收尾：盒子收窄/清空 + 在途标记 false 同处写入。
     * CALLER 负责与格子释放同一次 {@code flush()}。
     *
     * @param box 收尾后的盒子；CLEAR 成功为 null（已清空的盒子不构成占用）
     */
    public void finishStructureTask(@Nullable BuildBox box) {
        this.buildBox = box;
        this.structureDirty = false;
    }

    /** 包内可见：运行时只走 beginStructureTask / finishStructureTask，保证盒子与标记同处写入。 */
    void setBuildBox(@Nullable BuildBox box) {
        this.buildBox = box;
    }

    /**
     * 是否有一个**还没成功收尾**的结构任务（清理 / 填充）。
     *
     * <p>它是重启后"要不要继续处理"的唯一依据（{@code BattleSession#recoverPendingCleanup}），
     * 也是"现在能不能开局 / 重置"的门（{@code BattleSession#isBlockedByCleanup}）。
     * 落盘时机见字段注释：入队置 true、成功置 false、失败保持 true。
     */
    public boolean structureDirty() {
        return structureDirty;
    }

    /** 包内可见：运行时只走 beginStructureTask / finishStructureTask；单独改标记会让盒子与标记漂移。 */
    void setStructureDirty(boolean structureDirty) {
        this.structureDirty = structureDirty;
    }

    /**
     * 关卡级槽位数覆盖；`<= 0` 表示未设置。
     *
     * <p>覆盖项放这里而不是 {@link LevelDefinition} 的理由见类注释：它们与卡组同属"这一局的数据"，
     * 受决策 E3（仅 IDLE 可编辑）约束，且必须与记录同版本落盘。
     */
    public int deckSizeOverride() {
        return deckSizeOverride;
    }

    public void setDeckSizeOverride(int deckSizeOverride) {
        this.deckSizeOverride = deckSizeOverride;
    }

    /** 实际生效的槽位数：关卡覆盖优先，否则代码常量（决策 D3）。 */
    public int deckSlots() {
        return deckSizeOverride > 0 ? deckSizeOverride : Deck.DEFAULT_SLOT_COUNT;
    }

    /** 卡组共享模式开关（决策 D2：布局支持两种，行为先只做每人独立）。 */
    public boolean deckSharing() {
        return deckSharing;
    }

    public void setDeckSharing(boolean deckSharing) {
        this.deckSharing = deckSharing;
    }

    /** 关卡级同时在场上限覆盖；`<= 0` 表示未设置（由 runtime 回落到代码常量，Config 项已删除）。 */
    public int maxConcurrentOverride() {
        return maxConcurrentOverride;
    }

    public void setMaxConcurrentOverride(int maxConcurrentOverride) {
        this.maxConcurrentOverride = maxConcurrentOverride;
    }

    /**
     * 共享 DP 池余额。这里只保证**非负有限**：上限（`Config.dpCap`）由 {@link DpRules} 的调用方把住，
     * 记录里再存一份 cap 会变成两处真值（改配置后旧存档余额与 cap 打架）。
     */
    public double dpShared() {
        return dpShared;
    }

    /** 非有限值按 0 处理、负值钳 0（DP 永不为负）；封顶由调用方按 `Config.dpCap` 负责。 */
    /** 仅包内可写；运行时走 initializeDp / resetDp / writeDpBalance / accrueDp。 */
    void setDpShared(double dpShared) {
        this.dpShared = sanitizeDp(dpShared);
    }

    /** 每玩家余额表（只读视图；写入走 {@link #setDpBalance}）。 */
    public Map<UUID, Double> dpPerPlayer() {
        return Collections.unmodifiableMap(dpPerPlayer);
    }

    /**
     * 每玩家余额表的**不可变副本**（{@link #dpPerPlayer} 那个视图仍指向内部 map）。
     *
     * <p>给外部消费者（{@code DpRules} 的余额解析、按 keySet 逐人回复）用：副本拿到手之后
     * 内部 map 再被 {@link #setDpBalance} 改动也不会撞 {@code ConcurrentModificationException}。
     */
    public Map<UUID, Double> dpPerPlayerView() {
        return Map.copyOf(dpPerPlayer);
    }

    /** 清空每玩家余额表（{@code resetDp} 用；"清空"与"逐个写成 0"不同——见 DpRules#balanceFor 的缺省语义）。 */
    void clearDpBalances() {
        dpPerPlayer.clear();
    }

    /** 写某玩家的余额；null 玩家忽略，非有限值按 0、负值钳 0（DP 永不为负）。 */
    void setDpBalance(UUID playerId, double balance) {
        if (playerId == null) {
            return;
        }
        dpPerPlayer.put(playerId, sanitizeDp(balance));
    }

    /**
     * DP 归属开关：{@code true} = 每人独立 PER_PLAYER，{@code false}（默认）= 整关共享 SHARED。
     * 与 {@link DpRules#balanceFor} 的 {@code perPlayer} 参数同极性，可直传。
     */
    public boolean dpPerPlayerMode() {
        return dpPerPlayerMode;
    }

    /** 仅包内可写；运行时走 initializeDp（resetDp 保留模式）。 */
    void setDpPerPlayerMode(boolean dpPerPlayerMode) {
        this.dpPerPlayerMode = dpPerPlayerMode;
    }

    /** 本局已推进的 DP 累计 tick（独立模式算中途加入补额用）；负值钳 0。 */
    public long dpAccruedTicks() {
        return dpAccruedTicks;
    }

    /** 仅包内可写；运行时走 initializeDp / resetDp / accrueDp。 */
    void setDpAccruedTicks(long dpAccruedTicks) {
        this.dpAccruedTicks = Math.max(0L, dpAccruedTicks);
    }

    /** 新关卡初始化 DP：模式 + 共享初始值 + 清空独立表 + 累计 tick 归零。 */
    public void initializeDp(boolean perPlayerMode, double initial) {
        this.dpPerPlayerMode = perPlayerMode;
        this.dpShared = sanitizeDp(initial);
        this.dpPerPlayer.clear();
        this.dpAccruedTicks = 0L;
    }

    /** 一局作废/重置 DP：保留当前模式，共享池回初始值、清空独立表、累计 tick 归零。 */
    public void resetDp(double initial) {
        this.dpShared = sanitizeDp(initial);
        this.dpPerPlayer.clear();
        this.dpAccruedTicks = 0L;
    }

    /** 按当前模式写"已经算好"的余额：独立写该玩家，共享写共享池。 */
    public void writeDpBalance(@Nullable UUID playerId, double balance) {
        if (dpPerPlayerMode) {
            setDpBalance(playerId, balance);
        } else {
            setDpShared(balance);
        }
    }

    /**
     * 推进一个 DP tick：独立模式对表里每个玩家各回复一次，共享模式回共享池；累计 tick +1。
     * 不标脏（逐 tick 标脏等于每 tick 落盘，由调用方的结构变化一并保存）。
     */
    public void accrueDp(double regenPerTick, double cap) {
        if (dpPerPlayerMode) {
            for (Map.Entry<UUID, Double> entry : dpPerPlayer.entrySet()) {
                entry.setValue(DpRules.regen(entry.getValue(), 1, regenPerTick, cap));
            }
        } else {
            dpShared = DpRules.regen(dpShared, 1, regenPerTick, cap);
        }
        if (dpAccruedTicks < Long.MAX_VALUE) {
            dpAccruedTicks++;
        }
    }

    /** 已触发的波次下标（0 基，按写入顺序）。只读视图；写走 {@link #markWaveFired} 一族。 */
    public List<Integer> firedWaves() {
        return Collections.unmodifiableList(firedWaves);
    }

    /** 该波次是否已触发。越界 / 负数一律 false（波次表可被编辑，长度会变，不按下标对齐）。 */
    public boolean isWaveFired(int index) {
        return firedWaves.contains(index);
    }

    /** 记一次触发；负数忽略、已存在不重复（同一波次不会被记两次）。 */
    public void markWaveFired(int index) {
        if (index >= 0 && !firedWaves.contains(index)) {
            firedWaves.add(index);
        }
    }

    /** 撤销一次触发（回退索引的入口）。 @return 是否确实移除 */
    public boolean unmarkWaveFired(int index) {
        return firedWaves.remove(Integer.valueOf(index));
    }

    public void clearFiredWaves() {
        firedWaves.clear();
    }

    /** 整体替换（读档用）：null 元素与负数丢弃、重复只留第一次出现的那个。 */
    public void setFiredWaves(Collection<Integer> indexes) {
        firedWaves.clear();
        if (indexes == null) {
            return;
        }
        for (Integer index : indexes) {
            if (index != null && index >= 0 && !firedWaves.contains(index)) {
                firedWaves.add(index);
            }
        }
    }

    /**
     * 某干员实体的**最后已知位置**；从未记录过、或已被 {@link #clearSlotPosition} 清掉时返回 {@code null}。
     *
     * <p><b>不是权威位置</b>：它只是"最后一次在已加载区块里看到它"的坐标。唯一用途是配合
     * {@link SlotTrackingRules#evaluate} 判断那块区块加载了没有 —— **区块没加载时不能据此判定离场**，
     * "没有记录" 与 "区块没加载" 在那里同样是 {@link SlotTrackingRules.Verdict#UNKNOWN}。
     */
    @Nullable
    public BlockPos slotPosition(@Nullable UUID entityId) {
        return entityId == null ? null : slotPositions.get(entityId);
    }

    /**
     * 记下某干员实体的最后已知位置（覆盖旧值；存不可变副本）。
     *
     * <p>语义与 {@link #slotPosition} 同一条：这是**观察记录**，不是权威位置；"记录里有坐标"
     * 不等于"这个干员还在场上"。改完由调用方标脏。
     *
     * @param entityId 干员实体 UUID；{@code null} 忽略（槽位不在场时 {@code SlotState.entityId()} 就是 null）
     * @param pos      坐标；{@code null} 忽略（等价于不记录）
     */
    public void observeSlotPosition(@Nullable UUID entityId, @Nullable BlockPos pos) {
        setSlotPosition(entityId, pos);
    }

    /** 清除某干员的最后已知位置（槽位离开 ON_FIELD、或确认实体已消失时调用）；{@code null} 忽略。 */
    public void forgetSlotPosition(@Nullable UUID entityId) {
        clearSlotPosition(entityId);
    }

    /** 仅包内可写；运行时走 observeSlotPosition / forgetSlotPosition。 */
    void setSlotPosition(@Nullable UUID entityId, @Nullable BlockPos pos) {
        if (entityId == null || pos == null) {
            return;
        }
        slotPositions.put(entityId, pos.immutable());
    }

    /** 仅包内可写；运行时走 forgetSlotPosition / clearSlotPositions。 */
    void clearSlotPosition(@Nullable UUID entityId) {
        if (entityId != null) {
            slotPositions.remove(entityId);
        }
    }

    /**
     * 清空整张最后已知位置表：槽位**全部**复位时调用（reset / 非活跃载入 / 开新局）。
     *
     * <p>它只是探针，不是权威状态；槽位都不在场了还留着旧条目，只会在每次换局时缓慢累积落盘体积。
     */
    public void clearSlotPositions() {
        slotPositions.clear();
    }

    /**
     * 整张表的**只读快照**（副本：拿在手里之后记录再变也不会撞 {@code ConcurrentModificationException}）。
     * 迭代顺序为写入顺序，结果稳定。
     */
    public Map<UUID, BlockPos> slotPositions() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(slotPositions));
    }

    /** 运行代际（上一次开局时递增）；0 = 还没开过局（含旧存档缺键）。 */
    public long runGeneration() {
        return runGeneration;
    }

    /** 直接写代际（读档 / 归零用；开局请走 {@link #beginRunGeneration}）。 */
    /** 仅包内可写；运行时走 beginRunGeneration（读档/测试用 setter）。 */
    void setRunGeneration(long generation) {
        this.runGeneration = generation;
    }

    /** 开新一局：代际 +1 并返回新值。允许回绕（long 够用，不做特判）。 */
    public long beginRunGeneration() {
        return ++runGeneration;
    }

    /**
     * 一局开局的记录侧变更：蓝门/计数/间隔/参与者/快照/暂停原因/levelTicks 一次写完，
     * 并清空 roster 与已触发波次。调用方负责代际、状态、槽位/DP/实体清场；本方法不碰世界、不标脏。
     */
    public void startRun(int total, int intervalTicks, int gateMaxHp, Collection<UUID> participants,
            @Nullable BlockPos gate) {
        setGateMaxHp(gateMaxHp);
        setGateHp(this.gateMaxHp);
        setRemaining(total);
        setPending(total);
        setAlive(0);
        setInterval(Math.max(1, intervalTicks));
        setParticipants(participants);
        setRunGate(gate);
        setPauseCause(PauseCause.NONE);
        setLevelTicks(0);
        clearFiredWaves();
        clearRoster();
        clearSkillStates();
    }

    /** 一局作废：蓝门回满、计数/参与者/快照/暂停原因/levelTicks 归零，清 roster 与波次进度。 */
    public void resetRun(int gateMaxHp) {
        setGateMaxHp(gateMaxHp);
        setGateHp(this.gateMaxHp);
        setRemaining(0);
        setPending(0);
        setAlive(0);
        setParticipants(List.of());
        setRunGate(null);
        setPauseCause(PauseCause.NONE);
        setLevelTicks(0);
        clearFiredWaves();
        clearRoster();
        clearSkillStates();
    }

    /** 波次触发 / `/ap spawn` 的计数追加：remaining 与 pending 同步增加。 */
    public void queueEnemies(int amount) {
        if (amount <= 0) {
            return;
        }
        setRemaining(addClamped(remaining, amount));
        setPending(addClamped(pending, amount));
    }

    /**
     * 登记一个已经加入世界的敌人：roster 加一条、pending--、alive++。
     * 返回 false 时调用方必须丢弃实体并按生成失败结算；本方法不会留下半条记录。
     */
    public boolean recordSpawnedEnemy(@Nullable LevelEntityRef ref) {
        if (ref == null || pending <= 0 || !registerEntity(ref)) {
            return false;
        }
        pending--;
        alive = addClamped(alive, 1);
        return true;
    }

    /** 生成失败（实体没建出来 / 没加进世界 / roster 拒绝）：pending--、remaining--，不碰 roster。 */
    public void recordSpawnFailed() {
        if (pending > 0) {
            pending--;
        }
        if (remaining > 0) {
            remaining--;
        }
    }

    /** 接管到一个已加载敌人时给 alive +1（它此时还不在 tracked 表里）。 */
    public void markEnemyLoaded() {
        alive = addClamped(alive, 1);
    }

    /** 载入会话时 alive 不落盘，从 0 开始按接管重算。 */
    public void resetAlive() {
        setAlive(0);
    }

    /** 只推进本局时钟；PAUSED 不调用。 */
    public void tickLevelClock() {
        setLevelTicks(levelTicks + 1);
    }

    /** 蓝门受一次伤害（口径唯一出处仍是 BattleRules#applyGateDamage）。 */
    public int damageGate() {
        setGateHp(BattleRules.applyGateDamage(gateHp));
        return gateHp;
    }

    /**
     * 一个敌人的计数结算：tracked 决定 alive，roster 决定 remaining。
     *
     * @return roster 是否真的移除了它；tracked=true 而返回 false 说明簿记损坏，调用方应打 ERROR
     *         并不要再猜着扣 remaining（让 INV-1 报出来）
     */
    public boolean settleEnemy(@Nullable UUID entityId, boolean tracked) {
        boolean rostered = removeEntity(entityId);
        if (tracked) {
            setAlive(alive - 1);
        }
        if (rostered) {
            setRemaining(remaining - 1);
        }
        return rostered;
    }

    private static int addClamped(int value, int amount) {
        long sum = (long) value + amount;
        return sum > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) sum;
    }

    /** roster 的只读快照（副本：迭代期间记录再变也不会撞 {@code ConcurrentModificationException}）。 */
    public List<LevelEntityRef> roster() {
        return Collections.unmodifiableList(new ArrayList<>(roster));
    }

    public int rosterSize() {
        return roster.size();
    }

    /** 只数敌人：无槽位干员也在 roster 里，但**不参与** remaining / 胜利判定。 */
    public int enemyRosterCount() {
        int count = 0;
        for (LevelEntityRef ref : roster) {
            if (ref.isEnemy()) {
                count++;
            }
        }
        return count;
    }

    public boolean rosterContains(@Nullable UUID entityId) {
        return entityId != null && rosterEntry(entityId) != null;
    }

    @Nullable
    public LevelEntityRef rosterEntry(@Nullable UUID entityId) {
        if (entityId == null) {
            return null;
        }
        for (LevelEntityRef ref : roster) {
            if (ref.uuid().equals(entityId)) {
                return ref;
            }
        }
        return null;
    }

    /** 该 UUID 是否已由某个 {@code ON_FIELD} 槽位拥有（INV-5 的反向查询）。 */
    public boolean isSlotOnField(@Nullable UUID entityId) {
        if (entityId == null) {
            return false;
        }
        for (Deck deck : decks.values()) {
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                SlotState state = deck.slotState(slot);
                if (state != null && state.isOnField() && entityId.equals(state.entityId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 归属判定：roster 或某个 ON_FIELD 槽位拥有它。
     *
     * <p>这是对账器的**唯一允许清单**；两者都没有的实体，即使 levelId / 代际都对，也不得被接管。
     */
    public boolean ownsEntity(@Nullable UUID entityId) {
        return rosterContains(entityId) || isSlotOnField(entityId);
    }

    /** 写入路径预检：roster 未满才允许生成新的无槽位实体。 */
    public boolean canRegisterEntity() {
        return roster.size() < MAX_ROSTER_ENTRIES;
    }

    /**
     * 登记一条所有权（运行时：生成敌人 / 无槽位干员）。
     *
     * <p>拒绝条件：重复 UUID、已被 ON_FIELD 槽位拥有、roster 已满、或代际不是本局。
     * 返回 false 时调用方必须把刚创建的实体丢弃，并把这次生成按失败结算；**不得**先写入再回滚。
     */
    public boolean registerEntity(@Nullable LevelEntityRef ref) {
        if (ref == null || ref.generation() != runGeneration) {
            return false;
        }
        if (rosterContains(ref.uuid()) || isSlotOnField(ref.uuid()) || !canRegisterEntity()) {
            return false;
        }
        roster.add(ref);
        return true;
    }

    /** @return 是否确实移除了条目（对账器用它判断这次结算是否真的发生） */
    public boolean removeEntity(@Nullable UUID entityId) {
        if (entityId == null) {
            return false;
        }
        return roster.removeIf(ref -> ref.uuid().equals(entityId));
    }

    /**
     * 更新探针位置；条目不存在或坐标没变时返回 false。
     *
     * <p>只在生成 / 接管 / 卸载等一次性事件调用，**不要逐 tick 调**：位置只是探针，
     * 逐 tick 改它只会制造无意义的脏标记。
     */
    public boolean updateEntityPosition(@Nullable UUID entityId, @Nullable BlockPos pos) {
        if (entityId == null) {
            return false;
        }
        for (int i = 0; i < roster.size(); i++) {
            LevelEntityRef ref = roster.get(i);
            if (ref.uuid().equals(entityId)) {
                BlockPos next = pos == null ? null : pos.immutable();
                if (Objects.equals(ref.lastKnownPos(), next)) {
                    return false;
                }
                roster.set(i, ref.withPosition(next));
                return true;
            }
        }
        return false;
    }

    /** 清空 roster：开新局 / reset / 非活跃状态归一化。**不碰 remaining / pending**。 */
    public void clearRoster() {
        roster.clear();
    }

    /** 技能状态只读快照。 */
    public List<LevelSkillState> skillStates() {
        return List.copyOf(skillStates);
    }

    @Nullable
    public LevelSkillState skillState(@Nullable UUID entityId) {
        if (entityId == null) {
            return null;
        }
        for (LevelSkillState state : skillStates) {
            if (state.entityId().equals(entityId)) {
                return state;
            }
        }
        return null;
    }

    /**
     * 写入/替换某干员的技能状态。返回 false 表示未改变（内容相同）或超出上限。
     * 调用方负责标脏/落盘。
     */
    public boolean setSkillState(@Nullable LevelSkillState state) {
        if (state == null) {
            return false;
        }
        for (int i = 0; i < skillStates.size(); i++) {
            if (skillStates.get(i).entityId().equals(state.entityId())) {
                if (skillStates.get(i).equals(state)) {
                    return false;
                }
                skillStates.set(i, state);
                return true;
            }
        }
        if (skillStates.size() >= MAX_SKILL_STATES) {
            return false;
        }
        skillStates.add(state);
        return true;
    }

    public boolean removeSkillState(@Nullable UUID entityId) {
        if (entityId == null) {
            return false;
        }
        return skillStates.removeIf(state -> state.entityId().equals(entityId));
    }

    public void clearSkillStates() {
        skillStates.clear();
    }

    /** 非有限 → 0；负值 → 0（DP 永不为负）。 */
    private static double sanitizeDp(double value) {
        return Double.isFinite(value) ? Math.max(0.0, value) : 0.0;
    }

    /** 只读视图；值本身是可变容器（改完卡组由调用方标脏）。 */
    public Map<UUID, Deck> decks() {
        return Collections.unmodifiableMap(decks);
    }

    /** @return 该玩家的卡组；没有则返回 null（新建走 {@link #deckOrCreate(UUID)}） */
    @Nullable
    public Deck deck(UUID playerId) {
        return decks.get(playerId);
    }

    /** 取该玩家的卡组；没有就按当前生效槽位数新建一份空卡组（全部槽位 READY）。 */
    public Deck deckOrCreate(UUID playerId) {
        Objects.requireNonNull(playerId, "playerId");
        Deck existing = decks.get(playerId);
        if (existing != null) {
            return existing;
        }
        Deck created = new Deck(deckSlots());
        decks.put(playerId, created);
        return created;
    }

    public static boolean isSchemaSupported(int schema) {
        return schema == CURRENT_SCHEMA;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID(KEY_ID, id);
        tag.putString(KEY_NAME, name);
        tag.putString(KEY_DIMENSION, dimension.location().toString());
        tag.putLong(KEY_CELL, cell);
        tag.put(KEY_DEFINITION, definition.save());
        tag.putString(KEY_STATE, state.name());
        tag.putInt(KEY_GATE_MAX_HP, gateMaxHp);
        tag.putInt(KEY_GATE_HP, gateHp);
        tag.putInt(KEY_REMAINING, remaining);
        tag.putInt(KEY_PENDING, pending);
        tag.putInt(KEY_INTERVAL, interval);
        ListTag participantTags = new ListTag();
        for (UUID participant : participants) {
            participantTags.add(uuidTag(participant));
        }
        tag.put(KEY_PARTICIPANTS, participantTags);
        tag.putString(KEY_PAUSE_CAUSE, pauseCause.name());
        tag.putInt(KEY_LEVEL_TICKS, levelTicks);
        if (runGate != null) {
            tag.put(KEY_RUN_GATE, new IntArrayTag(new int[]{runGate.getX(), runGate.getY(), runGate.getZ()}));
        }
        // 世界面：整段可选 compound，"有盒 / 无盒"就是"有键 / 无键"，不另存布尔
        if (buildBox != null) {
            tag.put(KEY_BUILD_BOX, buildBox.save());
        }
        // 在途标记按原值落盘（false 也写）：它是"有没有活没干完"的显式答案，不靠缺键表达
        tag.putBoolean(KEY_STRUCTURE_DIRTY, structureDirty);
        // 卡组刻意拆成 decks / slots 两张表（方案 B-2 的编码约定）：卡组内容是"玩家编了什么"，
        // 槽位状态是"这一局进行到哪了"，将来重置槽位时只需重写后者。
        ListTag deckTags = new ListTag();
        ListTag slotTags = new ListTag();
        for (Map.Entry<UUID, Deck> entry : decks.entrySet()) {
            deckTags.add(writeDeck(entry.getKey(), entry.getValue()));
            slotTags.add(writeSlots(entry.getKey(), entry.getValue()));
        }
        tag.put(KEY_DECKS, deckTags);
        tag.put(KEY_SLOTS, slotTags);
        tag.putInt(KEY_DECK_SIZE, deckSizeOverride);
        tag.putBoolean(KEY_DECK_SHARING, deckSharing);
        tag.putInt(KEY_MAX_CONCURRENT, maxConcurrentOverride);
        // 费用面：共享池一个数、独立模式一张 uuid→余额的表（ListTag，每项 {uuid, dp}）
        tag.putDouble(KEY_DP_SHARED, dpShared);
        ListTag dpTags = new ListTag();
        for (Map.Entry<UUID, Double> entry : dpPerPlayer.entrySet()) {
            CompoundTag dpTag = new CompoundTag();
            dpTag.put(KEY_OWNER, uuidTag(entry.getKey()));
            dpTag.putDouble(KEY_DP_BALANCE, entry.getValue());
            dpTags.add(dpTag);
        }
        tag.put(KEY_DP_PER_PLAYER, dpTags);
        tag.putBoolean(KEY_DP_PER_PLAYER_MODE, dpPerPlayerMode);
        tag.putLong(KEY_DP_ACCRUED_TICKS, dpAccruedTicks);
        // 波次面：触发过的下标（int 列表，不按下标对齐波次表长度）
        ListTag firedTags = new ListTag();
        for (int index : firedWaves) {
            firedTags.add(IntTag.valueOf(index));
        }
        tag.put(KEY_FIRED_WAVES, firedTags);
        // 追踪面：槽位干员的最后已知位置（一实体一项）。坐标按三个 int 落盘 —— 负坐标与极值原样往返，
        // 不用 asLong()（26 位/轴打包会截断）
        ListTag posTags = new ListTag();
        for (Map.Entry<UUID, BlockPos> entry : slotPositions.entrySet()) {
            BlockPos pos = entry.getValue();
            CompoundTag posTag = new CompoundTag();
            posTag.put(KEY_ENTITY, uuidTag(entry.getKey()));
            posTag.putInt(KEY_POS_X, pos.getX());
            posTag.putInt(KEY_POS_Y, pos.getY());
            posTag.putInt(KEY_POS_Z, pos.getZ());
            posTags.add(posTag);
        }
        tag.put(KEY_SLOT_POSITIONS, posTags);
        // roster：本局应存在的实体身份（敌人 + 无槽位干员）。空表也写，schema 11 的必填段。
        ListTag rosterTags = new ListTag();
        for (LevelEntityRef ref : roster) {
            CompoundTag refTag = new CompoundTag();
            refTag.put(KEY_ROSTER_UUID, uuidTag(ref.uuid()));
            refTag.putString(KEY_ROSTER_KIND, ref.kind().nbtName());
            refTag.putString(KEY_ROSTER_DEF_ID, ref.defId());
            refTag.putLong(KEY_ROSTER_GENERATION, ref.generation());
            if (ref.lastKnownPos() != null) {
                BlockPos pos = ref.lastKnownPos();
                refTag.put(KEY_ROSTER_POS,
                        new IntArrayTag(new int[]{pos.getX(), pos.getY(), pos.getZ()}));
            }
            rosterTags.add(refTag);
        }
        tag.put(KEY_ROSTER, rosterTags);
        // 技能状态（schema 12）：空表也写，和 roster 一样是必填段。
        ListTag skillTags = new ListTag();
        for (LevelSkillState state : skillStates) {
            CompoundTag skillTag = new CompoundTag();
            skillTag.put(KEY_ROSTER_UUID, uuidTag(state.entityId()));
            skillTag.putString(KEY_SKILL_ID, state.skillId());
            skillTag.putLong(KEY_SKILL_ACTIVE_UNTIL, state.activeUntilTick());
            skillTag.putLong(KEY_SKILL_COOLDOWN_UNTIL, state.cooldownUntilTick());
            skillTags.add(skillTag);
        }
        tag.put(KEY_SKILL_STATES, skillTags);
        // 代际按原值落盘（0 也写）：它是"下一局要不要重新接管"的显式答案，不靠缺键表达
        tag.putLong(KEY_RUN_GENERATION, runGeneration);
        tag.putInt(KEY_SCHEMA, CURRENT_SCHEMA);
        return tag;
    }

    /**
     * @return 读出的记录；结构版本不受支持时返回 `null`（调用方按决策 6 拒绝加载并打日志）
     */
    @Nullable
    public static LevelRecord load(CompoundTag tag) {
        if (!isSchemaSupported(tag.getInt(KEY_SCHEMA)) || !tag.hasUUID(KEY_ID)) {
            return null;
        }
        ResourceLocation dimensionId = ResourceLocation.tryParse(tag.getString(KEY_DIMENSION));
        if (dimensionId == null) {
            return null;
        }
        LevelRecord record = new LevelRecord(
                tag.getUUID(KEY_ID),
                tag.getString(KEY_NAME),
                ResourceKey.create(Registries.DIMENSION, dimensionId),
                tag.getLong(KEY_CELL));
        record.setDefinition(LevelDefinition.load(tag.getCompound(KEY_DEFINITION)));
        record.setState(parseState(tag.getString(KEY_STATE)));
        if (tag.contains(KEY_GATE_MAX_HP)) {
            record.setGateMaxHp(tag.getInt(KEY_GATE_MAX_HP));
        }
        if (tag.contains(KEY_GATE_HP)) {
            record.setGateHp(tag.getInt(KEY_GATE_HP));
        }
        if (tag.contains(KEY_REMAINING)) {
            record.setRemaining(tag.getInt(KEY_REMAINING));
        }
        if (tag.contains(KEY_PENDING)) {
            record.setPending(tag.getInt(KEY_PENDING));
        }
        if (tag.contains(KEY_INTERVAL)) {
            record.setInterval(tag.getInt(KEY_INTERVAL));
        }
        ListTag participantTags = tag.getList(KEY_PARTICIPANTS, Tag.TAG_INT_ARRAY);
        for (int i = 0; i < participantTags.size(); i++) {
            UUID participant = readUuid(participantTags.get(i));
            if (participant != null) {
                record.participants.add(participant);
            }
        }
        record.setPauseCause(PauseCause.parse(tag.getString(KEY_PAUSE_CAUSE)));
        record.setLevelTicks(tag.getInt(KEY_LEVEL_TICKS));
        if (tag.get(KEY_RUN_GATE) instanceof IntArrayTag gateTag) {
            int[] values = gateTag.getAsIntArray();
            if (values.length == 3) {
                record.setRunGate(new BlockPos(values[0], values[1], values[2]));
            }
        }
        // 缺键 / 内容坏掉 ⇒ 无盒子（BuildBox.parse 自己兜住，不把一条可选字段的损坏升级成整条记录读不出来）
        record.setBuildBox(BuildBox.parse(tag.get(KEY_BUILD_BOX)));
        // 缺键 ⇒ 没有在途任务（保守方向是"不重排清理"：重排会动方块，而这一格本来就是干净的）
        record.setStructureDirty(tag.getBoolean(KEY_STRUCTURE_DIRTY));
        // 覆盖项必须先读：decks 还原时要按生效槽位数补齐每个卡组的槽位
        record.setDeckSizeOverride(tag.contains(KEY_DECK_SIZE) ? tag.getInt(KEY_DECK_SIZE) : -1);
        record.setDeckSharing(tag.getBoolean(KEY_DECK_SHARING));
        record.setMaxConcurrentOverride(tag.contains(KEY_MAX_CONCURRENT) ? tag.getInt(KEY_MAX_CONCURRENT) : -1);
        record.setDpShared(tag.contains(KEY_DP_SHARED) ? tag.getDouble(KEY_DP_SHARED) : 0.0);
        record.setDpPerPlayerMode(tag.getBoolean(KEY_DP_PER_PLAYER_MODE));
        record.setDpAccruedTicks(tag.contains(KEY_DP_ACCRUED_TICKS) ? tag.getLong(KEY_DP_ACCRUED_TICKS) : 0L);
        ListTag dpTags = tag.getList(KEY_DP_PER_PLAYER, Tag.TAG_COMPOUND);
        for (int i = 0; i < dpTags.size(); i++) {
            CompoundTag dpTag = dpTags.getCompound(i);
            UUID owner = readUuid(dpTag.get(KEY_OWNER));
            if (owner != null) {
                record.setDpBalance(owner, dpTag.getDouble(KEY_DP_BALANCE));
            }
        }
        // 缺键 → 空（旧存档 / 本局还没触发过任何波次）；负数与重复在 markWaveFired 里被吃掉
        ListTag firedTags = tag.getList(KEY_FIRED_WAVES, Tag.TAG_INT);
        for (int i = 0; i < firedTags.size(); i++) {
            record.markWaveFired(firedTags.getInt(i));
        }
        // 缺键 → 空表（旧存档 / 还没观察过任何槽位）；坏项（UUID 不完整）单独丢弃，
        // 不把一条可选追踪数据的损坏升级成整条记录读不出来
        ListTag posTags = tag.getList(KEY_SLOT_POSITIONS, Tag.TAG_COMPOUND);
        for (int i = 0; i < posTags.size(); i++) {
            CompoundTag posTag = posTags.getCompound(i);
            UUID tracked = readUuid(posTag.get(KEY_ENTITY));
            if (tracked != null) {
                record.setSlotPosition(tracked, new BlockPos(
                        posTag.getInt(KEY_POS_X), posTag.getInt(KEY_POS_Y), posTag.getInt(KEY_POS_Z)));
            }
        }
        // 缺键 → 0（旧存档还没开过局；0 与任何实体代际都不会相等时由调用方决定怎么补）
        record.setRunGeneration(tag.contains(KEY_RUN_GENERATION) ? tag.getLong(KEY_RUN_GENERATION) : 0L);
        // 卡组要先于 roster 还原：roster 载入时要检查"该 UUID 是否已被 ON_FIELD 槽位拥有"（INV-5）
        record.readDecks(tag);
        if (!record.readRoster(tag)) {
            return null;
        }
        record.readSkillStates(tag);
        return record;
    }

    /**
     * 读 roster（schema 11 的必填段）。**任何坏项都让整条记录作废**，绝不截断：
     * 截掉一个敌人不会让它从 remaining 里消失，反而会破坏 INV-1、让这一局永远判不了胜。
     *
     * @return false = 记录必须进 unparsed（由 {@link #load} 返回 null）
     */
    private boolean readRoster(CompoundTag tag) {
        Tag raw = tag.get(KEY_ROSTER);
        if (!(raw instanceof ListTag rosterTags)) {
            return false;
        }
        if (rosterTags.size() > MAX_ROSTER_ENTRIES) {
            return false;
        }
        for (int i = 0; i < rosterTags.size(); i++) {
            CompoundTag refTag = rosterTags.getCompound(i);
            UUID uuid = readUuid(refTag.get(KEY_ROSTER_UUID));
            LevelEntityRef.Kind kind = LevelEntityRef.Kind.parse(refTag.getString(KEY_ROSTER_KIND));
            String defId = refTag.getString(KEY_ROSTER_DEF_ID);
            if (uuid == null || kind == null || defId.isBlank()
                    || !refTag.contains(KEY_ROSTER_GENERATION, Tag.TAG_LONG)) {
                return false;
            }
            long generation = refTag.getLong(KEY_ROSTER_GENERATION);
            BlockPos pos = null;
            if (refTag.contains(KEY_ROSTER_POS)) {
                if (!(refTag.get(KEY_ROSTER_POS) instanceof IntArrayTag posTag)) {
                    return false;
                }
                int[] values = posTag.getAsIntArray();
                if (values.length != 3) {
                    return false;
                }
                pos = new BlockPos(values[0], values[1], values[2]);
            }
            // registerEntity 统一校验：代际等于本局、UUID 不重复、不被 ON_FIELD 槽位拥有、未超上限
            if (!registerEntity(new LevelEntityRef(uuid, kind, defId, generation, pos))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 读技能状态（schema 12）。坏条目/未知字段直接丢弃，不让一条技能数据把整关作废。
     * 未知 skillId 的解析留给 SkillRuntime（需要 SkillRegistry）。
     */
    private void readSkillStates(CompoundTag tag) {
        ListTag tags = tag.getList(KEY_SKILL_STATES, Tag.TAG_COMPOUND);
        Set<UUID> seen = new LinkedHashSet<>();
        for (int i = 0; i < tags.size(); i++) {
            CompoundTag skillTag = tags.getCompound(i);
            UUID entityId = readUuid(skillTag.get(KEY_ROSTER_UUID));
            String skillId = skillTag.getString(KEY_SKILL_ID);
            if (entityId == null || skillId.isBlank()
                    || !skillTag.contains(KEY_SKILL_ACTIVE_UNTIL, Tag.TAG_LONG)
                    || !skillTag.contains(KEY_SKILL_COOLDOWN_UNTIL, Tag.TAG_LONG)) {
                continue;
            }
            long activeUntil = Math.max(0L, skillTag.getLong(KEY_SKILL_ACTIVE_UNTIL));
            long cooldownUntil = Math.max(0L, skillTag.getLong(KEY_SKILL_COOLDOWN_UNTIL));
            if (activeUntil > 0L && cooldownUntil > 0L) {
                continue;
            }
            if (!seen.add(entityId)) {
                continue;
            }
            try {
                LevelSkillState state = new LevelSkillState(entityId, skillId, activeUntil, cooldownUntil);
                if (!setSkillState(state)) {
                    continue;
                }
            } catch (IllegalArgumentException ignored) {
                // 坏条目丢弃；技能不是关卡结构，不升级成整条 unparsed
            }
        }
    }

    private static IntArrayTag uuidTag(UUID id) {
        long msb = id.getMostSignificantBits();
        long lsb = id.getLeastSignificantBits();
        return new IntArrayTag(new int[]{
                (int) (msb >> 32), (int) msb,
                (int) (lsb >> 32), (int) lsb});
    }

    /** 卡组内容：{uuid, list, skills}；空槽/未选技能写成空串，槽位索引就是列表下标。 */
    private static CompoundTag writeDeck(UUID owner, Deck deck) {
        CompoundTag tag = new CompoundTag();
        tag.put(KEY_OWNER, uuidTag(owner));
        ListTag ids = new ListTag();
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            ids.add(StringTag.valueOf(deck.defIdAt(slot)));
        }
        tag.put(KEY_DEF_IDS, ids);
        ListTag skills = new ListTag();
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            skills.add(StringTag.valueOf(deck.skillIdAt(slot)));
        }
        tag.put(KEY_DECK_SKILLS, skills);
        return tag;
    }

    /** 槽位状态：{uuid, slots: ListTag of {state, entity?, cooldown}}；entity 只在 ON_FIELD 时写。 */
    private static CompoundTag writeSlots(UUID owner, Deck deck) {
        CompoundTag tag = new CompoundTag();
        tag.put(KEY_OWNER, uuidTag(owner));
        ListTag states = new ListTag();
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            SlotState state = deck.slotState(slot);
            CompoundTag stateTag = new CompoundTag();
            stateTag.putString(KEY_SLOT_STATE, state.kind().name());
            if (state.entityId() != null) {
                stateTag.put(KEY_ENTITY, uuidTag(state.entityId()));
            }
            stateTag.putInt(KEY_COOLDOWN, state.remainingTicks());
            states.add(stateTag);
        }
        tag.put(KEY_SLOT_STATES, states);
        return tag;
    }

    /** 把 decks / slots 两张表按玩家 UUID 合并回 {@link Deck}；任一侧缺条目都按空槽 / READY 补齐。 */
    private void readDecks(CompoundTag tag) {
        Map<UUID, List<String>> defIdsByOwner = new HashMap<>();
        ListTag deckTags = tag.getList(KEY_DECKS, Tag.TAG_COMPOUND);
        for (int i = 0; i < deckTags.size(); i++) {
            CompoundTag deckTag = deckTags.getCompound(i);
            UUID owner = readUuid(deckTag.get(KEY_OWNER));
            if (owner == null) {
                continue;
            }
            ListTag idTags = deckTag.getList(KEY_DEF_IDS, Tag.TAG_STRING);
            List<String> ids = new ArrayList<>(idTags.size());
            for (int slot = 0; slot < idTags.size(); slot++) {
                ids.add(idTags.getString(slot));
            }
            defIdsByOwner.put(owner, ids);
        }
        Map<UUID, List<String>> skillsByOwner = new HashMap<>();
        for (int i = 0; i < deckTags.size(); i++) {
            CompoundTag deckTag = deckTags.getCompound(i);
            UUID owner = readUuid(deckTag.get(KEY_OWNER));
            if (owner == null) {
                continue;
            }
            ListTag skillTags = deckTag.getList(KEY_DECK_SKILLS, Tag.TAG_STRING);
            List<String> skills = new ArrayList<>(skillTags.size());
            for (int slot = 0; slot < skillTags.size(); slot++) {
                skills.add(skillTags.getString(slot));
            }
            skillsByOwner.put(owner, skills);
        }
        Map<UUID, List<SlotState>> slotsByOwner = new HashMap<>();
        ListTag slotGroups = tag.getList(KEY_SLOTS, Tag.TAG_COMPOUND);
        for (int i = 0; i < slotGroups.size(); i++) {
            CompoundTag group = slotGroups.getCompound(i);
            UUID owner = readUuid(group.get(KEY_OWNER));
            if (owner == null) {
                continue;
            }
            ListTag stateTags = group.getList(KEY_SLOT_STATES, Tag.TAG_COMPOUND);
            List<SlotState> states = new ArrayList<>(stateTags.size());
            for (int slot = 0; slot < stateTags.size(); slot++) {
                states.add(parseSlotState(stateTags.getCompound(slot)));
            }
            slotsByOwner.put(owner, states);
        }
        Set<UUID> owners = new LinkedHashSet<>(defIdsByOwner.keySet());
        owners.addAll(slotsByOwner.keySet());
        int slotCount = deckSlots();
        for (UUID owner : owners) {
            decks.put(owner, new Deck(slotCount,
                    defIdsByOwner.getOrDefault(owner, List.of()),
                    slotsByOwner.getOrDefault(owner, List.of()),
                    skillsByOwner.getOrDefault(owner, List.of())));
        }
    }

    /** 坏档按就绪处理：缺实体 UUID 的 ON_FIELD 若照原样保留，这个槽位就永久卡在"在场"了。 */
    private static SlotState parseSlotState(CompoundTag tag) {
        String kind = tag.getString(KEY_SLOT_STATE);
        if (SlotState.Kind.ON_FIELD.name().equals(kind)) {
            UUID entityId = readUuid(tag.get(KEY_ENTITY));
            return entityId == null ? SlotState.ready() : SlotState.onField(entityId);
        }
        if (SlotState.Kind.COOLDOWN.name().equals(kind)) {
            return SlotState.cooldown(tag.getInt(KEY_COOLDOWN));
        }
        return SlotState.ready();
    }

    @Nullable
    private static UUID readUuid(Tag tag) {
        if (!(tag instanceof IntArrayTag array)) {
            return null;
        }
        int[] values = array.getAsIntArray();
        if (values.length != 4) {
            return null;
        }
        long msb = ((long) values[0] << 32) | (values[1] & 0xFFFFFFFFL);
        long lsb = ((long) values[2] << 32) | (values[3] & 0xFFFFFFFFL);
        return new UUID(msb, lsb);
    }

    private static LevelState parseState(String name) {
        for (LevelState state : LevelState.values()) {
            if (state.name().equals(name)) {
                return state;
            }
        }
        return LevelState.IDLE;
    }
}
