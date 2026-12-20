package org.lingZero.battle;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;

/**
 * 一个结构任务（清理 / 填充）的**纯状态**：模式、**清理盒子**、**填充盒子**、
 * 三条段游标（清理写、填充写、校验）与完成情况。
 *
 * <p>**两个盒子不能合并成一个**：清理要覆盖「记录里的旧盒子 ∪ 新盒子」（旧残骸不许留在新盒子之外），
 * 而填充与逐格校验只按新盒子（结构文件的尺寸）。合成一个盒子，两种语义必然有一种是错的 ——
 * 取新盒子就漏清旧残骸，取并集就按错的尺寸填（结构对不上、越界）。
 *
 * <p>**这里不碰世界**：真正改方块、挪实体、清计划刻的代码在 {@code runtime.StructureTask}。
 * 拆开的理由只有一个但很硬 —— {@code battle} 能被裸 JVM 的 {@code /ap selftest} 覆盖，
 * 而"每 tick 该处理第几段""任务互斥""填充能不能开始""校验走到哪了"全是可测的纯逻辑；
 * 世界那一半不可测，就该薄。
 *
 * <p>**两种模式共用同一个状态机**：{@link Mode#CLEAR} 走到指纹校验就结束；
 * {@link Mode#FILL} 要**先清后填**（清理 → 填充 → 逐格比对）。分叉的唯一判据是
 * {@link #canEnterFill()} —— 清理没跑完或失败过就绝不允许进填充。
 */
public final class StructureJob {
    /**
     * VERIFY 阶段「删了还在」允许出现的次数：连续这么多次仍发现实体才判失败。
     * 中间只要有一次干净就立刻清零 —— 收敛是目的，卡住只是最后的兜底。
     */
    public static final int VERIFY_ENTITY_ATTEMPTS = 3;

    /** 任务模式。两种都已实现；单任务闸（{@link #canStart}）对它们一视同仁。 */
    public enum Mode {
        /** 把盒子清成空气。 */
        CLEAR,
        /** 先清后填：清干净再把结构写进去，最后逐格比对。 */
        FILL;

        /** 本模式是否已经实现（CLEAR 与 FILL 都已是真实路径）。 */
        public boolean isImplemented() {
            return this == CLEAR || this == FILL;
        }
    }

    /**
     * 一次 VERIFY 实体检查的结论。**每次进入 VERIFY 都重新算一次**：
     * 「盒内还有东西」不等于「清不干净」—— 只有「先删一遍之后还在」反复出现才算。
     */
    public enum EntityCheck {
        /** 盒内已经干净（这一次删干净了）：计入通过，重试计数清零。 */
        CLEAN,
        /** 这一次仍有删不掉的实体，但还没到上限：下一 tick 再挪玩家、再删、再查。 */
        RETRY,
        /** 连续 {@link StructureJob#VERIFY_ENTITY_ATTEMPTS} 次都删不掉：判失败，格子停在 CLEANING。 */
        GIVE_UP
    }

    private final Mode mode;
    /** 清理盒子：CLEAR 用调用方给的那个盒子；FILL 用「记录里的旧盒子 ∪ 新盒子」。 */
    private final BuildBox clearBox;
    /** 填充 / 填充校验盒子：结构文件的尺寸（FILL）；CLEAR 模式下与 {@link #clearBox} 是同一个。 */
    private final BuildBox fillBox;
    private final SectionCursor writeCursor;
    private final SectionCursor fillCursor;
    private final SectionCursor verifyCursor;
    @Nullable
    private String failure;
    private boolean verified;
    /** VERIFY 阶段连续「已先删一遍、盒内仍有实体」的次数。 */
    private int entityStrikes;
    /** FILL：真正写下去的方块格数（累计）。 */
    private int filledBlocks;
    /** FILL：跳过的空气格数（清理后本来就是空气，写了也是同一个结果）。 */
    private int skippedAirBlocks;

