package org.example.xianziyu.end_remastered_promax.effect.exotic;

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
public class ExoticEyeTooltip {
    private static final ResourceLocation EXOTIC_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "exotic_eye");

    @SubscribeEvent
    public static void addExoticEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(EXOTIC_EYE_ID)) {
            return;
        }

        int percent = (int)(Config.exoticEyeBonusPercent * 100);
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.exotic_eye.1", percent)
                .withStyle(ChatFormatting.BLUE));

    }
}