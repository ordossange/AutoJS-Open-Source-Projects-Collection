package org.lingZero.runtime;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.lingZero.battle.BuildBox;
import org.lingZero.battle.FillSource;
import org.lingZero.battle.LevelDefinition;
import org.lingZero.battle.SpongeSchematic;
import org.lingZero.battle.StructureMeta;

/**
 * 关卡结构的存取：把世界里的一个盒子存成 {@code structure.schem}（Sponge Schematic v2），再原样摆回去。
 *
 * <p><b>格式与分工</b>：磁盘格式是 {@link SpongeSchematic} 管的纯编解码（可裸 JVM 测）；
 * 本类只做"世界 ↔ 方块状态字符串"这一段，以及把解码结果交回给原版摆放路径。分层的理由很实际：
 * 原版结构格式给盒子里<b>每一个</b>位置都写记录（空气也写），实测 {@code 300×2×300} 且只有 9 个方块
 * 压完还有 523 KB；Sponge 每格只写一个 varint 调色板索引，稀疏大盒子能小一到两个数量级。
 *
 * <p><b>摆放仍走 MC</b>：{@link StructureTemplate#placeInWorld} —— 方块状态、block entity、更新标志全按
 * 原版路径走，我们只负责格式转换。{@link StructureTemplate} 的调色板字段是 {@code private final}
 * 且 {@code Palette} 的构造器是包私有（外部塞不进去），所以入口是公开的
 * {@link StructureTemplate#load}：先把 Sponge 数据拼成<b>内存里的原版结构 tag</b>，再让 {@code load} 建模板。
 * 这条路保留了 block entity，也避免了逐块 {@code setBlock} 之后手工写 block entity NBT 的一整类坑。
 *
 * <p><b>实体不参与</b>：捕获不存实体、摆放时 {@code setIgnoreEntities(true)}。实体是运行期状态
 * （敌人、干员），把它存进去会让"重新摆放"变成一个刷怪入口。
 * <b>block entity 存</b>：箱子 / 告示牌 / 刷怪笼是关卡的一部分，丢了就不是同一关。
 *
 * <p><b>区块加载由本类负责</b>：捕获与摆放都先对包围盒覆盖的区块调 {@link ServerLevel#getChunk(int, int)}
 * （同步加载/生成），调用方不必先 forceload。原版 {@code /place structure} 是拒绝未加载区块，
 * 而这里的调用方是命令，报"区块未加载"对玩家没有可操作性——直接加载更符合预期。
 *
 * <p><b>失败一律抛 {@link Failure}</b>（受检）：命令层原样回显 {@code getMessage()}，
 * 绝不静默返回 false——"命令说成功了但世界没变"是最难查的一类问题。
 */
public final class LevelStructures {
    /** 新格式的扩展名（Sponge Schematic v2）。 */
    private static final String SCHEMA_EXTENSION = ".schem";
    /** 旧格式（原版结构模板）的扩展名：已不再支持读取，只用来给出准确报错。 */
    private static final String LEGACY_EXTENSION = ".nbt";

    private LevelStructures() {
    }

    /** 结构操作的失败原因：{@code getMessage()} 是面向操作者的中文，命令层直接回显。 */
    public static final class Failure extends Exception {
        public Failure(String message) {
            super(message);
        }