    /**
     * @param sectionsPerTick 每 tick 的区块段预算（来自 {@code Config}）
     * @param minBuildHeight  世界可建造高度下界（含），用于把盒子裁到世界内
     * @param maxBuildHeight  **排他**上界（原版口径），内部按 {@code maxBuildHeight - 1} 裁剪
     */
    public StructureJob(Mode mode, BuildBox box, int sectionsPerTick, int minBuildHeight, int maxBuildHeight) {
        this(mode, box, box, sectionsPerTick, minBuildHeight, maxBuildHeight);
    }

    /**
     * **双盒子形态**（FILL 专用）：**清理用 {@code clearBox}，填充与填充校验用 {@code fillBox}**。
     *
     * <p>两者不是同一个正是 {@code /ap level build} 的正确语义：清理取「记录里的旧盒子 ∪ 新盒子」
     * （旧残骸不许留在新盒子之外），填充与逐格校验只按新盒子（结构文件的尺寸）。
     *
     * <p>三条游标各自绑在它真正会遍历的那个盒子上 —— 游标与遍历范围必须是同一个盒子，
     * 否则"第 n 段"会指到另一个盒子的坐标里，清的和填的就不是同一片地了。
     *
     * @param clearBox 清理范围（{@link BuildBox#union} 的产物）
     * @param fillBox  填充范围（必须与结构文件同尺寸，由 {@code runtime.StructureTask} 兜底校验）
     */
    public StructureJob(Mode mode, BuildBox clearBox, BuildBox fillBox, int sectionsPerTick,
            int minBuildHeight, int maxBuildHeight) {
        this.mode = Objects.requireNonNull(mode, "mode");
        this.clearBox = Objects.requireNonNull(clearBox, "clearBox");
        this.fillBox = Objects.requireNonNull(fillBox, "fillBox");
        int maxAllowedY = maxBuildHeight - 1;
        this.writeCursor = new SectionCursor(clearBox, sectionsPerTick, minBuildHeight, maxAllowedY);
        this.fillCursor = new SectionCursor(fillBox, sectionsPerTick, minBuildHeight, maxAllowedY);
        // 校验游标查的是"刚被写过的那一片"：CLEAR 的指纹查的是刚清过的 clearBox，
        // FILL 的 VERIFY_FILL 查的是刚填的 fillBox（CLEAR 下两者相等，所以这条三目永远不会分叉）
        this.verifyCursor = new SectionCursor(mode == Mode.CLEAR ? clearBox : fillBox,
                sectionsPerTick, minBuildHeight, maxAllowedY);
    }

    public Mode mode() {
        return mode;
    }

    /** 清理盒子：清理相关的每一步（挪玩家 / 删实体 / 清方块 / 清计划刻 / 指纹）都按它。 */
    public BuildBox clearBox() {
        return clearBox;
    }

    /** 填充与填充校验的盒子（结构文件的尺寸）。CLEAR 模式下与 {@link #clearBox()} 相同。 */
    public BuildBox fillBox() {
        return fillBox;
    }

    /** 方块写入用的游标。 */
    public SectionCursor writeCursor() {
        return writeCursor;
    }

    /** 填充写入用的游标（与清理写**独立**：两个阶段各扫一遍盒子，不能共用一个进度）。 */
    public SectionCursor fillCursor() {
        return fillCursor;
    }

    /** 校验用的游标（与两条写游标都**独立**：校验必须从头扫一遍，不能复用写入的进度）。 */
    public SectionCursor verifyCursor() {
        return verifyCursor;
    }

    public int totalSections() {
        return writeCursor.total();
    }

    public int processedSections() {
        return writeCursor.processed();
    }

    /** 清理进度百分比（0..100）。指纹校验不计入进度 —— 它不产出世界状态，只证明前面做对了。 */
    public int percent() {
        return writeCursor.percent();
    }

    public boolean writesDone() {
        return writeCursor.isDone();
    }

    public boolean verifyDone() {
        return verifyCursor.isDone();
    }

