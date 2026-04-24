package org.example.xianziyu.end_remastered_promax.effect.witch;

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
public class WitchEyeTooltip {
    private static final ResourceLocation WITCH_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "witch_eye");

    @SubscribeEvent
    public static void addWitchEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(WITCH_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.witch_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int durationSeconds = Config.witchEyeEffectDuration / 20;
        int triggerChance = (int)(Config.witchEyeTriggerChance * 100);
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.witch_eye.2",
                durationSeconds, triggerChance).withStyle(ChatFormatting.GRAY));

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.witch_eye.3")
                    .withStyle(ChatFormatting.DARK_GRAY));
            for (MobEffect effect : Config.witchEyeBeneficialEffects) {
                event.getToolTip().add(Component.literal("  - ").append(effect.getDisplayName())
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
        } else {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.eye.shift")
                    .withStyle(ChatFormatting.GOLD));
        }


    }
}