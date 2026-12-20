package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.battle.BuildBox;
import org.lingZero.battle.FillSource;
import org.lingZero.battle.SectionCursor;
import org.lingZero.battle.SpongeSchematic;
import org.lingZero.battle.StructureJob;

/**
 * 结构任务的**执行器**：`CLEAR`（把盒子清成空气）与 `FILL`（先清后填、再逐格比对）。
 * **这是本模组唯一会不可逆修改世界的地方。**
 *
 * <p><b>分帧</b>：每 tick 由 {@code BattleSession#tick()} 推进（**在 `advancesClock()` 之外** ——
 * 清理要能在 IDLE / VICTORY / DEFEAT 下跑），每 tick 最多处理 {@code Config.structureSectionsPerTick}
 * 个区块段。游标与预算的纯逻辑在 {@link SectionCursor}，可被裸 JVM 的 `/ap selftest` 覆盖。
 *
 * <p><b>顺序不可变</b>（任何一步对调都会造成不可逆的事故）：
 * <ol>
 *   <li>`buildBox` 已落盘（清理范围是「记录里的旧盒子 ∪ 新盒子」）—— 由 {@code BattleSession#beginFill}
 *       / {@code #beginClear} 在**构造本对象之前**完成；</li>
 *   <li>把盒内**玩家**挪出去（先上移到盒顶之上；盒顶上方没有空间时退回出生点，见 {@link #relocate}）；</li>
 *   <li>移除盒内**非玩家实体**（上一局的敌人/干员不该被埋进新地形里）；</li>
 *   <li>按区块段把盒子**清成空气**（多 tick）；</li>
 *   <li>清掉盒子范围内的**计划刻**（方块刻 + 流体刻）；</li>
 *   <li>**指纹校验**（CLEAR 到此结束）：盒内没有方块（**流体不算残留**，见 {@link #isClearedEnough}）/
 *       无方块实体 / 无实体。逐项实查，不信任"我刚写过所以肯定对"。</li>
 * </ol>
 *
 * <p><b>FILL = 先清后填</b>（{@code Temp/关卡填充清理_设计与实施计划.md} §4）：
 * 前四步与 CLEAR 完全一样，之后**不**做"盒内不得有方块"的指纹校验（马上就要写进去），而是走
 * 填充（多 tick，跳过空气格）→ 逐格与结构文件比对。为什么必须先清：只有清干净了，
 * "结构与现实逐格一致"才是可判定的；在混着旧残骸的盒子上填，结果是一份看起来摆上了、
 * 实际夹着上一关残余的世界，而且逐格校验还会通过（校验只比对结构里记录过的格子）。
 *
 * <p>**清理失败绝不进入填充**：切换判据只有 {@link StructureJob#canEnterFill()} 一处，
 * 失败 / 没跑完都返回 false。这条比"填充写错"危险得多 —— 写错看得见，没清干净看不出来。
 * **校验必须收敛**：清方块要花几秒到几十秒，这期间盒内会重新出现东西（玩家走回来、怪物死了掉物品、
 * 方块掉成掉落物）。所以每次进入 VERIFY 都**先再删一遍实体**再查，只有「删了还在」连续
 * {@link StructureJob#VERIFY_ENTITY_ATTEMPTS} 次才判失败。旧行为是「只查不删」，于是一次路过的
 * 掉落物就让指纹永远不过 —— 而失败按设计把格子钉死在 CLEANING（`/ap reset`、`/ap start` 都会被拒），
 * 等于这一关永久报废。收敛之后仍失败仍然卡住并报错，绝不静默通过。
 *
 * <p>只有指纹校验**全部通过**，调用方才允许把格子从 CLEANING 释放回 FREE（唯一出口是
 * {@code LevelRegistry#completeCleaning}）；不通过就到此为止并报告差异 —— 把"没清干净"的格子
 * 标成 FREE 再分配出去，正是整个清理门禁要防的事。
 *
 * <p><b>不做邻居更新</b>：写入用 {@code Block.UPDATE_CLIENTS}，与 {@code LevelStructures.place} 同口径
 * （不触发方块更新，但客户端同步与光照仍走原版路径）。
 */
public final class StructureTask {
    /** 任务的执行阶段，顺序即语义。 */
    public enum Step {
        MOVE_PLAYERS,
        REMOVE_ENTITIES,
        CLEAR_BLOCKS,
        CLEAR_SCHEDULED_TICKS,
        /** FILL：把结构写进**已经清空的**盒子（多 tick，空气格跳过）。 */
        FILL_BLOCKS,
        /** FILL：盒子逐格与结构文件比对（多 tick）。 */
        VERIFY_FILL,
        /** CLEAR：盒内不得有方块的指纹校验（多 tick，流体不算残留，见 {@link #isClearedEnough}）。 */
        VERIFY,
        /** 指纹全部通过。 */
        FINISHED,
        /** 任一环节失败（含指纹不通过、清理没过就要求填充）。 */
        FAILED
    }

    private static final BlockState AIR = Blocks.AIR.defaultBlockState();
    /** 挪玩家时在盒顶之上多留的格数：脚下要有一格余量，免得贴在天花板上。 */
    private static final int HEADROOM_ABOVE_BOX = 2;

    private final ServerLevel level;
    private final StructureJob job;
    /** 填充源；{@code null} = 只清理（CLEAR）。 */
    @Nullable
    private final LevelStructures.Loaded fill;
    private Step step = Step.MOVE_PLAYERS;
    /** 指纹校验里**只查一次**的那一项（方块实体）是否已经查过；实体那一项每 tick 都要重查。 */
    private boolean blockEntitiesChecked;
    @Nullable
    private String note;

