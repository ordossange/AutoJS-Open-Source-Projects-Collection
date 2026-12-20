package org.lingZero.battle;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

/**
 * 关卡配置：红门、蓝门、可部署区、固定路径点、波次表。
 * 只描述数据，不驱动任何实体。
 *
 * <p><b>可部署区</b>（{@link #deployRegion()}）是**查找范围**，不是"可部署位"本身：
 * 真正的可部署位由世界里的 `deploy_tile` 标记方块决定，
 * 只有**落在可部署区内的标记方块**才算本关卡的可部署位（判定在 runtime/DeployService）。
 * 这样分工是因为方块看得见、摆得准；区域则限定"哪些方块属于这一关"，
 * 同时把扫描范围收敛成一个有限集合，不必扫全世界。
 */
public class LevelDefinition {
    private static final String KEY_SPAWN = "spawn";
    private static final String KEY_GATE = "gate";
    private static final String KEY_PATH = "path";
    private static final String KEY_DEPLOY_REGION = "deployRegion";
    /** 原点锚点（可选）：三个 int；缺键 ⇒ 未设定（null）。见字段 {@link #origin}。 */
    private static final String KEY_ORIGIN = "origin";
    /** 波次表：ListTag of {trigger, param, entries: ListTag of {defId, count, interval, delay}}。 */
    private static final String KEY_WAVES = "waves";
    /** 内层：触发器种类名（{@link WaveTriggerKind} 的枚举名）。 */
    private static final String KEY_TRIGGER = "trigger";
    /** 内层：触发器的 int 参数（不读 param 的种类写 0）。 */
    private static final String KEY_PARAM = "param";
    /** 内层：这一波的条目表。 */
    private static final String KEY_ENTRIES = "entries";
    /** 内层：条目里的敌人定义 id。 */
    private static final String KEY_DEF_ID = "defId";
    /** 内层：条目里的生成数量。 */
    private static final String KEY_COUNT = "count";
    /** 内层：条目里的相邻生成间隔 tick。 */
    private static final String KEY_INTERVAL = "interval";
    /** 内层：条目里的首个生成延迟 tick。 */
    private static final String KEY_DELAY = "delay";
    /** 结构元数据（{@link StructureMeta}）：{@code structure} = {size: int[3], blocks: int}。 */
    private static final String KEY_STRUCTURE = "structure";
    /** 内层：包围盒尺寸 {@code [x, y, z]}。 */
    private static final String KEY_SIZE = "size";
    /** 内层：非空气方块数。 */
    private static final String KEY_BLOCKS = "blocks";

    /**
     * 可部署区**总量**上限：单次 fill 与累计大小都受限，保证 `/ap status` / `/ap tile list` 的扫描成本有界。
     * 域规则放这里便于 Selftest 覆盖。
     */
    public static final int MAX_REGION_TILES = 8192;

    /**
     * 可部署区**单边跨度**上限：{@link #fillRegion} 的入口闸，与 {@link #MAX_REGION_TILES} 是两道独立的闸。
     *
     * <p>取值理由（为什么不是 MAX_REGION_TILES 的立方根）：
     * <ol>
     *   <li>必须 ≥ {@link #MAX_REGION_TILES}。合法的"细长条"（如 {@code 1×1×8192}）体量正好是 8192、
     *       单边却长达 8192；单边闸若按体量反推的立方根（≈20）来取，会把这些合法请求一起拒掉。</li>
     *   <li>1_000_000³ = 10^18 &lt; {@code Long.MAX_VALUE}（约 9.22×10^18）：即使三边都顶到上限，
     *       体量算式在 long 里也不会溢出，"体量闸判得准"这件事不依赖运气。</li>
     * </ol>
     * 它挡的是"跨度本身把 int 撑爆"（≥ 2^31），而不是体量——体量仍然由 {@link #MAX_REGION_TILES} 管。
     */
    public static final int MAX_REGION_SPAN = 1_000_000;

