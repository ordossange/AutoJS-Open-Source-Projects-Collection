package org.lingZero.battle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 一名玩家的卡组：有序 defId（索引 = 槽位号）+ 每个槽位的状态。
 *
 * <p><b>定长</b>：固定 {@code slotCount} 个槽位，空槽记为 `""`（不是 null——
 * 只读视图走 {@link List#copyOf}，它不接受 null 元素）。构造时槽位一律补齐为 {@link SlotState#ready()}。
 *
 * <p>**不校验卡组内重复**（决策 D1：同一 defId 可占多槽 ⇒ 可同时在场多个同类型干员；重复校验留给将来的 UI）。
 *
 * <p>槽位状态用不可变的 {@link SlotState}：推进状态 = 换一个新值，读方不会看到半改的状态。
 * 所有规则在 {@link DeckRules}，本类只负责存与取。
 */
public final class Deck {
    /** 槽位数代码常量（决策 D3：不做 Config 项；关卡数据可覆盖）。 */
    public static final int DEFAULT_SLOT_COUNT = 12;

    private final List<String> defIds;
    private final List<SlotState> slots;
    private final List<String> skillIds;

    /** 空卡组：全部槽位无干员、状态 READY。 */
    public Deck(int slotCount) {
        this(slotCount, List.of(), List.of());
    }

    /**
     * 按给定内容还原卡组：长度不足补空槽/READY，超出部分截断到 {@code slotCount}。
     *
     * <p>容忍不齐是读档的需要——decks 与 slots 两张表分开放，
     * 任一侧缺条目（手改文件、旧数据）都不该让整条关卡记录解析失败。
     */
    public Deck(int slotCount, List<String> defIds, List<SlotState> slots) {
        this(slotCount, defIds, slots, List.of());
    }

    public Deck(int slotCount, List<String> defIds, List<SlotState> slots, List<String> skillIds) {
        if (slotCount < 1) {
            throw new IllegalArgumentException("槽位数必须 >= 1，实际 " + slotCount);
        }
        Objects.requireNonNull(defIds, "defIds");
        Objects.requireNonNull(slots, "slots");
        Objects.requireNonNull(skillIds, "skillIds");
        this.defIds = new ArrayList<>(slotCount);
        this.slots = new ArrayList<>(slotCount);
        this.skillIds = new ArrayList<>(slotCount);
        for (int slot = 0; slot < slotCount; slot++) {
            this.defIds.add(slot < defIds.size() ? normalizeDefId(defIds.get(slot)) : "");
            SlotState state = slot < slots.size() ? slots.get(slot) : null;
            this.slots.add(state == null ? SlotState.ready() : state);
            this.skillIds.add(slot < skillIds.size() ? normalizeSkillId(skillIds.get(slot)) : "");
        }
    }

    public int slotCount() {
        return defIds.size();
    }

    /** 槽位上的干员 id；空槽与越界都返回 `""`（越界不是"有干员"，判定见 {@link DeckRules#checkDeploy}）。 */
    public String defIdAt(int slot) {
        return slot >= 0 && slot < defIds.size() ? defIds.get(slot) : "";
    }

    public boolean hasDefId(int slot) {
        return !defIdAt(slot).isEmpty();
    }

    /** 只读快照：长度 = {@link #slotCount()}，空槽为 `""`。 */
    public List<String> defIds() {
        return List.copyOf(defIds);
    }

    /** @throws IllegalArgumentException 槽位号越界（槽位号来自命令/网络，越界是程序错误） */
    public void setDefId(int slot, String defId) {
        int index = requireSlot(slot);
        String next = normalizeDefId(defId);
        if (!next.equals(defIds.get(index))) {
            // 换干员后旧技能不再有意义；清空选择，start 会要求重新选。
            skillIds.set(index, "");
        }
        defIds.set(index, next);
    }

    /** 只读快照：长度 = {@link #slotCount()}。 */
    public List<SlotState> slots() {
        return List.copyOf(slots);
    }

    /** @throws IllegalArgumentException 槽位号越界 */
    public SlotState slotState(int slot) {
        return slots.get(requireSlot(slot));
    }

    /** @throws IllegalArgumentException 槽位号越界 */
    public void setSlotState(int slot, SlotState state) {
        slots.set(requireSlot(slot), Objects.requireNonNull(state, "state"));
    }

    /** 本槽选择的技能 id；未选择/越界返回 ""。 */
    public String skillIdAt(int slot) {
        return slot >= 0 && slot < skillIds.size() ? skillIds.get(slot) : "";
    }

    /** 只读快照：长度 = {@link #slotCount()}。 */
    public List<String> skillIds() {
        return List.copyOf(skillIds);
    }

    /** 写入/清除本槽选择；这里只做 trim，合法性与归属由 {@link SkillSelectionRules} 判断。 */
    public void setSkillId(int slot, String skillId) {
        skillIds.set(requireSlot(slot), normalizeSkillId(skillId));
    }

    private int requireSlot(int slot) {
        if (slot < 0 || slot >= defIds.size()) {
            throw new IllegalArgumentException("槽位越界：" + slot + "（共 " + defIds.size() + " 槽）");
        }
        return slot;
    }

    private static String normalizeDefId(String defId) {
        return defId == null ? "" : defId.trim();
    }

    private static String normalizeSkillId(String skillId) {
        return skillId == null ? "" : skillId.trim();
    }
}
