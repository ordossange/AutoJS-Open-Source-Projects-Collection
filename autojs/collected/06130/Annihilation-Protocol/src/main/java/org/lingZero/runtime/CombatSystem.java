package org.lingZero.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.AttackModifier;
import org.lingZero.battle.AttackOutcome;
import org.lingZero.battle.AttackPattern;
import org.lingZero.battle.AttackSpec;
import org.lingZero.battle.ChainRules;
import org.lingZero.battle.ChainSpec;
import org.lingZero.battle.DamageKind;
import org.lingZero.battle.DamageRules;
import org.lingZero.battle.HitShape;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.TargetSelector;
import org.lingZero.battle.TargetingRules;
import org.lingZero.entity.EnemyEntity;
import org.lingZero.entity.OperatorEntity;

/**
 * 战斗结算：干员攻击"自己阻挡的 + 落在自己射程内的"敌人，敌人只攻击阻挡自己的干员。全部服务端权威。
 * 本包不接触任何渲染/动画库：攻击演出由实体自己的 afterAttack() 触发。
 *
 * <p>普攻走 {@link AttackSpec}：MVP 支持 SINGLE/SPLASH；主目标选择由 {@link TargetSelector}
 * 的候选视图负责，battle 层不依赖实体。溅射以主目标格为中心，候选只来自当前会话的
 * {@code loadedEnemies}，不跨关卡查询。
 *
 * <p>伤害走 {@link DamageRules} 的属性结算，再以自定义伤害类型 {@code ap_battle} 落到实体上。
 * 该伤害类型挂了 {@code bypasses_armor/effects/enchantments/resistance} 四个标签，
 * 因此原版护甲、抗性药水、附魔保护都不再参与——属性口径必须由本类独占，
 * 否则同一刀会被两套规则各削一次。
 *
 * <p>分工：**结构上不可变**的减伤层用标签焊死（四个 {@code bypasses_*}）；**将来可能需要拧回来**
 * 的节流用参数，所以无敌帧不挂 {@code bypasses_cooldown}，而由 {@link Config#hurtInvulnerabilityTicks}
 * 在每次 {@code hurt()} 前显式写入：0 = 定时调度下每刀必中；调到 >= 20 即恢复原版语义。
 */
