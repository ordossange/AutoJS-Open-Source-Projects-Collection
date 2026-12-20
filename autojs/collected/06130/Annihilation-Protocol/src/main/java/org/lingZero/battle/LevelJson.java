package org.lingZero.battle;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;

/**
 * 关卡定义的 JSON 编解码（文件格式 {@code format: 3}，字段顺序固定；{@code format: 1} / {@code 2} 仍可读）。
 *
 * <p><b>分层红线 1 的有意例外</b>：本类 import 了 {@code com.google.gson}。红线 1 禁止的是
 * {@code battle} 依赖<b>其他自有包</b>（那会让规则无法在裸 JVM 的 {@code /ap selftest} 里覆盖）；
 * Gson 是 <b>Minecraft 自带的第三方库</b>，不引入任何自有包耦合，而手写 JSON 解析器
 * （转义、数字、嵌套）是更糟的选择。把编解码放在 {@code battle} 的另一个理由：它是纯逻辑，
 * 能被 Selftest 直接覆盖（方案 §4）。
 *
 * <p>三条口径支撑"往返恒等"（{@code export -> import -> export} 两次输出逐字符相同，方案 §5）：
 * <ul>
 *   <li><b>字段顺序固定</b>：{@code format / origin / name / spawn / gate / deployRegion / path / waves / structure}，
 *       逐层同理（{@code trigger} 在 {@code entries} 之前，{@code kind} 在 {@code param} 之前）；</li>
 *   <li><b>数值只写整数</b>：坐标与所有计数都是 int，绝不写浮点（{@code 204} 而不是 {@code 204.0}）；</li>
 *   <li><b>省略即缺省</b>：没配的 {@code spawn} / {@code gate} 不写键，读回仍是 null，于是再写一次也不写；
 *       不读 {@code param} 的触发器种类（{@link WaveTriggerKind#usesParam()} 为假）不写这个键，
 *       读回时写了反而报错——"静默抹成 0"与"拼错键名被忽略"是同一类最难查的问题。</li>
 * </ul>
 *
 * <p><b>{@code origin} 段</b>（{@code format: 3} 新增，<b>必填</b>）：三个 int 的原点锚点。
 * {@code format: 3} 的 {@code spawn / gate / deployRegion / path} 全是<b>相对 origin 的偏移</b>，
 * 绝对世界坐标 = origin + 偏移（约定见 {@link LevelLayout}）——这样同一份文件换一个原点就能在别处建出来，
 * 配置点跟着关卡走。{@code format: 1} / {@code 2} 的文件没有这一段，坐标按<b>绝对坐标</b>解释
 * （等价于 origin 为 {@code [0, 0, 0]}，偏移 == 绝对坐标）。{@code format: 3} 缺 origin 直接报错：
 * 没有锚点就只能猜，而猜错就是把整关搬到错误的位置。
 *
 * <p><b>排版是手拼的，不是 Gson 的 pretty printer</b>：{@code setPrettyPrinting} 一定会把数组拆成
 * 一行一个数字，于是 3 格区域占 18 行、200 格区域占 2000 行——而这份文件的主要用途是放进版本库
 * 被 diff、被手改，拆行等于把这几个用途一起毁掉。所以坐标一律紧凑成 {@code [209, -48, 201]} 一格一行，
 * Gson 在这里只负责<b>字符串转义</b>（中文 / 引号 / 反斜杠都不必自己处理）。
 * Selftest 有一条排版断言锁住它：谁换回 {@code setPrettyPrinting}，那条断言立刻红。
 *
 * <p>两条与"校验"有关的边界，都刻意<b>不</b>在本类里报：
 * <ul>
 *   <li><b>空波次表不报错</b>：缺 {@code waves} 键或 {@code "waves": []} 都是合法的"这一关还没配波次"
 *       （{@link LevelDefinition#isConfigured()} 也不看波次）。因此只有表非空时才跑
 *       {@link WaveRules#validate}——它的"波次表为空"是给波次编辑路径看的问题，不是文件错误；</li>
 *   <li><b>配置完整性（spawn / gate / region）由调用方查</b>：{@link LevelDefinition#missingSetup()}
 *       不是语法错，命令层导入时自己决定要不要因此拒绝。</li>
 * </ul>
 *
 * <p>{@code name} 是<b>信息性</b>字段：关卡名的权威是<b>文件名</b>（{@code /ap level export <name>}）。
 * 写出来只是为了文件自带可读标识，导入时不拿它覆盖任何东西。
 *
 * <p><b>{@code structure} 段</b>（{@code format: 2} 新增，可选）只放<b>元数据</b>——
 * 盒子尺寸与非空气方块数（{@link StructureMeta}），结构本体是同一目录下的 {@code structure.schem}。
 * 二进制与 JSON 刻意分开：结构不能 diff，而 JSON 必须能 diff。缺这一段就是"这一关没有结构"，
 * 不报错；但 {@code format: 1} 的文件里写了它就报错——那个版本按定义没有结构文件。
 */
