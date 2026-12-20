package org.lingZero.entity;

import org.lingZero.battle.DamageKind;

/**
 * 敌人类型定义。MVP 只有一个条目，后续扩展只需在此登记。
 *
 * <p>字段语义：{@code def} 是**物理固定值减免**（伤害 {@code ATK − def}，减法不是百分比，负值按 0 处理）；
 * {@code res} 是**法术百分比减免**（{@code ATK × (1 − res)}，结算时钳到 {@code [0,1]}）；
 * {@code damageKind} 是该单位出手时的结算口径（物理/法术/真实）。攻守两侧共用同一套规则，
 * 所以同一个字段在"我方打出去"和"挨打"时含义一致。
 * 敌人没有攻击范围概念，故刻意不带 range（那是 {@link OperatorDefinition} 的字段）。
 */
public record EnemyDefinition(String id, float maxHp, float attackDamage, double moveSpeed, int blockCost,
        int attackIntervalTicks, double def, double res, DamageKind damageKind) {
}
