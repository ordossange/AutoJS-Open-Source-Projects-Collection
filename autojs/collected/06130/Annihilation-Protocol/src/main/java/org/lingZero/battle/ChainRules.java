package org.lingZero.battle;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;

/**
 * 链术下一跳选择（纯逻辑）。
 *
 * <p>从上一跳位置出发，在 jumpRadius 内找最近、未命中的敌人；
 * 距离按水平切比雪夫（格距离）；平局先按到蓝门距离，再保持输入顺序。
 * 候选由 runtime 从当前会话的 loadedEnemies 构造，battle 层不依赖实体。
 */
public final class ChainRules {
    private ChainRules() {
    }

    public record Candidate(UUID uuid, BlockPos pos, double distanceToGateSq) {
        public Candidate {
            Objects.requireNonNull(uuid, "uuid");
            Objects.requireNonNull(pos, "pos");
        }
    }

    public static Optional<Candidate> nextTarget(List<Candidate> candidates, BlockPos from,
            double radius, Set<UUID> visited) {
        Objects.requireNonNull(candidates, "candidates");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(visited, "visited");
        if (!Double.isFinite(radius) || radius < 0.0) {
            return Optional.empty();
        }
        Candidate best = null;
        double bestDistance = Double.POSITIVE_INFINITY;
        for (Candidate candidate : candidates) {
            if (visited.contains(candidate.uuid())) {
                continue;
            }
            double distance = gridDistance(from, candidate.pos());
            if (distance > radius) {
                continue;
            }
            if (best == null || distance < bestDistance
                    || (distance == bestDistance
                            && candidate.distanceToGateSq() < best.distanceToGateSq())) {
                best = candidate;
                bestDistance = distance;
            }
        }
        return Optional.ofNullable(best);
    }

    /** 水平格距离（切比雪夫）；竖直偏移不参与链术跳跃。 */
    public static double gridDistance(BlockPos a, BlockPos b) {
        return Math.max(Math.abs(a.getX() - b.getX()), Math.abs(a.getZ() - b.getZ()));
    }
}