public final class LevelJson {
    /**
     * 当前写出的文件格式版本；{@code format} 既不是它、也不是 {@link #ABSOLUTE_FORMAT_VERSION} 或
     * {@link #LEGACY_FORMAT_VERSION} 时一律拒绝（未知版本绝不猜）。
     */
    public static final int FORMAT_VERSION = 3;

    /**
     * 仍可读的旧版本：单文件关卡（{@code <name>.json}），那时候还没有结构文件，
     * 因此读到它的 {@link DecodeResult#legacyFormat()} 为真，且不会带出结构元数据。
     * 写出永远用 {@link #FORMAT_VERSION}（读进来再导出就顺手升级了）。
     */
    public static final int LEGACY_FORMAT_VERSION = 1;

    /**
     * 仍可读的"绝对坐标"版本：{@code format: 2}（引入结构段的那一版）。
     * 它的坐标就是绝对世界坐标，因此 {@code origin} 按 {@code [0, 0, 0]} 解释（偏移 == 绝对坐标），
     * 读进来再导出即升级成带 {@code origin} 段的 {@link #FORMAT_VERSION}。
     */
    private static final int ABSOLUTE_FORMAT_VERSION = 2;

    private static final String KEY_FORMAT = "format";
    /** 原点锚点（{@code format: 3} 必填）：{@code [x, y, z]}；其余坐标都是相对它的偏移。 */
    private static final String KEY_ORIGIN = "origin";
    private static final String KEY_NAME = "name";
    private static final String KEY_SPAWN = "spawn";
    private static final String KEY_GATE = "gate";
    private static final String KEY_DEPLOY_REGION = "deployRegion";
    private static final String KEY_PATH = "path";
    private static final String KEY_WAVES = "waves";
    private static final String KEY_TRIGGER = "trigger";
    private static final String KEY_KIND = "kind";
    private static final String KEY_PARAM = "param";
    private static final String KEY_ENTRIES = "entries";
    private static final String KEY_ENEMY = "enemy";
    private static final String KEY_COUNT = "count";
    private static final String KEY_INTERVAL = "interval";
    private static final String KEY_DELAY = "delay";
    /** 结构元数据段：{@code {"size": [x, y, z], "blocks": N}}（可省略 = 这一关没有结构文件）。 */
    private static final String KEY_STRUCTURE = "structure";
    /** 内层：包围盒尺寸 {@code [x, y, z]}（必填）。 */
    private static final String KEY_SIZE = "size";
    /** 内层：非空气方块数（可省略 = 0）。 */
    private static final String KEY_BLOCKS = "blocks";

    /**
     * 每一层的已知字段白名单（方案 §3 第 3 条）：键名拼错必须报出来，不能被静默忽略。
     * 用 List 而不是 Set 只为了错误文案里的顺序稳定。
     */
    private static final List<String> ROOT_KEYS =
            List.of(KEY_FORMAT, KEY_ORIGIN, KEY_NAME, KEY_SPAWN, KEY_GATE, KEY_DEPLOY_REGION, KEY_PATH, KEY_WAVES,
                    KEY_STRUCTURE);
    private static final List<String> STRUCTURE_KEYS = List.of(KEY_SIZE, KEY_BLOCKS);
    private static final List<String> WAVE_KEYS = List.of(KEY_TRIGGER, KEY_ENTRIES);
    private static final List<String> TRIGGER_KEYS = List.of(KEY_KIND, KEY_PARAM);
    private static final List<String> ENTRY_KEYS = List.of(KEY_ENEMY, KEY_COUNT, KEY_INTERVAL, KEY_DELAY);

    /**
     * <b>只用来做字符串转义</b>（{@code GSON.toJson(字符串)} 直接给出带引号的转义字面量）。
     * 排版不用它：{@code setPrettyPrinting} 一定会把数组拆成一行一个数字，见 {@link #encode(String, LevelDefinition)}。
     */
    private static final Gson GSON = new Gson();

    private LevelJson() {
    }

    /**
     * 解码结果：<b>{@link #definition()} 与 {@link #issues()} 恰有一个非空</b>。
     *
     * @param format     文件里的 {@code format} 版本（读不到 / 不合法时为 0）
     * @param name       文件里写着的 {@code name}（信息性，缺省 null；权威是文件名）
     * @param definition 解码成功时的关卡定义；失败时为 null
     * @param issues     失败时的全部中文问题（能查到的都列，不是只报第一条）；成功时为空列表
     */
    public record DecodeResult(int format, String name, LevelDefinition definition, List<String> issues) {
        public DecodeResult {
            issues = issues == null ? List.of() : List.copyOf(issues);
        }

