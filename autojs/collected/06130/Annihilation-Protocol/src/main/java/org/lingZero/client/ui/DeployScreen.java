package org.lingZero.client.ui;

import com.lowdragmc.lowdraglib2.gui.holder.ModularUIScreen;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.event.DragHandler;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

/**
 * 部署覆盖层：承载 {@link DeployRootWidget} 的纯客户端 ModularUI 载体。
 *
 * <p>没有服务端同步的菜单，因此用 {@link ModularUIScreen}；ESC 可关（LDLib2 默认即允许）。
 * 世界不暂停 —— {@code ModularUIScreen#isPauseScreen} 已经返回 false，不重写。</p>
 */
@OnlyIn(Dist.CLIENT)
public class DeployScreen extends ModularUIScreen {

    /** 标题翻译键（Controls / 无障碍读取用） */
    public static final String TITLE_KEY = "screen.annihilation_protocol.deploy";

    public DeployScreen() {
        super(buildModularUI(), Component.translatable(TITLE_KEY));
    }

    private static ModularUI buildModularUI() {
        return new ModularUI(UI.of(new DeployRootWidget()), null)
                .shouldCloseOnEsc(true)
                // 关掉「背包键关界面」：拖拽途中顺手按 E 看背包的话，overlay 一关，松手的落点就没了
                // （ScreenMixin 会把背包键改成转发给 widget，于是界面留着、拖拽继续）。
                .shouldCloseOnKeyInventory(false);
    }

    @Override
    public void onClose() {
        cancelDrag();
        super.onClose();
    }

    /**
     * 关界面 = 取消正在进行的拖拽。
     *
     * <p>{@code DragHandler#stopDrag} 只有在 {@code dragSource} 非空时才派发 {@code UIEvents.DRAG_END}，
     * 而落点处理就挂在 DRAG_END 上。所以这里**先**把 {@code dragSource} 清空再 stop：
     * 清空后 stopDrag 只做字段复位，不派发事件 —— 按 ESC 关界面因此不会被当成一次正常落点（不打日志、
     * 不留残状态）。
     */
    private void cancelDrag() {
        DragHandler dragHandler = getModularUI().getDragHandler();
        if (dragHandler.isDragging()) {
            dragHandler.dragSource = null;
            dragHandler.stopDrag();
        }
    }
}
