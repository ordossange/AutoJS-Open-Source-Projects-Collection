package org.lingZero.client;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lingZero.battle.DeckCodec;
import org.lingZero.battle.DeployResult;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.RetreatResult;
import org.lingZero.battle.SkillSelectResult;

/**
 * 客户端只读缓存：服务端广播的唯一落点。
 * 后续版本加 HUD 时，只需从这里读取，不必改动服务端。
 *
 * <p>三份来源要分清：{@link #apply} 收的是**按维度广播**的关卡快照；{@link #applyDeckState} 收的是
 * **per-player** 的整卡组镜像（部署 UI 画 12 张卡的数据来源）；{@link #applyDp} 收的是**per-player**
 * 的 DP 余额。镜像（含 {@link #deckSlots()} 与 {@link #dp()}）只用于显示、发请求与**失败反馈**
 * （{@link #onRetreatResult} 只在失败时提示）——服务端一律用自己那份数据重新校验，不信任这里的任何值
 * （客户端镜像不是真值，DP 也一样：能不能部署/撤退由服务端当场按真值判定）。
 *
 * <p><b>只存有消费方的字段</b>：选中槽位号 / 该槽 defId / 剩余冷却 / 最后一次撤退结果这四样曾经也镜像到
 * 这里，但整个 {@code client} 包（含 {@code ui/}）没有任何一处读它们——发出去与算出来都白花协议成本，
 * 已连通道一并删除（{@code DECK_SYNC} 端点与 {@code DEPLOY_RESULT} 的 {@code remainingCooldown} 参数）。
 * 要加回来，先有读的地方。
 *
 * <p><b>生命周期与维度</b>：本类是 static 镜像，**没有任何服务端路径能在没有会话时把它纠回来**
 * （该维度没有会话 → 服务端一个包都不推）。所以两件事由客户端自己负责：
 * <ol>
 *   <li>{@link #reset()}：断线 / 换存档 / 换服时整个清空，挂点见 {@code ClientSessionEvents}
 *       （{@code ClientPlayerNetworkEvent.LoggingOut} 与 {@code LoggingIn}）；</li>
 *   <li>{@link #isForCurrentDimension()}：快照自带"来自哪个维度"（服务端在发送点填），
 *       HUD 画之前先对一次当前维度 —— 换维度/换存档后不会继续画上一局。</li>
 * </ol>
 */
@OnlyIn(Dist.CLIENT)
public final class ClientBattleState {
    private static LevelState state = LevelState.IDLE;
    private static int gateHp;
    private static int gateMaxHp;
    private static int remaining;
    private static int alive;
    private static int wavesFired;
    private static int wavesTotal;
    private static boolean received;
    /** 整卡组镜像：每个槽位的 defId / 状态 / 剩余冷却，DECK_STATE_SYNC 的落点（空列表 = 还没同步过）。 */
    private static List<DeckCodec.SlotView> deckSlots = List.of();
    /**
     * {@link #dp()} 的"未同步"哨兵：客户端**不读 {@code Config}**，拿不到 {@code Config.dpInitial}，
     * 所以拿 -1 表示"还没有值"，而不是假装成 0（真实余额恰好为 0 也是合法状态）。
     */
    private static final double DP_NOT_SYNCED = -1.0;
    /** 镜像的 DP 余额（DP_SYNC 的落点）；{@link #DP_NOT_SYNCED} = 还没同步过。 */
    private static double dp = DP_NOT_SYNCED;
    /** 是否收到过一次 DP_SYNC：false 时 {@link #dp()} 的 -1 是"没有值"，不是"余额为 0"。 */
    private static boolean dpSynced;
    /**
     * 最近一次快照**来自哪个维度**（服务端在发送点填进来的，见 {@code APPackets#rpcTo}）。
     *
     * <p>为什么必须记它：{@link #received()} 只说"这辈子收到过快照"，而这份快照可能来自上一个维度、
     * 甚至上一份存档。HUD 与部署界面要看的是"**这个维度**现在是什么状态"，两者不是一回事。
     * 存 {@link ResourceKey} 而不是字符串：比较走 {@code equals}，每帧零分配
     * （{@code mc.level.dimension()} 返回的是世界自己持有的那个 key）。
     */
    @Nullable
    private static ResourceKey<Level> snapshotDimension;

    private ClientBattleState() {
    }

