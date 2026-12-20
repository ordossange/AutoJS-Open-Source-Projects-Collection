package org.lingZero.battle;

import java.util.Objects;

/**
 * 一次攻击的伤害属性数据包。
 *
 * <p>本轮只用 {@link #kind()} 走 {@link DamageRules}；{@code element} 与
 * {@code canKill}/{@code isEnvironment} 先保留，不参与结算。
 */
public record DamagePacket(DamageKind kind, AttackType attackType, ElementType element,
        boolean canKill, boolean isEnvironment) {
    public DamagePacket {
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(attackType, "attackType");
        Objects.requireNonNull(element, "element");
    }

    public static DamagePacket normal(DamageKind kind) {
        return new DamagePacket(kind, AttackType.NORMAL, ElementType.NONE, true, false);
    }

    public static DamagePacket splash(DamageKind kind) {
        return new DamagePacket(kind, AttackType.SPLASH, ElementType.NONE, true, false);
    }
}
