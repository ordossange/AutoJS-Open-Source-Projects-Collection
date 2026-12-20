package org.lingZero.battle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * 纯逻辑自测，由 /ap selftest 触发。
 * 这里的失败原因面向开发者诊断，故直接使用中文字面量（见 AGENTS.md 豁免说明）。
 */
public final class Selftest {
    private Selftest() {
    }

    public record Result(int passed, int failed, List<String> failures) {
    }

    public static Result run() {
        List<String> failures = new ArrayList<>();
        int passed = 0;

        if (!BattleRules.isDefeated(0)) {
            failures.add("蓝门 0 血应判失败");
        } else {
            passed++;
        }
        if (BattleRules.isDefeated(1)) {
            failures.add("蓝门 1 血不应判失败");
        } else {
            passed++;
        }
        if (!BattleRules.isVictorious(LevelState.RUNNING, 0, 0, 1)) {
            failures.add("RUNNING + 无剩余 + 无存活 + 蓝门存活 应判胜利");
        } else {
            passed++;
        }
        if (BattleRules.isVictorious(LevelState.IDLE, 0, 0, 1)) {
            failures.add("非 RUNNING 不应判胜利");
        } else {
            passed++;
        }
        if (BattleRules.isVictorious(LevelState.RUNNING, 0, 0, 0)) {
            failures.add("蓝门归零不应判胜利");
        } else {
            passed++;
        }
        if (BattleRules.isVictorious(LevelState.RUNNING, 1, 1, 3)) {
            failures.add("仍有未结算敌人时不应判胜利");
        } else {
            passed++;
        }
        if (BattleRules.applyGateDamage(3) != 2) {
            failures.add("蓝门扣血应为 3 -> 2");
        } else {
            passed++;
        }
        if (BattleRules.applyGateDamage(0) != 0) {
            failures.add("蓝门血量不应为负");
        } else {
            passed++;
        }
        if (LevelState.RUNNING.canStart()) {
            failures.add("RUNNING 状态不应允许再次 start");
        } else {
            passed++;
        }
        if (!LevelState.IDLE.canStart() || !LevelState.DEFEAT.canStart()) {
            failures.add("IDLE/DEFEAT 状态应允许 start");
        } else {
            passed++;
        }

        LevelDefinition definition = new LevelDefinition();
        definition.setSpawnPos(new BlockPos(0, 0, 0));
        definition.setGatePos(new BlockPos(10, 0, 0));
        definition.addPathPoint(new BlockPos(5, 0, 0));
        definition.addRegionTile(new BlockPos(2, 0, 0));

        if (definition.missingSetup().size() != 0) {
            failures.add("完整配置不应报缺失: " + definition.missingSetup());
        } else {
            passed++;
        }
        if (!definition.regionContains(new BlockPos(2, 0, 0))) {
            failures.add("可部署区内的格子应命中");
        } else {
            passed++;
        }
        if (definition.regionContains(new BlockPos(2, 0, 4))) {
            failures.add("可部署区外的格子不应命中");
        } else {
            passed++;
        }
        // 关键规则：路径格可以同时落在可部署区内——摆上标记方块就能站人挡怪
        definition.addRegionTile(new BlockPos(5, 0, 0));
        if (definition.regionContains(new BlockPos(5, 0, 0))) {
            passed++;
        } else {
            failures.add("路径格应能加入可部署区（阻挡玩法的前提）");
        }

        LevelDefinition empty = new LevelDefinition();
        if (empty.missingSetup().size() != 3) {
            failures.add("空配置应报 3 项缺失: " + empty.missingSetup());
        } else {
            passed++;
        }

        LevelDefinition roundTrip = LevelDefinition.load(definition.save());
        if (!roundTrip.path().equals(definition.path()) || !roundTrip.deployRegion().equals(definition.deployRegion())) {
            failures.add("配置存取往返不一致");
        } else {
            passed++;
        }

        passed += testConfigMutations(failures);
        passed += testCellAllocator(failures);
        passed += testCellAllocatorLifecycle(failures);
        passed += testLevelRecord(failures);
        passed += testLevelRunOps(failures);
        passed += testDpOps(failures);
        passed += testPauseCauseOps(failures);
        passed += testSlotPositionOps(failures);
        passed += testUnparsedSummary(failures);
        passed += testLevelRandomSequences(failures);
        passed += testPausedRosterNormalize(failures);
        passed += testPauseAndResume(failures);
        passed += testLevelCellSync(failures);
        passed += testBuildBox(failures);
        passed += testStructureDirty(failures);
        passed += testClearSettlesBuildBox(failures);
        passed += testSectionCursor(failures);
        passed += testStructureJob(failures);
        passed += testStructureVerifyRetry(failures);
        passed += testStructureJobFill(failures);
        passed += testFillSource(failures);
        passed += testSpawnQueue(failures);
        passed += testCombatRules(failures);
        passed += testAttackRange(failures);
        passed += testAttackPipeline(failures);
        passed += testChainRules(failures);
        passed += testAttackModifier(failures);
        passed += testAllBlocked(failures);
        passed += testSlotAndDeckRules(failures);
        passed += testLevelRecordDecks(failures);
        passed += testSlotPositionAndGeneration(failures);
        passed += testLevelRoster(failures);
        passed += testSkillPersistence(failures);
        passed += testSkillSpec(failures);
        passed += testSkillRules(failures);
        passed += testDeckSkillSelection(failures);
        passed += testSkillSelectionRules(failures);
        passed += testLevelInvariants(failures);
        passed += testSlotTrackingRules(failures);
        passed += testDeckSelectionAndEditGate(failures);
        passed += testDeckCooldownReport(failures);
        passed += testDeckCodec(failures);
        passed += testDpRules(failures);
        passed += testDpDisplay(failures);
        passed += testWaveRules(failures);
        passed += testWavePersistence(failures);
        passed += testWaveSpawnQueue(failures);
        passed += testWaveVictory(failures);
        passed += testLevelJson(failures);
        passed += testLevelLayout(failures);
        passed += testLevelStructure(failures);
        passed += testSpongeSchematic(failures);

        return new Result(passed, failures.size(), failures);
    }

