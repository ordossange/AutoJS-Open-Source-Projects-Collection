package org.lingZero.battle;

import java.util.ArrayList;
import java.util.List;

/**
 * 生成队列：只负责"何时生成"，计数由 BattleSession 负责。
 * 放在 battle 包是因为它是纯逻辑，可以被 /ap selftest 直接覆盖。
 */
public class SpawnQueue {
    private static final int DEFAULT_INTERVAL = 40;
    /** "这一条没指定敌人种类"（空串）：由调用方回落到默认敌人，不算配置错误。 */
    public static final String NO_DEF_ID = "";

    private final List<PendingSpawn> pending = new ArrayList<>();
    /**
     * 波次条目（{@link #appendWaveEntry}）。与 {@link PendingSpawn} 只差一处，而这一处是本质的：
     * {@code PendingSpawn.delay} 是"距上一个出场的间隔"，只在它排到<b>队首</b>时才倒数；
     * 这里存的是<b>队列时钟上的绝对到期刻度</b>，每个条目各自到期，谁也不等谁。
     * 用绝对刻度而不是"每 tick 减一的倒数"，是因为倒数会撞边界：{@code delay=0}
     * （本 tick 就出）与 {@code delay=1}（下一 tick 出）在同一 tick 减到 0 后无法区分。
     */
    private final List<TimedSpawn> timed = new ArrayList<>();
    /** 队列自己的时钟：每次 {@link #tickPop()} 加一，只给 {@link TimedSpawn} 算到期用。 */
    private int clock;
    private int interval = DEFAULT_INTERVAL;
    /**
     * 上一次 {@link #tickPop()} 出场那一条的 defId；{@link #NO_DEF_ID} 表示"没指定种类"或"这 tick 没出人"。
     *
     * <p>为什么要这个读数口而不是让 tickPop 直接返回 defId：{@code tickPop()} 的 {@code int} 返回值
     * （0 或 1）已经被调用方与自测用了很久，改签名是另一种"看起来接上了其实全改了"。这里只多一个
     * <b>只读</b>快照，且每 tick 开头就清成 {@link #NO_DEF_ID}——不存在"读到上一 tick 的旧值"。
     */
    private String lastPoppedDefId = NO_DEF_ID;

    private static final class PendingSpawn {
        private final String defId;
        private int delay;
        private int count;

        private PendingSpawn(String defId, int delay, int count) {
            this.defId = defId == null ? NO_DEF_ID : defId;
            this.delay = delay;
            this.count = count;
        }
    }

    private static final class TimedSpawn {
        private final String defId;
        private int dueAt;
        private int count;
        private final int interval;

        private TimedSpawn(String defId, int dueAt, int count, int interval) {
            this.defId = defId == null ? NO_DEF_ID : defId;
            this.dueAt = dueAt;
            this.count = count;
            this.interval = interval;
        }
    }

    public void clear() {
        pending.clear();
        timed.clear();
        clock = 0;
        lastPoppedDefId = NO_DEF_ID;
    }

    public boolean isEmpty() {
        return pending.isEmpty() && timed.isEmpty();
    }

    /** 规划一整局：首个立即生成，其余按 interval 逐个生成。 */
    public void plan(int count, int intervalTicks) {
        plan(count, intervalTicks, 0);
    }

    /**
     * 规划一整局，并指定首个生成的延迟。
     *
     * <p>恢复接管时传 {@code interval}：否则"一恢复就冒出一个敌人"，与暂停时的队形对不上。
     *
     * <p>排出来的条目<b>不带 defId</b>（{@link #NO_DEF_ID}）：这条路只拿到一个数量
     * （{@code LevelRecord.pending} 就是一个 int），种类没有被持久化。重载后由调用方回落到默认敌人，
     * 属于既有的"pending 只存数不存形"取舍。
     */
    public void plan(int count, int intervalTicks, int initialDelayTicks) {
        clear();
        this.interval = Math.max(1, intervalTicks);
        int firstDelay = Math.max(0, initialDelayTicks);
        for (int i = 0; i < count; i++) {
            pending.add(new PendingSpawn(NO_DEF_ID, i == 0 ? firstDelay : this.interval, 1));
        }
    }

    /** 追加一批临时生成的敌人（/ap spawn）：没指定种类，首个立即，同批其余按当前间隔。 */
    public void append(int count) {
        append(NO_DEF_ID, count);
    }

