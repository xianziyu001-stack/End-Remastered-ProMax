package org.example.xianziyu.end_remastered_promax.effect.ancient;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AncientEyeTooltip {
    private static final ResourceLocation ANCIENT_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "ancient_eye");

    @SubscribeEvent
    public static void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(ANCIENT_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("item.end_remastered_promax.ancient_eye.lore")
                .withStyle(ChatFormatting.AQUA));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.ancient_eye.1")
                .withStyle(ChatFormatting.GOLD));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.ancient_eye.2")
                .withStyle(ChatFormatting.GRAY));

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.ancient_eye.detail_header")
                    .withStyle(ChatFormatting.DARK_GRAY));
            String aboveText = Config.ancientEyeDamageAboveIsPercent ?
                    Component.translatable("tooltip.end_remastered_promax.ancient_eye.above_percent",
                            Config.ancientEyeDamageThreshold, (int)Config.ancientEyeDamageAboveBonus).getString() :
                    Component.translatable("tooltip.end_remastered_promax.ancient_eye.above_flat",
                            Config.ancientEyeDamageThreshold, (int)Config.ancientEyeDamageAboveBonus).getString();
            event.getToolTip().add(Component.literal("  " + aboveText).withStyle(ChatFormatting.DARK_GRAY));

            String belowText = Config.ancientEyeDamageBelowIsPercent ?
                    Component.translatable("tooltip.end_remastered_promax.ancient_eye.below_percent",
                            Config.ancientEyeDamageThreshold, (int)Config.ancientEyeDamageBelowFixed).getString() :
                    Component.translatable("tooltip.end_remastered_promax.ancient_eye.below_flat",
                            Config.ancientEyeDamageThreshold, (int)Config.ancientEyeDamageBelowFixed).getString();
            event.getToolTip().add(Component.literal("  " + belowText).withStyle(ChatFormatting.DARK_GRAY));
        } else {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.eye.shift")
                    .withStyle(ChatFormatting.DARK_GRAY));
        }

    }
}