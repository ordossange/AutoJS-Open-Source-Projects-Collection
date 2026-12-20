package org.lingZero.battle;

import java.util.Objects;

/**
 * 干员的战斗配置。MVP 只有基础普攻；未来技能/召唤等作为独立列表/接口追加。
 */
public record CombatProfile(AttackSpec basicAttack) {
    public CombatProfile {
        Objects.requireNonNull(basicAttack, "basicAttack");
    }

    public static CombatProfile single(AttackRange range, DamageKind kind) {
        return new CombatProfile(AttackSpec.single(range, kind));
    }

    public static CombatProfile splash(AttackRange range, DamageKind kind) {
        return new CombatProfile(AttackSpec.splash(range, kind));
    }

    public static CombatProfile chain(AttackRange range, DamageKind kind, ChainSpec chain) {
        return new CombatProfile(AttackSpec.chain(range, kind, chain));
    }

    public static CombatProfile allBlocked(AttackRange range, DamageKind kind) {
        return new CombatProfile(AttackSpec.allBlocked(range, kind));
    }
}
