package org.lingZero.client.ui;

import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.TextWrap;
import com.lowdragmc.lowdraglib2.gui.ui.elements.TextElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import dev.vfyjxf.taffy.style.FlexDirection;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lingZero.battle.DisplayNumbers;
import org.lingZero.client.ClientBattleState;

/**
 * 部署点数（DP）读数条：部署界面里的一行数字，压在槽位卡列表正上方。
 *
 * <p><b>数据源只有一处</b>：{@link ClientBattleState#dp()} —— 服务端 {@code DP_SYNC} 的落点。
 * 本类不参与任何玩法计算（够不够部署、撤退返多少，全由服务端判定），只把收到的数画出来。
 *
 * <p><b>"未同步"不显示 0</b>：{@code dpSynced()} 为 false 时 {@code dp()} 是 -1 哨兵而不是真实余额，
 * 而 0 是一个合法余额（刚好花光）。画成同一个 0，玩家会以为自己没钱而不是"还没收到值"——
 * 这两种状态该做的事完全不同（攒钱 vs 等推送），必须分开显示。
 *
 * <p><b>只在显示值变化时改文本</b>：与 {@link SlotCardWidget#updateFrom} 同一思路。TICK 每秒派发 20 次，
 * 而 DP 每 tick 涨 0.05，若无条件 {@code setText} 就会每秒重建 20 次 {@link Component}、把 UI 树整棵标脏。
 * 所以这里按<b>显示粒度</b>（0.1 DP）缓存上次画出去的数，只有真的变了才动子元素。
 *
 * <p>底色用 {@link ColorRectTexture} 程序化绘制，不依赖任何贴图资源（与卡面一致）。
 */
@OnlyIn(Dist.CLIENT)
public class DpBarWidget extends UIElement {

    private static final float HEIGHT = 11f;
    private static final int TEXT_COLOR = 0xFFFFFFFF;
    /** 未同步的灰字：不是错误，只是"还没收到"。 */
    private static final int UNSYNCED_TEXT_COLOR = 0xFFAAAAAA;
    /** 与槽位卡列表同色（半透明黑）：两块连成一片，读起来是一个面板。 */
    private static final int BACKGROUND_COLOR = 0x66000000;

    private static final String KEY_DP = "screen.annihilation_protocol.deploy.dp";
    private static final String KEY_NOT_SYNCED = "screen.annihilation_protocol.deploy.dp_not_synced";

    private final TextElement label;

    /** 是否已经画过至少一次：没有它，"上次没同步"会把真实的首次刷新当成"没变化"跳过。 */
    private boolean drawn;
    private boolean shownUsable;
    /** 上次画出去的余额，单位 0.1 DP（向下取整）；-1 = 还没画过。 */
    private int shownTenths = -1;

    public DpBarWidget() {
        layout(layout -> layout
                .flexDirection(FlexDirection.ROW)
                .widthPercent(100)
                .flexShrink(0f)
                .height(HEIGHT)
                .paddingHorizontal(4f)
                .paddingVertical(1f));
        style(style -> style.background(new ColorRectTexture(BACKGROUND_COLOR)));
        this.label = new TextElement();
        label.textStyle(style -> style
                .fontSize(8f)
                .textColor(TEXT_COLOR)
                .textWrap(TextWrap.HIDE)
                // 与 DeckRosterWidget 的占位行同理：行内没有显式宽度时，adaptiveWidth 为 false
                // 算出来的宽度是 0，文案永远画不出来
                .adaptiveWidth(true));
        label.layout(layout -> layout.height(9f));
        addChild(label);
        addEventListener(UIEvents.TICK, event -> refresh());
        // 构造时就刷一次：否则界面会白一 tick 才出现数字
        refresh();
    }

    /** 每 tick 一次，但只有显示值真的变了才动子元素。 */
    private void refresh() {
        boolean synced = ClientBattleState.dpSynced();
        double dp = ClientBattleState.dp();
        // 非有限值（服务端不该发，挡的是坏包）与负余额（DpRules 保证不为负）都按"没得显示"处理：
        // 宁可按未同步显示，也不要把 NaN / Infinity 直接印在屏幕上。口径见 DisplayNumbers
        boolean usable = synced && DisplayNumbers.isUsableDp(dp);
        int tenths = usable ? DisplayNumbers.dpTenths(dp) : -1;
        if (drawn && usable == shownUsable && tenths == shownTenths) {
            return;
        }
        drawn = true;
        shownUsable = usable;
        shownTenths = tenths;
        label.setText(usable
                ? Component.translatable(KEY_DP, DisplayNumbers.formatTenths(tenths))
                : Component.translatable(KEY_NOT_SYNCED));
        label.textStyle(style -> style.textColor(usable ? TEXT_COLOR : UNSYNCED_TEXT_COLOR));
    }
}
