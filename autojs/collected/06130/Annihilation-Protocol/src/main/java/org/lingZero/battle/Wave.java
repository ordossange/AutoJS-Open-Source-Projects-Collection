package org.lingZero.battle;

import java.util.List;

/**
 * 一波敌人：触发器 + 若干条目（一种敌人一条）。
 *
 * <p><b>不可变</b>，归一化在紧凑构造器里做一次：
 * <ul>
 *   <li>{@code trigger == null} → {@code ON_LEVEL_START}（缺省"开局即刷"，与 {@link WaveTrigger}
 *       的空种类口径一致）；</li>
 *   <li>{@code entries == null} → 空列表，否则 {@link List#copyOf} 一份<b>不可变副本</b>：
 *       作者后续改自己那份列表不会影响已发布的波次表，读方（快照 / 网络 / 日志）拿到的永远自洽。</li>
 * </ul>
 *
 * <p>空 entries 是<b>合法值</b>（作者可以先占一行再填），但 {@link WaveRules#validate} 会把它
 * 报成配置问题——能构造不等于能跑。
 *
 * <p>{@code List.copyOf} 对 null 元素抛 NPE：条目里混 null 是作者的编程错误，
 * 让它当场炸在构造处，而不是留到第 3 步刷怪时才变成空指针。
 *
 * @param trigger 触发器；null 视为开局即触发
 * @param entries 这一波的条目；null 视为空列表
 */
public record Wave(WaveTrigger trigger, List<WaveEntry> entries) {

    public Wave {
        if (trigger == null) {
            trigger = new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0);
        }
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}
