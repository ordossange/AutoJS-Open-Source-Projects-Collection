package org.lingZero.battle;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.ByteArrayTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

/**
 * Sponge Schematic v2（{@code .schem}）的纯格式编解码：尺寸 + 调色板 + LEB128 varint 索引 + block entity。
 *
 * <p><b>为什么不继续用原版结构格式</b>：原版 {@code StructureTemplate} 给盒子里的<b>每一个位置</b>
 * 写一条记录（连空气都写），实测 {@code 300×2×300} 且只有 9 个方块的结构压完还有 523 KB，
 * 按比例外推 {@code 256×256×320} 约 70 MB。Sponge 只存"每格一个 varint 调色板索引"，
 * 均匀区域 gzip 后趋近于 0。
 *
 * <p><b>为什么放在 {@code battle}</b>：这里是纯逻辑（给定尺寸 / 调色板字符串 / 索引数组就是确定的 NBT），
 * 不碰世界、不碰注册表，因此能被<b>裸 JVM</b> 的 {@code /ap selftest} 覆盖。分层红线 1 只禁
 * {@code battle} 依赖<b>自有包</b>，用 MC 的 NBT 类不算违规——本类连 {@code org.lingZero} 都不 import。
 *
 * <p><b>互通边界</b>：本模组只读写自己的 v2 格式，<b>不与第三方工具互通</b>（v1 / v3 一律不读，
 * 读到就报「只支持 v2」）。名字里带 Sponge 只是因为我们借用了这个格式的存储方式来压体积，
 * 别把它当成一个通用 schem 读取器；若将来要做互通，再单独加，不要往这里塞版本分支——
 * 永远不会被执行的分支正是藏 bug 的地方。
 *
 * <p><b>两个经典坑</b>（各有专门的断言，见 {@code Selftest#testSpongeSchematic}）：
 * <ol>
 *   <li>坐标顺序是 <b>YZX</b>，不是 XYZ（见 {@link #indexOf}）；</li>
 *   <li>索引是 <b>LEB128 varint</b>，≥ 128 的索引要跨字节（见 {@link #writeVarInt}）。</li>
 * </ol>
 *
 * <p><b>解码不抛异常</b>：{@link #decode} 返回带中文问题的 {@link Decoded}（与 {@code LevelJson} 同一种风格）。
 * 结构文件是<b>可以被手工塞进关卡目录</b>的输入，缺字段 / 版本不对 / 数据截断都必须变成一句人能看懂的话，
 * 而不是命令层的一句 stacktrace。
 */
public final class SpongeSchematic {
    /** 支持的格式版本（{@code Version} 字段）：只认 v2。 */
    public static final int SCHEMA_VERSION = 2;

    /**
     * 解码体积上限（格数）。
     *
     * <p>游戏内的三道闸允许的最大体积是 {@code 256×256×384 = 25,165,824}，这里放宽到 32M 只留一点余量。
     * 它防的不是玩法，而是"文件自称 {@code 32767×32767×32767}"这种恶意尺寸：三边都是 short，
     * 乘起来是 3.5e13，直接照它分配 {@code int[]} 就是一次 OOM。
     */
    public static final long MAX_VOLUME = 32L * 1024L * 1024L;

    /**
     * 调色板索引上限：{@link #readPalette} 的入口闸。
     *
     * <p>索引是**文件内容**，也就是不可信输入。拿它直接算分配规模（{@code maxId + 1}）时：
     * {@code Integer.MAX_VALUE} 会让 {@code maxId + 1} 溢出成负数——{@code Collections.nCopies} 当场抛
     * {@link IllegalArgumentException}，穿透本类"解码绝不抛到调用方之外"的契约；
     * 而 10 亿这种"合法正数"会照它分配 4~8 GB，直接 OOM 掉服务器。
     *
     * <p>取值理由：调色板一项对应一个**不同的方块状态**，原版全部方块状态也只有数千个，
     * 65536 已远超任何真实结构；同时 65536 项的 {@code ArrayList} 撑满也只有约 0.25 MB，
     * 闸内输入无论怎么填都不会 OOM。
     */
    private static final int MAX_PALETTE_SIZE = 1 << 16;

