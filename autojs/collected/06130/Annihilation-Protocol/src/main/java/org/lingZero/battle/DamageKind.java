package org.lingZero.battle;

/**
 * 伤害类型（结算口径，纯逻辑）。
 *
 * <p>刻意不叫 DamageType：那个名字撞原版的 {@code net.minecraft.world.damagesource.DamageType}，
 * 本类描述的是"怎么算伤害"，与原版伤害来源体系无关。
 * 元素伤害依赖技能系统，本轮不做。
 */
public enum DamageKind {
    /** 物理：{@code ATK − DEF}，DEF 是固定值减免。 */
    PHYSICAL,
    /** 法术：{@code ATK × (1 − RES)}，RES 是百分比减免。 */
    ARTS,
    /** 真实：直接取 {@code ATK}，不吃 DEF / RES。 */
    TRUE
}
