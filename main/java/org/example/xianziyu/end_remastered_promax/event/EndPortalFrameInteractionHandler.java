package org.example.xianziyu.end_remastered_promax.event;

import com.teamremastered.endrem.blocks.AncientPortalFrame;
import com.teamremastered.endrem.blocks.ERFrameProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EndPortalFrameInteractionHandler {

    private static final ResourceLocation ANCIENT_PORTAL_FRAME_ID =
            ResourceLocation.fromNamespaceAndPath("endrem", "ancient_portal_frame");

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide) return;

        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (!state.is(ForgeRegistries.BLOCKS.getValue(ANCIENT_PORTAL_FRAME_ID))) return;

        Player player = event.getEntity();
        InteractionHand hand = event.getHand();
        ItemStack heldStack = player.getItemInHand(hand);

        if (player.isShiftKeyDown() && heldStack.isEmpty()) {
            ERFrameProperties eyeType = state.getValue(AncientPortalFrame.EYE);
            if (eyeType == ERFrameProperties.EMPTY) return;

            ItemStack eyeStack = getEyeItemStack(eyeType);
            if (eyeStack.isEmpty()) return;

            level.setBlock(pos, state.setValue(AncientPortalFrame.EYE, ERFrameProperties.EMPTY), 3);
            if (!player.addItem(eyeStack)) {
                level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, eyeStack));
            }
            event.setCanceled(true);
        }
    }

    private static ItemStack getEyeItemStack(ERFrameProperties eyeType) {
        String eyeName = eyeType.getSerializedName();
        Item eyeItem = ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath("endrem", eyeName));
        if (eyeItem != null) {
            return new ItemStack(eyeItem);
        }
        return new ItemStack(net.minecraft.world.item.Items.ENDER_EYE);
    }
}