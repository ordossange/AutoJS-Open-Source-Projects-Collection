package org.lingZero.battle;

import net.minecraft.util.Mth;

/**
 * 伤害结算（纯逻辑，可被 /ap selftest 覆盖）。
 *
 * <p>公式：物理 {@code ATK − DEF}；法术 {@code ATK × (1 − RES)}；真实 {@code ATK}。
 * 三种类型共用**保底 5% 攻击力**：{@code max(结果, ATK × 0.05)}。
 *
 * <p>保底**不能**退化成 {@code clamp(结果, 0, +∞)}：原版 {@code LivingEntity#actuallyHurt}
 * 是 {@code setHealth(health − dmg)}，负伤害会**回血**。{@code max} 防的是 **DEF 造成的负结果**
 * （{@code ATK − DEF < 0}）；**负 ATK** 则由入口的 {@code Math.max(0.0, atk)} 负责——两者分工不同，不能互相替代。
 *
 * <p>顺序也是约定：入口先做有限性校验，再钳 DEF / RES。
 * {@link Mth#clamp} 对 NaN 是**放行**的（{@code p < min ? min : Math.min(p, max)} 两路都不拦），
 * 所以不能指望钳制拦住 NaN——NaN 会一路穿透进实体血量。
 */
public final class DamageRules {
    /** 保底系数：最终伤害不低于攻击力的 5%（三种类型通用）。 */
    private static final double MIN_RATIO = 0.05;

    private DamageRules() {
    }

    /**
     * 结算一次伤害。
     *
     * <p>入参任一不是有限数（NaN / ±∞）时返回 0：宁可零伤害，也不要把 NaN 写进血量。
     * 这一步的日志由调用方（runtime）负责记——{@code battle} 不得依赖自有包。
     */
    public static double resolve(DamageKind kind, double atk, double def, double res) {
        if (!Double.isFinite(atk) || !Double.isFinite(def) || !Double.isFinite(res)) {
            return 0.0;
        }
        // 负 ATK 按 0 处理：让"负伤害不会变成回血"成为本函数自身的不变量，而不是靠调用方保证
        atk = Math.max(0.0, atk);
        double safeDef = Math.max(0.0, def);
        double safeRes = Mth.clamp(res, 0.0, 1.0);
        double base = switch (kind) {
            case PHYSICAL -> atk - safeDef;
            case ARTS -> atk * (1.0 - safeRes);
            case TRUE -> atk;
        };
        return Math.max(base, atk * MIN_RATIO);
    }
}