    /**
     * **断线 / 换存档 / 换连接时把镜像整个清回默认值**（挂点见 {@code ClientSessionEvents}：
     * {@code ClientPlayerNetworkEvent.LoggingOut} 与 {@code .LoggingIn}）。
     *
     * <p>为什么必须有这个入口：本类是 **static** 的，且 {@link #received()} 一旦为 true 就再也不会变回
     * false——换存档后它恒真，而 {@code mc.level != null} 也成立，于是 HUD 继续画上一局的
     * 「作战中 / 蓝门 40/100 / 剩余 12」，部署界面照样铺出上一个服的卡组（拖出去被服务端拒）。
     * 服务端这边帮不上忙：{@code SessionEvents#sendSnapshot} 在该维度没有会话时直接 return，什么都不推
     * ——"客户端永远等不到那份纠正包"。
     *
     * <p>所以撤场景时**必须**由客户端自己抹掉，而不是等服务器推一份新快照覆盖。
     * 清空后 {@link #received()} 为 false、{@link #dp()} 回到 {@link #DP_NOT_SYNCED} 哨兵，
     * 所有"未同步"分支重新生效。
     */
    public static void reset() {
        state = LevelState.IDLE;
        gateHp = 0;
        gateMaxHp = 0;
        remaining = 0;
        alive = 0;
        wavesFired = 0;
        wavesTotal = 0;
        received = false;
        snapshotDimension = null;
        deckSlots = List.of();
        dp = DP_NOT_SYNCED;
        dpSynced = false;
    }

    /**
     * 服务端 BATTLE_SNAPSHOT 的落点：**一次覆盖全部字段**，不做增量。
     *
     * <p>波次进度跟着同一份快照进来，而不是另开一个 {@code applyProgress(int, int)}：服务端
     * {@code BattleSession#flushSnapshot} 是整包按 {@code equals} 去重后广播的，拆成两次写入会让 HUD 的
     * "波次"与"蓝门/剩余"短暂来自两份不同的快照（刚触发一波时读到的还是上一波的数）。
     * 加参数而不是加重载，也让"有字段没人写"在这一处就编译不过。
     */
    public static void apply(LevelState newState, int newGateHp, int newGateMaxHp, int newRemaining, int newAlive,
                             int newWavesFired, int newWavesTotal, String dimensionId) {
        boolean stateChanged = !received || newState != state;
        boolean gateDamaged = received && newGateHp < gateHp;
        state = newState;
        gateHp = newGateHp;
        gateMaxHp = newGateMaxHp;
        remaining = newRemaining;
        alive = newAlive;
        wavesFired = newWavesFired;
        wavesTotal = newWavesTotal;
        // 维度由服务端在发送点填（客户端自己猜会在"换维度但还没加载完"时猜错，见 SnapshotSink 的广播口径）
        snapshotDimension = parseDimension(dimensionId);
        received = true;
        if (stateChanged) {
            message(Component.translatable("msg.annihilation_protocol.level_state",
                    Component.translatable("msg.annihilation_protocol.state." + newState.name())));
        } else if (gateDamaged) {
            message(Component.translatable("msg.annihilation_protocol.gate_hp", newGateHp, newGateMaxHp));
        }
    }

    /**
     * 服务端 DECK_STATE_SYNC 的落点：整卡组镜像（编码见 {@code battle/DeckCodec}）。
     *
     * <p>解码契约是"绝不抛异常"，这里的 try/catch 只是最后一道保险：真出了意外就**保留旧镜像**，
     * 一次坏包不该把已经画出来的界面清空（什么都没学到，就不该覆盖已有的数据）。
     */
    public static void applyDeckState(String encoded) {
        List<DeckCodec.SlotView> decoded;
        try {
            decoded = DeckCodec.decode(encoded);
        } catch (RuntimeException e) {
            return;
        }
        deckSlots = decoded;
    }

    /**
     * 服务端 DP_SYNC 的落点：只覆盖镜像（一个标量）。
     *
     * <p>不在这里比对"够不够某个干员的费用"——本类不知道玩家要部署谁，够不够花由服务端判定；
     * 客户端拿这个值画 UI，读法与 {@link #deckSlots()} 相同（先看 {@link #dpSynced()} 再用）。
     */
    public static void applyDp(double newBalance) {
        dp = newBalance;
        dpSynced = true;
    }

    /**
     * 服务端 RETREAT_RESULT 的落点：**只提示失败**。
     *
     * <p><b>为什么只提示失败</b>：成功时卡面从蓝变灰（进再部署冷却）本身就是最直接的反馈，再弹一条
     * 只是噪音；而失败是**静默失败**——镜像过期（丢包，或服务端刚被别人撤走）时玩家点蓝色卡，
     * 卡面什么都不变、也没有任何提示，他会以为"没点中"，然后反复点。这条 action bar 的唯一目的
     * 就是打断那个循环，所以它不是"顺手加的提示"。
     *
     * <p>结果**不做镜像**：这一层只负责提示（结果本身在服务端才是真值，UI 也不画它）。
     * 玩家为 null（主菜单 / 断线瞬间收到包）时静默跳过，见 {@link #message}。
     */
    public static void onRetreatResult(RetreatResult result) {
        // result 为 null 只可能来自服务端的 bug（RPC 直接送枚举）；这时不提示，也不把客户端崩在这一行
        if (result != null && result != RetreatResult.SUCCESS) {
            message(Component.translatable("msg.annihilation_protocol.retreat." + result.name()));
        }
    }

