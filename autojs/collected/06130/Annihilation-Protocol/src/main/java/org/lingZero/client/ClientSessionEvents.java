package org.lingZero.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import org.lingZero.AnnihilationProtocolMod;

/**
 * 客户端连接生命周期入口：**换存档 / 换服 / 断线时把 {@link ClientBattleState} 清回默认值**。
 *
 * <p><b>为什么需要它</b>：{@code ClientBattleState} 是 static 的镜像，{@code received} 一旦为 true 就
 * 没有任何服务端路径能把它改回来 —— 该维度没有会话时 {@code SessionEvents#sendSnapshot} 直接 return，
 * 一个包都不推。于是换存档后 HUD 继续画上一局的读数、部署界面铺出上一个服的卡组（拖出去被服务端拒）。
 * 撤场景这一侧只有客户端自己知道，所以清空必须挂在这两个事件上。
 *
 * <p><b>为什么两个都挂</b>：
 * <ul>
 *   <li>{@link ClientPlayerNetworkEvent.LoggingOut}：离开当前连接（断线 / 退回标题 / 存档退出）——
 *       在<b>镜像还指向旧连接时</b>就抹掉，避免"退出到主菜单那一帧"还画着残影；</li>
 *   <li>{@link ClientPlayerNetworkEvent.LoggingIn}：连上（含换存档、重连）—— 这是**保底**的一次：
 *       即使上一次 LoggingOut 因为崩溃路径没派发，这一次也会在收到任何快照之前把旧镜像清干净。</li>
 * </ul>
 * 两者都是幂等的（清成默认值），重复派发没有副作用。
 *
 * <p><b>专用服务器不会加载本类</b>，靠两道彼此独立的闸：
 * <ol>
 *   <li>{@code @OnlyIn(Dist.CLIENT)}：本类只在客户端存在，服务端侧引用它直接报错（因此谁都不能在
 *       dist-agnostic 的代码里 import 它）；</li>
 *   <li>{@code @EventBusSubscriber(value = Dist.CLIENT)}：FML 在**注册阶段**就按注解里的 dist 过滤，
 *       服务端根本不把这个类交给事件总线，也就不会去加载它（与
 *       {@code client/ui/CursorBlockPicker} 同一写法、同一理由）。</li>
 * </ol>
 * 另外它挂在 {@link EventBusSubscriber.Bus#GAME}（不是 MOD）：这两个事件都是游戏总线事件。
 */
@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class ClientSessionEvents {
    private ClientSessionEvents() {
    }

    /** 断开/退出：镜像属于旧连接，立刻清空。 */
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientBattleState.reset();
    }

    /** 连上/换存档：收到任何快照之前先清一次，保证读到的都是本次连接的。 */
    @SubscribeEvent
    public static void onLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        ClientBattleState.reset();
    }
}