        public Failure(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /**
     * 盒子尺寸（三边都是"含两端"的格数，最小 1）。
     *
     * <p>放在这里而不是各调用方各算一遍：负坐标 / 顺序颠倒的逆序两个端点是最容易写错的一行代码。
     *
     * <p><b>算式本体在 {@link BuildBox#spans}，全程 long</b>：{@code Math.abs(a - b) + 1} 在 int 里
     * 遇到 ±2^31 会先回绕成负数（{@code 2147483647 - (-2147483648) == -1}）再 {@code abs} 变正，
     * 于是"请求 ±2^31"得到 {@code 2}，尺寸闸全放行。跨度超过 int 表达范围时 {@link BuildBox#sizeOf}
     * 直接抛 {@link IllegalArgumentException}（不许夹到上限）；命令层另有一道显式拒绝，见
     * {@link #capture}。
     */
    public static Vec3i sizeOf(BlockPos from, BlockPos to) {
        return BuildBox.sizeOf(from, to);
    }

    /**
     * 捕获：把 {@code [from, to]} 盒子（含两端）存成 {@code schemFile}，<b>不捕获实体</b>。
     *
     * <p>逐格读方块状态，取 {@link BlockStateParser#serialize} 的字符串形式当调色板键
     * （{@code minecraft:oak_stairs[facing=north,half=bottom]}）——这与 Sponge 规格里的
     * {@code Palette} 键一致，也是摆放时能被 {@link BlockStateParser#parseForBlock} 原样解析回去的形式。
     * <b>空气也是调色板里的一项</b>：摆放时"这里本来没东西"必须是一条信息，否则结构摆进已有地形会留下残块。
     *
     * <p>盒子超出世界可建造高度时，那些格子按原版 {@code getBlockState} 的口径读成空气，
     * 尺寸仍按请求的盒子记录（与 {@link #sizeOf} 一致，level.json 的 {@code structure.size} 才能对齐）。
     *
     * @param level    读取方块的世界
     * @param from     盒子一角
     * @param to       盒子对角（顺序无所谓）
     * @param schemFile 目标文件；父目录不存在会自动创建
     * @throws Failure 单边跨度超过 {@link LevelDefinition#MAX_REGION_SPAN} / 体积溢出 int / 写盘失败
     */
    public static void capture(ServerLevel level, BlockPos from, BlockPos to, Path schemFile) throws Failure {
        // 入口闸：单边跨度（long 比较）超过上限就直接失败，所有循环之前。
        // 它挡的是"跨度把 int 撑爆"——那种盒子会在后续算式里塌成一个很小的假盒子，
        // 于是"捕获成功"而文件里根本不是玩家框的那片（错盒子比拒绝危险得多）。
        long[] spans = BuildBox.spans(from, to);
        if (!BuildBox.fitsSpan(spans, LevelDefinition.MAX_REGION_SPAN)) {
            throw new Failure("盒子单边跨度超过上限 " + LevelDefinition.MAX_REGION_SPAN + " 格：实际 "
                    + spans[0] + "×" + spans[1] + "×" + spans[2] + "（含两端）");
        }
        BlockPos corner = minCorner(from, to);
        Vec3i size = sizeOf(from, to);
        ensureChunksLoaded(level, corner, size);

        int width = size.getX();
        int height = size.getY();
        int length = size.getZ();
        long volume = (long) width * height * length;
        if (volume > Integer.MAX_VALUE) {
            throw new Failure("结构太大，单次捕获不下：" + width + "×" + height + "×" + length + "（" + volume + " 格）");
        }
        HolderLookup.Provider registries = level.registryAccess();
        Map<BlockState, Integer> paletteIds = new HashMap<>();
        List<String> palette = new ArrayList<>();
        int[] blockData = new int[(int) volume];
        List<SpongeSchematic.BlockEntity> blockEntities = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int z = 0; z < length; z++) {
                for (int x = 0; x < width; x++) {
                    BlockPos pos = corner.offset(x, y, z);
                    BlockState state = level.getBlockState(pos);
                    Integer id = paletteIds.get(state);
                    if (id == null) {
                        id = palette.size();
                        palette.add(BlockStateParser.serialize(state));
                        paletteIds.put(state, id);
                    }
                    blockData[SpongeSchematic.indexOf(x, y, z, width, length)] = id;
                    if (state.hasBlockEntity()) {
                        BlockEntity blockEntity = level.getBlockEntity(pos);
                        if (blockEntity != null) {
                            blockEntities.add(toBlockEntity(blockEntity, x, y, z, registries));
                        }
                    }
                }
            }
        }

        int dataVersion = SharedConstants.getCurrentVersion().getDataVersion().getVersion();
        CompoundTag tag = SpongeSchematic.encode(width, height, length, dataVersion, palette, blockData, blockEntities);
        try {
            Path parent = schemFile.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            NbtIo.writeCompressed(tag, schemFile);
        } catch (IOException e) {
            throw new Failure("写入结构文件失败：" + describe(schemFile) + "（" + describe(e) + "）", e);
        }
    }

