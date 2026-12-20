package org.lingZero.runtime;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.entity.EnemyEntity;
import org.lingZero.entity.OperatorEntity;
import org.lingZero.registry.ModBlocks;

/**
 * 服务端事件入口：驱动会话 tick、把实体生命周期事件转成会话回调、在玩家进出时立即重算暂停。
 *
 * <p>**不做方块层拦截**（评审 P1-5）：玩家在关卡中是旁观模式，只通过部署面板交互；
 * 进行中的一局由 `LevelRecord.runGate` 起局快照保证不受配置改动影响。
 */
@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID)
public final class SessionEvents {
    private SessionEvents() {
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        SessionManager.tickAll(event.getServer());
    }

    @SubscribeEvent
    public static void onLevelLoad(net.neoforged.neoforge.event.level.LevelEvent.Load event) {
        if (event.getLevel() instanceof ServerLevel level) {
            SessionManager.ensureSession(level);
        }
    }

    @SubscribeEvent
    public static void onLevelUnload(net.neoforged.neoforge.event.level.LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel level) {
            SessionManager.unload(level);
        }
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        // 该事件早于 stopServer() 内的 saveAllChunks（MinecraftServer.java:724 vs :622），
        // 所以这里只"暂停 + 标脏"，随后停服保存会把暂停状态写进盘。
        SessionManager.pauseAllRunning(event.getServer());
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity().level() instanceof ServerLevel level)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        if (session == null) {
            return;
        }
        if (event.getEntity() instanceof EnemyEntity enemy) {
            session.onEnemyKilled(enemy);
        } else if (event.getEntity() instanceof OperatorEntity operator) {
            session.onOperatorRemoved(operator);
        }
    }

    /** 区块重载后实体重新加入：立刻重推暂停投影（否则最多漂移一个收敛扫描周期）。 */
    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        if (session != null) {
            session.onEntityJoined(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onEntityLeaveLevel(EntityLeaveLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        if (session == null) {
            return;
        }
        if (event.getEntity() instanceof EnemyEntity enemy) {
            session.onEnemyUnloaded(enemy);
        } else if (event.getEntity() instanceof OperatorEntity operator) {
            session.onOperatorUnloaded(operator);
        }
    }

    /**
     * 可部署位标记被摆到可部署区外时提示玩家（不拦截写入）。
     * 放在 runtime 而不是方块类里：DeployTileBlock 只被 runtime 单向查询，不能反向 import runtime。
     */
    @SubscribeEvent
    public static void onEntityPlace(BlockEvent.EntityPlaceEvent event) {
        if (!event.getPlacedBlock().is(ModBlocks.DEPLOY_TILE.get())) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        BattleSession session = SessionManager.get(level);
        if (session != null && !session.definition().regionContains(event.getPos())) {
            player.displayClientMessage(Component.translatable("msg.annihilation_protocol.warn.marker_outside_region"), true);
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            SessionManager.reevaluate(player.getServer());
            // 登录进本关卡 = 独立模式下的"加入"，应得 DP 在这里算一次（已在表里则不动）
            ensureDp(player);
            sendSnapshot(player);
            // 登录是卡组镜像的推送时机之一：客户端那份默认空列表在这里被真值覆盖
            sendDeckSync(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            SessionManager.reevaluate(player.getServer());
        }
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            SessionManager.reevaluate(player.getServer());
            // 换维度进本关卡同样是"加入"：新维度的余额表里没有他，按已过 tick 补一次（中途加入补额）
            ensureDp(player);
            sendSnapshot(player);
            // 换维度就换了会话：镜像里的卡组属于上一个维度的那一份，必须跟着快照一起重推
            sendDeckSync(player);
        }
    }

    /** 进入某关卡会话时给一次应得 DP（独立模式的中途加入补额；已在本局余额表里则跳过）。 */
    private static void ensureDp(ServerPlayer player) {
        if (player.level() instanceof ServerLevel level) {
            BattleSession session = SessionManager.get(level);
            if (session != null) {
                session.ensureDpFor(player.getUUID());
            }
        }
    }

    private static void sendSnapshot(net.minecraft.world.entity.player.Player player) {
        if (player instanceof ServerPlayer serverPlayer && serverPlayer.level() instanceof ServerLevel level) {
            BattleSession session = SessionManager.get(level);
            if (session != null) {
                session.sendSnapshotTo(serverPlayer);
            }
        }
    }

    private static void sendDeckSync(ServerPlayer player) {
        if (player.level() instanceof ServerLevel level) {
            BattleSession session = SessionManager.get(level);
            if (session != null) {
                // 登录（或换维度换会话）时镜像里的 12 张卡必须被真值覆盖
                session.sendDeckStateTo(player);
            }
        }
    }
}