    /** 追加一批临时生成的敌人，并指定种类（{@code /ap spawn} 将来接 defId 参数时走这条）。 */
    public void append(String defId, int count) {
        pending.add(new PendingSpawn(defId, 0, Math.max(1, count)));
    }

    /**
     * 追加一波里的一个条目：首个在 {@code delayTicks} 后出场，之后每隔 {@code intervalTicks} 一个。
     *
     * <p>{@code delayTicks} 是<b>相对本次入队时刻</b>的延迟（调用方在波次触发那一刻入队，
     * 于是等于"相对本波触发时刻"）；{@code intervalTicks} 是<b>条目内</b>相邻两个敌人的间隔，
     * 与队列的全局 interval 无关——{@code plan()} 那种"整局一个间隔"的口径在这里不成立。
     *
     * <p>{@code count <= 0} 时<b>什么都不加</b>并返回 false：调用方靠这个返回值决定要不要把这一条
     * 计进 {@code remaining} / {@code pending}（计了却没有排进队列，这局就永远打不完）。
     *
     * <p>{@code defId} 随条目一起排进队列：波次表写了哪种敌人，出场时就得是哪种——
     * 收下、校验、存档却在运行期忽略它，等于配置是假的。空串（{@link #NO_DEF_ID}）表示没指定，
     * 由调用方回落默认敌人。
     *
     * @param defId         敌人定义 id；null / 空串 = 没指定种类
     * @param delayTicks    首个敌人的延迟 tick；负数按 0（本 tick 就出）
     * @param count         数量；小于等于 0 时什么都不加
     * @param intervalTicks 条目内间隔；0 = 每 tick 一个，负数按 0
     * @return 是否真的入了队
     */
    public boolean appendWaveEntry(String defId, int delayTicks, int count, int intervalTicks) {
        if (count <= 0) {
            return false;
        }
        // +1：本 tick 入队、delay=0 的条目必须在本 tick 的那次 tickPop 就出场（与 plan() 的"首个立即"同口径），
        // 而那次 tickPop 会把 clock 加到 clock+1。
        int dueAt = clock + 1 + Math.max(0, delayTicks);
        timed.add(new TimedSpawn(defId, dueAt, count, Math.max(0, intervalTicks)));
        return true;
    }

    /**
     * 上一次 {@link #tickPop()} 出场那一条的 defId（{@link #NO_DEF_ID} 表示没指定种类、或这 tick 没出人）。
     * <b>只读</b>：只有 {@code tickPop()} 会推进时间与队列。
     */
    public String lastPoppedDefId() {
        return lastPoppedDefId;
    }

    /** 推进一个 tick，返回本 tick 应生成的数量（0 或 1）。 */
    public int tickPop() {
        clock++;
        lastPoppedDefId = NO_DEF_ID;
        // 波次条目先于串行队列：它的到期时刻是硬的（晚一 tick 就是"这一波刷晚了"），
        // 而 PendingSpawn 的 delay 是"距上一个的间隔"，迟一 tick 只影响队形不影响配置意图。
        // 取<b>最早到期</b>的那个（不是队首）：两波先后触发时，后入队的条目完全可能先到期。
        int dueIndex = -1;
        for (int i = 0; i < timed.size(); i++) {
            TimedSpawn candidate = timed.get(i);
            if (candidate.dueAt <= clock && (dueIndex < 0 || candidate.dueAt < timed.get(dueIndex).dueAt)) {
                dueIndex = i;
            }
        }
        if (dueIndex >= 0) {
            TimedSpawn due = timed.get(dueIndex);
            lastPoppedDefId = due.defId;
            due.count--;
            if (due.count > 0) {
                due.dueAt = clock + due.interval;
            } else {
                timed.remove(dueIndex);
            }
            return 1;
        }
        while (!pending.isEmpty()) {
            PendingSpawn head = pending.get(0);
            if (head.delay > 0) {
                head.delay--;
                if (head.delay > 0) {
                    return 0;
                }
            }
            if (head.count <= 0) {
                pending.remove(0);
                continue;
            }
            lastPoppedDefId = head.defId;
            head.count--;
            if (head.count > 0) {
                head.delay = interval;
            } else {
                pending.remove(0);
            }
            return 1;
        }
        return 0;
    }
}
