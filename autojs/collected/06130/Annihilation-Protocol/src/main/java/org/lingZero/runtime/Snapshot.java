package org.lingZero.runtime;

import org.lingZero.battle.LevelState;

/**
 * 广播给客户端的关卡快照，只含标量，便于 LDLib2 RPC 直接序列化。
 *
 * <p>波次进度用两个 {@code int} 而不是下标列表：RPC 不支持集合（见 AGENTS.md「框架红线 · LDLib2 端点」），
 * 而 HUD 需要的也只是「已触发几波 / 共几波」这两个数。
 *
 * @param wavesFired 本局已触发过的波次数（{@code LevelRecord#firedWaves} 的大小）
 * @param wavesTotal 关卡波次表大小（{@code LevelDefinition#waves} 的大小）；0 = 本关没有波次表
 */
public record Snapshot(LevelState state, int gateHp, int gateMaxHp, int remaining, int alive,
                       int wavesFired, int wavesTotal) {
}
