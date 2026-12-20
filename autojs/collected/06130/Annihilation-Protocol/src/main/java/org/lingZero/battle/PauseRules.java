package org.lingZero.battle;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * 暂停/恢复判定（纯逻辑，可被 /ap selftest 覆盖）。
 *
 * <p>名单口径：participants 是 `/ap start` 时登记的全服在线玩家；inDimension 是**当前**位于关卡维度的玩家集合。
 * 只对 AUTO 做自动恢复；MANUAL 永远等 `/ap resume`。空名单 → 两者皆 false（控制台开局不自动暂停）。
 */
public final class PauseRules {
    private PauseRules() {
    }

    public static boolean shouldPause(LevelState state, List<UUID> participants, Collection<UUID> inDimension) {
        if (state != LevelState.RUNNING || participants.isEmpty()) {
            return false;
        }
        for (UUID id : participants) {
            if (!inDimension.contains(id)) {
                return true;
            }
        }
        return false;
    }

    public static boolean shouldResume(LevelState state, PauseCause cause, List<UUID> participants,
            Collection<UUID> inDimension) {
        if (state != LevelState.PAUSED || cause != PauseCause.AUTO || participants.isEmpty()) {
            return false;
        }
        for (UUID id : participants) {
            if (!inDimension.contains(id)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 参与者是否全部在场。**空名单返回 true**：与 shouldPause/shouldResume 的“空名单不参与判定”同构，
     * 否则控制台起局（无在线玩家）被 AUTO 暂停后 /ap resume 会永远被拒（评审 P1-1）。
     */
    public static boolean allPresent(List<UUID> participants, Collection<UUID> inDimension) {
        if (participants.isEmpty()) {
            return true;
        }
        for (UUID id : participants) {
            if (!inDimension.contains(id)) {
                return false;
            }
        }
        return true;
    }
}
