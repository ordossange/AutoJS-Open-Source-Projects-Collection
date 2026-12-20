package org.lingZero.client.ui;

import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import dev.vfyjxf.taffy.style.AlignContent;
import dev.vfyjxf.taffy.style.FlexDirection;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

/**
 * 部署覆盖层根组件：铺满屏幕的透明 flex 竖向容器。
 *
 * <p>采用 {@code justifyContent: flex-end}：上方整片留空给世界交互（第 4 步拖拽的落点射线拾取要用），
 * 槽位卡列表压在最底部。这里**故意不放"占位子元素"**来撑开上半区——空的 {@link UIElement} 也会参与命中测试，
 * 平白给第 4 步引入一个"鼠标事件被谁吃了"的未知量；用 flex 对齐达到同样的留空效果，风险更低。
 *
 * <p>竖排两个子元素，顺序即上下：{@link DpBarWidget}（DP 读数）在上，{@link DeckRosterWidget}
 * （槽位卡列表）在下——列表仍然贴着屏幕最底部。
 */
@OnlyIn(Dist.CLIENT)
public class DeployRootWidget extends UIElement {

    public DeployRootWidget() {
        layout(layout -> layout
                .widthPercent(100)
                .heightPercent(100)
                .flexDirection(FlexDirection.COLUMN)
                .justifyContent(AlignContent.FLEX_END));
        addChild(new DpBarWidget());
        addChild(new DeckRosterWidget());
    }
}
