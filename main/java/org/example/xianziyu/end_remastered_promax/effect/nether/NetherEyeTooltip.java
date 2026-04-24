package org.example.xianziyu.end_remastered_promax.effect.nether;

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
public class NetherEyeTooltip {
    private static final ResourceLocation NETHER_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "nether_eye");

    @SubscribeEvent
    public static void addNetherEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(NETHER_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.nether_eye.1")
                .withStyle(ChatFormatting.GOLD));

        int overworldBonus = (int)((Config.netherEyeDamageMultiplierOverworld - 1.0F) * 100);
        int netherBonus = (int)((Config.netherEyeDamageMultiplierNether - 1.0F) * 100);

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.nether_eye.2",
                overworldBonus, netherBonus).withStyle(ChatFormatting.GRAY));

        if (Config.netherEyeImmuneToFire) {
            event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.nether_eye.3")
                    .withStyle(ChatFormatting.RED));
        }

    }
}