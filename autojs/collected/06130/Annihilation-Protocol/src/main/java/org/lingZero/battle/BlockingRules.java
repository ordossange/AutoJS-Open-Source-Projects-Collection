package org.lingZero.battle;

/**
 * 阻挡判定（纯逻辑，圆形距离阈值）。
 *
 * <p>层级口径：判定放 battle 便于 {@code /ap selftest} 覆盖；本类不读 Config，
 * 半径由调用方传入——否则一改配置断言就红，也违反 battle 不依赖自有包的分层红线。
 *
 * <p>几何依据：双方碰撞箱宽 0.6（半宽 0.3），箱体恰好贴合时中心距正好 0.6；
 * 因此"可阻挡"只有一个判据：三维中心距 {@code <= r}，含垂直分量（跨一格时 dy = 1.0 直接超出）。
 */
public final class BlockingRules {
    private BlockingRules() {
    }

    /**
     * 中心距的平方是否落在阈值平方内：{@code dx² + dy² + dz² <= r²}。
     *
     * <p>负半径按 {@code 0} 处理：{@code r²} 会丢掉符号，{@code r = -1} 会变成"1 格内全都挡"，
     * 与"负值不该产生阻挡"的直觉相反。这里用断言把"半径不得为负"的契约写在开发期
     * （仅 {@code -ea} 触发，运行期静默钳到 0），生产环境不会因为一次配置笔误让整队敌人都不被挡。
     */
    public static boolean withinRadius(double dx, double dy, double dz, double radius) {
        assert radius >= 0.0 : "阻挡半径不得为负：" + radius;
        double r = radius > 0.0 ? radius : 0.0;
        return dx * dx + dy * dy + dz * dz <= r * r;
    }
}
