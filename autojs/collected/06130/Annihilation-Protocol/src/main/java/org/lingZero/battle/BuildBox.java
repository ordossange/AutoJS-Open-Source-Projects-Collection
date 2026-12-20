package org.lingZero.battle;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.Tag;

/**
 * 关卡占用的**世界包围盒**（{@code origin} + 三边尺寸）。纯数据，可被 {@code /ap selftest} 覆盖。
 *
 * <p><b>为什么必须持久化</b>：清理是"把盒子清成空气"，盒子本身不落盘就无从知道要清哪里 ——
 * 它是崩溃恢复的**唯一**依据（{@code Temp/关卡填充清理_设计与实施计划.md} §1）。
 * 因此调用方必须在**第一个方块写入之前**把它写进 {@link LevelRecord} 并落盘。
 *
 * <p>口径（与 {@code runtime.LevelStructures} 的盒子完全一致，只是不能反向依赖 runtime 故各写一遍纯算式）：
 * <ul>
 *   <li>{@code size} 是**含两端**的格数，三边都必须 ≥ 1；0 或负数的盒子在这里就被拒绝，
 *       不留到"清理时才发现要清 0 格"（那会变成一个永远不完成的任务）；</li>
 *   <li>{@code origin} 是盒子的**最小角**（minX/minY/minZ），不是中心、不是任意一角；</li>
 *   <li>坐标是逻辑格坐标，与维度无关；越界（世界可建造高度之外）由调用方按世界高度裁剪。</li>
 * </ul>
 */
public record BuildBox(BlockPos origin, Vec3i size) {
    /** 落盘键名：{@code LevelRecord} 里的可选子 compound（缺键 = 这一关没有盒子）。 */
    public static final String KEY_BUILD_BOX = "buildBox";
    private static final String KEY_ORIGIN = "origin";
    private static final String KEY_SIZE = "size";
    private static final int VEC_LENGTH = 3;

    public BuildBox {
        Objects.requireNonNull(origin, "origin");
        Objects.requireNonNull(size, "size");
        if (!isValidSize(size.getX(), size.getY(), size.getZ())) {
            throw new IllegalArgumentException("包围盒的三边必须都是正整数，实际 "
                    + size.getX() + "×" + size.getY() + "×" + size.getZ());
        }
        // BlockPos 本身不可变；immutable() 只在传入 MutableBlockPos 时才有意义，这里统一兜住
        origin = origin.immutable();
    }

    /**
     * 两个对角的三边跨度（含两端，最小 1）。<b>减法全在 long 里做</b>，这是全项目唯一的盒子跨度算式。
     *
     * <p><b>为什么 int 会塌成 2×1×2</b>：{@code BlockPosArgument.getBlockPos} <b>不做边界校验</b>
     * （只有 {@code getLoadedBlockPos} / {@code getSpawnablePos} 才校验），所以命令里能直接写出 ±2^31 的对角。
     * 那时 {@code 2147483647 - (-2147483648)} 在 int 里回绕成 {@code -1}，{@code Math.abs(-1) + 1 == 2}
     * ——请求 ±2^31 的盒子会得到一个 <b>2×1×2</b> 的盒子，三道尺寸闸（足迹 / 世界高度 / 体积）全按 2 通过，
     * 然后 {@code beginClear} 把它 {@code setBuildBox} + {@code flush()} <b>落盘</b>：
     * {@code buildBox} 是清理与崩溃恢复的唯一依据，真实盒子的锚点就此永久丢失。
     * 另外 {@code x == Integer.MIN_VALUE} 时 {@code abs} 仍返回负数，会让本 record 的紧凑构造器抛异常直穿到命令。
     *
     * @return 长度恒为 3 的跨度数组，元素 {@code >= 1}（long 里 {@code abs} 不会返回负数）
     */
    public static long[] spans(BlockPos a, BlockPos b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        return new long[]{
                Math.abs((long) a.getX() - b.getX()) + 1L,
                Math.abs((long) a.getY() - b.getY()) + 1L,
                Math.abs((long) a.getZ() - b.getZ()) + 1L};
    }

    /**
     * 三边跨度是否都 {@code <= maxSpan}（命令层的入口闸，纯函数）。
     *
     * <p>返回 false 时调用方必须<b>整笔拒绝</b>，不许把跨度夹到上限：夹过的盒子照样会被落盘、被清理，
     * 而锚点是错的——错盒子比拒绝危险得多。
     */
    public static boolean fitsSpan(long[] spans, int maxSpan) {
        Objects.requireNonNull(spans, "spans");
        for (long span : spans) {
            if (span > maxSpan) {
                return false;
            }
        }
        return true;
    }

