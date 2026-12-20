package org.lingZero.battle;

/**
 * 网格参数（决策 2 = 甲案：**单格大小固定为代码常量**，只有"每世界格数量"可由配置调整）。
 *
 * <p>生产取值：`GridSpec.derived(Config.levelCapacity)`（见 `runtime/LevelGrids`）。
 * {@link #LAYOUT_VERSION} 标识"格边长 + 原点"这套布局约定：**改 `CELL_SIZE` 必须递增它并走迁移**，
 * 因为格↔世界的映射会整体改变（决策 6：不一致时拒绝加载、禁止静默重映射）。
 * 只改格数量（gridX/gridZ）**不改变映射**，调大永远安全。
 */
public record GridSpec(int cellSize, int gridX, int gridZ) {
    /** 布局约定版本：`CELL_SIZE` / 原点一变就必须递增。 */
    public static final int LAYOUT_VERSION = 1;
    /** 单格边长（方块）：16 区块 = 256 格 ⇒ 一格 256×256，覆盖全 Y 轴。 */
    public static final int CELL_SIZE = 256;
    /** 默认"每世界格数量"（配置项 `Config.levelCapacity` 的默认值）。 */
    public static final int DEFAULT_CAPACITY = 256;
    /** 默认格阵：容量 256 → 16×16。 */
    public static final GridSpec CONVENTION = derived(DEFAULT_CAPACITY);

    /**
     * 由"格数量"派生格阵形状（形状对超平坦实例世界无意义，故自动派生）。
     * 有效容量 = `gridX × gridZ ≥ capacity`，且至多超出 `gridX - 1` 格。
     */
    public static GridSpec derived(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("格数量必须为正：" + capacity);
        }
        int gridX = (int) Math.ceil(Math.sqrt(capacity));
        int gridZ = (int) Math.ceil(capacity / (double) gridX);
        return new GridSpec(CELL_SIZE, gridX, gridZ);
    }

    /** 每维度可容纳的关卡数上限（派生格阵的有效容量）。 */
    public long capacity() {
        return (long) gridX * (long) gridZ;
    }
}
