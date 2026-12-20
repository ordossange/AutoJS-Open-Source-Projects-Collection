package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.neoforged.neoforge.common.IOUtilities;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.CellAllocator;
import org.lingZero.battle.CellState;
import org.lingZero.battle.GridSpec;
import org.lingZero.battle.LevelCellSync;
import org.lingZero.battle.LevelDefinition;
import org.lingZero.battle.LevelLoadRules;
import org.lingZero.battle.LevelNames;
import org.lingZero.battle.LevelInvariants;
import org.lingZero.battle.LevelRecord;
import org.lingZero.battle.LevelState;

/**
 * 关卡注册表：**关卡数据的唯一权威**（overworld 的 SavedData，与维度/区块/玩家生命周期解耦）。
 *
 * <p>为什么不放在方块或维度数据里：会话 tick、快照广播、命令、玩家上线恢复都必须能在**不加载区块**的前提下
 * 读到关卡数据；而 BlockEntity 的数据只有区块加载时可读。
 *
 * <p>持久化内容 = `cellSize` + `layoutVersion` + 每条 {@link LevelRecord} + **解析失败的原始记录**（原样回写，绝不丢）。
 * 格占用不重复存：它由 `LevelRecord.cell()` + `LevelState`（经 `CellState.forLevelState`）推导，加载走
 * {@link CellAllocator#restore}（**禁止 replay `reserve`**：那会按顺序重新分配，让关卡整体错位）。
 *
 * <p>失败模式（决策 6：状态优先、拒绝加载、打日志、禁止静默重映射）：
 * <ul>
 *   <li>布局不一致（文件里的 `cellSize` 与代码常量不同，或 `layoutVersion` 不同）→ **只读拒绝模式**：
 *       不加载、不创建、不修改，`save` 原样回写文件；`ensureForDimension` 返回 `null`，`/ap` 命令会明确报错；</li>
 *   <li>单条记录解析失败/重复（同 UUID、同维度）→ 原文进 `unparsed`、ERROR 日志、随文件回写，**不丢关卡**；</li>
 *   <li>格越界（配置调小）/ 同格冲突 → 该记录 `cell = NO_CELL` + WARN，定义保留，下次分配重新占格；</li>
 *   <li>名字重复 → {@link LevelNames#unique} 改名 + WARN。</li>
 * </ul>
 */
public final class LevelRegistry extends SavedData {
    public static final String FILE_ID = "annihilation_protocol_levels";
    private static final String KEY_CELL_SIZE = "cellSize";
    private static final String KEY_LAYOUT_VERSION = "layoutVersion";
    private static final String KEY_LEVELS = "levels";
    private static final String KEY_UNPARSED = "unparsed";

    private final GridSpec spec;
    private final CellAllocator cells;
    private final Map<UUID, LevelRecord> levels = new LinkedHashMap<>();
    private final Map<ResourceKey<Level>, UUID> byDimension = new HashMap<>();
    /** 解析失败/重复而未能进入 `levels` 的原始记录：**原样回写**，避免内存态覆盖磁盘。 */
    private final List<CompoundTag> unparsed = new ArrayList<>();
    /** 非 null = 布局不一致导致的只读拒绝模式；`save` 原样回写它。 */
    @Nullable
    private CompoundTag rejectedRaw;
    /**
     * 本注册表所在的存档数据容器（{@link #of} 里捕获）。
     *
     * <p>只为了 {@link #flush()}：包围盒必须在**任何方块写入之前**真正落盘，而 `setDirty()`
     * 只保证"下一次存档会带上"，强杀/崩溃时那段时间里的盒子就没了 —— 那正是铁律要防的窗口。
     */
    @Nullable
    private DimensionDataStorage storage;
    private boolean rejectLogged;

    public LevelRegistry() {
        this.spec = LevelGrids.configured();
        this.cells = new CellAllocator(spec);
    }

    /** 取 overworld 上的注册表实例（首次访问时加载并规范化）。 */
    public static LevelRegistry of(MinecraftServer server) {
        ServerLevel overworld = server.overworld();
        if (overworld == null) {
            throw new IllegalStateException("overworld 尚未加载，无法访问关卡注册表");
        }
        DimensionDataStorage storage = overworld.getDataStorage();
        LevelRegistry registry = storage.computeIfAbsent(
                new SavedData.Factory<>(LevelRegistry::new, LevelRegistry::load), FILE_ID);
        registry.storage = storage;
        return registry;
    }

