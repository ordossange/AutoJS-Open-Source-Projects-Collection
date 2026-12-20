package org.lingZero.client.ui;

import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.data.TextWrap;
import com.lowdragmc.lowdraglib2.gui.ui.elements.TextElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import dev.vfyjxf.taffy.style.FlexDirection;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.battle.DeckCodec;
import org.lingZero.battle.LevelState;
import org.lingZero.battle.SlotState;
import org.lingZero.client.ClientBattleState;
import org.lingZero.client.ClientDeployRequest;
import org.lingZero.entity.Definitions;
import org.lingZero.registry.ModBlocks;

/**
 * 部署界面里的一张槽位卡：槽号 / 干员短名 / 槽位状态 / 剩余冷却 / 部署费用。
 *
 * <p><b>两种点击</b>：{@code READY} 有干员 → 拖到部署格发起部署；{@code ON_FIELD} → 点一下即撤退
 * （方案 §8：不加二次确认）。{@code COOLDOWN} 与空槽点了什么都不做——第 3 步的三态配色已经说明了为什么。
 *
 * <p>卡面不画完整 defId（{@code operator_caster} 这类 id 在最小卡宽下必被裁掉末字），
 * 而是查 {@code screen.annihilation_protocol.deploy.operator.<defId>} 拿短名；查不到回退原始 id。
 *
 * <p><b>不持有可变槽位数据</b>：每次 {@link #updateFrom} 都是把外部
 * （{@code ClientBattleState.deckSlots()}）刚解码出的那一格的**快照**画出来。拖拽只判断三件事：
 * 「可拖 / 不可拖」「松手算不算一次拖拽」「落点是不是部署格」——最后一件为真时把请求交给
 * {@code ClientDeployRequest}（客户端唯一出口）。本类不自己组包，也不碰网络层。
 *
 * <p><b>为什么要比对旧值</b>：roster 每 tick 调一次 {@code updateFrom}，而一个槽位的状态几秒才变一次。
 * 无条件重设文案/底色会让 UI 树每 tick 全量标脏、每 tick 重建 {@link Component}。所以这里缓存"上次画的是什么"，
 * 只有真的变了才动对应的子元素（冷却 tick 每秒在变，那部分该重建就重建）。
 *
 * <p>底色用 {@link ColorRectTexture} 程序化绘制，不依赖任何贴图资源。
 */
@OnlyIn(Dist.CLIENT)
public class SlotCardWidget extends UIElement {

    /** 卡片最小宽度：卡面只画短名，60 够「槽位 11」与两字短名同排，12 张仍然恰好 6×2。 */
    private static final float MIN_WIDTH = 60f;
    /** 卡面 5 行（技能行）：5×9 + 4×1 行距 + 2×2 内边距 = 53。 */
    private static final float CARD_HEIGHT = 53f;
    private static final float LINE_HEIGHT = 9f;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    /**
     * 底色按槽位状态分档，**格式是 ARGB（高字节 alpha）**，不是 RGBA —— 依据是渲染调用链
     * {@code ColorRectTexture#drawInternal → DrawerHelper#drawSolidRect → VertexConsumer#setColor(int)}，
     * 后者内部走 {@code FastColor.ARGB32.red/green/blue/alpha}。
     *
     * <p>0xD8（≈85% 不透明）半透明：世界仍看得见，白字对比度也够
     * （白 vs 三档底色的相对亮度比分别约 5.3:1 / 7.1:1 / 11:1）。
     */
    private static final int COLOR_READY = 0xD82E7A3C;
    private static final int COLOR_ON_FIELD = 0xD82657A0;
    private static final int COLOR_COOLDOWN = 0xD83C3C3C;

    /**
     * 文案键：三种状态直接复用 {@code /ap} 命令已经在用的 {@code msg.annihilation_protocol.slot.*}
     * （见 AGENTS.md "创建功能模块前先检查项目中是否已有相应功能"），不另造一套同义词。
     */
    private static final String KEY_SLOT = "screen.annihilation_protocol.deploy.slot";
    private static final String KEY_STATE_PREFIX = "msg.annihilation_protocol.slot.";
    private static final String KEY_EMPTY_DEF = "msg.annihilation_protocol.deck.empty_slot";
    /**
     * 干员短名键前缀：{@code screen.annihilation_protocol.deploy.operator.<defId>}。
     * 卡面只画短名，因为完整 id（{@code operator_caster}）在最小卡宽下必被裁掉末字。
     */
    private static final String KEY_OPERATOR_PREFIX = "screen.annihilation_protocol.deploy.operator.";
    /** 费用行文案键：数值是服务端下发的 {@code SlotView#cost}，本类只负责画。 */
    private static final String KEY_COST = "screen.annihilation_protocol.deploy.cost";
    private static final String KEY_SKILL = "screen.annihilation_protocol.deploy.skill";
    private static final String KEY_SKILL_NONE = "screen.annihilation_protocol.deploy.skill_none";

