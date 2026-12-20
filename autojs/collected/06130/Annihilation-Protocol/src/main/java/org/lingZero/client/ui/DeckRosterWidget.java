package org.lingZero.client.ui;

import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.TextWrap;
import com.lowdragmc.lowdraglib2.gui.ui.elements.TextElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import dev.vfyjxf.taffy.style.FlexDirection;
import dev.vfyjxf.taffy.style.FlexWrap;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lingZero.battle.DeckCodec;
import org.lingZero.client.ClientBattleState;

/**
 * 底部槽位卡列表：把 {@link ClientBattleState#deckSlots()} 这张只读镜像铺成 N 张 {@link SlotCardWidget}。
 *
 * <p><b>数据源只有一份</b>：本类不缓存槽位的 defId / 状态 / 冷却，每 tick 直接读
 * {@link ClientBattleState}。它唯一记的是"上次为哪些槽位建过卡"（{@link #builtSlots}），
 * 那是**结构**而不是**内容**——结构不变就不重建 UI 树。
 *
 * <p><b>为什么按槽位号序列而不是按数量判重建</b>：{@code DeckCodec.decode} 会跳过坏格子，
 * 所以一次推送可能槽位数量不变、但缺的格子换了（例如 0..3 变成 0..2,4）。只比数量会把
 * 4 号槽的数据画到 3 号卡上。比序列能覆盖这种情况，且数量变化本就在其中。
 *
 * <p><b>布局</b>：横向 flex + 允许换行。默认 GUI 缩放下逻辑宽约 427px，12 张卡平铺只有 ~35px 宽，
 * 槽号 + 干员 id + 状态根本塞不进；换行后每行 6 张、每张 ~68px 才读得清。卡片高度固定，
 * 换行只改变列表高度（贴底，由 root 的 {@code justifyContent: flex-end} 压住）。
 *
 * <p>只读：不发任何请求，不改 {@link ClientBattleState}。
 */
@OnlyIn(Dist.CLIENT)
public class DeckRosterWidget extends UIElement {

    private static final float GAP = 2f;
    /** 列表底色：半透明黑，保证卡片在世界画面上也读得清。 */
    private static final int BACKGROUND_COLOR = 0x66000000;
    private static final String KEY_NOT_SYNCED = "screen.annihilation_protocol.deploy.not_synced";

    /** 当前建出来的卡，顺序与 {@link #builtSlots} 一致。 */
    private final List<SlotCardWidget> cards = new ArrayList<>();
    /** 上次建卡时的槽位号序列；与最新镜像不一致就重建。 */
    private final List<Integer> builtSlots = new ArrayList<>();
    /**
     * 是否已经建过一次子元素。
     *
     * <p>没有它就有一个隐蔽的初值 bug：镜像还没同步时 {@code deckSlots()} 是空列表，而 {@code builtSlots}
     * 初始也是空列表——「序列相等」会成立，于是既不建卡也不建占位，界面上一片空白且永远不解释为什么。
     * 首次必须无条件建一次，"结构没变"的判断只对之后的推送有意义。
     */
    private boolean built;

    public DeckRosterWidget() {
        layout(layout -> layout
                .flexDirection(FlexDirection.ROW)
                .wrap(FlexWrap.WRAP)
                .gapAll(GAP)
                .widthPercent(100)
                .flexShrink(0f)
                .paddingHorizontal(4f)
                .paddingVertical(4f));
        style(style -> style.background(new ColorRectTexture(BACKGROUND_COLOR)));
        addEventListener(UIEvents.TICK, event -> sync());
        // 构造时就同步一次：否则界面会白一 tick 才出现卡片
        sync();
    }

    /** 每 tick 一次：结构变了重建，否则只把新快照推给已有的卡。 */
    private void sync() {
        List<DeckCodec.SlotView> views = ClientBattleState.deckSlots();
        if (!built || !slotsMatch(views)) {
            rebuild(views);
        }
        int count = Math.min(cards.size(), views.size());
        for (int i = 0; i < count; i++) {
            cards.get(i).updateFrom(views.get(i));
        }
    }

    /** 按最新的槽位序列重建子元素；空镜像（还没收到 DECK_STATE_SYNC）给一行占位。 */
    private void rebuild(List<DeckCodec.SlotView> views) {
        clearAllChildren();
        cards.clear();
        builtSlots.clear();
        built = true;
        if (views.isEmpty()) {
            addChild(notSyncedLabel());
            return;
        }
        for (DeckCodec.SlotView view : views) {
            SlotCardWidget card = new SlotCardWidget(view);
            cards.add(card);
            builtSlots.add(view.slot());
            addChild(card);
        }
    }

    private static TextElement notSyncedLabel() {
        TextElement element = new TextElement();
        element.setText(Component.translatable(KEY_NOT_SYNCED));
        element.textStyle(style -> style
                .fontSize(7f)
                .textColor(0xFFAAAAAA)
                .textWrap(TextWrap.HIDE)
                // 占位行在 flex 行里没有显式宽度：adaptiveWidth 的默认值是 false，不打开它
                // 这个元素算出来的宽度就是 0，等于占位文案永远画不出来
                .adaptiveWidth(true));
        element.layout(layout -> layout.height(9f));
        return element;
    }

    /**
     * 最新镜像的槽位号序列是否与已建出来的一致。
     *
     * <p>逐位比而不是先拼一个 {@code List<Integer>} 再比：本方法每 tick 都跑，拼表会每 tick 装箱 N 个
     * {@link Integer}，纯属给 GC 找活干。
     */
    private boolean slotsMatch(List<DeckCodec.SlotView> views) {
        if (views.size() != builtSlots.size()) {
            return false;
        }
        for (int i = 0; i < views.size(); i++) {
            if (builtSlots.get(i) != views.get(i).slot()) {
                return false;
            }
        }
        return true;
    }
}
