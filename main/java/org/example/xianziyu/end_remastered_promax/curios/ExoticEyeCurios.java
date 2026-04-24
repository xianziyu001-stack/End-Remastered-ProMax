package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ExoticEyeCurios implements ICurio {
    private final ItemStack stack;

    public ExoticEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    private static final Map<Attribute, UUID> MODIFIER_UUIDS = new HashMap<>();

    private static UUID getOrCreateUUID(Attribute attr) {
        return MODIFIER_UUIDS.computeIfAbsent(attr, a -> {
            ResourceLocation key = BuiltInRegistries.ATTRIBUTE.getKey(a);
            return key != null ? UUID.nameUUIDFromBytes(key.toString().getBytes()) : UUID.randomUUID();
        });
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (slotContext.entity() instanceof Player player) {
            for (Attribute attr : Config.exoticEyeAffectedAttributes) {
                AttributeInstance instance = player.getAttribute(attr);
                if (instance != null) {
                    UUID uuid = getOrCreateUUID(attr);
                    instance.removeModifier(uuid);
                    instance.addPermanentModifier(new AttributeModifier(
                            uuid,
                            "exotic_eye_bonus",
                            Config.exoticEyeBonusPercent,
                            AttributeModifier.Operation.MULTIPLY_BASE
                    ));
                }
            }
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (slotContext.entity() instanceof Player player) {
            for (Attribute attr : Config.exoticEyeAffectedAttributes) {
                AttributeInstance instance = player.getAttribute(attr);
                if (instance != null) {
                    UUID uuid = getOrCreateUUID(attr);
                    instance.removeModifier(uuid);
                }
            }
        }
    }
}