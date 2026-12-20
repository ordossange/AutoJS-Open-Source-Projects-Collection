package org.lingZero.battle;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;

/**
 * 攻击范围：一组**相对格偏移**（相对干员所在格），{@link BlockPos#ZERO} 表示自身格。
 *
 * <p>用格集合而不是半径：可部署区本身就是显式格集合，半径模型无法与之对齐，
 * 也挡不住"斜角能打到"这类观感问题。
 *
 * <p>集合在构造时用 {@link Set#copyOf} 冻结，对外只暴露不可变集合，
 * 调用方拿不到可变视图，常量改不动。
 */
public record AttackRange(Set<BlockPos> offsets) {
    /** 只打自身格（近战）。首次出场的取值。 */
    public static final AttackRange SINGLE = new AttackRange(Set.of(BlockPos.ZERO));
    /** 自身格 + 水平四邻（十字），留给"近战+"型干员。 */
    public static final AttackRange MELEE_PLUS = new AttackRange(Set.of(
            BlockPos.ZERO,
            new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0),
            new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)));
    /**
     * 方舟术师基础范围 = 周围一圈，含自身格：{@code dx, dz ∈ [-1, 1]} 共 9 格（含 {@link BlockPos#ZERO}）。
     * 切比雪夫距离 ≤ 1，所以斜角也能打——与"圆形半径"模型不同，这里是格集合，斜角是显式成员。
     */
    public static final AttackRange RING_3X3 = new AttackRange(Set.of(
            BlockPos.ZERO,
            new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0),
            new BlockPos(0, 0, 1), new BlockPos(0, 0, -1),
            new BlockPos(1, 0, 1), new BlockPos(1, 0, -1),
            new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1)));

    public AttackRange {
        offsets = Set.copyOf(offsets);
    }

    /** 按任意偏移集合构造（同样冻结）。 */
    public static AttackRange of(Collection<BlockPos> offsets) {
        return new AttackRange(Set.copyOf(offsets));
    }

    public boolean contains(BlockPos relativeOffset) {
        return offsets.contains(relativeOffset);
    }

    /**
     * 范围 +N 格：对每个偏移做水平 3×3/5×5 的 Minkowski 扩展。
     * 例：RING_3X3 + 1 = 水平 5×5；SINGLE + 1 = RING_3X3。
     */
    public AttackRange expanded(int radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("radius must be >= 0");
        }
        if (radius == 0) {
            return this;
        }
        Set<BlockPos> expanded = new HashSet<>();
        for (BlockPos offset : offsets) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    expanded.add(new BlockPos(offset.getX() + dx, offset.getY(), offset.getZ() + dz));
                }
            }
        }
        return new AttackRange(expanded);
    }
}
