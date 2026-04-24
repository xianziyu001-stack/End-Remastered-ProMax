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
import org.example.xianziyu.end_remastered_promax.config.VaultEyeConfig;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.*;

public class VaultEyeCurios implements ICurio {
    private final ItemStack stack;

    private static final UUID UUID_ENVIRONMENT_ARMOR = UUID.fromString("a1b2c3d4-e5f6-7890-1234-567890abcde1");
    private static final UUID UUID_ENHANCE_HEALTH = UUID.fromString("e1f2a3b4-c5d6-7890-1234-567890abcde2");
    private static final UUID UUID_ANCIENT_ATTACK = UUID.fromString("9f2d4a6b-7c8e-4f3a-9b1d-2e5c8a7d9f0b");

    private static final Map<Attribute, UUID> ENVIRONMENT_UUIDS = new HashMap<>();

    private static UUID getEnvironmentUUID(Attribute attr) {
        return ENVIRONMENT_UUIDS.computeIfAbsent(attr, a -> {
            ResourceLocation key = BuiltInRegistries.ATTRIBUTE.getKey(a);
            return key != null ? UUID.nameUUIDFromBytes(("vault_env_" + key).getBytes()) : UUID.randomUUID();
        });
    }

    public VaultEyeCurios(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        if (VaultEyeConfig.enableEnvironmentEffects) {
            AttributeInstance armor = player.getAttribute(Attributes.ARMOR);
            if (armor != null) {
                armor.removeModifier(UUID_ENVIRONMENT_ARMOR);
                armor.addPermanentModifier(new AttributeModifier(
                        UUID_ENVIRONMENT_ARMOR, "vault_environment_armor", 4.0,
                        AttributeModifier.Operation.ADDITION));
            }
            for (Attribute attr : Config.environmentEyeAffectedAttributes) {
                AttributeInstance instance = player.getAttribute(attr);
                if (instance != null) {
                    UUID uuid = getEnvironmentUUID(attr);
                    instance.removeModifier(uuid);
                    instance.addPermanentModifier(new AttributeModifier(
                            uuid, "vault_environment_exotic", Config.environmentEyeBonusPercent,
                            AttributeModifier.Operation.MULTIPLY_BASE));
                }
            }
        }

        if (VaultEyeConfig.enableEnhanceEffects) {
            AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
            if (maxHealth != null) {
                maxHealth.removeModifier(UUID_ENHANCE_HEALTH);
                maxHealth.addPermanentModifier(new AttributeModifier(
                        UUID_ENHANCE_HEALTH, "vault_enhance_health", Config.enhanceEyeMaxHealthBonus,
                        AttributeModifier.Operation.ADDITION));
            }
        }

        if (VaultEyeConfig.enableAncientEffects) {
            AttributeInstance attackDamage = player.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attackDamage != null) {
                attackDamage.removeModifier(UUID_ANCIENT_ATTACK);
                attackDamage.addPermanentModifier(new AttributeModifier(
                        UUID_ANCIENT_ATTACK, "vault_ancient_attack", Config.ancientEyeAttackDamageBonus,
                        AttributeModifier.Operation.ADDITION));
            }
        }

    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack) {
        if (!(slotContext.entity() instanceof Player player)) return;

        player.getAttribute(Attributes.ARMOR).removeModifier(UUID_ENVIRONMENT_ARMOR);
        for (Attribute attr : Config.environmentEyeAffectedAttributes) {
            AttributeInstance instance = player.getAttribute(attr);
            if (instance != null) {
                instance.removeModifier(getEnvironmentUUID(attr));
            }
        }

        player.getAttribute(Attributes.MAX_HEALTH).removeModifier(UUID_ENHANCE_HEALTH);

        player.getAttribute(Attributes.ATTACK_DAMAGE).removeModifier(UUID_ANCIENT_ATTACK);

    }
}