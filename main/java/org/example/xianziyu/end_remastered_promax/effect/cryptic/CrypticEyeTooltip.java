package org.example.xianziyu.end_remastered_promax.effect.cryptic;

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
public class CrypticEyeTooltip {
    private static final ResourceLocation CRYPTIC_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cryptic_eye");

    @SubscribeEvent
    public static void addCrypticEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(CRYPTIC_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.cryptic_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int percent = (int)(Config.crypticEyeDamagePerLevel * 100);
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.cryptic_eye.2", percent)
                .withStyle(ChatFormatting.GRAY));

    }
}