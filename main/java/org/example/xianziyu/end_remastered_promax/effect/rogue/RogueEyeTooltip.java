package org.example.xianziyu.end_remastered_promax.effect.rogue;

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

import java.util.Map;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RogueEyeTooltip {
    private static final ResourceLocation ROGUE_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "rogue_eye");

    @SubscribeEvent
    public static void addRogueEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(ROGUE_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.rogue_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int dropChance = (int)(Config.rogueEyeDropChance * 100);
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.rogue_eye.2", dropChance)
                .withStyle(ChatFormatting.GRAY));

        if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
            for (Map.Entry<EntityType<?>, ItemStack> entry : Config.rogueEyeEntityDropMap.entrySet()) {
                ResourceLocation entityKey = BuiltInRegistries.ENTITY_TYPE.getKey(entry.getKey());
                if (entityKey != null) {
                    String entityName = Component.translatable(entry.getKey().getDescriptionId()).getString();
                    String itemName = entry.getValue().getDisplayName().getString();
                    event.getToolTip().add(Component.literal("  - " + entityName + " → " + itemName)
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        } else {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.eye.shift")
                    .withStyle(ChatFormatting.GOLD));
        }


    }
}