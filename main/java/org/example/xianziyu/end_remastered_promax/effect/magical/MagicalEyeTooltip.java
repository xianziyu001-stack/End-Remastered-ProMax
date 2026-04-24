package org.example.xianziyu.end_remastered_promax.effect.magical;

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
public class MagicalEyeTooltip {
    private static final ResourceLocation MAGICAL_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "magical_eye");

    @SubscribeEvent
    public static void addMagicalEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null || !itemId.equals(MAGICAL_EYE_ID)) return;

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.magical_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int damageBonus = (int)((Config.magicalEyeDamageMultiplier - 1.0F) * 100);
        int damageReduction = (int)((1.0F - Config.magicalEyeDamageReduction) * 100);
        int dropChance = (int)(Config.magicalEyeTotemDropChance * 100);

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.magical_eye.2", damageBonus)
                .withStyle(ChatFormatting.BLUE));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.magical_eye.3", damageReduction)
                .withStyle(ChatFormatting.BLUE));
        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.magical_eye.4", dropChance)
                .withStyle(ChatFormatting.GREEN));

    }
}