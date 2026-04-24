package org.example.xianziyu.end_remastered_promax.effect.ancient;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AncientEyeEffects {
    private static final ResourceLocation ANCIENT_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "ancient_eye");

    private static boolean isAffectedEntity(LivingEntity entity) {
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return id != null && Config.ancientEyeMagicalExtraEntities.contains(entity.getType());
    }

    @SubscribeEvent
    public static void onPlayerAttackMagical(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (!isWearingAncientEye(player)) return;
        LivingEntity target = event.getEntity();
        if (isAffectedEntity(target)) {
            event.setAmount(event.getAmount() * Config.ancientEyeMagicalDamageMultiplier);
        }
    }

    @SubscribeEvent
    public static void onPlayerHurtMagical(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingAncientEye(player)) return;
        DamageSource source = event.getSource();
        if (source.getEntity() instanceof LivingEntity attacker && isAffectedEntity(attacker)) {
            event.setAmount(event.getAmount() * Config.ancientEyeMagicalDamageReduction);
        }
    }

    @SubscribeEvent
    public static void onKillMagical(LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (!isWearingAncientEye(player)) return;
        LivingEntity target = event.getEntity();
        if (isAffectedEntity(target) && player.getRandom().nextDouble() < Config.ancientEyeMagicalTotemDropChance) {
            ItemEntity totem = new ItemEntity(target.level(), target.getX(), target.getY(), target.getZ(),
                    new ItemStack(Items.TOTEM_OF_UNDYING));
            target.level().addFreshEntity(totem);
        }
    }

    @SubscribeEvent
    public static void onPlayerTickOld(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;
        if (!isWearingAncientEye(player)) return;
        if (!player.hasEffect(MobEffects.HUNGER)) return;
        if (player.tickCount % Config.ancientEyeHealInterval == 0) {
            float maxHealth = player.getMaxHealth();
            float currentHealth = player.getHealth();
            float healAmount = maxHealth * Config.ancientEyeHealPercent + Config.ancientEyeHealFlat;
            if (currentHealth < maxHealth) player.heal(healAmount);
        }
    }

    @SubscribeEvent
    public static void onPlayerAttackDamageFix(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!isWearingAncientEye(player)) return;

        float baseDamage = event.getAmount();
        float attackAttribute = (float) player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        if (attackAttribute > Config.ancientEyeDamageThreshold) {
            if (Config.ancientEyeDamageAboveIsPercent) {
                event.setAmount(baseDamage * (1 + Config.ancientEyeDamageAboveBonus / 100));
            } else {
                event.setAmount(baseDamage + Config.ancientEyeDamageAboveBonus);
            }
        } else {
            if (Config.ancientEyeDamageBelowIsPercent) {
                event.setAmount(baseDamage * (Config.ancientEyeDamageBelowFixed / 100));
            } else {
                event.setAmount(Config.ancientEyeDamageBelowFixed);
            }
        }
    }

    private static boolean isWearingAncientEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(ANCIENT_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}