    /**
     * 立刻把脏数据写盘，**并等 IO 线程真的写完**。
     *
     * <p>**唯一的调用理由**是"包围盒与在途标记必须在方块写入之前落盘"这条铁律。`markDirty()` 只是标记，
     * 真正的写盘可能发生在几十秒后的自动存档 —— 崩在那个窗口里，磁盘上没有盒子，清理就无从谈起。
     * 每次清理只调一次，代价可接受；**不要**在逐 tick 的路径上调它。
     *
     * <p><b>{@link IOUtilities#waitUntilIOWorkerComplete()} 是铁律的一部分，不许为了性能删掉。</b>
     * 原版 {@code SavedData#save(File, Provider)} 的实际顺序是（javap 实测）：
     * {@code IOUtilities.withIOWorker(写盘 Runnable)} → {@code setDirty(false)} ——
     * **脏标记在排队那一刻就被清掉了，不是写完之后**。所以少了这条等待，`flush()` 返回时磁盘上可能还是
     * 旧内容，而脏标记已经清掉，后续自动存档也不会补写这一份：调用方以为"已经落盘了"，实际上没有，
     * 而下一秒它就开始改方块。等队列排空是这条铁律可执行的前提。
     */
    public void flush() {
        // 落盘前的最后一道权威检查：flush 只发生在 start/pause/reset/清理等一次性路径，
        // 此时记录必须自洽。发现问题只 ERROR 记录，不在这里猜着修，也不阻断落盘。
        List<String> issues = invariantIssues();
        if (!issues.isEmpty()) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 落盘时不变量检查失败（{} 条）：{}", issues.size(), issues);
        }
        setDirty();
        if (storage != null) {
            storage.save();
            // 见方法注释：setDirty(false) 发生在排队时，不同步等一次，这里的"已落盘"就是假的
            IOUtilities.waitUntilIOWorkerComplete();
        }
    }

    /** 全部关卡记录的不变量检查结果（只读；每条带关卡名前缀，便于定位）。 */
    public List<String> invariantIssues() {
        return invariantIssues(null);
    }

    /** 同 {@link #invariantIssues()}，但跳过指定关卡（会话已单独检查它，避免重复）。 */
    public List<String> invariantIssues(@Nullable UUID excludeLevelId) {
        List<String> issues = new ArrayList<>();
        for (LevelRecord record : levels.values()) {
            if (record.id().equals(excludeLevelId)) {
                continue;
            }
            for (String issue : LevelInvariants.check(record)) {
                issues.add(record.name() + ": " + issue);
            }
        }
        return issues;
    }

    /** 解析失败/重复而进入 `unparsed` 的记录条数（原文会原样回写，但没有可用的 LevelRecord）。 */
    public int unparsedCount() {
        return unparsed.size();
    }

    /**
     * 未解析记录的只读摘要：尽量从原始 NBT 里取名字与 schema，取不到就给占位。
     * 只用于诊断；原始 CompoundTag 不会被修改。
     */
    public List<String> unparsedSummaries() {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < unparsed.size(); i++) {
            out.add(LevelRecord.summarizeUnparsed(i, unparsed.get(i)));
        }
        return out;
    }

    public GridSpec spec() {
        return spec;
    }

    /** 布局不一致 → 只读拒绝模式：调用方必须停止一切变更（`ensureForDimension` 会返回 null）。 */
    public boolean rejected() {
        return rejectedRaw != null;
    }

    public int usedCells() {
        return cells.usedCells();
    }

    /**
     * 给定关卡 id 是否是**同维度**的另一条有效记录。
     *
     * <p>用于多关卡同维度前的实体隔离：本会话只应处理自己的实体；同维度其他关卡的实体
     * 既不能接管，也不能在 start/reset 的清理里被删掉。当前一维度一关卡的布局下这个判断
     * 恒为 false，行为与旧版一致；预先收紧是为了避免将来接多关卡时先丢实体。
     */
    public boolean hasRecordInDimension(@Nullable UUID levelId, ResourceKey<Level> dimension) {
        if (levelId == null || dimension == null) {
            return false;
        }
        LevelRecord record = levels.get(levelId);
        return record != null && dimension.equals(record.dimension());
    }

    public Collection<LevelRecord> all() {
        return levels.values();
    }

    @Nullable
    public LevelRecord byDimension(ResourceKey<Level> dimension) {
        UUID id = byDimension.get(dimension);
        return id == null ? null : levels.get(id);
    }

    /** 按命令用的名字查关卡（忽略大小写）。`@implNote` 决策 3 的命令面入口，Step B 使用。 */
    @Nullable
    public LevelRecord byName(String name) {
        for (LevelRecord record : levels.values()) {
            if (record.name().equalsIgnoreCase(name)) {
                return record;
            }
        }
        return null;
    }

    /**
     * 取该维度当前那条关卡记录（Step A 仍是"一维度一关卡"）；没有就建一条。
     *
     * @return 关卡记录；**只读拒绝模式下返回 `null`**（调用方必须停止后续操作）
     */
    @Nullable
    public LevelRecord ensureForDimension(ServerLevel level) {
        if (rejected()) {
            if (!rejectLogged) {
                rejectLogged = true;
                AnnihilationProtocolMod.LOGGER.error(
                        "[AP] 注册表处于只读拒绝模式（布局与文件不一致）：不创建、不修改任何关卡。请回滚配置或实现迁移。");
            }
            return null;
        }
        LevelRecord existing = byDimension(level.dimension());
        if (existing != null) {
            return existing;
        }
        String name = LevelNames.unique(defaultName(level.dimension()), loadedNames());
        LevelRecord record = new LevelRecord(UUID.randomUUID(), name, level.dimension(), CellAllocator.NO_CELL);
        record.initializeGate(Config.gateMaxHp);
        // 初始 DP 同理从 Config 取：battle 不依赖 Config，缺省值只能由调用方注入（DP 的回复/扣费在第 2 步接线）
        record.initializeDp(false, Config.dpInitial);
        allocate(record);
        levels.put(record.id(), record);
        byDimension.put(record.dimension(), record.id());
        AnnihilationProtocolMod.LOGGER.info("[AP] 创建关卡 {}：维度 {}，格 {}", name,
                level.dimension().location(), record.cell());
        setDirty();
        return record;
    }

    /**
     * 为该记录占一个格子（幂等）。**以分配器为准**：`record.cell()` 只是它的投影，
     * 迁移后不能拿旧字段当"仍占格"的依据（审查 P0-A）。
     */
    public boolean allocate(LevelRecord record) {
        if (cells.isAssigned(record.id())) {
            record.setCell(cells.cellOf(record.id()));
            return true;
        }
        record.setCell(CellAllocator.NO_CELL);
        CellAllocator.ReserveResult result = cells.reserve(record.id());
        if (!result.ok()) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 无法为关卡 {} 分配格子（{}），稍后会重试", record.name(), result.outcome());
            return false;
        }
        record.setCell(result.cell());
        setDirty();
        return true;
    }

    /**
     * 关卡状态的**唯一变更入口**：改记录 + 同步推进分配器 + 标脏。
     *
     * <p>分配器里的格子状态与记录的派生状态（`CellState.forLevelState`）必须始终一致，
     * 否则 Step B 的清理器门禁会被绕过（审查 P0-3 / P1-6）。
     */
    public void applyState(LevelRecord record, LevelState next) {
        record.transitionTo(next);
        resync(record);
    }

    /**
     * 幂等地把分配器同步到记录**当前**状态（补格 / 就位纠偏）。
     *
     * <p>与状态是否变化无关——"记录没变但分配器缺条目"（清理器释放过、或创建时格阵满）也必须被修好，
     * 所以这里**不做短路**（`LevelCellSync.sync` 本身幂等且零副作用）。
     *
     * @return 同步后分配器与记录是否一致
     */
    public boolean resync(LevelRecord record) {
        boolean ok = LevelCellSync.sync(cells, record, record.cellState());
        if (!ok) {
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡 {} 的格同步失败（目标状态 {}）：格阵已满或原格被占，记录保持未占格，稍后会重试",
                    record.name(), record.cellState());
        }
        setDirty();
        return ok;
    }

    /**
     * 会话建立时（含维度卸载→重载）重新归一化：状态迁移必须走 {@link #applyState}（它同时推进分配器），
     * 计数与快照字段则**只**走 {@link LevelLoadRules#normalize} 单一入口（评审 P1-1）。
     *
     * <p>这里绝不能把 {@code PAUSED} 的计数清零：暂停是可跨关服保留的状态，维度重载后必须原样还在。
     */
    public void normalizeForNewSession(LevelRecord record) {
        LevelState before = record.state();
        if (LevelLoadRules.normalize(record, Config.gateMaxHp, Config.spawnIntervalTicks)) {
            setDirty();
        }
        // 状态迁移由 normalize 决定；这里只负责让分配器跟上（applyState 的 resync 是幂等的）。
        // 没有状态变化且已有格时什么都不做，避免每次会话建立都标脏（评审 P2-3）。
        if (record.state() != before || !cells.isAssigned(record.id())) {
            applyState(record, record.state());
        }
    }

    public void markDirty() {
        setDirty();
    }

    /** 该记录当前在分配器里的格子状态；没有占用返回 `null`（注意不是 FREE：越界/陈旧 UUID 也落到这里）。 */
    @Nullable
    public CellState allocatedCellState(LevelRecord record) {
        return cells.stateOf(record.id()).orElse(null);
    }

    /**
     * **清理完成：finishCleaning 的唯一生产调用点**（正常路径，指纹校验确实跑过）。
     *
     * <p>只有清理任务把盒子清干净、且**指纹校验全部通过**之后才允许走到这里；参数之外没有任何
     * 旁路能把一个格子从 CLEANING 变回 FREE（{@code LevelCellSync} 明确拒绝 CLEANING → RESERVED/ACTIVE）。
     * 这就是"已释放但没清干净"不再可能发生的原因。
     *
     * <p>等价于 {@code completeCleaning(record, "指纹校验通过")}，日志措辞因此与旧版逐字一致。
     *
     * @return 是否真的释放了一个处于 CLEANING 的格子（不在 CLEANING 时返回 false 且零副作用）
     */
    public boolean completeCleaning(LevelRecord record) {
        return completeCleaning(record, "指纹校验通过");
    }

    /**
     * 带原因版本的 {@link #completeCleaning(LevelRecord)}：**释放逻辑完全同一段**，只有日志措辞不同。
     *
     * <p>为什么要这个重载：{@code BattleSession#releaseStaleCleaningCell} 释放"僵尸 CLEANING 占格"
     * 时**没有跑过任何指纹校验**（那一刻连方块都不碰）。沿用「指纹校验通过」就是在日志里写一件没发生过的
     * 事 —— 与"回显成功但结果不对"是同一类债，只是记在日志里。措辞必须是调用方真的做过的事。
     *
     * @param why 释放原因，直接进 INFO 日志；**不得**在这里声称没发生过的校验
     * @return 是否真的释放了一个处于 CLEANING 的格子（不在 CLEANING 时返回 false 且零副作用）
     */
    public boolean completeCleaning(LevelRecord record, String why) {
        if (cells.stateOf(record.id()).orElse(null) != CellState.CLEANING) {
            return false;
        }
        if (!cells.finishCleaning(record.id())) {
            return false;
        }
        long releasedCell = record.cell();
        // 释放成功必须**同时清掉记录里的格键**：格占用本身不落盘，重启载入时是按 `record.cell()` +
        // `record.cellState()` 走 {@link CellAllocator#restore} 重建出来的，而结束态（VICTORY / DEFEAT）
        // 的 cellState 恒为 CLEANING。留着旧格键 = 重启后这一关又变回"清理还没做完"，
        // 而 {@code BattleSession#isBlockedByCleanup} 认的就是它：/ap start 与 /ap reset 双双被拒，
        // 这一关永久卡死。格键必须与调用方那一笔（structureDirty=false + buildBox 收尾）同一次 flush 落盘。
        record.setCell(CellAllocator.NO_CELL);
        AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 清理完成（{}），格子 {} 已释放", record.name(), why, releasedCell);
        setDirty();
        return true;
    }

    /**
     * **异常路径**：强制释放一个格子（记录丢失 / 没有 buildBox 因而无法确定要清哪里 / 手动救场）。
     *
     * <p>它绕过清理门禁，所以**必须留言**：调用方不需要再打日志，这里已经把"可能留有残骸"写进 WARN。
     * 正常路径**不要**用它 —— 正常路径是 {@link #completeCleaning}。
     *
     * @return 是否确实释放了一个格子
     */
    public boolean forceReleaseCell(LevelRecord record, String reason) {
        long releasedCell = record.cell();
        boolean released = cells.forceRelease(record.id());
        if (released) {
            // 与 {@link #completeCleaning} 同一条：释放成功就必须清掉记录里的格键。
            // 否则重启载入时按旧格键 + 结束态（CLEANING）restore 回来，这一关又变成"清理没做完"而被门禁挡住。
            record.setCell(CellAllocator.NO_CELL);
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 的格子 {} 被强制释放（原因：{}）：这一格不再进入清理流程，世界里可能留有上一关的残骸",
                    record.name(), releasedCell, reason);
            setDirty();
        }
        return released;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        if (rejectedRaw != null) {
            // 只读拒绝模式：原样回写，绝不覆盖尚未迁移的旧数据
            tag.merge(rejectedRaw.copy());
            return tag;
        }
        tag.putInt(KEY_CELL_SIZE, spec.cellSize());
        tag.putInt(KEY_LAYOUT_VERSION, GridSpec.LAYOUT_VERSION);
        ListTag list = new ListTag();
        for (LevelRecord record : levels.values()) {
            list.add(record.save());
        }
        tag.put(KEY_LEVELS, list);
        ListTag unparsedTag = new ListTag();
        for (CompoundTag raw : unparsed) {
            unparsedTag.add(raw.copy());
        }
        tag.put(KEY_UNPARSED, unparsedTag);
        return tag;
    }

    public static LevelRegistry load(CompoundTag tag, HolderLookup.Provider registries) {
        LevelRegistry registry = new LevelRegistry();
        int storedCellSize = tag.getInt(KEY_CELL_SIZE);
        int storedLayoutVersion = tag.getInt(KEY_LAYOUT_VERSION);
        boolean layoutMismatch = (tag.contains(KEY_CELL_SIZE) && storedCellSize != GridSpec.CELL_SIZE)
                || storedLayoutVersion != GridSpec.LAYOUT_VERSION;
        if (layoutMismatch) {
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡注册表布局不一致（文件 cellSize={} layoutVersion={} / 当前 cellSize={} layoutVersion={}）："
                            + "拒绝加载全部关卡并保持文件原样。请回滚配置；若确实要改单格大小，必须实现迁移。",
                    storedCellSize, storedLayoutVersion, GridSpec.CELL_SIZE, GridSpec.LAYOUT_VERSION);
            registry.rejectedRaw = tag.copy();
            return registry;
        }

        ListTag list = tag.getList(KEY_LEVELS, Tag.TAG_COMPOUND);
        int dropped = 0;
        boolean changed = false;
        for (int i = 0; i < list.size(); i++) {
            CompoundTag raw = list.getCompound(i);
            LevelRecord record = null;
            try {
                record = LevelRecord.load(raw);
                if (record == null) {
                    dropped++;
                    registry.unparsed.add(raw.copy());
                    AnnihilationProtocolMod.LOGGER.error(raw.contains(LevelRecord.KEY_SCHEMA)
                            ? "[AP] 关卡记录 #{} 结构版本不受支持，已原样保留"
                            : "[AP] 关卡记录 #{} 缺少 schema 键（来自更早的版本？），已原样保留", i);
                    changed = true;
                    continue;
                }
                // 归一化必须**先于**格占用还原：否则 RUNNING 会以 ACTIVE 落进分配器（审查 P0-3）
                if (LevelLoadRules.normalize(record, Config.gateMaxHp, Config.spawnIntervalTicks)) {
                    changed = true;
                }
                // register 也纳入 try：它是"整份文件被空注册表覆盖"的最后一条路径（审查 P1）
                long cellBefore = record.cell();
                if (!registry.register(record)) {
                    dropped++;
                    registry.unparsed.add(raw.copy());
                    changed = true;
                } else if (record.cell() != cellBefore) {
                    // 载入期清空格键（restore 失败）也要落盘，否则文件会一直保留不可用的旧键
                    changed = true;
                }
            } catch (RuntimeException ex) {
                dropped++;
                registry.unparsed.add(raw.copy());
                changed = true;
                AnnihilationProtocolMod.LOGGER.error("[AP] 关卡记录 #{} 解析/注册异常，已原样保留：{}", i, ex.toString());
            }
        }
        ListTag unparsedTag = tag.getList(KEY_UNPARSED, Tag.TAG_COMPOUND);
        for (int i = 0; i < unparsedTag.size(); i++) {
            registry.unparsed.add(unparsedTag.getCompound(i).copy());
        }
        // 注意：只有当"本轮新收进 unparsed"时才需要重写文件；从 unparsed 键读回的旧记录本来就在盘上
        if (!registry.unparsed.isEmpty() && tag.getList(KEY_UNPARSED, Tag.TAG_COMPOUND).size() != registry.unparsed.size()) {
            changed = true;
        }
        // 只在真的变了（有归一化/丢弃/原样保留）才写回：健康启动不重写文件
        if (changed) {
            registry.setDirty();
        }
        AnnihilationProtocolMod.LOGGER.info(
                "[AP] 关卡注册表已加载：{} 条记录（跳过 {}，原样保留 {}），格阵 {}x{}（有效容量 {}，已用 {}）",
                registry.levels.size(), dropped, registry.unparsed.size(),
                registry.spec.gridX(), registry.spec.gridZ(), registry.spec.capacity(), registry.cells.usedCells());
        return registry;
    }

    /**
     * 把一条记录纳入注册表：重复检测 → 归一化 → 还原格占用。
     *
     * <p>顺序很关键：**先归一化、再 restore**，否则 RUNNING 的记录会以 ACTIVE 落进分配器（审查 P0-3）。
     *
     * @return 是否成功纳入；false 表示该记录应原样保留（重复 UUID / 重复维度）
     */
    private boolean register(LevelRecord record) {
        if (levels.containsKey(record.id())) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 关卡记录 UUID 重复（{}，关卡 {}），已原样保留不加载",
                    record.id(), record.name());
            return false;
        }
        UUID otherForDimension = byDimension.get(record.dimension());
        if (otherForDimension != null) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 维度 {} 已有关卡 {}，记录 {} 已原样保留不加载",
                    record.dimension().location(), levels.get(otherForDimension).name(), record.name());
            return false;
        }
        String unique = LevelNames.unique(record.name(), loadedNames());
        if (!unique.equals(record.name())) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 关卡名 {} 重复，已改名为 {}", record.name(), unique);
            record.setName(unique);
        }
        if (record.definition().regionTileCount() > LevelDefinition.MAX_REGION_TILES) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 关卡 {} 的可部署区有 {} 格，超过上限 {}（手改存档？）：相关命令会整区扫描，可能很慢",
                    record.name(), record.definition().regionTileCount(), LevelDefinition.MAX_REGION_TILES);
        }
        // 先登记再还原格占用：万一后续抛异常，也不会留下"分配器有条目但注册表不认"的孤儿占格
        levels.put(record.id(), record);
        byDimension.put(record.dimension(), record.id());
        if (record.cell() != CellAllocator.NO_CELL
                && !cells.restore(record.cell(), record.id(), record.cellState())) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 关卡 {} 的格子 {} 无法还原（越界或冲突），已清空待重新分配",
                    record.name(), record.cell());
            record.setCell(CellAllocator.NO_CELL);
        }
        return true;
    }

    private java.util.Set<String> loadedNames() {
        return levels.values().stream().map(LevelRecord::name).collect(Collectors.toSet());
    }

    /** 维度名派生：minecraft 命名空间用 path，其它命名空间带上前缀避免撞名。 */
    private static String defaultName(ResourceKey<Level> dimension) {
        var location = dimension.location();
        return location.getNamespace().equals("minecraft")
                ? location.getPath()
                : location.getNamespace() + "_" + location.getPath();
    }
}
