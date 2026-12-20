package org.lingZero.client;

import com.lowdragmc.lowdraglib2.gui.hud.ModularHudLayer;
import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.TextWrap;
import com.lowdragmc.lowdraglib2.gui.ui.elements.Label;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ProgressBar;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import dev.vfyjxf.taffy.style.AlignItems;
import dev.vfyjxf.taffy.style.FlexDirection;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.battle.DisplayNumbers;
import org.lingZero.battle.LevelState;

/**
 * 常驻战斗 HUD：不打开任何界面时也能读到关卡状态、蓝门血量、波次进度、敌人数与 DP。
 *
 * <p><b>为什么必须常驻</b>：战斗状态的另一条读法是 {@code /ap} 命令回显，而玩家看战斗时界面是关着的——
 * 只在部署界面里显示等于没做。本类挂在 LDLib2 的 {@link ModularHudLayer} 上（NeoForge 的
 * {@code RegisterGuiLayersEvent} + {@code registerAboveAll}），每帧跟着原版 HUD 一起画。
 *
 * <p><b>为什么是 LDLib2 而不是原版 {@link GuiGraphics} 手绘</b>：HUD 会长成多分组 / 多进度条 /
 * 可交互的形态，那时手绘要自己算几何、且复用不了部署界面已有的 widget。现在只有几行文字和一条横条，
 * 迁移成本最低的时候搬。
 *
 * <p><b>{@link LayeredDraw.Layer} 的调用时机</b>：开着界面时<b>仍会被调用</b>（原版 HUD 在界面背后也画）。
 * 所以「开着界面整块让出」这条**不能靠框架**，必须自己判，见 {@link #render}。
 *
 * <p><b>位置</b>：屏幕左上角，边距 {@value #MARGIN} 像素。左上角在没有 F3 时是空的——聊天在左下、
 * 快捷栏在底部中央、状态效果在右上、Boss 血条与标题在顶部中央、记分板在右侧；F3 调试叠层占着左上角，
 * 所以它打开时整块让出（门 4）。
 *
 * <p><b>红线 3</b>：数据只从 {@link ClientBattleState} 读，不碰 {@code runtime} 与 {@code entity} 的任何东西。
 * 本类不参与任何业务判断（哪一波是最后一波、这一局赢没赢），只把现成的 7 个标量画出来——
 * 「HUD 是 {@code ClientBattleState} 的纯函数」是这次迁移成本可控的根本原因。
 *
 * <p><b>数据怎么进来</b>：{@link ModularHudLayer} 默认实现会打开 {@code setTickWhileRending(true)}，
 * 即每帧 tick 一次 UI 树；{@link #refresh} 挂在 {@link UIEvents#TICK} 上，每 tick 从
 * {@code ClientBattleState} 重新读一遍。没有推送管道、没有节流、也没有跨帧缓存（文本只在真变了时写，
 * 由 {@code TextElement#setText} 自己拦掉）。
 */
@OnlyIn(Dist.CLIENT)
public final class HudLayer implements ModularHudLayer {
    /** 注册用的层 id：{@code RegisterGuiLayersEvent#registerAboveAll} 要求全局唯一。 */
    public static final ResourceLocation LAYER_ID =
            ResourceLocation.fromNamespaceAndPath(AnnihilationProtocolMod.MODID, "battle_hud");

    /** 距屏幕左上角的边距（像素）。 */
    private static final int MARGIN = 6;
    /** 面板内边距（像素）。 */
    private static final int PADDING = 3;
    /** 行高：字体 9 像素 + 1 像素行距（与原版手绘版一致）。 */
    private static final int LINE_HEIGHT = 10;
    /** 字号：LDLib2 用「行高 = 字号」的换算，9 正好对应原版 1 倍字体。 */
    private static final float FONT_SIZE = 9f;
    /** 蓝门血条：宽度、高度（不含 1 像素描边）。 */
    private static final int BAR_WIDTH = 80;
    private static final int BAR_HEIGHT = 3;
    /** 血条外框（描边）占的宽高。 */
    private static final int BAR_BOX_WIDTH = BAR_WIDTH + 2;
    private static final int BAR_BOX_HEIGHT = BAR_HEIGHT + 2;