    @Nullable
    private BlockPos spawnPos;
    @Nullable
    private BlockPos gatePos;
    private final List<BlockPos> path = new ArrayList<>();
    private final Set<BlockPos> deployRegion = new LinkedHashSet<>();
    /**
     * 原点锚点（可选）：配置点相对它存偏移，绝对坐标 = 原点 + 偏移。
     *
     * <p>{@code null} 表示未设定，<b>等价于 {@link BlockPos#ZERO}</b>（偏移 == 绝对坐标，即旧档 / 旧文件口径）。
     * 它与 spawn / gate / path / region 一起落盘（{@link #save()}），是"在 A 地导出、在 B 地建出来"时
     * 整份换坐标的那个把手：{@link #layout()} 导出偏移，{@link #replaceLayout} 按新锚点整份解析，
     * 语义见 {@link LevelLayout}。
     */
    @Nullable
    private BlockPos origin;
    /**
     * 波次表（{@link WavePlan}，不可变）。**空表是合法值**——它表示"这一关还没配波次"，
     * 不影响 {@link #isConfigured()}：配置完整性仍然只看红门 / 蓝门 / 可部署区（波次不是必要条件）。
     */
    private WavePlan waves = new WavePlan(List.of());
    /**
     * 结构元数据（尺寸 + 非空气方块数）；null 表示"这一关没有结构文件"。
     *
     * <p>它跟着关卡配置一起持久化，而不是只存在 {@code level.json} 里：文件是<b>导出快照</b>，
     * 权威是这份配置。否则重开服后 {@code export} 会把 {@code structure} 段写丢，
     * 而 {@code structure.schem} 还在磁盘上——"文件有、元数据没了"这种自相矛盾最难查。
     */
    @Nullable
    private StructureMeta structure;

    @Nullable
    public BlockPos spawnPos() {
        return spawnPos;
    }

    public void setSpawnPos(BlockPos pos) {
        this.spawnPos = pos.immutable();
    }

    public void clearSpawn() {
        this.spawnPos = null;
    }

    @Nullable
    public BlockPos gatePos() {
        return gatePos;
    }

    public void setGatePos(BlockPos pos) {
        this.gatePos = pos.immutable();
    }

    public void clearGate() {
        this.gatePos = null;
    }

    public List<BlockPos> path() {
        return List.copyOf(path);
    }

    /** 幂等：同一坐标重复加入不会产生重复路径点。 */
    public void addPathPoint(BlockPos pos) {
        BlockPos immutable = pos.immutable();
        if (!path.contains(immutable)) {
            path.add(immutable);
        }
    }

    /** @return 是否确实移除了一个路径点 */
    public boolean removePathPoint(BlockPos pos) {
        return path.remove(pos);
    }

    public void clearPath() {
        path.clear();
    }

    /** 可部署区（查找范围，按加入顺序）。 */
    public List<BlockPos> deployRegion() {
        return List.copyOf(deployRegion);
    }

    public int regionTileCount() {
        return deployRegion.size();
    }

    /** 只判断"是否在查找范围内"；该格是否真的能部署还要看有没有标记方块。 */
    public boolean regionContains(BlockPos pos) {
        return deployRegion.contains(pos);
    }

    /** @return 调用后该格是否在区域内（已存在算成功；区域已满则返回 false） */
    public boolean addRegionTile(BlockPos pos) {
        BlockPos immutable = pos.immutable();
        if (deployRegion.contains(immutable)) {
            return true;
        }
        if (deployRegion.size() >= MAX_REGION_TILES) {
            return false;
        }
        deployRegion.add(immutable);
        return true;
    }

    private void addRegionTileUnchecked(BlockPos pos) {
        deployRegion.add(pos.immutable());
    }

    /** @return 是否确实移除了一格 */
    public boolean removeRegionTile(BlockPos pos) {
        return deployRegion.remove(pos);
    }

    public void clearRegion() {
        deployRegion.clear();
    }

