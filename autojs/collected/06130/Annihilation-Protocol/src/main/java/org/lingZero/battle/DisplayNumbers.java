package org.lingZero.battle;

import java.util.Locale;

/**
 * DP 的显示口径：一位小数、**向下取整**。纯函数，只依赖 JDK。
 *
 * <p><b>为什么在 {@code battle}</b>：这条规则是用户可见的取整口径，原先待在 {@code client/ui} 里
 * （挂着「仅客户端」标记，见 AGENTS.md 红线 5），而 {@code battle/Selftest} 只覆盖 {@code battle}——
 * 于是它**一条断言都没有**。下沉到这里之后 {@code Selftest#testDpDisplay} 才能在裸 JVM 里把它钉住；
 * 本类因此不再是客户端专属类（它本来也不碰客户端状态，只依赖 JDK）。
 *
 * <p><b>为什么是向下取整而不是四舍五入</b>：四舍五入会把 11.6 说成 12，玩家点下去才发现买不起；
 * 向下取整只会少说不到 0.1 的余量——**读到的数永远确实花得起**。
 *
 * <p><b>{@code EPSILON} 不是「可以清理的无用常量」</b>：{@code 12.3} 的下一个 double 是
 * {@code 12.299999999999999}，它 {@code *10} 得 {@code 122.99999999999999}，直接 {@code floor}
 * 会掉到 122、把余额少说 0.1。删掉它 {@code Selftest#testDpDisplay} 会当场红。
 *
 * <p><b>为什么单独一个类</b>：这份格式化原先有两份实现（部署界面的读数条与当时的 HUD 叠层各一份），
 * 两边的「不可用哨兵」还不一致（-1 与 0）。同一个数字在部署界面和常驻 HUD 上是同一件事，
 * 口径必须只有一处可改——{@code client/HudLayer} 与 {@code client/ui/DpBarWidget} 都从这里取。
 *
 * <p>本类不读任何状态：能不能显示（是否已同步）由调用方判断，见 {@link #isUsableDp}。
 */
public final class DisplayNumbers {
    /**
     * 抹掉二进制浮点误差用的极小量：{@code 12.299999999999999}（12.3 的下一个 double）
     * 直接 {@code *10} 再 {@code floor} 会掉到 122、把余额少说 0.1。
     */
    private static final double EPSILON = 1e-9;

    private DisplayNumbers() {
    }

    /**
     * 这个数值是不是「可以当成余额显示」：非有限值（服务端不该发，挡的是坏包）与负值都不是。
     *
     * <p>调用方通常还要再叠加一个前提：{@code ClientBattleState.dpSynced()} 为 true。
     * 未同步时 {@code dp()} 是 -1 哨兵而不是真实余额，而 0 是一个合法余额（刚好花光）——
     * 这两种状态该做的事完全不同（攒钱 vs 等推送）。
     */
    public static boolean isUsableDp(double dp) {
        return Double.isFinite(dp) && dp >= 0.0;
    }

    /**
     * 折算成以 0.1 DP 为单位的整数（向下取整）；不可用的值按 0 收口。
     *
     * <p>返回值兼作「显示值变了没有」的判据：调用方缓存它，只有真的变了才动 UI 文本。
     */
    public static int dpTenths(double dp) {
        return isUsableDp(dp) ? (int) Math.floor(dp * 10.0 + EPSILON) : 0;
    }

    /** 把 {@link #dpTenths} 的结果切成 {@code 12.3} 的书写形式。 */
    public static String formatTenths(int tenths) {
        return String.format(Locale.ROOT, "%d.%d", tenths / 10, tenths % 10);
    }
}