    /**
     * 盒子尺寸（三边 = 含两端的格数），跨度算式见 {@link #spans}。
     *
     * <p>跨度超出 int 表达范围（{@code > Integer.MAX_VALUE}）时<b>抛异常</b>而不是夹到上限：
     * 命令层已经用 {@link #fitsSpan} 按 {@code LevelDefinition.MAX_REGION_SPAN} 先拒，这里的异常是
     * "算式将来被改坏也挡得住"的那层保险。因为跨度恒 {@code >= 1}，"尺寸非正"在 long 算式下不可能出现
     * （{@code BuildBox} 的构造器仍会拒，那是给手写尺寸的调用方的）。
     */
    public static Vec3i sizeOf(BlockPos a, BlockPos b) {
        long[] size = spans(a, b);
        for (long span : size) {
            if (span > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("盒子单边跨度超出 int 表达范围："
                        + size[0] + "×" + size[1] + "×" + size[2]);
            }
        }
        return new Vec3i((int) size[0], (int) size[1], (int) size[2]);
    }

    /** 由两个对角（顺序任意）建盒，尺寸含两端；越界抛出见 {@link #sizeOf}。 */
    public static BuildBox of(BlockPos a, BlockPos b) {
        Vec3i size = sizeOf(a, b);
        BlockPos min = new BlockPos(Math.min(a.getX(), b.getX()),
                Math.min(a.getY(), b.getY()),
                Math.min(a.getZ(), b.getZ()));
        return new BuildBox(min, size);
    }

    /**
     * 两个盒子的**外接并集**（纯函数，全项目唯一判定点）。
     *
     * <p>{@code null} 的语义是"没有盒子"，不是空盒子：
     * <ul>
     *   <li>两边都 {@code null} → {@code null}（仍然没有盒子）；</li>
     *   <li>只有一边是 {@code null} → 原样返回另一边（并集就是那一个盒子）；</li>
     *   <li>两边都有 → 覆盖两者的最小盒（各边 min 取小、max 取大）。</li>
     * </ul>
     *
     * <p><b>为什么清理要取并集</b>：{@code /ap level build} 的语义是"把这一关重建出来"。换成更小的结构时，
     * 上一版伸到新盒子之外的残骸**不在**新盒子里，只清新盒子就会把它们留在原地 —— 那正是这个功能
     * 要解决的问题本身。所以**清理**范围是「记录里的旧盒子 ∪ 新盒子」，而**填充 / 填充校验**仍只按新盒子
     * （结构文件的尺寸，见 {@link FillSource#boxAt}）。
     *
     * <p>反过来说，并集**不能**一直留在记录里当"足迹"：在 (0,0) 建一次、再去 (200,200) 建一次，
     * 并集就覆盖了整片；所以填充成功后记录要收窄回新盒子（{@code StructureJob#boxAfterFinish}）。
     *
     * <p><b>本函数只做几何外接，不做任何距离判断</b>：两个盒子隔得远时，"外接并集"不等于"两个区域"，
     * 而是"把中间那片空白一起铲平"。能否真的拿它当清理范围，由调用点先过
     * {@link #touchesOrOverlaps} 把关（{@code BattleSession#beginFill}：不相接就整个拒绝这次 build）。
     */
    @Nullable
    public static BuildBox union(@Nullable BuildBox a, @Nullable BuildBox b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        BlockPos low = new BlockPos(Math.min(a.minX(), b.minX()),
                Math.min(a.minY(), b.minY()),
                Math.min(a.minZ(), b.minZ()));
        BlockPos high = new BlockPos(Math.max(a.maxX(), b.maxX()),
                Math.max(a.maxY(), b.maxY()),
                Math.max(a.maxZ(), b.maxZ()));
        return of(low, high);
    }

