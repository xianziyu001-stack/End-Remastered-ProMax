package org.example.xianziyu.end_remastered_promax.effect.corrupted;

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
public class CorruptedEyeTooltip {
    private static final ResourceLocation CORRUPTED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "corrupted_eye");

    @SubscribeEvent
    public static void addCorruptedEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(CORRUPTED_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.corrupted_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int selfPercent = (int)(Config.corruptedEyeSelfDamageRatio * 100);
        int targetPercent = (int)(Config.corruptedEyeTargetDamageRatio * 100);
        event.getToolTip().add(Component.translatable(
                "tooltip.end_remastered_promax.corrupted_eye.2",
                selfPercent, targetPercent
        ).withStyle(ChatFormatting.GRAY));

    }
}