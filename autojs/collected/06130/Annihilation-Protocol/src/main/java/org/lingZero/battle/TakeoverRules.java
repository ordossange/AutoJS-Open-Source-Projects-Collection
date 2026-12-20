package org.lingZero.battle;

/**
 * 接管时的计数收敛（纯逻辑）。
 *
 * <p>不变量：`remaining = pending + alive + 尚未接管的已生成敌人`。
 * 这里只修"明显互相矛盾"的异常档，**不做** `remaining = pending + alive` 之类的推导
 * （区块未加载的敌人既不在 alive 也不在 pending 里，推导会把它们算丢 → 提前判胜）。
 */
public final class TakeoverRules {
    private TakeoverRules() {
    }

    public record Counts(int remaining, int pending, int alive) {
    }

    public static Counts reconcile(int remaining, int pending, int alive) {
        int r = Math.max(0, remaining);
        int p = Math.max(0, pending);
        int a = Math.max(0, alive);
        if (r < p) {
            r = p; // 记录不一致：至少还有 p 个没出场
        }
        if (a > r) {
            a = r; // 活着的敌人数不可能超过未结算总数
        }
        return new Counts(r, p, a);
    }
}