    /**
     * CLEAR：只清理。填充盒子与清理盒子是同一个（没有结构源就没有第二种范围）。
     *
     * @param clearBox         要清空的盒子（调用方必须**先**把它写进 {@code LevelRecord} 并落盘）
     * @param sectionsPerTick  每 tick 的区块段预算（{@code Config.structureSectionsPerTick}）
     */
    public StructureTask(ServerLevel level, BuildBox clearBox, int sectionsPerTick) {
        this(level, clearBox, clearBox, sectionsPerTick, null);
    }

    /**
     * FILL：先清后填。
     *
     * @param clearBox 清理范围 = 「记录里的旧盒子 ∪ 新盒子」（见 {@code BattleSession#beginFill}）
     * @param fillBox  填充 / 填充校验范围 = 结构文件的尺寸；三边**必须**与结构一致，
     *                 否则"填进盒子"和"校验盒子"就是两套坐标
     *                 —— {@code LevelStructures.Loaded#boxAt} 造出来的盒子天然满足，这里只兜底
     * @param fill     结构源（{@code null} = 只清理 CLEAR）
     */
    public StructureTask(ServerLevel level, BuildBox clearBox, BuildBox fillBox, int sectionsPerTick,
            @Nullable LevelStructures.Loaded fill) {
        this.level = level;
        this.fill = fill;
        this.job = new StructureJob(fill == null ? StructureJob.Mode.CLEAR : StructureJob.Mode.FILL,
                clearBox, fillBox, sectionsPerTick, level.getMinBuildHeight(), level.getMaxBuildHeight());
        if (fill != null && !fillBox.size().equals(fill.source().size())) {
            // 尺寸不一致 → 立刻失败，而不是填了一半才在边界上抛越界（那时世界已经被改了）
            job.fail("填充盒子的尺寸与结构文件不一致（盒子 " + describeSize(fillBox.size())
                    + "，结构 " + describeSize(fill.source().size()) + "），拒绝填充");
        }
    }

    public StructureJob job() {
        return job;
    }

    public Step step() {
        return step;
    }

    public boolean finished() {
        return step == Step.FINISHED || step == Step.FAILED;
    }

    /** 是否**成功**结束（只有它才允许释放格子）。 */
    public boolean succeeded() {
        return step == Step.FINISHED;
    }

    @Nullable
    public String failure() {
        return job.failure();
    }

    /** 一行补充说明（挪了几个玩家 / 计划刻清了几条等），给日志与回显用。 */
    @Nullable
    public String note() {
        return note;
    }

    /**
     * 推进一个 tick。
     *
     * <p><b>整个方法体由这里统一兜底</b>：它跑在 {@code SessionEvents#onServerTick → session.tick()} 里，
     * 任何一步抛出的运行时异常都会穿透到 {@code MinecraftServer#tickServer} **直接崩服**，而且任务停在
     * 原步骤上——既不 {@code FAILED}、也不放格子，重启后只能靠持久化标记再排一次。所以异常一律在这里
     * 收口：记一条**带堆栈**的 ERROR（吞掉不记录等于没人知道世界被改到哪里），把任务判失成
     * {@link Step#FAILED}（失败 = 世界仍是半完成状态，保持标记，重启继续处理）。
     *
     * @return 是否已结束（{@link #succeeded()} 判定成功与否）
     */
    public boolean tick() {
        // 构造期就失败的任务（填充盒子的尺寸与结构文件不一致）：那时 step 还停在 MOVE_PLAYERS，
        // 照原样往下走会先把盒子里的玩家传送出去、再把盒内实体 discard() 掉 —— 两件都**不可逆**，
        // 而这一趟一个方块都不会写，回显却说"拒绝填充"。所以先在这里收口。
        if (job.failed()) {
            step = Step.FAILED;
            return true;
        }
        if (finished()) {
            return true;
        }
        try {
            return advance();
        } catch (RuntimeException error) {
            job.fail("结构任务执行异常：" + error);
            step = Step.FAILED;
            AnnihilationProtocolMod.LOGGER.error("[AP] 结构任务执行异常（模式 {}，清理盒子 {}），已标记失败并停止：{}",
                    job.mode(), job.clearBox(), error.toString(), error);
            return true;
        }
    }

