package org.lingZero.battle;

/** 普攻的攻击模式。MVP 只实现单体与溅射；链术/ALL_BLOCKED 等后续追加。 */
public enum AttackPattern {
    SINGLE,
    SPLASH,
    CHAIN,
    ALL_BLOCKED
}
