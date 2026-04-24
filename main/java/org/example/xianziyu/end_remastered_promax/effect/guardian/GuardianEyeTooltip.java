package org.example.xianziyu.end_remastered_promax.effect.guardian;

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
public class GuardianEyeTooltip {
    private static final ResourceLocation GUARDIAN_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "guardian_eye");

    @SubscribeEvent
    public static void addGuardianEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(GUARDIAN_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.guardian_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int intervalSeconds = Config.guardianEyeDamageInterval / 20;
        int damagePercent = (int)(Config.guardianEyeDamagePercent * 100);
        int slownessLevel = Config.guardianEyeMovementSlowdownAmplifier + 1;
        int fatigueLevel = Config.guardianEyeDigSlowdownAmplifier + 1;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.guardian_eye.2",
                intervalSeconds,
                Config.guardianEyeEffectRadius,
                slownessLevel,
                fatigueLevel,
                damagePercent
        ).withStyle(ChatFormatting.GRAY));

        if (Config.guardianEyeWaterBreathingEnabled || Config.guardianEyeRemoveDigSlowdownEnabled) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.guardian_eye.3")
                    .withStyle(ChatFormatting.AQUA));

        }

    }
}