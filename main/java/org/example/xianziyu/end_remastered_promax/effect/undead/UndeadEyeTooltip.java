package org.example.xianziyu.end_remastered_promax.effect.undead;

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
public class UndeadEyeTooltip {
    private static final ResourceLocation UNDEAD_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "undead_eye");

    @SubscribeEvent
    public static void addUndeadEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(UNDEAD_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.undead_eye.1")
                .withStyle(ChatFormatting.GOLD));

        float invulnerableSeconds = Config.undeadEyeInvulnerableTicks / 20.0F;
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.undead_eye.2", invulnerableSeconds)
                .withStyle(ChatFormatting.GRAY));

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.undead_eye.3",
                Config.undeadEyeCooldownSeconds).withStyle(ChatFormatting.DARK_GRAY));

    }
}