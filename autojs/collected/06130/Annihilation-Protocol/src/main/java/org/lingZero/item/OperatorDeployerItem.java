package org.lingZero.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.fml.loading.FMLEnvironment;
import org.lingZero.battle.Deck;
import org.lingZero.client.ClientDeployRequest;
import org.lingZero.network.APChannels;
import org.lingZero.runtime.BattleSession;
import org.lingZero.runtime.SessionManager;

/**
 * 部署凭证：客户端只发送请求，实际生成干员由服务端在校验后执行。
 *
 * <p>两种交互（决策 D4）：右键部署**当前选中槽位**；潜行右键**循环**选中槽位。
 * 选中槽位是 per-player 的服务端内存态（决策 E2），所以两条路都得由服务端定夺——
 * 部署走既有网络请求（客户端发），循环直接在服务端这一侧的 {@code useOn} 里做。
 */
public class OperatorDeployerItem extends Item {
    public OperatorDeployerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        if (player.isShiftKeyDown()) {
            // 潜行右键：循环选中槽位。**只由服务端转一格**——单机集成服两侧都会跑 useOn，
            // 客户端也转一次的话槽位会一次跳两格。
            if (!context.getLevel().isClientSide()) {
                cycleSelectedSlot(player);
            }
            return InteractionResult.SUCCESS;
        }
        if (FMLEnvironment.dist.isClient() && context.getLevel().isClientSide()) {
            // 非潜行右键：部署当前选中槽位。客户端读不到服务端内存里的选择，所以发哨兵值
            // SLOT_CURRENT，由 APPackets#onDeployRequest 解析成具体槽号（决策 E2/E7）。
            // 干员的站位就是被点击的那一格本身（可部署位 = 标记方块所在格），
            // 因此**不能**套用"方块放置"的相邻面偏移，否则点标记格顶面会报到它上面那格。
            // 目标格解析（含"点在标记格下方的方块"兜底）由服务端 DeployService 负责。
            ClientDeployRequest.send(context.getClickedPos(), APChannels.SLOT_CURRENT);
        }
        return InteractionResult.SUCCESS;
    }

    /**
     * 服务端侧：把该玩家的选中槽位推进一格，并用动作栏反馈槽号与新槽位的干员 id。
     *
     * <p>D-4 的分支选择：反馈文案读的是**服务端真值**，不读任何镜像。
     * {@link BattleSession#cycleSelectedSlot} 只改服务端内存里的选中槽位（决策 E2：客户端根本不镜像它，
     * 部署请求走 {@code SLOT_CURRENT} 哨兵由服务端解析）。所以这里拿到的就是本次推进后的值。
     */
    private static void cycleSelectedSlot(Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        BattleSession session = SessionManager.get(serverPlayer.serverLevel());
        if (session == null) {
            serverPlayer.displayClientMessage(Component.translatable("msg.annihilation_protocol.error.no_session"), true);
            return;
        }
        int slot = session.cycleSelectedSlot(serverPlayer.getUUID());
        Deck deck = session.deckOrNull(serverPlayer.getUUID());
        String defId = deck == null ? "" : deck.defIdAt(slot);
        Component name = defId.isEmpty()
                ? Component.translatable("msg.annihilation_protocol.deck.empty_slot")
                : Component.literal(defId);
        // true = 动作栏：循环槽位是高频操作，不能刷聊天框
        serverPlayer.displayClientMessage(
                Component.translatable("msg.annihilation_protocol.deck.selected", slot, name), true);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("item.annihilation_protocol.operator_deployer.tip"));
        tooltipComponents.add(Component.translatable("item.annihilation_protocol.operator_deployer.tip_select"));
    }
}
