package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.UUID;

public class EnhanceEyeCurios implements ICurio {
    private final ItemStack stack;
    private static final UUID UUID_MAX_HEALTH = UUID.fromString("e1f2a3b4-c5d6-7890-1234-567890abcdef");

    public EnhanceEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.removeModifier(UUID_MAX_HEALTH);
            maxHealth.addPermanentModifier(new AttributeModifier(
                    UUID_MAX_HEALTH, "enhance_eye_health", Config.enhanceEyeMaxHealthBonus,
                    AttributeModifier.Operation.ADDITION));
        }

    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.removeModifier(UUID_MAX_HEALTH);
        }

    }
}