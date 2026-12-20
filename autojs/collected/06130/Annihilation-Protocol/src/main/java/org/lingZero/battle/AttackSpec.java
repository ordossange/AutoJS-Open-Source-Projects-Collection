package org.lingZero.battle;

import java.util.Objects;

/**
 * 普攻规格：选目标范围 + 攻击模式 + 伤害包。
 *
 * <p>MVP 支持 SINGLE/SPLASH/CHAIN；Delivery、EffectBundle 等后续再组合进来。
 * 非 CHAIN 攻击的 {@code chain} 必须是 {@link ChainSpec#NONE}。
 */
public record AttackSpec(AttackPattern pattern, AttackRange range, HitShape splashShape,
        double splashFalloff, DamagePacket damage, ChainSpec chain) {
    public AttackSpec {
        Objects.requireNonNull(pattern, "pattern");
        Objects.requireNonNull(range, "range");
        Objects.requireNonNull(splashShape, "splashShape");
        Objects.requireNonNull(damage, "damage");
        Objects.requireNonNull(chain, "chain");
        if (!Double.isFinite(splashFalloff) || splashFalloff < 0.0 || splashFalloff > 1.0) {
            throw new IllegalArgumentException("splashFalloff must be in [0,1]");
        }
        if (pattern != AttackPattern.CHAIN && chain.enabled()) {
            throw new IllegalArgumentException("only CHAIN may carry an enabled ChainSpec");
        }
    }

    /** 只替换选目标范围，保留攻击模式/溅射/链术/伤害包。 */
    public AttackSpec withRange(AttackRange newRange) {
        return new AttackSpec(pattern, newRange, splashShape, splashFalloff, damage, chain);
    }

    public static AttackSpec single(AttackRange range, DamageKind kind) {
        return new AttackSpec(AttackPattern.SINGLE, range, HitShape.SINGLE, 1.0,
                DamagePacket.normal(kind), ChainSpec.NONE);
    }

    public static AttackSpec splash(AttackRange range, DamageKind kind) {
        return splash(range, kind, HitShape.SQUARE_3X3, 1.0);
    }

    public static AttackSpec splash(AttackRange range, DamageKind kind, HitShape shape, double falloff) {
        return new AttackSpec(AttackPattern.SPLASH, range, shape, falloff,
                DamagePacket.splash(kind), ChainSpec.NONE);
    }

    public static AttackSpec allBlocked(AttackRange range, DamageKind kind) {
        return new AttackSpec(AttackPattern.ALL_BLOCKED, range, HitShape.SINGLE, 1.0,
                DamagePacket.normal(kind), ChainSpec.NONE);
    }

    public static AttackSpec chain(AttackRange range, DamageKind kind, ChainSpec chain) {
        Objects.requireNonNull(chain, "chain");
        if (!chain.enabled()) {
            throw new IllegalArgumentException("CHAIN requires maxJumps > 0");
        }
        return new AttackSpec(AttackPattern.CHAIN, range, HitShape.SINGLE, 1.0,
                DamagePacket.normal(kind), chain);
    }
}
