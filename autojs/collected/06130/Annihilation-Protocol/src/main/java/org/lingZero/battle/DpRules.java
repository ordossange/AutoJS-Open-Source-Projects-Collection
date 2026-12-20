package org.lingZero.battle;

import java.util.Map;
import java.util.UUID;

/**
 * 部署费用（DP）的纯规则：**只依赖 JDK**——不 import 任何其它自有包（含 Config / entity）。
 * 初始值 / 上限 / 回复速率 / 返还比例一律由调用方从 `Config` 读出后作为参数传进来
 * （与 {@link DeckRules} 同一条做法），这样"钱够不够、扣多少、返多少、中途加入补多少"
 * 能在 `/ap selftest` 里不启动游戏就完整覆盖。
 *
 * <p>统一口径：**入参任一不是有限数（NaN / ±∞）时一律收敛到安全值**（多为 0），
 * 绝不把 NaN 传出去——与 {@link DamageRules} 入口拦截同一条思路。
 * 不用 {@code Mth.clamp}：它对 NaN 是**放行**的，且本类刻意只依赖 JDK（连 MC 常量也不碰）。
 * 所有方法的返回值都是**非负有限数**。
 *
 * <p>"够不够"与"扣多少"刻意分开：{@link #canAfford} 只判合法性，{@link #spend} 只做减法，
 * 调用方必须先 {@code canAfford} 再 {@code spend}（扣费发生在实体创建成功之后，见方案 §5）。
 */
public final class DpRules {
    private DpRules() {
    }

    /**
     * 解析某玩家当前的 DP 余额。
     *
     * @param perPlayer {@code true} = 每人独立（PER_PLAYER），{@code false} = 整关共享（SHARED）；
     *                  与 {@code LevelRecord.dpPerPlayerMode()} **同极性**，可直接传，不需要取反
     * @param shared    共享池余额（只在 {@code perPlayer} 为假时使用）
     * @param balances  每玩家余额表；null 视为空表
     * @param player    要查的玩家；null 或表里没有都算"没写过"
     * @return 余额；**缺省返回 0，不是初始值**——初始值在玩家加入那一刻就已写进表里，
     *         查不到说明"没写过"。这里若回落到初始值，独立模式的"中途加入补额"
     *         （{@link #joinAllowance}）就会与已有余额叠加成双份。
     *         余额本身非有限时返回 0；负值钳到 0（DP 永不为负）。
     */
    public static double balanceFor(boolean perPlayer, double shared, Map<UUID, Double> balances, UUID player) {
        if (!perPlayer) {
            return sanitize(shared);
        }
        if (balances == null || player == null) {
            return 0.0;
        }
        Double stored = balances.get(player);
        return stored == null ? 0.0 : sanitize(stored);
    }

    /**
     * DP 自然回复：`current + ticks × ratePerTick`，结果钳到 {@code [0, cap]}。
     *
     * @param ticks 本次推进的 tick 数；**<= 0 视为 0**（暂停/回退不得倒扣，也不许把余额往下带）
     * @param cap   上限（来自 `Config.dpCap`）；负 cap 按 0 处理
     * @return 回复后的余额；任一入参非有限时返回 **0**（宁可这一 tick 不回复，也不要把 NaN 写进存档）
     */
    public static double regen(double current, int ticks, double ratePerTick, double cap) {
        if (!Double.isFinite(current) || !Double.isFinite(ratePerTick) || !Double.isFinite(cap)) {
            return 0.0;
        }
        double safeCap = Math.max(0.0, cap);
        double added = Math.max(0, ticks) * ratePerTick;
        return clamp(Math.max(0.0, current) + added, 0.0, safeCap);
    }

    /**
     * 中途加入的补额：`min(cap, initial + ratePerTick × elapsedTicks)`。
     *
     * @param initial      加入时应得的初始 DP（来自 `Config.dpInitial`）；负值按 0 处理
     * @param elapsedTicks 本局已过的 tick 数（即 {@code LevelRecord.dpAccruedTicks}）；**负值当 0**
     * @param cap          上限（来自 `Config.dpCap`）
     * @return 补额；任一入参非有限时返回 **0**。乘到 +∞ 时由 {@code min} 收成 cap，不会溢出成 NaN。
     */
    public static double joinAllowance(double initial, double ratePerTick, long elapsedTicks, double cap) {
        if (!Double.isFinite(initial) || !Double.isFinite(ratePerTick) || !Double.isFinite(cap)) {
            return 0.0;
        }
        double safeCap = Math.max(0.0, cap);
        double grown = Math.max(0.0, initial) + ratePerTick * Math.max(0L, elapsedTicks);
        return Math.min(safeCap, grown);
    }

    /**
     * 余额是否够付这次费用（**只判定不扣钱**）。
     *
     * <p>费用为负视为非法（返回 false）：负费用等于"部署反而发钱"，
     * 一旦被放过，{@link #spend} 的减法会把它变成加钱。任一入参非有限时返回 false。
     */
    public static boolean canAfford(double balance, double cost) {
        if (!Double.isFinite(balance) || !Double.isFinite(cost)) {
            return false;
        }
        return cost >= 0.0 && balance >= cost;
    }

    /**
     * 扣费：返回扣后余额，**不判够不够**（调用方先用 {@link #canAfford} 拦）。
     *
     * <p>即便如此也钳到不小于 0：漏判只是"白拿一次"，绝不能让余额变成负数一路写进存档。
     * 负 cost 按 0 处理（不产生返还）；任一入参非有限时返回 **0**。
     */
    public static double spend(double balance, double cost) {
        if (!Double.isFinite(balance) || !Double.isFinite(cost)) {
            return 0.0;
        }
        return Math.max(0.0, balance - Math.max(0.0, cost));
    }

    /**
     * 撤退返还：`min(cap, balance + max(0, paid) × clamp01(ratio))`。
     *
     * @param paid  应返还的基准（撤退时按该槽位 defId 的 cost，见方案 §6）；负值按 0 处理（不倒扣）
     * @param ratio 返还比例（来自 `Config.dpRefundRatio`）；**越界钳到 [0,1]**。1.0 也不能超过 cap
     * @param cap   上限（来自 `Config.dpCap`）；余额已在 cap 之上时结果就是 cap（上限优先）
     * @return 返还后的余额；任一入参非有限时返回 **0**
     */
    public static double refund(double balance, double paid, double ratio, double cap) {
        if (!Double.isFinite(balance) || !Double.isFinite(paid) || !Double.isFinite(ratio)
                || !Double.isFinite(cap)) {
            return 0.0;
        }
        double safeCap = Math.max(0.0, cap);
        double returned = Math.max(0.0, paid) * clamp(ratio, 0.0, 1.0);
        return Math.min(safeCap, Math.max(0.0, balance) + returned);
    }

    /** 非有限 → 0；负值 → 0（DP 永不为负）。 */
    private static double sanitize(double value) {
        return Double.isFinite(value) ? Math.max(0.0, value) : 0.0;
    }

    /** 不吃 MC 的钳制：{@code min} 对 NaN 的取舍与 {@code Mth.clamp} 不同，这里已在入口拦过 NaN。 */
    private static double clamp(double value, double min, double max) {
        return value < min ? min : Math.min(value, max);
    }
}
