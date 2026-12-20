package org.lingZero.battle;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;

/**
 * 关卡布局的<b>相对坐标</b>形态：一组相对 {@link #origin()} 的偏移，外加一个原点锚点。
 *
 * <p><b>偏移 vs 绝对坐标</b>是这条约定的全部内容：导出的关卡文件（{@code level.json}）存的是偏移，
 * 存档里的 {@link LevelDefinition} 存的是绝对世界坐标，两者只在"锚点在哪"这一点上不同。
 * 换算规则只有一条：<b>绝对坐标 = {@code origin} + 偏移</b>；反过来"偏移 = 绝对坐标 − {@code origin}"。
 * 于是把一关从 A 地导出、在 B 地建出来时不必逐点重算：换一个锚点（{@link #rebasedOn}）再让
 * {@link LevelDefinition#replaceLayout} 整份解析，所有点就一起搬到新位置。
 * 绝对坐标永远由锚点重新算出来、从不留在文件里，所以"旧点留在旧坐标"这类混用
 * （实测：旧的 5 个路径点与新的 4 个点并存成 9 个）不可能再发生。
 *
 * <p>{@code path} / {@code region} 不可变（构造时拷贝），{@code null} 视为空表；
 * {@code origin} 为 {@code null} 时视为 {@link BlockPos#ZERO}——那正是旧文件
 * （{@code format: 1} / {@code 2}，坐标即绝对坐标）的口径。
 *
 * <p>本类只装数据，<b>不做</b>任何范围换算：偏移 + 锚点的加法在 {@link LevelDefinition} 里先用 long 算、
 * 超出 int 范围直接抛 {@link IllegalArgumentException}（坐标溢出会静默回绕到世界另一端，绝不截断）。
 */
public record LevelLayout(@Nullable BlockPos spawn, @Nullable BlockPos gate,
                          List<BlockPos> path, List<BlockPos> region,
                          BlockPos origin) {

    /**
     * 紧凑构造器：{@code path} / {@code region} 判空后拷贝成不可变列表，
     * {@code origin} 的 {@code null} 归一成 {@link BlockPos#ZERO}（见类注释的旧文件口径）。
     */
    public LevelLayout {
        path = path == null ? List.of() : List.copyOf(path);
        region = region == null ? List.of() : List.copyOf(region);
        // 与 path / region 同一条口径：引用外部传入的可变坐标会让"不可变值对象"名不副实
        origin = origin == null ? BlockPos.ZERO : origin.immutable();
    }

    /**
     * 同一份偏移换一个锚点（{@code /ap level build} 到新原点时用）：偏移逐点不变，只有
     * {@link #origin()} 变。绝对坐标因此整体平移，这正是"跟着关卡走"的那一步。
     *
     * @param newOrigin 新的原点锚点；{@code null} 视为 {@link BlockPos#ZERO}
     * @return 换锚点后的新布局（记录不可变，原对象不受影响）
     */
    public LevelLayout rebasedOn(BlockPos newOrigin) {
        return new LevelLayout(spawn, gate, path, region, newOrigin);
    }
}
