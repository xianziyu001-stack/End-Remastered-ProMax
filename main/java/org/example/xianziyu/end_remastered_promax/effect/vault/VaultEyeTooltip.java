package org.example.xianziyu.end_remastered_promax.effect.vault;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.config.VaultEyeConfig;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class VaultEyeTooltip {
    private static final ResourceLocation VAULT_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "vault_eye");

    @SubscribeEvent
    public static void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(VAULT_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("item.end_remastered_promax.vault_eye.lore")
                .withStyle(ChatFormatting.RED));
        event.getToolTip().add(Component.translatable("")
                .withStyle(ChatFormatting.WHITE));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.vault_eye.1")
                .withStyle(ChatFormatting.GOLD));

        if (VaultEyeConfig.teleportEnabled) {
            String triggerText = switch (VaultEyeConfig.teleportTrigger) {
                case KEY_PRESS -> Component.translatable("tooltip.end_remastered_promax.vault_eye.trigger_key").getString();
                case UNDEAD_PROCS -> Component.translatable("tooltip.end_remastered_promax.vault_eye.trigger_undead").getString();
                case BOTH -> Component.translatable("tooltip.end_remastered_promax.vault_eye.trigger_both").getString();
            };
            event.getToolTip().add(Component.literal(triggerText).withStyle(ChatFormatting.GRAY));
        }


        event.getToolTip().add(Component.translatable("item.end_remastered_promax.vault_eye.lore.1")
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}