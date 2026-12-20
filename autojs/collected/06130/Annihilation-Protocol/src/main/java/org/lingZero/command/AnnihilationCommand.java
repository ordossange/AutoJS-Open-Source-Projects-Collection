package org.lingZero.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import javax.annotation.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.Config;
import org.lingZero.battle.BuildBox;
import org.lingZero.battle.Deck;
import org.lingZero.battle.DeployResult;
import org.lingZero.battle.GridSpec;
import org.lingZero.battle.LevelDefinition;
import org.lingZero.battle.LevelJson;
import org.lingZero.battle.LevelRecord;
import org.lingZero.battle.LevelSkillState;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.SkillRegistry;
import org.lingZero.battle.SkillSelectResult;
import org.lingZero.battle.SkillSelectionRules;
import org.lingZero.battle.SkillSelectionView;
import org.lingZero.battle.SkillSpec;
import org.lingZero.battle.PauseCause;
import org.lingZero.battle.Selftest;
import org.lingZero.battle.SlotState;
import org.lingZero.battle.StructureJob;
import org.lingZero.battle.StructureMeta;
import org.lingZero.battle.Wave;
import org.lingZero.battle.WaveEntry;
import org.lingZero.battle.WavePlan;
import org.lingZero.battle.WaveRules;
import org.lingZero.battle.WaveTrigger;
import org.lingZero.battle.WaveTriggerKind;
import org.lingZero.entity.Definitions;
import org.lingZero.entity.OperatorEntity;
import org.lingZero.runtime.BattleSession;
import org.lingZero.runtime.DeployService;
import org.lingZero.runtime.LevelRegistry;
import org.lingZero.runtime.LevelStructures;
import org.lingZero.runtime.SessionManager;
import org.lingZero.runtime.StructureTask;

/**
 * /ap 命令树：关卡配置、开始、重置、生成、部署与自测。
 */
@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID)
public final class AnnihilationCommand {
    /** `/ap region list` / `/ap tile list` 最多列出的坐标数，避免把聊天框刷爆。 */
    private static final int LIST_LIMIT = 16;
    /**
     * 命令层的"已知敌人"判定，注入给 {@link WaveRules#validate}：battle 不认识
     * {@code entity/Definitions}（分层红线 1），这个方向（command -> battle + entity）才是允许的。
     */
    private static final Predicate<String> KNOWN_ENEMY = defId -> Definitions.enemy(defId).isPresent();
    /**
     * 关卡文件名白名单（方案 §2）：字母 / 数字 / 下划线 / 连字符，1~64 位。
     * 分隔符与 {@code ..} 因此天然不可能通过——这是"写出世界目录之外"的唯一防线，
     * 不在别处再判一次 {@code contains("/")}：两处判同一件事必然有一天分叉。
     */
    private static final Pattern LEVEL_FILE_NAME = Pattern.compile("[A-Za-z0-9_-]{1,64}");
    /** 关卡文件的相对世界目录：{@code <世界目录>/annihilation_protocol/levels/}。 */
    private static final String LEVEL_DIRECTORY = "annihilation_protocol";
    private static final String LEVEL_SUBDIRECTORY = "levels";
    /** 目录化布局（当前）：{@code levels/<name>/level.json}。 */
    private static final String LEVEL_JSON_FILE = "level.json";
    /** 目录化布局（当前）：{@code levels/<name>/structure.schem}，结构本体（与 JSON 分开，因为它不能 diff）。 */
    private static final String STRUCTURE_FILE = "structure.schem";
    /** 旧格式（原版结构模板）的文件名：已不再支持，只用于把"文件不在"报成一句准确的话。 */
    private static final String LEGACY_STRUCTURE_FILE = "structure.nbt";
    /** 旧布局（format 1 时代）：{@code levels/<name>.json}，仍可读，不再写出。 */
    private static final String LEVEL_FILE_SUFFIX = ".json";

