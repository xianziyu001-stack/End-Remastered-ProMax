package org.example.xianziyu.end_remastered_promax.effect.arcane;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ArcaneEyeTooltip {
    private static final ResourceLocation ARCANE_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "arcane_eye");

    @SubscribeEvent
    public static void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(ARCANE_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("item.end_remastered_promax.arcane_eye.lore")
                .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.arcane_eye.1")
                .withStyle(ChatFormatting.GOLD));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.arcane_eye.2")
                .withStyle(ChatFormatting.GRAY));

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.arcane_eye.immunity_header")
                    .withStyle(ChatFormatting.DARK_GRAY));
            for (MobEffect effect : Config.arcaneEyeImmunityEffects) {
                event.getToolTip().add(Component.literal("  - ").append(effect.getDisplayName())
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
        } else {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.eye.shift")
                    .withStyle(ChatFormatting.GOLD));
        }


    }
}