    /** 三边都存成 short，取值范围由此确定。 */
    private static final int MAX_DIMENSION = Short.MAX_VALUE;

    /** LEB128 用 7 位有效位，5 个字节足够覆盖正 int；超过就是不合法数据，不能一直读下去。 */
    private static final int MAX_VARINT_BYTES = 5;

    private static final String KEY_VERSION = "Version";
    private static final String KEY_DATA_VERSION = "DataVersion";
    private static final String KEY_WIDTH = "Width";
    private static final String KEY_HEIGHT = "Height";
    private static final String KEY_LENGTH = "Length";
    private static final String KEY_PALETTE_MAX = "PaletteMax";
    private static final String KEY_PALETTE = "Palette";
    private static final String KEY_BLOCK_DATA = "BlockData";
    private static final String KEY_BLOCK_ENTITIES = "BlockEntities";
    private static final String KEY_ENTITY_ID = "Id";
    private static final String KEY_ENTITY_POS = "Pos";

    private SpongeSchematic() {
    }

    /**
     * 结构里的一个 block entity（箱子 / 告示牌 / 刷怪笼是关卡的一部分，必须跟着结构走）。
     *
     * @param pos  相对结构最小角的坐标（{@code Pos}，与 YZX 无关）
     * @param id   方块实体类型 id（如 {@code minecraft:chest}）
     * @param data 除 {@code Id} / {@code Pos} 之外的负载（物品、告示牌文字……）
     */
    public record BlockEntity(BlockPos pos, String id, CompoundTag data) {
        public BlockEntity {
            Objects.requireNonNull(pos, "pos");
            Objects.requireNonNull(id, "id");
            data = data == null ? new CompoundTag() : data.copy();
        }
    }

    /**
     * 解码结果。
     *
     * @param width          X 边长（≥ 1；解码失败时为 0）
     * @param height         Y 边长（≥ 1；解码失败时为 0）
     * @param length         Z 边长（≥ 1；解码失败时为 0）
     * @param palette        调色板：下标是索引值，元素是方块状态字符串
     * @param blockData      按 YZX 排的调色板索引数组，长度 = {@code width × height × length}
     * @param blockEntities  block entity 列表（可能为空）
     * @param issues         面向操作者的中文问题；非空即解码失败
     */
    public record Decoded(int width, int height, int length, List<String> palette, int[] blockData,
            List<BlockEntity> blockEntities, List<String> issues) {
        public Decoded {
            palette = List.copyOf(palette);
            blockEntities = List.copyOf(blockEntities);
            issues = List.copyOf(issues);
        }

        public boolean ok() {
            return issues.isEmpty();
        }

        public long volume() {
            return (long) width * height * length;
        }
    }

    /**
     * 位置 → {@code BlockData} 下标：<b>YZX</b> 顺序，{@code index = (y * length + z) * width + x}。
     *
     * <p><b>这个公式写反不会报错，只会摆成转置的</b>：文件照样能被读回来、尺寸也对，但方块会落在
     * "沿另一根轴翻过来"的位置上——小盒子看不出来，{@code 300×1×300} 的地板摆完还是地板，
     * 一栋不对称的建筑才会露馅。所以规格写完就照抄，别自己重新推一遍；写错了两端自洽，
     * 往返测试也发现不了，只有按规格独立算一遍下标的断言能抓住它。
     *
     * @param x      X 偏移（{@code 0 <= x < width}）
     * @param y      Y 偏移（{@code 0 <= y < height}）
     * @param z      Z 偏移（{@code 0 <= z < length}）
     * @param width  X 边长
     * @param length Z 边长
     */
    public static int indexOf(int x, int y, int z, int width, int length) {
        return (y * length + z) * width + x;
    }