    private AnnihilationCommand() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(build("ap"));
        dispatcher.register(build("annihilation"));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> build(String name) {
        return Commands.literal(name)
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("status")
                        .executes(AnnihilationCommand::status))
                .then(Commands.literal("start")
                        // 无参形式的语义取决于波次表（见 start(ctx)）：非空 ⇒ 由波次表驱动，
                        // 空 ⇒ 沿用"默认数量 + 默认间隔"的老口径
                        .executes(AnnihilationCommand::start)
                        .then(Commands.argument("count", IntegerArgumentType.integer(1, 500))
                                .executes(ctx -> start(ctx, IntegerArgumentType.getInteger(ctx, "count"), Config.spawnIntervalTicks))
                                .then(Commands.argument("interval", IntegerArgumentType.integer(1, 12000))
                                        .executes(ctx -> start(ctx, IntegerArgumentType.getInteger(ctx, "count"),
                                                IntegerArgumentType.getInteger(ctx, "interval"))))))
                .then(Commands.literal("reset")
                        .executes(AnnihilationCommand::reset))
                .then(Commands.literal("skill")
                        .then(Commands.literal("list")
                                .executes(ctx -> skillList(ctx, null))
                                .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                        .executes(ctx -> skillList(ctx,
                                                IntegerArgumentType.getInteger(ctx, "slot")))))
                        .then(Commands.literal("select")
                                .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                        .then(Commands.argument("skill", StringArgumentType.word())
                                                .suggests((ctx, builder) -> {
                                                    ServerPlayer player = ctx.getSource().getPlayer();
                                                    BattleSession session = SessionManager.get(ctx.getSource().getLevel());
                                                    int slot = IntegerArgumentType.getInteger(ctx, "slot");
                                                    Deck deck = player == null || session == null
                                                            ? null : session.deckOrNull(player.getUUID());
                                                    List<String> allowed = deck == null || slot < 0 || slot >= deck.slotCount()
                                                            ? List.of() : Definitions.skillsFor(deck.defIdAt(slot));
                                                    for (String id : allowed) {
                                                        builder.suggest(id);
                                                    }
                                                    return builder.buildFuture();
                                                })
                                                .executes(ctx -> skillSelect(ctx,
                                                        IntegerArgumentType.getInteger(ctx, "slot"),
                                                        StringArgumentType.getString(ctx, "skill"))))))
                        .then(Commands.literal("clear")
                                .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                        .executes(ctx -> skillSelect(ctx,
                                                IntegerArgumentType.getInteger(ctx, "slot"), "")))))
                .then(Commands.literal("pause")
                        .executes(AnnihilationCommand::pause))
                .then(Commands.literal("resume")
                        .executes(AnnihilationCommand::resume))
                .then(Commands.literal("debug")
                        // 只读诊断：不修任何状态，只把记录不变量与会话侧一致性打出来。
                        .then(Commands.literal("verify")
                                .executes(AnnihilationCommand::debugVerify))
                        .then(Commands.literal("registry")
                                // 只读：把注册表规模、未解析条数、拒绝模式与每条记录打出来。
                                .executes(AnnihilationCommand::debugRegistry))
                        .then(Commands.literal("skill")
                                // 调试专用：技能触发/清除会改状态；不属于玩家正式技能入口。
                                .then(Commands.literal("list")
                                        .executes(AnnihilationCommand::debugSkillList))
                                .then(Commands.literal("cast")
                                        .then(Commands.argument("operator", StringArgumentType.word())
                                                .suggests((ctx, builder) -> {
                                                    for (String id : Definitions.operatorIds()) {
                                                        builder.suggest(id);
                                                    }
                                                    return builder.buildFuture();
                                                })
                                                .then(Commands.argument("skill", StringArgumentType.word())
                                                        .suggests((ctx, builder) -> {
                                                            for (String id : SkillRegistry.ids()) {
                                                                builder.suggest(id);
                                                            }
                                                            return builder.buildFuture();
                                                        })
                                                        .executes(ctx -> debugSkillCast(ctx,
                                                                StringArgumentType.getString(ctx, "operator"),
                                                                StringArgumentType.getString(ctx, "skill"))))))
                                .then(Commands.literal("clear")
                                        .then(Commands.argument("operator", StringArgumentType.word())
                                                .suggests((ctx, builder) -> {
                                                    for (String id : Definitions.operatorIds()) {
                                                        builder.suggest(id);
                                                    }
                                                    return builder.buildFuture();
                                                })
                                                .executes(ctx -> debugSkillClear(ctx,
                                                        StringArgumentType.getString(ctx, "operator")))))
                                .then(Commands.literal("status")
                                        .executes(AnnihilationCommand::debugSkillStatusAll)
                                        .then(Commands.argument("operator", StringArgumentType.word())
                                                .suggests((ctx, builder) -> {
                                                    for (String id : Definitions.operatorIds()) {
                                                        builder.suggest(id);
                                                    }
                                                    return builder.buildFuture();
                                                })
                                                .executes(ctx -> debugSkillStatus(ctx,
                                                        StringArgumentType.getString(ctx, "operator")))))))
                .then(Commands.literal("spawn")
                        .then(Commands.argument("count", IntegerArgumentType.integer(1, 500))
                                .executes(ctx -> spawn(ctx, IntegerArgumentType.getInteger(ctx, "count")))))
                .then(Commands.literal("deploy")
                        // op 测试后门（决策 R2-(c) / E12）：不经卡组、不占槽位，只按干员 id 直接生成。
                        // 用字面量 debug 分支，而不是与 slot 并列的第二个参数分支：整数/字符串两个参数并列时
                        // 派发与补全会互相吞词（"3" 既能当槽位也能当 word），字面量没有歧义。
                        .then(Commands.literal("debug")
                                .then(Commands.argument("operator", StringArgumentType.word())
                                        .suggests((ctx, builder) -> {
                                            for (String id : Definitions.operatorIds()) {
                                                builder.suggest(id);
                                            }
                                            return builder.buildFuture();
                                        })
                                        .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                                .executes(ctx -> deployDebugAt(ctx,
                                                        StringArgumentType.getString(ctx, "operator"),
                                                        BlockPosArgument.getBlockPos(ctx, "pos"))))))
                        .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                .executes(ctx -> deploySlotHere(ctx, IntegerArgumentType.getInteger(ctx, "slot")))
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(ctx -> deploySlotAt(ctx, IntegerArgumentType.getInteger(ctx, "slot"),
                                                BlockPosArgument.getBlockPos(ctx, "pos"))))))
                .then(deckTree())
                .then(waveTree())
                .then(levelTree())
                .then(Commands.literal("config")
                        .then(Commands.literal("setspawn")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(AnnihilationCommand::setSpawn)))
                        .then(Commands.literal("setgate")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(AnnihilationCommand::setGate)))
                        )
                .then(Commands.literal("region")
                        .then(Commands.literal("add")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(AnnihilationCommand::addRegionTile)))
                        .then(Commands.literal("remove")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(AnnihilationCommand::removeRegionTile)))
                        .then(Commands.literal("fill")
                                .then(Commands.argument("from", BlockPosArgument.blockPos())
                                        .then(Commands.argument("to", BlockPosArgument.blockPos())
                                                .executes(AnnihilationCommand::fillRegion))))
                        .then(Commands.literal("clear")
                                .executes(AnnihilationCommand::clearRegion))
                        .then(Commands.literal("list")
                                .executes(AnnihilationCommand::listRegion)))
                .then(Commands.literal("tile")
                        .then(Commands.literal("list")
                                .executes(AnnihilationCommand::listDeployTiles)))
                .then(Commands.literal("path")
                        .then(Commands.literal("add")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .executes(AnnihilationCommand::addPathPoint)))
                        .then(Commands.literal("clear")
                                .executes(AnnihilationCommand::clearPath))
                        .then(Commands.literal("list")
                                .executes(AnnihilationCommand::listPath)))
                .then(Commands.literal("grid")
                        .executes(AnnihilationCommand::grid))
                .then(Commands.literal("selftest")
                        .executes(AnnihilationCommand::selftest));
    }

    /**
     * `/ap deck` 子树：`set` / `clear` 只在关卡 IDLE 时可写（决策 E3/E4），`list` 只读，
     * `select` 只改内存态（决策 E2）。四个子命令都要求执行者是玩家——卡组是 per-player 的。
     */
    private static LiteralArgumentBuilder<CommandSourceStack> deckTree() {
        return Commands.literal("deck")
                .then(Commands.literal("set")
                        .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                .then(Commands.argument("operator", StringArgumentType.word())
                                        .executes(ctx -> deckSet(ctx,
                                                IntegerArgumentType.getInteger(ctx, "slot"),
                                                StringArgumentType.getString(ctx, "operator"))))))
                .then(Commands.literal("clear")
                        .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                .executes(ctx -> deckClear(ctx, IntegerArgumentType.getInteger(ctx, "slot")))))
                .then(Commands.literal("select")
                        .then(Commands.argument("slot", IntegerArgumentType.integer(0))
                                .executes(ctx -> deckSelect(ctx, IntegerArgumentType.getInteger(ctx, "slot")))))
                .then(Commands.literal("list")
                        .executes(AnnihilationCommand::deckList));
    }

    /**
     * `/ap wave` 子树：波次表是**关卡配置**（写在 {@code LevelDefinition.waves}），
     * 所以读写一律要求 IDLE（与 `/ap deck set|clear` 同口径）——作战中改波次等于凭空续怪，
     * 暂停中改则破坏"暂停快照"的一致性；`list` 读的也是 definition，同口径要求 IDLE。
     *
     * <p><b>命令行里一切波次序号都是 1 基</b>（与 {@link WaveRules#validate} 的中文问题文本
     * "波次 N" 一致），只有内部实现转 0 基。这条口径同时写进 `/ap wave` 的帮助文本。
     */
    private static LiteralArgumentBuilder<CommandSourceStack> waveTree() {
        return Commands.literal("wave")
                .executes(AnnihilationCommand::waveHelp)
                .then(Commands.literal("list")
                        .executes(AnnihilationCommand::waveList))
                .then(Commands.literal("add")
                        .then(waveAddBranch("onstart", WaveTriggerKind.ON_LEVEL_START, null))
                        .then(waveAddBranch("delay", WaveTriggerKind.AFTER_DELAY, "ticks"))
                        .then(waveAddBranch("cleared", WaveTriggerKind.ON_WAVE_CLEARED, null))
                        .then(waveAddBranch("gate", WaveTriggerKind.ON_GATE_BELOW, "pct")))
                .then(Commands.literal("entry")
                        .then(Commands.argument("waveIndex", IntegerArgumentType.integer())
                                .then(waveEntryArgs((ctx, defId, count, interval, delay) -> waveEntryAdd(ctx,
                                        IntegerArgumentType.getInteger(ctx, "waveIndex"),
                                        defId, count, interval, delay)))))
                .then(Commands.literal("remove")
                        .then(Commands.argument("waveIndex", IntegerArgumentType.integer())
                                .executes(ctx -> waveRemove(ctx,
                                        IntegerArgumentType.getInteger(ctx, "waveIndex")))))
                .then(Commands.literal("clear")
                        .executes(AnnihilationCommand::waveClear));
    }

    /**
     * 一种触发器的 `add` 分支：可选的前缀整数参数（AFTER_DELAY 的 ticks / ON_GATE_BELOW 的 pct）
     * 后接共用的条目参数链；ON_LEVEL_START / ON_WAVE_CLEARED 不读 param，所以没有前缀参数。
     */
    private static ArgumentBuilder<CommandSourceStack, ?> waveAddBranch(
            String literal, WaveTriggerKind kind, @Nullable String paramName) {
        ArgumentBuilder<CommandSourceStack, ?> entries = waveEntryArgs(
                (ctx, defId, count, interval, delay) -> waveAdd(ctx, kind, paramName, defId, count, interval, delay));
        if (paramName == null) {
            return Commands.literal(literal).then(entries);
        }
        return Commands.literal(literal)
                .then(Commands.argument(paramName, IntegerArgumentType.integer()).then(entries));
    }

    /**
     * 共用的条目参数链 `<defId> <count> [interval] [delay]`。
     *
     * <p>三个数字都用**不设范围**的 {@code IntegerArgumentType.integer()}：数值合法性是
     * {@link WaveRules#validate} 的职责，命令里再写一遍范围会让"有问题就原样回显 validate 文本"
     * 永远走不到（`count=0` 这类问题会被 Brigadier 先挡成一条英文语法错误）。
     */
    private static ArgumentBuilder<CommandSourceStack, ?> waveEntryArgs(WaveEntryAction action) {
        return Commands.argument("defId", StringArgumentType.word())
                .suggests((ctx, builder) -> {
                    for (String id : Definitions.enemyIds()) {
                        builder.suggest(id);
                    }
                    return builder.buildFuture();
                })
                .then(Commands.argument("count", IntegerArgumentType.integer())
                        .executes(ctx -> action.run(ctx, StringArgumentType.getString(ctx, "defId"),
                                IntegerArgumentType.getInteger(ctx, "count"), 0, 0))
                        .then(Commands.argument("interval", IntegerArgumentType.integer())
                                .executes(ctx -> action.run(ctx, StringArgumentType.getString(ctx, "defId"),
                                        IntegerArgumentType.getInteger(ctx, "count"),
                                        IntegerArgumentType.getInteger(ctx, "interval"), 0))
                                .then(Commands.argument("delay", IntegerArgumentType.integer())
                                        .executes(ctx -> action.run(ctx, StringArgumentType.getString(ctx, "defId"),
                                                IntegerArgumentType.getInteger(ctx, "count"),
                                                IntegerArgumentType.getInteger(ctx, "interval"),
                                                IntegerArgumentType.getInteger(ctx, "delay"))))));
    }

    /** 条目参数链的落点：add（新开一波）与 entry（往某波追加）各实现一次；参数有 5 个，JDK 的函数式接口不够用。 */
    @FunctionalInterface
    private interface WaveEntryAction {
        int run(CommandContext<CommandSourceStack> ctx, String defId, int count, int interval, int delay);
    }

    /**
     * `/ap level` 子树：导出 / 导入 / 列出目录 / 结构存取（{@code capture} / {@code place} / {@code info}）。
     *
     * <p>文件位置是 {@code <世界目录>/annihilation_protocol/levels/<name>/level.json}（结构本体是同目录的
     * {@code structure.schem}，Sponge Schematic v2）——世界目录取自
     * {@link net.minecraft.server.MinecraftServer#getWorldPath(LevelResource)}，
     * <b>不是</b>进程工作目录（专用服务器的 CWD 与存档目录无关，用 CWD 会把文件写到别处）。
     * 旧的单文件布局 {@code levels/<name>.json} 仍可读（format 1，没有结构）。
     *
     * <p>除 {@code info} 外都要求 IDLE（与 {@code /ap wave} 同一个闸 {@link #checkConfigEditable}）：
     * {@code import} 会<b>整体替换</b>配置，作战或暂停中替换等于中途换地图；{@code capture} / {@code place}
     * 会改世界或改配置；{@code list} 虽然只读，也与 {@code /ap wave list} 保持同一口径。
     * {@code info} 是纯文件读取，不需要闸。
     */
    private static LiteralArgumentBuilder<CommandSourceStack> levelTree() {
        return Commands.literal("level")
                .executes(AnnihilationCommand::levelHelp)
                .then(Commands.literal("list")
                        .executes(AnnihilationCommand::levelList))
                .then(Commands.literal("export")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelExport(ctx, StringArgumentType.getString(ctx, "name")))))
                .then(Commands.literal("import")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelImport(ctx, StringArgumentType.getString(ctx, "name")))))
                .then(Commands.literal("capture")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .then(Commands.argument("from", BlockPosArgument.blockPos())
                                        .then(Commands.argument("to", BlockPosArgument.blockPos())
                                                .executes(ctx -> levelCapture(ctx,
                                                        StringArgumentType.getString(ctx, "name"),
                                                        BlockPosArgument.getBlockPos(ctx, "from"),
                                                        BlockPosArgument.getBlockPos(ctx, "to")))))))
                .then(Commands.literal("place")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelPlace(ctx, StringArgumentType.getString(ctx, "name")))
                                .then(Commands.argument("origin", BlockPosArgument.blockPos())
                                        .executes(ctx -> levelPlace(ctx, StringArgumentType.getString(ctx, "name"),
                                                BlockPosArgument.getBlockPos(ctx, "origin"))))))
                .then(Commands.literal("info")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelInfo(ctx, StringArgumentType.getString(ctx, "name")))))
                // 填充：清理该盒 → 把 structure.schem 写进去（分帧）。与 clear 同一批闸，
                // 只是**不许**用记录里的 buildBox 去"猜" origin：没显式坐标且记录里没有盒子时直接拒绝。
                .then(Commands.literal("build")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelBuild(ctx, StringArgumentType.getString(ctx, "name")))
                                .then(Commands.argument("origin", BlockPosArgument.blockPos())
                                        .executes(ctx -> levelBuild(ctx, StringArgumentType.getString(ctx, "name"),
                                                BlockPosArgument.getBlockPos(ctx, "origin"))))))
                .then(Commands.literal("buildstatus")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelBuildStatus(ctx, StringArgumentType.getString(ctx, "name")))))
                // 清理：**刻意不走 checkConfigEditable**（那是"仅 IDLE 可编辑"闸）。
                // 清理恰恰要在结束态（VICTORY / DEFEAT，格子处于 CLEANING）下跑 —— 拿 IDLE 闸拦自己
                // 就等于"结束的关卡永远清不干净"。真正的闸是：
                //   ① 已有结构任务在跑 → 拒绝并回显进度（同一时刻只允许一个任务）；
                //   ② RUNNING / PAUSED → 拒绝（战斗中清空世界会把在场实体与本局内容一起抹掉）。
                .then(Commands.literal("clear")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelClear(ctx, StringArgumentType.getString(ctx, "name")))
                                .then(Commands.argument("from", BlockPosArgument.blockPos())
                                        .then(Commands.argument("to", BlockPosArgument.blockPos())
                                                .executes(ctx -> levelClear(ctx, StringArgumentType.getString(ctx, "name"),
                                                        BlockPosArgument.getBlockPos(ctx, "from"),
                                                        BlockPosArgument.getBlockPos(ctx, "to")))))))
                .then(Commands.literal("clearstatus")
                        .then(Commands.argument("name", StringArgumentType.word())
                                .executes(ctx -> levelClearStatus(ctx, StringArgumentType.getString(ctx, "name")))));
    }

    /**
     * 按名字取关卡会话。清理**不受"执行者站在哪个维度"限制** —— 从主世界清一个战斗维度的关卡
     * 是正常用法，所以这里按记录找维度再取会话，而不是用 {@link #activeSession}（它只看执行者脚下）。
     */
    @Nullable
    private static BattleSession sessionByName(CommandSourceStack source, String name) {
        LevelRegistry registry = LevelRegistry.of(source.getServer());
        if (registry.rejected()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
            return null;
        }
        LevelRecord record = registry.byName(name);
        if (record == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.unknown", name));
            return null;
        }
        ServerLevel level = source.getServer().getLevel(record.dimension());
        if (level == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.dimension_unloaded",
                    name, record.dimension().location().toString()));
            return null;
        }
        BattleSession session = SessionManager.ensureSession(level);
        if (session == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
        }
        return session;
    }

    private static int levelClear(CommandContext<CommandSourceStack> ctx, String name) {
        return levelClear(ctx, name, null, null);
    }

    /**
     * `/ap level clear <name> [from to]`：把该关卡的世界盒子清成空气（分帧，回显进度）。
     *
     * <p><b>盒子的来源有两种，语义只有一种</b>：
     * <ul>
     *   <li>不带坐标 → 用记录里已持久化的 {@code buildBox}（填充/清理写方块的唯一依据）；</li>
     *   <li>带 {@code from to} → 先把这段范围**写进 {@code buildBox} 并落盘**，再清它。
     *       这是"记录里没有盒子"时的救场手段（{@code buildBox} 的另外两个写入点是
     *       {@link #levelBuild} 与结束态自动清理）。铁律没变：**先落盘，再动方块**
     *       （{@code BattleSession#beginClear} 里做的）。</li>
     * </ul>
     *
     * <p><b>为什么不复用 {@link #checkConfigEditable}</b>：那是"仅 IDLE 可编辑"闸，而清理恰恰要能在
     * 结束态（VICTORY / DEFEAT，格子处于 CLEANING）下跑 —— 用 IDLE 闸拦自己就是"结束的关卡永远清不干净"。
     * 这里真正的闸只有两条：已有结构任务在跑（拒绝并回显进度）、RUNNING / PAUSED（战斗中清空世界会连带
     * 抹掉在场实体与本局内容）。
     */
    private static int levelClear(CommandContext<CommandSourceStack> ctx, String name,
            @Nullable BlockPos from, @Nullable BlockPos to) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = sessionByName(source, name);
        if (session == null) {
            return 0;
        }
        if (!checkNoStructureTask(source, name, session)) {
            return 0;
        }
        if (session.state() == LevelState.RUNNING || session.state() == LevelState.PAUSED) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.clear.running",
                    name, Component.translatable(stateKey(session.state()))));
            return 0;
        }
        BuildBox box = null;
        if (from != null && to != null) {
            // 闸 0：跨度本身（long 比较）。**必须排在 BuildBox.of 之前** —— 它是"盒子塌成 2×1×2"的唯一入口：
            // ±2^31 的对角会让 int 减法回绕成负、abs 变正，得到一个 2×1×2 的盒子，
            // 下面三道尺寸闸（足迹 / 世界高度 / 体积）全都会放行，然后它被落盘成 buildBox。
            long[] spans = BuildBox.spans(from, to);
            if (!BuildBox.fitsSpan(spans, LevelDefinition.MAX_REGION_SPAN)) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.box_span_too_large",
                        spans[0], spans[1], spans[2], LevelDefinition.MAX_REGION_SPAN));
                return 0;
            }
            // 其余三道闸与 capture 共用同一批纯函数：被拒的请求不留半个记录、不动一个方块
            ServerLevel level = session.level();
            int minBuildHeight = level.getMinBuildHeight();
            int maxBuildHeight = level.getMaxBuildHeight();
            BuildBox candidate = BuildBox.of(from, to);
            int sizeX = candidate.size().getX();
            int sizeY = candidate.size().getY();
            int sizeZ = candidate.size().getZ();
            if (!StructureMeta.fitsFootprint(sizeX, sizeZ, StructureMeta.MAX_FOOTPRINT)
                    || !StructureMeta.fitsHeight(sizeY, minBuildHeight, maxBuildHeight)) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_too_wide",
                        sizeX, sizeY, sizeZ,
                        StructureMeta.MAX_FOOTPRINT, maxBuildHeight - minBuildHeight, StructureMeta.MAX_FOOTPRINT));
                return 0;
            }
            if (!StructureMeta.fitsBuildHeight(candidate.minY(), candidate.maxY(), minBuildHeight, maxBuildHeight)) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_out_of_bounds",
                        candidate.minY(), candidate.maxY(), minBuildHeight, maxBuildHeight - 1));
                return 0;
            }
            long volume = candidate.volume();
            long limit = StructureMeta.maxVolume(minBuildHeight, maxBuildHeight);
            if (volume > limit) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_too_large",
                        volume, limit));
                return 0;
            }
            box = candidate;
        }
        BattleSession.ClearStart outcome = session.beginClear(box);
        switch (outcome) {
            case STARTED -> {
                StructureTask task = session.structureTask();
                source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.clear.started",
                        name, describe(task.job().clearBox()),
                        task.job().totalSections(), task.job().writeCursor().perTick()), true);
                return 1;
            }
            case BUSY -> {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.level.clear.busy",
                        name, describeClearProgress(session.structureTask())));
                return 0;
            }
            default -> {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.level.clear.no_box",
                        name, name));
                return 0;
            }
        }
    }

    /** `/ap level clearstatus <name>`：进度 / 当前是否在清理。纯读取，不建任务、不改世界。 */
    private static int levelClearStatus(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = sessionByName(source, name);
        if (session == null) {
            return 0;
        }
        StructureTask task = session.structureTask();
        if (task != null) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.clear.status",
                    name,
                    Component.translatable("msg.annihilation_protocol.level.clear.stage." + task.step().name()),
                    describeClearProgress(task)), false);
            return 1;
        }
        LevelRecord record = LevelRegistry.of(source.getServer()).byName(name);
        BuildBox box = record == null ? null : record.buildBox();
        if (box == null) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.clear.idle.no_box",
                    name), false);
            return 1;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.clear.idle",
                name, describe(box), Component.translatable(stateKey(session.state()))), false);
        return 1;
    }

    private static int levelBuild(CommandContext<CommandSourceStack> ctx, String name) {
        return levelBuild(ctx, name, null);
    }

    /**
     * `/ap level build <name> [origin]`：**先清后填** —— 把该盒清成空气，再把 {@code <name>/structure.schem}
     * 分帧写进去，最后逐格比对（{@code Temp/关卡填充清理_设计与实施计划.md} §4）。
     *
     * <p>**origin 解析只走 {@link StructureJob#resolveOrigin} 一处**：显式坐标优先，否则用记录里
     * {@code buildBox} 的 origin；两者都没有就拒绝 —— 拿玩家脚下或结构文件去猜，会让整条命令
     * （清盒 / 填盒 / 校验）都跑在一片没人打算过的地上，而回显还是成功。
     *
     * <p><b>布局从同目录的 {@code level.json} 读</b>：结构文件只提供方块，配置（spawn / gate / path /
     * deployRegion）是关卡文件的事。缺 {@code level.json} 就**拒绝**，绝不回退成"只建方块不写配置"——
     * 那正是"build 完配置点停在旧坐标"这类沉默失败的来源。文件里的坐标是**相对它自己原点的偏移**，
     * 命令层不必换锚点：{@link BattleSession#beginFill} 收下 {@code layout()} 后按本次 origin 重建
     * （{@link org.lingZero.battle.LevelLayout#rebasedOn}），整份替换发生在 FILL 逐格校验通过那一刻。
     *
     * <p>顺序与 capture 侧一致：**先判能不能摆，再动记录，最后才动方块**。
     * 结构文件不在 / 内容坏掉 / 超出门禁 / {@code level.json} 不在、解不开、或它的 {@code format} 不是
     * {@link LevelJson#FORMAT_VERSION}（旧格式坐标是绝对坐标，build 会把布局多平移一次）→ 一个方块不写、
     * 一条记录不改（绝不建空盒子）——{@link LevelStructures#load} 把结构那三件事一次做完，失败时什么都没留下。
     *
     * <p>闸与 clear 同口径：已有结构任务在跑 → 拒绝并回显进度；RUNNING / PAUSED → 拒绝
     * （填地形会把在场实体与本局内容一起埋掉）。
     */
    private static int levelBuild(CommandContext<CommandSourceStack> ctx, String name,
            @Nullable BlockPos requestedOrigin) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = sessionByName(source, name);
        if (session == null) {
            return 0;
        }
        if (!checkNoStructureTask(source, name, session)) {
            return 0;
        }
        if (session.state() == LevelState.RUNNING || session.state() == LevelState.PAUSED) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.running",
                    name, Component.translatable(stateKey(session.state()))));
            return 0;
        }
        LevelRecord record = LevelRegistry.of(source.getServer()).byName(name);
        BlockPos origin = StructureJob.resolveOrigin(record == null ? null : record.buildBox(), requestedOrigin);
        if (origin == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.no_origin", name, name));
            return 0;
        }
        // 目录名用记录里规范化的 name：注册表查名是 equalsIgnoreCase（LevelRegistry#byName），
        // 而文件系统在 Linux 上大小写敏感 —— /ap level build ARENA 能找到记录 arena，
        // 却会去读 levels/ARENA/structure.schem 并报"文件不存在"。
        // 回退到入参字面名只为一件事：目录是 capture / export 按作者当初输入的名字建的，
        // 若那个目录真的存在（如 levels/ARENA/），以磁盘上的事实为准。
        String dirName = record == null ? name : record.name();
        Path schemFile = levelStructureFile(source, dirName);
        if (!Files.isRegularFile(schemFile) && !dirName.equals(name)) {
            Path typed = levelStructureFile(source, name);
            if (Files.isRegularFile(typed)) {
                schemFile = typed;
            }
        }
        if (!Files.isRegularFile(schemFile)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.no_file",
                    name, describePath(schemFile), name));
            return 0;
        }
        // 关卡文件与结构文件同目录：**父目录取自上面解析出的 schemFile**，不另算 levelDirectory(name)——
        // 上面有一次"回退到入参字面名的目录"，用父目录才能跟着那次回退走（两处各算一次迟早分叉）
        Path jsonFile = schemFile.getParent().resolve(LEVEL_JSON_FILE);
        if (!Files.isRegularFile(jsonFile)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.no_config",
                    name, describePath(jsonFile), name));
            return 0;
        }
        String json;
        try {
            json = Files.readString(jsonFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                    describePath(jsonFile), describeError(e)));
            return 0;
        }
        LevelJson.DecodeResult decoded = LevelJson.decode(json, KNOWN_ENEMY);
        if (!decoded.ok()) {
            // 与 /ap level import 同一套回显：先带条数，再把每条问题逐行列出（一次改完，不用改一条重跑一次）
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.config_rejected",
                    describePath(jsonFile), decoded.issues().size()));
            for (String issue : decoded.issues()) {
                source.sendFailure(Component.literal(issue));
            }
            return 0;
        }
        // **只接受当前格式**：format 1 / 2 的坐标是绝对坐标（没有原点锚点），layout() 的"偏移"就等于旧世界坐标，
        // beginFill 再按本次 origin 换算一次 → 整份布局被多平移一次，而且错得静默（回显照样是成功）。
        // 现存关卡文件基本都是 format 2，所以这不是理论问题。升级路径是重新 capture（在旧位置重写文件并记下原点）。
        // 拒绝点排在 load 之前：零副作用（一个方块不写、一条记录不改）。
        if (decoded.format() != LevelJson.FORMAT_VERSION) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.legacy_config",
                    describePath(jsonFile), decoded.format(), name));
            return 0;
        }
        LevelStructures.Loaded loaded;
        try {
            loaded = LevelStructures.load(session.level(), schemFile, origin);
        } catch (LevelStructures.Failure e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.failed",
                    name, e.getMessage()));
            return 0;
        }
        // 布局（偏移形态）连同 origin 一起交给会话：换锚点与"成功才写"都由 beginFill / tickStructureTask 负责
        BattleSession.BuildStart start = session.beginFill(loaded, origin, decoded.definition().layout());
        if (start == BattleSession.BuildStart.DISJOINT) {
            // 不相接 = 拒绝，**记录一格没改、世界一格没动**：没有任何路径会去构造并集任务。
            // 回显三件事：两个范围（旧 / 新）、为什么不并、该怎么做（先 clear）。
            BuildBox recorded = record == null ? null : record.buildBox();
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.disjoint",
                    name, recorded == null ? "-" : describe(recorded),
                    describe(loaded.boxAt(origin)), name));
            return 0;
        }
        if (start != BattleSession.BuildStart.STARTED) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.build.busy",
                    name, describeClearProgress(session.structureTask())));
            return 0;
        }
        StructureTask task = session.structureTask();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.build.started",
                name, describe(task.job().fillBox()), loaded.source().width(), loaded.source().height(),
                loaded.source().length(), loaded.source().writeCount(), task.job().totalSections(),
                task.job().writeCursor().perTick()), true);
        return 1;
    }

    /** `/ap level buildstatus <name>`：模式 / 阶段 / 进度。纯读取，不建任务、不改世界。 */
    private static int levelBuildStatus(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = sessionByName(source, name);
        if (session == null) {
            return 0;
        }
        StructureTask task = session.structureTask();
        if (task != null) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.build.status",
                    name, describeMode(task),
                    Component.translatable("msg.annihilation_protocol.level.clear.stage." + task.step().name()),
                    describeProgress(task)), false);
            return 1;
        }
        LevelRecord record = LevelRegistry.of(source.getServer()).byName(name);
        BuildBox box = record == null ? null : record.buildBox();
        if (box == null) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.build.idle.no_box",
                    name), false);
            return 1;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.build.idle",
                name, describe(box), Component.translatable(stateKey(session.state()))), false);
        return 1;
    }

    /** 任务模式文案（清理 / 填充）。 */
    private static Component describeMode(StructureTask task) {
        return task.job().mode() == StructureJob.Mode.FILL
                ? Component.translatable("msg.annihilation_protocol.level.build.mode.fill")
                : Component.translatable("msg.annihilation_protocol.level.build.mode.clear");
    }

    /** 进度口径按模式分：清理只有一段进度，填充是"清理 → 填充"两段（写了几格 / 跳过几格）。 */
    private static Component describeProgress(StructureTask task) {
        StructureJob job = task.job();
        if (job.mode() != StructureJob.Mode.FILL) {
            return describeClearProgress(task);
        }
        return Component.translatable("msg.annihilation_protocol.level.build.progress",
                job.percent(), job.processedSections(), job.totalSections(),
                job.fillPercent(), job.filledBlocks(), job.skippedAirBlocks());
    }

    /** 清理进度文案（分帧任务的唯一进度口径：已处理段 / 总段 + 百分比）。 */
    private static Component describeClearProgress(@Nullable StructureTask task) {
        if (task == null) {
            return Component.translatable("msg.annihilation_protocol.level.clear.idle.no_task");
        }
        return Component.translatable("msg.annihilation_protocol.level.clear.progress",
                task.job().percent(), task.job().processedSections(), task.job().totalSections());
    }

    /** 盒子的可读形式：{@code x y z .. x y z (dx×dy×dz)}。 */
    private static String describe(BuildBox box) {
        return box.minX() + " " + box.minY() + " " + box.minZ() + " .. "
                + box.maxX() + " " + box.maxY() + " " + box.maxZ()
                + " (" + box.size().getX() + "×" + box.size().getY() + "×" + box.size().getZ() + ")";
    }

    private static int status(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        LevelDefinition definition = session.definition();
        int deployTiles = DeployService.deployTiles(source.getLevel(), definition).size();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.status",
                Component.translatable(stateKey(session.state())),
                session.gateHp(), session.gateMaxHp(), session.remaining(), session.alive(), session.operatorCount()), false);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.status.setup",
                describe(definition.spawnPos()), describe(definition.gatePos()),
                definition.missingSetup().isEmpty()
                        ? Component.translatable("msg.annihilation_protocol.setup.ok").getString()
                        : describeMissing(definition.missingSetup()),
                definition.path().size(), definition.regionTileCount(), deployTiles), false);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.status.block_radius",
                Config.blockRadius), false);
        source.sendSuccess(() -> {
            ServerPlayer player = source.getPlayer();
            if (player == null) {
                // 卡组与选中槽位都是 per-player 的：控制台没有身份可查，只能给占位符
                return Component.translatable("msg.annihilation_protocol.status.deck",
                        "-", describeDefId(""), session.maxConcurrentOperators());
            }
            int selected = session.selectedSlotOf(player.getUUID());
            Deck deck = session.deckOrNull(player.getUUID());
            String defId = deck == null ? "" : deck.defIdAt(selected);
            return Component.translatable("msg.annihilation_protocol.status.deck",
                    selected, describeDefId(defId), session.maxConcurrentOperators());
        }, false);
        if (session.state().isActive()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.status.participants",
                    session.participants().size(), presentParticipants(source.getLevel(), session),
                    Component.translatable("msg.annihilation_protocol.pause_cause." + session.pauseCause().name())), false);
        }
        return 1;
    }

    /** 已登记的参与者里，当前位于关卡维度的数量。 */
    private static int presentParticipants(ServerLevel level, BattleSession session) {
        int present = 0;
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            if (player.level() == level && session.participants().contains(player.getUUID())) {
                present++;
            }
        }
        return present;
    }

    /**
     * {@code /ap debug registry}：只读列出注册表规模与每条记录；不触发会话建立、不改数据。
     *
     * <p>`rejected` 是布局不一致导致的只读拒绝模式；`unparsed` 是本版本读不懂但原文仍保留的记录。
     */
    private static int debugRegistry(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        LevelRegistry registry = LevelRegistry.of(source.getServer());
        String modeKey = registry.rejected()
                ? "msg.annihilation_protocol.debug.registry.mode.rejected"
                : "msg.annihilation_protocol.debug.registry.mode.normal";
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.registry.summary",
                registry.all().size(), registry.unparsedCount(), registry.usedCells(),
                Component.translatable(modeKey)), false);
        for (LevelRecord record : registry.all()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.registry.entry",
                    record.name(), record.dimension().location().toString(),
                    Component.translatable(stateKey(record.state())), record.id().toString()), false);
        }
        for (String unparsed : registry.unparsedSummaries()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.registry.unparsed",
                    unparsed), false);
        }
        return 1;
    }

    /** /ap debug skill list：只读列出注册技能。 */
    private static int debugSkillList(CommandContext<CommandSourceStack> ctx) {
        for (SkillSpec spec : SkillRegistry.skills()) {
            ctx.getSource().sendSuccess(() -> Component.translatable(
                    "msg.annihilation_protocol.debug.skill.entry",
                    spec.id(), spec.durationTicks(), spec.cooldownTicks()), false);
        }
        return 1;
    }

    /** /ap debug skill cast <operatorDefId> <skillId>：对该 defId 的已加载干员批量施放。 */
    private static int debugSkillCast(CommandContext<CommandSourceStack> ctx, String operatorDefId, String skillId) {
        CommandSourceStack source = ctx.getSource();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.write_warning"), false);
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        SkillSpec spec = SkillRegistry.skill(skillId).orElse(null);
        if (spec == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.debug.skill.unknown", skillId));
            return 0;
        }
        if (session.state() != LevelState.RUNNING) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_running"));
            return 0;
        }
        int accepted = 0;
        int rejected = 0;
        for (OperatorEntity operator : session.loadedOperators()) {
            if (!operator.getDefId().equals(operatorDefId)) {
                continue;
            }
            if (session.castSkill(operator, spec)) {
                accepted++;
            } else {
                rejected++;
            }
        }
        if (accepted + rejected == 0) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.debug.skill.no_operator", operatorDefId));
            return 0;
        }
        int acceptedFinal = accepted;
        int rejectedFinal = rejected;
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.cast",
                skillId, acceptedFinal, rejectedFinal), true);
        return accepted > 0 ? 1 : 0;
    }

    /** /ap debug skill clear <operatorDefId>：清除该 defId 已加载干员的技能状态。 */
    private static int debugSkillClear(CommandContext<CommandSourceStack> ctx, String operatorDefId) {
        CommandSourceStack source = ctx.getSource();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.write_warning"), false);
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        int cleared = 0;
        for (OperatorEntity operator : session.loadedOperators()) {
            if (operator.getDefId().equals(operatorDefId) && session.clearSkill(operator)) {
                cleared++;
            }
        }
        int clearedFinal = cleared;
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.cleared",
                operatorDefId, clearedFinal), true);
        return cleared > 0 ? 1 : 0;
    }

    /** /ap debug skill status：只读 LevelRecord 里所有持久技能状态（不触发会话建立）。 */
    private static int debugSkillStatusAll(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = SessionManager.get(source.getLevel());
        List<LevelSkillState> states;
        int levelTicks;
        if (session != null) {
            states = session.skillStates();
            levelTicks = session.levelTicks();
        } else {
            LevelRecord record = LevelRegistry.of(source.getServer()).byDimension(source.getLevel().dimension());
            if (record == null) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.no_session"));
                return 0;
            }
            states = record.skillStates();
            levelTicks = record.levelTicks();
        }
        if (states.isEmpty()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.none"), false);
            return 1;
        }
        final int ticks = levelTicks;
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.status_header",
                states.size()), false);
        for (LevelSkillState state : states) {
            long active = Math.max(0L, state.activeUntilTick() - ticks);
            long cooldown = Math.max(0L, state.cooldownUntilTick() - ticks);
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.status_entry",
                    state.entityId().toString(), state.skillId(), active, cooldown), false);
        }
        return 1;
    }

    /** /ap debug skill status <operatorDefId>：查已加载干员的技能状态。 */
    private static int debugSkillStatus(CommandContext<CommandSourceStack> ctx, String operatorDefId) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = SessionManager.get(source.getLevel());
        if (session == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.no_session"));
            return 0;
        }
        int found = 0;
        for (OperatorEntity operator : session.loadedOperators()) {
            if (!operator.getDefId().equals(operatorDefId)) {
                continue;
            }
            found++;
            LevelSkillState state = session.skillState(operator.getUUID());
            if (state == null) {
                source.sendSuccess(() -> Component.translatable(
                        "msg.annihilation_protocol.debug.skill.status_empty", operator.getUUID().toString()), false);
                continue;
            }
            long active = Math.max(0L, state.activeUntilTick() - session.levelTicks());
            long cooldown = Math.max(0L, state.cooldownUntilTick() - session.levelTicks());
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.skill.status_entry",
                    state.entityId().toString(), state.skillId(), active, cooldown), false);
        }
        if (found == 0) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.debug.skill.no_operator", operatorDefId));
            return 0;
        }
        return 1;
    }

    /**
     * {@code /ap debug verify}：只读不变量诊断。

     *
     * <p>问题详情来自 {@code battle.LevelInvariants}（中文字面量，与 {@code battle} 的校验文本同一豁免：
     * 读者是开发者 / op，不是玩家），外面套一层可翻译的 "· %s"；摘要行仍走 lang。
     * 命令发现问题时返回 0，便于脚本判定。
     */
    private static int debugVerify(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        LevelRegistry registry = LevelRegistry.of(source.getServer());
        int unparsed = registry.unparsedCount();
        if (unparsed > 0) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.debug.verify.unparsed", unparsed));
        }
        List<String> issues = new ArrayList<>(session.invariantIssues());
        // 注册表里其他维度的记录也要查；当前会话自己的记录已由 session 查过，排除避免重复。
        issues.addAll(registry.invariantIssues(session.levelId()));
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.verify.summary",
                Component.translatable(stateKey(session.state())),
                session.remaining(), session.pending(), session.alive(),
                session.runGeneration(), session.trackedEnemyCount(), session.operatorCount()), false);
        if (issues.isEmpty() && unparsed == 0) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.verify.ok"), false);
            return 1;
        }
        if (!issues.isEmpty()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.debug.verify.failed", issues.size()));
            for (String issue : issues) {
                source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.debug.verify.issue", issue), false);
            }
        }
        return 0;
    }

    private static int pause(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (session.state() == LevelState.PAUSED) {
            if (session.escalatePauseToManual()) {
                source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.paused.manual"), true);
                return 1;
            }
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.already_paused"));
            return 0;
        }
        if (!session.pause(PauseCause.MANUAL)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_running"));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.paused.manual"), true);
        return 1;
    }

    private static int resume(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (session.state() != LevelState.PAUSED) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_paused"));
            return 0;
        }
        // 自动暂停必须等参与者全部回到关卡维度；手动暂停是 op 的显式决定，直接放行
        if (session.pauseCause() == PauseCause.AUTO
                && !SessionManager.allParticipantsPresent(source.getLevel(), session)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.participants_missing"));
            return 0;
        }
        session.resumeManually();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.resumed"), true);
        return 1;
    }

    /**
     * {@code /ap start}（无参）：<b>波次表非空时走波次驱动</b>（数量与间隔由波次表决定），
     * 空表时退回"默认数量 + 默认间隔"的老口径——后者是现有实测脚本依赖的行为，一个字都没改。
     *
     * <p>开打前多一道闸（{@link WaveRules#canAnyWaveStart}）：表里一条都开不了局时拒绝开局。
     * 理由见 {@code /ap wave remove|clear} 不做 validate —— 写入路径的校验能被绕过去，
     * 只在那边设闸的话，删掉开局波再 start 就是一个"开战即空场、只能 reset"的死局。
     */
    private static int start(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        int waveCount = session.definition().waves().waves().size();
        if (waveCount == 0) {
            // 波次表为空 ⇒ 与波次系统之前完全一致（这道闸只管波次表非空的情形，别把未配波次的关卡挡在门外）
            return start(ctx, Config.defaultEnemyCount, Config.spawnIntervalTicks);
        }
        if (!checkStartable(source, session)) {
            return 0;
        }
        if (!checkSkillSelections(source, session)) {
            return 0;
        }
        if (!WaveRules.canAnyWaveStart(session.definition().waves())) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.wave_cannot_start"));
            return 0;
        }
        if (!session.startByWaves()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.cleanup_pending"));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.started.waves", waveCount), true);
        return 1;
    }

    /**
     * {@code /ap start <count> [interval]}：**显式数量**的老路径，只在波次表为空时成立。
     *
     * <p>波次表非空时这两个参数是自相矛盾的：预置进去的那批敌人会被算进 {@code remaining}、
     * 波次触发时又各自追加一遍，"这局到底该有多少敌人"就没有答案了。所以直接拒绝并给出可执行的
     * 提示，而不是两种语义悄悄叠加。
     */
    private static int start(CommandContext<CommandSourceStack> ctx, int count, int interval) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        // 状态/配置完整性先判（暂停、已在进行、红门蓝门缺失），与无参形式的顺序一致
        if (!checkStartable(source, session)) {
            return 0;
        }
        if (!checkSkillSelections(source, session)) {
            return 0;
        }
        int waveCount = session.definition().waves().waves().size();
        if (waveCount > 0) {
            // 波次表非空时，**先报更根本的问题**：这张表就算不带数量也开不了局。
            // 闸与无参形式、与 validate 共用同一个判定（WaveRules.canAnyWaveStart），不另写一套。
            if (!WaveRules.canAnyWaveStart(session.definition().waves())) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.wave_cannot_start"));
                return 0;
            }
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.start_waves_count_conflict", waveCount));
            return 0;
        }
        if (!session.start(count, interval)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.cleanup_pending"));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.started", count, interval), true);
        return 1;
    }

    /** 开局前的三条拒绝条件（暂停 / 已在进行 / 未配置），两种 start 形式共用同一份判定与文案。 */
    private static boolean checkStartable(CommandSourceStack source, BattleSession session) {
        if (session.state() == LevelState.PAUSED) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.paused"));
            return false;
        }
        if (!session.state().canStart()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.already_running"));
            return false;
        }
        // 清理没做完就开局 = 新一局继承上一关的残骸；而且格子会因 CLEANING 拒绝迁移而与记录分叉。
        // 判完状态再判这条：状态本身正常、只是"这一格还没清干净"，报错要能区分。
        if (session.isBlockedByCleanup()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.cleanup_pending"));
            return false;
        }
        List<String> missing = session.definition().missingSetup();
        if (!missing.isEmpty()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_configured", String.join(", ", missing)));
            return false;
        }
        return true;
    }

    private static int reset(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!session.reset()) {
            // 结束态的关卡必须先清理完才能回 IDLE：清理器已上线，CLEANING 不再能被"重置"跨过去
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.reset_cleanup_pending"));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.reset"), true);
        return 1;
    }

    private static int spawn(CommandContext<CommandSourceStack> ctx, int count) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (session.state() != LevelState.RUNNING) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_running"));
            return 0;
        }
        if (!session.definition().isConfigured()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.not_configured",
                    String.join(", ", session.definition().missingSetup())));
            return 0;
        }
        session.queueSpawn(count);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.spawned", count), true);
        return 1;
    }

    private static int deploySlotHere(CommandContext<CommandSourceStack> ctx, int slot) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = source.getPlayer();
        BlockPos pos = player != null ? BlockPos.containing(player.position()) : BlockPos.containing(source.getPosition());
        return deploySlotAt(ctx, slot, pos);
    }

    private static int deploySlotAt(CommandContext<CommandSourceStack> ctx, int slot, BlockPos pos) {
        CommandSourceStack source = ctx.getSource();
        if (LevelRegistry.of(source.getServer()).rejected()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
            return 0;
        }
        DeployResult result = DeployService.deploy(source.getPlayer(), source.getLevel(), pos, slot);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deploy." + result.name()), false);
        return result == DeployResult.SUCCESS ? 1 : 0;
    }

    /** 后门入口：没有玩家也要能部署，所以走 {@link DeployService#deployByOperatorId}。 */
    private static int deployDebugAt(CommandContext<CommandSourceStack> ctx, String operatorId, BlockPos pos) {
        CommandSourceStack source = ctx.getSource();
        if (LevelRegistry.of(source.getServer()).rejected()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
            return 0;
        }
        DeployResult result = DeployService.deployByOperatorId(source.getLevel(), pos, operatorId);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deploy." + result.name()), false);
        return result == DeployResult.SUCCESS ? 1 : 0;
    }

    /** /ap skill list [slot]：只读查看本玩家槽位的技能候选与当前选择。 */
    private static int skillList(CommandContext<CommandSourceStack> ctx, @Nullable Integer onlySlot) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        SkillSelectionView view = session.selectionView(player.getUUID());
        if (view.slots().isEmpty()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.skill.no_deck"));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.skill.list",
                player.getName(),
                Component.translatable(view.editable()
                        ? "msg.annihilation_protocol.skill.editable"
                        : "msg.annihilation_protocol.skill.locked")), false);
        int shown = 0;
        for (SkillSelectionView.Slot slot : view.slots()) {
            if (onlySlot != null && slot.slot() != onlySlot) {
                continue;
            }
            if (slot.defId().isEmpty()) {
                continue;
            }
            shown++;
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.skill.entry",
                    slot.slot(), describeDefId(slot.defId()),
                    slot.selectedSkill().isEmpty()
                            ? Component.translatable("msg.annihilation_protocol.skill.none").getString()
                            : slot.selectedSkill(),
                    String.join(", ", slot.allowedSkills())), false);
        }
        if (shown == 0) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.skill.empty_slot"));
            return 0;
        }
        return 1;
    }

    /** /ap skill select <slot> <skillId>：per-player 选择，仅 IDLE 可写。 */
    private static int skillSelect(CommandContext<CommandSourceStack> ctx, int slot, String skillId) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        SkillSelectResult result = session.selectSkill(player, slot, skillId);
        if (result != SkillSelectResult.SUCCESS) {
            source.sendFailure(Component.translatable(
                    "msg.annihilation_protocol.skill.error." + result.name()));
            return 0;
        }
        session.sendDeckStateTo(player);
        if (skillId == null || skillId.isBlank()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.skill.cleared", slot), true);
        } else {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.skill.selected", slot, skillId), true);
        }
        return 1;
    }

    /**
     * start 前检查所有参与者的技能选择；返回 false 时已逐条回显，调用方不得再改状态。
     */
    private static boolean checkSkillSelections(CommandSourceStack source, BattleSession session) {
        List<SkillSelectionRules.Issue> issues = session.skillSelectionIssues();
        if (issues.isEmpty()) {
            return true;
        }
        for (SkillSelectionRules.Issue issue : issues) {
            ServerPlayer player = source.getServer().getPlayerList().getPlayer(issue.playerId());
            String playerName = player == null ? issue.playerId().toString() : player.getGameProfile().getName();
            if (issue.kind() == SkillSelectionRules.IssueKind.MISSING) {
                source.sendFailure(Component.translatable(
                        "msg.annihilation_protocol.skill.start_missing", playerName, issue.slot(), issue.defId()));
            } else {
                source.sendFailure(Component.translatable(
                        "msg.annihilation_protocol.skill.start_not_allowed",
                        playerName, issue.slot(), issue.defId(), issue.selectedSkillId()));
            }
        }
        return false;
    }

    /** `/ap deck set`：写入槽位。仅 IDLE 可编辑（决策 E4），RUNNING / PAUSED 一律拒绝。 */
    private static int deckSet(CommandContext<CommandSourceStack> ctx, int slot, String operatorId) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkDeckEditable(source, session) || !checkSlotInRange(source, session, slot)) {
            return 0;
        }
        if (Definitions.operator(operatorId).isEmpty()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.unknown_operator", operatorId));
            return 0;
        }
        session.deckFor(player.getUUID()).setDefId(slot, operatorId);
        session.markDirty();
        // 结构性变化（整组内容变了）：整卡组镜像立刻推，否则 UI 上的 12 张卡是旧的
        session.sendDeckStateTo(player);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deck.set", slot, operatorId), true);
        return 1;
    }

    /** `/ap deck clear`：清空该槽位的干员 id。槽位状态原样保留，空槽优先由部署校验兜住。 */
    private static int deckClear(CommandContext<CommandSourceStack> ctx, int slot) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkDeckEditable(source, session) || !checkSlotInRange(source, session, slot)) {
            return 0;
        }
        session.deckFor(player.getUUID()).setDefId(slot, "");
        session.markDirty();
        // 清空同样是内容变化：镜像里那一格的 id 必须立刻变空串
        session.sendDeckStateTo(player);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deck.cleared", slot), true);
        return 1;
    }

    /** `/ap deck select`：设置当前选中槽位。内存态（决策 E2），不落盘，**不标脏**。 */
    private static int deckSelect(CommandContext<CommandSourceStack> ctx, int slot) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkSlotInRange(source, session, slot)) {
            return 0;
        }
        session.setSelectedSlot(player.getUUID(), slot);
        Deck deck = session.deckOrNull(player.getUUID());
        String defId = deck == null ? "" : deck.defIdAt(slot);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deck.selected",
                slot, describeDefId(defId)), true);
        return 1;
    }

    /** `/ap deck list`：逐槽列出槽号 + 干员 id（空槽给占位）+ 槽位状态。 */
    private static int deckList(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = deckPlayer(source);
        if (player == null) {
            return 0;
        }
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        // 只读命令：没建过卡组就按空卡组展示，不能顺手建一份再落盘
        Deck existing = session.deckOrNull(player.getUUID());
        Deck deck = existing != null ? existing : new Deck(session.deckSlots());
        int selected = session.selectedSlotOf(player.getUUID());
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.deck.list",
                player.getName(), deck.slotCount(), selected), false);
        for (int slot = 0; slot < deck.slotCount(); slot++) {
            Component line = Component.translatable("msg.annihilation_protocol.deck.slot",
                    slot, describeDefId(deck.defIdAt(slot)), describeSlotState(deck.slotState(slot)));
            source.sendSuccess(() -> line, false);
        }
        return 1;
    }

    /** 卡组/槽位命令都必须由玩家执行：没有玩家就没有卡组可查（per-player）。 */
    @Nullable
    private static ServerPlayer deckPlayer(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.player_only"));
        }
        return player;
    }

    /** 卡组只在 IDLE 可编辑（决策 E3/E4）：RUNNING / PAUSED 一律拒绝并给明确失败文案。 */
    private static boolean checkDeckEditable(CommandSourceStack source, BattleSession session) {
        if (session.state().canEditDeck()) {
            return true;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.error.deck_locked",
                Component.translatable(stateKey(session.state()))));
        return false;
    }

    /** 槽位号越界要明确报错（不许静默当成空槽）：有效范围 0 ~ 槽位数-1。 */
    private static boolean checkSlotInRange(CommandSourceStack source, BattleSession session, int slot) {
        int count = session.deckSlots();
        if (slot >= 0 && slot < count) {
            return true;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.error.slot_out_of_range",
                slot, count - 1, count));
        return false;
    }

    /** 空槽的占位文案；干员 id 是标识符，按原样展示（不进 lang）。 */
    private static Component describeDefId(String defId) {
        return defId.isEmpty()
                ? Component.translatable("msg.annihilation_protocol.deck.empty_slot")
                : Component.literal(defId);
    }

    /** 槽位状态文案（与 LevelState / DeployResult 同口径：枚举名走 lang 翻译）。 */
    private static Component describeSlotState(SlotState state) {
        return switch (state.kind()) {
            case READY -> Component.translatable("msg.annihilation_protocol.slot.READY");
            case ON_FIELD -> Component.translatable("msg.annihilation_protocol.slot.ON_FIELD");
            case COOLDOWN -> Component.translatable("msg.annihilation_protocol.slot.COOLDOWN",
                    state.remainingTicks());
        };
    }

    /** `/ap wave`：帮助文本。**序号 1 基**这条口径写死在这里（文本内容在 lang）。 */
    private static int waveHelp(CommandContext<CommandSourceStack> ctx) {
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.help"), false);
        return 1;
    }

    /**
     * `/ap wave list`：每波一行（序号 / 触发器 / 条目摘要），触发过的标 `[已触发]`；
     * 最后把 {@link WaveRules#validate} 的问题逐条列出（与 add / entry 的拒绝理由同源）。
     */
    private static int waveList(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        List<Wave> waves = session.definition().waves().waves();
        List<Integer> fired = session.firedWaves();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.list", waves.size()), false);
        for (int i = 0; i < waves.size(); i++) {
            Wave wave = waves.get(i);
            // 展示一律 1 基；fired 里存的是 0 基下标（LevelRecord 的口径）
            int line = i + 1;
            Component text = Component.translatable("msg.annihilation_protocol.wave.line",
                    line, describeTrigger(wave.trigger()), describeWaveEntries(wave.entries()));
            Component described = fired.contains(i)
                    ? text.copy().append(Component.translatable("msg.annihilation_protocol.wave.fired"))
                    : text;
            source.sendSuccess(() -> described, false);
        }
        for (String problem : WaveRules.validate(session.definition().waves(), KNOWN_ENEMY)) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.problem", problem), false);
        }
        return 1;
    }

    /**
     * `/ap wave add ...`：**先构造新的临时 WavePlan 再校验**，有问题整笔拒绝、一条都不写。
     *
     * @param paramName 触发器参数的命令行参数名（AFTER_DELAY 的 ticks / ON_GATE_BELOW 的 pct）；
     *                  null 表示这一类不读 param，恒 0
     */
    private static int waveAdd(CommandContext<CommandSourceStack> ctx, WaveTriggerKind kind,
            @Nullable String paramName, String defId, int count, int interval, int delay) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        int param = paramName == null ? 0 : IntegerArgumentType.getInteger(ctx, paramName);
        Wave wave = new Wave(new WaveTrigger(kind, param), List.of(new WaveEntry(defId, count, interval, delay)));
        List<Wave> next = new ArrayList<>(session.definition().waves().waves());
        next.add(wave);
        if (!applyWavePlan(source, session, new WavePlan(next))) {
            return 0;
        }
        // 新波次就是最后一行：0 基下标 next.size()-1，展示行号 next.size()
        int line = next.size();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.added",
                line, describeTrigger(wave.trigger())), true);
        return 1;
    }

    /** `/ap wave entry`：往已有的一波追一条条目（同样先校验临时表，序号 1 基）。 */
    private static int waveEntryAdd(CommandContext<CommandSourceStack> ctx, int waveIndex, String defId,
            int count, int interval, int delay) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        List<Wave> waves = session.definition().waves().waves();
        int index = checkWaveIndex(source, waveIndex, waves.size());
        if (index < 0) {
            return 0;
        }
        Wave target = waves.get(index);
        List<WaveEntry> entries = new ArrayList<>(target.entries());
        entries.add(new WaveEntry(defId, count, interval, delay));
        List<Wave> next = new ArrayList<>(waves);
        next.set(index, new Wave(target.trigger(), entries));
        if (!applyWavePlan(source, session, new WavePlan(next))) {
            return 0;
        }
        int total = entries.size();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.entry_added",
                waveIndex, defId, total), true);
        return 1;
    }

    /** `/ap wave remove <waveIndex>`：删除一波（序号 1 基）。 */
    private static int waveRemove(CommandContext<CommandSourceStack> ctx, int waveIndex) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        List<Wave> waves = session.definition().waves().waves();
        int index = checkWaveIndex(source, waveIndex, waves.size());
        if (index < 0) {
            return 0;
        }
        List<Wave> next = new ArrayList<>(waves);
        next.remove(index);
        // 删除与清空**不做 validate**：删空这张表、或删掉一条有问题的波，都是作者的显式决定；
        // 在这里再挡一次只会让人删不掉坏配置（"新增内容要过校验"只针对 add / entry）。
        writeWavePlan(session, new WavePlan(next));
        int remainingWaves = next.size();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.removed",
                waveIndex, remainingWaves), true);
        return 1;
    }

    /** `/ap wave clear`：清空波次表（空表是合法中间态，同样不做 validate）。 */
    private static int waveClear(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        writeWavePlan(session, new WavePlan(List.of()));
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.wave.cleared"), true);
        return 1;
    }

    /**
     * 校验后写入：问题列表**原样回显**并整笔拒绝（绝不"先写进 definition 再报错"）。
     *
     * <p>措辞不在命令层重写：{@link WaveRules#validate} 是唯一真值，命令重编一遍会让
     * "配错了也不报"重新长出来。问题文本因此按原样（中文、面向作者）逐条送出。
     *
     * @return 是否写入
     */
    private static boolean applyWavePlan(CommandSourceStack source, BattleSession session, WavePlan candidate) {
        List<String> problems = WaveRules.validate(candidate, KNOWN_ENEMY);
        if (!problems.isEmpty()) {
            for (String problem : problems) {
                source.sendFailure(Component.literal(problem));
            }
            return false;
        }
        writeWavePlan(session, candidate);
        return true;
    }

    private static void writeWavePlan(BattleSession session, WavePlan plan) {
        session.definition().setWaves(plan);
        // 行号可能整体变了（删/加/重排）：旧的已触发下标立刻失去意义——接着用会让"新的一波"被当成
        // "已经刷过"。清空是幂等的、纯防御性的；宁可多刷一波，也不能让表里某一波永远不刷。
        session.clearFiredWaves();
        session.markDirty();
    }

    /**
     * 关卡配置（波次表 / 关卡文件）与 `/ap deck set|clear` 同口径：仅 IDLE 可读可写，
     * 其余状态给明确失败文案。两个子树共用这一份判定，避免"波次说是锁着、文件说能改"这种分叉。
     */
    private static boolean checkConfigEditable(CommandSourceStack source, BattleSession session) {
        if (session.state() == LevelState.IDLE) {
            return true;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.error.config_locked",
                Component.translatable(stateKey(session.state()))));
        return false;
    }

    /**
     * 已有结构任务在跑就拒绝：{@code clear} / {@code build} / {@code capture} / {@code place} 共用这一句文案。
     *
     * <p><b>为什么 capture / place 也必须拦</b>：结构任务分帧跑很久，这期间关卡状态仍然是 IDLE，
     * {@link #checkConfigEditable} 会放行，于是：
     * <ul>
     *   <li>{@code capture} 读到的是**半清空的世界**，还会覆盖写 {@code structure.schem}
     *       —— 那是唯一一份结构文件，写坏了不可逆；</li>
     *   <li>{@code place} 往正在清理的盒子里写方块，任务最后的逐格校验必然失败，格子钉死在 CLEANING。</li>
     * </ul>
     * 两件事都不会当场报错，只会静默毁数据。
     *
     * @return true = 没有任务在跑，调用方可以继续
     */
    private static boolean checkNoStructureTask(CommandSourceStack source, String name, BattleSession session) {
        StructureTask running = session.structureTask();
        if (running == null) {
            return true;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.level.clear.busy",
                name, describeClearProgress(running)));
        return false;
    }

    /**
     * 命令行序号（1 基）→ 内部下标（0 基）。
     *
     * @return 0 基下标；越界时已送出失败文案并返回 -1（调用方必须立即 return 0）
     */
    private static int checkWaveIndex(CommandSourceStack source, int waveIndex, int size) {
        if (waveIndex >= 1 && waveIndex <= size) {
            return waveIndex - 1;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.error.wave_out_of_range",
                waveIndex, size));
        return -1;
    }

    /** `/ap level`：帮助文本（目录与"三条命令都要 IDLE"的口径写在 lang 里）。 */
    private static int levelHelp(CommandContext<CommandSourceStack> ctx) {
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.help"), false);
        return 1;
    }

    /**
     * `/ap level list`：列出关卡目录下的两种布局，并用当前关卡名标出命中的那个。
     *
     * <p>两种布局都列：目录（`<name>/level.json`，当前写法）与单文件（`<name>.json`，format 1 旧布局）。
     * 同名的目录与文件<b>可以并存</b>（`<name>/` 与 `<name>.json` 是两个不同的文件名），
     * 因此名字去重、由目录优先——与 {@link #findLevelFile} 的读取顺序必须是同一个口径。
     * 条目后面标出形态，有 {@code structure.schem} 的再标一个"含结构"。
     *
     * <p>目录不存在时只报"0 个"，<b>不建目录</b>——建目录是 export 的职责，
     * 让只读命令产生副作用会让"我什么都没做"变成假话。名字比较与 {@link LevelRegistry#byName}
     * 同口径（忽略大小写）：关卡名经 {@link org.lingZero.battle.LevelNames} 规范化成小写，
     * 而文件名白名单允许大写。
     */
    private static int levelList(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        Path directory = levelsDirectory(source);
        // TreeSet：排序 + 去重一次到位（同名目录与单文件并存时只列一个）
        Set<String> names = new TreeSet<>();
        if (Files.isDirectory(directory)) {
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
                for (Path entry : stream) {
                    if (Files.isDirectory(entry)) {
                        // 只认"目录里有 level.json"的那个目录：levels/ 下别的目录不是关卡
                        if (Files.isRegularFile(entry.resolve(LEVEL_JSON_FILE))) {
                            names.add(entry.getFileName().toString());
                        }
                    } else if (Files.isRegularFile(entry)) {
                        String fileName = entry.getFileName().toString();
                        if (fileName.endsWith(LEVEL_FILE_SUFFIX)) {
                            names.add(fileName.substring(0, fileName.length() - LEVEL_FILE_SUFFIX.length()));
                        }
                    }
                }
            } catch (IOException e) {
                source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                        describePath(directory), describeError(e)));
                return 0;
            }
        }
        LevelRecord current = LevelRegistry.of(source.getServer()).byDimension(source.getLevel().dimension());
        String currentName = current == null ? "" : current.name();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.list",
                describePath(directory), names.size()), false);
        for (String candidate : names) {
            boolean hit = candidate.equalsIgnoreCase(currentName);
            String layout = describeLevelLayout(source, candidate);
            source.sendSuccess(() -> Component.translatable(hit
                    ? "msg.annihilation_protocol.level.line.current"
                    : "msg.annihilation_protocol.level.line", candidate, layout), false);
        }
        return 1;
    }

    /**
     * 关卡在磁盘上的形态文案（{@code list} / {@code info} 共用）。
     *
     * <p>目录优先于单文件：与 {@link #findLevelFile} 的查找顺序一致，两处各写一套顺序迟早会分叉。
     */
    private static String describeLevelLayout(CommandSourceStack source, String name) {
        Path dir = levelDirectory(source, name);
        if (Files.isRegularFile(dir.resolve(LEVEL_JSON_FILE))) {
            String marker = Component.translatable("msg.annihilation_protocol.level.marker.directory").getString();
            if (Files.isRegularFile(dir.resolve(STRUCTURE_FILE))) {
                marker = marker + Component.translatable("msg.annihilation_protocol.level.marker.structure").getString();
            }
            return marker;
        }
        return Component.translatable("msg.annihilation_protocol.level.marker.legacy").getString();
    }

    /**
     * `/ap level export <name>`：把当前关卡定义写到
     * `<世界目录>/annihilation_protocol/levels/<name>/level.json`。
     *
     * <p>目录不存在就建（幂等）。结尾补一个换行：文件更好读、diff 更干净；
     * {@link LevelJson#encode} 本身不带换行，Selftest 拿它做逐字符比较。
     *
     * <p><b>只写 level.json，不搬结构文件</b>：结构本体动辄几 MB，导出成"另一个名字"时
     * 静默复制一份既不必要也容易过期——{@code capture} 会在目标目录里写自己那份结构。
     *
     * <p><b>锚点未设定就拒绝</b>：{@code format: 3} 的坐标是相对锚点的偏移，锚点未设定时 {@code layout()}
     * 按 {@link BlockPos#ZERO} 换算，写出去的就是"format: 3 + 一整套绝对坐标"——它能过 build 的格式闸，
     * 然后在任意非零原点被整体平移一次，回显还是成功。**不猜锚点**（buildBox 的 origin 或点位最小角都没有
     * 理由等于真实锚点）：真实锚点只有 {@code capture} 知道，所以这里直接拒绝并指向它。
     */
    private static int levelExport(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        if (!checkLevelFileName(source, name)) {
            return 0;
        }
        // **锚点未设定就拒绝导出**（不做任何猜测：buildBox 的 origin、点位最小角都没有理由等于结构文件的锚点）。
        // 放行会写出"format: 3 + 一整套绝对坐标"的文件 —— 它能过 build 的格式闸，然后在任意非零原点
        // 被整体平移一次，回显还是成功。闸在写盘之前：被拒时零副作用。
        // 真实锚点只有 capture 知道（它按捕获盒最小角落盘），所以升级路径是重新 capture 一次。
        if (session.definition().origin() == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.export.no_origin", name));
            return 0;
        }
        Path directory = levelDirectory(source, name);
        Path file = directory.resolve(LEVEL_JSON_FILE);
        String json;
        try {
            json = LevelJson.encode(name, session.definition()) + "\n";
        } catch (IllegalArgumentException overflow) {
            // layout() 的偏移换算会抛：写出去就是另一个世界坐标，宁可整笔拒绝（此刻还没建目录、没写文件）
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_layout_overflow",
                    overflow.getMessage()));
            return 0;
        }
        try {
            Files.createDirectories(directory);
            Files.writeString(file, json, StandardCharsets.UTF_8);
        } catch (IOException e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                    describePath(file), describeError(e)));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.exported",
                describePath(file)), true);
        return 1;
    }

    /**
     * `/ap level import <name>`：读文件并<b>整体替换</b>当前关卡配置。
     *
     * <p>拒绝的只有两类，且都是<b>一个字都不写</b>：文件格式有问题（{@link LevelJson#decode} 的问题
     * 逐条 {@code sendFailure}，全部列完再返回），以及前置的 IDLE / 文件名白名单。
     *
     * <p><b>配置不完整（{@link LevelDefinition#missingSetup()}）不拒绝，只警告</b>：导出的语义是
     * "存个快照，待会儿恢复"，而最需要恢复的时刻恰恰是没配完的时候——在这里挡一次就会出现
     * "导得出来、导不回去"的自相矛盾。能不能开打由 {@code /ap start} 的 {@code checkStartable}
     * 单独把关：同一件事不在两处各判一次（两处判同一件事，将来必然分叉）。
     *
     * <p>文件里的 {@code name} 与文件名不一致时也只提示：{@code name} 是显示名，<b>文件名才是身份</b>，
     * 不覆盖、不拒绝。
     */
    private static int levelImport(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(source, session)) {
            return 0;
        }
        if (!checkLevelFileName(source, name)) {
            return 0;
        }
        Path file = findLevelFile(source, name);
        if (file == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_missing",
                    name, describePath(levelsDirectory(source))));
            return 0;
        }
        String json;
        try {
            json = Files.readString(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                    describePath(file), describeError(e)));
            return 0;
        }
        LevelJson.DecodeResult decoded = LevelJson.decode(json, KNOWN_ENEMY);
        if (!decoded.ok()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_import_rejected",
                    describePath(file), decoded.issues().size()));
            for (String issue : decoded.issues()) {
                source.sendFailure(Component.literal(issue));
            }
            return 0;
        }
        // 完整性只警告不拒绝（理由见方法注释）：先换上配置，再报告"换上了但缺什么"
        List<String> missing = decoded.definition().missingSetup();
        if (!replaceDefinition(session, decoded.definition())) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_layout_rejected",
                    LevelDefinition.MAX_REGION_TILES));
            return 0;
        }
        int waveCount = session.definition().waves().waves().size();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.imported",
                describePath(file), waveCount), true);
        if (decoded.legacyFormat()) {
            // format 1 = 旧版单文件关卡，那时候没有结构文件：说清楚，别让玩家以为结构丢了
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.imported_legacy",
                    describePath(file)), false);
        }
        if (decoded.name() != null && !decoded.name().equalsIgnoreCase(name)) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.name_mismatch",
                    decoded.name(), name), false);
        }
        if (!missing.isEmpty()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.level.incomplete_warning",
                    describeMissing(missing)));
        }
        return 1;
    }

    /**
     * `/ap level capture <name> <from> <to>`：把盒子存成 `<name>/structure.schem`（Sponge Schematic v2），
     * 并把尺寸 / 非空气方块数写进 `<name>/level.json` 的 `structure` 段。
     *
     * <p><b>四道闸，顺序固定</b>：
     * <ol>
     *   <li><b>跨度</b>：单边跨度（long 比较）不得超过 {@link LevelDefinition#MAX_REGION_SPAN}。它必须
     *       排在最前面：{@code BlockPosArgument.getBlockPos} 不校验边界，±2^31 的对角会在 int 减法里
     *       回绕成负数、{@code abs} 变正，于是"请求 ±2^31"得到 {@code 2×1×2}，下面三道闸全都会放行那个假盒子；</li>
     *   <li><b>足迹</b>：`sizeX ≤ 256 && sizeZ ≤ 256`，且 `sizeY ≤ 世界可建造高度`。足迹决定
     *       "要加载多少区块、将来清多少区块段"——只判体积会放过 `300×1×1`（体积 300，却横跨 19 个
     *       区块列）和 `300×2×300`（体积 180,000，却要加载 361 个区块）；</li>
     *   <li><b>世界高度坐标</b>：盒子必须整段落在 `[minBuildHeight, maxBuildHeight)` 内。越界部分读出来
     *       永远是空气，但元数据记的是<b>请求</b>尺寸——`level.json` 说的盒子会与 `structure.schem` 的
     *       实际内容不一致，将来按元数据清理会去清一个大部分是空气的巨型盒子；</li>
     *   <li><b>体积</b>：`256 × 256 × (maxBuildHeight - minBuildHeight)`，超限报出实际体积与上限
     *       ——另一条独立约束，防"细高"盒子。</li>
     * </ol>
     *
     * <p>顺序是刻意的：判跨度 → 判足迹 → 判世界高度 → 量体积 → **数方块 → 改内存里的配置 → 编 level.json
     * （预演，不写盘）** → 写 schem → 写 level.json → 标脏。<b>四道闸与预演全部在任何写盘之前</b>：
     * 被拒的请求不留半个文件、不动元数据，也不会留下"新 schem + 旧元数据"的半成品。
     *
     * <p>成功回显必须带上<b>文件大小</b>：换格式前"框得太大"的唯一可见症状就是文件膨胀
     * （原版格式给每一个位置都写记录，含空气）；Sponge 只写每格一个 varint 索引，膨胀已经小得多，
     * 但"文件异常大"依然是"这个盒子确实装了东西"的最直接读数。超过
     * {@link StructureMeta#LARGE_FILE_BYTES} 再追加一句提示。
     * 中途任何一步失败都把内存里的 `structure` 段回滚：文件没写成却让 SavedData 认了新尺寸，
     * 下次 `info` 会报一个根本不存在的结构。
     */
    private static int levelCapture(CommandContext<CommandSourceStack> ctx, String name, BlockPos from, BlockPos to) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        // 结构任务在跑时 IDLE 闸拦不住，必须单独拦（理由见 checkNoStructureTask）
        if (!checkNoStructureTask(source, name, session)) {
            return 0;
        }
        if (!checkConfigEditable(source, session) || !checkLevelFileName(source, name)) {
            return 0;
        }
        ServerLevel level = source.getLevel();
        int minBuildHeight = level.getMinBuildHeight();
        int maxBuildHeight = level.getMaxBuildHeight();
        // 闸 0：跨度本身（long 比较），排在 sizeOf 与三道尺寸闸之前 —— 它就是"盒子塌成 2×1×2"的入口。
        // 与 /ap level clear 同一道闸、同一个上限；**不夹到上限**，超了就整笔拒绝。
        long[] spans = BuildBox.spans(from, to);
        if (!BuildBox.fitsSpan(spans, LevelDefinition.MAX_REGION_SPAN)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.box_span_too_large",
                    spans[0], spans[1], spans[2], LevelDefinition.MAX_REGION_SPAN));
            return 0;
        }
        Vec3i size = LevelStructures.sizeOf(from, to);
        // 闸 1：足迹（水平单边 ≤ 256，竖直 ≤ 世界高度）。它才是分配单元的真实约束：
        // 300×1×1 的体积只有 300，却能横跨 19 个区块列——体积闸永远不会拦住它。
        if (!StructureMeta.fitsFootprint(size.getX(), size.getZ(), StructureMeta.MAX_FOOTPRINT)
                || !StructureMeta.fitsHeight(size.getY(), minBuildHeight, maxBuildHeight)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_too_wide",
                    size.getX(), size.getY(), size.getZ(),
                    StructureMeta.MAX_FOOTPRINT, maxBuildHeight - minBuildHeight, StructureMeta.MAX_FOOTPRINT));
            return 0;
        }
        // 闸 2：世界可建造高度（maxBuildHeight 是排他上界，回显时减一才与玩家看到的一致）
        int boxMinY = Math.min(from.getY(), to.getY());
        int boxMaxY = Math.max(from.getY(), to.getY());
        if (!StructureMeta.fitsBuildHeight(boxMinY, boxMaxY, minBuildHeight, maxBuildHeight)) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_out_of_bounds",
                    boxMinY, boxMaxY, minBuildHeight, maxBuildHeight - 1));
            return 0;
        }
        // 闸 3：体积
        long volume = StructureMeta.volumeOf(size.getX(), size.getY(), size.getZ());
        long limit = StructureMeta.maxVolume(minBuildHeight, maxBuildHeight);
        if (volume > limit) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_too_large",
                    volume, limit));
            return 0;
        }
        Path directory = levelDirectory(source, name);
        Path schemFile = levelStructureFile(source, name);
        Path jsonFile = directory.resolve(LEVEL_JSON_FILE);
        StructureMeta previous = session.definition().structure();
        BlockPos previousOrigin = session.definition().origin();
        // 原点 = 捕获盒的**最小角**（逐轴 Math.min，与 LevelStructures.capture 的盒子最小角同一口径）：
        // level.json 从此写"相对它的偏移"，于是同一份文件在哪个原点 build，配置就跟着搬到哪。
        // 它必须在 encode 之前设好 —— 写出去的偏移由这个锚点决定。
        BlockPos boxOrigin = new BlockPos(Math.min(from.getX(), to.getX()), boxMinY, Math.min(from.getZ(), to.getZ()));
        // **先预演、后落盘**：数方块、写元数据、编 level.json（{@code encode} 只产出字符串、不写盘）全部排在
        // {@link LevelStructures#capture} 之前。任何一步失败，磁盘上还是上一次的文件、内存里也回滚得干净 ——
        // 不会出现"structure.schem 已经是新的、level.json 与 SavedData 还是旧的"这种半成品
        // （那种半成品会让下次 export 写回旧尺寸，info 与文件从此不符且不再提示）。
        StructureMeta meta;
        String encoded;
        try {
            long blocks = LevelStructures.countNonAir(level, from, to);
            meta = new StructureMeta(size.getX(), size.getY(), size.getZ(),
                    (int) Math.min(blocks, Integer.MAX_VALUE));
            session.definition().setStructure(meta);
            session.definition().setOrigin(boxOrigin);
            encoded = LevelJson.encode(name, session.definition()) + "\n";
        } catch (IllegalArgumentException overflow) {
            // 布局换算溢出（坐标超出 32 位整数范围）：此刻还一个字都没写盘，回滚内存即可
            session.definition().setOrigin(previousOrigin);
            session.definition().setStructure(previous);
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_layout_overflow",
                    overflow.getMessage()));
            return 0;
        }
        try {
            Files.createDirectories(directory);
            LevelStructures.capture(level, from, to, schemFile);
            Files.writeString(jsonFile, encoded, StandardCharsets.UTF_8);
            session.markDirty();
            // 真实落盘大小（Files.size 读的不是我们估的）：Sponge 比原版小一到两个数量级，"异常大"仍然值得说一句
            long bytes = Files.size(schemFile);
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.captured",
                    describePath(schemFile), meta.sizeX() + "×" + meta.sizeY() + "×" + meta.sizeZ(),
                    meta.blocks(), describeBytes(bytes), describePath(jsonFile)), true);
            if (StructureMeta.isLargeFile(bytes)) {
                source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.captured.large",
                        describeBytes(bytes)), false);
            }
            warnPointsOutsideBox(source, session.definition(), BuildBox.of(from, to), boxOrigin);
        } catch (LevelStructures.Failure | IOException e) {
            // 与结构元数据一起回滚原点：文件没写成却让内存认了新的锚点，下次 export 会把偏移算在一个
            // 从未落地过的锚点上（导出的坐标整体错位，而且没有任何提示）
            session.definition().setOrigin(previousOrigin);
            session.definition().setStructure(previous);
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_failed",
                    e.getMessage() == null ? e.toString() : e.getMessage()));
            return 0;
        }
        return 1;
    }

    /**
     * 捕获完成后告警：配置点（spawn / gate / path / deployRegion）里有**落在捕获盒之外**的。
     *
     * <p>为什么只告警、不拒绝、不改数据：捕获的对象是结构，配置点本可以有意摆到盒外（例如可部署区
     * 铺得比建筑大）。但原点定成盒子最小角之后，盒外的点导出时相对原点的偏移就落在盒子尺寸之外——
     * 最常见的成因是标记摆错了（换了地方却没挪标记），所以必须说出来，改不改由作者定。
     */
    private static void warnPointsOutsideBox(CommandSourceStack source, LevelDefinition definition,
            BuildBox box, BlockPos origin) {
        List<BlockPos> points = new ArrayList<>(definition.path());
        points.addAll(definition.deployRegion());
        if (definition.spawnPos() != null) {
            points.add(definition.spawnPos());
        }
        if (definition.gatePos() != null) {
            points.add(definition.gatePos());
        }
        int outside = 0;
        BlockPos firstOutside = null;
        for (BlockPos pos : points) {
            if (!box.contains(pos)) {
                outside++;
                if (firstOutside == null) {
                    firstOutside = pos;
                }
            }
        }
        if (outside == 0) {
            return;
        }
        int count = outside;
        BlockPos example = firstOutside;
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.captured.points_outside",
                count, describe(example), describe(box), describe(origin)), false);
    }

    /** `/ap level place <name>`：origin 缺省 = 玩家脚下对齐的整数格；控制台没有"脚下"，要求显式坐标。 */
    private static int levelPlace(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_origin_required", name));
            return 0;
        }
        return levelPlace(ctx, name, BlockPos.containing(player.position()));
    }

    /**
     * `/ap level place <name> [origin]`：把 `<name>/structure.schem` 摆到 origin（最小角对齐）。
     *
     * <p><b>不清理目标区域</b>：重叠的方块会被覆盖，这是回显里必须讲清楚的一句
     * （清理是下一阶段的事，本步只有 place）。
     */
    private static int levelPlace(CommandContext<CommandSourceStack> ctx, String name, BlockPos origin) {
        CommandSourceStack source = ctx.getSource();
        BattleSession session = activeSession(source);
        if (session == null) {
            return 0;
        }
        // 同 capture：结构任务在跑时 place 会把方块写进正在清理的盒子，逐格校验必失败。
        if (!checkNoStructureTask(source, name, session)) {
            return 0;
        }
        if (!checkConfigEditable(source, session) || !checkLevelFileName(source, name)) {
            return 0;
        }
        // 先判关卡存不存在：只有单文件布局的关卡"没有结构文件"，与"关卡不存在"要报得不一样
        if (findLevelFile(source, name) == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_missing",
                    name, describePath(levelsDirectory(source))));
            return 0;
        }
        Path schemFile = levelStructureFile(source, name);
        try {
            LevelStructures.place(source.getLevel(), schemFile, origin);
        } catch (LevelStructures.Failure e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.structure_failed",
                    e.getMessage() == null ? e.toString() : e.getMessage()));
            return 0;
        }
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.placed",
                describePath(schemFile), describe(origin)), true);
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.place_no_cleanup"), true);
        return 1;
    }

    /**
     * `/ap level info <name>`：读出尺寸 / 体积 / 非空气方块数 / 有没有结构文件。
     *
     * <p>纯文件读取，<b>不要求 IDLE</b>：看别人导出的关卡不该被当前关卡的状态挡住。
     * 也不走 {@link #activeSession}——它是有副作用的（首次调用会载入持久化数据）。
     */
    private static int levelInfo(CommandContext<CommandSourceStack> ctx, String name) {
        CommandSourceStack source = ctx.getSource();
        if (!checkLevelFileName(source, name)) {
            return 0;
        }
        Path file = findLevelFile(source, name);
        if (file == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_missing",
                    name, describePath(levelsDirectory(source))));
            return 0;
        }
        String json;
        try {
            json = Files.readString(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                    describePath(file), describeError(e)));
            return 0;
        }
        LevelJson.DecodeResult decoded = LevelJson.decode(json, KNOWN_ENEMY);
        if (!decoded.ok()) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_import_rejected",
                    describePath(file), decoded.issues().size()));
            for (String issue : decoded.issues()) {
                source.sendFailure(Component.literal(issue));
            }
            return 0;
        }
        Path schemFile = levelStructureFile(source, name);
        boolean structureFile = Files.isRegularFile(schemFile);
        // 旧格式文件：place 早就会明说"旧格式已不再支持"，info 是玩家最先查的那条，两处不能两种说法
        Path legacyStructure = legacyStructureFile(source, name);
        StructureMeta structure = decoded.definition().structure();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.info",
                describePath(file), describeLevelLayout(source, name)), false);
        if (structure == null) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.info.no_structure"), false);
            if (structureFile) {
                // 文件在、元数据没了：最可能是手改了 level.json。说出来，别让它静默成"无结构"
                source.sendFailure(Component.translatable("msg.annihilation_protocol.level.info.metadata_missing",
                        describePath(schemFile)));
            } else {
                reportLegacyStructure(source, legacyStructure);
            }
        } else {
            String size = structure.sizeX() + "×" + structure.sizeY() + "×" + structure.sizeZ();
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.info.structure",
                    size, structure.volume(), structure.blocks()), false);
            if (structureFile) {
                // 文件大小与 capture 的回显同源：稀疏大盒子在 info 里也要看得见
                long bytes;
                try {
                    bytes = Files.size(schemFile);
                } catch (IOException e) {
                    source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_io",
                            describePath(schemFile), describeError(e)));
                    return 0;
                }
                source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.info.structure_file",
                        describePath(schemFile), describeBytes(bytes)), false);
                if (StructureMeta.isLargeFile(bytes)) {
                    source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.captured.large",
                            describeBytes(bytes)), false);
                }
            } else if (!reportLegacyStructure(source, legacyStructure)) {
                source.sendFailure(Component.translatable(
                        "msg.annihilation_protocol.level.info.structure_file_missing", describePath(schemFile)));
            }
        }
        if (decoded.legacyFormat()) {
            source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.level.info.legacy"), false);
        }
        return 1;
    }

    /**
     * {@code structure.schem} 不在、但同目录还留着旧格式文件时，把"文件不存在"换成"旧格式已不再支持"。
     *
     * <p>旧格式的读取已经整段删掉（{@code LevelStructures.place} 遇到同名旧文件就是这么报的），
     * 而 {@code info} 是玩家最先查的命令：同一件事两种说法只会让人以为结构丢了，而不是"要重新 capture"。
     *
     * @return 是否真的报了旧格式（false = 同目录也没有旧文件，调用方按原样报"文件不存在"）
     */
    private static boolean reportLegacyStructure(CommandSourceStack source, Path legacyFile) {
        if (!Files.isRegularFile(legacyFile)) {
            return false;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.level.info.structure_legacy",
                describePath(legacyFile)));
        return true;
    }

    /**
     * 整体替换当前关卡的配置，并作废"已触发波次"。
     *
     * <p><b>原地替换</b>而不是换掉 {@link LevelDefinition} 实例：行为与换实例等价，
     * 但绝不会留下"哪段代码还攥着旧实例"的悬空引用。
     *
     * <p><b>布局整坨走 {@link LevelDefinition#copyLayoutFrom}</b>，不逐字段抄、也不直接调 {@code replaceLayout}：
     * <ul>
     *   <li>逐字段抄必然漏字段（{@code origin} 就是这么被漏掉的 —— 内存里的绝对坐标当下是对的，
     *       所以当场看不出来，等下次 export 才写出"旧锚点 + 新坐标"的错位文件）；</li>
     *   <li>直接调 {@code replaceLayout} 同样不行：{@link LevelLayout} 的 {@code origin()} 永远非 null
     *       （null 在紧凑构造器里归一成 {@link BlockPos#ZERO}），于是"这一关还没定锚"这个状态会被
     *       悄悄抬成"锚点 = ZERO"——导入一份 format 1 / 2 的文件之后 export 立刻就不再被
     *       {@code export.no_origin} 闸拦住，写出的却是绝对坐标。{@code copyLayoutFrom} 把这一位也搬过来。</li>
     * </ul>
     *
     * <p>清空 {@code firedWaves} 与 {@link #writeWavePlan} 同一条理由：行号可能整体变了，
     * 旧下标接着用会让"新的一波"被当成"已经刷过"——宁可多刷一波，也不能让表里某一波永远不刷。
     *
     * @return 是否替换成功；{@code false} = 可部署区超上限（导入源自身已受限，理论上不可达），
     *         此时**一个字段都没改**，由调用方拒绝这次导入
     */
    private static boolean replaceDefinition(BattleSession session, LevelDefinition source) {
        LevelDefinition target = session.definition();
        if (!target.copyLayoutFrom(source)) {
            return false;
        }
        target.setWaves(source.waves());
        // 结构元数据跟着一起换：导入一个"有结构"的关卡却留着上一关的尺寸，info 会自说自话
        target.setStructure(source.structure());
        session.clearFiredWaves();
        session.markDirty();
        return true;
    }

    /** `<世界目录>/annihilation_protocol/levels`：世界目录来自 {@link LevelResource}，与进程工作目录无关。 */
    private static Path levelsDirectory(CommandSourceStack source) {
        return source.getServer().getWorldPath(LevelResource.ROOT)
                .resolve(LEVEL_DIRECTORY)
                .resolve(LEVEL_SUBDIRECTORY);
    }

    /** 关卡的目录（当前布局）：`<levels>/<name>`。名字已过白名单，不存在回到世界目录之外的可能。 */
    private static Path levelDirectory(CommandSourceStack source, String name) {
        return levelsDirectory(source).resolve(name);
    }

    /** 关卡的 JSON（当前布局）：`<levels>/<name>/level.json`。 */
    private static Path levelJsonFile(CommandSourceStack source, String name) {
        return levelDirectory(source, name).resolve(LEVEL_JSON_FILE);
    }

    /** 关卡的结构本体（当前布局）：`<levels>/<name>/structure.schem`。 */
    private static Path levelStructureFile(CommandSourceStack source, String name) {
        return levelDirectory(source, name).resolve(STRUCTURE_FILE);
    }

    /** 旧格式的结构文件（同一目录下的 {@link #LEGACY_STRUCTURE_FILE}）：已不再支持，只用来把报错说准。 */
    private static Path legacyStructureFile(CommandSourceStack source, String name) {
        return levelDirectory(source, name).resolve(LEGACY_STRUCTURE_FILE);
    }

    /** 旧布局的单文件关卡：`<levels>/<name>.json`（format 1，仍可读、不再写出）。 */
    private static Path legacyLevelFile(CommandSourceStack source, String name) {
        return levelsDirectory(source).resolve(name + LEVEL_FILE_SUFFIX);
    }

    /**
     * 找该名字对应的关卡 JSON：<b>先目录（`<name>/level.json`），再回落到旧单文件（`<name>.json`）</b>。
     *
     * <p>顺序固定且只有这里一处：写法固定成目录之后，同名目录与单文件仍然可以并存
     * （`<name>/` 与 `<name>.json` 是两个不同的文件名），两处各写一套顺序迟早会分叉。
     *
     * @return 真实存在的那个文件；两者都不存在返回 null（调用方必须报"找不到关卡"）
     */
    @Nullable
    private static Path findLevelFile(CommandSourceStack source, String name) {
        Path directoryFile = levelJsonFile(source, name);
        if (Files.isRegularFile(directoryFile)) {
            return directoryFile;
        }
        Path legacyFile = legacyLevelFile(source, name);
        return Files.isRegularFile(legacyFile) ? legacyFile : null;
    }

    /**
     * 文件名白名单校验。
     *
     * @return 合法返回 true；否则已送出失败文案，调用方必须立即 return 0
     */
    private static boolean checkLevelFileName(CommandSourceStack source, String name) {
        if (LEVEL_FILE_NAME.matcher(name).matches()) {
            return true;
        }
        source.sendFailure(Component.translatable("msg.annihilation_protocol.error.level_name_invalid", name));
        return false;
    }

    private static String describePath(Path path) {
        return path.toAbsolutePath().toString();
    }

    private static String describeError(IOException error) {
        return error.getMessage() == null ? error.toString() : error.getMessage();
    }

    /**
     * 字节数的人类可读形式（B / KB / MB，一位小数）。
     *
     * <p>钉 {@link Locale#ROOT}：默认区域可能把小数点写成逗号，而这个数字出现在回显里，
     * 别让"523.4 KB"在某些环境变成"523,4 KB"。
     */
    private static String describeBytes(long bytes) {
        if (bytes < 1024L) {
            return bytes + " B";
        }
        if (bytes < 1024L * 1024L) {
            return String.format(Locale.ROOT, "%.1f KB", bytes / 1024.0);
        }
        return String.format(Locale.ROOT, "%.1f MB", bytes / (1024.0 * 1024.0));
    }

    /** 触发器文案：读 param 的种类带一个参数（口径与 {@link WaveTriggerKind#usesParam()} 同源）。 */
    private static Component describeTrigger(WaveTrigger trigger) {
        String key = "msg.annihilation_protocol.wave.trigger." + trigger.kind().name();
        return trigger.kind().usesParam()
                ? Component.translatable(key, trigger.param())
                : Component.translatable(key);
    }

    /** 条目摘要：每条走一次 lang 模板再拼接（id 与数字是数据，措辞仍归 lang）。 */
    private static String describeWaveEntries(List<WaveEntry> entries) {
        if (entries.isEmpty()) {
            return Component.translatable("msg.annihilation_protocol.wave.entries.empty").getString();
        }
        List<String> parts = new ArrayList<>();
        for (WaveEntry entry : entries) {
            parts.add(Component.translatable("msg.annihilation_protocol.wave.entry", entry.defId(), entry.count(),
                    entry.intervalTicks(), entry.delayTicks()).getString());
        }
        return String.join(" | ", parts);
    }

    private static int setSpawn(CommandContext<CommandSourceStack> ctx) {
        BlockPos pos = BlockPosArgument.getBlockPos(ctx, "pos");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().setSpawnPos(pos);
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.spawn", describe(pos)), true);
        return 1;
    }

    private static int setGate(CommandContext<CommandSourceStack> ctx) {
        BlockPos pos = BlockPosArgument.getBlockPos(ctx, "pos");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().setGatePos(pos);
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.gate", describe(pos)), true);
        return 1;
    }

    private static int addRegionTile(CommandContext<CommandSourceStack> ctx) {
        BlockPos pos = BlockPosArgument.getBlockPos(ctx, "pos");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().addRegionTile(pos);
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.region_added",
                describe(pos), session.definition().regionTileCount()), true);
        return 1;
    }

    private static int removeRegionTile(CommandContext<CommandSourceStack> ctx) {
        BlockPos pos = BlockPosArgument.getBlockPos(ctx, "pos");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        if (!session.definition().removeRegionTile(pos)) {
            ctx.getSource().sendFailure(Component.translatable("msg.annihilation_protocol.error.region_missing", describe(pos)));
            return 0;
        }
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.region_removed",
                describe(pos), session.definition().regionTileCount()), true);
        return 1;
    }

    private static int fillRegion(CommandContext<CommandSourceStack> ctx) {
        BlockPos from = BlockPosArgument.getBlockPos(ctx, "from");
        BlockPos to = BlockPosArgument.getBlockPos(ctx, "to");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        // BlockPosArgument.getBlockPos 不做世界边界校验（坐标可以到 ±3000 万）。那种请求会先被
        // fillRegion 的单边闸拒绝(-1)，但回显是"格数太多"，会把人往错误的方向引——所以在命令层先按
        // 可建造高度挡一道并说清楚原因。maxBuildHeight 是排他上界，回显减一才与玩家看到的一致。
        ServerLevel level = session.level();
        int minBuildHeight = level.getMinBuildHeight();
        int maxBuildHeight = level.getMaxBuildHeight();
        if (from.getY() < minBuildHeight || from.getY() >= maxBuildHeight
                || to.getY() < minBuildHeight || to.getY() >= maxBuildHeight) {
            ctx.getSource().sendFailure(Component.translatable("msg.annihilation_protocol.error.region_out_of_bounds",
                    minBuildHeight, maxBuildHeight - 1));
            return 0;
        }
        int added = session.definition().fillRegion(from, to);
        if (added < 0) {
            ctx.getSource().sendFailure(Component.translatable("msg.annihilation_protocol.error.region_too_many",
                    LevelDefinition.MAX_REGION_TILES));
            return 0;
        }
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.region_filled",
                added, describe(from), describe(to)), true);
        return 1;
    }

    private static int clearRegion(CommandContext<CommandSourceStack> ctx) {
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().clearRegion();
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.region_cleared"), true);
        return 1;
    }

    private static int listRegion(CommandContext<CommandSourceStack> ctx) {
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        List<BlockPos> region = session.definition().deployRegion();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.region.list",
                region.size(), describeList(region)), false);
        return 1;
    }

    /** 扫描可部署区，列出区域内**真正摆了 deploy_tile** 的可部署位。 */
    private static int listDeployTiles(CommandContext<CommandSourceStack> ctx) {
        ServerLevel level = ctx.getSource().getLevel();
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        LevelDefinition definition = session.definition();
        List<BlockPos> tiles = DeployService.deployTiles(level, definition);
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.tile.list",
                definition.regionTileCount(), tiles.size(), describeList(tiles)), false);
        return 1;
    }

    /** 坐标列表的截断展示，避免把聊天框刷爆。 */
    private static String describeList(List<BlockPos> positions) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < positions.size(); i++) {
            if (i >= LIST_LIMIT) {
                builder.append(" ...");
                break;
            }
            if (i > 0) {
                builder.append(" ");
            }
            builder.append(describe(positions.get(i)));
        }
        return builder.length() == 0 ? "-" : builder.toString();
    }

    private static int addPathPoint(CommandContext<CommandSourceStack> ctx) {
        BlockPos pos = BlockPosArgument.getBlockPos(ctx, "pos");
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().addPathPoint(pos);
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.path_added", describe(pos),
                session.definition().path().size()), true);
        return 1;
    }

    private static int clearPath(CommandContext<CommandSourceStack> ctx) {
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        if (!checkConfigEditable(ctx.getSource(), session)) {
            return 0;
        }
        session.definition().clearPath();
        session.markDirty();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.configured.path_cleared"), true);
        return 1;
    }

    private static int listPath(CommandContext<CommandSourceStack> ctx) {
        BattleSession session = activeSession(ctx);
        if (session == null) {
            return 0;
        }
        List<BlockPos> path = session.definition().path();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                builder.append(" -> ");
            }
            builder.append(describe(path.get(i)));
        }
        String text = builder.length() == 0 ? "-" : builder.toString();
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.path.list", path.size(), text), false);
        return 1;
    }

    /**
     * 取当前维度的会话；注册表处于只读拒绝模式（布局与存档不一致）时给出明确报错并返回 null，
     * 调用方必须立即 return 0 —— 在"不会落盘"的状态下改配置是决策 6 明令禁止的。
     */
    @Nullable
    private static BattleSession activeSession(CommandContext<CommandSourceStack> ctx) {
        return activeSession(ctx.getSource());
    }

    @Nullable
    private static BattleSession activeSession(CommandSourceStack source) {
        BattleSession session = SessionManager.ensureSession(source.getLevel());
        if (session == null) {
            source.sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
        }
        return session;
    }

    /** 展示当前生效的格阵参数（单格固定、格数量与形状来自配置）与注册表占用情况。 */
    private static int grid(CommandContext<CommandSourceStack> ctx) {
        // 格阵以注册表冻结的那份为准（配置改动需重启生效），避免命令与分配器各说一套
        LevelRegistry registry = LevelRegistry.of(ctx.getSource().getServer());
        GridSpec spec = registry.spec();
        // 拒绝模式先给红字，避免"已用 0"被误读成数据丢了
        if (registry.rejected()) {
            ctx.getSource().sendFailure(Component.translatable("msg.annihilation_protocol.error.registry_rejected"));
        }
        ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.grid.info",
                spec.cellSize(), spec.cellSize() / 16, Config.levelCapacity,
                spec.gridX(), spec.gridZ(), spec.capacity(), registry.usedCells()), false);
        if (registry.unparsedCount() > 0) {
            ctx.getSource().sendSuccess(() -> Component.translatable("msg.annihilation_protocol.registry.unparsed",
                    registry.unparsedCount()), false);
        }
        return registry.rejected() ? 0 : 1;
    }

    private static int selftest(CommandContext<CommandSourceStack> ctx) {
        Selftest.Result result = Selftest.run();
        CommandSourceStack source = ctx.getSource();
        source.sendSuccess(() -> Component.translatable("msg.annihilation_protocol.selftest.result",
                result.passed(), result.passed() + result.failed()), false);
        for (String failure : result.failures()) {
            source.sendFailure(Component.literal(failure));
        }
        return result.failed() == 0 ? 1 : 0;
    }

    /** 缺失项标记 -> 玩家可见文案：battle 层只产出标记，翻译放在 command 层。 */
    private static String describeMissing(List<String> missing) {
        List<String> parts = new ArrayList<>();
        for (String token : missing) {
            parts.add(Component.translatable("msg.annihilation_protocol.setup." + token).getString());
        }
        return String.join(", ", parts);
    }

    private static String stateKey(LevelState state) {
        return "msg.annihilation_protocol.state." + state.name();
    }

    private static String describe(BlockPos pos) {
        return pos == null ? "-" : pos.getX() + " " + pos.getY() + " " + pos.getZ();
    }
}