        /** @return 是否解码成功（即 {@link #definition()} 非 null） */
        public boolean ok() {
            return definition != null;
        }

        /**
         * 是否是 {@code format: 1} 的旧版单文件关卡（那时候结构还不存在，
         * {@link org.lingZero.battle.LevelDefinition#structure()} 必然是 null）。
         */
        public boolean legacyFormat() {
            return format == LEGACY_FORMAT_VERSION;
        }

        private static DecodeResult failure(int format, List<String> issues) {
            return new DecodeResult(format, null, null, issues);
        }
    }

    /**
     * 把关卡定义写成 JSON（不含 {@code name}，也不含结尾换行）。
     *
     * @param definition 关卡定义；null 抛 NPE
     * @return 固定字段顺序的 JSON 文本
     */
    public static String encode(LevelDefinition definition) {
        return encode(null, definition);
    }

    /**
     * 把关卡定义写成 JSON，可选地带上 {@code name}（{@code origin} 之后、{@code spawn} 之前）。
     *
     * <p>{@code format: 3} 的所有坐标都写成<b>相对 {@code origin} 的偏移</b>（取自 {@link LevelDefinition#layout()}），
     * 因此同一份定义换一个原点就能整份搬到别处。</p>
     *
     * <p><b>排版是手拼的</b>：坐标一律紧凑成一行（{@code [209, -48, 201]}），区域 / 路径一格一行，
     * 波次的条目一条一行。用 Gson 的 {@code setPrettyPrinting} 会把每个数字拆成单独一行
     * （3 格区域 18 行、200 格 2000 行），而这份文件的主要用途是被 diff、被手改；Gson 在这里
     * 只负责字符串转义（见 {@link #string(String)}）。
     *
     * @param name       关卡名（信息性字段）；null 或空串表示不写这个键
     * @param definition 关卡定义；null 抛 NPE
     * @return 固定字段顺序 / 固定排版的 JSON 文本（不含结尾换行）
     */
    public static String encode(String name, LevelDefinition definition) {
        Objects.requireNonNull(definition, "definition");
        StringBuilder out = new StringBuilder(512);
        out.append("{\n");
        out.append("  \"format\": ").append(FORMAT_VERSION).append(",\n");
        // 锚点跟在 format 后面、坐标前面：读文件的人先看到"这些数字相对谁"，再看坐标本身
        LevelLayout layout = definition.layout();
        out.append("  \"origin\": ").append(inlinePos(layout.origin())).append(",\n");
        if (name != null && !name.isEmpty()) {
            out.append("  \"name\": ").append(string(name)).append(",\n");
        }
        BlockPos spawn = layout.spawn();
        if (spawn != null) {
            out.append("  \"spawn\": ").append(inlinePos(spawn)).append(",\n");
        }
        BlockPos gate = layout.gate();
        if (gate != null) {
            out.append("  \"gate\": ").append(inlinePos(gate)).append(",\n");
        }
        out.append("  \"deployRegion\": ");
        appendPositions(out, layout.region());
        out.append(",\n");
        out.append("  \"path\": ");
        appendPositions(out, layout.path());
        out.append(",\n");
        out.append("  \"waves\": ");
        appendWaves(out, definition.waves().waves());
        StructureMeta structure = definition.structure();
        if (structure != null) {
            // 结构元数据压在最后一行：它是可选的，没结构的关卡输出与 format 1 时代逐字符相同
            out.append(",\n");
            out.append("  \"structure\": {\"size\": ")
                    .append(inlineTriple(structure.sizeX(), structure.sizeY(), structure.sizeZ()))
                    .append(", \"blocks\": ").append(structure.blocks()).append("}");
        }
        out.append("\n}");
        return out.toString();
    }