    /**
     * 把"调色板 + 索引数组"拼成 Sponge Schematic v2 的根 tag（<b>不含</b> gzip 压缩，压缩由调用方做）。
     *
     * <p>字段一个不少：{@code Version} / {@code DataVersion} / {@code Width} / {@code Height} /
     * {@code Length} / {@code PaletteMax} / {@code Palette} / {@code BlockData} / {@code BlockEntities}。
     *
     * @param width         X 边长（1..32767）
     * @param height        Y 边长（1..32767）
     * @param length        Z 边长（1..32767）
     * @param dataVersion   数据版本（{@code DataVersion}）：调用方从 {@code SharedConstants} 取，
     *                      不在这里取是为了让本类不依赖游戏启动状态（裸 JVM 也能测）
     * @param palette       方块状态字符串 → 索引就是它在列表里的下标
     * @param blockData     YZX 排的索引数组，长度必须等于体积
     * @param blockEntities block entity 列表（可为 null 或空 → 不写这个字段）
     * @throws IllegalArgumentException 尺寸 / 数组长度 / 索引越界这类<b>调用方的错</b>
     */
    public static CompoundTag encode(int width, int height, int length, int dataVersion, List<String> palette,
            int[] blockData, List<BlockEntity> blockEntities) {
        Objects.requireNonNull(palette, "palette");
        Objects.requireNonNull(blockData, "blockData");
        if (width < 1 || height < 1 || length < 1) {
            throw new IllegalArgumentException("结构尺寸至少要有 1 格：" + width + "×" + height + "×" + length);
        }
        if (width > MAX_DIMENSION || height > MAX_DIMENSION || length > MAX_DIMENSION) {
            throw new IllegalArgumentException("结构单边不能超过 " + MAX_DIMENSION + "：" + width + "×" + height + "×" + length);
        }
        long volume = (long) width * height * length;
        if (blockData.length != volume) {
            throw new IllegalArgumentException("索引数组有 " + blockData.length + " 项，与体积 " + volume + " 不一致");
        }
        if (palette.isEmpty()) {
            throw new IllegalArgumentException("调色板不能为空（空气也要占一项）");
        }
        for (int i = 0; i < blockData.length; i++) {
            if (blockData[i] < 0 || blockData[i] >= palette.size()) {
                throw new IllegalArgumentException("第 " + i + " 个位置的调色板索引 " + blockData[i]
                        + " 超出 [0, " + (palette.size() - 1) + "]");
            }
        }

        CompoundTag root = new CompoundTag();
        root.putInt(KEY_VERSION, SCHEMA_VERSION);
        root.putInt(KEY_DATA_VERSION, dataVersion);
        root.putShort(KEY_WIDTH, (short) width);
        root.putShort(KEY_HEIGHT, (short) height);
        root.putShort(KEY_LENGTH, (short) length);
        root.putInt(KEY_PALETTE_MAX, palette.size());
        CompoundTag paletteTag = new CompoundTag();
        for (int id = 0; id < palette.size(); id++) {
            paletteTag.putInt(palette.get(id), id);
        }
        root.put(KEY_PALETTE, paletteTag);
        root.put(KEY_BLOCK_DATA, new ByteArrayTag(encodeBlockData(blockData)));
        if (blockEntities != null && !blockEntities.isEmpty()) {
            ListTag list = new ListTag();
            for (BlockEntity entity : blockEntities) {
                list.add(encodeBlockEntity(entity));
            }
            root.put(KEY_BLOCK_ENTITIES, list);
        }
        return root;
    }

