package org.example.xianziyu.end_remastered_promax.effect.old;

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
public class OldEyeTooltip {
    private static final ResourceLocation OLD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "old_eye");

    @SubscribeEvent
    public static void addOldEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(OLD_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.old_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int healPercent = (int)(Config.oldEyeHealPercent * 100);
        int healFlat = (int)Config.oldEyeHealFlat;
        float intervalSeconds = Config.oldEyeHealInterval / 20.0F;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.old_eye.2",
                intervalSeconds, healPercent, healFlat).withStyle(ChatFormatting.GRAY));

    }
}