    /**
     * 用矩形批量填充可部署区（作者便利，域模型仍是格子集合）。
     *
     * <p><b>两道闸都排在所有循环之前</b>，因为这里一旦放行一个超大的盒子就不是"慢"，而是**主线程死循环**：
     * {@code for (int x = minX; x <= maxX; x++)} 在 {@code maxX == Integer.MAX_VALUE} 时，
     * {@code x++} 会回绕到 {@code Integer.MIN_VALUE}、条件恒真，永不退出。
     * <ol>
     *   <li><b>入口闸</b>：单边跨度（long 比较）超过 {@link #MAX_REGION_SPAN} 直接拒绝。
     *       它不依赖任何后续算式正确，是"算式将来被人改坏也挡得住"的那层保险。</li>
     *   <li><b>体量闸</b>：每个减法的操作数**先转 long 再相减/相乘**。
     *       旧的 {@code (long) (maxX - minX + 1) * ...} 只把第一个括号盖住，三个减法本身仍是 int：
     *       跨度 ≥ 2^31 时先溢出成负数 → 体量为负 → 闸门放行 → 进入死循环。</li>
     * </ol>
     *
     * @return 新增的格子数；单边跨度超过 {@link #MAX_REGION_SPAN}、或体量超过 {@link #MAX_REGION_TILES} 时返回 -1
     */
    public int fillRegion(BlockPos a, BlockPos b) {
        int minX = Math.min(a.getX(), b.getX());
        int maxX = Math.max(a.getX(), b.getX());
        int minY = Math.min(a.getY(), b.getY());
        int maxY = Math.max(a.getY(), b.getY());
        int minZ = Math.min(a.getZ(), b.getZ());
        int maxZ = Math.max(a.getZ(), b.getZ());
        long dx = (long) maxX - minX + 1;
        long dy = (long) maxY - minY + 1;
        long dz = (long) maxZ - minZ + 1;
        if (dx > MAX_REGION_SPAN || dy > MAX_REGION_SPAN || dz > MAX_REGION_SPAN) {
            return -1;
        }
        long volume = dx * dy * dz;
        if (volume > MAX_REGION_TILES) {
            return -1;
        }
        // 先数出真正新增的格子数（重叠不重复计），再判断总量上限，避免"先写一半再失败"
        int fresh = 0;
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (!deployRegion.contains(new BlockPos(x, y, z))) {
                        fresh++;
                    }
                }
            }
        }
        if (deployRegion.size() + fresh > MAX_REGION_TILES) {
            return -1;
        }
        int before = deployRegion.size();
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    addRegionTile(new BlockPos(x, y, z));
                }
            }
        }
        return deployRegion.size() - before;
    }

    // ---------------------------------------------------------------- 原点与相对坐标

    /** 原点锚点；{@code null} = 未设定（等价于 {@link BlockPos#ZERO}，偏移 == 绝对坐标）。 */
    @Nullable
    public BlockPos origin() {
        return origin;
    }

    /** {@code null} 等价于"未设定"：{@link #layout()} 此后按 {@link BlockPos#ZERO} 换算。 */
    public void setOrigin(@Nullable BlockPos origin) {
        this.origin = origin == null ? null : origin.immutable();
    }

    /**
     * 把当前布局导出成<b>偏移</b>形态（导出的 {@code level.json} 存的就是这个形状）：
     * 每个点减去 {@link #origin()}（未设定时按 {@link BlockPos#ZERO}），返回值的 {@code origin} 字段
     * 填实际用到的锚点（未设定则为 {@link BlockPos#ZERO}，不会是 null）。
     *
     * <p>减法在 long 里算，结果超出 int 范围时抛 {@link IllegalArgumentException}——
     * 静默回绕写进文件里的就是另一个世界坐标，比报错难查得多。
     *
     * @return 当前布局的偏移形态（不可变；本对象不受影响）
     */
    public LevelLayout layout() {
        BlockPos anchor = origin == null ? BlockPos.ZERO : origin;
        List<BlockPos> pathOffsets = new ArrayList<>(path.size());
        for (BlockPos pos : path) {
            pathOffsets.add(offsetFrom(pos, anchor));
        }
        List<BlockPos> regionOffsets = new ArrayList<>(deployRegion.size());
        for (BlockPos pos : deployRegion) {
            regionOffsets.add(offsetFrom(pos, anchor));
        }
        return new LevelLayout(
                spawnPos == null ? null : offsetFrom(spawnPos, anchor),
                gatePos == null ? null : offsetFrom(gatePos, anchor),
                pathOffsets,
                regionOffsets,
                anchor);
    }

    /**
     * 整份替换布局：把 layout 里的偏移 + 它的 {@code origin} 解析成绝对坐标（绝对 = 原点 + 偏移），
     * 覆盖 spawn / gate / path / region，并把 {@link #origin()} 设成 {@code layout.origin()}。
     * <b>波次表与结构元数据不动</b>（它们是这一关"是什么"，不是"在哪"）。
     *
     * <p>口径与既有原子操作一致：路径点走 {@link #addPathPoint}（按坐标幂等去重），
     * 可部署区走 {@link #addRegionTile} 的规则（去重 + {@link #MAX_REGION_TILES} 上限）。
     *
     * <p><b>超上限不静默截断</b>：可部署区（去重后）超过 {@link #MAX_REGION_TILES} 格时返回
     * {@code false}，并且<b>本对象保持原样</b>（一个字段都不写）——报错与"要不要保留原布局"由调用方决定。
     * 坐标换算溢出 {@code int} 则抛 {@link IllegalArgumentException}（同样在任何写入之前）。
     *
     * @return 是否替换成功；{@code false} = 可部署区超上限、调用方负责报错
     */
    public boolean replaceLayout(LevelLayout layout) {
        BlockPos anchor = layout.origin();
        BlockPos newSpawn = layout.spawn() == null ? null : absoluteOf(anchor, layout.spawn());
        BlockPos newGate = layout.gate() == null ? null : absoluteOf(anchor, layout.gate());
        List<BlockPos> newPath = new ArrayList<>(layout.path().size());
        for (BlockPos offset : layout.path()) {
            newPath.add(absoluteOf(anchor, offset));
        }
        // 先按坐标去重再判上限：偏移去重与绝对坐标去重是同一件事（加同一个锚点是单射），不必算两遍
        Set<BlockPos> newRegion = new LinkedHashSet<>();
        for (BlockPos offset : layout.region()) {
            newRegion.add(absoluteOf(anchor, offset));
        }
        if (newRegion.size() > MAX_REGION_TILES) {
            return false;
        }
        if (newSpawn == null) {
            clearSpawn();
        } else {
            setSpawnPos(newSpawn);
        }
        if (newGate == null) {
            clearGate();
        } else {
            setGatePos(newGate);
        }
        clearPath();
        for (BlockPos pos : newPath) {
            addPathPoint(pos);
        }
        clearRegion();
        for (BlockPos pos : newRegion) {
            addRegionTile(pos);
        }
        setOrigin(anchor);
        return true;
    }

    /**
     * 只清掉<b>落在 {@code box} 内</b>的配置点：{@code spawn} / {@code gate} 在盒内就清，
     * {@code path} / {@code deployRegion} 逐点去掉盒内的那些。
     *
     * <p><b>为什么不是整份清空</b>：清理只保证<b>盒子</b>清成了空气，盒外的方块与盒外的标记点都还在世界里——
     * 而配置点本来就可以有意摆在盒外（{@code /ap level capture} 的告警正是这么说的）。
     * 拿"盒子"冒充"整个世界"去抹掉盒外的点，会把玩家没动过的配置一起删掉。
     *
     * <p><b>origin 只在整份布局清空之后才设回 null</b>（没有 spawn / gate，且 path 与 region 都空）：
     * 只要还剩任何一个点，就仍然由这个锚点解释——随便改锚会让剩下的点整体移动。
     */
    public void clearLayoutInside(BuildBox box) {
        if (spawnPos != null && box.contains(spawnPos)) {
            clearSpawn();
        }
        if (gatePos != null && box.contains(gatePos)) {
            clearGate();
        }
        path.removeIf(box::contains);
        deployRegion.removeIf(box::contains);
        if (spawnPos == null && gatePos == null && path.isEmpty() && deployRegion.isEmpty()) {
            origin = null;
        }
    }

    /**
     * 整份拷贝另一份定义的布局，<b>包括「{@link #origin()} 未设定」这个状态本身</b>
     * （{@code /ap level import} 用：命令层自己抄字段就抄错了这一位）。
     *
     * <p><b>为什么不能只靠 {@link #replaceLayout(LevelLayout)}</b>：{@link LevelLayout} 的
     * {@link LevelLayout#origin()} <b>永远非 null</b>（{@code null} 在紧凑构造器里就归一成
     * {@link BlockPos#ZERO}），所以 {@link #layout()} 传不过去"没定锚"这件事。只走 {@code replaceLayout}
     * 会让一份"未定锚"的配置在目标上凭空多出一个 {@code ZERO} 锚点 —— 绝对坐标当下是对的，看不出问题，
     * 等下次 export 写出的偏移整体落在另一个位置才发作。这个状态只能由定义自己整份搬。
     *
     * @return {@code false} = 可部署区超上限（此时目标<b>一个字段都没写</b>）
     */
    public boolean copyLayoutFrom(LevelDefinition source) {
        if (!replaceLayout(source.layout())) {
            return false;
        }
        if (source.origin() == null) {
            setOrigin(null);
        }
        return true;
    }

    /** 绝对 = 原点 + 偏移：先 long 相加，越界就抛（int 回绕会静默落到世界另一端）。 */
    private static BlockPos absoluteOf(BlockPos anchor, BlockPos offset) {
        return new BlockPos(
                checkedCoord((long) anchor.getX() + offset.getX()),
                checkedCoord((long) anchor.getY() + offset.getY()),
                checkedCoord((long) anchor.getZ() + offset.getZ()));
    }

    /** 偏移 = 绝对 − 原点：同样先 long 相减再判 int 范围。 */
    private static BlockPos offsetFrom(BlockPos absolute, BlockPos anchor) {
        return new BlockPos(
                checkedCoord((long) absolute.getX() - anchor.getX()),
                checkedCoord((long) absolute.getY() - anchor.getY()),
                checkedCoord((long) absolute.getZ() - anchor.getZ()));
    }

    /** 坐标换算的唯一出口：超出 int 范围一律抛，绝不截断。 */
    private static int checkedCoord(long value) {
        if (value < Integer.MIN_VALUE || value > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("坐标值超出 32 位整数范围：" + value);
        }
        return (int) value;
    }

    /** 波次表；没有配过波次时是空表（不是 null），调用方不必判空。 */
    public WavePlan waves() {
        return waves;
    }

    /** null 视为空表（与 {@link WavePlan} 的空列表口径一致）。 */
    public void setWaves(WavePlan waves) {
        this.waves = waves == null ? new WavePlan(List.of()) : waves;
    }

    /** 结构元数据；没有结构文件时为 null（调用方必须判空）。 */
    @Nullable
    public StructureMeta structure() {
        return structure;
    }

    /** null 等价于 {@link #clearStructure()}。 */
    public void setStructure(@Nullable StructureMeta structure) {
        this.structure = structure;
    }

    public void clearStructure() {
        this.structure = null;
    }

    /** 配置缺失项标记（展示文案由 command 层翻译，battle 层不产出用户文案）。 */
    public List<String> missingSetup() {
        List<String> missing = new ArrayList<>();
        if (spawnPos == null) {
            missing.add("spawn");
        }
        if (gatePos == null) {
            missing.add("gate");
        }
        if (deployRegion.isEmpty()) {
            missing.add("region");
        }
        return missing;
    }

    public boolean isConfigured() {
        return missingSetup().isEmpty();
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (origin != null) {
            tag.put(KEY_ORIGIN, writePos(origin));
        }
        if (spawnPos != null) {
            tag.put(KEY_SPAWN, writePos(spawnPos));
        }
        if (gatePos != null) {
            tag.put(KEY_GATE, writePos(gatePos));
        }
        ListTag pathTag = new ListTag();
        for (BlockPos pos : path) {
            pathTag.add(writePos(pos));
        }
        tag.put(KEY_PATH, pathTag);
        ListTag regionTag = new ListTag();
        for (BlockPos pos : deployRegion) {
            regionTag.add(writePos(pos));
        }
        tag.put(KEY_DEPLOY_REGION, regionTag);
        ListTag wavesTag = new ListTag();
        for (Wave wave : waves.waves()) {
            wavesTag.add(writeWave(wave));
        }
        tag.put(KEY_WAVES, wavesTag);
        if (structure != null) {
            CompoundTag structureTag = new CompoundTag();
            structureTag.put(KEY_SIZE,
                    new IntArrayTag(new int[]{structure.sizeX(), structure.sizeY(), structure.sizeZ()}));
            structureTag.putInt(KEY_BLOCKS, structure.blocks());
            tag.put(KEY_STRUCTURE, structureTag);
        }
        return tag;
    }

    public static LevelDefinition load(CompoundTag tag) {
        LevelDefinition definition = new LevelDefinition();
        // 缺键 ⇒ 未设定（null）：旧存档没有这条键，偏移 == 绝对坐标，语义与升级前逐字段相同
        definition.origin = readPos(tag.get(KEY_ORIGIN));
        definition.spawnPos = readPos(tag.get(KEY_SPAWN));
        definition.gatePos = readPos(tag.get(KEY_GATE));
        ListTag pathTag = tag.getList(KEY_PATH, Tag.TAG_INT_ARRAY);
        for (int i = 0; i < pathTag.size(); i++) {
            BlockPos pos = readPos(pathTag.get(i));
            if (pos != null) {
                definition.path.add(pos);
            }
        }
        ListTag regionTag = tag.getList(KEY_DEPLOY_REGION, Tag.TAG_INT_ARRAY);
        for (int i = 0; i < regionTag.size(); i++) {
            BlockPos pos = readPos(regionTag.get(i));
            if (pos != null) {
                // 读档不设上限：超限数据只可能来自手改文件，静默截断比保留更糟
                definition.addRegionTileUnchecked(pos);
            }
        }
        // 缺键（旧存档 / 上一版写的文件）→ 空表：波次是纯增量字段，旧档不必迁移
        definition.waves = readWaves(tag.getList(KEY_WAVES, Tag.TAG_COMPOUND));
        // 同理：缺 structure 键 → 无结构。这条键是纯增量的可选键，旧记录照读、语义不变，
        // 因此不递增 LevelRecord.CURRENT_SCHEMA（递增会让既有存档整体进 unparsed，代价与收益不成比例）。
        definition.structure = readStructure(tag.get(KEY_STRUCTURE));
        return definition;
    }

    private static Tag writeWave(Wave wave) {
        CompoundTag tag = new CompoundTag();
        tag.putString(KEY_TRIGGER, wave.trigger().kind().name());
        tag.putInt(KEY_PARAM, wave.trigger().param());
        ListTag entriesTag = new ListTag();
        for (WaveEntry entry : wave.entries()) {
            CompoundTag entryTag = new CompoundTag();
            entryTag.putString(KEY_DEF_ID, entry.defId());
            entryTag.putInt(KEY_COUNT, entry.count());
            entryTag.putInt(KEY_INTERVAL, entry.intervalTicks());
            entryTag.putInt(KEY_DELAY, entry.delayTicks());
            entriesTag.add(entryTag);
        }
        tag.put(KEY_ENTRIES, entriesTag);
        return tag;
    }

    /**
     * 读波次表。三处"坏档不炸"的口径：
     * 表项不是 Compound 时 getCompound 给空 tag（于是这一波变成开局即触发 + 空条目）；
     * 触发器名认不出时回落 {@link WaveTriggerKind#ON_LEVEL_START}；
     * 条目字段缺失时取 getString / getInt 的默认值（空 id / 0），由 {@link WaveRules#validate} 报出来。
     */
    private static WavePlan readWaves(ListTag wavesTag) {
        List<Wave> loaded = new ArrayList<>(wavesTag.size());
        for (int i = 0; i < wavesTag.size(); i++) {
            CompoundTag waveTag = wavesTag.getCompound(i);
            ListTag entryTags = waveTag.getList(KEY_ENTRIES, Tag.TAG_COMPOUND);
            List<WaveEntry> entries = new ArrayList<>(entryTags.size());
            for (int j = 0; j < entryTags.size(); j++) {
                CompoundTag entryTag = entryTags.getCompound(j);
                entries.add(new WaveEntry(entryTag.getString(KEY_DEF_ID), entryTag.getInt(KEY_COUNT),
                        entryTag.getInt(KEY_INTERVAL), entryTag.getInt(KEY_DELAY)));
            }
            WaveTriggerKind kind = parseTriggerKind(waveTag.getString(KEY_TRIGGER));
            loaded.add(new Wave(new WaveTrigger(kind, waveTag.getInt(KEY_PARAM)), entries));
        }
        return new WavePlan(loaded);
    }

    private static WaveTriggerKind parseTriggerKind(String name) {
        for (WaveTriggerKind kind : WaveTriggerKind.values()) {
            if (kind.name().equals(name)) {
                return kind;
            }
        }
        return WaveTriggerKind.ON_LEVEL_START;
    }

    /** 读结构元数据：缺键 / 类型不对 / 尺寸不是三格都当作"没有结构"（坏档不炸）。 */
    @Nullable
    private static StructureMeta readStructure(@Nullable Tag tag) {
        if (!(tag instanceof CompoundTag structureTag)) {
            return null;
        }
        BlockPos size = readPos(structureTag.get(KEY_SIZE));
        if (size == null) {
            return null;
        }
        return new StructureMeta(size.getX(), size.getY(), size.getZ(), structureTag.getInt(KEY_BLOCKS));
    }

    private static Tag writePos(BlockPos pos) {
        return new IntArrayTag(new int[]{pos.getX(), pos.getY(), pos.getZ()});
    }

    @Nullable
    private static BlockPos readPos(@Nullable Tag tag) {
        if (tag instanceof IntArrayTag array && array.size() == 3) {
            int[] values = array.getAsIntArray();
            return new BlockPos(values[0], values[1], values[2]);
        }
        return null;
    }
}
