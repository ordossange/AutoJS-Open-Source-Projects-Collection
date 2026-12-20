package org.lingZero.battle;

import java.util.List;

/**
 * 整关的波次表：<b>有序</b>列表，顺序即作者视角的行序（将来 import / export 与命令展示也照这个序）。
 *
 * <p><b>不可变</b>：{@code waves == null} → 空列表，否则 {@link List#copyOf} 一份不可变副本。
 * 空表是合法值（关卡还没配波次），但 {@link WaveRules#validate} 会把它报成问题。
 *
 * <p>顺序<b>不是时间顺序</b>：运行时按 {@link WaveRules#dueIndexes} 返回的序号触发，
 * 多条在同一 tick 同时成立时按本列表的先后开始。也就是说"把行往上挪"只影响同时成立时的先后，
 * 不改变各自的触发条件。
 *
 * @param waves 波次列表；null 视为空列表
 */
public record WavePlan(List<Wave> waves) {

    public WavePlan {
        waves = waves == null ? List.of() : List.copyOf(waves);
    }
}