    private static final int TEXT_COLOR = 0xFFFFFFFF;
    private static final int PANEL_COLOR = 0x66000000;
    private static final int BAR_BORDER_COLOR = 0xFF000000;
    private static final int BAR_BACK_COLOR = 0xFF383838;
    private static final int BAR_FILL_COLOR = 0xFF4FA3FF;

    private static final String KEY_STATE = "msg.annihilation_protocol.hud.state";
    private static final String KEY_GATE = "msg.annihilation_protocol.hud.gate";
    private static final String KEY_WAVES = "msg.annihilation_protocol.hud.waves";
    private static final String KEY_REMAINING = "msg.annihilation_protocol.hud.remaining";
    private static final String KEY_ALIVE = "msg.annihilation_protocol.hud.alive";
    private static final String KEY_DP = "msg.annihilation_protocol.hud.dp";

    /**
     * 缓存的 {@link ModularUI}：**只构建一次**，之后每帧复用。
     *
     * <p>注册时（{@code RegisterGuiLayersEvent}）样式表 / Sprite / 世界状态都还没就绪，那时建 UI 会拿到半成品；
     * 所以第一次渲染才走 {@link #getModularUI()} 里的懒构建——这就是 LDLib2 文档里 {@code Suppliers.memoize}
     * 的那件事，这里用一个字段表达，省掉一个 Guava 依赖。
     */
    @Nullable
    private ModularUI modularUI;

    /** 血条与它上面那一行「蓝门 hp/max」：门 6 不成立时整块不画。 */
    private UIElement gateBlock;
    private Label gateLine;
    private ProgressBar gateBar;
    private Label stateLine;
    private Label wavesLine;
    private Label remainingLine;
    private Label aliveLine;
    private Label dpLine;

    /** 上次交给血条的 {@code gateMaxHp}：-1 = 还没设过，变了才重设量程。 */
    private int shownBarMaxHp = -1;
    /** 各行的显隐状态打包（见 {@link #refresh}）：值变了才动 style，避免每 tick 把 UI 树标脏。 */
    private int shownFlags = -1;

    public HudLayer() {
    }

    /**
     * 懒构建并复用：**只构建一次**。返回 null 会让默认 {@code render} 直接跳过本帧。
     */
    @Nullable
    @Override
    public ModularUI getModularUI() {
        if (modularUI == null) {
            modularUI = ModularUI.of(UI.of(buildRoot()));
        }
        return modularUI;
    }

