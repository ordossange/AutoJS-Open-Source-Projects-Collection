package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.BattleRules;
import org.lingZero.battle.BuildBox;
import org.lingZero.battle.CellState;
import org.lingZero.battle.Deck;
import org.lingZero.battle.DeckCodec;
import org.lingZero.battle.DeckRules;
import org.lingZero.battle.DpRules;
import org.lingZero.battle.LevelCellSync;
import org.lingZero.battle.LevelDefinition;
import org.lingZero.battle.LevelEntityRef;
import org.lingZero.battle.LevelInvariants;
import org.lingZero.battle.LevelLayout;
import org.lingZero.battle.LevelRecord;
import org.lingZero.battle.LevelSkillState;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.PauseCause;
import org.lingZero.battle.SlotState;
import org.lingZero.battle.SlotTrackingRules;
import org.lingZero.battle.SkillRegistry;
import org.lingZero.battle.SkillSelectResult;
import org.lingZero.battle.SkillSelectionRules;
import org.lingZero.battle.SkillSelectionView;
import org.lingZero.battle.SkillSpec;
import org.lingZero.battle.SpawnQueue;
import org.lingZero.battle.StructureJob;
import org.lingZero.battle.WaveContext;
import org.lingZero.battle.WaveEntry;
import org.lingZero.battle.WavePlan;
import org.lingZero.battle.WaveRules;
import org.lingZero.entity.Definitions;
import org.lingZero.entity.EnemyDefinition;
import org.lingZero.entity.EnemyEntity;
import org.lingZero.entity.OperatorDefinition;
import org.lingZero.entity.OperatorEntity;
import org.lingZero.registry.ModEntities;

/**
 * 关卡会话：服务端唯一权威。持有实体追踪表，驱动生成队列、阻挡、战斗与胜负判定。
 *
 * <p>暂停语义：`PAUSED` 时会话不推进玩法（生成/移动/阻挡/战斗/到门/胜负全停），
 * 但**接管窗口与快照节流照常走**（否则恢复接管会坏掉）。实体的 `paused` 只是运行期投影。
 */
public class BattleSession {
    private static final int SNAPSHOT_INTERVAL_TICKS = 5;
    /**
     * 冷却期的卡组镜像补推间隔（tick）。
     *
     * <p><b>为什么不是每 tick</b>：槽位冷却每 tick 都在变，逐 tick 推就是 **20 包/秒/玩家** 的常驻流量，
     * 而 UI 上的倒计时只需要 1 秒粒度（"剩余 12 秒"vs"剩余 11.95 秒"没有区别）。
     * 结构性变化（部署成功 / 干员离场 / 冷却归零 / 卡组编辑）另有即时推送，不受这条节流影响。
     *
     * <p>DP 镜像**复用同一个窗口**（不另开计时器）：两者都在 RUNNING 下逐 tick 变，1 秒粒度对
     * "剩余 12 秒"和"余额 12 → 13"同样够用，同一次遍历里一起发。见 {@link #tickDeckStatePush}。
     */
    private static final int DECK_STATE_PUSH_INTERVAL_TICKS = 20;
    /** 到蓝门的到达判定半径；敌人侧到路径点的阈值见 EnemyEntity#ARRIVE_RADIUS（0.25）。 */
    private static final double GATE_ARRIVAL_RADIUS = 0.75;
    /** 载入后持续接管残留实体的窗口：实体随区块陆续载入，一次遍历接不全。 */
    private static final int STALE_CLEANUP_TICKS = 200;
    /** 窗口结束后的收敛扫描间隔：晚加载的敌人仍要能被接管（否则会走到门却不被结算）。 */
    private static final int TAKEOVER_SWEEP_TICKS = 100;
    /** 恢复（resume / 会话建立）后允许实体随区块重新加载的宽限 tick；期间不把“看不见”当成“丢失”。 */
    private static final int LOST_GRACE_TICKS = 200;
    /** 关卡级"同时在场上限"的代码默认值（决策 E11：原 Config 项已删除；关卡数据可覆盖）。 */
    private static final int DEFAULT_MAX_CONCURRENT_OPERATORS = 8;
    /** 未设置过选中槽位时的默认值（决策 E2：默认 0 号槽）。 */
    private static final int DEFAULT_SELECTED_SLOT = 0;
    /** 槽位干员的定义查不到时的再部署冷却兜底（同时打 WARN，免得槽位卡到没有冷却可走）。 */
    private static final int FALLBACK_REDEPLOY_COOLDOWN_TICKS = 200;
    /** reset 后额外清场的 tick 数：清掉那些在 reset 同一 tick 才加载出来、第一次遍历没看见的实体。 */
    private static final int POST_RESET_SWEEP_TICKS = 20;

    private final ServerLevel level;
    private final LevelRecord record;
    /** 关卡注册表：既是脏标记落点，也是状态迁移的唯一入口（{@link LevelRegistry#applyState}）。 */
    private final LevelRegistry registry;
    private final Map<UUID, BlockPos> trackedEnemies = new HashMap<>();
    private final Map<UUID, BlockPos> trackedOperators = new HashMap<>();
    /** 每个玩家的选中槽位（决策 E2：纯内存态，关服即丢；没设置过按 {@link #DEFAULT_SELECTED_SLOT}）。 */
    private final Map<UUID, Integer> selectedSlots = new HashMap<>();
    /** 本局锁定的技能选择快照：player -> slot -> skillId；PAUSED 从 Deck 重建，RUNNING 不再变。 */
    private final Map<UUID, List<String>> runSkillSelections = new HashMap<>();
    private final SpawnQueue spawnQueue = new SpawnQueue();
    private final List<EnemyEntity> loadedEnemies = new ArrayList<>();
    private final List<OperatorEntity> loadedOperators = new ArrayList<>();
    private final SkillRuntime skillRuntime = new SkillRuntime();
    private int staleCleanupTicks;
    private int takeoverSweepCooldown = TAKEOVER_SWEEP_TICKS;
    /** reset 后额外清场剩余 tick；start 会清零，避免新一局的实体被上一局的扫尾误删。 */
    private int postResetSweepTicks;
    /** 恢复后的丢失宽限 tick：>0 时 refreshLoadedEntities 不结算“区块已加载但实体暂时不见”的追踪项。 */
    private int lostGraceTicks;
    private int blockCheckCooldown;
    private int snapshotCooldown;
    /** 节流计数：卡组镜像与 DP **共用**这一个窗口（见 {@link #tickDeckStatePush}）。 */
    private int deckStatePushCooldown;
    /** 手动恢复后抑制 AUTO 暂停，直到下一次 start/reset（运行期旗标，不落盘）。 */
    private boolean autoPauseSuppressed;
    /**
     * 当前在跑的结构任务（**per-session 至多一个**）。运行期状态，不落盘 —— 重启后的依据是
     * {@code LevelRecord.buildBox}（清哪里）+ {@code LevelRecord.structureDirty}（有没有活没干完），
     * 见 {@link #recoverPendingCleanup()}。**只有 {@code buildBox} 是不够的**：结束态的格子恒为
     * CLEANING（重启时按记录状态重建，所以它也表达不了"做完了"），而 {@code buildBox} 只说明"这一关
     * 最后一次涉及那片地"，成功后它还可能是收窄过的（FILL）甚至已清空（CLEAR）——光看它分不清
     * "还没清"与"已经清完了"。
     */
    @Nullable
    private StructureTask structureTask;
    /**
     * 待写入记录的<b>绝对</b>布局：{@link #beginFill} 收下时换好锚点（{@link LevelLayout#rebasedOn}），
     * <b>FILL 成功那一刻</b>才整份写进 {@link LevelRecord#definition()}（{@link #tickStructureTask()}）。
     *
     * <p><b>不落盘、也不提前清空</b>：填到一半崩服时，记录必须仍与上一次成功状态一致——世界是半完成的，
     * 重启后由 {@code structureDirty} 触发的是<b>重新清理</b>（不是重跑填充，填充要重新 build）；
     * 配置若在 beginFill 就写进去，就成了"关还没建好、坐标已经搬家"。
     * 同理盒内配置点的清除也只能发生在成功那一刻（CLEAR 成功 → {@code clearLayoutInside}）。
     */
    @Nullable
    private LevelLayout pendingLayout;
    @Nullable
    private Snapshot lastSent;

    public BattleSession(ServerLevel level, LevelRecord record, LevelRegistry registry) {
        this.level = level;
        this.record = record;
        this.registry = registry;
    }

    public ServerLevel level() {
        return level;
    }

    /** 本会话对应的关卡记录 id（诊断 / 注册表按记录排除用）。 */
    public UUID levelId() {
        return record.id();
    }

    public LevelDefinition definition() {
        return record.definition();
    }

    public LevelState state() {
        return record.state();
    }

    public boolean isPaused() {
        return record.state() == LevelState.PAUSED;
    }

    public PauseCause pauseCause() {
        return record.pauseCause();
    }

    public List<UUID> participants() {
        return record.participants();
    }

    /**
     * 参与者门：**空名单 = 控制台起局 / 无队伍模式，不设门**（与 {@code PauseRules} 的
     * “空名单不参与暂停判定”同口径）。非空时只有名单里的玩家可以操作。
     */
    public boolean isPermitted(@Nullable UUID playerId) {
        return playerId != null
                && (record.participants().isEmpty() || record.participants().contains(playerId));
    }

    /**
     * 玩家操作干员的总门（**部署 / 撤退共用同一份判定**）：
     * <b>RUNNING 或 PAUSED + 在关卡维度 + 参与者名单（空名单放行）</b>。
     *
     * <p>PAUSED 只冻结被动推进（DP 自然回复、实体 tick、冷却），不阻止玩家主动操作。
     *
     * <p>DP 发放走 {@link #isPermitted} 而不是这里：开局给参与者补 DP 时状态还没切到 RUNNING，
     * 拿这个门会把"开局初始 DP"整段挡掉。
     */
    public boolean canOperate(@Nullable ServerPlayer player) {
        if (player == null || player.level() != level) {
            return false;
        }
        return record.state().isActive() && isPermitted(player.getUUID());
    }

    public int gateHp() {
        return record.gateHp();
    }

    public int gateMaxHp() {
        return record.gateMaxHp();
    }

    public int remaining() {
        return record.remaining();
    }

    public int alive() {
        return record.alive();
    }

    public int pending() {
        return record.pending();
    }

    public long runGeneration() {
        return record.runGeneration();
    }

    public int levelTicks() {
        return record.levelTicks();
    }

    /**
     * 已触发的波次下标（0 基，落盘在 {@link LevelRecord}）。写回只发生在两处：
     * {@link #advanceWaves()}（真正触发时）与 {@link #clearFiredWaves()}（新的一局 / 波次表被编辑）。
     * 只读消费方是 {@code /ap wave list}（标"已触发"）与 {@link #checkVictory}（判定是否还能判胜）。
     */
    public List<Integer> firedWaves() {
        return record.firedWaves();
    }

    /**
     * 清空"已触发波次"。三处调用点，理由同源——**旧的已触发下标立刻失去意义**：
     * <ul>
     *   <li>{@link #start(int, int)} / {@link #startByWaves()}（经 {@link #beginRun}）：新的一局是新的进度；</li>
     *   <li>{@link #reset()}：同上，与 {@code resetDp()} 同处、同理；</li>
     *   <li>命令层每次改写波次表之后（{@code /ap wave add|entry|remove|clear}）：行号变了，
     *       旧下标指向的已经不是当初那一波。幂等、纯防御——宁可重刷一波，也不能"表里有一波永远不刷"。</li>
     * </ul>
     */
    public void clearFiredWaves() {
        record.clearFiredWaves();
        registry.markDirty();
    }

    public int operatorCount() {
        return trackedOperators.size();
    }

    public int trackedEnemyCount() {
        return trackedEnemies.size();
    }

    /**
     * 只读诊断：记录不变量 + 会话侧的一致性检查。
     * 命令层拿它输出 {@code /ap debug verify}；不修任何状态。
     */
    public List<String> invariantIssues() {
        List<String> issues = new ArrayList<>(LevelInvariants.check(record));
        if (trackedEnemies.size() != record.alive()) {
            issues.add("附加：追踪表与 alive 不一致：trackedEnemies=" + trackedEnemies.size()
                    + "，alive=" + record.alive());
        }
        // INV-10（运行期，仅已加载区块）：levelId 匹配但没有 roster/槽位支撑的实体不得存在。
        // 这是"同代但不在清单里"的最后一道现场检查；正常路径在加入/接管时就已丢弃。
        for (Entity entity : level.getAllEntities()) {
            if (entity instanceof EnemyEntity enemy && !enemy.isRemoved() && record.id().equals(enemy.levelId())
                    && !record.rosterContains(enemy.getUUID())) {
                issues.add("INV-10 已加载敌人 " + enemy.getUUID() + " 属于本关但不在 roster 中");
            } else if (entity instanceof OperatorEntity operator && !operator.isRemoved()
                    && record.id().equals(operator.levelId()) && !record.ownsEntity(operator.getUUID())) {
                issues.add("INV-10 已加载干员 " + operator.getUUID() + " 属于本关但无槽位/roster 归属");
            }
        }
        return issues;
    }

    public List<EnemyEntity> loadedEnemies() {
        return loadedEnemies;
    }

    public List<OperatorEntity> loadedOperators() {
        return loadedOperators;
    }

    public SkillRuntime skillRuntime() {
        return skillRuntime;
    }

