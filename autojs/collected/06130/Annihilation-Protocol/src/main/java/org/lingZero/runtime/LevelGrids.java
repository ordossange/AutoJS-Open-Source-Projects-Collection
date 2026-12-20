package org.lingZero.runtime;

import org.lingZero.Config;
import org.lingZero.battle.GridSpec;

/**
 * 关卡格阵的运行时取值：`cellSize` 用固定约定值，格阵容量取配置项。
 *
 * <p>为什么这么分：格↔世界的映射只由 `cellSize` 决定，把它做成可配置会让所有已分配格整体重映射
 * （决策 6 的"声明/状态不一致"场景），所以它只能是代码常量；而"最多能开多少关"是纯容量问题，
 * 交给服主配置（超大型服务器可以调大）。
 *
 * <p>映射放在 `runtime` 而不是 `battle`：`battle` 不得依赖任何其它自有包（含 `Config`）。
 */
public final class LevelGrids {
    private LevelGrids() {
    }

    /** 生效的格阵：单格大小取固定约定值，格数量取配置项并按需派生形状。 */
    public static GridSpec configured() {
        return GridSpec.derived(Config.levelCapacity);
    }
}