    /** {@link #tick()} 的实体：异常由 {@link #tick()} 统一兜底，这里不做 try/catch。 */
    private boolean advance() {
        // ① 玩家先离开
        if (step == Step.MOVE_PLAYERS) {
            movePlayersOut();
            step = Step.REMOVE_ENTITIES;
        }
        // ② 再清实体
        if (step == Step.REMOVE_ENTITIES) {
            removeNonPlayerEntities();
            step = Step.CLEAR_BLOCKS;
        }
        // ③ 按段落清成空气（多 tick）
        if (step == Step.CLEAR_BLOCKS) {
            SectionCursor cursor = job.writeCursor();
            clearBatch(cursor, cursor.advance());
            if (job.failed()) {
                // **清理失败 = 任务到此为止，绝不进入 FILL_BLOCKS**（清空一半 / 某段异常都算）。
                // 在没清干净的盒子上继续填，结果是一份"看起来摆上了、实际混着上一关残骸"的世界，
                // 而且回显是成功 —— 这种失败比直接报错危险得多：结构里没记录过的格子，
                // 逐格校验根本看不到，所以"校验通过"也不再是"世界干净"的证据。
                step = Step.FAILED;
                return true;
            }
            if (job.writesDone()) {
                step = Step.CLEAR_SCHEDULED_TICKS;
            }
        }
        // ④ 计划刻（一次）
        if (step == Step.CLEAR_SCHEDULED_TICKS) {
            clearScheduledTicks();
            if (!isFill()) {
                step = Step.VERIFY;                 // CLEAR：现有行为，一个字节都不改
            } else if (!job.canEnterFill()) {
                // **FILL 与 CLEAR 的唯一分叉点，也是本刀最重要的一条门禁**：
                // 清理没跑完或失败过 → 立刻 FAILED，绝不填。理由同上（③ 的注释），
                // 而且这里比 ③ 更容易被误伤：清空游标已走完但中途失败过的任务，writesDone() 也是 true。
                job.fail("清理阶段未通过（已处理 " + job.processedSections() + "/" + job.totalSections()
                        + " 段），拒绝进入填充阶段");
                step = Step.FAILED;
                return true;
            } else {
                step = Step.FILL_BLOCKS;
            }
        }
        // ⑤ 填充（多 tick）—— 只有 FILL 能到这里
        if (step == Step.FILL_BLOCKS) {
            // 填充要跑几秒到几十秒：这期间玩家可能走回盒子里，被埋进刚写好的地形。
            // 每个 tick 都先清一遍（与 CLEAR 的 VERIFY 同一条理由：空间是共享的，一次清理不成立）
            movePlayersOut();
            removeNonPlayerEntities();
            SectionCursor cursor = job.fillCursor();
            fillBatch(cursor, cursor.advance());
            if (job.failed()) {
                step = Step.FAILED;
                return true;
            }
            if (job.fillDone()) {
                note = (note == null ? "" : note + "；") + "已写入 " + job.filledBlocks()
                        + " 格，跳过空气 " + job.skippedAirBlocks() + " 格";
                step = Step.VERIFY_FILL;
            }
        }
        // ⑥ 填充校验（多 tick）：盒子逐格与结构文件比对
        if (step == Step.VERIFY_FILL) {
            SectionCursor cursor = job.verifyCursor();
            verifyFillBatch(cursor, cursor.advance());
            if (job.failed()) {
                step = Step.FAILED;
                return true;
            }
            if (job.verifyDone()) {
                job.markVerified();
                step = Step.FINISHED;
            }
        }
        // ⑦ 指纹校验（CLEAR，多 tick，且必须**收敛**）
        if (step == Step.VERIFY) {
            // 清方块要花几秒到几十秒。这段时间里盒内完全可能又冒出东西来：玩家走回来、怪物窒息/日晒死了
            // 掉物品、方块掉落物被刷出来……所以**每次**进来都重做一遍「挪玩家 + 删实体」再查。
            // 只查不删是错的：一次路过的掉落物会让指纹永远不过，而失败按设计把格子钉死在 CLEANING，
            // 等于「偶然掉了个东西 = 这一关永久报废」。先尽力删，删了还在（同一 tick 反复出现）才判失败。
            movePlayersOut();
            removeNonPlayerEntities();
            if (!blockEntitiesChecked) {
                // 方块实体不会凭空出现（服务端 setBlock 的残留只在清方块那一刻产生），查一次就够
                checkBlockEntities();
                blockEntitiesChecked = true;
            }
            boolean entitiesClean = true;
            if (!job.failed()) {
                List<? extends Entity> left = nonPlayerEntities();
                StructureJob.EntityCheck check = job.recordEntityCheck(left.size());
                entitiesClean = check == StructureJob.EntityCheck.CLEAN;
                if (check == StructureJob.EntityCheck.GIVE_UP) {
                    Entity first = left.get(0);
                    job.fail("指纹不通过：盒内连续 " + job.entityStrikes() + " 次（每次都已尝试移除）仍有 "
                            + left.size() + " 个实体，例如 " + first.getType() + " @ " + first.blockPosition());
                } else if (check == StructureJob.EntityCheck.RETRY) {
                    AnnihilationProtocolMod.LOGGER.info("[AP] 清理盒子 {}：指纹复检仍有 {} 个实体，已再删一遍（第 {}/{} 次）",
                            job.clearBox(), left.size(), job.entityStrikes(), StructureJob.VERIFY_ENTITY_ATTEMPTS);
                    note = (note == null ? "" : note + "；") + "指纹复检第 " + job.entityStrikes() + " 次仍有实体，已再删一遍";
                }
            }
            if (!job.failed()) {
                SectionCursor cursor = job.verifyCursor();
                verifyBatch(cursor, cursor.advance());
            }
            if (job.failed()) {
                step = Step.FAILED;
                return true;
            }
            // 段扫完还不够：这一 tick 的实体检查必须也是干净的（RETRY 状态下不许收工）
            if (job.verifyDone() && entitiesClean) {
                job.markVerified();
                step = Step.FINISHED;
            }
        }
        return finished();
    }

    // ------------------------------------------------------------------ ① 玩家