    /**
     * 解析并校验关卡 JSON：<b>任何一条有问题都不产出定义</b>，并把全部问题一次列出来。
     *
     * <p>检查顺序（方案 §3）：JSON 语法 → 根节点是对象 → 未知字段 → {@code format} 版本 →
     * {@code origin} 锚点 → 各字段类型 → 坐标数组（长度 / 整数）→ {@code structure} 段 →
     * 触发器枚举名 → 条目字段 → {@link WaveRules#validate}。
     * <b>不</b>遇错即返回：结构能读下去的部分继续查，让作者一次改完。
     *
     * @param json            文件内容；null / 空白视为"文件内容为空"（不是异常）
     * @param knownEnemyDefId 判断 defId 是否为已知敌人；由调用方注入（battle 不认识 {@code entity/Definitions}）
     * @return 解码结果；不抛异常
     */
    public static DecodeResult decode(String json, Predicate<String> knownEnemyDefId) {
        Objects.requireNonNull(knownEnemyDefId, "knownEnemyDefId");
        List<String> issues = new ArrayList<>();
        JsonObject root = parseRoot(json, issues);
        if (root == null) {
            return DecodeResult.failure(0, issues);
        }
        reportUnknownKeys(root, ROOT_KEYS, "顶层", issues);
        Integer formatVersion = readFormatVersion(root, issues);
        int format = formatVersion == null ? 0 : formatVersion;
        String name = readName(root, issues);
        BlockPos origin = readOrigin(root, formatVersion, issues);
        BlockPos spawn = readPosition(root, KEY_SPAWN, issues);
        BlockPos gate = readPosition(root, KEY_GATE, issues);
        List<BlockPos> region = readPositions(root, KEY_DEPLOY_REGION, issues);
        List<BlockPos> path = readPositions(root, KEY_PATH, issues);
        StructureMeta structure = readStructure(root, issues);
        if (formatVersion != null && formatVersion == LEGACY_FORMAT_VERSION && structure != null) {
            // format 1 = 旧版单文件关卡，那时没有结构文件；写了这一节就是自相矛盾，
            // 与其静默忽略（"我明明写了却当没写"），不如当场说清楚
            issues.add(KEY_STRUCTURE + " 只有 " + KEY_FORMAT + ": " + FORMAT_VERSION + " 才支持"
                    + "（这是 " + KEY_FORMAT + ": " + LEGACY_FORMAT_VERSION + " 的单文件关卡，没有结构文件）");
        }
        JsonElement wavesElement = root.get(KEY_WAVES);
        boolean wavesReadable = wavesElement == null || wavesElement.isJsonNull() || wavesElement.isJsonArray();
        WavePlan plan = readWaves(root, issues);

        LevelDefinition definition = new LevelDefinition();
        // 绝对 = origin + 偏移：全部换算与上限判定都收在 replaceLayout 里（与 /ap level 的其他路径同一套口径）
        LevelLayout layout = new LevelLayout(spawn, gate, path, region,
                origin == null ? BlockPos.ZERO : origin);
        try {
            if (!definition.replaceLayout(layout)) {
                issues.add(KEY_DEPLOY_REGION + " 超过上限 " + LevelDefinition.MAX_REGION_TILES
                        + " 格，整份拒绝，请先缩小可部署区");
            }
        } catch (IllegalArgumentException overflow) {
            issues.add(KEY_ORIGIN + " 与偏移相加溢出（" + overflow.getMessage() + "），整份拒绝");
        }
        if (formatVersion != null
                && (formatVersion == LEGACY_FORMAT_VERSION || formatVersion == ABSOLUTE_FORMAT_VERSION)) {
            // format 1 / 2 的坐标系里没有"锚点"这回事：replaceLayout 顺手写进去的 ZERO 要撤回来，
            // 否则"未设定"与"锚点恰好是 ZERO"分不开 —— 而"未设定"本身就是 /ap level import 必须原样搬走的
            // 状态（LevelDefinition#copyLayoutFrom），也是 /ap level export 的拒绝条件。
            // 对外换算不变：null 仍按 ZERO 解析。
            definition.setOrigin(null);
        }
        definition.setWaves(plan);
        definition.setStructure(structure);
        // 空表合法（"还没配波次"），且 waves 结构本身读坏时再报"波次表为空"只会误导；
        // 因此只有"数组读得动 + 表非空"才把 WaveRules 的问题并进来（count=0 / 未知 defId / param 越界……）。
        if (wavesReadable && !plan.waves().isEmpty()) {
            issues.addAll(WaveRules.validate(plan, knownEnemyDefId));
        }
        if (!issues.isEmpty()) {
            return DecodeResult.failure(format, issues);
        }
        return new DecodeResult(format, name, definition, List.of());
    }

    // ---------------------------------------------------------------- 解析入口

    private static JsonObject parseRoot(String json, List<String> issues) {
        if (json == null || json.isBlank()) {
            issues.add("文件内容为空");
            return null;
        }
        JsonElement root;
        try {
            root = JsonParser.parseString(json);
        } catch (JsonParseException e) {
            issues.add("JSON 语法错误：" + e.getMessage());
            return null;
        } catch (RuntimeException e) {
            issues.add("读取 JSON 失败：" + e);
            return null;
        }
        if (root == null || root.isJsonNull()) {
            issues.add("文件内容为空");
            return null;
        }
        if (!root.isJsonObject()) {
            issues.add("JSON 根节点必须是对象 {...}（实际：" + describe(root) + "）");
            return null;
        }
        return root.getAsJsonObject();
    }

