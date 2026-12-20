package org.lingZero.battle;

import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;

/**
 * 把 {@link BuildBox} 摊成一条**确定性的区块段（{@code LevelChunkSection}）序列**，
 * 并按"每 tick 几段"的预算推进游标。纯逻辑，可被 {@code /ap selftest} 覆盖。
 *
 * <p><b>为什么预算单位是区块段而不是方块</b>：一段 = 16×16×16 = 4096 格。按方块计预算，
 * 每 tick 的耗时会随盒子内容剧烈波动（空气格极便宜、实心格要发一次客户端包）；按段计则是
 * 一个**与内容无关的上界**，服务器 tick 时间的头部可预测。空段（{@code hasOnlyAir()}）由调用方
 * 直接跳过，所以"大而空"的盒子实际上远比预算上限便宜。
 *
 * <p><b>顺序是确定的</b>：段索引 → (sectionX 最快, 然后 sectionZ, 最后 sectionY)。
 * 确定性不是美学要求 —— 崩溃恢复后重新入队要从头再清一遍，顺序不稳定就会让
 * 「第 n 段」无法复现、进度也就无法对账。
 *
 * <p><b>Y 方向可裁剪</b>：盒子可以超出世界可建造高度（{@code level.json} 的盒子是按请求尺寸记的），
 * 越界的段清不了、也不该计入进度。调用方传入含端的 {@code [minBuildHeight, maxBuildHeight - 1]}
 * 之后，{@link #total()} 与 {@link #minY()} / {@link #maxY()} 都只看裁剪后的范围。
 */
public final class SectionCursor {
    /** 一个 tick 要处理的段区间 {@code [from, to)}（段索引，不是方块索引）。 */
    public record Batch(int from, int to) {
        public int size() {
            return to - from;
        }
    }

    private static final int SECTION_LENGTH = 16;

    private final int originSectionX;
    private final int originSectionY;
    private final int originSectionZ;
    private final int sectionsX;
    private final int sectionsY;
    private final int sectionsZ;
    private final long total;
    private final int perTick;
    private final int minY;
    private final int maxY;
    private int processed;

    public SectionCursor(BuildBox box, int perTick) {
        this(box, perTick, box.minY(), box.maxY());
    }

    /**
     * @param perTick        每 tick 的段预算（{@code <= 0} 按 1 处理：0 会让任务永远不前进）
     * @param minAllowedY    世界可建造高度的下界（含）
     * @param maxAllowedY    世界可建造高度的上界（**含**；调用方传 {@code maxBuildHeight - 1}）
     */
    public SectionCursor(BuildBox box, int perTick, int minAllowedY, int maxAllowedY) {
        Objects.requireNonNull(box, "box");
        this.perTick = Math.max(1, perTick);
        this.minY = Math.max(box.minY(), minAllowedY);
        this.maxY = Math.min(box.maxY(), maxAllowedY);
        this.originSectionX = SectionPos.blockToSectionCoord(box.minX());
        this.originSectionZ = SectionPos.blockToSectionCoord(box.minZ());
        this.sectionsX = SectionPos.blockToSectionCoord(box.maxX()) - originSectionX + 1;
        this.sectionsZ = SectionPos.blockToSectionCoord(box.maxZ()) - originSectionZ + 1;
        if (maxY < minY) {
            // 整个盒子都在世界高度之外：没有可处理的段（isDone() 立刻为真），而不是一个除零/负数的特例
            this.originSectionY = 0;
            this.sectionsY = 0;
        } else {
            this.originSectionY = SectionPos.blockToSectionCoord(minY);
            this.sectionsY = SectionPos.blockToSectionCoord(maxY) - originSectionY + 1;
        }
        this.total = (long) sectionsX * sectionsY * sectionsZ;
    }

    /** 裁剪后仍要处理的方块 Y 范围下界（含）。{@code maxY() < minY()} 表示整个盒子在世界之外。 */
    public int minY() {
        return minY;
    }

    /** 裁剪后仍要处理的方块 Y 范围上界（含）。 */
    public int maxY() {
        return maxY;
    }

    public int perTick() {
        return perTick;
    }

    /** 总段数（三边段数相乘；世界高度之外的部分已经被裁掉）。 */
    public int total() {
        return (int) total;
    }

    /** 已经推进过去的段数（= 下一个批次的起点）。 */
    public int processed() {
        return processed;
    }

    public int remaining() {
        return total() - processed;
    }

    public boolean isDone() {
        return processed >= total;
    }

    /** 进度百分比（0..100，向下取整；总段数为 0 时视为 100）。 */
    public int percent() {
        if (total <= 0L) {
            return 100;
        }
        return (int) Math.min(100L, processed * 100L / total);
    }

    /**
     * 推进一个 tick：返回本 tick 要处理的段区间，并把游标推过去。
     *
     * <p>已完成的游标**必须**返回空批次，不能重复返回最后一批 —— 否则调用方会反复清同一段，
     * 「进度」变成一个永远到不了的数。
     */
    public Batch advance() {
        if (processed >= total) {
            return new Batch(processed, processed);
        }
        int from = processed;
        int to = (int) Math.min(total, (long) from + perTick);
        processed = to;
        return new Batch(from, to);
    }

    /**
     * 段索引 → 该段最小角的世界坐标（Y 取段起点，可能低于 {@link #minY()}）。
     *
     * @throws IndexOutOfBoundsException 索引不在 {@code [0, total)} 内
     */
    public BlockPos sectionOrigin(int index) {
        if (index < 0 || index >= total) {
            throw new IndexOutOfBoundsException("段索引越界：" + index + "（共 " + total + " 段）");
        }
        int sectionX = index % sectionsX;
        int rest = index / sectionsX;
        int sectionZ = rest % sectionsZ;
        int sectionY = rest / sectionsZ;
        return new BlockPos(SectionPos.sectionToBlockCoord(originSectionX + sectionX),
                SectionPos.sectionToBlockCoord(originSectionY + sectionY),
                SectionPos.sectionToBlockCoord(originSectionZ + sectionZ));
    }

    /** 段索引 → 所属区块的 sectionY（世界坐标除以 16），调用方据此取 {@code LevelChunkSection}。 */
    public int sectionYOf(int index) {
        if (index < 0 || index >= total) {
            throw new IndexOutOfBoundsException("段索引越界：" + index + "（共 " + total + " 段）");
        }
        int rest = index / sectionsX;
        int sectionZ = rest % sectionsZ;
        int sectionY = rest / sectionsZ;
        return originSectionY + sectionY;
    }

    /** 纯算式：三边方块数 → 三边段数（{@code ceil(n / 16)}，对齐原版分区口径）。 */
    public static int sectionCountOf(int blocks) {
        return blocks <= 0 ? 0 : (blocks + SECTION_LENGTH - 1) / SECTION_LENGTH;
    }
}