    /** 部署回执：只提示结果。剩余冷却不再下发——客户端没有任何地方读它（见类注释）。 */
    public static void onDeployResult(DeployResult result) {
        message(Component.translatable("msg.annihilation_protocol.deploy." + result.name()));
    }

    /** 技能选择回执：成功不提示（卡组镜像刷新），失败弹动作栏。 */
    public static void onSkillSelectResult(SkillSelectResult result) {
        if (result != null && result != SkillSelectResult.SUCCESS) {
            message(Component.translatable("msg.annihilation_protocol.skill.error." + result.name()));
        }
    }

    private static void message(Component component) {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            player.displayClientMessage(component, true);
        }
    }

    public static LevelState state() {
        return state;
    }

    public static int gateHp() {
        return gateHp;
    }

    public static int gateMaxHp() {
        return gateMaxHp;
    }

    public static int remaining() {
        return remaining;
    }

    public static int alive() {
        return alive;
    }

    /**
     * 是否收到过至少一份关卡快照；false = 这个维度的会话还没推过任何东西。
     *
     * <p>HUD 必须先看这个：没收到过快照时读到的全是字段默认值（0/0 的血条、0 个敌人），
     * 与"蓝门真的被打破了""敌人真的清光了"画出来一模一样。
     *
     * <p><b>但它只说了"收到过"，不说"是不是这个维度/这一份存档的"</b>：换维度、换存档之后镜像里那份
     * 快照依然在（服务端没有会话时一个包都不推，纠不回来）。要画 HUD 请用
     * {@link #isForCurrentDimension()}，它把这条与 received 一起判了。
     */
    public static boolean received() {
        return received;
    }

    /**
     * **门 1：镜像里的这份快照属于玩家当前所在的维度吗。**
     *
     * <p>比单看 {@link #received()} 强的地方：{@code received} 只说"收到过"，而换维度之后上一维度的
     * 快照仍然在镜像里（服务端不会推空包纠正）。不判维度就会出现「站在主世界，HUD 画着战斗维度的
     * 上一局」。同时也涵盖"还没收到过快照"与"没进世界（{@code mc.level == null}）"两种情形。
     *
     * <p>每帧调用：比较是两个 {@link ResourceKey} 的 {@code equals}（字符串比较），**零分配**——
     * 所以这里刻意存 key 而不是 {@code dimension().location().toString()}
     * （那个每次调用都会 new 一个 String）。
     */
    public static boolean isForCurrentDimension() {
        if (!received || snapshotDimension == null) {
            return false;
        }
        Level level = Minecraft.getInstance().level;
        return level != null && snapshotDimension.equals(level.dimension());
    }

    /** 服务端发来的维度 id（{@code "annihilation_protocol:battle"} 这种形式）→ 比较用的 key；解析不了 = null。 */
    @Nullable
    private static ResourceKey<Level> parseDimension(@Nullable String dimensionId) {
        ResourceLocation id = dimensionId == null ? null : ResourceLocation.tryParse(dimensionId);
        return id == null ? null : ResourceKey.create(Registries.DIMENSION, id);
    }

    /** 本局已触发的波次数（服务端 {@code LevelRecord#firedWaves} 的大小）；没有波次表时恒为 0。 */
    public static int wavesFired() {
        return wavesFired;
    }

    /** 关卡波次表的大小；0 = 本关没有波次表（按数量 / 间隔驱动的老式关卡）。 */
    public static int wavesTotal() {
        return wavesTotal;
    }

    /** 整卡组镜像（按槽位顺序）；空列表 = 还没收到过 DECK_STATE_SYNC，UI 应显示占位而不是 0 张卡。 */
    public static List<DeckCodec.SlotView> deckSlots() {
        return deckSlots;
    }

    /** 镜像的 DP 余额；返回 {@link #DP_NOT_SYNCED}（-1）= 还没收到过 DP_SYNC，读前先看 {@link #dpSynced()}。 */
    public static double dp() {
        return dp;
    }

    /** 镜像是否已收到过一次 DP_SYNC（false = 现在 {@link #dp()} 读到的是 -1 哨兵而非真实余额）。 */
    public static boolean dpSynced() {
        return dpSynced;
    }
}
