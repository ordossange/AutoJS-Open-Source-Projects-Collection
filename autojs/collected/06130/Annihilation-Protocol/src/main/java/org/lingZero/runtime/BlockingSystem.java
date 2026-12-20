package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import org.lingZero.Config;
import org.lingZero.battle.BlockingRules;
import org.lingZero.entity.EnemyEntity;
import org.lingZero.entity.OperatorEntity;

/**
 * 阻挡系统：双向绑定（敌人 - 干员），每 N tick 由会话驱动一次，避免每 tick 全遍历。
 *
 * <p>判定口径是三维中心距（{@link BlockingRules#withinRadius}），半径取 {@link Config#blockRadius}：
 * 双方碰撞箱宽 0.6，箱体贴合时中心距 0.6，0.7 留 0.1 容差。候选干员只来自会话已接管的
 * {@code session.loadedOperators()}，不再做世界 AABB 查询——会话的干员集合就是本关卡的权威集合。
 */
public final class BlockingSystem {
    private BlockingSystem() {
    }

    public static void pass(BattleSession session) {
        for (EnemyEntity enemy : prioritized(session)) {
            OperatorEntity blocker = enemy.getBlocker();
            if (blocker != null) {
                if (shouldRelease(blocker, enemy)) {
                    release(enemy);
                }
                continue;
            }
            OperatorEntity candidate = findBlocker(session, enemy);
            if (candidate != null) {
                occupy(candidate, enemy);
            }
        }
        for (OperatorEntity operator : session.loadedOperators()) {
            operator.blockedEnemies().removeIf(enemy -> !enemy.isAlive() || enemy.isRemoved() || enemy.getBlocker() != operator);
        }
    }

    /**
     * 抢占同一干员时按"离蓝门更近者优先"处理，避免结果依赖 UUID 哈希顺序（跨存档/重启会变）。
     */
    private static List<EnemyEntity> prioritized(BattleSession session) {
        List<EnemyEntity> enemies = new ArrayList<>(session.loadedEnemies());
        // 用会话的起局快照：中途改配置不该改变进行中这一局的“离谁更近”
        BlockPos gate = session.gatePos();
        if (gate != null) {
            double gateX = gate.getX() + 0.5;
            double gateZ = gate.getZ() + 0.5;
            enemies.sort(Comparator.comparingDouble(
                            (EnemyEntity enemy) -> enemy.distanceToSqr(gateX, enemy.getY(), gateZ))
                    .thenComparing(enemy -> enemy.getUUID().toString()));
        }
        return enemies;
    }

    /**
     * 超出半径即释放，**不设滞回**：被阻挡的敌人不移动，没有"释放 → 再挡"的振荡来源，
     * 再叠一个更大的释放半径只会让敌人多滑一段才被拦。
     */
    private static boolean shouldRelease(OperatorEntity blocker, EnemyEntity enemy) {
        return !blocker.isAlive() || blocker.isRemoved() || !withinBlockRadius(blocker, enemy);
    }

    @Nullable
    private static OperatorEntity findBlocker(BattleSession session, EnemyEntity enemy) {
        List<OperatorEntity> candidates = new ArrayList<>();
        for (OperatorEntity operator : session.loadedOperators()) {
            if (!operator.isAlive() || operator.isRemoved()) {
                continue;
            }
            if (operator.remainingCapacity() < enemy.getBlockCost()) {
                continue;
            }
            if (!withinBlockRadius(operator, enemy)) {
                continue;
            }
            candidates.add(operator);
        }
        if (candidates.isEmpty()) {
            return null;
        }
        // 距离升序 → UUID 定序：结果不依赖 loadedOperators() 的迭代顺序（哈希序跨存档会变）
        candidates.sort(Comparator.comparingDouble((OperatorEntity operator) -> operator.distanceToSqr(enemy))
                .thenComparing(operator -> operator.getUUID().toString()));
        return candidates.get(0);
    }

    /** 干员与敌人的三维中心距是否落在阻挡半径内（双方都取脚底中心，口径一致）。 */
    private static boolean withinBlockRadius(OperatorEntity operator, EnemyEntity enemy) {
        return BlockingRules.withinRadius(
                enemy.getX() - operator.getX(),
                enemy.getY() - operator.getY(),
                enemy.getZ() - operator.getZ(),
                Config.blockRadius);
    }

    public static boolean occupy(OperatorEntity operator, EnemyEntity enemy) {
        if (!operator.isAlive() || operator.isRemoved() || enemy.getBlocker() != null) {
            return false;
        }
        if (operator.remainingCapacity() < enemy.getBlockCost()) {
            return false;
        }
        operator.addBlocked(enemy);
        enemy.setBlocker(operator);
        return true;
    }

    public static void release(EnemyEntity enemy) {
        OperatorEntity blocker = enemy.getBlocker();
        if (blocker != null) {
            blocker.removeBlocked(enemy);
        }
        enemy.setBlocker(null);
    }

    /** 清空会话内全部阻挡关系（例如重置或开始新一轮时）。 */
    public static void releaseAll(BattleSession session) {
        for (OperatorEntity operator : session.loadedOperators()) {
            releaseOperator(operator);
        }
        for (EnemyEntity enemy : session.loadedEnemies()) {
            release(enemy);
        }
    }

    public static void releaseOperator(OperatorEntity operator) {
        for (EnemyEntity enemy : List.copyOf(operator.blockedEnemies())) {
            if (enemy.getBlocker() == operator) {
                enemy.setBlocker(null);
            }
        }
        operator.clearBlocked();
    }
}