    /** 技能选择的服务端只读视图；不创建 Deck、不改状态。 */
    public SkillSelectionView selectionView(UUID playerId) {
        Deck deck = record.deck(playerId);
        List<SkillSelectionView.Slot> slots = new ArrayList<>();
        if (deck != null) {
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                String defId = deck.defIdAt(slot);
                List<String> allowed = Definitions.skillsFor(defId);
                String selected = SkillSelectionRules.effectiveSkill(deck.skillIdAt(slot), allowed);
                slots.add(new SkillSelectionView.Slot(slot, defId, allowed, selected));
            }
        }
        return new SkillSelectionView(slots, SkillSelectionRules.canEdit(record.state()));
    }

    /**
     * 选择某玩家某槽位的技能；只有 IDLE 允许修改。
     *
     * <p>空 skillId 表示清除选择。合法性与技能存在性在这里统一校验；调用方（命令/UI）
     * 不得跳过这一步直接写 Deck。
     */
    public SkillSelectResult selectSkill(@Nullable net.minecraft.server.level.ServerPlayer player, int slot,
            String skillId) {
        if (player == null) {
            return SkillSelectResult.NO_DECK;
        }
        if (!SkillSelectionRules.canEdit(record.state())) {
            return SkillSelectResult.NOT_IDLE;
        }
        Deck deck = record.deck(player.getUUID());
        if (deck == null) {
            return SkillSelectResult.NO_DECK;
        }
        if (slot < 0 || slot >= deck.slotCount() || deck.defIdAt(slot).isEmpty()) {
            return SkillSelectResult.EMPTY_SLOT;
        }
        String normalized = skillId == null ? "" : skillId.trim();
        if (!normalized.isEmpty()) {
            if (SkillRegistry.skill(normalized).isEmpty()) {
                return SkillSelectResult.UNKNOWN_SKILL;
            }
            if (!Definitions.skillsFor(deck.defIdAt(slot)).contains(normalized)) {
                return SkillSelectResult.SKILL_NOT_ALLOWED;
            }
        }
        deck.setSkillId(slot, normalized);
        registry.markDirty();
        registry.flush();
        return SkillSelectResult.SUCCESS;
    }

    /** 本次 start 会校验的参与者技能选择问题（命令层用于具体回显）。 */
    public List<SkillSelectionRules.Issue> skillSelectionIssues() {
        // /ap skill 只能从执行者所在维度找到会话：不在战斗维度的玩家无法在命令里选择，
        // 不能让他们阻塞所有人的 start。RUNNING 后仍以 start 快照为准。
        return collectSkillSelectionIssues(presentPlayerIds());
    }

    private List<SkillSelectionRules.Issue> collectSkillSelectionIssues(Collection<UUID> participants) {
        List<SkillSelectionRules.Issue> issues =
                new ArrayList<>(SkillSelectionRules.validate(record.decks(), participants, Definitions::skillsFor));
        // Definitions 与 SkillRegistry 必须一致；不一致时不能靠“允许清单里有”就放行未知技能。
        for (UUID player : participants) {
            Deck deck = record.deck(player);
            if (deck == null) {
                continue;
            }
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                String selected = deck.skillIdAt(slot);
                if (!selected.isEmpty() && SkillRegistry.skill(selected).isEmpty()) {
                    issues.add(new SkillSelectionRules.Issue(player, slot, deck.defIdAt(slot), selected,
                            SkillSelectionRules.IssueKind.NOT_ALLOWED));
                }
            }
        }
        return List.copyOf(issues);
    }

    /**
     * 运行期读取本局快照。**不回退 Deck**：快照缺失说明当前没有有效的本局锁定
     * （未 start / reset 后），返回空；这样运行期不会静默读到后来改过的 Deck。
     */
    public String selectedSkillAt(UUID playerId, int slot) {
        List<String> snapshot = runSkillSelections.get(playerId);
        return snapshot != null && slot >= 0 && slot < snapshot.size() ? snapshot.get(slot) : "";
    }

    public String selectedSkillForEntity(UUID entityId) {
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            Deck deck = entry.getValue();
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                SlotState state = deck.slotState(slot);
                if (state.isOnField() && entityId.equals(state.entityId())) {
                    return selectedSkillAt(entry.getKey(), slot);
                }
            }
        }
        return "";
    }

    /** 正式技能入口：只允许本槽当前选中的技能；调试 castSkill 仍可显式绕过。 */
    public boolean castSelectedSkill(OperatorEntity operator) {
        if (record.state() != LevelState.RUNNING) {
            return false;
        }
        String selected = operator.selectedSkillId();
        if (selected.isEmpty() || !selected.equals(selectedSkillForEntity(operator.getUUID()))) {
            return false;
        }
        if (!Definitions.skillsFor(operator.getDefId()).contains(selected)) {
            return false;
        }
        SkillSpec spec = SkillRegistry.skill(selected).orElse(null);
        return spec != null && castSkill(operator, spec);
    }

    private void rebuildRunSkillSelections(Collection<UUID> participants) {
        runSkillSelections.clear();
        for (UUID player : participants) {
            Deck deck = record.deck(player);
            if (deck == null) {
                continue;
            }
            List<String> slots = new ArrayList<>(deck.slotCount());
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                slots.add(SkillSelectionRules.effectiveSkill(
                        deck.skillIdAt(slot), Definitions.skillsFor(deck.defIdAt(slot))));
            }
            runSkillSelections.put(player, List.copyOf(slots));
        }
    }

    public List<LevelSkillState> skillStates() {
        return record.skillStates();
    }

    @Nullable
    public LevelSkillState skillState(UUID entityId) {
        return record.skillState(entityId);
    }

    /** 调试命令入口：施放技能并落盘。 */
    public boolean castSkill(OperatorEntity operator, SkillSpec spec) {
        if (record.state() != LevelState.RUNNING) {
            return false;
        }
        if (!skillRuntime.cast(record, operator, spec, record.levelTicks())) {
            return false;
        }
        registry.markDirty();
        registry.flush();
        return true;
    }

    /** 干员死亡/撤退/命令清除：删除持久状态并移除 modifier。 */
    public boolean clearSkill(OperatorEntity operator) {
        if (!skillRuntime.clear(record, operator)) {
            return false;
        }
        registry.markDirty();
        registry.flush();
        return true;
    }

    /** 只有 UUID 的清理：区块未加载时的撤退/对账。 */
    public boolean clearSkillState(UUID entityId) {
        if (!skillRuntime.clear(record, entityId, loadedOperators)) {
            return false;
        }
        registry.markDirty();
        registry.flush();
        return true;
    }

    /** 本局生效的蓝门位置：优先用起局快照，避免中途改配置让"到门判定"与敌人的航点分裂。 */
    @Nullable
    public BlockPos gatePos() {
        BlockPos snapshot = record.runGate();
        return snapshot != null ? snapshot : record.definition().gatePos();
    }

    public void markDirty() {
        registry.markDirty();
    }

    // ---------------------------------------------------------------- 结构任务（清理）

    /** {@link #beginClear} 的结果：命令层据此给出不同的回显。 */
    public enum ClearStart {
        /** 任务已入队，本 tick 起开始推进。 */
        STARTED,
        /** 已有一个结构任务在跑（同一时刻只允许一个）。 */
        BUSY,
        /** 没有可清理的范围：既没传盒子，记录里也没有 {@code buildBox}。 */
        NO_BOX
    }

    /** {@link #beginFill} 的结果：命令层据此给出不同的回显。 */
    public enum BuildStart {
        /** 任务已入队，本 tick 起先清后填。 */
        STARTED,
        /** 已有一个结构任务在跑（同一时刻只允许一个）。 */
        BUSY,
        /**
         * 记录里的旧盒子与新盒子**不相接**：并集会清空两者之间的一切，故整个拒绝（记录一格没改、世界一格没动）。
         * 这不是"忙"，重试无用 —— 命令层必须回显「先 clear 旧区域」。
         */
        DISJOINT
    }

    /** 正在跑的结构任务；没有则 {@code null}。 */
    @Nullable
    public StructureTask structureTask() {
        return structureTask;
    }

    /**
     * "这一关现在不能改世界 / 不能改格子"的总闸：**结构任务在跑，或记录里挂着"在途"标记**，
     * 或格子仍停在 CLEANING。
     *
     * <p><b>为什么必须认 {@code structureDirty}</b>：{@code structureTask} 只在内存里，而 IDLE 下
     * 被打断的 clear/build 的格子状态是 <b>RESERVED</b>（不是 CLEANING）—— 旧判据对它们完全失明：
     * 跑到一半停服 → 世界半清/半填 → 重启后没有任务、门禁为 false、`/ap start` 照常放行，
     * 新一局就继承了一份半成品地形。标记落盘之后，"有活没干完"这件事跨重启仍然可见。
     *
     * <p>CLEANING 这一条留着当皮带与背带：它是分配器里的活状态，只要格子还在 CLEANING，
     * `/ap start` / `/ap reset` 就会被 {@code LevelCellSync} 拒绝迁移（它拒绝 CLEANING →
     * RESERVED/ACTIVE），放行只会让记录与分配器分叉。
     */
    public boolean isBlockedByCleanup() {
        return structureTask != null || record.structureDirty()
                || registry.allocatedCellState(record) == CellState.CLEANING;
    }

    /**
     * 入队一次清理。
     *
     * <p><b>顺序即安全</b>：包围盒先写进记录并**立刻落盘**（{@code registry.flush()}），然后才构造任务；
     * 任务的第一个 tick 才动方块。这条铁律见 {@code LevelRecord#buildBox} 的注释。
     *
     * @param requested 显式传入的盒子；{@code null} = 用记录里已持久化的 {@code buildBox}
     */
    public ClearStart beginClear(@Nullable BuildBox requested) {
        if (structureTask != null) {
            return ClearStart.BUSY;
        }
        BuildBox box = requested != null ? requested : record.buildBox();
        if (box == null) {
            return ClearStart.NO_BOX;
        }
        if (!StructureJob.canStart(null, StructureJob.Mode.CLEAR)) {
            // 防御：canStart 的规则只有一处（运行时上面已判过"没有任务在跑"，这里只是不让规则分叉）
            return ClearStart.BUSY;
        }
        boolean boxChanged = !box.equals(record.buildBox());
        // **一笔记两样，先落盘再动方块**：清哪里（buildBox）+ 有活没干完（structureDirty）。
        // 只记前者是不够的 —— 清完之后两样都还在，重启就分不清"没清"与"清完了"。
        record.beginStructureTask(box);
        registry.flush();
        if (boxChanged) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 记下清理包围盒 {}（已落盘，之后才会动方块）", record.name(), box);
        }
        // 上一次填充留下的待写布局必须在这里丢掉：它属于上一个任务，漏进这一轮收尾就会把
        // "已经清空"的关卡又写回一份旧坐标（FILL 成功那一刻自己会把它置空，这里只是兜住异常路径）
        pendingLayout = null;
        structureTask = new StructureTask(level, box, Config.structureSectionsPerTick);
        AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 开始清理 {}：{} 段，每 tick {} 段",
                record.name(), box, structureTask.job().totalSections(), structureTask.job().writeCursor().perTick());
        return ClearStart.STARTED;
    }

    /**
     * 入队一次填充（FILL = **先清后填**）。
     *
     * <p><b>顺序即安全（与 {@link #beginClear} 同一条铁律）</b>：包围盒先写进记录并立刻
     * {@code registry.flush()} 落盘，然后才构造任务；任务的第一个 tick 才动方块。
     * 崩在两者之间，重启后唯一依据仍是记录里那个盒子。
     *
     * <p><b>并集只在相接/相交时允许（不允许跨距离并集）</b>：旧盒子与新盒子必须过
     * {@link BuildBox#touchesOrOverlaps}，否则整个拒绝（{@link BuildStart#DISJOINT}）、记录一格不改、
     * 世界一格不动，命令层回显「先 {@code /ap level clear} 清掉旧区域」。理由是两个盒子隔着距离时，
     * 外接并集框住的是"两者之间的空白"，清理会一路铲平中间的一切；而**不自动先清再建**同样有意为之 ——
     * 一条命令里串两次不可逆改动，人就看不到中间状态了。
     *
     * <p>**两个范围，别混**：
     * <ul>
     *   <li><b>清理</b> = 「记录里的旧盒子 ∪ 新盒子」（{@link BuildBox#union}，仅在上面那条相接判定之后）。换成更小的结构时，
     *       上一版伸到新盒子之外的残骸**也要清掉** —— {@code build} 的语义就是"把这一关重建出来"，
     *       留下上一版的多余方块正是它要解决的问题本身。**这个并集先落盘再动方块**：崩溃恢复时
     *       要能清到全部，只记新盒子就清不到旧残骸了。</li>
     *   <li><b>填充 / 填充校验</b> = **只按新盒子**（尺寸只来自结构文件，{@code loaded.source()}；
     *       {@code level.json} 的元数据不作数，见 {@link FillSource#boxAt}）。origin 由调用方按
     *       {@link StructureJob#resolveOrigin} 决定（显式坐标 > 记录里的 {@code buildBox}）。</li>
     * </ul>
     *
     * <p>成功后由 {@link #tickStructureTask()} 把记录**收窄回新盒子**（{@link StructureJob#boxAfterFinish}）；
     * 失败则**保持并集**，这样重跑 clear 仍能清到旧残骸。
     *
     * <p><b>布局（spawn / gate / path / deployRegion）只在这里收下、不在任何地方提前写</b>：
     * {@code layout} 的参数形态是"相对文件里的原点"，这里先按本次 {@code origin} 换好锚点
     * （{@link LevelLayout#rebasedOn}）存进 {@link #pendingLayout}，等 FILL 逐格校验通过、任务真成功的那一刻
     * 才整份替换进记录（{@link #tickStructureTask()}）。填到一半崩服时记录仍与上一次成功状态一致。
     *
     * @param loaded 已经读好的结构（尺寸 / 方块表），它的盒子同时是填充与校验范围
     * @param origin 本次构建的原点（绝对坐标），既是盒子最小角，也是布局偏移的锚点
     * @param layout 关卡文件里的布局（偏移形态）；命令层不必自己换锚点
     */
    public BuildStart beginFill(LevelStructures.Loaded loaded, BlockPos origin, LevelLayout layout) {
        if (structureTask != null) {
            return BuildStart.BUSY;
        }
        BuildBox box = loaded.boxAt(origin);
        BuildBox recorded = record.buildBox();
        // 并集只在相接/相交时才等于"两个区域"；隔着一片空白时它等于"把中间一起铲平"。
        // 因此不相接就**整个拒绝**：不取并集、不改记录、不动方块，也不顺手先清旧区
        //（一条命令里串两次不可逆改动，人就看不到中间状态了）。
        if (recorded != null && !BuildBox.touchesOrOverlaps(recorded, box)) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 拒绝填充：记录里的旧盒子 {} 与新盒子 {} 不相接（并集会清空两者之间的一切），"
                            + "要求先 /ap level clear {} 清掉旧区域",
                    record.name(), recorded, box, record.name());
            return BuildStart.DISJOINT;
        }
        // 清理范围取并集；box（新盒子）不会被丢弃 —— 它同时是填充/校验的范围
        BuildBox clearBox = BuildBox.union(recorded, box);
        boolean boxChanged = !clearBox.equals(recorded);
        // 与 beginClear 同一条铁律、同一笔落盘：包围盒 + 在途标记，先盘后方块
        record.beginStructureTask(clearBox);
        registry.flush();
        if (boxChanged) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 记下清理包围盒 {}（旧盒子 ∪ 新盒子 {}，已落盘，之后才会动方块）",
                    record.name(), clearBox, box);
        }
        // 布局暂存**在盒子落盘之后、任务开始之前**：这里只是内存里的待写值，记录要等任务成功才改
        pendingLayout = layout.rebasedOn(origin);
        structureTask = new StructureTask(level, clearBox, box, Config.structureSectionsPerTick, loaded);
        AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 开始填充 {}：结构 {} 共 {} 格非空气，{} 段，每 tick {} 段",
                record.name(), box, loaded.source(), structureTask.job().totalSections(),
                structureTask.job().writeCursor().perTick());
        return BuildStart.STARTED;
    }

    /**
     * 结束态（VICTORY / DEFEAT）自动入队清理：**一结束就清，不做惰性等待**。
     *
     * <p>没有 {@code buildBox} 时**不猜**：无法确定要清哪个盒子，直接把格子强制释放并留 WARN。
     * 这条异常路径必须存在 —— 否则一个"结束于本功能上线之前"的关卡会永远卡在 CLEANING，
     * 既清不了也放不了。
     *
     * <p>**打完一局后落到这条分支是正常的**：清理成功之后 {@code buildBox} 被清空（{@code StructureJob#boxAfterFinish}），
     * 一片空地确实没有可清理的范围，强制释放 + 一条 WARN 就是正确收尾（WARN 里的"可能还有残骸"是保守说法）。
     */
    private void ensureCleanupScheduled(String reason) {
        if (structureTask != null) {
            return;
        }
        // 这里**不再**判 cellState() == CLEANING：IDLE 下被打断的 clear/build 其格子是 RESERVED，
        // 拿 CLEANING 当判据会让它们永远进不了恢复队列（审查 P2-C）。"要不要清"由调用方决定 ——
        // 结束态由状态迁移触发、崩溃恢复由 structureDirty 触发。
        BuildBox box = record.buildBox();
        if (box == null) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 需要清理（{}）但没有 buildBox：无法确定要清哪个盒子，跳过清理并强制释放格子",
                    record.name(), reason);
            registry.forceReleaseCell(record, "没有 buildBox，无法确定清理范围（" + reason + "）");
            // 标记必须跟着一起清：没有盒子就没有可恢复的任务，留着它只会让这一关永远卡在
            // "有活没干完"（/ap start 与 /ap reset 全被拒，而 /ap level clear 也因为没盒子返回 NO_BOX）。
            // 这一笔是保守的反面（放行），所以上面那条 WARN 必须说清"世界里可能还有残骸"。
            record.finishStructureTask(null);
            registry.markDirty();
            return;
        }
        if (beginClear(box) != ClearStart.STARTED) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 关卡 {} 需要清理（{}）但无法入队（{}）", record.name(), reason, box);
        }
    }

    /**
     * 结构任务成功后把记录里的 {@code buildBox} 落成规则要求的样子 —— **规则本身只在
     * {@link StructureJob#boxAfterFinish}（纯函数）**，这里只负责写入内存，落盘由调用点统一做：
     * <ul>
     *   <li><b>CLEAR 成功 → {@code null}</b>：**已清空的盒子不构成占用**。整盒已指纹校验通过、清成空气，
     *       再留着它就是拿一片空地挡新原点 —— {@code /ap level build} 的「不相接」闸会因此永远拒绝，
     *       而它给的提示"先 {@code /ap level clear}"用的正是这条命令，clear 完盒子还在，提示就永远是假话，
     *       关卡于是永远搬不到不相邻的原点；</li>
     *   <li><b>FILL 成功 → 收窄成 {@code fillBox}</b>：并集里"旧的那半"已经清成空气，继续跟踪只会让盒子
     *       随每次换位置无界增长（(0,0) 建一次、再去 (200,200) 建一次，并集覆盖整片，下次清理会去清
     *       一大片根本不属于这一关的地方）；而新盒子里确实还摆着结构，所以要跟踪。</li>
     * </ul>
     *
     * <p>**失败时本方法根本不会被调用**（调用点在 {@code if (task.succeeded())} 里面）：失败时旧区域还没
     * 清干净，收窄 / 清空都会把它永久移出记录范围，之后重跑 {@code clear} 再也清不到 —— 那正是这套门禁
     * 要防的"残骸没人认领"。
     *
     * @return 记录里的盒子是否真的变了（FILL 原地重建时不变；只为日志）
     */
    private boolean settleBuildBox(StructureTask task) {
        BuildBox current = record.buildBox();
        BuildBox next = StructureJob.boxAfterFinish(task.job().mode(), current, task.job().fillBox(),
                task.succeeded());
        boolean changed = !(next == null ? current == null : next.equals(current));
        // 成功收尾：盒子 + 在途标记同处写入（与 completeCleaning 同一笔 flush）
        record.finishStructureTask(next);
        return changed;
    }

    /**
     * 把待写布局落进记录 —— **FILL 成功那一刻整份替换，CLEAR 成功那一刻清掉盒内的点**。
     *
     * <p><b>为什么 CLEAR 成功要动布局</b>：盒子已按指纹校验清成空气，落在<b>盒内</b>的 spawn / gate / path /
     * deployRegion 就不再指向任何东西；留着它们只会让 {@code DeployService} 的区域判定继续认那些格子
     * （"build 完一格都放不下"的同一个病根）。这条原来是标记方块 {@code onRemove} 顺手做的副作用，
     * 副作用已随标记方块一起删除，现在由这里显式做。
     *
     * <p><b>但只清盒内</b>（{@link LevelDefinition#clearLayoutInside}）：清理只保证<b>这个盒子</b>是空气，
     * 盒外的方块与盒外的配置点都还在世界里——而配置点本来就可以有意摆在盒外
     * （{@code /ap level capture} 的告警就是这么说的）。整份清空会删掉玩家没动过的配置。
     *
     * <p><b>为什么 FILL 失败就整笔不做</b>：填到一半崩服时记录必须仍与上一次成功状态一致——
     * 新坐标配旧世界，谁也说不清哪一份才是对的。所以本方法只在 {@code task.succeeded()} 之后调用。
     *
     * @param clearBox 本次任务的清理范围（{@code StructureJob#clearBox()}）：CLEAR 只清这个盒子内的点
     * @return 是否写成功；{@code false} = 可部署区超上限或坐标换算溢出（理应更早被拒，走到这里说明有 bug）
     */
    private boolean writeLayout(boolean fill, BuildBox clearBox) {
        if (!fill) {
            record.definition().clearLayoutInside(clearBox);
            pendingLayout = null;
            AnnihilationProtocolMod.LOGGER.info(
                    "[AP] 关卡 {} 清理成功：盒 {} 内的配置点已清除（盒外的配置点保留）",
                    record.name(), clearBox);
            return true;
        }
        LevelLayout layout = pendingLayout;
        // 先摘下来再写：无论成败都不能让这一份漏进下一次收尾
        pendingLayout = null;
        // 没有待写布局（不是经 beginFill 入队的填充任务）：世界已按新原点重建，记录里却还是旧坐标 ——
        // 收成"成功"就是回显成功、结果不对。判失败，让这条路径浮出来（格子不释放，重跑 build 即可）。
        if (layout == null) {
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡 {} 填充成功但没有待写布局（不是经 beginFill 入队的填充任务？）："
                            + "记录里的坐标与世界已不一致，整笔判失败，请重新 /ap level build {}",
                    record.name(), record.name());
            return false;
        }
        try {
            if (record.definition().replaceLayout(layout)) {
                AnnihilationProtocolMod.LOGGER.info(
                        "[AP] 关卡 {} 填充成功：布局已按原点 {} 重建（路径点 {} 个，可部署区 {} 格）",
                        record.name(), layout.origin(), layout.path().size(), layout.region().size());
                return true;
            }
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡 {} 填充成功但布局写不进记录：可部署区超过上限 {} 格"
                            + "（本该在 decode 阶段就被拒，走到这里说明有 bug）；整笔判失败，记录一格不改",
                    record.name(), LevelDefinition.MAX_REGION_TILES);
        } catch (IllegalArgumentException overflow) {
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡 {} 填充成功但布局写不进记录：原点 {} 与偏移相加溢出（{}）；整笔判失败，记录一格不改",
                    record.name(), layout.origin(), overflow.getMessage());
        }
        return false;
    }

    /**
     * 清理是**异步**的：命令的回执在入队那一刻就发完了，完成/失败只能靠广播告诉在场玩家
     * （否则玩家只看到"开始清理"，再也不会知道它到底成功了没有）。
     */
    private void broadcast(Component message) {
        level.getServer().getPlayerList().broadcastSystemMessage(message, false);
    }

    /**
     * 崩溃恢复：会话建立时**只要记录里挂着"结构任务在途"标记就重新入队清理**。
     *
     * <p>为什么要恢复而不是放任：清理/填充是分帧的，世界可能停在任何中间状态。
     * 判据是持久化的 {@link LevelRecord#structureDirty()}，**不是** {@code cellState() == CLEANING}：
     * <ul>
     *   <li>光看 CLEANING 会把"已经清完的关卡"每次都当成"还没清"——结束态的格子恒为 CLEANING
     *       （它是从记录状态重建出来的，成功清理也不会让它变成别的），于是每次重启都重清整盒
     *       （期间 /ap reset 与 /ap start 全被拒），更糟的是把 {@code /ap level build} 在结束态上的
     *       修复成果清成空气；</li>
     *   <li>光看 CLEANING 还会漏掉 IDLE 下被打断的 clear/build——那时格子是 RESERVED，永远看不到。</li>
     * </ul>
     * 没有 {@code buildBox} 时仍然只能强制释放（{@link #ensureCleanupScheduled} 里的那条分支）——
     * 但 "dirty 且无盒子" **不是**本项目的正常落盘状态：入队时盒子与标记同一笔写、成功时盒子收尾
     * （CLEAR 清空）与标记清零也同一笔写（见 {@link #tickStructureTask()}），所以中间态不存在；
     * 那条分支只给手改存档 / 外部写入的烂档兜底。
     * 这条规则可 grep：{@code recoverPendingCleanup}。
     */
    private void recoverPendingCleanup() {
        if (!record.structureDirty()) {
            return;
        }
        AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 有在途的结构任务（状态 {}）：重建清理任务", record.name(), record.state());
        ensureCleanupScheduled("会话建立时的崩溃恢复");
    }

    /**
     * 会话建立时收掉"清理早就做完、格子却仍停在 CLEANING"的**僵尸占格**。
     *
     * <p>为什么会有这种格子：{@link LevelRegistry#normalizeForNewSession} 在会话建立时按记录状态重新同步
     * 格占用（{@code LevelCellSync} 用 {@code CellState.forLevelState} 推导目标状态），而结束态
     * （VICTORY / DEFEAT）推导出的永远是 CLEANING —— 于是**上一次已经清完、格子也已释放**的关卡在重启后
     * 又占回一个 CLEANING 格子。{@link #isBlockedByCleanup()} 认 CLEANING，/ap start 与 /ap reset
     * 因此双双被拒：光在释放时清掉格键（{@code LevelRegistry#completeCleaning} 那一笔）挡不住这个二次占格。
     *
     * <p>判据**只有一处**：{@link LevelCellSync#isStaleCleaning}（{@code !structureDirty && CLEANING}）。
     * {@code structureDirty} 是"结构任务已完成"的**唯一持久化表示**（入队置 true、成功置 false、
     * 失败保持 true），所以**它为 true 时一律不动**：那说明活没干完、世界可能还有残骸，必须交给
     * {@link #recoverPendingCleanup()} 的清理任务。这条因此不是"结束态 + 没盒子就放行"：
     * 盒子丢了但清理没做完时标记仍为 true，照样拦着。
     *
     * <p>释放走带原因的重载：这里**没有跑过指纹校验**，日志不能说"指纹校验通过"。
     */
    private void releaseStaleCleaningCell() {
        if (!LevelCellSync.isStaleCleaning(record.structureDirty(), registry.allocatedCellState(record))) {
            return;
        }
        AnnihilationProtocolMod.LOGGER.info(
                "[AP] 关卡 {} 的清理早已完成（structureDirty=false），格子 {} 却仍停在 CLEANING：会话建立时释放",
                record.name(), record.cell());
        if (!registry.completeCleaning(record, "清理早已完成（structureDirty=false），释放僵尸 CLEANING 占格")) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 释放僵尸 CLEANING 格子失败：/ap start 与 /ap reset 仍会被拒绝", record.name());
        }
    }

    /**
     * 每 tick 推进结构任务。
     *
     * <p><b>必须在 {@link LevelState#advancesClock()} 之外调用</b>：清理要能在 IDLE / VICTORY / DEFEAT
     * 下跑。放进 RUNNING 分支就等于"关掉的关卡永远清不干净"。
     *
     * <p>指纹校验通过才 {@code registry.completeCleaning}（它是唯一的生产释放出口）**并清掉
     * {@code structureDirty}**；不通过就到此为止，格子不释放、标记保持 true、打 ERROR
     * —— "没清干净就释放"是这一整套门禁要防的事。
     *
     * <p>成功分支同时收尾记录里的世界面 {@code buildBox}（规则见 {@link StructureJob#boxAfterFinish}）：
     * **CLEAR → 清空**（已清空的盒子不构成占用，关卡因此可以 build 到任意新原点）、**FILL → 收窄成新盒子**。
     * 三样东西（格子 / 盒子 / 在途标记）在**同一次 {@code flush()}** 里落盘，磁盘上不留半截状态。
     */
    private void tickStructureTask() {
        StructureTask task = structureTask;
        if (task == null || !task.tick()) {
            return;
        }
        structureTask = null;
        // FILL 成功后同样走 completeCleaning：填完的世界是**与结构文件逐格一致**的确定状态，
        // 没有任何理由再把格子钉在 CLEANING（这正是"清不干净的关卡用 build 修一次"的收尾）。
        boolean fill = task.job().mode() == StructureJob.Mode.FILL;
        // 布局先写：FILL 成功 → 整份替换（pendingLayout）；CLEAR 成功 → 只清盒内的点。
        // 写不进去（可部署区超上限 / 坐标换算溢出）同样按失败收尾 —— 世界半完成、记录一格不改；
        // **绝不能出现"格子放了、标记清了，配置却还是旧的"这种半截收尾**。
        boolean layoutFailed = task.succeeded() && !writeLayout(fill, task.job().clearBox());
        if (task.succeeded() && !layoutFailed) {
            // 成功时要落盘三样，而且**一笔写完、一笔落盘**：
            //   ① 格子释放（completeCleaning 是唯一的生产释放出口）；
            //   ② buildBox：规则唯一出处是 StructureJob#boxAfterFinish（纯函数）——
            //      **CLEAR → null（已清空的盒子不构成占用，关卡因此可以 build 到任意新原点）/ FILL → 收窄成 fillBox**；
            //   ③ structureDirty = false：**"结构任务已完成"的唯一持久化表示**（recoverPendingCleanup 只认它）。
            // 为什么合成一次 flush：磁盘上因此不存在"标记已清 / 盒子还在"或"标记还在 / 盒子已无"的中间态。
            // 后者尤其不能由我们自己制造 —— ensureCleanupScheduled 见到"dirty 但没有盒子"就只能
            // forceReleaseCell + WARN 放行（世界里可能还有残骸），那是给手改存档留的救场路径，不是正常收尾。
            // 崩在这一笔之前 = 磁盘上还是入队那一笔（旧盒子 + dirty=true）。重启后的恢复入队的是**清理**任务
            // （recoverPendingCleanup → beginClear），**不会自动重跑填充**：世界仍停在半完成状态，要重新 build；
            // 崩在这一笔之后 = 三样同时生效，没有半截状态。
            boolean released = registry.completeCleaning(record);
            boolean boxChanged = settleBuildBox(task);
            registry.flush();
            AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {}{}完成（{}）：格子{}", record.name(),
                    fill ? "填充" : "清理", task.note() == null ? task.job().clearBox().toString() : task.note(),
                    released ? "已释放" : "未处于 CLEANING，无需释放");
            if (boxChanged) {
                if (fill) {
                    AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 填充成功，包围盒收窄为 {}（并集里的旧区域已清空，不再跟踪）",
                            record.name(), record.buildBox());
                } else {
                    AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 清理成功，记录里的 buildBox 已清空（区域已无占用，可 build 到任意新原点）",
                            record.name());
                }
            }
            broadcast(Component.translatable(fill
                    ? "msg.annihilation_protocol.level.build.completed"
                    : "msg.annihilation_protocol.level.clear.completed", record.name()));
        } else {
            // 失败时**两样都不动**：structureDirty 保持 true、buildBox 原样（失败路径根本走不到
            // settleBuildBox）—— 世界仍是半完成状态，重启必须能照原样重试。
            // 待写布局作废：这一份属于这次没成功的任务，绝不能漏进下一次收尾
            //（成功路径由 writeLayout 自己摘掉；这里兜住"任务本身失败"的那条）
            pendingLayout = null;
            // 格子保持原状（成功路径才 completeCleaning）：结束态是 CLEANING，于是 /ap start 与 /ap reset
            // 双双被拒；IDLE 下被打断的任务则靠这个标记继续挡住开局。
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 关卡 {}{}失败，格子不释放、世界保持半完成状态，重启后只会重新入队清理（填充要重新 build）：{}",
                    record.name(), fill ? "填充" : "清理",
                    layoutFailed ? "布局写不进记录（原因见上一条 ERROR）" : task.failure());
            // 布局写入失败时逐格校验其实是过的：说清是哪一步没成，别拿 verify_failed 的措辞冒充
            Object failureReason = layoutFailed
                    ? Component.translatable("msg.annihilation_protocol.level.build.layout_rejected", record.name())
                    : (task.failure() == null ? "-" : task.failure());
            broadcast(Component.translatable(fill
                    ? "msg.annihilation_protocol.level.build.verify_failed"
                    : "msg.annihilation_protocol.level.clear.verify_failed",
                    record.name(), failureReason));
        }
    }

    /**
     * 该玩家当前的 DP 余额：**一律以 {@code player.getUUID()} 为键现查**，会话里不缓存"谁的池子"
     * （方案 §10 风险 3：多人下缓存池归属会让别人的扣费算到自己头上）。共享模式下所有人同值。
     *
     * <p>解析口径（含"缺省 0、负值钳 0"）全部在 {@link DpRules#balanceFor} 一处，
     * 其中 {@code dpPerPlayerMode} 与它的 {@code perPlayer} 参数**同极性**，不要取反。只读：不建表、不标脏。
     */
    public double dpBalanceOf(UUID player) {
        return DpRules.balanceFor(record.dpPerPlayerMode(), record.dpShared(), record.dpPerPlayerView(), player);
    }

    /**
     * 独立模式的"开局/加入时给一次应得 DP"：**只在余额表里没有这个人时**才写，
     * 已有条目不覆盖——因此本方法是**幂等**的，可以每次加入、每次部署前放心调。
     *
     * <p><b>为什么是"表里没有才写"</b>：与 {@link DpRules#balanceFor} 把"查不到"解析成 **0** 是同一条口径
     * ——**缺省值不等于应得值**。应得值（初始值 + 速率 × 本局已过 tick，封顶）只在"这个人首次进入本局"
     * 那一刻算一次（{@link DpRules#joinAllowance}），之后余额一律由 {@link #spendDp} /
     * {@link #refundDp} / {@link #tickDp} 维护。若每次加入都重算，花光钱的玩家重进一次就白白回满。
     *
     * <p>调用点三处：{@link #start()}（开局给参与者，此时 {@code dpAccruedTicks} 刚归零 ⇒ 补额 = 初始值）、
     * {@code SessionEvents} 的登录/换维度（**中途加入补额**的落点）、{@link DeployService#deploy}（兜底）。
     *
     * <p>共享模式什么都不做：那个池子在 {@link #resetDp()} 里已经置成 {@code Config.dpInitial}。
     *
     * <p><b>写完必须即时推一次 DP</b>，不能等 20 tick 节流窗口：那个窗口只在 RUNNING 推进（见
     * {@link #tick()}），而写余额的时机恰好常落在窗口不跑的时候——{@link #start()} 刚写完初始值还没进
     * RUNNING；中途加入更是典型（管理员暂停着等人，玩家这时才进来），PAUSED 下不推就永远停在"未同步"。
     */
    public void ensureDpFor(UUID player) {
        if (player == null || !isPermitted(player)) {
            // 非参与者（旁观者 / 中途加入但不在名单里）不发 DP；空名单是控制台/无队伍模式，照发。
            return;
        }
        if (!record.dpPerPlayerMode() || record.dpPerPlayer().containsKey(player)) {
            return;
        }
        record.writeDpBalance(player, DpRules.joinAllowance(Config.dpInitial, Config.dpRegenPerTick,
                record.dpAccruedTicks(), Config.dpCap));
        registry.markDirty();
        // 入参是 UUID 不是 ServerPlayer：离线跳过由私有的推送方法自己负责，不为这一行另开
        pushDpTo(player);
    }

    /**
     * 扣 DP（部署用）：**先判够不够，不够就一个字都不改**——费用非法（负 / NaN）也在这里被挡掉，
     * 不会走到 {@link DpRules#spend} 的减法。
     *
     * @return true = 已扣并标脏；false = 余额不足（调用方转成 {@code DeployResult.INSUFFICIENT_DP}）
     */
    public boolean spendDp(UUID player, double amount) {
        double balance = dpBalanceOf(player);
        if (!DpRules.canAfford(balance, amount)) {
            return false;
        }
        writeDp(player, DpRules.spend(balance, amount));
        // 结构性变化：余额当场变了就当场推一次，不等 20 tick 节流（花完钱的那一刻 UI 就该跟着变）
        pushDpTo(player);
        return true;
    }

    /** 返还 DP（撤退用）：比例与封顶取自 {@code Config}，算式在 {@link DpRules#refund}。 */
    public void refundDp(UUID player, double amount) {
        writeDp(player, DpRules.refund(dpBalanceOf(player), amount, Config.dpRefundRatio, Config.dpCap));
        // 撤退是玩家的一次性操作，回执与余额都该立刻到（节流补推只兜 RUNNING 期间的逐步回复）
        pushDpTo(player);
    }

    /**
     * 把**已经算好**的余额写回当前模式的真值位置：共享写 {@code dpShared}，独立写表中该玩家。
     *
     * <p>{@link #spendDp} / {@link #refundDp} 必须走这里，别在外部直接摸 {@code LevelRecord} 的 DP setter
     * ——那样一定会漏掉 {@code markDirty}。{@link #tickDp} 与 {@link #resetDp} 是刻意的例外：
     * 前者逐 tick 回复**不能**标脏（等于每 tick 落盘），后者的目标值直接来自 {@code Config} 而不是"算出来的余额"。
     */
    private void writeDp(UUID player, double balance) {
        record.writeDpBalance(player, balance);
        registry.markDirty();
    }

    /**
     * DP 自然回复：**只在 {@link LevelState#advancesClock()}（RUNNING）时由 {@link #tick()} 调用**，
     * 与 {@link #tickSlotCooldowns()} / {@code levelTicks} 同口径——暂停、关服都不许回 DP。
     *
     * <p>独立模式对**表里每一个玩家**各回复一次（不是只回当前玩家）：余额表是关卡级状态，
     * 只回一个人会让没在线/没操作的其他人随时间掉队。遍历与写回由
     * {@link LevelRecord#accrueDp(double, double)} 内部完成（{@code entry.setValue} 非结构性修改，不会撞
     * {@code ConcurrentModificationException}）。
     *
     * <p>刻意**不标脏**：与 {@code levelTicks} 同一个理由——逐 tick 标脏等于每 tick 落盘一次，
     * 而余额会被 start/reset/扣费/撤退这些真正的结构变化一并带进存档。代价是"两次结构变化之间
     * 硬崩/被强杀"时，这段时间自然回复的 DP 会丢；正常停服不会丢（{@code SessionManager.pauseAllRunning}
     * 会标脏，随后存档）。这是与 levelTicks 一致的取舍。
     */
    private void tickDp() {
        record.accrueDp(Config.dpRegenPerTick, Config.dpCap);
    }

    /**
     * DP 重置：重置语义**四条全写在这里**——三处调用点 + 一条禁止规则，别在别处再拼一份
     * （拼一份就会漏掉某条路径）。
     *
     * <ol>
     *   <li>{@link #start()} —— 新一局从 {@code Config.dpInitial} 起算；</li>
     *   <li>{@link #reset()} —— 手动重置，与开局同口径；</li>
     *   <li>{@link #onLoaded()} 里"降级到非活跃状态"的那条分支（含 {@code RUNNING -> IDLE}）——
     *       本次运行已作废，DP 一并作废，理由与"槽位状态作废"相同：回来的是残留实体，不是延续的一局；</li>
     *   <li>**PAUSED 一律不重置**：暂停只是停机，恢复后要接着花同一笔钱。暂停时
     *       {@link LevelState#advancesClock()} 为假，{@link #tickDp()} 自然不跑；而 {@code onLoaded()}
     *       的 PAUSED 分支本来就不走这里——改这段代码时别顺手把它加进去。</li>
     * </ol>
     *
     * <p>独立模式清的是**整张余额表**而不是逐个写成 0：{@link DpRules#balanceFor} 把"查不到"解析成 0，
     * 但"没写过"与"余额为 0"在后续的中途加入补额（{@link DpRules#joinAllowance}）里语义不同，
     * 逐个写 0 会让回归的玩家永远拿不到补额。
     */
    public void resetDp() {
        record.resetDp(Config.dpInitial);
        registry.markDirty();
        // 归零是结构性变化且影响池子里的每个人（共享池人人同值，独立池整张被清），所以逐个推
        pushDpToAll();
    }

    /** 会话建立时（维度加载后首次访问）：接管属于本关卡的实体，其余按状态清理。 */
    public void onLoaded() {
        staleCleanupTicks = STALE_CLEANUP_TICKS;
        takeoverSweepCooldown = TAKEOVER_SWEEP_TICKS;
        postResetSweepTicks = 0;
        lostGraceTicks = LOST_GRACE_TICKS;
        trackedEnemies.clear();
        trackedOperators.clear();
        loadedEnemies.clear();
        loadedOperators.clear();
        spawnQueue.clear();
        lastSent = null;
        record.resetAlive();
        // 只有 PAUSED 是"唯一保留本局"的载入状态；其余状态（含 RUNNING→IDLE）清空技能状态。
        if (record.state() != LevelState.PAUSED) {
            record.clearSkillStates();
            skillRuntime.clearAll();
        } else {
            // PAUSED 恢复时，只保留仍由本局槽位/roster 拥有的技能状态；
            // 区块未加载本身不是删除理由。
            boolean pruned = false;
            for (LevelSkillState state : record.skillStates()) {
                if (!record.ownsEntity(state.entityId())) {
                    record.removeSkillState(state.entityId());
                    pruned = true;
                }
            }
            if (pruned) {
                registry.markDirty();
            }
        }
        if (record.state() == LevelState.PAUSED) {
            rebuildRunSkillSelections(record.participants());
        } else {
            runSkillSelections.clear();
        }
        if (record.state().isActive()) {
            // 立即扫一次（此时区块可能还没加载完；窗口内还会继续扫）
            takeOverEntities(false);
            int interval = intervalOrDefault();
            spawnQueue.plan(record.pending(), interval, interval);
            refreshLoadedEntities();
            // 载入时就对账一次：位置区块已经加载、实体却不在的 roster 成员要立刻结算，
            // 不要等 200 tick 窗口（PAUSED 会一直停在这里）。
            reconcileRoster();
            if (record.state() == LevelState.RUNNING) {
                BlockingSystem.pass(this);
            }
            // 槽位状态按原样保留（PAUSED 的接管后仍要认得出"这个槽位是谁在场"）：
            // 此刻区块还没加载完，现在核对会把"还没加载出来"误判成"已经离场"，
            // 所以核对推迟到接管窗口结束时（见 tick() 的 staleCleanupTicks == 0 分支）。
            AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 恢复接管：敌人 {}，干员 {}，待生成 {}，状态 {}",
                    record.name(), record.alive(), trackedOperators.size(), record.pending(), record.state());
            // PAUSED 的恢复会把 active 技能的 modifier 重新挂到已加载干员上（不推进时间）。
            skillRuntime.syncLoaded(record, loadedOperators);
        } else {
            // 降级到非活跃状态（RUNNING -> IDLE）或从未开局：这条路径本来就把残留实体全部丢弃，
            // 槽位状态随之作废，只保留卡组内容（B-5：与 reset 同口径，清的是槽位不是卡组）。
            clearAllSlotStates();
            record.clearRoster();
            discardOwnEntities();
            // 非活跃状态没有合法实体：接下来 20 tick 再扫几遍，兜住 reset 同一 tick 才加入世界的残留。
            postResetSweepTicks = POST_RESET_SWEEP_TICKS;
            // RUNNING -> IDLE 说明上一次运行已经作废，DP 与槽位同理一并归零（见 resetDp 的调用点清单）。
            // 注意 PAUSED 走的是上面 isActive() 的分支，压根到不了这里——暂停不重置 DP。
            resetDp();
        }
        // 崩溃恢复：记录里挂着"结构任务在途"标记的关卡必须重新入队清理。放在状态归一化**之后**：
        // 归一化会把 RUNNING 降级成 IDLE，而 IDLE 下被打断的 clear/build 同样要恢复（判据是标记，不是状态）。
        recoverPendingCleanup();
        // 收尾：把"清理早已完成、格子却仍停在 CLEANING"的僵尸占格释放掉（顺序必须在恢复入队之后：
        // dirty=true 的关卡属于 recoverPendingCleanup，不归这里管）。
        releaseStaleCleaningCell();
        flushSnapshot(true);
    }

    /**
     * 开始新一轮（有参形式）：清掉上一局残留的敌人与干员、槽位复位，并<b>预置</b>整局总数与生成队列。
     *
     * <p>这是"波次表为空"的关卡走的那条路（{@code /ap start <count> [interval]}），口径与波次系统
     * 之前<b>完全一致</b>：数量、间隔由参数决定，{@code remaining} 开局即等于 {@code count}。
     *
     * @see #startByWaves() 波次表非空时的无参形式（数量与节奏交给波次表）
     */
    public boolean start(int count, int interval) {
        return beginRun(count, Math.max(1, interval));
    }

    /**
     * 开始新一轮（无参形式，{@code /ap start}）：<b>数量与节奏全部由波次表决定</b>。
     *
     * <p>与 {@link #start(int, int)} 共用 {@link #beginRun}，唯一区别是预置数为 0——
     * 因为波次是动态触发的，开局根本算不出整局总数；{@code remaining} / {@code pending} 由
     * {@link #advanceWaves()} 在每一波触发时追加（与 {@link #queueSpawn} 同语义）。
     *
     * <p>正因如此，{@code remaining == 0} 不再等于"打完"：两波之间它本来就会归零。
     * 胜利判定因此追加了"所有波次都已触发"，见 {@link #checkVictory()}。
     */
    public boolean startByWaves() {
        return beginRun(0, Math.max(1, Config.spawnIntervalTicks));
    }

    /**
     * 两条开局路径的共同骨架。<b>有参形式的所有副作用顺序与波次系统之前逐条一致</b>，
     * 无参形式只是把预置数传 0：{@code plan(0, …)} 会清空生成队列、{@code remaining/pending}
     * 置 0，之后由波次触发追加。
     */
    private boolean beginRun(int count, int ticks) {
        // 方法级最后一道状态闸：PAUSED / RUNNING 不能从这里偷偷重开（命令层已有 checkStartable）。
        if (!record.state().canStart()) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 拒绝开局：状态 {} 不允许 start（需要 IDLE / VICTORY / DEFEAT）",
                    record.name(), record.state());
            return false;
        }
        // 清理没做完就开局 = 新一局继承上一关的残骸，而且格子会因 CLEANING 拒绝迁移而与记录分叉。
        // 命令层（checkStartable）已经拦了一次，这里是最后一道，防止将来多一条开着局路径就绕过去。
        if (isBlockedByCleanup()) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 拒绝开局：结构任务在跑、有结构任务在途（structureDirty），或格子仍处于 CLEANING",
                    record.name());
            return false;
        }
        List<SkillSelectionRules.Issue> selectionIssues = collectSkillSelectionIssues(presentPlayerIds());
        if (!selectionIssues.isEmpty()) {
            // 预检失败必须在任何状态/代际/实体变更之前返回；命令层负责逐条回显。
            for (SkillSelectionRules.Issue issue : selectionIssues) {
                AnnihilationProtocolMod.LOGGER.warn("[AP] 关卡 {} 拒绝开局：玩家 {} 槽位 {}（{}）技能选择 {}",
                        record.name(), issue.playerId(), issue.slot(), issue.defId(), issue.kind());
            }
            return false;
        }
        // 先换代、再清场、最后生成：即使清场只删到已加载的那部分，未加载的旧实体也已经失去所有权，
        // 它们之后随区块加载时会被 EntityJoinLevel 按代际拒掉。
        record.beginRunGeneration();
        postResetSweepTicks = 0;
        lostGraceTicks = 0;
        // D1：IDLE 已禁止部署，所以开局时场上的干员/敌人都是上一局的残骸，统一丢弃；
        // 槽位回 READY，避免旧 ON_FIELD 与"这一局谁在场"错位（设计 §5.4 / §6 startRun）。
        discardOwnEntities();
        BlockingSystem.releaseAll(this);
        skillRuntime.clearAll();
        trackedEnemies.clear();
        trackedOperators.clear();
        loadedEnemies.clear();
        loadedOperators.clear();
        clearAllSlotStates();
        spawnQueue.plan(count, ticks);
        autoPauseSuppressed = false;
        record.startRun(count, ticks, Config.gateMaxHp, onlinePlayerIds(), record.definition().gatePos());
        rebuildRunSkillSelections(record.participants());
        resetDp();
        // 独立模式：开局给每位参与者写一次应得 DP。此时 dpAccruedTicks 刚归零，
        // joinAllowance 恰好等于 dpInitial；共享模式 ensureDpFor 自己会跳过。
        for (UUID participant : record.participants()) {
            ensureDpFor(participant);
        }
        registry.applyState(record, LevelState.RUNNING);
        // 开局是新代际/新计数的落盘点：必须真正写盘后才能生成实体，崩在"已开局、未落盘"的窗口里
        // 会让磁盘上还是上一局，实体则带着新代际——重启后全部丢失。flush 只出现在这种一次性路径上。
        registry.flush();
        flushSnapshot(true);
        return true;
    }

    /** 追加一批临时生成的敌人（/ap spawn），并同步计入"尚未结算"的总数。 */
    public void queueSpawn(int count) {
        int amount = Math.max(1, count);
        spawnQueue.append(amount);
        record.queueEnemies(amount);
        registry.markDirty();
    }

    /**
     * 手动重置回 IDLE。
     *
     * <p><b>从结束态（VICTORY / DEFEAT）出发必须先清理完</b>：那时格子处于 CLEANING，
     * 清理任务的指纹校验就是"可以回到 RESERVED 了"的唯一凭据。这里返回 false 而不是硬来 ——
     * {@code LevelCellSync} 同样拒绝 CLEANING → RESERVED，硬来只会让记录和分配器分叉。
     *
     * @return false 表示被清理流程挡住（结构任务在跑、记录挂着"在途"标记，或格子仍是 CLEANING），
     *         调用方应提示"正在清理 / 请先 /ap level clear"
     */
    public boolean reset() {
        if (isBlockedByCleanup()) {
            AnnihilationProtocolMod.LOGGER.warn(
                    "[AP] 关卡 {} 拒绝重置：结构任务在跑、有结构任务在途（structureDirty），或格子仍处于 CLEANING"
                            + "（请等清理完成或先 /ap level clear）", record.name());
            return false;
        }
        BlockingSystem.releaseAll(this);
        // reset 也是一次"本局作废"：代际先推进，未加载区块里的旧实体从此失去所有权，
        // 之后随区块加载时会被 EntityJoinLevel 拒绝；已加载的那部分由 discardOwnEntities + 扫尾清掉。
        record.beginRunGeneration();
        runSkillSelections.clear();
        discardOwnEntities();
        skillRuntime.clearAll();
        postResetSweepTicks = POST_RESET_SWEEP_TICKS;
        trackedEnemies.clear();
        trackedOperators.clear();
        spawnQueue.clear();
        // 只清槽位状态、保留卡组内容（B-5）：下一局开局不能带着上一局的冷却
        clearAllSlotStates();
        autoPauseSuppressed = false;
        loadedEnemies.clear();
        loadedOperators.clear();
        registry.applyState(record, LevelState.IDLE);
        record.resetRun(Config.gateMaxHp);
        resetDp();
        // reset 是"本局作废"的落盘点：崩溃后不能又恢复出一个半条命的旧局。
        registry.flush();
        flushSnapshot(true);
        return true;
    }

    /** RUNNING -> PAUSED。返回 false 表示当前状态不允许暂停。 */
    public boolean pause(PauseCause cause) {
        if (record.state() != LevelState.RUNNING) {
            return false;
        }
        record.markPause(cause);
        registry.applyState(record, LevelState.PAUSED);
        applyPausedToEntities(true);
        // 暂停是 PAUSED 跨重启恢复的唯一落盘点：只 markDirty 的话，崩溃窗口里磁盘上可能还是 RUNNING，
        // 载入时按 RUNNING→IDLE 作废，整局就丢了。一次性路径，允许等 IO。
        registry.flush();
        flushSnapshot(true);
        return true;
    }

    /** 命令层的“手动恢复”：恢复后抑制 AUTO 暂停，直到下一次 start/reset。 */
    public boolean resumeManually() {
        if (!resume()) {
            return false;
        }
        autoPauseSuppressed = true;
        return true;
    }

    /** 把 AUTO 暂停升级为 MANUAL（op 用它救回“参与者不回来”的一局）。 */
    public boolean escalatePauseToManual() {
        if (record.state() != LevelState.PAUSED || record.pauseCause() == PauseCause.MANUAL) {
            return false;
        }
        record.markPause(PauseCause.MANUAL);
        registry.markDirty();
        flushSnapshot(true);
        return true;
    }

    public boolean isAutoPauseSuppressed() {
        return autoPauseSuppressed;
    }

    /**
     * 实体加入世界（区块加载 / 新生成都走这里）：**先判所有权，再重推暂停投影**。
     *
     * <p>P2 起所有权看三件事：{@code levelId} 是不是本关、{@code runGeneration} 是不是本局、
     * 以及 UUID 是否在允许清单里（敌人看 roster，干员看 roster ∪ ON_FIELD 槽位）。
     * 非活跃状态（IDLE / VICTORY / DEFEAT）没有"本局"，匹配 levelId 的实体一律丢弃；
     * 进行中 / 暂停中只接受同代且有主的实体——旧代 / 无主在加入瞬间就丢，不等到 100 tick 收敛扫描。
     * 这样即使区块晚加载几个月，上一局的残骸也不会被下一局收编。
     */
    public void onEntityJoined(Entity entity) {
        if (entity instanceof EnemyEntity enemy) {
            if (record.id().equals(enemy.levelId())) {
                acceptJoinedEntity(enemy, enemy.runGeneration(), "敌人", record.rosterContains(enemy.getUUID()));
            }
        } else if (entity instanceof OperatorEntity operator) {
            if (record.id().equals(operator.levelId())) {
                acceptJoinedEntity(operator, operator.runGeneration(), "干员", record.ownsEntity(operator.getUUID()));
            }
        }
    }

    /**
     * {@link #onEntityJoined} 的公共判定：非活跃 / 旧代 / **无主**一律丢弃，同代且有主才重推暂停投影。
     *
     * <p>P2 起"有主"是允许清单：敌人必须在 roster 里，干员必须在 roster 或某个 {@code ON_FIELD} 槽位里。
     * 光有 levelId + 代际已经不够——同一个代际里多出来的实体（重复生成 / 外部复制 / 崩溃残留）也必须被拒。
     */
    private void acceptJoinedEntity(Entity entity, long generation, String kind, boolean owned) {
        if (!record.state().isActive() || !owned
                || !SlotTrackingRules.adoptable(generation, record.runGeneration())) {
            entity.discard();
            AnnihilationProtocolMod.LOGGER.info(
                    "[AP] 关卡 {} 丢弃加入的{} {}：状态 {}，有主 {}，实体代际 {}，当前代际 {}",
                    record.name(), kind, entity.getUUID(), record.state(), owned, generation,
                    record.runGeneration());
            return;
        }
        if (entity instanceof EnemyEntity enemy) {
            enemy.setPaused(isPaused());
        } else if (entity instanceof OperatorEntity operator) {
            operator.setPaused(isPaused());
        }
    }

    /** PAUSED -> RUNNING。返回 false 表示当前状态不是暂停。 */
    public boolean resume() {
        if (record.state() != LevelState.PAUSED) {
            return false;
        }
        record.clearPause();
        registry.applyState(record, LevelState.RUNNING);
        applyPausedToEntities(false);
        // 恢复时区块/实体可能还在重新加载；先给一个宽限窗口，别把“还没回来”结算成“已经丢了”。
        lostGraceTicks = LOST_GRACE_TICKS;
        refreshLoadedEntities();
        // 阻挡关系不落盘：恢复后立刻重建，避免敌人"贴着干员走过去"
        BlockingSystem.pass(this);
        registry.markDirty();
        flushSnapshot(true);
        return true;
    }

    public void tick() {
        if (snapshotCooldown > 0) {
            snapshotCooldown--;
        }
        if (blockCheckCooldown > 0) {
            blockCheckCooldown--;
        }
        // 结构任务（清理）**必须在这里推进**：它不看关卡状态，IDLE / VICTORY / DEFEAT 下都要跑。
        // 放进下面任何一个 advancesClock() 分支都等于"关掉的关卡永远清不干净"。
        tickStructureTask();
        // reset 后的额外清场：只在非活跃状态跑；start 会把计数清零，避免误删新一局的实体。
        if (postResetSweepTicks > 0) {
            if (record.state().isActive()) {
                postResetSweepTicks = 0;
            } else {
                postResetSweepTicks--;
                discardOwnEntities();
            }
        }
        // 接管窗口与收敛扫描在 PAUSED 时也必须走（否则恢复接管会坏掉）
        if (record.state().isActive()) {
            if (staleCleanupTicks > 0) {
                staleCleanupTicks--;
                takeOverEntities(false);
                if (staleCleanupTicks == 0) {
                    takeOverEntities(true);
                    // 接管窗口结束才核对槽位：只有"槽位有位置记录、该区块已加载、人在里面却查不到"
                    // 才算离场并进冷却（B-4）；区块没加载一律按 UNKNOWN 保持原状（见 reconcileSlotsWithTracking）。
                    // 那一跳否则会让某个槽位永久卡在"在场"，再也部署不了（方案 §9 风险 1）。
                    if (reconcileSlotsWithTracking()) {
                        registry.markDirty();
                    }
                    AnnihilationProtocolMod.LOGGER.info("[AP] 关卡 {} 接管窗口结束：敌人 {}，干员 {}，待生成 {}，状态 {}",
                            record.name(), record.alive(), trackedOperators.size(), record.pending(), record.state());
                }
            } else if (--takeoverSweepCooldown <= 0) {
                takeoverSweepCooldown = TAKEOVER_SWEEP_TICKS;
                takeOverEntities(true);
            }
        }
        if (record.state() != LevelState.RUNNING) {
            if (record.state() == LevelState.PAUSED) {
                // PAUSED 不推进时间，但重新加载的干员仍要补挂 active 技能的 modifier。
                skillRuntime.syncLoaded(record, loadedOperators);
            }
            flushSnapshot(false);
            return;
        }
        if (lostGraceTicks > 0) {
            lostGraceTicks--;
        }
        refreshLoadedEntities();
        if (record.state().advancesClock()) {
            tickSlotCooldowns();
            tickDp();
            tickDeckStatePush();
            // 波次判定必须排在 levelTicks 自增**之前**：ON_LEVEL_START 判的是 elapsedTicks == 0，
            // 自增之后第一 tick 就已经是 1，开局波永远刷不出来。
            advanceWaves();
            record.tickLevelClock();
            // 技能截止 tick 按 levelTicks 判定；必须先推进时钟，再在 CombatSystem 之前处理到期。
            if (skillRuntime.tick(record, loadedOperators, record.levelTicks())) {
                registry.markDirty();
                registry.flush();
            }
        }
        // advanceWaves 排在 tickPop **之前**：本 tick 触发的波次要在本 tick 就争到出场机会，
        // 否则"开局即刷"的波次会硬生生晚一 tick。checkVictory() 又排在两者之后（见上方调用点），
        // 免得"最后一个敌人刚死、同 tick 还有一波该触发"被当场判胜。
        if (spawnQueue.tickPop() > 0) {
            spawnEnemy(spawnQueue.lastPoppedDefId());
        }
        if (blockCheckCooldown <= 0) {
            blockCheckCooldown = Math.max(1, Config.blockCheckIntervalTicks);
            // 必须在 checkGateArrivals() 之前：门的判定半径 0.75 大于阻挡半径 0.7，
            // 先建立阻挡关系，门旁格驻守的敌人才不会在同一 tick 里先被判成漏怪
            BlockingSystem.pass(this);
        }
        checkGateArrivals();
        CombatSystem.tick(this);
        refreshLoadedEntities();
        checkVictory();
        flushSnapshot(false);
    }

    /**
     * 波次推进：算出本 tick 该触发的波次，**先记已触发**，再把条目塞进生成队列并追加计数。
     *
     * <p>三条口径，顺序即正确性：
     * <ol>
     *   <li><b>位置</b>：在 {@link #tick()} 里排在 {@code levelTicks} 自增之前（{@code ON_LEVEL_START}
     *       要看到 0）、{@code spawnQueue.tickPop()} 之前（本 tick 触发的波次本 tick 就能出场）、
     *       {@link #checkVictory()} 之前（见 tick() 里的注释）。</li>
     *   <li><b>先标后塞</b>：{@code AFTER_DELAY} 到期后<b>恒真</b>，先塞队列再标的话，一次中途异常
     *       就会让下一 tick 把同一波刷成两份。</li>
     *   <li><b>追加而非预置</b>：{@code remaining} / {@code pending} 在这里<b>追加</b>本波总数
     *       （与 {@link #queueSpawn} 同语义）。波次是动态触发的，开局预置不出整局总数；
     *       也正因为 {@code remaining} 在两波之间会归零，胜利判定才必须追加"所有波次已触发"。</li>
     * </ol>
     *
     * <p>空波次表直接返回：未配波次的关卡走 {@link #start(int, int)} 的老路径，行为一个字都不变。
     * 条目按 {@code delayTicks}（相对本波触发时刻）/ {@code intervalTicks}（条目内间隔）各自排队，
     * 所以同一波的两个条目互不串行。
     */
    private void advanceWaves() {
        WavePlan plan = record.definition().waves();
        if (plan.waves().isEmpty()) {
            return;
        }
        // pending 装的是"生成队列里还没出场的数"：ON_WAVE_CLEARED 靠 alive==0 && pending==0 判清波。
        // 刻意不装 remaining——它在两波之间本来就归零，会让 cleared 波永不触发（见 WaveRules#isDue）。
        WaveContext ctx = new WaveContext(record.levelTicks(), record.alive(), record.pending(),
                record.gateHp(), record.gateMaxHp());
        List<Integer> due = WaveRules.dueIndexes(plan, WaveRules.toFiredArray(plan, record.firedWaves()), ctx);
        for (int index : due) {
            record.markWaveFired(index);
            int total = 0;
            for (WaveEntry entry : plan.waves().get(index).entries()) {
                // 只有真进了队列的条目才计入总数：记了却没排进去，这局就永远打不完。
                // defId 随条目一起排队：波次表写了哪种敌人，出场时就得刷哪种（见 spawnEnemy）。
                if (spawnQueue.appendWaveEntry(entry.defId(), entry.delayTicks(), entry.count(),
                        entry.intervalTicks())) {
                    total += entry.count();
                }
            }
            if (total > 0) {
                record.queueEnemies(total);
            }
        }
        if (!due.isEmpty()) {
            registry.markDirty();
        }
    }

    /**
     * 接管属于本关卡的实体（敌人 + 干员）。
     *
     * @param cleanupUnmatched true = 不匹配的己方实体直接丢弃（窗口结束/非活跃状态）；false = 先留着（实体可能还没加载完）
     */
    private void takeOverEntities(boolean cleanupUnmatched) {
        boolean active = record.state().isActive();
        boolean changed = false;
        int discarded = 0;
        int stale = 0;
        int unowned = 0;
        for (Entity entity : level.getAllEntities()) {
            if (entity instanceof EnemyEntity enemy) {
                if (belongsToOtherLevel(enemy.levelId())) {
                    continue;
                }
                boolean ours = record.id().equals(enemy.levelId());
                boolean owned = ours && record.rosterContains(enemy.getUUID());
                boolean adoptable = owned
                        && SlotTrackingRules.adoptable(enemy.runGeneration(), record.runGeneration());
                if (active && adoptable) {
                    if (!trackedEnemies.containsKey(enemy.getUUID())) {
                        trackedEnemies.put(enemy.getUUID(), enemy.blockPosition());
                        record.markEnemyLoaded();
                        changed = true;
                    }
                    // 只在"第一次接管"补探针；位置随实体移动，逐帧写只会制造无意义的脏标记。
                    if (record.updateEntityPosition(enemy.getUUID(), enemy.blockPosition())) {
                        changed = true;
                    }
                    enemy.setPaused(isPaused());
                } else if (cleanupUnmatched || (ours && (!owned || !adoptable))) {
                    // 旧代 / 无主实体永远不会再变成合法实体：即使还在接管窗口内也直接丢，不等窗口结束。
                    enemy.discard();
                    discarded++;
                    if (ours && !owned) {
                        unowned++;
                    } else if (ours) {
                        stale++;
                    }
                }
            } else if (entity instanceof OperatorEntity operator) {
                if (belongsToOtherLevel(operator.levelId())) {
                    continue;
                }
                boolean ours = record.id().equals(operator.levelId());
                boolean slotOwned = ours && record.isSlotOnField(operator.getUUID());
                boolean rosterOwned = ours && record.rosterContains(operator.getUUID());
                boolean owned = slotOwned || rosterOwned;
                boolean adoptable = owned
                        && SlotTrackingRules.adoptable(operator.runGeneration(), record.runGeneration());
                if (active && adoptable) {
                    if (!trackedOperators.containsKey(operator.getUUID())) {
                        trackedOperators.put(operator.getUUID(), operator.blockPosition());
                        // 槽位干员写 slotPositions（撤退定位用）；无槽位干员写 roster 的探针。
                        // "区块还没加载"与"实体真的没了"都只能靠这个位置区分。
                        if (slotOwned) {
                            record.observeSlotPosition(operator.getUUID(), operator.blockPosition());
                        } else if (record.updateEntityPosition(operator.getUUID(), operator.blockPosition())) {
                            changed = true;
                        }
                        changed = true;
                    }
                    if (slotOwned) {
                        operator.setSelectedSkillId(selectedSkillForEntity(operator.getUUID()));
                    }
                    operator.setPaused(isPaused());
                } else if (cleanupUnmatched || (ours && (!owned || !adoptable))) {
                    operator.discard();
                    discarded++;
                    if (ours && !owned) {
                        unowned++;
                    } else if (ours) {
                        stale++;
                    }
                }
            }
        }
        if (changed) {
            registry.markDirty();
        }
        if (discarded > 0) {
            AnnihilationProtocolMod.LOGGER.info(
                    "[AP] 关卡 {} 清理了 {} 个实体（旧代 {} / 无主 {}；当前代际 {}）",
                    record.name(), discarded, stale, unowned, record.runGeneration());
        }
        // 窗口结束后/周期扫描时，把"区块已加载但实体不在"的 roster 成员结算掉。
        // 窗口内不做：这时区块可能还没加载完，把"还没看见"当成"已经没了"会误扣 remaining。
        if (cleanupUnmatched) {
            reconcileRoster();
        }
    }

    private void applyPausedToEntities(boolean paused) {
        for (UUID id : trackedEnemies.keySet()) {
            if (level.getEntity(id) instanceof EnemyEntity enemy) {
                enemy.setPaused(paused);
            }
        }
        for (UUID id : trackedOperators.keySet()) {
            if (level.getEntity(id) instanceof OperatorEntity operator) {
                operator.setPaused(paused);
            }
        }
    }

    private void refreshLoadedEntities() {
        loadedEnemies.clear();
        loadedOperators.clear();

        Iterator<Map.Entry<UUID, BlockPos>> enemyIterator = trackedEnemies.entrySet().iterator();
        while (enemyIterator.hasNext()) {
            Map.Entry<UUID, BlockPos> entry = enemyIterator.next();
            Entity entity = level.getEntity(entry.getKey());
            if (entity instanceof EnemyEntity enemy && !enemy.isRemoved()) {
                entry.setValue(enemy.blockPosition());
                loadedEnemies.add(enemy);
            } else if (level.isLoaded(entry.getValue())) {
                if (lostGraceTicks > 0) {
                    continue;
                }
                // 先摘迭代器再结算：onEnemyLost 也会改 remaining/roster，但不再动 trackedEnemies
                UUID lostId = entry.getKey();
                enemyIterator.remove();
                onEnemyLost(lostId);
            }
        }

        Iterator<Map.Entry<UUID, BlockPos>> operatorIterator = trackedOperators.entrySet().iterator();
        while (operatorIterator.hasNext()) {
            Map.Entry<UUID, BlockPos> entry = operatorIterator.next();
            Entity entity = level.getEntity(entry.getKey());
            if (entity instanceof OperatorEntity operator && !operator.isRemoved()) {
                entry.setValue(operator.blockPosition());
                // 区块重新加载后实体对象可能换了；技能选择真值在 Deck/快照，每 tick 重新投影。
                operator.setSelectedSkillId(selectedSkillForEntity(operator.getUUID()));
                loadedOperators.add(operator);
            } else if (level.isLoaded(entry.getValue())) {
                if (lostGraceTicks > 0) {
                    continue;
                }
                UUID lostId = entry.getKey();
                operatorIterator.remove();
                // 追踪丢失等价于离场：槽位必须回收，否则它永久卡在 ON_FIELD（B-4）
                releaseSlotOf(lostId);
                // 无槽位干员没有槽位可回收，从 roster 摘掉；位置记录同时作废
                record.removeEntity(lostId);
                record.forgetSlotPosition(lostId);
                // 追踪丢失等价于真正离场；技能状态不能跨暂停留到下一次部署。
                clearSkillState(lostId);
            }
        }
    }

    /**
     * 对账 roster 里"本会话还没追踪到"的成员：只在**位置所在区块已加载**、且实体确实查不到时结算。
     *
     * <p>这是 {@code lastKnownPos} 的唯一用途：区块没加载 ⇒ 什么都不做（可能是还没加载），
     * 区块加载了且实体不在 ⇒ 敌人按丢失结算（roster 移除、remaining--），无槽位干员只移除条目。
     * 槽位干员不在这里处理，仍由 {@code reconcileSlotsWithTracking} 按 UNKNOWN/LEFT 判定。
     */
    private void reconcileRoster() {
        // 与 refreshLoadedEntities 同一条宽限：恢复后实体可能还在随区块重新加载，
        // 这期间“区块已加载但查不到”不能当成丢失，否则 untracked roster 成员会被提前 remaining--。
        if (lostGraceTicks > 0) {
            return;
        }
        boolean changed = false;
        for (LevelEntityRef ref : record.roster()) {
            UUID uuid = ref.uuid();
            if (ref.isEnemy()) {
                if (trackedEnemies.containsKey(uuid)) {
                    continue;
                }
                BlockPos probe = ref.lastKnownPos();
                if (probe == null || !level.isLoaded(probe)) {
                    continue;
                }
                Entity entity = level.getEntity(uuid);
                if (entity instanceof EnemyEntity enemy && !enemy.isRemoved()) {
                    continue;
                }
                if (record.settleEnemy(uuid, false)) {
                    changed = true;
                    AnnihilationProtocolMod.LOGGER.warn(
                            "[AP] roster 敌人 {} 在区块已加载的情况下不存在，按丢失结算（remaining 随之减少）", uuid);
                }
            } else {
                if (record.isSlotOnField(uuid) || trackedOperators.containsKey(uuid)) {
                    continue;
                }
                BlockPos probe = ref.lastKnownPos();
                if (probe == null || !level.isLoaded(probe)) {
                    continue;
                }
                Entity entity = level.getEntity(uuid);
                if (entity instanceof OperatorEntity operator && !operator.isRemoved()) {
                    continue;
                }
                if (record.removeEntity(uuid)) {
                    changed = true;
                    AnnihilationProtocolMod.LOGGER.info("[AP] roster 无槽位干员 {} 在区块已加载的情况下不存在，摘除条目", uuid);
                }
            }
        }
        if (changed) {
            registry.markDirty();
            checkVictory();
        }
    }

    /**
     * 生成一个敌人。<b>种类由 {@code defId} 决定</b>，不再恒为 crawler。
     *
     * <p>两件事要分清：
     * <ul>
     *   <li><b>定义/数值</b>走 {@code defId}：{@link EnemyEntity#setDefId} 之后
     *       {@link EnemyEntity#definition()} 就按它查表，{@code configure()} 里的血上限也是从它读的
     *       ——所以 setDefId 必须在 configure <b>之前</b>。</li>
     *   <li><b>实体类型暂时固定</b>为 {@code enemy_crawler}：目前只注册了这一个敌人实体
     *       （与干员那边"定义先于实体"的顺序一致）。将来多实体时，把这里换成正查
     *       "defId → 实体注册项"即可，定义查表这条链不用动。</li>
     * </ul>
     *
     * @param defId 要刷的敌人定义 id；空串（{@link SpawnQueue#NO_DEF_ID}，来自 {@code /ap spawn}
     *              或恢复接管重排的 pending）表示没指定种类，走默认敌人、不告警
     */
    private void spawnEnemy(String defId) {
        LevelDefinition definition = record.definition();
        BlockPos spawnPos = definition.spawnPos();
        BlockPos gatePos = gatePos();
        if (spawnPos == null || gatePos == null) {
            onSpawnFailed();
            return;
        }
        EnemyDefinition enemyDefinition = resolveEnemyDefinition(defId);
        EnemyEntity enemy = ModEntities.ENEMY_CRAWLER.get().create(level);
        if (enemy == null) {
            onSpawnFailed();
            return;
        }
        enemy.setPaused(false);
        // 必须在 configure 之前：configure 会按 definition() 写血上限并回满
        enemy.setDefId(enemyDefinition.id());
        enemy.configure(definition.path(), gatePos);
        enemy.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 0.0F, 0.0F);
        // 先建实体、后写归属：addFreshEntity 触发的加入事件此刻还看不到 levelId，不会误判/误收编。
        // 崩在"已加入、未登记"之间时，实体有 levelId 但 roster 没有 → 下一次接管按无主丢弃（安全方向）。
        if (!level.addFreshEntity(enemy)) {
            AnnihilationProtocolMod.LOGGER.error("[AP] 敌人生成失败于 {}", spawnPos);
            onSpawnFailed();
            return;
        }
        enemy.setLevelId(record.id());
        enemy.setRunGeneration(record.runGeneration());
        LevelEntityRef ref = new LevelEntityRef(enemy.getUUID(), LevelEntityRef.Kind.ENEMY,
                enemyDefinition.id(), record.runGeneration(), spawnPos);
        if (!record.recordSpawnedEnemy(ref)) {
            AnnihilationProtocolMod.LOGGER.error("[AP] roster/生成队列拒绝登记，敌人生成按失败结算：{}", enemy.getUUID());
            enemy.discard();
            onSpawnFailed();
            return;
        }
        trackedEnemies.put(enemy.getUUID(), spawnPos);
        registry.markDirty();
    }

    /**
     * {@code defId} → 敌人定义。回落分两种，<b>刻意不同</b>：
     * <ul>
     *   <li>空串：这一条<b>没指定种类</b>（{@code /ap spawn}、恢复接管重排的 pending），正常用法，不告警；</li>
     *   <li>非空但查不到：<b>波次表里写了不存在的敌人</b>，配置错误——打 WARN 再回落。绝不静默：
     *       数据被接受却在运行期被忽略，是最难查的那类 bug。</li>
     * </ul>
     */
    private static EnemyDefinition resolveEnemyDefinition(String defId) {
        if (defId == null || defId.isEmpty()) {
            return Definitions.ENEMY_CRAWLER;
        }
        Optional<EnemyDefinition> known = Definitions.enemy(defId);
        if (known.isPresent()) {
            return known.get();
        }
        AnnihilationProtocolMod.LOGGER.warn("[AP] 未知敌人 defId {}，回落为 {}", defId, Definitions.ENEMY_CRAWLER.id());
        return Definitions.ENEMY_CRAWLER;
    }

    /** 生成失败时按"丢失"结算该敌人，避免本局因为一个进不来的敌人永远无法结束。 */
    private void onSpawnFailed() {
        record.recordSpawnFailed();
        registry.markDirty();
        checkVictory();
    }

    private void checkGateArrivals() {
        BlockPos gate = gatePos();
        if (gate == null) {
            return;
        }
        double gateX = gate.getX() + 0.5;
        double gateZ = gate.getZ() + 0.5;
        for (EnemyEntity enemy : List.copyOf(loadedEnemies)) {
            if (!enemy.isAlive() || enemy.isRemoved()) {
                continue;
            }
            // 被存活的阻挡者挡住才不参与到达结算（镜像 EnemyEntity 的移动冻结条件）；否则门旁格驻守会在同一 tick 内既被挡又被判漏怪
            OperatorEntity blocker = enemy.getBlocker();
            if (blocker != null && blocker.isAlive() && !blocker.isRemoved()) {
                continue;
            }
            if (Math.hypot(enemy.getX() - gateX, enemy.getZ() - gateZ) < GATE_ARRIVAL_RADIUS) {
                onEnemyReachedGate(enemy);
            }
        }
    }

    /**
     * 登记一个已加入世界的干员。
     *
     * <p>归属只在这里写：levelId + runGeneration 一起落，避免"有 levelId 没代际"的中间态。
     * 加入事件发生在 addFreshEntity 时、早于本方法，此刻 levelId 还是 null，会被 onEntityJoined 跳过。
     *
     * <p>槽位干员由 {@code SlotState.ON_FIELD} 拥有，**不进 roster**；无槽位干员（op 后门）进 roster。
     * 返回 false 时调用方必须丢弃实体（roster 满 / 登记被拒），不能让它变成无主实体继续 tick。
     */
    public boolean trackOperator(OperatorEntity operator) {
        UUID operatorId = operator.getUUID();
        boolean slotOwned = record.isSlotOnField(operatorId);
        if (!slotOwned && !record.canRegisterEntity()) {
            AnnihilationProtocolMod.LOGGER.error("[AP] roster 已满，拒绝登记无槽位干员 {}", operatorId);
            return false;
        }
        operator.setLevelId(record.id());
        operator.setRunGeneration(record.runGeneration());
        operator.setPaused(isPaused());
        trackedOperators.put(operatorId, operator.blockPosition());
        if (slotOwned) {
            // 槽位干员的位置记录给"撤退时区块没加载"用；它不是权威位置。
            record.observeSlotPosition(operatorId, operator.blockPosition());
        } else {
            LevelEntityRef ref = new LevelEntityRef(operatorId, LevelEntityRef.Kind.OPERATOR,
                    operator.definition().id(), record.runGeneration(), operator.blockPosition());
            if (!record.registerEntity(ref)) {
                trackedOperators.remove(operatorId);
                AnnihilationProtocolMod.LOGGER.error("[AP] roster 登记无槽位干员失败：{}", operatorId);
                return false;
            }
        }
        return true;
    }

    /** 无槽位干员（op 后门）写入 roster 前的容量预检；普通槽位部署不需要 roster。 */
    public boolean canRegisterSlotlessOperator() {
        return record.canRegisterEntity();
    }

    /**
     * 一个敌人的计数结算：tracked 决定 alive，roster 决定 remaining。
     * tracked 有、roster 没有属于簿记损坏：只减 alive，remaining 不猜着扣，让 INV-1 报出来。
     */
    private boolean settleEnemyCounts(UUID enemyId, boolean tracked) {
        boolean rostered = record.settleEnemy(enemyId, tracked);
        if (tracked && !rostered) {
            AnnihilationProtocolMod.LOGGER.error(
                    "[AP] 追踪中的敌人 {} 不在 roster 里：只减 alive，remaining 不自动扣减（等 /ap debug verify 报告）",
                    enemyId);
        }
        return rostered;
    }

    public void onEnemyKilled(EnemyEntity enemy) {
        UUID enemyId = enemy.getUUID();
        boolean tracked = trackedEnemies.remove(enemyId) != null;
        boolean rostered = record.rosterContains(enemyId);
        if (!tracked && !rostered) {
            return;
        }
        BlockingSystem.release(enemy);
        settleEnemyCounts(enemyId, tracked);
        registry.markDirty();
        checkVictory();
        flushSnapshot(false);
    }

    public void onEnemyReachedGate(EnemyEntity enemy) {
        UUID enemyId = enemy.getUUID();
        boolean tracked = trackedEnemies.remove(enemyId) != null;
        boolean rostered = record.rosterContains(enemyId);
        if (!tracked && !rostered) {
            return;
        }
        BlockingSystem.release(enemy);
        record.damageGate();
        settleEnemyCounts(enemyId, tracked);
        enemy.discard();
        registry.markDirty();
        if (BattleRules.isDefeated(record.gateHp())) {
            registry.applyState(record, LevelState.DEFEAT);
            // 一结束就清（不是惰性）：此刻格子刚随 applyState 落到 CLEANING
            ensureCleanupScheduled("蓝门被击破");
            flushSnapshot(true);
            return;
        }
        checkVictory();
        flushSnapshot(false);
    }

    public void onEnemyUnloaded(EnemyEntity enemy) {
        BlockingSystem.release(enemy);
        // 卸载事件是"实体最后一次可见"的位置：把它写进 roster 探针，重启后才知道该检查哪块区块。
        if (record.updateEntityPosition(enemy.getUUID(), enemy.blockPosition())) {
            registry.markDirty();
        }
    }

    public void onOperatorUnloaded(OperatorEntity operator) {
        // 区块卸载不是离场：持久化技能状态保留，只丢弃当前实体上的 modifier 投影。
        skillRuntime.onOperatorUnloaded(operator.getUUID());
        BlockingSystem.releaseOperator(operator);
        boolean changed;
        if (record.isSlotOnField(operator.getUUID())) {
            record.observeSlotPosition(operator.getUUID(), operator.blockPosition());
            changed = true;
        } else {
            changed = record.updateEntityPosition(operator.getUUID(), operator.blockPosition());
        }
        if (changed) {
            registry.markDirty();
        }
    }

    public void onOperatorRemoved(OperatorEntity operator) {
        UUID operatorId = operator.getUUID();
        BlockingSystem.releaseOperator(operator);
        trackedOperators.remove(operatorId);
        // 死亡 / 被移除是"离场"的主路（决策 E9）：回收槽位并启动再部署冷却
        releaseSlotOf(operatorId);
        // 无槽位干员（op 后门）没有槽位可回收，只能从 roster 摘除；位置记录同样作废
        record.removeEntity(operatorId);
        record.forgetSlotPosition(operatorId);
        // 死亡/被移除是真正的离场：技能状态不能留到下一次部署。
        if (skillRuntime.clear(record, operator)) {
            registry.markDirty();
            registry.flush();
        }
    }

    private void onEnemyLost(UUID uuid) {
        settleEnemyCounts(uuid, true);
        registry.markDirty();
        AnnihilationProtocolMod.LOGGER.warn("[AP] 追踪中的敌人 {} 已不存在，按丢失处理", uuid);
        checkVictory();
    }

    /**
     * 胜利判定的唯一调用点（口径在 {@link WaveRules#isVictorious}）。
     *
     * <p>{@code remaining} 在 {@code start()} / {@code queueSpawn()} / 波次触发时已计入未出场的敌人，
     * 这里无需再看生成队列。但 <b>{@code remaining == 0} 不再等于"打完"</b>：第 1 波清空、第 2 波还挂在
     * 定时器上那一刻它本来就是 0。所以判定追加了"所有波次都已触发"——空波次表时这一条恒真，
     * 未配波次的关卡与旧版完全一致。
     */
    private void checkVictory() {
        if (WaveRules.isVictorious(record.definition().waves(), record.firedWaves(), record.state(),
                record.remaining(), record.alive(), record.gateHp())) {
            registry.applyState(record, LevelState.VICTORY);
            // 一结束就清（不是惰性）：此刻格子刚随 applyState 落到 CLEANING
            ensureCleanupScheduled("胜利");
            flushSnapshot(true);
        }
    }

    private void discardOwnEntities() {
        int preserved = 0;
        for (Entity entity : level.getAllEntities()) {
            UUID owner = null;
            if (entity instanceof EnemyEntity enemy) {
                owner = enemy.levelId();
            } else if (entity instanceof OperatorEntity operator) {
                owner = operator.levelId();
            } else {
                continue;
            }
            if (belongsToOtherLevel(owner)) {
                preserved++;
                continue;
            }
            entity.discard();
        }
        if (preserved > 0) {
            AnnihilationProtocolMod.LOGGER.debug(
                    "[AP] 关卡 {} 保留 {} 个属于同维度其他关卡的实体（未接管、未删除）",
                    record.name(), preserved);
        }
    }

    /** 该 levelId 是否是同维度另一条有效关卡记录——是则本会话既不能接管也不能删除它的实体。 */
    private boolean belongsToOtherLevel(@Nullable UUID levelId) {
        return levelId != null
                && !record.id().equals(levelId)
                && registry.hasRecordInDimension(levelId, level.dimension());
    }

    /**
     * 取某玩家在本关卡的卡组；没有就按当前生效槽位数新建一份空卡组
     * （决策 D3：关卡覆盖优先，否则代码常量 {@link Deck#DEFAULT_SLOT_COUNT}）。
     *
     * <p>返回的是 {@link LevelRecord} 里的**同一份**内存实例：改槽位状态由调用方走
     * {@link DeckRules} 并 {@link #markDirty()} 落盘，不存在"卡组改了槽位没跟上"的第二份副本。
     */
    public Deck deckFor(UUID playerId) {
        Deck existing = record.deck(playerId);
        if (existing != null) {
            return existing;
        }
        Deck created = record.deckOrCreate(playerId);
        registry.markDirty();
        return created;
    }

    /** 关卡级同时在场上限：关卡覆盖优先，否则代码常量（决策 E11）。 */
    public int maxConcurrentOperators() {
        int override = record.maxConcurrentOverride();
        return override > 0 ? override : DEFAULT_MAX_CONCURRENT_OPERATORS;
    }

    /** 该玩家当前生效的槽位数（关卡覆盖优先，决策 D3）：命令层的越界判定以它为准。 */
    public int deckSlots() {
        return record.deckSlots();
    }

    /** 只读查询：该玩家已有的卡组；没建过返回 null（只读命令不能顺手新建一份并落盘）。 */
    @Nullable
    public Deck deckOrNull(UUID playerId) {
        return record.deck(playerId);
    }

    /** 当前选中槽位（决策 E2：内存态、不落盘）；没设置过时为 {@link #DEFAULT_SELECTED_SLOT}。 */
    public int selectedSlotOf(UUID playerId) {
        return selectedSlots.getOrDefault(playerId, DEFAULT_SELECTED_SLOT);
    }

    /**
     * 设置当前选中槽位（决策 E2：内存态，不落盘，**不标脏**）。
     *
     * @throws IllegalArgumentException 槽位号越界（来自命令/网络，越界是程序错误，不能静默夹取）
     */
    public void setSelectedSlot(UUID playerId, int slot) {
        int count = record.deckSlots();
        if (slot < 0 || slot >= count) {
            throw new IllegalArgumentException("选中槽位越界：" + slot + "（共 " + count + " 槽）");
        }
        selectedSlots.put(playerId, slot);
        // 不推任何包：选中槽位是纯服务端内存态（客户端不镜像它，部署请求走 SLOT_CURRENT 哨兵）
    }

    /**
     * 选中槽位循环推进一格（决策 D4 的潜行右键），返回新槽位。
     * 循环规则在 {@link DeckRules#nextSlot}，这里只负责把结果写进内存。
     */
    public int cycleSelectedSlot(UUID playerId) {
        int next = DeckRules.nextSlot(selectedSlotOf(playerId), record.deckSlots());
        selectedSlots.put(playerId, next);
        return next;
    }

    /**
     * 把该玩家的**整卡组镜像**推给客户端（部署 UI 画 12 张卡的数据来源，编码见 {@link DeckCodec}）。
     *
     * <p>没建过卡组就推空串（解码得到空列表），UI 据此显示"未同步"。**不要**为了推镜像去调
     * {@link #deckFor}：那会凭空建一份卡组并标脏落盘（与 {@code SessionManager.ensureSession}
     * 的副作用同一个坑），推镜像必须是只读的。
     */
    public void sendDeckStateTo(ServerPlayer player) {
        Deck deck = deckOrNull(player.getUUID());
        if (deck == null) {
            SnapshotBroadcaster.sendDeckState(player, DeckCodec.encode(null, BattleSession::deployCostOf));
            return;
        }
        // 镜像下发“有效选择”：单技能未显式选时也显示唯一技能；客户端不再自己推导。
        List<String> effectiveSkills = new ArrayList<>(deck.slotCount());
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            effectiveSkills.add(SkillSelectionRules.effectiveSkill(
                    deck.skillIdAt(slot), Definitions.skillsFor(deck.defIdAt(slot))));
        }
        Deck mirror = new Deck(deck.slotCount(), deck.defIds(), deck.slots(), effectiveSkills);
        SnapshotBroadcaster.sendDeckState(player, DeckCodec.encode(mirror, BattleSession::deployCostOf));
    }

    /**
     * 槽位费用查表：服务端按 defId 现查定义（客户端不读定义表，费用随卡组下发）。
     *
     * <p>未知 defId 按 0 而不是拦下整份镜像：镜像只是显示面，卡上有个查不到价的干员，
     * 该显示"没有价"（0），不该让整排卡都画不出来——真正能不能部署仍由 {@code DeployService} 判定。
     */
    private static int deployCostOf(String defId) {
        return Definitions.operator(defId).map(OperatorDefinition::cost).orElse(0);
    }

    /**
     * 把该玩家**当前**的 DP 余额推给他的客户端镜像（一个 {@code double}，见 {@code SnapshotSink#sendDp}）。
     *
     * <p>余额一律现查（{@link #dpBalanceOf}）：会话里不缓存"谁的池子"，共享/独立两种模式都只是这一句。
     */
    public void sendDpTo(ServerPlayer player) {
        SnapshotBroadcaster.sendDp(player, dpBalanceOf(player.getUUID()));
    }

    /** 结构变化（扣费/返还）后立即推一次；玩家不在线就跳过——窗口到期或他下次操作时还会补上。 */
    private void pushDpTo(UUID playerId) {
        ServerPlayer player = level.getServer().getPlayerList().getPlayer(playerId);
        if (player != null) {
            sendDpTo(player);
        }
    }

    /** 池子整体变化（重置）后的即时推送：共享池人人同值、独立池整张清空，两种都影响在场所有人。 */
    private void pushDpToAll() {
        for (ServerPlayer player : level.players()) {
            sendDpTo(player);
        }
    }

    /** 卡组镜像变化后立即补一次；玩家不在线就跳过——他下次登录会由 SessionEvents 补推。 */
    private void pushDeckStateTo(UUID playerId) {
        // 结构性变化已经推过了，把补推节流重置：接下来 1 秒内不必再发同一份镜像。
        // 这个窗口与 DP 共用，DP 的下一次补推也会一起顺延——同为 1 秒粒度，一起发更省包。
        deckStatePushCooldown = DECK_STATE_PUSH_INTERVAL_TICKS;
        ServerPlayer player = level.getServer().getPlayerList().getPlayer(playerId);
        if (player != null) {
            sendDeckStateTo(player);
        }
    }

    /**
     * 槽位再部署冷却：只在关卡时钟推进（RUNNING）时递减，与 {@code levelTicks} 同口径——
     * 暂停、关服都不许吃冷却（决策 A5 / 方案 §9 风险 4）。
     *
     * <p>槽位归零回 READY 是**结构性变化**（该格重新可部署），当场推一次镜像，不等冷却期的节流补推。
     */
    private void tickSlotCooldowns() {
        boolean changed = false;
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            Deck deck = entry.getValue();
            // 先看一眼本次 tick 会不会归零：tickCooldowns 把"剩余 <= 1"直接写成 READY，这里同口径
            boolean readyFreed = hasCooldownExpiringNow(deck);
            changed |= DeckRules.tickCooldowns(deck);
            if (readyFreed) {
                pushDeckStateTo(entry.getKey());
            }
        }
        if (changed) {
            registry.markDirty();
        }
    }

    /**
     * 唯一的 20 tick 节流窗口：**一次遍历里同时处理卡组镜像与 DP**（不各开一个计时器）。
     *
     * <p>两者的发送条件不同，所以这里以"**窗口到期就发 DP**"为唯一驱动：
     * <ul>
     *   <li><b>DP</b> —— RUNNING 下余额每 tick 都在变（{@link #tickDp}），窗口一到期就给在场每个玩家
     *       发一次。DP 每次都要发，所以"窗口被重置"这件事由 DP 保证。</li>
     *   <li><b>卡组镜像</b> —— 仍按它**原来的条件**：只有该玩家自己有槽位在转冷却时才发。
     *       没有 COOLDOWN 槽位时倒计时数字根本不动，发出去是纯浪费（见
     *       {@link #DECK_STATE_PUSH_INTERVAL_TICKS} 的注释：每 tick 推就是 20 包/秒/玩家）。</li>
     * </ul>
     *
     * <p>换句话说 {@code deckStatePushCooldown} 现在服务两种包：窗口走完由 DP 决定，卡组镜像搭同一趟车。
     * **别改回"只有冷却槽位才推进窗口"**——RUNNING 下没人转冷却时 DP 会永远等不到补推。
     *
     * <p>只在 RUNNING 调用（见 {@link #tick()}）：暂停/结束时余额不涨，没必要持续发包。
     */
    private void tickDeckStatePush() {
        if (deckStatePushCooldown > 0) {
            deckStatePushCooldown--;
            return;
        }
        boolean pushed = false;
        for (ServerPlayer player : level.players()) {
            // DP：窗口到期总是发——RUNNING 下它逐 tick 在涨，攒着不发客户端就一直显示旧值
            sendDpTo(player);
            pushed = true;
            // 卡组镜像：仍按原条件逐玩家判断，自己没槽位在转冷却就没有会变的数字，别陪别人推包
            if (hasCoolingSlot(deckOrNull(player.getUUID()))) {
                sendDeckStateTo(player);
            }
        }
        if (pushed) {
            deckStatePushCooldown = DECK_STATE_PUSH_INTERVAL_TICKS;
        }
    }

    /** 这一份卡组里是否有冷却中的槽位（没有卡组同样算没有）。 */
    private static boolean hasCoolingSlot(@Nullable Deck deck) {
        if (deck == null) {
            return false;
        }
        for (SlotState state : deck.slots()) {
            if (state.isCooldown()) {
                return true;
            }
        }
        return false;
    }

    /** 本次 tick 是否会让某个槽位归零回 READY（与 {@link DeckRules#tickCooldowns} 的"剩余 <= 1"同口径）。 */
    private static boolean hasCooldownExpiringNow(Deck deck) {
        for (SlotState state : deck.slots()) {
            if (state.isCooldown() && state.remainingTicks() <= 1) {
                return true;
            }
        }
        return false;
    }

    /**
     * 该干员最后一次被记录到的方块位置；从未记录、或已离场清掉时返回 {@code null}。
     *
     * <p>撤退（{@code DeployService#retreat}）与槽位核对都要它：区块卸载之后
     * {@code level.getEntity(id)} 一样返回 {@code null}，把"没加载"当成"已经没了"
     * 会白退款、还让一个其实仍站在原地的干员被重复部署。
     */
    @Nullable
    public BlockPos operatorLastKnownPos(@Nullable UUID operatorId) {
        return record.slotPosition(operatorId);
    }

    /**
     * 干员离场：回收它占用的槽位并启动再部署冷却（死亡 / 被移除 / 追踪丢失 / 主动撤退四条路统一走这里，
     * 决策 E9）。{@code public} 是给同包的 {@code DeployService.retreat} 用的——撤退要先 discard 再回收槽位，
     * 而"进冷却"这条规则只能有这一份实现。
     *
     * <p>冷却时长在**离场这一刻**从该槽位的干员定义读出（决策 E1），之后改卡组不影响已在转的冷却。
     * 查不到槽位就直接返回——后门部署的干员不占槽位，它离场时不该冷却任何东西。
     */
    public void releaseSlotOf(UUID operatorId) {
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            Deck deck = entry.getValue();
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                SlotState state = deck.slotState(slot);
                if (!state.isOnField() || !operatorId.equals(state.entityId())) {
                    continue;
                }
                DeckRules.onOperatorLeft(deck, slot, redeployCooldownOf(deck.defIdAt(slot)));
                // 离场即作废位置记录：它只用来回答"这个干员还在不在原来那片地方"，
                // 留着它会让下一次判定把一个早已离场的干员当成"实体还在、只是区块没加载"
                record.forgetSlotPosition(operatorId);
                registry.markDirty();
                // 槽位进 COOLDOWN 是结构性变化：立刻推，UI 上的倒计时从这一刻开始走
                pushDeckStateTo(entry.getKey());
                return;
            }
        }
    }

    /** 槽位干员的再部署冷却；定义查不到（未知/被删干员）时兜底并告警，免得槽位卡死（B-1）。 */
    private static int redeployCooldownOf(String defId) {
        OperatorDefinition definition = Definitions.operator(defId).orElse(null);
        if (definition == null) {
            AnnihilationProtocolMod.LOGGER.warn("[AP] 槽位干员 {} 没有定义，再部署冷却回落到 {} tick",
                    defId, FALLBACK_REDEPLOY_COOLDOWN_TICKS);
            return FALLBACK_REDEPLOY_COOLDOWN_TICKS;
        }
        return definition.redeployCooldownTicks();
    }

    /**
     * 接管窗口结束后按实体 UUID 核对槽位：**只有判定为"确实离场"的槽位才降级**（B-4）。
     *
     * <p>判据唯一出处是 {@link SlotTrackingRules#evaluate}，它把"实体的区块还没加载"与"实体真的没了"分开。
     * 旧写法是裸的 {@code !trackedOperators.containsKey(id)}：而 {@code trackedOperators} 里只有**已加载区块**
     * 的实体，于是 PAUSED 的关卡在没人进维度时（区块全没加载）会把所有 ON_FIELD 槽位当场降级成冷却 ——
     * 玩家回来时干员还站在场上，槽位却已经作废。
     *
     * <p>{@code getChunkNow} 只查已加载、**不触发加载**：这里要问的正是"我此刻能不能看见那个位置"，
     * 一旦触发加载，PAUSED 的关卡就会被这里顺手把整个世界拉活。
     *
     * @return 是否有槽位状态发生变化（调用方据此标脏）
     */
    private boolean reconcileSlotsWithTracking() {
        boolean changed = false;
        int unknown = 0;
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            Deck deck = entry.getValue();
            boolean deckChanged = false;
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                SlotState state = deck.slotState(slot);
                UUID entityId = state.entityId();
                boolean entityTracked = entityId != null && trackedOperators.containsKey(entityId);
                BlockPos lastKnown = record.slotPosition(entityId);
                boolean chunkLoaded = lastKnown != null
                        && level.getChunkSource().getChunkNow(
                                SectionPos.blockToSectionCoord(lastKnown.getX()),
                                SectionPos.blockToSectionCoord(lastKnown.getZ())) != null;
                if (state.isOnField() && !entityTracked && lastKnown == null) {
                    // 没有位置记录 ⇒ 无从区分离场与"区块还没加载"，只能按 UNKNOWN 处理（不动槽位），
                    // 但必须留一条日志，否则"这关又降级不了"会变成没人知道的静默行为
                    AnnihilationProtocolMod.LOGGER.warn(
                            "[AP] 关卡 {} 的槽位（干员 {}）没有最后已知位置，跳过核对：无法区分离场与区块未加载，保持原状",
                            record.name(), entityId);
                }
                switch (SlotTrackingRules.evaluate(state.isOnField(), entityTracked, chunkLoaded)) {
                    case LEFT -> {
                        DeckRules.onOperatorLeft(deck, slot, redeployCooldownOf(deck.defIdAt(slot)));
                        // 位置记录随离场作废（与 releaseSlotOf 同一口径）
                        record.forgetSlotPosition(entityId);
                        // 对账判定 LEFT 也是离场：技能状态不能留给下一次部署。
                        clearSkillState(entityId);
                        deckChanged = true;
                    }
                    case UNKNOWN -> unknown++;
                    case KEEP -> {
                    }
                }
            }
            if (deckChanged) {
                changed = true;
                // 这一份卡组确实有槽位掉回冷却：结构性变化，立即推（reconcile 只在接管窗口结束时跑一次）
                pushDeckStateTo(entry.getKey());
            }
        }
        if (unknown > 0) {
            AnnihilationProtocolMod.LOGGER.info(
                    "[AP] 关卡 {} 核对槽位：{} 个槽位因实体所在区块未加载而无法判定，本轮保持原状（等区块加载后再核）",
                    record.name(), unknown);
        }
        return changed;
    }

    /** 全部槽位回 READY、冷却清零；**卡组内容保留**（B-5）。reset 与"降级到非活跃状态"共用。 */
    private void clearAllSlotStates() {
        // 槽位全部复位 ⇒ 最后已知位置探针也全部作废；不清会随每次换局缓慢累积。
        record.clearSlotPositions();
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            DeckRules.resetSlots(entry.getValue());
            // 一并对齐回 READY 同样是结构性变化（在场/冷却全部失效）：整组镜像必须立刻跟上。
            // 这里必须显式推——reset 之后没有 COOLDOWN 槽位，冷却期的节流补推根本不会发。
            pushDeckStateTo(entry.getKey());
        }
    }

    private int intervalOrDefault() {
        return record.interval() > 0 ? record.interval() : Config.spawnIntervalTicks;
    }

    private List<UUID> onlinePlayerIds() {
        List<UUID> ids = new ArrayList<>();
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            ids.add(player.getUUID());
        }
        return ids;
    }

    /** 当前在战斗维度内的玩家：技能选择命令只在这个范围内可达。 */
    private List<UUID> presentPlayerIds() {
        List<UUID> ids = new ArrayList<>();
        for (ServerPlayer player : level.players()) {
            ids.add(player.getUUID());
        }
        return ids;
    }

    public Snapshot snapshot() {
        // 波次进度取的是两份不同来源的真值：已触发数来自本局进度（firedWaves），总数来自关卡配置（waves）。
        // 两者都可能是 0（老式按数量驱动的关卡没有波次表），客户端据此决定画不画这一行。
        int wavesFired = record.firedWaves().size();
        int wavesTotal = record.definition().waves().waves().size();
        return new Snapshot(record.state(), record.gateHp(), record.gateMaxHp(), record.remaining(), record.alive(),
                wavesFired, wavesTotal);
    }

    public void sendSnapshotTo(ServerPlayer player) {
        SnapshotBroadcaster.sendTo(player, snapshot());
    }

    private void flushSnapshot(boolean force) {
        Snapshot current = snapshot();
        if (!force && current.equals(lastSent)) {
            return;
        }
        if (!force && snapshotCooldown > 0) {
            return;
        }
        lastSent = current;
        snapshotCooldown = SNAPSHOT_INTERVAL_TICKS;
        SnapshotBroadcaster.broadcast(level, current);
    }
}
