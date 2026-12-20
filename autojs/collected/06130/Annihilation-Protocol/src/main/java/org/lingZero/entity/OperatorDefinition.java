package org.lingZero.entity;

import org.lingZero.battle.AttackRange;
import org.lingZero.battle.CombatProfile;
import org.lingZero.battle.DamageKind;

/**
 * 干员类型定义。
 *
 * <p>基础属性：{@code def} 是**物理固定值减免**（伤害 {@code ATK − def}，减法不是百分比，负值按 0 处理）；
 * {@code res} 是**法术百分比减免**（{@code ATK × (1 − res)}，结算时钳到 {@code [0,1]}）。
 * 战斗部分收在 {@link CombatProfile}：MVP 只有基础普攻，未来技能/召唤等在其上追加。
 *
 * <p>{@code redeployCooldownTicks} 是该干员离场后所属**槽位**的再部署冷却（决策 E1：计时绑定槽位，
 * 时长在离场那一刻从本定义读出，之后改卡组不影响已在转的冷却）。
 * {@code cost} 是**部署该干员消耗的 DP 点数**（整数值，单位就是 DP；扣费/退款由 runtime 侧按方案
 * §5/§6 执行，本记录只承载数值）。
 *
 * <p>旧构造器保留为「单体普攻」的便捷入口，避免现有定义调用点被迫迁移。
 */
public record OperatorDefinition(String id, float maxHp, float attackDamage, int blockCapacity,
        int attackIntervalTicks, double def, double res, int redeployCooldownTicks, int cost,
        CombatProfile combatProfile) {
    /** 兼容构造器：把原来的 attackRange + damageKind 收成单体 CombatProfile。 */
    public OperatorDefinition(String id, float maxHp, float attackDamage, int blockCapacity,
            int attackIntervalTicks, double def, double res, AttackRange attackRange, DamageKind damageKind,
            int redeployCooldownTicks, int cost) {
        this(id, maxHp, attackDamage, blockCapacity, attackIntervalTicks, def, res, redeployCooldownTicks,
                cost, CombatProfile.single(attackRange, damageKind));
    }

    /** 兼容访问器：现有战斗/实体代码仍可按旧字段读取。 */
    public AttackRange attackRange() {
        return combatProfile.basicAttack().range();
    }

    public DamageKind damageKind() {
        return combatProfile.basicAttack().damage().kind();
    }
}
