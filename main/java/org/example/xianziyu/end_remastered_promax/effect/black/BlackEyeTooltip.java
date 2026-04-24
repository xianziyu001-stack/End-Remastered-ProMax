package org.example.xianziyu.end_remastered_promax.effect.black;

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
public class BlackEyeTooltip {
    private static final ResourceLocation BLACK_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "black_eye");

    @SubscribeEvent
    public static void addBlackEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(BLACK_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.black_eye.1")
                .withStyle(ChatFormatting.GOLD));

        event.getToolTip().add(Component.translatable(
                "tooltip.end_remastered_promax.black_eye.2",
                Config.blackEyeBrightnessThreshold,
                (int)(Config.blackEyeDamageReductionPerLevel * 100),
                (int)(Config.blackEyeDamageBonusPerLevel * 100)
        ).withStyle(ChatFormatting.GRAY));

    }
}