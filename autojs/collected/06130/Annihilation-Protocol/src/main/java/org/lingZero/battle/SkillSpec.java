package org.lingZero.battle;

import java.util.List;
import java.util.Objects;

/** 技能定义（纯数据）：只描述持续时间/冷却/攻击修正。 */
public record SkillSpec(String id, int durationTicks, int cooldownTicks, List<AttackModifier> modifiers) {
    public SkillSpec {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(modifiers, "modifiers");
        if (id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (durationTicks <= 0) {
            throw new IllegalArgumentException("durationTicks must be > 0");
        }
        if (cooldownTicks < 0) {
            throw new IllegalArgumentException("cooldownTicks must be >= 0");
        }
        if (modifiers.isEmpty()) {
            throw new IllegalArgumentException("modifiers must not be empty");
        }
        modifiers = List.copyOf(modifiers);
    }
}