    /**
     * 读并校验 {@code format}。
     *
     * <p>三个版本都收：{@link #LEGACY_FORMAT_VERSION}（旧版单文件关卡）、{@link #ABSOLUTE_FORMAT_VERSION}
     * （绝对坐标）与 {@link #FORMAT_VERSION}（当前，坐标是相对 {@code origin} 的偏移）；
     * 读进来再导出即升级。其余版本一律拒绝——未知版本绝不猜，猜错就是静默改写别人的文件。
     *
     * @return 读到的版本；缺失 / 不是整数 / 不受支持时返回 null（问题已记）
     */
    @Nullable
    private static Integer readFormatVersion(JsonObject root, List<String> issues) {
        JsonElement element = root.get(KEY_FORMAT);
        if (element == null || element.isJsonNull()) {
            issues.add("缺少 " + KEY_FORMAT + " 字段（当前版本：" + FORMAT_VERSION
                    + "，仍可读的旧版：" + LEGACY_FORMAT_VERSION + "）");
            return null;
        }
        Integer version = readInt(element, KEY_FORMAT, issues);
        if (version == null) {
            return null;
        }
        if (version != FORMAT_VERSION && version != ABSOLUTE_FORMAT_VERSION
                && version != LEGACY_FORMAT_VERSION) {
            issues.add("文件格式版本 " + version + " 不受支持，可能来自更新版本（支持："
                    + LEGACY_FORMAT_VERSION + " 旧版单文件 / " + ABSOLUTE_FORMAT_VERSION + " 绝对坐标 / "
                    + FORMAT_VERSION + " 当前）");
            return null;
        }
        return version;
    }

    /**
     * 读可选的 {@code structure} 段。缺键 / 显式 null 都表示"这一关没有结构文件"，不报错。
     *
     * <p>段内则按同一套严格口径查：未知字段、{@code size} 缺失或不是三格、负尺寸、负方块数都报出来。
     * 只写 {@code {"blocks": N}} 而不写 {@code size} 尤其要报——摆与清都要尺寸，
     * 静默当成"无结构"会让作者以为自己配好了。
     */
    @Nullable
    private static StructureMeta readStructure(JsonObject root, List<String> issues) {
        JsonElement element = root.get(KEY_STRUCTURE);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        String where = KEY_STRUCTURE;
        if (!element.isJsonObject()) {
            issues.add(where + " 必须是对象 {\"" + KEY_SIZE + "\":[x,y,z],\"" + KEY_BLOCKS + "\":N}（实际："
                    + describe(element) + "）");
            return null;
        }
        JsonObject object = element.getAsJsonObject();
        reportUnknownKeys(object, STRUCTURE_KEYS, where, issues);
        JsonElement sizeElement = object.get(KEY_SIZE);
        if (sizeElement == null || sizeElement.isJsonNull()) {
            issues.add(where + " 缺少 " + KEY_SIZE + "（必须是 [x,y,z] 三个非负整数）");
            return null;
        }
        BlockPos size = readPos(sizeElement, where + "." + KEY_SIZE, issues);
        if (size == null) {
            return null;
        }
        if (size.getX() < 0 || size.getY() < 0 || size.getZ() < 0) {
            issues.add(where + "." + KEY_SIZE + " 不能为负（实际：" + describe(sizeElement) + "）");
            return null;
        }
        JsonElement blocksElement = object.get(KEY_BLOCKS);
        int blocks = 0;
        if (blocksElement != null && !blocksElement.isJsonNull()) {
            Integer value = readInt(blocksElement, where + "." + KEY_BLOCKS, issues);
            if (value == null) {
                return null;
            }
            if (value < 0) {
                // 负数被钳成 0 就是"写了个值却当没写"，与"拼错键名被忽略"是同一类问题
                issues.add(where + "." + KEY_BLOCKS + " 不能为负（实际：" + describe(blocksElement) + "）");
                return null;
            }
            blocks = value;
        }
        return new StructureMeta(size.getX(), size.getY(), size.getZ(), blocks);
    }

    private static String readName(JsonObject root, List<String> issues) {
        JsonElement element = root.get(KEY_NAME);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (!isString(element)) {
            issues.add(KEY_NAME + " 必须是字符串（实际：" + describe(element) + "）");
            return null;
        }
        return element.getAsString();
    }

    // ---------------------------------------------------------------- 坐标

