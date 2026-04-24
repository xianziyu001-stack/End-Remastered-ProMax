package org.example.xianziyu.end_remastered_promax.effect.enhance;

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
public class EnhanceEyeTooltip {
    private static final ResourceLocation ENHANCE_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "enhance_eye");

    @SubscribeEvent
    public static void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(ENHANCE_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.enhance_eye")
                .withStyle(ChatFormatting.AQUA));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.enhance_eye.1")
                .withStyle(ChatFormatting.GOLD));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.enhance_eye.2",
                (int)Config.enhanceEyeMaxHealthBonus).withStyle(ChatFormatting.GREEN));

    }
}