package org.lingZero.battle;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/**
 * 卡组镜像的字符串编解码（部署 UI 的数据面，无任何 UI 依赖）。
 *
 * <p><b>为什么要编码</b>：LDLib2 的 RPC 端点不支持 Collection / Map / 数组作为参数
 * （见 AGENTS.md「框架红线 · LDLib2 端点」），整卡组只能压成一个字符串一次发完。
 *
 * <p><b>格式（第 4 步起固定 5 段，schema 13 起 6 段）</b>：{@code <slot>:<defId>:<state>:<cooldown>:<cost>:<skill>}，
 * 槽位之间用 {@code |} 分隔，例如：
 * <pre>0:operator_guard:READY:0:10|1:operator_caster:COOLDOWN:120:12|2::READY:0:0</pre>
 * <ul>
 *   <li>{@code defId} 为空串 = 空槽；</li>
 *   <li>{@code state} 直接用 {@link SlotState.Kind#name()} 的三态名，不另起一套字符串；</li>
 *   <li>{@code cooldown} 段<b>恒存在</b>：非 {@code COOLDOWN} 态写 0（旧格式是"只在冷却时出现"）；</li>
 *   <li>{@code cost} 是部署该槽干员要花的 DP，空槽恒 0。</li>
 * </ul>
 *
 * <p><b>费用为什么随卡组下发，而不是客户端自己查定义</b>：玩法数值的单一只源必须是服务端。
 * 客户端独立算一遍，一旦配置/版本不一致就会出现「UI 显示 10、服务端扣 12」——玩家点下去莫名失败，
 * 且这种失败看上去像随机 bug。所以 {@code cost} 是服务端算好写进协议的<b>事实</b>，客户端只显示收到的数。
 *
 * <p><b>查表为什么不在本类做</b>：把定义表（{@code entity} 包）读进来，{@code battle} 就反向依赖了自有包
 * （AGENTS.md 分层红线 1），裸 JVM 的 {@code /ap selftest} 也就不再只跑纯逻辑。所以 {@link #encode}
 * 只做"按别人给的价写格式"，查表由服务端调用点（{@code BattleSession}）注入一个 {@link ToIntFunction}。
 *
 * <p><b>解码永不抛异常</b>：字符串来自网络，可能被截断或篡改。坏包最多让某一格从镜像里消失，
 * 不能让它把客户端的界面连带打崩——所以所有容错分支都是"跳过这一格"或"用安全默认值"。
 *
 * <p>只依赖 JDK + 同包类：能被裸 JVM 的 {@code /ap selftest} 直接覆盖。
 */
public final class DeckCodec {
    private static final char FIELD_SEPARATOR = ':';
    private static final char SLOT_SEPARATOR = '|';
    /** 槽位分隔符的正则形式：{@link String#split} 收正则，{@code |} 必须先转义。 */
    private static final Pattern SLOT_SPLIT =
            Pattern.compile(Pattern.quote(String.valueOf(SLOT_SEPARATOR)));

    /** 字段下标：{@code <slot>:<defId>:<state>:<cooldown>:<cost>}，按位置读比按名字猜更耐改。 */
    private static final int DEF_ID_FIELD = 1;
    private static final int STATE_FIELD = 2;
    private static final int COOLDOWN_FIELD = 3;
    private static final int COST_FIELD = 4;
    private static final int SKILL_FIELD = 5;
    /** 少于 3 段连"槽号 / defId / 状态"都凑不齐，只能整格丢掉。 */
    private static final int MIN_FIELDS = STATE_FIELD + 1;

    private DeckCodec() {
    }

    /**
     * 一格槽位的解码结果：给 UI 直接画一张卡用。
     *
     * @param slot          槽位号（{@code >= 0}）
     * @param defId         该槽位的干员 id；<b>空串 = 空槽</b>（与 {@link Deck#defIdAt} 同口径）
     * @param kind          槽位状态；非冷却态的 {@code cooldownTicks} 恒为 0
     * @param cooldownTicks 剩余再部署冷却 tick（仅 {@code COOLDOWN} 有意义）
     * @param cost          部署该槽干员要花的 DP（服务端下发，客户端只显示；空槽与旧格式恒 0）
     * @param skillId       本槽选择的技能 id；空串 = 未选择（旧 5 段格式也按空串）
     */
    public record SlotView(int slot, String defId, SlotState.Kind kind, int cooldownTicks, int cost,
            String skillId) {
        public SlotView {
            // 紧凑构造器里归一化一次，读方不必再判空/判负（越界数据在入口抹平，与 SlotState 同一思路）
            defId = defId == null ? "" : defId;
            kind = kind == null ? SlotState.Kind.READY : kind;
            cooldownTicks = kind == SlotState.Kind.COOLDOWN ? Math.max(0, cooldownTicks) : 0;
            cost = Math.max(0, cost);
            skillId = skillId == null ? "" : skillId.trim();
        }
    }

