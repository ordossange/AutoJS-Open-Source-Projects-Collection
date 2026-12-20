package org.lingZero.runtime;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.lingZero.battle.LevelRecord;
import org.lingZero.battle.PauseCause;
import org.lingZero.battle.PauseRules;

/**
 * 按维度持有会话，并驱动暂停/恢复判定。
 *
 * <p>判定频率：每 `PAUSE_CHECK_INTERVAL_TICKS` tick 一次；玩家登录/登出/换维度时由
 * {@link #reevaluate(MinecraftServer)} 立即补一次（不等 tick 周期）。
 */
public final class SessionManager {
    private static final Map<ServerLevel, BattleSession> SESSIONS = new HashMap<>();
    private static final int PAUSE_CHECK_INTERVAL_TICKS = 20;

    private SessionManager() {
    }

    /**
     * 取得维度会话；**首次调用有副作用**：从 {@link LevelRegistry} 取（或创建）该维度的关卡记录，
     * 并执行 BattleSession#onLoaded（接管属于本关卡的实体、清理其余）。
     *
     * <p>记录侧的规范化由 {@link LevelRegistry} 在载入与会话建立时统一完成（`LevelLoadRules.normalize` 单一入口）。
     *
     * @return 会话；**注册表处于只读拒绝模式时返回 `null`**，调用方必须停止后续操作
     */
    @Nullable
    public static BattleSession ensureSession(ServerLevel level) {
        BattleSession session = SESSIONS.get(level);
        if (session == null) {
            LevelRegistry registry = LevelRegistry.of(level.getServer());
            LevelRecord record = registry.ensureForDimension(level);
            if (record == null) {
                return null;
            }
            session = new BattleSession(level, record, registry);
            SESSIONS.put(level, session);
            registry.normalizeForNewSession(record);
            session.onLoaded();
        }
        return session;
    }

    @Nullable
    public static BattleSession get(ServerLevel level) {
        return SESSIONS.get(level);
    }

    public static void unload(ServerLevel level) {
        SESSIONS.remove(level);
    }

    public static void tickAll(MinecraftServer server) {
        boolean evaluate = server.getTickCount() % PAUSE_CHECK_INTERVAL_TICKS == 0;
        for (ServerLevel level : server.getAllLevels()) {
            BattleSession session = SESSIONS.get(level);
            if (session == null) {
                continue;
            }
            if (evaluate) {
                evaluatePause(level, session);
            }
            session.tick();
        }
    }

    /** 事件驱动的立即重算（登录 / 登出 / 换维度 / 关服）。 */
    public static void reevaluate(MinecraftServer server) {
        for (ServerLevel level : server.getAllLevels()) {
            BattleSession session = SESSIONS.get(level);
            if (session != null) {
                evaluatePause(level, session);
            }
        }
    }

    /** 关服兜底：把仍在运行的一律按自动暂停写入记录（随后 `stopServer` 会保存世界）。 */
    public static void pauseAllRunning(MinecraftServer server) {
        for (ServerLevel level : server.getAllLevels()) {
            BattleSession session = SESSIONS.get(level);
            if (session != null && session.state() == org.lingZero.battle.LevelState.RUNNING) {
                session.pause(PauseCause.AUTO);
            }
        }
    }

    /** `/ap resume` 用：参与者是否全部在关卡维度内（手动暂停也要过这一关之外的检查由命令层决定）。 */
    public static boolean allParticipantsPresent(ServerLevel level, BattleSession session) {
        return PauseRules.allPresent(session.participants(), presentPlayerIds(level));
    }

    private static void evaluatePause(ServerLevel level, BattleSession session) {
        List<UUID> participants = session.participants();
        if (participants.isEmpty()) {
            return;
        }
        Set<UUID> present = presentPlayerIds(level);
        if (!session.isAutoPauseSuppressed() && PauseRules.shouldPause(session.state(), participants, present)) {
            session.pause(PauseCause.AUTO);
        } else if (PauseRules.shouldResume(session.state(), session.pauseCause(), participants, present)) {
            session.resume();
        }
    }

    private static Set<UUID> presentPlayerIds(ServerLevel level) {
        Set<UUID> ids = new HashSet<>();
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            if (player.level() == level) {
                ids.add(player.getUUID());
            }
        }
        return ids;
    }
}