    /**
     * 摆放：把 {@code schemFile} 摆在 {@code origin}（结构的最小角对到 origin），
     * {@code Rotation.NONE} / {@code Mirror.NONE}，<b>不生成实体</b>，也<b>不清理</b>目标区域
     * ——与原版 {@code /place structure} 同口径（更新标志同为 {@code Block.UPDATE_CLIENTS}）：
     * 重叠的方块会被覆盖（包括结构里的空气格），这是调用方必须在回显里讲清楚的事。
     *
     * <p><b>闸全部在 {@link #checkGates} 一处</b>（与 capture 侧同一批纯函数），
     * FILL 走的是同一个方法：{@link StructureMeta#fitsFootprint} / {@link StructureMeta#fitsHeight}
     * （尺寸）与 {@link StructureMeta#fitsBuildHeight}（Y 坐标），判的是<b>尺寸</b>，与磁盘格式无关。
     * 为什么 place 也要判：结构文件可以被人<b>手工塞进</b>关卡目录，而 place 是唯一真正改世界的操作
     * ——让一个 300×300 的结构落地会加载 361 个区块。只在 capture 侧设闸、这条路径能绕过去，
     * 那个闸就是装饰。
     *
     * @param level     摆放的目标世界
     * @param schemFile Sponge 结构文件；不存在 / 读不动 / 内容坏掉都算失败
     * @param origin    最小角的目标坐标
     * @throws Failure 文件不存在（或只剩旧格式文件）/ 内容无法解析 / 超出足迹与世界高度上限
     */
    public static void place(ServerLevel level, Path schemFile, BlockPos origin) throws Failure {
        SpongeSchematic.Decoded decoded = readDecoded(schemFile);
        checkGates(level, decoded.width(), decoded.height(), decoded.length(), origin);
        StructureTemplate template = buildTemplate(level, decoded, schemFile);
        ensureChunksLoaded(level, origin, new Vec3i(decoded.width(), decoded.height(), decoded.length()));
        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setMirror(Mirror.NONE)
                .setRotation(Rotation.NONE)
                .setIgnoreEntities(true);
        // 随机源固定成常量：旋转/镜像都是 NONE、只有一套 palette，随机只影响"随机方块"处理器，
        // 把种子钉死让摆放结果可复现（同一份结构摆两次结果一致才好排查）
        boolean placed = template.placeInWorld(level, origin, origin, settings, RandomSource.create(0L), Block.UPDATE_CLIENTS);
        if (!placed) {
            throw new Failure("摆放失败：结构文件里没有可放置的方块");
        }
    }

    /**
     * 读结构文件，做成**可写入**的形态（FILL 用）：调色板已解析成 {@link BlockState}，
     * block entity 已按 Sponge 索引归位，三道闸已经判过。
     *
     * <p>**为什么先做这一步再落盘 {@code buildBox}**：命令层拿到的第一个可执行结论必须是
     * "这份结构到底能不能摆"——文件不在 / 内容坏掉 / 超出门禁，任何一条都必须在写记录、写方块
     * 之前失败（绝不建空盒子，也绝不因为"先记了个盒子"再报错而留下半套状态）。
     *
     * <p>调色板解析与 {@code place} 走的是同一段代码（{@link #parsePalette}），
     * 不复制第二份：两处各解析一遍，哪天解析口径改了就会"place 能摆、build 摆不出来"。
     *
     * @param level  目标世界（只用它的注册表与可建造高度）
     * @param schemFile 结构文件
     * @param origin 目标最小角（只用来判世界高度闸；盒子尺寸由结构文件决定）
     * @throws Failure 文件不存在 / 旧格式 / 读盘或解码失败 / 超出门禁 / 调色板里有认不出的方块
     */
    public static Loaded load(ServerLevel level, Path schemFile, BlockPos origin) throws Failure {
        SpongeSchematic.Decoded decoded = readDecoded(schemFile);
        checkGates(level, decoded.width(), decoded.height(), decoded.length(), origin);
        List<BlockState> palette = parsePalette(level.holderLookup(Registries.BLOCK), decoded.palette(), schemFile);
        boolean[] paletteAir = new boolean[palette.size()];
        for (int index = 0; index < paletteAir.length; index++) {
            paletteAir[index] = palette.get(index).isAir();
        }
        FillSource source = FillSource.of(decoded.width(), decoded.height(), decoded.length(),
                decoded.palette(), paletteAir, decoded.blockData());
        return new Loaded(decoded, palette, source);
    }