    private void movePlayersOut() {
        AABB area = area();
        int moved = 0;
        for (ServerPlayer player : List.copyOf(level.players())) {
            if (!area.intersects(player.getBoundingBox())) {
                continue;
            }
            relocate(player);
            moved++;
        }
        if (moved > 0) {
            // 追加而不是赋值：同一次成功里可能已经写过"已清计划刻…"等结论，覆盖掉就只剩最后一句
            note = (note == null ? "" : note + "；") + "挪出玩家 " + moved + " 名";
            AnnihilationProtocolMod.LOGGER.info("[AP] 清理盒子 {}：把 {} 名玩家挪出盒外", job.clearBox(), moved);
        }
    }

    /**
     * 把一名玩家挪到盒外。
     *
     * <p>三档，按"离原位最近"排序：
     * <ol>
     *   <li>**正上方**（盒顶 + {@value #HEADROOM_ABOVE_BOX} 格，保留原 x/z）—— 最不意外，
     *       玩家看得见自己刚才站的地方被清空；</li>
     *   <li>盒顶上方**没有空间**（盒子贴到世界顶部）→ 该维度的世界出生点；</li>
     *   <li>出生点**也在盒子里** → 主世界出生点（跨维度）。这一档几乎不会触发，
     *       但"挪不出去"必须有确定的落点，不能让玩家留在马上要变成空气的位置。</li>
     * </ol>
     * 落点之后清零速度与坠落距离：刚清空的盒子是空气，玩家可能直接往下坠，这一下不该吃伤害。
     */
    private void relocate(ServerPlayer player) {
        // 清理盒子（并集）：玩家站在"旧残骸那一半"里同样要被挪出去，那里马上也要变成空气
        BuildBox box = job.clearBox();
        double targetY = box.maxY() + HEADROOM_ABOVE_BOX;
        // getMaxBuildHeight() 是**排他**上界：可站的最高格是 maxBuildHeight - 1，
        // 人高约 2 格，所以脚部坐标 <= maxBuildHeight - 2 才算"盒子上方真的能站人"
        if (targetY <= level.getMaxBuildHeight() - 2) {
            player.teleportTo(player.getX(), targetY, player.getZ());
            settle(player);
            return;
        }
        BlockPos spawn = level.getSharedSpawnPos();
        if (!box.contains(spawn)) {
            player.teleportTo(level, spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5,
                    player.getYRot(), player.getXRot());
            settle(player);
            return;
        }
        ServerLevel overworld = level.getServer().overworld();
        BlockPos overworldSpawn = overworld.getSharedSpawnPos();
        AnnihilationProtocolMod.LOGGER.warn("[AP] 盒子 {} 顶到世界高度上限，且维度出生点 {} 在盒内：把玩家 {} 送回主世界出生点 {}",
                box, spawn, player.getName().getString(), overworldSpawn);
        player.teleportTo(overworld, overworldSpawn.getX() + 0.5, overworldSpawn.getY(), overworldSpawn.getZ() + 0.5,
                player.getYRot(), player.getXRot());
        settle(player);
    }

    private static void settle(ServerPlayer player) {
        player.setDeltaMovement(Vec3.ZERO);
        player.resetFallDistance();
    }

    // ------------------------------------------------------------------ ② 实体

