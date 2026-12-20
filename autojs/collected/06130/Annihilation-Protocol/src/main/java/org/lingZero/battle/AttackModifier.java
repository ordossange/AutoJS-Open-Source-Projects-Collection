package org.lingZero.battle;

/**
 * 运行期攻击修正（技能/临时效果的最小契约）。
 *
 * <p>只做“基础 AttackSpec → effective AttackSpec”的纯变换；不持久化、不做持续时间，
 * 由上层（技能/状态系统）决定何时添加、移除。MVP 用一个 +1 范围实现验证契约。
 */
@FunctionalInterface
public interface AttackModifier {
    AttackSpec apply(AttackSpec base);
}
