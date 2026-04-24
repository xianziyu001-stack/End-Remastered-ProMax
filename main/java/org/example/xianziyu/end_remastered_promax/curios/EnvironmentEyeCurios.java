package org.example.xianziyu.end_remastered_promax.curios;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class EnvironmentEyeCurios implements ICurio {
    private final ItemStack stack;

    public EnvironmentEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    private static final UUID UUID_ARMOR = UUID.fromString("a1b2c3d4-e5f6-7890-1234-567890abcdef");
    private static final Map<Attribute, UUID> EXOTIC_UUIDS = new HashMap<>();

    private static UUID getExoticUUID(Attribute attr) {
        return EXOTIC_UUIDS.computeIfAbsent(attr, a -> {
            ResourceLocation key = BuiltInRegistries.ATTRIBUTE.getKey(a);
            return key != null ? UUID.nameUUIDFromBytes(("env_exotic_" + key).getBytes()) : UUID.randomUUID();
        });
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        AttributeInstance armor = player.getAttribute(Attributes.ARMOR);
        if (armor != null) {
            armor.removeModifier(UUID_ARMOR);
            armor.addPermanentModifier(new AttributeModifier(
                    UUID_ARMOR, "environment_eye_armor", 4.0, AttributeModifier.Operation.ADDITION));
        }

        for (Attribute attr : Config.environmentEyeAffectedAttributes) {
            AttributeInstance instance = player.getAttribute(attr);
            if (instance != null) {
                UUID uuid = getExoticUUID(attr);
                instance.removeModifier(uuid);
                instance.addPermanentModifier(new AttributeModifier(
                        uuid, "environment_eye_exotic", Config.environmentEyeBonusPercent,
                        AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }

    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        player.getAttribute(Attributes.ARMOR).removeModifier(UUID_ARMOR);
        for (Attribute attr : Config.environmentEyeAffectedAttributes) {
            AttributeInstance instance = player.getAttribute(attr);
            if (instance != null) {
                instance.removeModifier(getExoticUUID(attr));
            }
        }

    }
}