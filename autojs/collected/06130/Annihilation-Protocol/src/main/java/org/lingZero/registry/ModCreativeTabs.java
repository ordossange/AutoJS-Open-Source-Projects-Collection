package org.lingZero.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.lingZero.AnnihilationProtocolMod;

/**
 * 模组物品栏：仅用于让测试者取到部署凭证与标记方块。
 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AnnihilationProtocolMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.annihilation_protocol"))
            .icon(() -> new ItemStack(ModItems.OPERATOR_DEPLOYER.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.OPERATOR_DEPLOYER.get());
                output.accept(ModItems.RED_GATE.get());
                output.accept(ModItems.BLUE_GATE.get());
                output.accept(ModItems.PATH_POINT.get());
                output.accept(ModItems.DEPLOY_TILE.get());
            })
            .build());

    private ModCreativeTabs() {
    }
}