    /**
     * 整卡组编码：覆盖全部槽位（含空槽），槽位按 0..N-1 顺序输出，每格<b>固定 6 段</b>。
     *
     * @param deck   该玩家的卡组；{@code null}（还没建过卡组）编码成空串，与"空镜像"同义
     * @param costOf defId → 部署费用（DP），由服务端调用点注入；空槽不会被问到（见 {@link #costFor}）
     */
    public static String encode(@Nullable Deck deck, ToIntFunction<String> costOf) {
        if (deck == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            if (slot > 0) {
                builder.append(SLOT_SEPARATOR);
            }
            SlotState state = deck.slotState(slot);
            String defId = deck.defIdAt(slot);
            builder.append(slot).append(FIELD_SEPARATOR).append(defId)
                    .append(FIELD_SEPARATOR).append(state.kind().name())
                    // 冷却段恒写：非冷却态是 0，不是"省略"。旧格式的省略写法仍然解得动（见 decodeSlot），
                    // 但不再产生——段数固定，"第 5 段是费用"才不会歧义。
                    .append(FIELD_SEPARATOR).append(state.isCooldown() ? state.remainingTicks() : 0)
                    .append(FIELD_SEPARATOR).append(costFor(defId, costOf))
                    .append(FIELD_SEPARATOR).append(deck.skillIdAt(slot));
        }
        return builder.toString();
    }

    /**
     * 空槽恒 0 且<b>不查表</b>：空槽没有"部署成本"这回事，查出来的任何值写进协议都是假信息
     * （等于把别的干员的价画到一张空卡上）。查到负数也按 0 写：协议里不携带负费用。
     */
    private static int costFor(String defId, ToIntFunction<String> costOf) {
        return defId.isEmpty() ? 0 : Math.max(0, costOf.applyAsInt(defId));
    }

    /**
     * 整卡组解码。<b>绝不抛异常</b>：坏输入最多让某些槽位缺席，绝不会把异常抛给 UI。
     *
     * <p>容错口径（每条都对应网络能真的送来的坏形状）：
     * <ul>
     *   <li>{@code null} / 空串 → 空列表（= 没有镜像，UI 按"未同步"处理）；</li>
     *   <li>字段不足 3 段 → 跳过该槽；</li>
     *   <li>未知（含空）state 名 → 按 {@code READY}；</li>
     *   <li>非数字槽号、负槽号 → 跳过该槽（负槽号不是真实槽位，留着只会画出一张不存在的卡）；</li>
     *   <li>非数字 / 负数冷却 → 钳到 0；</li>
     *   <li><b>旧格式</b>（3 段 {@code 0:op:READY} 或 4 段无 cost）→ 照常解出，{@code cost} 为 0；</li>
     *   <li>非数字 / 负数费用 → 钳到 0（只归零那个字段，不丢整格）；</li>
     *   <li>多余字段 → 忽略；</li>
     *   <li>重复槽号 → <b>以后出现的为准</b>（就近覆盖，与"最后一条是最新状态"的直觉一致）。</li>
     * </ul>
     */
    public static List<SlotView> decode(@Nullable String text) {
        if (text == null || text.isEmpty()) {
            return List.of();
        }
        // LinkedHashMap：同槽号覆盖、但保留首次出现的位置，输出顺序与 encode 一致
        Map<Integer, SlotView> bySlot = new LinkedHashMap<>();
        for (String chunk : SLOT_SPLIT.split(text, -1)) {
            SlotView view = decodeSlot(chunk);
            if (view != null) {
                bySlot.put(view.slot(), view);
            }
        }
        return List.copyOf(bySlot.values());
    }

    /** 解一格；任何不可用的形状一律返回 {@code null}（调用方跳过这一格）。 */
    @Nullable
    private static SlotView decodeSlot(String chunk) {
        // -1 = 保留尾部空字段：像 "0:op:" 这种残缺尾巴要能被看见，而不是被 split 悄悄吞掉
        String[] fields = chunk.split(String.valueOf(FIELD_SEPARATOR), -1);
        if (fields.length < MIN_FIELDS) {
            return null;
        }
        Integer slot = parseIntOrNull(fields[0]);
        if (slot == null || slot < 0) {
            return null;
        }
        SlotState.Kind kind = kindOrReady(fields[STATE_FIELD]);
        // 非冷却态的冷却恒 0：不读那一段，免得把"费用"或别的数当成冷却画出来
        int cooldownTicks = kind == SlotState.Kind.COOLDOWN ? intFieldOr0(fields, COOLDOWN_FIELD) : 0;
        String skillId = fields.length > SKILL_FIELD ? fields[SKILL_FIELD].trim() : "";
        return new SlotView(slot, fields[DEF_ID_FIELD], kind, cooldownTicks, intFieldOr0(fields, COST_FIELD), skillId);
    }

    /**
     * 取第 {@code index} 段并按非负整数解：<b>段缺失（旧格式）/ 非数字 / 负数一律 0</b>。
     *
     * <p>这是"容错不等于丢格"的唯一出口：冷却写成 {@code abc}、费用写成 {@code junk}，只让那个字段归零，
     * 整格仍然画得出来——少显示一个数字，比少一张卡好。
     */
    private static int intFieldOr0(String[] fields, int index) {
        if (fields.length <= index) {
            return 0;
        }
        Integer parsed = parseIntOrNull(fields[index]);
        return parsed == null ? 0 : Math.max(0, parsed);
    }

    /** 未知 / 空 state 名一律按 {@code READY}：三态名的唯一真值是 {@link SlotState.Kind#name()}。 */
    private static SlotState.Kind kindOrReady(String name) {
        String trimmed = name.trim();
        for (SlotState.Kind kind : SlotState.Kind.values()) {
            if (kind.name().equals(trimmed)) {
                return kind;
            }
        }
        return SlotState.Kind.READY;
    }

    /** 非数字返回 {@code null}（不抛：这些字符串来自网络）。 */
    @Nullable
    private static Integer parseIntOrNull(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
