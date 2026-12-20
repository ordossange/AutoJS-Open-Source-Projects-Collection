package org.lingZero.battle;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;

/**
 * 网格分区的**分配表 + 格子坐标系**（"同维度多实例"的地基）。纯逻辑，不接触世界。
 *
 * <p>它在文档里的位置：`Temp/关卡实例化与维度声明_验证与设计总结.md` §2.3 记录的类型是
 * `DimensionGrid{dimension, origin, cellSize, gridX, gridZ, layoutVersion}`（注册表层的参数holder）与
 * `CellAllocator`（分配表）。本类**只承担后者**：`origin` 恒为 `(0,0)`（决策 2 = 甲案），
 * `dimension` 与 `layoutVersion` 属于注册表层，不在本类。
 *
 * <p>约定：
 * <ul>
 *   <li>`cellSize` 必须是 16 的正整数倍 —— 格子按区块对齐，一个区块只属于一个格子；</li>
 *   <li>格索引恒为非负且落在 `[0, gridX) × [0, gridZ)` 内；格坐标系原点固定 `(0,0)`；
 *       世界坐标用 floordiv 换算，**越界一律拒绝**（不静默取整）；</li>
 *   <li>分配顺序确定（先 z 后 x 找第一个空位），便于测试与复现；</li>
 *   <li>状态迁移：`FREE → RESERVED → ACTIVE → CLEANING → FREE`，且 `RESERVED` 也能直接进 `CLEANING`；
 *       非法迁移一律拒绝且**零副作用**；</li>
 *   <li>`RESERVED` 是**准备阶段**，会写入世界（结构预载 / 落点 / 区块票据），
 *       因此"还没开打就取消"同样要进 `CLEANING` —— **没有**"直接释放"的捷径；</li>
 *   <li>**只允许服务端主线程调用**（内部用 HashMap，无同步；`reserve` 为 O(capacity) 线性扫描）。</li>
 * </ul>
 */
public final class CellAllocator {
    private static final int CHUNK_SIZE = 16;
    /** "没有格子"的哨兵值（格索引恒非负，故不与任何合法键冲突）。 */
    public static final long NO_CELL = -1L;

    /** 一个格子的占用信息。 */
    public record Assignment(UUID levelId, CellState state) {
    }

    public enum ReserveOutcome {
        /** 分配成功。 */
        OK,
        /** 该关卡已经占了一个格子（幂等重入，不是错误）。 */
        ALREADY_ASSIGNED,
        /** 网格已满。 */
        FULL
    }

    public record ReserveResult(ReserveOutcome outcome, long cell) {
        public boolean ok() {
            return outcome == ReserveOutcome.OK;
        }
    }

    /** 世界坐标（或格子键）解析的三态结果：越界 / 空闲 / 已占用。 */
    public enum SlotKind {
        OUT_OF_BOUNDS,
        FREE,
        OCCUPIED
    }

    public record Slot(SlotKind kind, @Nullable UUID levelId, @Nullable CellState state) {
        static Slot outOfBounds() {
            return new Slot(SlotKind.OUT_OF_BOUNDS, null, null);
        }

        static Slot free() {
            return new Slot(SlotKind.FREE, null, null);
        }

        public boolean isOccupied() {
            return kind == SlotKind.OCCUPIED;
        }
    }

    private final int cellSize;
    private final int gridX;
    private final int gridZ;
    private final long capacity;
    /** 格子键 → 占用信息（FREE 不入表）。 */
    private final Map<Long, Assignment> cells = new HashMap<>();
    /** 关卡 → 它占用的格子键。 */
    private final Map<UUID, Long> byLevel = new HashMap<>();

    public CellAllocator(GridSpec spec) {
        this(spec.cellSize(), spec.gridX(), spec.gridZ());
    }

    public CellAllocator(int cellSize, int gridX, int gridZ) {
        if (cellSize <= 0 || cellSize % CHUNK_SIZE != 0) {
            throw new IllegalArgumentException("cellSize 必须是 16 的正整数倍：" + cellSize);
        }
        if (gridX <= 0 || gridZ <= 0) {
            throw new IllegalArgumentException("网格尺寸必须为正：" + gridX + "x" + gridZ);
        }
        this.cellSize = cellSize;
        this.gridX = gridX;
        this.gridZ = gridZ;
        this.capacity = Math.multiplyExact((long) gridX, (long) gridZ);
    }

    public int cellSize() {
        return cellSize;
    }

    public int gridX() {
        return gridX;
    }

    public int gridZ() {
        return gridZ;
    }

    public long capacity() {
        return capacity;
    }

    public int usedCells() {
        return cells.size();
    }

    public boolean inBounds(int cellX, int cellZ) {
        return cellX >= 0 && cellX < gridX && cellZ >= 0 && cellZ < gridZ;
    }

