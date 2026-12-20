package org.lingZero.battle;

import java.util.Objects;

/**
 * 卡组与槽位的纯规则：**只依赖 JDK**——不 import 任何其它自有包（含 Config / entity），
 * 外部数据（同时在场上限、再部署冷却时长）一律由调用方作为参数传进来，
 * 这样判定逻辑能被 `/ap selftest` 在不启动游戏的前提下完整覆盖。
 *
 * <p>校验顺序与方案 §4 一致：空槽 → 槽位在场 → 槽位冷却 → 在场上限。
 * 通过后仍需调用方做世界侧校验（该格无干员、生成实体）。
 */
public final class DeckRules {
    private DeckRules() {
    }

    /**
     * 部署前的槽位判定。
     *
     * @param onFieldCount 该关卡当前在场的干员数
     * @param limit        关卡级同时在场上限；`<= 0` 按 0 处理（一律拒绝）
     */
    public static DeployResult checkDeploy(Deck deck, int slot, int onFieldCount, int limit) {
        Objects.requireNonNull(deck, "deck");
        if (!deck.hasDefId(slot)) {
            return DeployResult.SLOT_EMPTY;
        }
        SlotState state = deck.slotState(slot);
        if (state.isOnField()) {
            return DeployResult.SLOT_ON_FIELD;
        }
        if (state.isCooldown()) {
            return DeployResult.SLOT_COOLDOWN;
        }
        if (onFieldCount >= Math.max(0, limit)) {
            return DeployResult.DEPLOY_LIMIT;
        }
        return DeployResult.SUCCESS;
    }

    /**
     * 槽位剩余再部署冷却 tick；返回值 `-1` 表示**不适用**（非冷却态或槽位号越界）。
     *
     * <p>哨兵值取 -1 而不是 0：0 会与"冷却刚好归零"同形，UI 无法区分"槽位可用"与"这个字段对我没意义"。
     * 这与 `DEPLOY_RESULT` 的 `remainingCooldown` 同一条约定（LDLib2 RPC 不支持可空参数）。
     * 没有卡组（该玩家还没建过）的情况由调用方处理，这里只认非空 {@link Deck}。
     */
    public static int cooldownRemaining(Deck deck, int slot) {
        Objects.requireNonNull(deck, "deck");
        if (slot < 0 || slot >= deck.slotCount()) {
            return -1;
        }
        SlotState state = deck.slotState(slot);
        return state.isCooldown() ? state.remainingTicks() : -1;
    }

    /**
     * 槽位干员离场（死亡 / 被移除 / 追踪丢失 / reset 的前置）：槽位进再部署冷却。
     *
     * <p>冷却时长在**离场这一刻**由调用方从该槽位干员的定义读出（决策 E1：计时绑定槽位），
     * 所以卡组改了干员也不会影响已经在转的冷却。`<= 0` 会停在 COOLDOWN(0)，
     * 由下一次 {@link #tickCooldowns} 归零为 READY（不留"不到 0 就永远卡住"的空隙）。
     */
    public static void onOperatorLeft(Deck deck, int slot, int redeployCooldownTicks) {
        Objects.requireNonNull(deck, "deck");
        deck.setSlotState(slot, SlotState.cooldown(redeployCooldownTicks));
    }

    /**
     * 推进所有槽位的冷却一个 tick：**只动 COOLDOWN**，READY / ON_FIELD 原样。
     *
     * <p>调用方负责只在关卡时钟推进时（RUNNING）调用——暂停/关服不许吃冷却（决策 A5）。
     *
     * @return 是否有槽位状态发生变化（调用方据此决定要不要标脏落盘）
     */
    public static boolean tickCooldowns(Deck deck) {
        Objects.requireNonNull(deck, "deck");
        boolean changed = false;
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            SlotState state = deck.slotState(slot);
            if (!state.isCooldown()) {
                continue;
            }
            changed = true;
            deck.setSlotState(slot, state.remainingTicks() > 1
                    ? SlotState.cooldown(state.remainingTicks() - 1)
                    : SlotState.ready());
        }
        return changed;
    }

    /**
     * 选中槽位循环推进一格（决策 D4 的潜行右键）：0 → 1 → … → N-1 → 0。
     *
     * <p>用 {@link Math#floorMod} 而不是 `%`：负槽位（手改数据/缩小槽位数之后的残留）也要落在
     * [0, N-1] 里，否则负值会一路传进 {@link Deck#defIdAt}（它只返回空串，问题会被藏起来）。
     *
     * @param slotCount 实际生效的槽位数；`< 1` 是不该出现的退化数据（{@link Deck} 构造要求 >= 1），按 0 处理
     */
    public static int nextSlot(int slot, int slotCount) {
        return slotCount < 1 ? 0 : Math.floorMod(slot + 1, slotCount);
    }

    /** 全部槽位回 READY、冷却清零；**卡组内容（defIds）保留**（B-5：reset 只清槽位状态）。 */
    public static void resetSlots(Deck deck) {
        Objects.requireNonNull(deck, "deck");
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            deck.setSlotState(slot, SlotState.ready());
        }
    }
}
