package org.lingZero.battle;

/**
 * 波次触发器的种类：枚举 + 一个 int 参数，刻意不做任意表达式（方案 §1 / 决策 W2）。
 *
 * <p>放在 {@code battle} 包且只依赖 JDK，是为了让"这一波现在该不该刷"能被裸 JVM 的
 * {@code /ap selftest} 完整覆盖（AGENTS.md 分层红线 1）。
 *
 * <p>判定口径的唯一权威是 {@link WaveRules#isDue}；本枚举只回答"这个种类用不用得上 param"
 * （{@link #usesParam()}），不把判定写第二遍，避免同一件事两处定义后漂移。
 */
public enum WaveTriggerKind {
    /**
     * 开局即触发：{@code elapsedTicks == 0}。
     *
     * <p><b>不使用 param</b>（{@link WaveTrigger} 会把它归一化成 0）。开局那一 tick 之后
     * elapsedTicks 不再等于 0，所以它天然只成立一次；跨"关服再开"仍要靠调用方的 fired 表去重。
     */
    ON_LEVEL_START,

    /**
     * 开局后延迟：{@code elapsedTicks >= param}，param 为开局后的 tick 数。
     *
     * <p><b>读取 param</b>，且这里不钳制它：{@code param <= 0} 等价于"开局就到期"，
     * 会在 tick 0 就被 {@link WaveRules#dueIndexes} 算进来。因为"到期后一直为真"，
     * 去重只能靠调用方的 fired 表。
     */
    AFTER_DELAY,

    /**
     * 场上清空：{@code alive == 0 && pending == 0 && elapsedTicks > 0}。
     *
     * <p><b>不使用 param</b>（归一化为 0）。三个条件缺一不可：
     * 少了 {@code elapsedTicks > 0}，开局那一 tick 因为场上没人会立刻"清波"，第一波被瞬间连发；
     * 少了 {@code pending == 0}，上一波还在生成队列里没出完就判"清波"，下一波会提前插进来。
     *
     * <p><b>判 {@code pending} 而不是 {@code remaining}</b>：波次改成「触发时追加」之后，
     * {@code remaining} 在两波之间本来就归零，拿它判清波会<b>恒假</b> → 清波波次永不触发 →
     * 而胜利条件又要求「所有波次都已触发」→ 整关永远判不了胜（只能 {@code /ap reset}）。
     * 旧口径拿 {@code remaining} 判清波，那是 {@code start()} 预置整局总数那个计数模型留下的
     * 遗迹，<b>已作废</b>，别再改回去。
     */
    ON_WAVE_CLEARED,

    /**
     * 蓝门血量低于阈值：{@code gateMaxHp > 0 && gateHp * 100 <= param * gateMaxHp}。
     *
     * <p><b>读取 param</b>，语义是百分比 (0..100)。判定必须用<b>乘法</b>：整数除法会丢精度，
     * 3 除以 7 这类除不尽的比会被算成 42，导致"正好 42%"与"42.857%"同形、边界永远测不出来。
     * {@code gateMaxHp <= 0}（配置缺失 / 退化数据）时恒 false——不允许"没配血量就当 0% 一直触发"。
     */
    ON_GATE_BELOW;

    /**
     * 该种类是否真的读取 {@link WaveTrigger#param()}。
     *
     * @return {@link #ON_LEVEL_START} / {@link #ON_WAVE_CLEARED} 为 {@code false}（param 被忽略、恒 0）；
     *         {@link #AFTER_DELAY} / {@link #ON_GATE_BELOW} 为 {@code true}
     */
    public boolean usesParam() {
        return this == AFTER_DELAY || this == ON_GATE_BELOW;
    }
}