    /**
     * 解码一个 Sponge Schematic v2 根 tag（<b>扁平根</b>：版本与尺寸都在根上，没有包装层）。
     *
     * <p><b>只认 v2</b>：本模组只读自己写出来的文件，{@code Version != 2} 一律是明确的问题
     * （自己的文件不可能出现别的版本；真出现了也说明有人手工改过）。不做 v1 / v3 分支——
     * 那些分支永远不会被执行，只会把"该报错"的地方变成"悄悄读成别的东西"。
     *
     * <p><b>绝不抛到调用方之外</b>：{@code tag} 为 null、缺字段、版本不对、索引越界、varint 截断，
     * 全部变成 {@link Decoded#issues()} 里的一条中文问题（命令层原样回显）。
     *
     * @param tag gzip 解开后的根 tag（可以为 null）
     * @return 解码结果；{@link Decoded#ok()} 为 false 时尺寸为 0、数组为空
     */
    public static Decoded decode(CompoundTag tag) {
        List<String> issues = new ArrayList<>();
        if (tag == null) {
            issues.add("结构文件是空的（没有读到任何 NBT 数据）");
            return failed(issues);
        }
        if (!tag.contains(KEY_VERSION, Tag.TAG_INT)) {
            issues.add("缺少 Version 字段（这不是 Sponge 结构文件，或者文件已经损坏）");
            return failed(issues);
        }
        int version = tag.getInt(KEY_VERSION);
        if (version != SCHEMA_VERSION) {
            issues.add("结构文件版本是 " + version + "，本模组只支持 Sponge Schematic v" + SCHEMA_VERSION);
            return failed(issues);
        }
        int width = readDimension(tag, KEY_WIDTH, issues);
        int height = readDimension(tag, KEY_HEIGHT, issues);
        int length = readDimension(tag, KEY_LENGTH, issues);
        if (!issues.isEmpty()) {
            return failed(issues);
        }
        if (width < 1 || height < 1 || length < 1) {
            issues.add("结构尺寸至少要有一格：" + width + "×" + height + "×" + length);
            return failed(issues);
        }
        long volume = (long) width * height * length;
        if (volume > MAX_VOLUME) {
            issues.add("结构体积 " + volume + " 超过上限 " + MAX_VOLUME + "，拒绝读取（尺寸 " + width + "×" + height + "×" + length + "）");
            return failed(issues);
        }

        List<String> palette = readPalette(tag, issues);
        if (!issues.isEmpty()) {
            return failed(issues);
        }
        int[] blockData = readBlockData(tag, (int) volume, palette.size(), issues);
        if (!issues.isEmpty()) {
            return failed(issues);
        }
        List<BlockEntity> blockEntities = readBlockEntities(tag, issues);
        if (!issues.isEmpty()) {
            return failed(issues);
        }
        return new Decoded(width, height, length, palette, blockData, blockEntities, List.of());
    }

    // ---------------------------------------------------------------- 内部：写

    /** 每格一个 LEB128 varint，拼成一整块字节（Sponge 的 {@code BlockData}）。 */
    private static byte[] encodeBlockData(int[] indices) {
        ByteArrayOutputStream out = new ByteArrayOutputStream(indices.length);
        for (int index : indices) {
            writeVarInt(out, index);
        }
        return out.toByteArray();
    }

    /**
     * 写一个 LEB128 varint：每字节低 7 位是数据，最高位是"后面还有字节"。
     *
     * <p>0..127 一个字节、128..16383 两个字节、16384..2097151 三个字节——调色板一旦超过 127 项，
     * 后半段的索引就会跨字节。按固定字节宽写（比如一律写成 int）虽然也能自洽，但那不是 Sponge 格式，
     * 别的工具读不懂，文件也会白白大 4 倍。
     */
    private static void writeVarInt(ByteArrayOutputStream out, int value) {
        int remaining = value;
        while ((remaining & ~0x7F) != 0) {
            out.write((remaining & 0x7F) | 0x80);
            remaining >>>= 7;
        }
        out.write(remaining);
    }

    private static CompoundTag encodeBlockEntity(BlockEntity entity) {
        CompoundTag entry = entity.data().copy();
        // 位置以 Pos 为准：负载里残留的 x/y/z 是原版方块实体的元数据，留着只会自相矛盾
        entry.remove("x");
        entry.remove("y");
        entry.remove("z");
        entry.remove(KEY_ENTITY_ID);
        entry.putString(KEY_ENTITY_ID, entity.id());
        ListTag pos = new ListTag();
        pos.add(IntTag.valueOf(entity.pos().getX()));
        pos.add(IntTag.valueOf(entity.pos().getY()));
        pos.add(IntTag.valueOf(entity.pos().getZ()));
        entry.put(KEY_ENTITY_POS, pos);
        return entry;
    }