    /**
     * 拖拽中跟着光标走的预览：程序化纯色矩形，不引入任何贴图资源。
     * 颜色取 {@code READY} 那档底色，拖起来的东西和自己卡面同色，一眼能对上。
     */
    private static final IGuiTexture DRAG_PREVIEW = new ColorRectTexture(COLOR_READY);

    /**
     * 点击 / 拖拽的分界位移（**屏幕像素**，窗口物理像素而非 GUI 缩放像素）。
     *
     * <p>按下即 {@code startDrag} 是 LDLib2 的交互模型，所以"点一下不动就松手"也会走一次 DRAG_END。
     * 4a 只打日志时无所谓，4b 之后它会真的发一次部署请求——必须用位移把它挡掉。
     *
     * <p><b>这是防误触，不是玩法参数，所以是代码常量而不是 {@code Config}</b>：它描述的是"人手点的抖动有多大"，
     * 调它不改变任何一局的胜负，也不该由玩家或数据包去配。12 的取法：真实点击抖动在 1~3 像素量级，
     * 而要拖到另一个格子必然移动上百像素，12 只挡抖动、挡不住任何一次认真的拖拽。
     */
    private static final double CLICK_THRESHOLD_PIXELS = 12.0;

    /** 这张卡绑定的槽位号（0 基，与 {@code /ap deck} 和部署请求用的是同一套编号）。 */
    private final int slot;
    private final TextElement defIdLabel;
    private final TextElement stateLabel;
    private final TextElement costLabel;
    private final TextElement skillLabel;

    /** 上次画出去的快照；null / -1 表示"还没画过"，首次 updateFrom 必然全量写一遍。 */
    @Nullable
    private SlotState.Kind shownKind;
    @Nullable
    private String shownDefId;
    private int shownCooldown = -1;
    private int shownCost = -1;
    @Nullable
    private String shownSkillId;

    /**
     * 按下时的光标位置（窗口物理像素，与 {@link CursorBlockPicker} 读的是同一套坐标）。
     * 只在 {@link #pressed} 为 true 时有意义；松手用完立刻清掉，不给下一次交互留残值。
     */
    private double pressX;
    private double pressY;
    private boolean pressed;

    public SlotCardWidget(DeckCodec.SlotView view) {
        this.slot = view.slot();
        layout(layout -> layout
                .flexDirection(FlexDirection.COLUMN)
                .flexBasis(MIN_WIDTH)
                .flexGrow(1f)
                .minWidth(MIN_WIDTH)
                .height(CARD_HEIGHT)
                .gapRow(1f)
                .paddingHorizontal(2f)
                .paddingVertical(2f));
        TextElement slotLabel = line(Component.translatable(KEY_SLOT, slot), 8f);
        this.defIdLabel = line(Component.empty(), 8f);
        this.stateLabel = line(Component.empty(), 8f);
        this.costLabel = line(Component.empty(), 8f);
        this.skillLabel = line(Component.empty(), 8f);
        addChildren(slotLabel, defIdLabel, stateLabel, costLabel, skillLabel);
        // DRAG_END 派发到 dragSource（即本卡）：DragHandler#stopDrag 用 event.target = dragSource 发这条事件，
        // 所以「谁发起的拖拽」和「谁收落点」天然是同一个元素，不需要额外记状态。
        addEventListener(UIEvents.MOUSE_DOWN, this::onMouseDown);
        addEventListener(UIEvents.DRAG_END, event -> onDrop());
        updateFrom(view);
    }