    /** 格子索引 → 键；越界返回 {@link #NO_CELL}（这是唯一对外暴露的编码入口）。 */
    public long cellKey(int cellX, int cellZ) {
        return inBounds(cellX, cellZ) ? (long) cellX << 32 | cellZ & 0xFFFFFFFFL : NO_CELL;
    }

    /** 键 → 格索引 X；非法键返回 {@link Integer#MIN_VALUE}。 */
    public int keyCellX(long cell) {
        return cell == NO_CELL ? Integer.MIN_VALUE : (int) (cell >> 32);
    }

    /** 键 → 格索引 Z；非法键返回 {@link Integer#MIN_VALUE}。 */
    public int keyCellZ(long cell) {
        return cell == NO_CELL ? Integer.MIN_VALUE : (int) cell;
    }

    public int cellX(int worldX) {
        return Math.floorDiv(worldX, cellSize);
    }

    public int cellZ(int worldZ) {
        return Math.floorDiv(worldZ, cellSize);
    }

    /** 世界坐标 → 格子键；越界返回 {@link #NO_CELL}。 */
    public long keyAt(int worldX, int worldZ) {
        return cellKey(cellX(worldX), cellZ(worldZ));
    }

    public long keyAt(BlockPos pos) {
        return keyAt(pos.getX(), pos.getZ());
    }

    /** 世界坐标 → 三态槽位（命令面/注册表应该用这个，而不是先取键再猜状态）。 */
    public Slot resolve(int worldX, int worldZ) {
        return resolveCell(keyAt(worldX, worldZ));
    }

    public Slot resolve(BlockPos pos) {
        return resolve(pos.getX(), pos.getZ());
    }

    /** 格子键 → 三态槽位；非法键返回 {@link SlotKind#OUT_OF_BOUNDS}。 */
    public Slot resolveCell(long cell) {
        if (cell == NO_CELL || !inBounds(keyCellX(cell), keyCellZ(cell))) {
            return Slot.outOfBounds();
        }
        Assignment assignment = cells.get(cell);
        return assignment == null ? Slot.free() : new Slot(SlotKind.OCCUPIED, assignment.levelId(), assignment.state());
    }

    /**
     * 为一个关卡保留一个空格子。
     *
     * @return `OK` + 格子键；该关卡已占用时 `ALREADY_ASSIGNED`；容量满时 `FULL`（两者都带 {@link #NO_CELL}）
     */
    public ReserveResult reserve(UUID levelId) {
        Objects.requireNonNull(levelId, "levelId");
        Long existing = byLevel.get(levelId);
        if (existing != null) {
            return new ReserveResult(ReserveOutcome.ALREADY_ASSIGNED, NO_CELL);
        }
        for (int cz = 0; cz < gridZ; cz++) {
            for (int cx = 0; cx < gridX; cx++) {
                long cell = cellKey(cx, cz);
                if (!cells.containsKey(cell)) {
                    assign(cell, levelId, CellState.RESERVED);
                    return new ReserveResult(ReserveOutcome.OK, cell);
                }
            }
        }
        return new ReserveResult(ReserveOutcome.FULL, NO_CELL);
    }

    /**
     * 按持久化映射还原一个占用（重启后由注册表调用，**不要**用 replay reserve 还原——
     * reserve 的结果取决于调用顺序，会让关卡整体错位且不报错）。
     *
     * <p>**仅限载入期**：该关卡在分配器里必须还没有条目（已有则返回 false，**不搬家**）。
     * 运行期要把某个关卡就位到指定格键请用 {@link #reassign(long, UUID, CellState)}。
     *
     * @return 是否还原成功；格子越界/已被占用/该关卡已占用/状态为 {@link CellState#FREE} 时返回 false
     */
    public boolean restore(long cell, UUID levelId, CellState state) {
        Objects.requireNonNull(levelId, "levelId");
        Objects.requireNonNull(state, "state");
        if (state == CellState.FREE || cell == NO_CELL || !inBounds(keyCellX(cell), keyCellZ(cell))) {
            return false;
        }
        if (cells.containsKey(cell) || byLevel.containsKey(levelId)) {
            return false;
        }
        assign(cell, levelId, state);
        return true;
    }

