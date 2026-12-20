package org.lingZero.battle;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** 最小技能表；本轮只有一个调试技能。 */
public final class SkillRegistry {
    public static final SkillSpec DEBUG_RANGE_UP = new SkillSpec(
            "debug_range_up", 40, 60, java.util.List.of(new RangeBonusModifier(1)));
    public static final SkillSpec DEBUG_RANGE_BIG = new SkillSpec(
            "debug_range_big", 40, 60, java.util.List.of(new RangeBonusModifier(2)));

    private static final Map<String, SkillSpec> SKILLS = new LinkedHashMap<>();

    static {
        SKILLS.put(DEBUG_RANGE_UP.id(), DEBUG_RANGE_UP);
        SKILLS.put(DEBUG_RANGE_BIG.id(), DEBUG_RANGE_BIG);
    }

    private SkillRegistry() {
    }

    public static Optional<SkillSpec> skill(String id) {
        return Optional.ofNullable(SKILLS.get(id));
    }

    public static Collection<String> ids() {
        return SKILLS.keySet();
    }

    public static Collection<SkillSpec> skills() {
        return SKILLS.values();
    }
}
