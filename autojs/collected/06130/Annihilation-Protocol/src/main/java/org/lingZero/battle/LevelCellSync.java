package org.lingZero.battle;

import java.util.UUID;
import javax.annotation.Nullable;

/**
 * 记录与格分配器的**格占用同步规则**（纯逻辑，可被 `/ap selftest` 覆盖）。
 *
 * <p>不变量：**分配器是格占用的唯一真值**，`LevelRecord.cell()` 只是它的投影。
 * 因此任何同步都先以分配器为准回写记录字段，再尝试迁移；迁移不合法时用
 * {@link CellAllocator#reassign} **就地把状态改成目标值**——绝不允许"释放后按最小序重挑格"
 * （那会把关卡搬到别的格，而世界侧内容留在原格 = 错位）。
 *
 * <p>**清理器已落地（schema 7），CLEANING 不再是可盲拉的状态**：`CLEANING` 表示"这一关已结束、
 * 世界盒子里可能还有残留"，它的**唯一**合法出口是 `CellAllocator#finishCleaning`（由清理任务在
 * 指纹校验通过后调用）。因此本类对 CLEANING 只做一件事：**拒绝**把它同步成 RESERVED / ACTIVE。
 *
 * <p>为什么不再用 `reassign` 兜底：`reassign` 不检查迁移合法性，它能就地把 CLEANING 写成
 * RESERVED —— 那正是"`/ap reset` 从 VICTORY 直接重开、清理门禁被绕过、下一关继承上一关残骸"的路径。
 * 现在的分工是：
 * <ul>
 *   <li>解析器（本类）只保证**不跳步**：CLEANING → RESERVED/ACTIVE 一律返回 false 且零副作用；</li>
 *   <li>唯一的"合法降级"发生在 {@code runtime} 侧：清理任务指纹通过 → 清理完成（格 → FREE），
 *       或异常路径（记录丢失 / 无法确定盒子）→ `forceRelease` + 明确 WARN 日志，
 *       两者都在这里之外，也都不叫"同步"。</li>
 * </ul>
 * `reassign` 仍然保留给**非 CLEANING** 的就地纠偏（例如 ACTIVE → RESERVED：RUNNING 时 `/ap reset`），
 * 那条路径上没有待清理的世界内容，跳过 CLEANING 不会留下任何残骸。
 */
public final class LevelCellSync {
    private LevelCellSync() {
    }

    /**
     * 把分配器同步成"该记录占据 `to` 状态"，并顺带修正 `record.cell()`。
     *
     * @return 同步后分配器与记录是否一致（false 表示格阵已满或格键被占，调用方应告警并保持记录为未占格）
     */
    public static boolean sync(CellAllocator cells, LevelRecord record, CellState to) {
        UUID id = record.id();
        long held = cells.isAssigned(id) ? cells.cellOf(id) : CellAllocator.NO_CELL;

        if (held == CellAllocator.NO_CELL) {
            long preferred = record.cell();
            if (to == CellState.FREE) {
                record.setCell(CellAllocator.NO_CELL);
                return true;
            }
            // 条目丢失（清理器将来的正常路径）时**先尝试原格键**：只有原格真的被别人占了才允许换格
            if (preferred != CellAllocator.NO_CELL && cells.restore(preferred, id, to)) {
                record.setCell(preferred);
                return true;
            }
            record.setCell(CellAllocator.NO_CELL);
            CellAllocator.ReserveResult reserved = cells.reserve(id);
            if (!reserved.ok()) {
                if (reserved.outcome() == CellAllocator.ReserveOutcome.ALREADY_ASSIGNED) {
                    // 防御：分配器其实有条目（异常/并发）→ 以分配器为准继续同步，绝不把记录清成 NO_CELL
                    held = cells.cellOf(id);
                    record.setCell(held);
                } else {
                    return false;
                }
            } else {
                held = reserved.cell();
                record.setCell(held);
                if (to == CellState.RESERVED) {
                    return true;
                }
            }
        } else {
            record.setCell(held);
            if (to == CellState.FREE) {
                // 显式"放弃格子"（命令面不用；只有自测走这条）。CLEANING 的正常出口是
                // LevelRegistry#completeCleaning 里的那次释放，不是这里。
                cells.forceRelease(id);
                record.setCell(CellAllocator.NO_CELL);
                return true;
            }
        }

        CellState current = cells.stateOf(id).orElse(CellState.FREE);
        if (current == to) {
            return true;
        }
        boolean legal = switch (to) {
            case ACTIVE -> cells.activate(id);
            case CLEANING -> cells.beginCleaning(id);
            default -> false;
        };
        if (legal) {
            return true;
        }
        // 核心不变量：CLEANING 不许被"同步"成 RESERVED / ACTIVE。
        // 走到这里时 activate/beginCleaning 都没成功，所以 current 仍是进函数时读到的那个状态。
        // 注意此处**不动 record.cell()**：格子还归这个关卡，只是状态不能靠同步跳过去。
        if (current == CellState.CLEANING) {
            return false;
        }
        // 其余（非 CLEANING）的就地纠偏：例如 ACTIVE → RESERVED（RUNNING 时 /ap reset）。
        // 这条路没有待清理的世界内容，reassign 不搬格、只改状态，是安全的。
        return cells.reassign(held, id, to);
    }

    /**
     * 结束态格子是否属于「僵尸 CLEANING」：结构任务已完成（{@code structureDirty == false}），
     * 分配器里却仍停在 {@link CellState#CLEANING}。这种占格没有任何在途任务支撑，应当释放，
     * 否则 {@code BattleSession#isBlockedByCleanup} 会让 {@code /ap start} 与 {@code /ap reset} 永久被拒。
     *
     * <p>判据放在这里（而不是 runtime 里现写）是因为本类已经是 CLEANING 迁移规则的唯一出处：
     * "CLEANING 什么时候该被 release"必须只有一份判断，散成两处就会漂。
     *
     * <p>{@code structureDirty} 是"结构任务已完成"的**唯一持久化表示**（入队置 true、成功置 false、
     * 失败保持 true）。所以 {@code dirty == true} 时**永远**不是僵尸：活没干完、世界可能还有残骸，
     * 释放它等于把残骸交给下一局。
     *
     * @param structureDirty 记录里的"结构任务在途"标记
     * @param allocated      分配器里该章节当前的格状态；未占格传 {@code null}
     */
    public static boolean isStaleCleaning(boolean structureDirty, @Nullable CellState allocated) {
        return !structureDirty && allocated == CellState.CLEANING;
    }
}
