package org.lingZero.battle;

/**
 * 槽位追踪的唯一判定出口（纯函数，只依赖 JDK）。
 *
 * <p>它回答两个此前散落在 {@code runtime} 里、被各写一遍的问题：
 *
 * <ol>
 *   <li><b>"这个 ON_FIELD 槽位到底还算在场吗？"</b> —— {@link #evaluate}。根因教训：追踪表只装
 *       <b>已加载区块</b>里的实体，把"不在追踪表"直接当成"已离场"会在玩家走远 / 服务器重启后
 *       把整张槽位表批量降级成冷却。所以"不在追踪表"必须先问一句"那块区块加载了吗"，
 *       加载不了就<b>什么都不能做</b>。</li>
 *   <li><b>"这个实体属于本局吗？"</b> —— {@link #adoptable}。上一局的残留实体若按 {@code levelId}
 *       被下一局接管，就会变成幽灵敌人 / 幽灵干员；代际不等一律不接管。</li>
 * </ol>
 *
 * <p>放 {@code battle} 的理由与其它规则类一致：裸 JVM 的 {@code /ap selftest} 必须能覆盖它。
 * 本类<b>不 import 任何自有包</b>，也不碰世界对象（"区块加载了吗"由调用方查完再传布尔进来）。
 */
public final class SlotTrackingRules {
    private SlotTrackingRules() {
    }

    /** {@link #evaluate} 的三态结论。 */
    public enum Verdict {
        /** 这个槽位不用动（不在场，或者实体确实还在追踪表里）。 */
        KEEP,
        /** 可以判定离场：区块已加载、实体确实不存在。 */
        LEFT,
        /** 信息不足，**什么都不能做**（区块没加载 / 没有记录位置）。这是防误降级的唯一保险。 */
        UNKNOWN
    }

    /**
     * 槽位状态判定。
     *
     * <p>真值表（自上而下，先命中者胜 —— 顺序即优先级）：
     *
     * <pre>
     * onField | entityTracked | chunkLoaded | Verdict
     * --------+---------------+-------------+--------
     * false   | 任意          | 任意        | KEEP      // 本来就不在场，没有可做的事
     * true    | true          | 任意        | KEEP      // 实体就在追踪表里，非动不可的理由没有
     * true    | false         | false       | UNKNOWN   // 区块没加载：看不见 ≠ 不在，什么都不许做
     * true    | false         | true        | LEFT      // 区块已加载且确实查不到实体，才算离场
     * </pre>
     *
     * <p>注意 {@code !onField} 优先于一切：槽位不在场时不去看追踪表，
     * 免得"冷却中的槽位"因为追踪表里恰好有这个 UUID 而被误判成在场。
     *
     * @param onField       槽位是否处于 ON_FIELD
     * @param entityTracked 该实体是否出现在当前追踪表里
     * @param chunkLoaded   该槽位的最后已知位置所在区块是否已加载；**没有记录位置时传 false**
     *                      （没有位置就无从判断区块，只能归入 {@link Verdict#UNKNOWN}）
     */
    public static Verdict evaluate(boolean onField, boolean entityTracked, boolean chunkLoaded) {
        if (!onField) {
            return Verdict.KEEP;
        }
        if (entityTracked) {
            return Verdict.KEEP;
        }
        if (!chunkLoaded) {
            return Verdict.UNKNOWN;
        }
        return Verdict.LEFT;
    }

    /**
     * 接管判定：实体代际必须**等于**当前记录代际才允许接管。
     *
     * <p>两个方向都必须拒绝：{@code 旧代}是最常见的情况（上一局的残留实体），
     * {@code 新代}是异常数据（例如记录被回滚或被更早的存档覆盖），同样不该收编。
     *
     * @param entityGeneration 实体自带的代际
     * @param recordGeneration {@link LevelRecord#runGeneration()} 当前值
     */
    public static boolean adoptable(long entityGeneration, long recordGeneration) {
        return entityGeneration == recordGeneration;
    }
}
