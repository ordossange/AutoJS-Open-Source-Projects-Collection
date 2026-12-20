package org.lingZero.battle;

/**
 * 一次攻击的执行结果。
 *
 * <p>{@code executed} 决定要不要进冷却/播动画；{@code applied} 表示至少一个目标
 * 真的被命中/生效；{@code damageDealt} 可以为 0。三者不能合并。
 */
public record AttackOutcome(boolean executed, boolean applied, int hitCount, double damageDealt) {
    public static AttackOutcome notExecuted() {
        return new AttackOutcome(false, false, 0, 0.0);
    }

    public static AttackOutcome single(boolean applied, double damageDealt) {
        return new AttackOutcome(true, applied, applied ? 1 : 0, applied ? damageDealt : 0.0);
    }
}
