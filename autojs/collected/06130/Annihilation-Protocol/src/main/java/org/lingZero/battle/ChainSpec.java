package org.lingZero.battle;

/**
 * 链术跳跃参数。
 *
 * <p>{@code maxJumps} 是**额外跳跃次数**：2 = 主目标 + 2 跳，共 3 个目标。
 * {@code jumpRadius} 按格距离（水平切比雪夫）搜索下一跳；{@code jumpFalloff}
 * 是每跳伤害倍率，MVP 默认 1.0，具体数值由内容调整。
 */
public record ChainSpec(int maxJumps, double jumpRadius, double jumpFalloff) {
    /** 非链术攻击的占位值。 */
    public static final ChainSpec NONE = new ChainSpec(0, 0.0, 1.0);

    public ChainSpec {
        if (maxJumps < 0) {
            throw new IllegalArgumentException("maxJumps must be >= 0");
        }
        if (!Double.isFinite(jumpRadius) || jumpRadius < 0.0) {
            throw new IllegalArgumentException("jumpRadius must be finite and >= 0");
        }
        if (!Double.isFinite(jumpFalloff) || jumpFalloff < 0.0 || jumpFalloff > 1.0) {
            throw new IllegalArgumentException("jumpFalloff must be in [0,1]");
        }
    }

    public boolean enabled() {
        return maxJumps > 0;
    }
}
