package org.example.xianziyu.end_remastered_promax.effect.weird;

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
public class WeirdEyeTooltip {
    private static final ResourceLocation WEIRD_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "weird_eye");

    @SubscribeEvent
    public static void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(WEIRD_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("item.end_remastered_promax.weird_eye.lore")
                .withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.ITALIC));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.weird_eye.1")
                .withStyle(ChatFormatting.GOLD));

        if (Config.weirdEyeDamageCapEnabled) {
            String capText = "";
            if (Config.weirdEyeDamageCapPercent > 0 && Config.weirdEyeDamageCapFlat > 0) {
                capText = Component.translatable("tooltip.end_remastered_promax.weird_eye.cap_both",
                        (int)(Config.weirdEyeDamageCapPercent * 100), (int)Config.weirdEyeDamageCapFlat).getString();
            } else if (Config.weirdEyeDamageCapPercent > 0) {
                capText = Component.translatable("tooltip.end_remastered_promax.weird_eye.cap_percent",
                        (int)(Config.weirdEyeDamageCapPercent * 100)).getString();
            } else if (Config.weirdEyeDamageCapFlat > 0) {
                capText = Component.translatable("tooltip.end_remastered_promax.weird_eye.cap_flat",
                        (int)Config.weirdEyeDamageCapFlat).getString();
            }
            if (!capText.isEmpty()) {
                event.getToolTip().add(Component.literal(capText).withStyle(ChatFormatting.RED));
            }
        }


    }
}