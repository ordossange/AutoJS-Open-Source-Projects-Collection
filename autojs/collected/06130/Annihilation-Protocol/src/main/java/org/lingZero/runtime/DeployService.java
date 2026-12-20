package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.battle.Deck;
import org.lingZero.battle.DeckRules;
import org.lingZero.battle.DeployResult;
import org.lingZero.battle.DpRules;
import org.lingZero.battle.LevelDefinition;
import org.lingZero.battle.RetreatResult;
import org.lingZero.battle.SlotState;
import org.lingZero.entity.Definitions;
import org.lingZero.entity.OperatorDefinition;
import org.lingZero.entity.OperatorEntity;
import org.lingZero.registry.ModBlocks;
import org.lingZero.registry.ModEntities;

/**
 * 部署校验与生成。所有入口（命令、物品网络请求）都必须经过这里。
 *
 * <p>三个入口（方案 §4 + 决策 R2 + 方案《费用与撤退》§6）：
 * <ul>
 *   <li>{@link #deploy} —— 玩家路径，走完整槽位校验链（卡组 → 槽位 → 在场上限 → DP → 生成 → 扣费）；</li>
 *   <li>{@link #deployByOperatorId} —— op 测试后门，跳过全部槽位校验与 DP 经济，只给 player == null 的脚本/命令用；</li>
 *   <li>{@link #retreat} —— 玩家撤退，回收槽位（进冷却）并返还部分费用。</li>
 * </ul>
 *
 * <p>距离校验已删除（决策 R1）；玩家级部署冷却已删除，改由**槽位**再部署冷却承担（决策 E1/E11）。
 */
public final class DeployService {
    private DeployService() {
    }

    /**
     * 扫描可部署区，返回区域内**真正摆放了 `deploy_tile`** 的可部署位。
     * 扫描量以可部署区大小（{@link LevelDefinition#MAX_REGION_TILES}）为上限，不会扫全世界。
     */
    public static List<BlockPos> deployTiles(ServerLevel level, LevelDefinition definition) {
        List<BlockPos> tiles = new ArrayList<>();
        Block marker = ModBlocks.DEPLOY_TILE.get();
        for (BlockPos pos : definition.deployRegion()) {
            if (level.getBlockState(pos).is(marker)) {
                tiles.add(pos);
            }
        }
        return tiles;
    }

