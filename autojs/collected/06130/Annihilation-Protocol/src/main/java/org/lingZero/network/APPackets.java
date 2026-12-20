package org.lingZero.network;

import com.lowdragmc.lowdraglib2.networking.rpc.RPCPacket;
import com.lowdragmc.lowdraglib2.networking.rpc.RPCPacketDistributor;
import com.lowdragmc.lowdraglib2.syncdata.rpc.RPCSender;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.DeployResult;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.RetreatResult;
import org.lingZero.battle.SkillSelectResult;
import org.lingZero.client.ClientBattleState;
import org.lingZero.runtime.BattleSession;
import org.lingZero.runtime.DeployService;
import org.lingZero.runtime.SessionManager;
import org.lingZero.runtime.Snapshot;
import org.lingZero.runtime.SnapshotSink;

/**
 * LDLib2 RPC 端点：客户端只发部署请求，服务端只广播标量状态。
 * 参数类型必须是 LDLib2 的 IDirectAccessor 支持的类型（标量、枚举、BlockPos 等）。
 *
 * <p><b>S→C 端点的守卫一律用 {@code sender.isServer()}，不用 {@code FMLEnvironment.dist}</b>：
 * {@code dist} 是**物理端**（跑的是哪个 jar），"这个包从哪一侧发来"是**逻辑方向**，两者不是一回事。
 * 实测证据（LDLib2 2.2.28，反编译 {@code networking/both/PacketRPCPacket}）：客户端收包路径
 * {@code executeClient}（日志原文 "Received rpc payload packet from server"）构造的是
 * {@code RPCSender.ofServer()}，其 {@code isServer()} 恒 {@code true}；服务端收包路径
 * {@code executeServer} 构造的是 {@code RPCSender.ofClient(player)}，{@code isServer()} 恒 {@code false}。
 * 所以它既准确表达了方向，也保住了 {@code dist} 闸原本要保的东西：专用服务器上不会有"发送者是服务端"
 * 的入站包，{@code client/ClientBattleState} 那几行在专用服务器上永远不会执行（客户端类不会被加载）。
 */
public final class APPackets implements SnapshotSink {
    public static final APPackets INSTANCE = new APPackets();

    private APPackets() {
    }

    /**
     * 关卡快照（S→C）：全部是标量 + 一个维度 id，一次整包覆盖客户端镜像。
     *
     * <p>波次进度（{@code wavesFired / wavesTotal}）跟着同一个包下来而不是另开端点：
     * 拆成两条通道会让 HUD 的"状态"与"波次"短暂来自两份不同的快照（刚触发一波时读到的还是上一波）。
     *
     * <p>维度 id 同理跟着同一个包：客户端要靠它判断"这份快照还是不是我这个维度的"
     * （{@code ClientBattleState#isForCurrentDimension}）。不能让客户端拿 {@code mc.level} 自己补 ——
     * 换维度、等世界加载的那几帧它还是旧值，猜出来的维度会把上一局的读数当作本维度的。
     */
    @RPCPacket(APChannels.BATTLE_SNAPSHOT)
    public static void onBattleSnapshot(RPCSender sender, LevelState state, int gateHp, int gateMaxHp, int remaining,
                                        int alive, int wavesFired, int wavesTotal, String dimensionId) {
        if (sender.isServer()) {
            ClientBattleState.apply(state, gateHp, gateMaxHp, remaining, alive, wavesFired, wavesTotal, dimensionId);
        }
    }

    /**
     * 整卡组镜像（部署 UI 的数据面）：服务端编码成一个字符串推下来。
     *
     * <p>参数只有两个引用/标量（{@code RPCSender} + {@code String}）——LDLib2 RPC 不支持
     * Collection / Map / 数组，所以整组走字符串编码，见 {@code battle/DeckCodec}。
     */
    @RPCPacket(APChannels.DECK_STATE_SYNC)
    public static void onDeckStateSync(RPCSender sender, String encoded) {
        if (sender.isServer()) {
            ClientBattleState.applyDeckState(encoded);
        }
    }

    /**
     * DP 镜像（部署点数）：参数只有 {@code RPCSender} + 一个 {@code double}，没有集合。
     *
     * <p>每 20 tick 一次的补推也走这条通道（见 {@code BattleSession#tickDeckStatePush}），
     * 所以这里只覆盖镜像、不做任何校验——够不够花由服务端在部署/撤退时重新判定。
     */
    @RPCPacket(APChannels.DP_SYNC)
    public static void onDpSync(RPCSender sender, double balance) {
        if (sender.isServer()) {
            ClientBattleState.applyDp(balance);
        }
    }