    /**
     * 结构文件的"可写入"形态：解码结果 + 已解析的调色板 + 按 Sponge 索引归位的 block entity。
     *
     * <p>block entity 的负载保持文件里的原样（**不含** x/y/z，见 {@link #toBlockEntity}）：
     * 结构可以摆到任何 origin，负载里的绝对坐标永远是错的，写回时必须按目标坐标重新补齐。
     */
    public static final class Loaded {
        private final List<BlockState> palette;
        private final FillSource source;
        private final Map<Integer, SpongeSchematic.BlockEntity> blockEntities;

        private Loaded(SpongeSchematic.Decoded decoded, List<BlockState> palette, FillSource source) {
            this.palette = List.copyOf(palette);
            this.source = source;
            this.blockEntities = indexBlockEntities(decoded);
        }

        public FillSource source() {
            return source;
        }

        /** 调色板下标 → 方块状态（与 {@link FillSource#paletteIndexAt} 配平）。 */
        public List<BlockState> palette() {
            return palette;
        }

        /** 目标 origin → 与结构文件**同尺寸**的盒子（尺寸只来自文件，{@code level.json} 的元数据不作数）。 */
        public BuildBox boxAt(BlockPos origin) {
            return source.boxAt(origin);
        }

        /** Sponge 索引（见 {@link SpongeSchematic#indexOf}）→ 该格的 block entity；没有则 {@code null}。 */
        @Nullable
        public SpongeSchematic.BlockEntity blockEntityAt(int index) {
            return blockEntities.get(index);
        }

        private static Map<Integer, SpongeSchematic.BlockEntity> indexBlockEntities(SpongeSchematic.Decoded decoded) {
            Map<Integer, SpongeSchematic.BlockEntity> map = new HashMap<>();
            for (SpongeSchematic.BlockEntity entity : decoded.blockEntities()) {
                BlockPos pos = entity.pos();
                if (pos.getX() < 0 || pos.getX() >= decoded.width()
                        || pos.getY() < 0 || pos.getY() >= decoded.height()
                        || pos.getZ() < 0 || pos.getZ() >= decoded.length()) {
                    // 越界的 Pos 不可信（文件被动过）：丢掉它，别让它霸占别人的格子
                    continue;
                }
                map.put(SpongeSchematic.indexOf(pos.getX(), pos.getY(), pos.getZ(),
                        decoded.width(), decoded.length()), entity);
            }
            return map;
        }
    }

