package org.lingZero.battle;

import java.util.Objects;
import java.util.UUID;

/**
 * 技能持久化状态（schema 12）。
 *
 * <p>时间基准是 LevelRecord.levelTicks，不是墙钟；只存截止 tick，
 * 不存 remaining/cooldown 计数。activeUntilTick 与 cooldownUntilTick
 * 最多一个处于未来；两者都过期时条目应删除。
 *
 * @param entityId         干员实体 UUID
 * @param skillId          技能定义 id（SkillRegistry 解析）
 * @param activeUntilTick  技能生效截止 tick；0 表示不在 active
 * @param cooldownUntilTick 冷却截止 tick；0 表示不在冷却
 */
public record LevelSkillState(UUID entityId, String skillId, long activeUntilTick, long cooldownUntilTick) {
    public LevelSkillState {
        Objects.requireNonNull(entityId, "entityId");
        Objects.requireNonNull(skillId, "skillId");
        if (skillId.isBlank()) {
            throw new IllegalArgumentException("skillId must not be blank");
        }
        if (activeUntilTick < 0L || cooldownUntilTick < 0L) {
            throw new IllegalArgumentException("deadlines must be >= 0");
        }
        if (activeUntilTick > 0L && cooldownUntilTick > 0L) {
            throw new IllegalArgumentException("active and cooldown cannot both be set");
        }
    }

    public boolean active(long levelTicks) {
        return activeUntilTick > levelTicks;
    }

    public boolean cooling(long levelTicks) {
        return activeUntilTick == 0L && cooldownUntilTick > levelTicks;
    }

    public boolean expired(long levelTicks) {
        return activeUntilTick <= levelTicks && cooldownUntilTick <= levelTicks;
    }
}