    private void removeNonPlayerEntities() {
        AABB area = area();
        List<Entity> victims = List.copyOf(level.getEntities(EntityTypeTest.forClass(Entity.class),
                entity -> !entity.isRemoved()
                        && !(entity instanceof ServerPlayer)
                        && area.intersects(entity.getBoundingBox())));
        for (Entity entity : victims) {
            entity.discard();
        }
        if (!victims.isEmpty()) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 清理盒子 {}：移除盒内非玩家实体 {} 个", job.clearBox(), victims.size());
        }
    }

    // ------------------------------------------------------------------ ③ 方块

    private void clearBatch(SectionCursor cursor, SectionCursor.Batch batch) {
        for (int index = batch.from(); index < batch.to(); index++) {
            if (job.failed()) {
                return;
            }
            try {
                clearSection(cursor, index);
            } catch (RuntimeException error) {
                job.fail("清空第 " + index + " 段时异常：" + error);
            }
        }
    }

    /** 清一段：只处理"盒子 ∩ 这一段 ∩ 世界高度"的交集，空气格直接跳过（大盒子基本都是空气）。 */
    private void clearSection(SectionCursor cursor, int index) {
        BuildBox box = job.clearBox();
        BlockPos sectionOrigin = cursor.sectionOrigin(index);
        int sectionX = SectionPos.blockToSectionCoord(sectionOrigin.getX());
        int sectionY = cursor.sectionYOf(index);
        int sectionZ = SectionPos.blockToSectionCoord(sectionOrigin.getZ());
        LevelChunk chunk = level.getChunk(sectionX, sectionZ);
        LevelChunkSection section = section(chunk, sectionY);
        // 残留方块实体**每次都要扫**，且**不受**下面的方块循环影响：整段全空气时方块循环什么都不会做，
        // 但"位置已经是空气、方块实体还挂在那里"恰恰是服务端 setBlock 的默认行为留下的残骸
        //（`/ap level place` 拿空气覆盖箱子之类），指纹第 2 项会一直判它失败 → structureDirty 恒为 true
        // → 开局与重置全被拒。所以这里**不再**因为 {@code section.hasOnlyAir()} 提前返回：
        // 那一跳把盒内的残留方块实体一起跳过了。空段的方块循环代价只是几次数组读，不值得为它丢掉一致性。
        clearResidualBlockEntities(chunk, box);
        if (section == null) {
            // 段落在世界高度之外：方块无从读取（上面的残留方块实体已经按盒子清掉了）
            return;
        }
        int[] xs = intersection(box.minX(), box.maxX(), SectionPos.sectionToBlockCoord(sectionX));
        int[] ys = intersection(cursor.minY(), cursor.maxY(), SectionPos.sectionToBlockCoord(sectionY));
        int[] zs = intersection(box.minZ(), box.maxZ(), SectionPos.sectionToBlockCoord(sectionZ));
        int cleared = 0;
        for (int y = ys[0]; y <= ys[1]; y++) {
            for (int z = zs[0]; z <= zs[1]; z++) {
                for (int x = xs[0]; x <= xs[1]; x++) {
                    // 段内坐标：& 15 对负坐标同样成立（-1 & 15 == 15）
                    BlockState state = section.getBlockState(x & 15, y & 15, z & 15);
                    if (state.isAir()) {
                        continue;
                    }
                    boolean hadBlockEntity = state.hasBlockEntity();
                    level.setBlock(new BlockPos(x, y, z), AIR, Block.UPDATE_CLIENTS);
                    // 服务端 setBlock 不会替我们删方块实体（LevelChunk.setBlockState 只在客户端删），
                    // 所以这里必须显式删；否则盒子里会留下一批"没有方块、却还在 tick 的箱子/刷怪笼"。
                    if (hadBlockEntity || level.getBlockEntity(new BlockPos(x, y, z)) != null) {
                        level.removeBlockEntity(new BlockPos(x, y, z));
                    }
                    cleared++;
                }
            }
        }
        if (cleared > 0) {
            chunk.setUnsaved(true);
        }
    }

    // ------------------------------------------------------------------ ④ 计划刻

    /**
     * 清盒子范围内的计划刻（方块刻 + 流体刻）。
     *
     * <p><b>API 存在性已核实</b>：{@code LevelTicks#clearArea(BoundingBox)} 是 public
     * （{@code javap net.minecraft.world.ticks.LevelTicks} 可见），{@code ServerLevel#getBlockTicks()}
     * 与 {@code #getFluidTicks()} 也都返回 {@code LevelTicks<T>}。所以这里是真的清了，
     * 不是"假装清了"：不清的话，上一关留下的 20 tick 后触发的红石/流体计划刻会在清空的空气里
     * 重新长出东西来。
     *
     * <p>注意 {@code clearArea} 只作用于**已加载区块**里的计划刻容器，与本任务的方块清理范围
     * （同样先 {@code getChunk} 同步加载）一致。
     */
    private void clearScheduledTicks() {
        BuildBox box = job.clearBox();
        BoundingBox area = BoundingBox.fromCorners(
                new Vec3i(box.minX(), box.minY(), box.minZ()),
                new Vec3i(box.maxX(), box.maxY(), box.maxZ()));
        level.getBlockTicks().clearArea(area);
        level.getFluidTicks().clearArea(area);
        note = (note == null ? "" : note + "；") + "已清计划刻（方块刻 + 流体刻）";
    }

    // ------------------------------------------------------------------ ⑤ 填充

    /**
     * 把结构写进盒子（多 tick，每 tick 至多 {@code Config.structureSectionsPerTick} 段）。
     *
     * <p>**只写非空气格**：清理阶段已经把整盒清成空气，结构里的空气格"不写就是对的"，
     * 跳过它们不改变逐格结果，却把写入量从"盒子体积"降到"非空气方块数"
     * （{@code 300×2×300} 里只有 9 个方块的盒子，写入量差两个数量级）。
     */
    private void fillBatch(SectionCursor cursor, SectionCursor.Batch batch) {
        for (int index = batch.from(); index < batch.to(); index++) {
            if (job.failed()) {
                return;
            }
            try {
                fillSection(cursor, index);
            } catch (RuntimeException error) {
                job.fail("填充第 " + index + " 段时异常：" + error);
            }
        }
    }

    /** 填一段：只处理"盒子 ∩ 这一段 ∩ 世界高度"的交集，与清理由同一套裁剪算式。 */
    private void fillSection(SectionCursor cursor, int index) {
        LevelStructures.Loaded loaded = fill;
        if (loaded == null) {
            job.fail("填充阶段缺少结构源（内部错误）");
            return;
        }
        // **填充盒子（新盒子）**：结构按它自己的尺寸写进去，相对坐标也从它的最小角起算。
        // 拿清理盒子（并集）来填，relX/relY/relZ 会整体偏移 —— 结构就写到别的地方去了。
        BuildBox box = job.fillBox();
        BlockPos sectionOrigin = cursor.sectionOrigin(index);
        int sectionX = SectionPos.blockToSectionCoord(sectionOrigin.getX());
        int sectionY = cursor.sectionYOf(index);
        int sectionZ = SectionPos.blockToSectionCoord(sectionOrigin.getZ());
        LevelChunk chunk = level.getChunk(sectionX, sectionZ);
        int[] xs = intersection(box.minX(), box.maxX(), SectionPos.sectionToBlockCoord(sectionX));
        int[] ys = intersection(cursor.minY(), cursor.maxY(), SectionPos.sectionToBlockCoord(sectionY));
        int[] zs = intersection(box.minZ(), box.maxZ(), SectionPos.sectionToBlockCoord(sectionZ));
        FillSource source = loaded.source();
        int written = 0;
        int skipped = 0;
        for (int y = ys[0]; y <= ys[1]; y++) {
            for (int z = zs[0]; z <= zs[1]; z++) {
                for (int x = xs[0]; x <= xs[1]; x++) {
                    // 相对坐标 = 目标坐标 - 盒子最小角（结构与盒子同尺寸，构造函数已兜住）
                    int relX = x - box.minX();
                    int relY = y - box.minY();
                    int relZ = z - box.minZ();
                    if (source.isAirAt(relX, relY, relZ)) {
                        skipped++;
                        continue;
                    }
                    BlockPos pos = new BlockPos(x, y, z);
                    // 与 LevelStructures.place 同口径：UPDATE_CLIENTS，不做邻居更新
                    level.setBlock(pos, loaded.palette().get(source.paletteIndexAt(relX, relY, relZ)),
                            Block.UPDATE_CLIENTS);
                    restoreBlockEntity(loaded, pos, relX, relY, relZ);
                    written++;
                    if (job.failed()) {
                        return;     // 方块实体写不回去：立刻停手，别把剩下的格子也写成一堆空箱子
                    }
                }
            }
        }
        if (written > 0) {
            chunk.setUnsaved(true);
        }
        job.recordFillProgress(written, skipped);
    }

    /**
     * 把结构文件里的 block entity 负载写回**同一个位置**（箱子里的东西 / 告示牌的字 / 刷怪笼的配置）。
     *
     * <p>写法与原版 {@code StructureTemplate#placeInWorld} 一致：{@code setBlock} 之后
     * {@code getBlockEntity} 已经由世界按方块状态建好，再 {@code loadWithComponents} 灌负载。
     * 三个坐标键必须按**目标**坐标补齐 —— 负载里存的是相对坐标（见 {@code LevelStructures#toBlockEntity}），
     * 而结构可以摆到任何 origin，原样灌进去会让箱子带着上一处的绝对坐标。
     */
    private void restoreBlockEntity(LevelStructures.Loaded loaded, BlockPos pos, int relX, int relY, int relZ) {
        SpongeSchematic.BlockEntity frame = loaded.blockEntityAt(
                SpongeSchematic.indexOf(relX, relY, relZ, loaded.source().width(), loaded.source().length()));
        if (frame == null) {
            return;
        }
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null) {
            // 状态说这里有方块实体、世界却没建出来：宁可报错，也不要留一个"方块对了、内容丢了"的箱子
            job.fail("填充失败：位置 " + pos + " 应当有方块实体 " + frame.id() + "，但世界没有创建它");
            return;
        }
        CompoundTag nbt = frame.data().copy();
        nbt.putString("id", frame.id());
        nbt.putInt("x", pos.getX());
        nbt.putInt("y", pos.getY());
        nbt.putInt("z", pos.getZ());
        blockEntity.loadWithComponents(nbt, level.registryAccess());
        blockEntity.setChanged();
    }

    // ------------------------------------------------------------------ ⑥ 填充校验

    private void verifyFillBatch(SectionCursor cursor, SectionCursor.Batch batch) {
        for (int index = batch.from(); index < batch.to(); index++) {
            if (job.failed()) {
                return;
            }
            try {
                verifyFillSection(cursor, index);
            } catch (RuntimeException error) {
                job.fail("填充校验第 " + index + " 段时异常：" + error);
            }
        }
    }

    /**
     * 填充校验：盒子**逐格**与结构文件比对。两类位置都要查，缺一类就会漏掉一种事故：
     * <ul>
     *   <li>结构里<b>非空气</b>的位置：实际状态必须等于记录的状态（写漏、写错、被邻居改形都算失败）；</li>
     *   <li>结构里<b>空气</b>的位置：必须确实是「清干净」的 —— 空气或流体（{@link #isClearedEnough}：
     *       水 / 岩浆从盒外回灌，不由填充控制）。清理没做干净时只有这里能露出来
     *       （旧残骸若落在"结构里本来也是空气"的格位上，只看结构记录过的格子永远看不见）。</li>
     * </ul>
     * 失败只报**第一个**不符的位置：逐格列出上万个坐标既没人看，也会把聊天框刷爆。
     */
    private void verifyFillSection(SectionCursor cursor, int index) {
        LevelStructures.Loaded loaded = fill;
        if (loaded == null) {
            job.fail("填充校验缺少结构源（内部错误）");
            return;
        }
        // **填充盒子（新盒子）**：逐格比对的是"结构文件 vs 现实"，范围也只能是结构那个盒子
        BuildBox box = job.fillBox();
        BlockPos sectionOrigin = cursor.sectionOrigin(index);
        int sectionX = SectionPos.blockToSectionCoord(sectionOrigin.getX());
        int sectionY = cursor.sectionYOf(index);
        int sectionZ = SectionPos.blockToSectionCoord(sectionOrigin.getZ());
        LevelChunk chunk = level.getChunk(sectionX, sectionZ);
        LevelChunkSection section = section(chunk, sectionY);
        int[] xs = intersection(box.minX(), box.maxX(), SectionPos.sectionToBlockCoord(sectionX));
        int[] ys = intersection(cursor.minY(), cursor.maxY(), SectionPos.sectionToBlockCoord(sectionY));
        int[] zs = intersection(box.minZ(), box.maxZ(), SectionPos.sectionToBlockCoord(sectionZ));
        FillSource source = loaded.source();
        for (int y = ys[0]; y <= ys[1]; y++) {
            for (int z = zs[0]; z <= zs[1]; z++) {
                for (int x = xs[0]; x <= xs[1]; x++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    // 段内坐标：& 15 对负坐标同样成立（-1 & 15 == 15）
                    BlockState actual = section == null
                            ? level.getBlockState(pos)
                            : section.getBlockState(x & 15, y & 15, z & 15);
                    int relX = x - box.minX();
                    int relY = y - box.minY();
                    int relZ = z - box.minZ();
                    if (source.isAirAt(relX, relY, relZ)) {
                        // 只要求「清干净」而不是「必须空气」：盒内的水 / 岩浆会被盒外回灌，
                        // 拿它判失败会把一次成功的填充判成失败（与 CLEAR 同一口径，见 isClearedEnough）
                        if (!isClearedEnough(actual)) {
                            job.fail("填充校验不通过：位置 (" + x + ", " + y + ", " + z + ") 期望空气，实际 "
                                    + actual + "（清理没把这一格清干净）");
                            return;
                        }
                        continue;
                    }
                    BlockState expected = loaded.palette().get(source.paletteIndexAt(relX, relY, relZ));
                    if (!expected.equals(actual)) {
                        job.fail("填充校验不通过：位置 (" + x + ", " + y + ", " + z + ") 期望 " + expected
                                + "，实际 " + actual);
                        return;
                    }
                }
            }
        }
    }

    // ------------------------------------------------------------------ ⑦ 指纹

    private void verifyBatch(SectionCursor cursor, SectionCursor.Batch batch) {
        for (int index = batch.from(); index < batch.to(); index++) {
            if (job.failed()) {
                return;
            }
            try {
                verifySection(cursor, index);
            } catch (RuntimeException error) {
                job.fail("校验第 " + index + " 段时异常：" + error);
            }
        }
    }

    /**
     * 指纹第 1 项：盒内每个位置都必须是「清干净」的 —— 空气，或流体（见 {@link #isClearedEnough}：
     * 水 / 岩浆会从盒外回灌，不由清理控制）。逐格读区块段，**不**读我们自己写过的缓存。
     */
    private void verifySection(SectionCursor cursor, int index) {
        BuildBox box = job.clearBox();
        BlockPos sectionOrigin = cursor.sectionOrigin(index);
        int sectionX = SectionPos.blockToSectionCoord(sectionOrigin.getX());
        int sectionY = cursor.sectionYOf(index);
        int sectionZ = SectionPos.blockToSectionCoord(sectionOrigin.getZ());
        LevelChunk chunk = level.getChunk(sectionX, sectionZ);
        LevelChunkSection section = section(chunk, sectionY);
        if (section != null && section.hasOnlyAir()) {
            return;
        }
        int[] xs = intersection(box.minX(), box.maxX(), SectionPos.sectionToBlockCoord(sectionX));
        int[] ys = intersection(cursor.minY(), cursor.maxY(), SectionPos.sectionToBlockCoord(sectionY));
        int[] zs = intersection(box.minZ(), box.maxZ(), SectionPos.sectionToBlockCoord(sectionZ));
        for (int y = ys[0]; y <= ys[1]; y++) {
            for (int z = zs[0]; z <= zs[1]; z++) {
                for (int x = xs[0]; x <= xs[1]; x++) {
                    BlockState state = section == null
                            ? level.getBlockState(new BlockPos(x, y, z))
                            : section.getBlockState(x & 15, y & 15, z & 15);
                    // 流体不算残留：清成空气后相邻水域 / 岩浆立刻回灌，拿它判失败等于
                    // 「靠近水的关卡永远清不干净」（实测 air 2013 / water 163 / lava 2）
                    if (!isClearedEnough(state)) {
                        job.fail("指纹不通过：位置 (" + x + ", " + y + ", " + z + ") 仍是 " + state);
                        return;
                    }
                }
            }
        }
    }

    /**
     * 指纹第 2 项：盒内不得残留方块实体。
     *
     * <p>查法是**遍历区块的方块实体表**（{@code LevelChunk#getBlockEntities()} 的 keySet）再判是否在盒内，
     * 而不是逐格 {@code getBlockEntity}：前者是 O(方块实体数)，后者是 O(体积)。这一项必须单独查 ——
     * "方块被换成空气了但方块实体还在"正是服务端 setBlock 的默认行为，只查方块状态会漏掉它。
     *
     * <p>**先删再判，删不掉才算失败**：第一次发现就删掉，删完复查一次，第二次还查得到才判失败。
     * 只查不删会让"空气位置 + 残留方块实体"的孤儿永久失败 —— 而失败按设计把格子钉死在 CLEANING、
     * structureDirty 恒为 true，开局与重置全被拒，这一关就报废了。
     */
    private void checkBlockEntities() {
        BuildBox box = job.clearBox();
        int minChunkX = SectionPos.blockToSectionCoord(box.minX());
        int maxChunkX = SectionPos.blockToSectionCoord(box.maxX());
        int minChunkZ = SectionPos.blockToSectionCoord(box.minZ());
        int maxChunkZ = SectionPos.blockToSectionCoord(box.maxZ());
        int removed = 0;
        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                removed += clearResidualBlockEntities(level.getChunk(chunkX, chunkZ), box);
            }
        }
        if (removed > 0) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 清理盒子 {}：删掉盒内残留方块实体 {} 个（多为空气位置上的孤儿）", box, removed);
            note = (note == null ? "" : note + "；") + "删掉盒内残留方块实体 " + removed + " 个";
        }
        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                LevelChunk chunk = level.getChunk(chunkX, chunkZ);
                for (Map.Entry<BlockPos, BlockEntity> entry : chunk.getBlockEntities().entrySet()) {
                    if (box.contains(entry.getKey())) {
                        job.fail("指纹不通过：位置 " + entry.getKey() + " 仍残留方块实体 " + entry.getValue().getType()
                                + "（已尝试删除，仍立刻重建？）");
                        return;
                    }
                }
            }
        }
    }

    /**
     * 删掉这个区块里**落在盒子范围内**的残留方块实体，返回删掉的个数。
     *
     * <p>这是"空气位置 + 孤儿方块实体"的**唯一清理路径**：服务端 {@code setBlock} 不替我们删方块实体
     * （{@code LevelChunk#setBlockState} 只在客户端删），所以清方块之后盒里随时可能挂着没有方块的箱子 / 刷怪笼。
     * 它们的唯一痕迹就是区块的方块实体表 —— 逐格 {@code getBlockEntity} 要多扫 4096 倍，所以按表扫、按盒子过滤。
     *
     * <p>**只删盒内的**：盒外可能还有别的关卡的东西，不归这一关管。
     */
    private int clearResidualBlockEntities(LevelChunk chunk, BuildBox box) {
        // 先收位置再删：getBlockEntities() 给的是区块自己那张表，边遍历边删会抛 ConcurrentModificationException
        List<BlockPos> victims = new ArrayList<>();
        for (BlockPos pos : chunk.getBlockEntities().keySet()) {
            if (box.contains(pos)) {
                victims.add(pos);
            }
        }
        if (victims.isEmpty()) {
            return 0;
        }
        for (BlockPos pos : victims) {
            level.removeBlockEntity(pos);
        }
        chunk.setUnsaved(true);
        return victims.size();
    }

    /**
     * 指纹第 3 项：盒内不得有任何（非玩家）实体 —— 这里只**数**，判不判失败交给
     * {@link StructureJob#recordEntityCheck(int)}（它要知道「先删一遍之后还剩几个」才好判收敛）。
     *
     * <p>调用顺序固定：{@link #removeNonPlayerEntities()} 之后立刻调本方法。玩家在 ② 与 ⑤ 开头已被挪出，不计入。
     */
    private List<? extends Entity> nonPlayerEntities() {
        AABB area = area();
        return level.getEntities(EntityTypeTest.forClass(Entity.class),
                entity -> !entity.isRemoved()
                        && !(entity instanceof ServerPlayer)
                        && area.intersects(entity.getBoundingBox()));
    }

    // ------------------------------------------------------------------ 工具

    /**
     * 这个位置算不算「已经清干净」：空气可以，**流体（水 / 岩浆，含流动状态）也可以**。
     *
     * <p><b>口径来源（游戏内实测）</b>：用 `/ap level clear` 清一个跨自然地形的盒子
     * （`400,60,400 .. 655,123,655`）时清理**失败**，指纹报「位置 (400, 60, 400) 仍是
     * `Block{minecraft:water}[level=8]`」；按每 16 格抽样盒内是 **air 2013 / water 163 / lava 2** ——
     * 不是零星残留，是**整片流体回灌**：盒子清成空气之后，相邻的水 / 岩浆会立刻流回来
     * （盒子本来就有水，或者盒子与水域相邻）。
     *
     * <p>拿「必须空气」判失败就等于**任何建在海平面以下的关卡永远清不干净**，而失败按设计把格子钉死在
     * CLEANING（`/ap start`、`/ap reset` 全被拒），这一关直接报废。流体是引擎灌回来的，不由我们控制，
     * 所以判据只看「有没有方块」，不把流体算成残留。
     *
     * <p>反过来**放宽只放宽这一档**：填充校验里「结构为空气」的格位只要求本方法成立，
     * 而**结构为非空气的格位仍然严格相等**（那是内容，不是残留）。判据只有这一处，改口径改这里。
     *
     * <p>刻意**不**写成「等于 {@code Blocks.WATER}」：岩浆、含水方块（`waterlogged=true` 的台阶 / 栅栏等）
     * 的 {@code BlockState} 都不等于水，却同样是流体；{@code getFluidState().isEmpty()} 一次全覆盖。
     */
    static boolean isClearedEnough(BlockState state) {
        return state.isAir() || !state.getFluidState().isEmpty();
    }

    /** 本次任务是否要填充（{@code false} = 纯清理）。 */
    private boolean isFill() {
        return fill != null;
    }

    private static String describeSize(Vec3i size) {
        return size.getX() + "×" + size.getY() + "×" + size.getZ();
    }

    private AABB area() {
        // 用清理盒子（并集）：挪玩家 / 删实体都按最大范围做，盒内不留活物
        BuildBox box = job.clearBox();
        return new AABB(box.minX(), box.minY(), box.minZ(),
                box.maxX() + 1.0, box.maxY() + 1.0, box.maxZ() + 1.0);
    }

    private static LevelChunkSection section(LevelChunk chunk, int sectionY) {
        int index = chunk.getSectionIndexFromSectionY(sectionY);
        LevelChunkSection[] sections = chunk.getSections();
        if (index < 0 || index >= sections.length) {
            return null;
        }
        return sections[index];
    }

    /** 盒子范围 ∩ 某一段的 {@code [起点, 起点 + 15]}；返回含端区间。 */
    private static int[] intersection(int min, int max, int sectionStart) {
        return new int[]{Math.max(min, sectionStart), Math.min(max, sectionStart + 15)};
    }
}