    /**
     * 数盒子里的非空气方块数（{@code level.json} 的 {@code structure.blocks}）。
     *
     * <p>按区块段跳过整段只有空气的段：虚空或超平坦世界里绝大多数段是空的，不跳的话
     * 256×256×384 的盒子要跑 2500 万次 {@code getBlockState}。Y 方向先钳到世界可建造高度内
     * （盒子越界部分是空气，数了也是白数）。
     *
     * @return 非空气方块数（盒子越界部分不计）
     */
    public static long countNonAir(ServerLevel level, BlockPos from, BlockPos to) {
        BlockPos corner = minCorner(from, to);
        Vec3i size = sizeOf(from, to);
        int minX = corner.getX();
        int minZ = corner.getZ();
        int maxX = minX + size.getX() - 1;
        int maxZ = minZ + size.getZ() - 1;
        int minY = Math.max(corner.getY(), level.getMinBuildHeight());
        int maxY = Math.min(corner.getY() + size.getY() - 1, level.getMaxBuildHeight() - 1);
        if (minY > maxY) {
            return 0L;
        }
        ensureChunksLoaded(level, corner, size);

        long count = 0L;
        for (int chunkX = SectionPos.blockToSectionCoord(minX); chunkX <= SectionPos.blockToSectionCoord(maxX); chunkX++) {
            for (int chunkZ = SectionPos.blockToSectionCoord(minZ); chunkZ <= SectionPos.blockToSectionCoord(maxZ); chunkZ++) {
                LevelChunk chunk = level.getChunk(chunkX, chunkZ);
                int startX = Math.max(minX, SectionPos.sectionToBlockCoord(chunkX));
                int endX = Math.min(maxX, SectionPos.sectionToBlockCoord(chunkX, 15));
                int startZ = Math.max(minZ, SectionPos.sectionToBlockCoord(chunkZ));
                int endZ = Math.min(maxZ, SectionPos.sectionToBlockCoord(chunkZ, 15));
                for (int sectionY = SectionPos.blockToSectionCoord(minY);
                        sectionY <= SectionPos.blockToSectionCoord(maxY); sectionY++) {
                    LevelChunkSection section = chunk.getSection(chunk.getSectionIndexFromSectionY(sectionY));
                    if (section == null || section.hasOnlyAir()) {
                        continue;
                    }
                    int startY = Math.max(minY, SectionPos.sectionToBlockCoord(sectionY));
                    int endY = Math.min(maxY, SectionPos.sectionToBlockCoord(sectionY, 15));
                    for (int y = startY; y <= endY; y++) {
                        for (int z = startZ; z <= endZ; z++) {
                            for (int x = startX; x <= endX; x++) {
                                // 段内坐标：& 15 对负坐标同样成立（-1 & 15 == 15）
                                if (!section.getBlockState(x & 15, y & 15, z & 15).isAir()) {
                                    count++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    // ---------------------------------------------------------------- 内部工具

    /**
     * 读盘 + 解码 + 内容校验（{@code place} 与 {@link #load} 共用）。
     *
     * <p>同一个入口的另一个理由：报错口径必须一致 —— 同一个坏文件，不管走 place 还是 build，
     * 操作者看到的第一句话都该是"文件不存在 / 旧格式别再用了 / 内容无法解析"。
     */
    private static SpongeSchematic.Decoded readDecoded(Path schemFile) throws Failure {
        if (!Files.isRegularFile(schemFile)) {
            Path legacy = legacySibling(schemFile);
            if (Files.isRegularFile(legacy)) {
                // 旧格式（原版结构模板）的解析已经整段删掉：留着半吊子兼容，只会在方块状态 id 变化时悄悄读错
                throw new Failure("旧格式已不再支持（" + describe(legacy) + "），请重新 capture 这个关卡的结构");
            }
            throw new Failure("结构文件不存在：" + describe(schemFile));
        }
        CompoundTag tag;
        try {
            // 上限交给原版的 NbtAccounter（unlimitedHeap 与结构方块读盘一致）：结构文件由我们自己写，
            // 这里多一道配额只会在超大结构上误报
            tag = NbtIo.readCompressed(schemFile, NbtAccounter.unlimitedHeap());
        } catch (IOException e) {
            throw new Failure("读取结构文件失败：" + describe(schemFile) + "（" + describe(e) + "）", e);
        }
        SpongeSchematic.Decoded decoded = SpongeSchematic.decode(tag);
        if (!decoded.ok()) {
            throw new Failure("结构文件内容无法解析：" + describe(schemFile) + "（"
                    + String.join("；", decoded.issues()) + "）");
        }
        return decoded;
    }

    /**
     * 三道闸，{@code place} 与 {@link #load} 共用（判的全是 {@link StructureMeta} 里的纯函数）。
     *
     * <ol>
     *   <li><b>足迹与高度</b>（{@code fitsFootprint} / {@code fitsHeight}）：单边 ≤ 256、竖直 ≤ 世界高度。
     *       文件可能被人手工塞进关卡目录，而这两条路径都真的改世界——只拦 capture 等于没拦；</li>
     *   <li><b>世界高度坐标</b>（{@code fitsBuildHeight}）：盒子整段落在
     *       {@code [minBuildHeight, maxBuildHeight)} 内。越界部分写了也是空气，只会让"做好了"变成假话；</li>
     *   <li><b>体积上限</b>（{@code StructureMeta.maxVolume}）：已被前两道<b>蕴含</b>
     *       （256 × 256 × 世界高度 正是那个上限），所以不重复判一遍 —— 这里留一句说明，
     *       免得读代码的人以为漏了。</li>
     * </ol>
     *
     * @param origin 盒子最小角（只关心 Y，但整角传进来更好读）
     */
    static void checkGates(ServerLevel level, int sizeX, int sizeY, int sizeZ, BlockPos origin) throws Failure {
        int minBuildHeight = level.getMinBuildHeight();
        int maxBuildHeight = level.getMaxBuildHeight();
        if (!StructureMeta.fitsFootprint(sizeX, sizeZ, StructureMeta.MAX_FOOTPRINT)
                || !StructureMeta.fitsHeight(sizeY, minBuildHeight, maxBuildHeight)) {
            throw new Failure("结构尺寸超出上限：实际 " + sizeX + "×" + sizeY + "×" + sizeZ
                    + "，上限 " + StructureMeta.MAX_FOOTPRINT + "×"
                    + (maxBuildHeight - minBuildHeight) + "×" + StructureMeta.MAX_FOOTPRINT);
        }
        int boxMinY = origin.getY();
        int boxMaxY = origin.getY() + sizeY - 1;
        if (!StructureMeta.fitsBuildHeight(boxMinY, boxMaxY, minBuildHeight, maxBuildHeight)) {
            // 文案与 place 时代保持一字不差：这条 Failure 是操作者看到的那句话，不该被重构顺手改掉
            throw new Failure("摆放范围超出世界可建造高度：Y " + boxMinY + ".." + boxMaxY
                    + "，世界范围是 " + minBuildHeight + ".." + (maxBuildHeight - 1));
        }
    }

    /**
     * 调色板文本 → 方块状态。{@code place} 与 {@link #load} 共用这一段，不复制第二份。
     *
     * @throws Failure 有认不出的方块状态（说明文件与当前版本不兼容，不能猜一个默认方块顶上去）
     */
    static List<BlockState> parsePalette(HolderLookup<Block> blocks, List<String> palette, Path file) throws Failure {
        List<BlockState> states = new ArrayList<>(palette.size());
        for (String text : palette) {
            try {
                states.add(BlockStateParser.parseForBlock(blocks, text, false).blockState());
            } catch (CommandSyntaxException e) {
                throw new Failure("结构文件里的方块状态无法识别：" + text + "（" + describe(e) + "）", e);
            }
        }
        return states;
    }

    /**
     * 把解码结果拼成 {@link StructureTemplate}。
     *
     * <p><b>为什么先拼原版结构 tag 再 {@code load}</b>：{@link StructureTemplate} 的
     * {@code palettes} 字段是 {@code private final}、内部 {@code Palette} 的构造器是包私有，
     * 外部没有合法的注入点；{@code load(HolderGetter, CompoundTag)} 是公开入口，
     * 走它等价于"把结构读回来"，且 block entity、方块状态、尺寸全由 MC 自己解释。
     */
    private static StructureTemplate buildTemplate(ServerLevel level, SpongeSchematic.Decoded decoded, Path file)
            throws Failure {
        HolderLookup<Block> blocks = level.holderLookup(Registries.BLOCK);
        List<BlockState> states = parsePalette(blocks, decoded.palette(), file);
        CompoundTag vanillaTag = toStructureTag(decoded, states);
        StructureTemplate template = new StructureTemplate();
        try {
            template.load(blocks, vanillaTag);
        } catch (RuntimeException e) {
            // palette 里的方块 id 认不出 / 数据结构坏掉都会在这里抛：不能让它冒到命令层变成一句 stacktrace
            throw new Failure("结构文件内容无法解析：" + describe(file) + "（" + describe(e) + "）", e);
        }
        return template;
    }

    /**
     * Sponge 解码结果 → 原版结构模板的内存 tag（{@code size} / {@code palette} / {@code blocks}）。
     *
     * <p>每个位置都写一条 {@code blocks} 记录，<b>空气也写</b>：这与换格式前的行为一致
     * （原版 {@code fillFromWorld} 也是逐格记录），摆放时"结构里的空气"同样会覆盖目标地形。
     * block entity 的 nbt 挂在对应位置的方块条目上（原版格式如此），位置以 Sponge 的 {@code Pos} 为准。
     */
    private static CompoundTag toStructureTag(SpongeSchematic.Decoded decoded, List<BlockState> states) {
        int width = decoded.width();
        int height = decoded.height();
        int length = decoded.length();
        CompoundTag root = new CompoundTag();
        ListTag sizeTag = new ListTag();
        sizeTag.add(IntTag.valueOf(width));
        sizeTag.add(IntTag.valueOf(height));
        sizeTag.add(IntTag.valueOf(length));
        root.put(StructureTemplate.SIZE_TAG, sizeTag);

        ListTag paletteTag = new ListTag();
        for (BlockState state : states) {
            paletteTag.add(NbtUtils.writeBlockState(state));
        }
        root.put(StructureTemplate.PALETTE_TAG, paletteTag);

        Map<Integer, CompoundTag> entityTags = new HashMap<>();
        for (SpongeSchematic.BlockEntity entity : decoded.blockEntities()) {
            int x = entity.pos().getX();
            int y = entity.pos().getY();
            int z = entity.pos().getZ();
            if (x < 0 || x >= width || y < 0 || y >= height || z < 0 || z >= length) {
                // 越界的 Pos 不可信（文件被动过）：丢掉它，别让它霸占别人的格子
                continue;
            }
            CompoundTag nbt = entity.data().copy();
            nbt.putString("id", entity.id());
            entityTags.put(SpongeSchematic.indexOf(x, y, z, width, length), nbt);
        }

        int[] blockData = decoded.blockData();
        ListTag blocksTag = new ListTag();
        for (int y = 0; y < height; y++) {
            for (int z = 0; z < length; z++) {
                for (int x = 0; x < width; x++) {
                    int index = SpongeSchematic.indexOf(x, y, z, width, length);
                    CompoundTag blockTag = new CompoundTag();
                    ListTag posTag = new ListTag();
                    posTag.add(IntTag.valueOf(x));
                    posTag.add(IntTag.valueOf(y));
                    posTag.add(IntTag.valueOf(z));
                    blockTag.put(StructureTemplate.BLOCK_TAG_POS, posTag);
                    blockTag.putInt(StructureTemplate.BLOCK_TAG_STATE, blockData[index]);
                    CompoundTag nbt = entityTags.get(index);
                    if (nbt != null) {
                        blockTag.put(StructureTemplate.BLOCK_TAG_NBT, nbt);
                    }
                    blocksTag.add(blockTag);
                }
            }
        }
        root.put(StructureTemplate.BLOCKS_TAG, blocksTag);
        return root;
    }

    /** 世界里的 block entity → Sponge 的 block entity 条目（{@code Id} + 相对坐标 + 负载）。 */
    private static SpongeSchematic.BlockEntity toBlockEntity(BlockEntity blockEntity, int x, int y, int z,
            HolderLookup.Provider registries) {
        CompoundTag saved = blockEntity.saveWithFullMetadata(registries);
        String id = saved.getString("id");
        // id / x / y / z 由 Sponge 的 Id 与 Pos 两个字段承担，负载里再留一份只会两处打架
        saved.remove("id");
        saved.remove("x");
        saved.remove("y");
        saved.remove("z");
        return new SpongeSchematic.BlockEntity(new BlockPos(x, y, z), id, saved);
    }

    private static BlockPos minCorner(BlockPos from, BlockPos to) {
        return new BlockPos(Math.min(from.getX(), to.getX()),
                Math.min(from.getY(), to.getY()),
                Math.min(from.getZ(), to.getZ()));
    }

    /** 对包围盒覆盖到的区块逐个同步加载（{@code getChunk} 会按需生成），避免在未加载区块上读写方块。 */
    private static void ensureChunksLoaded(ServerLevel level, BlockPos corner, Vec3i size) {
        if (size.getX() < 1 || size.getY() < 1 || size.getZ() < 1) {
            return;
        }
        ChunkPos min = new ChunkPos(corner);
        ChunkPos max = new ChunkPos(corner.offset(size.getX() - 1, size.getY() - 1, size.getZ() - 1));
        ChunkPos.rangeClosed(min, max).forEach(pos -> level.getChunk(pos.x, pos.z));
    }

    /**
     * 与 {@code schemFile} 同名的旧格式文件（{@code structure.schem} ↔ 同名 {@code .nbt}）。
     *
     * <p>旧格式的读取已经删掉，这个路径只用在"文件不在"的报错里：说"文件不存在"会把
     * "你还没重新 capture"变成一句误导。
     */
    private static Path legacySibling(Path schemFile) {
        String name = schemFile.getFileName().toString();
        String base = name.endsWith(SCHEMA_EXTENSION)
                ? name.substring(0, name.length() - SCHEMA_EXTENSION.length())
                : name;
        return schemFile.resolveSibling(base + LEGACY_EXTENSION);
    }

    private static String describe(Path path) {
        return path.toAbsolutePath().toString();
    }

    private static String describe(Throwable error) {
        return error.getMessage() == null ? error.toString() : error.getMessage();
    }
}