    /**
     * 把某关卡**就位到指定格键**并置为该状态（**格键不变**）。供状态机之外的"就地纠偏"使用：
     * 例如从 VICTORY 直接重开（CLEANING → ACTIVE 不是合法迁移，但**绝不能把关卡搬到别的格**）。
     *
     * <p><b>只受理格键不变的调用</b>：{@code cell} 必须等于该关卡当前占用的格键（或者它本来就还没有条目）。
     * 传一个别处的格键会返回 false —— 搬格只能走 {@link #beginCleaning} → {@link #finishCleaning} → {@link #reserve}。
     * 若在这里直接改掉旧占用，旧格会立刻被别的关卡 reserve，而上一关的 {@code buildBox} 还压在那片地上。
     *
     * @return 是否就位成功；格键非法、状态为 {@link CellState#FREE}、该格已被**别的**关卡占用、
     *         或该关卡已在**另一个**格键上时返回 false 且零副作用
     */
    public boolean reassign(long cell, UUID levelId, CellState state) {
        Objects.requireNonNull(levelId, "levelId");
        Objects.requireNonNull(state, "state");
        if (state == CellState.FREE || cell == NO_CELL || !inBounds(keyCellX(cell), keyCellZ(cell))) {
            return false;
        }
        Assignment holder = cells.get(cell);
        if (holder != null && !holder.levelId().equals(levelId)) {
            return false;
        }
        Long previous = byLevel.get(levelId);
        if (previous != null && previous != cell) {
            // 搬格必须经过 CLEANING：放行就等于"不清理就把旧格腾给别人"
            return false;
        }
        assign(cell, levelId, state);
        return true;
    }

    /** RESERVED → ACTIVE（关卡开始）。 */
    public boolean activate(UUID levelId) {
        return transition(levelId, CellState.RESERVED, CellState.ACTIVE);
    }

    /**
     * RESERVED / ACTIVE → CLEANING（交给清理系统）。
     *
     * <p>**RESERVED 也必须走清理**：准备阶段会写入世界（结构预载/落点/区块票据），
     * 因此"还没开打就取消"同样可能有残留，不能直接释放。见决策 Q5。
     */
    public boolean beginCleaning(UUID levelId) {
        return transition(levelId, CellState.RESERVED, CellState.CLEANING)
                || transition(levelId, CellState.ACTIVE, CellState.CLEANING);
    }

    /** CLEANING → FREE（清理系统确认四项指纹全等后调用）。 */
    public boolean finishCleaning(UUID levelId) {
        return free(levelId, CellState.CLEANING);
    }

    /**
     * 强制释放（**异常路径**）：清理器崩溃、关卡记录丢失、重启后遇到卡在 CLEANING 的格子等。
     * 调用方**必须**打 WARN 日志并自行决定后续（重新入清理队列或接受残留）。
     *
     * @return 是否确实释放了一个格子
     */
    public boolean forceRelease(UUID levelId) {
        if (!byLevel.containsKey(levelId)) {
            return false;
        }
        release(levelId);
        return true;
    }

    private boolean transition(UUID levelId, CellState from, CellState to) {
        Long cell = byLevel.get(levelId);
        if (cell == null) {
            return false;
        }
        Assignment assignment = cells.get(cell);
        if (assignment == null || assignment.state() != from) {
            return false;
        }
        cells.put(cell, new Assignment(assignment.levelId(), to));
        return true;
    }

    private boolean free(UUID levelId, CellState expected) {
        Long cell = byLevel.get(levelId);
        if (cell == null) {
            return false;
        }
        Assignment assignment = cells.get(cell);
        if (assignment == null || assignment.state() != expected) {
            return false;
        }
        release(levelId);
        return true;
    }

    private void assign(long cell, UUID levelId, CellState state) {
        cells.put(cell, new Assignment(levelId, state));
        byLevel.put(levelId, cell);
    }

    private void release(UUID levelId) {
        Long cell = byLevel.remove(levelId);
        if (cell != null) {
            cells.remove(cell);
        }
    }

    public boolean isAssigned(UUID levelId) {
        return byLevel.containsKey(levelId);
    }

    /** @return 该关卡占用的格子键；未分配返回 {@link #NO_CELL} */
    public long cellOf(UUID levelId) {
        Long cell = byLevel.get(levelId);
        return cell == null ? NO_CELL : cell;
    }

    /**
     * @return 该关卡的状态；**未分配返回空**（不要用 FREE 表达"未知/没这回事"——
     *         越界坐标与陈旧 UUID 都会落到这里，下游据此拒绝而不是放心重分配）
     */
    public Optional<CellState> stateOf(UUID levelId) {
        Long cell = byLevel.get(levelId);
        if (cell == null) {
            return Optional.empty();
        }
        Assignment assignment = cells.get(cell);
        return assignment == null ? Optional.empty() : Optional.of(assignment.state());
    }

    public Optional<Assignment> assignmentOf(UUID levelId) {
        Long cell = byLevel.get(levelId);
        if (cell == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(cells.get(cell));
    }

    /** 占用中的"格键 → 占用信息"快照（注册表持久化用）。 */
    public Map<Long, Assignment> snapshot() {
        return Map.copyOf(cells);
    }
}