    public boolean fillDone() {
        return fillCursor.isDone();
    }

    /** 填充进度百分比（0..100）。清理与填充是两段独立的进度，不合并成一个数。 */
    public int fillPercent() {
        return fillCursor.percent();
    }

    public boolean isFill() {
        return mode == Mode.FILL;
    }

    /** 到目前为止真正写下去的方块格数（FILL）。 */
    public int filledBlocks() {
        return filledBlocks;
    }

    /** 到目前为止跳过的空气格数（FILL）。 */
    public int skippedAirBlocks() {
        return skippedAirBlocks;
    }

    /**
     * 累计一个填充批次的写入量（纯计数，不碰世界）。
     *
     * @param written 真正写了方块的格数（结构里的非空气格）
     * @param skipped 跳过的空气格数（负数按 0 处理，不让一个坏参数把统计搅乱）
     */
    public void recordFillProgress(int written, int skipped) {
        filledBlocks += Math.max(0, written);
        skippedAirBlocks += Math.max(0, skipped);
    }

    /**
     * **能不能进入填充阶段** —— FILL 模式下"先清后填"的唯一切换判据（纯状态，可被 selftest 断言）。
     *
     * <p>三个条件缺一不可：模式是 FILL、清理**没失败过**、清理游标**已走完**。
     *
     * <p>为什么失败后绝不允许继续填：在没清干净的盒子上继续填，结果是一份"看起来摆上了、
     * 实际混着旧残骸"的世界，而且回显是成功 —— 这种失败比直接报错危险得多。
     * {@code runtime.StructureTask} 在 CLEAR_SCHEDULED_TICKS 之后只认这一个判据。
     */
    public boolean canEnterFill() {
        return isFill() && !failed() && writesDone();
    }

    /** 指纹校验是否**通过**（{@link #markVerified()} 之后、且实体检查是干净的才为真）。 */
    public boolean verifyPassed() {
        return verified && failure == null && entityStrikes == 0;
    }

    /** 到目前为止连续多少次「先删一遍之后盒内仍有实体」。 */
    public int entityStrikes() {
        return entityStrikes;
    }

    /**
     * 记一次 VERIFY 的实体检查结果，并给出下一步（收敛的三态）。
     *
     * <p>调用方必须在**先执行完「挪玩家 + 删实体」之后**才调它：传进来的是「删过一遍还剩下几个」，
     * 所以「还有剩」才意味着真删不掉，而不是「刚好有东西路过」。
     *
     * @param remainingAfterRemoval 本次删除之后盒内仍剩下的非玩家实体数
     */
    public EntityCheck recordEntityCheck(int remainingAfterRemoval) {
        if (remainingAfterRemoval <= 0) {
            entityStrikes = 0;
            return EntityCheck.CLEAN;
        }
        entityStrikes = Math.min(entityStrikes + 1, VERIFY_ENTITY_ATTEMPTS);
        return entityStrikes >= VERIFY_ENTITY_ATTEMPTS ? EntityCheck.GIVE_UP : EntityCheck.RETRY;
    }

    /** 指纹校验全部通过：调用方据此决定是否释放格子（这是"能放回 FREE 了"的唯一凭据）。 */
    public void markVerified() {
        this.verified = true;
    }

    /**
     * 记一次失败（指纹不通过 / 世界读写异常）。**不自动释放格子**：
     * 失败意味着"这一格可能还有残留"，把它标成 FREE 再分配出去正是整个清理门禁要防的事。
     */
    public void fail(String reason) {
        if (failure == null) {
            failure = reason == null ? "未知原因" : reason;
        }
    }

    public boolean failed() {
        return failure != null;
    }

    @Nullable
    public String failure() {
        return failure;
    }

