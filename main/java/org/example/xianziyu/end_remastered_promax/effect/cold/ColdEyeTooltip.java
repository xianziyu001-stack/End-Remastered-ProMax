package org.example.xianziyu.end_remastered_promax.effect.cold;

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
public class ColdEyeTooltip {
    private static final ResourceLocation COLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cold_eye");

    @SubscribeEvent
    public static void addColdEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(COLD_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.cold_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int slownessSeconds = Config.coldEyeSlownessDuration / 20;
        int slownessLevel = Config.coldEyeSlownessAmplifier + 1;
        int weaknessSeconds = Config.coldEyeWeaknessDuration / 20;
        int weaknessLevel = Config.coldEyeWeaknessAmplifier + 1;

        event.getToolTip().add(Component.translatable(
                "tooltip.end_remastered_promax.cold_eye.2",
                slownessSeconds, slownessLevel,
                weaknessSeconds, weaknessLevel
        ).withStyle(ChatFormatting.GRAY));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.cold_eye.3")
                .withStyle(ChatFormatting.BLUE));

    }
}