    /**
     * **门 1–4 在这里判**。任何一条不成立就整帧跳过，一条都不画。
     *
     * <p>四条门的理由各不相同：
     * <ol>
     *   <li>快照不是**当前维度**的（含"还没收到过任何快照"与"没进世界"）：这个维度没有会话时读到的
     *       全是字段默认值，画出来就是一条假 0/0；而 {@link ClientBattleState} 是 static 的，
     *       换维度 / 换存档之后上一局的读数**照样在镜像里**（服务端没有会话就一个包都不推，纠不回来）——
     *       所以判据是"快照来自我这个维度"，不是"我收到过快照"
     *       （{@link ClientBattleState#isForCurrentDimension()}）；</li>
     *   <li>开着界面：玩家开着界面时**整块让出**，两层叠在一起会互相压字。
     *       **框架不会替我们判这条**——{@link net.minecraft.client.gui.LayeredDraw.Layer} 在界面打开时仍会被调用。
     *       注意：让出之后**没有任何读数替代品**——部署界面（{@code DeployRootWidget}）只有 DP 读数条与
     *       卡组列表，不含状态 / 蓝门 / 剩余 / 波次，别把"界面里有"当成理由（见 docs/limitations.md）；</li>
     *   <li>F1（{@code options.hideGui}）：玩家明确要求藏起 HUD；</li>
     *   <li>F3 调试叠层：它就画在左上角、与本叠层是同一个矩形。</li>
     * </ol>
     */
    @Override
    public void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        // 门 1 同时盖住旧的"没收到过快照"与"mc.level == null"两条（后者是主菜单：static 镜像里还留着
        // 上一局的值，不能让它们印在标题画面上）
        if (!ClientBattleState.isForCurrentDimension()) {
            return;
        }
        if (mc.screen != null) {
            return;
        }
        if (mc.options.hideGui) {
            return;
        }
        if (mc.getDebugOverlay().showDebugScreen()) {
            return;
        }
        ModularHudLayer.super.render(graphics, deltaTracker);
    }

    /**
     * 搭 UI 树：一个铺满全屏的透明根 + 左上角一块自适应大小的面板。
     *
     * <p>HUD 的 {@link ModularUI} 初始化时拿的是**整个窗口**的宽高（并在分辨率变化时重新 init），
     * 所以定位靠百分比 + 内边距，而不是绝对屏幕坐标——这是它与原版手绘路径最根本的差别。
     */
    private UIElement buildRoot() {
        stateLine = line();
        gateLine = line();
        wavesLine = line();
        remainingLine = line();
        aliveLine = line();
        dpLine = line();

        gateBar = new ProgressBar();
        // 不插值：血条要跟着快照立刻跳，动画会把「刚被打掉一截」拖成几帧的假象
        gateBar.progressBarStyle(style -> style.interpolate(false));
        gateBar.layout(layout -> layout.width(BAR_BOX_WIDTH).height(BAR_BOX_HEIGHT));
        // 1 像素描边 = 容器内边距 + 黑底，内层仍是 80x3 的条（与原版手绘的几何一致）
        gateBar.barContainer.layout(layout -> layout.paddingAll(1));
        gateBar.barContainer.style(style -> style.background(new ColorRectTexture(BAR_BORDER_COLOR)));
        gateBar.barBackground.style(style -> style.background(new ColorRectTexture(BAR_BACK_COLOR)));
        gateBar.bar.style(style -> style.background(new ColorRectTexture(BAR_FILL_COLOR)));
        // ProgressBar 自带一个压在条上的居中数值文本（构造时就写着 "Label"），本 HUD 不用它：
        // 蓝门的数值已经单独占一行了
        gateBar.label(label -> label.setDisplay(false));

        gateBlock = new UIElement()
                .layout(layout -> layout
                        .flexDirection(FlexDirection.COLUMN)
                        .alignItems(AlignItems.FLEX_START))
                .addChildren(gateLine, gateBar);

        UIElement panel = new UIElement()
                .layout(layout -> layout
                        .flexDirection(FlexDirection.COLUMN)
                        .alignItems(AlignItems.FLEX_START)
                        .paddingAll(PADDING))
                .style(style -> style.background(new ColorRectTexture(PANEL_COLOR)))
                .addChildren(stateLine, gateBlock, wavesLine, remainingLine, aliveLine, dpLine);
        // 每 tick 重读一遍：ModularHudLayer 默认实现已打开 setTickWhileRending(true)
        panel.addEventListener(UIEvents.TICK, event -> refresh());
        // 构造时就刷一次：否则第一帧会是空面板（首个 TICK 在 render 里先于绘制发生，这里只是不依赖那条时序）
        refresh();

        return new UIElement()
                .layout(layout -> layout
                        .widthPercent(100)
                        .heightPercent(100)
                        .paddingAll(MARGIN)
                        .flexDirection(FlexDirection.COLUMN)
                        .alignItems(AlignItems.FLEX_START))
                .addChild(panel);
    }

    /** 一行文字：行高 {@value #LINE_HEIGHT}、字号 9（= 原版 1 倍字体）、自适应宽度。 */
    private static Label line() {
        Label label = new Label();
        label.textStyle(style -> style
                .fontSize(FONT_SIZE)
                .textColor(TEXT_COLOR)
                .textShadow(true)
                .textWrap(TextWrap.HIDE)
                // 与 DpBarWidget 同理：行内没有显式宽度时，adaptiveWidth 为 false 算出来的宽度是 0
                .adaptiveWidth(true));
        label.layout(layout -> layout.height(LINE_HEIGHT).flexShrink(0f));
        return label;
    }

    /**
     * 每 tick 从 {@link ClientBattleState} 重算一次显示内容：**门 5–8 在这里判**。
     *
     * <p>状态行恒在；其余行按门 5–8 显隐。显隐用 {@code display: none}（真从布局里摘掉），
     * 不是把文本置空——否则空行还占着 10px，面板会比信息多出好几行的空白。
     */
    private void refresh() {
        LevelState state = ClientBattleState.state();
        stateLine.setText(Component.translatable(KEY_STATE, stateName(state)));

        // 门 5：IDLE 只画状态一行——0/0 的血条只会让人以为这一局已经结束
        boolean running = state != LevelState.IDLE;

        int gateMaxHp = ClientBattleState.gateMaxHp();
        int gateHp = ClientBattleState.gateHp();
        // 门 6：还没配过蓝门（maxHp <= 0）时不画血条，也不画它那一行数值
        boolean showGate = running && gateMaxHp > 0;
        if (showGate) {
            gateLine.setText(Component.translatable(KEY_GATE, gateHp, gateMaxHp));
            if (gateMaxHp != shownBarMaxHp) {
                shownBarMaxHp = gateMaxHp;
                gateBar.setRange(0f, gateMaxHp);
            }
            gateBar.setValue((float) gateHp);
        }

        int wavesTotal = ClientBattleState.wavesTotal();
        // 门 7：波次表为空（按数量 / 间隔驱动的老式关卡）时不画波次行
        boolean showWaves = running && wavesTotal > 0;
        if (showWaves) {
            // 已触发数按表大小收口：波次表能被编辑，旧下标可能比现在的表还大，HUD 不该画出 4/3
            wavesLine.setText(Component.translatable(KEY_WAVES,
                    Math.min(ClientBattleState.wavesFired(), wavesTotal), wavesTotal));
        }

        if (running) {
            // 剩余与场上分两行：前者是「本局尚未结算的敌人总数」，后者是「此刻在场的实体数」，
            // 合并成一个数会把「还在生成队列里」的敌人说成「已经没了」
            remainingLine.setText(Component.translatable(KEY_REMAINING, ClientBattleState.remaining()));
            aliveLine.setText(Component.translatable(KEY_ALIVE, ClientBattleState.alive()));
        }

        // 门 8：未同步（dpSynced 为 false）时 dp() 是 -1 哨兵，不是真实余额：宁可不显示，也不显示 -1。
        // isUsableDp 与部署界面的 DpBarWidget 必须同一个判据：坏包推来 NaN / 负值时，少判一条就会出现
        // "HUD 印 0.0、部署界面印未同步"这种同一份数据两个口径的分叉。
        boolean showDp = running && ClientBattleState.dpSynced()
                && DisplayNumbers.isUsableDp(ClientBattleState.dp());
        if (showDp) {
            dpLine.setText(Component.translatable(KEY_DP,
                    DisplayNumbers.formatTenths(DisplayNumbers.dpTenths(ClientBattleState.dp()))));
        }

        // 显隐只在真的变了时才写：display 是一次 style 变更，写一次就会把布局树标脏
        int flags = (running ? 1 : 0) | (showGate ? 2 : 0) | (showWaves ? 4 : 0) | (showDp ? 8 : 0);
        if (flags != shownFlags) {
            shownFlags = flags;
            gateBlock.setDisplay(showGate);
            wavesLine.setDisplay(showWaves);
            remainingLine.setDisplay(running);
            aliveLine.setDisplay(running);
            dpLine.setDisplay(showDp);
        }
    }

    private static Component stateName(LevelState state) {
        return Component.translatable("msg.annihilation_protocol.state." + state.name());
    }
}
