package org.lingZero.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.lingZero.AnnihilationProtocolMod;
import net.minecraft.world.level.block.Block;
import org.lingZero.item.OperatorDeployerItem;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AnnihilationProtocolMod.MODID);

    public static final DeferredItem<OperatorDeployerItem> OPERATOR_DEPLOYER =
            ITEMS.registerItem("operator_deployer", OperatorDeployerItem::new, new Item.Properties().stacksTo(1));

    public static final DeferredItem<BlockItem> RED_GATE = blockItem("red_gate", ModBlocks.RED_GATE);
    public static final DeferredItem<BlockItem> BLUE_GATE = blockItem("blue_gate", ModBlocks.BLUE_GATE);
    public static final DeferredItem<BlockItem> PATH_POINT = blockItem("path_point", ModBlocks.PATH_POINT);
    public static final DeferredItem<BlockItem> DEPLOY_TILE = blockItem("deploy_tile", ModBlocks.DEPLOY_TILE);

    private static DeferredItem<BlockItem> blockItem(String name, DeferredBlock<? extends Block> block) {
        return ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties), new Item.Properties());
    }

    private ModItems() {
    }
}
