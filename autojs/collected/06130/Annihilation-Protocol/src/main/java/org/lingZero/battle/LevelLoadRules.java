package org.lingZero.battle;

/**
 * 记录载入 / 会话建立时的**唯一规范化入口**（纯逻辑，可被 `/ap selftest` 覆盖）。
 *
 * <p>为什么要拆开：`LevelRegistry` 必须**先归一化、再**用归一化后的 `cellState()` 还原格占用，
 * 否则分配器里会留下 ACTIVE 而记录推导出 RESERVED —— 同一个事实两份真值（审查 P0-3）。
 *
 * <p>两个调用点（载入 `LevelRegistry.load`、会话建立 `LevelRegistry.normalizeForNewSession`）都必须只调这里，
 * 不允许再各写一套"只降级不计数"的分叉（评审 P1-1）。
 *
 * <p>状态规则：
 * <ul>
 *   <li>`RUNNING` → `IDLE`（崩溃/强杀：本局作废，计数归零、`levelTicks` 归零）；</li>
 *   <li>`PAUSED` 保留（唯一可跨关服保留的状态；`gateHp/remaining/pending/interval/participants` 全部保留）；</li>
 *   <li>`PAUSED` 且 `gateHp <= 0`（退化数据）→ `DEFEAT`；</li>
 *   <li>其余状态：计数归零、蓝门回满、参与者/队列/起局快照清空。</li>
 * </ul>
 */
public final class LevelLoadRules {
    private LevelLoadRules() {
    }

    /**
     * @param defaultGateMaxHp    蓝门血量缺省值（来自 `Config.gateMaxHp`；`battle` 不依赖 Config）
     * @param defaultSpawnInterval 生成间隔缺省值（来自 `Config.spawnIntervalTicks`）
     * @return 是否发生了改动（幂等：第二次调用返回 false）
     */
    public static boolean normalize(LevelRecord record, int defaultGateMaxHp, int defaultSpawnInterval) {
        boolean changed = false;

        // 1) 先定状态：RUNNING 一律作废；PAUSED 的退化数据自愈为 DEFEAT
        if (record.state() == LevelState.RUNNING) {
            record.setState(LevelState.IDLE);
            record.setLevelTicks(0);
            changed = true;
        } else if (record.state() == LevelState.PAUSED && record.gateHp() <= 0) {
            record.setState(LevelState.DEFEAT);
            changed = true;
        }

        // 2) 再按状态决定计数
        if (record.gateMaxHp() <= 0) {
            record.setGateMaxHp(defaultGateMaxHp);
            changed = true;
        }
        if (record.state() == LevelState.PAUSED) {
            if (record.interval() <= 0) {
                record.setInterval(defaultSpawnInterval);
                changed = true;
            }
            if (record.gateHp() > record.gateMaxHp()) {
                record.setGateHp(record.gateMaxHp());
                changed = true;
            }
            if (record.remaining() < record.pending()) {
                record.setRemaining(record.pending());
                changed = true;
            }
            // 计数等式在 PAUSED 也不能破：pending 是队列，enemyRoster 是已生成未结算的敌人身份。
            // remaining 偏低时用两者之和修复（roster 包含尚未加载的敌人，不能拿 alive 代替）；
            // remaining 偏高说明 roster 可能丢条目，不猜着砍，留给 INV-1 报出来。
            long accounted = (long) record.pending() + record.enemyRosterCount();
            if (record.remaining() < accounted) {
                record.setRemaining((int) Math.min(Integer.MAX_VALUE, accounted));
                changed = true;
            }
            // alive 不落盘：载入时必须从 0 开始，由接管逐个累加
            if (record.alive() != 0) {
                record.setAlive(0);
                changed = true;
            }
            // 缺省按"自动暂停"处理，让参与者回来时能自愈恢复（手动暂停必须显式记录）
            if (record.pauseCause() == PauseCause.NONE) {
                record.setPauseCause(PauseCause.AUTO);
                changed = true;
            }
        } else {
            if (record.remaining() != 0 || record.alive() != 0 || record.pending() != 0) {
                record.setRemaining(0);
                record.setAlive(0);
                record.setPending(0);
                changed = true;
            }
            // 非活跃状态没有"本局"：roster 必须清空（INV-6）。PAUSED 是唯一保留 roster 的状态。
            if (record.rosterSize() != 0) {
                record.clearRoster();
                changed = true;
            }
            // 非 PAUSED 没有"本局"：技能状态不能跨局保留（RUNNING→IDLE 也走这里）。
            if (!record.skillStates().isEmpty()) {
                record.clearSkillStates();
                changed = true;
            }
            if (record.gateHp() != record.gateMaxHp()) {
                record.setGateHp(record.gateMaxHp());
                changed = true;
            }
            if (!record.participants().isEmpty()) {
                record.setParticipants(java.util.List.of());
                changed = true;
            }
            if (record.pauseCause() != PauseCause.NONE) {
                record.setPauseCause(PauseCause.NONE);
                changed = true;
            }
            if (record.runGate() != null) {
                record.setRunGate(null);
                changed = true;
            }
        }
        return changed;
    }
}