    /**
     * 玩家部署：从**该玩家的卡组**里取 {@code slot} 号槽位的干员并生成（方案 §4 的校验链）。
     *
     * <p>校验顺序：维度 → 会话 → 关卡状态 → 配置 → 目标格（区域 ∩ 标记方块）→ 该格无干员
     * → 槽位（空 / 在场 / 冷却）→ 同时在场上限 → 干员定义 → DP 余额 → 生成 → 扣费。
     *
     * <p>DP 判定放在同时在场上限之后（方案《费用与撤退》§5）：前面任何一步失败都不该扣钱；
     * 扣费本身在实体创建**成功之后**，建失败不动 DP。
     *
     * @param player 槽位入口必须带玩家：没有玩家就没有卡组可用（决策 R2，脚本走 {@link #deployByOperatorId}）
     * @param slot   槽位号；越界按空槽处理（判定在 {@link DeckRules#checkDeploy}，这里不会越界写槽位）
     */
    public static DeployResult deploy(@Nullable ServerPlayer player, ServerLevel level, BlockPos pos, int slot) {
        if (player == null) {
            // 控制台/脚本没有卡组可查：拒绝并指向后门，而不是静默换一个玩家身份部署
            AnnihilationProtocolMod.LOGGER.warn("[AP] 槽位部署缺少玩家 @ {}：脚本/命令请改用 deployByOperatorId", pos);
            return DeployResult.SERVER_ERROR;
        }
        if (player.level() != level) {
            return DeployResult.WRONG_DIMENSION;
        }
        BattleSession session = SessionManager.get(level);
        if (session == null) {
            return DeployResult.NO_SESSION;
        }
        // 部署/撤退共用同一份 canOperate：状态、维度、参与者三件事不再各写一遍（P1-7 的根因）。
        if (!session.canOperate(player)) {
            return session.state().isActive()
                    ? DeployResult.NOT_PARTICIPANT
                    : DeployResult.INVALID_STATE;
        }
        DeployResult targetCheck = checkTargetTile(level, session, pos);
        if (targetCheck != DeployResult.SUCCESS) {
            return targetCheck;
        }
        Deck deck = session.deckFor(player.getUUID());
        DeployResult slotCheck = DeckRules.checkDeploy(deck, slot,
                session.operatorCount(), session.maxConcurrentOperators());
        if (slotCheck != DeployResult.SUCCESS) {
            return slotCheck;
        }
        OperatorDefinition operatorDefinition = Definitions.operator(deck.defIdAt(slot)).orElse(null);
        if (operatorDefinition == null) {
            return DeployResult.INVALID_TYPE;
        }
        // 费用判定插在 DEPLOY_LIMIT 之后、实体创建之前（方案 §5）：前面任何一步失败都不该扣钱，
        // 而"钱不够"是最后一个与"能不能放"无关的判断。这里**只判不扣**——扣费要等实体真的建出来。
        double cost = operatorDefinition.cost();
        // 兜底（**不是主路径**）：参与者表与余额表可能不一致（中途改模式、手动改参与者表），
        // 缺条目会让 dpBalanceOf 返回 0，把一个本该有初始 DP 的玩家彻底锁死。已经有余额的人这里什么也不做。
        session.ensureDpFor(player.getUUID());
        if (!DpRules.canAfford(session.dpBalanceOf(player.getUUID()), cost)) {
            return DeployResult.INSUFFICIENT_DP;
        }
        String selectedSkill = session.selectedSkillAt(player.getUUID(), slot);
        OperatorEntity operator = spawnOperator(level, pos, operatorDefinition, player.getYRot() + 180.0F,
                selectedSkill);
        if (operator == null) {
            // 建失败不动 DP（方案 §10 风险 2）：钱还在，玩家可以换个位置再放
            return DeployResult.SERVER_ERROR;
        }
        // 扣费在实体创建成功之后：单线程下 canAfford 刚刚判过，这里不会再失败；
        // 万一真的判负（余额被同一 tick 里别的入口花掉），把刚生成的实体撤掉，绝不能白送一个干员。
        if (!session.spendDp(player.getUUID(), cost)) {
            operator.discard();
            return DeployResult.INSUFFICIENT_DP;
        }
        // 槽位表 ON_FIELD 与 trackOperator 必须**同处**写入（方案 §9 风险 1）：任一侧漏掉都会让干员
        // 变成"不属于任何槽位"的孤儿——槽位侧漏写会永久卡在 READY（可重复部署同槽位），
        // 追踪侧漏写则该干员不参与阻挡与战斗。
        deck.setSlotState(slot, SlotState.onField(operator.getUUID()));
        if (!session.trackOperator(operator)) {
            // 理论上走不到：槽位刚置 ON_FIELD，trackOperator 不会为它申请 roster。
            // 真走到这里说明槽位/归属已经漂移，宁可失败也不能留下一个无主实体。
            operator.discard();
            deck.setSlotState(slot, SlotState.ready());
            session.markDirty();
            return DeployResult.SERVER_ERROR;
        }
        session.markDirty();
        // 槽位置 ON_FIELD 是结构性变化（该格从此不可部署）：立即把整卡组镜像推给该玩家，
        // 不等冷却期的节流补推——UI 上这张卡必须马上变成"在场"
        session.sendDeckStateTo(player);
        return DeployResult.SUCCESS;
    }

