package org.example.xianziyu.end_remastered_promax.effect.arcane;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.example.xianziyu.end_remastered_promax.Config;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Mod.EventBusSubscriber(modid = "end_remastered_promax", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ArcaneEyeEffects {
    private static final ResourceLocation ARCANE_EYE_ID =
            ResourceLocation.fromNamespaceAndPath("end_remastered_promax", "arcane_eye");
    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onLivingHurtCryptic(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingArcaneEye(player)) return;

        int totalLevels = getTotalEnchantmentLevels(player);
        if (totalLevels == 0) return;

        float multiplier = 1.0F + (totalLevels * Config.arcaneEyeDamagePerLevel);
        event.setAmount(event.getAmount() * multiplier);
    }

    private static int getTotalEnchantmentLevels(Player player) {
        AtomicInteger total = new AtomicInteger(0);
        for (ItemStack armor : player.getArmorSlots()) {
            total.addAndGet(EnchantmentHelper.getEnchantments(armor).values().stream().mapToInt(Integer::intValue).sum());
        }
        total.addAndGet(EnchantmentHelper.getEnchantments(player.getMainHandItem()).values().stream().mapToInt(Integer::intValue).sum());
        total.addAndGet(EnchantmentHelper.getEnchantments(player.getOffhandItem()).values().stream().mapToInt(Integer::intValue).sum());
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            for (int slot = 0; slot < inv.getSlots(); slot++) {
                ItemStack stack = inv.getEquippedCurios().getStackInSlot(slot);
                if (!stack.isEmpty()) {
                    total.addAndGet(EnchantmentHelper.getEnchantments(stack).values().stream().mapToInt(Integer::intValue).sum());
                }
            }
        });
        return total.get();
    }

    @SubscribeEvent
    public static void onPlayerHurtEvil(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingArcaneEye(player)) return;

        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
            event.setAmount(event.getAmount() * Config.arcaneEyeDamageReduction);
        }
    }

    @SubscribeEvent
    public static void onPlayerHurtWitch(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide) return;
        if (!isWearingArcaneEye(player)) return;
        if (Config.arcaneEyeBeneficialEffects.isEmpty()) return;
        if (RANDOM.nextDouble() >= Config.arcaneEyeTriggerChance) return;

        MobEffect randomEffect = Config.arcaneEyeBeneficialEffects.get(RANDOM.nextInt(Config.arcaneEyeBeneficialEffects.size()));
        player.addEffect(new MobEffectInstance(randomEffect, Config.arcaneEyeEffectDuration, 0, false, true));
    }

    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!isWearingArcaneEye(player)) return;

        MobEffect effect = event.getEffectInstance().getEffect();
        if (!effect.isBeneficial() && Config.arcaneEyeImmunityEffects.contains(effect)) {
            event.setCanceled(true);
        }
    }

    private static boolean isWearingArcaneEye(Player player) {
        AtomicBoolean found = new AtomicBoolean(false);
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            inv.findFirstCurio(stack -> {
                ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
                return itemId != null && itemId.equals(ARCANE_EYE_ID);
            }).ifPresent(slotResult -> found.set(true));
        });
        return found.get();
    }
}