    /**
     * 读 {@code origin} 锚点：{@link #FORMAT_VERSION} 的<b>必填</b>字段，缺键（或显式 null）报一条问题
     * ——没有锚点就只能猜偏移相对谁，而猜错就是把整关搬到错误的位置。
     *
     * <p>{@link #LEGACY_FORMAT_VERSION} / {@link #ABSOLUTE_FORMAT_VERSION} 的文件坐标本来就是绝对坐标，
     * 不存在这个键，按 {@link BlockPos#ZERO} 解释（偏移 == 绝对坐标，见 {@link LevelLayout}）。
     * <b>这两版里写了 {@code origin} 要报一条问题</b>：坐标按绝对解释、锚点会被忽略，静默收下会让作者
     * 以为自己已经按原点搬动了关卡，而实际一格都没动。
     *
     * @return 读到的锚点；旧版本或缺键 / 读不动时返回 null（调用方按 {@link BlockPos#ZERO} 继续解析，
     *         让其余问题也能一次列全）
     */
    @Nullable
    private static BlockPos readOrigin(JsonObject root, @Nullable Integer formatVersion, List<String> issues) {
        JsonElement element = root.get(KEY_ORIGIN);
        if (element == null || element.isJsonNull()) {
            if (formatVersion != null && formatVersion == FORMAT_VERSION) {
                issues.add("缺少 " + KEY_ORIGIN + " 字段（" + KEY_FORMAT + ": " + FORMAT_VERSION
                        + " 必须写出原点锚点 [x, y, z]：所有坐标都是相对它的偏移）");
            }
            return null;
        }
        if (formatVersion != null
                && (formatVersion == LEGACY_FORMAT_VERSION || formatVersion == ABSOLUTE_FORMAT_VERSION)) {
            // 与其静默忽略（"我明明写了锚点却当没写"），不如当场说清楚 —— 与上面 format 1 写 structure 同一口径
            issues.add(KEY_ORIGIN + " 只有 " + KEY_FORMAT + ": " + FORMAT_VERSION + " 才支持"
                    + "（这是 " + KEY_FORMAT + ": " + formatVersion + " 的文件，坐标是绝对坐标，"
                    + KEY_ORIGIN + " 会被忽略；想让关卡按原点搬动，请先导出成 "
                    + KEY_FORMAT + ": " + FORMAT_VERSION + "）");
        }
        return readPos(element, KEY_ORIGIN, issues);
    }

    private static BlockPos readPosition(JsonObject root, String key, List<String> issues) {
        JsonElement element = root.get(key);
        // 缺键与显式 null 都表示"没配这一项"：完整性由调用方查 missingSetup，不是语法错
        if (element == null || element.isJsonNull()) {
            return null;
        }
        return readPos(element, key, issues);
    }

    private static List<BlockPos> readPositions(JsonObject root, String key, List<String> issues) {
        JsonElement element = root.get(key);
        if (element == null || element.isJsonNull()) {
            return List.of();
        }
        if (!element.isJsonArray()) {
            issues.add(key + " 必须是 [x,y,z] 数组的数组（实际：" + describe(element) + "）");
            return List.of();
        }
        JsonArray array = element.getAsJsonArray();
        List<BlockPos> positions = new ArrayList<>(array.size());
        for (int i = 0; i < array.size(); i++) {
            BlockPos pos = readPos(array.get(i), key + " 第 " + (i + 1) + " 项", issues);
            if (pos != null) {
                positions.add(pos);
            }
        }
        return positions;
    }

    private static BlockPos readPos(JsonElement element, String where, List<String> issues) {
        if (!element.isJsonArray()) {
            issues.add(where + " 必须是 [x,y,z] 数组（实际：" + describe(element) + "）");
            return null;
        }
        JsonArray array = element.getAsJsonArray();
        if (array.size() != 3) {
            issues.add(where + " 必须是 [x,y,z] 三个整数（实际 " + array.size() + " 个元素）");
            return null;
        }
        int[] values = new int[3];
        boolean valid = true;
        // 三个分量都要查一遍（不是遇到第一个错就停）：作者一次就能改完
        for (int i = 0; i < 3; i++) {
            Integer value = readInt(array.get(i), where + " 第 " + (i + 1) + " 个分量", issues);
            if (value == null) {
                valid = false;
            } else {
                values[i] = value;
            }
        }
        return valid ? new BlockPos(values[0], values[1], values[2]) : null;
    }

    // ---------------------------------------------------------------- 波次

    private static WavePlan readWaves(JsonObject root, List<String> issues) {
        JsonElement element = root.get(KEY_WAVES);
        if (element == null || element.isJsonNull()) {
            return new WavePlan(List.of());
        }
        if (!element.isJsonArray()) {
            issues.add(KEY_WAVES + " 必须是数组（实际：" + describe(element) + "）");
            return new WavePlan(List.of());
        }
        JsonArray array = element.getAsJsonArray();
        List<Wave> waves = new ArrayList<>(array.size());
        for (int i = 0; i < array.size(); i++) {
            waves.add(readWave(array.get(i), i + 1, issues));
        }
        return new WavePlan(waves);
    }

