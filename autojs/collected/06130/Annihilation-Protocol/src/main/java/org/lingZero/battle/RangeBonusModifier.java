package org.lingZero.battle;

import java.util.Objects;

/** 临时攻击范围 +N 的 modifier；按格集合做 Minkowski 扩展。 */
public record RangeBonusModifier(int amount) implements AttackModifier {
    public RangeBonusModifier {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
    }

    @Override
    public AttackSpec apply(AttackSpec base) {
        Objects.requireNonNull(base, "base");
        if (amount == 0) {
            return base;
        }
        return base.withRange(base.range().expanded(amount));
    }
}
