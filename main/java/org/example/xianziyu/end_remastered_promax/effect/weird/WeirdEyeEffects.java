package org.example.xianziyu.end_remastered_promax.effect.weird;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class WeirdEyeEffects {
    private static final ResourceLocation WEIRD_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "weird_eye");
    private static final Map<UUID, Long> cooldownMap = new HashMap<>();

    @SubscribeEvent
    public static void onPlayerAttackedCursed(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingWeirdEye(player)) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;

        for (Config.CursedEffectData data : Config.weirdEyeCursedEffects) {
            MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(data.effectId()));
            if (effect != null) {
                attacker.addEffect(new MobEffectInstance(effect, data.duration(), data.amplifier()));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTickGuardian(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (!isWearingWeirdEye(player)) return;

        if (player.isInWater()) {
            if (Config.weirdEyeRemoveDigSlowdownEnabled) player.removeEffect(MobEffects.DIG_SLOWDOWN);
            if (Config.weirdEyeWaterBreathingEnabled)
                player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 200, 0, false, false, true));
        }

        if (!player.level().isClientSide && player.tickCount % Config.weirdEyeDamageInterval == 0) {
            applyAuraEffect(player);
        }
    }

    private static void applyAuraEffect(Player player) {
        AABB area = new AABB(player.blockPosition()).inflate(Config.weirdEyeEffectRadius);
        List<LivingEntity> entities = player.level().getEntitiesOfClass(LivingEntity.class, area,
                e -> e != player && e.isAlive() && !e.isInvulnerable() && isValidTarget(e));

        for (LivingEntity target : entities) {
            target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, Config.weirdEyeDigSlowdownAmplifier, false, true));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, Config.weirdEyeMovementSlowdownAmplifier, false, true));
            float damageAmount = player.getMaxHealth() * Config.weirdEyeDamagePercent;
            target.hurt(target.damageSources().magic(), damageAmount);
        }
    }

    private static boolean isValidTarget(LivingEntity entity) {
        if (entity.getType().getCategory() != MobCategory.MONSTER) return false;
        if (entity instanceof TamableAnimal tamable && tamable.isTame()) return false;
        return true;
    }

    @SubscribeEvent
    public static void onPlayerHurtUndead(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingWeirdEye(player)) return;

        long currentTime = System.currentTimeMillis();
        long lastUsed = cooldownMap.getOrDefault(player.getUUID(), 0L);
        if (currentTime < lastUsed) return;

        float damage = event.getAmount();
        float currentHealth = player.getHealth();
        DamageSource source = event.getSource();

        if (damage >= currentHealth && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
            player.invulnerableTime = Config.weirdEyeInvulnerableTicks;
            player.setHealth(player.getMaxHealth());
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TOTEM_USE, player.getSoundSource(), 1.0F, 1.0F);
            cooldownMap.put(player.getUUID(), currentTime + Config.weirdEyeCooldownSeconds * 1000L);
        }
    }

    @SubscribeEvent
    public static void onPlayerHurtCap(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingWeirdEye(player)) return;
        if (!Config.weirdEyeDamageCapEnabled) return;

        float damage = event.getAmount();
        float maxHealth = player.getMaxHealth();

        float cap = Float.MAX_VALUE;
        if (Config.weirdEyeDamageCapPercent > 0) {
            cap = Math.min(cap, maxHealth * Config.weirdEyeDamageCapPercent);
        }
        if (Config.weirdEyeDamageCapFlat > 0) {
            cap = Math.min(cap, Config.weirdEyeDamageCapFlat);
        }

        if (damage > cap) {
            event.setAmount(cap);
        }
    }

    private static boolean isWearingWeirdEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(WEIRD_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}