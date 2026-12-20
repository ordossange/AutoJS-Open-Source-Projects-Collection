package org.lingZero.battle;

/**
 * 技能状态机的纯逻辑部分（可被裸 JVM selftest 覆盖）：
 * active 到期 → cooldown；cooldown 到期或无意义 (0,0) → 删除。
 *
 * <p>冷却从 activeUntilTick 起算，而不是从“发现到期的那一 tick”起算；
 * 即使某 tick 漏跑，也不会把冷却整体推迟。
 */
public final class SkillRules {
    private SkillRules() {
    }

    /** next == null 表示删除；否则 next 是下一条状态（原状态未变时等于入参）。 */
    public record Transition(LevelSkillState next, boolean remove) {
    }

    public static Transition tick(LevelSkillState state, SkillSpec spec, long levelTicks) {
        if (state.activeUntilTick() > 0L && state.activeUntilTick() <= levelTicks) {
            long cooldownUntil = state.activeUntilTick() + spec.cooldownTicks();
            if (cooldownUntil <= levelTicks) {
                return new Transition(null, true);
            }
            return new Transition(new LevelSkillState(
                    state.entityId(), spec.id(), 0L, cooldownUntil), false);
        }
        if (state.activeUntilTick() == 0L && state.cooldownUntilTick() > 0L
                && state.cooldownUntilTick() <= levelTicks) {
            return new Transition(null, true);
        }
        if (state.activeUntilTick() == 0L && state.cooldownUntilTick() == 0L) {
            return new Transition(null, true);
        }
        return new Transition(state, false);
    }
}