    /** 网格分区（同维度多实例的地基）：编码/边界/三态解析/分配结果/还原入口，都必须覆盖。 */
    private static int testCellAllocator(List<String> failures) {
        int passed = 0;

        CellAllocator grid = new CellAllocator(256, 2, 2);
        if (grid.capacity() != 4L || grid.gridX() != 2 || grid.gridZ() != 2 || grid.cellSize() != 256) {
            failures.add("CellAllocator 基本参数应为 cellSize=256 / 2x2 / 容量 4");
        } else {
            passed++;
        }
        if (!grid.inBounds(1, 1) || grid.inBounds(2, 0) || grid.inBounds(-1, 0)) {
            failures.add("inBounds 应拒绝越界与负索引");
        } else {
            passed++;
        }
        // 编码要钉住绝对值：它是将来写进 SavedData 的 schema，换成任意双射都不会报错，只能钉常量
        if (grid.cellKey(0, 0) != 0L || grid.cellKey(1, 0) != (1L << 32) || grid.cellKey(0, 1) != 1L
                || grid.cellKey(1, 0) == grid.cellKey(0, 1)) {
            failures.add("格子键编码应为 (cx<<32)|cz");
        } else {
            passed++;
        }
        if (grid.cellKey(-1, -1) != CellAllocator.NO_CELL || grid.cellKey(2, 0) != CellAllocator.NO_CELL) {
            failures.add("越界格索引不应产生有效键（否则 (-1,-1) 会与 NO_CELL 哨兵相撞）");
        } else {
            passed++;
        }
        long cell11 = grid.cellKey(1, 1);
        if (grid.keyCellX(cell11) != 1 || grid.keyCellZ(cell11) != 1
                || grid.keyCellX(CellAllocator.NO_CELL) != Integer.MIN_VALUE) {
            failures.add("格子键应能解码回格索引");
        } else {
            passed++;
        }

        // 世界坐标 → 格子：floordiv（负坐标）、区块对齐、跨格边界、越界
        if (grid.cellX(-1) != -1 || grid.keyAt(-1, 0) != CellAllocator.NO_CELL) {
            failures.add("负世界坐标必须用 floordiv 且被越界拒绝（截断除法会误判为格子 0）");
        } else {
            passed++;
        }
        boolean sameChunk = true;
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                if (grid.keyAt(x, z) != grid.cellKey(0, 0)) {
                    sameChunk = false;
                }
            }
        }
        if (!sameChunk || grid.keyAt(255, 255) != grid.cellKey(0, 0) || grid.keyAt(256, 0) != grid.cellKey(1, 0)) {
            failures.add("格子边界应与区块对齐：同区块同格、(cellSize-1) 属前一格、cellSize 属后一格");
        } else {
            passed++;
        }
        if (grid.keyAt(new BlockPos(10, 0, 10)) != grid.cellKey(0, 0)) {
            failures.add("keyAt(BlockPos) 应与 keyAt(x,z) 一致");
        } else {
            passed++;
        }

        // 三态解析（A2）：越界 / 空闲 / 已占用 必须可区分，不能把越界报成空闲
        long outOfGrid = (999L << 32) | 999L;
        if (grid.resolve(10, 10).kind() != CellAllocator.SlotKind.FREE
                || grid.resolve(-1, 0).kind() != CellAllocator.SlotKind.OUT_OF_BOUNDS
                || grid.resolve(new BlockPos(-1, 0, 0)).kind() != CellAllocator.SlotKind.OUT_OF_BOUNDS
                || grid.resolveCell(CellAllocator.NO_CELL).kind() != CellAllocator.SlotKind.OUT_OF_BOUNDS
                || grid.resolveCell(outOfGrid).kind() != CellAllocator.SlotKind.OUT_OF_BOUNDS) {
            failures.add("resolve 必须区分越界与空闲");
        } else {
            passed++;
        }
        if (grid.stateOf(UUID.randomUUID()).isPresent() || grid.isAssigned(UUID.randomUUID())) {
            failures.add("stateOf 对未分配的关卡必须返回空（不能用 FREE 表达未知）");
        } else {
            passed++;
        }

        // reserve 的三种结果（B2）+ 参数校验（B4）
        UUID first = UUID.randomUUID();
        UUID second = UUID.randomUUID();
        CellAllocator.ReserveResult r1 = grid.reserve(first);
        CellAllocator.ReserveResult r2 = grid.reserve(second);
        if (!r1.ok() || r1.cell() != grid.cellKey(0, 0) || !r2.ok() || r2.cell() != grid.cellKey(1, 0)) {
            failures.add("reserve 应返回 OK + 确定顺序的格子（先 z 后 x）");
        } else {
            passed++;
        }
        if (grid.reserve(first).outcome() != CellAllocator.ReserveOutcome.ALREADY_ASSIGNED) {
            failures.add("同一关卡重复 reserve 应返回 ALREADY_ASSIGNED（而不是 FULL）");
        } else {
            passed++;
        }
        try {
            grid.reserve(null);
            failures.add("reserve(null) 应抛 NullPointerException（否则会制造幽灵占用）");
        } catch (NullPointerException expected) {
            passed++;
        }
        CellAllocator.Slot slot = grid.resolve(10, 10);
        if (slot.kind() != CellAllocator.SlotKind.OCCUPIED || !first.equals(slot.levelId())
                || slot.state() != CellState.RESERVED) {
            failures.add("已占用格子应解析出 levelId 与状态");
        } else {
            passed++;
        }

        // restore（A1）：重启后按持久化映射还原；冲突必须被拒（调用方按决策 6 拒绝加载 + 打日志）
        UUID restored = UUID.randomUUID();
        if (!grid.restore(grid.cellKey(1, 1), restored, CellState.ACTIVE)
                || grid.cellOf(restored) != grid.cellKey(1, 1)
                || grid.stateOf(restored).orElse(null) != CellState.ACTIVE) {
            failures.add("restore 应能按持久化映射还原占用");
        } else {
            passed++;
        }
        if (grid.restore(grid.cellKey(1, 1), UUID.randomUUID(), CellState.ACTIVE)
                || grid.restore(grid.cellKey(0, 1), restored, CellState.ACTIVE)
                || grid.restore(grid.cellKey(0, 1), UUID.randomUUID(), CellState.FREE)
                || grid.restore(CellAllocator.NO_CELL, UUID.randomUUID(), CellState.ACTIVE)
                || grid.restore(outOfGrid, UUID.randomUUID(), CellState.ACTIVE)) {
            failures.add("restore 必须拒绝：格已占用 / 关卡已占用 / 状态 FREE / 键非法");
        } else {
            passed++;
        }

        // 约定网格必须是单一真值（B7）：cellSize = 16 区块 = 256 格，16x16 = 每维度 256 关
        if (GridSpec.CONVENTION.cellSize() != 256 || GridSpec.CONVENTION.gridX() != 16
                || GridSpec.CONVENTION.gridZ() != 16 || GridSpec.CONVENTION.capacity() != 256L
                || new CellAllocator(GridSpec.CONVENTION).capacity() != 256L) {
            failures.add("约定网格应为 cellSize=256（16 区块）× 16×16（每维度 256 关）");
        } else {
            passed++;
        }

        // 格数量 → 自动派生格阵；调大只放宽容量，cellSize 与格↔世界映射不变
        GridSpec derived500 = GridSpec.derived(500);
        GridSpec widened = GridSpec.derived(1024);
        long farCell = (20L << 32) | 20L;
        if (derived500.cellSize() != GridSpec.CELL_SIZE || derived500.capacity() < 500
                || derived500.capacity() >= 500 + derived500.gridX()
                || widened.capacity() != 1024L
                || new CellAllocator(widened).cellKey(1, 0) != new CellAllocator(GridSpec.CONVENTION).cellKey(1, 0)
                || new CellAllocator(GridSpec.CONVENTION).resolveCell(farCell).kind() != CellAllocator.SlotKind.OUT_OF_BOUNDS
                || new CellAllocator(widened).resolveCell(farCell).kind() != CellAllocator.SlotKind.FREE) {
            failures.add("GridSpec.derived 应由格数量派生形状：有效容量 >= 请求值，且不改变 cellSize 与映射");
        } else {
            passed++;
        }
        try {
            GridSpec.derived(0);
            failures.add("格数量 <= 0 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            passed++;
        }
        // 关卡名（决策 3 要求名字可直接当命令参数）
        if (!LevelNames.normalize("Over World!").equals("over_world_")
                || !LevelNames.normalize("   ").equals("level")
                || !LevelNames.normalize(null).equals("level")
                || !LevelNames.unique("arena", Set.of("other")).equals("arena")
                || !LevelNames.unique("Arena", Set.of("arena")).equals("arena_2")
                || !LevelNames.unique("arena", Set.of("arena", "arena_2")).equals("arena_3")) {
            failures.add("LevelNames 规范化/去重不符合约定（小写、非标识符字符转 _、冲突追加 _2/_3）");
        } else {
            passed++;
        }

        // 容量与构造校验（B1/C7）
        if (new CellAllocator(16, 200_000, 200_000).capacity() != 40_000_000_000L) {
            failures.add("capacity 必须用 long（int 相乘会溢出成负数，让“满”判断静默失效）");
        } else {
            passed++;
        }
        passed += expectConstructorRejected(failures, 0, 1, 1, "cellSize=0");
        passed += expectConstructorRejected(failures, 16, 0, 1, "gridX=0");
        passed += expectConstructorRejected(failures, 24, 1, 1, "cellSize 非 16 倍数");

        return passed;
    }

    private static int expectConstructorRejected(List<String> failures, int cellSize, int gridX, int gridZ, String what) {
        try {
            new CellAllocator(cellSize, gridX, gridZ);
            failures.add("构造参数非法应抛 IllegalArgumentException：" + what);
            return 0;
        } catch (IllegalArgumentException expected) {
            return 1;
        }
    }

    /** 格子状态机：全部合法/非法迁移、零副作用、CLEANING 期间不可复用、强制释放出口。 */
    private static int testCellAllocatorLifecycle(List<String> failures) {
        int passed = 0;
        CellAllocator grid = new CellAllocator(256, 2, 2);
        UUID level = UUID.randomUUID();
        grid.reserve(level);

        // RESERVED 的合法出口是 activate 与 beginCleaning（准备阶段已写世界，取消也要清理）
        if (grid.finishCleaning(level) || grid.activate(UUID.randomUUID())
                || grid.stateOf(level).orElse(null) != CellState.RESERVED) {
            failures.add("RESERVED 上的非法迁移必须被拒且零副作用（finishCleaning / 未分配关卡）");
        } else {
            passed++;
        }
        if (!grid.activate(level) || grid.activate(level) || grid.stateOf(level).orElse(null) != CellState.ACTIVE) {
            failures.add("activate 应把 RESERVED 推进到 ACTIVE 且不可重复");
        } else {
            passed++;
        }
        if (grid.finishCleaning(level) || grid.stateOf(level).orElse(null) != CellState.ACTIVE) {
            failures.add("ACTIVE 不可直接 finishCleaning（必须先 beginCleaning）");
        } else {
            passed++;
        }
        if (!grid.beginCleaning(level) || grid.beginCleaning(level)
                || grid.stateOf(level).orElse(null) != CellState.CLEANING) {
            failures.add("beginCleaning 应把 ACTIVE 推进到 CLEANING 且不可重复");
        } else {
            passed++;
        }
        if (grid.activate(level)) {
            failures.add("CLEANING 不可 activate（清理完成前格子不得复用）");
        } else {
            passed++;
        }
        if (grid.resolveCell(grid.cellKey(0, 0)).kind() != CellAllocator.SlotKind.OCCUPIED
                || grid.reserve(UUID.randomUUID()).cell() != grid.cellKey(1, 0)) {
            failures.add("CLEANING 期间格子必须仍被占用（不得被 reserve 复用）");
        } else {
            passed++;
        }
        if (!grid.finishCleaning(level) || grid.finishCleaning(level) || grid.isAssigned(level)
                || grid.stateOf(level).isPresent() || grid.cellOf(level) != CellAllocator.NO_CELL
                || grid.resolveCell(grid.cellKey(0, 0)).kind() != CellAllocator.SlotKind.FREE) {
            failures.add("finishCleaning 应释放格子、清干净占用且不可重复");
        } else {
            passed++;
        }
        if (!grid.reserve(level).ok() || grid.cellOf(level) != grid.cellKey(0, 0)) {
            failures.add("释放后同一关卡应能再次 reserve 到回最小序格子");
        } else {
            passed++;
        }
        // 准备阶段（RESERVED）会写入世界：取消准备必须走 CLEANING，不存在直接释放的捷径
        boolean reservedToCleaning = grid.beginCleaning(level)
                && grid.stateOf(level).orElse(null) == CellState.CLEANING
                && grid.finishCleaning(level)
                && !grid.isAssigned(level)
                && grid.resolveCell(grid.cellKey(0, 0)).kind() == CellAllocator.SlotKind.FREE;
        if (!reservedToCleaning) {
            failures.add("RESERVED → CLEANING → FREE 必须可用（准备阶段已写世界，取消也要清理）");
        } else {
            passed++;
        }

        // forceRelease：异常路径出口（清理器崩溃 / 记录丢失 / 重启后卡在 CLEANING）
        UUID stuck = UUID.randomUUID();
        grid.reserve(stuck);
        grid.activate(stuck);
        grid.beginCleaning(stuck);
        if (!grid.forceRelease(stuck) || grid.isAssigned(stuck) || grid.forceRelease(stuck)) {
            failures.add("forceRelease 应能强制释放卡住的格子，且对未分配关卡返回 false");
        } else {
            passed++;
        }

        // FULL 与快照（B2/B5）
        CellAllocator full = new CellAllocator(16, 2, 1);
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        if (!full.reserve(a).ok() || !full.reserve(b).ok()
                || full.reserve(UUID.randomUUID()).outcome() != CellAllocator.ReserveOutcome.FULL) {
            failures.add("容量满时应返回 FULL（与 ALREADY_ASSIGNED 区分）");
        } else {
            passed++;
        }
        CellAllocator.Assignment fromSnapshot = full.snapshot().get(full.cellKey(0, 0));
        if (full.snapshot().size() != 2 || full.usedCells() != 2 || fromSnapshot == null
                || !a.equals(fromSnapshot.levelId()) || fromSnapshot.state() != CellState.RESERVED) {
            failures.add("snapshot 应给出“格键 → 占用信息”的完整快照");
        } else {
            passed++;
        }

        // 与 LevelState 的映射（C10，规则放 battle 以便被 selftest 覆盖）
        if (CellState.forLevelState(LevelState.IDLE) != CellState.RESERVED
                || CellState.forLevelState(LevelState.RUNNING) != CellState.ACTIVE
                || CellState.forLevelState(LevelState.VICTORY) != CellState.CLEANING
                || CellState.forLevelState(LevelState.DEFEAT) != CellState.CLEANING) {
            failures.add("CellState.forLevelState 应为 IDLE→RESERVED / RUNNING→ACTIVE / 结束→CLEANING");
        } else {
            passed++;
        }

        return passed;
    }

    /** A1 的数据模型：NBT 往返、构造校验、格阵版本判定、计数器钳制。 */
    private static int testLevelRecord(List<String> failures) {
        int passed = 0;

        LevelRecord record = new LevelRecord(UUID.randomUUID(), "arena_1",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "arena")),
                7L);
        LevelDefinition definition = record.definition();
        definition.setSpawnPos(new BlockPos(0, 64, 0));
        definition.setGatePos(new BlockPos(10, 64, 0));
        definition.addPathPoint(new BlockPos(5, 64, 0));
        definition.addRegionTile(new BlockPos(2, 64, 2));
        record.setState(LevelState.RUNNING);
        record.setGateMaxHp(5);
        record.setGateHp(3);
        record.setRemaining(4);
        record.setAlive(2);

        LevelRecord loaded = LevelRecord.load(record.save());
        if (loaded == null || !loaded.id().equals(record.id()) || !loaded.name().equals("arena_1")
                || !loaded.dimension().equals(record.dimension()) || loaded.cell() != 7L
                || loaded.state() != LevelState.RUNNING || loaded.gateMaxHp() != 5
                // schema 2：gateHp/remaining 落盘；alive 不落盘（真值是接管到的实体数）
                || loaded.gateHp() != 3 || loaded.remaining() != 4 || loaded.alive() != 0
                || !loaded.definition().path().equals(definition.path())
                || !loaded.definition().deployRegion().equals(definition.deployRegion())
                || !new BlockPos(0, 64, 0).equals(loaded.definition().spawnPos())
                || loaded.cellState() != CellState.ACTIVE) {
            failures.add("LevelRecord 的 NBT 往返应保持 id/name/维度/格/定义/状态，且计数器不落盘");
        } else {
            passed++;
        }

        try {
            new LevelRecord(UUID.randomUUID(), "   ", record.dimension(), 0L);
            failures.add("空白关卡名应被拒绝（决策 3 要求名字可用作命令参数）");
        } catch (IllegalArgumentException expected) {
            passed++;
        }

        try {
            record.setName("  ");
            failures.add("setName 空白应被拒绝");
        } catch (IllegalArgumentException expected) {
            if (record.name().equals("arena_1")) {
                passed++;
            } else {
                failures.add("setName 被拒后名字不应改变，实际 " + record.name());
            }
        }
        CompoundTag missingId = record.save();
        missingId.remove("id");
        CompoundTag shortId = record.save();
        shortId.put("id", new IntArrayTag(new int[]{1, 2, 3}));
        if (LevelRecord.load(missingId) != null || LevelRecord.load(shortId) != null) {
            failures.add("缺少 id、或 id 数组长度不足的记录都必须被拒（hasUUID 会查长度 == 4）");
        } else {
            passed++;
        }
        // 归一化必须发生在"用 cellState() 还原格占用"之前：RUNNING 先降级，再推导出 RESERVED
        LevelRecord stale = new LevelRecord(UUID.randomUUID(), "stale", record.dimension(), 1L);
        stale.setState(LevelState.RUNNING);
        stale.setGateMaxHp(5);
        stale.setGateHp(1);
        stale.setRemaining(4);
        stale.setAlive(2);
        boolean normalized = LevelLoadRules.normalize(stale, 3, 40);
        if (!normalized || stale.state() != LevelState.IDLE || stale.remaining() != 0 || stale.alive() != 0
                || stale.gateMaxHp() != 5 || stale.gateHp() != 5 || stale.cellState() != CellState.RESERVED
                || LevelLoadRules.normalize(stale, 3, 40)) {
            failures.add("LevelLoadRules.normalize 应把残留 RUNNING 降级、计数归零、蓝门回满，且幂等");
        } else {
            passed++;
        }
        // gateMaxHp 只能"字段为 0"（新建记录/文件缺键）时取默认值：setter 会钳到 >= 1
        LevelRecord fresh = new LevelRecord(UUID.randomUUID(), "fresh", record.dimension(), CellAllocator.NO_CELL);
        if (!LevelLoadRules.normalize(fresh, 3, 40) || fresh.gateMaxHp() != 3 || fresh.gateHp() != 3) {
            failures.add("新建记录（gateMaxHp=0）应取默认蓝门血量");
        } else {
            passed++;
        }

        CompoundTag wrongSchema = record.save();
        wrongSchema.putInt("schema", 999);
        if (!LevelRecord.isSchemaSupported(LevelRecord.CURRENT_SCHEMA) || LevelRecord.isSchemaSupported(999)
                || LevelRecord.load(wrongSchema) != null) {
            failures.add("结构版本不受支持时应拒绝加载（返回 null，由调用方打日志）");
        } else {
            passed++;
        }

        record.setGateHp(-5);
        record.setGateMaxHp(0);
        record.setRemaining(-1);
        record.setAlive(-1);
        if (record.gateHp() != 0 || record.gateMaxHp() != 1 || record.remaining() != 0 || record.alive() != 0) {
            failures.add("计数器应被钳制（gateHp/remaining/alive >= 0，gateMaxHp >= 1）");
        } else {
            passed++;
        }

        return passed;
    }

    /** 格占用同步规则（审查 P0-A）：分配器是唯一真值，纠偏必须**保住格键**。 */
    private static int testLevelCellSync(List<String> failures) {
        int passed = 0;
        CellAllocator cells = new CellAllocator(256, 2, 2);
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "sync",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "sync")),
                CellAllocator.NO_CELL);

        if (!LevelCellSync.sync(cells, record, CellState.ACTIVE) || record.cell() == CellAllocator.NO_CELL
                || cells.cellOf(record.id()) != record.cell()
                || cells.stateOf(record.id()).orElse(null) != CellState.ACTIVE) {
            failures.add("sync 应占格并推进到 ACTIVE，且记录字段与分配器格键一致");
        } else {
            passed++;
        }
        long held = record.cell();

        // ACTIVE → CLEANING 是合法迁移，且同样必须就地纠偏（不搬格）
        if (!LevelCellSync.sync(cells, record, CellState.CLEANING)
                || cells.cellOf(record.id()) != held
                || cells.stateOf(record.id()).orElse(null) != CellState.CLEANING) {
            failures.add("ACTIVE → CLEANING 应就地纠偏、不许搬格（审查 P0-A）");
        } else {
            passed++;
        }
        // **本刀核心不变量**：CLEANING 不能被"同步"成 RESERVED / ACTIVE。
        // 否则 /ap reset 从 VICTORY / DEFEAT 一步就跳过清理，门禁形同虚设。两个方向分开算，
        // 不用 || 短路——否则第一个为真时根本不会去测第二个。
        boolean pulledToActive = LevelCellSync.sync(cells, record, CellState.ACTIVE);
        boolean pulledToReserved = LevelCellSync.sync(cells, record, CellState.RESERVED);
        if (pulledToActive || pulledToReserved
                || cells.stateOf(record.id()).orElse(null) != CellState.CLEANING
                || cells.cellOf(record.id()) != held
                || record.cell() != held) {
            failures.add("CLEANING 不得被 sync 拉回 RESERVED/ACTIVE（清理门禁的唯一保证）");
        } else {
            passed++;
        }
        // 非 CLEANING 的就地纠偏仍然允许：ACTIVE → RESERVED 是"RUNNING 时 /ap reset"走的路径，
        // 那条路上没有待清理的世界内容，跳过 CLEANING 不会留下残骸。
        cells.forceRelease(record.id());
        if (!LevelCellSync.sync(cells, record, CellState.ACTIVE)
                || cells.stateOf(record.id()).orElse(null) != CellState.ACTIVE
                || !LevelCellSync.sync(cells, record, CellState.RESERVED)
                || cells.stateOf(record.id()).orElse(null) != CellState.RESERVED
                || cells.cellOf(record.id()) != held) {
            failures.add("非 CLEANING 的状态纠偏（ACTIVE → RESERVED）必须仍然就地完成");
        } else {
            passed++;
        }

        // 条目丢失（清理器将来的正常路径）：原格仍空闲时必须**回到原格**，不许按最小序重挑
        cells.forceRelease(record.id());
        if (!LevelCellSync.sync(cells, record, CellState.RESERVED) || !cells.isAssigned(record.id())
                || cells.cellOf(record.id()) != held || record.cell() != held) {
            failures.add("条目丢失但原格空闲时，sync 必须回到原格键（不许搬格）");
        } else {
            passed++;
        }
        // 只有原格确实被别人占了，才允许换格（并回写记录字段）
        cells.forceRelease(record.id());
        UUID squatter = UUID.randomUUID();
        if (!cells.reassign(held, squatter, CellState.RESERVED)) {
            failures.add("测试前置失败：无法让别的关卡占用原格");
        } else if (!LevelCellSync.sync(cells, record, CellState.RESERVED) || !cells.isAssigned(record.id())
                || record.cell() != cells.cellOf(record.id()) || record.cell() == held) {
            failures.add("原格被占时 sync 应换到新格并回写记录字段");
        } else {
            passed++;
        }

        if (!LevelCellSync.sync(cells, record, CellState.FREE) || cells.isAssigned(record.id())
                || record.cell() != CellAllocator.NO_CELL) {
            failures.add("sync 到 FREE 应释放格子并清空记录字段");
        } else {
            passed++;
        }

        UUID other = UUID.randomUUID();
        cells.reserve(other);
        long otherCell = cells.cellOf(other);
        long outOfGrid = (999L << 32) | 999L;
        boolean illegal = cells.reassign(otherCell, record.id(), CellState.ACTIVE)
                || cells.reassign(outOfGrid, record.id(), CellState.ACTIVE)
                || cells.reassign(CellAllocator.NO_CELL, record.id(), CellState.ACTIVE)
                || cells.reassign(otherCell, record.id(), CellState.FREE);
        if (illegal || cells.isAssigned(record.id()) || cells.cellOf(other) != otherCell) {
            failures.add("reassign 必须拒绝占用别人的格、越界、NO_CELL、FREE，且零副作用");
        } else {
            passed++;
        }

        CellAllocator full = new CellAllocator(16, 1, 1);
        UUID blocker = UUID.randomUUID();
        full.reserve(blocker);
        LevelRecord late = new LevelRecord(UUID.randomUUID(), "late",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "late")),
                CellAllocator.NO_CELL);
        if (LevelCellSync.sync(full, late, CellState.RESERVED) || late.cell() != CellAllocator.NO_CELL
                || !full.isAssigned(blocker)) {
            failures.add("格阵满时 sync 应返回 false 并保持记录未占格（不许抢别人的格）");
        } else {
            passed++;
        }

        // 僵尸 CLEANING：结构任务已完成（dirty=false）却仍停在 CLEANING —— 该释放，否则 /ap start 与
        // /ap reset 会被 isBlockedByCleanup 永久挡住。三条断言把"什么时候算僵尸"钉死在规则层。
        if (!LevelCellSync.isStaleCleaning(false, CellState.CLEANING)) {
            failures.add("structureDirty=false 且仍占 CLEANING 时必须判为僵尸 CLEANING（该释放）");
        } else {
            passed++;
        }
        if (LevelCellSync.isStaleCleaning(true, CellState.CLEANING)) {
            failures.add("structureDirty=true（活没干完）绝不能判成僵尸 CLEANING");
        } else {
            passed++;
        }
        boolean staleOutsideCleaning = LevelCellSync.isStaleCleaning(false, CellState.FREE)
                || LevelCellSync.isStaleCleaning(false, CellState.RESERVED)
                || LevelCellSync.isStaleCleaning(false, CellState.ACTIVE)
                || LevelCellSync.isStaleCleaning(false, null);
        if (staleOutsideCleaning) {
            failures.add("CLEANING 以外的任何状态（含未占格的 null）都不是僵尸 CLEANING");
        } else {
            passed++;
        }
        return passed;
    }


    /** 世界包围盒（schema 7）：几何口径 / 空盒拒绝 / NBT 往返 / 坏档降级，都必须覆盖。 */
    private static int testBuildBox(List<String> failures) {
        int passed = 0;
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "buildbox"));

        // 几何：两个对角（顺序任意、含负坐标）→ 最小角 + 含两端的尺寸
        BuildBox box = BuildBox.of(new BlockPos(10, 64, -5), new BlockPos(-6, 70, 11));
        if (box.minX() != -6 || box.minY() != 64 || box.minZ() != -5
                || box.maxX() != 10 || box.maxY() != 70 || box.maxZ() != 11
                || box.size().getX() != 17 || box.size().getY() != 7 || box.size().getZ() != 17
                || box.volume() != 17L * 7L * 17L) {
            failures.add("BuildBox.of 应按含两端的口径建盒（对角顺序无关，负坐标同样成立）");
        } else {
            passed++;
        }
        // 跨度算式必须是 long：int 下 2147483647 - (-2147483648) 回绕成 -1、abs(-1) + 1 == 2，
        // 于是一个"请求 ±2^31"的盒子会塌成 2×1×2 —— 三道尺寸闸全按 2 通过，然后被落盘成 buildBox。
        BlockPos farA = new BlockPos(Integer.MAX_VALUE, 0, 0);
        BlockPos farB = new BlockPos(Integer.MIN_VALUE, 0, 0);
        long[] farSpans = BuildBox.spans(farA, farB);
        if (farSpans[0] != 4294967296L || farSpans[1] != 1L || farSpans[2] != 1L
                || BuildBox.fitsSpan(farSpans, LevelDefinition.MAX_REGION_SPAN)) {
            failures.add("BuildBox.spans 必须按 long 算跨度（±2^31 应得 4294967296 而不是 2），且该跨度必须被 MAX_REGION_SPAN 拒掉");
        } else {
            passed++;
        }
        // 超界必须抛、不许夹到上限：真建出一个 2×1×2 的盒子比拒绝危险得多（它照样会被落盘、被清理）
        boolean spanThrew = false;
        try {
            BuildBox.of(farA, farB);
        } catch (IllegalArgumentException expected) {
            spanThrew = true;
        }
        boolean edgeOk = BuildBox.spans(new BlockPos(Integer.MIN_VALUE, 0, 0), new BlockPos(Integer.MIN_VALUE, 0, 0))[0] == 1L
                && BuildBox.spans(new BlockPos(Integer.MAX_VALUE, 5, 0), new BlockPos(Integer.MAX_VALUE, 5, 0))[1] == 1L;
        if (!spanThrew || !edgeOk) {
            failures.add("BuildBox.of 对超出 int 表达范围的跨度必须抛 IllegalArgumentException（不夹上限），且同点跨度恒为 1");
        } else {
            passed++;
        }
        // 越界判定：六个方向的端点都必须含、越一格都必须拒
        if (!box.contains(new BlockPos(-6, 64, -5)) || !box.contains(new BlockPos(10, 70, 11))
                || box.contains(new BlockPos(-7, 64, -5)) || box.contains(new BlockPos(11, 70, 11))
                || box.contains(new BlockPos(0, 63, 0)) || box.contains(new BlockPos(0, 71, 0))
                || box.contains(new BlockPos(0, 64, -6)) || box.contains(new BlockPos(0, 64, 12))) {
            failures.add("BuildBox.contains 必须含端点、拒越界（六个方向都要判）");
        } else {
            passed++;
        }
        // 空盒子 / 零体积：三边都必须为正，否则就是"要清 0 格"的永远不完成的任务
        int rejected = 0;
        Vec3i[] badSizes = {new Vec3i(0, 4, 4), new Vec3i(4, 0, 4), new Vec3i(4, 4, 0), new Vec3i(-1, 4, 4)};
        for (Vec3i badSize : badSizes) {
            try {
                new BuildBox(new BlockPos(0, 0, 0), badSize);
            } catch (IllegalArgumentException expected) {
                rejected++;
            }
        }
        if (rejected != badSizes.length || BuildBox.isValidSize(0, 1, 1) || !BuildBox.isValidSize(1, 1, 1)) {
            failures.add("零体积 / 负边长的盒子必须被拒绝（三边都是正整数才合法）");
        } else {
            passed++;
        }
        // 相接判定：**并集只在相接/相交时才是"两个区域"**。相交 / 相邻 → true，隔一格就 → false。
        BuildBox base = new BuildBox(new BlockPos(0, 0, 0), new Vec3i(10, 10, 10));          // x/y/z 0..9
        BuildBox overlapping = new BuildBox(new BlockPos(5, 5, 5), new Vec3i(3, 3, 3));      // 5..7
        if (!BuildBox.touchesOrOverlaps(base, overlapping)
                || !BuildBox.touchesOrOverlaps(overlapping, base)) {
            failures.add("相交的两个盒子必须判为相接（两个方向都要成立）");
        } else {
            passed++;
        }
        // 相邻 = 面贴面（base.maxX + 1 == adjacent.minX）：中间没有空格，并集里也就没有空洞
        BuildBox adjacent = new BuildBox(new BlockPos(10, 0, 0), new Vec3i(4, 10, 10));     // 10..13
        if (!BuildBox.touchesOrOverlaps(base, adjacent)
                || !BuildBox.touchesOrOverlaps(adjacent, base)) {
            failures.add("相邻（a.maxX + 1 == b.minX，面贴面）必须算相接，否则会拒绝一次完全正常的重建");
        } else {
            passed++;
        }
        // 隔 1 格（gap = 1）：中间那一格不属于任何一边 → 不相接，不许并集
        BuildBox apart = new BuildBox(new BlockPos(11, 0, 0), new Vec3i(4, 10, 10));        // 11..14
        if (BuildBox.touchesOrOverlaps(base, apart) || BuildBox.touchesOrOverlaps(apart, base)) {
            failures.add("相隔 1 格的盒子必须判为不相接（中间那格不属于任何一边，并集一取就会动它）");
        } else {
            passed++;
        }
        // null 是"没有盒子"，不是"贴着一切"：任何一侧为 null（含两边都 null）都不算相接
        if (BuildBox.touchesOrOverlaps(null, base) || BuildBox.touchesOrOverlaps(base, null)
                || BuildBox.touchesOrOverlaps(null, null)) {
            failures.add("touchesOrOverlaps 的 null 语义：null 不与任何盒子相邻（含两个 null）");
        } else {
            passed++;
        }
        // 下面两条是**给未来的人看的**，不是回归测试：
        // ① 相接时并集的体积恒等于两者之和 —— 面贴面既无重叠也无空洞，并集就是"两个区域"；
        // ② 相距 600 格时并集是一个把中间全框进去的巨型盒子（实测 603×16×205 = 1,977,840 格，
        //    而两者之和只有 24×16×24 + 3×16×5 = 9,456 格，差 209 倍）—— 拿它去清就是铲平中间。
        long sumWhenTouching = base.volume() + adjacent.volume();
        long unionWhenTouching = BuildBox.union(base, adjacent).volume();
        if (unionWhenTouching != sumWhenTouching) {
            failures.add("相接时 union 的体积必须等于两者之和（面贴面：既无重叠也无空洞），实际 "
                    + unionWhenTouching + " vs " + sumWhenTouching);
        } else {
            passed++;
        }
        BuildBox oldRegion = new BuildBox(new BlockPos(100, 64, 100), new Vec3i(24, 16, 24));
        BuildBox farRegion = new BuildBox(new BlockPos(700, 64, 300), new Vec3i(3, 16, 5));
        BuildBox acrossDistance = BuildBox.union(oldRegion, farRegion);
        long sumAcrossDistance = oldRegion.volume() + farRegion.volume();
        if (!new Vec3i(603, 16, 205).equals(acrossDistance.size())
                || acrossDistance.volume() < sumAcrossDistance * 100) {
            failures.add("相隔 600 格时 union 必须是把中间全框进去的巨型盒子（实测 603×16×205），"
                    + "这就是「不许跨距离并集」的理由；实际 " + acrossDistance + " 体积 "
                    + acrossDistance.volume() + " vs 两者之和 " + sumAcrossDistance);
        } else {
            passed++;
        }
        // NBT 往返（有盒子）
        if (!box.equals(BuildBox.parse(box.save()))) {
            failures.add("BuildBox 的 NBT 往返应保持 origin 与 size");
        } else {
            passed++;
        }
        // NBT（没有盒子 / 坏档）：缺键、类型不对、分量不足都必须读成 null，而不是抛异常或造一个假盒子
        CompoundTag empty = new CompoundTag();
        CompoundTag shortOrigin = new CompoundTag();
        shortOrigin.put("origin", new IntArrayTag(new int[]{1, 2}));
        shortOrigin.put("size", new IntArrayTag(new int[]{1, 2, 3}));
        CompoundTag zeroSize = new CompoundTag();
        zeroSize.put("origin", new IntArrayTag(new int[]{1, 2, 3}));
        zeroSize.put("size", new IntArrayTag(new int[]{0, 2, 3}));
        if (BuildBox.parse(null) != null || BuildBox.parse(empty) != null
                || BuildBox.parse(shortOrigin) != null || BuildBox.parse(zeroSize) != null) {
            failures.add("缺键 / 分量不足 / 零尺寸的 buildBox 都必须读成\"没有盒子\"");
        } else {
            passed++;
        }
        // LevelRecord 持久化：有盒子要往返、没盒子要仍是 null
        LevelRecord withBox = new LevelRecord(UUID.randomUUID(), "with_box", dimension, 3L);
        if (withBox.buildBox() != null) {
            failures.add("新建记录不应自带包围盒");
        } else {
            passed++;
        }
        withBox.setBuildBox(box);
        LevelRecord structureOps = new LevelRecord(UUID.randomUUID(), "structure_ops", dimension, 5L);
        structureOps.beginStructureTask(box);
        if (!box.equals(structureOps.buildBox()) || !structureOps.structureDirty()) {
            failures.add("beginStructureTask 应同时写入 buildBox 与 structureDirty=true");
        } else {
            passed++;
        }
        structureOps.finishStructureTask(null);
        if (structureOps.buildBox() != null || structureOps.structureDirty()) {
            failures.add("finishStructureTask(null) 应清空 buildBox 并置 structureDirty=false");
        } else {
            passed++;
        }
        LevelRecord boxedRoundTrip = LevelRecord.load(withBox.save());
        LevelRecord plain = new LevelRecord(UUID.randomUUID(), "no_box", dimension, 4L);
        LevelRecord plainRoundTrip = LevelRecord.load(plain.save());
        if (boxedRoundTrip == null || !box.equals(boxedRoundTrip.buildBox())
                || plainRoundTrip == null || plainRoundTrip.buildBox() != null) {
            failures.add("LevelRecord 的 buildBox 必须往返一致，且\"没有盒子\"要读成 null（不是空盒子）");
        } else {
            passed++;
        }
        // 坏掉的 buildBox 不能把整条记录拖下水（可选字段的损坏只应降级成\"没有盒子\"）
        CompoundTag brokenRecord = withBox.save();
        CompoundTag brokenBox = new CompoundTag();
        brokenBox.put("origin", new IntArrayTag(new int[]{1, 2}));
        brokenRecord.put(BuildBox.KEY_BUILD_BOX, brokenBox);
        LevelRecord brokenLoaded = LevelRecord.load(brokenRecord);
        if (brokenLoaded == null || brokenLoaded.buildBox() != null) {
            failures.add("buildBox 内容坏掉时应降级成\"没有盒子\"，不能让整条关卡记录读不出来");
        } else {
            passed++;
        }
        // schema 13：只接受 13（12 与更早的一律整体进 unparsed，按 R3 不做兼容读取）
        if (LevelRecord.CURRENT_SCHEMA != 13 || !LevelRecord.isSchemaSupported(13)
                || LevelRecord.isSchemaSupported(12)) {
            failures.add("LevelRecord.CURRENT_SCHEMA 必须是 13，且只接受 13（schema 12 的旧记录必须被拒）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 结构任务在途标记（schema 8）：它是"清理已完成"的**唯一持久化表示**，四条断言各钉一个方向。
     *
     * <p>为什么这条必须被裸 JVM 覆盖：它一边决定"重启后要不要再清一遍世界"，另一边决定
     * "/ap start 与 /ap reset 放不放行"。判错任一方向都是不可逆的：置位漏了 → 半清的世界被当成干净的；
     * 清零漏了 → 每次重启重清整盒，并且把 /ap level build 在结束态上的修复成果清成空气。
     */
    private static int testStructureDirty(List<String> failures) {
        int passed = 0;
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "structure_dirty"));
        LevelRecord fresh = new LevelRecord(UUID.randomUUID(), "dirty_fresh", dimension, 11L);
        if (fresh.structureDirty()) {
            failures.add("新建记录不应带着\"结构任务在途\"标记");
        } else {
            passed++;
        }
        fresh.setStructureDirty(true);
        LevelRecord dirtyRoundTrip = LevelRecord.load(fresh.save());
        if (dirtyRoundTrip == null || !dirtyRoundTrip.structureDirty()) {
            failures.add("structureDirty = true 必须往返一致（入队时置位并落盘，重启后才看得到半完成的世界）");
        } else {
            passed++;
        }
        dirtyRoundTrip.setStructureDirty(false);
        LevelRecord cleanRoundTrip = LevelRecord.load(dirtyRoundTrip.save());
        if (cleanRoundTrip == null || cleanRoundTrip.structureDirty()) {
            failures.add("structureDirty = false 必须往返一致（成功时清零，否则每次重启都会重清整盒）");
        } else {
            passed++;
        }
        // 缺键 ⇒ false：schema 7 的旧记录没有这个键。这条同时是**常量名的自检**——
        // 下面按字符串删键，若键名改了而常量没改，删不掉 → 读回 true → 这条会当场红。
        CompoundTag withFlag = fresh.save();
        withFlag.remove("structureDirty");
        LevelRecord missingKey = LevelRecord.load(withFlag);
        if (missingKey == null || missingKey.structureDirty()) {
            failures.add("缺 structureDirty 键的记录必须读成\"没有在途任务\"（缺键 ≠ 有活没干完）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 清理成功之后的**世界面收尾**：{@code buildBox} 与 {@code structureDirty} 的组合语义。
     *
     * <p>为什么必须被裸 JVM 覆盖：任一半判错都是用户侧不可逆的体验。
     * <ul>
     *   <li><b>CLEAR 成功 → 没有盒子 + 没有在途标记</b>。少了前者，{@code /ap level build} 的
     *       「旧盒子与新盒子不相接」闸会拿一片**已清空的空地**去挡新原点，而它给出的提示正是
     *       "先 {@code /ap level clear}"——那条命令清完盒子还在，提示于是永远无法满足，
     *       关卡**永远搬不到不相邻的原点**（实测链条：记录里的盒子 400,60,400 起，
     *       想 build 到 1100,69,1000，clear 完之后仍然被同一句话拒绝）；</li>
     *   <li><b>失败 → 两样都不动</b>（盒子还在、标记仍 true）：世界仍是半完成状态，重启必须能照原样重试。</li>
     * </ul>
     */
    private static int testClearSettlesBuildBox(List<String> failures) {
        int passed = 0;
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "clear_settle"));
        // 实测那一对盒子：记录里 400,60,400 起的 256×64×256，新原点是 1100,69,1000（相隔 445 格，不相接）
        BuildBox recorded = new BuildBox(new BlockPos(400, 60, 400), new Vec3i(256, 64, 256));
        BuildBox target = new BuildBox(new BlockPos(1100, 69, 1000), new Vec3i(3, 16, 5));
        // ① 纯规则：CLEAR 成功 → null（既不是"保持旧盒"，也不是"收窄成新盒"）
        if (StructureJob.boxAfterFinish(StructureJob.Mode.CLEAR, recorded, target, true) != null) {
            failures.add("清理成功后记录里的 buildBox 必须清空（已清空的盒子不构成占用，否则不相接的旧盒子会永远挡住新原点）");
        } else {
            passed++;
        }
        // ② 组合语义落到记录上：成功 = 没有盒子 + 没有在途标记，且这一对状态能原样往返（同一笔落盘的产物）
        LevelRecord settled = new LevelRecord(UUID.randomUUID(), "clear_settled", dimension, 21L);
        settled.setBuildBox(recorded);
        settled.setStructureDirty(true);
        settled.setBuildBox(StructureJob.boxAfterFinish(StructureJob.Mode.CLEAR, settled.buildBox(), target, true));
        settled.setStructureDirty(false);
        LevelRecord settledRoundTrip = LevelRecord.load(settled.save());
        if (settledRoundTrip == null || settledRoundTrip.buildBox() != null || settledRoundTrip.structureDirty()) {
            failures.add("清理成功后记录必须是「buildBox = null 且 structureDirty = false」（区域已无占用，重启也不必再清）");
        } else {
            passed++;
        }
        // ③ 失败：盒子与标记都原样保留，重启还能重试（失败路径根本不该改写这两样）
        LevelRecord failed = new LevelRecord(UUID.randomUUID(), "clear_failed", dimension, 22L);
        failed.setBuildBox(recorded);
        failed.setStructureDirty(true);
        failed.setBuildBox(StructureJob.boxAfterFinish(StructureJob.Mode.CLEAR, failed.buildBox(), target, false));
        LevelRecord failedRoundTrip = LevelRecord.load(failed.save());
        if (failedRoundTrip == null || !recorded.equals(failedRoundTrip.buildBox())
                || !failedRoundTrip.structureDirty()) {
            failures.add("清理失败后 buildBox 与 structureDirty 都必须原样保留（世界仍是半完成状态，重启要能重试）");
        } else {
            passed++;
        }
        // ④ FILL 成功仍然**收窄**而不是清空：那片地上确实还摆着结构，清了盒子就再也不跟踪它
        if (!target.equals(StructureJob.boxAfterFinish(StructureJob.Mode.FILL, recorded, target, true))
                || !recorded.equals(StructureJob.boxAfterFinish(StructureJob.Mode.FILL, recorded, target, false))) {
            failures.add("填充成功后 buildBox 必须收窄成新盒子（不是清空），失败则仍是并集");
        } else {
            passed++;
        }
        return passed;
    }

    /** 区块段游标：预算推进 / 完成判定 / 段→坐标 / Y 裁剪，全套纯算式。 */
    private static int testSectionCursor(List<String> failures) {
        int passed = 0;
        // 三边方块数 → 段数（ceil(n/16)）。进度只有游标 advance()/processed() 一个出口：
        // 曾经并存过 processedAfter/ticksNeeded 两个"自称唯一判据"的静态算式，零生产调用且会与真实
        // 进度分叉，已删除（见 SectionCursor）。
        if (SectionCursor.sectionCountOf(16) != 1
                || SectionCursor.sectionCountOf(17) != 2
                || SectionCursor.sectionCountOf(0) != 0) {
            failures.add("sectionCountOf 应为 ceil(n / 16)：16→1、17→2、0→0");
        } else {
            passed++;
        }
        // 2×2×2 = 8 段，每 tick 3 段：批次必须连续、不重叠、耗尽后返回空批次
        SectionCursor cursor = new SectionCursor(new BuildBox(new BlockPos(0, 0, 0), new Vec3i(32, 32, 32)), 3);
        if (cursor.total() != 8 || cursor.isDone() || cursor.percent() != 0) {
            failures.add("32×32×32 的盒子应拆成 8 个区块段（2×2×2）");
        } else {
            passed++;
        }
        SectionCursor.Batch first = cursor.advance();
        SectionCursor.Batch second = cursor.advance();
        SectionCursor.Batch third = cursor.advance();
        SectionCursor.Batch fourth = cursor.advance();
        if (first.from() != 0 || first.to() != 3
                || second.from() != 3 || second.to() != 6
                || third.from() != 6 || third.to() != 8
                || fourth.size() != 0
                || !cursor.isDone() || cursor.processed() != 8 || cursor.percent() != 100) {
            failures.add("段游标应按预算连续推进并在耗尽后返回空批次（不许重复最后一批）");
        } else {
            passed++;
        }
        // 段 → 世界坐标：X 最快、然后 Z、最后 Y（顺序确定才能对账进度）
        SectionCursor grid = new SectionCursor(new BuildBox(new BlockPos(0, 0, 0), new Vec3i(32, 32, 32)), 1);
        if (!grid.sectionOrigin(0).equals(new BlockPos(0, 0, 0))
                || !grid.sectionOrigin(1).equals(new BlockPos(16, 0, 0))
                || !grid.sectionOrigin(2).equals(new BlockPos(0, 0, 16))
                || !grid.sectionOrigin(4).equals(new BlockPos(0, 16, 0))
                || grid.sectionYOf(4) != 1) {
            failures.add("段索引的展开顺序必须是 X → Z → Y");
        } else {
            passed++;
        }
        // Y 裁剪：盒子可以超出世界可建造高度，越界部分不该计入进度
        SectionCursor clamped = new SectionCursor(
                new BuildBox(new BlockPos(0, 240, 0), new Vec3i(16, 32, 16)), 4, -64, 255);
        if (clamped.total() != 1 || clamped.minY() != 240 || clamped.maxY() != 255) {
            failures.add("超出世界高度的盒子必须被裁到 [minBuildHeight, maxBuildHeight-1] 内再算段数");
        } else {
            passed++;
        }
        // 整个盒子在世界之外：0 段、立刻完成、批次为空（而不是除零或负数）
        SectionCursor outside = new SectionCursor(
                new BuildBox(new BlockPos(0, 400, 0), new Vec3i(16, 16, 16)), 4, -64, 255);
        if (outside.total() != 0 || !outside.isDone() || outside.advance().size() != 0) {
            failures.add("盒子整个在世界高度之外时应为 0 段且立刻完成");
        } else {
            passed++;
        }
        // 每 tick 预算 <= 0 按 1 处理：0 会让任务永远不前进
        SectionCursor zeroBudget = new SectionCursor(new BuildBox(new BlockPos(0, 0, 0), new Vec3i(16, 16, 16)), 0);
        if (zeroBudget.perTick() != 1 || zeroBudget.advance().size() != 1) {
            failures.add("每 tick 段预算 <= 0 必须按 1 处理（0 会让任务永远不前进）");
        } else {
            passed++;
        }
        return passed;
    }

    /** 结构任务：单任务互斥 / 两条游标独立 / 失败语义（绝不能被当成\"通过\"）。 */
    private static int testStructureJob(List<String> failures) {
        int passed = 0;
        BuildBox box = new BuildBox(new BlockPos(0, 0, 0), new Vec3i(16, 16, 16));
        StructureJob job = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);

        // 单任务闸：空闲可启动；一旦有任务在跑，新任务一律被拒（CLEAR / FILL 同一把闸）
        if (!StructureJob.canStart(null, StructureJob.Mode.CLEAR)
                || !StructureJob.canStart(null, StructureJob.Mode.FILL)) {
            failures.add("空闲时应允许启动清理 / 填充任务");
        } else {
            passed++;
        }
        if (StructureJob.canStart(job, StructureJob.Mode.CLEAR)
                || StructureJob.canStart(job, StructureJob.Mode.FILL)
                || StructureJob.canStart(null, null)
                || !StructureJob.Mode.FILL.isImplemented()
                || !StructureJob.Mode.CLEAR.isImplemented()) {
            failures.add("已有任务在跑时新任务必须被拒；CLEAR 与 FILL 都已实现");
        } else {
            passed++;
        }
        // 进度：写游标与校验游标互相独立（校验必须从头扫一遍，不能复用写入的进度）
        if (job.totalSections() != 1 || job.writesDone() || job.verifyDone()
                || job.percent() != 0 || job.finished()) {
            failures.add("新任务的写/校验游标都应停在起点");
        } else {
            passed++;
        }
        job.writeCursor().advance();
        if (!job.writesDone() || job.verifyDone() || job.percent() != 100 || job.finished()) {
            failures.add("写完不等于校验完：指纹校验必须另起一遍");
        } else {
            passed++;
        }
        // 指纹未通过之前 verifyPassed 必须恒假 —— "写完了"从来不是"清干净了"的证据
        if (job.verifyPassed()) {
            failures.add("指纹校验没跑完时 verifyPassed 必须为假");
        } else {
            passed++;
        }
        job.verifyCursor().advance();
        if (!job.verifyDone() || job.verifyPassed() || !job.finished()) {
            failures.add("校验游标走完但没 markVerified 时，verifyPassed 必须仍为假");
        } else {
            passed++;
        }
        job.markVerified();
        if (!job.verifyPassed() || job.failed()) {
            failures.add("markVerified 之后 verifyPassed 才为真");
        } else {
            passed++;
        }
        // 失败语义：一旦 fail，即使之前 markVerified 过也不算通过
        StructureJob broken = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        broken.markVerified();
        broken.fail("测试用失败");
        if (!broken.failed() || broken.verifyPassed() || broken.failure() == null || !broken.finished()) {
            failures.add("失败的任务绝不能被当成校验通过（finishCleaning 会因此被误触发）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * VERIFY 的**收敛**语义（实测 bug 的回归）：清方块期间盒内会重新出现实体（掉落物最典型），
     * 所以每次进入 VERIFY 都先重删一遍再查 —— 一次路过的掉落物绝不能让整关永久卡在 CLEANING。
     */
    private static int testStructureVerifyRetry(List<String> failures) {
        int passed = 0;
        BuildBox box = new BuildBox(new BlockPos(0, 0, 0), new Vec3i(16, 16, 16));

        // ① 第一次进入 VERIFY 就发现实体：只准「下一 tick 再删再查」，不准判失败
        StructureJob first = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        if (first.recordEntityCheck(16) != StructureJob.EntityCheck.RETRY
                || first.failed() || first.entityStrikes() != 1 || first.verifyPassed()) {
            failures.add("VERIFY 首次发现实体应判 RETRY（下一 tick 再删再查），不得直接失败");
        } else {
            passed++;
        }
        // ② 连续 N 次都「删了还在」才判 GIVE_UP，且计数封顶在 N；N 至少要留一次重试
        StructureJob stubborn = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        boolean escalating = stubborn.recordEntityCheck(3) == StructureJob.EntityCheck.RETRY
                && stubborn.recordEntityCheck(3) == StructureJob.EntityCheck.RETRY;
        StructureJob.EntityCheck third = stubborn.recordEntityCheck(3);
        StructureJob.EntityCheck fourth = stubborn.recordEntityCheck(3);
        if (!escalating || third != StructureJob.EntityCheck.GIVE_UP
                || fourth != StructureJob.EntityCheck.GIVE_UP
                || stubborn.entityStrikes() != StructureJob.VERIFY_ENTITY_ATTEMPTS
                || StructureJob.VERIFY_ENTITY_ATTEMPTS < 2) {
            failures.add("连续 " + StructureJob.VERIFY_ENTITY_ATTEMPTS
                    + " 次仍有实体才判 GIVE_UP，计数要封顶，且上限至少留一次重试");
        } else {
            passed++;
        }
        // ③ 中途只要一次干净就立刻通过并清零：收敛不必跑满 N 次，之后的次数重新从 1 数起
        StructureJob recovering = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        recovering.recordEntityCheck(6);
        boolean cleanNow = recovering.recordEntityCheck(0) == StructureJob.EntityCheck.CLEAN;
        boolean restartFromOne = recovering.entityStrikes() == 0
                && recovering.recordEntityCheck(2) == StructureJob.EntityCheck.RETRY
                && recovering.entityStrikes() == 1;
        if (!cleanNow || !restartFromOne) {
            failures.add("VERIFY 中途一次干净应立即通过并清零重试计数（不必跑满 "
                    + StructureJob.VERIFY_ENTITY_ATTEMPTS + " 次）");
        } else {
            passed++;
        }
        // ④ 实体没清零时：既不许自己判失败，也不许被当成通过（哪怕已经 markVerified 过）
        StructureJob dirty = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        dirty.recordEntityCheck(4);
        dirty.verifyCursor().advance();
        dirty.markVerified();
        if (dirty.verifyPassed() || dirty.failed()) {
            failures.add("实体检查没清零时 verifyPassed 必须为假（否则 CLEANING 会被放回 FREE），也不得提前判失败");
        } else {
            passed++;
        }
        return passed;
    }
    /**
     * FILL 的状态机纯逻辑：**清理失败绝不进入填充**（本刀最重要的一条）、origin 解析规则、
     * 三段进度互相独立、填充计数、以及"做完"的判据。
     */
    private static int testStructureJobFill(List<String> failures) {
        int passed = 0;
        BuildBox box = new BuildBox(new BlockPos(0, 0, 0), new Vec3i(16, 16, 16));

        // ① 两种模式都已实现，单任务闸对它们一视同仁（有任务在跑 → 谁都进不来）
        StructureJob running = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        if (!StructureJob.Mode.FILL.isImplemented() || !StructureJob.Mode.CLEAR.isImplemented()
                || !StructureJob.canStart(null, StructureJob.Mode.FILL)
                || StructureJob.canStart(running, StructureJob.Mode.FILL)
                || StructureJob.canStart(running, StructureJob.Mode.CLEAR)) {
            failures.add("FILL 已实现：空闲可启动，已有任务时两种模式都必须被拒");
        } else {
            passed++;
        }
        // ② 清理游标没走完 → 不许进填充；走完且没失败 → 允许
        StructureJob filling = new StructureJob(StructureJob.Mode.FILL, box, 1, -64, 320);
        if (filling.canEnterFill()) {
            failures.add("清理游标还没走完时不许进入填充阶段");
        } else {
            passed++;
        }
        filling.writeCursor().advance();
        if (!filling.canEnterFill()) {
            failures.add("清理写完且没失败时应当允许进入填充阶段");
        } else {
            passed++;
        }
        // ③ 清理失败之后 canEnterFill 必须恒假 —— 在没清干净的盒子上填，结果是一份看起来成功的脏世界
        StructureJob brokenFill = new StructureJob(StructureJob.Mode.FILL, box, 1, -64, 320);
        brokenFill.writeCursor().advance();
        brokenFill.fail("测试用清理失败");
        if (brokenFill.canEnterFill() || !brokenFill.finished() || !brokenFill.failed()) {
            failures.add("清理失败后绝不允许进入填充阶段（canEnterFill 必须为假），且任务应直接算结束");
        } else {
            passed++;
        }
        // ④ CLEAR 永远不进填充（唯一的模式分叉：只有 FILL 有"填"这一半）
        StructureJob clearing = new StructureJob(StructureJob.Mode.CLEAR, box, 1, -64, 320);
        clearing.writeCursor().advance();
        if (clearing.canEnterFill() || clearing.isFill()) {
            failures.add("CLEAR 任务不得进入填充阶段（CLEAR 的现有行为不能被 FILL 改动）");
        } else {
            passed++;
        }
        // ⑤ 三段进度互相独立：清理写完不等于填充写完，更不等于校验完
        if (filling.fillDone() || filling.verifyDone() || filling.finished()
                || filling.fillPercent() != 0 || filling.percent() != 100) {
            failures.add("清理写完时填充 / 校验游标必须都停在起点（三段进度各自独立）");
        } else {
            passed++;
        }
        // ⑥ 填充计数累计（写了几格 / 跳过几格），负数按 0 处理
        filling.recordFillProgress(3, 5);
        filling.recordFillProgress(2, 0);
        filling.recordFillProgress(-1, -1);
        if (filling.filledBlocks() != 5 || filling.skippedAirBlocks() != 5) {
            failures.add("填充计数应累计写入 / 跳过格数（负数按 0 处理），实际 "
                    + filling.filledBlocks() + " / " + filling.skippedAirBlocks());
        } else {
            passed++;
        }
        // ⑦ FILL 的"做完"要三段全过：清理写完 → 填充走完 → 校验走完（缺一段都不算完）
        filling.fillCursor().advance();
        boolean finishedAfterFill = filling.finished();
        filling.verifyCursor().advance();
        if (finishedAfterFill || !filling.finished() || !filling.fillDone() || filling.fillPercent() != 100) {
            failures.add("FILL 必须清理 + 填充 + 校验三段都走完才算结束（只剩校验时还算没做完）");
        } else {
            passed++;
        }
        // ⑧ origin 解析：显式坐标 > 记录里的 buildBox.origin；两者都没有 → null（拒绝，不许猜）
        BuildBox recordedBox = new BuildBox(new BlockPos(1, 2, 3), new Vec3i(4, 4, 4));
        BlockPos explicit = new BlockPos(9, 9, 9);
        if (!new BlockPos(1, 2, 3).equals(StructureJob.resolveOrigin(recordedBox, null))
                || !explicit.equals(StructureJob.resolveOrigin(recordedBox, explicit))
                || !explicit.equals(StructureJob.resolveOrigin(null, explicit))
                || StructureJob.resolveOrigin(null, null) != null) {
            failures.add("origin 解析必须是「显式坐标 > 记录里的 buildBox.origin」，两者都没有时返回 null（拒绝，不猜）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 填充源：跳过空气的判定 / 期望状态的计算 / **填充范围**用结构文件的尺寸 /
     * **清理范围**用并集 / 结束后记录收窄或保持 / 坏索引数组必须当场拒绝。
     *
     * <p>这六条合起来是 FILL 的"纯半边"：世界那一半（setBlock 与 block entity）在裸 JVM 上测不了，
     * 但"该写哪几格、某格期望什么、清多大一块、填多大一块、记录最后留什么"必须先在这里钉死。
     */
    private static int testFillSource(List<String> failures) {
        int passed = 0;
        // 2×2×2 的结构：调色板 [air, stone, chest]，只有 2 格非空气
        List<String> palette = List.of("minecraft:air", "minecraft:stone", "minecraft:chest[facing=north]");
        boolean[] paletteAir = {true, false, false};
        int[] blockData = new int[8];
        blockData[SpongeSchematic.indexOf(1, 0, 0, 2, 2)] = 1;
        blockData[SpongeSchematic.indexOf(0, 1, 0, 2, 2)] = 2;
        FillSource source = FillSource.of(2, 2, 2, palette, paletteAir, blockData);

        // ① 跳过空气：8 格里只有 2 格需要写（调色板 + 每格索引 → 需写入的位置数）
        if (source.writeCount() != 2 || source.airCount() != 6
                || FillSource.writeCountOf(blockData, paletteAir) != 2) {
            failures.add("填充源算错了需写入的格数：8 格里 2 格非空气，应写 2 格、跳过 6 格");
        } else {
            passed++;
        }
        // ② 填充校验的期望值：空气位置期望空气，非空气位置给出调色板下标与文本
        if (!source.isAirAt(0, 0, 0) || !source.isAirAt(0, 1, 1)
                || source.isAirAt(1, 0, 0) || source.isAirAt(0, 1, 0)
                || source.paletteIndexAt(1, 0, 0) != 1 || source.paletteIndexAt(0, 1, 0) != 2
                || !"minecraft:stone".equals(source.paletteText(1))) {
            failures.add("填充源算错了某格的期望状态（空气位置期望空气，非空气位置要给出调色板下标）");
        } else {
            passed++;
        }
        // ③ **填充范围**的盒子尺寸来自结构文件，不是记录里的元数据：记录写 10×10×10、文件是 2×2×2 → 以文件为准
        BuildBox recorded = new BuildBox(new BlockPos(5, 6, 7), new Vec3i(10, 10, 10));
        BuildBox fromFile = source.boxAt(recorded.origin());
        if (!fromFile.size().equals(new Vec3i(2, 2, 2)) || !fromFile.origin().equals(recorded.origin())
                || fromFile.volume() != 8) {
            failures.add("填充范围的盒子必须按结构文件的尺寸建（记录里的元数据不作数），origin 仍用调用方给的那个");
        } else {
            passed++;
        }
        // ④ **清理范围** = 「记录里的旧盒子 ∪ 新盒子」：记录 10×10×10 在 (5,6,7)，新结构 2×2×2 摆到 (20,6,7)
        //    → 清理盒必须覆盖两者（x 5..21 / y 6..15 / z 7..16），旧残骸伸在新盒子之外也清得到。
        //    null 是"没有盒子"，不是空盒子：与任何盒子取并集都等于那一个，两边都 null 仍是 null。
        //    **这里只锁 union 本身的几何**：能不能真的拿它当清理范围，由调用点另过一道
        //    touchesOrOverlaps（不相接就整个拒绝，见 testBuildBox；这两个盒子相隔 5 格，属于会被告警的那种）。
        BuildBox moved = source.boxAt(new BlockPos(20, 6, 7));
        BuildBox expectedUnion = new BuildBox(new BlockPos(5, 6, 7), new Vec3i(17, 10, 10));
        if (!expectedUnion.equals(BuildBox.union(recorded, moved))
                || !expectedUnion.equals(BuildBox.union(moved, recorded))
                || !recorded.equals(BuildBox.union(recorded, null))
                || !recorded.equals(BuildBox.union(null, recorded))
                || BuildBox.union(null, null) != null) {
            failures.add("清理盒子必须取「记录里的旧盒子 ∪ 新盒子」的外接并集（null 表示\"没有盒子\"，两边都 null 仍是 null）");
        } else {
            passed++;
        }
        // ⑤ 填充（FILL）结束后记录里的盒子：**成功 → 收窄成新盒子**（旧区域已清成空气，不再跟踪），
        //    **失败 → 保持并集**（旧区域还没清干净，收窄就再也清不到）。
        if (!moved.equals(StructureJob.boxAfterFinish(StructureJob.Mode.FILL, expectedUnion, moved, true))
                || !expectedUnion.equals(StructureJob.boxAfterFinish(StructureJob.Mode.FILL, expectedUnion, moved, false))
                || StructureJob.boxAfterFinish(StructureJob.Mode.FILL, null, moved, false) != null) {
            failures.add("填充结束后记录里的 buildBox：成功必须收窄成新盒子，失败必须保持并集（旧区域还没清干净）");
        } else {
            passed++;
        }
        // ⑥ 坏文件不许静默通过：数组长度不符 / 索引越界都必须当场拒绝（写到世界一半才发现就晚了）
        boolean rejectedBadLength = false;
        boolean rejectedBadIndex = false;
        try {
            FillSource.of(2, 2, 2, palette, paletteAir, new int[7]);
        } catch (IllegalArgumentException expected) {
            rejectedBadLength = true;
        }
        int[] badIndex = new int[8];
        badIndex[0] = 3;
        try {
            FillSource.of(2, 2, 2, palette, paletteAir, badIndex);
        } catch (IllegalArgumentException expected) {
            rejectedBadIndex = true;
        }
        if (!rejectedBadLength || !rejectedBadIndex) {
            failures.add("填充源必须拒绝坏索引数组（长度不符 / 索引越界），不能静默当成空气");
        } else {
            passed++;
        }
        return passed;
    }

    /** Step P：暂停/恢复的纯逻辑、schema 2 往返与规范化单入口。 */
    private static int testPauseAndResume(List<String> failures) {
        int passed = 0;
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        List<UUID> participants = List.of(a, b);
        Set<UUID> both = Set.of(a, b);
        Set<UUID> onlyA = Set.of(a);
        Set<UUID> none = Set.of();

        if (!PauseRules.shouldPause(LevelState.RUNNING, participants, onlyA)
                || PauseRules.shouldPause(LevelState.RUNNING, participants, both)
                || PauseRules.shouldPause(LevelState.PAUSED, participants, onlyA)
                || PauseRules.shouldPause(LevelState.RUNNING, List.of(), none)) {
            failures.add("PauseRules.shouldPause：仅 RUNNING + 名单非空 + 有人不在场 才为真");
        } else {
            passed++;
        }
        if (!PauseRules.shouldResume(LevelState.PAUSED, PauseCause.AUTO, participants, both)
                || PauseRules.shouldResume(LevelState.PAUSED, PauseCause.MANUAL, participants, both)
                || PauseRules.shouldResume(LevelState.PAUSED, PauseCause.AUTO, participants, onlyA)
                || PauseRules.shouldResume(LevelState.RUNNING, PauseCause.AUTO, participants, both)
                || PauseRules.shouldResume(LevelState.PAUSED, PauseCause.AUTO, List.of(), none)) {
            failures.add("PauseRules.shouldResume：仅 AUTO + 名单非空 + 全员在场 才为真（MANUAL 不自动恢复）");
        } else {
            passed++;
        }

        if (!PauseRules.allPresent(List.of(), none) || !PauseRules.allPresent(participants, both)
                || PauseRules.allPresent(participants, onlyA)) {
            failures.add("PauseRules.allPresent：空名单视为全部在场（否则控制台起局被暂停后无法 resume），有人缺席必须 false");
        } else {
            passed++;
        }

        UUID c = UUID.randomUUID();
        List<UUID> three = List.of(a, b, c);
        Set<UUID> ab = Set.of(a, b);
        Set<UUID> allThree = Set.of(a, b, c);
        if (!PauseRules.shouldPause(LevelState.RUNNING, three, ab)
                || PauseRules.shouldPause(LevelState.RUNNING, three, allThree)
                || !PauseRules.shouldResume(LevelState.PAUSED, PauseCause.AUTO, three, allThree)
                || PauseRules.shouldResume(LevelState.PAUSED, PauseCause.AUTO, three, ab)) {
            failures.add("PauseRules 多人：三人名单里缺一人必须 AUTO 暂停；全员到齐才恢复");
        } else {
            passed++;
        }
        if (!PauseRules.allPresent(three, allThree) || PauseRules.allPresent(three, ab)) {
            failures.add("PauseRules.allPresent 多人：三人全到齐 true；缺一人 false");
        } else {
            passed++;
        }

        if (LevelState.PAUSED.isFinished() || !LevelState.PAUSED.isActive() || LevelState.PAUSED.canStart()
                || !LevelState.RUNNING.advancesClock() || LevelState.PAUSED.advancesClock()
                || !LevelState.VICTORY.canStart() || LevelState.RUNNING.canStart()) {
            failures.add("LevelState：PAUSED 应 isActive/不可 start/不推进时钟；RUNNING 不可 start");
        } else {
            passed++;
        }
        if (CellState.forLevelState(LevelState.PAUSED) != CellState.ACTIVE) {
            failures.add("CellState.forLevelState(PAUSED) 必须是 ACTIVE");
        } else {
            passed++;
        }

        TakeoverRules.Counts pendingClamped = TakeoverRules.reconcile(2, 5, 1);
        if (pendingClamped.pending() != 5 || pendingClamped.remaining() != 5 || pendingClamped.alive() != 1) {
            failures.add("TakeoverRules：remaining < pending 时应把 remaining 抬到 pending");
        } else {
            passed++;
        }
        TakeoverRules.Counts aliveClamped = TakeoverRules.reconcile(1, 0, 3);
        if (aliveClamped.alive() != 1 || aliveClamped.remaining() != 1) {
            failures.add("TakeoverRules：alive > remaining 时应夹到 remaining");
        } else {
            passed++;
        }

        LevelRecord record = new LevelRecord(UUID.randomUUID(), "paused_arena",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "paused")), 3L);
        record.setState(LevelState.PAUSED);
        record.setGateMaxHp(5);
        record.setGateHp(2);
        record.setRemaining(4);
        record.setPending(3);
        record.setInterval(80);
        record.setParticipants(participants);
        record.setPauseCause(PauseCause.MANUAL);
        record.setLevelTicks(1234);
        record.setRunGate(new BlockPos(1, 2, 3));
        LevelRecord loaded = LevelRecord.load(record.save());
        if (loaded == null || loaded.state() != LevelState.PAUSED || loaded.gateHp() != 2
                || loaded.remaining() != 4 || loaded.pending() != 3 || loaded.interval() != 80
                || loaded.pauseCause() != PauseCause.MANUAL || loaded.levelTicks() != 1234
                || loaded.runGate() == null || !loaded.runGate().equals(new BlockPos(1, 2, 3))
                || loaded.participants().size() != 2 || !loaded.participants().containsAll(participants)) {
            failures.add("LevelRecord schema 3 往返应保留 gateHp/remaining/pending/interval/participants/pauseCause/levelTicks/runGate");
        } else {
            passed++;
        }

        CompoundTag old = record.save();
        old.putInt(LevelRecord.KEY_SCHEMA, 1);
        if (LevelRecord.load(old) != null) {
            failures.add("schema 1 的记录必须被拒绝（A4：旧存档进 unparsed）");
        } else {
            passed++;
        }

        LevelRecord paused = LevelRecord.load(record.save());
        boolean first = paused != null && LevelLoadRules.normalize(paused, 3, 40);
        if (paused == null || first || paused.state() != LevelState.PAUSED || paused.gateHp() != 2
                || paused.remaining() != 4 || paused.pending() != 3 || paused.levelTicks() != 1234) {
            failures.add("LevelLoadRules.normalize：PAUSED 必须保留 gateHp/remaining/pending/levelTicks");
        } else if (LevelLoadRules.normalize(paused, 3, 40)) {
            failures.add("LevelLoadRules.normalize 必须幂等（第二次返回 false）");
        } else {
            passed++;
        }

        LevelRecord running = new LevelRecord(UUID.randomUUID(), "running", record.dimension(), 4L);
        running.setState(LevelState.RUNNING);
        running.setGateMaxHp(3);
        running.setGateHp(1);
        running.setRemaining(5);
        running.setPending(2);
        running.setParticipants(participants);
        boolean changed = LevelLoadRules.normalize(running, 3, 40);
        if (!changed || running.state() != LevelState.IDLE || running.remaining() != 0
                || running.pending() != 0 || running.gateHp() != 3 || !running.participants().isEmpty()) {
            failures.add("LevelLoadRules.normalize：RUNNING 应降级 IDLE 并归零计数/参与者");
        } else {
            passed++;
        }

        LevelRecord dead = new LevelRecord(UUID.randomUUID(), "dead", record.dimension(), 5L);
        dead.setState(LevelState.PAUSED);
        dead.setGateMaxHp(3);
        dead.setGateHp(0);
        boolean deadChanged = LevelLoadRules.normalize(dead, 3, 40);
        if (!deadChanged || dead.state() != LevelState.DEFEAT) {
            failures.add("LevelLoadRules.normalize：PAUSED 且 gateHp<=0 应自愈为 DEFEAT");
        } else {
            passed++;
        }

        return passed;
    }

    /** 标记方块与 /ap region|path 命令依赖这组原子操作，必须覆盖。 */
    private static int testConfigMutations(List<String> failures) {
        int passed = 0;

        LevelDefinition definition = new LevelDefinition();
        definition.addPathPoint(new BlockPos(1, 0, 0));
        definition.addPathPoint(new BlockPos(1, 0, 0));
        if (definition.path().size() != 1) {
            failures.add("同一坐标重复加入不应产生重复路径点");
        } else {
            passed++;
        }
        if (!definition.removePathPoint(new BlockPos(1, 0, 0)) || !definition.path().isEmpty()) {
            failures.add("removePathPoint 应移除已存在的路径点");
        } else {
            passed++;
        }
        if (definition.removePathPoint(new BlockPos(9, 0, 0))) {
            failures.add("removePathPoint 对不存在的坐标应返回 false");
        } else {
            passed++;
        }
        definition.addRegionTile(new BlockPos(3, 0, 3));
        definition.addRegionTile(new BlockPos(3, 0, 3));
        if (definition.regionTileCount() != 1 || !definition.regionContains(new BlockPos(3, 0, 3))) {
            failures.add("同一格重复加入不应产生重复区域格");
        } else {
            passed++;
        }
        if (!definition.removeRegionTile(new BlockPos(3, 0, 3)) || definition.regionContains(new BlockPos(3, 0, 3))) {
            failures.add("removeRegionTile 应移除该格");
        } else {
            passed++;
        }
        if (definition.fillRegion(new BlockPos(0, 0, 0), new BlockPos(1, 0, 1)) != 4) {
            failures.add("fillRegion 2x1x2 应新增 4 格");
        } else {
            passed++;
        }
        if (definition.fillRegion(new BlockPos(0, 0, 0), new BlockPos(1, 0, 1)) != 0) {
            failures.add("重复 fill 不应重复计数");
        } else {
            passed++;
        }
        if (definition.fillRegion(new BlockPos(0, 0, 0), new BlockPos(99, 0, 99)) != -1) {
            failures.add("超过 " + LevelDefinition.MAX_REGION_TILES + " 格的 fill 应被拒绝(-1)");
        } else {
            passed++;
        }
        // 溢出回归（P1）：跨度 ≥ 2^31 时三个 int 减法会先溢出成负数 → 旧的体量闸被击穿 →
        // 进入 "x++ 回绕成 MIN_VALUE、x <= maxX 恒真" 的死循环。
        // 这条断言**不靠"把循环跑完"**：单边闸排在两个三重循环之前，只做三次 long 比较就返回 -1，
        // 所以这里既不会迭代 2^31 次、也不会分配任何东西；真让循环跑起来，测试会当场挂死而不是失败。
        // 第二条把三边都顶到 ±2^31（体积 2^96，long 都装不下）就是为了证明"闸在乘法之前"。
        long overflowStart = System.nanoTime();
        int spanOverflow = definition.fillRegion(new BlockPos(0, 0, 0), new BlockPos(Integer.MAX_VALUE, 0, 0));
        int cubeOverflow = definition.fillRegion(
                new BlockPos(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE),
                new BlockPos(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
        long overflowMs = (System.nanoTime() - overflowStart) / 1_000_000L;
        if (spanOverflow != -1 || cubeOverflow != -1) {
            failures.add("跨度达到 Integer.MAX_VALUE 的 fill 必须立刻返回 -1（入口闸），实际 "
                    + spanOverflow + " / " + cubeOverflow);
        } else if (overflowMs > 1000L) {
            failures.add("跨度达到 Integer.MAX_VALUE 的 fill 应在入口闸直接返回，实测耗时 " + overflowMs + " ms");
        } else {
            passed++;
        }
        definition.clearRegion();
        if (definition.regionTileCount() != 0) {
            failures.add("clearRegion 应清空可部署区");
        } else {
            passed++;
        }
        // 总量上限：单次 fill 都不超限，但累计超过 MAX_REGION_TILES 时必须拒绝
        int big = definition.fillRegion(new BlockPos(0, 0, 0), new BlockPos(19, 19, 19));
        if (big != 8000) {
            failures.add("fillRegion 20x20x20 应新增 8000 格，实际 " + big);
        } else {
            passed++;
        }
        if (definition.fillRegion(new BlockPos(100, 0, 0), new BlockPos(101, 0, 99)) != -1) {
            failures.add("累计超过 " + LevelDefinition.MAX_REGION_TILES + " 格的 fill 应被拒绝(-1)");
        } else {
            passed++;
        }
        if (!definition.addRegionTile(new BlockPos(500, 0, 0))) {
            failures.add("未满时 addRegionTile 应成功");
        } else {
            passed++;
        }
        definition.clearRegion();

        definition.setSpawnPos(new BlockPos(0, 0, 0));
        definition.setGatePos(new BlockPos(10, 0, 0));
        definition.clearSpawn();
        definition.clearGate();
        if (definition.spawnPos() != null || definition.gatePos() != null) {
            failures.add("clearSpawn/clearGate 应清空红门与蓝门");
        } else {
            passed++;
        }
        return passed;
    }

    /** 生成队列直接决定"是否还有敌人没出场"，是胜利判定的前置条件，必须覆盖。 */
    private static int testSpawnQueue(List<String> failures) {
        int passed = 0;

        SpawnQueue queue = new SpawnQueue();
        if (!queue.isEmpty()) {
            failures.add("空队列应 isEmpty");
        } else {
            passed++;
        }
        queue.plan(3, 5);
        if (queue.isEmpty()) {
            failures.add("规划 3 个敌人后队列不应为空");
        } else {
            passed++;
        }
        int ticks = 0;
        int spawned = 0;
        while (!queue.isEmpty() && ticks < 200) {
            spawned += queue.tickPop();
            ticks++;
        }
        if (spawned != 3) {
            failures.add("规划 3 个敌人应生成 3 个，实际 " + spawned);
        } else {
            passed++;
        }
        if (ticks != 11) {
            failures.add("间隔 5 tick 时 3 个敌人应在 11 tick 内出场，实际 " + ticks);
        } else {
            passed++;
        }
        if (!queue.isEmpty()) {
            failures.add("生成完毕后队列应排空");
        } else {
            passed++;
        }

        SpawnQueue intervalQueue = new SpawnQueue();
        intervalQueue.plan(3, 5);
        int firstFiveTicks = 0;
        for (int i = 0; i < 5; i++) {
            firstFiveTicks += intervalQueue.tickPop();
        }
        if (firstFiveTicks != 1) {
            failures.add("首个敌人应立即出场，前 5 tick 应只生成 1 个，实际 " + firstFiveTicks);
        } else {
            passed++;
        }

        SpawnQueue appended = new SpawnQueue();
        appended.append(2);
        if (appended.tickPop() != 1 || appended.isEmpty()) {
            failures.add("append(2) 应立即出队 1 个且队列仍非空");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * 战斗骨架：伤害口径 / 圆形阻挡半径 / 目标可选性。
     * 13 条断言：原 15 条删掉格子化的 rank ×3、blockable ×2 与路径栅格化 ×1，换成 3 条圆距离断言。
     * v3 起阻挡按三维中心距判定（d² <= r²），不再按格子。
     * 这里的期望值刻意写字面量（而不是拿 resolve 当期望的"自己比自己"）：
     * 本方法就是口径的**钉桩**，写死才能发现公式被改；跨模块的断言才用相对量。
     */
    private static int testCombatRules(List<String> failures) {
        int passed = 0;

        // 1 · 物理：ATK − DEF（250 − 30）
        double physical = DamageRules.resolve(DamageKind.PHYSICAL, 250, 30, 0);
        if (physical != 220.0) {
            failures.add("物理伤害应为 ATK-DEF=220，实际 " + physical);
        } else {
            passed++;
        }
        // 2 · 物理：DEF 超过 ATK 时落到 5% 保底（250 × 0.05）
        double physicalFloor = DamageRules.resolve(DamageKind.PHYSICAL, 250, 300, 0);
        if (physicalFloor != 12.5) {
            failures.add("物理伤害遇高 DEF 应保底为 ATK×5%=12.5，实际 " + physicalFloor);
        } else {
            passed++;
        }
        // 3 · 法术：ATK × (1 − RES)（250 × 0.5）
        double arts = DamageRules.resolve(DamageKind.ARTS, 250, 0, 0.5);
        if (arts != 125.0) {
            failures.add("法术伤害应为 ATK×(1-RES)=125，实际 " + arts);
        } else {
            passed++;
        }
        // 4 · 法术：RES=1.0 时落在 5% 保底
        double artsFloor = DamageRules.resolve(DamageKind.ARTS, 250, 0, 1.0);
        if (artsFloor != 12.5) {
            failures.add("法术伤害遇 RES=1.0 应保底为 12.5，实际 " + artsFloor);
        } else {
            passed++;
        }
        // 5 · 法术：RES 超界必须钳到 1.0（不得出现负伤害）
        double artsClampedRes = DamageRules.resolve(DamageKind.ARTS, 250, 0, 2.0);
        if (artsClampedRes != 12.5) {
            failures.add("RES 应钳制到 [0,1]：res=2.0 等价于 1.0，期望 12.5，实际 " + artsClampedRes);
        } else {
            passed++;
        }
        // 6 · 真实：不吃 DEF / RES
        double trueDamage = DamageRules.resolve(DamageKind.TRUE, 250, 999, 0.9);
        if (trueDamage != 250.0) {
            failures.add("真实伤害应无视 DEF/RES 取 ATK=250，实际 " + trueDamage);
        } else {
            passed++;
        }
        // 7 · 非有限入参不得穿透（NaN 会一路写进血量，clamp 拦不住）
        double nanDamage = DamageRules.resolve(DamageKind.PHYSICAL, Double.NaN, 30, 0);
        if (nanDamage != 0.0) {
            failures.add("NaN 入参应返回 0（不得穿透），实际 " + nanDamage);
        } else {
            passed++;
        }
        // 8 · 圆距离：箱体刚好贴合（中心距 0.6 = 双方半宽 0.3 + 0.3），落在 0.7 半径内
        if (!BlockingRules.withinRadius(0.6, 0, 0, 0.7)) {
            failures.add("中心距 0.6（箱体刚好贴合）应可阻挡");
        } else {
            passed++;
        }
        // 9 · 圆距离：0.8 已超出 0.7 半径
        if (BlockingRules.withinRadius(0.8, 0, 0, 0.7)) {
            failures.add("中心距 0.8 超出 0.7 半径，不应可阻挡");
        } else {
            passed++;
        }
        // 10 · 圆距离：垂直分量参与判定——上下隔一格（dy = 1.0）在 0.7 半径下不挡
        if (BlockingRules.withinRadius(0, 1.0, 0, 0.7)) {
            failures.add("垂直差 1.0 超出 0.7 半径，跨一格不应被阻挡");
        } else {
            passed++;
        }
        // 13 · canAttack：既不阻挡又不在射程内 → 打不到
        if (TargetingRules.canAttack(false, false)) {
            failures.add("既未阻挡又不在射程内时不应可攻击");
        } else {
            passed++;
        }
        // 14 · canAttack：在射程内即可攻击（阴性/阳性都钉住，否则 SINGLE 与短路会让射程无可观测差异）
        if (!TargetingRules.canAttack(false, true)) {
            failures.add("在射程内时应可攻击");
        } else {
            passed++;
        }
        // 16 · 负 ATK：原版 actuallyHurt 是减法，负伤害会变成回血，必须在入口按 0 处理
        double negativeAtk = DamageRules.resolve(DamageKind.PHYSICAL, -10, 0, 0);
        if (negativeAtk != 0.0) {
            failures.add("负 ATK 不得产生负伤害（会变成回血），期望 0，实际 " + negativeAtk);
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * 射程格集的钉桩（7 条）：RING_3X3 是术师的基础范围（切比雪夫 ≤ 1 的整圈格）。
     * 这里把"9 个成员到底是谁"写死——格集合一旦被改成半径模型、或斜角被漏掉，
     * 表现只是"术师打不到斜角那只怪"，射程本身不会报错，只能靠断言钉住。
     * canAttack(false,false) 与 canAttack(false,true) 两条已在 testCombatRules 里钉过，此处不重复；
     * 这里补的是另一端：canAttack(true,false) —— 近战靠特例条款而不是靠射程的回归桩。
     */
    private static int testAttackRange(List<String> failures) {
        int passed = 0;
        Set<BlockPos> ring = AttackRange.RING_3X3.offsets();

        if (!ring.contains(BlockPos.ZERO)) {
            failures.add("RING_3X3 应含自身格 (0,0,0)（方舟术师范围含自己脚下）");
        } else {
            passed++;
        }

        BlockPos[] orthogonal = {
                new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0),
                new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};
        boolean orthogonalOk = true;
        for (BlockPos offset : orthogonal) {
            orthogonalOk &= ring.contains(offset);
        }
        if (!orthogonalOk) {
            failures.add("RING_3X3 应含四个正交邻格: " + ring);
        } else {
            passed++;
        }

        BlockPos[] diagonal = {
                new BlockPos(1, 0, 1), new BlockPos(1, 0, -1),
                new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1)};
        boolean diagonalOk = true;
        for (BlockPos offset : diagonal) {
            diagonalOk &= ring.contains(offset);
        }
        if (!diagonalOk) {
            failures.add("RING_3X3 应含四个斜邻格: " + ring);
        } else {
            passed++;
        }

        if (ring.size() != 9) {
            failures.add("RING_3X3 应为 3×3 全格共 9 格，实际 " + ring.size() + " 格: " + ring);
        } else {
            passed++;
        }

        // 距离 2 的格（切比雪夫 2）：范围必须到邻格为止，否则 3×3 会悄悄长成 5×5
        if (ring.contains(new BlockPos(2, 0, 0)) || ring.contains(new BlockPos(0, 0, 2))
                || ring.contains(new BlockPos(1, 0, 2)) || ring.contains(new BlockPos(2, 0, 2))) {
            failures.add("RING_3X3 不应含距离 2 的格（范围只到邻格为止）");
        } else {
            passed++;
        }

        boolean singleInsideRing = true;
        for (BlockPos offset : AttackRange.SINGLE.offsets()) {
            singleInsideRing &= ring.contains(offset);
        }
        if (!singleInsideRing) {
            failures.add("SINGLE 必须是 RING_3X3 的子集（同族射程定义，不允许各自漂移）");
        } else {
            passed++;
        }

        // 近战特例条款的回归桩：被自己阻挡 = 贴身，射程不覆盖也必须能打
        // （SINGLE 干员挡下的敌人正落在相邻格，inRange 恒为 false，全靠这条短路）
        if (!TargetingRules.canAttack(true, false)) {
            failures.add("被自己阻挡的敌人必须可攻击（blockedBySelf || inRange 的短路条款，近战全靠它）");
        } else {
            passed++;
        }

        return passed;
    }

    /** 普攻 B 管线：命中形状、候选排序、伤害包、攻击结果语义。 */
    private static int testAttackPipeline(List<String> failures) {
        int passed = 0;

        HitShape square = HitShape.SQUARE_3X3;
        if (!square.contains(BlockPos.ZERO) || !square.contains(new BlockPos(1, 0, 1))
                || !square.contains(new BlockPos(-1, 0, -1)) || square.offsets().size() != 9) {
            failures.add("HitShape.SQUARE_3X3 应含中心与 8 个邻格，共 9 格");
        } else {
            passed++;
        }
        if (square.contains(new BlockPos(2, 0, 0)) || square.contains(new BlockPos(0, 1, 0))) {
            failures.add("HitShape.SQUARE_3X3 不应含距离 2 或竖直偏移");
        } else {
            passed++;
        }
        if (!HitShape.SINGLE.contains(BlockPos.ZERO) || HitShape.SINGLE.contains(new BlockPos(1, 0, 0))) {
            failures.add("HitShape.SINGLE 应只含中心格");
        } else {
            passed++;
        }

        UUID blockedId = UUID.randomUUID();
        UUID nearId = UUID.randomUUID();
        UUID farId = UUID.randomUUID();
        TargetSelector.Candidate blocked = new TargetSelector.Candidate(blockedId, true, 100.0);
        TargetSelector.Candidate near = new TargetSelector.Candidate(nearId, false, 1.0);
        TargetSelector.Candidate far = new TargetSelector.Candidate(farId, false, 9.0);
        TargetSelector.Candidate selected = TargetSelector.selectPrimary(List.of(near, blocked, far)).orElseThrow();
        if (!selected.uuid().equals(blockedId)) {
            failures.add("TargetSelector 应优先选择 blockedBySelf 的目标，而不是距离更近的目标");
        } else {
            passed++;
        }
        TargetSelector.Candidate nearest = TargetSelector.selectPrimary(List.of(far, near)).orElseThrow();
        if (!nearest.uuid().equals(nearId)) {
            failures.add("TargetSelector 无阻挡目标时应选择到蓝门距离最短者");
        } else {
            passed++;
        }
        TargetSelector.Candidate firstTie = new TargetSelector.Candidate(UUID.randomUUID(), false, 4.0);
        TargetSelector.Candidate secondTie = new TargetSelector.Candidate(UUID.randomUUID(), false, 4.0);
        TargetSelector.Candidate tie = TargetSelector.selectPrimary(List.of(firstTie, secondTie)).orElseThrow();
        if (!tie.uuid().equals(firstTie.uuid())) {
            failures.add("TargetSelector 同优先级应保持输入顺序（稳定选择）");
        } else {
            passed++;
        }
        if (TargetSelector.selectPrimary(List.of()).isPresent()) {
            failures.add("TargetSelector 空候选应返回空");
        } else {
            passed++;
        }

        AttackOutcome none = AttackOutcome.notExecuted();
        if (none.executed() || none.applied() || none.hitCount() != 0 || none.damageDealt() != 0.0) {
            failures.add("AttackOutcome.notExecuted 应全为 false/0");
        } else {
            passed++;
        }
        AttackOutcome zeroDamage = AttackOutcome.single(false, 0.0);
        if (!zeroDamage.executed() || zeroDamage.applied() || zeroDamage.hitCount() != 0) {
            failures.add("AttackOutcome.single：已执行但没命中时 executed=true/applied=false");
        } else {
            passed++;
        }
        AttackOutcome splash = new AttackOutcome(true, true, 3, 12.5);
        if (!splash.executed() || !splash.applied() || splash.hitCount() != 3 || splash.damageDealt() != 12.5) {
            failures.add("AttackOutcome 溅射结果字段应原样保存");
        } else {
            passed++;
        }

        AttackSpec single = AttackSpec.single(AttackRange.SINGLE, DamageKind.PHYSICAL);
        if (single.pattern() != AttackPattern.SINGLE || single.damage().attackType() != AttackType.NORMAL
                || single.damage().element() != ElementType.NONE) {
            failures.add("AttackSpec.single 应为 SINGLE/NORMAL/NONE");
        } else {
            passed++;
        }
        AttackSpec splashSpec = AttackSpec.splash(AttackRange.RING_3X3, DamageKind.ARTS);
        if (splashSpec.pattern() != AttackPattern.SPLASH || splashSpec.damage().attackType() != AttackType.SPLASH
                || splashSpec.splashShape() != HitShape.SQUARE_3X3 || splashSpec.splashFalloff() != 1.0) {
            failures.add("AttackSpec.splash 应为 SPLASH/3x3/100% 默认");
        } else {
            passed++;
        }
        CombatProfile profile = CombatProfile.splash(AttackRange.RING_3X3, DamageKind.ARTS);
        if (profile.basicAttack().pattern() != AttackPattern.SPLASH
                || profile.basicAttack().damage().kind() != DamageKind.ARTS) {
            failures.add("CombatProfile.splash 应保留基础普攻模式与伤害类型");
        } else {
            passed++;
        }
        DamagePacket packet = DamagePacket.normal(DamageKind.TRUE);
        if (packet.kind() != DamageKind.TRUE || !packet.canKill() || packet.isEnvironment()
                || packet.element() != ElementType.NONE) {
            failures.add("DamagePacket.normal 默认应可致死、非环境、无元素");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * Step D 数据层：槽位状态机与卡组规则的纯逻辑（11 条）。
     * 这里钉的是**判定顺序**（空槽 → 在场 → 冷却 → 上限）与**冷却的 0 边界**——
     * 两者一旦写反，D-2 接上 DeployService 后的表现是"被拒但原因不对"或"槽位永久卡死"。
     */
    /** 运行期攻击修正契约：范围扩展、模式/伤害/链术参数保持。 */
    private static int testAttackModifier(List<String> failures) {
        int passed = 0;

        AttackRange expanded = AttackRange.SINGLE.expanded(1);
        if (expanded.offsets().size() != 9 || !expanded.contains(new BlockPos(1, 0, 1))
                || expanded.contains(new BlockPos(2, 0, 0))) {
            failures.add("AttackRange.SINGLE + 1 应变成水平 3×3（9 格），不含距离 2");
        } else {
            passed++;
        }
        AttackRange ringPlus = AttackRange.RING_3X3.expanded(1);
        if (ringPlus.offsets().size() != 25 || !ringPlus.contains(new BlockPos(2, 0, 2))
                || ringPlus.contains(new BlockPos(3, 0, 0))) {
            failures.add("AttackRange.RING_3X3 + 1 应变成水平 5×5（25 格），不含距离 3");
        } else {
            passed++;
        }

        AttackSpec base = AttackSpec.single(AttackRange.SINGLE, DamageKind.PHYSICAL);
        AttackSpec modified = new RangeBonusModifier(1).apply(base);
        if (!modified.range().contains(new BlockPos(1, 0, 0))
                || modified.pattern() != AttackPattern.SINGLE
                || modified.damage().kind() != DamageKind.PHYSICAL) {
            failures.add("RangeBonusModifier 应扩展范围并保留模式/伤害类型");
        } else {
            passed++;
        }

        ChainSpec chain = new ChainSpec(2, 2.0, 1.0);
        AttackSpec chainBase = AttackSpec.chain(AttackRange.RING_3X3, DamageKind.ARTS, chain);
        AttackSpec chainModified = new RangeBonusModifier(1).apply(chainBase);
        if (chainModified.pattern() != AttackPattern.CHAIN
                || chainModified.chain().maxJumps() != 2
                || !chainModified.range().contains(new BlockPos(2, 0, 0))) {
            failures.add("RangeBonusModifier 不应丢掉链术模式/ChainSpec");
        } else {
            passed++;
        }

        if (!new RangeBonusModifier(0).apply(base).range().equals(base.range())) {
            failures.add("RangeBonusModifier(0) 应保持原范围");
        } else {
            passed++;
        }

        AttackSpec splashBase = AttackSpec.splash(AttackRange.RING_3X3, DamageKind.ARTS);
        AttackSpec splashModified = new RangeBonusModifier(1).apply(splashBase);
        if (splashModified.pattern() != AttackPattern.SPLASH
                || !splashModified.splashShape().equals(splashBase.splashShape())
                || splashModified.splashFalloff() != splashBase.splashFalloff()) {
            failures.add("RangeBonusModifier 应保留 SPLASH 的形状与衰减");
        } else {
            passed++;
        }
        if (base.range().offsets().size() != 1) {
            failures.add("RangeBonusModifier 不应修改基础 AttackSpec");
        } else {
            passed++;
        }
        if (new RangeBonusModifier(2).apply(base).range().offsets().size() != 25) {
            failures.add("RangeBonusModifier(2) 应把 SINGLE 扩成水平 5×5");
        } else {
            passed++;
        }
        AttackRange nonZeroY = AttackRange.of(Set.of(new BlockPos(0, 1, 0)));
        AttackRange nonZeroYExpanded = nonZeroY.expanded(1);
        if (!nonZeroYExpanded.contains(new BlockPos(1, 1, 1))
                || nonZeroYExpanded.contains(new BlockPos(1, 0, 1))) {
            failures.add("AttackRange.expanded 应保留 Y 偏移，不跨层扩展");
        } else {
            passed++;
        }
        AttackSpec twice = new RangeBonusModifier(1).apply(new RangeBonusModifier(1).apply(base));
        if (twice.range().offsets().size() != 25) {
            failures.add("多个 RangeBonusModifier 应按顺序叠加（SINGLE +1 +1 = 5×5）");
        } else {
            passed++;
        }
        if (!base.withRange(AttackRange.RING_3X3).range().equals(AttackRange.RING_3X3)
                || base.withRange(AttackRange.RING_3X3).pattern() != AttackPattern.SINGLE) {
            failures.add("AttackSpec.withRange 应只换范围并保留模式");
        } else {
            passed++;
        }

        boolean negativeAmountThrown = false;
        try {
            new RangeBonusModifier(-1);
        } catch (IllegalArgumentException expected) {
            negativeAmountThrown = true;
        }
        if (!negativeAmountThrown) {
            failures.add("RangeBonusModifier 负 amount 应抛 IllegalArgumentException");
        } else {
            passed++;
        }
        boolean negativeRadiusThrown = false;
        try {
            AttackRange.SINGLE.expanded(-1);
        } catch (IllegalArgumentException expected) {
            negativeRadiusThrown = true;
        }
        if (!negativeRadiusThrown) {
            failures.add("AttackRange.expanded 负 radius 应抛 IllegalArgumentException");
        } else {
            passed++;
        }
        boolean nullBaseThrown = false;
        try {
            new RangeBonusModifier(1).apply(null);
        } catch (RuntimeException expected) {
            nullBaseThrown = true;
        }
        if (!nullBaseThrown) {
            failures.add("RangeBonusModifier.apply(null) 应拒绝");
        } else {
            passed++;
        }
        return passed;
    }

    /** 链术纯逻辑：目标半径、最近目标、未命中排除、tie、AttackSpec 接线。 */
    private static int testChainRules(List<String> failures) {
        int passed = 0;

        if (ChainSpec.NONE.enabled() || ChainSpec.NONE.maxJumps() != 0) {
            failures.add("ChainSpec.NONE 必须是未启用占位值");
        } else {
            passed++;
        }
        ChainSpec chainSpec = new ChainSpec(2, 2.0, 0.8);
        if (!chainSpec.enabled() || chainSpec.maxJumps() != 2
                || chainSpec.jumpRadius() != 2.0 || chainSpec.jumpFalloff() != 0.8) {
            failures.add("ChainSpec 应保留 maxJumps/jumpRadius/jumpFalloff");
        } else {
            passed++;
        }

        UUID nearId = UUID.randomUUID();
        UUID farId = UUID.randomUUID();
        ChainRules.Candidate near = new ChainRules.Candidate(nearId, new BlockPos(1, 0, 0), 9.0);
        ChainRules.Candidate far = new ChainRules.Candidate(farId, new BlockPos(3, 0, 0), 1.0);
        ChainRules.Candidate selected = ChainRules.nextTarget(List.of(far, near), BlockPos.ZERO, 2.0, Set.of()).orElseThrow();
        if (!selected.uuid().equals(nearId)) {
            failures.add("ChainRules 应在半径内选择最近目标，而不是选蓝门更近的远处目标");
        } else {
            passed++;
        }
        if (ChainRules.nextTarget(List.of(far), BlockPos.ZERO, 2.0, Set.of()).isPresent()) {
            failures.add("ChainRules 不应选择半径外的目标");
        } else {
            passed++;
        }
        ChainRules.Candidate boundary = new ChainRules.Candidate(UUID.randomUUID(), new BlockPos(2, 0, 0), 0.0);
        if (ChainRules.nextTarget(List.of(boundary), BlockPos.ZERO, 2.0, Set.of()).isEmpty()) {
            failures.add("ChainRules 半径边界（=2）应包含目标");
        } else {
            passed++;
        }
        if (ChainRules.nextTarget(List.of(near), BlockPos.ZERO, 2.0, Set.of(nearId)).isPresent()) {
            failures.add("ChainRules 不应重复选择已命中目标");
        } else {
            passed++;
        }

        UUID tieA = UUID.randomUUID();
        UUID tieB = UUID.randomUUID();
        ChainRules.Candidate a = new ChainRules.Candidate(tieA, new BlockPos(1, 0, 0), 10.0);
        ChainRules.Candidate b = new ChainRules.Candidate(tieB, new BlockPos(-1, 0, 0), 5.0);
        ChainRules.Candidate tie = ChainRules.nextTarget(List.of(a, b), BlockPos.ZERO, 2.0, Set.of()).orElseThrow();
        if (!tie.uuid().equals(tieB)) {
            failures.add("ChainRules 同距离时应按到蓝门距离选择更近者");
        } else {
            passed++;
        }
        UUID firstId = UUID.randomUUID();
        UUID secondId = UUID.randomUUID();
        ChainRules.Candidate first = new ChainRules.Candidate(firstId, new BlockPos(1, 0, 0), 5.0);
        ChainRules.Candidate second = new ChainRules.Candidate(secondId, new BlockPos(-1, 0, 0), 5.0);
        ChainRules.Candidate stable = ChainRules.nextTarget(List.of(first, second), BlockPos.ZERO, 2.0, Set.of()).orElseThrow();
        if (!stable.uuid().equals(firstId)) {
            failures.add("ChainRules 同距离同蓝门距离应保持输入顺序");
        } else {
            passed++;
        }

        AttackSpec chainAttack = AttackSpec.chain(AttackRange.RING_3X3, DamageKind.ARTS, chainSpec);
        if (chainAttack.pattern() != AttackPattern.CHAIN
                || chainAttack.chain().maxJumps() != 2
                || chainAttack.damage().kind() != DamageKind.ARTS) {
            failures.add("AttackSpec.chain 应保留 CHAIN 模式、ChainSpec 与伤害类型");
        } else {
            passed++;
        }
        return passed;
    }

    /** ALL_BLOCKED：只选 blockedBySelf，按蓝门距离升序，同距保输入序。 */
    private static int testAllBlocked(List<String> failures) {
        int passed = 0;
        UUID nearId = UUID.randomUUID();
        UUID midId = UUID.randomUUID();
        UUID farId = UUID.randomUUID();
        UUID freeId = UUID.randomUUID();
        TargetSelector.Candidate near = new TargetSelector.Candidate(nearId, true, 1.0);
        TargetSelector.Candidate mid = new TargetSelector.Candidate(midId, true, 5.0);
        TargetSelector.Candidate far = new TargetSelector.Candidate(farId, true, 10.0);
        TargetSelector.Candidate free = new TargetSelector.Candidate(freeId, false, 0.0);
        List<TargetSelector.Candidate> selected = TargetSelector.selectAllBlocked(List.of(far, free, mid, near));
        if (selected.size() != 3 || !selected.get(0).uuid().equals(nearId)
                || !selected.get(1).uuid().equals(midId) || !selected.get(2).uuid().equals(farId)) {
            failures.add("TargetSelector.selectAllBlocked 应过滤未阻挡并按蓝门距离升序");
        } else {
            passed++;
        }
        if (!TargetSelector.selectAllBlocked(List.of(free)).isEmpty()) {
            failures.add("TargetSelector.selectAllBlocked 无阻挡目标时应返回空");
        } else {
            passed++;
        }
        UUID aId = UUID.randomUUID();
        UUID bId = UUID.randomUUID();
        TargetSelector.Candidate a = new TargetSelector.Candidate(aId, true, 4.0);
        TargetSelector.Candidate b = new TargetSelector.Candidate(bId, true, 4.0);
        List<TargetSelector.Candidate> tied = TargetSelector.selectAllBlocked(List.of(a, b));
        if (tied.size() != 2 || !tied.get(0).uuid().equals(aId) || !tied.get(1).uuid().equals(bId)) {
            failures.add("TargetSelector.selectAllBlocked 同距应保持输入顺序");
        } else {
            passed++;
        }

        AttackSpec allBlocked = AttackSpec.allBlocked(AttackRange.SINGLE, DamageKind.PHYSICAL);
        if (allBlocked.pattern() != AttackPattern.ALL_BLOCKED
                || allBlocked.damage().kind() != DamageKind.PHYSICAL
                || allBlocked.chain().enabled()) {
            failures.add("AttackSpec.allBlocked 应为 ALL_BLOCKED/PHYSICAL/无链术");
        } else {
            passed++;
        }
        CombatProfile profile = CombatProfile.allBlocked(AttackRange.SINGLE, DamageKind.PHYSICAL);
        if (profile.basicAttack().pattern() != AttackPattern.ALL_BLOCKED) {
            failures.add("CombatProfile.allBlocked 应保留 ALL_BLOCKED");
        } else {
            passed++;
        }
        return passed;
    }

    private static int testSlotAndDeckRules(List<String> failures) {
        int passed = 0;

        Deck empty = new Deck(Deck.DEFAULT_SLOT_COUNT);
        boolean allReady = true;
        for (int slot = 0; slot < empty.slotCount(); slot++) {
            if (!empty.slotState(slot).isReady() || empty.hasDefId(slot)) {
                allReady = false;
            }
        }
        if (empty.slotCount() != 12 || !allReady) {
            failures.add("Deck 构造应补齐 12 个 READY 空槽（槽位默认值见决策 D3）");
        } else {
            passed++;
        }

        UUID onFieldEntity = UUID.randomUUID();
        SlotState onFieldState = SlotState.onField(onFieldEntity);
        SlotState clampedCooldown = SlotState.cooldown(-5);
        SlotState readyState = SlotState.ready();
        boolean stateOk = onFieldState.isOnField() && onFieldEntity.equals(onFieldState.entityId())
                && clampedCooldown.isCooldown() && clampedCooldown.remainingTicks() == 0
                && clampedCooldown.entityId() == null
                && readyState.isReady() && readyState.entityId() == null && readyState.remainingTicks() == 0
                && onFieldState.equals(SlotState.onField(onFieldEntity))
                && !onFieldState.equals(readyState);
        if (!stateOk) {
            failures.add("SlotState 工厂应规范化：ON_FIELD 带实体 UUID、冷却钳到 >= 0、READY 不带实体，且是值语义");
        } else {
            passed++;
        }

        Deck deck = new Deck(4);
        deck.setDefId(0, "op_guard");
        deck.setDefId(2, "op_guard");
        deck.setDefId(3, "op_guard");
        deck.setSlotState(2, SlotState.onField(UUID.randomUUID()));
        deck.setSlotState(3, SlotState.cooldown(40));

        if (DeckRules.checkDeploy(deck, 1, 0, 4) != DeployResult.SLOT_EMPTY
                || DeckRules.checkDeploy(deck, 99, 0, 4) != DeployResult.SLOT_EMPTY) {
            failures.add("checkDeploy：空槽（含越界槽位号）应返回 SLOT_EMPTY");
        } else {
            passed++;
        }
        if (DeckRules.checkDeploy(deck, 0, 0, 4) != DeployResult.SUCCESS) {
            failures.add("checkDeploy：槽位 READY 且有干员应返回 SUCCESS");
        } else {
            passed++;
        }
        // 顺序钉桩：槽位在场先于在场上限，否则"上限挡住了、槽位也还占着"会被报成 DEPLOY_LIMIT
        if (DeckRules.checkDeploy(deck, 2, 0, 4) != DeployResult.SLOT_ON_FIELD
                || DeckRules.checkDeploy(deck, 2, 4, 4) != DeployResult.SLOT_ON_FIELD) {
            failures.add("checkDeploy：槽位 ON_FIELD 应返回 SLOT_ON_FIELD，且优先于在场上限判定");
        } else {
            passed++;
        }
        if (DeckRules.checkDeploy(deck, 3, 0, 4) != DeployResult.SLOT_COOLDOWN) {
            failures.add("checkDeploy：槽位 COOLDOWN 应返回 SLOT_COOLDOWN");
        } else {
            passed++;
        }
        if (DeckRules.checkDeploy(deck, 0, 4, 4) != DeployResult.DEPLOY_LIMIT
                || DeckRules.checkDeploy(deck, 0, 3, 4) != DeployResult.SUCCESS) {
            failures.add("checkDeploy：在场数达到上限应返回 DEPLOY_LIMIT，未达上限返回 SUCCESS");
        } else {
            passed++;
        }

        Deck left = new Deck(2);
        left.setDefId(0, "op_guard");
        DeckRules.onOperatorLeft(left, 0, 200);
        SlotState cooled = left.slotState(0);
        if (!cooled.isCooldown() || cooled.remainingTicks() != 200 || !"op_guard".equals(left.defIdAt(0))) {
            failures.add("onOperatorLeft 应让槽位进 COOLDOWN(剩余=再部署时长) 且保留卡组内容");
        } else {
            passed++;
        }

        Deck ticking = new Deck(3);
        ticking.setDefId(1, "op_guard");
        ticking.setSlotState(0, SlotState.cooldown(2));
        UUID tickingEntity = UUID.randomUUID();
        ticking.setSlotState(2, SlotState.onField(tickingEntity));
        boolean changed = DeckRules.tickCooldowns(ticking);
        if (!changed || !ticking.slotState(0).isCooldown() || ticking.slotState(0).remainingTicks() != 1
                || !ticking.slotState(1).isReady()
                || !ticking.slotState(2).isOnField() || !tickingEntity.equals(ticking.slotState(2).entityId())) {
            failures.add("tickCooldowns 只应递减 COOLDOWN（2 -> 1），READY/ON_FIELD 原样");
        } else {
            passed++;
        }
        // 边界：剩余 1 tick 必须归零回 READY（停在 COOLDOWN(0) 就等于槽位永久不可部署）
        boolean finished = DeckRules.tickCooldowns(ticking);
        if (!finished || !ticking.slotState(0).isReady() || DeckRules.tickCooldowns(ticking)) {
            failures.add("tickCooldowns：剩余 1 tick 应直接回 READY，且没有冷却槽位时返回 false");
        } else {
            passed++;
        }

        Deck reset = new Deck(2);
        reset.setDefId(0, "op_guard");
        reset.setDefId(1, "op_archer");
        reset.setSlotState(0, SlotState.cooldown(50));
        reset.setSlotState(1, SlotState.onField(UUID.randomUUID()));
        DeckRules.resetSlots(reset);
        if (!reset.slotState(0).isReady() || !reset.slotState(1).isReady()
                || !"op_guard".equals(reset.defIdAt(0)) || !"op_archer".equals(reset.defIdAt(1))) {
            failures.add("resetSlots 应把槽位全部回 READY 并保留卡组内容（B-5）");
        } else {
            passed++;
        }

        // D-2：关卡级在场上限是覆盖项，手改成 0/负数时必须一律拒绝（DeckRules 文档承诺"<= 0 按 0 处理"）
        Deck limitDeck = new Deck(1);
        limitDeck.setDefId(0, "op_guard");
        if (DeckRules.checkDeploy(limitDeck, 0, 0, 0) != DeployResult.DEPLOY_LIMIT
                || DeckRules.checkDeploy(limitDeck, 0, 0, -3) != DeployResult.DEPLOY_LIMIT) {
            failures.add("checkDeploy：在场上限 <= 0 应按 0 处理，一律返回 DEPLOY_LIMIT");
        } else {
            passed++;
        }

        // D-2：再部署时长取到 0/负数（定义写错）时，槽位必须在下一次 tick 就回 READY，不能永久停在 COOLDOWN(0)
        Deck zeroCooldown = new Deck(2);
        zeroCooldown.setDefId(0, "op_guard");
        zeroCooldown.setDefId(1, "op_guard");
        DeckRules.onOperatorLeft(zeroCooldown, 0, 0);
        DeckRules.onOperatorLeft(zeroCooldown, 1, -5);
        boolean zeroIsCooldown = zeroCooldown.slotState(0).isCooldown() && zeroCooldown.slotState(0).remainingTicks() == 0
                && zeroCooldown.slotState(1).isCooldown() && zeroCooldown.slotState(1).remainingTicks() == 0;
        boolean zeroTicked = DeckRules.tickCooldowns(zeroCooldown);
        if (!zeroIsCooldown || !zeroTicked || !zeroCooldown.slotState(0).isReady() || !zeroCooldown.slotState(1).isReady()) {
            failures.add("onOperatorLeft：再部署时长 <= 0 应停在 COOLDOWN(0)，下一次 tickCooldowns 必须归零为 READY");
        } else {
            passed++;
        }

        // D-2：空槽（defId 为空）必须优先于残留的槽位状态——卡组改过之后槽位状态可能还没跟上
        Deck clearedSlot = new Deck(1);
        clearedSlot.setSlotState(0, SlotState.onField(UUID.randomUUID()));
        if (DeckRules.checkDeploy(clearedSlot, 0, 0, 4) != DeployResult.SLOT_EMPTY) {
            failures.add("checkDeploy：空槽应优先返回 SLOT_EMPTY，不能被残留的 ON_FIELD 抢走");
        } else {
            passed++;
        }

        // D-2：部署路径只在 checkDeploy 通过后才写槽位状态，越界写必须抛而不是静默越界
        boolean outOfRangeThrown = false;
        try {
            clearedSlot.setSlotState(9, SlotState.ready());
        } catch (IllegalArgumentException expected) {
            outOfRangeThrown = true;
        }
        if (!outOfRangeThrown) {
            failures.add("Deck.setSlotState：越界槽位号应抛 IllegalArgumentException");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * Step D 命令与物品面（D-3）：选中槽位的循环、卡组编辑时机、清空语义（5 条）。
     *
     * <p>这里钉的是两处"错一格就难查"的边界：潜行右键循环的**末端环绕**（0→1→…→N-1→0），
     * 以及**编辑时机**（作战中能改卡组 == 凭空换人）。二者都在纯逻辑层，故可无游戏自测。
     */
    private static int testDeckSelectionAndEditGate(List<String> failures) {
        int passed = 0;

        // 1 · 循环推进一格
        if (DeckRules.nextSlot(0, 12) != 1 || DeckRules.nextSlot(5, 12) != 6) {
            failures.add("nextSlot 应把槽位推进一格（0->1、5->6）");
        } else {
            passed++;
        }

        // 2 · 末端环绕：最后一个槽位回 0；只有 1 个槽位时恒为 0
        if (DeckRules.nextSlot(11, 12) != 0 || DeckRules.nextSlot(0, 1) != 0) {
            failures.add("nextSlot 应在末端环绕回 0（N-1->0，单槽位恒为 0）");
        } else {
            passed++;
        }

        // 3 · 退化/脏数据：槽位数 < 1 返回 0；负槽位归位到 [0, N-1]（floorMod 而非 %）
        if (DeckRules.nextSlot(3, 0) != 0 || DeckRules.nextSlot(-1, 12) != 0 || DeckRules.nextSlot(-13, 12) != 0) {
            failures.add("nextSlot：槽位数 < 1 应返回 0，负槽位应归位到 [0, N-1]");
        } else {
            passed++;
        }

        // 4 · 编辑时机（决策 E3/E4）：仅 IDLE 可改，RUNNING/PAUSED 与已结束状态一律锁定
        if (!LevelState.IDLE.canEditDeck() || LevelState.RUNNING.canEditDeck()
                || LevelState.PAUSED.canEditDeck() || LevelState.VICTORY.canEditDeck()
                || LevelState.DEFEAT.canEditDeck()) {
            failures.add("canEditDeck 只应对 IDLE 为真（RUNNING/PAUSED 必须锁定）");
        } else {
            passed++;
        }

        // 5 · /ap deck clear 的语义：置空 defId 后槽位无干员，槽位状态原样不动，
        //     且 checkDeploy 优先报 SLOT_EMPTY（残留的 ON_FIELD 不能抢走"空槽"这个原因）
        Deck cleared = new Deck(2);
        cleared.setDefId(0, "op_guard");
        cleared.setDefId(0, "");
        UUID clearedEntity = UUID.randomUUID();
        cleared.setSlotState(1, SlotState.onField(clearedEntity));
        cleared.setDefId(1, "");
        if (cleared.hasDefId(0) || !cleared.defIdAt(0).isEmpty()
                || cleared.hasDefId(1) || !cleared.defIdAt(1).isEmpty()
                || !clearedEntity.equals(cleared.slotState(1).entityId())
                || DeckRules.checkDeploy(cleared, 1, 0, 4) != DeployResult.SLOT_EMPTY) {
            failures.add("deck clear：置空 defId 后应无干员、槽位状态不动，checkDeploy 应优先报 SLOT_EMPTY");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * Step D 网络面（D-4）：`DEPLOY_RESULT` 的剩余冷却哨兵（4 条）。
     *
     * <p>客户端只展示、不校验，所以剩余冷却必须是**读出来的**而不是客户端自己推的：
     * 这条链路唯一的纯函数就是 {@link DeckRules#cooldownRemaining}。它把"不适用"钉成 -1——
     * 若写成 0，UI 会把"冷却刚好归零"与"这个字段没意义"混成一种显示。
     */
    private static int testDeckCooldownReport(List<String> failures) {
        int passed = 0;

        // 1 · 冷却中：如实给出剩余 tick（不换算、不四舍五入）
        Deck deck = new Deck(3);
        deck.setDefId(0, "op_guard");
        deck.setDefId(1, "op_guard");
        deck.setSlotState(0, SlotState.cooldown(40));
        deck.setSlotState(1, SlotState.onField(UUID.randomUUID()));
        if (DeckRules.cooldownRemaining(deck, 0) != 40) {
            failures.add("cooldownRemaining：COOLDOWN(40) 应返回剩余 40");
        } else {
            passed++;
        }

        // 2 · READY / ON_FIELD 都不是"冷却"：必须返回 -1，不能返回 0
        if (DeckRules.cooldownRemaining(deck, 2) != -1 || DeckRules.cooldownRemaining(deck, 1) != -1) {
            failures.add("cooldownRemaining：READY/ON_FIELD 应返回 -1（0 会与冷却归零同形）");
        } else {
            passed++;
        }

        // 3 · 越界槽位号（网络来的 slot 在范围校验之前的兜底）：给 -1，不抛
        if (DeckRules.cooldownRemaining(deck, -1) != -1 || DeckRules.cooldownRemaining(deck, 99) != -1) {
            failures.add("cooldownRemaining：越界槽位号应返回 -1 而不是抛异常");
        } else {
            passed++;
        }

        // 4 · 归零路径：剩余 1 tick 报 1，走下 tickCooldowns 回 READY 后必须变成 -1
        Deck ticking = new Deck(1);
        ticking.setDefId(0, "op_guard");
        DeckRules.onOperatorLeft(ticking, 0, 1);
        boolean reportedOne = DeckRules.cooldownRemaining(ticking, 0) == 1;
        DeckRules.tickCooldowns(ticking);
        if (!reportedOne || DeckRules.cooldownRemaining(ticking, 0) != -1) {
            failures.add("cooldownRemaining：归零前应报 1，回 READY 后应报 -1");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * 部署 UI 数据面：卡组镜像的字符串编解码（{@link DeckCodec}）。
     *
     * <p>schema 13 把格式改成<b>固定 6 段</b>（{@code slot:defId:state:cooldown:cost:skill}），旧 5/4/3 段兼容，所以第 1/2/3/4/5/6 条
     * 形状断言跟着改（只改格式、不降语义），并按新协议补 5 条：旧 3 段 / 旧 4 段仍能解且 cost=0、
     * 负 cost 钳 0、非数字 cost 归 0 但整格保留、空槽 encode 不查表恒 0。合计 22 条。
     * 容错条目都是网络与手改数据能真的送来的坏形状。
     */
    private static int testDeckCodec(List<String> failures) {
        int passed = 0;
        // 费用查表在服务端调用点注入（battle 不依赖定义表，见 DeckCodec 类注释）：测试侧用与 Definitions
        // 同价的 10 / 12，未知 defId 与空槽一律 0 —— 与生产侧 orElse(0) 同口径。
        ToIntFunction<String> costs = defId -> switch (defId) {
            case "operator_guard" -> 10;
            case "operator_caster" -> 12;
            default -> 0;
        };

        // 1 · 三槽往返：空槽 + READY + COOLDOWN(120)，编码形状必须逐段对上（schema 13 固定 6 段）
        Deck deck = new Deck(3);
        deck.setDefId(1, "operator_guard");
        deck.setSkillId(1, "debug_range_up");
        deck.setDefId(2, "operator_caster");
        deck.setSlotState(2, SlotState.cooldown(120));
        String encoded = DeckCodec.encode(deck, costs);
        if (!"0::READY:0:0:|1:operator_guard:READY:0:10:debug_range_up|2:operator_caster:COOLDOWN:120:12:".equals(encoded)) {
            failures.add("DeckCodec.encode：三槽 6 段编码不符，实际 " + encoded);
        } else {
            passed++;
        }

        // 2 · 同一条串解回来必须逐字段一致（record 的结构相等：槽号 / defId / 三态 / 冷却 / 费用一起比）
        List<DeckCodec.SlotView> expected = List.of(
                new DeckCodec.SlotView(0, "", SlotState.Kind.READY, 0, 0, ""),
                new DeckCodec.SlotView(1, "operator_guard", SlotState.Kind.READY, 0, 10, "debug_range_up"),
                new DeckCodec.SlotView(2, "operator_caster", SlotState.Kind.COOLDOWN, 120, 12, ""));
        if (!expected.equals(DeckCodec.decode(encoded))) {
            failures.add("DeckCodec.decode：三槽往返应与 encode 结果逐字段一致，实际 " + DeckCodec.decode(encoded));
        } else {
            passed++;
        }

        // 3 · ON_FIELD 也写满 6 段：冷却段恒存在（写 0），费用照常带上，技能为空
        Deck onField = new Deck(1);
        onField.setDefId(0, "operator_guard");
        onField.setSlotState(0, SlotState.onField(UUID.randomUUID()));
        String onFieldEncoded = DeckCodec.encode(onField, costs);
        if (!"0:operator_guard:ON_FIELD:0:10:".equals(onFieldEncoded)) {
            failures.add("DeckCodec.encode：ON_FIELD 应写满 6 段（冷却段为 0）且费用为 10，实际 " + onFieldEncoded);
        } else {
            passed++;
        }

        // 4 · ON_FIELD 解回来是在场状态、冷却恒 0、费用照常
        List<DeckCodec.SlotView> onFieldViews = DeckCodec.decode(onFieldEncoded);
        if (onFieldViews.size() != 1 || onFieldViews.get(0).kind() != SlotState.Kind.ON_FIELD
                || onFieldViews.get(0).cooldownTicks() != 0 || onFieldViews.get(0).cost() != 10) {
            failures.add("DeckCodec.decode：ON_FIELD 应解出在场状态、冷却 0、费用 10，实际 " + onFieldViews);
        } else {
            passed++;
        }

        // 5 · 12 槽全空：编码是 12 段（11 个分隔符 + 首尾形状）
        Deck emptyDeck = new Deck(Deck.DEFAULT_SLOT_COUNT);
        String emptyEncoded = DeckCodec.encode(emptyDeck, costs);
        long separators = emptyEncoded.chars().filter(c -> c == '|').count();
        if (separators != Deck.DEFAULT_SLOT_COUNT - 1L
                || !emptyEncoded.startsWith("0::READY:0:0:|") || !emptyEncoded.endsWith("|11::READY:0:0:")) {
            failures.add("DeckCodec.encode：12 槽全空应是 12 段 0::READY:0:0:..11::READY:0:0:，实际 " + emptyEncoded);
        } else {
            passed++;
        }

        // 6 · 12 槽全空：解回来是 12 条按 0..11 排列的空槽 READY（UI 画满 12 张卡的前提）
        List<DeckCodec.SlotView> emptyViews = DeckCodec.decode(emptyEncoded);
        boolean allEmpty = emptyViews.size() == Deck.DEFAULT_SLOT_COUNT;
        for (int slot = 0; allEmpty && slot < emptyViews.size(); slot++) {
            DeckCodec.SlotView view = emptyViews.get(slot);
            allEmpty = view.slot() == slot && view.defId().isEmpty() && view.kind() == SlotState.Kind.READY
                    && view.cooldownTicks() == 0 && view.cost() == 0;
        }
        if (!allEmpty) {
            failures.add("DeckCodec.decode：12 槽全空应是 12 条按 0..11 排列的空槽 READY，实际 " + emptyViews);
        } else {
            passed++;
        }

        // 7 · 空串：空列表，不抛
        if (!DeckCodec.decode("").isEmpty()) {
            failures.add("DeckCodec.decode：空串应解出空列表");
        } else {
            passed++;
        }

        // 8 · null：空列表，不抛
        if (!DeckCodec.decode(null).isEmpty()) {
            failures.add("DeckCodec.decode：null 应解出空列表");
        } else {
            passed++;
        }

        // 9 · 字段不足（只有 2 段）→ 跳过该槽
        if (!DeckCodec.decode("0:operator_guard").isEmpty()) {
            failures.add("DeckCodec.decode：字段不足应跳过该槽");
        } else {
            passed++;
        }

        // 10 · 未知 state 名 → READY
        List<DeckCodec.SlotView> weird = DeckCodec.decode("0:op:WEIRD");
        if (weird.size() != 1 || weird.get(0).kind() != SlotState.Kind.READY) {
            failures.add("DeckCodec.decode：未知 state 名应按 READY 解出，实际 " + weird);
        } else {
            passed++;
        }

        // 11 · 非数字槽号 → 跳过该槽
        if (!DeckCodec.decode("x:op:READY").isEmpty()) {
            failures.add("DeckCodec.decode：非数字槽号应跳过该槽");
        } else {
            passed++;
        }

        // 12 · 负槽号 → 跳过（负槽位不是真实槽位，留着只会画出一张不存在的卡）
        if (!DeckCodec.decode("-1:op:READY").isEmpty()) {
            failures.add("DeckCodec.decode：负槽号应跳过该槽");
        } else {
            passed++;
        }

        // 13 · 非数字冷却 → 钳 0，但整格保留（不因为一个坏字段丢掉这张卡）
        List<DeckCodec.SlotView> badCooldown = DeckCodec.decode("0:op:COOLDOWN:abc");
        if (badCooldown.size() != 1 || badCooldown.get(0).kind() != SlotState.Kind.COOLDOWN
                || badCooldown.get(0).cooldownTicks() != 0) {
            failures.add("DeckCodec.decode：非数字冷却应钳 0 且保留该槽，实际 " + badCooldown);
        } else {
            passed++;
        }

        // 14 · 负冷却 → 钳 0
        List<DeckCodec.SlotView> negativeCooldown = DeckCodec.decode("0:op:COOLDOWN:-5");
        if (negativeCooldown.size() != 1 || negativeCooldown.get(0).cooldownTicks() != 0) {
            failures.add("DeckCodec.decode：负冷却应钳 0，实际 " + negativeCooldown);
        } else {
            passed++;
        }

        // 15 · 第 4/5 段非数字：READY 下冷却本就恒 0，费用 junk 归 0，整格仍保留
        List<DeckCodec.SlotView> extraFields = DeckCodec.decode("0:op:READY:99:junk");
        if (extraFields.size() != 1 || extraFields.get(0).cooldownTicks() != 0
                || extraFields.get(0).cost() != 0) {
            failures.add("DeckCodec.decode：非数字冷却/费用应各自归零且整格保留，实际 " + extraFields);
        } else {
            passed++;
        }

        // 16 · 重复槽号 → 以后出现的为准（旧 3 段 + 旧 4 段混写，顺带钉住 cost 缺省 0）
        List<DeckCodec.SlotView> duplicated = DeckCodec.decode("0:op_a:READY|0:op_b:COOLDOWN:7");
        if (duplicated.size() != 1 || !"op_b".equals(duplicated.get(0).defId())
                || duplicated.get(0).kind() != SlotState.Kind.COOLDOWN || duplicated.get(0).cooldownTicks() != 7
                || duplicated.get(0).cost() != 0) {
            failures.add("DeckCodec.decode：重复槽号应以后出现的为准，实际 " + duplicated);
        } else {
            passed++;
        }

        // 17 · 纯垃圾串：绝不抛异常，只在坏段上丢格
        List<DeckCodec.SlotView> garbage = DeckCodec.decode("|||:::|a:b:c:d:e|0:: |1:op:READY");
        if (garbage.size() != 2) {
            failures.add("DeckCodec.decode：垃圾串应只保住 2 条合法槽位且不抛异常，实际 " + garbage);
        } else {
            passed++;
        }

        // 18 · 旧 3 段格式（0:op:READY，第 4 步之前只在冷却时才有第 4 段）仍能解出，费用缺省 0
        List<DeckCodec.SlotView> legacyThree = DeckCodec.decode("0:operator_guard:READY");
        if (legacyThree.size() != 1 || legacyThree.get(0).kind() != SlotState.Kind.READY
                || legacyThree.get(0).cooldownTicks() != 0 || legacyThree.get(0).cost() != 0) {
            failures.add("DeckCodec.decode：旧 3 段格式应解出 READY / 冷却 0 / 费用 0，实际 " + legacyThree);
        } else {
            passed++;
        }

        // 19 · 旧 4 段格式（0:op:COOLDOWN:120，没有 cost 段）仍能解出，费用缺省 0
        List<DeckCodec.SlotView> legacyFour = DeckCodec.decode("0:operator_caster:COOLDOWN:120");
        if (legacyFour.size() != 1 || legacyFour.get(0).kind() != SlotState.Kind.COOLDOWN
                || legacyFour.get(0).cooldownTicks() != 120 || legacyFour.get(0).cost() != 0) {
            failures.add("DeckCodec.decode：旧 4 段格式应解出冷却 120 / 费用 0，实际 " + legacyFour);
        } else {
            passed++;
        }

        // 19b · 旧 5 段格式（schema 13 前没有 skill 段）仍能解出，技能缺省空串
        List<DeckCodec.SlotView> legacyFive = DeckCodec.decode("0:operator_guard:READY:0:10");
        if (legacyFive.size() != 1 || legacyFive.get(0).cost() != 10
                || !legacyFive.get(0).skillId().isEmpty()) {
            failures.add("DeckCodec.decode：旧 5 段格式应解出费用 10 / 技能空，实际 " + legacyFive);
        } else {
            passed++;
        }

        // 20 · 负费用 → 钳 0（协议里不携带负价，负价会让卡面画出「倒贴」的假信息）
        List<DeckCodec.SlotView> negativeCost = DeckCodec.decode("0:op:READY:0:-3");
        if (negativeCost.size() != 1 || negativeCost.get(0).cost() != 0) {
            failures.add("DeckCodec.decode：负费用应钳 0，实际 " + negativeCost);
        } else {
            passed++;
        }

        // 21 · 空槽 encode 不查表：查表函数对空串返回 50 也不许写进协议（空槽恒 0）
        String emptySlotEncoded = DeckCodec.encode(new Deck(1), defId -> 50);
        if (!"0::READY:0:0:".equals(emptySlotEncoded)) {
            failures.add("DeckCodec.encode：空槽费用应恒 0 且不查表，实际 " + emptySlotEncoded);
        } else {
            passed++;
        }

        // 22 · 查表函数给出负数时，encode 写 0（不把负价送上网络）
        Deck negativeDeck = new Deck(1);
        negativeDeck.setDefId(0, "operator_guard");
        String negativeLookup = DeckCodec.encode(negativeDeck, defId -> -7);
        if (!"0:operator_guard:READY:0:0:".equals(negativeLookup)) {
            failures.add("DeckCodec.encode：查表返回负数时应写 0，实际 " + negativeLookup);
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * 费用（DP）数据面（方案《费用与撤退》第 1 步）：六个纯函数 + schema 4 往返 + 干员费用钉桩。
     *
     * <p>这里钉的是**边界**：NaN 不穿透、负数不产生返还、封顶优先于累加、未知玩家回落到 0 而不是初始值。
     * 第 2 步接线时这些边界一条都不能松（松了的表现是余额变成 NaN 一路写进 NBT，或被白拿一次）。
     */
    private static int testDpRules(List<String> failures) {
        int passed = 0;
        UUID alice = UUID.randomUUID();
        UUID bob = UUID.randomUUID();
        UUID stranger = UUID.randomUUID();
        Map<UUID, Double> balances = Map.of(alice, 7.0, bob, 3.0);

        // 1 · 共享模式：查谁都是同一个池子（与余额表完全无关，null 表也一样）
        if (DpRules.balanceFor(false, 10.0, balances, alice) != 10.0
                || DpRules.balanceFor(false, 10.0, balances, bob) != 10.0
                || DpRules.balanceFor(false, 10.0, null, stranger) != 10.0) {
            failures.add("DpRules.balanceFor 共享模式应恒返回 shared");
        } else {
            passed++;
        }
        // 2 · 独立模式：各查各的（不能串号）
        if (DpRules.balanceFor(true, 99.0, balances, alice) != 7.0
                || DpRules.balanceFor(true, 99.0, balances, bob) != 3.0) {
            failures.add("DpRules.balanceFor 独立模式应返回该玩家自己的余额");
        } else {
            passed++;
        }
        // 3 · 未知 UUID / null 表 / null 玩家 → 0（不是初始值：初始值在加入时已写入，查不到说明没写过）
        if (DpRules.balanceFor(true, 10.0, balances, stranger) != 0.0
                || DpRules.balanceFor(true, 10.0, null, alice) != 0.0
                || DpRules.balanceFor(true, 10.0, balances, null) != 0.0) {
            failures.add("DpRules.balanceFor 未知 UUID / null 表 / null 玩家都应返回 0（不得回落到初始值）");
        } else {
            passed++;
        }
        // 4 · 非有限余额不得穿透（NaN 一旦进了余额就会一路写进 NBT）
        if (DpRules.balanceFor(false, Double.NaN, balances, alice) != 0.0
                || DpRules.balanceFor(true, 10.0, Map.of(alice, Double.NaN), alice) != 0.0) {
            failures.add("DpRules.balanceFor 余额为 NaN 时应返回 0");
        } else {
            passed++;
        }
        // 5 · 回复累加：10 + 20 tick × 0.05 = 11（速率是每 tick，不是每秒）
        if (!nearly(DpRules.regen(10.0, 20, 0.05, 99.0), 11.0)) {
            failures.add("DpRules.regen 20 tick × 0.05 应把 10 加到 11，实际 " + DpRules.regen(10.0, 20, 0.05, 99.0));
        } else {
            passed++;
        }
        // 6 · 封顶：98.9 + 100 tick × 0.05（= 5）必须停在 99
        if (!nearly(DpRules.regen(98.9, 100, 0.05, 99.0), 99.0)) {
            failures.add("DpRules.regen 应封顶到 cap，实际 " + DpRules.regen(98.9, 100, 0.05, 99.0));
        } else {
            passed++;
        }
        // 7 · ticks = 0：余额原样（暂停期间不得偷偷涨）
        if (!nearly(DpRules.regen(5.0, 0, 0.05, 99.0), 5.0)) {
            failures.add("DpRules.regen ticks=0 应保持不变，实际 " + DpRules.regen(5.0, 0, 0.05, 99.0));
        } else {
            passed++;
        }
        // 8 · 负余额按 0 起算（钳制是双向的 [0, cap]）
        if (!nearly(DpRules.regen(-5.0, 0, 0.05, 99.0), 0.0)) {
            failures.add("DpRules.regen 负余额应钳到 0，实际 " + DpRules.regen(-5.0, 0, 0.05, 99.0));
        } else {
            passed++;
        }
        // 9 · NaN / 无穷速率 → 0；负 tick 按 0（只增不减）
        if (DpRules.regen(Double.NaN, 20, 0.05, 99.0) != 0.0
                || DpRules.regen(10.0, 20, Double.POSITIVE_INFINITY, 99.0) != 0.0
                || !nearly(DpRules.regen(10.0, -20, 0.05, 99.0), 10.0)) {
            failures.add("DpRules.regen 非有限入参应返回 0，负 tick 应视为 0");
        } else {
            passed++;
        }
        // 10 · 中途加入补额：初始 10 + 0.05 × 200 tick = 20
        if (!nearly(DpRules.joinAllowance(10.0, 0.05, 200L, 99.0), 20.0)) {
            failures.add("DpRules.joinAllowance 200 tick 应补到 20，实际 " + DpRules.joinAllowance(10.0, 0.05, 200L, 99.0));
        } else {
            passed++;
        }
        // 11 · 中途加入也要封顶（挂机一小时回来不能直接满仓溢出）
        if (!nearly(DpRules.joinAllowance(10.0, 0.05, 100_000L, 99.0), 99.0)) {
            failures.add("DpRules.joinAllowance 应封顶到 cap，实际 " + DpRules.joinAllowance(10.0, 0.05, 100_000L, 99.0));
        } else {
            passed++;
        }
        // 12 · 负 elapsed 当 0：补额不得倒退
        if (!nearly(DpRules.joinAllowance(10.0, 0.05, -100L, 99.0), 10.0)) {
            failures.add("DpRules.joinAllowance 负 elapsed 应按 0 处理，实际 " + DpRules.joinAllowance(10.0, 0.05, -100L, 99.0));
        } else {
            passed++;
        }
        // 13 · 非有限入参（含 cap）→ 0
        if (DpRules.joinAllowance(Double.NaN, 0.05, 20L, 99.0) != 0.0
                || DpRules.joinAllowance(10.0, 0.05, 20L, Double.NaN) != 0.0) {
            failures.add("DpRules.joinAllowance 非有限入参应返回 0");
        } else {
            passed++;
        }
        // 14 · 够 / 不够：余额刚好等于费用必须算够（边界握手，差一点就不行）
        if (!DpRules.canAfford(10.0, 10.0) || !DpRules.canAfford(10.5, 10.0) || DpRules.canAfford(9.99, 10.0)) {
            failures.add("DpRules.canAfford 边界应为 余额 >= 费用（刚好相等算够）");
        } else {
            passed++;
        }
        // 15 · 负费用非法（否则 spend 会把扣费变成发钱）；NaN 也不行
        if (DpRules.canAfford(100.0, -1.0) || DpRules.canAfford(Double.NaN, 10.0)
                || DpRules.canAfford(10.0, Double.NaN)) {
            failures.add("DpRules.canAfford 负费用 / NaN 必须返回 false");
        } else {
            passed++;
        }
        // 16 · 扣费：正常减法 + 不够时钳 0（不判够不够，但绝不为负）
        if (!nearly(DpRules.spend(10.0, 3.0), 7.0) || !nearly(DpRules.spend(3.0, 10.0), 0.0)) {
            failures.add("DpRules.spend 应扣到余额且不低于 0，实际 " + DpRules.spend(3.0, 10.0));
        } else {
            passed++;
        }
        // 17 · 负费用不产生返还；NaN 入参 → 0
        if (!nearly(DpRules.spend(10.0, -5.0), 10.0) || DpRules.spend(Double.NaN, 3.0) != 0.0) {
            failures.add("DpRules.spend 负费用应按 0 处理、NaN 入参应返回 0");
        } else {
            passed++;
        }
        // 18 · 返还：0 + 10 × 0.5 = 5（决策 E2 的一半）
        if (!nearly(DpRules.refund(0.0, 10.0, 0.5, 99.0), 5.0)) {
            failures.add("DpRules.refund 10 的 0.5 应返还 5，实际 " + DpRules.refund(0.0, 10.0, 0.5, 99.0));
        } else {
            passed++;
        }
        // 19 · 返还封顶：98 + 5 必须停在 99
        if (!nearly(DpRules.refund(98.0, 10.0, 0.5, 99.0), 99.0)) {
            failures.add("DpRules.refund 应封顶到 cap，实际 " + DpRules.refund(98.0, 10.0, 0.5, 99.0));
        } else {
            passed++;
        }
        // 20 · ratio 越界被钳到 [0,1]：2.0 等价于 1.0（全额），-1 等价于 0（不返还）
        if (!nearly(DpRules.refund(0.0, 10.0, 2.0, 99.0), 10.0)
                || !nearly(DpRules.refund(0.0, 10.0, -1.0, 99.0), 0.0)) {
            failures.add("DpRules.refund 的 ratio 应钳到 [0,1]");
        } else {
            passed++;
        }
        // 21 · paid 为负不倒扣（返还负数 = 抢钱）；NaN 入参 → 0
        if (!nearly(DpRules.refund(0.0, -10.0, 0.5, 99.0), 0.0)
                || DpRules.refund(Double.NaN, 10.0, 0.5, 99.0) != 0.0) {
            failures.add("DpRules.refund 负 paid 应按 0 处理、NaN 入参应返回 0");
        } else {
            passed++;
        }

        // 22 · 费用面往返：dpShared / dpPerPlayer / dpPerPlayerMode / dpAccruedTicks 逐字段一致
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "dp_arena",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "dp")), 11L);
        record.setDpShared(12.5);
        record.setDpBalance(alice, 3.25);
        record.setDpBalance(bob, 0.5);
        record.setDpPerPlayerMode(true);
        record.setDpAccruedTicks(4321L);
        LevelRecord dpLoaded = LevelRecord.load(record.save());
        if (dpLoaded == null || dpLoaded.dpShared() != 12.5 || dpLoaded.dpPerPlayer().size() != 2
                || dpLoaded.dpPerPlayer().get(alice) == null || dpLoaded.dpPerPlayer().get(alice) != 3.25
                || dpLoaded.dpPerPlayer().get(bob) == null || dpLoaded.dpPerPlayer().get(bob) != 0.5
                || !dpLoaded.dpPerPlayerMode() || dpLoaded.dpAccruedTicks() != 4321L
                || LevelRecord.CURRENT_SCHEMA != 13) {
            failures.add("LevelRecord 应往返 dpShared/dpPerPlayer/dpPerPlayerMode/dpAccruedTicks，且 CURRENT_SCHEMA 必须为 13");
        } else {
            passed++;
        }
        // 23 · 默认值：新建记录是 0 / 空表 / false（dpPerPlayerMode=false 即整关共享 SHARED，决策 E1）/ 0
        LevelRecord fresh = new LevelRecord(UUID.randomUUID(), "dp_fresh",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "dp_fresh")),
                12L);
        LevelRecord freshLoaded = LevelRecord.load(fresh.save());
        if (freshLoaded == null || freshLoaded.dpShared() != 0.0 || !freshLoaded.dpPerPlayer().isEmpty()
                || freshLoaded.dpPerPlayerMode() || freshLoaded.dpAccruedTicks() != 0L) {
            failures.add("新建 LevelRecord 的 DP 面应为 0 / 空表 / false（整关共享）/ 0");
        } else {
            passed++;
        }
        // 24 · 钳制：余额与累计 tick 都不许为负（负 tick 会把补额算成负增长）
        LevelRecord clamped = new LevelRecord(UUID.randomUUID(), "dp_clamped",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "dp_clamped")),
                13L);
        clamped.setDpShared(-3.0);
        clamped.setDpBalance(alice, -2.0);
        clamped.setDpAccruedTicks(-7L);
        if (clamped.dpShared() != 0.0 || clamped.dpPerPlayer().get(alice) == null
                || clamped.dpPerPlayer().get(alice) != 0.0 || clamped.dpAccruedTicks() != 0L) {
            failures.add("LevelRecord 的 DP 字段应钳到非负（余额 / 共享池 / 累计 tick）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * DP 显示口径（{@code DisplayNumbers}，共 6 条）：用户可见的取整规则。它原先在客户端包里
     * （客户端专属类，裸 JVM 根本加载不到），覆盖率**是 0**；下沉到 {@code battle} 后在这里钉住。
     *
     * <p>两处最容易被"顺手清理"的地方各有一条断言守着：**向下取整**（换成四舍五入，41.85 会读成 41.9）
     * 与 **{@code DisplayNumbers} 里那个 1e-9 抹平项**（12.3 的下一个 double 是 12.299999999999999，
     * 删掉它 123 会掉成 122）。两条都用变异实测过：改成四舍五入 / 删掉抹平项，这里各红一条。
     */
    private static int testDpDisplay(List<String> failures) {
        int passed = 0;

        // 1 · 向下取整不是四舍五入：41.85 × 10 = 418.5 截到 418（Math.round 会给 419，那 0.1 就是多说的）
        if (DisplayNumbers.dpTenths(41.85) != 418) {
            failures.add("dpTenths(41.85) 应为 418（向下取整；四舍五入会给 419），实际 " + DisplayNumbers.dpTenths(41.85));
        } else {
            passed++;
        }
        // 2 · 12.3 本身 × 10 恰好落正到 123
        if (DisplayNumbers.dpTenths(12.3) != 123) {
            failures.add("dpTenths(12.3) 应为 123，实际 " + DisplayNumbers.dpTenths(12.3));
        } else {
            passed++;
        }
        // 3 · 真正咬人的是 12.3 的下一个 double：12.299999999999999 × 10 = 122.99999999999999，
        //     删掉 DisplayNumbers 里那个 1e-9 抹平项，这条会掉成 122（余额少说 0.1）——动常量的人在这里会红
        if (DisplayNumbers.dpTenths(Math.nextDown(12.3)) != 123) {
            failures.add("dpTenths(12.299999999999999) 应为 123；掉成 122 说明 1e-9 抹平项被删了");
        } else {
            passed++;
        }
        // 4 · 不可用值收口为 0：负值 / NaN / ±∞ 都不许把垃圾数印到屏幕上
        if (DisplayNumbers.dpTenths(-1) != 0
                || DisplayNumbers.dpTenths(-0.05) != 0
                || DisplayNumbers.dpTenths(Double.NaN) != 0
                || DisplayNumbers.dpTenths(Double.POSITIVE_INFINITY) != 0
                || DisplayNumbers.dpTenths(Double.NEGATIVE_INFINITY) != 0) {
            failures.add("dpTenths 对负值 / NaN / ±∞ 应收口为 0");
        } else {
            passed++;
        }
        // 5 · 0 是合法余额（刚好花光），-1 才是"未同步"哨兵：isUsableDp 必须把这两种状态分开
        if (!DisplayNumbers.isUsableDp(0.0) || DisplayNumbers.isUsableDp(-1.0)
                || DisplayNumbers.isUsableDp(Double.NaN) || DisplayNumbers.isUsableDp(Double.POSITIVE_INFINITY)) {
            failures.add("isUsableDp：0 应可用（合法余额），-1 / NaN / ∞ 应不可用");
        } else {
            passed++;
        }
        // 6 · 书写形式：整十 DP 不能丢小数位（100 → "10.0"，不是 "10"），预算花光写 "0.0"
        String oneTwoThree = DisplayNumbers.formatTenths(123);
        String half = DisplayNumbers.formatTenths(5);
        String ten = DisplayNumbers.formatTenths(100);
        String zero = DisplayNumbers.formatTenths(0);
        if (!"12.3".equals(oneTwoThree) || !"0.5".equals(half) || !"10.0".equals(ten) || !"0.0".equals(zero)) {
            failures.add("formatTenths 书写形式错误：" + oneTwoThree + " / " + half + " / " + ten + " / " + zero);
        } else {
            passed++;
        }
        return passed;
    }

    /** DP 是浮点累加出来的，断言用 1e-9 容差；但期望值仍写字面量（拿函数自己当期望等于没测）。 */
    private static boolean nearly(double actual, double expected) {
        return Math.abs(actual - expected) < 1e-9;
    }

    /** Step D 持久化面：schema 3 的卡组/槽位往返 + 旧档作废（3 条）。 */
    private static int testLevelRecordDecks(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "deck_arena",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "deck")), 9L);
        record.setDeckSizeOverride(4);
        record.setDeckSharing(true);
        record.setMaxConcurrentOverride(3);
        UUID player = UUID.randomUUID();
        Deck deck = record.deckOrCreate(player);
        deck.setDefId(0, "op_guard");
        deck.setDefId(2, "op_archer");
        deck.setSkillId(0, "debug_range_up");

        LevelRecord deckLoaded = LevelRecord.load(record.save());
        Deck loadedDeck = deckLoaded == null ? null : deckLoaded.deck(player);
        if (loadedDeck == null || deckLoaded.deckSizeOverride() != 4 || !deckLoaded.deckSharing()
                || deckLoaded.maxConcurrentOverride() != 3 || loadedDeck.slotCount() != 4
                || !"op_guard".equals(loadedDeck.defIdAt(0)) || loadedDeck.hasDefId(1)
                || !"op_archer".equals(loadedDeck.defIdAt(2)) || loadedDeck.hasDefId(3)
                || !"debug_range_up".equals(loadedDeck.skillIdAt(0))
                || !loadedDeck.skillIdAt(2).isEmpty()) {
            failures.add("LevelRecord schema 13 应往返卡组内容、技能选择与 deckSizeOverride/deckSharing/maxConcurrentOverride");
        } else {
            passed++;
        }

        UUID slotEntity = UUID.randomUUID();
        deck.setSlotState(1, SlotState.onField(slotEntity));
        deck.setSlotState(3, SlotState.cooldown(37));
        LevelRecord stateLoaded = LevelRecord.load(record.save());
        Deck stateDeck = stateLoaded == null ? null : stateLoaded.deck(player);
        SlotState fieldSlot = stateDeck == null ? null : stateDeck.slotState(1);
        SlotState cooldownSlot = stateDeck == null ? null : stateDeck.slotState(3);
        if (fieldSlot == null || !fieldSlot.isOnField() || !slotEntity.equals(fieldSlot.entityId())
                || cooldownSlot == null || !cooldownSlot.isCooldown() || cooldownSlot.remainingTicks() != 37) {
            failures.add("LevelRecord schema 3 应往返槽位的 ON_FIELD 实体 UUID 与 COOLDOWN 剩余 tick");
        } else {
            passed++;
        }

        CompoundTag schema2 = record.save();
        schema2.putInt(LevelRecord.KEY_SCHEMA, 2);
        if (LevelRecord.CURRENT_SCHEMA != 13 || LevelRecord.load(schema2) != null) {
            failures.add("CURRENT_SCHEMA 应为 13，且 schema 2 的记录必须被拒绝（R3：旧档整体进 unparsed）");
        } else {
            passed++;
        }

        return passed;
    }


    /**
     * 关卡记录不变量（P0 诊断层）：`LevelInvariants` 的真值表。
     *
     * <p>重点不是"合法记录能过"，而是**每种坏法都能被点名**：幽灵实体（alive 多出来）、
     * 活跃局缺快照、IDLE 带计数、VICTORY 还有未结算敌人、重复参与者、槽位重复引用。
     * 这些正是 {@code /ap debug verify} 在线上要抓的东西。
     */
    /** 技能持久化状态（schema 13）：补丁式写入、往返、清除与非法组合。 */
    private static int testSkillPersistence(List<String> failures) {
        int passed = 0;
        UUID entity = UUID.randomUUID();
        LevelRecord record = new LevelRecord(entity, "skill_test",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "skill")), 20L);
        LevelSkillState active = new LevelSkillState(entity, "debug_range_up", 100L, 0L);
        if (!record.setSkillState(active) || record.skillStates().size() != 1
                || !active.active(99L) || active.cooling(99L)
                || active.active(100L) || !active.expired(100L)) {
            failures.add("LevelRecord.setSkillState 应写入 active 状态，LevelSkillState 的 active/expired 边界应正确");
        } else {
            passed++;
        }
        LevelRecord loaded = LevelRecord.load(record.save());
        if (loaded == null || loaded.skillState(entity) == null
                || !loaded.skillState(entity).equals(active)) {
            failures.add("schema 13 应往返 skillStates");
        } else {
            passed++;
        }
        LevelSkillState cooldown = new LevelSkillState(entity, "debug_range_up", 0L, 160L);
        if (!record.setSkillState(cooldown) || record.skillStates().size() != 1
                || !cooldown.cooling(159L) || cooldown.active(159L) || !cooldown.expired(160L)) {
            failures.add("LevelRecord.setSkillState 应替换同一 UUID 的 active/cooldown 状态");
        } else {
            passed++;
        }
        if (!record.removeSkillState(entity) || record.skillState(entity) != null) {
            failures.add("LevelRecord.removeSkillState 应移除指定技能状态");
        } else {
            passed++;
        }
        boolean invalidThrown = false;
        try {
            new LevelSkillState(entity, "debug_range_up", 10L, 20L);
        } catch (IllegalArgumentException expected) {
            invalidThrown = true;
        }
        if (!invalidThrown) {
            failures.add("LevelSkillState 不允许 active 与 cooldown 同时为未来值");
        } else {
            passed++;
        }

        LevelRecord paused = new LevelRecord(entity, "skill_paused",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "skill_paused")), 21L);
        paused.setState(LevelState.PAUSED);
        paused.setGateMaxHp(10);
        paused.setGateHp(10);
        paused.setLevelTicks(50);
        paused.setSkillState(new LevelSkillState(entity, "debug_range_up", 100L, 0L));
        LevelLoadRules.normalize(paused, 10, 20);
        if (paused.state() != LevelState.PAUSED || paused.skillState(entity) == null) {
            failures.add("LevelLoadRules PAUSED 应保留技能状态");
        } else {
            passed++;
        }
        paused.setState(LevelState.RUNNING);
        LevelLoadRules.normalize(paused, 10, 20);
        if (paused.state() != LevelState.IDLE || !paused.skillStates().isEmpty()) {
            failures.add("LevelLoadRules RUNNING→IDLE 应清空技能状态");
        } else {
            passed++;
        }
        return passed;
    }

    /** 技能定义与注册表的最小纯逻辑。 */
    private static int testSkillSpec(List<String> failures) {
        int passed = 0;
        SkillSpec spec = SkillRegistry.DEBUG_RANGE_UP;
        if (!"debug_range_up".equals(spec.id()) || spec.durationTicks() != 40
                || spec.cooldownTicks() != 60 || spec.modifiers().size() != 1
                || SkillRegistry.skill(spec.id()).isEmpty()
                || SkillRegistry.skill("missing").isPresent()) {
            failures.add("SkillRegistry 应注册 debug_range_up(40/60/RangeBonusModifier)");
        } else {
            passed++;
        }
        boolean badDuration = false;
        try {
            new SkillSpec("bad", 0, 1, List.of(new RangeBonusModifier(1)));
        } catch (IllegalArgumentException expected) {
            badDuration = true;
        }
        if (!badDuration) {
            failures.add("SkillSpec 应拒绝 durationTicks <= 0");
        } else {
            passed++;
        }
        boolean badCooldown = false;
        try {
            new SkillSpec("bad", 1, -1, List.of(new RangeBonusModifier(1)));
        } catch (IllegalArgumentException expected) {
            badCooldown = true;
        }
        if (!badCooldown) {
            failures.add("SkillSpec 应拒绝 cooldownTicks < 0");
        } else {
            passed++;
        }
        boolean emptyModifiers = false;
        try {
            new SkillSpec("bad", 1, 0, List.of());
        } catch (IllegalArgumentException expected) {
            emptyModifiers = true;
        }
        if (!emptyModifiers) {
            failures.add("SkillSpec 应拒绝空 modifiers");
        } else {
            passed++;
        }
        // 注册表 -> modifier -> effective AttackSpec：基础 SINGLE 看不到斜邻格，+1 后能看到。
        AttackSpec base = AttackSpec.single(AttackRange.SINGLE, DamageKind.PHYSICAL);
        BlockPos outsideBase = new BlockPos(1, 0, -1);
        AttackSpec effective = base;
        for (AttackModifier modifier : spec.modifiers()) {
            effective = modifier.apply(effective);
        }
        if (base.range().contains(outsideBase)
                || !effective.range().contains(outsideBase)
                || effective.pattern() != AttackPattern.SINGLE) {
            failures.add("debug_range_up 应让 SINGLE 从看不到(1,0,-1)变成看得到，且保留攻击模式");
        } else {
            passed++;
        }
        return passed;
    }

    /** 技能状态机纯逻辑：到期基准、冷却、删除与未变。 */
    private static int testSkillRules(List<String> failures) {
        int passed = 0;
        UUID entity = UUID.randomUUID();
        SkillSpec spec = SkillRegistry.DEBUG_RANGE_UP;

        LevelSkillState active = new LevelSkillState(entity, spec.id(), 100L, 0L);
        SkillRules.Transition before = SkillRules.tick(active, spec, 99L);
        if (before.remove() || !before.next().equals(active)) {
            failures.add("SkillRules 未到 activeUntil 时应保持原状态");
        } else {
            passed++;
        }
        SkillRules.Transition toCooldown = SkillRules.tick(active, spec, 100L);
        if (toCooldown.remove() || toCooldown.next().activeUntilTick() != 0L
                || toCooldown.next().cooldownUntilTick() != 160L) {
            failures.add("SkillRules active 到期应从 activeUntil 起算冷却（100+60）");
        } else {
            passed++;
        }
        LevelSkillState cooldown = new LevelSkillState(entity, spec.id(), 0L, 160L);
        SkillRules.Transition stillCooling = SkillRules.tick(cooldown, spec, 159L);
        if (stillCooling.remove() || !stillCooling.next().equals(cooldown)) {
            failures.add("SkillRules 冷却未到时应保持冷却状态");
        } else {
            passed++;
        }
        SkillRules.Transition cooldownDone = SkillRules.tick(cooldown, spec, 160L);
        if (!cooldownDone.remove()) {
            failures.add("SkillRules 冷却到期应删除状态");
        } else {
            passed++;
        }
        LevelSkillState dead = new LevelSkillState(entity, spec.id(), 0L, 0L);
        if (!SkillRules.tick(dead, spec, 0L).remove()) {
            failures.add("SkillRules (0,0) 无意义状态应删除");
        } else {
            passed++;
        }
        return passed;
    }

    /** Deck 技能选择：按槽位独立、换干员清空、构造器补齐。 */
    private static int testDeckSkillSelection(List<String> failures) {
        int passed = 0;
        Deck deck = new Deck(2);
        if (deck.skillIds().size() != 2 || !deck.skillIdAt(0).isEmpty() || !deck.skillIdAt(99).isEmpty()) {
            failures.add("Deck 的 skillIds 应按槽位补齐且默认空");
        } else {
            passed++;
        }
        deck.setDefId(0, "operator_guard");
        deck.setSkillId(0, "debug_range_up");
        if (!"debug_range_up".equals(deck.skillIdAt(0))) {
            failures.add("Deck.setSkillId 应写入选中的技能");
        } else {
            passed++;
        }
        deck.setDefId(0, "operator_guard");
        if (!"debug_range_up".equals(deck.skillIdAt(0))) {
            failures.add("Deck.setDefId 在 defId 未变时应保留技能选择");
        } else {
            passed++;
        }
        deck.setDefId(0, "operator_caster");
        if (!deck.skillIdAt(0).isEmpty()) {
            failures.add("Deck.setDefId 换干员时应清空该槽技能选择");
        } else {
            passed++;
        }
        Deck restored = new Deck(2, List.of("operator_guard", ""), List.of(), List.of("debug_range_big", ""));
        if (!"debug_range_big".equals(restored.skillIdAt(0)) || !restored.skillIdAt(1).isEmpty()) {
            failures.add("Deck 构造器应接收并补齐 skillIds");
        } else {
            passed++;
        }
        boolean badSlot = false;
        try {
            restored.setSkillId(9, "x");
        } catch (IllegalArgumentException expected) {
            badSlot = true;
        }
        if (!badSlot) {
            failures.add("Deck.setSkillId 应拒绝越界槽位");
        } else {
            passed++;
        }
        return passed;
    }

    /** 多技能选择规则：参与者、单技能自动、缺失/非法与 per-player 独立。 */
    private static int testSkillSelectionRules(List<String> failures) {
        int passed = 0;
        UUID a = UUID.randomUUID();
        UUID b = UUID.randomUUID();
        UUID c = UUID.randomUUID();
        UUID outsider = UUID.randomUUID();
        Deck deckA = new Deck(2);
        deckA.setDefId(0, "guard");
        deckA.setDefId(1, "single");
        Deck deckB = new Deck(1);
        deckB.setDefId(0, "guard");
        deckB.setSkillId(0, "big");
        Deck deckC = new Deck(1);
        deckC.setDefId(0, "guard");
        deckC.setSkillId(0, "missing");
        Deck deckOutsider = new Deck(1);
        deckOutsider.setDefId(0, "guard");
        Map<String, List<String>> allowed = Map.of(
                "guard", List.of("range", "big"),
                "single", List.of("only"));
        Map<UUID, Deck> decks = new LinkedHashMap<>();
        decks.put(a, deckA);
        decks.put(b, deckB);
        decks.put(c, deckC);
        decks.put(outsider, deckOutsider);
        List<SkillSelectionRules.Issue> issues = SkillSelectionRules.validate(
                decks, List.of(a, b, c), defId -> allowed.getOrDefault(defId, List.of()));
        if (issues.size() != 2
                || !issues.stream().anyMatch(issue -> issue.playerId().equals(a)
                        && issue.kind() == SkillSelectionRules.IssueKind.MISSING)
                || !issues.stream().anyMatch(issue -> issue.playerId().equals(c)
                        && issue.kind() == SkillSelectionRules.IssueKind.NOT_ALLOWED)) {
            failures.add("SkillSelectionRules 应报 A 未选多技能、C 非法技能，且忽略非参与者");
        } else {
            passed++;
        }
        if (!"only".equals(SkillSelectionRules.effectiveSkill("", List.of("only")))
                || !"big".equals(SkillSelectionRules.effectiveSkill("big", List.of("range", "big")))
                || !SkillSelectionRules.effectiveSkill("missing", List.of("range", "big")).isEmpty()) {
            failures.add("SkillSelectionRules.effectiveSkill 应支持单技能自动/显式选择/非法返回空");
        } else {
            passed++;
        }
        if (!SkillSelectionRules.canEdit(LevelState.IDLE)
                || SkillSelectionRules.canEdit(LevelState.RUNNING)
                || SkillSelectionRules.canEdit(LevelState.PAUSED)) {
            failures.add("SkillSelectionRules.canEdit 只应对 IDLE 为真");
        } else {
            passed++;
        }
        Deck none = new Deck(1);
        none.setDefId(0, "no_skill");
        if (!SkillSelectionRules.validate(Map.of(a, none), List.of(a), id -> List.of()).isEmpty()) {
            failures.add("SkillSelectionRules 无技能干员应跳过");
        } else {
            passed++;
        }
        return passed;
    }

    private static int testLevelInvariants(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "invariants",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "invariants")), 5L);

        // 1 · 新建记录（IDLE、全 0）必须干净
        if (!LevelInvariants.check(record).isEmpty()) {
            failures.add("新建 IDLE 记录不应有不变量问题：" + LevelInvariants.check(record));
        } else {
            passed++;
        }

        // 2 · 合法活跃局：remaining = pending + enemyRosterCount
        record.setState(LevelState.RUNNING);
        record.setRunGate(new BlockPos(1, 2, 3));
        record.setGateMaxHp(3);
        record.setGateHp(3);
        record.setRemaining(3);
        record.setPending(1);
        record.setAlive(2);
        record.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 0L, new BlockPos(1, 2, 3)));
        record.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 0L, new BlockPos(2, 2, 3)));
        if (!LevelInvariants.check(record).isEmpty()) {
            failures.add("合法的 RUNNING 记录不应报错：" + LevelInvariants.check(record));
        } else {
            passed++;
        }

        // 3 · 幽灵实体：alive 多出一笔、remaining 没记（P1-1 的典型破法）
        record.setRemaining(1);
        record.setPending(0);
        record.setAlive(3);
        List<String> ghost = LevelInvariants.check(record);
        if (!hasIssue(ghost, "INV-1") || !hasIssue(ghost, "INV-2")) {
            failures.add("alive 超过 roster 敌人数必须同时命中 INV-1/INV-2：" + ghost);
        } else {
            passed++;
        }

        // 4 · 计数守恒：remaining 不足以覆盖 pending + roster 敌人
        record.setRemaining(1);
        record.setPending(1);
        record.setAlive(1);
        if (!hasIssue(LevelInvariants.check(record), "INV-1")) {
            failures.add("remaining < pending + enemyRoster 必须命中 INV-1");
        } else {
            passed++;
        }

        // 5 · 活跃局缺起局快照
        record.clearRoster();
        record.setRemaining(0);
        record.setPending(0);
        record.setAlive(0);
        record.setRunGate(null);
        if (!hasIssue(LevelInvariants.check(record), "INV-11")) {
            failures.add("RUNNING/PAUSED 缺 runGate 必须命中 INV-11");
        } else {
            passed++;
        }

        // 6 · IDLE 却带着计数（状态机被绕过的典型残留）
        record.setState(LevelState.IDLE);
        record.setRemaining(1);
        record.setPending(1);
        if (!hasIssue(LevelInvariants.check(record), "IDLE")) {
            failures.add("IDLE 带计数必须被状态约束点名");
        } else {
            passed++;
        }
        record.setRemaining(0);
        record.setPending(0);

        // 7 · VICTORY 却还有未结算敌人
        record.setState(LevelState.VICTORY);
        record.setRemaining(1);
        if (!hasIssue(LevelInvariants.check(record), "VICTORY")) {
            failures.add("VICTORY 仍带未结算敌人必须被点名");
        } else {
            passed++;
        }
        record.setRemaining(0);
        record.setState(LevelState.IDLE);

        // 8 · 蓝门血量越界
        record.setGateMaxHp(3);
        record.setGateHp(5);
        if (!hasIssue(LevelInvariants.check(record), "蓝门")) {
            failures.add("gateHp > gateMaxHp 必须被点名");
        } else {
            passed++;
        }
        record.setGateHp(3);

        // 9 · 负代际（读档/外部写入）
        record.setRunGeneration(-1L);
        if (!hasIssue(LevelInvariants.check(record), "运行代际")) {
            failures.add("负 runGeneration 必须被点名");
        } else {
            passed++;
        }
        record.setRunGeneration(0L);

        // 10 · 重复参与者：读档路径绕过 setParticipants 的 dedup
        UUID participant = UUID.randomUUID();
        record.setParticipants(List.of(participant));
        CompoundTag tags = record.save();
        ListTag participantTags = tags.getList("participants", Tag.TAG_INT_ARRAY);
        IntArrayTag first = (IntArrayTag) participantTags.get(0);
        participantTags.add(new IntArrayTag(first.getAsIntArray()));
        tags.put("participants", participantTags);
        LevelRecord duplicateParticipants = LevelRecord.load(tags);
        if (duplicateParticipants == null
                || !hasIssue(LevelInvariants.check(duplicateParticipants), "participants")) {
            failures.add("重复 participants 必须被点名（读档路径不做 dedup）");
        } else {
            passed++;
        }

        // 11 · 同一个干员实体被两个槽位同时引用
        LevelRecord slots = new LevelRecord(UUID.randomUUID(), "invariants_slots",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "invariants_slots")), 6L);
        UUID playerA = UUID.randomUUID();
        UUID playerB = UUID.randomUUID();
        UUID operator = UUID.randomUUID();
        slots.deckOrCreate(playerA).setSlotState(0, SlotState.onField(operator));
        slots.deckOrCreate(playerB).setSlotState(0, SlotState.onField(operator));
        if (!hasIssue(LevelInvariants.check(slots), "INV-4")) {
            failures.add("同一个 ON_FIELD 实体被两个槽位引用必须命中 INV-4");
        } else {
            passed++;
        }

        // 12 · roster 代际与本局不一致（读档路径应拒绝；这里手工构造出坏状态，检查器必须点名）
        LevelRecord wrongGen = new LevelRecord(UUID.randomUUID(), "invariants_gen",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "invariants_gen")), 7L);
        wrongGen.setState(LevelState.RUNNING);
        wrongGen.setRunGate(new BlockPos(0, 1, 0));
        wrongGen.setGateMaxHp(3);
        wrongGen.setGateHp(3);
        wrongGen.setRemaining(1);
        wrongGen.setPending(0);
        wrongGen.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 0L, null));
        wrongGen.setRunGeneration(1L);
        if (!hasIssue(LevelInvariants.check(wrongGen), "INV-3")) {
            failures.add("roster 代际与本局不一致必须命中 INV-3");
        } else {
            passed++;
        }

        // 13 · IDLE 仍带着 roster（非活跃归一化应清空）
        LevelRecord idleRoster = new LevelRecord(UUID.randomUUID(), "invariants_idle_roster",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "invariants_idle_roster")), 8L);
        idleRoster.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 0L, null));
        if (!hasIssue(LevelInvariants.check(idleRoster), "INV-6")) {
            failures.add("IDLE 仍带 roster 必须命中 INV-6");
        } else {
            passed++;
        }

        return passed;
    }

    /** 诊断文案里是否包含某个关键词（测试只关心"点到了哪一类"，不钉整句）。 */
    private static boolean hasIssue(List<String> issues, String keyword) {
        for (String issue : issues) {
            if (issue.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 槽位追踪判定（本刀的唯一判定出口）：{@link SlotTrackingRules#evaluate} 的真值表逐行 + 接管代际。
     *
     * <p>头号断言是"区块没加载 ⇒ UNKNOWN"：它是"PAUSED 关卡重启后所有槽位被批量降级成冷却"
     * 的唯一保险，把它写成 LEFT 就等于没修。
     */
    private static int testSlotTrackingRules(List<String> failures) {
        int passed = 0;

        // 1 · 不在场压倒一切：槽位本来就不在场，追踪表与区块状态一概不看
        if (SlotTrackingRules.evaluate(false, false, false) != SlotTrackingRules.Verdict.KEEP
                || SlotTrackingRules.evaluate(false, true, true) != SlotTrackingRules.Verdict.KEEP) {
            failures.add("!onField 应一律 KEEP（优先级最高）");
        } else {
            passed++;
        }
        // 2 · 在场 + 追踪表命中 ⇒ KEEP（区块没加载也一样：实体确实被看见了）
        if (SlotTrackingRules.evaluate(true, true, false) != SlotTrackingRules.Verdict.KEEP
                || SlotTrackingRules.evaluate(true, true, true) != SlotTrackingRules.Verdict.KEEP) {
            failures.add("entityTracked 应一律 KEEP");
        } else {
            passed++;
        }
        // 3 · 在场 + 未命中 + 区块没加载 ⇒ UNKNOWN（看不见 ≠ 不在）
        if (SlotTrackingRules.evaluate(true, false, false) != SlotTrackingRules.Verdict.UNKNOWN) {
            failures.add("区块未加载时应判 UNKNOWN（不得据此降级槽位）");
        } else {
            passed++;
        }
        // 4 · 在场 + 未命中 + 区块已加载 ⇒ LEFT（唯一允许判定离场的组合）
        if (SlotTrackingRules.evaluate(true, false, true) != SlotTrackingRules.Verdict.LEFT) {
            failures.add("区块已加载且实体确实不在追踪表时才应判 LEFT");
        } else {
            passed++;
        }
        // 5 · 三态齐全（将来有人删掉 UNKNOWN，上面几条会一起塌，这条给出直接线索）
        if (SlotTrackingRules.Verdict.values().length != 3) {
            failures.add("Verdict 应恰好三态：KEEP / LEFT / UNKNOWN");
        } else {
            passed++;
        }
        // 6 · 接管：代际相等才可接管
        if (!SlotTrackingRules.adoptable(0L, 0L) || !SlotTrackingRules.adoptable(7L, 7L)) {
            failures.add("代际相等应允许接管");
        } else {
            passed++;
        }
        // 7 · 旧代：上一局的残留实体（最常见的那一类幽灵）
        if (SlotTrackingRules.adoptable(6L, 7L)) {
            failures.add("旧代实体不得被接管（会变成上一局的幽灵）");
        } else {
            passed++;
        }
        // 8 · 新代：异常数据（记录被回滚 / 被更早的存档覆盖）同样不得接管
        if (SlotTrackingRules.adoptable(8L, 7L)) {
            failures.add("新代实体不得被接管（异常数据也不该被收编）");
        } else {
            passed++;
        }
        // 9 · 不对回绕做特判：只认相等
        if (SlotTrackingRules.adoptable(Long.MIN_VALUE, Long.MAX_VALUE)
                || !SlotTrackingRules.adoptable(Long.MAX_VALUE, Long.MAX_VALUE)) {
            failures.add("代际比较不得对回绕做特判，只认相等");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * roster（schema 11）：所有权允许清单的写入拒绝、槽位互斥、NBT 往返与坏档作废。
     *
     * <p>这些断言锁的是"清单外的一律不认"这条安全方向：载入坏项必须整条作废，
     * 绝不能截断——截掉一个敌人不会让 remaining 少算，反而会破 INV-1。
     */
    private static int testLevelRoster(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "roster",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "roster")), 9L);
        record.setRunGeneration(3L);

        UUID enemy = UUID.randomUUID();
        LevelEntityRef enemyRef = new LevelEntityRef(enemy, LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 3L, new BlockPos(1, 64, -2));
        if (!record.registerEntity(enemyRef) || record.rosterSize() != 1
                || record.enemyRosterCount() != 1 || !record.rosterContains(enemy)
                || !record.ownsEntity(enemy) || record.rosterEntry(enemy) == null) {
            failures.add("合法的敌人 roster 条目应登记成功，且计数只算敌人");
        } else {
            passed++;
        }

        if (record.registerEntity(enemyRef) || record.rosterSize() != 1) {
            failures.add("重复 UUID 不得重复登记");
        } else {
            passed++;
        }

        if (record.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 2L, null))) {
            failures.add("代际不是本局的 roster 条目必须被拒绝");
        } else {
            passed++;
        }

        UUID slotless = UUID.randomUUID();
        if (!record.registerEntity(new LevelEntityRef(slotless, LevelEntityRef.Kind.OPERATOR,
                "operator_caster", 3L, null)) || record.enemyRosterCount() != 1 || record.rosterSize() != 2) {
            failures.add("无槽位干员应进 roster，但不得计入敌人数");
        } else {
            passed++;
        }

        UUID slotOperator = UUID.randomUUID();
        UUID player = UUID.randomUUID();
        record.deckOrCreate(player).setSlotState(0, SlotState.onField(slotOperator));
        if (record.registerEntity(new LevelEntityRef(slotOperator, LevelEntityRef.Kind.OPERATOR,
                "operator_guard", 3L, null)) || !record.isSlotOnField(slotOperator)
                || !record.ownsEntity(slotOperator) || record.rosterContains(slotOperator)) {
            failures.add("ON_FIELD 槽位拥有的干员不得同时进 roster（INV-5），但仍应被视为有主");
        } else {
            passed++;
        }

        if (!record.updateEntityPosition(enemy, new BlockPos(-5, 70, 8))
                || !new BlockPos(-5, 70, 8).equals(record.rosterEntry(enemy).lastKnownPos())) {
            failures.add("updateEntityPosition 应更新 roster 的探针位置");
        } else {
            passed++;
        }

        LevelRecord loaded = LevelRecord.load(record.save());
        if (loaded == null || loaded.runGeneration() != 3L || loaded.rosterSize() != 2
                || loaded.enemyRosterCount() != 1 || !loaded.rosterContains(enemy)
                || !loaded.rosterContains(slotless)
                || !new BlockPos(-5, 70, 8).equals(loaded.rosterEntry(enemy).lastKnownPos())
                || loaded.rosterEntry(slotless).lastKnownPos() != null) {
            failures.add("schema 13 应往返 roster（含可选位置），且不把槽位干员写进 roster");
        } else {
            passed++;
        }

        if (!record.removeEntity(slotless) || record.rosterContains(slotless)) {
            failures.add("removeEntity 应只移除指定条目");
        } else {
            passed++;
        }
        record.clearRoster();
        if (record.rosterSize() != 0 || record.enemyRosterCount() != 0) {
            failures.add("clearRoster 应清空全部条目");
        } else {
            passed++;
        }

        LevelRecord cap = new LevelRecord(UUID.randomUUID(), "roster_cap",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "roster_cap")), 10L);
        cap.setRunGeneration(1L);
        boolean filled = true;
        for (int i = 0; i < LevelRecord.MAX_ROSTER_ENTRIES; i++) {
            if (!cap.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                    "enemy_crawler", 1L, null))) {
                filled = false;
                break;
            }
        }
        if (!filled || cap.canRegisterEntity()
                || cap.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                        "enemy_crawler", 1L, null))) {
            failures.add("roster 达到 4096 后写入路径必须拒绝，且不得进入超限状态");
        } else {
            passed++;
        }

        CompoundTag noRoster = record.save();
        noRoster.remove("entities");
        if (LevelRecord.load(noRoster) != null) {
            failures.add("schema 11 缺少 entities 段必须整条记录作废");
        } else {
            passed++;
        }

        CompoundTag tooMany = cap.save();
        ListTag tooManyList = tooMany.getList("entities", Tag.TAG_COMPOUND);
        tooManyList.add(new CompoundTag());
        if (LevelRecord.load(tooMany) != null) {
            failures.add("schema 11 的 roster 超过 4096 必须整条记录作废（绝不截断）");
        } else {
            passed++;
        }

        LevelRecord bad = new LevelRecord(UUID.randomUUID(), "roster_bad",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "roster_bad")), 11L);
        bad.setRunGeneration(1L);
        bad.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 1L, new BlockPos(0, 0, 0)));
        CompoundTag badKind = bad.save();
        ListTag badKindList = badKind.getList("entities", Tag.TAG_COMPOUND);
        CompoundTag badKindEntry = badKindList.getCompound(0);
        badKindEntry.putString("kind", "turret");
        if (LevelRecord.load(badKind) != null) {
            failures.add("未知 roster kind 必须让整条记录作废");
        } else {
            passed++;
        }

        CompoundTag badPos = bad.save();
        ListTag badPosList = badPos.getList("entities", Tag.TAG_COMPOUND);
        CompoundTag badPosEntry = badPosList.getCompound(0);
        badPosEntry.put("lastKnownPos", new IntArrayTag(new int[]{1, 2}));
        if (LevelRecord.load(badPos) != null) {
            failures.add("lastKnownPos 长度不是 3 必须让整条记录作废");
        } else {
            passed++;
        }

        CompoundTag badGeneration = bad.save();
        ListTag badGenerationList = badGeneration.getList("entities", Tag.TAG_COMPOUND);
        CompoundTag badGenerationEntry = badGenerationList.getCompound(0);
        badGenerationEntry.putLong("generation", 99L);
        if (LevelRecord.load(badGeneration) != null) {
            failures.add("roster 代际与本局不一致必须让整条记录作废");
        } else {
            passed++;
        }

        LevelRecord paused = new LevelRecord(UUID.randomUUID(), "roster_paused",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "roster_paused")), 12L);
        paused.setRunGeneration(2L);
        paused.setState(LevelState.PAUSED);
        paused.setGateMaxHp(3);
        paused.setGateHp(3);
        paused.setRemaining(1);
        paused.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 2L, null));
        LevelLoadRules.normalize(paused, 3, 40);
        if (paused.rosterSize() != 1) {
            failures.add("PAUSED 归一化必须保留 roster");
        } else {
            passed++;
        }

        LevelRecord idle = new LevelRecord(UUID.randomUUID(), "roster_idle",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "roster_idle")), 13L);
        idle.setRunGeneration(2L);
        idle.setState(LevelState.VICTORY);
        idle.setGateMaxHp(3);
        idle.setGateHp(3);
        idle.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 2L, null));
        LevelLoadRules.normalize(idle, 3, 40);
        if (idle.rosterSize() != 0) {
            failures.add("非活跃状态归一化必须清空 roster（INV-6）");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * LevelRecord 的运行/计数操作（P3 单片）：startRun / resetRun / queueEnemies /
     * recordSpawnedEnemy / recordSpawnFailed / settleEnemy / damageGate / tickLevelClock。
     *
     * <p>这些方法把"一次逻辑动作 = 一次记录变更"收进 battle；runtime 不再直接 setAlive /
     * setRemaining / setPending（setter 已收成包内可见）。
     */
    private static int testLevelRunOps(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "run_ops",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "run_ops")), 12L);
        record.setRunGeneration(1L);
        record.markWaveFired(0);
        UUID participant = UUID.randomUUID();
        BlockPos gate = new BlockPos(1, 2, 3);
        record.startRun(3, 20, 5, List.of(participant), gate);
        if (record.gateMaxHp() != 5 || record.gateHp() != 5
                || record.remaining() != 3 || record.pending() != 3 || record.alive() != 0
                || record.interval() != 20 || record.participants().size() != 1
                || !gate.equals(record.runGate()) || record.pauseCause() != PauseCause.NONE
                || record.levelTicks() != 0 || record.rosterSize() != 0 || !record.firedWaves().isEmpty()) {
            failures.add("startRun 应一次写全蓝门/计数/间隔/参与者/快照/暂停原因/tick，并清 roster/波次");
        } else {
            passed++;
        }

        record.queueEnemies(2);
        if (record.remaining() != 5 || record.pending() != 5) {
            failures.add("queueEnemies 应同步增加 remaining 与 pending");
        } else {
            passed++;
        }

        UUID enemy = UUID.randomUUID();
        LevelEntityRef ref = new LevelEntityRef(enemy, LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 1L, new BlockPos(0, 1, 0));
        if (!record.recordSpawnedEnemy(ref) || record.rosterSize() != 1
                || record.pending() != 4 || record.alive() != 1 || record.remaining() != 5) {
            failures.add("recordSpawnedEnemy 应登记 roster、pending--、alive++，且不动 remaining");
        } else {
            passed++;
        }

        if (!record.settleEnemy(enemy, true) || record.rosterSize() != 0
                || record.pending() != 4 || record.alive() != 0 || record.remaining() != 4) {
            failures.add("settleEnemy(tracked=true) 应 roster--、alive--、remaining--");
        } else {
            passed++;
        }

        record.recordSpawnFailed();
        if (record.pending() != 3 || record.remaining() != 3) {
            failures.add("recordSpawnFailed 应 pending--、remaining--，不碰 roster");
        } else {
            passed++;
        }

        int hp = record.damageGate();
        if (hp != 4 || record.gateHp() != 4) {
            failures.add("damageGate 应按 BattleRules 扣蓝门血并返回新值");
        } else {
            passed++;
        }

        record.tickLevelClock();
        if (record.levelTicks() != 1) {
            failures.add("tickLevelClock 应只把 levelTicks + 1");
        } else {
            passed++;
        }

        LevelRecord loadAlive = new LevelRecord(UUID.randomUUID(), "run_ops_load",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "run_ops_load")), 13L);
        loadAlive.setRunGeneration(1L);
        loadAlive.startRun(1, 20, 3, List.of(participant), gate);
        UUID loadedEnemy = UUID.randomUUID();
        loadAlive.recordSpawnedEnemy(new LevelEntityRef(loadedEnemy, LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 1L, new BlockPos(0, 1, 0)));
        loadAlive.resetAlive();
        loadAlive.markEnemyLoaded();
        if (loadAlive.alive() != 1 || loadAlive.rosterSize() != 1) {
            failures.add("resetAlive + markEnemyLoaded 应把 alive 从 0 重算到 1（载入会话口径）");
        } else {
            passed++;
        }

        record.resetRun(3);
        if (record.gateMaxHp() != 3 || record.gateHp() != 3
                || record.remaining() != 0 || record.pending() != 0 || record.alive() != 0
                || !record.participants().isEmpty() || record.runGate() != null
                || record.pauseCause() != PauseCause.NONE || record.levelTicks() != 0
                || record.rosterSize() != 0 || !record.firedWaves().isEmpty()) {
            failures.add("resetRun 应清空计数/参与者/快照/波次/roster，并把蓝门回满");
        } else {
            passed++;
        }
        if (!LevelInvariants.check(record).isEmpty()) {
            failures.add("resetRun 后（IDLE、全 0）不应有不变量问题：" + LevelInvariants.check(record));
        } else {
            passed++;
        }

        record.transitionTo(LevelState.PAUSED);
        if (record.state() != LevelState.PAUSED) {
            failures.add("transitionTo 应写状态（生产路径经 LevelRegistry.applyState）");
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * PAUSED 归一化的计数修复：remaining 偏低时用 pending + enemyRoster 补齐；
     * remaining 偏高时不猜着砍（roster 可能丢条目，交给 INV-1）。
     */
    private static int testPausedRosterNormalize(List<String> failures) {
        int passed = 0;
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "paused_roster_normalize"));

        LevelRecord low = new LevelRecord(UUID.randomUUID(), "paused_low", dimension, 30L);
        low.setRunGeneration(1L);
        low.setState(LevelState.PAUSED);
        low.setGateMaxHp(3);
        low.setGateHp(3);
        low.setInterval(20);
        low.setPending(1);
        low.setRemaining(0);
        low.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 1L, new BlockPos(0, 1, 0)));
        LevelLoadRules.normalize(low, 3, 40);
        if (low.remaining() != 2 || low.pending() != 1 || low.enemyRosterCount() != 1
                || low.rosterSize() != 1) {
            failures.add("PAUSED 归一化应在 remaining < pending + enemyRoster 时补齐 remaining，且保留 roster");
        } else {
            passed++;
        }

        LevelRecord high = new LevelRecord(UUID.randomUUID(), "paused_high", dimension, 31L);
        high.setRunGeneration(1L);
        high.setState(LevelState.PAUSED);
        high.setGateMaxHp(3);
        high.setGateHp(3);
        high.setInterval(20);
        high.setPending(1);
        high.setRemaining(5);
        high.registerEntity(new LevelEntityRef(UUID.randomUUID(), LevelEntityRef.Kind.ENEMY,
                "enemy_crawler", 1L, new BlockPos(0, 1, 0)));
        LevelLoadRules.normalize(high, 3, 40);
        if (high.remaining() != 5) {
            failures.add("PAUSED 归一化不得在 remaining 偏高时猜着砍（roster 可能丢条目）");
        } else {
            passed++;
        }

        return passed;
    }

    /** 未解析记录摘要（纯函数）：有 name/schema 与缺键两种。 */
    private static int testUnparsedSummary(List<String> failures) {
        int passed = 0;
        CompoundTag raw = new CompoundTag();
        raw.putString("name", "legacy_level");
        raw.putInt(LevelRecord.KEY_SCHEMA, 10);
        if (!"#0 legacy_level (schema 10)".equals(LevelRecord.summarizeUnparsed(0, raw))) {
            failures.add("summarizeUnparsed 应从原始 NBT 取 name/schema");
        } else {
            passed++;
        }
        if (!"#1 ? (schema -1)".equals(LevelRecord.summarizeUnparsed(1, new CompoundTag()))) {
            failures.add("summarizeUnparsed 缺 name/schema 时应给占位，不抛异常");
        } else {
            passed++;
        }
        return passed;
    }

    /** 槽位位置探针：observe / forget / 全清。 */
    private static int testSlotPositionOps(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "slot_position_ops",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "slot_position_ops")), 42L);
        UUID operator = UUID.randomUUID();
        BlockPos pos = new BlockPos(12, 64, -30);
        record.observeSlotPosition(operator, pos);
        if (!pos.equals(record.slotPosition(operator))) {
            failures.add("observeSlotPosition 应记录该干员的最后已知位置");
        } else {
            passed++;
        }
        record.forgetSlotPosition(operator);
        if (record.slotPosition(operator) != null) {
            failures.add("forgetSlotPosition 应清掉该干员的最后已知位置");
        } else {
            passed++;
        }
        record.observeSlotPosition(operator, pos);
        record.observeSlotPosition(UUID.randomUUID(), pos.offset(1, 0, 0));
        record.clearSlotPositions();
        if (!record.slotPositions().isEmpty()) {
            failures.add("clearSlotPositions 应清空整张探针表");
        } else {
            passed++;
        }
        return passed;
    }

    /** 暂停原因操作：markPause / clearPause / startRun 清原因。 */
    private static int testPauseCauseOps(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "pause_ops",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "pause_ops")), 41L);
        record.markPause(PauseCause.MANUAL);
        if (record.pauseCause() != PauseCause.MANUAL) {
            failures.add("markPause(MANUAL) 应写暂停原因");
        } else {
            passed++;
        }
        record.clearPause();
        if (record.pauseCause() != PauseCause.NONE) {
            failures.add("clearPause 应把暂停原因归 NONE");
        } else {
            passed++;
        }
        record.markPause(PauseCause.AUTO);
        record.startRun(1, 20, 3, List.of(), new BlockPos(0, 1, 0));
        if (record.pauseCause() != PauseCause.NONE) {
            failures.add("startRun 应把上一局的暂停原因清成 NONE");
        } else {
            passed++;
        }
        return passed;
    }

    /** DP / 蓝门初始化操作（P3）：模式化写余额、逐 tick 回复、重置、蓝门初始化。 */
    private static int testDpOps(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "dp_ops",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "dp_ops")), 40L);
        record.initializeGate(5);
        if (record.gateMaxHp() != 5 || record.gateHp() != 5) {
            failures.add("initializeGate 应同时写蓝门上限与当前血量");
        } else {
            passed++;
        }
        UUID player = UUID.randomUUID();
        record.initializeDp(false, 10.0);
        if (record.dpPerPlayerMode() || record.dpShared() != 10.0
                || record.dpAccruedTicks() != 0L || !record.dpPerPlayer().isEmpty()) {
            failures.add("initializeDp(SHARED, 10) 应写共享池、清空独立表、累计归零");
        } else {
            passed++;
        }
        record.writeDpBalance(player, 7.0);
        if (record.dpShared() != 7.0 || !record.dpPerPlayer().isEmpty()) {
            failures.add("SHARED 模式 writeDpBalance 应只写共享池");
        } else {
            passed++;
        }
        record.initializeDp(true, 10.0);
        record.writeDpBalance(player, 7.0);
        if (!record.dpPerPlayerMode() || record.dpShared() != 10.0
                || record.dpPerPlayer().get(player) != 7.0) {
            failures.add("PER_PLAYER 模式 writeDpBalance 应写该玩家、共享池保持初始值");
        } else {
            passed++;
        }
        record.accrueDp(1.0, 100.0);
        if (record.dpPerPlayer().get(player) != 8.0 || record.dpAccruedTicks() != 1L
                || record.dpShared() != 10.0) {
            failures.add("accrueDp(PER_PLAYER) 应逐人回复一次、累计 tick +1、共享池不动");
        } else {
            passed++;
        }
        record.resetDp(10.0);
        if (!record.dpPerPlayerMode() || !record.dpPerPlayer().isEmpty()
                || record.dpAccruedTicks() != 0L || record.dpShared() != 10.0) {
            failures.add("resetDp 应保留模式、清空独立表、累计归零、共享回初始值");
        } else {
            passed++;
        }
        record.initializeGate(3);
        if (record.damageGate() != 2 || record.gateHp() != 2) {
            failures.add("initializeGate + damageGate 应得到 3 -> 2");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 随机操作序列（设计 §10.2）：每步应用一次记录变更、检查全部不变量、再做 NBT 往返。
     *
     * <p>这是 P0/P1/P2 里最难用“单点用例”覆盖的一层——状态机组合错误往往只在
     * “开局 → 生成 → 结算 → 重置”的随机交错里出现。序列是固定种子，失败可复现。
     */
    private static int testLevelRandomSequences(List<String> failures) {
        int passed = 0;
        Random random = new Random(0xA11CE5EEDL);
        BlockPos gate = new BlockPos(3, 4, 5);
        UUID participant = UUID.randomUUID();
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "random_sequence"));
        for (int seq = 0; seq < 12; seq++) {
            LevelRecord record = new LevelRecord(UUID.randomUUID(), "random_" + seq, dimension, 20L + seq);
            Set<UUID> tracked = new HashSet<>();
            boolean ok = true;
            for (int step = 0; step < 60 && ok; step++) {
                if (record.state() != LevelState.RUNNING) {
                    record.resetRun(5);
                    record.setState(LevelState.IDLE);
                    tracked.clear();
                    record.beginRunGeneration();
                    record.startRun(1 + random.nextInt(4), 1 + random.nextInt(20), 5,
                            List.of(participant), gate);
                    record.setState(LevelState.RUNNING);
                } else {
                    switch (random.nextInt(6)) {
                        case 0 -> record.queueEnemies(1 + random.nextInt(3));
                        case 1 -> {
                            if (record.pending() > 0) {
                                UUID uuid = UUID.randomUUID();
                                LevelEntityRef ref = new LevelEntityRef(uuid, LevelEntityRef.Kind.ENEMY,
                                        "enemy_crawler", record.runGeneration(), new BlockPos(0, 1, 0));
                                if (record.recordSpawnedEnemy(ref)) {
                                    tracked.add(uuid);
                                }
                            }
                        }
                        case 2 -> {
                            if (!tracked.isEmpty()) {
                                UUID uuid = tracked.iterator().next();
                                if (!record.settleEnemy(uuid, true)) {
                                    failures.add("随机序列 " + seq + " 第 " + step + " 步：tracked 敌人 "
                                            + uuid + " 不在 roster 里");
                                    ok = false;
                                }
                                tracked.remove(uuid);
                            }
                        }
                        case 3 -> {
                            List<LevelEntityRef> candidates = new ArrayList<>();
                            for (LevelEntityRef ref : record.roster()) {
                                if (!tracked.contains(ref.uuid())) {
                                    candidates.add(ref);
                                }
                            }
                            if (!candidates.isEmpty()) {
                                record.settleEnemy(candidates.get(random.nextInt(candidates.size())).uuid(), false);
                            }
                        }
                        case 4 -> {
                            if (record.pending() > 0) {
                                record.recordSpawnFailed();
                            }
                        }
                        case 5 -> {
                            if (random.nextBoolean()) {
                                record.damageGate();
                            } else {
                                record.resetRun(5);
                                record.setState(LevelState.IDLE);
                                tracked.clear();
                            }
                        }
                        default -> throw new IllegalStateException("unreachable");
                    }
                }

                List<String> issues = LevelInvariants.check(record);
                if (!issues.isEmpty()) {
                    failures.add("随机序列 " + seq + " 第 " + step + " 步不变量失败：" + issues);
                    ok = false;
                    break;
                }
                if (record.alive() != tracked.size()) {
                    failures.add("随机序列 " + seq + " 第 " + step + " 步 alive 与 tracked 不一致："
                            + record.alive() + " vs " + tracked.size());
                    ok = false;
                    break;
                }

                LevelRecord copy = LevelRecord.load(record.save());
                if (copy == null) {
                    failures.add("随机序列 " + seq + " 第 " + step + " 步 NBT 载入返回 null");
                    ok = false;
                    break;
                }
                if (!LevelInvariants.check(copy).isEmpty()) {
                    failures.add("随机序列 " + seq + " 第 " + step + " 步往返后不变量失败："
                            + LevelInvariants.check(copy));
                    ok = false;
                    break;
                }
                boolean same = copy.state() == record.state()
                        && copy.remaining() == record.remaining()
                        && copy.pending() == record.pending()
                        && copy.rosterSize() == record.rosterSize()
                        && copy.enemyRosterCount() == record.enemyRosterCount()
                        && copy.gateHp() == record.gateHp()
                        && copy.gateMaxHp() == record.gateMaxHp()
                        && copy.runGeneration() == record.runGeneration()
                        && copy.interval() == record.interval()
                        && copy.participants().equals(record.participants())
                        && Objects.equals(copy.runGate(), record.runGate())
                        && copy.firedWaves().equals(record.firedWaves())
                        && copy.roster().equals(record.roster());
                if (!same) {
                    failures.add("随机序列 " + seq + " 第 " + step + " 步 NBT 往返字段不一致");
                    ok = false;
                }
            }
            if (ok) {
                passed++;
            }
        }
        return passed;
    }

    /**
     * 槽位最后已知位置 + 运行代际的持久化（schema 10）。
     *
     * <p>为什么必须裸 JVM 覆盖：这两份数据只在"服务器重启 / 玩家不在那个维度"时才起作用，
     * 而那种场景在实测里几乎造不出来 —— 落盘错一位，修法永远不生效且没人报错。
     */
    private static int testSlotPositionAndGeneration(List<String> failures) {
        int passed = 0;
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "track_arena",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "track")), 5L);

        // 1 · 新建记录的默认值：没有位置、代际 0
        if (record.runGeneration() != 0L || !record.slotPositions().isEmpty()
                || record.slotPosition(UUID.randomUUID()) != null) {
            failures.add("新建记录的 runGeneration 应为 0、slotPositions 应为空表");
        } else {
            passed++;
        }
        // 2 · 键是槽位干员实体 UUID（与 SlotState.entityId() 同源）
        UUID player = UUID.randomUUID();
        UUID tracked = UUID.randomUUID();
        Deck deck = record.deckOrCreate(player);
        deck.setSlotState(0, SlotState.onField(tracked));
        record.setSlotPosition(deck.slotState(0).entityId(), new BlockPos(12, 64, -30));
        if (!new BlockPos(12, 64, -30).equals(record.slotPosition(tracked))) {
            failures.add("setSlotPosition 应以槽位干员实体 UUID 为键读回同一坐标");
        } else {
            passed++;
        }
        // 3 · 负坐标 / int 极值往返（三轴按 int 落盘，不用 asLong —— 26 位打包会截断）
        BlockPos extreme = new BlockPos(Integer.MIN_VALUE, Integer.MAX_VALUE, -2147483647);
        UUID other = UUID.randomUUID();
        record.setSlotPosition(other, extreme);
        record.setRunGeneration(7L);
        LevelRecord loaded = LevelRecord.load(record.save());
        if (loaded == null || !new BlockPos(12, 64, -30).equals(loaded.slotPosition(tracked))
                || !extreme.equals(loaded.slotPosition(other)) || loaded.runGeneration() != 7L
                || loaded.slotPositions().size() != 2) {
            failures.add("schema 10 应往返 slotPositions（含负坐标与 int 极值）与 runGeneration");
        } else {
            passed++;
        }
        // 4 · beginRunGeneration 在旧值上 +1 并返回新值（读档后接着递增）
        long first = record.beginRunGeneration();
        long second = record.beginRunGeneration();
        LevelRecord runLoaded = LevelRecord.load(record.save());
        if (first != 8L || second != 9L || record.runGeneration() != 9L
                || runLoaded == null || runLoaded.runGeneration() != 9L) {
            failures.add("beginRunGeneration 应在旧值上 +1（7 → 8 → 9）并落盘");
        } else {
            passed++;
        }
        // 5 · clearSlotPosition 只清一个键；null 忽略（槽位不在场时拿到的就是 null）
        record.clearSlotPosition(tracked);
        record.clearSlotPosition(null);
        LevelRecord clearedLoaded = LevelRecord.load(record.save());
        if (record.slotPosition(tracked) != null || clearedLoaded == null
                || clearedLoaded.slotPosition(tracked) != null
                || !extreme.equals(clearedLoaded.slotPosition(other))
                || clearedLoaded.slotPositions().size() != 1) {
            failures.add("clearSlotPosition 应只清掉指定实体的位置，null 应被忽略");
        } else {
            passed++;
        }
        // 6 · 只读快照：改它不得动记录（runtime 会一边迭代一边看世界）
        boolean snapshotReadOnly;
        try {
            record.slotPositions().clear();
            snapshotReadOnly = false;
        } catch (UnsupportedOperationException expected) {
            snapshotReadOnly = true;
        }
        if (!snapshotReadOnly || record.slotPositions().size() != 1) {
            failures.add("slotPositions() 应是只读快照（改它不得影响记录）");
        } else {
            passed++;
        }
        // 7 · 缺键 ⇒ 空表 / 0（读取路径必须兜住"没有这条追踪数据"）
        CompoundTag missingKeys = record.save();
        missingKeys.remove("slotPositions");
        missingKeys.remove("runGeneration");
        LevelRecord missingLoaded = LevelRecord.load(missingKeys);
        if (missingLoaded == null || missingLoaded.runGeneration() != 0L
                || !missingLoaded.slotPositions().isEmpty()) {
            failures.add("缺 slotPositions / runGeneration 键时应读回空表与 0");
        } else {
            passed++;
        }
        // 8 · 坏项单独丢弃：UUID 数组长度不足的那项跳过，其余项照读（不牵连整条记录）
        CompoundTag badEntry = record.save();
        ListTag entries = badEntry.getList("slotPositions", Tag.TAG_COMPOUND);
        CompoundTag broken = new CompoundTag();
        broken.put("entity", new IntArrayTag(new int[]{1, 2, 3}));
        broken.putInt("x", 1);
        broken.putInt("y", 2);
        broken.putInt("z", 3);
        entries.add(broken);
        badEntry.put("slotPositions", entries);
        LevelRecord badLoaded = LevelRecord.load(badEntry);
        if (badLoaded == null || badLoaded.slotPositions().size() != 1
                || !extreme.equals(badLoaded.slotPosition(other))) {
            failures.add("坏的 slotPositions 表项应被单独丢弃，其余项照读");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 波次系统第一步：模型归一化 / 四条触发口径 / 去重与不修改入参 / 配置校验。
     * 共 38 条，逐条对应方案 §4 的表格；33~38 是触发器的 param 范围校验（静默失效的入口）。
     */
    private static int testWaveRules(List<String> failures) {
        int passed = 0;

        // 1 · WaveEntry 归一化：负 count/interval/delay 钳 0，null defId 抹成空串
        WaveEntry clampedEntry = new WaveEntry(null, -3, -5, -7);
        if (clampedEntry.count() != 0 || clampedEntry.intervalTicks() != 0 || clampedEntry.delayTicks() != 0
                || !clampedEntry.defId().isEmpty()) {
            failures.add("WaveEntry 应把负 count/intervalTicks/delayTicks 钳到 0、null defId 抹成空串");
        } else {
            passed++;
        }
        // 2 · Wave 归一化：null 触发器 → ON_LEVEL_START(0)，null entries → 空列表
        Wave blankWave = new Wave(null, null);
        if (blankWave.trigger().kind() != WaveTriggerKind.ON_LEVEL_START || blankWave.trigger().param() != 0
                || !blankWave.entries().isEmpty()) {
            failures.add("Wave 应把 null 触发器归一为 ON_LEVEL_START、null entries 归一为空列表");
        } else {
            passed++;
        }
        // 3 · 不读 param 的种类把 param 抹成 0；读 param 的种类原样保留（含负数：构造器不钳数值）
        if (new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 77).param() != 0
                || new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, -1).param() != 0
                || new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 77).param() != 77
                || new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, -5).param() != -5) {
            failures.add("WaveTrigger 应把不读 param 的种类抹成 0，读 param 的种类原样保留（含负数）");
        } else {
            passed++;
        }
        // 4 · entries 走 List.copyOf：不可变，且不随源列表后续修改而变
        WaveEntry guardEntry = new WaveEntry("op_guard", 2, 20, 0);
        WaveEntry archerEntry = new WaveEntry("op_archer", 1, 0, 40);
        List<WaveEntry> sourceEntries = new ArrayList<>();
        sourceEntries.add(guardEntry);
        sourceEntries.add(archerEntry);
        Wave twoEntryWave = new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), sourceEntries);
        sourceEntries.clear();
        boolean entriesImmutable;
        try {
            twoEntryWave.entries().add(guardEntry);
            entriesImmutable = false;
        } catch (UnsupportedOperationException expected) {
            entriesImmutable = true;
        }
        if (twoEntryWave.entries().size() != 2 || !twoEntryWave.entries().get(0).equals(guardEntry)
                || !twoEntryWave.entries().get(1).equals(archerEntry) || !entriesImmutable) {
            failures.add("Wave.entries 应为不可变副本：改源列表不影响它、给它 add 要抛 UnsupportedOperationException");
        } else {
            passed++;
        }
        // 5 · WavePlan：null → 空列表，且不可变
        WavePlan blankPlan = new WavePlan(null);
        boolean planImmutable;
        try {
            blankPlan.waves().add(twoEntryWave);
            planImmutable = false;
        } catch (UnsupportedOperationException expected) {
            planImmutable = true;
        }
        if (!blankPlan.waves().isEmpty() || !planImmutable) {
            failures.add("WavePlan 应把 null waves 归一为空列表，且 waves 不可变");
        } else {
            passed++;
        }
        // 6 · WaveContext 原样装值（不在构造器里钳制负数：抹平会把调用方的 bug 藏起来）
        WaveContext rawCtx = new WaveContext(-1, -2, -3, -4, -5);
        if (rawCtx.elapsedTicks() != -1 || rawCtx.alive() != -2 || rawCtx.pending() != -3
                || rawCtx.gateHp() != -4 || rawCtx.gateMaxHp() != -5) {
            failures.add("WaveContext 应原样保存五个字段（不在构造器里钳制，越界由 isDue 各自定义）");
        } else {
            passed++;
        }

        // 7 · ON_LEVEL_START：elapsedTicks == 0 触发
        WaveTrigger startTrigger = new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0);
        if (!WaveRules.isDue(startTrigger, new WaveContext(0, 0, 3, 10, 10))) {
            failures.add("ON_LEVEL_START 在 elapsedTicks=0 应触发");
        } else {
            passed++;
        }
        // 8 · ON_LEVEL_START：tick 1（及负数）不触发
        if (WaveRules.isDue(startTrigger, new WaveContext(1, 0, 3, 10, 10))
                || WaveRules.isDue(startTrigger, new WaveContext(-1, 0, 3, 10, 10))) {
            failures.add("ON_LEVEL_START 在 elapsedTicks!=0 时不应触发");
        } else {
            passed++;
        }

        // 9 · AFTER_DELAY：恰好等于 param 触发（边界算成立）
        WaveTrigger delayedTrigger = new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 200);
        if (!WaveRules.isDue(delayedTrigger, new WaveContext(200, 0, 3, 10, 10))) {
            failures.add("AFTER_DELAY 在 elapsedTicks 恰好等于 param 时应触发");
        } else {
            passed++;
        }
        // 10 · AFTER_DELAY：小于 param（199）不触发
        if (WaveRules.isDue(delayedTrigger, new WaveContext(199, 0, 3, 10, 10))) {
            failures.add("AFTER_DELAY 在 elapsedTicks 小于 param 时不应触发");
        } else {
            passed++;
        }
        // 11 · AFTER_DELAY：大于 param（201）仍成立（到期后一直为真，去重靠 fired）
        if (!WaveRules.isDue(delayedTrigger, new WaveContext(201, 0, 3, 10, 10))) {
            failures.add("AFTER_DELAY 在 elapsedTicks 大于 param 时应仍成立（去重靠 fired 表）");
        } else {
            passed++;
        }

        // 12 · ON_WAVE_CLEARED：开局 tick 0 不触发（否则第一波会瞬间连发）
        //      这里与下面几条都把其它条件放在成立状态，只留被断言的那一条变化
        WaveTrigger clearedTrigger = new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0);
        if (WaveRules.isDue(clearedTrigger, new WaveContext(0, 0, 0, 10, 10))) {
            failures.add("ON_WAVE_CLEARED 在 elapsedTicks=0 不应触发（开局场上本来就没人、队列也还空着）");
        } else {
            passed++;
        }
        // 13 · ON_WAVE_CLEARED：有存活不触发
        if (WaveRules.isDue(clearedTrigger, new WaveContext(30, 1, 0, 10, 10))) {
            failures.add("ON_WAVE_CLEARED 在 alive>0 时不应触发");
        } else {
            passed++;
        }
        // 14 · ON_WAVE_CLEARED：场上没人 + 队列也空 + 已开局 → 触发（口径看 pending，不看 remaining）
        if (!WaveRules.isDue(clearedTrigger, new WaveContext(30, 0, 0, 10, 10))) {
            failures.add("ON_WAVE_CLEARED 在 alive=0 且 pending=0 且已开局时应触发");
        } else {
            passed++;
        }
        // 15 · ON_WAVE_CLEARED：队列里还有没出场的（pending>0）不触发——"清波"必须是场上与队列双空
        if (WaveRules.isDue(clearedTrigger, new WaveContext(30, 0, 3, 10, 10))
                || WaveRules.isDue(clearedTrigger, new WaveContext(30, 0, 1, 10, 10))) {
            failures.add("ON_WAVE_CLEARED 在 pending>0（队列里还有没出场的敌人）时不应触发");
        } else {
            passed++;
        }
        // 15b · 死锁回归（本轮修的真 bug）：清波那一刻 remaining 必然已经归零、队列也空了，
        //       cleared 波必须仍能触发——旧口径 remaining>0 在这里恒假，于是 cleared 波永不触发，
        //       而胜利又要求所有波次都已触发 ⇒ 整关永远判不了胜。WaveContext 已不再携 remaining，
        //       这条用"只可能出现在清波之后"的极端时刻把语义钉住，防的是口径被改回 remaining。
        if (!WaveRules.isDue(clearedTrigger, new WaveContext(1200, 0, 0, 10, 10))) {
            failures.add("ON_WAVE_CLEARED 在清波后（alive=0/pending=0）必须能触发，否则该波次永远不刷、整关判不了胜");
        } else {
            passed++;
        }

        // 16 · ON_GATE_BELOW：恰好等于阈值（50%）触发——5000 <= 5000，等号属于"低于等于"
        WaveTrigger halfGateTrigger = new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 50);
        if (!WaveRules.isDue(halfGateTrigger, new WaveContext(5, 0, 5, 50, 100))) {
            failures.add("ON_GATE_BELOW 在 gateHp 恰好等于阈值时应触发（50/100 与 50%）");
        } else {
            passed++;
        }
        // 17 · ON_GATE_BELOW：差 1 点不触发（51% > 50%：5100 > 5000）
        if (WaveRules.isDue(halfGateTrigger, new WaveContext(5, 0, 5, 51, 100))) {
            failures.add("ON_GATE_BELOW 在 gateHp 差 1 点（51/100 与 50%）时不应触发");
        } else {
            passed++;
        }
        // 18 · ON_GATE_BELOW 的乘法边界：3/7 约 42.857%——42% 不触发、43% 触发
        //      （用整数除法会算成 42，于是 42% 也触发，这条就是抓它的）
        WaveContext threeOfSeven = new WaveContext(5, 0, 5, 3, 7);
        if (WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 42), threeOfSeven)
                || !WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 43), threeOfSeven)) {
            failures.add("ON_GATE_BELOW 用 3/7 与 42%/43% 测：42% 不应触发、43% 应触发（除法会双双触发）");
        } else {
            passed++;
        }
        // 19 · ON_GATE_BELOW：满血在 100% 阈值下触发（等号口径），在 99% 阈值下不触发
        if (!WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 100), new WaveContext(5, 0, 5, 7, 7))
                || WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 99), new WaveContext(5, 0, 5, 7, 7))) {
            failures.add("ON_GATE_BELOW 满血时：100% 阈值应触发、99% 阈值不应触发");
        } else {
            passed++;
        }
        // 20 · ON_GATE_BELOW：gateMaxHp<=0 恒不触发（配置缺失不该当成 0% 一直触发）
        if (WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 100), new WaveContext(5, 0, 5, 0, 0))
                || WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 100), new WaveContext(5, 0, 5, 0, -5))) {
            failures.add("ON_GATE_BELOW 在 gateMaxHp<=0 时必须恒 false");
        } else {
            passed++;
        }
        // 21 · ON_GATE_BELOW：公式在 0 血门 + 0% 阈值下成立（判定按公式走；
        //      "0 血门早已判负、不再推进波次"属于 runtime 的职责，不在这里兜）
        if (!WaveRules.isDue(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 0), new WaveContext(5, 0, 5, 0, 7))) {
            failures.add("ON_GATE_BELOW 在 gateHp=0 且 param=0 时应成立（0*100 <= 0*7）");
        } else {
            passed++;
        }

        // 以下三波在 tick 0、满血 7/7 时全部成立，用于测 dueIndexes 的顺序与去重
        Wave startWave = new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(guardEntry));
        Wave gateWave = new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 100), List.of(archerEntry));
        Wave zeroDelayWave = new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 0), List.of(guardEntry));
        WavePlan plan = new WavePlan(List.of(startWave, gateWave, zeroDelayWave));
        WaveContext opening = new WaveContext(0, 0, 5, 7, 7);

        // 22 · dueIndexes：已触发过的被跳过（fired[0]=true → 只剩 1、2）
        if (!WaveRules.dueIndexes(plan, new boolean[] {true, false, false}, opening).equals(List.of(1, 2))) {
            failures.add("dueIndexes 应跳过 fired 为真的波次");
        } else {
            passed++;
        }
        // 23 · dueIndexes：多波同时成立时全返回，且顺序与 plan 一致（不是按时间重排）
        if (!WaveRules.dueIndexes(plan, new boolean[] {false, false, false}, opening).equals(List.of(0, 1, 2))) {
            failures.add("dueIndexes 在多波同时成立时应全返回且顺序与 plan 一致");
        } else {
            passed++;
        }
        // 24 · dueIndexes：null fired 视为全部未触发；fired 比 waves 短时越界视为未触发（不抛下标越界）
        if (!WaveRules.dueIndexes(plan, null, opening).equals(List.of(0, 1, 2))
                || !WaveRules.dueIndexes(plan, new boolean[1], opening).equals(List.of(0, 1, 2))) {
            failures.add("dueIndexes 在 fired 为 null 或长度不足时应按未触发处理（不扩容、不抛异常）");
        } else {
            passed++;
        }
        // 25 · dueIndexes 不修改入参 fired（调用后逐位比对），且返回列表不可变
        boolean[] firedFlags = {false, true, false};
        boolean[] firedBefore = firedFlags.clone();
        List<Integer> dueNow = WaveRules.dueIndexes(plan, firedFlags, opening);
        boolean firedUntouched = true;
        for (int i = 0; i < firedBefore.length; i++) {
            if (firedFlags[i] != firedBefore[i]) {
                firedUntouched = false;
            }
        }
        boolean dueImmutable;
        try {
            dueNow.add(9);
            dueImmutable = false;
        } catch (UnsupportedOperationException expected) {
            dueImmutable = true;
        }
        if (!firedUntouched || !dueImmutable || !dueNow.equals(List.of(0, 2))) {
            failures.add("dueIndexes 不得修改入参 fired、返回列表必须不可变（期望 [0, 2]）");
        } else {
            passed++;
        }

        Predicate<String> isKnownEnemy = Set.of("op_guard", "op_archer")::contains;
        // 26 · validate：空波次表报 1 条问题
        List<String> emptyPlanIssues = WaveRules.validate(new WavePlan(null), isKnownEnemy);
        if (emptyPlanIssues.size() != 1 || !emptyPlanIssues.get(0).contains("波次表为空")) {
            failures.add("validate 对空波次表应报 1 条问题，实际 " + emptyPlanIssues);
        } else {
            passed++;
        }
        // 27 · validate：空条目报出来（波次序号从 1 开始）
        List<String> emptyEntriesIssues = WaveRules.validate(new WavePlan(List.of(new Wave(null, null))), isKnownEnemy);
        if (emptyEntriesIssues.size() != 1 || !emptyEntriesIssues.get(0).contains("波次 1")
                || !emptyEntriesIssues.get(0).contains("条目为空")) {
            failures.add("validate 对空条目应报 波次 1 条目为空，实际 " + emptyEntriesIssues);
        } else {
            passed++;
        }
        // 28 · validate：count=0 报出来；已知 defId 不报
        List<String> zeroCountIssues = WaveRules.validate(
                new WavePlan(List.of(new Wave(null, List.of(new WaveEntry("op_guard", 0, 0, 0))))), isKnownEnemy);
        if (zeroCountIssues.size() != 1 || !zeroCountIssues.get(0).contains("count=0")) {
            failures.add("validate 对 count=0 应只报 count 问题，实际 " + zeroCountIssues);
        } else {
            passed++;
        }
        // 29 · validate：未知 defId 报出来，同一波的已知 defId 不报（条目序号 1 基）
        List<String> unknownIssues = WaveRules.validate(new WavePlan(List.of(new Wave(null, List.of(
                new WaveEntry("op_guard", 1, 0, 0), new WaveEntry("op_unknown", 1, 0, 0))))), isKnownEnemy);
        if (unknownIssues.size() != 1 || !unknownIssues.get(0).contains("op_unknown")
                || !unknownIssues.get(0).contains("条目 2")) {
            failures.add("validate 应只报未知 defId（条目 2）而不报已知的，实际 " + unknownIssues);
        } else {
            passed++;
        }
        // 30 · validate：null defId 归一成空串后报"defId 为空"
        List<String> blankIdIssues = WaveRules.validate(
                new WavePlan(List.of(new Wave(null, List.of(new WaveEntry(null, 1, 0, 0))))), isKnownEnemy);
        if (blankIdIssues.size() != 1 || !blankIdIssues.get(0).contains("defId 为空")) {
            failures.add("validate 对空 defId 应报出来，实际 " + blankIdIssues);
        } else {
            passed++;
        }
        // 31 · validate：多处问题全部累积（空条目 + 未知 defId + count=0 = 3 条），列表不可变
        List<String> brokenIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(null, null),
                new Wave(null, List.of(new WaveEntry("op_unknown", 0, 0, 0))))), isKnownEnemy);
        boolean issuesImmutable;
        try {
            brokenIssues.add("x");
            issuesImmutable = false;
        } catch (UnsupportedOperationException expected) {
            issuesImmutable = true;
        }
        if (brokenIssues.size() != 3 || !issuesImmutable || !brokenIssues.get(0).contains("波次 1")
                || !brokenIssues.get(1).contains("波次 2") || !brokenIssues.get(2).contains("波次 2")) {
            failures.add("validate 应累积多处问题（期望 3 条：波次 1 空条目 + 波次 2 未知 defId + count），实际 "
                    + brokenIssues);
        } else {
            passed++;
        }
        // 32 · validate：合法波次表返回空列表（已知 defId + count>0 + 官方触发器）
        List<String> cleanIssues = WaveRules.validate(new WavePlan(List.of(startWave, gateWave)), isKnownEnemy);
        if (!cleanIssues.isEmpty()) {
            failures.add("validate 对合法波次表应返回空列表，实际 " + cleanIssues);
        } else {
            passed++;
        }
        // 33 · validate：AFTER_DELAY 的负 param 报出来（-5 等于开局即触发，作者看不出错）
        List<String> negativeDelayIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, -5), List.of(guardEntry)))), isKnownEnemy);
        if (negativeDelayIssues.size() != 1 || !negativeDelayIssues.get(0).contains("AFTER_DELAY")
                || !negativeDelayIssues.get(0).contains("-5")) {
            failures.add("validate 应报 AFTER_DELAY 的负延迟，实际 " + negativeDelayIssues);
        } else {
            passed++;
        }
        // 34 · validate：AFTER_DELAY 的 param=0 合法（开局即到期是允许的写法，不该报）
        List<String> zeroDelayIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 0), List.of(guardEntry)))), isKnownEnemy);
        if (!zeroDelayIssues.isEmpty()) {
            failures.add("validate 应允许 AFTER_DELAY 的 param=0，实际 " + zeroDelayIssues);
        } else {
            passed++;
        }
        // 35 · validate：ON_GATE_BELOW 的 150% 报出来（越界百分比等于永不触发）
        List<String> overGateIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 150), List.of(guardEntry)))), isKnownEnemy);
        if (overGateIssues.size() != 1 || !overGateIssues.get(0).contains("ON_GATE_BELOW")
                || !overGateIssues.get(0).contains("150")) {
            failures.add("validate 应报 ON_GATE_BELOW 的越界百分比 150，实际 " + overGateIssues);
        } else {
            passed++;
        }
        // 36 · validate：ON_GATE_BELOW 的 param=100 合法（上限含在范围内）
        List<String> fullGateIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 100), List.of(guardEntry)))), isKnownEnemy);
        if (!fullGateIssues.isEmpty()) {
            failures.add("validate 应允许 ON_GATE_BELOW 的 param=100，实际 " + fullGateIssues);
        } else {
            passed++;
        }
        // 37 · validate：ON_GATE_BELOW 的 param=0 在 0..100 范围内 → 不报"范围"问题；-1 与 101 两头都报
        //      gate-0 单独成表还会命中第 41 条（它要求蓝门归零 ⇒ 开不了局），所以这里断言的是**两件正交的事**：
        //      "没有范围问题" + "有那条开局问题"。把"整张表零问题"当成"0 合法"的证明已经不成立了，
        //      但断言强度不减反增（两条都钉住，且 101>0 让 gateEdge 那张表本身仍可开局 ⇒ 仍只报 2 条）。
        List<String> gateZeroIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 0), List.of(guardEntry)))), isKnownEnemy);
        List<String> gateEdgeIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, -1), List.of(guardEntry)),
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 101), List.of(guardEntry)))), isKnownEnemy);
        boolean gateZeroNoRangeIssue =
                gateZeroIssues.stream().noneMatch(issue -> issue.contains("必须落在 0..100"));
        boolean gateZeroStartIssue =
                gateZeroIssues.stream().anyMatch(issue -> issue.contains("没有能在开局触发的波次"));
        if (!gateZeroNoRangeIssue || !gateZeroStartIssue || gateEdgeIssues.size() != 2) {
            failures.add("validate：ON_GATE_BELOW 的 0 不应报范围问题（但应报「开不了局」），-1 与 101 应各报 1 条，实际 "
                    + gateZeroIssues + " / " + gateEdgeIssues);
        } else {
            passed++;
        }
        // 38 · validate：ON_LEVEL_START / ON_WAVE_CLEARED 的 param 已被构造器抹成 0，不查（配 999 也不报）
        List<String> noParamIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 999), List.of(guardEntry)),
                new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 999), List.of(guardEntry)))), isKnownEnemy);
        if (!noParamIssues.isEmpty()) {
            failures.add("validate 不应检查 ON_LEVEL_START / ON_WAVE_CLEARED 的 param（构造器已抹成 0），实际 "
                    + noParamIssues);
        } else {
            passed++;
        }
        // 39 · validate：整张表开不了局 —— 只配 ON_WAVE_CLEARED（清波以"有波可清"为前提，它自己点不了第一次火）
        //      这正是最气人的那种配置：list 说没问题、start 也成功，然后开战后一个敌人都不出场
        List<String> onlyClearedIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0), List.of(guardEntry)))), isKnownEnemy);
        if (onlyClearedIssues.size() != 1
                || !onlyClearedIssues.get(0).contains("没有能在开局触发的波次")) {
            failures.add("validate 应对「只配 ON_WAVE_CLEARED」报开不了局（否则开战即空场），实际 "
                    + onlyClearedIssues);
        } else {
            passed++;
        }
        // 40 · validate：有开局能力就不报（ON_LEVEL_START + ON_WAVE_CLEARED 混着配是最常见的正常写法）
        List<String> mixedTriggersIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(guardEntry)),
                new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0), List.of(guardEntry)))), isKnownEnemy);
        if (!mixedTriggersIssues.isEmpty()) {
            failures.add("validate 在表里已有 ON_LEVEL_START 时不应报开不了局，实际 " + mixedTriggersIssues);
        } else {
            passed++;
        }
        // 41 · validate：ON_GATE_BELOW 的开局能力看 param —— 0 报（要求蓝门归零，那时早已判负）、50 不报
        List<String> gateOnlyZeroIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 0), List.of(guardEntry)))), isKnownEnemy);
        List<String> gateOnlyFiftyIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 50), List.of(guardEntry)))), isKnownEnemy);
        boolean gateZeroCannotStart =
                gateOnlyZeroIssues.stream().anyMatch(issue -> issue.contains("没有能在开局触发的波次"));
        if (!gateZeroCannotStart || !gateOnlyFiftyIssues.isEmpty()) {
            failures.add("validate：ON_GATE_BELOW 的 0 应报开不了局、50 不应报，实际 "
                    + gateOnlyZeroIssues + " / " + gateOnlyFiftyIssues);
        } else {
            passed++;
        }

        // validate（上限闸）· count 超过 MAX_ENTRY_COUNT：count 取 2e9 这类值会让 remaining / pending 越过
        // Integer.MAX_VALUE 变负 —— 胜利要求 remaining == 0、清波要求 pending == 0，负数永不等于 0，
        // 于是本局既判不了胜、ON_WAVE_CLEARED 也永不成立。超限必须整笔拒绝。
        List<String> overCountIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(null, List.of(new WaveEntry("op_guard", WaveRules.MAX_ENTRY_COUNT + 1, 0, 0))))), isKnownEnemy);
        if (overCountIssues.size() != 1 || !overCountIssues.get(0).contains("count=")
                || !overCountIssues.get(0).contains("超过上限")) {
            failures.add("validate 应对 count > MAX_ENTRY_COUNT(" + WaveRules.MAX_ENTRY_COUNT + ") 报 1 条问题，实际 "
                    + overCountIssues);
        } else {
            passed++;
        }
        // validate（上限闸）· delay 超过 MAX_ENTRY_TICKS：clock + 1 + delay 在 int 里溢出成负 →
        // dueAt <= clock 立刻成立 → 本该很久以后出场的条目这一 tick 就出场。超限整笔拒绝。
        List<String> overDelayIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(null, List.of(new WaveEntry("op_guard", 1, 0, WaveRules.MAX_ENTRY_TICKS + 1))))), isKnownEnemy);
        if (overDelayIssues.size() != 1 || !overDelayIssues.get(0).contains("delay=")) {
            failures.add("validate 应对 delay > MAX_ENTRY_TICKS(" + WaveRules.MAX_ENTRY_TICKS + ") 报 1 条问题，实际 "
                    + overDelayIssues);
        } else {
            passed++;
        }
        // validate（上限闸）· interval 同上（生成时刻的时钟加法与 delay 是同一条溢出路径）
        List<String> overIntervalIssues = WaveRules.validate(new WavePlan(List.of(
                new Wave(null, List.of(new WaveEntry("op_guard", 1, WaveRules.MAX_ENTRY_TICKS + 1, 0))))), isKnownEnemy);
        if (overIntervalIssues.size() != 1 || !overIntervalIssues.get(0).contains("interval=")) {
            failures.add("validate 应对 interval > MAX_ENTRY_TICKS(" + WaveRules.MAX_ENTRY_TICKS + ") 报 1 条问题，实际 "
                    + overIntervalIssues);
        } else {
            passed++;
        }
        // validate（上限闸）· 表级总数：每一条 count 都在单条上限**之内**，累加仍可越过 int。
        // 101 × 100_000 = 10_100_000 > MAX_TOTAL_COUNT(10_000_000)，且没有一条触发单条闸 ⇒ 只报 1 条总数问题。
        List<WaveEntry> hugeTotalEntries = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            hugeTotalEntries.add(new WaveEntry("op_guard", WaveRules.MAX_ENTRY_COUNT, 0, 0));
        }
        List<String> hugeTotalIssues = WaveRules.validate(new WavePlan(List.of(new Wave(null, hugeTotalEntries))), isKnownEnemy);
        if (hugeTotalIssues.size() != 1 || !hugeTotalIssues.get(0).contains("总数")) {
            failures.add("validate 应对波次表敌人总数 > MAX_TOTAL_COUNT(" + WaveRules.MAX_TOTAL_COUNT + ") 报 1 条问题，实际 "
                    + hugeTotalIssues);
        } else {
            passed++;
        }

        // 42 · canAnyWaveStart：空表 false（没有任何波次）、只有 ON_WAVE_CLEARED 也 false（它点不了第一次火）
        //      —— 命令层两道开局闸读的就是这个返回值
        if (WaveRules.canAnyWaveStart(new WavePlan(null))
                || WaveRules.canAnyWaveStart(new WavePlan(List.of(
                        new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0), List.of(guardEntry)))))) {
            failures.add("canAnyWaveStart 对空表与『只配 ON_WAVE_CLEARED』的表都应为 false");
        } else {
            passed++;
        }
        // 43 · canAnyWaveStart：含开局波（ON_LEVEL_START）为 true；只有 ON_GATE_BELOW(50) 也为 true
        //      （"低于 50% 就刷"迟早会发生；只有 param=0 那种"要求蓝门归零"才开不了局）
        if (!WaveRules.canAnyWaveStart(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(guardEntry)))))
                || !WaveRules.canAnyWaveStart(new WavePlan(List.of(
                        new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 50), List.of(guardEntry)))))) {
            failures.add("canAnyWaveStart 对含 ON_LEVEL_START / 只配 ON_GATE_BELOW(50) 的表都应为 true");
        } else {
            passed++;
        }
        // 44 · 口径锚：validate 报"开不了局" 当且仅当 canAnyWaveStart 为 false（**非空表**范围内）。
        //      这条专防"写入校验"与"开局闸"两个调用点日后各改一套。空表是唯一的例外：
        //      它由"波次表为空"独占，两条问题不叠加（见下一条），所以不放进这一批。
        List<WavePlan> probePlans = List.of(
                new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0), List.of(guardEntry)))),
                new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 0), List.of(guardEntry)))),
                new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(guardEntry)))),
                new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 300), List.of(guardEntry)))),
                new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 50), List.of(guardEntry)))),
                new WavePlan(List.of(
                        new Wave(new WaveTrigger(WaveTriggerKind.ON_WAVE_CLEARED, 0), List.of(guardEntry)),
                        new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 20), List.of(guardEntry)))));
        boolean verdictsConsistent = true;
        for (WavePlan probe : probePlans) {
            boolean reported = WaveRules.validate(probe, isKnownEnemy).stream()
                    .anyMatch(issue -> issue.contains("没有能在开局触发的波次"));
            if (reported == WaveRules.canAnyWaveStart(probe)) {
                verdictsConsistent = false;
            }
        }
        if (!verdictsConsistent) {
            failures.add("validate 的『开不了局』必须与 canAnyWaveStart 严格互逆（两个调用点不许漂移）");
        } else {
            passed++;
        }
        // 45 · 空表是唯一例外：canAnyWaveStart 为 false，但 validate 报的是"波次表为空"而不是"开不了局"
        //      （两层问题各自独占，命令层也因此不会被这道闸挡住未配波次的关卡）
        List<String> emptyTableIssues = WaveRules.validate(new WavePlan(null), isKnownEnemy);
        boolean emptySaysEmpty = emptyTableIssues.stream().anyMatch(issue -> issue.contains("波次表为空"));
        boolean emptySaysCannotStart =
                emptyTableIssues.stream().anyMatch(issue -> issue.contains("没有能在开局触发的波次"));
        if (WaveRules.canAnyWaveStart(new WavePlan(null)) || !emptySaysEmpty || emptySaysCannotStart) {
            failures.add("空表：canAnyWaveStart=false，validate 应只报『波次表为空』且不叠加『开不了局』，实际 "
                    + emptyTableIssues);
        } else {
            passed++;
        }

        return passed;
    }

    /**
     * 波次系统第二步：波次表与"已触发"集合的持久化（共 11 条）。
     *
     * <p>两条设计口径直接钉成断言：
     * 波次表是 {@code LevelDefinition} 的**纯增量键**（缺键 → 空表，旧存档不必迁移，也不影响
     * {@code isConfigured()}）；"已触发"是 {@code LevelRecord} 的 **int 列表**而不是 boolean 数组
     * （波次表可被编辑、长度会变，按下标对齐的数组会整体错位）。
     */
    private static int testWavePersistence(List<String> failures) {
        int passed = 0;

        // 1 · 波次表往返：两类触发器（ON_LEVEL_START / AFTER_DELAY）+ 多条目 + count/interval/delay 逐字段一致
        LevelDefinition definition = new LevelDefinition();
        definition.setSpawnPos(new BlockPos(0, 70, 0));
        definition.setGatePos(new BlockPos(50, 70, 50));
        WaveEntry crawlerBurst = new WaveEntry("enemy_crawler", 3, 20, 5);
        WaveEntry crawlerSingle = new WaveEntry("enemy_crawler", 1, 0, 0);
        WaveEntry crawlerLate = new WaveEntry("enemy_crawler", 2, 40, 100);
        definition.setWaves(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(crawlerBurst, crawlerSingle)),
                new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 200), List.of(crawlerLate)))));
        List<Wave> loadedWaves = LevelDefinition.load(definition.save()).waves().waves();
        if (loadedWaves.size() != 2
                || loadedWaves.get(0).trigger().kind() != WaveTriggerKind.ON_LEVEL_START
                || loadedWaves.get(0).trigger().param() != 0
                || loadedWaves.get(0).entries().size() != 2
                || !loadedWaves.get(0).entries().get(0).equals(crawlerBurst)
                || !loadedWaves.get(0).entries().get(1).equals(crawlerSingle)
                || loadedWaves.get(1).trigger().kind() != WaveTriggerKind.AFTER_DELAY
                || loadedWaves.get(1).trigger().param() != 200
                || !loadedWaves.get(1).entries().get(0).equals(crawlerLate)) {
            failures.add("LevelDefinition 的 waves 应逐字段往返（两类触发器 + 多条目 + count/interval/delay）");
        } else {
            passed++;
        }
        // 2 · ON_GATE_BELOW 的百分比（另一个读 param 的种类）也要原样往返：35% 不能被读成 0（等于永不触发）
        definition.setWaves(new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.ON_GATE_BELOW, 35),
                List.of(crawlerBurst)))));
        List<Wave> gateWaves = LevelDefinition.load(definition.save()).waves().waves();
        if (gateWaves.size() != 1 || gateWaves.get(0).trigger().kind() != WaveTriggerKind.ON_GATE_BELOW
                || gateWaves.get(0).trigger().param() != 35) {
            failures.add("LevelDefinition 的 waves 应保留 ON_GATE_BELOW 的 param=35（读 param 的种类不能被抹成 0）");
        } else {
            passed++;
        }
        // 3 · 空表往返：新建 definition 存一次再读，仍是空表（不是 null，也不抛）
        LevelDefinition blankLoaded = LevelDefinition.load(new LevelDefinition().save());
        if (blankLoaded.waves() == null || !blankLoaded.waves().waves().isEmpty()) {
            failures.add("空的波次表应往返为空表");
        } else {
            passed++;
        }
        // 4 · 缺 waves 键的旧 NBT（上一版写的存档 / 手改文件）→ 空表，且其它字段不受影响
        CompoundTag legacyTag = definition.save();
        legacyTag.remove("waves");
        LevelDefinition legacyLoaded = LevelDefinition.load(legacyTag);
        if (!legacyLoaded.waves().waves().isEmpty()
                || legacyLoaded.spawnPos() == null || !legacyLoaded.spawnPos().equals(new BlockPos(0, 70, 0))
                || legacyLoaded.gatePos() == null || !legacyLoaded.gatePos().equals(new BlockPos(50, 70, 50))) {
            failures.add("缺 waves 键的旧 NBT 应载入为空波次表（不抛），红门/蓝门坐标不受影响");
        } else {
            passed++;
        }
        // 5 · 坏档不炸：认不出的触发器名回落 ON_LEVEL_START，缺 entries 视为空条目
        CompoundTag unknownKind = new CompoundTag();
        unknownKind.putString("trigger", "NOT_A_TRIGGER");
        ListTag wavesTag = new ListTag();
        wavesTag.add(unknownKind);
        CompoundTag damagedTag = new CompoundTag();
        damagedTag.put("waves", wavesTag);
        List<Wave> damagedWaves = LevelDefinition.load(damagedTag).waves().waves();
        if (damagedWaves.size() != 1 || damagedWaves.get(0).trigger().kind() != WaveTriggerKind.ON_LEVEL_START
                || !damagedWaves.get(0).entries().isEmpty()) {
            failures.add("waves 里认不出的触发器名应回落 ON_LEVEL_START、缺 entries 应视为空条目（读档不抛）");
        } else {
            passed++;
        }
        // 6 · 波次表不是"配置完整"的必要条件：spawn/gate/region 齐 + 空波次表 → isConfigured 仍为 true
        LevelDefinition ready = new LevelDefinition();
        ready.setSpawnPos(new BlockPos(0, 64, 0));
        ready.setGatePos(new BlockPos(9, 64, 9));
        ready.addRegionTile(new BlockPos(4, 64, 4));
        if (!ready.isConfigured() || !ready.missingSetup().isEmpty() || !ready.waves().waves().isEmpty()) {
            failures.add("spawn/gate/region 齐且波次表为空时 isConfigured 仍应为 true（波次不是必要项）");
        } else {
            passed++;
        }

        LevelRecord record = new LevelRecord(UUID.randomUUID(), "wave_arena",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "wave")), 31L);
        // 7 · 空集合往返：新建记录没触发过任何波次，缺省就是空列表
        LevelRecord emptyFired = LevelRecord.load(record.save());
        if (emptyFired == null || !emptyFired.firedWaves().isEmpty()) {
            failures.add("新建 LevelRecord 的 firedWaves 应往返为空列表");
        } else {
            passed++;
        }
        // 8 · 乱序 + 重复：{2, 0, 2} 去重后按首次出现顺序保留 [2, 0]，读档后一致
        record.setFiredWaves(List.of(2, 0, 2));
        LevelRecord firedLoaded = LevelRecord.load(record.save());
        if (firedLoaded == null || !firedLoaded.firedWaves().equals(List.of(2, 0))
                || !firedLoaded.isWaveFired(2) || firedLoaded.isWaveFired(1)) {
            failures.add("firedWaves 应去重并按首次出现顺序往返（{2, 0, 2} → [2, 0]）");
        } else {
            passed++;
        }
        // 9 · 增删语义：负数忽略、重复不叠加、unmark 命中才 true、clear 清空
        LevelRecord marks = new LevelRecord(UUID.randomUUID(), "wave_marks",
                ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("aptest", "wave_marks")),
                32L);
        marks.markWaveFired(-1);
        marks.markWaveFired(3);
        marks.markWaveFired(3);
        boolean marked = marks.firedWaves().equals(List.of(3)) && marks.isWaveFired(3);
        boolean unmarked = marks.unmarkWaveFired(3);
        boolean unmarkedMissing = marks.unmarkWaveFired(5);
        marks.markWaveFired(7);
        marks.clearFiredWaves();
        if (!marked || !unmarked || unmarkedMissing || !marks.firedWaves().isEmpty()) {
            failures.add("markWaveFired 应忽略负数与重复、unmarkWaveFired 命中才 true、clearFiredWaves 应清空");
        } else {
            passed++;
        }
        // 10 · 结构版本：schema 6 加 structure 元数据、7 加世界包围盒 buildBox、8 加结构任务在途标记、
        //      9 加 definition 里的原点锚点 origin、10 加 slotPositions / runGeneration
        if (LevelRecord.CURRENT_SCHEMA != 13) {
            failures.add("CURRENT_SCHEMA 应为 13（roster / 技能状态 / skillIds / slotPositions / runGeneration）");
        } else {
            passed++;
        }
        // 11 · schema 4 的记录整体作废（R3：不做兼容读取，由 LevelRegistry 收进 unparsed）
        CompoundTag schema4Tag = record.save();
        schema4Tag.putInt(LevelRecord.KEY_SCHEMA, 4);
        if (LevelRecord.load(schema4Tag) != null) {
            failures.add("schema 4 的记录必须被拒绝（波次面新增后 CURRENT_SCHEMA=5，结构元数据为 6，包围盒为 7，"
                    + "在途标记为 8，原点锚点为 9，槽位追踪/运行代际为 10）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 波次收口判定：{@code toFiredArray} → {@code allWavesFired} → {@code isVictorious}。
     *
     * <p><b>头号断言是第 7 条</b>：波次表非空 + {@code remaining == 0} + 还有未触发的波次 ⇒ <b>不得判胜</b>。
     * 波次是动态触发的，{@code remaining} 只能在触发时追加，于是"第 1 波清空、第 2 波还在定时器上"
     * 那一刻它本来就是 0——只看 {@code remaining} 会当场误判胜利。空波次表那条（第 9 条）钉住向后兼容：
     * 未配波次的关卡行为一个字都不许变。
     */
    private static int testWaveVictory(List<String> failures) {
        int passed = 0;

        WavePlan none = new WavePlan(List.of());
        Wave wave = new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0),
                List.of(new WaveEntry("enemy_crawler", 1, 0, 0)));
        WavePlan three = new WavePlan(List.of(wave, wave, wave));

        // 1 · 空表：没有波次要触发 ⇒ "所有波次都已触发"为真（向后兼容的地基）
        if (!WaveRules.allWavesFired(none, List.of())) {
            failures.add("空波次表应视为『所有波次都已触发』");
        } else {
            passed++;
        }
        // 2 · 部分触发 → false（这正是"两波之间 remaining 归零"那一刻的样子）
        if (WaveRules.allWavesFired(three, List.of(0))) {
            failures.add("只触发 1/3 波时 allWavesFired 应为 false");
        } else {
            passed++;
        }
        // 3 · 全覆盖 → true
        if (!WaveRules.allWavesFired(three, List.of(0, 1, 2))) {
            failures.add("三波全触发时 allWavesFired 应为 true");
        } else {
            passed++;
        }
        // 4 · 脏数据（越界 + 负数）不能把"已全覆盖"翻成 false，也不能抛
        if (!WaveRules.allWavesFired(three, List.of(0, 1, 2, 9, -1))) {
            failures.add("firedWaves 里的越界/负数下标应被忽略，不该影响『全部已触发』");
        } else {
            passed++;
        }
        // 5 · List<Integer> → boolean[]：长度按当前波次表，越界下标被忽略且不抛
        boolean[] flags = WaveRules.toFiredArray(three, List.of(0, 5, -1));
        if (flags.length != 3 || !flags[0] || flags[1] || flags[2]) {
            failures.add("toFiredArray 应按波次表长度建数组并忽略越界/负数下标，实际 "
                    + java.util.Arrays.toString(flags));
        } else {
            passed++;
        }
        // 6 · null 列表视为全部未触发（不抛）
        boolean[] nullFlags = WaveRules.toFiredArray(three, null);
        if (nullFlags.length != 3 || nullFlags[0] || nullFlags[1] || nullFlags[2]) {
            failures.add("toFiredArray(null) 应视为全部未触发");
        } else {
            passed++;
        }
        // 7 · 点名的必测：非空表 + remaining==0 + 还有未触发波次 ⇒ 不判胜
        if (WaveRules.isVictorious(three, List.of(0), LevelState.RUNNING, 0, 0, 10)) {
            failures.add("波次表非空且仍有未触发波次时，remaining 归零也不得判胜（过早判胜）");
        } else {
            passed++;
        }
        // 8 · 非空表 + remaining==0 + 全部触发 ⇒ 判胜
        if (!WaveRules.isVictorious(three, List.of(0, 1, 2), LevelState.RUNNING, 0, 0, 10)) {
            failures.add("所有波次都已触发且 remaining 归零时应判胜");
        } else {
            passed++;
        }
        // 9 · 空表 + remaining==0 ⇒ 判胜（与波次系统之前的行为完全一致）
        if (!WaveRules.isVictorious(none, List.of(), LevelState.RUNNING, 0, 0, 10)) {
            failures.add("空波次表时 remaining 归零应照旧判胜（向后兼容）");
        } else {
            passed++;
        }
        // 10 · 波次全都触发完但还有未结算敌人 ⇒ 仍不判胜（没把基础条件弄丢）
        if (WaveRules.isVictorious(three, List.of(0, 1, 2), LevelState.RUNNING, 1, 0, 10)) {
            failures.add("remaining>0 时即便所有波次都已触发也不应判胜");
        } else {
            passed++;
        }
        // 11 · null 已触发列表 = 全都还没触发 ⇒ 非空表不判胜
        if (WaveRules.isVictorious(three, null, LevelState.RUNNING, 0, 0, 10)) {
            failures.add("firedWaves 为 null 时应视为全部未触发，非空表不得判胜");
        } else {
            passed++;
        }
        // 12 · 基础条件仍在：非 RUNNING 一律不判胜
        if (WaveRules.isVictorious(none, List.of(), LevelState.IDLE, 0, 0, 10)) {
            failures.add("非 RUNNING 状态不应判胜（波次收口不能绕过基础条件）");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 波次条目进生成队列：{@code delayTicks} 相对<b>入队时刻</b>、{@code intervalTicks} 是条目内间隔、
     * 同一次入队的多个条目互不串行。
     *
     * <p>第 1 条同时给"条目内间隔"钉了与 {@code plan(3, 5)} 相同的期望值（3 个 / 11 tick）：
     * 两条路径的节奏本就该一样，不一样就是其中一条的倒计时口径错了。
     */
    private static int testWaveSpawnQueue(List<String> failures) {
        int passed = 0;

        // 1 · count=3 / interval=5：应真入队，且 11 tick 内出完 3 个（与 plan(3,5) 同口径）
        SpawnQueue queue = new SpawnQueue();
        boolean accepted = queue.appendWaveEntry("enemy_crawler", 0, 3, 5);
        if (!accepted || queue.isEmpty()) {
            failures.add("appendWaveEntry(enemy_crawler, 0, 3, 5) 应入队并让队列非空");
        } else {
            passed++;
        }
        int ticks = 0;
        int spawned = 0;
        while (!queue.isEmpty() && ticks < 200) {
            spawned += queue.tickPop();
            ticks++;
        }
        if (spawned != 3) {
            failures.add("波次条目规划 3 个敌人应生成 3 个，实际 " + spawned);
        } else {
            passed++;
        }
        if (ticks != 11) {
            failures.add("波次条目间隔 5 tick 时 3 个敌人应在 11 tick 内出场，实际 " + ticks);
        } else {
            passed++;
        }

        // 1b · 条目携带 defId：入队后出场那一条就是它（波次表写了哪种敌人，出场就得刷哪种）
        SpawnQueue tagged = new SpawnQueue();
        tagged.appendWaveEntry("enemy_grunt", 0, 1, 0);
        if (tagged.tickPop() != 1 || !"enemy_grunt".equals(tagged.lastPoppedDefId())) {
            failures.add("波次条目应带着 defId 出场，实际 " + tagged.lastPoppedDefId());
        } else {
            passed++;
        }
        // 1c · 串行队列那条路同样带 defId（/ap spawn 将来接 defId 参数就走这条）
        SpawnQueue taggedAppend = new SpawnQueue();
        taggedAppend.append("enemy_grunt", 1);
        if (taggedAppend.tickPop() != 1 || !"enemy_grunt".equals(taggedAppend.lastPoppedDefId())) {
            failures.add("append(defId, count) 排出的条目也应带着 defId，实际 " + taggedAppend.lastPoppedDefId());
        } else {
            passed++;
        }
        // 1d · 没出场的那一 tick 不残留上一条的 defId：调用方据此回落默认敌人
        SpawnQueue blank = new SpawnQueue();
        if (blank.tickPop() != 0 || !SpawnQueue.NO_DEF_ID.equals(blank.lastPoppedDefId())) {
            failures.add("空队列 tickPop 之后 lastPoppedDefId 应为 NO_DEF_ID（不残留旧值）");
        } else {
            passed++;
        }

        // 2 · delay 相对入队时刻：delay=3 ⇒ 前 3 tick 一个都不出，第 4 tick 出第一个
        SpawnQueue delayed = new SpawnQueue();
        delayed.appendWaveEntry("enemy_crawler", 3, 1, 0);
        int firstPopTick = 0;
        int popped = 0;
        while (popped == 0 && firstPopTick < 50) {
            popped += delayed.tickPop();
            firstPopTick++;
        }
        if (firstPopTick != 4) {
            failures.add("延迟 3 tick 的条目应在第 4 tick 出第一个敌人，实际第 " + firstPopTick + " tick");
        } else {
            passed++;
        }

        // 3 · 同一次入队的两个条目互不串行：各按自己的延迟到期
        //     A: delay 0 / count 2 / interval 10 ⇒ 第 1、11 tick；B: delay 5 / count 1 ⇒ 第 6 tick
        SpawnQueue concurrent = new SpawnQueue();
        concurrent.appendWaveEntry("enemy_crawler", 0, 2, 10);
        concurrent.appendWaveEntry("enemy_crawler", 5, 1, 0);
        List<Integer> pops = new ArrayList<>();
        int tick = 0;
        while (!concurrent.isEmpty() && tick < 200) {
            if (concurrent.tickPop() > 0) {
                pops.add(tick + 1);
            }
            tick++;
        }
        if (!pops.equals(List.of(1, 6, 11))) {
            failures.add("同波两个条目应各按自己的延迟出场（期望 [1, 6, 11]），实际 " + pops);
        } else {
            passed++;
        }

        // 4 · count<=0 不入队：调用方靠返回值决定要不要计进 remaining/pending
        SpawnQueue zero = new SpawnQueue();
        if (zero.appendWaveEntry("enemy_crawler", 0, 0, 5) || !zero.isEmpty()) {
            failures.add("count=0 的条目不应入队（否则会记进 remaining 却永远刷不出）");
        } else {
            passed++;
        }

        // 5 · clear() 也要清掉波次条目（start/reset/恢复接管都走它）
        SpawnQueue cleared = new SpawnQueue();
        cleared.appendWaveEntry("enemy_crawler", 5, 2, 0);
        cleared.clear();
        if (!cleared.isEmpty()) {
            failures.add("clear() 应把波次条目一并清掉");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 关卡 JSON 编解码（共 20 条）。
     *
     * <p><b>第 2 条（往返恒等）是这里最重要的一条</b>：{@code encode -> decode -> encode} 两次输出
     * <b>逐字符相同</b>（方案 §5）——一条顶十条字段级断言，能防住"加了字段但忘了写"的整类错误。
     * 其余覆盖：逐字段往返、缺键的两种合法缺省、未知字段（顶层 / 条目内）、未知枚举名（带波次序号）、
     * 坐标长度与类型、版本不受支持、{@link WaveRules#validate} 的问题被合并、空内容与语法错不抛异常、
     * 中文 name 不被转义破坏、"省略即缺省"（没配的项不写键），以及**排版**（坐标紧凑成一行——
     * 谁把编码换回 Gson 的 {@code setPrettyPrinting}，那条断言立刻红）。
     *
     * <p>这里的"已知敌人"是<b>本地谓词</b>而不是 {@code entity/Definitions}：battle 不认识 entity 包
     * （分层红线 1），Selftest 更是跑在裸 JVM 里。
     */
    private static int testLevelJson(List<String> failures) {
        int passed = 0;
        Predicate<String> known = defId -> defId.startsWith("enemy_");

        // 1 · 完整关卡：spawn / gate / region / path / 两波多条目，编解码后逐字段相等
        LevelDefinition full = new LevelDefinition();
        full.setSpawnPos(new BlockPos(204, -48, 201));
        full.setGatePos(new BlockPos(212, -48, 201));
        full.addRegionTile(new BlockPos(209, -48, 201));
        full.addRegionTile(new BlockPos(210, -48, 201));
        full.addPathPoint(new BlockPos(204, -48, 201));
        full.addPathPoint(new BlockPos(208, -48, 201));
        WaveEntry crawlerBurst = new WaveEntry("enemy_crawler", 2, 20, 0);
        full.setWaves(new WavePlan(List.of(
                new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of(crawlerBurst)),
                new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 600),
                        List.of(crawlerBurst, new WaveEntry("enemy_runner", 1, 0, 5))))));
        LevelJson.DecodeResult decodedFull = LevelJson.decode(LevelJson.encode("测试关卡", full), known);
        if (!decodedFull.ok()
                || !full.spawnPos().equals(decodedFull.definition().spawnPos())
                || !full.gatePos().equals(decodedFull.definition().gatePos())
                || !full.deployRegion().equals(decodedFull.definition().deployRegion())
                || !full.path().equals(decodedFull.definition().path())
                || !full.waves().waves().equals(decodedFull.definition().waves().waves())) {
            failures.add("关卡 JSON 往返应逐字段相等（spawn/gate/region/path/waves），问题：" + decodedFull.issues());
        } else {
            passed++;
        }

        // 2 · 往返恒等：encode -> decode -> encode 两次输出逐字符相同（最强的一条）
        String firstPass = LevelJson.encode("测试关卡", full);
        String secondPass = LevelJson.encode(decodedFull.name(), decodedFull.definition());
        if (!firstPass.equals(secondPass)) {
            failures.add("关卡 JSON 往返不恒等（字段顺序 / 数字格式必须稳定）：\n" + firstPass + "\n---\n" + secondPass);
        } else {
            passed++;
        }

        // 3 · 中文 name：原样写进文件（不是 \\uXXXX 转义），且能解回同一个值
        if (!firstPass.contains("\"name\": \"测试关卡\"") || !"测试关卡".equals(decodedFull.name())) {
            failures.add("中文 name 应原样写出并能解回：" + firstPass);
        } else {
            passed++;
        }

        // 4 · 只有读 param 的种类才写 param 键（上面两波：AFTER_DELAY 一处，ON_LEVEL_START 不写）
        int paramKeys = 0;
        for (int i = firstPass.indexOf("\"param\""); i >= 0; i = firstPass.indexOf("\"param\"", i + 1)) {
            paramKeys++;
        }
        if (paramKeys != 1) {
            failures.add("只有读 param 的触发器才应写 param 键（期望 1 处，实际 " + paramKeys + " 处）：" + firstPass);
        } else {
            passed++;
        }

        // 5 · 缺 waves 键 → 空波次表，且不报错（"这一关还没配波次"是合法状态）
        LevelJson.DecodeResult noWaves = LevelJson.decode(
                "{\"format\":1,\"spawn\":[1,2,3],\"gate\":[4,5,6],\"deployRegion\":[],\"path\":[]}", known);
        if (!noWaves.ok() || !noWaves.definition().waves().waves().isEmpty()) {
            failures.add("缺 waves 键应解成空波次表且不报错：" + noWaves.issues());
        } else {
            passed++;
        }

        // 6 · "waves": [] 同样合法，且"省略即缺省"：没配的 spawn / gate / name 都不写键
        LevelJson.DecodeResult emptyWaves = LevelJson.decode("{\"format\":1,\"waves\":[]}", known);
        if (!emptyWaves.ok() || !emptyWaves.definition().waves().waves().isEmpty()) {
            failures.add("\"waves\": [] 应解成空波次表且不报错：" + emptyWaves.issues());
        } else if (LevelJson.encode(emptyWaves.definition()).contains("\"spawn\"")
                || LevelJson.encode(emptyWaves.definition()).contains("\"name\"")) {
            failures.add("没配的 spawn / name 不应写出键（省略即缺省）");
        } else {
            passed++;
        }

        // 7 · 缺 spawn：不是语法错（definition 照常产出），完整性由调用方查 missingSetup
        LevelJson.DecodeResult noSpawn = LevelJson.decode(
                "{\"format\":1,\"gate\":[4,5,6],\"deployRegion\":[[9,9,9]],\"path\":[]}", known);
        if (!noSpawn.ok() || noSpawn.definition().spawnPos() != null
                || !noSpawn.definition().missingSetup().equals(List.of("spawn"))) {
            failures.add("缺 spawn 不应报语法错（完整性由调用方查 missingSetup）：" + noSpawn.issues());
        } else {
            passed++;
        }

        // 8 · 未知顶层字段：拼错键名必须报错，且不产出 definition
        LevelJson.DecodeResult typo = LevelJson.decode("{\"format\":1,\"spon\":[1,2,3]}", known);
        if (typo.ok() || !issuesContain(typo.issues(), "spon")) {
            failures.add("未知顶层字段应报错且不产出 definition：" + typo.issues());
        } else {
            passed++;
        }

        // 9 · format 版本不受支持（3 是当前版本、1 / 2 仍可读，所以拿 4 当"来自更新版本"的样本）
        LevelJson.DecodeResult newer = LevelJson.decode("{\"format\":4}", known);
        if (newer.ok() || !issuesContain(newer.issues(), "不受支持")) {
            failures.add("format: 4 应报「文件格式版本 4 不受支持」：" + newer.issues());
        } else {
            passed++;
        }

        // 10 · 未知触发器枚举名：要带波次序号（这里是第 2 波）
        LevelJson.DecodeResult badKind = LevelJson.decode("{\"format\":1,\"waves\":["
                + "{\"trigger\":{\"kind\":\"ON_LEVEL_START\"},\"entries\":[{\"enemy\":\"enemy_crawler\",\"count\":1}]},"
                + "{\"trigger\":{\"kind\":\"ON_TICK\"},\"entries\":[{\"enemy\":\"enemy_crawler\",\"count\":1}]}]}", known);
        if (badKind.ok() || !issuesContain(badKind.issues(), "波次 2") || !issuesContain(badKind.issues(), "ON_TICK")) {
            failures.add("未知触发器枚举名应报错并带波次序号：" + badKind.issues());
        } else {
            passed++;
        }

        // 11 · 坐标数组长度不是 3
        LevelJson.DecodeResult shortPos = LevelJson.decode("{\"format\":1,\"spawn\":[1,2]}", known);
        if (shortPos.ok() || !issuesContain(shortPos.issues(), "spawn") || !issuesContain(shortPos.issues(), "[x,y,z]")) {
            failures.add("坐标数组长度不是 3 应报错：" + shortPos.issues());
        } else {
            passed++;
        }

        // 12 · 坐标含非整数（3.5 不能被悄悄截成 3）
        LevelJson.DecodeResult floatPos = LevelJson.decode("{\"format\":1,\"gate\":[1,2,3.5]}", known);
        if (floatPos.ok() || !issuesContain(floatPos.issues(), "gate 第 3 个分量")) {
            failures.add("坐标含非整数应报错并指出分量：" + floatPos.issues());
        } else {
            passed++;
        }

        // 13 · WaveRules.validate 的问题被合并进 issues（count=0 是 validate 的口径）
        LevelJson.DecodeResult zeroCount = LevelJson.decode("{\"format\":1,\"waves\":["
                + "{\"trigger\":{\"kind\":\"ON_LEVEL_START\"},"
                + "\"entries\":[{\"enemy\":\"enemy_crawler\",\"count\":0}]}]}", known);
        if (zeroCount.ok() || !issuesContain(zeroCount.issues(), "count=0")) {
            failures.add("WaveRules.validate 的问题应合并进 issues：" + zeroCount.issues());
        } else {
            passed++;
        }

        // 14 · 空字符串：报错不抛
        LevelJson.DecodeResult blank = LevelJson.decode("", known);
        if (blank.ok() || blank.issues().isEmpty()) {
            failures.add("空内容应报错而不是抛异常");
        } else {
            passed++;
        }

        // 15 · 非 JSON：报错不抛
        LevelJson.DecodeResult garbage = LevelJson.decode("这不是 JSON", known);
        if (garbage.ok() || garbage.issues().isEmpty()) {
            failures.add("非 JSON 应报错而不是抛异常");
        } else {
            passed++;
        }

        // 16 · 条目里的未知字段（拼错 interval）同样要报
        LevelJson.DecodeResult entryTypo = LevelJson.decode("{\"format\":1,\"waves\":["
                + "{\"trigger\":{\"kind\":\"ON_LEVEL_START\"},"
                + "\"entries\":[{\"enemy\":\"enemy_crawler\",\"count\":1,\"intervall\":5}]}]}", known);
        if (entryTypo.ok() || !issuesContain(entryTypo.issues(), "intervall")) {
            failures.add("条目内的未知字段应报错：" + entryTypo.issues());
        } else {
            passed++;
        }

        // 17 · 不读 param 的种类写了 param：会被静默抹成 0，所以必须报错
        LevelJson.DecodeResult strayParam = LevelJson.decode("{\"format\":1,\"waves\":["
                + "{\"trigger\":{\"kind\":\"ON_LEVEL_START\",\"param\":600},"
                + "\"entries\":[{\"enemy\":\"enemy_crawler\",\"count\":1}]}]}", known);
        if (strayParam.ok() || !issuesContain(strayParam.issues(), "param")) {
            failures.add("不读 param 的触发器写了 param 应报错（否则静默失效）：" + strayParam.issues());
        } else {
            passed++;
        }

        // 18 · "能查到的都查"：多处问题一次列全，不是遇错即返回
        LevelJson.DecodeResult many = LevelJson.decode(
                "{\"format\":1,\"spawn\":[1],\"gate\":[1,2,3,4],\"horizon\":1}", known);
        if (many.ok() || many.issues().size() < 3) {
            failures.add("多处问题应一次列全（spawn / gate / 未知字段），实际：" + many.issues());
        } else {
            passed++;
        }

        // 19 · 排版：数字绝不被拆成单独一行，坐标数组也不许"开括号后紧跟数字行"——
        //      锁的是"3 格区域 18 行 / 200 格 2000 行"那个把文件用途（diff、手改）毁掉的排版。
        //      有人换回 Gson 的 setPrettyPrinting，这一条立刻红（那种输出每个数字占一行）。
        boolean bareNumberLine = false;
        for (String line : firstPass.split("\n", -1)) {
            if (line.strip().matches("-?\\d+,?")) {
                bareNumberLine = true;
                break;
            }
        }
        boolean splitCoordinate = Pattern.compile("\\[\\s*\\n\\s*-?\\d").matcher(firstPass).find();
        if (bareNumberLine || splitCoordinate) {
            failures.add("坐标必须紧凑成一行（不许出现单独一行的数字 / [ 后紧跟数字行）：\n" + firstPass);
        } else {
            passed++;
        }

        // 20 · 逐格一行：两格区域各占一行且保持顺序，spawn 内联一行
        String regionBlock = "  \"deployRegion\": [\n    [209, -48, 201],\n    [210, -48, 201]\n  ],";
        if (!firstPass.contains(regionBlock) || !firstPass.contains("  \"spawn\": [204, -48, 201],")) {
            failures.add("deployRegion 应逐格一行、spawn 应内联一行：\n" + firstPass);
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 相对坐标（{@link LevelLayout}）：偏移 vs 绝对坐标这条约定、换锚点、往返不动点、超上限与溢出。
     *
     * <p>为什么必须被裸 JVM 覆盖：这组坐标决定"把一关从 A 地搬到 B 地"到底搬没搬对，而判错**不会报错**——
     * 只会让敌人被导向旧区域、可部署区停在旧坐标（实测：旧 5 个路径点与新的 4 个点混成 9 个，
     * build 完一格干员都放不下）。所以两个方向都钉死：导出是"绝对 − 原点"，读入是"原点 + 偏移"，
     * 且溢出必须抛、超上限必须返回 false（绝不静默截断）。
     */
    private static int testLevelLayout(List<String> failures) {
        int passed = 0;
        Predicate<String> known = defId -> defId.startsWith("enemy_");

        // 1 · 换锚点：偏移逐点不变，只有 origin 变（build 到新原点靠这一条）
        LevelLayout offsets = new LevelLayout(
                new BlockPos(1, 2, 3), new BlockPos(9, 0, -4),
                List.of(new BlockPos(0, 0, 0), new BlockPos(5, 0, 5)),
                List.of(new BlockPos(2, 0, 2)), new BlockPos(100, 64, 200));
        LevelLayout rebased = offsets.rebasedOn(new BlockPos(-500, 70, 900));
        if (!offsets.spawn().equals(rebased.spawn()) || !offsets.gate().equals(rebased.gate())
                || !offsets.path().equals(rebased.path()) || !offsets.region().equals(rebased.region())
                || !rebased.origin().equals(new BlockPos(-500, 70, 900))) {
            failures.add("rebasedOn 必须只换锚点、偏移逐点不变（实际 " + rebased + "）");
        } else {
            passed++;
        }

        // 2 · 紧凑构造器：null 的 path / region 是空表、null 的 origin 是 ZERO，列表不可变
        LevelLayout emptyLayout = new LevelLayout(null, null, null, null, null);
        boolean pathImmutable;
        try {
            emptyLayout.path().add(new BlockPos(0, 0, 0));
            pathImmutable = false;
        } catch (UnsupportedOperationException expected) {
            pathImmutable = true;
        }
        if (emptyLayout.spawn() != null || emptyLayout.gate() != null || !emptyLayout.path().isEmpty()
                || !emptyLayout.region().isEmpty() || !emptyLayout.origin().equals(BlockPos.ZERO) || !pathImmutable) {
            failures.add("LevelLayout 的 null 参数应归一成空表 / ZERO，且 path / region 不可变");
        } else {
            passed++;
        }

        // 3 · 一份带原点的完整配置（后续几条共用）：绝对坐标 = 原点 + 偏移
        LevelDefinition placed = new LevelDefinition();
        placed.setOrigin(new BlockPos(1000, 64, -2000));
        placed.setSpawnPos(new BlockPos(1005, 64, -1995));
        placed.setGatePos(new BlockPos(1030, 64, -2000));
        placed.addPathPoint(new BlockPos(1001, 64, -2000));
        placed.addPathPoint(new BlockPos(1010, 64, -2000));
        placed.addRegionTile(new BlockPos(1002, 64, -1998));
        placed.setWaves(new WavePlan(List.of(new Wave(new WaveTrigger(WaveTriggerKind.AFTER_DELAY, 200),
                List.of(new WaveEntry("enemy_crawler", 1, 0, 0))))));
        placed.setStructure(new StructureMeta(3, 4, 5, 6));

        // 4 · layout() 导出的是偏移（绝对 − 原点），不是绝对坐标
        LevelLayout exported = placed.layout();
        if (!new BlockPos(1000, 64, -2000).equals(exported.origin())
                || !new BlockPos(5, 0, 5).equals(exported.spawn())
                || !new BlockPos(30, 0, 0).equals(exported.gate())
                || !List.of(new BlockPos(1, 0, 0), new BlockPos(10, 0, 0)).equals(exported.path())
                || !List.of(new BlockPos(2, 0, 2)).equals(exported.region())) {
            failures.add("layout() 应导出相对原点的偏移（绝对 − 原点），实际 " + exported);
        } else {
            passed++;
        }

        // 5 · layout() / replaceLayout() 往返是不动点（原点非 null：偏移 + 原点逐点还原成绝对坐标）
        LevelDefinition refilled = new LevelDefinition();
        boolean refilledOk = refilled.replaceLayout(placed.layout());
        if (!refilledOk || !new BlockPos(1000, 64, -2000).equals(refilled.origin())
                || !placed.spawnPos().equals(refilled.spawnPos())
                || !placed.gatePos().equals(refilled.gatePos())
                || !placed.path().equals(refilled.path())
                || !placed.deployRegion().equals(refilled.deployRegion())) {
            failures.add("replaceLayout(layout()) 必须是不动点（origin 非 null 时绝对坐标逐点还原）");
        } else {
            passed++;
        }

        // 6 · origin 为 null 的那一组同样是不动点，且 layout() 的坐标就是绝对坐标本身
        LevelDefinition unanchored = new LevelDefinition();
        unanchored.setSpawnPos(new BlockPos(-3, 70, 4));
        unanchored.setGatePos(new BlockPos(8, 70, 4));
        unanchored.addPathPoint(new BlockPos(0, 70, 4));
        unanchored.addRegionTile(new BlockPos(1, 70, 4));
        LevelLayout unanchoredLayout = unanchored.layout();
        LevelDefinition unanchoredBack = new LevelDefinition();
        boolean unanchoredOk = unanchoredBack.replaceLayout(unanchoredLayout);
        if (unanchored.origin() != null || !unanchoredOk || !BlockPos.ZERO.equals(unanchoredBack.origin())
                || !unanchored.spawnPos().equals(unanchoredBack.spawnPos())
                || !unanchored.gatePos().equals(unanchoredBack.gatePos())
                || !unanchored.path().equals(unanchoredBack.path())
                || !unanchored.deployRegion().equals(unanchoredBack.deployRegion())) {
            failures.add("origin 为 null 时 layout() 的 origin 应为 ZERO，且往返仍是不动点");
        } else {
            passed++;
        }
        if (!new BlockPos(-3, 70, 4).equals(unanchoredLayout.spawn())
                || !new BlockPos(8, 70, 4).equals(unanchoredLayout.gate())
                || !List.of(new BlockPos(0, 70, 4)).equals(unanchoredLayout.path())) {
            failures.add("origin 未设定时 layout() 的坐标必须等于绝对坐标（偏移 == 绝对坐标，旧档口径）");
        } else {
            passed++;
        }

        // 7 · 原点 + 偏移溢出 int：必须抛，绝不静默回绕（本项目为 int 溢出付过一次死循环的代价）
        boolean addOverflowThrown = false;
        try {
            new LevelDefinition().replaceLayout(new LevelLayout(null, null, List.of(),
                    List.of(new BlockPos(2, 0, 0)), new BlockPos(Integer.MAX_VALUE - 1, 0, 0)));
        } catch (IllegalArgumentException expected) {
            addOverflowThrown = true;
        }
        if (!addOverflowThrown) {
            failures.add("原点 + 偏移超出 int 范围时 replaceLayout 必须抛 IllegalArgumentException（绝不截断）");
        } else {
            passed++;
        }

        // 8 · 反方向的减法同样要抛（绝对 − 原点也会溢出）
        LevelDefinition nearMin = new LevelDefinition();
        nearMin.setOrigin(new BlockPos(Integer.MIN_VALUE, 0, 0));
        nearMin.addPathPoint(BlockPos.ZERO);
        boolean subtractOverflowThrown = false;
        try {
            nearMin.layout();
        } catch (IllegalArgumentException expected) {
            subtractOverflowThrown = true;
        }
        if (!subtractOverflowThrown) {
            failures.add("绝对 − 原点超出 int 范围时 layout() 必须抛 IllegalArgumentException");
        } else {
            passed++;
        }

        // 9 · 可部署区超上限：返回 false 且一个字段都不写（报错与保留原布局由调用方决定）
        List<BlockPos> tooMany = new ArrayList<>(LevelDefinition.MAX_REGION_TILES + 1);
        for (int i = 0; i <= LevelDefinition.MAX_REGION_TILES; i++) {
            tooMany.add(new BlockPos(i, 0, 0));
        }
        LevelDefinition capped = new LevelDefinition();
        capped.setSpawnPos(new BlockPos(1, 1, 1));
        boolean cappedOk = capped.replaceLayout(new LevelLayout(null, null, List.of(), tooMany, BlockPos.ZERO));
        if (cappedOk || capped.spawnPos() == null || capped.regionTileCount() != 0) {
            failures.add("可部署区超过 MAX_REGION_TILES 时 replaceLayout 应返回 false 且不改动定义（不静默截断）");
        } else {
            passed++;
        }

        // 10 · 上限边界：恰好 MAX_REGION_TILES 格必须通过（不是"少一格才安全"）
        List<BlockPos> exactlyAtLimit = new ArrayList<>(LevelDefinition.MAX_REGION_TILES);
        for (int i = 0; i < LevelDefinition.MAX_REGION_TILES; i++) {
            exactlyAtLimit.add(new BlockPos(i, 0, 0));
        }
        LevelDefinition atLimit = new LevelDefinition();
        boolean atLimitOk = atLimit.replaceLayout(
                new LevelLayout(null, null, List.of(), exactlyAtLimit, BlockPos.ZERO));
        if (!atLimitOk || atLimit.regionTileCount() != LevelDefinition.MAX_REGION_TILES) {
            failures.add("可部署区恰好等于 MAX_REGION_TILES(" + LevelDefinition.MAX_REGION_TILES + ") 时必须通过");
        } else {
            passed++;
        }

        // 11 · clearLayoutInside（盒子罩住全部配置点 = 整份清空）：布局与锚点都清掉，但 waves / structure 原样保留
        //      （它们是"这一关是什么"，不是"在哪"）。无条件的"整份清空"入口已删除：
        //      留着它，下一个想清布局的人很可能顺手挑了它，于是刚修掉的"盒外的点被一起清掉"又回来了。
        LevelDefinition cleared = new LevelDefinition();
        cleared.setOrigin(new BlockPos(5, 6, 7));
        cleared.setSpawnPos(new BlockPos(5, 6, 7));
        cleared.setGatePos(new BlockPos(9, 6, 7));
        cleared.addPathPoint(new BlockPos(6, 6, 7));
        cleared.addRegionTile(new BlockPos(7, 6, 7));
        cleared.setWaves(placed.waves());
        cleared.setStructure(new StructureMeta(2, 3, 4, 5));
        cleared.clearLayoutInside(BuildBox.of(new BlockPos(5, 6, 7), new BlockPos(9, 6, 7)));
        if (cleared.origin() != null || cleared.spawnPos() != null || cleared.gatePos() != null
                || !cleared.path().isEmpty() || cleared.regionTileCount() != 0
                || cleared.waves().waves().isEmpty() || cleared.structure() == null
                || cleared.structure().blocks() != 5) {
            failures.add("clearLayoutInside 罩住全部点时必须清掉 spawn/gate/path/region 与 origin，"
                    + "但保留 waves 与 structure");
        } else {
            passed++;
        }

        // 12 · format 3 编解码往返：origin 与所有坐标逐点还原，且再导出逐字符相同
        LevelDefinition scenario = new LevelDefinition();
        scenario.setOrigin(new BlockPos(204, -48, 201));
        scenario.setSpawnPos(new BlockPos(206, -48, 201));
        scenario.setGatePos(new BlockPos(212, -48, 201));
        scenario.addPathPoint(new BlockPos(208, -48, 201));
        scenario.addRegionTile(new BlockPos(209, -48, 202));
        String scenarioJson = LevelJson.encode("相对坐标关卡", scenario);
        LevelJson.DecodeResult scenarioDecoded = LevelJson.decode(scenarioJson, known);
        LevelDefinition scenarioBack = scenarioDecoded.definition();
        if (!scenarioDecoded.ok() || scenarioDecoded.format() != LevelJson.FORMAT_VERSION || scenarioBack == null
                || !new BlockPos(204, -48, 201).equals(scenarioBack.origin())
                || !scenario.spawnPos().equals(scenarioBack.spawnPos())
                || !scenario.gatePos().equals(scenarioBack.gatePos())
                || !scenario.path().equals(scenarioBack.path())
                || !scenario.deployRegion().equals(scenarioBack.deployRegion())
                || !scenarioJson.equals(LevelJson.encode(scenarioDecoded.name(), scenarioBack))) {
            failures.add("format 3 的 origin 与全部坐标必须往返一致、再导出逐字符相同：" + scenarioDecoded.issues());
        } else {
            passed++;
        }

        // 13 · 写进文件的是偏移（2, 0, 0 而不是绝对的 206, -48, 201）——这一条是"跟着关卡走"的字面证据
        if (!scenarioJson.contains("  \"origin\": [204, -48, 201],")
                || !scenarioJson.contains("  \"spawn\": [2, 0, 0],")
                || !scenarioJson.contains("  \"gate\": [8, 0, 0],")) {
            failures.add("format 3 的 spawn / gate 必须写相对 origin 的偏移：\n" + scenarioJson);
        } else {
            passed++;
        }

        // 14 · 字段顺序：origin 插在 format 之后、name 之前（顺序是文件可 diff 的前提）
        int formatAt = scenarioJson.indexOf("\"format\":");
        int originAt = scenarioJson.indexOf("\"origin\":");
        int nameAt = scenarioJson.indexOf("\"name\":");
        if (formatAt < 0 || originAt < formatAt || nameAt < originAt) {
            failures.add("origin 必须排在 format 之后、name 之前：\n" + scenarioJson);
        } else {
            passed++;
        }

        // 15 · format 3 直接读：偏移按 origin 相加（不经过 encode，独立钉住"绝对 = 原点 + 偏移"）
        LevelJson.DecodeResult rebasedDecode = LevelJson.decode(
                "{\"format\":3,\"origin\":[100,-64,200],\"spawn\":[1,2,3],\"gate\":[0,0,0]}", known);
        LevelDefinition rebasedBack = rebasedDecode.definition();
        if (!rebasedDecode.ok() || rebasedBack == null
                || !new BlockPos(101, -62, 203).equals(rebasedBack.spawnPos())
                || !new BlockPos(100, -64, 200).equals(rebasedBack.gatePos())) {
            failures.add("format 3 的坐标必须解析成 origin + 偏移：" + rebasedDecode.issues());
        } else {
            passed++;
        }

        // 16 · format 2 仍可读：坐标按绝对坐标解释，origin 读成"未设定"（null），layout() 仍按 ZERO 换算
        //      ——"没设定"与"锚点恰好是 ZERO"必须可区分：前者 export 时还能按真实点位重新定锚
        LevelJson.DecodeResult absoluteOld = LevelJson.decode(
                "{\"format\":2,\"spawn\":[204,-48,201],\"gate\":[212,-48,201],"
                        + "\"deployRegion\":[[209,-48,201]],\"path\":[[208,-48,201]]}", known);
        LevelDefinition absoluteBack = absoluteOld.definition();
        if (!absoluteOld.ok() || absoluteBack == null || absoluteBack.origin() != null
                || !BlockPos.ZERO.equals(absoluteBack.layout().origin())
                || !new BlockPos(204, -48, 201).equals(absoluteBack.spawnPos())
                || !new BlockPos(212, -48, 201).equals(absoluteBack.gatePos())
                || !List.of(new BlockPos(208, -48, 201)).equals(absoluteBack.path())
                || !List.of(new BlockPos(209, -48, 201)).equals(absoluteBack.deployRegion())) {
            failures.add("format 2 的绝对坐标必须原样读入（origin = null、layout().origin() = ZERO）："
                    + absoluteOld.issues());
        } else {
            passed++;
        }

        // 17 · format 3 缺 origin：报一条 issue 且不产出定义（没有锚点只能猜，猜错就是整关搬错位置）
        LevelJson.DecodeResult missingOrigin = LevelJson.decode("{\"format\":3,\"spawn\":[1,2,3]}", known);
        if (missingOrigin.ok() || !issuesContain(missingOrigin.issues(), "origin")) {
            failures.add("format 3 缺 origin 字段应报错且不产出 definition：" + missingOrigin.issues());
        } else {
            passed++;
        }

        // 18 · LevelRecord 的 origin 存读往返（definition 的 NBT 与 spawn / gate / path 同处读写）
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION,
                ResourceLocation.fromNamespaceAndPath("aptest", "level_layout"));
        LevelRecord record = new LevelRecord(UUID.randomUUID(), "layout_record", dimension, 7L);
        record.definition().setOrigin(new BlockPos(300, 70, -400));
        record.definition().setSpawnPos(new BlockPos(302, 70, -400));
        record.definition().addPathPoint(new BlockPos(305, 70, -400));
        LevelRecord recordBack = LevelRecord.load(record.save());
        if (recordBack == null || !new BlockPos(300, 70, -400).equals(recordBack.definition().origin())
                || !new BlockPos(302, 70, -400).equals(recordBack.definition().spawnPos())
                || !List.of(new BlockPos(305, 70, -400)).equals(recordBack.definition().path())) {
            failures.add("LevelRecord 必须往返 definition 的 origin 锚点与坐标");
        } else {
            passed++;
        }

        // 19 · 缺 origin 键 ⇒ null（旧存档）：这条同时是键名的自检——按字符串删不掉就会读回非 null
        CompoundTag noOriginTag = record.save();
        noOriginTag.getCompound("definition").remove("origin");
        LevelRecord noOriginBack = LevelRecord.load(noOriginTag);
        if (noOriginBack == null || noOriginBack.definition().origin() != null) {
            failures.add("缺 origin 键的旧记录必须读成\"未设定\"（null ⇒ 偏移 == 绝对坐标）");
        } else {
            passed++;
        }

        // 20 · format 1 / 2 写了 origin：报一条 issue 且不产出 definition（那两版的坐标是绝对坐标，
        //      锚点一定会被忽略——静默收下会让作者以为自己已经按原点搬动了关卡，实际一格没动）
        LevelJson.DecodeResult anchoredLegacy = LevelJson.decode(
                "{\"format\":2,\"origin\":[100,-64,200],\"spawn\":[204,-48,201],"
                        + "\"gate\":[212,-48,201],\"deployRegion\":[[209,-48,201]],\"path\":[[208,-48,201]]}",
                known);
        if (anchoredLegacy.ok() || anchoredLegacy.definition() != null
                || !issuesContain(anchoredLegacy.issues(), "origin")) {
            failures.add("format 2 写了 origin 必须报错且不产出 definition：" + anchoredLegacy.issues());
        } else {
            passed++;
        }

        // 21 · clearLayoutInside：盒内的 spawn / gate / path / region 被清，盒外的点原样保留，origin 不动
        LevelDefinition boxScoped = new LevelDefinition();
        boxScoped.setOrigin(new BlockPos(0, 64, 0));
        boxScoped.setSpawnPos(new BlockPos(1, 64, 1));
        boxScoped.setGatePos(new BlockPos(9, 64, 9));
        boxScoped.addPathPoint(new BlockPos(2, 64, 2));
        boxScoped.addPathPoint(new BlockPos(30, 64, 30));
        boxScoped.addRegionTile(new BlockPos(3, 64, 3));
        boxScoped.addRegionTile(new BlockPos(40, 64, 40));
        boxScoped.clearLayoutInside(BuildBox.of(new BlockPos(0, 64, 0), new BlockPos(9, 64, 9)));
        if (boxScoped.spawnPos() != null || boxScoped.gatePos() != null
                || !List.of(new BlockPos(30, 64, 30)).equals(boxScoped.path())
                || !List.of(new BlockPos(40, 64, 40)).equals(boxScoped.deployRegion())
                || !new BlockPos(0, 64, 0).equals(boxScoped.origin())) {
            failures.add("clearLayoutInside 必须只清盒内的点（盒外的 path / region 与 origin 都要保留）");
        } else {
            passed++;
        }

        // 22 · clearLayoutInside 清空整份布局（盒内全清）时，origin 也要归 null
        LevelDefinition boxCleared = new LevelDefinition();
        boxCleared.setOrigin(new BlockPos(5, 64, 5));
        boxCleared.setSpawnPos(new BlockPos(5, 64, 5));
        boxCleared.addPathPoint(new BlockPos(6, 64, 5));
        boxCleared.clearLayoutInside(BuildBox.of(new BlockPos(0, 64, 0), new BlockPos(9, 64, 9)));
        if (boxCleared.origin() != null || boxCleared.spawnPos() != null || !boxCleared.path().isEmpty()) {
            failures.add("clearLayoutInside 把布局清空后，origin 必须一起归 null");
        } else {
            passed++;
        }

        // 23 · clearLayoutInside 只擦一个不留点的盒子：一个点都不改（盒子与配置互不相干）
        LevelDefinition boxElsewhere = new LevelDefinition();
        boxElsewhere.setOrigin(new BlockPos(100, 64, 100));
        boxElsewhere.setSpawnPos(new BlockPos(100, 64, 100));
        boxElsewhere.clearLayoutInside(BuildBox.of(new BlockPos(0, 64, 0), new BlockPos(9, 64, 9)));
        if (boxElsewhere.spawnPos() == null
                || !new BlockPos(100, 64, 100).equals(boxElsewhere.origin())) {
            failures.add("clearLayoutInside 对盒外配置必须零改动（spawn 与 origin 都不动）");
        } else {
            passed++;
        }

        // 24 · copyLayoutFrom：「origin 未设定」这个状态本身也要拷过去（layout() 的 origin 永远非 null，
        //      只走 replaceLayout 会把"没定锚"变成"锚点 = ZERO"，导出的偏移因此整体错位）
        LevelDefinition unanchoredSource = new LevelDefinition();
        unanchoredSource.setSpawnPos(new BlockPos(204, -48, 201));
        unanchoredSource.addPathPoint(new BlockPos(208, -48, 201));
        LevelDefinition copyTarget = new LevelDefinition();
        copyTarget.setOrigin(new BlockPos(1000, 64, -1000));
        copyTarget.setGatePos(new BlockPos(1010, 64, -1000));
        boolean copied = copyTarget.copyLayoutFrom(unanchoredSource);
        if (!copied || copyTarget.origin() != null || copyTarget.gatePos() != null
                || !new BlockPos(204, -48, 201).equals(copyTarget.spawnPos())
                || !List.of(new BlockPos(208, -48, 201)).equals(copyTarget.path())) {
            failures.add("copyLayoutFrom 必须把\"未设定锚点\"一起拷过去（目标 origin 仍为 null）");
        } else {
            passed++;
        }

        // 25 · copyLayoutFrom：source 有锚点时逐点相同、origin 相等（与 replaceLayout 的语义一致）
        LevelDefinition anchoredSource = new LevelDefinition();
        anchoredSource.setOrigin(new BlockPos(204, -48, 201));
        anchoredSource.setSpawnPos(new BlockPos(206, -48, 201));
        anchoredSource.addPathPoint(new BlockPos(208, -48, 200));
        anchoredSource.addRegionTile(new BlockPos(209, -48, 201));
        LevelDefinition anchoredCopy = new LevelDefinition();
        boolean copiedAnchored = anchoredCopy.copyLayoutFrom(anchoredSource);
        if (!copiedAnchored || !new BlockPos(204, -48, 201).equals(anchoredCopy.origin())
                || !new BlockPos(206, -48, 201).equals(anchoredCopy.spawnPos())
                || !List.of(new BlockPos(208, -48, 200)).equals(anchoredCopy.path())
                || !List.of(new BlockPos(209, -48, 201)).equals(anchoredCopy.deployRegion())) {
            failures.add("copyLayoutFrom 对已定锚的 source 必须逐点相同、origin 相等");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 结构存取的纯逻辑面（第 1 步，共 12 条）：{@code format: 2} 的 {@code structure} 段、{@code format: 1}
     * 的兼容读取、未知字段白名单、版本闸，以及体积上限的边界（恰好不超 / 多一格就超）。
     *
     * <p>存取本体（结构模板的捕获与摆放）需要真实 {@code ServerLevel}，
     * 裸 JVM 测不了——那部分靠游戏内实测，这里只钉能被纯逻辑覆盖的契约。
     */
    private static int testLevelStructure(List<String> failures) {
        int passed = 0;
        Predicate<String> known = defId -> defId.startsWith("enemy_");

        // 1 · format 2 + structure 段往返：size / blocks 逐字段相等
        LevelDefinition structured = new LevelDefinition();
        structured.setSpawnPos(new BlockPos(1, 2, 3));
        structured.setStructure(new StructureMeta(48, 16, 32, 12345));
        String structuredText = LevelJson.encode("结构关卡", structured);
        LevelJson.DecodeResult decoded = LevelJson.decode(structuredText, known);
        LevelDefinition decodedDefinition = decoded.definition();
        StructureMeta back = decodedDefinition == null ? null : decodedDefinition.structure();
        if (!decoded.ok() || decoded.format() != LevelJson.FORMAT_VERSION || decoded.legacyFormat() || back == null
                || back.sizeX() != 48 || back.sizeY() != 16 || back.sizeZ() != 32 || back.blocks() != 12345) {
            failures.add("format 2 的 structure 段应往返一致（48/16/32 + 12345），问题：" + decoded.issues());
        } else {
            passed++;
        }

        // 2 · 往返恒等 + 排版：structure 压成一行；没有结构时不写这个键（省略即缺省）
        String secondPass = decodedDefinition == null ? "" : LevelJson.encode(decoded.name(), decodedDefinition);
        if (!structuredText.equals(secondPass)
                || !structuredText.contains("  \"structure\": {\"size\": [48, 16, 32], \"blocks\": 12345}")
                || LevelJson.encode(new LevelDefinition()).contains("\"structure\"")) {
            failures.add("structure 段应固定排版 / 往返恒等，且无结构时不写键：\n" + structuredText);
        } else {
            passed++;
        }

        // 3 · 缺 structure 键 → 无结构且不报错（format 2 的普通关卡，仍可读：坐标是绝对坐标）
        LevelJson.DecodeResult plain = LevelJson.decode("{\"format\":2,\"spawn\":[1,2,3]}", known);
        if (!plain.ok() || plain.format() != 2 || plain.legacyFormat()
                || plain.definition().structure() != null) {
            failures.add("format 2 缺 structure 键应解成「无结构」且不报错：" + plain.issues());
        } else {
            passed++;
        }

        // 4 · format 1 的文件仍可读：标记为旧版单文件关卡、无结构，再写出即升级成 format 3
        LevelJson.DecodeResult legacy = LevelJson.decode("{\"format\":1,\"spawn\":[1,2,3]}", known);
        if (!legacy.ok() || !legacy.legacyFormat() || legacy.format() != LevelJson.LEGACY_FORMAT_VERSION
                || legacy.definition().structure() != null
                || !LevelJson.encode(legacy.name(), legacy.definition()).contains("\"format\": 3,")) {
            failures.add("format 1 的文件必须仍可读、标记为旧版、无结构，并升级写成 format 3：" + legacy.issues());
        } else {
            passed++;
        }

        // 5 · 拼错的 structur 属于未知字段 → 报错（顶层白名单生效，不被静默忽略）
        LevelJson.DecodeResult typo = LevelJson.decode("{\"format\":2,\"structur\":{\"size\":[1,2,3]}}", known);
        if (typo.ok() || !issuesContain(typo.issues(), "structur")) {
            failures.add("拼错的 structur 必须作为未知字段报错（白名单生效）：" + typo.issues());
        } else {
            passed++;
        }

        // 6 · format 4（来自更新版本）→ 版本不受支持
        LevelJson.DecodeResult newer = LevelJson.decode("{\"format\":4,\"structure\":{\"size\":[1,2,3]}}", known);
        if (newer.ok() || !issuesContain(newer.issues(), "不受支持")) {
            failures.add("format: 4 应报「文件格式版本 4 不受支持」：" + newer.issues());
        } else {
            passed++;
        }

        // 7 · 体积上限边界：256 × 384 × 256 恰好等于上限，多一格（加高或加宽）就超
        long limit = StructureMeta.maxVolume(-64, 320);
        long exactlyAtLimit = StructureMeta.volumeOf(256, 384, 256);
        long oneBlockTaller = StructureMeta.volumeOf(256, 385, 256);
        long oneBlockWider = StructureMeta.volumeOf(257, 384, 256);
        if (limit != 25165824L || exactlyAtLimit != limit
                || oneBlockTaller <= limit || oneBlockWider <= limit) {
            failures.add("体积上限应为 256*256*384 = 25165824：恰好等于不超、多一格就超（实际 " + limit + " / "
                    + exactlyAtLimit + " / " + oneBlockTaller + " / " + oneBlockWider + "）");
        } else {
            passed++;
        }

        // 8 · structure 段内部的错误必须报：缺 size / 负 blocks / 未知字段 / format 1 里写了结构
        LevelJson.DecodeResult missingSize = LevelJson.decode("{\"format\":2,\"structure\":{\"blocks\":5}}", known);
        LevelJson.DecodeResult negative = LevelJson.decode(
                "{\"format\":2,\"structure\":{\"size\":[1,2,3],\"blocks\":-1}}", known);
        LevelJson.DecodeResult strayKey = LevelJson.decode(
                "{\"format\":2,\"structure\":{\"size\":[1,2,3],\"block\":1}}", known);
        LevelJson.DecodeResult legacyWithStructure = LevelJson.decode(
                "{\"format\":1,\"structure\":{\"size\":[1,2,3]}}", known);
        if (missingSize.ok() || !issuesContain(missingSize.issues(), "size")
                || negative.ok() || !issuesContain(negative.issues(), "负")
                || strayKey.ok() || !issuesContain(strayKey.issues(), "block")
                || legacyWithStructure.ok()) {
            failures.add("structure 段内的错误必须报（缺 size / 负 blocks / 未知字段 / format 1 写结构）："
                    + missingSize.issues() + " | " + negative.issues() + " | " + strayKey.issues() + " | "
                    + legacyWithStructure.issues());
        } else {
            passed++;
        }

        // 9 · blocks 可省略（缺省 0），size 仍然必须读出来
        LevelJson.DecodeResult noBlocks = LevelJson.decode("{\"format\":2,\"structure\":{\"size\":[4,5,6]}}", known);
        StructureMeta sizeOnly = noBlocks.definition() == null ? null : noBlocks.definition().structure();
        if (!noBlocks.ok() || sizeOnly == null || sizeOnly.blocks() != 0 || sizeOnly.volume() != 120L) {
            failures.add("structure.blocks 可省略（缺省 0），size 仍应读出 [4,5,6]：" + noBlocks.issues());
        } else {
            passed++;
        }

        // 10 · 世界高度闸（体积闸之前的第二道闸）：整段落在 [minBuildHeight, maxBuildHeight) 内，
        //      上界排他——maxBuildHeight 那一格是世界之外，写成 <= 会让"顶部多一格"通过
        boolean insideWorld = StructureMeta.fitsBuildHeight(-64, 319, -64, 320);
        boolean belowWorld = StructureMeta.fitsBuildHeight(-70, 300, -64, 320);
        boolean topOutOfWorld = StructureMeta.fitsBuildHeight(0, 320, -64, 320);
        if (!insideWorld || belowWorld || topOutOfWorld
                || StructureMeta.fitsBuildHeight(320, 320, -64, 320)) {
            failures.add("世界高度闸应整段落在 [minBuildHeight, maxBuildHeight) 内："
                    + "-64..319 通过、-70..300 拒绝、0..320 拒绝、320..320 拒绝（上界排他）");
        } else {
            passed++;
        }

        // 11 · 足迹闸（体积闸之前的闸）：水平两条边都必须 ≤ 256；竖直单边 ≤ 世界高度。
        //      重点是 300×1×1 这种"体积很小但极长"的盒子——体积闸永远拦不住它。
        boolean footprintAtLimit = StructureMeta.fitsFootprint(256, 256, StructureMeta.MAX_FOOTPRINT);
        boolean footprintTooWideX = StructureMeta.fitsFootprint(257, 256, StructureMeta.MAX_FOOTPRINT);
        boolean footprintTooWideZ = StructureMeta.fitsFootprint(256, 257, StructureMeta.MAX_FOOTPRINT);
        boolean footprintThinOkay = StructureMeta.fitsFootprint(256, 1, StructureMeta.MAX_FOOTPRINT)
                && StructureMeta.fitsFootprint(1, 256, StructureMeta.MAX_FOOTPRINT);
        boolean heightAtLimit = StructureMeta.fitsHeight(384, -64, 320);
        boolean heightOverLimit = StructureMeta.fitsHeight(385, -64, 320);
        if (StructureMeta.MAX_FOOTPRINT != 256 || !footprintAtLimit || footprintTooWideX || footprintTooWideZ
                || !footprintThinOkay || !heightAtLimit || heightOverLimit) {
            failures.add("足迹闸应为 256：256×256 通过、257 任一水平边拒绝、256×1 / 1×256 通过；"
                    + "竖直 384 通过、385 拒绝");
        } else {
            passed++;
        }

        // 12 · 大文件提示阈值：严格大于 4 MiB 才提示（阈值本身不提示）
        if (StructureMeta.LARGE_FILE_BYTES != 4194304L
                || StructureMeta.isLargeFile(StructureMeta.LARGE_FILE_BYTES)
                || !StructureMeta.isLargeFile(StructureMeta.LARGE_FILE_BYTES + 1L)
                || !StructureMeta.isLargeFile(70L * 1024L * 1024L)) {
            failures.add("大文件提示阈值应为 4 MiB 且严格大于才提示："
                    + "4 MiB 不提示、4 MiB+1 提示、70 MB 提示");
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * Sponge Schematic v2 的纯格式编解码（{@link SpongeSchematic}）：YZX 顺序 / LEB128 varint / 调色板 /
     * block entity / 错误路径。
     *
     * <p>全部跑在裸 JVM 里：这里只用 {@code CompoundTag} 与 {@code int[]}，不碰注册表、不碰世界。
     * 两个"写了也不报错、只会摆错"的坑各有一条<b>按规格独立计算</b>的断言：坐标顺序写反（YZX → XYZ）
     * 与 varint 跨字节（调色板 > 127 项）。两端自洽的往返测试抓不住它们，所以期望值都在测试里重算一遍。
     */
    private static int testSpongeSchematic(List<String> failures) {
        int passed = 0;

        // 1 · YZX 公式：3×2×5 三边互不相等，任何转置都会算到别的位置上。
        //     期望下标按规格 (y * length + z) * width + x 在测试里独立算，不复用被测方法。
        int width = 3;
        int height = 2;
        int length = 5;
        int volume = width * height * length;
        List<String> orderedPalette = new ArrayList<>();
        for (int i = 0; i < volume; i++) {
            orderedPalette.add("minecraft:test_block_" + i);
        }
        int[] orderedData = new int[volume];
        boolean indexFormulaMatches = true;
        for (int y = 0; y < height; y++) {
            for (int z = 0; z < length; z++) {
                for (int x = 0; x < width; x++) {
                    int specIndex = (y * length + z) * width + x;
                    if (SpongeSchematic.indexOf(x, y, z, width, length) != specIndex) {
                        indexFormulaMatches = false;
                    }
                    // 每格一个不同的值（x + 3y + 6z，30 格 30 个值）：交换坐标后不可能还落在同一格
                    orderedData[specIndex] = x + width * (y + height * z);
                }
            }
        }
        if (!indexFormulaMatches) {
            failures.add("indexOf 必须等于规格公式 (y * length + z) * width + x：3×2×5 逐位置比对失败");
        } else {
            passed++;
        }

        // 2 · 同一份数据过 encode → decode：逐位置比对索引（YZX 写反在这里必然露馅，且位置会点名）
        SpongeSchematic.Decoded ordered = SpongeSchematic.decode(SpongeSchematic.encode(
                width, height, length, 3953, orderedPalette, orderedData, List.of()));
        String firstSlip = "";
        if (ordered.ok() && ordered.blockData().length == volume) {
            for (int y = 0; y < height && firstSlip.isEmpty(); y++) {
                for (int z = 0; z < length && firstSlip.isEmpty(); z++) {
                    for (int x = 0; x < width; x++) {
                        int specIndex = (y * length + z) * width + x;
                        int expected = x + width * (y + height * z);
                        if (ordered.blockData()[specIndex] != expected) {
                            firstSlip = "位置 (" + x + "," + y + "," + z + ") 的下标 " + specIndex + " 应是 " + expected
                                    + "，实际 " + ordered.blockData()[specIndex];
                            break;
                        }
                    }
                }
            }
        } else {
            firstSlip = "解码失败或长度不对：" + ordered.issues();
        }
        if (!firstSlip.isEmpty()) {
            failures.add("3×2×5 的 YZX 往返应逐位置一致：" + firstSlip);
        } else {
            passed++;
        }

        // 3 · varint 多字节：调色板 200 项 → 索引会用到 128..199，必然跨字节。
        //     断言 BlockData 的字节数等于"能装下这些索引的最短 LEB128 长度"（独立算），
        //     且确实比"一格一字节"更长——不写 varint 的实现会在这里露出原形。
        List<String> bigPalette = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            bigPalette.add("minecraft:test_palette_" + i);
        }
        int[] bigData = new int[40];
        for (int i = 0; i < bigData.length; i++) {
            bigData[i] = (i * 37) % 200;
        }
        CompoundTag bigTag = SpongeSchematic.encode(4, 2, 5, 3953, bigPalette, bigData, List.of());
        SpongeSchematic.Decoded bigDecoded = SpongeSchematic.decode(bigTag);
        int expectedBytes = 0;
        for (int value : bigData) {
            expectedBytes += varIntLength(value);
        }
        int rawBytes = bigTag.getByteArray("BlockData").length;
        if (!bigDecoded.ok() || !Arrays.equals(bigDecoded.blockData(), bigData)
                || rawBytes != expectedBytes || rawBytes <= bigData.length) {
            failures.add("200 项调色板的 varint 往返应一致：BlockData 应为 " + expectedBytes + " 字节、实际 "
                    + rawBytes + "，索引往返 " + (bigDecoded.ok() ? Arrays.equals(bigDecoded.blockData(), bigData) : false)
                    + "，问题：" + bigDecoded.issues());
        } else {
            passed++;
        }

        // 4 · varint 单值边界：0 / 127 / 128 / 16383 / 16384 各占 1/1/2/2/3 字节，合计 9 字节
        List<String> boundaryPalette = new ArrayList<>();
        for (int i = 0; i <= 16384; i++) {
            boundaryPalette.add("minecraft:test_boundary_" + i);
        }
        int[] boundaryData = {0, 127, 128, 16383, 16384};
        CompoundTag boundaryTag = SpongeSchematic.encode(5, 1, 1, 3953, boundaryPalette, boundaryData, List.of());
        SpongeSchematic.Decoded boundaryDecoded = SpongeSchematic.decode(boundaryTag);
        int boundaryBytes = boundaryTag.getByteArray("BlockData").length;
        if (!boundaryDecoded.ok() || !Arrays.equals(boundaryDecoded.blockData(), boundaryData) || boundaryBytes != 9) {
            failures.add("varint 边界 0/127/128/16383/16384 应往返一致、共 9 字节（实际 " + boundaryBytes
                    + " 字节），问题：" + boundaryDecoded.issues());
        } else {
            passed++;
        }

        // 5 · 空区域（全空气）：调色板只有 1 项、PaletteMax = 1、索引全 0
        CompoundTag airTag = SpongeSchematic.encode(4, 1, 1, 3953, List.of("minecraft:air"), new int[4], null);
        SpongeSchematic.Decoded airDecoded = SpongeSchematic.decode(airTag);
        if (!airDecoded.ok() || airTag.getInt("PaletteMax") != 1 || airDecoded.palette().size() != 1
                || !"minecraft:air".equals(airDecoded.palette().get(0))
                || airDecoded.blockData().length != 4 || airDecoded.blockData()[3] != 0) {
            failures.add("全空气区域应只有 1 项调色板（PaletteMax = 1）且索引全为 0：" + airDecoded.issues());
        } else {
            passed++;
        }

        // 6 · 带属性的方块状态字符串（规格里的 palette 键就是这种形式）必须原样往返，顺序也不能变
        List<String> propertyPalette = List.of("minecraft:air",
                "minecraft:oak_stairs[facing=north,half=bottom]",
                "minecraft:oak_log[axis=y]");
        int[] propertyData = {0, 1, 2};
        SpongeSchematic.Decoded propertyDecoded = SpongeSchematic.decode(
                SpongeSchematic.encode(3, 1, 1, 3953, propertyPalette, propertyData, List.of()));
        if (!propertyDecoded.ok() || !propertyDecoded.palette().equals(propertyPalette)) {
            failures.add("带属性的方块状态字符串必须原样往返：" + propertyPalette + " → " + propertyDecoded.palette());
        } else {
            passed++;
        }

        // 7 · 尺寸三边原样往返（含 1×1×1 与 256×1×1），且 Width/Height/Length 必须写成 short
        List<String> widePalette = List.of("minecraft:air", "minecraft:stone");
        CompoundTag tinyTag = SpongeSchematic.encode(1, 1, 1, 3953, List.of("minecraft:air"), new int[1], List.of());
        SpongeSchematic.Decoded tiny = SpongeSchematic.decode(tinyTag);
        int[] wideData = new int[256];
        wideData[255] = 1;
        CompoundTag wideTag = SpongeSchematic.encode(256, 1, 1, 3953, widePalette, wideData, List.of());
        SpongeSchematic.Decoded wide = SpongeSchematic.decode(wideTag);
        if (!tiny.ok() || tiny.width() != 1 || tiny.height() != 1 || tiny.length() != 1
                || !wide.ok() || wide.width() != 256 || wide.height() != 1 || wide.length() != 1
                || wide.blockData().length != 256 || wide.blockData()[255] != 1
                || wideTag.getTagType("Width") != Tag.TAG_SHORT
                || wideTag.getTagType("Height") != Tag.TAG_SHORT
                || wideTag.getTagType("Length") != Tag.TAG_SHORT) {
            failures.add("尺寸三边应原样往返（1×1×1 与 256×1×1），且三边都写成 short："
                    + tiny.issues() + " / " + wide.issues());
        } else {
            passed++;
        }

        // 8 · 缺字段 / 版本不是 2 → 报中文问题，不抛空指针
        CompoundTag wrongVersion = new CompoundTag();
        wrongVersion.putInt("Version", 1);
        CompoundTag missingWidth = new CompoundTag();
        missingWidth.putInt("Version", SpongeSchematic.SCHEMA_VERSION);
        missingWidth.putShort("Height", (short) 1);
        missingWidth.putShort("Length", (short) 1);
        SpongeSchematic.Decoded emptyTag = SpongeSchematic.decode(new CompoundTag());
        SpongeSchematic.Decoded oldVersion = SpongeSchematic.decode(wrongVersion);
        SpongeSchematic.Decoded noWidth = SpongeSchematic.decode(missingWidth);
        SpongeSchematic.Decoded nullTag = SpongeSchematic.decode(null);
        if (emptyTag.ok() || !issuesContain(emptyTag.issues(), "Version")
                || oldVersion.ok() || !issuesContain(oldVersion.issues(), "版本")
                || noWidth.ok() || !issuesContain(noWidth.issues(), "Width")
                || nullTag.ok()) {
            failures.add("缺字段 / 版本不是 2 / null 都必须报中文问题而不是抛异常："
                    + emptyTag.issues() + " | " + oldVersion.issues() + " | " + noWidth.issues()
                    + " | " + nullTag.issues());
        } else {
            passed++;
        }

        // 9 · BlockData 被截断 → 说清楚是 BlockData 的问题，而不是崩在数组越界上
        CompoundTag truncated = SpongeSchematic.encode(4, 1, 1, 3953, widePalette, new int[] {0, 1, 0, 1}, List.of());
        byte[] fullBlockData = truncated.getByteArray("BlockData");
        truncated.putByteArray("BlockData", new byte[] {fullBlockData[0], fullBlockData[1]});
        SpongeSchematic.Decoded cut = SpongeSchematic.decode(truncated);
        if (cut.ok() || !issuesContain(cut.issues(), "BlockData")) {
            failures.add("BlockData 截断应报「BlockData 提前结束」：" + cut.issues());
        } else {
            passed++;
        }

        // 10 · block entity 往返：Pos 相对坐标 + Id + 负载；负载里不能重复存 Id/Pos
        CompoundTag chestPayload = new CompoundTag();
        chestPayload.putString("LootTable", "minecraft:chests/simple_dungeon");
        chestPayload.putBoolean("Lock", false);
        SpongeSchematic.BlockEntity chest = new SpongeSchematic.BlockEntity(
                new BlockPos(1, 2, 3), "minecraft:chest", chestPayload);
        int[] chestData = new int[60];
        // 3×4×5 里 (1,2,3) 的 YZX 下标 = (2*5+3)*3+1 = 40，把它写成箱子那一项
        chestData[40] = 1;
        SpongeSchematic.Decoded withEntity = SpongeSchematic.decode(SpongeSchematic.encode(
                3, 4, 5, 3953, widePalette, chestData, List.of(chest)));
        SpongeSchematic.BlockEntity entityBack = withEntity.blockEntities().isEmpty()
                ? null : withEntity.blockEntities().get(0);
        if (!withEntity.ok() || withEntity.blockEntities().size() != 1 || entityBack == null
                || !entityBack.pos().equals(new BlockPos(1, 2, 3))
                || !"minecraft:chest".equals(entityBack.id())
                || !"minecraft:chests/simple_dungeon".equals(entityBack.data().getString("LootTable"))
                || entityBack.data().contains("Pos") || entityBack.data().contains("Id")) {
            failures.add("block entity 应往返（相对坐标 + Id + 负载，负载里不重复存 Id/Pos）：" + withEntity.issues());
        } else {
            passed++;
        }

        // 11 · 越界索引必须在写盘前被拒绝：写出去的文件是坏的，读回来只会是"某格莫名变成别的方块"
        boolean rejectedOutOfRange = false;
        try {
            SpongeSchematic.encode(2, 1, 1, 3953, List.of("minecraft:air"), new int[] {0, 5}, List.of());
        } catch (IllegalArgumentException expected) {
            rejectedOutOfRange = true;
        }
        if (!rejectedOutOfRange) {
            failures.add("调色板索引越界时 encode 必须拒绝，不能写出坏文件");
        } else {
            passed++;
        }

        // 12 · 调色板索引来自文件内容，是不可信输入：它同时决定"分配多大"。
        //      a) Integer.MAX_VALUE → 旧实现 maxId + 1 溢出成负数，Collections.nCopies 抛 IllegalArgumentException（穿透契约）；
        //      b) 10 亿 → 旧实现照它分配 4~8 GB，直接 OOM 崩服。
        //      两条都断言"返回 issues"，不是"抛异常"——所以断言里包了 catch（见 paletteIndexRejected）：
        //      实现一旦改回直接分配数组，这里拿到的是失败而不是把 /ap selftest 打崩。
        if (!paletteIndexRejected(Integer.MAX_VALUE)) {
            failures.add("调色板索引 Integer.MAX_VALUE 必须返回 issues（不能溢出后抛异常）");
        } else {
            passed++;
        }
        if (!paletteIndexRejected(1_000_000_000)) {
            failures.add("调色板索引 10 亿必须返回 issues（不能照它分配数组，那是 OOM）");
        } else {
            passed++;
        }
        // 13 · PaletteMax 与实际项数不符 → 整份拒绝（不是"按实际项数凑合读"）
        CompoundTag paletteMaxTag = SpongeSchematic.encode(2, 1, 1, 3953, widePalette, new int[] {0, 1}, List.of());
        paletteMaxTag.putInt("PaletteMax", 3);
        SpongeSchematic.Decoded paletteMaxBad = SpongeSchematic.decode(paletteMaxTag);
        if (paletteMaxBad.ok() || !issuesContain(paletteMaxBad.issues(), "PaletteMax")) {
            failures.add("PaletteMax 与实际项数不符必须报问题：" + paletteMaxBad.issues());
        } else {
            passed++;
        }
        return passed;
    }

    /**
     * 造一份调色板索引为 {@code id} 的最小结构文件（1×1×1、BlockData 合法），交给
     * {@link SpongeSchematic#decode} 并断言它<b>返回问题</b>而不是抛异常。
     *
     * <p>断言必须包 catch：被测的正是"不抛异常"这条契约，让异常穿透就等于让 /ap selftest 自己崩掉。
     * {@link OutOfMemoryError} 也一并兜住——那正是"索引 10 亿"这条用例本来要复现的症状。
     */
    private static boolean paletteIndexRejected(int id) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Version", SpongeSchematic.SCHEMA_VERSION);
        tag.putShort("Width", (short) 1);
        tag.putShort("Height", (short) 1);
        tag.putShort("Length", (short) 1);
        tag.putInt("PaletteMax", 1);
        CompoundTag palette = new CompoundTag();
        palette.putInt("minecraft:air", id);
        tag.put("Palette", palette);
        tag.putByteArray("BlockData", new byte[] {0});
        try {
            SpongeSchematic.Decoded decoded = SpongeSchematic.decode(tag);
            return !decoded.ok() && !decoded.issues().isEmpty();
        } catch (RuntimeException | OutOfMemoryError e) {
            return false;
        }
    }

    /** LEB128 的字节数：< 128 一字节、< 16384 两字节、< 2097152 三字节……（断言用，与实现各自独立）。 */
    private static int varIntLength(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("varint 不接受负数：" + value);
        }
        if (value < 0x80) {
            return 1;
        }
        if (value < 0x4000) {
            return 2;
        }
        if (value < 0x200000) {
            return 3;
        }
        if (value < 0x10000000) {
            return 4;
        }
        return 5;
    }

    /** 问题列表里有没有任意一条包含某个片段（断言用：问题文本里带具体键名 / 波次号）。 */
    private static boolean issuesContain(List<String> issues, String fragment) {
        for (String issue : issues) {
            if (issue.contains(fragment)) {
                return true;
            }
        }
        return false;
    }
}

