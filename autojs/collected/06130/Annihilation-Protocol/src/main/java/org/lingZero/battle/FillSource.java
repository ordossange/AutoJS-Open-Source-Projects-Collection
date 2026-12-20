package org.lingZero.battle;

import java.util.List;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;

/**
 * 填充源：`structure.schem` 解码结果里**与方块状态对象无关**的那一半 —— 三边尺寸、调色板文本、
 * 每格的调色板索引，以及"调色板里哪几个槽是空气"的标记。
 *
 * <p>**为什么不直接拿 {@link SpongeSchematic.Decoded}**：解码结果里的调色板是字符串，判空气必须
 * 先解析成 {@code BlockState}（要 {@code HolderLookup}，只有拿到世界的 runtime 层能做）；
 * 而"哪几格要写""某格期望什么状态""盒子多大"都是纯算术，放这里才能被裸 JVM 的 `/ap selftest` 覆盖。
 * 解析出来的状态由 runtime 侧按调色板下标配平（见 {@code LevelStructures.Loaded#palette()}）。
 *
 * <p>**空气为什么要单独标记**：清理已经把整个盒子清成空气，所以结构里的空气格"不写就是对的"。
 * 跳过它们不改变逐格结果，却把写入量从"盒子体积"降到"非空气方块数"
 * （稀疏结构差一到两个数量级）；前提是盒子**确实**已清空，这一条由 {@code StructureTask} 的清理阶段保证。
 *
 * <p>**索引口径**：与 {@link SpongeSchematic#indexOf} 完全一致（x 最快、然后 z、最后 y），
 * 不另写一份 —— 两份打包算式是"填进去的和校验的不是同一格"这类事故的温床。
 */
public final class FillSource {
    private final int width;
    private final int height;
    private final int length;
    private final List<String> palette;
    private final boolean[] paletteAir;
    private final int[] blockData;
    private final int writeCount;

    private FillSource(int width, int height, int length, List<String> palette, boolean[] paletteAir, int[] blockData) {
        this.width = width;
        this.height = height;
        this.length = length;
        this.palette = List.copyOf(palette);
        this.paletteAir = paletteAir.clone();
        this.blockData = blockData.clone();
        this.writeCount = writeCountOf(blockData, paletteAir);
    }

    /**
     * @param width      结构 X 边长（≥ 1）
     * @param height     结构 Y 边长（≥ 1）
     * @param length     结构 Z 边长（≥ 1）
     * @param palette    调色板文本（{@code BlockStateParser.serialize} 的形式）
     * @param paletteAir 与 {@code palette} 等长：该槽是不是空气
     * @param blockData  长度必须等于 {@code width × height × length}，每格是调色板下标
     * @throws IllegalArgumentException 尺寸非正 / 长度不匹配 / 索引越界或指向不存在的调色板槽
     *         —— 坏文件必须当场炸，静默读成空气会让"填好了"变成假话
     */
    public static FillSource of(int width, int height, int length, List<String> palette, boolean[] paletteAir,
            int[] blockData) {
        Objects.requireNonNull(palette, "palette");
        Objects.requireNonNull(paletteAir, "paletteAir");
        Objects.requireNonNull(blockData, "blockData");
        if (width < 1 || height < 1 || length < 1) {
            throw new IllegalArgumentException("结构的三边必须都是正整数，实际 " + width + "×" + height + "×" + length);
        }
        if (paletteAir.length != palette.size()) {
            throw new IllegalArgumentException("空气标记数与调色板长度不符：" + paletteAir.length + " vs " + palette.size());
        }
        long volume = (long) width * height * length;
        if (volume != blockData.length) {
            throw new IllegalArgumentException("方块索引数组长度与体积不符：" + blockData.length + " vs "
                    + width + "×" + height + "×" + length + "=" + volume);
        }
        // 越界索引在写入那一刻才炸的话，世界已经被写了半截；这里先整体验一遍
        for (int id : blockData) {
            if (id < 0 || id >= palette.size()) {
                throw new IllegalArgumentException("方块索引越界：" + id + "（调色板只有 " + palette.size() + " 项）");
            }
        }
        return new FillSource(width, height, length, palette, paletteAir, blockData);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int length() {
        return length;
    }

    public Vec3i size() {
        return new Vec3i(width, height, length);
    }

    /** 真正需要写方块的格数（结构里非空气的位置数）。 */
    public int writeCount() {
        return writeCount;
    }

    /** 跳过不写的格数（结构里的空气格；清理之后它们本来就是空气）。 */
    public int airCount() {
        return blockData.length - writeCount;
    }

    /**
     * 纯算式：给定每格的调色板索引与"哪几个调色板槽是空气"，算出需要写多少格。
     *
     * @throws IllegalArgumentException 索引指向不存在的调色板槽
     */
    public static int writeCountOf(int[] blockData, boolean[] paletteAir) {
        Objects.requireNonNull(blockData, "blockData");
        Objects.requireNonNull(paletteAir, "paletteAir");
        int writes = 0;
        for (int id : blockData) {
            if (id < 0 || id >= paletteAir.length) {
                throw new IllegalArgumentException("方块索引越界：" + id + "（调色板只有 " + paletteAir.length + " 项）");
            }
            if (!paletteAir[id]) {
                writes++;
            }
        }
        return writes;
    }

    /**
     * 结构内相对坐标 → 调色板下标（相对坐标 = 目标坐标 - 盒子最小角）。
     *
     * @throws IndexOutOfBoundsException 坐标不在结构范围内（不静默当空气：那会漏写一整片格子）
     */
    public int paletteIndexAt(int x, int y, int z) {
        if (x < 0 || x >= width || y < 0 || y >= height || z < 0 || z >= length) {
            throw new IndexOutOfBoundsException("坐标 (" + x + ", " + y + ", " + z + ") 超出结构范围 "
                    + width + "×" + height + "×" + length);
        }
        return blockData[SpongeSchematic.indexOf(x, y, z, width, length)];
    }

    /** 该位置的**期望**是不是空气（填充校验的一半判据：空气格必须真的是空气）。 */
    public boolean isAirAt(int x, int y, int z) {
        return paletteAir[paletteIndexAt(x, y, z)];
    }

    /** 调色板下标的文本形式（回显用，{@code minecraft:oak_stairs[facing=north]}）。 */
    public String paletteText(int index) {
        return palette.get(index);
    }

    /**
     * 目标 origin → 与结构文件**同尺寸**的盒子。
     *
     * <p>**盒子尺寸的唯一来源是结构文件**：`level.json` 里的 `structure` 元数据只是可读摘要
     * （见 {@link StructureMeta}），拿它当尺寸就会在"捕获后有人改过文件"时清一块、填另一块。
     */
    public BuildBox boxAt(BlockPos origin) {
        return new BuildBox(Objects.requireNonNull(origin, "origin"), size());
    }

    @Override
    public String toString() {
        return "FillSource[" + width + "×" + height + "×" + length + "，需写 " + writeCount
                + " 格，跳过空气 " + airCount() + " 格]";
    }
}