    /**
     * 用一格的解码快照刷新这张卡；只在数据真的变化时改子元素。
     *
     * @param view 该槽位的快照，必须与本卡的 {@link #slot} 一致
     */
    public void updateFrom(DeckCodec.SlotView view) {
        if (view.slot() != slot) {
            // 卡与槽位是绑定的：错配只可能是 roster 的槽位序列判断出了问题。
            // 这时宁可不画，也不能把 A 槽的数据画到 B 槽的卡上。
            return;
        }
        String defId = view.defId();
        int cost = view.cost();
        // 费用行的文案同时取决于"有没有干员"（空槽画空串）与 cost 本身，所以两条一起判：
        // 单看 cost 会漏掉"空槽 → 免费干员"这种 defId 变了、数字仍为 0 的情况。
        if (!defId.equals(shownDefId) || cost != shownCost) {
            shownDefId = defId;
            shownCost = cost;
            defIdLabel.setText(defId.isEmpty()
                    ? Component.translatable(KEY_EMPTY_DEF)
                    : operatorName(defId));
            costLabel.setText(costText(defId, cost));
        }
        String skillId = view.skillId();
        if (!skillId.equals(shownSkillId)) {
            shownSkillId = skillId;
            skillLabel.setText(skillText(defId, skillId));
        }
        SlotState.Kind kind = view.kind();
        int cooldownTicks = view.cooldownTicks();
        boolean kindChanged = kind != shownKind;
        if (kindChanged) {
            shownKind = kind;
            style(style -> style.background(new ColorRectTexture(background(kind))));
        }
        if (kindChanged || cooldownTicks != shownCooldown) {
            shownCooldown = cooldownTicks;
            stateLabel.setText(stateText(kind, cooldownTicks));
        }
    }

    /**
     * 左键按下：在场 → 撤退；可部署 → 发起拖拽；其余什么都不做。
     *
     * <p>不可拖时**什么都不做**（不弹提示，也不改样式）：第 3 步的三态配色已经说明了为什么拖不动，
     * 这里再加一句提示只是噪音。
     */
    private void onMouseDown(UIEvent event) {
        if (event.button == 1) {
            cycleSkill();
            return;
        }
        if (event.button != 0) {
            return;
        }
        if (shownKind == SlotState.Kind.ON_FIELD) {
            // 点一下即撤（方案 §8：不加二次确认——返还一半，代价可接受，确认框只会拖慢节奏）。
            // 这里**不置 pressed**：置了就等于把这次点击记成"等待落点的拖拽"，下一次 DRAG_END 会拿
            // 这次的按下位置去比位移，把真正的拖拽判定污染掉。撤退也不看落点，与拖拽是两条独立路径。
            AnnihilationProtocolMod.LOGGER.info("[AP] 撤退 槽位 {}：发送撤退请求", slot);
            ClientDeployRequest.sendRetreat(slot);
            return;
        }
        if (!canDeploy() || getModularUI() == null) {
            return;
        }
        // 记下按下的位置：松手时比位移，用来区分「点一下」和「真的拖出去」
        Minecraft mc = Minecraft.getInstance();
        pressX = mc.mouseHandler.xpos();
        pressY = mc.mouseHandler.ypos();
        pressed = true;
        // payload 只用槽位号：落点算出来后靠它回填，拖拽期间不必持有任何界面状态
        getModularUI().getDragHandler().startDrag(Integer.valueOf(slot), DRAG_PREVIEW, this);
    }

    /**
     * 简单技能选择：右键循环该干员的候选技能。只发请求，不本地改镜像；
     * 服务端校验 IDLE/允许清单后重推整卡组。
     */
    private void cycleSkill() {
        if (ClientBattleState.state() != LevelState.IDLE) {
            return;
        }
        java.util.List<String> allowed = Definitions.skillsFor(shownDefId);
        if (allowed.size() <= 1) {
            return;
        }
        String current = shownSkillId == null ? "" : shownSkillId;
        int index = allowed.indexOf(current);
        String next = allowed.get((index + 1) % allowed.size());
        ClientDeployRequest.sendSkillSelect(slot, next);
    }

    private static Component skillText(String defId, String skillId) {
        if (defId.isEmpty()) {
            return Component.empty();
        }
        return Component.translatable(KEY_SKILL,
                skillId.isEmpty() ? Component.translatable(KEY_SKILL_NONE) : skillId);
    }

    /** 可拖的充要条件：槽位 {@code READY} 且卡上确实有干员（空槽没有可部署的东西）。 */
    private boolean canDeploy() {
        return shownKind == SlotState.Kind.READY && shownDefId != null && !shownDefId.isEmpty();
    }