    // ---------------------------------------------------------------- 内部：读

    private static Decoded failed(List<String> issues) {
        return new Decoded(0, 0, 0, List.of(), new int[0], List.of(), issues);
    }

    /** 读一条尺寸：规格是 short，但 int 也接（手工改过的文件不该因为窄化成 int 就整份作废）。 */
    private static int readDimension(CompoundTag tag, String key, List<String> issues) {
        if (tag.contains(key, Tag.TAG_SHORT)) {
            return tag.getShort(key);
        }
        if (tag.contains(key, Tag.TAG_INT)) {
            return tag.getInt(key);
        }
        issues.add("缺少 " + key + " 字段（结构文件的尺寸）");
        return 0;
    }

    /** 读调色板：{@code {方块状态字符串: 索引}}，索引必须从 0 开始连续编号，否则无法当数组下标用。 */
    private static List<String> readPalette(CompoundTag tag, List<String> issues) {
        if (!(tag.get(KEY_PALETTE) instanceof CompoundTag paletteTag)) {
            issues.add("缺少 Palette 字段（调色板），或者它的类型不是 compound");
            return List.of();
        }
        Map<Integer, String> byId = new HashMap<>();
        int maxId = -1;
        for (String state : paletteTag.getAllKeys()) {
            if (!paletteTag.contains(state, Tag.TAG_INT)) {
                issues.add("Palette 里「" + state + "」的索引不是整数");
                continue;
            }
            int id = paletteTag.getInt(state);
            if (id < 0) {
                issues.add("Palette 里「" + state + "」的索引是负数：" + id);
                continue;
            }
            // 分配规模取决于这个索引，所以先挡越界值、再谈建数组（见 MAX_PALETTE_SIZE）
            if (id >= MAX_PALETTE_SIZE) {
                issues.add("Palette 里「" + state + "」的索引是 " + id + "，超过上限 " + MAX_PALETTE_SIZE + "，拒绝读取");
                continue;
            }
            String previous = byId.put(id, state);
            if (previous != null) {
                issues.add("Palette 里「" + previous + "」与「" + state + "」共用索引 " + id);
                continue;
            }
            maxId = Math.max(maxId, id);
        }
        // 连续性（0..n-1 无空洞）必须在分配之前判定：否则下面 set(越界键) 会抛 IndexOutOfBoundsException，
        // 又把一条"文件坏了"变成一次异常
        if (maxId + 1 != byId.size()) {
            for (int id = 0; id <= maxId; id++) {
                if (!byId.containsKey(id)) {
                    issues.add("Palette 缺索引 " + id + "（索引必须从 0 开始连续编号，共 " + byId.size()
                            + " 项，最大索引是 " + maxId + "）");
                    break;
                }
            }
            return List.of();
        }
        // 分配规模用 byId.size()，绝不再用 maxId + 1：后者在极端输入下会溢出成负数
        List<String> palette = new ArrayList<>(Collections.nCopies(byId.size(), (String) null));
        for (Map.Entry<Integer, String> entry : byId.entrySet()) {
            palette.set(entry.getKey(), entry.getValue());
        }
        if (tag.contains(KEY_PALETTE_MAX, Tag.TAG_INT)) {
            int declared = tag.getInt(KEY_PALETTE_MAX);
            if (declared != palette.size()) {
                issues.add("PaletteMax 写的是 " + declared + "，但调色板实际有 " + palette.size() + " 项");
            }
        } else {
            issues.add("缺少 PaletteMax 字段（调色板大小）");
        }
        return issues.isEmpty() ? List.copyOf(palette) : List.of();
    }

