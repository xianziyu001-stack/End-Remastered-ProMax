package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.UUID;

public class ColdEyeCurios implements ICurio {
    private static final UUID UUID_ARMOR = UUID.fromString("8a1b9c3d-7e2f-4a5d-8b6e-1f3a5c7d9e0b");
    private final ItemStack stack;

    public ColdEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (slotContext.entity() instanceof Player player) {
            player.getAttribute(Attributes.ARMOR).addTransientModifier(
                    new AttributeModifier(UUID_ARMOR, "cold_eye_armor", 4.0D, AttributeModifier.Operation.ADDITION)
            );
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (slotContext.entity() instanceof Player player) {
            player.getAttribute(Attributes.ARMOR).removeModifier(UUID_ARMOR);
        }
    }



}