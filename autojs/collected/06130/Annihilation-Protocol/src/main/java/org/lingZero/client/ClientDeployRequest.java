package org.lingZero.client;

import com.lowdragmc.lowdraglib2.networking.rpc.RPCPacketDistributor;
import net.minecraft.core.BlockPos;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lingZero.network.APChannels;

/**
 * 客户端部署请求的唯一出口：只发请求，实体一律由服务端生成。
 */
@OnlyIn(Dist.CLIENT)
public final class ClientDeployRequest {
    private ClientDeployRequest() {
    }

    public static void send(BlockPos pos, int slot) {
        RPCPacketDistributor.rpcToServer(APChannels.DEPLOY_REQUEST, pos, slot);
    }

    /**
     * 撤退请求：只发槽位号，**不预先校验**（是不是自己的槽位、槽里有谁、返多少，全由服务端按真值判定）。
     *
     * <p>不新建请求类：客户端发请求的唯一出口就是这里（AGENTS.md 分层红线 3）。
     */
    public static void sendRetreat(int slot) {
        RPCPacketDistributor.rpcToServer(APChannels.RETREAT_REQUEST, slot);
    }

    /** 技能选择请求：服务端校验 IDLE/槽位/允许清单；客户端不本地改模型。 */
    public static void sendSkillSelect(int slot, String skillId) {
        RPCPacketDistributor.rpcToServer(APChannels.SKILL_SELECT_REQUEST, slot, skillId);
    }
}
