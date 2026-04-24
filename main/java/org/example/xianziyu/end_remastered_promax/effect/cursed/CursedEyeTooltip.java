package org.example.xianziyu.end_remastered_promax.effect.cursed;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CursedEyeTooltip {
    private static final ResourceLocation CURSED_EYE_ID = ResourceLocation.fromNamespaceAndPath("endrem", "cursed_eye");

    @SubscribeEvent
    public static void addCursedEyeTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());

        if (itemId == null || !itemId.equals(CURSED_EYE_ID)) {
            return;
        }

        event.getToolTip().add(Component.translatable("tooltip.end_remastered_promax.cursed_eye.1")
                .withStyle(ChatFormatting.GOLD));

        for (Config.CursedEffectData data : Config.cursedEyeEffects) {
            MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(data.effectId()));
            if (effect != null) {
                int seconds = data.duration() / 20;
                String levelRoman = toRoman(data.amplifier() + 1);
                event.getToolTip().add(Component.literal("  - ")
                        .append(effect.getDisplayName())
                        .append(Component.literal(" " + seconds + "s " + levelRoman))
                        .withStyle(ChatFormatting.GRAY));
            }
        }

    }

    private static String toRoman(int num) {
        return switch (num) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 6 -> "VI";
            case 7 -> "VII";
            case 8 -> "VIII";
            case 9 -> "IX";
            case 10 -> "X";
            default -> String.valueOf(num);
        };
    }
}