    @RPCPacket(APChannels.DEPLOY_REQUEST)
    public static void onDeployRequest(RPCSender sender, BlockPos pos, int slot) {
        ServerPlayer player = sender.asPlayer();
        if (player == null || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        if (session == null) {
            sendDeployResult(player, DeployResult.NO_SESSION);
            return;
        }
        // 物品右键发的是哨兵值：选中槽位在服务端内存里（决策 E2），客户端不知道是几号槽
        int resolvedSlot = slot == APChannels.SLOT_CURRENT ? session.selectedSlotOf(player.getUUID()) : slot;
        DeployResult result = DeployService.deploy(player, level, pos, resolvedSlot);
        if (Config.debugLogging) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 部署请求 槽位 {}（请求值 {}）@ {} -> {}",
                    resolvedSlot, slot, pos, result);
        }
        sendDeployResult(player, result);
        session.sendSnapshotTo(player);
    }

    @RPCPacket(APChannels.DEPLOY_RESULT)
    public static void onDeployResult(RPCSender sender, DeployResult result) {
        if (sender.isServer()) {
            ClientBattleState.onDeployResult(result);
        }
    }

    /**
     * 撤退请求（C→S）：客户端只发槽位号，实体移除与退款一律由服务端做（{@code DeployService.retreat}）。
     *
     * <p><b>这里不做任何端判断</b>：{@code @RPCPacket} 只声明通道、不区分方向，而 C→S 包**只会**在
     * 服务端到达——它本来就不需要分流，加了判断反而可能把合法请求挡掉。
     *
     * <p><b>尤其不能用 {@code FMLEnvironment.dist}</b>：那是**物理端**（跑的是哪个 jar），不是逻辑端
     * （当前代码跑在哪一侧）。单人是集成服务器，客户端与服务端同一个 JVM，{@code dist} 全程是
     * {@code CLIENT}——用它挡服务端逻辑等于让单人下所有撤退请求直接返回（这个 bug 已踩过一次）。
     *
     * <p>要判断"当前是不是服务端"，只能用**事实**：{@code sender.asPlayer()} 是否拿得到玩家、
     * {@code player.level() instanceof ServerLevel} 是否成立，或者 {@code level().isClientSide()}。
     */
    @RPCPacket(APChannels.RETREAT_REQUEST)
    public static void onRetreatRequest(RPCSender sender, int slot) {
        ServerPlayer player = sender.asPlayer();
        if (player == null || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        // NO_SESSION / INVALID_STATE / SLOT_NOT_ON_FIELD / NOT_PARTICIPANT 都由 DeployService 一处判定，
        // 这里不预先筛（与 onDeployRequest 里那次 session == null 的预判不同：撤退没有"发快照"的副作用要避免）
        RetreatResult result = DeployService.retreat(player, level, slot);
        if (Config.debugLogging) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 撤退请求 槽位 {} -> {}", slot, result);
        }
        sendRetreatResult(player, result);
    }

    /**
     * 技能选择请求（C→S）：只带槽位号 + 技能 id，服务端按真值重新校验。
     * 成功时重推整卡组镜像；失败回执由客户端弹动作栏。
     */
    @RPCPacket(APChannels.SKILL_SELECT_REQUEST)
    public static void onSkillSelectRequest(RPCSender sender, int slot, String skillId) {
        ServerPlayer player = sender.asPlayer();
        if (player == null || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        SkillSelectResult result = session == null
                ? SkillSelectResult.NO_SESSION
                : session.selectSkill(player, slot, skillId);
        if (result == SkillSelectResult.SUCCESS && session != null) {
            session.sendDeckStateTo(player);
        }
        RPCPacketDistributor.rpcToPlayer(player, APChannels.SKILL_SELECT_RESULT, result);
    }

    /** 技能选择回执（S→C）：成功不弹提示（卡组镜像会刷新），失败弹动作栏。 */
    @RPCPacket(APChannels.SKILL_SELECT_RESULT)
    public static void onSkillSelectResult(RPCSender sender, SkillSelectResult result) {
        if (sender.isServer()) {
            ClientBattleState.onSkillSelectResult(result);
        }
    }

    /** 撤退回执：只回给发起者，客户端只在**失败**时弹一条动作栏提示（不在网络层弹提示，也不做镜像）。 */
    @RPCPacket(APChannels.RETREAT_RESULT)
    public static void onRetreatResult(RPCSender sender, RetreatResult result) {
        if (sender.isServer()) {
            ClientBattleState.onRetreatResult(result);
        }
    }

    @Override
    public void broadcast(ServerLevel level, Snapshot snapshot) {
        // 每个维度各有自己的会话，只发给该维度的玩家，避免看到别的维度的关卡状态
        for (ServerPlayer player : level.players()) {
            rpcTo(player, snapshot, level);
        }
    }

    @Override
    public void sendTo(ServerPlayer player, Snapshot snapshot) {
        // 会话自身的维度就是玩家的维度（调用点是"本会话所在维度的玩家"），拿玩家所在的 ServerLevel 即可
        if (player.level() instanceof ServerLevel level) {
            rpcTo(player, snapshot, level);
        }
    }

    @Override
    public void sendDeckState(ServerPlayer player, String encoded) {
        RPCPacketDistributor.rpcToPlayer(player, APChannels.DECK_STATE_SYNC, encoded);
    }

    @Override
    public void sendDp(ServerPlayer player, double balance) {
        RPCPacketDistributor.rpcToPlayer(player, APChannels.DP_SYNC, balance);
    }

    private static void rpcTo(ServerPlayer player, Snapshot snapshot, ServerLevel level) {
        // 维度在这里补齐（服务端知道得最准），客户端只负责记账与比较
        RPCPacketDistributor.rpcToPlayer(player, APChannels.BATTLE_SNAPSHOT,
                snapshot.state(), snapshot.gateHp(), snapshot.gateMaxHp(), snapshot.remaining(), snapshot.alive(),
                snapshot.wavesFired(), snapshot.wavesTotal(), level.dimension().location().toString());
    }

    public static void sendDeployResult(ServerPlayer player, DeployResult result) {
        RPCPacketDistributor.rpcToPlayer(player, APChannels.DEPLOY_RESULT, result);
    }

    public static void sendRetreatResult(ServerPlayer player, RetreatResult result) {
        RPCPacketDistributor.rpcToPlayer(player, APChannels.RETREAT_RESULT, result);
    }
}
