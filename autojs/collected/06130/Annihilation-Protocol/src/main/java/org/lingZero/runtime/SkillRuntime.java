package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.battle.AttackModifier;
import org.lingZero.battle.LevelRecord;
import org.lingZero.battle.LevelSkillState;
import org.lingZero.battle.SkillRegistry;
import org.lingZero.battle.SkillRules;
import org.lingZero.battle.SkillSpec;
import org.lingZero.entity.OperatorEntity;

/**
 * 技能运行期投影：LevelRecord.skillStates 是持久化权威，本类只负责
 * 把状态投影成实体上的 AttackModifier，并按 levelTicks 推进状态。
 *
 * <p>不落盘、不依赖客户端；tick 由 BattleSession 调用。
 */
public final class SkillRuntime {
    /** 已挂到实体上的 modifier；区块卸载后实体投影消失，条目也要清掉。 */
    private final Map<UUID, List<AttackModifier>> applied = new HashMap<>();

    /**
     * 施放技能。调用方负责 RUNNING 状态检查与落盘。
     *
     * @return false = 已有 active/冷却 / 状态过期但仍未清理 / 记录拒绝
     */
    public boolean cast(LevelRecord record, OperatorEntity operator, SkillSpec spec, int levelTicks) {
        long now = levelTicks;
        LevelSkillState existing = record.skillState(operator.getUUID());
        if (existing != null && (existing.active(now) || existing.cooling(now))) {
            return false;
        }
        // 过期残条先清掉，再写新的 active。
        removeApplied(operator);
        record.removeSkillState(operator.getUUID());
        for (AttackModifier modifier : spec.modifiers()) {
            operator.addAttackModifier(modifier);
        }
        applied.put(operator.getUUID(), List.copyOf(spec.modifiers()));
        if (!record.setSkillState(new LevelSkillState(
                operator.getUUID(), spec.id(), now + spec.durationTicks(), 0L))) {
            removeApplied(operator);
            return false;
        }
        return true;
    }

    /** 主动清除（死亡/撤退/命令）。 */
    public boolean clear(LevelRecord record, OperatorEntity operator) {
        boolean changed = removeApplied(operator);
        changed |= record.removeSkillState(operator.getUUID());
        return changed;
    }

    /** 只有 UUID 的清理（区块未加载时对账/撤退兜底）。 */
    public boolean clear(LevelRecord record, UUID entityId) {
        return clear(record, entityId, List.of());
    }

    /** 有 loaded 列表时同时摘掉仍存活实体上的投影，避免簿记与实体漂移。 */
    public boolean clear(LevelRecord record, UUID entityId, List<OperatorEntity> loaded) {
        boolean changed = false;
        for (OperatorEntity operator : loaded) {
            if (operator.getUUID().equals(entityId)) {
                changed |= removeApplied(operator);
            }
        }
        changed |= applied.remove(entityId) != null;
        changed |= record.removeSkillState(entityId);
        return changed;
    }

    /** 实体区块卸载：modifier 投影已随实体消失，但持久化状态保留。 */
    public void onOperatorUnloaded(UUID entityId) {
        applied.remove(entityId);
    }

    /** 新局/重置：只清运行期投影；LevelRecord 状态由 startRun/resetRun 清。 */
    public void clearAll() {
        applied.clear();
    }

    /**
     * RUNNING tick：推进 active→cooldown→删除，并同步已加载实体的 modifier。
     *
     * @return record 是否发生变化（调用方负责 markDirty/flush）
     */
    public boolean tick(LevelRecord record, List<OperatorEntity> loaded, int levelTicks) {
        boolean changed = pruneUnowned(record, loaded);
        long now = levelTicks;
        for (LevelSkillState state : List.copyOf(record.skillStates())) {
            UUID id = state.entityId();
            SkillSpec spec = SkillRegistry.skill(state.skillId()).orElse(null);
            if (spec == null) {
                AnnihilationProtocolMod.LOGGER.warn("[AP] 未知技能 {}（实体 {}），丢弃持久化状态", state.skillId(), id);
                removeAppliedById(id, loaded);
                record.removeSkillState(id);
                changed = true;
                continue;
            }
            SkillRules.Transition transition = SkillRules.tick(state, spec, now);
            if (transition.remove()) {
                removeAppliedById(id, loaded);
                record.removeSkillState(id);
                changed = true;
            } else if (!transition.next().equals(state)) {
                removeAppliedById(id, loaded);
                record.setSkillState(transition.next());
                changed = true;
            }
        }
        syncLoaded(record, loaded);
        return changed;
    }

    /** PAUSED 只同步投影，不推进时间；同时用于 RUNNING tick 的最后一步。 */
    public void syncLoaded(LevelRecord record, List<OperatorEntity> loaded) {
        Set<UUID> loadedIds = new HashSet<>();
        for (OperatorEntity operator : loaded) {
            loadedIds.add(operator.getUUID());
        }
        applied.keySet().removeIf(id -> !loadedIds.contains(id));

        for (OperatorEntity operator : loaded) {
            LevelSkillState state = record.skillState(operator.getUUID());
            if (state != null && state.active(record.levelTicks())) {
                if (!applied.containsKey(operator.getUUID())) {
                    for (AttackModifier modifier : SkillRegistry.skill(state.skillId())
                            .map(SkillSpec::modifiers).orElse(List.of())) {
                        operator.addAttackModifier(modifier);
                    }
                    applied.put(operator.getUUID(), SkillRegistry.skill(state.skillId())
                            .map(SkillSpec::modifiers).orElse(List.of()));
                }
            } else if (applied.containsKey(operator.getUUID())) {
                // 状态已过期/冷却：把曾经挂上的投影摘掉。
                removeApplied(operator);
            }
        }
    }

    /** 状态必须仍由本局拥有；只是区块未加载（仍在槽位/roster）不能删。 */
    private boolean pruneUnowned(LevelRecord record, List<OperatorEntity> loaded) {
        boolean changed = false;
        for (LevelSkillState state : List.copyOf(record.skillStates())) {
            if (!record.ownsEntity(state.entityId())) {
                removeAppliedById(state.entityId(), loaded);
                record.removeSkillState(state.entityId());
                changed = true;
            }
        }
        return changed;
    }

    private boolean removeApplied(OperatorEntity operator) {
        List<AttackModifier> modifiers = applied.remove(operator.getUUID());
        if (modifiers == null) {
            return false;
        }
        for (AttackModifier modifier : modifiers) {
            operator.removeAttackModifier(modifier);
        }
        return true;
    }

    private void removeAppliedById(UUID id, List<OperatorEntity> loaded) {
        for (OperatorEntity operator : loaded) {
            if (operator.getUUID().equals(id)) {
                removeApplied(operator);
                return;
            }
        }
        applied.remove(id);
    }
}
