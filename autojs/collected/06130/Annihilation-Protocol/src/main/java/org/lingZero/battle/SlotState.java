package org.lingZero.battle;

import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;

/**
 * 一个卡组槽位的状态：空槽就绪 / 干员在场 / 再部署冷却。
 *
 * <p><b>不可变</b>：record 的字段全部 final，{@link UUID} 自身也不可变，所以"改状态"只能换一个新实例；
 * 读方（快照、网络、日志）拿到的永远是自洽的一份，不存在共享可变状态。
 * 规范化集中在紧凑构造器里做一次：冷却钳到 >= 0、READY/COOLDOWN 一律不带实体 UUID、
 * 非冷却态的剩余 tick 恒为 0——越界数据在入口就被抹平，下游不必再防。
 *
 * <p>外部一律走静态工厂 {@link #ready()} / {@link #onField(UUID)} / {@link #cooldown(int)}；
 * 规范构造器对外可见只是为了 NBT 读档时能一次给齐三要素（见 {@code LevelRecord}）。
 */
public record SlotState(Kind kind, @Nullable UUID entityId, int remainingTicks) {

    /** 槽位状态种类（与 {@code DeployResult} 的 SLOT_* 失败原因一一对应）。 */
    public enum Kind {
        /** 空槽就绪，可以部署。 */
        READY,
        /** 该槽位的干员在场上。 */
        ON_FIELD,
        /** 再部署冷却中，{@code remainingTicks} 为剩余 tick。 */
        COOLDOWN
    }

    public SlotState {
        Objects.requireNonNull(kind, "kind");
        if (kind == Kind.ON_FIELD) {
            Objects.requireNonNull(entityId, "ON_FIELD 必须带实体 UUID");
        } else {
            entityId = null;
        }
        remainingTicks = kind == Kind.COOLDOWN ? Math.max(0, remainingTicks) : 0;
    }

    public static SlotState ready() {
        return new SlotState(Kind.READY, null, 0);
    }

    public static SlotState onField(UUID entityId) {
        return new SlotState(Kind.ON_FIELD, Objects.requireNonNull(entityId, "entityId"), 0);
    }

    public static SlotState cooldown(int remainingTicks) {
        return new SlotState(Kind.COOLDOWN, null, Math.max(0, remainingTicks));
    }

    public boolean isReady() {
        return kind == Kind.READY;
    }

    public boolean isOnField() {
        return kind == Kind.ON_FIELD;
    }

    public boolean isCooldown() {
        return kind == Kind.COOLDOWN;
    }
}