    /** 读 {@code BlockData}：连续解 {@code volume} 个 varint，且必须正好用完整块字节数组。 */
    private static int[] readBlockData(CompoundTag tag, int volume, int paletteSize, List<String> issues) {
        if (!tag.contains(KEY_BLOCK_DATA, Tag.TAG_BYTE_ARRAY)) {
            issues.add("缺少 BlockData 字段（每格的调色板索引）");
            return new int[0];
        }
        byte[] raw = tag.getByteArray(KEY_BLOCK_DATA);
        int[] blockData = new int[volume];
        int[] cursor = {0};
        for (int i = 0; i < volume; i++) {
            int index = readVarInt(raw, cursor);
            if (index < 0) {
                issues.add("BlockData 在第 " + i + " 个索引处提前结束（共 " + raw.length + " 字节，体积 " + volume + "）");
                return new int[0];
            }
            if (index >= paletteSize) {
                issues.add("BlockData 第 " + i + " 个索引是 " + index + "，超出调色板范围 [0, " + (paletteSize - 1) + "]");
                return new int[0];
            }
            blockData[i] = index;
        }
        if (cursor[0] != raw.length) {
            issues.add("BlockData 末尾多出 " + (raw.length - cursor[0]) + " 字节（体积 " + volume + " 的索引已经读完，"
                    + "说明 BlockData 比尺寸声明的更长）");
        }
        return blockData;
    }

    /**
     * 读一个 LEB128 varint，成功时把 {@code cursor[0]} 推到下一个字节。
     *
     * @return 索引值；字节断掉 / 超过 5 字节返回 -1（游标停在出错位置，由调用方转成问题）
     */
    private static int readVarInt(byte[] raw, int[] cursor) {
        int value = 0;
        int shift = 0;
        int position = cursor[0];
        for (int i = 0; i < MAX_VARINT_BYTES; i++) {
            if (position >= raw.length) {
                cursor[0] = raw.length;
                return -1;
            }
            int current = raw[position++] & 0xFF;
            value |= (current & 0x7F) << shift;
            if ((current & 0x80) == 0) {
                cursor[0] = position;
                return value;
            }
            shift += 7;
        }
        return -1;
    }

    private static List<BlockEntity> readBlockEntities(CompoundTag tag, List<String> issues) {
        if (!tag.contains(KEY_BLOCK_ENTITIES)) {
            return List.of();
        }
        if (!tag.contains(KEY_BLOCK_ENTITIES, Tag.TAG_LIST)) {
            issues.add("BlockEntities 字段不是列表");
            return List.of();
        }
        ListTag list = tag.getList(KEY_BLOCK_ENTITIES, Tag.TAG_COMPOUND);
        List<BlockEntity> entities = new ArrayList<>(list.size());
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompound(i);
            int[] pos = readBlockEntityPos(entry);
            if (pos == null) {
                issues.add("BlockEntities 第 " + (i + 1) + " 项缺少合法的 Pos（要 3 个整数）");
                continue;
            }
            String id = entry.getString(KEY_ENTITY_ID);
            if (id.isEmpty()) {
                issues.add("BlockEntities 第 " + (i + 1) + " 项缺少 Id（方块实体类型）");
                continue;
            }
            CompoundTag data = entry.copy();
            data.remove(KEY_ENTITY_ID);
            data.remove(KEY_ENTITY_POS);
            data.remove("x");
            data.remove("y");
            data.remove("z");
            entities.add(new BlockEntity(new BlockPos(pos[0], pos[1], pos[2]), id, data));
        }
        return entities;
    }

    /** {@code Pos} 兼容两种写法：{@code int[3]} 与 {@code list<int>}（不同工具各写一种，读的时候都认）。 */
    private static int[] readBlockEntityPos(CompoundTag entry) {
        if (entry.contains(KEY_ENTITY_POS, Tag.TAG_INT_ARRAY)) {
            int[] array = entry.getIntArray(KEY_ENTITY_POS);
            return array.length == 3 ? array : null;
        }
        if (entry.contains(KEY_ENTITY_POS, Tag.TAG_LIST)) {
            ListTag list = entry.getList(KEY_ENTITY_POS, Tag.TAG_INT);
            if (list.size() != 3) {
                return null;
            }
            return new int[] {list.getInt(0), list.getInt(1), list.getInt(2)};
        }
        return null;
    }
}
