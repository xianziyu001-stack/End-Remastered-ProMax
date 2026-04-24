package org.example.xianziyu.end_remastered_promax.effect.vault;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import org.example.xianziyu.end_remastered_promax.client.ModKeyBindings;
import org.example.xianziyu.end_remastered_promax.config.VaultEyeConfig;
import org.example.xianziyu.end_remastered_promax.effect.wither.WitherEyeHelper;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class VaultEyeEffects {
    private static final ResourceLocation VAULT_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "vault_eye");
    private static final Map<UUID, Long> lastTeleportTime = new HashMap<>();
    private static final Map<UUID, Long> cooldownMap = new HashMap<>();
    private static final int TELEPORT_COOLDOWN_SECONDS = 5;
    private static boolean teleportKeyPressed = false;
    private static final Random RANDOM = new Random();

    @Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            if (ModKeyBindings.VAULT_EYE_TELEPORT.consumeClick()) {
                teleportKeyPressed = true;
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!isWearingVaultEye(player)) return;

        // 传送
        if (VaultEyeConfig.teleportEnabled) {
            boolean shouldTeleport = false;
            if (VaultEyeConfig.teleportTrigger == VaultEyeConfig.TeleportTrigger.KEY_PRESS ||
                    VaultEyeConfig.teleportTrigger == VaultEyeConfig.TeleportTrigger.BOTH) {
                shouldTeleport = teleportKeyPressed;
            }
            if (shouldTeleport) {
                attemptTeleport(player);
                teleportKeyPressed = false;
            }
        }

        // 怪异之眼：守卫者光环 + 水下效果
        if (VaultEyeConfig.enableWeirdEffects) {
            if (player.isInWater()) {
                if (Config.weirdEyeRemoveDigSlowdownEnabled) player.removeEffect(MobEffects.DIG_SLOWDOWN);
                if (Config.weirdEyeWaterBreathingEnabled)
                    player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 200, 0, false, false, true));
            }
            if (!player.level().isClientSide && player.tickCount % Config.weirdEyeDamageInterval == 0) {
                applyAuraEffect(player);
            }
        }

        // 古迹之眼：耐久修复 + 饥饿回血
        if (VaultEyeConfig.enableAncientEffects) {
            if (player.tickCount % Config.ancientEyeRepairInterval == 0) {
                repairItems(player);
            }
            if (player.hasEffect(MobEffects.HUNGER) && player.tickCount % Config.ancientEyeHealInterval == 0) {
                float maxHealth = player.getMaxHealth();
                float currentHealth = player.getHealth();
                float healAmount = maxHealth * Config.ancientEyeHealPercent + Config.ancientEyeHealFlat;
                if (currentHealth < maxHealth) player.heal(healAmount);
            }
        }

        // 环境之眼：免疫冰冻
        if (VaultEyeConfig.enableEnvironmentEffects && Config.environmentEyeImmuneToFreezing) {
            player.setTicksFrozen(0);
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.isCanceled()) return;

        // 攻击者为玩家
        if (event.getSource().getEntity() instanceof Player player && isWearingVaultEye(player)) {
            LivingEntity target = event.getEntity();

            if (VaultEyeConfig.enableEnvironmentEffects) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                        Config.environmentEyeSlownessDuration, Config.environmentEyeSlownessAmplifier, false, true));
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,
                        Config.environmentEyeWeaknessDuration, Config.environmentEyeWeaknessAmplifier, false, true));
                if (target.isOnFire()) {
                    float multiplier = player.level().dimension() == Level.NETHER
                            ? Config.environmentEyeDamageMultiplierNether
                            : Config.environmentEyeDamageMultiplierOverworld;
                    event.setAmount(event.getAmount() * multiplier);
                }
                float armor = target.getArmorValue();
                if (armor > 0 && Config.environmentEyeArmorPenetration > 0) {
                    float toughness = (float) target.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
                    float damage = event.getAmount();
                    float penetration = Config.environmentEyeArmorPenetration;
                    float f = 2.0F + toughness / 4.0F;
                    float f1 = Math.min(20.0F, Math.max(armor / 5.0F, armor - damage / f));
                    float reduction = f1 / 25.0F;
                    float newReduction = reduction * (1.0F - penetration);
                    float newDamage = damage * (1.0F - newReduction) / (1.0F - reduction);
                    event.setAmount(newDamage);
                }
            }

            if (VaultEyeConfig.enableEnhanceEffects) {
                int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
                if (brightness < Config.enhanceEyeBrightnessThreshold) {
                    int levelDiff = Config.enhanceEyeBrightnessThreshold - brightness;
                    event.setAmount(event.getAmount() * (1.0F + levelDiff * Config.enhanceEyeDamageBonusPerLevel));
                }
                event.setAmount(event.getAmount() + target.getMaxHealth() * Config.enhanceEyeTargetDamageRatio);
                float selfDamage = player.getMaxHealth() * Config.enhanceEyeSelfDamageRatio;
                if (player.getHealth() > selfDamage) player.hurt(player.damageSources().magic(), selfDamage);
                if (target.getType() == EntityType.WARDEN) {
                    if (RANDOM.nextDouble() < Config.enhanceEyeWardenDropChance && !Config.enhanceEyeWardenDrops.isEmpty()) {
                        spawnDrop(target, Config.enhanceEyeWardenDrops.get(RANDOM.nextInt(Config.enhanceEyeWardenDrops.size())).copy());
                    }
                } else {
                    ItemStack drop = Config.enhanceEyeEntityDropMap.get(target.getType());
                    if (drop != null && RANDOM.nextDouble() < Config.enhanceEyeDropChance) {
                        spawnDrop(target, drop.copy());
                    }
                }
            }

            if (VaultEyeConfig.enableArcaneEffects) {
                int totalLevels = getTotalEnchantmentLevels(player);
                if (totalLevels > 0) {
                    event.setAmount(event.getAmount() * (1.0F + totalLevels * Config.arcaneEyeDamagePerLevel));
                }
            }

            if (VaultEyeConfig.enableAncientEffects) {
                if (isAffectedEntity(target)) {
                    event.setAmount(event.getAmount() * Config.ancientEyeMagicalDamageMultiplier);
                }
                float attackAttribute = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE);
                float baseDamage = event.getAmount();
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
        }

        // 受击者为玩家
        if (event.getEntity() instanceof Player player && isWearingVaultEye(player)) {
            DamageSource source = event.getSource();

            if (VaultEyeConfig.enableEnvironmentEffects && Config.environmentEyeImmuneToFire && source.is(DamageTypeTags.IS_FIRE)) {
                event.setCanceled(true);
                return;
            }

            if (VaultEyeConfig.enableEnhanceEffects) {
                int brightness = player.level().getMaxLocalRawBrightness(player.blockPosition());
                if (brightness < Config.enhanceEyeBrightnessThreshold) {
                    int levelDiff = Config.enhanceEyeBrightnessThreshold - brightness;
                    event.setAmount(Math.max(0, event.getAmount() * (1.0F - levelDiff * Config.enhanceEyeDamageReductionPerLevel)));
                }
            }

            if (VaultEyeConfig.enableWeirdEffects) {
                if (source.getEntity() instanceof LivingEntity attacker) {
                    for (Config.CursedEffectData data : Config.weirdEyeCursedEffects) {
                        MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.tryParse(data.effectId()));
                        if (effect != null)
                            attacker.addEffect(new MobEffectInstance(effect, data.duration(), data.amplifier()));
                    }
                }
                long currentTime = System.currentTimeMillis();
                long lastUsed = cooldownMap.getOrDefault(player.getUUID(), 0L);
                if (currentTime >= lastUsed) {
                    float damage = event.getAmount();
                    if (damage >= player.getHealth() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
                        event.setCanceled(true);
                        player.invulnerableTime = Config.weirdEyeInvulnerableTicks;
                        player.setHealth(player.getMaxHealth());
                        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                                SoundEvents.TOTEM_USE, player.getSoundSource(), 1.0F, 1.0F);
                        cooldownMap.put(player.getUUID(), currentTime + Config.weirdEyeCooldownSeconds * 1000L);
                        if (VaultEyeConfig.teleportEnabled &&
                                (VaultEyeConfig.teleportTrigger == VaultEyeConfig.TeleportTrigger.UNDEAD_PROCS ||
                                        VaultEyeConfig.teleportTrigger == VaultEyeConfig.TeleportTrigger.BOTH)) {
                            if (player instanceof ServerPlayer sp) attemptTeleport(sp);
                        }
                        return;
                    }
                }
                if (Config.weirdEyeDamageCapEnabled) {
                    float damage = event.getAmount();
                    float maxHealth = player.getMaxHealth();
                    float cap = Float.MAX_VALUE;
                    if (Config.weirdEyeDamageCapPercent > 0)
                        cap = Math.min(cap, maxHealth * Config.weirdEyeDamageCapPercent);
                    if (Config.weirdEyeDamageCapFlat > 0) cap = Math.min(cap, Config.weirdEyeDamageCapFlat);
                    if (damage > cap) event.setAmount(cap);
                }
            }

            if (VaultEyeConfig.enableArcaneEffects) {
                if (source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
                    event.setAmount(event.getAmount() * Config.arcaneEyeDamageReduction);
                }
                if (!Config.arcaneEyeBeneficialEffects.isEmpty() && RANDOM.nextDouble() < Config.arcaneEyeTriggerChance) {
                    MobEffect randomEffect = Config.arcaneEyeBeneficialEffects.get(RANDOM.nextInt(Config.arcaneEyeBeneficialEffects.size()));
                    player.addEffect(new MobEffectInstance(randomEffect, Config.arcaneEyeEffectDuration, 0, false, true));
                }
            }

            if (VaultEyeConfig.enableAncientEffects && source.getEntity() instanceof LivingEntity attacker && isAffectedEntity(attacker)) {
                event.setAmount(event.getAmount() * Config.ancientEyeMagicalDamageReduction);
            }
        }
    }

    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player) || !isWearingVaultEye(player) || !VaultEyeConfig.enableArcaneEffects)
            return;
        MobEffect effect = event.getEffectInstance().getEffect();
        if (!effect.isBeneficial() && Config.arcaneEyeImmunityEffects.contains(effect)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player) || !isWearingVaultEye(player) || !VaultEyeConfig.enableAncientEffects)
            return;
        LivingEntity target = event.getEntity();
        if (isAffectedEntity(target) && player.getRandom().nextDouble() < Config.ancientEyeMagicalTotemDropChance) {
            target.level().addFreshEntity(new ItemEntity(target.level(), target.getX(), target.getY(), target.getZ(),
                    new ItemStack(Items.TOTEM_OF_UNDYING)));
        }
    }

    @SubscribeEvent
    public static void onLivingChangeTarget(LivingChangeTargetEvent event) {
        if (!(event.getOriginalTarget() instanceof Player player) || !isWearingVaultEye(player) || !VaultEyeConfig.enableWitherEffects)
            return;
        if (WitherEyeHelper.isUndead(event.getEntity())) event.setCanceled(true);
    }

    private static void attemptTeleport(ServerPlayer player) {
        long now = System.currentTimeMillis();
        Long last = lastTeleportTime.get(player.getUUID());
        if (last != null && now - last < TELEPORT_COOLDOWN_SECONDS * 1000L) return;

        // 获取当前玩家所在维度的 ResourceLocation，用于排除
        ResourceLocation currentDim = player.level().dimension().location();
        ServerLevel targetLevel = findRandomDimension(player.server, currentDim);
        if (targetLevel == null) return;

        BlockPos safePos = getSafeSpawnPosition(targetLevel);
        player.teleportTo(targetLevel, safePos.getX() + 0.5, safePos.getY(), safePos.getZ() + 0.5,
                player.getYRot(), player.getXRot());
        lastTeleportTime.put(player.getUUID(), now);
    }

    private static BlockPos getSafeSpawnPosition(ServerLevel level) {
        BlockPos spawnPos = level.getSharedSpawnPos();
        if (spawnPos.getY() < level.getMinBuildHeight() + 2) {
            spawnPos = new BlockPos(
                    level.getLevelData().getXSpawn(),
                    level.getLevelData().getYSpawn(),
                    level.getLevelData().getZSpawn()
            );
        }
        if (spawnPos.getY() < level.getMinBuildHeight() + 2) {
            spawnPos = level.dimension() == Level.END ? new BlockPos(100, 50, 0) : new BlockPos(0, 64, 0);
        }

        // 寻找附近的末地石方块作为落脚点，防止掉入虚空
        if (level.dimension() == Level.END) {
            BlockPos endSafePos = findEndSafePos(level, spawnPos);
            if (endSafePos != null) {
                spawnPos = endSafePos;
            }
        }

        // 向上寻找空气，向下寻找实体方块
        while (level.getBlockState(spawnPos).isAir() && spawnPos.getY() > level.getMinBuildHeight()) {
            spawnPos = spawnPos.below();
        }
        while (!level.getBlockState(spawnPos).isAir() && level.getBlockState(spawnPos.above()).isAir() && spawnPos.getY() < level.getMaxBuildHeight()) {
            spawnPos = spawnPos.above();
        }
        return spawnPos;
    }

    // 在末地寻找安全位置：以出生点为中心搜索末地石方块表面
    private static BlockPos findEndSafePos(ServerLevel level, BlockPos center) {
        int searchRadius = 160;
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        for (int dx = -searchRadius; dx <= searchRadius; dx += 16) {
            for (int dz = -searchRadius; dz <= searchRadius; dz += 16) {
                int x = center.getX() + dx;
                int z = center.getZ() + dz;
                for (int y = 120; y > level.getMinBuildHeight() + 5; y--) {
                    mutable.set(x, y, z);
                    if (level.getBlockState(mutable).is(Blocks.END_STONE) && level.getBlockState(mutable.above()).isAir()) {
                        return mutable.above();
                    }
                }
            }
        }
        return new BlockPos(100, 50, 0);
    }

    private static ServerLevel findRandomDimension(net.minecraft.server.MinecraftServer server, ResourceLocation excludeDimension) {
        List<ServerLevel> candidates = new ArrayList<>();
        for (ServerLevel level : server.getAllLevels()) {
            ResourceLocation dimId = level.dimension().location();
            if (dimId.equals(excludeDimension)) continue;

            if (VaultEyeConfig.useWhitelist) {
                if (VaultEyeConfig.dimensionWhitelist.contains(dimId)) candidates.add(level);
            } else {
                if (!VaultEyeConfig.dimensionBlacklist.contains(dimId)) candidates.add(level);
            }
        }
        return candidates.isEmpty() ? null : candidates.get(new Random().nextInt(candidates.size()));
    }

    private static void applyAuraEffect(Player player) {
        AABB area = new AABB(player.blockPosition()).inflate(Config.weirdEyeEffectRadius);
        List<LivingEntity> entities = player.level().getEntitiesOfClass(LivingEntity.class, area,
                e -> e != player && e.isAlive() && !e.isInvulnerable() && e.getType().getCategory() == MobCategory.MONSTER && !(e instanceof TamableAnimal && ((TamableAnimal) e).isTame()));
        for (LivingEntity target : entities) {
            target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, Config.weirdEyeDigSlowdownAmplifier, false, true));
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, Config.weirdEyeMovementSlowdownAmplifier, false, true));
            target.hurt(target.damageSources().magic(), player.getMaxHealth() * Config.weirdEyeDamagePercent);
        }
    }

    private static void repairItems(Player player) {
        List<ItemStack> repairable = new ArrayList<>();
        for (ItemStack s : player.getInventory().armor)
            if (s.getMaxDamage() > 0 && s.getDamageValue() > 0) repairable.add(s);
        ItemStack m = player.getMainHandItem();
        if (m.getMaxDamage() > 0 && m.getDamageValue() > 0) repairable.add(m);
        ItemStack o = player.getOffhandItem();
        if (o.getMaxDamage() > 0 && o.getDamageValue() > 0) repairable.add(o);
        for (int i = 0; i < Math.min(Config.ancientEyeMaxRepairItems, repairable.size()); i++) {
            ItemStack s = repairable.get(i);
            s.setDamageValue(Math.max(0, s.getDamageValue() - Math.max(1, (int) (s.getMaxDamage() * Config.ancientEyeRepairPercent))));
        }
    }

    private static int getTotalEnchantmentLevels(Player player) {
        AtomicInteger t = new AtomicInteger(0);
        for (ItemStack s : player.getArmorSlots())
            t.addAndGet(EnchantmentHelper.getEnchantments(s).values().stream().mapToInt(Integer::intValue).sum());
        t.addAndGet(EnchantmentHelper.getEnchantments(player.getMainHandItem()).values().stream().mapToInt(Integer::intValue).sum());
        t.addAndGet(EnchantmentHelper.getEnchantments(player.getOffhandItem()).values().stream().mapToInt(Integer::intValue).sum());
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            for (int i = 0; i < inv.getSlots(); i++) {
                ItemStack s = inv.getEquippedCurios().getStackInSlot(i);
                if (!s.isEmpty())
                    t.addAndGet(EnchantmentHelper.getEnchantments(s).values().stream().mapToInt(Integer::intValue).sum());
            }
        });
        return t.get();
    }

    private static boolean isAffectedEntity(LivingEntity e) {
        return Config.ancientEyeMagicalExtraEntities.contains(e.getType());
    }

    private static void spawnDrop(LivingEntity t, ItemStack s) {
        t.level().addFreshEntity(new ItemEntity(t.level(), t.getX(), t.getY(), t.getZ(), s));
    }

    private static boolean isWearingVaultEye(Player p) {
        AtomicBoolean f = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(p).ifPresent(inv -> inv.findFirstCurio(s -> VAULT_EYE_ID.equals(ForgeRegistries.ITEMS.getKey(s.getItem()))).ifPresent(x -> f.set(true)));
        return f.get();
    }
}