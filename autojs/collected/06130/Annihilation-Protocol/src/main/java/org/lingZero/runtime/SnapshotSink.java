package org.lingZero.runtime;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * 网络层注入点：运行时只依赖该接口，不依赖任何网络库类型。
 */
public interface SnapshotSink {
    SnapshotSink NOOP = new SnapshotSink() {
        @Override
        public void broadcast(ServerLevel level, Snapshot snapshot) {
        }

        @Override
        public void sendTo(ServerPlayer player, Snapshot snapshot) {
        }

        @Override
        public void sendDeckState(ServerPlayer player, String encoded) {
        }

        @Override
        public void sendDp(ServerPlayer player, double balance) {
        }
    };

    /** 只广播给该维度的玩家（每个维度各有一个会话）。 */
    void broadcast(ServerLevel level, Snapshot snapshot);

    void sendTo(ServerPlayer player, Snapshot snapshot);

    /**
     * 把该玩家在**当前会话**里的整卡组镜像推给他的客户端（部署 UI 画 12 张卡的数据来源）。
     *
     * <p>per-player 而不能塞进 {@link Snapshot}：Snapshot 是按维度广播的，卡组是每人一份（决策 E2）。
     * 只在卡组结构变化、槽位状态变化与登录时推（选中槽位变化不需要推——客户端不镜像它）。
     *
     * <p>{@code encoded} 是 {@code battle/DeckCodec} 编出来的字符串——LDLib2 RPC 不支持列表，
     * 整组必须编码成标量参数（见 AGENTS.md「框架红线 · LDLib2 端点」）。
     */
    void sendDeckState(ServerPlayer player, String encoded);

    /**
     * 把该玩家**当前**的 DP 余额推给他的客户端镜像（一个标量，不是列表）。
     *
     * <p>per-player 而不是塞进 {@link Snapshot}：独立模式下每人一份余额，而 Snapshot 是按维度广播的。
     * {@code balance} 已由 {@code battle/DpRules} 解析过池子归属与封顶，网络层只负责搬运。
     */
    void sendDp(ServerPlayer player, double balance);
}