    /**
     * 两个盒子是否**相交或相邻**（三个轴上的区间距离都 {@code <= 0}，相邻算相接）。
     *
     * <p><b>为什么存在</b>：清理范围取"旧盒子 ∪ 新盒子"只在两者**相接/相交**时才等于"两个区域"。
     * 相距 600 格时那个外接并集是 603×16×205 —— 它把两者之间的空白也框进来了，于是清理会
     * 一路铲平中间的一切（实测丢掉 371 个实体，见 {@code docs/testing.md} 的实测记录）。
     * 所以并集**只允许在相接/相交时**使用，判断唯一出处就是这里。
     *
     * <p>{@code null} 的语义是"没有盒子"，**不与任何盒子相邻**（含两个 {@code null}）：
     * 不能因为"没有旧盒子"就当成"贴着一切"，那会让调用点跳过自己的分支判断。
     *
     * <p>不做世界高度裁剪：这里的判定是纯格坐标运算，与维度无关（越界由调用方负责）。
     */
    public static boolean touchesOrOverlaps(@Nullable BuildBox a, @Nullable BuildBox b) {
        if (a == null || b == null) {
            return false;
        }
        // 相邻 = 面贴面：a.maxX + 1 == b.minX 时中间没有空格，仍算相接（并集里没有空洞）
        return a.maxX() + 1 >= b.minX() && b.maxX() + 1 >= a.minX()
                && a.maxY() + 1 >= b.minY() && b.maxY() + 1 >= a.minY()
                && a.maxZ() + 1 >= b.minZ() && b.maxZ() + 1 >= a.minZ();
    }

    /** 三边是否都是正整数（0 / 负数的盒子无法表达"要清多大一块"）。 */
    public static boolean isValidSize(int sizeX, int sizeY, int sizeZ) {
        return sizeX > 0 && sizeY > 0 && sizeZ > 0;
    }

    public int minX() {
        return origin.getX();
    }

    public int minY() {
        return origin.getY();
    }

    public int minZ() {
        return origin.getZ();
    }

    /** 最大角（含）：{@code origin + size - 1}。 */
    public int maxX() {
        return origin.getX() + size.getX() - 1;
    }

    public int maxY() {
        return origin.getY() + size.getY() - 1;
    }

    public int maxZ() {
        return origin.getZ() + size.getZ() - 1;
    }

    /** 盒子体积（按 long 算，{@code 256×256×384} 也不会溢出）。 */
    public long volume() {
        return (long) size.getX() * size.getY() * size.getZ();
    }

    public boolean contains(int x, int y, int z) {
        return x >= minX() && x <= maxX()
                && y >= minY() && y <= maxY()
                && z >= minZ() && z <= maxZ();
    }

    public boolean contains(BlockPos pos) {
        return pos != null && contains(pos.getX(), pos.getY(), pos.getZ());
    }

    /**
     * 落盘：{@code {origin: [x, y, z], size: [dx, dy, dz]}}。
     *
     * <p>用 IntArrayTag 而不是三个独立 int 键：与 {@code runGate} 同一编码，读的时候一个
     * {@code instanceof} 就能判完整，不会出现"缺了一个坐标却当成 0"。整段编码的另一个好处是
     * "有盒 / 无盒"就是"有键 / 无键"，不需要额外的 {@code hasBuildBox} 布尔（两处真值必然分叉）。
     */
    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.put(KEY_ORIGIN, new IntArrayTag(new int[]{origin.getX(), origin.getY(), origin.getZ()}));
        tag.put(KEY_SIZE, new IntArrayTag(new int[]{size.getX(), size.getY(), size.getZ()}));
        return tag;
    }

    /**
     * 读盘：缺键 / 类型不对 / 三边非正 一律返回 {@code null}（= "这一关没有盒子"）。
     *
     * <p>**不抛异常**：坏档不应该让整条关卡记录读不出来 —— 读不出来的后果是这一关整体进
     * {@code unparsed}（见 {@code LevelRegistry}），而这本来只是一个可选字段。
     */
    @Nullable
    public static BuildBox parse(@Nullable Tag tag) {
        if (!(tag instanceof CompoundTag compound)) {
            return null;
        }
        int[] origin = readInts(compound.get(KEY_ORIGIN));
        int[] size = readInts(compound.get(KEY_SIZE));
        if (origin == null || size == null || !isValidSize(size[0], size[1], size[2])) {
            return null;
        }
        return new BuildBox(new BlockPos(origin[0], origin[1], origin[2]), new Vec3i(size[0], size[1], size[2]));
    }

    @Nullable
    private static int[] readInts(@Nullable Tag tag) {
        if (!(tag instanceof IntArrayTag array)) {
            return null;
        }
        int[] values = array.getAsIntArray();
        return values.length == VEC_LENGTH ? values : null;
    }

    @Override
    public String toString() {
        return "BuildBox[" + minX() + "," + minY() + "," + minZ() + " .. "
                + maxX() + "," + maxY() + "," + maxZ() + " (" + size.getX() + "×" + size.getY() + "×" + size.getZ() + ")]";
    }
}
