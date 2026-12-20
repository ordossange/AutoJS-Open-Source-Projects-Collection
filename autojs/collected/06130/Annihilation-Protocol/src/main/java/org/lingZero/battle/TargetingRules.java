package org.lingZero.battle;

/**
 * 目标可选性（纯逻辑，可被 /ap selftest 覆盖）。
 *
 * <p>方舟特例：干员**总是**打自己阻挡的敌人（被自己挡住即视为贴身），
 * 射程只决定"额外"能打到哪些格。所以这里是"或"而不是"且"：
 * {@code blockedBySelf || inRange}。写成"且"会让近战干员在有射程之后反而打不到身上那只。
 */
public final class TargetingRules {
    private TargetingRules() {
    }

    public static boolean canAttack(boolean blockedBySelf, boolean inRange) {
        return blockedBySelf || inRange;
    }
}