    /**
     * op 测试后门（决策 R2-(c) / E12）：按干员 id 直接生成，**跳过全部槽位校验**——
     * 不读卡组、不算同时在场上限、不占任何槽位。
     *
     * <p>**调试入口，不参与 DP 经济**：这里不判余额、也不扣费。理由与它跳过槽位校验是同一条——
     * 它不占槽位、不触发再部署冷却、不算同时在场上限，本来就是绕过规则的测试通道；
     * 只对这条通道收费，既不保护经济（op 可以反复调它），又会让"摆个靶子测阻挡"被钱挡住。
     * 真正的消费方是 {@link #deploy}，扣费只在那里发生。
     *
     * <p>只给 player == null 的脚本/命令（{@code /ap deploy debug <operatorId> <pos>}）使用。
     * 生成出来的干员照常进会话追踪表（阻挡与战斗都需要它），但因为不属于任何槽位，
     * 它离场时不会触发再部署冷却。世界侧的合法性校验仍然保留：关卡状态、关卡配置、
     * 目标格（可部署区 ∩ 标记方块）、该格无干员、干员 id 合法。
     */
    public static DeployResult deployByOperatorId(ServerLevel level, BlockPos pos, String operatorId) {
        BattleSession session = SessionManager.get(level);
        if (session == null) {
            return DeployResult.NO_SESSION;
        }
        // 非活跃状态（IDLE / 结束态）不再接受生成：P1 起「非活跃 = 没有本局」，
        // 实体加入事件会立即丢弃它，先拒绝比造一个立刻消失的实体清楚。
        if (!session.state().isActive()) {
            return DeployResult.INVALID_STATE;
        }
        DeployResult targetCheck = checkTargetTile(level, session, pos);
        if (targetCheck != DeployResult.SUCCESS) {
            return targetCheck;
        }
        OperatorDefinition operatorDefinition = Definitions.operator(operatorId).orElse(null);
        if (operatorDefinition == null) {
            return DeployResult.INVALID_TYPE;
        }
        // 无槽位干员必须进 roster；满了就别创建实体（D5：写入路径先拒绝，不扣 DP）。
        if (!session.canRegisterSlotlessOperator()) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] roster 已满，拒绝 op 后门部署 {}", operatorId);
            return DeployResult.SERVER_ERROR;
        }
        OperatorEntity operator = spawnOperator(level, pos, operatorDefinition, 0.0F, "");
        if (operator == null) {
            return DeployResult.SERVER_ERROR;
        }
        if (!session.trackOperator(operator)) {
            operator.discard();
            return DeployResult.SERVER_ERROR;
        }
        session.markDirty();
        return DeployResult.SUCCESS;
    }

    /**
     * 撤退：把该槽位上在场（蓝色）的干员撤下来——回收槽位（自动进再部署冷却）并按
     * {@code Config.dpRefundRatio} 返还费用（方案 §6）。
     *
     * <p>校验顺序固定：玩家 → 会话 → 关卡状态 → 槽位是否在场 → 发起者是否参与者。
     * 前三步与 {@link #deploy} 保持同一口径（同一个 NO_SESSION / INVALID_STATE），
     * 这样同一个局面下"能不能撤"与"能不能放"不会给出互相矛盾的理由。
     *
     * <p>返还金额取**该槽位当前 defId 的定义 cost**，不记录"当初花了多少"：调价后语义会漂，
     * 槽位里的 defId 才是权威（方案 §6）。
     *
     * @param slot 槽位号；越界按"不在场"处理（槽位号来自命令/网络，越界不是"有干员"）
     */
    public static RetreatResult retreat(@Nullable ServerPlayer player, ServerLevel level, int slot) {
        if (player == null) {
            // 与 deploy 同口径：撤退要写某人的 DP 与槽位，没有玩家就没有主体
            AnnihilationProtocolMod.LOGGER.warn("[AP] 撤退请求缺少玩家（槽位 {}）", slot);
            return RetreatResult.SERVER_ERROR;
        }
        try {
            BattleSession session = SessionManager.get(level);
            if (session == null) {
                return RetreatResult.NO_SESSION;
            }
            // 与部署共用同一份 canOperate；IDLE/结束态与"不在参与者里"用不同结果区分。
            if (!session.canOperate(player)) {
                return session.state().isActive()
                        ? RetreatResult.NOT_PARTICIPANT
                        : RetreatResult.INVALID_STATE;
            }
            // 只读查卡组：撤退不能为了查槽位凭空建一份卡组并标脏落盘
            Deck deck = session.deckOrNull(player.getUUID());
            if (deck == null || slot < 0 || slot >= deck.slotCount() || !deck.slotState(slot).isOnField()) {
                return RetreatResult.SLOT_NOT_ON_FIELD;
            }
            UUID operatorId = deck.slotState(slot).entityId();
            String defId = deck.defIdAt(slot);
            // 槽位卡在 ON_FIELD 但实体已经不在了（区块卸载后没回来 / 外部移除 / 存档残留）：
            // **仍然算撤退成功**——否则这个槽位永久卡死，玩家再也部署不了它（方案 §10 风险 4）。
            // 但"查不到实体"有两种，必须分开：真的没了，与**它的区块还没加载**。
            Entity entity = level.getEntity(operatorId);
            if (entity != null) {
                entity.discard();
            } else if (!lastKnownAreaLoaded(level, session, operatorId)) {
                // 区块没加载（或根本没有位置记录）时干员可能还站在那儿：照旧释放槽位 + 退款等于
                // 白送一次退款，还把这个槽位放回可部署状态（同一个干员被"复制"一份）。
                // 所以这里**拒绝撤退、不退款、不动槽位**，位置记录也留着，等区块加载后玩家再撤一次。
                AnnihilationProtocolMod.LOGGER.warn(
                        "[AP] 拒绝撤退：干员 {} 所在区块尚未加载，暂时无法定位（最后已知位置 {}），等区块加载后再试",
                        operatorId, session.operatorLastKnownPos(operatorId));
                return RetreatResult.SERVER_ERROR;
            }
            // 先回收槽位（进冷却，规则只在 BattleSession#releaseSlotOf 一处；位置记录也在那里一并清掉），再返还。
            // 已知的一 tick 偏差（不修）：discard 掉的干员要到下一次 refreshLoadedEntities() 才从
            // trackedOperators 摘除，所以本 tick 内 session.operatorCount() 仍会把他算进 DEPLOY_LIMIT
            // （多算 1）。单 tick 内玩家不可能连做两件事，下一 tick 自愈。
            session.releaseSlotOf(operatorId);
            // 撤退不一定触发 LivingDeathEvent：显式清掉技能持久状态。
            session.clearSkillState(operatorId);
            OperatorDefinition definition = Definitions.operator(defId).orElse(null);
            if (definition == null) {
                // 槽位干员的定义已经不存在（未知/被删干员）：槽位照样回收，但没有 cost 可返。
                // 与 BattleSession#redeployCooldownOf 的兜底同一条思路：卡死比少返更糟。
                AnnihilationProtocolMod.LOGGER.warn("[AP] 撤退的槽位干员 {} 没有定义，不返还 DP", defId);
            } else {
                session.refundDp(player.getUUID(), definition.cost());
            }
            return RetreatResult.SUCCESS;
        } catch (RuntimeException e) {
            // 兜底：撤退是玩家主动操作，任何意外都不能把异常抛回网络层
            AnnihilationProtocolMod.LOGGER.error("[AP] 撤退失败：槽位 {}", slot, e);
            return RetreatResult.SERVER_ERROR;
        }
    }

    /**
     * 该干员**最后已知位置**所在的区块是否已加载（{@code getChunkNow} 只查已加载，不触发加载）。
     *
     * <p>没有位置记录时返回 {@code false}：无从判断它在不在，按"定位不了"处理比按"已经没了"处理安全 ——
     * 后者会退款，并把一个可能仍在场的干员从槽位上摘掉。
     */
    private static boolean lastKnownAreaLoaded(ServerLevel level, BattleSession session, UUID operatorId) {
        BlockPos lastKnown = session.operatorLastKnownPos(operatorId);
        if (lastKnown == null) {
            return false;
        }
        return level.getChunkSource().getChunkNow(
                SectionPos.blockToSectionCoord(lastKnown.getX()),
                SectionPos.blockToSectionCoord(lastKnown.getZ())) != null;
    }

    /** 世界侧的公共校验：配置完整 → 目标格在可部署区内 → 该格摆了标记方块 → 该格没有干员。 */
    private static DeployResult checkTargetTile(ServerLevel level, BattleSession session, BlockPos pos) {
        LevelDefinition definition = session.definition();
        if (!definition.isConfigured()) {
            return DeployResult.NOT_CONFIGURED;
        }
        // 可部署位 = 可部署区（查找范围）∩ deploy_tile 标记方块。
        // 路径格只要摆了标记方块就能站人——阻挡玩法正是靠这个。
        if (!definition.regionContains(pos)) {
            return DeployResult.NOT_IN_REGION;
        }
        if (!level.getBlockState(pos).is(ModBlocks.DEPLOY_TILE.get())) {
            return DeployResult.MISSING_MARKER;
        }
        if (!level.getEntitiesOfClass(OperatorEntity.class, new AABB(pos)).isEmpty()) {
            return DeployResult.OCCUPIED;
        }
        return DeployResult.SUCCESS;
    }

    /** 生成干员实体；失败返回 null，由调用方转成 {@link DeployResult#SERVER_ERROR}。 */
    @Nullable
    private static OperatorEntity spawnOperator(ServerLevel level, BlockPos pos, OperatorDefinition definition,
            float yRot, String selectedSkillId) {
        OperatorEntity operator = ModEntities.OPERATOR_GUARD.get().create(level);
        if (operator == null) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 干员实体创建失败：{}", definition.id());
            return null;
        }
        operator.setDefId(definition.id());
        operator.setSelectedSkillId(selectedSkillId);
        // 归属（levelId + runGeneration）统一在 BattleSession#trackOperator 写：此刻 levelId 还是 null，
        // 加入事件会跳过它；trackOperator 在 add 之后紧接着补上，不会留下"有 levelId 没代际"的中间态。
        operator.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, yRot, 0.0F);
        operator.applyDefinition();
        if (!level.addFreshEntity(operator)) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 干员实体加入世界失败：{} @ {}", definition.id(), pos);
            return null;
        }
        return operator;
    }
}
