package org.example.xianziyu.end_remastered_promax.effect.wither;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class WitherEyeTooltip {
    private static final ResourceLocation WITHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "wither_eye");

    @SubscribeEvent
    public static void addWitherEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(WITHER_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.wither_eye.1")
                .withStyle(ChatFormatting.GOLD));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.wither_eye.2",
                Config.witherEyeRetaliationRadius).withStyle(ChatFormatting.GRAY));

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.wither_eye.3")
                    .withStyle(ChatFormatting.DARK_GRAY));
            for (EntityType<?> type : Config.witherEyeUndeadEntities) {
                ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(type);
                if (key != null) {
                    String name = Component.translatable(type.getDescriptionId()).getString();
                    event.getToolTip().add(Component.literal("  - " + name).withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        } else {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.eye.shift")
                    .withStyle(ChatFormatting.GOLD));
        }


    }
}