package org.lingZero.entity;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.AttackRange;
import org.lingZero.battle.ChainSpec;
import org.lingZero.battle.CombatProfile;
import org.lingZero.battle.DamageKind;

/**
 * 类型定义表，客户端与服务端共用，命令补全与网络请求都从这里取。
 */
public final class Definitions {
    // 数值口径（不是中性值）：血量/攻击走方舟量级，因为本模组的 DEF 是**固定值减法**，而原版护甲是
    // 百分比减伤——把 def=120 塞进 ARMOR 得到的是"来袭越低减得越少"的比例，函数族不相容，只能靠大数值对拼。
    // 当前两把：干员 250−30=220/刀、敌人 180−120=60/刀；speed / interval / blockCost / blockCapacity
    // 这些节奏参数不随数值口径一起调（它们决定手感，和"打掉多少血"是两件事）。
    // 血量另受原版 Attributes.MAX_HEALTH 的区间 [1, 1024] 约束：AttributeInstance.calculateValue() 走
    // RangedAttribute.sanitizeValue 直接钳制，超限既不抛错也不打日志（1200 会静默变成 1024）。
    // 方舟量级（数千血）在这里表达不了；将来要那是整体缩放，不是把定义值往上硬顶。
    // 再部署冷却只属于干员：敌人不在卡组里、没有槽位、也不会被再次部署，
    // 所以 EnemyDefinition 刻意不带该字段（不是漏了，加进去只会是恒为 0 的死字段）。
    // res 从 0.0 改成 0.3 是**为了让法抗分支真的执行**：{@code DamageRules.resolve} 的 ARTS 口径是
    // ATK × (1 - res)，敌人 res 恒为 0 时该乘法退化为恒等，术师与法术伤害"看起来接通了"、实际一行都没跑。
    // 0.3 之下术师每刀 400 × 0.7 = 280 —— "280 而不是 400"就是 ARTS + RES 双分支都执行了的可观测证据。
    public static final EnemyDefinition ENEMY_CRAWLER = new EnemyDefinition("enemy_crawler", 800.0F, 180.0F, 0.03, 1, 40,
            30.0, 0.3, DamageKind.PHYSICAL);
    // 末尾的 200 是**再部署冷却（tick）**：方舟基础再部署是 70 秒 = 1400 tick，
    // 当前取 200（10 秒）便于实测迭代，**不是最终值**。
    // 更末尾的 10 是**部署费用（DP 点数）**：初始 DP 也是 10，即"开局恰好放一个近卫"。
    public static final OperatorDefinition OPERATOR_GUARD = new OperatorDefinition("operator_guard", 1000.0F, 250.0F, 1, 30,
            120.0, 0.0, AttackRange.SINGLE, DamageKind.PHYSICAL, 200, 10);
    // 术师：ARTS 口径 + RING_3X3 格集 + 阻挡容量 0，三个"已建成但从未执行"的接缝靠它同时点亮。
    // 阻挡容量 0 是远程的本质特征（不占阻挡位、敌人从所占格直接走过），也是阻挡系统对 0 容量的实测点。
    // 防御 0 / 法抗 0：术师靠距离活，不靠减伤；间隔 50 是近战 30 的 1.67 倍，火力靠单发 400 而非频率。
    // 末尾的 12 是**部署费用（DP 点数）**：比近卫贵 2 点，赶不上开局那一发，得靠回复攒。
    public static final OperatorDefinition OPERATOR_CASTER = new OperatorDefinition("operator_caster", 700.0F, 400.0F, 0,
            50, 0.0, 0.0, AttackRange.RING_3X3, DamageKind.ARTS, 200, 12);
    // 扩散术师：与中坚术师共用基础面板，只把普攻换成 SPLASH；本轮用它验证溅射管线。
    // 溅射形状默认主目标 3×3、100% 伤害；具体范围/衰减后续可换配置，不改 CombatSystem。
    public static final OperatorDefinition OPERATOR_SPLASH_CASTER = new OperatorDefinition("operator_splash_caster",
            700.0F, 400.0F, 0, 50, 0.0, 0.0, 200, 14,
            CombatProfile.splash(AttackRange.RING_3X3, DamageKind.ARTS));
    // 链术师：与术师共用面板；主目标 + 2 跳，跳距 2 格，MVP 每跳 100% 伤害。
    // 具体跳数/半径/衰减是内容参数，后续可调，不改 CombatSystem。
    public static final OperatorDefinition OPERATOR_CHAIN_CASTER = new OperatorDefinition("operator_chain_caster",
            700.0F, 400.0F, 0, 50, 0.0, 0.0, 200, 14,
            CombatProfile.chain(AttackRange.RING_3X3, DamageKind.ARTS, new ChainSpec(2, 2.0, 1.0)));
    // 全阻挡群攻：近距离站场，一次攻击所有被自己阻挡的敌人，用来验证 ALL_BLOCKED。
    public static final OperatorDefinition OPERATOR_ALL_BLOCKED = new OperatorDefinition("operator_all_blocked",
            1000.0F, 250.0F, 3, 30, 120.0, 0.0, 200, 14,
            CombatProfile.allBlocked(AttackRange.SINGLE, DamageKind.PHYSICAL));

    private static final Map<String, EnemyDefinition> ENEMIES = Map.of(ENEMY_CRAWLER.id(), ENEMY_CRAWLER);
    private static final Map<String, OperatorDefinition> OPERATORS = Map.of(
            OPERATOR_GUARD.id(), OPERATOR_GUARD,
            OPERATOR_CASTER.id(), OPERATOR_CASTER,
            OPERATOR_SPLASH_CASTER.id(), OPERATOR_SPLASH_CASTER,
            OPERATOR_CHAIN_CASTER.id(), OPERATOR_CHAIN_CASTER,
            OPERATOR_ALL_BLOCKED.id(), OPERATOR_ALL_BLOCKED);

    /** 干员可选技能（内容表；只存 id，具体 SkillSpec 由 battle.SkillRegistry 解析）。 */
    private static final Map<String, List<String>> OPERATOR_SKILLS = Map.of(
            OPERATOR_GUARD.id(), List.of("debug_range_up", "debug_range_big"));

    private Definitions() {
    }

    public static Optional<EnemyDefinition> enemy(String id) {
        return Optional.ofNullable(ENEMIES.get(id));
    }

    public static EnemyDefinition enemyOrFallback(String id) {
        EnemyDefinition definition = ENEMIES.get(id);
        if (definition == null) {
            if (Config.debugLogging) {
                AnnihilationProtocolMod.LOGGER.warn("[AP] 未知敌人类型 {}，回退为 {}", id, ENEMY_CRAWLER.id());
            }
            return ENEMY_CRAWLER;
        }
        return definition;
    }

    public static Optional<OperatorDefinition> operator(String id) {
        return Optional.ofNullable(OPERATORS.get(id));
    }

    public static Collection<String> operatorIds() {
        return OPERATORS.keySet();
    }

    /** 该干员可选技能 id 列表；未知干员/无技能返回空表。 */
    public static List<String> skillsFor(String operatorId) {
        return OPERATOR_SKILLS.getOrDefault(operatorId, List.of());
    }

    /** 敌人 id 表（命令补全与波次配置校验用；与 {@link #operatorIds()} 对称）。 */
    public static Collection<String> enemyIds() {
        return ENEMIES.keySet();
    }
}
