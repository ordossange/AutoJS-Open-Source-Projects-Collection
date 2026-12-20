package org.lingZero.battle;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;

/**
 * 关卡 roster 的一条实体身份（schema 11）。
 *
 * <p>它回答的是"这一局**应该**存在哪些实体"，而不是"实体现在在哪、还剩多少血"：
 * 位置/血量/路径进度仍由实体自己的 NBT 保存，这里的 {@link #lastKnownPos()} 只是探针，
 * 用来区分"所在区块还没加载"与"实体真的没了"。真正的实体位置永远以世界为准。
 *
 * <p>只登记**敌人**与**无槽位干员**：有槽位的干员由 {@code Deck.slotState} 的
 * {@code ON_FIELD.entityId} 拥有，不能同时出现在 roster 里（INV-5）。
 */
public record LevelEntityRef(UUID uuid, Kind kind, String defId, long generation,
        @Nullable BlockPos lastKnownPos) {

    /** roster 条目的种类。NBT 里写小写字符串，读时大小写不敏感。 */
    public enum Kind {
        ENEMY,
        OPERATOR;

        /** @return 解析失败返回 null（调用方把坏项升级成整条记录 unparsed） */
        @Nullable
        public static Kind parse(@Nullable String raw) {
            if (raw == null) {
                return null;
            }
            try {
                return Kind.valueOf(raw.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException e) {
                return null;
            }
        }

        /** NBT 固定写小写（{@code enemy} / {@code operator}），与设计稿一致。 */
        public String nbtName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public LevelEntityRef {
        Objects.requireNonNull(uuid, "uuid");
        Objects.requireNonNull(kind, "kind");
        if (defId == null || defId.isBlank()) {
            throw new IllegalArgumentException("roster 条目的 defId 不能为空");
        }
        lastKnownPos = lastKnownPos == null ? null : lastKnownPos.immutable();
    }

    public boolean isEnemy() {
        return kind == Kind.ENEMY;
    }

    /** 更新探针位置；{@code null} 表示"从未观察到"，保持可缺省语义。 */
    public LevelEntityRef withPosition(@Nullable BlockPos pos) {
        return new LevelEntityRef(uuid, kind, defId, generation, pos);
    }
}
