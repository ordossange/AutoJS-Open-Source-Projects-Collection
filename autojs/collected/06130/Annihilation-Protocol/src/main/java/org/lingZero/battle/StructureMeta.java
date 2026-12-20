package org.lingZero.battle;

/**
 * 关卡结构文件的元数据（{@code level.json} 的 {@code structure} 段）：盒子尺寸 + 非空气方块数。
 *
 * <p><b>权威关系</b>：结构本体的权威是 {@code structure.schem}（Sponge Schematic v2，gzip 的二进制），
 * 这里的两个数字只是"这一关多大"的可读摘要与摆放预算依据。因此"有元数据但文件不在"时命令层必须报出来，
 * 不能让玩家以为结构还在。
 *
 * <p>这里的纯函数合起来是捕获前的<b>三道闸</b>（顺序见 {@code AnnihilationCommand#levelCapture}）：
 * <ol>
 *   <li><b>足迹</b>（{@link #fitsFootprint} / {@link #fitsHeight}）：水平单边 ≤ 256、竖直 ≤ 世界高度。
 *       足迹才是分配单元的真实约束——它同时决定"要加载多少区块"和"将来要清多少区块段"，
 *       只看体积会放过 300×1×1 这种细长盒子（体积很小，却横跨 19 个区块列）；</li>
 *   <li><b>世界高度坐标</b>（{@link #fitsBuildHeight}）：整段落在 {@code [minBuildHeight, maxBuildHeight)} 内；</li>
 *   <li><b>体积</b>（{@link #volumeOf} / {@link #maxVolume}）：另一条独立约束，防"细高"盒子。</li>
 * </ol>
 * 还有一条只做展示用的阈值 {@link #isLargeFile}：结构文件异常大时提醒作者"你框的盒子可能比实际建筑大得多"
 * ——它只是提示，不拦任何操作。
 *
 * <p>全部放 battle 而不是命令层，是为了被裸 JVM 的 Selftest 覆盖
 * （结构模板的存取需要真实 {@code ServerLevel}，测不了）。
 *
 * @param sizeX  包围盒 X 边长（≥ 0）
 * @param sizeY  包围盒 Y 边长（≥ 0）
 * @param sizeZ  包围盒 Z 边长（≥ 0）
 * @param blocks 盒子里的非空气方块数（≥ 0，仅用于展示与进度估计）
 */
public record StructureMeta(int sizeX, int sizeY, int sizeZ, int blocks) {
    /** 水平面单边上限：分配单元是 256 × 256 的格，结构不比它更大。 */
    public static final int MAX_FOOTPRINT = 256;

    /**
     * 结构文件"偏大"的阈值（4 MiB，<b>排他</b>：严格大于才提示）。
     *
     * <p><b>换 Sponge 格式后为什么没下调</b>：这个阈值原来是"框太大"的诊断依据——旧格式给盒子里每一个位置
     * 都写记录（空气也写），实测 {@code 300×2×300} 且只有 9 个方块压完 523 KB，{@code 256×256×320} 的空盒子
     * 约 70 MB。Sponge 每格只写一个 varint 调色板索引、均匀区域 gzip 后趋近于 0，<b>稀疏盒子已经不膨胀</b>，
     * 所以这个提示不再是诊断手段；反过来，一个真正塞满的 {@code 256×256×320} 结构降到 1 MiB 就会
     * 长期误报，而那句"收紧捕获范围"对它是错的建议。保留 4 MiB 只当"文件异常大"的兜底。
     */
    public static final long LARGE_FILE_BYTES = 4L * 1024L * 1024L;

    public StructureMeta {
        sizeX = Math.max(sizeX, 0);
        sizeY = Math.max(sizeY, 0);
        sizeZ = Math.max(sizeZ, 0);
        blocks = Math.max(blocks, 0);
    }

    /** 盒子体积（三边相乘）。 */
    public long volume() {
        return volumeOf(sizeX, sizeY, sizeZ);
    }

    /**
     * 体积上限：{@code 256 × 256 × (maxBuildHeight - minBuildHeight)}。
     * 高度不另设单边限制——世界的可建造高度本身就是上限。
     */
    public static long maxVolume(int minBuildHeight, int maxBuildHeight) {
        long height = (long) maxBuildHeight - minBuildHeight;
        return (long) MAX_FOOTPRINT * MAX_FOOTPRINT * Math.max(height, 0L);
    }

    /** 三边体积，按 long 算（负数按 0 处理，避免"负边长乘出正体积"这种假通过）。 */
    public static long volumeOf(int sizeX, int sizeY, int sizeZ) {
        return Math.max(sizeX, 0L) * Math.max(sizeY, 0L) * Math.max(sizeZ, 0L);
    }

    /**
     * 水平足迹是否在单边上限内（两条水平边都必须 ≤ {@code maxFootprint}，{@code 256} 与 {@code 257} 是边界）。
     *
     * <p><b>为什么足迹要单独成闸</b>：体积能过不代表足迹能过。{@code 300×1×1} 的体积只有 300，
     * 却横跨 19 个区块列；{@code 300×2×300} 的体积 180,000 也远小于 {@code 256×256×384}，
     * 却要加载 361 个区块。足迹是"要加载多少区块、将来要清多少区块段"的直接决定量。
     */
    public static boolean fitsFootprint(int sizeX, int sizeZ, int maxFootprint) {
        return sizeX <= maxFootprint && sizeZ <= maxFootprint;
    }

    /** 竖直单边是否不超过世界可建造高度（{@code maxBuildHeight - minBuildHeight}）。 */
    public static boolean fitsHeight(int sizeY, int minBuildHeight, int maxBuildHeight) {
        return sizeY <= maxBuildHeight - minBuildHeight;
    }

    /** 结构文件是否超过 {@link #LARGE_FILE_BYTES}（严格大于；阈值本身不算大）。 */
    public static boolean isLargeFile(long bytes) {
        return bytes > LARGE_FILE_BYTES;
    }

    /**
     * 盒子是否<b>整段</b>落在世界可建造高度内（{@code minY} / {@code maxY} 都是<b>含</b>的格坐标）。
     *
     * <p>{@code maxBuildHeight} 是<b>排他</b>上界（原版口径：可建造范围是
     * {@code [minBuildHeight, maxBuildHeight)}），所以上界必须判 {@code maxY < maxBuildHeight}
     * ——写成 {@code <=} 会让"顶部多出一格"的盒子通过，而那一格读出来永远是空气。
     *
     * <p><b>为什么不能只靠体积闸</b>：盒子越界时捕获只读到空气，但 {@link #sizeX()} 等记的仍是
     * <b>请求</b>尺寸，于是 {@code level.json} 描述的盒子与 {@code structure.schem} 的实际内容不一致；
     * 将来按元数据清理会去清一个大部分是空气的巨型盒子。宁可在写盘前拒绝。
     */
    public static boolean fitsBuildHeight(int minY, int maxY, int minBuildHeight, int maxBuildHeight) {
        return minY >= minBuildHeight && maxY < maxBuildHeight;
    }
}
