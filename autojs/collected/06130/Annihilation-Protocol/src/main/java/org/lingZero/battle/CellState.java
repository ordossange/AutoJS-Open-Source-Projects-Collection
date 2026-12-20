package org.lingZero.battle;

/**
 * 关卡格子（网格分区里的一个槽位）的生命周期状态。
 *
 * <p>关键约定：**释放是一个状态机，不是一个动作**。格子必须在 `CLEANING` 里被真正清干净
 * （"四项指纹全等"：方块状态哈希 / 方块实体集合 / 实体列表 / 计划刻数）之后，才允许回到 `FREE`
 * 再次参与分配；否则"已释放但没清干净"的格子会被立刻重分配并继承上一关的残留。
 * 指纹的**内容判定**由清理系统负责，分配器只保证**迁移顺序**。
 *
 * <p>与 {@link LevelState} 的映射（由前者的定义直接推导，非新增规则）：
 * <ul>
 *   <li>`IDLE`（已配置未开打）→ {@link #RESERVED}</li>
 *   <li>`RUNNING` / `PAUSED` → {@link #ACTIVE}（暂停仍占用格子，绝不能被重分配）</li>
 *   <li>`VICTORY` / `DEFEAT`（本局已结束，等待清理）→ {@link #CLEANING}</li>
 * </ul>
 */
public enum CellState {
    /** 空闲，可被分配。 */
    FREE,
    /**
     * 已保留给某个关卡，处于**准备阶段**（结构预载 / 落点 / 区块票据都可能已经写入世界），
     * 因此取消准备同样要进入 {@link #CLEANING} —— 没有"直接释放"的捷径。
     */
    RESERVED,
    /** 关卡正在运行。 */
    ACTIVE,
    /** 关卡已结束，等待清理系统清空（清理完成后由调用方校验指纹再置 FREE）。 */
    CLEANING;

    public static CellState forLevelState(LevelState state) {
        return switch (state) {
            case IDLE -> RESERVED;
            case RUNNING, PAUSED -> ACTIVE;
            case VICTORY, DEFEAT -> CLEANING;
        };
    }
}
