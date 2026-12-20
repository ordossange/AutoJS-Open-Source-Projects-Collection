package org.lingZero.battle;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.core.BlockPos;

/**
 * 命中形状：以命中中心为原点的相对偏移集合。
 *
 * <p>与 {@link AttackRange} 不同：AttackRange 是干员选主目标的范围，
 * HitShape 是命中后影响的范围（溅射以主目标格为中心）。
 */
public record HitShape(Set<BlockPos> offsets) {
    public static final HitShape SINGLE = new HitShape(Set.of(BlockPos.ZERO));
    /** 水平 3x3，含中心格；用于扩散术师 MVP。 */
    public static final HitShape SQUARE_3X3 = new HitShape(square3x3());

    public HitShape {
        offsets = Set.copyOf(Objects.requireNonNull(offsets, "offsets"));
    }

    private static Set<BlockPos> square3x3() {
        Set<BlockPos> set = new HashSet<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                set.add(new BlockPos(dx, 0, dz));
            }
        }
        return Set.copyOf(set);
    }

    public static HitShape of(Collection<BlockPos> offsets) {
        return new HitShape(Set.copyOf(offsets));
    }

    public boolean contains(BlockPos relativeOffset) {
        return offsets.contains(relativeOffset);
    }
}
