package org.lingZero.battle;

/**
 * 波次触发器：种类 + 一个 int 参数（参数语义随种类而定，见 {@link WaveTriggerKind}）。
 *
 * <p><b>不可变</b>，归一化集中在紧凑构造器里做一次：
 * <ul>
 *   <li>{@code kind == null} → {@link WaveTriggerKind#ON_LEVEL_START}（缺省"开局即刷"，
 *       与 {@link Wave} 的空触发器口径一致：读档 / JSON 少字段时既不炸也不静默丢一波）；</li>
 *   <li>种类不读 param（{@link WaveTriggerKind#usesParam()} 为假）时 param 一律抹成 0。
 *       这就是方案 §1 写的"param 忽略（恒 0）"：同一语义只对应一种值，
 *       相等比较与将来的 JSON 往返才靠得住。</li>
 * </ul>
 *
 * <p><b>param 不做数值钳制</b>（与 {@link WaveEntry} 的 count / interval / delay 相反）：
 * AFTER_DELAY 的 0 或负数有确定含义（开局即到期），ON_GATE_BELOW 的越界百分比在
 * {@link WaveRules#isDue} 里有确定结果（负阈值恒不触发）。这里不擅自纠正作者的数字——
 * 悄悄改掉反而让"配错了也不报"。
 *
 * @param kind  触发器种类；null 视为 {@link WaveTriggerKind#ON_LEVEL_START}
 * @param param 种类相关的整数参数；不读 param 的种类恒为 0
 */
public record WaveTrigger(WaveTriggerKind kind, int param) {

    public WaveTrigger {
        kind = kind == null ? WaveTriggerKind.ON_LEVEL_START : kind;
        param = kind.usesParam() ? param : 0;
    }
}
