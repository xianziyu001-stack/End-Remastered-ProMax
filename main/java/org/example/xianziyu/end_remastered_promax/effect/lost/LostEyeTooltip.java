package org.example.xianziyu.end_remastered_promax.effect.lost;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class LostEyeTooltip {
    private static final ResourceLocation LOST_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "lost_eye");

    @SubscribeEvent
    public static void addLostEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(LOST_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.lost_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int repairPercent = (int)(Config.lostEyeRepairPercent * 100);
        int intervalSeconds = Config.lostEyeRepairInterval / 20;
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.lost_eye.2",
                repairPercent, intervalSeconds).withStyle(ChatFormatting.GRAY));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.lost_eye.3",
                (int)Config.lostEyeAttackDamageBonus).withStyle(ChatFormatting.BLUE));

        if (Config.lostEyeMaxRepairItems > 1) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.lost_eye.4",
                    Config.lostEyeMaxRepairItems).withStyle(ChatFormatting.GRAY));
        }

    }
}