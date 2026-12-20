package org.lingZero.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.NeoForge;
import org.lingZero.AnnihilationProtocolMod;
import org.lingZero.client.render.EnemyRenderer;
import org.lingZero.client.render.OperatorRenderer;
import org.lingZero.client.ui.DeployScreen;
import org.lingZero.registry.ModEntities;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    /** 键位分类：模组独立分类，翻译键见 lang */
    public static final String KEY_CATEGORY = "key.categories.annihilation_protocol";

    /** 打开部署覆盖层，默认 B 键 */
    public static final KeyMapping DEPLOY_OVERLAY = new KeyMapping(
            "key.annihilation_protocol.deploy_overlay",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_B,
            KEY_CATEGORY);

    private ClientSetup() {
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DEPLOY_OVERLAY);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.ENEMY_CRAWLER.get(),
                context -> new EnemyRenderer(context, ModEntities.ENEMY_CRAWLER.get()));
        event.registerEntityRenderer(ModEntities.OPERATOR_GUARD.get(),
                context -> new OperatorRenderer(context, ModEntities.OPERATOR_GUARD.get()));
    }

    /**
     * 常驻战斗 HUD 的注册点：LDLib2 的 {@code ModularHudLayer} 就是一个 {@code LayeredDraw.Layer}，
     * 用 {@code registerAboveAll} 画在所有原版 HUD 元素之上。
     *
     * <p><b>MOD 总线</b>：{@code RegisterGuiLayersEvent} 是 {@code IModBusEvent}，本类的
     * {@code @EventBusSubscriber} 已经声明了 {@code bus = Bus.MOD} 与 {@code value = Dist.CLIENT}，
     * 所以这里不另加注解、也不往 {@code NeoForge.EVENT_BUS} 上挂。
     *
     * <p>注册时**不**构建 UI 树（那会儿样式表 / Sprite / 世界状态都还没就绪）：
     * {@link HudLayer#getModularUI()} 自己懒构建并 memoize，第一次渲染才真正建。
     */
    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(HudLayer.LAYER_ID, new HudLayer());
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // 显式挂到游戏总线：键位轮询只在客户端 tick 上发生
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, ClientSetup::onClientTick);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (DEPLOY_OVERLAY.consumeClick()) {
            // 主菜单 / 加载中不开；已有界面开着也不重复开（避免覆盖暂停菜单或别的 Screen）
            if (mc.player == null || mc.level == null || mc.screen != null) {
                continue;
            }
            mc.setScreen(new DeployScreen());
        }
    }
}