    /**
     * 拖拽松手：先看这次松手算不算一次拖拽，落点是部署格时才发部署请求。
     *
     * <p>顺序是有意的——**先比位移、再算射线**：位移不足直接返回，连一次世界射线都不打，
     * "点一下卡片就误部署"这条路径在代码上就是断的，不依赖后续任何判断。
     *
     * <p>请求本身只由 {@code ClientDeployRequest.send} 出网（AGENTS.md 红线），服务端回
     * {@code DEPLOY_RESULT} 后的提示由 {@code ClientBattleState.onDeployResult} 负责，这里不看回执、不改状态。
     */
    private void onDrop() {
        boolean wasPressed = pressed;
        pressed = false;
        if (!wasPressed) {
            // 没有对应的按下记录：说明这张卡不是本次拖拽的发起者（例如拖拽途中零件列表重建换了实例）。
            // 宁可不发，也不发一个来历不明的请求。
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        double dx = mc.mouseHandler.xpos() - pressX;
        double dy = mc.mouseHandler.ypos() - pressY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance < CLICK_THRESHOLD_PIXELS) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 部署拖拽 槽位 {}：位移 {}px 未达拖拽阈值（{}px），按点击处理，不发请求",
                    slot, Math.round(distance), Math.round(CLICK_THRESHOLD_PIXELS));
            return;
        }
        BlockPos pos = CursorBlockPicker.pickBlockAtCursor();
        if (pos == null || mc.level == null || !mc.level.getBlockState(pos).is(ModBlocks.DEPLOY_TILE.get())) {
            AnnihilationProtocolMod.LOGGER.info("[AP] 部署拖拽 槽位 {}：落点不是部署格（{}）",
                    slot, pos == null ? "射线未命中方块" : pos.toShortString());
            return;
        }
        AnnihilationProtocolMod.LOGGER.info("[AP] 部署拖拽 槽位 {}：落在部署格 {}", slot, pos.toShortString());
        ClientDeployRequest.send(pos, slot);
        AnnihilationProtocolMod.LOGGER.debug("[AP] 已发送部署请求：槽位 {} → {}", slot, pos.toShortString());
    }

    /**
     * 卡面只画短名（「近卫」/「Guard」），完整 defId 只留在数据面与调试路径里。
     *
     * <p>没有对应翻译就回退成原始 defId：宁可显示 {@code operator_xxx} 这种丑但可读的东西，
     * 也不能让一个未知干员的卡面空着。
     */
    private static Component operatorName(String defId) {
        return Component.translatableWithFallback(KEY_OPERATOR_PREFIX + defId, defId);
    }

    /** 三态文案键由 {@code SlotState.Kind#name()} 直接拼出，与 {@code DeckCodec} 用同一套名字。 */
    private static Component stateText(SlotState.Kind kind, int cooldownTicks) {
        return kind == SlotState.Kind.COOLDOWN
                ? Component.translatable(KEY_STATE_PREFIX + kind.name(), cooldownTicks)
                : Component.translatable(KEY_STATE_PREFIX + kind.name());
    }

    /**
     * 费用行：空槽画**空串**，不是 0。
     *
     * <p>0 的含义是"这个干员免费"，不是"这里没有干员"——空卡上印个 0，玩家会以为空地也能白放一个人。
     * 与 {@code ClientBattleState#dp()} 用 -1 而不是 0 表示"未同步"是同一个思路：把"没有值"和"值为 0"分开。
     */
    private static Component costText(String defId, int cost) {
        return defId.isEmpty() ? Component.empty() : Component.translatable(KEY_COST, cost);
    }

    private static int background(SlotState.Kind kind) {
        return switch (kind) {
            case READY -> COLOR_READY;
            case ON_FIELD -> COLOR_ON_FIELD;
            case COOLDOWN -> COLOR_COOLDOWN;
        };
    }

    /** 建一行文本：固定行高 + 撑满卡片宽 + 超宽直接隐藏（不推挤邻卡）。 */
    private static TextElement line(Component text, float fontSize) {
        TextElement element = new TextElement();
        element.setText(text);
        element.textStyle(style -> style
                .fontSize(fontSize)
                .textColor(TEXT_COLOR)
                .textWrap(TextWrap.HIDE)
                .adaptiveWidth(false)
                .adaptiveHeight(false));
        element.layout(layout -> layout.widthPercent(100).height(LINE_HEIGHT));
        return element;
    }
}