    /**
     * 任务是否已经走到终点（成功或失败都算终点）。
     *
     * <p>FILL 比 CLEAR 多一段：清理写完、填充写完、逐格校验也查完才算完 ——
     * 少任何一段都只说明"还没做完"，不是"做完了"。
     */
    public boolean finished() {
        if (failed()) {
            return true;
        }
        if (!writesDone()) {
            return false;
        }
        if (isFill() && !fillDone()) {
            return false;
        }
        return verifyDone();
    }

    /**
     * **单任务闸**：同一时刻只允许一个结构任务。规则只有这一处，会话与自测都调它，
     * 免得"会话里判一次、命令里再判一次"然后有一天分叉。
     *
     * @param running   当前在跑的任务（{@code null} = 空闲）
     * @param requested 想启动的任务模式
     * @return 是否允许启动
     */
    public static boolean canStart(@Nullable StructureJob running, Mode requested) {
        return running == null && requested != null && requested.isImplemented();
    }

    /**
     * 填充目标的 **origin 解析规则**（纯函数，全项目唯一判定点）：
     * 显式坐标优先；否则用记录里 {@code buildBox} 的 origin —— 即"这一关原本占用的那块地"；
     * 两者都没有就返回 {@code null}，调用方必须报错要求显式给坐标。
     *
     * <p>**不许猜**：拿玩家脚下 / 结构文件 / 上次清理的落点去顶替，会让一条命令把结构摆到没人
     * 打算过的位置，而清盒、填盒、校验全都按那个错位置跑，回显还是成功。
     *
     * @param recorded  记录里已持久化的盒子（{@code null} = 没有）
     * @param requested 命令显式传入的 origin（{@code null} = 没传）
     */
    @Nullable
    public static BlockPos resolveOrigin(@Nullable BuildBox recorded, @Nullable BlockPos requested) {
        if (requested != null) {
            return requested.immutable();
        }
        return recorded == null ? null : recorded.origin();
    }

    /**
     * 任务结束之后记录里 {@code buildBox} 应当变成什么 —— **「清理清空、填充收窄、失败保持」的唯一出处**
     * （纯函数，可被 {@code /ap selftest} 覆盖）。
     *
     * <ul>
     *   <li><b>CLEAR 成功</b> → {@code null}（没有盒子）：整盒已指纹校验通过、清成空气，
     *       <b>已清空的盒子不构成占用</b>，再拿它当"这一关占的地"就是错的。留着的实际后果有两条：
     *       {@code /ap level build} 的「旧盒子与新盒子不相接」闸会拿这片**空地**去挡新原点，
     *       而它给的提示恰恰是"先 {@code /ap level clear}"——那条命令清完之后盒子还在，提示就永远是假话，
     *       关卡于是**永远搬不到不相邻的原点**（只能手改存档）；此外结束态自动清理会反复去清一片空地。</li>
     *   <li><b>FILL 成功</b> → {@code fillBox}（新盒子）：清理已经把并集**全部清成空气**，旧区域不再需要跟踪
     *       —— 而新盒子里**确实还摆着结构**，所以要跟踪。记录若一直留着并集，就会随每次换位置无界增长
     *       —— 在 (0,0) 建一次、再去 (200,200) 建一次，并集覆盖整片，下次清理会去清一大片根本不属于这一关的地方。</li>
     *   <li><b>失败</b>（两种模式） → 原样返回 {@code recorded}：旧区域**没清干净**，
     *       收窄 / 清空都会把它永久留在记录之外，重跑 {@code clear} 再也清不到，重启也没得重试。</li>
     * </ul>
     *
     * @param mode      任务模式（决定成功之后还占不占世界范围）
     * @param recorded  记录里当前的盒子（{@code null} = 没有盒子）
     * @param fillBox   本次填充的盒子（新盒子，尺寸来自结构文件）
     * @param succeeded 任务是否成功结束
     */
    @Nullable
    public static BuildBox boxAfterFinish(Mode mode, @Nullable BuildBox recorded, BuildBox fillBox, boolean succeeded) {
        if (!succeeded) {
            return recorded;
        }
        return mode == Mode.CLEAR ? null : fillBox;
    }
}
