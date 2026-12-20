package org.lingZero.battle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * 波次表的纯规则：<b>只依赖 JDK</b>——不 import 任何其它自有包（含 entity / Definitions / Config）。
 * "defId 是不是已知敌人"由调用方以 {@link Predicate} 注入（AGENTS.md 分层红线 1：battle 不认识
 * {@code entity/Definitions}），这样"哪一波该刷、配置错在哪"能在 {@code /ap selftest} 里
 * 不启动游戏就完整覆盖。
 *
 * <p>三条类级别口径，避免每个方法各说一套：
 * <ul>
 *   <li><b>纯函数</b>：所有方法都不改入参（{@code fired} 只读），返回的列表一律不可变；</li>
 *   <li><b>只看快照</b>：判定只认 {@link WaveContext} 里装填好的数，不读世界、不推进时钟；</li>
 *   <li><b>去重靠 fired</b>：{@link #isDue} 回答"此刻是否成立"（不管刷没刷过），
 *       {@link #dueIndexes} 才是"哪些还没刷过且此刻成立"。写回 fired 由调用方在自己的时钟推进里做。</li>
 * </ul>
 */
public final class WaveRules {
    /**
     * 单个条目 {@code count} 的上限（{@link #validate} 用）。
     *
     * <p>取值理由：10 万敌人<b>即使按 1 tick 的间隔</b>光出场就要 5000 秒（100000 / 20 TPS），
     * 真实关卡的单波数量比这低两个数量级；这个上界挡的是"2e9 这种手滑/脚本生成"，
     * 不会挡住任何正常关卡。
     */
    public static final int MAX_ENTRY_COUNT = 100_000;

    /**
     * 单条目 {@code delayTicks} / {@code intervalTicks} 的上限（tick）。
     *
     * <p>取值理由：1_000_000 tick ≈ 13.9 小时（20 TPS），远超任何关卡的等待时间。它把
     * "本该很久以后出场却这一 tick 就出场"的溢出路径堵死：{@code clock + 1 + delay} 要溢出 int，
     * {@code levelTicks} 得连续推进约 3.4 年（2^31 / 20 / 86400 / 365），那已经不是一个能玩的存档。
     */
    public static final int MAX_ENTRY_TICKS = 1_000_000;

    /**
     * 整张波次表的敌人总数上限（按 long 求和后比较）。
     *
     * <p><b>为什么必须有表级上界</b>：{@code remaining} / {@code pending} 都是 int。一旦越过
     * {@code Integer.MAX_VALUE} 就变负，而胜利条件要求 {@code remaining == 0}、清波触发器要求
     * {@code pending == 0}——负数永不等于 0，于是本局既判不了胜、{@code ON_WAVE_CLEARED} 也永不成立，
     * 只能 {@code /ap reset}，这直接推翻了 AGENTS.md「{@code remaining} 是唯一真值」的前提。
     *
     * <p>上限取 10_000_000：即使整表顶格也只有 int 上限的 0.5%，后续累加不可能回绕；
     * 而"整关 1000 万个敌人"显然已经不是一个能玩的关卡。逐条上界管不住"很多条各取范围内的大值"，
     * 所以表级这一道不能省。
     */
    public static final long MAX_TOTAL_COUNT = 10_000_000L;

    private WaveRules() {
    }

    /**
     * 单个触发器此刻是否成立（<b>与刷没刷过无关</b>）。
     *
     * <p>四条口径逐条钉死（方案 §2），实现与断言都照这张表：
     * <ul>
     *   <li>{@code ON_LEVEL_START}：{@code elapsedTicks == 0}；</li>
     *   <li>{@code AFTER_DELAY}：{@code elapsedTicks >= param}；</li>
     *   <li>{@code ON_WAVE_CLEARED}：{@code alive == 0 && pending == 0 && elapsedTicks > 0}；</li>
     *   <li>{@code ON_GATE_BELOW}：{@code gateMaxHp > 0 && gateHp * 100 <= param * gateMaxHp}。</li>
     * </ul>
     *
     * <p>三处容易踩的地方：
     * <ul>
     *   <li>ON_WAVE_CLEARED 的 {@code elapsedTicks > 0} 不能省：开局那一 tick 场上本来就没人、
     *       生成队列也还空着，少了它第一波会在同 tick 连发。</li>
     *   <li><b>ON_WAVE_CLEARED 看 {@code pending}，不看 {@code remaining}</b>——这条是被真 bug 逼出来的。
     *       旧口径是 {@code remaining > 0}（"本局还有敌人没打完"），那是 {@code start()} 预置整局总数
     *       那个时代的说法；波次改成<b>触发时追加</b>之后，{@code remaining} 在两波之间本来就归零，
     *       于是"清波"恒假、{@code ON_WAVE_CLEARED} 的波次永不触发，而胜利又要求所有波次都已触发
     *       ——整关永远判不了胜，只能 {@code /ap reset}。{@code pending}（生成队列里还没出场的数）
     *       才是"场上没人、队列也没人"的准确判据，且不需要任何全局状态。</li>
     *   <li>ON_WAVE_CLEARED 判的是"清波"这件事，<b>不是胜负</b>：拿 {@code pending} 判胜负是
     *       AGENTS.md 明令禁止的，这里的用法不同源，别把两者混起来。</li>
     *   <li>ON_GATE_BELOW 必须<b>用乘法</b>：{@code gateHp / gateMaxHp * 100} 的整数除法会把
     *       3/7 (=42.857%) 算成 42，于是"正好 42%"与"42.857%"同形，边界永远测不出来。
     *       乘法在 int 上可能回绕（gateMaxHp × 100 溢出会翻符号），所以两边都提升到 long 再乘——
     *       口径不变，只是不让溢出改写比较结果。</li>
     * </ul>
     *
     * @param trigger 触发器；null 抛 NPE（{@link Wave} 已保证非空，传 null 是调用方的编程错误）
     * @param ctx     本 tick 的快照；null 抛 NPE
     * @return 此刻是否成立；{@code gateMaxHp <= 0} 时 ON_GATE_BELOW 恒 false
     */
    public static boolean isDue(WaveTrigger trigger, WaveContext ctx) {
        Objects.requireNonNull(trigger, "trigger");
        Objects.requireNonNull(ctx, "ctx");
        return switch (trigger.kind()) {
            case ON_LEVEL_START -> ctx.elapsedTicks() == 0;
            case AFTER_DELAY -> ctx.elapsedTicks() >= trigger.param();
            case ON_WAVE_CLEARED -> ctx.alive() == 0 && ctx.pending() == 0 && ctx.elapsedTicks() > 0;
            case ON_GATE_BELOW -> ctx.gateMaxHp() > 0
                    && (long) ctx.gateHp() * 100L <= (long) trigger.param() * ctx.gateMaxHp();
        };
    }

    /**
     * 本 tick 应当"开始"的波次序号：<b>未刷过 + 触发器成立</b>，因此天然去重。
     *
     * <p>顺序<b>与 {@link WavePlan#waves()} 一致</b>（不是按时间排）：序号就是波次表里的行号
     * （0 基），调用方可以直接拿它写回 {@code fired[i]} 并作为展示用的行号。
     *
     * <p>边界：
     * <ul>
     *   <li>{@code plan} / {@code ctx} 为 null 抛 NPE（静默返回空列表会让"没刷怪"变成悬案）；</li>
     *   <li>{@code fired == null} 视为<b>全部未触发</b>；</li>
     *   <li>{@code fired} 比 waves 短时，<b>越界索引视为未触发</b>：不扩容、不写回——历史上留下的
     *       短表不该让后加的波次永远刷不出来；</li>
     *   <li><b>不修改 fired</b>：纯函数，写回由调用方做。</li>
     * </ul>
     *
     * @param plan  波次表；null 抛 NPE
     * @param fired 已触发标记；null 或长度不足按"未触发"补齐
     * @param ctx   本 tick 的快照；null 抛 NPE
     * @return 不可变的序号列表（升序、无重复、最多等于 waves 的条数）
     */
    public static List<Integer> dueIndexes(WavePlan plan, boolean[] fired, WaveContext ctx) {
        Objects.requireNonNull(plan, "plan");
        Objects.requireNonNull(ctx, "ctx");
        List<Wave> waves = plan.waves();
        List<Integer> due = new ArrayList<>();
        for (int i = 0; i < waves.size(); i++) {
            if (fired != null && i < fired.length && fired[i]) {
                continue;
            }
            Wave wave = waves.get(i);
            if (isDue(wave.trigger(), ctx)) {
                due.add(i);
            }
        }
        return List.copyOf(due);
    }

    /**
     * 这张波次表<b>有没有能力开局</b>（非空表里存在至少一条能打出第一枪的波次，口径见 {@link #canStart}）。
     *
     * <p><b>三个调用方，且必须共用这一份实现</b>：
     * <ol>
     *   <li>{@link #validate}——写入路径（{@code /ap wave add|entry}）把它报成配置问题；</li>
     *   <li>{@code /ap start}（无参形式，波次驱动）——开打前的闸；</li>
     *   <li>{@code /ap start <count> [interval]}（有参形式）——同样是开打前的闸。</li>
     * </ol>
     *
     * <p><b>为什么命令层两处都要判</b>，而不是只信写入时的 {@code validate}：{@code /ap wave remove} /
     * {@code /ap wave clear} <b>刻意不做</b> validate（删掉坏配置、删空整张表都是作者的显式决定），
     * 于是存在一条<b>绕过写入校验</b>的路——删掉开局波，表里只剩 {@code ON_WAVE_CLEARED}，再
     * {@code /ap start} 照旧开打，然后一个敌人都不出场，只能 {@code /ap reset}。只在写入路径设闸、
     * 而另一条路能绕过去，这个闸就是装饰。
     *
     * <p>判定<b>只有一份</b>：{@code validate} 的那条问题与命令层的拒绝理由都来自本方法，
     * 所以两处不会各说一套（改口径只有这一个地方）。
     *
     * <p>边界：<b>空表返回 false</b>（没有波次自然开不了局），但空表走的是
     * {@code /ap start <count> [interval]} 的老路径，命令层必须先判"表非空"再调本方法——
     * 别让这道闸把未配波次的关卡挡在门外。
     *
     * @param plan 波次表；null 抛 NPE
     * @return 表里是否存在能在开局阶段触发的波次
     */
    public static boolean canAnyWaveStart(WavePlan plan) {
        Objects.requireNonNull(plan, "plan");
        for (Wave wave : plan.waves()) {
            if (canStart(wave.trigger())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 配置校验：给作者看的<b>中文问题描述</b>列表，空列表表示没问题。
     *
     * <p>"defId 是不是已知敌人"由调用方注入：battle 不许 import {@code entity/Definitions}
     * （分层红线 1），所以这里只调用 {@link Predicate#test}，不认识敌人的任何数值。
     *
     * <p>序号从 <b>1</b> 开始（波次表里的行号），与 {@link #dueIndexes} 的 0 基序号是两套视角：
     * 这一份是给人看的，那一份是给代码用的。
     *
     * <p>检查项：空波次表 / **整张表开不了局** / 表级敌人总数（{@link #MAX_TOTAL_COUNT}）/
     * 触发器的 param 范围 / 空条目 / {@code count <= 0} 与 {@code count > MAX_ENTRY_COUNT} /
     * {@code intervalTicks} 与 {@code delayTicks} 超过 {@link #MAX_ENTRY_TICKS} / defId 为空或未知。
     * <b>条目字段的数值合法性由 {@link WaveEntry} 的紧凑构造器保证</b>（负值已在那里钳成 0），
     * 这里只查构造器查不了的<b>语义问题</b>——不再重复一条永远走不到的负值检查
     * （两处保证同一件事、其中一处还是死的，只会让人不敢动构造器）。
     *
     * <p>param 范围是"静默失效"的入口，所以必须查：AFTER_DELAY 配 -5 等于开局即触发，
     * ON_GATE_BELOW 配 150 等于永不触发，而作者从配置上看不出任何错。
     * <ul>
     *   <li>{@code AFTER_DELAY}：{@code param < 0} 报"延迟不得为负"；0 合法（开局即到期）；</li>
     *   <li>{@code ON_GATE_BELOW}：{@code param < 0 || param > 100} 报"必须落在 0..100"；</li>
     *   <li>{@code ON_LEVEL_START} / {@code ON_WAVE_CLEARED}：构造器已把 param 抹成 0，不查。</li>
     * </ul>
     *
     * <p>同一波可以同时报多条：触发器的 param 问题与条目的问题相互独立、各报各的，
     * 不因为条目为空就把 param 的问题吞掉。
     *
     * <p><b>"整张表开不了局"是表级问题</b>（与"波次表为空"同层，排在逐波问题之前）：只要有一条波次
     * 有能力打出第一枪就算能开局，口径见 {@link #canStart}。空波次表<b>不</b>叠加这一条——它压根没有
     * 波次，语义由"波次表为空"那条独占，两条一起报只会让作者以为有两个毛病。
     *
     * @param plan            波次表；null 抛 NPE
     * @param knownEnemyDefId 判断 defId 是否为已知敌人；null 抛 NPE（注入是调用方的义务）
     * @return 不可变的问题列表；无问题时为空列表
     */
    public static List<String> validate(WavePlan plan, Predicate<String> knownEnemyDefId) {
        Objects.requireNonNull(plan, "plan");
        Objects.requireNonNull(knownEnemyDefId, "knownEnemyDefId");
        List<Wave> waves = plan.waves();
        List<String> issues = new ArrayList<>();
        if (waves.isEmpty()) {
            issues.add("波次表为空：整关没有任何波次，开战后不会刷怪");
            return List.copyOf(issues);
        }
        // 表级问题先报（与"波次表为空"同层）。"配置合法但永远不生效"最难查：list 说没问题、
        // start 也成功，然后开战后一个敌人都不出场，作者只能 /ap reset 猜原因。
        // 判定走 canAnyWaveStart：命令层开打前的两道闸用的是同一个方法，口径不会分叉。
        if (!canAnyWaveStart(plan)) {
            issues.add("波次表里没有能在开局触发的波次（全部是 ON_WAVE_CLEARED / 或 ON_GATE_BELOW 百分比为 0），"
                    + "开战后不会有敌人出场");
        }
        // 表级数量闸：逐条 count 有上界，但"很多条各取范围内的大值"仍能把 int 计数累加溢出，
        // 而溢出之后 remaining / pending 变负 —— 既不等于 0（胜利判不了），也不触发清波。按 long 求和判。
        long totalCount = 0L;
        for (Wave wave : waves) {
            for (WaveEntry entry : wave.entries()) {
                totalCount += entry.count();
            }
        }
        if (totalCount > MAX_TOTAL_COUNT) {
            issues.add("波次表敌人总数 " + totalCount + " 超过上限 " + MAX_TOTAL_COUNT
                    + "（remaining / pending 是 int 计数，越界变负会让本局永远判不了胜）");
        }
        for (int i = 0; i < waves.size(); i++) {
            Wave wave = waves.get(i);
            String where = "波次 " + (i + 1);
            WaveTrigger trigger = wave.trigger();
            if (trigger.kind() == WaveTriggerKind.AFTER_DELAY && trigger.param() < 0) {
                issues.add(where + "：AFTER_DELAY 的延迟 " + trigger.param() + " tick 不得为负");
            }
            if (trigger.kind() == WaveTriggerKind.ON_GATE_BELOW
                    && (trigger.param() < 0 || trigger.param() > 100)) {
                issues.add(where + "：ON_GATE_BELOW 的百分比 " + trigger.param() + " 必须落在 0..100");
            }
            if (wave.entries().isEmpty()) {
                issues.add(where + "：条目为空，这一波不会生成任何敌人");
                continue;
            }
            for (int j = 0; j < wave.entries().size(); j++) {
                WaveEntry entry = wave.entries().get(j);
                String at = where + " 条目 " + (j + 1);
                if (entry.defId().isEmpty()) {
                    issues.add(at + "：defId 为空");
                } else if (!knownEnemyDefId.test(entry.defId())) {
                    issues.add(at + "：未知敌人 defId " + entry.defId());
                }
                if (entry.count() <= 0) {
                    issues.add(at + "：count=" + entry.count() + "，必须大于 0");
                }
                if (entry.count() > MAX_ENTRY_COUNT) {
                    issues.add(at + "：count=" + entry.count() + " 超过上限 " + MAX_ENTRY_COUNT
                            + "（remaining / pending 是 int 计数，越界变负会导致永远判不了胜）");
                }
                if (entry.delayTicks() > MAX_ENTRY_TICKS) {
                    issues.add(at + "：delay=" + entry.delayTicks() + " tick 超过上限 " + MAX_ENTRY_TICKS
                            + "（clock + 1 + delay 溢出 int 会让这一条本该很久以后出场却在这个 tick 就出场）");
                }
                if (entry.intervalTicks() > MAX_ENTRY_TICKS) {
                    issues.add(at + "：interval=" + entry.intervalTicks() + " tick 超过上限 " + MAX_ENTRY_TICKS
                            + "（生成时刻的时钟加法同样会溢出，条目会被排到过去）");
                }
            }
        }
        return List.copyOf(issues);
    }

    /**
     * 这一条触发器<b>有没有能力打出第一枪</b>——整关的"开局可达性"
     * （{@link #canAnyWaveStart} 用它对整表求 any；{@link #validate} 与命令层两处开打前的闸共用那一份）。
     *
     * <p>为什么需要它：触发器的成立条件里藏着两个"永远等不到"的种类。
     * {@code ON_WAVE_CLEARED} 以<b>有波可清</b>为前提（场上没人且队列也空，可开局那一刻本来就这样，
     * 但 {@code elapsedTicks == 0} 又把它挡住——它自己点不了第一次火）；{@code ON_GATE_BELOW(0)}
     * 要求蓝门血量归零，而那一刻本局早就判负了。整张表一条都开不了局 ⇒ 开战即空场。
     *
     * <p>逐条口径（<b>新增触发器种类时必须在这里补一句</b>：下面的 switch 是穷尽的枚举分支，
     * 加种类会直接编译错误——刻意如此，漏写只会变成"静默归到不能开局"那种最难查的 bug）：
     * <ul>
     *   <li>{@code ON_LEVEL_START}：能——tick 0 恒成立；</li>
     *   <li>{@code AFTER_DELAY}：能——时间总会走到，{@code param=0}（甚至负数）在 tick 0 就成立；</li>
     *   <li>{@code ON_GATE_BELOW}：<b>仅当 {@code param > 0}</b>——0 要求蓝门归零；负值/越界属于范围问题，
     *       由 {@link #validate} 另报一条，这里只回答"能不能开局"；</li>
     *   <li>{@code ON_WAVE_CLEARED}：<b>不能</b>——清波以"有波可清"为前提。</li>
     * </ul>
     *
     * <p>注意这里判的是"<b>可能</b>成立"而不是"此刻成立"：{@code AFTER_DELAY(99999)} 慢但合法，
     * 不该被当成配错。
     *
     * @param trigger 触发器；调用方保证非空（{@link Wave} 的构造器兜了 null）
     * @return 这一条有没有可能在开局阶段触发
     */
    private static boolean canStart(WaveTrigger trigger) {
        return switch (trigger.kind()) {
            case ON_LEVEL_START, AFTER_DELAY -> true;
            case ON_GATE_BELOW -> trigger.param() > 0;
            case ON_WAVE_CLEARED -> false;
        };
    }

    /**
     * 把落盘的 {@code firedWaves}（0 基下标列表）转成按下标对齐的 {@code boolean[]}，长度恒等于
     * {@link WavePlan#waves()} 的条数。
     *
     * <p>为什么需要转换：{@link LevelRecord#firedWaves()} 用 <b>int 列表</b>存（波次表可以在运行期被
     * 编辑，长度会变，按下标对齐的数组会整体错位），而 {@link #dueIndexes} 吃的是按下标对齐的
     * {@code boolean[]}。这一层是两者之间唯一的桥，所以它必须自己把脏数据吃掉：
     * <ul>
     *   <li>越界下标（{@code >= size}，例如删波后留下的旧下标）→ <b>忽略</b>，不抛、不扩容；</li>
     *   <li>负数与 {@code null} 元素 → 忽略；</li>
     *   <li>{@code fired == null} → 全部未触发；</li>
     *   <li>重复下标 → 幂等（本来就只是置 true）。</li>
     * </ul>
     * 反向的漏洞是<b>有意的</b>：列表里没有的下标就是"没触发过"。丢一次触发标记会让某一波永远
     * 不再出现，因此调用方只能在"行号确实变了"的时候清空列表（见 {@code BattleSession#clearFiredWaves}）。
     *
     * @param plan  波次表（决定数组长度）；null 抛 NPE
     * @param fired 已触发下标；null 视为全部未触发
     * @return 长度 = {@code plan.waves().size()} 的标记数组
     */
    public static boolean[] toFiredArray(WavePlan plan, List<Integer> fired) {
        Objects.requireNonNull(plan, "plan");
        int size = plan.waves().size();
        boolean[] flags = new boolean[size];
        if (fired == null) {
            return flags;
        }
        for (Integer index : fired) {
            if (index != null && index >= 0 && index < size) {
                flags[index] = true;
            }
        }
        return flags;
    }

    /**
     * 波次表是否<b>全部</b>触发过（胜利判定的新增前提）。
     *
     * <p>空波次表 → {@code true}：没有波次要触发，也就没有"还在等谁"的问题。这条让
     * {@link #isVictorious} 在空表上退化成旧口径（{@code remaining} 归零即判胜），
     * 未配波次的关卡行为一个字都不变。
     *
     * <p>越界/负数下标按 {@link #toFiredArray} 的口径忽略：波次表缩短后残留的旧下标
     * 既不能让"全部已触发"变真，也不能让判定抛异常。
     *
     * @param plan  波次表；null 抛 NPE
     * @param fired 已触发下标；null 视为全部未触发（空表时仍是 true）
     * @return 是否每一波都触发过
     */
    public static boolean allWavesFired(WavePlan plan, List<Integer> fired) {
        for (boolean flag : toFiredArray(plan, fired)) {
            if (!flag) {
                return false;
            }
        }
        return true;
    }

    /**
     * 胜利判定的<b>唯一出口</b>：{@link BattleRules#isVictorious} 的基础条件（RUNNING + 无剩余 +
     * 无存活 + 蓝门活着）<b>并且</b> {@link #allWavesFired 所有波次都已触发}。
     *
     * <p>为什么必须多这一条：波次是<b>动态触发</b>的，整局总数开局根本算不出来
     * （{@code start(count, interval)} 那种"开局把总数预置进 {@code remaining}"的做法，正是被波次表
     * 取代的东西），{@code remaining} 只能在波次触发时追加。于是"第 1 波打完、第 2 波还挂在
     * 60 秒定时器上"这一刻 {@code remaining == 0} 成立——
     * 只看 remaining 会当场误判胜利。加上"所有波次都已触发"之后，这条时间线里胜利只可能出现在
     * 最后一波清完时。
     *
     * <p>空波次表（未配波次 / 还没轮到用波次的关卡）→ 退化为基础条件：向后兼容由
     * {@link #allWavesFired} 的空表口径提供，不在这里开第二个分支。
     *
     * @param plan      关卡波次表；null 抛 NPE
     * @param fired     已触发的波次下标（{@link LevelRecord#firedWaves()}）；null 视为全部未触发
     * @param state     关卡状态
     * @param remaining 本局尚未结算的敌人总数（唯一真值，含生成队列里未出场的）
     * @param alive     场上存活敌人数
     * @param gateHp    蓝门当前血量
     * @return 是否判胜
     */
    public static boolean isVictorious(WavePlan plan, List<Integer> fired, LevelState state,
            int remaining, int alive, int gateHp) {
        return BattleRules.isVictorious(state, remaining, alive, gateHp) && allWavesFired(plan, fired);
    }
}
