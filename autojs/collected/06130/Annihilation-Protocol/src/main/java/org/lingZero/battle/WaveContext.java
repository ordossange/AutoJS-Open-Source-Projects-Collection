package org.lingZero.battle;

/**
 * 触发判定所需的<b>运行期快照</b>：由 runtime 每 tick 装填一次，纯数据、不可变。
 *
 * <p>刻意<b>不在构造器里钳制</b>：这五个数都是调用方从会话 / 关卡状态抄来的真值，负数只会是
 * 调用方的 bug。抹平反而会把 bug 藏起来：ON_LEVEL_START 判的是 {@code elapsedTicks == 0}，
 * 一旦把 -1 钳成 0，一次错误的数据就会让"开局波"在错误的 tick 触发。
 * 越界数据的行为由 {@link WaveRules#isDue} 的每条口径各自定义。
 *
 * <p>字段口径与 AGENTS.md 的计数语义对齐：{@code alive} 是运行期投影、不落盘；
 * {@code pending} 是"生成队列里还没出场的敌人数"（暂停快照那张表里的同一口径）。
 *
 * <p><b>为什么这里装 {@code pending} 而不是 {@code remaining}</b>：{@code remaining} 是"本局尚未结算的
 * 敌人总数"，它是胜负判定的唯一真值（见 {@link WaveRules#isVictorious}），但在波次<b>动态触发</b>之后
 * 它在两波之间本来就归零——拿它判"这一波清完了没有"会在第 1 波结束那一刻恒假，让
 * {@code ON_WAVE_CLEARED} 的波次永不触发（旧口径 + 新计数模型 = 整关永远判不了胜的死锁）。
 * "清波"的正确含义是<b>场上没人、队列里也没人待出场</b>，那是 {@code alive == 0 && pending == 0}。
 * 反过来，{@code pending} <b>不得</b>参与胜负判定（AGENTS.md 明令禁止）——它只是"队列里还剩几条"。
 *
 * @param elapsedTicks 本局已过的 tick 数（0 表示开局那一 tick）
 * @param alive        场上存活敌人数（运行期投影，不落盘）
 * @param pending      生成队列里还没出场的敌人数（只给 ON_WAVE_CLEARED 判"清波"，不参与胜负）
 * @param gateHp       蓝门当前血量
 * @param gateMaxHp    蓝门上血；小于等于 0 表示配置缺失，ON_GATE_BELOW 因此恒不触发
 */
public record WaveContext(int elapsedTicks, int alive, int pending, int gateHp, int gateMaxHp) {
}