    private static Wave readWave(JsonElement element, int line, List<String> issues) {
        String where = "波次 " + line;
        if (!element.isJsonObject()) {
            issues.add(where + " 必须是对象 {\"trigger\":…, \"entries\":[…]}（实际：" + describe(element) + "）");
            return new Wave(new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0), List.of());
        }
        JsonObject object = element.getAsJsonObject();
        reportUnknownKeys(object, WAVE_KEYS, where, issues);
        WaveTrigger trigger = readTrigger(object, where, issues);
        List<WaveEntry> entries = readEntries(object, where, issues);
        return new Wave(trigger, entries);
    }

    private static WaveTrigger readTrigger(JsonObject waveObject, String where, List<String> issues) {
        JsonElement element = waveObject.get(KEY_TRIGGER);
        if (element == null || element.isJsonNull()) {
            // 缺 trigger（或显式 null）＝ 开局即触发，与 WaveTrigger 的空种类口径一致
            return new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0);
        }
        if (!element.isJsonObject()) {
            issues.add(where + "：" + KEY_TRIGGER + " 必须是对象 {\"kind\":\"…\"}（实际：" + describe(element) + "）");
            return new WaveTrigger(WaveTriggerKind.ON_LEVEL_START, 0);
        }
        JsonObject trigger = element.getAsJsonObject();
        reportUnknownKeys(trigger, TRIGGER_KEYS, where + " 的 " + KEY_TRIGGER, issues);
        WaveTriggerKind kind = readTriggerKind(trigger, where, issues);
        JsonElement paramElement = trigger.get(KEY_PARAM);
        boolean hasParam = paramElement != null && !paramElement.isJsonNull();
        int param = 0;
        if (hasParam) {
            Integer value = readInt(paramElement, where + "：" + KEY_TRIGGER + "." + KEY_PARAM, issues);
            param = value == null ? 0 : value;
        }
        if (hasParam && kind != null && !kind.usesParam()) {
            // 写了却被抹成 0 = 静默失效，正是"拼错键名被忽略"的同一类问题
            issues.add(where + "：" + kind.name() + " 不读 " + KEY_PARAM + "（写了 " + describe(paramElement) + "）"
                    + "，请删掉该键或改用读 param 的触发器");
        }
        return new WaveTrigger(kind, param);
    }

    private static WaveTriggerKind readTriggerKind(JsonObject trigger, String where, List<String> issues) {
        JsonElement element = trigger.get(KEY_KIND);
        if (element == null || element.isJsonNull()) {
            issues.add(where + "：" + KEY_TRIGGER + " 缺少 " + KEY_KIND + "（可选：" + kindNames() + "）");
            return null;
        }
        if (!isString(element)) {
            issues.add(where + "：" + KEY_TRIGGER + "." + KEY_KIND + " 必须是枚举名字符串（实际：" + describe(element) + "）");
            return null;
        }
        String name = element.getAsString();
        for (WaveTriggerKind kind : WaveTriggerKind.values()) {
            if (kind.name().equals(name)) {
                return kind;
            }
        }
        issues.add(where + "：未知触发器 " + KEY_KIND + " \"" + name + "\"（可选：" + kindNames() + "）");
        return null;
    }

    private static List<WaveEntry> readEntries(JsonObject waveObject, String where, List<String> issues) {
        JsonElement element = waveObject.get(KEY_ENTRIES);
        if (element == null || element.isJsonNull()) {
            // 缺 entries 不在这里报：这一波会读成空条目，由 WaveRules.validate 报"条目为空"（同一件事只报一次）
            return List.of();
        }
        if (!element.isJsonArray()) {
            issues.add(where + "：" + KEY_ENTRIES + " 必须是数组（实际：" + describe(element) + "）");
            return List.of();
        }
        JsonArray array = element.getAsJsonArray();
        List<WaveEntry> entries = new ArrayList<>(array.size());
        for (int i = 0; i < array.size(); i++) {
            entries.add(readEntry(array.get(i), where + " 条目 " + (i + 1), issues));
        }
        return entries;
    }

    private static WaveEntry readEntry(JsonElement element, String where, List<String> issues) {
        if (!element.isJsonObject()) {
            issues.add(where + " 必须是对象 {\"enemy\":…}（实际：" + describe(element) + "）");
            return new WaveEntry("", 0, 0, 0);
        }
        JsonObject object = element.getAsJsonObject();
        reportUnknownKeys(object, ENTRY_KEYS, where, issues);
        String enemy = "";
        JsonElement enemyElement = object.get(KEY_ENEMY);
        if (enemyElement != null && !enemyElement.isJsonNull()) {
            if (isString(enemyElement)) {
                enemy = enemyElement.getAsString();
            } else {
                issues.add(where + "：" + KEY_ENEMY + " 必须是字符串（实际：" + describe(enemyElement) + "）");
            }
        }
        // 缺 enemy 同样交给 WaveRules.validate 报"defId 为空"；负值由 WaveEntry 的构造器钳成 0
        int count = readOptionalInt(object, KEY_COUNT, where, issues);
        int interval = readOptionalInt(object, KEY_INTERVAL, where, issues);
        int delay = readOptionalInt(object, KEY_DELAY, where, issues);
        return new WaveEntry(enemy, count, interval, delay);
    }

    // ---------------------------------------------------------------- 基础读取

    private static void reportUnknownKeys(JsonObject object, List<String> allowed, String where, List<String> issues) {
        for (String key : object.keySet()) {
            if (!allowed.contains(key)) {
                issues.add(where + "：未知字段 \"" + key + "\"（允许：" + String.join(" / ", allowed) + "）");
            }
        }
    }

    private static int readOptionalInt(JsonObject object, String key, String where, List<String> issues) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return 0;
        }
        Integer value = readInt(element, where + "：" + key, issues);
        return value == null ? 0 : value;
    }

    /** 读一个 32 位整数：非数字、小数、超出 int 范围都报问题（而不是四舍五入或静默取 0）。 */
    private static Integer readInt(JsonElement element, String where, List<String> issues) {
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            issues.add(where + " 必须是整数（实际：" + describe(element) + "）");
            return null;
        }
        try {
            return Integer.parseInt(element.getAsString());
        } catch (NumberFormatException e) {
            issues.add(where + " 必须是 32 位整数（实际：" + describe(element) + "）");
            return null;
        }
    }

    private static boolean isString(JsonElement element) {
        return element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }

    /** 错误文案里回显的原文片段（过长的截断，不刷屏）。 */
    private static String describe(JsonElement element) {
        String text = element.toString();
        return text.length() <= 32 ? text : text.substring(0, 32) + "…";
    }

    private static String kindNames() {
        StringBuilder builder = new StringBuilder();
        for (WaveTriggerKind kind : WaveTriggerKind.values()) {
            if (builder.length() > 0) {
                builder.append(" / ");
            }
            builder.append(kind.name());
        }
        return builder.toString();
    }

    // ---------------------------------------------------------------- 写出（手拼文本，Gson 只做转义）

    /** JSON 字符串字面量：转义（引号、反斜杠、控制字符）全部交给 Gson，不自写转义表；中文原样写出。 */
    private static String string(String raw) {
        return GSON.toJson(raw);
    }

    /** 坐标紧凑成一行：{@code [x, y, z]}（绝不拆行，见 {@link #encode(String, LevelDefinition)}）。 */
    private static String inlinePos(BlockPos pos) {
        return inlineTriple(pos.getX(), pos.getY(), pos.getZ());
    }

    /** 三个整数紧凑成一行：坐标与结构尺寸共用同一套排版（不拆行、不写小数点）。 */
    private static String inlineTriple(int x, int y, int z) {
        return "[" + x + ", " + y + ", " + z + "]";
    }

    /** 坐标列表：一格一行；空表写 {@code []}。 */
    private static void appendPositions(StringBuilder out, List<BlockPos> positions) {
        if (positions.isEmpty()) {
            out.append("[]");
            return;
        }
        out.append("[\n");
        for (int i = 0; i < positions.size(); i++) {
            out.append("    ").append(inlinePos(positions.get(i)));
            out.append(i + 1 < positions.size() ? ",\n" : "\n");
        }
        out.append("  ]");
    }

    private static void appendWaves(StringBuilder out, List<Wave> waves) {
        if (waves.isEmpty()) {
            out.append("[]");
            return;
        }
        out.append("[\n");
        for (int i = 0; i < waves.size(); i++) {
            appendWave(out, waves.get(i));
            out.append(i + 1 < waves.size() ? ",\n" : "\n");
        }
        out.append("  ]");
    }

    /** 一波：{@code trigger} 压在对象首行，{@code entries} 一条一行（条目的字段全在同一行）。 */
    private static void appendWave(StringBuilder out, Wave wave) {
        out.append("    {\n");
        out.append("      \"trigger\": {\"kind\": ").append(string(wave.trigger().kind().name()));
        if (wave.trigger().kind().usesParam()) {
            out.append(", \"param\": ").append(wave.trigger().param());
        }
        out.append("},\n");
        out.append("      \"entries\": ");
        appendEntries(out, wave.entries());
        out.append("\n    }");
    }

    private static void appendEntries(StringBuilder out, List<WaveEntry> entries) {
        if (entries.isEmpty()) {
            out.append("[]");
            return;
        }
        out.append("[\n");
        for (int i = 0; i < entries.size(); i++) {
            WaveEntry entry = entries.get(i);
            out.append("        {\"enemy\": ").append(string(entry.defId()))
                    .append(", \"count\": ").append(entry.count())
                    .append(", \"interval\": ").append(entry.intervalTicks())
                    .append(", \"delay\": ").append(entry.delayTicks()).append("}");
            out.append(i + 1 < entries.size() ? ",\n" : "\n");
        }
        out.append("      ]");
    }
}