public final class CombatSystem {
    /** 自定义伤害类型（数据包定义见 {@code data/annihilation_protocol/damage_type/ap_battle.json}）。 */
    private static final ResourceKey<DamageType> AP_BATTLE = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(AnnihilationProtocolMod.MODID, "ap_battle"));

    /** 降级日志各只打一次：数据包写错时每刀刷一条会把日志冲垮。 */
    private static boolean sourceFallbackWarned;
    private static boolean unknownUnitWarned;

    private CombatSystem() {
    }

    public static void tick(BattleSession session) {
        if (session.state() != LevelState.RUNNING) {
            return;
        }
        for (OperatorEntity operator : session.loadedOperators()) {
            if (!operator.readyToAttack()) {
                continue;
            }
            AttackSpec spec = effectiveAttack(operator);
            if (spec.pattern() == AttackPattern.ALL_BLOCKED) {
                AttackOutcome outcome = executeAllBlocked(session, operator, spec);
                if (outcome.executed()) {
                    operator.afterAttack();
                }
                if (session.state() != LevelState.RUNNING) {
                    return;
                }
                continue;
            }
            List<EnemyEntity> eligible = eligibleTargets(session, operator, spec);
            if (eligible.isEmpty()) {
                continue;
            }
            TargetSelector.Candidate primaryView = TargetSelector
                    .selectPrimary(toCandidates(session, operator, eligible))
                    .orElse(null);
            if (primaryView == null) {
                continue;
            }
            EnemyEntity primary = findEnemy(session, primaryView.uuid());
            if (primary == null) {
                continue;
            }
            AttackOutcome outcome = executeAttack(session, operator, primary, spec);
            // 报告约定：冷却/动画由 executed 决定，不由“是否造成伤害”决定。
            if (outcome.executed()) {
                operator.afterAttack();
            }
            if (session.state() != LevelState.RUNNING) {
                return;
            }
        }
        for (EnemyEntity enemy : session.loadedEnemies()) {
            if (session.state() != LevelState.RUNNING) {
                return;
            }
            OperatorEntity blocker = enemy.getBlocker();
            if (blocker == null || !blocker.isAlive() || blocker.isRemoved()) {
                continue;
            }
            if (!enemy.readyToAttack()) {
                continue;
            }
            // 敌人仍按“实际命中”决定是否吃冷却：本轮只扩干员普攻，不改变敌人语义。
            if (strike(enemy, blocker).applied()) {
                enemy.afterAttack();
            }
        }
    }

    /** 每刀从基础 profile 叠加当前运行期修正；不做持久化、不缓存 effective spec。 */
    private static AttackSpec effectiveAttack(OperatorEntity operator) {
        AttackSpec spec = operator.definition().combatProfile().basicAttack();
        // 快照：modifier 在 apply 内改列表不能抛 ConcurrentModificationException。
        for (AttackModifier modifier : List.copyOf(operator.activeAttackModifiers())) {
            spec = Objects.requireNonNull(modifier.apply(spec), "attack modifier returned null");
        }
        return spec;
    }

    /** 当前关卡内、当前干员打得到的所有敌人；只读本会话，不跨关卡。 */
    private static List<EnemyEntity> eligibleTargets(BattleSession session, OperatorEntity operator, AttackSpec spec) {
        List<EnemyEntity> targets = new ArrayList<>();
        for (EnemyEntity enemy : List.copyOf(session.loadedEnemies())) {
            if (!enemy.isAlive() || enemy.isRemoved()) {
                continue;
            }
            // 近战能打到贴身敌人，靠的是 blockedBySelf，不是射程；射程只决定额外目标。
            if (!TargetingRules.canAttack(enemy.getBlocker() == operator, inAttackRange(operator, enemy, spec))) {
                continue;
            }
            targets.add(enemy);
        }
        return targets;
    }

    /** runtime 侧把实体投影成 battle 层候选，避免 battle import entity。 */
    private static List<TargetSelector.Candidate> toCandidates(BattleSession session, OperatorEntity operator,
            List<EnemyEntity> enemies) {
        List<TargetSelector.Candidate> candidates = new ArrayList<>(enemies.size());
        for (EnemyEntity enemy : enemies) {
            candidates.add(new TargetSelector.Candidate(
                    enemy.getUUID(),
                    enemy.getBlocker() == operator,
                    distanceToGateSq(session, enemy)));
        }
        return candidates;
    }

    @Nullable
    private static EnemyEntity findEnemy(BattleSession session, UUID uuid) {
        for (EnemyEntity enemy : session.loadedEnemies()) {
            if (enemy.getUUID().equals(uuid)) {
                return enemy;
            }
        }
        return null;
    }

    private static AttackOutcome executeAttack(BattleSession session, OperatorEntity operator,
            EnemyEntity primary, AttackSpec spec) {
        if (spec.pattern() == AttackPattern.SINGLE) {
            DamageResult result = applyDamage(operator, primary, spec.damage().kind(), 1.0);
            return AttackOutcome.single(result.applied(), result.damage());
        }
        if (spec.pattern() == AttackPattern.SPLASH) {
            HitShape shape = spec.splashShape();
            BlockPos center = primary.blockPosition();
            List<EnemyEntity> hits = new ArrayList<>();
            for (EnemyEntity enemy : List.copyOf(session.loadedEnemies())) {
                if (!enemy.isAlive() || enemy.isRemoved()) {
                    continue;
                }
                if (shape.contains(enemy.blockPosition().subtract(center))) {
                    hits.add(enemy);
                }
            }
            // 主目标必然在中心偏移 (0,0,0)；但若它刚好在收集前被移除，仍按一次攻击执行。
            if (hits.isEmpty()) {
                hits.add(primary);
            }
            int hitCount = 0;
            double totalDamage = 0.0;
            for (EnemyEntity target : hits) {
                if (!target.isAlive() || target.isRemoved()) {
                    continue;
                }
                double multiplier = target.getUUID().equals(primary.getUUID()) ? 1.0 : spec.splashFalloff();
                DamageResult result = applyDamage(operator, target, spec.damage().kind(), multiplier);
                if (result.applied()) {
                    hitCount++;
                }
                totalDamage += result.damage();
                if (session.state() != LevelState.RUNNING) {
                    break;
                }
            }
            return new AttackOutcome(true, hitCount > 0, hitCount, totalDamage);
        }
        if (spec.pattern() == AttackPattern.CHAIN) {
            return executeChain(session, operator, primary, spec);
        }
        throw new IllegalStateException("未知攻击模式: " + spec.pattern());
    }

    /** ALL_BLOCKED：一次性攻击自己阻挡的所有敌人；无阻挡目标时不算一次攻击。 */
    private static AttackOutcome executeAllBlocked(BattleSession session, OperatorEntity operator, AttackSpec spec) {
        List<EnemyEntity> blocked = new ArrayList<>();
        for (EnemyEntity enemy : List.copyOf(session.loadedEnemies())) {
            if (enemy.isAlive() && !enemy.isRemoved() && enemy.getBlocker() == operator) {
                blocked.add(enemy);
            }
        }
        if (blocked.isEmpty()) {
            return AttackOutcome.notExecuted();
        }
        List<TargetSelector.Candidate> selected = TargetSelector.selectAllBlocked(
                toCandidates(session, operator, blocked));
        if (selected.isEmpty()) {
            return AttackOutcome.notExecuted();
        }
        int hitCount = 0;
        double totalDamage = 0.0;
        for (TargetSelector.Candidate candidate : selected) {
            EnemyEntity target = findEnemy(session, candidate.uuid());
            if (target == null || !target.isAlive() || target.isRemoved()) {
                continue;
            }
            DamageResult result = applyDamage(operator, target, spec.damage().kind(), 1.0);
            if (result.applied()) {
                hitCount++;
            }
            totalDamage += result.damage();
            if (session.state() != LevelState.RUNNING) {
                break;
            }
        }
        return new AttackOutcome(true, hitCount > 0, hitCount, totalDamage);
    }

    /** 主目标 + 最多 maxJumps 次额外跳跃；每跳从上一跳位置找最近、未命中的目标。 */
    private static AttackOutcome executeChain(BattleSession session, OperatorEntity operator,
            EnemyEntity primary, AttackSpec spec) {
        ChainSpec chain = spec.chain();
        Set<UUID> visited = new HashSet<>();
        int hitCount = 0;
        double totalDamage = 0.0;

        DamageResult first = applyDamage(operator, primary, spec.damage().kind(), 1.0);
        if (first.applied()) {
            hitCount++;
        }
        totalDamage += first.damage();
        visited.add(primary.getUUID());
        BlockPos from = primary.blockPosition();

        for (int jump = 1; jump <= chain.maxJumps(); jump++) {
            if (session.state() != LevelState.RUNNING) {
                break;
            }
            ChainRules.Candidate next = ChainRules.nextTarget(
                    chainCandidates(session),
                    from,
                    chain.jumpRadius(),
                    visited).orElse(null);
            if (next == null) {
                break;
            }
            // 先记再查：目标可能在本 tick 被别的伤害移除，不能让它重复成为候选。
            visited.add(next.uuid());
            EnemyEntity target = findEnemy(session, next.uuid());
            if (target == null) {
                continue;
            }
            double multiplier = Math.pow(chain.jumpFalloff(), jump);
            DamageResult result = applyDamage(operator, target, spec.damage().kind(), multiplier);
            if (result.applied()) {
                hitCount++;
            }
            totalDamage += result.damage();
            from = target.blockPosition();
        }
        return new AttackOutcome(true, hitCount > 0, hitCount, totalDamage);
    }

    /** 链术候选：当前会话存活敌人；visited 由调用方排除。 */
    private static List<ChainRules.Candidate> chainCandidates(BattleSession session) {
        List<ChainRules.Candidate> candidates = new ArrayList<>();
        for (EnemyEntity enemy : List.copyOf(session.loadedEnemies())) {
            if (!enemy.isAlive() || enemy.isRemoved()) {
                continue;
            }
            candidates.add(new ChainRules.Candidate(
                    enemy.getUUID(),
                    enemy.blockPosition(),
                    distanceToGateSq(session, enemy)));
        }
        return candidates;
    }

    /**
     * 目标到蓝门的水平距离平方（只用来排序，开方没有意义）。
     * 蓝门尚未配置时返回 0，让所有候选落在同一优先级上——稳定循环即保持 loadedEnemies 的原序。
     */
    private static double distanceToGateSq(BattleSession session, EnemyEntity enemy) {
        BlockPos gate = session.gatePos();
        if (gate == null) {
            return 0.0;
        }
        double dx = gate.getX() - enemy.getX();
        double dz = gate.getZ() - enemy.getZ();
        return dx * dx + dz * dz;
    }

    /** 目标所在格相对干员所在格的偏移是否落在干员射程内（近战类型只含自身格）。 */
    private static boolean inAttackRange(OperatorEntity operator, EnemyEntity enemy, AttackSpec spec) {
        BlockPos offset = enemy.blockPosition().subtract(operator.blockPosition());
        return spec.range().contains(offset);
    }

    /**
     * 对单个目标结算一次伤害。
     *
     * @param multiplier 溅射衰减；单体固定 1.0
     */
    private static DamageResult applyDamage(LivingEntity attacker, LivingEntity target, DamageKind kind,
            double multiplier) {
        if (!(attacker.level() instanceof ServerLevel level)) {
            return new DamageResult(false, 0.0);
        }
        if (!isNativeUnit(attacker) || !isNativeUnit(target)) {
            // 未登记的单位没有 DamageKind / DEF / RES 口径：整刀交回原版 mobAttack（含护甲与无敌帧），但不静默
            warnUnknownUnit(attacker, target);
            float before = target.getHealth();
            boolean applied = target.hurt(level.damageSources().mobAttack(attacker),
                    (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE));
            return new DamageResult(applied, applied ? Math.max(0.0, before - target.getHealth()) : 0.0);
        }
        double resolved = DamageRules.resolve(kind, attackOf(attacker), defenseOf(target), resistanceOf(target))
                * multiplier;
        if (resolved <= 0.0) {
            logSwallowed("结算结果为 0", attacker, target, kind, resolved);
            return new DamageResult(false, 0.0);
        }
        // 先四舍五入再保底 1 点：裸 (float) 会把 12.5 截成 12，5% 保底会凭空少一截
        float finalDamage = (float) Math.max(1.0, Math.round(resolved));
        DamageSource source = battleSource(level, attacker);
        if (source == null) {
            logSwallowed("伤害类型缺失，已退回 mobAttack", attacker, target, kind, resolved);
            source = level.damageSources().mobAttack(attacker);
        }
        // 无敌帧由本模组显式控制（见 Config.hurtInvulnerabilityTicks）：0 让每刀必中，
        // 调大即恢复原版语义；用参数而不是 bypass 标签，是为了将来需要节流时能拧回来
        target.invulnerableTime = Math.max(0, Config.hurtInvulnerabilityTicks);
        float before = target.getHealth();
        if (!target.hurt(source, finalDamage)) {
            logSwallowed("hurt() 返回 false（暂停 / 无敌 / 无敌帧）", attacker, target, kind, resolved);
            return new DamageResult(false, 0.0);
        }
        return new DamageResult(true, Math.max(0.0, before - target.getHealth()));
    }

    /** 敌人普攻仍是单目标；返回结果供调用方保持原来的“命中才进冷却”语义。 */
    private static AttackOutcome strike(LivingEntity attacker, LivingEntity target) {
        DamageResult result = applyDamage(attacker, target, damageKindOf(attacker), 1.0);
        return new AttackOutcome(true, result.applied(), result.applied() ? 1 : 0, result.damage());
    }

    private record DamageResult(boolean applied, double damage) {
    }

    /**
     * 取自定义伤害类型构造 DamageSource。
     *
     * @return 注册表里取不到时返回 null，由调用方降级到 {@code mobAttack}（只记一次 WARN）
     */
    @Nullable
    private static DamageSource battleSource(ServerLevel level, LivingEntity attacker) {
        try {
            Holder<DamageType> holder = level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(AP_BATTLE);
            return new DamageSource(holder, attacker);
        } catch (RuntimeException e) {
            if (!sourceFallbackWarned) {
                sourceFallbackWarned = true;
                AnnihilationProtocolMod.LOGGER.warn("[AP] 伤害类型 {} 取不到，伤害退回原版 mobAttack（护甲/抗性/无敌帧将重新生效）：{}",
                        AP_BATTLE.location(), e.toString());
            }
            return null;
        }
    }

    private static boolean isNativeUnit(LivingEntity entity) {
        return entity instanceof EnemyEntity || entity instanceof OperatorEntity;
    }

    private static DamageKind damageKindOf(LivingEntity attacker) {
        if (attacker instanceof EnemyEntity enemy) {
            return enemy.damageKind();
        }
        if (attacker instanceof OperatorEntity operator) {
            return operator.damageKind();
        }
        return DamageKind.PHYSICAL;
    }

    private static double attackOf(LivingEntity attacker) {
        if (attacker instanceof EnemyEntity enemy) {
            return enemy.getAttackDamage();
        }
        if (attacker instanceof OperatorEntity operator) {
            return operator.getAttackDamage();
        }
        return attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    private static double defenseOf(LivingEntity target) {
        if (target instanceof EnemyEntity enemy) {
            return enemy.defense();
        }
        if (target instanceof OperatorEntity operator) {
            return operator.defense();
        }
        return 0.0;
    }

    private static double resistanceOf(LivingEntity target) {
        if (target instanceof EnemyEntity enemy) {
            return enemy.resistance();
        }
        if (target instanceof OperatorEntity operator) {
            return operator.resistance();
        }
        return 0.0;
    }

    /** 被吞的每一刀只在 debugLogging 下落日志：正常战斗里这属于设计内路径（暂停 / 已死）。 */
    private static void logSwallowed(String reason, LivingEntity attacker, LivingEntity target,
            DamageKind kind, double resolved) {
        if (Config.debugLogging) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 伤害被吞（{}）：{} -> {}，{} 结算 {}", reason,
                    attacker.getType(), target.getType(), kind, resolved);
        }
    }

    private static void warnUnknownUnit(LivingEntity attacker, LivingEntity target) {
        if (!unknownUnitWarned) {
            unknownUnitWarned = true;
            AnnihilationProtocolMod.LOGGER.warn("[AP] 战斗结算遇到未登记单位（{} -> {}），该刀退回原版 mobAttack",
                    attacker.getType(), target.getType());
        }
    }
}
