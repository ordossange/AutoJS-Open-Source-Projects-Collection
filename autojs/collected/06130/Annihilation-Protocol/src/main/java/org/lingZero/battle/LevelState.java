package org.lingZero.battle;

/**
 * 关卡状态机。五个状态之间的迁移：
 * <pre>
 * IDLE --start--> RUNNING <--resume-- PAUSED
 * RUNNING --参与者不在场--> PAUSED
 * RUNNING --蓝门归零--> DEFEAT --reset--> IDLE
 * RUNNING --剩余与存活均为 0 且蓝门存活 且所有波次已触发--> VICTORY --reset--> IDLE
 * PAUSED --reset--> IDLE
 * </pre>
 */
public enum LevelState {
    IDLE,
    RUNNING,
    PAUSED,
    VICTORY,
    DEFEAT;

    public boolean isFinished() {
        return this == VICTORY || this == DEFEAT;
    }

    /** 本局是否还"开着"（RUNNING 或 PAUSED）：接管、快照、暂停判定都看它。 */
    public boolean isActive() {
        return this == RUNNING || this == PAUSED;
    }

    /** 只有 IDLE / VICTORY / DEFEAT 能开局；PAUSED 必须先 resume（否则等于用 start 偷偷跳过暂停）。 */
    public boolean canStart() {
        return this == IDLE || this == VICTORY || this == DEFEAT;
    }

    /** 关卡时钟（levelTicks）只在真正推进时走：PAUSED 冻结。 */
    public boolean advancesClock() {
        return this == RUNNING;
    }

    /**
     * 卡组/卡组覆盖项能否被编辑（决策 E3/E4）：**仅 IDLE**。
     * RUNNING / PAUSED 一律锁定——作战中改卡组等于凭空换人，暂停中改则破坏"暂停快照"的一致性。
     */
    public boolean canEditDeck() {
        return this == IDLE;
    }
}
