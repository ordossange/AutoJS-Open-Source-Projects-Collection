package org.lingZero.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.lingZero.AnnihilationProtocolMod;

/**
 * 关卡用方块：标记方块（红门 / 蓝门 / 路径点）与可部署位标记。
 *
 * <p><b>三类方块都不写配置</b>：配置的唯一权威是 {@code LevelDefinition}（SavedData），
 * 手工摆放走 {@code /ap config setspawn|setgate}、{@code /ap path add}、{@code /ap region fill}。
 * 方块只是**看得见的标记**：能被 {@code /ap level capture} 收进结构文件、被清理逻辑当成普通方块清掉、
 * 破坏后掉落自身，除此之外不参与任何判定。夹带"放下即写配置"的副作用会让"关卡配置"与"这一格有没有放方块"
 * 两件事互相污染（而且方块无法知道自己属于哪一关，并行多关卡时必然写错关卡）。
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(AnnihilationProtocolMod.MODID);

    public static final DeferredBlock<Block> RED_GATE = marker("red_gate");
    public static final DeferredBlock<Block> BLUE_GATE = marker("blue_gate");
    public static final DeferredBlock<Block> PATH_POINT = marker("path_point");
    /**
     * 世界侧的可部署位标记：**不写配置**，只被 runtime 单向查询。
     * 不覆写 getShape——准星拾取用默认的整格形状（好点、好挖），而 noCollission() 让碰撞箱为空（可自由穿过）。
     */
    public static final DeferredBlock<Block> DEPLOY_TILE = BLOCKS.register("deploy_tile",
            () -> new Block(BlockBehaviour.Properties.of()
                    .noCollission()
                    .noOcclusion()
                    .instabreak()
                    .sound(SoundType.STONE)));

    /** 标记方块：无碰撞箱、可空手瞬间破坏、纯视觉。 */
    private static DeferredBlock<Block> marker(String name) {
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .noCollission()
                .noOcclusion()
                .instabreak()
                .sound(SoundType.STONE)));
    }

    private ModBlocks() {
    }
}
