package org.lingZero.battle;

/**
 * 一波里的一个条目：一种敌人 + 数量 + 生成间隔 + 首个延迟。
 *
 * <p><b>不可变</b>，紧凑构造器把越界数据在入口抹平（作者写错不该变成负循环或负数刷怪）：
 * <ul>
 *   <li>{@code defId == null} → 空串。空串<b>不代表"已知敌人"</b>：
 *       {@link WaveRules#validate} 会把它当配置问题报出来，第 3 步生成实体时也只认已知 defId；</li>
 *   <li>{@code count < 0} → 0。钳制只防"负数刷怪"，不代替校验：{@code count == 0} 表示这一条
 *       根本不生成敌人，{@link WaveRules#validate} 同样会报（能构造不等于能跑）；</li>
 *   <li>{@code intervalTicks < 0} → 0（同一 tick 连出，等于没有间隔）；</li>
 *   <li>{@code delayTicks < 0} → 0（波次开始那一刻就出第一个）。</li>
 * </ul>
 *
 * <p>本步只做模型：{@code intervalTicks} / {@code delayTicks} 还没有消费方，
 * 生成时序要等第 3 步接 SpawnQueue 时才用到——先按方案 §1 把字段占住，免得后面改 record 形状。
 *
 * @param defId         敌人定义 id（如 {@code enemy_grunt}）；null 视为空串
 * @param count         生成数量；负数钳到 0
 * @param intervalTicks 同一波内相邻两个敌人的间隔 tick；负数钳到 0
 * @param delayTicks    波次开始后第一个敌人的延迟 tick；负数钳到 0
 */
public record WaveEntry(String defId, int count, int intervalTicks, int delayTicks) {

    public WaveEntry {
        if (defId == null) {
            defId = "";
        }
        count = Math.max(0, count);
        intervalTicks = Math.max(0, intervalTicks);
        delayTicks = Math.max(0, delayTicks);
    }
}
