package org.lingZero;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * 关卡与战斗的可调参数。数值在配置文件加载后才会写入静态字段，因此都带默认值。
 */
@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.IntValue GATE_MAX_HP = BUILDER
            .comment("蓝门最大生命值")
            .defineInRange("gateMaxHp", 3, 1, 1000);
    private static final ModConfigSpec.IntValue DEFAULT_ENEMY_COUNT = BUILDER
            .comment("/ap start 未指定数量时生成的敌人总数")
            .defineInRange("defaultEnemyCount", 5, 1, 500);
    private static final ModConfigSpec.IntValue SPAWN_INTERVAL_TICKS = BUILDER
            .comment("生成队列默认间隔（tick）")
            .defineInRange("spawnIntervalTicks", 40, 1, 12000);
    private static final ModConfigSpec.IntValue BLOCK_CHECK_INTERVAL_TICKS = BUILDER
            .comment("阻挡检测间隔（tick）")
            .defineInRange("blockCheckIntervalTicks", 5, 1, 100);
    private static final ModConfigSpec.DoubleValue BLOCK_RADIUS = BUILDER
            .comment("阻挡半径（格）：双方碰撞箱宽 0.6，箱体恰好贴合时中心距为 0.6，0.7 是留 0.1 容差的贴合阈值；超出即释放。",
                    "判据是含垂直分量的三维中心距（dx²+dy²+dz² <= r²），上下跨一格（dy = 1.0）不会被挡。")
            .defineInRange("blockRadius", 0.7, 0.1, 4.0);
    private static final ModConfigSpec.IntValue HURT_INVULNERABILITY_TICKS = BUILDER
            .comment("受击无敌帧（tick）。0 = 我们的每一刀都必定落地（攻击是定时调度的，不需要无敌帧节流）；",
                    "设为 >= 20 则恢复原版语义：同一受击方在窗口内的第二刀按原版规则被吞或只补差量。")
            .defineInRange("hurtInvulnerabilityTicks", 0, 0, 200);
    private static final ModConfigSpec.BooleanValue SHOW_HP_NAME_TAG = BUILDER
            .comment("是否用名字牌显示干员/敌人血量")
            .define("showHpNameTag", true);
    private static final ModConfigSpec.BooleanValue DEBUG_LOGGING = BUILDER
            .comment("输出关卡与网络调试日志")
            .define("debugLogging", false);
    private static final ModConfigSpec.IntValue LEVEL_CAPACITY = BUILDER
            .comment("每个世界（维度）可容纳的关卡数量。格阵形状由该数字自动派生（如 256 → 16x16，500 → 23x22=506）。",
                    "改动**需重启生效**（注册表在启动时冻结格阵；/ap grid 显示的是当前生效值）。",
                    "调大永远安全：格↔世界的映射只由固定的单格大小决定，改格数量不会移动已分配的格子。",
                    "调小到已有格索引之下会让那些关卡解析失败，按决策 6 处理：状态优先、拒绝加载、打日志。",
                    "单格大小固定为 16x16 区块（256x256 格），**不在此配置**（改它会让所有已分配格整体重映射，须走迁移）。",
                    "上限 65536 是因为分配器目前按格阵线性扫描空位；需要更大时先做空位游标优化。")
            .defineInRange("levelCapacity", 256, 1, 65536);

    // ── 费用（DP，方案《费用与撤退》§1）──────────────────────────────────────────────
    // dpRegenPerTick 是**每 tick**，不是每秒！写 0.05 才是"1 点 / 20 tick = 1 点 / 秒"；
    // 若按"每秒"的思路填 1.0，实际回复速度会快 20 倍（一秒 20 点），整个成本曲线直接失真。
    private static final ModConfigSpec.DoubleValue DP_INITIAL = BUILDER
            .comment("初始 DP：开局（以及独立模式下每名玩家加入）时给的部署费用点数")
            .defineInRange("dpInitial", 10.0, 0.0, 999.0);
    private static final ModConfigSpec.DoubleValue DP_REGEN_PER_TICK = BUILDER
            .comment("DP 自然回复速率：**每 tick** 回复多少点（不是每秒）。默认 0.05 = 1 点 / 20 tick = 1 点 / 秒。",
                    "想按每秒 N 点来配时请填 N / 20：直接填 N 会快 20 倍。")
            .defineInRange("dpRegenPerTick", 0.05, 0.0, 100.0);
    private static final ModConfigSpec.DoubleValue DP_CAP = BUILDER
            .comment("DP 上限：回复与撤退返还都不会超过该值（下限 1 是为了避免上限设成 0 后永远部署不了的死局）")
            .defineInRange("dpCap", 99.0, 1.0, 999.0);
    private static final ModConfigSpec.DoubleValue DP_REFUND_RATIO = BUILDER
            .comment("撤退返还比例：返还 = 该槽位干员 cost × 该比例（决策 E2 取 0.5），封顶 dpCap")
            .defineInRange("dpRefundRatio", 0.5, 0.0, 1.0);

    private static final ModConfigSpec.IntValue STRUCTURE_SECTIONS_PER_TICK = BUILDER
            .comment("关卡清理/填充任务每 tick 处理的区块段（LevelChunkSection）数。一段 = 16×16×16 = 4096 格。",
                    "按段预算而不是按方块：每 tick 的耗时有一个与盒子内容无关的上界。整段只有空气的段会被直接跳过，",
                    "所以大而空的盒子实际远比这个上限便宜。默认 8 段/tick = 最多 32768 格/tick，",
                    "恰好是原版 /fill 单次上限（32768）的量级；再大就要考虑单 tick 卡顿了。",
                    "一个 128×64×128 的实心盒子是 256 段，默认设置下约 32 tick（1.6 秒）清完。")
            .defineInRange("structureSectionsPerTick", 8, 1, 256);

    public static final ModConfigSpec SPEC = BUILDER.build();

    public static int gateMaxHp = 3;
    public static int defaultEnemyCount = 5;
    public static int spawnIntervalTicks = 40;
    public static int blockCheckIntervalTicks = 5;
    public static double blockRadius = 0.7;
    public static int hurtInvulnerabilityTicks = 0;
    public static boolean showHpNameTag = true;
    public static boolean debugLogging = false;
    public static int levelCapacity = 256;
    public static double dpInitial = 10.0;
    public static double dpRegenPerTick = 0.05;
    public static double dpCap = 99.0;
    public static double dpRefundRatio = 0.5;
    public static int structureSectionsPerTick = 8;

    private Config() {
    }

    @SubscribeEvent
    static void onLoading(ModConfigEvent.Loading event) {
        apply();
    }

    @SubscribeEvent
    static void onReloading(ModConfigEvent.Reloading event) {
        apply();
    }

    private static void apply() {
        gateMaxHp = GATE_MAX_HP.get();
        defaultEnemyCount = DEFAULT_ENEMY_COUNT.get();
        spawnIntervalTicks = SPAWN_INTERVAL_TICKS.get();
        blockCheckIntervalTicks = BLOCK_CHECK_INTERVAL_TICKS.get();
        blockRadius = BLOCK_RADIUS.get();
        hurtInvulnerabilityTicks = HURT_INVULNERABILITY_TICKS.get();
        showHpNameTag = SHOW_HP_NAME_TAG.get();
        debugLogging = DEBUG_LOGGING.get();
        levelCapacity = LEVEL_CAPACITY.get();
        dpInitial = DP_INITIAL.get();
        dpRegenPerTick = DP_REGEN_PER_TICK.get();
        dpCap = DP_CAP.get();
        dpRefundRatio = DP_REFUND_RATIO.get();
        structureSectionsPerTick = STRUCTURE_SECTIONS_PER_TICK.get();
    }
}
