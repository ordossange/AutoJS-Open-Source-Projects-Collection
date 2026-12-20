package org.lingZero.battle;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * 关卡记录的**不变量检查**（纯逻辑、只读）。
 *
 * <p>它不修任何东西：只把"记录自身应该成立、但可能被运行期 bug 破坏"的关系列出来，
 * 由 {@code /ap debug verify} 或自测打印。放在 {@code battle} 是为了让裸 JVM 的
 * {@code /ap selftest} 能覆盖——幽灵实体、计数漂移这类问题在真实世界里很难稳定复现，
 * 但"给定一条坏记录能否查出来"是纯逻辑。
 *
 * <p><b>schema 11 起 roster 已成为计数的一部分</b>：INV-1 用
 * {@code remaining == pending + enemyRosterCount} 的等式，INV-2 用 roster 敌人数做上界；
 * INV-3 / INV-4 / INV-5 / INV-6（IDLE 档）/ INV-12 也在这里检查。
 * INV-10（运行期"已加载但无所有权的实体"）需要世界侧观察，放在
 * {@code BattleSession#invariantIssues}；其余附加检查继续用"附加"前缀，避免给出假编号。
 *
 * <p>失败文案面向开发者 / op 诊断，故使用中文字面量（与 {@code battle} 的校验文本同一豁免）。
 */
public final class LevelInvariants {
    private LevelInvariants() {
    }

    /**
     * @return 违反项；空列表 = 通过。**不修改记录**。
     */
    public static List<String> check(LevelRecord record) {
        List<String> issues = new ArrayList<>();

        // INV-1：remaining 的组成恰好是"生成队列里还没出场的" + "已经生成、还没结算的敌人"。
        // roster 是后者的身份清单，所以这条从 P1 的单向不等式升级成等式；alive 只是已加载子集，不能拿来记账。
        long accounted = (long) record.pending() + record.enemyRosterCount();
        if (record.remaining() != accounted) {
            issues.add("INV-1 计数不守恒：remaining=" + record.remaining()
                    + " != pending=" + record.pending() + " + enemyRoster=" + record.enemyRosterCount()
                    + (record.remaining() < accounted
                            ? "（多出来的通常是未经 remaining 记账的幽灵实体）"
                            : "（roster 可能丢了条目，或 remaining 被重复扣减）"));
        }
        // INV-2：alive 是"已加载且仍在追踪的敌人"，最多只能是 roster 里的敌人总数。
        if (record.alive() > record.enemyRosterCount()) {
            issues.add("INV-2 alive 超过 roster 敌人数：alive=" + record.alive()
                    + "，enemyRoster=" + record.enemyRosterCount());
        }

        // INV-11：进行中 / 暂停的一局必须有起局快照；到门判定与阻挡排序都依赖它。
        if (record.state().isActive() && record.runGate() == null) {
            issues.add("INV-11 " + record.state() + " 状态缺少起局快照 runGate（到门判定会退回实时配置）");
        }

        // 附加：状态与计数的基本一致性（不是 schema 里的编号不变量，但能立刻抓到手改档/状态机错用）。
        if (record.state() == LevelState.IDLE
                && (record.remaining() != 0 || record.pending() != 0 || record.alive() != 0)) {
            issues.add("附加：IDLE 仍带着计数 remaining=" + record.remaining()
                    + " pending=" + record.pending() + " alive=" + record.alive());
        }
        if (record.state() == LevelState.VICTORY
                && (record.remaining() != 0 || record.alive() != 0)) {
            issues.add("附加：VICTORY 仍带着未结算敌人 remaining=" + record.remaining()
                    + " alive=" + record.alive());
        }
        if (record.gateHp() > record.gateMaxHp()) {
            issues.add("附加：蓝门血量越界 gateHp=" + record.gateHp()
                    + " > gateMaxHp=" + record.gateMaxHp());
        }
        if (record.runGeneration() < 0) {
            issues.add("附加：运行代际为负 runGeneration=" + record.runGeneration());
        }

        // 附加：参与者名单去重（读档路径可能绕过 setParticipants 的 dedup）。
        Set<UUID> participants = new HashSet<>();
        for (UUID id : record.participants()) {
            if (id == null) {
                issues.add("附加：participants 含 null（读档数据损坏）");
            } else if (!participants.add(id)) {
                issues.add("附加：participants 含重复项 " + id);
            }
        }

        // INV-3 / INV-4 / INV-6 / INV-12：roster 自身的身份约束。
        // 非活跃状态里只有 IDLE 能断言 roster 必须为空：VICTORY / DEFEAT 是"刚打完、还没重载"的快照，
        // 设计稿 §5.6 明确结束时不改 roster；下一次会话建立（LevelLoadRules.normalize）才清空。
        Set<UUID> rosterIds = new HashSet<>();
        for (LevelEntityRef ref : record.roster()) {
            if (!rosterIds.add(ref.uuid())) {
                issues.add("INV-4 roster 内部重复 UUID " + ref.uuid());
            }
            if (ref.generation() != record.runGeneration()) {
                issues.add("INV-3 roster 条目 " + ref.uuid() + " 的代际 " + ref.generation()
                        + " 与本局 " + record.runGeneration() + " 不一致");
            }
        }
        if (record.rosterSize() > LevelRecord.MAX_ROSTER_ENTRIES) {
            issues.add("INV-12 roster 超限：" + record.rosterSize()
                    + " > " + LevelRecord.MAX_ROSTER_ENTRIES);
        }
        if (record.state() == LevelState.IDLE && !rosterIds.isEmpty()) {
            issues.add("INV-6 IDLE 仍带着 roster（" + rosterIds.size() + " 条）");
        }

        // INV-8：DP 与计数非负（setter 通常会钳，但读档 / 外部写入仍可能破坏）。
        if (record.remaining() < 0 || record.pending() < 0 || record.alive() < 0) {
            issues.add("INV-8 计数为负：remaining=" + record.remaining()
                    + " pending=" + record.pending() + " alive=" + record.alive());
        }
        if (!Double.isFinite(record.dpShared()) || record.dpShared() < 0.0) {
            issues.add("INV-8 共享 DP 非法：" + record.dpShared());
        }
        if (record.dpAccruedTicks() < 0L) {
            issues.add("INV-8 dpAccruedTicks 为负：" + record.dpAccruedTicks());
        }
        for (Map.Entry<UUID, Double> entry : record.dpPerPlayer().entrySet()) {
            Double balance = entry.getValue();
            if (entry.getKey() == null || balance == null
                    || !Double.isFinite(balance) || balance < 0.0) {
                issues.add("INV-8 独立 DP 余额非法：" + entry.getKey() + " -> " + balance);
            }
        }

        // INV-4 / INV-5：一个实体只能属于一个槽位；ON_FIELD 必须带实体 UUID。
        // SlotState 的紧凑构造器已经保证后者，这里保留检查是为了"以后有人放宽构造器"时能立刻发现。
        Set<UUID> onField = new HashSet<>();
        for (Map.Entry<UUID, Deck> entry : record.decks().entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                issues.add("附加：decks 含 null 键或 null 卡组");
                continue;
            }
            Deck deck = entry.getValue();
            if (deck.slotCount() <= 0) {
                issues.add("附加：玩家 " + entry.getKey() + " 的卡组槽位数 <= 0");
                continue;
            }
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                SlotState state = deck.slotState(slot);
                if (state == null) {
                    issues.add("附加：玩家 " + entry.getKey() + " 的槽位 " + slot + " 状态为 null");
                    continue;
                }
                if (state.isOnField()) {
                    UUID entityId = state.entityId();
                    if (entityId == null) {
                        issues.add("INV-5 玩家 " + entry.getKey() + " 的槽位 " + slot + " 是 ON_FIELD 但没有实体 UUID");
                    } else {
                        if (rosterIds.contains(entityId)) {
                            issues.add("INV-5 干员实体 " + entityId + " 同时出现在 ON_FIELD 槽位与 roster 中");
                        }
                        if (!onField.add(entityId)) {
                            issues.add("INV-4 干员实体 " + entityId + " 被多个槽位同时引用");
                        }
                    }
                }
                if (state.isCooldown() && state.remainingTicks() < 0) {
                    issues.add("附加：玩家 " + entry.getKey() + " 的槽位 " + slot + " 冷却为负");
                }
            }
        }

        // 附加：已触发波次非负、不重复（读档路径逐项 markWaveFired，已兜住，仍做防御检查）。
        Set<Integer> fired = new HashSet<>();
        for (int index : record.firedWaves()) {
            if (index < 0) {
                issues.add("附加：firedWaves 含负下标 " + index);
            } else if (!fired.add(index)) {
                issues.add("附加：firedWaves 含重复下标 " + index);
            }
        }

        return issues;
    }
}
