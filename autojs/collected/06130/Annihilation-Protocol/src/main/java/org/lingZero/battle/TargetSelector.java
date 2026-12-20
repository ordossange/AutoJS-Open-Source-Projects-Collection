package org.lingZero.battle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * 主目标选择（纯逻辑）。
 *
 * <p>输入由 runtime 构造的轻量候选视图，不把 EnemyEntity 带进 battle 层。
 * 优先级：阻挡者是自己的优先；其次到蓝门水平距离平方升序；并列时保持输入顺序。
 */
public final class TargetSelector {
    private TargetSelector() {
    }

    /** runtime 构造的候选视图；uuid 只用于回查实体，不参与排序。 */
    public record Candidate(UUID uuid, boolean blockedBySelf, double distanceToGateSq) {
        public Candidate {
            Objects.requireNonNull(uuid, "uuid");
        }
    }

    public static Optional<Candidate> selectPrimary(List<Candidate> candidates) {
        Candidate best = null;
        for (Candidate candidate : candidates) {
            if (best == null || compare(candidate, best) < 0) {
                best = candidate;
            }
        }
        return Optional.ofNullable(best);
    }

    /** ALL_BLOCKED：自己的全部阻挡目标；按到蓝门距离升序，同距保持输入顺序。 */
    public static List<Candidate> selectAllBlocked(List<Candidate> candidates) {
        List<Candidate> blocked = new ArrayList<>();
        for (Candidate candidate : candidates) {
            if (candidate.blockedBySelf()) {
                blocked.add(candidate);
            }
        }
        blocked.sort((a, b) -> Double.compare(a.distanceToGateSq(), b.distanceToGateSq()));
        return List.copyOf(blocked);
    }

    private static int compare(Candidate a, Candidate b) {
        int blocked = Boolean.compare(b.blockedBySelf(), a.blockedBySelf());
        if (blocked != 0) {
            return blocked;
        }
        return Double.compare(a.distanceToGateSq(), b.distanceToGateSq());
    }
}
